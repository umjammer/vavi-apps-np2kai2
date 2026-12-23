// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/softfloat_types.h

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.sw_float64_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * softfloat_types.h
 */
@SuppressWarnings("unused")
public final class Softfloat_types_h {

    private Softfloat_types_h() {}

    public static void sw_float32_t_sw_float32_t(int this_, int arg0) {
        st32(this_ + sw_float32_t.v, ld32(arg0 + sw_float32_t.v));
    }

    public static int sw_float32_t_sw_float32_t_new(int this_, int arg0) {
        sw_float32_t_sw_float32_t(this_, arg0);
        return this_;
    }

    public static void sw_float64_t_sw_float64_t(int this_, int arg0) {
        st64(this_ + sw_float64_t.v, ld64(arg0 + sw_float64_t.v));
    }

    public static int sw_float64_t_sw_float64_t_new(int this_, int arg0) {
        sw_float64_t_sw_float64_t(this_, arg0);
        return this_;
    }

    public static void extFloat80M_extFloat80M_2(int this_) {
    }

    public static int extFloat80M_extFloat80M_2_new(int this_) {
        extFloat80M_extFloat80M_2(this_);
        return this_;
    }

    public static void extFloat80M_extFloat80M(int this_, int arg0) {
        st64(this_ + sw_extFloat80_t.signif, ld64(arg0 + sw_extFloat80_t.signif));
        st16(this_ + sw_extFloat80_t.signExp, ldu16(arg0 + sw_extFloat80_t.signExp));
    }

    public static int extFloat80M_extFloat80M_new(int this_, int arg0) {
        extFloat80M_extFloat80M(this_, arg0);
        return this_;
    }

    public static int extFloat80M_op_assign_2(int this_, int arg0) {
        st64(this_ + sw_extFloat80_t.signif, ld64(arg0 + sw_extFloat80_t.signif));
        st16(this_ + sw_extFloat80_t.signExp, ldu16(arg0 + sw_extFloat80_t.signExp));
        return this_;
    }

    public static int extFloat80M_op_assign(int this_, int arg0) {
        st64(this_ + sw_extFloat80_t.signif, ld64(arg0 + sw_extFloat80_t.signif));
        st16(this_ + sw_extFloat80_t.signExp, ldu16(arg0 + sw_extFloat80_t.signExp));
        return this_;
    }
}
