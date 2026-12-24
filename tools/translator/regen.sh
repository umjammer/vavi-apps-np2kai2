#!/bin/sh
# regenerate src/main/java and src/main/resources from the upstream sources (see README.md)
set -e
cd "$(dirname "$0")"
export PYTHONDONTWRITEBYTECODE=1
W=$(python3 -c 'import tus; print(tus.S)')
[ -d "$W/np2" ] || { echo "no upstream sources in $W/np2, see README.md"; exit 1; }
python3 stage1.py    # clang syntax trees -> $W/trees
python3 link.py      # symbols of all units -> $W/sum.pkl
python3 gen.py       # java
