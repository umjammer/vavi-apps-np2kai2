// ported from np2kai: sound/psggen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PSGGEN
 */
public final class _PSGGEN {

    private _PSGGEN() {}

    public static final int SIZEOF = 92;

    /** struct PSGTONE[3] */
    public static final int tone = 0;
    /** struct PSGNOISE */
    public static final int noise = 48;
    /** struct PSGREG */
    public static final int reg = 60;
    /** u16 */
    public static final int envcnt = 76;
    /** u16 */
    public static final int envmax = 78;
    /** u8 */
    public static final int mixer = 80;
    /** u8 */
    public static final int envmode = 81;
    /** u8 */
    public static final int envvol = 82;
    /** s8 */
    public static final int envvolcnt = 83;
    /** s32 */
    public static final int evol = 84;
    /** u32 */
    public static final int puchicount = 88;
}
