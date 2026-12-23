// ported from np2kai: io/gdc_pset.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _GDCPSET
 */
public final class _GDCPSET {

    private _GDCPSET() {}

    public static final int SIZEOF = 24;

    /** fn*[2] */
    public static final int func = 0;
    /** struct  */
    public static final int base = 8;
    /** u16 */
    public static final int pattern = 12;
    /** struct PAIR16 */
    public static final int update = 14;
    /** u16 */
    public static final int x = 16;
    /** u16 */
    public static final int y = 18;
    /** u32 */
    public static final int dots = 20;
}
