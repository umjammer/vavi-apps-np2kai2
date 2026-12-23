// ported from np2kai: cbus/boardws.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Cs4231g;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Oplgenc;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opna_h;
import vavi.apps.np2kai2.sound.Opngen_h;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Opntimer;
import vavi.apps.np2kai2.sound.Pcm86g;
import vavi.apps.np2kai2.sound.Psggenc;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.CBUSPNPCARD;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.WAVESTAR;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._MPU98II;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * boardws.c
 */
@SuppressWarnings("unused")
public final class Boardws {

    private Boardws() {}

    public static final int wavestar = alloc(WAVESTAR.SIZEOF, 4);
    public static int s_wavestar_bound = 0;
    public static final int s_unlock_sequence = alloc(5, 4);
    /**
     * ISA/C-Bus PnP serial identifier: WBT0211, serial 00000001h, checksum EEh.
     */
    public static final int s_pnp_serial = alloc(9, 4);
    /**
     * Resource stream.  Configurable fields are rebuilt from the WaveStar options.
     */
    public static final int s_pnp_resources = alloc(36, 4);
    public static final int s_opna_out = alloc(16, 4);
    public static final int s_opna_in = alloc(16, 4);
    /**
     * ---- C-Bus Plug and Play board description ----
     */
    public static int s_pnp_slot = -1;
    public static final int s_wavestar_pnp_card = alloc(CBUSPNPCARD.SIZEOF, 4);

    public static final int fp_boardws_codec_in = fn((Fn.I_I) Boardws::boardws_codec_in);
    public static final int fp_boardws_codec_out = fn((Fn.V_II) Boardws::boardws_codec_out);
    public static final int fp_boardws_dummy_in = fn((Fn.I_I) Boardws::boardws_dummy_in);
    public static final int fp_boardws_dummy_out = fn((Fn.V_II) Boardws::boardws_dummy_out);
    public static final int fp_boardws_extendchannel = fn((Fn.V_I) Boardws::boardws_extendchannel);
    public static final int fp_boardws_i462 = fn((Fn.I_I) Boardws::boardws_i462);
    public static final int fp_boardws_i464 = fn((Fn.I_I) Boardws::boardws_i464);
    public static final int fp_boardws_i4d2 = fn((Fn.I_I) Boardws::boardws_i4d2);
    public static final int fp_boardws_o462 = fn((Fn.V_II) Boardws::boardws_o462);
    public static final int fp_boardws_o464 = fn((Fn.V_II) Boardws::boardws_o464);
    public static final int fp_boardws_o466 = fn((Fn.V_II) Boardws::boardws_o466);
    public static final int fp_boardws_o4d2 = fn((Fn.V_II) Boardws::boardws_o4d2);
    public static final int fp_boardws_opna_i188 = fn((Fn.I_I) Boardws::boardws_opna_i188);
    public static final int fp_boardws_opna_i18a = fn((Fn.I_I) Boardws::boardws_opna_i18a);
    public static final int fp_boardws_opna_i18c = fn((Fn.I_I) Boardws::boardws_opna_i18c);
    public static final int fp_boardws_opna_i18e = fn((Fn.I_I) Boardws::boardws_opna_i18e);
    public static final int fp_boardws_opna_o188 = fn((Fn.V_II) Boardws::boardws_opna_o188);
    public static final int fp_boardws_opna_o18a = fn((Fn.V_II) Boardws::boardws_opna_o18a);
    public static final int fp_boardws_opna_o18c = fn((Fn.V_II) Boardws::boardws_opna_o18c);
    public static final int fp_boardws_opna_o18e = fn((Fn.V_II) Boardws::boardws_opna_o18e);
    public static final int fp_boardws_pnp_read_config = fn((Fn.I_III) Boardws::boardws_pnp_read_config);
    public static final int fp_boardws_pnp_reset_config = fn((Fn.V_I) Boardws::boardws_pnp_reset_config);
    public static final int fp_boardws_pnp_write_config = fn((Fn.V_IIII) Boardws::boardws_pnp_write_config);

    static final int s_0 = cstr("WaveStar");

    /** initial values of the static data */
    public static void init_() {
        init8(s_unlock_sequence, 0xa6, 0xd3, 0x69, 0xb4, 0x5a);
        init8(s_pnp_serial, 0x5c, 0x54, 0x02, 0x11, 0x01, 0x00, 0x00, 0x00, 0xee);
        init8(s_pnp_resources,
                0x0a, 0x10, 0x00, 0x15, 0x5c, 0x54, 0x02, 0x11, 0x00, 0x4b, 0x60, 0xa4, 0x0e, 0x4b, 0xd0, 0xe0,
                0x04, 0x4b, 0x88, 0x01, 0x08, 0x4b, 0xd2, 0x04, 0x01, 0x22, 0x00, 0x10, 0x22, 0x00, 0x04, 0x2a,
                0x08, 0x00, 0x79, 0x00);
        init32(s_opna_out, fp_boardws_opna_o188, fp_boardws_opna_o18a, fp_boardws_opna_o18c, fp_boardws_opna_o18e);
        init32(s_opna_in, fp_boardws_opna_i188, fp_boardws_opna_i18a, fp_boardws_opna_i18c, fp_boardws_opna_i18e);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.name, s_0);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.serial, s_pnp_serial);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.resources, s_pnp_resources);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.resources_size, 36);
        st8(s_wavestar_pnp_card + CBUSPNPCARD.logical_devices, 1);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.reset_config, fp_boardws_pnp_reset_config);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.read_config, fp_boardws_pnp_read_config);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.write_config, fp_boardws_pnp_write_config);
        st32(s_wavestar_pnp_card + CBUSPNPCARD.userdata, wavestar);
    }

    public static void boardws_build_pnp_resources() {
        int irqmask = 0;
        int i = 0;
        int sum = 0;
        // FM/86-compatible I/O range.
        st8(s_pnp_resources + 18, ldu16(wavestar + WAVESTAR.fm_port) & 0xff);
        st8(s_pnp_resources + 19, ldu16(wavestar + WAVESTAR.fm_port) >> 8);
        // Sound IRQ.
        irqmask = 1 << ldu8(wavestar + WAVESTAR.irq) & 0xffff;
        st8(s_pnp_resources + 26, irqmask & 0xff);
        st8(s_pnp_resources + 27, irqmask >> 8);
        // MPU IRQ remains the board default; its MIDI engine/mapping is MPU-PC98II.
        irqmask = 1 << ldu8(wavestar + WAVESTAR.mpu_irq) & 0xffff;
        st8(s_pnp_resources + 29, irqmask & 0xff);
        st8(s_pnp_resources + 30, irqmask >> 8);
        // WSS DMA channel.
        st8(s_pnp_resources + 32, 1 << ldu8(wavestar + WAVESTAR.dma) & 0xff);
        // End-tag checksum makes the complete resource stream sum to zero.
        st8(s_pnp_resources + 35, 0);
        sum = 0;
        for (i = 0; Integer.compareUnsigned(i, 36) < 0; i++) {
            sum = sum + ldu8(s_pnp_resources + i) & 0xff;
        }
        st8(s_pnp_resources + 35, 0 - sum & 0xff);
    }

    public static void boardws_setfmvolume(int volume) {
        int i = 0;
        if (volume > 15) {
            volume = 15;
        }
        st8(wavestar + WAVESTAR.fm_volume, volume);
        Opngenc.opngen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * volume / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        Psggenc.psggen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * volume / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        Rhythmc.rhythm_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * volume / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        if (ldu8(Pccore.np2cfg + NP2CFG.usefmgen) != 0) {
            Opna.opna_fmgen_setallvolumeFM_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * volume / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            Opna.opna_fmgen_setallvolumePSG_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * volume / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            Opna.opna_fmgen_setallvolumeRhythmTotal_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * volume / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        }
        for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
            Rhythmc.rhythm_update(Fmboard.g_opna + i * OPNA.SIZEOF + OPNA.rhythm);
        }
    }

    public static int boardws_getfmvolume() {
        return ldu8(wavestar + WAVESTAR.fm_volume);
    }

    public static int boardws_getirq() {
        return ldu8(wavestar + WAVESTAR.irq);
    }

    public static int boardws_setirq(int irq) {
        if (irq != 12 && irq != 13) {
            return 1 == 0 ? 1 : 0;
        }
        if (ldu8(wavestar + WAVESTAR.irq) == irq) {
            return 1 == 1 ? 1 : 0;
        }
        if (s_wavestar_bound != 0) {
            boardws_detach_runtime_io();
        }
        st8(wavestar + WAVESTAR.irq, irq);
        if (ldu8(wavestar + WAVESTAR.pnp_enabled) != 0) {
            st8(wavestar + WAVESTAR.pnp_config + 0x70, irq);
            boardws_build_pnp_resources();
        }
        Opntimer.opna_timer(Fmboard.g_opna, irq == 13 ? 0x50 : 0xd0, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        st8(wavestar + WAVESTAR.saved_opna_irq, irq);
        st8(wavestar + WAVESTAR.saved_pcm_irq, ldu8(wavestar + WAVESTAR.pcm86_enabled) != 0 ? irq : 0xff);
        st8(Fmboard.cs4231 + _CS4231.dmairq, irq);
        if (s_wavestar_bound != 0) {
            boardws_attach_runtime_io();
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int boardws_getmpuirq() {
        return ldu8(wavestar + WAVESTAR.mpu_irq);
    }

    public static int boardws_setmpuirq(int irq) {
        if (irq != 3 && irq != 5 && irq != 6 && irq != 10 && irq != 12) {
            return 1 == 0 ? 1 : 0;
        }
        if (ldu8(wavestar + WAVESTAR.mpu_irq) == irq) {
            return 1 == 1 ? 1 : 0;
        }
        if (s_wavestar_bound != 0) {
            boardws_detach_runtime_io();
        }
        st8(wavestar + WAVESTAR.mpu_irq, irq);
        if (ldu8(wavestar + WAVESTAR.pnp_enabled) != 0) {
            st8(wavestar + WAVESTAR.pnp_config + 0x72, irq);
            boardws_build_pnp_resources();
        }
        if (s_wavestar_bound != 0) {
            boardws_attach_runtime_io();
        }
        return 1 == 1 ? 1 : 0;
    }

    /**
     * ---- YMF288/OPNA-compatible FM block ----
     */
    public static void boardws_opna_o188(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl, dat);
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
    }

    public static void boardws_opna_o18a(int port, int dat) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        Opna.opna_writeRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl), dat);
    }

    public static void boardws_opna_o18c(int port, int dat) {
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh, dat);
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
        }
    }

    public static void boardws_opna_o18e(int port, int dat) {
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0) {
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.data, dat);
            Opna.opna_writeExtendedRegister(Fmboard.g_opna, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh), dat);
        }
    }

    public static int boardws_opna_i188(int port) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 800000));
        // WORKAROUND: WaveStar�h���C�o��I/O�A�N�Z�X����������ƃG���[�ɂȂ�
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
    }

    public static int boardws_opna_i18a(int port) {
        int addr = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrl);
        if (addr == 0x0e) {
            return Fmboard.fmboard_getjoy(Fmboard.g_opna);
        }
        if (Integer.compareUnsigned(addr, 0x10) < 0) {
            return Opna.opna_readRegister(Fmboard.g_opna, addr);
        }
        if (addr == 0xff) {
            return 1;
        }
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.data);
    }

    public static int boardws_opna_i18c(int port) {
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) != 0 ? Opna.opna_readExtendedStatus(Fmboard.g_opna) : 0xff;
    }

    public static int boardws_opna_i18e(int port) {
        int addr = 0;
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend) == 0) {
            return 0xff;
        }
        addr = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.addrh);
        if (addr == 0x08 || addr == 0x0f) {
            return Opna.opna_readExtendedRegister(Fmboard.g_opna, addr);
        }
        return ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.data);
    }

    public static void boardws_extendchannel(int enable) {
        st8(Fmboard.g_opna + OPNA.s + tagOpnaState.extend, enable);
        if (enable != 0) {
            Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 6, Opngen_h.OPN_STEREO | 0x07);
        } else {
            Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_MONORAL | 0x07);
            Rhythmc.rhythm_setreg(Fmboard.g_opna + OPNA.rhythm, 0x10, 0xff);
        }
    }

    public static void boardws_dummy_out(int port, int value) {
    }

    public static int boardws_dummy_in(int port) {
        return 0;
    }

    public static void boardws_o462(int port, int val) {
        if (ldu8(wavestar + WAVESTAR.unlock_index) < 5 && val == ldu8(s_unlock_sequence + ldu8(wavestar + WAVESTAR.unlock_index))) {
            st8(wavestar + WAVESTAR.unlock_index, ldu8(wavestar + WAVESTAR.unlock_index) + 1 & 0xff);
            if (ldu8(wavestar + WAVESTAR.unlock_index) == 5) {
                st8(wavestar + WAVESTAR.compat_status, 0x0b);
            }
        } else if (val == ldu8(s_unlock_sequence)) {
            st8(wavestar + WAVESTAR.unlock_index, 1);
        } else {
            st8(wavestar + WAVESTAR.unlock_index, 0);
        }
    }

    public static int boardws_i462(int port) {
        return 0xff;
    }

    public static int boardws_device_active() {
        if (ldu8(wavestar + WAVESTAR.pnp_enabled) == 0) {
            return 1 == 1 ? 1 : 0;
        }
        return (ldu8(wavestar + WAVESTAR.pnp_config + 0x30) & 1) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static int boardws_codec_port(int port) {
        return (port - ldu16(wavestar + WAVESTAR.compat_port) >>> 1) + ldu16(Fmboard.cs4231 + _CS4231.port) + 1;
    }

    public static void boardws_codec_out(int port, int value) {
        int codec_port = boardws_codec_port(port);
        // WaveStar routes CS4231 AUX1-L to its FM/SSG/rhythm level control.
        if (codec_port - ldu16(Fmboard.cs4231 + _CS4231.port) == 0x05 && (ldu8(Fmboard.cs4231 + _CS4231.index) & 0x1f) == 0x02) {
            int codec_value = value;
            if (codec_value >= 0x10) {
                codec_value = 15;
            }
            boardws_setfmvolume(~codec_value & 15);
            Oplgenc.oplgen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            value = codec_value;
        }
        Cs4231io.cs4231io0_w8(codec_port, value);
    }

    public static int boardws_codec_in(int port) {
        return Cs4231io.cs4231io0_r8(boardws_codec_port(port));
    }

    public static void boardws_detach_compat_ports(int base) {
        int off = 0;
        for (off = 0; Integer.compareUnsigned(off, 0x0e) <= 0; off += 2) {
            Iocore.iocore_detachout(base + off);
            Iocore.iocore_detachinp(base + off);
        }
    }

    public static void boardws_update_ports() {
        int base = ldu16(wavestar + WAVESTAR.compat_port);
        boardws_detach_compat_ports(base);
        if (boardws_device_active() == 0) {
            st8(Fmboard.g_pcm86 + _PCM86.irq, 0xff);
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, 0xff);
            return;
        }
        Iocore.iocore_attachout(base + 2, fp_boardws_o462);
        Iocore.iocore_attachout(base + 4, fp_boardws_o464);
        Iocore.iocore_attachinp(base + 2, fp_boardws_i462);
        if (ldu8(wavestar + WAVESTAR.wss_mode) != 0) {
            Iocore.iocore_attachout(base + 6, fp_boardws_codec_out);
            Iocore.iocore_attachout(base + 8, fp_boardws_codec_out);
            Iocore.iocore_attachout(base + 0x0a, fp_boardws_codec_out);
            Iocore.iocore_attachout(base + 0x0c, fp_boardws_codec_out);
            Iocore.iocore_attachinp(base + 4, fp_boardws_codec_in);
            Iocore.iocore_attachinp(base + 6, fp_boardws_codec_in);
            Iocore.iocore_attachinp(base + 8, fp_boardws_codec_in);
            Iocore.iocore_attachinp(base + 0x0a, fp_boardws_codec_in);
            Iocore.iocore_attachinp(base + 0x0c, fp_boardws_codec_in);
            st8(Fmboard.g_pcm86 + _PCM86.irq, 0xff);
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, 0xff);
        } else {
            Iocore.iocore_attachout(base, Pcm86io.fp_pcm86_oa460);
            Iocore.iocore_attachout(base + 6, fp_boardws_o466);
            if (ldu8(wavestar + WAVESTAR.pcm86_enabled) != 0) {
                Iocore.iocore_attachout(base + 8, Pcm86io.fp_pcm86_oa468);
                Iocore.iocore_attachout(base + 0x0a, Pcm86io.fp_pcm86_oa46a);
                Iocore.iocore_attachout(base + 0x0c, Pcm86io.fp_pcm86_oa46c);
            } else {
                Iocore.iocore_attachout(base + 8, fp_boardws_dummy_out);
                Iocore.iocore_attachout(base + 0x0a, fp_boardws_dummy_out);
                Iocore.iocore_attachout(base + 0x0c, fp_boardws_dummy_out);
            }
            Iocore.iocore_attachinp(base, Pcm86io.fp_pcm86_ia460);
            Iocore.iocore_attachinp(base + 4, fp_boardws_i464);
            Iocore.iocore_attachinp(base + 6, Pcm86io.fp_pcm86_ia466);
            if (ldu8(wavestar + WAVESTAR.pcm86_enabled) != 0) {
                Iocore.iocore_attachinp(base + 8, Pcm86io.fp_pcm86_ia468);
                Iocore.iocore_attachinp(base + 0x0a, Pcm86io.fp_pcm86_ia46a);
            } else {
                Iocore.iocore_attachinp(base + 8, fp_boardws_dummy_in);
                Iocore.iocore_attachinp(base + 0x0a, fp_boardws_dummy_in);
            }
            Iocore.iocore_attachinp(base + 0x0c, fp_boardws_dummy_in);
            Iocore.iocore_attachinp(base + 0x0e, fp_boardws_dummy_in);
            st8(Fmboard.g_pcm86 + _PCM86.irq, ldu8(wavestar + WAVESTAR.pcm86_enabled) != 0 ? ldu8(wavestar + WAVESTAR.saved_pcm_irq) : 0xff);
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, ldu8(wavestar + WAVESTAR.saved_opna_irq));
        }
    }

    public static void boardws_o464(int port, int val) {
        if (ldu8(wavestar + WAVESTAR.unlock_index) == 5) {
            if (val == 0x04) {
                st8(wavestar + WAVESTAR.wss_mode, 1);
                st8(wavestar + WAVESTAR.compat_status, 0x0c);
            } else {
                st8(wavestar + WAVESTAR.wss_mode, 0);
                st8(wavestar + WAVESTAR.compat_status, 0x08);
            }
            boardws_update_ports();
        }
        if (val == 0x09) {
            st8(wavestar + WAVESTAR.compat_status, 0xff);
        }
    }

    public static int boardws_i464(int port) {
        int ret = 0;
        if (ldu8(wavestar + WAVESTAR.unlock_index) != 5) {
            st8(wavestar + WAVESTAR.compat_status, 0xff);
        }
        ret = ldu8(wavestar + WAVESTAR.compat_status);
        st8(wavestar + WAVESTAR.compat_status, ldu8(wavestar + WAVESTAR.compat_status) == 0x00 ? 0xff : 0x00);
        return ret;
    }

    public static void boardws_o466(int port, int val) {
        Pcm86io.pcm86_oa466(port, val);
        if ((val & 0xe0) == 0x00) {
            boardws_setfmvolume(~val & 15);
        }
    }

    /**
     * ---- 04D2h board-specific register ----
     */
    public static void boardws_o4d2(int port, int dat) {
        st8(wavestar + WAVESTAR.trap_4d2, dat);
        if (dat >= 0x20 && dat < 0x7f) {
        }
    }

    public static int boardws_i4d2(int port) {
        return ldu8(wavestar + WAVESTAR.trap_4d2);
    }

    public static void boardws_pnp_reset_config(int userdata) {
        int ws = 0;
        ws = userdata;
        Libc.memset(ws + WAVESTAR.pnp_config, 0, 256);
        st8(ws + WAVESTAR.pnp_config + 0x07, 0);
        st8(ws + WAVESTAR.pnp_config + 0x30, 1);
        st8(ws + WAVESTAR.pnp_config + 0x60, ldu16(wavestar + WAVESTAR.compat_port) >> 8);
        st8(ws + WAVESTAR.pnp_config + 0x61, ldu16(wavestar + WAVESTAR.compat_port) & 0xff);
        st8(ws + WAVESTAR.pnp_config + 0x62, ldu16(wavestar + WAVESTAR.mpu_port) >> 8);
        st8(ws + WAVESTAR.pnp_config + 0x63, ldu16(wavestar + WAVESTAR.mpu_port) & 0xff);
        st8(ws + WAVESTAR.pnp_config + 0x64, ldu16(wavestar + WAVESTAR.fm_port) >> 8);
        st8(ws + WAVESTAR.pnp_config + 0x65, ldu16(wavestar + WAVESTAR.fm_port) & 0xff);
        st8(ws + WAVESTAR.pnp_config + 0x66, ldu16(wavestar + WAVESTAR.diag_port) >> 8);
        st8(ws + WAVESTAR.pnp_config + 0x67, ldu16(wavestar + WAVESTAR.diag_port) & 0xff);
        st8(ws + WAVESTAR.pnp_config + 0x70, ldu8(wavestar + WAVESTAR.irq));
        st8(ws + WAVESTAR.pnp_config + 0x71, 0);
        st8(ws + WAVESTAR.pnp_config + 0x72, ldu8(wavestar + WAVESTAR.mpu_irq));
        st8(ws + WAVESTAR.pnp_config + 0x73, 0);
        st8(ws + WAVESTAR.pnp_config + 0x74, ldu8(wavestar + WAVESTAR.dma));
    }

    public static int boardws_pnp_get_io(int ws, int reg) {
        return ldu8(ws + WAVESTAR.pnp_config + reg) << 8 | ldu8(ws + WAVESTAR.pnp_config + (reg + 1 & 0xff));
    }

    public static void boardws_detach_runtime_io() {
        Cbuscore.cbuscore_detachsndex(ldu16(wavestar + WAVESTAR.fm_port));
        boardws_detach_compat_ports(ldu16(wavestar + WAVESTAR.compat_port));
        Iocore.iocore_detachout(ldu16(wavestar + WAVESTAR.diag_port));
        Iocore.iocore_detachinp(ldu16(wavestar + WAVESTAR.diag_port));
        Iocore.iocore_detachout(ldu16(wavestar + WAVESTAR.mpu_port));
        Iocore.iocore_detachinp(ldu16(wavestar + WAVESTAR.mpu_port));
        Iocore.iocore_detachout(ldu16(wavestar + WAVESTAR.mpu_port) + 2);
        Iocore.iocore_detachinp(ldu16(wavestar + WAVESTAR.mpu_port) + 2);
        Dmac.dmac_detach(Dmac_h.DMADEV_CS4231);
    }

    public static void boardws_attach_runtime_io() {
        if (boardws_device_active() == 0) {
            st8(Fmboard.g_pcm86 + _PCM86.irq, 0xff);
            st8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq, 0xff);
            Mpu98ii.mpu98ii_setaux(0, 0);
            return;
        }
        Cbuscore.cbuscore_attachsndex(ldu16(wavestar + WAVESTAR.fm_port), s_opna_out, s_opna_in);
        boardws_update_ports();
        Iocore.iocore_attachout(ldu16(wavestar + WAVESTAR.diag_port), fp_boardws_o4d2);
        Iocore.iocore_attachinp(ldu16(wavestar + WAVESTAR.diag_port), fp_boardws_i4d2);
        if (ldu8(Pccore.np2cfg + NP2CFG.mpuenable) != 0) {
            Mpu98ii.mpu98ii_setaux(ldu16(wavestar + WAVESTAR.mpu_port), ldu8(wavestar + WAVESTAR.mpu_irq));
            Iocore.iocore_attachout(ldu16(wavestar + WAVESTAR.mpu_port), Mpu98ii.fp_mpu98ii_o0);
            Iocore.iocore_attachinp(ldu16(wavestar + WAVESTAR.mpu_port), Mpu98ii.fp_mpu98ii_i0);
            Iocore.iocore_attachout(ldu16(wavestar + WAVESTAR.mpu_port) + 2, Mpu98ii.fp_mpu98ii_o2);
            Iocore.iocore_attachinp(ldu16(wavestar + WAVESTAR.mpu_port) + 2, Mpu98ii.fp_mpu98ii_i2);
        } else {
            Mpu98ii.mpu98ii_setaux(0, 0);
        }
        if (ldu8(Fmboard.cs4231 + _CS4231.dmach) != 0xff) {
            Dmac.dmac_attach(Dmac_h.DMADEV_CS4231, ldu8(Fmboard.cs4231 + _CS4231.dmach));
        }
    }

    public static void boardws_apply_pnp_config() {
        int io = 0;
        int irq = 0;
        int dma = 0;
        if (ldu8(wavestar + WAVESTAR.pnp_enabled) == 0) {
            return;
        }
        if (s_wavestar_bound != 0) {
            boardws_detach_runtime_io();
        }
        io = boardws_pnp_get_io(wavestar, 0x60);
        if (io != 0) {
            st16(wavestar + WAVESTAR.compat_port, io);
        }
        io = boardws_pnp_get_io(wavestar, 0x62);
        if (io != 0) {
            st16(wavestar + WAVESTAR.mpu_port, io);
        }
        io = boardws_pnp_get_io(wavestar, 0x64);
        if (io != 0) {
            st16(wavestar + WAVESTAR.fm_port, io);
        }
        io = boardws_pnp_get_io(wavestar, 0x66);
        if (io != 0) {
            st16(wavestar + WAVESTAR.diag_port, io);
        }
        irq = ldu8(wavestar + WAVESTAR.pnp_config + 0x70);
        if (irq == 12 || irq == 13) {
            st8(wavestar + WAVESTAR.irq, irq);
        }
        irq = ldu8(wavestar + WAVESTAR.pnp_config + 0x72);
        if (irq > 0 && irq < 16) {
            st8(wavestar + WAVESTAR.mpu_irq, irq);
        }
        dma = ldu8(wavestar + WAVESTAR.pnp_config + 0x74);
        if (dma == 0 || dma == 3) {
            st8(wavestar + WAVESTAR.dma, dma);
        }
        Opntimer.opna_timer(Fmboard.g_opna, ldu8(wavestar + WAVESTAR.irq) == 13 ? 0x50 : 0xd0, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, ldu16(wavestar + WAVESTAR.fm_port) == 0x0288 ? 0x100 : 0);
        st8(wavestar + WAVESTAR.saved_opna_irq, ldu8(wavestar + WAVESTAR.irq));
        st8(wavestar + WAVESTAR.saved_pcm_irq, ldu8(wavestar + WAVESTAR.pcm86_enabled) != 0 ? ldu8(wavestar + WAVESTAR.irq) : 0xff);
        st8(Fmboard.cs4231 + _CS4231.dmairq, ldu8(wavestar + WAVESTAR.irq));
        st8(Fmboard.cs4231 + _CS4231.dmach, ldu8(wavestar + WAVESTAR.dma));
        st16(Fmboard.cs4231 + _CS4231.port + 2, ldu16(wavestar + WAVESTAR.compat_port));
        st16(Fmboard.cs4231 + _CS4231.port + 8, ldu16(wavestar + WAVESTAR.fm_port));
        st16(Fmboard.cs4231 + _CS4231.port + 20, ldu16(wavestar + WAVESTAR.mpu_port));
        st16(Fmboard.cs4231 + _CS4231.port + 30, ldu16(wavestar + WAVESTAR.compat_port));
        boardws_build_pnp_resources();
        if (s_wavestar_bound != 0) {
            boardws_attach_runtime_io();
        }
    }

    public static int boardws_pnp_read_config(int userdata, int ldn, int reg) {
        int ws = 0;
        ws = userdata;
        if (ldn != 0) {
            return 0xff;
        }
        return ldu8(ws + WAVESTAR.pnp_config + reg);
    }

    public static void boardws_pnp_write_config(int userdata, int ldn, int reg, int value) {
        int ws = 0;
        ws = userdata;
        if (ldn != 0) {
            return;
        }
        st8(ws + WAVESTAR.pnp_config + reg, value);
        if (reg == 0x30 || reg >= 0x60 && reg <= 0x75) {
            boardws_apply_pnp_config();
        }
    }

    public static void boardws_reset(int pConfig) {
        Libc.memset(wavestar, 0, WAVESTAR.SIZEOF);
        st8(wavestar + WAVESTAR.fm_volume, 15);
        st8(wavestar + WAVESTAR.compat_status, 0xff);
        st8(wavestar + WAVESTAR.trap_4d2, 0xff);
        st16(wavestar + WAVESTAR.compat_port, 0xa460);
        st16(wavestar + WAVESTAR.mpu_port, 0xe0d0);
        st16(wavestar + WAVESTAR.fm_port, ldu16(pConfig + NP2CFG.sndwsio) == 0x0288 ? 0x0288 : 0x0188);
        st16(wavestar + WAVESTAR.diag_port, 0x04d2);
        st8(wavestar + WAVESTAR.irq, ldu8(pConfig + NP2CFG.sndwsirq) == 13 ? 13 : 12);
        st8(wavestar + WAVESTAR.mpu_irq, 10);
        st8(wavestar + WAVESTAR.dma, ldu8(pConfig + NP2CFG.sndwsdma) == 0 ? 0 : 3);
        st8(wavestar + WAVESTAR.pnp_enabled, ldu8(pConfig + NP2CFG.sndwspnp) != 0 ? 1 : 0);
        st8(wavestar + WAVESTAR.pcm86_enabled, ldu8(pConfig + NP2CFG.sndwspcm) != 0 ? 1 : 0);
        Opna.opna_reset(Fmboard.g_opna, Opna_h.OPNA_MODE_2608 | Opna_h.OPNA_HAS_FM | Opna_h.OPNA_HAS_TIMER | Opna_h.OPNA_S98);
        Opntimer.opna_timer(Fmboard.g_opna, ldu8(wavestar + WAVESTAR.irq) == 13 ? 0x50 : 0xd0, Nevent_h.NEVENT_FMTIMERA, Nevent_h.NEVENT_FMTIMERB);
        Opngenc.opngen_setcfg(Fmboard.g_opna + OPNA.opngen, 3, Opngen_h.OPN_STEREO | 0x38);
        st16(Fmboard.g_opna + OPNA.s + tagOpnaState.base, ldu16(wavestar + WAVESTAR.fm_port) == 0x0288 ? 0x100 : 0);
        Fmboard.fmboard_extreg(fp_boardws_extendchannel);
        st8(Fmboard.g_pcm86 + _PCM86.soundflags, 0x41);
        st8(Fmboard.g_pcm86 + _PCM86.irq, ldu8(wavestar + WAVESTAR.pcm86_enabled) != 0 ? ldu8(wavestar + WAVESTAR.irq) : 0xff);
        Fmboard.fmboard_extenable(1);
        st8(wavestar + WAVESTAR.saved_pcm_irq, ldu8(Fmboard.g_pcm86 + _PCM86.irq));
        st8(wavestar + WAVESTAR.saved_opna_irq, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq));
        Cs4231io.cs4231io_reset_ex(ldu8(wavestar + WAVESTAR.irq), ldu8(wavestar + WAVESTAR.dma), ldu16(wavestar + WAVESTAR.compat_port), ldu16(wavestar + WAVESTAR.mpu_port), 0x80);
        st8(Fmboard.cs4231 + _CS4231.dmairq, ldu8(wavestar + WAVESTAR.irq));
        st16(Fmboard.cs4231 + _CS4231.port + 8, ldu16(wavestar + WAVESTAR.fm_port));
        if (ldu8(pConfig + NP2CFG.mpuenable) != 0) {
            Mpu98ii.mpu98ii_setaux(ldu16(wavestar + WAVESTAR.mpu_port), ldu8(wavestar + WAVESTAR.mpu_irq));
        } else {
            Mpu98ii.mpu98ii_setaux(0, 0);
        }
        s_pnp_slot = -1;
        if (ldu8(wavestar + WAVESTAR.pnp_enabled) != 0) {
            boardws_pnp_reset_config(wavestar);
            boardws_build_pnp_resources();
            s_pnp_slot = Cbuspnp.cbuspnp_register_card(s_wavestar_pnp_card);
        }
        boardws_setfmvolume(15);
        Oplgenc.oplgen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
    }

    public static void boardws_bind() {
        if (ldu8(wavestar + WAVESTAR.pnp_enabled) != 0) {
            boardws_apply_pnp_config();
        } else {
            if (ldu8(wavestar + WAVESTAR.saved_opna_irq) == 12 || ldu8(wavestar + WAVESTAR.saved_opna_irq) == 13) {
                st8(wavestar + WAVESTAR.irq, ldu8(wavestar + WAVESTAR.saved_opna_irq));
            }
            if (ldu8(Mpu98ii.mpu98 + _MPU98II.irqnum) > 0 && ldu8(Mpu98ii.mpu98 + _MPU98II.irqnum) < 16) {
                st8(wavestar + WAVESTAR.mpu_irq, ldu8(Mpu98ii.mpu98 + _MPU98II.irqnum));
            }
            if (ldu8(Fmboard.cs4231 + _CS4231.dmach) == 0 || ldu8(Fmboard.cs4231 + _CS4231.dmach) == 3) {
                st8(wavestar + WAVESTAR.dma, ldu8(Fmboard.cs4231 + _CS4231.dmach));
            }
        }
        Opna.opna_bind(Fmboard.g_opna);
        Sound.sound_streamregist(Fmboard.g_pcm86, Pcm86g.fp_pcm86gen_getpcm);
        Sound.sound_streamregist(Fmboard.cs4231, Cs4231g.fp_cs4231_getpcm);
        s_wavestar_bound = 1;
        boardws_attach_runtime_io();
        boardws_setfmvolume(ldu8(wavestar + WAVESTAR.fm_volume));
    }

    public static void boardws_unbind() {
        if (s_wavestar_bound != 0) {
            boardws_detach_runtime_io();
            s_wavestar_bound = 0;
        }
        Mpu98ii.mpu98ii_setaux(0, 0);
        if (s_pnp_slot >= 0) {
            Cbuspnp.cbuspnp_unregister_card(s_pnp_slot);
            s_pnp_slot = -1;
        }
    }
}
