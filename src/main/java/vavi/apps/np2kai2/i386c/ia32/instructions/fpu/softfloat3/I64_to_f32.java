// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i64_to_f32.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i64_to_f32.c
 */
@SuppressWarnings("unused")
public final class I64_to_f32 {

    private I64_to_f32() {}

    public static int i64_to_f32(long a, int ret_) {
        final int fp = enter(16);
        int sign = 0;
        long absA = 0;
        int shiftDist = 0;
        final int u = fp + 0;
        int sig = 0;
        sign = a < 0L ? 1 : 0;
        absA = sign != 0 ? -a : a;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(absA) - 40;
        if (0 <= shiftDist) {
            st32(u + ui32_f32.ui, a != 0 ? (sign << 31) + (0x95 - shiftDist << 23) + ((int) absA << shiftDist) : 0);
            copy(ret_, u + ui32_f32.f, sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        } else {
            shiftDist += 7;
            sig = (int) (shiftDist < 0 ? Primitives_h.softfloat_shortShiftRightJam64(absA, -shiftDist) : (int) absA << shiftDist & 0xffffffffL);
            copy(ret_, S_roundPackToF32.softfloat_roundPackToF32(sign, 0x9C - shiftDist, sig, fp + 4), sw_float32_t.SIZEOF);
            leave(fp + 16);
            return ret_;
        }
    }
}
