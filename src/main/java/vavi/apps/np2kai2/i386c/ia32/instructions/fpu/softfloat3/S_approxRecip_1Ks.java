// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/s_approxRecip_1Ks.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s_approxRecip_1Ks.c
 */
@SuppressWarnings("unused")
public final class S_approxRecip_1Ks {

    private S_approxRecip_1Ks() {}

    public static final int softfloat_approxRecip_1k0s = alloc(32, 4);
    public static final int softfloat_approxRecip_1k1s = alloc(32, 4);

    /** initial values of the static data */
    public static void init_() {
        init16(softfloat_approxRecip_1k0s, 0xFFC4, 0xF0BE, 0xE363, 0xD76F, 0xCCAD, 0xC2F0, 0xBA16, 0xB201, 0xAA97, 0xA3C6, 0x9D7A, 0x97A6, 0x923C, 0x8D32, 0x887E, 0x8417);
        init16(softfloat_approxRecip_1k1s, 0xF0F1, 0xD62C, 0xBFA1, 0xAC77, 0x9C0A, 0x8DDB, 0x8185, 0x76BA, 0x6D3B, 0x64D4, 0x5D5C, 0x56B1, 0x50B6, 0x4B55, 0x4679, 0x4211);
    }
}
