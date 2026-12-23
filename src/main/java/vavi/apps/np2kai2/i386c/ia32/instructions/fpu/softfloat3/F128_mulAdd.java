// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_mulAdd.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_mulAdd.c
 */
@SuppressWarnings("unused")
public final class F128_mulAdd {

    private F128_mulAdd() {}

    public static int f128_mulAdd(int a, int b, int c, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        final int uB = fp + 16;
        long uiB64 = 0;
        long uiB0 = 0;
        final int uC = fp + 32;
        long uiC64 = 0;
        long uiC0 = 0;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
        uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
        copy(uB + ui128_f128.f, b, sw_float128_t.SIZEOF);
        uiB64 = ld64(uB + ui128_f128.ui + uint128.v64);
        uiB0 = ld64(uB + ui128_f128.ui + uint128.v0);
        copy(uC + ui128_f128.f, c, sw_float128_t.SIZEOF);
        uiC64 = ld64(uC + ui128_f128.ui + uint128.v64);
        uiC0 = ld64(uC + ui128_f128.ui + uint128.v0);
        copy(ret_, S_mulAddF128.softfloat_mulAddF128(uiA64, uiA0, uiB64, uiB0, uiC64, uiC0, 0, fp + 48), sw_float128_t.SIZEOF);
        leave(fp + 64);
        return ret_;
    }
}
