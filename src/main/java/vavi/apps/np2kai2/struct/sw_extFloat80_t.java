// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/softfloat_types.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct sw_extFloat80_t
 */
public final class sw_extFloat80_t {

    private sw_extFloat80_t() {}

    public static final int SIZEOF = 16;

    /** u64 */
    public static final int signif = 0;
    /** u16 */
    public static final int signExp = 8;
}
