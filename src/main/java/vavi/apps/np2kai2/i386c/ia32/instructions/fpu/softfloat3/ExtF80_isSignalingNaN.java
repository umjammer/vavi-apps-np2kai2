// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_isSignalingNaN.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_isSignalingNaN;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_isSignalingNaN.c
 */
@SuppressWarnings("unused")
public final class ExtF80_isSignalingNaN {

    private ExtF80_isSignalingNaN() {}

    public static int extF80_isSignalingNaN(int a) {
        final int fp = enter(16);
        final int uA = fp + 0;
        copy(uA + Anon_ExtF80_isSignalingNaN.f, a, sw_extFloat80_t.SIZEOF);
        return leave(fp + 16, (ldu16(uA + Anon_ExtF80_isSignalingNaN.s + sw_extFloat80_t.signExp) & 0x7FFF) == 0x7FFF && (ld64(uA + Anon_ExtF80_isSignalingNaN.s + sw_extFloat80_t.signif) & 0x4000000000000000L) == 0 && (ld64(uA + Anon_ExtF80_isSignalingNaN.s + sw_extFloat80_t.signif) & 0x3fffffffffffffffL) != 0 ? 1 : 0);
    }
}
