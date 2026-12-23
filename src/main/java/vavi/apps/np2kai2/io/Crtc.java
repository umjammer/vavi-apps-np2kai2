// ported from np2kai: io/crtc.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.PAIR16;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._CRTC;
import vavi.apps.np2kai2.struct._CRTC_anon;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.vram.Vram_h;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * crtc.c
 */
@SuppressWarnings("unused")
public final class Crtc {

    private Crtc() {}

    /**
     * ---- I/F
     */
    public static final int crtco70 = alloc(32, 4);
    public static final int crtci70 = alloc(32, 4);

    public static final int fp_crtc_bind = fn((Fn.V_) Crtc::crtc_bind);
    public static final int fp_crtc_i7c = fn((Fn.I_I) Crtc::crtc_i7c);
    public static final int fp_crtc_o70 = fn((Fn.V_II) Crtc::crtc_o70);
    public static final int fp_crtc_o7c = fn((Fn.V_II) Crtc::crtc_o7c);
    public static final int fp_crtc_o7e = fn((Fn.V_II) Crtc::crtc_o7e);
    public static final int fp_crtc_reset = fn((Fn.V_I) Crtc::crtc_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(crtco70, fp_crtc_o70, fp_crtc_o70, fp_crtc_o70, fp_crtc_o70, fp_crtc_o70, fp_crtc_o70, fp_crtc_o7c, fp_crtc_o7e);
        init32(crtci70, 0, 0, 0, 0, 0, 0, fp_crtc_i7c);
    }

    /**
     * ---- I/O
     */
    public static void crtc_o70(int port, int dat) {
        port = (port & 0x0e) >> 1;
        dat = dat & 0x1f;
        if (ldu8(Iocore.crtc + _CRTC.b + port) != dat) {
            st8(Iocore.crtc + _CRTC.b + port, dat);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW);
        }
    }

    public static void crtc_o7c(int port, int dat) {
        if (ldu8(Iocore.grcg + _GRCG.chip) != 0) {
            st8(Iocore.grcg + _GRCG.modereg, dat);
            st32(Iocore.grcg + _GRCG.counter, 0);
            st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(3 << Vram_h.VOPBIT_GRCG));
            st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) | (dat & 0xc0) >> 6 - Vram_h.VOPBIT_GRCG);
            if (ldu8(Iocore.grcg + _GRCG.chip) >= 2) {
                st32(Iocore.grcg + _GRCG.gdcwithgrcg, dat >> 4 & 0x0c);
            }
            Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
        }
    }

    public static void crtc_o7e(int port, int dat) {
        int cnt = 0;
        cnt = ld32(Iocore.grcg + _GRCG.counter);
        st8(Iocore.grcg + _GRCG.tile + cnt * PAIR16.SIZEOF + PAIR16.b, dat);
        st8(Iocore.grcg + _GRCG.tile + cnt * PAIR16.SIZEOF + PAIR16.b + 1, dat);
        st32(Iocore.grcg + _GRCG.counter, cnt + 1 & 3);
    }

    public static int crtc_i7c(int port) {
        return ldu8(Iocore.grcg + _GRCG.modereg);
    }

    public static void crtc_biosreset() {
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x01) == 0) {
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.pl, 0);
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.bl, 0x0f);
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.cl, 0x10);
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl, 0);
        } else {
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.pl, 0);
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.bl, 0x07);
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.cl, 0x08);
            st8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl, 0);
        }
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW);
        st8(Iocore.grcg + _GRCG.modereg, 0);
        st32(Iocore.grcg + _GRCG.counter, 0);
        st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(3 << Vram_h.VOPBIT_GRCG));
        st32(Iocore.grcg + _GRCG.gdcwithgrcg, 0);
        Libc.memset(Iocore.grcg + _GRCG.tile, 0, 4 * PAIR16.SIZEOF);
        Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
    }

    public static void crtc_reset(int pConfig) {
        Libc.memset(Iocore.grcg, 0, _GRCG.SIZEOF);
        Libc.memset(Iocore.crtc, 0, _CRTC.SIZEOF);
        st8(Iocore.grcg + _GRCG.chip, 3);
        // PC-9821は EGC必須
        // GRCG動作のコピー
        crtc_biosreset();
    }

    public static void crtc_bind() {
        Iocore.iocore_attachsysoutex(0x0070, 0x0cf1, crtco70, 8);
        Iocore.iocore_attachsysinpex(0x0070, 0x0cf1, crtci70, 8);
    }
}
