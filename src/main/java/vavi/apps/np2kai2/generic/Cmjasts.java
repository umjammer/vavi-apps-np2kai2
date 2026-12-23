// ported from np2kai: generic/cmjasts.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.JSEVT;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct._CMJAST;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cmjasts.c
 */
@SuppressWarnings("unused")
public final class Cmjasts {

    private Cmjasts() {}

    public static final int fp_js_getpcm = fn((Fn.V_III) Cmjasts::js_getpcm);
    public static final int fp_jsgetstat = fn((Fn.I_I) Cmjasts::jsgetstat);
    public static final int fp_jsmsg = fn((Fn.I_III) Cmjasts::jsmsg);
    public static final int fp_jsread = fn((Fn.I_II) Cmjasts::jsread);
    public static final int fp_jsrelease = fn((Fn.V_I) Cmjasts::jsrelease);
    public static final int fp_jswrite = fn((Fn.I_II) Cmjasts::jswrite);

    public static int jsread(int self, int data) {
        return 0;
    }

    public static int jswrite(int self, int data) {
        int js = 0;
        int pcm = 0;
        js = self + 1 * _COMMNG.SIZEOF;
        pcm = data << 5;
        st32(js + _CMJAST.pcm, pcm);
        if (Integer.compareUnsigned(ld32(js + _CMJAST.events), 512) < 0) {
            int e = 0;
            e = js + _CMJAST.event + ld32(js + _CMJAST.events) * JSEVT.SIZEOF;
            st32(e + JSEVT.clock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Sound.soundcfg + SOUNDCFG.lastclock));
            st32(e + JSEVT.pcm, pcm);
            st32(js + _CMJAST.events, ld32(js + _CMJAST.events) + 1);
            if (ld32(js + _CMJAST.events) == 512) {
                Sound.sound_sync();
            }
        }
        return 1;
    }

    public static int jsgetstat(int self) {
        return 0;
    }

    public static int jsmsg(int self, int msg, int param) {
        return 0;
    }

    public static void jsrelease(int self) {
        Libc.free(self);
    }

    public static void js_getpcm(int hdl, int pcm, int count) {
        int pcmdata = 0;
        int pos = 0;
        int pterm = 0;
        int e = 0;
        int eterm = 0;
        pos = 0;
        e = hdl + _CMJAST.event;
        eterm = e + ld32(hdl + _CMJAST.events) * JSEVT.SIZEOF;
        st32(hdl + _CMJAST.events, 0);
        pcmdata = ld32(hdl + _CMJAST.lastpcm);
        st32(hdl + _CMJAST.lastpcm, ld32(hdl + _CMJAST.pcm));
        while (e < eterm) {
            pterm = Integer.divideUnsigned(ld32(e + JSEVT.clock) * ld32(Sound.soundcfg + SOUNDCFG.hzbase), ld32(Sound.soundcfg + SOUNDCFG.clockbase));
            if (Integer.compareUnsigned(pterm, count) >= 0) {
                break;
            }
            while (Integer.compareUnsigned(pos, pterm) < 0) {
                pos++;
                st32(pcm, ld32(pcm) + pcmdata);
                st32(pcm + 4, ld32(pcm + 4) + pcmdata);
                pcm += 8;
            }
            pcmdata = ld32(e + JSEVT.pcm);
            e += JSEVT.SIZEOF;
        }
        count -= pos;
        if (e >= eterm) {
            pcmdata = ld32(hdl + _CMJAST.pcm);
        }
        if (pcmdata != 0) {
            while (count != 0) {
                count--;
                st32(pcm, ld32(pcm) + pcmdata);
                st32(pcm + 4, ld32(pcm + 4) + pcmdata);
                pcm += 8;
            }
        }
    }

    public static int cmjasts_create() {
        int ret = 0;
        int js = 0;
        L1: {
            ret = Libc.malloc(_COMMNG.SIZEOF + _CMJAST.SIZEOF);
            if (ret == 0) {
                break L1;
            }
            st32(ret + _COMMNG.connect, Commng_h.COMCONNECT_PARALLEL);
            st32(ret + _COMMNG.read, fp_jsread);
            st32(ret + _COMMNG.write, fp_jswrite);
            st32(ret + _COMMNG.getstat, fp_jsgetstat);
            st32(ret + _COMMNG.msg, fp_jsmsg);
            st32(ret + _COMMNG.release, fp_jsrelease);
            js = ret + 1 * _COMMNG.SIZEOF;
            Libc.memset(js, 0, _CMJAST.SIZEOF);
            Sound.sound_streamregist(js, fp_js_getpcm);
            return ret;
        }
        return 0;
    }
}
