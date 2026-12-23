// ported from np2kai: cbus/board86.c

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
 * board86.c
 */
@SuppressWarnings("unused")
public final class Board86 {

    private Board86() {}

    public static final int opna_o = alloc(16, 4);
    public static final int opna_i = alloc(16, 4);

    public static final int fp_extendchannel = fn((Fn.V_I) Board86::extendchannel);
    public static final int fp_opna_i188 = fn((Fn.I_I) Board86::opna_i188);
    public static final int fp_opna_i18a = fn((Fn.I_I) Board86::opna_i18a);
    public static final int fp_opna_i18c = fn((Fn.I_I) Board86::opna_i18c);
    public static final int fp_opna_i18e = fn((Fn.I_I) Board86::opna_i18e);
    public static final int fp_opna_o188 = fn((Fn.V_II) Board86::opna_o188);
    public static final int fp_opna_o18a = fn((Fn.V_II) Board86::opna_o18a);
    public static final int fp_opna_o18c = fn((Fn.V_II) Board86::opna_o18c);
    public static final int fp_opna_o18e = fn((Fn.V_II) Board86::opna_o18e);

    static final int s_0 = cstr("86");

    /** initial values of the static data */
    public static void init_() {
        init32(opna_o, fp_opna_o188, fp_opna_o18a, fp_opna_o18c, fp_opna_o18e);
        init32(opna_i, fp_opna_i188, fp_opna_i18a, fp_opna_i18c, fp_opna_i18e);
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
            Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x07);
        } else {
            Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_MONORAL | 0x07);
            Rhythmc.rhythm_setreg(Fmboard.g_opna + OPNA.rhythm, 0x10, 0xff);
        }
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     * @param[in] adpcm Enable ADPCM
     */
    public static void board86_reset(int pConfig, int adpcm) {
        int cCaps = 0;
        int nIrq = 0;
        cCaps = Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_S98;
        if (adpcm != 0) {
            cCaps = cCaps | Opna_h.OPNA_HAS_ADPCM;
        }
        nIrq = ldu8(pConfig + NP2CFG.snd86opt) & 0x10 | (ldu8(pConfig + NP2CFG.snd86opt) & 0x4) << 5 | (ldu8(pConfig + NP2CFG.snd86opt) & 0x8) << 3;
        nIrq = ldu8(pConfig + NP2CFG.snd86opt) & 0x10 | (ldu8(pConfig + NP2CFG.snd86opt) & 0x4) << 5 | (ldu8(pConfig + NP2CFG.snd86opt) & 0x8) << 3;
        Opna.opna_reset(Fmboard.g_opna, cCaps);
        Opntimer.opna_timer(Fmboard.g_opna, nIrq, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x38);
        if ((ldu8(pConfig + NP2CFG.snd86opt) & 2) != 0) {
            Soundrom.soundrom_load(0xcc000, s_0);
        }
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.snd86opt) & 0x01) != 0 ? 0x000 : 0x100);
        Fmboard.fmboard_extreg(fp_extendchannel);
        Pcm86io.pcm86io_setopt(ldu8(pConfig + NP2CFG.snd86opt));
    }

    /**
     * Bind
     */
    public static void board86_bind() {
        Opna.opna_bind(Fmboard.g_opna);
        Pcm86io.pcm86io_bind();
        Cbuscore.cbuscore_attachsndex(0x188 + ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base), opna_o, opna_i);
    }

    public static void board86_unbind() {
        Pcm86io.pcm86io_unbind();
        Cbuscore.cbuscore_detachsndex(0x188 + ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base));
    }
}
