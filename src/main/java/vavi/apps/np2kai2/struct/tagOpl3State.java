// ported from np2kai: sound/opl3.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tagOpl3State
 */
public final class tagOpl3State {

    private tagOpl3State() {}

    public static final int SIZEOF = 516;

    /** u8 */
    public static final int addrl = 0;
    /** u8 */
    public static final int addrh = 1;
    /** u8 */
    public static final int data = 2;
    /** u8 */
    public static final int cCaps = 3;
    /** u8[512] */
    public static final int reg = 4;
}
