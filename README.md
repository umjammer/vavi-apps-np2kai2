[![Release](https://jitpack.io/v/umjammer/vavi-apps-np2kai2.svg)](https://jitpack.io/#umjammer/vavi-apps-np2kai2)
[![Java CI](https://github.com/umjammer/vavi-apps-np2kai2/actions/workflows/maven.yml/badge.svg)](https://github.com/umjammer/vavi-apps-np2kai2/actions/workflows/maven.yml)
[![CodeQL](https://github.com/umjammer/vavi-apps-np2kai2/actions/workflows/codeql.yml/badge.svg)](https://github.com/umjammer/vavi-apps-np2kai2/actions/workflows/codeql.yml)
![Java](https://img.shields.io/badge/Java-25-b07219)

# vavi-apps-np2kai2

A PC-9801/9821 emulator in pure Java, a port of [NP2kai-v2](https://github.com/MERSEUS12/NP2kai-v2)
(the full `sdlnp21kai` configuration: IA-32 cpu with FPU/MMX/SSE, SDL front end).
The os dependent part is written with `javax.swing`, `javax.sound.sampled` and `javax.sound.midi`.

## Install

 * [maven](https://jitpack.io/#umjammer/vavi-apps-np2kai2)

## Usage

```shell
$ mvn package
$ java -jar target/vavi-apps-np2kai2-0.0.1-SNAPSHOT.jar "Ys II.d88"
```

 * floppy images (`.d88 .fdi .nfd .hdm` ...) are set to drive 1, 2, hard disk images (`.hdi .nhd .thd .vhd`: IDE, `.hdd .hdn`: SCSI)
   and cd images (`.iso .cue .ccd .mds .nrg`) are attached in the order of the arguments
 * `F11` ... menu (disks, reset, screen, sound board, save state, ...)
 * click the screen to capture the mouse, middle button or `F11` releases it (if the mouse is enabled in the menu)
 * configuration, roms and `default.ttf` are read from `~/.config/sdlnp21kai/` (`$XDG_CONFIG_HOME/sdlnp21kai/`), the same files as the original uses.
   the configuration is written at exit.

### host drive

A folder of the host appears as a drive of the guest. Settings in `np21kai.cfg` (`[NekoProject21kai]`):

| key        | description                                                          |
|------------|----------------------------------------------------------------------|
| `use_hdrv` | `true`: enable                                                       |
| `hdrvroot` | the folder                                                           |
| `hdrv_acc` | sum of 1: read, 2: write, 4: delete                                  |
| `usehdrvn` | `true`: also enable the interface for Windows NT guests              |

Each guest needs its driver, found in the original's [np2tool](https://github.com/MERSEUS12/NP2kai-v2/tree/main/np2tool):
DOS `HOSTDRV.COM`, Windows 9x `hostdrv9x/`, Windows NT `hostdrvnt/`.
DOS is tested with a real installation. The Windows interfaces are tested only with a program that speaks the drivers' protocol, not with a real Windows.

### system properties

| property             | default  | description                                              |
|----------------------|----------|----------------------------------------------------------|
| `np2.volume`         | 20       | master volume 0 ~ 100                                    |
| `np2.audio`          |          | `none`: no sound                                         |
| `np2.audio.dump`     |          | a file, writes raw pcm (s16le stereo)                    |
| `np2.video`          |          | `none`: no window                                        |
| `np2.scale`          | 1        | window size                                              |
| `np2.mouse.grab`     | true     | `false`: never confines the mouse pointer                |
| `np2.keyboard.jis`   | detected | `true`/`false`: layout of the host keyboard              |
| `np2.heap`           | auto     | emulator memory [MB], max 2047 (includes `ExMemory`)     |
| `np2.env.NAME`       |          | overrides the environment variable `NAME`                |

## Structure

 * `vavi.apps.np2kai2.**` ... translated 1:1 from C/C++, one class for one source file, functions keep their names
 * `vavi.apps.np2kai2.struct` ... offsets of the C structures
 * `vavi.apps.np2kai2.rt` ... runtime: memory (one `byte[]`, a pointer is an `int`), libc, SDL (swing, sound), MIDI
 * [tools/translator](tools/translator) ... the translator which generated all but `Main` and `rt` (except `rt.Fn`), and the patch for the original

Different from the original

 * the display of the accelerator boards (Cirrus CL-GD54xx, GA-1280A) works, the original draws them only on Windows/GTK
 * the host drive for Windows 9x/NT guests works on any os, the original has it only in the Windows version
 * letters in the menu are aligned to the base line

Not ported: libcdio (cd images are read by the original's own readers), TAP network, joystick,
npdisp, native plug-ins, and windows/tools of the Windows, GTK and wx front ends.

## References

 * https://github.com/MERSEUS12/NP2kai-v2 (1d3c962)
 * https://github.com/AZO234/NP2kai

### License

MIT, derived from Neko Project II and its descendants. Parts have their own licenses (fmgen, ymfm, SoftFloat, ...), see [licenses/np2kai](licenses/np2kai).
GPL parts of the original (DOSBox FPU, MAME OPL3) are not used.

## TODO

 * joystick, TAP networking, libcdio
