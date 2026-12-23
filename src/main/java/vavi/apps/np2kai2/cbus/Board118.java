// ported from np2kai: cbus/board118.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.instructions.System_inst;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opl3;
import vavi.apps.np2kai2.sound.Opl3_h;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.sound.mamebsd.Np2interop;
import vavi.apps.np2kai2.struct.CS4231REG;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPL3;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.OPNCH;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._OPNGEN;
import vavi.apps.np2kai2.struct.tagOpl3State;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * board118.c
 */
@SuppressWarnings("unused")
public final class Board118 {

    private Board118() {}

    public static int opna_idx = 0;
    public static int a460_soundid = 0x80;
    public static int samplerate;
    /**
     * ********* SRN-F I/O
     */
    public static int srnf;
    /**
     * ********* YMF-701/715 I/O ?
     */
    public static int ymf701;
    public static long gameport_tsc;
    public static int gameport_joyflag_base = 0x00;
    public static int gameport_joyflag = 0x00;
    public static int gameport_clkmax;
    public static int gameport_threshold_x = 0;
    public static int gameport_threshold_y = 0;
    public static int opl_data;
    /**
     * ********* PC-9801-118 config I/O ?
     */
    public static int sound118 = 0x05;
    public static int control118;
    public static int oplfm_softvolume_L = 0;
    public static int oplfm_softvolume_R = 0;
    public static int oplfm_softvolumereg_L = 0xff;
    public static int oplfm_softvolumereg_R = 0xff;
    public static final int oplfm_s1ls = alloc(8192, 4);
    public static final int oplfm_s1rs = alloc(8192, 4);
    public static final int oplfm_s2ls = alloc(8192, 4);
    public static final int oplfm_s2rs = alloc(8192, 4);
    public static final int ymf_o = alloc(16, 4);
    public static final int ymf_i = alloc(16, 4);

    public static final int fp_csctrl_i148e = fn((Fn.I_I) Board118::csctrl_i148e);
    public static final int fp_csctrl_i148f = fn((Fn.I_I) Board118::csctrl_i148f);
    public static final int fp_csctrl_i486 = fn((Fn.I_I) Board118::csctrl_i486);
    public static final int fp_csctrl_o148e = fn((Fn.V_II) Board118::csctrl_o148e);
    public static final int fp_csctrl_o148f = fn((Fn.V_II) Board118::csctrl_o148f);
    public static final int fp_extendchannel = fn((Fn.V_I) Board118::extendchannel);
    public static final int fp_gameport_i1480 = fn((Fn.I_I) Board118::gameport_i1480);
    public static final int fp_gameport_o1480 = fn((Fn.V_II) Board118::gameport_o1480);
    public static final int fp_opl3gen_getpcm2 = fn((Fn.V_III) Board118::opl3gen_getpcm2);
    public static final int fp_opl3gen_getpcm2_dummy = fn((Fn.V_III) Board118::opl3gen_getpcm2_dummy);
    public static final int fp_sb16_i20d2 = fn((Fn.I_I) Board118::sb16_i20d2);
    public static final int fp_sb16_i22d2 = fn((Fn.I_I) Board118::sb16_i22d2);
    public static final int fp_sb16_o20d2 = fn((Fn.V_II) Board118::sb16_o20d2);
    public static final int fp_sb16_o21d2 = fn((Fn.V_II) Board118::sb16_o21d2);
    public static final int fp_sb16_o22d2 = fn((Fn.V_II) Board118::sb16_o22d2);
    public static final int fp_sb16_o23d2 = fn((Fn.V_II) Board118::sb16_o23d2);
    public static final int fp_wss_i548e = fn((Fn.I_I) Board118::wss_i548e);
    public static final int fp_wss_i548f = fn((Fn.I_I) Board118::wss_i548f);
    public static final int fp_wss_i881e = fn((Fn.I_I) Board118::wss_i881e);
    public static final int fp_wss_o548e = fn((Fn.V_II) Board118::wss_o548e);
    public static final int fp_ymf_i188 = fn((Fn.I_I) Board118::ymf_i188);
    public static final int fp_ymf_i18a = fn((Fn.I_I) Board118::ymf_i18a);
    public static final int fp_ymf_i18c = fn((Fn.I_I) Board118::ymf_i18c);
    public static final int fp_ymf_ia460 = fn((Fn.I_I) Board118::ymf_ia460);
    public static final int fp_ymf_o188 = fn((Fn.V_II) Board118::ymf_o188);
    public static final int fp_ymf_o18a = fn((Fn.V_II) Board118::ymf_o18a);
    public static final int fp_ymf_o18c = fn((Fn.V_II) Board118::ymf_o18c);
    public static final int fp_ymf_o18e = fn((Fn.V_II) Board118::ymf_o18e);
    public static final int fp_ymf_oa460 = fn((Fn.V_II) Board118::ymf_oa460);

    static final int s_0 = cstr("118");

    /** initial values of the static data */
    public static void init_() {
        init32(ymf_o, fp_ymf_o188, fp_ymf_o18a, fp_ymf_o18c, fp_ymf_o18e);
        init32(ymf_i, fp_ymf_i188, fp_ymf_i18a, fp_ymf_i18c);
    }

    /**
     * S98 v3 device layout for PC-9801-118 combinations.
     * 118:             OPNA(0), 118 OPL3(1)
     * 86+118:          86 OPNA(0), 118 OPNA(1), 118 OPL3(2)
     * 118+SB16:        118 OPNA(0), 118 OPL3(1), SB16 OPL3(2)
     * 86+118+SB16:     86 OPNA(0), 118 OPNA(1), 118 OPL3(2), SB16 OPL3(3)
     */
    public static int board118_opna_s98module() {
        switch (ld32(Fmboard.g_nSoundID)) {
        case Pccore_h.SOUNDID_PC_9801_86_118:
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            return S98_h.NORMAL2608_2;
        }
        return -1;
    }

    public static int board118_opl3_s98module() {
        switch (ld32(Fmboard.g_nSoundID)) {
        case Pccore_h.SOUNDID_PC_9801_118:
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            return S98_h.NORMAL2608_2;
        case Pccore_h.SOUNDID_PC_9801_86_118:
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            return S98_h.NORMAL2608_3;
        }
        return -1;
    }

    public static void board118_opna_s98put(int bank, int addr, int dat) {
        int module = board118_opna_s98module();
        if (module >= 0) {
            S98.S98_put(module + bank & 0xff, addr, dat);
        }
    }

    public static void board118_opl3_s98put(int bank, int addr, int dat) {
        int module = board118_opl3_s98module();
        if (module >= 0) {
            S98.S98_put(module + bank & 0xff, addr, dat);
        }
    }

    public static void sb16_o20d2(int port, int dat) {
        st8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl, dat);
        // Key Display用
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3), 0, dat);
    }

    public static void sb16_o21d2(int port, int dat) {
        board118_opl3_s98put(0, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl), dat);
        Opl3.opl3_writeRegister(Fmboard.g_opl3, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl), dat);
        // Key Display用
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3), 1, dat);
    }

    public static void sb16_o22d2(int port, int dat) {
        st8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh, dat);
        // Key Display用
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3), 2, dat);
    }

    public static void sb16_o23d2(int port, int dat) {
        board118_opl3_s98put(1, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh), dat);
        Opl3.opl3_writeExtendedRegister(Fmboard.g_opl3, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh), dat);
        // Key Display用
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3), 3, dat);
    }

    public static void sb16_o28d2(int port, int dat) {
        // いわゆるPC/ATで言うところのAdlib互換ポート
        // UltimaUnderWorldではこちらを叩く
        port = dat;
        st8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl, dat);
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3), 0, dat);
    }

    public static void sb16_o29d2(int port, int dat) {
        port = dat;
        board118_opl3_s98put(0, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl), dat);
        Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3), 1, dat);
    }

    public static int sb16_i20d2(int port) {
        int ret = 0;
        ret = Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3), 0);
        // if(g_opl.reg[0x4] == 1) return 0x02;
        // if(g_opl.reg[0x4] == 1){
        // if ((cs4231.reg.pinctrl & IEN) && (cs4231.dmairq != 0xff)) {
        // if(cs4231.intflag & INt){
        // }
        // }
        // }
        return ret;
    }

    public static int sb16_i22d2(int port) {
        return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3), 1);
    }

    public static int sb16_i28d2(int port) {
        return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3), 0);
    }

    /**
     * ********* for OPNA
     */
    public static void ymf_o188(int port, int dat) {
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, 0);
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
    }

    public static void ymf_o18a(int port, int dat) {
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh) != 0) {
            return;
        }
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl) == 0x27) {
            // OPL3-LにCSMモードは無い
            dat = dat & ~0x80;
            st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.opngen + _OPNGEN.opnch + 2 * OPNCH.SIZEOF + OPNCH.extop, dat & 0xc0);
        }
        board118_opna_s98put(0, ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
        Opna.opna_writeRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void ymf_o18c(int port, int dat) {
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
            st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, 1);
            st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
        }
    }

    public static void ymf_o18e(int port, int dat) {
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend) == 0) {
            return;
        }
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh) != 1) {
            return;
        }
        board118_opna_s98put(1, ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
        Opna.opna_writeExtendedRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static int ymf_i188(int port) {
        int ret = 0;
        ret = ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.status);
        if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.pinctrl) & 1 << 1) != 0 && (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus) & (1 << 4 | 1 << 6 | 1 << 5)) != 0) {
            ret = ret | 0x02;
        }
        return ret;
    }

    public static int ymf_i18a(int port) {
        int nAddress = 0;
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh) == 0) {
            nAddress = ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl);
            if (nAddress == 0x0e) {
                return Fmboard.fmboard_getjoy(Fmboard.g_opna + opna_idx * OPNA.SIZEOF);
            } else if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
                return Opna.opna_readRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, nAddress);
            } else if (nAddress == 0xff) {
                return 1;
            }
        }
        return ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.data);
    }

    public static int ymf_i18c(int port) {
        if (ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend) != 0) {
            return ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.status) & 3;
        }
        return 0xff;
    }

    public static void extendchannel(int enable) {
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend, enable);
        if (enable != 0) {
            Opngenc.opngen_setcfg(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x007);
        } else {
            Opngenc.opngen_setcfg(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.opngen, 3, Opngen_h.OPN_MONORAL | 0x007);
            Rhythmc.rhythm_setreg(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.rhythm, 0x10, 0xff);
        }
    }

    public static void ymf_oa460(int port, int dat) {
        st8(Fmboard.cs4231 + _CS4231.extfunc, dat);
        extendchannel(dat & 1);
    }

    public static int ymf_ia460(int port) {
        return (a460_soundid | ldu8(Fmboard.cs4231 + _CS4231.extfunc) & 1) & 0xff;
    }

    public static void srnf_oa460(int port, int dat) {
        srnf = (byte) dat;
    }

    public static int srnf_ia460(int port) {
        return srnf & 0xff;
    }

    /**
     * ********* ソフトウェアディップスイッチ I/O
     */
    public static int wss_i881e(int port) {
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
            int ret = 0x64;
            ret |= ldu8(Fmboard.cs4231 + _CS4231.dmairq) - 1 << 3;
            if (ldu8(Fmboard.cs4231 + _CS4231.dmairq) - 1 == 0x1 || ldu8(Fmboard.cs4231 + _CS4231.dmairq) - 1 == 0x2) {
                ret |= 0x80;
            }
            return ret & 0xff;
        } else {
            return 0xDC;
        }
    }

    public static void wss_o548e(int port, int dat) {
        ymf701 = dat;
    }

    public static int wss_i548e(int port) {
        return ymf701;
    }

    public static int wss_i548f(int port) {
        if (ymf701 == 0) {
            return 0xe8;
        } else if (ymf701 == 0x1) {
            return 0xfe;
        } else if (ymf701 == 0x2) {
            return 0x40;
        } else if (ymf701 == 0x3) {
            return 0x30;
        } else if (ymf701 == 0x4) {
            return 0xff;
        } else if (ymf701 == 0x20) {
            return 0x04;
        } else if (ymf701 == 0x40) {
            return 0x20;
        } else {
            return 0;
        }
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
    public static void gameport_o1480(int port, int dat) {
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

    public static int gameport_i1480(int port) {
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

    /**
     * ********* for OPL (NP2)
     */
    public static void ym_o1488(int port, int dat) {
        st8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl, dat);
    }

    public static void ym_o1489(int port, int dat) {
        board118_opl3_s98put(0, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl), dat);
        Opl3.opl3_writeRegister(Fmboard.g_opl3, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl), dat);
        opl_data = dat;
    }

    public static void ym_o148a(int port, int dat) {
        st8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh, dat);
    }

    public static void ym_o148b(int port, int dat) {
        board118_opl3_s98put(1, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh), dat);
        Opl3.opl3_writeExtendedRegister(Fmboard.g_opl3, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh), dat);
    }

    public static int ym_i1488(int port) {
        // if (opl_data == 0x80) return 0xe0;
        if (opl_data == 0x21) {
            return 0xc0;
        }
        return 0;
    }

    public static int ym_i1489(int port) {
        return Opl3.opl3_readRegister(Fmboard.g_opl3, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrl));
    }

    public static int ym_i148a(int port) {
        return Opl3.opl3_readStatus(Fmboard.g_opl3);
    }

    public static int ym_i148b(int port) {
        return Opl3.opl3_readExtendedRegister(Fmboard.g_opl3, ldu8(Fmboard.g_opl3 + OPL3.s + tagOpl3State.addrh));
    }

    public static void csctrl_o148e(int port, int dat) {
        sound118 = dat;
    }

    public static int csctrl_i148e(int port) {
        return sound118;
    }

    public static int csctrl_i148f(int port) {
        // if(sound118 == 0)	return(0xf0);//PC-9801-118は3だけどYMFは0xff 2000はこれだけじゃまだダメ
        if (sound118 == 0) {
            return 0xf3;
        }
        // PC-9801-118は3だけどYMFは0xff 2000はこれだけじゃまだダメ
        if (sound118 == 0x05) {
            if (control118 == 4) {
                return 4;
            }
            if (control118 == 0x0c) {
                return 4;
            }
            if (control118 == 0) {
                return 0;
            }
        }
        if (sound118 == 0x04) {
            return 0x00;
        }
        if (sound118 == 0x21) {
            switch (10) {
                // MIDI割り込み 00:IRQ10　01:IRQ6 02:IRQ5 03:IRQ3
            case 10:
                return 0;
            case 6:
                return 1;
            case 5:
                return 2;
            case 3:
                return 3;
            default:
                return 0;
            }
        }
        if (sound118 == 0xff) {
            return 0x05;
        } else {
            return 0xff;
        }
    }

    public static void csctrl_o148f(int port, int dat) {
        // if (sound118 == 0x21) switch(dat){
        // case 0:mpu98.irqnum2 = 10;break;
        // case 1:mpu98.irqnum2 = 6;break;
        // case 2:mpu98.irqnum2 = 5;break;
        // case 3:mpu98.irqnum2 = 3;break;
        // default: break;
        // }
        control118 = dat;
    }

    public static int csctrl_i486(int port) {
        return 0;
    }

    public static void opl3gen_getpcm2(int opl3, int pcm, int count) {
        final int fp = enter(16);
        int i = 0;
        final int buf = fp + 0;
        int s1l = 0;
        int s1r = 0;
        int s2l = 0;
        int s2r = 0;
        int oplfm_volume = 0;
        int outbuf = pcm;
        int volL = 0;
        int volR = 0;
        st32(buf, oplfm_s1ls);
        st32(buf + 4, oplfm_s1rs);
        st32(buf + 8, oplfm_s2ls);
        st32(buf + 12, oplfm_s2rs);
        // NP2グローバルFMボリューム(0～127)
        oplfm_volume = ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100;
        // Canbe/ValueStarミキサー FMボリューム(0～31) bit7:1=mute, bit6-5:reserved, bit4-0:volume(00000b max, 11111b min)
        if (oplfm_softvolumereg_L != ldu8(Fmboard.cs4231 + _CS4231.devvolume + 0x30)) {
            oplfm_softvolumereg_L = ldu8(Fmboard.cs4231 + _CS4231.devvolume + 0x30);
            if ((oplfm_softvolumereg_L & 0x80) != 0) {
                // FM L Mute
                oplfm_softvolume_L = 0;
            } else {
                oplfm_softvolume_L = ~oplfm_softvolumereg_L & 0x1f;
            }
        }
        if (oplfm_softvolumereg_R != ldu8(Fmboard.cs4231 + _CS4231.devvolume + 0x31)) {
            oplfm_softvolumereg_R = ldu8(Fmboard.cs4231 + _CS4231.devvolume + 0x31);
            if ((oplfm_softvolumereg_R & 0x80) != 0) {
                // FM R Mute
                oplfm_softvolume_R = 0;
            } else {
                oplfm_softvolume_R = ~oplfm_softvolumereg_R & 0x1f;
            }
        }
        // PCMサウンドバッファに送る
        volL = oplfm_volume * oplfm_softvolume_L;
        volR = oplfm_volume * oplfm_softvolume_R;
        while (count != 0) {
            int cc = Integer.compareUnsigned(count, 4096) < 0 ? count : 4096;
            Np2interop.YMF262UpdateOne(opl3, buf, cc);
            for (i = 0; Integer.compareUnsigned(i, cc) < 0; i++) {
                st32(outbuf, ld32(outbuf) + (lds16(oplfm_s1ls + i * 2) * volL >> 9));
                st32(outbuf + 4, ld32(outbuf + 4) + (lds16(oplfm_s1rs + i * 2) * volR >> 9));
                outbuf += 8;
            }
            count -= cc;
        }
        leave(fp + 16);
    }

    public static void opl3gen_getpcm2_dummy(int opl3, int pcm, int count) {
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

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void board118_reset(int pConfig) {
        final int fp = enter(16);
        // 86音源と共存させる場合、使用するNP2 OPNA番号を変える
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            opna_idx = 1;
        } else {
            opna_idx = 0;
        }
        // OPNAリセット
        // 86+118では118側OPNAをS98 device 1へ手動で記録するため、
        // opna.cの固定device 0ロガーは無効化する。
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            Opna.opna_reset(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER);
        } else {
            Opna.opna_reset(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_S98);
        }
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
        } else {
            // OPNAタイマーをセット
            int irqval = 0x00;
            int irqf = ldu8(Pccore.np2cfg + NP2CFG.snd118irqf);
            if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                final int irq86table = fp + 0;
                init8(irq86table, 0x03, 0x0d, 0x0a, 0x0c);
                int nIrq86 = ldu8(Pccore.np2cfg + NP2CFG.snd86opt) & 0x10 | (ldu8(Pccore.np2cfg + NP2CFG.snd86opt) & 0x4) << 5 | (ldu8(Pccore.np2cfg + NP2CFG.snd86opt) & 0x8) << 3;
                int irq86 = ldu8(irq86table + (nIrq86 >> 6));
                irqf = ldu8(Pccore.np2cfg + NP2CFG.snd118irqp);
                if (irqf == irq86) {
                    if (irq86 != 3) {
                        irqf = 0x3;
                    } else {
                        irqf = 0xC;
                    }
                }
            }
            switch (irqf) {
            case 3:
                irqval = 0x10 | 0 << 6;
                break;
            case 10:
                irqval = 0x10 | 2 << 6;
                break;
            case 12:
                irqval = 0x10 | 3 << 6;
                break;
            case 13:
                irqval = 0x10 | 1 << 6;
                break;
            }
            if (opna_idx == 1) {
                Opntimer.opna_timer(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, irqval, Nevent_h.NEVENT_FMTIMER2A, Nevent_h.NEVENT_FMTIMER2B);
            } else {
                Opntimer.opna_timer(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, irqval, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
            }
            // OPLリセット
            Opl3.opl3_reset(Fmboard.g_opl3, Opl3_h.OPL3_HAS_OPL3L | Opl3_h.OPL3_HAS_OPL3);
            Opngenc.opngen_setcfg(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x038);
        }
        // CS4231リセット
        Cs4231io.cs4231io_reset();
        // 86+118の場合、被らないように修正
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            int snd86iobase = (ldu8(pConfig + NP2CFG.snd86opt) & 0x01) != 0 ? 0x000 : 0x100;
            if (ldu16(Pccore.np2cfg + NP2CFG.snd118io) == 0x188 + snd86iobase) {
                st16(Fmboard.cs4231 + _CS4231.port + 8, ldu16(Fmboard.cs4231 + _CS4231.port + 8) + 0x100 & 0xffff);
            }
        }
        // 86音源+118音源の場合、118側をはじめからFM6音にする
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            st8(Fmboard.cs4231 + _CS4231.extfunc, ldu8(Fmboard.cs4231 + _CS4231.extfunc) | 1);
            extendchannel(1);
        }
        // 色々設定
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
        } else {
            if (ldu8(pConfig + NP2CFG.snd118rom) != 0 && ld32(Fmboard.g_nSoundID) != Pccore_h.SOUNDID_PC_9801_86_118 && ld32(Fmboard.g_nSoundID) != Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
                Soundrom.soundrom_load(0xcc000, s_0);
            }
            Fmboard.fmboard_extreg(fp_extendchannel);
            if (ld32(Fmboard.g_mame_opl3) != 0) {
                if (samplerate != ld32(Sound.soundcfg + SOUNDCFG.rate)) {
                    Np2interop.YMF262Shutdown(ld32(Fmboard.g_mame_opl3));
                    st32(Fmboard.g_mame_opl3, Np2interop.YMF262Init(14400000, ld32(Sound.soundcfg + SOUNDCFG.rate)));
                    samplerate = ld32(Sound.soundcfg + SOUNDCFG.rate);
                } else {
                    Np2interop.YMF262ResetChip(ld32(Fmboard.g_mame_opl3), samplerate);
                }
            }
        }
        leave(fp + 16);
    }

    /**
     * Bind
     */
    public static void board118_bind() {
        // CS4231バインド（I/Oポート割り当てとか）
        Cs4231io.cs4231io_bind();
        // 86音源と共存させる場合、使用するNP2 OPNA番号を変える
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_118_SB16) {
            opna_idx = 1;
        } else {
            opna_idx = 0;
        }
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
            a460_soundid = ldu8(Pccore.np2cfg + NP2CFG.sndwssid);
        } else {
            a460_soundid = ldu8(Pccore.np2cfg + NP2CFG.snd118id);
        }
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
            // Mate-X PCMの場合、CS4231だけ
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 2), fp_ymf_oa460);
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 2), fp_ymf_ia460);
            Iocore.iocore_attachinp(0x881e, fp_wss_i881e);
        } else {
            // 118音源の場合、色々割り当て
            // OPNA割り当て
            if (ldu16(Fmboard.cs4231 + _CS4231.port + 8) != 0) {
                Opna.opna_bind(Fmboard.g_opna + opna_idx * OPNA.SIZEOF);
                Cbuscore.cbuscore_attachsndex(ldu16(Fmboard.cs4231 + _CS4231.port + 8), ymf_o, ymf_i);
            }
            // ゲームポート割り当て 1480h～1487hどこでも良いらしい
            if (ldu8(Pccore.np2cfg + NP2CFG.gameport) != 0) {
                int i = 0;
                for (i = 0; i <= 7; i++) {
                    Iocore.iocore_attachout(0x1480 + i, fp_gameport_o1480);
                    Iocore.iocore_attachinp(0x1480 + i, fp_gameport_i1480);
                }
            }
            // OPL割り当て
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18), fp_sb16_o20d2);
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 18), fp_sb16_i20d2);
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 1, fp_sb16_o21d2);
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 2, fp_sb16_o22d2);
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 2, fp_sb16_i22d2);
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 3, fp_sb16_o23d2);
            if (ld32(Fmboard.g_mame_opl3) == 0) {
                st32(Fmboard.g_mame_opl3, Np2interop.YMF262Init(14400000, ld32(Pccore.np2cfg + NP2CFG.samplingrate)));
                samplerate = ld32(Pccore.np2cfg + NP2CFG.samplingrate);
            }
            if (ld32(Fmboard.g_opl3 + OPL3.userdata) != 0) {
                // 外部音源を使用する場合 ダミー登録
                Sound.sound_streamregist(ld32(Fmboard.g_mame_opl3), fp_opl3gen_getpcm2_dummy);
            } else {
                // 外部音源を使用しない場合 PCM登録
                Sound.sound_streamregist(ld32(Fmboard.g_mame_opl3), fp_opl3gen_getpcm2);
            }
            Opl3.opl3_bind(Fmboard.g_opl3);
            // MAME使用の場合Key Display用
            // Sound ID I/O port割り当て
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 2), fp_ymf_oa460);
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 2), fp_ymf_ia460);
            // SRN-F寄生 I/O port割り当て
            // iocore_attachout(cs4231.port[15],srnf_oa460);//SRN-Fは必要なときだけ使う
            // iocore_attachinp(cs4231.port[15],srnf_ia460);
            // srnf = 0x81;
            // PC-9801-118 config I/O port割り当て
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 28), fp_csctrl_o148e);
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 28), fp_csctrl_i148e);
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 28) + 1, fp_csctrl_o148f);
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 28) + 1, fp_csctrl_i148f);
            // YMF-701 I/O port割り当て
            Iocore.iocore_attachout(ldu16(Fmboard.cs4231 + _CS4231.port + 12), fp_wss_o548e);
            // YMF-701
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 12), fp_wss_i548e);
            // YMF-701
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 12) + 1, fp_wss_i548f);
            // YMF-701
            // PC-9801-118 control? I/O port割り当て
            Iocore.iocore_attachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 22) + 6, fp_csctrl_i486);
            Iocore.iocore_attachinp(0x881e, fp_wss_i881e);
        }
    }

    public static void board118_unbind() {
        Cs4231io.cs4231io_unbind();
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_MATE_X_PCM || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WSS_SB16 || ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_PC_9801_86_WSS_SB16) {
            // Mate-X PCMの場合、CS4231だけ
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 2));
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 2));
            Iocore.iocore_detachinp(0x881e);
        } else {
            // 118音源の場合、色々割り当て
            // OPNA割り当て
            if (ldu16(Fmboard.cs4231 + _CS4231.port + 8) != 0) {
                Cbuscore.cbuscore_detachsndex(ldu16(Fmboard.cs4231 + _CS4231.port + 8));
            }
            // ゲームポート割り当て 1480h～1487hどこでも良いらしい
            if (ldu8(Pccore.np2cfg + NP2CFG.gameport) != 0) {
                int i = 0;
                for (i = 0; i <= 7; i++) {
                    Iocore.iocore_detachout(0x1480 + i);
                    Iocore.iocore_detachinp(0x1480 + i);
                }
            }
            // OPL割り当て
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18));
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 18));
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 1);
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 2);
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 18) + 3);
            // Sound ID I/O port割り当て
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 2));
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 2));
            // SRN-F寄生 I/O port割り当て
            // iocore_detachout(cs4231.port[15]);//SRN-Fは必要なときだけ使う
            // iocore_detachinp(cs4231.port[15]);
            // PC-9801-118 config I/O port割り当て
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 28));
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 28));
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 28) + 1);
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 28) + 1);
            // YMF-701 I/O port割り当て
            Iocore.iocore_detachout(ldu16(Fmboard.cs4231 + _CS4231.port + 12));
            // YMF-701
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 12));
            // YMF-701
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 12) + 1);
            // YMF-701
            // PC-9801-118 control? I/O port割り当て
            Iocore.iocore_detachinp(ldu16(Fmboard.cs4231 + _CS4231.port + 22) + 6);
            Iocore.iocore_detachinp(0x881e);
        }
    }

    public static void board118_finalize() {
        if (ld32(Fmboard.g_mame_opl3) != 0) {
            Np2interop.YMF262Shutdown(ld32(Fmboard.g_mame_opl3));
            st32(Fmboard.g_mame_opl3, 0);
        }
    }
}
