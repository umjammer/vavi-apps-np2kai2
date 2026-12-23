// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_approxRecip32_1.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_approxRecip32_1.c
 */
@SuppressWarnings("unused")
public final class S_approxRecip32_1 {

    private S_approxRecip32_1() {}

    public static int softfloat_approxRecip32_1(int a) {
        int index = 0;
        int eps = 0;
        int r0 = 0;
        int sigma0 = 0;
        int r = 0;
        int sqrSigma0 = 0;
        index = a >>> 27 & 0xF;
        eps = a >>> 11 & 0xffff;
        r0 = ldu16(S_approxRecip_1Ks.softfloat_approxRecip_1k0s + index * 2) - (ldu16(S_approxRecip_1Ks.softfloat_approxRecip_1k1s + index * 2) * eps >>> 20) & 0xffff;
        sigma0 = ~((int) ((long) r0 * (a & 0xffffffffL) >> 7));
        r = (int) ((r0 << 16 & 0xffffffffL) + ((long) r0 * (sigma0 & 0xffffffffL) >> 24));
        sqrSigma0 = (int) ((sigma0 & 0xffffffffL) * (sigma0 & 0xffffffffL) >>> 32);
        r = (int) ((r & 0xffffffffL) + ((r & 0xffffffffL) * (sqrSigma0 & 0xffffffffL) >>> 48));
        return r;
    }
}
