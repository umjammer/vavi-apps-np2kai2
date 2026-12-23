// ported from np2kai: cbus/boardspb.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardspb.c
 */
@SuppressWarnings("unused")
public final class Boardspb {

    private Boardspb() {}

    public static int opna_idx = 0;
    public static final int spb_o = alloc(16, 4);
    public static final int spb_i = alloc(16, 4);
    public static final int spr_o = alloc(16, 4);
    public static final int spr_i = alloc(16, 4);

    public static final int fp_spb_i188 = fn((Fn.I_I) Boardspb::spb_i188);
    public static final int fp_spb_i18a = fn((Fn.I_I) Boardspb::spb_i18a);
    public static final int fp_spb_i18e = fn((Fn.I_I) Boardspb::spb_i18e);
    public static final int fp_spb_o188 = fn((Fn.V_II) Boardspb::spb_o188);
    public static final int fp_spb_o18a = fn((Fn.V_II) Boardspb::spb_o18a);
    public static final int fp_spb_o18c = fn((Fn.V_II) Boardspb::spb_o18c);
    public static final int fp_spb_o18e = fn((Fn.V_II) Boardspb::spb_o18e);
    public static final int fp_spr_i588 = fn((Fn.I_I) Boardspb::spr_i588);
    public static final int fp_spr_i58a = fn((Fn.I_I) Boardspb::spr_i58a);
    public static final int fp_spr_i58c = fn((Fn.I_I) Boardspb::spr_i58c);
    public static final int fp_spr_i58e = fn((Fn.I_I) Boardspb::spr_i58e);
    public static final int fp_spr_o588 = fn((Fn.V_II) Boardspb::spr_o588);
    public static final int fp_spr_o58a = fn((Fn.V_II) Boardspb::spr_o58a);
    public static final int fp_spr_o58c = fn((Fn.V_II) Boardspb::spr_o58c);
    public static final int fp_spr_o58e = fn((Fn.V_II) Boardspb::spr_o58e);

    static final int s_0 = cstr("SPB");

    /** initial values of the static data */
    public static void init_() {
        init32(spb_o, fp_spb_o188, fp_spb_o18a, fp_spb_o18c, fp_spb_o18e);
        init32(spb_i, fp_spb_i188, fp_spb_i18a, fp_spb_i188, fp_spb_i18e);
        init32(spr_o, fp_spr_o588, fp_spr_o58a, fp_spr_o58c, fp_spr_o58e);
        init32(spr_i, fp_spr_i588, fp_spr_i58a, fp_spr_i58c, fp_spr_i58e);
    }

    public static void spb_o188(int port, int dat) {
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        // g_opna[opna_idx].s.data = dat;
    }

    public static void spb_o18a(int port, int dat) {
        // g_opna[opna_idx].s.data = dat;
        Opna.opna_writeRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void spb_o18c(int port, int dat) {
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, dat);
        // g_opna[opna_idx].s.data = dat;
    }

    public static void spb_o18e(int port, int dat) {
        // g_opna[opna_idx].s.data = dat;
        Opna.opna_writeExtendedRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
    }

    public static int spb_i188(int port) {
        return Opna.opna_readExtendedStatus(Fmboard.g_opna + opna_idx * OPNA.SIZEOF);
    }

    public static int spb_i18a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna + opna_idx * OPNA.SIZEOF);
        }
        return Opna.opna_readRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, nAddress);
    }

    public static int spb_i18e(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh);
        if (nAddress == 0x08 || nAddress == 0x0f) {
            return Opna.opna_readExtendedRegister(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, nAddress);
        }
        return ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.reg + ldu8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    /**
     * ---- spark board
     */
    public static void spr_o588(int port, int dat) {
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl, dat);
        // g_opna[1].s.data = dat;
    }

    public static void spr_o58a(int port, int dat) {
        // g_opna[1].s.data = dat;
        S98.S98_put(S98_h.NORMAL2608_2, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
        Opna.opna_writeRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void spr_o58c(int port, int dat) {
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh, dat);
        // g_opna[1].s.data = dat;
    }

    public static void spr_o58e(int port, int dat) {
        // g_opna[1].s.data = dat;
        S98.S98_put(S98_h.EXTEND2608_2, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
        Opna.opna_writeExtendedRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrh), dat);
    }

    public static int spr_i588(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
    }

    public static int spr_i58a(int port) {
        return Opna.opna_readRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    public static int spr_i58c(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status) & 3;
    }

    public static int spr_i58e(int port) {
        return Opna.opna_read3438ExtRegister(Fmboard.g_opna + 1 * OPNA.SIZEOF, ldu8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.addrl));
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void boardspb_reset(int pConfig, int opnaidx) {
        opna_idx = opnaidx;
        Opna.opna_reset(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_HAS_ADPCM | Opna_h.OPNA_HAS_VR | Opna_h.OPNA_S98);
        if (opna_idx == 1) {
            Opntimer.opna_timer(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, ldu8(pConfig + NP2CFG.spbopt) & 0xc0 | 0x10, Nevent_h.NEVENT_FMTIMER2A, Nevent_h.NEVENT_FMTIMER2B);
        } else {
            Opntimer.opna_timer(Fmboard.g_opna + opna_idx * OPNA.SIZEOF, ldu8(pConfig + NP2CFG.spbopt) & 0xc0 | 0x10, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        }
        st8(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend, 1);
        // はじめからFM6音
        Opngenc.opngen_setcfg(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x3f);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.spbopt) & 7, s_0);
        st16(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.spbopt) & 0x10) != 0 ? 0x000 : 0x100);
    }

    /**
     * Bind
     */
    public static void boardspb_bind() {
        Opna.opna_bind(Fmboard.g_opna + opna_idx * OPNA.SIZEOF);
        Cbuscore.cbuscore_attachsndex(0x188 - ldu16(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.base), spb_o, spb_i);
    }

    public static void boardspb_unbind() {
        Cbuscore.cbuscore_detachsndex(0x188 - ldu16(Fmboard.g_opna + opna_idx * OPNA.SIZEOF + OPNA.s + tagOpnaState.base));
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void boardspr_reset(int pConfig) {
        opna_idx = 0;
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_HAS_ADPCM | Opna_h.OPNA_HAS_VR | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, ldu8(pConfig + NP2CFG.spbopt) & 0xc0 | 0x10, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opna.opna_reset(Fmboard.g_opna + 1 * OPNA.SIZEOF, Opna_h.OPNA_MODE_3438 | Opna_h.OPNA_HAS_VR);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend, 1);
        // はじめからFM6音
        st8(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.s + tagOpnaState.extend, 1);
        // はじめからFM6音
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x0f);
        Opngenc.opngen_setcfg(Fmboard.g_opna + 1 * OPNA.SIZEOF + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x0f);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.spbopt) & 7, s_0);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.spbopt) & 0x10) != 0 ? 0x000 : 0x100);
    }

    /**
     * Bind
     */
    public static void boardspr_bind() {
        Opna.opna_bind(Fmboard.g_opna);
        Opna.opna_bind(Fmboard.g_opna + 1 * OPNA.SIZEOF);
        Cbuscore.cbuscore_attachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base), spb_o, spb_i);
        Cbuscore.cbuscore_attachsndex(0x588 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base), spr_o, spr_i);
    }

    public static void boardspr_unbind() {
        Cbuscore.cbuscore_detachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base));
        Cbuscore.cbuscore_detachsndex(0x588 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base));
    }
}
