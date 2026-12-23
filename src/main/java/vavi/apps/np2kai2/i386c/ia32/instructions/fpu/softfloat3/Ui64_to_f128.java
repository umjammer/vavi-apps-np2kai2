// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui64_to_f128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui64_to_f128.c
 */
@SuppressWarnings("unused")
public final class Ui64_to_f128 {

    private Ui64_to_f128() {}

    public static int ui64_to_f128(long a, int ret_) {
        final int fp = enter(48);
        long uiZ64 = 0;
        long uiZ0 = 0;
        int shiftDist = 0;
        final int zSig = fp + 0;
        final int uZ = fp + 16;
        if (a == 0) {
            uiZ64 = 0L;
            uiZ0 = 0L;
        } else {
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(a) + 49;
            if (64 <= shiftDist) {
                st64(zSig + uint128.v64, a << shiftDist - 64);
                st64(zSig + uint128.v0, 0L);
            } else {
                copy(zSig, Primitives_h.softfloat_shortShiftLeft128(0L, a, shiftDist, fp + 32), uint128.SIZEOF);
            }
            uiZ64 = (0L << 63) + ((long) (0x406E - shiftDist) << 48) + ld64(zSig + uint128.v64);
            uiZ0 = ld64(zSig + uint128.v0);
        }
        st64(uZ + ui128_f128.ui + uint128.v64, uiZ64);
        st64(uZ + ui128_f128.ui + uint128.v0, uiZ0);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
