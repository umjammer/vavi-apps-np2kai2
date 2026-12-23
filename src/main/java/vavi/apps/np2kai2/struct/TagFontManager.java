// ported from np2kai: sdl/fontmng.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TagFontManager
 */
public final class TagFontManager {

    private TagFontManager() {}

    public static final int SIZEOF = 284;

    /** s32 */
    public static final int fontsize = 0;
    /** u32 */
    public static final int fonttype = 4;
    /** struct TTF_Font* */
    public static final int ttf_font = 8;
    /** s32 */
    public static final int ptsize = 12;
    /** s32 */
    public static final int fontalign = 16;
    /** u32 */
    public static final int caches = 20;
    /** u32 */
    public static final int cachehead = 24;
    /** struct FNTCTBL[64] */
    public static final int cache = 28;
}
