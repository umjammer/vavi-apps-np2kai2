// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FPU_STAT_S
 */
public final class FPU_STAT_S {

    private FPU_STAT_S() {}

    public static final int SIZEOF = 504;

    /** u8 */
    public static final int top = 0;
    /** u8 */
    public static final int pc = 1;
    /** u8 */
    public static final int rc = 2;
    /** u8[1] */
    public static final int dmy = 3;
    /** struct FP_REG[9] */
    public static final int reg = 8;
    /** u32[9] */
    public static final int tag = 152;
    /** u32 */
    public static final int round = 188;
    /** struct FP_INT_REG[9] */
    public static final int reserved_fpu1 = 192;
    /** u8[9] */
    public static final int reserved_fpu2 = 336;
    /** struct XMM_REG[9] */
    public static final int xmm_reg = 352;
    /** u8 */
    public static final int mmxenable = 496;
}
