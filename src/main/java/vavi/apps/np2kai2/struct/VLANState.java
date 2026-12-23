// ported from np2kai: network/lgy98dev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VLANState
 */
public final class VLANState {

    private VLANState() {}

    public static final int SIZEOF = 20;

    /** s32 */
    public static final int id = 0;
    /** struct VLANClientState* */
    public static final int first_client = 4;
    /** struct VLANState* */
    public static final int next = 8;
    /** u32 */
    public static final int nb_guest_devs = 12;
    /** u32 */
    public static final int nb_host_devs = 16;
}
