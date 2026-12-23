// ported from np2kai: generic/hostdrvs.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.codecnv.Sjisucs2;
import vavi.apps.np2kai2.codecnv.Ucs2sjis;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct.DOSDATE;
import vavi.apps.np2kai2.struct.DOSTIME;
import vavi.apps.np2kai2.struct.FLINFO;
import vavi.apps.np2kai2.struct.HDRVFILE;
import vavi.apps.np2kai2.struct.HDRVPATH;
import vavi.apps.np2kai2.struct.HDRVSFNCACHE;
import vavi.apps.np2kai2.struct.HDRVSFNENTRY;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.SFNUSEDSET;
import vavi.apps.np2kai2.struct.SFNUSEDSLOT;
import vavi.apps.np2kai2.struct._HDRVHANDLE;
import vavi.apps.np2kai2.struct._HDRVLST;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hostdrvs.c
 */
@SuppressWarnings("unused")
public final class Hostdrvs {

    private Hostdrvs() {}

    /**
     * ���\��œK���ŗD�悵�Ȃ����������R�[�h�Ȃ̂ł킴�ƕʃZ�O�����g�ɒu��
     * #pragma code_seg(".MISCCODE")
     * ! ���[�g���
     */
    public static final int s_hddroot = alloc(HDRVFILE.SIZEOF, 4);
    /**
     * ! ����
     */
    public static final int s_self = alloc(11, 4);
    /**
     * ! �e
     */
    public static final int s_parent = alloc(11, 4);
    /**
     * ! DOS�ŋ������L�����N�^
     */
    public static final int s_cDosCharacters = alloc(12, 4);
    public static int s_nShortNameMode;
    public static final int s_sfnCache = alloc(8 * HDRVSFNCACHE.SIZEOF, 4);
    public static int s_sfnCacheAge;
    public static final int MakeTildeFcb_s_fallback = alloc(5, 4);

    public static final int fp_CloseFileHandle = fn((Fn.I_II) Hostdrvs::CloseFileHandle);
    public static final int fp_CompareRawByName = fn((Fn.I_II) Hostdrvs::CompareRawByName);
    public static final int fp_CompareRawByOrder = fn((Fn.I_II) Hostdrvs::CompareRawByOrder);
    public static final int fp_IsHandleInvalid = fn((Fn.I_II) Hostdrvs::IsHandleInvalid);

    static final int s_0 = cstr(".");
    static final int s_1 = cstr("..");
    static final int s_2 = cstr("");

    /** initial values of the static data */
    public static void init_() {
        init8(s_hddroot + HDRVFILE.fcbname, ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ');
        st32(s_hddroot + HDRVFILE.attr, 0x10);
        init8(s_self, '.', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ');
        init8(s_parent, '.', '.', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ');
        init8(s_cDosCharacters, 0xfa, 0x23, 0xff, 0x03, 0xff, 0xff, 0xff, 0xef, 0x01, 0x00, 0x00, 0x40);
        s_nShortNameMode = Hostdrv_h.HOSTDRV_SHORTNAME_TILDE;
        stz(MakeTildeFcb_s_fallback, "FILE");
    }

    /**
     * OEMCHAR helpers kept local so generic/hostdrvs.c does not require the
     * Windows _tcs* family.  Case-insensitive filename comparisons are delegated
     * to the active dosio backend; exact cache-key comparisons stay local.
     */
    public static int HostOemCharValue(int c) {
        if (1 == 1) {
            return c & 0xff;
        }
        return c;
    }

    public static int HostOemCmp(int a, int b) {
        int ca = 0;
        int cb = 0;
        for (; ; ) {
            ca = HostOemCharValue(lds8(a++));
            cb = HostOemCharValue(lds8(b++));
            if (ca != cb) {
                return Integer.compareUnsigned(ca, cb) > 0 ? 1 : -1;
            }
            if (ca == 0) {
                return 0;
            }
        }
    }

    public static int HostOemIcmp(int a, int b) {
        // Use the backend's filename comparison semantics.  This preserves the
        // Windows/SJIS behavior while allowing X11/SDL2 to apply their native
        // case-folding rules.  Cache keys themselves remain byte/code-unit exact
        // (HostOemCmp) so case-sensitive host filesystems cannot alias /Foo and
        // /foo to the same SFN cache entry.
        return Milstr.milutf8_cmp(a, b);
    }

    public static int HostOemNcmp(int a, int b, int n) {
        int ca = 0;
        int cb = 0;
        while (n-- != 0) {
            ca = HostOemCharValue(lds8(a++));
            cb = HostOemCharValue(lds8(b++));
            if (ca != cb) {
                return Integer.compareUnsigned(ca, cb) > 0 ? 1 : -1;
            }
            if (ca == 0) {
                return 0;
            }
        }
        return 0;
    }

    public static int HostOemLen(int s) {
        int p = 0;
        p = s;
        while (lds8(p) != 0) {
            p++;
        }
        return p - s;
    }

    public static int SfnNameMonitorValid(int pMonitor) {
        return pMonitor != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static void SfnNameMonitorClose(int pMonitor) {
    }

    public static void ClearSfnCacheSlot(int nSlot) {
        if (Integer.compareUnsigned(nSlot, 8) >= 0) {
            return;
        }
        if (ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pEntries) != 0) {
            Libc.free(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pEntries));
        }
        SfnNameMonitorClose(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange));
        Libc.memset(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF, 0, HDRVSFNCACHE.SIZEOF);
    }

    public static void hostdrvs_invalidateshortnamecache() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            ClearSfnCacheSlot(i);
        }
        s_sfnCacheAge = 0;
    }

    /**
     * Short File Name�̂������[���ݒ�
     */
    public static void hostdrvs_setshortnamemode(int nMode) {
        int nOldMode = 0;
        nOldMode = s_nShortNameMode;
        switch (nMode) {
        case Hostdrv_h.HOSTDRV_SHORTNAME_LEGACY:
        case Hostdrv_h.HOSTDRV_SHORTNAME_TILDE:
            s_nShortNameMode = nMode;
            break;
        default:
            s_nShortNameMode = Hostdrv_h.HOSTDRV_SHORTNAME_TILDE;
            break;
        }
        if (nOldMode != s_nShortNameMode) {
            hostdrvs_invalidateshortnamecache();
        }
    }

    /**
     * Short File Name�̂������[���擾
     */
    public static int hostdrvs_getshortnamemode() {
        return s_nShortNameMode;
    }

    /**
     * �p�X�� FCB �ɕϊ�
     * @param[out] lpFcbname FCB
     * @param[in] cchFcbname FCB �o�b�t�@ �T�C�Y
     * @param[in] lpPath �p�X
     */
    public static void RealPath2FcbSub(int lpFcbname, int cchFcbname, int lpPath) {
        int c = 0;
        while (cchFcbname != 0) {
            c = lds8(lpPath++) & 0xff;
            if (c == 0) {
                break;
            }
            if (((c ^ 0x20) - 0xa1 & 0xff) < 0x3c) {
                if (lds8(lpPath) == 0) {
                    break;
                }
                if (Integer.compareUnsigned(cchFcbname, 2) < 0) {
                    break;
                }
                st8(lpFcbname, (byte) c);
                st8(lpFcbname + 1, lds8(lpPath++));
                lpFcbname += 2;
                cchFcbname -= 2;
            } else if ((c - 0x20 & 0xff) < 0x60) {
                if ((c - 'a' & 0xff) < 26) {
                    c = c - 0x20 & 0xff;
                }
                if ((ldu8(s_cDosCharacters + ((c >> 3) - (0x20 >> 3))) & 1 << (c & 7)) != 0) {
                    st8(lpFcbname++, (byte) c);
                    cchFcbname--;
                }
            } else if ((c - 0xa0 & 0xff) < 0x40) {
                st8(lpFcbname++, (byte) c);
                cchFcbname--;
            }
        }
    }

    /**
     * �p�X�� FCB �ɕϊ�
     * @param[out] lpFcbname FCB
     * @param[in] lpPath �p�X
     */
    public static void RealName2Fcb(int lpFcbname, int lpPath) {
        final int fp = enter(8192);
        int ext = 0;
        final int sjis = fp + 0;
        final int szFilename = fp + 4096;
        Libc.memset(lpFcbname, ' ', 11);
        ext = Dosio.file_getext(lpPath);
        Ucs2sjis.codecnv_utf8tosjis(sjis, 4096 / 1, ext, 0xffffffff);
        RealPath2FcbSub(lpFcbname + 8, 3, sjis);
        Milstr.milutf8_ncpy(szFilename, lpPath, 4096 / 1);
        Dosio.file_cutext(szFilename);
        Ucs2sjis.codecnv_utf8tosjis(sjis, 4096 / 1, szFilename, 0xffffffff);
        RealPath2FcbSub(lpFcbname, 8, sjis);
        leave(fp + 8192);
    }

    /**
     * FCB����DOS�\�����֕ϊ�
     */
    public static void Fcb2DosName(int lpDosName, int lpFcbname) {
        int p = 0;
        int i = 0;
        p = lpDosName;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0 && lds8(lpFcbname + i) != ' '; i++) {
            st8(p++, lds8(lpFcbname + i));
        }
        if (lds8(lpFcbname + 8) != ' ') {
            st8(p++, '.');
            for (i = 8; Integer.compareUnsigned(i, 11) < 0 && lds8(lpFcbname + i) != ' '; i++) {
                st8(p++, lds8(lpFcbname + i));
            }
        }
        st8(p, 0);
    }

    /**
     * FCB����OEMCHAR�ϊ�.
     */
    public static void Fcb2OemName(int lpOemName, int cchOemName, int lpFcbname) {
        final int fp = enter(16);
        final int szDosName = fp + 0;
        Fcb2DosName(szDosName, lpFcbname);
        Sjisucs2.codecnv_sjistoutf8(lpOemName, cchOemName, szDosName, 0xffffffff);
        leave(fp + 16);
    }

    /**
     * �z�X�g�̃t�@�C������Short File Name�݊��Ȃ�True
     */
    public static int IsExact83Name(int lpFilename, int lpFcbname) {
        final int fp = enter(64);
        final int szRoundTrip = fp + 0;
        Fcb2OemName(szRoundTrip, 64 / 1, lpFcbname);
        return leave(fp + 64, HostOemIcmp(szRoundTrip, lpFilename) == 0 ? 1 : 0);
    }

    /**
     * FCB ������v���邩?
     * @param[in] phdf �t�@�C�����
     * @param[in] lpMask �}�X�N
     * @param[in] nAttr �A�g���r���[�g �}�X�N
     * @retval TRUE ��v
     * @retval FALSE �s��v
     */
    public static int IsMatchFcb(int phdf, int lpMask, int nAttr) {
        int i = 0;
        if ((ld32(phdf + HDRVFILE.attr) & ~nAttr & 0x16) != 0) {
            return 1 == 0 ? 1 : 0;
        }
        if (lpMask != 0) {
            for (i = 0; Integer.compareUnsigned(i, 11) < 0; i++) {
                if (lds8(phdf + HDRVFILE.fcbname + i) != lds8(lpMask + i) && lds8(lpMask + i) != '?') {
                    return 1 == 0 ? 1 : 0;
                }
            }
        }
        return 1 == 1 ? 1 : 0;
    }

    public static int HashFcbName(int lpFcbname) {
        int h = 0;
        int i = 0;
        h = 0x811c9dc5;
        for (i = 0; Integer.compareUnsigned(i, 11) < 0; i++) {
            h ^= lds8(lpFcbname + i) & 0xff;
            h *= 16777619;
        }
        return h;
    }

    public static int SfnUsedInit(int pSet, int nNames) {
        int nCapacity = 0;
        if (pSet == 0) {
            return Common_h.FAILURE;
        }
        st32(pSet + SFNUSEDSET.pSlots, 0);
        st32(pSet + SFNUSEDSET.nMask, 0);
        nCapacity = 64;
        while (Integer.compareUnsigned(nCapacity, (nNames + 1) * 2) < 0) {
            if (Integer.compareUnsigned(nCapacity, 0x40000000) > 0) {
                return Common_h.FAILURE;
            }
            nCapacity <<= 1;
        }
        st32(pSet + SFNUSEDSET.pSlots, Libc.calloc(nCapacity, SFNUSEDSLOT.SIZEOF));
        if (ld32(pSet + SFNUSEDSET.pSlots) == 0) {
            return Common_h.FAILURE;
        }
        st32(pSet + SFNUSEDSET.nMask, nCapacity - 1);
        return Common_h.SUCCESS;
    }

    public static void SfnUsedDestroy(int pSet) {
        if (pSet != 0) {
            Libc.free(ld32(pSet + SFNUSEDSET.pSlots));
            st32(pSet + SFNUSEDSET.pSlots, 0);
            st32(pSet + SFNUSEDSET.nMask, 0);
        }
    }

    public static int IsFcbUsed(int pSet, int lpFcbname) {
        int nPos = 0;
        if (pSet == 0 || ld32(pSet + SFNUSEDSET.pSlots) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        nPos = HashFcbName(lpFcbname) & ld32(pSet + SFNUSEDSET.nMask);
        while (ldu8(ld32(pSet + SFNUSEDSET.pSlots) + nPos * SFNUSEDSLOT.SIZEOF + SFNUSEDSLOT.used) != 0) {
            if (Libc.memcmp(ld32(pSet + SFNUSEDSET.pSlots) + nPos * SFNUSEDSLOT.SIZEOF + SFNUSEDSLOT.fcbname, lpFcbname, 11) == 0) {
                return 1 == 1 ? 1 : 0;
            }
            nPos = nPos + 1 & ld32(pSet + SFNUSEDSET.nMask);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int AddUsedFcb(int pSet, int lpFcbname) {
        int nPos = 0;
        if (pSet == 0 || ld32(pSet + SFNUSEDSET.pSlots) == 0) {
            return Common_h.FAILURE;
        }
        nPos = HashFcbName(lpFcbname) & ld32(pSet + SFNUSEDSET.nMask);
        while (ldu8(ld32(pSet + SFNUSEDSET.pSlots) + nPos * SFNUSEDSLOT.SIZEOF + SFNUSEDSLOT.used) != 0) {
            if (Libc.memcmp(ld32(pSet + SFNUSEDSET.pSlots) + nPos * SFNUSEDSLOT.SIZEOF + SFNUSEDSLOT.fcbname, lpFcbname, 11) == 0) {
                return Common_h.SUCCESS;
            }
            nPos = nPos + 1 & ld32(pSet + SFNUSEDSET.nMask);
        }
        Libc.memcpy(ld32(pSet + SFNUSEDSET.pSlots) + nPos * SFNUSEDSLOT.SIZEOF + SFNUSEDSLOT.fcbname, lpFcbname, 11);
        st8(ld32(pSet + SFNUSEDSET.pSlots) + nPos * SFNUSEDSLOT.SIZEOF + SFNUSEDSLOT.used, 1 == 1 ? 1 : 0);
        return Common_h.SUCCESS;
    }

    public static int IsSjisLeadByte(int c) {
        return ((c ^ 0x20) - 0xa1 & 0xff) < 0x3c ? 1 : 0;
    }

    public static int DecimalDigits(int nValue) {
        int nDigits = 0;
        nDigits = 1;
        while (Integer.compareUnsigned(nValue, 10) >= 0) {
            nValue = Integer.divideUnsigned(nValue, 10);
            nDigits++;
        }
        return nDigits;
    }

    public static void UIntToDecimal(int lpBuffer, int nValue, int nDigits) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, nDigits) < 0; i++) {
            st8(lpBuffer + (nDigits - i - 1), '0' + Integer.remainderUnsigned(nValue, 10));
            nValue = Integer.divideUnsigned(nValue, 10);
        }
        st8(lpBuffer + nDigits, 0);
    }

    /**
     * DOS�݊����̃x�[�X�ɂȂ镔�����擾�@SJIS���l��
     */
    public static int CopyStemPrefix(int lpDst, int nLimit, int lpLegacy) {
        int src = 0;
        int dst = 0;
        src = 0;
        dst = 0;
        while (Integer.compareUnsigned(src, 8) < 0 && lds8(lpLegacy + src) != ' ' && Integer.compareUnsigned(dst, nLimit) < 0) {
            int nCharSize = 0;
            nCharSize = 1;
            if (IsSjisLeadByte(lds8(lpLegacy + src) & 0xff) != 0 && Integer.compareUnsigned(src + 1, 8) < 0 && lds8(lpLegacy + (src + 1)) != ' ') {
                nCharSize = 2;
            }
            if (Integer.compareUnsigned(dst + nCharSize, nLimit) > 0) {
                break;
            }
            Libc.memcpy(lpDst + dst, lpLegacy + src, nCharSize);
            src += nCharSize;
            dst += nCharSize;
        }
        return dst;
    }

    /**
     * �`���_�ԍ��ŕی삵��SFN�𐶐�����
     */
    public static int MakeTildeFcb(int lpFcbname, int lpFilename, int used, int nStart, int pnUsed) {
        final int fp = enter(32);
        final int legacy = fp + 0;
        final int digits = fp + 12;
        int nNumber = 0;
        RealName2Fcb(legacy, lpFilename);
        if (nStart == 0) {
            nStart = 1;
        }
        for (nNumber = nStart; Integer.compareUnsigned(nNumber, 9999999) <= 0; nNumber++) {
            int nDigits = 0;
            int nPrefixLimit = 0;
            int nPos = 0;
            nDigits = DecimalDigits(nNumber);
            if (Integer.compareUnsigned(nDigits, 8) >= 0) {
                break;
            }
            nPrefixLimit = 8 - nDigits - 1;
            Libc.memset(lpFcbname, ' ', 11);
            nPos = CopyStemPrefix(lpFcbname, nPrefixLimit, legacy);
            if (nPos == 0) {
                // 1�������L���łȂ��Ƃ��͓K����"FILE"�Ƃ���
                int nFallback = 0;
                nFallback = Integer.compareUnsigned(nPrefixLimit, 5 - 1) < 0 ? nPrefixLimit : 5 - 1;
                Libc.memcpy(lpFcbname, MakeTildeFcb_s_fallback, nFallback);
                nPos = nFallback;
            }
            st8(lpFcbname + nPos++, '~');
            UIntToDecimal(digits, nNumber, nDigits);
            Libc.memcpy(lpFcbname + nPos, digits, nDigits);
            Libc.memcpy(lpFcbname + 8, legacy + 8, 3);
            if (IsFcbUsed(used, lpFcbname) == 0) {
                if (pnUsed != 0) {
                    st32(pnUsed, nNumber);
                }
                return leave(fp + 32, 1 == 1 ? 1 : 0);
            }
        }
        return leave(fp + 32, 1 == 0 ? 1 : 0);
    }

    public static int CompareRawByName(int vp1, int vp2) {
        int p1 = 0;
        int p2 = 0;
        int r = 0;
        p1 = vp1;
        p2 = vp2;
        r = HostOemIcmp(p1 + HDRVSFNENTRY.szFilename, p2 + HDRVSFNENTRY.szFilename);
        if (r == 0) {
            r = HostOemCmp(p1 + HDRVSFNENTRY.szFilename, p2 + HDRVSFNENTRY.szFilename);
        }
        if (r == 0) {
            if (Integer.compareUnsigned(ld32(p1 + HDRVSFNENTRY.nOrder), ld32(p2 + HDRVSFNENTRY.nOrder)) < 0) {
                r = -1;
            } else if (Integer.compareUnsigned(ld32(p1 + HDRVSFNENTRY.nOrder), ld32(p2 + HDRVSFNENTRY.nOrder)) > 0) {
                r = 1;
            }
        }
        return r;
    }

    public static int CompareRawByOrder(int vp1, int vp2) {
        int p1 = 0;
        int p2 = 0;
        p1 = vp1;
        p2 = vp2;
        if (Integer.compareUnsigned(ld32(p1 + HDRVSFNENTRY.nOrder), ld32(p2 + HDRVSFNENTRY.nOrder)) < 0) {
            return -1;
        }
        if (Integer.compareUnsigned(ld32(p1 + HDRVSFNENTRY.nOrder), ld32(p2 + HDRVSFNENTRY.nOrder)) > 0) {
            return 1;
        }
        return 0;
    }

    public static int AddFileToList(int ret, int phdf, int lpFilename, int lpMask, int nAttr, int bVisible) {
        int hdd = 0;
        if (bVisible != 0 && IsMatchFcb(phdf, lpMask, nAttr) != 0) {
            hdd = Lstarray.listarray_append(ret, 0);
            if (hdd == 0) {
                return Common_h.FAILURE;
            }
            copy(hdd + _HDRVLST.file, phdf, HDRVFILE.SIZEOF);
            Milstr.milutf8_ncpy(hdd + _HDRVLST.szFilename, lpFilename, 4096 / 1);
        }
        return Common_h.SUCCESS;
    }

    public static int IsUsableMappedFcb(int lpFcbname, int used) {
        final int fp = enter(48);
        final int szName = fp + 0;
        final int roundTrip = fp + 32;
        if (lpFcbname == 0 || lds8(lpFcbname) == ' ') {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        Fcb2OemName(szName, 32 / 1, lpFcbname);
        RealName2Fcb(roundTrip, szName);
        if (Libc.memcmp(roundTrip, lpFcbname, 11) != 0) {
            return leave(fp + 48, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 48, IsFcbUsed(used, lpFcbname) == 0 ? 1 : 0);
    }

    public static int AppendUsedName(int used, int pEntry, int lpFcbname) {
        if (AddUsedFcb(used, lpFcbname) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        Libc.memcpy(pEntry + HDRVSFNENTRY.file + HDRVFILE.fcbname, lpFcbname, 11);
        st8(pEntry + HDRVSFNENTRY.bAssigned, 1 == 1 ? 1 : 0);
        return Common_h.SUCCESS;
    }

    public static int GatherRawEntries(int lpPath, int ppEntries, int pnEntries, int pnCapacity) {
        final int fp = enter(16560);
        int flh = 0;
        final int fli = fp + 0;
        flh = Dosio.file_list1st(lpPath, fli);
        if (flh == 0) {
            leave(fp + 16560);
            return Common_h.SUCCESS;
        }
        do {
            int p = 0;
            int pNew = 0;
            int nCapacity = 0;
            final int szEntryPath = fp + 4180;
            final int freshInfo = fp + 8276;
            int pInfo = 0;
            // .��..�͖���
            if (HostOemCmp(fli + FLINFO.path, s_0) == 0 || HostOemCmp(fli + FLINFO.path, s_1) == 0) {
                continue;
            }
            // Reject symbolic links/reparse points through the dosio abstraction.
            // This keeps hostdrvs.c independent of Windows FILE_ATTRIBUTE_* values.
            Milstr.milutf8_ncpy(szEntryPath, lpPath, 4096 / 1);
            Dosio.file_setseparator(szEntryPath, 4096 / 1);
            Dosio.file_catname(szEntryPath, fli + FLINFO.path, 4096 / 1);
            if (Dosio.file_infoislink(fli, szEntryPath) != 0) {
                continue;
            }
            // Some portable directory iterators cannot cheaply return full metadata.
            // Refresh only when fields used by HOSTDRV are missing; Windows/X11
            // normally take the zero-extra-call path.
            pInfo = fli;
            if ((ld32(fli + FLINFO.caps) & (Dosio_h.FLICAPS_SIZE | Dosio_h.FLICAPS_ATTR | Dosio_h.FLICAPS_DATE | Dosio_h.FLICAPS_TIME)) != (Dosio_h.FLICAPS_SIZE | Dosio_h.FLICAPS_ATTR | Dosio_h.FLICAPS_DATE | Dosio_h.FLICAPS_TIME)) {
                if (Dosio.file_getinfo(szEntryPath, freshInfo) == Common_h.SUCCESS) {
                    pInfo = freshInfo;
                }
            }
            // SFN�}�b�v�i�[�̈悪����Ȃ���Ίg��
            if (Integer.compareUnsigned(ld32(pnEntries), ld32(pnCapacity)) >= 0) {
                nCapacity = ld32(pnCapacity) == 0 ? 64 : ld32(pnCapacity) * 2;
                pNew = Libc.realloc(ld32(ppEntries), nCapacity * HDRVSFNENTRY.SIZEOF);
                if (pNew == 0) {
                    Dosio.file_listclose(flh);
                    leave(fp + 16560);
                    return Common_h.FAILURE;
                }
                st32(ppEntries, pNew);
                st32(pnCapacity, nCapacity);
            }
            // SFN�o�^
            p = ld32(ppEntries) + ld32(pnEntries) * HDRVSFNENTRY.SIZEOF;
            Libc.memset(p, 0, HDRVSFNENTRY.SIZEOF);
            st32(p + HDRVSFNENTRY.file + HDRVFILE.caps, ld32(pInfo + FLINFO.caps));
            st32(p + HDRVSFNENTRY.file + HDRVFILE.size, ld32(pInfo + FLINFO.size));
            st32(p + HDRVSFNENTRY.file + HDRVFILE.attr, ld32(pInfo + FLINFO.attr));
            copy(p + HDRVSFNENTRY.file + HDRVFILE.date, pInfo + FLINFO.date, DOSDATE.SIZEOF);
            copy(p + HDRVSFNENTRY.file + HDRVFILE.time, pInfo + FLINFO.time, DOSTIME.SIZEOF);
            Milstr.milutf8_ncpy(p + HDRVSFNENTRY.szFilename, fli + FLINFO.path, 4096 / 1);
            Milstr.milutf8_ncpy(p + HDRVSFNENTRY.szShortFilename, fli + FLINFO.shortpath, 64 / 1);
            // Preserve the pre-optimization host-SFN behavior.  Some filesystems may
            // leave cAlternateFileName empty while GetShortPathName still supplies a
            // usable host alias.  This fallback costs one query for those entries but
            // avoids changing which real file an existing host SFN denotes.
            if (lds8(p + HDRVSFNENTRY.szShortFilename) == 0) {
                final int szFullPath = fp + 12456;
                Milstr.milutf8_ncpy(szFullPath, lpPath, 4096 / 1);
                Dosio.file_setseparator(szFullPath, 4096 / 1);
                Dosio.file_catname(szFullPath, fli + FLINFO.path, 4096 / 1);
                Dosio.file_getshortname(szFullPath, p + HDRVSFNENTRY.szShortFilename, 64 / 1);
            }
            st32(p + HDRVSFNENTRY.nOrder, ld32(pnEntries));
            st32(pnEntries, ld32(pnEntries) + 1);
        } while (Dosio.file_listnext(flh, fli) == Common_h.SUCCESS);
        Dosio.file_listclose(flh);
        leave(fp + 16560);
        return Common_h.SUCCESS;
    }

    public static int AssignHostAndExactNames(int pEntries, int nEntries, int used) {
        final int fp = enter(16);
        int i = 0;
        final int candidate = fp + 0;
        // Host OS aliases are authoritative when the file system supplies one.
        for (i = 0; Integer.compareUnsigned(i, nEntries) < 0; i++) {
            int p = 0;
            p = pEntries + i * HDRVSFNENTRY.SIZEOF;
            if (lds8(p + HDRVSFNENTRY.szShortFilename) != 0) {
                RealName2Fcb(candidate, p + HDRVSFNENTRY.szShortFilename);
                if (IsExact83Name(p + HDRVSFNENTRY.szShortFilename, candidate) != 0 && IsUsableMappedFcb(candidate, used) != 0) {
                    if (AppendUsedName(used, p, candidate) != Common_h.SUCCESS) {
                        leave(fp + 16);
                        return Common_h.FAILURE;
                    }
                }
            }
        }
        // Preserve real names that already are valid, unique 8.3 names.
        for (i = 0; Integer.compareUnsigned(i, nEntries) < 0; i++) {
            int p = 0;
            p = pEntries + i * HDRVSFNENTRY.SIZEOF;
            if (ldu8(p + HDRVSFNENTRY.bAssigned) == 0) {
                RealName2Fcb(candidate, p + HDRVSFNENTRY.szFilename);
                if (IsExact83Name(p + HDRVSFNENTRY.szFilename, candidate) != 0 && IsUsableMappedFcb(candidate, used) != 0) {
                    if (AppendUsedName(used, p, candidate) != Common_h.SUCCESS) {
                        leave(fp + 16);
                        return Common_h.FAILURE;
                    }
                }
            }
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int AssignGeneratedNames(int pEntries, int nEntries, int used) {
        final int fp = enter(48);
        int i = 0;
        final int candidate = fp + 0;
        final int legacy = fp + 12;
        final int lastLegacy = fp + 24;
        int bHaveLast = 0;
        int nNext = 0;
        bHaveLast = 1 == 0 ? 1 : 0;
        nNext = 1;
        for (i = 0; Integer.compareUnsigned(i, nEntries) < 0; i++) {
            int p = 0;
            final int nUsed_p = fp + 36;
            p = pEntries + i * HDRVSFNENTRY.SIZEOF;
            if (ldu8(p + HDRVSFNENTRY.bAssigned) != 0) {
                continue;
            }
            RealName2Fcb(legacy, p + HDRVSFNENTRY.szFilename);
            if (bHaveLast == 0 || Libc.memcmp(lastLegacy, legacy, 11) != 0) {
                nNext = 1;
            }
            st32(nUsed_p, 0);
            if (MakeTildeFcb(candidate, p + HDRVSFNENTRY.szFilename, used, nNext, nUsed_p) == 0) {
                leave(fp + 48);
                return Common_h.FAILURE;
            }
            if (AppendUsedName(used, p, candidate) != Common_h.SUCCESS) {
                leave(fp + 48);
                return Common_h.FAILURE;
            }
            Libc.memcpy(lastLegacy, legacy, 11);
            bHaveLast = 1 == 1 ? 1 : 0;
            nNext = ld32(nUsed_p) + 1;
        }
        leave(fp + 48);
        return Common_h.SUCCESS;
    }

    public static int AssignLegacyNames(int pEntries, int nEntries, int used) {
        final int fp = enter(16);
        int i = 0;
        final int candidate = fp + 0;
        for (i = 0; Integer.compareUnsigned(i, nEntries) < 0; i++) {
            int p = 0;
            p = pEntries + i * HDRVSFNENTRY.SIZEOF;
            RealName2Fcb(candidate, p + HDRVSFNENTRY.szFilename);
            if (lds8(candidate) == ' ' || IsFcbUsed(used, candidate) != 0) {
                continue;
            }
            if (AppendUsedName(used, p, candidate) != Common_h.SUCCESS) {
                leave(fp + 16);
                return Common_h.FAILURE;
            }
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    /**
     *  <summary>
     *  �Z���t�@�C�����̃}�b�v�����
     *  s_nShortNameMode��HOSTDRV_SHORTNAME_LEGACY�̏ꍇ�A��np2�݊��̒P���؂�̂ďd�������ł̐���
     *  s_nShortNameMode��HOSTDRV_SHORTNAME_TILDE�̏ꍇ�AWindows�W���̃`���_�ԍ������ł̐���
     *  </summary>
     *  <param name="lpPath">SFN�}�b�v�����p�X</param>
     *  <param name="ppEntries">SFN�}�b�v</param>
     *  <param name="pnEntries">SFN�}�b�v�G���g����</param>
     *  <returns></returns>
     */
    public static int BuildShortNameMap(int lpPath, int ppEntries, int pnEntries) {
        final int fp = enter(32);
        final int entries_p = fp + 0;
        final int nEntries_p = fp + 4;
        final int nCapacity_p = fp + 8;
        final int used = fp + 12;
        int r = 0;
        // �p�X��NULL�͕s��
        if (lpPath == 0 || ppEntries == 0 || pnEntries == 0) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        st32(ppEntries, 0);
        st32(pnEntries, 0);
        st32(entries_p, 0);
        st32(nEntries_p, 0);
        st32(nCapacity_p, 0);
        if (GatherRawEntries(lpPath, entries_p, nEntries_p, nCapacity_p) != Common_h.SUCCESS) {
            Libc.free(ld32(entries_p));
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (ld32(nEntries_p) == 0) {
            Libc.free(ld32(entries_p));
            leave(fp + 32);
            return Common_h.SUCCESS;
        }
        Libc.memset(used, 0, SFNUSEDSET.SIZEOF);
        if (SfnUsedInit(used, ld32(nEntries_p) + 2) != Common_h.SUCCESS) {
            Libc.free(ld32(entries_p));
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (AddUsedFcb(used, s_self) != Common_h.SUCCESS || AddUsedFcb(used, s_parent) != Common_h.SUCCESS) {
            SfnUsedDestroy(used);
            Libc.free(ld32(entries_p));
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (s_nShortNameMode == Hostdrv_h.HOSTDRV_SHORTNAME_LEGACY) {
            r = AssignLegacyNames(ld32(entries_p), ld32(nEntries_p), used);
        } else {
            Libc.qsort(ld32(entries_p), ld32(nEntries_p), HDRVSFNENTRY.SIZEOF, fp_CompareRawByName);
            r = AssignHostAndExactNames(ld32(entries_p), ld32(nEntries_p), used);
            if (r == Common_h.SUCCESS) {
                r = AssignGeneratedNames(ld32(entries_p), ld32(nEntries_p), used);
            }
        }
        SfnUsedDestroy(used);
        if (r != Common_h.SUCCESS) {
            Libc.free(ld32(entries_p));
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        Libc.qsort(ld32(entries_p), ld32(nEntries_p), HDRVSFNENTRY.SIZEOF, fp_CompareRawByOrder);
        st32(ppEntries, ld32(entries_p));
        st32(pnEntries, ld32(nEntries_p));
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    public static int FindSfnCacheSlot(int lpPath) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ldu8(s_sfnCache + i * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.valid) != 0 && HostOemCmp(s_sfnCache + i * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.szPath, lpPath) == 0) {
                return i;
            }
        }
        return 0xffffffff;
    }

    public static int SelectSfnCacheVictim() {
        int i = 0;
        int nVictim = 0;
        int nOldest = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ldu8(s_sfnCache + i * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.valid) == 0) {
                return i;
            }
        }
        nVictim = 0;
        nOldest = ld32(s_sfnCache + HDRVSFNCACHE.age);
        for (i = 1; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (Integer.compareUnsigned(ld32(s_sfnCache + i * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.age), nOldest) < 0) {
                nOldest = ld32(s_sfnCache + i * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.age);
                nVictim = i;
            }
        }
        return nVictim;
    }

    public static int StartSfnNameChangeMonitor(int lpPath) {
        return 0;
    }

    public static int SfnCacheSlotNamespaceStable(int nSlot) {
        if (Integer.compareUnsigned(nSlot, 8) >= 0 || ldu8(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.valid) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        // No monitor means "unknown", not "changed".  Cross-platform builds and
        // filesystems without notification support are allowed to keep using the
        // cache; HOSTDRV-originated mutations still invalidate it explicitly.
        if (SfnNameMonitorValid(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange)) == 0) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static void StoreSfnCacheOwned(int lpPath, int pEntries, int nEntries, int pNameChange) {
        int nSlot = 0;
        nSlot = FindSfnCacheSlot(lpPath);
        if (nSlot == 0xffffffff) {
            nSlot = SelectSfnCacheVictim();
        }
        ClearSfnCacheSlot(nSlot);
        st8(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.valid, 1 == 1 ? 1 : 0);
        st32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.age, ++s_sfnCacheAge);
        Milstr.milutf8_ncpy(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.szPath, lpPath, 4096 / 1);
        st32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pEntries, pEntries);
        st32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.nEntries, nEntries);
        st32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange, pNameChange);
    }

    public static void StoreSfnCacheCopy(int lpPath, int pEntries, int nEntries, int pNameChange) {
        int pCopy = 0;
        pCopy = 0;
        if (nEntries != 0) {
            pCopy = Libc.malloc(nEntries * HDRVSFNENTRY.SIZEOF);
            if (pCopy == 0) {
                SfnNameMonitorClose(pNameChange);
                return;
            }
            Libc.memcpy(pCopy, pEntries, nEntries * HDRVSFNENTRY.SIZEOF);
        }
        StoreSfnCacheOwned(lpPath, pCopy, nEntries, pNameChange);
    }

    /**
     * On Windows, arm a directory-name notification before building the map so a
     * rename/create/delete during the build can be detected.  On other platforms,
     * or when the Windows filesystem cannot provide a monitor, build normally and
     * keep an unmonitored cache entry.  The latter deliberately trades some stale
     * namespace safety for cross-platform performance, as requested.
     */
    public static int BuildShortNameMapForCache(int lpPath, int ppEntries, int pnEntries, int ppNameChange) {
        if (ppNameChange != 0) {
            st32(ppNameChange, 0);
        }
        // Monitoring may be unavailable (network/legacy filesystem etc.).
        // Keep the freshly built map and cache it unmonitored.
        // A monitor was available but observed repeated namespace changes.
        // Do not silently downgrade to an unmonitored mapping on this request.
        // Backends without monitoring intentionally use a normal cached map.
        return BuildShortNameMap(lpPath, ppEntries, pnEntries);
    }

    public static int GetCachedShortNameMap(int lpPath, int ppEntries, int pnEntries, int bRequireStableNamespace) {
        final int fp = enter(16);
        int nSlot = 0;
        final int pEntries_p = fp + 0;
        final int nEntries_p = fp + 4;
        final int pNameChange_p = fp + 8;
        nSlot = FindSfnCacheSlot(lpPath);
        if (nSlot != 0xffffffff) {
            // If a monitor exists, a signalled handle makes the whole SFN assignment
            // stale.  Without a monitor, accept the cached namespace until explicit
            // HOSTDRV invalidation or an access failure discards it.
            if (SfnNameMonitorValid(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange)) != 0 && SfnCacheSlotNamespaceStable(nSlot) == 0) {
                ClearSfnCacheSlot(nSlot);
                nSlot = 0xffffffff;
            } else {
                st32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.age, ++s_sfnCacheAge);
                st32(ppEntries, ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pEntries));
                st32(pnEntries, ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.nEntries));
                leave(fp + 16);
                return Common_h.SUCCESS;
            }
        }
        st32(pEntries_p, 0);
        st32(nEntries_p, 0);
        st32(pNameChange_p, 0);
        if (BuildShortNameMapForCache(lpPath, pEntries_p, nEntries_p, pNameChange_p) != Common_h.SUCCESS) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        StoreSfnCacheOwned(lpPath, ld32(pEntries_p), ld32(nEntries_p), ld32(pNameChange_p));
        nSlot = FindSfnCacheSlot(lpPath);
        if (nSlot == 0xffffffff) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        st32(ppEntries, ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pEntries));
        st32(pnEntries, ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.nEntries));
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int hostdrvs_getshortnamemap(int lpPath, int ppEntries, int pnEntries) {
        final int fp = enter(16);
        int r = 0;
        final int pNameChange_p = fp + 0;
        st32(pNameChange_p, 0);
        r = BuildShortNameMapForCache(lpPath, ppEntries, pnEntries, pNameChange_p);
        if (r == Common_h.SUCCESS) {
            StoreSfnCacheCopy(lpPath, ld32(ppEntries), ld32(pnEntries), ld32(pNameChange_p));
        } else {
            SfnNameMonitorClose(ld32(pNameChange_p));
        }
        leave(fp + 16);
        return r;
    }

    public static void hostdrvs_freeshortnamemap(int pEntries) {
        Libc.free(pEntries);
    }

    public static int hostdrvs_lookupshortname(int pEntries, int nEntries, int lpFilename, int lpShortName, int cchShortName) {
        int i = 0;
        if (lpFilename == 0 || lpShortName == 0 || cchShortName == 0) {
            return 1 == 0 ? 1 : 0;
        }
        for (i = 0; Integer.compareUnsigned(i, nEntries) < 0; i++) {
            if (ldu8(pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.bAssigned) != 0 && HostOemIcmp(pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.szFilename, lpFilename) == 0) {
                Fcb2OemName(lpShortName, cchShortName, pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.file + HDRVFILE.fcbname);
                return 1 == 1 ? 1 : 0;
            }
        }
        st8(lpShortName, 0);
        return 1 == 0 ? 1 : 0;
    }

    public static int hostdrvs_lookuplongname(int pEntries, int nEntries, int lpShortName, int lpFilename, int cchFilename, int lpAttr) {
        final int fp = enter(16);
        int i = 0;
        final int szCandidate = fp + 0;
        if (lpShortName == 0 || lpFilename == 0 || cchFilename == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        for (i = 0; Integer.compareUnsigned(i, nEntries) < 0; i++) {
            if (ldu8(pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.bAssigned) == 0) {
                continue;
            }
            Fcb2OemName(szCandidate, 16 / 1, pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.file + HDRVFILE.fcbname);
            if (HostOemIcmp(szCandidate, lpShortName) == 0) {
                Milstr.milutf8_ncpy(lpFilename, pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.szFilename, cchFilename);
                if (lpAttr != 0) {
                    st32(lpAttr, ld32(pEntries + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.file + HDRVFILE.attr));
                }
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
        }
        st8(lpFilename, 0);
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    /**
     * Cached lookup helpers.  The cache owns the map; callers receive only the
     * translated name, so eviction/invalidation cannot leave dangling pointers.
     */
    public static int hostdrvs_lookupshortnamecached(int lpPath, int lpFilename, int lpShortName, int cchShortName) {
        final int fp = enter(16);
        final int pEntries_p = fp + 0;
        final int nEntries_p = fp + 4;
        if (lpPath == 0 || lpFilename == 0 || lpShortName == 0 || cchShortName == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        st32(pEntries_p, 0);
        st32(nEntries_p, 0);
        if (GetCachedShortNameMap(lpPath, pEntries_p, nEntries_p, 1 == 0 ? 1 : 0) != Common_h.SUCCESS) {
            st8(lpShortName, 0);
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, hostdrvs_lookupshortname(ld32(pEntries_p), ld32(nEntries_p), lpFilename, lpShortName, cchShortName));
    }

    public static int hostdrvs_lookuplongnamecached(int lpPath, int lpShortName, int lpFilename, int cchFilename, int lpAttr) {
        final int fp = enter(16);
        final int pEntries_p = fp + 0;
        final int nEntries_p = fp + 4;
        int nSlot = 0;
        int bFound = 0;
        if (lpPath == 0 || lpShortName == 0 || lpFilename == 0 || cchFilename == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        st32(pEntries_p, 0);
        st32(nEntries_p, 0);
        if (GetCachedShortNameMap(lpPath, pEntries_p, nEntries_p, 1 == 1 ? 1 : 0) != Common_h.SUCCESS) {
            st8(lpFilename, 0);
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        bFound = hostdrvs_lookuplongname(ld32(pEntries_p), ld32(nEntries_p), lpShortName, lpFilename, cchFilename, lpAttr);
        // A monitored namespace change must never cause one request to be retried
        // against a different SFN assignment.  Discard this request and let the
        // next request rebuild from the new directory state.
        nSlot = FindSfnCacheSlot(lpPath);
        if (nSlot != 0xffffffff && SfnNameMonitorValid(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange)) != 0 && SfnCacheSlotNamespaceStable(nSlot) == 0) {
            ClearSfnCacheSlot(nSlot);
            st8(lpFilename, 0);
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        leave(fp + 16);
        return bFound;
    }

    /**
     *  <summary>
     *  �^����ꂽ�p�X��HOSTDRV���[�g��
     *  </summary>
     */
    public static int HostPathIsRoot(int lpPath) {
        final int fp = enter(4096);
        final int root = fp + 0;
        if (lpPath == 0) {
            return leave(fp + 4096, 1 == 0 ? 1 : 0);
        }
        GetHostRootPath(root, 4096 / 1);
        return leave(fp + 4096, HostOemCmp(lpPath, root) == 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    /**
     *  <summary>
     *  �e�f�B���N�g���ֈړ�����BHOSTDRV���[�g����ɂ͂����Ȃ��悤�ɂ���
     *  </summary>
     */
    public static int HostPathGoParent(int lpPath, int cchPath) {
        final int fp = enter(4096);
        final int root = fp + 0;
        int rootLen = 0;
        int pathLen = 0;
        if (lpPath == 0 || cchPath == 0) {
            leave(fp + 4096);
            return Common_h.FAILURE;
        }
        GetHostRootPath(root, 4096 / 1);
        if (HostOemCmp(lpPath, root) == 0) {
            leave(fp + 4096);
            return Common_h.FAILURE;
        }
        Dosio.file_cutseparator(lpPath);
        Dosio.file_cutname(lpPath);
        Dosio.file_cutseparator(lpPath);
        rootLen = HostOemLen(root);
        pathLen = HostOemLen(lpPath);
        if (Integer.compareUnsigned(pathLen, rootLen) < 0 || HostOemNcmp(lpPath, root, rootLen) != 0 || Integer.compareUnsigned(pathLen, rootLen) > 0 && !(rootLen != 0 && (lds8(root + (rootLen - 1)) == '\\' || lds8(root + (rootLen - 1)) == '/')) && lds8(lpPath + rootLen) != '\\' && lds8(lpPath + rootLen) != '/') {
            Milstr.milutf8_ncpy(lpPath, root, cchPath);
        }
        leave(fp + 4096);
        return Common_h.SUCCESS;
    }

    /**
     *  <summary>
     *  �t�@�C���ꗗ���擾
     *  </summary>
     */
    public static int GetPathListCommon(int phdp, int lpMask, int nAttr) {
        final int fp = enter(48);
        int ret = 0;
        final int entries_p = fp + 0;
        final int nEntries_p = fp + 4;
        int i = 0;
        final int special = fp + 8;
        int isRoot = 0;
        L1: {
            ret = Lstarray.listarray_new(_HDRVLST.SIZEOF, 64);
            st32(entries_p, 0);
            st32(nEntries_p, 0);
            if (ret == 0) {
                leave(fp + 48);
                return 0;
            }
            isRoot = HostPathIsRoot(phdp + HDRVPATH.szPath);
            if ((ld32(phdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) != 0) {
                copy(special, phdp + HDRVPATH.file, HDRVFILE.SIZEOF);
                Libc.memcpy(special + HDRVFILE.fcbname, s_self, 11);
                if (AddFileToList(ret, special, s_0, lpMask, nAttr, isRoot == 0 ? 1 : 0) != Common_h.SUCCESS) {
                    break L1;
                }
                copy(special, phdp + HDRVPATH.file, HDRVFILE.SIZEOF);
                Libc.memcpy(special + HDRVFILE.fcbname, s_parent, 11);
                if (AddFileToList(ret, special, s_1, lpMask, nAttr, isRoot == 0 ? 1 : 0) != Common_h.SUCCESS) {
                    break L1;
                }
            }
            if (hostdrvs_getshortnamemap(phdp + HDRVPATH.szPath, entries_p, nEntries_p) != Common_h.SUCCESS) {
                break L1;
            }
            for (i = 0; Integer.compareUnsigned(i, ld32(nEntries_p)) < 0; i++) {
                int p = 0;
                int hdd = 0;
                p = ld32(entries_p) + i * HDRVSFNENTRY.SIZEOF;
                if (ldu8(p + HDRVSFNENTRY.bAssigned) == 0 || IsMatchFcb(p + HDRVSFNENTRY.file, lpMask, nAttr) == 0) {
                    continue;
                }
                hdd = Lstarray.listarray_append(ret, 0);
                if (hdd == 0) {
                    break L1;
                }
                copy(hdd + _HDRVLST.file, p + HDRVSFNENTRY.file, HDRVFILE.SIZEOF);
                Milstr.milutf8_ncpy(hdd + _HDRVLST.szFilename, p + HDRVSFNENTRY.szFilename, 4096 / 1);
            }
            hostdrvs_freeshortnamemap(ld32(entries_p));
            if (Lstarray.listarray_getitems(ret) == 0) {
                Lstarray.listarray_destroy(ret);
                ret = 0;
            }
            leave(fp + 48);
            return ret;
        }
        hostdrvs_freeshortnamemap(ld32(entries_p));
        Lstarray.listarray_destroy(ret);
        leave(fp + 48);
        return 0;
    }

    /**
     * �t�@�C���ꗗ���擾
     * @param[in] phdp �p�X
     * @param[in] lpMask �}�X�N
     * @param[in] nAttr �A�g���r���[�g
     * @return �t�@�C���ꗗ
     */
    public static int hostdrvs_getpathlist(int phdp, int lpMask, int nAttr) {
        return GetPathListCommon(phdp, lpMask, nAttr);
    }

    /**
     * DOS ���� FCB �ɕϊ�
     * @param[out] lpFcbname FCB
     * @param[in] cchFcbname FCB �o�b�t�@ �T�C�Y
     * @param[in] lpDosPath DOS �p�X
     * @return ���� DOS �p�X
     */
    public static int DosPath2FcbSub(int lpFcbname, int cchFcbname, int lpDosPath) {
        int c = 0;
        while (cchFcbname != 0) {
            c = lds8(lpDosPath);
            if (c == 0 || c == '.' || c == '\\') {
                break;
            }
            if (((c ^ 0x20) - 0xa1 & 0xff) < 0x3c) {
                if (lds8(lpDosPath + 1) == 0) {
                    break;
                }
                if (Integer.compareUnsigned(cchFcbname, 2) < 0) {
                    break;
                }
                lpDosPath++;
                st8(lpFcbname, c);
                st8(lpFcbname + 1, lds8(lpDosPath));
                lpFcbname += 2;
                cchFcbname -= 2;
            } else {
                st8(lpFcbname++, c);
                cchFcbname--;
            }
            lpDosPath++;
        }
        return lpDosPath;
    }

    /**
     * DOS ���� FCB �ɕϊ�
     * @param[out] lpFcbname FCB
     * @param[in] lpDosPath DOS �p�X
     * @return ���� DOS �p�X
     */
    public static int DosPath2Fcb(int lpFcbname, int lpDosPath) {
        Libc.memset(lpFcbname, ' ', 11);
        lpDosPath = DosPath2FcbSub(lpFcbname, 8, lpDosPath);
        if (lds8(lpDosPath) == '.') {
            lpDosPath = DosPath2FcbSub(lpFcbname + 8, 3, lpDosPath + 1);
        }
        return lpDosPath;
    }

    /**
     * �p�X����
     * �ꗗ�����Ɠ����Z�����蓖�ď������o�R���邽�߁AFindFirst�Ō������Z����
     * open/delete/rename/chdir�ł��K���������t�@�C���։��������B
     */
    public static void FillFileInfo(int pFile, int pInfo, int lpFcbname) {
        Libc.memcpy(pFile + HDRVFILE.fcbname, lpFcbname, 11);
        st32(pFile + HDRVFILE.caps, ld32(pInfo + FLINFO.caps));
        st32(pFile + HDRVFILE.size, ld32(pInfo + FLINFO.size));
        st32(pFile + HDRVFILE.attr, ld32(pInfo + FLINFO.attr));
        copy(pFile + HDRVFILE.date, pInfo + FLINFO.date, DOSDATE.SIZEOF);
        copy(pFile + HDRVFILE.time, pInfo + FLINFO.time, DOSTIME.SIZEOF);
    }

    public static int TryDirect83Path(int phdp, int lpFcbname) {
        final int fp = enter(8352);
        final int szDosName = fp + 0;
        final int szPath = fp + 64;
        final int fli = fp + 4160;
        final int candidate = fp + 8340;
        int bMatch = 0;
        Fcb2OemName(szDosName, 64 / 1, lpFcbname);
        if (lds8(szDosName) == 0) {
            leave(fp + 8352);
            return Common_h.FAILURE;
        }
        Milstr.milutf8_ncpy(szPath, phdp + HDRVPATH.szPath, 4096 / 1);
        Dosio.file_setseparator(szPath, 4096 / 1);
        Dosio.file_catname(szPath, szDosName, 4096 / 1);
        if (Dosio.file_getinfo(szPath, fli) != Common_h.SUCCESS) {
            leave(fp + 8352);
            return Common_h.FAILURE;
        }
        if (Dosio.file_islink(szPath) != 0) {
            leave(fp + 8352);
            return Common_h.FAILURE;
        }
        bMatch = 1 == 0 ? 1 : 0;
        if (lds8(fli + FLINFO.shortpath) != 0) {
            RealName2Fcb(candidate, fli + FLINFO.shortpath);
            if (IsExact83Name(fli + FLINFO.shortpath, candidate) != 0 && Libc.memcmp(candidate, lpFcbname, 11) == 0) {
                bMatch = 1 == 1 ? 1 : 0;
            }
        }
        if (bMatch == 0) {
            RealName2Fcb(candidate, fli + FLINFO.path);
            if (IsExact83Name(fli + FLINFO.path, candidate) != 0 && Libc.memcmp(candidate, lpFcbname, 11) == 0) {
                bMatch = 1 == 1 ? 1 : 0;
            }
        }
        if (bMatch == 0) {
            leave(fp + 8352);
            return Common_h.FAILURE;
        }
        FillFileInfo(phdp + HDRVPATH.file, fli, lpFcbname);
        Milstr.milutf8_ncpy(szPath, phdp + HDRVPATH.szPath, 4096 / 1);
        Dosio.file_setseparator(szPath, 4096 / 1);
        Dosio.file_catname(szPath, fli + FLINFO.path, 4096 / 1);
        Milstr.milutf8_ncpy(phdp + HDRVPATH.szPath, szPath, 4096 / 1);
        leave(fp + 8352);
        return Common_h.SUCCESS;
    }

    public static int ApplyMappedEntry(int phdp, int pEntry, int lpFcbname) {
        final int fp = enter(8288);
        final int szPath = fp + 0;
        final int fli = fp + 4096;
        Milstr.milutf8_ncpy(szPath, phdp + HDRVPATH.szPath, 4096 / 1);
        Dosio.file_setseparator(szPath, 4096 / 1);
        Dosio.file_catname(szPath, pEntry + HDRVSFNENTRY.szFilename, 4096 / 1);
        if (Dosio.file_getinfo(szPath, fli) != Common_h.SUCCESS) {
            leave(fp + 8288);
            return Common_h.FAILURE;
        }
        if (Dosio.file_islink(szPath) != 0) {
            leave(fp + 8288);
            return Common_h.FAILURE;
        }
        FillFileInfo(phdp + HDRVPATH.file, fli, lpFcbname);
        Milstr.milutf8_ncpy(phdp + HDRVPATH.szPath, szPath, 4096 / 1);
        leave(fp + 8288);
        return Common_h.SUCCESS;
    }

    public static int FindSinglePath(int phdp, int lpFcbname) {
        final int fp = enter(8336);
        final int pEntries_p = fp + 0;
        final int nEntries_p = fp + 4;
        int i = 0;
        int nSlot = 0;
        final int oldFile = fp + 8;
        final int mappedEntry = fp + 40;
        final int szParentPath = fp + 4240;
        if (Libc.memcmp(lpFcbname, s_self, 11) == 0) {
            leave(fp + 8336);
            return Common_h.SUCCESS;
        }
        if (Libc.memcmp(lpFcbname, s_parent, 11) == 0) {
            copy(oldFile, phdp + HDRVPATH.file, HDRVFILE.SIZEOF);
            if (HostPathGoParent(phdp + HDRVPATH.szPath, 4096 / 1) != Common_h.SUCCESS) {
                leave(fp + 8336);
                return Common_h.FAILURE;
            }
            copy(phdp + HDRVPATH.file, HostPathIsRoot(phdp + HDRVPATH.szPath) != 0 ? s_hddroot : oldFile, HDRVFILE.SIZEOF);
            leave(fp + 8336);
            return Common_h.SUCCESS;
        }
        // ���݂���8.3����z�X�gOS��SFN�Ȃ�f�B���N�g���S�̂̃}�b�v�����������B
        if (TryDirect83Path(phdp, lpFcbname) == Common_h.SUCCESS) {
            leave(fp + 8336);
            return Common_h.SUCCESS;
        }
        // ����SFN�����f�B���N�g���P�ʂ̃L���b�V�����Q�Ƃ���B
        Milstr.milutf8_ncpy(szParentPath, phdp + HDRVPATH.szPath, 4096 / 1);
        copy(oldFile, phdp + HDRVPATH.file, HDRVFILE.SIZEOF);
        st32(pEntries_p, 0);
        st32(nEntries_p, 0);
        if (GetCachedShortNameMap(szParentPath, pEntries_p, nEntries_p, 1 == 1 ? 1 : 0) != Common_h.SUCCESS) {
            leave(fp + 8336);
            return Common_h.FAILURE;
        }
        for (i = 0; Integer.compareUnsigned(i, ld32(nEntries_p)) < 0; i++) {
            if (ldu8(ld32(pEntries_p) + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.bAssigned) != 0 && Libc.memcmp(ld32(pEntries_p) + i * HDRVSFNENTRY.SIZEOF + HDRVSFNENTRY.file + HDRVFILE.fcbname, lpFcbname, 11) == 0) {
                // Copy before any monitor check can invalidate the backing cache.
                copy(mappedEntry, ld32(pEntries_p) + i * HDRVSFNENTRY.SIZEOF, HDRVSFNENTRY.SIZEOF);
                nSlot = FindSfnCacheSlot(szParentPath);
                if (nSlot != 0xffffffff && SfnNameMonitorValid(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange)) != 0 && SfnCacheSlotNamespaceStable(nSlot) == 0) {
                    ClearSfnCacheSlot(nSlot);
                    leave(fp + 8336);
                    return Common_h.FAILURE;
                }
                if (ApplyMappedEntry(phdp, mappedEntry, lpFcbname) == Common_h.SUCCESS) {
                    // If a monitored rename/create/delete happened while validating the
                    // mapped target, fail this request rather than allowing it to continue
                    // with an SFN assignment from the old namespace.
                    nSlot = FindSfnCacheSlot(szParentPath);
                    if (nSlot != 0xffffffff && SfnNameMonitorValid(ld32(s_sfnCache + nSlot * HDRVSFNCACHE.SIZEOF + HDRVSFNCACHE.pNameChange)) != 0 && SfnCacheSlotNamespaceStable(nSlot) == 0) {
                        ClearSfnCacheSlot(nSlot);
                        copy(phdp + HDRVPATH.file, oldFile, HDRVFILE.SIZEOF);
                        Milstr.milutf8_ncpy(phdp + HDRVPATH.szPath, szParentPath, 4096 / 1);
                        leave(fp + 8336);
                        return Common_h.FAILURE;
                    }
                    leave(fp + 8336);
                    return Common_h.SUCCESS;
                }
                // The cached long-name target disappeared or became unsafe.  Never
                // rebuild and remap the same SFN within this request.
                hostdrvs_invalidateshortnamecache();
                leave(fp + 8336);
                return Common_h.FAILURE;
            }
        }
        leave(fp + 8336);
        return Common_h.FAILURE;
    }

    /**
     * �f�B���N�g���𓾂�
     * @param[out] phdp HostDrv �p�X
     * @param[out] lpFcbname FCB ��
     * @param[in] lpDosPath DOS �p�X
     * @return DOS �G���[ �R�[�h
     */
    public static int HostRootPathIsRelative(int lpPath) {
        // Platform-independent subset of PathIsRelative semantics.  Leading '/'
        // or '\' is absolute (POSIX root or Windows rooted/UNC path), and a
        // drive-prefixed path is treated as non-relative on Windows-compatible
        // configurations.
        if (lpPath == 0 || lds8(lpPath) == 0) {
            return 1 == 1 ? 1 : 0;
        }
        if (lds8(lpPath) == '/' || lds8(lpPath) == '\\') {
            return 1 == 0 ? 1 : 0;
        }
        if ((lds8(lpPath) >= 'A' && lds8(lpPath) <= 'Z' || lds8(lpPath) >= 'a' && lds8(lpPath) <= 'z') && lds8(lpPath + 1) == ':') {
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static void GetHostRootPath(int lpPath, int cchPath) {
        final int fp = enter(4112);
        if (HostRootPathIsRelative(Pccore.np2cfg + NP2CFG.hdrvroot) != 0) {
            final int pathbuf = fp + 0;
            int base = 0;
            // file_setcd() records the executable/config base on every supported
            // backend.  Use that abstraction instead of the Windows-only initgetfile.
            base = Dosio.file_getcd(s_2);
            if (base == 0) {
                st8(lpPath, 0);
                leave(fp + 4112);
                return;
            }
            Milstr.milutf8_ncpy(pathbuf, base, 4097 / 1);
            Dosio.file_catname(pathbuf, Pccore.np2cfg + NP2CFG.hdrvroot, 4097 / 1);
            Milstr.milutf8_ncpy(lpPath, pathbuf, cchPath);
        } else {
            Milstr.milutf8_ncpy(lpPath, Pccore.np2cfg + NP2CFG.hdrvroot, cchPath);
        }
        leave(fp + 4112);
    }

    public static int hostdrvs_isroot(int phdp) {
        return phdp != 0 ? HostPathIsRoot(phdp + HDRVPATH.szPath) : 1 == 0 ? 1 : 0;
    }

    /**
     * �p�X�̈��S���m�F lpPath�̓A�N�Z�X��z�X�g�p�X
     */
    public static int hostdrvs_issafehostpath(int lpPath) {
        final int fp = enter(12288);
        final int root = fp + 0;
        final int current = fp + 4096;
        int p = 0;
        int rootLen = 0;
        // �p�X��NULL�͑ʖ�
        if (lpPath == 0) {
            return leave(fp + 12288, 1 == 0 ? 1 : 0);
        }
        // HOSTDRV���[�g����Ȃ�ʖ�
        GetHostRootPath(root, 4096 / 1);
        if (lds8(root) == 0) {
            return leave(fp + 12288, 1 == 0 ? 1 : 0);
        }
        // �p�X�擪�̈�v�m�F
        rootLen = HostOemLen(root);
        if (HostOemNcmp(lpPath, root, rootLen) != 0) {
            return leave(fp + 12288, 1 == 0 ? 1 : 0);
        }
        if (lds8(lpPath + rootLen) != 0 && !(rootLen != 0 && (lds8(root + (rootLen - 1)) == '\\' || lds8(root + (rootLen - 1)) == '/')) && lds8(lpPath + rootLen) != '\\' && lds8(lpPath + rootLen) != '/') {
            return leave(fp + 12288, 1 == 0 ? 1 : 0);
        }
        // �p�X�K�w�ʂɊm�F
        Milstr.milutf8_ncpy(current, root, 4096 / 1);
        p = lpPath + rootLen;
        while (lds8(p) == '\\' || lds8(p) == '/') {
            p++;
        }
        while (lds8(p) != 0) {
            final int component = fp + 8192;
            int len = 0;
            while (lds8(p + len) != 0 && lds8(p + len) != '\\' && lds8(p + len) != '/') {
                len++;
            }
            // ����������͕̂s��
            if (len == 0 || Integer.compareUnsigned(len, 4096 / 1) >= 0) {
                return leave(fp + 12288, 1 == 0 ? 1 : 0);
            }
            Libc.memcpy(component, p, len * 1);
            st8(component + len, 0);
            // .��..�͕s��
            if (HostOemCmp(component, s_0) == 0 || HostOemCmp(component, s_1) == 0) {
                return leave(fp + 12288, 1 == 0 ? 1 : 0);
            }
            // �V���{���b�N�����N���͕s��
            Dosio.file_setseparator(current, 4096 / 1);
            Dosio.file_catname(current, component, 4096 / 1);
            if (Dosio.file_islink(current) != 0) {
                return leave(fp + 12288, 1 == 0 ? 1 : 0);
            }
            p += len;
            while (lds8(p) == '\\' || lds8(p) == '/') {
                p++;
            }
        }
        return leave(fp + 12288, 1 == 1 ? 1 : 0);
    }

    public static int hostdrvs_getrealdir(int phdp, int lpFcbname, int lpDosPath) {
        copy(phdp + HDRVPATH.file, s_hddroot, HDRVFILE.SIZEOF);
        GetHostRootPath(phdp + HDRVPATH.szPath, 4096 / 1);
        if (lds8(lpDosPath) == '\\') {
            lpDosPath++;
        } else if (lds8(lpDosPath) != 0) {
            return Hostdrvs_h.ERR_PATHNOTFOUND;
        }
        while (true) {
            lpDosPath = DosPath2Fcb(lpFcbname, lpDosPath);
            if (lds8(lpDosPath) != '\\') {
                break;
            }
            if (FindSinglePath(phdp, lpFcbname) != Common_h.SUCCESS || (ld32(phdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) == 0) {
                return Common_h.FAILURE;
            }
            lpDosPath++;
        }
        return lds8(lpDosPath) == 0 ? Hostdrvs_h.ERR_NOERROR : Hostdrvs_h.ERR_PATHNOTFOUND;
    }

    /**
     * �p�X����������
     * @param[in,out] phdp HostDrv �p�X
     * @param[in] lpFcbname FCB ��
     * @return DOS �G���[ �R�[�h
     */
    public static int hostdrvs_appendname(int phdp, int lpFcbname) {
        final int fp = enter(64);
        final int oemname = fp + 0;
        if (lds8(lpFcbname) == ' ') {
            leave(fp + 64);
            return Hostdrvs_h.ERR_PATHNOTFOUND;
        } else if (FindSinglePath(phdp, lpFcbname) == Common_h.SUCCESS) {
            leave(fp + 64);
            return Hostdrvs_h.ERR_NOERROR;
        } else {
            Libc.memset(phdp + HDRVPATH.file, 0, HDRVFILE.SIZEOF);
            Libc.memcpy(phdp + HDRVPATH.file + HDRVFILE.fcbname, lpFcbname, 11);
            Dosio.file_setseparator(phdp + HDRVPATH.szPath, 4096 / 1);
            Fcb2OemName(oemname, 64 / 1, lpFcbname);
            Dosio.file_catname(phdp + HDRVPATH.szPath, oemname, 4096 / 1);
            // ���łɃV���{���b�N�����N�ȂǓ���t�@�C��������ꍇ����
            if (Dosio.file_islink(phdp + HDRVPATH.szPath) != 0) {
                leave(fp + 64);
                return Hostdrvs_h.ERR_ACCESSDENIED;
            }
            leave(fp + 64);
            return Hostdrvs_h.ERR_FILENOTFOUND;
        }
    }

    /**
     * �p�X�𓾂�
     * @param[out] phdp HostDrv �p�X
     * @param[in] lpDosPath DOS �p�X
     * @return DOS �G���[ �R�[�h
     */
    public static int hostdrvs_getrealpath(int phdp, int lpDosPath) {
        final int fp = enter(16);
        final int fcbname = fp + 0;
        int nResult = 0;
        if (lds8(lpDosPath) == 0 || lds8(lpDosPath) == '\\' && lds8(lpDosPath + 1) == 0) {
            copy(phdp + HDRVPATH.file, s_hddroot, HDRVFILE.SIZEOF);
            GetHostRootPath(phdp + HDRVPATH.szPath, 4096 / 1);
            leave(fp + 16);
            return Hostdrvs_h.ERR_NOERROR;
        }
        nResult = hostdrvs_getrealdir(phdp, fcbname, lpDosPath);
        if (nResult == Hostdrvs_h.ERR_NOERROR) {
            nResult = hostdrvs_appendname(phdp, fcbname);
        }
        leave(fp + 16);
        return nResult;
    }

    /**
     * �t�@�C���n���h�����N���[�Y����R�[���o�b�N
     * @param[in] vpItem �A�C�e��
     * @param[in] vpArg ���[�U����
     * @retval FALSE �p��
     */
    public static int CloseFileHandle(int vpItem, int vpArg) {
        int fh = 0;
        fh = ld32(vpItem + _HDRVHANDLE.hdl);
        if (fh != 0) {
            st32(vpItem + _HDRVHANDLE.hdl, 0);
            Dosio.file_close(fh);
        }
        return 1 == 0 ? 1 : 0;
    }

    /**
     * ���ׂăN���[�Y
     * @param[in] fileArray �t�@�C�� ���X�g �n���h��
     */
    public static void hostdrvs_fhdlallclose(int fileArray) {
        Lstarray.listarray_enum(fileArray, fp_CloseFileHandle, 0);
    }

    /**
     * ��n���h����������R�[���o�b�N
     * @param[in] vpItem �A�C�e��
     * @param[in] vpArg ���[�U����
     * @retval TRUE ��������
     * @retval FALSE ������Ȃ�����
     */
    public static int IsHandleInvalid(int vpItem, int vpArg) {
        if (ld32(vpItem + _HDRVHANDLE.hdl) == 0) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    /**
     * �V�����n���h���𓾂�
     * @param[in] fileArray �t�@�C�� ���X�g �n���h��
     * @return �V�����n���h��
     */
    public static int hostdrvs_fhdlsea(int fileArray) {
        int ret = 0;
        if (fileArray == 0) {
        }
        ret = Lstarray.listarray_enum(fileArray, fp_IsHandleInvalid, 0);
        if (ret == 0) {
            ret = Lstarray.listarray_append(fileArray, 0);
            if (ret != 0) {
                st32(ret + _HDRVHANDLE.hdl, 0);
            }
        }
        return ret;
    }
}
