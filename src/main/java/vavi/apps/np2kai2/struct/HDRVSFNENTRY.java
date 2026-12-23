// ported from np2kai: generic/hostdrvs.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HDRVSFNENTRY
 */
public final class HDRVSFNENTRY {

    private HDRVSFNENTRY() {}

    public static final int SIZEOF = 4200;

    /** struct HDRVFILE */
    public static final int file = 0;
    /** s8[4096] */
    public static final int szFilename = 32;
    /** s8[64] */
    public static final int szShortFilename = 4128;
    /** u32 */
    public static final int nOrder = 4192;
    /** bool */
    public static final int bAssigned = 4196;
}
