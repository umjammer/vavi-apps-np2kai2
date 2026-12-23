// ported from np2kai: io/dmac.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DMAPROC
 */
public final class DMAPROC {

    private DMAPROC() {}

    public static final int SIZEOF = 12;

    /** fn* */
    public static final int outproc = 0;
    /** fn* */
    public static final int inproc = 4;
    /** fn* */
    public static final int extproc = 8;
}
