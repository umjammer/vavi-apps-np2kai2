// ported from np2kai: cxx/algorithm.std

package vavi.apps.np2kai2.cxx;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * algorithm.std
 */
@SuppressWarnings("unused")
public final class Algorithm_std {

    private Algorithm_std() {}

    public static int max_int(int a, int b) {
        return ld32(a) < ld32(b) ? b : a;
    }

    public static int min_unsigned_int(int a, int b) {
        return Integer.compareUnsigned(ld32(b), ld32(a)) < 0 ? b : a;
    }

    public static int copy_n_unsigned_char_const_unsigned_int_unsigned_char(int f, int n, int r) {
        for (int i = 0; Integer.compareUnsigned(i, n) < 0; i++) {
            st8(r + i, ldu8(f + i));
        }
        return r;
    }

    public static int abs(int a) {
        return a < 0 ? -a : a;
    }

    public static int fill_n_unsigned_char_unsigned_int_int(int r, int n, int v) {
        for (int i = 0; Integer.compareUnsigned(i, n) < 0; i++) {
            st8(r + i, ld32(v) & 0xff);
        }
        return r + n;
    }

    public static int min_int(int a, int b) {
        return ld32(b) < ld32(a) ? b : a;
    }
}
