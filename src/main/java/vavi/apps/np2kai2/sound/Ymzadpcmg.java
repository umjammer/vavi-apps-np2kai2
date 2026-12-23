// ported from np2kai: sound/ymzadpcmg.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.struct.ADPCMREG;
import vavi.apps.np2kai2.struct._ADPCM;
import vavi.apps.np2kai2.struct._ADPCM_anon;
import vavi.apps.np2kai2.struct._ADPCM_anon_anon;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymzadpcmg.c
 */
@SuppressWarnings("unused")
public final class Ymzadpcmg {

    private Ymzadpcmg() {}

    public static final int adpcmdeltatable = alloc(32, 4);
    public static int mmo_irqflag = 0;
    public static int mmo_playing = 0;
    public static int mmo_stoppending = 0;
    public static int cpu_stream_bytes_since_irq = 0;

    public static final int fp_ymzadpcm_getpcm = fn((Fn.V_III) Ymzadpcmg::ymzadpcm_getpcm);

    /** initial values of the static data */
    public static void init_() {
        init32(adpcmdeltatable, 230, 230, 230, 230, 307, 409, 512, 614);
    }

    public static int ymzadpcm_decode_ymz_nibble(int ad, int data) {
        int code = 0;
        int delta_index = 0;
        int diff = 0;
        int samp = 0;
        int next_delta = 0;
        code = data & 0x0f;
        delta_index = code & 7;
        // YMZ280B�n:
        //   diff = step * ((delta * 2) + 1) / 8
        //   sign bit �������Ă���Ό��Z�A�Ȃ���Ή��Z
        diff = ld32(ad + _ADPCM.delta) * (delta_index * 2 + 1) >>> 3;
        if ((code & 8) != 0) {
            samp = ld32(ad + _ADPCM.samp) - diff;
            if (samp < -32768) {
                samp = -32768;
            }
        } else {
            samp = ld32(ad + _ADPCM.samp) + diff;
            if (samp > 32767) {
                samp = 32767;
            }
        }
        // step �X�V:
        //   step = step * table[delta] / 256
        //   clamp 0x7f .. 0x6000
        next_delta = ld32(ad + _ADPCM.delta) * ld32(adpcmdeltatable + delta_index * 4) >>> 8;
        if (next_delta < 0x7f) {
            next_delta = 0x7f;
        } else if (next_delta > 0x6000) {
            next_delta = 0x6000;
        }
        st32(ad + _ADPCM.samp, samp);
        st32(ad + _ADPCM.delta, next_delta);
        return samp;
    }

    public static int ymzadpcm_cpugetnibble(int ad, int data) {
        if (ldu8(ad + _ADPCM.cpufifolow) == 0) {
            if (ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount) == 0) {
                return 0;
            }
            st8(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocur, ldu8(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifo + (ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufiford) & Adpcm_h.ADPCM_CPUFIFO_MASK)));
            st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufiford, ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufiford) + 1);
            st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount, ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount) - 1);
            st32(data, ldu8(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocur) >> 4);
            st8(ad + _ADPCM.cpufifolow, 1);
        } else {
            st32(data, ldu8(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocur) & 0x0f);
            st8(ad + _ADPCM.cpufifolow, 0);
        }
        return 1;
    }

    public static int ymzadpcm_readsample(int ad) {
        final int fp = enter(16);
        int pos = 0;
        int data = 0;
        int ret = 0;
        if (ldu8(ad + _ADPCM.cpustream) != 0) {
            final int data32_p = fp + 0;
            if (ymzadpcm_cpugetnibble(ad, data32_p) == 0) {
                st32(ad + _ADPCM.out0, 0);
                st32(ad + _ADPCM.out1, 0);
                st32(ad + _ADPCM.fb, 0);
                leave(fp + 16);
                return 0;
            }
            data = ld32(data32_p) & 0xff;
        } else if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 2) == 0) {
            pos = ld32(ad + _ADPCM.pos) & 0x1fffff;
            if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 2) == 0) {
                data = ldu8(ad + 84 + _ADPCM_anon.buf + (pos >>> 3));
                pos += 8;
            } else {
                int ptr = 0;
                int bit = 0;
                int tmp = 0;
                ptr = ad + 84 + _ADPCM_anon.buf + (pos >>> 3 & 0x7fff);
                bit = 1 << (pos & 7);
                tmp = ldu8(ptr) & bit;
                tmp += (ldu8(ptr + 0x08000) & bit) << 1;
                tmp += (ldu8(ptr + 0x10000) & bit) << 2;
                tmp += (ldu8(ptr + 0x18000) & bit) << 3;
                tmp += (ldu8(ptr + 0x20000) & bit) << 4;
                tmp += (ldu8(ptr + 0x28000) & bit) << 5;
                tmp += (ldu8(ptr + 0x30000) & bit) << 6;
                tmp += (ldu8(ptr + 0x38000) & bit) << 7;
                data = tmp >>> (pos & 7) & 0xff;
                pos++;
            }
            if (pos != ld32(ad + _ADPCM.stop)) {
                pos &= 0x1fffff;
                st8(ad + _ADPCM.status, ldu8(ad + _ADPCM.status) | 4);
            }
            if (Integer.compareUnsigned(pos, ld32(ad + _ADPCM.limit)) >= 0) {
                pos = 0;
            }
            st32(ad + _ADPCM.pos, pos);
        } else {
            data = 0;
        }
        pos = ldu8(ad + _ADPCM.fifopos);
        ret = ldu8(ad + _ADPCM.fifo + ldu8(ad + _ADPCM.fifopos));
        st8(ad + _ADPCM.fifo + ldu8(ad + _ADPCM.fifopos), data);
        st8(ad + _ADPCM.fifopos, ldu8(ad + _ADPCM.fifopos) ^ 1);
        leave(fp + 16);
        return ret;
    }

    public static void ymzadpcm_datawrite(int ad, int data) {
        int pos = 0;
        pos = ld32(ad + _ADPCM.pos) & 0x1fffff;
        if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 2) == 0) {
            st8(ad + 84 + _ADPCM_anon.buf + (pos >>> 3), data);
            pos += 8;
        } else {
            int ptr = 0;
            int bit = 0;
            int mask = 0;
            ptr = ad + 84 + _ADPCM_anon.buf + (pos >>> 3 & 0x7fff);
            bit = 1 << (pos & 7);
            mask = ~bit & 0xff;
            st8(ptr, ldu8(ptr) & mask);
            if ((data & 0x01) != 0) {
                st8(ptr, ldu8(ptr) | bit);
            }
            st8(ptr + 0x08000, ldu8(ptr + 0x08000) & mask);
            if ((data & 0x02) != 0) {
                st8(ptr + 0x08000, ldu8(ptr + 0x08000) | bit);
            }
            st8(ptr + 0x10000, ldu8(ptr + 0x10000) & mask);
            if ((data & 0x04) != 0) {
                st8(ptr + 0x10000, ldu8(ptr + 0x10000) | bit);
            }
            st8(ptr + 0x18000, ldu8(ptr + 0x18000) & mask);
            if ((data & 0x08) != 0) {
                st8(ptr + 0x18000, ldu8(ptr + 0x18000) | bit);
            }
            st8(ptr + 0x20000, ldu8(ptr + 0x20000) & mask);
            if ((data & 0x10) != 0) {
                st8(ptr + 0x20000, ldu8(ptr + 0x20000) | bit);
            }
            st8(ptr + 0x28000, ldu8(ptr + 0x28000) & mask);
            if ((data & 0x20) != 0) {
                st8(ptr + 0x28000, ldu8(ptr + 0x28000) | bit);
            }
            st8(ptr + 0x30000, ldu8(ptr + 0x30000) & mask);
            if ((data & 0x40) != 0) {
                st8(ptr + 0x30000, ldu8(ptr + 0x30000) | bit);
            }
            st8(ptr + 0x38000, ldu8(ptr + 0x38000) & mask);
            if ((data & 0x80) != 0) {
                st8(ptr + 0x38000, ldu8(ptr + 0x38000) | bit);
            }
            pos++;
        }
        if (pos == ld32(ad + _ADPCM.stop)) {
            pos &= 0x1fffff;
            st8(ad + _ADPCM.status, ldu8(ad + _ADPCM.status) | 4);
        }
        if (Integer.compareUnsigned(pos, ld32(ad + _ADPCM.limit)) >= 0) {
            pos = 0;
        }
        st32(ad + _ADPCM.pos, pos);
    }

    public static void getadpcmdata(int ad) {
        final int fp = enter(16);
        int pos = 0;
        final int data_p = fp + 0;
        int samp = 0;
        pos = ld32(ad + _ADPCM.pos);
        if (ldu8(ad + _ADPCM.cpustream) != 0) {
            if (ymzadpcm_cpugetnibble(ad, data_p) == 0) {
                st32(ad + _ADPCM.out0, 0);
                st32(ad + _ADPCM.out1, 0);
                st32(ad + _ADPCM.fb, 0);
                leave(fp + 16);
                return;
            }
        } else if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 2) == 0) {
            st32(data_p, ldu8(ad + 84 + _ADPCM_anon.buf + (pos >>> 3 & 0x3ffff)));
            if ((pos & 0x80000000) == 0) {
                st32(data_p, ld32(data_p) >>> 4);
            }
            pos += 0x80000000 + 4;
        } else {
            int ptr = 0;
            int bit = 0;
            int tmp = 0;
            ptr = ad + 84 + _ADPCM_anon.buf + (pos >>> 3 & 0x7fff);
            bit = 1 << (pos & 7);
            if ((pos & 0x80000000) == 0) {
                tmp = ldu8(ptr + 0x20000) & bit;
                tmp += (ldu8(ptr + 0x28000) & bit) << 1;
                tmp += (ldu8(ptr + 0x30000) & bit) << 2;
                tmp += (ldu8(ptr + 0x38000) & bit) << 3;
                st32(data_p, tmp >>> (pos & 7));
                pos += 0x80000000;
            } else {
                tmp = ldu8(ptr) & bit;
                tmp += (ldu8(ptr + 0x08000) & bit) << 1;
                tmp += (ldu8(ptr + 0x10000) & bit) << 2;
                tmp += (ldu8(ptr + 0x18000) & bit) << 3;
                st32(data_p, tmp >>> (pos & 7));
                pos += 0x80000000 + 1;
            }
        }
        samp = ymzadpcm_decode_ymz_nibble(ad, ld32(data_p));
        if (ldu8(ad + _ADPCM.cpustream) != 0) {
            samp *= ld32(ad + _ADPCM.level);
            samp >>= 12;
            st32(ad + _ADPCM.out0, ld32(ad + _ADPCM.out1));
            st32(ad + _ADPCM.out1, samp);
            st32(ad + _ADPCM.fb, 0);
        } else {
            if ((pos & 0x80000000) == 0) {
                if (pos == ld32(ad + _ADPCM.stop)) {
                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl1) & 0x10) != 0) {
                        pos = ld32(ad + _ADPCM.start);
                        st32(ad + _ADPCM.samp, 0);
                        st32(ad + _ADPCM.delta, 127);
                    } else {
                        pos &= 0x1fffff;
                        st8(ad + _ADPCM.status, ldu8(ad + _ADPCM.status) | 4);
                        st8(ad + _ADPCM.play, 0);
                    }
                } else if (Integer.compareUnsigned(pos, ld32(ad + _ADPCM.limit)) >= 0) {
                    pos = 0;
                }
            }
            st32(ad + _ADPCM.pos, pos);
            samp *= ld32(ad + _ADPCM.level);
            samp >>= 10 + 1;
            st32(ad + _ADPCM.out0, ld32(ad + _ADPCM.out1));
            st32(ad + _ADPCM.out1, samp + ld32(ad + _ADPCM.fb));
            st32(ad + _ADPCM.fb, samp >> 1);
        }
        leave(fp + 16);
    }

    public static void ymzadpcm_getpcm(int ad, int pcm, int count) {
        int remain = 0;
        int samp = 0;
        L1: {
            if (count == 0 || ldu8(ad + _ADPCM.play) == 0) {
                return;
            }
            remain = ld32(ad + _ADPCM.remain);
            if (ld32(ad + _ADPCM.step) <= Adpcm_h.ADTIMING) {
                do {
                    if (remain < 0) {
                        remain += Adpcm_h.ADTIMING;
                        getadpcmdata(ad);
                        if (ldu8(ad + _ADPCM.play) == 0) {
                            if (remain > 0) {
                                do {
                                    samp = ld32(ad + _ADPCM.out0) * remain >> Adpcm_h.ADTIMING_BIT;
                                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 0x80) != 0) {
                                        st32(pcm, ld32(pcm) + samp);
                                    }
                                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 0x40) != 0) {
                                        st32(pcm + 4, ld32(pcm + 4) + samp);
                                    }
                                    pcm += 8;
                                    remain -= ld32(ad + _ADPCM.step);
                                } while (remain > 0 && --count != 0);
                            }
                            break L1;
                        }
                    }
                    samp = ld32(ad + _ADPCM.out0) * remain + ld32(ad + _ADPCM.out1) * (Adpcm_h.ADTIMING - remain);
                    samp >>= Adpcm_h.ADTIMING_BIT;
                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 0x80) != 0) {
                        st32(pcm, ld32(pcm) + samp);
                    }
                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 0x40) != 0) {
                        st32(pcm + 4, ld32(pcm + 4) + samp);
                    }
                    pcm += 8;
                    remain -= ld32(ad + _ADPCM.step);
                } while (--count != 0);
            } else {
                do {
                    if (remain > 0) {
                        samp = ld32(ad + _ADPCM.out0) * (Adpcm_h.ADTIMING - remain);
                        do {
                            getadpcmdata(ad);
                            if (ldu8(ad + _ADPCM.play) == 0) {
                                break L1;
                            }
                            samp += ld32(ad + _ADPCM.out0) * (remain < ld32(ad + _ADPCM.pertim) ? remain : ld32(ad + _ADPCM.pertim));
                            remain -= ld32(ad + _ADPCM.pertim);
                        } while (remain > 0);
                    } else {
                        samp = ld32(ad + _ADPCM.out0) * Adpcm_h.ADTIMING;
                    }
                    remain += Adpcm_h.ADTIMING;
                    samp >>= Adpcm_h.ADTIMING_BIT;
                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 0x80) != 0) {
                        st32(pcm, ld32(pcm) + samp);
                    }
                    if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl2) & 0x40) != 0) {
                        st32(pcm + 4, ld32(pcm + 4) + samp);
                    }
                    pcm += 8;
                } while (--count != 0);
            }
            st32(ad + _ADPCM.remain, remain);
            return;
        }
        st32(ad + _ADPCM.out0, 0);
        st32(ad + _ADPCM.out1, 0);
        st32(ad + _ADPCM.fb, 0);
        st32(ad + _ADPCM.remain, 0);
    }

    /**
     * Step adpcm
     * @param[in] ad An instance of ADPCM
     * @param[out] pcm A pointer to a buffer
     * @param[in] count The size of the buffer
     */
    public static void ymzadpcm_getpcm_dummy(int ad, int pcm, int count) {
        int remain = 0;
        L1: {
            if (count == 0 || ldu8(ad + _ADPCM.play) == 0) {
                return;
            }
            remain = ld32(ad + _ADPCM.remain);
            if (ld32(ad + _ADPCM.step) <= Adpcm_h.ADTIMING) {
                do {
                    if (remain < 0) {
                        remain += Adpcm_h.ADTIMING;
                        getadpcmdata(ad);
                        if (ldu8(ad + _ADPCM.play) == 0) {
                            if (remain > 0) {
                                do {
                                    remain -= ld32(ad + _ADPCM.step);
                                } while (remain > 0 && --count != 0);
                            }
                            break L1;
                        }
                    }
                    remain -= ld32(ad + _ADPCM.step);
                } while (--count != 0);
            } else {
                do {
                    if (remain > 0) {
                        do {
                            getadpcmdata(ad);
                            if (ldu8(ad + _ADPCM.play) == 0) {
                                break L1;
                            }
                            remain -= ld32(ad + _ADPCM.pertim);
                        } while (remain > 0);
                    }
                    remain += Adpcm_h.ADTIMING;
                } while (--count != 0);
            }
            st32(ad + _ADPCM.remain, remain);
            return;
        }
        st32(ad + _ADPCM.out0, 0);
        st32(ad + _ADPCM.out1, 0);
        st32(ad + _ADPCM.fb, 0);
        st32(ad + _ADPCM.remain, 0);
    }
}
