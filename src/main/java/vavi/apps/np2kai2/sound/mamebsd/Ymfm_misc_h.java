// ported from np2kai: sound/mamebsd/ymfm_misc.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.struct.ym2149;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_misc.h
 */
@SuppressWarnings("unused")
public final class Ymfm_misc_h {

    private Ymfm_misc_h() {}

    public static final int ym2149_OUTPUTS = Ymfm_ssg_h.ssg_engine_OUTPUTS;
    public static final int ym2149_SSG_OUTPUTS = Ymfm_ssg_h.ssg_engine_OUTPUTS;

    /**
     * configuration
     */
    public static void ym2149_ssg_override(int this_, int intf) {
        Ymfm_ssg_h.ssg_engine_override(this_ + ym2149.m_ssg, intf);
    }

    /**
     * pass-through helpers
     */
    public static int ym2149_sample_rate(int this_, int input_clock) {
        return Integer.divideUnsigned(Integer.divideUnsigned(input_clock, Ymfm_ssg_h.ssg_engine_CLOCK_DIVIDER), 8);
    }
}
