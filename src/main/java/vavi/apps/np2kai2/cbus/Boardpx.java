// ported from np2kai: cbus/boardpx.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardpx.c
 */
@SuppressWarnings("unused")
public final class Boardpx {

    private Boardpx() {}

    public static final int spb_o = alloc(16, 4);
    public static final int spb_i = alloc(16, 4);
    public static final int spb_o2 = alloc(16, 4);
    public static final int spb_i2 = alloc(16, 4);
    public static final int p86_o3 = alloc(16, 4);
    public static final int p86_i3 = alloc(16, 4);
    public static final int spr_o = alloc(16, 4);
    public static final int spr_i = alloc(16, 4);
    public static final int spr_o2 = alloc(16, 4);
    public static final int spr_i2 = alloc(16, 4);

    public static final int fp_extendchannelx2 = fn((Fn.V_I) Boardpx::extendchannelx2);
    public static final int fp_p86_i288 = fn((Fn.I_I) Boardpx::p86_i288);
    public static final int fp_p86_i28a = fn((Fn.I_I) Boardpx::p86_i28a);
    public static final int fp_p86_i28e = fn((Fn.I_I) Boardpx::p86_i28e);
    public static final int fp_p86_o288 = fn((Fn.V_II) Boardpx::p86_o288);
    public static final int fp_p86_o28a = fn((Fn.V_II) Boardpx::p86_o28a);
    public static final int fp_p86_o28c = fn((Fn.V_II) Boardpx::p86_o28c);
    public static final int fp_p86_o28e = fn((Fn.V_II) Boardpx::p86_o28e);
    public static final int fp_spb_i088 = fn((Fn.I_I) Boardpx::spb_i088);
    public static final int fp_spb_i08a = fn((Fn.I_I) Boardpx::spb_i08a);
    public static final int fp_spb_i08e = fn((Fn.I_I) Boardpx::spb_i08e);
    public static final int fp_spb_i188 = fn((Fn.I_I) Boardpx::spb_i188);
    public static final int fp_spb_i18a = fn((Fn.I_I) Boardpx::spb_i18a);
    public static final int fp_spb_i18e = fn((Fn.I_I) Boardpx::spb_i18e);
    public static final int fp_spb_o088 = fn((Fn.V_II) Boardpx::spb_o088);
    public static final int fp_spb_o08a = fn((Fn.V_II) Boardpx::spb_o08a);
    public static final int fp_spb_o08c = fn((Fn.V_II) Boardpx::spb_o08c);
    public static final int fp_spb_o08e = fn((Fn.V_II) Boardpx::spb_o08e);
    public static final int fp_spb_o188 = fn((Fn.V_II) Boardpx::spb_o188);
    public static final int fp_spb_o18a = fn((Fn.V_II) Boardpx::spb_o18a);
    public static final int fp_spb_o18c = fn((Fn.V_II) Boardpx::spb_o18c);
    public static final int fp_spb_o18e = fn((Fn.V_II) Boardpx::spb_o18e);
    public static final int fp_spr_i488 = fn((Fn.I_I) Boardpx::spr_i488);
    public static final int fp_spr_i48a = fn((Fn.I_I) Boardpx::spr_i48a);
    public static final int fp_spr_i48c = fn((Fn.I_I) Boardpx::spr_i48c);
    public static final int fp_spr_i48e = fn((Fn.I_I) Boardpx::spr_i48e);
    public static final int fp_spr_i588 = fn((Fn.I_I) Boardpx::spr_i588);
    public static final int fp_spr_i58a = fn((Fn.I_I) Boardpx::spr_i58a);
    public static final int fp_spr_i58c = fn((Fn.I_I) Boardpx::spr_i58c);
    public static final int fp_spr_i58e = fn((Fn.I_I) Boardpx::spr_i58e);
    public static final int fp_spr_o488 = fn((Fn.V_II) Boardpx::spr_o488);
    public static final int fp_spr_o48a = fn((Fn.V_II) Boardpx::spr_o48a);
    public static final int fp_spr_o48c = fn((Fn.V_II) Boardpx::spr_o48c);
    public static final int fp_spr_o48e = fn((Fn.V_II) Boardpx::spr_o48e);
    public static final int fp_spr_o588 = fn((Fn.V_II) Boardpx::spr_o588);
    public static final int fp_spr_o58a = fn((Fn.V_II) Boardpx::spr_o58a);
    public static final int fp_spr_o58c = fn((Fn.V_II) Boardpx::spr_o58c);
    public static final int fp_spr_o58e = fn((Fn.V_II) Boardpx::spr_o58e);

    static final int s_0 = cstr("SPB");

    /** initial values of the static data */
    public static void init_() {
        init32(spb_o, fp_spb_o188, fp_spb_o18a, fp_spb_o18c, fp_spb_o18e);
        init32(spb_i, fp_spb_i188, fp_spb_i18a, fp_spb_i188, fp_spb_i18e);
        init32(spb_o2, fp_spb_o088, fp_spb_o08a, fp_spb_o08c, fp_spb_o08e);
        init32(spb_i2, fp_spb_i088, fp_spb_i08a, fp_spb_i088, fp_spb_i08e);
        init32(p86_o3, fp_p86_o288, fp_p86_o28a, fp_p86_o28c, fp_p86_o28e);
        init32(p86_i3, fp_p86_i288, fp_p86_i28a, fp_p86_i288, fp_p86_i28e);
        init32(spr_o, fp_spr_o588, fp_spr_o58a, fp_spr_o58c, fp_spr_o58e);
        init32(spr_i, fp_spr_i588, fp_spr_i58a, fp_spr_i58c, fp_spr_i58e);
        init32(spr_o2, fp_spr_o488, fp_spr_o48a, fp_spr_o48c, fp_spr_o48e);
        init32(spr_i2, fp_spr_i488, fp_spr_i48a, fp_spr_i48c, fp_spr_i48e);
    }

    public static void spb_o088(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl, dat);
        // g_opna[0].s.data = dat;
    }

    public static void spb_o08a(int port, int dat) {
        // g_opna[0].s.data = dat;
        Opna.opna_writeRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void spb_o08c(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh, dat);
        // g_opna[0].s.data = dat;
    }

    public static void spb_o08e(int port, int dat) {
        // g_opna[0].data = dat;
        Opna.opna_writeExtendedRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh), dat);
    }

    public static int spb_i088(int port) {
        return Opna.opna_readExtendedStatus(Fmboard.g_opna);
    }

    public static int spb_i08a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna);
        }
        return Opna.opna_readRegister(Fmboard.g_opna, nAddress);
    }

    public static int spb_i08e(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh);
        if (nAddress == 0x08 || nAddress == 0x0f) {
            return Opna.opna_readExtendedRegister(Fmboard.g_opna, nAddress);
        }
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl));
    }

    public static void spb_o188(int port, int dat) {
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        // g_opna[1].s.data = dat;
    }

    public static void spb_o18a(int port, int dat) {
        // g_opna[1].s.data = dat;
        Opna.opna_writeRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void spb_o18c(int port, int dat) {
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, dat);
        // g_opna[1].s.data = dat;
    }

    public static void spb_o18e(int port, int dat) {
        // g_opna[1].s.data = dat;
        Opna.opna_writeExtendedRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
    }

    public static int spb_i188(int port) {
        return Opna.opna_readExtendedStatus(Fmboard.g_opna + 1 * OPNA.SIZEOF);
    }

    public static int spb_i18a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna + 1 * OPNA.SIZEOF);
        }
        return Opna.opna_readRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, nAddress);
    }

    public static int spb_i18e(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh);
        if (nAddress == 0x08 || nAddress == 0x0f) {
            return Opna.opna_readExtendedRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, nAddress);
        }
        return ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.reg + ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    public static void p86_o288(int port, int dat) {
        st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
    }

    public static void p86_o28a(int port, int dat) {
        st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
        Opna.opna_writeRegister(Fmboard.g_opna + 4 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void p86_o28c(int port, int dat) {
        if (ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, dat);
            st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
        }
    }

    public static void p86_o28e(int port, int dat) {
        if (ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
            Opna.opna_writeExtendedRegister(Fmboard.g_opna + 4 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
        }
    }

    public static int p86_i288(int port) {
        return ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.status);
    }

    public static int p86_i28a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna + 4 * OPNA.SIZEOF);
        } else if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
            return Opna.opna_readRegister(Fmboard.g_opna + 4 * OPNA.SIZEOF, nAddress);
        } else if (nAddress == 0xff) {
            return 1;
        }
        return ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data);
    }

    public static int p86_i28e(int port) {
        int nAddress = 0;
        if (ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend) != 0) {
            nAddress = ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh);
            if (nAddress == 0x08 || nAddress == 0x0f) {
                return Opna.opna_readExtendedRegister(Fmboard.g_opna + 4 * OPNA.SIZEOF, nAddress);
            }
            return ldu8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data);
        }
        return 0xff;
    }

    /**
     * ---- spark board
     */
    public static void spr_o48a(int port, int dat) {
        // g_opna[2].s.data = dat;
        Opna.opna_writeRegister(Fmboard.g_opna + 2 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void spr_o48c(int port, int dat) {
        st8(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, dat);
        // g_opna[2].s.data = dat;
    }

    public static void spr_o48e(int port, int dat) {
        // g_opn.s.data = dat;
        Opna.opna_writeExtendedRegister(Fmboard.g_opna + 2 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
    }

    public static int spr_i488(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
    }

    public static int spr_i48a(int port) {
        return Opna.opna_readRegister(Fmboard.g_opna + 2 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    public static int spr_i48c(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status) & 3;
    }

    public static int spr_i48e(int port) {
        return Opna.opna_read3438ExtRegister(Fmboard.g_opna + 2 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    public static void spr_o488(int port, int dat) {
        st8(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        // g_opna[2].s.data = dat;
    }

    public static void spr_o588(int port, int dat) {
        st8(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        // g_opna[3].s.data = dat;
    }

    public static void spr_o58a(int port, int dat) {
        // g_opna[3].s.data = dat;
        Opna.opna_writeRegister(Fmboard.g_opna + 3 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void spr_o58c(int port, int dat) {
        st8(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, dat);
        // g_opna[3].s.data = dat;
    }

    public static void spr_o58e(int port, int dat) {
        // g_opna[3].s.data = dat;
        Opna.opna_writeExtendedRegister(Fmboard.g_opna + 3 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
    }

    public static int spr_i588(int port) {
        return ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.status);
    }

    public static int spr_i58a(int port) {
        return Opna.opna_readRegister(Fmboard.g_opna + 3 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    public static int spr_i58c(int port) {
        return ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.status) & 3;
    }

    public static int spr_i58e(int port) {
        return Opna.opna_read3438ExtRegister(Fmboard.g_opna + 3 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void boardpx1_reset(int pConfig) {
        int nIrq1 = 0;
        int nIrq2 = 0;
        nIrq1 = ldu8(pConfig + NP2CFG.spbopt) & 0xc0 | 0x10;
        nIrq2 = nIrq1 == 0xd0 ? 0x90 : 0xd0;
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_HAS_ADPCM | Opna_h.OPNA_HAS_VR | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, nIrq1, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opna.opna_reset(Fmboard.g_opna + 1 * OPNA.SIZEOF, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_HAS_ADPCM | Opna_h.OPNA_HAS_VR);
        Opntimer.opna_timer(Fmboard.g_opna + 1 * OPNA.SIZEOF, nIrq2, Nevent_h.NEVENT_FMTIMER2A, Nevent_h.NEVENT_FMTIMER2B);
        Opna.opna_reset(Fmboard.g_opna + 2 * OPNA.SIZEOF, Opna_h.OPNA_MODE_3438 | Opna_h.OPNA_HAS_VR);
        Opna.opna_reset(Fmboard.g_opna + 3 * OPNA.SIZEOF, Opna_h.OPNA_MODE_3438 | Opna_h.OPNA_HAS_VR);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.spbopt) & 7, s_0);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.spbopt) & 0x10) != 0 ? 0x000 : 0x100);
    }

    /**
     * Bind
     */
    public static void boardpx1_bind() {
        Opna.opna_bind(Fmboard.g_opna);
        Opna.opna_bind(Fmboard.g_opna + 1 * OPNA.SIZEOF);
        Opna.opna_bind(Fmboard.g_opna + 2 * OPNA.SIZEOF);
        Opna.opna_bind(Fmboard.g_opna + 3 * OPNA.SIZEOF);
        Cbuscore.cbuscore_attachsndex(0x188, spb_o, spb_i);
        Cbuscore.cbuscore_attachsndex(0x588, spr_o, spr_i);
        Cbuscore.cbuscore_attachsndex(0x088, spb_o2, spb_i2);
        Cbuscore.cbuscore_attachsndex(0x488, spr_o2, spr_i2);
    }

    public static void boardpx1_unbind() {
        Cbuscore.cbuscore_detachsndex(0x188);
        Cbuscore.cbuscore_detachsndex(0x588);
        Cbuscore.cbuscore_detachsndex(0x088);
        Cbuscore.cbuscore_detachsndex(0x488);
    }

    public static void extendchannelx2(int enable) {
        st8(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend, enable);
        if (enable != 0) {
            Opngenc.opngen_setcfg(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x07);
        } else {
            Opngenc.opngen_setcfg(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.opngen, 3, Opngen_h.OPN_MONORAL | 0x07);
            Rhythmc.rhythm_setreg(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.rhythm, 0x10, 0xff);
        }
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void boardpx2_reset(int pConfig) {
        int nIrq1 = 0;
        int nIrq2 = 0;
        nIrq1 = ldu8(pConfig + NP2CFG.spbopt) & 0xc0 | 0x10;
        nIrq2 = nIrq1 == 0xd0 ? 0x90 : 0xd0;
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_HAS_ADPCM | Opna_h.OPNA_HAS_VR | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, nIrq1, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opna.opna_reset(Fmboard.g_opna + 1 * OPNA.SIZEOF, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_HAS_ADPCM | Opna_h.OPNA_HAS_VR);
        Opntimer.opna_timer(Fmboard.g_opna + 1 * OPNA.SIZEOF, nIrq2, Nevent_h.NEVENT_FMTIMER2A, Nevent_h.NEVENT_FMTIMER2B);
        Opna.opna_reset(Fmboard.g_opna + 2 * OPNA.SIZEOF, Opna_h.OPNA_MODE_3438 | Opna_h.OPNA_HAS_VR);
        Opna.opna_reset(Fmboard.g_opna + 3 * OPNA.SIZEOF, Opna_h.OPNA_MODE_3438 | Opna_h.OPNA_HAS_VR);
        Opna.opna_reset(Fmboard.g_opna + 4 * OPNA.SIZEOF, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_ADPCM);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 2 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 3 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 4 * OPNA.SIZEOF + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x38);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.spbopt) & 7, s_0);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.spbopt) & 0x10) != 0 ? 0x000 : 0x100);
        Fmboard.fmboard_extreg(fp_extendchannelx2);
        Pcm86io.pcm86io_setopt(0x00);
    }

    /**
     * Bind
     */
    public static void boardpx2_bind() {
        Opna.opna_bind(Fmboard.g_opna);
        Opna.opna_bind(Fmboard.g_opna + 1 * OPNA.SIZEOF);
        Opna.opna_bind(Fmboard.g_opna + 2 * OPNA.SIZEOF);
        Opna.opna_bind(Fmboard.g_opna + 3 * OPNA.SIZEOF);
        Opna.opna_bind(Fmboard.g_opna + 4 * OPNA.SIZEOF);
        Pcm86io.pcm86io_bind();
        Cbuscore.cbuscore_attachsndex(0x188, spb_o, spb_i);
        Cbuscore.cbuscore_attachsndex(0x588, spr_o, spr_i);
        Cbuscore.cbuscore_attachsndex(0x088, spb_o2, spb_i2);
        Cbuscore.cbuscore_attachsndex(0x488, spr_o2, spr_i2);
        Cbuscore.cbuscore_attachsndex(0x288, p86_o3, p86_i3);
    }

    public static void boardpx2_unbind() {
        Pcm86io.pcm86io_unbind();
        Cbuscore.cbuscore_detachsndex(0x188);
        Cbuscore.cbuscore_detachsndex(0x588);
        Cbuscore.cbuscore_detachsndex(0x088);
        Cbuscore.cbuscore_detachsndex(0x488);
        Cbuscore.cbuscore_detachsndex(0x288);
    }
}
