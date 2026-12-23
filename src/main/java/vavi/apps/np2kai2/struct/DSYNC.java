// ported from np2kai: vram/dispsync.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DSYNC
 */
public final class DSYNC {

    private DSYNC() {}

    public static final int SIZEOF = 44;

    /** u32 */
    public static final int text_vbp = 0;
    /** u32 */
    public static final int textymax = 4;
    /** u32 */
    public static final int grph_vbp = 8;
    /** u32 */
    public static final int grphymax = 12;
    /** u32 */
    public static final int scrnxpos = 16;
    /** u32 */
    public static final int scrnxmax = 20;
    /** u32 */
    public static final int scrnxextend = 24;
    /** u32 */
    public static final int scrnymax = 28;
    /** u32 */
    public static final int textvad = 32;
    /** u32 */
    public static final int grphvad = 36;
    /** u32 */
    public static final int gdcwovrg = 40;
}
