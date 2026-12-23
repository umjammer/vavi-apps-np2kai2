// ported from np2kai: sound/psggen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PSGGENCFG
 */
public final class PSGGENCFG {

    private PSGGENCFG() {}

    public static final int SIZEOF = 140;

    /** s32[16] */
    public static final int volume = 0;
    /** s32[16] */
    public static final int voltbl = 64;
    /** u32 */
    public static final int rate = 128;
    /** u32 */
    public static final int base = 132;
    /** u16 */
    public static final int puchidec = 136;
}
