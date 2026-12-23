// ported from np2kai: sdl/np2.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.Statsave_h;
import vavi.apps.np2kai2.Timing;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menumbox;
import vavi.apps.np2kai2.embed.menubase.Menumbox_h;
import vavi.apps.np2kai2.fdd.Diskdrv;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.network.Net;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.struct.COMCFG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct.NP2WABCFG;
import vavi.apps.np2kai2.vram.Scrndraw;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2.c
 */
@SuppressWarnings("unused")
public final class Np2 {

    private Np2() {}

    public static final int appname = alloc(11, 4);
    public static final int np2oscfg = alloc(NP2OSCFG.SIZEOF, 4);
    public static int framecnt;
    public static int waitcnt;
    public static int framemax = 1;
    public static int lateframecount;
    public static final int datadir = alloc(3, 4);
    public static int s98logging;
    public static int s98log_count = 0;
    public static final int hddfolder = alloc(4096, 4);
    public static final int fddfolder = alloc(4096, 4);
    public static final int bmpfilefolder = alloc(4096, 4);
    public static final int bmpfilenumber = alloc(4, 4);
    public static final int modulefile = alloc(4096, 4);
    public static int draw32bit;
    public static int np2_main_disk_images_count = 0;
    public static int np2_main_cd_images_count = 0;
    public static final int np2_main_disk_images_paths = alloc(204800, 4);
    public static final int np2_main_cd_images_paths = alloc(20480, 4);
    public static final int np2_main_cd_drv = alloc(20, 4);
    public static int scrnmode = 0;
    public static int changescreeninit = 0;
    public static int mmxflag;

    static final int s_0 = cstr("Usage: %s [options]\n");
    static final int s_1 = cstr("\t--help   [-h]        : print this message\n");
    static final int s_2 = cstr("\t--config [-c] <file> : specify config file\n");
    static final int s_3 = cstr("np2.%s");
    static final int s_4 = cstr("Couldn't restart");
    static final int s_5 = cstr("Conflict!\n\n%s\nContinue?");
    static final int s_6 = cstr(".d88");
    static final int s_7 = cstr(".d98");
    static final int s_8 = cstr(".fdi");
    static final int s_9 = cstr(".hdm");
    static final int s_10 = cstr(".xdf");
    static final int s_11 = cstr(".dup");
    static final int s_12 = cstr(".2hd");
    static final int s_13 = cstr(".nfd");
    static final int s_14 = cstr(".fdd");
    static final int s_15 = cstr(".hd4");
    static final int s_16 = cstr(".hd5");
    static final int s_17 = cstr(".hd9");
    static final int s_18 = cstr(".h01");
    static final int s_19 = cstr(".hdb");
    static final int s_20 = cstr(".ddb");
    static final int s_21 = cstr(".dd6");
    static final int s_22 = cstr(".dd9");
    static final int s_23 = cstr(".dcp");
    static final int s_24 = cstr(".dcu");
    static final int s_25 = cstr(".flp");
    static final int s_26 = cstr(".bin");
    static final int s_27 = cstr(".tfd");
    static final int s_28 = cstr(".fim");
    static final int s_29 = cstr(".img");
    static final int s_30 = cstr(".ima");
    static final int s_31 = cstr("r");
    static final int s_32 = cstr("-h");
    static final int s_33 = cstr("--help");
    static final int s_34 = cstr("-c");
    static final int s_35 = cstr("--config");
    static final int s_36 = cstr("Invalid option.\n");
    static final int s_37 = cstr("XDG_CONFIG_HOME");
    static final int s_38 = cstr("HOME");
    static final int s_39 = cstr("/");
    static final int s_40 = cstr("/.config/");
    static final int s_41 = cstr("$HOME isn't defined.\n");
    static final int s_42 = cstr("%sdefault.ttf");
    static final int s_43 = cstr(".m3u");
    static final int s_44 = cstr(".hdi");
    static final int s_45 = cstr(".thd");
    static final int s_46 = cstr(".nhd");
    static final int s_47 = cstr(".vhd");
    static final int s_48 = cstr(".sln");
    static final int s_49 = cstr(".iso");
    static final int s_50 = cstr(".cue");
    static final int s_51 = cstr(".ccd");
    static final int s_52 = cstr(".mds");
    static final int s_53 = cstr(".nrg");
    static final int s_54 = cstr(".hdd");
    static final int s_55 = cstr(".hdn");

    /** initial values of the static data */
    public static void init_() {
        stz(appname, "sdlnp21kai");
        st8(np2oscfg + NP2OSCFG.KEYBOARD, Kbdmng_h.KEY_KEY106);
        init8(np2oscfg + NP2OSCFG.JOY1BTN, 1, 2, 5, 6);
        init8(np2oscfg + NP2OSCFG.JOYAXISMAP, 0, 1);
        init8(np2oscfg + NP2OSCFG.JOYAXISMAP + 2, 0, 1);
        init8(np2oscfg + NP2OSCFG.JOYBTNMAP, 0, 1, 0xff, 0xff);
        init8(np2oscfg + NP2OSCFG.JOYBTNMAP + 4, 0, 1, 0xff, 0xff);
        st8(np2oscfg + NP2OSCFG.xrollkey, 1);
        st8(np2oscfg + NP2OSCFG.snddrv, Soundmng_h.SNDDRV_SDL);
        st8(np2oscfg + NP2OSCFG.mpu + COMCFG.direct, 1 == 1 ? 1 : 0);
        st8(np2oscfg + NP2OSCFG.mpu + COMCFG.port, Commng_h.COMPORT_MIDI);
        st8(np2oscfg + NP2OSCFG.mpu + COMCFG.param, 0x3e);
        st32(np2oscfg + NP2OSCFG.mpu + COMCFG.speed, 19200);
        st8(np2oscfg + NP2OSCFG.smpuA + COMCFG.direct, 1 == 1 ? 1 : 0);
        st8(np2oscfg + NP2OSCFG.smpuA + COMCFG.port, Commng_h.COMPORT_MIDI);
        st8(np2oscfg + NP2OSCFG.smpuA + COMCFG.param, 0x3e);
        st32(np2oscfg + NP2OSCFG.smpuA + COMCFG.speed, 19200);
        st8(np2oscfg + NP2OSCFG.smpuB + COMCFG.direct, 1 == 1 ? 1 : 0);
        st8(np2oscfg + NP2OSCFG.smpuB + COMCFG.port, Commng_h.COMPORT_MIDI);
        st8(np2oscfg + NP2OSCFG.smpuB + COMCFG.param, 0x3e);
        st32(np2oscfg + NP2OSCFG.smpuB + COMCFG.speed, 19200);
        st8(np2oscfg + NP2OSCFG.com + COMCFG.direct, 1 == 1 ? 1 : 0);
        st8(np2oscfg + NP2OSCFG.com + COMCFG.port, Commng_h.COMPORT_NONE);
        st8(np2oscfg + NP2OSCFG.com + COMCFG.param, 0x3e);
        st32(np2oscfg + NP2OSCFG.com + COMCFG.speed, 19200);
        st8(np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.direct, 1 == 1 ? 1 : 0);
        st8(np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.port, Commng_h.COMPORT_NONE);
        st8(np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.param, 0x3e);
        st32(np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.speed, 19200);
        st8(np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.direct, 1 == 1 ? 1 : 0);
        st8(np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.port, Commng_h.COMPORT_NONE);
        st8(np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.param, 0x3e);
        st32(np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.speed, 19200);
        stz(datadir, "/");
        s98logging = 1 == 0 ? 1 : 0;
        init32(np2_main_cd_drv, 0xF, 0xF, 0xF, 0xF, 0xF);
    }

    public static void usage(int progname) {
        Libc.printf(s_0, va(progname));
        Libc.printf(s_1, 0);
        Libc.printf(s_2, 0);
    }

    /**
     * ---- resume
     */
    public static void getstatfilename(int path, int ext, int size) {
        final int fp = enter(32);
        final int filename = fp + 0;
        Libc.snprintf(filename, 32, s_3, va(ext));
        Milstr.milutf8_ncpy(path, Dosio.file_getcd(filename), size);
        leave(fp + 32);
    }

    public static int flagsave(int ext) {
        final int fp = enter(4096);
        int ret = 0;
        final int path = fp + 0;
        getstatfilename(path, ext, 4096);
        ret = Statsave.statsave_save(path);
        if (ret != 0) {
            Dosio.file_delete(path);
        }
        leave(fp + 4096);
        return ret;
    }

    public static void flagdelete(int ext) {
        final int fp = enter(4096);
        final int path = fp + 0;
        getstatfilename(path, ext, 4096);
        Dosio.file_delete(path);
        leave(fp + 4096);
    }

    public static int flagload(int ext, int title, int force) {
        final int fp = enter(6400);
        int ret = 0;
        int id = 0;
        final int path = fp + 0;
        final int buf = fp + 4096;
        final int buf2 = fp + 5120;
        getstatfilename(path, ext, 4096);
        id = Menubase_h.DID_YES;
        ret = Statsave.statsave_check(path, buf, 1024);
        if ((ret & ~Statsave_h.STATFLAG_DISKCHG) != 0) {
            Menumbox.menumbox(s_4, title, Menumbox_h.MBOX_OK | Menumbox_h.MBOX_ICONSTOP);
            id = Menubase_h.DID_NO;
        } else if (force == 0 && (ret & Statsave_h.STATFLAG_DISKCHG) != 0) {
            Libc.snprintf(buf2, 1280, s_5, va(buf));
            id = Menumbox.menumbox(buf2, title, Menumbox_h.MBOX_YESNOCAN | Menumbox_h.MBOX_ICONQUESTION);
        }
        if (id == Menubase_h.DID_YES) {
            Statsave.statsave_load(path);
        }
        leave(fp + 6400);
        return id;
    }

    public static void changescreen(int newmode) {
        int change = 0;
        int renewal = 0;
        int res = 0;
        change = scrnmode ^ newmode;
        renewal = change & Scrnmng_h.SCRNMODE_FULLSCREEN;
        if ((newmode & Scrnmng_h.SCRNMODE_FULLSCREEN) != 0) {
            renewal = renewal | change & Scrnmng_h.SCRNMODE_HIGHCOLOR;
        } else {
            renewal = renewal | change & Scrnmng_h.SCRNMODE_ROTATEMASK;
        }
        if (renewal != 0) {
            if (Menubase.menuvram != 0) {
                Menubase.menubase_close();
            }
            changescreeninit = 1;
            Soundmng.soundmng_stop();
            Scrnmng.scrnmng_destroy();
            Sysmenu.sysmenu_destroy();
            if (Scrnmng.scrnmng_create(newmode) == Common_h.SUCCESS) {
                scrnmode = newmode;
            } else {
                if (Scrnmng.scrnmng_create(scrnmode) != Common_h.SUCCESS) {
                    return;
                }
            }
            Sysmenu.sysmenu_create();
            changescreeninit = 0;
            Scrndraw.scrndraw_redraw();
            Soundmng.soundmng_play();
        } else {
            scrnmode = newmode;
        }
    }

    public static void processwait(int cnt) {
        if (Integer.compareUnsigned(Timing.timing_getcount(), cnt) >= 0) {
            // np2haxcore.I_ratio--;
            Timing.timing_setcount(0);
            framecnt = 0;
        } else {
            Taskmng.taskmng_sleep(1);
        }
    }

    public static int is_absolute(int path) {
        if (lds8(path) == '/' || lds8(path + 1) == ':') {
            return 1;
        }
        if (lds8(path) == '\\' && lds8(path + 1) == '\\') {
            return 1;
        }
        return 0;
    }

    public static void np2_main_getfullpath(int fullpath, int file, int base_dir) {
        int len = 0;
        Milstr.milutf8_ncpy(fullpath, file, 4096);
        len = Libc.strlen(fullpath);
        if (len > 1) {
            if (is_absolute(fullpath) == 0) {
                Milstr.milutf8_ncpy(fullpath, base_dir, 4096);
                Dosio.file_setseparator(fullpath, 4096);
                Milstr.milutf8_ncat(fullpath, file, 4096);
            }
        }
    }

    public static int np2_isfdimage(int file, int len) {
        int fd = 0;
        int ext = 0;
        if (len > 4) {
            ext = file + len - 4;
            if (Milstr.milutf8_cmp(ext, s_6) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_7) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_8) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_9) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_10) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_11) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_12) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_13) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_14) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_15) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_16) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_17) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_18) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_19) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_20) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_21) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_22) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_23) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_24) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_25) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_26) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_27) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_28) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_29) == 0) {
                fd = 1;
            } else if (Milstr.milutf8_cmp(ext, s_30) == 0) {
                fd = 1;
            }
        }
        return fd;
    }

    public static int np2_main_read_m3u(int file) {
        final int fp = enter(12288);
        int res = 0;
        final int line = fp + 0;
        final int name = fp + 4096;
        final int base_dir = fp + 8192;
        int f = 0;
        f = Libc.fopen(file, s_31);
        if (f == 0) {
            res = 1;
            leave(fp + 12288);
            return res;
        }
        Milstr.milutf8_ncpy(base_dir, file, 4096);
        Dosio.file_cutname(base_dir);
        while (Libc.fgets(f, 4096, line) != 0 && Integer.compareUnsigned(np2_main_disk_images_count, 204800 / 4096) < 0) {
            if (lds8(line) == '#') {
                continue;
            }
            int carriage_return = Libc.strchr(line, 13);
            if (carriage_return != 0) {
                st8(carriage_return, 0);
            }
            int newline = Libc.strchr(line, 10);
            if (newline != 0) {
                st8(newline, 0);
            }
            // Remove any beginning and ending quotes as these can cause issues when feeding the paths into command line later
            if (lds8(line) == '"') {
                Libc.memmove(line, line + 1, Libc.strlen(line));
            }
            if (lds8(line + (Libc.strlen(line) - 1)) == '"') {
                st8(line + (Libc.strlen(line) - 1), 0);
            }
            if (Integer.compareUnsigned(Libc.strlen(line), 4) > 0) {
                Milstr.milutf8_ncpy(name, line, 4096);
                if (lds8(line) != '/' && lds8(line + 1) != ':' && (lds8(line) != '\\' && lds8(line + 1) != '\\')) {
                    Milstr.milutf8_ncpy(name, base_dir, 4096);
                    Milstr.milutf8_ncat(name, line, 4096);
                }
                if (np2_isfdimage(name, Libc.strlen(name)) != 0) {
                    Milstr.milutf8_ncpy(np2_main_disk_images_paths + np2_main_disk_images_count * 4096, name, 4096);
                    np2_main_disk_images_count++;
                }
            }
        }
        Libc.fclose(f);
        leave(fp + 12288);
        return res;
    }

    public static int np2_main(int argc, int argv) {
        final int fp = enter(8224);
        int pos = 0;
        int p = 0;
        int id = 0;
        int i = 0;
        int j = 0;
        int imagetype = 0;
        int drvfdd = 0;
        int setmedia = 0;
        int drvhddSCSI = 0;
        int HDCount = 0;
        int CDCount = 0;
        final int CDDrv = fp + 0;
        final int CDArgv = fp + 16;
        int ext = 0;
        final int base_dir = fp + 32;
        final int fullpath = fp + 4128;
        int s_window = 0;
        int fcheck = 0;
        int config_home = 0;
        int home = 0;
        L5: {
            L4: {
                L3: {
                    L2: {
                        L1: {
                            // __LIBRETRO__
                            pos = 1;
                            while (pos < argc) {
                                p = ld32(argv + pos++ * 4);
                                if (Milstr.milutf8_cmp(p, s_32) == 0 || Milstr.milutf8_cmp(p, s_33) == 0) {
                                    usage(ld32(argv));
                                    break L5;
                                } else if (Milstr.milutf8_cmp(p, s_34) == 0 || Milstr.milutf8_cmp(p, s_35) == 0) {
                                    if (pos < argc) {
                                        Milstr.milutf8_ncpy(modulefile, ld32(argv + pos++ * 4), 4096);
                                    } else {
                                        Libc.printf(s_36, 0);
                                        break L5;
                                    }
                                }
                            }
                            config_home = Libc.getenv(s_37);
                            home = Libc.getenv(s_38);
                            if (config_home != 0 && lds8(config_home) == '/') {
                                // base dir
                                Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.biospath, config_home, 4096);
                                Milstr.milutf8_ncat(Pccore.np2cfg + NP2CFG.biospath, s_39, 4096);
                                Milstr.milutf8_ncat(Pccore.np2cfg + NP2CFG.biospath, appname, 4096);
                                Milstr.milutf8_ncat(Pccore.np2cfg + NP2CFG.biospath, s_39, 4096);
                            } else if (home != 0) {
                                // base dir
                                Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.biospath, home, 4096);
                                Milstr.milutf8_ncat(Pccore.np2cfg + NP2CFG.biospath, s_40, 4096);
                                Milstr.milutf8_ncat(Pccore.np2cfg + NP2CFG.biospath, appname, 4096);
                                Milstr.milutf8_ncat(Pccore.np2cfg + NP2CFG.biospath, s_39, 4096);
                            } else {
                                Libc.printf(s_41, 0);
                                break L5;
                            }
                            Dosio.file_setcd(Pccore.np2cfg + NP2CFG.biospath);
                            Milstr.milutf8_ncpy(base_dir, Pccore.np2cfg + NP2CFG.biospath, 4096);
                            // __LIBRETRO__
                            Ini.initload();
                            Wab.wabwin_readini();
                            // defined(SUPPORT_WAB)
                            mmxflag = havemmx() != 0 ? 0 : Np2_h.MMXFLAG_NOTSUPPORT;
                            draw32bit = (byte) ldu8(Pccore.np2cfg + NP2CFG.usegd5430);
                            Libc.snprintf(fullpath, 4096, s_42, va(Pccore.np2cfg + NP2CFG.biospath));
                            fcheck = Dosio.file_open_rb(fullpath);
                            if (fcheck != 0) {
                                Dosio.file_close(fcheck);
                                Fontmng.fontmng_setdeffontname(fullpath);
                            }
                            setmedia = drvhddSCSI = HDCount = CDCount = 0;
                            // __LIBRETRO__
                            for (i = 1; i < argc; i++) {
                                if (Integer.compareUnsigned(Libc.strlen(ld32(argv + i * 4)), 5) < 0) {
                                    continue;
                                }
                                if (lds8(ld32(argv + i * 4)) == '"' && lds8(ld32(argv + i * 4) + (Libc.strlen(ld32(argv + i * 4)) - 1)) == '"') {
                                    st32(argv + i * 4, ld32(argv + i * 4) + 1);
                                    st8(ld32(argv + i * 4) + (Libc.strlen(ld32(argv + i * 4)) - 1), 0);
                                }
                                imagetype = Np2_h.IMAGETYPE_UNKNOWN;
                                np2_main_getfullpath(fullpath, ld32(argv + i * 4), base_dir);
                                ext = fullpath + (Libc.strlen(fullpath) - 4);
                                if (Milstr.milutf8_cmp(ext, s_43) == 0) {
                                    imagetype = Np2_h.IMAGETYPE_OTHER;
                                    np2_main_read_m3u(fullpath);
                                }
                                if (np2_isfdimage(fullpath, Libc.strlen(fullpath)) != 0) {
                                    imagetype = Np2_h.IMAGETYPE_FDD;
                                    Milstr.milutf8_ncpy(np2_main_disk_images_paths + np2_main_disk_images_count * 4096, fullpath, 4096);
                                    np2_main_disk_images_count++;
                                }
                                if (imagetype == Np2_h.IMAGETYPE_UNKNOWN) {
                                    if (Milstr.milutf8_cmp(ext, s_44) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE;
                                    } else if (Milstr.milutf8_cmp(ext, s_45) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE;
                                    } else if (Milstr.milutf8_cmp(ext, s_46) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE;
                                    } else if (Milstr.milutf8_cmp(ext, s_47) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE;
                                    } else if (Milstr.milutf8_cmp(ext, s_48) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE;
                                    } else if (Milstr.milutf8_cmp(ext, s_49) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE_CD;
                                    } else if (Milstr.milutf8_cmp(ext, s_50) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE_CD;
                                    } else if (Milstr.milutf8_cmp(ext, s_51) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE_CD;
                                    } else if (Milstr.milutf8_cmp(ext, s_52) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE_CD;
                                    } else if (Milstr.milutf8_cmp(ext, s_53) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SASI_IDE_CD;
                                    }
                                    if (Milstr.milutf8_cmp(ext, s_54) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SCSI;
                                    } else if (Milstr.milutf8_cmp(ext, s_55) == 0) {
                                        imagetype = Np2_h.IMAGETYPE_SCSI;
                                    }
                                    switch (imagetype) {
                                    case Np2_h.IMAGETYPE_SASI_IDE:
                                        for (j = 0; j < 4; j++) {
                                            if (ldu8(Pccore.np2cfg + NP2CFG.idetype + j) == Sxsi_h.SXSIDEV_HDD) {
                                                if ((setmedia & 1 << j) == 0) {
                                                    Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.sasihdd + j * 4096, fullpath, 4096);
                                                    setmedia |= 1 << j;
                                                    HDCount++;
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case Np2_h.IMAGETYPE_SASI_IDE_CD:
                                        if (Integer.compareUnsigned(np2_main_cd_images_count, 20480 / 4096) < 0) {
                                            Milstr.milutf8_ncpy(np2_main_cd_images_paths + np2_main_cd_images_count * 4096, fullpath, 4096);
                                            for (j = 0; j < 4; j++) {
                                                if (ldu8(Pccore.np2cfg + NP2CFG.idetype + j) == Sxsi_h.SXSIDEV_CDROM) {
                                                    if ((setmedia & 1 << j) == 0) {
                                                        st32(np2_main_cd_drv + np2_main_cd_images_count * 4, j);
                                                        setmedia |= 1 << j;
                                                    }
                                                    break;
                                                }
                                            }
                                            np2_main_cd_images_count++;
                                        }
                                        break;
                                    case Np2_h.IMAGETYPE_SCSI:
                                        if (drvhddSCSI < 4) {
                                            Milstr.milutf8_ncpy(Pccore.np2cfg + NP2CFG.scsihdd + drvhddSCSI * 4096, fullpath, 4096);
                                            drvhddSCSI++;
                                        }
                                        break;
                                    }
                                }
                            }
                            if (Fontmng.fontmng_init() != Common_h.SUCCESS) {
                                break L4;
                            }
                            Inputmng.inputmng_init();
                            Keystat.keystat_initialize();
                            if (Sysmenu.sysmenu_create() != Common_h.SUCCESS) {
                                break L3;
                            }
                            st8(np2oscfg + NP2OSCFG.JOYPAD1, ldu8(np2oscfg + NP2OSCFG.JOYPAD1) | 2);
                            // __LIBRETRO__
                            Mousemng.mousemng_initialize();
                            Scrnmng.scrnmng_initialize();
                            if (Scrnmng.scrnmng_create(0) != Common_h.SUCCESS) {
                                break L2;
                            }
                            Soundmng.soundmng_initialize();
                            Commng.commng_initialize();
                            Sysmng.sysmng_initialize();
                            Taskmng.taskmng_initialize();
                            Pccore.pccore_init();
                            S98.S98_init();
                            Net.np2net_init();
                            Wab.np2wab_init();
                            Cirrus_vga.pc98_cirrus_vga_init();
                            Mousemng.mousemng_hidecursor(s_window);
                            // __LIBRETRO__
                            Scrndraw.scrndraw_redraw();
                            Pccore.pccore_reset();
                            if (ldu8(np2oscfg + NP2OSCFG.resume) != 0) {
                                id = flagload(Strres.str_sav, Strres.str_resume, 1 == 0 ? 1 : 0);
                                if (id == Menubase_h.DID_CANCEL) {
                                    break L1;
                                }
                            }
                            // defined(SUPPORT_RESUME)
                            for (i = 0; Integer.compareUnsigned(i, np2_main_cd_images_count) < 0; i++) {
                                if (i < 1) {
                                    Sxsi.sxsi_devopen(ld32(np2_main_cd_drv + i * 4) & 0xff, np2_main_cd_images_paths + i * 4096);
                                }
                            }
                            drvfdd = 0;
                            for (i = 0; Integer.compareUnsigned(i, np2_main_disk_images_count) < 0; i++) {
                                if (i < 2) {
                                    Diskdrv.diskdrv_setfddex(i & 0xff, np2_main_disk_images_paths + i * 4096, Common_h.FTYPE_NONE, 0);
                                }
                            }
                            // printf("bd:%s\n",base_dir);
                            // printf("fdin:%d\n",drvfdd);
                            // printf("hdin:%d\n",HDCount);
                            // printf("cdin:%d\n",CDCount);
                            // defined(SUPPORT_RESUME)
                            // SDL_Quit();
                            // __LIBRETRO__
                            np2exec();
                            // __LIBRETRO__
                            Pccore.pccore_cfgupdate();
                            if (ldu8(np2oscfg + NP2OSCFG.resume) != 0) {
                                flagsave(Strres.str_sav);
                            } else {
                                flagdelete(Strres.str_sav);
                            }
                            st8(np2oscfg + NP2OSCFG.JOYPAD1, ldu8(np2oscfg + NP2OSCFG.JOYPAD1) & 1);
                            // __LIBRETRO__
                            Net.np2net_shutdown();
                            Cirrus_vga.pc98_cirrus_vga_shutdown();
                            Wab.np2wab_shutdown();
                            Pccore.pccore_term();
                            S98.S98_trash();
                            Soundmng.soundmng_deinitialize();
                            Sysmng.sysmng_deinitialize();
                            Scrnmng.scrnmng_destroy();
                            Sysmenu.sysmenu_destroy();
                            Wab.wabwin_writeini();
                            st32(Wab.np2wabcfg + NP2WABCFG.readonly, ldu8(np2oscfg + NP2OSCFG.readonly));
                            // defined(SUPPORT_WAB)
                            Sdl.SDL_Quit();
                            // __LIBRETRO__
                            leave(fp + 8224);
                            return Common_h.SUCCESS;
                        }
                        Pccore.pccore_term();
                        S98.S98_trash();
                        Soundmng.soundmng_deinitialize();
                    }
                    // defined(SUPPORT_RESUME)
                    Scrnmng.scrnmng_destroy();
                }
                Sysmenu.sysmenu_destroy();
            }
            Sdl.SDL_Quit();
        }
        leave(fp + 8224);
        return Common_h.FAILURE;
    }

    public static int havemmx() {
        return 0;
    }

    public static void np2exec() {
        while (Taskmng.task_avail != 0) {
            if (Statsave.g_u8ControlState == 1) {
                Statsave.statsave_save_d();
            } else if (Statsave.g_u8ControlState == 2) {
                Statsave.statsave_load_d();
            }
            Statsave.g_u8ControlState = 0;
            Taskmng.taskmng_rol();
            // emscripten_sleep_with_yield(0);
            if (ldu8(np2oscfg + NP2OSCFG.NOWAIT) != 0) {
                Pccore.pccore_exec(framecnt == 0 ? 1 : 0);
                if (ldu8(np2oscfg + NP2OSCFG.DRAW_SKIP) != 0) {
                    // nowait frame skip
                    framecnt++;
                    if (Integer.compareUnsigned(framecnt, ldu8(np2oscfg + NP2OSCFG.DRAW_SKIP)) >= 0) {
                        processwait(0);
                    }
                } else {
                    // nowait auto skip
                    framecnt = 1;
                    if (Timing.timing_getcount() != 0) {
                        processwait(0);
                    }
                }
            } else if (ldu8(np2oscfg + NP2OSCFG.DRAW_SKIP) != 0) {
                // frame skip
                if (Integer.compareUnsigned(framecnt, ldu8(np2oscfg + NP2OSCFG.DRAW_SKIP)) < 0) {
                    Pccore.pccore_exec(framecnt == 0 ? 1 : 0);
                    framecnt++;
                } else {
                    processwait(ldu8(np2oscfg + NP2OSCFG.DRAW_SKIP));
                }
            } else {
                // auto skip
                if (waitcnt == 0) {
                    int cnt = 0;
                    Pccore.pccore_exec(framecnt == 0 ? 1 : 0);
                    framecnt++;
                    cnt = Timing.timing_getcount();
                    if (Integer.compareUnsigned(framecnt, cnt) > 0) {
                        waitcnt = framecnt;
                        if (Integer.compareUnsigned(framemax, 1) > 0) {
                            framemax--;
                        }
                    } else if (Integer.compareUnsigned(framecnt, framemax) >= 0) {
                        if (Integer.compareUnsigned(framemax, 12) < 0) {
                            framemax++;
                        }
                        if (Integer.compareUnsigned(cnt, 12) >= 0) {
                            Timing.timing_reset();
                        } else {
                            Timing.timing_setcount(cnt - framecnt);
                        }
                        framecnt = 0;
                    }
                } else {
                    processwait(waitcnt);
                    waitcnt = framecnt;
                }
            }
        }
    }
}
