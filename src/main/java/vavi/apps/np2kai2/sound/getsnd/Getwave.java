// ported from np2kai: sound/getsnd/getwave.c

package vavi.apps.np2kai2.sound.getsnd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.RIFF_HEADER;
import vavi.apps.np2kai2.struct.WAVE_HEADER;
import vavi.apps.np2kai2.struct.WAVE_INFOS;
import vavi.apps.np2kai2.struct.WAVE_MSA_INFO;
import vavi.apps.np2kai2.struct._GETSND;
import vavi.apps.np2kai2.struct.__COEFPAIR;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * getwave.c
 */
@SuppressWarnings("unused")
public final class Getwave {

    private Getwave() {}

    public static final int fmt_riff = alloc(5, 4);
    public static final int fmt_wave = alloc(5, 4);
    public static final int fmt_rmp3 = alloc(5, 4);
    public static final int chunk_fmt = alloc(5, 4);
    public static final int chunk_data = alloc(5, 4);
    public static final int abits = alloc(4, 4);
    public static final int MSADPCMTable = alloc(64, 4);
    public static int ima_init;
    public static final int ima_statetbl = alloc(712, 4);
    public static final int ima_stateadj = alloc(32, 4);
    public static final int ima_steptable = alloc(356, 4);

    public static final int fp_ima_dec = fn((Fn.I_II) Getwave::ima_dec);
    public static final int fp_msa_dec = fn((Fn.I_II) Getwave::msa_dec);
    public static final int fp_msa_decend = fn((Fn.V_I) Getwave::msa_decend);
    public static final int fp_pcm_dec = fn((Fn.I_II) Getwave::pcm_dec);

    /** initial values of the static data */
    public static void init_() {
        stz(fmt_riff, "RIFF");
        stz(fmt_wave, "WAVE");
        stz(fmt_rmp3, "RMP3");
        stz(chunk_fmt, "fmt ");
        stz(chunk_data, "data");
        init8(abits, 0, 1, 0, 2);
        init32(MSADPCMTable, 230, 230, 230, 230, 307, 409, 512, 614, 768, 614, 512, 409, 307, 230, 230, 230);
        ima_init = 1 == 0 ? 1 : 0;
        init32(ima_stateadj, -1, -1, -1, -1, 2, 4, 6, 8);
        init32(ima_steptable,
                7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31,
                34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143,
                157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658,
                724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024,
                3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899,
                15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767);
    }

    public static int pcm_dec(int snd, int dst) {
        int size = 0;
        size = Integer.compareUnsigned(ld32(snd + _GETSND.blocksize), ld32(snd + _GETSND.datsize)) < 0 ? ld32(snd + _GETSND.blocksize) : ld32(snd + _GETSND.datsize);
        if (size != 0) {
            Libc.memcpy(dst, ld32(snd + _GETSND.datptr), size);
            st32(snd + _GETSND.datptr, ld32(snd + _GETSND.datptr) + size);
            st32(snd + _GETSND.datsize, ld32(snd + _GETSND.datsize) - size);
            size >>>= ld32(snd + _GETSND.snd);
        }
        return size;
    }

    public static int pcm_open(int snd) {
        int align = 0;
        L1: {
            if (ld32(snd + _GETSND.bit) != 8 && ld32(snd + _GETSND.bit) != 16) {
                break L1;
            }
            align = ld32(snd + _GETSND.channels) * (ld32(snd + _GETSND.bit) >>> 3);
            if (ld32(snd + _GETSND.blocksize) != align) {
                break L1;
            }
            st32(snd + _GETSND.blocksamples, 0x800);
            // 適当に。
            st32(snd + _GETSND.blocksize, ld32(snd + _GETSND.blocksize) * ld32(snd + _GETSND.blocksamples));
            st32(snd + _GETSND.snd, ldu8(abits + (align - 1)));
            st32(snd + _GETSND.dec, fp_pcm_dec);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static int msa_dec(int snd, int dst) {
        final int fp = enter(16);
        int buf = 0;
        int size = 0;
        int outsamples = 0;
        final int pred = fp + 0;
        final int delta = fp + 8;
        int nibble = 0;
        int i = 0;
        int indata = 0;
        int coef = 0;
        int ch = 0;
        int outdata = 0;
        buf = ld32(snd + _GETSND.datptr);
        // ワーク使ってません。
        size = Integer.compareUnsigned(ld32(snd + _GETSND.datsize), ld32(snd + _GETSND.blocksize)) < 0 ? ld32(snd + _GETSND.datsize) : ld32(snd + _GETSND.blocksize);
        st32(snd + _GETSND.datptr, ld32(snd + _GETSND.datptr) + size);
        st32(snd + _GETSND.datsize, ld32(snd + _GETSND.datsize) - size);
        outsamples = 0;
        if (ld32(snd + _GETSND.channels) == 1) {
            if (Integer.compareUnsigned(size, 7) >= 0) {
                st32(pred, ldu8(buf));
                st32(pred + 4, 0);
                st32(delta, ldu8(buf + 1) | ldu8(buf + 1 + 1) << 8);
                st32(delta + 4, 0);
                st16((dst += 2) - 2, (short) (ldu8(buf + 5) | ldu8(buf + 5 + 1) << 8));
                st16((dst += 2) - 2, (short) (ldu8(buf + 3) | ldu8(buf + 3 + 1) << 8));
                buf += 7;
                outsamples = 2 + (size - 7) * 2;
            }
        } else {
            if (Integer.compareUnsigned(size, 14) >= 0) {
                st32(pred, ldu8(buf));
                st32(pred + 4, ldu8(buf + 1));
                st32(delta, ldu8(buf + 2) | ldu8(buf + 2 + 1) << 8);
                st32(delta + 4, ldu8(buf + 4) | ldu8(buf + 4 + 1) << 8);
                st16((dst += 2) - 2, (short) (ldu8(buf + 10) | ldu8(buf + 10 + 1) << 8));
                st16((dst += 2) - 2, (short) (ldu8(buf + 12) | ldu8(buf + 12 + 1) << 8));
                st16((dst += 2) - 2, (short) (ldu8(buf + 6) | ldu8(buf + 6 + 1) << 8));
                st16((dst += 2) - 2, (short) (ldu8(buf + 8) | ldu8(buf + 8 + 1) << 8));
                buf += 14;
                outsamples = 2 + (size - 14);
            }
        }
        coef = ld32(snd + _GETSND.snd);
        nibble = 0;
        indata = 0;
        // for gcc
        for (i = 2; Integer.compareUnsigned(i, outsamples) < 0; i++) {
            for (ch = 0; Integer.compareUnsigned(ch, ld32(snd + _GETSND.channels)) < 0; ch++) {
                int d = ld32(delta + ch * 4);
                int p = 0;
                int data = 0;
                if (nibble == 0) {
                    indata = ldu8(buf++);
                    data = indata >> 4;
                } else {
                    data = indata & 15;
                }
                nibble ^= 1;
                st32(delta + ch * 4, ld32(MSADPCMTable + data * 4) * d >> 8);
                if (ld32(delta + ch * 4) < 16) {
                    st32(delta + ch * 4, 16);
                }
                p = lds16(dst - ld32(snd + _GETSND.channels) * 2) * lds16(coef + ld32(pred + ch * 4) * __COEFPAIR.SIZEOF + __COEFPAIR.Coef1) + lds16(dst - ld32(snd + _GETSND.channels) * 2 * 2) * lds16(coef + ld32(pred + ch * 4) * __COEFPAIR.SIZEOF + __COEFPAIR.Coef2);
                p >>= 8;
                outdata = (data >= 8 ? data - 16 : data) * d + p;
                if (outdata > 32767) {
                    outdata = 32767;
                } else if (outdata < -32768) {
                    outdata = -32768;
                }
                st16((dst += 2) - 2, (short) outdata);
            }
        }
        leave(fp + 16);
        return outsamples;
    }

    public static void msa_decend(int snd) {
        Libc.free(ld32(snd + _GETSND.snd));
    }

    public static int msa_open(int snd, int wavehead, int headsize) {
        int info = 0;
        int exsize = 0;
        int numcoef = 0;
        int spb = 0;
        int blk = 0;
        int coef = 0;
        int p = 0;
        L1: {
            if (ld32(snd + _GETSND.bit) != 4 || Integer.compareUnsigned(headsize, WAVE_INFOS.SIZEOF + WAVE_MSA_INFO.SIZEOF) < 0) {
                break L1;
            }
            info = wavehead + 1 * WAVE_INFOS.SIZEOF;
            headsize -= WAVE_INFOS.SIZEOF;
            headsize -= WAVE_MSA_INFO.SIZEOF;
            exsize = ldu8(info + WAVE_MSA_INFO.exsize) | ldu8(info + WAVE_MSA_INFO.exsize + 1) << 8;
            spb = ldu8(info + WAVE_MSA_INFO.spb) | ldu8(info + WAVE_MSA_INFO.spb + 1) << 8;
            numcoef = ldu8(info + WAVE_MSA_INFO.numcoef) | ldu8(info + WAVE_MSA_INFO.numcoef + 1) << 8;
            blk = ld32(snd + _GETSND.blocksize);
            blk = Integer.divideUnsigned(blk, ld32(snd + _GETSND.channels));
            blk -= 6;
            blk *= 2;
            if (blk != spb) {
                break L1;
            }
            if (Integer.compareUnsigned(exsize, numcoef * 4 + 4) < 0) {
                break L1;
            }
            if (numcoef == 0) {
                break L1;
            }
            coef = Libc.malloc(numcoef * __COEFPAIR.SIZEOF);
            if (coef == 0) {
                break L1;
            }
            st32(snd + _GETSND.blocksamples, spb);
            st32(snd + _GETSND.bit, 16);
            st32(snd + _GETSND.dec, fp_msa_dec);
            st32(snd + _GETSND.decend, fp_msa_decend);
            st32(snd + _GETSND.snd, coef);
            p = info + 1 * WAVE_MSA_INFO.SIZEOF;
            do {
                st16(coef + __COEFPAIR.Coef1, (short) (ldu8(p) | ldu8(p + 1) << 8));
                st16(coef + __COEFPAIR.Coef2, (short) (ldu8(p + 2) | ldu8(p + 2 + 1) << 8));
                coef += __COEFPAIR.SIZEOF;
                p += 4;
            } while (--numcoef != 0);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static void ima_inittable() {
        int i = 0;
        int j = 0;
        int k = 0;
        for (i = 0; i < 89; i++) {
            for (j = 0; j < 8; j++) {
                k = i + ld32(ima_stateadj + j * 4);
                if (k < 0) {
                    k = 0;
                } else if (k >= 89) {
                    k = 89 - 1;
                }
                st8(ima_statetbl + i * 8 + j, k & 0xff);
            }
        }
    }

    public static int ima_dec(int snd, int dst) {
        final int fp = enter(16);
        int c = 0;
        final int val = fp + 0;
        final int state = fp + 8;
        int src = 0;
        int blk = 0;
        L1: {
            if (Integer.compareUnsigned(ld32(snd + _GETSND.blocksize), ld32(snd + _GETSND.datsize)) > 0) {
                break L1;
            }
            src = ld32(snd + _GETSND.datptr);
            // ワーク使ってません。
            st32(snd + _GETSND.datptr, ld32(snd + _GETSND.datptr) + ld32(snd + _GETSND.blocksize));
            st32(snd + _GETSND.datsize, ld32(snd + _GETSND.datsize) - ld32(snd + _GETSND.blocksize));
            blk = ld32(snd + _GETSND.blocksamples);
            for (c = 0; Integer.compareUnsigned(c, ld32(snd + _GETSND.channels)) < 0; c++) {
                int tmp = 0;
                tmp = (short) (ldu8(src) | ldu8(src + 1) << 8);
                st32(val + c * 4, tmp);
                st16((dst += 2) - 2, (short) ld32(val + c * 4));
                st32(state + c * 4, ldu8(src + 2));
                if (ld32(state + c * 4) >= 89) {
                    st32(state + c * 4, 0);
                }
                src += 4;
            }
            blk--;
            while (Integer.compareUnsigned(blk, 8) >= 0) {
                blk -= 8;
                for (c = 0; Integer.compareUnsigned(c, ld32(snd + _GETSND.channels)) < 0; c++) {
                    int samp = 0;
                    int r = 0;
                    samp = 0;
                    // for gcc
                    r = 8;
                    do {
                        int step = 0;
                        int dp = 0;
                        if ((r & 1) == 0) {
                            samp = ldu8(src++);
                        } else {
                            samp >>>= 4;
                        }
                        step = ld32(ima_steptable + ld32(state + c * 4) * 4);
                        st32(state + c * 4, ldu8(ima_statetbl + ld32(state + c * 4) * 8 + (samp & 7)));
                        dp = (((samp & 7) << 1) + 1) * step >>> 3;
                        if ((samp & 8) == 0) {
                            st32(val + c * 4, ld32(val + c * 4) + dp);
                            if (ld32(val + c * 4) > 32767) {
                                st32(val + c * 4, 32767);
                            }
                        } else {
                            st32(val + c * 4, ld32(val + c * 4) - dp);
                            if (ld32(val + c * 4) < -32768) {
                                st32(val + c * 4, -32768);
                            }
                        }
                        st16(dst, (short) ld32(val + c * 4));
                        dst += ld32(snd + _GETSND.channels) * 2;
                    } while (--r != 0);
                    dst -= 8 * ld32(snd + _GETSND.channels) * 2;
                    dst += 2;
                }
                dst += 7 * ld32(snd + _GETSND.channels) * 2;
            }
            return leave(fp + 16, ld32(snd + _GETSND.blocksamples));
        }
        leave(fp + 16);
        return 0;
    }

    public static int ima_open(int snd) {
        int blk = 0;
        L1: {
            if (ld32(snd + _GETSND.bit) != 4) {
                break L1;
            }
            blk = ld32(snd + _GETSND.blocksize);
            blk = Integer.divideUnsigned(blk, ld32(snd + _GETSND.channels));
            if ((blk & 3) != 0) {
                break L1;
            }
            blk -= 4;
            // first block;
            blk *= 2;
            blk += 1;
            st32(snd + _GETSND.blocksamples, blk);
            st32(snd + _GETSND.bit, 16);
            st32(snd + _GETSND.dec, fp_ima_dec);
            if (ima_init == 0) {
                ima_init = 1 == 1 ? 1 : 0;
                ima_inittable();
            }
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }

    public static int getwave_open(int snd, int ptr, int size) {
        int riff = 0;
        int head = 0;
        int info = 0;
        int pos = 0;
        int format = 0;
        int r = 0;
        int headsize = 0;
        int datasize = 0;
        L1: {
            headsize = 0;
            info = 0;
            // for gcc
            // RIFFのチェック
            riff = ptr;
            pos = RIFF_HEADER.SIZEOF;
            if (Integer.compareUnsigned(size, pos) < 0) {
                break L1;
            }
            if (Libc.memcmp(riff + RIFF_HEADER.head, fmt_riff, 4) != 0) {
                break L1;
            }
            if (Libc.memcmp(riff + RIFF_HEADER.fmt, fmt_wave, 4) == 0) {
                // フォーマットヘッダチェック
                head = ptr + pos;
                pos += WAVE_HEADER.SIZEOF;
                if (Integer.compareUnsigned(size, pos) < 0) {
                    break L1;
                }
                if (Libc.memcmp(head + WAVE_HEADER.head, chunk_fmt, 4) != 0) {
                    break L1;
                }
                headsize = ldu8(head + WAVE_HEADER.size) | ldu8(head + WAVE_HEADER.size + 1) << 8 | ldu8(head + WAVE_HEADER.size + 2) << 16 | ldu8(head + WAVE_HEADER.size + 3) << 24;
                if (Integer.compareUnsigned(headsize, WAVE_INFOS.SIZEOF) < 0) {
                    break L1;
                }
                // フォーマットチェック
                info = ptr + pos;
                pos += headsize;
                if (Integer.compareUnsigned(size, pos) < 0) {
                    break L1;
                }
                format = ldu8(info + WAVE_INFOS.format) | ldu8(info + WAVE_INFOS.format + 1) << 8;
                st32(snd + _GETSND.channels, ldu8(info + WAVE_INFOS.channel) | ldu8(info + WAVE_INFOS.channel + 1) << 8);
                st32(snd + _GETSND.samplingrate, ldu8(info + WAVE_INFOS.rate) | ldu8(info + WAVE_INFOS.rate + 1) << 8 | ldu8(info + WAVE_INFOS.rate + 2) << 16 | ldu8(info + WAVE_INFOS.rate + 3) << 24);
                st32(snd + _GETSND.blocksize, ldu8(info + WAVE_INFOS.block) | ldu8(info + WAVE_INFOS.block + 1) << 8);
                st32(snd + _GETSND.bit, ldu8(info + WAVE_INFOS.bit) | ldu8(info + WAVE_INFOS.bit + 1) << 8);
                if (Integer.compareUnsigned(ld32(snd + _GETSND.channels) - 1, 2) >= 0) {
                    break L1;
                }
            } else if (Libc.memcmp(riff + RIFF_HEADER.fmt, fmt_rmp3, 4) == 0) {
                format = 0x55;
            } else {
                break L1;
            }
            // dataまで移動。
            while (true) {
                head = ptr + pos;
                pos += WAVE_HEADER.SIZEOF;
                if (Integer.compareUnsigned(size, pos) < 0) {
                    break L1;
                }
                if (Libc.memcmp(head + WAVE_HEADER.head, chunk_data, 4) == 0) {
                    break;
                }
                pos += ldu8(head + WAVE_HEADER.size) | ldu8(head + WAVE_HEADER.size + 1) << 8 | ldu8(head + WAVE_HEADER.size + 2) << 16 | ldu8(head + WAVE_HEADER.size + 3) << 24;
            }
            ptr += pos;
            size -= pos;
            datasize = ldu8(head + WAVE_HEADER.size) | ldu8(head + WAVE_HEADER.size + 1) << 8 | ldu8(head + WAVE_HEADER.size + 2) << 16 | ldu8(head + WAVE_HEADER.size + 3) << 24;
            size = Integer.compareUnsigned(size, datasize) < 0 ? size : datasize;
            switch (format) {
            case 0x01:
                r = pcm_open(snd);
                break;
            case 0x02:
                r = msa_open(snd, info, headsize);
                break;
            case 0x11:
                r = ima_open(snd);
                break;
            default:
                r = Common_h.FAILURE;
                break;
            }
            if (r != Common_h.SUCCESS) {
                break L1;
            }
            // 登録〜
            st32(snd + _GETSND.datptr, ptr);
            st32(snd + _GETSND.datsize, size);
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }
}
