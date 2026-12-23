// ported from np2kai: sdl/commng.h

package vavi.apps.np2kai2.sdl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * commng.h
 */
@SuppressWarnings("unused")
public final class Commng_h {

    private Commng_h() {}

    public static final int COMCREATE_SERIAL = 0;
    public static final int COMCREATE_PC9861K1 = 1;
    public static final int COMCREATE_PC9861K2 = 2;
    public static final int COMCREATE_PRINTER = 3;
    public static final int COMCREATE_MPU98II = 4;
    public static final int COMCREATE_SMPU98_A = 5;
    public static final int COMCREATE_SMPU98_B = 6;
    public static final int COMCREATE_NULL = 65535;
    public static final int COMCONNECT_OFF = 0;
    public static final int COMCONNECT_SERIAL = 1;
    public static final int COMCONNECT_MIDI = 2;
    public static final int COMCONNECT_PARALLEL = 3;
    public static final int COMMSG_MIDIRESET = 0;
    public static final int COMMSG_SETFLAG = 1;
    public static final int COMMSG_GETFLAG = 2;
    public static final int COMMSG_SETRSFLAG = 3;
    public static final int COMMSG_CHANGESPEED = 4;
    public static final int COMMSG_CHANGEMODE = 5;
    public static final int COMMSG_SETCOMMAND = 6;
    public static final int COMMSG_PURGE = 7;
    public static final int COMMSG_GETERROR = 8;
    public static final int COMMSG_CLRERROR = 9;
    public static final int COMMSG_REOPEN = 10;
    public static final int COMMSG_USER = 128;
    public static final int COMPORT_NONE = 0;
    public static final int COMPORT_COM1 = 1;
    public static final int COMPORT_COM2 = 2;
    public static final int COMPORT_COM3 = 3;
    public static final int COMPORT_COM4 = 4;
    public static final int COMPORT_MIDI = 5;
    public static final int COMSIG_COM1 = 827150147;
    public static final int COMSIG_COM2 = 843927363;
    public static final int COMSIG_COM3 = 860704579;
    public static final int COMSIG_COM4 = 877481795;
    public static final int COMSIG_MIDI = 1229211981;
    public static final int COMMSG_MIMPIDEFFILE = 128;
    public static final int COMMSG_MIMPIDEFEN = 129;
}
