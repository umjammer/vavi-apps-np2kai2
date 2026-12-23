// ported from np2kai: common/textfile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _TEXTFILE
 */
public final class _TEXTFILE {

    private _TEXTFILE() {}

    public static final int SIZEOF = 40;

    /** u8 */
    public static final int mode = 0;
    /** u8 */
    public static final int width = 1;
    /** struct FILE* */
    public static final int fh = 4;
    /** u64 */
    public static final int fpos = 8;
    /** u8* */
    public static final int buf = 16;
    /** u32 */
    public static final int bufsize = 20;
    /** u32 */
    public static final int bufpos = 24;
    /** u32 */
    public static final int bufrem = 28;
    /** fn* */
    public static final int readfn = 32;
}
