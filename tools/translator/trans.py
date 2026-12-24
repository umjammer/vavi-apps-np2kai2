import re, os, pickle, hashlib, sys, struct as _st
from ctypes_ import *
from stage1 import NP2, INC, OUT
KW = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null var record yield _ wait notify notifyAll getClass hashCode equals clone toString finalize'.split())
PKG = 'vavi.apps.np2kai2'
class Unsup(Exception): pass

def jid(n):
    n = re.sub(r'[^A-Za-z0-9_$]', '_', n)
    return n + '_' if n in KW else n
def clsname(rel):
    b, e = os.path.splitext(os.path.basename(rel)); e = e[1:]
    b = re.sub(r'[^A-Za-z0-9_]', '_', b); b = b.lstrip('_') + ('_' if b.startswith('_') else '')
    if b[0].isdigit(): b = 'C' + b
    b = b[0].upper() + b[1:]
    if e not in ('c', 'cpp'): b += '_' + re.sub(r'\W', '_', e)
    return b
def pkgof(rel):
    d = os.path.dirname(rel)
    p = [('_' + x if x[0].isdigit() else x) for x in d.split('/')] if d else []
    return '.'.join([PKG] + p)
def relof(f):
    if f.startswith(NP2): return f[len(NP2):]
    if f.startswith(INC): return 'cxx/' + os.path.basename(f[len(INC):]) + '.std'
    return None
def jt(t):
    if t.k in ('int',): return 'J' if t.size == 8 else 'I'
    if t.k == 'float': return 'D' if t.size == 8 else 'F'
    if t.k == 'void': return 'V'
    return 'I'
JT = {'I': 'int', 'J': 'long', 'F': 'float', 'D': 'double', 'V': 'void'}
def sigof(ret, args):
    s = jt(ret) + '_' + ''.join(jt(a) for a in args)
    if ret.k == 'rec': s += 'I'
    return s
def rng(t):
    if t.k == 'int' and t.size < 4 or t.isbool:
        if t.isbool: return (0, 1)
        b = t.size * 8
        return (-(1 << b - 1), (1 << b - 1) - 1) if t.signed else (0, (1 << b) - 1)
    if t.k == 'int':
        b = t.size * 8
        return (-(1 << b - 1), (1 << b - 1) - 1) if t.signed else (0, (1 << b) - 1)
    if t.k in ('ptr', 'arr', 'fn', 'rec'): return (0, 0x7fffffff)
    return (-1 << 70, 1 << 70)
_src = {}
def src(f):
    b = _src.get(f)
    if b is None:
        try: b = open(f, 'rb').read()
        except Exception: b = b''
        _src[f] = b
    return b
def dec(b):
    for e in ('utf-8', 'cp932', 'euc_jp'):
        try: return b.decode(e)
        except UnicodeDecodeError: pass
    return b.decode('latin-1')

class Unit:
    """translation unit environment: types, records, declarations"""
    def __init__(s, rel):
        s.rel = rel; s.cxx = rel.endswith('.cpp')
        with open(OUT + rel.replace('/', '__') + '.pkl', 'rb') as f: s.tree = pickle.load(f)
        s.ty = Types(); s.enumc = {}; s.fieldof = {}; s.funcs = []; s.vars = []; s.decl = {}; s.enumdecl = []; s.methods = {}; s.ty.cxx = s.cxx
        s.scan(s.tree, None, '')
    def fold(s, n):
        """integer constant evaluation"""
        k = n['kind']; i = n.get('inner', [])
        if k == 'IntegerLiteral': v = int(n['value'])
        elif k == 'CharacterLiteral': return n['value']
        elif k == 'CXXBoolLiteralExpr': return 1 if n['value'] in (True, 'true') else 0
        elif k == 'ConstantExpr': return int(n['value']) if 'value' in n else s.fold(i[0])
        elif k in ('ParenExpr', 'ExprWithCleanups', 'SubstNonTypeTemplateParmExpr'):
            return s.fold(i[-1])
        elif k in ('ImplicitCastExpr', 'CStyleCastExpr', 'CXXStaticCastExpr', 'CXXFunctionalCastExpr'):
            if n.get('castKind') in ('IntegralCast', 'NoOp', 'IntegralToBoolean', 'BooleanToSignedIntegral', 'LValueToRValue', 'FloatingToIntegral', 'NullToPointer', 'IntegralToPointer', 'PointerToIntegral'):
                v = s.fold(i[0])
                if v is None: return None
                t = s.T(n); v = int(v)
                if t.isbool: return 1 if v else 0
                b = sizeof(t) * 8; v &= (1 << b) - 1
                if t.k == 'int' and t.signed and v >> b - 1: v -= 1 << b
                return v
            return None
        elif k == 'DeclRefExpr':
            d = n['referencedDecl']
            if d['kind'] == 'EnumConstantDecl': return s.enumc[d['id']][0]
            if d['kind'] == 'VarDecl':
                v = s.decl.get(d['id'])
                if v and v.get('constexpr') and v.get('inner'): return s.fold(v['inner'][0])
            return None
        elif k == 'UnaryExprOrTypeTraitExpr': return s.sizeofexpr(n)
        elif k == 'UnaryOperator':
            v = s.fold(i[0]); o = n['opcode']
            if v is None: return None
            v = {'-': lambda: -v, '~': lambda: ~v, '!': lambda: int(not v), '+': lambda: v}.get(o, lambda: None)()
            if v is None: return None
        elif k == 'ConditionalOperator':
            c = s.fold(i[0]); 
            if c is None: return None
            return s.fold(i[1] if c else i[2])
        elif k == 'BinaryOperator':
            o = n['opcode']; a = s.fold(i[0]) if o != ',' else None
            if a is None: return None
            if o == '&&' and not a: return 0
            if o == '||' and a: return 1
            b = s.fold(i[1])
            if b is None: return None
            if o in ('/', '%') and b == 0: return None
            if o in ('<<', '>>') and not 0 <= b < 64: return None
            def div(x, y): q = abs(x) // abs(y); return q if (x < 0) == (y < 0) else -q
            f = {'+': lambda: a + b, '-': lambda: a - b, '*': lambda: a * b, '/': lambda: div(a, b), '%': lambda: a - div(a, b) * b, '<<': lambda: a << b, '>>': lambda: a >> b, '&': lambda: a & b, '|': lambda: a | b, '^': lambda: a ^ b,
                 '==': lambda: int(a == b), '!=': lambda: int(a != b), '<': lambda: int(a < b), '>': lambda: int(a > b), '<=': lambda: int(a <= b), '>=': lambda: int(a >= b), '&&': lambda: int(bool(a and b)), '||': lambda: int(bool(a or b))}.get(o)
            if not f: return None
            v = f()
        else: return None
        t = s.T(n)
        if t.k == 'int':
            b = t.size * 8; v &= (1 << b) - 1
            if t.signed and v >> b - 1: v -= 1 << b
        return v
    def T(s, n, key='type'):
        d = n[key]; q = d.get('desugaredQualType', d['qualType'])
        try: return s.ty.parse(q)
        except Exception:
            if q != d['qualType']: return s.ty.parse(d['qualType'])
            raise
    def sizeofexpr(s, n):
        t = s.T(n, 'argType') if 'argType' in n else s.T(n['inner'][0])
        if t.k == 'ptr' and t.lref: t = t.to
        return alignof(t) if n.get('name') == 'alignof' else sizeof(t)
    def scan(s, l, parent, ns):
        prevrec = None
        for d in l:
            k = d['kind']
            if k in ('RecordDecl', 'CXXRecordDecl', 'ClassTemplateSpecializationDecl'):
                if d.get('isImplicit'): continue
                s.record(d, parent, ns)
            elif k == 'EnumDecl': s.enum(d, ns)
            elif k in ('TypedefDecl', 'TypeAliasDecl'):
                q = d['type'].get('desugaredQualType', d['type']['qualType'])
                nm = d['name']
                rid = s.owned(d)
                if rid and rid in s.ty.recbyid and re.fullmatch(r'((struct|union|class|enum) )?' + re.escape(nm), q):
                    r = s.ty.recbyid[rid]; s.ty.typedefs[ns + nm] = s.ty.typedefs[nm] = r if isinstance(r, T) else T('rec', rec=r)
                elif q in BASE and q == nm: pass
                else:
                    if q == nm or q == 'struct ' + nm or q == 'union ' + nm: 
                        if q == nm: continue
                    if nm not in s.ty.typedefs or not s.cxx or ns == '': s.ty.typedefs[nm] = q
                    s.ty.typedefs[ns + nm] = q
                if rid and rid in s.ty.recbyid and isinstance(s.ty.recbyid[rid], Rec):
                    r = s.ty.recbyid[rid]
                    if not r.tdname and '*' not in q and '[' not in q: r.tdname = nm
            elif k in ('FunctionDecl', 'CXXMethodDecl', 'CXXConstructorDecl', 'CXXDestructorDecl', 'CXXConversionDecl'): s.func(d, parent, ns)
            elif k == 'VarDecl':
                s.decl[d['id']] = d; d['_ns'] = ns; d['_rec'] = parent
                s.vars.append(d)
            elif k == 'LinkageSpecDecl': s.scan(d.get('inner', []), parent, ns)
            elif k == 'NamespaceDecl': s.scan(d.get('inner', []), parent, ns)
            elif k == 'FunctionTemplateDecl':
                for c in d.get('inner', [])[1:]:
                    if c['kind'] in ('FunctionDecl', 'CXXMethodDecl') and any(x.get('kind') == 'TemplateArgument' for x in c.get('inner', [])): s.func(c, parent, ns)
            elif k == 'ClassTemplateDecl':
                for c in d.get('inner', []):
                    if c['kind'] == 'ClassTemplateSpecializationDecl' and c.get('inner'): s.scan([c], parent, ns)
    def owned(s, d):
        def f(n):
            for x in ('ownedTagDecl', 'decl'):
                if x in n and n[x].get('kind') in ('RecordDecl', 'CXXRecordDecl', 'EnumDecl'): return n[x]['id']
            for c in n.get('inner', []):
                if c['kind'] in ('ElaboratedType', 'RecordType', 'EnumType'):
                    r = f(c)
                    if r: return r
        return f(d)
    def enum(s, d, ns):
        v = -1; neg = False
        for c in d.get('inner', []):
            if c['kind'] != 'EnumConstantDecl': continue
            i = [x for x in c.get('inner', []) if 'Comment' not in x['kind'] and 'Attr' not in x['kind']]
            v = s.fold(i[0]) if i else v + 1
            s.enumc[c['id']] = (v, d, c['name']); neg |= v < 0; c['_v'] = v
        t = S32 if neg else U32
        if 'fixedUnderlyingType' in d: t = s.T(d, 'fixedUnderlyingType')
        elif s.cxx and not neg: t = U32
        d['_t'] = t
        s.ty.recbyid[d['id']] = t
        if 'name' in d: s.ty.enums[d['name']] = t; s.ty.enums[s.ty.nsname(ns + d['name'])] = t
        if d.get('L'): s.ty.recloc[(d['L'][0].split('/')[-1], d['L'][3], d['L'][4])] = t
        if d.get('inner') and d.get('L') and relof(d['L'][0]): s.enumdecl.append(d)
    def record(s, d, parent, ns):
        nm = d.get('name'); 
        full = None
        if nm:
            full = ns + nm
            if d['kind'] == 'ClassTemplateSpecializationDecl':
                a = []
                for x in d['inner']:
                    if x['kind'] == 'TemplateArgument':
                        if 'type' in x: a.append(x['type'].get('desugaredQualType', x['type']['qualType']))
                        elif 'value' in x: a.append(str(x['value']))
                        elif x.get('inner'): a.append(str(s.fold(x['inner'][0])))
                full += '<' + ', '.join(a) + '>'
            full = s.ty.nsname(full)
        r = s.ty.records.get(full) if full else None
        if r is None:
            r = Rec(full, None); r.tdname = None
            if full: s.ty.records[full] = r
        if not hasattr(r, 'tdname'): r.tdname = None
        s.ty.recbyid[d['id']] = r
        if d.get('L'): 
            for kk in ('L', 'B'):
                if d.get(kk): s.ty.recloc[(d[kk][0].split('/')[-1], d[kk][3], d[kk][4])] = r
        if not d.get('completeDefinition'): return
        r.node = d; r.union = d['tagUsed'] == 'union'; r.cxx = s.cxx and d['kind'] != 'RecordDecl'; r.file = d['L'] and d['L'][0]; r.parent = parent; r.unit = s
        for b in d.get('bases', []):
            bt = s.T(b); r.bases.append(bt.rec)
            if bt.rec.poly: r.poly = True
        sub = (full + '::') if full else ns
        inner = d.get('inner', []); lastrec = None
        # typedefs/enums/records first need order; fields after
        for c in inner:
            k = c['kind']
            if k == 'MaxFieldAlignmentAttr': r.pack = 1 if s.packof(d) is None else s.packof(d)
            elif k == 'PackedAttr': r.pack = 1
            elif k == 'FieldDecl':
                f = Field(); f.name = c.get('name', ''); f.id = c['id']; f.rec = r; f.off = 0; f.bit = 0; f.width = None; f.align = 0
                for x in c.get('inner', []):
                    if x['kind'] == 'AlignedAttr' and x.get('inner'): f.align = s.fold(x['inner'][0]) or 0
                try: f.t = s.T(c)
                except Exception as e:
                    raise Exception(f'{s.rel}: field {full}.{f.name}: {e}')
                if f.t.k == 'rec' and f.t.rec.name is None and not f.t.rec.tdname and f.t.rec.parent is None: f.t.rec.parent = (r, f.name)
                if c.get('isBitfield'): f.width = s.fold(c['inner'][0])
                if c.get('hasInClassInitializer'): f_init = c['inner'][-1]; r.byid.setdefault('init', {})[f.id] = f_init
                r.fields.append(f); s.fieldof[f.id] = f; lastrec = None
            elif k == 'IndirectFieldDecl': pass
            elif k in ('RecordDecl', 'CXXRecordDecl', 'EnumDecl', 'TypedefDecl', 'TypeAliasDecl', 'VarDecl', 'CXXMethodDecl', 'CXXConstructorDecl', 'CXXDestructorDecl', 'CXXConversionDecl', 'FunctionTemplateDecl', 'ClassTemplateDecl', 'ClassTemplateSpecializationDecl'):
                if k in ('RecordDecl', 'CXXRecordDecl') and c.get('isImplicit'): continue
                if k.startswith('CXX') and k != 'CXXRecordDecl' and c.get('virtual'): r.poly = True
                s.scan([c], r, sub)
    def locals(s, n, d):
        if n['kind'] == 'DeclStmt':
            l = [c for c in n['inner'] if c['kind'] in ('RecordDecl', 'CXXRecordDecl', 'EnumDecl', 'TypedefDecl', 'TypeAliasDecl')]
            for c in l:
                if c['kind'] == 'EnumDecl': e = s.enumdecl; s.enumdecl = []; s.scan([c], None, ''); s.enumdecl = e; [s.enumc.__setitem__(x['id'], (s.enumc[x['id']][0], {}, x['name'])) for x in c.get('inner', []) if x['kind'] == 'EnumConstantDecl']
                else: s.scan([c], None, '')
        for c in n.get('inner', ()):
            if c: s.locals(c, d)
    def packof(s, d):
        b = src(d['B'][0])[:d['B'][1]]
        m = re.findall(rb'#\s*pragma\s+pack\s*\((.*?)\)', b)
        st = []
        cur = None
        for x in m:
            x = x.replace(b' ', b'').split(b',')
            if x[0] == b'pop': cur = st.pop() if st else None
            else:
                if x[0] == b'push': st.append(cur); x = x[1:]
                cur = int(x[0]) if x and x[0] else None
        return cur
    def func(s, d, parent, ns):
        d['_rec'] = parent if d['kind'] != 'FunctionDecl' else None
        if d['_rec'] is None and 'parentDeclContextId' in d and d['kind'] != 'FunctionDecl':
            r = s.ty.recbyid.get(d['parentDeclContextId'])
            if not isinstance(r, Rec): return
            d['_rec'] = r
        s.decl[d['id']] = d; s.funcs.append(d)
        b = body(d)
        if b is not None and relof(d['L'][0]): s.locals(b, d)
        if d['_rec'] is not None and d.get('storageClass') != 'static':
            o = [x for x in d['_rec'].methods if x.get('mangledName') == d.get('mangledName')]
            if o and o[0].get('storageClass') == 'static': d['storageClass'] = 'static'
        if d['_rec'] is not None: d['_rec'].methods.append(d)

def body(d):
    for c in d.get('inner', []):
        if c['kind'] == 'CompoundStmt': return c
        if c['kind'] == 'CXXTryStmt': return c
    return None
def params(d): return [c for c in d.get('inner', []) if c['kind'] == 'ParmVarDecl']
def walk(n):
    yield n
    for c in n.get('inner', ()): 
        if c: yield from walk(c)
    for c in n.get('array_filler', ()):
        if c: yield from walk(c)
def strip(n):
    while n['kind'] in ('ParenExpr', 'ConstantExpr', 'ExprWithCleanups', 'MaterializeTemporaryExpr', 'CXXBindTemporaryExpr', 'SubstNonTypeTemplateParmExpr') or (n['kind'] == 'ImplicitCastExpr' and n.get('castKind') == 'NoOp'): n = n['inner'][-1]
    return n
def ahash(n, names):
    h = hashlib.md5()
    def f(n):
        if not n: h.update(b'-'); return
        h.update(n['kind'].encode())
        for k in ('name', 'opcode', 'value', 'castKind', 'isPostfix', 'isArrow', 'storageClass'):
            if k in n: h.update(str(n[k]).encode())
        if 'type' in n: h.update(re.sub(r'\(unnamed.*?\)', '', n['type']['qualType']).encode())
        if 'referencedDecl' in n: h.update(n['referencedDecl'].get('name', '').encode()); names.add(n['referencedDecl'].get('name', ''))
        for c in n.get('inner', ()): f(c)
        for c in n.get('array_filler', ()): f(c)
        h.update(b')')
    f(n)
    return h.hexdigest()
def fkey(u, d):
    m = d.get('mangledName', d.get('name'))
    if d['kind'] == 'FunctionDecl' and not u.cxx: m = d['name']
    if m.startswith('__Z'): m = m[1:]
    return m
def vkey(u, d):
    m = d.get('mangledName', d['name'])
    return m if u.cxx and m.startswith(('_Z', '__Z')) and (d.get('_rec') is not None or 'parentDeclContextId' in d) else d['name']
def isstatic(u, d): return d.get('storageClass') == 'static' and d.get('_rec') is None
def isinl(d): return d.get('inline') or d.get('isImplicit')

def summary(rel):
    """link information of one unit"""
    u = Unit(rel); r = {'rel': rel, 'funcs': {}, 'vars': {}, 'addr': set(), 'hfuncs': {}, 'hvars': {}, 'recs': {}, 'enums': {}, 'protos': {}}
    for d in u.funcs:
        k = fkey(u, d)
        if body(d) is None:
            r['protos'].setdefault(k, sigstr(u, d)); continue
        f = d['L'][0]; own = relof(f)
        if own is None: continue
        loc = isstatic(u, d) or (isinl(d) and not (u.cxx and f.endswith('.cpp'))) or (u.cxx and not f.endswith('.cpp'))
        if f == NP2 + rel and not (isinl(d) and u.cxx and False):
            r['funcs'][k] = (loc, sigstr(u, d))
        else: nm = set(); r['hfuncs'][k] = (own, ahash(d, nm), sigstr(u, d), nm, not loc)
    # address taken scalars
    vid = {d['id']: d for d in u.vars}
    def scanaddr(n, par):
        if n['kind'] == 'DeclRefExpr' and n['referencedDecl']['kind'] == 'VarDecl':
            if par is None or not (par['kind'] == 'ImplicitCastExpr' and par.get('castKind') == 'LValueToRValue' or par['kind'] in ('BinaryOperator', 'CompoundAssignOperator', 'ParenExpr') or (par['kind'] == 'UnaryOperator' and par['opcode'] != '&') or par['kind'] == 'UnaryExprOrTypeTraitExpr'):
                r['addr'].add(n['referencedDecl']['name'])
        if n['kind'] == 'UnaryOperator' and n['opcode'] == '&':
            x = strip(n['inner'][0])
            if x['kind'] == 'DeclRefExpr' and x['referencedDecl']['kind'] == 'VarDecl': r['addr'].add(x['referencedDecl']['name'])
        for c in n.get('inner', ()): 
            if c: scanaddr(c, n)
        for c in n.get('array_filler', ()): scanaddr(c, n)
    for d in u.tree: 
        f = d.get('L') and d['L'][0]
        if f and relof(f): scanaddr(d, None)
    for d in u.vars:
        f = d['L'][0]; own = relof(f)
        if own is None or d.get('storageClass') == 'extern' and 'init' not in d: continue
        if d.get('_rec') is not None and not d.get('inner'): continue
        k = vkey(u, d)
        t = u.T(d); big = t.k in ('arr', 'rec')
        loc = d.get('storageClass') == 'static' or d.get('constexpr') or (u.cxx and 'const' in d['type']['qualType'].split() and not big)
        if f == NP2 + rel: 
            if k in r['vars'] and 'init' not in d and not d.get('init'): continue
            r['vars'][k] = (bool(loc), big, 'init' in d or bool(d.get('inner')))
        else: r['hvars'][k] = (own, ahash(d, set()), big, not loc)
    for d in u.enumdecl:
        own = relof(d['L'][0])
        for c in d['inner']:
            if c['kind'] == 'EnumConstantDecl': r['enums'][(own, c['name'])] = c['_v']
    return r
def sigstr(u, d):
    t = fntype(u, d)
    s = sigof(t.ret, t.args)
    if d.get('_rec') is not None and d.get('storageClass') != 'static': s = s.replace('_', '_I', 1)
    if t.var: s += 'I'
    return s
def fntype(u, d):
    o = u.ty.ctx; r = d.get('_rec')
    u.ty.ctx = r.name if u.cxx and r is not None else None
    try: return fntype_(u, d)
    finally: u.ty.ctx = o
def fntype_(u, d):
    q = d['type'].get('desugaredQualType', d['type']['qualType'])
    try: return u.ty.parse(q)
    except Exception: return u.ty.parse(d['type']['qualType'])
