// ported from np2kai: generic/cmver.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.vermouth.Midimod;
import vavi.apps.np2kai2.sound.vermouth.Midiout;
import vavi.apps.np2kai2.struct.CMVER;
import vavi.apps.np2kai2.struct._CMMIDI;
import vavi.apps.np2kai2.struct._COMFLAG;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._MIDICH;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cmver.c
 */
@SuppressWarnings("unused")
public final class Cmver {

    private Cmver() {}

    public static final int MIDI_EXCLUSIVE = 240;
    public static final int MIDI_TIMECODE = 241;
    public static final int MIDI_SONGPOS = 242;
    public static final int MIDI_SONGSELECT = 243;
    public static final int MIDI_CABLESELECT = 245;
    public static final int MIDI_TUNEREQUEST = 246;
    public static final int MIDI_EOX = 247;
    public static final int MIDI_TIMING = 248;
    public static final int MIDI_START = 250;
    public static final int MIDI_CONTINUE = 251;
    public static final int MIDI_STOP = 252;
    public static final int MIDI_ACTIVESENSE = 254;
    public static final int MIDI_SYSTEMRESET = 255;
    public static final int MIDI_BUFFER = 1024;
    public static final int MIDIIN_MAX = 4;
    public static final int MIDICTRL_READY = 0;
    public static final int MIDICTRL_2BYTES = 1;
    public static final int MIDICTRL_3BYTES = 2;
    public static final int MIDICTRL_EXCLUSIVE = 3;
    public static final int MIDICTRL_TIMECODE = 4;
    public static final int MIDICTRL_SYSTEM = 5;

    public static final int EXCV_GMRESET = alloc(6, 4);
    public static final int midictrltbl = alloc(18, 4);
    public static final int cmver = alloc(CMVER.SIZEOF, 4);
    public static final int midictrlindex = alloc(128, 4);

    public static final int fp_midigetstat = fn((Fn.I_I) Cmver::midigetstat);
    public static final int fp_midimsg = fn((Fn.I_III) Cmver::midimsg);
    public static final int fp_midiread = fn((Fn.I_II) Cmver::midiread);
    public static final int fp_midirelease = fn((Fn.V_I) Cmver::midirelease);
    public static final int fp_midiwrite = fn((Fn.I_II) Cmver::midiwrite);
    public static final int fp_vermouth_getpcm = fn((Fn.V_III) Cmver::vermouth_getpcm);

    /** initial values of the static data */
    public static void init_() {
        init8(EXCV_GMRESET, 0xf0, 0x7e, 0x7f, 0x09, 0x01, 0xf7);
        init8(midictrltbl,
                0, 1, 5, 7, 10, 11, 64, 65, 66, 67, 84, 91, 93, 94, 71, 72,
                73, 74);
    }

    public static void vermouth_getpcm(int hdl, int pcm, int count) {
        final int fp = enter(16);
        int ptr = 0;
        final int size_p = fp + 0;
        while (count != 0) {
            st32(size_p, count);
            ptr = Midiout.midiout_get(hdl, size_p);
            if (ptr == 0) {
                break;
            }
            count -= ld32(size_p);
            do {
                st32(pcm, ld32(pcm) + ld32(ptr));
                st32(pcm + 4, ld32(pcm + 4) + ld32(ptr + 4));
                ptr += 8;
                pcm += 8;
            } while (st32(size_p, ld32(size_p) - 1) != 0);
        }
        leave(fp + 16);
    }

    public static void midireset(int midi) {
        final int fp = enter(16);
        final int work = fp + 0;
        Midiout.midiout_longmsg(ld32(midi + _CMMIDI.midihdl), EXCV_GMRESET, 6);
        st8(work + 1, 0x7b);
        st8(work + 2, 0x00);
        for (st8(work, 0xb0); ldu8(work) < 0xc0; st8(work, ldu8(work) + 1 & 0xff)) {
            Sound.sound_sync();
            Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), ldu8(work) + (ldu8(work + 1) << 8) + (ldu8(work + 2) << 16));
        }
        leave(fp + 16);
    }

    public static void midisetparam(int midi) {
        int i = 0;
        int j = 0;
        int mch = 0;
        mch = midi + _CMMIDI.mch;
        Sound.sound_sync();
        for (i = 0; i < 16; i = i + 1 & 0xff, mch += _MIDICH.SIZEOF) {
            if (ldu8(mch + _MIDICH.press) != 0xff) {
                Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), (0 << 16) + (ldu8(mch + _MIDICH.press) << 8) + (0xa0 + i));
            }
            if (ldu16(mch + _MIDICH.bend) != 0xffff) {
                Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), (ldu16(mch + _MIDICH.bend) << 8) + 0xe0 + i);
            }
            for (j = 0; Integer.compareUnsigned(j, 18 / 1) < 0; j++) {
                if (ldu8(mch + _MIDICH.ctrl + (j + 1)) != 0xff) {
                    Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), (ldu8(mch + _MIDICH.ctrl + (j + 1)) << 16) + (ldu8(midictrltbl + j) << 8) + (0xb0 + i));
                }
            }
            if (ldu8(mch + _MIDICH.prog) != 0xff) {
                Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), (0 << 16) + (ldu8(mch + _MIDICH.prog) << 8) + (0xc0 + i));
            }
        }
    }

    public static int midiread(int self, int data) {
        return 0;
    }

    public static int midiwrite(int self, int data) {
        int midi = 0;
        int mch = 0;
        midi = self + 1 * _COMMNG.SIZEOF;
        switch (data) {
        case MIDI_TIMING:
        case MIDI_START:
        case MIDI_CONTINUE:
        case MIDI_STOP:
        case MIDI_ACTIVESENSE:
        case MIDI_SYSTEMRESET:
            return 1;
        }
        if (ld32(midi + _CMMIDI.midictrl) == MIDICTRL_READY) {
            if ((data & 0x80) != 0) {
                st32(midi + _CMMIDI.mpos, 0);
                switch (data & 0xf0) {
                case 0xc0:
                case 0xd0:
                    st32(midi + _CMMIDI.midictrl, MIDICTRL_2BYTES);
                    break;
                case 0x80:
                case 0x90:
                case 0xa0:
                case 0xb0:
                case 0xe0:
                    st32(midi + _CMMIDI.midictrl, MIDICTRL_3BYTES);
                    st8(midi + _CMMIDI.midilast, data);
                    break;
                default:
                    switch (data) {
                    case MIDI_EXCLUSIVE:
                        st32(midi + _CMMIDI.midictrl, MIDICTRL_EXCLUSIVE);
                        break;
                    case MIDI_TIMECODE:
                        st32(midi + _CMMIDI.midictrl, MIDICTRL_TIMECODE);
                        break;
                    case MIDI_SONGPOS:
                        st32(midi + _CMMIDI.midictrl, MIDICTRL_SYSTEM);
                        st32(midi + _CMMIDI.midisyscnt, 3);
                        break;
                    case MIDI_SONGSELECT:
                        st32(midi + _CMMIDI.midictrl, MIDICTRL_SYSTEM);
                        st32(midi + _CMMIDI.midisyscnt, 2);
                        break;
                    case MIDI_CABLESELECT:
                        st32(midi + _CMMIDI.midictrl, MIDICTRL_SYSTEM);
                        st32(midi + _CMMIDI.midisyscnt, 1);
                        break;
                        // case MIDI_TUNEREQUEST:
                        // case MIDI_EOX:
                    default:
                        return 1;
                    }
                    break;
                }
            } else {
                // Key-onのみな気がしたんだけど忘れた…
                // running status
                st8(midi + _CMMIDI.buffer, ldu8(midi + _CMMIDI.midilast));
                st32(midi + _CMMIDI.mpos, 1);
                st32(midi + _CMMIDI.midictrl, MIDICTRL_3BYTES);
            }
        }
        st8(midi + _CMMIDI.buffer + ld32(midi + _CMMIDI.mpos), data);
        st32(midi + _CMMIDI.mpos, ld32(midi + _CMMIDI.mpos) + 1);
        switch (ld32(midi + _CMMIDI.midictrl)) {
        case MIDICTRL_2BYTES:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI.mpos), 2) >= 0) {
                st8(midi + _CMMIDI.buffer + 1, ldu8(midi + _CMMIDI.buffer + 1) & 0x7f);
                mch = midi + _CMMIDI.mch + (ldu8(midi + _CMMIDI.buffer) & 0xf) * _MIDICH.SIZEOF;
                switch (ldu8(midi + _CMMIDI.buffer) & 0xf0) {
                case 0xa0:
                    st8(mch + _MIDICH.press, ldu8(midi + _CMMIDI.buffer + 1));
                    break;
                case 0xc0:
                    st8(mch + _MIDICH.prog, ldu8(midi + _CMMIDI.buffer + 1));
                    break;
                }
                Sound.sound_sync();
                Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), ldu8(midi + _CMMIDI.buffer) + (ldu8(midi + _CMMIDI.buffer + 1) << 8));
                st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
                return 2;
            }
            break;
        case MIDICTRL_3BYTES:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI.mpos), 3) >= 0) {
                st8(midi + _CMMIDI.buffer + 1, ldu8(midi + _CMMIDI.buffer + 1) & 0x7f);
                st8(midi + _CMMIDI.buffer + 2, ldu8(midi + _CMMIDI.buffer + 2) & 0x7f);
                mch = midi + _CMMIDI.mch + (ldu8(midi + _CMMIDI.buffer) & 0xf) * _MIDICH.SIZEOF;
                switch (ldu8(midi + _CMMIDI.buffer) & 0xf0) {
                case 0xb0:
                    if (ldu8(midi + _CMMIDI.buffer + 1) == 123) {
                        st8(mch + _MIDICH.press, 0);
                        st16(mch + _MIDICH.bend, 0x4000);
                        st8(mch + _MIDICH.ctrl + 2, 0);
                        // Modulation
                        st8(mch + _MIDICH.ctrl + 6, 127);
                        // Explession
                        st8(mch + _MIDICH.ctrl + 7, 0);
                        // Hold
                        st8(mch + _MIDICH.ctrl + 8, 0);
                        // Portament
                        st8(mch + _MIDICH.ctrl + 9, 0);
                        // Sostenute
                        st8(mch + _MIDICH.ctrl + 10, 0);
                    } else {
                        st8(mch + _MIDICH.ctrl + ldu8(midictrlindex + ldu8(midi + _CMMIDI.buffer + 1)), ldu8(midi + _CMMIDI.buffer + 2));
                    }
                    break;
                case 0xe0:
                    st16(mch + _MIDICH.bend, ldu8(midi + _CMMIDI.buffer + 1) | ldu8(midi + _CMMIDI.buffer + 1 + 1) << 8);
                    break;
                }
                Sound.sound_sync();
                Midiout.midiout_shortmsg(ld32(midi + _CMMIDI.midihdl), ldu8(midi + _CMMIDI.buffer) + (ldu8(midi + _CMMIDI.buffer + 1) << 8) + (ldu8(midi + _CMMIDI.buffer + 2) << 16));
                st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
                return 3;
            }
            break;
        case MIDICTRL_EXCLUSIVE:
            if (data == MIDI_EOX) {
                Midiout.midiout_longmsg(ld32(midi + _CMMIDI.midihdl), midi + _CMMIDI.buffer, ld32(midi + _CMMIDI.mpos));
                st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
                return ld32(midi + _CMMIDI.mpos);
            } else if (Integer.compareUnsigned(ld32(midi + _CMMIDI.mpos), MIDI_BUFFER) >= 0) {
                // おーばーふろー
                st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
            }
            break;
        case MIDICTRL_TIMECODE:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI.mpos), 2) >= 0) {
                if (data == 0x7e || data == 0x7f) {
                    // exclusiveと同じでいい筈…
                    st32(midi + _CMMIDI.midictrl, MIDICTRL_EXCLUSIVE);
                } else {
                    st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
                    return 2;
                }
            }
            break;
        case MIDICTRL_SYSTEM:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI.mpos), ld32(midi + _CMMIDI.midisyscnt)) >= 0) {
                st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
                return ld32(midi + _CMMIDI.midisyscnt);
            }
            break;
        }
        return 0;
    }

    public static int midigetstat(int self) {
        return 0x00;
    }

    public static int midimsg(int self, int msg, int param) {
        int midi = 0;
        int flag = 0;
        midi = self + 1 * _COMMNG.SIZEOF;
        switch (msg) {
        case Commng_h.COMMSG_MIDIRESET:
            midireset(midi);
            return 1;
        case Commng_h.COMMSG_SETFLAG:
            flag = param;
            if (flag != 0 && ld32(flag + _COMFLAG.size) == _COMFLAG.SIZEOF + 16 * _MIDICH.SIZEOF && ld32(flag + _COMFLAG.sig) == Commng_h.COMSIG_MIDI) {
                Libc.memcpy(midi + _CMMIDI.mch, flag + 1 * _COMFLAG.SIZEOF, 16 * _MIDICH.SIZEOF);
                midisetparam(midi);
                return 1;
            }
            break;
        case Commng_h.COMMSG_GETFLAG:
            flag = Libc.malloc(_COMFLAG.SIZEOF + 16 * _MIDICH.SIZEOF);
            if (flag != 0) {
                st32(flag + _COMFLAG.size, _COMFLAG.SIZEOF + 16 * _MIDICH.SIZEOF);
                st32(flag + _COMFLAG.sig, Commng_h.COMSIG_MIDI);
                st32(flag + _COMFLAG.ver, 0);
                st32(flag + _COMFLAG.param, 0);
                Libc.memcpy(flag + 1 * _COMFLAG.SIZEOF, midi + _CMMIDI.mch, 16 * _MIDICH.SIZEOF);
                return flag;
            }
            break;
        }
        return 0;
    }

    public static void midirelease(int self) {
        int midi = 0;
        midi = self + 1 * _COMMNG.SIZEOF;
        Midiout.midiout_destroy(ld32(midi + _CMMIDI.midihdl));
        Libc.free(self);
    }

    public static void cmvermouth_initialize() {
        int i = 0;
        Libc.memset(midictrlindex, 0, 128);
        for (i = 0; Integer.compareUnsigned(i, 18 / 1) < 0; i++) {
            st8(midictrlindex + ldu8(midictrltbl + i), i + 1 & 0xff);
        }
        st8(midictrlindex + 32, 1);
    }

    public static void cmvermouth_load(int rate) {
        int vermouth = 0;
        if (rate == 0) {
            return;
        }
        if (ld32(cmver + CMVER.rate) != rate) {
            Midimod.midimod_destroy(ld32(cmver + CMVER.vermouth));
            st32(cmver + CMVER.rate, rate);
            vermouth = Midimod.midimod_create(rate);
            st32(cmver + CMVER.vermouth, vermouth);
            Midimod.midimod_loadall(vermouth);
        }
    }

    public static void cmvermouth_unload() {
        Midimod.midimod_destroy(ld32(cmver + CMVER.vermouth));
        st32(cmver + CMVER.vermouth, 0);
        st32(cmver + CMVER.rate, 0);
    }

    public static int cmvermouth_create() {
        int midihdl = 0;
        int ret = 0;
        int midi = 0;
        L2: {
            L1: {
                if (ld32(cmver + CMVER.vermouth) == 0) {
                    break L2;
                }
                midihdl = Midiout.midiout_create(ld32(cmver + CMVER.vermouth), 512);
                if (midihdl == 0) {
                    break L2;
                }
                ret = Libc.malloc(_COMMNG.SIZEOF + _CMMIDI.SIZEOF);
                if (ret == 0) {
                    break L1;
                }
                st32(ret + _COMMNG.connect, Commng_h.COMCONNECT_MIDI);
                st32(ret + _COMMNG.read, fp_midiread);
                st32(ret + _COMMNG.write, fp_midiwrite);
                st32(ret + _COMMNG.getstat, fp_midigetstat);
                st32(ret + _COMMNG.msg, fp_midimsg);
                st32(ret + _COMMNG.release, fp_midirelease);
                midi = ret + 1 * _COMMNG.SIZEOF;
                Libc.memset(midi, 0, _CMMIDI.SIZEOF);
                st32(midi + _CMMIDI.midihdl, midihdl);
                Sound.sound_streamregist(midihdl, fp_vermouth_getpcm);
                st32(midi + _CMMIDI.midictrl, MIDICTRL_READY);
                // midi->midisyscnt = 0;
                // midi->mpos = 0;
                st8(midi + _CMMIDI.midilast, 0x80);
                Libc.memset(midi + _CMMIDI.mch, 0xff, 16 * _MIDICH.SIZEOF);
                return ret;
            }
            Midiout.midiout_destroy(midihdl);
        }
        return 0;
    }
}
