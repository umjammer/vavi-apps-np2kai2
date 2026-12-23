// ported from np2kai: codecnv/tcswap32.c

package vavi.apps.np2kai2.codecnv;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * tcswap32.c
 */
@SuppressWarnings("unused")
public final class Tcswap32 {

    private Tcswap32() {}

    public static void textcnv_swapendian32(int buf, int leng) {
        int p = 0;
        int tmp0 = 0;
        int tmp1 = 0;
        p = buf;
        while (leng != 0) {
            tmp0 = ldu8(p);
            tmp1 = ldu8(p + 1);
            st8(p, ldu8(p + 3));
            st8(p + 1, ldu8(p + 2));
            st8(p + 2, tmp1);
            st8(p + 3, tmp0);
            p += 4;
            leng--;
        }
    }
}
