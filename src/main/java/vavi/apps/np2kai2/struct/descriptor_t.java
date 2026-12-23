// ported from np2kai: i386c/ia32/segments.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct descriptor_t
 */
public final class descriptor_t {

    private descriptor_t() {}

    public static final int SIZEOF = 24;

    /** struct  */
    public static final int u = 0;
    /** u8 */
    public static final int valid = 16;
    /** u8 */
    public static final int p = 17;
    /** u8 */
    public static final int type = 18;
    /** u8 */
    public static final int dpl = 19;
    /** u8 */
    public static final int rpl = 20;
    /** u8 */
    public static final int s = 21;
    /** u8 */
    public static final int d = 22;
    /** u8 */
    public static final int flag = 23;
}
