// ported from np2kai: common/mimpidef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MIMPIDEF
 */
public final class MIMPIDEF {

    private MIMPIDEF() {}

    public static final int SIZEOF = 784;

    /** u8[16] */
    public static final int ch = 0;
    /** u8[128][3] */
    public static final int map = 16;
    /** u8[128][3] */
    public static final int bank = 400;
}
