// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_approxRecipSqrt32_1.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_approxRecipSqrt32_1.c
 */
@SuppressWarnings("unused")
public final class S_approxRecipSqrt32_1 {

    private S_approxRecipSqrt32_1() {}

    public static int softfloat_approxRecipSqrt32_1(int oddExpA, int a) {
        int index = 0;
        int eps = 0;
        int r0 = 0;
        int ESqrR0 = 0;
        int sigma0 = 0;
        int r = 0;
        int sqrSigma0 = 0;
        index = (a >>> 27 & 0xE) + oddExpA;
        eps = a >>> 12 & 0xffff;
        r0 = ldu16(S_approxRecipSqrt_1Ks.softfloat_approxRecipSqrt_1k0s + index * 2) - (ldu16(S_approxRecipSqrt_1Ks.softfloat_approxRecipSqrt_1k1s + index * 2) * eps >>> 20) & 0xffff;
        ESqrR0 = r0 * r0;
        if (oddExpA == 0) {
            ESqrR0 <<= 1;
        }
        sigma0 = ~((int) ((ESqrR0 & 0xffffffffL) * (a & 0xffffffffL) >>> 23));
        r = (int) ((r0 << 16 & 0xffffffffL) + ((long) r0 * (sigma0 & 0xffffffffL) >> 25));
        sqrSigma0 = (int) ((sigma0 & 0xffffffffL) * (sigma0 & 0xffffffffL) >>> 32);
        r = (int) ((r & 0xffffffffL) + (((r >>> 1) + (r >>> 3) - (r0 << 14) & 0xffffffffL) * (sqrSigma0 & 0xffffffffL) >>> 48));
        if ((r & 0x80000000) == 0) {
            r = 0x80000000;
        }
        return r;
    }
}
