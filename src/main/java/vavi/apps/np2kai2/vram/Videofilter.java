// ported from np2kai: vram/videofilter.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Scrnmng_h;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct.VFE_Base_t;
import vavi.apps.np2kai2.struct.VFE_DDown_t;
import vavi.apps.np2kai2.struct.VFE_Gamma_t;
import vavi.apps.np2kai2.struct.VFE_Grey_t;
import vavi.apps.np2kai2.struct.VFE_HSVSmooth_t;
import vavi.apps.np2kai2.struct.VFE_MaxParam_t;
import vavi.apps.np2kai2.struct.VFE_RGBSmooth_t;
import vavi.apps.np2kai2.struct.VFE_RotateH_t;
import vavi.apps.np2kai2.struct.VFE_t;
import vavi.apps.np2kai2.struct.VF_CalcSample_t;
import vavi.apps.np2kai2.struct.VF_Dot_t;
import vavi.apps.np2kai2.struct.VF_Dot_t_anon;
import vavi.apps.np2kai2.struct.VF_Mng_t;
import vavi.apps.np2kai2.struct.VF_Palette_t;
import vavi.apps.np2kai2.struct.VF_Palette_t_anon;
import vavi.apps.np2kai2.struct.VF_Palette_t_anon_2;
import vavi.apps.np2kai2.struct.VF_Palette_t_anon_2_anon;
import vavi.apps.np2kai2.struct.VF_Palette_t_anon_anon_2;
import vavi.apps.np2kai2.struct.VF_Profile_t;
import vavi.apps.np2kai2.struct.VF_WorkDot_t;
import vavi.apps.np2kai2.struct.VF_WorkDot_t_anon;
import vavi.apps.np2kai2.struct.VF_WorkDot_t_anon_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * videofilter.c
 */
@SuppressWarnings("unused")
public final class Videofilter {

    private Videofilter() {}

    public static final int VF_COLOR_TRANSPARENT = 33554432;
    public static final int VF_COLOR_OUTOFRANGE = 33554433;
    public static final int VFE98_TYPE_THRU = 0;
    public static final int VFE98_TYPE_TOPALLET = 1;
    public static final int VFE98_TYPE_SWAP = 2;
    public static final int VFE98_TYPE_TORGB = 3;
    public static final int VFE98_TYPE_TOHSV = 4;
    public static final int VFE_TYPE_THRU = 0;
    public static final int VFE_TYPE_NP = 1;
    public static final int VFE_TYPE_DDOWN = 2;
    public static final int VFE_TYPE_GREY = 3;
    public static final int VFE_TYPE_GAMMA = 4;
    public static final int VFE_TYPE_ROTATEH = 5;
    public static final int VFE_TYPE_HSVSMOOTH = 6;
    public static final int VFE_TYPE_RGBSMOOTH = 7;
    public static final int VFE_TYPE_END = 8;

    public static int hVFMng1;
    public static final int m_atPalette = alloc(256 * VF_Palette_t.SIZEOF, 4);

    public static void RGBtoHSV_d(int pu16H, int pu8S, int pu8V, int u8R, int u8G, int u8B) {
        int i16H = 0;
        int u8D = 0;
        // if(!pu16H || !pu8S || !pu8V) {
        // return;
        // }
        if (u8R == u8G && u8R == u8B) {
            i16H = 0;
            st8(pu8S, 0);
            st8(pu8V, u8R);
        } else if (u8R >= u8G && u8R >= u8B) {
            if (u8B >= u8G) {
                u8D = u8R - u8G & 0xff;
                i16H = (short) (60 * (u8G - u8B) / u8D);
            } else {
                u8D = u8R - u8B & 0xff;
                i16H = (short) (60 * (u8G - u8B) / u8D);
            }
            st8(pu8S, u8D * 255 / u8R & 0xff);
            st8(pu8V, u8R);
        } else if (u8G >= u8R && u8G >= u8B) {
            if (u8R >= u8B) {
                u8D = u8G - u8B & 0xff;
                i16H = (short) (60 * (u8B - u8R) / u8D + 120);
            } else {
                u8D = u8G - u8R & 0xff;
                i16H = (short) (60 * (u8B - u8R) / u8D + 120);
            }
            st8(pu8S, u8D * 255 / u8G & 0xff);
            st8(pu8V, u8G);
        } else {
            if (u8G >= u8R) {
                u8D = u8B - u8R & 0xff;
                i16H = (short) (60 * (u8R - u8G) / u8D + 240);
            } else {
                u8D = u8B - u8G & 0xff;
                i16H = (short) (60 * (u8R - u8G) / u8D + 240);
            }
            st8(pu8S, u8D * 255 / u8B & 0xff);
            st8(pu8V, u8B);
        }
        if (i16H < 0) {
            i16H = (short) (i16H + 360);
        }
        st16(pu16H, i16H & 0xffff);
    }

    public static int RGBtoHSV(int u32RGB) {
        final int fp = enter(16);
        int u8R = (u32RGB & 0x00FF0000) >> 16;
        int u8G = (u32RGB & 0x0000FF00) >> 8;
        int u8B = u32RGB & 0x000000FF;
        final int u16H_p = fp + 0;
        final int u8S_p = fp + 4;
        final int u8V_p = fp + 8;
        RGBtoHSV_d(u16H_p, u8S_p, u8V_p, u8R, u8G, u8B);
        return leave(fp + 16, ldu8(u8V_p) | ldu8(u8S_p) << 8 | lds16(u16H_p) << 16);
    }

    public static void HSVtoRGB_d(int pu8R, int pu8G, int pu8B, int u16H, int u8S, int u8V) {
        int u16UseH = u16H;
        int u8Min = u8V - u8S * u8V / 255 & 0xff;
        int u8R = 0;
        int u8G = 0;
        int u8B = 0;
        // normalize hue without an expensive modulo for the common case
        if (u16UseH >= 360) {
            if (u16UseH < 720) {
                u16UseH = u16UseH - 360 & 0xffff;
            } else {
                u16UseH = u16UseH % 360;
            }
        }
        // if(!pu8R || !pu8G || !pu8B) {
        // return;
        // }
        if (u16UseH < 60) {
            st8(pu8R, u8V);
            st8(pu8G, u16UseH * (u8V - u8Min) / 60 + u8Min & 0xff);
            st8(pu8B, u8Min);
        } else if (u16UseH >= 60 && u16UseH < 120) {
            st8(pu8R, (120 - u16UseH) * (u8V - u8Min) / 60 + u8Min & 0xff);
            st8(pu8G, u8V);
            st8(pu8B, u8Min);
        } else if (u16UseH >= 120 && u16UseH < 180) {
            st8(pu8R, u8Min);
            st8(pu8G, u8V);
            st8(pu8B, (u16UseH - 120) * (u8V - u8Min) / 60 + u8Min & 0xff);
        } else if (u16UseH >= 180 && u16UseH < 240) {
            st8(pu8R, u8Min);
            st8(pu8G, (240 - u16UseH) * (u8V - u8Min) / 60 + u8Min & 0xff);
            st8(pu8B, u8V);
        } else if (u16UseH >= 240 && u16UseH < 300) {
            st8(pu8R, (u16UseH - 240) * (u8V - u8Min) / 60 + u8Min & 0xff);
            st8(pu8G, u8Min);
            st8(pu8B, u8V);
        } else if (u16UseH >= 300 && u16UseH < 360) {
            st8(pu8R, u8V);
            st8(pu8G, u8Min);
            st8(pu8B, (360 - u16UseH) * (u8V - u8Min) / 60 + u8Min & 0xff);
        }
    }

    public static int HSVtoRGB(int u32HSV) {
        final int fp = enter(16);
        int u16H = (u32HSV & 0x01FF0000) >> 16;
        int u8S = (u32HSV & 0x0000FF00) >> 8;
        int u8V = u32HSV & 0x000000FF;
        final int u8R_p = fp + 0;
        final int u8G_p = fp + 4;
        final int u8B_p = fp + 8;
        HSVtoRGB_d(u8R_p, u8G_p, u8B_p, u16H, u8S, u8V);
        return leave(fp + 16, ldu8(u8B_p) | ldu8(u8G_p) << 8 | ldu8(u8R_p) << 16);
    }

    public static void RGBtoXYZ_d(int pu8X, int pu8Y, int pu8Z, int u8R, int u8G, int u8B) {
        // if(!pu8X || !pu8Y || !pu8Z) {
        // return;
        // }
        // 0.4887180  0.3106803  0.2006017
        // 0.1762044  0.8129847  0.0108109
        // 0.0000000  0.0102048  0.9897952
        st8(pu8X, (488718 * u8R + 310680 * u8G + 200601 * u8B) / 1000000);
        st8(pu8Y, (176204 * u8R + 812984 * u8G + 10810 * u8B) / 1000000);
        st8(pu8Z, (0 * u8R + 10204 * u8G + 989795 * u8B) / 1000000);
    }

    public static int RGBtoXYZ(int u32RGB) {
        final int fp = enter(16);
        int u8R = (u32RGB & 0x00FF0000) >> 16;
        int u8G = (u32RGB & 0x0000FF00) >> 8;
        int u8B = u32RGB & 0x000000FF;
        final int u8X_p = fp + 0;
        final int u8Y_p = fp + 4;
        final int u8Z_p = fp + 8;
        RGBtoHSV_d(u8X_p, u8Y_p, u8Z_p, u8R, u8G, u8B);
        return leave(fp + 16, ldu8(u8Z_p) | ldu8(u8Y_p) << 8 | lds16(u8X_p) << 16);
    }

    public static int XYZtoRGB_d(int pu8R, int pu8G, int pu8B, int u8X, int u8Y, int u8Z) {
        // if(!pu8R || !pu8G || !pu8B) {
        // return;
        // }
        // 2.3706743 -0.9000405 -0.4706338
        // -0.5138850  1.4253036  0.0885814
        // 0.0052982 -0.0146949  1.0093968
        st8(pu8R, (2370674 * u8X - 900040 * u8Y - 470633 * u8Z) / 1000000 & 0xff);
        st8(pu8G, (1425303 * u8Y - 513885 * u8X + 88581 * u8Z) / 1000000 & 0xff);
        st8(pu8B, (5298 * u8X - 14684 * u8Y + 1009396 * u8Z) / 1000000 & 0xff);
        return 0;
    }

    public static int XYZtoRGB(int u32XYZ) {
        final int fp = enter(16);
        int u8X = u32XYZ & 0x000000FF;
        int u8Y = (u32XYZ & 0x0000FF00) >> 8;
        int u8Z = (u32XYZ & 0x00FF0000) >> 16;
        final int u8R_p = fp + 0;
        final int u8G_p = fp + 4;
        final int u8B_p = fp + 8;
        XYZtoRGB_d(u8R_p, u8G_p, u8B_p, u8X, u8Y, u8Z);
        return leave(fp + 16, ldu8(u8B_p) | ldu8(u8G_p) << 8 | ldu8(u8R_p) << 16);
    }

    public static int VideoFilter_Init(int u16MaxWidth, int u16MaxHeight, int u8MaxRadius, int u8MaxSample) {
        int ptMng = 0;
        if (u16MaxWidth == 0 || u16MaxWidth < 640 || u16MaxHeight == 0 || u16MaxWidth < 480 || u8MaxRadius == 0 || u8MaxRadius < 5 || u8MaxSample == 0) {
            return 0;
        }
        ptMng = Libc.malloc(VF_Mng_t.SIZEOF);
        if (ptMng == 0) {
            return 0;
        }
        Libc.memset(ptMng, 0, VF_Mng_t.SIZEOF);
        st16(ptMng + VF_Mng_t.u16MaxWidth, u16MaxWidth);
        st16(ptMng + VF_Mng_t.u16MaxHeight, u16MaxHeight);
        st16(ptMng + VF_Mng_t.u16Width, 640);
        st16(ptMng + VF_Mng_t.u16Height, 480);
        st8(ptMng + VF_Mng_t.u8MaxRadius, u8MaxRadius);
        st8(ptMng + VF_Mng_t.u8WorkSize, u8MaxRadius * 2 & 0xff);
        st8(ptMng + VF_Mng_t.u8MaxSample, u8MaxSample);
        st32(ptMng + VF_Mng_t.ptBuffer, Libc.malloc(ldu16(ptMng + VF_Mng_t.u16MaxWidth) * ldu16(ptMng + VF_Mng_t.u16MaxHeight) * 2 * VF_Dot_t.SIZEOF));
        if (ld32(ptMng + VF_Mng_t.ptBuffer) == 0) {
            VideoFilter_Deinit(ptMng);
            return 0;
        }
        st32(ptMng + VF_Mng_t.pu8Dirty, Libc.malloc(u16MaxHeight));
        if (ld32(ptMng + VF_Mng_t.pu8Dirty) == 0) {
            VideoFilter_Deinit(ptMng);
            return 0;
        }
        st32(ptMng + VF_Mng_t.ptWork, Libc.malloc(ldu8(ptMng + VF_Mng_t.u8WorkSize) * ldu8(ptMng + VF_Mng_t.u8WorkSize) * VF_WorkDot_t.SIZEOF));
        if (ld32(ptMng + VF_Mng_t.ptWork) == 0) {
            VideoFilter_Deinit(ptMng);
            return 0;
        }
        st32(ptMng + VF_Mng_t.ptCalcSample, Libc.malloc(u8MaxSample * u8MaxSample * VF_CalcSample_t.SIZEOF));
        if (ld32(ptMng + VF_Mng_t.ptCalcSample) == 0) {
            VideoFilter_Deinit(ptMng);
            return 0;
        }
        VideoFilter_SetSize(ptMng, 640, 480);
        return ptMng;
    }

    public static void VideoFilter_Deinit(int hMng) {
        int ptMng = hMng;
        if (hMng == 0) {
            return;
        }
        if (ld32(ptMng + VF_Mng_t.ptBuffer) != 0) {
            Libc.free(ld32(ptMng + VF_Mng_t.ptBuffer));
        }
        if (ld32(ptMng + VF_Mng_t.pu8Dirty) != 0) {
            Libc.free(ld32(ptMng + VF_Mng_t.pu8Dirty));
        }
        if (ld32(ptMng + VF_Mng_t.ptWork) != 0) {
            Libc.free(ld32(ptMng + VF_Mng_t.ptWork));
        }
        if (ld32(ptMng + VF_Mng_t.ptCalcSample) != 0) {
            Libc.free(ld32(ptMng + VF_Mng_t.ptCalcSample));
        }
        Libc.free(ptMng);
    }

    public static void VideoFilterMng_LoadSetting(int hMng, int bEnable, int u8ProfileCount, int u8ProfileNo) {
        int ptMng = hMng;
        int u8UseProfileNo = u8ProfileNo;
        if (hMng == 0 || u8ProfileCount == 0) {
            return;
        }
        if (u8ProfileNo >= u8ProfileCount) {
            u8UseProfileNo = 0;
        }
        st8(ptMng + VF_Mng_t.bEnable, bEnable);
        st8(ptMng + VF_Mng_t.u8ProfileCount, u8ProfileCount);
        st8(ptMng + VF_Mng_t.u8SetProfileNo, u8UseProfileNo);
        st8(ptMng + VF_Mng_t.u8WorkSize, 0);
        st8(ptMng + VF_Mng_t.bWorkHSV, 1 == 0 ? 1 : 0);
        VideoFilter_SetSize(hMng, 640, 480);
    }

    public static void VideoFilter_LoadProfile(int hMng, int u8ProfileNo, int u8FilterCount, int u8OutputNo) {
        int ptMng = hMng;
        if (hMng == 0) {
            return;
        }
        if (u8ProfileNo >= ldu8(ptMng + VF_Mng_t.u8ProfileCount)) {
            return;
        }
        st8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8FilterCount, u8FilterCount);
        if (u8OutputNo < ldu8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8FilterCount)) {
            st8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8OutputNo, u8OutputNo);
        } else {
            st8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8OutputNo, 0);
        }
    }

    public static void VideoFilter_LoadFilter(int hMng, int u8ProfileNo, int u8FilterNo, int au32Param) {
        int ptMng = hMng;
        if (hMng == 0) {
            return;
        }
        if (u8ProfileNo >= ldu8(ptMng + VF_Mng_t.u8ProfileCount)) {
            return;
        }
        if (u8FilterNo < ldu8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8FilterCount)) {
            st8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + u8FilterNo * VFE_t.SIZEOF + VFE_t.tBase + VFE_Base_t.bEnable, ld32(au32Param) != 0 ? 1 : 0);
            st32(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + u8FilterNo * VFE_t.SIZEOF + VFE_t.tBase + VFE_Base_t.tType, ld32(au32Param + 4));
            Libc.memcpy(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + u8FilterNo * VFE_t.SIZEOF + VFE_t.tMaxParam + VFE_MaxParam_t.au32Param, au32Param + 8, 6 * 4);
            st8(ptMng + VF_Mng_t.bCalcSampleValid, 1 == 0 ? 1 : 0);
        }
    }

    public static void VideoFilterMng_SaveSetting(int hMng, int pbEnable, int pu8ProfileCount, int pu8ProfileNo) {
        int ptMng = hMng;
        if (hMng == 0 || pbEnable == 0 || pu8ProfileCount == 0 || pu8ProfileNo == 0) {
            return;
        }
        st8(pbEnable, ldu8(ptMng + VF_Mng_t.bEnable));
        st8(pu8ProfileCount, ldu8(ptMng + VF_Mng_t.u8ProfileCount));
        st8(pu8ProfileNo, ldu8(ptMng + VF_Mng_t.u8ProfileNo));
    }

    public static void VideoFilter_SaveProfile(int hMng, int pu8FilterCount, int pu8OutputNo, int u8ProfileNo) {
        int ptMng = hMng;
        if (hMng == 0 || pu8FilterCount == 0 || pu8OutputNo == 0) {
            return;
        }
        if (u8ProfileNo >= ldu8(ptMng + VF_Mng_t.u8ProfileCount)) {
            return;
        }
        st8(pu8FilterCount, ldu8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8FilterCount));
        st8(pu8OutputNo, ldu8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8OutputNo));
    }

    public static void VideoFilter_SaveFilter(int hMng, int au32Param, int u8ProfileNo, int u8FilterNo) {
        int ptMng = hMng;
        if (hMng == 0 || au32Param != 0) {
            return;
        }
        if (u8ProfileNo >= ldu8(ptMng + VF_Mng_t.u8ProfileCount)) {
            return;
        }
        if (ldu8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.u8FilterCount) != 0) {
            return;
        }
        st32(au32Param, ldu8(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + u8FilterNo * VFE_t.SIZEOF + VFE_t.tBase + VFE_Base_t.bEnable));
        st32(au32Param + 4, ld32(ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + u8FilterNo * VFE_t.SIZEOF + VFE_t.tBase + VFE_Base_t.tType));
        Libc.memcpy(au32Param + 8, ptMng + VF_Mng_t.atProfile + u8ProfileNo * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + u8FilterNo * VFE_t.SIZEOF + VFE_t.tMaxParam + VFE_MaxParam_t.au32Param, 6 * 4);
    }

    public static int VideoFilter_GetEnable(int hMng) {
        int ptMng = hMng;
        if (hMng == 0) {
            return 1 == 0 ? 1 : 0;
        }
        return ldu8(ptMng + VF_Mng_t.bEnable);
    }

    public static void VideoFilter_SetEnable(int hMng, int bEnable) {
        int ptMng = hMng;
        if (hMng == 0) {
            return;
        }
        st8(ptMng + VF_Mng_t.bEnable, bEnable != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int VideoFilter_GetProfileNo(int hMng) {
        int ptMng = hMng;
        if (hMng == 0) {
            return 1 == 0 ? 1 : 0;
        }
        return ldu8(ptMng + VF_Mng_t.u8SetProfileNo) != 0 ? 1 : 0;
    }

    public static void VideoFilter_SetProfileNo(int hMng, int u8ProfileNo) {
        int ptMng = hMng;
        if (hMng == 0) {
            return;
        }
        if (u8ProfileNo >= ldu8(ptMng + VF_Mng_t.u8ProfileCount)) {
            return;
        }
        st8(ptMng + VF_Mng_t.u8SetProfileNo, u8ProfileNo);
    }

    public static void VideoFilter_SetSize(int hMng, int u16Width, int u16Height) {
        int ptMng = hMng;
        if (hMng == 0) {
            return;
        }
        if (u16Width > ldu16(ptMng + VF_Mng_t.u16MaxWidth) || u16Height > ldu16(ptMng + VF_Mng_t.u16MaxHeight)) {
            return;
        }
        st16(ptMng + VF_Mng_t.u16Width, u16Width);
        st16(ptMng + VF_Mng_t.u16Height, u16Height);
        Libc.memset(ld32(ptMng + VF_Mng_t.ptBuffer), 0, ldu16(ptMng + VF_Mng_t.u16MaxWidth) * ldu16(ptMng + VF_Mng_t.u16MaxHeight) * VF_Dot_t.SIZEOF);
        Libc.memset(ld32(ptMng + VF_Mng_t.pu8Dirty), 1, ldu16(ptMng + VF_Mng_t.u16MaxHeight));
    }

    public static void VideoFilter_SetSrcRGB_d(int hMng, int u16X, int u16Y, int u8R, int u8G, int u8B) {
        int ptMng = hMng;
        int ptSrc = 0;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (u16X < ldu16(ptMng + VF_Mng_t.u16Width) && u16Y < ldu16(ptMng + VF_Mng_t.u16Height)) {
            st8(ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, u8R);
            st8(ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, u8G);
            st8(ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, u8B);
        }
    }

    public static void VideoFilter_SetSrcRGB(int hMng, int u16X, int u16Y, int u32RGB) {
        int ptMng = hMng;
        int ptSrc = 0;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (u16X < ldu16(ptMng + VF_Mng_t.u16Width) && u16Y < ldu16(ptMng + VF_Mng_t.u16Height)) {
            st32(ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF + VF_Dot_t.u32RGB, u32RGB);
        }
    }

    public static void VideoFilter_SetSrcHSV_d(int hMng, int u16X, int u16Y, int u16H, int u8S, int u8V) {
        int ptMng = hMng;
        int ptSrc = 0;
        int ptSrcPos = 0;
        int u16UseH = u16H % 360;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (u16X < ldu16(ptMng + VF_Mng_t.u16Width) && u16Y < ldu16(ptMng + VF_Mng_t.u16Height)) {
            ptSrcPos = ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF;
            HSVtoRGB_d(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, u16UseH, u8S, u8V);
        }
    }

    public static void VideoFilter_SetSrcHSV(int hMng, int u16X, int u16Y, int u32HSV) {
        int ptMng = hMng;
        int ptSrc = 0;
        int ptSrcPos = 0;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (u16X < ldu16(ptMng + VF_Mng_t.u16Width) && u16Y < ldu16(ptMng + VF_Mng_t.u16Height)) {
            ptSrcPos = ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF;
            HSVtoRGB_d(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, (u32HSV & 0x01FF0000) >> 16, (u32HSV & 0x0000FF00) >> 8, u32HSV & 0x000000FF);
        }
    }

    public static void VideoFilter_SetPalette(int bPalletEx) {
        int u16Color = 0;
        int u32Pallet = 0;
        Libc.memset(m_atPalette, 0, VF_Palette_t.SIZEOF * 256);
        if (bPalletEx != 0) {
            u32Pallet = Palettes_h.NP2PAL_GRPHEX;
        } else {
            u32Pallet = Palettes_h.NP2PAL_GRPH;
        }
        for (u16Color = 0; u16Color < 256; u16Color = u16Color + 1 & 0xffff) {
            st32(m_atPalette + u16Color * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.u32RGB, ld32(Palettes.np2_pal32 + (u16Color + u32Pallet) * RGB32.SIZEOF + RGB32.d));
            RGBtoHSV_d(m_atPalette + u16Color * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u16H, m_atPalette + u16Color * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u8S, m_atPalette + u16Color * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u8V, ldu8(Palettes.np2_pal32 + (u16Color + u32Pallet) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r), ldu8(Palettes.np2_pal32 + (u16Color + u32Pallet) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g), ldu8(Palettes.np2_pal32 + (u16Color + u32Pallet) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
        }
    }

    public static void VideoFilter_Import98(int hMng, int pu8VRAM, int pu8Dirty, int bPalletEx) {
        int ptMng = hMng;
        if (hMng == 0 || pu8VRAM == 0 || pu8Dirty == 0) {
            return;
        }
        // VideoFilter_SetSize(hMng, SURFACE_WIDTH, SURFACE_HEIGHT);
        st32(ptMng + VF_Mng_t.pu8VRAM, pu8VRAM);
        if (bPalletEx != 0) {
            st32(ptMng + VF_Mng_t.u32Pallet, Palettes_h.NP2PAL_GRPHEX);
        } else {
            st32(ptMng + VF_Mng_t.u32Pallet, Palettes_h.NP2PAL_GRPH);
        }
        VideoFilter_SetPalette(bPalletEx);
        Libc.memcpy(ld32(ptMng + VF_Mng_t.pu8Dirty), pu8Dirty, ldu16(ptMng + VF_Mng_t.u16Height));
        st32(ptMng + VF_Mng_t.pu8DirtyOrg, pu8Dirty);
    }

    public static void VideoFilter_Thru98(int hMng) {
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int ptSrc = 0;
        int ptYSrc = 0;
        int pu8YVRAMSrc = 0;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
            if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + u16Y) != 0) {
                ptYSrc = ptSrc + u16Y * ldu16(ptMng + VF_Mng_t.u16Width) * VF_Dot_t.SIZEOF;
                pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + u16Y * ldu16(ptMng + VF_Mng_t.u16Width);
                for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                    st8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8R));
                    st8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8G));
                    st8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8B));
                    ptYSrc += VF_Dot_t.SIZEOF;
                    pu8YVRAMSrc++;
                }
            }
        }
    }

    public static void VideoFilter_Import(int hMng, int pInputBuf, int u8InputBPP, int u16YAlign) {
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int pu8YInput = 0;
        int ptSrc = 0;
        int ptSrcPos = 0;
        if (hMng == 0 || pInputBuf == 0 || u8InputBPP == 0 || u16YAlign == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
            pu8YInput = pInputBuf + u16Y * u16YAlign;
            ptSrcPos = ptSrc + u16Y * ldu16(ptMng + VF_Mng_t.u16Width) * VF_Dot_t.SIZEOF;
            for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                switch (u8InputBPP) {
                case 16:
                    st8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, ldu16(pu8YInput) >> 11 & 0x1F);
                    st8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, ldu16(pu8YInput) >> 5 & 0x3F);
                    st8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, ldu16(pu8YInput) & 0x1F);
                    break;
                case 24:
                    st8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, ldu8(pu8YInput));
                    st8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, ldu8(pu8YInput + Scrnmng_h.RGB24_G));
                    st8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, ldu8(pu8YInput + Scrnmng_h.RGB24_B));
                    break;
                case 32:
                    st32(ptSrcPos + VF_Dot_t.u32RGB, ld32(pu8YInput));
                    break;
                }
                pu8YInput += u8InputBPP;
            }
        }
    }

    public static int VideoFilter_GetWidth(int hMng) {
        int ptMng = hMng;
        return hMng != 0 ? ldu16(ptMng + VF_Mng_t.u16Width) : 0;
    }

    public static int VideoFilter_GetHeight(int hMng) {
        int ptMng = hMng;
        return hMng != 0 ? ldu16(ptMng + VF_Mng_t.u16Height) : 0;
    }

    public static int VideoFilter_GetDest(int hMng) {
        int ptMng = hMng;
        if (hMng != 0) {
            return ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF + VF_Dot_t.u32RGB;
        } else {
            return 0;
        }
    }

    public static void VideoFilter_NP(int hMng) {
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int ptSrc = 0;
        int ptDest = 0;
        int pu8YVRAMSrc = 0;
        int ptYSrc = 0;
        int ptYDest = 0;
        if (hMng == 0) {
            return;
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + u16Y) != 0) {
                    pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y;
                    ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                    for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                        st32(ptYDest + VF_Dot_t.u32RGB, ~ld32(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.u32RGB) & 0x00FFFFFF);
                        pu8YVRAMSrc++;
                        ptYDest += VF_Dot_t.SIZEOF;
                    }
                }
            }
        } else {
            ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                ptYSrc = ptSrc + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                    st32(ptYDest + VF_Dot_t.u32RGB, ~ld32(ptYSrc + VF_Dot_t.u32RGB) & 0x00FFFFFF);
                    ptYSrc += VF_Dot_t.SIZEOF;
                    ptYDest += VF_Dot_t.SIZEOF;
                }
            }
        }
    }

    public static void VideoFilter_DDown(int hMng, int u8DDown) {
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int ptSrc = 0;
        int ptDest = 0;
        int pu8YVRAMSrc = 0;
        int ptYSrc = 0;
        int ptYDest = 0;
        int u8UseDDown = u8DDown;
        int u8Div = 0;
        if (hMng == 0) {
            return;
        }
        if (u8DDown > 8) {
            u8UseDDown = 7;
        }
        u8Div = (1 << 8 - u8DDown) - 1 & 0xff;
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + u16Y) != 0) {
                    pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y;
                    ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                    for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                        st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, (ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8R) >> u8DDown) * 255 / u8Div & 0xff);
                        st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, (ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8G) >> u8DDown) * 255 / u8Div & 0xff);
                        st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, (ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8B) >> u8DDown) * 255 / u8Div & 0xff);
                        pu8YVRAMSrc++;
                        ptYDest += VF_Dot_t.SIZEOF;
                    }
                }
            }
        } else {
            ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                ptYSrc = ptSrc + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                    st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, (ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R) >> u8DDown) * 255 / u8Div & 0xff);
                    st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, (ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G) >> u8DDown) * 255 / u8Div & 0xff);
                    st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, (ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B) >> u8DDown) * 255 / u8Div & 0xff);
                    ptYSrc += VF_Dot_t.SIZEOF;
                    ptYDest += VF_Dot_t.SIZEOF;
                }
            }
        }
    }

    public static void VideoFilter_Grey(int hMng, int u8Bit, int u16H, int u8S, int u8V) {
        final int fp = enter(16);
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int ptSrc = 0;
        int ptDest = 0;
        int pu8YVRAMSrc = 0;
        int ptYSrc = 0;
        int ptYDest = 0;
        final int u8R_p = fp + 0;
        final int u8G_p = fp + 4;
        final int u8B_p = fp + 8;
        int u16UseH = u16H % 360;
        int u8UseBit = u8Bit;
        if (hMng == 0) {
            leave(fp + 16);
            return;
        }
        if (u8Bit > 8) {
            u8UseBit = 8;
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + u16Y) != 0) {
                    pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y;
                    ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                    for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                        st32(ptYDest + VF_Dot_t.u32RGB, (ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8R) + ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8G) + ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.tRGB + VF_Palette_t_anon_2_anon.u8B)) / 3);
                        pu8YVRAMSrc++;
                        ptYDest += VF_Dot_t.SIZEOF;
                    }
                }
            }
        } else {
            ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                ptYSrc = ptSrc + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                    st32(ptYDest + VF_Dot_t.u32RGB, (ldu8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R) + ldu8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G) + ldu8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B)) / 3);
                    ptYSrc += VF_Dot_t.SIZEOF;
                    ptYDest += VF_Dot_t.SIZEOF;
                }
            }
        }
        st8(ptMng + VF_Mng_t.bBufferMain, ldu8(ptMng + VF_Mng_t.bBufferMain) ^ 1);
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        HSVtoRGB_d(u8R_p, u8G_p, u8B_p, u16UseH, u8S, u8V);
        for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
            ptYSrc = ptSrc + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
            ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
            for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, Integer.divideUnsigned(ld32(ptYSrc + VF_Dot_t.u32RGB) * ldu8(u8R_p), 255) & 0xff);
                st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, Integer.divideUnsigned(ld32(ptYSrc + VF_Dot_t.u32RGB) * ldu8(u8G_p), 255) & 0xff);
                st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, Integer.divideUnsigned(ld32(ptYSrc + VF_Dot_t.u32RGB) * ldu8(u8B_p), 255) & 0xff);
                ptYSrc += VF_Dot_t.SIZEOF;
                ptYDest += VF_Dot_t.SIZEOF;
            }
        }
        leave(fp + 16);
    }

    public static void VideoFilter_Gamma(int hMng, int u8Gamma) {
        final int fp = enter(16);
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int ptSrc = 0;
        int ptDest = 0;
        int pu8YVRAMSrc = 0;
        int ptYSrc = 0;
        int ptYDest = 0;
        int u8UseGamma = u8Gamma;
        final int u16H_p = fp + 0;
        final int u8S_p = fp + 4;
        final int u8V_p = fp + 8;
        if (hMng == 0) {
            leave(fp + 16);
            return;
        }
        if (u8Gamma == 0) {
            u8UseGamma = 1;
        }
        for (u16X = 0; u16X < 256; u16X = u16X + 1 & 0xffff) {
            st32(ptMng + VF_Mng_t.au32WorkFF + u16X * 4, (int) ((double) 255 * Libc.pow(1.0 * (double) u16X / (double) 255, 1.0 / ((double) u8UseGamma / 10.0))) & 0xff);
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + u16Y) != 0) {
                    pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y;
                    ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                    for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                        st32(ptYDest + VF_Dot_t.u32RGB, HSVtoRGB(ld32(ptMng + VF_Mng_t.au32WorkFF + ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u8V) * 4) | ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u8S) << 8 | ldu16(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u16H) << 16));
                        pu8YVRAMSrc++;
                        ptYDest += VF_Dot_t.SIZEOF;
                    }
                }
            }
        } else {
            ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                ptYSrc = ptSrc + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                    RGBtoHSV_d(u16H_p, u8S_p, u8V_p, ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R), ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G), ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B));
                    st32(ptYDest + VF_Dot_t.u32RGB, HSVtoRGB(ld32(ptMng + VF_Mng_t.au32WorkFF + ldu8(u8V_p) * 4) | ldu8(u8S_p) << 8 | ldu16(u16H_p) << 16));
                    ptYSrc += VF_Dot_t.SIZEOF;
                    ptYDest += VF_Dot_t.SIZEOF;
                }
            }
        }
        leave(fp + 16);
    }

    public static void VideoFilter_RotateH(int hMng, int u16RotateH) {
        final int fp = enter(16);
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int ptSrc = 0;
        int ptDest = 0;
        int pu8YVRAMSrc = 0;
        int ptYSrc = 0;
        int ptYDest = 0;
        int u16UseRotateH = u16RotateH % 360;
        final int u16H_p = fp + 0;
        final int u8S_p = fp + 4;
        final int u8V_p = fp + 8;
        if (hMng == 0) {
            leave(fp + 16);
            return;
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + u16Y) != 0) {
                    pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y;
                    ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                    for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                        st32(ptYDest + VF_Dot_t.u32RGB, HSVtoRGB(ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u8V) | ldu8(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u8S) << 8 | (ldu16(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.tHSV + VF_Palette_t_anon_anon_2.u16H) + u16UseRotateH) % 360 << 16));
                        pu8YVRAMSrc++;
                        ptYDest += VF_Dot_t.SIZEOF;
                    }
                }
            }
        } else {
            ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
            for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
                ptYSrc = ptSrc + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16Width) * u16Y * VF_Dot_t.SIZEOF;
                for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                    RGBtoHSV_d(u16H_p, u8S_p, u8V_p, ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R), ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G), ldu8(ptYSrc + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B));
                    st32(ptYDest + VF_Dot_t.u32RGB, HSVtoRGB(ldu8(u8V_p) | ldu8(u8S_p) << 8 | (ldu16(u16H_p) + u16UseRotateH) % 360 << 16));
                    ptYSrc += VF_Dot_t.SIZEOF;
                    ptYDest += VF_Dot_t.SIZEOF;
                }
            }
        }
        leave(fp + 16);
    }

    public static void FetchWork(int hMng) {
        int ptMng = hMng;
        int i16SelectX = 0;
        int i16SelectY = 0;
        int ptSrc = 0;
        int pu8YVRAMSrc = 0;
        int ptSrcPos = 0;
        int ptWorkPos = 0;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        i16SelectY = (short) ((short) ldu16(ptMng + VF_Mng_t.u16WorkSrcY) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2);
        for (st16(ptMng + VF_Mng_t.u16WorkY, 0); ldu16(ptMng + VF_Mng_t.u16WorkY) < ldu8(ptMng + VF_Mng_t.u8WorkSize); st16(ptMng + VF_Mng_t.u16WorkY, ldu16(ptMng + VF_Mng_t.u16WorkY) + 1 & 0xffff)) {
            ptWorkPos = ld32(ptMng + VF_Mng_t.ptWork) + ldu16(ptMng + VF_Mng_t.u16WorkY) * ldu8(ptMng + VF_Mng_t.u8WorkSize) * VF_WorkDot_t.SIZEOF;
            if (i16SelectY >= 0 && i16SelectY < ldu16(ptMng + VF_Mng_t.u16Height)) {
                i16SelectX = (short) ((short) ldu16(ptMng + VF_Mng_t.u16WorkSrcX) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2);
                for (st16(ptMng + VF_Mng_t.u16WorkX, 0); ldu16(ptMng + VF_Mng_t.u16WorkX) < ldu8(ptMng + VF_Mng_t.u8WorkSize); st16(ptMng + VF_Mng_t.u16WorkX, ldu16(ptMng + VF_Mng_t.u16WorkX) + 1 & 0xffff)) {
                    if (i16SelectX >= 0 && i16SelectX < ldu16(ptMng + VF_Mng_t.u16Width)) {
                        if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
                            pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + (i16SelectY * ldu16(ptMng + VF_Mng_t.u16Width) + i16SelectX);
                            if (ldu8(ptMng + VF_Mng_t.bWorkHSV) != 0) {
                                st32(ptWorkPos + VF_WorkDot_t.u32HSV, ld32(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.u32HSV));
                            } else {
                                st32(ptWorkPos + VF_WorkDot_t.u32RGB, ld32(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.u32RGB));
                            }
                        } else {
                            ptSrcPos = ptSrc + (i16SelectY * ldu16(ptMng + VF_Mng_t.u16Width) + i16SelectX) * VF_Dot_t.SIZEOF;
                            if (ldu8(ptMng + VF_Mng_t.bWorkHSV) != 0) {
                                RGBtoHSV_d(ptWorkPos + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u16H, ptWorkPos + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S, ptWorkPos + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V, ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R), ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G), ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B));
                            } else {
                                st32(ptWorkPos + VF_WorkDot_t.u32RGB, ld32(ptSrcPos + VF_Dot_t.u32RGB));
                            }
                        }
                    } else {
                        st32(ptWorkPos + VF_WorkDot_t.u32RGB, VF_COLOR_OUTOFRANGE);
                    }
                    ptWorkPos += VF_WorkDot_t.SIZEOF;
                    i16SelectX = (short) (i16SelectX + 1);
                }
            } else {
                for (st16(ptMng + VF_Mng_t.u16WorkX, 0); ldu16(ptMng + VF_Mng_t.u16WorkX) < ldu8(ptMng + VF_Mng_t.u8WorkSize); st16(ptMng + VF_Mng_t.u16WorkX, ldu16(ptMng + VF_Mng_t.u16WorkX) + 1 & 0xffff)) {
                    st32(ptWorkPos + VF_WorkDot_t.u32RGB, VF_COLOR_OUTOFRANGE);
                    ptWorkPos += VF_WorkDot_t.SIZEOF;
                }
            }
            i16SelectY = (short) (i16SelectY + 1);
        }
    }

    public static void WorkRight(int hMng) {
        int ptMng = hMng;
        int i16SelectX = 0;
        int i16SelectY = 0;
        int ptSrc = 0;
        int pu8YVRAMSrc = 0;
        int ptSrcPos = 0;
        int ptWorkPos = 0;
        if (hMng == 0) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        for (st16(ptMng + VF_Mng_t.u16WorkY, 0); ldu16(ptMng + VF_Mng_t.u16WorkY) < ldu8(ptMng + VF_Mng_t.u8WorkSize); st16(ptMng + VF_Mng_t.u16WorkY, ldu16(ptMng + VF_Mng_t.u16WorkY) + 1 & 0xffff)) {
            ptWorkPos = ld32(ptMng + VF_Mng_t.ptWork) + ldu16(ptMng + VF_Mng_t.u16WorkY) * ldu8(ptMng + VF_Mng_t.u8WorkSize) * VF_WorkDot_t.SIZEOF;
            for (st16(ptMng + VF_Mng_t.u16WorkX, 0); ldu16(ptMng + VF_Mng_t.u16WorkX) < ldu8(ptMng + VF_Mng_t.u8WorkSize) - 1; st16(ptMng + VF_Mng_t.u16WorkX, ldu16(ptMng + VF_Mng_t.u16WorkX) + 1 & 0xffff)) {
                st32(ptWorkPos + VF_WorkDot_t.u32RGB, ld32(ptWorkPos + 1 * VF_WorkDot_t.SIZEOF + VF_WorkDot_t.u32RGB));
                ptWorkPos += VF_WorkDot_t.SIZEOF;
            }
        }
        i16SelectX = (short) ((short) ldu16(ptMng + VF_Mng_t.u16WorkSrcX) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 + 1);
        i16SelectY = (short) ((short) ldu16(ptMng + VF_Mng_t.u16WorkSrcY) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2);
        for (st16(ptMng + VF_Mng_t.u16WorkY, 0); ldu16(ptMng + VF_Mng_t.u16WorkY) < ldu8(ptMng + VF_Mng_t.u8WorkSize); st16(ptMng + VF_Mng_t.u16WorkY, ldu16(ptMng + VF_Mng_t.u16WorkY) + 1 & 0xffff)) {
            ptWorkPos = ld32(ptMng + VF_Mng_t.ptWork) + (ldu16(ptMng + VF_Mng_t.u16WorkY) * ldu8(ptMng + VF_Mng_t.u8WorkSize) + ldu8(ptMng + VF_Mng_t.u8WorkSize) - 1) * VF_WorkDot_t.SIZEOF;
            if (i16SelectX < ldu16(ptMng + VF_Mng_t.u16Width)) {
                if (i16SelectY >= 0 && i16SelectY < ldu16(ptMng + VF_Mng_t.u16Height)) {
                    if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
                        pu8YVRAMSrc = ld32(ptMng + VF_Mng_t.pu8VRAM) + (i16SelectY * ldu16(ptMng + VF_Mng_t.u16Width) + i16SelectX);
                        if (ldu8(ptMng + VF_Mng_t.bWorkHSV) != 0) {
                            st32(ptWorkPos + VF_WorkDot_t.u32HSV, ld32(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + 4 + VF_Palette_t_anon.u32HSV));
                        } else {
                            st32(ptWorkPos + VF_WorkDot_t.u32RGB, ld32(m_atPalette + ldu8(pu8YVRAMSrc) * VF_Palette_t.SIZEOF + VF_Palette_t_anon_2.u32RGB));
                        }
                    } else {
                        ptSrcPos = ptSrc + (i16SelectY * ldu16(ptMng + VF_Mng_t.u16Width) + i16SelectX) * VF_Dot_t.SIZEOF;
                        if (ldu8(ptMng + VF_Mng_t.bWorkHSV) != 0) {
                            RGBtoHSV_d(ptWorkPos + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u16H, ptWorkPos + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S, ptWorkPos + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V, ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R), ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G), ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B));
                        } else {
                            st32(ptWorkPos + VF_WorkDot_t.u32RGB, ld32(ptSrcPos + VF_Dot_t.u32RGB));
                        }
                    }
                } else {
                    st32(ptWorkPos + VF_WorkDot_t.u32RGB, VF_COLOR_OUTOFRANGE);
                }
            } else {
                st32(ptWorkPos + VF_WorkDot_t.u32RGB, VF_COLOR_OUTOFRANGE);
            }
            i16SelectY = (short) (i16SelectY + 1);
        }
    }

    public static void VideoFilter_HSVSmooth(int hMng, int u8Radius, int u8Sample, int u8HDiff, int u8SDiff, int u8VDiff, int u8WType) {
        int ptMng = hMng;
        int ptDest = 0;
        int ptYDest = 0;
        int ptC = 0;
        int ptD = 0;
        int u8UseRadius = u8Radius;
        int u8UseSample = u8Sample;
        int u8UseHDiff = u8HDiff;
        int u8UseSDiff = u8SDiff;
        int u8UseVDiff = u8VDiff;
        int u16CH = 0;
        int i16DH = 0;
        int i16DS = 0;
        int i16DV = 0;
        int i32AllH = 0;
        int u32AllS = 0;
        int u32AllV = 0;
        int i16DY = 0;
        int bCalc = 0;
        int ptCalcSample = 0;
        int u32Half = 0;
        int u32SampleCount = 0;
        int u8SampleX = 0;
        int u8SampleY = 0;
        if (hMng == 0) {
            return;
        }
        if (u8Radius < 5) {
            u8UseRadius = 5;
        } else if (u8Radius > ldu8(ptMng + VF_Mng_t.u8MaxRadius)) {
            u8UseRadius = ldu8(ptMng + VF_Mng_t.u8MaxRadius);
        }
        st8(ptMng + VF_Mng_t.u8WorkSize, u8UseRadius * 2 / 10);
        if (u8Sample == 0) {
            u8UseSample = 1;
        } else if (u8Sample > ldu8(ptMng + VF_Mng_t.u8MaxSample)) {
            u8UseSample = ldu8(ptMng + VF_Mng_t.u8MaxSample);
        }
        if (u8HDiff > 180) {
            u8UseHDiff = 180;
        }
        if (u8SDiff > 128) {
            u8UseSDiff = 128;
        }
        if (u8VDiff > 128) {
            u8UseVDiff = 128;
        }
        if (ldu8(ptMng + VF_Mng_t.bCalcSampleValid) == 0 || ldu8(ptMng + VF_Mng_t.u8CachedRadius) != u8Radius || ldu8(ptMng + VF_Mng_t.u8CachedSample) != u8Sample || ldu8(ptMng + VF_Mng_t.u8CachedWType) != u8WType) {
            switch (u8WType) {
            case 1:
                for (u32SampleCount = 0; Integer.compareUnsigned(u32SampleCount, 90) < 0; u32SampleCount++) {
                    st32(ptMng + VF_Mng_t.au32WorkFF + u32SampleCount * 4, Integer.divideUnsigned((90 - u32SampleCount) * 255, 90) & 0xff);
                }
                break;
            case 2:
                for (u32SampleCount = 0; Integer.compareUnsigned(u32SampleCount, 90) < 0; u32SampleCount++) {
                    st32(ptMng + VF_Mng_t.au32WorkFF + u32SampleCount * 4, (int) (Libc.cos((double) (u32SampleCount & 0xffffffffL) * 3.141592 / 180.0) * (double) 255) & 0xff);
                }
                break;
            default:
                for (u32SampleCount = 0; Integer.compareUnsigned(u32SampleCount, 90) < 0; u32SampleCount++) {
                    st32(ptMng + VF_Mng_t.au32WorkFF + u32SampleCount * 4, 255);
                }
                break;
            }
            u32Half = (int) (long) ((double) (u8Radius * 10) / 1.414);
            // x100
            for (u8SampleY = 0; u8SampleY < u8UseSample; u8SampleY = u8SampleY + 1 & 0xff) {
                ptCalcSample = ld32(ptMng + VF_Mng_t.ptCalcSample) + u8SampleY * u8UseSample * VF_CalcSample_t.SIZEOF;
                for (u8SampleX = 0; u8SampleX < u8UseSample; u8SampleX = u8SampleX + 1 & 0xff) {
                    // hoist common subexpressions
                    int i32SX = Integer.divideUnsigned(u32Half * 2 * u8SampleX, u8UseSample - 1);
                    int i32SY = Integer.divideUnsigned(u32Half * 2 * u8SampleY, u8UseSample - 1);
                    int i32DX = i32SX - u32Half;
                    int i32DY = i32SY - u32Half;
                    st32(ptCalcSample + VF_CalcSample_t.u32X, (i32SX + u8UseRadius * 10 - u32Half) / 100);
                    st32(ptCalcSample + VF_CalcSample_t.u32Y, (i32SY + u8UseRadius * 10 - u32Half) / 100);
                    st8(ptCalcSample + VF_CalcSample_t.u8Weight, ld32(ptMng + VF_Mng_t.au32WorkFF + Integer.divideUnsigned((int) (long) Libc.sqrt((double) (i32DX * i32DX + i32DY * i32DY)) * 90, u8Radius * 10) * 4) & 0xff);
                    ptCalcSample += VF_CalcSample_t.SIZEOF;
                }
            }
            st8(ptMng + VF_Mng_t.u8CachedRadius, u8Radius);
            st8(ptMng + VF_Mng_t.u8CachedSample, u8Sample);
            st8(ptMng + VF_Mng_t.u8CachedWType, u8WType);
            st8(ptMng + VF_Mng_t.bCalcSampleValid, 1 == 1 ? 1 : 0);
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        ptC = ld32(ptMng + VF_Mng_t.ptWork) + (ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 * ldu8(ptMng + VF_Mng_t.u8WorkSize) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2) * VF_WorkDot_t.SIZEOF;
        st8(ptMng + VF_Mng_t.bWorkHSV, 1 == 1 ? 1 : 0);
        for (st16(ptMng + VF_Mng_t.u16WorkSrcY, 0); ldu16(ptMng + VF_Mng_t.u16WorkSrcY) < ldu16(ptMng + VF_Mng_t.u16Height); st16(ptMng + VF_Mng_t.u16WorkSrcY, ldu16(ptMng + VF_Mng_t.u16WorkSrcY) + 1 & 0xffff)) {
            bCalc = 1 == 1 ? 1 : 0;
            if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
                bCalc = 1 == 0 ? 1 : 0;
                for (i16DY = (short) (ldu16(ptMng + VF_Mng_t.u16WorkSrcY) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2); i16DY < ldu16(ptMng + VF_Mng_t.u16WorkSrcY) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 + 1; i16DY = (short) (i16DY + 1)) {
                    if (0 <= i16DY && i16DY <= ldu16(ptMng + VF_Mng_t.u16Height)) {
                        if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + i16DY) != 0) {
                            bCalc = 1 == 1 ? 1 : 0;
                            break;
                        }
                    }
                }
                if (bCalc != 0) {
                    for (i16DY = (short) (ldu16(ptMng + VF_Mng_t.u16WorkSrcY) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2); i16DY < ldu16(ptMng + VF_Mng_t.u16WorkSrcY) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 + 1; i16DY = (short) (i16DY + 1)) {
                        if (0 <= i16DY && i16DY <= Scrndraw_h.SURFACE_HEIGHT) {
                            st8(ld32(ptMng + VF_Mng_t.pu8DirtyOrg) + i16DY, 1);
                        }
                    }
                }
            }
            if (bCalc != 0) {
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16WorkSrcY) * ldu16(ptMng + VF_Mng_t.u16Width) * VF_Dot_t.SIZEOF;
                st16(ptMng + VF_Mng_t.u16WorkSrcX, 0);
                FetchWork(hMng);
                for (; ldu16(ptMng + VF_Mng_t.u16WorkSrcX) < ldu16(ptMng + VF_Mng_t.u16Width); st16(ptMng + VF_Mng_t.u16WorkSrcX, ldu16(ptMng + VF_Mng_t.u16WorkSrcX) + 1 & 0xffff)) {
                    i32AllH = u32AllS = u32AllV = 0;
                    u32SampleCount = 0;
                    for (u8SampleY = 0; u8SampleY < u8UseSample; u8SampleY = u8SampleY + 1 & 0xff) {
                        ptCalcSample = ld32(ptMng + VF_Mng_t.ptCalcSample) + u8SampleY * u8UseSample * VF_CalcSample_t.SIZEOF;
                        for (u8SampleX = 0; u8SampleX < u8UseSample; u8SampleX = u8SampleX + 1 & 0xff) {
                            ptD = ld32(ptMng + VF_Mng_t.ptWork) + (ld32(ptCalcSample + VF_CalcSample_t.u32Y) * ldu8(ptMng + VF_Mng_t.u8WorkSize) + ld32(ptCalcSample + VF_CalcSample_t.u32X)) * VF_WorkDot_t.SIZEOF;
                            if (ld32(ptC + VF_WorkDot_t.u32HSV) == ld32(ptD + VF_WorkDot_t.u32HSV)) {
                                i32AllH += ldu16(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u16H);
                                u32AllS += ldu8(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S);
                                u32AllV += ldu8(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V);
                                u32SampleCount++;
                            } else if (ld32(ptD + VF_WorkDot_t.u32HSV) != VF_COLOR_OUTOFRANGE) {
                                i16DH = (short) (ldu16(ptD + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u16H) - ldu16(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u16H));
                                if (i16DH > 180) {
                                    i16DH = (short) (i16DH - 360);
                                } else if (i16DH < -180) {
                                    i16DH = (short) (i16DH + 360);
                                }
                                if (ldu8(ptD + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S) == 0) {
                                    i16DH = 0;
                                }
                                i16DS = ldu8(ptD + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S) - ldu8(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S);
                                i16DV = ldu8(ptD + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V) - ldu8(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V);
                                bCalc = 1 == 1 ? 1 : 0;
                                if (bCalc != 0) {
                                    if (ldu8(ptD + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V) != 0 && (i16DH < -1 * u8UseHDiff || u8UseHDiff < i16DH)) {
                                        bCalc = 1 == 0 ? 1 : 0;
                                    }
                                }
                                if (bCalc != 0) {
                                    if (ldu8(ptD + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V) != 0 && (i16DS < -1 * u8UseSDiff || u8UseSDiff < i16DS)) {
                                        bCalc = 1 == 0 ? 1 : 0;
                                    }
                                }
                                if (bCalc != 0) {
                                    if (i16DV < -1 * u8UseVDiff || u8UseVDiff < i16DV) {
                                        bCalc = 1 == 0 ? 1 : 0;
                                    }
                                }
                                if (bCalc != 0) {
                                    i32AllH += ldu16(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u16H) + i16DH * ldu8(ptCalcSample + VF_CalcSample_t.u8Weight) / 255;
                                    u32AllS += ldu8(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8S) + i16DS * ldu8(ptCalcSample + VF_CalcSample_t.u8Weight) / 255;
                                    u32AllV += ldu8(ptC + VF_WorkDot_t.tHSV + VF_WorkDot_t_anon_2.u8V) + i16DV * ldu8(ptCalcSample + VF_CalcSample_t.u8Weight) / 255;
                                    u32SampleCount++;
                                }
                            }
                            ptCalcSample += VF_CalcSample_t.SIZEOF;
                        }
                    }
                    // normalize hue with O(1) arithmetic instead of a while-loop
                    if (i32AllH < 0) {
                        int turns = (-i32AllH + 359) / 360;
                        i32AllH += turns * 360;
                    }
                    i32AllH = Integer.divideUnsigned(i32AllH, u32SampleCount);
                    if (i32AllH >= 360) {
                        i32AllH %= 360;
                    }
                    HSVtoRGB_d(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, i32AllH & 0xffff, Integer.divideUnsigned(u32AllS, u32SampleCount) & 0xff, Integer.divideUnsigned(u32AllV, u32SampleCount) & 0xff);
                    ptYDest += VF_Dot_t.SIZEOF;
                    WorkRight(hMng);
                }
            }
        }
    }

    public static void VideoFilter_RGBSmooth(int hMng, int u8Radius, int u8Sample, int u8RDiff, int u8GDiff, int u8BDiff, int u8WType) {
        int ptMng = hMng;
        int ptDest = 0;
        int ptYDest = 0;
        int ptC = 0;
        int ptD = 0;
        int u8UseRadius = u8Radius;
        int u8UseSample = u8Sample;
        int u8UseRDiff = u8RDiff;
        int u8UseGDiff = u8GDiff;
        int u8UseBDiff = u8BDiff;
        int i16DR = 0;
        int i16DG = 0;
        int i16DB = 0;
        int u32AllR = 0;
        int u32AllG = 0;
        int u32AllB = 0;
        int i16DY = 0;
        int bCalc = 0;
        int ptCalcSample = 0;
        int u32Half = 0;
        int u32SampleCount = 0;
        int u8SampleX = 0;
        int u8SampleY = 0;
        if (hMng == 0) {
            return;
        }
        if (u8Radius < 5) {
            u8UseRadius = 5;
        } else if (u8Radius > ldu8(ptMng + VF_Mng_t.u8MaxRadius)) {
            u8UseRadius = ldu8(ptMng + VF_Mng_t.u8MaxRadius);
        }
        st8(ptMng + VF_Mng_t.u8WorkSize, u8UseRadius * 2 / 10);
        if (u8Sample == 0) {
            u8UseSample = 1;
        } else if (u8Sample > ldu8(ptMng + VF_Mng_t.u8MaxSample)) {
            u8UseSample = ldu8(ptMng + VF_Mng_t.u8MaxSample);
        }
        if (u8RDiff > 128) {
            u8UseRDiff = 128;
        }
        if (u8GDiff > 128) {
            u8UseGDiff = 128;
        }
        if (u8BDiff > 128) {
            u8UseBDiff = 128;
        }
        if (ldu8(ptMng + VF_Mng_t.bCalcSampleValid) == 0 || ldu8(ptMng + VF_Mng_t.u8CachedRadius) != u8Radius || ldu8(ptMng + VF_Mng_t.u8CachedSample) != u8Sample || ldu8(ptMng + VF_Mng_t.u8CachedWType) != u8WType) {
            switch (u8WType) {
            case 1:
                for (u32SampleCount = 0; Integer.compareUnsigned(u32SampleCount, 90) < 0; u32SampleCount++) {
                    st32(ptMng + VF_Mng_t.au32WorkFF + u32SampleCount * 4, Integer.divideUnsigned((90 - u32SampleCount) * 255, 90) & 0xff);
                }
                break;
            case 2:
                for (u32SampleCount = 0; Integer.compareUnsigned(u32SampleCount, 90) < 0; u32SampleCount++) {
                    st32(ptMng + VF_Mng_t.au32WorkFF + u32SampleCount * 4, (int) (Libc.cos((double) (u32SampleCount & 0xffffffffL) * 3.141592 / 180.0) * (double) 255) & 0xff);
                }
                break;
            default:
                for (u32SampleCount = 0; Integer.compareUnsigned(u32SampleCount, 90) < 0; u32SampleCount++) {
                    st32(ptMng + VF_Mng_t.au32WorkFF + u32SampleCount * 4, 255);
                }
                break;
            }
            u32Half = (int) (long) ((double) (u8Radius * 10) / 1.414);
            // x100
            for (u8SampleY = 0; u8SampleY < u8UseSample; u8SampleY = u8SampleY + 1 & 0xff) {
                ptCalcSample = ld32(ptMng + VF_Mng_t.ptCalcSample) + u8SampleY * u8UseSample * VF_CalcSample_t.SIZEOF;
                for (u8SampleX = 0; u8SampleX < u8UseSample; u8SampleX = u8SampleX + 1 & 0xff) {
                    int i32SX = Integer.divideUnsigned(u32Half * 2 * u8SampleX, u8UseSample - 1);
                    int i32SY = Integer.divideUnsigned(u32Half * 2 * u8SampleY, u8UseSample - 1);
                    int i32DX = i32SX - u32Half;
                    int i32DY = i32SY - u32Half;
                    st32(ptCalcSample + VF_CalcSample_t.u32X, (i32SX + u8UseRadius * 10 - u32Half) / 100);
                    st32(ptCalcSample + VF_CalcSample_t.u32Y, (i32SY + u8UseRadius * 10 - u32Half) / 100);
                    st8(ptCalcSample + VF_CalcSample_t.u8Weight, ld32(ptMng + VF_Mng_t.au32WorkFF + Integer.divideUnsigned((int) (long) Libc.sqrt((double) (i32DX * i32DX + i32DY * i32DY)) * 90, u8Radius * 10) * 4) & 0xff);
                    ptCalcSample += VF_CalcSample_t.SIZEOF;
                }
            }
            st8(ptMng + VF_Mng_t.u8CachedRadius, u8Radius);
            st8(ptMng + VF_Mng_t.u8CachedSample, u8Sample);
            st8(ptMng + VF_Mng_t.u8CachedWType, u8WType);
            st8(ptMng + VF_Mng_t.bCalcSampleValid, 1 == 1 ? 1 : 0);
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        ptC = ld32(ptMng + VF_Mng_t.ptWork) + (ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 * ldu8(ptMng + VF_Mng_t.u8WorkSize) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2) * VF_WorkDot_t.SIZEOF;
        st8(ptMng + VF_Mng_t.bWorkHSV, 1 == 0 ? 1 : 0);
        for (st16(ptMng + VF_Mng_t.u16WorkSrcY, 0); ldu16(ptMng + VF_Mng_t.u16WorkSrcY) < ldu16(ptMng + VF_Mng_t.u16Height); st16(ptMng + VF_Mng_t.u16WorkSrcY, ldu16(ptMng + VF_Mng_t.u16WorkSrcY) + 1 & 0xffff)) {
            bCalc = 1 == 1 ? 1 : 0;
            if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
                bCalc = 1 == 0 ? 1 : 0;
                for (i16DY = (short) (ldu16(ptMng + VF_Mng_t.u16WorkSrcY) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2); i16DY < ldu16(ptMng + VF_Mng_t.u16WorkSrcY) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 + 1; i16DY = (short) (i16DY + 1)) {
                    if (0 <= i16DY && i16DY <= ldu16(ptMng + VF_Mng_t.u16Height)) {
                        if (ldu8(ld32(ptMng + VF_Mng_t.pu8Dirty) + i16DY) != 0) {
                            bCalc = 1 == 1 ? 1 : 0;
                            break;
                        }
                    }
                }
                if (bCalc != 0) {
                    for (i16DY = (short) (ldu16(ptMng + VF_Mng_t.u16WorkSrcY) - ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2); i16DY < ldu16(ptMng + VF_Mng_t.u16WorkSrcY) + ldu8(ptMng + VF_Mng_t.u8WorkSize) / 2 + 1; i16DY = (short) (i16DY + 1)) {
                        if (0 <= i16DY && i16DY <= Scrndraw_h.SURFACE_HEIGHT) {
                            st8(ld32(ptMng + VF_Mng_t.pu8DirtyOrg) + i16DY, 1);
                        }
                    }
                }
            }
            if (bCalc != 0) {
                ptYDest = ptDest + ldu16(ptMng + VF_Mng_t.u16WorkSrcY) * ldu16(ptMng + VF_Mng_t.u16Width) * VF_Dot_t.SIZEOF;
                st16(ptMng + VF_Mng_t.u16WorkSrcX, 0);
                FetchWork(hMng);
                for (; ldu16(ptMng + VF_Mng_t.u16WorkSrcX) < ldu16(ptMng + VF_Mng_t.u16Width); st16(ptMng + VF_Mng_t.u16WorkSrcX, ldu16(ptMng + VF_Mng_t.u16WorkSrcX) + 1 & 0xffff)) {
                    u32AllR = u32AllG = u32AllB = 0;
                    u32SampleCount = 0;
                    for (u8SampleY = 0; u8SampleY < u8UseSample; u8SampleY = u8SampleY + 1 & 0xff) {
                        ptCalcSample = ld32(ptMng + VF_Mng_t.ptCalcSample) + u8SampleY * u8UseSample * VF_CalcSample_t.SIZEOF;
                        for (u8SampleX = 0; u8SampleX < u8UseSample; u8SampleX = u8SampleX + 1 & 0xff) {
                            ptD = ld32(ptMng + VF_Mng_t.ptWork) + (ld32(ptCalcSample + VF_CalcSample_t.u32Y) * ldu8(ptMng + VF_Mng_t.u8WorkSize) + ld32(ptCalcSample + VF_CalcSample_t.u32X)) * VF_WorkDot_t.SIZEOF;
                            if (ld32(ptC + VF_WorkDot_t.u32RGB) == ld32(ptD + VF_WorkDot_t.u32RGB)) {
                                u32AllR += ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8R);
                                u32AllG += ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8G);
                                u32AllB += ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8B);
                                u32SampleCount++;
                            } else if (ld32(ptD + VF_WorkDot_t.u32RGB) != VF_COLOR_OUTOFRANGE) {
                                i16DR = ldu8(ptD + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8R) - ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8R);
                                i16DG = ldu8(ptD + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8G) - ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8G);
                                i16DB = ldu8(ptD + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8B) - ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8B);
                                bCalc = 1 == 1 ? 1 : 0;
                                if (bCalc != 0) {
                                    if (i16DR < -1 * u8UseRDiff || u8UseRDiff < i16DR) {
                                        bCalc = 1 == 0 ? 1 : 0;
                                    }
                                }
                                if (bCalc != 0) {
                                    if (i16DG < -1 * u8UseGDiff || u8UseGDiff < i16DG) {
                                        bCalc = 1 == 0 ? 1 : 0;
                                    }
                                }
                                if (bCalc != 0) {
                                    if (i16DB < -1 * u8UseBDiff || u8UseBDiff < i16DB) {
                                        bCalc = 1 == 0 ? 1 : 0;
                                    }
                                }
                                if (bCalc != 0) {
                                    u32AllR += ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8R) + i16DR * ldu8(ptCalcSample + VF_CalcSample_t.u8Weight) / 255;
                                    u32AllG += ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8G) + i16DG * ldu8(ptCalcSample + VF_CalcSample_t.u8Weight) / 255;
                                    u32AllB += ldu8(ptC + VF_WorkDot_t.tRGB + VF_WorkDot_t_anon.u8B) + i16DB * ldu8(ptCalcSample + VF_CalcSample_t.u8Weight) / 255;
                                    u32SampleCount++;
                                }
                            }
                            ptCalcSample += VF_CalcSample_t.SIZEOF;
                        }
                    }
                    st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R, Integer.divideUnsigned(u32AllR, u32SampleCount) & 0xff);
                    st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G, Integer.divideUnsigned(u32AllG, u32SampleCount) & 0xff);
                    st8(ptYDest + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B, Integer.divideUnsigned(u32AllB, u32SampleCount) & 0xff);
                    ptYDest += VF_Dot_t.SIZEOF;
                    WorkRight(hMng);
                }
            }
        }
    }

    public static void VideoFilter_Calc(int hMng) {
        int ptMng = hMng;
        int ptProfile = 0;
        int ptFilter = 0;
        int i = 0;
        if (hMng == 0) {
            return;
        }
        if (ldu8(ptMng + VF_Mng_t.u8ProfileNo) != ldu8(ptMng + VF_Mng_t.u8SetProfileNo)) {
            Libc.memset(ld32(ptMng + VF_Mng_t.pu8Dirty), 1, ldu16(ptMng + VF_Mng_t.u16Height));
            if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
                Libc.memset(ld32(ptMng + VF_Mng_t.pu8DirtyOrg), 1, Scrndraw_h.SURFACE_HEIGHT);
            }
            st8(ptMng + VF_Mng_t.u8ProfileNo, ldu8(ptMng + VF_Mng_t.u8SetProfileNo));
        }
        if (ldu8(ptMng + VF_Mng_t.bEnable) != 0 && ldu8(ptMng + VF_Mng_t.atProfile + ldu8(ptMng + VF_Mng_t.u8ProfileNo) * VF_Profile_t.SIZEOF + VF_Profile_t.atFilters + VFE_t.tBase + VFE_Base_t.bEnable) != 0) {
            ptProfile = ptMng + VF_Mng_t.atProfile + ldu8(ptMng + VF_Mng_t.u8ProfileNo) * VF_Profile_t.SIZEOF;
            for (i = 0; i <= ldu8(ptProfile + VF_Profile_t.u8OutputNo) && i < ldu8(ptProfile + VF_Profile_t.u8FilterCount); i = i + 1 & 0xff) {
                ptFilter = ptProfile + VF_Profile_t.atFilters + i * VFE_t.SIZEOF;
                if (ldu8(ptFilter + VFE_t.tBase + VFE_Base_t.bEnable) != 0) {
                    switch (ld32(ptFilter + VFE_t.tBase + VFE_Base_t.tType)) {
                    case VFE_TYPE_NP:
                        VideoFilter_NP(hMng);
                        break;
                    case VFE_TYPE_DDOWN:
                        VideoFilter_DDown(hMng, ld32(ptFilter + VFE_t.tDDown + VFE_DDown_t.u32DDown) & 0xff);
                        break;
                    case VFE_TYPE_GREY:
                        VideoFilter_Grey(hMng, ld32(ptFilter + VFE_t.tGrey + VFE_Grey_t.u32Bit) & 0xff, ld32(ptFilter + VFE_t.tGrey + VFE_Grey_t.u32H) & 0xff, ld32(ptFilter + VFE_t.tGrey + VFE_Grey_t.u32S) & 0xff, ld32(ptFilter + VFE_t.tGrey + VFE_Grey_t.u32V) & 0xff);
                        break;
                    case VFE_TYPE_GAMMA:
                        VideoFilter_Gamma(hMng, ld32(ptFilter + VFE_t.tGamma + VFE_Gamma_t.u32Gamma) & 0xff);
                        break;
                    case VFE_TYPE_ROTATEH:
                        VideoFilter_RotateH(hMng, ld32(ptFilter + VFE_t.tRotateH + VFE_RotateH_t.u32RotateH) & 0xffff);
                        break;
                    case VFE_TYPE_HSVSMOOTH:
                        VideoFilter_HSVSmooth(hMng, ld32(ptFilter + VFE_t.tHSVSmooth + VFE_HSVSmooth_t.u32Radius) & 0xff, ld32(ptFilter + VFE_t.tHSVSmooth + VFE_HSVSmooth_t.u32Sample) & 0xff, ld32(ptFilter + VFE_t.tHSVSmooth + VFE_HSVSmooth_t.u32HDiff) & 0xff, ld32(ptFilter + VFE_t.tHSVSmooth + VFE_HSVSmooth_t.u32SDiff) & 0xff, ld32(ptFilter + VFE_t.tHSVSmooth + VFE_HSVSmooth_t.u32VDiff) & 0xff, ld32(ptFilter + VFE_t.tHSVSmooth + VFE_HSVSmooth_t.u32WType) & 0xff);
                        break;
                    case VFE_TYPE_RGBSMOOTH:
                        VideoFilter_RGBSmooth(hMng, ld32(ptFilter + VFE_t.tRGBSmooth + VFE_RGBSmooth_t.u32Radius) & 0xff, ld32(ptFilter + VFE_t.tRGBSmooth + VFE_RGBSmooth_t.u32Sample) & 0xff, ld32(ptFilter + VFE_t.tRGBSmooth + VFE_RGBSmooth_t.u32RDiff) & 0xff, ld32(ptFilter + VFE_t.tRGBSmooth + VFE_RGBSmooth_t.u32GDiff) & 0xff, ld32(ptFilter + VFE_t.tRGBSmooth + VFE_RGBSmooth_t.u32BDiff) & 0xff, ld32(ptFilter + VFE_t.tRGBSmooth + VFE_RGBSmooth_t.u32WType) & 0xff);
                        break;
                    default:
                        break;
                    }
                    st32(ptMng + VF_Mng_t.pu8VRAM, 0);
                }
            }
        } else {
            if (ld32(ptMng + VF_Mng_t.pu8VRAM) != 0) {
                VideoFilter_Thru98(hMng);
            }
            st8(ptMng + VF_Mng_t.bBufferMain, ldu8(ptMng + VF_Mng_t.bBufferMain) ^ 1);
            st32(ptMng + VF_Mng_t.pu8VRAM, 0);
        }
    }

    public static void VideoFilter_PutSrc(int hMng, int pOutput, int u16X, int u16Y, int u8OutputBPP) {
        int ptMng = hMng;
        int ptSrc = 0;
        int ptSrcPos = 0;
        if (hMng == 0 || u8OutputBPP == 0) {
            return;
        }
        if (u16X >= ldu16(ptMng + VF_Mng_t.u16Width) || u16Y >= ldu16(ptMng + VF_Mng_t.u16Height)) {
            return;
        }
        ptSrc = ld32(ptMng + VF_Mng_t.ptBuffer) + ldu8(ptMng + VF_Mng_t.bBufferMain) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        ptSrcPos = ptSrc + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF;
        switch (u8OutputBPP) {
        case 2:
            st16(pOutput, ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B) >> 3 | ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G) >> 2 << 5 | ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R) >> 3 << 11);
            // RGB565
            break;
        case 3:
            st8(pOutput, ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R));
            st8(pOutput + Scrnmng_h.RGB24_G, ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G));
            st8(pOutput + Scrnmng_h.RGB24_B, ldu8(ptSrcPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B));
            break;
        case 4:
            st32(pOutput, ld32(ptSrcPos + VF_Dot_t.u32RGB));
            break;
        }
    }

    public static void VideoFilter_PutDest(int hMng, int pOutput, int u16X, int u16Y, int u8OutputBPP) {
        int ptMng = hMng;
        int ptDest = 0;
        int ptDestPos = 0;
        if (hMng == 0 || u8OutputBPP == 0) {
            return;
        }
        if (u16X >= ldu16(ptMng + VF_Mng_t.u16Width) || u16Y >= ldu16(ptMng + VF_Mng_t.u16Height)) {
            return;
        }
        ptDest = ld32(ptMng + VF_Mng_t.ptBuffer) + (ldu8(ptMng + VF_Mng_t.bBufferMain) == 0 ? 1 : 0) * ldu16(ptMng + VF_Mng_t.u16Width) * ldu16(ptMng + VF_Mng_t.u16Height) * VF_Dot_t.SIZEOF;
        ptDestPos = ptDest + (u16Y * ldu16(ptMng + VF_Mng_t.u16Width) + u16X) * VF_Dot_t.SIZEOF;
        switch (u8OutputBPP) {
        case 2:
            st16(pOutput, ldu8(ptDestPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B) >> 3 | ldu8(ptDestPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G) >> 2 << 5 | ldu8(ptDestPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R) >> 3 << 11);
            // RGB565
            break;
        case 3:
            st8(pOutput, ldu8(ptDestPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8R));
            st8(pOutput + Scrnmng_h.RGB24_G, ldu8(ptDestPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8G));
            st8(pOutput + Scrnmng_h.RGB24_B, ldu8(ptDestPos + VF_Dot_t.tRGB + VF_Dot_t_anon.u8B));
            break;
        case 4:
            st32(pOutput, ld32(ptDestPos + VF_Dot_t.u32RGB));
            break;
        }
    }

    public static void VideoFilter_ExportDest(int hMng, int pOutputBuf, int u8OutputBPP, int u16YAlign) {
        int ptMng = hMng;
        int u16X = 0;
        int u16Y = 0;
        int pu8YOutput = 0;
        if (hMng == 0 || pOutputBuf == 0 || u8OutputBPP == 0 || u16YAlign == 0) {
            return;
        }
        for (u16Y = 0; u16Y < ldu16(ptMng + VF_Mng_t.u16Height); u16Y = u16Y + 1 & 0xffff) {
            pu8YOutput = pOutputBuf + u16Y * u16YAlign;
            for (u16X = 0; u16X < ldu16(ptMng + VF_Mng_t.u16Width); u16X = u16X + 1 & 0xffff) {
                VideoFilter_PutDest(hMng, pu8YOutput, u16X, u16Y, u8OutputBPP);
                pu8YOutput += u8OutputBPP;
            }
        }
    }
}
