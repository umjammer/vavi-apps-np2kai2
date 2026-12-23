// ported from np2kai: sound/tms3631g.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.struct.TMS3631CFG;
import vavi.apps.np2kai2.struct.TMSCH;
import vavi.apps.np2kai2.struct._TMS3631;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * tms3631g.c
 */
@SuppressWarnings("unused")
public final class Tms3631g {

    private Tms3631g() {}

    public static final int fp_tms3631_getpcm = fn((Fn.V_III) Tms3631g::tms3631_getpcm);

    public static void tms3631_getpcm(int tms, int pcm, int count) {
        int ch = 0;
        int data = 0;
        int i = 0;
        if (ld32(tms + _TMS3631.enable) == 0) {
            return;
        }
        while (count-- != 0) {
            ch = 0;
            data = 0;
            do {
                if ((ld32(tms + _TMS3631.enable) & 1 << ch) != 0 && ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.freq) != 0) {
                    for (i = 0; Integer.compareUnsigned(i, Tms3631_h.TMS3631_MUL) < 0; i++) {
                        st32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count, ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count) + ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.freq));
                        data += (ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count) & 1 << Tms3631_h.TMS3631_FREQ) != 0 ? 1 : -1;
                    }
                }
            } while (Integer.compareUnsigned(++ch, 2) < 0);
            st32(pcm, ld32(pcm) + data * ld32(Tms3631c.tms3631cfg + TMS3631CFG.left));
            st32(pcm + 4, ld32(pcm + 4) + data * ld32(Tms3631c.tms3631cfg + TMS3631CFG.right));
            do {
                if ((ld32(tms + _TMS3631.enable) & 1 << ch) != 0 && ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.freq) != 0) {
                    for (i = 0; Integer.compareUnsigned(i, Tms3631_h.TMS3631_MUL) < 0; i++) {
                        st32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count, ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count) + ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.freq));
                        st32(pcm, ld32(pcm) + ld32(Tms3631c.tms3631cfg + TMS3631CFG.feet + (ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count) >>> Tms3631_h.TMS3631_FREQ & 15) * 4));
                    }
                }
            } while (Integer.compareUnsigned(++ch, 5) < 0);
            do {
                if ((ld32(tms + _TMS3631.enable) & 1 << ch) != 0 && ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.freq) != 0) {
                    for (i = 0; Integer.compareUnsigned(i, Tms3631_h.TMS3631_MUL) < 0; i++) {
                        st32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count, ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count) + ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.freq));
                        st32(pcm + 4, ld32(pcm + 4) + ld32(Tms3631c.tms3631cfg + TMS3631CFG.feet + (ld32(tms + _TMS3631.ch + ch * TMSCH.SIZEOF + TMSCH.count) >>> Tms3631_h.TMS3631_FREQ & 15) * 4));
                    }
                }
            } while (Integer.compareUnsigned(++ch, 8) < 0);
            pcm += 8;
        }
    }
}
