// ported from np2kai: nevent.h

package vavi.apps.np2kai2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * nevent.h
 */
@SuppressWarnings("unused")
public final class Nevent_h {

    private Nevent_h() {}

    public static final int NEVENT_MAXCLOCK = 4194304;
    public static final int NEVENT_FLAMES = 0;
    public static final int NEVENT_ITIMER = 1;
    public static final int NEVENT_BEEP = 2;
    public static final int NEVENT_RS232C = 3;
    public static final int NEVENT_MUSICGEN = 4;
    public static final int NEVENT_FMTIMERA = 5;
    public static final int NEVENT_FMTIMERB = 6;
    public static final int NEVENT_FMTIMER2A = 7;
    public static final int NEVENT_FMTIMER2B = 8;
    public static final int NEVENT_MOUSE = 13;
    public static final int NEVENT_KEYBOARD = 14;
    public static final int NEVENT_MIDIWAIT = 15;
    public static final int NEVENT_MIDIINT = 16;
    public static final int NEVENT_PICMASK = 17;
    public static final int NEVENT_S98TIMER = 18;
    public static final int NEVENT_CS4231 = 19;
    public static final int NEVENT_GDCSLAVE = 20;
    public static final int NEVENT_FDBIOSBUSY = 21;
    public static final int NEVENT_FDCINT = 22;
    public static final int NEVENT_PC9861CH1 = 23;
    public static final int NEVENT_PC9861CH2 = 24;
    public static final int NEVENT_86PCM = 25;
    public static final int NEVENT_SASIIO = 26;
    public static final int NEVENT_SCSIIO = 27;
    public static final int NEVENT_CDWAIT = 28;
    public static final int NEVENT_CT1741 = 29;
    public static final int NEVENT_FDCSTATE = 32;
    public static final int NEVENT_WABSNDOFF = 33;
    public static final int NEVENT_HRTIMER = 34;
    public static final int NEVENT_MAXEVENTS = 35;
    public static final int NEVENT_ENABLE = 1;
    public static final int NEVENT_SETEVENT = 2;
    public static final int NEVENT_WAIT = 4;
    public static final int NEVENT_RELATIVE = 0;
    public static final int NEVENT_ABSOLUTE = 1;
}
