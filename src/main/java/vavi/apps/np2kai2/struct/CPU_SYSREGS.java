// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CPU_SYSREGS
 */
public final class CPU_SYSREGS {

    private CPU_SYSREGS() {}

    public static final int SIZEOF = 44;

    /** u16 */
    public static final int gdtr_limit = 0;
    /** u16 */
    public static final int pad0 = 2;
    /** u32 */
    public static final int gdtr_base = 4;
    /** u16 */
    public static final int idtr_limit = 8;
    /** u16 */
    public static final int pad1 = 10;
    /** u32 */
    public static final int idtr_base = 12;
    /** u16 */
    public static final int ldtr = 16;
    /** u16 */
    public static final int tr = 18;
    /** u32 */
    public static final int cr0 = 20;
    /** u32 */
    public static final int cr1 = 24;
    /** u32 */
    public static final int cr2 = 28;
    /** u32 */
    public static final int cr3 = 32;
    /** u32 */
    public static final int cr4 = 36;
    /** u32 */
    public static final int mxcsr = 40;
}
