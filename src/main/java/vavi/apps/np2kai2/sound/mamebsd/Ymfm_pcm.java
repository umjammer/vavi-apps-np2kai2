// ported from np2kai: sound/mamebsd/ymfm_pcm.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.pcm_cache;
import vavi.apps.np2kai2.struct.pcm_channel;
import vavi.apps.np2kai2.struct.pcm_engine;
import vavi.apps.np2kai2.struct.pcm_registers;
import vavi.apps.np2kai2.struct.unique_ptr_pcm_channel;
import vavi.apps.np2kai2.struct.ymfm_output_4;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_pcm.cpp
 */
@SuppressWarnings("unused")
public final class Ymfm_pcm {

    private Ymfm_pcm() {}

    public static final int cache_channel_data_s_lfo_steps = alloc(8, 4);
    public static final int cache_channel_data_s_am_depth = alloc(8, 4);
    public static final int cache_channel_data_s_pm_depth = alloc(8, 4);

    static final int s_0 = cstr("KeyOn PCM-%02d: num=%3d oct=%2d fnum=%03X level=%02X%c ADSR=%X/%X/%X/%X SL=%X");
    static final int s_1 = cstr(" RC=%X");
    static final int s_2 = cstr(" %s");
    static final int s_3 = cstr("REV");
    static final int s_4 = cstr("DAMP");
    static final int s_5 = cstr(" VIB=%d");
    static final int s_6 = cstr(" AM=%d");
    static final int s_7 = cstr(" LFO=%d");
    static final int s_8 = cstr("%s");
    static final int s_9 = cstr("\n");

    /** initial values of the static data */
    public static void init_() {
        init8(cache_channel_data_s_lfo_steps, 1, 12, 19, 25, 31, 35, 37, 42);
        init8(cache_channel_data_s_am_depth, 0, 0x14, 0x20, 0x28, 0x30, 0x40, 0x50, 0x80);
        init8(cache_channel_data_s_pm_depth, 0, 2, 3, 4, 6, 12, 24, 48);
    }

    /**
     * PCM REGISTERS
     * reset - reset the register state
     */
    public static void pcm_registers_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + pcm_registers.m_regdata, ld32(Ymfm_pcm_h.pcm_registers_REGISTERS), st32a(fp + 0, 0));
        st8(this_ + pcm_registers.m_regdata + 0xf8, 0x1b);
        leave(fp + 16);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void pcm_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_256(state, this_ + pcm_registers.m_regdata);
    }

    /**
     * cache_channel_data - update the cache with
     * data from the registers
     */
    public static void pcm_registers_cache_channel_data(int this_, int choffs, int cache) {
        // compute step from octave and fnumber; the math here implies
        // a .18 fraction but .16 should be perfectly fine
        int octave = (byte) (Ymfm_pcm_h.pcm_registers_ch_octave(this_, choffs) << 4) >> 4;
        int fnum = Ymfm_pcm_h.pcm_registers_ch_fnumber(this_, choffs);
        st32(cache + pcm_cache.step, (0x400 | fnum) << octave + 7 >>> 2);
        // total level is computed as a .10 value for interpolation
        st32(cache + pcm_cache.total_level, Ymfm_pcm_h.pcm_registers_ch_total_level(this_, choffs) << 10);
        // compute panning values in terms of envelope attenuation
        int panpot = (byte) (Ymfm_pcm_h.pcm_registers_ch_panpot(this_, choffs) << 4) >> 4;
        if (panpot >= 0) {
            st32(cache + pcm_cache.pan_left, panpot == 7 ? 0x3ff : 0x20 * panpot);
            st32(cache + pcm_cache.pan_right, 0);
        } else if (panpot >= -7) {
            st32(cache + pcm_cache.pan_left, 0);
            st32(cache + pcm_cache.pan_right, panpot == -7 ? 0x3ff : -0x20 * panpot);
        } else {
            st32(cache + pcm_cache.pan_left, ld32(st32a(cache + pcm_cache.pan_right, 0x3ff)));
        }
        // determine the LFO stepping value; this how much to add to a running
        // x.18 value for the LFO; steps were derived from frequencies in the
        // manual and come out very close with these values
        st8(cache + pcm_cache.lfo_step, ldu8(cache_channel_data_s_lfo_steps + Ymfm_pcm_h.pcm_registers_ch_lfo_speed(this_, choffs)));
        // AM LFO depth values, derived from the manual; note each has at most
        // 2 bits to make the "multiply" easy in hardware
        st8(cache + pcm_cache.am_depth, ldu8(cache_channel_data_s_am_depth + Ymfm_pcm_h.pcm_registers_ch_am_depth(this_, choffs)));
        // PM LFO depth values; these are converted from the manual's cents values
        // into f-numbers; the computations come out quite cleanly so pretty sure
        // these are correct
        st8(cache + pcm_cache.pm_depth, ldu8(cache_channel_data_s_pm_depth + Ymfm_pcm_h.pcm_registers_ch_vibrato(this_, choffs)));
        // 4-bit sustain level, but 15 means 31 so effectively 5 bits
        st32(cache + pcm_cache.eg_sustain, Ymfm_pcm_h.pcm_registers_ch_sustain_level(this_, choffs));
        st32(cache + pcm_cache.eg_sustain, ld32(cache + pcm_cache.eg_sustain) | ld32(cache + pcm_cache.eg_sustain) + 1 & 0x10);
        st32(cache + pcm_cache.eg_sustain, ld32(cache + pcm_cache.eg_sustain) << 5);
        // compute the key scaling correction factor; 15 means don't do any correction
        int correction = Ymfm_pcm_h.pcm_registers_ch_rate_correction(this_, choffs);
        if (correction == 15) {
            correction = 0;
        } else {
            correction = (octave + correction) * 2 + Ymfm_h.bitfield(fnum, 9, 1);
        }
        // compute the envelope generator rates
        st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_ATTACK, pcm_registers_effective_rate(this_, Ymfm_pcm_h.pcm_registers_ch_attack_rate(this_, choffs), correction) & 0xff);
        st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_DECAY, pcm_registers_effective_rate(this_, Ymfm_pcm_h.pcm_registers_ch_decay_rate(this_, choffs), correction) & 0xff);
        st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_SUSTAIN, pcm_registers_effective_rate(this_, Ymfm_pcm_h.pcm_registers_ch_sustain_rate(this_, choffs), correction) & 0xff);
        st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_RELEASE, pcm_registers_effective_rate(this_, Ymfm_pcm_h.pcm_registers_ch_release_rate(this_, choffs), correction) & 0xff);
        st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_REVERB, 5);
        // if damping is on, override some things; essentially decay at a hardcoded
        // rate of 48 until -12db (0x80), then at maximum rate for the rest
        if (Ymfm_pcm_h.pcm_registers_ch_damp(this_, choffs) != 0) {
            st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_DECAY, 48);
            st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_SUSTAIN, 63);
            st8(cache + pcm_cache.eg_rate + Ymfm_h.EG_RELEASE, 63);
            st32(cache + pcm_cache.eg_sustain, 0x80);
        }
    }

    /**
     * effective_rate - return the effective rate,
     * clamping and applying corrections as needed
     */
    public static int pcm_registers_effective_rate(int this_, int raw, int correction) {
        // raw rates of 0 and 15 just pin to min/max
        if (raw == 0) {
            return 0;
        }
        if (raw == 15) {
            return 63;
        }
        // otherwise add the correction and clamp to range
        return Ymfm_h.clamp(raw * 4 + correction, 0, 63);
    }

    /**
     * PCM CHANNEL
     * pcm_channel - constructor
     */
    public static void pcm_channel_pcm_channel(int this_, int owner, int choffs) {
        st32(this_ + pcm_channel.m_choffs, choffs);
        st32(this_ + pcm_channel.m_baseaddr, 0);
        st32(this_ + pcm_channel.m_endpos, 0);
        st32(this_ + pcm_channel.m_looppos, 0);
        st32(this_ + pcm_channel.m_curpos, 0);
        st32(this_ + pcm_channel.m_nextpos, 0);
        st32(this_ + pcm_channel.m_lfo_counter, 0);
        st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_RELEASE);
        st16(this_ + pcm_channel.m_env_attenuation, 0x3ff);
        st32(this_ + pcm_channel.m_total_level, 0x7f << 10);
        st8(this_ + pcm_channel.m_format, 0);
        st8(this_ + pcm_channel.m_key_state, 0);
        Ymfm_pcm_h.pcm_cache_pcm_cache(this_ + pcm_channel.m_cache);
        st32(this_ + pcm_channel.m_regs, Ymfm_pcm_h.pcm_engine_regs(owner));
        st32(this_ + pcm_channel.m_owner, owner);
    }

    public static int pcm_channel_pcm_channel_new(int this_, int owner, int choffs) {
        pcm_channel_pcm_channel(this_, owner, choffs);
        return this_;
    }

    /**
     * reset - reset the channel state
     */
    public static void pcm_channel_reset(int this_) {
        st32(this_ + pcm_channel.m_baseaddr, 0);
        st32(this_ + pcm_channel.m_endpos, 0);
        st32(this_ + pcm_channel.m_looppos, 0);
        st32(this_ + pcm_channel.m_curpos, 0);
        st32(this_ + pcm_channel.m_nextpos, 0);
        st32(this_ + pcm_channel.m_lfo_counter, 0);
        st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_RELEASE);
        st16(this_ + pcm_channel.m_env_attenuation, 0x3ff);
        st32(this_ + pcm_channel.m_total_level, 0x7f << 10);
        st8(this_ + pcm_channel.m_format, 0);
        st8(this_ + pcm_channel.m_key_state, 0);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void pcm_channel_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_baseaddr);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_endpos);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_looppos);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_curpos);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_nextpos);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_lfo_counter);
        Ymfm_h.ymfm_saved_state_save_restore_envelope_state(state, this_ + pcm_channel.m_eg_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + pcm_channel.m_env_attenuation);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_channel.m_total_level);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + pcm_channel.m_format);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + pcm_channel.m_key_state);
    }

    /**
     * prepare - prepare for clocking
     */
    public static int pcm_channel_prepare(int this_) {
        // cache the data
        pcm_registers_cache_channel_data(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs), this_ + pcm_channel.m_cache);
        // clock the key state
        if ((ldu8(this_ + pcm_channel.m_key_state) & Ymfm_pcm_h.pcm_channel_KEY_PENDING) != 0) {
            int oldstate = ldu8(this_ + pcm_channel.m_key_state);
            st8(this_ + pcm_channel.m_key_state, ldu8(this_ + pcm_channel.m_key_state) >> 1 & Ymfm_pcm_h.pcm_channel_KEY_ON);
            if (((oldstate ^ ldu8(this_ + pcm_channel.m_key_state)) & Ymfm_pcm_h.pcm_channel_KEY_ON) != 0) {
                if ((ldu8(this_ + pcm_channel.m_key_state) & Ymfm_pcm_h.pcm_channel_KEY_ON) != 0) {
                    pcm_channel_start_attack(this_);
                } else {
                    pcm_channel_start_release(this_);
                }
            }
        }
        // set the total level directly if not interpolating
        if (Ymfm_pcm_h.pcm_registers_ch_level_direct(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
            st32(this_ + pcm_channel.m_total_level, ld32(this_ + pcm_channel.m_cache + pcm_cache.total_level));
        }
        // we're active until we're quiet after the release
        return Integer.compareUnsigned(ld32(this_ + pcm_channel.m_eg_state), Ymfm_h.EG_RELEASE) < 0 || Integer.compareUnsigned(ldu16(this_ + pcm_channel.m_env_attenuation), Ymfm_pcm_h.pcm_channel_EG_QUIET) < 0 ? 1 : 0;
    }

    /**
     * clock - master clocking function
     */
    public static void pcm_channel_clock(int this_, int env_counter) {
        final int fp = enter(16);
        // clock the LFO, which is an x.18 value incremented based on the
        // LFO speed value
        st32(this_ + pcm_channel.m_lfo_counter, ld32(this_ + pcm_channel.m_lfo_counter) + ldu8(this_ + pcm_channel.m_cache + pcm_cache.lfo_step));
        // clock the envelope
        pcm_channel_clock_envelope(this_, env_counter);
        // determine the step after applying vibrato
        int step = ld32(this_ + pcm_channel.m_cache + pcm_cache.step);
        if (ldu8(this_ + pcm_channel.m_cache + pcm_cache.pm_depth) != 0) {
            // shift the LFO by 1/4 cycle for PM so that it starts at 0
            int lfo_shifted = ld32(this_ + pcm_channel.m_lfo_counter) + (1 << 16);
            int lfo_value = Ymfm_h.bitfield(lfo_shifted, 10, 7);
            if (Ymfm_h.bitfield(lfo_shifted, 17, 1) != 0) {
                lfo_value ^= 0x7f;
            }
            lfo_value -= 0x40;
            step += lfo_value * ldu8(this_ + pcm_channel.m_cache + pcm_cache.pm_depth) >> 7;
        }
        // advance the sample step and loop as needed
        st32(this_ + pcm_channel.m_curpos, ld32(this_ + pcm_channel.m_nextpos));
        st32(this_ + pcm_channel.m_nextpos, ld32(this_ + pcm_channel.m_curpos) + step);
        if (Integer.compareUnsigned(ld32(this_ + pcm_channel.m_nextpos), ld32(this_ + pcm_channel.m_endpos)) >= 0) {
            st32(this_ + pcm_channel.m_nextpos, ld32(this_ + pcm_channel.m_nextpos) + (ld32(this_ + pcm_channel.m_looppos) - ld32(this_ + pcm_channel.m_endpos)));
        }
        // interpolate total level if needed
        if (ld32(this_ + pcm_channel.m_total_level) != ld32(this_ + pcm_channel.m_cache + pcm_cache.total_level)) {
            // max->min volume takes 156.4ms, or pretty close to 19/1024 per 44.1kHz sample
            // min->max volume is half that, so advance by 38/1024 per sample
            if (Integer.compareUnsigned(ld32(this_ + pcm_channel.m_total_level), ld32(this_ + pcm_channel.m_cache + pcm_cache.total_level)) < 0) {
                st32(this_ + pcm_channel.m_total_level, ld32(Algorithm_std.min_int(st32a(fp + 0, ld32(this_ + pcm_channel.m_total_level) + 19), st32a(fp + 4, ld32(this_ + pcm_channel.m_cache + pcm_cache.total_level)))));
            } else {
                st32(this_ + pcm_channel.m_total_level, ld32(Algorithm_std.max_int(st32a(fp + 8, ld32(this_ + pcm_channel.m_total_level) - 38), st32a(fp + 12, ld32(this_ + pcm_channel.m_cache + pcm_cache.total_level)))));
            }
        }
        leave(fp + 16);
    }

    /**
     * output - return the computed output value, with
     * panning applied
     */
    public static void pcm_channel_output(int this_, int output) {
        final int fp = enter(16);
        // early out if the envelope is effectively off
        int envelope = ldu16(this_ + pcm_channel.m_env_attenuation);
        if (Integer.compareUnsigned(envelope, Ymfm_pcm_h.pcm_channel_EG_QUIET) > 0) {
            leave(fp + 16);
            return;
        }
        // add in LFO AM modulation
        if (ldu8(this_ + pcm_channel.m_cache + pcm_cache.am_depth) != 0) {
            int lfo_value = Ymfm_h.bitfield(ld32(this_ + pcm_channel.m_lfo_counter), 10, 7);
            if (Ymfm_h.bitfield(ld32(this_ + pcm_channel.m_lfo_counter), 17, 1) != 0) {
                lfo_value ^= 0x7f;
            }
            envelope += lfo_value * ldu8(this_ + pcm_channel.m_cache + pcm_cache.am_depth) >>> 7;
        }
        // add in the current interpolated total level value, which is a .10
        // value shifted left by 2
        envelope += ld32(this_ + pcm_channel.m_total_level) >>> 8;
        // add in panning effect and clamp
        int lenv = ld32(Algorithm_std.min_unsigned_int(st32a(fp + 0, envelope + ld32(this_ + pcm_channel.m_cache + pcm_cache.pan_left)), st32a(fp + 4, 0x3ff)));
        int renv = ld32(Algorithm_std.min_unsigned_int(st32a(fp + 8, envelope + ld32(this_ + pcm_channel.m_cache + pcm_cache.pan_right)), st32a(fp + 12, 0x3ff)));
        // convert to volume as a .11 fraction
        int lvol = Ymfm_fm_ipp.attenuation_to_volume(lenv << 2);
        int rvol = Ymfm_fm_ipp.attenuation_to_volume(renv << 2);
        // fetch current sample and add
        int sample = pcm_channel_fetch_sample(this_);
        int outnum = Ymfm_pcm_h.pcm_registers_ch_output_channel(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) * 2;
        st32(output + ymfm_output_4.data + (outnum + 0) * 4, ld32(output + ymfm_output_4.data + (outnum + 0) * 4) + (lvol * sample >> 15));
        st32(output + ymfm_output_4.data + (outnum + 1) * 4, ld32(output + ymfm_output_4.data + (outnum + 1) * 4) + (rvol * sample >> 15));
        leave(fp + 16);
    }

    /**
     * keyonoff - signal key on/off
     */
    public static void pcm_channel_keyonoff(int this_, int on) {
        final int fp = enter(64);
        // mark the key state as pending
        st8(this_ + pcm_channel.m_key_state, ldu8(this_ + pcm_channel.m_key_state) | (Ymfm_pcm_h.pcm_channel_KEY_PENDING | (on != 0 ? Ymfm_pcm_h.pcm_channel_KEY_PENDING_ON : 0)));
        // don't log masked channels
        if ((ldu8(this_ + pcm_channel.m_key_state) & (Ymfm_pcm_h.pcm_channel_KEY_PENDING_ON | Ymfm_pcm_h.pcm_channel_KEY_ON)) == Ymfm_pcm_h.pcm_channel_KEY_PENDING_ON && (Ymfm_h.debug_GLOBAL_PCM_CHANNEL_MASK >>> ld32(this_ + pcm_channel.m_choffs) & 1) != 0) {
            Ymfm_h.debug_log_keyon_char_const_78_unsigned_int_const_unsigned_int_int_unsigned_int_unsigned_int_char_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(s_0, this_ + pcm_channel.m_choffs, st32a(fp + 0, Ymfm_pcm_h.pcm_registers_ch_wave_table_num(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), st32a(fp + 4, (byte) (Ymfm_pcm_h.pcm_registers_ch_octave(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) << 4) >> 4), st32a(fp + 8, Ymfm_pcm_h.pcm_registers_ch_fnumber(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), st32a(fp + 12, Ymfm_pcm_h.pcm_registers_ch_total_level(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), Ymfm_pcm_h.pcm_registers_ch_level_direct(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0 ? st8a(fp + 16, '!') : st8a(fp + 20, '/'), st32a(fp + 24, Ymfm_pcm_h.pcm_registers_ch_attack_rate(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), st32a(fp + 28, Ymfm_pcm_h.pcm_registers_ch_decay_rate(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), st32a(fp + 32, Ymfm_pcm_h.pcm_registers_ch_sustain_rate(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), st32a(fp + 36, Ymfm_pcm_h.pcm_registers_ch_release_rate(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))), st32a(fp + 40, Ymfm_pcm_h.pcm_registers_ch_sustain_level(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))));
            if (Ymfm_pcm_h.pcm_registers_ch_rate_correction(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 15) {
                Ymfm_h.debug_log_keyon_char_const_7_unsigned_int(s_1, st32a(fp + 44, Ymfm_pcm_h.pcm_registers_ch_rate_correction(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))));
            }
            if (Ymfm_pcm_h.pcm_registers_ch_pseudo_reverb(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
                Ymfm_h.debug_log_keyon_char_const_4_char_const_4(s_2, s_3);
            }
            if (Ymfm_pcm_h.pcm_registers_ch_damp(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
                Ymfm_h.debug_log_keyon_char_const_4_char_const_5(s_2, s_4);
            }
            if (Ymfm_pcm_h.pcm_registers_ch_vibrato(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0 || Ymfm_pcm_h.pcm_registers_ch_am_depth(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
                if (Ymfm_pcm_h.pcm_registers_ch_vibrato(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_8_unsigned_int(s_5, st32a(fp + 48, Ymfm_pcm_h.pcm_registers_ch_vibrato(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))));
                }
                if (Ymfm_pcm_h.pcm_registers_ch_am_depth(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_7_unsigned_int(s_6, st32a(fp + 52, Ymfm_pcm_h.pcm_registers_ch_am_depth(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))));
                }
                Ymfm_h.debug_log_keyon_char_const_8_unsigned_int(s_7, st32a(fp + 56, Ymfm_pcm_h.pcm_registers_ch_lfo_speed(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs))));
            }
            Ymfm_h.debug_log_keyon_char_const_3_char_const_2(s_8, s_9);
        }
        leave(fp + 64);
    }

    /**
     * load_wavetable - load a wavetable by fetching
     * its data from external memory
     */
    public static void pcm_channel_load_wavetable(int this_) {
        // determine the address of the wave table header
        int wavnum = Ymfm_pcm_h.pcm_registers_ch_wave_table_num(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs));
        int wavheader = 12 * wavnum;
        // above 384 it may be in a different bank
        if (Integer.compareUnsigned(wavnum, 384) >= 0) {
            int bank = Ymfm_pcm_h.pcm_registers_wave_table_header(ld32(this_ + pcm_channel.m_regs));
            if (bank != 0) {
                wavheader = 512 * 1024 * bank + (wavnum - 384) * 12;
            }
        }
        // fetch the 22-bit base address and 2-bit format
        int byte_ = pcm_channel_read_pcm(this_, wavheader + 0);
        st8(this_ + pcm_channel.m_format, Ymfm_h.bitfield(byte_, 6, 2) & 0xff);
        st32(this_ + pcm_channel.m_baseaddr, Ymfm_h.bitfield(byte_, 0, 6) << 16);
        st32(this_ + pcm_channel.m_baseaddr, ld32(this_ + pcm_channel.m_baseaddr) | pcm_channel_read_pcm(this_, wavheader + 1) << 8);
        st32(this_ + pcm_channel.m_baseaddr, ld32(this_ + pcm_channel.m_baseaddr) | pcm_channel_read_pcm(this_, wavheader + 2) << 0);
        // fetch the 16-bit loop position
        st32(this_ + pcm_channel.m_looppos, pcm_channel_read_pcm(this_, wavheader + 3) << 8);
        st32(this_ + pcm_channel.m_looppos, ld32(this_ + pcm_channel.m_looppos) | pcm_channel_read_pcm(this_, wavheader + 4));
        st32(this_ + pcm_channel.m_looppos, ld32(this_ + pcm_channel.m_looppos) << 16);
        // fetch the 16-bit end position, which is stored as a negative value
        // for some reason that is unclear
        st32(this_ + pcm_channel.m_endpos, pcm_channel_read_pcm(this_, wavheader + 5) << 8);
        st32(this_ + pcm_channel.m_endpos, ld32(this_ + pcm_channel.m_endpos) | pcm_channel_read_pcm(this_, wavheader + 6));
        st32(this_ + pcm_channel.m_endpos, -ld32(this_ + pcm_channel.m_endpos) << 16);
        // remaining data values set registers
        pcm_engine_write(ld32(this_ + pcm_channel.m_owner), 0x80 + ld32(this_ + pcm_channel.m_choffs), pcm_channel_read_pcm(this_, wavheader + 7));
        pcm_engine_write(ld32(this_ + pcm_channel.m_owner), 0x98 + ld32(this_ + pcm_channel.m_choffs), pcm_channel_read_pcm(this_, wavheader + 8));
        pcm_engine_write(ld32(this_ + pcm_channel.m_owner), 0xb0 + ld32(this_ + pcm_channel.m_choffs), pcm_channel_read_pcm(this_, wavheader + 9));
        pcm_engine_write(ld32(this_ + pcm_channel.m_owner), 0xc8 + ld32(this_ + pcm_channel.m_choffs), pcm_channel_read_pcm(this_, wavheader + 10));
        pcm_engine_write(ld32(this_ + pcm_channel.m_owner), 0xe0 + ld32(this_ + pcm_channel.m_choffs), pcm_channel_read_pcm(this_, wavheader + 11));
        // reset the envelope so we don't continue playing mid-sample from previous key ons
        st16(this_ + pcm_channel.m_env_attenuation, 0x3ff);
    }

    /**
     * read_pcm - read a byte from the external PCM
     * memory interface
     */
    public static int pcm_channel_read_pcm(int this_, int address) {
        int t1_ = 0;
        return Fn.I_III(ld32(ld32(t1_ = Ymfm_pcm_h.pcm_engine_intf(ld32(this_ + pcm_channel.m_owner))) + 28)).call(t1_, Ymfm_h.ACCESS_PCM, address);
    }

    /**
     * start_attack - start the attack phase
     */
    public static void pcm_channel_start_attack(int this_) {
        // don't change anything if already in attack state
        if (ld32(this_ + pcm_channel.m_eg_state) == Ymfm_h.EG_ATTACK) {
            return;
        }
        st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_ATTACK);
        // reset the LFO if requested
        if (Ymfm_pcm_h.pcm_registers_ch_lfo_reset(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
            st32(this_ + pcm_channel.m_lfo_counter, 0);
        }
        // if the attack rate == 63 then immediately go to max attenuation
        if (ldu8(this_ + pcm_channel.m_cache + pcm_cache.eg_rate + Ymfm_h.EG_ATTACK) == 63) {
            st16(this_ + pcm_channel.m_env_attenuation, 0);
        }
        // reset the positions
        st32(this_ + pcm_channel.m_curpos, ld32(st32a(this_ + pcm_channel.m_nextpos, 0)));
    }

    /**
     * start_release - start the release phase
     */
    public static void pcm_channel_start_release(int this_) {
        // don't change anything if already in release or reverb state
        if (Integer.compareUnsigned(ld32(this_ + pcm_channel.m_eg_state), Ymfm_h.EG_RELEASE) >= 0) {
            return;
        }
        st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_RELEASE);
    }

    /**
     * clock_envelope - clock the envelope generator
     */
    public static void pcm_channel_clock_envelope(int this_, int env_counter) {
        // handle attack->decay transitions
        if (ld32(this_ + pcm_channel.m_eg_state) == Ymfm_h.EG_ATTACK && ldu16(this_ + pcm_channel.m_env_attenuation) == 0) {
            st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_DECAY);
        }
        // handle decay->sustain transitions
        if (ld32(this_ + pcm_channel.m_eg_state) == Ymfm_h.EG_DECAY && Integer.compareUnsigned(ldu16(this_ + pcm_channel.m_env_attenuation), ld32(this_ + pcm_channel.m_cache + pcm_cache.eg_sustain)) >= 0) {
            st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_SUSTAIN);
        }
        // fetch the appropriate 6-bit rate value from the cache
        int rate = ldu8(this_ + pcm_channel.m_cache + pcm_cache.eg_rate + ld32(this_ + pcm_channel.m_eg_state));
        // compute the rate shift value; this is the shift needed to
        // apply to the env_counter such that it becomes a 5.11 fixed
        // point number
        int rate_shift = rate >>> 2;
        env_counter <<= rate_shift;
        // see if the fractional part is 0; if not, it's not time to clock
        if (Ymfm_h.bitfield(env_counter, 0, 11) != 0) {
            return;
        }
        // determine the increment based on the non-fractional part of env_counter
        int relevant_bits = Ymfm_h.bitfield(env_counter, Integer.compareUnsigned(rate_shift, 11) <= 0 ? 11 : rate_shift, 3);
        int increment = Ymfm_fm_ipp.attenuation_increment(rate, relevant_bits);
        // attack is the only one that increases
        if (ld32(this_ + pcm_channel.m_eg_state) == Ymfm_h.EG_ATTACK) {
            st16(this_ + pcm_channel.m_env_attenuation, ldu16(this_ + pcm_channel.m_env_attenuation) + (~ldu16(this_ + pcm_channel.m_env_attenuation) * increment >>> 4) & 0xffff);
        } else {
            // apply the increment
            st16(this_ + pcm_channel.m_env_attenuation, ldu16(this_ + pcm_channel.m_env_attenuation) + increment & 0xffff);
            // clamp the final attenuation
            if (ldu16(this_ + pcm_channel.m_env_attenuation) >= 0x400) {
                st16(this_ + pcm_channel.m_env_attenuation, 0x3ff);
            }
            // transition to reverb at -18dB if enabled
            if (ldu16(this_ + pcm_channel.m_env_attenuation) >= 0xc0 && Integer.compareUnsigned(ld32(this_ + pcm_channel.m_eg_state), Ymfm_h.EG_REVERB) < 0 && Ymfm_pcm_h.pcm_registers_ch_pseudo_reverb(ld32(this_ + pcm_channel.m_regs), ld32(this_ + pcm_channel.m_choffs)) != 0) {
                st32(this_ + pcm_channel.m_eg_state, Ymfm_h.EG_REVERB);
            }
        }
    }

    /**
     * fetch_sample - fetch a sample at the current
     * position
     */
    public static int pcm_channel_fetch_sample(int this_) {
        int addr = ld32(this_ + pcm_channel.m_baseaddr);
        int pos = ld32(this_ + pcm_channel.m_curpos) >>> 16;
        // 8-bit PCM: shift up by 8
        if (ldu8(this_ + pcm_channel.m_format) == 0) {
            return (short) (pcm_channel_read_pcm(this_, addr + pos) << 8);
        }
        // 16-bit PCM: assemble from 2 halves
        if (ldu8(this_ + pcm_channel.m_format) == 2) {
            addr += pos * 2;
            return (short) (pcm_channel_read_pcm(this_, addr) << 8 | pcm_channel_read_pcm(this_, addr + 1));
        }
        // 12-bit PCM: assemble out of half of 3 bytes
        addr += Integer.divideUnsigned(pos, 2) * 3;
        if ((pos & 1) == 0) {
            return (short) (pcm_channel_read_pcm(this_, addr + 0) << 8 | pcm_channel_read_pcm(this_, addr + 1) << 4 & 0xf0);
        } else {
            return (short) (pcm_channel_read_pcm(this_, addr + 2) << 8 | pcm_channel_read_pcm(this_, addr + 1) << 0 & 0xf0);
        }
    }

    /**
     * PCM ENGINE
     * pcm_engine - constructor
     */
    public static void pcm_engine_pcm_engine(int this_, int intf) {
        final int fp = enter(16);
        st32(this_ + pcm_engine.m_intf, intf);
        st32(this_ + pcm_engine.m_env_counter, 0);
        st32(this_ + pcm_engine.m_modified_channels, Ymfm_pcm_h.pcm_engine_ALL_CHANNELS);
        st32(this_ + pcm_engine.m_active_channels, Ymfm_pcm_h.pcm_engine_ALL_CHANNELS);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 1 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 2 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 3 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 4 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 5 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 6 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 7 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 8 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 9 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 10 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 11 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 12 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 13 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 14 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 15 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 16 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 17 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 18 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 19 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 20 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 21 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 22 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_unique_ptr_2(this_ + pcm_engine.m_channel + 23 * unique_ptr_pcm_channel.SIZEOF);
        Ymfm_pcm_h.pcm_registers_pcm_registers(this_ + pcm_engine.m_regs);
        // create the channels
        {
            final int chnum_p = fp + 0;
            st32(chnum_p, 0);
            for (; ld32(chnum_p) < Ymfm_pcm_h.pcm_engine_CHANNELS; st32(chnum_p, ld32(chnum_p) + 1)) {
                Memory_std.unique_ptr_pcm_channel_op_assign(this_ + pcm_engine.m_channel + ld32(chnum_p) * unique_ptr_pcm_channel.SIZEOF, Memory_std.make_unique_pcm_channel_pcm_engine_int(this_, chnum_p, fp + 4));
            }
        }
        leave(fp + 16);
    }

    public static int pcm_engine_pcm_engine_new(int this_, int intf) {
        pcm_engine_pcm_engine(this_, intf);
        return this_;
    }

    /**
     * reset - reset the engine state
     */
    public static void pcm_engine_reset(int this_) {
        // reset register state
        pcm_registers_reset(this_ + pcm_engine.m_regs);
        // reset each channel
        {
            int __range1 = this_ + pcm_engine.m_channel;
            int __begin1 = __range1;
            int __end1 = __range1 + 24 * unique_ptr_pcm_channel.SIZEOF;
            for (; __begin1 != __end1; __begin1 += unique_ptr_pcm_channel.SIZEOF) {
                int chan = __begin1;
                pcm_channel_reset(Memory_std.unique_ptr_pcm_channel_op_arrow(chan));
            }
        }
    }

    /**
     * save_restore - save or restore the data
     */
    public static void pcm_engine_save_restore(int this_, int state) {
        // save our data
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + pcm_engine.m_env_counter);
        // save channel state
        for (int chnum = 0; chnum < Ymfm_pcm_h.pcm_engine_CHANNELS; chnum++) {
            pcm_channel_save_restore(Memory_std.unique_ptr_pcm_channel_op_arrow(this_ + pcm_engine.m_channel + chnum * unique_ptr_pcm_channel.SIZEOF), state);
        }
    }

    /**
     * clock - master clocking function
     */
    public static void pcm_engine_clock(int this_, int chanmask) {
        // if something was modified, prepare
        // also prepare every 4k samples to catch ending notes
        if (ld32(this_ + pcm_engine.m_modified_channels) != 0 || Integer.compareUnsigned(first(ld32(this_ + pcm_engine.m_prepare_count), st32(this_ + pcm_engine.m_prepare_count, ld32(this_ + pcm_engine.m_prepare_count) + 1)), 4096) >= 0) {
            // call each channel to prepare
            st32(this_ + pcm_engine.m_active_channels, 0);
            for (int chnum = 0; chnum < Ymfm_pcm_h.pcm_engine_CHANNELS; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (pcm_channel_prepare(Memory_std.unique_ptr_pcm_channel_op_arrow(this_ + pcm_engine.m_channel + chnum * unique_ptr_pcm_channel.SIZEOF)) != 0) {
                        st32(this_ + pcm_engine.m_active_channels, ld32(this_ + pcm_engine.m_active_channels) | 1 << chnum);
                    }
                }
            }
            // reset the modified channels and prepare count
            st32(this_ + pcm_engine.m_modified_channels, ld32(st32a(this_ + pcm_engine.m_prepare_count, 0)));
        }
        // increment the envelope counter; the envelope generator
        // only clocks every other sample in order to make the PCM
        // envelopes line up with the FM envelopes (after taking into
        // account the different FM sampling rate)
        st32(this_ + pcm_engine.m_env_counter, ld32(this_ + pcm_engine.m_env_counter) + 1);
        // now update the state of all the channels and operators
        for (int chnum = 0; chnum < Ymfm_pcm_h.pcm_engine_CHANNELS; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                pcm_channel_clock(Memory_std.unique_ptr_pcm_channel_op_arrow(this_ + pcm_engine.m_channel + chnum * unique_ptr_pcm_channel.SIZEOF), ld32(this_ + pcm_engine.m_env_counter) >>> 1);
            }
        }
    }

    /**
     * update - master update function
     */
    public static void pcm_engine_output(int this_, int output, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_PCM_CHANNEL_MASK;
        // compute the output of each channel
        for (int chnum = 0; chnum < Ymfm_pcm_h.pcm_engine_CHANNELS; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                pcm_channel_output(Memory_std.unique_ptr_pcm_channel_op_arrow(this_ + pcm_engine.m_channel + chnum * unique_ptr_pcm_channel.SIZEOF), output);
            }
        }
    }

    /**
     * read - handle reads from the PCM registers
     */
    public static int pcm_engine_read(int this_, int regnum) {
        int t1_ = 0;
        // handle reads from the data register
        if (regnum == 0x06 && Ymfm_pcm_h.pcm_registers_memory_access_mode(this_ + pcm_engine.m_regs) != 0) {
            return Fn.I_III(ld32(ld32(t1_ = ld32(this_ + pcm_engine.m_intf)) + 28)).call(t1_, Ymfm_h.ACCESS_PCM, Ymfm_pcm_h.pcm_registers_memory_address_autoinc(this_ + pcm_engine.m_regs));
        }
        return Ymfm_pcm_h.pcm_registers_read(this_ + pcm_engine.m_regs, regnum);
    }

    /**
     * write - handle writes to the PCM registers
     */
    public static void pcm_engine_write(int this_, int regnum, int data) {
        int t1_ = 0;
        // handle reads to the data register
        if (regnum == 0x06 && Ymfm_pcm_h.pcm_registers_memory_access_mode(this_ + pcm_engine.m_regs) != 0) {
            Fn.V_IIII(ld32(ld32(t1_ = ld32(this_ + pcm_engine.m_intf)) + 32)).call(t1_, Ymfm_h.ACCESS_PCM, Ymfm_pcm_h.pcm_registers_memory_address_autoinc(this_ + pcm_engine.m_regs), data);
            return;
        }
        // for now just mark all channels as modified
        st32(this_ + pcm_engine.m_modified_channels, Ymfm_pcm_h.pcm_engine_ALL_CHANNELS);
        // most writes are passive, consumed only when needed
        Ymfm_pcm_h.pcm_registers_write(this_ + pcm_engine.m_regs, regnum, data);
        // however, process keyons immediately
        if (Integer.compareUnsigned(regnum, 0x68) >= 0 && Integer.compareUnsigned(regnum, 0x7f) <= 0) {
            pcm_channel_keyonoff(Memory_std.unique_ptr_pcm_channel_op_arrow(this_ + pcm_engine.m_channel + (regnum - 0x68) * unique_ptr_pcm_channel.SIZEOF), Ymfm_h.bitfield(data, 7, 1) != 0 ? 1 : 0);
        } else if (Integer.compareUnsigned(regnum, 0x08) >= 0 && Integer.compareUnsigned(regnum, 0x1f) <= 0) {
            pcm_channel_load_wavetable(Memory_std.unique_ptr_pcm_channel_op_arrow(this_ + pcm_engine.m_channel + (regnum - 0x08) * unique_ptr_pcm_channel.SIZEOF));
        }
    }
}
