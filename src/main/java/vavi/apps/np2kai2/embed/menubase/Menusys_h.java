// ported from np2kai: embed/menubase/menusys.h

package vavi.apps.np2kai2.embed.menubase;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menusys.h
 */
@SuppressWarnings("unused")
public final class Menusys_h {

    private Menusys_h() {}

    public static final int MENUSYS_MAX = 8;
    public static final int SMSG_SETHIDE = 0;
    public static final int SMSG_GETHIDE = 1;
    public static final int SMSG_SETENABLE = 2;
    public static final int SMSG_GETENABLE = 3;
    public static final int SMSG_SETCHECK = 4;
    public static final int SMSG_GETCHECK = 5;
    public static final int SMSG_SETTEXT = 6;
    public static final int MENUS_POPUP = 16;
    public static final int MENUS_SYSTEM = 32;
    public static final int MENUS_MINIMIZE = 48;
    public static final int MENUS_CLOSE = 64;
    public static final int MENUS_CTRLMASK = 112;
    public static final int MENUSTYLE_BOTTOM = 1;
}
