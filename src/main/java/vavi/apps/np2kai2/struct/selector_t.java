// ported from np2kai: i386c/ia32/segments.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct selector_t
 */
public final class selector_t {

    private selector_t() {}

    public static final int SIZEOF = 36;

    /** u16 */
    public static final int selector = 0;
    /** u16 */
    public static final int idx = 2;
    /** u16 */
    public static final int rpl = 4;
    /** u8 */
    public static final int ldt = 6;
    /** u8 */
    public static final int pad = 7;
    /** u32 */
    public static final int addr = 8;
    /** struct descriptor_t */
    public static final int desc = 12;
}
