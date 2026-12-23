// ported from np2kai: codecnv/tcswap16.c

package vavi.apps.np2kai2.codecnv;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * tcswap16.c
 */
@SuppressWarnings("unused")
public final class Tcswap16 {

    private Tcswap16() {}

    public static void textcnv_swapendian16(int buf, int leng) {
        int p = 0;
        int tmp = 0;
        p = buf;
        while (leng != 0) {
            tmp = ldu8(p);
            st8(p, ldu8(p + 1));
            st8(p + 1, tmp);
            p += 2;
            leng--;
        }
    }
}
