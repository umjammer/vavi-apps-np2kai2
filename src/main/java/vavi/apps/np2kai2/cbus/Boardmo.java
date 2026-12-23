// ported from np2kai: cbus/boardmo.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opl3;
import vavi.apps.np2kai2.sound.Opl3_h;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Psggenc;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.sound.Ymzadpcmc;
import vavi.apps.np2kai2.sound.Ymzadpcmg;
import vavi.apps.np2kai2.sound.mamebsd.Np2interop;
import vavi.apps.np2kai2.struct.MMOSTAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPL3;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct.tagOpl3State;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardmo.c
 */
@SuppressWarnings("unused")
public final class Boardmo {

    private Boardmo() {}

    public static int s_samplerate;
    public static final int mmostat = alloc(MMOSTAT.SIZEOF, 4);
    public static final int s_opl3_s1l = alloc(8192, 4);
    public static final int s_opl3_s1r = alloc(8192, 4);
    public static final int s_opl3_s2l = alloc(8192, 4);
    public static final int s_opl3_s2r = alloc(8192, 4);
    public static final int opn_o = alloc(16, 4);
    public static final int opn_i = alloc(16, 4);
    public static final int opl_o = alloc(16, 4);
    public static final int opl_i = alloc(16, 4);
    public static final int mmo_rate_table = alloc(16, 4);

    public static final int fp_boardmo_opl3_getpcm = fn((Fn.V_III) Boardmo::boardmo_opl3_getpcm);
    public static final int fp_boardmo_opl3_getpcm_dummy = fn((Fn.V_III) Boardmo::boardmo_opl3_getpcm_dummy);
    public static final int fp_mmo_id0d0 = fn((Fn.I_I) Boardmo::mmo_id0d0);
    public static final int fp_mmo_od0d0 = fn((Fn.V_II) Boardmo::mmo_od0d0);
    public static final int fp_mmo_od0d2 = fn((Fn.V_II) Boardmo::mmo_od0d2);
    public static final int fp_mmo_od4d0 = fn((Fn.V_II) Boardmo::mmo_od4d0);
    public static final int fp_mmo_timer = fn((Fn.V_I) Boardmo::mmo_timer);
    public static final int fp_opl_i288 = fn((Fn.I_I) Boardmo::opl_i288);
    public static final int fp_opl_i28a = fn((Fn.I_I) Boardmo::opl_i28a);
    public static final int fp_opl_i28c = fn((Fn.I_I) Boardmo::opl_i28c);
    public static final int fp_opl_i28e = fn((Fn.I_I) Boardmo::opl_i28e);
    public static final int fp_opl_o288 = fn((Fn.V_II) Boardmo::opl_o288);
    public static final int fp_opl_o28a = fn((Fn.V_II) Boardmo::opl_o28a);
    public static final int fp_opl_o28c = fn((Fn.V_II) Boardmo::opl_o28c);
    public static final int fp_opl_o28e = fn((Fn.V_II) Boardmo::opl_o28e);
    public static final int fp_opn_i188 = fn((Fn.I_I) Boardmo::opn_i188);
    public static final int fp_opn_i18a = fn((Fn.I_I) Boardmo::opn_i18a);
    public static final int fp_opn_o188 = fn((Fn.V_II) Boardmo::opn_o188);
    public static final int fp_opn_o18a = fn((Fn.V_II) Boardmo::opn_o18a);

    static final int s_0 = cstr("MO");

    /** initial values of the static data */
    public static void init_() {
        init32(opn_o, fp_opn_o188, fp_opn_o18a, fp_opl_o288, fp_opl_o28a);
        init32(opn_i, fp_opn_i188, fp_opn_i18a, fp_opl_i288, fp_opl_i28a);
        init32(opl_o, fp_opl_o288, fp_opl_o28a, fp_opl_o28c, fp_opl_o28e);
        init32(opl_i, fp_opl_i288, fp_opl_i28a, fp_opl_i28c, fp_opl_i28e);
        init32(mmo_rate_table, 22050, 11025, 7350, 5513);
    }

    public static void boardmo_setopnpan() {
        Psggenc.psggen_setpan(Fmboard.g_opna + OPNA.psg, 0, 2);
        Psggenc.psggen_setpan(Fmboard.g_opna + OPNA.psg, 1, 2);
        Psggenc.psggen_setpan(Fmboard.g_opna + OPNA.psg, 2, 2);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + 0xb4, 1 << 6);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + 0xb5, 1 << 6);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + 0xb6, 1 << 6);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb4, 1 << 6);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb5, 1 << 6);
        Opngenc.opngen_setreg(Fmboard.g_opna + OPNA.opngen, 0, 0xb6, 1 << 6);
    }

    /**
     * ---- OPN
     */
    public static void opn_o188(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
    }

    public static void opn_o18a(int port, int dat) {
        int nAddress = 0;
        nAddress = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        if ((nAddress & 0xb4) == 0xb4) {
            return;
        }
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        Opna.opna_writeRegister(Fmboard.g_opna, nAddress, dat);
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
     * ---- OPL3
     */
    public static void opl_o288(int port, int dat) {
        st8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl, dat);
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 8), 0, dat);
        }
    }

    public static void opl_o28a(int port, int dat) {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 8), 1, dat);
        }
        S98.S98_put(S98_h.NORMAL2608_2, ldu8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl), dat);
        Opl3.opl3_writeRegister(Fmboard.g_opl3 + 2 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl), dat);
    }

    public static void opl_o28c(int port, int dat) {
        st8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh, dat);
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 8), 2, dat);
        }
    }

    public static void opl_o28e(int port, int dat) {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            Np2interop.YMF262Write(ld32(Fmboard.g_mame_opl3 + 8), 3, dat);
        }
        S98.S98_put(S98_h.EXTEND2608_2, ldu8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh), dat);
        Opl3.opl3_writeExtendedRegister(Fmboard.g_opl3 + 2 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh), dat);
    }

    public static int opl_i288(int port) {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 8), 0);
        }
        return Opl3.opl3_readStatus(Fmboard.g_opl3 + 2 * OPL3.SIZEOF);
    }

    public static int opl_i28a(int port) {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 8), 1);
        }
        return Opl3.opl3_readRegister(Fmboard.g_opl3 + 2 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrl));
    }

    public static int opl_i28c(int port) {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 8), 2);
        }
        return Opl3.opl3_readStatus(Fmboard.g_opl3 + 2 * OPL3.SIZEOF);
    }

    public static int opl_i28e(int port) {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            return Np2interop.YMF262Read(ld32(Fmboard.g_mame_opl3 + 8), 3);
        }
        return Opl3.opl3_readExtendedRegister(Fmboard.g_opl3 + 2 * OPL3.SIZEOF, ldu8(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.s + tagOpl3State.addrh));
    }

    public static void boardmo_opl3_getpcm(int opl3, int pcm, int count) {
        final int fp = enter(16);
        final int buf = fp + 0;
        int out = 0;
        int volume = 0;
        st32(buf, s_opl3_s1l);
        st32(buf + 4, s_opl3_s1r);
        st32(buf + 8, s_opl3_s2l);
        st32(buf + 12, s_opl3_s2r);
        out = pcm;
        volume = ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100;
        while (count != 0) {
            int i = 0;
            int cc = Integer.compareUnsigned(count, 4096) < 0 ? count : 4096;
            Np2interop.YMF262UpdateOne(opl3, buf, cc);
            for (i = 0; Integer.compareUnsigned(i, cc) < 0; i++) {
                st32(out, ld32(out) + (lds16(s_opl3_s1l + i * 2) * volume >> 7));
                st32(out + 4, ld32(out + 4) + (lds16(s_opl3_s1r + i * 2) * volume >> 7));
                out += 8;
            }
            count -= cc;
        }
        leave(fp + 16);
    }

    public static void boardmo_opl3_getpcm_dummy(int opl3, int pcm, int count) {
        final int fp = enter(16);
        final int buf = fp + 0;
        st32(buf, s_opl3_s1l);
        st32(buf + 4, s_opl3_s1r);
        st32(buf + 8, s_opl3_s2l);
        st32(buf + 12, s_opl3_s2r);
        while (count != 0) {
            int cc = Integer.compareUnsigned(count, 4096) < 0 ? count : 4096;
            Np2interop.YMF262UpdateOne(opl3, buf, cc);
            count -= cc;
        }
        leave(fp + 16);
    }

    public static void boardmo_mame_reset() {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            if (s_samplerate != ld32(Sound.soundcfg + SOUNDCFG.rate)) {
                Np2interop.YMF262Shutdown(ld32(Fmboard.g_mame_opl3 + 8));
                st32(Fmboard.g_mame_opl3 + 8, Np2interop.YMF262Init(14400000, ld32(Sound.soundcfg + SOUNDCFG.rate)));
                s_samplerate = ld32(Sound.soundcfg + SOUNDCFG.rate);
            } else {
                Np2interop.YMF262ResetChip(ld32(Fmboard.g_mame_opl3 + 8), ld32(Sound.soundcfg + SOUNDCFG.rate));
            }
        }
    }

    public static void boardmo_mame_bind() {
        if (ld32(Fmboard.g_mame_opl3 + 8) == 0) {
            st32(Fmboard.g_mame_opl3 + 8, Np2interop.YMF262Init(14400000, ld32(Pccore.np2cfg + NP2CFG.samplingrate)));
            s_samplerate = ld32(Pccore.np2cfg + NP2CFG.samplingrate);
        }
        if (ld32(Fmboard.g_opl3 + 2 * OPL3.SIZEOF + OPL3.userdata) != 0) {
            Sound.sound_streamregist(ld32(Fmboard.g_mame_opl3 + 8), fp_boardmo_opl3_getpcm_dummy);
        } else {
            Sound.sound_streamregist(ld32(Fmboard.g_mame_opl3 + 8), fp_boardmo_opl3_getpcm);
        }
    }

    public static void mmo_timer(int item) {
        int rate = ld32(mmo_rate_table + (ld32(mmostat + MMOSTAT.reg + 36) >> 3 & 3) * 4);
        int samples = (ld32(mmostat + MMOSTAT.reg + 48) >> 2 & 7) + 1 << 4;
        if (samples == 0) {
            samples = 64;
        }
        Pic.pic_setirq(3);
        // 暫定で割り込みは3固定とする
        if (ld32(mmostat + MMOSTAT.playing) != 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_FMTIMER2A, (int) Long.divideUnsigned((ld32(Pccore.pccore + PCCORE.realclock) & 0xffffffffL) * (samples & 0xffffffffL), rate & 0xffffffffL), fp_mmo_timer, Nevent_h.NEVENT_RELATIVE);
        }
    }

    public static void mmo_od0d0(int port, int dat) {
    }

    public static int mmo_id0d0(int port) {
        st32(mmostat + MMOSTAT.irqflag, 0);
        Pic.pic_resetirq(3);
        return 1;
    }

    public static void mmo_od4d0(int port, int dat) {
        st32(mmostat + MMOSTAT.current_reg, dat);
    }

    public static void mmo_od0d2(int port, int dat) {
        // YMZ263B レジスタ操作
        st32(mmostat + MMOSTAT.reg + (ld32(mmostat + MMOSTAT.current_reg) & 0xf) * 4, dat);
        switch (ld32(mmostat + MMOSTAT.current_reg)) {
        case 0x09:
            if ((dat & 0x83) == 0x03) {
                // 暫定 YMZの値をOPNA delta_n換算
                int rate = 0;
                int base = 0;
                int delta_n = 0;
                int samples = (ld32(mmostat + MMOSTAT.reg + 48) >> 2 & 7) + 1 << 4;
                if (samples == 0) {
                    samples = 64;
                }
                rate = ld32(mmo_rate_table + (dat >> 3 & 3) * 4);
                base = Opngen_h.OPNA_CLOCK / 72;
                if (base == 0) {
                    delta_n = 0x0100;
                } else {
                    delta_n = (int) (((rate & 0xffffffffL) * (long) 0x10000 + (long) Integer.divideUnsigned(base, 2)) / (base & 0xffffffffL));
                    if (Integer.compareUnsigned(delta_n, 0x0100) < 0) {
                        delta_n = 0x0100;
                    } else if (Integer.compareUnsigned(delta_n, 0xffff) > 0) {
                        delta_n = 0xffff;
                    }
                }
                Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0, 0x81);
                Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0x0b, 0xff);
                Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0x01, 0xc0);
                Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0x09, delta_n & 0xff);
                Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0x0a, delta_n >>> 8 & 0xff);
                Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0, 0x80);
                st32(mmostat + MMOSTAT.playing, 1);
                st32(mmostat + MMOSTAT.stoppending, 0);
                Pic.pic_resetirq(3);
                st32(mmostat + MMOSTAT.irqflag, 0);
                Nevent.nevent_set(Nevent_h.NEVENT_FMTIMER2A, (int) Long.divideUnsigned((ld32(Pccore.pccore + PCCORE.realclock) & 0xffffffffL) * (samples & 0xffffffffL), rate & 0xffffffffL), fp_mmo_timer, Nevent_h.NEVENT_ABSOLUTE);
            }
            break;
        case 0x0A:
            if (dat == 0x00) {
                st32(mmostat + MMOSTAT.playing, 0);
            }
            break;
        case 0x0B:
            Ymzadpcmc.ymzadpcm_setreg(Fmboard.g_opna + OPNA.adpcm, 0x08, dat);
            break;
        case 0x0C:
            break;
        }
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void boardmo_reset(int pConfig) {
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2203 | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, ldu8(pConfig + NP2CFG.snd26opt) & 0xc0 | 0x10, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x007);
        Soundrom.soundrom_loadex(ldu8(pConfig + NP2CFG.snd26opt) & 7, s_0);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, (ldu8(pConfig + NP2CFG.snd26opt) & 0x10) != 0 ? 0x000 : 0x100);
        boardmo_setopnpan();
        Opl3.opl3_reset(Fmboard.g_opl3 + 2 * OPL3.SIZEOF, Opl3_h.OPL3_MODE_262);
        boardmo_mame_reset();
        Ymzadpcmc.ymzadpcm_reset(Fmboard.g_opna + OPNA.adpcm);
        Libc.memset(mmostat, 0, MMOSTAT.SIZEOF);
    }

    /**
     * Bind
     */
    public static void boardmo_bind() {
        boardmo_setopnpan();
        Opna.opna_bind(Fmboard.g_opna);
        boardmo_setopnpan();
        Opl3.opl3_bind(Fmboard.g_opl3 + 2 * OPL3.SIZEOF);
        boardmo_mame_bind();
        Cbuscore.cbuscore_attachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base), opn_o, opn_i);
        Cbuscore.cbuscore_attachsndex(0x288, opl_o, opl_i);
        Iocore.iocore_attachinp(0xd0d0, fp_mmo_id0d0);
        Iocore.iocore_attachout(0xd0d0, fp_mmo_od0d0);
        Iocore.iocore_attachout(0xd4d0, fp_mmo_od4d0);
        Iocore.iocore_attachout(0xd0d2, fp_mmo_od0d2);
        Sound.sound_streamregist(Fmboard.g_opna + OPNA.adpcm, Ymzadpcmg.fp_ymzadpcm_getpcm);
    }

    /**
     * Unbind
     */
    public static void boardmo_unbind() {
        Cbuscore.cbuscore_detachsndex(0x188 - ldu16(Fmboard.g_opna + OPNA.s + tagOpnaState.base));
        Cbuscore.cbuscore_detachsndex(0x288);
    }

    /**
     * Finalize
     */
    public static void boardmo_finalize() {
        if (ld32(Fmboard.g_mame_opl3 + 8) != 0) {
            Np2interop.YMF262Shutdown(ld32(Fmboard.g_mame_opl3 + 8));
            st32(Fmboard.g_mame_opl3 + 8, 0);
        }
    }
}
