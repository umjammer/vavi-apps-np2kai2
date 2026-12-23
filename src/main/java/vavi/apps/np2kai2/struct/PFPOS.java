// ported from np2kai: common/profile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PFPOS
 */
public final class PFPOS {

    private PFPOS() {}

    public static final int SIZEOF = 28;

    /** u32 */
    public static final int cchAppName = 0;
    /** u32 */
    public static final int cchKeyName = 4;
    /** u32 */
    public static final int nPos = 8;
    /** u32 */
    public static final int nSize = 12;
    /** u32 */
    public static final int apphit = 16;
    /** s8* */
    public static final int lpString = 20;
    /** u32 */
    public static final int cchString = 24;
}
