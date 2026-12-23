// ported from np2kai: sound/opngen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _OPNGEN
 */
public final class _OPNGEN {

    private _OPNGEN() {}

    public static final int SIZEOF = 2076;

    /** u32 */
    public static final int playchannels = 0;
    /** u32 */
    public static final int playing = 4;
    /** s32 */
    public static final int feedback2 = 8;
    /** s32 */
    public static final int feedback3 = 12;
    /** s32 */
    public static final int feedback4 = 16;
    /** s32 */
    public static final int outdl = 20;
    /** s32 */
    public static final int outdc = 24;
    /** s32 */
    public static final int outdr = 28;
    /** s32 */
    public static final int calcremain = 32;
    /** struct OPNCH[6] */
    public static final int opnch = 36;
}
