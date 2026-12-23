// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_normSubnormalExtF80Sig.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.exp32_sig64;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_normSubnormalExtF80Sig.c
 */
@SuppressWarnings("unused")
public final class S_normSubnormalExtF80Sig {

    private S_normSubnormalExtF80Sig() {}

    public static int softfloat_normSubnormalExtF80Sig(long sig, int ret_) {
        final int fp = enter(16);
        int shiftDist = 0;
        final int z = fp + 0;
        shiftDist = Opts_GCC_h.softfloat_countLeadingZeros64(sig);
        st32(z + exp32_sig64.exp, -shiftDist);
        st64(z + exp32_sig64.sig, sig << shiftDist);
        copy(ret_, z, exp32_sig64.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
