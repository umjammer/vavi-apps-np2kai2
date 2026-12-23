// ported from np2kai: sound/mamebsd/ymfm_ssg.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.ssg_engine;
import vavi.apps.np2kai2.struct.ssg_registers;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_ssg.h
 */
@SuppressWarnings("unused")
public final class Ymfm_ssg_h {

    private Ymfm_ssg_h() {}

    /**
     * constants
     */
    public static final int ssg_registers_OUTPUTS = 3;
    public static final int ssg_registers_CHANNELS = 3;
    public static final int ssg_registers_REGISTERS = st32a(alloc(4, 4), 0x10);
    public static final int ssg_registers_ALL_CHANNELS = (1 << ssg_registers_CHANNELS) - 1;
    public static final int ssg_engine_OUTPUTS = ssg_registers_OUTPUTS;
    public static final int ssg_engine_CHANNELS = ssg_registers_CHANNELS;
    public static final int ssg_engine_CLOCK_DIVIDER = 8;

    /**
     * constructor
     */
    public static void ssg_registers_ssg_registers(int this_) {
    }

    public static int ssg_registers_ssg_registers_new(int this_) {
        ssg_registers_ssg_registers(this_);
        return this_;
    }

    /**
     * direct read/write access
     */
    public static int ssg_registers_read(int this_, int index) {
        return ldu8(this_ + ssg_registers.m_regdata + index);
    }

    public static void ssg_registers_write(int this_, int index, int data) {
        st8(this_ + ssg_registers.m_regdata + index, data);
    }

    /**
     * system-wide registers
     */
    public static int ssg_registers_noise_period(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x06), 0, 5);
    }

    public static int ssg_registers_io_b_out(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x07), 7, 1);
    }

    public static int ssg_registers_io_a_out(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x07), 6, 1);
    }

    public static int ssg_registers_envelope_period(int this_) {
        return ldu8(this_ + ssg_registers.m_regdata + 0x0b) | ldu8(this_ + ssg_registers.m_regdata + 0x0c) << 8;
    }

    public static int ssg_registers_envelope_continue(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x0d), 3, 1);
    }

    public static int ssg_registers_envelope_attack(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x0d), 2, 1);
    }

    public static int ssg_registers_envelope_alternate(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x0d), 1, 1);
    }

    public static int ssg_registers_envelope_hold(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x0d), 0, 1);
    }

    public static int ssg_registers_io_a_data(int this_) {
        return ldu8(this_ + ssg_registers.m_regdata + 0x0e);
    }

    public static int ssg_registers_io_b_data(int this_) {
        return ldu8(this_ + ssg_registers.m_regdata + 0x0f);
    }

    /**
     * per-channel registers
     */
    public static int ssg_registers_ch_noise_enable_n(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x07), 3 + choffs, 1);
    }

    public static int ssg_registers_ch_tone_enable_n(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + 0x07), 0 + choffs, 1);
    }

    public static int ssg_registers_ch_tone_period(int this_, int choffs) {
        return ldu8(this_ + ssg_registers.m_regdata + (0x00 + 2 * choffs)) | Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + (0x01 + 2 * choffs)), 0, 4) << 8;
    }

    public static int ssg_registers_ch_envelope_enable(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + (0x08 + choffs)), 4, 1);
    }

    public static int ssg_registers_ch_amplitude(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + ssg_registers.m_regdata + (0x08 + choffs)), 0, 4);
    }

    /**
     * configure an override
     */
    public static void ssg_engine_override(int this_, int override) {
        st32(this_ + ssg_engine.m_override, override);
    }

    /**
     * return a reference to our interface
     */
    public static int ssg_engine_intf(int this_) {
        return ld32(this_ + ssg_engine.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int ssg_engine_regs(int this_) {
        return this_ + ssg_engine.m_regs;
    }

    /**
     * true if we are overridden
     */
    public static int ssg_engine_overridden(int this_) {
        return ld32(this_ + ssg_engine.m_override) != 0 ? 1 : 0;
    }

    /**
     * indicate the prescale has changed
     */
    public static void ssg_engine_prescale_changed(int this_) {
        int t1_ = 0;
        if (ld32(this_ + ssg_engine.m_override) != 0) {
            Fn.V_I(ld32(ld32(t1_ = ld32(this_ + ssg_engine.m_override)) + 16)).call(t1_);
        }
    }
}
