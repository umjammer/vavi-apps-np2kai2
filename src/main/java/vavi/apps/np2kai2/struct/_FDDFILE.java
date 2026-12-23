// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _FDDFILE
 */
public final class _FDDFILE {

    private _FDDFILE() {}

    public static final int SIZEOF = 324816;

    /** s8[4096] */
    public static final int fname = 0;
    /** u32 */
    public static final int ftype = 4096;
    /** s32 */
    public static final int ro = 4100;
    /** u8 */
    public static final int type = 4104;
    /** u8 */
    public static final int num = 4105;
    /** u8 */
    public static final int protect = 4106;
    /** struct fdinfo */
    public static final int inf = 4108;
    /** u8[20] */
    public static final int hash_sha1 = 324796;
}
