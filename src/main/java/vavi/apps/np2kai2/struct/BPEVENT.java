// ported from np2kai: sound/beep.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BPEVENT
 */
public final class BPEVENT {

    private BPEVENT() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int clock = 0;
    /** s32 */
    public static final int enable = 4;
}
