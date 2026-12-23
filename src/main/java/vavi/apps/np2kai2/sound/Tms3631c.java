// ported from np2kai: sound/tms3631c.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.TMS3631CFG;
import vavi.apps.np2kai2.struct.TMSCH;
import vavi.apps.np2kai2.struct._TMS3631;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * tms3631c.c
 */
@SuppressWarnings("unused")
public final class Tms3631c {

    private Tms3631c() {}

    public static final int tms3631cfg = alloc(TMS3631CFG.SIZEOF, 4);

    public static void tms3631_initialize(int rate) {
        int i = 0;
        int j = 0;
        double f = 0;
        Libc.memset(tms3631cfg, 0, TMS3631CFG.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            for (j = 0; Integer.compareUnsigned(j, 12) < 0; j++) {
                f = 440.0 * Libc.pow(2.0, (double) (i & 0xffffffffL) - 3.0 + ((double) (j & 0xffffffffL) - 9.0) / 12.0);
                f = f * (double) Tms3631_h.TMS3631_MUL * (double) (1 << Tms3631_h.TMS3631_FREQ + 1) / (double) (rate & 0xffffffffL);
                st32(tms3631cfg + TMS3631CFG.freqtbl + (i * 16 + j + 1) * 4, (int) (long) Libc.floor(f + 0.5));
            }
        }
    }

    public static void tms3631_setvol(int vol) {
        int i = 0;
        int j = 0;
        int data = 0;
        st32(tms3631cfg + TMS3631CFG.left, (ldu8(vol) & 15) << 5);
        st32(tms3631cfg + TMS3631CFG.right, (ldu8(vol + 1) & 15) << 5);
        vol += 2;
        for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++) {
            data = 0;
            for (j = 0; Integer.compareUnsigned(j, 4) < 0; j++) {
                data += (ldu8(vol + j) & 15) * ((i & 1 << j) != 0 ? 1 : -1);
            }
            st32(tms3631cfg + TMS3631CFG.feet + i * 4, data << 5);
        }
    }

    public static void tms3631_reset(int tms) {
        Libc.memset(tms, 0, _TMS3631.SIZEOF);
    }

    public static void tms3631_setkey(int tms, int ch, int key) {
        st32(tms + _TMS3631.ch + (ch & 7) * TMSCH.SIZEOF + TMSCH.freq, ld32(tms3631cfg + TMS3631CFG.freqtbl + (key & 0x3f) * 4));
    }

    public static void tms3631_setenable(int tms, int enable) {
        st32(tms + _TMS3631.enable, enable);
    }
}
