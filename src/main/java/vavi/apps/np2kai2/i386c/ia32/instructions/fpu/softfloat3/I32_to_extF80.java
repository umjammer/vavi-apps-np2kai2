// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/i32_to_extF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_I32_to_extF80;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * i32_to_extF80.c
 */
@SuppressWarnings("unused")
public final class I32_to_extF80 {

    private I32_to_extF80() {}

    public static int i32_to_extF80(int a, int ret_) {
        final int fp = enter(16);
        int uiZ64 = 0;
        int absA = 0;
        int sign = 0;
        int shiftDist = 0;
        final int uZ = fp + 0;
        uiZ64 = 0;
        absA = 0;
        if (a != 0) {
            sign = a < 0 ? 1 : 0;
            absA = sign != 0 ? -a : a;
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(absA);
            uiZ64 = sign << 15 | 0x401E - shiftDist;
            absA <<= shiftDist;
        }
        st16(uZ + Anon_I32_to_extF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_I32_to_extF80.s + sw_extFloat80_t.signif, (absA & 0xffffffffL) << 32);
        copy(ret_, uZ + Anon_I32_to_extF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
