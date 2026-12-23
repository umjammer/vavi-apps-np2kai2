// ported from np2kai: common/profile.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.PFPOS;
import vavi.apps.np2kai2.struct.PFTBL;
import vavi.apps.np2kai2.struct._PFILEH;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * profile.c
 */
@SuppressWarnings("unused")
public final class Profile {

    private Profile() {}

    /**
     * End of line style
     */
    public static final int s_eol = alloc(1, 4);

    static final int s_0 = cstr("%d");
    static final int s_1 = cstr("%.2x");
    static final int s_2 = cstr(" %.2x");

    /** initial values of the static data */
    public static void init_() {
        init8(s_eol, 10);
    }

    /**
     * Trims space
     * @param[in] lpString The pointer to a string
     * @param[in, out] pcchString The size, in characters
     * @return The start of the string
     */
    public static int TrimSpace(int lpString, int pcchString) {
        int cchString = 0;
        cchString = ld32(pcchString);
        while (cchString != 0 && lds8(lpString) == ' ') {
            lpString++;
            cchString--;
        }
        while (cchString != 0 && lds8(lpString + (cchString - 1)) == ' ') {
            cchString--;
        }
        st32(pcchString, cchString);
        return lpString;
    }

    /**
     * Parses line
     * @param[in] lpString The pointer to a string
     * @param[in,out] lpcchString The pointer to a length
     * @param[out] lppData The pointer to data
     * @param[out] lpcchData The pointer to data-length
     * @return The start of the string
     */
    public static int ParseLine(int lpString, int lpcchString, int lppData, int lpcchData) {
        final int fp = enter(16);
        final int cchString_p = fp + 0;
        int nIndex = 0;
        int lpData = 0;
        final int cchData_p = fp + 4;
        st32(cchData_p, 0);
        st32(cchString_p, ld32(lpcchString));
        lpString = TrimSpace(lpString, cchString_p);
        if (Integer.compareUnsigned(ld32(cchString_p), 2) >= 0 && lds8(lpString) == '[' && lds8(lpString + (ld32(cchString_p) - 1)) == ']') {
            lpString++;
            st32(cchString_p, ld32(cchString_p) - 2);
        } else {
            for (nIndex = 0; Integer.compareUnsigned(nIndex, ld32(cchString_p)) < 0; nIndex++) {
                if (lds8(lpString + nIndex) == '=') {
                    break;
                }
            }
            if (Integer.compareUnsigned(nIndex, ld32(cchString_p)) >= 0) {
                leave(fp + 16);
                return 0;
            }
            lpData = lpString + (nIndex + 1);
            st32(cchData_p, ld32(cchString_p) - (nIndex + 1));
            st32(cchString_p, nIndex);
        }
        lpString = TrimSpace(lpString, cchString_p);
        lpData = TrimSpace(lpData, cchData_p);
        if (Integer.compareUnsigned(ld32(cchData_p), 2) >= 0 && lds8(lpData) == '"' && lds8(lpData + (ld32(cchData_p) - 1)) == '"') {
            lpData++;
            st32(cchData_p, ld32(cchData_p) - 2);
            lpData = TrimSpace(lpData, cchData_p);
        }
        st32(lpcchString, ld32(cchString_p));
        if (lppData != 0) {
            st32(lppData, lpData);
        }
        if (lpcchData != 0) {
            st32(lpcchData, ld32(cchData_p));
        }
        leave(fp + 16);
        return lpString;
    }

    /**
     * Retrieves a string from the specified section in an initialization file
     * @param[in] lpFileName The name of the initialization file
     * @param[in] lpParam An application-defined value to be passed to the callback function.
     * @param[in] lpFunc A pointer to an application-defined callback function
     * @retval SUCCESS If the function succeeds
     * @retval FAILIURE If the function fails
     */
    public static int profile_enum(int lpFileName, int lpParam, int lpFunc) {
        final int fp = enter(784);
        int fh = 0;
        int r = 0;
        final int szAppName = fp + 0;
        final int szBuffer = fp + 256;
        final int cchBuffer_p = fp + 768;
        int lpKeyName = 0;
        final int lpString_p = fp + 772;
        final int cchString_p = fp + 776;
        if (lpFunc == 0) {
            leave(fp + 784);
            return Common_h.SUCCESS;
        }
        fh = Textfile.textfile_open(lpFileName, 0x800);
        if (fh == 0) {
            leave(fp + 784);
            return Common_h.SUCCESS;
        }
        r = Common_h.SUCCESS;
        st8(szAppName, 0);
        while (Textfile.textfile_read(fh, szBuffer, 512 / 1) == Common_h.SUCCESS) {
            st32(cchBuffer_p, Libc.strlen(szBuffer));
            lpKeyName = ParseLine(szBuffer, cchBuffer_p, lpString_p, cchString_p);
            if (lpKeyName != 0) {
                st8(lpKeyName + ld32(cchBuffer_p), 0);
                if (ld32(lpString_p) == 0) {
                    Milstr.milutf8_ncpy(szAppName, lpKeyName, 256 / 1);
                } else {
                    st8(ld32(lpString_p) + ld32(cchString_p), 0);
                    r = Fn.I_IIII(lpFunc).call(lpParam, szAppName, lpKeyName, ld32(lpString_p));
                    if (r != Common_h.SUCCESS) {
                        break;
                    }
                }
            }
        }
        Textfile.textfile_close(fh);
        leave(fp + 784);
        return r;
    }

    /**
     * Search
     * @param[in] hdl The handle
     * @param[out] pfp The pointer of returned
     * @param[in] lpAppName The name of app
     * @param[in] lpKeyName The name of key
     * @retval SUCCESS If succeeded
     * @retval FAILURE If failed
     */
    public static int SearchKey(int hdl, int pfp, int lpAppName, int lpKeyName) {
        final int fp = enter(48);
        final int ret = fp + 0;
        int lpProfile = 0;
        int cchProfile = 0;
        int nIndex = 0;
        int nSize = 0;
        final int cchLeft_p = fp + 28;
        int lpLeft = 0;
        final int lpRight_p = fp + 32;
        final int cchRight_p = fp + 36;
        if (hdl == 0 || lpAppName == 0 || lpKeyName == 0) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        Libc.memset(ret, 0, PFPOS.SIZEOF);
        st32(ret + PFPOS.cchAppName, Libc.strlen(lpAppName));
        st32(ret + PFPOS.cchKeyName, Libc.strlen(lpKeyName));
        if (ld32(ret + PFPOS.cchAppName) == 0 || ld32(ret + PFPOS.cchKeyName) == 0) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        lpProfile = ld32(hdl + _PFILEH.lpBuffer);
        cchProfile = ld32(hdl + _PFILEH.nSize);
        while (cchProfile != 0) {
            nIndex = 0;
            while (Integer.compareUnsigned(nIndex, cchProfile) < 0 && lds8(lpProfile + nIndex) != 13 && lds8(lpProfile + nIndex) != 10) {
                nIndex++;
            }
            lpLeft = lpProfile;
            st32(cchLeft_p, nIndex);
            nSize = nIndex;
            if (Integer.compareUnsigned(nSize, cchProfile) < 0 && lds8(lpProfile + nSize) == 13) {
                nSize++;
            }
            if (Integer.compareUnsigned(nSize, cchProfile) < 0 && lds8(lpProfile + nSize) == 10) {
                nSize++;
            }
            lpLeft = ParseLine(lpLeft, cchLeft_p, lpRight_p, cchRight_p);
            if (lpLeft != 0) {
                if (ld32(lpRight_p) == 0) {
                    if (ld32(ret + PFPOS.apphit) != 0) {
                        break;
                    }
                    if (ld32(cchLeft_p) == ld32(ret + PFPOS.cchAppName) && Milstr.milutf8_memcmp(lpLeft, lpAppName) == 0) {
                        st32(ret + PFPOS.apphit, 1);
                    }
                } else if (ld32(ret + PFPOS.apphit) != 0 && ld32(cchLeft_p) == ld32(ret + PFPOS.cchKeyName) && Milstr.milutf8_memcmp(lpLeft, lpKeyName) == 0) {
                    st32(ret + PFPOS.nPos, lpProfile - ld32(hdl + _PFILEH.lpBuffer));
                    st32(ret + PFPOS.nSize, nSize);
                    st32(ret + PFPOS.lpString, ld32(lpRight_p));
                    st32(ret + PFPOS.cchString, ld32(cchRight_p));
                    break;
                }
            }
            lpProfile += nSize;
            cchProfile -= nSize;
            if (nIndex != 0) {
                st32(ret + PFPOS.nPos, lpProfile - ld32(hdl + _PFILEH.lpBuffer));
                st32(ret + PFPOS.nSize, 0);
            }
        }
        if (pfp != 0) {
            copy(pfp, ret, PFPOS.SIZEOF);
        }
        leave(fp + 48);
        return Common_h.SUCCESS;
    }

    /**
     * Replace
     * @param[in] hdl The handle
     * @param[in] nPos The position
     * @param[in] size1 The current size
     * @param[in] size2 The new size
     * @retval SUCCESS If succeeded
     * @retval FAILURE If failed
     */
    public static int replace(int hdl, int nPos, int size1, int size2) {
        int cnt = 0;
        int size = 0;
        int newsize = 0;
        int p = 0;
        int q = 0;
        size1 += nPos;
        size2 += nPos;
        if (Integer.compareUnsigned(size1, ld32(hdl + _PFILEH.nSize)) > 0) {
            return Common_h.FAILURE;
        }
        cnt = ld32(hdl + _PFILEH.nSize) - size1;
        if (Integer.compareUnsigned(size1, size2) < 0) {
            size = ld32(hdl + _PFILEH.nSize) + size2 - size1;
            if (Integer.compareUnsigned(size, ld32(hdl + _PFILEH.cchBuffer)) > 0) {
                newsize = (size & ~((1 << 8) - 1)) + (1 << 8);
                p = Libc.malloc(newsize * 1);
                if (p == 0) {
                    return Common_h.FAILURE;
                }
                if (ld32(hdl + _PFILEH.lpBuffer) != 0) {
                    Libc.memcpy(p, ld32(hdl + _PFILEH.lpBuffer), ld32(hdl + _PFILEH.cchBuffer) * 1);
                    Libc.free(ld32(hdl + _PFILEH.lpBuffer));
                }
                st32(hdl + _PFILEH.lpBuffer, p);
                st32(hdl + _PFILEH.cchBuffer, newsize);
            }
            st32(hdl + _PFILEH.nSize, size);
            if (cnt != 0) {
                p = ld32(hdl + _PFILEH.lpBuffer) + size1;
                q = ld32(hdl + _PFILEH.lpBuffer) + size2;
                do {
                    cnt--;
                    st8(q + cnt, lds8(p + cnt));
                } while (cnt != 0);
            }
        } else if (Integer.compareUnsigned(size1, size2) > 0) {
            st32(hdl + _PFILEH.nSize, ld32(hdl + _PFILEH.nSize) - (size1 - size2));
            if (cnt != 0) {
                p = ld32(hdl + _PFILEH.lpBuffer) + size1;
                q = ld32(hdl + _PFILEH.lpBuffer) + size2;
                do {
                    st8(q++, lds8(p++));
                } while (--cnt != 0);
            }
        }
        st32(hdl + _PFILEH.nFlags, ld32(hdl + _PFILEH.nFlags) | Profile_h.PFILEH_MODIFY);
        return Common_h.SUCCESS;
    }

    /**
     * Regist file
     * @param[in] fh The handle of file
     * @return The handle
     */
    public static int registfile(int fh) {
        final int fp = enter(16);
        int nReadSize = 0;
        int cbHeader = 0;
        int nWidth = 0;
        final int szHeader = fp + 0;
        int nFileSize = 0;
        int nNewSize = 0;
        int lpBuffer1 = 0;
        int ret = 0;
        L2: {
            L1: {
                nReadSize = Dosio.file_read(fh, szHeader, 4);
                cbHeader = 0;
                nWidth = 1;
                if (Integer.compareUnsigned(nReadSize, 3) >= 0 && ldu8(szHeader) == 0xef && ldu8(szHeader + 1) == 0xbb && ldu8(szHeader + 2) == 0xbf) {
                    // UTF-8
                    cbHeader = 3;
                } else if (Integer.compareUnsigned(nReadSize, 2) >= 0 && ldu8(szHeader) == 0xff && ldu8(szHeader + 1) == 0xfe) {
                    // UCSLE
                    cbHeader = 2;
                    nWidth = 2;
                } else if (Integer.compareUnsigned(nReadSize, 2) >= 0 && ldu8(szHeader) == 0xfe && ldu8(szHeader + 1) == 0xff) {
                    // UCS2BE
                    cbHeader = 2;
                    nWidth = 2;
                    break L2;
                }
                if (nWidth != 1) {
                    break L2;
                }
                nFileSize = (int) Dosio.file_getsize(fh);
                if (Integer.compareUnsigned(nFileSize, cbHeader) < 0) {
                    break L2;
                }
                if (Dosio.file_seek(fh, (long) cbHeader, 0) != (long) cbHeader) {
                    break L2;
                }
                nFileSize = Integer.divideUnsigned(nFileSize - cbHeader, nWidth);
                nNewSize = (nFileSize & ~((1 << 8) - 1)) + (1 << 8);
                lpBuffer1 = Libc.malloc(nNewSize * nWidth);
                if (lpBuffer1 == 0) {
                    break L2;
                }
                nReadSize = Integer.divideUnsigned(Dosio.file_read(fh, lpBuffer1, nNewSize * nWidth), nWidth);
                // defined(SUPPORT_TEXTCNV)
                ret = Libc.malloc(_PFILEH.SIZEOF);
                if (ret == 0) {
                    break L1;
                }
                Libc.memset(ret, 0, _PFILEH.SIZEOF);
                st32(ret + _PFILEH.lpBuffer, lpBuffer1);
                st32(ret + _PFILEH.cchBuffer, nNewSize);
                st32(ret + _PFILEH.nSize, nReadSize);
                if (cbHeader != 0) {
                    Libc.memcpy(ret + _PFILEH.szHeader, szHeader, cbHeader);
                }
                st32(ret + _PFILEH.cbHeader, cbHeader);
                leave(fp + 16);
                return ret;
            }
            Libc.free(lpBuffer1);
        }
        leave(fp + 16);
        return 0;
    }

    /**
     * New file
     * @return The handle
     */
    public static int registnew() {
        int ret = 0;
        int lpHeader = 0;
        int cbHeader = 0;
        ret = Libc.malloc(_PFILEH.SIZEOF);
        if (ret != 0) {
            Libc.memset(ret, 0, _PFILEH.SIZEOF);
            lpHeader = Strres.str_utf8;
            cbHeader = 3;
            if (cbHeader != 0) {
                Libc.memcpy(ret + _PFILEH.szHeader, lpHeader, cbHeader);
            }
            st32(ret + _PFILEH.cbHeader, cbHeader);
        }
        return ret;
    }

    /**
     * Opens profiler
     * @param[in] lpFileName The name of the initialization file
     * @param[in] nFlags The flag of opening
     * @return The handle
     */
    public static int profile_open(int lpFileName, int nFlags) {
        int ret = 0;
        int fh = 0;
        ret = 0;
        if (lpFileName != 0) {
            fh = Dosio.file_open_rb(lpFileName);
            if (fh != 0) {
                ret = registfile(fh);
                Dosio.file_close(fh);
            } else if ((nFlags & Profile_h.PFILEH_READONLY) != 0) {
            } else {
                ret = registnew();
            }
        }
        if (ret != 0) {
            st32(ret + _PFILEH.nFlags, nFlags);
            Milstr.milutf8_ncpy(ret + _PFILEH.szPath, lpFileName, 4096 / 1);
        }
        return ret;
    }

    /**
     * Close
     * @param[in] hdl The handle of profiler
     */
    public static void profile_close(int hdl) {
        int lpBuffer1 = 0;
        int cchBuffer1 = 0;
        int cbHeader = 0;
        int nWidth = 0;
        int fh = 0;
        L1: {
            if (hdl == 0) {
                return;
            }
            lpBuffer1 = ld32(hdl + _PFILEH.lpBuffer);
            cchBuffer1 = ld32(hdl + _PFILEH.nSize);
            if ((ld32(hdl + _PFILEH.nFlags) & Profile_h.PFILEH_MODIFY) != 0) {
                // defined(SUPPORT_TEXTCNV)
                cbHeader = ld32(hdl + _PFILEH.cbHeader);
                nWidth = 1;
                // defined(SUPPORT_TEXTCNV)
                fh = Dosio.file_create(hdl + _PFILEH.szPath);
                if (fh == 0) {
                    break L1;
                }
                if (cbHeader != 0) {
                    Dosio.file_write(fh, hdl + _PFILEH.szHeader, cbHeader);
                }
                Dosio.file_write(fh, lpBuffer1, cchBuffer1 * nWidth);
                Dosio.file_close(fh);
            }
        }
        if (lpBuffer1 != 0) {
            Libc.free(lpBuffer1);
        }
        Libc.free(hdl);
    }

    /**
     * Retrieves the names of all sections in an initialization file.
     * @param[out] lpBuffer A pointer to a buffer that receives the section names
     * @param[in] cchBuffer The size of the buffer pointed to by the lpBuffer parameter, in characters.
     * @param[in] hdl The handle of profiler
     * @return The return value specifies the number of characters copied to the specified buffer
     */
    public static int profile_getsectionnames(int lpBuffer, int cchBuffer, int hdl) {
        final int fp = enter(16);
        int cchWritten = 0;
        int lpProfile = 0;
        int cchProfile = 0;
        int nIndex = 0;
        int lpKeyName = 0;
        final int cchKeyName_p = fp + 0;
        final int lpData_p = fp + 4;
        int cchRemain = 0;
        if (hdl == 0 || Integer.compareUnsigned(cchBuffer, 1) <= 0) {
            leave(fp + 16);
            return 0;
        }
        lpProfile = ld32(hdl + _PFILEH.lpBuffer);
        cchProfile = ld32(hdl + _PFILEH.nSize);
        cchBuffer--;
        while (cchProfile != 0) {
            nIndex = 0;
            while (Integer.compareUnsigned(nIndex, cchProfile) < 0 && lds8(lpProfile + nIndex) != 13 && lds8(lpProfile + nIndex) != 10) {
                nIndex++;
            }
            st32(cchKeyName_p, nIndex);
            lpKeyName = ParseLine(lpProfile, cchKeyName_p, lpData_p, 0);
            if (lpKeyName != 0 && ld32(lpData_p) == 0) {
                if (lpBuffer != 0) {
                    cchRemain = cchBuffer - cchWritten;
                    if (Integer.compareUnsigned(cchRemain, ld32(cchKeyName_p) + 1) >= 0) {
                        Libc.memcpy(lpBuffer + cchWritten, lpKeyName, ld32(cchKeyName_p) * 1);
                        cchWritten += ld32(cchKeyName_p);
                        st8(lpBuffer + cchWritten, 0);
                        cchWritten++;
                    }
                }
            }
            lpProfile += nIndex;
            cchProfile -= nIndex;
            if (Integer.compareUnsigned(cchProfile, 2) >= 0 && lds8(lpProfile) == 13 && lds8(lpProfile + 1) == 10) {
                lpProfile++;
                cchProfile--;
            }
            if (cchProfile != 0) {
                lpProfile++;
                cchProfile--;
            }
        }
        if (lpBuffer != 0) {
            st8(lpBuffer + cchWritten, 0);
        }
        leave(fp + 16);
        return cchWritten;
    }

    /**
     * Retrieves a string from the specified section in an initialization file
     * @param[in] lpAppName The name of the section containing the key name
     * @param[in] lpKeyName The name of the key whose associated string is to be retrieved
     * @param[in] lpDefault A default string
     * @param[out] lpReturnedString A pointer to the buffer that receives the retrieved string
     * @param[in] nSize The size of the buffer pointed to by the lpReturnedString parameter, in characters
     * @param[in] hdl The handle of profiler
     * @retval SUCCESS If the function succeeds
     * @retval FAILIURE If the function fails
     */
    public static int profile_read(int lpAppName, int lpKeyName, int lpDefault, int lpReturnedString, int nSize, int hdl) {
        final int fp = enter(32);
        final int pfp = fp + 0;
        if (SearchKey(hdl, pfp, lpAppName, lpKeyName) != Common_h.SUCCESS || ld32(pfp + PFPOS.lpString) == 0) {
            if (lpDefault == 0) {
                lpDefault = Strres.str_null;
            }
            Milstr.milutf8_ncpy(lpReturnedString, lpDefault, nSize);
            leave(fp + 32);
            return Common_h.FAILURE;
        } else {
            nSize = Integer.compareUnsigned(nSize, ld32(pfp + PFPOS.cchString) + 1) < 0 ? nSize : ld32(pfp + PFPOS.cchString) + 1;
            Milstr.milutf8_ncpy(lpReturnedString, ld32(pfp + PFPOS.lpString), nSize);
            leave(fp + 32);
            return Common_h.SUCCESS;
        }
    }

    /**
     * Retrieves a string from the specified section in an initialization file
     * @param[in] lpAppName The name of the section containing the key name
     * @param[in] lpKeyName The name of the key whose associated string is to be retrieved
     * @param[in] nDefault A default value
     * @param[in] hdl The handle of profiler
     * @return The value
     */
    public static int profile_readint(int lpAppName, int lpKeyName, int nDefault, int hdl) {
        final int fp = enter(64);
        final int pfp = fp + 0;
        int nSize = 0;
        final int szBuffer = fp + 28;
        if (SearchKey(hdl, pfp, lpAppName, lpKeyName) != Common_h.SUCCESS || ld32(pfp + PFPOS.lpString) == 0) {
            leave(fp + 64);
            return nDefault;
        } else {
            nSize = Integer.compareUnsigned(32 / 1, ld32(pfp + PFPOS.cchString) + 1) < 0 ? 32 / 1 : ld32(pfp + PFPOS.cchString) + 1;
            Milstr.milutf8_ncpy(szBuffer, ld32(pfp + PFPOS.lpString), nSize);
            return leave(fp + 64, Milstr.milstr_solveINT(szBuffer));
        }
    }

    /**
     * Copies a string into the specified section of an initialization file.
     * @param[in] lpAppName The name of the section to which the string will be copied
     * @param[in] lpKeyName The name of the key to be associated with a string
     * @param[in] lpString A null-terminated string to be written to the file
     * @param[in] hdl The handle of profiler
     * @retval SUCCESS If the function succeeds
     * @retval FAILIURE If the function fails
     */
    public static int profile_write(int lpAppName, int lpKeyName, int lpString, int hdl) {
        final int fp = enter(32);
        final int pfp = fp + 0;
        int cchWrite = 0;
        int cchString = 0;
        int lpBuffer = 0;
        if (hdl == 0 || (ld32(hdl + _PFILEH.nFlags) & Profile_h.PFILEH_READONLY) != 0 || lpString == 0 || SearchKey(hdl, pfp, lpAppName, lpKeyName) != Common_h.SUCCESS) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        if (ld32(pfp + PFPOS.nPos) != 0) {
            lpBuffer = ld32(hdl + _PFILEH.lpBuffer) + ld32(pfp + PFPOS.nPos);
            if (lds8(lpBuffer - 1) != 13 && lds8(lpBuffer - 1) != 10) {
                if (replace(hdl, ld32(pfp + PFPOS.nPos), 0, 1 / 1) != Common_h.SUCCESS) {
                    leave(fp + 32);
                    return Common_h.FAILURE;
                }
                Libc.memcpy(lpBuffer, s_eol, 1);
                st32(pfp + PFPOS.nPos, ld32(pfp + PFPOS.nPos) + 1 / 1);
            }
        }
        if (ld32(pfp + PFPOS.apphit) == 0) {
            cchWrite = ld32(pfp + PFPOS.cchAppName) + 2 + 1 / 1;
            if (replace(hdl, ld32(pfp + PFPOS.nPos), 0, cchWrite) != Common_h.SUCCESS) {
                leave(fp + 32);
                return Common_h.FAILURE;
            }
            lpBuffer = ld32(hdl + _PFILEH.lpBuffer) + ld32(pfp + PFPOS.nPos);
            st8(lpBuffer++, '[');
            Libc.memcpy(lpBuffer, lpAppName, ld32(pfp + PFPOS.cchAppName) * 1);
            lpBuffer += ld32(pfp + PFPOS.cchAppName);
            st8(lpBuffer++, ']');
            Libc.memcpy(lpBuffer, s_eol, 1);
            st32(pfp + PFPOS.nPos, ld32(pfp + PFPOS.nPos) + cchWrite);
        }
        cchString = Libc.strlen(lpString);
        cchWrite = ld32(pfp + PFPOS.cchKeyName) + 1 + cchString + 1 / 1;
        if (replace(hdl, ld32(pfp + PFPOS.nPos), ld32(pfp + PFPOS.nSize), cchWrite) != Common_h.SUCCESS) {
            leave(fp + 32);
            return Common_h.FAILURE;
        }
        lpBuffer = ld32(hdl + _PFILEH.lpBuffer) + ld32(pfp + PFPOS.nPos);
        Libc.memcpy(lpBuffer, lpKeyName, ld32(pfp + PFPOS.cchKeyName) * 1);
        lpBuffer += ld32(pfp + PFPOS.cchKeyName);
        st8(lpBuffer++, '=');
        Libc.memcpy(lpBuffer, lpString, cchString * 1);
        lpBuffer += cchString;
        Libc.memcpy(lpBuffer, s_eol, 1);
        leave(fp + 32);
        return Common_h.SUCCESS;
    }

    /**
     * Copies a string into the specified section of an initialization file.
     * @param[in] lpAppName The name of the section to which the string will be copied
     * @param[in] lpKeyName The name of the key to be associated with a string
     * @param[in] nValue The value
     * @param[in] hdl The handle of profiler
     * @retval SUCCESS If the function succeeds
     * @retval FAILIURE If the function fails
     */
    public static int profile_writeint(int lpAppName, int lpKeyName, int nValue, int hdl) {
        final int fp = enter(64);
        final int szBuffer = fp + 0;
        Libc.snprintf(szBuffer, 64, s_0, va(nValue));
        return leave(fp + 64, profile_write(lpAppName, lpKeyName, szBuffer, hdl));
    }

    /**
     * Set bit
     * @param[in,out] ptr The pointer of the bit buffer
     * @param[in] nPos The posiiont
     * @param[in] set On/Off
     */
    public static void bitmapset(int ptr, int nPos, int set) {
        int bit = 0;
        ptr += (nPos >>> 3);
        bit = 1 << (nPos & 7);
        if (set != 0) {
            st8(ptr, ldu8(ptr) | bit);
        } else {
            st8(ptr, ldu8(ptr) & ~bit);
        }
    }

    /**
     * Get bit
     * @param[in] ptr The pointer of the bit buffer
     * @param[in] nPos The posiiont
     * @return The bit
     */
    public static int bitmapget(int ptr, int nPos) {
        return ldu8(ptr + (nPos >>> 3)) >> (nPos & 7) & 1;
    }

    /**
     * Unserialize
     * @param[out] lpBin The pointer of the bit buffer
     * @param[in] cbBin The count of the bit
     * @param[in] lpString The string
     */
    public static void binset(int lpBin, int cbBin, int lpString) {
        int i = 0;
        int val = 0;
        int set = 0;
        int c = 0;
        for (i = 0; Integer.compareUnsigned(i, cbBin) < 0; i++) {
            val = 0;
            set = 1 == 0 ? 1 : 0;
            while (lds8(lpString) == ' ') {
                lpString++;
            }
            while (true) {
                c = lds8(lpString);
                if (c == 0 || c == ' ') {
                    break;
                } else if (c >= '0' && c <= '9') {
                    val = val << 4 & 0xff;
                    val = val + (c - '0') & 0xff;
                    set = 1 == 1 ? 1 : 0;
                } else {
                    c = (byte) (c | 0x20);
                    if (c >= 'a' && c <= 'f') {
                        val = val << 4 & 0xff;
                        val = val + (c - 'a' + 10) & 0xff;
                        set = 1 == 1 ? 1 : 0;
                    }
                }
                lpString++;
            }
            if (set == (1 == 0 ? 1 : 0)) {
                break;
            }
            st8(lpBin + i, val);
        }
    }

    /**
     * Serialize
     * @param[out] lpString The pointer of the string
     * @param[in] cchString The charactors of the string
     * @param[in] lpBin The pointer of the bit buffer
     * @param[in] cbBin The count of the bit
     */
    public static void binget(int lpString, int cchString, int lpBin, int cbBin) {
        final int fp = enter(16);
        int i = 0;
        final int tmp = fp + 0;
        if (cbBin != 0) {
            Libc.snprintf(tmp, 16, s_1, va(ldu8(lpBin)));
            Milstr.milutf8_ncpy(lpString, tmp, cchString);
        }
        for (i = 1; Integer.compareUnsigned(i, cbBin) < 0; i++) {
            Libc.snprintf(tmp, 16, s_2, va(ldu8(lpBin + i)));
            Milstr.milutf8_ncat(lpString, tmp, cchString);
        }
        leave(fp + 16);
    }

    /**
     * Read
     * @param[in] lpPath The path
     * @param[in] lpApp The name of app
     * @param[in] lpTable The pointer of tables
     * @param[in] nCount The count of tables
     * @param[in] cb The callback
     */
    public static void profile_iniread(int lpPath, int lpApp, int lpTable, int nCount, int cb) {
        final int fp = enter(512);
        int pfh = 0;
        int p = 0;
        int pterm = 0;
        final int work = fp + 0;
        pfh = profile_open(lpPath, 0);
        if (pfh == 0) {
            leave(fp + 512);
            return;
        }
        p = lpTable;
        pterm = lpTable + nCount * PFTBL.SIZEOF;
        while (p < pterm) {
            if (profile_read(lpApp, p + PFTBL.item, 0, work, 512 / 1, pfh) == Common_h.SUCCESS) {
                switch (ld32(p + PFTBL.itemtype) & Profile_h.PFTYPE_MASK) {
                case Profile_h.PFTYPE_STR:
                    Milstr.milutf8_ncpy(ld32(p + PFTBL.value), work, ld32(p + PFTBL.arg));
                    break;
                case Profile_h.PFTYPE_BOOL:
                    st8(ld32(p + PFTBL.value), Milstr.milutf8_cmp(work, Strres.str_true) == 0 ? 1 : 0);
                    break;
                case Profile_h.PFTYPE_BITMAP:
                    bitmapset(ld32(p + PFTBL.value), ld32(p + PFTBL.arg), Milstr.milutf8_cmp(work, Strres.str_true) == 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
                    break;
                case Profile_h.PFTYPE_BIN:
                    binset(ld32(p + PFTBL.value), ld32(p + PFTBL.arg), work);
                    break;
                case Profile_h.PFTYPE_SINT8:
                case Profile_h.PFTYPE_UINT8:
                    st8(ld32(p + PFTBL.value), Milstr.milstr_solveINT(work) & 0xff);
                    break;
                case Profile_h.PFTYPE_SINT16:
                case Profile_h.PFTYPE_UINT16:
                    st16(ld32(p + PFTBL.value), Milstr.milstr_solveINT(work) & 0xffff);
                    break;
                case Profile_h.PFTYPE_SINT32:
                case Profile_h.PFTYPE_UINT32:
                    st32(ld32(p + PFTBL.value), Milstr.milstr_solveINT(work));
                    break;
                case Profile_h.PFTYPE_SINT64:
                case Profile_h.PFTYPE_UINT64:
                    st64(ld32(p + PFTBL.value), Milstr.milstr_solveINT64(work));
                    break;
                case Profile_h.PFTYPE_HEX8:
                    st8(ld32(p + PFTBL.value), Milstr.milstr_solveHEX(work) & 0xff);
                    break;
                case Profile_h.PFTYPE_HEX16:
                    st16(ld32(p + PFTBL.value), Milstr.milstr_solveHEX(work) & 0xffff);
                    break;
                case Profile_h.PFTYPE_HEX32:
                    st32(ld32(p + PFTBL.value), Milstr.milstr_solveHEX(work));
                    break;
                default:
                    if (cb != 0) {
                        Fn.V_II(cb).call(p, work);
                    }
                    break;
                }
            }
            p += PFTBL.SIZEOF;
        }
        profile_close(pfh);
        leave(fp + 512);
    }

    /**
     * Write
     * @param[in] lpPath The path
     * @param[in] lpApp The name of app
     * @param[in] lpTable The pointer of tables
     * @param[in] nCount The count of tables
     * @param[in] cb The callback
     */
    public static void profile_iniwrite(int lpPath, int lpApp, int lpTable, int nCount, int cb) {
        final int fp = enter(512);
        int pfh = 0;
        int p = 0;
        int pterm = 0;
        int set = 0;
        final int work = fp + 0;
        pfh = profile_open(lpPath, 0);
        if (pfh == 0) {
            leave(fp + 512);
            return;
        }
        p = lpTable;
        pterm = lpTable + nCount * PFTBL.SIZEOF;
        while (p < pterm) {
            if ((ld32(p + PFTBL.itemtype) & Profile_h.PFFLAG_RO) == 0) {
                st8(work, 0);
                set = work;
                switch (ld32(p + PFTBL.itemtype) & Profile_h.PFTYPE_MASK) {
                case Profile_h.PFTYPE_STR:
                    set = ld32(p + PFTBL.value);
                    break;
                case Profile_h.PFTYPE_BOOL:
                    set = ldu8(ld32(p + PFTBL.value)) != 0 ? Strres.str_true : Strres.str_false;
                    break;
                case Profile_h.PFTYPE_BITMAP:
                    set = bitmapget(ld32(p + PFTBL.value), ld32(p + PFTBL.arg)) != 0 ? Strres.str_true : Strres.str_false;
                    break;
                case Profile_h.PFTYPE_BIN:
                    binget(work, 512 / 1, ld32(p + PFTBL.value), ld32(p + PFTBL.arg));
                    break;
                case Profile_h.PFTYPE_SINT8:
                    Libc.snprintf(work, 512, Strres.str_d, va(lds8(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_SINT16:
                    Libc.snprintf(work, 512, Strres.str_d, va(lds16(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_SINT32:
                    Libc.snprintf(work, 512, Strres.str_d, va(ld32(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_SINT64:
                    Libc.sprintf(work, Strres.str_lld, va(ld64(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_UINT8:
                    Libc.snprintf(work, 512, Strres.str_u, va(ldu8(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_UINT16:
                    Libc.snprintf(work, 512, Strres.str_u, va(ldu16(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_UINT32:
                    Libc.snprintf(work, 512, Strres.str_u, va(ld32(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_UINT64:
                    Libc.sprintf(work, Strres.str_llu, va(ld64(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_HEX8:
                    Libc.snprintf(work, 512, Strres.str_x, va(ldu8(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_HEX16:
                    Libc.snprintf(work, 512, Strres.str_x, va(ldu16(ld32(p + PFTBL.value))));
                    break;
                case Profile_h.PFTYPE_HEX32:
                    Libc.snprintf(work, 512, Strres.str_x, va(ld32(ld32(p + PFTBL.value))));
                    break;
                default:
                    if (cb != 0) {
                        set = Fn.I_III(cb).call(p, work, 512 / 1);
                    } else {
                        set = 0;
                    }
                    break;
                }
                if (set != 0) {
                    profile_write(lpApp, p + PFTBL.item, set, pfh);
                }
            }
            p += PFTBL.SIZEOF;
        }
        profile_close(pfh);
        leave(fp + 512);
    }
}
