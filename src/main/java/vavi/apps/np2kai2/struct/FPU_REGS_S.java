// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FPU_REGS_S
 */
public final class FPU_REGS_S {

    private FPU_REGS_S() {}

    public static final int SIZEOF = 24;

    /** u16 */
    public static final int control = 0;
    /** u16 */
    public static final int status = 2;
    /** u16 */
    public static final int op = 4;
    /** u16 */
    public static final int tag = 6;
    /** struct FPU_PTR */
    public static final int inst = 8;
    /** struct FPU_PTR */
    public static final int data = 16;
}
