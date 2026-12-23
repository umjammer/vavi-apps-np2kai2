// ported from np2kai: cxx/vector.std

package vavi.apps.np2kai2.cxx;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.vector_unsignedchar;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * vector.std
 */
@SuppressWarnings("unused")
public final class Vector_std {

    private Vector_std() {}

    public static int vector_unsigned_char_size(int this_) {
        return ld32(this_ + vector_unsignedchar.n);
    }

    public static int vector_unsigned_char_op_index(int this_, int i) {
        return ld32(this_ + vector_unsignedchar.d) + i;
    }

    public static void vector_unsigned_char_reserve(int this_, int k) {
        if (Integer.compareUnsigned(k, ld32(this_ + vector_unsignedchar.c)) > 0) {
            st32(this_ + vector_unsignedchar.d, Libc.realloc(ld32(this_ + vector_unsignedchar.d), k * 1));
            st32(this_ + vector_unsignedchar.c, k);
        }
    }

    public static void vector_unsigned_char_resize(int this_, int k) {
        vector_unsigned_char_reserve(this_, k);
        for (int i = ld32(this_ + vector_unsignedchar.n); Integer.compareUnsigned(i, k) < 0; i++) {
            st8(ld32(this_ + vector_unsignedchar.d) + i, 0);
        }
        st32(this_ + vector_unsignedchar.n, k);
    }

    public static void vector_unsigned_char_push_back(int this_, int v) {
        if (ld32(this_ + vector_unsignedchar.n) == ld32(this_ + vector_unsignedchar.c)) {
            vector_unsigned_char_reserve(this_, ld32(this_ + vector_unsignedchar.c) != 0 ? ld32(this_ + vector_unsignedchar.c) * 2 : 16);
        }
        st8(ld32(this_ + vector_unsignedchar.d) + first(ld32(this_ + vector_unsignedchar.n), st32(this_ + vector_unsignedchar.n, ld32(this_ + vector_unsignedchar.n) + 1)), ldu8(v));
    }

    public static void vector_unsigned_char_vector(int this_) {
        st32(this_ + vector_unsignedchar.d, 0);
        st32(this_ + vector_unsignedchar.n, 0);
        st32(this_ + vector_unsignedchar.c, 0);
    }

    public static int vector_unsigned_char_vector_new(int this_) {
        vector_unsigned_char_vector(this_);
        return this_;
    }

    public static void vector_unsigned_char_dvector(int this_) {
        if (ld32(this_ + vector_unsignedchar.d) != 0) {
            Libc.free(ld32(this_ + vector_unsignedchar.d));
        }
    }

    public static int vector_unsigned_char_end(int this_) {
        return ld32(this_ + vector_unsignedchar.d) + ld32(this_ + vector_unsignedchar.n);
    }

    public static void vector_unsigned_char_insert(int this_, int arg0, int b, int e) {
        while (b != e) {
            vector_unsigned_char_push_back(this_, b++);
        }
    }
}
