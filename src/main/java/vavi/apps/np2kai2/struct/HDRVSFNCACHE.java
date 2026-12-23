// ported from np2kai: generic/hostdrvs.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVSFNCACHE
 */
public final class HDRVSFNCACHE {

    private HDRVSFNCACHE() {}

    public static final int SIZEOF = 4116;

    /** bool */
    public static final int valid = 0;
    /** u32 */
    public static final int age = 4;
    /** s8[4096] */
    public static final int szPath = 8;
    /** struct HDRVSFNENTRY* */
    public static final int pEntries = 4104;
    /** u32 */
    public static final int nEntries = 4108;
    /** void* */
    public static final int pNameChange = 4112;
}
