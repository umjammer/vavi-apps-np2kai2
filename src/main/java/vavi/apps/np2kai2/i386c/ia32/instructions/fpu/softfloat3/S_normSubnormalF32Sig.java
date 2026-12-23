// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normSubnormalF32Sig.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp16_sig32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normSubnormalF32Sig.c
 */
@SuppressWarnings("unused")
public final class S_normSubnormalF32Sig {

    private S_normSubnormalF32Sig() {}

    public static int softfloat_normSubnormalF32Sig(int sig, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int z = fp + 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros32(sig) - 8;
        st32(z + exp16_sig32.exp, 1 - shiftDist);
        st32(z + exp16_sig32.sig, sig << shiftDist);
        copy(ret_, z, exp16_sig32.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
