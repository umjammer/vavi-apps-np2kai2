// ported from np2kai: sound/vermouth/midimod.c

package vavi.apps.np2kai2.sound.vermouth;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.common.Textfile;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.MIDIOUTLAEXPARAM;
import vavi.apps.np2kai2.struct._MIDIMOD;
import vavi.apps.np2kai2.struct._PATHLIST;
import vavi.apps.np2kai2.struct._TONECFG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midimod.c
 */
@SuppressWarnings("unused")
public final class Midimod {

    private Midimod() {}

    public static final int CFG_DIR = 0;
    public static final int CFG_SOURCE = 1;
    public static final int CFG_DEFAULT = 2;
    public static final int CFG_BANK = 3;
    public static final int CFG_DRUM = 4;
    public static final int VAL_EXIST = 1;
    public static final int VAL_SIGN = 2;

    public static final int str_dir = alloc(4, 4);
    public static final int str_source = alloc(7, 4);
    public static final int str_default = alloc(8, 4);
    public static final int str_bank = alloc(5, 4);
    public static final int str_drumset = alloc(8, 4);
    public static final int cfgstr = alloc(20, 4);
    public static final int str_amp = alloc(4, 4);
    public static final int str_keep = alloc(5, 4);
    public static final int str_note = alloc(5, 4);
    public static final int str_pan = alloc(4, 4);
    public static final int str_strip = alloc(6, 4);
    public static final int str_left = alloc(5, 4);
    public static final int str_center = alloc(7, 4);
    public static final int str_right = alloc(6, 4);
    public static final int str_env = alloc(4, 4);
    public static final int str_loop = alloc(5, 4);
    public static final int str_tail = alloc(5, 4);
    public static final int file_timiditycfg = alloc(13, 4);
    public static final int str_basedir = alloc(11, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_dir, "dir");
        stz(str_source, "source");
        stz(str_default, "default");
        stz(str_bank, "bank");
        stz(str_drumset, "drumset");
        init32(cfgstr, str_dir, str_source, str_default, str_bank, str_drumset);
        stz(str_amp, "amp");
        stz(str_keep, "keep");
        stz(str_note, "note");
        stz(str_pan, "pan");
        stz(str_strip, "strip");
        stz(str_left, "left");
        stz(str_center, "center");
        stz(str_right, "right");
        stz(str_env, "env");
        stz(str_loop, "loop");
        stz(str_tail, "tail");
        stz(file_timiditycfg, "timidity.cfg");
        stz(str_basedir, "${basedir}");
    }

    public static void pathadd(int mod, int path) {
        final int fp = enter(4112);
        final int pl = fp + 0;
        int p = 0;
        Libc.memset(pl, 0, _PATHLIST.SIZEOF);
        if (path != 0) {
            st8(pl + _PATHLIST.path, 0);
            // separator change!
            Dosio.file_catname(pl + _PATHLIST.path, path, 4096 / 1);
            if (lds8(path) != 0) {
                Dosio.file_setseparator(pl + _PATHLIST.path, 4096 / 1);
            }
        }
        st32(pl + _PATHLIST.next, ld32(mod + _MIDIMOD.pathlist));
        p = ld32(pl + _PATHLIST.next);
        while (p != 0) {
            if (Milstr.milutf8_cmp(p + _PATHLIST.path, pl + _PATHLIST.path) == 0) {
                leave(fp + 4112);
                return;
            }
            p = ld32(p + _PATHLIST.next);
        }
        p = Lstarray.listarray_append(ld32(mod + _MIDIMOD.pathtbl), pl);
        if (p != 0) {
            st32(mod + _MIDIMOD.pathlist, p);
        }
        leave(fp + 4112);
    }

    public static void pathaddex(int mod, int path) {
        final int fp = enter(4096);
        final int _path = fp + 0;
        if (Milstr.milutf8_memcmp(path, str_basedir) != 0) {
            pathadd(mod, path);
        } else {
            Milstr.milutf8_ncpy(_path, Dosio.file_getcd(Strres.str_null), 4096 / 1);
            Dosio.file_cutseparator(_path);
            Dosio.file_catname(_path, path + 10, 4096 / 1);
            pathadd(mod, _path);
        }
        leave(fp + 4096);
    }

    public static int cfggetarg(int str, int arg, int maxarg) {
        int ret = 0;
        int quot = 0;
        int p = 0;
        int c = 0;
        L1: {
            ret = 0;
            while (maxarg-- != 0) {
                quot = 1 == 0 ? 1 : 0;
                while (true) {
                    c = lds8(str);
                    if (c == 0 || c == 0x23) {
                        break L1;
                    }
                    if (c < 0 || c > 0x20) {
                        break;
                    }
                    str++;
                }
                st32(arg + ret++ * 4, str);
                p = str;
                while (true) {
                    c = lds8(str);
                    if (c == 0) {
                        break;
                    }
                    str++;
                    if (c == 0x22) {
                        quot = quot == 0 ? 1 : 0;
                    } else if (quot != 0) {
                        st8(p++, c);
                    } else if (c == 0x23) {
                        st8(p, 0);
                        break L1;
                    } else if (c < 0 || c > 0x20) {
                        st8(p++, c);
                    } else {
                        break;
                    }
                }
                st8(p, 0);
            }
        }
        return ret;
    }

    public static int seachr(int str, int sepa) {
        int c = 0;
        while (true) {
            c = lds8(str);
            if (c == 0) {
                break;
            }
            if (c == sepa) {
                return str;
            }
            str++;
        }
        return 0;
    }

    public static int cfggetval(int str, int val) {
        int ret = 0;
        int flag = 0;
        int c = 0;
        ret = 0;
        flag = 0;
        c = lds8(str);
        if (c == '+') {
            str++;
        } else if (c == '-') {
            str++;
            flag |= VAL_SIGN;
        }
        while (true) {
            c = lds8(str++);
            c -= '0';
            if (Integer.compareUnsigned(c, 10) < 0) {
                ret *= 10;
                ret += c;
                flag |= VAL_EXIST;
            } else {
                break;
            }
        }
        if ((flag & VAL_EXIST) != 0) {
            if ((flag & VAL_SIGN) != 0) {
                ret *= -1;
            }
            if (val != 0) {
                st32(val, ret);
            }
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static void settone(int mod, int bank, int argc, int argv) {
        final int fp = enter(16);
        final int val_p = fp + 0;
        int tone = 0;
        int name = 0;
        int i = 0;
        int key = 0;
        int data = 0;
        int flag = 0;
        if (bank < 0 || bank >= 128 * 2 || argc < 2 || cfggetval(ld32(argv), val_p) != Common_h.SUCCESS || ld32(val_p) < 0 || ld32(val_p) >= 128) {
            leave(fp + 16);
            return;
        }
        tone = ld32(mod + _MIDIMOD.tonecfg + bank * 4);
        if (tone == 0) {
            tone = Libc.malloc(_TONECFG.SIZEOF * 128);
            if (tone == 0) {
                leave(fp + 16);
                return;
            }
            st32(mod + _MIDIMOD.tonecfg + bank * 4, tone);
            Libc.memset(tone, 0, _TONECFG.SIZEOF * 128);
        }
        tone += ld32(val_p) * _TONECFG.SIZEOF;
        name = ld32(tone + _TONECFG.name);
        if (name == 0) {
            name = Lstarray.listarray_append(ld32(mod + _MIDIMOD.namelist), 0);
            st32(tone + _TONECFG.name, name);
        }
        if (name != 0) {
            st8(name, 0);
            Dosio.file_catname(name, ld32(argv + 4), 64);
        }
        flag = Midimod_h.TONECFG_EXIST;
        st32(tone + _TONECFG.amp, Midimod_h.TONECFG_AUTOAMP);
        st8(tone + _TONECFG.pan, Midimod_h.TONECFG_VARIABLE);
        if ((bank & 1) == 0) {
            // for tone
            st8(tone + _TONECFG.note, Midimod_h.TONECFG_VARIABLE);
        } else {
            // for drums
            flag = flag | (Midimod_h.TONECFG_NOLOOP | Midimod_h.TONECFG_NOENV);
            st8(tone + _TONECFG.note, ld32(val_p) & 0xff);
        }
        for (i = 2; i < argc; i++) {
            key = ld32(argv + i * 4);
            data = seachr(key, '=');
            if (data == 0) {
                continue;
            }
            st8(data++, 0);
            if (Milstr.milutf8_cmp(key, str_amp) == 0) {
                if (cfggetval(data, val_p) == Common_h.SUCCESS) {
                    if (ld32(val_p) < 0) {
                        st32(val_p, 0);
                    } else if (ld32(val_p) > 400) {
                        st32(val_p, 400);
                    }
                    st32(tone + _TONECFG.amp, ld32(val_p));
                }
            } else if (Milstr.milutf8_cmp(key, str_keep) == 0) {
                if (Milstr.milutf8_cmp(data, str_env) == 0) {
                    flag = flag & ~Midimod_h.TONECFG_NOENV;
                    flag = flag | Midimod_h.TONECFG_KEEPENV;
                } else if (Milstr.milutf8_cmp(data, str_loop) == 0) {
                    flag = flag & ~Midimod_h.TONECFG_NOLOOP;
                }
            } else if (Milstr.milutf8_cmp(key, str_note) == 0) {
                if (cfggetval(data, val_p) == Common_h.SUCCESS && ld32(val_p) >= 0 && ld32(val_p) < 128) {
                    st8(tone + _TONECFG.note, ld32(val_p) & 0xff);
                }
            } else if (Milstr.milutf8_cmp(key, str_pan) == 0) {
                if (Milstr.milutf8_cmp(data, str_left) == 0) {
                    st32(val_p, 0);
                } else if (Milstr.milutf8_cmp(data, str_center) == 0) {
                    st32(val_p, 64);
                } else if (Milstr.milutf8_cmp(data, str_right) == 0) {
                    st32(val_p, 127);
                } else if (cfggetval(data, val_p) == Common_h.SUCCESS) {
                    if (ld32(val_p) < -100) {
                        st32(val_p, -100);
                    } else if (ld32(val_p) > 100) {
                        st32(val_p, 100);
                    }
                    st32(val_p, ld32(val_p) + 100);
                    st32(val_p, ld32(val_p) * 127);
                    st32(val_p, ld32(val_p) + 100);
                    st32(val_p, ld32(val_p) / 200);
                } else {
                    continue;
                }
                st8(tone + _TONECFG.pan, ld32(val_p) & 0xff);
            } else if (Milstr.milutf8_cmp(key, str_strip) == 0) {
                if (Milstr.milutf8_cmp(data, str_env) == 0) {
                    flag = flag & ~Midimod_h.TONECFG_KEEPENV;
                    flag = flag | Midimod_h.TONECFG_NOENV;
                } else if (Milstr.milutf8_cmp(data, str_loop) == 0) {
                    flag = flag | Midimod_h.TONECFG_NOLOOP;
                } else if (Milstr.milutf8_cmp(data, str_tail) == 0) {
                    flag = flag | Midimod_h.TONECFG_NOTAIL;
                }
            }
        }
        st8(tone + _TONECFG.flag, flag);
        leave(fp + 16);
    }

    public static int midimod_getfile(int mod, int filename, int path, int size) {
        int p = 0;
        int attr = 0;
        L1: {
            if (filename == 0 || lds8(filename) == 0 || path == 0 || size == 0) {
                break L1;
            }
            p = ld32(mod + _MIDIMOD.pathlist);
            while (p != 0) {
                Milstr.milutf8_ncpy(path, p + _PATHLIST.path, size);
                Dosio.file_catname(path, filename, size);
                attr = Dosio.file_attr(path);
                if (attr != -1) {
                    return Common_h.SUCCESS;
                }
                p = ld32(p + _PATHLIST.next);
            }
        }
        return Common_h.FAILURE;
    }

    public static int cfgfile_load(int mod, int filename, int depth) {
        final int fp = enter(1104);
        int tfh = 0;
        final int buf = fp + 0;
        int bank = 0;
        int i = 0;
        int argc = 0;
        final int argv = fp + 1024;
        final int val_p = fp + 1088;
        int cfg = 0;
        L1: {
            bank = -1;
            if (depth >= 16 || midimod_getfile(mod, filename, buf, 1024 / 1) != Common_h.SUCCESS) {
                break L1;
            }
            // TRACEOUT(("open: %s", buf));
            tfh = Textfile.textfile_open(buf, 0x1000);
            if (tfh == 0) {
                break L1;
            }
            while (Textfile.textfile_read(tfh, buf, 1024 / 1) == Common_h.SUCCESS) {
                argc = cfggetarg(buf, argv, 64 / 4);
                if (argc < 2) {
                    continue;
                }
                cfg = 0;
                while (Integer.compareUnsigned(cfg, 20 / 4) < 0) {
                    if (Milstr.milutf8_cmp(ld32(argv), ld32(cfgstr + cfg * 4)) == 0) {
                        break;
                    }
                    cfg++;
                }
                switch (cfg) {
                case CFG_DIR:
                    for (i = 1; i < argc; i++) {
                        pathaddex(mod, ld32(argv + i * 4));
                    }
                    break;
                case CFG_SOURCE:
                    for (i = 1; i < argc; i++) {
                        depth++;
                        cfgfile_load(mod, ld32(argv + i * 4), depth);
                        depth--;
                    }
                    break;
                case CFG_DEFAULT:
                    break;
                case CFG_BANK:
                case CFG_DRUM:
                    if (cfggetval(ld32(argv + 4), val_p) == Common_h.SUCCESS && ld32(val_p) >= 0 && ld32(val_p) < 128) {
                        st32(val_p, ld32(val_p) << 1);
                        if (cfg == CFG_DRUM) {
                            st32(val_p, ld32(val_p) + 1);
                        }
                        bank = ld32(val_p);
                    }
                    break;
                default:
                    settone(mod, bank, argc, argv);
                    break;
                }
            }
            Textfile.textfile_close(tfh);
            leave(fp + 1104);
            return Common_h.SUCCESS;
        }
        leave(fp + 1104);
        return Common_h.FAILURE;
    }

    public static int midimod_create(int samprate) {
        int size = 0;
        int ret = 0;
        int r = 0;
        L2: {
            L1: {
                size = _MIDIMOD.SIZEOF;
                size += 4 * 128 * 2;
                size += _TONECFG.SIZEOF * 128 * 2;
                ret = Libc.malloc(size);
                if (ret == 0) {
                    break L2;
                }
                Libc.memset(ret, 0, size);
                st32(ret + _MIDIMOD.samprate, samprate);
                st32(ret + _MIDIMOD.tone, ret + 1 * _MIDIMOD.SIZEOF);
                st32(ret + _MIDIMOD.tone + 4, ld32(ret + _MIDIMOD.tone) + 512);
                st32(ret + _MIDIMOD.tonecfg, ld32(ret + _MIDIMOD.tone + 4) + 512);
                st32(ret + _MIDIMOD.tonecfg + 4, ld32(ret + _MIDIMOD.tonecfg) + 128 * _TONECFG.SIZEOF);
                st32(ret + _MIDIMOD.pathtbl, Lstarray.listarray_new(_PATHLIST.SIZEOF, 16));
                pathadd(ret, 0);
                pathadd(ret, Dosio.file_getcd(Strres.str_null));
                st32(ret + _MIDIMOD.namelist, Lstarray.listarray_new(64, 128));
                r = cfgfile_load(ret, file_timiditycfg, 0);
                if (r != Common_h.SUCCESS) {
                    break L1;
                }
                midimod_lock(ret);
                return ret;
            }
            Lstarray.listarray_destroy(ld32(ret + _MIDIMOD.namelist));
            Lstarray.listarray_destroy(ld32(ret + _MIDIMOD.pathtbl));
            Libc.free(ret);
        }
        return 0;
    }

    public static void midimod_lock(int mod) {
        st32(mod + _MIDIMOD.lockcount, ld32(mod + _MIDIMOD.lockcount) + 1);
    }

    public static void midimod_unlock(int mod) {
        int r = 0;
        int bank = 0;
        if (ld32(mod + _MIDIMOD.lockcount) == 0) {
            return;
        }
        st32(mod + _MIDIMOD.lockcount, ld32(mod + _MIDIMOD.lockcount) - 1);
        if (ld32(mod + _MIDIMOD.lockcount) != 0) {
            return;
        }
        r = 128;
        do {
            r--;
            Midinst.inst_bankfree(mod, r);
        } while (r != 0);
        for (r = 2; Integer.compareUnsigned(r, 128 * 2) < 0; r++) {
            bank = ld32(mod + _MIDIMOD.tonecfg + r * 4);
            if (bank != 0) {
                Libc.free(bank);
            }
        }
        Lstarray.listarray_destroy(ld32(mod + _MIDIMOD.namelist));
        Lstarray.listarray_destroy(ld32(mod + _MIDIMOD.pathtbl));
        Libc.free(mod);
    }

    public static void midimod_destroy(int mod) {
        if (mod != 0) {
            midimod_unlock(mod);
        }
    }

    public static int midimod_cfgload(int mod, int filename) {
        return cfgfile_load(mod, filename, 0);
    }

    public static void midimod_loadprogram(int mod, int num) {
        int bank = 0;
        if (mod != 0) {
            bank = num >>> 8 & 0x7f;
            num &= 0x7f;
            if (Midinst.inst_singleload(mod, bank << 1, num) != Midiout_h.MIDIOUT_SUCCESS) {
                Midinst.inst_singleload(mod, 0, num);
            }
        }
    }

    public static void midimod_loadrhythm(int mod, int num) {
        int bank = 0;
        if (mod != 0) {
            bank = num >>> 8 & 0x7f;
            num &= 0x7f;
            if (Midinst.inst_singleload(mod, (bank << 1) + 1, num) != Midiout_h.MIDIOUT_SUCCESS) {
                Midinst.inst_singleload(mod, 1, num);
            }
        }
    }

    public static void midimod_loadgm(int mod) {
        if (mod != 0) {
            Midinst.inst_bankload(mod, 0);
            Midinst.inst_bankload(mod, 1);
        }
    }

    public static void midimod_loadall(int mod) {
        int b = 0;
        if (mod != 0) {
            for (b = 0; Integer.compareUnsigned(b, 128 * 2) < 0; b++) {
                Midinst.inst_bankload(mod, b);
            }
        }
    }

    public static int midimod_loadallex(int mod, int cb, int userdata) {
        final int fp = enter(32);
        int result = 0;
        final int param = fp + 0;
        int b = 0;
        result = Midiout_h.MIDIOUT_SUCCESS;
        if (mod != 0) {
            Libc.memset(param, 0, MIDIOUTLAEXPARAM.SIZEOF);
            st32(param + MIDIOUTLAEXPARAM.userdata, userdata);
            for (b = 0; Integer.compareUnsigned(b, 128 * 2) < 0; b++) {
                st32(param + MIDIOUTLAEXPARAM.totaltones, ld32(param + MIDIOUTLAEXPARAM.totaltones) + Midinst.inst_gettones(mod, b));
            }
            for (b = 0; Integer.compareUnsigned(b, 128 * 2) < 0; b++) {
                st32(param + MIDIOUTLAEXPARAM.bank, b);
                result = Midinst.inst_bankloadex(mod, b, cb, param);
                if (result != Midiout_h.MIDIOUT_SUCCESS) {
                    break;
                }
            }
        }
        leave(fp + 32);
        return result;
    }
}
