// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct I386MSR_REG
 */
public final class I386MSR_REG {

    private I386MSR_REG() {}

    public static final int SIZEOF = 24;

    /** u64 */
    public static final int ia32_sysenter_cs = 0;
    /** u64 */
    public static final int ia32_sysenter_esp = 8;
    /** u64 */
    public static final int ia32_sysenter_eip = 16;
}
