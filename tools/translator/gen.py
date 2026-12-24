import pickle, sys, time, collections, os, re, json, shutil
from concurrent.futures import ProcessPoolExecutor as _P
import multiprocessing
def ProcessPoolExecutor(n): return _P(n, mp_context=multiprocessing.get_context('fork'))
from emit import *
from tus import S, REPO
g = None
SKIP = {'sound/mamebsd/ymfm_%s.cpp' % x for x in ('opn', 'opm', 'opq', 'opz')}   # chip families np2kai never instantiates
class Link:
    def __init__(s, sums):
        s.sums = {r['rel']: r for r in sums}; s.fdef = {}; s.vdef = {}; s.hshare = set(); s.hvshare = set(); s._names = {}; s.hx = []; s.hsig = {}; s.hbig = {}
        hf = collections.defaultdict(list); hv = collections.defaultdict(list); en = collections.defaultdict(set)
        for r in sums:
            for k, (loc, sg) in r['funcs'].items():
                if not loc: s.fdef.setdefault(k, r['rel'])
            for k, (loc, big, ini) in r['vars'].items():
                if not loc and (k not in s.vdef or (ini and not s.sums[s.vdef[k]]['vars'][k][2])): s.vdef[k] = r['rel']
            for k, (own, h, sg, nm, ext) in r['hfuncs'].items(): hf[(own, k)].append((h, r['rel'], nm)); s.hx.append((k, own, r['rel'], sg, None, ext))
            for k, (own, h, big, ext) in r['hvars'].items(): hv[(own, k)].append(h); s.hx.append((k, own, r['rel'], None, big, ext))
            for k, v in r['enums'].items(): en[k].add(v)
        for (own, k), l in hf.items():
            if len(set(h for h, _, _ in l)) == 1 and not any((n in s.sums[r]['funcs'] and s.sums[r]['funcs'][n][0]) or (n in s.sums[r]['vars'] and s.sums[r]['vars'][n][0]) for h, r, nm in l for n in nm): s.hshare.add((own, k))
        for (own, k), l in hv.items():
            if len(set(l)) == 1: s.hvshare.add((own, k))
        for k, own, rel, sg, big, ext in s.hx:
            if not ext: continue
            if sg is not None and k not in s.fdef: s.fdef[k] = own if (own, k) in s.hshare else rel; s.hsig[k] = sg
            if sg is None and k not in s.vdef: s.vdef[k] = own if (own, k) in s.hvshare else rel; s.hbig[k] = big
        s.en = {k for k, v in en.items() if len(v) == 1}
        s.addr = set().union(*(r['addr'] for r in sums))
        rels = set(s.sums) | {o for o, _ in s.hshare} | {o for o, _ in s.hvshare} | {o for o, _ in s.en}
        s.cname = {}; used = {}
        for r in sorted(rels):
            c = clsname(r)
            if c.lower() in used or c in ('Mem', 'Fn', 'Libc', 'Sdl', 'Png', 'LongJmp', 'Main', 'String', 'Integer', 'Long', 'Float', 'Double', 'Object', 'System'): c = os.path.basename(os.path.dirname(r)).capitalize().replace(' ', '') + c
            used[c.lower()] = r; s.cname[r] = c
        # java names for overloaded c++ functions
        s.recs = {}
    def fname(s, rel, k):
        n = s._names.get((rel, k))
        if n: return n
        m = re.match(r'_Z', k)
        if m: n = demangle(k)
        else: n = jid(k)
        s._names[(rel, k)] = n; return n
    def vname(s, k): return jid(demangle(k) if k.startswith(('_Z', '__Z')) else k)
    def taken(s, rel, k, loc):
        k = k if not k.startswith(('_Z', '__Z')) else re.sub(r'.*\d([A-Za-z_]\w*?)E?$', r'\1', k)
        return k in (s.sums[rel]['addr'] if loc and rel else s.addr)
    def enumok(s, k): return k in s.en
    def ename(s, n): return jid(n)
    def recname(s, b, sig, r):
        i = 1; b = jid(b)
        while True:
            n = b if i == 1 else f'{b}_{i}'; l = n.lower(); e = RECN.get(l)
            if e is None: return n + '\1' + json.dumps(sig) if False else n
            for nm, sg in e:
                if sg == sig: return nm
            i += 1
RECN = {}
_dm = {}
def demangle(k):
    if k not in _dm: _dm.update(DM); 
    return _dm.get(k) or re.sub(r'\W', '_', k)
DM = {}
def buildnames(keys):
    """unique java identifiers for mangled names"""
    import subprocess
    ks = sorted(x for x in keys if x.startswith(('_Z', '__Z')))
    o = subprocess.run(['c++filt', '-n'] , input='\n'.join(ks), capture_output=True, text=True).stdout.split('\n')
    used = {}
    for k, d in zip(ks, o):
        d = d.replace('(anonymous namespace)', 'anon')
        dep = 0; cut = len(d)
        for i, c in enumerate(d):
            if c == '<': dep += 1
            elif c == '>' and d[i - 1] != '-': dep -= 1
            elif c == '(' and dep == 0 and not d[:i].endswith('operator'): cut = i; break
        n = d[:cut]
        if ' ' in n and 'operator' not in n: # strip return type of templates
            dep = 0
            for i in range(len(n) - 1, -1, -1):
                if n[i] == '>': dep += 1
                elif n[i] == '<': dep -= 1
                elif n[i] == ' ' and dep == 0: n = n[i + 1:]; break
        n = n.replace('operator()', 'op_call').replace('operator[]', 'op_index').replace('operator->', 'op_arrow').replace('operator*', 'op_deref').replace('operator=', 'op_assign').replace('operator bool', 'op_bool')
        n = re.sub(r'\b(ymfm|std)::', '', n).replace('~', 'd'); n = re.sub(r'\W+', '_', n).strip('_'); n = jid(n)
        b = n; i = 2
        while n in used: n = f'{b}_{i}'; i += 1
        used[n] = k; DM[k] = n
def collectrecs(rel):
    """first pass: record names/signatures"""
    u = Unit(rel); r = []
    ue = UE(u, g)
    class N:
        cname = g.cname
        def recname(s, b, sig, r): return b
    for rec in list(u.ty.recbyid.values()):
        if isinstance(rec, Rec) and rec.node is not None and rec.file and (relof(rec.file) or 'SDL' in rec.file):
            try: layout(rec)
            except Exception: continue
            ue.g = N(); rec.jname = None
            def nm(q):
                return ue.recname(q)
            try: b = nm(rec)
            except Exception as e: continue
            r.append((jid(b), (rec.size, tuple((f.name, f.off, f.bit, f.width, sizeof(f.t)) for f in rec.fields))))
    return r
def one(rel):
    try: return UE(Unit(rel), g).run()
    except Exception as e:
        import traceback; return dict(rel=rel, errs=[(rel, '*', traceback.format_exc()[-1500:])], out={}, fp={}, sigs=set(), und={}, recs={})
JOUT = REPO + '/src/main/java/' + PKG.replace('.', '/') + '/'; ROUT = REPO + '/src/main/resources/' + PKG.replace('.', '/') + '/data/'
def put(path, txt):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    b = txt.encode('utf-8') if isinstance(txt, str) else txt
    if os.path.exists(path) and open(path, 'rb').read() == b: return
    open(path, 'wb').write(b)
def fixent(t): return t
def write(rs, und):
    cl = {}; fps = collections.defaultdict(dict); sigs = set(); recs = {}; stale = set()
    if os.path.exists(S + '/written.txt'): stale = set(open(S + '/written.txt').read().split('\n'))
    for r in sorted(rs, key=lambda r: r['rel']):
        for (rel, nm), sg in r['fp'].items(): fps[rel][nm] = sg
        sigs |= r['sigs']; recs.update(r['recs'])
        for rel, c in r['out'].items():
            d = cl.get(rel)
            if d is None: cl[rel] = c; continue
            have = {k for k, _ in d.fields}; new = {k for k, _ in c.fields} - have
            d.fields += [x for x in c.fields if x[0] in new]; d.data += [x for x in c.data if x[0] in new]
            hm = {k for k, _ in d.meths}; d.meths += [x for x in c.meths if x[0] not in hm]
            d.strs.update(c.strs); d.imp |= c.imp; d.res.update(c.res)
    now = set(); inits = []
    def out(p, t): put(p, t); now.add(p)
    for rel, c in sorted(cl.items()):
        if not (c.fields or c.meths): continue
        o = [f'// ported from np2kai: {rel}', '', f'package {c.pkg};', '']; imp = sorted(i for i in c.imp if i.rsplit('.', 1)[0] != c.pkg)
        mm = {k for k, _ in c.meths}
        fl = []; seen = set(); en = []
        for k, t in c.fields:
            if k in seen: continue
            seen.add(k); (en if k.startswith('E') and ' = ' in t and 'static final int' in t and 'alloc(' not in t else fl).append(t)
        if any(' class ' in x for x in en): pass
        o += [f'import {i};' for i in imp]
        if fps.get(rel) and PKG + '.rt.Fn' not in imp: o.append(f'import {PKG}.rt.Fn;')
        o += ([''] if imp or fps.get(rel) else []) + [f'import static {PKG}.rt.Mem.*;', '', '', '/**', f' * {os.path.basename(rel)}', ' */', '@SuppressWarnings("unused")', f'public final class {c.name} {{', '']
        ind = lambda t: '\n'.join('    ' + l if l else l for l in t.split('\n'))
        o += [f'    private {c.name}() {{}}', '']
        o += [ind(t) for t in en] + ([''] if en else []) + [ind(t) for t in fl] + ([''] if fl else [])
        for nm, sg in sorted(fps.get(rel, {}).items()): o.append(f'    public static final int fp_{nm} = fn((Fn.{sg}) {c.name}::{nm});')
        if fps.get(rel): o.append('')
        for b, nm in c.strs.items():
            t, u8 = esc(b)
            if len(t) > 60000: raise Exception('string too long ' + rel)
            o.append(f'    static final int {nm} = {"cstr" if u8 else "cstr8"}({t});')
        if c.strs: o.append('')
        if c.data:
            parts = [[]]; n = 0
            for k, l in c.data:
                w = l.count(',') + 4
                if n + w > 4000 and parts[-1]: parts.append([]); n = 0
                parts[-1].append(l); n += w
            inits.append((c.pkg, c.name))
            if len(parts) == 1: names = ['init_']
            else:
                names = [f'init_{i}' for i in range(len(parts))]; o += ['    /** initial values of the static data */', '    public static void init_() {'] + [f'        {x}();' for x in names] + ['    }', '']
            for x, p in zip(names, parts):
                if x == 'init_': o.append('    /** initial values of the static data */')
                o += [f'    {"public" if x == "init_" else "private"} static void {x}() {{'] + ['\n'.join('        ' + y for y in l.split('\n')) for l in p] + ['    }', '']
        o += [ind(t) + '\n' for _, t in c.meths]
        while o[-1] == '': o.pop()
        o[-1] = o[-1].rstrip('\n'); o += ['}', '']
        out(JOUT + '/'.join(c.pkg.split('.')[3:]) + ('/' if c.pkg != PKG else '') + c.name + '.java', '\n'.join(o))
        for n, b in c.res.items(): out(ROUT + n, b)
    for n, (sz, fs, rel) in recs.items():
        o = [f'// ported from np2kai: {rel}', '', f'package {PKG}.struct;', '', '', '/**', f' * offsets of struct {n}', ' */', f'public final class {n} {{', '', f'    private {n}() {{}}', '', f'    public static final int SIZEOF = {sz};', '']
        sn = set()
        for f, off, dc in fs:
            j = jid(f)
            if j in sn: continue
            sn.add(j); o.append(f'    /** {dc} */' ); o.append(f'    public static final int {j} = {off};')
        out(JOUT + f'struct/{n}.java', '\n'.join(o + ['}', '']))
    o = [f'package {PKG};', '', '', '/**', ' * initializes the static data of all ported units', ' */', 'final class StaticData {', '', '    private StaticData() {}', '', '    static void init() {'] + [f'        {p}.{n}.init_();' for p, n in inits] + ['    }', '}', '']
    out(JOUT + 'StaticData.java', '\n'.join(o))
    o = [f'package {PKG}.rt;', '', '', '/**', ' * function pointers: an <code>int</code> handle for every function whose address is taken.', ' * interface names: return type "_" argument types (I: int, J: long, F: float, D: double, V: void)', ' */', 'public final class Fn {', '', '    private Fn() {}', '',
         '    /** index 0 is NULL */', '    private static final Object[] tab = new Object[8192];', '    private static int count = 1;', '', '    /** registers a function */', '    static synchronized int add(Object f) {', '        if (count == tab.length) throw new IllegalStateException("too many functions");', '        tab[count] = f;', '        return count++;', '    }', '']
    o += ['    /** adapters for calls through a different type */', '    private static final Object[] alt = new Object[8192];', '']
    def adapter(fr, to):
        """lambda of type `to` calling g of type `fr`: missing arguments are 0, surplus ones are dropped"""
        ar = [f'a{i}' for i in range(len(to) - 2)]; l = []
        for i, x in enumerate(fr[2:]):
            y = to[2 + i] if 2 + i < len(to) else None
            if y is None: l.append('0')
            elif x == y: l.append(ar[i])
            elif {x, y} == {'I', 'J'}: l.append(f'(int) {ar[i]}' if x == 'I' else ar[i])
            else: return None
        c = f'g.call({", ".join(l)})'
        if to[0] != 'V':
            if fr[0] == 'V': c = f'{{ {c}; return 0; }}'
            elif fr[0] != to[0]:
                if {fr[0], to[0]} != {'I', 'J'}: return None
                c = f'({JT[to[0]]}) {c}'
        return f'({", ".join(ar)}) -> {c}'
    for sg in sorted(sigs):
        a = ', '.join(f'{JT[x]} a{i}' for i, x in enumerate(sg.split('_')[1]))
        o += ['    @FunctionalInterface', f'    public interface {sg} {{ {JT[sg[0]]} call({a}); }}', '',
              f'    public static {sg} {sg}(int p) {{ return tab[p] instanceof {sg} f ? f : alt[p] instanceof {sg} f ? f : adapt_{sg}(p); }}', '',
              f'    private static {sg} adapt_{sg}(int p) {{', f'        {sg} f = switch (tab[p]) {{', f'            case null -> throw new NullPointerException("function pointer " + p);']
        for x in sorted(sigs):
            l = adapter(x, sg) if x != sg else None
            if l: o.append(f'            case {x} g -> {l};')
        o += ['            default -> throw new ClassCastException(tab[p].getClass().getName());', '        };', '        alt[p] = f;', '        return f;', '    }', '']
    out(JOUT + 'rt/Fn.java', '\n'.join(o[:-1] + ['}', '']))
    print('java files', len(now), 'signatures', len(sigs), 'external', len(und))
    for p in stale - now:
        if p and os.path.exists(p): shutil.move(p, os.path.expanduser('~/.Trash/') + os.path.basename(p) + '.%d' % time.time_ns())
    open(S + '/written.txt', 'w').write('\n'.join(sorted(now)))
if __name__ == '__main__':
    t0 = time.time(); sys.setrecursionlimit(20000); sums = pickle.load(open(S + '/sum.pkl', 'rb')); sums = [r for r in sums if 'err' not in r and r['rel'] not in SKIP]
    keys = set()
    for r in sums: keys |= set(r['funcs']) | set(r['hfuncs']) | set(r['vars']) | set(r['hvars'])
    buildnames(keys); g = Link(sums)
    want = sys.argv[1:] or list(g.sums)
    with ProcessPoolExecutor(20) as ex: rr = list(ex.map(collectrecs, list(g.sums), chunksize=4))
    allr = sorted({x for r in rr for x in r}, key=lambda x: (x[0].lower(), x[0], str(x[1])))
    for b, sig in allr:
        i = 1
        while True:
            n = b if i == 1 else f'{b}_{i}'; l = RECN.setdefault(n.lower(), [])
            if not l: l.append((n, sig)); break
            if any(sg == sig and nm == n for nm, sg in l): break
            i += 1
    print('records', len(RECN), round(time.time() - t0, 1))
    want.sort(key=lambda r: -os.path.getsize(OUT + r.replace('/', '__') + '.pkl'))
    with ProcessPoolExecutor(20) as ex: rs = list(ex.map(one, want))
    errs = [e for r in rs for e in r['errs']]
    print('emitted', len(rs), 'errors', len(errs), round(time.time() - t0, 1))
    pickle.dump((g, rs), open(S + '/gen.pkl', 'wb'))
    open(S + '/errs.txt', 'w').write('\n'.join(map(str, errs)))
    c = collections.Counter(re.sub(r'^\S+:\d+ ', '', e[2])[:110] for e in errs)
    for a, b in c.most_common(40): print(b, a, next(e[:2] + (e[2][:60],) for e in errs if a[:60] in e[2]))

    und = collections.Counter()
    for r in rs:
        for k, v in r['und'].items(): und[k] += v
    write(rs, und)
    print('done', round(time.time() - t0, 1))
