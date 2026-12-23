// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_approxRecipSqrt_1Ks.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_approxRecipSqrt_1Ks.c
 */
@SuppressWarnings("unused")
public final class S_approxRecipSqrt_1Ks {

    private S_approxRecipSqrt_1Ks() {}

    public static final int softfloat_approxRecipSqrt_1k0s = alloc(32, 4);
    public static final int softfloat_approxRecipSqrt_1k1s = alloc(32, 4);

    /** initial values of the static data */
    public static void init_() {
        init16(softfloat_approxRecipSqrt_1k0s, 0xB4C9, 0xFFAB, 0xAA7D, 0xF11C, 0xA1C5, 0xE4C7, 0x9A43, 0xDA29, 0x93B5, 0xD0E5, 0x8DED, 0xC8B7, 0x88C6, 0xC16D, 0x8424, 0xBAE1);
        init16(softfloat_approxRecipSqrt_1k1s, 0xA5A5, 0xEA42, 0x8C21, 0xC62D, 0x788F, 0xAA7F, 0x6928, 0x94B6, 0x5CC7, 0x8335, 0x52A6, 0x74E2, 0x4A3E, 0x68FE, 0x432B, 0x5EFD);
    }
}
