// ported from np2kai: sound/mamebsd/ymfm_adpcm.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.adpcm_a_channel;
import vavi.apps.np2kai2.struct.adpcm_a_engine;
import vavi.apps.np2kai2.struct.adpcm_a_registers;
import vavi.apps.np2kai2.struct.adpcm_b_channel;
import vavi.apps.np2kai2.struct.adpcm_b_engine;
import vavi.apps.np2kai2.struct.adpcm_b_registers;
import vavi.apps.np2kai2.struct.unique_ptr_adpcm_a_channel;
import vavi.apps.np2kai2.struct.ymfm_output_1;
import vavi.apps.np2kai2.struct.ymfm_output_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_adpcm.cpp
 */
@SuppressWarnings("unused")
public final class Ymfm_adpcm {

    private Ymfm_adpcm() {}

    public static final int clock_s_steps = alloc(98, 4);
    public static final int clock_s_step_inc = alloc(8, 4);
    public static final int clock_s_step_scale = alloc(8, 4);

    static final int s_0 = cstr("KeyOn ADPCM-A%d: pan=%d%d start=%04X end=%04X level=%02X\n");
    static final int s_1 = cstr("%s\n");
    static final int s_2 = cstr("ADPCM EOS");
    static final int s_3 = cstr("KeyOn ADPCM-B: rep=%d spk=%d pan=%d%d dac=%d 8b=%d rom=%d ext=%d rec=%d start=%04X end=%04X pre=%04X dn=%04X lvl=%02X lim=%04X\n");

    /** initial values of the static data */
    public static void init_() {
        init16(clock_s_steps,
                16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66,
                73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307,
                337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411,
                1552);
        init8(clock_s_step_inc, -1, -1, -1, -1, 2, 5, 7, 9);
        init8(clock_s_step_scale, 57, 57, 57, 57, 77, 102, 128, 153);
    }

    public static void adpcm_a_channel_output_1(int this_, int output) {
        // volume combines instrument and total levels
        int vol = (Ymfm_adpcm_h.adpcm_a_registers_ch_instrument_level(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) ^ 0x1f) + (Ymfm_adpcm_h.adpcm_a_registers_total_level(ld32(this_ + adpcm_a_channel.m_regs)) ^ 0x3f);
        // if combined is maximum, don't add to outputs
        if (vol >= 63) {
            return;
        }
        // convert into a shift and a multiplier
        // QUESTION: verify this from other sources
        int mul = 15 - (vol & 7);
        int shift = 4 + 1 + (vol >> 3) & 0xff;
        // m_accumulator is a 12-bit value; shift up to sign-extend;
        // the downshift is incorporated into 'shift'
        int value = (short) ((short) (ld32(this_ + adpcm_a_channel.m_accumulator) << 4) * mul >> shift & ~3);
        // apply to left/right as appropriate
        if (1 == 1 || Ymfm_adpcm_h.adpcm_a_registers_ch_pan_left(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) != 0) {
            st32(output + ymfm_output_1.data, ld32(output + ymfm_output_1.data) + value);
        }
        if (1 > 1 && Ymfm_adpcm_h.adpcm_a_registers_ch_pan_right(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) != 0) {
            st32(output + ymfm_output_1.data + 4, ld32(output + ymfm_output_1.data + 4) + value);
        }
    }

    public static void adpcm_a_channel_output_2(int this_, int output) {
        // volume combines instrument and total levels
        int vol = (Ymfm_adpcm_h.adpcm_a_registers_ch_instrument_level(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) ^ 0x1f) + (Ymfm_adpcm_h.adpcm_a_registers_total_level(ld32(this_ + adpcm_a_channel.m_regs)) ^ 0x3f);
        // if combined is maximum, don't add to outputs
        if (vol >= 63) {
            return;
        }
        // convert into a shift and a multiplier
        // QUESTION: verify this from other sources
        int mul = 15 - (vol & 7);
        int shift = 4 + 1 + (vol >> 3) & 0xff;
        // m_accumulator is a 12-bit value; shift up to sign-extend;
        // the downshift is incorporated into 'shift'
        int value = (short) ((short) (ld32(this_ + adpcm_a_channel.m_accumulator) << 4) * mul >> shift & ~3);
        // apply to left/right as appropriate
        if (2 == 1 || Ymfm_adpcm_h.adpcm_a_registers_ch_pan_left(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) != 0) {
            st32(output + ymfm_output_2.data, ld32(output + ymfm_output_2.data) + value);
        }
        if (2 > 1 && Ymfm_adpcm_h.adpcm_a_registers_ch_pan_right(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) != 0) {
            st32(output + ymfm_output_2.data + 4, ld32(output + ymfm_output_2.data + 4) + value);
        }
    }

    public static void adpcm_a_engine_output_1(int this_, int output, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_ADPCM_A_CHANNEL_MASK;
        // compute the output of each channel
        for (int chnum = 0; chnum < Ymfm_adpcm_h.adpcm_a_engine_CHANNELS; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                adpcm_a_channel_output_1(Memory_std.unique_ptr_adpcm_a_channel_op_arrow(this_ + adpcm_a_engine.m_channel + chnum * unique_ptr_adpcm_a_channel.SIZEOF), output);
            }
        }
    }

    public static void adpcm_a_engine_output_2(int this_, int output, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_ADPCM_A_CHANNEL_MASK;
        // compute the output of each channel
        for (int chnum = 0; chnum < Ymfm_adpcm_h.adpcm_a_engine_CHANNELS; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                adpcm_a_channel_output_2(Memory_std.unique_ptr_adpcm_a_channel_op_arrow(this_ + adpcm_a_engine.m_channel + chnum * unique_ptr_adpcm_a_channel.SIZEOF), output);
            }
        }
    }

    public static void adpcm_b_channel_output_1(int this_, int output, int rshift) {
        // mask out some channels for debug purposes
        if ((Ymfm_h.debug_GLOBAL_ADPCM_B_CHANNEL_MASK & 1) == 0) {
            return;
        }
        // do a linear interpolation between samples
        int result = ld32(this_ + adpcm_b_channel.m_prev_accum) * ((ld32(this_ + adpcm_b_channel.m_position) ^ 0xffff) + 1) + ld32(this_ + adpcm_b_channel.m_accumulator) * ld32(this_ + adpcm_b_channel.m_position) >> 16;
        // apply volume (level) in a linear fashion and reduce
        result = result * Ymfm_adpcm_h.adpcm_b_registers_level(ld32(this_ + adpcm_b_channel.m_regs)) >> 8 + rshift;
        // apply to left/right
        if (1 == 1 || Ymfm_adpcm_h.adpcm_b_registers_pan_left(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            st32(output + ymfm_output_1.data, ld32(output + ymfm_output_1.data) + result);
        }
        if (1 > 1 && Ymfm_adpcm_h.adpcm_b_registers_pan_right(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            st32(output + ymfm_output_1.data + 4, ld32(output + ymfm_output_1.data + 4) + result);
        }
    }

    public static void adpcm_b_channel_output_2(int this_, int output, int rshift) {
        // mask out some channels for debug purposes
        if ((Ymfm_h.debug_GLOBAL_ADPCM_B_CHANNEL_MASK & 1) == 0) {
            return;
        }
        // do a linear interpolation between samples
        int result = ld32(this_ + adpcm_b_channel.m_prev_accum) * ((ld32(this_ + adpcm_b_channel.m_position) ^ 0xffff) + 1) + ld32(this_ + adpcm_b_channel.m_accumulator) * ld32(this_ + adpcm_b_channel.m_position) >> 16;
        // apply volume (level) in a linear fashion and reduce
        result = result * Ymfm_adpcm_h.adpcm_b_registers_level(ld32(this_ + adpcm_b_channel.m_regs)) >> 8 + rshift;
        // apply to left/right
        if (2 == 1 || Ymfm_adpcm_h.adpcm_b_registers_pan_left(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            st32(output + ymfm_output_2.data, ld32(output + ymfm_output_2.data) + result);
        }
        if (2 > 1 && Ymfm_adpcm_h.adpcm_b_registers_pan_right(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            st32(output + ymfm_output_2.data + 4, ld32(output + ymfm_output_2.data + 4) + result);
        }
    }

    public static void adpcm_b_engine_output_1(int this_, int output, int rshift) {
        // compute the output of each channel
        adpcm_b_channel_output_1(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel), output, rshift);
    }

    public static void adpcm_b_engine_output_2(int this_, int output, int rshift) {
        // compute the output of each channel
        adpcm_b_channel_output_2(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel), output, rshift);
    }

    /**
     * ADPCM "A" REGISTERS
     * reset - reset the register state
     */
    public static void adpcm_a_registers_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + adpcm_a_registers.m_regdata, ld32(Ymfm_adpcm_h.adpcm_a_registers_REGISTERS), st32a(fp + 0, 0));
        // initialize the pans to on by default, and max instrument volume;
        // some neogeo homebrews (for example ffeast) rely on this
        st8(this_ + adpcm_a_registers.m_regdata + 0x08, ldu8(st8a(this_ + adpcm_a_registers.m_regdata + 0x09, ldu8(st8a(this_ + adpcm_a_registers.m_regdata + 0x0a, ldu8(st8a(this_ + adpcm_a_registers.m_regdata + 0x0b, ldu8(st8a(this_ + adpcm_a_registers.m_regdata + 0x0c, ldu8(st8a(this_ + adpcm_a_registers.m_regdata + 0x0d, 0xdf)))))))))));
        leave(fp + 16);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void adpcm_a_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_48(state, this_ + adpcm_a_registers.m_regdata);
    }

    /**
     * ADPCM "A" CHANNEL
     * adpcm_a_channel - constructor
     */
    public static void adpcm_a_channel_adpcm_a_channel(int this_, int owner, int choffs, int addrshift) {
        st32(this_ + adpcm_a_channel.m_choffs, choffs);
        st32(this_ + adpcm_a_channel.m_address_shift, addrshift);
        st32(this_ + adpcm_a_channel.m_playing, 0);
        st32(this_ + adpcm_a_channel.m_curnibble, 0);
        st32(this_ + adpcm_a_channel.m_curbyte, 0);
        st32(this_ + adpcm_a_channel.m_curaddress, 0);
        st32(this_ + adpcm_a_channel.m_accumulator, 0);
        st32(this_ + adpcm_a_channel.m_step_index, 0);
        st32(this_ + adpcm_a_channel.m_regs, Ymfm_adpcm_h.adpcm_a_engine_regs(owner));
        st32(this_ + adpcm_a_channel.m_owner, owner);
    }

    public static int adpcm_a_channel_adpcm_a_channel_new(int this_, int owner, int choffs, int addrshift) {
        adpcm_a_channel_adpcm_a_channel(this_, owner, choffs, addrshift);
        return this_;
    }

    /**
     * reset - reset the channel state
     */
    public static void adpcm_a_channel_reset(int this_) {
        st32(this_ + adpcm_a_channel.m_playing, 0);
        st32(this_ + adpcm_a_channel.m_curnibble, 0);
        st32(this_ + adpcm_a_channel.m_curbyte, 0);
        st32(this_ + adpcm_a_channel.m_curaddress, 0);
        st32(this_ + adpcm_a_channel.m_accumulator, 0);
        st32(this_ + adpcm_a_channel.m_step_index, 0);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void adpcm_a_channel_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_a_channel.m_playing);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_a_channel.m_curnibble);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_a_channel.m_curbyte);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_a_channel.m_curaddress);
        Ymfm_h.ymfm_saved_state_save_restore_int(state, this_ + adpcm_a_channel.m_accumulator);
        Ymfm_h.ymfm_saved_state_save_restore_int(state, this_ + adpcm_a_channel.m_step_index);
    }

    /**
     * keyonoff - signal key on/off
     */
    public static void adpcm_a_channel_keyonoff(int this_, int on) {
        final int fp = enter(32);
        // QUESTION: repeated key ons restart the sample?
        st32(this_ + adpcm_a_channel.m_playing, on);
        if (ld32(this_ + adpcm_a_channel.m_playing) != 0) {
            st32(this_ + adpcm_a_channel.m_curaddress, Ymfm_adpcm_h.adpcm_a_registers_ch_start(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) << ld32(this_ + adpcm_a_channel.m_address_shift));
            st32(this_ + adpcm_a_channel.m_curnibble, 0);
            st32(this_ + adpcm_a_channel.m_curbyte, 0);
            st32(this_ + adpcm_a_channel.m_accumulator, 0);
            st32(this_ + adpcm_a_channel.m_step_index, 0);
            // don't log masked channels
            if ((Ymfm_h.debug_GLOBAL_ADPCM_A_CHANNEL_MASK >>> ld32(this_ + adpcm_a_channel.m_choffs) & 1) != 0) {
                Ymfm_h.debug_log_keyon_char_const_58_unsigned_int_const_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(s_0, this_ + adpcm_a_channel.m_choffs, st32a(fp + 0, Ymfm_adpcm_h.adpcm_a_registers_ch_pan_left(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs))), st32a(fp + 4, Ymfm_adpcm_h.adpcm_a_registers_ch_pan_right(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs))), st32a(fp + 8, Ymfm_adpcm_h.adpcm_a_registers_ch_start(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs))), st32a(fp + 12, Ymfm_adpcm_h.adpcm_a_registers_ch_end(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs))), st32a(fp + 16, Ymfm_adpcm_h.adpcm_a_registers_ch_instrument_level(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs))));
            }
        }
        leave(fp + 32);
    }

    /**
     * clock - master clocking function
     */
    public static int adpcm_a_channel_clock(int this_) {
        int t1_ = 0;
        // if not playing, just output 0
        if (ld32(this_ + adpcm_a_channel.m_playing) == 0) {
            st32(this_ + adpcm_a_channel.m_accumulator, 0);
            return 0;
        }
        // if we're about to read nibble 0, fetch the data
        int data = 0;
        if (ld32(this_ + adpcm_a_channel.m_curnibble) == 0) {
            // stop when we hit the end address; apparently only low 20 bits are used for
            // comparison on the YM2610: this affects sample playback in some games, for
            // example twinspri character select screen music will skip some samples if
            // this is not correct
            // note also: end address is inclusive, so wait until we are about to fetch
            // the sample just after the end before stopping; this is needed for nitd's
            // jump sound, for example
            int end = Ymfm_adpcm_h.adpcm_a_registers_ch_end(ld32(this_ + adpcm_a_channel.m_regs), ld32(this_ + adpcm_a_channel.m_choffs)) + 1 << ld32(this_ + adpcm_a_channel.m_address_shift);
            if (((ld32(this_ + adpcm_a_channel.m_curaddress) ^ end) & 0xfffff) == 0) {
                st32(this_ + adpcm_a_channel.m_playing, ld32(st32a(this_ + adpcm_a_channel.m_accumulator, 0)));
                return 1;
            }
            st32(this_ + adpcm_a_channel.m_curbyte, Fn.I_III(ld32(ld32(t1_ = Ymfm_adpcm_h.adpcm_a_engine_intf(ld32(this_ + adpcm_a_channel.m_owner))) + 28)).call(t1_, Ymfm_h.ACCESS_ADPCM_A, first(ld32(this_ + adpcm_a_channel.m_curaddress), st32(this_ + adpcm_a_channel.m_curaddress, ld32(this_ + adpcm_a_channel.m_curaddress) + 1))));
            data = ld32(this_ + adpcm_a_channel.m_curbyte) >>> 4 & 0xff;
            st32(this_ + adpcm_a_channel.m_curnibble, 1);
        } else {
            data = ld32(this_ + adpcm_a_channel.m_curbyte) & 0xf;
            st32(this_ + adpcm_a_channel.m_curnibble, 0);
        }
        // compute the ADPCM delta
        int delta = Integer.divideUnsigned((2 * Ymfm_h.bitfield(data, 0, 3) + 1) * ldu16(clock_s_steps + ld32(this_ + adpcm_a_channel.m_step_index) * 2), 8);
        if (Ymfm_h.bitfield(data, 3, 1) != 0) {
            delta = -delta;
        }
        // the 12-bit accumulator wraps on the ym2610 and ym2608 (like the msm5205)
        st32(this_ + adpcm_a_channel.m_accumulator, ld32(this_ + adpcm_a_channel.m_accumulator) + delta & 0xfff);
        // adjust ADPCM step
        st32(this_ + adpcm_a_channel.m_step_index, Ymfm_h.clamp(ld32(this_ + adpcm_a_channel.m_step_index) + lds8(clock_s_step_inc + Ymfm_h.bitfield(data, 0, 3)), 0, 48));
        return 0;
    }

    /**
     * ADPCM "A" ENGINE
     * adpcm_a_engine - constructor
     */
    public static void adpcm_a_engine_adpcm_a_engine(int this_, int intf, int addrshift) {
        final int fp = enter(16);
        final int addrshift_p = fp + 0;
        st32(addrshift_p, addrshift);
        st32(this_ + adpcm_a_engine.m_intf, intf);
        Memory_std.unique_ptr_adpcm_a_channel_unique_ptr_2(this_ + adpcm_a_engine.m_channel);
        Memory_std.unique_ptr_adpcm_a_channel_unique_ptr_2(this_ + adpcm_a_engine.m_channel + 1 * unique_ptr_adpcm_a_channel.SIZEOF);
        Memory_std.unique_ptr_adpcm_a_channel_unique_ptr_2(this_ + adpcm_a_engine.m_channel + 2 * unique_ptr_adpcm_a_channel.SIZEOF);
        Memory_std.unique_ptr_adpcm_a_channel_unique_ptr_2(this_ + adpcm_a_engine.m_channel + 3 * unique_ptr_adpcm_a_channel.SIZEOF);
        Memory_std.unique_ptr_adpcm_a_channel_unique_ptr_2(this_ + adpcm_a_engine.m_channel + 4 * unique_ptr_adpcm_a_channel.SIZEOF);
        Memory_std.unique_ptr_adpcm_a_channel_unique_ptr_2(this_ + adpcm_a_engine.m_channel + 5 * unique_ptr_adpcm_a_channel.SIZEOF);
        Ymfm_adpcm_h.adpcm_a_registers_adpcm_a_registers(this_ + adpcm_a_engine.m_regs);
        // create the channels
        {
            final int chnum_p = fp + 4;
            st32(chnum_p, 0);
            for (; ld32(chnum_p) < Ymfm_adpcm_h.adpcm_a_engine_CHANNELS; st32(chnum_p, ld32(chnum_p) + 1)) {
                Memory_std.unique_ptr_adpcm_a_channel_op_assign(this_ + adpcm_a_engine.m_channel + ld32(chnum_p) * unique_ptr_adpcm_a_channel.SIZEOF, Memory_std.make_unique_adpcm_a_channel_adpcm_a_engine_int_unsigned_int(this_, chnum_p, addrshift_p, fp + 8));
            }
        }
        leave(fp + 16);
    }

    public static int adpcm_a_engine_adpcm_a_engine_new(int this_, int intf, int addrshift) {
        adpcm_a_engine_adpcm_a_engine(this_, intf, addrshift);
        return this_;
    }

    /**
     * reset - reset the engine state
     */
    public static void adpcm_a_engine_reset(int this_) {
        // reset register state
        adpcm_a_registers_reset(this_ + adpcm_a_engine.m_regs);
        // reset each channel
        {
            int __range1 = this_ + adpcm_a_engine.m_channel;
            int __begin1 = __range1;
            int __end1 = __range1 + 6 * unique_ptr_adpcm_a_channel.SIZEOF;
            for (; __begin1 != __end1; __begin1 += unique_ptr_adpcm_a_channel.SIZEOF) {
                int chan = __begin1;
                adpcm_a_channel_reset(Memory_std.unique_ptr_adpcm_a_channel_op_arrow(chan));
            }
        }
    }

    /**
     * save_restore - save or restore the data
     */
    public static void adpcm_a_engine_save_restore(int this_, int state) {
        // save register state
        adpcm_a_registers_save_restore(this_ + adpcm_a_engine.m_regs, state);
        // save channel state
        for (int chnum = 0; chnum < Ymfm_adpcm_h.adpcm_a_engine_CHANNELS; chnum++) {
            adpcm_a_channel_save_restore(Memory_std.unique_ptr_adpcm_a_channel_op_arrow(this_ + adpcm_a_engine.m_channel + chnum * unique_ptr_adpcm_a_channel.SIZEOF), state);
        }
    }

    /**
     * clock - master clocking function
     */
    public static int adpcm_a_engine_clock(int this_, int chanmask) {
        // clock each channel, setting a bit in result if it finished
        int result = 0;
        for (int chnum = 0; chnum < Ymfm_adpcm_h.adpcm_a_engine_CHANNELS; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                if (adpcm_a_channel_clock(Memory_std.unique_ptr_adpcm_a_channel_op_arrow(this_ + adpcm_a_engine.m_channel + chnum * unique_ptr_adpcm_a_channel.SIZEOF)) != 0) {
                    result |= 1 << chnum;
                }
            }
        }
        // return the bitmask of completed samples
        return result;
    }

    /**
     * write - handle writes to the ADPCM-A registers
     */
    public static void adpcm_a_engine_write(int this_, int regnum, int data) {
        // store the raw value to the register array;
        // most writes are passive, consumed only when needed
        Ymfm_adpcm_h.adpcm_a_registers_write(this_ + adpcm_a_engine.m_regs, regnum, data);
        // actively handle writes to the control register
        if (regnum == 0x00) {
            for (int chnum = 0; chnum < Ymfm_adpcm_h.adpcm_a_engine_CHANNELS; chnum++) {
                if (Ymfm_h.bitfield(data, chnum, 1) != 0) {
                    adpcm_a_channel_keyonoff(Memory_std.unique_ptr_adpcm_a_channel_op_arrow(this_ + adpcm_a_engine.m_channel + chnum * unique_ptr_adpcm_a_channel.SIZEOF), Ymfm_h.bitfield(~data, 7, 1) != 0 ? 1 : 0);
                }
            }
        }
    }

    /**
     * ADPCM "B" REGISTERS
     * reset - reset the register state
     */
    public static void adpcm_b_registers_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + adpcm_b_registers.m_regdata, ld32(Ymfm_adpcm_h.adpcm_b_registers_REGISTERS), st32a(fp + 0, 0));
        // default limit to wide open
        st8(this_ + adpcm_b_registers.m_regdata + 0x0c, ldu8(st8a(this_ + adpcm_b_registers.m_regdata + 0x0d, 0xff)));
        leave(fp + 16);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void adpcm_b_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_17(state, this_ + adpcm_b_registers.m_regdata);
    }

    /**
     * ADPCM "B" CHANNEL
     * adpcm_b_channel - constructor
     */
    public static void adpcm_b_channel_adpcm_b_channel(int this_, int owner, int addrshift) {
        st32(this_ + adpcm_b_channel.m_address_shift, addrshift);
        st32(this_ + adpcm_b_channel.m_status, Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
        st32(this_ + adpcm_b_channel.m_curnibble, 0);
        st32(this_ + adpcm_b_channel.m_curbyte, 0);
        st32(this_ + adpcm_b_channel.m_dummy_read, 0);
        st32(this_ + adpcm_b_channel.m_position, 0);
        st32(this_ + adpcm_b_channel.m_curaddress, 0);
        st32(this_ + adpcm_b_channel.m_accumulator, 0);
        st32(this_ + adpcm_b_channel.m_prev_accum, 0);
        st32(this_ + adpcm_b_channel.m_adpcm_step, Ymfm_adpcm_h.adpcm_b_channel_STEP_MIN);
        st32(this_ + adpcm_b_channel.m_regs, Ymfm_adpcm_h.adpcm_b_engine_regs(owner));
        st32(this_ + adpcm_b_channel.m_owner, owner);
    }

    public static int adpcm_b_channel_adpcm_b_channel_new(int this_, int owner, int addrshift) {
        adpcm_b_channel_adpcm_b_channel(this_, owner, addrshift);
        return this_;
    }

    /**
     * reset - reset the channel state
     */
    public static void adpcm_b_channel_reset(int this_) {
        st32(this_ + adpcm_b_channel.m_status, Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
        st32(this_ + adpcm_b_channel.m_curnibble, 0);
        st32(this_ + adpcm_b_channel.m_curbyte, 0);
        st32(this_ + adpcm_b_channel.m_dummy_read, 0);
        st32(this_ + adpcm_b_channel.m_position, 0);
        st32(this_ + adpcm_b_channel.m_curaddress, 0);
        st32(this_ + adpcm_b_channel.m_accumulator, 0);
        st32(this_ + adpcm_b_channel.m_prev_accum, 0);
        st32(this_ + adpcm_b_channel.m_adpcm_step, Ymfm_adpcm_h.adpcm_b_channel_STEP_MIN);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void adpcm_b_channel_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_b_channel.m_status);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_b_channel.m_curnibble);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_b_channel.m_curbyte);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_b_channel.m_dummy_read);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_b_channel.m_position);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + adpcm_b_channel.m_curaddress);
        Ymfm_h.ymfm_saved_state_save_restore_int(state, this_ + adpcm_b_channel.m_accumulator);
        Ymfm_h.ymfm_saved_state_save_restore_int(state, this_ + adpcm_b_channel.m_prev_accum);
        Ymfm_h.ymfm_saved_state_save_restore_int(state, this_ + adpcm_b_channel.m_adpcm_step);
    }

    /**
     * clock - master clocking function
     */
    public static void adpcm_b_channel_clock(int this_) {
        int t1_ = 0;
        // only process if active and not recording (which we don't support)
        if (Ymfm_adpcm_h.adpcm_b_registers_execute(ld32(this_ + adpcm_b_channel.m_regs)) == 0 || Ymfm_adpcm_h.adpcm_b_registers_record(ld32(this_ + adpcm_b_channel.m_regs)) != 0 || (ld32(this_ + adpcm_b_channel.m_status) & Ymfm_adpcm_h.adpcm_b_channel_STATUS_PLAYING) == 0) {
            st32(this_ + adpcm_b_channel.m_status, ld32(this_ + adpcm_b_channel.m_status) & ~Ymfm_adpcm_h.adpcm_b_channel_STATUS_PLAYING);
            return;
        }
        // otherwise, advance the step
        int position = ld32(this_ + adpcm_b_channel.m_position) + Ymfm_adpcm_h.adpcm_b_registers_delta_n(ld32(this_ + adpcm_b_channel.m_regs));
        st32(this_ + adpcm_b_channel.m_position, position & 0xffff);
        if (Integer.compareUnsigned(position, 0x10000) < 0) {
            return;
        }
        // if we're about to process nibble 0, fetch sample
        if (ld32(this_ + adpcm_b_channel.m_curnibble) == 0) {
            // playing from RAM/ROM
            if (Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                st32(this_ + adpcm_b_channel.m_curbyte, Fn.I_III(ld32(ld32(t1_ = Ymfm_adpcm_h.adpcm_b_engine_intf(ld32(this_ + adpcm_b_channel.m_owner))) + 28)).call(t1_, Ymfm_h.ACCESS_ADPCM_B, ld32(this_ + adpcm_b_channel.m_curaddress)));
            }
        }
        // extract the nibble from our current byte
        int data = (ld32(this_ + adpcm_b_channel.m_curbyte) << 4 * ld32(this_ + adpcm_b_channel.m_curnibble) & 0xff) >> 4;
        st32(this_ + adpcm_b_channel.m_curnibble, ld32(this_ + adpcm_b_channel.m_curnibble) ^ 1);
        // we just processed the last nibble
        if (ld32(this_ + adpcm_b_channel.m_curnibble) == 0) {
            // if playing from RAM/ROM, check the end/limit address or advance
            if (Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                // handle the sample end, either repeating or stopping
                if (Ymfm_adpcm_h.adpcm_b_channel_at_end(this_) != 0) {
                    // if repeating, go back to the start
                    if (Ymfm_adpcm_h.adpcm_b_registers_repeat(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                        adpcm_b_channel_load_start(this_);
                    } else {
                        st32(this_ + adpcm_b_channel.m_accumulator, 0);
                        st32(this_ + adpcm_b_channel.m_prev_accum, 0);
                        st32(this_ + adpcm_b_channel.m_status, ld32(this_ + adpcm_b_channel.m_status) & ~Ymfm_adpcm_h.adpcm_b_channel_STATUS_PLAYING | Ymfm_adpcm_h.adpcm_b_channel_STATUS_EOS);
                        Ymfm_h.debug_log_keyon_char_const_4_char_const_10(s_1, s_2);
                        return;
                    }
                } else if (Ymfm_adpcm_h.adpcm_b_channel_at_limit(this_) != 0) {
                    st32(this_ + adpcm_b_channel.m_curaddress, 0);
                } else {
                    st32(this_ + adpcm_b_channel.m_curaddress, ld32(this_ + adpcm_b_channel.m_curaddress) + 1);
                    st32(this_ + adpcm_b_channel.m_curaddress, ld32(this_ + adpcm_b_channel.m_curaddress) & 0xffffff);
                }
            } else {
                st32(this_ + adpcm_b_channel.m_curbyte, Ymfm_adpcm_h.adpcm_b_registers_cpudata(ld32(this_ + adpcm_b_channel.m_regs)));
                st32(this_ + adpcm_b_channel.m_status, ld32(this_ + adpcm_b_channel.m_status) | Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
            }
        }
        // remember previous value for interpolation
        st32(this_ + adpcm_b_channel.m_prev_accum, ld32(this_ + adpcm_b_channel.m_accumulator));
        // forecast to next forecast: 1/8, 3/8, 5/8, 7/8, 9/8, 11/8, 13/8, 15/8
        int delta = Integer.divideUnsigned((2 * Ymfm_h.bitfield(data, 0, 3) + 1) * ld32(this_ + adpcm_b_channel.m_adpcm_step), 8);
        if (Ymfm_h.bitfield(data, 3, 1) != 0) {
            delta = -delta;
        }
        // add and clamp to 16 bits
        st32(this_ + adpcm_b_channel.m_accumulator, Ymfm_h.clamp(ld32(this_ + adpcm_b_channel.m_accumulator) + delta, -32768, 32767));
        // scale the ADPCM step: 0.9, 0.9, 0.9, 0.9, 1.2, 1.6, 2.0, 2.4
        st32(this_ + adpcm_b_channel.m_adpcm_step, Ymfm_h.clamp(ld32(this_ + adpcm_b_channel.m_adpcm_step) * ldu8(clock_s_step_scale + Ymfm_h.bitfield(data, 0, 3)) / 64, Ymfm_adpcm_h.adpcm_b_channel_STEP_MIN, Ymfm_adpcm_h.adpcm_b_channel_STEP_MAX));
    }

    /**
     * read - handle special register reads
     */
    public static int adpcm_b_channel_read(int this_, int regnum) {
        int t1_ = 0;
        int result = 0;
        // register 8 reads over the bus under some conditions
        if (regnum == 0x08 && Ymfm_adpcm_h.adpcm_b_registers_execute(ld32(this_ + adpcm_b_channel.m_regs)) == 0 && Ymfm_adpcm_h.adpcm_b_registers_record(ld32(this_ + adpcm_b_channel.m_regs)) == 0 && Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            // two dummy reads are consumed first
            if (ld32(this_ + adpcm_b_channel.m_dummy_read) != 0) {
                adpcm_b_channel_load_start(this_);
                st32(this_ + adpcm_b_channel.m_dummy_read, ld32(this_ + adpcm_b_channel.m_dummy_read) - 1);
            } else {
                // read from outside of the chip
                result = Fn.I_III(ld32(ld32(t1_ = Ymfm_adpcm_h.adpcm_b_engine_intf(ld32(this_ + adpcm_b_channel.m_owner))) + 28)).call(t1_, Ymfm_h.ACCESS_ADPCM_B, first(ld32(this_ + adpcm_b_channel.m_curaddress), st32(this_ + adpcm_b_channel.m_curaddress, ld32(this_ + adpcm_b_channel.m_curaddress) + 1)));
                // did we hit the end? if so, signal EOS
                if (Ymfm_adpcm_h.adpcm_b_channel_at_end(this_) != 0) {
                    st32(this_ + adpcm_b_channel.m_status, Ymfm_adpcm_h.adpcm_b_channel_STATUS_EOS | Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
                    Ymfm_h.debug_log_keyon_char_const_4_char_const_10(s_1, s_2);
                } else {
                    // signal ready
                    st32(this_ + adpcm_b_channel.m_status, Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
                }
                // wrap at the limit address
                if (Ymfm_adpcm_h.adpcm_b_channel_at_limit(this_) != 0) {
                    st32(this_ + adpcm_b_channel.m_curaddress, 0);
                }
            }
        }
        return result;
    }

    /**
     * write - handle special register writes
     */
    public static void adpcm_b_channel_write(int this_, int regnum, int value) {
        final int fp = enter(64);
        int t1_ = 0;
        // register 0 can do a reset; also use writes here to reset the
        // dummy read counter
        if (regnum == 0x00) {
            if (Ymfm_adpcm_h.adpcm_b_registers_execute(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                adpcm_b_channel_load_start(this_);
                // don't log masked channels
                if ((Ymfm_h.debug_GLOBAL_ADPCM_B_CHANNEL_MASK & 1) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_128_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int_unsigned_int(s_3, st32a(fp + 0, Ymfm_adpcm_h.adpcm_b_registers_repeat(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 4, Ymfm_adpcm_h.adpcm_b_registers_speaker(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 8, Ymfm_adpcm_h.adpcm_b_registers_pan_left(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 12, Ymfm_adpcm_h.adpcm_b_registers_pan_right(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 16, Ymfm_adpcm_h.adpcm_b_registers_dac_enable(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 20, Ymfm_adpcm_h.adpcm_b_registers_dram_8bit(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 24, Ymfm_adpcm_h.adpcm_b_registers_rom_ram(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 28, Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 32, Ymfm_adpcm_h.adpcm_b_registers_record(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 36, Ymfm_adpcm_h.adpcm_b_registers_start(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 40, Ymfm_adpcm_h.adpcm_b_registers_end(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 44, Ymfm_adpcm_h.adpcm_b_registers_prescale(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 48, Ymfm_adpcm_h.adpcm_b_registers_delta_n(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 52, Ymfm_adpcm_h.adpcm_b_registers_level(ld32(this_ + adpcm_b_channel.m_regs))), st32a(fp + 56, Ymfm_adpcm_h.adpcm_b_registers_limit(ld32(this_ + adpcm_b_channel.m_regs))));
                }
            } else {
                st32(this_ + adpcm_b_channel.m_status, ld32(this_ + adpcm_b_channel.m_status) & ~Ymfm_adpcm_h.adpcm_b_channel_STATUS_EOS);
            }
            if (Ymfm_adpcm_h.adpcm_b_registers_resetflag(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                adpcm_b_channel_reset(this_);
            }
            if (Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                st32(this_ + adpcm_b_channel.m_dummy_read, 2);
            }
        } else if (regnum == 0x08) {
            // if writing from the CPU during execute, clear the ready flag
            if (Ymfm_adpcm_h.adpcm_b_registers_execute(ld32(this_ + adpcm_b_channel.m_regs)) != 0 && Ymfm_adpcm_h.adpcm_b_registers_record(ld32(this_ + adpcm_b_channel.m_regs)) == 0 && Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) == 0) {
                st32(this_ + adpcm_b_channel.m_status, ld32(this_ + adpcm_b_channel.m_status) & ~Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
            } else if (Ymfm_adpcm_h.adpcm_b_registers_execute(ld32(this_ + adpcm_b_channel.m_regs)) == 0 && Ymfm_adpcm_h.adpcm_b_registers_record(ld32(this_ + adpcm_b_channel.m_regs)) != 0 && Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
                // clear out dummy reads and set start address
                if (ld32(this_ + adpcm_b_channel.m_dummy_read) != 0) {
                    adpcm_b_channel_load_start(this_);
                    st32(this_ + adpcm_b_channel.m_dummy_read, 0);
                }
                // did we hit the end? if so, signal EOS
                if (Ymfm_adpcm_h.adpcm_b_channel_at_end(this_) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_4_char_const_10(s_1, s_2);
                    st32(this_ + adpcm_b_channel.m_status, Ymfm_adpcm_h.adpcm_b_channel_STATUS_EOS | Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
                } else {
                    Fn.V_IIII(ld32(ld32(t1_ = Ymfm_adpcm_h.adpcm_b_engine_intf(ld32(this_ + adpcm_b_channel.m_owner))) + 32)).call(t1_, Ymfm_h.ACCESS_ADPCM_B, first(ld32(this_ + adpcm_b_channel.m_curaddress), st32(this_ + adpcm_b_channel.m_curaddress, ld32(this_ + adpcm_b_channel.m_curaddress) + 1)), value);
                    st32(this_ + adpcm_b_channel.m_status, Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY);
                }
            }
        }
        leave(fp + 64);
    }

    /**
     * address_shift - compute the current address
     * shift amount based on register settings
     */
    public static int adpcm_b_channel_address_shift(int this_) {
        // if a constant address shift, just provide that
        if (ld32(this_ + adpcm_b_channel.m_address_shift) != 0) {
            return ld32(this_ + adpcm_b_channel.m_address_shift);
        }
        // if ROM or 8-bit DRAM, shift is 5 bits
        if (Ymfm_adpcm_h.adpcm_b_registers_rom_ram(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            return 5;
        }
        if (Ymfm_adpcm_h.adpcm_b_registers_dram_8bit(ld32(this_ + adpcm_b_channel.m_regs)) != 0) {
            return 5;
        }
        // otherwise, shift is 2 bits
        return 2;
    }

    /**
     * load_start - load the start address and
     * initialize the state
     */
    public static void adpcm_b_channel_load_start(int this_) {
        st32(this_ + adpcm_b_channel.m_status, ld32(this_ + adpcm_b_channel.m_status) & ~Ymfm_adpcm_h.adpcm_b_channel_STATUS_EOS | Ymfm_adpcm_h.adpcm_b_channel_STATUS_PLAYING);
        st32(this_ + adpcm_b_channel.m_curaddress, Ymfm_adpcm_h.adpcm_b_registers_external(ld32(this_ + adpcm_b_channel.m_regs)) != 0 ? Ymfm_adpcm_h.adpcm_b_registers_start(ld32(this_ + adpcm_b_channel.m_regs)) << adpcm_b_channel_address_shift(this_) : 0);
        st32(this_ + adpcm_b_channel.m_curnibble, 0);
        st32(this_ + adpcm_b_channel.m_curbyte, 0);
        st32(this_ + adpcm_b_channel.m_position, 0);
        st32(this_ + adpcm_b_channel.m_accumulator, 0);
        st32(this_ + adpcm_b_channel.m_prev_accum, 0);
        st32(this_ + adpcm_b_channel.m_adpcm_step, Ymfm_adpcm_h.adpcm_b_channel_STEP_MIN);
    }

    /**
     * ADPCM "B" ENGINE
     * adpcm_b_engine - constructor
     */
    public static void adpcm_b_engine_adpcm_b_engine(int this_, int intf, int addrshift) {
        final int fp = enter(16);
        final int addrshift_p = fp + 0;
        st32(addrshift_p, addrshift);
        st32(this_ + adpcm_b_engine.m_intf, intf);
        Memory_std.unique_ptr_adpcm_b_channel_unique_ptr_2(this_ + adpcm_b_engine.m_channel);
        Ymfm_adpcm_h.adpcm_b_registers_adpcm_b_registers(this_ + adpcm_b_engine.m_regs);
        // create the channel (only one supported for now, but leaving possibilities open)
        Memory_std.unique_ptr_adpcm_b_channel_op_assign(this_ + adpcm_b_engine.m_channel, Memory_std.make_unique_adpcm_b_channel_adpcm_b_engine_unsigned_int(this_, addrshift_p, fp + 4));
        leave(fp + 16);
    }

    public static int adpcm_b_engine_adpcm_b_engine_new(int this_, int intf, int addrshift) {
        adpcm_b_engine_adpcm_b_engine(this_, intf, addrshift);
        return this_;
    }

    /**
     * reset - reset the engine state
     */
    public static void adpcm_b_engine_reset(int this_) {
        // reset registers
        adpcm_b_registers_reset(this_ + adpcm_b_engine.m_regs);
        // reset each channel
        adpcm_b_channel_reset(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel));
    }

    /**
     * save_restore - save or restore the data
     */
    public static void adpcm_b_engine_save_restore(int this_, int state) {
        // save our state
        adpcm_b_registers_save_restore(this_ + adpcm_b_engine.m_regs, state);
        // save channel state
        adpcm_b_channel_save_restore(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel), state);
    }

    /**
     * clock - master clocking function
     */
    public static void adpcm_b_engine_clock(int this_) {
        // clock each channel, setting a bit in result if it finished
        adpcm_b_channel_clock(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel));
    }

    /**
     * write - handle writes to the ADPCM-B registers
     */
    public static void adpcm_b_engine_write(int this_, int regnum, int data) {
        // store the raw value to the register array;
        // most writes are passive, consumed only when needed
        Ymfm_adpcm_h.adpcm_b_registers_write(this_ + adpcm_b_engine.m_regs, regnum, data);
        // let the channel handle any special writes
        adpcm_b_channel_write(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel), regnum, data);
    }
}
