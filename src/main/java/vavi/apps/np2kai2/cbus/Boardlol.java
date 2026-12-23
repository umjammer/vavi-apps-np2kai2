// ported from np2kai: cbus/boardlol.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opngeng;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Psggenc;
import vavi.apps.np2kai2.sound.Psggeng;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardlol.c
 */
@SuppressWarnings("unused")
public final class Boardlol {

    private Boardlol() {}

    public static final int opn_o = alloc(16, 4);
    public static final int opn_i = alloc(16, 4);

    public static final int fp_opn_i188 = fn((Fn.I_I) Boardlol::opn_i188);
    public static final int fp_opn_i18a = fn((Fn.I_I) Boardlol::opn_i18a);
    public static final int fp_opn_o188 = fn((Fn.V_II) Boardlol::opn_o188);
    public static final int fp_opn_o18a = fn((Fn.V_II) Boardlol::opn_o18a);

    static final int s_0 = cstr("26");

    /** initial values of the static data */
    public static void init_() {
        init32(opn_o, fp_opn_o188, fp_opn_o18a);
        init32(opn_i, fp_opn_i188, fp_opn_i18a);
    }

    /**
     * SNE Little Orchestra
     * YM2203(OPN) with panning
     */
    public static void opn_o188(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
    }

    public static void opn_o18a(int port, int dat) {
        int addr = 0;
        if ((ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl) & 0xb4) == 0xb4) {
            return;
        }
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        addr = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        S98.S98_put(S98_h.NORMAL2608, addr, dat);
        Opna.opna_writeRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl), dat);
        // if (addr < 0x10) {
        // if (addr != 0x0e) {
        // psggen_setreg(&psg1, addr, dat);
        // }
        // }
        // else if (addr < 0x100) {
        // if (addr < 0x30) {
        // if (addr == 0x28) {
        // if ((dat & 0x0f) < 3) {
        // opngen_keyon(dat & 0x0f, dat);
        // }
        // }
        // else {
        // fmtimer_setreg(addr, dat);
        // if (addr == 0x27) {
        // opnch[2].extop = dat & 0xc0;
        // }
        // }
        // }
        // else if (addr < 0xc0) {
        // opngen_setreg(0, addr, dat);
        // }
        // g_opna[0].s.reg[addr] = dat;
        // }
    }

    public static int opn_i188(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
    }

    public static int opn_i18a(int port) {
        int addr = 0;
        addr = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        if (addr == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna);
        } else if (Integer.compareUnsigned(addr, 0x10) < 0) {
            return Opna.opna_readRegister(Fmboard.g_opna, addr);
        }
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.data);
    }

    public static void psgpanset(int psg) {
        // SSGはR固定
        Psggenc.psggen_setpan(psg, 0, 1);
        Psggenc.psggen_setpan(psg, 1, 1);
        Psggenc.psggen_setpan(psg, 2, 1);
    }

    public static void boardlol_reset(int pConfig) {
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x007);
        Opntimer.opna_timer(Fmboard.g_opna, ldu8(pConfig + NP2CFG.snd26opt) & 0xc0 | 0x10, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.snd26opt) & 7, s_0);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.snd26opt) & 0x10) != 0 ? 0x000 : 0x100);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb4, 1 << 6);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb5, 1 << 6);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb6, 1 << 6);
    }

    public static void boardlol_bind() {
        psgpanset(Fmboard.g_opna);
        // fmboard_fmrestore(0, 0);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb4, 1 << 7);
        // OPNはL固定
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb5, 1 << 7);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb6, 1 << 7);
        Psggenc.psggen_restore(Fmboard.g_opna);
        Sound.sound_streamregist(Fmboard.g_opna + OPNA.opngen, Opngeng.fp_opngen_getpcm);
        Sound.sound_streamregist(Fmboard.g_opna + OPNA.opngen, Psggeng.fp_psggen_getpcm);
        Cbuscore.cbuscore_attachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base), opn_o, opn_i);
    }

    public static void boardlol_unbind() {
        Cbuscore.cbuscore_detachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base));
    }
}
