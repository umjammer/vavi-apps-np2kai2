// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_lt_quiet.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_lt_quiet;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_lt_quiet.c
 */
@SuppressWarnings("unused")
public final class ExtF80_lt_quiet {

    private ExtF80_lt_quiet() {}

    public static int extF80_lt_quiet(int a, int b) {
        final int fp = enter(32);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        final int uB = fp + 16;
        int uiB64 = 0;
        long uiB0 = 0;
        int signA = 0;
        int signB = 0;
        copy(uA + Anon_ExtF80_lt_quiet.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_lt_quiet.s + sw_extFloat80_t.signExp);
        uiA0 = ld64(uA + Anon_ExtF80_lt_quiet.s + sw_extFloat80_t.signif);
        copy(uB + Anon_ExtF80_lt_quiet.f, b, sw_extFloat80_t.SIZEOF);
        uiB64 = ldu16(uB + Anon_ExtF80_lt_quiet.s + sw_extFloat80_t.signExp);
        uiB0 = ld64(uB + Anon_ExtF80_lt_quiet.s + sw_extFloat80_t.signif);
        if ((uiA64 & 0x7FFF) == 0x7FFF && (uiA0 & 0x7fffffffffffffffL) != 0 || (uiB64 & 0x7FFF) == 0x7FFF && (uiB0 & 0x7fffffffffffffffL) != 0) {
            if ((uiA64 & 0x7FFF) == 0x7FFF && (uiA0 & 0x4000000000000000L) == 0 && (uiA0 & 0x3fffffffffffffffL) != 0 || (uiB64 & 0x7FFF) == 0x7FFF && (uiB0 & 0x4000000000000000L) == 0 && (uiB0 & 0x3fffffffffffffffL) != 0) {
                Softfloat_raiseFlags.softfloat_raiseFlags(Softfloat_h.softfloat_flag_invalid);
            }
            leave(fp + 32);
            return 0;
        }
        signA = (uiA64 & 0xffff) >> 15;
        signB = (uiB64 & 0xffff) >> 15;
        return leave(fp + 32, signA != signB ? (signA != 0 && ((long) ((uiA64 | uiB64) & 0x7FFF) | uiA0 | uiB0) != 0 ? 1 : 0) : (uiA64 != uiB64 || uiA0 != uiB0) && (signA ^ Primitives_h.softfloat_lt128(uiA64 & 0xffffffffL, uiA0, uiB64 & 0xffffffffL, uiB0)) != 0 ? 1 : 0);
    }
}
