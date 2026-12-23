// ported from np2kai: embed/menu/filesel.c

package vavi.apps.np2kai2.embed.menu;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.embed.menubase.Menubase_h;
import vavi.apps.np2kai2.embed.menubase.Menudlg;
import vavi.apps.np2kai2.embed.menubase.Menudlg_h;
import vavi.apps.np2kai2.embed.menubase.Menuicon_h;
import vavi.apps.np2kai2.embed.menubase.Menures;
import vavi.apps.np2kai2.fdd.Diskdrv;
import vavi.apps.np2kai2.fdd.Sxsihdd_nvl;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Soundmng;
import vavi.apps.np2kai2.struct.FILESEL;
import vavi.apps.np2kai2.struct.FLINFO;
import vavi.apps.np2kai2.struct.FSELPRM;
import vavi.apps.np2kai2.struct.ITEMEXPRM;
import vavi.apps.np2kai2.struct.MENUPRM;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._FLIST;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * filesel.c
 */
@SuppressWarnings("unused")
public final class Filesel {

    private Filesel() {}

    public static final int DID_FOLDER = 9;
    public static final int DID_PARENT = 10;
    public static final int DID_FLIST = 11;
    public static final int DID_FILE = 12;
    public static final int DID_FILTER = 13;
    public static final int DLGFS_WIDTH = 499;
    public static final int DLGFS_HEIGHT = 227;

    public static final int str_dirname = alloc(8, 4);
    public static final int str_filename = alloc(10, 4);
    public static final int str_filetype = alloc(14, 4);
    public static final int str_open = alloc(5, 4);
    public static final int res_fs = alloc(10 * MENUPRM.SIZEOF, 4);
    public static final int filesel = alloc(FILESEL.SIZEOF, 4);
    public static final int diskfilter = alloc(20, 4);
    public static final int fddtitle = alloc(20, 4);
    public static final int fddext = alloc(105, 4);
    public static final int hddtitle = alloc(17, 4);
    public static final int sasiext = alloc(1000, 4);
    public static final int cdtitle = alloc(20, 4);
    public static final int cdext = alloc(25, 4);
    public static final int fddprm = alloc(FSELPRM.SIZEOF, 4);
    public static final int sasiprm = alloc(FSELPRM.SIZEOF, 4);
    public static final int cdprm = alloc(FSELPRM.SIZEOF, 4);
    public static final int scsiext = alloc(9, 4);
    public static final int scsiprm = alloc(FSELPRM.SIZEOF, 4);

    public static final int fp_dlgcmd = fn((Fn.I_III) Filesel::dlgcmd);

    static final int s_0 = cstr(".");
    static final int s_1 = cstr("..");
    static final int s_2 = cstr("vmdk\000dsk\000vmdx\000vdi\000qcow\000qcow2\000hdd\000");

    /** initial values of the static data */
    public static void init_() {
        stz(str_dirname, "Look in");
        stz(str_filename, "File name");
        stz(str_filetype, "Files of type");
        stz(str_open, "Open");
        st32(res_fs + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_fs + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_fs + MENUPRM.arg, str_dirname);
        st32(res_fs + MENUPRM.posx, 12);
        st32(res_fs + MENUPRM.posy, 10);
        st32(res_fs + MENUPRM.width, 102);
        st32(res_fs + MENUPRM.height, 13);
        st32(res_fs + 1 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_EDIT);
        st16(res_fs + 1 * MENUPRM.SIZEOF + MENUPRM.id, DID_FOLDER);
        st32(res_fs + 1 * MENUPRM.SIZEOF + MENUPRM.posx, 114);
        st32(res_fs + 1 * MENUPRM.SIZEOF + MENUPRM.posy, 7);
        st32(res_fs + 1 * MENUPRM.SIZEOF + MENUPRM.width, 219);
        st32(res_fs + 1 * MENUPRM.SIZEOF + MENUPRM.height, 18);
        st32(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.id, DID_PARENT);
        st16(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.posx, 348);
        st32(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.posy, 7);
        st32(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.width, 18);
        st32(res_fs + 2 * MENUPRM.SIZEOF + MENUPRM.height, 18);
        st32(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LIST);
        st16(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.id, DID_FLIST);
        st16(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.posx, 7);
        st32(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.posy, 30);
        st32(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.width, 481);
        st32(res_fs + 3 * MENUPRM.SIZEOF + MENUPRM.height, 128);
        st32(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.arg, str_filename);
        st32(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.posx, 12);
        st32(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.posy, 168);
        st32(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.width, 104);
        st32(res_fs + 4 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_fs + 5 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_EDIT);
        st16(res_fs + 5 * MENUPRM.SIZEOF + MENUPRM.id, DID_FILE);
        st32(res_fs + 5 * MENUPRM.SIZEOF + MENUPRM.posx, 116);
        st32(res_fs + 5 * MENUPRM.SIZEOF + MENUPRM.posy, 165);
        st32(res_fs + 5 * MENUPRM.SIZEOF + MENUPRM.width, 268);
        st32(res_fs + 5 * MENUPRM.SIZEOF + MENUPRM.height, 18);
        st32(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_LTEXT);
        st16(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_STATIC);
        st32(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.arg, str_filetype);
        st32(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.posx, 12);
        st32(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.posy, 192);
        st32(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.width, 104);
        st32(res_fs + 6 * MENUPRM.SIZEOF + MENUPRM.height, 13);
        st32(res_fs + 7 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_EDIT);
        st16(res_fs + 7 * MENUPRM.SIZEOF + MENUPRM.id, DID_FILTER);
        st32(res_fs + 7 * MENUPRM.SIZEOF + MENUPRM.posx, 116);
        st32(res_fs + 7 * MENUPRM.SIZEOF + MENUPRM.posy, 189);
        st32(res_fs + 7 * MENUPRM.SIZEOF + MENUPRM.width, 268);
        st32(res_fs + 7 * MENUPRM.SIZEOF + MENUPRM.height, 18);
        st32(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_OK);
        st16(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.arg, str_open);
        st32(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.posx, 397);
        st32(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.posy, 165);
        st32(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.width, 88);
        st32(res_fs + 8 * MENUPRM.SIZEOF + MENUPRM.height, 23);
        st32(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.type, Menudlg_h.DLGTYPE_BUTTON);
        st16(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.id, Menubase_h.DID_CANCEL);
        st16(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.flg, Menubase_h.MENU_TABSTOP);
        st32(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.arg, Menures.mstr_cancel);
        st32(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.posx, 397);
        st32(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.posy, 192);
        st32(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.width, 88);
        st32(res_fs + 9 * MENUPRM.SIZEOF + MENUPRM.height, 23);
        stz(diskfilter, "All supported files");
        stz(fddtitle, "Select floppy image");
        stz(fddext, "d88\00088d\000d98\00098d\000fdi\000xdf\000hdm\000dup\0002hd\000tfd\000nfd\000hd4\000hd5\000hd9\000fdd\000h01\000hdb\000ddb\000dd6\000dcp\000dcu\000flp\000bin\000fim\000img\000ima\000");
        stz(hddtitle, "Select HDD image");
        stz(sasiext, "thd\000nhd\000hdi\000vhd\000slh\000hdn\000");
        stz(cdtitle, "Select CD-ROM image");
        stz(cdext, "iso\000cue\000ccd\000cdm\000mds\000nrg\000");
        st32(fddprm + FSELPRM.title, fddtitle);
        st32(fddprm + FSELPRM.filter, diskfilter);
        st32(fddprm + FSELPRM.ext, fddext);
        st32(sasiprm + FSELPRM.title, hddtitle);
        st32(sasiprm + FSELPRM.filter, diskfilter);
        st32(sasiprm + FSELPRM.ext, sasiext);
        st32(cdprm + FSELPRM.title, cdtitle);
        st32(cdprm + FSELPRM.filter, diskfilter);
        st32(cdprm + FSELPRM.ext, cdext);
        stz(scsiext, "hdd\000hdn\000");
        st32(scsiprm + FSELPRM.title, hddtitle);
        st32(scsiprm + FSELPRM.filter, diskfilter);
        st32(scsiprm + FSELPRM.ext, scsiext);
    }

    public static int getflist(int pos) {
        int ret = 0;
        ret = 0;
        if (pos >= 0) {
            ret = ld32(filesel + FILESEL.fbase);
            while (pos > 0 && ret != 0) {
                pos--;
                ret = ld32(ret + _FLIST.next);
            }
        }
        return ret;
    }

    public static int fappend(int flist, int fli) {
        int fl = 0;
        int st = 0;
        int cur = 0;
        fl = Lstarray.listarray_append(flist, 0);
        if (fl == 0) {
            return Common_h.FAILURE;
        }
        st32(fl + _FLIST.isdir, (ld32(fli + FLINFO.attr) & 0x10) != 0 ? 1 : 0);
        Milstr.milutf8_ncpy(fl + _FLIST.name, fli + FLINFO.path, 4096 / 1);
        st = filesel + FILESEL.fbase;
        while (true) {
            cur = ld32(st);
            if (cur == 0) {
                break;
            }
            if (Integer.compareUnsigned(ld32(fl + _FLIST.isdir), ld32(cur + _FLIST.isdir)) > 0) {
                break;
            }
            if (ld32(fl + _FLIST.isdir) == ld32(cur + _FLIST.isdir) && Milstr.milutf8_cmp(fl + _FLIST.name, cur + _FLIST.name) < 0) {
                break;
            }
            st = cur + _FLIST.next;
        }
        st32(fl + _FLIST.next, ld32(st));
        st32(st, fl);
        return Common_h.SUCCESS;
    }

    public static int checkext(int path, int ext) {
        int p = 0;
        if (ext == 0) {
            return 1 == 1 ? 1 : 0;
        }
        p = Dosio.file_getext(path);
        while (lds8(ext) != 0) {
            if (Milstr.milutf8_cmp(p, ext) == 0) {
                return 1 == 1 ? 1 : 0;
            }
            ext += (Libc.strlen(ext) + 1);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void dlgsetlist() {
        final int fp = enter(4192);
        int flist = 0;
        int flh = 0;
        final int fli = fp + 0;
        int append = 0;
        int fl = 0;
        final int prm = fp + 4180;
        Menudlg.menudlg_msg(Menudlg_h.DMSG_ITEMRESET, DID_FLIST, 0);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_FOLDER, Dosio.file_getname(filesel + FILESEL.path));
        Lstarray.listarray_destroy(ld32(filesel + FILESEL.flist));
        flist = Lstarray.listarray_new(_FLIST.SIZEOF, 64);
        st32(filesel + FILESEL.flist, flist);
        st32(filesel + FILESEL.fbase, 0);
        flh = Dosio.file_list1st(filesel + FILESEL.path, fli);
        if (flh != 0) {
            do {
                append = 1 == 0 ? 1 : 0;
                if (!(Libc.strcmp(fli + FLINFO.path, s_0) == 0 || Libc.strcmp(fli + FLINFO.path, s_1) == 0)) {
                    if ((ld32(fli + FLINFO.attr) & 0x10) != 0) {
                        append = 1 == 1 ? 1 : 0;
                    } else if ((ld32(fli + FLINFO.attr) & 0x08) == 0) {
                        append = checkext(fli + FLINFO.path, ld32(filesel + FILESEL.ext));
                    }
                }
                if (append != 0) {
                    if (fappend(flist, fli) != Common_h.SUCCESS) {
                        break;
                    }
                }
            } while (Dosio.file_listnext(flh, fli) == Common_h.SUCCESS);
            Dosio.file_listclose(flh);
        }
        st16(prm + ITEMEXPRM.pos, 0);
        fl = ld32(filesel + FILESEL.fbase);
        while (fl != 0) {
            Menudlg.menudlg_msg(Menudlg_h.DMSG_ITEMAPPEND, DID_FLIST, 0);
            st16(prm + ITEMEXPRM.icon, ld32(fl + _FLIST.isdir) != 0 ? Menuicon_h.MICON_FOLDER : Menuicon_h.MICON_FILE);
            st32(prm + ITEMEXPRM.str, fl + _FLIST.name);
            Menudlg.menudlg_msg(Menudlg_h.DMSG_ITEMSETEX, DID_FLIST, prm);
            fl = ld32(fl + _FLIST.next);
            st16(prm + ITEMEXPRM.pos, ldu16(prm + ITEMEXPRM.pos) + 1 & 0xffff);
        }
        leave(fp + 4192);
    }

    public static void dlginit() {
        Menudlg.menudlg_appends(res_fs, 10 * MENUPRM.SIZEOF / MENUPRM.SIZEOF);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETICON, DID_PARENT, Menuicon_h.MICON_FOLDERPARENT);
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_FILE, Dosio.file_getname(filesel + FILESEL.path));
        Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_FILTER, ld32(filesel + FILESEL.filter));
        Dosio.file_cutname(filesel + FILESEL.path);
        Dosio.file_cutseparator(filesel + FILESEL.path);
        dlgsetlist();
    }

    public static int dlgupdate() {
        int fl = 0;
        fl = getflist(Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_FLIST, 0));
        if (fl == 0) {
            return 1 == 0 ? 1 : 0;
        }
        Dosio.file_setseparator(filesel + FILESEL.path, 4096 / 1);
        Dosio.file_catname(filesel + FILESEL.path, fl + _FLIST.name, 4096 / 1);
        if (ld32(fl + _FLIST.isdir) != 0) {
            dlgsetlist();
            Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_FILE, 0);
            return 1 == 0 ? 1 : 0;
        } else {
            st8(filesel + FILESEL.result, 1 == 1 ? 1 : 0);
            return 1 == 1 ? 1 : 0;
        }
    }

    public static void dlgflist() {
        int fl = 0;
        fl = getflist(Menudlg.menudlg_msg(Menudlg_h.DMSG_GETVAL, DID_FLIST, 0));
        if (fl != 0 && ld32(fl + _FLIST.isdir) == 0) {
            Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_FILE, fl + _FLIST.name);
        }
    }

    public static int dlgcmd(int msg, int id, int param) {
        switch (msg) {
        case Menudlg_h.DLGMSG_CREATE:
            dlginit();
            break;
        case Menudlg_h.DLGMSG_COMMAND:
            switch (id) {
            case Menubase_h.DID_OK:
                if (dlgupdate() != 0) {
                    Menubase.menubase_close();
                }
                break;
            case Menubase_h.DID_CANCEL:
                Menubase.menubase_close();
                break;
            case DID_PARENT:
                Dosio.file_cutname(filesel + FILESEL.path);
                Dosio.file_cutseparator(filesel + FILESEL.path);
                dlgsetlist();
                Menudlg.menudlg_msg(Menudlg_h.DMSG_SETTEXT, DID_FILE, 0);
                break;
            case DID_FLIST:
                if (param != 0) {
                    return dlgcmd(Menudlg_h.DLGMSG_COMMAND, Menubase_h.DID_OK, 0);
                } else {
                    dlgflist();
                }
                break;
            }
            break;
        case Menudlg_h.DLGMSG_CLOSE:
            Menubase.menubase_close();
            break;
        case Menudlg_h.DLGMSG_DESTROY:
            Lstarray.listarray_destroy(ld32(filesel + FILESEL.flist));
            st32(filesel + FILESEL.flist, 0);
            break;
        }
        return 0;
    }

    public static int selectfile(int prm, int path, int size, int def) {
        int title = 0;
        Soundmng.soundmng_stop();
        Libc.memset(filesel, 0, FILESEL.SIZEOF);
        if (def != 0 && lds8(def) != 0) {
            Milstr.milutf8_ncpy(filesel + FILESEL.path, def, 4096 / 1);
        } else {
            Milstr.milutf8_ncpy(filesel + FILESEL.path, Dosio.file_getcd(Strres.str_null), 4096 / 1);
            Dosio.file_cutname(filesel + FILESEL.path);
        }
        title = 0;
        if (prm != 0) {
            title = ld32(prm + FSELPRM.title);
            st32(filesel + FILESEL.filter, ld32(prm + FSELPRM.filter));
            st32(filesel + FILESEL.ext, ld32(prm + FSELPRM.ext));
        }
        Menudlg.menudlg_create(DLGFS_WIDTH, DLGFS_HEIGHT, title, fp_dlgcmd);
        Menubase.menubase_modalproc();
        Soundmng.soundmng_play();
        if (ldu8(filesel + FILESEL.result) != 0) {
            Milstr.milutf8_ncpy(path, filesel + FILESEL.path, size);
            return 1 == 1 ? 1 : 0;
        } else {
            return 1 == 0 ? 1 : 0;
        }
    }

    public static void filesel_fdd(int drv) {
        final int fp = enter(4096);
        final int path = fp + 0;
        if (drv < 4) {
            if (selectfile(fddprm, path, 4096 / 1, Fddfile.fdd_diskname(drv)) != 0) {
                Diskdrv.diskdrv_setfddex(drv, path, Common_h.FTYPE_NONE, 0);
            }
        }
        leave(fp + 4096);
    }

    public static void filesel_hdd(int drv) {
        final int fp = enter(4096);
        int num = 0;
        int p = 0;
        int prm = 0;
        final int path = fp + 0;
        num = drv & 0x0f;
        p = 0;
        prm = 0;
        if ((drv & 0x20) == 0) {
            // SASI/IDE
            if (Integer.compareUnsigned(num, 2) < 0) {
                p = Pccore.np2cfg + NP2CFG.sasihdd + num * 4096;
                if (Sxsihdd_nvl.nvl_check() != 0) {
                    Libc.strcat(sasiext, s_2);
                }
                // SUPPORT_NVL_IMAGES
                prm = sasiprm;
            }
            if (num == 2) {
                p = Pccore.np2cfg + NP2CFG.sasihdd + num * 4096;
                prm = cdprm;
            }
        } else {
            // SCSI
            if (Integer.compareUnsigned(num, 4) < 0) {
                p = Pccore.np2cfg + NP2CFG.scsihdd + num * 4096;
                prm = scsiprm;
            }
        }
        if (prm != 0 && selectfile(prm, path, 4096 / 1, p) != 0) {
            Diskdrv.diskdrv_setsxsi(drv, path);
        }
        leave(fp + 4096);
    }
}
