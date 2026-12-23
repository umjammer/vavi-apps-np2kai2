// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui32_to_extF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_Ui32_to_extF80;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui32_to_extF80.c
 */
@SuppressWarnings("unused")
public final class Ui32_to_extF80 {

    private Ui32_to_extF80() {}

    public static int ui32_to_extF80(int a, int ret_) {
        final int fp = enter(16);
        int uiZ64 = 0;
        int shiftDist = 0;
        final int uZ = fp + 0;
        uiZ64 = 0;
        if (a != 0) {
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(a);
            uiZ64 = 0x401E - shiftDist;
            a <<= shiftDist;
        }
        st16(uZ + Anon_Ui32_to_extF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_Ui32_to_extF80.s + sw_extFloat80_t.signif, (a & 0xffffffffL) << 32);
        copy(ret_, uZ + Anon_Ui32_to_extF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
