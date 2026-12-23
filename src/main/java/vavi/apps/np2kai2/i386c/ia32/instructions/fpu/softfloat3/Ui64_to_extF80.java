// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/ui64_to_extF80.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_Ui64_to_extF80;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ui64_to_extF80.c
 */
@SuppressWarnings("unused")
public final class Ui64_to_extF80 {

    private Ui64_to_extF80() {}

    public static int ui64_to_extF80(long a, int ret_) {
        final int fp = enter(16);
        int uiZ64 = 0;
        int shiftDist = 0;
        final int uZ = fp + 0;
        uiZ64 = 0;
        if (a != 0) {
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(a);
            uiZ64 = 0x403E - shiftDist;
            a <<= shiftDist;
        }
        st16(uZ + Anon_Ui64_to_extF80.s + sw_extFloat80_t.signExp, uiZ64 & 0xffff);
        st64(uZ + Anon_Ui64_to_extF80.s + sw_extFloat80_t.signif, a);
        copy(ret_, uZ + Anon_Ui64_to_extF80.f, sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
