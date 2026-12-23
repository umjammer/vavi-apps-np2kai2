// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CPU_REGS
 */
public final class CPU_REGS {

    private CPU_REGS() {}

    public static final int SIZEOF = 124;

    /** struct REG32[8] */
    public static final int reg = 0;
    /** u16[6] */
    public static final int sreg = 32;
    /** struct REG32 */
    public static final int eflags = 44;
    /** struct REG32 */
    public static final int eip = 48;
    /** struct REG32 */
    public static final int prev_eip = 52;
    /** struct REG32 */
    public static final int prev_esp = 56;
    /** u32[8] */
    public static final int tr = 60;
    /** u32[8] */
    public static final int dr = 92;
}
