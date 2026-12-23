// ported from np2kai: sdl/dosio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FLINFO
 */
public final class FLINFO {

    private FLINFO() {}

    public static final int SIZEOF = 4180;

    /** u32 */
    public static final int caps = 0;
    /** u32 */
    public static final int size = 4;
    /** u32 */
    public static final int attr = 8;
    /** struct DOSDATE */
    public static final int date = 12;
    /** struct DOSTIME */
    public static final int time = 16;
    /** s8[4096] */
    public static final int path = 19;
    /** s8[64] */
    public static final int shortpath = 4115;
}
