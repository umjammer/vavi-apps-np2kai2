// ported from np2kai: wab/wab_rly.c

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.sound.Pcmmix;
import vavi.apps.np2kai2.sound.Pcmmix_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.Anon_Wab_rly;
import vavi.apps.np2kai2.struct.Anon_Wab_rly_anon;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PMIXDAT;
import vavi.apps.np2kai2.struct.PMIXHDR;
import vavi.apps.np2kai2.struct.PMIXTRK;
import vavi.apps.np2kai2.struct._WABRLY;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * wab_rly.c
 */
@SuppressWarnings("unused")
public final class Wab_rly {

    private Wab_rly() {}

    public static final int rlysnd = alloc(Anon_Wab_rly.SIZEOF, 4);
    public static final int wabrly = alloc(_WABRLY.SIZEOF, 4);

    public static final int fp_wabrlyout = fn((Fn.V_I) Wab_rly::wabrlyout);

    public static void wabrlysnd_initialize(int rate) {
        Libc.memset(rlysnd, 0, Anon_Wab_rly.SIZEOF);
        if (ldu8(Pccore.np2cfg + NP2CFG.MOTORVOL) != 0) {
            st32(rlysnd + Anon_Wab_rly.enable, 1);
            st32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.hdr + PMIXHDR.enable, 3);
            Pcmmix.pcmmix_regist(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.trk + PMIXTRK.data, Wab_rly_res.relay1, 4954, rate);
            st32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.trk + PMIXTRK.flag, Pcmmix_h.PMIXFLAG_L | Pcmmix_h.PMIXFLAG_R | Pcmmix_h.PMIXFLAG_LOOP);
            st32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.trk + PMIXTRK.volume, (ldu8(Pccore.np2cfg + NP2CFG.MOTORVOL) << 12) / 100);
        }
    }

    public static void wabrlysnd_bind() {
        if (ld32(rlysnd + Anon_Wab_rly.enable) != 0) {
            Sound.sound_streamregist(rlysnd + Anon_Wab_rly.snd, Pcmmix.fp_pcmmix_getpcm);
        }
    }

    public static void wabrlysnd_deinitialize() {
        int i = 0;
        int ptr = 0;
        for (i = 0; i < 1; i++) {
            ptr = ld32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data + PMIXDAT.sample);
            st32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data + PMIXDAT.sample, 0);
            if (ptr != 0) {
                Libc.free(ptr);
            }
        }
    }

    public static void wabrlysnd_play(int num, int play) {
        int trk = 0;
        if (ld32(rlysnd + Anon_Wab_rly.enable) != 0 && Integer.compareUnsigned(num, 1) < 0) {
            Sound.sound_sync();
            trk = rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.trk + num * PMIXTRK.SIZEOF;
            if (play != 0) {
                if (ld32(trk + PMIXTRK.data + PMIXDAT.sample) != 0) {
                    st32(trk + PMIXTRK.pcm, ld32(trk + PMIXTRK.data + PMIXDAT.sample));
                    st32(trk + PMIXTRK.remain, ld32(trk + PMIXTRK.data + PMIXDAT.samples));
                    st32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.hdr + PMIXHDR.playing, ld32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.hdr + PMIXHDR.playing) | 1 << num);
                }
            } else {
                st32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.hdr + PMIXHDR.playing, ld32(rlysnd + Anon_Wab_rly.snd + Anon_Wab_rly_anon.hdr + PMIXHDR.playing) & ~(1 << num));
            }
        }
    }

    public static void wabrly_event() {
        switch (ldu8(wabrly + _WABRLY.curevent)) {
        case 100:
            wabrlysnd_play(0, 1 == 0 ? 1 : 0);
            st8(wabrly + _WABRLY.curevent, 0);
            break;
        default:
            st8(wabrly + _WABRLY.curevent, 0);
            break;
        }
    }

    public static void wabrly_initialize() {
        wabrlysnd_play(0, 1 == 0 ? 1 : 0);
        Libc.memset(wabrly, 0, _WABRLY.SIZEOF);
        Libc.memset(wabrly + _WABRLY.head, 42, 4);
    }

    public static void wabrly_callback(int nowtime) {
        if (ldu8(wabrly + _WABRLY.curevent) != 0 && Integer.compareUnsigned(nowtime, ld32(wabrly + _WABRLY.nextevent)) >= 0) {
            wabrly_event();
        }
    }

    public static void wabrlyout(int item) {
    }

    public static void wabrly_switch() {
        if (ldu8(Pccore.np2cfg + NP2CFG.wabasw) != 0) {
            return;
        }
        wabrly_event();
        wabrlysnd_play(0, 1 == 1 ? 1 : 0);
        st8(wabrly + _WABRLY.curevent, 100);
        st32(wabrly + _WABRLY.nextevent, Sdl.SDL_GetTicks() + 30);
        Nevent.nevent_setbyms(Nevent_h.NEVENT_FDBIOSBUSY, 30, fp_wabrlyout, Nevent_h.NEVENT_ABSOLUTE);
    }
}
