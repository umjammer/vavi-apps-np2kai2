// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/extF80_sub.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import vavi.apps.np2kai2.struct.Anon_ExtF80_sub;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * extF80_sub.c
 */
@SuppressWarnings("unused")
public final class ExtF80_sub {

    private ExtF80_sub() {}

    public static int extF80_sub(int a, int b, int ret_) {
        final int fp = enter(64);
        final int uA = fp + 0;
        int uiA64 = 0;
        long uiA0 = 0;
        int signA = 0;
        final int uB = fp + 16;
        int uiB64 = 0;
        long uiB0 = 0;
        int signB = 0;
        copy(uA + Anon_ExtF80_sub.f, a, sw_extFloat80_t.SIZEOF);
        uiA64 = ldu16(uA + Anon_ExtF80_sub.s + sw_extFloat80_t.signExp);
        uiA0 = ld64(uA + Anon_ExtF80_sub.s + sw_extFloat80_t.signif);
        signA = (uiA64 & 0xffff) >> 15;
        copy(uB + Anon_ExtF80_sub.f, b, sw_extFloat80_t.SIZEOF);
        uiB64 = ldu16(uB + Anon_ExtF80_sub.s + sw_extFloat80_t.signExp);
        uiB0 = ld64(uB + Anon_ExtF80_sub.s + sw_extFloat80_t.signif);
        signB = (uiB64 & 0xffff) >> 15;
        if (signA == signB) {
            copy(ret_, S_subMagsExtF80.softfloat_subMagsExtF80(uiA64, uiA0, uiB64, uiB0, signA, fp + 32), sw_extFloat80_t.SIZEOF);
            leave(fp + 64);
            return ret_;
        } else {
            copy(ret_, S_addMagsExtF80.softfloat_addMagsExtF80(uiA64, uiA0, uiB64, uiB0, signA, fp + 48), sw_extFloat80_t.SIZEOF);
            leave(fp + 64);
            return ret_;
        }
    }
}
