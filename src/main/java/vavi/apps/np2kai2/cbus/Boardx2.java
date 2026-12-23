// ported from np2kai: cbus/boardx2.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardx2.c
 */
@SuppressWarnings("unused")
public final class Boardx2 {

    private Boardx2() {}

    public static final int opn_o = alloc(16, 4);
    public static final int opn_i = alloc(16, 4);
    public static final int opna_o = alloc(16, 4);
    public static final int opna_i = alloc(16, 4);

    public static final int fp_extendchannel = fn((Fn.V_I) Boardx2::extendchannel);
    public static final int fp_opn_i088 = fn((Fn.I_I) Boardx2::opn_i088);
    public static final int fp_opn_i08a = fn((Fn.I_I) Boardx2::opn_i08a);
    public static final int fp_opn_o088 = fn((Fn.V_II) Boardx2::opn_o088);
    public static final int fp_opn_o08a = fn((Fn.V_II) Boardx2::opn_o08a);
    public static final int fp_opna_i188 = fn((Fn.I_I) Boardx2::opna_i188);
    public static final int fp_opna_i18a = fn((Fn.I_I) Boardx2::opna_i18a);
    public static final int fp_opna_i18c = fn((Fn.I_I) Boardx2::opna_i18c);
    public static final int fp_opna_i18e = fn((Fn.I_I) Boardx2::opna_i18e);
    public static final int fp_opna_o188 = fn((Fn.V_II) Boardx2::opna_o188);
    public static final int fp_opna_o18a = fn((Fn.V_II) Boardx2::opna_o18a);
    public static final int fp_opna_o18c = fn((Fn.V_II) Boardx2::opna_o18c);
    public static final int fp_opna_o18e = fn((Fn.V_II) Boardx2::opna_o18e);

    static final int s_0 = cstr("86");

    /** initial values of the static data */
    public static void init_() {
        init32(opn_o, fp_opn_o088, fp_opn_o08a);
        init32(opn_i, fp_opn_i088, fp_opn_i08a);
        init32(opna_o, fp_opna_o188, fp_opna_o18a, fp_opna_o18c, fp_opna_o18e);
        init32(opna_i, fp_opna_i188, fp_opna_i18a, fp_opna_i18c, fp_opna_i18e);
    }

    public static void opn_o088(int port, int dat) {
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
    }

    public static void opn_o08a(int port, int dat) {
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data, dat);
        S98.S98_put(S98_h.NORMAL2608_2, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
        Opna.opna_writeRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static int opn_i088(int port) {
        return ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.status);
    }

    public static int opn_i08a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna + 1 * OPNA.SIZEOF);
        } else if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
            return Opna.opna_readRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, nAddress);
        }
        return ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.data);
    }

    public static void opna_o188(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
    }

    public static void opna_o18a(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        Opna.opna_writeRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void opna_o18c(int port, int dat) {
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh, dat);
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        }
    }

    public static void opna_o18e(int port, int dat) {
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
            Opna.opna_writeExtendedRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh), dat);
        }
    }

    public static int opna_i188(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
    }

    public static int opna_i18a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna);
        } else if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
            return Opna.opna_readRegister(Fmboard.g_opna, nAddress);
        } else if (nAddress == 0xff) {
            return 1;
        }
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.data);
    }

    public static int opna_i18c(int port) {
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0) {
            return Opna.opna_readExtendedStatus(Fmboard.g_opna);
        }
        return 0xff;
    }

    public static int opna_i18e(int port) {
        int nAddress = 0;
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0) {
            nAddress = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh);
            if (nAddress == 0x08 || nAddress == 0x0f) {
                return Opna.opna_readExtendedRegister(Fmboard.g_opna, nAddress);
            }
            return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.data);
        }
        return 0xff;
    }

    public static void extendchannel(int enable) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend, enable);
        if (enable != 0) {
            Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x007);
        } else {
            Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_MONORAL | 0x007);
            Rhythmc.rhythm_setreg(Fmboard.g_opna + OPNA.rhythm, 0x10, 0xff);
        }
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     * @param[in] adpcm Enable ADPCM
     */
    public static void boardx2_reset(int pConfig) {
        int nIrq1 = 0;
        int nIrq2 = 0;
        nIrq1 = ldu8(pConfig + NP2CFG.snd86opt) & 0x10 | (ldu8(pConfig + NP2CFG.snd86opt) & 0x4) << 5 | (ldu8(pConfig + NP2CFG.snd86opt) & 0x8) << 3;
        nIrq2 = ldu8(pConfig + NP2CFG.snd26opt) & 0xc0 | 0x10;
        if (nIrq1 == nIrq2) {
            nIrq2 = nIrq2 == 0xd0 ? 0x90 : 0xd0;
        }
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, nIrq1, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opna.opna_reset(Fmboard.g_opna + 1 * OPNA.SIZEOF, Opna_h.OPNA_MODE_2203);
        Opntimer.opna_timer(Fmboard.g_opna + 1 * OPNA.SIZEOF, nIrq2, Nevent_h.NEVENT_FMTIMER2A, Nevent_h.NEVENT_FMTIMER2B);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x038);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.opngen, 3, 0);
        if ((ldu8(pConfig + NP2CFG.snd86opt) & 2) != 0) {
            Soundrom.soundrom_load(0xcc000, s_0);
        }
        Fmboard.fmboard_extreg(fp_extendchannel);
        Pcm86io.pcm86io_setopt(ldu8(pConfig + NP2CFG.snd86opt));
    }

    public static void boardx2_bind() {
        Opna.opna_bind(Fmboard.g_opna);
        Opna.opna_bind(Fmboard.g_opna + 1 * OPNA.SIZEOF);
        Pcm86io.pcm86io_bind();
        Cbuscore.cbuscore_attachsndex(0x088, opn_o, opn_i);
        Cbuscore.cbuscore_attachsndex(0x188, opna_o, opna_i);
    }

    public static void boardx2_unbind() {
        Pcm86io.pcm86io_unbind();
        Cbuscore.cbuscore_detachsndex(0x088);
        Cbuscore.cbuscore_detachsndex(0x188);
    }
}
