// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80M_lt_quiet.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80M_lt_quiet.c
 */
@SuppressWarnings("unused")
public final class ExtF80M_lt_quiet {

    private ExtF80M_lt_quiet() {}

    public static int extF80M_lt_quiet(int aPtr, int bPtr) {
        return ExtF80_lt_quiet.extF80_lt_quiet(aPtr, bPtr);
    }
}
