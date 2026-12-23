// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f32_eq.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.ui32_f32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f32_eq.c
 */
@SuppressWarnings("unused")
public final class F32_eq {

    private F32_eq() {}

    public static int f32_eq(int a, int b) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        copy(uA + ui32_f32.f, a, sw_float32_t.SIZEOF);
        uiA = ld32(uA + ui32_f32.ui);
        copy(uB + ui32_f32.f, b, sw_float32_t.SIZEOF);
        uiB = ld32(uB + ui32_f32.ui);
        if ((~uiA & 0x7F800000) == 0 && (uiA & 0x007FFFFF) != 0 || (~uiB & 0x7F800000) == 0 && (uiB & 0x007FFFFF) != 0) {
            if ((uiA & 0x7FC00000) == 0x7F800000 && (uiA & 0x003FFFFF) != 0 || (uiB & 0x7FC00000) == 0x7F800000 && (uiB & 0x003FFFFF) != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            }
            leave(fp + 16);
            return 0;
        }
        return leave(fp + 16, uiA == uiB || (uiA | uiB) << 1 == 0 ? 1 : 0);
    }
}
