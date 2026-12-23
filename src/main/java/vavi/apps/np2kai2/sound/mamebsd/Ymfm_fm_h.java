// ported from np2kai: sound/mamebsd/ymfm_fm.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.cxx.Array_std;
import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_channel_opll_registers;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_engine_base_opll_registers;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_operator_opll_registers;
import vavi.apps.np2kai2.struct.opdata_cache;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_1;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_2;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_3;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_4;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opll_registers;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_1;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_2;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_3;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_4;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opll_registers;
import vavi.apps.np2kai2.struct.ymfm_output_1;
import vavi.apps.np2kai2.struct.ymfm_output_2;
import vavi.apps.np2kai2.struct.ymfm_output_4;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_fm.h
 */
@SuppressWarnings("unused")
public final class Ymfm_fm_h {

    private Ymfm_fm_h() {}

    public static final int KEYON_NORMAL = 0;
    public static final int KEYON_RHYTHM = 1;
    public static final int KEYON_CSM = 2;

    /**
     * set phase_step to this value to recalculate it each sample; needed
     * in the case of PM LFO changes
     */
    public static final int opdata_cache_PHASE_STEP_DYNAMIC = 1;
    /**
     * this value is returned from the write() function for rhythm channels
     */
    public static final int fm_registers_base_RHYTHM_CHANNEL = 0xff;
    /**
     * this is the size of a full sin waveform
     */
    public static final int fm_registers_base_WAVEFORM_LENGTH = 0x400;
    /**
     * the following constants need to be defined per family:
     * uint32_t OUTPUTS: The number of outputs exposed (1-4)
     * uint32_t CHANNELS: The number of channels on the chip
     * uint32_t ALL_CHANNELS: A bitmask of all channels
     * uint32_t OPERATORS: The number of operators on the chip
     * uint32_t WAVEFORMS: The number of waveforms offered
     * uint32_t REGISTERS: The number of 8-bit registers allocated
     * uint32_t DEFAULT_PRESCALE: The starting clock prescale
     * uint32_t EG_CLOCK_DIVIDER: The clock divider of the envelope generator
     * uint32_t CSM_TRIGGER_MASK: Mask of channels to trigger in CSM mode
     * uint32_t REG_MODE: The address of the "mode" register controlling timers
     * uint8_t STATUS_TIMERA: Status bit to set when timer A fires
     * uint8_t STATUS_TIMERB: Status bit to set when tiemr B fires
     * uint8_t STATUS_BUSY: Status bit to set when the chip is busy
     * uint8_t STATUS_IRQ: Status bit to set when an IRQ is signalled
     * the following constants are uncommon:
     * bool DYNAMIC_OPS: True if ops/channel can be changed at runtime (OPL3+)
     * bool EG_HAS_DEPRESS: True if the chip has a DP ("depress"?) envelope stage (OPLL)
     * bool EG_HAS_REVERB: True if the chip has a faux reverb envelope stage (OPQ/OPZ)
     * bool EG_HAS_SSG: True if the chip has SSG envelope support (OPN)
     * bool MODULATOR_DELAY: True if the modulator is delayed by 1 sample (OPL pre-OPL3)
     */
    public static final int fm_registers_base_DYNAMIC_OPS = 0;
    public static final int fm_registers_base_EG_HAS_DEPRESS = 0;
    public static final int fm_registers_base_EG_HAS_REVERB = 0;
    public static final int fm_registers_base_EG_HAS_SSG = 0;
    public static final int fm_registers_base_MODULATOR_DELAY = 0;
    /**
     * expose some constants from the registers
     */
    public static final int fm_engine_base_opl_registers_base_1_OUTPUTS = Ymfm_opl_h.opl_registers_base_1_OUTPUTS;
    public static final int fm_engine_base_opl_registers_base_1_CHANNELS = Ymfm_opl_h.opl_registers_base_1_CHANNELS;
    public static final int fm_engine_base_opl_registers_base_1_OPERATORS = Ymfm_opl_h.opl_registers_base_1_OPERATORS;
    /**
     * also expose status flags for consumers that inject additional bits
     */
    public static final int fm_engine_base_opl_registers_base_1_STATUS_TIMERA = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_1_STATUS_TIMERA));
    public static final int fm_engine_base_opl_registers_base_1_STATUS_TIMERB = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_1_STATUS_TIMERB));
    /**
     * expose some constants from the registers
     */
    public static final int fm_engine_base_opl_registers_base_2_OUTPUTS = Ymfm_opl_h.opl_registers_base_2_OUTPUTS;
    public static final int fm_engine_base_opl_registers_base_2_CHANNELS = Ymfm_opl_h.opl_registers_base_2_CHANNELS;
    public static final int fm_engine_base_opl_registers_base_2_OPERATORS = Ymfm_opl_h.opl_registers_base_2_OPERATORS;
    /**
     * expose some constants from the registers
     */
    public static final int fm_engine_base_opl_registers_base_3_OUTPUTS = Ymfm_opl_h.opl_registers_base_3_OUTPUTS;
    public static final int fm_engine_base_opl_registers_base_3_CHANNELS = Ymfm_opl_h.opl_registers_base_3_CHANNELS;
    public static final int fm_engine_base_opl_registers_base_3_OPERATORS = Ymfm_opl_h.opl_registers_base_3_OPERATORS;
    /**
     * expose some constants from the registers
     */
    public static final int fm_engine_base_opl_registers_base_4_OUTPUTS = Ymfm_opl_h.opl_registers_base_4_OUTPUTS;
    public static final int fm_engine_base_opl_registers_base_4_CHANNELS = Ymfm_opl_h.opl_registers_base_4_CHANNELS;
    public static final int fm_engine_base_opl_registers_base_4_OPERATORS = Ymfm_opl_h.opl_registers_base_4_OPERATORS;
    /**
     * expose some constants from the registers
     */
    public static final int fm_engine_base_opll_registers_OUTPUTS = Ymfm_opl_h.opll_registers_OUTPUTS;
    public static final int fm_engine_base_opll_registers_CHANNELS = Ymfm_opl_h.opll_registers_CHANNELS;
    public static final int fm_engine_base_opll_registers_OPERATORS = Ymfm_opl_h.opll_registers_OPERATORS;
    /**
     * "quiet" value, used to optimize when we can skip doing work
     */
    public static final int fm_operator_opl_registers_base_1_EG_QUIET = 0x380;
    /**
     * "quiet" value, used to optimize when we can skip doing work
     */
    public static final int fm_operator_opl_registers_base_2_EG_QUIET = 0x380;
    /**
     * "quiet" value, used to optimize when we can skip doing work
     */
    public static final int fm_operator_opl_registers_base_3_EG_QUIET = 0x380;
    /**
     * "quiet" value, used to optimize when we can skip doing work
     */
    public static final int fm_operator_opl_registers_base_4_EG_QUIET = 0x380;
    /**
     * "quiet" value, used to optimize when we can skip doing work
     */
    public static final int fm_operator_opll_registers_EG_QUIET = 0x380;
    public static final int fm_engine_base_opl_registers_base_1_ALL_CHANNELS = Ymfm_opl_h.opl_registers_base_1_ALL_CHANNELS;
    public static final int fm_engine_base_opl_registers_base_1_STATUS_BUSY = Ymfm_opl_h.opl_registers_base_1_STATUS_BUSY;
    public static final int fm_engine_base_opl_registers_base_1_STATUS_IRQ = Ymfm_opl_h.opl_registers_base_1_STATUS_IRQ;
    public static final int fm_engine_base_opl_registers_base_2_ALL_CHANNELS = Ymfm_opl_h.opl_registers_base_2_ALL_CHANNELS;
    /**
     * also expose status flags for consumers that inject additional bits
     */
    public static final int fm_engine_base_opl_registers_base_2_STATUS_TIMERA = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_2_STATUS_TIMERA));
    public static final int fm_engine_base_opl_registers_base_2_STATUS_TIMERB = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_2_STATUS_TIMERB));
    public static final int fm_engine_base_opl_registers_base_2_STATUS_BUSY = Ymfm_opl_h.opl_registers_base_2_STATUS_BUSY;
    public static final int fm_engine_base_opl_registers_base_2_STATUS_IRQ = Ymfm_opl_h.opl_registers_base_2_STATUS_IRQ;
    public static final int fm_engine_base_opl_registers_base_3_ALL_CHANNELS = Ymfm_opl_h.opl_registers_base_3_ALL_CHANNELS;
    /**
     * also expose status flags for consumers that inject additional bits
     */
    public static final int fm_engine_base_opl_registers_base_3_STATUS_TIMERA = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_3_STATUS_TIMERA));
    public static final int fm_engine_base_opl_registers_base_3_STATUS_TIMERB = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_3_STATUS_TIMERB));
    public static final int fm_engine_base_opl_registers_base_3_STATUS_BUSY = Ymfm_opl_h.opl_registers_base_3_STATUS_BUSY;
    public static final int fm_engine_base_opl_registers_base_3_STATUS_IRQ = Ymfm_opl_h.opl_registers_base_3_STATUS_IRQ;
    public static final int fm_engine_base_opl_registers_base_4_ALL_CHANNELS = Ymfm_opl_h.opl_registers_base_4_ALL_CHANNELS;
    /**
     * also expose status flags for consumers that inject additional bits
     */
    public static final int fm_engine_base_opl_registers_base_4_STATUS_TIMERA = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_4_STATUS_TIMERA));
    public static final int fm_engine_base_opl_registers_base_4_STATUS_TIMERB = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opl_registers_base_4_STATUS_TIMERB));
    public static final int fm_engine_base_opl_registers_base_4_STATUS_BUSY = Ymfm_opl_h.opl_registers_base_4_STATUS_BUSY;
    public static final int fm_engine_base_opl_registers_base_4_STATUS_IRQ = Ymfm_opl_h.opl_registers_base_4_STATUS_IRQ;
    public static final int fm_engine_base_opll_registers_ALL_CHANNELS = Ymfm_opl_h.opll_registers_ALL_CHANNELS;
    /**
     * also expose status flags for consumers that inject additional bits
     */
    public static final int fm_engine_base_opll_registers_STATUS_TIMERA = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opll_registers_STATUS_TIMERA));
    public static final int fm_engine_base_opll_registers_STATUS_TIMERB = st8a(alloc(1, 4), ldu8(Ymfm_opl_h.opll_registers_STATUS_TIMERB));
    public static final int fm_engine_base_opll_registers_STATUS_BUSY = Ymfm_opl_h.opll_registers_STATUS_BUSY;
    public static final int fm_engine_base_opll_registers_STATUS_IRQ = Ymfm_opl_h.opll_registers_STATUS_IRQ;

    public static final int fp_fm_engine_base_opl_registers_base_1_dfm_engine_base = fn((Fn.V_I) Ymfm_fm_h::fm_engine_base_opl_registers_base_1_dfm_engine_base);
    public static final int fp_fm_engine_base_opl_registers_base_2_dfm_engine_base = fn((Fn.V_I) Ymfm_fm_h::fm_engine_base_opl_registers_base_2_dfm_engine_base);
    public static final int fp_fm_engine_base_opl_registers_base_3_dfm_engine_base = fn((Fn.V_I) Ymfm_fm_h::fm_engine_base_opl_registers_base_3_dfm_engine_base);
    public static final int fp_fm_engine_base_opl_registers_base_4_dfm_engine_base = fn((Fn.V_I) Ymfm_fm_h::fm_engine_base_opl_registers_base_4_dfm_engine_base);
    public static final int fp_fm_engine_base_opll_registers_dfm_engine_base = fn((Fn.V_I) Ymfm_fm_h::fm_engine_base_opll_registers_dfm_engine_base);

    /**
     * system-wide register defaults
     */
    public static int fm_registers_base_status_mask(int this_) {
        return 0;
    }

    public static int fm_registers_base_irq_reset(int this_) {
        return 0;
    }

    public static int fm_registers_base_noise_enable(int this_) {
        return 0;
    }

    public static int fm_registers_base_rhythm_enable(int this_) {
        return 0;
    }

    /**
     * per-operator register defaults
     */
    public static int fm_registers_base_op_ssg_eg_enable(int this_, int opoffs) {
        return 0;
    }

    public static int fm_registers_base_op_ssg_eg_mode(int this_, int opoffs) {
        return 0;
    }

    /**
     * helper to encode four operator numbers into a 32-bit value in the
     * operator maps for each register class
     */
    public static int fm_registers_base_operator_list(int o1, int o2, int o3, int o4) {
        return o1 | o2 << 8 | o3 << 16 | o4 << 24;
    }

    /**
     * helper to apply KSR to the raw ADSR rate, ignoring ksr if the
     * raw value is 0, and clamping to 63
     */
    public static int fm_registers_base_effective_rate(int rawrate, int ksr) {
        final int fp = enter(16);
        return leave(fp + 16, rawrate == 0 ? 0 : ld32(Algorithm_std.min_unsigned_int(st32a(fp + 0, rawrate + ksr), st32a(fp + 4, 63))));
    }

    /**
     * compute sample rate
     */
    public static int fm_engine_base_opl_registers_base_1_sample_rate(int this_, int baseclock) {
        return Integer.divideUnsigned(baseclock, ldu8(this_ + fm_engine_base_opl_registers_base_1.m_clock_prescale) * fm_engine_base_opl_registers_base_1_OPERATORS);
    }

    /**
     * invalidate any caches
     */
    public static void fm_engine_base_opl_registers_base_1_invalidate_caches(int this_) {
        st32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels, Ymfm_opl_h.opl_registers_base_1_ALL_CHANNELS);
    }

    /**
     * compute sample rate
     */
    public static int fm_engine_base_opl_registers_base_2_sample_rate(int this_, int baseclock) {
        return Integer.divideUnsigned(baseclock, ldu8(this_ + fm_engine_base_opl_registers_base_2.m_clock_prescale) * fm_engine_base_opl_registers_base_2_OPERATORS);
    }

    /**
     * invalidate any caches
     */
    public static void fm_engine_base_opl_registers_base_2_invalidate_caches(int this_) {
        st32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels, Ymfm_opl_h.opl_registers_base_2_ALL_CHANNELS);
    }

    /**
     * compute sample rate
     */
    public static int fm_engine_base_opl_registers_base_3_sample_rate(int this_, int baseclock) {
        return Integer.divideUnsigned(baseclock, ldu8(this_ + fm_engine_base_opl_registers_base_3.m_clock_prescale) * fm_engine_base_opl_registers_base_3_OPERATORS);
    }

    /**
     * return a reference to our registers
     */
    public static int fm_engine_base_opl_registers_base_3_regs(int this_) {
        return this_ + fm_engine_base_opl_registers_base_3.m_regs;
    }

    /**
     * invalidate any caches
     */
    public static void fm_engine_base_opl_registers_base_3_invalidate_caches(int this_) {
        st32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels, Ymfm_opl_h.opl_registers_base_3_ALL_CHANNELS);
    }

    public static void fm_engine_base_opl_registers_base_3_dfm_engine_base(int this_) {
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 18 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 19 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 20 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 21 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 22 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 23 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 24 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 25 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 26 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 27 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 28 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 29 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 30 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 31 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 32 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 33 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 34 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_operator + 35 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 9 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 10 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 11 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 12 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 13 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 14 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 15 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 16 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(this_ + fm_engine_base_opl_registers_base_3.m_channel + 17 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Ymfm_h.ymfm_engine_callbacks_dymfm_engine_callbacks(this_);
    }

    /**
     * invalidate any caches
     */
    public static void fm_engine_base_opl_registers_base_4_invalidate_caches(int this_) {
        st32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels, Ymfm_opl_h.opl_registers_base_4_ALL_CHANNELS);
    }

    /**
     * compute sample rate
     */
    public static int fm_engine_base_opll_registers_sample_rate(int this_, int baseclock) {
        return Integer.divideUnsigned(baseclock, ldu8(this_ + fm_engine_base_opll_registers.m_clock_prescale) * fm_engine_base_opll_registers_OPERATORS);
    }

    /**
     * return a reference to our registers
     */
    public static int fm_engine_base_opll_registers_regs(int this_) {
        return this_ + fm_engine_base_opll_registers.m_regs;
    }

    /**
     * invalidate any caches
     */
    public static void fm_engine_base_opll_registers_invalidate_caches(int this_) {
        st32(this_ + fm_engine_base_opll_registers.m_modified_channels, Ymfm_opl_h.opll_registers_ALL_CHANNELS);
    }

    public static void opdata_cache_opdata_cache(int this_) {
        st8(this_ + opdata_cache.eg_shift, 0);
    }

    public static int opdata_cache_opdata_cache_new(int this_) {
        opdata_cache_opdata_cache(this_);
        return this_;
    }

    public static void fm_registers_base_fm_registers_base(int this_) {
    }

    public static int fm_registers_base_fm_registers_base_new(int this_) {
        fm_registers_base_fm_registers_base(this_);
        return this_;
    }

    /**
     * return the operator/channel offset
     */
    public static int fm_operator_opl_registers_base_1_opoffs(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs);
    }

    /**
     * set the current channel
     */
    public static void fm_operator_opl_registers_base_1_set_choffs(int this_, int choffs) {
        st32(this_ + fm_operator_opl_registers_base_1.m_choffs, choffs);
    }

    /**
     * return the current phase value
     */
    public static int fm_operator_opl_registers_base_1_phase(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_1.m_phase) >>> 10;
    }

    /**
     * return the operator/channel offset
     */
    public static int fm_operator_opl_registers_base_2_opoffs(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs);
    }

    /**
     * set the current channel
     */
    public static void fm_operator_opl_registers_base_2_set_choffs(int this_, int choffs) {
        st32(this_ + fm_operator_opl_registers_base_2.m_choffs, choffs);
    }

    /**
     * return the current phase value
     */
    public static int fm_operator_opl_registers_base_2_phase(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_2.m_phase) >>> 10;
    }

    /**
     * return the operator/channel offset
     */
    public static int fm_operator_opl_registers_base_3_opoffs(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs);
    }

    /**
     * set the current channel
     */
    public static void fm_operator_opl_registers_base_3_set_choffs(int this_, int choffs) {
        st32(this_ + fm_operator_opl_registers_base_3.m_choffs, choffs);
    }

    /**
     * return the current phase value
     */
    public static int fm_operator_opl_registers_base_3_phase(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_3.m_phase) >>> 10;
    }

    /**
     * return the operator/channel offset
     */
    public static int fm_operator_opl_registers_base_4_opoffs(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs);
    }

    /**
     * set the current channel
     */
    public static void fm_operator_opl_registers_base_4_set_choffs(int this_, int choffs) {
        st32(this_ + fm_operator_opl_registers_base_4.m_choffs, choffs);
    }

    /**
     * return the current phase value
     */
    public static int fm_operator_opl_registers_base_4_phase(int this_) {
        return ld32(this_ + fm_operator_opl_registers_base_4.m_phase) >>> 10;
    }

    /**
     * return the operator/channel offset
     */
    public static int fm_operator_opll_registers_opoffs(int this_) {
        return ld32(this_ + fm_operator_opll_registers.m_opoffs);
    }

    /**
     * set the current channel
     */
    public static void fm_operator_opll_registers_set_choffs(int this_, int choffs) {
        st32(this_ + fm_operator_opll_registers.m_choffs, choffs);
    }

    /**
     * return the current phase value
     */
    public static int fm_operator_opll_registers_phase(int this_) {
        return ld32(this_ + fm_operator_opll_registers.m_phase) >>> 10;
    }

    /**
     * assign operators
     */
    public static void fm_channel_opl_registers_base_1_assign(int this_, int index, int op) {
        st32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, index), op);
        if (op != 0) {
            fm_operator_opl_registers_base_1_set_choffs(op, ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        }
    }

    /**
     * are we a 4-operator channel or a 2-operator one?
     */
    public static int fm_channel_opl_registers_base_1_is4op(int this_) {
        if (false) {
            return ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 2)) != 0 ? 1 : 0;
        }
        return Integer.divideUnsigned(Ymfm_opl_h.opl_registers_base_1_OPERATORS, Ymfm_opl_h.opl_registers_base_1_CHANNELS) == 4 ? 1 : 0;
    }

    /**
     * helper to add values to the outputs based on channel enables
     */
    public static void fm_channel_opl_registers_base_1_add_to_output(int this_, int choffs, int output, int value) {
        // create these constants to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int out0_index = 0;
        int out1_index = Integer.remainderUnsigned(1, Ymfm_opl_h.opl_registers_base_1_OUTPUTS);
        int out2_index = Integer.remainderUnsigned(2, Ymfm_opl_h.opl_registers_base_1_OUTPUTS);
        int out3_index = Integer.remainderUnsigned(3, Ymfm_opl_h.opl_registers_base_1_OUTPUTS);
        if (Ymfm_opl_h.opl_registers_base_1_OUTPUTS == 1 || Ymfm_opl_h.opl_registers_base_1_ch_output_0(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out0_index * 4, ld32(output + ymfm_output_1.data + out0_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_1_OUTPUTS, 2) >= 0 && Ymfm_opl_h.opl_registers_base_1_ch_output_1(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out1_index * 4, ld32(output + ymfm_output_1.data + out1_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_1_OUTPUTS, 3) >= 0 && Ymfm_opl_h.opl_registers_base_1_ch_output_2(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out2_index * 4, ld32(output + ymfm_output_1.data + out2_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_1_OUTPUTS, 4) >= 0 && Ymfm_opl_h.opl_registers_base_1_ch_output_3(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out3_index * 4, ld32(output + ymfm_output_1.data + out3_index * 4) + value);
        }
    }

    /**
     * assign operators
     */
    public static void fm_channel_opl_registers_base_2_assign(int this_, int index, int op) {
        st32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, index), op);
        if (op != 0) {
            fm_operator_opl_registers_base_2_set_choffs(op, ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        }
    }

    /**
     * are we a 4-operator channel or a 2-operator one?
     */
    public static int fm_channel_opl_registers_base_2_is4op(int this_) {
        if (false) {
            return ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 2)) != 0 ? 1 : 0;
        }
        return Integer.divideUnsigned(Ymfm_opl_h.opl_registers_base_2_OPERATORS, Ymfm_opl_h.opl_registers_base_2_CHANNELS) == 4 ? 1 : 0;
    }

    /**
     * helper to add values to the outputs based on channel enables
     */
    public static void fm_channel_opl_registers_base_2_add_to_output(int this_, int choffs, int output, int value) {
        // create these constants to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int out0_index = 0;
        int out1_index = Integer.remainderUnsigned(1, Ymfm_opl_h.opl_registers_base_2_OUTPUTS);
        int out2_index = Integer.remainderUnsigned(2, Ymfm_opl_h.opl_registers_base_2_OUTPUTS);
        int out3_index = Integer.remainderUnsigned(3, Ymfm_opl_h.opl_registers_base_2_OUTPUTS);
        if (Ymfm_opl_h.opl_registers_base_2_OUTPUTS == 1 || Ymfm_opl_h.opl_registers_base_2_ch_output_0(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out0_index * 4, ld32(output + ymfm_output_1.data + out0_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_2_OUTPUTS, 2) >= 0 && Ymfm_opl_h.opl_registers_base_2_ch_output_1(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out1_index * 4, ld32(output + ymfm_output_1.data + out1_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_2_OUTPUTS, 3) >= 0 && Ymfm_opl_h.opl_registers_base_2_ch_output_2(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out2_index * 4, ld32(output + ymfm_output_1.data + out2_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_2_OUTPUTS, 4) >= 0 && Ymfm_opl_h.opl_registers_base_2_ch_output_3(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), choffs) != 0) {
            st32(output + ymfm_output_1.data + out3_index * 4, ld32(output + ymfm_output_1.data + out3_index * 4) + value);
        }
    }

    /**
     * assign operators
     */
    public static void fm_channel_opl_registers_base_3_assign(int this_, int index, int op) {
        st32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, index), op);
        if (op != 0) {
            fm_operator_opl_registers_base_3_set_choffs(op, ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        }
    }

    /**
     * are we a 4-operator channel or a 2-operator one?
     */
    public static int fm_channel_opl_registers_base_3_is4op(int this_) {
        if (true) {
            return ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 2)) != 0 ? 1 : 0;
        }
        return Integer.divideUnsigned(Ymfm_opl_h.opl_registers_base_3_OPERATORS, Ymfm_opl_h.opl_registers_base_3_CHANNELS) == 4 ? 1 : 0;
    }

    /**
     * helper to add values to the outputs based on channel enables
     */
    public static void fm_channel_opl_registers_base_3_add_to_output(int this_, int choffs, int output, int value) {
        // create these constants to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int out0_index = 0;
        int out1_index = Integer.remainderUnsigned(1, Ymfm_opl_h.opl_registers_base_3_OUTPUTS);
        int out2_index = Integer.remainderUnsigned(2, Ymfm_opl_h.opl_registers_base_3_OUTPUTS);
        int out3_index = Integer.remainderUnsigned(3, Ymfm_opl_h.opl_registers_base_3_OUTPUTS);
        if (Ymfm_opl_h.opl_registers_base_3_OUTPUTS == 1 || Ymfm_opl_h.opl_registers_base_3_ch_output_0(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out0_index * 4, ld32(output + ymfm_output_4.data + out0_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_3_OUTPUTS, 2) >= 0 && Ymfm_opl_h.opl_registers_base_3_ch_output_1(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out1_index * 4, ld32(output + ymfm_output_4.data + out1_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_3_OUTPUTS, 3) >= 0 && Ymfm_opl_h.opl_registers_base_3_ch_output_2(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out2_index * 4, ld32(output + ymfm_output_4.data + out2_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_3_OUTPUTS, 4) >= 0 && Ymfm_opl_h.opl_registers_base_3_ch_output_3(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out3_index * 4, ld32(output + ymfm_output_4.data + out3_index * 4) + value);
        }
    }

    /**
     * assign operators
     */
    public static void fm_channel_opl_registers_base_4_assign(int this_, int index, int op) {
        st32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, index), op);
        if (op != 0) {
            fm_operator_opl_registers_base_4_set_choffs(op, ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        }
    }

    /**
     * are we a 4-operator channel or a 2-operator one?
     */
    public static int fm_channel_opl_registers_base_4_is4op(int this_) {
        if (true) {
            return ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 2)) != 0 ? 1 : 0;
        }
        return Integer.divideUnsigned(Ymfm_opl_h.opl_registers_base_4_OPERATORS, Ymfm_opl_h.opl_registers_base_4_CHANNELS) == 4 ? 1 : 0;
    }

    /**
     * helper to add values to the outputs based on channel enables
     */
    public static void fm_channel_opl_registers_base_4_add_to_output(int this_, int choffs, int output, int value) {
        // create these constants to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int out0_index = 0;
        int out1_index = Integer.remainderUnsigned(1, Ymfm_opl_h.opl_registers_base_4_OUTPUTS);
        int out2_index = Integer.remainderUnsigned(2, Ymfm_opl_h.opl_registers_base_4_OUTPUTS);
        int out3_index = Integer.remainderUnsigned(3, Ymfm_opl_h.opl_registers_base_4_OUTPUTS);
        if (Ymfm_opl_h.opl_registers_base_4_OUTPUTS == 1 || Ymfm_opl_h.opl_registers_base_4_ch_output_0(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out0_index * 4, ld32(output + ymfm_output_4.data + out0_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_4_OUTPUTS, 2) >= 0 && Ymfm_opl_h.opl_registers_base_4_ch_output_1(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out1_index * 4, ld32(output + ymfm_output_4.data + out1_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_4_OUTPUTS, 3) >= 0 && Ymfm_opl_h.opl_registers_base_4_ch_output_2(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out2_index * 4, ld32(output + ymfm_output_4.data + out2_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_4_OUTPUTS, 4) >= 0 && Ymfm_opl_h.opl_registers_base_4_ch_output_3(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), choffs) != 0) {
            st32(output + ymfm_output_4.data + out3_index * 4, ld32(output + ymfm_output_4.data + out3_index * 4) + value);
        }
    }

    /**
     * assign operators
     */
    public static void fm_channel_opll_registers_assign(int this_, int index, int op) {
        st32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, index), op);
        if (op != 0) {
            fm_operator_opll_registers_set_choffs(op, ld32(this_ + fm_channel_opll_registers.m_choffs));
        }
    }

    /**
     * are we a 4-operator channel or a 2-operator one?
     */
    public static int fm_channel_opll_registers_is4op(int this_) {
        if (false) {
            return ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 2)) != 0 ? 1 : 0;
        }
        return Integer.divideUnsigned(Ymfm_opl_h.opll_registers_OPERATORS, Ymfm_opl_h.opll_registers_CHANNELS) == 4 ? 1 : 0;
    }

    /**
     * helper to add values to the outputs based on channel enables
     */
    public static void fm_channel_opll_registers_add_to_output(int this_, int choffs, int output, int value) {
        // create these constants to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int out0_index = 0;
        int out1_index = Integer.remainderUnsigned(1, Ymfm_opl_h.opll_registers_OUTPUTS);
        int out2_index = Integer.remainderUnsigned(2, Ymfm_opl_h.opll_registers_OUTPUTS);
        int out3_index = Integer.remainderUnsigned(3, Ymfm_opl_h.opll_registers_OUTPUTS);
        if (Ymfm_opl_h.opll_registers_OUTPUTS == 1 || Ymfm_opl_h.opll_registers_ch_output_0(ld32(this_ + fm_channel_opll_registers.m_regs), choffs) != 0) {
            st32(output + ymfm_output_2.data + out0_index * 4, ld32(output + ymfm_output_2.data + out0_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opll_registers_OUTPUTS, 2) >= 0 && Ymfm_opl_h.opll_registers_ch_output_1(ld32(this_ + fm_channel_opll_registers.m_regs), choffs) != 0) {
            st32(output + ymfm_output_2.data + out1_index * 4, ld32(output + ymfm_output_2.data + out1_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opll_registers_OUTPUTS, 3) >= 0 && Ymfm_opl_h.opll_registers_ch_output_2(ld32(this_ + fm_channel_opll_registers.m_regs), choffs) != 0) {
            st32(output + ymfm_output_2.data + out2_index * 4, ld32(output + ymfm_output_2.data + out2_index * 4) + value);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opll_registers_OUTPUTS, 4) >= 0 && Ymfm_opl_h.opll_registers_ch_output_3(ld32(this_ + fm_channel_opll_registers.m_regs), choffs) != 0) {
            st32(output + ymfm_output_2.data + out3_index * 4, ld32(output + ymfm_output_2.data + out3_index * 4) + value);
        }
    }

    /**
     * set/reset bits in the status register, updating the IRQ status
     */
    public static int fm_engine_base_opl_registers_base_1_set_reset_status(int this_, int set, int reset) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_1.m_status, (ldu8(this_ + fm_engine_base_opl_registers_base_1.m_status) | set) & ~(reset | fm_engine_base_opl_registers_base_1_STATUS_BUSY));
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf)) + 8)).call(t1_);
        return ldu8(this_ + fm_engine_base_opl_registers_base_1.m_status) & ~Ymfm_opl_h.opl_registers_base_1_status_mask(this_ + fm_engine_base_opl_registers_base_1.m_regs);
    }

    /**
     * set the IRQ mask
     */
    public static void fm_engine_base_opl_registers_base_1_set_irq_mask(int this_, int mask) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_1.m_irq_mask, mask);
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf)) + 8)).call(t1_);
    }

    /**
     * return the current clock prescale
     */
    public static int fm_engine_base_opl_registers_base_1_clock_prescale(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_1.m_clock_prescale);
    }

    /**
     * set prescale factor (2/3/6)
     */
    public static void fm_engine_base_opl_registers_base_1_set_clock_prescale(int this_, int prescale) {
        st8(this_ + fm_engine_base_opl_registers_base_1.m_clock_prescale, prescale & 0xff);
    }

    /**
     * return the owning device
     */
    public static int fm_engine_base_opl_registers_base_1_intf(int this_) {
        return ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int fm_engine_base_opl_registers_base_1_regs(int this_) {
        return this_ + fm_engine_base_opl_registers_base_1.m_regs;
    }

    /**
     * simple getters for debugging
     */
    public static int fm_engine_base_opl_registers_base_1_debug_channel(int this_, int index) {
        return Memory_std.unique_ptr_fm_channel_opl_registers_base_1_get(this_ + fm_engine_base_opl_registers_base_1.m_channel + index * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
    }

    public static int fm_engine_base_opl_registers_base_1_debug_operator_unsigned_int_const(int this_, int index) {
        return Memory_std.unique_ptr_fm_operator_opl_registers_base_1_get(this_ + fm_engine_base_opl_registers_base_1.m_operator + index * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
    }

    public static void fm_engine_base_opl_registers_base_1_dfm_engine_base(int this_) {
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(this_ + fm_engine_base_opl_registers_base_1.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Ymfm_h.ymfm_engine_callbacks_dymfm_engine_callbacks(this_);
    }

    /**
     * set/reset bits in the status register, updating the IRQ status
     */
    public static int fm_engine_base_opl_registers_base_2_set_reset_status(int this_, int set, int reset) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_2.m_status, (ldu8(this_ + fm_engine_base_opl_registers_base_2.m_status) | set) & ~(reset | fm_engine_base_opl_registers_base_2_STATUS_BUSY));
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf)) + 8)).call(t1_);
        return ldu8(this_ + fm_engine_base_opl_registers_base_2.m_status) & ~Ymfm_opl_h.opl_registers_base_2_status_mask(this_ + fm_engine_base_opl_registers_base_2.m_regs);
    }

    /**
     * set the IRQ mask
     */
    public static void fm_engine_base_opl_registers_base_2_set_irq_mask(int this_, int mask) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_2.m_irq_mask, mask);
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf)) + 8)).call(t1_);
    }

    /**
     * return the current clock prescale
     */
    public static int fm_engine_base_opl_registers_base_2_clock_prescale(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_2.m_clock_prescale);
    }

    /**
     * set prescale factor (2/3/6)
     */
    public static void fm_engine_base_opl_registers_base_2_set_clock_prescale(int this_, int prescale) {
        st8(this_ + fm_engine_base_opl_registers_base_2.m_clock_prescale, prescale & 0xff);
    }

    /**
     * return the owning device
     */
    public static int fm_engine_base_opl_registers_base_2_intf(int this_) {
        return ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int fm_engine_base_opl_registers_base_2_regs(int this_) {
        return this_ + fm_engine_base_opl_registers_base_2.m_regs;
    }

    /**
     * simple getters for debugging
     */
    public static int fm_engine_base_opl_registers_base_2_debug_channel(int this_, int index) {
        return Memory_std.unique_ptr_fm_channel_opl_registers_base_2_get(this_ + fm_engine_base_opl_registers_base_2.m_channel + index * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
    }

    public static int fm_engine_base_opl_registers_base_2_debug_operator_unsigned_int_const(int this_, int index) {
        return Memory_std.unique_ptr_fm_operator_opl_registers_base_2_get(this_ + fm_engine_base_opl_registers_base_2.m_operator + index * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
    }

    public static void fm_engine_base_opl_registers_base_2_dfm_engine_base(int this_) {
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(this_ + fm_engine_base_opl_registers_base_2.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Ymfm_h.ymfm_engine_callbacks_dymfm_engine_callbacks(this_);
    }

    /**
     * set/reset bits in the status register, updating the IRQ status
     */
    public static int fm_engine_base_opl_registers_base_3_set_reset_status(int this_, int set, int reset) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_3.m_status, (ldu8(this_ + fm_engine_base_opl_registers_base_3.m_status) | set) & ~(reset | fm_engine_base_opl_registers_base_3_STATUS_BUSY));
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf)) + 8)).call(t1_);
        return ldu8(this_ + fm_engine_base_opl_registers_base_3.m_status) & ~Ymfm_opl_h.opl_registers_base_3_status_mask(this_ + fm_engine_base_opl_registers_base_3.m_regs);
    }

    /**
     * set the IRQ mask
     */
    public static void fm_engine_base_opl_registers_base_3_set_irq_mask(int this_, int mask) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_3.m_irq_mask, mask);
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf)) + 8)).call(t1_);
    }

    /**
     * return the current clock prescale
     */
    public static int fm_engine_base_opl_registers_base_3_clock_prescale(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_3.m_clock_prescale);
    }

    /**
     * set prescale factor (2/3/6)
     */
    public static void fm_engine_base_opl_registers_base_3_set_clock_prescale(int this_, int prescale) {
        st8(this_ + fm_engine_base_opl_registers_base_3.m_clock_prescale, prescale & 0xff);
    }

    /**
     * return the owning device
     */
    public static int fm_engine_base_opl_registers_base_3_intf(int this_) {
        return ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf);
    }

    /**
     * simple getters for debugging
     */
    public static int fm_engine_base_opl_registers_base_3_debug_channel(int this_, int index) {
        return Memory_std.unique_ptr_fm_channel_opl_registers_base_3_get(this_ + fm_engine_base_opl_registers_base_3.m_channel + index * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
    }

    public static int fm_engine_base_opl_registers_base_3_debug_operator_unsigned_int_const(int this_, int index) {
        return Memory_std.unique_ptr_fm_operator_opl_registers_base_3_get(this_ + fm_engine_base_opl_registers_base_3.m_operator + index * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
    }

    /**
     * set/reset bits in the status register, updating the IRQ status
     */
    public static int fm_engine_base_opl_registers_base_4_set_reset_status(int this_, int set, int reset) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_4.m_status, (ldu8(this_ + fm_engine_base_opl_registers_base_4.m_status) | set) & ~(reset | fm_engine_base_opl_registers_base_4_STATUS_BUSY));
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf)) + 8)).call(t1_);
        return ldu8(this_ + fm_engine_base_opl_registers_base_4.m_status) & ~Ymfm_opl_h.opl_registers_base_4_status_mask(this_ + fm_engine_base_opl_registers_base_4.m_regs);
    }

    /**
     * set the IRQ mask
     */
    public static void fm_engine_base_opl_registers_base_4_set_irq_mask(int this_, int mask) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opl_registers_base_4.m_irq_mask, mask);
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf)) + 8)).call(t1_);
    }

    /**
     * return the current clock prescale
     */
    public static int fm_engine_base_opl_registers_base_4_clock_prescale(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_4.m_clock_prescale);
    }

    /**
     * set prescale factor (2/3/6)
     */
    public static void fm_engine_base_opl_registers_base_4_set_clock_prescale(int this_, int prescale) {
        st8(this_ + fm_engine_base_opl_registers_base_4.m_clock_prescale, prescale & 0xff);
    }

    /**
     * compute sample rate
     */
    public static int fm_engine_base_opl_registers_base_4_sample_rate(int this_, int baseclock) {
        return Integer.divideUnsigned(baseclock, ldu8(this_ + fm_engine_base_opl_registers_base_4.m_clock_prescale) * fm_engine_base_opl_registers_base_4_OPERATORS);
    }

    /**
     * return the owning device
     */
    public static int fm_engine_base_opl_registers_base_4_intf(int this_) {
        return ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int fm_engine_base_opl_registers_base_4_regs(int this_) {
        return this_ + fm_engine_base_opl_registers_base_4.m_regs;
    }

    /**
     * simple getters for debugging
     */
    public static int fm_engine_base_opl_registers_base_4_debug_channel(int this_, int index) {
        return Memory_std.unique_ptr_fm_channel_opl_registers_base_4_get(this_ + fm_engine_base_opl_registers_base_4.m_channel + index * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
    }

    public static int fm_engine_base_opl_registers_base_4_debug_operator_unsigned_int_const(int this_, int index) {
        return Memory_std.unique_ptr_fm_operator_opl_registers_base_4_get(this_ + fm_engine_base_opl_registers_base_4.m_operator + index * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
    }

    public static void fm_engine_base_opl_registers_base_4_dfm_engine_base(int this_) {
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 18 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 19 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 20 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 21 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 22 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 23 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 24 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 25 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 26 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 27 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 28 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 29 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 30 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 31 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 32 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 33 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 34 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_operator + 35 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 9 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 10 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 11 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 12 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 13 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 14 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 15 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 16 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(this_ + fm_engine_base_opl_registers_base_4.m_channel + 17 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Ymfm_h.ymfm_engine_callbacks_dymfm_engine_callbacks(this_);
    }

    /**
     * set/reset bits in the status register, updating the IRQ status
     */
    public static int fm_engine_base_opll_registers_set_reset_status(int this_, int set, int reset) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opll_registers.m_status, (ldu8(this_ + fm_engine_base_opll_registers.m_status) | set) & ~(reset | fm_engine_base_opll_registers_STATUS_BUSY));
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opll_registers.m_intf)) + 8)).call(t1_);
        return ldu8(this_ + fm_engine_base_opll_registers.m_status) & ~Ymfm_opl_h.opll_registers_status_mask(this_ + fm_engine_base_opll_registers.m_regs);
    }

    /**
     * set the IRQ mask
     */
    public static void fm_engine_base_opll_registers_set_irq_mask(int this_, int mask) {
        int t1_ = 0;
        st8(this_ + fm_engine_base_opll_registers.m_irq_mask, mask);
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opll_registers.m_intf)) + 8)).call(t1_);
    }

    /**
     * return the current clock prescale
     */
    public static int fm_engine_base_opll_registers_clock_prescale(int this_) {
        return ldu8(this_ + fm_engine_base_opll_registers.m_clock_prescale);
    }

    /**
     * set prescale factor (2/3/6)
     */
    public static void fm_engine_base_opll_registers_set_clock_prescale(int this_, int prescale) {
        st8(this_ + fm_engine_base_opll_registers.m_clock_prescale, prescale & 0xff);
    }

    /**
     * return the owning device
     */
    public static int fm_engine_base_opll_registers_intf(int this_) {
        return ld32(this_ + fm_engine_base_opll_registers.m_intf);
    }

    /**
     * simple getters for debugging
     */
    public static int fm_engine_base_opll_registers_debug_channel(int this_, int index) {
        return Memory_std.unique_ptr_fm_channel_opll_registers_get(this_ + fm_engine_base_opll_registers.m_channel + index * unique_ptr_fm_channel_opll_registers.SIZEOF);
    }

    public static int fm_engine_base_opll_registers_debug_operator_unsigned_int_const(int this_, int index) {
        return Memory_std.unique_ptr_fm_operator_opll_registers_get(this_ + fm_engine_base_opll_registers.m_operator + index * unique_ptr_fm_operator_opll_registers.SIZEOF);
    }

    public static void fm_engine_base_opll_registers_dfm_engine_base(int this_) {
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 1 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 2 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 3 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 4 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 5 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 6 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 7 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 8 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 9 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 10 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 11 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 12 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 13 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 14 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 15 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 16 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_operator + 17 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 1 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 2 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 3 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 4 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 5 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 6 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 7 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_dunique_ptr(this_ + fm_engine_base_opll_registers.m_channel + 8 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Ymfm_h.ymfm_engine_callbacks_dymfm_engine_callbacks(this_);
    }
}
