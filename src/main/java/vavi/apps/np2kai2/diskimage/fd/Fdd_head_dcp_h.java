// ported from np2kai: diskimage/fd/fdd_head_dcp.h

package vavi.apps.np2kai2.diskimage.fd;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_head_dcp.h
 */
@SuppressWarnings("unused")
public final class Fdd_head_dcp_h {

    private Fdd_head_dcp_h() {}

    public static final int DCP_TRACKMAX = 160;
    public static final int DCP_HEADERSIZE = 162;
    public static final int DCP_DISK_2HD_08 = 1;
    public static final int DCP_DISK_2HD_15 = 2;
    public static final int DCP_DISK_2HQ_18 = 3;
    public static final int DCP_DISK_2DD_08 = 4;
    public static final int DCP_DISK_2DD_09 = 5;
    public static final int DCP_DISK_2HD_09 = 8;
    public static final int DCP_DISK_2HD_BAS = 17;
    public static final int DCP_DISK_2DD_BAS = 25;
    public static final int DCP_DISK_2HD_26 = 33;
}
