// ported from np2kai: sdl/commng.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _COMMNG
 */
public final class _COMMNG {

    private _COMMNG() {}

    public static final int SIZEOF = 48;

    /** u32 */
    public static final int connect = 0;
    /** fn* */
    public static final int read = 4;
    /** fn* */
    public static final int write = 8;
    /** fn* */
    public static final int writeretry = 12;
    /** fn* */
    public static final int beginblocktranster = 16;
    /** fn* */
    public static final int endblocktranster = 20;
    /** fn* */
    public static final int lastwritesuccess = 24;
    /** fn* */
    public static final int getstat = 28;
    /** fn* */
    public static final int msg = 32;
    /** fn* */
    public static final int release = 36;
    /** u8 */
    public static final int lastdata = 40;
    /** u8 */
    public static final int lastdatafail = 41;
    /** u32 */
    public static final int lastdatatime = 44;
}
