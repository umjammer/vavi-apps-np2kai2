// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/softfloat.h

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * softfloat.h
 */
@SuppressWarnings("unused")
public final class Softfloat_h {

    private Softfloat_h() {}

    public static final int softfloat_tininess_beforeRounding = 0;
    public static final int softfloat_tininess_afterRounding = 1;
    public static final int softfloat_round_near_even = 0;
    public static final int softfloat_round_minMag = 1;
    public static final int softfloat_round_min = 2;
    public static final int softfloat_round_max = 3;
    public static final int softfloat_round_near_maxMag = 4;
    public static final int softfloat_round_odd = 6;
    public static final int softfloat_flag_inexact = 1;
    public static final int softfloat_flag_underflow = 2;
    public static final int softfloat_flag_overflow = 4;
    public static final int softfloat_flag_infinite = 8;
    public static final int softfloat_flag_invalid = 16;
}
