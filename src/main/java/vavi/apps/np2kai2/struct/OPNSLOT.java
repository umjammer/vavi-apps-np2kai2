// ported from np2kai: sound/opngen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNSLOT
 */
public final class OPNSLOT {

    private OPNSLOT() {}

    public static final int SIZEOF = 72;

    /** s32* */
    public static final int detune1 = 0;
    /** s32 */
    public static final int totallevel = 4;
    /** s32 */
    public static final int decaylevel = 8;
    /** s32* */
    public static final int attack = 12;
    /** s32* */
    public static final int decay1 = 16;
    /** s32* */
    public static final int decay2 = 20;
    /** s32* */
    public static final int release = 24;
    /** s32 */
    public static final int freq_cnt = 28;
    /** s32 */
    public static final int freq_inc = 32;
    /** s32 */
    public static final int multiple = 36;
    /** u8 */
    public static final int keyscalerate = 40;
    /** u8 */
    public static final int env_mode = 41;
    /** u8 */
    public static final int envratio = 42;
    /** u8 */
    public static final int ssgeg1 = 43;
    /** s32 */
    public static final int env_cnt = 44;
    /** s32 */
    public static final int env_end = 48;
    /** s32 */
    public static final int env_inc = 52;
    /** s32 */
    public static final int env_inc_attack = 56;
    /** s32 */
    public static final int env_inc_decay1 = 60;
    /** s32 */
    public static final int env_inc_decay2 = 64;
    /** s32 */
    public static final int env_inc_release = 68;
}
