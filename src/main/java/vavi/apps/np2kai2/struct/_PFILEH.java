// ported from np2kai: common/profile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PFILEH
 */
public final class _PFILEH {

    private _PFILEH() {}

    public static final int SIZEOF = 4120;

    /** s8* */
    public static final int lpBuffer = 0;
    /** u32 */
    public static final int cchBuffer = 4;
    /** u32 */
    public static final int nSize = 8;
    /** u8[4] */
    public static final int szHeader = 12;
    /** u32 */
    public static final int cbHeader = 16;
    /** u32 */
    public static final int nFlags = 20;
    /** s8[4096] */
    public static final int szPath = 24;
}
