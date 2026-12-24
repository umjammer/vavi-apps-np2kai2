# translator

Generates the Java sources of this project from the C/C++ sources of [NP2kai-v2](https://github.com/MERSEUS12/NP2kai-v2).

clang parses each file for a 32 bit target with the small libc headers in `include/` (so the result doesn't depend on the host),
and its syntax tree is written out as Java, one class for one source file.

`Main.java`, `rt/Mem.java`, `rt/Libc.java`, `rt/LongJmp.java`, `rt/Sdl.java`, `rt/Midi.java` and `rt/Png.java` are written by hand and are not touched.
**All other files are overwritten**: change the original (`np2kai.patch`) or the translator, not the generated Java.

## Usage

Needs Python 3, clang (tested with Homebrew llvm 23.1.7; the format of the syntax tree depends on the version) and the headers of SDL2.
From the top directory of this project:

```shell
$ git clone https://github.com/MERSEUS12/NP2kai-v2 target/translator/np2
$ git -C target/translator/np2 checkout 1d3c9629956a459496700dd276433a1b1def93b8
$ git -C target/translator/np2 apply $PWD/tools/translator/np2kai.patch
$ python3 tools/translator/tus.py    # optional: does every file compile? prints "0 bad"
$ tools/translator/regen.sh
```

| variable      | default                                | description                                 |
|---------------|----------------------------------------|---------------------------------------------|
| `NP2_WORK`    | `target/translator`                    | work directory (650 MB), has `np2/`         |
| `NP2_REPO`    | this project                           | where `src/main/` is written                |
| `NP2_CLANG`   | `/opt/homebrew/opt/llvm/bin/clang`     |                                             |
| `NP2_INCLUDE` | `/opt/homebrew/include`                | has `SDL2/SDL.h`                            |

## Files

| file         | description                                                                       |
|--------------|-----------------------------------------------------------------------------------|
| `units.txt`  | compiler flags and source files (the target `sdlnp21kai_sdl2` with some options added) |
| `tus.py`     | clang command line                                                                |
| `stage1.py`  | clang syntax trees, pruned                                                        |
| `ctypes_.py` | C types and layouts                                                               |
| `trans.py`   | one translation unit: declarations, constants                                     |
| `link.py`    | symbols of all units                                                              |
| `emit.py`    | functions, statements, expressions                                                |
| `gen.py`     | classes, resources, `rt/Fn.java`                                                  |
| `np2kai.patch` | changes of the original, see below                                              |

A C function which is not defined in the original's sources must exist as a static method of `rt.Libc` (or `rt.Sdl`).

## np2kai.patch

 * no change of behavior: `goto` into nested blocks is restructured, templates are instantiated explicitly
 * the accelerator boards draw without Windows/GTK
 * the host drive for Windows 9x/NT guests outside Windows: it didn't compile, the guest structures used the host's `MAX_PATH`,
   short names were never found, the root folder was compared with the wrong separators (every open failed on NT), and long names could overrun a buffer
