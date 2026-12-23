// ported from np2kai: cbus/cs4231io.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.sound.Cs4231c;
import vavi.apps.np2kai2.sound.Cs4231g;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.CS4231REG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._DMACH_anon_2;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cs4231io.c
 */
@SuppressWarnings("unused")
public final class Cs4231io {

    private Cs4231io() {}

    public static final int cs4231dma = alloc(8, 4);
    public static final int cs4231irq = alloc(8, 4);
    public static int sa3_control;
    public static final int sa3data = alloc(256, 4);
    public static int f4a_control;
    public static final int f4bdata = alloc(256, 4);
    public static int acicounter;

    public static final int fp_csctrl_i480 = fn((Fn.I_I) Cs4231io::csctrl_i480);
    public static final int fp_csctrl_i481 = fn((Fn.I_I) Cs4231io::csctrl_i481);
    public static final int fp_csctrl_iac6d = fn((Fn.I_I) Cs4231io::csctrl_iac6d);
    public static final int fp_csctrl_iac6e = fn((Fn.I_I) Cs4231io::csctrl_iac6e);
    public static final int fp_csctrl_ic24 = fn((Fn.I_I) Cs4231io::csctrl_ic24);
    public static final int fp_csctrl_ic2b = fn((Fn.I_I) Cs4231io::csctrl_ic2b);
    public static final int fp_csctrl_ic2d = fn((Fn.I_I) Cs4231io::csctrl_ic2d);
    public static final int fp_csctrl_o480 = fn((Fn.V_II) Cs4231io::csctrl_o480);
    public static final int fp_csctrl_oc24 = fn((Fn.V_II) Cs4231io::csctrl_oc24);
    public static final int fp_csctrl_oc2b = fn((Fn.V_II) Cs4231io::csctrl_oc2b);
    public static final int fp_csctrl_oc2d = fn((Fn.V_II) Cs4231io::csctrl_oc2d);

    /** initial values of the static data */
    public static void init_() {
        init8(cs4231dma, 0xff, 0x00, 0x01, 0x03, 0xff, 0x00, 0x01, 0x03);
        init8(cs4231irq, 0xff, 0x03, 0x06, 0x0a, 0x0c, 0xff, 0xff, 0xff);
    }

    public static void csctrl_oc24(int port, int dat) {
        st8(Fmboard.cs4231 + _CS4231.portctrl, dat);
    }

    public static void csctrl_oc2b(int port, int dat) {
        int num = 0;
        if ((ldu8(Fmboard.cs4231 + _CS4231.portctrl) & 0x60) == 0x60) {
            num = ldu8(Fmboard.cs4231 + _CS4231.portctrl) & 0xf;
            st16(Fmboard.cs4231 + _CS4231.port + num * 2, ldu16(Fmboard.cs4231 + _CS4231.port + num * 2) & 0xff00);
            st16(Fmboard.cs4231 + _CS4231.port + num * 2, ldu16(Fmboard.cs4231 + _CS4231.port + num * 2) | dat);
        }
    }

    public static void csctrl_oc2d(int port, int dat) {
        int num = 0;
        if ((ldu8(Fmboard.cs4231 + _CS4231.portctrl) & 0x60) == 0x60) {
            num = ldu8(Fmboard.cs4231 + _CS4231.portctrl) & 0xf;
            st16(Fmboard.cs4231 + _CS4231.port + num * 2, ldu16(Fmboard.cs4231 + _CS4231.port + num * 2) & 0x00ff);
            st16(Fmboard.cs4231 + _CS4231.port + num * 2, ldu16(Fmboard.cs4231 + _CS4231.port + num * 2) | dat << 8);
        }
    }

    public static int csctrl_ic24(int port) {
        return 0xe0 | ldu8(Fmboard.cs4231 + _CS4231.portctrl);
    }

    public static int csctrl_ic2b(int port) {
        int num = 0;
        num = ldu8(Fmboard.cs4231 + _CS4231.portctrl) & 0xf;
        return ldu16(Fmboard.cs4231 + _CS4231.port + num * 2) & 0xff;
    }

    public static int csctrl_ic2d(int port) {
        int num = 0;
        num = ldu8(Fmboard.cs4231 + _CS4231.portctrl) & 0xf;
        return ldu16(Fmboard.cs4231 + _CS4231.port + num * 2) >> 8;
    }

    public static void csctrl_o480(int port, int dat) {
        sa3_control = dat;
    }

    public static int csctrl_i480(int port) {
        return sa3_control;
    }

    public static void csctrl_o481(int port, int dat) {
        st8(sa3data + sa3_control, dat);
    }

    public static int csctrl_i481(int port) {
        return ldu8(sa3data + sa3_control);
    }

    public static void csctrl_of4a(int port, int dat) {
        f4a_control = dat;
    }

    public static int csctrl_if4a(int port) {
        return f4a_control;
    }

    public static void csctrl_of4b(int port, int dat) {
        st8(f4bdata + f4a_control, dat);
    }

    public static int csctrl_if4b(int port) {
        return ldu8(f4bdata + f4a_control);
    }

    public static int csctrl_iac6d(int port) {
        return 0x54;
    }

    public static int csctrl_iac6e(int port) {
        return 0;
    }

    public static int srnf_i51ee(int port) {
        return 0x02;
    }

    public static int srnf_i51ef(int port) {
        return 0xc2;
    }

    public static int srnf_i56ef(int port) {
        return 0x9f;
    }

    public static int srnf_i57ef(int port) {
        return 0xc0;
    }

    public static int srnf_i59ef(int port) {
        return 0x3;
    }

    public static int srnf_i5bef(int port) {
        return 0x0e;
    }

    public static int ifab(int port) {
        return 0;
    }

    public static void cs4231io_reset_ex(int sndirq, int snddma, int soundid_port, int midi_port, int chipid) {
        st8(Fmboard.cs4231 + _CS4231.enable, 1);
        // [cs4231.adrsの書き方]
        // bit
        // 7	未使用
        // R/W	6	不明
        // R/W	5-3	PCM音源割り込みアドレス
        // 000b= サウンド機能を使用しない
        // 001b= INT 0
        // 010b= INT 1
        // 011b= INT 41
        // 100b= INT 5
        // R/W	2-0	DMAチャネル設定
        // 000b= DMAを使用しない
        // 001b= DMA #0
        // 010b= DMA #1 (PC-9821Npを除く)
        // 011b= DMA #3
        // 100b〜101b= 未定義
        // 111b= DMAを使用しない
        st8(Fmboard.cs4231 + _CS4231.adrs, 0);
        switch (sndirq) {
        case 3:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x1 << 3);
            break;
        case 5:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x2 << 3);
            break;
        case 10:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x3 << 3);
            break;
        case 12:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x4 << 3);
            break;
        default:
            break;
        }
        switch (snddma) {
        case 0:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x1);
            break;
        case 1:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x2);
            break;
        case 3:
            st8(Fmboard.cs4231 + _CS4231.adrs, ldu8(Fmboard.cs4231 + _CS4231.adrs) | 0x3);
            break;
        default:
            break;
        }
        st8(Fmboard.cs4231 + _CS4231.dmairq, ldu8(cs4231irq + (ldu8(Fmboard.cs4231 + _CS4231.adrs) >> 3 & 7)));
        // IRQをセット
        st8(Fmboard.cs4231 + _CS4231.dmach, ldu8(cs4231dma + (ldu8(Fmboard.cs4231 + _CS4231.adrs) & 7)));
        // DMAチャネルをセット
        st16(Fmboard.cs4231 + _CS4231.port, 0x0f40);
        // WSS BASE I/O port
        st16(Fmboard.cs4231 + _CS4231.port + 2, soundid_port);
        // Sound ID I/O port
        st16(Fmboard.cs4231 + _CS4231.port + 4, 0x0f48);
        // WSS FIFO port
        st16(Fmboard.cs4231 + _CS4231.port + 8, ldu16(Pccore.np2cfg + NP2CFG.snd118io));
        // OPN port
        st16(Fmboard.cs4231 + _CS4231.port + 10, 0x0f4a);
        // canbe mixer i/o port?
        st16(Fmboard.cs4231 + _CS4231.port + 12, 0x548e);
        // YMF-701/715?
        st16(Fmboard.cs4231 + _CS4231.port + 16, 0x1480);
        // Joystick
        st16(Fmboard.cs4231 + _CS4231.port + 18, 0x1488);
        // OPL3
        st16(Fmboard.cs4231 + _CS4231.port + 20, midi_port);
        // MPU-401
        st16(Fmboard.cs4231 + _CS4231.port + 22, 0x0480);
        // 9801-118 control?
        st16(Fmboard.cs4231 + _CS4231.port + 28, 0x148e);
        // 9801-118 config
        st16(Fmboard.cs4231 + _CS4231.port + 30, 0xa460);
        // 空いてるのでこっちを利用
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.aux1_l, 0x88);
        // 2
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.aux1_r, 0x88);
        // 3
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.aux2_l, 0x88);
        // 4
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.aux2_r, 0x88);
        // 5
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface, 0x08);
        // 9
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.mode_id, 0xca);
        // c from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurefunc, 0x80);
        // 10 from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.line_l, 0x88);
        // 12
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.line_r, 0x88);
        // 13
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.reserved1, 0x80);
        // 16 from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.reserved2, 0x80);
        // 17 from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.chipid, chipid);
        // Chip ID
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.monoinput, 0xc0);
        // 1a from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.reserved3, 0x80);
        // 1b from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.reserved4, 0x80);
        // 1d from PC-9821Nr166
        st8(Fmboard.cs4231 + _CS4231.intflag, 0xcc);
        st8(sa3data + 7, 7);
        st8(sa3data + 8, 7);
        switch (ldu8(Fmboard.cs4231 + _CS4231.dmairq)) {
        case 0x0c:
            st8(f4bdata + 1, 0);
            break;
        case 0x0a:
            st8(f4bdata + 1, 0x02);
            break;
        case 0x03:
            st8(f4bdata + 1, 0x03);
            break;
        case 0x05:
            st8(f4bdata + 1, 0x08);
            break;
        }
    }

    public static void cs4231io_reset() {
        final int fp = enter(16);
        int sndirq = 0;
        int snddma = 0;
        int soundid_port = 0;
        int chipid = 0;
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
            sndirq = ldu8(Pccore.np2cfg + NP2CFG.sndwssirq);
            snddma = ldu8(Pccore.np2cfg + NP2CFG.sndwssdma);
        } else if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            final int irq86table = fp + 0;
            init8(irq86table, 0x03, 0x0d, 0x0a, 0x0c);
            int nIrq86 = ldu8(Pccore.np2cfg + NP2CFG.snd86opt) & 0x10 | (ldu8(Pccore.np2cfg + NP2CFG.snd86opt) & 0x4) << 5 | (ldu8(Pccore.np2cfg + NP2CFG.snd86opt) & 0x8) << 3;
            int irq86 = ldu8(irq86table + (nIrq86 >> 6));
            sndirq = ldu8(Pccore.np2cfg + NP2CFG.snd118irqp);
            snddma = ldu8(Pccore.np2cfg + NP2CFG.snd118dma);
            if (sndirq == irq86) {
                sndirq = irq86 != 3 ? 3 : 12;
            }
        } else {
            sndirq = ldu8(Pccore.np2cfg + NP2CFG.snd118irqp);
            snddma = ldu8(Pccore.np2cfg + NP2CFG.snd118dma);
        }
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            soundid_port = 0xb460;
        } else {
            soundid_port = 0xa460;
        }
        chipid = ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_118_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16 ? 0xa2 : 0x80;
        cs4231io_reset_ex(sndirq, snddma, soundid_port, 0x148c, chipid);
        leave(fp + 16);
    }

    public static void cs4231io_bind_ex(int flags) {
        Sound.sound_streamregist(Fmboard.cs4231, Cs4231g.fp_cs4231_getpcm);
        // CS4231用 オーディオ再生ストリーム
        if ((flags & 0x01) != 0) {
            Iocore.iocore_attachout(0xc24, fp_csctrl_oc24);
            Iocore.iocore_attachout(0xc2b, fp_csctrl_oc2b);
            Iocore.iocore_attachout(0xc2d, fp_csctrl_oc2d);
            Iocore.iocore_attachinp(0xc24, fp_csctrl_ic24);
            Iocore.iocore_attachinp(0xc2b, fp_csctrl_ic2b);
            Iocore.iocore_attachinp(0xc2d, fp_csctrl_ic2d);
        }
        if (ldu8(Fmboard.cs4231 + _CS4231.dmach) != 0xff) {
            Dmac.dmac_attach(Dmac_h.DMADEV_CS4231, ldu8(Fmboard.cs4231 + _CS4231.dmach));
        }
        if ((flags & 0x02) != 0) {
            Iocore.iocore_attachout(0x480, fp_csctrl_o480);
            Iocore.iocore_attachinp(0x480, fp_csctrl_i480);
            Iocore.iocore_attachinp(0x481, fp_csctrl_i481);
            Iocore.iocore_attachinp(0xac6d, fp_csctrl_iac6d);
            Iocore.iocore_attachinp(0xac6e, fp_csctrl_iac6e);
        }
    }

    public static void cs4231io_unbind_ex(int flags) {
        if ((flags & 0x01) != 0) {
            Iocore.iocore_detachout(0xc24);
            Iocore.iocore_detachout(0xc2b);
            Iocore.iocore_detachout(0xc2d);
            Iocore.iocore_detachinp(0xc24);
            Iocore.iocore_detachinp(0xc2b);
            Iocore.iocore_detachinp(0xc2d);
        }
        if (ldu8(Fmboard.cs4231 + _CS4231.dmach) != 0xff) {
            Dmac.dmac_detach(Dmac_h.DMADEV_CS4231);
        }
        if ((flags & 0x02) != 0) {
            Iocore.iocore_detachout(0x480);
            Iocore.iocore_detachinp(0x480);
            Iocore.iocore_detachinp(0x481);
            Iocore.iocore_detachinp(0xac6d);
            Iocore.iocore_detachinp(0xac6e);
        }
    }

    public static int cs4231io_default_bind_flags() {
        int flags = 0x01;
        if (!(ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16)) {
            flags |= 0x02;
        }
        return flags;
    }

    public static void cs4231io_bind() {
        cs4231io_bind_ex(cs4231io_default_bind_flags());
    }

    public static void cs4231io_unbind() {
        cs4231io_unbind_ex(cs4231io_default_bind_flags());
    }

    /**
     * CS4231 I/O WRITE
     */
    public static void cs4231io0_w8(int port, int value) {
        switch (port - ldu16(Fmboard.cs4231 + _CS4231.port)) {
        case 0x00:
            st8(Fmboard.cs4231 + _CS4231.adrs, value = value & ~0x40);
            st8(Fmboard.cs4231 + _CS4231.dmairq, ldu8(cs4231irq + (value >> 3 & 7)));
            st8(Fmboard.cs4231 + _CS4231.dmach, ldu8(cs4231dma + (value & 7)));
            Dmac.dmac_detach(Dmac_h.DMADEV_CS4231);
            if (ldu8(Fmboard.cs4231 + _CS4231.dmach) != 0xff) {
                if ((ldu8(Fmboard.cs4231 + _CS4231.adrs) >> 2 & 1) != 0) {
                    if (ldu8(Fmboard.cs4231 + _CS4231.dmach) == 0) {
                        Dmac.dmac_attach(Dmac_h.DMADEV_NONE, 1);
                    } else {
                        Dmac.dmac_attach(Dmac_h.DMADEV_NONE, 0);
                    }
                }
                Dmac.dmac_attach(Dmac_h.DMADEV_CS4231, ldu8(Fmboard.cs4231 + _CS4231.dmach));
                // CS4231のDMAチャネルを割り当て
                // DMA読み取り位置を戻す
                {
                    int dmach = Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.cs4231 + _CS4231.dmach) * _DMACH.SIZEOF;
                    st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, ld32(dmach + _DMACH.startaddr));
                }
            }
            break;
        case 0x04:
            if ((ldu8(Fmboard.cs4231 + _CS4231.index) & 1 << 6) == 0 && (value & 1 << 6) != 0 && (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface) & (1 << 3 | 1 << 4)) != 0) {
                acicounter = 1;
            }
            if ((ldu8(Fmboard.cs4231 + _CS4231.index) & 1 << 6) == 0) {
                st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | (1 << 1 | 1 << 5));
            }
            st8(Fmboard.cs4231 + _CS4231.index, value & ~(1 << 7 | 1 << 5));
            break;
        case 0x05:
            Cs4231c.cs4231_control(ldu8(Fmboard.cs4231 + _CS4231.index) & 0x1f, value);
            // cs4231c.c内で処理
            break;
        case 0x06:
            if ((ldu8(Fmboard.cs4231 + _CS4231.intflag) & 1 << 0) != 0) {
                Pic.pic_resetirq(ldu8(Fmboard.cs4231 + _CS4231.dmairq));
            }
            st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) & ~(1 << 0));
            st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus, ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus) & ~(1 << 4 | 1 << 6 | 1 << 5));
            break;
        case 0x07:
            Cs4231c.cs4231_datasend(value);
            break;
        }
    }

    /**
     * CS4231 I/O READ
     */
    public static int cs4231io0_r8(int port) {
        switch (port - ldu16(Fmboard.cs4231 + _CS4231.port)) {
        case 0x00:
            return ldu8(Fmboard.cs4231 + _CS4231.adrs);
        case 0x03:
            return 0x04;
            // return(0x05);//PC-9821Nr
        case 0x04:
            return ldu8(Fmboard.cs4231 + _CS4231.index) & ~(1 << 7 | 1 << 5 | 1 << 6);
        case 0x05:
            {
                switch (ldu8(Fmboard.cs4231 + _CS4231.index) & 0x1f) {
                case 0x0b:
                    if (acicounter != 0) {
                        acicounter -= 1;
                        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.errorstatus, ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.errorstatus) | 1 << 5);
                    } else {
                        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.errorstatus, ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.errorstatus) & ~(1 << 5));
                    }
                    break;
                case 0x0d:
                    return 0;
                default:
                    break;
                }
                return ldu8(Fmboard.cs4231 + _CS4231.reg + (ldu8(Fmboard.cs4231 + _CS4231.index) & 0x1f));
            }
        case 0x06:
            if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.errorstatus) & 1 << 6) != 0) {
                st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | 1 << 4);
            }
            return ldu8(Fmboard.cs4231 + _CS4231.intflag);
        case 0x07:
            return 0x80;
        }
        return 0;
    }

    /**
     * canbe mixer i/o port? WRITE
     */
    public static void cs4231io5_w8(int port, int value) {
        switch (port - ldu16(Fmboard.cs4231 + _CS4231.port + 10)) {
        case 0x00:
            st8(Fmboard.cs4231 + _CS4231.extindex, value);
            break;
        case 0x01:
            switch (ldu8(Fmboard.cs4231 + _CS4231.extindex)) {
            case 0x02:
            case 0x03:
            case 0x30:
            case 0x31:
            case 0x32:
            case 0x33:
            case 0x34:
            case 0x35:
            case 0x36:
                st8(Fmboard.cs4231 + _CS4231.devvolume + ldu8(Fmboard.cs4231 + _CS4231.extindex), value);
            }
            break;
        }
    }

    /**
     * canbe mixer i/o port? READ
     */
    public static int cs4231io5_r8(int port) {
        switch (port - ldu16(Fmboard.cs4231 + _CS4231.port + 10)) {
        case 0x00:
            return ldu8(Fmboard.cs4231 + _CS4231.extindex);
        case 0x01:
            switch (ldu8(Fmboard.cs4231 + _CS4231.extindex)) {
            case 1:
                return 0;
                // means opna int5 ???
            case 0x02:
            case 0x03:
            case 0x30:
            case 0x31:
            case 0x32:
            case 0x33:
            case 0x34:
            case 0x35:
            case 0x36:
                return ldu8(Fmboard.cs4231 + _CS4231.devvolume + ldu8(Fmboard.cs4231 + _CS4231.extindex));
            }
            break;
        }
        return 0xff;
    }
}
