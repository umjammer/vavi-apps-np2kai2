// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FPU_PTR
 */
public final class FPU_PTR {

    private FPU_PTR() {}

    public static final int SIZEOF = 8;

    /** u16 */
    public static final int seg = 0;
    /** u16 */
    public static final int pad = 2;
    /** u32 */
    public static final int offset = 4;
}
