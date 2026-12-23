// ported from np2kai: sound/getsnd/getsmix.c

package vavi.apps.np2kai2.sound.getsnd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.struct._GETSND;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * getsmix.c
 */
@SuppressWarnings("unused")
public final class Getsmix {

    private Getsmix() {}

    public static final int cnvfunc = alloc(96, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(cnvfunc,
                Getsndmn_mcr.fp_m8m16nr, Getsndmn_mcr.fp_m8m16dn, Getsndmn_mcr.fp_m8m16up, Getsndmn_mcr.fp_s8m16nr, Getsndmn_mcr.fp_s8m16dn, Getsndmn_mcr.fp_s8m16up, Getsndmn_mcr.fp_m16m16nr, Getsndmn_mcr.fp_m16m16dn, Getsndmn_mcr.fp_m16m16up, Getsndmn_mcr.fp_s16m16nr, Getsndmn_mcr.fp_s16m16dn, Getsndmn_mcr.fp_s16m16up, Getsndst_mcr.fp_m8s16nr, Getsndst_mcr.fp_m8s16dn, Getsndst_mcr.fp_m8s16up, Getsndst_mcr.fp_s8s16nr,
                Getsndst_mcr.fp_s8s16dn, Getsndst_mcr.fp_s8s16up, Getsndst_mcr.fp_m16s16nr, Getsndst_mcr.fp_m16s16dn, Getsndst_mcr.fp_m16s16up, Getsndst_mcr.fp_s16s16nr, Getsndst_mcr.fp_s16s16dn, Getsndst_mcr.fp_s16s16up);
    }

    public static int getsnd_setmixproc(int snd, int samprate, int channles) {
        int funcnum = 0;
        L1: {
            if (Integer.compareUnsigned(ld32(snd + _GETSND.samplingrate), 8000) < 0 || Integer.compareUnsigned(ld32(snd + _GETSND.samplingrate), 96000) > 0) {
                break L1;
            }
            if (Integer.compareUnsigned(samprate, 8000) < 0 || Integer.compareUnsigned(samprate, 96000) > 0) {
                break L1;
            }
            funcnum = 0;
            if (ld32(snd + _GETSND.channels) == 1) {
            } else if (ld32(snd + _GETSND.channels) == 2) {
                funcnum |= 1;
            } else {
                break L1;
            }
            if (ld32(snd + _GETSND.bit) == 8) {
            } else if (ld32(snd + _GETSND.bit) == 16) {
                funcnum |= 2;
            } else {
                break L1;
            }
            if (channles == 1) {
            } else if (channles == 2) {
                funcnum |= 4;
            } else {
                break L1;
            }
            funcnum *= 3;
            if (Integer.compareUnsigned(ld32(snd + _GETSND.samplingrate), samprate) > 0) {
                st32(snd + _GETSND.mrate, Integer.divideUnsigned((1 << 12) * samprate, ld32(snd + _GETSND.samplingrate)));
                st32(snd + _GETSND.rem, 1 << 12);
                funcnum += 1;
            } else if (Integer.compareUnsigned(ld32(snd + _GETSND.samplingrate), samprate) < 0) {
                st32(snd + _GETSND.mrate, Integer.divideUnsigned((1 << 12) * samprate, ld32(snd + _GETSND.samplingrate)));
                funcnum += 2;
            }
            st32(snd + _GETSND.cnv, ld32(cnvfunc + funcnum * 4));
            return Common_h.SUCCESS;
        }
        return Common_h.FAILURE;
    }
}
