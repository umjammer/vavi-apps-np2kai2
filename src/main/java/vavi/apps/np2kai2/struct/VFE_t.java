// ported from np2kai: vram/videofilter.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VFE_t
 */
public final class VFE_t {

    private VFE_t() {}

    public static final int SIZEOF = 32;

    /** struct VFE_Base_t */
    public static final int tBase = 0;
    /** struct VFE_NP_t */
    public static final int tNP = 0;
    /** struct VFE_DDown_t */
    public static final int tDDown = 0;
    /** struct VFE_Grey_t */
    public static final int tGrey = 0;
    /** struct VFE_Gamma_t */
    public static final int tGamma = 0;
    /** struct VFE_RotateH_t */
    public static final int tRotateH = 0;
    /** struct VFE_HSVSmooth_t */
    public static final int tHSVSmooth = 0;
    /** struct VFE_RGBSmooth_t */
    public static final int tRGBSmooth = 0;
    /** struct VFE_MaxParam_t */
    public static final int tMaxParam = 0;
}
