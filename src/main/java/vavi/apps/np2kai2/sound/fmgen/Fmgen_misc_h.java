// ported from np2kai: sound/fmgen/fmgen_misc.h

package vavi.apps.np2kai2.sound.fmgen;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_misc.h
 */
@SuppressWarnings("unused")
public final class Fmgen_misc_h {

    private Fmgen_misc_h() {}

    public static int Max(int x, int y) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        st32(x_p, x);
        final int y_p = fp + 4;
        st32(y_p, y);
        return leave(fp + 16, ld32(ld32(x_p) > ld32(y_p) ? x_p : y_p));
    }

    public static int Min(int x, int y) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        st32(x_p, x);
        final int y_p = fp + 4;
        st32(y_p, y);
        return leave(fp + 16, ld32(ld32(x_p) < ld32(y_p) ? x_p : y_p));
    }

    public static int Abs(int x) {
        return x >= 0 ? x : -x;
    }

    public static int Limit(int v, int max, int min) {
        final int fp = enter(16);
        final int v_p = fp + 0;
        st32(v_p, v);
        final int max_p = fp + 4;
        st32(max_p, max);
        final int min_p = fp + 8;
        st32(min_p, min);
        return leave(fp + 16, ld32(ld32(v_p) > ld32(max_p) ? max_p : ld32(v_p) < ld32(min_p) ? min_p : v_p));
    }

    public static int BSwap(int a) {
        return a >>> 24 | a >>> 8 & 0xff00 | a << 8 & 0xff0000 | a << 24;
    }

    public static int NtoBCD(int a) {
        return (Integer.divideUnsigned(a, 10) << 4) + Integer.remainderUnsigned(a, 10);
    }

    public static int BCDtoN(int v) {
        return (v >>> 4) * 10 + (v & 15);
    }
}
