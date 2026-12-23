// ported from np2kai: sound/getsnd/getsnd.c

package vavi.apps.np2kai2.sound.getsnd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._GETSND;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * getsnd.c
 */
@SuppressWarnings("unused")
public final class Getsnd {

    private Getsnd() {}

    public static int getsnd_create(int datptr, int datsize) {
        final int fp = enter(80);
        final int snd = fp + 0;
        int r = 0;
        int size = 0;
        int blkwork = 0;
        int ret = 0;
        L2: {
            L1: {
                Libc.memset(snd, 0, _GETSND.SIZEOF);
                r = Getwave.getwave_open(snd, datptr, datsize);
                if (r == Common_h.FAILURE) {
                    break L2;
                }
                blkwork = ld32(snd + _GETSND.bit) + 7 >>> 3;
                blkwork *= ld32(snd + _GETSND.channels);
                blkwork *= ld32(snd + _GETSND.blocksamples);
                size = blkwork + ld32(snd + _GETSND.blocksize);
                ret = Libc.malloc(_GETSND.SIZEOF + size);
                if (ret == 0) {
                    break L1;
                }
                Libc.memset(ret + 1 * _GETSND.SIZEOF, 0, size);
                // ワークとか設定。
                st32(snd + _GETSND.buffer, ret + 1 * _GETSND.SIZEOF);
                st32(snd + _GETSND.work, ld32(snd + _GETSND.buffer) + blkwork);
                copy(ret, snd, _GETSND.SIZEOF);
                if (Getsmix.getsnd_setmixproc(ret, ld32(snd + _GETSND.samplingrate), ld32(snd + _GETSND.channels)) != Common_h.SUCCESS) {
                    break L1;
                }
                leave(fp + 80);
                return ret;
            }
            if (ld32(snd + _GETSND.decend) != 0) {
                Fn.V_I(ld32(snd + _GETSND.decend)).call(snd);
            }
        }
        leave(fp + 80);
        return 0;
    }

    public static void getsnd_destroy(int snd) {
        L1: {
            if (snd == 0) {
                break L1;
            }
            if (ld32(snd + _GETSND.decend) != 0) {
                Fn.V_I(ld32(snd + _GETSND.decend)).call(snd);
            }
            Libc.free(snd);
        }
        return;
    }

    public static int getsnd_getpcmbyleng(int snd, int pcm, int leng) {
        int pcmp = 0;
        int pcmterm = 0;
        L1: {
            if (snd == 0) {
                break L1;
            }
            pcmp = pcm;
            pcmterm = pcmp + leng;
            while (pcmp < pcmterm) {
                if (ld32(snd + _GETSND.remain) != 0) {
                    pcmp = Fn.I_III(ld32(snd + _GETSND.cnv)).call(snd, pcmp, pcmterm);
                }
                if (ld32(snd + _GETSND.remain) == 0) {
                    st32(snd + _GETSND.buf, ld32(snd + _GETSND.buffer));
                    st32(snd + _GETSND.remain, Fn.I_II(ld32(snd + _GETSND.dec)).call(snd, ld32(snd + _GETSND.buffer)));
                    if (ld32(snd + _GETSND.remain) == 0) {
                        break;
                    }
                }
            }
            return pcmp - pcm;
        }
        return 0;
    }
}
