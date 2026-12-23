// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/softfloat_state.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * softfloat_state.c
 */
@SuppressWarnings("unused")
public final class Softfloat_state {

    private Softfloat_state() {}

    public static int softfloat_roundingMode;
    public static int softfloat_detectTininess;
    public static int softfloat_exceptionFlags = 0;
    public static int extF80_roundingPrecision = 80;

    /** initial values of the static data */
    public static void init_() {
        softfloat_roundingMode = Softfloat_h.softfloat_round_near_even;
        softfloat_detectTininess = Softfloat_h.softfloat_tininess_afterRounding;
    }
}
