// ported from np2kai: io/egc.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.mem.Memegc;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.EGCQUAD;
import vavi.apps.np2kai2.struct.EGCWORD;
import vavi.apps.np2kai2.struct._EGC;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.vram.Vram_h;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * egc.c
 */
@SuppressWarnings("unused")
public final class Egc {

    private Egc() {}

    /**
     * エンディアン修正しる。
     */
    public static final int maskword = alloc(128, 4);

    public static final int fp_egc_bind = fn((Fn.V_) Egc::egc_bind);
    public static final int fp_egc_o4a0 = fn((Fn.V_II) Egc::egc_o4a0);
    public static final int fp_egc_reset = fn((Fn.V_I) Egc::egc_reset);

    /** initial values of the static data */
    public static void init_() {
        init16(maskword, 0x0000, 0x0000, 0x0000, 0x0000);
        init16(maskword + 8, 0xffff, 0x0000, 0x0000, 0x0000);
        init16(maskword + 16, 0x0000, 0xffff, 0x0000, 0x0000);
        init16(maskword + 24, 0xffff, 0xffff, 0x0000, 0x0000);
        init16(maskword + 32, 0x0000, 0x0000, 0xffff, 0x0000);
        init16(maskword + 40, 0xffff, 0x0000, 0xffff, 0x0000);
        init16(maskword + 48, 0x0000, 0xffff, 0xffff, 0x0000);
        init16(maskword + 56, 0xffff, 0xffff, 0xffff, 0x0000);
        init16(maskword + 64, 0x0000, 0x0000, 0x0000, 0xffff);
        init16(maskword + 72, 0xffff, 0x0000, 0x0000, 0xffff);
        init16(maskword + 80, 0x0000, 0xffff, 0x0000, 0xffff);
        init16(maskword + 88, 0xffff, 0xffff, 0x0000, 0xffff);
        init16(maskword + 96, 0x0000, 0x0000, 0xffff, 0xffff);
        init16(maskword + 104, 0xffff, 0x0000, 0xffff, 0xffff);
        init16(maskword + 112, 0x0000, 0xffff, 0xffff, 0xffff);
        init16(maskword + 120, 0xffff, 0xffff, 0xffff, 0xffff);
    }

    public static void egc_o4a0(int port, int value) {
        if ((ld32(Vram.vramop + _VRAMOP.operate) & 1 << Vram_h.VOPBIT_EGC) == 0) {
            return;
        }
        // TRACEOUT(port, value);
        switch (port & 0x000f) {
        case 0x00:
            st16(Iocore.egc + _EGC.access, ldu16(Iocore.egc + _EGC.access) & 0xff00);
            st16(Iocore.egc + _EGC.access, ldu16(Iocore.egc + _EGC.access) | value);
            break;
        case 0x01:
            st16(Iocore.egc + _EGC.access, ldu16(Iocore.egc + _EGC.access) & 0x00ff);
            st16(Iocore.egc + _EGC.access, ldu16(Iocore.egc + _EGC.access) | value << 8);
            break;
        case 0x02:
            st16(Iocore.egc + _EGC.fgbg, ldu16(Iocore.egc + _EGC.fgbg) & 0xff00);
            st16(Iocore.egc + _EGC.fgbg, ldu16(Iocore.egc + _EGC.fgbg) | value);
            break;
        case 0x03:
            st16(Iocore.egc + _EGC.fgbg, ldu16(Iocore.egc + _EGC.fgbg) & 0x00ff);
            st16(Iocore.egc + _EGC.fgbg, ldu16(Iocore.egc + _EGC.fgbg) | value << 8);
            break;
        case 0x04:
            st16(Iocore.egc + _EGC.ope, ldu16(Iocore.egc + _EGC.ope) & 0xff00);
            st16(Iocore.egc + _EGC.ope, ldu16(Iocore.egc + _EGC.ope) | value);
            break;
        case 0x05:
            st16(Iocore.egc + _EGC.ope, ldu16(Iocore.egc + _EGC.ope) & 0x00ff);
            st16(Iocore.egc + _EGC.ope, ldu16(Iocore.egc + _EGC.ope) | value << 8);
            break;
        case 0x06:
            st16(Iocore.egc + _EGC.fg, ldu16(Iocore.egc + _EGC.fg) & 0xff00);
            st16(Iocore.egc + _EGC.fg, ldu16(Iocore.egc + _EGC.fg) | value);
            st32(Iocore.egc + _EGC.fgc + EGCQUAD.d, ld32(maskword + (value & 15) * 8));
            st32(Iocore.egc + _EGC.fgc + EGCQUAD.d + 4, ld32(maskword + (value & 15) * 8 + 4));
            break;
        case 0x07:
            st16(Iocore.egc + _EGC.fg, ldu16(Iocore.egc + _EGC.fg) & 0x00ff);
            st16(Iocore.egc + _EGC.fg, ldu16(Iocore.egc + _EGC.fg) | value << 8);
            break;
        case 0x08:
            if ((ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) == 0) {
                st8(Iocore.egc + _EGC.mask + EGCWORD._b, value);
            }
            break;
        case 0x09:
            if ((ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) == 0) {
                st8(Iocore.egc + _EGC.mask + EGCWORD._b + 1, value);
            }
            break;
        case 0x0a:
            st16(Iocore.egc + _EGC.bg, ldu16(Iocore.egc + _EGC.bg) & 0xff00);
            st16(Iocore.egc + _EGC.bg, ldu16(Iocore.egc + _EGC.bg) | value);
            st32(Iocore.egc + _EGC.bgc + EGCQUAD.d, ld32(maskword + (value & 15) * 8));
            st32(Iocore.egc + _EGC.bgc + EGCQUAD.d + 4, ld32(maskword + (value & 15) * 8 + 4));
            break;
        case 0x0b:
            st16(Iocore.egc + _EGC.bg, ldu16(Iocore.egc + _EGC.bg) & 0x00ff);
            st16(Iocore.egc + _EGC.bg, ldu16(Iocore.egc + _EGC.bg) | value << 8);
            break;
        case 0x0c:
            st16(Iocore.egc + _EGC.sft, ldu16(Iocore.egc + _EGC.sft) & 0xff00);
            st16(Iocore.egc + _EGC.sft, ldu16(Iocore.egc + _EGC.sft) | value);
            Memegc.egcshift();
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
            break;
        case 0x0d:
            st16(Iocore.egc + _EGC.sft, ldu16(Iocore.egc + _EGC.sft) & 0x00ff);
            st16(Iocore.egc + _EGC.sft, ldu16(Iocore.egc + _EGC.sft) | value << 8);
            Memegc.egcshift();
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
            break;
        case 0x0e:
            st16(Iocore.egc + _EGC.leng, ldu16(Iocore.egc + _EGC.leng) & 0xff00);
            st16(Iocore.egc + _EGC.leng, ldu16(Iocore.egc + _EGC.leng) | value);
            Memegc.egcshift();
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
            break;
        case 0x0f:
            st16(Iocore.egc + _EGC.leng, ldu16(Iocore.egc + _EGC.leng) & 0x00ff);
            st16(Iocore.egc + _EGC.leng, ldu16(Iocore.egc + _EGC.leng) | value << 8);
            Memegc.egcshift();
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
            break;
        }
    }

    public static void egc_reset(int pConfig) {
        Libc.memset(Iocore.egc, 0, _EGC.SIZEOF);
        st16(Iocore.egc + _EGC.access, 0xfff0);
        st16(Iocore.egc + _EGC.fgbg, 0x00ff);
        st16(Iocore.egc + _EGC.mask + EGCWORD.w, 0xffff);
        st16(Iocore.egc + _EGC.leng, 0x000f);
        Memegc.egcshift();
        st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
    }

    public static void egc_bind() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++) {
            Iocore.iocore_attachout(0x04a0 + i, fp_egc_o4a0);
        }
    }

    public static void egc_w16(int port, int value) {
        if ((ld32(Vram.vramop + _VRAMOP.operate) & 1 << Vram_h.VOPBIT_EGC) == 0) {
            return;
        }
        // TRACEOUTW(port, value);
        switch (port & 0x000f) {
        case 0x00:
            st16(Iocore.egc + _EGC.access, value);
            break;
        case 0x02:
            st16(Iocore.egc + _EGC.fgbg, value);
            break;
        case 0x04:
            st16(Iocore.egc + _EGC.ope, value);
            break;
        case 0x06:
            st16(Iocore.egc + _EGC.fg, value);
            st32(Iocore.egc + _EGC.fgc + EGCQUAD.d, ld32(maskword + (value & 15) * 8));
            st32(Iocore.egc + _EGC.fgc + EGCQUAD.d + 4, ld32(maskword + (value & 15) * 8 + 4));
            break;
        case 0x08:
            if ((ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) == 0) {
                st16(Iocore.egc + _EGC.mask + EGCWORD.w, value);
            }
            break;
        case 0x0a:
            st16(Iocore.egc + _EGC.bg, value);
            st32(Iocore.egc + _EGC.bgc + EGCQUAD.d, ld32(maskword + (value & 15) * 8));
            st32(Iocore.egc + _EGC.bgc + EGCQUAD.d + 4, ld32(maskword + (value & 15) * 8 + 4));
            break;
        case 0x0c:
            st16(Iocore.egc + _EGC.sft, value);
            Memegc.egcshift();
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
            break;
        case 0x0e:
            st16(Iocore.egc + _EGC.leng, value);
            Memegc.egcshift();
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
            break;
        }
    }
}
