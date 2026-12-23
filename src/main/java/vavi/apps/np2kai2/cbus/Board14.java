// ported from np2kai: cbus/board14.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.io.Pit;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.sound.Tms3631c;
import vavi.apps.np2kai2.sound.Tms3631g;
import vavi.apps.np2kai2.struct.MUSICGEN;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.struct._TMS3631;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * board14.c
 */
@SuppressWarnings("unused")
public final class Board14 {

    private Board14() {}

    /**
     * どうも 8253C-2は 4MHz/16らすい？
     * とりあえず 1996800/8を入力してみる... (ver0.71)
     */
    public static final int g_musicgen = alloc(MUSICGEN.SIZEOF, 4);
    public static final int s_tms3631 = alloc(_TMS3631.SIZEOF, 4);
    /**
     * ---- interface
     */
    public static final int musicgen_o0 = alloc(16, 4);
    public static final int musicgen_o1 = alloc(16, 4);
    public static final int musicgen_i0 = alloc(16, 4);
    public static final int musicgen_i1 = alloc(16, 4);

    public static final int fp_musicgen_i088 = fn((Fn.I_I) Board14::musicgen_i088);
    public static final int fp_musicgen_i08a = fn((Fn.I_I) Board14::musicgen_i08a);
    public static final int fp_musicgen_i08c = fn((Fn.I_I) Board14::musicgen_i08c);
    public static final int fp_musicgen_i08e = fn((Fn.I_I) Board14::musicgen_i08e);
    public static final int fp_musicgen_i188 = fn((Fn.I_I) Board14::musicgen_i188);
    public static final int fp_musicgen_i18c = fn((Fn.I_I) Board14::musicgen_i18c);
    public static final int fp_musicgen_i18e = fn((Fn.I_I) Board14::musicgen_i18e);
    public static final int fp_musicgen_o088 = fn((Fn.V_II) Board14::musicgen_o088);
    public static final int fp_musicgen_o08a = fn((Fn.V_II) Board14::musicgen_o08a);
    public static final int fp_musicgen_o08c = fn((Fn.V_II) Board14::musicgen_o08c);
    public static final int fp_musicgen_o188 = fn((Fn.V_II) Board14::musicgen_o188);
    public static final int fp_musicgen_o18c = fn((Fn.V_II) Board14::musicgen_o18c);
    public static final int fp_musicgen_o18e = fn((Fn.V_II) Board14::musicgen_o18e);
    public static final int fp_musicgenint = fn((Fn.V_I) Board14::musicgenint);

    static final int s_0 = cstr("14");

    /** initial values of the static data */
    public static void init_() {
        init32(musicgen_o0, fp_musicgen_o088, fp_musicgen_o08a, fp_musicgen_o08c);
        init32(musicgen_o1, fp_musicgen_o188, fp_musicgen_o188, fp_musicgen_o18c, fp_musicgen_o18e);
        init32(musicgen_i0, fp_musicgen_i088, fp_musicgen_i08a, fp_musicgen_i08c, fp_musicgen_i08e);
        init32(musicgen_i1, fp_musicgen_i188, fp_musicgen_i188, fp_musicgen_i18c, fp_musicgen_i18e);
    }

    /**
     * ---- 8253C-2
     * Get counter
     * @return The counter
     */
    public static int board14_pitcount() {
        int clk = 0;
        clk = Nevent.nevent_getremain(Nevent_h.NEVENT_MUSICGEN);
        if (clk >= 0) {
            clk = Integer.divideUnsigned(clk, ld32(Pccore.pccore + PCCORE.multiple));
            clk /= 8;
            if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) == 0) {
                clk = clk * 13 / 16;
            }
            return clk;
        }
        return 0;
    }

    /**
     * ---- intr
     */
    public static void setmusicgenevent(int cnt, int absolute) {
        if (Integer.compareUnsigned(cnt, 4) > 0) {
            cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        } else {
            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16;
        }
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) == 0) {
            cnt = Integer.divideUnsigned(cnt * 16, 13);
        }
        cnt *= 8;
        Nevent.nevent_set(Nevent_h.NEVENT_MUSICGEN, cnt, fp_musicgenint, absolute);
    }

    /**
     * Interrupt
     * @param[in] item A pointer to an event-item structure
     */
    public static void musicgenint(int item) {
        int pitch = 0;
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            pitch = Iocore.pit + _PIT.ch + 3 * _PITCH.SIZEOF;
            if ((ldu8(pitch + _PITCH.ctrl) & 0x0c) == 0x04) {
                // レートジェネレータ
                setmusicgenevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_RELATIVE);
            }
        }
        Pic.pic_setirq(0x0c);
    }

    /**
     * ---- I/O
     */
    public static void musicgen_o088(int port, int dat) {
        st8(g_musicgen + MUSICGEN.porta, dat);
    }

    public static void musicgen_o08a(int port, int dat) {
        st8(g_musicgen + MUSICGEN.portb, dat);
    }

    public static void musicgen_o08c(int port, int dat) {
        if ((dat & 0x80) != 0) {
            if ((ldu8(g_musicgen + MUSICGEN.portc) & 0x80) == 0) {
                st32(g_musicgen + MUSICGEN.sync, 1);
                st32(g_musicgen + MUSICGEN.ch, 0);
            } else if (ld32(g_musicgen + MUSICGEN.sync) != 0) {
                st32(g_musicgen + MUSICGEN.sync, 0);
                Sound.sound_sync();
                st8(g_musicgen + MUSICGEN.key + ld32(g_musicgen + MUSICGEN.ch), dat);
                Tms3631c.tms3631_setkey(s_tms3631, ld32(g_musicgen + MUSICGEN.ch) & 0xff, dat);
            } else if ((dat & 0x40) == 0 && (ldu8(g_musicgen + MUSICGEN.portc) & 0x40) != 0) {
                st32(g_musicgen + MUSICGEN.sync, 1);
                st32(g_musicgen + MUSICGEN.ch, ld32(g_musicgen + MUSICGEN.ch) + 1 & 7);
            }
        }
        st8(g_musicgen + MUSICGEN.portc, dat);
    }

    public static void musicgen_o188(int port, int dat) {
        Sound.sound_sync();
        st8(g_musicgen + MUSICGEN.mask, dat);
        Tms3631c.tms3631_setenable(s_tms3631, dat);
    }

    public static void musicgen_o18c(int port, int dat) {
        int pitch = 0;
        pitch = Iocore.pit + _PIT.ch + 3 * _PITCH.SIZEOF;
        if (Pit.pit_setcount(pitch, dat) == 0) {
            setmusicgenevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_ABSOLUTE);
        }
    }

    public static void musicgen_o18e(int port, int dat) {
        Pit.pit_setflag(Iocore.pit + _PIT.ch + 3 * _PITCH.SIZEOF, dat);
    }

    public static int musicgen_i088(int port) {
        return ldu8(g_musicgen + MUSICGEN.porta);
    }

    public static int musicgen_i08a(int port) {
        return ldu8(g_musicgen + MUSICGEN.portb);
    }

    public static int musicgen_i08c(int port) {
        return ldu8(g_musicgen + MUSICGEN.portc);
    }

    public static int musicgen_i08e(int port) {
        return 0x08;
    }

    public static int musicgen_i188(int port) {
        return ldu8(g_musicgen + MUSICGEN.mask);
    }

    public static int musicgen_i18c(int port) {
        return Pit.pit_getstat(Iocore.pit + _PIT.ch + 3 * _PITCH.SIZEOF);
    }

    public static int musicgen_i18e(int port) {
        return 0x80;
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     * @param[in] bEnable Indicates whether to enable or disable the board
     */
    public static void board14_reset(int pConfig, int bEnable) {
        Libc.memset(g_musicgen, 0, MUSICGEN.SIZEOF);
        Tms3631c.tms3631_reset(s_tms3631);
        if (bEnable != 0) {
            Soundrom.soundrom_load(0xcc000, s_0);
        }
    }

    /**
     * Bind
     */
    public static void board14_bind() {
        Sound.sound_streamregist(s_tms3631, Tms3631g.fp_tms3631_getpcm);
        Cbuscore.cbuscore_attachsndex(0x088, musicgen_o0, musicgen_i0);
        Cbuscore.cbuscore_attachsndex(0x188, musicgen_o1, musicgen_i1);
    }

    public static void board14_unbind() {
        Cbuscore.cbuscore_detachsndex(0x088);
        Cbuscore.cbuscore_detachsndex(0x188);
    }

    /**
     * Restore
     */
    public static void board14_allkeymake() {
        int i = 0;
        for (i = 0; i < 8; i = i + 1 & 0xff) {
            Tms3631c.tms3631_setkey(s_tms3631, i, ldu8(g_musicgen + MUSICGEN.key + i));
        }
    }
}
