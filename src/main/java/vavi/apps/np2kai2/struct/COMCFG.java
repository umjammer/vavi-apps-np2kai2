// ported from np2kai: sdl/np2.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct COMCFG
 */
public final class COMCFG {

    private COMCFG() {}

    public static final int SIZEOF = 12360;

    /** u8 */
    public static final int direct = 0;
    /** u8 */
    public static final int port = 1;
    /** u8 */
    public static final int def_en = 2;
    /** u8 */
    public static final int param = 3;
    /** u32 */
    public static final int speed = 4;
    /** s8[4096] */
    public static final int mout = 8;
    /** s8[4096] */
    public static final int min = 4104;
    /** s8[64] */
    public static final int mdl = 8200;
    /** s8[4096] */
    public static final int def = 8264;
}
