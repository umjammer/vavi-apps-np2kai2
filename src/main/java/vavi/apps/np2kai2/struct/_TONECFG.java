// ported from np2kai: sound/vermouth/midimod.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _TONECFG
 */
public final class _TONECFG {

    private _TONECFG() {}

    public static final int SIZEOF = 12;

    /** s8* */
    public static final int name = 0;
    /** s32 */
    public static final int amp = 4;
    /** u8 */
    public static final int flag = 8;
    /** u8 */
    public static final int pan = 9;
    /** u8 */
    public static final int note = 10;
}
