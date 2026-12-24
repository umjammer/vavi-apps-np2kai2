import re, pickle, collections
from trans import *
STDP = 1024
class G: pass
def esc(b):
    """java string literal of a byte string; returns (literal, isutf8)"""
    try: s = b.decode('utf-8'); u8 = True
    except UnicodeDecodeError: s = b.decode('latin-1'); u8 = False
    o = []
    for c in s:
        n = ord(c)
        if c == '"': o.append('\\"')
        elif c == '\\': o.append('\\\\')
        elif c == '\n': o.append('\\n')
        elif c == '\t': o.append('\\t')
        elif c == '\r': o.append('\\r')
        elif n < 32 or n == 127: o.append('\\%03o' % n)
        elif 128 <= n < 256 and not u8: o.append('\\%03o' % n)
        elif 0x80 <= n < 0xa0 or n in (0xfeff, 0x2028, 0x2029) or 0xe000 <= n < 0xf900: o.append('\\u%04x' % n)
        elif n > 0xffff: x = n - 0x10000; o.append('\\u%04x\\u%04x' % (0xd800 + (x >> 10), 0xdc00 + (x & 0x3ff)))
        else: o.append(c)
    return '"' + ''.join(o) + '"', u8
def cstring(v):
    """clang printed literal -> bytes"""
    m = re.match(r'(u8|u|U|L)?"(.*)"$', v, re.S); s = m.group(2); o = bytearray(); i = 0
    while i < len(s):
        c = s[i]
        if c != '\\': o += c.encode('utf-8', 'surrogateescape'); i += 1; continue
        c = s[i + 1]; i += 2
        if c in '01234567':
            j = i - 1
            while j < len(s) and j < i + 2 and s[j] in '01234567': j += 1
            o.append(int(s[i - 1:j], 8) & 255); i = j
        elif c == 'x':
            j = i
            while j < len(s) and s[j] in '0123456789abcdefABCDEF': j += 1
            o.append(int(s[i:j], 16) & 255); i = j
        elif c in 'uU':
            k = 4 if c == 'u' else 8; o += chr(int(s[i:i + k], 16)).encode(); i += k
        else: o.append({'n': 10, 't': 9, 'r': 13, 'a': 7, 'b': 8, 'f': 12, 'v': 11, 'e': 27}.get(c, ord(c)))
    return bytes(o), m.group(1)
def P(x, p):
    """parenthesize code x (code, prec, range) for context precedence p"""
    return x[0] if x[1] >= p else '(' + x[0] + ')'
FULL32 = (-1 << 31, (1 << 32) - 1)
def fits(r, t): 
    a = rng(t); return r is not None and a[0] <= r[0] and r[1] <= a[1]
def lit(v, t):
    if t.k == 'float': return (repr(float(v)) + ('f' if t.size == 4 else ''), 16, None)
    if t.size == 8:
        w = v if v < 1 << 63 else v - (1 << 64)
        return (f'{w}L' if abs(w) < 100000 else (('0x%xL' % (v & (1 << 64) - 1)) ), 16 if w >= 0 or abs(w) >= 100000 else 14, (v, v))
    if v > 0x7fffffff: return ('0x%x' % v, 16, (v, v))
    if v < 0: return (str(v), 14, (v, v))
    return (str(v), 16, (v, v))

class Cls:
    """java class under construction"""
    def __init__(s, name, pkg, rel): s.name = name; s.pkg = pkg; s.rel = rel; s.fields = []; s.strs = {}; s.data = []; s.meths = []; s.res = {}; s.imp = set(); s.fps = {}; s.doc = None
class UE:
    """unit emitter"""
    def __init__(s, u, g):
        s.u = u; s.g = g; s.sm = g.sums[u.rel]; s.cls = Cls(g.cname[u.rel], pkgof(u.rel), u.rel); s.out = {u.rel: s.cls}; s.fpneed = {}; s.sigs = set(); s.und = collections.Counter(); s.errs = []; s.recs = {}; s.cur = s.cls
        s.vn = {}
    def ref(s, rel):
        """class name reference usable from current class"""
        c = s.g.cname[rel]
        if c != s.cur.name: s.cur.imp.add(pkgof(rel) + '.' + c)
        return c
    def q(s, rel, name): return name if s.g.cname[rel] == s.cur.name else s.ref(rel) + '.' + name
    def rt(s, c): s.cur.imp.add(PKG + '.rt.' + c); return c
    # ---- symbols
    def fn(s, d):
        """function decl -> (rel or None, java name)"""
        u = s.u; k = fkey(u, u.decl.get(d['id'], d)); nm = d['name']
        if k in s.sm['funcs']: return u.rel, s.g.fname(u.rel, k)
        if k in s.sm['hfuncs']:
            h = s.sm['hfuncs'][k][0]
            if (h, k) in s.g.hshare: return h, s.g.fname(h, k)
            return u.rel, s.g.fname(u.rel, k)
        r = s.g.fdef.get(k)
        if r: return r, s.g.fname(r, k)
        return None, nm
    def fsig(s, d):
        u = s.u; k = fkey(u, u.decl.get(d['id'], d))
        rel, nm = s.fn(d)
        if rel is None: return None
        x = s.g.sums.get(rel)
        if x and k in x['funcs']: return x['funcs'][k][1]
        if k in s.sm['hfuncs']: return s.sm['hfuncs'][k][2]
        return s.g.hsig.get(k)
    def fcode(s, d):
        rel, nm = s.fn(d)
        if rel is None:
            s.und[d['name']] += 1
            c = 'Sdl' if re.match(r'(SDL|TTF)_', nm) else 'Png' if nm.startswith('png_') else 'Libc'
            return s.rt(c) + '.' + jid(nm)
        return s.q(rel, nm)
    def fptr(s, d):
        rel, nm = s.fn(d); sg = s.fsig(d)
        if rel is None:
            sg = sigstr(s.u, s.u.decl.get(d['id'], d)); s.und['&' + d['name']] += 1; s.fpneed[('Libc', d['name'])] = sg; s.sigs.add(sg)
            return s.rt('Libc') + '.fp_' + d['name']
        s.fpneed[(rel, nm)] = sg; s.sigs.add(sg)
        return s.q(rel, 'fp_' + nm)
    def gvar(s, d):
        """global variable -> (java code, promoted)"""
        u = s.u; dd = u.decl.get(d['id'], d); k = vkey(u, dd)
        if k in s.sm['vars']:
            loc, big, init = s.sm['vars'][k]
            if loc or s.g.vdef.get(k, u.rel) == u.rel: return s.q(u.rel, s.g.vname(k)), not big and not s.g.taken(u.rel, k, loc)
        if k in s.sm['hvars']:
            h = s.sm['hvars'][k][0]
            if (h, k) in s.g.hvshare: return s.q(h, s.g.vname(k)), not s.sm['hvars'][k][2] and not s.g.taken(None, k, False)
            return s.q(u.rel, s.g.vname(k)), not s.sm['hvars'][k][2] and not s.g.taken(u.rel, k, False)
        r = s.g.vdef.get(k)
        if r: 
            big = s.g.sums[r]['vars'][k][1] if r in s.g.sums and k in s.g.sums[r]['vars'] else s.g.hbig[k]
            return s.q(r, s.g.vname(k)), not big and not s.g.taken(None, k, False)
        s.und['var ' + k] += 1
        return s.rt('Libc') + '.' + jid(k), s.u.T(d).k not in ('arr', 'rec')
    def rname(s, r):
        """struct constants class for a record"""
        j = s.recname(r); s.cur.imp.add(PKG + '.struct.' + j); return j
    def recname(s, r):
        if r.jname: return r.jname
        layout(r)
        if r.tdname: b = r.tdname
        elif r.name: b = re.sub(r'\W+', '_', r.name).strip('_')
        elif isinstance(r.parent, tuple): b = s.recname(r.parent[0]) + '_' + (r.parent[1] or 'anon')
        elif isinstance(r.parent, Rec): b = s.recname(r.parent) + '_anon'
        else: b = 'Anon_' + s.g.cname.get(relof(r.file) if r.file else '', 'X')
        sig = (r.size, tuple((f.name, f.off, f.bit, f.width, sizeof(f.t)) for f in r.fields))
        if b == 'sndbuf': b += '_t'    # would be hidden by a variable
        r.jname = s.g.recname(b, sig, r)
        s.recs[r.jname] = (r.size, [(f.name, f.off, s.fdoc(f.t)) for f in r.fields if f.name], relof(r.file) if r.file else '')
        return r.jname
    def fdoc(s, t):
        if t.k == 'int': return ('bool' if t.isbool else ('s' if t.signed else 'u') + str(t.size * 8))
        if t.k == 'float': return 'f' + str(t.size * 8)
        if t.k == 'ptr': return s.fdoc(t.to) + '*'
        if t.k == 'arr': return s.fdoc(t.to) + f'[{t.n}]'
        if t.k == 'rec': return 'struct ' + str(t.rec.tdname or t.rec.name or '')
        return t.k
    def strlit(s, b):
        c = s.cur
        if b not in c.strs: c.strs[b] = 's_%d' % len(c.strs) if c.rel in s.g.sums else 's_' + hashlib.md5(b).hexdigest()[:8]
        return c.strs[b]
    # ---- drive
    def run(s):
        u = s.u; done = set(); f0 = NP2 + u.rel
        for d in u.enumdecl:
            rel = relof(d['L'][0])
            if (rel in s.g.cname) and rel not in s.out and rel != u.rel: s.out[rel] = Cls(s.g.cname[rel], pkgof(rel), rel)
            c = s.out.get(rel)
            if not c: continue
            for x in d['inner']:
                if x['kind'] == 'EnumConstantDecl' and s.g.enumok((rel, x['name'])): c.fields.append(('E' + x['name'], f'public static final int {s.g.ename(x["name"])} = {lit(x["_v"], S32)[0] if x["_v"] < 1 << 31 else hex(x["_v"] & 0xffffffff)};'))
        for d in u.vars:
            own = relof(d['L'][0]) if d.get('L') else None
            if own is None: continue
            k = vkey(u, d)
            if d['L'][0] == f0: tgt = u.rel; ok = k in s.sm['vars'] and (s.sm['vars'][k][0] or s.g.vdef.get(k) == u.rel)
            else: ok = k in s.sm['hvars']; tgt = own if (own, k) in s.g.hvshare else u.rel
            if not ok or k in done: continue
            if d.get('storageClass') == 'extern' and 'init' not in d: continue
            best = [x for x in u.vars if vkey(u, x) == k and 'init' in x] if 'init' not in d else [d]
            if u.cxx and d.get('_rec') is not None and not d.get('inner'): 
                b2 = [x for x in u.vars if vkey(u, x) == k and x.get('inner')]
                if not b2: continue
                best = b2
            d2 = best[0] if best else d
            done.add(k); s.switch(tgt); s.global_(d2, s.g.vname(k), k, tgt); s.switch(u.rel)
        fdone = set()
        for d in u.funcs:
            if body(d) is None and not (d.get('isImplicit') and d['kind'] == 'CXXConstructorDecl' and d.get('isUsed')): continue
            k = fkey(u, d)
            if k in fdone: continue
            f = d['L'][0]; own = relof(f)
            if own is None: continue
            fdone.add(k)
            if k in s.sm['funcs']: tgt = u.rel
            elif (own, k) in s.g.hshare: tgt = own
            else: tgt = u.rel
            s.switch(tgt)
            try: F(s, d, s.g.fname(tgt, k)).emit()
            except Unsup as e: s.errs.append((u.rel, d['name'], str(e)[:300]))
            except Exception as e:
                import traceback; tb = traceback.extract_tb(e.__traceback__)
                s.errs.append((u.rel, d['name'], repr(e)[:200] + ' @' + ' '.join(f'{x.name}:{x.lineno}' for x in tb[-5:])))
            s.switch(u.rel)
        return dict(rel=u.rel, out=s.out, fp=s.fpneed, sigs=s.sigs, und=s.und, errs=s.errs, recs=s.recs)
    def switch(s, rel):
        if rel not in s.out: s.out[rel] = Cls(s.g.cname[rel], pkgof(rel), rel)
        s.cur = s.out[rel]
    def global_(s, d, name, key, tgt, fnctx=None):
        t = s.u.T(d); i = [c for c in d.get('inner', []) if 'Attr' not in c['kind'] and 'Comment' not in c['kind']]
        i = i[0] if i else None
        big = t.k in ('arr', 'rec'); cm = comment_before(d) if fnctx is None else ''
        prom = not big and not s.g.taken(tgt if tgt == s.u.rel else None, d['name'], d.get('storageClass') == 'static')
        if fnctx is None: prom = not big and s.gvar(d)[1]
        fx = fnctx or F(s, None, None)
        fx.glob = True
        if t.k == 'ptr' and t.lref: raise Unsup('global ref')
        q = d['type']['qualType']; const = t.k in ('int', 'float') and i is not None and ('const ' in q and '*' not in q or d.get('constexpr'))
        if const:    # numeric constant, may refer to other ones: left to the class initialization
            v = fx.e(i)[0]
            if not prom: j = 'int'; v = s_a(fx.st(t, (f'alloc({t.size}, 4)', 16, None), v))
            else: j = JT[jt(t)]
            s.cur.fields.append((key, cm + f'public static final {j} {name} = {v};'))
        elif prom:
            j = JT[jt(t)]
            if i is None: s.cur.fields.append((key, cm + f'public static {j} {name};'))
            else:
                v = fx.e(i)[0]
                if re.fullmatch(r'-?[\w.]+|\(?[\d\sx+\-*|&]+\)?', v) and '_' not in v or re.fullmatch(r'Mem\.\w+', v): s.cur.fields.append((key, cm + f'public static {j} {name} = {v};'))
                else: s.cur.fields.append((key, cm + f'public static {j} {name};')); s.cur.data.append((key, f'{name} = {v};'))
        else:
            if t.k == 'arr' and t.n is None: raise Unsup('unsized array ' + d['name'])
            s.cur.fields.append((key, cm + f'public static final int {name} = alloc({fx.sz(t)}, {max(4, alignof(t))});'))
            if i is not None:
                l = []; fx.init(t, i, (name, 16, None), l, name, True); s.cur.data += [(key, x) for x in l]
        fx.glob = fnctx is not None and False

def trivialrec(r): return bool((r.node or {}).get('definitionData', {}).get('isTriviallyCopyable'))
def s_a(c):
    """store expression returning the address"""
    return re.sub(r'^(st\w+?)\(', r'\1a(', c)

def comments(b):
    """extract comment lines from a source gap"""
    r = []
    for m in re.finditer(r'/\*.*?\*/|//[^\n]*', b, re.S):
        c = m.group(0)
        if c.startswith('/*'):
            c = c[2:-2]
            for l in c.split('\n'):
                l = re.sub(r'^\s*\*?\s?', '', l).rstrip().rstrip('*').rstrip()
                if l.strip('-=* \t/'): r.append(l)
        else:
            l = c[2:].strip().lstrip('/').rstrip()
            if l.strip('-=* \t/'): r.append(l)
    return [l.replace('*/', '* /').replace('\\u', '\\\\u') for l in r]
def comment_before(d):
    if not d.get('B'): return ''
    f, off = d['B'][0], d['B'][1]; b = src(f)[max(0, off - 3000):off]
    t = dec(b) if not b or b[0] < 128 else dec(b[b.find(b'\n') + 1:])
    m = re.search(r'((?:/\*(?:(?!\*/).)*\*/\s*|//[^\n]*\n\s*)+)$', t, re.S)
    if not m: return ''
    # must start on its own line
    st = t[:m.start()].rsplit('\n', 1)[-1]
    g = m.group(1)
    if st.strip():
        g = g.split('\n', 1)[1] if '\n' in g else ''
        if not g.strip().startswith(('/*', '//')): return ''
    l = comments(g)
    if any('Copyright' in x or 'Redistribution' in x for x in l): return ''
    return '/**\n' + ''.join(f' * {x}\n' for x in l) + ' */\n' if l else ''

class F:
    """function emitter"""
    def __init__(s, ue, d, name):
        s.ue = ue; s.u = ue.u; s.d = d; s.name = name; s.vars = {}; s.active = []; s.frame = 0; s.usesfp = False; s.lines = []; s.ind = 0; s.jumps = []; s.nlab = 0; s.ntmp = 0; s.tmps = []; s.glob = d is None; s.pre = None; s.setj = False; s.refl = set()
    # ---------- output
    def w(s, l): s.lines.append('    ' * s.ind + l)
    def T(s, n, key='type'): return s.u.T(n, key)
    def loc(s, n): 
        b = n.get('B'); return f'{b[0].split("/")[-1]}:{b[3]}' if b else '?'
    def uns(s, n, m): raise Unsup(f'{s.loc(n)} {n["kind"]} {m}')
    def tmp(s, t='int'):
        s.ntmp += 1; n = f't{s.ntmp}_'; s.tmps.append(f'{t} {n}'); return n
    def sz(s, t):
        """size expression"""
        if t.k == 'rec': layout(t.rec); return s.ue.rname(t.rec) + '.SIZEOF'
        if t.k == 'arr':
            x = s.sz(t.to); 
            return str(int(x) * t.n) if x.isdigit() else f'{t.n} * {x}'
        return str(sizeof(t))
    def slot(s, t):
        a = max(4, alignof(t)); s.frame = (s.frame + a - 1) // a * a; o = s.frame; s.frame += max(4, sizeof(t)); s.usesfp = True
        return o
    # ---------- names
    def newname(s, n):
        n = jid(n)
        if n in ('fp', 'va', 'ret_', 'this_'): n += '_'
        used = set(x for y in s.active for x in y); m = n; i = 2
        while m in used: m = f'{n}_{i}'; i += 1
        s.active[-1].add(m); return m
    # ---------- lvalues
    def lv(s, n):
        n = strip(n); k = n['kind']
        if k == 'DeclRefExpr':
            d = n['referencedDecl']; v = s.vars.get(d['id'])
            if v:
                if v[0] == 'ref': return ('mem', (v[1], 16, None), v[2])
                if v[0] == 'mem': return ('mem', (v[1], 16, None), v[2])
                return ('loc', v[1], v[2])
            if d['kind'] == 'EnumConstantDecl': s.uns(n, 'enum lvalue')
            if d['kind'] in ('FunctionDecl', 'CXXMethodDecl'): return ('fn', s.ue.fptr(d), None)
            c, p = s.ue.gvar(d); t = s.T(d)
            if t.k == 'arr' and t.n is None: pass
            if p: return ('loc', c, t)
            return ('mem', (c, 16, None), t)
        if k == 'MemberExpr':
            f = s.u.fieldof.get(n['referencedMemberDecl'])
            if f is None:
                d = s.u.decl.get(n['referencedMemberDecl'])
                if d and d['kind'] == 'VarDecl':
                    c, p = s.ue.gvar(d); return ('loc', c, s.T(d)) if p else ('mem', (c, 16, None), s.T(d))
                s.uns(n, 'member?')
            b = s.e(n['inner'][0]) if n['isArrow'] else s.addr(n['inner'][0])
            layout(f.rec)
            a = (P(b, 11) + ' + ' + s.ue.rname(f.rec) + '.' + jid(f.name), 11, None) if f.name else (P(b, 11) + f' + {f.off}', 11, None) if f.off else b
            if f.width is not None: return ('bit', a, f)
            if f.t.k == 'ptr' and f.t.lref: return ('mem', ('ld32(' + a[0] + ')', 16, None), f.t.to)
            return ('mem', a, f.t)
        if k == 'ArraySubscriptExpr':
            x, y = n['inner']
            if s.T(x).k not in ('ptr', 'arr'): x, y = y, x
            t = s.T(n); return ('mem', s.index(s.e(x), y, t, 1), t)
        if k == 'UnaryOperator' and n['opcode'] == '*':
            t = s.T(n); return ('mem', s.e(n['inner'][0]), t)
        if k == 'UnaryOperator' and n['opcode'] in ('__extension__', '__real'): return s.lv(n['inner'][0])
        if k == 'UnaryOperator' and n['opcode'] in ('++', '--'):   # c++ lvalue result
            x = s.lv(n['inner'][0])
            if x[0] == 'loc': s.prestmt(s.incdec(n, False)[0] + ';', n); return x
            if s.pure(n['inner'][0]): s.prestmt(s.incdec(n, False)[0] + ';', n); return x
            s.uns(n, 'preinc lvalue')
        if k == 'StringLiteral': return ('mem', (s.string(n), 16, None), s.T(n))
        if k == 'CompoundLiteralExpr':
            t = s.T(n); o = s.slot(t); a = (f'fp + {o}', 11, None); l = []; s.init(t, n['inner'][0], a, l, None, False)
            for x in l: s.prestmt(x, n)
            return ('mem', a, t)
        if k in ('CallExpr', 'CXXMemberCallExpr', 'CXXOperatorCallExpr'):
            ct = s.callret(n)
            if s.T(n).k != 'rec' and not (ct is not None and ct.k == 'ptr' and ct.lref): return s.totemp(n)   # value bound to a reference
            return ('mem', s.call(n), s.T(n))
        if k == 'ConditionalOperator':
            c, a, b = n['inner']; return ('mem', (f'{P(s.c(c), 3)} ? {P(s.addr(a), 3)} : {P(s.addr(b), 2)}', 2, None), s.T(n))
        if k == 'BinaryOperator' and n['opcode'] == '=' :
            if s.T(n).k == 'rec': return ('mem', s.e(n), s.T(n))
            x = s.lv(n['inner'][0])
            if x[0] == 'loc': s.prestmt(s.store(x, s.e(n['inner'][1])[0])[0] + ';', n); return x
            if x[0] == 'bit': a, b = s.dup(n['inner'][0]); s.prestmt(s.store(a, s.e(n['inner'][1])[0])[0] + ';', n); return b
            return ('mem', (s.st(x[2], x[1], s.e(n['inner'][1])[0], True), 16, None), x[2])
        if k == 'BinaryOperator' and n['opcode'] == ',':
            l = s.e(n['inner'][0]); return ('mem', (f'last({l[0]}, {s.addr(n["inner"][1])[0]})', 16, None), s.T(n))
        if k in ('ImplicitCastExpr', 'CStyleCastExpr', 'CXXStaticCastExpr', 'CXXFunctionalCastExpr', 'CXXReinterpretCastExpr', 'CXXConstCastExpr'):
            ck = n.get('castKind')
            if ck in ('LValueBitCast', 'NoOp'): return s.lv(n['inner'][0])[:2] + (s.T(n),)
            if ck in ('UncheckedDerivedToBase', 'DerivedToBase'): return ('mem', s.addr(n['inner'][0]), s.T(n))
            if ck in ('ConstructorConversion', 'LValueToRValue', 'UserDefinedConversion') and s.T(n).k == 'rec': return ('mem', s.addr(n['inner'][0]), s.T(n))
            t = s.T(n)
            if t.k != 'rec': return s.totemp(n)
        if k in ('CXXConstructExpr', 'CXXTemporaryObjectExpr', 'InitListExpr'):
            t = s.T(n); o = s.slot(t); a = (f'fp + {o}', 11, None); l = []; s.init(t, n, a, l, None, False)
            for x in l: s.prestmt(x, n)
            return ('mem', a, t)
        if k == 'CXXThisExpr': return ('mem', ('this_', 16, None), s.T(n).to)
        if k in ('CXXDefaultArgExpr',) and n.get('inner'): return s.lv(n['inner'][0])
        if k in ('IntegerLiteral', 'CharacterLiteral', 'BinaryOperator', 'FloatingLiteral', 'UnaryOperator', 'CXXBoolLiteralExpr', 'CXXNullPtrLiteralExpr', 'ImplicitValueInitExpr'): return s.totemp(n)
        s.uns(n, 'lvalue')
    def totemp(s, n):
        t = s.T(n); o = s.slot(t); return ('mem', (f'{s.st(t, ("fp + %d" % o, 11, None), s.e(n)[0], True)}', 16, None), t)
    def prestmt(s, x, n):
        if s.pre is None: s.uns(n, 'needs pre statement')
        s.pre.append(x)
    def addr(s, n):
        x = s.lv(n)
        if x[0] != 'mem': 
            if x[0] == 'fn': return (x[1], 16, None)
            s.uns(n, 'address of ' + x[0])
        return x[1]
    def index(s, b, y, t, sign):
        z = sizeof(t); v = s.u.fold(y)
        op = ' + ' if sign > 0 else ' - '
        if v is not None:
            if v == 0: return b
            if t.k == 'rec' : return (P(b, 11) + f'{op}{v if v >= 0 else "(%d)" % v} * ' + s.sz(t), 11, None)
            v *= z
            if v < 0: v = -v; op = ' - ' if sign > 0 else ' + '
            i = s.e(y)[0]
            if z != 1 or not re.fullmatch(r'0x[0-9a-fA-F]+|[\w.]+', i): i = str(v)
            elif y['kind'] and re.match(r'-', i): i = str(v)
            return (P(b, 11) + op + i, 11, None)
        x = s.e(y)
        if jt(s.T(y)) == 'J': x = ('(int) ' + P(x, 14), 13, None)
        if z != 1: x = (P(x, 12) + ' * ' + (s.sz(t) if t.k == 'rec' or (t.k == 'arr' and not s.sz(t).isdigit()) else str(z)), 12, None)
        if t.k == 'arr' and ' * ' in s.sz(t) and z != 1: x = (P(s.e(y) if jt(s.T(y)) != 'J' else x, 12) + f' * ({s.sz(t)})', 12, None)
        return (P(b, 11) + op + P(x, 12), 11, None)
    def ld(s, t, a):
        k = t.k
        if k == 'int':
            f = 'ld64' if t.size == 8 else 'ld32' if t.size == 4 else ('ldu' if not t.signed else 'lds') + str(t.size * 8)
        elif k == 'float': f = 'ldf64' if t.size == 8 else 'ldf32'
        elif k == 'ptr': f = 'ld32'
        else: return a     # aggregate: address
        return (f'{f}({a[0]})', 16, rng(t))
    def st(s, t, a, v, addr=False):
        k = t.k
        f = {'int': f'st{t.size * 8}', 'ptr': 'st32'}.get(k) or f'stf{t.size * 8}'
        return f'{f}{"a" if addr else ""}({a[0]}, {v})'
    def load(s, l):
        if l[0] == 'loc': return (l[1], 16, rng(l[2]))
        if l[0] == 'mem': return s.ld(l[2], l[1])
        if l[0] == 'fn': return (l[1], 16, None)
        f = l[2]; t = f.t; w = f.width; c = s.ld(I(t.size, False) if t.size < 8 else t, l[1])[0]
        if t.size == 8: return (f'getbits64({l[1][0]}, {f.bit}, {w}, {str(t.signed).lower()})', 16, rng(t))
        if t.signed: return (f'{c} << {32 - f.bit - w} >> {32 - w}', 10, (-(1 << w - 1), (1 << w - 1) - 1))
        r = (0, (1 << w) - 1)
        if f.bit: c = f'{c} >>> {f.bit}'
        return (f'({c}) & {hex((1 << w) - 1)}' if f.bit else f'{c} & {hex((1 << w) - 1)}', 7, r)
    def store(s, l, v):
        """code storing v (code string), value = v"""
        if l[0] == 'loc': return (f'{l[1]} = {v}', 1, rng(l[2]))
        if l[0] == 'mem': return (s.st(l[2], l[1], v), 16, rng(l[2]))
        f = l[2]; z = f.t.size * 8
        if z == 64: return (f'setbits64({l[1][0]}, {f.bit}, {f.width}, {v})', 16, rng(f.t))
        return (f'setbits{z}({l[1][0]}, {f.bit}, {f.width}, {v})', 16, None)
    def pure(s, n):
        for x in walk(n):
            if x['kind'] in ('CallExpr', 'CompoundAssignOperator', 'CXXMemberCallExpr', 'CXXOperatorCallExpr', 'CXXNewExpr', 'CXXDeleteExpr', 'StmtExpr', 'CXXConstructExpr') or (x['kind'] == 'BinaryOperator' and x['opcode'] == '=') or (x['kind'] == 'UnaryOperator' and x['opcode'] in ('++', '--')): return False
        return True
    def dup(s, n):
        """lvalue usable twice: (first, second)"""
        l = s.lv(n)
        if l[0] == 'loc' or s.pure(n): return l, l
        t = s.tmp(); return (l[0], (f'{t} = {l[1][0]}', 1, None), l[2]), (l[0], (t, 16, None), l[2])
    # ---------- conversions
    def conv(s, x, f, t):
        c, p, r = x
        if t.isbool: return x if r and r[0] >= 0 and r[1] <= 1 else (f'{P(x, 9)} != 0 ? 1 : 0', 2, (0, 1))
        if t.k != 'int' and t.k != 'float': t = U32 if t.k in ('ptr', 'arr', 'fn') else t
        if f.k not in ('int', 'float'): f = U32
        if f.k == 'int' and t.k == 'int':
            if f.size == 8:
                if t.size == 8: return (c, p, r if fits(r, t) else rng(t))
                if re.fullmatch(r'\d+L', c) and int(c[:-1]) < 1 << 31: x = (c[:-1], 16, r)
                else: x = ('(int) ' + P(x, 14), 13, r if fits(r, U32) or fits(r, S32) else FULL32)
                if t.size == 4: return (x[0], x[1], r if fits(r, t) else rng(t))
                c, p, r = x
            if t.size == 8:
                if re.fullmatch(r'\d+', c): return (c + 'L', 16, r)
                if r and r[1] >= 1 << 31 or r is None and not f.signed: return (f'{P(x, 7)} & 0xffffffffL', 7, r if r and r[0] >= 0 else rng(U32))
                return ('(long) ' + P(x, 14) if not c.startswith('-') else f'(long) ({c})', 13, r)
            if t.size == 4: return (c, p, r if fits(r, t) else rng(t))
            if fits(r, t): return x
            if t.signed: return (f'({"byte" if t.size == 1 else "short"}) ' + (P(x, 14) if not c.startswith('-') else f'({c})'), 13, rng(t))
            m = re.fullmatch(r'(.*) & (0x[0-9a-fA-F]+|\d+)', c) if p == 7 else None
            return (f'{P(x, 7)} & {"0xff" if t.size == 1 else "0xffff"}', 7, rng(t))
        if f.k == 'int':
            j = 'double' if t.size == 8 else 'float'
            if f.size == 8 and not f.signed and not (r and r[1] < 1 << 63): return (f'{"ul2d" if t.size == 8 else "ul2f"}({c})', 16, None)
            if f.size == 4 and not f.signed and not (r and r[1] < 1 << 31): return (f'({j}) ({P(x, 7)} & 0xffffffffL)', 13, None)
            return (f'({j}) ' + (P(x, 14) if not c.startswith('-') else f'({c})'), 13, None)
        if t.k == 'int':
            y = P(x, 14) if not c.startswith('-') else f'({c})'
            if t.size == 8: return (f'd2ul({c})', 16, None) if not t.signed else ('(long) ' + y, 13, None)
            if t.size == 4: return ('(int) ' + y, 13, rng(t)) if t.signed else ('(int) (long) ' + y, 13, rng(t))
            return s.conv(('(int) ' + y, 13, FULL32), S32, t)
        if t.size == f.size: return x
        return (f'({"double" if t.size == 8 else "float"}) ' + (P(x, 14) if not c.startswith('-') else f'({c})'), 13, None)
    # ---------- boolean context
    def c(s, n):
        n = strip(n); k = n['kind']
        if k == 'BinaryOperator':
            o = n['opcode']
            if o in ('&&', '||'):
                p = 4 if o == '&&' else 3
                a = s.c(n['inner'][0]); sv = s.pre; s.pre = None; b = s.c(n['inner'][1]); s.pre = sv
                return (f'{P(a, p)} {o} {P(b, p + 1)}', p, None)
            if o in ('==', '!=', '<', '>', '<=', '>='): return s.cmp(o, n)
        if k == 'UnaryOperator' and n['opcode'] == '!':
            a = s.c(n['inner'][0])
            m = re.fullmatch(r'(.*) (==|!=) (0|NULL)', a[0]) if a[1] == 8 else None
            if m and ' ? ' not in a[0]: return (f'{m.group(1)} {"!=" if m.group(2) == "==" else "=="} {m.group(3)}', 8, None)
            return ('!' + P(a, 14), 14, None)
        if k in ('ImplicitCastExpr', 'CStyleCastExpr', 'CXXFunctionalCastExpr', 'CXXStaticCastExpr') and n.get('castKind') in ('IntegralToBoolean', 'PointerToBoolean', 'FloatingToBoolean'): return s.c(n['inner'][0])
        if k == 'ImplicitCastExpr' and n.get('castKind') == 'IntegralCast' and s.T(n).size >= sizeof(s.T(n['inner'][0])): return s.c(n['inner'][0])
        if k == 'BinaryOperator' and n['opcode'] == ',' :
            a, b = n['inner']; y = s.c(b)
            if s.pure(a): return y
            if s.T(a).k == 'void': s.sx(a, s.prelist(n)); return y
            return (f'last({s.e(a)[0]}, {y[0]})', 16, None)
        v = s.u.fold(n)
        if v is not None: return ('true' if v else 'false', 16, None)
        if k == 'ConditionalOperator':
            c, a, b = n['inner']; sc = s.c(c); sv = s.pre; s.pre = None; x = s.c(a); y = s.c(b); s.pre = sv
            return (f'{P(sc, 3)} ? {P(x, 3)} : {P(y, 2)}', 2, None)
        x = s.e(n)
        if x[1] == 2 and x[0].endswith(' ? 1 : 0'): 
            y = x[0][:-8]; return (y, 3 if '||' in y else 4 if '&&' in y else 8, None)
        return (f'{P(x, 9)} != 0', 8, None)
    def prelist(s, n):
        if s.pre is None: s.uns(n, 'void comma in nested expression')
        return s.pre
    def cmp(s, o, n):
        x, y = n['inner']; t = s.T(x); a = s.e(x); b = s.e(y); p = 8 if o in ('==', '!=') else 9
        if t.k == 'int' and not t.signed and o not in ('==', '!='):
            lim = 1 << (63 if t.size == 8 else 31)
            if t.size >= 4 and not (a[2] and b[2] and a[2][1] < lim and b[2][1] < lim):
                if b[0] in ('0', '0L') and o == '>': return (f'{P(a, 9)} != 0', 8, None)
                return (f'{"Long" if t.size == 8 else "Integer"}.compareUnsigned({a[0]}, {b[0]}) {o} 0', 9, None)
        return (f'{P(a, p)} {o} {P(b, p + 1)}', p, None)
    # ---------- expressions
    def binop(s, o, a, b, t, sh=None):
        """integer / float arithmetic in type t"""
        if t.k == 'float': return (f'{P(a, 11 if o in "+-" else 12)} {o} {P(b, 12 if o in "+-" else 13)}', 11 if o in '+-' else 12, None)
        ra, rb = a[2] or rng(t), b[2] or rng(t); lim = 1 << (63 if t.size == 8 else 31); full = rng(t); r = None
        if o in ('+', '-', '*'):
            if o == '+': r = (ra[0] + rb[0], ra[1] + rb[1])
            elif o == '-': r = (ra[0] - rb[1], ra[1] - rb[0])
            else: z = [x * y for x in ra for y in rb]; r = (min(z), max(z))
            p = 12 if o == '*' else 11
            return (f'{P(a, p)} {o} {P(b, p + 1)}', p, r if full[0] <= r[0] and r[1] <= full[1] else full)
        if o in ('/', '%'):
            w = 'Long' if t.size == 8 else 'Integer'
            if not t.signed and not (ra[1] < lim and rb[1] < lim): return (f'{w}.{"divide" if o == "/" else "remainder"}Unsigned({a[0]}, {b[0]})', 16, (0, rb[1] - 1) if o == '%' else (0, ra[1] // max(1, rb[0])))
            r = full
            if ra[0] >= 0 and rb[0] > 0: r = (0, min(ra[1], rb[1] - 1)) if o == '%' else (0, ra[1] // rb[0])
            return (f'{P(a, 12)} {o} {P(b, 13)}', 12, r)
        if o == '<<':
            r = full
            if ra[0] >= 0 and 0 <= rb[0] and rb[1] < 64 and ra[1] << rb[1] <= full[1]: r = (ra[0] << rb[0], ra[1] << rb[1])
            return (f'{P(a, 10)} << {P(b, 11)}', 10, r)
        if o == '>>':
            u = not t.signed and ra[1] >= lim; r = full
            if 0 <= rb[0] and rb[1] < 64: r = (ra[0] >> rb[0] if ra[0] < 0 else ra[0] >> rb[1], ra[1] >> rb[0])
            return (f'{P(a, 10)} {">>>" if u else ">>"} {P(b, 11)}', 10, r)
        p = {'&': 7, '^': 6, '|': 5}[o]
        if o == '&':
            r = (0, min(x[1] for x in (ra, rb) if x[0] >= 0)) if ra[0] >= 0 or rb[0] >= 0 else full
        elif ra[0] >= 0 and rb[0] >= 0:
            r = (0, (1 << max(ra[1].bit_length(), rb[1].bit_length())) - 1)
        else: r = full
        if t.signed and r[1] > full[1]: r = full
        return (f'{P(a, p)} {o} {P(b, p + 1)}', p, r)
    def string(s, n):
        b, pf = cstring(n['value']); t = s.T(n); z = sizeof(t.to)
        if z == 1: return s.ue.strlit(b)
        x = b.decode('utf-8'); by = b''.join(ord(ch).to_bytes(z, 'little') for ch in x) + bytes(z - 1)
        return s.ue.strlit(by)
    def e(s, n):
        k = n['kind']; f = getattr(s, 'e_' + k, None)
        if f is None: s.uns(n, 'expr')
        return f(n)
    def e_ParenExpr(s, n): return s.e(n['inner'][0])
    e_ExprWithCleanups = e_ConstantExpr = e_CXXBindTemporaryExpr = e_ParenExpr
    def e_SubstNonTypeTemplateParmExpr(s, n): return s.e(n['inner'][-1])
    def e_MaterializeTemporaryExpr(s, n): return s.e(n['inner'][0])
    def e_CXXDefaultArgExpr(s, n): return s.e(n['inner'][0])
    def tok(s, n):
        l = n.get('M') or n.get('B')
        if not l: return ''
        return src(l[0])[l[1]:l[1] + l[2]].decode('latin-1')
    def e_IntegerLiteral(s, n):
        v = int(n['value']); t = s.T(n); k = s.tok(n); m = re.fullmatch(r'(0[xX][0-9a-fA-F]+|\d+)[uUlL]*', k)
        if m:
            d = m.group(1)
            try: ok = (int(d, 16) if d[:2] in ('0x', '0X') else int(d, 8) if len(d) > 1 and d[0] == '0' else int(d)) == v
            except ValueError: ok = False
            if ok and not (d[0] != '0' and v > 0x7fffffff):
                return (d + ('L' if t.size == 8 else ''), 16, (v, v))
        return lit(v, t)
    def e_CharacterLiteral(s, n):
        v = n['value']; 
        if 32 <= v < 127: c = chr(v); return ("'" + ('\\' if c in "'\\" else '') + c + "'", 16, (v, v))
        return lit(v if v < 1 << 31 else v - (1 << 32), S32)
    def e_CXXBoolLiteralExpr(s, n): return lit(1 if n['value'] in (True, 'true') else 0, S32)
    def e_CXXNullPtrLiteralExpr(s, n): return ('0', 16, (0, 0))
    e_GNUNullExpr = e_CXXNullPtrLiteralExpr
    def e_ImplicitValueInitExpr(s, n):
        t = s.T(n); return lit(0, t) if t.k in ('int', 'float') else ('0', 16, (0, 0))
    e_CXXScalarValueInitExpr = e_ImplicitValueInitExpr
    def e_FloatingLiteral(s, n):
        k = s.tok(n); t = s.T(n); m = re.fullmatch(r'((\d+\.?\d*|\.\d+)([eE][+-]?\d+)?)[fFlL]?', k)
        v = m.group(1) if m else n['value']
        try: d = float(n['value']); 
        except ValueError: s.uns(n, 'float ' + n['value'])
        if m and abs(float(v) - d) > abs(d) * 1e-6: v = n['value']
        if re.fullmatch(r'\d+', v): v += '.0'
        if v.endswith('.'): v += '0'
        v = re.sub(r'\.(?=[eE])', '.0', v)
        return (v + ('f' if t.size == 4 else ''), 16, None)
    def e_OffsetOfExpr(s, n):
        l = n.get('M') or n['B']; f = l if l[0].startswith(NP2) else n['B']
        m = re.match(rb'\w+\s*\(\s*(?:struct\s+)?(\w+)\s*,\s*([\w.]+)\s*\)', src(f[0])[f[1]:f[1] + 300])
        if not m: f = n['B']; m = re.match(rb'\w+\s*\(\s*(?:struct\s+)?(\w+)\s*,\s*([\w.]+)\s*\)', src(f[0])[f[1]:f[1] + 300])
        if not m: m = re.search(rb'offsetof\s*\(\s*(?:struct\s+)?(\w+)\s*,\s*([\w.]+)\s*\)', src(f[0])[f[1]:f[1] + 300])  # in an argument of a macro
        if not m: s.uns(n, 'offsetof ' + repr(src(f[0])[f[1]:f[1] + 60]))
        r = s.u.ty.named(m.group(1).decode()).rec; c = []; o = 0
        for p in m.group(2).decode().split('.'):
            layout(r); x = [y for y in r.fields if y.name == p]
            if not x: s.uns(n, 'offsetof member ' + p)
            c.append(s.ue.rname(r) + '.' + jid(p)); o += x[0].off; r = x[0].t.rec
        return (' + '.join(c), 11 if len(c) > 1 else 16, (o, o))
    def e_StringLiteral(s, n): return (s.string(n), 16, None)
    def e_PredefinedExpr(s, n): return s.e(n['inner'][0])
    def e_UnaryExprOrTypeTraitExpr(s, n):
        v = s.u.sizeofexpr(n); t = s.T(n, 'argType') if 'argType' in n else s.T(n['inner'][0])
        if t.k in ('rec', 'arr') and n.get('name') == 'sizeof': c = s.sz(t); return (c, 12 if '*' in c else 16, (v, v))
        return (str(v), 16, (v, v))
    def e_DeclRefExpr(s, n):
        d = n['referencedDecl']
        if d['kind'] == 'EnumConstantDecl':
            v, ed, nm = s.u.enumc[d['id']]; rel = relof(ed['L'][0]) if ed.get('L') else None; t = s.T(n)
            if rel in s.ue.g.cname and s.ue.g.enumok((rel, nm)): return (s.ue.q(rel, s.ue.g.ename(nm)), 16, (v, v))
            return lit(v, S32)
        if d['kind'] in ('FunctionDecl', 'CXXMethodDecl'): return (s.ue.fptr(d), 16, None)
        l = s.lv(n)
        return s.load(l)
    def e_MemberExpr(s, n): return s.load(s.lv(n))
    e_ArraySubscriptExpr = e_MemberExpr
    def e_CompoundLiteralExpr(s, n): return s.load(s.lv(n))
    def e_CXXThisExpr(s, n): return ('this_', 16, None)
    def e_VAArgExpr(s, n): s.uns(n, 'va_arg')
    def cast(s, n):
        ck = n.get('castKind'); i = n['inner'][0]
        t = s.T(n)
        if ck == 'LValueToRValue':
            if t.k == 'rec': return s.addr(i)
            return s.load(s.lv(i))
        if ck in ('NoOp', 'BitCast', 'ConstructorConversion', 'UserDefinedConversion', 'CPointerToObjCPointerCast', 'LValueBitCast', 'Dependent'): return s.e(i) if ck != 'LValueBitCast' else s.load(s.lv(n))
        if ck == 'ArrayToPointerDecay': return s.addr(i)
        if ck in ('FunctionToPointerDecay', 'BuiltinFnToFnPtr'):
            j = strip(i)
            if j['kind'] == 'UnaryOperator' and j['opcode'] == '*': return s.e(j['inner'][0])
            return s.e(i)
        if ck in ('IntegralCast', 'IntegralToFloating', 'FloatingToIntegral', 'FloatingCast', 'BooleanToSignedIntegral'):
            v = s.u.fold(n) if ck == 'IntegralCast' else None
            x = s.e(i); f = s.T(i)
            if v is not None and (re.fullmatch(r'0x[0-9a-f]+L?|-?\d+L?', x[0])) and x[2] and x[2] != (v, v): return lit(v, t)
            return s.conv(x, f, t)
        if ck in ('IntegralToBoolean', 'PointerToBoolean', 'FloatingToBoolean'):
            x = s.c(i)
            if x[0] in ('true', 'false'): return ('1' if x[0] == 'true' else '0', 16, (0, 1))
            m = re.fullmatch(r'(.*) != 0', x[0]) if x[1] == 8 else None
            if ck == 'IntegralToBoolean' and jt(s.T(i)) == 'I':
                y = s.e(i)
                if y[2] and y[2][0] >= 0 and y[2][1] <= 1: return y
            return (f'{P(x, 3)} ? 1 : 0', 2, (0, 1))
        if ck == 'NullToPointer': return ('0', 16, (0, 0))
        if ck == 'IntegralToPointer': return s.conv(s.e(i), s.T(i), U32)
        if ck == 'PointerToIntegral': return s.conv(s.e(i), U32, t)
        if ck == 'ToVoid': return s.e(i)
        if ck in ('UncheckedDerivedToBase', 'DerivedToBase', 'BaseToDerived'):
            x = s.e(i) if t.k == 'ptr' else s.addr(i); f = s.T(i); a, b = (f, t) if ck != 'BaseToDerived' else (t, f)
            a = a.to if a.k == 'ptr' else a; b = b.to if b.k == 'ptr' else b
            o = baseoff(a.rec, b.rec)
            return x if not o else (P(x, 11) + (' + ' if ck != 'BaseToDerived' else ' - ') + str(o), 11, None)
        s.uns(n, 'cast ' + str(ck))
    e_ImplicitCastExpr = e_CStyleCastExpr = e_CXXStaticCastExpr = e_CXXFunctionalCastExpr = e_CXXReinterpretCastExpr = e_CXXConstCastExpr = cast
    def e_BinaryOperator(s, n):
        o = n['opcode']; x, y = n['inner']; t = s.T(n)
        if o == ',':
            if s.pure(x): return s.e(y)
            if s.T(x).k == 'void' or not s.isvalue(x): 
                s.sx(x, s.prelist(n)); return s.e(y)
            a = s.e(x); b = s.e(y); return (f'last({a[0]}, {b[0]})', 16, b[2])
        if o == '=':
            if t.k == 'rec':
                a = s.addr(x); b = s.recval(y); return (f'copy({a[0]}, {b[0]}, {s.sz(t)})', 16, None)
            l = s.lv(x); v = s.e(y); r = s.store(l, v[0]); return (r[0], r[1], v[2] or r[2])
        if o in ('&&', '||', '==', '!=', '<', '>', '<=', '>='):
            c = s.c(n); return (f'{P(c, 3)} ? 1 : 0', 2, (0, 1))
        tx, ty = s.T(x), s.T(y)
        if t.k == 'ptr':
            if tx.k == 'ptr': return s.index(s.e(x), y, tx.to, 1 if o == '+' else -1)
            return s.index(s.e(y), x, ty.to, 1)
        if tx.k == 'ptr' and ty.k == 'ptr':
            z = sizeof(tx.to); a, b = s.e(x), s.e(y); c = f'{P(a, 11)} - {P(b, 12)}'
            return (f'({c}) / {s.sz(tx.to)}', 12, None) if z != 1 else (c, 11, None)
        v = s.u.fold(n) if n['kind'] == 'BinaryOperator' and t.k == 'int' else None
        r = s.binop(o, s.e(x), s.e(y), t)
        return r if v is None else (r[0], r[1], (v, v))
    def isvalue(s, n):
        n = strip(n)
        if n['kind'] == 'CStyleCastExpr' and n.get('castKind') == 'ToVoid': return False
        if n['kind'] == 'BinaryOperator' and n['opcode'] == ',': return s.isvalue(n['inner'][1])
        return True
    def e_CompoundAssignOperator(s, n):
        o = n['opcode'][:-1]; x, y = n['inner']; t = s.T(n)
        if t.k == 'ptr':
            a, b = s.dup(x)
            if a[0] == 'loc':
                i = s.index(('', 16, None), y, t.to, 1)
                m = re.fullmatch(r' ([+-]) (.*)', i[0], re.S)
                if m: 
                    d = m.group(2) if o == '+' or m.group(1) == '-' else m.group(2)
                    sg = o if m.group(1) == '+' else ('-' if o == '+' else '+')
                    return (f'{a[1]} {sg}= {d}', 1, None)
                return (a[1], 16, None)
            return s.store(a, s.index(s.load(b), y, t.to, 1 if o == '+' else -1)[0])
        ct = s.u.T(n, 'computeLHSType'); rt = s.u.T(n, 'computeResultType')
        a, b = s.dup(x)
        if a[0] == 'loc' and t.k == ct.k and t.size == ct.size and t.size >= 4 and t.signed == ct.signed:
            r = s.e(y); lim = 1 << (63 if t.size == 8 else 31)
            if o == '>>': op = '>>=' if t.k == 'int' and t.signed else '>>>='
            elif o in ('/', '%') and t.k == 'int' and not t.signed: op = None
            else: op = o + '='
            if op: return (f'{a[1]} {op} {r[0]}', 1, rng(t))
        v = s.binop(o, s.conv(s.load(b), t, ct), s.e(y), rt)
        v = s.conv(v, rt, t); r = s.store(a, v[0]); return (r[0], r[1], v[2] or r[2])
    def incdec(s, n, val):
        o = n['opcode']; x = n['inner'][0]; t = s.T(n); post = n.get('isPostfix'); a, b = s.dup(x)
        z = sizeof(t.to) if t.k == 'ptr' else 1; zs = s.sz(t.to) if t.k == 'ptr' else '1'
        if t.isbool: return s.store(a, '1' if o == '++' else '0')
        if a[0] == 'loc' and (t.k != 'int' or t.size >= 4):
            if zs == '1': return (a[1] + o if post or not val else o + a[1], 15, rng(t))
            r = f'{a[1]} {o[0]}= {zs}'
            return (r, 1, None) if not post or not val else (f'({r}) {"-" if o == "++" else "+"} {zs}', 11, None)
        if a[0] == 'loc' and not val and False: return None
        nv = lambda q: s.conv(s.binop(o[0], s.load(q), (zs, 12 if '*' in zs else 16, (z, z)), t if t.k == 'float' or (t.k == 'int' and t.size == 8) else (S32 if t.k == 'int' and t.size < 4 else U32)), t if t.k != 'int' or t.size >= 4 else S32, t)[0]
        if not post or not val: return s.store(a, nv(b))
        return (f'first({s.load(a)[0]}, {s.store(b, nv(b))[0]})', 16, rng(t))
    def e_UnaryOperator(s, n):
        o = n['opcode']; x = n['inner'][0]; t = s.T(n)
        if o == '&':
            y = strip(x)
            if y['kind'] == 'DeclRefExpr' and y['referencedDecl']['kind'] in ('FunctionDecl', 'CXXMethodDecl'): return s.e(y)
            return s.addr(x)
        if o == '*': 
            if t.k == 'fn': return s.e(x)
            return s.load(s.lv(n))
        if o in ('++', '--'): return s.incdec(n, True)
        if o == '!': c = s.c(n); return (f'{P(c, 3)} ? 1 : 0', 2, (0, 1))
        if o in ('__extension__', '+'): return s.e(x)
        a = s.e(x); v = s.u.fold(n)
        r = (v, v) if v is not None else (rng(t) if t.k == 'int' else None)
        if v is None and o == '-' and a[2] and t.k == 'int' and t.signed: r = (-a[2][1], -a[2][0]) if a[2][0] > -1 << 31 else rng(t)
        if v is None and o == '~' and a[2] and t.k == 'int' and t.signed and fits(a[2], t): r = (~a[2][1], ~a[2][0])
        c = P(a, 14)
        if c.startswith('-'): c = f'({c})'
        return (o + c, 14, r)
    def e_ConditionalOperator(s, n):
        c, a, b = n['inner']; sc = s.c(c); sv = s.pre; s.pre = None
        x = s.e(a) if s.T(n).k != 'rec' else s.recval(a); y = s.e(b) if s.T(n).k != 'rec' else s.recval(b); s.pre = sv
        r = (min(x[2][0], y[2][0]), max(x[2][1], y[2][1])) if x[2] and y[2] else None
        return (f'{P(sc, 3)} ? {P(x, 3)} : {P(y, 2)}', 2, r)
    def e_StmtExpr(s, n): s.uns(n, 'stmt expr')
    def recval(s, n):
        """address of a record value"""
        m = strip(n)
        if m['kind'] in ('CXXConstructExpr',) and len(m.get('inner', [])) == 1 and s.trivialcopy(m): return s.recval(m['inner'][0])
        return s.addr(n)
    def e_InitListExpr(s, n):
        t = s.T(n)
        if t.k == 'rec': return s.addr(n)
        i = n.get('inner', []); return s.e(i[0]) if i else lit(0, t) if t.k in ('int', 'float') else ('0', 16, (0, 0))
    # ---------- calls
    def e_CallExpr(s, n):
        x = s.call(n); t = s.T(n)
        ct = s.callret(n)
        if ct is not None and ct.k == 'ptr' and ct.lref: return s.ld(t, x) if t.k != 'rec' else x
        return x
    e_CXXMemberCallExpr = e_CXXOperatorCallExpr = e_CallExpr
    def callret(s, n):
        c = strip(n['inner'][0])
        while c['kind'] == 'ImplicitCastExpr' and c.get('castKind') in ('FunctionToPointerDecay', 'BuiltinFnToFnPtr'): c = strip(c['inner'][0])
        if c['kind'] == 'DeclRefExpr' and c['referencedDecl']['id'] in s.u.decl: 
            d = s.u.decl[c['referencedDecl']['id']]
            if d['kind'] in ('FunctionDecl', 'CXXMethodDecl'): return fntype(s.u, d).ret
        if c['kind'] == 'MemberExpr' and c['referencedMemberDecl'] in s.u.decl: return fntype(s.u, s.u.decl[c['referencedMemberDecl']]).ret
        return None
    def args(s, l, ft):
        r = []
        for i, a in enumerate(l):
            p = ft.args[i] if ft and i < len(ft.args) else None
            if p is not None and p.k == 'ptr' and p.lref: r.append(s.addr(a))
            elif s.T(a).k == 'rec': r.append(s.recval(a))
            else: r.append(s.e(a))
        return r
    def finish(s, code, ft, t, al, al0, sig, named):
        """complete an argument list"""
        cs = [x[0] for x in al]
        if ft.var:
            k = len(ft.args); extra = cs[k:]; cs = cs[:k]; cs.append('va(' + ', '.join(extra) + ')' if extra else '0')
        if ft.ret.k == 'rec':
            o = s.slot(ft.ret); cs.append(f'fp + {o}')
        return cs
    BUILT = {'__builtin_huge_val': 'Double.POSITIVE_INFINITY', '__builtin_inff': 'Float.POSITIVE_INFINITY', '__builtin_inf': 'Double.POSITIVE_INFINITY', '__builtin_huge_valf': 'Float.POSITIVE_INFINITY'}
    def call(s, n):
        i = n['inner']; c = strip(i[0]); al = i[1:]
        while c['kind'] == 'ImplicitCastExpr' and c.get('castKind') in ('FunctionToPointerDecay', 'BuiltinFnToFnPtr') : c = strip(c['inner'][0])
        t = s.T(n)
        if c['kind'] == 'UnaryOperator' and c['opcode'] == '*' and s.T(c).k == 'fn': c = strip(c['inner'][0])
        if c['kind'] == 'MemberExpr' and c.get('referencedMemberDecl') in s.u.decl and s.u.decl[c['referencedMemberDecl']]['kind'].startswith('CXX'): return s.mcall(n, c, al)
        if c['kind'] == 'DeclRefExpr' and c['referencedDecl']['kind'] in ('FunctionDecl', 'CXXMethodDecl'):
            d = c['referencedDecl']; nm = d['name']
            if nm in ('__builtin_memcpy', '__builtin_memset', '__builtin_memmove'): d = {**d, 'name': nm[10:], 'id': ''}; nm = d['name']
            if nm in s.BUILT: return (s.BUILT[nm], 16, None)
            if nm.startswith('__builtin_nan'): return ('Float.NaN' if nm.endswith('f') else 'Double.NaN', 16, None)
            if nm == '__builtin_clz': return (f'Integer.numberOfLeadingZeros({s.e(al[0])[0]})', 16, (0, 32))
            if nm == '__builtin_clzll': return (f'Long.numberOfLeadingZeros({s.e(al[0])[0]})', 16, (0, 64))
            if nm == '__builtin_expect': return s.e(al[0])
            if nm == '__builtin_unreachable': return ('unreachable()', 16, None)
            if nm == '__j_va_start': return (f'st32({s.e(al[0])[0]}, va)', 16, None)
            if nm == 'setjmp':
                if s.setj is None: return ('0', 16, (0, 0))
                s.setj = s.e(al[0])[0]; return ('jmp_', 16, None)
            dd = s.u.decl.get(d['id'], d)
            if dd.get('_rec') is not None and dd.get('storageClass') != 'static': # operator call: object first
                ft = fntype(s.u, dd); o = s.addr(al[0]); 
                if nm == 'operator=' and (body(s.defn(dd)) is None or trivialrec(dd['_rec'])): return (f'copy({o[0]}, {s.addr(al[1])[0]}, {s.sz(T("rec", rec=dd["_rec"]))})', 16, None)
                a = [o] + s.args(al[1:], ft); return (f'{s.ue.fcode(d)}({", ".join(s.finish(None, T("fn", ret=ft.ret, args=[VOID] + ft.args, var=ft.var), t, a, al, None, True))})', 16, rng(ft.ret))
            ft = fntype(s.u, dd); a = s.args(al, ft); sg = s.ue.fsig(d)
            cs = s.finish(None, ft, t, a, al, None, True)
            if sg is not None:
                want = sg.split('_')[1]; rt = sg[0]
                if len(want) != len(cs): cs = (cs + ['0'] * len(want))[:len(want)]
                have = (''.join(jt(x) for x in ft.args) if ft.args or not al else ''.join(jt(s.T(x)) for x in al)) + ('I' if ft.var else '') + ('I' if ft.ret.k == 'rec' else '')
                for j, w in enumerate(want):
                    h = have[j] if j < len(have) else 'I'
                    if h != w: cs[j] = f'({JT[w]}) ({cs[j]})'
                cc = f'{s.ue.fcode(d)}({", ".join(cs)})'
                if rt != jt(ft.ret):
                    if ft.ret.k == 'void': return (cc, 16, None)
                    if rt == 'V': s.uns(n, 'void function used as value ' + nm)
                    return (f'({JT[jt(ft.ret)]}) {cc}', 13, rng(ft.ret))
                return (cc, 16, rng(ft.ret) if ft.ret.k != 'rec' else None)
            return (f'{s.ue.fcode(d)}({", ".join(cs)})', 16, rng(ft.ret))
        if c['kind'] == 'MemberExpr' and 'bound member' in c['type']['qualType']: s.uns(n, 'method ' + c['name'])
        pt = s.T(c); ft = pt.to if pt.k == 'ptr' else pt
        if ft.k != 'fn': s.uns(n, 'callee type')
        f = s.e(c); a = s.args(al, ft); cs = s.finish(None, ft, t, a, al, None, False)
        if not ft.args and al and not ft.var: ft = T('fn', ret=ft.ret, args=[s.T(x) for x in al], var=False); cs = [x[0] for x in a]
        sg = sigof(ft.ret, ft.args) + ('I' if ft.var else ''); s.ue.sigs.add(sg); s.ue.cur.imp.add(PKG + '.rt.Fn')
        return (f'Fn.{sg}({f[0]}).call({", ".join(cs)})', 16, rng(ft.ret))
    def defn(s, d):
        if body(d) is not None: return d
        k = d.get('mangledName')
        for x in s.u.funcs:
            if x.get('mangledName') == k and body(x) is not None: return x
        return d
    def mcall(s, n, c, al):
        d = s.u.decl[c['referencedMemberDecl']]; ft = fntype(s.u, d)
        b = s.e(c['inner'][0]) if c['isArrow'] else s.addr(c['inner'][0])
        if d.get('storageClass') == 'static':
            return (f'{s.ue.fcode(d)}({", ".join(s.finish(None, ft, None, s.args(al, ft), al, None, True))})', 16, rng(ft.ret))
        if d['kind'] == 'CXXDestructorDecl': return s.dtorcall(d['_rec'], b)
        a = [b] + s.args(al, ft); ft2 = T('fn', ret=ft.ret, args=[PTR(VOID)] + ft.args, var=ft.var); cs = s.finish(None, ft2, None, a, al, None, True)
        r = d['_rec']; sl = vslot(s.u, r, d)
        qual = s.qualified(c)
        if sl is not None and not qual:
            sg = sigof(ft2.ret, ft2.args); s.ue.sigs.add(sg); s.ue.cur.imp.add(PKG + '.rt.Fn')
            o = cs[0]
            if not re.fullmatch(r'\w+', o): t = s.tmp(); cs[0] = t; return (f'Fn.{sg}(ld32(ld32({t} = {o}) + {sl * 4})).call({", ".join(cs)})', 16, rng(ft.ret))
            return (f'Fn.{sg}(ld32(ld32({o}) + {sl * 4})).call({", ".join(cs)})', 16, rng(ft.ret))
        return (f'{s.ue.fcode(d)}({", ".join(cs)})', 16, rng(ft.ret))
    def qualified(s, c):
        b = c.get('B'); e = c.get('E')
        if not b or not e or c.get('M'): return False
        t = src(b[0])[b[1]:e[1]]
        return re.search(rb'::\s*~?$', t) is not None
    def dtorcall(s, r, b):
        d = finddtor(r)
        if d is None: return ('0', 16, None)
        sl = vslot(s.u, r, d) if r.poly else None
        if sl is not None: s.ue.sigs.add('V_I'); s.ue.cur.imp.add(PKG + '.rt.Fn'); return (f'Fn.V_I(ld32(ld32({b[0]}) + {sl * 4})).call({b[0]})', 16, None)
        if body(s.defn(d)) is None: return ('0', 16, None)
        return (f'{s.ue.fcode(d)}({b[0]})', 16, None)
    def e_CXXNewExpr(s, n):
        t = s.T(n).to; i = n.get('inner', []); s.ue.rt('Libc')
        if n.get('isArray'):
            c = s.e(i[0]); 
            if t.k == 'rec' and any(x['kind'] == 'CXXConstructorDecl' and not x.get('isImplicit') for x in t.rec.methods): s.uns(n, 'array new of class')
            return (f'Libc.calloc({c[0]}, {s.sz(t)})', 16, None)
        x = s.tmp(); 
        if t.k != 'rec': return (f'Libc.calloc(1, {s.sz(t)})', 16, None)
        l = []; ce = [y for y in i if y['kind'] in ('CXXConstructExpr', 'InitListExpr')]
        if ce: s.ctor(t.rec, ce[0], (x, 16, None), l)
        l = [y.rstrip(';') for y in l]
        a = f'{x} = Libc.calloc(1, {s.sz(t)})'
        if not l: return (f'{a}', 1, None)
        if len(l) != 1: s.uns(n, 'complex new')
        # constructors return void: wrap
        m = re.fullmatch(r'([\w.]+)\(' + x + r'(.*)', l[0], re.S)
        if not m: s.uns(n, 'new form ' + l[0][:60])
        return (f'last({a}, {m.group(1)}_new({x}{m.group(2)})', 16, None)
    def e_CXXDeleteExpr(s, n):
        s.uns(n, 'delete value')
    def trivialcopy(s, n):
        """copy/move construction without user code"""
        t = s.T(n); d = findctor(s.u, t.rec, n)
        if d is None or (d.get('isImplicit') and trivialrec(t.rec)): return True
        ps = params(d)
        if len(ps) != 1: return False
        p = s.u.T(ps[0]); 
        return p.k == 'ptr' and p.lref and p.to.k == 'rec' and p.to.rec is t.rec and (d.get('isImplicit') or d.get('explicitlyDefaulted')) is not None
    def ctor(s, r, n, a, l):
        """construct record r at address a from expression n"""
        if n['kind'] == 'InitListExpr': s.init(T('rec', rec=r), n, a, l, None, False); return
        i = n.get('inner', [])
        d = findctor(s.u, r, n)
        if len(i) == 1 and (d is None or s.trivialcopy(n)) and s.T(i[0]).k == 'rec':
            l.append(f'copy({a[0]}, {s.recval(i[0])[0]}, {s.sz(T("rec", rec=r))});'); return
        if d is None or (body(s.defn(d)) is None and not needsctor(r)):
            if n.get('zeroing') or n.get('requiresZeroInitialization'): l.append(f'fill({a[0]}, 0, {s.sz(T("rec", rec=r))});')
            if d is None and needsctor(r): s.uns(n, 'ctor? ' + str(r.name))
            return
        if n.get('zeroing'): l.append(f'fill({a[0]}, 0, {s.sz(T("rec", rec=r))});')
        ft = fntype(s.u, d); l.append(f'{s.ue.fcode(d)}({", ".join([a[0]] + [x[0] for x in s.args(i, ft)])});')
    def e_CXXConstructExpr(s, n): return s.addr(n)
    e_CXXTemporaryObjectExpr = e_CXXConstructExpr
    # ---------- initializers
    def cbytes(s, t, n):
        """constant bytes of an initializer or None"""
        if n is None or n['kind'] == 'ImplicitValueInitExpr': return bytes(sizeof(t))
        if t.k in ('int', 'ptr'):
            v = s.u.fold(n)
            if t.k == 'ptr' and v != 0: return None
            return None if v is None else (int(v) & (1 << t.size * 8) - 1).to_bytes(t.size, 'little')
        if t.k == 'float':
            m = strip(n); sg = 1
            while m['kind'] in ('ImplicitCastExpr', 'CStyleCastExpr', 'UnaryOperator', 'ParenExpr'):
                if m['kind'] == 'UnaryOperator':
                    if m['opcode'] != '-': return None
                    sg = -sg
                m = m['inner'][0]
            if m['kind'] == 'FloatingLiteral': v = float(m['value']) * sg
            elif m['kind'] == 'IntegerLiteral': v = float(int(m['value'])) * sg
            else: return None
            return _st.pack('<d' if t.size == 8 else '<f', v)
        n = strip(n)
        if t.k == 'arr':
            if n['kind'] == 'StringLiteral':
                b, _ = cstring(n['value']); return (b + bytes(sizeof(t)))[:sizeof(t)] if sizeof(t.to) == 1 else None
            if n['kind'] != 'InitListExpr': return None
            l = n['array_filler'][1:] if 'array_filler' in n else n.get('inner', [])
            o = [s.cbytes(t.to, x) for x in l]
            if any(x is None for x in o): return None
            return (b''.join(o) + bytes(sizeof(t)))[:sizeof(t)]
        if t.k == 'rec':
            if n['kind'] != 'InitListExpr': return None
            layout(t.rec); o = bytearray(sizeof(t))
            for f, x in s.fields(t.rec, n):
                if f.width is not None: return None
                b = s.cbytes(f.t, x)
                if b is None: return None
                o[f.off:f.off + len(b)] = b
            return bytes(o)
        return None
    def fields(s, r, n):
        i = n.get('inner', [])
        if r.union:
            if not i: return []
            f = s.u.fieldof[n['field']['id']] if 'field' in n else r.fields[0]
            return [(f, i[0])]
        return list(zip([f for f in r.fields if f.name or f.width is None], i[len(r.bases):] if r.bases else i))
    def init(s, t, n, a, l, name, glob):
        """emit statements initialising storage at address a (zero-filled when global)"""
        if t.k in ('arr', 'rec'):
            n0 = n; n = strip(n)
            if n['kind'] == 'ImplicitValueInitExpr' or (n['kind'] == 'InitListExpr' and not n.get('inner') and 'array_filler' not in n):
                if not glob: l.append(f'fill({a[0]}, 0, {s.sz(t)});')
                return
        if t.k == 'arr':
            z = sizeof(t.to); tot = sizeof(t)
            if n['kind'] == 'StringLiteral':
                b, _ = cstring(n['value'])
                if z != 1: 
                    x = b.decode('utf-8'); b = b''.join(ord(ch).to_bytes(z, 'little') for ch in x)
                b = b[:tot]
                if not glob and len(b) < tot: l.append(f'fill({a[0]}, 0, {s.sz(t)});')
                if b: x, u8 = esc(b); l.append(f'{"stz" if u8 else "stz8"}({a[0]}, {x});')
                return
            if n['kind'] == 'CXXConstructExpr': 
                for i in range(t.n):
                    s.ctor(t.to.rec, n, s.off(a, i, t.to), l)
                return
            if n['kind'] != 'InitListExpr': s.uns(n, 'array init')
            el = n['array_filler'][1:] if 'array_filler' in n else n.get('inner', [])
            if glob and name and tot >= 1024:
                b = s.cbytes(t, n)
                if b is not None and not any(b): return
                if b is not None and (tot >= 8192 or len(el) * (1 if t.to.k != 'rec' else len(t.to.rec.fields)) >= 1024):
                    rn = f'{s.ue.cur.name}.{name}.bin'; s.ue.cur.res[rn] = b; l.append(f'load({a[0]}, "{rn}", {len(b)});'); return
            if not glob and (len(el) < t.n or any(strip(x)['kind'] == 'ImplicitValueInitExpr' for x in el)): l.append(f'fill({a[0]}, 0, {s.sz(t)});')
            if t.to.k in ('int', 'ptr', 'float'):
                v = [s.e(x) if x['kind'] != 'ImplicitValueInitExpr' else ('0', 16, (0, 0)) for x in el]
                while v and glob and v[-1][0] in ('0', '0L', '0.0'): v.pop()
                if len(v) >= 3 or glob and v:
                    f = {1: 'init8', 2: 'init16', 4: 'init32', 8: 'init64'}[t.to.size] if t.to.k != 'float' else f'initf{t.to.size * 8}'
                    st = 256
                    for i in range(0, len(v), st):
                        ch = v[i:i + st]
                        if all(x[0] in ('0', '0L') for x in ch) and glob: continue
                        rows = [', '.join(x[0] for x in ch[j:j + 16]) for j in range(0, len(ch), 16)]
                        l.append(f'{f}({s.off(a, i, t.to)[0]},' + ('\n        ' if len(rows) > 1 else ' ') + ',\n        '.join(rows) + ');')
                else:
                    for i, x in enumerate(v): l.append(s.st(t.to, s.off(a, i, t.to), x[0]) + ';')
                return
            for i, x in enumerate(el):
                s.init(t.to, x, s.off(a, i, t.to), l, None, glob)
            return
        if t.k == 'rec':
            if n['kind'] == 'InitListExpr':
                fl = s.fields(t.rec, n)
                if not glob and (t.rec.union or any(f.width is not None or f.t.k in ('rec', 'arr') for f in t.rec.fields) or any(strip(x)['kind'] == 'ImplicitValueInitExpr' for f, x in fl)): 
                    l.append(f'fill({a[0]}, 0, {s.sz(t)});'); glob = True
                for f, x in fl:
                    if strip(x)['kind'] == 'ImplicitValueInitExpr': continue
                    fa = (P(a, 11) + ' + ' + s.ue.rname(t.rec) + '.' + jid(f.name), 11, None) if f.name else (P(a, 11) + f' + {f.off}', 11, None) if f.off else a
                    if f.width is not None: l.append(s.store(('bit', fa, f), s.e(x)[0])[0] + ';')
                    elif f.t.k == 'ptr' and f.t.lref: l.append(f'st32({fa[0]}, {s.addr(x)[0]});')
                    else: s.init(f.t, x, fa, l, None, glob)
                return
            if n['kind'] in ('CXXConstructExpr', 'CXXTemporaryObjectExpr'): s.ctor(t.rec, n, a, l); return
            if n['kind'] == 'CXXDefaultInitExpr': s.uns(n, 'default init')
            l.append(f'copy({a[0]}, {s.recval(n0)[0]}, {s.sz(t)});'); return
        v = s.e(n)
        if glob and v[0] in ('0', '0L', '0.0', '0.0f'): return
        l.append(s.st(t, a, v[0]) + ';')
    def off(s, a, i, t):
        if i == 0: return a
        z = s.sz(t); return (P(a, 11) + (f' + {i * int(z)}' if z.isdigit() else f' + {i} * {z}'), 11, None)
    # ---------- statements
    def sx(s, n, out):
        """expression statement(s) appended to out"""
        n = strip(n); k = n['kind']
        if k == 'BinaryOperator' and n['opcode'] == ',':
            s.sx(n['inner'][0], out); s.sx(n['inner'][1], out); return
        if k in ('CStyleCastExpr', 'CXXStaticCastExpr', 'CXXFunctionalCastExpr') and n.get('castKind') == 'ToVoid': return s.sx(n['inner'][0], out)
        if k == 'ImplicitCastExpr' and n.get('castKind') in ('LValueToRValue', 'IntegralCast', 'NoOp', 'BitCast') : return s.sx(n['inner'][0], out)
        if k in ('CallExpr', 'CXXMemberCallExpr') and s.T(n).k == 'void' or not s.pure(n):
            sv = s.pre; s.pre = out
            try:
                if k == 'ConditionalOperator':
                    c, a, b = n['inner']; cc = s.c(c); x = []; y = []; s.sx(a, x); s.sx(b, y)
                    if x: out.append(f'if ({cc[0]}) {{'); out += ['    ' + q for q in x]
                    if y: out.append('} else {' if x else f'if (!({cc[0]})) {{'); out += ['    ' + q for q in y]
                    if x or y: out.append('}')
                    return
                if k == 'BinaryOperator' and n['opcode'] in ('&&', '||'):
                    c = s.c(n['inner'][0]); x = []; s.sx(n['inner'][1], x)
                    if not x: x = []; s.sx(n['inner'][0], out); return
                    out.append(f'if ({c[0] if n["opcode"] == "&&" else "!" + P(c, 14)}) {{'); out += ['    ' + q for q in x]; out.append('}'); return
                if k == 'UnaryOperator' and n['opcode'] in ('++', '--'): out.append(s.incdec(n, False)[0] + ';'); return
                if k == 'CXXDeleteExpr':
                    i = n['inner'][0]; t = s.T(i).to; x = s.e(i)
                    if not re.fullmatch(r'\w+', x[0]): v = s.tmp(); out.append(f'{v} = {x[0]};'); x = (v, 16, None)
                    if t.k == 'rec' and not n.get('isArray'):
                        d = s.dtorcall(t.rec, x)
                        if d[0] != '0': out.append(f'if ({x[0]} != 0) {d[0]};')
                    s.ue.rt('Libc'); out.append(f'Libc.free({x[0]});'); return
                if k == 'StmtExpr':
                    sl = s.lines; si = s.ind; s.lines = []; s.ind = 0; s.stmt(n['inner'][0]); r = s.lines; s.lines = sl; s.ind = si; out += r; return
                x = s.e(n)
                c = x[0]
                if re.match(r'\((int|long|double|float)\) [\w.]+\(', c): c = re.sub(r'^\(\w+\) ', '', c)
                if (k in ('BinaryOperator', 'CompoundAssignOperator') and (x[1] in (1, 16) and not re.fullmatch(r'\w+', c))) or (k in ('CallExpr', 'CXXMemberCallExpr', 'CXXOperatorCallExpr') and x[1] == 16 and c.endswith(')') and not re.fullmatch(r'\w+|0', c)): out.append(c + ';')
                elif re.fullmatch(r'\w+', c): pass
                else: out.append(f'var _ = {c};')
            finally: s.pre = sv
    def comments_between(s, a, b, f):
        if b <= a or b - a > 6000: return []
        return comments(dec(src(f)[a:b]))
    def stmt(s, n):
        """emit statement; returns True when it can complete normally"""
        f = getattr(s, 's_' + n['kind'], None)
        if f: return f(n)
        if n['kind'].endswith(('Expr', 'Operator', 'Literal')) or n['kind'] in ('ExprWithCleanups',):
            o = []; s.sx(n, o)
            for x in o: s.w(x)
            return not s.noret(n)
        s.uns(n, 'stmt')
    def noret(s, n):
        n = strip(n)
        if n['kind'] == 'CallExpr':
            c = strip(n['inner'][0])
            while c['kind'] == 'ImplicitCastExpr': c = strip(c['inner'][0])
            if c['kind'] == 'DeclRefExpr' and c['referencedDecl']['name'] in ('longjmp', '__builtin_unreachable'):
                s.w('throw unreachable();'); return True
        return False
    def s_NullStmt(s, n): return True
    def s_AttributedStmt(s, n): return s.stmt(n['inner'][-1])
    def block(s, n, extra=None):
        """emit n as braced body content"""
        s.ind += 1; s.active.append(set())
        r = s.compound(n) if n['kind'] == 'CompoundStmt' else s.stmt(n)
        s.active.pop(); s.ind -= 1; return r
    def s_CompoundStmt(s, n):
        if not n.get('inner'): return True
        s.w('{'); r = s.block(n); s.w('}'); return r
    def labels(s, n):
        """labels directly attached to statement n"""
        r = []
        while n['kind'] in ('LabelStmt', 'CaseStmt', 'DefaultStmt', 'AttributedStmt'):
            if n['kind'] == 'LabelStmt': r.append(n['declId'])
            n = n['inner'][-1]
        return r
    def compound(s, n, hoisted=False):
        l = n.get('inner', [])
        lab = {}
        for i, x in enumerate(l):
            for q in s.labels(x): lab[q] = i
        used = {}
        if lab:
            for i, x in enumerate(l):
                for y in walk(x):
                    if y['kind'] == 'GotoStmt' and y['targetLabelDeclId'] in lab: used.setdefault(y['targetLabelDeclId'], []).append(i)
        end = n.get('E')
        if not used: return s.seq(l, n)
        # labels in play
        s.hoist(l)
        fwd = all(max(v) < lab[q] for q, v in used.items())
        if fwd:
            marks = sorted(set(lab[q] for q in used)); names = {}
            for m in marks:
                s.nlab += 1; names[m] = f'L{s.nlab}'
                for q in used:
                    if lab[q] == m: s.jumps.append(('lab', q, names[m])); 
            for m in reversed(marks): s.w(f'{names[m]}: {{'); s.ind += 1
            pos = 0; alive = True
            for m in marks:
                alive = s.seq(l[pos:m], n, pos == 0, l[pos - 1] if pos else None); s.ind -= 1; s.w('}'); alive = True; pos = m
            r = s.seq(l[pos:], n, False, l[pos - 1])
            for q in used: s.jumps = [j for j in s.jumps if not (j[0] == 'lab' and j[1] == q)]
            return r
        # general state machine
        marks = sorted(set(lab[q] for q in used)); s.nlab += 1; g = s.nlab; s.w(f'int goto{g} = 0;'); s.w(f'G{g}: for (;;) {{'); s.ind += 1; s.w(f'switch (goto{g}) {{'); s.w('case 0:')
        st = {m: i + 1 for i, m in enumerate(marks)}
        for q in used: s.jumps.append(('gsm', q, g, st[lab[q]]))
        ent = {'kind': 'gsm', 'label': None}; s.jumps.append(ent)
        pos = 0; alive = True
        s.ind += 1
        for m in marks + [len(l)]:
            if m > pos or pos == 0: alive = s.seq(l[pos:m], n, pos == 0, l[pos - 1] if pos else None)
            if m < len(l): s.ind -= 1; s.w(f'case {st[m]}:'); s.ind += 1; alive = True
            pos = m
        s.ind -= 1; s.w('}')
        s.jumps = [j for j in s.jumps if j is not ent and not (isinstance(j, tuple) and j[0] == 'gsm' and j[2] == g)]
        if alive: s.w('break;')
        s.ind -= 1; s.w('}')
        return alive
    def hoist(s, l):
        for x in l:
            while x['kind'] in ('CaseStmt', 'DefaultStmt', 'LabelStmt'): x = x['inner'][-1]
            if x['kind'] == 'DeclStmt':
                for d in x['inner']:
                    if d['kind'] == 'VarDecl' and d.get('storageClass') != 'static': s.declare(d, True)
    def seq(s, l, parent, first=True, prev=None):
        alive = True; pe = None
        if parent.get('B') and first: pe = (parent['B'][0], parent['B'][1] + 1)
        elif prev and prev.get('E'): pe = (prev['E'][0], prev['E'][1] + prev['E'][2])
        for x in l:
            if x.get('B') and pe and x['B'][0] == pe[0]:
                cm = s.comments_between(pe[1], x['B'][1], pe[0])
                if alive or x['kind'] in ('LabelStmt', 'CaseStmt', 'DefaultStmt'):
                    for c in cm: s.w('// ' + c)
            if x.get('E'): pe = (x['E'][0], x['E'][1] + x['E'][2])
            if not alive:
                if x['kind'] in ('LabelStmt',): pass    # unused label after jump: unreachable in java as well
                if x['kind'] not in ('CaseStmt', 'DefaultStmt'): 
                    if s.haslabel(x): alive = True
                    else: continue
            alive = s.stmt(x)
        return alive
    def haslabel(s, x):
        return x['kind'] == 'LabelStmt' and x['declId'] in s.refl and any((isinstance(j, tuple) and j[1] == x['declId']) for j in s.jumps)
    def s_DeclStmt(s, n):
        for d in n['inner']:
            if d['kind'] != 'VarDecl': continue
            if d.get('storageClass') == 'extern': continue
            if d.get('storageClass') == 'static':
                nm = jid(s.d['name'].replace('~', 'd').replace('operator', 'op') + '_' + d['name']); i = 2
                while nm in s.ue.vn: nm = f'{nm}_{i}'; i += 1
                s.ue.vn[nm] = 1
                t = s.T(d); big = t.k in ('arr', 'rec'); prom = not big and not s.ue.g.taken(s.u.rel, d['name'], True)
                d2 = dict(d); fx = F(s.ue, None, None); fx.d = s.d; fx.vars = s.vars
                s.ue.global_(d2, nm, nm + '#', s.u.rel, fx)
                pr = s.ue.cur.fields[-1][1].rstrip(); promoted = 'alloc(' not in pr
                s.vars[d['id']] = ('loc' if promoted else 'mem', nm, t); continue
            s.declare(d, False)
        return True
    def localmem(s, d): return d['id'] in s.taken
    def declare(s, d, hoist):
        t = s.T(d); v = s.vars.get(d['id'])
        i = [c for c in d.get('inner', []) if 'Attr' not in c['kind']] if 'init' in d else []
        i = i[0] if i else None
        if t.k == 'ptr' and t.lref:
            if v is None: nm = s.newname(d['name']); s.vars[d['id']] = ('ref', nm, t.to); pre = 'int '
            else: nm = v[1]; pre = ''
            if hoist: s.w(f'int {nm} = 0;'); return
            s.wx(lambda: f'{pre}{nm} = {s.addr(i)[0]};'); return
        if t.k in ('arr', 'rec') or s.localmem(d):
            if v is None:
                if t.k == 'arr' and t.n is None: s.uns(d, 'vla')
                nm = s.newname(d['name'] if t.k in ('arr', 'rec') else d['name'] + '_p'); o = s.slot(t); s.vars[d['id']] = ('mem', nm, t); s.w(f'final int {nm} = fp + {o};')
            if hoist: return
            if i is not None:
                nm = s.vars[d['id']][1]; l = []; sv = s.pre; s.pre = l; s.init(t, i, (nm, 16, None), l, None, False); s.pre = sv
                for x in l:
                    for y in x.split('\n'): s.w(y)
            return
        j = JT[jt(t)]
        if v is None:
            nm = s.newname(d['name']); s.vars[d['id']] = ('loc', nm, t); pre = j + ' '
        else: nm = v[1]; pre = ''
        if hoist: s.w(f'{j} {nm} = 0;'); return
        if i is None:
            if pre: s.w(f'{j} {nm} = 0;')
            return
        s.wx(lambda: f'{pre}{nm} = {s.e(i)[0]};')
    def wx(s, f):
        sv = s.pre; s.pre = []; x = f(); p = s.pre; s.pre = sv
        for y in p: s.w(y)
        s.w(x)
    def cx(s, n):
        """condition with pre statements allowed"""
        sv = s.pre; s.pre = []; x = s.c(n); p = s.pre; s.pre = sv
        for y in p: s.w(y)
        return x[0]
    def s_IfStmt(s, n, chain=False):
        i = list(n['inner'])
        if n.get('hasVar') or n.get('hasInit'): s.uns(n, 'if with declaration')
        if n.get('isConstexpr'):
            v = s.u.fold(i[0])
            return s.stmt(i[1]) if v else (s.stmt(i[2]) if len(i) > 2 else True)
        c = s.cx(i[0]); th = i[1]; el = i[2] if len(i) > 2 else None
        s.w(f'if ({c}) {{'); a = s.block(th); b = True
        if el is not None and not (el['kind'] == 'NullStmt' or (el['kind'] == 'CompoundStmt' and not el.get('inner'))):
            if el['kind'] == 'IfStmt' and s.nopre(el['inner'][0]):
                # else-if chain
                mark = len(s.lines); b = s.s_IfStmt(el); s.lines[mark] = '    ' * s.ind + '} else ' + s.lines[mark].lstrip()
                return a or b
            s.w('} else {'); b = s.block(el)
        s.w('}'); return a or b
    def nopre(s, n):
        for x in walk(n):
            if x['kind'] in ('CompoundLiteralExpr', 'CXXConstructExpr') or (x['kind'] == 'BinaryOperator' and x['opcode'] == ','): return False
        return True
    def loop(s, head, body_, tail, inf, post=None):
        ent = {'kind': 'loop', 'label': None, 'brk': False, 'cont': None}; mark = len(s.lines); s.w(head); s.jumps.append(ent)
        if post:
            s.nlab += 1; cl = f'C{s.nlab}'; ent['cont'] = cl; ent['cused'] = False; m2 = len(s.lines); s.ind += 1; s.w(cl + ': {')
            alive = s.block(body_); s.w('}')
            if not ent['cused']: s.lines[m2] = s.lines[m2].replace(cl + ': {', '{')
            if alive or ent['cused']:
                for x in post: s.w(x)
            s.ind -= 1
        else: s.block(body_)
        s.jumps.pop(); s.w(tail)
        if ent['label']: s.lines[mark] = s.lines[mark].replace(head, ent['label'] + ': ' + head, 1)
        return ent
    def s_WhileStmt(s, n):
        c, b = n['inner'][-2:]; v = s.u.fold(c)
        if v == 0: return True
        if v: x = 'true'
        elif s.nopre(c): x = s.cx(c)
        else:
            # condition needs statements: evaluate inside the loop
            sv = s.pre; s.pre = []; x = s.c(c)[0]; p = s.pre; s.pre = sv
            if p:
                ent = {'kind': 'loop', 'label': None, 'brk': False, 'cont': None}; s.w('for (;;) {'); m = len(s.lines) - 1; s.ind += 1
                for y in p: s.w(y)
                s.w(f'if (!({x})) break;'); s.jumps.append(ent); s.ind -= 1; s.block(b); s.jumps.pop(); s.w('}')
                if ent['label']: s.lines[m] = s.lines[m].replace('for (', ent['label'] + ': for (', 1)
                return True
        ent = s.loop(f'while ({x}) {{', b, '}', bool(v)); return ent['brk'] if v else True
    def s_DoStmt(s, n):
        b, c = n['inner']; v = s.u.fold(c)
        ent = {'kind': 'loop', 'label': None, 'brk': False, 'cont': None, 'ct': False}
        if v == 0 and not any(x['kind'] in ('BreakStmt', 'ContinueStmt') for x in walk(b)): return s.s_CompoundStmt(b) if b['kind'] == 'CompoundStmt' else s.stmt(b)
        mark = len(s.lines); s.w('do {'); s.jumps.append(ent); alive = s.block(b); s.jumps.pop()
        if v is None:
            sv = s.pre; s.pre = []; x = s.c(c)[0]; p = s.pre; s.pre = sv
            if p:
                if ent['ct']: s.uns(n, 'do cond pre with continue')
                s.ind += 1
                for y in p: s.w(y)
                s.ind -= 1
        else: x = 'true' if v else 'false'
        s.w(f'}} while ({x});')
        if ent['label']: s.lines[mark] = s.lines[mark].replace('do {', ent['label'] + ': do {', 1)
        return ((alive or ent['ct']) and x != 'true') or ent['brk']
    def s_ForStmt(s, n):
        ini, cv, c, inc, b = n['inner']; s.active.append(set()); wrap = False; head = ''
        if ini:
            if ini['kind'] == 'DeclStmt':
                ds = ini['inner']; ts = [s.T(d) for d in ds]
                if all(t.k not in ('arr', 'rec') and not t.lref and d['id'] not in s.taken for t, d in zip(ts, ds)) and len(set(jt(t) for t in ts)) == 1 and all('init' in d and s.nopre(d) for d in ds):
                    p = []
                    for d, t in zip(ds, ts):
                        x = s.e(d['inner'][0])[0]; nm = s.newname(d['name']); s.vars[d['id']] = ('loc', nm, t); p.append(f'{nm} = {x}')
                    head = JT[jt(ts[0])] + ' ' + ', '.join(p)
                else: wrap = True; s.w('{'); s.ind += 1; s.stmt(ini)
            else:
                o = []; s.sx(ini, o)
                if all(re.fullmatch(r'[^{}\n]*;', x) and not x.startswith(('if ', 'var ')) for x in o): head = ', '.join(x[:-1] for x in o)
                else:
                    for x in o: s.w(x)
        v = s.u.fold(c) if c else 1; post = None
        if v == 0: x = 'false'
        elif v: x = ''
        else:
            sv = s.pre; s.pre = None
            try: x = s.c(c)[0]
            finally: s.pre = sv
        tl = ''
        if inc:
            o = []; s.sx(inc, o)
            if all(re.fullmatch(r'[^{}\n]*;', y) and not y.startswith(('if ', 'var ')) for y in o): tl = ', '.join(y[:-1] for y in o)
            else: post = o
        r = True
        if v != 0:
            ent = s.loop(f'for ({head}; {x}; {tl}) {{'.replace('; ; )', '; ; )'), b, '}', bool(v), post); r = ent['brk'] if v else True
        elif head and not head.startswith(('int ', 'long ', 'double ', 'float ')):
            for q in head.split(', ') if '(' not in head else [head]: s.w(q + ';')
        if wrap: s.ind -= 1; s.w('}')
        s.active.pop(); return r
    def s_SwitchStmt(s, n):
        if n.get('hasVar') or n.get('hasInit'): s.uns(n, 'switch decl')
        c, b = n['inner'][-2:]
        if b['kind'] != 'CompoundStmt': b = {'kind': 'CompoundStmt', 'inner': [b]}
        l = b.get('inner', []); s.hoist(l)
        sv = s.pre; s.pre = []; x = s.e(c); p = s.pre; s.pre = sv
        for y in p: s.w(y)
        if jt(s.T(c)) == 'J': x = ('(int) ' + P(x, 14), 13, None)
        for q in l:
            m = q
            while m['kind'] in ('CaseStmt', 'DefaultStmt', 'LabelStmt'): m = m['inner'][-1]
            for y in s.nested(m): s.uns(y, 'case inside nested block')
        # leading statements before first case are dead
        while l and l[0]['kind'] not in ('CaseStmt', 'DefaultStmt'): l = l[1:]
        ent = {'kind': 'switch', 'label': None, 'brk': False}; mark = len(s.lines); s.w(f'switch ({x[0]}) {{'); s.jumps.append(ent); s.active.append(set())
        s.hasdef = False; ent['def'] = False; ent['seen'] = set(); s.ind += 1
        alive = s.compound({**b, 'inner': l}) if any(q['kind'] == 'LabelStmt' or s.labels(q) for q in l) else s.seq(l, b)
        s.ind -= 1; s.active.pop(); s.jumps.pop(); s.w('}')
        if ent['label']: s.lines[mark] = s.lines[mark].replace('switch (', ent['label'] + ': switch (', 1)
        return alive or ent['brk'] or not ent['def'] or not l
    def nested(s, n):
        if n['kind'] == 'SwitchStmt' or n['kind'].endswith('Expr'): return
        for c in n.get('inner', ()):
            if not c: continue
            if c['kind'] in ('CaseStmt', 'DefaultStmt'): yield c
            else: yield from s.nested(c)
    def sw(s):
        for j in reversed(s.jumps):
            if isinstance(j, dict) and j['kind'] == 'switch': return j
    def s_CaseStmt(s, n):
        i = n['inner']; v = s.u.fold(i[0]); hi = v; ent = s.sw()
        if len(i) == 3: hi = s.u.fold(i[1])
        x = strip(i[0]); 
        while x['kind'] in ('ImplicitCastExpr',): x = strip(x['inner'][0])
        s.ind -= 1
        for q in range(v, hi + 1):
            w = q - (1 << 32) if q > 0x7fffffff else q
            if w in ent['seen']: s.uns(n, 'dup case')
            ent['seen'].add(w); c = lit(q, S32)[0]
            if len(i) == 2 and x['kind'] in ('DeclRefExpr', 'IntegerLiteral', 'CharacterLiteral'): c = s.e(x)[0]
            s.w(f'case {c}:')
        s.ind += 1
        return s.stmt(i[-1])
    def s_DefaultStmt(s, n):
        s.sw()['def'] = True; s.ind -= 1; s.w('default:'); s.ind += 1; return s.stmt(n['inner'][0])
    def s_LabelStmt(s, n): return s.stmt(n['inner'][0])
    def s_BreakStmt(s, n):
        first = True
        for j in reversed(s.jumps):
            if isinstance(j, tuple): continue
            if j['kind'] in ('loop', 'switch'):
                j['brk'] = True
                if first: s.w('break;')
                else:
                    if not j['label']: s.nlab += 1; j['label'] = f'B{s.nlab}'
                    s.w(f'break {j["label"]};')
                return False
            first = False
        s.uns(n, 'break outside')
    def s_ContinueStmt(s, n):
        inner = True
        for j in reversed(s.jumps):
            if isinstance(j, tuple): continue
            if j['kind'] == 'loop':
                j['ct'] = True
                if j.get('cont'): j['cused'] = True; s.w(f'break {j["cont"]};')
                elif inner: s.w('continue;')
                else:
                    if not j['label']: s.nlab += 1; j['label'] = f'B{s.nlab}'
                    s.w(f'continue {j["label"]};')
                return False
            if j['kind'] == 'gsm': inner = False
        s.uns(n, 'continue outside')
    def s_GotoStmt(s, n):
        q = n['targetLabelDeclId']
        for j in reversed(s.jumps):
            if isinstance(j, tuple) and j[1] == q:
                if j[0] == 'lab': s.w(f'break {j[2]};')
                else: s.w(f'goto{j[2]} = {j[3]};'); s.w(f'continue G{j[2]};')
                return False
        s.uns(n, 'goto into block')
    def s_ReturnStmt(s, n):
        i = [x for x in n.get('inner', []) if x]
        rt = s.ft.ret
        if not i: s.leave(); s.w('return;' if rt.k == 'void' else 'return 0;'); return False
        if rt.k == 'void': 
            o = []; s.sx(i[0], o)
            for x in o: s.w(x)
            s.leave(); s.w('return;'); return False
        sv = s.pre; s.pre = []
        if rt.k == 'rec':
            m = strip(i[0]); x = []
            if m['kind'] in ('InitListExpr', 'CXXConstructExpr') and not (m['kind'] == 'CXXConstructExpr' and s.trivialcopy(m)): s.init(rt, m, ('ret_', 16, None), x, None, False)
            else: x = [f'copy(ret_, {s.recval(i[0])[0]}, {s.sz(rt)});']
            p = s.pre; s.pre = sv
            for y in p + x: s.w(y)
            s.leave(); s.w('return ret_;'); return False
        x = s.addr(i[0]) if rt.k == 'ptr' and rt.lref else s.e(i[0]); p = s.pre; s.pre = sv
        for y in p: s.w(y)
        s.w(f'return {x[0]};\0{1 if re.fullmatch(r"-?[A-Za-z0-9_.]+", x[0]) else 0}'); return False
    def leave(s): s.w('\0leave')
    def s_CXXForRangeStmt(s, n): 
        # range for over an array: lower to begin/end pointers as given by clang
        i = [x for x in n['inner'] if x]; b = i[-1]; s.active.append(set()); s.w('{'); s.ind += 1
        ds = [x for x in i[:-1] if x['kind'] == 'DeclStmt']; ex = [x for x in i[:-1] if x['kind'] != 'DeclStmt']
        for d in ds[:-1]: s.stmt(d)
        c = s.c(ex[0]); o = []; s.sx(ex[1], o)
        body_ = {'kind': 'CompoundStmt', 'inner': [ds[-1], b]}
        s.loop(f'for (; {c[0]}; {", ".join(x[:-1] for x in o)}) {{', body_, '}', False); s.ind -= 1; s.w('}'); s.active.pop(); return True
    # ---------- function
    def emit(s):
        d = s.d; u = s.u; ue = s.ue
        if u.cxx:
            c = d['_rec'].name if d.get('_rec') is not None else None
            u.ty.ctx = c
        s.ft = fntype(u, d); b = body(d); ps = params(d); s.active = [set()]
        s.taken = set(); vd = {}
        def scan(n, par):
            if not n: return
            if n['kind'] == 'GotoStmt': s.refl.add(n['targetLabelDeclId'])
            if n['kind'] == 'DeclRefExpr' and n['referencedDecl']['kind'] in ('VarDecl', 'ParmVarDecl'):
                if not (par['kind'] == 'ImplicitCastExpr' and par.get('castKind') == 'LValueToRValue' or par['kind'] in ('BinaryOperator', 'CompoundAssignOperator', 'UnaryExprOrTypeTraitExpr') or (par['kind'] == 'UnaryOperator' and par['opcode'] != '&') or (par['kind'] == 'ParenExpr' and par.get('_ok', True))): s.taken.add(n['referencedDecl']['id'])
            if n['kind'] == 'UnaryOperator' and n['opcode'] == '&':
                x = strip(n['inner'][0])
                if x['kind'] == 'DeclRefExpr': s.taken.add(x['referencedDecl']['id'])
            for c in n.get('inner', ()): scan(c, n)
            for c in n.get('array_filler', ()): scan(c, n)
        if b is not None: scan(b, d)
        ctor = d['kind'] == 'CXXConstructorDecl'; dtor = d['kind'] == 'CXXDestructorDecl'
        jp = []; pro = []
        meth = d.get('_rec') is not None and d.get('storageClass') != 'static'
        if meth: jp.append('int this_')
        for i, p in enumerate(ps):
            t = u.T(p); nm = s.newname(p.get('name', f'arg{i}')); j = JT[jt(t)]
            if t.k == 'arr': t = PTR(t.to)
            jp.append(f'{j} {nm}')
            if t.k == 'ptr' and t.lref: s.vars[p['id']] = ('ref', nm, t.to)
            elif t.k == 'rec':
                s.vars[p['id']] = ('mem', nm, t)
                if b is not None and s.modified(b, p['id']):
                    o = s.slot(t); m2 = s.newname(nm + '_c'); pro.append(f'final int {m2} = fp + {o};'); pro.append(f'copy({m2}, {nm}, {s.sz(t)});'); s.vars[p['id']] = ('mem', m2, t)
            elif p['id'] in s.taken:
                o = s.slot(t); m2 = s.newname(nm + '_p'); pro.append(f'final int {m2} = fp + {o};'); pro.append(s.st(t, (m2, 16, None), nm) + ';'); s.vars[p['id']] = ('mem', m2, t)
            else: s.vars[p['id']] = ('loc', nm, t)
        if s.ft.var: jp.append('int va')
        if s.ft.ret.k == 'rec': jp.append('int ret_')
        s.ind = 0
        if d['name'] in ('ia32', 'ia32_step') or any(x['kind'] == 'DeclRefExpr' and x['referencedDecl']['name'] == 'setjmp' for x in walk(b or {'kind': ''})): s.setj = False if s.headsetjmp(b) else None
        if ctor: s.ctorprologue(d)
        alive = s.compound(b) if b is not None else True
        if dtor and alive: s.dtorepilogue(d)
        rt = JT[jt(s.ft.ret)] if s.ft.ret.k != 'rec' else 'int'
        if alive:
            if s.ft.ret.k == 'void': s.leave()
            else: s.leave(); s.w('return 0;')
        # frame handling
        out = []; fs = (s.frame + 15) // 16 * 16
        for l in s.lines:
            if '\0leave' in l:
                if s.usesfp: out.append(l.replace('\0leave', f'leave(fp + {fs});'))
                continue
            m = re.fullmatch(r'( *)return (.*);\0([01])', l, re.S)
            if m:
                if not s.usesfp: out.append(f'{m.group(1)}return {m.group(2)};')
                elif m.group(3) == '1': out += [f'{m.group(1)}leave(fp + {fs});', f'{m.group(1)}return {m.group(2)};']
                else: out.append(f'{m.group(1)}return leave(fp + {fs}, {m.group(2)});')
                continue
            out.append(l)
        h = []
        if s.usesfp: h.append(f'final int fp = enter({fs});')
        h += pro + [f'{x} = 0;' for x in s.tmps]
        cm = comment_before(d); name = s.name; txt = [cm.rstrip('\n')] if cm else []
        if s.setj:
            an = [x.split()[-1] for x in jp]
            v = rt == 'void'
            txt += [f'public static {rt} {name}({", ".join(jp)}) {{', '    final int sp_ = sp();', '    int jmp_ = 0;', '    for (;;) {', '        try {',
                    f'            {"" if v else "return "}{name}_body({", ".join(an + ["jmp_"])});'] + (['            return;'] if v else []) + ['        } catch (LongJmp e) {', f'            if (e.buf != {s.setj}) throw e;', '            leave(sp_);', '            jmp_ = e.val;', '        }', '    }', '}', '',
                    f'private static {rt} {name}_body({", ".join(jp + ["int jmp_"])}) {{']
            ue.rt('LongJmp')
        else: txt.append(f'public static {rt} {name}({", ".join(jp)}) {{')
        txt += ['    ' + x for x in h + out] + ['}']
        if ctor:
            an = ', '.join(x.split()[-1] for x in jp); txt += ['', f'public static int {name}_new({", ".join(jp)}) {{', f'    {name}({an});', '    return this_;', '}']
        ue.cur.meths.append((name, '\n'.join(txt)))
    def headsetjmp(s, b):
        l = b.get('inner', [])
        for x in l:
            if x['kind'] == 'DeclStmt' and not any('init' in q for q in x['inner']): continue
            return any(y['kind'] == 'DeclRefExpr' and y['referencedDecl']['name'] == 'setjmp' for y in walk(x if x['kind'] != 'SwitchStmt' else x['inner'][0]))
        return False
    def modified(s, b, id):
        def root(n):
            n = strip(n)
            while n['kind'] in ('MemberExpr', 'ArraySubscriptExpr', 'ImplicitCastExpr') and not n.get('isArrow'):
                if n['kind'] == 'ImplicitCastExpr' and n.get('castKind') != 'ArrayToPointerDecay': return None
                n = strip(n['inner'][0])
            return n['referencedDecl']['id'] if n['kind'] == 'DeclRefExpr' else None
        for x in walk(b):
            if (x['kind'] in ('BinaryOperator', 'CompoundAssignOperator') and (x['opcode'] == '=' or x['kind'] != 'BinaryOperator')) or (x['kind'] == 'UnaryOperator' and x['opcode'] in ('++', '--', '&')):
                if root(x['inner'][0]) == id: return True
        return False
    def ctorprologue(s, d):
        r = d['_rec']; layout(r); inits = [c for c in d.get('inner', []) if c['kind'] == 'CXXCtorInitializer']; seen = set(); this = ('this_', 16, None)
        l = []; s.pre = l; done = set()
        def flush():
            for x in l:
                for y in x.split('\n'): s.w(y)
            l.clear()
        for c in inits:
            if 'baseInit' in c or 'anyInit' not in c:
                bt = s.u.T(c, 'baseInit') if 'baseInit' in c else None
                e = strip(c['inner'][0]); br = s.T(e).rec; done.add(id(br))
                s.ctor(br, e, s.plus(this, baseoff(r, br)), l); flush()
        for b in r.bases:
            if id(b) not in done and needsctor(b):
                cd = defctor(b)
                if cd is None: s.uns(d, 'base ctor')
                l.append(f'{s.ue.fcode(cd)}({s.plus(this, baseoff(r, b))[0]});'); flush()
        if r.poly: s.w(f'st32(this_, {s.ue.q(s.u.rel, vtname(s.u, s.ue, r))});')
        for c in inits:
            if 'anyInit' in c:
                f = s.u.fieldof[c['anyInit']['id']]; seen.add(f.id); e = c['inner'][0]
                if e['kind'] == 'CXXDefaultInitExpr': e = e['inner'][0] if e.get('inner') else r.byid.get('init', {}).get(f.id)
                a = (f'this_ + {s.ue.rname(r)}.{jid(f.name)}', 11, None)
                if f.t.k == 'ptr' and f.t.lref: l.append(f'st32({a[0]}, {s.addr(e)[0]});')
                else: s.init(f.t, e, a, l, None, False)
                flush()
        for f in r.fields:
            if f.id in seen: continue
            t = f.t; n = 1
            while t.k == 'arr': n *= t.n; t = t.to
            if t.k == 'rec' and needsctor(t.rec):
                cd = defctor(t.rec)
                for i in range(n): s.w(f'{s.ue.fcode(cd)}({s.off((f"this_ + {s.ue.rname(r)}.{jid(f.name)}", 11, None), i, t)[0]});')
        s.pre = None
    def plus(s, a, o): return a if not o else (P(a, 11) + f' + {o}', 11, None)
    def dtorepilogue(s, d):
        r = d['_rec']
        for f in reversed(r.fields):
            t = f.t; n = 1
            while t.k == 'arr': n *= t.n; t = t.to
            if t.k == 'rec':
                dd = finddtor(t.rec)
                if dd is not None and body(s.defn(dd)) is not None:
                    for i in range(n): s.w(f'{s.ue.fcode(dd)}({s.off((f"this_ + {s.ue.rname(r)}.{jid(f.name)}", 11, None), i, t)[0]});')
        for b in r.bases:
            dd = finddtor(b)
            if dd is not None and body(s.defn(dd)) is not None: s.w(f'{s.ue.fcode(dd)}({s.plus(("this_", 16, None), baseoff(r, b))[0]});')

# ---- c++ helpers
def baseoff(r, b):
    if r is b: return 0
    layout(r)
    for x in r.bases:
        o = baseoff(x, b)
        if o is not None: return r.baseoff[id(x)] + o
    return None
def finddtor(r):
    for d in r.methods:
        if d['kind'] == 'CXXDestructorDecl': return d
    return None
def defctor(r):
    for d in r.methods:
        if d['kind'] == 'CXXConstructorDecl' and not [p for p in params(d) if not p.get('init')]: return d
    return None
def needsctor(r):
    if r.poly: return True
    if any(d['kind'] == 'CXXConstructorDecl' and not d.get('isImplicit') and not d.get('explicitlyDefaulted') for d in r.methods): return True
    if r.byid.get('init'): return True
    for f in r.fields:
        t = f.t
        while t.k == 'arr': t = t.to
        if t.k == 'rec' and needsctor(t.rec): return True
    return any(needsctor(b) for b in r.bases)
def findctor(u, r, n):
    q = n['ctorType']['qualType']; c = [d for d in r.methods if d['kind'] == 'CXXConstructorDecl']
    m = [d for d in c if d['type']['qualType'] == q]
    if m: 
        for d in m:
            if body(d) is not None: return d
        return m[0]
    try:
        t = u.ty.parse(q); s0 = [ (a.k, a.size, str(a.rec or a.to)) for a in t.args]
        for d in c:
            if [(a.k, a.size, str(a.rec or a.to)) for a in fntype(u, d).args] == s0: return d
    except Exception: pass
    return None
def vtable(u, r):
    if r.vtab is not None: return r.vtab
    v = []
    for b in r.bases:
        if b.poly: v = list(vtable(u, b)); break
    for d in r.methods:
        if d['kind'] == 'CXXConstructorDecl' or d.get('storageClass') == 'static': continue
        nm = '~' if d['kind'] == 'CXXDestructorDecl' else d['name']; ty = '' if nm == '~' else re.sub(r'\s*noexcept', '', d['type']['qualType'])
        for i, (a, b2, _) in enumerate(v):
            if a == nm and b2 == ty: v[i] = (nm, ty, d); break
        else:
            if d.get('virtual'): v.append((nm, ty, d))
    if any(True for x in v): r.vtab = v
    return v
def vslot(u, r, d):
    if not r.poly: return None
    nm = '~' if d['kind'] == 'CXXDestructorDecl' else d['name']; ty = '' if nm == '~' else re.sub(r'\s*noexcept', '', d['type']['qualType'])
    for i, (a, b, _) in enumerate(vtable(u, r)):
        if a == nm and b == ty: return i
    return None
def vtname(u, ue, r):
    n = 'vt_' + ue.recname(r)
    if n not in ue.vn:
        ue.vn[n] = 1; v = vtable(u, r); sv = ue.cur; ue.switch(u.rel)
        ue.cur.fields.append((n, f'public static final int {n} = alloc({len(v) * 4}, 4);')); f = F(ue, None, None); e = []
        for nm, ty, d in v:
            dd = f.defn(d); e.append(ue.fptr(dd) if body(dd) is not None else '0')
        ue.cur.data.append((n, f'init32({n}, {", ".join(e)});')); ue.cur = sv
    return n
