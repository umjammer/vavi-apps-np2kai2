// ported from np2kai: sound/psggenc.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.PSGGENCFG;
import vavi.apps.np2kai2.struct.PSGNOISE;
import vavi.apps.np2kai2.struct.PSGREG;
import vavi.apps.np2kai2.struct.PSGTONE;
import vavi.apps.np2kai2.struct._PSGGEN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * psggenc.c
 */
@SuppressWarnings("unused")
public final class Psggenc {

    private Psggenc() {}

    public static final int psggencfg = alloc(PSGGENCFG.SIZEOF, 4);
    public static final int psggen_deftbl = alloc(16, 4);
    public static final int psgenv_pat = alloc(16, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(psggen_deftbl, 0, 0, 0, 0, 0, 0, 0, 0xbf, 0, 0, 0, 0, 0, 0, 0xff, 0xff);
        init8(psgenv_pat, Psggen_h.PSGENV_ONESHOT, Psggen_h.PSGENV_ONESHOT, Psggen_h.PSGENV_ONESHOT, Psggen_h.PSGENV_ONESHOT, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_INC, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_INC, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_INC, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_INC, Psggen_h.PSGENV_ONECYCLE, Psggen_h.PSGENV_ONESHOT, 0, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_LASTON, Psggen_h.PSGENV_ONECYCLE | Psggen_h.PSGENV_INC, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_INC | Psggen_h.PSGENV_LASTON, Psggen_h.PSGENV_INC, Psggen_h.PSGENV_ONESHOT | Psggen_h.PSGENV_INC);
    }

    public static void psggen_initialize(int rate) {
        double pom = 0;
        int i = 0;
        Libc.memset(psggencfg, 0, PSGGENCFG.SIZEOF);
        st32(psggencfg + PSGGENCFG.rate, rate);
        pom = (double) 0x0c00;
        for (i = 15; i != 0; i--) {
            st32(psggencfg + PSGGENCFG.voltbl + i * 4, (int) pom);
            pom /= 1.41492;
        }
        st16(psggencfg + PSGGENCFG.puchidec, (Integer.divideUnsigned(rate, 11025) & 0xffff) * 2 & 0xffff);
        if (ldu16(psggencfg + PSGGENCFG.puchidec) == 0) {
            st16(psggencfg + PSGGENCFG.puchidec, 1);
        }
        if (rate != 0) {
            st32(psggencfg + PSGGENCFG.base, 5000 * (1 << 32 - Psggen_h.PSGFREQPADBIT - Psggen_h.PSGADDEDBIT) / Integer.divideUnsigned(rate, 25));
        }
    }

    public static void psggen_setvol(int vol) {
        int i = 0;
        for (i = 1; Integer.compareUnsigned(i, 16) < 0; i++) {
            st32(psggencfg + PSGGENCFG.volume + i * 4, ld32(psggencfg + PSGGENCFG.voltbl + i * 4) * vol >>> 6 + Psggen_h.PSGADDEDBIT);
        }
    }

    public static void psggen_reset(int psg) {
        int i = 0;
        Libc.memset(psg, 0, _PSGGEN.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 3) < 0; i++) {
            st32(psg + _PSGGEN.tone + i * PSGTONE.SIZEOF + PSGTONE.pvol, psggencfg + PSGGENCFG.volume);
        }
        st32(psg + _PSGGEN.noise + PSGNOISE.lfsr, 1);
        for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++) {
            psggen_setreg(psg, i, ldu8(psggen_deftbl + i));
        }
    }

    public static void psggen_restore(int psg) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 0x0e) < 0; i++) {
            psggen_setreg(psg, i, ldu8(psg + _PSGGEN.reg + i));
        }
    }

    public static void psggen_setreg(int psg, int reg, int value) {
        int ch = 0;
        int freq = 0;
        reg = reg & 15;
        if (Integer.compareUnsigned(reg, 14) < 0) {
            Sound.sound_sync();
        }
        st8(psg + _PSGGEN.reg + reg, value);
        switch (reg) {
        case 0:
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
            ch = reg >>> 1;
            freq = (ldu8(psg + _PSGGEN.reg + PSGREG.tune + ch * 2) | ldu8(psg + _PSGGEN.reg + PSGREG.tune + ch * 2 + 1) << 8) & 0xfff;
            if (Integer.compareUnsigned(freq, 9) > 0) {
                st32(psg + _PSGGEN.tone + ch * PSGTONE.SIZEOF + PSGTONE.freq, Integer.divideUnsigned(ld32(psggencfg + PSGGENCFG.base), freq) << Psggen_h.PSGFREQPADBIT);
            } else {
                st32(psg + _PSGGEN.tone + ch * PSGTONE.SIZEOF + PSGTONE.freq, 0);
            }
            break;
        case 6:
            freq = value & 0x1f;
            if (freq == 0) {
                freq = 1;
            }
            st32(psg + _PSGGEN.noise + PSGNOISE.freq, Integer.divideUnsigned(ld32(psggencfg + PSGGENCFG.base), freq) << Psggen_h.PSGFREQPADBIT);
            break;
        case 7:
            st8(psg + _PSGGEN.mixer, ~value & 0xff);
            st32(psg + _PSGGEN.puchicount, ldu16(psggencfg + PSGGENCFG.puchidec));
            // TRACEOUT(("psg %x 7 %d", (long)psg, value));
            break;
        case 8:
        case 9:
        case 10:
            ch = reg - 8;
            if ((value & 0x10) != 0) {
                st32(psg + _PSGGEN.tone + ch * PSGTONE.SIZEOF + PSGTONE.pvol, psg + _PSGGEN.evol);
            } else {
                st32(psg + _PSGGEN.tone + ch * PSGTONE.SIZEOF + PSGTONE.pvol, psggencfg + PSGGENCFG.volume + (value & 15) * 4);
            }
            st16(psg + _PSGGEN.tone + ch * PSGTONE.SIZEOF + PSGTONE.puchi, ldu16(psggencfg + PSGGENCFG.puchidec));
            st32(psg + _PSGGEN.puchicount, ldu16(psggencfg + PSGGENCFG.puchidec));
            // TRACEOUT(("psg %x %x %d", (long)psg, reg, value));
            break;
        case 11:
        case 12:
            freq = ldu8(psg + _PSGGEN.reg + PSGREG.envtime) | ldu8(psg + _PSGGEN.reg + PSGREG.envtime + 1) << 8;
            freq = Integer.divideUnsigned(ld32(psggencfg + PSGGENCFG.rate) * freq, 125000);
            if (freq == 0) {
                freq = 1;
            }
            st16(psg + _PSGGEN.envmax, freq & 0xffff);
            break;
        case 13:
            st8(psg + _PSGGEN.envmode, ldu8(psgenv_pat + (value & 0x0f)));
            st8(psg + _PSGGEN.envvolcnt, 16);
            st16(psg + _PSGGEN.envcnt, 1);
            break;
        }
    }

    public static int psggen_getreg(int psg, int reg) {
        return ldu8(psg + _PSGGEN.reg + (reg & 15));
    }

    public static void psggen_setpan(int psg, int ch, int pan) {
        if (psg != 0 && Integer.compareUnsigned(ch, 3) < 0) {
            st8(psg + _PSGGEN.tone + ch * PSGTONE.SIZEOF + PSGTONE.pan, pan);
        }
    }
}
