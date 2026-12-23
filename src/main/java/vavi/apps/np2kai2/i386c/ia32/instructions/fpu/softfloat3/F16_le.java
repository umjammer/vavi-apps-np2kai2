// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f16_le.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float16_t;
import vavi.apps.np2kai2.struct.ui16_f16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f16_le.c
 */
@SuppressWarnings("unused")
public final class F16_le {

    private F16_le() {}

    public static int f16_le(int a, int b) {
        final int fp = enter(16);
        final int uA = fp + 0;
        int uiA = 0;
        final int uB = fp + 4;
        int uiB = 0;
        int signA = 0;
        int signB = 0;
        copy(uA + ui16_f16.f, a, sw_float16_t.SIZEOF);
        uiA = ldu16(uA + ui16_f16.ui);
        copy(uB + ui16_f16.f, b, sw_float16_t.SIZEOF);
        uiB = ldu16(uB + ui16_f16.ui);
        if ((~uiA & 0x7C00) == 0 && (uiA & 0x03FF) != 0 || (~uiB & 0x7C00) == 0 && (uiB & 0x03FF) != 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            leave(fp + 16);
            return 0;
        }
        signA = (uiA & 0xffff) >> 15;
        signB = (uiB & 0xffff) >> 15;
        return leave(fp + 16, signA != signB ? (signA != 0 || ((uiA | uiB) << 1 & 0xffff) == 0 ? 1 : 0) : uiA == uiB || (signA ^ (Integer.compareUnsigned(uiA, uiB) < 0 ? 1 : 0)) != 0 ? 1 : 0);
    }
}
