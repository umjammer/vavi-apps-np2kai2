// ported from np2kai: sdl/ini.h

package vavi.apps.np2kai2.sdl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ini.h
 */
@SuppressWarnings("unused")
public final class Ini_h {

    private Ini_h() {}

    public static final int INITYPE_STR = 0;
    public static final int INITYPE_BOOL = 1;
    public static final int INITYPE_BITMAP = 2;
    public static final int INITYPE_ARGU32 = 3;
    public static final int INITYPE_ARGS16 = 4;
    public static final int INITYPE_ARGH8 = 5;
    public static final int INITYPE_SINT8 = 6;
    public static final int INITYPE_SINT16 = 7;
    public static final int INITYPE_SINT32 = 8;
    public static final int INITYPE_SINT64 = 9;
    public static final int INITYPE_UINT8 = 10;
    public static final int INITYPE_UINT16 = 11;
    public static final int INITYPE_UINT32 = 12;
    public static final int INITYPE_UINT64 = 13;
    public static final int INITYPE_HEX8 = 14;
    public static final int INITYPE_HEX16 = 15;
    public static final int INITYPE_HEX32 = 16;
    public static final int INITYPE_HEX64 = 17;
    public static final int INITYPE_BYTE3 = 18;
    public static final int INITYPE_KB = 19;
    public static final int INITYPE_USER = 20;
    public static final int INITYPE_SNDDRV = 21;
    public static final int INITYPE_INTERP = 22;
    public static final int INITYPE_MASK = 255;
    public static final int INIFLAG_RO = 256;
    public static final int INIFLAG_MAX = 512;
    public static final int INIFLAG_AND = 1024;
}
