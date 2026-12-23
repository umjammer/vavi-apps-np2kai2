// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct I386MSR_anon
 */
public final class I386MSR_anon {

    private I386MSR_anon() {}

    public static final int SIZEOF = 256;

    /** u64[32] */
    public static final int regs = 0;
    /** struct I386MSR_REG */
    public static final int reg = 0;
}
