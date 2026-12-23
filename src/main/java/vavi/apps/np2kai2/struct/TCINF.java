// ported from np2kai: codecnv/textcnv.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TCINF
 */
public final class TCINF {

    private TCINF() {}

    public static final int SIZEOF = 12;

    /** u8 */
    public static final int caps = 0;
    /** u8 */
    public static final int xendian = 1;
    /** u8 */
    public static final int width = 2;
    /** u8 */
    public static final int hdrsize = 3;
    /** fn* */
    public static final int tooem = 4;
    /** fn* */
    public static final int fromoem = 8;
}
