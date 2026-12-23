// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct I386STAT
 */
public final class I386STAT {

    private I386STAT() {}

    public static final int SIZEOF = 960;

    /** struct CPU_REGS */
    public static final int cpu_regs = 0;
    /** struct CPU_SYSREGS */
    public static final int cpu_sysregs = 124;
    /** struct CPU_STAT */
    public static final int cpu_stat = 168;
    /** struct CPU_INST */
    public static final int cpu_inst = 392;
    /** struct CPU_INST */
    public static final int cpu_inst_default = 400;
    /** struct FPU_REGS_S */
    public static final int fpu_regs = 408;
    /** struct FPU_STAT_S */
    public static final int fpu_stat = 432;
    /** u8 */
    public static final int cpu_type = 936;
    /** u8 */
    public static final int itfbank = 937;
    /** u16 */
    public static final int ram_d0 = 938;
    /** s32 */
    public static final int remainclock = 940;
    /** s32 */
    public static final int baseclock = 944;
    /** u32 */
    public static final int clock = 948;
    /** u64 */
    public static final int cpu_tsc = 952;
}
