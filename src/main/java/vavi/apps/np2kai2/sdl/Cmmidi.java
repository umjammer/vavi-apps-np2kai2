// ported from np2kai: sdl/cmmidi.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Mimpidef_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.vermouth.Midiout;
import vavi.apps.np2kai2.struct.MIMPIDEF;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct._CMMIDI_2;
import vavi.apps.np2kai2.struct._COMFLAG;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._MIDICH;
import vavi.apps.np2kai2.struct.timeval;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cmmidi.c
 */
@SuppressWarnings("unused")
public final class Cmmidi {

    private Cmmidi() {}

    public static final int MIDI_EXCLUSIVE = 240;
    public static final int MIDI_TIMECODE = 241;
    public static final int MIDI_SONGPOS = 242;
    public static final int MIDI_SONGSELECT = 243;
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
    public static final int CMMIDI_MIDIOUT = 1;
    public static final int CMMIDI_MIDIIN = 2;
    public static final int CMMIDI_MIDIINSTART = 4;
    public static final int CMMIDI_VERMOUTH = 8;
    public static final int MIDICTRL_READY = 0;
    public static final int MIDICTRL_2BYTES = 1;
    public static final int MIDICTRL_3BYTES = 2;
    public static final int MIDICTRL_EXCLUSIVE = 3;
    public static final int MIDICTRL_TIMECODE = 4;
    public static final int MIDICTRL_SYSTEM = 5;

    public static final int cmmidi_vermouth = alloc(9, 4);
    public static final int cmmidi_midiout_device = alloc(16, 4);
    public static final int cmmidi_midiin_device = alloc(15, 4);
    public static final int cmmidi_mdlname = alloc(48, 4);
    public static final int EXCV_MTRESET = alloc(3, 4);
    public static final int EXCV_GMRESET = alloc(6, 4);
    public static final int EXCV_GSRESET = alloc(11, 4);
    public static final int EXCV_XGRESET = alloc(9, 4);
    public static final int EXCV_GMVOLUME = alloc(8, 4);
    public static final int midictrltbl = alloc(18, 4);
    public static final int midictrlindex = alloc(128, 4);

    public static final int fp_midigetstat = fn((Fn.I_I) Cmmidi::midigetstat);
    public static final int fp_midimsg = fn((Fn.I_III) Cmmidi::midimsg);
    public static final int fp_midiout_device = fn((Fn.V_III) Cmmidi::midiout_device);
    public static final int fp_midiout_none = fn((Fn.V_III) Cmmidi::midiout_none);
    public static final int fp_midiout_vermouth = fn((Fn.V_III) Cmmidi::midiout_vermouth);
    public static final int fp_midiread = fn((Fn.I_II) Cmmidi::midiread);
    public static final int fp_midirelease = fn((Fn.V_I) Cmmidi::midirelease);
    public static final int fp_midiwrite = fn((Fn.I_II) Cmmidi::midiwrite);
    public static final int fp_vermouth_getpcm = fn((Fn.V_III) Cmmidi::vermouth_getpcm);

    static final int s_0 = cstr("MT-32");
    static final int s_1 = cstr("CM-32L");
    static final int s_2 = cstr("CM-64");
    static final int s_3 = cstr("CM-300");
    static final int s_4 = cstr("CM-500(LA)");
    static final int s_5 = cstr("CM-500(GS)");
    static final int s_6 = cstr("SC-55");
    static final int s_7 = cstr("SC-88");
    static final int s_8 = cstr("LA");
    static final int s_9 = cstr("GM");
    static final int s_10 = cstr("GS");
    static final int s_11 = cstr("XG");
    static final int s_12 = cstr("getmidiout");
    static final int s_13 = cstr("getmidiin");

    /** initial values of the static data */
    public static void init_() {
        stz(cmmidi_vermouth, "VERMOUTH");
        stz(cmmidi_midiout_device, "MIDI-OUT device");
        stz(cmmidi_midiin_device, "MIDI-IN device");
        init32(cmmidi_mdlname, s_0, s_1, s_2, s_3, s_4, s_5, s_6, s_7, s_8, s_9, s_10, s_11);
        init8(EXCV_MTRESET, 0xfe, 0xfe, 0xfe);
        init8(EXCV_GMRESET, 0xf0, 0x7e, 0x7f, 0x09, 0x01, 0xf7);
        init8(EXCV_GSRESET, 0xf0, 0x41, 0x10, 0x42, 0x12, 0x40, 0x00, 0x7f, 0x00, 0x41, 0xf7);
        init8(EXCV_XGRESET, 0xf0, 0x43, 0x10, 0x4c, 0x00, 0x00, 0x7e, 0x00, 0xf7);
        init8(EXCV_GMVOLUME, 0xf0, 0x7f, 0x7f, 0x04, 0x01, 0x00, 0x00, 0xf7);
        init8(midictrltbl,
                0, 1, 5, 7, 10, 11, 64, 65, 66, 67, 84, 91, 93, 94, 71, 72,
                73, 74);
    }

    public static int getmidiout(int device, int midiout) {
        int hmidiout = -1;
        int devfile = 0;
        switch (device) {
        case Commng_h.COMCREATE_MPU98II:
            devfile = Np2.np2oscfg + NP2OSCFG.MIDIDEV;
            break;
        case Commng_h.COMCREATE_SMPU98_A:
            devfile = Np2.np2oscfg + NP2OSCFG.MIDIDEVA;
            break;
        case Commng_h.COMCREATE_SMPU98_B:
            devfile = Np2.np2oscfg + NP2OSCFG.MIDIDEVB;
            break;
        }
        if (midiout != 0 && lds8(midiout) != 0) {
            if (Milstr.milutf8_cmp(midiout, cmmidi_midiout_device) == 0 && lds8(devfile) != 0) {
                hmidiout = Libc.open(devfile, 1 | 4, 0);
                if (hmidiout < 0) {
                    Libc.perror(s_12);
                }
            }
        }
        // __LIBRETRO__
        // __LIBRETRO__
        return hmidiout;
    }

    public static int getmidiin(int device, int midiin) {
        int hmidiin = -1;
        if (midiin != 0 && lds8(midiin) != 0) {
            if (Milstr.milutf8_cmp(midiin, cmmidi_midiin_device) == 0 && lds8(Np2.np2oscfg + NP2OSCFG.MIDIDEV + 4096) != 0) {
                hmidiin = Libc.open(Np2.np2oscfg + NP2OSCFG.MIDIDEV + 4096, 0 | 4, 0);
                if (hmidiin < 0) {
                    Libc.perror(s_13);
                }
            }
        }
        return hmidiin;
    }

    public static int module2number(int module) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 48 / 4) < 0; i++) {
            if (Milstr.milstr_extendcmp(module, ld32(cmmidi_mdlname + i * 4)) != 0) {
                return i;
            }
        }
        return Cmmidi_h.MIDI_OTHER;
    }

    public static void midi_write(int midi, int cmd, int cnt) {
        final int fp = enter(16);
        final int ct = fp + 0;
        int ds = 0;
        int du = 0;
        int rv = 0;
        int i = 0;
        for (; ; ) {
            Libc.gettimeofday(ct, 0);
            ds = (int) (ld64(ct + timeval.tv_sec) - ld64(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_sec));
            if (ds > 0) {
                break;
            }
            du = ld32(ct + timeval.tv_usec) - ld32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec);
            if (ds == 0 && du >= 0) {
                break;
            }
        }
        for (i = 0; Integer.compareUnsigned(i, cnt) < 0; i++) {
            do {
                // __LIBRETRO__
                rv = Libc.write(ld32(midi + _CMMIDI_2.hmidiout), cmd + i, 1);
            } while (rv != 1);
        }
        Libc.gettimeofday(midi + _CMMIDI_2.hmidiout_nextstart, 0);
        st32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec, ld32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec) + ld32(Np2.np2oscfg + NP2OSCFG.MIDIWAIT) * cnt);
        if (Libc.memcmp(cmd, EXCV_GMRESET, 6) == 0 || Libc.memcmp(cmd, EXCV_GSRESET, 11) == 0 || Libc.memcmp(cmd, EXCV_XGRESET, 9) == 0 || Libc.memcmp(cmd, EXCV_MTRESET, 3) == 0) {
            st32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec, ld32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec) + 80000);
        }
        while (ld32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec) >= 1000000) {
            st32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec, ld32(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_usec) - 1000000);
            st64(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_sec, ld64(midi + _CMMIDI_2.hmidiout_nextstart + timeval.tv_sec) + 1);
        }
        leave(fp + 16);
    }

    public static void sendexclusive(int midi, int buf, int leng) {
        Libc.memcpy(midi + _CMMIDI_2.excvbuf, buf, leng);
        midi_write(midi, midi + _CMMIDI_2.excvbuf, leng);
        st8(midi + _CMMIDI_2.midiexcvwait, 1);
    }

    public static void midiout_none(int midi, int msg, int cnt) {
    }

    public static void midiout_device(int midi, int msg, int cnt) {
        final int fp = enter(16);
        final int buf = fp + 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, cnt) < 0; i++, msg >>>= 8) {
            st8(buf + i, msg & 0xff);
        }
        st8(midi + _CMMIDI_2.midiexcvwait, 0);
        midi_write(midi, buf, cnt);
        leave(fp + 16);
    }

    public static void midiout_vermouth(int midi, int msg, int cnt) {
        Sound.sound_sync();
        Midiout.midiout_shortmsg(ld32(midi + _CMMIDI_2.vermouth), msg);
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
        int excv = 0;
        int excvsize = 0;
        final int work = fp + 0;
        switch (ldu8(midi + _CMMIDI_2.midimodule)) {
        case Cmmidi_h.MIDI_GM:
            excv = EXCV_GMRESET;
            excvsize = 6;
            break;
        case Cmmidi_h.MIDI_CM300:
        case Cmmidi_h.MIDI_CM500GS:
        case Cmmidi_h.MIDI_SC55:
        case Cmmidi_h.MIDI_SC88:
        case Cmmidi_h.MIDI_GS:
            excv = EXCV_GSRESET;
            excvsize = 11;
            break;
        case Cmmidi_h.MIDI_XG:
            excv = EXCV_XGRESET;
            excvsize = 9;
            break;
        case Cmmidi_h.MIDI_MT32:
        case Cmmidi_h.MIDI_CM32L:
        case Cmmidi_h.MIDI_CM64:
        case Cmmidi_h.MIDI_CM500LA:
        case Cmmidi_h.MIDI_LA:
            excv = EXCV_MTRESET;
            excvsize = 3;
            break;
        default:
            excv = 0;
            excvsize = 0;
            break;
        }
        if (excv != 0) {
            if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_MIDIOUT) != 0) {
                st8(midi + _CMMIDI_2.midiexcvwait, 0);
                sendexclusive(midi, excv, excvsize);
            } else if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_VERMOUTH) != 0) {
                Midiout.midiout_longmsg(ld32(midi + _CMMIDI_2.vermouth), excv, excvsize);
            }
        }
        st8(work + 1, 0x7b);
        st8(work + 2, 0x00);
        for (st8(work, 0xb0); ldu8(work) < 0xc0; st8(work, ldu8(work) + 1 & 0xff)) {
            // keydisp_midi(work);
            Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, ldu8(work) + (ldu8(work + 1) << 8) + (ldu8(work + 2) << 16), 3);
        }
        leave(fp + 16);
    }

    public static void midisetparam(int midi) {
        int mch = 0;
        int i = 0;
        int j = 0;
        mch = midi + _CMMIDI_2.mch;
        Sound.sound_sync();
        for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++, mch += _MIDICH.SIZEOF) {
            if (ldu8(mch + _MIDICH.press) != 0xff) {
                Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, (0 << 16) + (ldu8(mch + _MIDICH.press) << 8) + (0xa0 + i), 3);
            }
            if (ldu16(mch + _MIDICH.bend) != 0xffff) {
                Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, (ldu16(mch + _MIDICH.bend) << 8) + 0xe0 + i, 3);
            }
            for (j = 0; Integer.compareUnsigned(j, 18 / 1) < 0; j++) {
                if (ldu8(mch + _MIDICH.ctrl + (j + 1)) != 0xff) {
                    Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, (ldu8(mch + _MIDICH.ctrl + (j + 1)) << 16) + (ldu8(midictrltbl + j) << 8) + (0xb0 + i), 3);
                }
            }
            if (ldu8(mch + _MIDICH.prog) != 0xff) {
                Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, (0 << 16) + (ldu8(mch + _MIDICH.prog) << 8) + (0xc0 + i), 3);
            }
        }
    }

    public static int midiread(int self, int data) {
        int midi = self + 1 * _COMMNG.SIZEOF;
        if (ld32(midi + _CMMIDI_2.recvsize) != 0) {
            st32(midi + _CMMIDI_2.recvsize, ld32(midi + _CMMIDI_2.recvsize) - 1);
            st8(data, ldu8(midi + _CMMIDI_2.recvbuf + ld32(midi + _CMMIDI_2.recvpos)));
            st32(midi + _CMMIDI_2.recvpos, ld32(midi + _CMMIDI_2.recvpos) + 1 & MIDI_BUFFER - 1);
            return 1;
        }
        return 0;
    }

    public static int midiwrite(int self, int data) {
        int midi = 0;
        int mch = 0;
        int type = 0;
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
        if (ld32(midi + _CMMIDI_2.midictrl) == MIDICTRL_READY) {
            if ((data & 0x80) != 0) {
                st32(midi + _CMMIDI_2.mpos, 0);
                switch (data & 0xf0) {
                case 0xc0:
                case 0xd0:
                    st32(midi + _CMMIDI_2.midictrl, MIDICTRL_2BYTES);
                    st8(midi + _CMMIDI_2.midilast, data);
                    break;
                case 0x80:
                case 0x90:
                case 0xa0:
                case 0xb0:
                case 0xe0:
                    st32(midi + _CMMIDI_2.midictrl, MIDICTRL_3BYTES);
                    st8(midi + _CMMIDI_2.midilast, data);
                    break;
                default:
                    switch (data) {
                    case MIDI_EXCLUSIVE:
                        st32(midi + _CMMIDI_2.midictrl, MIDICTRL_EXCLUSIVE);
                        break;
                    case MIDI_TIMECODE:
                        st32(midi + _CMMIDI_2.midictrl, MIDICTRL_TIMECODE);
                        break;
                    case MIDI_SONGPOS:
                        st32(midi + _CMMIDI_2.midictrl, MIDICTRL_SYSTEM);
                        st32(midi + _CMMIDI_2.midisyscnt, 3);
                        break;
                    case MIDI_SONGSELECT:
                        st32(midi + _CMMIDI_2.midictrl, MIDICTRL_SYSTEM);
                        st32(midi + _CMMIDI_2.midisyscnt, 2);
                        break;
                    case MIDI_TUNEREQUEST:
                        st32(midi + _CMMIDI_2.midictrl, MIDICTRL_SYSTEM);
                        st32(midi + _CMMIDI_2.midisyscnt, 1);
                        break;
                    default:
                        return 1;
                    }
                    break;
                }
            } else {
                // Key-onのみな気がしたんだけど忘れた…
                // running status
                st8(midi + _CMMIDI_2.buffer, ldu8(midi + _CMMIDI_2.midilast));
                st32(midi + _CMMIDI_2.mpos, 1);
                switch (ldu8(midi + _CMMIDI_2.midilast) & 0xf0) {
                case 0xc0:
                case 0xd0:
                    st32(midi + _CMMIDI_2.midictrl, MIDICTRL_2BYTES);
                    break;
                case 0x80:
                case 0x90:
                case 0xa0:
                case 0xb0:
                case 0xe0:
                    st32(midi + _CMMIDI_2.midictrl, MIDICTRL_3BYTES);
                    break;
                default:
                    return 1;
                }
            }
        }
        st8(midi + _CMMIDI_2.buffer + ld32(midi + _CMMIDI_2.mpos), data);
        st32(midi + _CMMIDI_2.mpos, ld32(midi + _CMMIDI_2.mpos) + 1);
        switch (ld32(midi + _CMMIDI_2.midictrl)) {
        case MIDICTRL_2BYTES:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI_2.mpos), 2) >= 0) {
                st8(midi + _CMMIDI_2.buffer + 1, ldu8(midi + _CMMIDI_2.buffer + 1) & 0x7f);
                mch = midi + _CMMIDI_2.mch + (ldu8(midi + _CMMIDI_2.buffer) & 0xf) * _MIDICH.SIZEOF;
                switch (ldu8(midi + _CMMIDI_2.buffer) & 0xf0) {
                case 0xa0:
                    st8(mch + _MIDICH.press, ldu8(midi + _CMMIDI_2.buffer + 1));
                    break;
                case 0xc0:
                    if (ldu8(midi + _CMMIDI_2.def_en) != 0) {
                        type = ldu8(midi + _CMMIDI_2.def + MIMPIDEF.ch + (ldu8(midi + _CMMIDI_2.buffer) & 0x0f));
                        if (type < Mimpidef_h.MIMPI_RHYTHM) {
                            st8(midi + _CMMIDI_2.buffer + 1, ldu8(midi + _CMMIDI_2.def + MIMPIDEF.map + type * 128 + ldu8(midi + _CMMIDI_2.buffer + 1)));
                        }
                    }
                    st8(mch + _MIDICH.prog, ldu8(midi + _CMMIDI_2.buffer + 1));
                    break;
                }
                // keydisp_midi(midi->buffer);
                Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, ldu8(midi + _CMMIDI_2.buffer) + (ldu8(midi + _CMMIDI_2.buffer + 1) << 8), 2);
                st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
                return 2;
            }
            break;
        case MIDICTRL_3BYTES:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI_2.mpos), 3) >= 0) {
                st8(midi + _CMMIDI_2.buffer + 1, ldu8(midi + _CMMIDI_2.buffer + 1) & 0x7f);
                st8(midi + _CMMIDI_2.buffer + 2, ldu8(midi + _CMMIDI_2.buffer + 2) & 0x7f);
                mch = midi + _CMMIDI_2.mch + (ldu8(midi + _CMMIDI_2.buffer) & 0xf) * _MIDICH.SIZEOF;
                switch (ldu8(midi + _CMMIDI_2.buffer) & 0xf0) {
                case 0xb0:
                    if (ldu8(midi + _CMMIDI_2.buffer + 1) == 123) {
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
                        st8(mch + _MIDICH.ctrl + ldu8(midictrlindex + ldu8(midi + _CMMIDI_2.buffer + 1)), ldu8(midi + _CMMIDI_2.buffer + 2));
                    }
                    break;
                case 0xe0:
                    st16(mch + _MIDICH.bend, ldu8(midi + _CMMIDI_2.buffer + 1) | ldu8(midi + _CMMIDI_2.buffer + 1 + 1) << 8);
                    break;
                }
                // keydisp_midi(midi->buffer);
                Fn.V_III(ld32(midi + _CMMIDI_2.outfn)).call(midi, ldu8(midi + _CMMIDI_2.buffer) + (ldu8(midi + _CMMIDI_2.buffer + 1) << 8) + (ldu8(midi + _CMMIDI_2.buffer + 2) << 16), 3);
                st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
                return 3;
            }
            break;
        case MIDICTRL_EXCLUSIVE:
            if (data == MIDI_EOX) {
                if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_MIDIOUT) != 0) {
                    st8(midi + _CMMIDI_2.midiexcvwait, 0);
                    sendexclusive(midi, midi + _CMMIDI_2.buffer, ld32(midi + _CMMIDI_2.mpos));
                } else if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_VERMOUTH) != 0) {
                    Midiout.midiout_longmsg(ld32(midi + _CMMIDI_2.vermouth), midi + _CMMIDI_2.buffer, ld32(midi + _CMMIDI_2.mpos));
                }
                st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
                return ld32(midi + _CMMIDI_2.mpos);
            } else if (Integer.compareUnsigned(ld32(midi + _CMMIDI_2.mpos), MIDI_BUFFER) >= 0) {
                // おーばーふろー
                st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
            }
            break;
        case MIDICTRL_TIMECODE:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI_2.mpos), 2) >= 0) {
                if (data == 0x7e || data == 0x7f) {
                    // exclusiveと同じでいい筈…
                    st32(midi + _CMMIDI_2.midictrl, MIDICTRL_EXCLUSIVE);
                } else {
                    st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
                    return 2;
                }
            }
            break;
        case MIDICTRL_SYSTEM:
            if (Integer.compareUnsigned(ld32(midi + _CMMIDI_2.mpos), ld32(midi + _CMMIDI_2.midisyscnt)) >= 0) {
                st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
                return ld32(midi + _CMMIDI_2.midisyscnt);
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
                Libc.memcpy(midi + _CMMIDI_2.mch, flag + 1 * _COMFLAG.SIZEOF, 16 * _MIDICH.SIZEOF);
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
                Libc.memcpy(flag + 1 * _COMFLAG.SIZEOF, midi + _CMMIDI_2.mch, 16 * _MIDICH.SIZEOF);
                return flag;
            }
            break;
        }
        return 0;
    }

    public static void midirelease(int self) {
        int midi = 0;
        midi = self + 1 * _COMMNG.SIZEOF;
        if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_MIDIIN) != 0) {
            if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_MIDIINSTART) != 0) {
            }
            Libc.close(ld32(midi + _CMMIDI_2.hmidiin));
        }
        if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_MIDIOUT) != 0) {
            st8(midi + _CMMIDI_2.midiexcvwait, 0);
            Libc.close(ld32(midi + _CMMIDI_2.hmidiout));
        }
        if ((ld32(midi + _CMMIDI_2.opened) & CMMIDI_VERMOUTH) != 0) {
            Midiout.midiout_destroy(ld32(midi + _CMMIDI_2.vermouth));
        }
        Libc.free(self);
    }

    public static void cmmidi_initailize() {
        int i = 0;
        Libc.memset(midictrlindex, 0, 128);
        for (i = 0; Integer.compareUnsigned(i, 18 / 1) < 0; i++) {
            st8(midictrlindex + ldu8(midictrltbl + i), i + 1 & 0xff);
        }
        st8(midictrlindex + 32, 1);
    }

    public static int cmmidi_create(int device, int midiout, int midiin, int module) {
        int ret = 0;
        int midi = 0;
        int outfn = 0;
        int hmidiout = 0;
        int hmidiin = 0;
        int vermouth = 0;
        int opened = 0;
        L2: {
            L1: {
                vermouth = 0;
                opened = 0;
                // MIDI-IN
                hmidiin = getmidiin(device, midiin);
                if (hmidiin >= 0) {
                    opened |= CMMIDI_MIDIIN;
                }
                // MIDI-OUT
                outfn = fp_midiout_none;
                hmidiout = getmidiout(device, midiout);
                if (hmidiout >= 0) {
                    outfn = fp_midiout_device;
                    opened |= CMMIDI_MIDIOUT;
                } else if (Milstr.milutf8_cmp(midiout, cmmidi_vermouth) == 0) {
                    vermouth = Midiout.midiout_create(Soundmng.vermouth_module, 512);
                    if (vermouth != 0) {
                        outfn = fp_midiout_vermouth;
                        opened |= CMMIDI_VERMOUTH;
                    }
                }
                if (opened == 0) {
                    break L2;
                }
                ret = Libc.malloc(_COMMNG.SIZEOF + _CMMIDI_2.SIZEOF);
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
                Libc.memset(midi, 0, _CMMIDI_2.SIZEOF);
                st32(midi + _CMMIDI_2.opened, opened);
                st32(midi + _CMMIDI_2.outfn, outfn);
                st32(midi + _CMMIDI_2.midictrl, MIDICTRL_READY);
                st32(midi + _CMMIDI_2.hmidiout, hmidiout);
                if ((opened & CMMIDI_MIDIOUT) != 0) {
                    Libc.gettimeofday(midi + _CMMIDI_2.hmidiout_nextstart, 0);
                }
                st32(midi + _CMMIDI_2.vermouth, vermouth);
                if ((opened & CMMIDI_VERMOUTH) != 0) {
                    Sound.sound_streamregist(vermouth, fp_vermouth_getpcm);
                }
                st8(midi + _CMMIDI_2.midilast, 0x80);
                st8(midi + _CMMIDI_2.midimodule, module2number(module) & 0xff);
                Libc.memset(midi + _CMMIDI_2.mch, 0xff, 16 * _MIDICH.SIZEOF);
                return ret;
            }
            if ((opened & CMMIDI_MIDIIN) != 0) {
                if (hmidiin >= 0) {
                    Libc.close(hmidiin);
                }
            }
            if ((opened & CMMIDI_MIDIOUT) != 0) {
                if (hmidiout >= 0) {
                    Libc.close(hmidiout);
                }
            }
            if ((opened & CMMIDI_VERMOUTH) != 0) {
                Midiout.midiout_destroy(vermouth);
            }
        }
        return 0;
    }
}
