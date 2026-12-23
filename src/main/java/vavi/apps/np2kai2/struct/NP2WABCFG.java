// ported from np2kai: wab/wab.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2WABCFG
 */
public final class NP2WABCFG {

    private NP2WABCFG() {}

    public static final int SIZEOF = 28;

    /** s32 */
    public static final int posx = 0;
    /** s32 */
    public static final int posy = 4;
    /** s32 */
    public static final int multiwindow = 8;
    /** s32 */
    public static final int multithread = 12;
    /** s32 */
    public static final int halftone = 16;
    /** s32 */
    public static final int forcevga = 20;
    /** s32 */
    public static final int readonly = 24;
}
