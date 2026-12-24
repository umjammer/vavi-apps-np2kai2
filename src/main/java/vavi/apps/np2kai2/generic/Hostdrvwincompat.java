// ported from np2kai: generic/hostdrvwincompat.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.codecnv.Sjisucs2;
import vavi.apps.np2kai2.codecnv.Ucs2sjis;
import vavi.apps.np2kai2.codecnv.Ucs2utf8;
import vavi.apps.np2kai2.codecnv.Utf8ucs2;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.BY_HANDLE_FILE_INFORMATION;
import vavi.apps.np2kai2.struct.FILETIME;
import vavi.apps.np2kai2.struct.HDRVWIN_ATTRMETA;
import vavi.apps.np2kai2.struct.HDRVWIN_HANDLE;
import vavi.apps.np2kai2.struct.HDRVWIN_HANDLE_anon;
import vavi.apps.np2kai2.struct.HDRVWIN_LOCK;
import vavi.apps.np2kai2.struct.LARGE_INTEGER;
import vavi.apps.np2kai2.struct.ULARGE_INTEGER;
import vavi.apps.np2kai2.struct.WIN32_FILE_ATTRIBUTE_DATA;
import vavi.apps.np2kai2.struct.WIN32_FIND_DATAW;
import vavi.apps.np2kai2.struct.dirent;
import vavi.apps.np2kai2.struct.stat;
import vavi.apps.np2kai2.struct.statvfs;
import vavi.apps.np2kai2.struct.timespec;
import vavi.apps.np2kai2.struct.tm;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hostdrvwincompat.c
 */
@SuppressWarnings("unused")
public final class Hostdrvwincompat {

    private Hostdrvwincompat() {}

    public static int s_lastError;
    public static final int s_handles = alloc(4, 4);
    public static final int s_attrmeta = alloc(4, 4);

    static final int s_0 = cstr(".");
    static final int s_1 = cstr("..");
    static final int s_2 = cstr("/");
    static final int s_3 = cstr("/%s");
    static final int s_4 = cstr("%s/%s");
    static final int s_5 = cstr(".\000\000");
    static final int s_6 = cstr(".\000.\000\000");
    static final int s_7 = cstr("*\000.\000*\000\000");
    static final int s_8 = cstr("*\000\000");
    static final int s_9 = cstr("");

    public static int hd_upper16(int c) {
        if (c >= 'a' && c <= 'z') {
            return c - ('a' - 'A') & 0xffff;
        }
        return c;
    }

    public static int hd_wcslen(int s) {
        int p = s;
        if (s == 0) {
            return 0;
        }
        while (ldu16(p) != 0) {
            p += 2;
        }
        return (p - s) / 2;
    }

    public static int hd_wcscpy(int d, int s) {
        int r = d;
        while (st16((d += 2) - 2, ldu16((s += 2) - 2)) != 0) {
        }
        return r;
    }

    public static int hd_wcsncpy(int d, int s, int n) {
        int r = d;
        while (n != 0 && ldu16(s) != 0) {
            st16((d += 2) - 2, ldu16((s += 2) - 2));
            n--;
        }
        while (n != 0) {
            st16((d += 2) - 2, 0);
            n--;
        }
        return r;
    }

    public static int hd_wcscat(int d, int s) {
        int r = d;
        while (ldu16(d) != 0) {
            d += 2;
        }
        hd_wcscpy(d, s);
        return r;
    }

    public static int hd_wcscmp(int a, int b) {
        while (ldu16(a) != 0 && ldu16(a) == ldu16(b)) {
            a += 2;
            b += 2;
        }
        return ldu16(a) - ldu16(b);
    }

    public static int hd_wcsncmp(int a, int b, int n) {
        while (n != 0 && ldu16(a) != 0 && ldu16(a) == ldu16(b)) {
            a += 2;
            b += 2;
            n--;
        }
        if (n == 0) {
            return 0;
        }
        return ldu16(a) - ldu16(b);
    }

    public static int hd_wcsicmp(int a, int b) {
        int ca = 0;
        int cb = 0;
        do {
            ca = hd_upper16(ldu16((a += 2) - 2));
            cb = hd_upper16(ldu16((b += 2) - 2));
            if (ca != cb) {
                return ca - cb;
            }
        } while (ca != 0);
        return 0;
    }

    public static int hd_wcsnicmp(int a, int b, int n) {
        int ca = 0;
        int cb = 0;
        while (n-- != 0) {
            ca = hd_upper16(ldu16((a += 2) - 2));
            cb = hd_upper16(ldu16((b += 2) - 2));
            if (ca != cb) {
                return ca - cb;
            }
            if (ca == 0) {
                return 0;
            }
        }
        return 0;
    }

    public static int hd_wcschr(int s, int c) {
        while (ldu16(s) != 0) {
            if (ldu16(s) == c) {
                return s;
            }
            s += 2;
        }
        return c == 0 ? s : 0;
    }

    public static int hd_wcsrchr(int s, int c) {
        int last = 0;
        do {
            if (ldu16(s) == c) {
                last = s;
            }
        } while (ldu16((s += 2) - 2) != 0);
        return last;
    }

    public static int GetLastError() {
        return s_lastError;
    }

    public static void SetLastError(int error) {
        s_lastError = error;
    }

    public static int hd_errno_error(int e) {
        switch (e) {
        case 0:
            return 0;
        case 2:
            return 2;
        case 20:
            return 3;
        case 13:
        case 1:
        case 30:
            return 5;
        case 24:
        case 23:
            return 4;
        case 12:
            return 8;
        case 17:
            return 80;
        case 28:
            return 112;
        case 63:
            return 206;
        case 66:
            return 145;
        case 18:
            return 17;
        case 22:
            return 87;
        default:
            return 13;
        }
    }

    public static int hd_u16_to_utf8(int src, int dst, int dstSize) {
        int n = 0;
        if (src == 0 || dst == 0 || dstSize == 0) {
            return 0;
        }
        n = Ucs2utf8.codecnv_ucs2toutf8(dst, dstSize, src, 0xffffffff);
        if (n == 0 || lds8(dst + (dstSize - 1)) != 0) {
            st8(dst + (dstSize - 1), 0);
        }
        return lds8(dst) != 0 || ldu16(src) == 0 ? 1 : 0;
    }

    public static int hd_utf8_to_u16(int src, int dst, int dstChars) {
        int n = 0;
        if (src == 0 || dst == 0 || dstChars == 0) {
            return 0;
        }
        n = Utf8ucs2.codecnv_utf8toucs2(dst, dstChars, src, 0xffffffff);
        if (n == 0) {
            st16(dst, 0);
            return 0;
        }
        st16(dst + (dstChars - 1) * 2, 0);
        return 1;
    }

    public static void hd_slashes_native(int s) {
        while (lds8(s) != 0) {
            if (lds8(s) == '\\') {
                st8(s, '/');
            }
            s++;
        }
    }

    public static void hd_slashes_windows(int s) {
        while (lds8(s) != 0) {
            if (lds8(s) == '/') {
                st8(s, '\\');
            }
            s++;
        }
    }

    public static int hd_ascii_icmp(int a, int b) {
        int ca = 0;
        int cb = 0;
        for (; ; ) {
            ca = lds8(a++) & 0xff;
            cb = lds8(b++) & 0xff;
            if (ca >= 'a' && ca <= 'z') {
                ca = ca - 0x20 & 0xff;
            }
            if (cb >= 'a' && cb <= 'z') {
                cb = cb - 0x20 & 0xff;
            }
            if (ca != cb) {
                return ca - cb;
            }
            if (ca == 0) {
                return 0;
            }
        }
    }

    public static int hd_normalize_native(int src, int dst, int dstSize) {
        final int fp = enter(16384);
        final int tmp = fp + 0;
        final int parts = fp + 8192;
        int count = 0;
        int i = 0;
        int out = 0;
        int absolute = 0;
        int p = 0;
        int start = 0;
        if (src == 0 || dst == 0 || dstSize == 0 || Integer.compareUnsigned(Libc.strlen(src), 8192) >= 0) {
            leave(fp + 16384);
            return 0;
        }
        Libc.strcpy(tmp, src);
        hd_slashes_native(tmp);
        absolute = lds8(tmp) == '/' ? 1 : 0;
        p = tmp;
        while (lds8(p) != 0) {
            while (lds8(p) == '/') {
                p++;
            }
            if (lds8(p) == 0) {
                break;
            }
            start = p;
            while (lds8(p) != 0 && lds8(p) != '/') {
                p++;
            }
            if (lds8(p) != 0) {
                st8(p++, 0);
            }
            if (Libc.strcmp(start, s_0) == 0) {
                continue;
            }
            if (Libc.strcmp(start, s_1) == 0) {
                if (count != 0) {
                    count--;
                } else if (absolute == 0) {
                    st32(parts + count++ * 4, start);
                }
                continue;
            }
            st32(parts + count++ * 4, start);
        }
        if (absolute != 0) {
            if (Integer.compareUnsigned(out + 1, dstSize) >= 0) {
                leave(fp + 16384);
                return 0;
            }
            st8(dst + out++, '/');
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            int len = Libc.strlen(ld32(parts + i * 4));
            if (out != 0 && lds8(dst + (out - 1)) != '/') {
                if (Integer.compareUnsigned(out + 1, dstSize) >= 0) {
                    leave(fp + 16384);
                    return 0;
                }
                st8(dst + out++, '/');
            }
            if (Integer.compareUnsigned(out + len, dstSize) >= 0) {
                leave(fp + 16384);
                return 0;
            }
            Libc.memcpy(dst + out, ld32(parts + i * 4), len);
            out += len;
        }
        if (out == 0) {
            if (Integer.compareUnsigned(dstSize, 2) < 0) {
                leave(fp + 16384);
                return 0;
            }
            st8(dst + out++, absolute != 0 ? '/' : '.');
        }
        st8(dst + out, 0);
        leave(fp + 16384);
        return 1;
    }

    public static int hd_win16_to_native_lex(int path, int native_, int nativeSize) {
        final int fp = enter(8192);
        final int utf8 = fp + 0;
        if (hd_u16_to_utf8(path, utf8, 8192) == 0) {
            leave(fp + 8192);
            return 0;
        }
        hd_slashes_native(utf8);
        return leave(fp + 8192, hd_normalize_native(utf8, native_, nativeSize));
    }

    /**
     * Resolve an existing path with Windows-like case-insensitive fallback.
     * Exact host spelling wins.  If fallback finds more than one candidate, fail
     * rather than selecting an arbitrary file on a case-sensitive host FS.
     */
    public static int hd_resolve_native_existing_raw(int input, int out, int outSize) {
        final int fp = enter(33360);
        final int norm = fp + 0;
        final int current = fp + 8192;
        final int work = fp + 16384;
        int p = 0;
        if (hd_normalize_native(input, norm, 8192) == 0) {
            leave(fp + 33360);
            return 0;
        }
        if (Libc.strcmp(norm, s_2) == 0 || Libc.strcmp(norm, s_0) == 0) {
            if (Integer.compareUnsigned(Libc.strlen(norm), outSize) >= 0) {
                leave(fp + 33360);
                return 0;
            }
            Libc.strcpy(out, norm);
            leave(fp + 33360);
            return 1;
        }
        if (Integer.compareUnsigned(Libc.strlen(norm), 8192) >= 0) {
            leave(fp + 33360);
            return 0;
        }
        Libc.strcpy(work, norm);
        if (lds8(norm) == '/') {
            Libc.strcpy(current, s_2);
        } else {
            Libc.strcpy(current, s_0);
        }
        p = work + (lds8(norm) == '/' ? 1 : 0);
        while (lds8(p) != 0) {
            int slash = Libc.strchr(p, '/');
            final int component = fp + 24576;
            final int exact = fp + 24832;
            final int st = fp + 33024;
            int len = slash != 0 ? slash - p : Libc.strlen(p);
            if (len == 0 || Integer.compareUnsigned(len, 255) > 0) {
                SetLastError(206);
                leave(fp + 33360);
                return 0;
            }
            Libc.memcpy(component, p, len);
            st8(component + len, 0);
            if (Libc.strcmp(current, s_2) == 0) {
                Libc.snprintf(exact, 8192, s_3, va(component));
            } else {
                Libc.snprintf(exact, 8192, s_4, va(current, component));
            }
            if (Libc.lstat(exact, st) == 0) {
                if (Integer.compareUnsigned(Libc.strlen(exact), 8192) >= 0) {
                    leave(fp + 33360);
                    return 0;
                }
                Libc.strcpy(current, exact);
            } else {
                int d = Libc.opendir(current);
                int de = 0;
                final int chosen = fp + 33104;
                int matches = 0;
                if (d == 0) {
                    SetLastError(hd_errno_error(Libc.errno));
                    leave(fp + 33360);
                    return 0;
                }
                st8(chosen, 0);
                while ((de = Libc.readdir(d)) != 0) {
                    if (Libc.strcmp(de + dirent.d_name, s_0) == 0 || Libc.strcmp(de + dirent.d_name, s_1) == 0) {
                        continue;
                    }
                    if (hd_ascii_icmp(de + dirent.d_name, component) == 0) {
                        matches++;
                        if (matches == 1) {
                            Libc.strncpy(chosen, de + dirent.d_name, 256 - 1);
                            st8(chosen + 255, 0);
                        }
                    }
                }
                Libc.closedir(d);
                if (matches != 1) {
                    // A Windows namespace cannot normally contain two names that differ
                    // only by case.  On a case-sensitive host, never guess between them.
                    SetLastError(matches != 0 ? 80 : 2);
                    leave(fp + 33360);
                    return 0;
                }
                if (Libc.strcmp(current, s_2) == 0) {
                    Libc.snprintf(exact, 8192, s_3, va(chosen));
                } else {
                    Libc.snprintf(exact, 8192, s_4, va(current, chosen));
                }
                if (Integer.compareUnsigned(Libc.strlen(exact), 8192) >= 0) {
                    leave(fp + 33360);
                    return 0;
                }
                Libc.strcpy(current, exact);
            }
            if (slash == 0) {
                break;
            }
            p = slash + 1;
        }
        if (Integer.compareUnsigned(Libc.strlen(current), outSize) >= 0) {
            SetLastError(206);
            leave(fp + 33360);
            return 0;
        }
        Libc.strcpy(out, current);
        leave(fp + 33360);
        return 1;
    }

    public static int hd_resolve_existing(int path, int out, int outSize) {
        final int fp = enter(8192);
        final int native_ = fp + 0;
        if (hd_win16_to_native_lex(path, native_, 8192) == 0) {
            SetLastError(123);
            leave(fp + 8192);
            return 0;
        }
        return leave(fp + 8192, hd_resolve_native_existing_raw(native_, out, outSize));
    }

    public static int hd_resolve_for_create(int path, int out, int outSize) {
        final int fp = enter(24576);
        final int native_ = fp + 0;
        final int parent = fp + 8192;
        final int resolvedParent = fp + 16384;
        int slash = 0;
        int leaf = 0;
        if (hd_win16_to_native_lex(path, native_, 8192) == 0) {
            SetLastError(123);
            leave(fp + 24576);
            return 0;
        }
        if (hd_resolve_native_existing_raw(native_, out, outSize) != 0) {
            leave(fp + 24576);
            return 1;
        }
        if (GetLastError() != 2 && GetLastError() != 3) {
            leave(fp + 24576);
            return 0;
        }
        Libc.strncpy(parent, native_, 8192 - 1);
        st8(parent + 8191, 0);
        slash = Libc.strrchr(parent, '/');
        if (slash == 0) {
            Libc.strcpy(parent, s_0);
            leaf = native_;
        } else {
            leaf = slash + 1;
            if (slash == parent) {
                st8(slash + 1, 0);
            } else {
                st8(slash, 0);
            }
        }
        if (lds8(leaf) == 0 || Libc.strchr(leaf, '/') != 0) {
            SetLastError(123);
            leave(fp + 24576);
            return 0;
        }
        if (hd_resolve_native_existing_raw(parent, resolvedParent, 8192) == 0) {
            SetLastError(3);
            leave(fp + 24576);
            return 0;
        }
        if (Libc.strcmp(resolvedParent, s_2) == 0) {
            if (Libc.snprintf(out, outSize, s_3, va(leaf)) >= outSize) {
                leave(fp + 24576);
                return 0;
            }
        } else {
            if (Libc.snprintf(out, outSize, s_4, va(resolvedParent, leaf)) >= outSize) {
                leave(fp + 24576);
                return 0;
            }
        }
        leave(fp + 24576);
        return 1;
    }

    public static int MultiByteToWideChar(int codePage, int flags, int src, int srcLen, int dst, int dstChars) {
        int n = 0;
        if (src == 0) {
            SetLastError(87);
            return 0;
        }
        if (codePage == 1) {
            n = Sjisucs2.codecnv_sjistoucs2(dst, dst != 0 ? dstChars : 0, src, srcLen < 0 ? 0xffffffff : srcLen);
        } else {
            n = Utf8ucs2.codecnv_utf8toucs2(dst, dst != 0 ? dstChars : 0, src, srcLen < 0 ? 0xffffffff : srcLen);
        }
        if (n == 0) {
            SetLastError(13);
        } else {
            SetLastError(0);
        }
        return n;
    }

    public static int WideCharToMultiByte(int codePage, int flags, int src, int srcLen, int dst, int dstBytes, int defaultChar, int usedDefaultChar) {
        int n = 0;
        if (usedDefaultChar != 0) {
            st8(usedDefaultChar, 1 == 0 ? 1 : 0);
        }
        if (src == 0) {
            SetLastError(87);
            return 0;
        }
        if (codePage == 1) {
            n = Ucs2sjis.codecnv_ucs2tosjis(dst, dst != 0 ? dstBytes : 0, src, srcLen < 0 ? 0xffffffff : srcLen);
        } else {
            n = Ucs2utf8.codecnv_ucs2toutf8(dst, dst != 0 ? dstBytes : 0, src, srcLen < 0 ? 0xffffffff : srcLen);
        }
        if (n == 0) {
            SetLastError(13);
        } else {
            SetLastError(0);
        }
        return n;
    }

    public static int PathIsRelativeA(int path) {
        if (path == 0 || lds8(path) == 0) {
            return 1 == 1 ? 1 : 0;
        }
        if (lds8(path) == '/' || lds8(path) == '\\') {
            return 1 == 0 ? 1 : 0;
        }
        if ((lds8(path) >= 'A' && lds8(path) <= 'Z' || lds8(path) >= 'a' && lds8(path) <= 'z') && lds8(path + 1) == ':') {
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int GetFullPathNameA(int path, int size, int out, int filePart) {
        final int fp = enter(24576);
        final int native_ = fp + 0;
        final int joined = fp + 8192;
        final int cwd = fp + 16384;
        int len = 0;
        if (path == 0 || out == 0 || size == 0) {
            SetLastError(87);
            leave(fp + 24576);
            return 0;
        }
        Libc.strncpy(native_, path, 8192 - 1);
        st8(native_ + 8191, 0);
        hd_slashes_native(native_);
        if (PathIsRelativeA(native_) != 0) {
            if (Libc.getcwd(cwd, 8192) == 0) {
                SetLastError(hd_errno_error(Libc.errno));
                leave(fp + 24576);
                return 0;
            }
            if (Libc.snprintf(joined, 8192, s_4, va(cwd, native_)) >= 8192) {
                SetLastError(206);
                leave(fp + 24576);
                return 0;
            }
        } else {
            Libc.strncpy(joined, native_, 8192 - 1);
            st8(joined + 8191, 0);
        }
        if (hd_normalize_native(joined, native_, 8192) == 0) {
            SetLastError(206);
            leave(fp + 24576);
            return 0;
        }
        hd_slashes_windows(native_);
        len = Libc.strlen(native_);
        if (Integer.compareUnsigned(len + 1, size) > 0) {
            return leave(fp + 24576, len + 1);
        }
        Libc.strcpy(out, native_);
        if (filePart != 0) {
            int a = Libc.strrchr(out, '\\');
            st32(filePart, a != 0 ? a + 1 : out);
        }
        SetLastError(0);
        leave(fp + 24576);
        return len;
    }

    public static int hd_is_sep16(int c) {
        return c == '/' || c == '\\' ? 1 : 0;
    }

    public static int PathCanonicalizeW(int out, int path) {
        final int fp = enter(24576);
        final int comps = fp + 0;
        // only used to force bounds at compile time
        final int tmp = fp + 8192;
        final int parts = fp + 16384;
        int count = 0;
        int i = 0;
        int pos = 0;
        int p = 0;
        int absolute = 0;
        if (out == 0 || path == 0 || Integer.compareUnsigned(hd_wcslen(path), 4096) >= 0) {
            return leave(fp + 24576, 1 == 0 ? 1 : 0);
        }
        hd_wcscpy(tmp, path);
        absolute = hd_is_sep16(ldu16(tmp));
        p = tmp;
        while (ldu16(p) != 0) {
            int start = 0;
            while (hd_is_sep16(ldu16(p)) != 0) {
                p += 2;
            }
            if (ldu16(p) == 0) {
                break;
            }
            start = p;
            while (ldu16(p) != 0 && hd_is_sep16(ldu16(p)) == 0) {
                p += 2;
            }
            if (ldu16(p) != 0) {
                st16((p += 2) - 2, 0);
            }
            if (hd_wcscmp(start, s_5) == 0) {
                continue;
            }
            if (hd_wcscmp(start, s_6) == 0) {
                if (count != 0) {
                    count--;
                }
                continue;
            }
            st32(parts + count++ * 4, start);
        }
        if (absolute != 0) {
            st16(out + pos++ * 2, '\\');
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            int l = hd_wcslen(ld32(parts + i * 4));
            if (pos != 0 && ldu16(out + (pos - 1) * 2) != '\\') {
                st16(out + pos++ * 2, '\\');
            }
            if (Integer.compareUnsigned(pos + l, 4096) >= 0) {
                return leave(fp + 24576, 1 == 0 ? 1 : 0);
            }
            Libc.memcpy(out + pos * 2, ld32(parts + i * 4), l * 2);
            pos += l;
        }
        if (pos == 0) {
            st16(out + pos++ * 2, absolute != 0 ? '\\' : '.');
        }
        st16(out + pos * 2, 0);
        return leave(fp + 24576, 1 == 1 ? 1 : 0);
    }

    public static int PathCombineW(int out, int dir, int file) {
        final int fp = enter(8192);
        final int tmp = fp + 0;
        int dl = 0;
        int fl = 0;
        if (out == 0 || dir == 0 || file == 0) {
            return leave(fp + 8192, 1 == 0 ? 1 : 0);
        }
        if (hd_is_sep16(ldu16(file)) != 0 || ldu16(file) != 0 && ldu16(file + 2) == ':') {
            return leave(fp + 8192, PathCanonicalizeW(out, file));
        }
        dl = hd_wcslen(dir);
        fl = hd_wcslen(file);
        if (Integer.compareUnsigned(dl + fl + 2, 4096) >= 0) {
            return leave(fp + 8192, 1 == 0 ? 1 : 0);
        }
        hd_wcscpy(tmp, dir);
        if (dl != 0 && hd_is_sep16(ldu16(tmp + (dl - 1) * 2)) == 0) {
            st16(tmp + dl++ * 2, '\\');
            st16(tmp + dl * 2, 0);
        }
        hd_wcscpy(tmp + dl * 2, file);
        return leave(fp + 8192, PathCanonicalizeW(out, tmp));
    }

    public static int PathRemoveFileSpecW(int path) {
        int p = 0;
        int q = 0;
        if (path == 0 || ldu16(path) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        p = hd_wcsrchr(path, '\\');
        q = hd_wcsrchr(path, '/');
        if (q != 0 && (p == 0 || q > p)) {
            p = q;
        }
        if (p == 0) {
            return 1 == 0 ? 1 : 0;
        }
        if (p == path) {
            st16(p + 2, 0);
        } else {
            st16(p, 0);
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int hd_wildmatch(int s, int p) {
        if (hd_wcscmp(p, s_7) == 0) {
            p = s_8;
        }
        while (ldu16(p) != 0) {
            if (ldu16(p) == '*') {
                while (ldu16(p) == '*') {
                    p += 2;
                }
                if (ldu16(p) == 0) {
                    return 1;
                }
                while (ldu16(s) != 0) {
                    if (hd_wildmatch(s, p) != 0) {
                        return 1;
                    }
                    s += 2;
                }
                return hd_wildmatch(s, p);
            }
            if (ldu16(p) == '?') {
                if (ldu16(s) == 0) {
                    return 0;
                }
                p += 2;
                s += 2;
                continue;
            }
            if (hd_upper16(ldu16(p)) != hd_upper16(ldu16(s))) {
                return 0;
            }
            p += 2;
            s += 2;
        }
        return ldu16(s) == 0 ? 1 : 0;
    }

    public static int PathMatchSpecW(int name, int pattern) {
        return name != 0 && pattern != 0 && hd_wildmatch(name, pattern) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static int hd_attr_find(int path) {
        int m = 0;
        for (m = ld32(s_attrmeta); m != 0; m = ld32(m + HDRVWIN_ATTRMETA.next)) {
            if (Libc.strcmp(ld32(m + HDRVWIN_ATTRMETA.path), path) == 0) {
                return m;
            }
        }
        return 0;
    }

    public static void hd_attr_setmeta(int path, int attrs) {
        int m = hd_attr_find(path);
        int keep = attrs & (0x00000002 | 0x00000004 | 0x00000020 | 0x00000100);
        if (m == 0) {
            m = Libc.calloc(1, HDRVWIN_ATTRMETA.SIZEOF);
            if (m == 0) {
                return;
            }
            st32(m + HDRVWIN_ATTRMETA.path, Libc.strdup(path));
            if (ld32(m + HDRVWIN_ATTRMETA.path) == 0) {
                Libc.free(m);
                return;
            }
            st32(m + HDRVWIN_ATTRMETA.next, ld32(s_attrmeta));
            st32(s_attrmeta, m);
        }
        st32(m + HDRVWIN_ATTRMETA.attrs, keep);
    }

    public static void hd_attr_remove(int path) {
        int pp = s_attrmeta;
        while (ld32(pp) != 0) {
            if (Libc.strcmp(ld32(ld32(pp) + HDRVWIN_ATTRMETA.path), path) == 0) {
                int m = ld32(pp);
                st32(pp, ld32(m + HDRVWIN_ATTRMETA.next));
                Libc.free(ld32(m + HDRVWIN_ATTRMETA.path));
                Libc.free(m);
                return;
            }
            pp = ld32(pp) + HDRVWIN_ATTRMETA.next;
        }
    }

    public static void hd_attr_move(int oldp, int newp) {
        int m = hd_attr_find(oldp);
        if (m != 0) {
            int n = Libc.strdup(newp);
            if (n != 0) {
                Libc.free(ld32(m + HDRVWIN_ATTRMETA.path));
                st32(m + HDRVWIN_ATTRMETA.path, n);
            }
        }
    }

    public static void hd_unix_to_filetime(long sec, int nsec, int ft) {
        long ticks = 0;
        if (ft == 0) {
            return;
        }
        if (sec < -0x2b6109100L) {
            sec = -0x2b6109100L;
        }
        ticks = (sec + 0x2b6109100L) * 10000000L + (long) (nsec < 0 ? 0 : nsec / 100);
        st32(ft + FILETIME.dwLowDateTime, (int) ticks);
        st32(ft + FILETIME.dwHighDateTime, (int) (ticks >>> 32));
    }

    public static long hd_filetime_seconds(int ft) {
        long ticks = (ld32(ft + FILETIME.dwHighDateTime) & 0xffffffffL) << 32 | ld32(ft + FILETIME.dwLowDateTime) & 0xffffffffL;
        return Long.divideUnsigned(ticks, 10000000L) - 0x2b6109100L;
    }

    public static int hd_attrs_from_stat(int path, int st, int isLink) {
        int a = 0;
        int base = Libc.strrchr(path, '/');
        int m = 0;
        base = base != 0 ? base + 1 : path;
        if ((ld32(st + stat.st_mode) & 0170000) == 0040000) {
            a |= 0x00000010;
        } else {
            a |= 0x00000020;
        }
        if ((ld32(st + stat.st_mode) & 0200) == 0) {
            a |= 0x00000001;
        }
        if (lds8(base) == '.' && lds8(base + 1) != 0) {
            a |= 0x00000002;
        }
        if (isLink != 0) {
            a |= 0x00000400;
        }
        m = hd_attr_find(path);
        if (m != 0) {
            a = a & ~(0x00000002 | 0x00000004 | 0x00000020 | 0x00000100) | ld32(m + HDRVWIN_ATTRMETA.attrs);
        }
        if (a == 0) {
            a = 0x00000080;
        }
        return a;
    }

    public static int hd_stat_path(int path, int resolved, int resolvedSize, int st, int isLink) {
        final int fp = enter(80);
        final int lst = fp + 0;
        if (hd_resolve_existing(path, resolved, resolvedSize) == 0) {
            leave(fp + 80);
            return 0;
        }
        if (Libc.lstat(resolved, lst) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            leave(fp + 80);
            return 0;
        }
        if (isLink != 0) {
            st32(isLink, (ld32(lst + stat.st_mode) & 0170000) == 0120000 ? 1 : 0);
        }
        if (Libc.stat(resolved, st) != 0) {
            copy(st, lst, stat.SIZEOF);
        }
        leave(fp + 80);
        return 1;
    }

    public static int GetFileAttributesW(int path) {
        final int fp = enter(8288);
        final int resolved = fp + 0;
        final int st = fp + 8192;
        final int link_p = fp + 8272;
        if (hd_stat_path(path, resolved, 8192, st, link_p) == 0) {
            leave(fp + 8288);
            return 0xffffffff;
        }
        SetLastError(0);
        return leave(fp + 8288, hd_attrs_from_stat(resolved, st, ld32(link_p)));
    }

    public static int GetFileAttributesExW(int path, int infoLevel, int data) {
        final int fp = enter(8288);
        final int resolved = fp + 0;
        final int st = fp + 8192;
        final int link_p = fp + 8272;
        if (data == 0 || hd_stat_path(path, resolved, 8192, st, link_p) == 0) {
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        Libc.memset(data, 0, WIN32_FILE_ATTRIBUTE_DATA.SIZEOF);
        st32(data + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes, hd_attrs_from_stat(resolved, st, ld32(link_p)));
        hd_unix_to_filetime(ld64(st + stat.st_birthtimespec + timespec.tv_sec), ld32(st + stat.st_birthtimespec + timespec.tv_nsec), data + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime);
        hd_unix_to_filetime(ld64(st + stat.st_atime), 0, data + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime);
        hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, data + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime);
        st32(data + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeLow, (int) ld64(st + stat.st_size));
        st32(data + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeHigh, (int) (ld64(st + stat.st_size) >>> 32));
        SetLastError(0);
        return leave(fp + 8288, 1 == 1 ? 1 : 0);
    }

    public static int SetFileAttributesW(int path, int attributes) {
        final int fp = enter(8288);
        final int resolved = fp + 0;
        final int st = fp + 8192;
        final int link_p = fp + 8272;
        int mode = 0;
        if (hd_stat_path(path, resolved, 8192, st, link_p) == 0) {
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        mode = ld32(st + stat.st_mode);
        if ((attributes & 0x00000001) != 0) {
            mode &= ~0200;
        } else {
            mode |= 0200;
        }
        if (Libc.chmod(resolved, mode) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        hd_attr_setmeta(resolved, attributes);
        SetLastError(0);
        return leave(fp + 8288, 1 == 1 ? 1 : 0);
    }

    public static int CreateDirectoryW(int path, int securityAttributes) {
        final int fp = enter(8272);
        final int native_ = fp + 0;
        final int st = fp + 8192;
        if (hd_resolve_for_create(path, native_, 8192) == 0) {
            return leave(fp + 8272, 1 == 0 ? 1 : 0);
        }
        if (Libc.lstat(native_, st) == 0) {
            SetLastError(183);
            return leave(fp + 8272, 1 == 0 ? 1 : 0);
        }
        if (Libc.mkdir(native_, 0777) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 8272, 1 == 0 ? 1 : 0);
        }
        SetLastError(0);
        return leave(fp + 8272, 1 == 1 ? 1 : 0);
    }

    public static int hd_same_object(int h, int st, int path) {
        if (ld32(h + HDRVWIN_HANDLE.type) != 1) {
            return 0;
        }
        if (st != 0 && ld32(h + HDRVWIN_HANDLE.dev) == ld32(st + stat.st_dev) && ld64(h + HDRVWIN_HANDLE.ino) == ld64(st + stat.st_ino)) {
            return 1;
        }
        return path != 0 && ld32(h + HDRVWIN_HANDLE.path) != 0 && Libc.strcmp(ld32(h + HDRVWIN_HANDLE.path), path) == 0 ? 1 : 0;
    }

    public static int hd_delete_share_ok(int st, int path) {
        int h = 0;
        for (h = ld32(s_handles); h != 0; h = ld32(h + HDRVWIN_HANDLE.next)) {
            if (hd_same_object(h, st, path) != 0 && (ld32(h + HDRVWIN_HANDLE.shareMode) & 0x00000004) == 0) {
                return 0;
            }
        }
        return 1;
    }

    public static int RemoveDirectoryW(int path) {
        final int fp = enter(8288);
        final int resolved = fp + 0;
        final int st = fp + 8192;
        final int link_p = fp + 8272;
        if (hd_stat_path(path, resolved, 8192, st, link_p) == 0) {
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        if (!((ld32(st + stat.st_mode) & 0170000) == 0040000)) {
            SetLastError(3);
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        if (hd_delete_share_ok(st, resolved) == 0) {
            SetLastError(32);
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        if (Libc.rmdir(resolved) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        hd_attr_remove(resolved);
        SetLastError(0);
        return leave(fp + 8288, 1 == 1 ? 1 : 0);
    }

    public static int DeleteFileW(int path) {
        final int fp = enter(8288);
        final int resolved = fp + 0;
        final int st = fp + 8192;
        final int link_p = fp + 8272;
        if (hd_stat_path(path, resolved, 8192, st, link_p) == 0) {
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        if ((ld32(st + stat.st_mode) & 0170000) == 0040000) {
            SetLastError(5);
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        if (hd_delete_share_ok(st, resolved) == 0) {
            SetLastError(32);
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        if (Libc.unlink(resolved) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 8288, 1 == 0 ? 1 : 0);
        }
        hd_attr_remove(resolved);
        SetLastError(0);
        return leave(fp + 8288, 1 == 1 ? 1 : 0);
    }

    public static int hd_copy_file(int src, int dst, int replace) {
        final int fp = enter(65616);
        int in = 0;
        int out = 0;
        final int buf = fp + 0;
        int r = 0;
        final int st = fp + 65536;
        L1: {
            in = -1;
            out = -1;
            if ((in = Libc.open(src, 0, 0)) < 0) {
                leave(fp + 65616);
                return 0;
            }
            if (Libc.fstat(in, st) != 0) {
                Libc.close(in);
                leave(fp + 65616);
                return 0;
            }
            out = Libc.open(dst, 1 | 0x200 | 0x400 | (replace != 0 ? 0 : 0x800), va(ld32(st + stat.st_mode) & 0777));
            if (out < 0) {
                Libc.close(in);
                leave(fp + 65616);
                return 0;
            }
            while ((r = Libc.read(in, buf, 65536)) > 0) {
                int p = buf;
                int left = r;
                while (left > 0) {
                    int w = Libc.write(out, p, left);
                    if (w <= 0) {
                        break L1;
                    }
                    p += w;
                    left -= w;
                }
            }
            if (r < 0) {
                break L1;
            }
            Libc.close(in);
            if (Libc.close(out) != 0) {
                leave(fp + 65616);
                return 0;
            }
            leave(fp + 65616);
            return 1;
        }
        Libc.close(in);
        Libc.close(out);
        Libc.unlink(dst);
        leave(fp + 65616);
        return 0;
    }

    /**
     * Resolve the parent as Windows would, but preserve the requested leaf spelling.
     * This is required for case-only rename on case-sensitive host filesystems.
     */
    public static int hd_resolve_requested_leaf(int path, int out, int outSize) {
        final int fp = enter(24576);
        final int native_ = fp + 0;
        final int parent = fp + 8192;
        final int resolvedParent = fp + 16384;
        int slash = 0;
        int leaf = 0;
        if (hd_win16_to_native_lex(path, native_, 8192) == 0) {
            SetLastError(123);
            leave(fp + 24576);
            return 0;
        }
        Libc.strncpy(parent, native_, 8192 - 1);
        st8(parent + 8191, 0);
        slash = Libc.strrchr(parent, '/');
        if (slash == 0) {
            Libc.strcpy(parent, s_0);
            leaf = native_;
        } else {
            leaf = slash + 1;
            if (slash == parent) {
                st8(slash + 1, 0);
            } else {
                st8(slash, 0);
            }
        }
        if (lds8(leaf) == 0 || Libc.strchr(leaf, '/') != 0) {
            SetLastError(123);
            leave(fp + 24576);
            return 0;
        }
        if (hd_resolve_native_existing_raw(parent, resolvedParent, 8192) == 0) {
            SetLastError(3);
            leave(fp + 24576);
            return 0;
        }
        if (Libc.strcmp(resolvedParent, s_2) == 0) {
            if (Libc.snprintf(out, outSize, s_3, va(leaf)) >= outSize) {
                SetLastError(206);
                leave(fp + 24576);
                return 0;
            }
        } else {
            if (Libc.snprintf(out, outSize, s_4, va(resolvedParent, leaf)) >= outSize) {
                SetLastError(206);
                leave(fp + 24576);
                return 0;
            }
        }
        leave(fp + 24576);
        return 1;
    }

    public static void hd_update_open_paths_after_rename(int st, int newPath) {
        int h = 0;
        for (h = ld32(s_handles); h != 0; h = ld32(h + HDRVWIN_HANDLE.next)) {
            int copy = 0;
            if (ld32(h + HDRVWIN_HANDLE.type) != 1 || ld32(h + HDRVWIN_HANDLE.dev) != ld32(st + stat.st_dev) || ld64(h + HDRVWIN_HANDLE.ino) != ld64(st + stat.st_ino)) {
                continue;
            }
            copy = Libc.strdup(newPath);
            if (copy != 0) {
                Libc.free(ld32(h + HDRVWIN_HANDLE.path));
                st32(h + HDRVWIN_HANDLE.path, copy);
            }
        }
    }

    public static int MoveFileExW(int oldPath, int newPath, int flags) {
        final int fp = enter(32944);
        final int oldp = fp + 0;
        final int newp = fp + 8192;
        final int requested = fp + 16384;
        final int resolved = fp + 24576;
        final int oldst = fp + 32768;
        final int newst = fp + 32848;
        final int link_p = fp + 32928;
        int newExists = 0;
        if (hd_stat_path(oldPath, oldp, 8192, oldst, link_p) == 0) {
            return leave(fp + 32944, 1 == 0 ? 1 : 0);
        }
        if (hd_delete_share_ok(oldst, oldp) == 0) {
            SetLastError(32);
            return leave(fp + 32944, 1 == 0 ? 1 : 0);
        }
        if (hd_resolve_requested_leaf(newPath, requested, 8192) == 0) {
            return leave(fp + 32944, 1 == 0 ? 1 : 0);
        }
        // Prefer exact requested spelling.  Otherwise resolve case-insensitively. If
        // that unique case-insensitive match is the source itself, keep the requested
        // leaf so POSIX rename() performs the Windows-compatible case-only rename.
        if (Libc.lstat(requested, newst) == 0) {
            Libc.strncpy(newp, requested, 8192 - 1);
            st8(newp + 8191, 0);
            newExists = 1;
        } else if (hd_resolve_existing(newPath, resolved, 8192) != 0) {
            if (Libc.lstat(resolved, newst) != 0) {
                SetLastError(hd_errno_error(Libc.errno));
                return leave(fp + 32944, 1 == 0 ? 1 : 0);
            }
            if (ld32(newst + stat.st_dev) == ld32(oldst + stat.st_dev) && ld64(newst + stat.st_ino) == ld64(oldst + stat.st_ino) && Libc.strcmp(resolved, requested) != 0) {
                Libc.strncpy(newp, requested, 8192 - 1);
                st8(newp + 8191, 0);
                newExists = 0;
            } else {
                Libc.strncpy(newp, resolved, 8192 - 1);
                st8(newp + 8191, 0);
                newExists = 1;
            }
        } else {
            if (GetLastError() != 2 && GetLastError() != 3) {
                return leave(fp + 32944, 1 == 0 ? 1 : 0);
            }
            Libc.strncpy(newp, requested, 8192 - 1);
            st8(newp + 8191, 0);
        }
        if (newExists != 0) {
            if (ld32(newst + stat.st_dev) == ld32(oldst + stat.st_dev) && ld64(newst + stat.st_ino) == ld64(oldst + stat.st_ino) && Libc.strcmp(oldp, newp) == 0) {
                SetLastError(183);
                return leave(fp + 32944, 1 == 0 ? 1 : 0);
            }
            if ((flags & 0x00000001) == 0) {
                SetLastError(183);
                return leave(fp + 32944, 1 == 0 ? 1 : 0);
            }
            if (hd_delete_share_ok(newst, newp) == 0) {
                SetLastError(32);
                return leave(fp + 32944, 1 == 0 ? 1 : 0);
            }
        }
        if (Libc.rename(oldp, newp) == 0) {
            hd_attr_move(oldp, newp);
            hd_update_open_paths_after_rename(oldst, newp);
            SetLastError(0);
            return leave(fp + 32944, 1 == 1 ? 1 : 0);
        }
        if (Libc.errno == 18 && (flags & 0x00000002) != 0 && (ld32(oldst + stat.st_mode) & 0170000) == 0100000) {
            if (hd_copy_file(oldp, newp, (flags & 0x00000001) != 0 ? 1 : 0) != 0 && Libc.unlink(oldp) == 0) {
                hd_attr_move(oldp, newp);
                SetLastError(0);
                return leave(fp + 32944, 1 == 1 ? 1 : 0);
            }
        }
        SetLastError(hd_errno_error(Libc.errno));
        return leave(fp + 32944, 1 == 0 ? 1 : 0);
    }

    public static int MoveFileW(int oldPath, int newPath) {
        return MoveFileExW(oldPath, newPath, 0);
    }

    public static int hd_access_read(int a) {
        return (a & (0x80000000 | 0x20000000)) != 0 ? 1 : 0;
    }

    public static int hd_access_write(int a) {
        return (a & 0x40000000) != 0 ? 1 : 0;
    }

    public static int hd_access_delete(int a) {
        return (a & 0x00010000) != 0 ? 1 : 0;
    }

    public static int hd_share_compatible(int st, int path, int access, int share) {
        int h = 0;
        for (h = ld32(s_handles); h != 0; h = ld32(h + HDRVWIN_HANDLE.next)) {
            if (hd_same_object(h, st, path) == 0) {
                continue;
            }
            if (hd_access_read(access) != 0 && (ld32(h + HDRVWIN_HANDLE.shareMode) & 0x00000001) == 0) {
                return 0;
            }
            if (hd_access_write(access) != 0 && (ld32(h + HDRVWIN_HANDLE.shareMode) & 0x00000002) == 0) {
                return 0;
            }
            if (hd_access_delete(access) != 0 && (ld32(h + HDRVWIN_HANDLE.shareMode) & 0x00000004) == 0) {
                return 0;
            }
            if (hd_access_read(ld32(h + HDRVWIN_HANDLE.desiredAccess)) != 0 && (share & 0x00000001) == 0) {
                return 0;
            }
            if (hd_access_write(ld32(h + HDRVWIN_HANDLE.desiredAccess)) != 0 && (share & 0x00000002) == 0) {
                return 0;
            }
            if (hd_access_delete(ld32(h + HDRVWIN_HANDLE.desiredAccess)) != 0 && (share & 0x00000004) == 0) {
                return 0;
            }
        }
        return 1;
    }

    public static void hd_register_handle(int h) {
        st32(h + HDRVWIN_HANDLE.next, ld32(s_handles));
        st32(s_handles, h);
    }

    public static void hd_unregister_handle(int h) {
        int pp = s_handles;
        while (ld32(pp) != 0) {
            if (ld32(pp) == h) {
                st32(pp, ld32(h + HDRVWIN_HANDLE.next));
                return;
            }
            pp = ld32(pp) + HDRVWIN_HANDLE.next;
        }
    }

    public static int CreateFileW(int path, int desiredAccess, int shareMode, int securityAttributes, int creationDisposition, int flagsAndAttributes, int templateFile) {
        final int fp = enter(8272);
        final int native_ = fp + 0;
        final int st = fp + 8192;
        int exists = 0;
        int oflags = 0;
        int fd = 0;
        int isdir = 0;
        int h = 0;
        int successError = 0;
        if (path == 0) {
            SetLastError(87);
            leave(fp + 8272);
            return -1;
        }
        exists = hd_resolve_existing(path, native_, 8192);
        if (exists != 0) {
            if (Libc.stat(native_, st) != 0) {
                SetLastError(hd_errno_error(Libc.errno));
                leave(fp + 8272);
                return -1;
            }
            isdir = (ld32(st + stat.st_mode) & 0170000) == 0040000 ? 1 : 0;
        } else {
            if (creationDisposition == 3 || creationDisposition == 5) {
                if (GetLastError() == 2) {
                    SetLastError(2);
                }
                leave(fp + 8272);
                return -1;
            }
            if (hd_resolve_for_create(path, native_, 8192) == 0) {
                leave(fp + 8272);
                return -1;
            }
            Libc.memset(st, 0, stat.SIZEOF);
        }
        if (exists != 0 && creationDisposition == 1) {
            SetLastError(80);
            leave(fp + 8272);
            return -1;
        }
        if (isdir != 0 && (flagsAndAttributes & 0x02000000) == 0) {
            SetLastError(5);
            leave(fp + 8272);
            return -1;
        }
        if (exists != 0 && hd_share_compatible(st, native_, desiredAccess, shareMode) == 0) {
            SetLastError(32);
            leave(fp + 8272);
            return -1;
        }
        if (isdir != 0) {
            oflags = 0 | 0;
        } else if (hd_access_write(desiredAccess) != 0 && hd_access_read(desiredAccess) != 0) {
            oflags = 2;
        } else if (hd_access_write(desiredAccess) != 0) {
            oflags = 1;
        } else {
            oflags = 0;
        }
        switch (creationDisposition) {
        case 1:
            oflags |= 0x200 | 0x800;
            break;
        case 2:
            oflags |= 0x200 | 0x400;
            if (exists != 0) {
                successError = 183;
            }
            break;
        case 3:
            break;
        case 4:
            oflags |= 0x200;
            if (exists != 0) {
                successError = 183;
            }
            break;
        case 5:
            oflags |= 0x400;
            break;
        default:
            SetLastError(87);
            leave(fp + 8272);
            return -1;
        }
        fd = Libc.open(native_, oflags, va(0666));
        if (fd < 0) {
            SetLastError(hd_errno_error(Libc.errno));
            leave(fp + 8272);
            return -1;
        }
        if (Libc.fstat(fd, st) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            Libc.close(fd);
            leave(fp + 8272);
            return -1;
        }
        if (hd_share_compatible(st, native_, desiredAccess, shareMode) == 0) {
            Libc.close(fd);
            SetLastError(32);
            leave(fp + 8272);
            return -1;
        }
        h = Libc.calloc(1, HDRVWIN_HANDLE.SIZEOF);
        if (h == 0) {
            Libc.close(fd);
            SetLastError(8);
            leave(fp + 8272);
            return -1;
        }
        st32(h + HDRVWIN_HANDLE.type, 1);
        st32(h + HDRVWIN_HANDLE.fd, fd);
        st32(h + HDRVWIN_HANDLE.desiredAccess, desiredAccess);
        st32(h + HDRVWIN_HANDLE.shareMode, shareMode);
        st32(h + HDRVWIN_HANDLE.dev, ld32(st + stat.st_dev));
        st64(h + HDRVWIN_HANDLE.ino, ld64(st + stat.st_ino));
        st32(h + HDRVWIN_HANDLE.path, Libc.strdup(native_));
        if (ld32(h + HDRVWIN_HANDLE.path) == 0) {
            Libc.close(fd);
            Libc.free(h);
            SetLastError(8);
            leave(fp + 8272);
            return -1;
        }
        hd_register_handle(h);
        if (exists == 0 && (creationDisposition == 1 || creationDisposition == 2 || creationDisposition == 4)) {
            hd_attr_setmeta(native_, flagsAndAttributes);
        }
        SetLastError(successError);
        leave(fp + 8272);
        return h;
    }

    public static int CloseHandle(int handle) {
        int h = handle;
        int l = 0;
        int n = 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        hd_unregister_handle(h);
        for (l = ld32(h + HDRVWIN_HANDLE.locks); l != 0; l = n) {
            n = ld32(l + HDRVWIN_LOCK.next);
            Libc.free(l);
        }
        if (ld32(h + HDRVWIN_HANDLE.fd) >= 0) {
            Libc.close(ld32(h + HDRVWIN_HANDLE.fd));
        }
        Libc.free(ld32(h + HDRVWIN_HANDLE.path));
        Libc.free(h);
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int hd_io_lock_ok(int owner, long off, long len) {
        int h = 0;
        int l = 0;
        if (len == 0L) {
            return 1;
        }
        for (h = ld32(s_handles); h != 0; h = ld32(h + HDRVWIN_HANDLE.next)) {
            if (h == owner || ld32(h + HDRVWIN_HANDLE.type) != 1 || ld32(h + HDRVWIN_HANDLE.dev) != ld32(owner + HDRVWIN_HANDLE.dev) || ld64(h + HDRVWIN_HANDLE.ino) != ld64(owner + HDRVWIN_HANDLE.ino)) {
                continue;
            }
            for (l = ld32(h + HDRVWIN_HANDLE.locks); l != 0; l = ld32(l + HDRVWIN_LOCK.next)) {
                if (hd_range_overlap(off, len, ld64(l + HDRVWIN_LOCK.off), ld64(l + HDRVWIN_LOCK.len)) != 0) {
                    return 0;
                }
            }
        }
        return 1;
    }

    public static int ReadFile(int handle, int buffer, int bytesToRead, int bytesRead, int overlapped) {
        int h = handle;
        int r = 0;
        long pos = 0;
        if (bytesRead != 0) {
            st32(bytesRead, 0);
        }
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        pos = Libc.lseek(ld32(h + HDRVWIN_HANDLE.fd), 0L, 1);
        if (pos == (long) (-1)) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        if (hd_io_lock_ok(h, pos, bytesToRead & 0xffffffffL) == 0) {
            SetLastError(33);
            return 1 == 0 ? 1 : 0;
        }
        r = Libc.read(ld32(h + HDRVWIN_HANDLE.fd), buffer, bytesToRead);
        if (r < 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        if (bytesRead != 0) {
            st32(bytesRead, r);
        }
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int WriteFile(int handle, int buffer, int bytesToWrite, int bytesWritten, int overlapped) {
        int h = handle;
        int r = 0;
        long pos = 0;
        if (bytesWritten != 0) {
            st32(bytesWritten, 0);
        }
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        pos = Libc.lseek(ld32(h + HDRVWIN_HANDLE.fd), 0L, 1);
        if (pos == (long) (-1)) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        if (hd_io_lock_ok(h, pos, bytesToWrite & 0xffffffffL) == 0) {
            SetLastError(33);
            return 1 == 0 ? 1 : 0;
        }
        r = Libc.write(ld32(h + HDRVWIN_HANDLE.fd), buffer, bytesToWrite);
        if (r < 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        if (bytesWritten != 0) {
            st32(bytesWritten, r);
        }
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int hd_whence(int m) {
        return m == 0 ? 0 : m == 1 ? 1 : m == 2 ? 2 : -1;
    }

    public static int SetFilePointer(int handle, int distanceLow, int distanceHigh, int moveMethod) {
        int h = handle;
        int wh = hd_whence(moveMethod);
        long d = 0;
        long p = 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1 || wh < 0) {
            SetLastError(87);
            return 0xffffffff;
        }
        d = distanceLow & 0xffffffffL;
        if (distanceHigh != 0) {
            d |= (long) ld32(distanceHigh) << 32;
        } else {
            d = (long) distanceLow;
        }
        p = Libc.lseek(ld32(h + HDRVWIN_HANDLE.fd), d, wh);
        if (p == (long) (-1)) {
            SetLastError(hd_errno_error(Libc.errno));
            return 0xffffffff;
        }
        if (distanceHigh != 0) {
            st32(distanceHigh, (int) (p >>> 32));
        }
        SetLastError(0);
        return (int) p;
    }

    public static int SetFilePointerEx(int handle, int distance, int newPosition, int moveMethod) {
        int h = handle;
        int wh = hd_whence(moveMethod);
        long p = 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1 || wh < 0) {
            SetLastError(87);
            return 1 == 0 ? 1 : 0;
        }
        p = Libc.lseek(ld32(h + HDRVWIN_HANDLE.fd), ld64(distance + LARGE_INTEGER.QuadPart), wh);
        if (p == (long) (-1)) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        if (newPosition != 0) {
            st64(newPosition + LARGE_INTEGER.QuadPart, p);
        }
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int SetEndOfFile(int handle) {
        int h = handle;
        long p = 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        p = Libc.lseek(ld32(h + HDRVWIN_HANDLE.fd), 0L, 1);
        if (p == (long) (-1) || Libc.ftruncate(ld32(h + HDRVWIN_HANDLE.fd), p) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int FlushFileBuffers(int handle) {
        int h = handle;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        if (Libc.fsync(ld32(h + HDRVWIN_HANDLE.fd)) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return 1 == 0 ? 1 : 0;
        }
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int hd_range_overlap(long a, long al, long b, long bl) {
        long ae = al != 0 ? a + al : -1L;
        long be = bl != 0 ? b + bl : -1L;
        if (Long.compareUnsigned(ae, a) < 0) {
            ae = -1L;
        }
        if (Long.compareUnsigned(be, b) < 0) {
            be = -1L;
        }
        return Long.compareUnsigned(a, be) < 0 && Long.compareUnsigned(b, ae) < 0 ? 1 : 0;
    }

    public static int LockFile(int handle, int offsetLow, int offsetHigh, int bytesLow, int bytesHigh) {
        int h = handle;
        int o = 0;
        int l = 0;
        int n = 0;
        long off = (offsetHigh & 0xffffffffL) << 32 | offsetLow & 0xffffffffL;
        long len = (bytesHigh & 0xffffffffL) << 32 | bytesLow & 0xffffffffL;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        for (o = ld32(s_handles); o != 0; o = ld32(o + HDRVWIN_HANDLE.next)) {
            if (ld32(o + HDRVWIN_HANDLE.type) == 1 && ld32(o + HDRVWIN_HANDLE.dev) == ld32(h + HDRVWIN_HANDLE.dev) && ld64(o + HDRVWIN_HANDLE.ino) == ld64(h + HDRVWIN_HANDLE.ino)) {
                for (l = ld32(o + HDRVWIN_HANDLE.locks); l != 0; l = ld32(l + HDRVWIN_LOCK.next)) {
                    if (hd_range_overlap(off, len, ld64(l + HDRVWIN_LOCK.off), ld64(l + HDRVWIN_LOCK.len)) != 0) {
                        SetLastError(33);
                        return 1 == 0 ? 1 : 0;
                    }
                }
            }
        }
        n = Libc.malloc(HDRVWIN_LOCK.SIZEOF);
        if (n == 0) {
            SetLastError(8);
            return 1 == 0 ? 1 : 0;
        }
        st64(n + HDRVWIN_LOCK.off, off);
        st64(n + HDRVWIN_LOCK.len, len);
        st32(n + HDRVWIN_LOCK.next, ld32(h + HDRVWIN_HANDLE.locks));
        st32(h + HDRVWIN_HANDLE.locks, n);
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int UnlockFile(int handle, int offsetLow, int offsetHigh, int bytesLow, int bytesHigh) {
        int h = handle;
        int pp = 0;
        int l = 0;
        long off = (offsetHigh & 0xffffffffL) << 32 | offsetLow & 0xffffffffL;
        long len = (bytesHigh & 0xffffffffL) << 32 | bytesLow & 0xffffffffL;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        pp = h + HDRVWIN_HANDLE.locks;
        while ((l = ld32(pp)) != 0) {
            if (ld64(l + HDRVWIN_LOCK.off) == off && ld64(l + HDRVWIN_LOCK.len) == len) {
                st32(pp, ld32(l + HDRVWIN_LOCK.next));
                Libc.free(l);
                SetLastError(0);
                return 1 == 1 ? 1 : 0;
            }
            pp = l + HDRVWIN_LOCK.next;
        }
        SetLastError(33);
        return 1 == 0 ? 1 : 0;
    }

    public static int GetFileInformationByHandle(int handle, int info) {
        final int fp = enter(80);
        int h = handle;
        final int st = fp + 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1 || info == 0) {
            SetLastError(6);
            return leave(fp + 80, 1 == 0 ? 1 : 0);
        }
        if (Libc.fstat(ld32(h + HDRVWIN_HANDLE.fd), st) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 80, 1 == 0 ? 1 : 0);
        }
        Libc.memset(info, 0, BY_HANDLE_FILE_INFORMATION.SIZEOF);
        st32(info + BY_HANDLE_FILE_INFORMATION.dwFileAttributes, hd_attrs_from_stat(ld32(h + HDRVWIN_HANDLE.path) != 0 ? ld32(h + HDRVWIN_HANDLE.path) : s_9, st, 0));
        hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, info + BY_HANDLE_FILE_INFORMATION.ftCreationTime);
        hd_unix_to_filetime(ld64(st + stat.st_atime), 0, info + BY_HANDLE_FILE_INFORMATION.ftLastAccessTime);
        hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime);
        st32(info + BY_HANDLE_FILE_INFORMATION.dwVolumeSerialNumber, (int) (ld32(st + stat.st_dev) & 0xffffffffL));
        st32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeLow, (int) ld64(st + stat.st_size));
        st32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeHigh, (int) (ld64(st + stat.st_size) >>> 32));
        st32(info + BY_HANDLE_FILE_INFORMATION.nNumberOfLinks, ld32(st + stat.st_nlink));
        st32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexLow, (int) ld64(st + stat.st_ino));
        st32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexHigh, (int) (ld64(st + stat.st_ino) >>> 32));
        SetLastError(0);
        return leave(fp + 80, 1 == 1 ? 1 : 0);
    }

    public static int GetFileSizeEx(int handle, int size) {
        final int fp = enter(80);
        int h = handle;
        final int st = fp + 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1 || size == 0) {
            SetLastError(6);
            return leave(fp + 80, 1 == 0 ? 1 : 0);
        }
        if (Libc.fstat(ld32(h + HDRVWIN_HANDLE.fd), st) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 80, 1 == 0 ? 1 : 0);
        }
        st64(size + LARGE_INTEGER.QuadPart, ld64(st + stat.st_size));
        SetLastError(0);
        return leave(fp + 80, 1 == 1 ? 1 : 0);
    }

    public static int GetFileTime(int handle, int creation, int access, int writeft) {
        final int fp = enter(80);
        int h = handle;
        final int st = fp + 0;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return leave(fp + 80, 1 == 0 ? 1 : 0);
        }
        if (Libc.fstat(ld32(h + HDRVWIN_HANDLE.fd), st) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 80, 1 == 0 ? 1 : 0);
        }
        if (creation != 0) {
            hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, creation);
        }
        if (access != 0) {
            hd_unix_to_filetime(ld64(st + stat.st_atime), 0, access);
        }
        if (writeft != 0) {
            hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, writeft);
        }
        SetLastError(0);
        return leave(fp + 80, 1 == 1 ? 1 : 0);
    }

    public static int SetFileTime(int handle, int creation, int access, int writeft) {
        final int fp = enter(112);
        int h = handle;
        final int st = fp + 0;
        final int ts = fp + 80;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 1) {
            SetLastError(6);
            return leave(fp + 112, 1 == 0 ? 1 : 0);
        }
        if (Libc.fstat(ld32(h + HDRVWIN_HANDLE.fd), st) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 112, 1 == 0 ? 1 : 0);
        }
        st64(ts + timespec.tv_sec, access != 0 ? hd_filetime_seconds(access) : ld64(st + stat.st_atime));
        st32(ts + timespec.tv_nsec, 0);
        st64(ts + 1 * timespec.SIZEOF + timespec.tv_sec, writeft != 0 ? hd_filetime_seconds(writeft) : ld64(st + stat.st_mtime));
        st32(ts + 1 * timespec.SIZEOF + timespec.tv_nsec, 0);
        if (Libc.futimens(ld32(h + HDRVWIN_HANDLE.fd), ts) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 112, 1 == 0 ? 1 : 0);
        }
        SetLastError(0);
        return leave(fp + 112, 1 == 1 ? 1 : 0);
    }

    public static int hd_fill_find_data_native(int path, int name, int data) {
        final int fp = enter(160);
        final int lst = fp + 0;
        final int st = fp + 80;
        int link = 0;
        if (Libc.lstat(path, lst) != 0) {
            leave(fp + 160);
            return 0;
        }
        link = (ld32(lst + stat.st_mode) & 0170000) == 0120000 ? 1 : 0;
        if (Libc.stat(path, st) != 0) {
            copy(st, lst, stat.SIZEOF);
        }
        Libc.memset(data, 0, WIN32_FIND_DATAW.SIZEOF);
        st32(data + WIN32_FIND_DATAW.dwFileAttributes, hd_attrs_from_stat(path, st, link));
        hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, data + WIN32_FIND_DATAW.ftCreationTime);
        hd_unix_to_filetime(ld64(st + stat.st_atime), 0, data + WIN32_FIND_DATAW.ftLastAccessTime);
        hd_unix_to_filetime(ld64(st + stat.st_mtime), 0, data + WIN32_FIND_DATAW.ftLastWriteTime);
        st32(data + WIN32_FIND_DATAW.nFileSizeLow, (int) ld64(st + stat.st_size));
        st32(data + WIN32_FIND_DATAW.nFileSizeHigh, (int) (ld64(st + stat.st_size) >>> 32));
        if (hd_utf8_to_u16(name, data + WIN32_FIND_DATAW.cFileName, 8192 / 2) == 0) {
            leave(fp + 160);
            return 0;
        }
        st16(data + WIN32_FIND_DATAW.cAlternateFileName, 0);
        leave(fp + 160);
        return 1;
    }

    public static int hd_find_next_internal(int h, int data) {
        final int fp = enter(16384);
        int de = 0;
        if (ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.single) != 0) {
            if (ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.done) != 0) {
                SetLastError(18);
                leave(fp + 16384);
                return 0;
            }
            st32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.done, 1);
            return leave(fp + 16384, hd_fill_find_data_native(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, Libc.strrchr(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, '/') != 0 ? Libc.strrchr(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, '/') + 1 : h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, data));
        }
        while ((de = Libc.readdir(ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.dir))) != 0) {
            final int wname = fp + 0;
            final int full = fp + 8192;
            if (Libc.strcmp(de + dirent.d_name, s_0) == 0 || Libc.strcmp(de + dirent.d_name, s_1) == 0) {
                continue;
            }
            if (hd_utf8_to_u16(de + dirent.d_name, wname, 8192 / 2) == 0) {
                continue;
            }
            if (hd_wildmatch(wname, h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.pattern) == 0) {
                continue;
            }
            if (Libc.strcmp(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, s_2) == 0) {
                Libc.snprintf(full, 8192, s_3, va(de + dirent.d_name));
            } else {
                Libc.snprintf(full, 8192, s_4, va(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, de + dirent.d_name));
            }
            if (hd_fill_find_data_native(full, de + dirent.d_name, data) != 0) {
                SetLastError(0);
                leave(fp + 16384);
                return 1;
            }
        }
        SetLastError(18);
        leave(fp + 16384);
        return 0;
    }

    public static int FindFirstFileW(int pattern, int data) {
        final int fp = enter(32768);
        final int native_ = fp + 0;
        final int parent = fp + 8192;
        final int resolved = fp + 16384;
        int slash = 0;
        int leaf = 0;
        final int wleaf = fp + 24576;
        int h = 0;
        int wildcard = 0;
        if (pattern == 0 || data == 0 || hd_win16_to_native_lex(pattern, native_, 8192) == 0) {
            SetLastError(123);
            leave(fp + 32768);
            return -1;
        }
        slash = Libc.strrchr(native_, '/');
        if (slash == 0) {
            Libc.strcpy(parent, s_0);
            leaf = native_;
        } else {
            leaf = slash + 1;
            Libc.strncpy(parent, native_, 8192 - 1);
            st8(parent + 8191, 0);
            if (slash == native_) {
                st8(parent + 1, 0);
            } else {
                st8(parent + (slash - native_), 0);
            }
        }
        wildcard = Libc.strchr(leaf, '*') != 0 || Libc.strchr(leaf, '?') != 0 ? 1 : 0;
        h = Libc.calloc(1, HDRVWIN_HANDLE.SIZEOF);
        if (h == 0) {
            SetLastError(8);
            leave(fp + 32768);
            return -1;
        }
        st32(h + HDRVWIN_HANDLE.type, 2);
        st32(h + HDRVWIN_HANDLE.fd, -1);
        if (wildcard == 0) {
            if (hd_resolve_native_existing_raw(native_, resolved, 8192) == 0) {
                Libc.free(h);
                leave(fp + 32768);
                return -1;
            }
            Libc.strncpy(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, resolved, 8192 - 1);
            st32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.single, 1);
            st32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.done, 0);
            if (hd_find_next_internal(h, data) == 0) {
                Libc.free(h);
                leave(fp + 32768);
                return -1;
            }
        } else {
            if (hd_resolve_native_existing_raw(parent, resolved, 8192) == 0) {
                Libc.free(h);
                leave(fp + 32768);
                return -1;
            }
            if (hd_utf8_to_u16(leaf, wleaf, 8192 / 2) == 0) {
                Libc.free(h);
                SetLastError(123);
                leave(fp + 32768);
                return -1;
            }
            Libc.strncpy(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.directory, resolved, 8192 - 1);
            hd_wcsncpy(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.pattern, wleaf, 8192 / 2 - 1);
            st32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.dir, Libc.opendir(resolved));
            if (ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.dir) == 0) {
                SetLastError(hd_errno_error(Libc.errno));
                Libc.free(h);
                leave(fp + 32768);
                return -1;
            }
            if (hd_find_next_internal(h, data) == 0) {
                Libc.closedir(ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.dir));
                Libc.free(h);
                leave(fp + 32768);
                return -1;
            }
        }
        SetLastError(0);
        leave(fp + 32768);
        return h;
    }

    public static int FindNextFileW(int find, int data) {
        int h = find;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 2 || data == 0) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        return hd_find_next_internal(h, data) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static int FindClose(int find) {
        int h = find;
        if (h == 0 || h == -1 || ld32(h + HDRVWIN_HANDLE.type) != 2) {
            SetLastError(6);
            return 1 == 0 ? 1 : 0;
        }
        if (ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.dir) != 0) {
            Libc.closedir(ld32(h + HDRVWIN_HANDLE.find + HDRVWIN_HANDLE_anon.dir));
        }
        Libc.free(h);
        SetLastError(0);
        return 1 == 1 ? 1 : 0;
    }

    public static int GetDiskFreeSpaceExW(int root, int freeAvail, int total, int totalFree) {
        final int fp = enter(8224);
        final int resolved = fp + 0;
        final int v = fp + 8192;
        long fr = 0;
        if (hd_resolve_existing(root, resolved, 8192) == 0) {
            return leave(fp + 8224, 1 == 0 ? 1 : 0);
        }
        if (Libc.statvfs(resolved, v) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 8224, 1 == 0 ? 1 : 0);
        }
        fr = (ld32(v + statvfs.f_frsize) != 0 ? ld32(v + statvfs.f_frsize) : ld32(v + statvfs.f_bsize)) & 0xffffffffL;
        if (freeAvail != 0) {
            st64(freeAvail + ULARGE_INTEGER.QuadPart, ld64(v + statvfs.f_bavail) * fr);
        }
        if (total != 0) {
            st64(total + ULARGE_INTEGER.QuadPart, ld64(v + statvfs.f_blocks) * fr);
        }
        if (totalFree != 0) {
            st64(totalFree + ULARGE_INTEGER.QuadPart, ld64(v + statvfs.f_bfree) * fr);
        }
        SetLastError(0);
        return leave(fp + 8224, 1 == 1 ? 1 : 0);
    }

    public static int GetDiskFreeSpaceW(int root, int spc, int bps, int freec, int totalc) {
        final int fp = enter(8224);
        final int resolved = fp + 0;
        final int v = fp + 8192;
        long fr = 0;
        long sectors = 0;
        long f = 0;
        long t = 0;
        if (hd_resolve_existing(root, resolved, 8192) == 0) {
            return leave(fp + 8224, 1 == 0 ? 1 : 0);
        }
        if (Libc.statvfs(resolved, v) != 0) {
            SetLastError(hd_errno_error(Libc.errno));
            return leave(fp + 8224, 1 == 0 ? 1 : 0);
        }
        fr = (ld32(v + statvfs.f_frsize) != 0 ? ld32(v + statvfs.f_frsize) : ld32(v + statvfs.f_bsize)) & 0xffffffffL;
        sectors = Long.divideUnsigned(fr + 511L, 512L);
        if (sectors == 0) {
            sectors = 1L;
        }
        f = ld64(v + statvfs.f_bavail);
        t = ld64(v + statvfs.f_blocks);
        if (spc != 0) {
            st32(spc, (int) (Long.compareUnsigned(sectors, 0xffffffffL) > 0 ? 0xffffffffL : sectors));
        }
        if (bps != 0) {
            st32(bps, 512);
        }
        if (freec != 0) {
            st32(freec, (int) (Long.compareUnsigned(f, 0xffffffffL) > 0 ? 0xffffffffL : f));
        }
        if (totalc != 0) {
            st32(totalc, (int) (Long.compareUnsigned(t, 0xffffffffL) > 0 ? 0xffffffffL : t));
        }
        SetLastError(0);
        return leave(fp + 8224, 1 == 1 ? 1 : 0);
    }

    public static long hd_days_from_civil(int y, int m, int d) {
        y -= Integer.compareUnsigned(m, 2) <= 0 ? 1 : 0;
        {
            int era = (y >= 0 ? y : y - 399) / 400;
            int yoe = y - era * 400;
            int doy = Integer.divideUnsigned(153 * (m + (Integer.compareUnsigned(m, 2) > 0 ? 0xfffffffd : 9)) + 2, 5) + d - 1;
            int doe = yoe * 365 + Integer.divideUnsigned(yoe, 4) - Integer.divideUnsigned(yoe, 100) + doy;
            return (long) era * 146097L + (doe & 0xffffffffL) - 719468L;
        }
    }

    public static long hd_utc_fields_to_time(int y, int mon, int day, int hour, int min, int sec) {
        return hd_days_from_civil(y, mon, day) * 86400L + (long) (hour * 3600) + (long) (min * 60) + (long) sec;
    }

    public static int FileTimeToDosDateTime(int ft, int dosDate, int dosTime) {
        final int fp = enter(48);
        final int t_p = fp + 0;
        final int tmv = fp + 8;
        if (ft == 0 || dosDate == 0 || dosTime == 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        st64(t_p, hd_filetime_seconds(ft));
        if (Libc.gmtime_r(t_p, tmv) == 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        if (ld32(tmv + tm.tm_year) + 1900 < 1980 || ld32(tmv + tm.tm_year) + 1900 > 2107) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        st16(dosDate, (ld32(tmv + tm.tm_year) + 1900 - 1980 << 9 | ld32(tmv + tm.tm_mon) + 1 << 5 | ld32(tmv + tm.tm_mday)) & 0xffff);
        st16(dosTime, (ld32(tmv + tm.tm_hour) << 11 | ld32(tmv + tm.tm_min) << 5 | ld32(tmv + tm.tm_sec) / 2) & 0xffff);
        return leave(fp + 48, 1 == 1 ? 1 : 0);
    }

    public static int DosDateTimeToFileTime(int dosDate, int dosTime, int ft) {
        int y = 1980 + (dosDate >> 9 & 0x7f);
        int m = dosDate >> 5 & 0x0f;
        int d = dosDate & 0x1f;
        int hh = dosTime >> 11 & 0x1f;
        int mm = dosTime >> 5 & 0x3f;
        int ss = (dosTime & 0x1f) * 2;
        long t = 0;
        if (ft == 0 || m < 1 || m > 12 || d < 1 || d > 31 || hh > 23 || mm > 59 || ss > 59) {
            return 1 == 0 ? 1 : 0;
        }
        t = hd_utc_fields_to_time(y, m, d, hh, mm, ss);
        hd_unix_to_filetime(t, 0, ft);
        return 1 == 1 ? 1 : 0;
    }

    public static int FileTimeToLocalFileTime(int ft, int localft) {
        final int fp = enter(48);
        final int t_p = fp + 0;
        final int tmv = fp + 8;
        long synthetic = 0;
        if (ft == 0 || localft == 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        st64(t_p, hd_filetime_seconds(ft));
        if (Libc.localtime_r(t_p, tmv) == 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        synthetic = hd_utc_fields_to_time(ld32(tmv + tm.tm_year) + 1900, ld32(tmv + tm.tm_mon) + 1, ld32(tmv + tm.tm_mday), ld32(tmv + tm.tm_hour), ld32(tmv + tm.tm_min), ld32(tmv + tm.tm_sec));
        hd_unix_to_filetime(synthetic, 0, localft);
        return leave(fp + 48, 1 == 1 ? 1 : 0);
    }

    public static int LocalFileTimeToFileTime(int localft, int ft) {
        final int fp = enter(48);
        final int synthetic_p = fp + 0;
        final int tmv = fp + 8;
        long real = 0;
        if (localft == 0 || ft == 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        st64(synthetic_p, hd_filetime_seconds(localft));
        if (Libc.gmtime_r(synthetic_p, tmv) == 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        st32(tmv + tm.tm_isdst, -1);
        real = Libc.mktime(tmv);
        if (real == (long) (-1)) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        hd_unix_to_filetime(real, 0, ft);
        return leave(fp + 48, 1 == 1 ? 1 : 0);
    }
}
