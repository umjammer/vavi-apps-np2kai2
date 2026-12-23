// ported from np2kai: io/upd4990.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Calendar;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._UPD4990;
import vavi.apps.np2kai2.struct._UPD4990HRT;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * upd4990.c
 */
@SuppressWarnings("unused")
public final class Upd4990 {

    private Upd4990() {}

    public static int io22value = 0;
    /**
     * ---- I/F
     */
    public static final int updo20 = alloc(4, 4);
    public static int upd4990_hrtimer_proc_divcounter = 0;
    public static int upd4990_hrtimer_proc_divcounter32 = 0;

    public static final int fp_uPD4990_bind = fn((Fn.V_) Upd4990::uPD4990_bind);
    public static final int fp_uPD4990_reset = fn((Fn.V_I) Upd4990::uPD4990_reset);
    public static final int fp_upd4990_hrtimer_proc = fn((Fn.V_I) Upd4990::upd4990_hrtimer_proc);
    public static final int fp_upd4990_i128 = fn((Fn.I_I) Upd4990::upd4990_i128);
    public static final int fp_upd4990_i22 = fn((Fn.I_I) Upd4990::upd4990_i22);
    public static final int fp_upd4990_o128 = fn((Fn.V_II) Upd4990::upd4990_o128);
    public static final int fp_upd4990_o20 = fn((Fn.V_II) Upd4990::upd4990_o20);
    public static final int fp_upd4990_o22 = fn((Fn.V_II) Upd4990::upd4990_o22);

    /** initial values of the static data */
    public static void init_() {
        init32(updo20, fp_upd4990_o20);
    }

    /**
     * ---- I/O
     */
    public static void upd4990_o20(int port, int dat) {
        int mod = 0;
        int cmd = 0;
        mod = dat ^ ldu8(Iocore.uPD4990 + _UPD4990.last);
        st8(Iocore.uPD4990 + _UPD4990.last, dat);
        if ((dat & 0x08) != 0) {
            // STB
            if ((mod & 0x08) != 0) {
                cmd = ldu8(Iocore.uPD4990 + _UPD4990.parallel);
                if (cmd == 7) {
                    cmd = ldu8(Iocore.uPD4990 + _UPD4990.serial) & 0x0f;
                }
                switch (cmd) {
                case 0x00:
                    st8(Iocore.uPD4990 + _UPD4990.regsft, 0);
                    break;
                case 0x01:
                    st8(Iocore.uPD4990 + _UPD4990.regsft, 1);
                    st32(Iocore.uPD4990 + _UPD4990.pos, 8 * 8 - 1);
                    st8(Iocore.uPD4990 + _UPD4990.cdat, ldu8(Iocore.uPD4990 + _UPD4990.reg + 7) & 1);
                    break;
                case 0x02:
                    st8(Iocore.uPD4990 + _UPD4990.regsft, 0);
                    break;
                case 0x03:
                    st8(Iocore.uPD4990 + _UPD4990.regsft, 0);
                    Libc.memset(Iocore.uPD4990 + _UPD4990.reg, 0, 8);
                    Calendar.calendar_get(Iocore.uPD4990 + _UPD4990.reg + 8 - 6);
                    st8(Iocore.uPD4990 + _UPD4990.cdat, ldu8(Iocore.uPD4990 + _UPD4990.reg + 7) & 1);
                    // uPD4990 Happy!! :)
                    st8(Iocore.uPD4990 + _UPD4990.reg + 1, 0x01);
                    break;
                }
            }
        } else if ((dat & 0x10) != 0) {
            // CLK
            if ((mod & 0x10) != 0) {
                if (ldu8(Iocore.uPD4990 + _UPD4990.parallel) == 7) {
                    st8(Iocore.uPD4990 + _UPD4990.serial, ldu8(Iocore.uPD4990 + _UPD4990.serial) >> 1);
                }
                if (ldu8(Iocore.uPD4990 + _UPD4990.regsft) != 0 && ld32(Iocore.uPD4990 + _UPD4990.pos) != 0) {
                    st32(Iocore.uPD4990 + _UPD4990.pos, ld32(Iocore.uPD4990 + _UPD4990.pos) - 1);
                }
                st8(Iocore.uPD4990 + _UPD4990.cdat, ldu8(Iocore.uPD4990 + _UPD4990.reg + Integer.divideUnsigned(ld32(Iocore.uPD4990 + _UPD4990.pos), 8)) >> (~ld32(Iocore.uPD4990 + _UPD4990.pos) & 7) & 1);
            }
        } else {
            // DATA
            st8(Iocore.uPD4990 + _UPD4990.parallel, dat & 7);
            if (ldu8(Iocore.uPD4990 + _UPD4990.parallel) == 7) {
                st8(Iocore.uPD4990 + _UPD4990.serial, ldu8(Iocore.uPD4990 + _UPD4990.serial) & 0x0f);
                st8(Iocore.uPD4990 + _UPD4990.serial, ldu8(Iocore.uPD4990 + _UPD4990.serial) | dat >> 1 & 0x10);
            }
            if ((dat & 0x20) != 0) {
                st8(Iocore.uPD4990 + _UPD4990.reg + Integer.divideUnsigned(ld32(Iocore.uPD4990 + _UPD4990.pos), 8), ldu8(Iocore.uPD4990 + _UPD4990.reg + Integer.divideUnsigned(ld32(Iocore.uPD4990 + _UPD4990.pos), 8)) | 0x80 >> (ld32(Iocore.uPD4990 + _UPD4990.pos) & 7));
            } else {
                st8(Iocore.uPD4990 + _UPD4990.reg + Integer.divideUnsigned(ld32(Iocore.uPD4990 + _UPD4990.pos), 8), ldu8(Iocore.uPD4990 + _UPD4990.reg + Integer.divideUnsigned(ld32(Iocore.uPD4990 + _UPD4990.pos), 8)) & ~(0x80 >> (ld32(Iocore.uPD4990 + _UPD4990.pos) & 7)));
            }
        }
    }

    public static void upd4990_hrtimer_proc(int item) {
        upd4990_hrtimer_proc_divcounter++;
        if (Integer.compareUnsigned(upd4990_hrtimer_proc_divcounter, Integer.divideUnsigned(64, ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv))) >= 0) {
            // 64 -> hrtimerdiv
            Pic.pic_setirq(15);
            upd4990_hrtimer_proc_divcounter = 0;
        }
        if (ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock32) != 0) {
            upd4990_hrtimer_proc_divcounter32++;
            if (Integer.compareUnsigned(upd4990_hrtimer_proc_divcounter32, 2) >= 0) {
                // 64 -> 32
                int hrtimertimeuint = 0;
                hrtimertimeuint = ldu8(Cpumem.mem + 0x04F1) | ldu8(Cpumem.mem + 0x04F1 + 1) << 8 | ldu8(Cpumem.mem + 0x04F1 + 2) << 16 | ldu8(Cpumem.mem + 0x04F1 + 3) << 24;
                hrtimertimeuint++;
                if ((hrtimertimeuint & 0x3fffff) >= 24 * 60 * 60 * 32) {
                    hrtimertimeuint = (hrtimertimeuint & ~0x3fffff) + 0x400000 & 0xffffff;
                }
                st8(Cpumem.mem + 0x04F1, hrtimertimeuint & 0xff);
                st8(Cpumem.mem + 0x04F1 + 1, hrtimertimeuint >>> 8 & 0xff);
                st8(Cpumem.mem + 0x04F1 + 2, hrtimertimeuint >>> 16 & 0xff);
                st8(Cpumem.mem + 0x04F1 + 3, hrtimertimeuint >>> 24);
                // XXX: 04F4にも書いちゃってるけど差し当たっては問題なさそうなので･･･
                upd4990_hrtimer_proc_divcounter32 = 0;
            }
        }
        upd4990_hrtimer_setinterval(0);
    }

    public static void upd4990_hrtimer_setinterval(int absolute) {
        if (ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock) != 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_HRTIMER, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock) * ld32(Pccore.pccore + PCCORE.multiple), 64), fp_upd4990_hrtimer_proc, absolute != 0 ? Nevent_h.NEVENT_ABSOLUTE : Nevent_h.NEVENT_RELATIVE);
        }
    }

    public static void upd4990_hrtimer_start() {
        st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock32, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock), 32));
        st32(Iocore.uPD4990HRT + _UPD4990HRT.clockcounter, 0);
        st32(Iocore.uPD4990HRT + _UPD4990HRT.clockcounter32, 0);
    }

    public static void upd4990_hrtimer_count() {
    }

    public static void upd4990_o22(int port, int dat) {
        io22value = dat;
    }

    public static int upd4990_i22(int port) {
        return io22value & 0xff;
    }

    public static void upd4990_o128(int port, int dat) {
        int dattmp = dat & 0x3;
        switch (dattmp) {
        case 0:
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv, 64);
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock), ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv)));
            break;
        case 1:
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv, 32);
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock), ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv)));
            break;
        case 2:
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv, 0);
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock, 0);
            // pccore.realclock/uPD4990HRT.hrtimerdiv;
            break;
        case 3:
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv, 16);
            st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock), ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv)));
            break;
        }
    }

    public static int upd4990_i128(int port) {
        Pic.pic_resetirq(15);
        switch (ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv)) {
        case 64:
            return 0x80;
        case 32:
            return 0x81;
        case 0:
            return 0x82;
        case 16:
            return 0x83;
        }
        return 0x81;
    }

    public static void uPD4990_reset(int pConfig) {
        Libc.memset(Iocore.uPD4990, 0, _UPD4990.SIZEOF);
        upd4990_hrtimer_start();
    }

    public static void uPD4990_bind() {
        Iocore.iocore_attachsysoutex(0x0020, 0x0cf1, updo20, 1);
        Iocore.iocore_attachout(0x0022, fp_upd4990_o22);
        Iocore.iocore_attachinp(0x0022, fp_upd4990_i22);
        Iocore.iocore_attachout(0x0128, fp_upd4990_o128);
        Iocore.iocore_attachinp(0x0128, fp_upd4990_i128);
        st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv, 32);
        st32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock), ld32(Iocore.uPD4990HRT + _UPD4990HRT.hrtimerdiv)));
        upd4990_hrtimer_setinterval(1);
    }
}
