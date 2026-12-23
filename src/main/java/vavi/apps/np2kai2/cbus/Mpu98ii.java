// ported from np2kai: cbus/mpu98ii.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Commng;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.struct.MPUCMDS;
import vavi.apps.np2kai2.struct.MPURECV;
import vavi.apps.np2kai2.struct.MPUTR;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._MPU98II;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * mpu98ii.c
 */
@SuppressWarnings("unused")
public final class Mpu98ii {

    private Mpu98ii() {}

    public static final int MIDI_STOP = 252;
    public static final int MIDIIN_AVAIL = 128;
    public static final int MIDIOUT_BUSY = 64;
    public static final int MPUMSG_TRACKDATAREQ = 240;
    public static final int MPUMSG_OVERFLOW = 248;
    public static final int MPUMSG_REQCOND = 249;
    public static final int MPUMSG_DATAEND = 252;
    public static final int MPUMSG_HCLK = 253;
    public static final int MPUMSG_ACK = 254;
    public static final int MPUMSG_SYS = 255;
    public static final int MIDITIMEOUTCLOCK = 3000;
    public static final int MIDITIMEOUTCLOCK2 = 300;
    public static final int MIDIE_STEP = 1;
    public static final int MIDIE_EVENT = 2;
    public static final int MIDIE_DATA = 4;
    public static final int MPUCMDP_IDLE = 0;
    public static final int MPUCMDP_STEP = 1;
    public static final int MPUCMDP_CMD = 2;
    public static final int MPUCMDP_REQ = 4;
    public static final int MPUCMDP_FOLLOWBYTE = 8;
    public static final int MPUCMDP_SHORT = 16;
    public static final int MPUCMDP_LONG = 32;
    public static final int MPUCMDP_INIT = 128;
    public static final int MPUSYNCMODE_INT = 0;
    public static final int MPUSYNCMODE_FSK = 1;
    public static final int MPUSYNCMODE_MIDI = 2;
    public static final int MPUMETROMODE_ACC = 0;
    public static final int MPUMETROMODE_OFF = 1;
    public static final int MPUMETROMODE_ON = 2;
    public static final int MPUFLAG1_PLAY = 1;
    public static final int MPUFLAG1_BENDERTOHOST = 8;
    public static final int MPUFLAG1_THRU = 16;
    public static final int MPUFLAG1_DATAINSTOP = 32;
    public static final int MPUFLAG1_SENDME = 64;
    public static final int MPUFLAG1_CONDUCTOR = 128;
    public static final int MPUFLAG2_RTAFF = 1;
    public static final int MPUFLAG2_FSKRESO = 2;
    public static final int MPUFLAG2_CLKTOHOST = 4;
    public static final int MPUFLAG2_EXECLUTOHOST = 8;
    public static final int MPUFLAG2_REFA = 16;
    public static final int MPUFLAG2_REFB = 32;
    public static final int MPUFLAG2_REFC = 64;
    public static final int MPUFLAG2_REFD = 128;

    public static final int mpu98 = alloc(_MPU98II.SIZEOF, 4);
    public static int cm_mpu98;
    public static final int mpuirqnum = alloc(4, 4);
    public static int mpu98ii_auxport;
    public static int mpu98ii_auxenable;
    public static final int shortmsgleng = alloc(16, 4);
    public static final int hclk_step1 = alloc(16, 4);
    public static int mpu98_writecounter = 0;
    public static final int mpucmds = alloc(1024, 4);

    public static final int fp_midiint = fn((Fn.V_I) Mpu98ii::midiint);
    public static final int fp_midiwaitout = fn((Fn.V_I) Mpu98ii::midiwaitout);
    public static final int fp_mpu98ii_bind = fn((Fn.V_) Mpu98ii::mpu98ii_bind);
    public static final int fp_mpu98ii_i0 = fn((Fn.I_I) Mpu98ii::mpu98ii_i0);
    public static final int fp_mpu98ii_i2 = fn((Fn.I_I) Mpu98ii::mpu98ii_i2);
    public static final int fp_mpu98ii_o0 = fn((Fn.V_II) Mpu98ii::mpu98ii_o0);
    public static final int fp_mpu98ii_o2 = fn((Fn.V_II) Mpu98ii::mpu98ii_o2);
    public static final int fp_mpu98ii_reset = fn((Fn.V_I) Mpu98ii::mpu98ii_reset);
    public static final int fp_mpucmd_3f = fn((Fn.I_I) Mpu98ii::mpucmd_3f);
    public static final int fp_mpucmd_8x = fn((Fn.I_I) Mpu98ii::mpucmd_8x);
    public static final int fp_mpucmd_9x = fn((Fn.I_I) Mpu98ii::mpucmd_9x);
    public static final int fp_mpucmd_b1 = fn((Fn.I_I) Mpu98ii::mpucmd_b1);
    public static final int fp_mpucmd_b8 = fn((Fn.I_I) Mpu98ii::mpucmd_b8);
    public static final int fp_mpucmd_df = fn((Fn.I_I) Mpu98ii::mpucmd_df);
    public static final int fp_mpucmd_ff = fn((Fn.I_I) Mpu98ii::mpucmd_ff);
    public static final int fp_mpucmd_fo = fn((Fn.I_I) Mpu98ii::mpucmd_fo);
    public static final int fp_mpucmd_md = fn((Fn.I_I) Mpu98ii::mpucmd_md);
    public static final int fp_mpucmd_mm = fn((Fn.I_I) Mpu98ii::mpucmd_mm);
    public static final int fp_mpucmd_rq = fn((Fn.I_I) Mpu98ii::mpucmd_rq);
    public static final int fp_mpucmd_sm = fn((Fn.I_I) Mpu98ii::mpucmd_sm);
    public static final int fp_mpucmd_sr = fn((Fn.I_I) Mpu98ii::mpucmd_sr);
    public static final int fp_mpucmd_tb = fn((Fn.I_I) Mpu98ii::mpucmd_tb);
    public static final int fp_mpucmd_ws = fn((Fn.I_I) Mpu98ii::mpucmd_ws);
    public static final int fp_mpucmd_xx = fn((Fn.I_I) Mpu98ii::mpucmd_xx);

    /** initial values of the static data */
    public static void init_() {
        init8(mpuirqnum, 3, 5, 6, 12);
        init8(shortmsgleng, 0, 0, 0, 0, 0, 0, 0, 0, 3, 3, 3, 3, 2, 2, 3, 1);
        init8(hclk_step1 + 4, 1);
        init8(hclk_step1 + 8, 1, 0, 1);
        init8(hclk_step1 + 12, 1, 1, 1);
        init32(mpucmds,
                fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx,
                fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx,
                fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_md, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx,
                fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_3f,
                fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr,
                fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr,
                fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr,
                fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr, fp_mpucmd_sr,
                fp_mpucmd_sm, fp_mpucmd_sm, fp_mpucmd_sm, fp_mpucmd_mm, fp_mpucmd_mm, fp_mpucmd_mm, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x, fp_mpucmd_8x,
                fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x, fp_mpucmd_9x,
                fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_rq, fp_mpucmd_xx, fp_mpucmd_rq,
                fp_mpucmd_xx, fp_mpucmd_b1, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_b8, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx,
                fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_tb, fp_mpucmd_tb, fp_mpucmd_tb, fp_mpucmd_tb, fp_mpucmd_tb, fp_mpucmd_tb, fp_mpucmd_tb, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx,
                fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_ws, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_df,
                fp_mpucmd_fo, fp_mpucmd_fo, fp_mpucmd_fo, fp_mpucmd_xx, fp_mpucmd_fo, fp_mpucmd_xx, fp_mpucmd_fo, fp_mpucmd_fo, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_fo, fp_mpucmd_fo, fp_mpucmd_fo, fp_mpucmd_fo,
                fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_ff);
    }

    public static int mpu98ii_isauxport(int port) {
        return mpu98ii_auxenable != 0 && (port & ~2) == mpu98ii_auxport ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static void mpu98ii_setaux(int port, int irqnum) {
        if (port != 0) {
            mpu98ii_auxport = port;
            mpu98ii_auxenable = 1;
            st8(mpu98 + _MPU98II.enable, 1);
            st8(mpu98 + _MPU98II.irqnum, irqnum);
        } else {
            mpu98ii_auxport = 0;
            mpu98ii_auxenable = 0;
            st8(mpu98 + _MPU98II.enable, ldu8(Pccore.np2cfg + NP2CFG.mpuenable) != 0 ? 1 : 0);
            st8(mpu98 + _MPU98II.irqnum, ldu8(mpuirqnum + (ldu8(Pccore.np2cfg + NP2CFG.mpuopt) & 3)));
        }
    }

    public static void makeintclock() {
        int l = 0;
        int curtempo = 0;
        l = ldu8(mpu98 + _MPU98II.tempo) * 2 * ldu8(mpu98 + _MPU98II.reltempo) / 0x40;
        if (Integer.compareUnsigned(l, 5 * 2) < 0) {
            l = 5 * 2;
        }
        curtempo = l >>> 1;
        if (Integer.compareUnsigned(curtempo, 250) > 0) {
            curtempo = 250;
        }
        st8(mpu98 + _MPU98II.curtempo, curtempo & 0xff);
        if ((ldu8(mpu98 + _MPU98II.flag2) & MPUFLAG2_FSKRESO) == 0) {
            l *= ldu8(mpu98 + _MPU98II.inttimebase);
        }
        st32(mpu98 + _MPU98II.stepclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) * 5, l));
    }

    public static void sethclk(int data) {
        int quarter = 0;
        int i = 0;
        quarter = data >> 2;
        if (quarter == 0) {
            quarter = 64;
        }
        for (i = 0; i < 4; i++) {
            st8(mpu98 + _MPU98II.hclk_step + i, quarter + ldu8(hclk_step1 + (data & 3) * 4 + i) & 0xff);
        }
        st8(mpu98 + _MPU98II.hclk_rem, 0);
    }

    public static void setdefaultcondition() {
        st8(mpu98 + _MPU98II.recvevent, 0);
        st8(mpu98 + _MPU98II.remainstep, 0);
        st8(mpu98 + _MPU98II.intphase, 0);
        st8(mpu98 + _MPU98II.intreq, 0);
        Libc.memset(mpu98 + _MPU98II.cmd, 0, MPUCMDS.SIZEOF);
        Libc.memset(mpu98 + _MPU98II.tr, 0, 8 * MPUTR.SIZEOF);
        Libc.memset(mpu98 + _MPU98II.cond, 0, MPUCMDS.SIZEOF);
        st8(mpu98 + _MPU98II.syncmode, MPUSYNCMODE_INT);
        st8(mpu98 + _MPU98II.metromode, MPUMETROMODE_OFF);
        st8(mpu98 + _MPU98II.flag1, MPUFLAG1_THRU | MPUFLAG1_SENDME);
        st8(mpu98 + _MPU98II.flag2, MPUFLAG2_RTAFF);
        st8(mpu98 + _MPU98II.inttimebase, 120 / 24);
        st8(mpu98 + _MPU98II.tempo, 100);
        st8(mpu98 + _MPU98II.reltempo, 0x40);
        makeintclock();
        st8(mpu98 + _MPU98II.midipermetero, 12);
        st8(mpu98 + _MPU98II.meteropermeas, 8);
        sethclk(240);
        st8(mpu98 + _MPU98II.acttr, 0x00);
        st8(mpu98 + _MPU98II.sendplaycnt, 0);
        st32(mpu98 + _MPU98II.accch, 0xffff);
    }

    public static void setrecvdata(int data) {
        int r = 0;
        r = mpu98 + _MPU98II.r;
        if (ld32(r + MPURECV.cnt) < Mpu98ii_h.MPU98_RECVBUFS) {
            st8(r + MPURECV.buf + (ld32(r + MPURECV.pos) + ld32(r + MPURECV.cnt) & Mpu98ii_h.MPU98_RECVBUFS - 1), data);
            st32(r + MPURECV.cnt, ld32(r + MPURECV.cnt) + 1);
        }
    }

    public static void sendmpushortmsg(int dat, int count) {
        int i = 0;
        int cm = 0;
        cm = cm_mpu98;
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            Fn.I_II(ld32(cm + _COMMNG.write)).call(cm, ldu8(dat + i));
        }
    }

    public static void sendmpulongmsg(int dat, int count) {
        int i = 0;
        int cm = 0;
        cm = cm_mpu98;
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            Fn.I_II(ld32(cm + _COMMNG.write)).call(cm, ldu8(dat + i));
        }
    }

    public static void sendmpureset() {
        final int fp = enter(16);
        int i = 0;
        final int sMessage = fp + 0;
        for (i = 0; Integer.compareUnsigned(i, 0x10) < 0; i++) {
            st8(sMessage, 0xb0 + i & 0xff);
            st8(sMessage + 1, 0x7b);
            st8(sMessage + 2, 0x00);
            sendmpushortmsg(sMessage, 3);
        }
        leave(fp + 16);
    }

    public static void mpu98ii_int() {
        Pic.pic_setirq(ldu8(mpu98 + _MPU98II.irqnum));
    }

    public static void tr_step() {
        int i = 0;
        int bit = 0;
        if ((ldu8(mpu98 + _MPU98II.flag1) & MPUFLAG1_CONDUCTOR) != 0) {
            if (ldu8(mpu98 + _MPU98II.cond + MPUCMDS.step) != 0) {
                st8(mpu98 + _MPU98II.cond + MPUCMDS.step, ldu8(mpu98 + _MPU98II.cond + MPUCMDS.step) - 1 & 0xff);
            }
        }
        for (i = 0, bit = 1; i < 8; bit = bit << 1 & 0xff, i++) {
            if ((ldu8(mpu98 + _MPU98II.acttr) & bit) != 0) {
                if (ldu8(mpu98 + _MPU98II.tr + i * MPUTR.SIZEOF + MPUTR.step) != 0) {
                    st8(mpu98 + _MPU98II.tr + i * MPUTR.SIZEOF + MPUTR.step, ldu8(mpu98 + _MPU98II.tr + i * MPUTR.SIZEOF + MPUTR.step) - 1 & 0xff);
                }
            }
        }
    }

    public static int tr_nextsearch() {
        int i = 0;
        int bit = 0;
        int goto1 = 0;
        G1: for (;;) {
            switch (goto1) {
            case 0:
            case 1:
                if (ldu8(mpu98 + _MPU98II.intphase) == 1) {
                    if ((ldu8(mpu98 + _MPU98II.flag1) & MPUFLAG1_CONDUCTOR) != 0) {
                        if (ldu8(mpu98 + _MPU98II.cond + MPUCMDS.step) == 0) {
                            st8(mpu98 + _MPU98II.intreq, MPUMSG_REQCOND);
                            st8(mpu98 + _MPU98II.cond + MPUCMDS.phase, ldu8(mpu98 + _MPU98II.cond + MPUCMDS.phase) | (MPUCMDP_STEP | MPUCMDP_CMD));
                            mpu98ii_int();
                            return 1 == 1 ? 1 : 0;
                        }
                    }
                    st8(mpu98 + _MPU98II.intphase, 2);
                }
                if (ldu8(mpu98 + _MPU98II.intphase) != 0) {
                    bit = 1 << ldu8(mpu98 + _MPU98II.intphase) - 2 & 0xff;
                    do {
                        if ((ldu8(mpu98 + _MPU98II.acttr) & bit) != 0) {
                            int tr = 0;
                            tr = mpu98 + _MPU98II.tr + (ldu8(mpu98 + _MPU98II.intphase) - 2) * MPUTR.SIZEOF;
                            if (ldu8(tr + MPUTR.step) == 0) {
                                if (ldu8(tr + MPUTR.datas) != 0 && ldu8(tr + MPUTR.remain) == 0) {
                                    if (cm_mpu98 == 0) {
                                        cm_mpu98 = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 0 ? 1 : 0);
                                    }
                                    if (ldu8(tr + MPUTR.data) == MIDI_STOP) {
                                        st8(tr + MPUTR.datas, 0);
                                        Fn.I_II(ld32(cm_mpu98 + _COMMNG.write)).call(cm_mpu98, MIDI_STOP);
                                        setrecvdata(MIDI_STOP);
                                        mpu98ii_int();
                                        return 1 == 1 ? 1 : 0;
                                    }
                                    for (i = 0; i < ldu8(tr + MPUTR.datas); i++) {
                                        Fn.I_II(ld32(cm_mpu98 + _COMMNG.write)).call(cm_mpu98, ldu8(tr + MPUTR.data + i));
                                    }
                                    st8(tr + MPUTR.datas, 0);
                                }
                                st8(mpu98 + _MPU98II.intreq, 0xf0 + (ldu8(mpu98 + _MPU98II.intphase) - 2) & 0xff);
                                st8(mpu98 + _MPU98II.recvevent, ldu8(mpu98 + _MPU98II.recvevent) | MIDIE_STEP);
                                mpu98ii_int();
                                return 1 == 1 ? 1 : 0;
                            }
                        }
                        bit = bit << 1 & 0xff;
                        st8(mpu98 + _MPU98II.intphase, ldu8(mpu98 + _MPU98II.intphase) + 1 & 0xff);
                    } while (ldu8(mpu98 + _MPU98II.intphase) < 10);
                    st8(mpu98 + _MPU98II.intphase, 0);
                }
                st8(mpu98 + _MPU98II.remainstep, ldu8(mpu98 + _MPU98II.remainstep) - 1 & 0xff);
                if (ldu8(mpu98 + _MPU98II.remainstep) != 0) {
                    tr_step();
                    st8(mpu98 + _MPU98II.intphase, 1);
                    goto1 = 1;
                    continue G1;
                }
                return 1 == 0 ? 1 : 0;
            }
        }
    }

    public static void midiint(int item) {
        Nevent.nevent_set(Nevent_h.NEVENT_MIDIINT, ld32(mpu98 + _MPU98II.stepclock), fp_midiint, Nevent_h.NEVENT_RELATIVE);
        if ((ldu8(mpu98 + _MPU98II.flag2) & MPUFLAG2_CLKTOHOST) != 0) {
            if (ldu8(mpu98 + _MPU98II.hclk_rem) == 0) {
                st8(mpu98 + _MPU98II.hclk_rem, ldu8(mpu98 + _MPU98II.hclk_step + (ldu8(mpu98 + _MPU98II.hclk_cnt) & 3)));
                st8(mpu98 + _MPU98II.hclk_cnt, ldu8(mpu98 + _MPU98II.hclk_cnt) + 1 & 0xff);
            }
            st8(mpu98 + _MPU98II.hclk_rem, ldu8(mpu98 + _MPU98II.hclk_rem) - 1 & 0xff);
            if (ldu8(mpu98 + _MPU98II.hclk_rem) == 0) {
                setrecvdata(MPUMSG_HCLK);
                mpu98ii_int();
            }
        }
        if ((ldu8(mpu98 + _MPU98II.flag1) & MPUFLAG1_PLAY) != 0) {
            if (first(ldu8(mpu98 + _MPU98II.remainstep), st8(mpu98 + _MPU98II.remainstep, ldu8(mpu98 + _MPU98II.remainstep) + 1 & 0xff)) == 0) {
                tr_step();
                st8(mpu98 + _MPU98II.intphase, 1);
                tr_nextsearch();
            }
        }
    }

    public static void midiwaitout(int item) {
        // TRACE_("midi ready", 0);
        if (mpu98_writecounter > 0) {
            mpu98_writecounter--;
        }
        if (mpu98_writecounter < 2048) {
            // カウンタがバッファサイズより小さいならBUSY解除
            st8(mpu98 + _MPU98II.status, ldu8(mpu98 + _MPU98II.status) & ~MIDIOUT_BUSY);
        }
        if (mpu98_writecounter > 0) {
            // カウンタが0になるまで再登録
            Nevent.nevent_set(Nevent_h.NEVENT_MIDIWAIT, ld32(mpu98 + _MPU98II.xferclock), fp_midiwaitout, Nevent_h.NEVENT_RELATIVE);
        }
    }

    public static void midiwait(int waitclock) {
        // 転送が多すぎてバッファを溢れるようならBUSYに変える
        mpu98_writecounter = mpu98_writecounter + Integer.divideUnsigned(waitclock, ld32(mpu98 + _MPU98II.xferclock));
        if (mpu98_writecounter > 2048) {
            st8(mpu98 + _MPU98II.status, ldu8(mpu98 + _MPU98II.status) | MIDIOUT_BUSY);
        }
        if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIWAIT) == 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_MIDIWAIT, ld32(mpu98 + _MPU98II.xferclock), fp_midiwaitout, Nevent_h.NEVENT_ABSOLUTE);
        }
    }

    public static void midicmdwait(int waitclock) {
        // 一定時間強制BUSY
        mpu98_writecounter++;
        st8(mpu98 + _MPU98II.status, ldu8(mpu98 + _MPU98II.status) | MIDIOUT_BUSY);
        if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIWAIT) == 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_MIDIWAIT, ld32(mpu98 + _MPU98II.xferclock), fp_midiwaitout, Nevent_h.NEVENT_ABSOLUTE);
        }
    }

    public static int mpucmd_xx(int cmd) {
        // TRACEOUT(("unknown MPU commands: %.2x", cmd));
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_md(int cmd) {
        // 00-2F: Mode
        // MIDI Stop
        // MIDI Start
        // MIDI Cont
        switch (cmd >> 2 & 3) {
        case 1:
            st8(mpu98 + _MPU98II.flag1, ldu8(mpu98 + _MPU98II.flag1) & ~MPUFLAG1_PLAY);
            st8(mpu98 + _MPU98II.recvevent, 0);
            st8(mpu98 + _MPU98II.intphase, 0);
            st8(mpu98 + _MPU98II.intreq, 0);
            Libc.memset(mpu98 + _MPU98II.tr, 0, 8 * MPUTR.SIZEOF);
            Libc.memset(mpu98 + _MPU98II.cond, 0, MPUCMDS.SIZEOF);
            if ((ldu8(mpu98 + _MPU98II.flag2) & MPUFLAG2_CLKTOHOST) == 0) {
                Nevent.nevent_reset(Nevent_h.NEVENT_MIDIINT);
            }
            break;
        case 2:
            st8(mpu98 + _MPU98II.flag1, ldu8(mpu98 + _MPU98II.flag1) | MPUFLAG1_PLAY);
            st8(mpu98 + _MPU98II.remainstep, 0);
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIINT) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_MIDIINT, ld32(mpu98 + _MPU98II.stepclock), fp_midiint, Nevent_h.NEVENT_ABSOLUTE);
            }
            break;
        }
        // Stop Rec
        // Rec
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_3f(int cmd) {
        // 3F: UART
        st8(mpu98 + _MPU98II.mode, 1);
        sendmpureset();
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_sr(int cmd) {
        // 40-7F: Set ch of Ref table
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_sm(int cmd) {
        // 80-82: Clock Sync/Mode
        st8(mpu98 + _MPU98II.syncmode, cmd - 0x80 & 0xff);
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_mm(int cmd) {
        // 83-85: Metronome
        st8(mpu98 + _MPU98II.metromode, cmd - 0x83 & 0xff);
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_8x(int cmd) {
        // 86-8F: Flag1
        int bit = 0;
        bit = 1 << (cmd >> 1 & 7);
        if ((cmd & 1) != 0) {
            st8(mpu98 + _MPU98II.flag1, ldu8(mpu98 + _MPU98II.flag1) | bit);
        } else {
            st8(mpu98 + _MPU98II.flag1, ldu8(mpu98 + _MPU98II.flag1) & ~bit);
        }
        // 86: Bender to Host / off
        // 87: Bender to Host / on
        // 88: THRU / off
        // 89: THRU / on
        // 8A: Data in Stop / off
        // 8B: Data in Stop / on
        // 8C: Send Me / off
        // 8D: Send Me / on
        // 8E: Conductor / off
        // 8F: Conductor / on
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_9x(int cmd) {
        // 90-9F: Flag2
        int bit = 0;
        bit = 1 << (cmd >> 1 & 7);
        if ((cmd & 1) != 0) {
            st8(mpu98 + _MPU98II.flag2, ldu8(mpu98 + _MPU98II.flag2) | bit);
        } else {
            st8(mpu98 + _MPU98II.flag2, ldu8(mpu98 + _MPU98II.flag2) & ~bit);
        }
        switch (cmd & 0x0f) {
            // 90: RT Aff / off
            // 91: RT Aff / on
            // 92: FSK Reso / INT
            // 93: FSK Reso / 24
        case 0x04:
            if ((ldu8(mpu98 + _MPU98II.flag1) & MPUFLAG1_PLAY) == 0) {
                Nevent.nevent_reset(Nevent_h.NEVENT_MIDIINT);
            }
            break;
        case 0x05:
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIINT) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_MIDIINT, ld32(mpu98 + _MPU98II.stepclock), fp_midiint, Nevent_h.NEVENT_ABSOLUTE);
            }
            break;
        }
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_rq(int cmd) {
        // A0-AF: Req
        return MPUCMDP_REQ;
    }

    public static int mpucmd_b1(int cmd) {
        // B1: Clear Rel
        st8(mpu98 + _MPU98II.reltempo, 0x40);
        makeintclock();
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_b8(int cmd) {
        // B8: Clear PC
        int i = 0;
        for (i = 0; i < 8; i++) {
            st8(mpu98 + _MPU98II.tr + i * MPUTR.SIZEOF + MPUTR.step, 0);
        }
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_tb(int cmd) {
        // C2-C8: .INT Time Base
        st8(mpu98 + _MPU98II.inttimebase, cmd & 0x0f);
        makeintclock();
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_ws(int cmd) {
        // D0-D7: Want to Send Data
        return MPUCMDP_SHORT | MPUCMDP_INIT;
    }

    public static int mpucmd_df(int cmd) {
        // DF: WSD System
        return MPUCMDP_LONG | MPUCMDP_INIT;
    }

    public static int mpucmd_fo(int cmd) {
        // E0-EF: Following Byte
        return MPUCMDP_FOLLOWBYTE;
    }

    public static int mpucmd_ff(int cmd) {
        // FF: Reset
        sendmpureset();
        Nevent.nevent_reset(Nevent_h.NEVENT_MIDIINT);
        setdefaultcondition();
        return MPUCMDP_IDLE;
    }

    public static void reqmpucmdgroupd(int cmd) {
        switch (cmd) {
        case 0xa0:
        case 0xa1:
        case 0xa2:
        case 0xa3:
        case 0xa4:
        case 0xa5:
        case 0xa6:
        case 0xa7:
            setrecvdata(ldu8(mpu98 + _MPU98II.tr + (cmd - 0xa0) * MPUTR.SIZEOF + MPUTR.step));
            break;
        case 0xab:
            setrecvdata(0);
            break;
        case 0xac:
            setrecvdata(1);
            break;
        case 0xad:
            setrecvdata(0);
            break;
        case 0xaf:
            setrecvdata(ldu8(mpu98 + _MPU98II.curtempo));
            break;
        }
    }

    public static void setmpucmdgroupe(int cmd, int data) {
        switch (cmd) {
        case 0xe0:
            st8(mpu98 + _MPU98II.tempo, data);
            st8(mpu98 + _MPU98II.reltempo, 0x40);
            makeintclock();
            break;
        case 0xe1:
            st8(mpu98 + _MPU98II.reltempo, data);
            makeintclock();
            break;
        case 0xe2:
            break;
        case 0xe4:
            st8(mpu98 + _MPU98II.midipermetero, data);
            break;
        case 0xe6:
            st8(mpu98 + _MPU98II.meteropermeas, data);
            break;
        case 0xe7:
            sethclk(data);
            break;
        case 0xec:
            st8(mpu98 + _MPU98II.acttr, data);
            break;
        case 0xed:
            st8(mpu98 + _MPU98II.sendplaycnt, data);
            break;
        case 0xee:
            st32(mpu98 + _MPU98II.accch, ld32(mpu98 + _MPU98II.accch) & 0xff00 | data);
            break;
        case 0xef:
            st32(mpu98 + _MPU98II.accch, ld32(mpu98 + _MPU98II.accch) & 0x00ff | data << 8);
            break;
        }
    }

    public static int sendmpumsg(int cmd, int data) {
        if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_SHORT) != 0) {
            if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_INIT) != 0) {
                st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_INIT);
                if ((data & 0x80) == 0) {
                    st8(cmd + MPUCMDS.data, ldu8(cmd + MPUCMDS.rstat));
                    st32(cmd + MPUCMDS.datapos, 1);
                    st32(cmd + MPUCMDS.datacnt, ldu8(shortmsgleng + (ldu8(cmd + MPUCMDS.rstat) >> 4)));
                } else {
                    if ((data & 0xf0) != 0xf0) {
                        st8(cmd + MPUCMDS.rstat, data);
                    }
                    st32(cmd + MPUCMDS.datapos, 0);
                    st32(cmd + MPUCMDS.datacnt, ldu8(shortmsgleng + (data >> 4)));
                }
            }
            st8(cmd + MPUCMDS.data + ld32(cmd + MPUCMDS.datapos), data);
            st32(cmd + MPUCMDS.datapos, ld32(cmd + MPUCMDS.datapos) + 1);
            if (Integer.compareUnsigned(ld32(cmd + MPUCMDS.datapos), ld32(cmd + MPUCMDS.datacnt)) >= 0) {
                sendmpushortmsg(cmd + MPUCMDS.data, ld32(cmd + MPUCMDS.datacnt));
                st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_SHORT);
            }
            return 1 == 1 ? 1 : 0;
        } else if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_LONG) != 0) {
            if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_INIT) != 0) {
                st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_INIT);
                st32(cmd + MPUCMDS.datapos, 0);
                st32(cmd + MPUCMDS.datacnt, 512);
            }
            if (Integer.compareUnsigned(ld32(cmd + MPUCMDS.datapos), ld32(cmd + MPUCMDS.datacnt)) < 0) {
                st8(cmd + MPUCMDS.data + ld32(cmd + MPUCMDS.datapos), data);
                st32(cmd + MPUCMDS.datapos, ld32(cmd + MPUCMDS.datapos) + 1);
            }
            switch (ldu8(cmd + MPUCMDS.data)) {
            case 0xf0:
                if (data == 0xf7) {
                    st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_LONG);
                    sendmpulongmsg(cmd + MPUCMDS.data, ld32(cmd + MPUCMDS.datapos));
                }
                break;
            case 0xf2:
            case 0xf3:
                if (Integer.compareUnsigned(ld32(cmd + MPUCMDS.datapos), 3) >= 0) {
                    st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_LONG);
                }
                break;
            case 0xf6:
            default:
                st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_LONG);
                break;
            }
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int sendmpucmd(int cmd, int data) {
        if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_FOLLOWBYTE) != 0) {
            st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_FOLLOWBYTE);
            setmpucmdgroupe(ldu8(cmd + MPUCMDS.cmd), data);
            return Common_h.SUCCESS;
        } else if ((ldu8(cmd + MPUCMDS.phase) & (MPUCMDP_SHORT | MPUCMDP_LONG)) != 0) {
            sendmpumsg(cmd, data);
            return Common_h.SUCCESS;
        } else {
            st8(cmd + MPUCMDS.phase, 0);
            return Common_h.FAILURE;
        }
    }

    public static int sendmpucond(int cmd, int data) {
        if ((ldu8(cmd + MPUCMDS.phase) & (MPUCMDP_SHORT | MPUCMDP_LONG)) != 0) {
            // if (mpu98.intreq == 0xf9) {
            // mpu98.intreq = 0;
            // }
            sendmpumsg(cmd, data);
            return Common_h.SUCCESS;
        } else if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_STEP) != 0) {
            if (data < 0xf0) {
                st8(cmd + MPUCMDS.step, data);
                st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_STEP);
            } else {
                st8(cmd + MPUCMDS.step, 0xf0);
                st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~(MPUCMDP_STEP | MPUCMDP_CMD));
            }
            return Common_h.SUCCESS;
        } else if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_CMD) != 0) {
            st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_CMD);
            st8(cmd + MPUCMDS.cmd, data);
            if (data < 0xf0) {
                int phase = 0;
                phase = Fn.I_I(ld32(mpucmds + data * 4)).call(data);
                if ((phase & MPUCMDP_REQ) != 0) {
                    phase = phase & ~MPUCMDP_REQ;
                    reqmpucmdgroupd(data);
                }
                st8(cmd + MPUCMDS.phase, phase);
                if ((phase & MPUCMDP_FOLLOWBYTE) != 0) {
                    return Common_h.SUCCESS;
                }
            } else {
                st8(cmd + MPUCMDS.phase, 0);
                if (data == MIDI_STOP) {
                    Fn.I_II(ld32(cm_mpu98 + _COMMNG.write)).call(cm_mpu98, MIDI_STOP);
                    setrecvdata(MIDI_STOP);
                    mpu98ii_int();
                }
            }
        } else if ((ldu8(cmd + MPUCMDS.phase) & MPUCMDP_FOLLOWBYTE) != 0) {
            st8(cmd + MPUCMDS.phase, ldu8(cmd + MPUCMDS.phase) & ~MPUCMDP_FOLLOWBYTE);
            setmpucmdgroupe(ldu8(cmd + MPUCMDS.cmd), data);
        } else {
            st8(cmd + MPUCMDS.phase, 0);
            return Common_h.FAILURE;
        }
        tr_nextsearch();
        return Common_h.SUCCESS;
    }

    public static void sendmpudata(int data) {
        if (ldu8(mpu98 + _MPU98II.cmd + MPUCMDS.phase) != 0) {
            sendmpucmd(mpu98 + _MPU98II.cmd, data);
            st8(mpu98 + _MPU98II.status, ldu8(mpu98 + _MPU98II.status) | MIDIOUT_BUSY);
            // 一瞬だけBUSY
            return;
        }
        mpu98_writecounter = 2048 + 1;
        if ((ldu8(mpu98 + _MPU98II.recvevent) & MIDIE_STEP) != 0) {
            int tr = 0;
            st8(mpu98 + _MPU98II.recvevent, ldu8(mpu98 + _MPU98II.recvevent) ^ MIDIE_STEP);
            tr = mpu98 + _MPU98II.tr + (ldu8(mpu98 + _MPU98II.intphase) - 2) * MPUTR.SIZEOF;
            st8(tr + MPUTR.datas, 0);
            if (data < 0xf0) {
                st8(mpu98 + _MPU98II.recvevent, ldu8(mpu98 + _MPU98II.recvevent) ^ MIDIE_EVENT);
                st8(tr + MPUTR.step, data);
            } else {
                st8(tr + MPUTR.step, 0xf0);
                st8(tr + MPUTR.remain, 0);
                st8(tr + MPUTR.datas, 0);
                tr_nextsearch();
            }
            return;
        }
        if ((ldu8(mpu98 + _MPU98II.recvevent) & MIDIE_EVENT) != 0) {
            int tr = 0;
            st8(mpu98 + _MPU98II.recvevent, ldu8(mpu98 + _MPU98II.recvevent) ^ MIDIE_EVENT);
            st8(mpu98 + _MPU98II.recvevent, ldu8(mpu98 + _MPU98II.recvevent) | MIDIE_DATA);
            tr = mpu98 + _MPU98II.tr + (ldu8(mpu98 + _MPU98II.intphase) - 2) * MPUTR.SIZEOF;
            switch (data & 0xf0) {
            case 0xc0:
            case 0xd0:
                st8(tr + MPUTR.remain, 2);
                st8(tr + MPUTR.rstat, data);
                break;
            case 0x80:
            case 0x90:
            case 0xa0:
            case 0xb0:
            case 0xe0:
                st8(tr + MPUTR.remain, 3);
                st8(tr + MPUTR.rstat, data);
                break;
            case 0xf0:
                st8(tr + MPUTR.remain, 1);
                break;
            default:
                st8(tr + MPUTR.data, ldu8(tr + MPUTR.rstat));
                st8(tr + MPUTR.datas, 1);
                st8(tr + MPUTR.remain, 2);
                if ((ldu8(tr + MPUTR.rstat) & 0xe0) == 0xc0) {
                    st8(tr + MPUTR.remain, ldu8(tr + MPUTR.remain) - 1 & 0xff);
                }
                break;
            }
        }
        if ((ldu8(mpu98 + _MPU98II.recvevent) & MIDIE_DATA) != 0) {
            int tr = 0;
            tr = mpu98 + _MPU98II.tr + (ldu8(mpu98 + _MPU98II.intphase) - 2) * MPUTR.SIZEOF;
            if (ldu8(tr + MPUTR.remain) != 0) {
                st8(tr + MPUTR.data + ldu8(tr + MPUTR.datas), data);
                st8(tr + MPUTR.datas, ldu8(tr + MPUTR.datas) + 1 & 0xff);
                st8(tr + MPUTR.remain, ldu8(tr + MPUTR.remain) - 1 & 0xff);
            }
            if (ldu8(tr + MPUTR.remain) == 0) {
                st8(mpu98 + _MPU98II.recvevent, ldu8(mpu98 + _MPU98II.recvevent) ^ MIDIE_DATA);
                tr_nextsearch();
            }
            return;
        }
        if (ldu8(mpu98 + _MPU98II.cond + MPUCMDS.phase) != 0) {
            sendmpucond(mpu98 + _MPU98II.cond, data);
            return;
        }
    }

    public static void mpu98ii_o0(int port, int dat) {
        int sent = 0;
        if (cm_mpu98 == 0) {
            cm_mpu98 = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 0 ? 1 : 0);
        }
        if (ld32(cm_mpu98 + _COMMNG.connect) != Commng_h.COMCONNECT_OFF || mpu98ii_isauxport(port) != 0) {
            if (ldu8(mpu98 + _MPU98II.mode) != 0) {
                sent = Fn.I_II(ld32(cm_mpu98 + _COMMNG.write)).call(cm_mpu98, dat);
            } else {
                // TRACEOUT(("send data->%.2x", dat));
                sendmpudata(dat);
                sent = 1;
            }
            if (sent != 0) {
                midiwait(ld32(mpu98 + _MPU98II.xferclock) * sent);
            }
        }
    }

    public static void mpu98ii_o2(int port, int dat) {
        if (cm_mpu98 == 0) {
            cm_mpu98 = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 0 ? 1 : 0);
        }
        if (ld32(cm_mpu98 + _COMMNG.connect) != Commng_h.COMCONNECT_OFF || mpu98ii_isauxport(port) != 0) {
            if (ldu8(mpu98 + _MPU98II.mode) == 0) {
                int phase = 0;
                // TRACEOUT(("send cmd->%.2x", dat));
                st8(mpu98 + _MPU98II.cmd + MPUCMDS.cmd, dat);
                phase = Fn.I_I(ld32(mpucmds + dat * 4)).call(dat);
                setrecvdata(MPUMSG_ACK);
                if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR && (dat == 0xff || dat == 0x3f)) {
                } else {
                    mpu98ii_int();
                }
                if ((phase & MPUCMDP_REQ) != 0) {
                    phase = phase & ~MPUCMDP_REQ;
                    reqmpucmdgroupd(dat);
                }
                st8(mpu98 + _MPU98II.cmd + MPUCMDS.phase, phase);
            } else {
                if (dat == 0xff) {
                    st8(mpu98 + _MPU98II.mode, 0);
                    setrecvdata(MPUMSG_ACK);
                }
            }
            midicmdwait(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 10000));
        }
    }

    public static int mpu98ii_i0(int port) {
        if (cm_mpu98 == 0) {
            cm_mpu98 = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 0 ? 1 : 0);
        }
        if (ld32(cm_mpu98 + _COMMNG.connect) != Commng_h.COMCONNECT_OFF || mpu98ii_isauxport(port) != 0) {
            if (ld32(mpu98 + _MPU98II.r + MPURECV.cnt) != 0) {
                st32(mpu98 + _MPU98II.r + MPURECV.cnt, ld32(mpu98 + _MPU98II.r + MPURECV.cnt) - 1);
                st8(mpu98 + _MPU98II.data, ldu8(mpu98 + _MPU98II.r + MPURECV.buf + ld32(mpu98 + _MPU98II.r + MPURECV.pos)));
                st32(mpu98 + _MPU98II.r + MPURECV.pos, ld32(mpu98 + _MPU98II.r + MPURECV.pos) + 1 & Mpu98ii_h.MPU98_RECVBUFS - 1);
            } else if (ldu8(mpu98 + _MPU98II.intreq) != 0) {
                st8(mpu98 + _MPU98II.data, ldu8(mpu98 + _MPU98II.intreq));
                st8(mpu98 + _MPU98II.intreq, 0);
            }
            if (ld32(mpu98 + _MPU98II.r + MPURECV.cnt) != 0 || ldu8(mpu98 + _MPU98II.intreq) != 0) {
                mpu98ii_int();
            } else {
                Pic.pic_resetirq(ldu8(mpu98 + _MPU98II.irqnum));
            }
            // TRACEOUT(("recv data->%.2x", mpu98.data));
            return ldu8(mpu98 + _MPU98II.data);
        } else if ((port & 0xff00) == 0x8000) {
            return ldu8(mpu98 + _MPU98II.data);
        }
        return 0xff;
    }

    public static int mpu98ii_i2(int port) {
        int ret = 0;
        if (cm_mpu98 == 0) {
            cm_mpu98 = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 0 ? 1 : 0);
        }
        if (ld32(cm_mpu98 + _COMMNG.connect) != Commng_h.COMCONNECT_OFF || port == ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1 || mpu98ii_isauxport(port) != 0) {
            ret = ldu8(mpu98 + _MPU98II.status);
            if (ld32(mpu98 + _MPU98II.r + MPURECV.cnt) == 0 && ldu8(mpu98 + _MPU98II.intreq) == 0) {
                ret = ret | MIDIIN_AVAIL;
            }
            if (mpu98_writecounter < 2048) {
                // カウンタがバッファサイズより小さいならBUSY解除（次回に反映）
                st8(mpu98 + _MPU98II.status, ldu8(mpu98 + _MPU98II.status) & ~MIDIOUT_BUSY);
            }
            // TRACEOUT(("mpu98ii inp %.4x %.2x", port, ret));
            if ((port & 0xff00) == 0x8100) {
                // SB16のMPU互換ポートではMIDIIN_AVAILとMIDIOUT_BUSY以外のビットが常に1らしい
                return (ret | ~(MIDIIN_AVAIL | MIDIOUT_BUSY)) & 0xff;
            } else {
                return ret;
            }
        } else if ((port & 0xff00) == 0x8100) {
            return 0x00;
        }
        return 0xff;
    }

    /**
     * ---- I/F
     */
    public static void mpu98ii_construct() {
        cm_mpu98 = 0;
    }

    public static void mpu98ii_destruct() {
        Commng.commng_destroy(cm_mpu98);
        cm_mpu98 = 0;
    }

    public static void mpu98ii_reset(int pConfig) {
        Commng.commng_destroy(cm_mpu98);
        cm_mpu98 = 0;
        Libc.memset(mpu98, 0, _MPU98II.SIZEOF);
        mpu98ii_auxport = 0;
        mpu98ii_auxenable = 0;
        st8(mpu98 + _MPU98II.enable, ldu8(pConfig + NP2CFG.mpuenable) != 0 ? 1 : 0);
        st8(mpu98 + _MPU98II.data, MPUMSG_ACK);
        st16(mpu98 + _MPU98II.port, 0xc0d0 | (ldu8(pConfig + NP2CFG.mpuopt) & 0xf0) << 6);
        st8(mpu98 + _MPU98II.irqnum, ldu8(mpuirqnum + (ldu8(pConfig + NP2CFG.mpuopt) & 3)));
        setdefaultcondition();
        // pic_registext(mpu98.irqnum);
        if (cm_mpu98 == 0) {
            cm_mpu98 = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 1 ? 1 : 0);
        }
    }

    public static void mpu98ii_bind() {
        int port = 0;
        if (ldu8(mpu98 + _MPU98II.enable) != 0) {
            mpu98ii_changeclock();
            // Optional stand-alone MPU-98II selected by the emulator setting.
            if (ldu8(Pccore.np2cfg + NP2CFG.mpuenable) != 0) {
                port = ldu16(mpu98 + _MPU98II.port);
                Iocore.iocore_attachout(port, fp_mpu98ii_o0);
                Iocore.iocore_attachinp(port, fp_mpu98ii_i0);
                port |= 2;
                Iocore.iocore_attachout(port, fp_mpu98ii_o2);
                Iocore.iocore_attachinp(port, fp_mpu98ii_i2);
                // PC/AT MPU-401
                if (ldu8(Pccore.np2cfg + NP2CFG.mpu_at) != 0) {
                    Iocore.iocore_attachout(0x330, fp_mpu98ii_o0);
                    Iocore.iocore_attachinp(0x330, fp_mpu98ii_i0);
                    Iocore.iocore_attachout(0x331, fp_mpu98ii_o2);
                    Iocore.iocore_attachinp(0x331, fp_mpu98ii_i2);
                }
            }
            // PC-9801-118
            if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20), fp_mpu98ii_o0);
                Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20), fp_mpu98ii_i0);
                Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, fp_mpu98ii_o2);
                Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, fp_mpu98ii_i2);
            }
        }
    }

    /**
     * #define MIDIIN_DEBUG
     */
    public static void mpu98ii_callback() {
        final int fp = enter(16);
        final int data_p = fp + 0;
        if (cm_mpu98 != 0) {
            while (ld32(mpu98 + _MPU98II.r + MPURECV.cnt) < Mpu98ii_h.MPU98_RECVBUFS && Fn.I_II(ld32(cm_mpu98 + _COMMNG.read)).call(cm_mpu98, data_p) != 0) {
                if (ld32(mpu98 + _MPU98II.r + MPURECV.cnt) == 0) {
                    mpu98ii_int();
                }
                setrecvdata(ldu8(data_p));
            }
        }
        leave(fp + 16);
    }

    public static void mpu98ii_midipanic() {
        if (cm_mpu98 != 0) {
            Fn.I_III(ld32(cm_mpu98 + _COMMNG.msg)).call(cm_mpu98, Commng_h.COMMSG_MIDIRESET, 0);
        }
    }

    public static void mpu98ii_changeclock() {
        if (ldu8(mpu98 + _MPU98II.enable) != 0) {
            st32(mpu98 + _MPU98II.xferclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 3125));
            makeintclock();
        }
    }
}
