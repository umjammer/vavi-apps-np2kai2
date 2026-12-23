// ported from np2kai: sound/beepc.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.BEEPCFG;
import vavi.apps.np2kai2.struct.BPEVENT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct._BEEP;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.struct._SYSPORT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * beepc.c
 */
@SuppressWarnings("unused")
public final class Beepc {

    private Beepc() {}

    public static final int g_beep = alloc(_BEEP.SIZEOF, 4);
    public static final int beepcfg = alloc(BEEPCFG.SIZEOF, 4);
    public static final int beep_data = alloc(2097152, 4);
    public static final int beep_time = alloc(4194304, 4);

    public static void beep_initialize(int rate) {
        st32(beepcfg + BEEPCFG.rate, rate);
        st32(beepcfg + BEEPCFG.vol, 2);
    }

    public static void beep_deinitialize() {
    }

    public static void beep_setvol(int vol) {
        st32(beepcfg + BEEPCFG.vol, vol & 3);
    }

    public static void beep_changeclock() {
        int hz = 0;
        int rate = 0;
        hz = Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 25);
        rate = Integer.divideUnsigned(ld32(beepcfg + BEEPCFG.rate), 25);
        st32(beepcfg + BEEPCFG.samplebase, Integer.divideUnsigned((1 << 16) * rate, hz));
    }

    public static void beep_reset() {
        beep_changeclock();
        Libc.memset(g_beep, 0, _BEEP.SIZEOF);
        st8(g_beep + _BEEP.mode, 1);
    }

    public static void beep_hzset(int cnt) {
        double hz = 0;
        Sound.sound_sync();
        st16(g_beep + _BEEP.hz, 0);
        if ((cnt & 0xff80) != 0 && ld32(beepcfg + BEEPCFG.rate) != 0) {
            hz = 65536.0 / 4.0 * (double) (ld32(Pccore.pccore + PCCORE.baseclock) & 0xffffffffL) / (double) (ld32(beepcfg + BEEPCFG.rate) & 0xffffffffL) / (double) cnt;
            if (hz < (double) 0x8000) {
                st16(g_beep + _BEEP.hz, (int) hz & 0xffff);
                return;
            }
        }
    }

    public static void beep_modeset() {
        int newmode = 0;
        newmode = ldu8(Iocore.pit + _PIT.ch + 1 * _PITCH.SIZEOF + _PITCH.ctrl) >> 2 & 3;
        if (ldu8(g_beep + _BEEP.mode) != newmode) {
            Sound.sound_sync();
            st8(g_beep + _BEEP.mode, newmode);
            beep_eventinit();
        }
    }

    public static void beep_eventset() {
        int evt = 0;
        int enable = 0;
        int clk = 0;
        enable = ld32(g_beep + _BEEP.low) & ld32(g_beep + _BEEP.buz);
        if (ld32(g_beep + _BEEP.enable) != enable) {
            if (Integer.compareUnsigned(ld32(g_beep + _BEEP.events), Beep_h.BEEPEVENT_MAX / 2) >= 0) {
                Sound.sound_sync();
            }
            st32(g_beep + _BEEP.enable, enable);
            if (Integer.compareUnsigned(ld32(g_beep + _BEEP.events), Beep_h.BEEPEVENT_MAX) < 0) {
                clk = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock);
                evt = g_beep + _BEEP.event + ld32(g_beep + _BEEP.events) * BPEVENT.SIZEOF;
                st32(g_beep + _BEEP.events, ld32(g_beep + _BEEP.events) + 1);
                st32(evt + BPEVENT.clock, (clk - ld32(g_beep + _BEEP.clock)) * ld32(beepcfg + BEEPCFG.samplebase));
                st32(evt + BPEVENT.enable, enable);
                st32(g_beep + _BEEP.clock, clk);
            }
        }
    }

    public static void beep_eventinit() {
        st32(g_beep + _BEEP.low, 0);
        st32(g_beep + _BEEP.enable, 0);
        st32(g_beep + _BEEP.lastenable, 0);
        st32(g_beep + _BEEP.clock, ld32(Sound.soundcfg + SOUNDCFG.lastclock));
        st32(g_beep + _BEEP.events, 0);
    }

    public static void beep_eventreset() {
        st32(g_beep + _BEEP.lastenable, ld32(g_beep + _BEEP.enable));
        st32(g_beep + _BEEP.clock, ld32(Sound.soundcfg + SOUNDCFG.lastclock));
        st32(g_beep + _BEEP.events, 0);
    }

    public static void beep_lheventset(int low) {
        if (ld32(g_beep + _BEEP.low) != low) {
            st32(g_beep + _BEEP.low, low);
            beep_eventset();
        }
    }

    public static void beep_oneventset() {
        int buz = 0;
        buz = (ldu8(Iocore.sysport + _SYSPORT.c) & 8) != 0 ? 0 : 1;
        if (ld32(g_beep + _BEEP.buz) != buz) {
            st32(g_beep + _BEEP.buz, buz);
            beep_eventset();
        }
    }
}
