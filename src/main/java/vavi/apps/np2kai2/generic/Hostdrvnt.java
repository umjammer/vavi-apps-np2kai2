// ported from np2kai: generic/hostdrvnt.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.Statsave_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.i386c.ia32.Paging_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.BY_HANDLE_FILE_INFORMATION;
import vavi.apps.np2kai2.struct.FILETIME;
import vavi.apps.np2kai2.struct.HOSTDRVNT;
import vavi.apps.np2kai2.struct.HOSTDRVNT_INVOKEINFO;
import vavi.apps.np2kai2.struct.LARGE_INTEGER;
import vavi.apps.np2kai2.struct.MP2_FILE_FS_FULL_SIZE_INFORMATION;
import vavi.apps.np2kai2.struct.MP2_FILE_FS_SIZE_INFORMATION;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2HOSTDRVNT_FILEINFO;
import vavi.apps.np2kai2.struct.NP2_FILE_ACCESS_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_ALIGNMENT_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_ALLOCATION_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_ALL_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_ATTRIBUTE_TAG_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_BASIC_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_BOTH_DIR_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_DISPOSITION_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_EA_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_END_OF_FILE_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_FS_ATTRIBUTE_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_FS_DEVICE_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_FS_VOLUME_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_INTERNAL_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_MODE_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_NAMES_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_NAME_INFORMATION_FIXED;
import vavi.apps.np2kai2.struct.NP2_FILE_NOTIFY_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_OBJECT;
import vavi.apps.np2kai2.struct.NP2_FILE_POSITION_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_RENAME_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_FILE_STANDARD_INFORMATION;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_10;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_2;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_3;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_4;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_6;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_7;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_8;
import vavi.apps.np2kai2.struct.NP2_IO_STACK_LOCATION_anon_anon_9;
import vavi.apps.np2kai2.struct.NP2_UNICODE_STRING;
import vavi.apps.np2kai2.struct.ULARGE_INTEGER;
import vavi.apps.np2kai2.struct.WIN32_FILE_ATTRIBUTE_DATA;
import vavi.apps.np2kai2.struct.WIN32_FIND_DATAW;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hostdrvnt.c
 */
@SuppressWarnings("unused")
public final class Hostdrvnt {

    private Hostdrvnt() {}

    public static final int hostdrvNT = alloc(HOSTDRVNT.SIZEOF, 4);
    public static final int s_hdrvRoot = alloc(8192, 4);
    public static int s_hdrvAcc = 0;
    /**
     * I/O待機用いろいろ
     */
    public static int s_pendingListCount = 0;
    public static int s_pendingIrpListAddr = 0;
    public static int s_pendingAliveListAddr = 0;
    public static int s_pendingIndexOrCompleteCount = 0;
    public static int s_hThreadChangeFS = 0;
    public static int s_hChangeFSStopEvent = 0;
    public static int s_FSChanged = 0;
    public static int s_fsContextUserDataOffset = 0;
    /**
     * おぷしょん
     */
    public static int s_hostdrvNTOptions = 0x0;

    public static final int fp_hostdrvNT_bind = fn((Fn.V_) Hostdrvnt::hostdrvNT_bind);
    public static final int fp_hostdrvNT_i7ec = fn((Fn.I_I) Hostdrvnt::hostdrvNT_i7ec);
    public static final int fp_hostdrvNT_i7ee = fn((Fn.I_I) Hostdrvnt::hostdrvNT_i7ee);
    public static final int fp_hostdrvNT_o7ec = fn((Fn.V_II) Hostdrvnt::hostdrvNT_o7ec);
    public static final int fp_hostdrvNT_o7ee = fn((Fn.V_II) Hostdrvnt::hostdrvNT_o7ee);

    static final int s_0 = cstr("");
    static final int s_1 = cstr("C\000O\000N\000\000");
    static final int s_2 = cstr("P\000R\000N\000\000");
    static final int s_3 = cstr("A\000U\000X\000\000");
    static final int s_4 = cstr("N\000U\000L\000\000");
    static final int s_5 = cstr("C\000L\000O\000C\000K\000$\000\000");
    static final int s_6 = cstr("C\000O\000M\000\000");
    static final int s_7 = cstr("L\000P\000T\000\000");
    static final int s_8 = cstr(".\000\000");
    static final int s_9 = cstr(".\000.\000\000");
    static final int s_10 = cstr("\\\000\000");
    static final int s_11 = cstr("*\000\000");
    static final int s_12 = cstr("\\\000?\000?\000\\\000\000");
    static final int s_13 = cstr("\\\000?\000?\000\\\000z\000:\000\\\000\000");
    static final int s_14 = cstr("\\\000D\000o\000s\000D\000e\000v\000i\000c\000e\000s\000\\\000\000");
    static final int s_15 = cstr("\\\000D\000o\000s\000D\000e\000v\000i\000c\000e\000s\000\\\000z\000:\000\\\000\000");

    /**
     * 非Windows環境はファイル監視非対応とする。必要なら実装してもよい。
     */
    public static void hostdrvNT_stopMonitorChangeFS() {
        s_hThreadChangeFS = 0;
        s_hChangeFSStopEvent = 0;
    }

    public static void hostdrvNT_beginMonitorChangeFS() {
        hostdrvNT_stopMonitorChangeFS();
    }

    public static void hostdrvNT_invokeMonitorChangeFS() {
    }

    /**
     *  <summary>
     *  ホスト共有ドライブのルートパスを取得してUnicode文字列として記憶。最後の区切り文字（\）がある場合は削除する。
     *  </summary>
     */
    public static void hostdrvNT_updateHDrvRoot() {
        final int fp = enter(32784);
        final int cfghdrvroot = fp + 0;
        fill(cfghdrvroot, 0, 16388);
        st32(cfghdrvroot, 0);
        int slen = 0;
        Hostdrvs.hostdrvs_invalidateshortnamecache();
        // パス長さが制限オーバーならエラー
        if (Integer.compareUnsigned(Libc.strlen(Pccore.np2cfg + NP2CFG.hdrvroot), 4096) >= 0) {
            st16(s_hdrvRoot, 0);
            s_hdrvAcc = 0;
            leave(fp + 32784);
            return;
        }
        // 相対パスなら絶対パスへ変換
        if (Hostdrvwincompat.PathIsRelativeA(Pccore.np2cfg + NP2CFG.hdrvroot) != 0) {
            final int pathbuf = fp + 16388;
            fill(pathbuf, 0, 16388);
            st32(pathbuf, 0);
            int pathtmp = 0;
            {
                int hostBase = Dosio.file_getcd(s_0);
                if (hostBase == 0) {
                    st16(s_hdrvRoot, 0);
                    s_hdrvAcc = 0;
                    leave(fp + 32784);
                    return;
                }
                Milstr.milutf8_ncpy(pathbuf, hostBase, 16388 / 4);
            }
            pathtmp = Libc.strrchr(pathbuf, '\\');
            if (pathtmp != 0) {
                st32(pathtmp + 4, 0);
            } else {
                st32(pathbuf, 0);
            }
            Libc.strcat(pathbuf, Pccore.np2cfg + NP2CFG.hdrvroot);
            slen = Hostdrvwincompat.GetFullPathNameA(pathbuf, 4096, cfghdrvroot, 0);
            if (slen <= 0 || slen > 4096) {
                // 無効
                st16(s_hdrvRoot, 0);
                s_hdrvAcc = 0;
                leave(fp + 32784);
                return;
            }
        } else {
            // paths are compared with '\' separators
            slen = Hostdrvwincompat.GetFullPathNameA(Pccore.np2cfg + NP2CFG.hdrvroot, 4096, cfghdrvroot, 0);
            if (slen <= 0 || slen >= 4096) {
                st16(s_hdrvRoot, 0);
                s_hdrvAcc = 0;
                leave(fp + 32784);
                return;
            }
        }
        // パス長さが制限オーバーならエラー
        // 変換不要
        // Unicodeへ変換
        int lengthUnicode = Hostdrvwincompat.MultiByteToWideChar(0, 0, cfghdrvroot, Libc.strlen(cfghdrvroot) + 1, 0, 0);
        if (lengthUnicode < 0 || lengthUnicode > 4096) {
            st16(s_hdrvRoot, 0);
            s_hdrvAcc = 0;
            leave(fp + 32784);
            return;
        }
        Libc.memset(s_hdrvRoot, 0, 8192);
        Hostdrvwincompat.MultiByteToWideChar(65001, 0, cfghdrvroot, Libc.strlen(cfghdrvroot) + 1, s_hdrvRoot, lengthUnicode);
        // 最後の文字が\なら除去
        slen = Hostdrvwincompat.hd_wcslen(s_hdrvRoot);
        if (slen > 0 && ldu16(s_hdrvRoot + (slen - 1) * 2) == '\\' && !(slen == 3 && ldu16(s_hdrvRoot + 2) == ':' && ldu16(s_hdrvRoot + 4) == '\\')) {
            st16(s_hdrvRoot + (slen - 1) * 2, 0);
        }
        s_hdrvAcc = ldu8(Pccore.np2cfg + NP2CFG.hdrvacc);
        // モニター対象更新
        hostdrvNT_beginMonitorChangeFS();
        // 更新する
        s_FSChanged = 1;
        leave(fp + 32784);
    }

    public static int hostdrvNT_sfn_wtooem(int src, int dst, int cchDst) {
        if (src == 0 || dst == 0 || cchDst == 0 || Hostdrvwincompat.WideCharToMultiByte(65001, 0, src, -1, dst, cchDst, 0, 0) == 0) {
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

    public static int hostdrvNT_sfn_oemtow(int src, int dst, int cchDst) {
        return src != 0 && dst != 0 && cchDst != 0 && Hostdrvwincompat.MultiByteToWideChar(65001, 0, src, -1, dst, cchDst) != 0 ? 1 : 0;
    }

    /**
     * SFNマップからSFNを引く
     */
    public static int hostdrvNT_getAlternateShortName(int fi, int shortName, int cchShortName) {
        final int fp = enter(49216);
        final int parent = fp + 0;
        final int longName = fp + 8192;
        int sep = 0;
        if (fi == 0 || ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0 || shortName == 0 || cchShortName == 0 || ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) != 0) {
            leave(fp + 49216);
            return 0;
        }
        if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)), 8192 / 2) >= 0) {
            leave(fp + 49216);
            return 0;
        }
        Hostdrvwincompat.hd_wcscpy(parent, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
        sep = Hostdrvwincompat.hd_wcsrchr(parent, '\\');
        {
            int slash = Hostdrvwincompat.hd_wcsrchr(parent, '/');
            if (slash != 0 && (sep == 0 || slash > sep)) {
                sep = slash;
            }
        }
        if (sep == 0 || ldu16(sep + 2) == 0) {
            leave(fp + 49216);
            return 0;
        }
        if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(sep + 2), 8192 / 2) >= 0) {
            leave(fp + 49216);
            return 0;
        }
        Hostdrvwincompat.hd_wcscpy(longName, sep + 2);
        // ルートの時は\を残す
        if (sep == parent + 4 && ldu16(parent + 2) == ':') {
            st16(sep + 2, 0);
        } else if (sep == parent) {
            st16(sep + 2, 0);
        } else {
            st16(sep, 0);
        }
        {
            final int oemParent = fp + 16384;
            final int oemLong = fp + 32768;
            final int oemShort = fp + 49152;
            if (hostdrvNT_sfn_wtooem(parent, oemParent, 16384 / 1) == 0 || hostdrvNT_sfn_wtooem(longName, oemLong, 16384 / 1) == 0 || Hostdrvs.hostdrvs_lookupshortnamecached(oemParent, oemLong, oemShort, 64 / 1) == 0 || hostdrvNT_sfn_oemtow(oemShort, shortName, cchShortName) == 0) {
                leave(fp + 49216);
                return 0;
            }
            leave(fp + 49216);
            return 1;
        }
    }

    public static int hostdrvNT_getEmptyFile() {
        int i = 0;
        for (i = 1; i < 65536; i++) {
            // 0は使わないことにする
            if (ld32(hostdrvNT + HOSTDRVNT.files + i * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.fileName) == 0) {
                return i;
            }
        }
        return -1;
    }

    /**
     *  <summary>
     *  短いファイル名キャッシュ削除
     *  </summary>
     */
    public static void hostdrvNT_clearShortNameMap(int fi) {
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.sfnMap) != 0) {
            Hostdrvs.hostdrvs_freeshortnamemap(ld32(fi + NP2HOSTDRVNT_FILEINFO.sfnMap));
            st32(fi + NP2HOSTDRVNT_FILEINFO.sfnMap, 0);
        }
        st32(fi + NP2HOSTDRVNT_FILEINFO.sfnCount, 0);
        st8(fi + NP2HOSTDRVNT_FILEINFO.sfnMapBuilt, 0);
    }

    /**
     *  <summary>
     *  短いファイル名キャッシュがあるか確認（必要なら生成）
     *  </summary>
     */
    public static int hostdrvNT_ensureShortNameMap(int fi) {
        final int fp = enter(16400);
        final int entries_p = fp + 0;
        final int count_p = fp + 4;
        if (fi == 0 || ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0 || hostdrvNT_isSafeHostPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) == 0) {
            leave(fp + 16400);
            return 0;
        }
        if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.sfnMapBuilt) != 0) {
            leave(fp + 16400);
            return 1;
        }
        st32(entries_p, 0);
        st32(count_p, 0);
        {
            final int oemPath = fp + 8;
            if (hostdrvNT_sfn_wtooem(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), oemPath, 16384 / 1) == 0 || Hostdrvs.hostdrvs_getshortnamemap(oemPath, entries_p, count_p) != Common_h.SUCCESS) {
                leave(fp + 16400);
                return 0;
            }
        }
        st32(fi + NP2HOSTDRVNT_FILEINFO.sfnMap, ld32(entries_p));
        st32(fi + NP2HOSTDRVNT_FILEINFO.sfnCount, ld32(count_p));
        st8(fi + NP2HOSTDRVNT_FILEINFO.sfnMapBuilt, 1);
        leave(fp + 16400);
        return 1;
    }

    /**
     *  <summary>
     *  パスがHOSTDRVルート以下か確認　相対パスやシンボリックリンクを考慮しない形式的な確認
     *  </summary>
     *  <param name="path">確認したいパス</param>
     *  <returns></returns>
     */
    public static int hostdrvNT_isPathInsideRoot(int path) {
        int rootLen = 0;
        if (path == 0 || ldu16(s_hdrvRoot) == 0) {
            return 0;
        }
        rootLen = Hostdrvwincompat.hd_wcslen(s_hdrvRoot);
        if (Hostdrvwincompat.hd_wcsnicmp(path, s_hdrvRoot, rootLen) != 0) {
            return 0;
        }
        if (ldu16(path + rootLen * 2) == 0) {
            return 1;
        }
        if (rootLen != 0 && ldu16(s_hdrvRoot + (rootLen - 1) * 2) == '\\') {
            return 1;
        }
        return ldu16(path + rootLen * 2) == '\\' ? 1 : 0;
    }

    /**
     *  <summary>
     *  パスがHOSTDRVルート以下か確認　相対パスやシンボリックリンクも考慮
     *  </summary>
     *  <param name="path">確認したいパス</param>
     *  <returns></returns>
     */
    public static int hostdrvNT_isSafeHostPath(int path) {
        final int fp = enter(32768);
        final int current = fp + 0;
        final int relative = fp + 8192;
        final int component = fp + 16384;
        final int candidate = fp + 24576;
        int p = 0;
        int rootLen = 0;
        // 形式的な確認
        if (hostdrvNT_isPathInsideRoot(path) == 0) {
            leave(fp + 32768);
            return 0;
        }
        // HOSTDRVルートと同じなら安全
        rootLen = Hostdrvwincompat.hd_wcslen(s_hdrvRoot);
        if (ldu16(path + rootLen * 2) == 0) {
            leave(fp + 32768);
            return 1;
        }
        // パスの各階層ごとに問題ないか確認
        // パスからHOSTDRVルート部分をcurrentへ、残りをrelativeへ入れる
        Hostdrvwincompat.hd_wcscpy(current, s_hdrvRoot);
        Hostdrvwincompat.hd_wcsncpy(relative, path + rootLen * 2, 8192 / 2 - 1);
        st16(relative + 8190, 0);
        p = relative;
        while (ldu16(p) == '\\') {
            p += 2;
        }
        // relative先頭の\をとばす
        while (ldu16(p) != 0) {
            int next = Hostdrvwincompat.hd_wcschr(p, '\\');
            int len = next != 0 ? (next - p) / 2 : Hostdrvwincompat.hd_wcslen(p);
            int attrs = 0;
            // 現在の階層を抽出 長すぎるものは不可
            if (len == 0 || Integer.compareUnsigned(len, 8192 / 2) >= 0) {
                leave(fp + 32768);
                return 0;
            }
            Hostdrvwincompat.hd_wcsncpy(component, p, len);
            st16(component + len * 2, 0);
            // パス結合してシンボリックリンク等でないことを確認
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
            // 階層を1つ進める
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

    /**
     *  <summary>
     *  DOS/Windows予約名かを確認
     *  </summary>
     *  <param name="component"></param>
     *  <returns></returns>
     */
    public static int hostdrvNT_isReservedDosName(int component) {
        final int fp = enter(32);
        final int base = fp + 0;
        int i = 0;
        int len = 0;
        if (component == 0 || ldu16(component) == 0) {
            leave(fp + 32);
            return 0;
        }
        len = 0;
        while (ldu16(component + len * 2) != 0 && ldu16(component + len * 2) != '.' && ldu16(component + len * 2) != ':') {
            if (Integer.compareUnsigned(len + 1, 32 / 2) >= 0) {
                break;
            }
            st16(base + len * 2, ldu16(component + len * 2));
            len++;
        }
        while (len != 0 && (ldu16(base + (len - 1) * 2) == ' ' || ldu16(base + (len - 1) * 2) == '.')) {
            len--;
        }
        st16(base + len * 2, 0);
        for (i = 0; Integer.compareUnsigned(i, len) < 0; i++) {
            if (ldu16(base + i * 2) >= 'a' && ldu16(base + i * 2) <= 'z') {
                st16(base + i * 2, ldu16(base + i * 2) - ('a' - 'A') & 0xffff);
            }
        }
        if (Hostdrvwincompat.hd_wcscmp(base, s_1) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_2) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_3) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_4) == 0 || Hostdrvwincompat.hd_wcscmp(base, s_5) == 0) {
            leave(fp + 32);
            return 1;
        }
        if (len == 4 && (Hostdrvwincompat.hd_wcsncmp(base, s_6, 3) == 0 || Hostdrvwincompat.hd_wcsncmp(base, s_7, 3) == 0) && ldu16(base + 6) >= '1' && ldu16(base + 6) <= '9') {
            leave(fp + 32);
            return 1;
        }
        leave(fp + 32);
        return 0;
    }

    /**
     *  <summary>
     *  ゲストのパスを検証　予約名やドライブ区切り文字などをはじく
     *  </summary>
     *  <param name="path"></param>
     *  <returns></returns>
     */
    public static int hostdrvNT_validateVirtualPath(int path) {
        final int fp = enter(8192);
        final int component = fp + 0;
        int p = 0;
        if (path == 0) {
            leave(fp + 8192);
            return 0;
        }
        if (Hostdrvwincompat.hd_wcschr(path, ':') != 0 || Hostdrvwincompat.hd_wcschr(path, '/') != 0) {
            leave(fp + 8192);
            return 0;
        }
        p = path;
        while (ldu16(p) != 0) {
            int len = 0;
            while (ldu16(p) == '\\') {
                p += 2;
            }
            if (ldu16(p) == 0) {
                break;
            }
            len = 0;
            while (ldu16(p + len * 2) != 0 && ldu16(p + len * 2) != '\\') {
                if (ldu16(p + len * 2) < 0x20) {
                    leave(fp + 8192);
                    return 0;
                }
                len++;
            }
            if (Integer.compareUnsigned(len, 8192 / 2) >= 0) {
                leave(fp + 8192);
                return 0;
            }
            Hostdrvwincompat.hd_wcsncpy(component, p, len);
            st16(component + len * 2, 0);
            if (Hostdrvwincompat.hd_wcscmp(component, s_8) != 0 && Hostdrvwincompat.hd_wcscmp(component, s_9) != 0) {
                if (ldu16(component + (len - 1) * 2) == ' ' || ldu16(component + (len - 1) * 2) == '.') {
                    leave(fp + 8192);
                    return 0;
                }
                if (hostdrvNT_isReservedDosName(component) != 0) {
                    leave(fp + 8192);
                    return 0;
                }
            }
            p += len * 2;
        }
        leave(fp + 8192);
        return 1;
    }

    /**
     *  <summary>
     *  ハンドルからファイル詳細情報を取得
     *  </summary>
     */
    public static int hostdrvNT_getIdentityFromHandle(int hFile, int info) {
        if (hFile == 0 || hFile == -1 || info == 0) {
            return 0;
        }
        Libc.memset(info, 0, BY_HANDLE_FILE_INFORMATION.SIZEOF);
        return Hostdrvwincompat.GetFileInformationByHandle(hFile, info) != 0 ? 1 : 0;
    }

    /**
     *  <summary>
     *  パスからファイル詳細情報を取得
     *  </summary>
     */
    public static int hostdrvNT_getIdentityFromPath(int path, int isDirectory, int info) {
        int hFile = 0;
        int flags = 0;
        int result = 0;
        if (path == 0 || info == 0) {
            return 0;
        }
        if (hostdrvNT_isSafeHostPath(path) == 0) {
            return 0;
        }
        flags = isDirectory != 0 ? 0x02000000 : 0x00000080;
        hFile = Hostdrvwincompat.CreateFileW(path, 0x00000080, 0x00000001 | 0x00000002 | 0x00000004, 0, 3, flags, 0);
        if (hFile == -1) {
            return 0;
        }
        result = hostdrvNT_getIdentityFromHandle(hFile, info);
        Hostdrvwincompat.CloseHandle(hFile);
        return result;
    }

    /**
     *  <summary>
     *  ファイル同一性検証用の情報を保存
     *  </summary>
     */
    public static int hostdrvNT_captureDeleteIdentity(int fi) {
        final int fp = enter(64);
        final int info = fp + 0;
        int result = 0;
        if (fi == 0 || ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0 || ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) != 0) {
            leave(fp + 64);
            return 0;
        }
        result = hostdrvNT_getIdentityFromHandle(ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile), info);
        if (result == 0) {
            result = hostdrvNT_getIdentityFromPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory), info);
        }
        if (result == 0) {
            st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
            leave(fp + 64);
            return 0;
        }
        st32(fi + NP2HOSTDRVNT_FILEINFO.deleteVolumeSerialNumber, ld32(info + BY_HANDLE_FILE_INFORMATION.dwVolumeSerialNumber));
        st32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexHigh, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexHigh));
        st32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexLow, ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexLow));
        st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 1);
        leave(fp + 64);
        return 1;
    }

    /**
     *  <summary>
     *  先所するファイルが開いたものと同一かを確認
     *  </summary>
     */
    public static int hostdrvNT_deleteIdentityMatchesPath(int fi) {
        final int fp = enter(64);
        final int info = fp + 0;
        if (fi == 0 || ldu8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid) == 0 || ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0 || ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) != 0) {
            leave(fp + 64);
            return 0;
        }
        if (hostdrvNT_getIdentityFromPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory), info) == 0) {
            leave(fp + 64);
            return 0;
        }
        return leave(fp + 64, ld32(info + BY_HANDLE_FILE_INFORMATION.dwVolumeSerialNumber) == ld32(fi + NP2HOSTDRVNT_FILEINFO.deleteVolumeSerialNumber) && ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexHigh) == ld32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexHigh) && ld32(info + BY_HANDLE_FILE_INFORMATION.nFileIndexLow) == ld32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexLow) ? 1 : 0);
    }

    public static void hostdrvNT_preCloseFile(int index) {
        if (ld32(hostdrvNT + HOSTDRVNT.files + index * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.hFile) != 0 && ld32(hostdrvNT + HOSTDRVNT.files + index * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.hFile) != -1) {
            Hostdrvwincompat.CloseHandle(ld32(hostdrvNT + HOSTDRVNT.files + index * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.hFile));
            st32(hostdrvNT + HOSTDRVNT.files + index * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.hFile, 0);
        }
    }

    public static void hostdrvNT_closeFile(int index) {
        int fi = hostdrvNT + HOSTDRVNT.files + index * NP2HOSTDRVNT_FILEINFO.SIZEOF;
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) != 0 && ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) != -1) {
            Hostdrvwincompat.FindClose(ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile));
            st32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile, 0);
        }
        hostdrvNT_clearShortNameMap(fi);
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile) != 0 && ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile) != -1) {
            Hostdrvwincompat.CloseHandle(ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile));
            st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, 0);
        }
        if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose) != 0) {
            // ファイル同一性が確認できなかった場合は削除しない
            if ((s_hdrvAcc & Hostdrv_h.HDFMODE_DELETE) != 0 && ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) == 0 && hostdrvNT_deleteIdentityMatchesPath(fi) != 0) {
                int deleted = ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0 ? Hostdrvwincompat.RemoveDirectoryW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) : Hostdrvwincompat.DeleteFileW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
                if (deleted != 0) {
                    hostdrvNT_notifyChange(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0x00000002, 0);
                }
            }
            st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
            st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
        }
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName) != 0) {
            Libc.free(ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName));
            st32(fi + NP2HOSTDRVNT_FILEINFO.fileName, 0);
        }
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) != 0) {
            Libc.free(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
            st32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName, 0);
        }
    }

    public static void hostdrvNT_closeAllFiles() {
        int i = 0;
        // 0は使わないことにする
        for (i = 1; i < 65536; i++) {
            hostdrvNT_closeFile(i);
        }
    }

    public static int hostdrvNT_reopenFile(int index) {
        int fh = 0;
        int fi = 0;
        if (index < 0 || index >= 65536) {
            return 0;
        }
        fi = hostdrvNT + HOSTDRVNT.files + index * NP2HOSTDRVNT_FILEINFO.SIZEOF;
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName) == 0 || ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0 || hostdrvNT_isSafeHostPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) == 0) {
            return 0;
        }
        fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
        if (fh == 0 || fh == -1) {
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
                // ディレクトリの場合の特例（実質的にディレクトリ日付変更専用）
                if (st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, Hostdrvwincompat.CreateFileW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0x00000100, 0x00000001 | 0x00000002, 0, 3, 0x02000000, 0)) == -1) {
                    int error = Hostdrvwincompat.GetLastError();
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, 0);
                    return 0;
                }
            } else {
                // ファイルの場合
                if (st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, Hostdrvwincompat.CreateFileW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), ld32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPIDesiredAccess), ld32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvShareAccess), 0, 3, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvFileAttributes), 0)) == -1) {
                    int error = Hostdrvwincompat.GetLastError();
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, 0);
                    return 0;
                }
            }
        }
        if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose) != 0 && ldu8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid) == 0) {
            hostdrvNT_captureDeleteIdentity(fi);
        }
        return 1;
    }

    public static int hostdrvNT_resolveShortPath(int hostPath) {
        final int fp = enter(73792);
        final int current = fp + 0;
        final int relative = fp + 8192;
        final int component = fp + 16384;
        final int candidate = fp + 24576;
        final int mapped = fp + 32768;
        int p = 0;
        int rootLen = 0;
        if (hostPath == 0 || ldu16(hostPath) == 0) {
            leave(fp + 73792);
            return 1;
        }
        rootLen = Hostdrvwincompat.hd_wcslen(s_hdrvRoot);
        if (hostdrvNT_isPathInsideRoot(hostPath) == 0) {
            leave(fp + 73792);
            return 1;
        }
        Hostdrvwincompat.hd_wcscpy(current, s_hdrvRoot);
        Hostdrvwincompat.hd_wcsncpy(relative, hostPath + rootLen * 2, 4096 - 1);
        st16(relative + 8190, 0);
        p = relative;
        while (ldu16(p) == '\\') {
            p += 2;
        }
        while (ldu16(p) != 0) {
            int next = 0;
            int len = 0;
            int usedSynthetic = 0;
            next = Hostdrvwincompat.hd_wcschr(p, '\\');
            len = next != 0 ? (next - p) / 2 : Hostdrvwincompat.hd_wcslen(p);
            if (Integer.compareUnsigned(len, 4096) >= 0) {
                leave(fp + 73792);
                return 1;
            }
            Hostdrvwincompat.hd_wcsncpy(component, p, len);
            st16(component + len * 2, 0);
            usedSynthetic = 0;
            if (Hostdrvwincompat.PathCombineW(candidate, current, component) == 0) {
                leave(fp + 73792);
                return 1;
            }
            // LFNのまま存在するならOK　そうでないならSFN変換
            {
                int candidateAttr = Hostdrvwincompat.GetFileAttributesW(candidate);
                if (candidateAttr != 0xffffffff && (candidateAttr & 0x00000400) != 0) {
                    leave(fp + 73792);
                    return 1;
                }
                if (candidateAttr == 0xffffffff) {
                    final int oemCurrent = fp + 40960;
                    final int oemComponent = fp + 57344;
                    final int oemMapped = fp + 57408;
                    if (hostdrvNT_sfn_wtooem(current, oemCurrent, 16384 / 1) != 0 && hostdrvNT_sfn_wtooem(component, oemComponent, 64 / 1) != 0 && Hostdrvs.hostdrvs_lookuplongnamecached(oemCurrent, oemComponent, oemMapped, 16384 / 1, 0) != 0 && hostdrvNT_sfn_oemtow(oemMapped, mapped, 8192 / 2) != 0) {
                        if (Hostdrvwincompat.PathCombineW(candidate, current, mapped) == 0) {
                            leave(fp + 73792);
                            return 1;
                        }
                        usedSynthetic = 1;
                    }
                }
            }
            {
                int resolvedAttr = Hostdrvwincompat.GetFileAttributesW(candidate);
                if (resolvedAttr == 0xffffffff && usedSynthetic != 0) {
                    // 何か変わってしまっているのでSFNキャッシュを消す
                    Hostdrvs.hostdrvs_invalidateshortnamecache();
                    leave(fp + 73792);
                    return 1;
                }
                if (resolvedAttr != 0xffffffff && (resolvedAttr & 0x00000400) != 0) {
                    leave(fp + 73792);
                    return 1;
                }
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
        Hostdrvwincompat.hd_wcscpy(hostPath, current);
        return leave(fp + 73792, hostdrvNT_isPathInsideRoot(hostPath) != 0 ? 0 : 1);
    }

    public static int hostdrvNT_getHostPath(int virPath, int hostPath, int isRoot, int getTargetDir) {
        final int fp = enter(16384);
        final int hdrvPath = fp + 0;
        final int pathTmp = fp + 8192;
        Hostdrvwincompat.hd_wcscpy(hdrvPath, s_hdrvRoot);
        if (hostdrvNT_validateVirtualPath(virPath) == 0) {
            leave(fp + 16384);
            return 1;
        }
        // ホストのパスと結合
        if (ldu16(virPath) == '\\') {
            virPath += 2;
        }
        st16(hostPath, 0);
        if (Hostdrvwincompat.PathCombineW(pathTmp, hdrvPath, virPath) == 0) {
            leave(fp + 16384);
            return 1;
        }
        // .と..を消す
        if (Hostdrvwincompat.PathCanonicalizeW(hostPath, pathTmp) == 0) {
            leave(fp + 16384);
            return 1;
        }
        // ホストのパス部分が無くなっていたら拒否
        if (hostdrvNT_isPathInsideRoot(hostPath) == 0) {
            leave(fp + 16384);
            return 1;
        }
        if (hostdrvNT_resolveShortPath(hostPath) != 0) {
            leave(fp + 16384);
            return 1;
        }
        if (hostdrvNT_isPathInsideRoot(hostPath) == 0) {
            leave(fp + 16384);
            return 1;
        }
        // ルートディレクトリ判定
        st8(isRoot, Hostdrvwincompat.hd_wcsicmp(hostPath, hdrvPath) == 0 ? 1 : 0);
        // 必要ならファイル名からそのファイルのディレクトリパスへ変換
        if (getTargetDir != 0) {
            if (ldu8(isRoot) != 0) {
                // ルートならホストのパスと同じ
                Hostdrvwincompat.hd_wcscpy(hostPath, hdrvPath);
            } else {
                // 最後の区切り文字以降を削除
                int sepaPos = Hostdrvwincompat.hd_wcsrchr(hostPath, '\\');
                if (sepaPos != 0) {
                    st16(sepaPos, 0);
                }
            }
        }
        leave(fp + 16384);
        return 0;
    }

    public static int hostdrvNT_hasInvalidWildcard(int name) {
        int i = 0;
        int hasWildcard = 0;
        for (i = 0; ldu16(name + i * 2) != 0; i++) {
            int c = ldu16(name + i * 2);
            if (hasWildcard == 0) {
                if (c == '*' || c == '?') {
                    hasWildcard = 1;
                }
            } else {
                if (c == '\\') {
                    return 1;
                }
            }
        }
        return 0;
    }

    public static void hostdrvNT_memread(int vaddr, int buffer, int size) {
        int readaddr = vaddr;
        int readsize = size;
        int readptr = buffer;
        while (Integer.compareUnsigned(readsize, 4) >= 0) {
            st32(readptr, Paging_h.cpu_lmemoryread_d(readaddr, 1 << 2 | 0));
            readsize -= 4;
            readptr += 4;
            readaddr += 4;
        }
        while (readsize != 0) {
            st8(readptr, Paging_h.cpu_lmemoryread_b(readaddr, 1 << 2 | 0));
            readsize--;
            readptr++;
            readaddr++;
        }
    }

    public static void hostdrvNT_memwrite(int vaddr, int buffer, int size) {
        int writeaddr = vaddr;
        int writesize = size;
        int writeptr = buffer;
        while (Integer.compareUnsigned(writesize, 4) >= 0) {
            Paging_h.cpu_lmemorywrite_d(writeaddr, ld32(writeptr), 1 << 0 | 1 << 2 | 0);
            writesize -= 4;
            writeptr += 4;
            writeaddr += 4;
        }
        while (writesize != 0) {
            Paging_h.cpu_lmemorywrite_b(writeaddr, ldu8(writeptr), 1 << 0 | 1 << 2 | 0);
            writesize--;
            writeptr++;
            writeaddr++;
        }
    }

    public static void hostdrvNT_readFileObject(int invokeInfo, int lpFileObject) {
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), lpFileObject, NP2_FILE_OBJECT.SIZEOF);
    }

    public static int hostdrvNT_readUnicodeString(int vaddr, int length) {
        int unicodeString = Libc.malloc(length + 2);
        if (unicodeString == 0) {
            return 0;
        }
        Libc.memset(unicodeString, 0, length + 2);
        hostdrvNT_memread(vaddr, unicodeString, length);
        return unicodeString;
    }

    public static int hostdrvNT_writeQueryInformationData(int invokeInfo, int srcBuffer, int srcLength, int allowOverflow) {
        int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryFile + NP2_IO_STACK_LOCATION_anon_anon_8.Length);
        // どのQueryInformationも最初のデータがバッファ長さなのでこれでよい
        if (Integer.compareUnsigned(length, srcLength) < 0) {
            if (allowOverflow == 0) {
                return 0;
            }
            srcLength = length;
        }
        // 書き込み
        hostdrvNT_memwrite(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr), srcBuffer, srcLength);
        return srcLength;
    }

    public static void hostdrvNT_setQueryInformationResult(int invokeInfo, int returnData, int dataLen, int allowOverflow) {
        if (returnData != 0) {
            int writeLen = 0;
            writeLen = hostdrvNT_writeQueryInformationData(invokeInfo, returnData, dataLen, allowOverflow);
            if (Integer.compareUnsigned(writeLen, dataLen) < 0) {
                if (allowOverflow != 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x80000005, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, writeLen, 1 << 0 | 1 << 2 | 0);
                } else {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                }
            } else {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, writeLen, 1 << 0 | 1 << 2 | 0);
            }
        } else {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        }
    }

    public static int hostdrvNT_readSetInformationData(int invokeInfo, int dstBuffer, int dstLength) {
        int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryFile + NP2_IO_STACK_LOCATION_anon_anon_8.Length);
        if (Integer.compareUnsigned(length, dstLength) < 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            return 0;
        }
        // 読み込み
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), dstBuffer, dstLength);
        return dstLength;
    }

    public static int hostdrvNT_getFileInfo(int fileObject) {
        int fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
        if (fsContextFileIndex == 0 || Integer.compareUnsigned(65536, fsContextFileIndex) <= 0 || ld32(hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.fileName) == 0) {
            return 0;
        }
        return hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF;
    }

    /**
     *  <summary>
     *  IRP_MN_NOTIFY_CHANGE_DIRECTORYで監視中の変更を処理する
     *  </summary>
     *  <param name="changedHostFileName">変更されたファイル名。仮想パスではなくホストのファイル名で指定。NULLにすると無条件で更新通知。</param>
     *  <param name="action">通知するアクション NP2_FILE_ACTION_～を指定</param>
     *  <param name="forceRequestEnumDir">強制更新させる場合はtrue。XXX: 1個で通知できない場合はこれを使う。</param>
     */
    public static void hostdrvNT_notifyChange(int changedHostFileName, int action, int forceRequestEnumDir) {
        final int fp = enter(25120);
        final int changedHostDir = fp + 0;
        // 変更されたファイルのあるディレクトリ名
        final int changedHostFileNameTmp = fp + 8192;
        int fi = 0;
        int i = 0;
        final int hdrvPath = fp + 16384;
        int forceMatch = changedHostFileName == 0 ? 1 : 0;
        if (changedHostFileName == 0 || action == 0x00000001 || action == 0x00000002 || action == 0x00000009 || action == 0x00000004 || action == 0x00000005) {
            Hostdrvs.hostdrvs_invalidateshortnamecache();
        }
        Hostdrvwincompat.hd_wcscpy(hdrvPath, s_hdrvRoot);
        for (i = 0; Integer.compareUnsigned(i, s_pendingListCount) < 0; i++) {
            int irpListAddr = s_pendingIrpListAddr + i * 4;
            int fileIdxListAddr = s_pendingAliveListAddr + i * 4;
            int irpAddr = Paging_h.cpu_lmemoryread_d(irpListAddr, 1 << 2 | 0);
            int fileIdx = Paging_h.cpu_lmemoryread_d(fileIdxListAddr, 1 << 2 | 0);
            if (irpAddr != 0 && fileIdx != 0) {
                int attr = 0;
                // ファイル属性処理用テンポラリ
                int irpStatusAddr = irpAddr + 4 + 4 + 4 + 4 + 4 + 4;
                // IRP構造体のStatusが書き込まれている位置のアドレス
                int irpInfoAddr = irpStatusAddr + 4;
                // IRP構造体のInformationが書き込まれている位置のアドレス
                int irpOutBufferAddr = 0;
                // SystemBufferのアドレス
                int length = 0;
                // SystemBufferの長さ
                int completionFilter = 0;
                // 監視対象の条件のフィルタ
                int irpstackFlags = 0;
                // IRPスタックのFlags
                int watchTree = 0;
                // 下にあるディレクトリツリー全体を監視
                int match = 0;
                // 今回の変更が条件にマッチしているかどうか
                // ファイルオブジェクトを取得
                fi = hostdrvNT + HOSTDRVNT.files + fileIdx * NP2HOSTDRVNT_FILEINFO.SIZEOF;
                if (ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName) == 0) {
                    // ファイルが閉じていたらもう監視できないのでエラー
                    Paging_h.cpu_lmemorywrite_d(irpStatusAddr, 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(irpInfoAddr, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    Paging_h.cpu_lmemorywrite_d(fileIdxListAddr, 0, 1 << 0 | 1 << 2 | 0);
                    // イベント発生要求
                    if (s_pendingIndexOrCompleteCount < 0) {
                        s_pendingIndexOrCompleteCount = 0;
                    }
                    s_pendingIndexOrCompleteCount++;
                    continue;
                }
                // 書き込み先メモリアドレスを取得
                irpOutBufferAddr = Paging_h.cpu_lmemoryread_d(irpAddr + 4 + 4 + 4, 1 << 2 | 0);
                // IRP構造体のSystemBufferが書き込まれている位置
                if (irpOutBufferAddr == 0) {
                    // NULLはおかしいのでエラー
                    Paging_h.cpu_lmemorywrite_d(irpStatusAddr, 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(irpInfoAddr, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    Paging_h.cpu_lmemorywrite_d(fileIdxListAddr, 0, 1 << 0 | 1 << 2 | 0);
                    // イベント発生要求
                    if (s_pendingIndexOrCompleteCount < 0) {
                        s_pendingIndexOrCompleteCount = 0;
                    }
                    s_pendingIndexOrCompleteCount++;
                    continue;
                }
                // 書き込み先サイズを取得　XXX:記録する場所がないのでSystemBufferの最初の部分を借りている
                length = Paging_h.cpu_lmemoryread_d(irpOutBufferAddr, 1 << 2 | 0);
                // フィルタ条件を取得　XXX:記録する場所がないのでSystemBufferの最初の部分を借りている
                completionFilter = Paging_h.cpu_lmemoryread_d(irpOutBufferAddr + 4, 1 << 2 | 0);
                if (!((completionFilter & (0x00000001 | 0x00000002)) != 0 && (action == 0x00000001 || action == 0x00000002 || action == 0x00000003 || action == 0x00000009 || action == 0x00000004 || action == 0x00000005)) && !((completionFilter & 0x00000004) != 0 && action == 0x00000003) && !((completionFilter & 0x00000008) != 0 && action == 0x00000003) && !((completionFilter & 0x00000010) != 0 && action == 0x00000003) && !((completionFilter & 0x00000020) != 0 && action == 0x00000003) && !((completionFilter & 0x00000040) != 0 && action == 0x00000003) && !((completionFilter & 0x00000100) != 0 && action == 0x00000003)) {
                    // 条件に合わないのでスキップ
                    continue;
                }
                // フラグを取得　XXX:記録する場所がないのでSystemBufferの最初の部分を借りている
                irpstackFlags = Paging_h.cpu_lmemoryread_b(irpOutBufferAddr + 8, 1 << 2 | 0);
                watchTree = (irpstackFlags & 0x01) != 0 ? 1 : 0;
                if (forceMatch != 0) {
                    // ホストファイルパスがNULLなら無条件通知とする
                    Hostdrvwincompat.hd_wcscpy(changedHostFileNameTmp, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
                    changedHostFileName = changedHostFileNameTmp;
                    match = 1;
                } else {
                    // ファイル名を除いてディレクトリ部分を取得
                    Hostdrvwincompat.hd_wcscpy(changedHostDir, changedHostFileName);
                    attr = Hostdrvwincompat.GetFileAttributesW(changedHostDir);
                    if (attr == 0xffffffff || (attr & 0x00000010) == 0) {
                        // ファイルなら最後のドライブ区切り文字以降をカット
                        int hostSepa = 0;
                        if ((hostSepa = Hostdrvwincompat.hd_wcsrchr(changedHostDir, '\\')) != 0) {
                            st16(hostSepa, 0);
                        }
                    } else {
                        // ディレクトリなら最後の文字が\の時カット
                        int changedHostDirLen = Hostdrvwincompat.hd_wcslen(changedHostDir);
                        if (Integer.compareUnsigned(changedHostDirLen, 1) >= 0 && ldu16(changedHostDir + (changedHostDirLen - 1) * 2) == '\\') {
                            st16(changedHostDir + (changedHostDirLen - 1) * 2, 0);
                        }
                    }
                    // パスを比較して必要に応じて変更通知
                    if (Hostdrvwincompat.hd_wcscmp(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), changedHostDir) == 0) {
                        // 完全一致パターン
                        match = 1;
                    } else if (watchTree != 0) {
                        // 下の階層まで見るモード
                        int path1Len = 0;
                        int path2Len = 0;
                        path1Len = Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
                        path2Len = Hostdrvwincompat.hd_wcslen(changedHostDir);
                        if (Integer.compareUnsigned(path1Len, path2Len) < 0 && Hostdrvwincompat.hd_wcsncmp(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), changedHostDir, path1Len) == 0) {
                            // 下層一致パターン
                            match = 1;
                        }
                    }
                }
                // 条件に一致した
                if (match != 0) {
                    int fileNamePart = 0;
                    final int info = fp + 24576;
                    fill(info, 0, NP2_FILE_NOTIFY_INFORMATION.SIZEOF);
                    // 監視しているディレクトリからの相対パスに変換
                    if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(changedHostFileName), Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) + 1) > 0) {
                        fileNamePart = changedHostFileName + Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) * 2 + 2;
                    } else {
                        fileNamePart = changedHostFileName + Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) * 2;
                    }
                    // 変更内容をセット
                    st32(info + NP2_FILE_NOTIFY_INFORMATION.Action, action);
                    // ファイル名をセット
                    st32(info + NP2_FILE_NOTIFY_INFORMATION.FileNameLength, Hostdrvwincompat.hd_wcslen(fileNamePart) * 2);
                    if (Integer.compareUnsigned(ld32(info + NP2_FILE_NOTIFY_INFORMATION.FileNameLength), 520) < 0) {
                        Hostdrvwincompat.hd_wcscpy(info + NP2_FILE_NOTIFY_INFORMATION.FileName, fileNamePart);
                    } else {
                        st32(info + NP2_FILE_NOTIFY_INFORMATION.FileNameLength, 0);
                        forceRequestEnumDir = 1;
                    }
                    // XXX: 次エントリは使わないことにする
                    st32(info + NP2_FILE_NOTIFY_INFORMATION.NextEntryOffset, 0);
                    // 書き込み
                    if (Integer.compareUnsigned(NP2_FILE_NOTIFY_INFORMATION.SIZEOF, length) <= 0 && forceRequestEnumDir == 0) {
                        length = NP2_FILE_NOTIFY_INFORMATION.SIZEOF;
                        Paging_h.cpu_lmemorywrite_d(irpStatusAddr, 0x00000000, 1 << 0 | 1 << 2 | 0);
                    } else {
                        if (Integer.compareUnsigned(length, NP2_FILE_NOTIFY_INFORMATION.SIZEOF) > 0) {
                            length = NP2_FILE_NOTIFY_INFORMATION.SIZEOF;
                        }
                        Paging_h.cpu_lmemorywrite_d(irpStatusAddr, 0x0000010C, 1 << 0 | 1 << 2 | 0);
                    }
                    hostdrvNT_memwrite(irpOutBufferAddr, info, length);
                    Paging_h.cpu_lmemorywrite_d(irpInfoAddr, length, 1 << 0 | 1 << 2 | 0);
                    // Information（書き込んだデータサイズ）
                    Paging_h.cpu_lmemorywrite_d(fileIdxListAddr, 0, 1 << 0 | 1 << 2 | 0);
                    // イベント発生要求
                    if (s_pendingIndexOrCompleteCount < 0) {
                        s_pendingIndexOrCompleteCount = 0;
                    }
                    s_pendingIndexOrCompleteCount++;
                }
            }
        }
        leave(fp + 25120);
    }

    public static int hostdrvNT_getOneEntry(int fi, int dirInfo, int pattern) {
        final int fp = enter(41136);
        final int findFileData = fp + 0;
        int bytesReturned = 0;
        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) == 0 || ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) == -1) {
            final int defaultPattern = fp + 8264;
            fill(defaultPattern, 0, 4);
            stz(defaultPattern, "*\000");
            final int findPath = fp + 8268;
            int findPathLen = 0;
            if (pattern == 0) {
                pattern = defaultPattern;
            }
            if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)), 4096) >= 0 || Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(pattern), 4096) >= 0) {
                leave(fp + 41136);
                return 0;
            }
            Hostdrvwincompat.hd_wcscpy(findPath, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
            findPathLen = Hostdrvwincompat.hd_wcslen(findPath);
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
                if (ldu16(findPath + (findPathLen - 1) * 2) != '\\') {
                    Hostdrvwincompat.hd_wcscat(findPath, s_10);
                }
                Hostdrvwincompat.hd_wcscat(findPath, pattern);
            }
            st32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile, Hostdrvwincompat.FindFirstFileW(findPath, findFileData));
            if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) == -1) {
                st32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile, 0);
                leave(fp + 41136);
                return 0;
            }
        } else {
            if (Hostdrvwincompat.FindNextFileW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile), findFileData) == 0) {
                leave(fp + 41136);
                return 0;
            }
        }
        // 長すぎるファイル名は拒否。ルートなら.と..は列挙除外
        while (true) {
            if ((ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) == 0 || Hostdrvwincompat.hd_wcscmp(findFileData + WIN32_FIND_DATAW.cFileName, s_8) != 0 && Hostdrvwincompat.hd_wcscmp(findFileData + WIN32_FIND_DATAW.cFileName, s_9) != 0) && Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(findFileData + WIN32_FIND_DATAW.cFileName), 260) < 0) {
                break;
            }
            if (Hostdrvwincompat.FindNextFileW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile), findFileData) == 0) {
                leave(fp + 41136);
                return 0;
            }
        }
        bytesReturned = NP2_FILE_BOTH_DIR_INFORMATION.SIZEOF;
        if ((ld32(findFileData + WIN32_FIND_DATAW.dwFileAttributes) & 0x00000010) != 0) {
            // ディレクトリ
            st32(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.FileNameLength, Hostdrvwincompat.hd_wcslen(findFileData + WIN32_FIND_DATAW.cFileName) * 2);
            Hostdrvwincompat.hd_wcscpy(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.FileName, findFileData + WIN32_FIND_DATAW.cFileName);
            st32(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.FileAttributes, ld32(findFileData + WIN32_FIND_DATAW.dwFileAttributes));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.CreationTime, ld64(findFileData + WIN32_FIND_DATAW.ftCreationTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.LastAccessTime, ld64(findFileData + WIN32_FIND_DATAW.ftLastAccessTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.LastWriteTime, ld64(findFileData + WIN32_FIND_DATAW.ftLastWriteTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.ChangeTime, ld64(findFileData + WIN32_FIND_DATAW.ftLastWriteTime));
        } else {
            // ファイル
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.CreationTime, ld64(findFileData + WIN32_FIND_DATAW.ftCreationTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.LastAccessTime, ld64(findFileData + WIN32_FIND_DATAW.ftLastAccessTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.LastWriteTime, ld64(findFileData + WIN32_FIND_DATAW.ftLastWriteTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.ChangeTime, ld64(findFileData + WIN32_FIND_DATAW.ftLastWriteTime));
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.EndOfFile, (ld32(findFileData + WIN32_FIND_DATAW.nFileSizeHigh) & 0xffffffffL) << 32 | ld32(findFileData + WIN32_FIND_DATAW.nFileSizeLow) & 0xffffffffL);
            st64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.AllocationSize, ld64(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.EndOfFile));
            st32(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.FileAttributes, ld32(findFileData + WIN32_FIND_DATAW.dwFileAttributes));
            st32(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.FileNameLength, Hostdrvwincompat.hd_wcslen(findFileData + WIN32_FIND_DATAW.cFileName) * 2);
            Hostdrvwincompat.hd_wcscpy(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.FileName, findFileData + WIN32_FIND_DATAW.cFileName);
        }
        // SFN処理
        st8(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.ShortNameLength, 0);
        Libc.memset(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.ShortName, 0, 24);
        if (hostdrvNT_ensureShortNameMap(fi) != 0) {
            final int shortName = fp + 24652;
            int shortLen = 0;
            {
                final int oemLong = fp + 24680;
                final int oemShort = fp + 41064;
                int sfnFound = hostdrvNT_sfn_wtooem(findFileData + WIN32_FIND_DATAW.cFileName, oemLong, 16384 / 1) != 0 && Hostdrvs.hostdrvs_lookupshortname(ld32(fi + NP2HOSTDRVNT_FILEINFO.sfnMap), ld32(fi + NP2HOSTDRVNT_FILEINFO.sfnCount), oemLong, oemShort, 64 / 1) != 0 && hostdrvNT_sfn_oemtow(oemShort, shortName, 28 / 2) != 0 ? 1 : 0;
                if (sfnFound != 0) {
                    shortLen = Hostdrvwincompat.hd_wcslen(shortName);
                    if (Integer.compareUnsigned(shortLen, 24 / 2) <= 0) {
                        Libc.memcpy(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.ShortName, shortName, shortLen * 2);
                        st8(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.ShortNameLength, (byte) (shortLen * 2));
                    }
                }
            }
        }
        leave(fp + 41136);
        return bytesReturned;
    }

    public static int hostdrvNT_dirHasFiles(int hostPath) {
        final int fp = enter(16464);
        int hasFile = 0;
        final int searchPath = fp + 0;
        final int findData = fp + 8192;
        int hFind = 0;
        if (Hostdrvwincompat.PathCombineW(searchPath, hostPath, s_11) == 0) {
            leave(fp + 16464);
            return 1;
        }
        hFind = Hostdrvwincompat.FindFirstFileW(searchPath, findData);
        if (hFind == -1) {
            leave(fp + 16464);
            return 0;
        }
        do {
            if (Hostdrvwincompat.hd_wcscmp(findData + WIN32_FIND_DATAW.cFileName, s_8) != 0 && Hostdrvwincompat.hd_wcscmp(findData + WIN32_FIND_DATAW.cFileName, s_9) != 0) {
                hasFile = 1;
                break;
            }
        } while (Hostdrvwincompat.FindNextFileW(hFind, findData) != 0);
        Hostdrvwincompat.FindClose(hFind);
        leave(fp + 16464);
        return hasFile;
    }

    /**
     * ---------- Major Functions
     */
    public static void hostdrvNT_IRP_MJ_CREATE(int invokeInfo) {
        final int fp = enter(8336);
        int fileIndex = 0;
        int returnInformation = 0;
        int hostdrvDesiredAccess = 0;
        int hostdrvOptions = 0;
        int hostdrvFileAttributes = 0;
        int hostdrvShareAccess = 0;
        int hostdrvEALength = 0;
        int hostdrvDirectoryFile = 0;
        int hostdrvNonDirectoryFile = 0;
        int hostdrvSequentialOnly = 0;
        int hostdrvNoIntermediateBuffering = 0;
        int hostdrvNoEaKnowledge = 0;
        int hostdrvDeleteOnClose = 0;
        int hostdrvTemporaryFile = 0;
        int hostdrvCreateDisposition = 0;
        int hostdrvIsPagingFile = 0;
        int hostdrvOpenTargetDirectory = 0;
        int hostdrvCreateFileOrDir = 0;
        int hostdrvOpenFileOrDir = 0;
        int hostdrvCreateDirectory = 0;
        int hostdrvOpenDirectory = 0;
        int hostdrvCreateFile = 0;
        int hostdrvOpenFile = 0;
        int hostdrvWinAPICreateDisposition = 0;
        int hostdrvWinAPIDesiredAccess = 0;
        int fileName = 0;
        // 開こうとしているファイル名
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        // ファイルオブジェクト（I/OマネージャがCREATE呼び出し単位でメモリ自動割り当てする）
        int fsContextFileIndex = 0;
        // ホスト側のファイル管理番号
        if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 8336);
            return;
        }
        // ファイルオブジェクトとFsContextのファイル管理番号を取得
        hostdrvNT_readFileObject(invokeInfo, fileObject);
        if (ld32(fileObject + NP2_FILE_OBJECT.FsContext) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 8336);
            return;
        }
        fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
        // 対象ファイル名を取得
        fileName = hostdrvNT_readUnicodeString(ld32(fileObject + NP2_FILE_OBJECT.FileName + NP2_UNICODE_STRING.Buffer), ldu16(fileObject + NP2_FILE_OBJECT.FileName + NP2_UNICODE_STRING.Length));
        if (fileName == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 8336);
            return;
        }
        // 指定した場所からの相対指定の場合
        if (ld32(fileObject + NP2_FILE_OBJECT.RelatedFileObject) != 0) {
            int dirName = 0;
            int dirNameLen = 0;
            final int relFileObject = fp + 64;
            fill(relFileObject, 0, NP2_FILE_OBJECT.SIZEOF);
            // パスの基準にするファイルオブジェクト
            hostdrvNT_memread(ld32(fileObject + NP2_FILE_OBJECT.RelatedFileObject), relFileObject, NP2_FILE_OBJECT.SIZEOF);
            dirName = hostdrvNT_readUnicodeString(ld32(relFileObject + NP2_FILE_OBJECT.FileName + NP2_UNICODE_STRING.Buffer), ldu16(relFileObject + NP2_FILE_OBJECT.FileName + NP2_UNICODE_STRING.Length));
            if (dirName == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 8336);
                return;
            }
            dirNameLen = Hostdrvwincompat.hd_wcslen(dirName);
            if (dirNameLen != 0) {
                int pathTmp = 0;
                int combineLen = 0;
                if (ldu16(dirName + (dirNameLen - 1) * 2) == '\\') {
                    st16(dirName + (dirNameLen - 1) * 2, 0);
                }
                combineLen = Hostdrvwincompat.hd_wcslen(dirName) + 1 + Hostdrvwincompat.hd_wcslen(fileName);
                if (Integer.compareUnsigned(combineLen, 4096) >= 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 8336);
                    return;
                }
                pathTmp = Libc.malloc((combineLen + 1) * 2);
                Libc.memset(pathTmp, 0, (combineLen + 1) * 2);
                if (pathTmp == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 8336);
                    return;
                }
                Hostdrvwincompat.hd_wcscpy(pathTmp, dirName);
                Hostdrvwincompat.hd_wcscat(pathTmp, s_10);
                Hostdrvwincompat.hd_wcscat(pathTmp, fileName);
                Libc.free(fileName);
                fileName = pathTmp;
            }
            Libc.free(dirName);
        }
        // フラグ系を取得
        if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.securityContext) != 0) {
            hostdrvDesiredAccess = Paging_h.cpu_lmemoryread_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.securityContext) + 4 * 2, 1 << 2 | 0);
        }
        hostdrvOptions = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.options);
        hostdrvFileAttributes = ldu16(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.fileAttributes) & ~0x00000080 & 0xff;
        hostdrvShareAccess = ldu16(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.shareAccess);
        hostdrvEALength = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.eaLength);
        // フラグを制限
        hostdrvFileAttributes &= 0x00000001 | 0x00000002 | 0x00000004 | 0x00000020;
        // ビットフラグ系を判定しておく
        hostdrvDirectoryFile = (hostdrvOptions & 0x00000001) != 0 ? 1 : 0;
        hostdrvNonDirectoryFile = (hostdrvOptions & 0x00000040) != 0 ? 1 : 0;
        hostdrvSequentialOnly = (hostdrvOptions & 0x00000004) != 0 ? 1 : 0;
        hostdrvNoIntermediateBuffering = (hostdrvOptions & 0x00000008) != 0 ? 1 : 0;
        hostdrvNoEaKnowledge = (hostdrvOptions & 0x00000200) != 0 ? 1 : 0;
        hostdrvDeleteOnClose = (hostdrvOptions & 0x00001000) != 0 ? 1 : 0;
        hostdrvTemporaryFile = (ldu16(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.create + NP2_IO_STACK_LOCATION_anon_anon_7.fileAttributes) & 0x00000100) != 0 ? 1 : 0;
        hostdrvCreateDisposition = hostdrvOptions >>> 24 & 0xff;
        // ファイルオープンモード 新規作成など
        hostdrvIsPagingFile = (ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.flags) & 0x02) != 0 ? 1 : 0;
        hostdrvOpenTargetDirectory = (ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.flags) & 0x04) != 0 ? 1 : 0;
        // CreateDispositionをユーザーモードWinAPIのものに変換
        hostdrvWinAPICreateDisposition = 0;
        switch (hostdrvCreateDisposition) {
        case 0x00000000:
            hostdrvWinAPICreateDisposition = 2;
            returnInformation = 0x00000000;
            break;
        case 0x00000001:
            hostdrvWinAPICreateDisposition = 3;
            returnInformation = 0x00000001;
            break;
        case 0x00000002:
            hostdrvWinAPICreateDisposition = 1;
            returnInformation = 0x00000002;
            break;
        case 0x00000003:
            hostdrvWinAPICreateDisposition = 4;
            returnInformation = 0x00000001;
            break;
        case 0x00000004:
            hostdrvWinAPICreateDisposition = 5;
            returnInformation = 0x00000003;
            break;
        case 0x00000005:
            hostdrvWinAPICreateDisposition = 2;
            returnInformation = 0x00000003;
            break;
        }
        // DesiredAccessをユーザーモードWinAPIのものに変換
        hostdrvWinAPIDesiredAccess = 0;
        if ((hostdrvDesiredAccess & (0x000f0000 | 0x00100000 | 0x1ff)) == (0x000f0000 | 0x00100000 | 0x1ff)) {
            hostdrvWinAPIDesiredAccess |= 0x80000000 | 0x40000000 | 0x00010000;
        }
        if ((hostdrvDesiredAccess & 0x00000002) != 0) {
            hostdrvWinAPIDesiredAccess |= 0x80000000;
        }
        if ((hostdrvDesiredAccess & 0x00000004) != 0) {
            hostdrvWinAPIDesiredAccess |= 0x80000000;
        }
        if ((hostdrvDesiredAccess & 0x00000004) != 0) {
            hostdrvWinAPIDesiredAccess |= 0x80000000 | 0x40000000;
        }
        if ((hostdrvDesiredAccess & 0x00000040) != 0) {
            hostdrvWinAPIDesiredAccess |= 0x80000000 | 0x40000000;
        }
        if (hostdrvWinAPIDesiredAccess == 0) {
            if ((hostdrvDesiredAccess & 0x00000020) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x20000000;
            }
            if ((hostdrvDesiredAccess & 0x00000001) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x80000000;
            }
            if ((hostdrvDesiredAccess & 0x00000001) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x80000000;
            }
            if ((hostdrvDesiredAccess & 0x00000080) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x80000000;
            }
            if ((hostdrvDesiredAccess & 0x00000008) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x80000000;
            }
            if ((hostdrvDesiredAccess & 0x00000020) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x80000000;
            }
            if ((hostdrvDesiredAccess & 0x00020000) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x80000000;
            }
            // if (hostdrvDesiredAccess & FILE_WRITE_ATTRIBUTES) hostdrvWinAPIDesiredAccess |= GENERIC_WRITE; // 属性変更は書き込み権限要らない
            if ((hostdrvDesiredAccess & 0x00000010) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x40000000;
            }
            if ((hostdrvDesiredAccess & 0x00000002) != 0) {
                hostdrvWinAPIDesiredAccess |= 0x40000000;
            }
        }
        if ((hostdrvDesiredAccess & 0x00010000) != 0) {
            hostdrvWinAPIDesiredAccess |= 0x00010000;
        }
        // リードオンリーならCeateやWriteフラグはエラー
        if ((s_hdrvAcc & Hostdrv_h.HDFMODE_WRITE) == 0 && ((hostdrvWinAPIDesiredAccess & 0x40000000) != 0 || hostdrvCreateDisposition != 0x00000001)) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000A2, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            Libc.free(fileName);
            leave(fp + 8336);
            return;
        }
        // 区分をあらかじめ計算
        hostdrvCreateFileOrDir = hostdrvCreateDisposition == 0x00000002 || hostdrvCreateDisposition == 0x00000003 ? 1 : 0;
        hostdrvOpenFileOrDir = hostdrvCreateDisposition == 0x00000001 || hostdrvCreateDisposition == 0x00000003 ? 1 : 0;
        hostdrvCreateDirectory = hostdrvDirectoryFile != 0 && (hostdrvCreateDisposition == 0x00000002 || hostdrvCreateDisposition == 0x00000003) ? 1 : 0;
        hostdrvOpenDirectory = hostdrvDirectoryFile != 0 && (hostdrvCreateDisposition == 0x00000001 || hostdrvCreateDisposition == 0x00000003) ? 1 : 0;
        hostdrvCreateFile = hostdrvNonDirectoryFile != 0 && (hostdrvCreateDisposition == 0x00000002 || hostdrvCreateDisposition == 0x00000003) ? 1 : 0;
        hostdrvOpenFile = hostdrvNonDirectoryFile != 0 && (hostdrvCreateDisposition == 0x00000001 || hostdrvCreateDisposition == 0x00000003) ? 1 : 0;
        // ホスト側のファイル管理番号の空きを取得
        fileIndex = hostdrvNT_getEmptyFile();
        if (fileIndex >= 0) {
            int fi = hostdrvNT + HOSTDRVNT.files + fileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF;
            final int hostPath = fp + 128;
            fill(hostPath, 0, 8192);
            st16(hostPath, 0);
            // パス領域確保
            final int isRoot_p = fp + 8320;
            int hostPathLength = 0;
            int attrs = 0;
            st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
            st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
            st32(fi + NP2HOSTDRVNT_FILEINFO.deleteVolumeSerialNumber, 0);
            st32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexHigh, 0);
            st32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexLow, 0);
            // パスに無効な文字が含まれる場合はSTATUS_OBJECT_NAME_INVALID　ここでSTATUS_OBJECT_NAME_NOT_FOUNDを返すとワイルドカード付きcopyコマンドなどがうまく動かない
            if (Hostdrvwincompat.hd_wcschr(fileName, '?') != 0 || Hostdrvwincompat.hd_wcschr(fileName, '*') != 0 || Hostdrvwincompat.hd_wcschr(fileName, '"') != 0 || Hostdrvwincompat.hd_wcschr(fileName, '|') != 0 || Hostdrvwincompat.hd_wcschr(fileName, '<') != 0 || Hostdrvwincompat.hd_wcschr(fileName, '>') != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                // Status STATUS_OBJECT_NAME_INVALID
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                Libc.free(fileName);
                leave(fp + 8336);
                return;
            }
            // バッファを溢れるくらいパスが長いときは無効
            if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(fileName), 4096) > 0 || Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(s_hdrvRoot), 4096) > 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                // Status STATUS_OBJECT_NAME_INVALID
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                Libc.free(fileName);
                leave(fp + 8336);
                return;
            }
            if (hostdrvOpenTargetDirectory != 0) {
            }
            if (hostdrvNT_getHostPath(fileName, hostPath, isRoot_p, hostdrvOpenTargetDirectory) != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                // Status STATUS_OBJECT_NAME_INVALID
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                Libc.free(fileName);
                leave(fp + 8336);
                return;
            }
            // パスの末尾が\なら除去
            hostPathLength = Hostdrvwincompat.hd_wcslen(hostPath);
            if (ldu8(isRoot_p) == 0 && hostPathLength != 0 && ldu16(hostPath + (hostPathLength - 1) * 2) == '\\') {
                st16(hostPath + (hostPathLength - 1) * 2, 0);
            }
            // とりあえずオープン
            attrs = Hostdrvwincompat.GetFileAttributesW(hostPath);
            // ディレクトリ情報を取得
            if (hostdrvDeleteOnClose != 0) {
                int deleteTargetIsDirectory = attrs != 0xffffffff ? ((attrs & 0x00000010) != 0 ? 1 : 0) : hostdrvDirectoryFile != 0 ? 1 : 0;
                // 先にDelete可否を検証
                if (ldu8(isRoot_p) != 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000121, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    Libc.free(fileName);
                    leave(fp + 8336);
                    return;
                }
                if ((s_hdrvAcc & Hostdrv_h.HDFMODE_DELETE) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    Libc.free(fileName);
                    leave(fp + 8336);
                    return;
                }
                if (deleteTargetIsDirectory == 0 && (hostdrvDesiredAccess & 0x00010000) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000121, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    Libc.free(fileName);
                    leave(fp + 8336);
                    return;
                }
                if (attrs != 0xffffffff && deleteTargetIsDirectory != 0 && hostdrvNT_dirHasFiles(hostPath) != 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000101, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    Libc.free(fileName);
                    leave(fp + 8336);
                    return;
                }
            }
            if (attrs == 0xffffffff) {
                // パスが存在しない、またはエラー
                if (hostdrvCreateDisposition == 0x00000001 || hostdrvCreateDisposition == 0x00000004) {
                    // ないので開けない
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000034, 1 << 0 | 1 << 2 | 0);
                    // Status STATUS_OBJECT_NAME_NOT_FOUND
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0x00000005, 1 << 0 | 1 << 2 | 0);
                    // Information
                    Libc.free(fileName);
                    leave(fp + 8336);
                    return;
                } else {
                    // 新規作成
                    if (hostdrvDirectoryFile != 0) {
                        // ディレクトリ作成
                        if (Hostdrvwincompat.CreateDirectoryW(hostPath, 0) == 0) {
                            // 作成できなかった
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                            // Status STATUS_OBJECT_NAME_INVALID
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                            Libc.free(fileName);
                            leave(fp + 8336);
                            return;
                        }
                        // 初期属性も設定　失敗しても気にしない
                        Hostdrvwincompat.SetFileAttributesW(hostPath, hostdrvFileAttributes);
                    } else {
                        // ファイル作成　再オープンのために作成条件を覚えておく。この際ファイルがある前提のフラグに書き換え
                        st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPIDesiredAccess, hostdrvWinAPIDesiredAccess);
                        st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvShareAccess, hostdrvShareAccess);
                        st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPICreateDisposition, 3);
                        st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvFileAttributes, hostdrvFileAttributes);
                        if (st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, Hostdrvwincompat.CreateFileW(hostPath, hostdrvWinAPIDesiredAccess, hostdrvShareAccess, 0, hostdrvWinAPICreateDisposition, hostdrvFileAttributes, 0)) == -1) {
                            // 作成できなかった
                            int error = Hostdrvwincompat.GetLastError();
                            if (error == 3) {
                                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000003A, 1 << 0 | 1 << 2 | 0);
                                // Status STATUS_OBJECT_PATH_NOT_FOUND
                                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                                // Information
                            } else {
                                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                                // Status STATUS_OBJECT_NAME_INVALID
                                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                                // Information
                            }
                            Libc.free(fileName);
                            leave(fp + 8336);
                            return;
                        }
                    }
                    // あらためて属性を取得
                    attrs = Hostdrvwincompat.GetFileAttributesW(hostPath);
                    returnInformation = 0x00000002;
                    hostdrvNT_notifyChange(hostPath, 0x00000001, 0);
                }
            } else {
                // パスが存在する
                if (hostdrvCreateDisposition == 0x00000002) {
                    // 名前重複のため新規作成できない
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000035, 1 << 0 | 1 << 2 | 0);
                    // Status STATUS_OBJECT_NAME_COLLISION
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    Libc.free(fileName);
                    leave(fp + 8336);
                    return;
                }
                if ((attrs & 0x00000010) != 0) {
                    // 対象がディレクトリ
                    if (hostdrvNonDirectoryFile != 0) {
                        // ファイルとして開こうとしていたらエラー
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BA, 1 << 0 | 1 << 2 | 0);
                        // Status STATUS_FILE_IS_A_DIRECTORY
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        Libc.free(fileName);
                        leave(fp + 8336);
                        return;
                    }
                } else {
                    // 対象がファイル
                    hostdrvFileAttributes = attrs;
                    if (hostdrvDirectoryFile != 0) {
                        // ディレクトリとして開こうとしていたらエラー
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000103, 1 << 0 | 1 << 2 | 0);
                        // Status STATUS_NOT_A_DIRECTORY
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        Libc.free(fileName);
                        leave(fp + 8336);
                        return;
                    }
                    // ファイルを開く　再オープンのためにオープン条件を覚えておく
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPIDesiredAccess, hostdrvWinAPIDesiredAccess);
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvShareAccess, hostdrvShareAccess);
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPICreateDisposition, 3);
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvFileAttributes, hostdrvFileAttributes);
                    if (st32(fi + NP2HOSTDRVNT_FILEINFO.hFile, Hostdrvwincompat.CreateFileW(hostPath, hostdrvWinAPIDesiredAccess, hostdrvShareAccess, 0, hostdrvWinAPICreateDisposition, hostdrvFileAttributes, 0)) == -1) {
                        // ファイルを開けなかった
                        int error = Hostdrvwincompat.GetLastError();
                        if (error == 32) {
                            // ファイルが既に開かれてロックされている
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000043, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                        } else if (error == 5) {
                            // 書き込み禁止状態など
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                        } else {
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                        }
                        Libc.free(fileName);
                        leave(fp + 8336);
                        return;
                    }
                }
            }
            // フラグを記憶
            st8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory, (attrs & 0x00000010) != 0 ? 1 : 0);
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
                st8(fi + NP2HOSTDRVNT_FILEINFO.isRoot, ldu8(isRoot_p));
            } else {
                st8(fi + NP2HOSTDRVNT_FILEINFO.isRoot, 0);
            }
            st8(fi + NP2HOSTDRVNT_FILEINFO.allowDeleteChild, (hostdrvDesiredAccess & 0x00000040) != 0 ? 1 : 0);
            // TODO: 効果が分かっていない。無視してもとりあえず動く
            // 仮想マシン内とホストのファイル名を記憶
            st32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName, Libc.malloc((Hostdrvwincompat.hd_wcslen(hostPath) + 1) * 2));
            if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0) {
                hostdrvNT_preCloseFile(fileIndex);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                // Status STATUS_OBJECT_NAME_INVALID
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                Libc.free(fileName);
                leave(fp + 8336);
                return;
            }
            Hostdrvwincompat.hd_wcscpy(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), hostPath);
            st32(fi + NP2HOSTDRVNT_FILEINFO.fileName, fileName);
            // fileNameは使い回すのでfreeはしないこと
            if (hostdrvDeleteOnClose != 0) {
                st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 1);
                if (hostdrvNT_captureDeleteIdentity(fi) == 0) {
                    // 同一性検証でエラーの場合は削除しない
                    st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
                }
            }
            // ホスト側のファイル管理番号をメモリに書き込み
            fsContextFileIndex = fileIndex;
            Paging_h.cpu_lmemorywrite_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, fsContextFileIndex, 1 << 0 | 1 << 2 | 0);
            // OK
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
            // Status 0=STATUS_SUCCESS
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, returnInformation, 1 << 0 | 1 << 2 | 0);
        } else {
            // 同時オープン数超過
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000011F, 1 << 0 | 1 << 2 | 0);
            // Status STATUS_TOO_MANY_OPENED_FILES
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            Libc.free(fileName);
        }
        leave(fp + 8336);
    }

    public static void hostdrvNT_IRP_MJ_QUERY_VOLUME_INFORMATION(int invokeInfo) {
        final int fp = enter(208);
        int fsInfoClass = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryVolume + NP2_IO_STACK_LOCATION_anon_anon_10.fsInformationClass);
        int returnData = 0;
        int dataLen = 0;
        int allowOverflow = 1;
        // ボリューム情報取得
        if (fsInfoClass == Hostdrvntdef_h.FileFsVolumeInformation) {
            final int volumeLabel = fp + 0;
            fill(volumeLabel, 0, 16);
            stz(volumeLabel, "H\000O\000S\000T\000D\000R\000V\000");
            final int info = fp + 16;
            fill(info, 0, NP2_FILE_FS_VOLUME_INFORMATION.SIZEOF);
            st64(info + NP2_FILE_FS_VOLUME_INFORMATION.volumeCreationTime, 0x01C3F8D688000000L);
            st32(info + NP2_FILE_FS_VOLUME_INFORMATION.volumeSerialNumber, 0x19822004);
            st8(info + NP2_FILE_FS_VOLUME_INFORMATION.supportsObjects, 0);
            st32(info + NP2_FILE_FS_VOLUME_INFORMATION.volumeLabelLength, 16);
            Libc.memcpy(info + NP2_FILE_FS_VOLUME_INFORMATION.volumeLabel, volumeLabel, ld32(info + NP2_FILE_FS_VOLUME_INFORMATION.volumeLabelLength));
            dataLen = NP2_FILE_FS_VOLUME_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (fsInfoClass == Hostdrvntdef_h.FileFsAttributeInformation) {
            final int fileSystem = fp + 52;
            fill(fileSystem, 0, 14);
            stz(fileSystem, "H\000O\000S\000T\000F\000S\000");
            final int info = fp + 68;
            fill(info, 0, NP2_FILE_FS_ATTRIBUTE_INFORMATION.SIZEOF);
            st32(info + NP2_FILE_FS_ATTRIBUTE_INFORMATION.fileSystemAttributes, 0x00000002 | 0x00000001 | 0x00000004);
            st32(info + NP2_FILE_FS_ATTRIBUTE_INFORMATION.maximumComponentNameLength, 255);
            st32(info + NP2_FILE_FS_ATTRIBUTE_INFORMATION.fileSystemNameLength, 14);
            Libc.memcpy(info + NP2_FILE_FS_ATTRIBUTE_INFORMATION.fileSystemName, fileSystem, ld32(info + NP2_FILE_FS_ATTRIBUTE_INFORMATION.fileSystemNameLength));
            dataLen = NP2_FILE_FS_ATTRIBUTE_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (fsInfoClass == Hostdrvntdef_h.FileFsSizeInformation) {
            final int info = fp + 96;
            fill(info, 0, MP2_FILE_FS_SIZE_INFORMATION.SIZEOF);
            final int freeBytesAvailable = fp + 120;
            final int totalNumberOfBytes = fp + 128;
            final int totalNumberOfFreeBytes = fp + 136;
            if ((s_hostdrvNTOptions & 0x2) != 0 && Hostdrvwincompat.GetDiskFreeSpaceExW(s_hdrvRoot, freeBytesAvailable, totalNumberOfBytes, totalNumberOfFreeBytes) != 0) {
                // 実容量を返す
                st32(info + MP2_FILE_FS_SIZE_INFORMATION.SectorsPerAllocationUnit, 8);
                // 8 セクタで 1 クラスタ
                st32(info + MP2_FILE_FS_SIZE_INFORMATION.BytesPerSector, 512);
                // 512 バイト/セクタ
                st64(info + MP2_FILE_FS_SIZE_INFORMATION.TotalAllocationUnits, Long.divideUnsigned(ld64(totalNumberOfBytes + ULARGE_INTEGER.QuadPart), ld32(info + MP2_FILE_FS_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
                st64(info + MP2_FILE_FS_SIZE_INFORMATION.AvailableAllocationUnits, Long.divideUnsigned(ld64(freeBytesAvailable + ULARGE_INTEGER.QuadPart), ld32(info + MP2_FILE_FS_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
            } else {
                // ダミーを返す
                st32(info + MP2_FILE_FS_SIZE_INFORMATION.SectorsPerAllocationUnit, 8);
                // 8 セクタで 1 クラスタ
                st32(info + MP2_FILE_FS_SIZE_INFORMATION.BytesPerSector, 512);
                // 512 バイト/セクタ
                st64(info + MP2_FILE_FS_SIZE_INFORMATION.TotalAllocationUnits, 2L * 1024L * 1024L * 1024L / (ld32(info + MP2_FILE_FS_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
                st64(info + MP2_FILE_FS_SIZE_INFORMATION.AvailableAllocationUnits, Long.divideUnsigned(ld64(info + MP2_FILE_FS_SIZE_INFORMATION.TotalAllocationUnits), 2L));
            }
            dataLen = MP2_FILE_FS_SIZE_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (fsInfoClass == Hostdrvntdef_h.FileFsFullSizeInformation) {
            final int info = fp + 144;
            fill(info, 0, MP2_FILE_FS_FULL_SIZE_INFORMATION.SIZEOF);
            final int freeBytesAvailable = fp + 176;
            final int totalNumberOfBytes = fp + 184;
            final int totalNumberOfFreeBytes = fp + 192;
            if ((s_hostdrvNTOptions & 0x2) != 0 && Hostdrvwincompat.GetDiskFreeSpaceExW(s_hdrvRoot, freeBytesAvailable, totalNumberOfBytes, totalNumberOfFreeBytes) != 0) {
                // 実容量を返す
                st32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.SectorsPerAllocationUnit, 8);
                // 8 セクタで 1 クラスタ
                st32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.BytesPerSector, 512);
                // 512 バイト/セクタ
                st64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.TotalAllocationUnits, Long.divideUnsigned(ld64(totalNumberOfBytes + ULARGE_INTEGER.QuadPart), ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
                st64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.ActualAvailableAllocationUnits, Long.divideUnsigned(ld64(totalNumberOfFreeBytes + ULARGE_INTEGER.QuadPart), ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
                st64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.CallerAvailableAllocationUnits, Long.divideUnsigned(ld64(freeBytesAvailable + ULARGE_INTEGER.QuadPart), ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
            } else {
                // ダミーを返す
                st32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.SectorsPerAllocationUnit, 8);
                // 8 セクタで 1 クラスタ
                st32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.BytesPerSector, 512);
                // 512 バイト/セクタ
                st64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.TotalAllocationUnits, 2L * 1024L * 1024L * 1024L / (ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.SectorsPerAllocationUnit) * ld32(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.BytesPerSector) & 0xffffffffL));
                st64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.ActualAvailableAllocationUnits, st64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.CallerAvailableAllocationUnits, Long.divideUnsigned(ld64(info + MP2_FILE_FS_FULL_SIZE_INFORMATION.TotalAllocationUnits), 2L)));
            }
            dataLen = MP2_FILE_FS_FULL_SIZE_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (fsInfoClass == Hostdrvntdef_h.FileFsDeviceInformation) {
            final int info = fp + 200;
            fill(info, 0, NP2_FILE_FS_DEVICE_INFORMATION.SIZEOF);
            st32(info + NP2_FILE_FS_DEVICE_INFORMATION.DeviceType, 0x00000008);
            // XXX: FILE_DEVICE_NETWORK_FILE_SYSTEMを返すとCOPY CONとかがおかしくなる・・・
            if ((s_hostdrvNTOptions & 0x1) != 0) {
                st32(info + NP2_FILE_FS_DEVICE_INFORMATION.Characteristics, 0x00000001 | 0x00000020);
            } else if ((s_hostdrvNTOptions & 0x10) != 0) {
                st32(info + NP2_FILE_FS_DEVICE_INFORMATION.Characteristics, 0x00000020);
            } else {
                st32(info + NP2_FILE_FS_DEVICE_INFORMATION.Characteristics, 0x00000010 | 0x00000020);
            }
            dataLen = NP2_FILE_FS_DEVICE_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else {
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        }
        leave(fp + 208);
    }

    public static void hostdrvNT_IRP_MJ_DIRECTORY_CONTROL(int invokeInfo) {
        final int fp = enter(9568);
        if (ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.minorFunction) == 0x01) {
            final int fileObject = fp + 0;
            fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
            final int filePattern = fp + 64;
            fill(filePattern, 0, 8192);
            stz(filePattern, "*\000");
            int fi = 0;
            int restartScan = 0;
            int returnSingleEntry = 0;
            // 対象のファイルオブジェクトを取得
            if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
            fi = hostdrvNT_getFileInfo(fileObject);
            if (fi == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            // ディレクトリかどうか確認
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            // ファイルパターンの読み取り
            if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryDirectory + NP2_IO_STACK_LOCATION_anon_anon_2.FileName) != 0) {
                final int patternStr = fp + 8256;
                fill(patternStr, 0, NP2_UNICODE_STRING.SIZEOF);
                hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryDirectory + NP2_IO_STACK_LOCATION_anon_anon_2.FileName), patternStr, NP2_UNICODE_STRING.SIZEOF);
                if (ldu16(patternStr + NP2_UNICODE_STRING.Length) != 0) {
                    if (0 < ldu16(patternStr + NP2_UNICODE_STRING.Length) && ldu16(patternStr + NP2_UNICODE_STRING.Length) < 4096 * 2) {
                        hostdrvNT_memread(ld32(patternStr + NP2_UNICODE_STRING.Buffer), filePattern, ldu16(patternStr + NP2_UNICODE_STRING.Length));
                    } else {
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        leave(fp + 9568);
                        return;
                    }
                }
            }
            // スキャンを最初からやり直すかどうか確認
            restartScan = ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.flags) & 0x01;
            if (restartScan != 0) {
                // 最初からやり直す場合、列挙用のハンドルを一旦閉じる
                if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) != 0) {
                    Hostdrvwincompat.FindClose(ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile));
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile, 0);
                }
                hostdrvNT_clearShortNameMap(fi);
            }
            // フォルダスキャン実施
            returnSingleEntry = ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.flags) & 0x02;
            if (returnSingleEntry != 0) {
                // 1つだけ返すモード
                int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.read + NP2_IO_STACK_LOCATION_anon_anon_6.length);
                int fileInfoClass = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryDirectory + NP2_IO_STACK_LOCATION_anon_anon_2.FileInformationClass);
                if (fileInfoClass == Hostdrvntdef_h.FileBothDirectoryInformation) {
                    final int dirInfo = fp + 8264;
                    fill(dirInfo, 0, NP2_FILE_BOTH_DIR_INFORMATION.SIZEOF);
                    int bytesReturned = NP2_FILE_BOTH_DIR_INFORMATION.SIZEOF;
                    // ディレクトリの読み取り
                    if (hostdrvNT_getOneEntry(fi, dirInfo, filePattern) == 0) {
                        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) == 0) {
                            // 該当が1個もない場合
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000034, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                            leave(fp + 9568);
                            return;
                        } else {
                            // 該当が1個以上あるがもう返すものがない場合
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x80000006, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                            leave(fp + 9568);
                            return;
                        }
                    }
                    // バッファが足りているか確認
                    if (Integer.compareUnsigned(length, bytesReturned) < 0) {
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        leave(fp + 9568);
                        return;
                    }
                    // 書き込み
                    hostdrvNT_memwrite(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr), dirInfo, bytesReturned);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0, 1 << 0 | 1 << 2 | 0);
                    // Status STATUS_SUCCESS
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, bytesReturned, 1 << 0 | 1 << 2 | 0);
                } else {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000010, 1 << 0 | 1 << 2 | 0);
                    // Status STATUS_INVALID_DEVICE_REQUEST
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                }
            } else {
                // 複数を返すモード
                int wLength = 0;
                int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.read + NP2_IO_STACK_LOCATION_anon_anon_6.length);
                int fileInfoClass = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryDirectory + NP2_IO_STACK_LOCATION_anon_anon_2.FileInformationClass);
                if (fileInfoClass == Hostdrvntdef_h.FileBothDirectoryInformation) {
                    int lastWriteAddr = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr);
                    int writeAddr = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr);
                    final int dirInfo = fp + 8880;
                    fill(dirInfo, 0, NP2_FILE_BOTH_DIR_INFORMATION.SIZEOF);
                    int bytesReturnedOne = NP2_FILE_BOTH_DIR_INFORMATION.SIZEOF;
                    if (Integer.compareUnsigned(length, bytesReturnedOne) < 0) {
                        // バッファに1つも格納できないならSTATUS_BUFFER_TOO_SMALL
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        leave(fp + 9568);
                        return;
                    }
                    while (Integer.compareUnsigned(wLength, length - bytesReturnedOne) < 0) {
                        // ディレクトリの読み取り
                        if (hostdrvNT_getOneEntry(fi, dirInfo, filePattern) == 0) {
                            // もうファイルがない
                            break;
                        }
                        // 次エントリへのオフセット
                        st32(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.NextEntryOffset, bytesReturnedOne);
                        // 書き込み
                        hostdrvNT_memwrite(writeAddr, dirInfo, bytesReturnedOne);
                        // 次のエントリにアドレスを進める
                        wLength += bytesReturnedOne;
                        lastWriteAddr = writeAddr;
                        writeAddr += bytesReturnedOne;
                    }
                    if (wLength == 0) {
                        // 今回1つも返すものがない
                        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hFindFile) == 0) {
                            // 該当が1個もない場合
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000034, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                            leave(fp + 9568);
                            return;
                        } else {
                            // 該当が1個以上あるがもう返すものがない場合
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x80000006, 1 << 0 | 1 << 2 | 0);
                            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                            // Information
                            leave(fp + 9568);
                            return;
                        }
                    } else {
                        // 少なくとも1つのデータを返した
                        // 直前データの次データオフセットを消す
                        st32(dirInfo + NP2_FILE_BOTH_DIR_INFORMATION.NextEntryOffset, 0);
                        hostdrvNT_memwrite(lastWriteAddr, dirInfo, bytesReturnedOne);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, wLength, 1 << 0 | 1 << 2 | 0);
                    }
                } else {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000010, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                }
            }
        } else if (ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.minorFunction) == 0x02) {
            final int fileObject = fp + 9496;
            fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
            int fi = 0;
            int length = 0;
            int i = 0;
            // 非対応の場合抜ける
            if (s_pendingListCount == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000010, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            // 対象のファイルオブジェクトを取得
            if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
            fi = hostdrvNT_getFileInfo(fileObject);
            if (fi == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            // 監視を開始する
            length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.notifyDirectory + NP2_IO_STACK_LOCATION_anon_anon_9.length);
            if (Integer.compareUnsigned(length, 9) < 0) {
                // 後で領域を借りるので、バッファに9byte格納できないならSTATUS_BUFFER_TOO_SMALL
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 9568);
                return;
            }
            // あいているところへ放り込む
            for (i = 0; Integer.compareUnsigned(i, s_pendingListCount) < 0; i++) {
                int irpListAddr = s_pendingIrpListAddr + i * 4;
                int fileIdxListAddr = s_pendingAliveListAddr + i * 4;
                int irpAddr = Paging_h.cpu_lmemoryread_d(irpListAddr, 1 << 2 | 0);
                int fileIdx = Paging_h.cpu_lmemoryread_d(fileIdxListAddr, 1 << 2 | 0);
                if (irpAddr == 0 && fileIdx == 0) {
                    // 監視開始
                    Paging_h.cpu_lmemorywrite_d(fileIdxListAddr, Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0), 1 << 0 | 1 << 2 | 0);
                    // ファイルインデックスを記憶
                    s_pendingIndexOrCompleteCount = i;
                    // 待機開始対象のインデックスをセット
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr), ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.notifyDirectory + NP2_IO_STACK_LOCATION_anon_anon_9.length), 1 << 0 | 1 << 2 | 0);
                    // XXX: 出力用バッファを借りてlengthを無理やり記憶
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr) + 4, ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.notifyDirectory + NP2_IO_STACK_LOCATION_anon_anon_9.completionFilter), 1 << 0 | 1 << 2 | 0);
                    // XXX: 出力用バッファを借りてcompletionFilterを無理やり記憶
                    Paging_h.cpu_lmemorywrite_b(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr) + 8, ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.flags), 1 << 0 | 1 << 2 | 0);
                    // XXX: 出力用バッファを借りてflagsを無理やり記憶
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000103, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 9568);
                    return;
                }
            }
            // あいてないのでエラー
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000009A, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        } else {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000010, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        }
        leave(fp + 9568);
    }

    public static void hostdrvNT_IRP_MJ_QUERY_INFORMATION(int invokeInfo) {
        final int fp = enter(27344);
        int infoClass = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryFile + NP2_IO_STACK_LOCATION_anon_anon_8.FileInformationClass);
        int returnData = 0;
        int dataLen = 0;
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        int fi = 0;
        int allowOverflow = 1;
        // 対象のファイルオブジェクトを取得
        if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 27344);
            return;
        }
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
        fi = hostdrvNT_getFileInfo(fileObject);
        if (fi == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 27344);
            return;
        }
        // ファイル or ディレクトリ情報取得
        if (infoClass == Hostdrvntdef_h.FileBasicInformation) {
            final int basicInfo = fp + 64;
            fill(basicInfo, 0, NP2_FILE_BASIC_INFORMATION.SIZEOF);
            final int fileInfo = fp + 104;
            if (Hostdrvwincompat.GetFileAttributesExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0, fileInfo) != 0) {
                st64(basicInfo + NP2_FILE_BASIC_INFORMATION.CreationTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime));
                st64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastAccessTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime));
                st64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastWriteTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime));
                st64(basicInfo + NP2_FILE_BASIC_INFORMATION.ChangeTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime));
                st32(basicInfo + NP2_FILE_BASIC_INFORMATION.FileAttributes, ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes));
                if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) == 0 && ld32(basicInfo + NP2_FILE_BASIC_INFORMATION.FileAttributes) == 0) {
                    st32(basicInfo + NP2_FILE_BASIC_INFORMATION.FileAttributes, ld32(basicInfo + NP2_FILE_BASIC_INFORMATION.FileAttributes) | 0x00000080);
                }
                dataLen = NP2_FILE_BASIC_INFORMATION.SIZEOF;
                returnData = basicInfo;
            }
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileStandardInformation) {
            final int stdInfo = fp + 144;
            fill(stdInfo, 0, NP2_FILE_STANDARD_INFORMATION.SIZEOF);
            final int fileInfo = fp + 168;
            if (Hostdrvwincompat.GetFileAttributesExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0, fileInfo) != 0) {
                st64(stdInfo + NP2_FILE_STANDARD_INFORMATION.EndOfFile, (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeHigh) & 0xffffffffL) << 32 | ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeLow) & 0xffffffffL);
                st64(stdInfo + NP2_FILE_STANDARD_INFORMATION.AllocationSize, ld64(stdInfo + NP2_FILE_STANDARD_INFORMATION.EndOfFile));
                st32(stdInfo + NP2_FILE_STANDARD_INFORMATION.NumberOfLinks, 1);
                st8(stdInfo + NP2_FILE_STANDARD_INFORMATION.DeletePending, ldu8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose) != 0 ? 1 : 0);
                st8(stdInfo + NP2_FILE_STANDARD_INFORMATION.Directory, (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) & 0x00000010) != 0 ? 1 : 0);
                dataLen = NP2_FILE_STANDARD_INFORMATION.SIZEOF;
                returnData = stdInfo;
            }
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileEaInformation) {
            final int info = fp + 204;
            st32(info + NP2_FILE_EA_INFORMATION.EaSize, 0);
            st32(info + NP2_FILE_EA_INFORMATION.EaSize, 0);
            dataLen = NP2_FILE_EA_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileModeInformation) {
            final int info = fp + 208;
            st32(info + NP2_FILE_MODE_INFORMATION.Mode, 0);
            st32(info + NP2_FILE_MODE_INFORMATION.Mode, 0);
            dataLen = NP2_FILE_MODE_INFORMATION.SIZEOF;
            returnData = info;
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileAllInformation) {
            final int allInfo = fp + 212;
            fill(allInfo, 0, NP2_FILE_ALL_INFORMATION.SIZEOF);
            final int fileInfo = fp + 832;
            int fileNameBytes = Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName)) * 2;
            if (Integer.compareUnsigned(fileNameBytes, 520) < 0) {
                if (Hostdrvwincompat.GetFileAttributesExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0, fileInfo) != 0) {
                    if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) == 0 && ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) == 0) {
                        st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes, ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) | 0x00000080);
                    }
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.BasicInformation + NP2_FILE_BASIC_INFORMATION.CreationTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime));
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.BasicInformation + NP2_FILE_BASIC_INFORMATION.LastAccessTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime));
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.BasicInformation + NP2_FILE_BASIC_INFORMATION.LastWriteTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime));
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.BasicInformation + NP2_FILE_BASIC_INFORMATION.ChangeTime, ld64(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime));
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.BasicInformation + NP2_FILE_BASIC_INFORMATION.FileAttributes, ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes));
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.StandardInformation + NP2_FILE_STANDARD_INFORMATION.EndOfFile, (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeHigh) & 0xffffffffL) << 32 | ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.nFileSizeLow) & 0xffffffffL);
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.StandardInformation + NP2_FILE_STANDARD_INFORMATION.AllocationSize, ld64(allInfo + NP2_FILE_ALL_INFORMATION.StandardInformation + NP2_FILE_STANDARD_INFORMATION.EndOfFile));
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.StandardInformation + NP2_FILE_STANDARD_INFORMATION.NumberOfLinks, 1);
                    st8(allInfo + NP2_FILE_ALL_INFORMATION.StandardInformation + NP2_FILE_STANDARD_INFORMATION.DeletePending, 0);
                    st8(allInfo + NP2_FILE_ALL_INFORMATION.StandardInformation + NP2_FILE_STANDARD_INFORMATION.Directory, (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) & 0x00000010) != 0 ? 1 : 0);
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.InternalInformation + NP2_FILE_INTERNAL_INFORMATION.IndexNumber, (long) ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile));
                    // XXX: 適当な番号を返す
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.EaInformation + NP2_FILE_EA_INFORMATION.EaSize, 0);
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.AccessInformation + NP2_FILE_ACCESS_INFORMATION.AccessFlags, 0x001f0000);
                    st64(allInfo + NP2_FILE_ALL_INFORMATION.PositionInformation + NP2_FILE_POSITION_INFORMATION.CurrentByteOffset, ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset));
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.ModeInformation + NP2_FILE_MODE_INFORMATION.Mode, 0);
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.AlignmentInformation + NP2_FILE_ALIGNMENT_INFORMATION.AlignmentRequirement, 0);
                    st32(allInfo + NP2_FILE_ALL_INFORMATION.NameInformation + NP2_FILE_NAME_INFORMATION_FIXED.FileNameLength, fileNameBytes);
                    Hostdrvwincompat.hd_wcscpy(allInfo + NP2_FILE_ALL_INFORMATION.NameInformation + NP2_FILE_NAME_INFORMATION_FIXED.FileName, ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName));
                    // ファイル名の実際の長さに基づいて計算
                    dataLen = NP2_FILE_ALL_INFORMATION.SIZEOF - 520 + fileNameBytes;
                    returnData = allInfo;
                }
            }
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileAttributeTagInformation) {
            final int info = fp + 868;
            fill(info, 0, NP2_FILE_ATTRIBUTE_TAG_INFORMATION.SIZEOF);
            final int fileInfo = fp + 876;
            if (Hostdrvwincompat.GetFileAttributesExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0, fileInfo) != 0) {
                if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) == 0 && ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) == 0) {
                    st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes, ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) | 0x00000080);
                }
                st32(info + NP2_FILE_ATTRIBUTE_TAG_INFORMATION.FileAttributes, ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes));
                st32(info + NP2_FILE_ATTRIBUTE_TAG_INFORMATION.ReparseTag, 0);
                dataLen = NP2_FILE_ATTRIBUTE_TAG_INFORMATION.SIZEOF;
                returnData = info;
            }
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileNameInformation) {
            final int info = fp + 912;
            fill(info, 0, NP2_FILE_NAME_INFORMATION_FIXED.SIZEOF);
            int fileNameBytes = Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName)) * 2;
            if (Integer.compareUnsigned(fileNameBytes, 520) < 0) {
                st32(info + NP2_FILE_NAME_INFORMATION_FIXED.FileNameLength, fileNameBytes);
                Hostdrvwincompat.hd_wcscpy(info + NP2_FILE_NAME_INFORMATION_FIXED.FileName, ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName));
                // ファイル名の実際の長さに基づいて計算
                dataLen = NP2_FILE_NAME_INFORMATION_FIXED.SIZEOF - 520 + fileNameBytes;
                returnData = info;
            }
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileAlternateNameInformation) {
            final int info = fp + 1436;
            fill(info, 0, NP2_FILE_NAME_INFORMATION_FIXED.SIZEOF);
            final int shortName = fp + 1960;
            Libc.memset(shortName, 0, 128);
            if (hostdrvNT_getAlternateShortName(fi, shortName, 128 / 2) != 0) {
                int shortNameBytes = Hostdrvwincompat.hd_wcslen(shortName) * 2;
                if (Integer.compareUnsigned(shortNameBytes, 520) < 0) {
                    st32(info + NP2_FILE_NAME_INFORMATION_FIXED.FileNameLength, shortNameBytes);
                    Libc.memcpy(info + NP2_FILE_NAME_INFORMATION_FIXED.FileName, shortName, shortNameBytes);
                    // ファイル名の実際の長さに基づいて計算
                    dataLen = 4 + shortNameBytes;
                    returnData = info;
                }
            }
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        } else if (infoClass == Hostdrvntdef_h.FileNamesInformation) {
            int length = 0;
            final int fileObject_2 = fp + 2088;
            fill(fileObject_2, 0, NP2_FILE_OBJECT.SIZEOF);
            int isOverflow = 0;
            int writeLength = 0;
            final int findFileData = fp + 2152;
            final int findPath = fp + 10416;
            int findPathLen = 0;
            int hFindFile = 0;
            // ディレクトリかどうか確認
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 27344);
                return;
            }
            // ディレクトリ内の全ファイル検索
            Hostdrvwincompat.hd_wcscpy(findPath, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
            findPathLen = Hostdrvwincompat.hd_wcslen(findPath);
            if (ldu16(findPath + (findPathLen - 1) * 2) != '\\') {
                Hostdrvwincompat.hd_wcscat(findPath, s_10);
            }
            Hostdrvwincompat.hd_wcscat(findPath, s_11);
            length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryFile + NP2_IO_STACK_LOCATION_anon_anon_8.Length);
            while (Integer.compareUnsigned(writeLength + NP2_FILE_NAMES_INFORMATION.SIZEOF, length) <= 0) {
                final int data = fp + 26800;
                fill(data, 0, NP2_FILE_NAMES_INFORMATION.SIZEOF);
                int cFileNameLength = 0;
                if (hFindFile == 0 || hFindFile == -1) {
                    hFindFile = Hostdrvwincompat.FindFirstFileW(findPath, findFileData);
                    if (hFindFile == -1) {
                        hFindFile = 0;
                        break;
                    }
                } else {
                    if (Hostdrvwincompat.FindNextFileW(hFindFile, findFileData) == 0) {
                        break;
                    }
                }
                // 長すぎるファイル名は列挙除外
                cFileNameLength = Hostdrvwincompat.hd_wcslen(findFileData + WIN32_FIND_DATAW.cFileName);
                if (Integer.compareUnsigned(cFileNameLength, 4096) >= 0) {
                    continue;
                }
                // データセット
                st32(data + NP2_FILE_NAMES_INFORMATION.NextEntryOffset, 4);
                st32(data + NP2_FILE_NAMES_INFORMATION.FileIndex, 0);
                st32(data + NP2_FILE_NAMES_INFORMATION.FileNameLength, Hostdrvwincompat.hd_wcslen(findFileData + WIN32_FIND_DATAW.cFileName) * 2);
                Hostdrvwincompat.hd_wcscpy(data + NP2_FILE_NAMES_INFORMATION.FileName, findFileData + WIN32_FIND_DATAW.cFileName);
                // 書き込み
                hostdrvNT_memwrite(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr) + writeLength, data, NP2_FILE_NAMES_INFORMATION.SIZEOF);
                writeLength += NP2_FILE_NAMES_INFORMATION.SIZEOF;
            }
            // 1つも取得できなかった場合
            if (hFindFile == 0 || hFindFile == -1) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                // Status 0=STATUS_BUFFER_TOO_SMALL
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 27344);
                return;
            }
            // まだ残りのファイルがあるか確認
            if (Hostdrvwincompat.FindNextFileW(hFindFile, findFileData) != 0) {
                isOverflow = 1;
            }
            Hostdrvwincompat.FindClose(hFindFile);
            // 少なくとも1データが完全にかけていれば最後のエントリの次エントリオフセットを削除
            if (Integer.compareUnsigned(writeLength, NP2_FILE_NAMES_INFORMATION.SIZEOF) > 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr) + writeLength - NP2_FILE_NAMES_INFORMATION.SIZEOF, writeLength, 1 << 0 | 1 << 2 | 0);
            }
            // ステータスを返す
            if (isOverflow != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x80000005, 1 << 0 | 1 << 2 | 0);
            } else {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
            }
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, writeLength, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 27344);
            return;
        } else {
            // 結果をセット
            hostdrvNT_setQueryInformationResult(invokeInfo, returnData, dataLen, allowOverflow);
        }
        leave(fp + 27344);
    }

    public static void hostdrvNT_IRP_MJ_SET_INFORMATION(int invokeInfo) {
        final int fp = enter(16736);
        int infoClass = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryFile + NP2_IO_STACK_LOCATION_anon_anon_8.FileInformationClass);
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        int fi = 0;
        int allowOverflow = 1;
        int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.queryFile + NP2_IO_STACK_LOCATION_anon_anon_8.Length);
        int reopenIndex = 0;
        // リードオンリーなら拒否
        if ((s_hdrvAcc & Hostdrv_h.HDFMODE_WRITE) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000A2, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 16736);
            return;
        }
        // 対象のファイルオブジェクトを取得
        if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 16736);
            return;
        }
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
        fi = hostdrvNT_getFileInfo(fileObject);
        if (fi == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 16736);
            return;
        }
        // ファイル or ディレクトリ情報設定
        if (infoClass == Hostdrvntdef_h.FileBasicInformation) {
            final int basicInfo = fp + 64;
            fill(basicInfo, 0, NP2_FILE_BASIC_INFORMATION.SIZEOF);
            final int fileInfo = fp + 104;
            int changeFileTime = 0;
            // 入力データサイズが期待通りか確認
            if (Integer.compareUnsigned(length, NP2_FILE_BASIC_INFORMATION.SIZEOF) < 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 読み込み
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), basicInfo, NP2_FILE_BASIC_INFORMATION.SIZEOF);
            if (Hostdrvwincompat.GetFileAttributesExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0, fileInfo) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // ファイル属性を設定
            if (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.CreationTime) != 0xffffffffffffffffL && (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime + FILETIME.dwHighDateTime) != (int) (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.CreationTime) >>> 32) || ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime + FILETIME.dwLowDateTime) != (int) ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.CreationTime))) {
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime + FILETIME.dwHighDateTime, (int) (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.CreationTime) >>> 32));
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime + FILETIME.dwLowDateTime, (int) ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.CreationTime));
                changeFileTime = 1;
            }
            if (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastAccessTime) != 0xffffffffffffffffL && (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime + FILETIME.dwHighDateTime) != (int) (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastAccessTime) >>> 32) || ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime + FILETIME.dwLowDateTime) != (int) ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastAccessTime))) {
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime + FILETIME.dwHighDateTime, (int) (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastAccessTime) >>> 32));
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime + FILETIME.dwLowDateTime, (int) ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastAccessTime));
                changeFileTime = 1;
            }
            if (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastWriteTime) != 0xffffffffffffffffL && (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime + FILETIME.dwHighDateTime) != (int) (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastWriteTime) >>> 32) || ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime + FILETIME.dwLowDateTime) != (int) ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastWriteTime))) {
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime + FILETIME.dwHighDateTime, (int) (ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastWriteTime) >>> 32));
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime + FILETIME.dwLowDateTime, (int) ld64(basicInfo + NP2_FILE_BASIC_INFORMATION.LastWriteTime));
                changeFileTime = 1;
            }
            st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes, ld32(basicInfo + NP2_FILE_BASIC_INFORMATION.FileAttributes));
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes, ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) & ~0x00000010);
            } else if (ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) == 0) {
                st32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes, 0x00000080);
            }
            if (hostdrvNT_isSafeHostPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                leave(fp + 16736);
                return;
            }
            if (Hostdrvwincompat.SetFileAttributesW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes)) == 0) {
                int error = Hostdrvwincompat.GetLastError();
            }
            if (changeFileTime != 0) {
                int fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
                if (fh == 0 || fh == -1) {
                    // ファイルハンドルが閉じていたら再オープン
                    int fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
                    if (hostdrvNT_reopenFile(fsContextFileIndex) == 0) {
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        leave(fp + 16736);
                        return;
                    }
                    fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
                    if (fh == 0 || fh == -1) {
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        leave(fp + 16736);
                        return;
                    }
                    reopenIndex = fsContextFileIndex;
                }
                if (Hostdrvwincompat.SetFileTime(fh, fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftCreationTime, fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastAccessTime, fileInfo + WIN32_FILE_ATTRIBUTE_DATA.ftLastWriteTime) == 0) {
                    int error = Hostdrvwincompat.GetLastError();
                }
            }
            hostdrvNT_notifyChange(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0x00000003, 0);
        } else if (infoClass == Hostdrvntdef_h.FileEndOfFileInformation) {
            final int eofInfo = fp + 140;
            st64(eofInfo + NP2_FILE_END_OF_FILE_INFORMATION.EndOfFile, 0L);
            final int fileInfo = fp + 148;
            final int liAllocationSize = fp + 184;
            int fh = 0;
            // 入力データサイズが期待通りか確認
            if (Integer.compareUnsigned(length, NP2_FILE_END_OF_FILE_INFORMATION.SIZEOF) < 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 読み込み
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), eofInfo, NP2_FILE_END_OF_FILE_INFORMATION.SIZEOF);
            // ファイル長さを設定
            fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
            if (fh == 0 || fh == -1) {
                // ファイルハンドルが閉じていたら再オープン
                int fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
                if (hostdrvNT_reopenFile(fsContextFileIndex) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
                fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
                if (fh == 0 || fh == -1) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
                reopenIndex = fsContextFileIndex;
            }
            if (Long.compareUnsigned(ld64(eofInfo + NP2_FILE_END_OF_FILE_INFORMATION.EndOfFile), 0xffffffff & 0xffffffffL) > 0) {
                // 安全策　UINT最大値より大きいものは異常とする
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            st64(liAllocationSize + LARGE_INTEGER.QuadPart, ld64(eofInfo + NP2_FILE_END_OF_FILE_INFORMATION.EndOfFile));
            Hostdrvwincompat.SetFilePointerEx(fh, liAllocationSize, 0, 0);
            if (Hostdrvwincompat.SetEndOfFile(fh) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            hostdrvNT_notifyChange(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0x00000003, 0);
        } else if (infoClass == Hostdrvntdef_h.FileAllocationInformation) {
            final int allocInfo = fp + 192;
            st64(allocInfo + NP2_FILE_ALLOCATION_INFORMATION.AllocationSize, 0L);
            final int fileInfo = fp + 200;
            final int currentFileSize = fp + 240;
            int fh = 0;
            // 入力データサイズが期待通りか確認
            if (Integer.compareUnsigned(length, NP2_FILE_ALLOCATION_INFORMATION.SIZEOF) < 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 読み込み
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), allocInfo, NP2_FILE_ALLOCATION_INFORMATION.SIZEOF);
            // ファイル長さを設定
            fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
            if (fh == 0 || fh == -1) {
                // ファイルハンドルが閉じていたら再オープン
                int fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
                if (hostdrvNT_reopenFile(fsContextFileIndex) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
                fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
                if (fh == 0 || fh == -1) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
                reopenIndex = fsContextFileIndex;
            }
            if (Long.compareUnsigned(ld64(allocInfo + NP2_FILE_ALLOCATION_INFORMATION.AllocationSize), 0xffffffff & 0xffffffffL) > 0) {
                // 安全策　UINT最大値より大きいものは異常とする
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 実際のサイズは縮小する場合のみ変える
            if (Hostdrvwincompat.GetFileSizeEx(fh, currentFileSize) != 0) {
                if (Long.compareUnsigned(ld64(allocInfo + NP2_FILE_ALLOCATION_INFORMATION.AllocationSize), ld64(currentFileSize + LARGE_INTEGER.QuadPart)) < 0) {
                    final int liAllocationSize = fp + 248;
                    st64(liAllocationSize + LARGE_INTEGER.QuadPart, ld64(allocInfo + NP2_FILE_ALLOCATION_INFORMATION.AllocationSize));
                    Hostdrvwincompat.SetFilePointerEx(fh, liAllocationSize, 0, 0);
                    if (Hostdrvwincompat.SetEndOfFile(fh) == 0) {
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                        // Information
                        leave(fp + 16736);
                        return;
                    }
                }
            }
            hostdrvNT_notifyChange(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0x00000003, 0);
        } else if (infoClass == Hostdrvntdef_h.FileDispositionInformation) {
            final int disposeInfo = fp + 256;
            st8(disposeInfo + NP2_FILE_DISPOSITION_INFORMATION.DeleteFileOnClose, 0);
            final int fileInfo = fp + 260;
            // 入力データサイズが期待通りか確認
            if (Integer.compareUnsigned(length, NP2_FILE_DISPOSITION_INFORMATION.SIZEOF) < 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 共有ルートなら拒否
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000121, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                leave(fp + 16736);
                return;
            }
            // 削除不可なら拒否
            if ((s_hdrvAcc & Hostdrv_h.HDFMODE_DELETE) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // ファイルオープン時にDELETE権限がなければ拒否（ディレクトリはOK）
            if ((ld32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPIDesiredAccess) & 0x00010000) == 0 && ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 安全なパスでないなら不可
            if (hostdrvNT_isSafeHostPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                leave(fp + 16736);
                return;
            }
            // ディレクトリの場合、空でないならエラー
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0 && hostdrvNT_dirHasFiles(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000101, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // ファイル属性が読み取り専用なら拒否
            if (Hostdrvwincompat.GetFileAttributesExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0, fileInfo) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            if ((ld32(fileInfo + WIN32_FILE_ATTRIBUTE_DATA.dwFileAttributes) & 0x00000001) != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000121, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 読み込み
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), disposeInfo, NP2_FILE_DISPOSITION_INFORMATION.SIZEOF);
            // 削除フラグをセット
            if (ldu8(disposeInfo + NP2_FILE_DISPOSITION_INFORMATION.DeleteFileOnClose) != 0) {
                if (hostdrvNT_captureDeleteIdentity(fi) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000121, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    leave(fp + 16736);
                    return;
                }
                st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 1);
            } else {
                st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
                st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
            }
        } else if (infoClass == Hostdrvntdef_h.FileRenameInformation) {
            final int renameInfo = fp + 296;
            fill(renameInfo, 0, NP2_FILE_RENAME_INFORMATION.SIZEOF);
            int newPath = 0;
            final int newHostPath = fp + 308;
            fill(newHostPath, 0, 16384);
            st16(newHostPath, 0);
            final int fileInfo = fp + 16692;
            int pathLengthInBytes = 0;
            final int isRoot_p = fp + 16728;
            int fsContextFileIndex = 0;
            int oldFileName = 0;
            int oldHostFileName = 0;
            // 共有ルートなら不可
            if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isRoot) != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                leave(fp + 16736);
                return;
            }
            // 入力データサイズが期待通りか確認
            if (Integer.compareUnsigned(length, NP2_FILE_RENAME_INFORMATION.SIZEOF) < 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000023, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 削除不可なら拒否
            if ((s_hdrvAcc & Hostdrv_h.HDFMODE_DELETE) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 読み込み
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), renameInfo, NP2_FILE_RENAME_INFORMATION.SIZEOF);
            // 変更後のパス長さが異常なら拒否
            if (ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.FileNameLength) == 0 || Integer.compareUnsigned(ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.FileNameLength), 4096) > 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // XXX: 相対パスにしようとしてきた場合、対応していないので違うデバイス扱いとしておく
            if (ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.RootDirectory) != 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000D4, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 新ファイルパス文字列割り当て
            pathLengthInBytes = ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.FileNameLength);
            newPath = Libc.malloc(ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.FileNameLength) + 2);
            if (newPath == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            Libc.memset(newPath, 0, ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.FileNameLength) + 2);
            // 新ファイルパス部分を読み取り
            hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr) + 4 + 4 + 4, newPath, ld32(renameInfo + NP2_FILE_RENAME_INFORMATION.FileNameLength));
            // 新ファイルパスを\??\の形式で指定された場合、特例
            if (Hostdrvwincompat.hd_wcsnicmp(newPath, s_12, 4) == 0) {
                // ドライブ文字がないタイプならNG
                if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(newPath), 5) < 0) {
                    Libc.free(newPath);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000D4, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
                // \??\Z:\の形式のパスを前提に、ドライブ文字部分を適当にzに書き換え
                st16(newPath + 8, 'z');
                // \??\Z:\の形式のパスが来た場合、特例で\??\Z:\をカットして新ファイルパスとする
                if (Hostdrvwincompat.hd_wcsnicmp(newPath, s_13, 7) == 0) {
                    int pathTmp = newPath;
                    while (ldu16(pathTmp + 14) != 0) {
                        st16(pathTmp, ldu16(pathTmp + 14));
                        pathTmp += 2;
                    }
                    st16(pathTmp, ldu16(pathTmp + 14));
                } else {
                    // その他の形式なら不可
                    Libc.free(newPath);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000D4, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
            }
            // 新ファイルパスを\DosDevices\z:\の形式で指定された場合、特例
            if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(newPath), 15) >= 0 && Hostdrvwincompat.hd_wcsnicmp(newPath, s_14, 12) == 0 && ldu16(newPath + 26) == ':') {
                // \DosDevices\Z:\の形式のパスを前提に、ドライブ文字部分を適当にzに書き換え
                st16(newPath + 24, 'z');
                // \DosDevices\Z:\の形式のパスが来た場合、特例で\DosDevices\Z:\をカットして新ファイルパスとする
                if (Hostdrvwincompat.hd_wcsnicmp(newPath, s_15, 15) == 0) {
                    int pathTmp = newPath;
                    while (ldu16(pathTmp + 30) != 0) {
                        st16(pathTmp, ldu16(pathTmp + 30));
                        pathTmp += 2;
                    }
                    st16(pathTmp, ldu16(pathTmp + 30));
                } else {
                    // その他の形式なら不可
                    Libc.free(newPath);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000D4, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 16736);
                    return;
                }
            }
            // 長すぎるファイル名は不可
            if (Integer.compareUnsigned(Hostdrvwincompat.hd_wcslen(newPath), 4096) >= 0) {
                Libc.free(newPath);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // ホストのディレクトリパスへ変換
            if (hostdrvNT_getHostPath(newPath, newHostPath, isRoot_p, 0) != 0) {
                // パスが変
                Libc.free(newPath);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // ルートの移動は不可
            if (ldu8(isRoot_p) != 0) {
                Libc.free(newPath);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 16736);
                return;
            }
            // 安全なパスでないなら不可
            if (hostdrvNT_isSafeHostPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) == 0) {
                Libc.free(newPath);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000022, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                leave(fp + 16736);
                return;
            }
            // 一旦ファイルを閉じてから移動させる
            fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
            hostdrvNT_preCloseFile(fsContextFileIndex);
            if (!(Hostdrvwincompat.MoveFileExW(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), newHostPath, (ldu8(renameInfo + NP2_FILE_RENAME_INFORMATION.ReplaceIfExists) != 0 ? 0x00000001 : 0) | 0x00000002) != 0)) {
                int err = Hostdrvwincompat.GetLastError();
                if (err == 2) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000034, 1 << 0 | 1 << 2 | 0);
                } else if (err == 183) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000035, 1 << 0 | 1 << 2 | 0);
                } else {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                }
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                Libc.free(newPath);
                leave(fp + 16736);
                return;
            }
            // ファイルオブジェクトのパスを新パスに変えておく
            oldFileName = ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName);
            oldHostFileName = ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName);
            st32(fi + NP2HOSTDRVNT_FILEINFO.fileName, newPath);
            st32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName, Libc.malloc((Hostdrvwincompat.hd_wcslen(newHostPath) + 1) * 2));
            Hostdrvwincompat.hd_wcscpy(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), newHostPath);
            Libc.free(oldFileName);
            Libc.free(oldHostFileName);
            hostdrvNT_notifyChange(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), 0x00000005, 1);
        } else {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000002, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 16736);
            return;
        }
        if (reopenIndex != 0) {
            hostdrvNT_preCloseFile(reopenIndex);
        }
        // 結果（成功）をセット
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        leave(fp + 16736);
    }

    public static void hostdrvNT_IRP_MJ_CLEANUP(int invokeInfo) {
        final int fp = enter(64);
        // ファイルロックなどを解除する。また要求が来たら再オープンは出来るようにしておく
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        int fsContextFileIndex = 0;
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
        fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
        if (Integer.compareUnsigned(1, fsContextFileIndex) <= 0 && Integer.compareUnsigned(fsContextFileIndex, 65536) < 0 && ld32(hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.fileName) != 0) {
            if (ldu8(hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
            } else {
            }
            hostdrvNT_preCloseFile(fsContextFileIndex);
            st32(hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.hostdrvShareAccess, 0x00000001 | 0x00000002 | 0x00000004);
        }
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        leave(fp + 64);
    }

    public static void hostdrvNT_IRP_MJ_CLOSE(int invokeInfo) {
        final int fp = enter(64);
        // ファイルを完全に閉じる
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        int fsContextFileIndex = 0;
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
        fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
        if (Integer.compareUnsigned(1, fsContextFileIndex) <= 0 && Integer.compareUnsigned(fsContextFileIndex, 65536) < 0 && ld32(hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.fileName) != 0) {
            if (ldu8(hostdrvNT + HOSTDRVNT.files + fsContextFileIndex * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
            } else {
            }
            hostdrvNT_closeFile(fsContextFileIndex);
        }
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        leave(fp + 64);
    }

    public static void hostdrvNT_IRP_MJ_READ(int invokeInfo) {
        final int fp = enter(96);
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        int fi = 0;
        int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.read + NP2_IO_STACK_LOCATION_anon_anon_6.length);
        // 対象のファイルオブジェクトを取得
        if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 96);
            return;
        }
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
        fi = hostdrvNT_getFileInfo(fileObject);
        if (fi == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 96);
            return;
        }
        // ディレクトリかどうか判定
        if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
            // ディレクトリのリードは未サポート
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 96);
            return;
        } else {
            // ファイルのリード
            int fh = 0;
            long offset = 0;
            final int offsetLI = fp + 64;
            long fileLength = 0;
            long copySize = 0;
            int fileReadBuffer = 0;
            final int bytesRead_p = fp + 72;
            int reopenIndex = 0;
            // 長さ0なら成功扱いにする
            if (length == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 96);
                return;
            }
            // 読み出しオフセットを取得
            if (ld64(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.read + NP2_IO_STACK_LOCATION_anon_anon_6.byteOffset) != (0xfffffffe & 0xffffffffL)) {
                offset = ld64(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.read + NP2_IO_STACK_LOCATION_anon_anon_6.byteOffset);
            } else {
                offset = ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset);
            }
            // ファイル内容読み出し
            fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
            if (fh == 0 || fh == -1) {
                // ファイルハンドルが閉じていたら再オープン
                int fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
                if (hostdrvNT_reopenFile(fsContextFileIndex) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 96);
                    return;
                }
                fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
                if (fh == 0 || fh == -1) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 96);
                    return;
                }
                reopenIndex = fsContextFileIndex;
            }
            // ファイル終端ならSTATUS_END_OF_FILE
            st64(offsetLI + LARGE_INTEGER.QuadPart, offset);
            if (Hostdrvwincompat.SetFilePointerEx(fh, offsetLI, 0, 0) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000011, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 96);
                return;
            }
            {
                final int hostFileSize = fp + 80;
                if (Hostdrvwincompat.GetFileSizeEx(fh, hostFileSize) == 0 || ld64(hostFileSize + LARGE_INTEGER.QuadPart) < 0L) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000011, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    leave(fp + 96);
                    return;
                }
                fileLength = ld64(hostFileSize + LARGE_INTEGER.QuadPart);
            }
            if (Long.compareUnsigned(offset, fileLength) >= 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000011, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 96);
                return;
            }
            // データコピーサイズ計算
            copySize = fileLength - offset;
            if (Long.compareUnsigned(length & 0xffffffffL, copySize) < 0) {
                copySize = length & 0xffffffffL;
            }
            // バッファを確保
            fileReadBuffer = Libc.malloc((int) copySize);
            if (fileReadBuffer == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 96);
                return;
            }
            st32(bytesRead_p, 0);
            if (Hostdrvwincompat.ReadFile(fh, fileReadBuffer, (int) copySize, bytesRead_p, 0) == 0) {
                Libc.free(fileReadBuffer);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 96);
                return;
            }
            // 書き込み
            if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr) != 0) {
                hostdrvNT_memwrite(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr), fileReadBuffer, (int) copySize);
            } else {
                copySize = 0L;
            }
            // もう要らないのでメモリ解放
            Libc.free(fileReadBuffer);
            // 同期アクセスならバイトオフセットを更新
            if ((ld32(fileObject + NP2_FILE_OBJECT.Flags) & 0x00000002) != 0) {
                st64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset, offset + copySize);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) + NP2_FILE_OBJECT.CurrentByteOffset, (int) ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset), 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) + NP2_FILE_OBJECT.CurrentByteOffset + 4, (int) (ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset) >>> 32), 1 << 0 | 1 << 2 | 0);
            }
            if (reopenIndex != 0) {
                hostdrvNT_preCloseFile(reopenIndex);
            }
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, (int) copySize, 1 << 0 | 1 << 2 | 0);
        }
        leave(fp + 96);
    }

    public static void hostdrvNT_IRP_MJ_WRITE(int invokeInfo) {
        final int fp = enter(80);
        final int fileObject = fp + 0;
        fill(fileObject, 0, NP2_FILE_OBJECT.SIZEOF);
        int fi = 0;
        int length = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.write + NP2_IO_STACK_LOCATION_anon_anon_6.length);
        // リードオンリーなら拒否
        if ((s_hdrvAcc & Hostdrv_h.HDFMODE_WRITE) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000A2, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 80);
            return;
        }
        // 対象のファイルオブジェクトを取得
        if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 80);
            return;
        }
        hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject), fileObject, NP2_FILE_OBJECT.SIZEOF);
        fi = hostdrvNT_getFileInfo(fileObject);
        if (fi == 0) {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 80);
            return;
        }
        // ディレクトリかどうか判定
        if (ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0) {
            // ディレクトリへの書き込みは不可
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            // Information
            leave(fp + 80);
            return;
        } else {
            int fh = 0;
            long offset = 0;
            final int offsetLI = fp + 64;
            long fileLength = 0;
            long copySize = 0;
            int fileWriteBuffer = 0;
            final int bytesWrite_p = fp + 72;
            int reopenIndex = 0;
            // 長さ0なら成功扱いにする
            if (length == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 80);
                return;
            }
            // 書き込みオフセットを取得
            if (ld64(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.write + NP2_IO_STACK_LOCATION_anon_anon_6.byteOffset) != (0xfffffffe & 0xffffffffL)) {
                offset = ld64(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.write + NP2_IO_STACK_LOCATION_anon_anon_6.byteOffset);
            } else {
                offset = ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset);
            }
            // ファイル内容書き込み
            fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
            if (fh == 0 || fh == -1) {
                // ファイルハンドルが閉じていたら再オープン
                int fsContextFileIndex = Paging_h.cpu_lmemoryread_d(ld32(fileObject + NP2_FILE_OBJECT.FsContext) + s_fsContextUserDataOffset, 1 << 2 | 0);
                if (hostdrvNT_reopenFile(fsContextFileIndex) == 0) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000033, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 80);
                    return;
                }
                fh = ld32(fi + NP2HOSTDRVNT_FILEINFO.hFile);
                if (fh == 0 || fh == -1) {
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                    Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                    // Information
                    leave(fp + 80);
                    return;
                }
                reopenIndex = fsContextFileIndex;
            }
            // ファイル書き込み位置の設定
            st64(offsetLI + LARGE_INTEGER.QuadPart, offset);
            if (Hostdrvwincompat.SetFilePointerEx(fh, offsetLI, 0, 0) == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000011, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 80);
                return;
            }
            // 書き込みサイズ
            copySize = length & 0xffffffffL;
            // バッファを確保
            fileWriteBuffer = Libc.malloc((int) copySize);
            if (fileWriteBuffer == 0) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 80);
                return;
            }
            // 書き込みデータをメモリから読み取り
            if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr) != 0) {
                hostdrvNT_memread(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr), fileWriteBuffer, (int) copySize);
            } else {
                Libc.free(fileWriteBuffer);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 80);
                return;
            }
            // ファイルに書き込む
            st32(bytesWrite_p, 0);
            if (Hostdrvwincompat.WriteFile(fh, fileWriteBuffer, (int) copySize, bytesWrite_p, 0) == 0) {
                Libc.free(fileWriteBuffer);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC000000D, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                leave(fp + 80);
                return;
            }
            // ファイルを閉じる
            Libc.free(fileWriteBuffer);
            // 同期アクセスならバイトオフセットを更新
            if ((ld32(fileObject + NP2_FILE_OBJECT.Flags) & 0x00000002) != 0) {
                st64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset, offset + copySize);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) + NP2_FILE_OBJECT.CurrentByteOffset, (int) ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset), 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.fileObject) + NP2_FILE_OBJECT.CurrentByteOffset + 4, (int) (ld64(fileObject + NP2_FILE_OBJECT.CurrentByteOffset) >>> 32), 1 << 0 | 1 << 2 | 0);
            }
            if (reopenIndex != 0) {
                hostdrvNT_preCloseFile(reopenIndex);
            }
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0, 1 << 0 | 1 << 2 | 0);
            // Status STATUS_SUCCESS
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, (int) copySize, 1 << 0 | 1 << 2 | 0);
        }
        leave(fp + 80);
    }

    public static void hostdrvNT_IRP_MJ_FILE_SYSTEM_CONTROL(int invokeInfo) {
        if (ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.minorFunction) == 0x00) {
            if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x00090054) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000010, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x00090000) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BB, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x00090004) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BB, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x0009008c) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BB, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x00090008) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BB, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x00090028) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BB, 1 << 0 | 1 << 2 | 0);
                // Status STATUS_NOT_SUPPORTED
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x00090020) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else if (ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.fileSystemControl + NP2_IO_STACK_LOCATION_anon_anon_3.FsControlCode) == 0x0009003c) {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC00000BB, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            } else {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000010, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
            }
        } else {
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000002, 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
        }
    }

    public static void hostdrvNT_IRP_MJ_DEVICE_CONTROL(int invokeInfo) {
        int ioControlCode = ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.parameters + NP2_IO_STACK_LOCATION_anon.deviceIoControl + NP2_IO_STACK_LOCATION_anon_anon_4.IoControlCode);
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0xC0000002, 1 << 0 | 1 << 2 | 0);
        Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
    }

    /**
     * ---------- Entry Function
     */
    public static void hostdrvNT_invoke() {
        final int fp = enter(64);
        final int invokeInfo = fp + 0;
        if (ldu16(s_hdrvRoot) == 0 || ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0) {
            // 無効の場合何もせずに抜ける
            leave(fp + 64);
            return;
        }
        // HAXMレジスタを読み取り
        // HAXMレジスタ→猫レジスタにコピー
        // ドライバから渡されたメモリアドレスからデータを直接読み取り
        hostdrvNT_memread(Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr), 1 << 2 | 0), invokeInfo + HOSTDRVNT_INVOKEINFO.stack, NP2_IO_STACK_LOCATION.SIZEOF);
        st32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 4, 1 << 2 | 0));
        st32(invokeInfo + HOSTDRVNT_INVOKEINFO.inBufferAddr, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 8, 1 << 2 | 0));
        st32(invokeInfo + HOSTDRVNT_INVOKEINFO.deviceFlags, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 12, 1 << 2 | 0));
        st32(invokeInfo + HOSTDRVNT_INVOKEINFO.outBufferAddr, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 16, 1 << 2 | 0));
        st32(invokeInfo + HOSTDRVNT_INVOKEINFO.sectionObjectPointerAddr, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 20, 1 << 2 | 0));
        if (ld32(hostdrvNT + HOSTDRVNT.cmdBaseVersion) >= 1) {
            st32(hostdrvNT + HOSTDRVNT.version, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 24, 1 << 2 | 0));
        } else {
            st32(hostdrvNT + HOSTDRVNT.version, 0);
        }
        if (ld32(hostdrvNT + HOSTDRVNT.version) >= 4) {
            s_fsContextUserDataOffset = 40;
        } else {
            s_fsContextUserDataOffset = 0;
        }
        if (ld32(hostdrvNT + HOSTDRVNT.version) >= 2) {
            // IO待機用
            s_pendingListCount = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 28, 1 << 2 | 0);
            s_pendingIrpListAddr = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 32, 1 << 2 | 0);
            s_pendingAliveListAddr = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 36, 1 << 2 | 0);
            s_pendingIndexOrCompleteCount = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 40, 1 << 2 | 0);
        } else {
            // 対応していない旧ドライバ
            s_pendingListCount = 0;
        }
        if (ld32(hostdrvNT + HOSTDRVNT.version) >= 3) {
            // おぷしょん
            s_hostdrvNTOptions = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 44, 1 << 2 | 0);
            // ホストファイルシステム監視
            hostdrvNT_invokeMonitorChangeFS();
        } else {
            // 対応していない旧ドライバ
            s_hostdrvNTOptions = 0x0;
        }
        switch (ldu8(invokeInfo + HOSTDRVNT_INVOKEINFO.stack + NP2_IO_STACK_LOCATION.majorFunction)) {
        case 0x00:
            {
                hostdrvNT_IRP_MJ_CREATE(invokeInfo);
                break;
            }
        case 0x0a:
            {
                hostdrvNT_IRP_MJ_QUERY_VOLUME_INFORMATION(invokeInfo);
                break;
            }
        case 0x0c:
            {
                hostdrvNT_IRP_MJ_DIRECTORY_CONTROL(invokeInfo);
                break;
            }
        case 0x05:
            {
                hostdrvNT_IRP_MJ_QUERY_INFORMATION(invokeInfo);
                break;
            }
        case 0x06:
            {
                hostdrvNT_IRP_MJ_SET_INFORMATION(invokeInfo);
                break;
            }
        case 0x12:
            {
                hostdrvNT_IRP_MJ_CLEANUP(invokeInfo);
                break;
            }
        case 0x02:
            {
                hostdrvNT_IRP_MJ_CLOSE(invokeInfo);
                break;
            }
        case 0x03:
            {
                hostdrvNT_IRP_MJ_READ(invokeInfo);
                break;
            }
        case 0x04:
            {
                hostdrvNT_IRP_MJ_WRITE(invokeInfo);
                break;
            }
        case 0x0d:
            {
                hostdrvNT_IRP_MJ_FILE_SYSTEM_CONTROL(invokeInfo);
                break;
            }
        case 0x0e:
            {
                hostdrvNT_IRP_MJ_DEVICE_CONTROL(invokeInfo);
                break;
            }
        case 0x11:
            {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                // XXX: 成功したことにする 本当はファイルロックを真面目に作るべき
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                break;
            }
        case 0x09:
            {
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr), 0x00000000, 1 << 0 | 1 << 2 | 0);
                Paging_h.cpu_lmemorywrite_d(ld32(invokeInfo + HOSTDRVNT_INVOKEINFO.statusAddr) + 4, 0, 1 << 0 | 1 << 2 | 0);
                // Information
                break;
            }
        default:
            {
                break;
            }
        }
        if (ld32(hostdrvNT + HOSTDRVNT.version) >= 2) {
            Paging_h.cpu_lmemorywrite_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 40, s_pendingIndexOrCompleteCount, 1 << 0 | 1 << 2 | 0);
        }
        leave(fp + 64);
    }

    /**
     * ホストファイルシステム変更の監視専用簡略版
     */
    public static void hostdrvNT_invokeNotify() {
        final int fp = enter(64);
        final int invokeInfo = fp + 0;
        if (ldu16(s_hdrvRoot) == 0 || ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0) {
            // 無効の場合何もせずに抜ける
            leave(fp + 64);
            return;
        }
        // HAXMレジスタを読み取り
        // HAXMレジスタ→猫レジスタにコピー
        // ドライバから渡されたメモリアドレスからデータを直接読み取り
        st32(hostdrvNT + HOSTDRVNT.version, Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr), 1 << 2 | 0));
        s_pendingListCount = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 4, 1 << 2 | 0);
        s_pendingIrpListAddr = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 8, 1 << 2 | 0);
        s_pendingAliveListAddr = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 12, 1 << 2 | 0);
        s_pendingIndexOrCompleteCount = Paging_h.cpu_lmemoryread_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 16, 1 << 2 | 0);
        if (ld32(hostdrvNT + HOSTDRVNT.version) >= 4) {
            s_fsContextUserDataOffset = 40;
        } else {
            s_fsContextUserDataOffset = 0;
        }
        // ホストファイルシステム監視
        hostdrvNT_invokeMonitorChangeFS();
        Paging_h.cpu_lmemorywrite_d(ld32(hostdrvNT + HOSTDRVNT.dataAddr) + 16, s_pendingIndexOrCompleteCount, 1 << 0 | 1 << 2 | 0);
        leave(fp + 64);
    }

    /**
     * ---------- IO Ports
     */
    public static void hostdrvNT_o7ec(int port, int dat) {
        st32(hostdrvNT + HOSTDRVNT.dataAddr, dat << 24 | ld32(hostdrvNT + HOSTDRVNT.dataAddr) >>> 8);
    }

    public static void hostdrvNT_o7ee(int port, int dat) {
        if (dat == 'H') {
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, 1);
        } else if (dat == 'D' && ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) == 1) {
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) + 1);
        } else if (dat == 'R' && ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) == 2) {
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) + 1);
        } else if (dat == '9' && ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) == 3) {
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) + 1);
        } else if (dat == '8' && ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) == 4) {
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) + 1);
        } else if (ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) == 5) {
            if ('0' <= dat && dat <= '9') {
                st32(hostdrvNT + HOSTDRVNT.cmdBaseVersion, (dat - '0') * 10);
                st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) + 1);
            } else if (dat == 'M') {
                // ファイルシステム監視用呼び出し
                hostdrvNT_invokeNotify();
                st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, 0);
            }
        } else if ('0' <= dat && dat <= '9' && ld32(hostdrvNT + HOSTDRVNT.cmdInvokePos) == 6) {
            st32(hostdrvNT + HOSTDRVNT.cmdBaseVersion, ld32(hostdrvNT + HOSTDRVNT.cmdBaseVersion) + (dat - '0'));
            if (ld32(hostdrvNT + HOSTDRVNT.dataAddr) != 0) {
                // 呼び出し
                hostdrvNT_invoke();
            } else {
                // リセット
                hostdrvNT_reset();
            }
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, 0);
        } else {
            st32(hostdrvNT + HOSTDRVNT.cmdInvokePos, 0);
        }
    }

    public static int hostdrvNT_i7ec(int port) {
        return 98;
    }

    public static int hostdrvNT_i7ee(int port) {
        return 21;
    }

    /**
     * System Function
     */
    public static void hostdrvNT_initialize() {
        Libc.memset(hostdrvNT, 0, HOSTDRVNT.SIZEOF);
        hostdrvNT_updateHDrvRoot();
    }

    public static void hostdrvNT_deinitialize() {
        hostdrvNT_stopMonitorChangeFS();
        hostdrvNT_closeAllFiles();
        Hostdrvs.hostdrvs_invalidateshortnamecache();
    }

    /**
     * リセットルーチンで呼ぶべし
     */
    public static void hostdrvNT_reset() {
        hostdrvNT_deinitialize();
        hostdrvNT_initialize();
    }

    public static void hostdrvNT_bind() {
        if (ldu8(Pccore.np2cfg + NP2CFG.hdrvntenable) != 0) {
            Iocore.iocore_attachout(0x07ec, fp_hostdrvNT_o7ec);
            Iocore.iocore_attachout(0x07ee, fp_hostdrvNT_o7ee);
            Iocore.iocore_attachinp(0x07ec, fp_hostdrvNT_i7ec);
            Iocore.iocore_attachinp(0x07ee, fp_hostdrvNT_i7ee);
        }
    }

    /**
     * ---------- state save
     */
    public static int hostdrvNT_sfsave(int sfh, int tbl) {
        final int fp = enter(32);
        final int sfVersion_p = fp + 0;
        st32(sfVersion_p, 0);
        final int validDataCount_p = fp + 4;
        st32(validDataCount_p, 0);
        final int i_p = fp + 8;
        int ret = 0;
        ret = Statsave.statflag_write(sfh, sfVersion_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 32);
            return ret;
        }
        ret |= Statsave.statflag_write(sfh, hostdrvNT + HOSTDRVNT.cmdInvokePos, 4);
        for (st32(i_p, 1); ld32(i_p) < 65536; st32(i_p, ld32(i_p) + 1)) {
            if (ld32(hostdrvNT + HOSTDRVNT.files + ld32(i_p) * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.fileName) != 0) {
                st32(validDataCount_p, ld32(validDataCount_p) + 1);
            }
        }
        ret |= Statsave.statflag_write(sfh, validDataCount_p, 4);
        for (st32(i_p, 1); ld32(i_p) < 65536; st32(i_p, ld32(i_p) + 1)) {
            if (ld32(hostdrvNT + HOSTDRVNT.files + ld32(i_p) * NP2HOSTDRVNT_FILEINFO.SIZEOF + NP2HOSTDRVNT_FILEINFO.fileName) != 0) {
                final int fileNameLength_p = fp + 12;
                st32(fileNameLength_p, 0);
                final int hostFileNameLength_p = fp + 16;
                st32(hostFileNameLength_p, 0);
                int fi = hostdrvNT + HOSTDRVNT.files + ld32(i_p) * NP2HOSTDRVNT_FILEINFO.SIZEOF;
                Statsave.statflag_write(sfh, i_p, 4);
                st32(fileNameLength_p, (Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName)) + 1) * 2);
                Statsave.statflag_write(sfh, fileNameLength_p, 4);
                Statsave.statflag_write(sfh, ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName), ld32(fileNameLength_p));
                if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) != 0) {
                    st32(hostFileNameLength_p, (Hostdrvwincompat.hd_wcslen(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName)) + 1) * 2);
                    Statsave.statflag_write(sfh, hostFileNameLength_p, 4);
                    Statsave.statflag_write(sfh, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), ld32(hostFileNameLength_p));
                } else {
                    st32(hostFileNameLength_p, 0);
                    Statsave.statflag_write(sfh, hostFileNameLength_p, 4);
                }
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.isRoot, 1);
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.isDirectory, 1);
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPIDesiredAccess, 4);
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvShareAccess, 4);
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPICreateDisposition, 4);
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvFileAttributes, 4);
                {
                    final int savedDeleteOnClose_p = fp + 20;
                    st8(savedDeleteOnClose_p, 0);
                    // 削除情報は保存しない
                    Statsave.statflag_write(sfh, savedDeleteOnClose_p, 1);
                }
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.allowDeleteChild, 1);
                st16(fi + NP2HOSTDRVNT_FILEINFO.extendLength, 0);
                Statsave.statflag_write(sfh, fi + NP2HOSTDRVNT_FILEINFO.extendLength, 2);
                st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
                // ステートセーブ後の終了処理でファイル削除が行われないようにする。安全のためロード時の復元もしない
                st32(validDataCount_p, ld32(validDataCount_p) + 1);
            }
        }
        leave(fp + 32);
        return ret;
    }

    public static int hostdrvNT_sfload(int sfh, int tbl) {
        final int fp = enter(8224);
        final int sfVersion_p = fp + 0;
        st32(sfVersion_p, 0);
        final int validDataCount_p = fp + 4;
        st32(validDataCount_p, 0);
        int k = 0;
        final int i_p = fp + 8;
        int ret = 0;
        hostdrvNT_closeAllFiles();
        ret = Statsave.statflag_read(sfh, sfVersion_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 8224);
            return ret;
        }
        if (ld32(sfVersion_p) == 0) {
            Statsave.statflag_read(sfh, hostdrvNT + HOSTDRVNT.cmdInvokePos, 4);
            Statsave.statflag_read(sfh, validDataCount_p, 4);
            for (k = 0; k < ld32(validDataCount_p); k++) {
                final int fileNameLength_p = fp + 12;
                st32(fileNameLength_p, 0);
                final int hostFileNameLength_p = fp + 16;
                st32(hostFileNameLength_p, 0);
                int fi = 0;
                Statsave.statflag_read(sfh, i_p, 4);
                if (ld32(i_p) >= 65536) {
                    leave(fp + 8224);
                    return Statsave_h.STATFLAG_FAILURE;
                }
                fi = hostdrvNT + HOSTDRVNT.files + ld32(i_p) * NP2HOSTDRVNT_FILEINFO.SIZEOF;
                st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
                st32(fi + NP2HOSTDRVNT_FILEINFO.deleteVolumeSerialNumber, 0);
                st32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexHigh, 0);
                st32(fi + NP2HOSTDRVNT_FILEINFO.deleteFileIndexLow, 0);
                Statsave.statflag_read(sfh, fileNameLength_p, 4);
                st32(fi + NP2HOSTDRVNT_FILEINFO.fileName, Libc.malloc(ld32(fileNameLength_p)));
                Statsave.statflag_read(sfh, ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName), ld32(fileNameLength_p));
                Statsave.statflag_read(sfh, hostFileNameLength_p, 4);
                if (ld32(hostFileNameLength_p) != 0) {
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName, Libc.malloc(ld32(hostFileNameLength_p)));
                    Statsave.statflag_read(sfh, ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), ld32(hostFileNameLength_p));
                }
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.isRoot, 1);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.isDirectory, 1);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPIDesiredAccess, 4);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvShareAccess, 4);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPICreateDisposition, 4);
                // CreateDispositionが新規作成などの場合は通常オープンへ書き換える
                st32(fi + NP2HOSTDRVNT_FILEINFO.hostdrvWinAPICreateDisposition, 3);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.hostdrvFileAttributes, 4);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 1);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.allowDeleteChild, 1);
                Statsave.statflag_read(sfh, fi + NP2HOSTDRVNT_FILEINFO.extendLength, 2);
                if (ldu16(fi + NP2HOSTDRVNT_FILEINFO.extendLength) > 0) {
                    // ダミーリード
                    int dummyBuffer = Libc.malloc(ldu16(fi + NP2HOSTDRVNT_FILEINFO.extendLength));
                    Statsave.statflag_read(sfh, dummyBuffer, ldu16(fi + NP2HOSTDRVNT_FILEINFO.extendLength));
                    Libc.free(dummyBuffer);
                }
                {
                    final int safeHostPath = fp + 20;
                    final int safeIsRoot_p = fp + 8212;
                    if (ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName) == 0 || hostdrvNT_getHostPath(ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName), safeHostPath, safeIsRoot_p, 0) != 0) {
                        Libc.free(ld32(fi + NP2HOSTDRVNT_FILEINFO.fileName));
                        st32(fi + NP2HOSTDRVNT_FILEINFO.fileName, 0);
                        if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) != 0) {
                            Libc.free(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
                        }
                        st32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName, 0);
                        st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
                        st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
                        continue;
                    }
                    if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) != 0) {
                        Libc.free(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName));
                    }
                    st32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName, Libc.malloc((Hostdrvwincompat.hd_wcslen(safeHostPath) + 1) * 2));
                    if (ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName) == 0) {
                        leave(fp + 8224);
                        return Statsave_h.STATFLAG_FAILURE;
                    }
                    Hostdrvwincompat.hd_wcscpy(ld32(fi + NP2HOSTDRVNT_FILEINFO.hostFileName), safeHostPath);
                    st8(fi + NP2HOSTDRVNT_FILEINFO.isRoot, ldu8(fi + NP2HOSTDRVNT_FILEINFO.isDirectory) != 0 ? ldu8(safeIsRoot_p) : 0);
                    // 同一性保証が難しいのでDeleteフラグは復元しないほうが安全
                    st8(fi + NP2HOSTDRVNT_FILEINFO.deleteOnClose, 0);
                    st8(fi + NP2HOSTDRVNT_FILEINFO.deleteIdentityValid, 0);
                }
            }
        } else {
            leave(fp + 8224);
            return Statsave_h.STATFLAG_FAILURE;
        }
        leave(fp + 8224);
        return ret;
    }
}
