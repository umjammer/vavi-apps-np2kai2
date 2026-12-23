// ported from np2kai: cbus/scsiio.tbl

package vavi.apps.np2kai2.cbus;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scsiio.tbl
 */
@SuppressWarnings("unused")
public final class Scsiio_tbl {

    private Scsiio_tbl() {}

    public static final int SCSICTR_OWNID = 0;
    public static final int SCSICTR_CONTROL = 1;
    public static final int SCSICTR_TIMEOUT = 2;
    public static final int SCSICTR_SECTORS = 3;
    public static final int SCSICTR_HEADS = 4;
    public static final int SCSICTR_CYLINDERS = 5;
    public static final int SCSICTR_LOGICALADRS = 7;
    public static final int SCSICTR_SECTOR = 11;
    public static final int SCSICTR_HEAD = 12;
    public static final int SCSICTR_CYLINDER = 13;
    public static final int SCSICTR_TARGETLUN = 15;
    public static final int SCSICTR_CMDPHASE = 16;
    public static final int SCSICTR_SYNCTRANS = 17;
    public static final int SCSICTR_TRANSCNT = 18;
    public static final int SCSICTR_DSTID = 21;
    public static final int SCSICTR_SRCID = 22;
    public static final int SCSICTR_STATUS = 23;
    public static final int SCSICTR_CMD = 24;
    public static final int SCSICTR_DATA = 25;
    public static final int SCSICTR_MEMBANK = 48;
    public static final int SCSICTR_MEMWND = 49;
    public static final int SCSICTR_RESENT = 51;
    public static final int SCSICTR_CDB = 3;
    public static final int SCSICMD_RESET = 0;
    public static final int SCSICMD_ABORT = 1;
    public static final int SCSICMD_ASSERT = 2;
    public static final int SCSICMD_NEGATE = 3;
    public static final int SCSICMD_DISCONNECT = 4;
    public static final int SCSICMD_RESEL = 5;
    public static final int SCSICMD_SEL_ATN = 6;
    public static final int SCSICMD_SEL = 7;
    public static final int SCSICMD_SEL_ATNTR = 8;
    public static final int SCSICMD_SEL_TR = 9;
    public static final int SCSICMD_RESEL_RECV = 10;
    public static final int SCSICMD_RESEL_SEND = 11;
    public static final int SCSICMD_WAIT = 12;
    public static final int SCSICMD_RECV_CMD = 16;
    public static final int SCSICMD_RECV_DATA = 17;
    public static final int SCSICMD_RECV_MSG = 18;
    public static final int SCSICMD_RECV_INFO = 19;
    public static final int SCSICMD_SEND_CMD = 20;
    public static final int SCSICMD_SEND_DATA = 21;
    public static final int SCSICMD_SEND_MSG = 22;
    public static final int SCSICMD_SEND_INFO = 23;
    public static final int SCSICMD_TRANS_ADDR = 24;
    public static final int SCSICMD_TRANS_INFO = 32;
    public static final int SCSICMD_TRANS_PAD = 33;
    public static final int SCSISTAT_RESET = 0;
    public static final int SCSISTAT_SUCCESS = 16;
    public static final int SCSISTAT_ABORT = 32;
    public static final int SCSISTAT_ERROR = 64;
    public static final int SCSISTAT_REQSERV = 128;
    public static final int SCSIPH_DATAOUT = 24;
    public static final int SCSIPH_DATAIN = 25;
    public static final int SCSIPH_COMMAND = 26;
    public static final int SCSIPH_STATUS = 27;
    public static final int SCSIPH_INFOOUT = 28;
    public static final int SCSIPH_INFOIN = 29;
    public static final int SCSIPH_MSGOUT = 30;
    public static final int SCSIPH_MSGIN = 31;
}
