// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normSubnormalF128Sig.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normSubnormalF128Sig.c
 */
@SuppressWarnings("unused")
public final class S_normSubnormalF128Sig {

    private S_normSubnormalF128Sig() {}

    public static int softfloat_normSubnormalF128Sig(long sig64, long sig0, int ret_) {
        final int fp = enter(48);
        int shiftDist = 0;
        final int z = fp + 0;
        if (sig64 == 0) {
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig0) - 15;
            st32(z + exp32_sig128.exp, -63 - shiftDist);
            if (shiftDist < 0) {
                st64(z + exp32_sig128.sig + uint128.v64, sig0 >>> -shiftDist);
                st64(z + exp32_sig128.sig + uint128.v0, sig0 << (shiftDist & 63));
            } else {
                st64(z + exp32_sig128.sig + uint128.v64, sig0 << shiftDist);
                st64(z + exp32_sig128.sig + uint128.v0, 0L);
            }
        } else {
            shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig64) - 15;
            st32(z + exp32_sig128.exp, 1 - shiftDist);
            copy(z + exp32_sig128.sig, Primitives_h.softfloat_shortShiftLeft128(sig64, sig0, shiftDist, fp + 24), uint128.SIZEOF);
        }
        copy(ret_, z, exp32_sig128.SIZEOF);
        leave(fp + 48);
        return ret_;
    }
}
