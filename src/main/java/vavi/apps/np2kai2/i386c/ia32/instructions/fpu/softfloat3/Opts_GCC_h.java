// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/opts-GCC.h

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opts-GCC.h
 */
@SuppressWarnings("unused")
public final class Opts_GCC_h {

    private Opts_GCC_h() {}

    public static int softfloat_countLeadingZeros16(int a) {
        return a != 0 ? Integer.numberOfLeadingZeros(a) - 16 : 16;
    }

    public static int softfloat_countLeadingZeros32(int a) {
        return a != 0 ? Integer.numberOfLeadingZeros(a) : 32;
    }

    public static int softfloat_countLeadingZeros64(long a) {
        return a != 0 ? Long.numberOfLeadingZeros(a) : 64;
    }
}
