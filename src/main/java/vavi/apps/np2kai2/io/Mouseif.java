// ported from np2kai: io/mouseif.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Mousemng;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._MOUSEIF;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct.uPD8255;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * mouseif.c
 */
@SuppressWarnings("unused")
public final class Mouseif {

    private Mouseif() {}

    /**
     * マウス ver0.28
     * 一部のゲームでマウスデータを切り捨てるので正常な動かなくなる事がある
     * それを救う為に 均等に移動データが伝わるようにしなければならない
     */
    public static int mouseif_limitcounter = 0;
    public static int mouseif_test = 0;
    /**
     * 絶対座標モードと相対座標移動量の食い違い問題を抑制するために、このフラグが0より大きいときはマウス移動量を0にする
     */
    public static int mouseif_absflag = 0;

    public static final int fp_mouseif_bind = fn((Fn.V_) Mouseif::mouseif_bind);
    public static final int fp_mouseif_i7fd9 = fn((Fn.I_I) Mouseif::mouseif_i7fd9);
    public static final int fp_mouseif_i7fdb = fn((Fn.I_I) Mouseif::mouseif_i7fdb);
    public static final int fp_mouseif_i7fdd = fn((Fn.I_I) Mouseif::mouseif_i7fdd);
    public static final int fp_mouseif_o7fd9 = fn((Fn.V_II) Mouseif::mouseif_o7fd9);
    public static final int fp_mouseif_o7fdb = fn((Fn.V_II) Mouseif::mouseif_o7fdb);
    public static final int fp_mouseif_o7fdd = fn((Fn.V_II) Mouseif::mouseif_o7fdd);
    public static final int fp_mouseif_o7fdf = fn((Fn.V_II) Mouseif::mouseif_o7fdf);
    public static final int fp_mouseif_obfdb = fn((Fn.V_II) Mouseif::mouseif_obfdb);
    public static final int fp_mouseif_reset = fn((Fn.V_I) Mouseif::mouseif_reset);
    public static final int fp_mouseint = fn((Fn.V_I) Mouseif::mouseint);

    public static void mouseif_sync() {
        // 前回の分を補正
        st16(Iocore.mouseif + _MOUSEIF.x, (short) (lds16(Iocore.mouseif + _MOUSEIF.x) + lds16(Iocore.mouseif + _MOUSEIF.rx)));
        st16(Iocore.mouseif + _MOUSEIF.y, (short) (lds16(Iocore.mouseif + _MOUSEIF.y) + lds16(Iocore.mouseif + _MOUSEIF.ry)));
        // 今回の移動量を取得
        st8(Iocore.mouseif + _MOUSEIF.b, Mousemng.mousemng_getstat(Iocore.mouseif + _MOUSEIF.sx, Iocore.mouseif + _MOUSEIF.sy, 1));
        if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) == 3) {
            st8(Iocore.mouseif + _MOUSEIF.b, ldu8(Iocore.mouseif + _MOUSEIF.b) & Keystat.keystat_getmouse(Iocore.mouseif + _MOUSEIF.sx, Iocore.mouseif + _MOUSEIF.sy));
        }
        if (mouseif_absflag > 0) {
            // マウスカーソルブレ回避のために移動量を0にする
            if (lds16(Iocore.mouseif + _MOUSEIF.sx) != 0 || lds16(Iocore.mouseif + _MOUSEIF.sy) != 0) {
                // 全く動かないと反応しないことがあるので、1pxぶれさせる
                int absx = lds16(Iocore.mouseif + _MOUSEIF.sx) >= 0 ? lds16(Iocore.mouseif + _MOUSEIF.sx) : -lds16(Iocore.mouseif + _MOUSEIF.sx);
                int absy = lds16(Iocore.mouseif + _MOUSEIF.sy) >= 0 ? lds16(Iocore.mouseif + _MOUSEIF.sy) : -lds16(Iocore.mouseif + _MOUSEIF.sy);
                int delta = absx > absy ? absx : absy;
                if (delta > 0) {
                    st16(Iocore.mouseif + _MOUSEIF.sx, (short) (lds16(Iocore.mouseif + _MOUSEIF.sx) / delta));
                    st16(Iocore.mouseif + _MOUSEIF.sy, (short) (lds16(Iocore.mouseif + _MOUSEIF.sy) / delta));
                }
            } else {
                st16(Iocore.mouseif + _MOUSEIF.sx, 0);
                st16(Iocore.mouseif + _MOUSEIF.sy, 0);
            }
        }
        st16(Iocore.mouseif + _MOUSEIF.rx, lds16(Iocore.mouseif + _MOUSEIF.sx));
        st16(Iocore.mouseif + _MOUSEIF.ry, lds16(Iocore.mouseif + _MOUSEIF.sy));
        st32(Iocore.mouseif + _MOUSEIF.lastc, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
        // XXX: 何故かマウスイベントが消えることがあるので復活させる･･･ np21w ver.0.86
        // rev.79
        if ((ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc) & 0x10) == 0) {
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_MOUSE) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_MOUSE, ld32(Iocore.mouseif + _MOUSEIF.intrclock) << ldu8(Iocore.mouseif + _MOUSEIF.timing), fp_mouseint, Nevent_h.NEVENT_ABSOLUTE);
            }
        }
    }

    public static void calc_mousexy() {
        int clk = 0;
        int diff = 0;
        clk = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock);
        diff = clk - ld32(Iocore.mouseif + _MOUSEIF.lastc);
        if (diff >= 2000) {
            int dx = 0;
            int dy = 0;
            st8(Iocore.mouseif + _MOUSEIF.rapid, ldu8(Iocore.mouseif + _MOUSEIF.rapid) ^ 0xa0);
            diff /= 1000;
            dx = lds16(Iocore.mouseif + _MOUSEIF.sx);
            if (dx > 0) {
                dx = Integer.divideUnsigned(dx * diff, ld32(Iocore.mouseif + _MOUSEIF.moveclock));
                if (dx > lds16(Iocore.mouseif + _MOUSEIF.rx)) {
                    dx = lds16(Iocore.mouseif + _MOUSEIF.rx);
                }
            } else if (dx < 0) {
                dx *= -1;
                dx = Integer.divideUnsigned(dx * diff, ld32(Iocore.mouseif + _MOUSEIF.moveclock));
                dx *= -1;
                if (dx < lds16(Iocore.mouseif + _MOUSEIF.rx)) {
                    dx = lds16(Iocore.mouseif + _MOUSEIF.rx);
                }
            }
            st16(Iocore.mouseif + _MOUSEIF.x, (short) (lds16(Iocore.mouseif + _MOUSEIF.x) + dx));
            st16(Iocore.mouseif + _MOUSEIF.rx, (short) (lds16(Iocore.mouseif + _MOUSEIF.rx) - dx));
            dy = lds16(Iocore.mouseif + _MOUSEIF.sy);
            if (dy > 0) {
                dy = Integer.divideUnsigned(dy * diff, ld32(Iocore.mouseif + _MOUSEIF.moveclock));
                if (dy > lds16(Iocore.mouseif + _MOUSEIF.ry)) {
                    dy = lds16(Iocore.mouseif + _MOUSEIF.ry);
                }
            } else if (dy < 0) {
                dy *= -1;
                dy = Integer.divideUnsigned(dy * diff, ld32(Iocore.mouseif + _MOUSEIF.moveclock));
                dy *= -1;
                if (dy < lds16(Iocore.mouseif + _MOUSEIF.ry)) {
                    dy = lds16(Iocore.mouseif + _MOUSEIF.ry);
                }
            }
            st16(Iocore.mouseif + _MOUSEIF.y, (short) (lds16(Iocore.mouseif + _MOUSEIF.y) + dy));
            st16(Iocore.mouseif + _MOUSEIF.ry, (short) (lds16(Iocore.mouseif + _MOUSEIF.ry) - dy));
            st32(Iocore.mouseif + _MOUSEIF.lastc, ld32(Iocore.mouseif + _MOUSEIF.lastc) + diff * 1000);
        }
    }

    public static void mouseint(int item) {
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            if ((ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc) & 0x10) == 0) {
                Pic.pic_setirq(0x0d);
                Nevent.nevent_set(Nevent_h.NEVENT_MOUSE, ld32(Iocore.mouseif + _MOUSEIF.intrclock) << ldu8(Iocore.mouseif + _MOUSEIF.timing), fp_mouseint, Nevent_h.NEVENT_RELATIVE);
            }
        }
    }

    public static void setportc(int value) {
        if ((value & 0x80) != 0 && (ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc) & 0x80) == 0) {
            calc_mousexy();
            st16(Iocore.mouseif + _MOUSEIF.latch_x, lds16(Iocore.mouseif + _MOUSEIF.x));
            st16(Iocore.mouseif + _MOUSEIF.x, 0);
            st16(Iocore.mouseif + _MOUSEIF.latch_y, lds16(Iocore.mouseif + _MOUSEIF.y));
            st16(Iocore.mouseif + _MOUSEIF.y, 0);
            mouseif_limitcounter = 4;
            // XXX:
            // カウンタがオーバーフローしてマウスカーソルが暴走するのを回避。ただし、オーバーフロー前提の物があるのでオーバーフローしっぱなしならそのままの値を渡す。
            if (lds16(Iocore.mouseif + _MOUSEIF.latch_x) > 127) {
                st16(Iocore.mouseif + _MOUSEIF.latch_x, 127);
            } else if (lds16(Iocore.mouseif + _MOUSEIF.latch_x) < -128) {
                st16(Iocore.mouseif + _MOUSEIF.latch_x, -128);
            }
            if (lds16(Iocore.mouseif + _MOUSEIF.latch_y) > 127) {
                st16(Iocore.mouseif + _MOUSEIF.latch_y, 127);
            } else if (lds16(Iocore.mouseif + _MOUSEIF.latch_y) < -128) {
                st16(Iocore.mouseif + _MOUSEIF.latch_y, -128);
            }
        }
        if (((value ^ ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc)) & 0x10) != 0) {
            if ((value & 0x10) == 0) {
                if (Nevent.nevent_iswork(Nevent_h.NEVENT_MOUSE) == 0) {
                    // 割り込みを入れとく → 割り込みはやめとく ver0.86 rev51
                    // pic_setirq(0x0d);
                    Nevent.nevent_set(Nevent_h.NEVENT_MOUSE, ld32(Iocore.mouseif + _MOUSEIF.intrclock) << ldu8(Iocore.mouseif + _MOUSEIF.timing), fp_mouseint, Nevent_h.NEVENT_ABSOLUTE);
                }
            }
        }
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc, value);
    }

    /**
     * ---- I/O
     */
    public static void mouseif_o7fd9(int port, int dat) {
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.porta, dat);
    }

    public static void mouseif_o7fdb(int port, int dat) {
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portb, dat);
    }

    public static void mouseif_o7fdd(int port, int dat) {
        setportc(dat);
    }

    public static void mouseif_o7fdf(int port, int dat) {
        int portc = 0;
        int sft = 0;
        portc = 0;
        if ((dat & Lsidef_h.uPD8255_CTRL) != 0) {
            st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.mode, dat);
        } else {
            sft = dat >> 1 & 7;
            portc = ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc);
            portc = portc & ~(1 << sft);
            portc = (portc | (dat & 1) << sft) & 0xff;
        }
        setportc(portc);
    }

    public static int mouseif_i7fd9(int port) {
        int x = 0;
        int y = 0;
        int ret = 0;
        int portc = 0;
        if ((ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.mode) & Lsidef_h.uPD8255_PORTA) != 0) {
            calc_mousexy();
            ret = ldu8(Iocore.mouseif + _MOUSEIF.b);
            if (ldu8(Pccore.np2cfg + NP2CFG.MOUSERAPID) != 0) {
                ret = ret | ldu8(Iocore.mouseif + _MOUSEIF.rapid);
            }
            ret = ret & 0xf0;
            ret = ret | 0x40;
            // for shizuku
            portc = ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc);
            if ((portc & 0x80) != 0) {
                x = lds16(Iocore.mouseif + _MOUSEIF.latch_x);
                y = lds16(Iocore.mouseif + _MOUSEIF.latch_y);
            } else {
                x = lds16(Iocore.mouseif + _MOUSEIF.x);
                y = lds16(Iocore.mouseif + _MOUSEIF.y);
            }
            if (mouseif_absflag > 0) {
                mouseif_absflag--;
            }
            if ((portc & 0x40) != 0) {
                x = y;
            }
            if (mouseif_limitcounter > 0) {
                if (ldu8(Pccore.np2cfg + NP2CFG.slowmous) != 0) {
                    if (x < -16) {
                        x = -16;
                    }
                    if (x > 15) {
                        x = 15;
                    }
                } else {
                    if (x < -128) {
                        x = -128;
                    }
                    if (x > 127) {
                        x = 127;
                    }
                }
                mouseif_limitcounter--;
            }
            if ((portc & 0x20) == 0) {
                ret = ret | x & 0x0f;
            } else {
                ret = ret | x >> 4 & 0x0f;
            }
            return ret;
        } else {
            return ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.porta);
        }
    }

    public static int mouseif_i7fdb(int port) {
        if ((ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.mode) & Lsidef_h.uPD8255_PORTB) != 0) {
            return 0x40;
        } else {
            return ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portb);
        }
    }

    public static int mouseif_i7fdd(int port) {
        int mode = 0;
        int ret = 0;
        mode = ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.mode);
        ret = ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc);
        if ((mode & Lsidef_h.uPD8255_PORTCH) != 0) {
            ret = ret & 0x1f;
        }
        if ((mode & Lsidef_h.uPD8255_PORTCL) != 0) {
            ret = ret & 0xf0;
            ret = ret | 0x08;
            ret = ret | ldu8(Pccore.pccore + PCCORE.dipsw + 2) >> 5 & 0x04;
            ret = ret | ~ldu8(Pccore.pccore + PCCORE.dipsw) >> 4 & 0x03;
        }
        return ret;
    }

    public static void mouseif_obfdb(int port, int dat) {
        st8(Iocore.mouseif + _MOUSEIF.timing, dat & 3);
    }

    /**
     * ---- I/F
     */
    public static void mouseif_reset(int pConfig) {
        Libc.memset(Iocore.mouseif, 0, _MOUSEIF.SIZEOF);
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.porta, 0x00);
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portb, 0x00);
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc, 0xf0);
        // ver0.82
        st8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.mode, 0x93);
        mouseif_changeclock();
        st16(Iocore.mouseif + _MOUSEIF.latch_x, -1);
        st16(Iocore.mouseif + _MOUSEIF.latch_y, -1);
        // mouseif.timing = 2;
    }

    public static void mouseif_bind() {
        Iocore.iocore_attachout(0x7fd9, fp_mouseif_o7fd9);
        Iocore.iocore_attachout(0x7fdb, fp_mouseif_o7fdb);
        Iocore.iocore_attachout(0x7fdd, fp_mouseif_o7fdd);
        Iocore.iocore_attachout(0x7fdf, fp_mouseif_o7fdf);
        Iocore.iocore_attachinp(0x7fd9, fp_mouseif_i7fd9);
        Iocore.iocore_attachinp(0x7fdb, fp_mouseif_i7fdb);
        Iocore.iocore_attachinp(0x7fdd, fp_mouseif_i7fdd);
        Iocore.iocore_attachout(0xbfdb, fp_mouseif_obfdb);
    }

    public static void mouseif_changeclock() {
        st32(Iocore.mouseif + _MOUSEIF.intrclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 120));
        st32(Iocore.mouseif + _MOUSEIF.moveclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 56400));
    }
}
