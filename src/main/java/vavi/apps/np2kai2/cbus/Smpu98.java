// ported from np2kai: cbus/smpu98.c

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
import vavi.apps.np2kai2.struct._SMPU98;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * smpu98.c
 */
@SuppressWarnings("unused")
public final class Smpu98 {

    private Smpu98() {}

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
    public static final int SMPUMODE_401 = 0;
    public static final int SMPUMODE_UART = 1;
    public static final int SMPUMODE_NATIVE = 2;
    public static final int SMPU_STATUS_ISR = 1;
    public static final int SMPU_STATUS_SSR = 2;
    public static final int SMPU_STATUS_MSR = 4;
    public static final int SMPU_STATUS_IRR = 8;
    public static final int SMPU_STATUS_SRR = 16;
    public static final int SMPU_STATUS_RSS = 32;
    public static final int SMPU_STATUS_RIR = 64;
    public static final int SMPU_STATUS_RSR = 128;
    public static final int SMPU_STATUS_RMR = 256;
    public static final int SMPU_STATUS_IM0 = 512;
    public static final int SMPU_STATUS_IM1 = 1024;
    public static final int SMPU_STATUS_IM2 = 2048;
    public static final int SMPU_STATUS_IM3 = 4096;
    public static final int SMPU_STATUS_IM4 = 8192;
    public static final int SMPU_INTMASK_RSS = 1;
    public static final int SMPU_INTMASK_RIR = 2;
    public static final int SMPU_INTMASK_RSR = 4;
    public static final int SMPU_INTMASK_RMR = 8;
    public static final int SMPU_INTMASK_401 = 16;
    public static final int SMPU_INTMASK_ALL = 31;

    public static final int smpu98 = alloc(_SMPU98.SIZEOF, 4);
    public static final int cm_smpu98 = alloc(8, 4);
    public static final int mpuirqnum = alloc(4, 4);
    public static final int shortmsgleng = alloc(16, 4);
    public static final int hclk_step1 = alloc(16, 4);
    public static int smpu98_writecounter = 0;
    public static final int mpucmds = alloc(1024, 4);
    /**
     * 16-bit I/O func
     */
    public static final int smpu98_io16outfunc = alloc(64, 4);
    public static final int smpu98_io16inpfunc = alloc(64, 4);

    public static final int fp_mpucmd_3f = fn((Fn.I_I) Smpu98::mpucmd_3f);
    public static final int fp_mpucmd_8x = fn((Fn.I_I) Smpu98::mpucmd_8x);
    public static final int fp_mpucmd_9x = fn((Fn.I_I) Smpu98::mpucmd_9x);
    public static final int fp_mpucmd_b1 = fn((Fn.I_I) Smpu98::mpucmd_b1);
    public static final int fp_mpucmd_b8 = fn((Fn.I_I) Smpu98::mpucmd_b8);
    public static final int fp_mpucmd_df = fn((Fn.I_I) Smpu98::mpucmd_df);
    public static final int fp_mpucmd_fe = fn((Fn.I_I) Smpu98::mpucmd_fe);
    public static final int fp_mpucmd_ff = fn((Fn.I_I) Smpu98::mpucmd_ff);
    public static final int fp_mpucmd_fo = fn((Fn.I_I) Smpu98::mpucmd_fo);
    public static final int fp_mpucmd_md = fn((Fn.I_I) Smpu98::mpucmd_md);
    public static final int fp_mpucmd_mm = fn((Fn.I_I) Smpu98::mpucmd_mm);
    public static final int fp_mpucmd_rq = fn((Fn.I_I) Smpu98::mpucmd_rq);
    public static final int fp_mpucmd_sm = fn((Fn.I_I) Smpu98::mpucmd_sm);
    public static final int fp_mpucmd_sr = fn((Fn.I_I) Smpu98::mpucmd_sr);
    public static final int fp_mpucmd_tb = fn((Fn.I_I) Smpu98::mpucmd_tb);
    public static final int fp_mpucmd_ws = fn((Fn.I_I) Smpu98::mpucmd_ws);
    public static final int fp_mpucmd_xx = fn((Fn.I_I) Smpu98::mpucmd_xx);
    public static final int fp_smpu98_bind = fn((Fn.V_) Smpu98::smpu98_bind);
    public static final int fp_smpu98_i0 = fn((Fn.I_I) Smpu98::smpu98_i0);
    public static final int fp_smpu98_i2 = fn((Fn.I_I) Smpu98::smpu98_i2);
    public static final int fp_smpu98_i4 = fn((Fn.I_I) Smpu98::smpu98_i4);
    public static final int fp_smpu98_i6 = fn((Fn.I_I) Smpu98::smpu98_i6);
    public static final int fp_smpu98_i8 = fn((Fn.I_I) Smpu98::smpu98_i8);
    public static final int fp_smpu98_ia = fn((Fn.I_I) Smpu98::smpu98_ia);
    public static final int fp_smpu98_midiint = fn((Fn.V_I) Smpu98::smpu98_midiint);
    public static final int fp_smpu98_midiwaitout = fn((Fn.V_I) Smpu98::smpu98_midiwaitout);
    public static final int fp_smpu98_o0 = fn((Fn.V_II) Smpu98::smpu98_o0);
    public static final int fp_smpu98_o2 = fn((Fn.V_II) Smpu98::smpu98_o2);
    public static final int fp_smpu98_o4 = fn((Fn.V_II) Smpu98::smpu98_o4);
    public static final int fp_smpu98_o6 = fn((Fn.V_II) Smpu98::smpu98_o6);
    public static final int fp_smpu98_o8 = fn((Fn.V_II) Smpu98::smpu98_o8);
    public static final int fp_smpu98_oa = fn((Fn.V_II) Smpu98::smpu98_oa);
    public static final int fp_smpu98_reset = fn((Fn.V_I) Smpu98::smpu98_reset);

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
                fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_xx, fp_mpucmd_fe, fp_mpucmd_ff);
        init32(smpu98_io16outfunc, 0, 0, 0, 0, fp_smpu98_o4, 0, fp_smpu98_o6, 0, fp_smpu98_o8, 0, fp_smpu98_oa);
        init32(smpu98_io16inpfunc, 0, 0, 0, 0, fp_smpu98_i4, 0, fp_smpu98_i6, 0, fp_smpu98_i8, 0, fp_smpu98_ia);
    }

    public static void makeintclock() {
        int l = 0;
        int curtempo = 0;
        l = ldu8(smpu98 + _SMPU98.tempo) * 2 * ldu8(smpu98 + _SMPU98.reltempo) / 0x40;
        if (Integer.compareUnsigned(l, 5 * 2) < 0) {
            l = 5 * 2;
        }
        curtempo = l >>> 1;
        if (Integer.compareUnsigned(curtempo, 250) > 0) {
            curtempo = 250;
        }
        st8(smpu98 + _SMPU98.curtempo, curtempo & 0xff);
        if ((ldu8(smpu98 + _SMPU98.flag2) & MPUFLAG2_FSKRESO) == 0) {
            l *= ldu8(smpu98 + _SMPU98.inttimebase);
        }
        st32(smpu98 + _SMPU98.stepclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) * 5, l));
    }

    public static void sethclk(int data) {
        int quarter = 0;
        int i = 0;
        quarter = data >> 2;
        if (quarter == 0) {
            quarter = 64;
        }
        for (i = 0; i < 4; i++) {
            st8(smpu98 + _SMPU98.hclk_step + i, quarter + ldu8(hclk_step1 + (data & 3) * 4 + i) & 0xff);
        }
        st8(smpu98 + _SMPU98.hclk_rem, 0);
    }

    public static void setdefaultcondition() {
        st8(smpu98 + _SMPU98.recvevent, 0);
        st8(smpu98 + _SMPU98.remainstep, 0);
        st8(smpu98 + _SMPU98.intphase, 0);
        st8(smpu98 + _SMPU98.intreq, 0);
        Libc.memset(smpu98 + _SMPU98.cmd, 0, MPUCMDS.SIZEOF);
        Libc.memset(smpu98 + _SMPU98.tr, 0, 8 * MPUTR.SIZEOF);
        Libc.memset(smpu98 + _SMPU98.cond, 0, MPUCMDS.SIZEOF);
        st8(smpu98 + _SMPU98.syncmode, MPUSYNCMODE_INT);
        st8(smpu98 + _SMPU98.metromode, MPUMETROMODE_OFF);
        st8(smpu98 + _SMPU98.flag1, MPUFLAG1_THRU | MPUFLAG1_SENDME);
        st8(smpu98 + _SMPU98.flag2, MPUFLAG2_RTAFF);
        st8(smpu98 + _SMPU98.inttimebase, 120 / 24);
        st8(smpu98 + _SMPU98.tempo, 100);
        st8(smpu98 + _SMPU98.reltempo, 0x40);
        makeintclock();
        st8(smpu98 + _SMPU98.midipermetero, 12);
        st8(smpu98 + _SMPU98.meteropermeas, 8);
        sethclk(240);
        st8(smpu98 + _SMPU98.acttr, 0x00);
        st8(smpu98 + _SMPU98.sendplaycnt, 0);
        st32(smpu98 + _SMPU98.accch, 0xffff);
        // for S-MPU
        st16(smpu98 + _SMPU98.native_status, SMPU_STATUS_ISR | SMPU_STATUS_SSR | SMPU_STATUS_MSR);
        st16(smpu98 + _SMPU98.native_intmask, SMPU_INTMASK_ALL);
        st8(smpu98 + _SMPU98.mode, SMPUMODE_NATIVE);
    }

    public static void setrecvdata(int data) {
        int r = 0;
        r = smpu98 + _SMPU98.r;
        if (ld32(r + MPURECV.cnt) < Mpu98ii_h.MPU98_RECVBUFS) {
            st8(r + MPURECV.buf + (ld32(r + MPURECV.pos) + ld32(r + MPURECV.cnt) & Mpu98ii_h.MPU98_RECVBUFS - 1), data);
            st32(r + MPURECV.cnt, ld32(r + MPURECV.cnt) + 1);
        }
    }

    /**
     * -------   for S-MPU Native Mode
     */
    public static void smpu98_writeimm_r(int dat) {
        if (ld32(smpu98 + _SMPU98.native_immbuf_r_len) < 16) {
            // IMM READ�o�b�t�@�ɏ������ݏ���
            st16(smpu98 + _SMPU98.native_immbuf_r + ld32(smpu98 + _SMPU98.native_immbuf_r_len) * 2, dat);
            st32(smpu98 + _SMPU98.native_immbuf_r_len, ld32(smpu98 + _SMPU98.native_immbuf_r_len) + 1);
            if (ld32(smpu98 + _SMPU98.native_immbuf_r_len) >= 16) {
            }
            if ((ldu16(smpu98 + _SMPU98.native_status) & SMPU_STATUS_ISR) != 0) {
                st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) & ~SMPU_STATUS_ISR);
                st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) | SMPU_STATUS_RIR);
            }
        }
    }

    public static void sendmpushortmsg(int dat, int count) {
        int i = 0;
        if (ldu8(smpu98 + _SMPU98.mode) == SMPUMODE_NATIVE) {
            for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
                Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), ldu8(dat + i));
            }
        } else {
            for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
                Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.write)).call(ld32(cm_smpu98), ldu8(dat + i));
            }
            if (ldu8(smpu98 + _SMPU98.portBready) != 0 && ldu8(smpu98 + _SMPU98.muteB) == 0) {
                for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
                    Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.write)).call(ld32(cm_smpu98 + 4), ldu8(dat + i));
                }
            }
        }
    }

    public static void sendmpulongmsg(int dat, int count) {
        int i = 0;
        if (ldu8(smpu98 + _SMPU98.mode) == SMPUMODE_NATIVE) {
            for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
                Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), ldu8(dat + i));
            }
        } else {
            for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
                Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.write)).call(ld32(cm_smpu98), ldu8(dat + i));
            }
            if (ldu8(smpu98 + _SMPU98.portBready) != 0 && ldu8(smpu98 + _SMPU98.muteB) == 0) {
                for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
                    Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.write)).call(ld32(cm_smpu98 + 4), ldu8(dat + i));
                }
            }
        }
    }

    public static void sendmpureset() {
        final int fp = enter(16);
        int i = 0;
        final int sMessage = fp + 0;
        if (ldu8(smpu98 + _SMPU98.mode) == SMPUMODE_NATIVE) {
            int oldlinenum = ldu8(smpu98 + _SMPU98.native_portnum);
            for (i = 0; Integer.compareUnsigned(i, 0x10) < 0; i++) {
                st8(sMessage, 0xb0 + i & 0xff);
                st8(sMessage + 1, 0x7b);
                st8(sMessage + 2, 0x00);
                st8(smpu98 + _SMPU98.native_portnum, 0);
                sendmpushortmsg(sMessage, 3);
                st8(smpu98 + _SMPU98.native_portnum, 1);
                sendmpushortmsg(sMessage, 3);
            }
            st8(smpu98 + _SMPU98.native_portnum, oldlinenum);
        } else {
            for (i = 0; Integer.compareUnsigned(i, 0x10) < 0; i++) {
                st8(sMessage, 0xb0 + i & 0xff);
                st8(sMessage + 1, 0x7b);
                st8(sMessage + 2, 0x00);
                sendmpushortmsg(sMessage, 3);
            }
        }
        leave(fp + 16);
    }

    public static void smpu98_int() {
        Pic.pic_setirq(ldu8(smpu98 + _SMPU98.irqnum));
    }

    public static void tr_step() {
        int i = 0;
        int bit = 0;
        if ((ldu8(smpu98 + _SMPU98.flag1) & MPUFLAG1_CONDUCTOR) != 0) {
            if (ldu8(smpu98 + _SMPU98.cond + MPUCMDS.step) != 0) {
                st8(smpu98 + _SMPU98.cond + MPUCMDS.step, ldu8(smpu98 + _SMPU98.cond + MPUCMDS.step) - 1 & 0xff);
            }
        }
        for (i = 0, bit = 1; i < 8; bit = bit << 1 & 0xff, i++) {
            if ((ldu8(smpu98 + _SMPU98.acttr) & bit) != 0) {
                if (ldu8(smpu98 + _SMPU98.tr + i * MPUTR.SIZEOF + MPUTR.step) != 0) {
                    st8(smpu98 + _SMPU98.tr + i * MPUTR.SIZEOF + MPUTR.step, ldu8(smpu98 + _SMPU98.tr + i * MPUTR.SIZEOF + MPUTR.step) - 1 & 0xff);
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
                if (ldu8(smpu98 + _SMPU98.intphase) == 1) {
                    if ((ldu8(smpu98 + _SMPU98.flag1) & MPUFLAG1_CONDUCTOR) != 0) {
                        if (ldu8(smpu98 + _SMPU98.cond + MPUCMDS.step) == 0) {
                            st8(smpu98 + _SMPU98.intreq, MPUMSG_REQCOND);
                            st8(smpu98 + _SMPU98.cond + MPUCMDS.phase, ldu8(smpu98 + _SMPU98.cond + MPUCMDS.phase) | (MPUCMDP_STEP | MPUCMDP_CMD));
                            smpu98_int();
                            return 1 == 1 ? 1 : 0;
                        }
                    }
                    st8(smpu98 + _SMPU98.intphase, 2);
                }
                if (ldu8(smpu98 + _SMPU98.intphase) != 0) {
                    bit = 1 << ldu8(smpu98 + _SMPU98.intphase) - 2 & 0xff;
                    do {
                        if ((ldu8(smpu98 + _SMPU98.acttr) & bit) != 0) {
                            int tr = 0;
                            tr = smpu98 + _SMPU98.tr + (ldu8(smpu98 + _SMPU98.intphase) - 2) * MPUTR.SIZEOF;
                            if (ldu8(tr + MPUTR.step) == 0) {
                                if (ldu8(tr + MPUTR.datas) != 0 && ldu8(tr + MPUTR.remain) == 0) {
                                    if (ld32(cm_smpu98) == 0) {
                                        st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
                                    }
                                    if (ld32(cm_smpu98 + 4) == 0) {
                                        st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
                                        st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
                                    }
                                    if (ldu8(tr + MPUTR.data) == MIDI_STOP) {
                                        st8(tr + MPUTR.datas, 0);
                                        Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.write)).call(ld32(cm_smpu98), MIDI_STOP);
                                        if (ldu8(smpu98 + _SMPU98.portBready) != 0 && ldu8(smpu98 + _SMPU98.muteB) == 0) {
                                            Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.write)).call(ld32(cm_smpu98 + 4), MIDI_STOP);
                                        }
                                        setrecvdata(MIDI_STOP);
                                        smpu98_int();
                                        return 1 == 1 ? 1 : 0;
                                    }
                                    for (i = 0; i < ldu8(tr + MPUTR.datas); i++) {
                                        Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.write)).call(ld32(cm_smpu98), ldu8(tr + MPUTR.data + i));
                                        if (ldu8(smpu98 + _SMPU98.portBready) != 0 && ldu8(smpu98 + _SMPU98.muteB) == 0) {
                                            Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.write)).call(ld32(cm_smpu98 + 4), ldu8(tr + MPUTR.data + i));
                                        }
                                    }
                                    st8(tr + MPUTR.datas, 0);
                                }
                                st8(smpu98 + _SMPU98.intreq, 0xf0 + (ldu8(smpu98 + _SMPU98.intphase) - 2) & 0xff);
                                st8(smpu98 + _SMPU98.recvevent, ldu8(smpu98 + _SMPU98.recvevent) | MIDIE_STEP);
                                smpu98_int();
                                return 1 == 1 ? 1 : 0;
                            }
                        }
                        bit = bit << 1 & 0xff;
                        st8(smpu98 + _SMPU98.intphase, ldu8(smpu98 + _SMPU98.intphase) + 1 & 0xff);
                    } while (ldu8(smpu98 + _SMPU98.intphase) < 10);
                    st8(smpu98 + _SMPU98.intphase, 0);
                }
                st8(smpu98 + _SMPU98.remainstep, ldu8(smpu98 + _SMPU98.remainstep) - 1 & 0xff);
                if (ldu8(smpu98 + _SMPU98.remainstep) != 0) {
                    tr_step();
                    st8(smpu98 + _SMPU98.intphase, 1);
                    goto1 = 1;
                    continue G1;
                }
                return 1 == 0 ? 1 : 0;
            }
        }
    }

    public static void smpu98_midiint(int item) {
        Nevent.nevent_set(Nevent_h.NEVENT_MIDIINT, ld32(smpu98 + _SMPU98.stepclock), fp_smpu98_midiint, Nevent_h.NEVENT_RELATIVE);
        if ((ldu8(smpu98 + _SMPU98.flag2) & MPUFLAG2_CLKTOHOST) != 0) {
            if (ldu8(smpu98 + _SMPU98.hclk_rem) == 0) {
                st8(smpu98 + _SMPU98.hclk_rem, ldu8(smpu98 + _SMPU98.hclk_step + (ldu8(smpu98 + _SMPU98.hclk_cnt) & 3)));
                st8(smpu98 + _SMPU98.hclk_cnt, ldu8(smpu98 + _SMPU98.hclk_cnt) + 1 & 0xff);
            }
            st8(smpu98 + _SMPU98.hclk_rem, ldu8(smpu98 + _SMPU98.hclk_rem) - 1 & 0xff);
            if (ldu8(smpu98 + _SMPU98.hclk_rem) == 0) {
                setrecvdata(MPUMSG_HCLK);
                smpu98_int();
            }
        }
        if ((ldu8(smpu98 + _SMPU98.flag1) & MPUFLAG1_PLAY) != 0) {
            if (first(ldu8(smpu98 + _SMPU98.remainstep), st8(smpu98 + _SMPU98.remainstep, ldu8(smpu98 + _SMPU98.remainstep) + 1 & 0xff)) == 0) {
                tr_step();
                st8(smpu98 + _SMPU98.intphase, 1);
                tr_nextsearch();
            }
        }
    }

    public static void smpu98_midiwaitout(int item) {
        // TRACE_("midi ready", 0);
        if (smpu98_writecounter > 0) {
            smpu98_writecounter--;
        }
        if (smpu98_writecounter < 2048) {
            // カウンタがバッファサイズより小さいならBUSY解除
            st8(smpu98 + _SMPU98.status, ldu8(smpu98 + _SMPU98.status) & ~MIDIOUT_BUSY);
        }
        if (smpu98_writecounter > 0) {
            // カウンタが0になるまで再登録
            Nevent.nevent_set(Nevent_h.NEVENT_MIDIWAIT, ld32(smpu98 + _SMPU98.xferclock), fp_smpu98_midiwaitout, Nevent_h.NEVENT_RELATIVE);
        }
    }

    public static void midiwait(int waitclock) {
        // 転送が多すぎてバッファを溢れるようならBUSYに変える
        smpu98_writecounter = smpu98_writecounter + Integer.divideUnsigned(waitclock, ld32(smpu98 + _SMPU98.xferclock));
        if (smpu98_writecounter > 2048) {
            st8(smpu98 + _SMPU98.status, ldu8(smpu98 + _SMPU98.status) | MIDIOUT_BUSY);
        }
        if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIWAIT) == 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_MIDIWAIT, ld32(smpu98 + _SMPU98.xferclock), fp_smpu98_midiwaitout, Nevent_h.NEVENT_ABSOLUTE);
        }
    }

    public static void midicmdwait(int waitclock) {
        // 一定時間強制BUSY
        smpu98_writecounter++;
        st8(smpu98 + _SMPU98.status, ldu8(smpu98 + _SMPU98.status) | MIDIOUT_BUSY);
        if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIWAIT) == 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_MIDIWAIT, ld32(smpu98 + _SMPU98.xferclock), fp_smpu98_midiwaitout, Nevent_h.NEVENT_ABSOLUTE);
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
            st8(smpu98 + _SMPU98.flag1, ldu8(smpu98 + _SMPU98.flag1) & ~MPUFLAG1_PLAY);
            st8(smpu98 + _SMPU98.recvevent, 0);
            st8(smpu98 + _SMPU98.intphase, 0);
            st8(smpu98 + _SMPU98.intreq, 0);
            Libc.memset(smpu98 + _SMPU98.tr, 0, 8 * MPUTR.SIZEOF);
            Libc.memset(smpu98 + _SMPU98.cond, 0, MPUCMDS.SIZEOF);
            if ((ldu8(smpu98 + _SMPU98.flag2) & MPUFLAG2_CLKTOHOST) == 0) {
                Nevent.nevent_reset(Nevent_h.NEVENT_MIDIINT);
            }
            break;
        case 2:
            st8(smpu98 + _SMPU98.flag1, ldu8(smpu98 + _SMPU98.flag1) | MPUFLAG1_PLAY);
            st8(smpu98 + _SMPU98.remainstep, 0);
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIINT) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_MIDIINT, ld32(smpu98 + _SMPU98.stepclock), fp_smpu98_midiint, Nevent_h.NEVENT_ABSOLUTE);
            }
            break;
        }
        // Stop Rec
        // Rec
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_3f(int cmd) {
        // 3F: UART
        st8(smpu98 + _SMPU98.mode, SMPUMODE_UART);
        sendmpureset();
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_sr(int cmd) {
        // 40-7F: Set ch of Ref table
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_sm(int cmd) {
        // 80-82: Clock Sync/Mode
        st8(smpu98 + _SMPU98.syncmode, cmd - 0x80 & 0xff);
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_mm(int cmd) {
        // 83-85: Metronome
        st8(smpu98 + _SMPU98.metromode, cmd - 0x83 & 0xff);
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_8x(int cmd) {
        // 86-8F: Flag1
        int bit = 0;
        bit = 1 << (cmd >> 1 & 7);
        if ((cmd & 1) != 0) {
            st8(smpu98 + _SMPU98.flag1, ldu8(smpu98 + _SMPU98.flag1) | bit);
        } else {
            st8(smpu98 + _SMPU98.flag1, ldu8(smpu98 + _SMPU98.flag1) & ~bit);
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
            st8(smpu98 + _SMPU98.flag2, ldu8(smpu98 + _SMPU98.flag2) | bit);
        } else {
            st8(smpu98 + _SMPU98.flag2, ldu8(smpu98 + _SMPU98.flag2) & ~bit);
        }
        switch (cmd & 0x0f) {
            // 90: RT Aff / off
            // 91: RT Aff / on
            // 92: FSK Reso / INT
            // 93: FSK Reso / 24
        case 0x04:
            if ((ldu8(smpu98 + _SMPU98.flag1) & MPUFLAG1_PLAY) == 0) {
                Nevent.nevent_reset(Nevent_h.NEVENT_MIDIINT);
            }
            break;
        case 0x05:
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_MIDIINT) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_MIDIINT, ld32(smpu98 + _SMPU98.stepclock), fp_smpu98_midiint, Nevent_h.NEVENT_ABSOLUTE);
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
        st8(smpu98 + _SMPU98.reltempo, 0x40);
        makeintclock();
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_b8(int cmd) {
        // B8: Clear PC
        int i = 0;
        for (i = 0; i < 8; i++) {
            st8(smpu98 + _SMPU98.tr + i * MPUTR.SIZEOF + MPUTR.step, 0);
        }
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_tb(int cmd) {
        // C2-C8: .INT Time Base
        st8(smpu98 + _SMPU98.inttimebase, cmd & 0x0f);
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

    public static int mpucmd_fe(int cmd) {
        // FE: Switch to Native Mode
        st8(smpu98 + _SMPU98.mode, SMPUMODE_NATIVE);
        sendmpureset();
        return MPUCMDP_IDLE;
    }

    public static int mpucmd_ff(int cmd) {
        // FF: Reset
        sendmpureset();
        Nevent.nevent_reset(Nevent_h.NEVENT_MIDIINT);
        setdefaultcondition();
        st8(smpu98 + _SMPU98.mode, SMPUMODE_401);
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
            setrecvdata(ldu8(smpu98 + _SMPU98.tr + (cmd - 0xa0) * MPUTR.SIZEOF + MPUTR.step));
            break;
        case 0xab:
            setrecvdata(0);
            break;
        case 0xac:
            setrecvdata(0x20);
            break;
        case 0xad:
            setrecvdata(0);
            break;
        case 0xaf:
            setrecvdata(ldu8(smpu98 + _SMPU98.curtempo));
            break;
        }
    }

    public static void setmpucmdgroupe(int cmd, int data) {
        switch (cmd) {
        case 0xe0:
            st8(smpu98 + _SMPU98.tempo, data);
            st8(smpu98 + _SMPU98.reltempo, 0x40);
            makeintclock();
            break;
        case 0xe1:
            st8(smpu98 + _SMPU98.reltempo, data);
            makeintclock();
            break;
        case 0xe2:
            break;
        case 0xe4:
            st8(smpu98 + _SMPU98.midipermetero, data);
            break;
        case 0xe6:
            st8(smpu98 + _SMPU98.meteropermeas, data);
            break;
        case 0xe7:
            sethclk(data);
            break;
        case 0xec:
            st8(smpu98 + _SMPU98.acttr, data);
            break;
        case 0xed:
            st8(smpu98 + _SMPU98.sendplaycnt, data);
            break;
        case 0xee:
            st32(smpu98 + _SMPU98.accch, ld32(smpu98 + _SMPU98.accch) & 0xff00 | data);
            break;
        case 0xef:
            st32(smpu98 + _SMPU98.accch, ld32(smpu98 + _SMPU98.accch) & 0x00ff | data << 8);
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
            // if (smpu98.intreq == 0xf9) {
            // smpu98.intreq = 0;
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
                    Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.write)).call(ld32(cm_smpu98), MIDI_STOP);
                    if (ldu8(smpu98 + _SMPU98.portBready) != 0 && ldu8(smpu98 + _SMPU98.muteB) == 0) {
                        Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.write)).call(ld32(cm_smpu98 + 4), MIDI_STOP);
                    }
                    setrecvdata(MIDI_STOP);
                    smpu98_int();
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
        if (ldu8(smpu98 + _SMPU98.cmd + MPUCMDS.phase) != 0) {
            sendmpucmd(smpu98 + _SMPU98.cmd, data);
            st8(smpu98 + _SMPU98.status, ldu8(smpu98 + _SMPU98.status) | MIDIOUT_BUSY);
            // 一瞬だけBUSY
            return;
        }
        smpu98_writecounter = 2048 + 1;
        if ((ldu8(smpu98 + _SMPU98.recvevent) & MIDIE_STEP) != 0) {
            int tr = 0;
            st8(smpu98 + _SMPU98.recvevent, ldu8(smpu98 + _SMPU98.recvevent) ^ MIDIE_STEP);
            tr = smpu98 + _SMPU98.tr + (ldu8(smpu98 + _SMPU98.intphase) - 2) * MPUTR.SIZEOF;
            st8(tr + MPUTR.datas, 0);
            if (data < 0xf0) {
                st8(smpu98 + _SMPU98.recvevent, ldu8(smpu98 + _SMPU98.recvevent) ^ MIDIE_EVENT);
                st8(tr + MPUTR.step, data);
            } else {
                st8(tr + MPUTR.step, 0xf0);
                st8(tr + MPUTR.remain, 0);
                st8(tr + MPUTR.datas, 0);
                tr_nextsearch();
            }
            return;
        }
        if ((ldu8(smpu98 + _SMPU98.recvevent) & MIDIE_EVENT) != 0) {
            int tr = 0;
            st8(smpu98 + _SMPU98.recvevent, ldu8(smpu98 + _SMPU98.recvevent) ^ MIDIE_EVENT);
            st8(smpu98 + _SMPU98.recvevent, ldu8(smpu98 + _SMPU98.recvevent) | MIDIE_DATA);
            tr = smpu98 + _SMPU98.tr + (ldu8(smpu98 + _SMPU98.intphase) - 2) * MPUTR.SIZEOF;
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
        if ((ldu8(smpu98 + _SMPU98.recvevent) & MIDIE_DATA) != 0) {
            int tr = 0;
            tr = smpu98 + _SMPU98.tr + (ldu8(smpu98 + _SMPU98.intphase) - 2) * MPUTR.SIZEOF;
            if (ldu8(tr + MPUTR.remain) != 0) {
                st8(tr + MPUTR.data + ldu8(tr + MPUTR.datas), data);
                st8(tr + MPUTR.datas, ldu8(tr + MPUTR.datas) + 1 & 0xff);
                st8(tr + MPUTR.remain, ldu8(tr + MPUTR.remain) - 1 & 0xff);
            }
            if (ldu8(tr + MPUTR.remain) == 0) {
                st8(smpu98 + _SMPU98.recvevent, ldu8(smpu98 + _SMPU98.recvevent) ^ MIDIE_DATA);
                tr_nextsearch();
            }
            return;
        }
        if (ldu8(smpu98 + _SMPU98.cond + MPUCMDS.phase) != 0) {
            sendmpucond(smpu98 + _SMPU98.cond, data);
            return;
        }
    }

    /**
     * [401 Mode] Data
     */
    public static void smpu98_o0(int port, int dat) {
        int sent = 0;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if (ldu8(smpu98 + _SMPU98.mode) == SMPUMODE_UART) {
                sent = Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.write)).call(ld32(cm_smpu98), dat);
                if (ldu8(smpu98 + _SMPU98.portBready) != 0 && ldu8(smpu98 + _SMPU98.muteB) == 0) {
                    Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.write)).call(ld32(cm_smpu98 + 4), dat);
                }
            } else if (ldu8(smpu98 + _SMPU98.mode) == SMPUMODE_NATIVE) {
                sent = 0;
            } else {
                // TRACEOUT(("send data->%.2x", dat));
                sendmpudata(dat);
                sent = 1;
            }
            if (sent != 0) {
                midiwait(ld32(smpu98 + _SMPU98.xferclock) * sent);
            }
        }
    }

    /**
     * [401 Mode] Command
     */
    public static void smpu98_o2(int port, int dat) {
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if (ldu8(smpu98 + _SMPU98.mode) != SMPUMODE_UART) {
                int phase = 0;
                // TRACEOUT(("send cmd->%.2x", dat));
                st8(smpu98 + _SMPU98.cmd + MPUCMDS.cmd, dat);
                phase = Fn.I_I(ld32(mpucmds + dat * 4)).call(dat);
                setrecvdata(MPUMSG_ACK);
                smpu98_int();
                if ((phase & MPUCMDP_REQ) != 0) {
                    phase = phase & ~MPUCMDP_REQ;
                    reqmpucmdgroupd(dat);
                }
                st8(smpu98 + _SMPU98.cmd + MPUCMDS.phase, phase);
            } else {
                if (dat == 0xff) {
                    st8(smpu98 + _SMPU98.mode, SMPUMODE_401);
                    setrecvdata(MPUMSG_ACK);
                }
            }
            midicmdwait(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 10000));
        }
    }

    /**
     * [401 Mode] Data
     */
    public static int smpu98_i0(int port) {
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if (ld32(smpu98 + _SMPU98.r + MPURECV.cnt) != 0) {
                st32(smpu98 + _SMPU98.r + MPURECV.cnt, ld32(smpu98 + _SMPU98.r + MPURECV.cnt) - 1);
                st8(smpu98 + _SMPU98.data, ldu8(smpu98 + _SMPU98.r + MPURECV.buf + ld32(smpu98 + _SMPU98.r + MPURECV.pos)));
                st32(smpu98 + _SMPU98.r + MPURECV.pos, ld32(smpu98 + _SMPU98.r + MPURECV.pos) + 1 & Mpu98ii_h.MPU98_RECVBUFS - 1);
            } else if (ldu8(smpu98 + _SMPU98.intreq) != 0) {
                st8(smpu98 + _SMPU98.data, ldu8(smpu98 + _SMPU98.intreq));
                st8(smpu98 + _SMPU98.intreq, 0);
            }
            if (ld32(smpu98 + _SMPU98.r + MPURECV.cnt) != 0 || ldu8(smpu98 + _SMPU98.intreq) != 0) {
                smpu98_int();
            } else {
                Pic.pic_resetirq(ldu8(smpu98 + _SMPU98.irqnum));
            }
            // TRACEOUT(("recv data->%.2x", smpu98.data));
            return ldu8(smpu98 + _SMPU98.data);
        }
        return 0xff;
    }

    /**
     * [401 Mode] Status
     */
    public static int smpu98_i2(int port) {
        int ret = 0;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF || port == ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1) {
            ret = ldu8(smpu98 + _SMPU98.status);
            if (ld32(smpu98 + _SMPU98.r + MPURECV.cnt) == 0 && ldu8(smpu98 + _SMPU98.intreq) == 0) {
                ret = ret | MIDIIN_AVAIL;
            }
            if (smpu98_writecounter < 2048) {
                // カウンタがバッファサイズより小さいならBUSY解除（次回に反映）
                st8(smpu98 + _SMPU98.status, ldu8(smpu98 + _SMPU98.status) & ~MIDIOUT_BUSY);
            }
            // TRACEOUT(("smpu98 inp %.4x %.2x", port, ret));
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
     * -------   for S-MPU Native Mode
     * [Native Mode] Immediate Message/Function
     */
    public static void smpu98_o4(int port, int dat) {
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if ((ldu16(smpu98 + _SMPU98.native_status) & SMPU_STATUS_IRR) == 0) {
                if (ld32(smpu98 + _SMPU98.native_immbuf_w_len) < 32) {
                    // IMM�������ݏ���
                    st16(smpu98 + _SMPU98.native_immbuf_w + ld32(smpu98 + _SMPU98.native_immbuf_w_len) * 2, dat);
                    st32(smpu98 + _SMPU98.native_immbuf_w_len, ld32(smpu98 + _SMPU98.native_immbuf_w_len) + 1);
                    if (ld32(smpu98 + _SMPU98.native_immbuf_w_len) >= 32) {
                    }
                }
            }
        }
    }

    /**
     * [Native Mode] Sequence Message/Function
     */
    public static void smpu98_o6(int port, int dat) {
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if ((ldu16(smpu98 + _SMPU98.native_status) & SMPU_STATUS_SRR) == 0) {
                if (ld32(smpu98 + _SMPU98.native_seqbuf_w_len) < 32) {
                    // SEQ�������ݏ���
                    st16(smpu98 + _SMPU98.native_seqbuf_w + ld32(smpu98 + _SMPU98.native_seqbuf_w_len) * 2, dat);
                    st32(smpu98 + _SMPU98.native_seqbuf_w_len, ld32(smpu98 + _SMPU98.native_seqbuf_w_len) + 1);
                    if (ld32(smpu98 + _SMPU98.native_seqbuf_w_len) >= 32) {
                    }
                }
            }
        }
    }

    /**
     * [Native Mode] Interrupt to Super MPU
     */
    public static void smpu98_o8(int port, int dat) {
        int sent = 0;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            int buf = smpu98 + _SMPU98.native_tmpbuf;
            switch (dat) {
            case 1:
                while (ld32(smpu98 + _SMPU98.native_immbuf_w_pos) < ld32(smpu98 + _SMPU98.native_immbuf_w_len)) {
                    int w1 = ldu16(smpu98 + _SMPU98.native_immbuf_w + ld32(smpu98 + _SMPU98.native_immbuf_w_pos) * 2);
                    int msg = w1 >> 8 & 0xff;
                    if ((msg & 0x80) != 0) {
                        st8(smpu98 + _SMPU98.native_lastmsg, msg);
                        if (msg == 0xf7) {
                            // F7(End of Exclusive)��������
                            sent = sent + Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), w1 >> 8 & 0xff) & 0xffff;
                            st8(smpu98 + _SMPU98.native_lastmsg, ldu8(smpu98 + _SMPU98.native_runningmsg));
                        } else if (msg == 0xef) {
                            // Continue Exclusive
                            st8(smpu98 + _SMPU98.native_linenum, w1 & 0xff);
                            st8(smpu98 + _SMPU98.native_portnum, ldu8(smpu98 + _SMPU98.native_linenum) > 0xf ? 1 : 0);
                            st8(smpu98 + _SMPU98.native_lastmsg, 0xf0);
                        } else if (0xf0 <= msg && msg <= 0xff) {
                            // ���C���i���o�[������đ���
                            st8(smpu98 + _SMPU98.native_linenum, w1 & 0xff);
                            st8(smpu98 + _SMPU98.native_portnum, ldu8(smpu98 + _SMPU98.native_linenum) > 0xf ? 1 : 0);
                            sent = sent + Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), w1 >> 8 & 0xff) & 0xffff;
                        } else if ((msg & 0x0f) != 0) {
                            // �Ƃ肠��������
                            if (ldu8(smpu98 + _SMPU98.native_lastmsg) == 0xf0) {
                            }
                        } else {
                            // ch�����đ���
                            st8(smpu98 + _SMPU98.native_linenum, w1 & 0xff);
                            st8(smpu98 + _SMPU98.native_portnum, ldu8(smpu98 + _SMPU98.native_linenum) > 0xf ? 1 : 0);
                            sent = sent + Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), w1 >> 8 & 0xf0 | ldu8(smpu98 + _SMPU98.native_linenum) & 0xf) & 0xffff;
                            st8(smpu98 + _SMPU98.native_runningmsg, msg);
                        }
                    } else {
                        msg = ldu8(smpu98 + _SMPU98.native_lastmsg);
                        // ���߂̃��b�Z�[�W�̑���
                        if (!(msg == 0xf7) && !(0xf0 <= msg && msg <= 0xff || msg == 0xef) && (msg & 0x0f) != 0) {
                        } else {
                            switch (msg) {
                            case 0xc0:
                            case 0xd0:
                                sent = sent + Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), w1 >> 8 & 0xff) & 0xffff;
                                break;
                            default:
                                sent = sent + Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), w1 >> 8 & 0xff) & 0xffff;
                                sent = sent + Fn.I_II(ld32(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4) + _COMMNG.write)).call(ld32(cm_smpu98 + ldu8(smpu98 + _SMPU98.native_portnum) * 4), w1 & 0xff) & 0xffff;
                                if ((w1 & 0xff) == 0xf7) {
                                    st8(smpu98 + _SMPU98.native_lastmsg, ldu8(smpu98 + _SMPU98.native_runningmsg));
                                }
                            }
                        }
                    }
                    st32(smpu98 + _SMPU98.native_immbuf_w_pos, ld32(smpu98 + _SMPU98.native_immbuf_w_pos) + 1);
                }
                st32(smpu98 + _SMPU98.native_immbuf_w_pos, st32(smpu98 + _SMPU98.native_immbuf_w_len, 0));
                break;
            case 2:
                st32(smpu98 + _SMPU98.native_seqbuf_w_pos, st32(smpu98 + _SMPU98.native_seqbuf_w_len, 0));
                break;
            }
            if (sent != 0) {
            }
        }
    }

    /**
     * [Native Mode] Interrupt Mask
     */
    public static void smpu98_oa(int port, int dat) {
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            st16(smpu98 + _SMPU98.native_intmask, dat);
        }
    }

    /**
     * [Native Mode] Immediate Message/Function
     */
    public static int smpu98_i4(int port) {
        int ret = 0xffff;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if ((ldu16(smpu98 + _SMPU98.native_status) & SMPU_STATUS_ISR) == 0) {
                ret = ldu16(smpu98 + _SMPU98.native_immbuf_r + ld32(smpu98 + _SMPU98.native_immbuf_r_pos) * 2);
                st32(smpu98 + _SMPU98.native_immbuf_r_pos, ld32(smpu98 + _SMPU98.native_immbuf_r_pos) + 1);
                if (ld32(smpu98 + _SMPU98.native_immbuf_r_pos) >= ld32(smpu98 + _SMPU98.native_immbuf_r_len)) {
                    st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) | SMPU_STATUS_ISR);
                    st32(smpu98 + _SMPU98.native_immbuf_r_pos, st32(smpu98 + _SMPU98.native_immbuf_r_len, 0));
                }
                st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) & ~SMPU_STATUS_RIR);
            }
            // TRACEOUT(("smpu98 inp %.4x %.2x", port, ret));
            return ret;
        }
        return 0xffff;
    }

    /**
     * [Native Mode] Sequence Message/Function
     */
    public static int smpu98_i6(int port) {
        int ret = 0xffff;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if ((ldu16(smpu98 + _SMPU98.native_status) & SMPU_STATUS_SSR) == 0) {
                ret = ldu16(smpu98 + _SMPU98.native_seqbuf_r + ld32(smpu98 + _SMPU98.native_seqbuf_r_pos) * 2);
                st32(smpu98 + _SMPU98.native_seqbuf_r_pos, ld32(smpu98 + _SMPU98.native_seqbuf_r_pos) + 1);
                if (ld32(smpu98 + _SMPU98.native_seqbuf_r_pos) >= ld32(smpu98 + _SMPU98.native_seqbuf_r_len)) {
                    st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) | SMPU_STATUS_SSR);
                    st32(smpu98 + _SMPU98.native_seqbuf_r_pos, st32(smpu98 + _SMPU98.native_seqbuf_r_len, 0));
                }
                st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) & ~SMPU_STATUS_RSR);
            }
            // TRACEOUT(("smpu98 inp %.4x %.2x", port, ret));
            return ret;
        }
        return 0xffff;
    }

    /**
     * [Native Mode] Monitor
     */
    public static int smpu98_i8(int port) {
        int ret = 0xffff;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            if ((ldu16(smpu98 + _SMPU98.native_status) & SMPU_STATUS_MSR) == 0) {
                ret = ldu16(smpu98 + _SMPU98.native_monbuf + ld32(smpu98 + _SMPU98.native_monbuf_pos) * 2);
                st32(smpu98 + _SMPU98.native_monbuf_pos, ld32(smpu98 + _SMPU98.native_monbuf_pos) + 1);
                if (ld32(smpu98 + _SMPU98.native_monbuf_pos) >= ld32(smpu98 + _SMPU98.native_monbuf_len)) {
                    st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) | SMPU_STATUS_MSR);
                    st32(smpu98 + _SMPU98.native_monbuf_pos, st32(smpu98 + _SMPU98.native_monbuf_len, 0));
                }
                st16(smpu98 + _SMPU98.native_status, ldu16(smpu98 + _SMPU98.native_status) & ~SMPU_STATUS_RMR);
            }
            // TRACEOUT(("smpu98 inp %.4x %.2x", port, ret));
            return ret;
        }
        return 0xffff;
    }

    /**
     * [Native Mode] Status
     */
    public static int smpu98_ia(int port) {
        int ret = 0;
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0));
            st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
        }
        if (ld32(ld32(cm_smpu98) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF && ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF) {
            ret = (ldu16(smpu98 + _SMPU98.native_status) & ~(SMPU_INTMASK_ALL << 9) | ldu16(smpu98 + _SMPU98.native_intmask) << 9) & 0xffff;
            // if ((smpu98.r.cnt == 0) && (smpu98.intreq == 0)) {
            // ret |= MIDIIN_AVAIL;
            // }
            // TRACEOUT(("smpu98 inp %.4x %.2x", port, ret));
            return ret;
        }
        return 0xffff;
    }

    /**
     * ---- I/F
     */
    public static void smpu98_construct() {
        st32(cm_smpu98, 0);
        st32(cm_smpu98 + 4, 0);
        st8(smpu98 + _SMPU98.portBready, 0);
    }

    public static void smpu98_destruct() {
        Commng.commng_destroy(ld32(cm_smpu98));
        Commng.commng_destroy(ld32(cm_smpu98 + 4));
        st32(cm_smpu98, 0);
        st32(cm_smpu98 + 4, 0);
        st8(smpu98 + _SMPU98.portBready, 0);
    }

    public static void smpu98_reset(int pConfig) {
        Commng.commng_destroy(ld32(cm_smpu98));
        Commng.commng_destroy(ld32(cm_smpu98 + 4));
        st32(cm_smpu98, 0);
        st32(cm_smpu98 + 4, 0);
        Libc.memset(smpu98, 0, _SMPU98.SIZEOF);
        st8(smpu98 + _SMPU98.portBready, 0);
        st8(smpu98 + _SMPU98.enable, ldu8(pConfig + NP2CFG.smpuenable) != 0 ? 1 : 0);
        st8(smpu98 + _SMPU98.muteB, ldu8(pConfig + NP2CFG.smpumuteB) != 0 ? 1 : 0);
        st8(smpu98 + _SMPU98.data, MPUMSG_ACK);
        st16(smpu98 + _SMPU98.port, 0xc0d0 | (ldu8(pConfig + NP2CFG.smpuopt) & 0xf0) << 6);
        st8(smpu98 + _SMPU98.irqnum, ldu8(mpuirqnum + (ldu8(pConfig + NP2CFG.smpuopt) & 3)));
        setdefaultcondition();
        // pic_registext(smpu98.irqnum);
        if (ld32(cm_smpu98) == 0) {
            st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 1 ? 1 : 0));
        }
        if (ld32(cm_smpu98 + 4) == 0) {
            st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 1 ? 1 : 0));
            if (ld32(cm_smpu98 + 4) != 0) {
                st8(smpu98 + _SMPU98.portBready, ld32(ld32(cm_smpu98 + 4) + _COMMNG.connect) != Commng_h.COMCONNECT_OFF ? 1 : 0);
            }
        }
    }

    public static void smpu98_bind() {
        int port = 0;
        if (ldu8(smpu98 + _SMPU98.enable) != 0) {
            smpu98_changeclock();
            port = ldu16(smpu98 + _SMPU98.port);
            Iocore.iocore_attachout(port, fp_smpu98_o0);
            Iocore.iocore_attachinp(port, fp_smpu98_i0);
            port += 2;
            Iocore.iocore_attachout(port, fp_smpu98_o2);
            Iocore.iocore_attachinp(port, fp_smpu98_i2);
            // for S-MPU Native Mode (16-bit I/O�|�[�g�Ȃ̂�iocore.c�ŏ���)
            // port += 2;
            // iocore_attachout(port, smpu98_o4);
            // iocore_attachinp(port, smpu98_i4);
            // port += 2;
            // iocore_attachout(port, smpu98_o6);
            // iocore_attachinp(port, smpu98_i6);
            // port += 2;
            // iocore_attachout(port, smpu98_o8);
            // iocore_attachinp(port, smpu98_i8);
            // port += 2;
            // iocore_attachout(port, smpu98_oa);
            // iocore_attachinp(port, smpu98_ia);
            if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) == 0) {
                // PC/AT MPU-401
                if (ldu8(Pccore.np2cfg + NP2CFG.mpu_at) != 0) {
                    Iocore.iocore_attachout(0x330, fp_smpu98_o0);
                    Iocore.iocore_attachinp(0x330, fp_smpu98_i0);
                    Iocore.iocore_attachout(0x331, fp_smpu98_o2);
                    Iocore.iocore_attachinp(0x331, fp_smpu98_i2);
                }
                // PC-9801-118
                if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                    Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20), fp_smpu98_o0);
                    Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20), fp_smpu98_i0);
                    Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, fp_smpu98_o2);
                    Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, fp_smpu98_i2);
                }
            }
        } else if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) == 0) {
            // MPU-PC98II��S-MPU�������̎�
            // PC-9801-118
            if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20), fp_smpu98_o0);
                Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20), fp_smpu98_i0);
                Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, fp_smpu98_o2);
                Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 20) + 1, fp_smpu98_i2);
                // NULL�ō���Ă���
                st32(cm_smpu98, Commng.commng_create(Commng_h.COMCREATE_NULL, 1 == 0 ? 1 : 0));
                st32(cm_smpu98 + 4, Commng.commng_create(Commng_h.COMCREATE_NULL, 1 == 0 ? 1 : 0));
            }
        }
    }

    public static void smpu98_callback_port(int dat, int port) {
        if (ldu16(smpu98 + _SMPU98.native_immread_phase + port * 2) == 0) {
            // 1byte��
            if ((dat & 0x80) != 0) {
                st8(smpu98 + _SMPU98.native_immread_lastmsg + port, dat);
                st16(smpu98 + _SMPU98.native_immread_portbuf + port * 2, dat << 8);
                if (dat == 0xf7) {
                    // F7(End of Exclusive)
                    smpu98_writeimm_r(ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2));
                } else if (0xf0 <= dat && dat <= 0xff) {
                    // ���C���i���o�[������
                    st16(smpu98 + _SMPU98.native_immread_portbuf + port * 2, ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2) | (port == 0 ? 0x00 : 0x10));
                    smpu98_writeimm_r(ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2));
                } else {
                    // ch�����C���i���o�[�ɕϊ�
                    st16(smpu98 + _SMPU98.native_immread_portbuf + port * 2, ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2) & 0xf000);
                    // ch������
                    st16(smpu98 + _SMPU98.native_immread_portbuf + port * 2, ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2) | ((port == 0 ? 0x00 : 0x10) | dat & 0x0f));
                    // ch�����C���i���o�[�ϊ�
                    smpu98_writeimm_r(ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2));
                }
            } else {
                int oldmsg = ldu8(smpu98 + _SMPU98.native_immread_lastmsg + port);
                // ���߂̃��b�Z�[�W�̑���
                st16(smpu98 + _SMPU98.native_immread_portbuf + port * 2, dat << 8);
                switch (oldmsg) {
                case 0xc0:
                case 0xd0:
                    smpu98_writeimm_r(ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2));
                    break;
                default:
                    st16(smpu98 + _SMPU98.native_immread_phase + port * 2, 1);
                }
            }
        } else {
            // 2byte��
            st16(smpu98 + _SMPU98.native_immread_portbuf + port * 2, ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2) | dat);
            smpu98_writeimm_r(ldu16(smpu98 + _SMPU98.native_immread_portbuf + port * 2));
            st16(smpu98 + _SMPU98.native_immread_phase + port * 2, 0);
        }
    }

    public static void smpu98_callback() {
        final int fp = enter(16);
        final int data_p = fp + 0;
        if (ldu8(smpu98 + _SMPU98.mode) == SMPUMODE_NATIVE) {
            if (ld32(cm_smpu98) != 0) {
                while (16 < ld32(smpu98 + _SMPU98.native_immbuf_r_len) && Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.read)).call(ld32(cm_smpu98), data_p) != 0) {
                    smpu98_callback_port(ldu8(data_p), 0);
                    // XXX: 401�ɂ������Ă���
                    if (ld32(smpu98 + _SMPU98.r + MPURECV.cnt) == 0) {
                        smpu98_int();
                    }
                    setrecvdata(ldu8(data_p));
                }
            }
            if (ld32(cm_smpu98 + 4) != 0) {
                while (16 < ld32(smpu98 + _SMPU98.native_immbuf_r_len) && Fn.I_II(ld32(ld32(cm_smpu98 + 4) + _COMMNG.read)).call(ld32(cm_smpu98 + 4), data_p) != 0) {
                    smpu98_callback_port(ldu8(data_p), 0);
                }
            }
        } else {
            if (ld32(cm_smpu98) != 0) {
                while (ld32(smpu98 + _SMPU98.r + MPURECV.cnt) < Mpu98ii_h.MPU98_RECVBUFS && Fn.I_II(ld32(ld32(cm_smpu98) + _COMMNG.read)).call(ld32(cm_smpu98), data_p) != 0) {
                    if (ld32(smpu98 + _SMPU98.r + MPURECV.cnt) == 0) {
                        smpu98_int();
                    }
                    setrecvdata(ldu8(data_p));
                }
            }
        }
        leave(fp + 16);
    }

    public static void smpu98_midipanic() {
        if (ld32(cm_smpu98) != 0) {
            Fn.I_III(ld32(ld32(cm_smpu98) + _COMMNG.msg)).call(ld32(cm_smpu98), Commng_h.COMMSG_MIDIRESET, 0);
        }
        if (ld32(cm_smpu98 + 4) != 0 && ldu8(smpu98 + _SMPU98.portBready) != 0) {
            Fn.I_III(ld32(ld32(cm_smpu98 + 4) + _COMMNG.msg)).call(ld32(cm_smpu98 + 4), Commng_h.COMMSG_MIDIRESET, 0);
        }
    }

    public static void smpu98_changeclock() {
        st32(smpu98 + _SMPU98.xferclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 3125));
        makeintclock();
    }
}
