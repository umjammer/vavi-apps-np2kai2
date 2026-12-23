// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i32_to_f128.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i32_to_f128.c
 */
@SuppressWarnings("unused")
public final class I32_to_f128 {

    private I32_to_f128() {}

    public static int i32_to_f128(int a, int ret_) {
        final int fp = enter(16);
        long uiZ64 = 0;
        int sign = 0;
        int absA = 0;
        int shiftDist = 0;
        final int uZ = fp + 0;
        uiZ64 = 0L;
        if (a != 0) {
            sign = a < 0 ? 1 : 0;
            absA = sign != 0 ? -a : a;
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(absA) + 17;
            uiZ64 = ((long) sign << 63) + ((long) (0x402E - shiftDist) << 48) + ((absA & 0xffffffffL) << shiftDist);
        }
        st64(uZ + ui128_f128.ui + uint128.v64, uiZ64);
        st64(uZ + ui128_f128.ui + uint128.v0, 0L);
        copy(ret_, uZ + ui128_f128.f, sw_float128_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
