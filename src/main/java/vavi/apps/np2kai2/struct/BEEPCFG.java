// ported from np2kai: sound/beep.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BEEPCFG
 */
public final class BEEPCFG {

    private BEEPCFG() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int rate = 0;
    /** u32 */
    public static final int vol = 4;
    /** u32 */
    public static final int __puchibase = 8;
    /** u32 */
    public static final int samplebase = 12;
}
