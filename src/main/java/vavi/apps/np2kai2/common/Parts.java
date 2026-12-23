// ported from np2kai: common/parts.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * parts.c
 */
@SuppressWarnings("unused")
public final class Parts {

    private Parts() {}

    public static int randseed = 1;

    public static final int fp_satuation_s16 = fn((Fn.V_III) Parts::satuation_s16);
    public static final int fp_satuation_s16x = fn((Fn.V_III) Parts::satuation_s16x);

    public static void rand_setseed(int seed) {
        randseed = seed;
    }

    public static int rand_get() {
        randseed = randseed * 0x343fd + 0x269ec3;
        return randseed >> 16;
    }

    public static int AdjustAfterMultiply(int value) {
        return (value / 10 << 4) + value % 10 & 0xff;
    }

    public static int AdjustBeforeDivision(int value) {
        return (value >> 4) * 10 + (value & 0xf);
    }

    public static int sjis2jis(int sjis) {
        int ret = 0;
        ret = sjis & 0xff;
        ret -= ret >>> 7;
        ret += 0x62;
        if (Integer.compareUnsigned(ret, 256) < 0) {
            ret = ret - 0xa2 & 0x1ff;
        }
        ret += 0x1f21;
        ret += (sjis & 0x3f00) << 1;
        return ret;
    }

    public static int jis2sjis(int jis) {
        int high = 0;
        int low = 0;
        low = jis & 0x7f;
        high = jis >>> 8 & 0x7f;
        low += (high & 1) - 1 & 0x5e;
        if (Integer.compareUnsigned(low, 0x60) >= 0) {
            low++;
        }
        high += 0x121;
        low += 0x1f;
        high >>>= 1;
        high ^= 0x20;
        return high << 8 | low;
    }

    public static void satuation_s16(int dst, int src, int size) {
        int data = 0;
        size >>>= 1;
        while (size-- != 0) {
            data = ld32((src += 4) - 4);
            if (data > 32767) {
                data = 32767;
            } else if (data < -32768) {
                data = -32768;
            }
            st16((dst += 2) - 2, (short) data);
        }
    }

    public static void satuation_s16x(int dst, int src, int size) {
        int data = 0;
        size >>>= 2;
        while (size-- != 0) {
            data = ld32(src);
            if (data > 32767) {
                data = 32767;
            } else if (data < -32768) {
                data = -32768;
            }
            st16(dst + 2, (short) data);
            data = ld32(src + 4);
            if (data > 32767) {
                data = 32767;
            } else if (data < -32768) {
                data = -32768;
            }
            st16(dst, (short) data);
            src += 8;
            dst += 4;
        }
    }
}
