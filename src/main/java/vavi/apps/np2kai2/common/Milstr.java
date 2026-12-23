// ported from np2kai: common/milstr.c

package vavi.apps.np2kai2.common;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * milstr.c
 */
@SuppressWarnings("unused")
public final class Milstr {

    private Milstr() {}

    public static int milutf8_charsize(int str) {
        if (lds8(str) == 0) {
            return 0;
        } else if ((lds8(str) & 0x80) == 0) {
            return 1;
        } else if ((lds8(str) & 0xe0) == 0xc0) {
            if ((lds8(str + 1) & 0xc0) == 0x80) {
                return 2;
            }
        } else if ((lds8(str) & 0xf0) == 0xe0) {
            if ((lds8(str + 1) & 0xc0) == 0x80 || (lds8(str + 2) & 0xc0) == 0x80) {
                return 3;
            }
        }
        return 0;
    }

    public static int milutf8_cmp(int str, int cmp) {
        int s = 0;
        int c = 0;
        do {
            s = lds8(str++) & 0xff;
            if ((s - 'a' & 0xff) < 26) {
                s -= 0x20;
            }
            c = lds8(cmp++) & 0xff;
            if ((c - 'a' & 0xff) < 26) {
                c -= 0x20;
            }
            if (s != c) {
                return s > c ? 1 : -1;
            }
        } while (s != 0);
        return 0;
    }

    public static int milutf8_ncmp(int str, int cmp, int maxlen) {
        int s = 0;
        int c = 0;
        do {
            s = lds8(str++) & 0xff;
            if ((s - 'a' & 0xff) < 26) {
                s -= 0x20;
            }
            c = lds8(cmp++) & 0xff;
            if ((c - 'a' & 0xff) < 26) {
                c -= 0x20;
            }
            if (s != c) {
                return s > c ? 1 : -1;
            }
            if (maxlen != 0) {
                maxlen--;
            }
        } while (s != 0 && maxlen != 0);
        return 0;
    }

    public static int milutf8_memcmp(int str, int cmp) {
        int s = 0;
        int c = 0;
        do {
            c = lds8(cmp++) & 0xff;
            if (c == 0) {
                return 0;
            }
            if ((c - 'a' & 0xff) < 26) {
                c -= 0x20;
            }
            s = lds8(str++) & 0xff;
            if ((s - 'a' & 0xff) < 26) {
                s -= 0x20;
            }
        } while (s == c);
        return s > c ? 1 : -1;
    }

    public static int milutf8_memncmp(int str, int cmp, int maxlen) {
        int s = 0;
        int c = 0;
        do {
            c = lds8(cmp++) & 0xff;
            if (c == 0) {
                return 0;
            }
            if ((c - 'a' & 0xff) < 26) {
                c -= 0x20;
            }
            s = lds8(str++) & 0xff;
            if ((s - 'a' & 0xff) < 26) {
                s -= 0x20;
            }
            if (maxlen != 0) {
                maxlen--;
            }
        } while (s == c && maxlen != 0);
        return s > c ? 1 : -1;
    }

    public static int milutf8_kanji1st(int str, int pos) {
        return (lds8(str + pos) & 0xc0) >= 0xc0 ? 1 : 0;
    }

    public static int milutf8_kanji2nd(int str, int pos) {
        return (lds8(str + pos) & 0xc0) == 0x80 ? 1 : 0;
    }

    public static void milutf8_ncpy(int dst, int src, int maxlen) {
        int i = 0;
        if (maxlen != 0) {
            maxlen--;
            for (i = 0; Integer.compareUnsigned(i, maxlen) < 0 && lds8(src + i) != 0; i++) {
                st8(dst + i, lds8(src + i));
            }
            st8(dst + i, 0);
            if (i != 0) {
                do {
                    i--;
                } while (i != 0 && (lds8(dst + i) & 0xc0) == 0x80);
                i += milutf8_charsize(dst + i);
                st8(dst + i, 0);
            }
        }
    }

    public static void milutf8_ncat(int dst, int src, int maxlen) {
        int i = 0;
        int j = 0;
        if (maxlen != 0) {
            maxlen--;
            for (i = 0; Integer.compareUnsigned(i, maxlen) < 0; i++) {
                if (lds8(dst + i) == 0) {
                    break;
                }
            }
            for (j = 0; Integer.compareUnsigned(i, maxlen) < 0 && lds8(src + j) != 0; i++, j++) {
                st8(dst + i, lds8(src + j));
            }
            st8(dst + i, 0);
            if (i != 0) {
                do {
                    i--;
                } while (i != 0 && (lds8(dst + i) & 0xc0) == 0x80);
                i += milutf8_charsize(dst + i);
                st8(dst + i, 0);
            }
        }
    }

    public static int milutf8_chr(int str, int c) {
        int s = 0;
        if (str != 0) {
            do {
                s = lds8(str);
                if (s == c) {
                    return str;
                }
                str++;
            } while (s != 0);
        }
        return 0;
    }

    /**
     * ---- other
     */
    public static int milstr_extendcmp(int str, int cmp) {
        int c = 0;
        int s = 0;
        do {
            while (true) {
                c = lds8(cmp++) & 0xff;
                if (c == 0) {
                    return 0;
                }
                if ((c - '0' & 0xff) < 10) {
                    break;
                }
                c |= 0x20;
                if ((c - 'a' & 0xff) < 26) {
                    break;
                }
            }
            while (true) {
                s = lds8(str++);
                if (s == 0) {
                    break;
                }
                if ((s - '0' & 0xff) < 10) {
                    break;
                }
                s |= 0x20;
                if ((s - 'a' & 0xff) < 26) {
                    break;
                }
            }
        } while (s == c);
        return s > c ? 1 : -1;
    }

    public static int milstr_nextword(int str) {
        if (str != 0) {
            while (lds8(str) > 0 && lds8(str) <= ' ') {
                str++;
            }
        }
        return str;
    }

    public static int milstr_getarg(int str, int arg, int maxarg) {
        int ret = 0;
        int p = 0;
        int quot = 0;
        while (maxarg-- != 0) {
            quot = 1 == 0 ? 1 : 0;
            while (lds8(str) > 0 && lds8(str) <= ' ') {
                str++;
            }
            if (lds8(str) == 0) {
                break;
            }
            st32(arg + ret++ * 4, str);
            p = str;
            while (lds8(str) != 0) {
                if (lds8(str) == '"') {
                    quot = quot == 0 ? 1 : 0;
                } else if (quot != 0 || lds8(str) < 0 || lds8(str) > ' ') {
                    st8(p++, lds8(str));
                } else {
                    str++;
                    break;
                }
                str++;
            }
            st8(p, 0);
        }
        return ret;
    }

    public static int milstr_solveHEX(int str) {
        int ret = 0;
        int i = 0;
        int c = 0;
        ret = 0;
        for (i = 0; i < 8; i++) {
            c = lds8(str++);
            if (c >= '0' && c <= '9') {
                c = (byte) (c - '0');
            } else if (c >= 'A' && c <= 'F') {
                c = (byte) (c - '7');
            } else if (c >= 'a' && c <= 'f') {
                c = (byte) (c - 'W');
            } else {
                break;
            }
            ret <<= 4;
            ret += c;
        }
        return ret;
    }

    public static int milstr_solveINT(int str) {
        int ret = 0;
        int minus = 0;
        int c = 0;
        ret = 0;
        minus = 1 == 0 ? 1 : 0;
        c = lds8(str);
        if (c == '+') {
            str++;
        } else if (c == '-') {
            str++;
            minus = 1 == 1 ? 1 : 0;
        }
        while (true) {
            c = lds8(str++);
            c -= '0';
            if (c >= 0 && c < 10) {
                ret *= 10;
                ret += c;
            } else {
                break;
            }
        }
        if (minus == 0) {
            return ret;
        } else {
            return 0 - ret;
        }
    }

    public static long milstr_solveINT64(int str) {
        long ret = 0;
        int minus = 0;
        int c = 0;
        ret = 0L;
        minus = 1 == 0 ? 1 : 0;
        c = lds8(str);
        if (c == '+') {
            str++;
        } else if (c == '-') {
            str++;
            minus = 1 == 1 ? 1 : 0;
        }
        while (true) {
            c = lds8(str++);
            c -= '0';
            if (c >= 0 && c < 10) {
                ret *= 10L;
                ret += (long) c;
            } else {
                break;
            }
        }
        if (minus == 0) {
            return ret;
        } else {
            return 0L - ret;
        }
    }

    public static int milstr_list(int lststr, int pos) {
        if (lststr != 0) {
            while (pos != 0) {
                pos--;
                while (lds8(lststr++) != 0) {
                }
            }
        }
        return lststr;
    }
}
