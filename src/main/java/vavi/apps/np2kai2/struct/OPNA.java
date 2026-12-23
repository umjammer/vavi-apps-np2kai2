// ported from np2kai: sound/opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct OPNA
 */
public final class OPNA {

    private OPNA() {}

    public static final int SIZEOF = 265104;

    /** struct tagOpnaState */
    public static final int s = 0;
    /** s32 */
    public static final int userdata = 532;
    /** struct _OPNGEN */
    public static final int opngen = 536;
    /** struct _PSGGEN */
    public static final int psg = 2612;
    /** struct _RHYTHM */
    public static final int rhythm = 2704;
    /** struct _ADPCM */
    public static final int adpcm = 2868;
    /** u8 */
    public static final int usefmgen = 265096;
    /** void* */
    public static final int fmgen = 265100;
}
