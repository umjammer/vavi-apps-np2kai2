// ported from np2kai: sound/oplgencfg.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPLCFG
 */
public final class OPLCFG {

    private OPLCFG() {}

    public static final int SIZEOF = 45072;

    /** s32 */
    public static final int fmvol = 0;
    /** u32 */
    public static final int rate = 4;
    /** u32 */
    public static final int ratebit = 8;
    /** s32[1024][8] */
    public static final int sintable = 12;
    /** s32[1024] */
    public static final int envtable = 32780;
    /** s32[2049] */
    public static final int envcurve = 36876;
}
