// ported from np2kai: common/lstarray.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._LISTARRAY;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * lstarray.c
 */
@SuppressWarnings("unused")
public final class Lstarray {

    private Lstarray() {}

    public static int listarray_new(int listsize, int maxitems) {
        int laRet = 0;
        int dwSize = 0;
        listsize = listsize + 3 & ~3;
        dwSize = _LISTARRAY.SIZEOF;
        dwSize += listsize * maxitems;
        laRet = Libc.malloc(dwSize);
        if (laRet != 0) {
            Libc.memset(laRet, 0, dwSize);
            st32(laRet + _LISTARRAY.maxitems, maxitems);
            st32(laRet + _LISTARRAY.listsize, listsize);
        }
        return laRet;
    }

    public static void listarray_clr(int laHandle) {
        while (laHandle != 0) {
            st32(laHandle + _LISTARRAY.items, 0);
            laHandle = ld32(laHandle + _LISTARRAY.laNext);
        }
    }

    public static void listarray_destroy(int laHandle) {
        int laNext = 0;
        while (laHandle != 0) {
            laNext = ld32(laHandle + _LISTARRAY.laNext);
            Libc.free(laHandle);
            laHandle = laNext;
        }
    }

    public static int listarray_getitems(int laHandle) {
        int dwRet = 0;
        dwRet = 0;
        while (laHandle != 0) {
            dwRet += ld32(laHandle + _LISTARRAY.items);
            laHandle = ld32(laHandle + _LISTARRAY.laNext);
        }
        return dwRet;
    }

    public static int listarray_append(int laHandle, int vpItem) {
        int laNext = 0;
        int p = 0;
        L1: {
            if (laHandle == 0) {
                break L1;
            }
            while (Integer.compareUnsigned(ld32(laHandle + _LISTARRAY.items), ld32(laHandle + _LISTARRAY.maxitems)) >= 0) {
                laNext = ld32(laHandle + _LISTARRAY.laNext);
                if (laNext == 0) {
                    laNext = listarray_new(ld32(laHandle + _LISTARRAY.listsize), ld32(laHandle + _LISTARRAY.maxitems));
                    if (laNext == 0) {
                        break L1;
                    }
                    st32(laHandle + _LISTARRAY.laNext, laNext);
                }
                laHandle = laNext;
            }
            p = laHandle + 1 * _LISTARRAY.SIZEOF;
            p += ld32(laHandle + _LISTARRAY.items) * ld32(laHandle + _LISTARRAY.listsize);
            if (vpItem != 0) {
                Libc.memcpy(p, vpItem, ld32(laHandle + _LISTARRAY.listsize));
            } else {
                Libc.memset(p, 0, ld32(laHandle + _LISTARRAY.listsize));
            }
            st32(laHandle + _LISTARRAY.items, ld32(laHandle + _LISTARRAY.items) + 1);
            return p;
        }
        return 0;
    }

    public static int listarray_getitem(int laHandle, int num) {
        while (laHandle != 0) {
            if (Integer.compareUnsigned(num, ld32(laHandle + _LISTARRAY.items)) < 0) {
                return laHandle + 1 * _LISTARRAY.SIZEOF + ld32(laHandle + _LISTARRAY.listsize) * num;
            }
            num -= ld32(laHandle + _LISTARRAY.items);
            laHandle = ld32(laHandle + _LISTARRAY.laNext);
        }
        return 0;
    }

    public static int listarray_getpos(int laHandle, int vpItem) {
        int pos = 0;
        int i = 0;
        pos = 0;
        while (laHandle != 0) {
            int p = laHandle + 1 * _LISTARRAY.SIZEOF;
            for (i = 0; Integer.compareUnsigned(i, ld32(laHandle + _LISTARRAY.items)) < 0; i++) {
                if (p == vpItem) {
                    return pos + i;
                }
                p += ld32(laHandle + _LISTARRAY.listsize);
            }
            pos += ld32(laHandle + _LISTARRAY.items);
            laHandle = ld32(laHandle + _LISTARRAY.laNext);
        }
        return 0xffffffff;
    }

    public static int listarray_enum(int laHandle, int cbProc, int vpArg) {
        int i = 0;
        L1: {
            if (cbProc == 0) {
                break L1;
            }
            while (laHandle != 0) {
                int p = laHandle + 1 * _LISTARRAY.SIZEOF;
                for (i = 0; Integer.compareUnsigned(i, ld32(laHandle + _LISTARRAY.items)) < 0; i++) {
                    if (Fn.I_II(cbProc).call(p, vpArg) != 0) {
                        return p;
                    }
                    p += ld32(laHandle + _LISTARRAY.listsize);
                }
                laHandle = ld32(laHandle + _LISTARRAY.laNext);
            }
        }
        return 0;
    }
}
