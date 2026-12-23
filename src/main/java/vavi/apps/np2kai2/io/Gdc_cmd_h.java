// ported from np2kai: io/gdc_cmd.h

package vavi.apps.np2kai2.io;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gdc_cmd.h
 */
@SuppressWarnings("unused")
public final class Gdc_cmd_h {

    private Gdc_cmd_h() {}

    public static final int CMD_RESET = 0;
    public static final int CMD_SYNC_ON = 15;
    public static final int CMD_SYNC_OFF = 14;
    public static final int CMD_MASTER = 111;
    public static final int CMD_SLAVE = 110;
    public static final int CMD_START_ = 107;
    public static final int CMD_START = 13;
    public static final int CMD_STOP_ = 5;
    public static final int CMD_STOP = 12;
    public static final int CMD_ZOOM = 6;
    public static final int CMD_SCROLL = 112;
    public static final int CMD_CSRW = 73;
    public static final int CMD_CSRFORM = 75;
    public static final int CMD_PITCH = 71;
    public static final int CMD_LPEN = 192;
    public static final int CMD_VECTW = 76;
    public static final int CMD_VECTE = 108;
    public static final int CMD_TEXTW = 120;
    public static final int CMD_TEXTE = 104;
    public static final int CMD_CSRR = 224;
    public static final int CMD_MASK = 74;
    public static final int CMD_WRITE = 32;
    public static final int CMD_READ = 160;
    public static final int GDC_SYNC = 0;
    public static final int GDC_ZOOM = 8;
    public static final int GDC_CSRFORM = 9;
    public static final int GDC_SCROLL = 12;
    public static final int GDC_TEXTW = 20;
    public static final int GDC_PITCH = 28;
    public static final int GDC_LPEN = 29;
    public static final int GDC_VECTW = 32;
    public static final int GDC_CSRW = 43;
    public static final int GDC_MASK = 46;
    public static final int GDC_CSRR = 48;
    public static final int GDC_WRITE = 53;
    public static final int GDC_CODE = 54;
    public static final int GDC_TERMDATA = 56;
}
