// ported from np2kai: statsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct STATPATH
 */
public final class STATPATH {

    private STATPATH() {}

    public static final int SIZEOF = 4112;

    /** s8[4096] */
    public static final int path = 0;
    /** u32 */
    public static final int ftype = 4096;
    /** s32 */
    public static final int readonly = 4100;
    /** struct DOSDATE */
    public static final int date = 4104;
    /** struct DOSTIME */
    public static final int time = 4108;
}
