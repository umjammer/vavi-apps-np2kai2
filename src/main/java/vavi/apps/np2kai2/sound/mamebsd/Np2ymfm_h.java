// ported from np2kai: sound/mamebsd/np2ymfm.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.OPL3BSD_EX;
import vavi.apps.np2kai2.struct.chip_wrapper_ymf262;
import vavi.apps.np2kai2.struct.opl3bsd;
import vavi.apps.np2kai2.struct.ymfm_output_4;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2ymfm.h
 */
@SuppressWarnings("unused")
public final class Np2ymfm_h {

    private Np2ymfm_h() {}

    public static final int fp_chip_wrapper_ymf262_dchip_wrapper = fn((Fn.V_I) Np2ymfm_h::chip_wrapper_ymf262_dchip_wrapper);

    public static void chip_wrapper_ymf262_chip_wrapper(int this_) {
        Ymfm_h.ymfm_interface_ymfm_interface(this_);
        st32(this_, Np2compatible.vt_chip_wrapper_ymf262);
        Ymfm_opl.ymf262_ymf262(this_ + chip_wrapper_ymf262.m_chip, this_);
        Ymfm_opl.ymf262_reset(this_ + chip_wrapper_ymf262.m_chip);
    }

    public static int chip_wrapper_ymf262_chip_wrapper_new(int this_) {
        chip_wrapper_ymf262_chip_wrapper(this_);
        return this_;
    }

    public static int chip_wrapper_ymf262_GetChip(int this_) {
        return this_ + chip_wrapper_ymf262.m_chip;
    }

    public static void chip_wrapper_ymf262_dchip_wrapper(int this_) {
        Ymfm_opl_h.ymf262_dymf262(this_ + chip_wrapper_ymf262.m_chip);
        Ymfm_h.ymfm_interface_dymfm_interface(this_);
    }

    public static void opl3bsd_opl3bsd(int this_) {
        int t1_ = 0;
        Memory_std.unique_ptr_chip_wrapper_ymf262_unique_ptr(this_ + opl3bsd.m_chip, last(t1_ = Libc.calloc(1, chip_wrapper_ymf262.SIZEOF), chip_wrapper_ymf262_chip_wrapper_new(t1_)));
        st32(this_ + opl3bsd.m_output, 0);
        st32(this_ + opl3bsd.m_outputlen, 0);
        fill(this_ + opl3bsd.m_data, 0, OPL3BSD_EX.SIZEOF);
        st32(this_ + opl3bsd.m_outputlen, 4096);
        st32(this_ + opl3bsd.m_output, Libc.calloc(ld32(this_ + opl3bsd.m_outputlen), ymfm_output_4.SIZEOF));
    }

    public static int opl3bsd_opl3bsd_new(int this_) {
        opl3bsd_opl3bsd(this_);
        return this_;
    }

    public static void opl3bsd_dopl3bsd(int this_) {
        int t1_ = 0;
        if (ld32(this_ + opl3bsd.m_output) != 0) {
            t1_ = ld32(this_ + opl3bsd.m_output);
            Libc.free(t1_);
        }
        Memory_std.unique_ptr_chip_wrapper_ymf262_dunique_ptr(this_ + opl3bsd.m_chip);
    }
}
