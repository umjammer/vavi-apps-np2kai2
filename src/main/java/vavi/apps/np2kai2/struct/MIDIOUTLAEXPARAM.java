// ported from np2kai: sound/vermouth/midiout.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MIDIOUTLAEXPARAM
 */
public final class MIDIOUTLAEXPARAM {

    private MIDIOUTLAEXPARAM() {}

    public static final int SIZEOF = 20;

    /** void* */
    public static final int userdata = 0;
    /** u32 */
    public static final int totaltones = 4;
    /** u32 */
    public static final int progress = 8;
    /** u32 */
    public static final int bank = 12;
    /** u32 */
    public static final int num = 16;
}
