// ported from np2kai: sdl/inputmng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.INPMNG;
import vavi.apps.np2kai2.struct.KEYBIND;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * inputmng.c
 */
@SuppressWarnings("unused")
public final class Inputmng {

    private Inputmng() {}

    public static final int inpmng = alloc(INPMNG.SIZEOF, 4);
    public static final int keybind = alloc(7 * KEYBIND.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        st32(keybind + KEYBIND.key, 82);
        st32(keybind + KEYBIND.bit, Inputmng_h.NP2_KEY_UP);
        st32(keybind + 1 * KEYBIND.SIZEOF + KEYBIND.key, 81);
        st32(keybind + 1 * KEYBIND.SIZEOF + KEYBIND.bit, Inputmng_h.NP2_KEY_DOWN);
        st32(keybind + 2 * KEYBIND.SIZEOF + KEYBIND.key, 80);
        st32(keybind + 2 * KEYBIND.SIZEOF + KEYBIND.bit, Inputmng_h.NP2_KEY_LEFT);
        st32(keybind + 3 * KEYBIND.SIZEOF + KEYBIND.key, 79);
        st32(keybind + 3 * KEYBIND.SIZEOF + KEYBIND.bit, Inputmng_h.NP2_KEY_RIGHT);
        st32(keybind + 4 * KEYBIND.SIZEOF + KEYBIND.key, 40);
        st32(keybind + 4 * KEYBIND.SIZEOF + KEYBIND.bit, Inputmng_h.KEY_ENTER);
        st32(keybind + 5 * KEYBIND.SIZEOF + KEYBIND.key, 41);
        st32(keybind + 5 * KEYBIND.SIZEOF + KEYBIND.bit, Inputmng_h.KEY_MENU);
        st32(keybind + 6 * KEYBIND.SIZEOF + KEYBIND.key, 43);
        st32(keybind + 6 * KEYBIND.SIZEOF + KEYBIND.bit, Inputmng_h.KEY_SKIP);
    }

    public static void inputmng_init() {
        int im = 0;
        im = inpmng;
        Libc.memset(im, 0, INPMNG.SIZEOF);
        st32(im + INPMNG.kbs, 7 * KEYBIND.SIZEOF / KEYBIND.SIZEOF);
        Libc.memcpy(im + INPMNG.kb, keybind, 7 * KEYBIND.SIZEOF);
    }

    public static void inputmng_keybind(int key, int bit) {
        int im = 0;
        int i = 0;
        im = inpmng;
        for (i = 0; Integer.compareUnsigned(i, ld32(im + INPMNG.kbs)) < 0; i++) {
            if (ld32(im + INPMNG.kb + i * KEYBIND.SIZEOF + KEYBIND.key) == key) {
                st32(im + INPMNG.kb + i * KEYBIND.SIZEOF + KEYBIND.bit, bit);
                return;
            }
        }
        if (Integer.compareUnsigned(ld32(im + INPMNG.kbs), 32 * KEYBIND.SIZEOF / KEYBIND.SIZEOF) < 0) {
            st32(im + INPMNG.kb + ld32(im + INPMNG.kbs) * KEYBIND.SIZEOF + KEYBIND.key, key);
            st32(im + INPMNG.kb + ld32(im + INPMNG.kbs) * KEYBIND.SIZEOF + KEYBIND.bit, bit);
            st32(im + INPMNG.kbs, ld32(im + INPMNG.kbs) + 1);
        }
    }

    public static int inputmng_getkey(int key) {
        int im = 0;
        int kb = 0;
        int kbs = 0;
        im = inpmng;
        kb = im + INPMNG.kb;
        kbs = ld32(im + INPMNG.kbs);
        while (kbs-- != 0) {
            if (ld32(kb + KEYBIND.key) == key) {
                return ld32(kb + KEYBIND.bit);
            }
            kb += KEYBIND.SIZEOF;
        }
        return 0;
    }
}
