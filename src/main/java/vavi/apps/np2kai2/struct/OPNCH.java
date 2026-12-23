// ported from np2kai: sound/opngen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNCH
 */
public final class OPNCH {

    private OPNCH() {}

    public static final int SIZEOF = 340;

    /** struct OPNSLOT[4] */
    public static final int slot = 0;
    /** u8 */
    public static final int algorithm = 288;
    /** u8 */
    public static final int feedback = 289;
    /** u8 */
    public static final int playing = 290;
    /** u8 */
    public static final int outslot = 291;
    /** s32 */
    public static final int op1fb = 292;
    /** s32* */
    public static final int connect1 = 296;
    /** s32* */
    public static final int connect3 = 300;
    /** s32* */
    public static final int connect2 = 304;
    /** s32* */
    public static final int connect4 = 308;
    /** u32[4] */
    public static final int keynote = 312;
    /** u8[4] */
    public static final int keyfunc = 328;
    /** u8[4] */
    public static final int kcode = 332;
    /** u8 */
    public static final int pan = 336;
    /** u8 */
    public static final int extop = 337;
    /** u8 */
    public static final int stereo = 338;
    /** u8 */
    public static final int padding = 339;
}
