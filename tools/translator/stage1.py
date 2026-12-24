"""stage 1: clang AST (json) -> pruned tree pickles, one per translation unit"""
import json, os, pickle, subprocess, sys, time
from concurrent.futures import ProcessPoolExecutor
from tus import S, HERE, tus, cmd
NP2 = os.path.realpath(S + '/np2') + '/'
INC = os.path.realpath(HERE + '/include') + '/'
OUT = S + '/trees/'

class W:
    def __init__(s): s.file = None; s.line = 0; s.cache = {}
    def norm(s, f):
        r = s.cache.get(f)
        if r is None: r = s.cache[f] = os.path.realpath(f)
        return r
    def bare(s, d):
        if 'file' in d: s.file = s.norm(d['file'])
        if 'line' in d: s.line = d['line']
        if 'offset' not in d: return None
        return (s.file, d['offset'], d.get('tokLen', 0), s.line, d.get('col', 0))
    def loc(s, d):
        """returns (spelling, expansion)"""
        if 'spellingLoc' in d or 'expansionLoc' in d:
            sp = s.bare(d['spellingLoc']) if 'spellingLoc' in d else None
            ex = s.bare(d['expansionLoc']) if 'expansionLoc' in d else sp
            return sp, ex, True
        b = s.bare(d)
        return b, b, False
    def walk(s, n):
        for k in list(n):
            v = n[k]
            if k == 'loc':
                n['L'] = s.loc(v)[1]; del n['loc']
            elif k == 'range':
                b = s.loc(v['begin']); e = s.loc(v['end']); del n['range']
                n['B'] = b[1]; n['E'] = e[1]
                if b[2]: n['M'] = b[0]
            elif k in ('inner', 'array_filler'):
                for c in v:
                    if isinstance(c, dict): s.walk(c)
            elif k in ('valueCategory', 'mangledName') and k == 'valueCategory':
                del n[k]

def prune(tree):
    r = []
    for d in tree['inner']:
        f = d.get('L') and d['L'][0]
        own = f and (f.startswith(NP2) or f.startswith(INC))
        if not own and d['kind'] == 'FunctionDecl' and d.get('inner'):
            d['inner'] = [c for c in d['inner'] if c['kind'] == 'ParmVarDecl']
        r.append(d)
    return r

def one(t):
    rel, fl = t
    p = subprocess.run(cmd(rel, fl, ['-fsyntax-only', '-Xclang', '-ast-dump=json']), capture_output=True)
    d = json.loads(p.stdout)
    W().walk(d)
    with open(OUT + rel.replace('/', '__') + '.pkl', 'wb') as f: pickle.dump(prune(d), f, protocol=5)
    return rel

if __name__ == '__main__':
    os.makedirs(OUT, exist_ok=True); t0 = time.time()
    want = sys.argv[1:]
    l = [t for t in tus() if not want or t[0] in want]
    l.sort(key=lambda t: -os.path.getsize(NP2 + t[0]))
    with ProcessPoolExecutor(20) as ex: n = len(list(ex.map(one, l)))
    print(n, 'units', round(time.time() - t0, 1), 's')
