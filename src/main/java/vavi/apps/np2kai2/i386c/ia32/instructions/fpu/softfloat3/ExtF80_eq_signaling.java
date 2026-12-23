// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_eq_signaling.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_eq_signaling;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_eq_signaling.c
 */
@SuppressWarnings("unused")
public final class ExtF80_eq_signaling {

    private ExtF80_eq_signaling() {}

    public static int extF80_eq_signaling(int a, int b) {
        final int fp = enter(32);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        final int uB = fp + 16;
        int uiB64 = 0;
        long uiB0 = 0;
        copy(uA + Anon_ExtF80_eq_signaling.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_eq_signaling.s + sw_extFloat80_t.signExp);
        uiA0 = ld64(uA + Anon_ExtF80_eq_signaling.s + sw_extFloat80_t.signif);
        copy(uB + Anon_ExtF80_eq_signaling.f, b, sw_extFloat80_t.SIZEOF);
        uiB64 = ldu16(uB + Anon_ExtF80_eq_signaling.s + sw_extFloat80_t.signExp);
        uiB0 = ld64(uB + Anon_ExtF80_eq_signaling.s + sw_extFloat80_t.signif);
        if ((uiA64 & 0x7FFF) == 0x7FFF && (uiA0 & 0x7fffffffffffffffL) != 0 || (uiB64 & 0x7FFF) == 0x7FFF && (uiB0 & 0x7fffffffffffffffL) != 0) {
            Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            leave(fp + 32);
            return 0;
        }
        return leave(fp + 32, uiA0 == uiB0 && (uiA64 == uiB64 || uiA0 == 0 && ((uiA64 | uiB64) & 0x7FFF) == 0) ? 1 : 0);
    }
}
