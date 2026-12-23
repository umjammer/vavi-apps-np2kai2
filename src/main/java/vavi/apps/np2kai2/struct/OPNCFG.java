// ported from np2kai: sound/opngencfg.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNCFG
 */
public final class OPNCFG {

    private OPNCFG() {}

    public static final int SIZEOF = 16416;

    /** s32 */
    public static final int calc1024 = 0;
    /** s32 */
    public static final int fmvol = 4;
    /** u32 */
    public static final int ratebit = 8;
    /** u32 */
    public static final int vr_en = 12;
    /** s32 */
    public static final int vr_l = 16;
    /** s32 */
    public static final int vr_r = 20;
    /** s32[1024] */
    public static final int sintable = 24;
    /** s32[1024] */
    public static final int envtable = 4120;
    /** s32[2049] */
    public static final int envcurve = 8216;
    /** u8 */
    public static final int usefmgen = 16412;
}
