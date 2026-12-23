// ported from np2kai: io/pit.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.cbus.Board14;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._BEEP;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.struct._RS232C;
import vavi.apps.np2kai2.struct._RS232CFIFO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pit.c
 */
@SuppressWarnings("unused")
public final class Pit {

    private Pit() {}

    public static int beep_mode_bit = 0;
    public static int beep_mode_bit_c = 0;
    /**
     * ---- I/F
     */
    public static final int pito71 = alloc(16, 4);
    public static final int piti71 = alloc(16, 4);

    public static final int fp_beeponeshot = fn((Fn.V_I) Pit::beeponeshot);
    public static final int fp_itimer_bind = fn((Fn.V_) Pit::itimer_bind);
    public static final int fp_itimer_reset = fn((Fn.V_I) Pit::itimer_reset);
    public static final int fp_pit_i71 = fn((Fn.I_I) Pit::pit_i71);
    public static final int fp_pit_o71 = fn((Fn.V_II) Pit::pit_o71);
    public static final int fp_pit_o73 = fn((Fn.V_II) Pit::pit_o73);
    public static final int fp_pit_o75 = fn((Fn.V_II) Pit::pit_o75);
    public static final int fp_pit_o77 = fn((Fn.V_II) Pit::pit_o77);
    public static final int fp_rs232ctimer = fn((Fn.V_I) Pit::rs232ctimer);
    public static final int fp_systimer = fn((Fn.V_I) Pit::systimer);

    /** initial values of the static data */
    public static void init_() {
        init32(pito71, fp_pit_o71, fp_pit_o73, fp_pit_o75, fp_pit_o77);
        init32(piti71, fp_pit_i71, fp_pit_i71, fp_pit_i71);
    }

    /**
     * --- Interval timer
     */
    public static void setsystimerevent(int cnt, int absolute) {
        int pitch = 0;
        pitch = Iocore.pit + _PIT.ch;
        if (Integer.compareUnsigned(cnt, 8) > 0) {
            // 根拠なし
            cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        } else {
            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16;
        }
        Nevent.nevent_set(Nevent_h.NEVENT_ITIMER, cnt, fp_systimer, absolute);
    }

    public static void systimer(int item) {
        int pitch = 0;
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            pitch = Iocore.pit + _PIT.ch;
            if ((ldu8(pitch + _PITCH.flag) & Pit_h.PIT_FLAG_I) != 0) {
                st8(pitch + _PITCH.flag, ldu8(pitch + _PITCH.flag) & ~Pit_h.PIT_FLAG_I);
                Pic.pic_setirq(0);
            }
            if ((ldu8(pitch + _PITCH.ctrl) & 0x0c) == 0x04) {
                // レートジェネレータ
                st8(pitch + _PITCH.flag, ldu8(pitch + _PITCH.flag) | Pit_h.PIT_FLAG_I);
                setsystimerevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_RELATIVE);
            } else {
                setsystimerevent(0, Nevent_h.NEVENT_RELATIVE);
            }
        }
    }

    public static void setbeepeventex(int cnt, int absolute) {
        if (Integer.compareUnsigned(cnt, 2) > 0) {
            cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        } else {
            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16;
        }
        while (Integer.compareUnsigned(cnt, 0x100000) < 0) {
            cnt <<= 1;
        }
        Nevent.nevent_set(Nevent_h.NEVENT_BEEP, cnt, fp_beeponeshot, absolute);
    }

    public static void setbeepevent(int cnt, int absolute) {
        if (Integer.compareUnsigned(cnt, 2) > 0) {
            cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        } else {
            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16;
        }
        Nevent.nevent_set(Nevent_h.NEVENT_BEEP, cnt, fp_beeponeshot, absolute);
    }

    public static void beeponeshot(int item) {
        int pitch = 0;
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            pitch = Iocore.pit + _PIT.ch + 1 * _PITCH.SIZEOF;
            if ((ldu8(pitch + _PITCH.ctrl) & 0x0c) == 0) {
                Beepc.beep_lheventset(0);
            }
            if ((ldu8(pitch + _PITCH.ctrl) & 0x06) == 0x02) {
                setbeepeventex(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_RELATIVE);
            }
        }
    }

    /**
     * --- RS-232C
     */
    public static void setrs232cevent(int cnt, int absolute) {
        if (Integer.compareUnsigned(cnt, 1) > 0) {
            cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        } else {
            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16;
        }
        cnt *= ld32(Iocore.rs232c + _RS232C.mul);
        Nevent.nevent_set(Nevent_h.NEVENT_RS232C, cnt, fp_rs232ctimer, absolute);
    }

    public static void rs232ctimer(int item) {
        final int fp = enter(64);
        int pitch = 0;
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            pitch = Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF;
            if ((ldu8(pitch + _PITCH.flag) & Pit_h.PIT_FLAG_I) != 0) {
                // pitch->flag &= ‾PIT_FLAG_I;
                Serial.rs232c_callback();
            }
            if ((ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast) & 0x80) != 0) {
                // V FASTモード
                final int speedtbl = fp + 0;
                init32(speedtbl, 0, 115200, 57600, 38400, 28800, 0, 19200, 0, 14400, 0, 0, 0, 9600, 0, 0, 0);
                int speed = 0;
                speed = ld32(speedtbl + (ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast) & 0xf) * 4);
                if (speed != 0) {
                    Nevent.nevent_set(Nevent_h.NEVENT_RS232C, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) * 8, speed), fp_rs232ctimer, Nevent_h.NEVENT_RELATIVE);
                } else {
                    Nevent.nevent_set(Nevent_h.NEVENT_RS232C, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) * 8, 9600), fp_rs232ctimer, Nevent_h.NEVENT_RELATIVE);
                }
            } else if ((ldu8(pitch + _PITCH.ctrl) & 0x0c) == 0x04) {
                // レートジェネレータ
                setrs232cevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_RELATIVE);
            } else {
                setrs232cevent(0, Nevent_h.NEVENT_RELATIVE);
            }
        }
        leave(fp + 64);
    }

    public static int getcount(int pitch) {
        int clk = 0;
        switch (ldu8(pitch + _PITCH.ch)) {
        case 0:
            clk = Nevent.nevent_getremain(Nevent_h.NEVENT_ITIMER);
            break;
        case 1:
            switch (ldu8(pitch + _PITCH.ctrl) & 0x06) {
                // ?
                // case 0x00:
            case 0x04:
                return ldu16(pitch + _PITCH.value);
            case 0x06:
                return ldu16(pitch + _PITCH.value) & ~1;
            }
            clk = Nevent.nevent_getremain(Nevent_h.NEVENT_BEEP);
            if (clk >= 0) {
                clk = Integer.divideUnsigned(clk, ld32(Pccore.pccore + PCCORE.multiple));
                if (ldu16(pitch + _PITCH.value) > 2) {
                    clk %= ldu16(pitch + _PITCH.value);
                } else {
                    clk = clk & 0xffff;
                }
                return clk;
            }
        case 2:
            clk = Nevent.nevent_getremain(Nevent_h.NEVENT_RS232C);
            break;
        case 3:
            return Board14.board14_pitcount();
        default:
            clk = 0;
            break;
        }
        if (clk > 0) {
            return Integer.divideUnsigned(clk, ld32(Pccore.pccore + PCCORE.multiple));
        }
        return 0;
    }

    public static void latchcmd(int pitch, int ctrl) {
        int flag = 0;
        flag = ldu8(pitch + _PITCH.flag);
        if ((ctrl & Pit_h.PIT_LATCH_S) == 0) {
            flag = flag | Pit_h.PIT_FLAG_S;
            st8(pitch + _PITCH.stat, ldu8(pitch + _PITCH.ctrl));
        }
        if ((ctrl & Pit_h.PIT_LATCH_C) == 0) {
            flag = flag | Pit_h.PIT_FLAG_C;
            flag = flag & ~Pit_h.PIT_FLAG_L;
            st16(pitch + _PITCH.latch, getcount(pitch) & 0xffff);
        }
        st8(pitch + _PITCH.flag, flag);
    }

    public static void pit_setflag(int pitch, int value) {
        if ((value & Pit_h.PIT_CTRL_RL) != 0) {
            st8(pitch + _PITCH.ctrl, value & 0x3f | Pit_h.PIT_STAT_CMD);
            st8(pitch + _PITCH.flag, ldu8(pitch + _PITCH.flag) & ~(Pit_h.PIT_FLAG_R | Pit_h.PIT_FLAG_W | Pit_h.PIT_FLAG_L | Pit_h.PIT_FLAG_S | Pit_h.PIT_FLAG_C));
        } else {
            // latch
            latchcmd(pitch, ~Pit_h.PIT_LATCH_C & 0xff);
        }
    }

    /**
     * RS-232C通信速度設定　関連: serial.c rs232c_vfast_setrs232cspeed
     */
    public static void pit_setrs232cspeed(int value) {
        final int fp = enter(32);
        if (Serial.cm_rs232c != 0) {
            if ((ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast) & 0x80) == 0) {
                if (value > 0) {
                    if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x30) == 0x30) {
                        // とりあえず調歩同期だけ
                        final int newvalue_p = fp + 0;
                        final int mul = fp + 4;
                        init32(mul, 1, 1, 16, 64);
                        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
                            st32(newvalue_p, 9600 * 208 / ld32(mul + (ldu8(Iocore.rs232c + _RS232C.rawmode) & 0x3) * 4) / value);
                        } else {
                            st32(newvalue_p, 9600 * 256 / ld32(mul + (ldu8(Iocore.rs232c + _RS232C.rawmode) & 0x3) * 4) / value);
                        }
                        if (ld32(newvalue_p) <= 38400) {
                            // XXX: 大きすぎるのは無視
                            Fn.I_III(ld32(Serial.cm_rs232c + _COMMNG.msg)).call(Serial.cm_rs232c, Commng_h.COMMSG_CHANGESPEED, newvalue_p);
                        }
                    }
                }
            }
            Fn.I_III(ld32(Serial.cm_rs232c + _COMMNG.msg)).call(Serial.cm_rs232c, Commng_h.COMMSG_CHANGEMODE, Iocore.rs232c + _RS232C.rawmode);
        }
        leave(fp + 32);
    }

    public static int pit_setcount(int pitch, int value) {
        int flag = 0;
        switch (ldu8(pitch + _PITCH.ctrl) & Pit_h.PIT_CTRL_RL) {
        case Pit_h.PIT_RL_L:
            st16(pitch + _PITCH.value, value);
            break;
        case Pit_h.PIT_RL_H:
            st16(pitch + _PITCH.value, value << 8);
            break;
        case Pit_h.PIT_RL_ALL:
            flag = ldu8(pitch + _PITCH.flag);
            st8(pitch + _PITCH.flag, flag ^ Pit_h.PIT_FLAG_W);
            if ((flag & Pit_h.PIT_FLAG_W) == 0) {
                st16(pitch + _PITCH.value, ldu16(pitch + _PITCH.value) & 0xff00);
                st16(pitch + _PITCH.value, ldu16(pitch + _PITCH.value) + value & 0xffff);
                return 1 == 1 ? 1 : 0;
            }
            st16(pitch + _PITCH.value, ldu16(pitch + _PITCH.value) & 0x00ff);
            st16(pitch + _PITCH.value, ldu16(pitch + _PITCH.value) + (value << 8) & 0xffff);
            break;
        }
        st8(pitch + _PITCH.ctrl, ldu8(pitch + _PITCH.ctrl) & ~Pit_h.PIT_STAT_CMD);
        if ((ldu8(pitch + _PITCH.ctrl) & 0x06) == 0x02 && (ldu8(pitch + _PITCH.flag) & Pit_h.PIT_FLAG_I) != 0) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int pit_getstat(int pitch) {
        int flag = 0;
        int rl = 0;
        int w = 0;
        int ret = 0;
        flag = ldu8(pitch + _PITCH.flag);
        if ((flag & Pit_h.PIT_FLAG_S) != 0) {
            flag = flag & ~Pit_h.PIT_FLAG_S;
            ret = ldu8(pitch + _PITCH.stat);
        } else {
            rl = ldu8(pitch + _PITCH.ctrl) & Pit_h.PIT_CTRL_RL;
            if ((flag & (Pit_h.PIT_FLAG_C | Pit_h.PIT_FLAG_L)) != 0) {
                flag = flag & ~Pit_h.PIT_FLAG_C;
                if (rl == Pit_h.PIT_RL_ALL) {
                    flag = flag ^ Pit_h.PIT_FLAG_L;
                }
                w = ldu16(pitch + _PITCH.latch);
            } else {
                w = getcount(pitch) & 0xffff;
            }
            switch (rl) {
            case Pit_h.PIT_RL_L:
                ret = w & 0xff;
                break;
            case Pit_h.PIT_RL_H:
                ret = w >> 8;
                break;
            case Pit_h.PIT_RL_ALL:
            default:
                if ((flag & Pit_h.PIT_FLAG_R) == 0) {
                    ret = w & 0xff;
                } else {
                    ret = w >> 8;
                }
                flag = flag ^ Pit_h.PIT_FLAG_R;
                break;
            }
        }
        st8(pitch + _PITCH.flag, flag);
        return ret;
    }

    /**
     * ---- I/O
     * system timer
     */
    public static void pit_o71(int port, int dat) {
        int pitch = 0;
        pitch = Iocore.pit + _PIT.ch;
        if (pit_setcount(pitch, dat) != 0) {
            return;
        }
        st8(Iocore.pic + _PIC.pi + _PICITEM.irr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.irr) & ~1);
        st8(pitch + _PITCH.flag, ldu8(pitch + _PITCH.flag) | Pit_h.PIT_FLAG_I);
        setsystimerevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_ABSOLUTE);
    }

    /**
     * beep
     */
    public static void pit_o73(int port, int dat) {
        int pitch = 0;
        if (ldu8(Beepc.g_beep + _BEEP.mode) == 0) {
            switch (beep_mode_bit) {
            case 0:
                st16(Beepc.beep_data + ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) * 2, dat);
                break;
            case 1:
                st16(Beepc.beep_data + ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) * 2, dat << 8);
                break;
            case 2:
                if (beep_mode_bit_c == 0) {
                    st16(Beepc.beep_data + ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) * 2, dat);
                } else {
                    st16(Beepc.beep_data + ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) * 2, ldu16(Beepc.beep_data + ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) * 2) + (dat << 8) & 0xffff);
                }
                break;
            }
            st32(Beepc.beep_time + ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock));
            if (!(beep_mode_bit == 2 && beep_mode_bit_c == 0)) {
                st32(Beepc.g_beep + _BEEP.beep_data_load_loc, ld32(Beepc.g_beep + _BEEP.beep_data_load_loc) + 1);
                if (Integer.compareUnsigned(ld32(Beepc.g_beep + _BEEP.beep_data_load_loc), 0x100000) >= 0) {
                    st32(Beepc.g_beep + _BEEP.beep_data_load_loc, 0);
                }
                st32(Beepc.g_beep + _BEEP.beep_laskclk, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock));
            }
            beep_mode_bit_c ^= 1;
        }
        pitch = Iocore.pit + _PIT.ch + 1 * _PITCH.SIZEOF;
        if (pit_setcount(pitch, dat) != 0) {
            return;
        }
        setbeepevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_ABSOLUTE);
        Beepc.beep_lheventset(1);
        // ver0.79
        if ((ldu8(pitch + _PITCH.ctrl) & 0x0c) != 0) {
            Beepc.beep_hzset(ldu16(pitch + _PITCH.value));
        }
    }

    /**
     * rs-232c
     */
    public static void pit_o75(int port, int dat) {
        int pitch = 0;
        int oldvalue = 0;
        pitch = Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF;
        oldvalue = ldu16(pitch + _PITCH.value);
        if (pit_setcount(pitch, dat) != 0) {
            if (ldu16(pitch + _PITCH.value) != oldvalue) {
                pit_setrs232cspeed(ldu16(pitch + _PITCH.value));
            }
            return;
        }
        if (ldu16(pitch + _PITCH.value) != oldvalue) {
            pit_setrs232cspeed(ldu16(pitch + _PITCH.value));
        }
        st8(pitch + _PITCH.flag, ldu8(pitch + _PITCH.flag) | Pit_h.PIT_FLAG_I);
        Serial.rs232c_open();
        setrs232cevent(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_ABSOLUTE);
    }

    /**
     * ctrl
     */
    public static void pit_o77(int port, int dat) {
        int chnum = 0;
        int pitch = 0;
        if ((dat & 0xC0) == 0x40) {
            if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) - ld32(Beepc.g_beep + _BEEP.beep_laskclk), 20000000) >= 0) {
                st32(Beepc.g_beep + _BEEP.beep_data_load_loc, 0);
                st32(Beepc.g_beep + _BEEP.beep_data_curr_loc, 0);
            }
            beep_mode_bit = (dat >> 4 & 3) - 1;
            beep_mode_bit_c = 0;
        }
        chnum = dat >> 6 & 3;
        if (chnum != 3) {
            pitch = Iocore.pit + _PIT.ch + chnum * _PITCH.SIZEOF;
            pit_setflag(pitch, dat);
            if (chnum == 0) {
                // 書込みで itimerのirrがリセットされる…
                st8(Iocore.pic + _PIC.pi + _PICITEM.irr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.irr) & ~1);
                if ((dat & 0x30) != 0) {
                    // 一応ラッチ時は割り込みをセットしない
                    st8(pitch + _PITCH.flag, ldu8(pitch + _PITCH.flag) | Pit_h.PIT_FLAG_I);
                }
            }
            if (chnum == 1) {
                Beepc.beep_modeset();
            }
        } else {
            for (chnum = 0; Integer.compareUnsigned(chnum, 3) < 0; chnum++) {
                if ((dat & 2 << chnum) != 0) {
                    latchcmd(Iocore.pit + _PIT.ch + chnum * _PITCH.SIZEOF, dat);
                }
            }
        }
    }

    public static int pit_i71(int port) {
        return pit_getstat(Iocore.pit + _PIT.ch + (port >>> 1 & 3) * _PITCH.SIZEOF);
    }

    public static void itimer_reset(int pConfig) {
        int beepcnt = 0;
        Libc.memset(Iocore.pit, 0, _PIT.SIZEOF);
        beepcnt = (ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0 ? 998 : 1229;
        st8(Iocore.pit + _PIT.ch + _PITCH.ctrl, 0x30);
        st8(Iocore.pit + _PIT.ch + _PITCH.ch, 0);
        st8(Iocore.pit + _PIT.ch + _PITCH.flag, Pit_h.PIT_FLAG_I);
        st8(Iocore.pit + _PIT.ch + _PITCH.ctrl, 0x56 & 0x3f);
        st8(Iocore.pit + _PIT.ch + 1 * _PITCH.SIZEOF + _PITCH.ch, 1);
        st16(Iocore.pit + _PIT.ch + 1 * _PITCH.SIZEOF + _PITCH.value, beepcnt);
        st8(Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF + _PITCH.ctrl, 0xb6 & 0x3f);
        st8(Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF + _PITCH.ch, 2);
        st8(Iocore.pit + _PIT.ch + 3 * _PITCH.SIZEOF + _PITCH.ctrl, 0x36);
        st8(Iocore.pit + _PIT.ch + 3 * _PITCH.SIZEOF + _PITCH.ch, 3);
        st8(Iocore.pit + _PIT.ch + 4 * _PITCH.SIZEOF + _PITCH.ctrl, 0x36);
        st8(Iocore.pit + _PIT.ch + 4 * _PITCH.SIZEOF + _PITCH.ch, 4);
        setsystimerevent(0, Nevent_h.NEVENT_ABSOLUTE);
        Beepc.beep_lheventset(1);
        // ver0.79
        Beepc.beep_hzset(beepcnt);
        // setrs232cevent(0, NEVENT_ABSOLUTE);
    }

    public static void itimer_bind() {
        Iocore.iocore_attachsysoutex(0x0071, 0x0cf1, pito71, 4);
        Iocore.iocore_attachsysinpex(0x0071, 0x0cf1, piti71, 4);
        Iocore.iocore_attachout(0x3fd9, fp_pit_o71);
        Iocore.iocore_attachout(0x3fdb, fp_pit_o73);
        Iocore.iocore_attachout(0x3fdd, fp_pit_o75);
        Iocore.iocore_attachout(0x3fdf, fp_pit_o77);
        Iocore.iocore_attachinp(0x3fd9, fp_pit_i71);
        Iocore.iocore_attachinp(0x3fdb, fp_pit_i71);
        Iocore.iocore_attachinp(0x3fdd, fp_pit_i71);
    }
}
