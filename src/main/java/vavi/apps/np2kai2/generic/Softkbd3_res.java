// ported from np2kai: generic/softkbd3.res

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.struct.FULLKEY;
import vavi.apps.np2kai2.struct.KEYTBL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * softkbd3.res
 */
@SuppressWarnings("unused")
public final class Softkbd3_res {

    private Softkbd3_res() {}

    /**
     * デスクトップ用 308x94 (SUPPORT_SOFTKBD == 0 / PC-9801-119)
     */
    public static final int np2kbd_bmp = alloc(3217, 4);
    public static final int keytbl = alloc(KEYTBL.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        load(np2kbd_bmp, "Softkbd3_res.np2kbd_bmp.bin", 3217);
        st8(keytbl + KEYTBL.fk + FULLKEY.left, 17);
        st8(keytbl + KEYTBL.fk + FULLKEY.keys, 13);
        st8(keytbl + KEYTBL.fk + FULLKEY.left1, 0x00);
        st8(keytbl + KEYTBL.fk + FULLKEY.left2, 0x00);
        st8(keytbl + KEYTBL.fk + FULLKEY.base, 0x01);
        st8(keytbl + KEYTBL.fk + FULLKEY.right, 0x0e);
        st8(keytbl + KEYTBL.fk + 1 * FULLKEY.SIZEOF + FULLKEY.left, 24);
        st8(keytbl + KEYTBL.fk + 1 * FULLKEY.SIZEOF + FULLKEY.keys, 12);
        st8(keytbl + KEYTBL.fk + 1 * FULLKEY.SIZEOF + FULLKEY.left1, 0x0f);
        st8(keytbl + KEYTBL.fk + 1 * FULLKEY.SIZEOF + FULLKEY.left2, 0x0f);
        st8(keytbl + KEYTBL.fk + 1 * FULLKEY.SIZEOF + FULLKEY.base, 0x10);
        st8(keytbl + KEYTBL.fk + 1 * FULLKEY.SIZEOF + FULLKEY.right, 0x1c);
        st8(keytbl + KEYTBL.fk + 2 * FULLKEY.SIZEOF + FULLKEY.left, 28);
        st8(keytbl + KEYTBL.fk + 2 * FULLKEY.SIZEOF + FULLKEY.keys, 12);
        st8(keytbl + KEYTBL.fk + 2 * FULLKEY.SIZEOF + FULLKEY.left1, 0x74);
        st8(keytbl + KEYTBL.fk + 2 * FULLKEY.SIZEOF + FULLKEY.left2, 0xf1);
        st8(keytbl + KEYTBL.fk + 2 * FULLKEY.SIZEOF + FULLKEY.base, 0x1d);
        st8(keytbl + KEYTBL.fk + 2 * FULLKEY.SIZEOF + FULLKEY.right, 0x1c);
        st8(keytbl + KEYTBL.fk + 3 * FULLKEY.SIZEOF + FULLKEY.left, 34);
        st8(keytbl + KEYTBL.fk + 3 * FULLKEY.SIZEOF + FULLKEY.keys, 11);
        st8(keytbl + KEYTBL.fk + 3 * FULLKEY.SIZEOF + FULLKEY.left1, 0x70);
        st8(keytbl + KEYTBL.fk + 3 * FULLKEY.SIZEOF + FULLKEY.left2, 0x70);
        st8(keytbl + KEYTBL.fk + 3 * FULLKEY.SIZEOF + FULLKEY.base, 0x29);
        st8(keytbl + KEYTBL.fk + 3 * FULLKEY.SIZEOF + FULLKEY.right, 0x7d);
        init8(keytbl + KEYTBL.cur0, 0x38, 0x36, 0x3a, 0x3b, 0x3d);
        init8(keytbl + KEYTBL.cur1, 0x39, 0x37, 0x3a, 0x3c, 0x3d);
        init8(keytbl + KEYTBL.ten,
                0x3e, 0x3f, 0x40, 0x41, 0x42, 0x43, 0x44, 0x45, 0x46, 0x47, 0x48, 0x49, 0x4a, 0x4b, 0x4c, 0x4d,
                0x4e, 0x4f, 0x50, 0x1c);
    }

    public static int getsoftkbd(int x, int y) {
        int posy = 0;
        int fk = 0;
        if (y >= 2 + 4 && y < 16 + 4) {
            x -= 2;
            if (x < 0) {
                return 0xff;
            }
            if (x < 21 - 4) {
                return x < 14 ? 0x60 : 0xff;
            }
            x -= 21 - 4;
            if (x < 42 - 21) {
                return x < 14 ? 0x61 : 0xff;
            }
            x -= 42 - 21;
            if (x < 132 - 42) {
                x /= 17;
                return x < 5 ? 0x62 + x : 0xff;
            }
            x -= 132 - 42;
            if (x < 222 - 132) {
                x /= 17;
                return x < 5 ? 0x67 + x : 0xff;
            }
            x -= 222 - 132;
            x /= 17;
            return x < 5 ? 0x52 + x : 0xff;
        }
        x -= 2;
        posy = (y - (18 + 4)) / 14;
        if (Integer.compareUnsigned(posy, 5) >= 0 || x < 0) {
            return 0xff;
        }
        if (x < 220 - 4) {
            // fullkey
            if (Integer.compareUnsigned(posy, 4) < 0) {
                fk = keytbl + KEYTBL.fk + posy * FULLKEY.SIZEOF;
                x -= ldu8(fk + FULLKEY.left);
                if (x < -14) {
                    return ldu8(fk + FULLKEY.left1);
                } else if (x < 0) {
                    return ldu8(fk + FULLKEY.left2);
                }
                x /= 14;
                if (x < ldu8(fk + FULLKEY.keys)) {
                    return ldu8(fk + FULLKEY.base) + x;
                }
                return ldu8(fk + FULLKEY.right);
            } else {
                x -= 17 - 4;
                if (x < 0) {
                    return 0xff;
                }
                x -= 14;
                if (x < 0) {
                    return 0xf2;
                }
                x -= 14;
                if (x < 0) {
                    return 0x77;
                }
                x -= 14;
                if (x < 0) {
                    return 0x73;
                }
                x -= 21;
                if (x < 0) {
                    return 0x51;
                }
                x -= 91;
                if (x < 0) {
                    return 0x34;
                }
                x -= 21;
                if (x < 0) {
                    return 0x35;
                }
                x -= 14;
                if (x < 0) {
                    return 0x78;
                }
                if (x < 14) {
                    return 0x79;
                }
            }
            return 0xff;
        }
        x -= 220 - 4;
        if (x < 252 - 220) {
            // cur
            if (x < 14) {
                return ldu8(keytbl + KEYTBL.cur0 + posy);
            } else if (x < 28) {
                return ldu8(keytbl + KEYTBL.cur1 + posy);
            }
            return 0xff;
        }
        x -= 252 - 220;
        if (x < 14 * 5) {
            // ten key
            x = x / 14;
            return ldu8(keytbl + KEYTBL.ten + (x + posy * 4));
        }
        return 0xff;
    }
}
