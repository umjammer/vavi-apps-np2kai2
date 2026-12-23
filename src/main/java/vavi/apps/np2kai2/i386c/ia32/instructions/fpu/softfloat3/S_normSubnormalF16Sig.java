// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normSubnormalF16Sig.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp8_sig16;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normSubnormalF16Sig.c
 */
@SuppressWarnings("unused")
public final class S_normSubnormalF16Sig {

    private S_normSubnormalF16Sig() {}

    public static int softfloat_normSubnormalF16Sig(int sig, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int z = fp + 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros16(sig & 0xffff) - 5;
        st32(z + exp8_sig16.exp, 1 - shiftDist);
        st32(z + exp8_sig16.sig, sig << shiftDist);
        copy(ret_, z, exp8_sig16.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
