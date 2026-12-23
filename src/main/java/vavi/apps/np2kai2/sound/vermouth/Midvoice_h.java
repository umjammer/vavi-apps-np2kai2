// ported from np2kai: sound/vermouth/midvoice.h

package vavi.apps.np2kai2.sound.vermouth;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midvoice.h
 */
@SuppressWarnings("unused")
public final class Midvoice_h {

    private Midvoice_h() {}

    public static final int CHANNEL_MASK = 15;
    public static final int CHANNEL_RHYTHM = 16;
    public static final int CHANNEL_SUSTAIN = 32;
    public static final int CHANNEL_MONO = 64;
    public static final int VOICE_FREE = 0;
    public static final int VOICE_ON = 1;
    public static final int VOICE_SUSTAIN = 2;
    public static final int VOICE_OFF = 4;
    public static final int VOICE_REL = 8;
    public static final int VOICE_MIXNORMAL = 0;
    public static final int VOICE_MIXLEFT = 1;
    public static final int VOICE_MIXRIGHT = 2;
    public static final int VOICE_MIXCENTRE = 3;
    public static final int VOICE_MIXMASK = 3;
    public static final int VOICE_FIXPITCH = 4;
    public static final int GSRX0_PITCHBEND = 1;
    public static final int GSRX0_CHPRESSURE = 2;
    public static final int GSRX0_PROGRAMCHANGE = 4;
    public static final int GSRX0_CONTROLCHANGE = 8;
    public static final int GSRX0_POLYPRESSURE = 16;
    public static final int GSRX0_NOTEMESSAGE = 32;
    public static final int GSRX0_RPN = 64;
    public static final int GSRX0_NRPN = 128;
    public static final int GSRX1_MODULATION = 1;
    public static final int GSRX1_VOLUE = 2;
    public static final int GSRX1_PANPOT = 4;
    public static final int GSRX1_EXPRESSION = 8;
    public static final int GSRX1_HOLD1 = 16;
    public static final int GSRX1_PORTAMENTO = 32;
    public static final int GSRX1_SOSTENUTO = 64;
    public static final int GSRX1_SOFT = 128;
    public static final int GSRX2_BANKSELECT = 1;
    public static final int GSRX2_BANKSELECTLSB = 2;
}
