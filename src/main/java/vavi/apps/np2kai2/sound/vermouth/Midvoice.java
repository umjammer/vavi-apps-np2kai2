// ported from np2kai: sound/vermouth/midvoice.c

package vavi.apps.np2kai2.sound.vermouth;

import vavi.apps.np2kai2.struct.VOICETRE;
import vavi.apps.np2kai2.struct.VOICEVIB;
import vavi.apps.np2kai2.struct._INSTLAYER;
import vavi.apps.np2kai2.struct._VOICE;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midvoice.c
 */
@SuppressWarnings("unused")
public final class Midvoice {

    private Midvoice() {}

    public static final int resproc = alloc(24, 4);
    public static final int mixproc = alloc(48, 4);

    public static final int fp_mixenv_centre = fn((Fn.V_IIII) Midvoice::mixenv_centre);
    public static final int fp_mixenv_left = fn((Fn.V_IIII) Midvoice::mixenv_left);
    public static final int fp_mixenv_normal = fn((Fn.V_IIII) Midvoice::mixenv_normal);
    public static final int fp_mixenv_right = fn((Fn.V_IIII) Midvoice::mixenv_right);
    public static final int fp_mixnor_centre = fn((Fn.V_IIII) Midvoice::mixnor_centre);
    public static final int fp_mixnor_left = fn((Fn.V_IIII) Midvoice::mixnor_left);
    public static final int fp_mixnor_normal = fn((Fn.V_IIII) Midvoice::mixnor_normal);
    public static final int fp_mixnor_right = fn((Fn.V_IIII) Midvoice::mixnor_right);
    public static final int fp_mixrel_centre = fn((Fn.V_IIII) Midvoice::mixrel_centre);
    public static final int fp_mixrel_left = fn((Fn.V_IIII) Midvoice::mixrel_left);
    public static final int fp_mixrel_normal = fn((Fn.V_IIII) Midvoice::mixrel_normal);
    public static final int fp_mixrel_right = fn((Fn.V_IIII) Midvoice::mixrel_right);
    public static final int fp_resample_loop = fn((Fn.I_III) Midvoice::resample_loop);
    public static final int fp_resample_normal = fn((Fn.I_III) Midvoice::resample_normal);
    public static final int fp_resample_round = fn((Fn.I_III) Midvoice::resample_round);
    public static final int fp_resample_vibloop = fn((Fn.I_III) Midvoice::resample_vibloop);
    public static final int fp_resample_vibrate = fn((Fn.I_III) Midvoice::resample_vibrate);
    public static final int fp_resample_vibround = fn((Fn.I_III) Midvoice::resample_vibround);

    /** initial values of the static data */
    public static void init_() {
        init32(resproc, fp_resample_normal, fp_resample_loop, fp_resample_round, fp_resample_vibrate, fp_resample_vibloop, fp_resample_vibround);
        init32(mixproc, fp_mixnor_normal, fp_mixnor_left, fp_mixnor_right, fp_mixnor_centre, fp_mixenv_normal, fp_mixenv_left, fp_mixenv_right, fp_mixenv_centre, fp_mixrel_normal, fp_mixrel_left, fp_mixrel_right, fp_mixrel_centre);
    }

    /**
     * ---- vibrate
     */
    public static int vibrate_update(int v) {
        int depth = 0;
        int phase = 0;
        int pitch = 0;
        float step = 0;
        depth = ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.vibrate_depth) << 6;
        if (ld32(v + _VOICE.vibrate + VOICEVIB.sweepstep) != 0) {
            st32(v + _VOICE.vibrate + VOICEVIB.sweepcount, ld32(v + _VOICE.vibrate + VOICEVIB.sweepcount) + ld32(v + _VOICE.vibrate + VOICEVIB.sweepstep));
            if (ld32(v + _VOICE.vibrate + VOICEVIB.sweepcount) >= 1 << 16) {
                st32(v + _VOICE.vibrate + VOICEVIB.sweepstep, 0);
            } else {
                depth *= ld32(v + _VOICE.vibrate + VOICEVIB.sweepcount);
                depth >>= 16;
            }
        }
        phase = first(ld32(v + _VOICE.vibrate + VOICEVIB.phase), st32(v + _VOICE.vibrate + VOICEVIB.phase, ld32(v + _VOICE.vibrate + VOICEVIB.phase) + 1));
        phase &= (1 << 6) - 1;
        pitch = lds16(Midtable.vibsin12 + phase * 2) * depth >> 12;
        step = ldf32(v + _VOICE.freqnow) * ldf32(Midtable.bendhtbl + ((pitch >> 6 + 7) + 24) * 4) * ldf32(Midtable.bendltbl + (pitch >> 7 & 0x3f) * 4);
        return (int) (step * (float) (1 << 12));
    }

    public static int resample_vibrate(int v, int dst, int dstterm) {
        int src = 0;
        int dstbreak = 0;
        int pos = 0;
        int step = 0;
        int last = 0;
        int cnt = 0;
        src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data);
        pos = ld32(v + _VOICE.samppos);
        step = ld32(v + _VOICE.sampstep);
        if (step < 0) {
            step *= -1;
        }
        last = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.datasize);
        cnt = ld32(v + _VOICE.vibrate + VOICEVIB.count);
        if (cnt == 0) {
            cnt = ld32(v + _VOICE.vibrate + VOICEVIB.rate);
            step = vibrate_update(v);
            st32(v + _VOICE.sampstep, step);
        }
        dstbreak = dst + cnt * 2;
        if (dstbreak < dstterm) {
            do {
                do {
                    {
                        int dat1 = 0;
                        int dat2 = 0;
                        int _div = 0;
                        dat1 = lds16(src + (pos >> 12) * 2);
                        _div = pos & (1 << 12) - 1;
                        if (_div != 0) {
                            dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                            dat1 += (dat2 - dat1) * _div >> 12;
                        }
                        st16(dst, (short) dat1);
                    }
                    dst += 2;
                    pos += step;
                    if (pos > last) {
                        {
                            st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
                        }
                        return dst;
                    }
                } while (dst < dstbreak);
                step = vibrate_update(v);
                cnt = ld32(v + _VOICE.vibrate + VOICEVIB.rate);
                dstbreak += cnt * 2;
            } while (dstbreak < dstterm);
            st32(v + _VOICE.sampstep, step);
        }
        st32(v + _VOICE.vibrate + VOICEVIB.count, cnt - (dstterm - dst) / 2);
        do {
            {
                int dat1 = 0;
                int dat2 = 0;
                int _div = 0;
                dat1 = lds16(src + (pos >> 12) * 2);
                _div = pos & (1 << 12) - 1;
                if (_div != 0) {
                    dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                    dat1 += (dat2 - dat1) * _div >> 12;
                }
                st16(dst, (short) dat1);
            }
            dst += 2;
            pos += step;
            if (pos > last) {
                {
                    st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
                }
                return dst;
            }
        } while (dst < dstterm);
        st32(v + _VOICE.samppos, pos);
        return dst;
    }

    public static int resample_vibloop(int v, int dst, int dstterm) {
        int src = 0;
        int dstbreak = 0;
        int pos = 0;
        int step = 0;
        int last = 0;
        int cnt = 0;
        src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data);
        pos = ld32(v + _VOICE.samppos);
        step = ld32(v + _VOICE.sampstep);
        last = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopend);
        cnt = ld32(v + _VOICE.vibrate + VOICEVIB.count);
        if (cnt == 0) {
            step = vibrate_update(v);
            cnt = ld32(v + _VOICE.vibrate + VOICEVIB.rate);
            st32(v + _VOICE.sampstep, step);
        }
        dstbreak = dst + cnt * 2;
        if (dstbreak < dstterm) {
            do {
                do {
                    {
                        int dat1 = 0;
                        int dat2 = 0;
                        int _div = 0;
                        dat1 = lds16(src + (pos >> 12) * 2);
                        _div = pos & (1 << 12) - 1;
                        if (_div != 0) {
                            dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                            dat1 += (dat2 - dat1) * _div >> 12;
                        }
                        st16(dst, (short) dat1);
                    }
                    dst += 2;
                    pos += step;
                    if (pos > last) {
                        pos -= last - ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopstart);
                    }
                } while (dst < dstbreak);
                step = vibrate_update(v);
                cnt = ld32(v + _VOICE.vibrate + VOICEVIB.rate);
                dstbreak += cnt * 2;
            } while (dstbreak < dstterm);
            st32(v + _VOICE.sampstep, step);
        }
        st32(v + _VOICE.vibrate + VOICEVIB.count, cnt - (dstterm - dst) / 2);
        do {
            {
                int dat1 = 0;
                int dat2 = 0;
                int _div = 0;
                dat1 = lds16(src + (pos >> 12) * 2);
                _div = pos & (1 << 12) - 1;
                if (_div != 0) {
                    dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                    dat1 += (dat2 - dat1) * _div >> 12;
                }
                st16(dst, (short) dat1);
            }
            dst += 2;
            pos += step;
            if (pos > last) {
                pos -= last - ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopstart);
            }
        } while (dst < dstterm);
        st32(v + _VOICE.samppos, pos);
        return dst;
    }

    public static int resample_vibround(int v, int dst, int dstterm) {
        int src = 0;
        int dstbreak = 0;
        int pos = 0;
        int step = 0;
        int start = 0;
        int last = 0;
        int cnt = 0;
        int stepsign = 0;
        int backward = 0;
        src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data);
        pos = ld32(v + _VOICE.samppos);
        step = ld32(v + _VOICE.sampstep);
        start = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopstart);
        last = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopend);
        cnt = ld32(v + _VOICE.vibrate + VOICEVIB.count);
        if (cnt == 0) {
            cnt = ld32(v + _VOICE.vibrate + VOICEVIB.rate);
            stepsign = step < 0 ? 1 : 0;
            step = vibrate_update(v);
            if (stepsign != 0) {
                step = 0 - step;
            }
            st32(v + _VOICE.sampstep, step);
        }
        dstbreak = dst + cnt * 2;
        backward = step < 0 ? 1 : 0;
        if (dstbreak < dstterm) {
            do {
                do {
                    {
                        int dat1 = 0;
                        int dat2 = 0;
                        int _div = 0;
                        dat1 = lds16(src + (pos >> 12) * 2);
                        _div = pos & (1 << 12) - 1;
                        if (_div != 0) {
                            dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                            dat1 += (dat2 - dat1) * _div >> 12;
                        }
                        st16(dst, (short) dat1);
                    }
                    dst += 2;
                    pos += step;
                    if (backward == 0) {
                        if (pos > last) {
                            pos = last - (pos - last);
                            step *= -1;
                            backward = 1 == 1 ? 1 : 0;
                        }
                    } else {
                        if (pos < start) {
                            pos = start + (start - pos);
                            step *= -1;
                            backward = 1 == 0 ? 1 : 0;
                        }
                    }
                } while (dst < dstbreak);
                step = backward != 0 ? 0 - vibrate_update(v) : vibrate_update(v);
                cnt = ld32(v + _VOICE.vibrate + VOICEVIB.rate);
                dstbreak += cnt * 2;
            } while (dstbreak < dstterm);
        }
        st32(v + _VOICE.vibrate + VOICEVIB.count, cnt - (dstterm - dst) / 2);
        do {
            {
                int dat1 = 0;
                int dat2 = 0;
                int _div = 0;
                dat1 = lds16(src + (pos >> 12) * 2);
                _div = pos & (1 << 12) - 1;
                if (_div != 0) {
                    dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                    dat1 += (dat2 - dat1) * _div >> 12;
                }
                st16(dst, (short) dat1);
            }
            dst += 2;
            pos += step;
            if (backward == 0) {
                if (pos > last) {
                    pos = last - (pos - last);
                    step *= -1;
                    backward = 1 == 1 ? 1 : 0;
                }
            } else {
                if (pos < start) {
                    pos = start + (start - pos);
                    step *= -1;
                    backward = 1 == 0 ? 1 : 0;
                }
            }
        } while (dst < dstterm);
        st32(v + _VOICE.samppos, pos);
        st32(v + _VOICE.sampstep, step);
        return dst;
    }

    /**
     * ---- normal
     */
    public static int resample_normal(int v, int dst, int dstterm) {
        int src = 0;
        int pos = 0;
        int step = 0;
        int last = 0;
        src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data);
        pos = ld32(v + _VOICE.samppos);
        step = ld32(v + _VOICE.sampstep);
        if (step < 0) {
            step *= -1;
        }
        last = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.datasize);
        do {
            {
                int dat1 = 0;
                int dat2 = 0;
                int _div = 0;
                dat1 = lds16(src + (pos >> 12) * 2);
                _div = pos & (1 << 12) - 1;
                if (_div != 0) {
                    dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                    dat1 += (dat2 - dat1) * _div >> 12;
                }
                st16(dst, (short) dat1);
            }
            dst += 2;
            pos += step;
            if (pos > last) {
                {
                    st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
                }
                return dst;
            }
        } while (dst < dstterm);
        st32(v + _VOICE.samppos, pos);
        return dst;
    }

    public static int resample_loop(int v, int dst, int dstterm) {
        int src = 0;
        int pos = 0;
        int step = 0;
        int last = 0;
        src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data);
        pos = ld32(v + _VOICE.samppos);
        step = ld32(v + _VOICE.sampstep);
        last = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopend);
        do {
            {
                int dat1 = 0;
                int dat2 = 0;
                int _div = 0;
                dat1 = lds16(src + (pos >> 12) * 2);
                _div = pos & (1 << 12) - 1;
                if (_div != 0) {
                    dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                    dat1 += (dat2 - dat1) * _div >> 12;
                }
                st16(dst, (short) dat1);
            }
            dst += 2;
            pos += step;
            if (pos > last) {
                pos -= last - ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopstart);
            }
        } while (dst < dstterm);
        st32(v + _VOICE.samppos, pos);
        return dst;
    }

    public static int resample_round(int v, int dst, int dstterm) {
        int src = 0;
        int pos = 0;
        int step = 0;
        int start = 0;
        int last = 0;
        int goto1 = 0;
        G1: for (;;) {
            switch (goto1) {
            case 0:
                src = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.data);
                pos = ld32(v + _VOICE.samppos);
                step = ld32(v + _VOICE.sampstep);
                start = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopstart);
                last = ld32(ld32(v + _VOICE.sample) + _INSTLAYER.loopend);
                if (step < 0) {
                    goto1 = 2;
                    continue G1;
                }
            case 1:
                do {
                    {
                        int dat1 = 0;
                        int dat2 = 0;
                        int _div = 0;
                        dat1 = lds16(src + (pos >> 12) * 2);
                        _div = pos & (1 << 12) - 1;
                        if (_div != 0) {
                            dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                            dat1 += (dat2 - dat1) * _div >> 12;
                        }
                        st16(dst, (short) dat1);
                    }
                    dst += 2;
                    pos += step;
                    if (pos > last) {
                        pos = last - (pos - last);
                        step *= -1;
                        if (dst < dstterm) {
                            goto1 = 2;
                            continue G1;
                        }
                    }
                } while (dst < dstterm);
                goto1 = 3;
                continue G1;
            case 2:
                do {
                    {
                        int dat1 = 0;
                        int dat2 = 0;
                        int _div = 0;
                        dat1 = lds16(src + (pos >> 12) * 2);
                        _div = pos & (1 << 12) - 1;
                        if (_div != 0) {
                            dat2 = lds16(src + ((pos >> 12) + 1) * 2);
                            dat1 += (dat2 - dat1) * _div >> 12;
                        }
                        st16(dst, (short) dat1);
                    }
                    dst += 2;
                    pos += step;
                    if (pos < start) {
                        pos = start + (start - pos);
                        step *= -1;
                        if (dst < dstterm) {
                            goto1 = 1;
                            continue G1;
                        }
                    }
                } while (dst < dstterm);
            case 3:
                st32(v + _VOICE.samppos, pos);
                st32(v + _VOICE.sampstep, step);
                return dst;
            }
        }
    }

    public static int envlope_setphase(int v, int phase) {
        do {
            if (phase >= 6) {
                {
                    st8(v + _VOICE.phase, Midvoice_h.VOICE_FREE);
                }
                return 1;
            }
            if ((ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.mode) & Midinst_h.MODE_ENVELOPE) != 0) {
                if ((ldu8(v + _VOICE.phase) & (Midvoice_h.VOICE_ON | Midvoice_h.VOICE_SUSTAIN)) != 0) {
                    if (phase >= 3) {
                        st32(v + _VOICE.envstep, 0);
                        return 0;
                    }
                }
            }
            phase += 1;
        } while (ld32(v + _VOICE.envvol) == ld32(ld32(v + _VOICE.sample) + _INSTLAYER.envpostbl + (phase - 1) * 4));
        st32(v + _VOICE.envphase, phase);
        st32(v + _VOICE.envterm, ld32(ld32(v + _VOICE.sample) + _INSTLAYER.envpostbl + (phase - 1) * 4));
        st32(v + _VOICE.envstep, ld32(ld32(v + _VOICE.sample) + _INSTLAYER.envratetbl + (phase - 1) * 4));
        if (ld32(v + _VOICE.envterm) < ld32(v + _VOICE.envvol)) {
            st32(v + _VOICE.envstep, ld32(v + _VOICE.envstep) * -1);
        }
        return 0;
    }

    public static void envelope_updates(int v) {
        int envl = 0;
        int envr = 0;
        int vol = 0;
        envl = ld32(v + _VOICE.volleft);
        if ((ldu8(v + _VOICE.flag) & Midvoice_h.VOICE_MIXMASK) == Midvoice_h.VOICE_MIXNORMAL) {
            envr = ld32(v + _VOICE.volright);
            if (ld32(v + _VOICE.tremolo + VOICETRE.step) != 0) {
                envl *= ld32(v + _VOICE.tremolo + VOICETRE.volume);
                envl >>= 12;
                envr *= ld32(v + _VOICE.tremolo + VOICETRE.volume);
                envr >>= 12;
            }
            if ((ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.mode) & Midinst_h.MODE_ENVELOPE) != 0) {
                vol = lds16(Midtable.voltbl12 + (ld32(v + _VOICE.envvol) >> 7 + 9 + 1) * 2);
                envl *= vol;
                envl >>= 12;
                envr *= vol;
                envr >>= 12;
            }
            envl >>= 16 - 12;
            if (envl > (1 << 12 + 1) - 1) {
                envl = (1 << 12 + 1) - 1;
            }
            st32(v + _VOICE.envleft, envl);
            envr >>= 16 - 12;
            if (envr > (1 << 12 + 1) - 1) {
                envr = (1 << 12 + 1) - 1;
            }
            st32(v + _VOICE.envright, envr);
        } else {
            if (ld32(v + _VOICE.tremolo + VOICETRE.step) != 0) {
                envl *= ld32(v + _VOICE.tremolo + VOICETRE.volume);
                envl >>= 12;
            }
            if ((ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.mode) & Midinst_h.MODE_ENVELOPE) != 0) {
                envl *= lds16(Midtable.voltbl12 + (ld32(v + _VOICE.envvol) >> 7 + 9 + 1) * 2);
                envl >>= 12;
            }
            envl >>= 16 - 12;
            if (envl > (1 << 12 + 1) - 1) {
                envl = (1 << 12 + 1) - 1;
            }
            st32(v + _VOICE.envleft, envl);
        }
    }

    public static void tremolo_update(int v) {
        int depth = 0;
        int cnt = 0;
        int vol = 0;
        int pos = 0;
        depth = ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.tremolo_depth) << 8;
        if (ld32(v + _VOICE.tremolo + VOICETRE.sweepstep) != 0) {
            st32(v + _VOICE.tremolo + VOICETRE.sweepcount, ld32(v + _VOICE.tremolo + VOICETRE.sweepcount) + ld32(v + _VOICE.tremolo + VOICETRE.sweepstep));
            if (ld32(v + _VOICE.tremolo + VOICETRE.sweepcount) < 1 << 16) {
                depth *= ld32(v + _VOICE.tremolo + VOICETRE.sweepcount);
                depth >>= 16;
            } else {
                st32(v + _VOICE.tremolo + VOICETRE.sweepstep, 0);
            }
        }
        st32(v + _VOICE.tremolo + VOICETRE.count, ld32(v + _VOICE.tremolo + VOICETRE.count) + ld32(v + _VOICE.tremolo + VOICETRE.step));
        cnt = ld32(v + _VOICE.tremolo + VOICETRE.count) >> 5;
        pos = cnt & (1 << 9 - 2) - 1;
        if ((cnt & 1 << 9 - 2) != 0) {
            pos ^= (1 << 9 - 2) - 1;
        }
        vol = lds16(Midtable.envsin12q + pos * 2);
        if ((cnt & 1 << 9 - 1) != 0) {
            vol = 0 - vol;
        }
        st32(v + _VOICE.tremolo + VOICETRE.volume, (1 << 12) - (vol * depth >> 2 + 8 + 8));
    }

    public static int envelope_update(int v) {
        if (ld32(v + _VOICE.envstep) != 0) {
            st32(v + _VOICE.envvol, ld32(v + _VOICE.envvol) + ld32(v + _VOICE.envstep));
            if (ld32(v + _VOICE.envstep) < 0 && ld32(v + _VOICE.envvol) <= ld32(v + _VOICE.envterm) || ld32(v + _VOICE.envstep) > 0 && ld32(v + _VOICE.envvol) >= ld32(v + _VOICE.envterm)) {
                st32(v + _VOICE.envvol, ld32(v + _VOICE.envterm));
                if (envlope_setphase(v, ld32(v + _VOICE.envphase)) != 0) {
                    return 1;
                }
                if (ld32(v + _VOICE.envstep) == 0) {
                    voice_setmix(v);
                }
            }
        }
        if (ld32(v + _VOICE.tremolo + VOICETRE.step) != 0) {
            tremolo_update(v);
        }
        envelope_updates(v);
        return 0;
    }

    /**
     * ---- release
     */
    public static void mixrel_normal(int v, int dst, int src, int srcterm) {
        int samples = 0;
        int voll = 0;
        int rell = 0;
        int volr = 0;
        int relr = 0;
        int s = 0;
        samples = (srcterm - src) / 2;
        voll = ld32(v + _VOICE.envleft) << 6;
        rell = -(voll / samples);
        if (rell == 0) {
            rell = -1;
        }
        volr = ld32(v + _VOICE.envright) << 6;
        relr = -(volr / samples);
        if (relr == 0) {
            relr = -1;
        }
        do {
            s = lds16((src += 2) - 2);
            voll += rell;
            if (voll > 0) {
                st32(dst, ld32(dst) + s * (voll >> 6));
            }
            volr += relr;
            if (volr > 0) {
                st32(dst + 4, ld32(dst + 4) + s * (volr >> 6));
            }
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixrel_left(int v, int dst, int src, int srcterm) {
        int vol = 0;
        int rel = 0;
        int s = 0;
        vol = ld32(v + _VOICE.envleft) << 6;
        rel = -(vol / ((srcterm - src) / 2));
        if (rel == 0) {
            rel = -1;
        }
        do {
            vol += rel;
            if (vol <= 0) {
                break;
            }
            s = lds16((src += 2) - 2);
            st32(dst, ld32(dst) + s * (vol >> 6));
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixrel_right(int v, int dst, int src, int srcterm) {
        mixrel_left(v, dst + 4, src, srcterm);
    }

    public static void mixrel_centre(int v, int dst, int src, int srcterm) {
        int vol = 0;
        int rel = 0;
        int s = 0;
        int d = 0;
        vol = ld32(v + _VOICE.envleft) << 6;
        rel = -(vol / ((srcterm - src) / 2));
        if (rel == 0) {
            rel = -1;
        }
        do {
            vol += rel;
            if (vol <= 0) {
                break;
            }
            s = lds16((src += 2) - 2);
            d = s * (vol >> 6);
            st32(dst, ld32(dst) + d);
            st32(dst + 4, ld32(dst + 4) + d);
            dst += 8;
        } while (src < srcterm);
    }

    /**
     * ---- normal
     */
    public static void mixnor_normal(int v, int dst, int src, int srcterm) {
        int voll = 0;
        int volr = 0;
        int s = 0;
        voll = ld32(v + _VOICE.envleft);
        volr = ld32(v + _VOICE.envright);
        do {
            s = lds16((src += 2) - 2);
            st32(dst, ld32(dst) + s * voll);
            st32(dst + 4, ld32(dst + 4) + s * volr);
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixnor_left(int v, int dst, int src, int srcterm) {
        int vol = 0;
        int s = 0;
        vol = ld32(v + _VOICE.envleft);
        do {
            s = lds16((src += 2) - 2);
            st32(dst, ld32(dst) + s * vol);
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixnor_right(int v, int dst, int src, int srcterm) {
        int vol = 0;
        int s = 0;
        vol = ld32(v + _VOICE.envleft);
        do {
            s = lds16((src += 2) - 2);
            st32(dst + 4, ld32(dst + 4) + s * vol);
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixnor_centre(int v, int dst, int src, int srcterm) {
        int vol = 0;
        int s = 0;
        int d = 0;
        vol = ld32(v + _VOICE.envleft);
        do {
            s = lds16((src += 2) - 2);
            d = s * vol;
            st32(dst, ld32(dst) + d);
            st32(dst + 4, ld32(dst + 4) + d);
            dst += 8;
        } while (src < srcterm);
    }

    /**
     * ---- env
     */
    public static void mixenv_normal(int v, int dst, int src, int srcterm) {
        int cnt = 0;
        int voll = 0;
        int volr = 0;
        int srcbreak = 0;
        int s = 0;
        cnt = ld32(v + _VOICE.envcount);
        if (cnt == 0) {
            cnt = 22;
            if (envelope_update(v) != 0) {
                return;
            }
        }
        voll = ld32(v + _VOICE.envleft);
        volr = ld32(v + _VOICE.envright);
        srcbreak = src + cnt * 2;
        if (srcbreak < srcterm) {
            do {
                do {
                    s = lds16((src += 2) - 2);
                    st32(dst, ld32(dst) + s * voll);
                    st32(dst + 4, ld32(dst + 4) + s * volr);
                    dst += 8;
                } while (src < srcbreak);
                cnt = 22;
                if (envelope_update(v) != 0) {
                    return;
                }
                voll = ld32(v + _VOICE.envleft);
                volr = ld32(v + _VOICE.envright);
                srcbreak = src + cnt * 2;
            } while (srcbreak < srcterm);
        }
        st32(v + _VOICE.envcount, cnt - (srcterm - src) / 2);
        do {
            s = lds16((src += 2) - 2);
            st32(dst, ld32(dst) + s * voll);
            st32(dst + 4, ld32(dst + 4) + s * volr);
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixenv_left(int v, int dst, int src, int srcterm) {
        int cnt = 0;
        int vol = 0;
        int srcbreak = 0;
        int s = 0;
        cnt = ld32(v + _VOICE.envcount);
        if (cnt == 0) {
            cnt = 22;
            if (envelope_update(v) != 0) {
                return;
            }
        }
        vol = ld32(v + _VOICE.envleft);
        srcbreak = src + cnt * 2;
        if (srcbreak < srcterm) {
            do {
                do {
                    s = lds16((src += 2) - 2);
                    st32(dst, ld32(dst) + s * vol);
                    dst += 8;
                } while (src < srcbreak);
                cnt = 22;
                if (envelope_update(v) != 0) {
                    return;
                }
                vol = ld32(v + _VOICE.envleft);
                srcbreak = src + cnt * 2;
            } while (srcbreak < srcterm);
        }
        st32(v + _VOICE.envcount, cnt - (srcterm - src) / 2);
        do {
            s = lds16((src += 2) - 2);
            st32(dst, ld32(dst) + s * vol);
            dst += 8;
        } while (src < srcterm);
    }

    public static void mixenv_right(int v, int dst, int src, int srcterm) {
        mixenv_left(v, dst + 4, src, srcterm);
    }

    public static void mixenv_centre(int v, int dst, int src, int srcterm) {
        int cnt = 0;
        int vol = 0;
        int srcbreak = 0;
        int s = 0;
        int d = 0;
        cnt = ld32(v + _VOICE.envcount);
        if (cnt == 0) {
            cnt = 22;
            if (envelope_update(v) != 0) {
                return;
            }
        }
        vol = ld32(v + _VOICE.envleft);
        srcbreak = src + cnt * 2;
        if (srcbreak < srcterm) {
            do {
                do {
                    s = lds16((src += 2) - 2);
                    d = s * vol;
                    st32(dst, ld32(dst) + d);
                    st32(dst + 4, ld32(dst + 4) + d);
                    dst += 8;
                } while (src < srcbreak);
                cnt = 22;
                if (envelope_update(v) != 0) {
                    return;
                }
                vol = ld32(v + _VOICE.envleft);
                srcbreak = src + cnt * 2;
            } while (srcbreak < srcterm);
        }
        st32(v + _VOICE.envcount, cnt - (srcterm - src) / 2);
        do {
            s = lds16((src += 2) - 2);
            d = s * vol;
            st32(dst, ld32(dst) + d);
            st32(dst + 4, ld32(dst + 4) + d);
            dst += 8;
        } while (src < srcterm);
    }

    public static void voice_setphase(int v, int phase) {
        int proc = 0;
        int mode = 0;
        st8(v + _VOICE.phase, phase);
        proc = ld32(v + _VOICE.vibrate + VOICEVIB.rate) != 0 ? 3 : 0;
        mode = ldu8(ld32(v + _VOICE.sample) + _INSTLAYER.mode);
        if ((mode & Midinst_h.MODE_LOOPING) != 0 && ((mode & Midinst_h.MODE_ENVELOPE) != 0 || (phase & (Midvoice_h.VOICE_ON | Midvoice_h.VOICE_SUSTAIN)) != 0)) {
            proc++;
            if ((mode & Midinst_h.MODE_PINGPONG) != 0) {
                proc++;
            }
        }
        st32(v + _VOICE.resamp, ld32(resproc + proc * 4));
    }

    public static void voice_setmix(int v) {
        int proc = 0;
        proc = ldu8(v + _VOICE.flag) & Midvoice_h.VOICE_MIXMASK;
        if ((ldu8(v + _VOICE.phase) & Midvoice_h.VOICE_REL) == 0) {
            if (ld32(v + _VOICE.envstep) != 0 || ld32(v + _VOICE.tremolo + VOICETRE.step) != 0) {
                proc += 1 << 2;
            }
        } else {
            proc += 2 << 2;
        }
        st32(v + _VOICE.mix, ld32(mixproc + proc * 4));
    }
}
