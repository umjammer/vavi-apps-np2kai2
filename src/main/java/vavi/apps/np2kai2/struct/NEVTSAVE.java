// ported from np2kai: statsave.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NEVTSAVE
 */
public final class NEVTSAVE {

    private NEVTSAVE() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int readyevents = 0;
    /** u32 */
    public static final int waitevents = 4;
}
