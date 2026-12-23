// ported from np2kai: sound/opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tagOpnaState
 */
public final class tagOpnaState {

    private tagOpnaState() {}

    public static final int SIZEOF = 532;

    /** u8 */
    public static final int addrl = 0;
    /** u8 */
    public static final int addrh = 1;
    /** u8 */
    public static final int data = 2;
    /** u8 */
    public static final int extend = 3;
    /** u16 */
    public static final int base = 4;
    /** u8 */
    public static final int adpcmmask = 6;
    /** u8 */
    public static final int cCaps = 7;
    /** u8 */
    public static final int status = 8;
    /** u8 */
    public static final int irq = 9;
    /** u8 */
    public static final int intr = 10;
    /** u8[8] */
    public static final int keyreg = 11;
    /** u8[512] */
    public static final int reg = 19;
}
