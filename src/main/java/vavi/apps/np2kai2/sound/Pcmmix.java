// ported from np2kai: sound/pcmmix.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sound.getsnd.Getsmix;
import vavi.apps.np2kai2.sound.getsnd.Getsnd;
import vavi.apps.np2kai2.struct.PMIXDAT;
import vavi.apps.np2kai2.struct.PMIXHDR;
import vavi.apps.np2kai2.struct.PMIXTRK;
import vavi.apps.np2kai2.struct._PCMMIX;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pcmmix.c
 */
@SuppressWarnings("unused")
public final class Pcmmix {

    private Pcmmix() {}

    public static final int fp_pcmmix_getpcm = fn((Fn.V_III) Pcmmix::pcmmix_getpcm);

    public static int pcmmix_regist(int dat, int datptr, int datsize, int rate) {
        final int fp = enter(256);
        int gs = 0;
        final int tmp = fp + 0;
        int size = 0;
        int r = 0;
        int buf = 0;
        L2: {
            L1: {
                gs = Getsnd.getsnd_create(datptr, datsize);
                if (gs == 0) {
                    break L2;
                }
                if (Getsmix.getsnd_setmixproc(gs, rate, 1) != Common_h.SUCCESS) {
                    break L1;
                }
                size = 0;
                do {
                    r = Getsnd.getsnd_getpcmbyleng(gs, tmp, 256);
                    size += r;
                } while (r != 0);
                Getsnd.getsnd_destroy(gs);
                if (size == 0) {
                    break L2;
                }
                buf = Libc.malloc(size);
                if (buf == 0) {
                    break L2;
                }
                gs = Getsnd.getsnd_create(datptr, datsize);
                if (gs == 0) {
                    break L2;
                }
                if (Getsmix.getsnd_setmixproc(gs, rate, 1) != Common_h.SUCCESS) {
                    break L1;
                }
                r = Getsnd.getsnd_getpcmbyleng(gs, buf, size);
                Getsnd.getsnd_destroy(gs);
                st32(dat + PMIXDAT.sample, buf);
                st32(dat + PMIXDAT.samples, Integer.divideUnsigned(r, 2));
                leave(fp + 256);
                return Common_h.SUCCESS;
            }
            Getsnd.getsnd_destroy(gs);
        }
        leave(fp + 256);
        return Common_h.FAILURE;
    }

    public static int pcmmix_regfile(int dat, int fname, int rate) {
        int fh = 0;
        int size = 0;
        int ptr = 0;
        int r = 0;
        L2: {
            L1: {
                r = Common_h.FAILURE;
                fh = Dosio.file_open_rb(fname);
                if (fh == 0) {
                    break L2;
                }
                size = (int) Dosio.file_getsize(fh);
                if (size == 0) {
                    break L1;
                }
                ptr = Libc.malloc(size);
                if (ptr == 0) {
                    break L1;
                }
                Dosio.file_read(fh, ptr, size);
                Dosio.file_close(fh);
                r = pcmmix_regist(dat, ptr, size, rate);
                Libc.free(ptr);
                return r;
            }
            Dosio.file_close(fh);
        }
        return Common_h.FAILURE;
    }

    public static void pcmmix_getpcm(int hdl, int pcm, int count) {
        int bitmap = 0;
        int t = 0;
        int s = 0;
        int srem = 0;
        int d = 0;
        int drem = 0;
        int r = 0;
        int j = 0;
        int flag = 0;
        int vol = 0;
        int samp = 0;
        if (ld32(hdl + _PCMMIX.hdr + PMIXHDR.playing) == 0 || count == 0) {
            return;
        }
        t = hdl + _PCMMIX.trk;
        bitmap = 1;
        do {
            if ((ld32(hdl + _PCMMIX.hdr + PMIXHDR.playing) & bitmap) != 0) {
                s = ld32(t + PMIXTRK.pcm);
                srem = ld32(t + PMIXTRK.remain);
                d = pcm;
                drem = count;
                flag = ld32(t + PMIXTRK.flag);
                vol = ld32(t + PMIXTRK.volume);
                do {
                    r = Integer.compareUnsigned(srem, drem) < 0 ? srem : drem;
                    switch (flag & (Pcmmix_h.PMIXFLAG_L | Pcmmix_h.PMIXFLAG_R)) {
                    case Pcmmix_h.PMIXFLAG_L:
                        for (j = 0; Integer.compareUnsigned(j, r) < 0; j++) {
                            st32(d + (j * 2 + 0) * 4, ld32(d + (j * 2 + 0) * 4) + (lds16(s + j * 2) * vol >> 12));
                        }
                        break;
                    case Pcmmix_h.PMIXFLAG_R:
                        for (j = 0; Integer.compareUnsigned(j, r) < 0; j++) {
                            st32(d + (j * 2 + 1) * 4, ld32(d + (j * 2 + 1) * 4) + (lds16(s + j * 2) * vol >> 12));
                        }
                        break;
                    case 3:
                        for (j = 0; Integer.compareUnsigned(j, r) < 0; j++) {
                            samp = lds16(s + j * 2) * vol >> 12;
                            st32(d + (j * 2 + 0) * 4, ld32(d + (j * 2 + 0) * 4) + samp);
                            st32(d + (j * 2 + 1) * 4, ld32(d + (j * 2 + 1) * 4) + samp);
                        }
                        break;
                    }
                    s += r * 2;
                    d += r * 2 * 4;
                    srem -= r;
                    if (srem == 0) {
                        if ((flag & Pcmmix_h.PMIXFLAG_LOOP) != 0) {
                            s = ld32(t + PMIXTRK.data + PMIXDAT.sample);
                            srem = ld32(t + PMIXTRK.data + PMIXDAT.samples);
                        } else {
                            st32(hdl + _PCMMIX.hdr + PMIXHDR.playing, ld32(hdl + _PCMMIX.hdr + PMIXHDR.playing) & ~bitmap);
                            break;
                        }
                    }
                    drem -= r;
                } while (drem != 0);
                st32(t + PMIXTRK.pcm, s);
                st32(t + PMIXTRK.remain, srem);
            }
            t += PMIXTRK.SIZEOF;
            bitmap <<= 1;
        } while (Integer.compareUnsigned(bitmap, ld32(hdl + _PCMMIX.hdr + PMIXHDR.enable)) < 0);
    }
}
