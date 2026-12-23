// ported from np2kai: generic/cmjasts.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CMJAST
 */
public final class _CMJAST {

    private _CMJAST() {}

    public static final int SIZEOF = 4108;

    /** s32 */
    public static final int pcm = 0;
    /** s32 */
    public static final int lastpcm = 4;
    /** u32 */
    public static final int events = 8;
    /** struct JSEVT[512] */
    public static final int event = 12;
}
