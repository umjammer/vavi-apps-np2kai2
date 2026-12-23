// ported from np2kai: sound/oplgen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPLSLOT
 */
public final class OPLSLOT {

    private OPLSLOT() {}

    public static final int SIZEOF = 68;

    /** s32 */
    public static final int totallevel = 0;
    /** s32 */
    public static final int totallevel2 = 4;
    /** s32 */
    public static final int decaylevel = 8;
    /** s32* */
    public static final int attack = 12;
    /** s32* */
    public static final int decay1 = 16;
    /** s32* */
    public static final int release = 20;
    /** s32 */
    public static final int freq_cnt = 24;
    /** s32 */
    public static final int freq_inc = 28;
    /** u8 */
    public static final int multiple = 32;
    /** u8 */
    public static final int mode = 33;
    /** u8 */
    public static final int keyscalelevel = 34;
    /** u8 */
    public static final int keyscalerate = 35;
    /** u8 */
    public static final int env_mode = 36;
    /** u8 */
    public static final int envratio = 37;
    /** s32 */
    public static final int env_cnt = 40;
    /** s32 */
    public static final int env_end = 44;
    /** s32 */
    public static final int env_inc = 48;
    /** s32 */
    public static final int env_inc_attack = 52;
    /** s32 */
    public static final int env_inc_decay1 = 56;
    /** s32 */
    public static final int env_inc_release = 60;
    /** s32* */
    public static final int sintable = 64;
}
