// ported from np2kai: sound/soundrom.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SBEMU_BUFFER_INFO
 */
public final class SBEMU_BUFFER_INFO {

    private SBEMU_BUFFER_INFO() {}

    public static final int SIZEOF = 6;

    /** u16 */
    public static final int seg = 0;
    /** u16 */
    public static final int start = 2;
    /** u16 */
    public static final int capacity = 4;
}
