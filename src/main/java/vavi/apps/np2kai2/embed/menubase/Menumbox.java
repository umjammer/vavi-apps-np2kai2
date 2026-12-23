// ported from np2kai: embed/menubase/menumbox.c

package vavi.apps.np2kai2.embed.menubase;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Fontmng;
import vavi.apps.np2kai2.struct.MBOX;
import vavi.apps.np2kai2.struct.MENUBASE;
import vavi.apps.np2kai2.struct.POINT_T;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menumbox.c
 */
@SuppressWarnings("unused")
public final class Menumbox {

    private Menumbox() {}

    public static final int mbox = alloc(MBOX.SIZEOF, 4);
    public static final int menumbox_txt = alloc(28, 4);
    public static final int b_res = alloc(24, 4);

    public static final int fp_mbox_cmd = fn((Fn.I_III) Menumbox::mbox_cmd);

    /** initial values of the static data */
    public static void init_() {
        init32(menumbox_txt, Menures.mstr_ok, Menures.mstr_cancel, Menures.mstr_abort, Menures.mstr_retry, Menures.mstr_ignore, Menures.mstr_yes, Menures.mstr_no);
        init8(b_res, 1, Menubase_h.DID_OK);
        init8(b_res + 4, 2, Menubase_h.DID_OK, Menubase_h.DID_CANCEL);
        init8(b_res + 8, 3, Menubase_h.DID_ABORT, Menubase_h.DID_RETRY, Menubase_h.DID_IGNORE);
        init8(b_res + 12, 3, Menubase_h.DID_YES, Menubase_h.DID_NO, Menubase_h.DID_CANCEL);
        init8(b_res + 16, 2, Menubase_h.DID_YES, Menubase_h.DID_NO);
        init8(b_res + 20, 2, Menubase_h.DID_RETRY, Menubase_h.DID_NO);
    }

    public static int setmboxitem(int mb, int str, int type) {
        final int fp = enter(16);
        int dst = 0;
        int rem = 0;
        int w = 0;
        final int work = fp + 0;
        int width = 0;
        final int pt = fp + 4;
        int leng = 0;
        L2: {
            L1: {
                if (mb == 0) {
                    break L2;
                }
                Libc.memset(mb, 0, MBOX.SIZEOF);
                if (str == 0) {
                    break L1;
                }
                if ((type & 0xf) >= 6) {
                    type &= ~0x0f;
                }
                st32(mb + MBOX.type, type);
                width = Menudeco_inc.MENUMBOX_WIDTH - (Menudeco_inc.MENUMBOX_SX + Menudeco_inc.MENUMBOX_PXTEXT + Menudeco_inc.MENUMBOX_LXTEXT);
                if ((ld32(mb + MBOX.type) & 0xf0) != 0) {
                    width -= Menudeco_inc.MENUMBOX_CXICON;
                }
                dst = 0;
                rem = 0;
                w = 0;
                while (true) {
                    leng = Milstr.milutf8_charsize(str);
                    if (leng == 0) {
                        break;
                    }
                    if (lds8(str) >= 0 && lds8(str) < 0x20) {
                        if (lds8(str) == 10) {
                            dst = mb + MBOX.string + ld32(mb + MBOX.lines) * 128;
                            st32(mb + MBOX.lines, ld32(mb + MBOX.lines) + 1);
                            if (ld32(mb + MBOX.lines) >= Menudeco_inc.MENUMBOX_MAXLINE) {
                                break;
                            }
                            rem = 128 / 1 - 1;
                            if (ld32(mb + MBOX.width) < w) {
                                st32(mb + MBOX.width, w);
                            }
                            w = 0;
                        }
                    } else {
                        Libc.memcpy(work, str, leng * 1);
                        st8(work + leng, 0);
                        Fontmng.fontmng_getsize(ld32(Menubase.menubase + MENUBASE.font), work, pt);
                        if (rem < leng || w + ld32(pt + POINT_T.x) > width) {
                            dst = mb + MBOX.string + ld32(mb + MBOX.lines) * 128;
                            st32(mb + MBOX.lines, ld32(mb + MBOX.lines) + 1);
                            if (ld32(mb + MBOX.lines) >= Menudeco_inc.MENUMBOX_MAXLINE) {
                                break;
                            }
                            rem = 128 / 1 - 1;
                            if (ld32(mb + MBOX.width) < w) {
                                st32(mb + MBOX.width, w);
                            }
                            w = 0;
                        }
                        w += ld32(pt + POINT_T.x);
                        Libc.memcpy(dst, str, leng * 1);
                        dst += leng;
                        rem -= leng;
                    }
                    str += leng;
                }
                if (ld32(mb + MBOX.width) < w) {
                    st32(mb + MBOX.width, w);
                }
            }
            st32(mb + MBOX.width, ld32(mb + MBOX.width) + (Menudeco_inc.MENUMBOX_SX + Menudeco_inc.MENUMBOX_PXTEXT + Menudeco_inc.MENUMBOX_LXTEXT));
            Fontmng.fontmng_getsize(ld32(Menubase.menubase + MENUBASE.font), Menures.mstr_fontcheck, pt);
            st32(mb + MBOX.fontsize, ld32(pt + POINT_T.y));
            st32(mb + MBOX.height, ld32(mb + MBOX.lines) * ld32(mb + MBOX.fontsize));
            if ((ld32(mb + MBOX.type) & 0xf0) != 0) {
                st32(mb + MBOX.width, ld32(mb + MBOX.width) + Menudeco_inc.MENUMBOX_CXICON);
                if (ld32(mb + MBOX.height) < Menudeco_inc.MENUMBOX_CYICON) {
                    st32(mb + MBOX.height, Menudeco_inc.MENUMBOX_CYICON);
                }
            }
            st32(mb + MBOX.height, ld32(mb + MBOX.height) + (Menudeco_inc.MENUMBOX_SY + Menudeco_inc.MENUMBOX_SYBTN + Menudeco_inc.MENUMBOX_CYBTN + Menudeco_inc.MENUMBOX_LYBTN));
            width = ldu8(b_res + (ld32(mb + MBOX.type) & 0x0f) * 4);
            width *= Menudeco_inc.MENUMBOX_CXBTN + Menudeco_inc.MENUMBOX_PXBTN;
            width += Menudeco_inc.MENUMBOX_SXBTN * 2 - Menudeco_inc.MENUMBOX_PXBTN;
            if (ld32(mb + MBOX.width) < width) {
                st32(mb + MBOX.width, width);
            }
            leave(fp + 16);
            return Common_h.SUCCESS;
        }
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static void mbox_open(int mb) {
        int posy = 0;
        int posx = 0;
        int btn = 0;
        int cnt = 0;
        int btnid = 0;
        posx = Menudeco_inc.MENUMBOX_SX + Menudeco_inc.MENUMBOX_PXTEXT;
        posy = 0;
        if ((ld32(mb + MBOX.type) & 0xf0) != 0) {
            Menudlg.menudlg_append(Menudlg_h.DLGTYPE_ICON, 0, 0, ld32(mb + MBOX.type) >>> 4 & 0xf, Menudeco_inc.MENUMBOX_SX, Menudeco_inc.MENUMBOX_SY, Menudeco_inc.MENUMBOX_SZICON, Menudeco_inc.MENUMBOX_SZICON);
            posx += Menudeco_inc.MENUMBOX_CXICON;
            posy = Menudeco_inc.MENUMBOX_CYICON - ld32(mb + MBOX.lines) * ld32(mb + MBOX.fontsize);
        }
        if (posy > 0) {
            posy /= 2;
            posy += Menudeco_inc.MENUMBOX_SY;
        } else {
            posy = Menudeco_inc.MENUMBOX_SY;
        }
        cnt = 0;
        while (cnt < ld32(mb + MBOX.lines)) {
            Menudlg.menudlg_append(Menudlg_h.DLGTYPE_LTEXT, 0, 0, mb + MBOX.string + cnt * 128, posx, posy, ld32(mb + MBOX.width) - posx, ld32(mb + MBOX.fontsize));
            posy += ld32(mb + MBOX.fontsize);
            cnt++;
        }
        cnt = ld32(mb + MBOX.type) & 0x0f;
        if (cnt >= 6) {
            cnt = 0;
        }
        btn = b_res + cnt * 4;
        cnt = ldu8(btn++);
        posy = ld32(mb + MBOX.height) - (Menudeco_inc.MENUMBOX_CYBTN + Menudeco_inc.MENUMBOX_LYBTN);
        posx = ld32(mb + MBOX.width);
        posx -= (Menudeco_inc.MENUMBOX_CXBTN + Menudeco_inc.MENUMBOX_PXBTN) * cnt - Menudeco_inc.MENUMBOX_PXBTN;
        posx >>= 1;
        while (cnt != 0) {
            cnt--;
            btnid = ldu8(btn++);
            Menudlg.menudlg_append(Menudlg_h.DLGTYPE_BUTTON, btnid & 0xffff, 0, ld32(menumbox_txt + (btnid - 1) * 4), posx, posy, Menudeco_inc.MENUMBOX_CXBTN, Menudeco_inc.MENUMBOX_CYBTN);
            posx += Menudeco_inc.MENUMBOX_CXBTN + Menudeco_inc.MENUMBOX_PXBTN;
        }
    }

    public static int mbox_cmd(int msg, int id, int param) {
        int mb = 0;
        switch (msg) {
        case Menudlg_h.DLGMSG_CREATE:
            mb = mbox;
            mbox_open(mb);
            break;
        case Menudlg_h.DLGMSG_COMMAND:
            switch (id) {
            case Menubase_h.DID_OK:
            case Menubase_h.DID_CANCEL:
            case Menubase_h.DID_ABORT:
            case Menubase_h.DID_RETRY:
            case Menubase_h.DID_IGNORE:
            case Menubase_h.DID_YES:
            case Menubase_h.DID_NO:
                mb = mbox;
                st32(mb + MBOX.ret, id);
                Menubase.menubase_close();
                break;
            }
            break;
        case Menudlg_h.DLGMSG_CLOSE:
            Menubase.menubase_close();
            break;
        }
        return 0;
    }

    public static int menumbox(int string, int title, int type) {
        int mb = 0;
        mb = mbox;
        if (setmboxitem(mb, string, type) == Common_h.SUCCESS) {
            Menudlg.menudlg_create(ld32(mb + MBOX.width), ld32(mb + MBOX.height), title, fp_mbox_cmd);
            Menubase.menubase_modalproc();
            return ld32(mb + MBOX.ret);
        } else {
            return 0;
        }
    }
}
