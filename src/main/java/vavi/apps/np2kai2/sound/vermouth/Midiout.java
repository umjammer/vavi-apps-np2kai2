// ported from np2kai: sound/vermouth/midiout.c

package vavi.apps.np2kai2.sound.vermouth;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.VOICETRE;
import vavi.apps.np2kai2.struct.VOICEVIB;
import vavi.apps.np2kai2.struct._CHANNEL;
import vavi.apps.np2kai2.struct._INSTLAYER;
import vavi.apps.np2kai2.struct._INSTRUMENT;
import vavi.apps.np2kai2.struct._MIDIHDL;
import vavi.apps.np2kai2.struct._MIDIMOD;
import vavi.apps.np2kai2.struct._VOICE;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midiout.c
 */
@SuppressWarnings("unused")
public final class Midiout {

    private Midiout() {}

    public static final int vermouthver = alloc(14, 4);
    public static final int gaintbl = alloc(100, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(vermouthver, "VERMOUTH 1.16");
        init32(gaintbl,
                16, 19, 22, 26, 32, 38, 45, 53, 64, 76, 90, 107, 128, 152, 181, 215,
                256, 304, 362, 430, 512, 608, 724, 861, 1024);
    }

    public static void voice_volupdate(int v) {
        int ch = 0;
        int vol = 0;
        ch = ld32(v + _VOICE.channel);
        vol = ld32(ch + _CHANNEL.level) * ldu8(v + _VOICE.velocity);
        vol >>= 7;
        vol *= ld32(ld32(v + _VOICE.sample) + _INSTLAYER.volume);
        vol >>= 21 - 16;
        switch (ldu8(v + _VOICE.flag) & Midvoice_h.VOICE_MIXMASK) {
        case Midvoice_h.VOICE_MIXNORMAL:
            st32(v + _VOICE.volleft, vol * ldu8(Midtable.revacurve + (ld32(v + _VOICE.panpot) ^ 127)) >> 8);
            st32(v + _VOICE.volright, vol * ldu8(Midtable.revacurve + ld32(v + _VOICE.panpot)) >> 8);
            break;
        case Midvoice_h.VOICE_MIXCENTRE:
            st32(v + _VOICE.volleft, vol * 155 >> 8);
            break;
        default:
            st32(v + _VOICE.volleft, vol);
            break;
        }
    }

    public static int selectlayer(int v, int inst) {
        int layers = 0;
        int layer = 0;
        int layerterm = 0;
        int freq = 0;
        int diffmin = 0;
        int diff = 0;
        int layersel = 0;
        layers = ld32(inst + _INSTRUMENT.layers);
        layer = inst + 1 * _INSTRUMENT.SIZEOF;
        if (layers == 1) {
            return layer;
        }
        layerterm = layer + layers * _INSTLAYER.SIZEOF;
        freq = ld32(v + _VOICE.frequency);
        do {
            if (freq >= ld32(layer + _INSTLAYER.freqlow) && freq <= ld32(layer + _INSTLAYER.freqhigh)) {
                return layer;
            }
            layer += _INSTLAYER.SIZEOF;
        } while (layer < layerterm);
        layer = inst + 1 * _INSTRUMENT.SIZEOF;
        layersel = layer;
        diffmin = ld32(layer + _INSTLAYER.freqroot) - freq;
        if (diffmin < 0) {
            diffmin *= -1;
        }
        layer += _INSTLAYER.SIZEOF;
        do {
            diff = ld32(layer + _INSTLAYER.freqroot) - freq;
            if (diff < 0) {
                diff *= -1;
            }
            if (diffmin > diff) {
                diffmin = diff;
                layersel = layer;
            }
            layer += _INSTLAYER.SIZEOF;
        } while (layer < layerterm);
        return layersel;
    }

    public static void freq_update(int v) {
        int ch = 0;
        float step = 0;
        if ((ldu8(v + _VOICE.flag) & Midvoice_h.VOICE_FIXPITCH) != 0) {
            return;
        }
        ch = ld32(v + _VOICE.channel);
        step = ldf32(v + _VOICE.freq);
        if (ld32(ch + _CHANNEL.pitchbend) != 0x2000) {
            step *= ldf32(ch + _CHANNEL.pitchfactor);
        }
        stf32(v + _VOICE.freqnow, step);
        step *= (float) (1 << 12);
        if (ld32(v + _VOICE.sampstep) < 0) {
            step = (float) ((double) step * -1.0);
        }
        st32(v + _VOICE.sampstep, (int) step);
    }

    public static void voice_on(int hdl, int ch, int v, int key, int vel) {
        int inst = 0;
        int layer = 0;
        int panpot = 0;
        key &= 0x7f;
        if ((ld32(ch + _CHANNEL.flag) & Midvoice_h.CHANNEL_RHYTHM) == 0) {
            inst = ld32(ch + _CHANNEL.inst);
            if (inst == 0) {
                return;
            }
            if (ld32(inst + _INSTRUMENT.freq) != 0) {
                st32(v + _VOICE.frequency, ld32(inst + _INSTRUMENT.freq));
            } else {
                st32(v + _VOICE.frequency, ld32(Midtable.ver_freq_table + key * 4));
            }
            layer = selectlayer(v, inst);
        } else {
            inst = ld32(ld32(ch + _CHANNEL.rhythm) + key * 4);
            if (inst == 0) {
                inst = ld32(ld32(hdl + _MIDIHDL.bank0 + 4) + key * 4);
            }
            if (inst == 0) {
                return;
            }
            layer = inst + 1 * _INSTRUMENT.SIZEOF;
            if (ld32(inst + _INSTRUMENT.freq) != 0) {
                st32(v + _VOICE.frequency, ld32(inst + _INSTRUMENT.freq));
            } else {
                st32(v + _VOICE.frequency, ld32(Midtable.ver_freq_table + key * 4));
            }
        }
        st32(v + _VOICE.sample, layer);
        st8(v + _VOICE.phase, Midvoice_h.VOICE_ON);
        st32(v + _VOICE.channel, ch);
        st8(v + _VOICE.note, key & 0xff);
        st8(v + _VOICE.velocity, vel & 0xff);
        st32(v + _VOICE.samppos, 0);
        st32(v + _VOICE.sampstep, 0);
        st32(v + _VOICE.tremolo + VOICETRE.count, 0);
        st32(v + _VOICE.tremolo + VOICETRE.step, ld32(layer + _INSTLAYER.tremolo_step));
        st32(v + _VOICE.tremolo + VOICETRE.sweepstep, ld32(layer + _INSTLAYER.tremolo_sweep));
        st32(v + _VOICE.tremolo + VOICETRE.sweepcount, 0);
        st32(v + _VOICE.vibrate + VOICEVIB.sweepstep, ld32(layer + _INSTLAYER.vibrate_sweep));
        st32(v + _VOICE.vibrate + VOICEVIB.sweepcount, 0);
        st32(v + _VOICE.vibrate + VOICEVIB.rate, ld32(layer + _INSTLAYER.vibrate_rate));
        st32(v + _VOICE.vibrate + VOICEVIB.count, 0);
        st32(v + _VOICE.vibrate + VOICEVIB.phase, 0);
        if ((ld32(ch + _CHANNEL.flag) & Midvoice_h.CHANNEL_RHYTHM) == 0) {
            panpot = ldu8(ch + _CHANNEL.panpot);
        } else {
            panpot = ldu8(layer + _INSTLAYER.panpot);
        }
        if (panpot == 64) {
            st8(v + _VOICE.flag, Midvoice_h.VOICE_MIXCENTRE);
        } else if (panpot < 3) {
            st8(v + _VOICE.flag, Midvoice_h.VOICE_MIXLEFT);
        } else if (panpot >= 126) {
            st8(v + _VOICE.flag, Midvoice_h.VOICE_MIXRIGHT);
        } else {
            st8(v + _VOICE.flag, Midvoice_h.VOICE_MIXNORMAL);
            st32(v + _VOICE.panpot, panpot);
        }
        if (ld32(layer + _INSTLAYER.samprate) == 0) {
            st8(v + _VOICE.flag, ldu8(v + _VOICE.flag) | Midvoice_h.VOICE_FIXPITCH);
        } else {
            stf32(v + _VOICE.freq, (float) ld32(layer + _INSTLAYER.samprate) / (float) (ld32(hdl + _MIDIHDL.samprate) & 0xffffffffL) * (float) ld32(v + _VOICE.frequency) / (float) ld32(layer + _INSTLAYER.freqroot));
        }
        Midvoice.voice_setphase(v, Midvoice_h.VOICE_ON);
        freq_update(v);
        voice_volupdate(v);
        st32(v + _VOICE.envcount, 0);
        if ((ldu8(layer + _INSTLAYER.mode) & Midinst_h.MODE_ENVELOPE) != 0) {
            st32(v + _VOICE.envvol, 0);
            Midvoice.envlope_setphase(v, 0);
        } else {
            st32(v + _VOICE.envstep, 0);
        }
        Midvoice.voice_setmix(v);
        Midvoice.envelope_updates(v);
    }

    public static void voice_off(int v) {
        Midvoice.voice_setphase(v, Midvoice_h.VOICE_OFF);
        if ((ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.mode) & Midinst_h.MODE_ENVELOPE) != 0) {
            Midvoice.envlope_setphase(v, 3);
            Midvoice.voice_setmix(v);
            Midvoice.envelope_updates(v);
        }
    }

    public static void allresetvoices(int hdl) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            {
                st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    /**
     * ---- key
     */
    public static void key_on(int hdl, int ch, int key, int vel) {
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        int vol = 0;
        int volmin = 0;
        v = 0;
        v1 = hdl + _MIDIHDL.voice;
        v2 = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            v2 -= _VOICE.SIZEOF;
            if (ldu8(v2 + _VOICE.phase) == Midvoice_h.VOICE_FREE) {
                v = v2;
            } else if (ld32(v2 + _VOICE.channel) == ch && (ldu8(v2 + _VOICE.note) == key || (ld32(ch + _CHANNEL.flag) & Midvoice_h.CHANNEL_MONO) != 0)) {
                Midvoice.voice_setphase(v2, Midvoice_h.VOICE_REL);
                Midvoice.voice_setmix(v2);
            }
        } while (v1 < v2);
        if (v != 0) {
            voice_on(hdl, ch, v, key, vel);
            return;
        }
        volmin = 0x7fffffff;
        v2 = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            v2 -= _VOICE.SIZEOF;
            if ((ldu8(v2 + _VOICE.phase) & (Midvoice_h.VOICE_ON | Midvoice_h.VOICE_REL)) == 0) {
                vol = ld32(v2 + _VOICE.envleft);
                if ((ldu8(v2 + _VOICE.flag) & Midvoice_h.VOICE_MIXMASK) == Midvoice_h.VOICE_MIXNORMAL) {
                    vol = vol > ld32(v2 + _VOICE.envright) ? vol : ld32(v2 + _VOICE.envright);
                }
                if (volmin > vol) {
                    volmin = vol;
                    v = v2;
                }
            }
        } while (v1 < v2);
        if (v != 0) {
            {
                st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
            }
            voice_on(hdl, ch, v, key, vel);
        }
    }

    public static void key_off(int hdl, int ch, int key) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & Midvoice_h.VOICE_ON) != 0 && ld32(v + _VOICE.channel) == ch && ldu8(v + _VOICE.note) == key) {
                if ((ld32(ch + _CHANNEL.flag) & Midvoice_h.CHANNEL_SUSTAIN) != 0) {
                    Midvoice.voice_setphase(v, Midvoice_h.VOICE_SUSTAIN);
                } else {
                    voice_off(v);
                }
                return;
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void key_pressure(int hdl, int ch, int key, int vel) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & Midvoice_h.VOICE_ON) != 0 && ld32(v + _VOICE.channel) == ch && ldu8(v + _VOICE.note) == key) {
                st8(v + _VOICE.velocity, vel & 0xff);
                voice_volupdate(v);
                Midvoice.envelope_updates(v);
                break;
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    /**
     * ---- control
     */
    public static void volumeupdate(int hdl, int ch) {
        int v = 0;
        int vterm = 0;
        st32(ch + _CHANNEL.level, ld32(hdl + _MIDIHDL.level) * ldu8(ch + _CHANNEL.volume) * ldu8(ch + _CHANNEL.expression) >> 14);
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & (Midvoice_h.VOICE_ON | Midvoice_h.VOICE_SUSTAIN)) != 0 && ld32(v + _VOICE.channel) == ch) {
                voice_volupdate(v);
                Midvoice.envelope_updates(v);
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void pedaloff(int hdl, int ch) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & Midvoice_h.VOICE_SUSTAIN) != 0 && ld32(v + _VOICE.channel) == ch) {
                voice_off(v);
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void allsoundsoff(int hdl, int ch) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if (ldu8(v + _VOICE.phase) != Midvoice_h.VOICE_FREE && ld32(v + _VOICE.channel) == ch) {
                Midvoice.voice_setphase(v, Midvoice_h.VOICE_REL);
                Midvoice.voice_setmix(v);
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void resetallcontrollers(int ch) {
        st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) & Midvoice_h.CHANNEL_MASK);
        if (ld32(ch + _CHANNEL.flag) == 9) {
            st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) | Midvoice_h.CHANNEL_RHYTHM);
        }
        st8(ch + _CHANNEL.volume, 90);
        st8(ch + _CHANNEL.expression, 127);
        st32(ch + _CHANNEL.pitchbend, 0x2000);
        stf32(ch + _CHANNEL.pitchfactor, (float) 1.0);
    }

    public static void allnotesoff(int hdl, int ch) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & (Midvoice_h.VOICE_ON | Midvoice_h.VOICE_SUSTAIN)) != 0 && ld32(v + _VOICE.channel) == ch) {
                voice_off(v);
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void ctrlchange(int hdl, int ch, int ctrl, int val) {
        val &= 0x7f;
        switch (ctrl & 0x7f) {
        case Midtable_h.CTRL_PGBANK:
            if ((ldu8(ch + _CHANNEL.gsrx + 2) & Midvoice_h.GSRX2_BANKSELECT) == 0) {
                break;
            }
            st8(ch + _CHANNEL.bank, val & 0xff);
            break;
        case Midtable_h.CTRL_DATA_M:
            if (ldu8(ch + _CHANNEL.rpn_l) == 0 && ldu8(ch + _CHANNEL.rpn_m) == 0) {
                if (val >= 24) {
                    val = 24;
                }
                st32(ch + _CHANNEL.pitchsens, val);
            }
            break;
        case Midtable_h.CTRL_VOLUME:
            st8(ch + _CHANNEL.volume, val & 0xff);
            volumeupdate(hdl, ch);
            break;
        case Midtable_h.CTRL_PANPOT:
            st8(ch + _CHANNEL.panpot, val & 0xff);
            break;
        case Midtable_h.CTRL_EXPRESS:
            st8(ch + _CHANNEL.expression, val & 0xff);
            volumeupdate(hdl, ch);
            break;
        case Midtable_h.CTRL_PEDAL:
            if (val == 0) {
                st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) & ~Midvoice_h.CHANNEL_SUSTAIN);
                pedaloff(hdl, ch);
            } else {
                st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) | Midvoice_h.CHANNEL_SUSTAIN);
            }
            break;
        case Midtable_h.CTRL_RPN_L:
            st8(ch + _CHANNEL.rpn_l, val & 0xff);
            break;
        case Midtable_h.CTRL_RPN_M:
            st8(ch + _CHANNEL.rpn_m, val & 0xff);
            break;
        case Midtable_h.CTRL_SOUNDOFF:
            allsoundsoff(hdl, ch);
            break;
        case Midtable_h.CTRL_RESETCTRL:
            resetallcontrollers(ch);
            // FALLTHROUGH
        case Midtable_h.CTRL_NOTEOFF:
            allnotesoff(hdl, ch);
            break;
        case Midtable_h.CTRL_MONOON:
            st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) | Midvoice_h.CHANNEL_MONO);
            break;
        case Midtable_h.CTRL_POLYON:
            st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) & ~Midvoice_h.CHANNEL_MONO);
            break;
        default:
            break;
        }
    }

    public static void progchange(int hdl, int ch, int val) {
        int mod = 0;
        int bank = 0;
        int inst = 0;
        mod = ld32(hdl + _MIDIHDL.module);
        inst = 0;
        if (ldu8(ch + _CHANNEL.bank) < 128) {
            bank = ld32(mod + _MIDIMOD.tone + ldu8(ch + _CHANNEL.bank) * 2 * 4);
            if (bank != 0) {
                inst = ld32(bank + val * 4);
            }
        }
        if (inst == 0) {
            bank = ld32(hdl + _MIDIHDL.bank0);
            inst = ld32(bank + val * 4);
        }
        st32(ch + _CHANNEL.inst, inst);
        bank = 0;
        if (ldu8(ch + _CHANNEL.bank) < 128) {
            bank = ld32(mod + _MIDIMOD.tone + (ldu8(ch + _CHANNEL.bank) * 2 + 1) * 4);
        }
        if (bank == 0) {
            bank = ld32(hdl + _MIDIHDL.bank0 + 4);
        }
        st32(ch + _CHANNEL.rhythm, bank);
        st8(ch + _CHANNEL.program, val & 0xff);
    }

    public static void chpressure(int hdl, int ch, int vel) {
        int v = 0;
        int vterm = 0;
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & Midvoice_h.VOICE_ON) != 0 && ld32(v + _VOICE.channel) == ch) {
                st8(v + _VOICE.velocity, vel & 0xff);
                voice_volupdate(v);
                Midvoice.envelope_updates(v);
                break;
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void pitchbendor(int hdl, int ch, int val1, int val2) {
        int v = 0;
        int vterm = 0;
        val1 &= 0x7f;
        val1 += (val2 & 0x7f) << 7;
        if (true) {
            st32(ch + _CHANNEL.pitchbend, val1);
            val1 -= 0x2000;
            if (val1 == 0) {
                stf32(ch + _CHANNEL.pitchfactor, (float) 1.0);
            } else {
                val1 *= ld32(ch + _CHANNEL.pitchsens);
                stf32(ch + _CHANNEL.pitchfactor, ldf32(Midtable.bendhtbl + ((val1 >> 6 + 7) + 24) * 4) * ldf32(Midtable.bendltbl + (val1 >> 7 & 0x3f) * 4));
            }
            v = hdl + _MIDIHDL.voice;
            vterm = hdl + 1 * _MIDIHDL.SIZEOF;
            do {
                if (ldu8(v + _VOICE.phase) != Midvoice_h.VOICE_FREE && ld32(v + _VOICE.channel) == ch) {
                    freq_update(v);
                }
                v += _VOICE.SIZEOF;
            } while (v < vterm);
        }
    }

    public static void allvolupdate(int hdl) {
        int level = 0;
        int ch = 0;
        int chterm = 0;
        int v = 0;
        int vterm = 0;
        level = ld32(gaintbl + (lds8(hdl + _MIDIHDL.gain) + 16) * 4) >> 1;
        level *= ldu8(hdl + _MIDIHDL.master);
        st32(hdl + _MIDIHDL.level, level);
        ch = hdl + _MIDIHDL.channel;
        chterm = ch + 16 * _CHANNEL.SIZEOF;
        do {
            st32(ch + _CHANNEL.level, level * ldu8(ch + _CHANNEL.volume) * ldu8(ch + _CHANNEL.expression) >> 14);
            ch += _CHANNEL.SIZEOF;
        } while (ch < chterm);
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if ((ldu8(v + _VOICE.phase) & (Midvoice_h.VOICE_ON | Midvoice_h.VOICE_SUSTAIN)) != 0) {
                voice_volupdate(v);
                Midvoice.envelope_updates(v);
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
    }

    public static void allresetmidi(int hdl, int gs) {
        int ch = 0;
        int chterm = 0;
        int flag = 0;
        st8(hdl + _MIDIHDL.master, 127);
        ch = hdl + _MIDIHDL.channel;
        chterm = ch + 16 * _CHANNEL.SIZEOF;
        Libc.memset(ch, 0, _CHANNEL.SIZEOF * 16);
        flag = 0;
        do {
            st32(ch + _CHANNEL.flag, flag++);
            st32(ch + _CHANNEL.pitchsens, 2);
            st8(ch + _CHANNEL.bank, 0);
            st8(ch + _CHANNEL.panpot, 64);
            progchange(hdl, ch, 0);
            resetallcontrollers(ch);
            st8(ch + _CHANNEL.keyshift, 0x40);
            st8(ch + _CHANNEL.noterange, 0x00);
            st8(ch + _CHANNEL.noterange + 1, 0x7f);
            if (gs != 0) {
                st8(ch + _CHANNEL.gsrx, 0xff);
                st8(ch + _CHANNEL.gsrx + 1, 0xff);
                st8(ch + _CHANNEL.gsrx + 2, 0xff);
            } else {
                st8(ch + _CHANNEL.gsrx, 0x7f);
                st8(ch + _CHANNEL.gsrx + 1, 0xff);
                st8(ch + _CHANNEL.gsrx + 2, 0x02);
            }
            ch += _CHANNEL.SIZEOF;
        } while (ch < chterm);
        allresetvoices(hdl);
        allvolupdate(hdl);
    }

    public static int midiout_getver(int string, int leng) {
        leng = Integer.compareUnsigned(leng, 14) < 0 ? leng : 14;
        Libc.memcpy(string, vermouthver, leng);
        return 0x116 << 8 | 0x00;
    }

    public static int midiout_create(int mod, int worksize) {
        int size = 0;
        int ret = 0;
        if (mod == 0) {
            return 0;
        }
        worksize = Integer.compareUnsigned(worksize, 512) < 0 ? worksize : 512;
        worksize = Integer.compareUnsigned(worksize, 16384) > 0 ? worksize : 16384;
        size = _MIDIHDL.SIZEOF;
        size += 4 * 2 * worksize;
        size += 2 * worksize;
        ret = Libc.malloc(size);
        if (ret != 0) {
            Midimod.midimod_lock(mod);
            Libc.memset(ret, 0, size);
            st32(ret + _MIDIHDL.samprate, ld32(mod + _MIDIMOD.samprate));
            st32(ret + _MIDIHDL.worksize, worksize);
            st32(ret + _MIDIHDL.module, mod);
            // ret->master = 127;
            st32(ret + _MIDIHDL.bank0, ld32(mod + _MIDIMOD.tone));
            st32(ret + _MIDIHDL.bank0 + 4, ld32(mod + _MIDIMOD.tone + 4));
            st32(ret + _MIDIHDL.sampbuf, ret + 1 * _MIDIHDL.SIZEOF);
            st32(ret + _MIDIHDL.resampbuf, ld32(ret + _MIDIHDL.sampbuf) + worksize * 2 * 4);
            allresetmidi(ret, 1 == 0 ? 1 : 0);
        }
        return ret;
    }

    public static void midiout_destroy(int hdl) {
        int mod = 0;
        if (hdl != 0) {
            mod = ld32(hdl + _MIDIHDL.module);
            Libc.free(hdl);
            Midimod.midimod_lock(mod);
        }
    }

    public static void midiout_shortmsg(int hdl, int msg) {
        int cmd = 0;
        int ch = 0;
        if (hdl == 0) {
            return;
        }
        cmd = msg & 0xff;
        if ((cmd & 0x80) != 0) {
            st8(hdl + _MIDIHDL.status, cmd & 0xff);
        } else {
            msg <<= 8;
            msg += ldu8(hdl + _MIDIHDL.status);
        }
        ch = hdl + _MIDIHDL.channel + (cmd & 0x0f) * _CHANNEL.SIZEOF;
        switch (cmd >>> 4 & 7) {
        case 0:
            key_off(hdl, ch, msg >>> 8 & 0x7f);
            break;
        case 1:
            if ((msg & 0x7f << 16) != 0) {
                key_on(hdl, ch, msg >>> 8 & 0x7f, msg >>> 16 & 0x7f);
            } else {
                key_off(hdl, ch, msg >>> 8 & 0x7f);
            }
            break;
        case 2:
            key_pressure(hdl, ch, msg >>> 8 & 0x7f, msg >>> 16 & 0x7f);
            break;
        case 3:
            ctrlchange(hdl, ch, msg >>> 8 & 0x7f, msg >>> 16 & 0x7f);
            break;
        case 4:
            progchange(hdl, ch, msg >>> 8 & 0x7f);
            break;
        case 5:
            chpressure(hdl, ch, msg >>> 8 & 0x7f);
            break;
        case 6:
            pitchbendor(hdl, ch, msg >>> 8 & 0x7f, msg >>> 16 & 0x7f);
            break;
        }
    }

    public static void longmsg_uni(int hdl, int msg, int size) {
        if (Integer.compareUnsigned(size, 6) >= 0 && ldu8(msg + 2) == 0x7f) {
            switch (ldu8(msg + 3)) {
            case 0x04:
                if (ldu8(msg + 4) == 0x01 && Integer.compareUnsigned(size, 8) >= 0) {
                    st8(hdl + _MIDIHDL.master, ldu8(msg + 6) & 0x7f);
                    allvolupdate(hdl);
                }
                break;
            }
        }
    }

    public static void longmsg_gm(int hdl, int msg, int size) {
        if (Integer.compareUnsigned(size, 6) >= 0 && ldu8(msg + 2) == 0x7f) {
            switch (ldu8(msg + 3)) {
            case 0x09:
                if (ldu8(msg + 4) == 0x01) {
                    allresetmidi(hdl, 1 == 0 ? 1 : 0);
                    // GM reset
                    break;
                } else if (ldu8(msg + 4) == 0x02 || ldu8(msg + 4) == 0x03) {
                    allresetmidi(hdl, 1 == 1 ? 1 : 0);
                    // GM reset
                    break;
                }
                break;
            }
        }
    }

    public static void rolandcmd4(int hdl, int addr, int data) {
        int part = 0;
        int ch = 0;
        int bit = 0;
        addr = addr & 0x000fffff;
        if (addr == 0x00004) {
            // Vol
            st8(hdl + _MIDIHDL.master, data);
            allvolupdate(hdl);
        } else if ((addr & ~0xff) == 0x00100) {
            int pos = addr & 0xff;
            if (Integer.compareUnsigned(pos, 0x30) < 0) {
            } else {
                switch (addr & 0xff) {
                case 0x30:
                case 0x31:
                case 0x32:
                case 0x33:
                case 0x34:
                case 0x35:
                case 0x37:
                case 0x38:
                case 0x39:
                case 0x3a:
                case 0x3b:
                case 0x3c:
                case 0x3d:
                case 0x3e:
                case 0x3f:
                case 0x40:
                case 0x50:
                case 0x51:
                case 0x52:
                case 0x53:
                case 0x54:
                case 0x55:
                case 0x56:
                case 0x57:
                case 0x58:
                case 0x59:
                case 0x5a:
                    break;
                }
            }
        } else if ((addr & ~0x0fff) == 0x01000) {
            // GS CH
            part = addr >>> 8 & 0x0f;
            if (part == 0) {
                // part10
                part = 9;
            } else if (Integer.compareUnsigned(part, 10) < 0) {
                // part1-9
                part--;
            }
            ch = hdl + _MIDIHDL.channel + part * _CHANNEL.SIZEOF;
            switch (addr & 0xff) {
            case 0x00:
                st8(ch + _CHANNEL.bank, data);
                break;
            case 0x01:
                progchange(hdl, ch, data);
                break;
            case 0x02:
                break;
            case 0x03:
            case 0x04:
            case 0x05:
            case 0x06:
            case 0x07:
            case 0x08:
            case 0x09:
            case 0x0a:
                bit = 1 << (addr - 0x03 & 7);
                if (data == 0) {
                    st8(ch + _CHANNEL.gsrx, ldu8(ch + _CHANNEL.gsrx) & ~bit);
                } else if (data == 1) {
                    st8(ch + _CHANNEL.gsrx, ldu8(ch + _CHANNEL.gsrx) | bit);
                }
                break;
            case 0x0b:
            case 0x0c:
            case 0x0d:
            case 0x0e:
            case 0x0f:
            case 0x10:
            case 0x11:
            case 0x12:
                bit = 1 << (addr - 0x0b & 7);
                if (data == 0) {
                    st8(ch + _CHANNEL.gsrx + 1, ldu8(ch + _CHANNEL.gsrx + 1) & ~bit);
                } else if (data == 1) {
                    st8(ch + _CHANNEL.gsrx + 1, ldu8(ch + _CHANNEL.gsrx + 1) | bit);
                }
                break;
            case 0x15:
                if (data == 0) {
                    st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) & ~Midvoice_h.CHANNEL_RHYTHM);
                } else if (data == 1 || data == 2) {
                    st32(ch + _CHANNEL.flag, ld32(ch + _CHANNEL.flag) | Midvoice_h.CHANNEL_RHYTHM);
                }
                break;
            case 0x16:
                if (data >= 0x28 && data <= 0x58) {
                    st8(ch + _CHANNEL.keyshift, data);
                }
                break;
            case 0x1d:
                st8(ch + _CHANNEL.noterange, data);
                break;
            case 0x1e:
                st8(ch + _CHANNEL.noterange + 1, data);
                break;
            case 0x23:
            case 0x24:
                bit = 1 << (addr - 0x23 & 7);
                if (data == 0) {
                    st8(ch + _CHANNEL.gsrx + 2, ldu8(ch + _CHANNEL.gsrx + 2) & ~bit);
                } else if (data == 1) {
                    st8(ch + _CHANNEL.gsrx + 2, ldu8(ch + _CHANNEL.gsrx + 2) | bit);
                }
                break;
            default:
                break;
            }
        } else {
        }
    }

    public static void longmsg_roland(int hdl, int msg, int size) {
        int addr = 0;
        int data = 0;
        if (Integer.compareUnsigned(size, 10) <= 0) {
            return;
        }
        // GS data set
        if (ldu8(msg + 2) != 0x10 || ldu8(msg + 3) != 0x42 || ldu8(msg + 4) != 0x12) {
            return;
        }
        addr = (ldu8(msg + 5) << 16) + (ldu8(msg + 6) << 8) + ldu8(msg + 7);
        msg += 8;
        size -= 10;
        while (size != 0) {
            size--;
            data = ldu8(msg++) & 0x7f;
            if ((addr & ~0x400000) == 0x7f) {
                // GS reset
                allresetmidi(hdl, 1 == 1 ? 1 : 0);
            } else if ((addr & 0xfff00000) == 0x00400000) {
                rolandcmd4(hdl, addr, data);
            } else if ((addr & 0xfff00000) == 0x00500000) {
                if (ld32(hdl + _MIDIHDL.portb) != 0) {
                    rolandcmd4(ld32(hdl + _MIDIHDL.portb), addr, data);
                }
            }
            // defined(ENABLE_PORTB)
            addr++;
        }
    }

    public static void midiout_longmsg(int hdl, int msg, int size) {
        int id = 0;
        if (hdl == 0 || msg == 0) {
            return;
        }
        if (Integer.compareUnsigned(size, 3) > 0) {
            // (msg[size - 1] == 0xf7)
            id = ldu8(msg + 1);
            if (id == 0x7f) {
                // Universal realtime
                longmsg_uni(hdl, msg, size);
            } else if (id == 0x7e) {
                // GM
                longmsg_gm(hdl, msg, size);
            } else if (id == 0x41) {
                // Roland
                longmsg_roland(hdl, msg, size);
            } else {
            }
        }
    }

    public static int preparepcm(int hdl, int size) {
        int ret = 0;
        int buf = 0;
        int v = 0;
        int vterm = 0;
        int src = 0;
        int srcterm = 0;
        int cnt = 0;
        int pos = 0;
        int rem = 0;
        ret = 0;
        size = Integer.compareUnsigned(size, ld32(hdl + _MIDIHDL.worksize)) < 0 ? size : ld32(hdl + _MIDIHDL.worksize);
        buf = ld32(hdl + _MIDIHDL.sampbuf);
        Libc.memset(buf, 0, size * 2 * 4);
        v = hdl + _MIDIHDL.voice;
        vterm = hdl + 1 * _MIDIHDL.SIZEOF;
        do {
            if (ldu8(v + _VOICE.phase) != Midvoice_h.VOICE_FREE) {
                ret = size;
                cnt = size;
                if ((ldu8(v + _VOICE.phase) & Midvoice_h.VOICE_REL) != 0) {
                    {
                        st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
                    }
                    if (Integer.compareUnsigned(cnt, 20) > 0) {
                        cnt = 20;
                    }
                }
                if ((ldu8(v + _VOICE.flag) & Midvoice_h.VOICE_FIXPITCH) != 0) {
                    pos = ld32(v + _VOICE.samppos) >> 12;
                    src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data) + pos * 2;
                    rem = (ld32(ld32(v + _VOICE.sample) + _INSTLAYER.datasize) >> 12) - pos;
                    if (Integer.compareUnsigned(cnt, rem) < 0) {
                        st32(v + _VOICE.samppos, ld32(v + _VOICE.samppos) + (cnt << 12));
                        srcterm = src + cnt * 2;
                    } else {
                        {
                            st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
                        }
                        srcterm = src + rem * 2;
                    }
                } else {
                    src = ld32(hdl + _MIDIHDL.resampbuf);
                    srcterm = Fn.I_III(ld32(v + _VOICE.resamp)).call(v, src, src + cnt * 2);
                }
                if (src != srcterm) {
                    Fn.V_IIII(ld32(v + _VOICE.mix)).call(v, buf, src, srcterm);
                }
            }
            v += _VOICE.SIZEOF;
        } while (v < vterm);
        return ret;
    }

    public static int midiout_get(int hdl, int samples) {
        int size = 0;
        int buf = 0;
        int bufterm = 0;
        L1: {
            if (hdl == 0 || samples == 0) {
                break L1;
            }
            size = ld32(samples);
            if (size == 0) {
                break L1;
            }
            size = preparepcm(hdl, size);
            if (size == 0) {
                break L1;
            }
            st32(samples, size);
            buf = ld32(hdl + _MIDIHDL.sampbuf);
            bufterm = buf + size * 2 * 4;
            do {
                st32(buf, ld32(buf) >> 12 + 1);
                st32(buf + 4, ld32(buf + 4) >> 12 + 1);
                buf += 8;
            } while (buf < bufterm);
            return ld32(hdl + _MIDIHDL.sampbuf);
        }
        return 0;
    }

    public static int midiout_get16(int hdl, int pcm, int size) {
        int step = 0;
        int buf = 0;
        int l = 0;
        int r = 0;
        if (hdl != 0) {
            while (size != 0) {
                step = preparepcm(hdl, size);
                if (step == 0) {
                    break;
                }
                size -= step;
                buf = ld32(hdl + _MIDIHDL.sampbuf);
                do {
                    l = lds16(pcm);
                    r = lds16(pcm + 2);
                    l += ld32(buf) >> 12 + 1;
                    r += ld32(buf + 4) >> 12 + 1;
                    if (l < -32768) {
                        l = -32768;
                    } else if (l > 32767) {
                        l = 32767;
                    }
                    if (r < -32768) {
                        r = -32768;
                    } else if (r > 32767) {
                        r = 32767;
                    }
                    st16(pcm, (short) l);
                    st16(pcm + 2, (short) r);
                    buf += 8;
                    pcm += 4;
                } while (--step != 0);
            }
        }
        return 0;
    }

    public static int midiout_get32(int hdl, int pcm, int size) {
        int step = 0;
        int buf = 0;
        if (hdl != 0) {
            while (size != 0) {
                step = preparepcm(hdl, size);
                if (step == 0) {
                    break;
                }
                size -= step;
                buf = ld32(hdl + _MIDIHDL.sampbuf);
                do {
                    st32(pcm, ld32(pcm) + (ld32(buf) >> 12 + 1));
                    st32(pcm + 4, ld32(pcm + 4) + (ld32(buf + 4) >> 12 + 1));
                    buf += 8;
                    pcm += 8;
                } while (--step != 0);
            }
        }
        return 0;
    }

    public static void midiout_setgain(int hdl, int gain) {
        if (hdl != 0) {
            if (gain < -16) {
                gain = 16;
            } else if (gain > 8) {
                gain = 8;
            }
            st8(hdl + _MIDIHDL.gain, (byte) gain);
            allvolupdate(hdl);
        }
    }

    public static void midiout_setmoduleid(int hdl, int moduleid) {
        if (hdl != 0) {
            st8(hdl + _MIDIHDL.moduleid, moduleid);
        }
    }

    public static void midiout_setportb(int hdl, int portb) {
        if (hdl != 0) {
            st32(hdl + _MIDIHDL.portb, portb);
        }
    }
}
