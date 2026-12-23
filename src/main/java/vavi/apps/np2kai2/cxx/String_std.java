// ported from np2kai: cxx/string.std

package vavi.apps.np2kai2.cxx;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.string;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * string.std
 */
@SuppressWarnings("unused")
public final class String_std {

    private String_std() {}

    public static void string_string_2(int this_) {
        st8(this_ + string.b, 0);
    }

    public static int string_string_2_new(int this_) {
        string_string_2(this_);
        return this_;
    }

    public static void string_string(int this_, int s) {
        Libc.strncpy(this_ + string.b, s, 255);
        st8(this_ + string.b + 255, 0);
    }

    public static int string_string_new(int this_, int s) {
        string_string(this_, s);
        return this_;
    }

    public static int string_c_str(int this_) {
        return this_ + string.b;
    }
}
