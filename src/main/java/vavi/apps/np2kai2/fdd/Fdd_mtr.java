// ported from np2kai: fdd/fdd_mtr.c

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.sound.Pcmmix;
import vavi.apps.np2kai2.sound.Pcmmix_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.Anon_Fdd_mtr;
import vavi.apps.np2kai2.struct.Anon_Fdd_mtr_anon;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PMIXDAT;
import vavi.apps.np2kai2.struct.PMIXHDR;
import vavi.apps.np2kai2.struct.PMIXTRK;
import vavi.apps.np2kai2.struct._FDDMTR;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_mtr.c
 */
@SuppressWarnings("unused")
public final class Fdd_mtr {

    private Fdd_mtr() {}

    public static final int MOVE1TCK_MS = 15;
    public static final int MOVEMOTOR1_MS = 25;
    public static final int DISK1ROL_MS = 166;

    public static final int mtrsnd = alloc(Anon_Fdd_mtr.SIZEOF, 4);
    public static final int fddmtr = alloc(_FDDMTR.SIZEOF, 4);

    public static final int fp_fdbiosout = fn((Fn.V_I) Fdd_mtr::fdbiosout);

    public static void fddmtrsnd_initialize(int rate) {
        Libc.memset(mtrsnd, 0, Anon_Fdd_mtr.SIZEOF);
        if (ldu8(Pccore.np2cfg + NP2CFG.MOTORVOL) != 0) {
            st32(mtrsnd + Anon_Fdd_mtr.enable, 1);
            st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.hdr + PMIXHDR.enable, 3);
            Pcmmix.pcmmix_regist(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + PMIXTRK.data, Fdd_mtr_res.fddseek, 1590, rate);
            st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + PMIXTRK.flag, Pcmmix_h.PMIXFLAG_L | Pcmmix_h.PMIXFLAG_R | Pcmmix_h.PMIXFLAG_LOOP);
            st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + PMIXTRK.volume, (ldu8(Pccore.np2cfg + NP2CFG.MOTORVOL) << 12) / 100);
            Pcmmix.pcmmix_regist(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + 1 * PMIXTRK.SIZEOF + PMIXTRK.data, Fdd_mtr_res.fddseek1, 1852, rate);
            st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + 1 * PMIXTRK.SIZEOF + PMIXTRK.flag, Pcmmix_h.PMIXFLAG_L | Pcmmix_h.PMIXFLAG_R);
            st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + 1 * PMIXTRK.SIZEOF + PMIXTRK.volume, (ldu8(Pccore.np2cfg + NP2CFG.MOTORVOL) << 12) / 100);
        }
    }

    public static void fddmtrsnd_bind() {
        if (ld32(mtrsnd + Anon_Fdd_mtr.enable) != 0) {
            Sound.sound_streamregist(mtrsnd + Anon_Fdd_mtr.snd, Pcmmix.fp_pcmmix_getpcm);
        }
    }

    public static void fddmtrsnd_deinitialize() {
        int i = 0;
        int ptr = 0;
        for (i = 0; i < 2; i++) {
            ptr = ld32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data + PMIXDAT.sample);
            st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data + PMIXDAT.sample, 0);
            if (ptr != 0) {
                Libc.free(ptr);
            }
        }
    }

    public static void fddmtrsnd_play(int num, int play) {
        int trk = 0;
        if (ld32(mtrsnd + Anon_Fdd_mtr.enable) != 0 && Integer.compareUnsigned(num, 2) < 0) {
            Sound.sound_sync();
            trk = mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.trk + num * PMIXTRK.SIZEOF;
            if (play != 0) {
                if (ld32(trk + PMIXTRK.data + PMIXDAT.sample) != 0) {
                    st32(trk + PMIXTRK.pcm, ld32(trk + PMIXTRK.data + PMIXDAT.sample));
                    st32(trk + PMIXTRK.remain, ld32(trk + PMIXTRK.data + PMIXDAT.samples));
                    st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.hdr + PMIXHDR.playing, ld32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.hdr + PMIXHDR.playing) | 1 << num);
                }
            } else {
                st32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.hdr + PMIXHDR.playing, ld32(mtrsnd + Anon_Fdd_mtr.snd + Anon_Fdd_mtr_anon.hdr + PMIXHDR.playing) & ~(1 << num));
            }
        }
    }

    public static void fddmtr_event() {
        switch (ldu8(fddmtr + _FDDMTR.curevent)) {
        case 100:
            fddmtrsnd_play(0, 1 == 0 ? 1 : 0);
            st8(fddmtr + _FDDMTR.curevent, 0);
            break;
        default:
            st8(fddmtr + _FDDMTR.curevent, 0);
            break;
        }
    }

    public static void fddmtr_initialize() {
        fddmtrsnd_play(0, 1 == 0 ? 1 : 0);
        Libc.memset(fddmtr, 0, _FDDMTR.SIZEOF);
        Libc.memset(fddmtr + _FDDMTR.head, 42, 4);
    }

    public static void fddmtr_callback(int nowtime) {
        if (ldu8(fddmtr + _FDDMTR.curevent) != 0 && Integer.compareUnsigned(nowtime, ld32(fddmtr + _FDDMTR.nextevent)) >= 0) {
            fddmtr_event();
        }
    }

    public static void fdbiosout(int item) {
        st32(fddmtr + _FDDMTR.busy, 0);
    }

    public static void fddmtr_seek(int drv, int c, int size) {
        int regmove = 0;
        int waitcnt = 0;
        drv = drv & 3;
        regmove = c - ldu8(fddmtr + _FDDMTR.head + drv);
        st8(fddmtr + _FDDMTR.head + drv, c);
        if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) == 0) {
            if (size != 0) {
                st32(fddmtr + _FDDMTR.busy, 1);
                Nevent.nevent_set(Nevent_h.NEVENT_FDBIOSBUSY, size * ld32(Pccore.pccore + PCCORE.multiple), fp_fdbiosout, Nevent_h.NEVENT_ABSOLUTE);
            }
            return;
        }
        waitcnt = Integer.divideUnsigned(size * DISK1ROL_MS, 1024 * 8);
        if (regmove < 0) {
            regmove = 0 - regmove;
        }
        if (regmove == 1) {
            if (ldu8(fddmtr + _FDDMTR.curevent) < 80) {
                fddmtr_event();
                fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
                st8(fddmtr + _FDDMTR.curevent, 80);
                st32(fddmtr + _FDDMTR.nextevent, Sdl.SDL_GetTicks() + MOVEMOTOR1_MS);
            }
        } else if (regmove != 0) {
            if (ldu8(fddmtr + _FDDMTR.curevent) < 100) {
                fddmtr_event();
                fddmtrsnd_play(0, 1 == 1 ? 1 : 0);
                st8(fddmtr + _FDDMTR.curevent, 100);
                st32(fddmtr + _FDDMTR.nextevent, Sdl.SDL_GetTicks() + regmove * MOVE1TCK_MS);
            }
            if (regmove >= 32) {
                waitcnt += DISK1ROL_MS;
            }
        }
        if (waitcnt != 0) {
            st32(fddmtr + _FDDMTR.busy, 1);
            Nevent.nevent_setbyms(Nevent_h.NEVENT_FDBIOSBUSY, waitcnt, fp_fdbiosout, Nevent_h.NEVENT_ABSOLUTE);
        }
    }

    public static void fddmtr_reset() {
        st32(fddmtr + _FDDMTR.busy, 0);
        Nevent.nevent_reset(Nevent_h.NEVENT_FDBIOSBUSY);
    }
}
