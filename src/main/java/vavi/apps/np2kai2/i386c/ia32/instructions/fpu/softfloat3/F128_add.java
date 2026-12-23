// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/f128_add.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.sw_float128_t;
import vavi.apps.np2kai2.struct.ui128_f128;
import vavi.apps.np2kai2.struct.uint128;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * f128_add.c
 */
@SuppressWarnings("unused")
public final class F128_add {

    private F128_add() {}

    public static int f128_add(int a, int b, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        long uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        final int uB = fp + 16;
        long uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        copy(uA + ui128_f128.f, a, sw_float128_t.SIZEOF);
        uiA64 = ld64(uA + ui128_f128.ui + uint128.v64);
        uiA0 = ld64(uA + ui128_f128.ui + uint128.v0);
        signA = uiA64 >>> 63 != 0 ? 1 : 0;
        copy(uB + ui128_f128.f, b, sw_float128_t.SIZEOF);
        uiB64 = ld64(uB + ui128_f128.ui + uint128.v64);
        uiB0 = ld64(uB + ui128_f128.ui + uint128.v0);
        signB = uiB64 >>> 63 != 0 ? 1 : 0;
        if (signA == signB) {
            copy(ret_, S_addMagsF128.softfloat_addMagsF128(uiA64, uiA0, uiB64, uiB0, signA, fp + 32), sw_float128_t.SIZEOF);
            leave(fp + 64);
            return ret_;
        } else {
            copy(ret_, S_subMagsF128.softfloat_subMagsF128(uiA64, uiA0, uiB64, uiB0, signA, fp + 48), sw_float128_t.SIZEOF);
            leave(fp + 64);
            return ret_;
        }
    }
}
