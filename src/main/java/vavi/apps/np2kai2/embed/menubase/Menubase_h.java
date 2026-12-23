// ported from np2kai: embed/menubase/menubase.h

package vavi.apps.np2kai2.embed.menubase;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menubase.h
 */
@SuppressWarnings("unused")
public final class Menubase_h {

    private Menubase_h() {}

    public static final int MENU_DISABLE = 1;
    public static final int MENU_GRAY = 2;
    public static final int MENU_CHECKED = 4;
    public static final int MENU_SEPARATOR = 8;
    public static final int MENU_REDRAW = 4096;
    public static final int MENU_NOSEND = 8192;
    public static final int MENU_TABSTOP = 16384;
    public static final int MENU_DELETED = 32768;
    public static final int MENU_STYLE = 4080;
    public static final int DID_STATIC = 0;
    public static final int DID_OK = 1;
    public static final int DID_CANCEL = 2;
    public static final int DID_ABORT = 3;
    public static final int DID_RETRY = 4;
    public static final int DID_IGNORE = 5;
    public static final int DID_YES = 6;
    public static final int DID_NO = 7;
    public static final int DID_APPLY = 8;
    public static final int DID_USER = 9;
    public static final int SID_CAPTION = 32765;
    public static final int SID_MINIMIZE = 32766;
    public static final int SID_CLOSE = 32767;
}
