// ported from np2kai: cbus/boardsb16.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.instructions.System_inst;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opl3;
import vavi.apps.np2kai2.sound.Opl3_h;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.mamebsd.Np2interop;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPL3;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct._MPU98II;
import vavi.apps.np2kai2.struct._SMPU98;
import vavi.apps.np2kai2.struct.tagOpl3State;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardsb16.c
 */
@SuppressWarnings("unused")
public final class Boardsb16 {

    private Boardsb16() {}

    public static final int sb16base = alloc(7, 4);
    public static final int seq = alloc(4, 4);
    public static int forceopl3mode = 0;
    public static int seqpos = 0;
    public static int samplerate;
    public static long gameport_tsc;
    public static int gameport_joyflag_base = 0x00;
    public static int gameport_joyflag = 0x00;
    public static int gameport_clkmax;
    public static int gameport_threshold_x = 0;
    public static int gameport_threshold_y = 0;
    public static final int oplfm_s1ls = alloc(8192, 4);
    public static final int oplfm_s1rs = alloc(8192, 4);
    public static final int oplfm_s2ls = alloc(8192, 4);
    public static final int oplfm_s2rs = alloc(8192, 4);

    public static final int fp_gameport_i4d2 = fn((Fn.I_I) Boardsb16::gameport_i4d2);
    public static final int fp_gameport_o4d2 = fn((Fn.V_II) Boardsb16::gameport_o4d2);
    public static final int fp_opl3gen_getpcm = fn((Fn.V_III) Boardsb16::opl3gen_getpcm);
    public static final int fp_opl3gen_getpcm_dummy = fn((Fn.V_III) Boardsb16::opl3gen_getpcm_dummy);
    public static final int fp_sb16_i2000 = fn((Fn.I_I) Boardsb16::sb16_i2000);
    public static final int fp_sb16_i2200 = fn((Fn.I_I) Boardsb16::sb16_i2200);
    public static final int fp_sb16_i2800 = fn((Fn.I_I) Boardsb16::sb16_i2800);
    public static final int fp_sb16_i8000 = fn((Fn.I_I) Boardsb16::sb16_i8000);
    public static final int fp_sb16_i8100 = fn((Fn.I_I) Boardsb16::sb16_i8100);
    public static final int fp_sb16_o2000 = fn((Fn.V_II) Boardsb16::sb16_o2000);
    public static final int fp_sb16_o2100 = fn((Fn.V_II) Boardsb16::sb16_o2100);
    public static final int fp_sb16_o2200 = fn((Fn.V_II) Boardsb16::sb16_o2200);
    public static final int fp_sb16_o2300 = fn((Fn.V_II) Boardsb16::sb16_o2300);
    public static final int fp_sb16_o2800 = fn((Fn.V_II) Boardsb16::sb16_o2800);
    public static final int fp_sb16_o2900 = fn((Fn.V_II) Boardsb16::sb16_o2900);
    public static final int fp_sb16_o8000 = fn((Fn.V_II) Boardsb16::sb16_o8000);
    public static final int fp_sb16_o8100 = fn((Fn.V_II) Boardsb16::sb16_o8100);

    /** initial values of the static data */
    public static void init_() {
        init8(sb16base, 0xd2, 0xd4, 0xd6, 0xd8, 0xda, 0xdc, 0xde);
        init8(seq, 0x60, 0x80, 0xff, 0x21);
    }

    /**
     * S98 v3 device slot for the SB16 OPL3 block.
     * - SB16/WSS+SB16:    device 0 (ports 0/1)
     * - 86+SB16:          device 1 (ports 2/3)
     * - 118+SB16:         device 2 (ports 4/5)
     * - 86+118+SB16:      device 3 (ports 6/7)
     */
    public static int sb16_s98module() {
        switch (ld32(Fmboard.g_nSoundID)) {
        case Pccore_h.SOUNDID_SB16:
        case Pccore_h.SOUNDID_WSS_SB16:
            return S98_h.NORMAL2608;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            return S98_h.NORMAL2608_2;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            return S98_h.NORMAL2608_3;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            return S98_h.NORMAL2608_4;
        default:
            return -1;
        }
    }

    public static void sb16_s98put(int bank, int addr, int dat) {
        int module = 0;
        module = sb16_s98module();
        if (module >= 0) {
            S98.S98_put(module + bank & 0xff, addr, dat);
        }
    }

    public static void sb16_o0400(int port, int dat) {
        port = dat;
    }

    public static void sb16_o0500(int port, int dat) {
        port = dat;
    }

    public static void sb16_o0600(int port, int dat) {
        port = dat;
    }

    public static void sb16_o0700(int port, int dat) {
        port = dat;
    }

    public static void sb16_o8000(int port, int dat) {
        // MIDI Data Port
        // TRACEOUT(("SB16-midi commands: %.2x", dat));
        // if(g_sb16.dsp_info.uartmode){
        if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) != 0) {
            st8(Mpu98ii.mpu98 + _MPU98II.mode, 1);
            // force set UART mode
            Mpu98ii.mpu98ii_o0(port, dat);
        } else if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0) {
            st8(Smpu98.smpu98 + _SMPU98.mode, 1);
            // force set UART mode
            Smpu98.smpu98_o0(port, dat);
        }
        // }
        port = dat;
    }

    public static void sb16_o8100(int port, int dat) {
        // MIDI Stat Port
        // TRACEOUT(("SB16-midi status: %.2x", dat));
        // if(g_sb16.dsp_info.uartmode){
        if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) != 0) {
            st8(Mpu98ii.mpu98 + _MPU98II.mode, 1);
            // force set UART mode
            Mpu98ii.mpu98ii_o2(port, dat);
        } else if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0) {
            st8(Smpu98.smpu98 + _SMPU98.mode, 1);
            // force set UART mode
            Smpu98.smpu98_o2(port, dat);
        }
        // }
        port = dat;
    }

    public static void sb16_o2000(int port, int dat) {
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 4), 0, dat);
        st8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl, dat);
    }

    public static void sb16_o2100(int port, int dat) {
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 4), 1, dat);
        sb16_s98put(0, ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl), dat);
        Opl3.opl3_writeRegister(Fmboard.g_opl3 + 1 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl), dat);
        // Key Display用
        if (ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl) == 2 || ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl) == 4) {
            if (Integer.compareUnsigned(seqpos, 4) < 0 && ldu8(seq + seqpos) == dat) {
                seqpos++;
            } else if (ldu8(seq) == dat) {
                seqpos = 1;
            } else {
                seqpos = 0;
            }
        }
    }

    public static void sb16_o2200(int port, int dat) {
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 4), 2, dat);
        st8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh, dat);
    }

    public static void sb16_o2300(int port, int dat) {
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 4), 3, dat);
        sb16_s98put(1, ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh), dat);
        Opl3.opl3_writeExtendedRegister(Fmboard.g_opl3 + 1 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh), dat);
    }

    public static void sb16_o2800(int port, int dat) {
        // いわゆるPC/ATで言うところのAdlib互換ポート
        // UltimaUnderWorldではこちらを叩く
        port = dat;
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 4), 0, dat);
        st8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl, dat);
    }

    public static void sb16_o2900(int port, int dat) {
        port = dat;
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 4), 1, dat);
        sb16_s98put(0, ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl), dat);
        Opl3.opl3_writeRegister(Fmboard.g_opl3 + 1 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl), dat);
    }

    public static int sb16_i0400(int port) {
        return 0xff;
    }

    public static int sb16_i0500(int port) {
        return 0;
    }

    public static int sb16_i0600(int port) {
        return 0;
    }

    public static int sb16_i0700(int port) {
        return 0;
    }

    public static int sb16_i8000(int port) {
        // Midi Port
        // if(g_sb16.dsp_info.uartmode){
        if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) != 0) {
            st8(Mpu98ii.mpu98 + _MPU98II.mode, 1);
            // force set UART mode
            return Mpu98ii.mpu98ii_i0(port);
        } else if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0) {
            st8(Smpu98.smpu98 + _SMPU98.mode, 1);
            // force set UART mode
            return Smpu98.smpu98_i0(port);
        }
        // }
        return 0;
    }

    public static int sb16_i8100(int port) {
        // Midi Port
        // if(g_sb16.dsp_info.uartmode){
        if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) != 0) {
            st8(Mpu98ii.mpu98 + _MPU98II.mode, 1);
            // force set UART mode
            return Mpu98ii.mpu98ii_i2(port) & ~0x40;
        } else if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0) {
            st8(Smpu98.smpu98 + _SMPU98.mode, 1);
            // force set UART mode
            return Smpu98.smpu98_i2(port) & ~0x40;
        }
        // }
        return 0x00;
    }

    public static int sb16_i2000(int port) {
        // TRACEOUT(("OPL3 PORT=0x%04x", port));
        if (forceopl3mode == 0 && seqpos == 4) {
            return 0xC0;
        } else {
            return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 4), 0);
        }
    }

    public static int sb16_i2200(int port) {
        // TRACEOUT(("OPL3 PORT=0x%04x", port));
        return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 4), 1);
    }

    public static int sb16_i2800(int port) {
        // TRACEOUT(("OPL3 PORT=0x%04x", port));
        return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 4), 0);
    }

    /**
     * UINT32 gameport_timeoutcounter = 0;
     * UINT32 gameport_timeoutinterval = 0;
     * joyflag	bit:0		up
     * bit:1		down
     * bit:2		left
     * bit:3		right
     * bit:4		trigger1 (rapid)
     * bit:5		trigger2 (rapid)
     * bit:6		trigger1
     * bit:7		trigger2
     * void gameport_timeoutproc(NEVENTITEM item);
     */
    public static void gameport_o4d2(int port, int dat) {
        int joyflag = 0;
        joyflag = 0xff;
        if (!false) {
            return;
        }
        gameport_joyflag_base = joyflag;
        gameport_joyflag = joyflag >> 2 & 0x30 | joyflag << 2 & 0xc0 | 0x0f;
        // li.QuadPart = li.QuadPart;
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
            gameport_tsc = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) - Long.divideUnsigned((long) ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) * (ld32(Pccore.pccore + PCCORE.maxmultiple) & 0xffffffffL), ld32(Pccore.pccore + PCCORE.multiple) & 0xffffffffL);
        } else {
            gameport_tsc = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc);
        }
        System_inst.gameport_tsccounter = 0;
    }

    public static int gameport_i4d2(int port) {
        int retval = 0xff;
        long clockdiff = 0;
        {
            int joyflag = 0xff;
            gameport_joyflag = joyflag >> 2 & 0x30 | joyflag << 2 & 0xc0 | gameport_joyflag & 0x0f;
        }
        if (!false) {
            return 0xff;
        }
        // とりあえず0.7msで･･･
        // とりあえず0.7msで･･･
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
            clockdiff = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) - Long.divideUnsigned((long) ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) * (ld32(Pccore.pccore + PCCORE.maxmultiple) & 0xffffffffL), ld32(Pccore.pccore + PCCORE.multiple) & 0xffffffffL) - gameport_tsc;
        } else {
            clockdiff = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) - gameport_tsc;
        }
        gameport_clkmax = Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock) * ld32(Pccore.pccore + PCCORE.maxmultiple), 1430);
        // とりあえず0.7msで･･･
        if (System_inst.gameport_tsccounter == 0 || ldu8(Pccore.np2cfg + NP2CFG.consttsc) == 0) {
            gameport_clkmax = Integer.divideUnsigned(gameport_clkmax * ld32(Pccore.pccore + PCCORE.maxmultiple), ld32(Pccore.pccore + PCCORE.multiple));
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.analogjoy) != 0) {
            // アナログ入力タイプ
            gameport_threshold_x = Integer.divideUnsigned(gameport_clkmax, 100);
            gameport_threshold_y = Integer.divideUnsigned(gameport_clkmax, 100);
        } else {
            // ON/OFFタイプ
            gameport_threshold_x = Integer.divideUnsigned(gameport_clkmax, 2);
            gameport_threshold_y = Integer.divideUnsigned(gameport_clkmax, 2);
            if ((~gameport_joyflag_base & 0x1) != 0) {
                gameport_threshold_y = Integer.divideUnsigned(gameport_clkmax, 100);
            }
            if ((~gameport_joyflag_base & 0x2) != 0) {
                gameport_threshold_y = gameport_clkmax - Integer.divideUnsigned(gameport_clkmax, 100);
            }
            if ((~gameport_joyflag_base & 0x4) != 0) {
                gameport_threshold_x = Integer.divideUnsigned(gameport_clkmax, 100);
            }
            if ((~gameport_joyflag_base & 0x8) != 0) {
                gameport_threshold_x = gameport_clkmax - Integer.divideUnsigned(gameport_clkmax, 100);
            }
        }
        retval = gameport_joyflag;
        if (Long.compareUnsigned(clockdiff, gameport_threshold_x & 0xffffffffL) >= 0) {
            gameport_joyflag = gameport_joyflag & ~0x01;
        }
        if (Long.compareUnsigned(clockdiff, gameport_threshold_y & 0xffffffffL) >= 0) {
            gameport_joyflag = gameport_joyflag & ~0x02;
        }
        return retval;
    }

    public static void opl3gen_getpcm(int opl3, int pcm, int count) {
        final int fp = enter(16);
        int i = 0;
        final int buf = fp + 0;
        int outbuf = pcm;
        int oplfm_volume = 0;
        int midivolL = ld32(Fmboard.g_sb16 + SB16.mixregexp + 208);
        int midivolR = ld32(Fmboard.g_sb16 + SB16.mixregexp + 212);
        int volL = 0;
        int volR = 0;
        oplfm_volume = ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100;
        st32(buf, oplfm_s1ls);
        st32(buf + 4, oplfm_s1rs);
        st32(buf + 8, oplfm_s2ls);
        st32(buf + 12, oplfm_s2rs);
        // PCMサウンドバッファに送る
        volL = oplfm_volume * midivolL * 2;
        volR = oplfm_volume * midivolR * 2;
        while (count != 0) {
            int cc = Integer.compareUnsigned(count, 4096) < 0 ? count : 4096;
            Np2interop.YMF262UpdateOne(opl3, buf, cc);
            for (i = 0; Integer.compareUnsigned(i, cc) < 0; i++) {
                st32(outbuf, ld32(outbuf) + (lds16(oplfm_s1ls + i * 2) * volL / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 192) / 255 >> 6));
                st32(outbuf + 4, ld32(outbuf + 4) + (lds16(oplfm_s1rs + i * 2) * volR / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 196) / 255 >> 6));
                outbuf += 8;
            }
            count -= cc;
        }
        leave(fp + 16);
    }

    public static void opl3gen_getpcm_dummy(int opl3, int pcm, int count) {
        final int fp = enter(16);
        int i = 0;
        final int buf = fp + 0;
        int s1l = 0;
        int s1r = 0;
        int s2l = 0;
        int s2r = 0;
        st32(buf, oplfm_s1ls);
        st32(buf + 4, oplfm_s1rs);
        st32(buf + 8, oplfm_s2ls);
        st32(buf + 12, oplfm_s2rs);
        while (count != 0) {
            int cc = Integer.compareUnsigned(count, 4096) < 0 ? count : 4096;
            Np2interop.YMF262UpdateOne(opl3, buf, cc);
            count -= cc;
        }
        leave(fp + 16);
    }

    public static void boardsb16_reset(int pConfig) {
        final int fp = enter(3392);
        final int olddsp = fp + 0;
        if (ld32(Fmboard.g_mame_opl3 + 4) != 0) {
            if (samplerate != ld32(Sound.soundcfg + SOUNDCFG.rate)) {
                Np2interop.YMF262Shutdown(ld32(Fmboard.g_mame_opl3 + 4));
                st32(Fmboard.g_mame_opl3 + 4, Np2interop.YMF262Init(14400000, ld32(Sound.soundcfg + SOUNDCFG.rate)));
                samplerate = ld32(Sound.soundcfg + SOUNDCFG.rate);
            } else {
                Np2interop.YMF262ResetChip(ld32(Fmboard.g_mame_opl3 + 4), samplerate);
            }
        }
        copy(olddsp, Fmboard.g_sb16 + SB16.dsp_info, DSP_INFO.SIZEOF);
        // dsp_infoだけ初期化しない
        Libc.memset(Fmboard.g_sb16, 0, SB16.SIZEOF);
        copy(Fmboard.g_sb16 + SB16.dsp_info, olddsp, DSP_INFO.SIZEOF);
        // ボードデフォルト IO:D2 DMA:3 IRQ:5(INT1)
        st16(Fmboard.g_sb16 + SB16.base, ldu8(Pccore.np2cfg + NP2CFG.sndsb16io));
        // 0xd2;
        st8(Fmboard.g_sb16 + SB16.dmachnum, ldu8(Pccore.np2cfg + NP2CFG.sndsb16dma));
        // 0x3;
        st8(Fmboard.g_sb16 + SB16.dmairq, ldu8(Pccore.np2cfg + NP2CFG.sndsb16irq));
        // 0x5;
        Ct1745io.ct1745io_reset();
        Ct1741io.ct1741io_reset();
        forceopl3mode = 0;
        seqpos = 0;
        leave(fp + 3392);
    }

    public static void boardsb16_bind() {
        Opl3.opl3_reset(Fmboard.g_opl3 + 1 * OPL3.SIZEOF, Opl3_h.OPL3_HAS_OPL3L | Opl3_h.OPL3_HAS_OPL3);
        Ct1745io.ct1745io_bind();
        Ct1741io.ct1741io_bind();
        Iocore.iocore_attachout(0x2000 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2000);
        // FM Music Register Address Port
        Iocore.iocore_attachout(0x2100 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2100);
        // FM Music Data Port
        Iocore.iocore_attachout(0x2200 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2200);
        // Advanced FM Music Register Address Port
        Iocore.iocore_attachout(0x2300 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2300);
        // Advanced FM Music Data Port
        Iocore.iocore_attachout(0x2800 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2800);
        // FM Music Register Port
        Iocore.iocore_attachout(0x2900 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2900);
        // FM Music Data Port
        Iocore.iocore_attachinp(0x2000 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2000);
        // FM Music Status Port
        Iocore.iocore_attachinp(0x2200 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2200);
        // Advanced FM Music Status Port
        Iocore.iocore_attachinp(0x2800 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2800);
        // FM Music Status Port
        Iocore.iocore_attachout(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_o4d2);
        // GAME Port
        Iocore.iocore_attachout(0x0500 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_o4d2);
        // GAME Port
        Iocore.iocore_attachout(0x0600 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_o4d2);
        // GAME Port
        Iocore.iocore_attachout(0x0700 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_o4d2);
        // GAME Port
        Iocore.iocore_attachinp(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_i4d2);
        // GAME Port
        Iocore.iocore_attachinp(0x0500 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_i4d2);
        // GAME Port
        Iocore.iocore_attachinp(0x0600 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_i4d2);
        // GAME Port
        Iocore.iocore_attachinp(0x0700 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_i4d2);
        // GAME Port
        // GAME Port
        // GAME Port
        // GAME Port
        // GAME Port
        // GAME Port
        // GAME Port
        // GAME Port
        // GAME Port
        Iocore.iocore_attachout(0x8000 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o8000);
        // MIDI Port
        // iocore_attachout(0x8001 + g_sb16.base, sb16_o8100);	/* MIDI Port 暫定 * /
        Iocore.iocore_attachout(0x8100 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o8100);
        // MIDI Port
        Iocore.iocore_attachinp(0x8000 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i8000);
        // MIDI Port
        // iocore_attachinp(0x8001 + g_sb16.base, sb16_i8100);	/* MIDI Port 暫定 * /
        Iocore.iocore_attachinp(0x8100 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i8100);
        // MIDI Port
        Iocore.iocore_attachout(0xC800 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2000);
        // FM Music Register Address Port
        Iocore.iocore_attachinp(0xC800 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2000);
        // FM Music Status Port
        Iocore.iocore_attachout(0xC900 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2100);
        // FM Music Data Port
        Iocore.iocore_attachout(0xCA00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2200);
        // Advanced FM Music Register Address Port
        Iocore.iocore_attachinp(0xCA00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2200);
        // Advanced FM Music Status Port
        Iocore.iocore_attachout(0xCB00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2300);
        // Advanced FM Music Data Port
        // PC/AT互換機テスト
        if (ldu8(Pccore.np2cfg + NP2CFG.sndsb16at) != 0) {
            Iocore.iocore_attachout(0x388, fp_sb16_o2000);
            // FM Music Register Address Port
            Iocore.iocore_attachinp(0x388, fp_sb16_i2000);
            // FM Music Status Port
            Iocore.iocore_attachout(0x389, fp_sb16_o2100);
            // FM Music Data Port
            Iocore.iocore_attachout(0x38a, fp_sb16_o2200);
            // Advanced FM Music Register Address Port
            Iocore.iocore_attachinp(0x38a, fp_sb16_i2200);
            // Advanced FM Music Status Port
            Iocore.iocore_attachout(0x38b, fp_sb16_o2300);
        }
        if (ld32(Fmboard.g_mame_opl3 + 4) == 0) {
            st32(Fmboard.g_mame_opl3 + 4, Np2interop.YMF262Init(14400000, ld32(Pccore.np2cfg + NP2CFG.samplingrate)));
            samplerate = ld32(Pccore.np2cfg + NP2CFG.samplingrate);
        }
        // ゲームポート割り当て 4d2h
        if (ldu8(Pccore.np2cfg + NP2CFG.gameport) != 0) {
            Iocore.iocore_attachout(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_o4d2);
            Iocore.iocore_attachinp(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base), fp_gameport_i4d2);
        }
        if (ld32(Fmboard.g_mame_opl3 + 4) == 0) {
            st32(Fmboard.g_mame_opl3 + 4, Np2interop.YMF262Init(14400000, ld32(Pccore.np2cfg + NP2CFG.samplingrate)));
            samplerate = ld32(Pccore.np2cfg + NP2CFG.samplingrate);
        }
        Opl3.opl3_bind(Fmboard.g_opl3 + 1 * OPL3.SIZEOF);
        // MAME使用の場合Key Display用
        if (ld32(Fmboard.g_opl3 + 1 * OPL3.SIZEOF + OPL3.userdata) != 0) {
            // 外部音源を使用する場合 ダミー登録
            Sound.sound_streamregist(ld32(Fmboard.g_mame_opl3 + 4), fp_opl3gen_getpcm_dummy);
        } else {
            // 外部音源を使用しない場合 PCM登録
            Sound.sound_streamregist(ld32(Fmboard.g_mame_opl3 + 4), fp_opl3gen_getpcm);
        }
    }

    public static void boardsb16_unbind() {
        Ct1745io.ct1745io_unbind();
        Ct1741io.ct1741io_unbind();
        Iocore.iocore_detachout(0x2000 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Register Address Port
        Iocore.iocore_detachout(0x2100 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Data Port
        Iocore.iocore_detachout(0x2200 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Advanced FM Music Register Address Port
        Iocore.iocore_detachout(0x2300 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Advanced FM Music Data Port
        Iocore.iocore_detachout(0x2800 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Register Port
        Iocore.iocore_detachout(0x2900 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Data Port
        Iocore.iocore_detachinp(0x2000 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Status Port
        Iocore.iocore_detachinp(0x2200 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Advanced FM Music Status Port
        Iocore.iocore_detachinp(0x2800 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Status Port
        Iocore.iocore_detachout(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachout(0x0500 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachout(0x0600 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachout(0x0700 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachinp(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachinp(0x0500 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachinp(0x0600 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachinp(0x0700 + ldu16(Fmboard.g_sb16 + SB16.base));
        // GAME Port
        Iocore.iocore_detachout(0x8000 + ldu16(Fmboard.g_sb16 + SB16.base));
        // MIDI Port
        // iocore_detachout(0x8001 + g_sb16.base);	/* MIDI Port 暫定 * /
        Iocore.iocore_detachout(0x8100 + ldu16(Fmboard.g_sb16 + SB16.base));
        // MIDI Port
        Iocore.iocore_detachinp(0x8000 + ldu16(Fmboard.g_sb16 + SB16.base));
        // MIDI Port
        // iocore_detachinp(0x8001 + g_sb16.base);	/* MIDI Port 暫定 * /
        Iocore.iocore_detachinp(0x8100 + ldu16(Fmboard.g_sb16 + SB16.base));
        // MIDI Port
        Iocore.iocore_detachout(0xC800 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Register Address Port
        Iocore.iocore_detachinp(0xC800 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Status Port
        Iocore.iocore_detachout(0xC900 + ldu16(Fmboard.g_sb16 + SB16.base));
        // FM Music Data Port
        Iocore.iocore_detachout(0xCA00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Advanced FM Music Register Address Port
        Iocore.iocore_detachinp(0xCA00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Advanced FM Music Status Port
        Iocore.iocore_detachout(0xCB00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Advanced FM Music Data Port
        // PC/AT互換機テスト
        if (ldu8(Pccore.np2cfg + NP2CFG.sndsb16at) != 0) {
            Iocore.iocore_detachout(0x388);
            // FM Music Register Address Port
            Iocore.iocore_detachinp(0x388);
            // FM Music Status Port
            Iocore.iocore_detachout(0x389);
            // FM Music Data Port
            Iocore.iocore_detachout(0x38a);
            // Advanced FM Music Register Address Port
            Iocore.iocore_detachinp(0x38a);
            // Advanced FM Music Status Port
            Iocore.iocore_detachout(0x38b);
        }
        // ゲームポート割り当て 4d2h
        if (ldu8(Pccore.np2cfg + NP2CFG.gameport) != 0) {
            Iocore.iocore_detachout(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base));
            Iocore.iocore_detachinp(0x0400 + ldu16(Fmboard.g_sb16 + SB16.base));
        }
    }

    public static void boardsb16_finalize() {
        if (ld32(Fmboard.g_mame_opl3 + 4) != 0) {
            Np2interop.YMF262Shutdown(ld32(Fmboard.g_mame_opl3 + 4));
            st32(Fmboard.g_mame_opl3 + 4, 0);
        }
    }
}
