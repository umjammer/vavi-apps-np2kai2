// ported from np2kai: cbus/board26k.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * board26k.c
 */
@SuppressWarnings("unused")
public final class Board26k {

    private Board26k() {}

    public static final int opn_o = alloc(16, 4);
    public static final int opn_i = alloc(16, 4);

    public static final int fp_opn_i188 = fn((Fn.I_I) Board26k::opn_i188);
    public static final int fp_opn_i18a = fn((Fn.I_I) Board26k::opn_i18a);
    public static final int fp_opn_o188 = fn((Fn.V_II) Board26k::opn_o188);
    public static final int fp_opn_o18a = fn((Fn.V_II) Board26k::opn_o18a);

    static final int s_0 = cstr("26");

    /** initial values of the static data */
    public static void init_() {
        init32(opn_o, fp_opn_o188, fp_opn_o18a);
        init32(opn_i, fp_opn_i188, fp_opn_i18a);
    }

    public static void opn_o188(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
    }

    public static void opn_o18a(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        Opna.opna_writeRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static int opn_i188(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
    }

    public static int opn_i18a(int port) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        if (nAddress == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna);
        } else if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
            return Opna.opna_readRegister(Fmboard.g_opna, nAddress);
        }
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.data);
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void board26k_reset(int pConfig) {
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2203 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, ldu8(pConfig + NP2CFG.snd26opt) & 0xc0 | 0x10, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, 0x00);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.snd26opt) & 7, s_0);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.snd26opt) & 0x10) != 0 ? 0x000 : 0x100);
    }

    /**
     * Bind
     */
    public static void board26k_bind() {
        Opna.opna_bind(Fmboard.g_opna);
        Cbuscore.cbuscore_attachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base), opn_o, opn_i);
    }

    public static void board26k_unbind() {
        Cbuscore.cbuscore_detachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base));
    }
}
