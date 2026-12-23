// ported from np2kai: sound/vermouth/midinst.c

package vavi.apps.np2kai2.sound.vermouth;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.GUSHEAD;
import vavi.apps.np2kai2.struct.GUSWAVE;
import vavi.apps.np2kai2.struct.MIDIOUTLAEXPARAM;
import vavi.apps.np2kai2.struct._INSTLAYER;
import vavi.apps.np2kai2.struct._INSTRUMENT;
import vavi.apps.np2kai2.struct._MIDIMOD;
import vavi.apps.np2kai2.struct._TONECFG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midinst.c
 */
@SuppressWarnings("unused")
public final class Midinst {

    private Midinst() {}

    /**
     * ---- load
     */
    public static final int ext_pat = alloc(5, 4);
    public static final int sig_GF1PATCH100 = alloc(12, 4);
    public static final int sig_GF1PATCH110 = alloc(12, 4);
    public static final int sig_ID000002 = alloc(10, 4);
    public static final int str_question6 = alloc(7, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(ext_pat, ".pat");
        stz(sig_GF1PATCH100, "GF1PATCH100");
        stz(sig_GF1PATCH110, "GF1PATCH110");
        stz(sig_ID000002, "ID#000002");
        stz(str_question6, "??????");
    }

    public static int downsamp(int dst, int src, int count, int mrate) {
        int rem = 0;
        int pcm = 0;
        rem = 1 << 9;
        pcm = 0;
        do {
            if (rem > mrate) {
                rem -= mrate;
                pcm += lds16((src += 2) - 2) * mrate;
            } else {
                pcm += lds16(src) * rem;
                pcm >>= 9;
                st16((dst += 2) - 2, (short) pcm);
                pcm = mrate - rem;
                rem = (1 << 9) - pcm;
                pcm *= lds16((src += 2) - 2);
            }
        } while (--count != 0);
        if (rem != 1 << 9) {
            st16((dst += 2) - 2, (short) (pcm >> 9));
        }
        return dst;
    }

    public static int upsamp(int dst, int src, int count, int mrate) {
        int rem = 0;
        int tmp = 0;
        int pcm = 0;
        int dat = 0;
        rem = 0;
        pcm = 0;
        do {
            tmp = (1 << 9) - rem;
            if (tmp >= 0) {
                dat = pcm * rem;
                pcm = lds16((src += 2) - 2);
                dat += pcm * tmp;
                dat >>= 9;
                st16((dst += 2) - 2, (short) dat);
                rem = mrate - tmp;
                count--;
            }
            while (rem >= 1 << 9) {
                rem -= 1 << 9;
                st16((dst += 2) - 2, (short) pcm);
            }
        } while (count != 0);
        if (rem != 0) {
            st16((dst += 2) - 2, (short) (rem >> 9));
        }
        return dst;
    }

    public static void resample(int mod, int inst, int freq) {
        int mrate = 0;
        int orgcnt = 0;
        int newcnt = 0;
        int dst = 0;
        int dstterm = 0;
        mrate = (int) ((float) (1 << 9) * (float) (ld32(mod + _MIDIMOD.samprate) & 0xffffffffL) / (float) ld32(inst + _INSTLAYER.samprate) * (float) ld32(inst + _INSTLAYER.freqroot) / (float) freq);
        if (mrate != 1 << 9) {
            orgcnt = ld32(inst + _INSTLAYER.datasize) >> 12;
            newcnt = orgcnt * mrate + (1 << 9) - 1 >> 9;
            dst = Libc.malloc((newcnt + 1) * 2);
            if (dst == 0) {
                return;
            }
            st16(dst + newcnt * 2, 0);
            if (mrate > 1 << 9) {
                dstterm = upsamp(dst, ld32(inst + _INSTLAYER.data), orgcnt, mrate);
            } else {
                dstterm = downsamp(dst, ld32(inst + _INSTLAYER.data), orgcnt, mrate);
            }
            st32(inst + _INSTLAYER.datasize, newcnt << 12);
            st32(inst + _INSTLAYER.loopstart, 0);
            st32(inst + _INSTLAYER.loopend, newcnt << 12);
            Libc.free(ld32(inst + _INSTLAYER.data));
            st32(inst + _INSTLAYER.data, dst);
        }
        st32(inst + _INSTLAYER.samprate, 0);
    }

    public static int inst_create(int mod, int cfg) {
        final int fp = enter(8528);
        final int filename = fp + 0;
        final int path = fp + 4096;
        int fh = 0;
        int ret = 0;
        final int head = fp + 8192;
        int layers = 0;
        int size = 0;
        int layer = 0;
        final int wave = fp + 8432;
        int i = 0;
        int dat = 0;
        int tmp = 0;
        int d = 0;
        int p = 0;
        int q = 0;
        int cnt = 0;
        L3: {
            L2: {
                L1: {
                    if (ld32(cfg + _TONECFG.name) == 0) {
                        break L3;
                    }
                    Milstr.milutf8_ncpy(filename, ld32(cfg + _TONECFG.name), 4096 / 1);
                    Dosio.file_cutext(filename);
                    Dosio.file_catname(filename, ext_pat, 4096 / 1);
                    if (Midimod.midimod_getfile(mod, filename, path, 4096 / 1) != Common_h.SUCCESS) {
                        break L3;
                    }
                    fh = Dosio.file_open(path);
                    if (fh == 0) {
                        // TRACEOUT(("not found: %s", path));
                        break L3;
                    }
                    // head check
                    if (Dosio.file_read(fh, head, GUSHEAD.SIZEOF) != GUSHEAD.SIZEOF && Libc.memcmp(head + GUSHEAD.sig, sig_GF1PATCH100, 12) != 0 && Libc.memcmp(head + GUSHEAD.sig, sig_GF1PATCH110, 12) != 0 && Libc.memcmp(head + GUSHEAD.id, sig_ID000002, 10) != 0 && ldu8(head + GUSHEAD.instruments) != 0 && ldu8(head + GUSHEAD.instruments) != 1 && ldu8(head + GUSHEAD.layers) != 0 && ldu8(head + GUSHEAD.layers) != 1) {
                        break L2;
                    }
                    layers = ldu8(head + GUSHEAD.layersamples);
                    if (layers == 0) {
                        break L2;
                    }
                    size = _INSTRUMENT.SIZEOF + layers * _INSTLAYER.SIZEOF;
                    ret = Libc.malloc(size);
                    if (ret == 0) {
                        break L2;
                    }
                    Libc.memset(ret, 0, size);
                    layer = ret + 1 * _INSTRUMENT.SIZEOF;
                    st32(ret + _INSTRUMENT.layers, layers);
                    if (ldu8(cfg + _TONECFG.note) != Midimod_h.TONECFG_VARIABLE) {
                        st32(ret + _INSTRUMENT.freq, ld32(Midtable.ver_freq_table + ldu8(cfg + _TONECFG.note) * 4));
                    }
                    do {
                        int fractions = 0;
                        if (Dosio.file_read(fh, wave, GUSWAVE.SIZEOF) != GUSWAVE.SIZEOF) {
                            break L1;
                        }
                        fractions = ldu8(wave + GUSWAVE.fractions);
                        st32(layer + _INSTLAYER.datasize, ldu8(wave + GUSWAVE.datasize) | ldu8(wave + GUSWAVE.datasize + 1) << 8 | ldu8(wave + GUSWAVE.datasize + 2) << 16 | ldu8(wave + GUSWAVE.datasize + 3) << 24);
                        st32(layer + _INSTLAYER.loopstart, ldu8(wave + GUSWAVE.loopstart) | ldu8(wave + GUSWAVE.loopstart + 1) << 8 | ldu8(wave + GUSWAVE.loopstart + 2) << 16 | ldu8(wave + GUSWAVE.loopstart + 3) << 24);
                        st32(layer + _INSTLAYER.loopend, ldu8(wave + GUSWAVE.loopend) | ldu8(wave + GUSWAVE.loopend + 1) << 8 | ldu8(wave + GUSWAVE.loopend + 2) << 16 | ldu8(wave + GUSWAVE.loopend + 3) << 24);
                        st32(layer + _INSTLAYER.samprate, ldu8(wave + GUSWAVE.samprate) | ldu8(wave + GUSWAVE.samprate + 1) << 8);
                        st32(layer + _INSTLAYER.freqlow, ldu8(wave + GUSWAVE.freqlow) | ldu8(wave + GUSWAVE.freqlow + 1) << 8 | ldu8(wave + GUSWAVE.freqlow + 2) << 16 | ldu8(wave + GUSWAVE.freqlow + 3) << 24);
                        st32(layer + _INSTLAYER.freqhigh, ldu8(wave + GUSWAVE.freqhigh) | ldu8(wave + GUSWAVE.freqhigh + 1) << 8 | ldu8(wave + GUSWAVE.freqhigh + 2) << 16 | ldu8(wave + GUSWAVE.freqhigh + 3) << 24);
                        st32(layer + _INSTLAYER.freqroot, ldu8(wave + GUSWAVE.freqroot) | ldu8(wave + GUSWAVE.freqroot + 1) << 8 | ldu8(wave + GUSWAVE.freqroot + 2) << 16 | ldu8(wave + GUSWAVE.freqroot + 3) << 24);
                        if (ldu8(cfg + _TONECFG.pan) == Midimod_h.TONECFG_VARIABLE) {
                            st8(layer + _INSTLAYER.panpot, ldu8(wave + GUSWAVE.balance) * 8 + 4 & 0x7f);
                        } else {
                            st8(layer + _INSTLAYER.panpot, ldu8(cfg + _TONECFG.pan) & 0x7f);
                        }
                        if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_LOOPING) != 0) {
                            st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) | Midinst_h.MODE_SUSTAIN);
                        }
                        if ((ldu8(cfg + _TONECFG.flag) & Midimod_h.TONECFG_NOLOOP) != 0) {
                            st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) & ~(Midinst_h.MODE_SUSTAIN | Midinst_h.MODE_LOOPING | Midinst_h.MODE_PINGPONG | Midinst_h.MODE_REVERSE));
                        }
                        if ((ldu8(cfg + _TONECFG.flag) & Midimod_h.TONECFG_NOENV) != 0) {
                            st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) & ~Midinst_h.MODE_ENVELOPE);
                        } else if ((ldu8(cfg + _TONECFG.flag) & Midimod_h.TONECFG_KEEPENV) == 0) {
                            if ((ldu8(wave + GUSWAVE.mode) & (Midinst_h.MODE_LOOPING | Midinst_h.MODE_PINGPONG | Midinst_h.MODE_REVERSE)) != 0) {
                                if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_SUSTAIN) == 0 || Libc.memcmp(wave + GUSWAVE.env, str_question6, 6) == 0 || ldu8(wave + GUSWAVE.envpos + 5) >= 100) {
                                    st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) & ~Midinst_h.MODE_ENVELOPE);
                                }
                            } else {
                                st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) & ~(Midinst_h.MODE_SUSTAIN | Midinst_h.MODE_ENVELOPE));
                            }
                        }
                        for (i = 0; i < 6; i++) {
                            int sft = 0;
                            sft = (ldu8(wave + GUSWAVE.env + i) >> 6 ^ 3) * 3;
                            st32(layer + _INSTLAYER.envratetbl + i * 4, Integer.divideUnsigned(((ldu8(wave + GUSWAVE.env + i) & 0x3f) << sft) * 44100, ld32(mod + _MIDIMOD.samprate)) * 22 << 3 + 1);
                            st32(layer + _INSTLAYER.envpostbl + i * 4, ldu8(wave + GUSWAVE.envpos + i) << 7 + 9);
                        }
                        if (ldu8(wave + GUSWAVE.tre_rate) != 0 && ldu8(wave + GUSWAVE.tre_depth) != 0) {
                            st32(layer + _INSTLAYER.tremolo_step, Integer.divideUnsigned(22 * ldu8(wave + GUSWAVE.tre_rate) << 9 + 5, 38 * ld32(mod + _MIDIMOD.samprate)));
                            if (ldu8(wave + GUSWAVE.tre_sweep) != 0) {
                                st32(layer + _INSTLAYER.tremolo_sweep, Integer.divideUnsigned(22 * 38 << 16, ldu8(wave + GUSWAVE.tre_sweep) * ld32(mod + _MIDIMOD.samprate)));
                            }
                            st8(layer + _INSTLAYER.tremolo_depth, ldu8(wave + GUSWAVE.tre_depth));
                        }
                        if (ldu8(wave + GUSWAVE.vib_rate) != 0 && ldu8(wave + GUSWAVE.vib_depth) != 0) {
                            st32(layer + _INSTLAYER.vibrate_rate, Integer.divideUnsigned(38 * ld32(mod + _MIDIMOD.samprate), ldu8(wave + GUSWAVE.vib_rate) << 6));
                            if (ldu8(wave + GUSWAVE.vib_sweep) != 0) {
                                st32(layer + _INSTLAYER.vibrate_sweep, (38 * 38 << 16) / (ldu8(wave + GUSWAVE.vib_sweep) * ldu8(wave + GUSWAVE.vib_rate) << 6));
                            }
                            st8(layer + _INSTLAYER.vibrate_depth, ldu8(wave + GUSWAVE.vib_depth));
                        }
                        cnt = ld32(layer + _INSTLAYER.datasize);
                        if (cnt == 0) {
                            break L1;
                        }
                        if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_16BIT) != 0) {
                            cnt >>= 1;
                        }
                        dat = Libc.malloc((cnt + 1) * 2);
                        if (dat == 0) {
                            break L1;
                        }
                        st32(layer + _INSTLAYER.data, dat);
                        if (Dosio.file_read(fh, dat, ld32(layer + _INSTLAYER.datasize)) != ld32(layer + _INSTLAYER.datasize)) {
                            break L1;
                        }
                        st16(dat + cnt * 2, 0);
                        if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_16BIT) != 0) {
                            st32(layer + _INSTLAYER.datasize, ld32(layer + _INSTLAYER.datasize) >> 1);
                            st32(layer + _INSTLAYER.loopstart, ld32(layer + _INSTLAYER.loopstart) >> 1);
                            st32(layer + _INSTLAYER.loopend, ld32(layer + _INSTLAYER.loopend) >> 1);
                            if (2 != 2) {
                                // Ara!?
                                d = dat;
                                d += ld32(layer + _INSTLAYER.datasize) * 2;
                                q = dat + ld32(layer + _INSTLAYER.datasize) * 2;
                                do {
                                    d -= 2;
                                    q -= 2;
                                    st16(q, (short) (ldu8(d) | ldu8(d + 1) << 8));
                                } while (q > dat);
                            }
                        } else {
                            d = dat;
                            d += ld32(layer + _INSTLAYER.datasize);
                            q = dat + ld32(layer + _INSTLAYER.datasize) * 2;
                            do {
                                d--;
                                q -= 2;
                                st16(q, (short) (ldu8(d) * 257));
                            } while (q > dat);
                        }
                        if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_UNSIGNED) != 0) {
                            q = dat + ld32(layer + _INSTLAYER.datasize) * 2;
                            do {
                                q -= 2;
                                st16(q, (short) (lds16(q) - -32768));
                            } while (q > dat);
                        }
                        if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_REVERSE) != 0) {
                            p = dat;
                            q = dat + ld32(layer + _INSTLAYER.datasize) * 2;
                            do {
                                q -= 2;
                                tmp = lds16(p);
                                st16(p, lds16(q));
                                st16(q, tmp);
                                p += 2;
                            } while (p < q);
                        }
                        if (ld32(cfg + _TONECFG.amp) == Midimod_h.TONECFG_AUTOAMP) {
                            int sampdat = 0;
                            int sampmax = 0;
                            q = dat;
                            cnt = ld32(layer + _INSTLAYER.datasize);
                            sampmax = 32768 / 4;
                            do {
                                sampdat = lds16((q += 2) - 2);
                                if (sampdat < 0) {
                                    sampdat *= -1;
                                }
                                sampmax = sampmax > sampdat ? sampmax : sampdat;
                            } while (--cnt != 0);
                            st32(layer + _INSTLAYER.volume, 32768 * 128 / sampmax);
                        } else {
                            st32(layer + _INSTLAYER.volume, ld32(cfg + _TONECFG.amp) * 128 / 100);
                        }
                        st32(layer + _INSTLAYER.datasize, ld32(layer + _INSTLAYER.datasize) << 12);
                        st32(layer + _INSTLAYER.loopstart, ld32(layer + _INSTLAYER.loopstart) << 12);
                        st32(layer + _INSTLAYER.loopend, ld32(layer + _INSTLAYER.loopend) << 12);
                        st32(layer + _INSTLAYER.loopstart, ld32(layer + _INSTLAYER.loopstart) | (fractions & 0x0F) << 12 - 4);
                        st32(layer + _INSTLAYER.loopend, ld32(layer + _INSTLAYER.loopend) | (fractions >> 4 & 0x0F) << 12 - 4);
                        if (ld32(layer + _INSTLAYER.loopstart) > ld32(layer + _INSTLAYER.datasize)) {
                            st32(layer + _INSTLAYER.loopstart, ld32(layer + _INSTLAYER.datasize));
                        }
                        if (ld32(layer + _INSTLAYER.loopend) > ld32(layer + _INSTLAYER.datasize)) {
                            st32(layer + _INSTLAYER.loopend, ld32(layer + _INSTLAYER.datasize));
                        }
                        if ((ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_REVERSE) != 0) {
                            cnt = ld32(layer + _INSTLAYER.loopstart);
                            st32(layer + _INSTLAYER.loopstart, ld32(layer + _INSTLAYER.datasize) - ld32(layer + _INSTLAYER.loopend));
                            st32(layer + _INSTLAYER.loopend, ld32(layer + _INSTLAYER.datasize) - cnt);
                            st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) & ~Midinst_h.MODE_REVERSE);
                            st8(wave + GUSWAVE.mode, ldu8(wave + GUSWAVE.mode) | Midinst_h.MODE_LOOPING);
                        }
                        if (ld32(ret + _INSTRUMENT.freq) != 0 && (ldu8(wave + GUSWAVE.mode) & Midinst_h.MODE_LOOPING) == 0) {
                            // TRACEOUT(("resample: %s", cfg->name));
                            resample(mod, layer, ld32(ret + _INSTRUMENT.freq));
                        }
                        if ((ldu8(cfg + _TONECFG.flag) & Midimod_h.TONECFG_NOTAIL) != 0) {
                            st32(layer + _INSTLAYER.datasize, ld32(layer + _INSTLAYER.loopend));
                        }
                        st8(layer + _INSTLAYER.mode, ldu8(wave + GUSWAVE.mode));
                        layer += _INSTLAYER.SIZEOF;
                    } while (--layers != 0);
                    Dosio.file_close(fh);
                    leave(fp + 8528);
                    return ret;
                }
                inst_destroy(ret);
            }
            Dosio.file_close(fh);
        }
        leave(fp + 8528);
        return 0;
    }

    public static void inst_destroy(int inst) {
        int layers = 0;
        int layer = 0;
        if (inst != 0) {
            layers = ld32(inst + _INSTRUMENT.layers);
            layer = inst + 1 * _INSTRUMENT.SIZEOF;
            while (layers-- != 0) {
                if (ld32(layer + _INSTLAYER.data) != 0) {
                    Libc.free(ld32(layer + _INSTLAYER.data));
                }
                layer += _INSTLAYER.SIZEOF;
            }
            Libc.free(inst);
        }
    }

    public static int inst_singleload(int mod, int bank, int num) {
        int inst = 0;
        int tone = 0;
        int cfg = 0;
        if (Integer.compareUnsigned(bank, 128 * 2) >= 0) {
            return Midiout_h.MIDIOUT_FAILURE;
        }
        cfg = ld32(mod + _MIDIMOD.tonecfg + bank * 4);
        if (cfg == 0) {
            return Midiout_h.MIDIOUT_FAILURE;
        }
        inst = ld32(mod + _MIDIMOD.tone + bank * 4);
        num &= 0x7f;
        if (inst == 0 || ld32(inst + num * 4) == 0) {
            tone = inst_create(mod, cfg + num * _TONECFG.SIZEOF);
            if (tone == 0) {
                return Midiout_h.MIDIOUT_FAILURE;
            }
            if (inst == 0) {
                inst = Libc.malloc(4 * 128);
                if (inst == 0) {
                    inst_destroy(tone);
                    return Midiout_h.MIDIOUT_FAILURE;
                }
                st32(mod + _MIDIMOD.tone + bank * 4, inst);
                Libc.memset(inst, 0, 4 * 128);
            }
            st32(inst + num * 4, tone);
        }
        return Midiout_h.MIDIOUT_SUCCESS;
    }

    public static int inst_bankload(int mod, int bank) {
        return inst_bankloadex(mod, bank, 0, 0);
    }

    public static int inst_bankloadex(int mod, int bank, int cb, int param) {
        int inst = 0;
        int tone = 0;
        int cfg = 0;
        int num = 0;
        if (Integer.compareUnsigned(bank, 128 * 2) >= 0) {
            return Midiout_h.MIDIOUT_FAILURE;
        }
        cfg = ld32(mod + _MIDIMOD.tonecfg + bank * 4);
        if (cfg == 0) {
            return Midiout_h.MIDIOUT_FAILURE;
        }
        inst = ld32(mod + _MIDIMOD.tone + bank * 4);
        for (num = 0; Integer.compareUnsigned(num, 0x80) < 0; num++) {
            if (inst == 0 || ld32(inst + num * 4) == 0) {
                if (cb != 0 && ld32(cfg + num * _TONECFG.SIZEOF + _TONECFG.name) != 0) {
                    if (param != 0) {
                        st32(param + MIDIOUTLAEXPARAM.progress, ld32(param + MIDIOUTLAEXPARAM.progress) + 1);
                        st32(param + MIDIOUTLAEXPARAM.num, num);
                    }
                    if (Fn.I_I(cb).call(param) != Common_h.SUCCESS) {
                        return Midiout_h.MIDIOUT_ABORT;
                    }
                }
                tone = inst_create(mod, cfg + num * _TONECFG.SIZEOF);
                if (tone != 0) {
                    // TRACEOUT(("load %d %d", bank, num));
                    if (inst == 0) {
                        inst = Libc.malloc(4 * 128);
                        if (inst == 0) {
                            inst_destroy(tone);
                            return Midiout_h.MIDIOUT_FAILURE;
                        }
                        st32(mod + _MIDIMOD.tone + bank * 4, inst);
                        Libc.memset(inst, 0, 4 * 128);
                    }
                    st32(inst + num * 4, tone);
                }
            }
        }
        return Midiout_h.MIDIOUT_SUCCESS;
    }

    public static void inst_bankfree(int mod, int bank) {
        int inst = 0;
        int i = 0;
        if (Integer.compareUnsigned(bank, 128 * 2) >= 0) {
            return;
        }
        inst = ld32(mod + _MIDIMOD.tone + bank * 4);
        if (inst == 0) {
            return;
        }
        i = inst + 512;
        do {
            i -= 4;
            inst_destroy(ld32(i));
        } while (i > inst);
        if (Integer.compareUnsigned(bank, 2) >= 0) {
            st32(mod + _MIDIMOD.tone + bank * 4, 0);
            Libc.free(inst);
        } else {
            Libc.memset(inst, 0, 4 * 128);
        }
    }

    public static int inst_gettones(int mod, int bank) {
        int inst = 0;
        int cfg = 0;
        int ret = 0;
        int num = 0;
        if (Integer.compareUnsigned(bank, 128 * 2) >= 0) {
            return 0;
        }
        cfg = ld32(mod + _MIDIMOD.tonecfg + bank * 4);
        if (cfg == 0) {
            return 0;
        }
        inst = ld32(mod + _MIDIMOD.tone + bank * 4);
        ret = 0;
        for (num = 0; Integer.compareUnsigned(num, 0x80) < 0; num++) {
            if (inst == 0 || ld32(inst + num * 4) == 0) {
                if (ld32(cfg + num * _TONECFG.SIZEOF + _TONECFG.name) != 0) {
                    ret++;
                }
            }
        }
        return ret;
    }
}
