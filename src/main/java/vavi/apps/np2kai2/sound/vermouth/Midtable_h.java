// ported from np2kai: sound/vermouth/midtable.h

package vavi.apps.np2kai2.sound.vermouth;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midtable.h
 */
@SuppressWarnings("unused")
public final class Midtable_h {

    private Midtable_h() {}

    public static final int MIDI_NOTE_OFF = 128;
    public static final int MIDI_NOTE_ON = 144;
    public static final int MIDI_KEYPRESS = 160;
    public static final int MIDI_CTRLCHANGE = 176;
    public static final int MIDI_PROGCHANGE = 192;
    public static final int MIDI_CHPRESS = 208;
    public static final int MIDI_PITCHBEND = 224;
    public static final int CTRL_PGBANK = 0;
    public static final int CTRL_MODULAT = 1;
    public static final int CTRL_PORTA_T = 5;
    public static final int CTRL_DATA_M = 6;
    public static final int CTRL_VOLUME = 7;
    public static final int CTRL_PANPOT = 10;
    public static final int CTRL_EXPRESS = 11;
    public static final int CTRL_PGBANKH = 32;
    public static final int CTRL_DATA_L = 38;
    public static final int CTRL_PEDAL = 64;
    public static final int CTRL_PORTAM = 65;
    public static final int CTRL_SOSTEN = 66;
    public static final int CTRL_SOFT = 67;
    public static final int CTRL_LEGART = 84;
    public static final int CTRL_REVERB = 91;
    public static final int CTRL_CHORUS = 93;
    public static final int CTRL_NRPN_L = 98;
    public static final int CTRL_NRPN_M = 99;
    public static final int CTRL_RPN_L = 100;
    public static final int CTRL_RPN_M = 101;
    public static final int CTRL_SOUNDOFF = 120;
    public static final int CTRL_RESETCTRL = 121;
    public static final int CTRL_LOCALCTRL = 122;
    public static final int CTRL_NOTEOFF = 123;
    public static final int CTRL_OMNIOFF = 124;
    public static final int CTRL_OMNION = 125;
    public static final int CTRL_MONOON = 126;
    public static final int CTRL_POLYON = 127;
}
