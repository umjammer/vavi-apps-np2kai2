// ported from np2kai: sound/mamebsd/ymfm_opl.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.opl_registers_base_1;
import vavi.apps.np2kai2.struct.opl_registers_base_1_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_2;
import vavi.apps.np2kai2.struct.opl_registers_base_2_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_3;
import vavi.apps.np2kai2.struct.opl_registers_base_3_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_4;
import vavi.apps.np2kai2.struct.opl_registers_base_4_operator_mapping;
import vavi.apps.np2kai2.struct.opll_base;
import vavi.apps.np2kai2.struct.opll_registers;
import vavi.apps.np2kai2.struct.opll_registers_operator_mapping;
import vavi.apps.np2kai2.struct.y8950;
import vavi.apps.np2kai2.struct.ym3526;
import vavi.apps.np2kai2.struct.ym3812;
import vavi.apps.np2kai2.struct.ymf262;
import vavi.apps.np2kai2.struct.ymf278b;
import vavi.apps.np2kai2.struct.ymf289b;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_opl.h
 */
@SuppressWarnings("unused")
public final class Ymfm_opl_h {

    private Ymfm_opl_h() {}

    public static final int opl_registers_base_1_IsOpl2Plus = 1 >= 2 ? 1 : 0;
    public static final int opl_registers_base_1_IsOpl3Plus = 1 >= 3 ? 1 : 0;
    /**
     * constants
     */
    public static final int opl_registers_base_1_OUTPUTS = false ? 4 : 1;
    public static final int opl_registers_base_1_CHANNELS = false ? 18 : 9;
    public static final int opl_registers_base_1_ALL_CHANNELS = (1 << opl_registers_base_1_CHANNELS) - 1;
    public static final int opl_registers_base_1_OPERATORS = opl_registers_base_1_CHANNELS * 2;
    public static final int opl_registers_base_1_WAVEFORMS = false ? 8 : false ? 4 : 1;
    public static final int opl_registers_base_1_REGISTERS = st32a(alloc(4, 4), false ? 0x200 : 0x100);
    public static final int opl_registers_base_1_STATUS_TIMERA = st8a(alloc(1, 4), 0x40);
    public static final int opl_registers_base_1_STATUS_TIMERB = st8a(alloc(1, 4), 0x20);
    public static final int opl_registers_base_2_IsOpl2Plus = 2 >= 2 ? 1 : 0;
    public static final int opl_registers_base_2_IsOpl3Plus = 2 >= 3 ? 1 : 0;
    /**
     * constants
     */
    public static final int opl_registers_base_2_OUTPUTS = false ? 4 : 1;
    public static final int opl_registers_base_2_CHANNELS = false ? 18 : 9;
    public static final int opl_registers_base_2_ALL_CHANNELS = (1 << opl_registers_base_2_CHANNELS) - 1;
    public static final int opl_registers_base_2_OPERATORS = opl_registers_base_2_CHANNELS * 2;
    public static final int opl_registers_base_2_WAVEFORMS = false ? 8 : true ? 4 : 1;
    public static final int opl_registers_base_2_REGISTERS = st32a(alloc(4, 4), false ? 0x200 : 0x100);
    public static final int opl_registers_base_3_IsOpl2Plus = 3 >= 2 ? 1 : 0;
    public static final int opl_registers_base_3_IsOpl3Plus = 3 >= 3 ? 1 : 0;
    /**
     * constants
     */
    public static final int opl_registers_base_3_OUTPUTS = true ? 4 : 1;
    public static final int opl_registers_base_3_CHANNELS = true ? 18 : 9;
    public static final int opl_registers_base_3_ALL_CHANNELS = (1 << opl_registers_base_3_CHANNELS) - 1;
    public static final int opl_registers_base_3_OPERATORS = opl_registers_base_3_CHANNELS * 2;
    public static final int opl_registers_base_3_WAVEFORMS = true ? 8 : true ? 4 : 1;
    public static final int opl_registers_base_3_REGISTERS = st32a(alloc(4, 4), true ? 0x200 : 0x100);
    public static final int opl_registers_base_4_IsOpl2Plus = 4 >= 2 ? 1 : 0;
    public static final int opl_registers_base_4_IsOpl3Plus = 4 >= 3 ? 1 : 0;
    /**
     * constants
     */
    public static final int opl_registers_base_4_OUTPUTS = true ? 4 : 1;
    public static final int opl_registers_base_4_CHANNELS = true ? 18 : 9;
    public static final int opl_registers_base_4_ALL_CHANNELS = (1 << opl_registers_base_4_CHANNELS) - 1;
    public static final int opl_registers_base_4_OPERATORS = opl_registers_base_4_CHANNELS * 2;
    public static final int opl_registers_base_4_WAVEFORMS = true ? 8 : true ? 4 : 1;
    public static final int opl_registers_base_4_REGISTERS = st32a(alloc(4, 4), true ? 0x200 : 0x100);
    public static final int opll_registers_OUTPUTS = 2;
    public static final int opll_registers_CHANNELS = 9;
    public static final int opll_registers_ALL_CHANNELS = (1 << opll_registers_CHANNELS) - 1;
    public static final int opll_registers_OPERATORS = opll_registers_CHANNELS * 2;
    public static final int opll_registers_WAVEFORMS = 2;
    public static final int opll_registers_REGISTERS = st32a(alloc(4, 4), 0x40);
    public static final int opll_registers_REG_MODE = 0x3f;
    public static final int opll_registers_DEFAULT_PRESCALE = 4;
    public static final int opll_registers_EG_CLOCK_DIVIDER = 1;
    public static final int opll_registers_CSM_TRIGGER_MASK = 0;
    public static final int opll_registers_EG_HAS_DEPRESS = 1;
    public static final int opll_registers_MODULATOR_DELAY = 1;
    public static final int opll_registers_STATUS_TIMERA = st8a(alloc(1, 4), 0);
    public static final int opll_registers_STATUS_TIMERB = st8a(alloc(1, 4), 0);
    public static final int opll_registers_STATUS_BUSY = 0;
    public static final int opll_registers_STATUS_IRQ = 0;
    /**
     * OPLL-specific constants
     */
    public static final int opll_registers_INSTDATA_SIZE = 0x90;
    public static final int ym3526_OUTPUTS = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_OUTPUTS;
    public static final int y8950_OUTPUTS = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_OUTPUTS;
    public static final int y8950_STATUS_ADPCM_B_PLAYING = 0x01;
    public static final int y8950_STATUS_ADPCM_B_BRDY = 0x08;
    public static final int y8950_STATUS_ADPCM_B_EOS = 0x10;
    public static final int y8950_ALL_IRQS = y8950_STATUS_ADPCM_B_BRDY | y8950_STATUS_ADPCM_B_EOS | ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_TIMERA) | ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_TIMERB);
    public static final int ym3812_OUTPUTS = Ymfm_fm_h.fm_engine_base_opl_registers_base_2_OUTPUTS;
    public static final int ymf262_OUTPUTS = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_OUTPUTS;
    public static final int ymf289b_STATUS_BUSY_FLAGS = 0x05;
    public static final int ymf289b_OUTPUTS = 2;
    /**
     * Using the nominal datasheet frequency of 33.868MHz, the output of the
     * chip will be clock/768 = 44.1kHz. However, the FM engine is clocked
     * internally at clock/(19*36), or 49.515kHz, so the FM output needs to
     * be downsampled. We treat this as needing to clock the FM engine an
     * extra tick every few samples. The exact ratio is 768/(19*36) or
     * 768/684 = 192/171. So if we always clock the FM once, we'll have
     * 192/171 - 1 = 21/171 left. Thus we count 21 for each sample and when
     * it gets above 171, we tick an extra time.
     */
    public static final int ymf278b_FM_EXTRA_SAMPLE_THRESH = 171;
    public static final int ymf278b_FM_EXTRA_SAMPLE_STEP = 192 - ymf278b_FM_EXTRA_SAMPLE_THRESH;
    public static final int ymf278b_OUTPUTS = 6;
    public static final int ymf278b_STATUS_BUSY = 0x01;
    public static final int ymf278b_STATUS_LD = 0x02;
    public static final int opll_base_OUTPUTS = Ymfm_fm_h.fm_engine_base_opll_registers_OUTPUTS;
    public static final int opl_registers_base_1_IsOpl2 = 1 == 2 ? 1 : 0;
    public static final int opl_registers_base_1_IsOpl4Plus = 1 >= 4 ? 1 : 0;
    public static final int opl_registers_base_1_REG_MODE = 0x04;
    public static final int opl_registers_base_1_DEFAULT_PRESCALE = false ? 19 : false ? 8 : 4;
    public static final int opl_registers_base_1_EG_CLOCK_DIVIDER = 1;
    public static final int opl_registers_base_1_CSM_TRIGGER_MASK = opl_registers_base_1_ALL_CHANNELS;
    public static final int opl_registers_base_1_DYNAMIC_OPS = opl_registers_base_1_IsOpl3Plus;
    public static final int opl_registers_base_1_MODULATOR_DELAY = !false ? 1 : 0;
    public static final int opl_registers_base_1_STATUS_BUSY = 0;
    public static final int opl_registers_base_1_STATUS_IRQ = 0x80;
    public static final int opl_registers_base_2_IsOpl2 = 2 == 2 ? 1 : 0;
    public static final int opl_registers_base_2_IsOpl4Plus = 2 >= 4 ? 1 : 0;
    public static final int opl_registers_base_2_REG_MODE = 0x04;
    public static final int opl_registers_base_2_DEFAULT_PRESCALE = false ? 19 : false ? 8 : 4;
    public static final int opl_registers_base_2_EG_CLOCK_DIVIDER = 1;
    public static final int opl_registers_base_2_CSM_TRIGGER_MASK = opl_registers_base_2_ALL_CHANNELS;
    public static final int opl_registers_base_2_DYNAMIC_OPS = opl_registers_base_2_IsOpl3Plus;
    public static final int opl_registers_base_2_MODULATOR_DELAY = !false ? 1 : 0;
    public static final int opl_registers_base_2_STATUS_TIMERA = st8a(alloc(1, 4), 0x40);
    public static final int opl_registers_base_2_STATUS_TIMERB = st8a(alloc(1, 4), 0x20);
    public static final int opl_registers_base_2_STATUS_BUSY = 0;
    public static final int opl_registers_base_2_STATUS_IRQ = 0x80;
    public static final int opl_registers_base_3_IsOpl2 = 3 == 2 ? 1 : 0;
    public static final int opl_registers_base_3_IsOpl4Plus = 3 >= 4 ? 1 : 0;
    public static final int opl_registers_base_3_REG_MODE = 0x04;
    public static final int opl_registers_base_3_DEFAULT_PRESCALE = false ? 19 : true ? 8 : 4;
    public static final int opl_registers_base_3_EG_CLOCK_DIVIDER = 1;
    public static final int opl_registers_base_3_CSM_TRIGGER_MASK = opl_registers_base_3_ALL_CHANNELS;
    public static final int opl_registers_base_3_DYNAMIC_OPS = opl_registers_base_3_IsOpl3Plus;
    public static final int opl_registers_base_3_MODULATOR_DELAY = !true ? 1 : 0;
    public static final int opl_registers_base_3_STATUS_TIMERA = st8a(alloc(1, 4), 0x40);
    public static final int opl_registers_base_3_STATUS_TIMERB = st8a(alloc(1, 4), 0x20);
    public static final int opl_registers_base_3_STATUS_BUSY = 0;
    public static final int opl_registers_base_3_STATUS_IRQ = 0x80;
    public static final int opl_registers_base_4_IsOpl2 = 4 == 2 ? 1 : 0;
    public static final int opl_registers_base_4_IsOpl4Plus = 4 >= 4 ? 1 : 0;
    public static final int opl_registers_base_4_REG_MODE = 0x04;
    public static final int opl_registers_base_4_DEFAULT_PRESCALE = true ? 19 : true ? 8 : 4;
    public static final int opl_registers_base_4_EG_CLOCK_DIVIDER = 1;
    public static final int opl_registers_base_4_CSM_TRIGGER_MASK = opl_registers_base_4_ALL_CHANNELS;
    public static final int opl_registers_base_4_DYNAMIC_OPS = opl_registers_base_4_IsOpl3Plus;
    public static final int opl_registers_base_4_MODULATOR_DELAY = !true ? 1 : 0;
    public static final int opl_registers_base_4_STATUS_TIMERA = st8a(alloc(1, 4), 0x40);
    public static final int opl_registers_base_4_STATUS_TIMERB = st8a(alloc(1, 4), 0x20);
    public static final int opl_registers_base_4_STATUS_BUSY = 0;
    public static final int opl_registers_base_4_STATUS_IRQ = 0x80;

    /**
     * OPL4 apparently can read back FM registers?
     */
    public static int opl_registers_base_3_read(int this_, int index) {
        return ldu8(this_ + opl_registers_base_3.m_regdata + index);
    }

    /**
     * map channel number to register offset
     */
    public static int opll_registers_channel_offset(int chnum) {
        return chnum;
    }

    /**
     * map operator number to register offset
     */
    public static int opll_registers_operator_offset(int opnum) {
        return opnum;
    }

    /**
     * read a register value
     */
    public static int opll_registers_read(int this_, int index) {
        return ldu8(this_ + opll_registers.m_regdata + index);
    }

    /**
     * reset the LFO
     */
    public static void opll_registers_reset_lfo(int this_) {
        st16(this_ + opll_registers.m_lfo_am_counter, ldu16(st16a(this_ + opll_registers.m_lfo_pm_counter, 0)));
    }

    /**
     * return the AM offset from LFO for the given channel
     * on OPL this is just a fixed value
     */
    public static int opll_registers_lfo_am_offset(int this_, int choffs) {
        return ldu8(this_ + opll_registers.m_lfo_am);
    }

    /**
     * return LFO/noise states
     */
    public static int opll_registers_noise_state(int this_) {
        return ld32(this_ + opll_registers.m_noise_lfsr) >>> 23;
    }

    /**
     * set the instrument data
     */
    public static void opll_registers_set_instrument_data(int this_, int data) {
        Algorithm_std.copy_n_unsigned_char_const_unsigned_int_unsigned_char(data, opll_registers_INSTDATA_SIZE, this_ + opll_registers.m_instdata);
    }

    /**
     * system-wide registers
     */
    public static int opll_registers_rhythm_enable(int this_) {
        return opll_registers_byte(this_, 0x0e, 5, 1, 0);
    }

    public static int opll_registers_rhythm_keyon(int this_) {
        return opll_registers_byte(this_, 0x0e, 4, 0, 0);
    }

    public static int opll_registers_test(int this_) {
        return opll_registers_byte(this_, 0x0f, 0, 8, 0);
    }

    public static int opll_registers_waveform_enable(int this_) {
        return 1;
    }

    public static int opll_registers_timer_a_value(int this_) {
        return 0;
    }

    public static int opll_registers_timer_b_value(int this_) {
        return 0;
    }

    public static int opll_registers_status_mask(int this_) {
        return 0;
    }

    public static int opll_registers_irq_reset(int this_) {
        return 0;
    }

    public static int opll_registers_reset_timer_b(int this_) {
        return 0;
    }

    public static int opll_registers_reset_timer_a(int this_) {
        return 0;
    }

    public static int opll_registers_enable_timer_b(int this_) {
        return 0;
    }

    public static int opll_registers_enable_timer_a(int this_) {
        return 0;
    }

    public static int opll_registers_load_timer_b(int this_) {
        return 0;
    }

    public static int opll_registers_load_timer_a(int this_) {
        return 0;
    }

    public static int opll_registers_csm(int this_) {
        return 0;
    }

    /**
     * per-channel registers
     */
    public static int opll_registers_ch_block_freq(int this_, int choffs) {
        return opll_registers_word(this_, 0x20, 0, 4, 0x10, 0, 8, choffs);
    }

    public static int opll_registers_ch_sustain(int this_, int choffs) {
        return opll_registers_byte(this_, 0x20, 5, 1, choffs);
    }

    public static int opll_registers_ch_total_level(int this_, int choffs) {
        return opll_registers_instchbyte(this_, 0x02, 0, 6, choffs);
    }

    public static int opll_registers_ch_feedback(int this_, int choffs) {
        return opll_registers_instchbyte(this_, 0x03, 0, 3, choffs);
    }

    public static int opll_registers_ch_algorithm(int this_, int choffs) {
        return 0;
    }

    public static int opll_registers_ch_instrument(int this_, int choffs) {
        return opll_registers_byte(this_, 0x30, 4, 4, choffs);
    }

    public static int opll_registers_ch_output_any(int this_, int choffs) {
        return 1;
    }

    public static int opll_registers_ch_output_0(int this_, int choffs) {
        return opll_registers_is_rhythm(this_, choffs) == 0 ? 1 : 0;
    }

    public static int opll_registers_ch_output_1(int this_, int choffs) {
        return opll_registers_is_rhythm(this_, choffs);
    }

    public static int opll_registers_ch_output_2(int this_, int choffs) {
        return 0;
    }

    public static int opll_registers_ch_output_3(int this_, int choffs) {
        return 0;
    }

    /**
     * per-operator registers
     */
    public static int opll_registers_op_lfo_am_enable(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x00, 7, 1, opoffs);
    }

    public static int opll_registers_op_lfo_pm_enable(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x00, 6, 1, opoffs);
    }

    public static int opll_registers_op_eg_sustain(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x00, 5, 1, opoffs);
    }

    public static int opll_registers_op_ksr(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x00, 4, 1, opoffs);
    }

    public static int opll_registers_op_multiple(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x00, 0, 4, opoffs);
    }

    public static int opll_registers_op_ksl(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x02, 6, 2, opoffs);
    }

    public static int opll_registers_op_waveform(int this_, int opoffs) {
        return opll_registers_instchbyte(this_, 0x03, 3 + Ymfm_h.bitfield(opoffs, 0, 1), 1, opoffs >>> 1);
    }

    public static int opll_registers_op_attack_rate(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x04, 4, 4, opoffs);
    }

    public static int opll_registers_op_decay_rate(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x04, 0, 4, opoffs);
    }

    public static int opll_registers_op_sustain_level(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x06, 4, 4, opoffs);
    }

    public static int opll_registers_op_release_rate(int this_, int opoffs) {
        return opll_registers_instopbyte(this_, 0x06, 0, 4, opoffs);
    }

    public static int opll_registers_op_volume(int this_, int opoffs) {
        return opll_registers_byte(this_, 0x30, 4 * Ymfm_h.bitfield(~opoffs, 0, 1), 4, opoffs >>> 1);
    }

    /**
     * return a bitfield extracted from a byte
     */
    public static int opll_registers_byte(int this_, int offset, int start, int count, int extra_offset) {
        return Ymfm_h.bitfield(ldu8(this_ + opll_registers.m_regdata + (offset + extra_offset)), start, count);
    }

    /**
     * return a bitfield extracted from a pair of bytes, MSBs listed first
     */
    public static int opll_registers_word(int this_, int offset1, int start1, int count1, int offset2, int start2, int count2, int extra_offset) {
        return opll_registers_byte(this_, offset1, start1, count1, extra_offset) << count2 | opll_registers_byte(this_, offset2, start2, count2, extra_offset);
    }

    /**
     * helpers to read from instrument channel/operator data
     */
    public static int opll_registers_instchbyte(int this_, int offset, int start, int count, int choffs) {
        return Ymfm_h.bitfield(ldu8(ld32(this_ + opll_registers.m_chinst + choffs * 4) + offset), start, count);
    }

    public static int opll_registers_instopbyte(int this_, int offset, int start, int count, int opoffs) {
        return Ymfm_h.bitfield(ldu8(ld32(this_ + opll_registers.m_opinst + opoffs * 4) + offset), start, count);
    }

    /**
     * helper to determine if the this channel is an active rhythm channel
     */
    public static int opll_registers_is_rhythm(int this_, int choffs) {
        return opll_registers_rhythm_enable(this_) != 0 && Integer.compareUnsigned(choffs, 6) >= 0 ? 1 : 0;
    }

    /**
     * pass-through helpers
     */
    public static int ym3526_sample_rate(int this_, int input_clock) {
        return Ymfm_fm_h.fm_engine_base_opl_registers_base_1_sample_rate(this_ + ym3526.m_fm, input_clock);
    }

    public static void ym3526_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_1_invalidate_caches(this_ + ym3526.m_fm);
    }

    /**
     * pass-through helpers
     */
    public static int y8950_sample_rate(int this_, int input_clock) {
        return Ymfm_fm_h.fm_engine_base_opl_registers_base_1_sample_rate(this_ + y8950.m_fm, input_clock);
    }

    public static void y8950_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_1_invalidate_caches(this_ + y8950.m_fm);
    }

    /**
     * pass-through helpers
     */
    public static int ym3812_sample_rate(int this_, int input_clock) {
        return Ymfm_fm_h.fm_engine_base_opl_registers_base_2_sample_rate(this_ + ym3812.m_fm, input_clock);
    }

    public static void ym3812_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_2_invalidate_caches(this_ + ym3812.m_fm);
    }

    /**
     * pass-through helpers
     */
    public static int ymf262_sample_rate(int this_, int input_clock) {
        return Ymfm_fm_h.fm_engine_base_opl_registers_base_3_sample_rate(this_ + ymf262.m_fm, input_clock);
    }

    public static void ymf262_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_3_invalidate_caches(this_ + ymf262.m_fm);
    }

    public static void ymf262_dymf262(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_3_dfm_engine_base(this_ + ymf262.m_fm);
    }

    /**
     * pass-through helpers
     */
    public static int ymf289b_sample_rate(int this_, int input_clock) {
        return Ymfm_fm_h.fm_engine_base_opl_registers_base_3_sample_rate(this_ + ymf289b.m_fm, input_clock);
    }

    public static void ymf289b_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_3_invalidate_caches(this_ + ymf289b.m_fm);
    }

    /**
     * internal helpers
     */
    public static int ymf289b_ymf289b_mode(int this_) {
        return (opl_registers_base_3_read(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(this_ + ymf289b.m_fm), 0x105) & 0x04) != 0 ? 1 : 0;
    }

    /**
     * pass-through helpers
     */
    public static int ymf278b_sample_rate(int this_, int input_clock) {
        return Integer.divideUnsigned(input_clock, 768);
    }

    public static void ymf278b_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opl_registers_base_4_invalidate_caches(this_ + ymf278b.m_fm);
    }

    /**
     * configuration
     */
    public static void opll_base_set_instrument_data(int this_, int data) {
        opll_registers_set_instrument_data(Ymfm_fm_h.fm_engine_base_opll_registers_regs(this_ + opll_base.m_fm), data);
    }

    /**
     * pass-through helpers
     */
    public static int opll_base_sample_rate(int this_, int input_clock) {
        return Ymfm_fm_h.fm_engine_base_opll_registers_sample_rate(this_ + opll_base.m_fm, input_clock);
    }

    public static void opll_base_invalidate_caches(int this_) {
        Ymfm_fm_h.fm_engine_base_opll_registers_invalidate_caches(this_ + opll_base.m_fm);
    }

    /**
     * read access -- doesn't really have any, but provide these for consistency
     */
    public static int opll_base_read_status(int this_) {
        return 0x00;
    }

    public static int opll_base_read(int this_, int offset) {
        return 0x00;
    }

    /**
     * map channel number to register offset
     */
    public static int opl_registers_base_1_channel_offset(int chnum) {
        if (!false) {
            return chnum;
        } else {
            return Integer.remainderUnsigned(chnum, 9) + 0x100 * Integer.divideUnsigned(chnum, 9);
        }
    }

    /**
     * map operator number to register offset
     */
    public static int opl_registers_base_1_operator_offset(int opnum) {
        if (!false) {
            return opnum + 2 * Integer.divideUnsigned(opnum, 6);
        } else {
            return Integer.remainderUnsigned(opnum, 18) + 2 * (Integer.remainderUnsigned(opnum, 18) / 6) + 0x100 * Integer.divideUnsigned(opnum, 18);
        }
    }

    public static void opl_registers_base_1_operator_mapping_operator_mapping(int this_) {
    }

    public static int opl_registers_base_1_operator_mapping_operator_mapping_new(int this_) {
        opl_registers_base_1_operator_mapping_operator_mapping(this_);
        return this_;
    }

    public static int opl_registers_base_1_operator_mapping_op_assign(int this_, int arg0) {
        Libc.memcpy(this_ + opl_registers_base_1_operator_mapping.chan, arg0 + opl_registers_base_1_operator_mapping.chan, 36);
        return this_;
    }

    /**
     * return the AM offset from LFO for the given channel
     * on OPL this is just a fixed value
     */
    public static int opl_registers_base_1_lfo_am_offset(int this_, int choffs) {
        return ldu8(this_ + opl_registers_base_1.m_lfo_am);
    }

    /**
     * return LFO/noise states
     */
    public static int opl_registers_base_1_noise_state(int this_) {
        return ld32(this_ + opl_registers_base_1.m_noise_lfsr) >>> 23;
    }

    public static int opl_registers_base_1_waveform_enable(int this_) {
        return false ? opl_registers_base_1_byte(this_, 0x01, 5, 1, 0) : false ? 1 : 0;
    }

    public static int opl_registers_base_1_timer_a_value(int this_) {
        return opl_registers_base_1_byte(this_, 0x02, 0, 8, 0) * 4;
    }

    public static int opl_registers_base_1_timer_b_value(int this_) {
        return opl_registers_base_1_byte(this_, 0x03, 0, 8, 0);
    }

    public static int opl_registers_base_1_status_mask(int this_) {
        return opl_registers_base_1_byte(this_, 0x04, 0, 8, 0) & 0x78;
    }

    public static int opl_registers_base_1_irq_reset(int this_) {
        return opl_registers_base_1_byte(this_, 0x04, 7, 1, 0);
    }

    public static int opl_registers_base_1_reset_timer_b(int this_) {
        return opl_registers_base_1_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_1_byte(this_, 0x04, 5, 1, 0);
    }

    public static int opl_registers_base_1_reset_timer_a(int this_) {
        return opl_registers_base_1_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_1_byte(this_, 0x04, 6, 1, 0);
    }

    public static int opl_registers_base_1_enable_timer_b(int this_) {
        return 1;
    }

    public static int opl_registers_base_1_enable_timer_a(int this_) {
        return 1;
    }

    public static int opl_registers_base_1_load_timer_b(int this_) {
        return opl_registers_base_1_byte(this_, 0x04, 1, 1, 0);
    }

    public static int opl_registers_base_1_load_timer_a(int this_) {
        return opl_registers_base_1_byte(this_, 0x04, 0, 1, 0);
    }

    public static int opl_registers_base_1_csm(int this_) {
        return false ? 0 : opl_registers_base_1_byte(this_, 0x08, 7, 1, 0);
    }

    public static int opl_registers_base_1_note_select(int this_) {
        return opl_registers_base_1_byte(this_, 0x08, 6, 1, 0);
    }

    public static int opl_registers_base_1_lfo_am_depth(int this_) {
        return opl_registers_base_1_byte(this_, 0xbd, 7, 1, 0);
    }

    public static int opl_registers_base_1_lfo_pm_depth(int this_) {
        return opl_registers_base_1_byte(this_, 0xbd, 6, 1, 0);
    }

    public static int opl_registers_base_1_rhythm_enable(int this_) {
        return opl_registers_base_1_byte(this_, 0xbd, 5, 1, 0);
    }

    public static int opl_registers_base_1_newflag(int this_) {
        return false ? opl_registers_base_1_byte(this_, 0x105, 0, 1, 0) : 0;
    }

    public static int opl_registers_base_1_fourop_enable(int this_) {
        return false ? opl_registers_base_1_byte(this_, 0x104, 0, 6, 0) : 0;
    }

    /**
     * per-channel registers
     */
    public static int opl_registers_base_1_ch_block_freq(int this_, int choffs) {
        return opl_registers_base_1_word(this_, 0xb0, 0, 5, 0xa0, 0, 8, choffs);
    }

    public static int opl_registers_base_1_ch_feedback(int this_, int choffs) {
        return opl_registers_base_1_byte(this_, 0xc0, 1, 3, choffs);
    }

    public static int opl_registers_base_1_ch_algorithm(int this_, int choffs) {
        return opl_registers_base_1_byte(this_, 0xc0, 0, 1, choffs) | (false ? 8 | opl_registers_base_1_byte(this_, 0xc3, 0, 1, choffs) << 1 : 0);
    }

    public static int opl_registers_base_1_ch_output_any(int this_, int choffs) {
        return opl_registers_base_1_newflag(this_) != 0 ? opl_registers_base_1_byte(this_, 0xc0 + choffs, 4, 4, 0) : 1;
    }

    public static int opl_registers_base_1_ch_output_0(int this_, int choffs) {
        return opl_registers_base_1_newflag(this_) != 0 ? opl_registers_base_1_byte(this_, 0xc0 + choffs, 4, 1, 0) : 1;
    }

    public static int opl_registers_base_1_ch_output_1(int this_, int choffs) {
        return opl_registers_base_1_newflag(this_) != 0 ? opl_registers_base_1_byte(this_, 0xc0 + choffs, 5, 1, 0) : false ? 1 : 0;
    }

    public static int opl_registers_base_1_ch_output_2(int this_, int choffs) {
        return opl_registers_base_1_newflag(this_) != 0 ? opl_registers_base_1_byte(this_, 0xc0 + choffs, 6, 1, 0) : 0;
    }

    public static int opl_registers_base_1_ch_output_3(int this_, int choffs) {
        return opl_registers_base_1_newflag(this_) != 0 ? opl_registers_base_1_byte(this_, 0xc0 + choffs, 7, 1, 0) : 0;
    }

    /**
     * per-operator registers
     */
    public static int opl_registers_base_1_op_lfo_am_enable(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x20, 7, 1, opoffs);
    }

    public static int opl_registers_base_1_op_lfo_pm_enable(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x20, 6, 1, opoffs);
    }

    public static int opl_registers_base_1_op_eg_sustain(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x20, 5, 1, opoffs);
    }

    public static int opl_registers_base_1_op_ksr(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x20, 4, 1, opoffs);
    }

    public static int opl_registers_base_1_op_multiple(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x20, 0, 4, opoffs);
    }

    public static int opl_registers_base_1_op_ksl(int this_, int opoffs) {
        int temp = opl_registers_base_1_byte(this_, 0x40, 6, 2, opoffs);
        return Ymfm_h.bitfield(temp, 1, 1) | Ymfm_h.bitfield(temp, 0, 1) << 1;
    }

    public static int opl_registers_base_1_op_total_level(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x40, 0, 6, opoffs);
    }

    public static int opl_registers_base_1_op_attack_rate(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x60, 4, 4, opoffs);
    }

    public static int opl_registers_base_1_op_decay_rate(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x60, 0, 4, opoffs);
    }

    public static int opl_registers_base_1_op_sustain_level(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x80, 4, 4, opoffs);
    }

    public static int opl_registers_base_1_op_release_rate(int this_, int opoffs) {
        return opl_registers_base_1_byte(this_, 0x80, 0, 4, opoffs);
    }

    public static int opl_registers_base_1_op_waveform(int this_, int opoffs) {
        return false ? opl_registers_base_1_byte(this_, 0xe0, 0, opl_registers_base_1_newflag(this_) != 0 ? 3 : 2, opoffs) : 0;
    }

    /**
     * return a bitfield extracted from a byte
     */
    public static int opl_registers_base_1_byte(int this_, int offset, int start, int count, int extra_offset) {
        return Ymfm_h.bitfield(ldu8(this_ + opl_registers_base_1.m_regdata + (offset + extra_offset)), start, count);
    }

    /**
     * return a bitfield extracted from a pair of bytes, MSBs listed first
     */
    public static int opl_registers_base_1_word(int this_, int offset1, int start1, int count1, int offset2, int start2, int count2, int extra_offset) {
        return opl_registers_base_1_byte(this_, offset1, start1, count1, extra_offset) << count2 | opl_registers_base_1_byte(this_, offset2, start2, count2, extra_offset);
    }

    /**
     * helper to determine if the this channel is an active rhythm channel
     */
    public static int opl_registers_base_1_is_rhythm(int this_, int choffs) {
        return opl_registers_base_1_rhythm_enable(this_) != 0 && (Integer.compareUnsigned(choffs, 6) >= 0 && Integer.compareUnsigned(choffs, 8) <= 0) ? 1 : 0;
    }

    /**
     * map channel number to register offset
     */
    public static int opl_registers_base_2_channel_offset(int chnum) {
        if (!false) {
            return chnum;
        } else {
            return Integer.remainderUnsigned(chnum, 9) + 0x100 * Integer.divideUnsigned(chnum, 9);
        }
    }

    /**
     * map operator number to register offset
     */
    public static int opl_registers_base_2_operator_offset(int opnum) {
        if (!false) {
            return opnum + 2 * Integer.divideUnsigned(opnum, 6);
        } else {
            return Integer.remainderUnsigned(opnum, 18) + 2 * (Integer.remainderUnsigned(opnum, 18) / 6) + 0x100 * Integer.divideUnsigned(opnum, 18);
        }
    }

    public static void opl_registers_base_2_operator_mapping_operator_mapping(int this_) {
    }

    public static int opl_registers_base_2_operator_mapping_operator_mapping_new(int this_) {
        opl_registers_base_2_operator_mapping_operator_mapping(this_);
        return this_;
    }

    public static int opl_registers_base_2_operator_mapping_op_assign(int this_, int arg0) {
        Libc.memcpy(this_ + opl_registers_base_2_operator_mapping.chan, arg0 + opl_registers_base_2_operator_mapping.chan, 36);
        return this_;
    }

    /**
     * return the AM offset from LFO for the given channel
     * on OPL this is just a fixed value
     */
    public static int opl_registers_base_2_lfo_am_offset(int this_, int choffs) {
        return ldu8(this_ + opl_registers_base_2.m_lfo_am);
    }

    /**
     * return LFO/noise states
     */
    public static int opl_registers_base_2_noise_state(int this_) {
        return ld32(this_ + opl_registers_base_2.m_noise_lfsr) >>> 23;
    }

    public static int opl_registers_base_2_waveform_enable(int this_) {
        return true ? opl_registers_base_2_byte(this_, 0x01, 5, 1, 0) : false ? 1 : 0;
    }

    public static int opl_registers_base_2_timer_a_value(int this_) {
        return opl_registers_base_2_byte(this_, 0x02, 0, 8, 0) * 4;
    }

    public static int opl_registers_base_2_timer_b_value(int this_) {
        return opl_registers_base_2_byte(this_, 0x03, 0, 8, 0);
    }

    public static int opl_registers_base_2_status_mask(int this_) {
        return opl_registers_base_2_byte(this_, 0x04, 0, 8, 0) & 0x78;
    }

    public static int opl_registers_base_2_irq_reset(int this_) {
        return opl_registers_base_2_byte(this_, 0x04, 7, 1, 0);
    }

    public static int opl_registers_base_2_reset_timer_b(int this_) {
        return opl_registers_base_2_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_2_byte(this_, 0x04, 5, 1, 0);
    }

    public static int opl_registers_base_2_reset_timer_a(int this_) {
        return opl_registers_base_2_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_2_byte(this_, 0x04, 6, 1, 0);
    }

    public static int opl_registers_base_2_enable_timer_b(int this_) {
        return 1;
    }

    public static int opl_registers_base_2_enable_timer_a(int this_) {
        return 1;
    }

    public static int opl_registers_base_2_load_timer_b(int this_) {
        return opl_registers_base_2_byte(this_, 0x04, 1, 1, 0);
    }

    public static int opl_registers_base_2_load_timer_a(int this_) {
        return opl_registers_base_2_byte(this_, 0x04, 0, 1, 0);
    }

    public static int opl_registers_base_2_csm(int this_) {
        return false ? 0 : opl_registers_base_2_byte(this_, 0x08, 7, 1, 0);
    }

    public static int opl_registers_base_2_note_select(int this_) {
        return opl_registers_base_2_byte(this_, 0x08, 6, 1, 0);
    }

    public static int opl_registers_base_2_lfo_am_depth(int this_) {
        return opl_registers_base_2_byte(this_, 0xbd, 7, 1, 0);
    }

    public static int opl_registers_base_2_lfo_pm_depth(int this_) {
        return opl_registers_base_2_byte(this_, 0xbd, 6, 1, 0);
    }

    public static int opl_registers_base_2_rhythm_enable(int this_) {
        return opl_registers_base_2_byte(this_, 0xbd, 5, 1, 0);
    }

    public static int opl_registers_base_2_newflag(int this_) {
        return false ? opl_registers_base_2_byte(this_, 0x105, 0, 1, 0) : 0;
    }

    public static int opl_registers_base_2_fourop_enable(int this_) {
        return false ? opl_registers_base_2_byte(this_, 0x104, 0, 6, 0) : 0;
    }

    /**
     * per-channel registers
     */
    public static int opl_registers_base_2_ch_block_freq(int this_, int choffs) {
        return opl_registers_base_2_word(this_, 0xb0, 0, 5, 0xa0, 0, 8, choffs);
    }

    public static int opl_registers_base_2_ch_feedback(int this_, int choffs) {
        return opl_registers_base_2_byte(this_, 0xc0, 1, 3, choffs);
    }

    public static int opl_registers_base_2_ch_algorithm(int this_, int choffs) {
        return opl_registers_base_2_byte(this_, 0xc0, 0, 1, choffs) | (false ? 8 | opl_registers_base_2_byte(this_, 0xc3, 0, 1, choffs) << 1 : 0);
    }

    public static int opl_registers_base_2_ch_output_any(int this_, int choffs) {
        return opl_registers_base_2_newflag(this_) != 0 ? opl_registers_base_2_byte(this_, 0xc0 + choffs, 4, 4, 0) : 1;
    }

    public static int opl_registers_base_2_ch_output_0(int this_, int choffs) {
        return opl_registers_base_2_newflag(this_) != 0 ? opl_registers_base_2_byte(this_, 0xc0 + choffs, 4, 1, 0) : 1;
    }

    public static int opl_registers_base_2_ch_output_1(int this_, int choffs) {
        return opl_registers_base_2_newflag(this_) != 0 ? opl_registers_base_2_byte(this_, 0xc0 + choffs, 5, 1, 0) : false ? 1 : 0;
    }

    public static int opl_registers_base_2_ch_output_2(int this_, int choffs) {
        return opl_registers_base_2_newflag(this_) != 0 ? opl_registers_base_2_byte(this_, 0xc0 + choffs, 6, 1, 0) : 0;
    }

    public static int opl_registers_base_2_ch_output_3(int this_, int choffs) {
        return opl_registers_base_2_newflag(this_) != 0 ? opl_registers_base_2_byte(this_, 0xc0 + choffs, 7, 1, 0) : 0;
    }

    /**
     * per-operator registers
     */
    public static int opl_registers_base_2_op_lfo_am_enable(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x20, 7, 1, opoffs);
    }

    public static int opl_registers_base_2_op_lfo_pm_enable(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x20, 6, 1, opoffs);
    }

    public static int opl_registers_base_2_op_eg_sustain(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x20, 5, 1, opoffs);
    }

    public static int opl_registers_base_2_op_ksr(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x20, 4, 1, opoffs);
    }

    public static int opl_registers_base_2_op_multiple(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x20, 0, 4, opoffs);
    }

    public static int opl_registers_base_2_op_ksl(int this_, int opoffs) {
        int temp = opl_registers_base_2_byte(this_, 0x40, 6, 2, opoffs);
        return Ymfm_h.bitfield(temp, 1, 1) | Ymfm_h.bitfield(temp, 0, 1) << 1;
    }

    public static int opl_registers_base_2_op_total_level(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x40, 0, 6, opoffs);
    }

    public static int opl_registers_base_2_op_attack_rate(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x60, 4, 4, opoffs);
    }

    public static int opl_registers_base_2_op_decay_rate(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x60, 0, 4, opoffs);
    }

    public static int opl_registers_base_2_op_sustain_level(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x80, 4, 4, opoffs);
    }

    public static int opl_registers_base_2_op_release_rate(int this_, int opoffs) {
        return opl_registers_base_2_byte(this_, 0x80, 0, 4, opoffs);
    }

    public static int opl_registers_base_2_op_waveform(int this_, int opoffs) {
        return true ? opl_registers_base_2_byte(this_, 0xe0, 0, opl_registers_base_2_newflag(this_) != 0 ? 3 : 2, opoffs) : 0;
    }

    /**
     * return a bitfield extracted from a byte
     */
    public static int opl_registers_base_2_byte(int this_, int offset, int start, int count, int extra_offset) {
        return Ymfm_h.bitfield(ldu8(this_ + opl_registers_base_2.m_regdata + (offset + extra_offset)), start, count);
    }

    /**
     * return a bitfield extracted from a pair of bytes, MSBs listed first
     */
    public static int opl_registers_base_2_word(int this_, int offset1, int start1, int count1, int offset2, int start2, int count2, int extra_offset) {
        return opl_registers_base_2_byte(this_, offset1, start1, count1, extra_offset) << count2 | opl_registers_base_2_byte(this_, offset2, start2, count2, extra_offset);
    }

    /**
     * helper to determine if the this channel is an active rhythm channel
     */
    public static int opl_registers_base_2_is_rhythm(int this_, int choffs) {
        return opl_registers_base_2_rhythm_enable(this_) != 0 && (Integer.compareUnsigned(choffs, 6) >= 0 && Integer.compareUnsigned(choffs, 8) <= 0) ? 1 : 0;
    }

    /**
     * map channel number to register offset
     */
    public static int opl_registers_base_3_channel_offset(int chnum) {
        if (!true) {
            return chnum;
        } else {
            return Integer.remainderUnsigned(chnum, 9) + 0x100 * Integer.divideUnsigned(chnum, 9);
        }
    }

    /**
     * map operator number to register offset
     */
    public static int opl_registers_base_3_operator_offset(int opnum) {
        if (!true) {
            return opnum + 2 * Integer.divideUnsigned(opnum, 6);
        } else {
            return Integer.remainderUnsigned(opnum, 18) + 2 * (Integer.remainderUnsigned(opnum, 18) / 6) + 0x100 * Integer.divideUnsigned(opnum, 18);
        }
    }

    public static void opl_registers_base_3_operator_mapping_operator_mapping(int this_) {
    }

    public static int opl_registers_base_3_operator_mapping_operator_mapping_new(int this_) {
        opl_registers_base_3_operator_mapping_operator_mapping(this_);
        return this_;
    }

    public static int opl_registers_base_3_operator_mapping_op_assign(int this_, int arg0) {
        Libc.memcpy(this_ + opl_registers_base_3_operator_mapping.chan, arg0 + opl_registers_base_3_operator_mapping.chan, 72);
        return this_;
    }

    /**
     * return the AM offset from LFO for the given channel
     * on OPL this is just a fixed value
     */
    public static int opl_registers_base_3_lfo_am_offset(int this_, int choffs) {
        return ldu8(this_ + opl_registers_base_3.m_lfo_am);
    }

    /**
     * return LFO/noise states
     */
    public static int opl_registers_base_3_noise_state(int this_) {
        return ld32(this_ + opl_registers_base_3.m_noise_lfsr) >>> 23;
    }

    public static int opl_registers_base_3_waveform_enable(int this_) {
        return false ? opl_registers_base_3_byte(this_, 0x01, 5, 1, 0) : true ? 1 : 0;
    }

    public static int opl_registers_base_3_timer_a_value(int this_) {
        return opl_registers_base_3_byte(this_, 0x02, 0, 8, 0) * 4;
    }

    public static int opl_registers_base_3_timer_b_value(int this_) {
        return opl_registers_base_3_byte(this_, 0x03, 0, 8, 0);
    }

    public static int opl_registers_base_3_status_mask(int this_) {
        return opl_registers_base_3_byte(this_, 0x04, 0, 8, 0) & 0x78;
    }

    public static int opl_registers_base_3_irq_reset(int this_) {
        return opl_registers_base_3_byte(this_, 0x04, 7, 1, 0);
    }

    public static int opl_registers_base_3_reset_timer_b(int this_) {
        return opl_registers_base_3_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_3_byte(this_, 0x04, 5, 1, 0);
    }

    public static int opl_registers_base_3_reset_timer_a(int this_) {
        return opl_registers_base_3_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_3_byte(this_, 0x04, 6, 1, 0);
    }

    public static int opl_registers_base_3_enable_timer_b(int this_) {
        return 1;
    }

    public static int opl_registers_base_3_enable_timer_a(int this_) {
        return 1;
    }

    public static int opl_registers_base_3_load_timer_b(int this_) {
        return opl_registers_base_3_byte(this_, 0x04, 1, 1, 0);
    }

    public static int opl_registers_base_3_load_timer_a(int this_) {
        return opl_registers_base_3_byte(this_, 0x04, 0, 1, 0);
    }

    public static int opl_registers_base_3_csm(int this_) {
        return true ? 0 : opl_registers_base_3_byte(this_, 0x08, 7, 1, 0);
    }

    public static int opl_registers_base_3_note_select(int this_) {
        return opl_registers_base_3_byte(this_, 0x08, 6, 1, 0);
    }

    public static int opl_registers_base_3_lfo_am_depth(int this_) {
        return opl_registers_base_3_byte(this_, 0xbd, 7, 1, 0);
    }

    public static int opl_registers_base_3_lfo_pm_depth(int this_) {
        return opl_registers_base_3_byte(this_, 0xbd, 6, 1, 0);
    }

    public static int opl_registers_base_3_rhythm_enable(int this_) {
        return opl_registers_base_3_byte(this_, 0xbd, 5, 1, 0);
    }

    public static int opl_registers_base_3_newflag(int this_) {
        return true ? opl_registers_base_3_byte(this_, 0x105, 0, 1, 0) : 0;
    }

    public static int opl_registers_base_3_fourop_enable(int this_) {
        return true ? opl_registers_base_3_byte(this_, 0x104, 0, 6, 0) : 0;
    }

    /**
     * per-channel registers
     */
    public static int opl_registers_base_3_ch_block_freq(int this_, int choffs) {
        return opl_registers_base_3_word(this_, 0xb0, 0, 5, 0xa0, 0, 8, choffs);
    }

    public static int opl_registers_base_3_ch_feedback(int this_, int choffs) {
        return opl_registers_base_3_byte(this_, 0xc0, 1, 3, choffs);
    }

    public static int opl_registers_base_3_ch_algorithm(int this_, int choffs) {
        return opl_registers_base_3_byte(this_, 0xc0, 0, 1, choffs) | (true ? 8 | opl_registers_base_3_byte(this_, 0xc3, 0, 1, choffs) << 1 : 0);
    }

    public static int opl_registers_base_3_ch_output_any(int this_, int choffs) {
        return opl_registers_base_3_newflag(this_) != 0 ? opl_registers_base_3_byte(this_, 0xc0 + choffs, 4, 4, 0) : 1;
    }

    public static int opl_registers_base_3_ch_output_0(int this_, int choffs) {
        return opl_registers_base_3_newflag(this_) != 0 ? opl_registers_base_3_byte(this_, 0xc0 + choffs, 4, 1, 0) : 1;
    }

    public static int opl_registers_base_3_ch_output_1(int this_, int choffs) {
        return opl_registers_base_3_newflag(this_) != 0 ? opl_registers_base_3_byte(this_, 0xc0 + choffs, 5, 1, 0) : true ? 1 : 0;
    }

    public static int opl_registers_base_3_ch_output_2(int this_, int choffs) {
        return opl_registers_base_3_newflag(this_) != 0 ? opl_registers_base_3_byte(this_, 0xc0 + choffs, 6, 1, 0) : 0;
    }

    public static int opl_registers_base_3_ch_output_3(int this_, int choffs) {
        return opl_registers_base_3_newflag(this_) != 0 ? opl_registers_base_3_byte(this_, 0xc0 + choffs, 7, 1, 0) : 0;
    }

    /**
     * per-operator registers
     */
    public static int opl_registers_base_3_op_lfo_am_enable(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x20, 7, 1, opoffs);
    }

    public static int opl_registers_base_3_op_lfo_pm_enable(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x20, 6, 1, opoffs);
    }

    public static int opl_registers_base_3_op_eg_sustain(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x20, 5, 1, opoffs);
    }

    public static int opl_registers_base_3_op_ksr(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x20, 4, 1, opoffs);
    }

    public static int opl_registers_base_3_op_multiple(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x20, 0, 4, opoffs);
    }

    public static int opl_registers_base_3_op_ksl(int this_, int opoffs) {
        int temp = opl_registers_base_3_byte(this_, 0x40, 6, 2, opoffs);
        return Ymfm_h.bitfield(temp, 1, 1) | Ymfm_h.bitfield(temp, 0, 1) << 1;
    }

    public static int opl_registers_base_3_op_total_level(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x40, 0, 6, opoffs);
    }

    public static int opl_registers_base_3_op_attack_rate(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x60, 4, 4, opoffs);
    }

    public static int opl_registers_base_3_op_decay_rate(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x60, 0, 4, opoffs);
    }

    public static int opl_registers_base_3_op_sustain_level(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x80, 4, 4, opoffs);
    }

    public static int opl_registers_base_3_op_release_rate(int this_, int opoffs) {
        return opl_registers_base_3_byte(this_, 0x80, 0, 4, opoffs);
    }

    public static int opl_registers_base_3_op_waveform(int this_, int opoffs) {
        return true ? opl_registers_base_3_byte(this_, 0xe0, 0, opl_registers_base_3_newflag(this_) != 0 ? 3 : 2, opoffs) : 0;
    }

    /**
     * return a bitfield extracted from a byte
     */
    public static int opl_registers_base_3_byte(int this_, int offset, int start, int count, int extra_offset) {
        return Ymfm_h.bitfield(ldu8(this_ + opl_registers_base_3.m_regdata + (offset + extra_offset)), start, count);
    }

    /**
     * return a bitfield extracted from a pair of bytes, MSBs listed first
     */
    public static int opl_registers_base_3_word(int this_, int offset1, int start1, int count1, int offset2, int start2, int count2, int extra_offset) {
        return opl_registers_base_3_byte(this_, offset1, start1, count1, extra_offset) << count2 | opl_registers_base_3_byte(this_, offset2, start2, count2, extra_offset);
    }

    /**
     * helper to determine if the this channel is an active rhythm channel
     */
    public static int opl_registers_base_3_is_rhythm(int this_, int choffs) {
        return opl_registers_base_3_rhythm_enable(this_) != 0 && (Integer.compareUnsigned(choffs, 6) >= 0 && Integer.compareUnsigned(choffs, 8) <= 0) ? 1 : 0;
    }

    public static int opll_registers_operator_mapping_op_assign(int this_, int arg0) {
        Libc.memcpy(this_ + opll_registers_operator_mapping.chan, arg0 + opll_registers_operator_mapping.chan, 36);
        return this_;
    }

    public static void opll_registers_operator_mapping_operator_mapping(int this_) {
    }

    public static int opll_registers_operator_mapping_operator_mapping_new(int this_) {
        opll_registers_operator_mapping_operator_mapping(this_);
        return this_;
    }

    public static void opll_base_dopll_base(int this_) {
        Ymfm_fm_h.fm_engine_base_opll_registers_dfm_engine_base(this_ + opll_base.m_fm);
    }

    /**
     * map channel number to register offset
     */
    public static int opl_registers_base_4_channel_offset(int chnum) {
        if (!true) {
            return chnum;
        } else {
            return Integer.remainderUnsigned(chnum, 9) + 0x100 * Integer.divideUnsigned(chnum, 9);
        }
    }

    /**
     * map operator number to register offset
     */
    public static int opl_registers_base_4_operator_offset(int opnum) {
        if (!true) {
            return opnum + 2 * Integer.divideUnsigned(opnum, 6);
        } else {
            return Integer.remainderUnsigned(opnum, 18) + 2 * (Integer.remainderUnsigned(opnum, 18) / 6) + 0x100 * Integer.divideUnsigned(opnum, 18);
        }
    }

    public static int opl_registers_base_4_operator_mapping_op_assign(int this_, int arg0) {
        Libc.memcpy(this_ + opl_registers_base_4_operator_mapping.chan, arg0 + opl_registers_base_4_operator_mapping.chan, 72);
        return this_;
    }

    public static void opl_registers_base_4_operator_mapping_operator_mapping(int this_) {
    }

    public static int opl_registers_base_4_operator_mapping_operator_mapping_new(int this_) {
        opl_registers_base_4_operator_mapping_operator_mapping(this_);
        return this_;
    }

    /**
     * OPL4 apparently can read back FM registers?
     */
    public static int opl_registers_base_4_read(int this_, int index) {
        return ldu8(this_ + opl_registers_base_4.m_regdata + index);
    }

    /**
     * reset the LFO
     */
    public static void opl_registers_base_4_reset_lfo(int this_) {
        st16(this_ + opl_registers_base_4.m_lfo_am_counter, ldu16(st16a(this_ + opl_registers_base_4.m_lfo_pm_counter, 0)));
    }

    /**
     * return the AM offset from LFO for the given channel
     * on OPL this is just a fixed value
     */
    public static int opl_registers_base_4_lfo_am_offset(int this_, int choffs) {
        return ldu8(this_ + opl_registers_base_4.m_lfo_am);
    }

    /**
     * return LFO/noise states
     */
    public static int opl_registers_base_4_noise_state(int this_) {
        return ld32(this_ + opl_registers_base_4.m_noise_lfsr) >>> 23;
    }

    /**
     * system-wide registers
     */
    public static int opl_registers_base_4_test(int this_) {
        return opl_registers_base_4_byte(this_, 0x01, 0, 8, 0);
    }

    public static int opl_registers_base_4_waveform_enable(int this_) {
        return false ? opl_registers_base_4_byte(this_, 0x01, 5, 1, 0) : true ? 1 : 0;
    }

    public static int opl_registers_base_4_timer_a_value(int this_) {
        return opl_registers_base_4_byte(this_, 0x02, 0, 8, 0) * 4;
    }

    public static int opl_registers_base_4_timer_b_value(int this_) {
        return opl_registers_base_4_byte(this_, 0x03, 0, 8, 0);
    }

    public static int opl_registers_base_4_status_mask(int this_) {
        return opl_registers_base_4_byte(this_, 0x04, 0, 8, 0) & 0x78;
    }

    public static int opl_registers_base_4_irq_reset(int this_) {
        return opl_registers_base_4_byte(this_, 0x04, 7, 1, 0);
    }

    public static int opl_registers_base_4_reset_timer_b(int this_) {
        return opl_registers_base_4_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_4_byte(this_, 0x04, 5, 1, 0);
    }

    public static int opl_registers_base_4_reset_timer_a(int this_) {
        return opl_registers_base_4_byte(this_, 0x04, 7, 1, 0) | opl_registers_base_4_byte(this_, 0x04, 6, 1, 0);
    }

    public static int opl_registers_base_4_enable_timer_b(int this_) {
        return 1;
    }

    public static int opl_registers_base_4_enable_timer_a(int this_) {
        return 1;
    }

    public static int opl_registers_base_4_load_timer_b(int this_) {
        return opl_registers_base_4_byte(this_, 0x04, 1, 1, 0);
    }

    public static int opl_registers_base_4_load_timer_a(int this_) {
        return opl_registers_base_4_byte(this_, 0x04, 0, 1, 0);
    }

    public static int opl_registers_base_4_csm(int this_) {
        return true ? 0 : opl_registers_base_4_byte(this_, 0x08, 7, 1, 0);
    }

    public static int opl_registers_base_4_note_select(int this_) {
        return opl_registers_base_4_byte(this_, 0x08, 6, 1, 0);
    }

    public static int opl_registers_base_4_lfo_am_depth(int this_) {
        return opl_registers_base_4_byte(this_, 0xbd, 7, 1, 0);
    }

    public static int opl_registers_base_4_lfo_pm_depth(int this_) {
        return opl_registers_base_4_byte(this_, 0xbd, 6, 1, 0);
    }

    public static int opl_registers_base_4_rhythm_enable(int this_) {
        return opl_registers_base_4_byte(this_, 0xbd, 5, 1, 0);
    }

    public static int opl_registers_base_4_rhythm_keyon(int this_) {
        return opl_registers_base_4_byte(this_, 0xbd, 4, 0, 0);
    }

    public static int opl_registers_base_4_newflag(int this_) {
        return true ? opl_registers_base_4_byte(this_, 0x105, 0, 1, 0) : 0;
    }

    public static int opl_registers_base_4_new2flag(int this_) {
        return true ? opl_registers_base_4_byte(this_, 0x105, 1, 1, 0) : 0;
    }

    public static int opl_registers_base_4_fourop_enable(int this_) {
        return true ? opl_registers_base_4_byte(this_, 0x104, 0, 6, 0) : 0;
    }

    /**
     * per-channel registers
     */
    public static int opl_registers_base_4_ch_block_freq(int this_, int choffs) {
        return opl_registers_base_4_word(this_, 0xb0, 0, 5, 0xa0, 0, 8, choffs);
    }

    public static int opl_registers_base_4_ch_feedback(int this_, int choffs) {
        return opl_registers_base_4_byte(this_, 0xc0, 1, 3, choffs);
    }

    public static int opl_registers_base_4_ch_algorithm(int this_, int choffs) {
        return opl_registers_base_4_byte(this_, 0xc0, 0, 1, choffs) | (true ? 8 | opl_registers_base_4_byte(this_, 0xc3, 0, 1, choffs) << 1 : 0);
    }

    public static int opl_registers_base_4_ch_output_any(int this_, int choffs) {
        return opl_registers_base_4_newflag(this_) != 0 ? opl_registers_base_4_byte(this_, 0xc0 + choffs, 4, 4, 0) : 1;
    }

    public static int opl_registers_base_4_ch_output_0(int this_, int choffs) {
        return opl_registers_base_4_newflag(this_) != 0 ? opl_registers_base_4_byte(this_, 0xc0 + choffs, 4, 1, 0) : 1;
    }

    public static int opl_registers_base_4_ch_output_1(int this_, int choffs) {
        return opl_registers_base_4_newflag(this_) != 0 ? opl_registers_base_4_byte(this_, 0xc0 + choffs, 5, 1, 0) : true ? 1 : 0;
    }

    public static int opl_registers_base_4_ch_output_2(int this_, int choffs) {
        return opl_registers_base_4_newflag(this_) != 0 ? opl_registers_base_4_byte(this_, 0xc0 + choffs, 6, 1, 0) : 0;
    }

    public static int opl_registers_base_4_ch_output_3(int this_, int choffs) {
        return opl_registers_base_4_newflag(this_) != 0 ? opl_registers_base_4_byte(this_, 0xc0 + choffs, 7, 1, 0) : 0;
    }

    /**
     * per-operator registers
     */
    public static int opl_registers_base_4_op_lfo_am_enable(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x20, 7, 1, opoffs);
    }

    public static int opl_registers_base_4_op_lfo_pm_enable(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x20, 6, 1, opoffs);
    }

    public static int opl_registers_base_4_op_eg_sustain(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x20, 5, 1, opoffs);
    }

    public static int opl_registers_base_4_op_ksr(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x20, 4, 1, opoffs);
    }

    public static int opl_registers_base_4_op_multiple(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x20, 0, 4, opoffs);
    }

    public static int opl_registers_base_4_op_ksl(int this_, int opoffs) {
        int temp = opl_registers_base_4_byte(this_, 0x40, 6, 2, opoffs);
        return Ymfm_h.bitfield(temp, 1, 1) | Ymfm_h.bitfield(temp, 0, 1) << 1;
    }

    public static int opl_registers_base_4_op_total_level(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x40, 0, 6, opoffs);
    }

    public static int opl_registers_base_4_op_attack_rate(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x60, 4, 4, opoffs);
    }

    public static int opl_registers_base_4_op_decay_rate(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x60, 0, 4, opoffs);
    }

    public static int opl_registers_base_4_op_sustain_level(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x80, 4, 4, opoffs);
    }

    public static int opl_registers_base_4_op_release_rate(int this_, int opoffs) {
        return opl_registers_base_4_byte(this_, 0x80, 0, 4, opoffs);
    }

    public static int opl_registers_base_4_op_waveform(int this_, int opoffs) {
        return true ? opl_registers_base_4_byte(this_, 0xe0, 0, opl_registers_base_4_newflag(this_) != 0 ? 3 : 2, opoffs) : 0;
    }

    /**
     * return a bitfield extracted from a byte
     */
    public static int opl_registers_base_4_byte(int this_, int offset, int start, int count, int extra_offset) {
        return Ymfm_h.bitfield(ldu8(this_ + opl_registers_base_4.m_regdata + (offset + extra_offset)), start, count);
    }

    /**
     * return a bitfield extracted from a pair of bytes, MSBs listed first
     */
    public static int opl_registers_base_4_word(int this_, int offset1, int start1, int count1, int offset2, int start2, int count2, int extra_offset) {
        return opl_registers_base_4_byte(this_, offset1, start1, count1, extra_offset) << count2 | opl_registers_base_4_byte(this_, offset2, start2, count2, extra_offset);
    }

    /**
     * helper to determine if the this channel is an active rhythm channel
     */
    public static int opl_registers_base_4_is_rhythm(int this_, int choffs) {
        return opl_registers_base_4_rhythm_enable(this_) != 0 && (Integer.compareUnsigned(choffs, 6) >= 0 && Integer.compareUnsigned(choffs, 8) <= 0) ? 1 : 0;
    }
}
