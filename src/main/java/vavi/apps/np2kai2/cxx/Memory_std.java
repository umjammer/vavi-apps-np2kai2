// ported from np2kai: cxx/memory.std

package vavi.apps.np2kai2.cxx;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.mamebsd.Ymfm_adpcm;
import vavi.apps.np2kai2.sound.mamebsd.Ymfm_fm_ipp;
import vavi.apps.np2kai2.sound.mamebsd.Ymfm_pcm;
import vavi.apps.np2kai2.struct.adpcm_a_channel;
import vavi.apps.np2kai2.struct.adpcm_b_channel;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_channel_opll_registers;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_operator_opll_registers;
import vavi.apps.np2kai2.struct.pcm_channel;
import vavi.apps.np2kai2.struct.unique_ptr_adpcm_a_channel;
import vavi.apps.np2kai2.struct.unique_ptr_adpcm_b_channel;
import vavi.apps.np2kai2.struct.unique_ptr_chip_wrapper_ymf262;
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
import vavi.apps.np2kai2.struct.unique_ptr_pcm_channel;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memory.std
 */
@SuppressWarnings("unused")
public final class Memory_std {

    private Memory_std() {}

    public static int operator_new(int arg0, int p) {
        return p;
    }

    public static int unique_ptr_adpcm_b_channel_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_adpcm_b_channel.p);
    }

    public static void unique_ptr_fm_channel_opl_registers_base_3_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p);
            Libc.free(t1_);
        }
    }

    public static void unique_ptr_fm_operator_opl_registers_base_3_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p);
            Libc.free(t1_);
        }
    }

    public static void unique_ptr_chip_wrapper_ymf262_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_chip_wrapper_ymf262.p, q);
    }

    public static int unique_ptr_chip_wrapper_ymf262_unique_ptr_new(int this_, int q) {
        unique_ptr_chip_wrapper_ymf262_unique_ptr(this_, q);
        return this_;
    }

    public static void unique_ptr_chip_wrapper_ymf262_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_chip_wrapper_ymf262.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_chip_wrapper_ymf262.p);
            if (t1_ != 0) Fn.V_I(ld32(ld32(t1_) + 0)).call(t1_);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_chip_wrapper_ymf262_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_chip_wrapper_ymf262.p);
    }

    public static void unique_ptr_adpcm_a_channel_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_adpcm_a_channel.p, 0);
    }

    public static int unique_ptr_adpcm_a_channel_unique_ptr_2_new(int this_) {
        unique_ptr_adpcm_a_channel_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_adpcm_a_channel_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_adpcm_a_channel.p, q);
    }

    public static int unique_ptr_adpcm_a_channel_unique_ptr_new(int this_, int q) {
        unique_ptr_adpcm_a_channel_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_adpcm_a_channel_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_adpcm_a_channel.p);
        st32(o + unique_ptr_adpcm_a_channel.p, 0);
        if (ld32(this_ + unique_ptr_adpcm_a_channel.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_adpcm_a_channel.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_adpcm_a_channel.p, q);
        return this_;
    }

    public static void unique_ptr_adpcm_a_channel_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_adpcm_a_channel.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_adpcm_a_channel.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_adpcm_a_channel_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_adpcm_a_channel.p);
    }

    public static void unique_ptr_adpcm_b_channel_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_adpcm_b_channel.p, 0);
    }

    public static int unique_ptr_adpcm_b_channel_unique_ptr_2_new(int this_) {
        unique_ptr_adpcm_b_channel_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_adpcm_b_channel_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_adpcm_b_channel.p, q);
    }

    public static int unique_ptr_adpcm_b_channel_unique_ptr_new(int this_, int q) {
        unique_ptr_adpcm_b_channel_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_adpcm_b_channel_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_adpcm_b_channel.p);
        st32(o + unique_ptr_adpcm_b_channel.p, 0);
        if (ld32(this_ + unique_ptr_adpcm_b_channel.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_adpcm_b_channel.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_adpcm_b_channel.p, q);
        return this_;
    }

    public static void unique_ptr_adpcm_b_channel_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_adpcm_b_channel.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_adpcm_b_channel.p);
            Libc.free(t1_);
        }
    }

    public static int make_unique_adpcm_a_channel_adpcm_a_engine_int_unsigned_int(int a, int a_2, int a_3, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_adpcm_a_channel_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, adpcm_a_channel.SIZEOF), Ymfm_adpcm.adpcm_a_channel_adpcm_a_channel_new(t1_, a, ld32(a_2), ld32(a_3))));
        copy(ret_, fp + 0, unique_ptr_adpcm_a_channel.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int make_unique_adpcm_b_channel_adpcm_b_engine_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_adpcm_b_channel_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, adpcm_b_channel.SIZEOF), Ymfm_adpcm.adpcm_b_channel_adpcm_b_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_adpcm_b_channel.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static void unique_ptr_pcm_channel_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_pcm_channel.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_pcm_channel.p);
            Libc.free(t1_);
        }
    }

    public static void unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p, 0);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2_new(int this_) {
        unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_1_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p, q);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_channel_opl_registers_base_1_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_channel_opl_registers_base_1_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_channel_opl_registers_base_1.p);
        st32(o + unique_ptr_fm_channel_opl_registers_base_1.p, 0);
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p, q);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_1_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_channel_opl_registers_base_1_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_1_get(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_1.p);
    }

    public static void unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p, 0);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2_new(int this_) {
        unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_1_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p, q);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_operator_opl_registers_base_1_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_1_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_operator_opl_registers_base_1.p);
        st32(o + unique_ptr_fm_operator_opl_registers_base_1.p, 0);
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p, q);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_1_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_operator_opl_registers_base_1_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_1_get(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_1.p);
    }

    public static void unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p, 0);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2_new(int this_) {
        unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_2_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p, q);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_channel_opl_registers_base_2_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_channel_opl_registers_base_2_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_channel_opl_registers_base_2.p);
        st32(o + unique_ptr_fm_channel_opl_registers_base_2.p, 0);
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p, q);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_2_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_channel_opl_registers_base_2_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_2_get(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_2.p);
    }

    public static void unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p, 0);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2_new(int this_) {
        unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_2_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p, q);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_operator_opl_registers_base_2_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_2_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_operator_opl_registers_base_2.p);
        st32(o + unique_ptr_fm_operator_opl_registers_base_2.p, 0);
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p, q);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_2_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_operator_opl_registers_base_2_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_2_get(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_2.p);
    }

    public static void unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p, 0);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2_new(int this_) {
        unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_3_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p, q);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_channel_opl_registers_base_3_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_channel_opl_registers_base_3_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_channel_opl_registers_base_3.p);
        st32(o + unique_ptr_fm_channel_opl_registers_base_3.p, 0);
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p, q);
        return this_;
    }

    public static int unique_ptr_fm_channel_opl_registers_base_3_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_3_get(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_3.p);
    }

    public static void unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p, 0);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2_new(int this_) {
        unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_3_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p, q);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_operator_opl_registers_base_3_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_3_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_operator_opl_registers_base_3.p);
        st32(o + unique_ptr_fm_operator_opl_registers_base_3.p, 0);
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p, q);
        return this_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_3_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_3_get(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_3.p);
    }

    public static void unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p, 0);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2_new(int this_) {
        unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_4_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p, q);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_channel_opl_registers_base_4_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_channel_opl_registers_base_4_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_channel_opl_registers_base_4.p);
        st32(o + unique_ptr_fm_channel_opl_registers_base_4.p, 0);
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p, q);
        return this_;
    }

    public static void unique_ptr_fm_channel_opl_registers_base_4_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_channel_opl_registers_base_4_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p);
    }

    public static int unique_ptr_fm_channel_opl_registers_base_4_get(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opl_registers_base_4.p);
    }

    public static void unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p, 0);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2_new(int this_) {
        unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_4_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p, q);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_operator_opl_registers_base_4_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_4_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_operator_opl_registers_base_4.p);
        st32(o + unique_ptr_fm_operator_opl_registers_base_4.p, 0);
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p, q);
        return this_;
    }

    public static void unique_ptr_fm_operator_opl_registers_base_4_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_operator_opl_registers_base_4_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p);
    }

    public static int unique_ptr_fm_operator_opl_registers_base_4_get(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opl_registers_base_4.p);
    }

    public static void unique_ptr_fm_channel_opll_registers_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_channel_opll_registers.p, 0);
    }

    public static int unique_ptr_fm_channel_opll_registers_unique_ptr_2_new(int this_) {
        unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_channel_opll_registers_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_channel_opll_registers.p, q);
    }

    public static int unique_ptr_fm_channel_opll_registers_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_channel_opll_registers_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_channel_opll_registers_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_channel_opll_registers.p);
        st32(o + unique_ptr_fm_channel_opll_registers.p, 0);
        if (ld32(this_ + unique_ptr_fm_channel_opll_registers.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opll_registers.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_channel_opll_registers.p, q);
        return this_;
    }

    public static void unique_ptr_fm_channel_opll_registers_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_channel_opll_registers.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_channel_opll_registers.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_channel_opll_registers_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opll_registers.p);
    }

    public static int unique_ptr_fm_channel_opll_registers_get(int this_) {
        return ld32(this_ + unique_ptr_fm_channel_opll_registers.p);
    }

    public static void unique_ptr_fm_operator_opll_registers_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_fm_operator_opll_registers.p, 0);
    }

    public static int unique_ptr_fm_operator_opll_registers_unique_ptr_2_new(int this_) {
        unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_fm_operator_opll_registers_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_fm_operator_opll_registers.p, q);
    }

    public static int unique_ptr_fm_operator_opll_registers_unique_ptr_new(int this_, int q) {
        unique_ptr_fm_operator_opll_registers_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_fm_operator_opll_registers_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_fm_operator_opll_registers.p);
        st32(o + unique_ptr_fm_operator_opll_registers.p, 0);
        if (ld32(this_ + unique_ptr_fm_operator_opll_registers.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opll_registers.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_fm_operator_opll_registers.p, q);
        return this_;
    }

    public static void unique_ptr_fm_operator_opll_registers_dunique_ptr(int this_) {
        int t1_ = 0;
        if (ld32(this_ + unique_ptr_fm_operator_opll_registers.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_fm_operator_opll_registers.p);
            Libc.free(t1_);
        }
    }

    public static int unique_ptr_fm_operator_opll_registers_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opll_registers.p);
    }

    public static int unique_ptr_fm_operator_opll_registers_get(int this_) {
        return ld32(this_ + unique_ptr_fm_operator_opll_registers.p);
    }

    public static int make_unique_fm_channel_opl_registers_base_1_fm_engine_base_opl_registers_base_1_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_channel_opl_registers_base_1_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_channel_opl_registers_base_1.SIZEOF), Ymfm_fm_ipp.fm_channel_opl_registers_base_1_fm_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_1_make_unique_fm_operator_opl_registers_base_1_fm_engine_base_opl_registers_base_1_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_operator_opl_registers_base_1_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_operator_opl_registers_base_1.SIZEOF), Ymfm_fm_ipp.fm_operator_opl_registers_base_1_fm_operator_fm_engine_base_opl_registers_base_1_unsigned_int_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int make_unique_fm_channel_opl_registers_base_2_fm_engine_base_opl_registers_base_2_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_channel_opl_registers_base_2_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_channel_opl_registers_base_2.SIZEOF), Ymfm_fm_ipp.fm_channel_opl_registers_base_2_fm_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_2_make_unique_fm_operator_opl_registers_base_2_fm_engine_base_opl_registers_base_2_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_operator_opl_registers_base_2_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_operator_opl_registers_base_2.SIZEOF), Ymfm_fm_ipp.fm_operator_opl_registers_base_2_fm_operator_fm_engine_base_opl_registers_base_2_unsigned_int_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int make_unique_fm_channel_opl_registers_base_3_fm_engine_base_opl_registers_base_3_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_channel_opl_registers_base_3_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_channel_opl_registers_base_3.SIZEOF), Ymfm_fm_ipp.fm_channel_opl_registers_base_3_fm_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_3_make_unique_fm_operator_opl_registers_base_3_fm_engine_base_opl_registers_base_3_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_operator_opl_registers_base_3_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_operator_opl_registers_base_3.SIZEOF), Ymfm_fm_ipp.fm_operator_opl_registers_base_3_fm_operator_fm_engine_base_opl_registers_base_3_unsigned_int_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int make_unique_fm_channel_opl_registers_base_4_fm_engine_base_opl_registers_base_4_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_channel_opl_registers_base_4_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_channel_opl_registers_base_4.SIZEOF), Ymfm_fm_ipp.fm_channel_opl_registers_base_4_fm_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int unique_ptr_fm_operator_opl_registers_base_4_make_unique_fm_operator_opl_registers_base_4_fm_engine_base_opl_registers_base_4_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_operator_opl_registers_base_4_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_operator_opl_registers_base_4.SIZEOF), Ymfm_fm_ipp.fm_operator_opl_registers_base_4_fm_operator_fm_engine_base_opl_registers_base_4_unsigned_int_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int make_unique_fm_channel_opll_registers_fm_engine_base_opll_registers_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_channel_opll_registers_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_channel_opll_registers.SIZEOF), Ymfm_fm_ipp.fm_channel_opll_registers_fm_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_channel_opll_registers.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int unique_ptr_fm_operator_opll_registers_make_unique_fm_operator_opll_registers_fm_engine_base_opll_registers_unsigned_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_fm_operator_opll_registers_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, fm_operator_opll_registers.SIZEOF), Ymfm_fm_ipp.fm_operator_opll_registers_fm_operator_fm_engine_base_opll_registers_unsigned_int_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_fm_operator_opll_registers.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static void unique_ptr_pcm_channel_unique_ptr_2(int this_) {
        st32(this_ + unique_ptr_pcm_channel.p, 0);
    }

    public static int unique_ptr_pcm_channel_unique_ptr_2_new(int this_) {
        unique_ptr_pcm_channel_unique_ptr_2(this_);
        return this_;
    }

    public static void unique_ptr_pcm_channel_unique_ptr(int this_, int q) {
        st32(this_ + unique_ptr_pcm_channel.p, q);
    }

    public static int unique_ptr_pcm_channel_unique_ptr_new(int this_, int q) {
        unique_ptr_pcm_channel_unique_ptr(this_, q);
        return this_;
    }

    public static int unique_ptr_pcm_channel_op_assign(int this_, int o) {
        int t1_ = 0;
        int q = ld32(o + unique_ptr_pcm_channel.p);
        st32(o + unique_ptr_pcm_channel.p, 0);
        if (ld32(this_ + unique_ptr_pcm_channel.p) != 0) {
            t1_ = ld32(this_ + unique_ptr_pcm_channel.p);
            Libc.free(t1_);
        }
        st32(this_ + unique_ptr_pcm_channel.p, q);
        return this_;
    }

    public static int unique_ptr_pcm_channel_op_arrow(int this_) {
        return ld32(this_ + unique_ptr_pcm_channel.p);
    }

    public static int make_unique_pcm_channel_pcm_engine_int(int a, int a_2, int ret_) {
        final int fp = enter(16);
        int t1_ = 0;
        unique_ptr_pcm_channel_unique_ptr(fp + 0, last(t1_ = Libc.calloc(1, pcm_channel.SIZEOF), Ymfm_pcm.pcm_channel_pcm_channel_new(t1_, a, ld32(a_2))));
        copy(ret_, fp + 0, unique_ptr_pcm_channel.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}
