// ported from np2kai: sound/mamebsd/ymfm.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.cxx.Vector_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.ymfm_interface;
import vavi.apps.np2kai2.struct.ymfm_output_1;
import vavi.apps.np2kai2.struct.ymfm_output_2;
import vavi.apps.np2kai2.struct.ymfm_output_4;
import vavi.apps.np2kai2.struct.ymfm_output_6;
import vavi.apps.np2kai2.struct.ymfm_saved_state;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm.h
 */
@SuppressWarnings("unused")
public final class Ymfm_h {

    private Ymfm_h() {}

    public static final int EG_DEPRESS = 0;
    public static final int EG_ATTACK = 1;
    public static final int EG_DECAY = 2;
    public static final int EG_SUSTAIN = 3;
    public static final int EG_RELEASE = 4;
    public static final int EG_REVERB = 5;
    public static final int EG_STATES = 6;
    public static final int ACCESS_IO = 0;
    public static final int ACCESS_ADPCM_A = 1;
    public static final int ACCESS_ADPCM_B = 2;
    public static final int ACCESS_PCM = 3;
    public static final int ACCESS_CLASSES = 4;

    /**
     * masks to help isolate specific channels
     */
    public static final int debug_GLOBAL_FM_CHANNEL_MASK = 0xffffffff;
    public static final int debug_GLOBAL_ADPCM_A_CHANNEL_MASK = 0xffffffff;
    public static final int debug_GLOBAL_ADPCM_B_CHANNEL_MASK = 0xffffffff;
    public static final int debug_GLOBAL_PCM_CHANNEL_MASK = 0xffffffff;
    /**
     * types of logging
     */
    public static final int debug_LOG_FM_WRITES = 0;
    public static final int debug_LOG_KEYON_EVENTS = 0;
    public static final int debug_LOG_UNEXPECTED_READ_WRITES = 0;

    public static final int fp_ymfm_engine_callbacks_dymfm_engine_callbacks = fn((Fn.V_I) Ymfm_h::ymfm_engine_callbacks_dymfm_engine_callbacks);
    public static final int fp_ymfm_interface_dymfm_interface = fn((Fn.V_I) Ymfm_h::ymfm_interface_dymfm_interface);
    public static final int fp_ymfm_interface_ymfm_external_read = fn((Fn.I_III) Ymfm_h::ymfm_interface_ymfm_external_read);
    public static final int fp_ymfm_interface_ymfm_external_write = fn((Fn.V_IIII) Ymfm_h::ymfm_interface_ymfm_external_write);
    public static final int fp_ymfm_interface_ymfm_is_busy = fn((Fn.I_I) Ymfm_h::ymfm_interface_ymfm_is_busy);
    public static final int fp_ymfm_interface_ymfm_set_busy_end = fn((Fn.V_II) Ymfm_h::ymfm_interface_ymfm_set_busy_end);
    public static final int fp_ymfm_interface_ymfm_set_timer = fn((Fn.V_III) Ymfm_h::ymfm_interface_ymfm_set_timer);
    public static final int fp_ymfm_interface_ymfm_sync_check_interrupts = fn((Fn.V_I) Ymfm_h::ymfm_interface_ymfm_sync_check_interrupts);
    public static final int fp_ymfm_interface_ymfm_sync_mode_write = fn((Fn.V_II) Ymfm_h::ymfm_interface_ymfm_sync_mode_write);
    public static final int fp_ymfm_interface_ymfm_update_irq = fn((Fn.V_II) Ymfm_h::ymfm_interface_ymfm_update_irq);

    /**
     * GLOBAL HELPERS
     * bitfield - extract a bitfield from the given
     * value, starting at bit 'start' for a length of
     * 'length' bits
     */
    public static int bitfield(int value, int start, int length) {
        return value >>> start & (1 << length) - 1;
    }

    /**
     * clamp - clamp between the minimum and maximum
     * values provided
     */
    public static int clamp(int value, int minval, int maxval) {
        if (value < minval) {
            return minval;
        }
        if (value > maxval) {
            return maxval;
        }
        return value;
    }

    public static int count_leading_zeros(int value) {
        if (value == 0) {
            return 32;
        }
        return Integer.numberOfLeadingZeros(value);
    }

    /**
     * Many of the Yamaha FM chips emit a floating-point value, which is sent to
     * a DAC for processing. The exact format of this floating-point value is
     * documented below. This description only makes sense if the "internal"
     * format treats sign as 1=positive and 0=negative, so the helpers below
     * presume that.
     * Internal OPx data      16-bit signed data     Exp Sign Mantissa
     * 1 1xxxxxxxx------  ->  0 1xxxxxxxx------  ->  111   1  1xxxxxxx
     * 1 01xxxxxxxx-----  ->  0 01xxxxxxxx-----  ->  110   1  1xxxxxxx
     * 1 001xxxxxxxx----  ->  0 001xxxxxxxx----  ->  101   1  1xxxxxxx
     * 1 0001xxxxxxxx---  ->  0 0001xxxxxxxx---  ->  100   1  1xxxxxxx
     * 1 00001xxxxxxxx--  ->  0 00001xxxxxxxx--  ->  011   1  1xxxxxxx
     * 1 000001xxxxxxxx-  ->  0 000001xxxxxxxx-  ->  010   1  1xxxxxxx
     * 1 000000xxxxxxxxx  ->  0 000000xxxxxxxxx  ->  001   1  xxxxxxxx
     * 0 111111xxxxxxxxx  ->  1 111111xxxxxxxxx  ->  001   0  xxxxxxxx
     * 0 111110xxxxxxxx-  ->  1 111110xxxxxxxx-  ->  010   0  0xxxxxxx
     * 0 11110xxxxxxxx--  ->  1 11110xxxxxxxx--  ->  011   0  0xxxxxxx
     * 0 1110xxxxxxxx---  ->  1 1110xxxxxxxx---  ->  100   0  0xxxxxxx
     * 0 110xxxxxxxx----  ->  1 110xxxxxxxx----  ->  101   0  0xxxxxxx
     * 0 10xxxxxxxx-----  ->  1 10xxxxxxxx-----  ->  110   0  0xxxxxxx
     * 0 0xxxxxxxx------  ->  1 0xxxxxxxx------  ->  111   0  0xxxxxxx
     * encode_fp - given a 32-bit signed input value
     * convert it to a signed 3.10 floating-point
     * value
     */
    public static int encode_fp(int value) {
        final int fp = enter(16);
        // handle overflows first
        if (value < -32768) {
            return leave(fp + 16, 7 << 10 | 0x000);
        }
        if (value > 32767) {
            return leave(fp + 16, 7 << 10 | 0x3ff);
        }
        // we need to count the number of leading sign bits after the sign
        // we can use count_leading_zeros if we invert negative values
        int scanvalue = value ^ value >> 31;
        // exponent is related to the number of leading bits starting from bit 14
        final int exponent_p = fp + 0;
        st32(exponent_p, 7 - count_leading_zeros(scanvalue << 17));
        // smallest exponent value allowed is 1
        st32(exponent_p, ld32(Algorithm_std.max_int(exponent_p, st32a(fp + 4, 1))));
        // mantissa
        int mantissa = value >> ld32(exponent_p) - 1;
        // assemble into final form, inverting the sign
        return leave(fp + 16, (short) ((ld32(exponent_p) << 10 | mantissa & 0x3ff) ^ 0x200));
    }

    /**
     * decode_fp - given a 3.10 floating-point value,
     * convert it to a signed 16-bit value
     */
    public static int decode_fp(int value) {
        // invert the sign and the exponent
        value = (short) (value ^ 0x1e00);
        // shift mantissa up to 16 bits then apply inverted exponent
        return (short) ((short) (value << 6) >> bitfield(value, 10, 3));
    }

    /**
     * roundtrip_fp - compute the result of a round
     * trip through the encode/decode process above
     */
    public static int roundtrip_fp(int value) {
        final int fp = enter(16);
        // handle overflows first
        if (value < -32768) {
            leave(fp + 16);
            return -32768;
        }
        if (value > 32767) {
            leave(fp + 16);
            return 32767;
        }
        // we need to count the number of leading sign bits after the sign
        // we can use count_leading_zeros if we invert negative values
        int scanvalue = value ^ value >> 31;
        // exponent is related to the number of leading bits starting from bit 14
        final int exponent_p = fp + 0;
        st32(exponent_p, 7 - count_leading_zeros(scanvalue << 17));
        // smallest exponent value allowed is 1
        st32(exponent_p, ld32(Algorithm_std.max_int(exponent_p, st32a(fp + 4, 1))));
        // apply the shift back and forth to zero out bits that are lost
        st32(exponent_p, ld32(exponent_p) - 1);
        int mask = (1 << ld32(exponent_p)) - 1;
        return leave(fp + 16, (short) (value & ~mask));
    }

    public static void ymfm_output_4_ymfm_output(int this_) {
    }

    public static int ymfm_output_4_ymfm_output_new(int this_) {
        ymfm_output_4_ymfm_output(this_);
        return this_;
    }

    /**
     * construction
     */
    public static void ymfm_saved_state_ymfm_saved_state(int this_, int buffer, int saving) {
        st32(this_ + ymfm_saved_state.m_buffer, buffer);
        st32(this_ + ymfm_saved_state.m_offset, saving != 0 ? -1 : 0);
        if (saving != 0) {
            Vector_std.vector_unsigned_char_resize(buffer, 0);
        }
    }

    public static int ymfm_saved_state_ymfm_saved_state_new(int this_, int buffer, int saving) {
        ymfm_saved_state_ymfm_saved_state(this_, buffer, saving);
        return this_;
    }

    /**
     * are we saving or restoring?
     */
    public static int ymfm_saved_state_saving(int this_) {
        return ld32(this_ + ymfm_saved_state.m_offset) < 0 ? 1 : 0;
    }

    /**
     * save data to the buffer
     */
    public static void ymfm_saved_state_save_3(int this_, int data) {
        ymfm_saved_state_write(this_, ldu8(data) != 0 ? 1 : 0);
    }

    public static void ymfm_saved_state_save_2(int this_, int data) {
        ymfm_saved_state_write(this_, lds8(data) & 0xff);
    }

    public static void ymfm_saved_state_save_4(int this_, int data) {
        ymfm_saved_state_write(this_, ldu8(data));
    }

    public static void ymfm_saved_state_save_7(int this_, int data) {
        ymfm_saved_state_write(ymfm_saved_state_write(this_, lds16(data) & 0xff), lds16(data) >> 8 & 0xff);
    }

    public static void ymfm_saved_state_save_8(int this_, int data) {
        ymfm_saved_state_write(ymfm_saved_state_write(this_, ldu16(data) & 0xff), ldu16(data) >> 8);
    }

    public static void ymfm_saved_state_save_5(int this_, int data) {
        ymfm_saved_state_write(ymfm_saved_state_write(ymfm_saved_state_write(ymfm_saved_state_write(this_, ld32(data) & 0xff), ld32(data) >> 8 & 0xff), ld32(data) >> 16 & 0xff), ld32(data) >> 24 & 0xff);
    }

    public static void ymfm_saved_state_save_6(int this_, int data) {
        ymfm_saved_state_write(ymfm_saved_state_write(ymfm_saved_state_write(ymfm_saved_state_write(this_, ld32(data) & 0xff), ld32(data) >>> 8 & 0xff), ld32(data) >>> 16 & 0xff), ld32(data) >>> 24);
    }

    public static void ymfm_saved_state_save(int this_, int data) {
        ymfm_saved_state_write(this_, ld32(data) & 0xff);
    }

    /**
     * restore data from the buffer
     */
    public static void ymfm_saved_state_restore_3(int this_, int data) {
        st8(data, ymfm_saved_state_read(this_) != 0 ? 1 : 0);
    }

    public static void ymfm_saved_state_restore_2(int this_, int data) {
        st8(data, (byte) ymfm_saved_state_read(this_));
    }

    public static void ymfm_saved_state_restore_4(int this_, int data) {
        st8(data, ymfm_saved_state_read(this_));
    }

    public static void ymfm_saved_state_restore_7(int this_, int data) {
        st16(data, ymfm_saved_state_read(this_));
        st16(data, (short) (lds16(data) | ymfm_saved_state_read(this_) << 8));
    }

    public static void ymfm_saved_state_restore_8(int this_, int data) {
        st16(data, ymfm_saved_state_read(this_));
        st16(data, ldu16(data) | ymfm_saved_state_read(this_) << 8);
    }

    public static void ymfm_saved_state_restore_5(int this_, int data) {
        st32(data, ymfm_saved_state_read(this_));
        st32(data, ld32(data) | ymfm_saved_state_read(this_) << 8);
        st32(data, ld32(data) | ymfm_saved_state_read(this_) << 16);
        st32(data, ld32(data) | ymfm_saved_state_read(this_) << 24);
    }

    public static void ymfm_saved_state_restore_6(int this_, int data) {
        st32(data, ymfm_saved_state_read(this_));
        st32(data, ld32(data) | ymfm_saved_state_read(this_) << 8);
        st32(data, ld32(data) | ymfm_saved_state_read(this_) << 16);
        st32(data, ld32(data) | ymfm_saved_state_read(this_) << 24);
    }

    public static void ymfm_saved_state_restore(int this_, int data) {
        st32(data, ymfm_saved_state_read(this_));
    }

    /**
     * internal helper
     */
    public static int ymfm_saved_state_write(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st8(data_p, data);
        Vector_std.vector_unsigned_char_push_back(ld32(this_ + ymfm_saved_state.m_buffer), data_p);
        leave(fp + 16);
        return this_;
    }

    public static int ymfm_saved_state_read(int this_) {
        return ld32(this_ + ymfm_saved_state.m_offset) < Vector_std.vector_unsigned_char_size(ld32(this_ + ymfm_saved_state.m_buffer)) ? ldu8(Vector_std.vector_unsigned_char_op_index(ld32(this_ + ymfm_saved_state.m_buffer), first(ld32(this_ + ymfm_saved_state.m_offset), st32(this_ + ymfm_saved_state.m_offset, ld32(this_ + ymfm_saved_state.m_offset) + 1)))) : 0;
    }

    public static void ymfm_engine_callbacks_dymfm_engine_callbacks(int this_) {
    }

    public static void ymfm_interface_dymfm_interface(int this_) {
    }

    /**
     * the following functions must be implemented by any derived classes; the
     * default implementations are sufficient for some minimal operation, but will
     * likely need to be overridden to integrate with the outside world; they are
     * all prefixed with ymfm_ to reduce the likelihood of namespace collisions
     * timing and synchronizaton
     * the chip implementation calls this when a write happens to the mode
     * register, which could affect timers and interrupts; our responsibility
     * is to ensure the system is up to date before calling the engine's
     * engine_mode_write() method
     */
    public static void ymfm_interface_ymfm_sync_mode_write(int this_, int data) {
        int t1_ = 0;
        Fn.V_II(ld32(ld32(t1_ = ld32(this_ + ymfm_interface.m_engine)) + 12)).call(t1_, data);
    }

    /**
     * the chip implementation calls this when the chip's status has changed,
     * which may affect the interrupt state; our responsibility is to ensure
     * the system is up to date before calling the engine's
     * engine_check_interrupts() method
     */
    public static void ymfm_interface_ymfm_sync_check_interrupts(int this_) {
        int t1_ = 0;
        Fn.V_I(ld32(ld32(t1_ = ld32(this_ + ymfm_interface.m_engine)) + 8)).call(t1_);
    }

    /**
     * the chip implementation calls this when one of the two internal timers
     * has changed state; our responsibility is to arrange to call the engine's
     * engine_timer_expired() method after the provided number of clocks; if
     * duration_in_clocks is negative, we should cancel any outstanding timers
     */
    public static void ymfm_interface_ymfm_set_timer(int this_, int tnum, int duration_in_clocks) {
    }

    /**
     * the chip implementation calls this to indicate that the chip should be
     * considered in a busy state until the given number of clocks has passed;
     * our responsibility is to compute and remember the ending time based on
     * the chip's clock for later checking
     */
    public static void ymfm_interface_ymfm_set_busy_end(int this_, int clocks) {
    }

    /**
     * the chip implementation calls this to see if the chip is still currently
     * is a busy state, as specified by a previous call to ymfm_set_busy_end();
     * our responsibility is to compare the current time against the previously
     * noted busy end time and return true if we haven't yet passed it
     */
    public static int ymfm_interface_ymfm_is_busy(int this_) {
        return 0;
    }

    /**
     * I/O functions
     * the chip implementation calls this when the state of the IRQ signal has
     * changed due to a status change; our responsibility is to respond as
     * needed to the change in IRQ state, signaling any consumers
     */
    public static void ymfm_interface_ymfm_update_irq(int this_, int asserted) {
    }

    /**
     * the chip implementation calls this whenever data is read from outside
     * of the chip; our responsibility is to provide the data requested
     */
    public static int ymfm_interface_ymfm_external_read(int this_, int type, int address) {
        return 0;
    }

    /**
     * the chip implementation calls this whenever data is written outside
     * of the chip; our responsibility is to pass the written data on to any consumers
     */
    public static void ymfm_interface_ymfm_external_write(int this_, int type, int address, int data) {
    }

    public static void ymfm_interface_ymfm_interface(int this_) {
        st32(this_, Np2compatible.vt_ymfm_interface);
    }

    public static int ymfm_interface_ymfm_interface_new(int this_) {
        ymfm_interface_ymfm_interface(this_);
        return this_;
    }

    public static void debug_log_keyon_char_const_58_unsigned_int_const_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(int args, int args_2, int args_3, int args_4, int args_5, int args_6, int args_7) {
        if (false) {
            debug_log_char_const_58_unsigned_int_const_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(args, args_2, args_3, args_4, args_5, args_6, args_7);
        }
    }

    public static void debug_log_keyon_char_const_4_char_const_10(int args, int args_2) {
        if (false) {
            debug_log_char_const_4_char_const_10(args, args_2);
        }
    }

    public static void debug_log_keyon_char_const_128_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(int args, int args_2, int args_3, int args_4, int args_5, int args_6, int args_7, int args_8, int args_9, int args_10, int args_11, int args_12, int args_13, int args_14, int args_15, int args_16) {
        if (false) {
            debug_log_char_const_128_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(args, args_2, args_3, args_4, args_5, args_6, args_7, args_8, args_9, args_10, args_11, args_12, args_13, args_14, args_15, args_16);
        }
    }

    public static void debug_log_char_const_58_unsigned_int_const_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(int args, int args_2, int args_3, int args_4, int args_5, int args_6, int args_7) {
        Libc.printf(args, va(ld32(args_2), ld32(args_3), ld32(args_4), ld32(args_5), ld32(args_6), ld32(args_7)));
    }

    public static void debug_log_char_const_4_char_const_10(int args, int args_2) {
        Libc.printf(args, va(args_2));
    }

    public static void debug_log_char_const_128_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(int args, int args_2, int args_3, int args_4, int args_5, int args_6, int args_7, int args_8, int args_9, int args_10, int args_11, int args_12, int args_13, int args_14, int args_15, int args_16) {
        Libc.printf(args, va(ld32(args_2), ld32(args_3), ld32(args_4), ld32(args_5), ld32(args_6), ld32(args_7), ld32(args_8), ld32(args_9), ld32(args_10), ld32(args_11), ld32(args_12), ld32(args_13), ld32(args_14), ld32(args_15), ld32(args_16)));
    }

    public static void ymfm_saved_state_save_restore_unsigned_char_48(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_char_48(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_char_48(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_restore_unsigned_int(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_6(this_, data);
        } else {
            ymfm_saved_state_restore_6(this_, data);
        }
    }

    public static void ymfm_saved_state_save_restore_int(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_5(this_, data);
        } else {
            ymfm_saved_state_restore_5(this_, data);
        }
    }

    public static void ymfm_saved_state_save_restore_unsigned_char_17(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_char_17(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_char_17(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_unsigned_char_48(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 48) < 0; index++) {
            ymfm_saved_state_save_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_save_unsigned_char_17(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 17) < 0; index++) {
            ymfm_saved_state_save_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_char_48(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 48) < 0; index++) {
            ymfm_saved_state_restore_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_char_17(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 17) < 0; index++) {
            ymfm_saved_state_restore_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_save_restore_unsigned_char(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_4(this_, data);
        } else {
            ymfm_saved_state_restore_4(this_, data);
        }
    }

    public static void debug_log_fm_write_char_const_13_unsigned_short_unsigned_char(int args, int args_2, int args_3) {
        if (false) {
            debug_log_char_const_13_unsigned_short_unsigned_char(args, args_2, args_3);
        }
    }

    public static void debug_log_keyon_char_const_6_char_char_const(int args, int args_2, int args_3) {
        if (false) {
            debug_log_char_const_6_char_char_const(args, args_2, args_3);
        }
    }

    public static void debug_log_unexpected_read_write_char_const_43_unsigned_char(int args, int args_2) {
        if (false) {
            debug_log_char_const_43_unsigned_char(args, args_2);
        }
    }

    public static void debug_log_unexpected_read_write_char_const_39_unsigned_int(int args, int args_2) {
        if (false) {
            debug_log_char_const_39_unsigned_int(args, args_2);
        }
    }

    public static void debug_log_unexpected_read_write_char_const_40_unsigned_int(int args, int args_2) {
        if (false) {
            debug_log_char_const_40_unsigned_int(args, args_2);
        }
    }

    public static void debug_log_char_const_43_unsigned_char(int args, int args_2) {
        Libc.printf(args, va(ldu8(args_2)));
    }

    public static void debug_log_char_const_39_unsigned_int(int args, int args_2) {
        Libc.printf(args, va(ld32(args_2)));
    }

    public static void debug_log_char_const_40_unsigned_int(int args, int args_2) {
        Libc.printf(args, va(ld32(args_2)));
    }

    public static void debug_log_char_const_13_unsigned_short_unsigned_char(int args, int args_2, int args_3) {
        Libc.printf(args, va(ldu16(args_2), ldu8(args_3)));
    }

    public static void debug_log_char_const_6_char_char_const(int args, int args_2, int args_3) {
        Libc.printf(args, va(lds8(args_2), ld32(args_3)));
    }

    /**
     * clear all outputs to 0
     */
    public static int ymfm_output_4_clear(int this_) {
        for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
            st32(this_ + ymfm_output_4.data + index * 4, 0);
        }
        return this_;
    }

    /**
     * clamp all outputs to a 16-bit signed value
     */
    public static int ymfm_output_4_clamp16(int this_) {
        for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
            st32(this_ + ymfm_output_4.data + index * 4, clamp(ld32(this_ + ymfm_output_4.data + index * 4), -32768, 32767));
        }
        return this_;
    }

    /**
     * clear all outputs to 0
     */
    public static int ymfm_output_1_clear(int this_) {
        for (int index = 0; Integer.compareUnsigned(index, 1) < 0; index++) {
            st32(this_ + ymfm_output_1.data + index * 4, 0);
        }
        return this_;
    }

    /**
     * run each output value through the floating-point processor
     */
    public static int ymfm_output_1_roundtrip_fp(int this_) {
        for (int index = 0; Integer.compareUnsigned(index, 1) < 0; index++) {
            st32(this_ + ymfm_output_1.data + index * 4, roundtrip_fp(ld32(this_ + ymfm_output_1.data + index * 4)));
        }
        return this_;
    }

    /**
     * clamp all outputs to a 16-bit signed value
     */
    public static int ymfm_output_6_clamp16(int this_) {
        for (int index = 0; Integer.compareUnsigned(index, 6) < 0; index++) {
            st32(this_ + ymfm_output_6.data + index * 4, clamp(ld32(this_ + ymfm_output_6.data + index * 4), -32768, 32767));
        }
        return this_;
    }

    /**
     * clear all outputs to 0
     */
    public static int ymfm_output_2_clear(int this_) {
        for (int index = 0; Integer.compareUnsigned(index, 2) < 0; index++) {
            st32(this_ + ymfm_output_2.data + index * 4, 0);
        }
        return this_;
    }

    public static void ymfm_saved_state_save_restore_unsigned_short(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_8(this_, data);
        } else {
            ymfm_saved_state_restore_8(this_, data);
        }
    }

    public static void ymfm_saved_state_save_restore_envelope_state(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save(this_, data);
        } else {
            ymfm_saved_state_restore(this_, data);
        }
    }

    public static void ymfm_saved_state_save_restore_short(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_7(this_, data);
        } else {
            ymfm_saved_state_restore_7(this_, data);
        }
    }

    public static void ymfm_saved_state_save_restore_unsigned_char_64(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_char_64(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_char_64(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_restore_bool(int this_, int data) {
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_3(this_, data);
        } else {
            ymfm_saved_state_restore_3(this_, data);
        }
    }

    public static void ymfm_saved_state_save_restore_unsigned_char_512(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_char_512(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_char_512(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_restore_unsigned_char_256(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_char_256(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_char_256(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_unsigned_char_64(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 64) < 0; index++) {
            ymfm_saved_state_save_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_save_unsigned_char_512(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 512) < 0; index++) {
            ymfm_saved_state_save_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_save_unsigned_char_256(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 256) < 0; index++) {
            ymfm_saved_state_save_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_char_64(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 64) < 0; index++) {
            ymfm_saved_state_restore_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_char_512(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 512) < 0; index++) {
            ymfm_saved_state_restore_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_char_256(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 256) < 0; index++) {
            ymfm_saved_state_restore_4(this_, data + index);
        }
    }

    public static void ymfm_engine_callbacks_ymfm_engine_callbacks(int this_) {
        st32(this_, Ymfm_opl.vt_ymfm_engine_callbacks);
    }

    public static int ymfm_engine_callbacks_ymfm_engine_callbacks_new(int this_) {
        ymfm_engine_callbacks_ymfm_engine_callbacks(this_);
        return this_;
    }

    public static void debug_log_keyon_char_const_78_unsigned_int_const_unsigned_int_int_unsigned_int_unsigned_int_char_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(int args, int args_2, int args_3, int args_4, int args_5, int args_6, int args_7, int args_8, int args_9, int args_10, int args_11, int args_12) {
        if (false) {
            debug_log_char_const_78_unsigned_int_const_unsigned_int_int_unsigned_int_unsigned_int_char_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(args, args_2, args_3, args_4, args_5, args_6, args_7, args_8, args_9, args_10, args_11, args_12);
        }
    }

    public static void debug_log_keyon_char_const_7_unsigned_int(int args, int args_2) {
        if (false) {
            debug_log_char_const_7_unsigned_int(args, args_2);
        }
    }

    public static void debug_log_keyon_char_const_4_char_const_4(int args, int args_2) {
        if (false) {
            debug_log_char_const_4_char_const_4(args, args_2);
        }
    }

    public static void debug_log_keyon_char_const_4_char_const_5(int args, int args_2) {
        if (false) {
            debug_log_char_const_4_char_const_5(args, args_2);
        }
    }

    public static void debug_log_keyon_char_const_8_unsigned_int(int args, int args_2) {
        if (false) {
            debug_log_char_const_8_unsigned_int(args, args_2);
        }
    }

    public static void debug_log_keyon_char_const_3_char_const_2(int args, int args_2) {
        if (false) {
            debug_log_char_const_3_char_const_2(args, args_2);
        }
    }

    public static void debug_log_char_const_78_unsigned_int_const_unsigned_int_int_unsigned_int_unsigned_int_char_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(int args, int args_2, int args_3, int args_4, int args_5, int args_6, int args_7, int args_8, int args_9, int args_10, int args_11, int args_12) {
        Libc.printf(args, va(ld32(args_2), ld32(args_3), ld32(args_4), ld32(args_5), ld32(args_6), lds8(args_7), ld32(args_8), ld32(args_9), ld32(args_10), ld32(args_11), ld32(args_12)));
    }

    public static void debug_log_char_const_7_unsigned_int(int args, int args_2) {
        Libc.printf(args, va(ld32(args_2)));
    }

    public static void debug_log_char_const_4_char_const_4(int args, int args_2) {
        Libc.printf(args, va(args_2));
    }

    public static void debug_log_char_const_4_char_const_5(int args, int args_2) {
        Libc.printf(args, va(args_2));
    }

    public static void debug_log_char_const_8_unsigned_int(int args, int args_2) {
        Libc.printf(args, va(ld32(args_2)));
    }

    public static void debug_log_char_const_3_char_const_2(int args, int args_2) {
        Libc.printf(args, va(args_2));
    }

    public static void ymfm_saved_state_save_restore_unsigned_char_16(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_char_16(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_char_16(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_restore_unsigned_int_3(int this_, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st32(data_p, data);
        if (ymfm_saved_state_saving(this_) != 0) {
            ymfm_saved_state_save_unsigned_int_3(this_, data_p);
        } else {
            ymfm_saved_state_restore_unsigned_int_3(this_, data_p);
        }
        leave(fp + 16);
    }

    public static void ymfm_saved_state_save_unsigned_char_16(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 16) < 0; index++) {
            ymfm_saved_state_save_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_save_unsigned_int_3(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 3) < 0; index++) {
            ymfm_saved_state_save_6(this_, data + index * 4);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_char_16(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 16) < 0; index++) {
            ymfm_saved_state_restore_4(this_, data + index);
        }
    }

    public static void ymfm_saved_state_restore_unsigned_int_3(int this_, int data) {
        for (int index = 0; Integer.compareUnsigned(index, 3) < 0; index++) {
            ymfm_saved_state_restore_6(this_, data + index * 4);
        }
    }
}
