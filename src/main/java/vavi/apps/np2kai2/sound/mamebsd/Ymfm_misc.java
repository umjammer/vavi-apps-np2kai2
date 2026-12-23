// ported from np2kai: sound/mamebsd/ymfm_misc.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.struct.ym2149;
import vavi.apps.np2kai2.struct.ymfm_output_3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_misc.cpp
 */
@SuppressWarnings("unused")
public final class Ymfm_misc {

    private Ymfm_misc() {}

    /**
     * YM2149
     * ym2149 - constructor
     */
    public static void ym2149_ym2149(int this_, int intf) {
        st8(this_ + ym2149.m_address, 0);
        Ymfm_ssg.ssg_engine_ssg_engine(this_ + ym2149.m_ssg, intf);
    }

    public static int ym2149_ym2149_new(int this_, int intf) {
        ym2149_ym2149(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void ym2149_reset(int this_) {
        // reset the engines
        Ymfm_ssg.ssg_engine_reset(this_ + ym2149.m_ssg);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ym2149_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + ym2149.m_address);
        Ymfm_ssg.ssg_engine_save_restore(this_ + ym2149.m_ssg, state);
    }

    /**
     * read_data - read the data register
     */
    public static int ym2149_read_data(int this_) {
        return Ymfm_ssg.ssg_engine_read(this_ + ym2149.m_ssg, ldu8(this_ + ym2149.m_address) & 0x0f);
    }

    /**
     * read - handle a read from the device
     */
    public static int ym2149_read(int this_, int offset) {
        int result = 0xff;
        switch (offset & 3) {
        case 0:
            break;
        case 1:
            break;
        case 2:
            break;
        case 3:
            result = ym2149_read_data(this_);
            break;
        }
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void ym2149_write_address(int this_, int data) {
        // just set the address
        st8(this_ + ym2149.m_address, data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ym2149_write_data(int this_, int data) {
        Ymfm_ssg.ssg_engine_write(this_ + ym2149.m_ssg, ldu8(this_ + ym2149.m_address) & 0x0f, data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ym2149_write(int this_, int offset, int data) {
        switch (offset & 3) {
        case 0:
            ym2149_write_address(this_, data);
            break;
        case 1:
            break;
        case 2:
            ym2149_write_data(this_, data);
            break;
        case 3:
            ym2149_write_address(this_, data);
            break;
        }
    }

    /**
     * generate - generate samples of SSG sound
     */
    public static void ym2149_generate(int this_, int output, int numsamples) {
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_3.SIZEOF) {
            // clock the SSG
            Ymfm_ssg.ssg_engine_clock(this_ + ym2149.m_ssg);
            // YM2149 keeps the three SSG outputs independent
            Ymfm_ssg.ssg_engine_output(this_ + ym2149.m_ssg, output);
        }
    }
}
