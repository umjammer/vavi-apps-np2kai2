// ported from np2kai: io/iocore.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.cbus.Cs4231io;
import vavi.apps.np2kai2.cbus.Ideio;
import vavi.apps.np2kai2.cbus.Smpu98;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.generic.Hostdrv9x;
import vavi.apps.np2kai2.generic.Hostdrvnt;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.network.Lgy98;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GA1280A;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LGY98CFG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.TERMTBL;
import vavi.apps.np2kai2.struct._ARTIC;
import vavi.apps.np2kai2.struct._ATTINP;
import vavi.apps.np2kai2.struct._ATTOUT;
import vavi.apps.np2kai2.struct._CGROM;
import vavi.apps.np2kai2.struct._CGWINDOW;
import vavi.apps.np2kai2.struct._CRTC;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._EGC;
import vavi.apps.np2kai2.struct._EMSIO;
import vavi.apps.np2kai2.struct._EPSONIO;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._IOCORE;
import vavi.apps.np2kai2.struct._IOFUNC;
import vavi.apps.np2kai2.struct._KEYBRD;
import vavi.apps.np2kai2.struct._MOUSEIF;
import vavi.apps.np2kai2.struct._NECIO;
import vavi.apps.np2kai2.struct._NMIIO;
import vavi.apps.np2kai2.struct._NP2SYSP;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._PEGC;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._RS232C;
import vavi.apps.np2kai2.struct._RS232CFIFO;
import vavi.apps.np2kai2.struct._SMPU98;
import vavi.apps.np2kai2.struct._SYSPORT;
import vavi.apps.np2kai2.struct._UPD4990;
import vavi.apps.np2kai2.struct._UPD4990HRT;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Ga1280a;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * iocore.c
 */
@SuppressWarnings("unused")
public final class Iocore {

    private Iocore() {}

    public static final int IOFUNC_SYS = 1;
    public static final int IOFUNC_SND = 2;
    public static final int IOFUNC_EXT = 4;

    public static final int artic = alloc(_ARTIC.SIZEOF, 4);
    public static final int cgrom = alloc(_CGROM.SIZEOF, 4);
    public static final int cgwindow = alloc(_CGWINDOW.SIZEOF, 4);
    public static final int crtc = alloc(_CRTC.SIZEOF, 4);
    public static final int dmac = alloc(_DMAC.SIZEOF, 4);
    public static final int egc = alloc(_EGC.SIZEOF, 8);
    public static final int epsonio = alloc(_EPSONIO.SIZEOF, 4);
    public static final int emsio = alloc(_EMSIO.SIZEOF, 4);
    public static final int fdc = alloc(_FDC.SIZEOF, 4);
    public static final int gdc = alloc(_GDC.SIZEOF, 4);
    public static final int gdcs = alloc(_GDCS.SIZEOF, 4);
    public static final int grcg = alloc(_GRCG.SIZEOF, 4);
    public static final int keybrd = alloc(_KEYBRD.SIZEOF, 4);
    public static final int mouseif = alloc(_MOUSEIF.SIZEOF, 4);
    public static final int necio = alloc(_NECIO.SIZEOF, 4);
    public static final int nmiio = alloc(_NMIIO.SIZEOF, 4);
    public static final int np2sysp = alloc(_NP2SYSP.SIZEOF, 4);
    public static final int pic = alloc(_PIC.SIZEOF, 4);
    public static final int pit = alloc(_PIT.SIZEOF, 4);
    public static final int rs232c = alloc(_RS232C.SIZEOF, 4);
    public static final int rs232cfifo = alloc(_RS232CFIFO.SIZEOF, 4);
    public static final int sysport = alloc(_SYSPORT.SIZEOF, 4);
    public static final int uPD4990 = alloc(_UPD4990.SIZEOF, 4);
    public static final int uPD4990HRT = alloc(_UPD4990HRT.SIZEOF, 4);
    public static final int pcidev = alloc(_PCIDEV.SIZEOF, 4);
    public static final int pegc = alloc(_PEGC.SIZEOF, 4);
    public static final int iocore = alloc(_IOCORE.SIZEOF, 4);
    public static final int ioterminate = alloc(256, 4);
    public static final int resetfn = alloc(92, 4);
    public static final int bindfn = alloc(104, 4);

    public static final int fp_attachcmninp = fn((Fn.I_II) Iocore::attachcmninp);
    public static final int fp_attachcmnout = fn((Fn.I_II) Iocore::attachcmnout);
    public static final int fp_attachsysinp = fn((Fn.I_II) Iocore::attachsysinp);
    public static final int fp_attachsysout = fn((Fn.I_II) Iocore::attachsysout);
    public static final int fp_definp8 = fn((Fn.I_I) Iocore::definp8);
    public static final int fp_defout8 = fn((Fn.V_II) Iocore::defout8);

    /** initial values of the static data */
    public static void init_() {
        init32(resetfn,
                Cgrom.fp_cgrom_reset, Crtc.fp_crtc_reset, Dmac.fp_dmac_reset, Gdc.fp_gdc_reset, Fdc.fp_fdc_reset, Serial.fp_keyboard_reset, Nmiio.fp_nmiio_reset, Pic.fp_pic_reset, Printif.fp_printif_reset, Serial.fp_rs232c_reset, Sysport.fp_systemport_reset, Upd4990.fp_uPD4990_reset, Fdd320.fp_fdd320_reset, Pit.fp_itimer_reset, Mouseif.fp_mouseif_reset, Artic.fp_artic_reset,
                Egc.fp_egc_reset, Np2sysp.fp_np2sysp_reset, Necio.fp_necio_reset, Epsonio.fp_epsonio_reset, Emsio.fp_emsio_reset, Pcidev.fp_pcidev_reset, Ga1280a.fp_ga1280a_reset);
        init32(bindfn,
                Cgrom.fp_cgrom_bind, Cpuio.fp_cpuio_bind, Crtc.fp_crtc_bind, Dmac.fp_dmac_bind, Gdc.fp_gdc_bind, Fdc.fp_fdc_bind, Serial.fp_keyboard_bind, Nmiio.fp_nmiio_bind, Pic.fp_pic_bind, Printif.fp_printif_bind, Serial.fp_rs232c_bind, Sysport.fp_systemport_bind, Upd4990.fp_uPD4990_bind, Fdd320.fp_fdd320_bind, Pit.fp_itimer_bind, Mouseif.fp_mouseif_bind,
                Artic.fp_artic_bind, Egc.fp_egc_bind, Np2sysp.fp_np2sysp_bind, Necio.fp_necio_bind, Epsonio.fp_epsonio_bind, Emsio.fp_emsio_bind, Pcidev.fp_pcidev_bind, Hostdrvnt.fp_hostdrvNT_bind, Hostdrv9x.fp_hostdrv9x_bind, Ga1280a.fp_ga1280a_bind);
    }

    /**
     * extern UINT lgy98_baseaddr;
     * extern UINT ne2000_baseaddr;
     */
    public static void defout8(int port, int dat) {
        if (ldu8(Fmboard.cs4231 + _CS4231.enable) != 0) {
            int tmp = 0;
            tmp = port - ldu16(Fmboard.cs4231 + _CS4231.port);
            if (Integer.compareUnsigned(tmp, 8) < 0) {
                Cs4231io.cs4231io0_w8(port, dat);
                return;
            }
            tmp = port - ldu16(Fmboard.cs4231 + _CS4231.port + 10);
            if (Integer.compareUnsigned(tmp, 2) < 0) {
                Cs4231io.cs4231io5_w8(port, dat);
                return;
            }
        }
        if ((port & 0xf0ff) == 0x801e) {
            Dipsw.dipsw_w8(port, dat);
            return;
        }
    }

    public static int definp8(int port) {
        if (ldu8(Fmboard.cs4231 + _CS4231.enable) != 0) {
            int tmp = 0;
            tmp = port - ldu16(Fmboard.cs4231 + _CS4231.port);
            if (Integer.compareUnsigned(tmp, 8) < 0) {
                return Cs4231io.cs4231io0_r8(port);
            }
            tmp = port - ldu16(Fmboard.cs4231 + _CS4231.port + 10);
            if (Integer.compareUnsigned(tmp, 2) < 0) {
                return Cs4231io.cs4231io5_r8(port);
            }
        }
        if ((port & 0xf0ff) == 0x801e) {
            return Dipsw.dipsw_r8(port);
        }
        // TRACEOUT(("definp8 - %x %.4x %.4x", port, CPU_CS, CPU_IP));
        return 0xff;
    }

    public static void attachout(int iof, int port, int func) {
        if (func != 0) {
            st32(iof + _IOFUNC.ioout + port * 4, func);
        }
    }

    public static void detachout(int iof, int port) {
        st32(iof + _IOFUNC.ioout + port * 4, fp_defout8);
    }

    public static void attachinp(int iof, int port, int func) {
        if (func != 0) {
            st32(iof + _IOFUNC.ioinp + port * 4, func);
        }
    }

    public static void detachinp(int iof, int port) {
        st32(iof + _IOFUNC.ioinp + port * 4, fp_definp8);
    }

    public static void attachoutex(int iof, int attout) {
        int port = 0;
        int mask = 0;
        int num = 0;
        int i = 0;
        port = ld32(attout + _ATTOUT.port) & 0xff;
        mask = ld32(attout + _ATTOUT.mask) & 0xff;
        num = 0;
        for (i = 0; Integer.compareUnsigned(i, 0x100) < 0; i++) {
            if ((i & mask) == port) {
                attachout(iof, i, ld32(ld32(attout + _ATTOUT.func) + num * 4));
                num = num + 1 & ld32(attout + _ATTOUT.funcs) - 1;
            }
        }
    }

    public static int attachcmnout(int iotbl, int attout) {
        attachoutex(iotbl, attout);
        return 1 == 0 ? 1 : 0;
    }

    public static void iocore_attachcmnoutex(int port, int mask, int func, int funcs) {
        final int fp = enter(16);
        final int ao = fp + 0;
        st32(ao + _ATTOUT.port, port);
        st32(ao + _ATTOUT.mask, mask);
        st32(ao + _ATTOUT.func, func);
        st32(ao + _ATTOUT.funcs, funcs);
        Lstarray.listarray_enum(ld32(iocore + _IOCORE.iotbl), fp_attachcmnout, ao);
        leave(fp + 16);
    }

    public static int attachsysout(int iotbl, int attout) {
        if ((ld32(iotbl + _IOFUNC.type) & IOFUNC_SYS) != 0) {
            attachoutex(iotbl, attout);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void iocore_attachsysoutex(int port, int mask, int func, int funcs) {
        final int fp = enter(16);
        final int ao = fp + 0;
        st32(ao + _ATTOUT.port, port);
        st32(ao + _ATTOUT.mask, mask);
        st32(ao + _ATTOUT.func, func);
        st32(ao + _ATTOUT.funcs, funcs);
        Lstarray.listarray_enum(ld32(iocore + _IOCORE.iotbl), fp_attachsysout, ao);
        leave(fp + 16);
    }

    public static void attachinpex(int iof, int attinp) {
        int port = 0;
        int mask = 0;
        int num = 0;
        int i = 0;
        port = ld32(attinp + _ATTINP.port) & 0xff;
        mask = ld32(attinp + _ATTINP.mask) & 0xff;
        num = 0;
        for (i = 0; Integer.compareUnsigned(i, 0x100) < 0; i++) {
            if ((i & mask) == port) {
                attachinp(iof, i, ld32(ld32(attinp + _ATTINP.func) + num * 4));
                num = num + 1 & ld32(attinp + _ATTINP.funcs) - 1;
            }
        }
    }

    public static int attachcmninp(int iotbl, int attinp) {
        attachinpex(iotbl, attinp);
        return 1 == 0 ? 1 : 0;
    }

    public static void iocore_attachcmninpex(int port, int mask, int func, int funcs) {
        final int fp = enter(16);
        final int ai = fp + 0;
        st32(ai + _ATTINP.port, port);
        st32(ai + _ATTINP.mask, mask);
        st32(ai + _ATTINP.func, func);
        st32(ai + _ATTINP.funcs, funcs);
        Lstarray.listarray_enum(ld32(iocore + _IOCORE.iotbl), fp_attachcmninp, ai);
        leave(fp + 16);
    }

    public static int attachsysinp(int iotbl, int attinp) {
        if ((ld32(iotbl + _IOFUNC.type) & IOFUNC_SYS) != 0) {
            attachinpex(iotbl, attinp);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void iocore_attachsysinpex(int port, int mask, int func, int funcs) {
        final int fp = enter(16);
        final int ai = fp + 0;
        st32(ai + _ATTINP.port, port);
        st32(ai + _ATTINP.mask, mask);
        st32(ai + _ATTINP.func, func);
        st32(ai + _ATTINP.funcs, funcs);
        Lstarray.listarray_enum(ld32(iocore + _IOCORE.iotbl), fp_attachsysinp, ai);
        leave(fp + 16);
    }

    public static int makesndiofunc(int port) {
        final int fp = enter(16);
        final int tbl = fp + 0;
        int num = 0;
        int iof = 0;
        int type = 0;
        int set = 0;
        Libc.memset(tbl, 0, 8);
        num = port >>> 8 & 15;
        do {
            iof = ld32(iocore + _IOCORE.base + num * 4);
            type = ld32(iof + _IOFUNC.type);
            if ((type & (IOFUNC_SND | IOFUNC_EXT)) == 0) {
                set = ld32(tbl + (type & IOFUNC_SYS) * 4);
                if (set == 0) {
                    set = Lstarray.listarray_append(ld32(iocore + _IOCORE.iotbl), iof);
                    if (set == 0) {
                        leave(fp + 16);
                        return Common_h.FAILURE;
                    }
                    st32(set + _IOFUNC.type, ld32(set + _IOFUNC.type) | IOFUNC_SND);
                    st32(set + _IOFUNC.port, port & 0x0f00);
                }
                st32(iocore + _IOCORE.base + num * 4, set);
            }
            num += 0x10;
        } while (Integer.compareUnsigned(num, 0x100) < 0);
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int iocore_attachsndout(int port, int func) {
        int r = 0;
        int num = 0;
        r = makesndiofunc(port);
        if (r == Common_h.SUCCESS) {
            num = port >>> 8 & 15;
            do {
                attachout(ld32(iocore + _IOCORE.base + num * 4), port & 0xff, func);
                num += 0x10;
            } while (Integer.compareUnsigned(num, 0x100) < 0);
        }
        return r;
    }

    public static int iocore_detachsndout(int port) {
        int r = 0;
        int num = 0;
        r = makesndiofunc(port);
        if (r == Common_h.SUCCESS) {
            num = port >>> 8 & 15;
            do {
                detachout(ld32(iocore + _IOCORE.base + num * 4), port & 0xff);
                num += 0x10;
            } while (Integer.compareUnsigned(num, 0x100) < 0);
        }
        return r;
    }

    public static int iocore_attachsndinp(int port, int func) {
        int r = 0;
        int num = 0;
        r = makesndiofunc(port);
        if (r == Common_h.SUCCESS) {
            num = port >>> 8 & 15;
            do {
                attachinp(ld32(iocore + _IOCORE.base + num * 4), port & 0xff, func);
                num += 0x10;
            } while (Integer.compareUnsigned(num, 0x100) < 0);
        }
        return r;
    }

    public static int iocore_detachsndinp(int port) {
        int r = 0;
        int num = 0;
        r = makesndiofunc(port);
        if (r == Common_h.SUCCESS) {
            num = port >>> 8 & 15;
            do {
                detachinp(ld32(iocore + _IOCORE.base + num * 4), port & 0xff);
                num += 0x10;
            } while (Integer.compareUnsigned(num, 0x100) < 0);
        }
        return r;
    }

    public static int getextiofunc(int port) {
        int iof = 0;
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        if ((ld32(iof + _IOFUNC.type) & IOFUNC_EXT) == 0) {
            iof = Lstarray.listarray_append(ld32(iocore + _IOCORE.iotbl), iof);
            if (iof != 0) {
                st32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4, iof);
                st32(iof + _IOFUNC.type, ld32(iof + _IOFUNC.type) | IOFUNC_EXT);
                st32(iof + _IOFUNC.port, port & 0xff00);
            }
        }
        return iof;
    }

    public static int iocore_attachout(int port, int func) {
        int iof = 0;
        iof = getextiofunc(port);
        if (iof != 0) {
            attachout(iof, port & 0xff, func);
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static int iocore_detachout(int port) {
        int iof = 0;
        iof = getextiofunc(port);
        if (iof != 0) {
            detachout(iof, port & 0xff);
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static int iocore_attachinp(int port, int func) {
        int iof = 0;
        iof = getextiofunc(port);
        if (iof != 0) {
            attachinp(iof, port & 0xff, func);
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static int iocore_detachinp(int port) {
        int iof = 0;
        iof = getextiofunc(port);
        if (iof != 0) {
            detachinp(iof, port & 0xff);
            return Common_h.SUCCESS;
        } else {
            return Common_h.FAILURE;
        }
    }

    public static void iocore_create() {
        int i = 0;
        int p = 0;
        int r = 0;
        Libc.memset(iocore, 0, _IOCORE.SIZEOF);
        Libc.memset(ioterminate, 0, 256);
        for (i = 0; Integer.compareUnsigned(i, 5 * TERMTBL.SIZEOF / TERMTBL.SIZEOF) < 0; i++) {
            p = ld32(Iocore16_tbl.termtbl + i * TERMTBL.SIZEOF + TERMTBL.item);
            r = ld32(Iocore16_tbl.termtbl + i * TERMTBL.SIZEOF + TERMTBL.items);
            do {
                st8(ioterminate + ldu8(p++), i + 1 & 0xff);
            } while (--r != 0);
        }
    }

    public static void iocore_destroy() {
        int ioc = 0;
        ioc = iocore;
        Lstarray.listarray_destroy(ld32(ioc + _IOCORE.iotbl));
        st32(ioc + _IOCORE.iotbl, 0);
    }

    public static int iocore_build() {
        int ioc = 0;
        int cmn = 0;
        int sys = 0;
        int i = 0;
        int iotbl = 0;
        L1: {
            ioc = iocore;
            Lstarray.listarray_destroy(ld32(ioc + _IOCORE.iotbl));
            iotbl = Lstarray.listarray_new(_IOFUNC.SIZEOF, 32);
            st32(ioc + _IOCORE.iotbl, iotbl);
            if (iotbl == 0) {
                break L1;
            }
            cmn = Lstarray.listarray_append(iotbl, 0);
            if (cmn == 0) {
                break L1;
            }
            for (i = 0; i < 256; i++) {
                st32(cmn + _IOFUNC.ioout + i * 4, fp_defout8);
                st32(cmn + _IOFUNC.ioinp + i * 4, fp_definp8);
            }
            sys = Lstarray.listarray_append(iotbl, cmn);
            if (sys == 0) {
                break L1;
            }
            st32(sys + _IOFUNC.type, IOFUNC_SYS);
            for (i = 0; i < 256; i++) {
                if ((i & (0x0c | ldu16(Pccore.np2cfg + NP2CFG.sysiomsk) >> 8)) == 0) {
                    // PC-9821用 追加マスク(0x0c -> 0xff) np21w ver0.86 rev37
                    st32(ioc + _IOCORE.base + i * 4, sys);
                } else {
                    st32(ioc + _IOCORE.base + i * 4, cmn);
                }
            }
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void iocore_cbreset(int pfn, int uCount, int pConfig) {
        while (uCount-- != 0) {
            Fn.V_I(ld32(pfn)).call(pConfig);
            pfn += 4;
        }
    }

    public static void iocore_cbbind(int pfn, int uCount) {
        while (uCount-- != 0) {
            Fn.V_(ld32(pfn)).call();
            pfn += 4;
        }
    }

    public static void iocore_reset(int pConfig) {
        iocore_cbreset(resetfn, 92 / 4, pConfig);
    }

    public static void iocore_bind() {
        st32(iocore + _IOCORE.busclock, ld32(Pccore.pccore + PCCORE.multiple));
        iocore_cbbind(bindfn, 104 / 4);
    }

    public static void iocore_out8(int port, int dat) {
        int iof = 0;
        // TRACEOUT(("iocore_out8(%.2x, %.2x)", port, dat));
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(iocore + _IOCORE.busclock));
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        Fn.V_II(ld32(iof + _IOFUNC.ioout + (port & 0xff) * 4)).call(port, dat);
    }

    public static int iocore_inp8(int port) {
        int iof = 0;
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(iocore + _IOCORE.busclock));
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        ret = Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) & 0xff;
        // TRACEOUT(("iocore_inp8(%.2x) -> %.2x", port, ret));
        return ret;
    }

    public static void iocore_out16(int port, int dat) {
        int iof = 0;
        // TRACEOUT(("iocore_out16(%.4x, %.4x)", port, dat));
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(iocore + _IOCORE.busclock));
        if (Integer.compareUnsigned(0x0cfc, port) <= 0 && Integer.compareUnsigned(port, 0x0cff) <= 0) {
            Pcidev.pcidev_w16_0xcfc(port, dat);
            return;
        }
        if (port == 0x0640) {
            Ideio.ideio_w16(port, dat);
            return;
        }
        if (ldu8(Lgy98.lgy98cfg + LGY98CFG.enabled) != 0 && port == ld32(Lgy98.lgy98cfg + LGY98CFG.baseaddr) + 0x200) {
            Lgy98.lgy98_ob200_16(port, dat);
            return;
        }
        if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0 && Integer.compareUnsigned(ldu16(Smpu98.smpu98 + _SMPU98.port), port) <= 0 && Integer.compareUnsigned(port, ldu16(Smpu98.smpu98 + _SMPU98.port) + 0xf) <= 0) {
            if (ld32(Smpu98.smpu98_io16outfunc + (port - ldu16(Smpu98.smpu98 + _SMPU98.port)) * 4) != 0) {
                Fn.V_II(ld32(Smpu98.smpu98_io16outfunc + (port - ldu16(Smpu98.smpu98 + _SMPU98.port)) * 4)).call(port, dat);
                return;
            }
        }
        if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0) {
            if ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x100 || (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                if (Cirrus_vga.pc98_cirrus_isWABport(port) != 0) {
                    Cirrus_vga.cirrusvga_ioport_write_wrap16(port, dat);
                    return;
                }
            } else if (Integer.compareUnsigned(ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                if (port == 0xc44) {
                    if (dat == 0xffff) {
                        Cirrus_vga.pc98_cirrus_vga_setVRAMWindowAddr3(0);
                    } else {
                        Cirrus_vga.pc98_cirrus_vga_setVRAMWindowAddr3(dat << 16);
                    }
                    return;
                }
            }
        }
        if (ldu8(Ga1280a.ga1280a + GA1280A.enabled) != 0) {
            if ((port >>> 8 & 0xff) < 0x20 && (port & 0xfc) == 0xd8) {
                Ga1280a.ga1280a_ow(port, dat);
                return;
            }
        }
        if ((port & 0xfff1) == 0x04a0) {
            Egc.egc_w16(port, dat);
            return;
        }
        if ((port & 0x0c00) == 0) {
            switch (ldu8(ioterminate + (port & 0xff))) {
            case Iocore16_tbl.TERM_WORD:
                return;
            case Iocore16_tbl.TERM_ACTIVE:
            case Iocore16_tbl.TERM_PLUS:
            case Iocore16_tbl.TERM_MINUS:
            case Iocore16_tbl.TERM_EXT08:
                iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
                Fn.V_II(ld32(iof + _IOFUNC.ioout + (port & 0xff) * 4)).call(port, dat & 0xff);
                return;
            }
        }
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        Fn.V_II(ld32(iof + _IOFUNC.ioout + (port & 0xff) * 4)).call(port, dat & 0xff);
        port++;
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        Fn.V_II(ld32(iof + _IOFUNC.ioout + (port & 0xff) * 4)).call(port, dat >> 8);
    }

    public static int iocore_inp16(int port) {
        int iof = 0;
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(iocore + _IOCORE.busclock));
        if (Integer.compareUnsigned(0x0cfc, port) <= 0 && Integer.compareUnsigned(port, 0x0cff) <= 0) {
            return Pcidev.pcidev_r16_0xcfc(port);
        }
        if (port == 0x0640) {
            return Ideio.ideio_r16(port);
        }
        if (ldu8(Lgy98.lgy98cfg + LGY98CFG.enabled) != 0 && port == ld32(Lgy98.lgy98cfg + LGY98CFG.baseaddr) + 0x200) {
            return Lgy98.lgy98_ib200_16(port);
        }
        if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0 && Integer.compareUnsigned(ldu16(Smpu98.smpu98 + _SMPU98.port), port) <= 0 && Integer.compareUnsigned(port, ldu16(Smpu98.smpu98 + _SMPU98.port) + 0xf) <= 0) {
            if (ld32(Smpu98.smpu98_io16inpfunc + (port - ldu16(Smpu98.smpu98 + _SMPU98.port)) * 4) != 0) {
                return Fn.I_I(ld32(Smpu98.smpu98_io16inpfunc + (port - ldu16(Smpu98.smpu98 + _SMPU98.port)) * 4)).call(port);
            }
        }
        if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0) {
            if ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x100 || (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                if (Cirrus_vga.pc98_cirrus_isWABport(port) != 0) {
                    return Cirrus_vga.cirrusvga_ioport_read_wrap16(port) & 0xffff;
                }
            } else if (Integer.compareUnsigned(ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                if (port == 0xc44) {
                    return ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3) >>> 16;
                }
            }
        }
        if (ldu8(Ga1280a.ga1280a + GA1280A.enabled) != 0) {
            if ((port >>> 8 & 0xff) < 0x20 && (port & 0xfc) == 0xd8) {
                return Ga1280a.ga1280a_iw(port);
            }
        }
        if ((port & 0xfffc) == 0x005c) {
            return Artic.artic_r16(port);
        }
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        if ((port & 0x0c00) == 0) {
            switch (ldu8(ioterminate + (port & 0xff))) {
            case Iocore16_tbl.TERM_WORD:
                return 0x2588;
            case Iocore16_tbl.TERM_ACTIVE:
                ret = Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) & 0xff;
                return (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) & 0xff00) + ret;
            case Iocore16_tbl.TERM_PLUS:
                ret = Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) & 0xff;
                return 0xff00 + ret;
            case Iocore16_tbl.TERM_MINUS:
                return Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) & 0xffff;
            case Iocore16_tbl.TERM_EXT08:
                ret = Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) & 0xff;
                return 0x0800 + ret;
            }
        }
        ret = Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) & 0xff;
        port++;
        iof = ld32(iocore + _IOCORE.base + (port >>> 8 & 0xff) * 4);
        return (Fn.I_I(ld32(iof + _IOFUNC.ioinp + (port & 0xff) * 4)).call(port) << 8) + ret & 0xffff;
    }

    public static void iocore_out32(int port, int dat) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(iocore + _IOCORE.busclock));
        if ((port & 0xfffb) == 0x0cf8) {
            Pcidev.pcidev_w32(port, dat);
            return;
        }
        if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0) {
            if ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x100 || (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                if (Cirrus_vga.pc98_cirrus_isWABport(port) != 0) {
                    Cirrus_vga.cirrusvga_ioport_write_wrap32(port, dat);
                    return;
                }
            }
        }
        // #if defined(SUPPORT_IDEIO)
        // if (port == 0x0640) {
        // ideio_w16(port, (UINT16)dat);
        // ideio_w16(port, (UINT16)(dat >> 16));
        // return;
        // }
        // #endif
        iocore_out16(port, dat & 0xffff);
        iocore_out16(port + 2, dat >>> 16);
    }

    public static int iocore_inp32(int port) {
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(iocore + _IOCORE.busclock));
        if ((port & 0xfffb) == 0x0cf8) {
            return Pcidev.pcidev_r32(port);
        }
        if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0) {
            if ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x100 || (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                if (Cirrus_vga.pc98_cirrus_isWABport(port) != 0) {
                    return Cirrus_vga.cirrusvga_ioport_read_wrap32(port);
                }
            }
        }
        // #if defined(SUPPORT_IDEIO)
        // if (port == 0x0640) {
        // ret = ideio_r16(port);
        // ret |= ideio_r16(port) << 16;
        // return ret;
        // }
        // #endif
        ret = iocore_inp16(port);
        return ret + (iocore_inp16(port + 2) << 16);
    }
}
