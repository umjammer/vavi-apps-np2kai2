// ported from np2kai: cbus/ct1741io.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.sound.Ct1741_h;
import vavi.apps.np2kai2.sound.Ct1741c;
import vavi.apps.np2kai2.sound.Ct1741g;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.CT1741_PLAYINFO;
import vavi.apps.np2kai2.struct.CT1741_PLAYINFO_PIO;
import vavi.apps.np2kai2.struct.DMA_INFO;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.DSP_INFO_anon;
import vavi.apps.np2kai2.struct.DSP_INFO_anon_2;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._MPU98II;
import vavi.apps.np2kai2.struct._SMPU98;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ct1741io.c
 */
@SuppressWarnings("unused")
public final class Ct1741io {

    private Ct1741io() {}

    public static final int DSP_CMD_NONE = 0;
    public static final int DSP_CMD_GET_ASP_VERSION = 2;
    public static final int DSP_CMD_SET_ASP_MODE_REG = 4;
    public static final int DSP_CMD_SET_ASP_CODEC = 5;
    public static final int DSP_CMD_WRITE_ASP_REG = 14;
    public static final int DSP_CMD_READ_ASP_REG = 15;
    public static final int DSP_CMD_8BIT_PIO = 16;
    public static final int DSP_CMD_8BIT_DMA_SINGLE = 20;
    public static final int DSP_CMD_2BITADPCM_DMA_SINGLE = 22;
    public static final int DSP_CMD_2BITADPCM_DMA_SINGLE_WITH_REF = 23;
    public static final int DSP_CMD_8BIT_DMA_AUTOINIT = 28;
    public static final int DSP_CMD_2BITADPCM_DMA_AUTOINIT_WITH_REF = 31;
    public static final int DSP_CMD_8BIT_PIO_IN = 32;
    public static final int DSP_CMD_8BIT_DMA_SINGLE_IN = 36;
    public static final int DSP_CMD_POLLING_MIDI_IN = 48;
    public static final int DSP_CMD_INTERRUPT_MIDI_IN = 49;
    public static final int DSP_CMD_UART_POLLING_MIDI = 52;
    public static final int DSP_CMD_UART_INTERRUPT_MIDI = 53;
    public static final int DSP_CMD_UART_POLLING_MIDI_TIMESTAMP = 54;
    public static final int DSP_CMD_UART_INTERRUPT_MIDI_TIMESTAMP = 55;
    public static final int DSP_CMD_MIDI_OUT = 56;
    public static final int DSP_CMD_SET_DS_TRANSFER_TIMECONSTANT = 64;
    public static final int DSP_CMD_SET_DS_OUT_SAMPLINGRATE = 65;
    public static final int DSP_CMD_SET_DS_IN_SAMPLINGRATE = 66;
    public static final int DSP_CMD_SET_DSP_BLOCK_SIZE = 72;
    public static final int DSP_CMD_4BITADPCM_DMA_SINGLE = 116;
    public static final int DSP_CMD_4BITADPCM_DMA_SINGLE_WITH_REF = 117;
    public static final int DSP_CMD_3BITADPCM_DMA_SINGLE = 118;
    public static final int DSP_CMD_3BITADPCM_DMA_SINGLE_WITH_REF = 119;
    public static final int DSP_CMD_4BITADPCM_DMA_AUTOINIT_WITH_REF = 125;
    public static final int DSP_CMD_3BITADPCM_DMA_AUTOINIT_WITH_REF = 127;
    public static final int DSP_CMD_PAUSE_DAC_DURATION = 128;
    public static final int DSP_CMD_8BIT_HIGHSPEED_DMA_AUTOINIT = 144;
    public static final int DSP_CMD_8BIT_HIGHSPEED_DMA_SINGLE = 145;
    public static final int DSP_CMD_8BIT_HIGHSPEED_DMA_AUTOINIT_IN = 152;
    public static final int DSP_CMD_8BIT_HIGHSPEED_DMA_SINGLE_IN = 153;
    public static final int DSP_CMD_SET_MONO = 160;
    public static final int DSP_CMD_SET_STEREO = 168;
    public static final int DSP_CMD_PROGRAM_16BIT_DMA_BEGIN = 176;
    public static final int DSP_CMD_PROGRAM_16BIT_DMA_END = 191;
    public static final int DSP_CMD_PROGRAM_8BIT_DMA_BEGIN = 192;
    public static final int DSP_CMD_PROGRAM_8BIT_DMA_END = 207;
    public static final int DSP_CMD_PAUSE_8BIT_DMA = 208;
    public static final int DSP_CMD_SPEAKER_ON = 209;
    public static final int DSP_CMD_SPEAKER_OFF = 211;
    public static final int DSP_CMD_CONTINUE_8BIT_DMA = 212;
    public static final int DSP_CMD_PAUSE_16BIT_DMA = 213;
    public static final int DSP_CMD_CONTINUE_16BIT_DMA = 214;
    public static final int DSP_CMD_GET_SPEAKER_STATUS = 216;
    public static final int DSP_CMD_EXIT_16BIT_DMA_AUTOINIT = 217;
    public static final int DSP_CMD_EXIT_8BIT_DMA_AUTOINIT = 218;
    public static final int DSP_CMD_GET_DSP_ID = 224;
    public static final int DSP_CMD_GET_DSP_VERSION = 225;
    public static final int DSP_CMD_DSP_PROTECT = 226;
    public static final int DSP_CMD_GET_CR = 227;
    public static final int DSP_CMD_WRITE_TESTREG = 228;
    public static final int DSP_CMD_READ_TESTREG = 232;
    public static final int DSP_CMD_GEN_8BIT_IRQ = 242;
    public static final int DSP_CMD_GEN_16BIT_IRQ = 243;

    /**
     * コマンド長さ（引数の数）テーブル
     */
    public static final int ct1741dsp_cmdlentbl = alloc(256, 4);
    public static int ct1741dsp_read_data_data = 0;

    public static final int fp_ct1741dsp_read_data = fn((Fn.I_I) Ct1741io::ct1741dsp_read_data);
    public static final int fp_ct1741dsp_read_reset = fn((Fn.I_I) Ct1741io::ct1741dsp_read_reset);
    public static final int fp_ct1741dsp_read_rstatus = fn((Fn.I_I) Ct1741io::ct1741dsp_read_rstatus);
    public static final int fp_ct1741dsp_read_rstatus16 = fn((Fn.I_I) Ct1741io::ct1741dsp_read_rstatus16);
    public static final int fp_ct1741dsp_read_wstatus = fn((Fn.I_I) Ct1741io::ct1741dsp_read_wstatus);
    public static final int fp_ct1741dsp_write_data = fn((Fn.V_II) Ct1741io::ct1741dsp_write_data);
    public static final int fp_ct1741dsp_write_reset = fn((Fn.V_II) Ct1741io::ct1741dsp_write_reset);

    /**
     * コマンド長さ（引数の数）の取得
     */
    public static int ct1741dsp_getcmdlen(int cmd) {
        if (DSP_CMD_PROGRAM_16BIT_DMA_BEGIN <= cmd && cmd <= DSP_CMD_PROGRAM_16BIT_DMA_END) {
            return 3;
        }
        if (DSP_CMD_PROGRAM_8BIT_DMA_BEGIN <= cmd && cmd <= DSP_CMD_PROGRAM_8BIT_DMA_END) {
            return 3;
        }
        switch (cmd) {
        case DSP_CMD_GET_ASP_VERSION:
        case DSP_CMD_SET_ASP_MODE_REG:
        case DSP_CMD_READ_ASP_REG:
        case DSP_CMD_8BIT_PIO:
        case DSP_CMD_MIDI_OUT:
        case DSP_CMD_SET_DS_TRANSFER_TIMECONSTANT:
        case DSP_CMD_GET_DSP_ID:
        case DSP_CMD_DSP_PROTECT:
        case DSP_CMD_WRITE_TESTREG:
            return 1;
        case DSP_CMD_SET_ASP_CODEC:
        case DSP_CMD_WRITE_ASP_REG:
        case DSP_CMD_8BIT_DMA_SINGLE:
        case DSP_CMD_2BITADPCM_DMA_SINGLE:
        case DSP_CMD_2BITADPCM_DMA_SINGLE_WITH_REF:
        case DSP_CMD_8BIT_DMA_SINGLE_IN:
        case DSP_CMD_SET_DS_OUT_SAMPLINGRATE:
        case DSP_CMD_SET_DS_IN_SAMPLINGRATE:
        case DSP_CMD_SET_DSP_BLOCK_SIZE:
        case DSP_CMD_4BITADPCM_DMA_SINGLE:
        case DSP_CMD_4BITADPCM_DMA_SINGLE_WITH_REF:
        case DSP_CMD_3BITADPCM_DMA_SINGLE:
        case DSP_CMD_3BITADPCM_DMA_SINGLE_WITH_REF:
        case DSP_CMD_PAUSE_DAC_DURATION:
            return 2;
        default:
            return 0;
        }
    }

    /**
     * コマンド長さ（引数の数）テーブル作成
     */
    public static void ct1741dsp_create_cmdlentbl() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 256 / 1) < 0; i++) {
            st8(ct1741dsp_cmdlentbl + i, ct1741dsp_getcmdlen(i & 0xff));
        }
    }

    /**
     * CPU→DSPのバッファをクリア
     */
    public static void ct1741dsp_dspout_clear() {
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen, 0);
    }

    /**
     * CPU→DSPへ引数の値をPush
     */
    public static void ct1741dsp_dspout_push(int dat) {
        if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen), 64) < 0) {
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.data + Integer.remainderUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos) + ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen), 64), dat);
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen) + 1);
        }
    }

    /**
     * DSP→CPUへ返す値をPush
     */
    public static void ct1741dsp_dspin_push(int dat) {
        if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen), 64) < 0) {
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen), dat);
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen) + 1);
        }
    }

    /**
     * DMA転送開始する
     */
    public static void ct1741dsp_setdma(int mode, int autoinit, int stereo, int input) {
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach, Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.g_sb16 + SB16.dmachnum) * _DMACH.SIZEOF);
        // DMA割り当て
        if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) != Ct1741_h.CT1741_DSPMODE_NONE) {
            // DMA開始後に設定を変えてくる場合があるので、その時は一旦止めて設定し直し
            st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 0);
            Dmac.dmac_check();
        }
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode, input != 0 ? Ct1741_h.CT1741_DSPMODE_DMA_IN : Ct1741_h.CT1741_DSPMODE_DMA);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.lastautoinit, st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit, autoinit != 0 ? 1 : 0));
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.stereo, stereo != 0 ? 1 : 0);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode, mode);
        // DMA開始
        st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 1);
        Dmac.dmac_check();
    }

    /**
     * DMA転送を再設定する
     */
    public static void ct1741dsp_updatedma() {
        ct1741dsp_setdma(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode), ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit), ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.stereo), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) == Ct1741_h.CT1741_DSPMODE_DMA_IN ? 1 : 0);
    }

    /**
     * DSPコマンドを実行
     */
    public static void ct1741dsp_exec_command() {
        final int fp = enter(64);
        int cmd = ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd);
        if (DSP_CMD_PROGRAM_16BIT_DMA_BEGIN <= cmd && cmd <= DSP_CMD_PROGRAM_16BIT_DMA_END) {
            // Prigram 16bit DMA
            st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 2) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1)) + 1);
            ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_16, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) & 0x4) != 0 ? 1 : 0, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data) & 0x20) != 0 ? 1 : 0, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) & 0x8) != 0 ? 1 : 0);
            st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | ((ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum) & 0xe0) != 0 ? 0x2 : 0x1));
            // High-DMAが有効な場合はHigh-DMAを使用
            if ((ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) & 0x8) != 0) {
                // 入力の場合、即座に割り込むことにする
                Ct1741c.ct1741_setpicirq();
            }
        } else if (DSP_CMD_PROGRAM_8BIT_DMA_BEGIN <= cmd && cmd <= DSP_CMD_PROGRAM_8BIT_DMA_END) {
            // Prigram 8bit DMA
            st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 2) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1)) + 1);
            ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) & 0x4) != 0 ? 1 : 0, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data) & 0x20) != 0 ? 1 : 0, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) & 0x8) != 0 ? 1 : 0);
            st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | 0x1);
            if ((ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) & 0x8) != 0) {
                // 入力の場合、即座に割り込むことにする
                Ct1741c.ct1741_setpicirq();
            }
        } else {
            switch (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd)) {
            case DSP_CMD_GET_ASP_VERSION:
                break;
            case DSP_CMD_SET_ASP_MODE_REG:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(0xff);
                break;
            case DSP_CMD_SET_ASP_CODEC:
                break;
            case DSP_CMD_WRITE_ASP_REG:
                break;
            case DSP_CMD_READ_ASP_REG:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(0);
                break;
            case DSP_CMD_8BIT_PIO:
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode, Ct1741_h.CT1741_DSPMODE_DAC);
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter, 0);
                // PIO再生のつもりだがノーチェック
                if (ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas) < 16384) {
                    st8(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.buffer + ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufwpos), ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data));
                    st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufwpos, ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufwpos) + 1);
                    if (ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufwpos) >= 16384) {
                        st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufwpos, ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufwpos) - 16384);
                    }
                    st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas, ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas) + 1);
                }
                if (ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas) > 16384 / 2) {
                    if (ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas) > 16384) {
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 1);
                    } else {
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                    }
                } else {
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                }
                break;
            case DSP_CMD_8BIT_DMA_SINGLE:
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_2BITADPCM_DMA_SINGLE:
            case DSP_CMD_2BITADPCM_DMA_SINGLE_WITH_REF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_2, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_8BIT_DMA_AUTOINIT:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 1 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_2BITADPCM_DMA_AUTOINIT_WITH_REF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_2, 1 == 1 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_8BIT_PIO_IN:
                break;
            case DSP_CMD_8BIT_DMA_SINGLE_IN:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 1 ? 1 : 0);
                break;
            case DSP_CMD_POLLING_MIDI_IN:
            case DSP_CMD_INTERRUPT_MIDI_IN:
            case DSP_CMD_UART_POLLING_MIDI:
            case DSP_CMD_UART_INTERRUPT_MIDI:
            case DSP_CMD_UART_POLLING_MIDI_TIMESTAMP:
            case DSP_CMD_UART_INTERRUPT_MIDI_TIMESTAMP:
                break;
            case DSP_CMD_MIDI_OUT:
                if (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.uartmode) == 0) {
                    if (ldu8(Mpu98ii.mpu98 + _MPU98II.enable) != 0) {
                        st8(Mpu98ii.mpu98 + _MPU98II.mode, 1);
                        // force set UART mode
                        Mpu98ii.mpu98ii_o0(0x8000 + ldu16(Fmboard.g_sb16 + SB16.base), ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data));
                    } else if (ldu8(Smpu98.smpu98 + _SMPU98.enable) != 0) {
                        st8(Smpu98.smpu98 + _SMPU98.mode, 1);
                        // force set UART mode
                        Smpu98.smpu98_o0(0x8000 + ldu16(Fmboard.g_sb16 + SB16.base), ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data));
                    }
                }
                break;
            case DSP_CMD_SET_DS_TRANSFER_TIMECONSTANT:
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq, 1000000 / (256 - ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)));
                if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) != Ct1741_h.CT1741_DMAMODE_NONE && ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit) != 0) {
                    ct1741dsp_updatedma();
                }
                break;
            case DSP_CMD_SET_DS_OUT_SAMPLINGRATE:
            case DSP_CMD_SET_DS_IN_SAMPLINGRATE:
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq, ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1));
                break;
            case DSP_CMD_SET_DSP_BLOCK_SIZE:
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                break;
            case DSP_CMD_4BITADPCM_DMA_SINGLE:
            case DSP_CMD_4BITADPCM_DMA_SINGLE_WITH_REF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_4, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_3BITADPCM_DMA_SINGLE:
            case DSP_CMD_3BITADPCM_DMA_SINGLE_WITH_REF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_3, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_4BITADPCM_DMA_AUTOINIT_WITH_REF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_4, 1 == 1 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_3BITADPCM_DMA_AUTOINIT_WITH_REF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total, (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data + 1) << 8 | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data)) + 1);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_3, 1 == 1 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_PAUSE_DAC_DURATION:
                break;
            case DSP_CMD_8BIT_HIGHSPEED_DMA_AUTOINIT:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 1 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_8BIT_HIGHSPEED_DMA_SINGLE:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0);
                break;
            case DSP_CMD_8BIT_HIGHSPEED_DMA_AUTOINIT_IN:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 1 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 1 ? 1 : 0);
                break;
            case DSP_CMD_8BIT_HIGHSPEED_DMA_SINGLE_IN:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                ct1741dsp_setdma(Ct1741_h.CT1741_DMAMODE_8, 1 == 0 ? 1 : 0, 1 == 0 ? 1 : 0, 1 == 1 ? 1 : 0);
                break;
            case DSP_CMD_SET_MONO:
            case DSP_CMD_SET_STEREO:
                break;
            case DSP_CMD_PAUSE_8BIT_DMA:
            case DSP_CMD_PAUSE_16BIT_DMA:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas));
                // 停止した瞬間までに送られていた分は再生する
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode, Ct1741_h.CT1741_DSPMODE_DMA_PAUSE);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode, Ct1741_h.CT1741_DMAMODE_NONE);
                break;
            case DSP_CMD_SPEAKER_ON:
                st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.speaker, 0xff);
                break;
            case DSP_CMD_SPEAKER_OFF:
                st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                // バッファ破棄
                st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.speaker, 0x00);
                break;
            case DSP_CMD_CONTINUE_8BIT_DMA:
            case DSP_CMD_CONTINUE_16BIT_DMA:
                if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) == Ct1741_h.CT1741_DSPMODE_DMA_PAUSE) {
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode, Ct1741_h.CT1741_DSPMODE_DMA);
                    st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
                }
                break;
            case DSP_CMD_GET_SPEAKER_STATUS:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.speaker));
                break;
            case DSP_CMD_EXIT_16BIT_DMA_AUTOINIT:
            case DSP_CMD_EXIT_8BIT_DMA_AUTOINIT:
                {
                    // 停止した瞬間までに送られていた分は再生する
                    if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total)) > 0 || ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total) == 65536) {
                        // WORKAROUND: バッファを捨てて停止する。この処理をするとWin3.1で後ろが切れる。しないとWin9x DirectSoundで末尾にノイズ（ダブり）が入る
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas, 0);
                        st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 0);
                    }
                    st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit, 1 == 0 ? 1 : 0);
                    // 本来は次の割り込みタイミングで停止らしい
                    break;
                }
            case DSP_CMD_GET_DSP_ID:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(~ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data) & 0xff);
                break;
            case DSP_CMD_GET_DSP_VERSION:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(0x4);
                ct1741dsp_dspout_push(0xc);
                break;
            case DSP_CMD_DSP_PROTECT:
                break;
            case DSP_CMD_GET_CR:
                {
                    int i = 0;
                    final int crstr = fp + 0;
                    fill(crstr, 0, 49);
                    stz(crstr, "NOT COPYRIGHT (C) CREATIVE TECHNOLOGY LTD, 1992.");
                    ct1741dsp_dspout_clear();
                    for (i = 4; Integer.compareUnsigned(i, 49) < 0; i++) {
                        ct1741dsp_dspout_push(lds8(crstr + i) & 0xff);
                    }
                }
                break;
            case DSP_CMD_WRITE_TESTREG:
                st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.testreg, ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.data));
                break;
            case DSP_CMD_READ_TESTREG:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.testreg));
                break;
            case DSP_CMD_GEN_8BIT_IRQ:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(0xaa);
                Ct1741c.ct1741_setpicirq();
                st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | 1);
                break;
            case DSP_CMD_GEN_16BIT_IRQ:
                ct1741dsp_dspout_clear();
                ct1741dsp_dspout_push(0xaa);
                Ct1741c.ct1741_setpicirq();
                st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | 2);
                break;
            default:
                break;
            }
        }
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen, 0);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd, DSP_CMD_NONE);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmdlen, 0);
        leave(fp + 64);
    }

    /**
     * DSPをリセット
     */
    public static void ct1741dsp_reset(int ioreset) {
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode, Ct1741_h.CT1741_DSPMODE_NONE);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq, 22050);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmdlen, 0);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen, 0);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.uartmode, 0);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit, 1 == 0 ? 1 : 0);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.lastautoinit, 1 == 0 ? 1 : 0);
        if (ioreset != 0) {
            if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) != 0) {
                st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 0);
                Dmac.dmac_check();
                if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0xff) {
                    st8(Iocore.dmac + _DMAC.stat, (ldu8(Iocore.dmac + _DMAC.stat) | 1 << ldu8(Fmboard.g_sb16 + SB16.dmachnum)) & 0xff);
                }
                st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & ~3);
                Ct1741c.ct1741_resetpicirq();
            }
        }
    }

    /**
     * ***** DSP I/O Ports *****
     * DSP reset
     */
    public static void ct1741dsp_write_reset(int port, int dat) {
        if ((dat & 0x01) != 0) {
            // status reset
            ct1741dsp_reset(1 == 1 ? 1 : 0);
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.resetout, Ct1741_h.CT1741_DSPRST_RESET);
        } else {
            // status normal
            ct1741dsp_dspout_clear();
            ct1741dsp_dspout_push(0xaa);
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.resetout, Ct1741_h.CT1741_DSPRST_NORMAL);
        }
        if (dat == 0xc6) {
            ct1741dsp_dspout_clear();
            ct1741dsp_reset(1 == 1 ? 1 : 0);
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.resetout, Ct1741_h.CT1741_DSPRST_SPECIAL);
        }
    }

    /**
     * DSP write Command/Data
     */
    public static void ct1741dsp_write_data(int port, int dat) {
        if (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd) == DSP_CMD_NONE) {
            // コマンド書き込み
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen, 0);
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd, st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd_o, dat));
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmdlen, ldu8(ct1741dsp_cmdlentbl + dat));
        } else {
            // パラメータ書き込み
            ct1741dsp_dspin_push(dat);
        }
        if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspin + DSP_INFO_anon.datalen), ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmdlen)) >= 0) {
            // パラメータが規定数に達したら実行
            ct1741dsp_exec_command();
        }
    }

    /**
     * DSP reset read
     */
    public static int ct1741dsp_read_reset(int port) {
        if ((port & 0x0d00) == 0x0d00) {
            return 0x00;
        } else {
            return 0xff;
        }
    }

    /**
     * DSP read data
     */
    public static int ct1741dsp_read_data(int port) {
        if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen) != 0) {
            if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos), 64 / 1) < 0) {
                ct1741dsp_read_data_data = ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.data + ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos));
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos) + 1);
                if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos), 64) >= 0) {
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.rpos) - 64);
                }
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen) - 1);
            }
        }
        return ct1741dsp_read_data_data;
    }

    /**
     * DSP read write status
     */
    public static int ct1741dsp_read_wstatus(int port) {
        switch (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.resetout)) {
        case Ct1741_h.CT1741_DSPRST_NORMAL:
            return ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy) != 0 ? 0x80 : 0x00;
        case Ct1741_h.CT1741_DSPRST_RESET:
            return 0xff;
        case Ct1741_h.CT1741_DSPRST_SPECIAL:
            return 0;
        default:
            return 0;
        }
    }

    /**
     * DSP read read status (8 bit)
     */
    public static int ct1741dsp_read_rstatus(int port) {
        // 詳細不明
        if (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd_o) == 0xf2) {
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.cmd_o, 0);
            return 0;
        }
        // 割り込みを解除。bit0は8-bit用
        if ((ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & 1) != 0) {
            st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & ~1);
            Ct1741c.ct1741_resetpicirq();
        }
        if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dspout + DSP_INFO_anon_2.datalen) != 0) {
            return 0x80;
        } else {
            return 0x00;
        }
    }

    /**
     * DSP read read status (16 bit)
     */
    public static int ct1741dsp_read_rstatus16(int port) {
        // 割り込みを解除。bit1は16-bit用
        if ((ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & 2) != 0) {
            st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & ~2);
            Ct1741c.ct1741_resetpicirq();
        }
        return 0xff;
    }

    public static void ct1741io_reset() {
        ct1741dsp_create_cmdlentbl();
        ct1741dsp_reset(1 == 0 ? 1 : 0);
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq, Ct1741c.ct1741_get_dma_irq());
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum, Ct1741c.ct1741_get_dma_ch() & 0xf);
        // High DMAはDefaultで無効
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.resetout, Ct1741_h.CT1741_DSPRST_NORMAL);
        if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) == 0 || ldu8(Fmboard.g_sb16 + SB16.dmachnum) == 3) {
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach, Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.g_sb16 + SB16.dmachnum) * _DMACH.SIZEOF);
            // DMA割り当て
            Dmac.dmac_attach(Dmac_h.DMADEV_CT1741, ldu8(Fmboard.g_sb16 + SB16.dmachnum));
        }
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufsize, 1024);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.rate2, ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playrate));
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas, 0);
        st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter, 0);
        st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
    }

    public static void ct1741io_bind() {
        Sound.sound_streamregist(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma, Ct1741g.fp_ct1741_getpcm);
        // CT1741用 オーディオ再生ストリーム
        Iocore.iocore_attachout(0x2600 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_write_reset);
        // DSP Reset
        Iocore.iocore_attachout(0x2C00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_write_data);
        // DSP Write Command/Data
        Iocore.iocore_attachinp(0x2600 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_reset);
        // DSP Reset
        Iocore.iocore_attachinp(0x2a00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_data);
        // DSP Read Data Port
        Iocore.iocore_attachinp(0x2c00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_wstatus);
        // DSP Write Buffer Status (Bit 7)
        Iocore.iocore_attachinp(0x2d00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_reset);
        // DSP Reset
        Iocore.iocore_attachinp(0x2e00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_rstatus);
        // DSP Read Buffer Status (Bit 7)
        Iocore.iocore_attachinp(0x2f00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_rstatus16);
        // DSP Read Buffer Status (Bit 7)
        // Canopus PowerWindow T64S/98 音源部テスト
        Iocore.iocore_attachout(0x6600 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_write_reset);
        // DSP Reset
        Iocore.iocore_attachout(0x6C00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_write_data);
        // DSP Write Command/Data
        Iocore.iocore_attachinp(0x6600 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_reset);
        // DSP Reset
        Iocore.iocore_attachinp(0x6a00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_data);
        // DSP Read Data Port
        Iocore.iocore_attachinp(0x6c00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_wstatus);
        // DSP Write Buffer Status (Bit 7)
        Iocore.iocore_attachinp(0x6d00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_reset);
        // DSP Reset
        Iocore.iocore_attachinp(0x6e00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_rstatus);
        // DSP Read Buffer Status (Bit 7)
        Iocore.iocore_attachinp(0x6f00 + ldu16(Fmboard.g_sb16 + SB16.base), fp_ct1741dsp_read_rstatus16);
        // DSP Read Buffer Status (Bit 7)
        // PC/AT互換機テスト
        if (ldu8(Pccore.np2cfg + NP2CFG.sndsb16at) != 0) {
            Iocore.iocore_attachout(0x226, fp_ct1741dsp_write_reset);
            // DSP Reset
            Iocore.iocore_attachout(0x22C, fp_ct1741dsp_write_data);
            // DSP Write Command/Data
            Iocore.iocore_attachinp(0x226, fp_ct1741dsp_read_reset);
            // DSP Reset
            Iocore.iocore_attachinp(0x22a, fp_ct1741dsp_read_data);
            // DSP Read Data Port
            Iocore.iocore_attachinp(0x22c, fp_ct1741dsp_read_wstatus);
            // DSP Write Buffer Status (Bit 7)
            Iocore.iocore_attachinp(0x22d, fp_ct1741dsp_read_reset);
            // DSP Reset
            Iocore.iocore_attachinp(0x22e, fp_ct1741dsp_read_rstatus);
            // DSP Read Buffer Status (Bit 7)
            Iocore.iocore_attachinp(0x22f, fp_ct1741dsp_read_rstatus16);
        }
    }

    public static void ct1741io_unbind() {
        Iocore.iocore_detachout(0x2600 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Reset
        Iocore.iocore_detachout(0x2C00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Write Command/Data
        Iocore.iocore_detachinp(0x2600 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Reset
        Iocore.iocore_detachinp(0x2a00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Read Data Port
        Iocore.iocore_detachinp(0x2c00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Write Buffer Status (Bit 7)
        Iocore.iocore_detachinp(0x2e00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Read Buffer Status (Bit 7)
        Iocore.iocore_detachinp(0x2f00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Read Buffer Status (Bit 7)
        // Canopus PowerWindow T64S/98 音源部テスト
        Iocore.iocore_detachinp(0x6600 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Reset
        Iocore.iocore_detachinp(0x6C00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Write Command/Data
        Iocore.iocore_detachinp(0x6600 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Reset
        Iocore.iocore_detachinp(0x6a00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Read Data Port
        Iocore.iocore_detachinp(0x6c00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Write Buffer Status (Bit 7)
        Iocore.iocore_detachinp(0x6d00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Reset
        Iocore.iocore_detachinp(0x6e00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Read Buffer Status (Bit 7)
        Iocore.iocore_detachinp(0x6f00 + ldu16(Fmboard.g_sb16 + SB16.base));
        // DSP Read Buffer Status (Bit 7)
        // PC/AT互換機テスト
        if (ldu8(Pccore.np2cfg + NP2CFG.sndsb16at) != 0) {
            Iocore.iocore_detachout(0x226);
            // DSP Reset
            Iocore.iocore_detachout(0x22C);
            // DSP Write Command/Data
            Iocore.iocore_detachinp(0x226);
            // DSP Reset
            Iocore.iocore_detachinp(0x22a);
            // DSP Read Data Port
            Iocore.iocore_detachinp(0x22c);
            // DSP Write Buffer Status (Bit 7)
            Iocore.iocore_detachinp(0x22d);
            // DSP Reset
            Iocore.iocore_detachinp(0x22e);
            // DSP Read Buffer Status (Bit 7)
            Iocore.iocore_detachinp(0x22f);
        }
    }
}
