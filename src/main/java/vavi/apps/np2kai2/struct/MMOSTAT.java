// ported from np2kai: cbus/boardmo.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MMOSTAT
 */
public final class MMOSTAT {

    private MMOSTAT() {}

    public static final int SIZEOF = 80;

    /** s32 */
    public static final int irqflag = 0;
    /** s32 */
    public static final int playing = 4;
    /** s32 */
    public static final int stoppending = 8;
    /** s32 */
    public static final int current_reg = 12;
    /** s32[16] */
    public static final int reg = 16;
}
