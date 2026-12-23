// ported from np2kai: cbus/ct1745io.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Ct1741c;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ct1745io.c
 */
@SuppressWarnings("unused")
public final class Ct1745io {

    private Ct1745io() {}

    public static final int fp_sb16_i2400 = fn((Fn.I_I) Ct1745io::sb16_i2400);
    public static final int fp_sb16_i2500 = fn((Fn.I_I) Ct1745io::sb16_i2500);
    public static final int fp_sb16_i2500_AT = fn((Fn.I_I) Ct1745io::sb16_i2500_AT);
    public static final int fp_sb16_o2400 = fn((Fn.V_II) Ct1745io::sb16_o2400);
    public static final int fp_sb16_o2500 = fn((Fn.V_II) Ct1745io::sb16_o2500);
    public static final int fp_sb16_o2500_AT = fn((Fn.V_II) Ct1745io::sb16_o2500_AT);

    /**
     * Creative SoundBlaster16 mixer CT1745
     */
    public static void ct1745_mixer_reset() {
        Libc.memset(Fmboard.g_sb16 + SB16.mixreg, 0, 256);
        st32(Fmboard.g_sb16 + SB16.mixregexp + 192, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MASTER_LEFT, st32(Fmboard.g_sb16 + SB16.mixregexp + 196, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MASTER_RIGHT, st32(Fmboard.g_sb16 + SB16.mixregexp + 200, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_VOC_LEFT, st32(Fmboard.g_sb16 + SB16.mixregexp + 204, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_VOC_RIGHT, st32(Fmboard.g_sb16 + SB16.mixregexp + 208, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIDI_LEFT, st32(Fmboard.g_sb16 + SB16.mixregexp + 212, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIDI_RIGHT, 0xff))))))))))));
        st32(Fmboard.g_sb16 + SB16.mixregexp + 240, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_OUT_SW, 0x1f));
        st32(Fmboard.g_sb16 + SB16.mixregexp + 244, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_IN_SW_LEFT, 0x15));
        st32(Fmboard.g_sb16 + SB16.mixregexp + 248, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_IN_SW_RIGHT, 0x0b));
        st32(Fmboard.g_sb16 + SB16.mixregexp + 272, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_TREBLE_LEFT, st32(Fmboard.g_sb16 + SB16.mixregexp + 276, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_TREBLE_RIGHT, st32(Fmboard.g_sb16 + SB16.mixregexp + 280, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_BASS_LEFT, st32(Fmboard.g_sb16 + SB16.mixregexp + 284, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_BASS_RIGHT, 8))))))));
        st32(Fmboard.g_sb16 + SB16.mixregexp + 520, st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, 2 << 5));
    }

    public static void sb16_o2400(int port, int dat) {
        st8(Fmboard.g_sb16 + SB16.mixsel, dat);
    }

    public static void sb16_o2500(int port, int dat) {
        // printf("mixer port write %x %x¥n",dat,g_sb16.mixsel);
        if (ldu8(Fmboard.g_sb16 + SB16.mixsel) >= Ct1745io_h.MIXER_VOL_START && ldu8(Fmboard.g_sb16 + SB16.mixsel) <= Ct1745io_h.MIXER_VOL_END) {
            st8(Fmboard.g_sb16 + SB16.mixreg + ldu8(Fmboard.g_sb16 + SB16.mixsel), dat);
            st32(Fmboard.g_sb16 + SB16.mixregexp + ldu8(Fmboard.g_sb16 + SB16.mixsel) * 4, (int) (Libc.pow((double) (dat >> 3 & 0x1f) / 32.0, (double) 2) * (double) 255));
            // (int)(pow(dat / 255.0, 4) * 255);
            return;
        }
        switch (ldu8(Fmboard.g_sb16 + SB16.mixsel)) {
        case Ct1745io_h.MIXER_RESET:
            ct1745_mixer_reset();
            break;
        case 0x04:
            st32(Fmboard.g_sb16 + SB16.mixregexp + 200, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_VOC_LEFT, (dat & 0x0f) << 4));
            st32(Fmboard.g_sb16 + SB16.mixregexp + 204, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_VOC_RIGHT, dat & 0xf0));
            break;
        case 0x0a:
            st32(Fmboard.g_sb16 + SB16.mixregexp + 232, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIC, dat & 0x7));
            break;
        case 0x22:
            st32(Fmboard.g_sb16 + SB16.mixregexp + 192, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MASTER_LEFT, (dat & 0x0f) << 4));
            st32(Fmboard.g_sb16 + SB16.mixregexp + 196, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MASTER_RIGHT, dat & 0xf0));
            break;
        case 0x26:
            st32(Fmboard.g_sb16 + SB16.mixregexp + 208, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIDI_LEFT, (dat & 0x0f) << 4));
            st32(Fmboard.g_sb16 + SB16.mixregexp + 212, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIDI_RIGHT, dat & 0xf0));
            break;
        case 0x28:
            st32(Fmboard.g_sb16 + SB16.mixregexp + 216, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_CD_LEFT, (dat & 0x0f) << 4));
            st32(Fmboard.g_sb16 + SB16.mixregexp + 220, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_CD_RIGHT, dat & 0xf0));
            break;
        case 0x2e:
            st32(Fmboard.g_sb16 + SB16.mixregexp + 224, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_LINE_LEFT, (dat & 0x0f) << 4));
            st32(Fmboard.g_sb16 + SB16.mixregexp + 228, st8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_LINE_RIGHT, dat & 0xff));
        case 0x80:
            Ct1741c.ct1741_set_dma_irq(dat & ~0xf0);
            // reservedビットは0扱い
            break;
        case 0x81:
            Ct1741c.ct1741_set_dma_ch(dat & ~0x14);
            // reservedビットは0扱い
            break;
        case 0x83:
        default:
            break;
        }
    }

    public static void sb16_o2500_AT(int port, int dat) {
        if (ldu8(Fmboard.g_sb16 + SB16.mixsel) == 0x80) {
            switch (dat) {
            case 1:
                break;
            case 2:
                dat = 8;
                break;
            case 4:
                break;
            case 8:
                dat = 2;
                break;
            }
        } else if (ldu8(Fmboard.g_sb16 + SB16.mixsel) == 0x81) {
            switch (dat) {
            case 1:
                dat = 1;
                break;
            case 2:
                break;
            case 4:
                break;
            case 8:
                dat = 2;
                break;
            }
        }
        sb16_o2500(port, dat);
    }

    public static int sb16_i2400(int port) {
        return ldu8(Fmboard.g_sb16 + SB16.mixsel);
    }

    public static int sb16_i2500(int port) {
        // printf("mixer port read %x %x¥n",g_sb16.mixreg[g_sb16.mixsel],g_sb16.mixsel);
        if (ldu8(Fmboard.g_sb16 + SB16.mixsel) >= Ct1745io_h.MIXER_VOL_START && ldu8(Fmboard.g_sb16 + SB16.mixsel) <= Ct1745io_h.MIXER_VOL_END) {
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + ldu8(Fmboard.g_sb16 + SB16.mixsel));
        }
        switch (ldu8(Fmboard.g_sb16 + SB16.mixsel)) {
        case 0x04:
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_VOC_LEFT) + ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_VOC_RIGHT) << 1 & 0xff;
        case 0x22:
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MASTER_LEFT) + ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MASTER_RIGHT) << 1 & 0xff;
        case 0x26:
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIDI_LEFT) + ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIDI_RIGHT) << 1 & 0xff;
        case 0x28:
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_CD_LEFT) + ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_CD_RIGHT) << 1 & 0xff;
        case 0x2e:
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_LINE_LEFT) + ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_LINE_RIGHT) << 1 & 0xff;
        case 0x0a:
            return ldu8(Fmboard.g_sb16 + SB16.mixreg + Ct1745io_h.MIXER_MIC);
        case 0x80:
            return ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq) | 0xf0;
            // reservedビットは1扱い
        case 0x81:
            return ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum) | 0x14;
            // reservedビットは1扱い
        case 0x82:
            if (ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) == 0x41) {
                return 0x1;
            }
            if (ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) == 0x42) {
                return 0x2;
            }
            if (ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) == 0x43) {
                return 0x3;
            } else {
                return 0x40;
            }
        default:
            break;
        }
        return 0;
    }

    public static int sb16_i2500_AT(int port) {
        int ret = sb16_i2500(port);
        if (ldu8(Fmboard.g_sb16 + SB16.mixsel) == 0x80) {
            switch (ret) {
            case 1:
                break;
            case 2:
                ret = 8;
                break;
            case 4:
                break;
            case 8:
                ret = 2;
                break;
            }
        } else if (ldu8(Fmboard.g_sb16 + SB16.mixsel) == 0x81) {
            switch (ret) {
            case 1:
                ret = 1;
                break;
            case 2:
                ret = 8;
                break;
            case 4:
                break;
            case 8:
                break;
            }
        }
        return ret;
    }

    public static void ct1745io_reset() {
        ct1745_mixer_reset();
    }

    public static void ct1745io_bind() {
        Iocore.iocore_attachout(0x2400 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2400);
        // Mixer Chip Register Address Port
        Iocore.iocore_attachout(0x2500 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_o2500);
        // Mixer Chip Data Port
        Iocore.iocore_attachinp(0x2400 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2400);
        // Mixer Chip Register Address Port
        Iocore.iocore_attachinp(0x2500 + ldu16(Fmboard.g_sb16 + SB16.base), fp_sb16_i2500);
        // Mixer Chip Data Port
        // PC/AT互換機テスト
        if (ldu8(Pccore.np2cfg + NP2CFG.sndsb16at) != 0) {
            Iocore.iocore_attachout(0x224, fp_sb16_o2400);
            // Mixer Chip Register Address Port
            Iocore.iocore_attachout(0x225, fp_sb16_o2500_AT);
            // Mixer Chip Data Port
            Iocore.iocore_attachinp(0x224, fp_sb16_i2400);
            // Mixer Chip Register Address Port
            Iocore.iocore_attachinp(0x225, fp_sb16_i2500_AT);
        }
    }

    public static void ct1745io_unbind() {
        Iocore.iocore_detachout(0x2400 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Mixer Chip Register Address Port
        Iocore.iocore_detachout(0x2500 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Mixer Chip Data Port
        Iocore.iocore_detachinp(0x2400 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Mixer Chip Register Address Port
        Iocore.iocore_detachinp(0x2500 + ldu16(Fmboard.g_sb16 + SB16.base));
        // Mixer Chip Data Port
        // PC/AT互換機テスト
        if (ldu8(Pccore.np2cfg + NP2CFG.sndsb16at) != 0) {
            Iocore.iocore_detachout(0x224);
            // Mixer Chip Register Address Port
            Iocore.iocore_detachout(0x225);
            // Mixer Chip Data Port
            Iocore.iocore_detachinp(0x224);
            // Mixer Chip Register Address Port
            Iocore.iocore_detachinp(0x225);
        }
    }
}
