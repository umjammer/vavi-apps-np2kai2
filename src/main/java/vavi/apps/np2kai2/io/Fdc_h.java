// ported from np2kai: io/fdc.h

package vavi.apps.np2kai2.io;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdc.h
 */
@SuppressWarnings("unused")
public final class Fdc_h {

    private Fdc_h() {}

    public static final int FDCEVENT_NEUTRAL = 0;
    public static final int FDCEVENT_CMDRECV = 1;
    public static final int FDCEVENT_DATSEND = 2;
    public static final int FDCEVENT_BUFRECV = 3;
    public static final int FDCEVENT_BUFSEND = 4;
    public static final int FDCEVENT_BUFSEND2 = 5;
    public static final int FDCEVENT_NEXTDATA = 6;
    public static final int FDCEVENT_BUSY = 7;
    public static final int LENGTH_GAP0 = 80;
    public static final int LENGTH_SYNC = 12;
    public static final int LENGTH_IM = 4;
    public static final int LENGTH_GAP1 = 50;
    public static final int LENGTH_IAM = 4;
    public static final int LENGTH_ID = 4;
    public static final int LENGTH_CRC = 2;
    public static final int LENGTH_GAP2 = 22;
    public static final int LENGTH_DAM = 4;
    public static final int LENGTH_PRIAMP = 146;
    public static final int LENGTH_SECTOR = 62;
    public static final int LENGTH_TRACK = 10600;
    public static final int FDCRLT_NR = 8;
    public static final int FDCRLT_EC = 16;
    public static final int FDCRLT_SE = 32;
    public static final int FDCRLT_IC0 = 64;
    public static final int FDCRLT_IC1 = 128;
    public static final int FDCRLT_MA = 256;
    public static final int FDCRLT_NW = 512;
    public static final int FDCRLT_ND = 1024;
    public static final int FDCRLT_OR = 4096;
    public static final int FDCRLT_DE = 8192;
    public static final int FDCRLT_EN = 32768;
    public static final int FDCRLT_MD = 65536;
    public static final int FDCRLT_BC = 131072;
    public static final int FDCRLT_SN = 262144;
    public static final int FDCRLT_SH = 524288;
    public static final int FDCRLT_NC = 1048576;
    public static final int FDCRLT_DD = 2097152;
    public static final int FDCRLT_CM = 4194304;
    public static final int FDCRLT_NT = 0;
    public static final int FDCRLT_AT = 64;
    public static final int FDCRLT_IC = 128;
    public static final int FDCRLT_AI = 192;
    public static final int FDCSTAT_CB = 16;
    public static final int FDCSTAT_NDM = 32;
    public static final int FDCSTAT_DIO = 64;
    public static final int FDCSTAT_RQM = 128;
}
