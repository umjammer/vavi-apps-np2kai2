// ported from np2kai: generic/hostdrv9x.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.Statsave_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.i386c.ia32.Paging;
import vavi.apps.np2kai2.i386c.ia32.Paging_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.BY_HANDLE_FILE_INFORMATION;
import vavi.apps.np2kai2.struct.FILETIME;
import vavi.apps.np2kai2.struct.H9X_SF_FILES_HEADER;
import vavi.apps.np2kai2.struct.H9X_SF_FILE_RECORD;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2HOSTDRV9X_CALL;
import vavi.apps.np2kai2.struct.NP2HOSTDRV9X_CONTROL;
import vavi.apps.np2kai2.struct.NP2HOSTDRV9X_HANDLE;
import vavi.apps.np2kai2.struct.NP2HOSTDRV9X_SFCONFIG;
import vavi.apps.np2kai2.struct.NP2HOSTDRV9X_STATE;
import vavi.apps.np2kai2.struct.WIN32_FILE_ATTRIBUTE_DATA;
import vavi.apps.np2kai2.struct.WIN32_FIND_DATAW;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hostdrv9x.c
 */
@SuppressWarnings("unused")
public final class Hostdrv9x {

    private Hostdrv9x() {}

    public static final int s_h9x = alloc(NP2HOSTDRV9X_STATE.SIZEOF, 4);
    public static final int s_h9xRoot = alloc(8192, 4);
    public static int s_h9xAcc;
    public static int s_h9xUseRealCapacity;
    public static int s_h9xWin95Compat;
    public static int s_h9xFakeTotalMB;
    public static int s_h9xFakeFreeMB;
    public static final int h9x_query_fsname = alloc(7, 4);
    public static final int h9x_o7e6_command = alloc(7, 4);

    public static final int fp_h9x_i7e4 = fn((Fn.I_I) Hostdrv9x::h9x_i7e4);
    public static final int fp_h9x_i7e6 = fn((Fn.I_I) Hostdrv9x::h9x_i7e6);
    public static final int fp_h9x_o7e4 = fn((Fn.V_II) Hostdrv9x::h9x_o7e4);
    public static final int fp_h9x_o7e6 = fn((Fn.V_II) Hostdrv9x::h9x_o7e6);
    public static final int fp_hostdrv9x_bind = fn((Fn.V_) Hostdrv9x::hostdrv9x_bind);

    static final int s_0 = cstr("C\000O\000N\000\000");
    static final int s_1 = cstr("P\000R\000N\000\000");
    static final int s_2 = cstr("A\000U\000X\000\000");
    static final int s_3 = cstr("N\000U\000L\000\000");
    static final int s_4 = cstr("C\000O\000M\000\000");
    static final int s_5 = cstr("L\000P\000T\000\000");
    static final int s_6 = cstr(".\000\000");
    static final int s_7 = cstr(".\000.\000\000");
    static final int s_8 = cstr("N\000P\0002\000H\000O\000S\000T\000\000");
    static final int s_9 = cstr("H\000O\000S\000T\000F\000S\000\000");
    static final int s_10 = cstr("*\000\000");
    static final int s_11 = cstr("*\000.\000*\000\000");
    static final int s_12 = cstr("DTA-after");
    static final int s_13 = cstr("_HOSTDRIVE_");
    static final int s_14 = cstr("DTA-volume-label");
    static final int s_15 = cstr("_\000H\000O\000S\000T\000D\000R\000I\000V\000E\000_\000\000");
    static final int s_16 = cstr("DTA-before-next");
    static final int s_17 = cstr("N\000P\0002\000H\000O\000S\000T\000\\\000H\000O\000S\000T\000F\000S\000\000");
    static final int s_18 = cstr("READ");
    static final int s_19 = cstr("WRITE");
    static final int s_20 = cstr("FINDNEXT");
    static final int s_21 = cstr("SEEK");
    static final int s_22 = cstr("CLOSE");
    static final int s_23 = cstr("COMMIT");
    static final int s_24 = cstr("FILELOCKS");
    static final int s_25 = cstr("FILETIMES");
    static final int s_26 = cstr("PIPEREQUEST");
    static final int s_27 = cstr("HANDLEINFO");
    static final int s_28 = cstr("ENUMHANDLE");
    static final int s_29 = cstr("FINDCLOSE");
    static final int s_30 = cstr("CONNECT");
    static final int s_31 = cstr("DELETE");
    static final int s_32 = cstr("DIR");
    static final int s_33 = cstr("FILEATTRIB");
    static final int s_34 = cstr("FLUSH");
    static final int s_35 = cstr("GETDISKINFO");
    static final int s_36 = cstr("OPEN");
    static final int s_37 = cstr("RENAME");
    static final int s_38 = cstr("SEARCH");
    static final int s_39 = cstr("QUERY");
    static final int s_40 = cstr("DISCONNECT");
    static final int s_41 = cstr("UNCPIPEREQ");
    static final int s_42 = cstr("IOCTL16DRIVE");
    static final int s_43 = cstr("GETDISKPARMS");
    static final int s_44 = cstr("FINDOPEN");
    static final int s_45 = cstr("DASDIO");
    static final int s_46 = cstr("UNKNOWN");
    static final int s_47 = cstr("init-enter");
    static final int s_48 = cstr("probe-values");
    static final int s_49 = cstr("probe-ok");
    static final int s_50 = cstr("ifsmgr-version");
    static final int s_51 = cstr("semaphore-result");
    static final int s_52 = cstr("registernet-begin");
    static final int s_53 = cstr("registernet-result");
    static final int s_54 = cstr("inituseadd-begin");
    static final int s_55 = cstr("inituseadd-result");
    static final int s_56 = cstr("init-success");
    static final int s_57 = cstr("dos-cds-hidden");
    static final int s_58 = cstr("already-initialized");
    static final int s_59 = cstr("connect-enter");
    static final int s_60 = cstr("connect-result");
    static final int s_61 = cstr("present-failed");
    static final int s_62 = cstr("probe-failed");
    static final int s_63 = cstr("ifsmgr-version-failed");
    static final int s_64 = cstr("semaphore-failed");
    static final int s_65 = cstr("registernet-failed");
    static final int s_66 = cstr("inituseadd-failed");
    static final int s_67 = cstr("dos-cds-handoff-unavailable");
    static final int s_68 = cstr("unknown");
    static final int s_69 = cstr("");

    /** initial values of the static data */
    public static void init_() {
        stz(h9x_query_fsname, "HOSTFS");
        stz(h9x_o7e6_command, "H9X100");
    }

    /**
     *  <summary>
     *  パスの安全性検証
     *  </summary>
     *  <param name="path">検証したいホストパス</param>
     *  <returns></returns>
     */
    public static int h9x_is_safe_stored_path(int path) {
        final int fp = enter(32768);
        final int current = fp + 0;
        final int relative = fp + 8192;
        final int component = fp + 16384;
        final int candidate = fp + 24576;
        int p = 0;
        int rootLen = 0;
        // NULLは不可
        if (path == 0 || ldu16(s_h9xRoot) == 0) {
            leave(fp + 32768);
            return 0;
        }
        // HOSTDRVルート部分のパス一致確認
        rootLen = Hostdrvwincompat.hd_wcslen(s_h9xRoot);
        if (Hostdrvwincompat.hd_wcsnicmp(path, s_h9xRoot, rootLen) != 0) {
            leave(fp + 32768);
            return 0;
        }
        if (ldu16(path + rootLen * 2) != 0 && !(rootLen != 0 && ldu16(s_h9xRoot + (rootLen - 1) * 2) == '\\') && ldu16(path + rootLen * 2) != '\\') {
            leave(fp + 32768);
            return 0;
        }
        if (ldu16(path + rootLen * 2) == 0) {
            leave(fp + 32768);
            return 1;
        }
        // パス階層ごとに問題ないか確認
        Hostdrvwincompat.hd_wcscpy(current, s_h9xRoot);
        Hostdrvwincompat.hd_wcsncpy(relative, path + rootLen * 2, 8192 / 2 - 1);
        st16(relative + 8190, 0);
        p = relative;
        while (ldu16(p) == '\\') {
            p += 2;
        }
        while (ldu16(p) != 0) {
            int next = Hostdrvwincompat.hd_wcschr(p, '\\');
            int len = next != 0 ? (next - p) / 2 : Hostdrvwincompat.hd_wcslen(p);
            int attrs = 0;
            if (len == 0 || Integer.compareUnsigned(len, 8192 / 2) >= 0) {
                leave(fp + 32768);
                return 0;
            }
            Hostdrvwincompat.hd_wcsncpy(component, p, len);
            st16(component + len * 2, 0);
            if (Hostdrvwincompat.PathCombineW(candidate, current, component) == 0) {
                leave(fp + 32768);
                return 0;
            }
            attrs = Hostdrvwincompat.GetFileAttributesW(candidate);
            if (attrs == 0xffffffff) {
                leave(fp + 32768);
                return 0;
            }
            if ((attrs & 0x00000400) != 0) {
                leave(fp + 32768);
                return 0;
            }
            Hostdrvwincompat.hd_wcscpy(current, candidate);
            if (next == 0) {
                break;
            }
            p = next + 2;
            while (ldu16(p) == '\\') {
                p += 2;
            }
        }
        return leave(fp + 32768, Hostdrvwincompat.hd_wcsicmp(current, path) == 0 ? 1 : 0);
    }

    public static void h9x_memread(int addr, int dst, int len) {
        int p = dst;
        while (len-- != 0) {
            st8(p++, Paging_h.cpu_lmemoryread_b(addr++, 1 << 2 | 0));
        }
    }

    public static void h9x_memwrite(int addr, int src, int len) {
        int p = src;
        while (len-- != 0) {
            Paging_h.cpu_lmemorywrite_b(addr++, ldu8(p++), 1 << 0 | 1 << 2 | 0);
        }
    }

    public static void h9x_config_defaults() {
        s_h9xUseRealCapacity = 0;
        s_h9xWin95Compat = 0;
        s_h9xFakeTotalMB = 2048;
        s_h9xFakeFreeMB = 1024;
    }

    public static void h9x_control_dispatch(int function, int address) {
        final int fp = enter(32);
        final int control = fp + 0;
        h9x_memread(address, control, NP2HOSTDRV9X_CONTROL.SIZEOF);
        if (ld32(control + NP2HOSTDRV9X_CONTROL.size) != NP2HOSTDRV9X_CONTROL.SIZEOF || ld32(control + NP2HOSTDRV9X_CONTROL.version) != 0x00010000) {
            st32(control + NP2HOSTDRV9X_CONTROL.result, 13);
            h9x_memwrite(address, control, NP2HOSTDRV9X_CONTROL.SIZEOF);
            leave(fp + 32);
            return;
        }
        st32(control + NP2HOSTDRV9X_CONTROL.result, 0);
        switch (function) {
        case 0x80000001:
            st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) & 0x00000004);
            st32(control + NP2HOSTDRV9X_CONTROL.drive, 0xffffffff);
            if (Hostdrv.hostdrv_ismounted() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000001);
                st32(control + NP2HOSTDRV9X_CONTROL.drive, Hostdrv.hostdrv_getdriveno());
            }
            if (Hostdrv.hostdrv_issuspended() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000002);
            }
            if (Hostdrv.hostdrv_iscddshidden() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000008);
            }
            break;
        case 0x80000002:
            if (Hostdrv.hostdrv_ismounted() != 0) {
                Hostdrv.hostdrv_setsuspended(1 == 1 ? 1 : 0);
            }
            if (Hostdrv.hostdrv_ismounted() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000001);
                st32(control + NP2HOSTDRV9X_CONTROL.drive, Hostdrv.hostdrv_getdriveno());
            }
            if (Hostdrv.hostdrv_issuspended() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000002);
            }
            if (Hostdrv.hostdrv_iscddshidden() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000008);
            }
            break;
        case 0x80000003:
            Hostdrv.hostdrv_setsuspended(1 == 0 ? 1 : 0);
            if (Hostdrv.hostdrv_ismounted() != 0) {
                st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) | 0x00000001);
                st32(control + NP2HOSTDRV9X_CONTROL.drive, Hostdrv.hostdrv_getdriveno());
            }
            st32(control + NP2HOSTDRV9X_CONTROL.flags, ld32(control + NP2HOSTDRV9X_CONTROL.flags) & ~(0x00000002 | 0x00000008));
            break;
        case 0x80000004:
            s_h9xUseRealCapacity = (ld32(control + NP2HOSTDRV9X_CONTROL.flags) & 0x00000004) != 0 ? 1 : 0;
            s_h9xWin95Compat = (ld32(control + NP2HOSTDRV9X_CONTROL.flags) & 0x00000010) != 0 ? 1 : 0;
            if (ld32(control + NP2HOSTDRV9X_CONTROL.fakeTotalMB) != 0) {
                s_h9xFakeTotalMB = ld32(control + NP2HOSTDRV9X_CONTROL.fakeTotalMB);
            }
            if (Integer.compareUnsigned(ld32(control + NP2HOSTDRV9X_CONTROL.fakeFreeMB), s_h9xFakeTotalMB) <= 0) {
                s_h9xFakeFreeMB = ld32(control + NP2HOSTDRV9X_CONTROL.fakeFreeMB);
            } else {
                s_h9xFakeFreeMB = s_h9xFakeTotalMB;
            }
            break;
        default:
            st32(control + NP2HOSTDRV9X_CONTROL.result, 1);
            break;
        }
        h9x_memwrite(address, control, NP2HOSTDRV9X_CONTROL.SIZEOF);
        leave(fp + 32);
    }

    /**
     * メモリアクセスでページフォールトにならないか先に検証
     */
    public static void h9x_preflight_linear(int addr, int len, int guestWrite) {
        int ucrw = (guestWrite != 0 ? 1 << 0 | 1 << 2 : 1 << 2) | 0;
        while (len != 0) {
            int step = 0x1000 - (addr & 0x0fff);
            if (Integer.compareUnsigned(step, len) > 0) {
                step = len;
            }
            Paging.laddr2paddr(addr, ucrw);
            addr += step;
            len -= step;
        }
    }

    public static int h9x_r8(int pir, int off) {
        return Paging_h.cpu_lmemoryread_b(pir + off, 1 << 2 | 0);
    }

    public static int h9x_r16(int pir, int off) {
        return Paging_h.cpu_lmemoryread_w(pir + off, 1 << 2 | 0);
    }

    public static int h9x_r32(int pir, int off) {
        return Paging_h.cpu_lmemoryread_d(pir + off, 1 << 2 | 0);
    }

    public static void h9x_w8(int pir, int off, int v) {
        Paging_h.cpu_lmemorywrite_b(pir + off, v, 1 << 0 | 1 << 2 | 0);
    }

    public static void h9x_w16(int pir, int off, int v) {
        Paging_h.cpu_lmemorywrite_w(pir + off, v, 1 << 0 | 1 << 2 | 0);
    }

    public static void h9x_w32(int pir, int off, int v) {
        Paging_h.cpu_lmemorywrite_d(pir + off, v, 1 << 0 | 1 << 2 | 0);
    }

    public static void h9x_set_error(int pir, int error) {
        h9x_w16(pir, 26, error);
    }

    public static int h9x_map_error(int error) {
        switch (error) {
        case 0:
            return 0;
        case 2:
            return 2;
        case 3:
            return 3;
        case 4:
            return 4;
        case 5:
            return 5;
        case 6:
            return 6;
        case 8:
        case 14:
            return 8;
        case 13:
            return 13;
        case 15:
            return 15;
        case 18:
            return 18;
        case 19:
            return 19;
        case 21:
            return 21;
        case 53:
            return 53;
        case 67:
            return 67;
        case 32:
            return 32;
        case 33:
            return 33;
        case 38:
            return 38;
        case 50:
            return 50;
        case 80:
            return 80;
        case 82:
            return 82;
        case 87:
            return 87;
        case 112:
            return 112;
        case 145:
            return 145;
        case 183:
            return 183;
        case 206:
            return 206;
        default:
            return (Integer.compareUnsigned(error, 0xffff) <= 0 ? error : 1) & 0xffff;
        }
    }

    public static int h9x_last_error() {
        return h9x_map_error(Hostdrvwincompat.GetLastError());
    }

    /**
     * 予約名か確認
     */
    public static int h9x_is_reserved_name(int name) {
        final int fp = enter(32);
        final int base = fp + 0;
        int i = 0;
        while (ldu16(name) != 0 && ldu16(name) != '.' && i < 15) {
            st16(base + i++ * 2, Libc.towupper(ldu16((name += 2) - 2)) & 0xffff);
        }
        st16(base + i * 2, 0);
        if (Hostdrvwincompat.hd_wcscmp(base, s_0) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_1) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_2) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_3) == 0) {
            leave(fp + 32);
            return 1;
        }
        if (i == 4 && (Hostdrvwincompat.hd_wcsncmp(base, s_4, 3) == 0 || Hostdrvwincompat.hd_wcsncmp(base, s_5, 3) == 0) && ldu16(base + 6) >= '1' && ldu16(base + 6) <= '9') {
            leave(fp + 32);
            return 1;
        }
        leave(fp + 32);
        return 0;
    }

    public static int h9x_element_equal(int p, int s) {
        return Hostdrvwincompat.hd_wcsicmp(p, s) == 0 ? 1 : 0;
    }

    /**
     * 一致判定　頭に\があるのは無視して比較
     */
    public static int h9x_resource_element_equal(int p, int s) {
        if (p == 0 || s == 0) {
            return 0;
        }
        while (ldu16(p) == '\\' || ldu16(p) == '/') {
            p += 2;
        }
        return h9x_element_equal(p, s);
    }

    public static int h9x_read_path_element(int ppath, int poff, int dst, int dstChars) {
        int total = 0;
        int elen = 0;
        int chars = 0;
        int i = 0;
        int off = 0;
        if (ppath == 0 || poff == 0 || dst == 0 || Integer.compareUnsigned(dstChars, 2) < 0) {
            return 0;
        }
        total = Paging_h.cpu_lmemoryread_w(ppath, 1 << 2 | 0);
        off = ld32(poff);
        if (total < 4 || Integer.compareUnsigned(off + 2, total + 2) > 0) {
            return 0;
        }
        elen = Paging_h.cpu_lmemoryread_w(ppath + off, 1 << 2 | 0);
        if (elen < 2 || Integer.compareUnsigned(off + elen, total + 2) > 0) {
            return 0;
        }
        chars = (elen - 2) / 2;
        if (Integer.compareUnsigned(chars, dstChars) >= 0) {
            return 0;
        }
        for (i = 0; Integer.compareUnsigned(i, chars) < 0; i++) {
            st16(dst + i * 2, Paging_h.cpu_lmemoryread_w(ppath + off + 2 + i * 2, 1 << 2 | 0));
        }
        while (chars != 0 && ldu16(dst + (chars - 1) * 2) == 0) {
            chars--;
        }
        st16(dst + chars * 2, 0);
        st32(poff, off + elen);
        return chars != 0 ? 1 : 0;
    }

    /**
     * 元のパス文字列を読む　大文字小文字の状態を維持するために使用
     */
    public static int h9x_read_unparsed_leaf(int pir, int leaf, int leafChars) {
        final int fp = enter(8192);
        int address = 0;
        final int path = fp + 0;
        int c = 0;
        int start = 0;
        int end = 0;
        int q = 0;
        int i = 0;
        int chars = 0;
        if (leaf == 0 || Integer.compareUnsigned(leafChars, 2) < 0) {
            leave(fp + 8192);
            return 0;
        }
        st16(leaf, 0);
        address = h9x_r32(pir, 44);
        if (address == 0 || address == 0xffffffff) {
            leave(fp + 8192);
            return 0;
        }
        for (i = 0; Integer.compareUnsigned(i, 8192 / 2 - 1) < 0; i++) {
            c = Paging_h.cpu_lmemoryread_w(address + i * 2, 1 << 2 | 0);
            st16(path + i * 2, c);
            if (c == 0) {
                break;
            }
        }
        if (i == 8192 / 2 - 1) {
            st16(path + i * 2, 0);
            leave(fp + 8192);
            return 0;
        }
        end = path + i * 2;
        while (end > path && (ldu16(end - 2) == '\\' || ldu16(end - 2) == '/')) {
            end -= 2;
        }
        if (end == path) {
            leave(fp + 8192);
            return 0;
        }
        start = end;
        while (start > path && ldu16(start - 2) != '\\' && ldu16(start - 2) != '/') {
            start -= 2;
        }
        chars = (end - start) / 2;
        if (chars == 0 || Integer.compareUnsigned(chars, leafChars) >= 0) {
            leave(fp + 8192);
            return 0;
        }
        Libc.memcpy(leaf, start, chars * 2);
        st16(leaf + chars * 2, 0);
        if (Hostdrvwincompat.hd_wcscmp(leaf, s_6) == 0 || Hostdrvwincompat.hd_wcscmp(leaf, s_7) == 0 || h9x_is_reserved_name(leaf) != 0) {
            leave(fp + 8192);
            return 0;
        }
        for (q = leaf; ldu16(q) != 0; q += 2) {
            if (ldu16(q) == '\\' || ldu16(q) == '/' || ldu16(q) == ':' || ldu16(q) == '*' || ldu16(q) == '?') {
                leave(fp + 8192);
                return 0;
            }
        }
        leave(fp + 8192);
        return 1;
    }

    public static void h9x_preserve_unparsed_leaf_case(int pir, int path) {
        final int fp = enter(8192);
        final int leaf = fp + 0;
        int base = 0;
        int prefix = 0;
        if (path == 0 || ldu16(path) == 0 || h9x_read_unparsed_leaf(pir, leaf, 8192 / 2) == 0) {
            leave(fp + 8192);
            return;
        }
        base = Hostdrvwincompat.hd_wcsrchr(path, '\\');
        if (base == 0) {
            base = Hostdrvwincompat.hd_wcsrchr(path, '/');
        }
        base = base != 0 ? base + 2 : path;
        // パスが同じであれば大文字小文字の復元を行う
        if (Hostdrvwincompat.hd_wcsicmp(base, leaf) != 0) {
            leave(fp + 8192);
            return;
        }
        prefix = (base - path) / 2;
        if (Integer.compareUnsigned(prefix + Hostdrvwincompat.hd_wcslen(leaf), 4096) >= 0) {
            leave(fp + 8192);
            return;
        }
        Hostdrvwincompat.hd_wcscpy(base, leaf);
        leave(fp + 8192);
    }

    public static int h9x_is_our_resource(int ppath) {
        final int fp = enter(144);
        final int server = fp + 0;
        final int share = fp + 64;
        final int off_p = fp + 128;
        st32(off_p, 4);
        if (h9x_read_path_element(ppath, off_p, server, 64 / 2) == 0) {
            leave(fp + 144);
            return 0;
        }
        if (h9x_read_path_element(ppath, off_p, share, 64 / 2) == 0) {
            leave(fp + 144);
            return 0;
        }
        return leave(fp + 144, h9x_resource_element_equal(server, s_8) != 0 && h9x_resource_element_equal(share, s_9) != 0 ? 1 : 0);
    }

    /**
     * IFSMgrのParsedPathをホストのパスへ変換
     */
    public static int h9x_path_from_parsed(int ppath, int dst, int allowWildcard) {
        final int fp = enter(8192);
        int total = 0;
        int off = 0;
        int elementIndex = 0;
        int skipElements = 0;
        final int element = fp + 0;
        int used = 0;
        // パスが異常だったり長さが異常だったりした場合は不可
        if (ppath == 0 || dst == 0 || ldu16(s_h9xRoot) == 0) {
            leave(fp + 8192);
            return 3;
        }
        total = Paging_h.cpu_lmemoryread_w(ppath, 1 << 2 | 0);
        if (total < 4 || total > 0x4000 || (total & 1) != 0) {
            leave(fp + 8192);
            return 13;
        }
        // 先頭がNP2HOST\HOSTFS\だった場合は除去してアクセス
        if (h9x_is_our_resource(ppath) != 0) {
            skipElements = 2;
        }
        // HOSTDRVルートから順に処理
        Hostdrvwincompat.hd_wcscpy(dst, s_h9xRoot);
        used = Hostdrvwincompat.hd_wcslen(dst);
        off = 4;
        for (; ; ) {
            int elen = 0;
            int chars = 0;
            int i = 0;
            int q = 0;
            int wildcard = 0;
            // 領域確認　範囲外ならエラー
            if (Integer.compareUnsigned(off + 2, total + 2) > 0) {
                leave(fp + 8192);
                return 13;
            }
            // データ長を読み取り 0は終端 最後にtotalと一致していなければ異常なのでエラー
            elen = Paging_h.cpu_lmemoryread_w(ppath + off, 1 << 2 | 0);
            if (elen == 0) {
                if (off != total) {
                    leave(fp + 8192);
                    return 13;
                }
                break;
            }
            // 短すぎるデータは異常、UTF-16なので奇数は異常、totalを超えたら異常なのでエラー
            if (elen < 4 || (elen & 1) != 0 || Integer.compareUnsigned(off + elen, total) > 0) {
                leave(fp + 8192);
                return 13;
            }
            // UTF-16文字数を計算 WORDの長さフィールド分である2を引く
            chars = (elen - 2) / 2;
            // パスが長すぎるのは不可
            if (Integer.compareUnsigned(chars, 4096) >= 0) {
                leave(fp + 8192);
                return 206;
            }
            // UTF-16読み込み
            for (i = 0; Integer.compareUnsigned(i, chars) < 0; i++) {
                st16(element + i * 2, Paging_h.cpu_lmemoryread_w(ppath + off + 2 + i * 2, 1 << 2 | 0));
            }
            // 末尾NULL文字を消す
            while (chars != 0 && ldu16(element + (chars - 1) * 2) == 0) {
                chars--;
            }
            if (chars == 0) {
                leave(fp + 8192);
                return 13;
            }
            st16(element + chars * 2, 0);
            // スキップ分を飛ばして読み取り開始
            if (Integer.compareUnsigned(elementIndex, skipElements) >= 0) {
                // .と..は不可
                if (Hostdrvwincompat.hd_wcscmp(element, s_6) == 0 || Hostdrvwincompat.hd_wcscmp(element, s_7) == 0) {
                    leave(fp + 8192);
                    return 5;
                }
                // 予約名を拒否
                if (h9x_is_reserved_name(element) != 0) {
                    leave(fp + 8192);
                    return 5;
                }
                // 特殊文字を判定
                for (q = element; ldu16(q) != 0; q += 2) {
                    if (ldu16(q) == '\\' || ldu16(q) == '/' || ldu16(q) == ':') {
                        leave(fp + 8192);
                        return 5;
                    }
                    if (ldu16(q) == '*' || ldu16(q) == '?') {
                        wildcard = 1;
                    }
                }
                // ワイルドカードを除外
                if (wildcard != 0 && (allowWildcard == 0 || off + elen != total)) {
                    leave(fp + 8192);
                    return 87;
                }
                // 異常な長さは不可
                if (Integer.compareUnsigned(used + 1 + chars, 4096) >= 0) {
                    leave(fp + 8192);
                    return 206;
                }
                // 特殊ファイルでないことを確認
                st16(dst + used++ * 2, '\\');
                Hostdrvwincompat.hd_wcscpy(dst + used * 2, element);
                used += chars;
                if (wildcard == 0) {
                    int pathAttr = Hostdrvwincompat.GetFileAttributesW(dst);
                    if (pathAttr != 0xffffffff && (pathAttr & 0x00000400) != 0) {
                        leave(fp + 8192);
                        return 5;
                    }
                }
            }
            elementIndex++;
            off += elen;
        }
        leave(fp + 8192);
        return 0;
    }

    public static int h9x_sfn_wtooem(int src, int dst, int cchDst) {
        if (src == 0 || dst == 0 || cchDst == 0) {
            return 0;
        }
        if (Hostdrvwincompat.WideCharToMultiByte(65001, 0, src, -1, dst, cchDst, 0, 0) == 0) {
            return 0;
        }
        // hostdrvs works on native paths
        for (; lds8(dst) != 0; dst++) {
            if (lds8(dst) == '\\') {
                st8(dst, '/');
            }
        }
        return 1;
    }

    public static int h9x_sfn_oemtow(int src, int dst, int cchDst) {
        if (src == 0 || dst == 0 || cchDst == 0) {
            return 0;
        }
        return Hostdrvwincompat.MultiByteToWideChar(65001, 0, src, -1, dst, cchDst) != 0 ? 1 : 0;
    }

    public static int h9x_sfn_build_map(int parent, int outEntries, int outCount) {
        final int fp = enter(16400);
        final int entries_p = fp + 0;
        final int count_p = fp + 4;
        if (parent == 0 || outEntries == 0 || outCount == 0) {
            leave(fp + 16400);
            return 87;
        }
        st32(outEntries, 0);
        st32(outCount, 0);
        if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(parent), 4096) >= 0) {
            leave(fp + 16400);
            return 206;
        }
        {
            final int oemParent = fp + 8;
            if (h9x_sfn_wtooem(parent, oemParent, 16384 / 1) == 0 || Hostdrvs.hostdrvs_getshortnamemap(oemParent, entries_p, count_p) != Common_h.SUCCESS) {
                leave(fp + 16400);
                return 8;
            }
        }
        st32(outEntries, ld32(entries_p));
        st32(outCount, ld32(count_p));
        leave(fp + 16400);
        return 0;
    }

    public static int h9x_sfn_lookup_long(int entries, int count, int longName, int shortName, int shortChars) {
        final int fp = enter(16448);
        final int oemLong = fp + 0;
        final int oemShort = fp + 16384;
        if (h9x_sfn_wtooem(longName, oemLong, 16384 / 1) == 0) {
            leave(fp + 16448);
            return 0;
        }
        if (Hostdrvs.hostdrvs_lookupshortname(entries, count, oemLong, oemShort, 64 / 1) == 0) {
            leave(fp + 16448);
            return 0;
        }
        return leave(fp + 16448, h9x_sfn_oemtow(oemShort, shortName, shortChars));
    }

    public static int h9x_sfn_lookup_short(int entries, int count, int shortName, int longName, int longChars, int attributes) {
        final int fp = enter(16464);
        final int attr_p = fp + 0;
        int found = 0;
        st32(attr_p, 0);
        {
            final int oemShort = fp + 4;
            final int oemLong = fp + 68;
            if (h9x_sfn_wtooem(shortName, oemShort, 64 / 1) == 0) {
                leave(fp + 16464);
                return 0;
            }
            found = Hostdrvs.hostdrvs_lookuplongname(entries, count, oemShort, oemLong, 16384 / 1, attr_p);
            if (found != 0 && h9x_sfn_oemtow(oemLong, longName, longChars) == 0) {
                found = 1 == 0 ? 1 : 0;
            }
        }
        if (found != 0 && attributes != 0) {
            st32(attributes, ld32(attr_p));
        }
        return leave(fp + 16464, found != 0 ? 1 : 0);
    }

    public static int h9x_sfn_get_short(int parent, int longName, int shortName, int shortChars) {
        final int fp = enter(32832);
        if (parent == 0 || longName == 0 || shortName == 0 || Integer.compareUnsigned(shortChars, 2) < 0) {
            leave(fp + 32832);
            return 87;
        }
        {
            final int oemParent = fp + 0;
            final int oemLong = fp + 16384;
            final int oemShort = fp + 32768;
            if (h9x_sfn_wtooem(parent, oemParent, 16384 / 1) == 0 || h9x_sfn_wtooem(longName, oemLong, 16384 / 1) == 0 || Hostdrvs.hostdrvs_lookupshortnamecached(oemParent, oemLong, oemShort, 64 / 1) == 0 || h9x_sfn_oemtow(oemShort, shortName, shortChars) == 0) {
                leave(fp + 32832);
                return 2;
            }
            leave(fp + 32832);
            return 0;
        }
    }

    public static int h9x_sfn_get_long(int parent, int shortName, int longName, int longChars, int attributes) {
        final int fp = enter(32848);
        final int attr_p = fp + 0;
        if (parent == 0 || shortName == 0 || longName == 0 || Integer.compareUnsigned(longChars, 2) < 0) {
            leave(fp + 32848);
            return 87;
        }
        st32(attr_p, 0);
        {
            final int oemParent = fp + 4;
            final int oemShort = fp + 16388;
            final int oemLong = fp + 16452;
            if (h9x_sfn_wtooem(parent, oemParent, 16384 / 1) == 0 || h9x_sfn_wtooem(shortName, oemShort, 64 / 1) == 0 || Hostdrvs.hostdrvs_lookuplongnamecached(oemParent, oemShort, oemLong, 16384 / 1, attr_p) == 0 || h9x_sfn_oemtow(oemLong, longName, longChars) == 0) {
                leave(fp + 32848);
                return 2;
            }
        }
        if (attributes != 0) {
            st32(attributes, ld32(attr_p));
        }
        leave(fp + 32848);
        return 0;
    }

    public static int h9x_find_parent_path(int searchPath, int parent, int parentChars) {
        int slash = 0;
        if (searchPath == 0 || ldu16(searchPath) == 0 || parent == 0 || Integer.compareUnsigned(parentChars, 2) < 0) {
            return 0;
        }
        Hostdrvwincompat.hd_wcsncpy(parent, searchPath, parentChars - 1);
        st16(parent + (parentChars - 1) * 2, 0);
        slash = Hostdrvwincompat.hd_wcsrchr(parent, '\\');
        if (slash == 0) {
            return 0;
        }
        if (slash == parent + 4 && ldu16(parent + 2) == ':') {
            st16(slash + 2, 0);
        } else {
            st16(slash, 0);
        }
        return 1;
    }

    /**
     * SFNマップを確実に作成
     */
    public static int h9x_find_ensure_sfn_map(int h) {
        final int fp = enter(8192);
        final int parent = fp + 0;
        int error = 0;
        if (h == 0) {
            leave(fp + 8192);
            return 87;
        }
        if (ldu8(h + NP2HOSTDRV9X_HANDLE.sfnMapBuilt) != 0) {
            leave(fp + 8192);
            return 0;
        }
        if (h9x_find_parent_path(h + NP2HOSTDRV9X_HANDLE.path, parent, 8192 / 2) == 0) {
            leave(fp + 8192);
            return 3;
        }
        if (h9x_is_safe_stored_path(parent) == 0) {
            leave(fp + 8192);
            return 5;
        }
        error = h9x_sfn_build_map(parent, h + NP2HOSTDRV9X_HANDLE.sfnMap, h + NP2HOSTDRV9X_HANDLE.sfnCount);
        if (error == 0) {
            st8(h + NP2HOSTDRV9X_HANDLE.sfnMapBuilt, 1);
        }
        leave(fp + 8192);
        return error;
    }

    /**
     * Find時にSFNを取得
     */
    public static int h9x_find_get_short_name(int h, int fd, int shortName, int shortChars) {
        int error = 0;
        if (h == 0 || fd == 0 || shortName == 0 || Integer.compareUnsigned(shortChars, 2) < 0) {
            return 0;
        }
        error = h9x_find_ensure_sfn_map(h);
        if (error == 0 && h9x_sfn_lookup_long(ld32(h + NP2HOSTDRV9X_HANDLE.sfnMap), ld32(h + NP2HOSTDRV9X_HANDLE.sfnCount), fd + WIN32_FIND_DATAW.cFileName, shortName, shortChars) != 0) {
            return 1;
        }
        return 0;
    }

    /**
     * パス解決
     */
    public static int h9x_resolve_existing_component(int parent, int input, int requireDirectory, int resolved, int resolvedChars) {
        final int fp = enter(16464);
        final int path = fp + 0;
        final int fd = fp + 8192;
        int find = 0;
        final int mappedAttr_p = fp + 16456;
        st32(mappedAttr_p, 0);
        int mapped = 0;
        int used = 0;
        if (parent == 0 || input == 0 || ldu16(input) == 0 || resolved == 0 || Integer.compareUnsigned(resolvedChars, 2) < 0) {
            leave(fp + 16464);
            return 87;
        }
        used = Hostdrvwincompat.hd_wcslen(parent);
        if (Integer.compareUnsigned(used + 1 + Hostdrvwincompat.hd_wcslen(input), 4096) >= 0) {
            leave(fp + 16464);
            return 206;
        }
        Hostdrvwincompat.hd_wcscpy(path, parent);
        st16(path + used++ * 2, '\\');
        Hostdrvwincompat.hd_wcscpy(path + used * 2, input);
        // 通常のホストパスとして存在する場合は、その名前を優先する。
        find = Hostdrvwincompat.FindFirstFileW(path, fd);
        if (find != -1) {
            Hostdrvwincompat.FindClose(find);
            if ((ld32(fd + WIN32_FIND_DATAW.dwFileAttributes) & 0x00000400) != 0) {
                leave(fp + 16464);
                return 5;
            }
            if (requireDirectory != 0 && (ld32(fd + WIN32_FIND_DATAW.dwFileAttributes) & 0x00000010) == 0) {
                leave(fp + 16464);
                return 3;
            }
            Hostdrvwincompat.hd_wcsncpy(resolved, fd + WIN32_FIND_DATAW.cFileName, resolvedChars - 1);
            st16(resolved + (resolvedChars - 1) * 2, 0);
            leave(fp + 16464);
            return 0;
        }
        // 通常名で見つからない場合のみ、共通SFNマップでSFN -> LFN変換を試みる。
        mapped = h9x_sfn_get_long(parent, input, resolved, resolvedChars, mappedAttr_p);
        if (mapped == 0) {
            used = Hostdrvwincompat.hd_wcslen(parent);
            if (Integer.compareUnsigned(used + 1 + Hostdrvwincompat.hd_wcslen(resolved), 4096) >= 0) {
                leave(fp + 16464);
                return 206;
            }
            Hostdrvwincompat.hd_wcscpy(path, parent);
            st16(path + used++ * 2, '\\');
            Hostdrvwincompat.hd_wcscpy(path + used * 2, resolved);
            find = Hostdrvwincompat.FindFirstFileW(path, fd);
            if (find == -1) {
                // Findで開けないならキャッシュ無効
                Hostdrvs.hostdrvs_invalidateshortnamecache();
                return leave(fp + 16464, requireDirectory != 0 ? 3 : 2);
            } else {
                Hostdrvwincompat.FindClose(find);
                if ((ld32(fd + WIN32_FIND_DATAW.dwFileAttributes) & 0x00000400) != 0) {
                    leave(fp + 16464);
                    return 5;
                }
                if (requireDirectory != 0 && (ld32(fd + WIN32_FIND_DATAW.dwFileAttributes) & 0x00000010) == 0) {
                    leave(fp + 16464);
                    return 3;
                }
                Hostdrvwincompat.hd_wcsncpy(resolved, fd + WIN32_FIND_DATAW.cFileName, resolvedChars - 1);
                st16(resolved + (resolvedChars - 1) * 2, 0);
                leave(fp + 16464);
                return 0;
            }
        }
        return leave(fp + 16464, requireDirectory != 0 ? 3 : 2);
    }

    public static int h9x_path_from_parsed_existing(int ppath, int dst, int allowWildcard) {
        final int fp = enter(16384);
        int total = 0;
        int off = 0;
        int elementIndex = 0;
        int skipElements = 0;
        final int element = fp + 0;
        final int resolved = fp + 8192;
        int used = 0;
        if (ppath == 0 || dst == 0 || ldu16(s_h9xRoot) == 0) {
            leave(fp + 16384);
            return 3;
        }
        total = Paging_h.cpu_lmemoryread_w(ppath, 1 << 2 | 0);
        if (total < 4 || total > 0x4000 || (total & 1) != 0) {
            leave(fp + 16384);
            return 13;
        }
        if (h9x_is_our_resource(ppath) != 0) {
            skipElements = 2;
        }
        Hostdrvwincompat.hd_wcscpy(dst, s_h9xRoot);
        off = 4;
        for (; ; ) {
            int elen = 0;
            int chars = 0;
            int i = 0;
            int q = 0;
            int wildcard = 0;
            int last = 0;
            int error = 0;
            if (Integer.compareUnsigned(off + 2, total + 2) > 0) {
                leave(fp + 16384);
                return 13;
            }
            elen = Paging_h.cpu_lmemoryread_w(ppath + off, 1 << 2 | 0);
            if (elen == 0) {
                if (off != total) {
                    leave(fp + 16384);
                    return 13;
                }
                break;
            }
            if (elen < 4 || (elen & 1) != 0 || Integer.compareUnsigned(off + elen, total) > 0) {
                leave(fp + 16384);
                return 13;
            }
            chars = (elen - 2) / 2;
            if (Integer.compareUnsigned(chars, 4096) >= 0) {
                leave(fp + 16384);
                return 206;
            }
            for (i = 0; Integer.compareUnsigned(i, chars) < 0; i++) {
                st16(element + i * 2, Paging_h.cpu_lmemoryread_w(ppath + off + 2 + i * 2, 1 << 2 | 0));
            }
            while (chars != 0 && ldu16(element + (chars - 1) * 2) == 0) {
                chars--;
            }
            if (chars == 0) {
                leave(fp + 16384);
                return 13;
            }
            st16(element + chars * 2, 0);
            last = off + elen == total ? 1 : 0;
            if (Integer.compareUnsigned(elementIndex, skipElements) >= 0) {
                if (Hostdrvwincompat.hd_wcscmp(element, s_6) == 0 || Hostdrvwincompat.hd_wcscmp(element, s_7) == 0) {
                    leave(fp + 16384);
                    return 5;
                }
                if (h9x_is_reserved_name(element) != 0) {
                    leave(fp + 16384);
                    return 5;
                }
                for (q = element; ldu16(q) != 0; q += 2) {
                    if (ldu16(q) == '\\' || ldu16(q) == '/' || ldu16(q) == ':') {
                        leave(fp + 16384);
                        return 5;
                    }
                    if (ldu16(q) == '*' || ldu16(q) == '?') {
                        wildcard = 1;
                    }
                }
                if (wildcard != 0) {
                    if (allowWildcard == 0 || last == 0) {
                        leave(fp + 16384);
                        return 87;
                    }
                    used = Hostdrvwincompat.hd_wcslen(dst);
                    if (Integer.compareUnsigned(used + 1 + chars, 4096) >= 0) {
                        leave(fp + 16384);
                        return 206;
                    }
                    st16(dst + used++ * 2, '\\');
                    Hostdrvwincompat.hd_wcscpy(dst + used * 2, element);
                } else {
                    error = h9x_resolve_existing_component(dst, element, last == 0 ? 1 : 0, resolved, 8192 / 2);
                    if (error != 0) {
                        leave(fp + 16384);
                        return error;
                    }
                    used = Hostdrvwincompat.hd_wcslen(dst);
                    if (Integer.compareUnsigned(used + 1 + Hostdrvwincompat.hd_wcslen(resolved), 4096) >= 0) {
                        leave(fp + 16384);
                        return 206;
                    }
                    st16(dst + used++ * 2, '\\');
                    Hostdrvwincompat.hd_wcscpy(dst + used * 2, resolved);
                    {
                        int attrs = Hostdrvwincompat.GetFileAttributesW(dst);
                        if (attrs != 0xffffffff && (attrs & 0x00000400) != 0) {
                            leave(fp + 16384);
                            return 5;
                        }
                    }
                }
            }
            elementIndex++;
            off += elen;
        }
        leave(fp + 16384);
        return 0;
    }

    public static int h9x_make_cookie(int index) {
        return ldu16(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.generation) << 12 | index;
    }

    public static int h9x_get_handle(int cookie, int type) {
        int index = cookie & 0x0fff;
        int generation = cookie >>> 12 & 0xffff;
        int h = 0;
        if (index == 0 || Integer.compareUnsigned(index, 4096) >= 0) {
            return 0;
        }
        h = s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF;
        if (ldu8(h + NP2HOSTDRV9X_HANDLE.type) != type || ldu16(h + NP2HOSTDRV9X_HANDLE.generation) != generation) {
            return 0;
        }
        return h;
    }

    public static int h9x_get_search_handle(int cookie) {
        int index = cookie & 0x0fff;
        int generation = cookie >> 12;
        int h = 0;
        if (index == 0 || Integer.compareUnsigned(index, 4096) >= 0) {
            return 0;
        }
        h = s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF;
        if (ldu8(h + NP2HOSTDRV9X_HANDLE.type) != 2 || (ldu16(h + NP2HOSTDRV9X_HANDLE.generation) & 0x000f) != generation) {
            return 0;
        }
        return h;
    }

    public static int h9x_alloc_handle(int type) {
        int i = 0;
        for (i = 1; i < 4096; i++) {
            if (ldu8(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.type) == 0) {
                int generation = ldu16(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.generation) + 1 & 0xffff;
                if (generation == 0) {
                    generation = 1;
                }
                Libc.memset(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF, 0, NP2HOSTDRV9X_HANDLE.SIZEOF);
                st16(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.generation, generation);
                st8(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.type, type);
                st32(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.handle, -1);
                return i;
            }
        }
        return -1;
    }

    public static void h9x_free_handle(int h) {
        int generation = 0;
        if (h == 0) {
            return;
        }
        generation = ldu16(h + NP2HOSTDRV9X_HANDLE.generation);
        if (ld32(h + NP2HOSTDRV9X_HANDLE.sfnMap) != 0) {
            Hostdrvs.hostdrvs_freeshortnamemap(ld32(h + NP2HOSTDRV9X_HANDLE.sfnMap));
            st32(h + NP2HOSTDRV9X_HANDLE.sfnMap, 0);
            st32(h + NP2HOSTDRV9X_HANDLE.sfnCount, 0);
        }
        if (ld32(h + NP2HOSTDRV9X_HANDLE.handle) != 0 && ld32(h + NP2HOSTDRV9X_HANDLE.handle) != -1) {
            if (ldu8(h + NP2HOSTDRV9X_HANDLE.type) == 2) {
                Hostdrvwincompat.FindClose(ld32(h + NP2HOSTDRV9X_HANDLE.handle));
            } else {
                Hostdrvwincompat.CloseHandle(ld32(h + NP2HOSTDRV9X_HANDLE.handle));
            }
        }
        Libc.memset(h, 0, NP2HOSTDRV9X_HANDLE.SIZEOF);
        st16(h + NP2HOSTDRV9X_HANDLE.generation, generation);
        st32(h + NP2HOSTDRV9X_HANDLE.handle, -1);
    }

    public static void h9x_close_all() {
        int i = 0;
        for (i = 1; i < 4096; i++) {
            if (ldu8(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.type) != 0) {
                h9x_free_handle(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF);
            }
        }
    }

    public static int h9x_attrs_from_win(int attr) {
        int out = 0;
        if ((attr & 0x00000001) != 0) {
            out |= 0x01;
        }
        if ((attr & 0x00000002) != 0) {
            out |= 0x02;
        }
        if ((attr & 0x00000004) != 0) {
            out |= 0x04;
        }
        if ((attr & 0x00000010) != 0) {
            out |= 0x10;
        }
        if ((attr & 0x00000020) != 0) {
            out |= 0x20;
        }
        return out;
    }

    public static int h9x_attrs_to_win(int attr, int oldattr) {
        int out = oldattr & ~(0x00000080 | 0x00000001 | 0x00000002 | 0x00000004 | 0x00000020);
        if ((attr & 0x01) != 0) {
            out |= 0x00000001;
        }
        if ((attr & 0x02) != 0) {
            out |= 0x00000002;
        }
        if ((attr & 0x04) != 0) {
            out |= 0x00000004;
        }
        if ((attr & 0x20) != 0) {
            out |= 0x00000020;
        }
        if ((out & (0x00000010 | 0x00000001 | 0x00000002 | 0x00000004 | 0x00000020)) == 0) {
            out |= 0x00000080;
        }
        return out;
    }

    public static void h9x_filetime_to_dos(int ft, int date, int time) {
        final int fp = enter(16);
        final int local = fp + 0;
        final int d_p = fp + 8;
        st16(d_p, 0);
        final int t_p = fp + 12;
        st16(t_p, 0);
        if (Hostdrvwincompat.FileTimeToLocalFileTime(ft, local) != 0) {
            Hostdrvwincompat.FileTimeToDosDateTime(local, d_p, t_p);
        }
        st16(date, ldu16(d_p));
        st16(time, ldu16(t_p));
        leave(fp + 16);
    }

    public static int h9x_dos_to_filetime(int date, int time, int ft) {
        final int fp = enter(16);
        final int local = fp + 0;
        if (Hostdrvwincompat.DosDateTimeToFileTime(date, time, local) == 0) {
            leave(fp + 16);
            return 0;
        }
        return leave(fp + 16, Hostdrvwincompat.LocalFileTimeToFileTime(local, ft));
    }

    public static void h9x_write_dostime(int pir, int ft) {
        final int fp = enter(16);
        final int date_p = fp + 0;
        final int time_p = fp + 4;
        h9x_filetime_to_dos(ft, date_p, time_p);
        h9x_w16(pir, 40 + 0, ldu16(time_p));
        h9x_w16(pir, 40 + 2, ldu16(date_p));
        leave(fp + 16);
    }

    public static int h9x_open(int pir) {
        final int fp = enter(16448);
        final int path = fp + 0;
        int access = 0;
        int share = 0;
        int disposition = 0;
        int flags = 0x00000080;
        int existingAttr = 0;
        int lastError = 0;
        int namespaceChanged = 0;
        int mode = h9x_r8(pir, 4);
        int options = h9x_r16(pir, 24);
        int attr = h9x_r32(pir, 0);
        int index = 0;
        int file = 0;
        final int info = fp + 8192;
        int error = h9x_path_from_parsed(h9x_r32(pir, 12), path, 0);
        if (error != 0) {
            leave(fp + 16448);
            return error;
        }
        switch (mode & 0x0007) {
        case 0x0000:
        case 0x0003:
            access = 0x80000000;
            break;
        case 0x0001:
            access = 0x40000000;
            break;
        case 0x0002:
            access = 0x80000000 | 0x40000000;
            break;
        default:
            leave(fp + 16448);
            return 87;
        }
        if ((access & 0x80000000) != 0 && (s_h9xAcc & 0x01) == 0) {
            leave(fp + 16448);
            return 5;
        }
        if ((access & 0x40000000) != 0 && (s_h9xAcc & 0x02) == 0) {
            leave(fp + 16448);
            return 19;
        }
        switch (mode & 0x0070) {
        case 0x0010:
            share = 0;
            break;
        case 0x0020:
            share = 0x00000001;
            break;
        case 0x0030:
            share = 0x00000002;
            break;
        case 0x0040:
            share = 0x00000001 | 0x00000002;
            break;
        case 0x0000:
        case 0x0070:
            share = 0x00000001 | 0x00000002;
            break;
        default:
            share = 0x00000001;
            break;
        }
        switch (options & 0x00ff) {
        case 0x0001:
            disposition = 3;
            break;
        case 0x0002:
            disposition = 5;
            break;
        case 0x0010:
            disposition = 1;
            break;
        case 0x0011:
            disposition = 4;
            break;
        case 0x0012:
            disposition = 2;
            break;
        default:
            leave(fp + 16448);
            return 87;
        }
        if (disposition != 3 && (s_h9xAcc & 0x02) == 0) {
            leave(fp + 16448);
            return 19;
        }
        // ParsedPathがSFNで渡された場合はパス解決する
        if (disposition != 1) {
            final int resolvedPath = fp + 8244;
            int resolveError = h9x_path_from_parsed_existing(h9x_r32(pir, 12), resolvedPath, 0);
            if (resolveError == 0) {
                if (Hostdrvwincompat.hd_wcsicmp(path, resolvedPath) != 0) {
                }
                Hostdrvwincompat.hd_wcscpy(path, resolvedPath);
            } else if (resolveError != 2 || disposition != 4 && disposition != 2) {
                leave(fp + 16448);
                return resolveError;
            }
        }
        existingAttr = Hostdrvwincompat.GetFileAttributesW(path);
        if (existingAttr == 0xffffffff && (disposition == 1 || disposition == 4 || disposition == 2)) {
            // ParsedPathは大文字変換されている場合があるので、可能な限り元の大文字小文字を維持する
            h9x_preserve_unparsed_leaf_case(pir, path);
        }
        if (existingAttr != 0xffffffff && (existingAttr & 0x00000010) != 0) {
            flags |= 0x02000000;
        } else {
            flags = h9x_attrs_to_win(attr, 0x00000080);
        }
        // ハンドル割り当てを先にする。CREATE_ALWAYS/TRUNCATE_EXISTING後にハンドル枯渇で失敗すると、ファイル内容だけ消える可能性がある
        index = h9x_alloc_handle(1);
        if (index < 0) {
            leave(fp + 16448);
            return 4;
        }
        file = Hostdrvwincompat.CreateFileW(path, access, share, 0, disposition, flags, 0);
        lastError = Hostdrvwincompat.GetLastError();
        if (file == -1) {
            h9x_free_handle(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF);
            return leave(fp + 16448, h9x_map_error(lastError));
        }
        if (disposition == 1 || (disposition == 4 || disposition == 2) && lastError != 183) {
            namespaceChanged = 1;
        }
        if (namespaceChanged != 0) {
            Hostdrvs.hostdrvs_invalidateshortnamecache();
        }
        st32(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.handle, file);
        st32(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.desiredAccess, access);
        st32(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.shareMode, share);
        Hostdrvwincompat.hd_wcsncpy(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.path, path, 4096 - 1);
        h9x_w32(pir, 32, h9x_make_cookie(index));
        if (Hostdrvwincompat.GetFileInformationByHandle(file, info) != 0) {
            h9x_w32(pir, 36, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeLow));
            h9x_w32(pir, 0, h9x_attrs_from_win(ld32(info + BY_HANDLE_FILE_INFORMATION.dwFileAttributes)));
            h9x_write_dostime(pir, info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime);
        }
        if ((options & 0x00ff) == 0x0011) {
            h9x_w16(pir, 24, lastError == 183 ? 1 : 2);
        } else if ((options & 0x00ff) == 0x0012) {
            h9x_w16(pir, 24, lastError == 183 ? 3 : 2);
        } else if ((options & 0x00ff) == 0x0002) {
            h9x_w16(pir, 24, 3);
        } else if ((options & 0x00ff) == 0x0010) {
            h9x_w16(pir, 24, 2);
        } else {
            h9x_w16(pir, 24, 1);
        }
        leave(fp + 16448);
        return 0;
    }

    public static int h9x_close(int pir) {
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        int closeType = h9x_r8(pir, 4);
        if (h == 0) {
            return 6;
        }
        // 最後のハンドルが閉じられた時に閉じる
        if (closeType == 2) {
            h9x_free_handle(h);
        }
        return 0;
    }

    public static int h9x_readwrite(int pir, int write) {
        final int fp = enter(16);
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        int address = h9x_r32(pir, 20);
        int requested = h9x_r32(pir, 0);
        int position = h9x_r32(pir, 36);
        int doneTotal = 0;
        int buffer = 0;
        final int high_p = fp + 0;
        st32(high_p, 0);
        if (h == 0) {
            leave(fp + 16);
            return 6;
        }
        if (write != 0 && (s_h9xAcc & 0x02) == 0) {
            leave(fp + 16);
            return 19;
        }
        if (write == 0 && (s_h9xAcc & 0x01) == 0) {
            leave(fp + 16);
            return 5;
        }
        if (address == 0 && requested != 0) {
            leave(fp + 16);
            return 87;
        }
        if (requested != 0 && Integer.compareUnsigned(address + requested - 1, address) < 0) {
            leave(fp + 16);
            return 87;
        }
        // 先にメモリアクセスをする。読み込み中にページフォールトが出て中途半端になるのを避ける。
        if (requested != 0) {
            h9x_preflight_linear(address, requested, write != 0 ? 0 : 1);
        }
        if (Hostdrvwincompat.SetFilePointer(ld32(h + NP2HOSTDRV9X_HANDLE.handle), position, high_p, 0) == 0xffffffff && Hostdrvwincompat.GetLastError() != 0) {
            int e = h9x_last_error();
            leave(fp + 16);
            return e;
        }
        // DOS/IFSMgrはサイズ0で書き込むとその位置にEOFを設定する。WinAPI WriteFileはそれをしないので、SetEndOfFileで設定
        if (write != 0 && requested == 0) {
            int ok = 0;
            ok = Hostdrvwincompat.SetEndOfFile(ld32(h + NP2HOSTDRV9X_HANDLE.handle));
            if (ok == 0) {
                int error = h9x_last_error();
                h9x_w32(pir, 0, 0);
                leave(fp + 16);
                return error;
            }
            h9x_w32(pir, 0, 0);
            h9x_w32(pir, 36, position);
            leave(fp + 16);
            return 0;
        }
        buffer = Libc.malloc(0x10000);
        if (buffer == 0) {
            leave(fp + 16);
            return 8;
        }
        while (Integer.compareUnsigned(doneTotal, requested) < 0) {
            int chunk = requested - doneTotal;
            final int done_p = fp + 4;
            st32(done_p, 0);
            int ok = 0;
            int guest = address + doneTotal;
            if (Integer.compareUnsigned(chunk, 0x10000) > 0) {
                chunk = 0x10000;
            }
            if (write != 0) {
                h9x_memread(guest, buffer, chunk);
                ok = Hostdrvwincompat.WriteFile(ld32(h + NP2HOSTDRV9X_HANDLE.handle), buffer, chunk, done_p, 0);
            } else {
                ok = Hostdrvwincompat.ReadFile(ld32(h + NP2HOSTDRV9X_HANDLE.handle), buffer, chunk, done_p, 0);
                if (ok != 0 && ld32(done_p) != 0) {
                    h9x_memwrite(guest, buffer, ld32(done_p));
                }
            }
            if (ok == 0) {
                int error = h9x_last_error();
                Libc.free(buffer);
                h9x_w32(pir, 0, doneTotal);
                leave(fp + 16);
                return error;
            }
            doneTotal += ld32(done_p);
            if (Integer.compareUnsigned(ld32(done_p), chunk) < 0) {
                break;
            }
        }
        Libc.free(buffer);
        h9x_w32(pir, 0, doneTotal);
        h9x_w32(pir, 36, position + doneTotal);
        leave(fp + 16);
        return 0;
    }

    public static int h9x_seek(int pir) {
        final int fp = enter(16);
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        int method = 0;
        final int high_p = fp + 0;
        st32(high_p, 0);
        int pos = 0;
        if (h == 0) {
            leave(fp + 16);
            return 6;
        }
        if (h9x_r8(pir, 4) == 2) {
            method = 2;
        } else if (h9x_r8(pir, 4) == 0) {
            method = 0;
        } else {
            leave(fp + 16);
            return 87;
        }
        Hostdrvwincompat.SetLastError(0);
        pos = Hostdrvwincompat.SetFilePointer(ld32(h + NP2HOSTDRV9X_HANDLE.handle), h9x_r32(pir, 36), high_p, method);
        if (pos == 0xffffffff && Hostdrvwincompat.GetLastError() != 0) {
            return leave(fp + 16, h9x_last_error());
        }
        h9x_w32(pir, 36, pos);
        leave(fp + 16);
        return 0;
    }

    public static int h9x_commit(int pir) {
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        if (h == 0) {
            return 6;
        }
        return Hostdrvwincompat.FlushFileBuffers(ld32(h + NP2HOSTDRV9X_HANDLE.handle)) != 0 ? 0 : h9x_last_error();
    }

    public static int h9x_filelocks(int pir) {
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        int pos = h9x_r32(pir, 36);
        int len = h9x_r32(pir, 40);
        int ok = 0;
        if (h == 0) {
            return 6;
        }
        if (h9x_r8(pir, 4) == 1) {
            ok = Hostdrvwincompat.UnlockFile(ld32(h + NP2HOSTDRV9X_HANDLE.handle), pos, 0, len, 0);
        } else if (h9x_r8(pir, 4) == 0) {
            ok = Hostdrvwincompat.LockFile(ld32(h + NP2HOSTDRV9X_HANDLE.handle), pos, 0, len, 0);
        } else {
            return 87;
        }
        return ok != 0 ? 0 : h9x_last_error();
    }

    public static int h9x_filetimes(int pir) {
        final int fp = enter(32);
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        final int creation = fp + 0;
        final int access = fp + 8;
        final int write = fp + 16;
        int fn = h9x_r8(pir, 4);
        if (h == 0) {
            leave(fp + 32);
            return 6;
        }
        if (fn != 0 && fn != 1 && fn != 4 && fn != 5 && fn != 6 && fn != 7) {
            leave(fp + 32);
            return 1;
        }
        if ((fn & 1) == 0) {
            if (Hostdrvwincompat.GetFileTime(ld32(h + NP2HOSTDRV9X_HANDLE.handle), creation, access, write) == 0) {
                return leave(fp + 32, h9x_last_error());
            }
            if (fn == 6) {
                h9x_write_dostime(pir, creation);
            } else if (fn == 4) {
                h9x_write_dostime(pir, access);
            } else {
                h9x_write_dostime(pir, write);
            }
            leave(fp + 32);
            return 0;
        } else {
            int file = 0;
            final int value = fp + 24;
            int pc = 0;
            int pa = 0;
            int pw = 0;
            int attr = 0;
            int time = h9x_r16(pir, 40);
            int date = h9x_r16(pir, 40 + 2);
            int error = 0;
            if ((s_h9xAcc & 0x02) == 0) {
                leave(fp + 32);
                return 19;
            }
            if (h9x_dos_to_filetime(date, time, value) == 0) {
                leave(fp + 32);
                return 87;
            }
            if (fn == 7) {
                pc = value;
            } else if (fn == 5) {
                pa = value;
            } else {
                pw = value;
            }
            if (h9x_is_safe_stored_path(h + NP2HOSTDRV9X_HANDLE.path) == 0) {
                leave(fp + 32);
                return 5;
            }
            attr = Hostdrvwincompat.GetFileAttributesW(h + NP2HOSTDRV9X_HANDLE.path);
            if (attr == 0xffffffff) {
                return leave(fp + 32, h9x_last_error());
            }
            file = Hostdrvwincompat.CreateFileW(h + NP2HOSTDRV9X_HANDLE.path, 0x00000100, 0x00000001 | 0x00000002, 0, 3, (attr & 0x00000010) != 0 ? 0x02000000 : 0, 0);
            if (file == -1) {
                return leave(fp + 32, h9x_last_error());
            }
            error = Hostdrvwincompat.SetFileTime(file, pc, pa, pw) != 0 ? 0 : h9x_last_error();
            Hostdrvwincompat.CloseHandle(file);
            leave(fp + 32);
            return error;
        }
    }

    public static int h9x_delete(int pir) {
        final int fp = enter(8192);
        final int path = fp + 0;
        int attr = 0;
        int error = h9x_path_from_parsed_existing(h9x_r32(pir, 12), path, 0);
        if (error != 0) {
            leave(fp + 8192);
            return error;
        }
        if ((s_h9xAcc & 0x04) == 0) {
            leave(fp + 8192);
            return 5;
        }
        attr = Hostdrvwincompat.GetFileAttributesW(path);
        if (attr == 0xffffffff) {
            return leave(fp + 8192, h9x_last_error());
        }
        if ((attr & 0x00000010) != 0) {
            leave(fp + 8192);
            return 5;
        }
        if (Hostdrvwincompat.DeleteFileW(path) != 0) {
            Hostdrvs.hostdrvs_invalidateshortnamecache();
            leave(fp + 8192);
            return 0;
        }
        return leave(fp + 8192, h9x_last_error());
    }

    public static int h9x_write_parsed_dir_path(int address, int path) {
        int p = 0;
        int q = 0;
        int total = 0;
        int prefix = 0;
        int off = 0;
        int chars = 0;
        int elen = 0;
        int i = 0;
        if (address == 0 || address == 0xffffffff || path == 0) {
            return 87;
        }
        total = 4;
        prefix = 4;
        p = path;
        while (ldu16(p) != 0) {
            while (ldu16(p) == '\\' || ldu16(p) == '/') {
                p += 2;
            }
            if (ldu16(p) == 0) {
                break;
            }
            q = p;
            while (ldu16(q) != 0 && ldu16(q) != '\\' && ldu16(q) != '/') {
                q += 2;
            }
            chars = (q - p) / 2;
            if (chars == 0 || Integer.compareUnsigned(chars, 4096) >= 0) {
                return 206;
            }
            elen = 2 + chars * 2;
            if (Integer.compareUnsigned(total + elen + 2, 4 + 260 * 2) > 0) {
                return 206;
            }
            prefix = total;
            total += elen;
            p = q;
        }
        h9x_preflight_linear(address, total + 2, 1);
        Paging_h.cpu_lmemorywrite_w(address + 0, total & 0xffff, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_w(address + 2, prefix & 0xffff, 1 << 0 | 1 << 2 | 0);
        off = 4;
        p = path;
        while (ldu16(p) != 0) {
            while (ldu16(p) == '\\' || ldu16(p) == '/') {
                p += 2;
            }
            if (ldu16(p) == 0) {
                break;
            }
            q = p;
            while (ldu16(q) != 0 && ldu16(q) != '\\' && ldu16(q) != '/') {
                q += 2;
            }
            chars = (q - p) / 2;
            elen = 2 + chars * 2;
            Paging_h.cpu_lmemorywrite_w(address + off, elen & 0xffff, 1 << 0 | 1 << 2 | 0);
            for (i = 0; Integer.compareUnsigned(i, chars) < 0; i++) {
                Paging_h.cpu_lmemorywrite_w(address + off + 2 + i * 2, ldu16(p + i * 2), 1 << 0 | 1 << 2 | 0);
            }
            off += elen;
            p = q;
        }
        Paging_h.cpu_lmemorywrite_w(address + total, 0, 1 << 0 | 1 << 2 | 0);
        return 0;
    }

    public static int h9x_append_component(int dst, int component) {
        int used = 0;
        int add = 0;
        if (dst == 0 || component == 0 || ldu16(component) == 0) {
            return 87;
        }
        used = Hostdrvwincompat.hd_wcslen(dst);
        add = Hostdrvwincompat.hd_wcslen(component);
        if (Integer.compareUnsigned(used + (used != 0 ? 1 : 0) + add, 4096) >= 0) {
            return 206;
        }
        if (used != 0) {
            st16(dst + used++ * 2, '\\');
        }
        Hostdrvwincompat.hd_wcscpy(dst + used * 2, component);
        return 0;
    }

    public static int h9x_query_dir_path(int pir, int wantShort) {
        final int fp = enter(65648);
        int ppath = 0;
        int output = 0;
        int total = 0;
        final int off_p = fp + 0;
        int elementIndex = 0;
        int skipElements = 0;
        final int first = fp + 4;
        final int second = fp + 8196;
        final int input = fp + 16388;
        final int converted = fp + 24580;
        final int canonical = fp + 32772;
        final int host = fp + 40964;
        final int search = fp + 49156;
        final int fd = fp + 57348;
        int find = 0;
        int error = 0;
        int used = 0;
        ppath = h9x_r32(pir, 12);
        output = h9x_r32(pir, 16);
        if (ppath == 0 || output == 0 || output == 0xffffffff) {
            leave(fp + 65648);
            return 87;
        }
        total = Paging_h.cpu_lmemoryread_w(ppath, 1 << 2 | 0);
        if (total < 4 || total > 0x4000 || (total & 1) != 0) {
            leave(fp + 65648);
            return 13;
        }
        skipElements = 0;
        st32(off_p, 4);
        if (h9x_read_path_element(ppath, off_p, first, 8192 / 2) != 0 && h9x_read_path_element(ppath, off_p, second, 8192 / 2) != 0 && h9x_resource_element_equal(first, s_8) != 0 && h9x_resource_element_equal(second, s_9) != 0) {
            skipElements = 2;
        }
        st16(converted, 0);
        Hostdrvwincompat.hd_wcscpy(host, s_h9xRoot);
        st32(off_p, 4);
        elementIndex = 0;
        for (; ; ) {
            int before = 0;
            before = ld32(off_p);
            if (before == total) {
                break;
            }
            if (h9x_read_path_element(ppath, off_p, input, 8192 / 2) == 0) {
                leave(fp + 65648);
                return 13;
            }
            if (Integer.compareUnsigned(elementIndex, skipElements) < 0) {
                error = h9x_append_component(converted, input);
                if (error != 0) {
                    leave(fp + 65648);
                    return error;
                }
                elementIndex++;
                continue;
            }
            // LFNで名前解決できなければSFNを使う
            error = h9x_resolve_existing_component(host, input, 1, canonical, 8192 / 2);
            if (error != 0) {
                leave(fp + 65648);
                return error;
            }
            used = Hostdrvwincompat.hd_wcslen(host);
            if (Integer.compareUnsigned(used + 1 + Hostdrvwincompat.hd_wcslen(canonical), 4096) >= 0) {
                leave(fp + 65648);
                return 206;
            }
            Hostdrvwincompat.hd_wcscpy(search, host);
            used = Hostdrvwincompat.hd_wcslen(search);
            st16(search + used++ * 2, '\\');
            Hostdrvwincompat.hd_wcscpy(search + used * 2, canonical);
            find = Hostdrvwincompat.FindFirstFileW(search, fd);
            if (find == -1) {
                return leave(fp + 65648, h9x_last_error());
            }
            Hostdrvwincompat.FindClose(find);
            if ((ld32(fd + WIN32_FIND_DATAW.dwFileAttributes) & 0x00000010) == 0) {
                leave(fp + 65648);
                return 3;
            }
            if (wantShort != 0) {
                final int shortName = fp + 65612;
                error = h9x_sfn_get_short(host, fd + WIN32_FIND_DATAW.cFileName, shortName, 28 / 2);
                if (error != 0) {
                    leave(fp + 65648);
                    return error;
                }
                Hostdrvwincompat.hd_wcsncpy(input, shortName, 4096 - 1);
                st16(input + 8190, 0);
            } else {
                Hostdrvwincompat.hd_wcsncpy(input, fd + WIN32_FIND_DATAW.cFileName, 4096 - 1);
                st16(input + 8190, 0);
            }
            error = h9x_append_component(converted, input);
            if (error != 0) {
                leave(fp + 65648);
                return error;
            }
            error = h9x_append_component(host, canonical);
            if (error != 0) {
                leave(fp + 65648);
                return error;
            }
            elementIndex++;
        }
        error = h9x_write_parsed_dir_path(output, converted);
        if (error != 0) {
            leave(fp + 65648);
            return error;
        }
        h9x_trace_parsed_path(output);
        leave(fp + 65648);
        return 0;
    }

    public static int h9x_dir(int pir) {
        final int fp = enter(8192);
        final int path = fp + 0;
        int attr = 0;
        int fn = h9x_r8(pir, 4);
        int error = 0;
        h9x_trace_parsed_path(h9x_r32(pir, 12));
        if (fn == 3) {
            return leave(fp + 8192, h9x_query_dir_path(pir, 1));
        }
        if (fn == 4) {
            return leave(fp + 8192, h9x_query_dir_path(pir, 0));
        }
        if (fn == 0) {
            error = h9x_path_from_parsed(h9x_r32(pir, 12), path, 0);
        } else {
            error = h9x_path_from_parsed_existing(h9x_r32(pir, 12), path, 0);
        }
        if (error != 0) {
            leave(fp + 8192);
            return error;
        }
        switch (fn) {
        case 0:
            if ((s_h9xAcc & 0x02) == 0) {
                leave(fp + 8192);
                return 19;
            }
            if (Hostdrvwincompat.GetFileAttributesW(path) == 0xffffffff) {
                h9x_preserve_unparsed_leaf_case(pir, path);
            }
            if (Hostdrvwincompat.CreateDirectoryW(path, 0) != 0) {
                Hostdrvs.hostdrvs_invalidateshortnamecache();
                leave(fp + 8192);
                return 0;
            }
            return leave(fp + 8192, h9x_last_error());
        case 1:
            if ((s_h9xAcc & 0x04) == 0) {
                leave(fp + 8192);
                return 5;
            }
            // HOSTDRVルートの削除は拒否
            if (Hostdrvwincompat.hd_wcsicmp(path, s_h9xRoot) == 0) {
                leave(fp + 8192);
                return 5;
            }
            if (Hostdrvwincompat.RemoveDirectoryW(path) != 0) {
                Hostdrvs.hostdrvs_invalidateshortnamecache();
                leave(fp + 8192);
                return 0;
            }
            return leave(fp + 8192, h9x_last_error());
        case 2:
            attr = Hostdrvwincompat.GetFileAttributesW(path);
            if (attr == 0xffffffff) {
                return leave(fp + 8192, h9x_last_error());
            }
            return leave(fp + 8192, (attr & 0x00000010) != 0 ? 0 : 3);
        default:
            leave(fp + 8192);
            return 1;
        }
    }

    public static int h9x_fileattrib(int pir) {
        final int fp = enter(8240);
        final int path = fp + 0;
        final int data = fp + 8192;
        int fn = h9x_r8(pir, 4);
        int error = h9x_path_from_parsed_existing(h9x_r32(pir, 12), path, 0);
        if (error != 0) {
            leave(fp + 8240);
            return error;
        }
        if (Hostdrvwincompat.GetFileAttributesExW(path, 0, data) == 0) {
            return leave(fp + 8240, h9x_last_error());
        }
        switch (fn) {
        case 0:
            h9x_w32(pir, 0, h9x_attrs_from_win(ld32(data + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes)));
            leave(fp + 8240);
            return 0;
        case 1:
            if ((s_h9xAcc & 0x02) == 0) {
                leave(fp + 8240);
                return 19;
            }
            return leave(fp + 8240, Hostdrvwincompat.SetFileAttributesW(path, h9x_attrs_to_win(h9x_r32(pir, 0), ld32(data + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes))) != 0 ? 0 : h9x_last_error());
        case 2:
            h9x_w32(pir, 36, ld32(data + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeLow));
            leave(fp + 8240);
            return 0;
        case 4:
            h9x_write_dostime(pir, data + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime);
            leave(fp + 8240);
            return 0;
        case 6:
            h9x_write_dostime(pir, data + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime);
            leave(fp + 8240);
            return 0;
        case 8:
            h9x_write_dostime(pir, data + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime);
            leave(fp + 8240);
            return 0;
        case 3:
        case 5:
        case 7:
            {
                int h = 0;
                final int ft = fp + 8228;
                int pc = 0;
                int pa = 0;
                int pw = 0;
                int time = 0;
                int date = 0;
                if ((s_h9xAcc & 0x02) == 0) {
                    leave(fp + 8240);
                    return 19;
                }
                time = h9x_r16(pir, 40);
                date = h9x_r16(pir, 40 + 2);
                if (h9x_dos_to_filetime(date, time, ft) == 0) {
                    leave(fp + 8240);
                    return 87;
                }
                if (fn == 7) {
                    pc = ft;
                } else if (fn == 5) {
                    pa = ft;
                } else {
                    pw = ft;
                }
                h = Hostdrvwincompat.CreateFileW(path, 0x00000100, 0x00000001 | 0x00000002, 0, 3, (ld32(data + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) & 0x00000010) != 0 ? 0x02000000 : 0, 0);
                if (h == -1) {
                    return leave(fp + 8240, h9x_last_error());
                }
                if (Hostdrvwincompat.SetFileTime(h, pc, pa, pw) == 0) {
                    error = h9x_last_error();
                } else {
                    error = 0;
                }
                Hostdrvwincompat.CloseHandle(h);
                leave(fp + 8240);
                return error;
            }
        case 9:
            h9x_w32(pir, 40, 0);
            leave(fp + 8240);
            return 0;
        default:
            leave(fp + 8240);
            return 1;
        }
    }

    public static int h9x_rename(int pir) {
        final int fp = enter(16384);
        final int from = fp + 0;
        final int to = fp + 8192;
        int error = 0;
        if ((s_h9xAcc & 0x04) == 0 || (s_h9xAcc & 0x02) == 0) {
            leave(fp + 16384);
            return 5;
        }
        error = h9x_path_from_parsed_existing(h9x_r32(pir, 12), from, 0);
        if (error != 0) {
            leave(fp + 16384);
            return error;
        }
        if (Hostdrvwincompat.hd_wcsicmp(from, s_h9xRoot) == 0) {
            leave(fp + 16384);
            return 5;
        }
        error = h9x_path_from_parsed(h9x_r32(pir, 16), to, 0);
        if (error != 0) {
            leave(fp + 16384);
            return error;
        }
        h9x_preserve_unparsed_leaf_case(pir, to);
        if (Hostdrvwincompat.MoveFileW(from, to) != 0) {
            Hostdrvs.hostdrvs_invalidateshortnamecache();
            leave(fp + 16384);
            return 0;
        }
        return leave(fp + 16384, h9x_last_error());
    }

    public static int h9x_find_accept(int fd, int searchAttr, int allowDotEntry) {
        int attr = h9x_attrs_from_win(ld32(fd + WIN32_FIND_DATAW.dwFileAttributes));
        int must = searchAttr >>> 8 & 0x3f;
        int asked = searchAttr & 0x3f;
        if ((Hostdrvwincompat.hd_wcscmp(fd + WIN32_FIND_DATAW.cFileName, s_6) == 0 || Hostdrvwincompat.hd_wcscmp(fd + WIN32_FIND_DATAW.cFileName, s_7) == 0) && allowDotEntry == 0) {
            return 0;
        }
        if (((attr ^ asked) & must) != 0) {
            return 0;
        }
        if ((attr & (0x02 | 0x04 | 0x10) & ~asked) != 0) {
            return 0;
        }
        return 1;
    }

    public static void h9x_make_dot_find_data(int h, int fd, int name) {
        final int fp = enter(8240);
        final int target = fp + 0;
        final int info = fp + 8192;
        Libc.memset(fd, 0, WIN32_FIND_DATAW.SIZEOF);
        st32(fd + WIN32_FIND_DATAW.dwFileAttributes, 0x00000010);
        if (h != 0 && h9x_find_parent_path(h + NP2HOSTDRV9X_HANDLE.path, target, 8192 / 2) != 0) {
            if (Hostdrvwincompat.hd_wcscmp(name, s_7) == 0) {
                if (Hostdrvwincompat.PathRemoveFileSpecW(target) == 0) {
                    st16(target, 0);
                }
            }
            if (ldu16(target) != 0 && Hostdrvwincompat.GetFileAttributesExW(target, 0, info) != 0) {
                st32(fd + WIN32_FIND_DATAW.dwFileAttributes, ld32(info + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes));
                copy(fd + WIN32_FIND_DATAW.ftCreationTime, info + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime, FILETIME.SIZEOF);
                copy(fd + WIN32_FIND_DATAW.ftLastAccessTime, info + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime, FILETIME.SIZEOF);
                copy(fd + WIN32_FIND_DATAW.ftLastWriteTime, info + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime, FILETIME.SIZEOF);
                st32(fd + WIN32_FIND_DATAW.nFileSizeHigh, ld32(info + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeHigh));
                st32(fd + WIN32_FIND_DATAW.nFileSizeLow, ld32(info + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeLow));
            }
        }
        st32(fd + WIN32_FIND_DATAW.dwFileAttributes, ld32(fd + WIN32_FIND_DATAW.dwFileAttributes) | 0x00000010);
        Hostdrvwincompat.hd_wcsncpy(fd + WIN32_FIND_DATAW.cFileName, name, 8192 / 2 - 1);
        st16(fd + WIN32_FIND_DATAW.cFileName + 8190, 0);
        leave(fp + 8240);
    }

    public static int h9x_find_leaf_pattern(int path) {
        int slash1 = 0;
        int slash2 = 0;
        if (path == 0) {
            return 0;
        }
        slash1 = Hostdrvwincompat.hd_wcsrchr(path, '\\');
        slash2 = Hostdrvwincompat.hd_wcsrchr(path, '/');
        if (slash1 != 0 && slash2 != 0) {
            return (slash1 > slash2 ? slash1 : slash2) + 2;
        }
        if (slash1 != 0) {
            return slash1 + 2;
        }
        if (slash2 != 0) {
            return slash2 + 2;
        }
        return path;
    }

    /**
     * SFN対応検索
     */
    public static int h9x_find_start_sfn_pattern_fallback(int h) {
        final int fp = enter(16384);
        final int parent = fp + 0;
        final int enumPath = fp + 8192;
        int pattern = 0;
        if (h == 0) {
            leave(fp + 16384);
            return 0;
        }
        pattern = h9x_find_leaf_pattern(h + NP2HOSTDRV9X_HANDLE.path);
        if (pattern == 0 || Hostdrvwincompat.hd_wcschr(pattern, '~') == 0) {
            leave(fp + 16384);
            return 0;
        }
        if (h9x_find_parent_path(h + NP2HOSTDRV9X_HANDLE.path, parent, 8192 / 2) == 0) {
            leave(fp + 16384);
            return 0;
        }
        if (Hostdrvwincompat.PathCombineW(enumPath, parent, s_10) == 0) {
            leave(fp + 16384);
            return 0;
        }
        st32(h + NP2HOSTDRV9X_HANDLE.handle, Hostdrvwincompat.FindFirstFileW(enumPath, h + NP2HOSTDRV9X_HANDLE.findData));
        if (ld32(h + NP2HOSTDRV9X_HANDLE.handle) == -1) {
            leave(fp + 16384);
            return 0;
        }
        st8(h + NP2HOSTDRV9X_HANDLE.findFlags, ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) | 0x08);
        leave(fp + 16384);
        return 1;
    }

    public static int h9x_find_candidate_matches_pattern(int h, int fd) {
        final int fp = enter(32);
        final int shortName = fp + 0;
        int pattern = 0;
        if (h == 0 || fd == 0) {
            leave(fp + 32);
            return 0;
        }
        pattern = h9x_find_leaf_pattern(h + NP2HOSTDRV9X_HANDLE.path);
        if (pattern == 0 || ldu16(pattern) == 0) {
            leave(fp + 32);
            return 0;
        }
        if (Hostdrvwincompat.PathMatchSpecW(fd + WIN32_FIND_DATAW.cFileName, pattern) != 0) {
            leave(fp + 32);
            return 1;
        }
        if (ldu16(fd + WIN32_FIND_DATAW.cAlternateFileName) != 0 && Hostdrvwincompat.PathMatchSpecW(fd + WIN32_FIND_DATAW.cAlternateFileName, pattern) != 0) {
            leave(fp + 32);
            return 1;
        }
        if (h9x_find_get_short_name(h, fd, shortName, 28 / 2) != 0 && Hostdrvwincompat.PathMatchSpecW(shortName, pattern) != 0) {
            leave(fp + 32);
            return 1;
        }
        leave(fp + 32);
        return 0;
    }

    public static int h9x_find_next_accepted(int h) {
        for (; ; ) {
            if ((ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & 0x01) != 0) {
                st8(h + NP2HOSTDRV9X_HANDLE.findFlags, ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & (~0x01 & 0xff));
                h9x_make_dot_find_data(h, h + NP2HOSTDRV9X_HANDLE.findData, s_6);
                if (h9x_find_accept(h + NP2HOSTDRV9X_HANDLE.findData, ld32(h + NP2HOSTDRV9X_HANDLE.searchAttr), 1) != 0) {
                    return 1;
                }
                continue;
            }
            if ((ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & 0x02) != 0) {
                st8(h + NP2HOSTDRV9X_HANDLE.findFlags, ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & (~0x02 & 0xff));
                h9x_make_dot_find_data(h, h + NP2HOSTDRV9X_HANDLE.findData, s_7);
                if (h9x_find_accept(h + NP2HOSTDRV9X_HANDLE.findData, ld32(h + NP2HOSTDRV9X_HANDLE.searchAttr), 1) != 0) {
                    return 1;
                }
                continue;
            }
            if ((ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & 0x04) != 0) {
                int directError = 0;
                st8(h + NP2HOSTDRV9X_HANDLE.findFlags, ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & (~0x04 & 0xff));
                st32(h + NP2HOSTDRV9X_HANDLE.handle, Hostdrvwincompat.FindFirstFileW(h + NP2HOSTDRV9X_HANDLE.path, h + NP2HOSTDRV9X_HANDLE.findData));
                if (ld32(h + NP2HOSTDRV9X_HANDLE.handle) == -1) {
                    directError = Hostdrvwincompat.GetLastError();
                    if (h9x_find_start_sfn_pattern_fallback(h) == 0) {
                        Hostdrvwincompat.SetLastError(directError);
                        return 0;
                    }
                }
            } else {
                if (ld32(h + NP2HOSTDRV9X_HANDLE.handle) == 0 || ld32(h + NP2HOSTDRV9X_HANDLE.handle) == -1) {
                    Hostdrvwincompat.SetLastError(18);
                    return 0;
                }
                if (Hostdrvwincompat.FindNextFileW(ld32(h + NP2HOSTDRV9X_HANDLE.handle), h + NP2HOSTDRV9X_HANDLE.findData) == 0) {
                    return 0;
                }
            }
            if ((ldu8(h + NP2HOSTDRV9X_HANDLE.findFlags) & 0x08) != 0 && h9x_find_candidate_matches_pattern(h, h + NP2HOSTDRV9X_HANDLE.findData) == 0) {
                continue;
            }
            if (h9x_find_accept(h + NP2HOSTDRV9X_HANDLE.findData, ld32(h + NP2HOSTDRV9X_HANDLE.searchAttr), 0) != 0) {
                return 1;
            }
        }
    }

    public static void h9x_write_filetime(int addr, int ft) {
        h9x_w32(addr, 0, ld32(ft + FILETIME.dwLowDateTime));
        h9x_w32(addr, 4, ld32(ft + FILETIME.dwHighDateTime));
    }

    public static void h9x_write_unicode_fixed(int addr, int text, int chars) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, chars) < 0; i++) {
            int c = Integer.compareUnsigned(i, Hostdrvwincompat.hd_wcslen(text)) < 0 ? ldu16(text + i * 2) : 0;
            Paging_h.cpu_lmemorywrite_w(addr + i * 2, c, 1 << 0 | 1 << 2 | 0);
            if (c == 0) {
                for (i++; Integer.compareUnsigned(i, chars) < 0; i++) {
                    Paging_h.cpu_lmemorywrite_w(addr + i * 2, 0, 1 << 0 | 1 << 2 | 0);
                }
                break;
            }
        }
    }

    public static int h9x_write_parsed_path(int address, int path) {
        final int fp = enter(8192);
        final int copy = fp + 0;
        int element = 0;
        int offset = 4;
        int last = 4;
        int haveElement = 0;
        if (address == 0 || path == 0) {
            leave(fp + 8192);
            return 87;
        }
        if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(path), 260) >= 0) {
            leave(fp + 8192);
            return 206;
        }
        Hostdrvwincompat.hd_wcscpy(copy, path);
        element = copy;
        while (ldu16(element) == '\\' || ldu16(element) == '/') {
            element += 2;
        }
        while (ldu16(element) != 0) {
            int end = element;
            int chars = 0;
            int length = 0;
            int i = 0;
            while (ldu16(end) != 0 && ldu16(end) != '\\' && ldu16(end) != '/') {
                end += 2;
            }
            chars = (end - element) / 2;
            if (chars != 0) {
                length = 2 + chars * 2 & 0xffff;
                if (Integer.compareUnsigned(offset + length + 2, 0xffff) > 0) {
                    leave(fp + 8192);
                    return 206;
                }
                last = offset & 0xffff;
                Paging_h.cpu_lmemorywrite_w(address + offset, length, 1 << 0 | 1 << 2 | 0);
                for (i = 0; Integer.compareUnsigned(i, chars) < 0; i++) {
                    Paging_h.cpu_lmemorywrite_w(address + offset + 2 + i * 2, ldu16(element + i * 2), 1 << 0 | 1 << 2 | 0);
                }
                offset += length;
                haveElement = 1;
            }
            while (ldu16(end) == '\\' || ldu16(end) == '/') {
                end += 2;
            }
            element = end;
        }
        Paging_h.cpu_lmemorywrite_w(address + 0, offset & 0xffff, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_w(address + 2, haveElement != 0 ? last : 4, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_w(address + offset, 0, 1 << 0 | 1 << 2 | 0);
        leave(fp + 8192);
        return 0;
    }

    public static int h9x_find_pattern_is_root(int path) {
        final int fp = enter(8192);
        final int dir = fp + 0;
        int slash1 = 0;
        int slash2 = 0;
        int slash = 0;
        int length = 0;
        if (path == 0 || ldu16(path) == 0) {
            leave(fp + 8192);
            return 0;
        }
        Hostdrvwincompat.hd_wcsncpy(dir, path, 4096 - 1);
        st16(dir + 8190, 0);
        slash1 = Hostdrvwincompat.hd_wcsrchr(dir, '\\');
        slash2 = Hostdrvwincompat.hd_wcsrchr(dir, '/');
        slash = slash1 != 0 && slash2 != 0 ? (slash1 > slash2 ? slash1 : slash2) : slash1 != 0 ? slash1 : slash2;
        if (slash == 0) {
            leave(fp + 8192);
            return 0;
        }
        st16(slash, 0);
        length = Hostdrvwincompat.hd_wcslen(dir);
        while (Integer.compareUnsigned(length, 3) > 0 && (ldu16(dir + (length - 1) * 2) == '\\' || ldu16(dir + (length - 1) * 2) == '/')) {
            st16(dir + --length * 2, 0);
        }
        return leave(fp + 8192, Hostdrvwincompat.hd_wcsicmp(dir, s_h9xRoot) == 0 ? 1 : 0);
    }

    public static int h9x_find_pattern_matches_dot(int path, int name) {
        int slash1 = 0;
        int slash2 = 0;
        int slash = 0;
        int pattern = 0;
        if (path == 0 || name == 0) {
            return 0;
        }
        slash1 = Hostdrvwincompat.hd_wcsrchr(path, '\\');
        slash2 = Hostdrvwincompat.hd_wcsrchr(path, '/');
        slash = slash1 != 0 && slash2 != 0 ? (slash1 > slash2 ? slash1 : slash2) : slash1 != 0 ? slash1 : slash2;
        pattern = slash != 0 ? slash + 2 : path;
        if (Hostdrvwincompat.hd_wcscmp(pattern, s_10) == 0 || Hostdrvwincompat.hd_wcscmp(pattern, s_11) == 0) {
            return 1;
        }
        return Hostdrvwincompat.PathMatchSpecW(name, pattern) != 0 ? 1 : 0;
    }

    public static void h9x_fill_find_data(int address, int fd, int h) {
        final int fp = enter(8304);
        final int out = fp + 0;
        final int synthetic = fp + 8264;
        copy(out, fd, WIN32_FIND_DATAW.SIZEOF);
        if (ldu16(out + WIN32_FIND_DATAW.cAlternateFileName) == 0 && h != 0 && h9x_find_get_short_name(h, fd, synthetic, 28 / 2) != 0 && Hostdrvwincompat.hd_wcsicmp(synthetic, out + WIN32_FIND_DATAW.cFileName) != 0) {
            Hostdrvwincompat.hd_wcsncpy(out + WIN32_FIND_DATAW.cAlternateFileName, synthetic, 13);
            st16(out + WIN32_FIND_DATAW.cAlternateFileName + 26, 0);
        }
        h9x_w32(address, 0, ld32(out + WIN32_FIND_DATAW.dwFileAttributes));
        h9x_write_filetime(address + 4, out + WIN32_FIND_DATAW.ftCreationTime);
        h9x_write_filetime(address + 12, out + WIN32_FIND_DATAW.ftLastAccessTime);
        h9x_write_filetime(address + 20, out + WIN32_FIND_DATAW.ftLastWriteTime);
        h9x_w32(address, 28, ld32(out + WIN32_FIND_DATAW.nFileSizeHigh));
        h9x_w32(address, 32, ld32(out + WIN32_FIND_DATAW.nFileSizeLow));
        h9x_w32(address, 36, 0);
        h9x_w32(address, 40, 0);
        h9x_write_unicode_fixed(address + 44, out + WIN32_FIND_DATAW.cFileName, 260);
        h9x_write_unicode_fixed(address + 44 + 260 * 2, out + WIN32_FIND_DATAW.cAlternateFileName, 14);
        leave(fp + 8304);
    }

    public static int h9x_is_83_char(int c) {
        c = Libc.towupper(c) & 0xffff;
        if (c >= 'A' && c <= 'Z') {
            return 1;
        }
        if (c >= '0' && c <= '9') {
            return 1;
        }
        switch (c) {
        case 36:
        case 37:
        case 39:
        case 45:
        case 95:
        case 64:
        case 126:
        case 96:
        case 33:
        case 40:
        case 41:
        case 123:
        case 125:
        case 94:
        case 35:
        case 38:
            return 1;
        }
        return 0;
    }

    public static int h9x_is_plain_83_name(int src) {
        int dot = 0;
        int p = 0;
        int baseLen = 0;
        int extLen = 0;
        if (src == 0 || ldu16(src) == 0) {
            return 0;
        }
        for (p = src; ldu16(p) != 0; p += 2) {
            if (ldu16(p) == '.') {
                if (dot != 0) {
                    return 0;
                }
                dot = p;
            } else if (h9x_is_83_char(ldu16(p)) == 0) {
                return 0;
            }
        }
        baseLen = ((dot != 0 ? dot : p) - src) / 2;
        if (baseLen == 0 || Integer.compareUnsigned(baseLen, 8) > 0) {
            return 0;
        }
        if (dot != 0) {
            extLen = (p - dot) / 2 - 1;
            if (extLen == 0 || Integer.compareUnsigned(extLen, 3) > 0) {
                return 0;
            }
        }
        return 1;
    }

    public static void h9x_make_83_name(int h, int fd, int name) {
        final int fp = enter(64);
        final int mapped = fp + 0;
        final int temp = fp + 28;
        int i = 0;
        Libc.memset(name, 0, 13);
        // "."と".."はSFNアルゴリズムで名前変換しない
        if (Hostdrvwincompat.hd_wcscmp(fd + WIN32_FIND_DATAW.cFileName, s_6) == 0 || Hostdrvwincompat.hd_wcscmp(fd + WIN32_FIND_DATAW.cFileName, s_7) == 0) {
            Hostdrvwincompat.WideCharToMultiByte(1, 0, fd + WIN32_FIND_DATAW.cFileName, -1, name, 13, 0, 0);
            leave(fp + 64);
            return;
        }
        if (h != 0 && h9x_find_get_short_name(h, fd, mapped, 28 / 2) != 0) {
            if (Hostdrvwincompat.WideCharToMultiByte(1, 0, mapped, -1, name, 13, 0, 0) != 0) {
                leave(fp + 64);
                return;
            }
            Libc.memset(name, 0, 13);
        }
        // ホストファイルシステムがSFN情報を持っていたらそれを使う。そうでなければここでは空を返す
        if (ldu16(fd + WIN32_FIND_DATAW.cAlternateFileName) != 0) {
            if (Hostdrvwincompat.WideCharToMultiByte(1, 0, fd + WIN32_FIND_DATAW.cAlternateFileName, -1, name, 13, 0, 0) != 0) {
                leave(fp + 64);
                return;
            }
            Libc.memset(name, 0, 13);
        }
        if (h9x_is_plain_83_name(fd + WIN32_FIND_DATAW.cFileName) != 0) {
            for (i = 0; ldu16(fd + WIN32_FIND_DATAW.cFileName + i * 2) != 0 && Integer.compareUnsigned(i, 12) < 0; i++) {
                st16(temp + i * 2, Libc.towupper(ldu16(fd + WIN32_FIND_DATAW.cFileName + i * 2)) & 0xffff);
            }
            st16(temp + i * 2, 0);
            Hostdrvwincompat.WideCharToMultiByte(1, 0, temp, -1, name, 13, 0, 0);
        }
        leave(fp + 64);
    }

    public static int h9x_search_result_address(int pir) {
        int data = h9x_r32(pir, 20);
        int aux1 = h9x_r32(pir, 16);
        if (data != 0 && data != 0xffffffff) {
            return data;
        }
        if (aux1 != 0 && aux1 != 0xffffffff) {
            return aux1;
        }
        return 0;
    }

    public static void h9x_fill_search_entry(int address, int cookie, int h, int fd) {
        final int fp = enter(32);
        final int date_p = fp + 0;
        final int time_p = fp + 4;
        final int name = fp + 8;
        if (address == 0 || address == 0xffffffff) {
            leave(fp + 32);
            return;
        }
        h9x_w16(address, 17, cookie & 0xffff);
        h9x_filetime_to_dos(fd + WIN32_FIND_DATAW.ftLastWriteTime, date_p, time_p);
        h9x_w8(address, 21, h9x_attrs_from_win(ld32(fd + WIN32_FIND_DATAW.dwFileAttributes)) & 0xff);
        h9x_w16(address, 22, ldu16(time_p));
        h9x_w16(address, 24, ldu16(date_p));
        h9x_w32(address, 26, ld32(fd + WIN32_FIND_DATAW.nFileSizeLow));
        h9x_make_83_name(h, fd, name);
        h9x_memwrite(address + 30, name, 13);
        h9x_trace_guest_bytes(s_12, address, 48);
        leave(fp + 32);
    }

    public static void h9x_fill_volume_label_search_entry(int address) {
        final int fp = enter(16);
        final int name = fp + 0;
        if (address == 0 || address == 0xffffffff) {
            leave(fp + 16);
            return;
        }
        Libc.memset(name, 0, 13);
        Libc.memcpy(name, s_13, 12);
        h9x_w16(address, 17, 0xfffe);
        h9x_w8(address, 21, 0x08);
        h9x_w16(address, 22, 0);
        h9x_w16(address, 24, 0);
        h9x_w32(address, 26, 0);
        h9x_memwrite(address + 30, name, 13);
        h9x_trace_guest_bytes(s_14, address, 48);
        leave(fp + 16);
    }

    public static void h9x_fill_volume_label_find_data(int address) {
        final int fp = enter(8272);
        final int fd = fp + 0;
        Libc.memset(fd, 0, WIN32_FIND_DATAW.SIZEOF);
        st32(fd + WIN32_FIND_DATAW.dwFileAttributes, 0x08);
        Hostdrvwincompat.hd_wcscpy(fd + WIN32_FIND_DATAW.cFileName, s_15);
        h9x_fill_find_data(address, fd, 0);
        leave(fp + 8272);
    }

    public static int h9x_findopen_volume_label(int pir, int lfn) {
        int data = 0;
        if (lfn != 0) {
            data = h9x_r32(pir, 20);
            if (data == 0) {
                return 87;
            }
            h9x_fill_volume_label_find_data(data);
            h9x_w32(pir, 32, 0xfffffffe);
        } else {
            data = h9x_search_result_address(pir);
            if (data == 0) {
                return 87;
            }
            h9x_fill_volume_label_search_entry(data);
        }
        return 0;
    }

    public static int h9x_findopen_common(int pir, int lfn) {
        final int fp = enter(16464);
        final int path = fp + 0;
        int index = 0;
        int attr = h9x_r32(pir, 0);
        int error = 0;
        h9x_trace_parsed_path(h9x_r32(pir, 12));
        // ボリュームラベルの要求ならボリュームラベルを返す
        if ((attr & 0x3f & 0x08) != 0) {
            return leave(fp + 16464, h9x_findopen_volume_label(pir, lfn));
        }
        error = h9x_path_from_parsed_existing(h9x_r32(pir, 12), path, 1);
        if (error != 0) {
            leave(fp + 16464);
            return error;
        }
        index = h9x_alloc_handle(2);
        if (index < 0) {
            leave(fp + 16464);
            return 4;
        }
        st32(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.searchAttr, attr);
        Hostdrvwincompat.hd_wcsncpy(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.path, path, 4096 - 1);
        st16(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.path + 8190, 0);
        st8(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findFlags, 0x04);
        // ルートでないなら.と..を足す
        if (h9x_find_pattern_is_root(path) == 0) {
            final int dotData = fp + 8192;
            Libc.memset(dotData, 0, WIN32_FIND_DATAW.SIZEOF);
            st32(dotData + WIN32_FIND_DATAW.dwFileAttributes, 0x00000010);
            if (h9x_find_pattern_matches_dot(path, s_6) != 0) {
                Hostdrvwincompat.hd_wcscpy(dotData + WIN32_FIND_DATAW.cFileName, s_6);
                if (h9x_find_accept(dotData, attr, 1) != 0) {
                    st8(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findFlags, ldu8(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findFlags) | 0x01);
                }
            }
            if (h9x_find_pattern_matches_dot(path, s_7) != 0) {
                Hostdrvwincompat.hd_wcscpy(dotData + WIN32_FIND_DATAW.cFileName, s_7);
                if (h9x_find_accept(dotData, attr, 1) != 0) {
                    st8(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findFlags, ldu8(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findFlags) | 0x02);
                }
            }
        }
        if (h9x_find_next_accepted(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF) == 0) {
            error = h9x_last_error();
            h9x_free_handle(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF);
            leave(fp + 16464);
            return error;
        }
        h9x_w32(pir, 32, h9x_make_cookie(index));
        if (lfn != 0) {
            int data = h9x_r32(pir, 20);
            if (data == 0) {
                h9x_free_handle(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF);
                leave(fp + 16464);
                return 87;
            }
            h9x_fill_find_data(data, s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findData, s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF);
        } else {
            int data = h9x_search_result_address(pir);
            if (data == 0) {
                h9x_free_handle(s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF);
                leave(fp + 16464);
                return 87;
            }
            h9x_fill_search_entry(data, h9x_make_cookie(index), s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF, s_h9x + NP2HOSTDRV9X_STATE.files + index * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.findData);
        }
        leave(fp + 16464);
        return 0;
    }

    public static int h9x_findnext(int pir) {
        int fh = h9x_r32(pir, 32);
        int h = 0;
        int data = h9x_r32(pir, 20);
        if (fh == 0xfffffffe) {
            return 18;
        }
        h = h9x_get_handle(fh, 2);
        if (h == 0) {
            return 6;
        }
        if (data == 0) {
            return 87;
        }
        if (h9x_find_next_accepted(h) == 0) {
            int error = h9x_last_error();
            return error;
        }
        h9x_fill_find_data(data, h + NP2HOSTDRV9X_HANDLE.findData, h);
        return 0;
    }

    public static int h9x_findclose(int pir) {
        int fh = h9x_r32(pir, 32);
        int h = 0;
        if (fh == 0xfffffffe) {
            return 0;
        }
        h = h9x_get_handle(fh, 2);
        if (h == 0) {
            return 6;
        }
        h9x_free_handle(h);
        return 0;
    }

    public static int h9x_search(int pir) {
        int fn = h9x_r8(pir, 4);
        int data = h9x_search_result_address(pir);
        int h = 0;
        int cookie = 0;
        if (fn == 0) {
            int e = h9x_findopen_common(pir, 0);
            return e;
        }
        if (fn != 1) {
            return 1;
        }
        if (data == 0) {
            return 87;
        }
        h9x_trace_guest_bytes(s_16, data, 48);
        cookie = h9x_r16(data, 17);
        if ((cookie & 0xffff) == 0xfffe) {
            return 18;
        }
        h = h9x_get_search_handle(cookie & 0xffff);
        if (h == 0) {
            return 6;
        }
        if (h9x_find_next_accepted(h) == 0) {
            int e = h9x_last_error();
            return e;
        }
        h9x_fill_search_entry(data, h9x_make_cookie((h - (s_h9x + NP2HOSTDRV9X_STATE.files)) / NP2HOSTDRV9X_HANDLE.SIZEOF), h, h + NP2HOSTDRV9X_HANDLE.findData);
        return 0;
    }

    /**
     * Win95の場合ディスク容量が大きすぎるとおかしくなるので修正する
     */
    public static void h9x_fit_win95_disk_geometry(long totalBytes, long freeBytes, int sectorsPerCluster, int bytesPerSector, int freeClusters, int totalClusters) {
        int spc = 8;
        int bps = 512;
        long clusterBytes = 0;
        long total = 0;
        long freec = 0;
        for (; ; ) {
            clusterBytes = (spc & 0xffffffffL) * (bps & 0xffffffffL);
            total = Long.divideUnsigned(totalBytes, clusterBytes);
            if (Long.compareUnsigned(total, (long) 0x10000) <= 0 || Integer.compareUnsigned(spc, 0x8000) >= 0) {
                break;
            }
            spc <<= 1;
        }
        total = Long.divideUnsigned(totalBytes, clusterBytes);
        if (totalBytes != 0 && total == 0) {
            total = 1L;
        }
        if (Long.compareUnsigned(total, (long) 0xffff) > 0) {
            total = (long) 0xffff;
        }
        freec = Long.divideUnsigned(freeBytes, clusterBytes);
        if (Long.compareUnsigned(freec, total) > 0) {
            freec = total;
        }
        st32(sectorsPerCluster, spc);
        st32(bytesPerSector, bps);
        st32(totalClusters, (int) total);
        st32(freeClusters, (int) freec);
    }

    public static int h9x_getdiskinfo(int pir) {
        final int fp = enter(16);
        final int sectorsPerCluster_p = fp + 0;
        st32(sectorsPerCluster_p, 0);
        final int bytesPerSector_p = fp + 4;
        st32(bytesPerSector_p, 0);
        final int freeClusters_p = fp + 8;
        st32(freeClusters_p, 0);
        final int totalClusters_p = fp + 12;
        st32(totalClusters_p, 0);
        long clusterBytes = 0;
        long clusters = 0;
        long totalBytes = 0;
        long freeBytes = 0;
        if (s_h9xUseRealCapacity != 0) {
            if (Hostdrvwincompat.GetDiskFreeSpaceW(s_h9xRoot, sectorsPerCluster_p, bytesPerSector_p, freeClusters_p, totalClusters_p) == 0) {
                int e = h9x_last_error();
                leave(fp + 16);
                return e;
            }
            if (s_h9xWin95Compat != 0) {
                clusterBytes = (ld32(sectorsPerCluster_p) & 0xffffffffL) * (ld32(bytesPerSector_p) & 0xffffffffL);
                totalBytes = (ld32(totalClusters_p) & 0xffffffffL) * clusterBytes;
                freeBytes = (ld32(freeClusters_p) & 0xffffffffL) * clusterBytes;
                h9x_fit_win95_disk_geometry(totalBytes, freeBytes, sectorsPerCluster_p, bytesPerSector_p, freeClusters_p, totalClusters_p);
            }
        } else {
            totalBytes = (s_h9xFakeTotalMB & 0xffffffffL) * 1024L * 1024L;
            freeBytes = (s_h9xFakeFreeMB & 0xffffffffL) * 1024L * 1024L;
            if (s_h9xWin95Compat != 0) {
                h9x_fit_win95_disk_geometry(totalBytes, freeBytes, sectorsPerCluster_p, bytesPerSector_p, freeClusters_p, totalClusters_p);
            } else {
                st32(sectorsPerCluster_p, 8);
                st32(bytesPerSector_p, 512);
                clusterBytes = (ld32(sectorsPerCluster_p) & 0xffffffffL) * (ld32(bytesPerSector_p) & 0xffffffffL);
                clusters = Long.divideUnsigned(totalBytes, clusterBytes);
                if (Long.compareUnsigned(clusters, 0xffffffff & 0xffffffffL) > 0) {
                    clusters = 0xffffffff & 0xffffffffL;
                }
                st32(totalClusters_p, (int) clusters);
                clusters = Long.divideUnsigned(freeBytes, clusterBytes);
                if (Long.compareUnsigned(clusters, ld32(totalClusters_p) & 0xffffffffL) > 0) {
                    clusters = ld32(totalClusters_p) & 0xffffffffL;
                }
                st32(freeClusters_p, (int) clusters);
            }
        }
        h9x_w32(pir, 0, ld32(bytesPerSector_p));
        h9x_w16(pir, 24, ld32(sectorsPerCluster_p) & 0xffff);
        h9x_w32(pir, 40, ld32(freeClusters_p));
        h9x_w32(pir, 36, ld32(totalClusters_p));
        leave(fp + 16);
        return 0;
    }

    public static int h9x_flush(int pir) {
        int i = 0;
        for (i = 1; i < 4096; i++) {
            if (ldu8(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.type) == 1 && ld32(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.handle) != -1) {
                Hostdrvwincompat.FlushFileBuffers(ld32(s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF + NP2HOSTDRV9X_HANDLE.handle));
            }
        }
        return 0;
    }

    public static int h9x_handleinfo(int pir) {
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        if (h == 0) {
            return 6;
        }
        return 0;
    }

    public static int h9x_enumhandle(int pir) {
        final int fp = enter(64);
        int h = h9x_get_handle(h9x_r32(pir, 32), 1);
        int fn = h9x_r8(pir, 4);
        int data = h9x_r32(pir, 20);
        if (h == 0) {
            leave(fp + 64);
            return 6;
        }
        if (fn == 0) {
            final int info = fp + 0;
            if (data == 0 || Integer.compareUnsigned(h9x_r32(pir, 0), 52) < 0) {
                leave(fp + 64);
                return 87;
            }
            if (Hostdrvwincompat.GetFileInformationByHandle(ld32(h + NP2HOSTDRV9X_HANDLE.handle), info) == 0) {
                return leave(fp + 64, h9x_last_error());
            }
            h9x_w32(data, 0, ld32(info + BY_HANDLE_FILE_INFORMATION.dwFileAttributes));
            h9x_write_filetime(data + 4, info + BY_HANDLE_FILE_INFORMATION.ftCreationTime);
            h9x_write_filetime(data + 12, info + BY_HANDLE_FILE_INFORMATION.ftLastAccessTime);
            h9x_write_filetime(data + 20, info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime);
            h9x_w32(data, 28, ld32(info + BY_HANDLE_FILE_INFORMATION.dwVolumeSerialNumber));
            h9x_w32(data, 32, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeHigh));
            h9x_w32(data, 36, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeLow));
            h9x_w32(data, 40, ld32(info + BY_HANDLE_FILE_INFORMATION.nNumberOfLinks));
            h9x_w32(data, 44, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexHigh));
            h9x_w32(data, 48, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexLow));
            h9x_w32(pir, 0, 52);
            leave(fp + 64);
            return 0;
        }
        if (fn == 1) {
            int ppath = h9x_r32(pir, 12);
            int relative = h + NP2HOSTDRV9X_HANDLE.path;
            if (ppath == 0) {
                leave(fp + 64);
                return 87;
            }
            if (Hostdrvwincompat.hd_wcsnicmp(relative, s_h9xRoot, Hostdrvwincompat.hd_wcslen(s_h9xRoot)) == 0) {
                relative += Hostdrvwincompat.hd_wcslen(s_h9xRoot) * 2;
            }
            return leave(fp + 64, h9x_write_parsed_path(ppath, relative));
        }
        if (fn == 4) {
            leave(fp + 64);
            return 0;
        }
        leave(fp + 64);
        return 1;
    }

    public static int h9x_connect(int pir) {
        int type = h9x_r8(pir, 4);
        if (type != 0 && type != 1) {
            return 67;
        }
        if (h9x_is_our_resource(h9x_r32(pir, 12)) == 0) {
            return 67;
        }
        if (ldu16(s_h9xRoot) == 0 || ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0) {
            return 21;
        }
        h9x_w32(pir, 28, 1);
        h9x_w32(pir, 0, 2);
        return 0;
    }

    public static int h9x_query(int pir) {
        int level = h9x_r16(pir, 24);
        h9x_trace_parsed_path(h9x_r32(pir, 12));
        if (level == 0) {
            int ppath = h9x_r32(pir, 12);
            if (ppath != 0) {
                int error = h9x_write_parsed_path(ppath, s_17);
                if (error != 0) {
                    return error;
                }
            }
            h9x_w16(pir, 24, 0);
            h9x_w32(pir, 36, 0);
            return 0;
        }
        if (level == 2) {
            int data = h9x_r32(pir, 20);
            int capacity = h9x_r32(pir, 0);
            if (data != 0 && capacity != 0) {
                int copy = 7;
                if (Integer.compareUnsigned(copy, capacity) > 0) {
                    copy = capacity;
                }
                h9x_memwrite(data, h9x_query_fsname, copy);
                if (copy == capacity && capacity != 0) {
                    Paging_h.cpu_lmemorywrite_b(data + capacity - 1, 0, 1 << 0 | 1 << 2 | 0);
                }
            }
            h9x_w16(pir, 24, 0x00000002 | 0x00000004 | 0x00004000);
            h9x_w32(pir, 36, 4096);
            h9x_w32(pir, 0, 260 << 16 | 255);
            return 0;
        }
        return 1;
    }

    public static int h9x_fn_name(int fn) {
        switch (fn) {
        case 0:
            return s_18;
        case 1:
            return s_19;
        case 2:
            return s_20;
        case 10:
            return s_21;
        case 11:
            return s_22;
        case 12:
            return s_23;
        case 13:
            return s_24;
        case 14:
            return s_25;
        case 15:
            return s_26;
        case 16:
            return s_27;
        case 17:
            return s_28;
        case 18:
            return s_29;
        case 30:
            return s_30;
        case 31:
            return s_31;
        case 32:
            return s_32;
        case 33:
            return s_33;
        case 34:
            return s_34;
        case 35:
            return s_35;
        case 36:
            return s_36;
        case 37:
            return s_37;
        case 38:
            return s_38;
        case 39:
            return s_39;
        case 40:
            return s_40;
        case 41:
            return s_41;
        case 42:
            return s_42;
        case 43:
            return s_43;
        case 44:
            return s_44;
        case 45:
            return s_45;
        default:
            return s_46;
        }
    }

    public static void h9x_trace_guest_bytes(int label, int addr, int len) {
    }

    public static void h9x_trace_parsed_path(int ppath) {
    }

    public static int h9x_dispatch(int fn, int pir) {
        if (pir == 0) {
            return 87;
        }
        switch (fn) {
        case 30:
            return h9x_connect(pir);
        case 40:
            return 0;
        case 39:
            return h9x_query(pir);
        case 36:
            return h9x_open(pir);
        case 11:
            return h9x_close(pir);
        case 0:
            return h9x_readwrite(pir, 0);
        case 1:
            return h9x_readwrite(pir, 1);
        case 10:
            return h9x_seek(pir);
        case 12:
            return h9x_commit(pir);
        case 13:
            return h9x_filelocks(pir);
        case 14:
            return h9x_filetimes(pir);
        case 31:
            return h9x_delete(pir);
        case 32:
            return h9x_dir(pir);
        case 33:
            return h9x_fileattrib(pir);
        case 34:
            return h9x_flush(pir);
        case 35:
            return h9x_getdiskinfo(pir);
        case 37:
            return h9x_rename(pir);
        case 38:
            return h9x_search(pir);
        case 44:
            return h9x_findopen_common(pir, 1);
        case 2:
            return h9x_findnext(pir);
        case 18:
            return h9x_findclose(pir);
        case 16:
            return h9x_handleinfo(pir);
        case 17:
            return h9x_enumhandle(pir);
        case 15:
        case 41:
        case 42:
        case 43:
        case 45:
        default:
            return 1;
        }
    }

    public static void h9x_invoke() {
        final int fp = enter(16);
        final int call = fp + 0;
        int callAddr = 0;
        int error = 0;
        if (ld32(s_h9x + NP2HOSTDRV9X_STATE.dataAddr) == 0) {
            leave(fp + 16);
            return;
        }
        callAddr = ld32(s_h9x + NP2HOSTDRV9X_STATE.dataAddr);
        h9x_memread(callAddr, call, NP2HOSTDRV9X_CALL.SIZEOF);
        if (ld32(call + NP2HOSTDRV9X_CALL.signature) != 0x43583948 || ld32(call + NP2HOSTDRV9X_CALL.version) != 0x00010000 || ld32(call + NP2HOSTDRV9X_CALL.ioreq) == 0) {
            leave(fp + 16);
            return;
        }
        if (Integer.compareUnsigned(ld32(call + NP2HOSTDRV9X_CALL.function), 0x80000000) >= 0) {
            h9x_control_dispatch(ld32(call + NP2HOSTDRV9X_CALL.function), ld32(call + NP2HOSTDRV9X_CALL.ioreq));
            leave(fp + 16);
            return;
        }
        if (ldu16(s_h9xRoot) == 0 || ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0) {
            error = 21;
        } else {
            error = h9x_dispatch(ld32(call + NP2HOSTDRV9X_CALL.function), ld32(call + NP2HOSTDRV9X_CALL.ioreq));
        }
        h9x_set_error(ld32(call + NP2HOSTDRV9X_CALL.ioreq), error);
        leave(fp + 16);
    }

    public static int h9x_diag_name(int tag) {
        switch (tag) {
        case 0x01:
            return s_47;
        case 0x02:
            return s_48;
        case 0x03:
            return s_49;
        case 0x04:
            return s_50;
        case 0x05:
            return s_51;
        case 0x06:
            return s_52;
        case 0x07:
            return s_53;
        case 0x08:
            return s_54;
        case 0x09:
            return s_55;
        case 0x0a:
            return s_56;
        case 0x0b:
            return s_57;
        case 0x11:
            return s_58;
        case 0x20:
            return s_59;
        case 0x21:
            return s_60;
        case 0x81:
            return s_61;
        case 0x82:
            return s_62;
        case 0x84:
            return s_63;
        case 0x85:
            return s_64;
        case 0x87:
            return s_65;
        case 0x89:
            return s_66;
        case 0x8c:
            return s_67;
        default:
            return s_68;
        }
    }

    public static void h9x_o7e4(int port, int dat) {
        st32(s_h9x + NP2HOSTDRV9X_STATE.dataAddr, dat << 24 | ld32(s_h9x + NP2HOSTDRV9X_STATE.dataAddr) >>> 8);
    }

    public static void h9x_o7e6(int port, int dat) {
        if (dat == (lds8(h9x_o7e6_command + ld32(s_h9x + NP2HOSTDRV9X_STATE.commandPos)) & 0xff)) {
            st32(s_h9x + NP2HOSTDRV9X_STATE.commandPos, ld32(s_h9x + NP2HOSTDRV9X_STATE.commandPos) + 1);
            if (ld32(s_h9x + NP2HOSTDRV9X_STATE.commandPos) == 7 - 1) {
                // ページフォールト時に戻ってこられるようにコマンド位置更新は成功まで保留
                st32(s_h9x + NP2HOSTDRV9X_STATE.commandPos, 7 - 2);
                h9x_invoke();
                st32(s_h9x + NP2HOSTDRV9X_STATE.commandPos, 0);
                st32(s_h9x + NP2HOSTDRV9X_STATE.dataAddr, 0);
            }
        } else {
            st32(s_h9x + NP2HOSTDRV9X_STATE.commandPos, dat == (lds8(h9x_o7e6_command) & 0xff) ? 1 : 0);
        }
    }

    public static int h9x_i7e4(int port) {
        return 0x39;
    }

    public static int h9x_i7e6(int port) {
        return 0x21;
    }

    public static void hostdrv9x_updateHDrvRoot() {
        final int fp = enter(49168);
        final int configured = fp + 0;
        final int full = fp + 16388;
        int length = 0;
        int attributes = 0;
        Hostdrvs.hostdrvs_invalidateshortnamecache();
        Libc.memset(s_h9xRoot, 0, 8192);
        s_h9xAcc = 0;
        if (Integer.compareUnsigned(Libc.strlen(Pccore.np2cfg + NP2CFG.hdrvroot), 4096) >= 0) {
            leave(fp + 49168);
            return;
        }
        Milstr.milutf8_ncpy(configured, Pccore.np2cfg + NP2CFG.hdrvroot, 16388 / 4);
        if (Hostdrvwincompat.PathIsRelativeA(configured) != 0) {
            final int base = fp + 32776;
            int last = 0;
            {
                int hostBase = Dosio.file_getcd(s_69);
                if (hostBase == 0) {
                    leave(fp + 49168);
                    return;
                }
                Milstr.milutf8_ncpy(base, hostBase, 16388 / 4);
            }
            last = Libc.strrchr(base, '\\');
            if (last != 0) {
                st32(last + 4, 0);
            } else {
                st32(base, 0);
            }
            if (Integer.compareUnsigned(Libc.strlen(base) + Libc.strlen(configured), 4096) >= 0) {
                leave(fp + 49168);
                return;
            }
            Libc.strcat(base, configured);
            length = Hostdrvwincompat.GetFullPathNameA(base, 4096, full, 0);
        } else {
            length = Hostdrvwincompat.GetFullPathNameA(configured, 4096, full, 0);
        }
        if (length == 0 || Integer.compareUnsigned(length, 4096) >= 0) {
            leave(fp + 49168);
            return;
        }
        if (Hostdrvwincompat.MultiByteToWideChar(0, 0, full, -1, s_h9xRoot, 4096) == 0) {
            st16(s_h9xRoot, 0);
            leave(fp + 49168);
            return;
        }
        length = Hostdrvwincompat.hd_wcslen(s_h9xRoot);
        while (Integer.compareUnsigned(length, 3) > 0 && (ldu16(s_h9xRoot + (length - 1) * 2) == '\\' || ldu16(s_h9xRoot + (length - 1) * 2) == '/')) {
            st16(s_h9xRoot + --length * 2, 0);
        }
        attributes = Hostdrvwincompat.GetFileAttributesW(s_h9xRoot);
        if (attributes == 0xffffffff || (attributes & 0x00000010) == 0) {
            st16(s_h9xRoot, 0);
            leave(fp + 49168);
            return;
        }
        s_h9xAcc = ldu8(Pccore.np2cfg + NP2CFG.hdrvacc);
        leave(fp + 49168);
    }

    public static void hostdrv9x_initialize() {
        Libc.memset(s_h9x, 0, NP2HOSTDRV9X_STATE.SIZEOF);
        Hostdrvs.hostdrvs_invalidateshortnamecache();
        h9x_config_defaults();
        hostdrv9x_updateHDrvRoot();
    }

    public static void hostdrv9x_deinitialize() {
        h9x_close_all();
        Hostdrvs.hostdrvs_invalidateshortnamecache();
    }

    public static void hostdrv9x_reset() {
        hostdrv9x_deinitialize();
        Libc.memset(s_h9x, 0, NP2HOSTDRV9X_STATE.SIZEOF);
        h9x_config_defaults();
        hostdrv9x_updateHDrvRoot();
    }

    public static void hostdrv9x_bind() {
        if (ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0) {
            return;
        }
        // HOSTDRV for Win9x I/O ports
        Iocore.iocore_attachout(0x07e4, fp_h9x_o7e4);
        Iocore.iocore_attachout(0x07e6, fp_h9x_o7e6);
        Iocore.iocore_attachinp(0x07e4, fp_h9x_i7e4);
        Iocore.iocore_attachinp(0x07e6, fp_h9x_i7e6);
    }

    public static int h9x_sf_file_identity(int file, int record_) {
        final int fp = enter(64);
        final int info = fp + 0;
        if (record_ == 0 || file == 0 || file == -1) {
            leave(fp + 64);
            return 0;
        }
        if (Hostdrvwincompat.GetFileInformationByHandle(file, info) == 0) {
            leave(fp + 64);
            return 0;
        }
        st32(record_ + H9X_SF_FILE_RECORD.volumeSerialNumber, ld32(info + BY_HANDLE_FILE_INFORMATION.dwVolumeSerialNumber));
        st32(record_ + H9X_SF_FILE_RECORD.fileIndexHigh, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexHigh));
        st32(record_ + H9X_SF_FILE_RECORD.fileIndexLow, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexLow));
        st32(record_ + H9X_SF_FILE_RECORD.fileSizeHigh, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeHigh));
        st32(record_ + H9X_SF_FILE_RECORD.fileSizeLow, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeLow));
        st32(record_ + H9X_SF_FILE_RECORD.lastWriteTimeLow, ld32(info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime + FILETIME.dwLowDateTime));
        st32(record_ + H9X_SF_FILE_RECORD.lastWriteTimeHigh, ld32(info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime + FILETIME.dwHighDateTime));
        leave(fp + 64);
        return 1;
    }

    public static int h9x_sf_file_identity_matches(int record_, int info) {
        if (record_ == 0 || info == 0) {
            return 0;
        }
        return ld32(record_ + H9X_SF_FILE_RECORD.volumeSerialNumber) == ld32(info + BY_HANDLE_FILE_INFORMATION.dwVolumeSerialNumber) && ld32(record_ + H9X_SF_FILE_RECORD.fileIndexHigh) == ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexHigh) && ld32(record_ + H9X_SF_FILE_RECORD.fileIndexLow) == ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexLow) && ld32(record_ + H9X_SF_FILE_RECORD.fileSizeHigh) == ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeHigh) && ld32(record_ + H9X_SF_FILE_RECORD.fileSizeLow) == ld32(info + BY_HANDLE_FILE_INFORMATION.nFileSizeLow) && ld32(record_ + H9X_SF_FILE_RECORD.lastWriteTimeLow) == ld32(info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime + FILETIME.dwLowDateTime) && ld32(record_ + H9X_SF_FILE_RECORD.lastWriteTimeHigh) == ld32(info + BY_HANDLE_FILE_INFORMATION.ftLastWriteTime + FILETIME.dwHighDateTime) ? 1 : 0;
    }

    public static int hostdrv9x_sfsave(int sfh, int tbl) {
        final int fp = enter(8272);
        final int config = fp + 0;
        final int filesHeader = fp + 20;
        final int record_ = fp + 32;
        int count = 0;
        int i = 0;
        int ret = 0;
        count = 0;
        for (i = 1; Integer.compareUnsigned(i, 4096) < 0; i++) {
            int h = s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF;
            if (ldu8(h + NP2HOSTDRV9X_HANDLE.type) == 1 && ld32(h + NP2HOSTDRV9X_HANDLE.handle) != 0 && ld32(h + NP2HOSTDRV9X_HANDLE.handle) != -1 && ldu16(h + NP2HOSTDRV9X_HANDLE.path) != 0) {
                count++;
            }
        }
        Libc.memset(config, 0, NP2HOSTDRV9X_SFCONFIG.SIZEOF);
        st32(config + NP2HOSTDRV9X_SFCONFIG.version, 0);
        st32(config + NP2HOSTDRV9X_SFCONFIG.size, NP2HOSTDRV9X_SFCONFIG.SIZEOF + H9X_SF_FILES_HEADER.SIZEOF + count * H9X_SF_FILE_RECORD.SIZEOF);
        st8(config + NP2HOSTDRV9X_SFCONFIG.useRealCapacity, s_h9xUseRealCapacity);
        st8(config + NP2HOSTDRV9X_SFCONFIG.win95Compat, s_h9xWin95Compat);
        st32(config + NP2HOSTDRV9X_SFCONFIG.fakeTotalMB, s_h9xFakeTotalMB);
        st32(config + NP2HOSTDRV9X_SFCONFIG.fakeFreeMB, s_h9xFakeFreeMB);
        ret = Statsave.statflag_write(sfh, config, NP2HOSTDRV9X_SFCONFIG.SIZEOF);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 8272);
            return ret;
        }
        st32(filesHeader + H9X_SF_FILES_HEADER.magic, 0x31465839);
        st32(filesHeader + H9X_SF_FILES_HEADER.version, 1);
        st32(filesHeader + H9X_SF_FILES_HEADER.count, count);
        ret = Statsave.statflag_write(sfh, filesHeader, H9X_SF_FILES_HEADER.SIZEOF);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 8272);
            return ret;
        }
        for (i = 1; Integer.compareUnsigned(i, 4096) < 0; i++) {
            int h = s_h9x + NP2HOSTDRV9X_STATE.files + i * NP2HOSTDRV9X_HANDLE.SIZEOF;
            if (ldu8(h + NP2HOSTDRV9X_HANDLE.type) != 1 || ld32(h + NP2HOSTDRV9X_HANDLE.handle) == 0 || ld32(h + NP2HOSTDRV9X_HANDLE.handle) == -1 || ldu16(h + NP2HOSTDRV9X_HANDLE.path) == 0) {
                continue;
            }
            Libc.memset(record_, 0, H9X_SF_FILE_RECORD.SIZEOF);
            h9x_sf_file_identity(ld32(h + NP2HOSTDRV9X_HANDLE.handle), record_);
            st32(record_ + H9X_SF_FILE_RECORD.index, i);
            st16(record_ + H9X_SF_FILE_RECORD.generation, ldu16(h + NP2HOSTDRV9X_HANDLE.generation));
            st8(record_ + H9X_SF_FILE_RECORD.type, 1);
            st32(record_ + H9X_SF_FILE_RECORD.desiredAccess, ld32(h + NP2HOSTDRV9X_HANDLE.desiredAccess));
            st32(record_ + H9X_SF_FILE_RECORD.shareMode, ld32(h + NP2HOSTDRV9X_HANDLE.shareMode));
            Hostdrvwincompat.hd_wcsncpy(record_ + H9X_SF_FILE_RECORD.path, h + NP2HOSTDRV9X_HANDLE.path, 4096 - 1);
            st16(record_ + H9X_SF_FILE_RECORD.path + 8190, 0);
            ret = Statsave.statflag_write(sfh, record_, H9X_SF_FILE_RECORD.SIZEOF);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 8272);
                return ret;
            }
        }
        leave(fp + 8272);
        return Statsave_h.STATFLAG_SUCCESS;
    }

    public static int h9x_sfread_discard(int sfh, int size) {
        final int fp = enter(256);
        final int discard = fp + 0;
        int ret = 0;
        while (size != 0) {
            int step = Integer.compareUnsigned(size, 256) < 0 ? size : 256;
            ret = Statsave.statflag_read(sfh, discard, step);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 256);
                return ret;
            }
            size -= step;
        }
        leave(fp + 256);
        return Statsave_h.STATFLAG_SUCCESS;
    }

    public static void h9x_sf_restore_file(int record_) {
        final int fp = enter(64);
        int h = 0;
        final int info = fp + 0;
        int attr = 0;
        int flags = 0;
        int file = 0;
        if (record_ == 0 || ldu8(record_ + H9X_SF_FILE_RECORD.type) != 1 || ld32(record_ + H9X_SF_FILE_RECORD.index) == 0 || Integer.compareUnsigned(ld32(record_ + H9X_SF_FILE_RECORD.index), 4096) >= 0) {
            leave(fp + 64);
            return;
        }
        h = s_h9x + NP2HOSTDRV9X_STATE.files + ld32(record_ + H9X_SF_FILE_RECORD.index) * NP2HOSTDRV9X_HANDLE.SIZEOF;
        st16(h + NP2HOSTDRV9X_HANDLE.generation, ldu16(record_ + H9X_SF_FILE_RECORD.generation));
        if (ldu16(record_ + H9X_SF_FILE_RECORD.path) == 0 || h9x_is_safe_stored_path(record_ + H9X_SF_FILE_RECORD.path) == 0) {
            leave(fp + 64);
            return;
        }
        attr = Hostdrvwincompat.GetFileAttributesW(record_ + H9X_SF_FILE_RECORD.path);
        if (attr == 0xffffffff) {
            leave(fp + 64);
            return;
        }
        flags = (attr & 0x00000010) != 0 ? 0x02000000 : 0x00000080;
        file = Hostdrvwincompat.CreateFileW(record_ + H9X_SF_FILE_RECORD.path, ld32(record_ + H9X_SF_FILE_RECORD.desiredAccess), ld32(record_ + H9X_SF_FILE_RECORD.shareMode), 0, 3, flags, 0);
        if (file == -1) {
            leave(fp + 64);
            return;
        }
        if (Hostdrvwincompat.GetFileInformationByHandle(file, info) == 0 || h9x_sf_file_identity_matches(record_, info) == 0) {
            Hostdrvwincompat.CloseHandle(file);
            leave(fp + 64);
            return;
        }
        st8(h + NP2HOSTDRV9X_HANDLE.type, 1);
        st32(h + NP2HOSTDRV9X_HANDLE.handle, file);
        st32(h + NP2HOSTDRV9X_HANDLE.desiredAccess, ld32(record_ + H9X_SF_FILE_RECORD.desiredAccess));
        st32(h + NP2HOSTDRV9X_HANDLE.shareMode, ld32(record_ + H9X_SF_FILE_RECORD.shareMode));
        Hostdrvwincompat.hd_wcsncpy(h + NP2HOSTDRV9X_HANDLE.path, record_ + H9X_SF_FILE_RECORD.path, 4096 - 1);
        st16(h + NP2HOSTDRV9X_HANDLE.path + 8190, 0);
        leave(fp + 64);
    }

    public static int hostdrv9x_sfload(int sfh, int tbl) {
        final int fp = enter(8288);
        final int config = fp + 0;
        final int filesHeader = fp + 20;
        final int record_ = fp + 32;
        final int header = fp + 8268;
        int savedSize = 0;
        int payloadSize = 0;
        int copySize = 0;
        int extraSize = 0;
        int i = 0;
        int headerSize = 8;
        int configSize = NP2HOSTDRV9X_SFCONFIG.SIZEOF;
        int ret = 0;
        h9x_close_all();
        Libc.memset(config, 0, NP2HOSTDRV9X_SFCONFIG.SIZEOF);
        ret = Statsave.statflag_read(sfh, header, 8);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 8288);
            return ret;
        }
        if (ld32(header) != 0) {
            leave(fp + 8288);
            return Statsave_h.STATFLAG_VERSION;
        }
        st32(config + NP2HOSTDRV9X_SFCONFIG.version, ld32(header));
        st32(config + NP2HOSTDRV9X_SFCONFIG.size, ld32(header + 4));
        savedSize = ld32(header + 4);
        if (Integer.compareUnsigned(savedSize, headerSize) < 0) {
            leave(fp + 8288);
            return Statsave_h.STATFLAG_FAILURE;
        }
        payloadSize = savedSize - headerSize;
        copySize = payloadSize;
        if (Integer.compareUnsigned(copySize, configSize - headerSize) > 0) {
            copySize = configSize - headerSize;
        }
        if (copySize != 0) {
            ret = Statsave.statflag_read(sfh, config + headerSize, copySize);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 8288);
                return ret;
            }
        }
        extraSize = Integer.compareUnsigned(savedSize, configSize) > 0 ? savedSize - configSize : 0;
        if (Integer.compareUnsigned(payloadSize, copySize) > 0 && Integer.compareUnsigned(savedSize, configSize) <= 0) {
            ret = h9x_sfread_discard(sfh, payloadSize - copySize);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 8288);
                return ret;
            }
        }
        s_h9xUseRealCapacity = ldu8(config + NP2HOSTDRV9X_SFCONFIG.useRealCapacity) != 0 ? 1 : 0;
        s_h9xWin95Compat = ldu8(config + NP2HOSTDRV9X_SFCONFIG.win95Compat) != 0 ? 1 : 0;
        s_h9xFakeTotalMB = ld32(config + NP2HOSTDRV9X_SFCONFIG.fakeTotalMB) != 0 ? ld32(config + NP2HOSTDRV9X_SFCONFIG.fakeTotalMB) : 2048;
        if (Integer.compareUnsigned(ld32(config + NP2HOSTDRV9X_SFCONFIG.fakeFreeMB), s_h9xFakeTotalMB) <= 0) {
            s_h9xFakeFreeMB = ld32(config + NP2HOSTDRV9X_SFCONFIG.fakeFreeMB);
        } else {
            s_h9xFakeFreeMB = s_h9xFakeTotalMB;
        }
        if (Integer.compareUnsigned(extraSize, H9X_SF_FILES_HEADER.SIZEOF) >= 0) {
            ret = Statsave.statflag_read(sfh, filesHeader, H9X_SF_FILES_HEADER.SIZEOF);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 8288);
                return ret;
            }
            extraSize -= H9X_SF_FILES_HEADER.SIZEOF;
            if (ld32(filesHeader + H9X_SF_FILES_HEADER.magic) == 0x31465839 && ld32(filesHeader + H9X_SF_FILES_HEADER.version) == 1 && Integer.compareUnsigned(ld32(filesHeader + H9X_SF_FILES_HEADER.count), 4096 - 1) <= 0 && Integer.compareUnsigned(ld32(filesHeader + H9X_SF_FILES_HEADER.count), Integer.divideUnsigned(extraSize, H9X_SF_FILE_RECORD.SIZEOF)) <= 0) {
                for (i = 0; Integer.compareUnsigned(i, ld32(filesHeader + H9X_SF_FILES_HEADER.count)) < 0; i++) {
                    ret = Statsave.statflag_read(sfh, record_, H9X_SF_FILE_RECORD.SIZEOF);
                    if (ret != Statsave_h.STATFLAG_SUCCESS) {
                        leave(fp + 8288);
                        return ret;
                    }
                    extraSize -= H9X_SF_FILE_RECORD.SIZEOF;
                    st16(record_ + H9X_SF_FILE_RECORD.path + 8190, 0);
                    h9x_sf_restore_file(record_);
                }
            }
        }
        if (extraSize != 0) {
            ret = h9x_sfread_discard(sfh, extraSize);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 8288);
                return ret;
            }
        }
        leave(fp + 8288);
        return Statsave_h.STATFLAG_SUCCESS;
    }
}
