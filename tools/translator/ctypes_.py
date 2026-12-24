"""C/C++ type model: parsing of clang type strings, record layout (32 bit pointers, natural alignment)"""
import re
class T:
    __slots__ = ('k', 'size', 'signed', 'isbool', 'to', 'n', 'rec', 'ret', 'args', 'var', 'lref')
    def __init__(s, k, **kw):
        s.k = k; s.size = 0; s.signed = False; s.isbool = False; s.to = None; s.n = None; s.rec = None; s.ret = None; s.args = None; s.var = False; s.lref = False
        for a, b in kw.items(): setattr(s, a, b)
    def __repr__(s): return f'<{s.k} {s.size} {s.to or s.rec or ""}>'
def I(sz, sg, b=False): return T('int', size=sz, signed=sg, isbool=b)
VOID = T('void'); S32 = I(4, True); U32 = I(4, False); BOOL = I(1, False, True); DBL = T('float', size=8); FLT = T('float', size=4)
def PTR(t): return T('ptr', size=4, to=t)
BASE = {'void': VOID, 'char': I(1, True), 'signed char': I(1, True), 'unsigned char': I(1, False), 'short': I(2, True), 'unsigned short': I(2, False), 'int': S32, 'unsigned int': U32,
        'long': S32, 'unsigned long': U32, 'long long': I(8, True), 'unsigned long long': I(8, False), '_Bool': BOOL, 'bool': BOOL, 'float': FLT, 'double': DBL, 'long double': DBL,
        'wchar_t': S32, 'char16_t': I(2, False), 'char32_t': U32, 'unsigned': U32, 'signed': S32, 'std::nullptr_t': PTR(VOID), 'nullptr_t': PTR(VOID), '__size_t': U32, '__ptrdiff_t': S32, '__int128': None}
TOK = re.compile(r'\s+|\((?:unnamed|anonymous)[^()]*\)|::\((?:unnamed|anonymous)[^()]*\)|&&|[*&()\[\],]|\.\.\.|\d+|[A-Za-z_~][A-Za-z_0-9]*(?:::)?|[^\s]')

def tokenize(s):
    r = []; i = 0
    while i < len(s):
        c = s[i]
        if c.isspace(): i += 1; continue
        if s.startswith('::(', i) or (c == '(' and re.match(r'\((unnamed|anonymous)\b', s[i:])):
            j = s.index(')', i); r.append(s[i:j + 1]); i = j + 1; continue
        if s.startswith('...', i): r.append('...'); i += 3; continue
        if s.startswith('&&', i): r.append('&&'); i += 2; continue
        if c.isalpha() or c in '_:~':
            j = i; d = 0
            while j < len(s):
                x = s[j]
                if x == '<': d += 1
                elif x == '>': d -= 1; 
                elif d == 0 and s.startswith('::(', j) : break
                elif d == 0 and not (x.isalnum() or x in '_:~'): break
                j += 1
            r.append(s[i:j]); i = j; continue
        if c.isdigit():
            j = i
            while j < len(s) and s[j].isalnum(): j += 1
            r.append(s[i:j]); i = j; continue
        r.append(c); i += 1
    return r

class Types:
    """per translation unit type environment"""
    def __init__(s): s.cache = {}; s.typedefs = {}; s.records = {}; s.recloc = {}; s.enums = {}; s.recbyid = {}; s.cxx = False; s.ctx = None
    def nsname(s, n): return re.sub(r'\b(ymfm|std|FM|FM2|fmgen)::', '', n).replace(' ', '')
    def parse(s, q):
        t = s.cache.get((s.ctx, q))
        if t is None: t = s.cache[s.ctx, q] = s._parse(q)
        return t
    def scoped(s, n):
        """alias declared in the class being translated, an enclosing class or a base class"""
        c = s.ctx; seen = set()
        while c:
            todo = [c]
            while todo:
                k = todo.pop(0)
                if k in seen: continue
                seen.add(k); v = s.typedefs.get(k + '::' + n)
                if v is not None: return v
                r = s.records.get(k)
                if r is not None: todo += [b.name for b in r.bases if b.name]
            r = s.records.get(c); c = getattr(r, 'parent', None); c = c.name if isinstance(c, Rec) else None
    def _parse(s, q):
        q = re.sub(r'\s*__attribute__\(\(.*?\)\)', '', q)
        toks = [t for t in tokenize(q) if t not in ('const', 'volatile', 'restrict', '__restrict', 'typename')]
        s_ = Parser(s, toks)
        try: t = s_.type()
        except Exception as e: raise Exception(f'{e} in {q!r}')
        if s_.p != len(toks) and toks[s_.p:] != ['const'] : raise Exception(f'type? {q!r} {toks} at {s_.p}')
        return t
    def named(s, n, tag=None):
        if tag == 'enum' or (tag is None and n in s.enums): return s.enums.get(n, U32)
        if tag in ('struct', 'union', 'class'):
            r = s.records.get(s.nsname(n))
            if r is None or r.node is None:
                v = s.typedefs.get(n)
                if isinstance(v, T) and v.k == 'rec': return v
            if r is None: r = s.records[s.nsname(n)] = Rec(n, None)
            return T('rec', rec=r)
        if s.ctx:
            c = s.records.get(s.ctx + '::' + n.split('::')[-1])
            if c is not None and c.node is not None and '::' not in n: return T('rec', rec=c)
        if s.ctx and '::' not in n:
            v = s.scoped(n)
            if v is not None: return s.parse(v) if isinstance(v, str) and v != n else v
        if n in s.typedefs:
            v = s.typedefs[n]
            if isinstance(v, str): return s.parse(v)
            return v
        nn = s.nsname(n)
        if nn in s.records: return T('rec', rec=s.records[nn])
        if nn in s.typedefs:
            v = s.typedefs[nn]; return s.parse(v) if isinstance(v, str) else v
        if nn in s.enums: return s.enums[nn]
        last = nn.split('::')[-1]
        if last in s.records: return T('rec', rec=s.records[last])
        if last in s.enums: return s.enums[last]
        if last in s.typedefs: v = s.typedefs[last]; return s.parse(v) if isinstance(v, str) else v
        if s.cxx and re.match(r'[A-Za-z_]', n):
            r = s.records[nn] = Rec(nn, None); r.tdname = None
            return T('rec', rec=r)
        raise Exception('unknown type ' + n)

class Parser:
    def __init__(s, e, toks): s.e = e; s.t = toks; s.p = 0
    def peek(s): return s.t[s.p] if s.p < len(s.t) else None
    def type(s):
        # base
        words = []; tag = None; base = None
        while True:
            x = s.peek()
            if x is None: break
            if x in ('struct', 'union', 'enum', 'class') and tag is None and not words: tag = x; s.p += 1; continue
            if x.startswith('(unnamed') or x.startswith('(anonymous') or x.startswith('::('):
                s.p += 1; m = re.search(r'at (.*):(\d+):(\d+)\)', x)
                if m is None and (s.peek() or '').startswith('::('): continue  # an outer unnamed record
                k = (m.group(1).split('/')[-1], int(m.group(2)), int(m.group(3)))
                r = s.e.recloc.get(k)
                if r is None: raise Exception('no rec at ' + str(k))
                base = r if isinstance(r, T) else T('rec', rec=r); words = []; break
            if re.match(r'[A-Za-z_:~]', x):
                if words and not (words[-1] in ('unsigned', 'signed', 'long', 'short') and x in ('char', 'short', 'int', 'long')): break
                words.append(x); s.p += 1
                nx = s.peek()
                if nx and (nx.startswith('::(')): words = []; continue
                continue
            break
        if base is None:
            n = ' '.join(words)
            if tag is None and n in BASE: base = BASE[n]
            else: base = s.e.named(n, tag)
        return s.decl(base)
    def decl(s, t):
        """abstract declarator"""
        while s.peek() in ('*', '&', '&&', 'const') or (s.peek() or '').endswith('::'):
            x = s.t[s.p]; s.p += 1
            if x == 'const' or x.endswith('::'): continue
            if x != '*' and s.peek() == '[': return T('ptr', size=4, to=s.suffix(t), lref=True)  # clang prints a reference to an array in templates so
            t = PTR(t)
            if x != '*': t = T('ptr', size=4, to=t.to, lref=True)
        if s.peek() == '(' and s.p + 1 < len(s.t) and (s.t[s.p + 1] in ('*', '&') or s.t[s.p + 1].endswith('::')):
            # (*...)(args) or (*)[n]
            s.p += 1; start = s.p; d = 1
            while d:
                if s.t[s.p] == '(': d += 1
                elif s.t[s.p] == ')': d -= 1
                s.p += 1
            inner = s.t[start:s.p - 1]
            t = s.suffix(t); save = (s.t, s.p); s.t, s.p = inner, 0
            t = s.decl(t); s.t, s.p = save
            return t
        return s.suffix(t)
    def suffix(s, t):
        if s.peek() == '[':
            s.p += 1; n = None
            if s.peek() != ']': n = int(s.t[s.p]) if s.t[s.p].isdigit() else None; s.p += 1
            while s.peek() != ']': s.p += 1
            s.p += 1
            return T('arr', to=s.suffix(t), n=n)
        if s.peek() == '(':
            s.p += 1; args = []; var = False
            while s.peek() != ')':
                if s.peek() == ',': s.p += 1; continue
                if s.peek() == '...': var = True; s.p += 1; continue
                a = s.type()
                if a.k == 'arr': a = PTR(a.to)
                if a.k == 'fn': a = PTR(a)
                if a.k != 'void': args.append(a)
            s.p += 1
            while s.peek() in ('const', 'noexcept'): s.p += 1
            return T('fn', ret=t, args=args, var=var)
        return t

class Rec:
    def __init__(s, name, node):
        s.name = name; s.node = node; s.fields = []; s.size = None; s.align = 1; s.union = False; s.pack = 0; s.jname = None; s.bases = []; s.poly = False; s.vtab = None; s.methods = []; s.byid = {}; s.parent = None; s.file = None; s.empty = False; s.dtor = None
    def __repr__(s): return 'rec ' + str(s.name)
def sizeof(t):
    if t.k == 'arr': return (t.n or 0) * sizeof(t.to)
    if t.k == 'rec': layout(t.rec); return t.rec.size
    if t.k == 'void' or t.k == 'fn': return 1
    return t.size
def alignof(t):
    if t.k == 'arr': return alignof(t.to)
    if t.k == 'rec': layout(t.rec); return t.rec.align
    return max(1, t.size)
class Field:
    __slots__ = ('name', 't', 'off', 'bit', 'width', 'id', 'rec', 'align')
def layout(r):
    if r.size is not None: return
    if r.node is None: raise Exception('incomplete record ' + str(r.name))
    r.size = -1; off = 0; al = 1; bitpos = 0; msz = 0
    for b in r.bases:
        layout(b); off = (off + b.align - 1) // b.align * b.align; r.baseoff = getattr(r, 'baseoff', {}); r.baseoff[id(b)] = off
        if not b.empty: off += b.size
        al = max(al, b.align)
    if r.poly and not any(b.poly for b in r.bases): off = 4; al = 4
    inbits = False; bits = 0
    for f in r.fields:
        a = alignof(f.t)
        if r.pack: a = min(a, r.pack)
        if f.align: a = max(a, f.align)
        z = sizeof(f.t); f.bit = 0
        if f.width is not None:
            if r.union: f.off = 0; msz = max(msz, z); al = max(al, a); continue
            if not inbits: bits = off * 8; inbits = True
            if f.width == 0: bits = (bits + z * 8 - 1) // (z * 8) * (z * 8); continue
            if bits // (z * 8) != (bits + f.width - 1) // (z * 8) and r.pack != 1: bits = (bits + z * 8 - 1) // (z * 8) * (z * 8)
            u = bits // (z * 8) * (z * 8) if r.pack != 1 else bits // 8 * 8
            f.off = u // 8; f.bit = bits - u; bits += f.width; al = max(al, a); off = (bits + 7) // 8; continue
        if inbits: inbits = False
        if r.union: f.off = 0; msz = max(msz, z)
        else: off = (off + a - 1) // a * a; f.off = off; off += z
        al = max(al, a)
    if r.union: off = msz
    r.empty = off == 0
    r.align = al; r.size = max((off + al - 1) // al * al, 1 if getattr(r, 'cxx', False) else 0)
