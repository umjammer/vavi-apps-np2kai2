// ported from np2kai: io/gdc_cmd.tbl

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GDCCMD
 */
public final class GDCCMD {

    private GDCCMD() {}

    public static final int SIZEOF = 4;

    /** u8 */
    public static final int pos = 0;
    /** u8 */
    public static final int outdatas = 1;
    /** u8 */
    public static final int indatas = 2;
    /** u8 */
    public static final int flag = 3;
}
