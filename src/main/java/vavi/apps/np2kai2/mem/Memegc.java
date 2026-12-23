// ported from np2kai: mem/memegc.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.EGCQUAD;
import vavi.apps.np2kai2.struct.EGCWORD;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct._EGC;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memegc.c
 */
@SuppressWarnings("unused")
public final class Memegc {

    private Memegc() {}

    public static final int EGCADDR_L = 0;
    public static final int EGCADDR_H = 1;

    public static final int egc_src = alloc(EGCQUAD.SIZEOF, 8);
    public static final int egc_data = alloc(EGCQUAD.SIZEOF, 8);
    public static final int planead = alloc(16, 4);
    public static final int bytemask_u0 = alloc(64, 4);
    public static final int bytemask_u1 = alloc(8, 4);
    public static final int bytemask_d0 = alloc(64, 4);
    public static final int bytemask_d1 = alloc(8, 4);
    public static final int egcsftb = alloc(24, 4);
    public static final int egcsftw = alloc(24, 4);
    public static final int data_00 = alloc(8, 4);
    public static final int data_ff = alloc(8, 4);
    public static final int opefn = alloc(1024, 4);

    public static final int fp_egcsftb_dnl0 = fn((Fn.V_I) Memegc::egcsftb_dnl0);
    public static final int fp_egcsftb_dnn0 = fn((Fn.V_I) Memegc::egcsftb_dnn0);
    public static final int fp_egcsftb_dnr0 = fn((Fn.V_I) Memegc::egcsftb_dnr0);
    public static final int fp_egcsftb_upl0 = fn((Fn.V_I) Memegc::egcsftb_upl0);
    public static final int fp_egcsftb_upn0 = fn((Fn.V_I) Memegc::egcsftb_upn0);
    public static final int fp_egcsftb_upr0 = fn((Fn.V_I) Memegc::egcsftb_upr0);
    public static final int fp_egcsftw_dnl0 = fn((Fn.V_) Memegc::egcsftw_dnl0);
    public static final int fp_egcsftw_dnn0 = fn((Fn.V_) Memegc::egcsftw_dnn0);
    public static final int fp_egcsftw_dnr0 = fn((Fn.V_) Memegc::egcsftw_dnr0);
    public static final int fp_egcsftw_upl0 = fn((Fn.V_) Memegc::egcsftw_upl0);
    public static final int fp_egcsftw_upn0 = fn((Fn.V_) Memegc::egcsftw_upn0);
    public static final int fp_egcsftw_upr0 = fn((Fn.V_) Memegc::egcsftw_upr0);
    public static final int fp_memegc_rd16 = fn((Fn.I_I) Memegc::memegc_rd16);
    public static final int fp_memegc_rd32 = fn((Fn.I_I) Memegc::memegc_rd32);
    public static final int fp_memegc_rd8 = fn((Fn.I_I) Memegc::memegc_rd8);
    public static final int fp_memegc_wr16 = fn((Fn.V_II) Memegc::memegc_wr16);
    public static final int fp_memegc_wr32 = fn((Fn.V_II) Memegc::memegc_wr32);
    public static final int fp_memegc_wr8 = fn((Fn.V_II) Memegc::memegc_wr8);
    public static final int fp_ope_00 = fn((Fn.I_II) Memegc::ope_00);
    public static final int fp_ope_0f = fn((Fn.I_II) Memegc::ope_0f);
    public static final int fp_ope_c0 = fn((Fn.I_II) Memegc::ope_c0);
    public static final int fp_ope_f0 = fn((Fn.I_II) Memegc::ope_f0);
    public static final int fp_ope_fc = fn((Fn.I_II) Memegc::ope_fc);
    public static final int fp_ope_ff = fn((Fn.I_II) Memegc::ope_ff);
    public static final int fp_ope_nd = fn((Fn.I_II) Memegc::ope_nd);
    public static final int fp_ope_np = fn((Fn.I_II) Memegc::ope_np);
    public static final int fp_ope_xx = fn((Fn.I_II) Memegc::ope_xx);

    /** initial values of the static data */
    public static void init_() {
        init32(planead, 0x0a8000, 0x0b0000, 0x0b8000, 0x0e0000);
        init8(bytemask_u0,
                0x80, 0x40, 0x20, 0x10, 0x08, 0x04, 0x02, 0x01, 0xc0, 0x60, 0x30, 0x18, 0x0c, 0x06, 0x03, 0x01,
                0xe0, 0x70, 0x38, 0x1c, 0x0e, 0x07, 0x03, 0x01, 0xf0, 0x78, 0x3c, 0x1e, 0x0f, 0x07, 0x03, 0x01,
                0xf8, 0x7c, 0x3e, 0x1f, 0x0f, 0x07, 0x03, 0x01, 0xfc, 0x7e, 0x3f, 0x1f, 0x0f, 0x07, 0x03, 0x01,
                0xfe, 0x7f, 0x3f, 0x1f, 0x0f, 0x07, 0x03, 0x01, 0xff, 0x7f, 0x3f, 0x1f, 0x0f, 0x07, 0x03, 0x01);
        init8(bytemask_u1, 0x80, 0xc0, 0xe0, 0xf0, 0xf8, 0xfc, 0xfe, 0xff);
        init8(bytemask_d0,
                0x01, 0x02, 0x04, 0x08, 0x10, 0x20, 0x40, 0x80, 0x03, 0x06, 0x0c, 0x18, 0x30, 0x60, 0xc0, 0x80,
                0x07, 0x0e, 0x1c, 0x38, 0x70, 0xe0, 0xc0, 0x80, 0x0f, 0x1e, 0x3c, 0x78, 0xf0, 0xe0, 0xc0, 0x80,
                0x1f, 0x3e, 0x7c, 0xf8, 0xf0, 0xe0, 0xc0, 0x80, 0x3f, 0x7e, 0xfc, 0xf8, 0xf0, 0xe0, 0xc0, 0x80,
                0x7f, 0xfe, 0xfc, 0xf8, 0xf0, 0xe0, 0xc0, 0x80, 0xff, 0xfe, 0xfc, 0xf8, 0xf0, 0xe0, 0xc0, 0x80);
        init8(bytemask_d1, 0x01, 0x03, 0x07, 0x0f, 0x1f, 0x3f, 0x7f, 0xff);
        init32(egcsftb, fp_egcsftb_upn0, fp_egcsftb_dnn0, fp_egcsftb_upr0, fp_egcsftb_dnr0, fp_egcsftb_upl0, fp_egcsftb_dnl0);
        init32(egcsftw, fp_egcsftw_upn0, fp_egcsftw_dnn0, fp_egcsftw_upr0, fp_egcsftw_dnr0, fp_egcsftw_upl0, fp_egcsftw_dnl0);
        init8(data_00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00);
        init8(data_ff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff);
        init32(opefn,
                fp_ope_00, fp_ope_xx, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_xx, fp_ope_0f,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_np, fp_ope_xx, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_xx, fp_ope_np,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_c0, fp_ope_xx, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_xx, fp_ope_np,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx,
                fp_ope_f0, fp_ope_xx, fp_ope_xx, fp_ope_np, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_xx, fp_ope_nd, fp_ope_xx, fp_ope_fc, fp_ope_xx, fp_ope_xx, fp_ope_ff);
    }

    public static void egcshift() {
        int src8 = 0;
        int dst8 = 0;
        st32(Iocore.egc + _EGC.remain, (ldu16(Iocore.egc + _EGC.leng) & 0x0fff) + 1);
        st32(Iocore.egc + _EGC.func, ldu16(Iocore.egc + _EGC.sft) >> 12 & 1);
        if (ld32(Iocore.egc + _EGC.func) == 0) {
            st32(Iocore.egc + _EGC.inptr, Iocore.egc + _EGC.buf);
            st32(Iocore.egc + _EGC.outptr, Iocore.egc + _EGC.buf);
        } else {
            st32(Iocore.egc + _EGC.inptr, Iocore.egc + _EGC.buf + 512 + 3);
            st32(Iocore.egc + _EGC.outptr, Iocore.egc + _EGC.buf + 512 + 3);
        }
        st8(Iocore.egc + _EGC.srcbit, ldu16(Iocore.egc + _EGC.sft) & 0x0f);
        st8(Iocore.egc + _EGC.dstbit, ldu16(Iocore.egc + _EGC.sft) >> 4 & 0x0f);
        src8 = ldu8(Iocore.egc + _EGC.srcbit) & 0x07;
        dst8 = ldu8(Iocore.egc + _EGC.dstbit) & 0x07;
        if (src8 < dst8) {
            // dir:inc
            // ****---4 -------8 --------
            // ******-- -4------ --8----- --
            // 1st -> data[0] >> (dst - src)
            // 2nd -> (data[0] << (8 - (dst - src))) | (data[1] >> (dst - src))
            // dir:dec
            // -------- 8------- 6-----**
            // --- -----8-- -----6-- ---*****
            // 1st -> data[0] << (dst - src)
            // 2nd -> (data[0] >> (8 - (dst - src))) | (data[1] << (dst - src))
            st32(Iocore.egc + _EGC.func, ld32(Iocore.egc + _EGC.func) + 2);
            st8(Iocore.egc + _EGC.sft8bitr, dst8 - src8 & 0xff);
            st8(Iocore.egc + _EGC.sft8bitl, 8 - ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
        } else if (src8 > dst8) {
            // dir:inc
            // ****---4 -------8 --------
            // **---4-- -----8-- ------
            // 1st -> (data[0] << (src - dst)) | (data[1] >> (8 - (src - dst))
            // 2nd -> (data[0] << (src - dst)) | (data[1] >> (8 - (src - dst))
            // dir:dec
            // -------- 8------- 3--*****
            // ----- ---8---- ---3--**
            // 1st -> (data[0] >> (dst - src)) | (data[-1] << (8 - (src - dst))
            // 2nd -> (data[0] >> (dst - src)) | (data[-1] << (8 - (src - dst))
            st32(Iocore.egc + _EGC.func, ld32(Iocore.egc + _EGC.func) + 4);
            st8(Iocore.egc + _EGC.sft8bitl, src8 - dst8 & 0xff);
            st8(Iocore.egc + _EGC.sft8bitr, 8 - ldu8(Iocore.egc + _EGC.sft8bitl) & 0xff);
        }
        st32(Iocore.egc + _EGC.stack, 0);
    }

    public static void egcsftb_upn_sub(int ext) {
        if (ldu8(Iocore.egc + _EGC.dstbit) >= 8) {
            st8(Iocore.egc + _EGC.dstbit, ldu8(Iocore.egc + _EGC.dstbit) - 8 & 0xff);
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        if (ldu8(Iocore.egc + _EGC.dstbit) != 0) {
            if (Integer.compareUnsigned(ldu8(Iocore.egc + _EGC.dstbit) + ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u0 + (ldu8(Iocore.egc + _EGC.dstbit) + 7 * 8)));
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
                st8(Iocore.egc + _EGC.dstbit, 0);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u0 + (ldu8(Iocore.egc + _EGC.dstbit) + (ld32(Iocore.egc + _EGC.remain) - 1) * 8)));
                st32(Iocore.egc + _EGC.remain, 0);
                st8(Iocore.egc + _EGC.dstbit, 0);
            }
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - 8);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u1 + (ld32(Iocore.egc + _EGC.remain) - 1)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
        }
        st8(egc_src + EGCQUAD._b + ext, ldu8(ld32(Iocore.egc + _EGC.outptr)));
        st8(egc_src + EGCQUAD._b + 2 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 4));
        st8(egc_src + EGCQUAD._b + 4 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 8));
        st8(egc_src + EGCQUAD._b + 6 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 12));
        st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) + 1);
    }

    public static void egcsftb_dnn_sub(int ext) {
        if (ldu8(Iocore.egc + _EGC.dstbit) >= 8) {
            st8(Iocore.egc + _EGC.dstbit, ldu8(Iocore.egc + _EGC.dstbit) - 8 & 0xff);
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        if (ldu8(Iocore.egc + _EGC.dstbit) != 0) {
            if (Integer.compareUnsigned(ldu8(Iocore.egc + _EGC.dstbit) + ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d0 + (ldu8(Iocore.egc + _EGC.dstbit) + 7 * 8)));
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
                st8(Iocore.egc + _EGC.dstbit, 0);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d0 + (ldu8(Iocore.egc + _EGC.dstbit) + (ld32(Iocore.egc + _EGC.remain) - 1) * 8)));
                st32(Iocore.egc + _EGC.remain, 0);
                st8(Iocore.egc + _EGC.dstbit, 0);
            }
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - 8);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d1 + (ld32(Iocore.egc + _EGC.remain) - 1)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
        }
        st8(egc_src + EGCQUAD._b + ext, ldu8(ld32(Iocore.egc + _EGC.outptr)));
        st8(egc_src + EGCQUAD._b + 2 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 4));
        st8(egc_src + EGCQUAD._b + 4 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 8));
        st8(egc_src + EGCQUAD._b + 6 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 12));
        st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) - 1);
    }

    /**
     * ****---4 -------8 --------
     * ******-- -4------ --8----- --
     * 1st -> data[0] >> (dst - src)
     * 2nd -> (data[0] << (8 - (dst - src))) | (data[1] >> (dst - src))
     */
    public static void egcsftb_upr_sub(int ext) {
        if (ldu8(Iocore.egc + _EGC.dstbit) >= 8) {
            st8(Iocore.egc + _EGC.dstbit, ldu8(Iocore.egc + _EGC.dstbit) - 8 & 0xff);
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        if (ldu8(Iocore.egc + _EGC.dstbit) != 0) {
            if (Integer.compareUnsigned(ldu8(Iocore.egc + _EGC.dstbit) + ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u0 + (ldu8(Iocore.egc + _EGC.dstbit) + 7 * 8)));
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u0 + (ldu8(Iocore.egc + _EGC.dstbit) + (ld32(Iocore.egc + _EGC.remain) - 1) * 8)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
            st8(Iocore.egc + _EGC.dstbit, 0);
            st8(egc_src + EGCQUAD._b + ext, ldu8(ld32(Iocore.egc + _EGC.outptr)) >> ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
            st8(egc_src + EGCQUAD._b + 2 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 4) >> ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
            st8(egc_src + EGCQUAD._b + 4 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 8) >> ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
            st8(egc_src + EGCQUAD._b + 6 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 12) >> ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - 8);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u1 + (ld32(Iocore.egc + _EGC.remain) - 1)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
            st8(egc_src + EGCQUAD._b + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr)) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 1) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st8(egc_src + EGCQUAD._b + 2 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 4) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 5) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st8(egc_src + EGCQUAD._b + 4 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 8) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 9) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st8(egc_src + EGCQUAD._b + 6 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 12) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 13) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) + 1);
        }
    }

    /**
     * -------- 8------- 6-----**
     * --- -----8-- -----6-- ---*****
     * 1st -> data[0] << (dst - src)
     * 2nd -> (data[0] >> (8 - (dst - src))) | (data[-1] << (dst - src))
     */
    public static void egcsftb_dnr_sub(int ext) {
        if (ldu8(Iocore.egc + _EGC.dstbit) >= 8) {
            st8(Iocore.egc + _EGC.dstbit, ldu8(Iocore.egc + _EGC.dstbit) - 8 & 0xff);
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        if (ldu8(Iocore.egc + _EGC.dstbit) != 0) {
            if (Integer.compareUnsigned(ldu8(Iocore.egc + _EGC.dstbit) + ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d0 + (ldu8(Iocore.egc + _EGC.dstbit) + 7 * 8)));
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d0 + (ldu8(Iocore.egc + _EGC.dstbit) + (ld32(Iocore.egc + _EGC.remain) - 1) * 8)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
            st8(Iocore.egc + _EGC.dstbit, 0);
            st8(egc_src + EGCQUAD._b + ext, ldu8(ld32(Iocore.egc + _EGC.outptr)) << ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
            st8(egc_src + EGCQUAD._b + 2 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 4) << ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
            st8(egc_src + EGCQUAD._b + 4 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 8) << ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
            st8(egc_src + EGCQUAD._b + 6 + ext, ldu8(ld32(Iocore.egc + _EGC.outptr) + 12) << ldu8(Iocore.egc + _EGC.sft8bitr) & 0xff);
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - 8);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d1 + (ld32(Iocore.egc + _EGC.remain) - 1)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
            st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) - 1);
            st8(egc_src + EGCQUAD._b + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 1) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr)) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st8(egc_src + EGCQUAD._b + 2 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 5) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 4) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st8(egc_src + EGCQUAD._b + 4 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 9) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 8) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
            st8(egc_src + EGCQUAD._b + 6 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 13) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 12) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        }
    }

    /**
     * ****---4 -------8 --------
     * **---4-- -----8-- ------
     * 1st -> (data[0] << (src - dst)) | (data[1] >> (8 - (src - dst))
     * 2nd -> (data[0] << (src - dst)) | (data[1] >> (8 - (src - dst))
     */
    public static void egcsftb_upl_sub(int ext) {
        if (ldu8(Iocore.egc + _EGC.dstbit) >= 8) {
            st8(Iocore.egc + _EGC.dstbit, ldu8(Iocore.egc + _EGC.dstbit) - 8 & 0xff);
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        if (ldu8(Iocore.egc + _EGC.dstbit) != 0) {
            if (Integer.compareUnsigned(ldu8(Iocore.egc + _EGC.dstbit) + ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u0 + (ldu8(Iocore.egc + _EGC.dstbit) + 7 * 8)));
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
                st8(Iocore.egc + _EGC.dstbit, 0);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u0 + (ldu8(Iocore.egc + _EGC.dstbit) + (ld32(Iocore.egc + _EGC.remain) - 1) * 8)));
                st32(Iocore.egc + _EGC.remain, 0);
                st8(Iocore.egc + _EGC.dstbit, 0);
            }
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - 8);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_u1 + (ld32(Iocore.egc + _EGC.remain) - 1)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
        }
        st8(egc_src + EGCQUAD._b + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr)) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 1) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st8(egc_src + EGCQUAD._b + 2 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 4) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 5) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st8(egc_src + EGCQUAD._b + 4 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 8) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 9) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st8(egc_src + EGCQUAD._b + 6 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 12) << ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 13) >> ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) + 1);
    }

    /**
     * -------- 8------- 3--*****
     * ----- ---8---- ---3--**
     * 1st -> (data[0] >> (dst - src)) | (data[-1] << (8 - (src - dst))
     * 2nd -> (data[0] >> (dst - src)) | (data[-1] << (8 - (src - dst))
     */
    public static void egcsftb_dnl_sub(int ext) {
        if (ldu8(Iocore.egc + _EGC.dstbit) >= 8) {
            st8(Iocore.egc + _EGC.dstbit, ldu8(Iocore.egc + _EGC.dstbit) - 8 & 0xff);
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        if (ldu8(Iocore.egc + _EGC.dstbit) != 0) {
            if (Integer.compareUnsigned(ldu8(Iocore.egc + _EGC.dstbit) + ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d0 + (ldu8(Iocore.egc + _EGC.dstbit) + 7 * 8)));
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
                st8(Iocore.egc + _EGC.dstbit, 0);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d0 + (ldu8(Iocore.egc + _EGC.dstbit) + (ld32(Iocore.egc + _EGC.remain) - 1) * 8)));
                st32(Iocore.egc + _EGC.remain, 0);
                st8(Iocore.egc + _EGC.dstbit, 0);
            }
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.remain), 8) >= 0) {
                st32(Iocore.egc + _EGC.remain, ld32(Iocore.egc + _EGC.remain) - 8);
            } else {
                st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, ldu8(bytemask_d1 + (ld32(Iocore.egc + _EGC.remain) - 1)));
                st32(Iocore.egc + _EGC.remain, 0);
            }
        }
        st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) - 1);
        st8(egc_src + EGCQUAD._b + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 1) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr)) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st8(egc_src + EGCQUAD._b + 2 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 5) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 4) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st8(egc_src + EGCQUAD._b + 4 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 9) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 8) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
        st8(egc_src + EGCQUAD._b + 6 + ext, (ldu8(ld32(Iocore.egc + _EGC.outptr) + 13) >> ldu8(Iocore.egc + _EGC.sft8bitl) | ldu8(ld32(Iocore.egc + _EGC.outptr) + 12) << ldu8(Iocore.egc + _EGC.sft8bitr)) & 0xff);
    }

    public static void egcsftb_upn0(int ext) {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 8 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_upn_sub(ext);
        if (ld32(Iocore.egc + _EGC.remain) == 0) {
            egcshift();
        }
    }

    public static void egcsftw_upn0() {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (16 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_upn_sub(EGCADDR_L);
        if (ld32(Iocore.egc + _EGC.remain) != 0) {
            egcsftb_upn_sub(EGCADDR_H);
            if (ld32(Iocore.egc + _EGC.remain) != 0) {
                return;
            }
        } else {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + EGCADDR_H, 0);
        }
        egcshift();
    }

    public static void egcsftb_dnn0(int ext) {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 8 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_dnn_sub(ext);
        if (ld32(Iocore.egc + _EGC.remain) == 0) {
            egcshift();
        }
    }

    public static void egcsftw_dnn0() {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (16 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_dnn_sub(EGCADDR_H);
        if (ld32(Iocore.egc + _EGC.remain) != 0) {
            egcsftb_dnn_sub(EGCADDR_L);
            if (ld32(Iocore.egc + _EGC.remain) != 0) {
                return;
            }
        } else {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b, 0);
        }
        egcshift();
    }

    public static void egcsftb_upr0(int ext) {
        // dir:up srcbit < dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 8 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_upr_sub(ext);
        if (ld32(Iocore.egc + _EGC.remain) == 0) {
            egcshift();
        }
    }

    public static void egcsftw_upr0() {
        // dir:up srcbit < dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (16 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_upr_sub(EGCADDR_L);
        if (ld32(Iocore.egc + _EGC.remain) != 0) {
            egcsftb_upr_sub(EGCADDR_H);
            if (ld32(Iocore.egc + _EGC.remain) != 0) {
                return;
            }
        } else {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + EGCADDR_H, 0);
        }
        egcshift();
    }

    public static void egcsftb_dnr0(int ext) {
        // dir:up srcbit < dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 8 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_dnr_sub(ext);
        if (ld32(Iocore.egc + _EGC.remain) == 0) {
            egcshift();
        }
    }

    public static void egcsftw_dnr0() {
        // dir:up srcbit < dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (16 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_dnr_sub(EGCADDR_H);
        if (ld32(Iocore.egc + _EGC.remain) != 0) {
            egcsftb_dnr_sub(EGCADDR_L);
            if (ld32(Iocore.egc + _EGC.remain) != 0) {
                return;
            }
        } else {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b, 0);
        }
        egcshift();
    }

    public static void egcsftb_upl0(int ext) {
        // dir:up srcbit > dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 8 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_upl_sub(ext);
        if (ld32(Iocore.egc + _EGC.remain) == 0) {
            egcshift();
        }
    }

    public static void egcsftw_upl0() {
        // dir:up srcbit > dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (16 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_upl_sub(EGCADDR_L);
        if (ld32(Iocore.egc + _EGC.remain) != 0) {
            egcsftb_upl_sub(EGCADDR_H);
            if (ld32(Iocore.egc + _EGC.remain) != 0) {
                return;
            }
        } else {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + EGCADDR_H, 0);
        }
        egcshift();
    }

    public static void egcsftb_dnl0(int ext) {
        // dir:up srcbit > dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 8 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (8 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_dnl_sub(ext);
        if (ld32(Iocore.egc + _EGC.remain) == 0) {
            egcshift();
        }
    }

    public static void egcsftw_dnl0() {
        // dir:up srcbit > dstbit
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16 - ldu8(Iocore.egc + _EGC.dstbit)) < 0) {
            st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0);
            return;
        }
        st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) - (16 - ldu8(Iocore.egc + _EGC.dstbit)));
        egcsftb_dnl_sub(EGCADDR_H);
        if (ld32(Iocore.egc + _EGC.remain) != 0) {
            egcsftb_dnl_sub(EGCADDR_L);
            if (ld32(Iocore.egc + _EGC.remain) != 0) {
                return;
            }
        } else {
            st8(Iocore.egc + _EGC.srcmask + EGCWORD._b, 0);
        }
        egcshift();
    }

    public static void shiftinput_byte(int ext) {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16) <= 0) {
            if (ldu8(Iocore.egc + _EGC.srcbit) >= 8) {
                st8(Iocore.egc + _EGC.srcbit, ldu8(Iocore.egc + _EGC.srcbit) - 8 & 0xff);
            } else {
                st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) + (8 - ldu8(Iocore.egc + _EGC.srcbit)));
                st8(Iocore.egc + _EGC.srcbit, 0);
            }
            if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
                st32(Iocore.egc + _EGC.inptr, ld32(Iocore.egc + _EGC.inptr) + 1);
            } else {
                st32(Iocore.egc + _EGC.inptr, ld32(Iocore.egc + _EGC.inptr) - 1);
            }
        }
        st8(Iocore.egc + _EGC.srcmask + EGCWORD._b + ext, 0xff);
        Fn.V_I(ld32(egcsftb + ld32(Iocore.egc + _EGC.func) * 4)).call(ext);
    }

    public static void shiftinput_incw() {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16) <= 0) {
            st32(Iocore.egc + _EGC.inptr, ld32(Iocore.egc + _EGC.inptr) + 2);
            if (ldu8(Iocore.egc + _EGC.srcbit) >= 8) {
                st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) + 1);
            }
            st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) + (16 - ldu8(Iocore.egc + _EGC.srcbit)));
            st8(Iocore.egc + _EGC.srcbit, 0);
        }
        st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
        Fn.V_(ld32(egcsftw + ld32(Iocore.egc + _EGC.func) * 4)).call();
    }

    public static void shiftinput_decw() {
        if (Integer.compareUnsigned(ld32(Iocore.egc + _EGC.stack), 16) <= 0) {
            st32(Iocore.egc + _EGC.inptr, ld32(Iocore.egc + _EGC.inptr) - 2);
            if (ldu8(Iocore.egc + _EGC.srcbit) >= 8) {
                st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) - 1);
            }
            st32(Iocore.egc + _EGC.stack, ld32(Iocore.egc + _EGC.stack) + (16 - ldu8(Iocore.egc + _EGC.srcbit)));
            st8(Iocore.egc + _EGC.srcbit, 0);
        }
        st16(Iocore.egc + _EGC.srcmask + EGCWORD.w, 0xffff);
        Fn.V_(ld32(egcsftw + ld32(Iocore.egc + _EGC.func) * 4)).call();
    }

    public static int ope_00(int ope, int ad) {
        return data_00;
    }

    public static int ope_0f(int ope, int ad) {
        st32(egc_data + EGCQUAD.d, ~ld32(egc_src + EGCQUAD.d));
        st32(egc_data + EGCQUAD.d + 4, ~ld32(egc_src + EGCQUAD.d + 4));
        return egc_data;
    }

    public static int ope_c0(int ope, int ad) {
        final int fp = enter(16);
        final int dst = fp + 0;
        st16(dst + EGCQUAD.w, ldu16(Cpumem.mem + (ad + 0x0a8000)));
        st16(dst + EGCQUAD.w + 2, ldu16(Cpumem.mem + (ad + 0x0b0000)));
        st16(dst + EGCQUAD.w + 4, ldu16(Cpumem.mem + (ad + 0x0b8000)));
        st16(dst + EGCQUAD.w + 6, ldu16(Cpumem.mem + (ad + 0x0e0000)));
        st32(egc_data + EGCQUAD.d, ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
        st32(egc_data + EGCQUAD.d + 4, ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        leave(fp + 16);
        return egc_data;
    }

    public static int ope_f0(int ope, int ad) {
        return egc_src;
    }

    public static int ope_fc(int ope, int ad) {
        final int fp = enter(16);
        final int dst = fp + 0;
        st16(dst + EGCQUAD.w, ldu16(Cpumem.mem + (ad + 0x0a8000)));
        st16(dst + EGCQUAD.w + 2, ldu16(Cpumem.mem + (ad + 0x0b0000)));
        st16(dst + EGCQUAD.w + 4, ldu16(Cpumem.mem + (ad + 0x0b8000)));
        st16(dst + EGCQUAD.w + 6, ldu16(Cpumem.mem + (ad + 0x0e0000)));
        st32(egc_data + EGCQUAD.d, ld32(egc_src + EGCQUAD.d));
        st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
        st32(egc_data + EGCQUAD.d + 4, ld32(egc_src + EGCQUAD.d + 4));
        st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        leave(fp + 16);
        return egc_data;
    }

    public static int ope_ff(int ope, int ad) {
        return data_ff;
    }

    public static int ope_nd(int ope, int ad) {
        final int fp = enter(16);
        final int pat = fp + 0;
        switch (ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) {
        case 0x2000:
            st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.bgc + EGCQUAD.d));
            st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.bgc + EGCQUAD.d + 4));
            break;
        case 0x4000:
            st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.fgc + EGCQUAD.d));
            st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.fgc + EGCQUAD.d + 4));
            break;
        case 0x6000:
            st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.fgc + EGCQUAD.d));
            st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.bgc + EGCQUAD.d + 4));
            break;
        default:
            if ((ldu16(Iocore.egc + _EGC.ope) & 0x0300) == 0x0100) {
                st32(pat + EGCQUAD.d, ld32(egc_src + EGCQUAD.d));
                st32(pat + EGCQUAD.d + 4, ld32(egc_src + EGCQUAD.d + 4));
            } else {
                st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.patreg + EGCQUAD.d));
                st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.patreg + EGCQUAD.d + 4));
            }
            break;
        }
        st32(egc_data + EGCQUAD.d, 0);
        st32(egc_data + EGCQUAD.d + 4, 0);
        if ((ope & 0x80) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(pat + EGCQUAD.d) & ld32(egc_src + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(pat + EGCQUAD.d + 4) & ld32(egc_src + EGCQUAD.d + 4));
        }
        if ((ope & 0x40) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(pat + EGCQUAD.d) & ld32(egc_src + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(pat + EGCQUAD.d + 4) & ld32(egc_src + EGCQUAD.d + 4));
        }
        if ((ope & 0x08) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(pat + EGCQUAD.d) & ~ld32(egc_src + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(pat + EGCQUAD.d + 4) & ~ld32(egc_src + EGCQUAD.d + 4));
        }
        if ((ope & 0x04) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(pat + EGCQUAD.d) & ~ld32(egc_src + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(pat + EGCQUAD.d + 4) & ~ld32(egc_src + EGCQUAD.d + 4));
        }
        leave(fp + 16);
        return egc_data;
    }

    public static int ope_np(int ope, int ad) {
        final int fp = enter(16);
        final int dst = fp + 0;
        st16(dst + EGCQUAD.w, ldu16(Cpumem.mem + (ad + 0x0a8000)));
        st16(dst + EGCQUAD.w + 2, ldu16(Cpumem.mem + (ad + 0x0b0000)));
        st16(dst + EGCQUAD.w + 4, ldu16(Cpumem.mem + (ad + 0x0b8000)));
        st16(dst + EGCQUAD.w + 6, ldu16(Cpumem.mem + (ad + 0x0e0000)));
        st32(egc_data + EGCQUAD.d, 0);
        st32(egc_data + EGCQUAD.d + 4, 0);
        if ((ope & 0x80) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x20) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(egc_src + EGCQUAD.d) & ~ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(egc_src + EGCQUAD.d + 4) & ~ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x08) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x02) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(egc_src + EGCQUAD.d) & ~ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(egc_src + EGCQUAD.d + 4) & ~ld32(dst + EGCQUAD.d + 4));
        }
        leave(fp + 16);
        return egc_data;
    }

    public static int ope_xx(int ope, int ad) {
        final int fp = enter(16);
        final int pat = fp + 0;
        final int dst = fp + 8;
        switch (ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) {
        case 0x2000:
            st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.bgc + EGCQUAD.d));
            st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.bgc + EGCQUAD.d + 4));
            break;
        case 0x4000:
            st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.fgc + EGCQUAD.d));
            st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.fgc + EGCQUAD.d + 4));
            break;
        case 0x6000:
            st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.fgc + EGCQUAD.d));
            st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.bgc + EGCQUAD.d + 4));
            break;
        default:
            if ((ldu16(Iocore.egc + _EGC.ope) & 0x0300) == 0x0100) {
                st32(pat + EGCQUAD.d, ld32(egc_src + EGCQUAD.d));
                st32(pat + EGCQUAD.d + 4, ld32(egc_src + EGCQUAD.d + 4));
            } else {
                st32(pat + EGCQUAD.d, ld32(Iocore.egc + _EGC.patreg + EGCQUAD.d));
                st32(pat + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.patreg + EGCQUAD.d + 4));
            }
            break;
        }
        st16(dst + EGCQUAD.w, ldu16(Cpumem.mem + (ad + 0x0a8000)));
        st16(dst + EGCQUAD.w + 2, ldu16(Cpumem.mem + (ad + 0x0b0000)));
        st16(dst + EGCQUAD.w + 4, ldu16(Cpumem.mem + (ad + 0x0b8000)));
        st16(dst + EGCQUAD.w + 6, ldu16(Cpumem.mem + (ad + 0x0e0000)));
        st32(egc_data + EGCQUAD.d, 0);
        st32(egc_data + EGCQUAD.d + 4, 0);
        if ((ope & 0x80) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(pat + EGCQUAD.d) & ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(pat + EGCQUAD.d + 4) & ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x40) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(pat + EGCQUAD.d) & ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(pat + EGCQUAD.d + 4) & ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x20) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(pat + EGCQUAD.d) & ld32(egc_src + EGCQUAD.d) & ~ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(pat + EGCQUAD.d + 4) & ld32(egc_src + EGCQUAD.d + 4) & ~ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x10) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(pat + EGCQUAD.d) & ld32(egc_src + EGCQUAD.d) & ~ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(pat + EGCQUAD.d + 4) & ld32(egc_src + EGCQUAD.d + 4) & ~ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x08) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(pat + EGCQUAD.d) & ~ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(pat + EGCQUAD.d + 4) & ~ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x04) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(pat + EGCQUAD.d) & ~ld32(egc_src + EGCQUAD.d) & ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(pat + EGCQUAD.d + 4) & ~ld32(egc_src + EGCQUAD.d + 4) & ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x02) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ld32(pat + EGCQUAD.d) & ~ld32(egc_src + EGCQUAD.d) & ~ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ld32(pat + EGCQUAD.d + 4) & ~ld32(egc_src + EGCQUAD.d + 4) & ~ld32(dst + EGCQUAD.d + 4));
        }
        if ((ope & 0x01) != 0) {
            st32(egc_data + EGCQUAD.d, ld32(egc_data + EGCQUAD.d) | ~ld32(pat + EGCQUAD.d) & ~ld32(egc_src + EGCQUAD.d) & ~ld32(dst + EGCQUAD.d));
            st32(egc_data + EGCQUAD.d + 4, ld32(egc_data + EGCQUAD.d + 4) | ~ld32(pat + EGCQUAD.d + 4) & ~ld32(egc_src + EGCQUAD.d + 4) & ~ld32(dst + EGCQUAD.d + 4));
        }
        leave(fp + 16);
        return egc_data;
    }

    public static int egc_opeb(int ad, int value) {
        int tmp = 0;
        st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask + EGCWORD.w));
        switch (ldu16(Iocore.egc + _EGC.ope) & 0x1800) {
        case 0x0800:
            {
                if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) != 0) {
                    st8(ld32(Iocore.egc + _EGC.inptr), value);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 4, value);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 8, value);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 12, value);
                    shiftinput_byte(ad & 1);
                }
            }
            st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w) & ldu16(Iocore.egc + _EGC.srcmask + EGCWORD.w));
            tmp = ldu16(Iocore.egc + _EGC.ope) & 0xff;
            return Fn.I_II(ld32(opefn + tmp * 4)).call(tmp & 0xff, ad & ~1);
        case 0x1000:
            switch (ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) {
            case 0x2000:
                return Iocore.egc + _EGC.bgc;
            case 0x4000:
                return Iocore.egc + _EGC.fgc;
            default:
                {
                    if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) != 0) {
                        st8(ld32(Iocore.egc + _EGC.inptr), value);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 4, value);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 8, value);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 12, value);
                        shiftinput_byte(ad & 1);
                    }
                }
                st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w) & ldu16(Iocore.egc + _EGC.srcmask + EGCWORD.w));
                return egc_src;
            }
        default:
            tmp = value & 0xff;
            tmp = tmp | tmp << 8;
            st16(egc_data + EGCQUAD.w, tmp & 0xffff);
            st16(egc_data + EGCQUAD.w + 2, tmp & 0xffff);
            st16(egc_data + EGCQUAD.w + 4, tmp & 0xffff);
            st16(egc_data + EGCQUAD.w + 6, tmp & 0xffff);
            return egc_data;
        }
    }

    public static int egc_opew(int ad, int value) {
        int tmp = 0;
        st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask + EGCWORD.w));
        switch (ldu16(Iocore.egc + _EGC.ope) & 0x1800) {
        case 0x0800:
            {
                if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) != 0) {
                    if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
                        st8(ld32(Iocore.egc + _EGC.inptr), value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 1, value >> 8);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 4, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 5, value >> 8);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 8, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 9, value >> 8);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 12, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 13, value >> 8);
                        shiftinput_incw();
                    } else {
                        st8(ld32(Iocore.egc + _EGC.inptr) - 1, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr), value >> 8);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 3, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 4, value >> 8);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 7, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 8, value >> 8);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 11, value & 0xff);
                        st8(ld32(Iocore.egc + _EGC.inptr) + 12, value >> 8);
                        shiftinput_decw();
                    }
                }
            }
            st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w) & ldu16(Iocore.egc + _EGC.srcmask + EGCWORD.w));
            tmp = ldu16(Iocore.egc + _EGC.ope) & 0xff;
            return Fn.I_II(ld32(opefn + tmp * 4)).call(tmp & 0xff, ad);
        case 0x1000:
            {
                if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
                    st8(ld32(Iocore.egc + _EGC.inptr), value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 1, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 4, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 5, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 8, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 9, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 12, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 13, value >> 8);
                    shiftinput_incw();
                } else {
                    st8(ld32(Iocore.egc + _EGC.inptr) - 1, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr), value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 3, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 4, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 7, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 8, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 11, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 12, value >> 8);
                    shiftinput_decw();
                }
            }
            st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w) & ldu16(Iocore.egc + _EGC.srcmask + EGCWORD.w));
            switch (ldu16(Iocore.egc + _EGC.fgbg) & 0x6000) {
            case 0x2000:
                return Iocore.egc + _EGC.bgc;
            case 0x4000:
                return Iocore.egc + _EGC.fgc;
            default:
                return Iocore.egc + _EGC.patreg;
            }
        default:
            st16(egc_data + EGCQUAD.w, value);
            st16(egc_data + EGCQUAD.w + 2, value);
            st16(egc_data + EGCQUAD.w + 4, value);
            st16(egc_data + EGCQUAD.w + 6, value);
            {
                if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
                    st8(ld32(Iocore.egc + _EGC.inptr), value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 1, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 4, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 5, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 8, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 9, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 12, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 13, value >> 8);
                    shiftinput_incw();
                } else {
                    st8(ld32(Iocore.egc + _EGC.inptr) - 1, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr), value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 3, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 4, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 7, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 8, value >> 8);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 11, value & 0xff);
                    st8(ld32(Iocore.egc + _EGC.inptr) + 12, value >> 8);
                    shiftinput_decw();
                }
            }
            st16(Iocore.egc + _EGC.mask2 + EGCWORD.w, ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w) & ldu16(Iocore.egc + _EGC.srcmask + EGCWORD.w));
            return egc_data;
        }
    }

    public static int egc_readbyte(int addr) {
        int ad = 0;
        int ext = 0;
        if (ldu8(Iocore.gdcs + _GDCS.access) != 0) {
            addr += 0x100000;
        }
        ad = addr & (0x100000 | 0x7fff);
        ext = addr & 1;
        st8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + ext, ldu8(Cpumem.mem + (ad + 0x0a8000)));
        st8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 2 + ext, ldu8(Cpumem.mem + (ad + 0x0b0000)));
        st8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 4 + ext, ldu8(Cpumem.mem + (ad + 0x0b8000)));
        st8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 6 + ext, ldu8(Cpumem.mem + (ad + 0x0e0000)));
        // shift input
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) == 0) {
            st8(ld32(Iocore.egc + _EGC.inptr), ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + ext));
            st8(ld32(Iocore.egc + _EGC.inptr) + 4, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 2 + ext));
            st8(ld32(Iocore.egc + _EGC.inptr) + 8, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 4 + ext));
            st8(ld32(Iocore.egc + _EGC.inptr) + 12, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 6 + ext));
            shiftinput_byte(ext);
        }
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x0300) == 0x0100) {
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + ext, ldu8(Cpumem.mem + (ad + 0x0a8000)));
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + 2 + ext, ldu8(Cpumem.mem + (ad + 0x0b0000)));
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + 4 + ext, ldu8(Cpumem.mem + (ad + 0x0b8000)));
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + 6 + ext, ldu8(Cpumem.mem + (ad + 0x0e0000)));
        }
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x2000) == 0) {
            int pl = ldu16(Iocore.egc + _EGC.fgbg) >> 8 & 3;
            if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) == 0) {
                return ldu8(egc_src + EGCQUAD._b + pl * 2 + ext);
            } else {
                return ldu8(Cpumem.mem + (ad + ld32(planead + pl * 4)));
            }
        }
        return ldu8(Cpumem.mem + addr);
    }

    public static void egc_writebyte(int addr, int value) {
        int ext = 0;
        int data = 0;
        addr = addr & 0x7fff;
        ext = addr & 1;
        if (ldu8(Iocore.gdcs + _GDCS.access) == 0) {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1);
            st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | 0x01);
        } else {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 2);
            st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | 0x02);
            addr += 0x100000;
        }
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x0300) == 0x0200) {
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + ext, ldu8(Cpumem.mem + (addr + 0x0a8000)));
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + 2 + ext, ldu8(Cpumem.mem + (addr + 0x0b0000)));
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + 4 + ext, ldu8(Cpumem.mem + (addr + 0x0b8000)));
            st8(Iocore.egc + _EGC.patreg + EGCQUAD._b + 6 + ext, ldu8(Cpumem.mem + (addr + 0x0e0000)));
        }
        data = egc_opeb(addr, value);
        if (ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext) != 0) {
            if ((ldu16(Iocore.egc + _EGC.access) & 1) == 0) {
                st8(Cpumem.mem + (addr + 0x0a8000), ldu8(Cpumem.mem + (addr + 0x0a8000)) & ~ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
                st8(Cpumem.mem + (addr + 0x0a8000), ldu8(Cpumem.mem + (addr + 0x0a8000)) | ldu8(data + EGCQUAD._b + ext) & ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
            }
            if ((ldu16(Iocore.egc + _EGC.access) & 2) == 0) {
                st8(Cpumem.mem + (addr + 0x0b0000), ldu8(Cpumem.mem + (addr + 0x0b0000)) & ~ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
                st8(Cpumem.mem + (addr + 0x0b0000), ldu8(Cpumem.mem + (addr + 0x0b0000)) | ldu8(data + EGCQUAD._b + 2 + ext) & ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
            }
            if ((ldu16(Iocore.egc + _EGC.access) & 4) == 0) {
                st8(Cpumem.mem + (addr + 0x0b8000), ldu8(Cpumem.mem + (addr + 0x0b8000)) & ~ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
                st8(Cpumem.mem + (addr + 0x0b8000), ldu8(Cpumem.mem + (addr + 0x0b8000)) | ldu8(data + EGCQUAD._b + 4 + ext) & ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
            }
            if ((ldu16(Iocore.egc + _EGC.access) & 8) == 0) {
                st8(Cpumem.mem + (addr + 0x0e0000), ldu8(Cpumem.mem + (addr + 0x0e0000)) & ~ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
                st8(Cpumem.mem + (addr + 0x0e0000), ldu8(Cpumem.mem + (addr + 0x0e0000)) | ldu8(data + EGCQUAD._b + 6 + ext) & ldu8(Iocore.egc + _EGC.mask2 + EGCWORD._b + ext));
            }
        }
    }

    public static int egc_readword(int addr) {
        // UINT32	ad;
        // int pl;
        // __ASSERT(!(addr & 1));
        // if (gdcs.access) {
        // addr += VRAM_STEP;
        // }
        // ad = VRAMADDRMASKEX(addr);
        // egc.lastvram.w[0] = *(UINT16 *)(&mem[ad + VRAM_B]);
        // egc.lastvram.w[1] = *(UINT16 *)(&mem[ad + VRAM_R]);
        // egc.lastvram.w[2] = *(UINT16 *)(&mem[ad + VRAM_G]);
        // egc.lastvram.w[3] = *(UINT16 *)(&mem[ad + VRAM_E]);
        // // shift input
        // pl = (egc.fgbg >> 8) & 3;
        // if (!(egc.ope & 0x400)) {
        // if (!(egc.sft & 0x1000)) {
        // if(!(egc.ope & 0x2000)){
        // egc.inptr[ 4*pl+0] = egc.lastvram._b[pl][EGCADDR_L];
        // egc.inptr[ 4*pl+1] = egc.lastvram._b[pl][EGCADDR_L];
        // }else{
        // egc.inptr[ 0] = egc.lastvram._b[0][EGCADDR_L];
        // egc.inptr[ 1] = egc.lastvram._b[0][EGCADDR_H];
        // egc.inptr[ 4] = egc.lastvram._b[1][EGCADDR_L];
        // egc.inptr[ 5] = egc.lastvram._b[1][EGCADDR_H];
        // egc.inptr[ 8] = egc.lastvram._b[2][EGCADDR_L];
        // egc.inptr[ 9] = egc.lastvram._b[2][EGCADDR_H];
        // egc.inptr[12] = egc.lastvram._b[3][EGCADDR_L];
        // egc.inptr[13] = egc.lastvram._b[3][EGCADDR_H];
        // shiftinput_incw();
        // }
        // }else {
        // egc.inptr[-1] = egc.lastvram._b[0][EGCADDR_L];
        // egc.inptr[ 0] = egc.lastvram._b[0][EGCADDR_H];
        // egc.inptr[ 3] = egc.lastvram._b[1][EGCADDR_L];
        // egc.inptr[ 4] = egc.lastvram._b[1][EGCADDR_H];
        // egc.inptr[ 7] = egc.lastvram._b[2][EGCADDR_L];
        // egc.inptr[ 8] = egc.lastvram._b[2][EGCADDR_H];
        // egc.inptr[11] = egc.lastvram._b[3][EGCADDR_L];
        // egc.inptr[12] = egc.lastvram._b[3][EGCADDR_H];
        // shiftinput_decw();
        // }
        // }
        // if ((egc.ope & 0x0300) == 0x0100) {
        // egc.patreg.d[0] = egc.lastvram.d[0];
        // egc.patreg.d[1] = egc.lastvram.d[1];
        // }
        // if (!(egc.ope & 0x2000)) {
        // //		if (!(egc.ope & 0x400)) {
        // //			return(LOADINTELWORD(egc_src._b[pl]));
        // //		}
        // //		else {
        // UINT temp0,temp1,temp2,temp_1,temp_2;
        // UINT16 tempx;
        // UINT32 temp;
        // if(ad > 3)temp_2 =mem[ad -3 + planead[pl]];
        // if(ad > 2)temp_1 =mem[ad -2 + planead[pl]];
        // if(ad > 1)temp0 = mem[ad -1 + planead[pl]];
        // temp1 = mem[ad -0 + planead[pl]];
        // temp2 = mem[ad +1 + planead[pl]];
        // if( ((egc.sft & 0xf0)>>4) < (egc.sft & 0xf)){//sftcopy1?
        // temp = (temp_2 << 24)|(temp_1<<16)|(temp0 <<8)|(temp1);
        // temp = (temp << (egc.sft & 0x0f) ) >> ((egc.sft & 0xf0)>>4);
        // temp = temp >> 8;
        // tempx = (temp & 0xff00)>>8;
        // tempx |= (temp & 0xff)<<8;
        // return tempx;
        // }else{							//sftcopy
        // temp = (temp0 <<16)|(temp1 <<8)|temp2;
        // temp = (temp << (egc.sft & 0x0f) ) >> ((egc.sft & 0xf0)>>4);
        // tempx = (temp & 0xff00)>>8;
        // tempx |= (temp & 0xff)<<8;
        // return tempx;
        // }
        // //		}
        // }
        // {
        // int fg1,fg2,fg4,fg8;
        // UINT16 temp3;
        // if(!(egc.access & 1))fg1 = (egc.fg&1)|(egc.fg&1)<<1|(egc.fg&1)<<2|(egc.fg&1)<<3|(egc.fg&1)<<4|(egc.fg&1)<<5|(egc.fg&1)<<6|(egc.fg&1)<<7;
        // if(!(egc.access & 1))fg2 = (egc.fg&2)|(egc.fg&2)<<1|(egc.fg&2)<<2|(egc.fg&2)<<3|(egc.fg&2)<<4|(egc.fg&2)<<5|(egc.fg&2)<<6|(egc.fg&2)<<7;
        // if(!(egc.access & 1))fg4 = (egc.fg&4)|(egc.fg&4)<<1|(egc.fg&4)<<2|(egc.fg&4)<<3|(egc.fg&4)<<4|(egc.fg&4)<<5|(egc.fg&4)<<6|(egc.fg&4)<<7;
        // if(!(egc.access & 1))fg8 = (egc.fg&8)|(egc.fg&8)<<1|(egc.fg&8)<<2|(egc.fg&8)<<3|(egc.fg&8)<<4|(egc.fg&8)<<5|(egc.fg&8)<<6|(egc.fg&8)<<7;
        // temp3  = *(UINT16 *)(&mem[ad + VRAM_B]) ^ fg1;
        // temp3 |= *(UINT16 *)(&mem[ad + VRAM_R]) ^ fg2;
        // temp3 |= *(UINT16 *)(&mem[ad + VRAM_G]) ^ fg4;
        // temp3 |= *(UINT16 *)(&mem[ad + VRAM_E]) ^ fg8;
        // return (~temp3);
        // }
        // //	return(LOADINTELWORD(mem + addr));
        int ad = 0;
        if (ldu8(Iocore.gdcs + _GDCS.access) != 0) {
            addr += 0x100000;
        }
        ad = addr & (0x100000 | 0x7fff);
        st16(Iocore.egc + _EGC.lastvram + EGCQUAD.w, ldu16(Cpumem.mem + (ad + 0x0a8000)));
        st16(Iocore.egc + _EGC.lastvram + EGCQUAD.w + 2, ldu16(Cpumem.mem + (ad + 0x0b0000)));
        st16(Iocore.egc + _EGC.lastvram + EGCQUAD.w + 4, ldu16(Cpumem.mem + (ad + 0x0b8000)));
        st16(Iocore.egc + _EGC.lastvram + EGCQUAD.w + 6, ldu16(Cpumem.mem + (ad + 0x0e0000)));
        // shift input
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) == 0) {
            if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
                st8(ld32(Iocore.egc + _EGC.inptr), ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b));
                st8(ld32(Iocore.egc + _EGC.inptr) + 1, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + EGCADDR_H));
                st8(ld32(Iocore.egc + _EGC.inptr) + 4, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 2));
                st8(ld32(Iocore.egc + _EGC.inptr) + 5, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 2 + EGCADDR_H));
                st8(ld32(Iocore.egc + _EGC.inptr) + 8, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 4));
                st8(ld32(Iocore.egc + _EGC.inptr) + 9, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 4 + EGCADDR_H));
                st8(ld32(Iocore.egc + _EGC.inptr) + 12, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 6));
                st8(ld32(Iocore.egc + _EGC.inptr) + 13, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 6 + EGCADDR_H));
                shiftinput_incw();
            } else {
                st8(ld32(Iocore.egc + _EGC.inptr) - 1, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b));
                st8(ld32(Iocore.egc + _EGC.inptr), ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + EGCADDR_H));
                st8(ld32(Iocore.egc + _EGC.inptr) + 3, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 2));
                st8(ld32(Iocore.egc + _EGC.inptr) + 4, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 2 + EGCADDR_H));
                st8(ld32(Iocore.egc + _EGC.inptr) + 7, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 4));
                st8(ld32(Iocore.egc + _EGC.inptr) + 8, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 4 + EGCADDR_H));
                st8(ld32(Iocore.egc + _EGC.inptr) + 11, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 6));
                st8(ld32(Iocore.egc + _EGC.inptr) + 12, ldu8(Iocore.egc + _EGC.lastvram + EGCQUAD._b + 6 + EGCADDR_H));
                shiftinput_decw();
            }
        }
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x0300) == 0x0100) {
            st32(Iocore.egc + _EGC.patreg + EGCQUAD.d, ld32(Iocore.egc + _EGC.lastvram + EGCQUAD.d));
            st32(Iocore.egc + _EGC.patreg + EGCQUAD.d + 4, ld32(Iocore.egc + _EGC.lastvram + EGCQUAD.d + 4));
        }
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x2000) == 0) {
            int pl = ldu16(Iocore.egc + _EGC.fgbg) >> 8 & 3;
            if ((ldu16(Iocore.egc + _EGC.ope) & 0x400) == 0) {
                return ldu8(egc_src + EGCQUAD._b + pl * 2) | ldu8(egc_src + EGCQUAD._b + pl * 2 + 1) << 8;
            } else {
                return ldu8(Cpumem.mem + ad + ld32(planead + pl * 4)) | ldu8(Cpumem.mem + ad + ld32(planead + pl * 4) + 1) << 8;
            }
        }
        return ldu8(Cpumem.mem + addr) | ldu8(Cpumem.mem + addr + 1) << 8;
    }

    public static void egc_writeword(int addr, int value) {
        int data = 0;
        addr = addr & 0x7fff;
        if (ldu8(Iocore.gdcs + _GDCS.access) == 0) {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1);
            st16(Vram.vramupdate + addr, ldu16(Vram.vramupdate + addr) | 0x0101);
        } else {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 2);
            st16(Vram.vramupdate + addr, ldu16(Vram.vramupdate + addr) | 0x0202);
            addr += 0x100000;
        }
        if ((ldu16(Iocore.egc + _EGC.ope) & 0x0300) == 0x0200) {
            st16(Iocore.egc + _EGC.patreg + EGCQUAD.w, ldu16(Cpumem.mem + (addr + 0x0a8000)));
            st16(Iocore.egc + _EGC.patreg + EGCQUAD.w + 2, ldu16(Cpumem.mem + (addr + 0x0b0000)));
            st16(Iocore.egc + _EGC.patreg + EGCQUAD.w + 4, ldu16(Cpumem.mem + (addr + 0x0b8000)));
            st16(Iocore.egc + _EGC.patreg + EGCQUAD.w + 6, ldu16(Cpumem.mem + (addr + 0x0e0000)));
        }
        data = egc_opew(addr, value);
        if (ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w) != 0) {
            if ((ldu16(Iocore.egc + _EGC.access) & 1) == 0) {
                st16(Cpumem.mem + (addr + 0x0a8000), ldu16(Cpumem.mem + (addr + 0x0a8000)) & ~ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
                st16(Cpumem.mem + (addr + 0x0a8000), ldu16(Cpumem.mem + (addr + 0x0a8000)) | ldu16(data + EGCQUAD.w) & ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
            }
            if ((ldu16(Iocore.egc + _EGC.access) & 2) == 0) {
                st16(Cpumem.mem + (addr + 0x0b0000), ldu16(Cpumem.mem + (addr + 0x0b0000)) & ~ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
                st16(Cpumem.mem + (addr + 0x0b0000), ldu16(Cpumem.mem + (addr + 0x0b0000)) | ldu16(data + EGCQUAD.w + 2) & ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
            }
            if ((ldu16(Iocore.egc + _EGC.access) & 4) == 0) {
                st16(Cpumem.mem + (addr + 0x0b8000), ldu16(Cpumem.mem + (addr + 0x0b8000)) & ~ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
                st16(Cpumem.mem + (addr + 0x0b8000), ldu16(Cpumem.mem + (addr + 0x0b8000)) | ldu16(data + EGCQUAD.w + 4) & ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
            }
            if ((ldu16(Iocore.egc + _EGC.access) & 8) == 0) {
                st16(Cpumem.mem + (addr + 0x0e0000), ldu16(Cpumem.mem + (addr + 0x0e0000)) & ~ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
                st16(Cpumem.mem + (addr + 0x0e0000), ldu16(Cpumem.mem + (addr + 0x0e0000)) | ldu16(data + EGCQUAD.w + 6) & ldu16(Iocore.egc + _EGC.mask2 + EGCWORD.w));
            }
        }
    }

    public static int memegc_rd8(int addr) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        return egc_readbyte(addr);
    }

    public static void memegc_wr8(int addr, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        egc_writebyte(addr, value);
    }

    public static int memegc_rd16(int addr) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        if ((addr & 1) == 0) {
            return egc_readword(addr);
        } else if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
            int ret = 0;
            ret = egc_readbyte(addr);
            ret = ret | egc_readbyte(addr + 1) << 8;
            return ret;
        } else {
            int ret = 0;
            ret = egc_readbyte(addr + 1) << 8;
            ret = ret | egc_readbyte(addr);
            return ret;
        }
    }

    public static void memegc_wr16(int addr, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        if ((addr & 1) == 0) {
            egc_writeword(addr, value);
        } else if ((ldu16(Iocore.egc + _EGC.sft) & 0x1000) == 0) {
            egc_writebyte(addr, value & 0xff);
            egc_writebyte(addr + 1, value >> 8);
        } else {
            egc_writebyte(addr + 1, value >> 8);
            egc_writebyte(addr, value & 0xff);
        }
    }

    public static int memegc_rd32(int address) {
        int r = memegc_rd16(address);
        r |= memegc_rd16(address + 2) << 16;
        return r;
    }

    public static void memegc_wr32(int address, int value) {
        memegc_wr16(address, value & 0xffff);
        memegc_wr16(address + 2, value >>> 16);
    }
}
