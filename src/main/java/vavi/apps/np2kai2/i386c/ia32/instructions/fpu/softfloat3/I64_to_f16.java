// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i64_to_f16.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i64_to_f16.c
 */
@SuppressWarnings("unused")
public final class I64_to_f16 {

    private I64_to_f16() {}

    public static int i64_to_f16(long a, int ret_) {
        final int fp = enter(16);
        int sign = 0;
        long absA = 0;
        int shiftDist = 0;
        final int u = fp + 0;
        int sig = 0;
        sign = a < 0L ? 1 : 0;
        absA = sign != 0 ? -a : a;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(absA) - 53;
        if (0 <= shiftDist) {
            st16(u + ui16_f16.ui, (a != 0 ? (sign << 15) + ((0x18 - shiftDist & 0xffff) << 10) + ((int) absA << shiftDist) : 0) & 0xffff);
            copy(ret_, u + ui16_f16.f, sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            shiftDist += 4;
            sig = (int) (shiftDist < 0 ? Primitives_h.softfloat_shortShiftRightJam64(absA, -shiftDist) : (int) absA << shiftDist & 0xffffffffL);
            copy(ret_, S_roundPackToF16.softfloat_roundPackToF16(sign, 0x1C - shiftDist, sig, fp + 4), sw_float16_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
