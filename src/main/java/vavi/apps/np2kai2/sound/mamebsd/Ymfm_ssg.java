// ported from np2kai: sound/mamebsd/ymfm_ssg.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.ssg_engine;
import vavi.apps.np2kai2.struct.ssg_registers;
import vavi.apps.np2kai2.struct.ymfm_output_3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_ssg.cpp
 */
@SuppressWarnings("unused")
public final class Ymfm_ssg {

    private Ymfm_ssg() {}

    public static final int output_s_amplitudes = alloc(64, 4);

    /** initial values of the static data */
    public static void init_() {
        init16(output_s_amplitudes,
                0, 32, 78, 141, 178, 222, 262, 306, 369, 441, 509, 585, 701, 836, 965, 1112,
                1334, 1595, 1853, 2146, 2576, 3081, 3576, 4135, 5000, 6006, 7023, 8155, 9963, 11976, 14132, 16382);
    }

    /**
     * SSG REGISTERS
     * reset - reset the register state
     */
    public static void ssg_registers_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + ssg_registers.m_regdata, ld32(Ymfm_ssg_h.ssg_registers_REGISTERS), st32a(fp + 0, 0));
        leave(fp + 16);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ssg_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_16(state, this_ + ssg_registers.m_regdata);
    }

    /**
     * SSG ENGINE
     * ssg_engine - constructor
     */
    public static void ssg_engine_ssg_engine(int this_, int intf) {
        st32(this_ + ssg_engine.m_intf, intf);
        init32(this_ + ssg_engine.m_tone_count, 0, 0, 0);
        init32(this_ + ssg_engine.m_tone_state, 0, 0, 0);
        st32(this_ + ssg_engine.m_envelope_count, 0);
        st32(this_ + ssg_engine.m_envelope_state, 0);
        st32(this_ + ssg_engine.m_noise_count, 0);
        st32(this_ + ssg_engine.m_noise_state, 1);
        Ymfm_ssg_h.ssg_registers_ssg_registers(this_ + ssg_engine.m_regs);
        st32(this_ + ssg_engine.m_override, 0);
    }

    public static int ssg_engine_ssg_engine_new(int this_, int intf) {
        ssg_engine_ssg_engine(this_, intf);
        return this_;
    }

    /**
     * reset - reset the engine state
     */
    public static void ssg_engine_reset(int this_) {
        int t1_ = 0;
        // defer to the override if present
        if (ld32(this_ + ssg_engine.m_override) != 0) {
            Fn.V_I(ld32(ld32(t1_ = ld32(this_ + ssg_engine.m_override)) + 4)).call(t1_);
            return;
        }
        // reset register state
        ssg_registers_reset(this_ + ssg_engine.m_regs);
        // reset engine state
        for (int chan = 0; chan < 3; chan++) {
            st32(this_ + ssg_engine.m_tone_count + chan * 4, 0);
            st32(this_ + ssg_engine.m_tone_state + chan * 4, 0);
        }
        st32(this_ + ssg_engine.m_envelope_count, 0);
        st32(this_ + ssg_engine.m_envelope_state, 0);
        st32(this_ + ssg_engine.m_noise_count, 0);
        st32(this_ + ssg_engine.m_noise_state, 1);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ssg_engine_save_restore(int this_, int state) {
        // save register state
        ssg_registers_save_restore(this_ + ssg_engine.m_regs, state);
        // save engine state
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int_3(state, this_ + ssg_engine.m_tone_count);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int_3(state, this_ + ssg_engine.m_tone_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + ssg_engine.m_envelope_count);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + ssg_engine.m_envelope_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + ssg_engine.m_noise_count);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + ssg_engine.m_noise_state);
    }

    /**
     * clock - master clocking function
     */
    public static void ssg_engine_clock(int this_) {
        // clock tones; tone period units are clock/16 but since we run at clock/8
        // that works out for us to toggle the state (50% duty cycle) at twice the
        // programmed period
        for (int chan = 0; chan < 3; chan++) {
            st32(this_ + ssg_engine.m_tone_count + chan * 4, ld32(this_ + ssg_engine.m_tone_count + chan * 4) + 1);
            if (Integer.compareUnsigned(ld32(this_ + ssg_engine.m_tone_count + chan * 4), Ymfm_ssg_h.ssg_registers_ch_tone_period(this_ + ssg_engine.m_regs, chan)) >= 0) {
                st32(this_ + ssg_engine.m_tone_state + chan * 4, ld32(this_ + ssg_engine.m_tone_state + chan * 4) ^ 1);
                st32(this_ + ssg_engine.m_tone_count + chan * 4, 0);
            }
        }
        // clock noise; noise period units are clock/16 but since we run at clock/8,
        // our counter needs a right shift prior to compare; note that a period of 0
        // should produce an indentical result to a period of 1, so add a special
        // check against that case
        st32(this_ + ssg_engine.m_noise_count, ld32(this_ + ssg_engine.m_noise_count) + 1);
        if (Integer.compareUnsigned(ld32(this_ + ssg_engine.m_noise_count) >>> 1, Ymfm_ssg_h.ssg_registers_noise_period(this_ + ssg_engine.m_regs)) >= 0 && ld32(this_ + ssg_engine.m_noise_count) != 1) {
            st32(this_ + ssg_engine.m_noise_state, ld32(this_ + ssg_engine.m_noise_state) ^ (Ymfm_h.bitfield(ld32(this_ + ssg_engine.m_noise_state), 0, 1) ^ Ymfm_h.bitfield(ld32(this_ + ssg_engine.m_noise_state), 3, 1)) << 17);
            st32(this_ + ssg_engine.m_noise_state, ld32(this_ + ssg_engine.m_noise_state) >>> 1);
            st32(this_ + ssg_engine.m_noise_count, 0);
        }
        // clock envelope; envelope period units are clock/8 (manual says clock/256
        // but that's for all 32 steps)
        st32(this_ + ssg_engine.m_envelope_count, ld32(this_ + ssg_engine.m_envelope_count) + 1);
        if (Integer.compareUnsigned(ld32(this_ + ssg_engine.m_envelope_count), Ymfm_ssg_h.ssg_registers_envelope_period(this_ + ssg_engine.m_regs)) >= 0) {
            st32(this_ + ssg_engine.m_envelope_state, ld32(this_ + ssg_engine.m_envelope_state) + 1);
            st32(this_ + ssg_engine.m_envelope_count, 0);
        }
    }

    /**
     * output - output the current state
     */
    public static void ssg_engine_output(int this_, int output) {
        // volume to amplitude table, taken from MAME's implementation but biased
        // so that 0 == 0
        // compute the envelope volume
        int envelope_volume = 0;
        if ((Ymfm_ssg_h.ssg_registers_envelope_hold(this_ + ssg_engine.m_regs) | Ymfm_ssg_h.ssg_registers_envelope_continue(this_ + ssg_engine.m_regs) ^ 1) != 0 && Integer.compareUnsigned(ld32(this_ + ssg_engine.m_envelope_state), 32) >= 0) {
            st32(this_ + ssg_engine.m_envelope_state, 32);
            envelope_volume = ((Ymfm_ssg_h.ssg_registers_envelope_attack(this_ + ssg_engine.m_regs) ^ Ymfm_ssg_h.ssg_registers_envelope_alternate(this_ + ssg_engine.m_regs)) & Ymfm_ssg_h.ssg_registers_envelope_continue(this_ + ssg_engine.m_regs)) != 0 ? 31 : 0;
        } else {
            int attack = Ymfm_ssg_h.ssg_registers_envelope_attack(this_ + ssg_engine.m_regs);
            if (Ymfm_ssg_h.ssg_registers_envelope_alternate(this_ + ssg_engine.m_regs) != 0) {
                attack ^= Ymfm_h.bitfield(ld32(this_ + ssg_engine.m_envelope_state), 5, 1);
            }
            envelope_volume = ld32(this_ + ssg_engine.m_envelope_state) & 31 ^ (attack != 0 ? 0 : 31);
        }
        // iterate over channels
        for (int chan = 0; chan < 3; chan++) {
            // noise depends on the noise state, which is the LSB of m_noise_state
            int noise_on = Ymfm_ssg_h.ssg_registers_ch_noise_enable_n(this_ + ssg_engine.m_regs, chan) | ld32(this_ + ssg_engine.m_noise_state);
            // tone depends on the current tone state
            int tone_on = Ymfm_ssg_h.ssg_registers_ch_tone_enable_n(this_ + ssg_engine.m_regs, chan) | ld32(this_ + ssg_engine.m_tone_state + chan * 4);
            // if neither tone nor noise enabled, return 0
            int volume = 0;
            if ((noise_on & tone_on) == 0) {
                volume = 0;
            } else if (Ymfm_ssg_h.ssg_registers_ch_envelope_enable(this_ + ssg_engine.m_regs, chan) != 0) {
                volume = envelope_volume;
            } else {
                volume = Ymfm_ssg_h.ssg_registers_ch_amplitude(this_ + ssg_engine.m_regs, chan) * 2;
                if (volume != 0) {
                    volume |= 1;
                }
            }
            // convert to amplitude
            st32(output + ymfm_output_3.data + chan * 4, lds16(output_s_amplitudes + volume * 2));
        }
    }

    /**
     * read - handle reads from the SSG registers
     */
    public static int ssg_engine_read(int this_, int regnum) {
        int t1_ = 0;
        int t2_ = 0;
        int t3_ = 0;
        // defer to the override if present
        if (ld32(this_ + ssg_engine.m_override) != 0) {
            return Fn.I_II(ld32(ld32(t1_ = ld32(this_ + ssg_engine.m_override)) + 8)).call(t1_, regnum);
        }
        // read from the I/O ports call the handlers if they are configured for input
        if (regnum == 0x0e && Ymfm_ssg_h.ssg_registers_io_a_out(this_ + ssg_engine.m_regs) == 0) {
            return Fn.I_III(ld32(ld32(t2_ = ld32(this_ + ssg_engine.m_intf)) + 28)).call(t2_, Ymfm_h.ACCESS_IO, 0);
        } else if (regnum == 0x0f && Ymfm_ssg_h.ssg_registers_io_b_out(this_ + ssg_engine.m_regs) == 0) {
            return Fn.I_III(ld32(ld32(t3_ = ld32(this_ + ssg_engine.m_intf)) + 28)).call(t3_, Ymfm_h.ACCESS_IO, 1);
        }
        // otherwise just return the register value
        return Ymfm_ssg_h.ssg_registers_read(this_ + ssg_engine.m_regs, regnum);
    }

    /**
     * write - handle writes to the SSG registers
     */
    public static void ssg_engine_write(int this_, int regnum, int data) {
        int t1_ = 0;
        int t2_ = 0;
        int t3_ = 0;
        // defer to the override if present
        if (ld32(this_ + ssg_engine.m_override) != 0) {
            Fn.V_III(ld32(ld32(t1_ = ld32(this_ + ssg_engine.m_override)) + 12)).call(t1_, regnum, data);
            return;
        }
        // store the raw value to the register array;
        // most writes are passive, consumed only when needed
        Ymfm_ssg_h.ssg_registers_write(this_ + ssg_engine.m_regs, regnum, data);
        // writes to the envelope shape register reset the state
        if (regnum == 0x0d) {
            st32(this_ + ssg_engine.m_envelope_state, 0);
        } else if (regnum == 0x0e && Ymfm_ssg_h.ssg_registers_io_a_out(this_ + ssg_engine.m_regs) != 0) {
            Fn.V_IIII(ld32(ld32(t2_ = ld32(this_ + ssg_engine.m_intf)) + 32)).call(t2_, Ymfm_h.ACCESS_IO, 0, data);
        } else if (regnum == 0x0f && Ymfm_ssg_h.ssg_registers_io_b_out(this_ + ssg_engine.m_regs) != 0) {
            Fn.V_IIII(ld32(ld32(t3_ = ld32(this_ + ssg_engine.m_intf)) + 32)).call(t3_, Ymfm_h.ACCESS_IO, 1, data);
        }
    }
}
