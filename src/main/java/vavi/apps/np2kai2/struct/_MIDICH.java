// ported from np2kai: sdl/cmmidi.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _MIDICH
 */
public final class _MIDICH {

    private _MIDICH() {}

    public static final int SIZEOF = 32;

    /** u8 */
    public static final int prog = 0;
    /** u8 */
    public static final int press = 1;
    /** u16 */
    public static final int bend = 2;
    /** u8[28] */
    public static final int ctrl = 4;
}
