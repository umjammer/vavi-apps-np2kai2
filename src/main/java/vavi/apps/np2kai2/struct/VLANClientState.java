// ported from np2kai: network/lgy98dev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VLANClientState
 */
public final class VLANClientState {

    private VLANClientState() {}

    public static final int SIZEOF = 296;

    /** fn* */
    public static final int fd_read = 0;
    /** fn* */
    public static final int fd_can_read = 4;
    /** fn* */
    public static final int cleanup = 8;
    /** fn* */
    public static final int link_status_changed = 12;
    /** s32 */
    public static final int link_down = 16;
    /** void* */
    public static final int opaque = 20;
    /** struct VLANClientState* */
    public static final int next = 24;
    /** struct VLANState* */
    public static final int vlan = 28;
    /** s8* */
    public static final int model = 32;
    /** s8* */
    public static final int name = 36;
    /** s8[256] */
    public static final int info_str = 40;
}
