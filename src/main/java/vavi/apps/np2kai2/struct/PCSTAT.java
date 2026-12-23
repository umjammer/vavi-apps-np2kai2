// ported from np2kai: pccore.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PCSTAT
 */
public final class PCSTAT {

    private PCSTAT() {}

    public static final int SIZEOF = 4;

    /** u8 */
    public static final int screenupdate = 0;
    /** u8 */
    public static final int screendispflag = 1;
    /** u8 */
    public static final int drawframe = 2;
    /** u8 */
    public static final int hardwarereset = 3;
}
