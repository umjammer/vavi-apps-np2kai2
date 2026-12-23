// ported from np2kai: io/artic.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._ARTIC;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * artic.c
 */
@SuppressWarnings("unused")
public final class Artic {

    private Artic() {}

    public static final int fp_artic_bind = fn((Fn.V_) Artic::artic_bind);
    public static final int fp_artic_i5c = fn((Fn.I_I) Artic::artic_i5c);
    public static final int fp_artic_i5d = fn((Fn.I_I) Artic::artic_i5d);
    public static final int fp_artic_i5f = fn((Fn.I_I) Artic::artic_i5f);
    public static final int fp_artic_o5f = fn((Fn.V_II) Artic::artic_o5f);
    public static final int fp_artic_reset = fn((Fn.V_I) Artic::artic_reset);

    public static void artic_callback() {
        int mul = 0;
        int leng = 0;
        mul = ld32(Pccore.pccore + PCCORE.multiple);
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            mul *= 13;
        } else {
            mul *= 16;
        }
        leng = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock);
        leng *= 2;
        leng -= ld32(Iocore.artic + _ARTIC.lastclk2);
        if (leng > 0) {
            leng /= mul;
            st32(Iocore.artic + _ARTIC.counter, ld32(Iocore.artic + _ARTIC.counter) + leng);
            st32(Iocore.artic + _ARTIC.lastclk2, ld32(Iocore.artic + _ARTIC.lastclk2) + leng * mul);
        }
    }

    public static int artic_getcnt() {
        int mul = 0;
        int leng = 0;
        mul = ld32(Pccore.pccore + PCCORE.multiple);
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            mul *= 13;
        } else {
            mul *= 16;
        }
        leng = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock);
        leng *= 2;
        leng -= ld32(Iocore.artic + _ARTIC.lastclk2);
        if (leng > 0) {
            leng /= mul;
            return ld32(Iocore.artic + _ARTIC.counter) + leng;
        }
        return ld32(Iocore.artic + _ARTIC.counter);
    }

    /**
     * ---- I/O
     */
    public static void artic_o5f(int port, int dat) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 20);
    }

    public static int artic_i5c(int port) {
        return artic_getcnt() & 0xff;
    }

    public static int artic_i5d(int port) {
        return artic_getcnt() >>> 8 & 0xff;
    }

    public static int artic_i5f(int port) {
        return artic_getcnt() >>> 16 & 0xff;
    }

    /**
     * ---- I/F
     */
    public static void artic_reset(int pConfig) {
        Libc.memset(Iocore.artic, 0, _ARTIC.SIZEOF);
    }

    public static void artic_bind() {
        Iocore.iocore_attachout(0x005f, fp_artic_o5f);
        Iocore.iocore_attachinp(0x005c, fp_artic_i5c);
        Iocore.iocore_attachinp(0x005d, fp_artic_i5d);
        Iocore.iocore_attachinp(0x005e, fp_artic_i5d);
        Iocore.iocore_attachinp(0x005f, fp_artic_i5f);
    }

    public static int artic_r16(int port) {
        int cnt = 0;
        cnt = artic_getcnt();
        if ((port & 2) != 0) {
            cnt >>>= 8;
        }
        return cnt & 0xffff;
    }
}
