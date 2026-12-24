import pickle, sys, time, collections
from concurrent.futures import ProcessPoolExecutor
from trans import *
from tus import tus, S
def safe(rel):
    try: return summary(rel)
    except Exception as e:
        import traceback; return {'rel': rel, 'err': traceback.format_exc()[-900:]}
if __name__ == '__main__':
    t0 = time.time(); rels = [t[0] for t in tus()]
    with ProcessPoolExecutor(20) as ex: rs = list(ex.map(safe, rels))
    bad = [r for r in rs if 'err' in r]
    seen = collections.Counter((r['err'].strip().split(chr(10))[-1][:150]) for r in bad)
    for a, b in seen.most_common(12): print(b, a, [r['rel'] for r in bad if a in r['err']][:2])
    print(len(bad), 'bad', round(time.time() - t0, 1))
    pickle.dump(rs, open(S + '/sum.pkl', 'wb'))
    defs = collections.defaultdict(list); 
    for r in rs:
        if 'err' in r: continue
        for k, (loc, sg) in r['funcs'].items():
            if not loc: defs[k].append(r['rel'])
        for k in r['hfuncs']: defs[k].append(r['rel'])
    und = collections.defaultdict(set)
    print('funcs', len(defs), 'dups', [(k, v) for k, v in defs.items() if len(v) > 1 and not any(k in r.get('hfuncs', {}) for r in rs)][:20])
