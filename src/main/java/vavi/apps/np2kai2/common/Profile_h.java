// ported from np2kai: common/profile.h

package vavi.apps.np2kai2.common;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * profile.h
 */
@SuppressWarnings("unused")
public final class Profile_h {

    private Profile_h() {}

    public static final int PFILEH_READONLY = 1;
    public static final int PFILEH_MODIFY = 2;
    public static final int PFTYPE_STR = 0;
    public static final int PFTYPE_BOOL = 1;
    public static final int PFTYPE_BITMAP = 2;
    public static final int PFTYPE_BIN = 3;
    public static final int PFTYPE_SINT8 = 4;
    public static final int PFTYPE_SINT16 = 5;
    public static final int PFTYPE_SINT32 = 6;
    public static final int PFTYPE_SINT64 = 7;
    public static final int PFTYPE_UINT8 = 8;
    public static final int PFTYPE_UINT16 = 9;
    public static final int PFTYPE_UINT32 = 10;
    public static final int PFTYPE_UINT64 = 11;
    public static final int PFTYPE_HEX8 = 12;
    public static final int PFTYPE_HEX16 = 13;
    public static final int PFTYPE_HEX32 = 14;
    public static final int PFTYPE_USER = 15;
    public static final int PFTYPE_MASK = 255;
    public static final int PFFLAG_RO = 256;
    public static final int PFFLAG_MAX = 512;
    public static final int PFFLAG_AND = 1024;
}
