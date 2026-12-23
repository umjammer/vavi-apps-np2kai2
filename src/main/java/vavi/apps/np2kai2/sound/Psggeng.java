// ported from np2kai: sound/psggeng.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.struct.PSGGENCFG;
import vavi.apps.np2kai2.struct.PSGNOISE;
import vavi.apps.np2kai2.struct.PSGTONE;
import vavi.apps.np2kai2.struct._PSGGEN;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * psggeng.c
 */
@SuppressWarnings("unused")
public final class Psggeng {

    private Psggeng() {}

    public static final int fp_psggen_getpcm = fn((Fn.V_III) Psggeng::psggen_getpcm);

    public static void psggen_getpcm(int psg, int pcm, int count) {
        int noisevol = 0;
        int mixer = 0;
        int noisetbl = 0;
        int tone = 0;
        int toneterm = 0;
        int samp = 0;
        int vol = 0;
        int i = 0;
        int noise = 0;
        if ((ldu8(psg + _PSGGEN.mixer) & 0x3f) == 0) {
            count = Integer.compareUnsigned(count, ld32(psg + _PSGGEN.puchicount)) < 0 ? count : ld32(psg + _PSGGEN.puchicount);
            st32(psg + _PSGGEN.puchicount, ld32(psg + _PSGGEN.puchicount) - count);
        }
        if (count == 0) {
            return;
        }
        do {
            noisevol = 0;
            if (ldu16(psg + _PSGGEN.envcnt) != 0) {
                st16(psg + _PSGGEN.envcnt, ldu16(psg + _PSGGEN.envcnt) - 1 & 0xffff);
                if (ldu16(psg + _PSGGEN.envcnt) == 0) {
                    st8(psg + _PSGGEN.envvolcnt, (byte) (lds8(psg + _PSGGEN.envvolcnt) - 1));
                    if (lds8(psg + _PSGGEN.envvolcnt) < 0) {
                        if ((ldu8(psg + _PSGGEN.envmode) & Psggen_h.PSGENV_ONESHOT) != 0) {
                            st8(psg + _PSGGEN.envvol, (ldu8(psg + _PSGGEN.envmode) & Psggen_h.PSGENV_LASTON) != 0 ? 15 : 0);
                        } else {
                            st8(psg + _PSGGEN.envvolcnt, 15);
                            if ((ldu8(psg + _PSGGEN.envmode) & Psggen_h.PSGENV_ONECYCLE) == 0) {
                                st8(psg + _PSGGEN.envmode, ldu8(psg + _PSGGEN.envmode) ^ Psggen_h.PSGENV_INC);
                            }
                            st16(psg + _PSGGEN.envcnt, ldu16(psg + _PSGGEN.envmax));
                            st8(psg + _PSGGEN.envvol, (lds8(psg + _PSGGEN.envvolcnt) ^ ldu8(psg + _PSGGEN.envmode)) & 0x0f);
                        }
                    } else {
                        st16(psg + _PSGGEN.envcnt, ldu16(psg + _PSGGEN.envmax));
                        st8(psg + _PSGGEN.envvol, (lds8(psg + _PSGGEN.envvolcnt) ^ ldu8(psg + _PSGGEN.envmode)) & 0x0f);
                    }
                    st32(psg + _PSGGEN.evol, ld32(Psggenc.psggencfg + PSGGENCFG.volume + ldu8(psg + _PSGGEN.envvol) * 4));
                }
            }
            mixer = ldu8(psg + _PSGGEN.mixer);
            noisetbl = 0;
            if ((mixer & 0x38) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 1 << Psggen_h.PSGADDEDBIT) < 0; i++) {
                    if (Integer.compareUnsigned(ld32(psg + _PSGGEN.noise + PSGNOISE.count), ld32(psg + _PSGGEN.noise + PSGNOISE.freq)) > 0) {
                        st32(psg + _PSGGEN.noise + PSGNOISE.lfsr, ld32(psg + _PSGGEN.noise + PSGNOISE.lfsr) >>> 1 ^ (ld32(psg + _PSGGEN.noise + PSGNOISE.lfsr) & 1) * 0x12000);
                    }
                    st32(psg + _PSGGEN.noise + PSGNOISE.count, ld32(psg + _PSGGEN.noise + PSGNOISE.count) - ld32(psg + _PSGGEN.noise + PSGNOISE.freq));
                    noisetbl |= (ld32(psg + _PSGGEN.noise + PSGNOISE.lfsr) & 1) << i;
                }
            }
            tone = psg + _PSGGEN.tone;
            toneterm = tone + 3 * PSGTONE.SIZEOF;
            do {
                vol = ld32(ld32(tone + PSGTONE.pvol));
                if (vol != 0) {
                    samp = 0;
                    switch (mixer & 9) {
                    case 0:
                        if (ldu16(tone + PSGTONE.puchi) != 0) {
                            st16(tone + PSGTONE.puchi, ldu16(tone + PSGTONE.puchi) - 1 & 0xffff);
                            samp += vol << Psggen_h.PSGADDEDBIT;
                        }
                        break;
                    case 1:
                        for (i = 0; Integer.compareUnsigned(i, 1 << Psggen_h.PSGADDEDBIT) < 0; i++) {
                            st32(tone + PSGTONE.count, ld32(tone + PSGTONE.count) + ld32(tone + PSGTONE.freq));
                            samp += vol * (ld32(tone + PSGTONE.count) >= 0 ? 1 : -1);
                        }
                        break;
                    case 8:
                        noise = noisetbl;
                        for (i = 0; Integer.compareUnsigned(i, 1 << Psggen_h.PSGADDEDBIT) < 0; i++) {
                            samp += vol * ((noise & 1) != 0 ? 1 : -1);
                            noise >>>= 1;
                        }
                        break;
                    case 9:
                        noise = noisetbl;
                        for (i = 0; Integer.compareUnsigned(i, 1 << Psggen_h.PSGADDEDBIT) < 0; i++) {
                            st32(tone + PSGTONE.count, ld32(tone + PSGTONE.count) + ld32(tone + PSGTONE.freq));
                            if (ld32(tone + PSGTONE.count) >= 0 || (noise & 1) != 0) {
                                samp += vol;
                            } else {
                                samp -= vol;
                            }
                            noise >>>= 1;
                        }
                        break;
                    }
                    if ((ldu8(tone + PSGTONE.pan) & 1) == 0) {
                        st32(pcm, ld32(pcm) + samp);
                    }
                    if ((ldu8(tone + PSGTONE.pan) & 2) == 0) {
                        st32(pcm + 4, ld32(pcm + 4) + samp);
                    }
                }
                mixer = mixer >> 1;
            } while ((tone += PSGTONE.SIZEOF) < toneterm);
            pcm += 8;
        } while (--count != 0);
    }
}
