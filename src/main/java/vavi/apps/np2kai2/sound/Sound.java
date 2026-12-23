// ported from np2kai: sound/sound.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Soundmng;
import vavi.apps.np2kai2.struct.CBTBL;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SNDSTREAM;
import vavi.apps.np2kai2.struct.SOUNDCFG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sound.c
 */
@SuppressWarnings("unused")
public final class Sound {

    private Sound() {}

    public static final int soundcfg = alloc(SOUNDCFG.SIZEOF, 4);
    public static final int sndstream = alloc(SNDSTREAM.SIZEOF, 4);
    public static int locks = 0;

    public static void streamreset() {
        st32(sndstream + SNDSTREAM.ptr, ld32(sndstream + SNDSTREAM.buffer));
        st32(sndstream + SNDSTREAM.remain, ld32(sndstream + SNDSTREAM.samples) + ld32(sndstream + SNDSTREAM.reserve));
        st32(sndstream + SNDSTREAM.cbreg, sndstream + SNDSTREAM.cb);
    }

    public static void streamprepare(int samples) {
        int cb = 0;
        int count = 0;
        count = Integer.compareUnsigned(ld32(sndstream + SNDSTREAM.remain), samples) < 0 ? ld32(sndstream + SNDSTREAM.remain) : samples;
        if (count != 0) {
            Libc.memset(ld32(sndstream + SNDSTREAM.ptr), 0, count * 2 * 4);
            cb = sndstream + SNDSTREAM.cb;
            while (cb < ld32(sndstream + SNDSTREAM.cbreg)) {
                Fn.V_III(ld32(cb + CBTBL.cbfn)).call(ld32(cb + CBTBL.hdl), ld32(sndstream + SNDSTREAM.ptr), count);
                cb += CBTBL.SIZEOF;
            }
            st32(sndstream + SNDSTREAM.ptr, ld32(sndstream + SNDSTREAM.ptr) + count * 2 * 4);
            st32(sndstream + SNDSTREAM.remain, ld32(sndstream + SNDSTREAM.remain) - count);
        }
    }

    public static int sound_create(int rate, int ms) {
        int samples = 0;
        int reserve = 0;
        L2: {
            L1: {
                Libc.memset(sndstream, 0, SNDSTREAM.SIZEOF);
                switch (rate) {
                case 11025:
                case 22050:
                case 44100:
                case 48000:
                case 88200:
                case 96000:
                case 176400:
                case 192000:
                    break;
                default:
                    return Common_h.FAILURE;
                }
                samples = Soundmng.soundmng_create(rate, ms);
                if (samples == 0) {
                    break L2;
                }
                Soundmng.soundmng_reset();
                st32(soundcfg + SOUNDCFG.rate, rate);
                sound_changeclock();
                reserve = 0;
                st32(sndstream + SNDSTREAM.buffer, Libc.malloc((samples + reserve) * 2 * 4));
                if (ld32(sndstream + SNDSTREAM.buffer) == 0) {
                    break L1;
                }
                st32(sndstream + SNDSTREAM.samples, samples);
                st32(sndstream + SNDSTREAM.reserve, reserve);
                streamreset();
                return Common_h.SUCCESS;
            }
            Soundmng.soundmng_destroy();
        }
        return Common_h.FAILURE;
    }

    public static void sound_destroy() {
        if (ld32(sndstream + SNDSTREAM.buffer) != 0) {
            // defined(SUPPORT_WAVEREC)
            Soundmng.soundmng_stop();
            streamreset();
            Soundmng.soundmng_destroy();
            Libc.free(ld32(sndstream + SNDSTREAM.buffer));
            st32(sndstream + SNDSTREAM.buffer, 0);
        }
    }

    public static void sound_reset() {
        if (ld32(sndstream + SNDSTREAM.buffer) != 0) {
            Soundmng.soundmng_reset();
            streamreset();
            st32(soundcfg + SOUNDCFG.lastclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock));
            Beepc.beep_eventreset();
        }
    }

    public static void sound_changeclock() {
        int clk = 0;
        int hz = 0;
        int hzmax = 0;
        if (ld32(sndstream + SNDSTREAM.buffer) == 0) {
            return;
        }
        // とりあえず 25で割り切れる。
        clk = Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 25);
        hz = Integer.divideUnsigned(ld32(soundcfg + SOUNDCFG.rate), 25);
        // で、クロック数に合せて調整。(64bit演算しろよな的)
        hzmax = (1 << 32 - 8) / (clk >>> 8);
        while (Integer.compareUnsigned(hzmax, hz) < 0) {
            clk = clk + 1 >>> 1;
            hz = hz + 1 >>> 1;
        }
        st32(soundcfg + SOUNDCFG.hzbase, hz);
        st32(soundcfg + SOUNDCFG.clockbase, clk);
        st32(soundcfg + SOUNDCFG.minclock, Integer.divideUnsigned(2 * clk, hz));
        st32(soundcfg + SOUNDCFG.lastclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock));
    }

    public static void sound_streamregist(int hdl, int cbfn) {
        if (ld32(sndstream + SNDSTREAM.buffer) != 0) {
            if (cbfn != 0 && ld32(sndstream + SNDSTREAM.cbreg) < sndstream + SNDSTREAM.cb + 16 * CBTBL.SIZEOF) {
                st32(ld32(sndstream + SNDSTREAM.cbreg) + CBTBL.hdl, hdl);
                st32(ld32(sndstream + SNDSTREAM.cbreg) + CBTBL.cbfn, cbfn);
                st32(sndstream + SNDSTREAM.cbreg, ld32(sndstream + SNDSTREAM.cbreg) + CBTBL.SIZEOF);
            }
        }
    }

    public static void sound_sync() {
        int length = 0;
        if (ld32(sndstream + SNDSTREAM.buffer) == 0) {
            return;
        }
        length = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(soundcfg + SOUNDCFG.lastclock);
        if (Integer.compareUnsigned(length, ld32(soundcfg + SOUNDCFG.minclock)) < 0) {
            return;
        }
        length = Integer.divideUnsigned(length * ld32(soundcfg + SOUNDCFG.hzbase), ld32(soundcfg + SOUNDCFG.clockbase));
        if (length == 0) {
            return;
        }
        // defined(SUPPORT_WAVEREC)
        streamprepare(length);
        st32(soundcfg + SOUNDCFG.lastclock, ld32(soundcfg + SOUNDCFG.lastclock) + Integer.divideUnsigned(length * ld32(soundcfg + SOUNDCFG.clockbase), ld32(soundcfg + SOUNDCFG.hzbase)));
        Beepc.beep_eventreset();
        st32(soundcfg + SOUNDCFG.writecount, ld32(soundcfg + SOUNDCFG.writecount) + length);
        if (Integer.compareUnsigned(ld32(soundcfg + SOUNDCFG.writecount), 100) >= 0) {
            st32(soundcfg + SOUNDCFG.writecount, 0);
            Soundmng.soundmng_sync();
        }
    }

    public static int sound_pcmlock() {
        int ret = 0;
        if (locks != 0) {
            return 0;
        }
        locks++;
        ret = ld32(sndstream + SNDSTREAM.buffer);
        if (ret != 0) {
            if (Integer.compareUnsigned(ld32(sndstream + SNDSTREAM.remain), ld32(sndstream + SNDSTREAM.reserve)) > 0) {
                streamprepare(ld32(sndstream + SNDSTREAM.remain) - ld32(sndstream + SNDSTREAM.reserve));
                st32(soundcfg + SOUNDCFG.lastclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                Beepc.beep_eventreset();
            }
        } else {
            locks--;
        }
        return ret;
    }

    public static void sound_pcmunlock(int hdl) {
        int leng = 0;
        if (hdl != 0) {
            leng = ld32(sndstream + SNDSTREAM.reserve) - ld32(sndstream + SNDSTREAM.remain);
            if (leng > 0) {
                // CopyMemory(sndstream.buffer,
                // sndstream.buffer + (sndstream.samples * 2),
                // (sndstream.samples * 2));
                Libc.memcpy(ld32(sndstream + SNDSTREAM.buffer), ld32(sndstream + SNDSTREAM.buffer) + ld32(sndstream + SNDSTREAM.samples) * 2 * 4, leng * 2 * 4);
            }
            st32(sndstream + SNDSTREAM.ptr, ld32(sndstream + SNDSTREAM.buffer) + leng * 2 * 4);
            // sndstream.remain = sndstream.samples + sndstream.reserve - leng;
            st32(sndstream + SNDSTREAM.remain, ld32(sndstream + SNDSTREAM.remain) + ld32(sndstream + SNDSTREAM.samples));
            locks--;
        }
    }
}
