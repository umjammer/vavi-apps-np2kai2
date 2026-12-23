// ported from np2kai: fdd/sxsihdd_nvl.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.SASIHDD;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.struct.sxsihdd_nvl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sxsihdd_nvl.c
 */
@SuppressWarnings("unused")
public final class Sxsihdd_nvl {

    private Sxsihdd_nvl() {}

    public static final int fp_hdd_close = fn((Fn.V_I) Sxsihdd_nvl::hdd_close);
    public static final int fp_hdd_format = fn((Fn.I_IJ) Sxsihdd_nvl::hdd_format);
    public static final int fp_hdd_read = fn((Fn.I_IJII) Sxsihdd_nvl::hdd_read);
    public static final int fp_hdd_reopen = fn((Fn.I_I) Sxsihdd_nvl::hdd_reopen);
    public static final int fp_hdd_state_load = fn((Fn.I_II) Sxsihdd_nvl::hdd_state_load);
    public static final int fp_hdd_state_save = fn((Fn.I_II) Sxsihdd_nvl::hdd_state_save);
    public static final int fp_hdd_write = fn((Fn.I_IJII) Sxsihdd_nvl::hdd_write);

    static final int s_0 = cstr("libnvl.so");
    static final int s_1 = cstr("_1");
    static final int s_2 = cstr("_2");
    static final int s_3 = cstr("_3");
    static final int s_4 = cstr("_4");
    static final int s_5 = cstr("_5");
    static final int s_6 = cstr("_7");

    public static int nvl_check() {
        int hModule = 0;
        L1: {
            hModule = 0;
            hModule = Libc.dlopen(s_0, 1);
            if (hModule == 0) {
                return 1 == 0 ? 1 : 0;
            }
            if (Libc.dlsym(hModule, s_1) == 0) {
                break L1;
            }
            if (Libc.dlsym(hModule, s_2) == 0) {
                break L1;
            }
            if (Libc.dlsym(hModule, s_3) == 0) {
                break L1;
            }
            if (Libc.dlsym(hModule, s_4) == 0) {
                break L1;
            }
            if (Libc.dlsym(hModule, s_5) == 0) {
                break L1;
            }
            if (Libc.dlsym(hModule, s_6) == 0) {
                break L1;
            }
            Libc.dlclose(hModule);
            return 1 == 1 ? 1 : 0;
        }
        Libc.dlclose(hModule);
        return 1 == 0 ? 1 : 0;
    }

    /**
     * __declspec(noinline)
     */
    public static void nvl_close(int p) {
        if (p == 0) {
            return;
        }
        if (ld32(p + sxsihdd_nvl.pv) != 0) {
            Fn.V_I(ld32(p + sxsihdd_nvl.f2)).call(ld32(p + sxsihdd_nvl.pv));
        }
        if (ld32(p + sxsihdd_nvl.hModule) != 0) {
            Libc.dlclose(ld32(p + sxsihdd_nvl.hModule));
        }
        Libc.free(p);
    }

    public static int nvl_open(int fname) {
        int p = 0;
        int hModule = 0;
        L1: {
            p = 0;
            hModule = 0;
            p = Libc.malloc(sxsihdd_nvl.SIZEOF);
            if (p == 0) {
                break L1;
            }
            st32(p + sxsihdd_nvl.hModule, 0);
            st32(p + sxsihdd_nvl.pv, 0);
            st32(p + sxsihdd_nvl.hModule, Libc.dlopen(s_0, 1));
            if (ld32(p + sxsihdd_nvl.hModule) == 0) {
                break L1;
            }
            st32(p + sxsihdd_nvl.f1, Libc.dlsym(ld32(p + sxsihdd_nvl.hModule), s_1));
            st32(p + sxsihdd_nvl.f2, Libc.dlsym(ld32(p + sxsihdd_nvl.hModule), s_2));
            st32(p + sxsihdd_nvl.f3, Libc.dlsym(ld32(p + sxsihdd_nvl.hModule), s_3));
            st32(p + sxsihdd_nvl.f4, Libc.dlsym(ld32(p + sxsihdd_nvl.hModule), s_4));
            st32(p + sxsihdd_nvl.f5, Libc.dlsym(ld32(p + sxsihdd_nvl.hModule), s_5));
            st32(p + sxsihdd_nvl.pv, Fn.I_II(ld32(p + sxsihdd_nvl.f1)).call(fname, 0));
            if (ld32(p + sxsihdd_nvl.pv) == 0) {
                break L1;
            }
            return p;
        }
        if (p != 0) {
            nvl_close(p);
        }
        return 0;
    }

    public static int hdd_reopen(int sxsi) {
        int p = 0;
        p = nvl_open(sxsi + _SXSIDEV.fname);
        if (p == 0) {
            return Common_h.FAILURE;
        }
        st32(sxsi + _SXSIDEV.hdl, p);
        return Common_h.SUCCESS;
    }

    public static int hdd_read(int sxsi, long pos, int buf, int size) {
        int p = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        p = ld32(sxsi + _SXSIDEV.hdl);
        if (p == 0) {
            return 0x60;
        }
        p = ld32(sxsi + _SXSIDEV.hdl);
        pos = pos * (long) ldu16(sxsi + _SXSIDEV.size);
        while (size != 0) {
            int rsize = 0;
            rsize = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - rsize);
            if (Fn.I_IJII(ld32(p + sxsihdd_nvl.f4)).call(ld32(p + sxsihdd_nvl.pv), pos, rsize, buf) == 0) {
                return 0xd0;
            }
            buf += rsize;
            size -= rsize;
            pos += rsize & 0xffffffffL;
        }
        return 0x00;
    }

    public static int hdd_write(int sxsi, long pos, int buf, int size) {
        int p = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            return 0x40;
        }
        p = ld32(sxsi + _SXSIDEV.hdl);
        if (p == 0) {
            return 0x60;
        }
        pos = pos * (long) ldu16(sxsi + _SXSIDEV.size);
        while (size != 0) {
            int wsize = 0;
            wsize = Integer.compareUnsigned(size, ldu16(sxsi + _SXSIDEV.size)) < 0 ? size : ldu16(sxsi + _SXSIDEV.size);
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - wsize);
            if (Fn.I_IJII(ld32(p + sxsihdd_nvl.f5)).call(ld32(p + sxsihdd_nvl.pv), pos, wsize, buf) == 0) {
                return 0x70;
            }
            buf += wsize;
            size -= wsize;
            pos += wsize & 0xffffffffL;
        }
        return 0x00;
    }

    public static int hdd_format(int sxsi, long pos) {
        final int fp = enter(256);
        int p = 0;
        int i = 0;
        final int work = fp + 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            leave(fp + 256);
            return 0x60;
        }
        if (pos < 0L || pos >= ld64(sxsi + _SXSIDEV.totals)) {
            leave(fp + 256);
            return 0x40;
        }
        p = ld32(sxsi + _SXSIDEV.hdl);
        if (p == 0) {
            leave(fp + 256);
            return 0x60;
        }
        p = ld32(sxsi + _SXSIDEV.hdl);
        pos = pos * (long) ldu16(sxsi + _SXSIDEV.size);
        Libc.memset(work, 0xe5, 256);
        for (i = 0; i < ldu8(sxsi + _SXSIDEV.sectors); i = i + 1 & 0xffff) {
            int size = 0;
            size = ldu16(sxsi + _SXSIDEV.size);
            while (size != 0) {
                int wsize = 0;
                wsize = Integer.compareUnsigned(size, 256) < 0 ? size : 256;
                size -= wsize;
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - wsize);
                if (Fn.I_IJII(ld32(p + sxsihdd_nvl.f5)).call(ld32(p + sxsihdd_nvl.pv), pos, wsize, work) == 0) {
                    leave(fp + 256);
                    return 0x70;
                }
                pos += wsize & 0xffffffffL;
            }
        }
        leave(fp + 256);
        return 0x00;
    }

    /**
     * __declspec(noinline)
     */
    public static void hdd_close(int sxsi) {
        int p = ld32(sxsi + _SXSIDEV.hdl);
        nvl_close(p);
    }

    public static int gethddtype(int sxsi) {
        int sasi = 0;
        int i = 0;
        if (ldu16(sxsi + _SXSIDEV.size) == 256) {
            sasi = Sxsihdd.sasihdd;
            for (i = 0; Integer.compareUnsigned(i, 7 * SASIHDD.SIZEOF / SASIHDD.SIZEOF) < 0; i++, sasi += SASIHDD.SIZEOF) {
                if (ldu8(sxsi + _SXSIDEV.sectors) == ldu8(sasi + SASIHDD.sectors) && ldu8(sxsi + _SXSIDEV.surfaces) == ldu8(sasi + SASIHDD.surfaces) && ldu16(sxsi + _SXSIDEV.cylinders) == ldu16(sasi + SASIHDD.cylinders)) {
                    return i & 0xff;
                }
            }
        }
        return Sxsihdd_h.SXSIMEDIA_INVSASI + 7;
    }

    public static int hdd_state_save(int sxsi, int sfname) {
        int r = 0;
        int hModule = 0;
        int f7 = 0;
        L1: {
            hModule = 0;
            hModule = Libc.dlopen(s_0, 1);
            if (hModule == 0) {
                r = Common_h.FAILURE;
                break L1;
            }
            f7 = Libc.dlsym(hModule, s_6);
            if (Dosio.file_rename(sxsi + _SXSIDEV.fname, sfname) != 0) {
                r = Common_h.FAILURE;
                break L1;
            }
            if (Fn.I_II(f7).call(sfname, sxsi + _SXSIDEV.fname) == 0) {
                r = Common_h.FAILURE;
                break L1;
            }
            r = Common_h.SUCCESS;
        }
        if (hModule != 0) {
            Libc.dlclose(hModule);
        }
        return r;
    }

    public static int hdd_state_load(int sxsi, int sfname) {
        int r = 0;
        int hModule = 0;
        int f7 = 0;
        L1: {
            hModule = 0;
            hModule = Libc.dlopen(s_0, 1);
            if (hModule == 0) {
                r = Common_h.FAILURE;
                break L1;
            }
            f7 = Libc.dlsym(hModule, s_6);
            if (Dosio.file_delete(sxsi + _SXSIDEV.fname) != 0) {
                r = Common_h.FAILURE;
                break L1;
            }
            if (Fn.I_II(f7).call(sfname, sxsi + _SXSIDEV.fname) == 0) {
                r = Common_h.FAILURE;
                break L1;
            }
            r = Common_h.SUCCESS;
        }
        if (hModule != 0) {
            Libc.dlclose(hModule);
        }
        return r;
    }

    /**
     * __declspec(noinline)
     */
    public static int sxsihdd_nvl_open(int sxsi, int fname) {
        final int fp = enter(16);
        int p = 0;
        final int a = fp + 0;
        L1: {
            p = 0;
            p = nvl_open(fname);
            if (p == 0) {
                break L1;
            }
            Fn.V_II(ld32(p + sxsihdd_nvl.f3)).call(ld32(p + sxsihdd_nvl.pv), a);
            st32(sxsi + _SXSIDEV.reopen, fp_hdd_reopen);
            st32(sxsi + _SXSIDEV.read, fp_hdd_read);
            st32(sxsi + _SXSIDEV.write, fp_hdd_write);
            st32(sxsi + _SXSIDEV.format, fp_hdd_format);
            st32(sxsi + _SXSIDEV.close, fp_hdd_close);
            st32(sxsi + _SXSIDEV.state_save, fp_hdd_state_save);
            st32(sxsi + _SXSIDEV.state_load, fp_hdd_state_load);
            st32(sxsi + _SXSIDEV.hdl, p);
            st64(sxsi + _SXSIDEV.totals, ld32(a) & 0xffffffffL);
            st16(sxsi + _SXSIDEV.cylinders, Integer.divideUnsigned(ld32(a), ld32(a + 8) * ld32(a + 4)) & 0xffff);
            st16(sxsi + _SXSIDEV.size, ld32(a + 12) & 0xffff);
            st8(sxsi + _SXSIDEV.sectors, ld32(a + 8) & 0xff);
            st8(sxsi + _SXSIDEV.surfaces, ld32(a + 4) & 0xff);
            st32(sxsi + _SXSIDEV.headersize, 0);
            st8(sxsi + _SXSIDEV.mediatype, gethddtype(sxsi));
            leave(fp + 16);
            return Common_h.SUCCESS;
        }
        if (p != 0) {
            nvl_close(p);
        }
        leave(fp + 16);
        return Common_h.FAILURE;
    }
}
