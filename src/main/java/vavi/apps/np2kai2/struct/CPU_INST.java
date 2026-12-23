// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CPU_INST
 */
public final class CPU_INST {

    private CPU_INST() {}

    public static final int SIZEOF = 8;

    /** u8 */
    public static final int op_32 = 0;
    /** u8 */
    public static final int as_32 = 1;
    /** u8 */
    public static final int rep_used = 2;
    /** u8 */
    public static final int seg_used = 3;
    /** u32 */
    public static final int seg_base = 4;
}
