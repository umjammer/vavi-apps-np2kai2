// ported from np2kai: sdl/dosio.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.DOSDATE;
import vavi.apps.np2kai2.struct.DOSTIME;
import vavi.apps.np2kai2.struct.FLINFO;
import vavi.apps.np2kai2.struct._FLISTH;
import vavi.apps.np2kai2.struct.dirent;
import vavi.apps.np2kai2.struct.stat;
import vavi.apps.np2kai2.struct.timeval;
import vavi.apps.np2kai2.struct.tm;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dosio.c
 */
@SuppressWarnings("unused")
public final class Dosio {

    private Dosio() {}

    public static final int curpath = alloc(4096, 4);
    public static int curfilep;

    static final int s_0 = cstr("rb+");
    static final int s_1 = cstr("rb");
    static final int s_2 = cstr("wb+");

    /** initial values of the static data */
    public static void init_() {
        stz(curpath, "./");
        curfilep = curpath + 2;
    }

    public static void dosio_init() {
    }

    public static void dosio_term() {
    }

    /**
     * ファイル操作
     */
    public static int file_open(int path) {
        int hRes = 0;
        hRes = Libc.fopen(path, s_0);
        return hRes;
    }

    public static int file_open_rb(int path) {
        int hRes = 0;
        hRes = Libc.fopen(path, s_1);
        return hRes;
    }

    public static int file_open_rw(int path) {
        int hRes = 0;
        hRes = Libc.fopen(path, s_0);
        return hRes;
    }

    public static int file_create(int path) {
        int hRes = 0;
        hRes = Libc.fopen(path, s_2);
        return hRes;
    }

    public static long file_seek(int handle, long pointer, int method) {
        Libc.fseeko(handle, pointer, method);
        return Libc.ftello(handle);
    }

    public static int file_read(int handle, int data, int length) {
        return Libc.fread(data, 1, length, handle);
    }

    public static int file_write(int handle, int data, int length) {
        return Libc.fwrite(data, 1, length, handle);
    }

    public static int file_close(int handle) {
        Libc.fclose(handle);
        return 0;
    }

    public static long file_getsize(int handle) {
        final int fp = enter(80);
        final int sb = fp + 0;
        if (Libc.fstat(Libc.fileno(handle), sb) == 0) {
            return leave(fp + 80, ld64(sb + stat.st_size));
        }
        leave(fp + 80);
        return 0L;
    }

    public static int file_attr(int path) {
        final int fp = enter(80);
        int attr = 0;
        final int sb = fp + 0;
        if (Libc.stat(path, sb) == 0) {
            if ((ld32(sb + stat.st_mode) & 0170000) == 0040000) {
                attr = (short) (attr | Dosio_h.FILEATTR_DIRECTORY);
            }
            if ((ld32(sb + stat.st_mode) & 0200) == 0) {
                attr = (short) (attr | Dosio_h.FILEATTR_READONLY);
            }
        }
        leave(fp + 80);
        return attr;
    }

    public static int cnv_sttime(int t, int dosdate, int dostime) {
        int ftime = 0;
        ftime = Libc.localtime(t);
        if (ftime == 0) {
            return Common_h.FAILURE;
        }
        if (dosdate != 0) {
            st16(dosdate + DOSDATE.year, ld32(ftime + tm.tm_year) + 1900 & 0xffff);
            st8(dosdate + DOSDATE.month, ld32(ftime + tm.tm_mon) + 1 & 0xff);
            st8(dosdate + DOSDATE.day, ld32(ftime + tm.tm_mday) & 0xff);
        }
        if (dostime != 0) {
            st8(dostime + DOSTIME.hour, ld32(ftime + tm.tm_hour) & 0xff);
            st8(dostime + DOSTIME.minute, ld32(ftime + tm.tm_min) & 0xff);
            st8(dostime + DOSTIME.second, ld32(ftime + tm.tm_sec) & 0xff);
        }
        return Common_h.SUCCESS;
    }

    public static int file_getdatetime(int handle, int dosdate, int dostime) {
        final int fp = enter(80);
        final int sb = fp + 0;
        if (Libc.fstat(Libc.fileno(handle), sb) == 0) {
            if (cnv_sttime(sb + stat.st_mtime, dosdate, dostime) == Common_h.SUCCESS) {
                leave(fp + 80);
                return 0;
            }
        }
        leave(fp + 80);
        return -1;
    }

    public static int file_sync(int handle) {
        if (Libc.fflush(handle) != 0) {
            return -1;
        }
        return Libc.fsync(Libc.fileno(handle)) == 0 ? 0 : -1;
    }

    public static int file_setsize(int handle, long length) {
        if (Libc.fflush(handle) != 0) {
            return -1;
        }
        return Libc.ftruncate(Libc.fileno(handle), length) == 0 ? 0 : -1;
    }

    public static int file_setdatetime(int handle, int dosdate, int dostime) {
        final int fp = enter(160);
        final int tmv = fp + 0;
        long mtime = 0;
        if (handle == 0 || dosdate == 0 || dostime == 0) {
            leave(fp + 160);
            return -1;
        }
        Libc.memset(tmv, 0, tm.SIZEOF);
        st32(tmv + tm.tm_year, ldu16(dosdate + DOSDATE.year) - 1900);
        st32(tmv + tm.tm_mon, ldu8(dosdate + DOSDATE.month) - 1);
        st32(tmv + tm.tm_mday, ldu8(dosdate + DOSDATE.day));
        st32(tmv + tm.tm_hour, ldu8(dostime + DOSTIME.hour));
        st32(tmv + tm.tm_min, ldu8(dostime + DOSTIME.minute));
        st32(tmv + tm.tm_sec, ldu8(dostime + DOSTIME.second));
        st32(tmv + tm.tm_isdst, -1);
        mtime = Libc.mktime(tmv);
        if (mtime == (long) (-1)) {
            leave(fp + 160);
            return -1;
        }
        // libretro's VFS has no facility to change an open file's mtime
        {
            final int sb = fp + 40;
            final int tv = fp + 120;
            if (Libc.fstat(Libc.fileno(handle), sb) != 0) {
                leave(fp + 160);
                return -1;
            }
            st64(tv + timeval.tv_sec, ld64(sb + stat.st_atime));
            st32(tv + timeval.tv_usec, 0);
            st64(tv + 1 * timeval.SIZEOF + timeval.tv_sec, mtime);
            st32(tv + 1 * timeval.SIZEOF + timeval.tv_usec, 0);
            return leave(fp + 160, Libc.futimes(Libc.fileno(handle), tv) == 0 ? 0 : -1);
        }
    }

    /**
     * short filenames (8.3) have no equivalent outside Windows FAT/NTFS
     */
    public static int file_getshortname(int path, int shortname, int cchShortName) {
        return Common_h.FAILURE;
    }

    public static int file_islink(int path) {
        final int fp = enter(80);
        final int sb = fp + 0;
        return leave(fp + 80, Libc.lstat(path, sb) == 0 && (ld32(sb + stat.st_mode) & 0170000) == 0120000 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int file_infoislink(int fli, int path) {
        return file_islink(path);
    }

    /**
     * Whether another process holds this disk image open cannot be detected
     * portably (NP2 does not itself take an OS lock on open); always report
     * "not locked" so callers fall back to a generic open-error message.
     */
    public static int file_islocked(int path) {
        return 1 == 0 ? 1 : 0;
    }

    public static int file_getinfo(int path, int fli) {
        final int fp = enter(80);
        final int sb = fp + 0;
        if (Libc.stat(path, sb) != 0) {
            leave(fp + 80);
            return Common_h.FAILURE;
        }
        if (fli != 0) {
            Libc.memset(fli, 0, FLINFO.SIZEOF);
            st32(fli + FLINFO.caps, Dosio_h.FLICAPS_SIZE | Dosio_h.FLICAPS_ATTR | Dosio_h.FLICAPS_DATE | Dosio_h.FLICAPS_TIME);
            st32(fli + FLINFO.size, (int) ld64(sb + stat.st_size));
            if ((ld32(sb + stat.st_mode) & 0170000) == 0040000) {
                st32(fli + FLINFO.attr, ld32(fli + FLINFO.attr) | Dosio_h.FILEATTR_DIRECTORY);
            }
            if ((ld32(sb + stat.st_mode) & 0200) == 0) {
                st32(fli + FLINFO.attr, ld32(fli + FLINFO.attr) | Dosio_h.FILEATTR_READONLY);
            }
            cnv_sttime(sb + stat.st_mtime, fli + FLINFO.date, fli + FLINFO.time);
            Milstr.milutf8_ncpy(fli + FLINFO.path, file_getname(path), 4096);
            st8(fli + FLINFO.shortpath, 0);
        }
        leave(fp + 80);
        return Common_h.SUCCESS;
    }

    public static int file_delete(int path) {
        return (short) Libc.remove(path);
    }

    public static int file_rename(int existpath, int newpath) {
        return (short) Libc.rename(existpath, newpath);
    }

    public static int file_dircreate(int path) {
        return (short) Libc.mkdir(path, 0777);
    }

    public static int file_dirdelete(int path) {
        // libretro not support rmdir()?
        // Nothing to do
        return (short) Libc.rmdir(path);
    }

    /**
     * カレントファイル操作
     */
    public static void file_setcd(int exepath) {
        Milstr.milutf8_ncpy(curpath, exepath, 4096);
        curfilep = file_getname(curpath);
        st8(curfilep, 0);
    }

    public static int file_getcd(int path) {
        Milstr.milutf8_ncpy(curfilep, path, 4096 / 1 - (curfilep - curpath));
        return curpath;
    }

    public static int file_open_c(int path) {
        Milstr.milutf8_ncpy(curfilep, path, 4096 / 1 - (curfilep - curpath));
        return file_open(curpath);
    }

    public static int file_open_rb_c(int path) {
        Milstr.milutf8_ncpy(curfilep, path, 4096 / 1 - (curfilep - curpath));
        return file_open_rb(curpath);
    }

    public static int file_create_c(int path) {
        Milstr.milutf8_ncpy(curfilep, path, 4096 / 1 - (curfilep - curpath));
        return file_create(curpath);
    }

    public static int file_delete_c(int path) {
        Milstr.milutf8_ncpy(curfilep, path, 4096 / 1 - (curfilep - curpath));
        return file_delete(curpath);
    }

    public static int file_attr_c(int path) {
        Milstr.milutf8_ncpy(curfilep, path, 4096 / 1 - (curfilep - curpath));
        return file_attr_c(curpath);
    }

    public static int file_list1st(int dir, int fli) {
        int ret = 0;
        ret = Libc.malloc(_FLISTH.SIZEOF);
        if (ret == 0) {
            return 0;
        }
        Milstr.milutf8_ncpy(ret + _FLISTH.path, dir, 4096);
        file_setseparator(ret + _FLISTH.path, 4096);
        st32(ret + _FLISTH.hdl, Libc.opendir(dir));
        if (ld32(ret + _FLISTH.hdl) == 0) {
            Libc.free(ret);
            return 0;
        }
        if (file_listnext(ret, fli) == Common_h.SUCCESS) {
            return ret;
        }
        Libc.closedir(ld32(ret + _FLISTH.hdl));
        Libc.free(ret);
        return 0;
    }

    public static int file_listnext(int hdl, int fli) {
        final int fp = enter(4176);
        final int buf = fp + 0;
        int de = 0;
        final int sb = fp + 4096;
        de = Libc.readdir(ld32(hdl + _FLISTH.hdl));
        if (de == 0) {
            leave(fp + 4176);
            return Common_h.FAILURE;
        }
        if (fli != 0) {
            Libc.memset(fli, 0, FLINFO.SIZEOF);
            st32(fli + FLINFO.caps, Dosio_h.FLICAPS_ATTR);
            st32(fli + FLINFO.attr, (ldu8(de + dirent.d_type) & 4) != 0 ? Dosio_h.FILEATTR_DIRECTORY : 0);
            Milstr.milutf8_ncpy(buf, hdl + _FLISTH.path, 4096);
            Milstr.milutf8_ncat(buf, de + dirent.d_name, 4096);
            if (Libc.stat(buf, sb) == 0) {
                st32(fli + FLINFO.caps, ld32(fli + FLINFO.caps) | Dosio_h.FLICAPS_SIZE);
                st32(fli + FLINFO.size, (int) ld64(sb + stat.st_size));
                if ((ld32(sb + stat.st_mode) & 0170000) == 0040000) {
                    st32(fli + FLINFO.attr, ld32(fli + FLINFO.attr) | Dosio_h.FILEATTR_DIRECTORY);
                }
                if ((ld32(sb + stat.st_mode) & 0200) == 0) {
                    st32(fli + FLINFO.attr, ld32(fli + FLINFO.attr) | Dosio_h.FILEATTR_READONLY);
                }
                if (cnv_sttime(sb + stat.st_mtime, fli + FLINFO.date, fli + FLINFO.time) == Common_h.SUCCESS) {
                    st32(fli + FLINFO.caps, ld32(fli + FLINFO.caps) | (Dosio_h.FLICAPS_DATE | Dosio_h.FLICAPS_TIME));
                }
            }
            Milstr.milutf8_ncpy(fli + FLINFO.path, de + dirent.d_name, 4096);
        }
        leave(fp + 4176);
        return Common_h.SUCCESS;
    }

    public static void file_listclose(int hdl) {
        if (hdl != 0) {
            Libc.closedir(ld32(hdl + _FLISTH.hdl));
            Libc.free(hdl);
        }
    }

    public static void file_catname(int path, int name, int maxlen) {
        int csize = 0;
        while (maxlen > 0) {
            if (lds8(path) == 0) {
                break;
            }
            path++;
            maxlen--;
        }
        Milstr.milutf8_ncpy(path, name, maxlen);
        while ((csize = Milstr.milutf8_charsize(path)) != 0) {
            if (csize == 1 && lds8(path) == '/') {
                st8(path, '/');
            }
            path += csize;
        }
    }

    public static int file_getname(int path) {
        int ret = 0;
        int csize = 0;
        ret = path;
        while ((csize = Milstr.milutf8_charsize(path)) != 0) {
            if (csize == 1 && lds8(path) == '/') {
                ret = path + 1;
            }
            path += csize;
        }
        return ret;
    }

    public static void file_cutname(int path) {
        int p = 0;
        p = file_getname(path);
        st8(p, 0);
    }

    public static int file_getext(int path) {
        int p = 0;
        int q = 0;
        p = file_getname(path);
        q = 0;
        while (lds8(p) != 0) {
            if (lds8(p) == '.') {
                q = p + 1;
            }
            p++;
        }
        if (q == 0) {
            q = p;
        }
        return q;
    }

    public static void file_cutext(int path) {
        int p = 0;
        int q = 0;
        p = file_getname(path);
        q = 0;
        while (lds8(p) != 0) {
            if (lds8(p) == '.') {
                q = p;
            }
            p++;
        }
        if (q != 0) {
            st8(q, 0);
        }
    }

    public static void file_cutseparator(int path) {
        int pos = 0;
        pos = Libc.strlen(path) - 1;
        if (pos > 0 && lds8(path + pos) == '/' && (pos != 1 || lds8(path) != '.')) {
            // './' ではなかったら
            st8(path + pos, 0);
        }
    }

    public static void file_setseparator(int path, int maxlen) {
        int pos = 0;
        pos = Libc.strnlen(path, maxlen);
        if (pos != 0 && lds8(path + (pos - 1)) != '/' && pos + 2 < maxlen) {
            st8(path + pos++, '/');
            st8(path + pos, 0);
        }
    }
}
