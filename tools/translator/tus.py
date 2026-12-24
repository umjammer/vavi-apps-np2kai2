"""translation units and the clang command line; run directly to check that every unit compiles"""
import os,subprocess
from concurrent.futures import ThreadPoolExecutor
HERE=os.path.dirname(os.path.realpath(__file__))
REPO=os.environ.get('NP2_REPO') or os.path.realpath(HERE+'/../..')           # where the java files go
S=os.environ.get('NP2_WORK') or REPO+'/target/translator'                    # work directory; upstream sources are in S/np2
CLANG=os.environ.get('NP2_CLANG') or '/opt/homebrew/opt/llvm/bin/clang'
SDL=os.environ.get('NP2_INCLUDE') or '/opt/homebrew/include'                 # has SDL2/SDL.h
def tus():
    l=[x for x in open(HERE+'/units.txt').read().split('\n') if x and x[0]!='#']
    fl=[('-I'+os.path.normpath(S+'/np2/'+x[2:]) if x.startswith('-I') else x) for x in l if x[0]=='-']
    return [(x,fl) for x in l if x[0]!='-']
def cmd(rel,fl,extra):
    cxx=rel.endswith('.cpp')
    return [CLANG]+(['-x','c++','-std=c++17'] if cxx else ['-x','c','-std=gnu11'])+['-target','armv7-none-eabi','-fsigned-char','-fno-short-enums','-U__arm__','-Uarm','-U__ARM_NEON','-U__ARM_NEON__','-U__ARM_ARCH','-DSDL_DISABLE_ARM_NEON_H','-DSDL_DISABLE_IMMINTRIN_H','-nostdinc','-nostdinc++','-I'+HERE+'/include']+([] if rel.startswith('sdl/') else ['-I'+HERE+'/stub'])+fl+['-isystem',SDL,'-I'+SDL+'/SDL2','-w','-Wno-error','-Wno-implicit-function-declaration','-Wno-incompatible-pointer-types','-Wno-int-conversion','-Wno-incompatible-function-pointer-types','-include','compiler.h']+extra+[S+'/np2/'+rel]
if __name__=='__main__':
    def go(t):
        p=subprocess.run(cmd(t[0],t[1],['-fsyntax-only','-ferror-limit=5']),capture_output=True,text=True); return t[0],p.stderr
    n=0
    for f,e in ThreadPoolExecutor(10).map(go,tus()):
        if e: n+=1; print(f, '\n'.join(l for l in e.split('\n') if 'error' in l)[:700])
    print(n,'bad')
