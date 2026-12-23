// ported from np2kai: sound/sound.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SOUNDCFG
 */
public final class SOUNDCFG {

    private SOUNDCFG() {}

    public static final int SIZEOF = 24;

    /** u32 */
    public static final int rate = 0;
    /** u32 */
    public static final int hzbase = 4;
    /** u32 */
    public static final int clockbase = 8;
    /** u32 */
    public static final int minclock = 12;
    /** u32 */
    public static final int lastclock = 16;
    /** u32 */
    public static final int writecount = 20;
}
