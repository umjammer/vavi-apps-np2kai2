// ported from np2kai: wab/cirrus_vga.c

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pcidev;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CIRRUS_MEMPMAP_RANGE;
import vavi.apps.np2kai2.struct.CirrusVGAState;
import vavi.apps.np2kai2.struct.DisplayChangeListener;
import vavi.apps.np2kai2.struct.DisplayState;
import vavi.apps.np2kai2.struct.DisplaySurface;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.NP2WABWND;
import vavi.apps.np2kai2.struct.PixelFormat;
import vavi.apps.np2kai2.struct.VGAState;
import vavi.apps.np2kai2.struct._PCICSH;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._PCIDEVICE;
import vavi.apps.np2kai2.struct._PCIDEVICE_anon;
import vavi.apps.np2kai2.struct._PCIDEVICE_anon_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cirrus_vga.c
 */
@SuppressWarnings("unused")
public final class Cirrus_vga {

    private Cirrus_vga() {}

    /**
     * #if 1
     * #undef	TRACEOUT
     * #define USE_TRACEOUT_VS
     * #define MEM_BDA_TRACEOUT
     * #define MEM_D8_TRACEOUT
     * #ifdef USE_TRACEOUT_VS
     * static void trace_fmt_ex(const char *fmt, ...)
     * {
     * char stmp[2048];
     * va_list ap;
     * va_start(ap, fmt);
     * vsprintf(stmp, fmt, ap);
     * strcat(stmp, "\n");
     * va_end(ap);
     * OutputDebugStringA(stmp);
     * }
     * #define	TRACEOUT(s)	trace_fmt_ex s
     * #else
     * #define	TRACEOUT(s)	(void)(s)
     * #endif
     * #endif	/* 1 * /
     * force some bits to zero
     */
    public static final int sr_mask = alloc(8, 4);
    public static final int gr_mask = alloc(16, 4);
    public static int pcidev_cirrus_deviceid = 10;
    /**
     * 内蔵アクセラレータ用
     */
    public static int cirrusvga_regindexA2 = 0;
    public static int cirrusvga_regindex = 0;
    /**
     * WAB, WSN用
     */
    public static final int cirrusvga_wab_59e1 = alloc(4, 4);
    public static final int cirrusvga_wab_51e1 = alloc(4, 4);
    public static final int cirrusvga_wab_5be1 = alloc(4, 4);
    public static final int cirrusvga_wab_40e1 = alloc(4, 4);
    public static final int cirrusvga_wab_42e1 = alloc(4, 4);
    /**
     * int cirrusvga_wab_0fe1 = 0xC2;
     */
    public static final int cirrusvga_wab_46e8 = alloc(4, 4);
    public static final int cirrusvga_melcowab_ofs = alloc(4, 4);
    public static final int np2clvga = alloc(NP2CLVGA.SIZEOF, 4);
    public static int cirrusvga_opaque = 0;
    public static final int cirrusvga_statsavebuf = alloc(5242880, 4);
    public static int g_cirrus_linear_map_enabled = 0;
    public static final int g_cirrus_linear_write = alloc(12, 4);
    public static int vramptr;
    public static int cursorptr;
    public static final int ds = alloc(DisplayState.SIZEOF, 4);
    public static final int np2vga_ds_surface = alloc(DisplaySurface.SIZEOF, 4);
    public static final int np2vga_ds_listeners = alloc(DisplayChangeListener.SIZEOF, 8);
    public static int cirrusvga_updated = 1;
    public static int cirrusvga = 0;
    public static final int s_cirrus_memp_map = alloc(16 * CIRRUS_MEMPMAP_RANGE.SIZEOF, 4);
    public static int s_cirrus_memp_map_count;
    public static final int FakeMouseCursorData = alloc(512, 4);
    public static final int rop_to_index = alloc(256, 4);
    public static final int rgb_to_pixel_dup_table = alloc(28, 4);
    public static final int cirrus_fwd_rop = alloc(64, 4);
    public static final int cirrus_bkwd_rop = alloc(64, 4);
    public static final int cirrus_fwd_transp_rop = alloc(128, 4);
    public static final int cirrus_bkwd_transp_rop = alloc(128, 4);
    public static final int cirrus_patternfill = alloc(256, 4);
    public static final int cirrus_colorexpand_transp = alloc(256, 4);
    public static final int cirrus_colorexpand = alloc(256, 4);
    public static final int cirrus_colorexpand_pattern_transp = alloc(256, 4);
    public static final int cirrus_colorexpand_pattern = alloc(256, 4);
    public static final int cirrus_fill = alloc(256, 4);
    public static final int cirrus_vga_mem_read = alloc(12, 4);
    public static final int cirrus_vga_mem_write = alloc(12, 4);
    public static final int cirrus_linear_read = alloc(12, 4);
    public static final int cirrus_linear_write = alloc(12, 4);
    public static final int cirrus_linear_bitblt_read = alloc(12, 4);
    public static final int cirrus_linear_bitblt_write = alloc(12, 4);
    public static final int cirrus_mmio_read = alloc(12, 4);
    public static final int cirrus_mmio_write = alloc(12, 4);
    public static int cirrusvga_videoenable = 0x00;
    public static int cirrusvga_reg0904 = 0x00;
    public static int cirrusvga_drawGraphic_waitscreenchange = 0;
    public static int cirrusvga_drawGraphic_lastvramoffs = -1;
    public static int cirrusvga_drawGraphic_lastmodex = 0;

    public static final int fp_cirrus_bitblt_fill_nop = fn((Fn.V_IIIII) Cirrus_vga::cirrus_bitblt_fill_nop);
    public static final int fp_cirrus_bitblt_rop_nop = fn((Fn.V_IIIIIII) Cirrus_vga::cirrus_bitblt_rop_nop);
    public static final int fp_cirrus_cursor_draw_line = fn((Fn.V_III) Cirrus_vga::cirrus_cursor_draw_line);
    public static final int fp_cirrus_cursor_invalidate = fn((Fn.V_I) Cirrus_vga::cirrus_cursor_invalidate);
    public static final int fp_cirrus_get_bpp = fn((Fn.I_I) Cirrus_vga::cirrus_get_bpp);
    public static final int fp_cirrus_get_offsets = fn((Fn.V_IIII) Cirrus_vga::cirrus_get_offsets);
    public static final int fp_cirrus_get_resolution = fn((Fn.V_III) Cirrus_vga::cirrus_get_resolution);
    public static final int fp_cirrus_linear_bitblt_readb = fn((Fn.I_II) Cirrus_vga::cirrus_linear_bitblt_readb);
    public static final int fp_cirrus_linear_bitblt_readl = fn((Fn.I_II) Cirrus_vga::cirrus_linear_bitblt_readl);
    public static final int fp_cirrus_linear_bitblt_readw = fn((Fn.I_II) Cirrus_vga::cirrus_linear_bitblt_readw);
    public static final int fp_cirrus_linear_bitblt_writeb = fn((Fn.V_III) Cirrus_vga::cirrus_linear_bitblt_writeb);
    public static final int fp_cirrus_linear_bitblt_writel = fn((Fn.V_III) Cirrus_vga::cirrus_linear_bitblt_writel);
    public static final int fp_cirrus_linear_bitblt_writew = fn((Fn.V_III) Cirrus_vga::cirrus_linear_bitblt_writew);
    public static final int fp_cirrus_linear_mem_writeb = fn((Fn.V_III) Cirrus_vga::cirrus_linear_mem_writeb);
    public static final int fp_cirrus_linear_mem_writel = fn((Fn.V_III) Cirrus_vga::cirrus_linear_mem_writel);
    public static final int fp_cirrus_linear_mem_writew = fn((Fn.V_III) Cirrus_vga::cirrus_linear_mem_writew);
    public static final int fp_cirrus_linear_readb = fn((Fn.I_II) Cirrus_vga::cirrus_linear_readb);
    public static final int fp_cirrus_linear_readl = fn((Fn.I_II) Cirrus_vga::cirrus_linear_readl);
    public static final int fp_cirrus_linear_readw = fn((Fn.I_II) Cirrus_vga::cirrus_linear_readw);
    public static final int fp_cirrus_linear_writeb = fn((Fn.V_III) Cirrus_vga::cirrus_linear_writeb);
    public static final int fp_cirrus_linear_writel = fn((Fn.V_III) Cirrus_vga::cirrus_linear_writel);
    public static final int fp_cirrus_linear_writew = fn((Fn.V_III) Cirrus_vga::cirrus_linear_writew);
    public static final int fp_cirrus_mmio_readb = fn((Fn.I_II) Cirrus_vga::cirrus_mmio_readb);
    public static final int fp_cirrus_mmio_readb_wab = fn((Fn.I_II) Cirrus_vga::cirrus_mmio_readb_wab);
    public static final int fp_cirrus_mmio_readl = fn((Fn.I_II) Cirrus_vga::cirrus_mmio_readl);
    public static final int fp_cirrus_mmio_readl_wab = fn((Fn.I_II) Cirrus_vga::cirrus_mmio_readl_wab);
    public static final int fp_cirrus_mmio_readw = fn((Fn.I_II) Cirrus_vga::cirrus_mmio_readw);
    public static final int fp_cirrus_mmio_readw_wab = fn((Fn.I_II) Cirrus_vga::cirrus_mmio_readw_wab);
    public static final int fp_cirrus_mmio_writeb = fn((Fn.V_III) Cirrus_vga::cirrus_mmio_writeb);
    public static final int fp_cirrus_mmio_writeb_wab = fn((Fn.V_III) Cirrus_vga::cirrus_mmio_writeb_wab);
    public static final int fp_cirrus_mmio_writel = fn((Fn.V_III) Cirrus_vga::cirrus_mmio_writel);
    public static final int fp_cirrus_mmio_writel_wab = fn((Fn.V_III) Cirrus_vga::cirrus_mmio_writel_wab);
    public static final int fp_cirrus_mmio_writew = fn((Fn.V_III) Cirrus_vga::cirrus_mmio_writew);
    public static final int fp_cirrus_mmio_writew_wab = fn((Fn.V_III) Cirrus_vga::cirrus_mmio_writew_wab);
    public static final int fp_cirrus_reset = fn((Fn.V_I) Cirrus_vga::cirrus_reset);
    public static final int fp_cirrus_vga_mem_readb = fn((Fn.I_II) Cirrus_vga::cirrus_vga_mem_readb);
    public static final int fp_cirrus_vga_mem_readl = fn((Fn.I_II) Cirrus_vga::cirrus_vga_mem_readl);
    public static final int fp_cirrus_vga_mem_readw = fn((Fn.I_II) Cirrus_vga::cirrus_vga_mem_readw);
    public static final int fp_cirrus_vga_mem_writeb = fn((Fn.V_III) Cirrus_vga::cirrus_vga_mem_writeb);
    public static final int fp_cirrus_vga_mem_writel = fn((Fn.V_III) Cirrus_vga::cirrus_vga_mem_writel);
    public static final int fp_cirrus_vga_mem_writew = fn((Fn.V_III) Cirrus_vga::cirrus_vga_mem_writew);
    public static final int fp_cirrusvga_drawGraphic = fn((Fn.I_) Cirrus_vga::cirrusvga_drawGraphic);
    public static final int fp_cirrusvga_i40e1 = fn((Fn.I_I) Cirrus_vga::cirrusvga_i40e1);
    public static final int fp_cirrusvga_i42e1 = fn((Fn.I_I) Cirrus_vga::cirrusvga_i42e1);
    public static final int fp_cirrusvga_i46e8 = fn((Fn.I_I) Cirrus_vga::cirrusvga_i46e8);
    public static final int fp_cirrusvga_i51e1 = fn((Fn.I_I) Cirrus_vga::cirrusvga_i51e1);
    public static final int fp_cirrusvga_i59e1 = fn((Fn.I_I) Cirrus_vga::cirrusvga_i59e1);
    public static final int fp_cirrusvga_i5be1 = fn((Fn.I_I) Cirrus_vga::cirrusvga_i5be1);
    public static final int fp_cirrusvga_ifa2 = fn((Fn.I_I) Cirrus_vga::cirrusvga_ifa2);
    public static final int fp_cirrusvga_ifa3 = fn((Fn.I_I) Cirrus_vga::cirrusvga_ifa3);
    public static final int fp_cirrusvga_ifaa = fn((Fn.I_I) Cirrus_vga::cirrusvga_ifaa);
    public static final int fp_cirrusvga_ifab = fn((Fn.I_I) Cirrus_vga::cirrusvga_ifab);
    public static final int fp_cirrusvga_iff82 = fn((Fn.I_I) Cirrus_vga::cirrusvga_iff82);
    public static final int fp_cirrusvga_o40e1 = fn((Fn.V_II) Cirrus_vga::cirrusvga_o40e1);
    public static final int fp_cirrusvga_o42e1 = fn((Fn.V_II) Cirrus_vga::cirrusvga_o42e1);
    public static final int fp_cirrusvga_o46e8 = fn((Fn.V_II) Cirrus_vga::cirrusvga_o46e8);
    public static final int fp_cirrusvga_o51e1 = fn((Fn.V_II) Cirrus_vga::cirrusvga_o51e1);
    public static final int fp_cirrusvga_ofa2 = fn((Fn.V_II) Cirrus_vga::cirrusvga_ofa2);
    public static final int fp_cirrusvga_ofa3 = fn((Fn.V_II) Cirrus_vga::cirrusvga_ofa3);
    public static final int fp_cirrusvga_ofaa = fn((Fn.V_II) Cirrus_vga::cirrusvga_ofaa);
    public static final int fp_cirrusvga_ofab = fn((Fn.V_II) Cirrus_vga::cirrusvga_ofab);
    public static final int fp_cirrusvga_off82 = fn((Fn.V_II) Cirrus_vga::cirrusvga_off82);
    public static final int fp_np2vga_ds_cursor_define = fn((Fn.V_IIIIIII) Cirrus_vga::np2vga_ds_cursor_define);
    public static final int fp_np2vga_ds_dpy_copy = fn((Fn.V_IIIIIII) Cirrus_vga::np2vga_ds_dpy_copy);
    public static final int fp_np2vga_ds_dpy_fill = fn((Fn.V_IIIIII) Cirrus_vga::np2vga_ds_dpy_fill);
    public static final int fp_np2vga_ds_dpy_refresh = fn((Fn.V_I) Cirrus_vga::np2vga_ds_dpy_refresh);
    public static final int fp_np2vga_ds_dpy_resize = fn((Fn.V_I) Cirrus_vga::np2vga_ds_dpy_resize);
    public static final int fp_np2vga_ds_dpy_setdata = fn((Fn.V_I) Cirrus_vga::np2vga_ds_dpy_setdata);
    public static final int fp_np2vga_ds_dpy_text_cursor = fn((Fn.V_III) Cirrus_vga::np2vga_ds_dpy_text_cursor);
    public static final int fp_np2vga_ds_dpy_update = fn((Fn.V_IIIII) Cirrus_vga::np2vga_ds_dpy_update);
    public static final int fp_np2vga_ds_mouse_set = fn((Fn.V_III) Cirrus_vga::np2vga_ds_mouse_set);
    public static final int fp_pc98_cirrus_vga_bind = fn((Fn.V_) Cirrus_vga::pc98_cirrus_vga_bind);
    public static final int fp_pc98_cirrus_vga_reset = fn((Fn.V_I) Cirrus_vga::pc98_cirrus_vga_reset);
    public static final int fp_pcidev_cirrus_cfgreg_w = fn((Fn.V_IIIII) Cirrus_vga::pcidev_cirrus_cfgreg_w);
    public static final int fp_rgb_to_pixel15_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel15_dup);
    public static final int fp_rgb_to_pixel15bgr_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel15bgr_dup);
    public static final int fp_rgb_to_pixel16_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel16_dup);
    public static final int fp_rgb_to_pixel16bgr_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel16bgr_dup);
    public static final int fp_rgb_to_pixel32_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel32_dup);
    public static final int fp_rgb_to_pixel32bgr_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel32bgr_dup);
    public static final int fp_rgb_to_pixel8_dup = fn((Fn.I_III) Cirrus_vga::rgb_to_pixel8_dup);
    public static final int fp_vga_dumb_retrace = fn((Fn.I_I) Cirrus_vga::vga_dumb_retrace);
    public static final int fp_vga_dumb_update_retrace_info = fn((Fn.V_I) Cirrus_vga::vga_dumb_update_retrace_info);
    public static final int fp_vga_ioport_read_wrap = fn((Fn.I_I) Cirrus_vga::vga_ioport_read_wrap);
    public static final int fp_vga_ioport_write_wrap = fn((Fn.V_II) Cirrus_vga::vga_ioport_write_wrap);

    static final int s_0 = cstr("src transparent without colorexpand must be 8bpp or 16bpp\n");

    /** initial values of the static data */
    public static void init_() {
        init8(sr_mask, ~0xfc & 0xff, ~0xc2 & 0xff, ~0x00 & 0xff, ~0xc0 & 0xff, ~0xf1 & 0xff, ~0xff & 0xff, ~0xff & 0xff, ~0x00 & 0xff);
        init8(gr_mask, ~0xf0 & 0xff, ~0xf0 & 0xff, ~0xf0 & 0xff, ~0xe0 & 0xff, ~0xfc & 0xff, ~0x84 & 0xff, ~0xf0 & 0xff, ~0xf0 & 0xff, ~0x00 & 0xff, ~0xff & 0xff, ~0xff & 0xff, ~0xff & 0xff, ~0xff & 0xff, ~0xff & 0xff, ~0xff & 0xff, ~0xff & 0xff);
        st32(cirrusvga_wab_59e1, 0x06);
        st32(cirrusvga_wab_51e1, 0xC2);
        st32(cirrusvga_wab_5be1, 0xf7);
        st32(cirrusvga_wab_40e1, 0x7b);
        st32(cirrusvga_wab_42e1, 0x00);
        st32(cirrusvga_wab_46e8, 0x18);
        st32(cirrusvga_melcowab_ofs, 0x0);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_update, fp_np2vga_ds_dpy_update);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_resize, fp_np2vga_ds_dpy_resize);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_setdata, fp_np2vga_ds_dpy_setdata);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_refresh, fp_np2vga_ds_dpy_refresh);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_copy, fp_np2vga_ds_dpy_copy);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_fill, fp_np2vga_ds_dpy_fill);
        st32(np2vga_ds_listeners + DisplayChangeListener.dpy_text_cursor, fp_np2vga_ds_dpy_text_cursor);
        init8(FakeMouseCursorData,
                1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 2, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 2, 2, 2, 2, 2, 1, 0, 0, 0, 0, 0, 0,
                1, 2, 2, 2, 2, 2, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0,
                1, 2, 2, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 2, 1, 0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 1, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0,
                1, 0, 0, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0, 0);
        init8(FakeMouseCursorData + 256,
                0, 0, 0, 0, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 1, 2, 2, 1, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 1, 1);
        init32(rgb_to_pixel_dup_table, fp_rgb_to_pixel8_dup, fp_rgb_to_pixel15_dup, fp_rgb_to_pixel16_dup, fp_rgb_to_pixel32_dup, fp_rgb_to_pixel32bgr_dup, fp_rgb_to_pixel15bgr_dup, fp_rgb_to_pixel16bgr_dup);
        init32(cirrus_fwd_rop, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_0, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src_and_dst, fp_cirrus_bitblt_rop_nop, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src_and_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_1, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_notsrc_and_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src_xor_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src_or_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_notsrc_or_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src_notxor_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src_or_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_notsrc, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_notsrc_or_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_notsrc_and_notdst);
        init32(cirrus_bkwd_rop, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_0, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src_and_dst, fp_cirrus_bitblt_rop_nop, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src_and_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_1, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_notsrc_and_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src_xor_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src_or_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_notsrc_or_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src_notxor_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src_or_notdst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_notsrc, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_notsrc_or_dst, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_notsrc_and_notdst);
        init32(cirrus_fwd_transp_rop, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_0_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_0_16);
        init32(cirrus_fwd_transp_rop + 8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_and_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_and_dst_16);
        init32(cirrus_fwd_transp_rop + 16, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_fwd_transp_rop + 24, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_and_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_and_notdst_16);
        init32(cirrus_fwd_transp_rop + 32, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notdst_16);
        init32(cirrus_fwd_transp_rop + 40, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_16);
        init32(cirrus_fwd_transp_rop + 48, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_1_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_1_16);
        init32(cirrus_fwd_transp_rop + 56, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_and_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_and_dst_16);
        init32(cirrus_fwd_transp_rop + 64, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_xor_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_xor_dst_16);
        init32(cirrus_fwd_transp_rop + 72, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_or_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_or_dst_16);
        init32(cirrus_fwd_transp_rop + 80, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_or_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_or_notdst_16);
        init32(cirrus_fwd_transp_rop + 88, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_notxor_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_notxor_dst_16);
        init32(cirrus_fwd_transp_rop + 96, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_or_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_src_or_notdst_16);
        init32(cirrus_fwd_transp_rop + 104, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_16);
        init32(cirrus_fwd_transp_rop + 112, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_or_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_or_dst_16);
        init32(cirrus_fwd_transp_rop + 120, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_and_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_transp_notsrc_and_notdst_16);
        init32(cirrus_bkwd_transp_rop, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_0_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_0_16);
        init32(cirrus_bkwd_transp_rop + 8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_and_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_and_dst_16);
        init32(cirrus_bkwd_transp_rop + 16, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_bkwd_transp_rop + 24, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_and_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_and_notdst_16);
        init32(cirrus_bkwd_transp_rop + 32, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notdst_16);
        init32(cirrus_bkwd_transp_rop + 40, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_16);
        init32(cirrus_bkwd_transp_rop + 48, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_1_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_1_16);
        init32(cirrus_bkwd_transp_rop + 56, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_and_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_and_dst_16);
        init32(cirrus_bkwd_transp_rop + 64, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_xor_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_xor_dst_16);
        init32(cirrus_bkwd_transp_rop + 72, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_or_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_or_dst_16);
        init32(cirrus_bkwd_transp_rop + 80, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_or_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_or_notdst_16);
        init32(cirrus_bkwd_transp_rop + 88, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_notxor_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_notxor_dst_16);
        init32(cirrus_bkwd_transp_rop + 96, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_or_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_src_or_notdst_16);
        init32(cirrus_bkwd_transp_rop + 104, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_16);
        init32(cirrus_bkwd_transp_rop + 112, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_or_dst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_or_dst_16);
        init32(cirrus_bkwd_transp_rop + 120, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_and_notdst_8, Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_transp_notsrc_and_notdst_16);
        init32(cirrus_patternfill, Cirrus_vga_rop2_h.fp_cirrus_patternfill_0_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_0_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_0_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_0_32);
        init32(cirrus_patternfill + 16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_dst_32);
        init32(cirrus_patternfill + 32, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_patternfill + 48, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_and_notdst_32);
        init32(cirrus_patternfill + 64, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notdst_32);
        init32(cirrus_patternfill + 80, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_32);
        init32(cirrus_patternfill + 96, Cirrus_vga_rop2_h.fp_cirrus_patternfill_1_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_1_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_1_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_1_32);
        init32(cirrus_patternfill + 112, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_dst_32);
        init32(cirrus_patternfill + 128, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_xor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_xor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_xor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_xor_dst_32);
        init32(cirrus_patternfill + 144, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_dst_32);
        init32(cirrus_patternfill + 160, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_notdst_32);
        init32(cirrus_patternfill + 176, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_notxor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_notxor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_notxor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_notxor_dst_32);
        init32(cirrus_patternfill + 192, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_src_or_notdst_32);
        init32(cirrus_patternfill + 208, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_32);
        init32(cirrus_patternfill + 224, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_or_dst_32);
        init32(cirrus_patternfill + 240, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_patternfill_notsrc_and_notdst_32);
        init32(cirrus_colorexpand_transp, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_0_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_0_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_0_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_0_32);
        init32(cirrus_colorexpand_transp + 16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_dst_32);
        init32(cirrus_colorexpand_transp + 32, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_colorexpand_transp + 48, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_and_notdst_32);
        init32(cirrus_colorexpand_transp + 64, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notdst_32);
        init32(cirrus_colorexpand_transp + 80, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_32);
        init32(cirrus_colorexpand_transp + 96, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_1_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_1_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_1_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_1_32);
        init32(cirrus_colorexpand_transp + 112, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_dst_32);
        init32(cirrus_colorexpand_transp + 128, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_xor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_xor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_xor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_xor_dst_32);
        init32(cirrus_colorexpand_transp + 144, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_dst_32);
        init32(cirrus_colorexpand_transp + 160, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_notdst_32);
        init32(cirrus_colorexpand_transp + 176, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_notxor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_notxor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_notxor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_notxor_dst_32);
        init32(cirrus_colorexpand_transp + 192, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_src_or_notdst_32);
        init32(cirrus_colorexpand_transp + 208, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_32);
        init32(cirrus_colorexpand_transp + 224, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_or_dst_32);
        init32(cirrus_colorexpand_transp + 240, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_transp_notsrc_and_notdst_32);
        init32(cirrus_colorexpand, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_0_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_0_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_0_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_0_32);
        init32(cirrus_colorexpand + 16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_dst_32);
        init32(cirrus_colorexpand + 32, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_colorexpand + 48, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_and_notdst_32);
        init32(cirrus_colorexpand + 64, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notdst_32);
        init32(cirrus_colorexpand + 80, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_32);
        init32(cirrus_colorexpand + 96, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_1_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_1_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_1_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_1_32);
        init32(cirrus_colorexpand + 112, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_dst_32);
        init32(cirrus_colorexpand + 128, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_xor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_xor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_xor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_xor_dst_32);
        init32(cirrus_colorexpand + 144, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_dst_32);
        init32(cirrus_colorexpand + 160, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_notdst_32);
        init32(cirrus_colorexpand + 176, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_notxor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_notxor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_notxor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_notxor_dst_32);
        init32(cirrus_colorexpand + 192, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_src_or_notdst_32);
        init32(cirrus_colorexpand + 208, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_32);
        init32(cirrus_colorexpand + 224, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_or_dst_32);
        init32(cirrus_colorexpand + 240, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_notsrc_and_notdst_32);
        init32(cirrus_colorexpand_pattern_transp, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_0_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_0_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_0_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_0_32);
        init32(cirrus_colorexpand_pattern_transp + 16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_dst_32);
        init32(cirrus_colorexpand_pattern_transp + 32, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_colorexpand_pattern_transp + 48, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_and_notdst_32);
        init32(cirrus_colorexpand_pattern_transp + 64, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notdst_32);
        init32(cirrus_colorexpand_pattern_transp + 80, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_32);
        init32(cirrus_colorexpand_pattern_transp + 96, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_1_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_1_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_1_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_1_32);
        init32(cirrus_colorexpand_pattern_transp + 112, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_32);
        init32(cirrus_colorexpand_pattern_transp + 128, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_xor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_xor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_xor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_xor_dst_32);
        init32(cirrus_colorexpand_pattern_transp + 144, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_dst_32);
        init32(cirrus_colorexpand_pattern_transp + 160, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_32);
        init32(cirrus_colorexpand_pattern_transp + 176, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_32);
        init32(cirrus_colorexpand_pattern_transp + 192, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_src_or_notdst_32);
        init32(cirrus_colorexpand_pattern_transp + 208, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_32);
        init32(cirrus_colorexpand_pattern_transp + 224, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_32);
        init32(cirrus_colorexpand_pattern_transp + 240, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_32);
        init32(cirrus_colorexpand_pattern, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_0_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_0_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_0_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_0_32);
        init32(cirrus_colorexpand_pattern + 16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_dst_32);
        init32(cirrus_colorexpand_pattern + 32, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop, fp_cirrus_bitblt_rop_nop);
        init32(cirrus_colorexpand_pattern + 48, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_and_notdst_32);
        init32(cirrus_colorexpand_pattern + 64, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notdst_32);
        init32(cirrus_colorexpand_pattern + 80, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_32);
        init32(cirrus_colorexpand_pattern + 96, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_1_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_1_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_1_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_1_32);
        init32(cirrus_colorexpand_pattern + 112, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_dst_32);
        init32(cirrus_colorexpand_pattern + 128, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_xor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_xor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_xor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_xor_dst_32);
        init32(cirrus_colorexpand_pattern + 144, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_dst_32);
        init32(cirrus_colorexpand_pattern + 160, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_notdst_32);
        init32(cirrus_colorexpand_pattern + 176, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_notxor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_notxor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_notxor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_notxor_dst_32);
        init32(cirrus_colorexpand_pattern + 192, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_src_or_notdst_32);
        init32(cirrus_colorexpand_pattern + 208, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_32);
        init32(cirrus_colorexpand_pattern + 224, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_or_dst_32);
        init32(cirrus_colorexpand_pattern + 240, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_colorexpand_pattern_notsrc_and_notdst_32);
        init32(cirrus_fill, Cirrus_vga_rop2_h.fp_cirrus_fill_0_8, Cirrus_vga_rop2_h.fp_cirrus_fill_0_16, Cirrus_vga_rop2_h.fp_cirrus_fill_0_24, Cirrus_vga_rop2_h.fp_cirrus_fill_0_32);
        init32(cirrus_fill + 16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_dst_32);
        init32(cirrus_fill + 32, fp_cirrus_bitblt_fill_nop, fp_cirrus_bitblt_fill_nop, fp_cirrus_bitblt_fill_nop, fp_cirrus_bitblt_fill_nop);
        init32(cirrus_fill + 48, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_and_notdst_32);
        init32(cirrus_fill + 64, Cirrus_vga_rop2_h.fp_cirrus_fill_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_notdst_32);
        init32(cirrus_fill + 80, Cirrus_vga_rop2_h.fp_cirrus_fill_src_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_32);
        init32(cirrus_fill + 96, Cirrus_vga_rop2_h.fp_cirrus_fill_1_8, Cirrus_vga_rop2_h.fp_cirrus_fill_1_16, Cirrus_vga_rop2_h.fp_cirrus_fill_1_24, Cirrus_vga_rop2_h.fp_cirrus_fill_1_32);
        init32(cirrus_fill + 112, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_dst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_dst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_dst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_dst_32);
        init32(cirrus_fill + 128, Cirrus_vga_rop2_h.fp_cirrus_fill_src_xor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_xor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_xor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_xor_dst_32);
        init32(cirrus_fill + 144, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_dst_32);
        init32(cirrus_fill + 160, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_notdst_32);
        init32(cirrus_fill + 176, Cirrus_vga_rop2_h.fp_cirrus_fill_src_notxor_dst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_notxor_dst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_notxor_dst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_notxor_dst_32);
        init32(cirrus_fill + 192, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_src_or_notdst_32);
        init32(cirrus_fill + 208, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_8, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_16, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_24, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_32);
        init32(cirrus_fill + 224, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_dst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_dst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_dst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_or_dst_32);
        init32(cirrus_fill + 240, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_notdst_8, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_notdst_16, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_notdst_24, Cirrus_vga_rop2_h.fp_cirrus_fill_notsrc_and_notdst_32);
        init32(cirrus_vga_mem_read, fp_cirrus_vga_mem_readb, fp_cirrus_vga_mem_readw, fp_cirrus_vga_mem_readl);
        init32(cirrus_vga_mem_write, fp_cirrus_vga_mem_writeb, fp_cirrus_vga_mem_writew, fp_cirrus_vga_mem_writel);
        init32(cirrus_linear_read, fp_cirrus_linear_readb, fp_cirrus_linear_readw, fp_cirrus_linear_readl);
        init32(cirrus_linear_write, fp_cirrus_linear_writeb, fp_cirrus_linear_writew, fp_cirrus_linear_writel);
        init32(cirrus_linear_bitblt_read, fp_cirrus_linear_bitblt_readb, fp_cirrus_linear_bitblt_readw, fp_cirrus_linear_bitblt_readl);
        init32(cirrus_linear_bitblt_write, fp_cirrus_linear_bitblt_writeb, fp_cirrus_linear_bitblt_writew, fp_cirrus_linear_bitblt_writel);
        init32(cirrus_mmio_read, fp_cirrus_mmio_readb, fp_cirrus_mmio_readw, fp_cirrus_mmio_readl);
        init32(cirrus_mmio_write, fp_cirrus_mmio_writeb, fp_cirrus_mmio_writew, fp_cirrus_mmio_writel);
    }

    /**
     * QEMUで使われているけどよく分からなかったので無視されている関数や変数達(ｫｨ
     */
    public static void cpu_register_physical_memory(int start_addr, int size, int phys_offset) {
    }

    public static void np2vga_ds_dpy_update(int s, int x, int y, int w, int h) {
    }

    public static void np2vga_ds_dpy_resize(int s) {
    }

    public static void np2vga_ds_dpy_setdata(int s) {
    }

    public static void np2vga_ds_dpy_refresh(int s) {
    }

    public static void np2vga_ds_dpy_copy(int s, int src_x, int src_y, int dst_x, int dst_y, int w, int h) {
    }

    public static void np2vga_ds_dpy_fill(int s, int x, int y, int w, int h, int c) {
    }

    public static void np2vga_ds_dpy_text_cursor(int s, int x, int y) {
    }

    public static void np2vga_ds_mouse_set(int x, int y, int on) {
    }

    public static void np2vga_ds_cursor_define(int width, int height, int bpp, int hot_x, int hot_y, int image, int mask) {
    }

    public static int graphic_console_init(int update, int invalidate, int screen_dump, int text_update, int opaque) {
        st32(ds + DisplayState.opaque, opaque);
        st32(np2vga_ds_surface + DisplaySurface.width, 640);
        st32(np2vga_ds_surface + DisplaySurface.height, 480);
        st8(np2vga_ds_surface + DisplaySurface.pf + PixelFormat.bits_per_pixel, 32);
        st8(np2vga_ds_surface + DisplaySurface.pf + PixelFormat.bytes_per_pixel, 4);
        return ds;
    }

    public static void pc98_cirrus_vga_unregister_memp_map() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, s_cirrus_memp_map_count) < 0; i++) {
            Cpumem.memp_mmio_range_remove(ld32(s_cirrus_memp_map + i * CIRRUS_MEMPMAP_RANGE.SIZEOF + CIRRUS_MEMPMAP_RANGE.address), ld32(s_cirrus_memp_map + i * CIRRUS_MEMPMAP_RANGE.SIZEOF + CIRRUS_MEMPMAP_RANGE.leng));
        }
        s_cirrus_memp_map_count = 0;
    }

    public static void pc98_cirrus_vga_register_memp_range(int address, int leng) {
        if (leng == 0 || Integer.compareUnsigned(s_cirrus_memp_map_count, 16) >= 0) {
            return;
        }
        Cpumem.memp_mmio_range_add(address, leng);
        st32(s_cirrus_memp_map + s_cirrus_memp_map_count * CIRRUS_MEMPMAP_RANGE.SIZEOF + CIRRUS_MEMPMAP_RANGE.address, address);
        st32(s_cirrus_memp_map + s_cirrus_memp_map_count * CIRRUS_MEMPMAP_RANGE.SIZEOF + CIRRUS_MEMPMAP_RANGE.leng, leng);
        s_cirrus_memp_map_count++;
    }

    public static int pc98_cirrus_vga_mask_window_size(int mask) {
        int size = 0;
        size = ~mask + 1;
        if (size == 0) {
            return 0;
        }
        if ((mask & size - 1) != 0) {
            return 0;
        }
        return size;
    }

    public static int pc98_cirrus_vga_default_mmio_size(int address) {
        if (Integer.compareUnsigned(address, 0x00010000) < 0) {
            return 0x1000;
        }
        if (Integer.compareUnsigned(address, 0x00100000) < 0) {
            return 0x10000;
        }
        return 0x100000;
    }

    public static void pc98_cirrus_vga_update_memp_map() {
        int size = 0;
        pc98_cirrus_vga_unregister_memp_map();
        if (ldu8(np2clvga + NP2CLVGA.enabled) == 0 || cirrusvga_opaque == 0 || (ld32(cirrusvga_wab_46e8) & 0x08) == 0) {
            return;
        }
        if (ld32(np2clvga + NP2CLVGA.pciLFB_Addr) != 0) {
            size = pc98_cirrus_vga_mask_window_size(ld32(np2clvga + NP2CLVGA.pciLFB_Mask));
            if (size == 0 && cirrusvga != 0) {
                size = ld32(cirrusvga + CirrusVGAState.real_vram_size);
            }
            if (size == 0) {
                size = 0x100000;
            }
            pc98_cirrus_vga_register_memp_range(ld32(np2clvga + NP2CLVGA.pciLFB_Addr), size);
        }
        if (ld32(np2clvga + NP2CLVGA.pciMMIO_Addr) != 0) {
            size = pc98_cirrus_vga_mask_window_size(ld32(np2clvga + NP2CLVGA.pciMMIO_Mask));
            if (size == 0) {
                size = pc98_cirrus_vga_default_mmio_size(ld32(np2clvga + NP2CLVGA.pciMMIO_Addr));
            }
            pc98_cirrus_vga_register_memp_range(ld32(np2clvga + NP2CLVGA.pciMMIO_Addr), size);
        }
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
            return;
        }
        if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr) != 0) {
            pc98_cirrus_vga_register_memp_range(ld32(np2clvga + NP2CLVGA.VRAMWindowAddr), 0x200000 + 0x200000);
        }
        if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr3) != 0) {
            pc98_cirrus_vga_register_memp_range(ld32(np2clvga + NP2CLVGA.VRAMWindowAddr3), 0x10000);
        }
        if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) != 0) {
            size = ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000;
            pc98_cirrus_vga_register_memp_range(ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2), size);
            if ((ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) & 0xfff00000) == 0 && Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2), 0x80000) >= 0) {
                pc98_cirrus_vga_register_memp_range(0x00f00000 + ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2), size);
                pc98_cirrus_vga_register_memp_range(0xfff00000 + ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2), size);
            }
        }
    }

    public static int vga_dumb_retrace(int s) {
        return ldu8(s + VGAState.st01) ^ (0x08 | 0x01);
    }

    public static int rgb_to_pixel8(int r, int g, int b) {
        return r >>> 5 << 5 | g >>> 5 << 2 | b >>> 6;
    }

    public static int rgb_to_pixel15(int r, int g, int b) {
        return r >>> 3 << 10 | g >>> 3 << 5 | b >>> 3;
    }

    public static int rgb_to_pixel15bgr(int r, int g, int b) {
        return b >>> 3 << 10 | g >>> 3 << 5 | r >>> 3;
    }

    public static int rgb_to_pixel16(int r, int g, int b) {
        return r >>> 3 << 11 | g >>> 2 << 5 | b >>> 3;
    }

    public static int rgb_to_pixel16bgr(int r, int g, int b) {
        return b >>> 3 << 11 | g >>> 2 << 5 | r >>> 3;
    }

    public static int rgb_to_pixel24(int r, int g, int b) {
        return r << 16 | g << 8 | b;
    }

    public static int rgb_to_pixel24bgr(int r, int g, int b) {
        return b << 16 | g << 8 | r;
    }

    public static int rgb_to_pixel32(int r, int g, int b) {
        return r << 16 | g << 8 | b;
    }

    public static int rgb_to_pixel32bgr(int r, int g, int b) {
        return b << 16 | g << 8 | r;
    }

    public static int rgb_to_pixel8_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel8(r, g, b);
        col |= col << 8;
        col |= col << 16;
        return col;
    }

    public static int rgb_to_pixel15_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel15(r, g, b);
        col |= col << 16;
        return col;
    }

    public static int rgb_to_pixel15bgr_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel15bgr(r, g, b);
        col |= col << 16;
        return col;
    }

    public static int rgb_to_pixel16_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel16(r, g, b);
        col |= col << 16;
        return col;
    }

    public static int rgb_to_pixel16bgr_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel16bgr(r, g, b);
        col |= col << 16;
        return col;
    }

    public static int rgb_to_pixel32_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel32(r, g, b);
        return col;
    }

    public static int rgb_to_pixel32bgr_dup(int r, int g, int b) {
        int col = 0;
        col = rgb_to_pixel32bgr(r, g, b);
        return col;
    }

    public static int ds_get_linesize(int ds) {
        return ld32(Wab.np2wab + NP2WAB.realWidth) * 4;
    }

    public static int ds_get_data(int ds) {
        return ld32(ld32(ds + DisplayState.surface) + DisplaySurface.data);
    }

    public static int ds_get_width(int ds) {
        return ld32(Wab.np2wab + NP2WAB.realWidth);
    }

    public static int ds_get_height(int ds) {
        return ld32(Wab.np2wab + NP2WAB.realHeight);
    }

    public static int ds_get_bits_per_pixel(int ds) {
        return 32;
    }

    public static int ds_get_bytes_per_pixel(int ds) {
        return 4;
    }

    public static void dpy_update(int s, int x, int y, int w, int h) {
        int dcl = ld32(s + DisplayState.listeners);
        while (dcl != 0) {
            Fn.V_IIIII(ld32(dcl + DisplayChangeListener.dpy_update)).call(s, x, y, w, h);
            dcl = ld32(dcl + DisplayChangeListener.next);
        }
    }

    /**
     *  raster operations
     */
    public static void cirrus_bitblt_rop_nop(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
    }

    public static void cirrus_bitblt_fill_nop(int s, int dst, int dstpitch, int bltwidth, int bltheight) {
    }

    public static void cirrus_bitblt_fgcol(int s) {
        int color = 0;
        switch (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth)) {
        case 1:
            st32(s + CirrusVGAState.cirrus_blt_fgcol, ldu8(s + CirrusVGAState.cirrus_shadow_gr1));
            break;
        case 2:
            color = ldu8(s + CirrusVGAState.cirrus_shadow_gr1) | ldu8(s + CirrusVGAState.gr + 0x11) << 8;
            st32(s + CirrusVGAState.cirrus_blt_fgcol, color & 0xffff);
            break;
        case 3:
            st32(s + CirrusVGAState.cirrus_blt_fgcol, ldu8(s + CirrusVGAState.cirrus_shadow_gr1) | ldu8(s + CirrusVGAState.gr + 0x11) << 8 | ldu8(s + CirrusVGAState.gr + 0x13) << 16);
            break;
        default:
        case 4:
            color = ldu8(s + CirrusVGAState.cirrus_shadow_gr1) | ldu8(s + CirrusVGAState.gr + 0x11) << 8 | ldu8(s + CirrusVGAState.gr + 0x13) << 16 | ldu8(s + CirrusVGAState.gr + 0x15) << 24;
            st32(s + CirrusVGAState.cirrus_blt_fgcol, color);
            break;
        }
    }

    public static void cirrus_bitblt_bgcol(int s) {
        int color = 0;
        switch (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth)) {
        case 1:
            st32(s + CirrusVGAState.cirrus_blt_bgcol, ldu8(s + CirrusVGAState.cirrus_shadow_gr0));
            break;
        case 2:
            color = ldu8(s + CirrusVGAState.cirrus_shadow_gr0) | ldu8(s + CirrusVGAState.gr + 0x10) << 8;
            st32(s + CirrusVGAState.cirrus_blt_bgcol, color & 0xffff);
            break;
        case 3:
            st32(s + CirrusVGAState.cirrus_blt_bgcol, ldu8(s + CirrusVGAState.cirrus_shadow_gr0) | ldu8(s + CirrusVGAState.gr + 0x10) << 8 | ldu8(s + CirrusVGAState.gr + 0x12) << 16);
            break;
        default:
        case 4:
            color = ldu8(s + CirrusVGAState.cirrus_shadow_gr0) | ldu8(s + CirrusVGAState.gr + 0x10) << 8 | ldu8(s + CirrusVGAState.gr + 0x12) << 16 | ldu8(s + CirrusVGAState.gr + 0x14) << 24;
            st32(s + CirrusVGAState.cirrus_blt_bgcol, color);
            break;
        }
    }

    public static void cirrus_invalidate_region(int s, int off_begin, int off_pitch, int bytesperline, int lines) {
        int y = 0;
        int off_cur = 0;
        int off_cur_end = 0;
        for (y = 0; y < lines; y++) {
            off_cur = off_begin;
            off_cur_end = off_cur + bytesperline & ld32(s + CirrusVGAState.cirrus_addr_mask);
            off_cur &= ~((1 << 12) - 1);
            while (off_cur < off_cur_end) {
                Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + off_cur);
                off_cur += 1 << 12;
            }
            off_begin += off_pitch;
        }
        cirrusvga_updated = 1;
    }

    public static int cirrus_bitblt_common_patterncopy(int s, int src) {
        int dst = 0;
        dst = ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask));
        if (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) >= 0 ? Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_height) * ld32(s + CirrusVGAState.cirrus_blt_dstpitch) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), 4096 * 1024) > 0 : Integer.compareUnsigned((ld32(s + CirrusVGAState.cirrus_blt_height) - 1) * -ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)) > 0) {
            return 0;
        }
        Fn.V_IIIIIII(ld32(s + CirrusVGAState.cirrus_rop)).call(s, dst, src, ld32(s + CirrusVGAState.cirrus_blt_dstpitch), 0, ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        cirrus_invalidate_region(s, ld32(s + CirrusVGAState.cirrus_blt_dstaddr), ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        cirrusvga_updated = 1;
        return 1;
    }

    /**
     * fill
     */
    public static int cirrus_bitblt_solidfill(int s, int blt_rop) {
        int rop_func = 0;
        if (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) >= 0 ? Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_height) * ld32(s + CirrusVGAState.cirrus_blt_dstpitch) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), 4096 * 1024) > 0 : Integer.compareUnsigned((ld32(s + CirrusVGAState.cirrus_blt_height) - 1) * -ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)) > 0) {
            return 0;
        }
        rop_func = ld32(cirrus_fill + ldu8(rop_to_index + blt_rop) * 16 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4);
        Fn.V_IIIII(rop_func).call(s, ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        cirrus_invalidate_region(s, ld32(s + CirrusVGAState.cirrus_blt_dstaddr), ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        cirrus_bitblt_reset(s);
        cirrusvga_updated = 1;
        return 1;
    }

    /**
     *  bitblt (video-to-video)
     */
    public static int cirrus_bitblt_videotovideo_patterncopy(int s) {
        return cirrus_bitblt_common_patterncopy(s, ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & ~7 & ld32(s + CirrusVGAState.cirrus_addr_mask)));
    }

    public static void cirrus_do_copy(int s, int dst, int src, int w, int h) {
        final int fp = enter(16);
        int sx = 0;
        int sy = 0;
        int dx = 0;
        int dy = 0;
        final int width_p = fp + 0;
        final int height_p = fp + 4;
        int depth = 0;
        int notify_ = 0;
        depth = Fn.I_I(ld32(s + CirrusVGAState.get_bpp)).call(s) / 8;
        if (depth == 0) {
            leave(fp + 16);
            return;
        }
        if (ld32(s + CirrusVGAState.cirrus_blt_srcpitch) == 0) {
            leave(fp + 16);
            return;
        }
        if (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) == 0) {
            leave(fp + 16);
            return;
        }
        Fn.V_III(ld32(s + CirrusVGAState.get_resolution)).call(s, width_p, height_p);
        // extra x, y
        sx = src % (ld32(s + CirrusVGAState.cirrus_blt_srcpitch) > 0 ? ld32(s + CirrusVGAState.cirrus_blt_srcpitch) : -ld32(s + CirrusVGAState.cirrus_blt_srcpitch)) / depth;
        sy = src / (ld32(s + CirrusVGAState.cirrus_blt_srcpitch) > 0 ? ld32(s + CirrusVGAState.cirrus_blt_srcpitch) : -ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
        dx = dst % (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) > 0 ? ld32(s + CirrusVGAState.cirrus_blt_dstpitch) : -ld32(s + CirrusVGAState.cirrus_blt_dstpitch)) / depth;
        dy = dst / (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) > 0 ? ld32(s + CirrusVGAState.cirrus_blt_dstpitch) : -ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
        // normalize width
        w /= depth;
        // if we're doing a backward copy, we have to adjust
        // our x/y to be the upper left corner (instead of the lower
        // right corner)
        if (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) < 0) {
            sx -= ld32(s + CirrusVGAState.cirrus_blt_width) / depth - 1;
            dx -= ld32(s + CirrusVGAState.cirrus_blt_width) / depth - 1;
            sy -= ld32(s + CirrusVGAState.cirrus_blt_height) - 1;
            dy -= ld32(s + CirrusVGAState.cirrus_blt_height) - 1;
        }
        // are we in the visible portion of memory?
        if (sx >= 0 && sy >= 0 && dx >= 0 && dy >= 0 && sx + w <= ld32(width_p) && sy + h <= ld32(height_p) && dx + w <= ld32(width_p) && dy + h <= ld32(height_p)) {
            notify_ = 1;
        }
        // make to sure only copy if it's a plain copy ROP
        if (ld32(s + CirrusVGAState.cirrus_rop) != Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_fwd_src && ld32(s + CirrusVGAState.cirrus_rop) != Cirrus_vga_rop_h.fp_cirrus_bitblt_rop_bkwd_src) {
            notify_ = 0;
        }
        // we have to flush all pending changes so that the copy
        // is generated at the appropriate moment in time
        if (notify_ != 0) {
            Cirrus_vga_h.vga_hw_update();
        }
        Fn.V_IIIIIII(ld32(s + CirrusVGAState.cirrus_rop)).call(s, ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_srcpitch), ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        cirrusvga_updated = 1;
        if (notify_ != 0) {
            Cirrus_vga_h.qemu_console_copy(ld32(s + CirrusVGAState.ds), sx, sy, dx, dy, ld32(s + CirrusVGAState.cirrus_blt_width) / depth, ld32(s + CirrusVGAState.cirrus_blt_height));
        }
        // we don't have to notify the display that this portion has
        // changed since qemu_console_copy implies this
        cirrus_invalidate_region(s, ld32(s + CirrusVGAState.cirrus_blt_dstaddr), ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        cirrusvga_updated = 1;
        leave(fp + 16);
    }

    public static int cirrus_bitblt_videotovideo_copy(int s) {
        if ((ld32(s + CirrusVGAState.cirrus_blt_dstpitch) >= 0 ? Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_height) * ld32(s + CirrusVGAState.cirrus_blt_dstpitch) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), 4096 * 1024) > 0 : Integer.compareUnsigned((ld32(s + CirrusVGAState.cirrus_blt_height) - 1) * -ld32(s + CirrusVGAState.cirrus_blt_dstpitch), ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)) > 0) || !(ldu8(rop_to_index + ldu8(s + CirrusVGAState.gr + 0x32)) == 0 || ldu8(rop_to_index + ldu8(s + CirrusVGAState.gr + 0x32)) == 2 || ldu8(rop_to_index + ldu8(s + CirrusVGAState.gr + 0x32)) == 4 || ldu8(rop_to_index + ldu8(s + CirrusVGAState.gr + 0x32)) == 6) && (ld32(s + CirrusVGAState.cirrus_blt_srcpitch) >= 0 ? Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_height) * ld32(s + CirrusVGAState.cirrus_blt_srcpitch) + (ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), 4096 * 1024) > 0 : Integer.compareUnsigned((ld32(s + CirrusVGAState.cirrus_blt_height) - 1) * -ld32(s + CirrusVGAState.cirrus_blt_srcpitch), ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)) > 0)) {
            // XXX: ソースを使用しないならソースの範囲外チェック不要。抜本解決必要
            return 0;
        }
        cirrus_do_copy(s, ld32(s + CirrusVGAState.cirrus_blt_dstaddr) - ld32(s + CirrusVGAState.start_addr), ld32(s + CirrusVGAState.cirrus_blt_srcaddr) - ld32(s + CirrusVGAState.start_addr), ld32(s + CirrusVGAState.cirrus_blt_width), ld32(s + CirrusVGAState.cirrus_blt_height));
        return 1;
    }

    /**
     *  bitblt (cpu-to-video)
     */
    public static void cirrus_bitblt_cputovideo_next(int s) {
        int copy_count = 0;
        int end_ptr = 0;
        if (ld32(s + CirrusVGAState.cirrus_srccounter) != 0) {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x40) != 0) {
                cirrus_bitblt_common_patterncopy(s, s + CirrusVGAState.cirrus_bltbuf);
                st32(s + CirrusVGAState.cirrus_srccounter, 0);
                cirrus_bitblt_dblbufferswitch();
                cirrus_bitblt_reset(s);
            } else {
                // at least one scan line
                do {
                    Fn.V_IIIIIII(ld32(s + CirrusVGAState.cirrus_rop)).call(s, ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_dstaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), s + CirrusVGAState.cirrus_bltbuf, 0, 0, ld32(s + CirrusVGAState.cirrus_blt_width), 1);
                    cirrus_invalidate_region(s, ld32(s + CirrusVGAState.cirrus_blt_dstaddr), 0, ld32(s + CirrusVGAState.cirrus_blt_width), 1);
                    st32(s + CirrusVGAState.cirrus_blt_dstaddr, ld32(s + CirrusVGAState.cirrus_blt_dstaddr) + ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
                    st32(s + CirrusVGAState.cirrus_srccounter, ld32(s + CirrusVGAState.cirrus_srccounter) - ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
                    if (Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_srccounter), 0) <= 0) {
                        // the_end
                        st32(s + CirrusVGAState.cirrus_srccounter, 0);
                        cirrus_bitblt_dblbufferswitch();
                        cirrus_bitblt_reset(s);
                        cirrusvga_updated = 1;
                        return;
                    }
                    // more bytes than needed can be transfered because of
                    // word alignment, so we keep them for the next line
                    // XXX: keep alignment to speed up transfer
                    end_ptr = s + CirrusVGAState.cirrus_bltbuf + ld32(s + CirrusVGAState.cirrus_blt_srcpitch);
                    copy_count = ld32(s + CirrusVGAState.cirrus_srcptr_end) - end_ptr;
                    if (copy_count >= 0 && Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_srcpitch) + copy_count, 8192) <= 0) {
                        Libc.memmove(s + CirrusVGAState.cirrus_bltbuf, end_ptr, copy_count);
                    }
                    st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf + copy_count);
                    if (Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_srcpitch), 8192) <= 0) {
                        st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
                    } else {
                        st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + 8192);
                    }
                } while (ld32(s + CirrusVGAState.cirrus_srcptr) >= ld32(s + CirrusVGAState.cirrus_srcptr_end));
            }
            cirrusvga_updated = 1;
        }
    }

    /**
     *  bitblt (video-to-cpu)
     */
    public static void cirrus_bitblt_videotocpu_next(int s) {
        if (ld32(s + CirrusVGAState.cirrus_srccounter) != 0) {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x40) != 0) {
                // XXX: not implemented
                // cirrus_bitblt_common_patterncopy(s, s->cirrus_bltbuf);
                st32(s + CirrusVGAState.cirrus_srccounter, 0);
                cirrus_bitblt_dblbufferswitch();
                cirrus_bitblt_reset(s);
            } else {
                st32(s + CirrusVGAState.cirrus_blt_srcaddr, ld32(s + CirrusVGAState.cirrus_blt_srcaddr) + ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
                st32(s + CirrusVGAState.cirrus_srccounter, ld32(s + CirrusVGAState.cirrus_srccounter) - ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
                if (Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_srccounter), 0) <= 0) {
                    // the_end
                    st32(s + CirrusVGAState.cirrus_srccounter, 0);
                    cirrus_bitblt_dblbufferswitch();
                    cirrus_bitblt_reset(s);
                    cirrusvga_updated = 1;
                    return;
                }
                Fn.V_IIIIIII(ld32(s + CirrusVGAState.cirrus_rop)).call(s, s + CirrusVGAState.cirrus_bltbuf, ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), 0, 0, ld32(s + CirrusVGAState.cirrus_blt_width), 1);
                st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf);
                if (Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_srcpitch), 8192) <= 0) {
                    st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
                } else {
                    st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + 8192);
                }
            }
            cirrusvga_updated = 1;
        }
    }

    /**
     *  bitblt wrapper
     */
    public static void cirrus_bitblt_reset(int s) {
        int need_update = 0;
        st8(s + CirrusVGAState.gr + 0x31, ldu8(s + CirrusVGAState.gr + 0x31) & ~(0x02 | 0x01 | 0x10));
        need_update = ld32(s + CirrusVGAState.cirrus_srcptr) != s + CirrusVGAState.cirrus_bltbuf || ld32(s + CirrusVGAState.cirrus_srcptr_end) != s + CirrusVGAState.cirrus_bltbuf ? 1 : 0;
        st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf);
        st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf);
        st32(s + CirrusVGAState.cirrus_srccounter, 0);
        if (need_update == 0) {
            return;
        }
        cirrus_update_memory_access(s);
    }

    public static int cirrus_bitblt_cputovideo(int s) {
        int w = 0;
        st8(s + CirrusVGAState.cirrus_blt_mode, ldu8(s + CirrusVGAState.cirrus_blt_mode) & ~0x04);
        st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf);
        st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x40) != 0) {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x80) != 0) {
                st32(s + CirrusVGAState.cirrus_blt_srcpitch, 8);
            } else {
                // XXX: check for 24 bpp
                st32(s + CirrusVGAState.cirrus_blt_srcpitch, 8 * 8 * ld32(s + CirrusVGAState.cirrus_blt_pixelwidth));
            }
            st32(s + CirrusVGAState.cirrus_srccounter, ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
        } else {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x80) != 0) {
                w = ld32(s + CirrusVGAState.cirrus_blt_width) / ld32(s + CirrusVGAState.cirrus_blt_pixelwidth);
                if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x01) != 0) {
                    st32(s + CirrusVGAState.cirrus_blt_srcpitch, w + 31 >> 5);
                } else {
                    st32(s + CirrusVGAState.cirrus_blt_srcpitch, w + 7 >> 3);
                }
            } else {
                // always align input size to 32 bits
                st32(s + CirrusVGAState.cirrus_blt_srcpitch, ld32(s + CirrusVGAState.cirrus_blt_width) + 3 & ~3);
            }
            st32(s + CirrusVGAState.cirrus_srccounter, ld32(s + CirrusVGAState.cirrus_blt_srcpitch) * ld32(s + CirrusVGAState.cirrus_blt_height));
        }
        st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf);
        if (Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_srcpitch), 8192) <= 0) {
            st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
        } else {
            st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + 8192);
        }
        cirrus_update_memory_access(s);
        return 1;
    }

    public static int cirrus_bitblt_videotocpu(int s) {
        // np21/w  bitblt (video to cpu) 暫定プログラム（cputovideoからの推測・正しいかは不明）
        int w = 0;
        st8(s + CirrusVGAState.cirrus_blt_mode, ldu8(s + CirrusVGAState.cirrus_blt_mode) & ~0x04);
        st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf);
        st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x40) != 0) {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x80) != 0) {
                st32(s + CirrusVGAState.cirrus_blt_dstpitch, 8);
            } else {
                // XXX: check for 24 bpp
                st32(s + CirrusVGAState.cirrus_blt_dstpitch, 8 * 8 * ld32(s + CirrusVGAState.cirrus_blt_pixelwidth));
            }
            st32(s + CirrusVGAState.cirrus_srccounter, ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
        } else {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x80) != 0) {
                w = ld32(s + CirrusVGAState.cirrus_blt_width) / ld32(s + CirrusVGAState.cirrus_blt_pixelwidth);
                if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x01) != 0) {
                    st32(s + CirrusVGAState.cirrus_blt_dstpitch, w + 31 >> 5);
                } else {
                    st32(s + CirrusVGAState.cirrus_blt_dstpitch, w + 7 >> 3);
                }
            } else {
                // always align input size to 32 bits
                st32(s + CirrusVGAState.cirrus_blt_dstpitch, ld32(s + CirrusVGAState.cirrus_blt_width) + 3 & ~3);
            }
            st32(s + CirrusVGAState.cirrus_srccounter, ld32(s + CirrusVGAState.cirrus_blt_dstpitch) * ld32(s + CirrusVGAState.cirrus_blt_height));
        }
        st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf);
        if (Integer.compareUnsigned(ld32(s + CirrusVGAState.cirrus_blt_dstpitch), 8192) <= 0) {
            st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
        } else {
            st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + 8192);
        }
        if (ld32(s + CirrusVGAState.cirrus_blt_dstpitch) < 0) {
            cirrus_update_memory_access(s);
        }
        cirrus_update_memory_access(s);
        Libc.memset(s + CirrusVGAState.cirrus_bltbuf, 0, ld32(s + CirrusVGAState.cirrus_blt_width));
        // Copy 1st data
        Fn.V_IIIIIII(ld32(s + CirrusVGAState.cirrus_rop)).call(s, s + CirrusVGAState.cirrus_bltbuf, ld32(s + CirrusVGAState.vram_ptr) + (ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & ld32(s + CirrusVGAState.cirrus_addr_mask)), 0, 0, ld32(s + CirrusVGAState.cirrus_blt_width), 1);
        cirrusvga_updated = 1;
        return 1;
    }

    public static int cirrus_bitblt_videotovideo(int s) {
        int ret = 0;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x40) != 0) {
            ret = cirrus_bitblt_videotovideo_patterncopy(s);
        } else {
            ret = cirrus_bitblt_videotovideo_copy(s);
        }
        if (ret != 0) {
            cirrus_bitblt_reset(s);
        }
        cirrus_bitblt_dblbufferswitch();
        return ret;
    }

    public static void cirrus_bitblt_start(int s) {
        int blt_rop = 0;
        L1: {
            st8(s + CirrusVGAState.gr + 0x31, ldu8(s + CirrusVGAState.gr + 0x31) | 0x01);
            st32(s + CirrusVGAState.cirrus_blt_width, (ldu8(s + CirrusVGAState.gr + 0x20) | ldu8(s + CirrusVGAState.gr + 0x21) << 8) + 1);
            st32(s + CirrusVGAState.cirrus_blt_height, (ldu8(s + CirrusVGAState.gr + 0x22) | ldu8(s + CirrusVGAState.gr + 0x23) << 8) + 1);
            st32(s + CirrusVGAState.cirrus_blt_dstpitch, ldu8(s + CirrusVGAState.gr + 0x24) | ldu8(s + CirrusVGAState.gr + 0x25) << 8);
            st32(s + CirrusVGAState.cirrus_blt_srcpitch, ldu8(s + CirrusVGAState.gr + 0x26) | ldu8(s + CirrusVGAState.gr + 0x27) << 8);
            st32(s + CirrusVGAState.cirrus_blt_dstaddr, ldu8(s + CirrusVGAState.gr + 0x28) | ldu8(s + CirrusVGAState.gr + 0x29) << 8 | ldu8(s + CirrusVGAState.gr + 0x2a) << 16);
            st32(s + CirrusVGAState.cirrus_blt_srcaddr, ldu8(s + CirrusVGAState.gr + 0x2c) | ldu8(s + CirrusVGAState.gr + 0x2d) << 8 | ldu8(s + CirrusVGAState.gr + 0x2e) << 16);
            st8(s + CirrusVGAState.cirrus_blt_mode, ldu8(s + CirrusVGAState.gr + 0x30));
            blt_rop = ldu8(s + CirrusVGAState.gr + 0x32);
            if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
                st8(s + CirrusVGAState.cirrus_blt_modeext, ldu8(s + CirrusVGAState.gr + 0x33));
            } else {
                st8(s + CirrusVGAState.cirrus_blt_modeext, 0);
            }
            switch (ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x30) {
            case 0x00:
                st32(s + CirrusVGAState.cirrus_blt_pixelwidth, 1);
                break;
            case 0x10:
                st32(s + CirrusVGAState.cirrus_blt_pixelwidth, 2);
                break;
            case 0x20:
                st32(s + CirrusVGAState.cirrus_blt_pixelwidth, 3);
                break;
            case 0x30:
                st32(s + CirrusVGAState.cirrus_blt_pixelwidth, 4);
                break;
            default:
                break L1;
            }
            st8(s + CirrusVGAState.cirrus_blt_mode, ldu8(s + CirrusVGAState.cirrus_blt_mode) & ~0x30);
            if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & (0x04 | 0x02)) == (0x04 | 0x02)) {
                break L1;
            }
            if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x04) != 0 && (ldu8(s + CirrusVGAState.cirrus_blt_mode) & (0x02 | 0x08 | 0x40 | 0x80)) == (0x40 | 0x80)) {
                cirrus_bitblt_fgcol(s);
                cirrus_bitblt_solidfill(s, blt_rop);
            } else {
                if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & (0x80 | 0x40)) == 0x80) {
                    if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x08) != 0) {
                        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
                            cirrus_bitblt_bgcol(s);
                        } else {
                            cirrus_bitblt_fgcol(s);
                        }
                        st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_colorexpand_transp + ldu8(rop_to_index + blt_rop) * 16 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                    } else {
                        cirrus_bitblt_fgcol(s);
                        cirrus_bitblt_bgcol(s);
                        st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_colorexpand + ldu8(rop_to_index + blt_rop) * 16 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                    }
                } else if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x40) != 0) {
                    if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x80) != 0) {
                        if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x08) != 0) {
                            if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
                                cirrus_bitblt_bgcol(s);
                            } else {
                                cirrus_bitblt_fgcol(s);
                            }
                            st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_colorexpand_pattern_transp + ldu8(rop_to_index + blt_rop) * 16 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                        } else {
                            cirrus_bitblt_fgcol(s);
                            cirrus_bitblt_bgcol(s);
                            st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_colorexpand_pattern + ldu8(rop_to_index + blt_rop) * 16 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                        }
                    } else {
                        st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_patternfill + ldu8(rop_to_index + blt_rop) * 16 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                    }
                } else {
                    if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x08) != 0) {
                        if (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) > 2) {
                            Libc.printf(s_0, 0);
                            break L1;
                        }
                        if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x01) != 0) {
                            st32(s + CirrusVGAState.cirrus_blt_dstpitch, -ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
                            st32(s + CirrusVGAState.cirrus_blt_srcpitch, -ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
                            st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_bkwd_transp_rop + ldu8(rop_to_index + blt_rop) * 8 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                        } else {
                            st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_fwd_transp_rop + ldu8(rop_to_index + blt_rop) * 8 + (ld32(s + CirrusVGAState.cirrus_blt_pixelwidth) - 1) * 4));
                        }
                    } else {
                        if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x01) != 0) {
                            st32(s + CirrusVGAState.cirrus_blt_dstpitch, -ld32(s + CirrusVGAState.cirrus_blt_dstpitch));
                            st32(s + CirrusVGAState.cirrus_blt_srcpitch, -ld32(s + CirrusVGAState.cirrus_blt_srcpitch));
                            st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_bkwd_rop + ldu8(rop_to_index + blt_rop) * 4));
                        } else {
                            st32(s + CirrusVGAState.cirrus_rop, ld32(cirrus_fwd_rop + ldu8(rop_to_index + blt_rop) * 4));
                        }
                    }
                }
                // setup bitblt engine.
                if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x04) != 0) {
                    if (cirrus_bitblt_cputovideo(s) == 0) {
                        break L1;
                    }
                } else if ((ldu8(s + CirrusVGAState.cirrus_blt_mode) & 0x02) != 0) {
                    if (cirrus_bitblt_videotocpu(s) == 0) {
                        break L1;
                    }
                } else {
                    if (cirrus_bitblt_videotovideo(s) == 0) {
                        break L1;
                    }
                }
            }
            return;
        }
        cirrus_bitblt_reset(s);
    }

    public static void cirrus_write_bitblt(int s, int reg_value) {
        int old_value = 0;
        old_value = ldu8(s + CirrusVGAState.gr + 0x31);
        st8(s + CirrusVGAState.gr + 0x31, reg_value & 0xee);
        if ((old_value & 0x04) != 0 && (reg_value & 0x04) == 0) {
            if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
                cirrus_bitblt_reset(s);
            } else {
                cirrus_bitblt_start(s);
                // XXX: Win2000のハードウェアアクセラレーションを正常に動かすのに必要。根拠無し。
                if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
                    // XXX: Win3.1の最初のBitBltが無視される問題の回避策
                    if ((old_value & 0x04) == 0) {
                        cirrus_bitblt_reset(s);
                    }
                } else {
                    cirrus_bitblt_reset(s);
                }
            }
        } else if ((old_value & 0x02) == 0 && (reg_value & 0x02) != 0) {
            cirrus_bitblt_start(s);
        }
    }

    public static void cirrus_bitblt_dblbufferswitch() {
        int s = cirrusvga;
        if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
            if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x10) != 0) {
                if ((ldu8(s + CirrusVGAState.cr + 0x5e) & 0x7) == 0x7) {
                    st8(s + CirrusVGAState.graphics_dblbuf_index, ldu8(s + CirrusVGAState.graphics_dblbuf_index) + 1 & 0x1);
                }
                if ((ldu8(s + CirrusVGAState.cr + 0x5e) & 0x30) == 0x30) {
                    st8(s + CirrusVGAState.videowindow_dblbuf_index, ldu8(s + CirrusVGAState.videowindow_dblbuf_index) + 1 & 0x1);
                }
            }
        }
    }

    /**
     *  basic parameters
     */
    public static void cirrus_get_offsets(int s1, int pline_offset, int pstart_addr, int pline_compare) {
        int s = s1;
        int start_addr = 0;
        int line_offset = 0;
        int line_compare = 0;
        line_offset = ldu8(s + CirrusVGAState.cr + 0x13) | (ldu8(s + CirrusVGAState.cr + 0x1b) & 0x10) << 4;
        line_offset <<= 3;
        st32(pline_offset, line_offset);
        start_addr = ldu8(s + CirrusVGAState.cr + 0x0c) << 8 | ldu8(s + CirrusVGAState.cr + 0x0d) | (ldu8(s + CirrusVGAState.cr + 0x1b) & 0x01) << 16 | (ldu8(s + CirrusVGAState.cr + 0x1b) & 0x0c) << 15 | (ldu8(s + CirrusVGAState.cr + 0x1d) & 0x80) << 12;
        st32(pstart_addr, start_addr);
        line_compare = ldu8(s + CirrusVGAState.cr + 0x18) | (ldu8(s + CirrusVGAState.cr + 0x07) & 0x10) << 4 | (ldu8(s + CirrusVGAState.cr + 0x09) & 0x40) << 3;
        st32(pline_compare, line_compare);
    }

    public static int cirrus_get_bpp16_depth(int s) {
        int ret = 16;
        switch (ldu8(s + CirrusVGAState.cirrus_hidden_dac_data) & 0xf) {
        case 0:
            ret = 15;
            break;
            // Sierra HiColor
        case 1:
            ret = 16;
            break;
            // XGA HiColor
        default:
            ret = 15;
            // XXX
            break;
        }
        return ret;
    }

    public static int cirrus_get_bpp(int s1) {
        int s = s1;
        int ret = 8;
        if ((ldu8(s + CirrusVGAState.sr + 0x07) & 0x01) != 0) {
            // Cirrus SVGA
            switch (ldu8(s + CirrusVGAState.sr + 0x07) & 0x0e) {
            case 0x00:
                ret = 8;
                break;
            case 0x02:
                ret = cirrus_get_bpp16_depth(s);
                break;
            case 0x04:
                ret = 24;
                break;
            case 0x06:
                ret = cirrus_get_bpp16_depth(s);
                break;
            case 0x08:
                ret = 32;
                break;
            default:
                ret = 8;
                break;
            }
        } else {
            // ret = 8;
            // VGA
            ret = 0;
        }
        return ret;
    }

    public static void cirrus_get_resolution(int s, int pwidth, int pheight) {
        int width = 0;
        int height = 0;
        width = (ldu8(s + VGAState.cr + 0x01) + 1) * 8;
        height = ldu8(s + VGAState.cr + 0x12) | (ldu8(s + VGAState.cr + 0x07) & 0x02) << 7 | (ldu8(s + VGAState.cr + 0x07) & 0x40) << 3;
        height = height + 1;
        // interlace support
        if ((ldu8(s + VGAState.cr + 0x1a) & 0x01) != 0) {
            height = height * 2;
        }
        if (width == 320) {
            height /= 2;
        }
        // XXX: Win98で表示がおかしくなるのでとりあえず仮
        if (width == 400) {
            height = 300;
        }
        // XXX: Win98で表示がおかしくなるのでとりあえず仮
        if (width == 512) {
            height = 384;
        }
        // XXX: Win98で表示がおかしくなるのでとりあえず仮
        if (height >= width * 3 / 4 * 2) {
            height /= 2;
        }
        // WSN 1280x1024
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            // XXX: WSN用やっつけ修正
            if (width == 1280) {
                height = 1024;
            }
        }
        st32(pwidth, width);
        st32(pheight, height);
    }

    /**
     * bank memory
     */
    public static void cirrus_update_bank_ptr(int s, int bank_index) {
        int offset = 0;
        int limit = 0;
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
            offset = ldu8(s + CirrusVGAState.gr + (0x09 + bank_index));
        } else {
            offset = ldu8(s + CirrusVGAState.gr + 0x09);
        }
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
            offset <<= 14;
        } else {
            offset <<= 12;
        }
        if (Integer.compareUnsigned(ld32(s + CirrusVGAState.real_vram_size), offset) <= 0) {
            limit = 0;
        } else {
            limit = ld32(s + CirrusVGAState.real_vram_size) - offset;
        }
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) == 0 && bank_index != 0) {
            if (Integer.compareUnsigned(limit, 0x8000) > 0) {
                offset += 0x8000;
                limit -= 0x8000;
            } else {
                limit = 0;
            }
        }
        if (limit != 0) {
            // Thinking about changing bank base? First, drop the dirty bitmap information
            // on the current location, otherwise we lose this pointer forever
            if (ld32(s + CirrusVGAState.lfb_vram_mapped) != 0) {
                int base_addr = Cirrus_vga_h.isa_mem_base + 0xF80000 + bank_index * 0x8000;
                Cirrus_vga_h.cpu_physical_sync_dirty_bitmap(base_addr, base_addr + 0x8000);
            }
            st32(s + CirrusVGAState.cirrus_bank_base + bank_index * 4, offset);
            st32(s + CirrusVGAState.cirrus_bank_limit + bank_index * 4, limit);
        } else {
            st32(s + CirrusVGAState.cirrus_bank_base + bank_index * 4, 0);
            st32(s + CirrusVGAState.cirrus_bank_limit + bank_index * 4, 0);
        }
    }

    /**
     *  I/O access between 0x3c4-0x3c5
     */
    public static int cirrus_hook_read_sr(int s, int reg_index, int reg_value) {
        switch (reg_index) {
        case 0x00:
        case 0x01:
        case 0x02:
        case 0x03:
        case 0x04:
            return 0;
        case 0x06:
            st32(reg_value, ldu8(s + CirrusVGAState.sr + reg_index));
            break;
        case 0x10:
        case 0x30:
        case 0x50:
        case 0x70:
        case 0x90:
        case 0xb0:
        case 0xd0:
        case 0xf0:
            st32(reg_value, ldu8(s + CirrusVGAState.sr + 0x10));
            break;
        case 0x11:
        case 0x31:
        case 0x51:
        case 0x71:
        case 0x91:
        case 0xb1:
        case 0xd1:
        case 0xf1:
            st32(reg_value, ldu8(s + CirrusVGAState.sr + 0x11));
            break;
        case 0x05:
        case 0x07:
            st32(reg_value, ldu8(s + CirrusVGAState.sr + reg_index));
            break;
        case 0x08:
            if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 && ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                st32(reg_value, st8(cirrusvga + CirrusVGAState.sr + 0x08, 0xFE));
                break;
            }
        case 0x09:
        case 0x0a:
        case 0x0b:
        case 0x0c:
        case 0x0d:
        case 0x0e:
        case 0x0f:
        case 0x12:
        case 0x13:
        case 0x14:
        case 0x15:
        case 0x16:
        case 0x17:
        case 0x18:
        case 0x19:
        case 0x1a:
        case 0x1b:
        case 0x1c:
        case 0x1d:
        case 0x1e:
        case 0x1f:
            st32(reg_value, ldu8(s + CirrusVGAState.sr + reg_index));
            break;
        default:
            st32(reg_value, 0xff);
            break;
        }
        return 1;
    }

    public static int cirrus_hook_write_sr(int s, int reg_index, int reg_value) {
        switch (reg_index) {
        case 0x00:
        case 0x01:
        case 0x02:
        case 0x03:
        case 0x04:
            return 0;
        case 0x06:
            reg_value &= 0x17;
            if (reg_value == 0x12) {
                st8(s + CirrusVGAState.sr + reg_index, 0x12);
            } else {
                st8(s + CirrusVGAState.sr + reg_index, 0x0f);
            }
            break;
        case 0x10:
        case 0x30:
        case 0x50:
        case 0x70:
        case 0x90:
        case 0xb0:
        case 0xd0:
        case 0xf0:
            st8(s + CirrusVGAState.sr + 0x10, reg_value & 0xff);
            st32(s + CirrusVGAState.hw_cursor_x, reg_value << 3 | reg_index >>> 5);
            cirrusvga_updated = 1;
            break;
        case 0x11:
        case 0x31:
        case 0x51:
        case 0x71:
        case 0x91:
        case 0xb1:
        case 0xd1:
        case 0xf1:
            st8(s + CirrusVGAState.sr + 0x11, reg_value & 0xff);
            st32(s + CirrusVGAState.hw_cursor_y, reg_value << 3 | reg_index >>> 5);
            cirrusvga_updated = 1;
            break;
        case 0x07:
        case 0x08:
        case 0x09:
        case 0x0a:
        case 0x0b:
        case 0x0c:
        case 0x0d:
        case 0x0e:
        case 0x0f:
        case 0x12:
        case 0x13:
        case 0x14:
        case 0x15:
        case 0x16:
        case 0x18:
        case 0x19:
        case 0x1a:
        case 0x1b:
        case 0x1c:
        case 0x1d:
        case 0x1e:
        case 0x1f:
            if (reg_index == 0x07 && Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) < 0 && ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                st8(s + CirrusVGAState.sr + reg_index, ldu8(s + CirrusVGAState.sr + reg_index) & 0xf0 | reg_value & 0x0f);
            } else {
                st8(s + CirrusVGAState.sr + reg_index, reg_value & 0xff);
            }
            cirrus_update_memory_access(s);
            break;
        case 0x17:
            st8(s + CirrusVGAState.sr + reg_index, ldu8(s + CirrusVGAState.sr + reg_index) & 0x38 | reg_value & 0xc7);
            cirrus_update_memory_access(s);
            break;
        default:
            break;
        }
        return 1;
    }

    /**
     *  I/O access at 0x3c6
     */
    public static void cirrus_read_hidden_dac(int s, int reg_value) {
        st32(reg_value, 0xff);
        if (st8(s + CirrusVGAState.cirrus_hidden_dac_lockindex, ldu8(s + CirrusVGAState.cirrus_hidden_dac_lockindex) + 1 & 0xff) == 5) {
            st32(reg_value, ldu8(s + CirrusVGAState.cirrus_hidden_dac_data));
            st8(s + CirrusVGAState.cirrus_hidden_dac_lockindex, 0);
        }
    }

    public static void cirrus_write_hidden_dac(int s, int reg_value) {
        if (ldu8(s + CirrusVGAState.cirrus_hidden_dac_lockindex) == 4) {
            st8(s + CirrusVGAState.cirrus_hidden_dac_data, reg_value & 0xff);
        }
        st8(s + CirrusVGAState.cirrus_hidden_dac_lockindex, 0);
    }

    /**
     *  I/O access at 0x3c9
     */
    public static int cirrus_hook_read_palette(int s, int reg_value) {
        if ((ldu8(s + CirrusVGAState.sr + 0x12) & 0x02) == 0) {
            return 0;
        }
        st32(reg_value, ldu8(s + CirrusVGAState.cirrus_hidden_palette + ((ldu8(s + CirrusVGAState.dac_read_index) & 0x0f) * 3 + ldu8(s + CirrusVGAState.dac_sub_index))));
        if (st8(s + CirrusVGAState.dac_sub_index, ldu8(s + CirrusVGAState.dac_sub_index) + 1 & 0xff) == 3) {
            st8(s + CirrusVGAState.dac_sub_index, 0);
            st8(s + CirrusVGAState.dac_read_index, ldu8(s + CirrusVGAState.dac_read_index) + 1 & 0xff);
        }
        return 1;
    }

    public static int cirrus_hook_write_palette(int s, int reg_value) {
        if ((ldu8(s + CirrusVGAState.sr + 0x12) & 0x02) == 0) {
            return 0;
        }
        st8(s + CirrusVGAState.dac_cache + ldu8(s + CirrusVGAState.dac_sub_index), reg_value & 0xff);
        if (st8(s + CirrusVGAState.dac_sub_index, ldu8(s + CirrusVGAState.dac_sub_index) + 1 & 0xff) == 3) {
            Libc.memcpy(s + CirrusVGAState.cirrus_hidden_palette + (ldu8(s + CirrusVGAState.dac_write_index) & 0x0f) * 3, s + CirrusVGAState.dac_cache, 3);
            // XXX update cursor
            st8(s + CirrusVGAState.dac_sub_index, 0);
            st8(s + CirrusVGAState.dac_write_index, ldu8(s + CirrusVGAState.dac_write_index) + 1 & 0xff);
            cirrusvga_updated = 1;
        }
        return 1;
    }

    /**
     *  I/O access between 0x3ce-0x3cf
     */
    public static int cirrus_hook_read_gr(int s, int reg_index, int reg_value) {
        switch (reg_index) {
        case 0x00:
            st32(reg_value, ldu8(s + CirrusVGAState.cirrus_shadow_gr0));
            return 1;
        case 0x01:
            st32(reg_value, ldu8(s + CirrusVGAState.cirrus_shadow_gr1));
            return 1;
        case 0x02:
        case 0x03:
        case 0x04:
            return 0;
        case 0x06:
            st32(reg_value, ldu8(s + CirrusVGAState.gr + 0x06));
            return 1;
        case 0x07:
        case 0x08:
            return 0;
        case 0x05:
        default:
            break;
        }
        if (Integer.compareUnsigned(reg_index, 0x3a) < 0) {
            st32(reg_value, ldu8(s + CirrusVGAState.gr + reg_index));
        } else {
            st32(reg_value, 0xff);
        }
        return 1;
    }

    public static int cirrus_hook_write_gr(int s, int reg_index, int reg_value) {
        switch (reg_index) {
        case 0x00:
            st8(s + CirrusVGAState.cirrus_shadow_gr0, reg_value & 0xff);
            return 0;
        case 0x01:
            st8(s + CirrusVGAState.cirrus_shadow_gr1, reg_value & 0xff);
            return 0;
        case 0x02:
        case 0x03:
        case 0x04:
            return 0;
        case 0x06:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0x0f);
            cirrus_update_memory_access(s);
            break;
        case 0x07:
        case 0x08:
            return 0;
        case 0x05:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0x7f);
            cirrus_update_memory_access(s);
            break;
        case 0x09:
        case 0x0A:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0xff);
            cirrus_update_bank_ptr(s, 0);
            cirrus_update_bank_ptr(s, 1);
            cirrus_update_memory_access(s);
            break;
        case 0x0B:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0xff);
            cirrus_update_bank_ptr(s, 0);
            cirrus_update_bank_ptr(s, 1);
            cirrus_update_memory_access(s);
            break;
        case 0x0e:
        case 0x10:
        case 0x11:
        case 0x12:
        case 0x13:
        case 0x14:
        case 0x15:
        case 0x20:
        case 0x22:
        case 0x24:
        case 0x26:
        case 0x28:
        case 0x29:
        case 0x2c:
        case 0x2d:
        case 0x2f:
        case 0x30:
        case 0x32:
        case 0x34:
        case 0x35:
        case 0x38:
        case 0x39:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0xff);
            break;
        case 0x21:
        case 0x23:
        case 0x25:
        case 0x27:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0x1f);
            break;
        case 0x2a:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0x3f);
            // if auto start mode, starts bit blt now
            if ((ldu8(s + CirrusVGAState.gr + 0x31) & 0x80) != 0) {
                cirrus_bitblt_start(s);
            }
            break;
        case 0x2e:
            st8(s + CirrusVGAState.gr + reg_index, reg_value & 0x3f);
            break;
        case 0x31:
            cirrus_write_bitblt(s, reg_value);
            // cirrus_write_bitblt(s, reg_value);
            break;
        case 0x33:
            if (ld32(s + CirrusVGAState.device_id) != 0x2E << 2 || ((ldu8(s + CirrusVGAState.gr + 0x0e) & 0x20) != 0 || (ldu8(s + CirrusVGAState.gr + 0x31) & 0x80) != 0) && (ldu8(s + CirrusVGAState.cr + 0x5e) & 0x20) != 0) {
                st8(s + CirrusVGAState.gr + reg_index, reg_value & 0xff);
            }
            break;
        default:
            break;
        }
        return 1;
    }

    /**
     *  I/O access between 0x3d4-0x3d5
     */
    public static int cirrus_hook_read_cr(int s, int reg_index, int reg_value) {
        switch (reg_index) {
        case 0x00:
        case 0x01:
        case 0x02:
        case 0x03:
        case 0x04:
        case 0x05:
        case 0x06:
        case 0x07:
        case 0x08:
        case 0x09:
        case 0x0a:
        case 0x0b:
        case 0x0c:
        case 0x0d:
        case 0x0e:
        case 0x0f:
        case 0x10:
        case 0x11:
        case 0x12:
        case 0x13:
        case 0x14:
        case 0x15:
        case 0x16:
        case 0x17:
        case 0x18:
            return 0;
        case 0x24:
            st32(reg_value, ld32(s + CirrusVGAState.ar_flip_flop) << 7);
            break;
        case 0x19:
        case 0x1a:
        case 0x1b:
        case 0x1c:
        case 0x1d:
        case 0x22:
            st32(reg_value, ldu8(s + CirrusVGAState.cr + reg_index));
            break;
        case 0x25:
            st32(reg_value, ldu8(s + CirrusVGAState.cr + reg_index));
            break;
        case 0x27:
            if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                st32(reg_value, ldu8(s + CirrusVGAState.cr + reg_index));
            } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
                st32(reg_value, 0x26 << 2);
            } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
                st32(reg_value, 0x2A << 2);
            } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                st32(reg_value, 0x2A << 2);
            } else {
                st32(reg_value, ldu8(s + CirrusVGAState.cr + reg_index));
            }
            st8(s + CirrusVGAState.cr + 0x5e, ldu8(s + CirrusVGAState.cr + 0x5e) | 0x20);
            // XXX: Part IDを読んだらGR33を書き込み可能にする（WinNT4専用の不具合回避）
            break;
        case 0x28:
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
                st32(reg_value, 0x03);
            } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                st32(reg_value, 0x03);
            }
            break;
        case 0x26:
            st32(reg_value, ldu8(s + CirrusVGAState.ar_index) & 0x3f);
            break;
        case 0x31:
        case 0x32:
        case 0x33:
        case 0x34:
        case 0x35:
        case 0x36:
        case 0x37:
        case 0x38:
        case 0x39:
        case 0x3a:
        case 0x3b:
        case 0x3c:
        case 0x3d:
        case 0x3e:
        case 0x3f:
        case 0x5d:
            if (ld32(s + CirrusVGAState.device_id) >= 0x2C << 2) {
                st32(reg_value, ldu8(s + CirrusVGAState.cr + reg_index));
            }
            break;
        case 0x5e:
            if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
                st32(reg_value, ldu8(s + CirrusVGAState.cr + reg_index));
            }
            break;
        default:
            break;
        }
        return 1;
    }

    public static int cirrus_hook_write_cr(int s, int reg_index, int reg_value) {
        switch (reg_index) {
        case 0x00:
        case 0x01:
        case 0x02:
        case 0x03:
        case 0x04:
        case 0x05:
        case 0x06:
        case 0x07:
        case 0x08:
        case 0x09:
        case 0x0a:
        case 0x0b:
        case 0x0c:
        case 0x0d:
        case 0x0e:
        case 0x0f:
        case 0x10:
        case 0x11:
        case 0x12:
        case 0x13:
        case 0x14:
        case 0x15:
        case 0x16:
        case 0x17:
        case 0x18:
            return 0;
        case 0x19:
        case 0x1a:
        case 0x1b:
        case 0x1c:
        case 0x1d:
            st8(s + CirrusVGAState.cr + reg_index, reg_value & 0xff);
            break;
        case 0x22:
        case 0x24:
        case 0x26:
        case 0x27:
            break;
        case 0x31:
        case 0x32:
        case 0x33:
        case 0x34:
        case 0x35:
        case 0x36:
        case 0x37:
        case 0x38:
        case 0x39:
        case 0x3a:
        case 0x3b:
        case 0x3c:
        case 0x3d:
        case 0x3e:
        case 0x3f:
        case 0x5d:
            if (ld32(s + CirrusVGAState.device_id) >= 0x2C << 2) {
                st8(s + CirrusVGAState.cr + reg_index, reg_value & 0xff);
            }
            break;
        case 0x5e:
            if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
                st8(s + CirrusVGAState.cr + reg_index, reg_value & 0xff);
                switch (reg_value & 0x7) {
                case 0:
                    st8(s + CirrusVGAState.graphics_dblbuf_index, 0);
                    break;
                case 1:
                    break;
                case 2:
                    st8(s + CirrusVGAState.graphics_dblbuf_index, 0);
                    break;
                case 3:
                    st8(s + CirrusVGAState.graphics_dblbuf_index, 1);
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                }
            }
            break;
        case 0x25:
        default:
            break;
        }
        return 1;
    }

    /**
     *  memory-mapped I/O (bitblt)
     */
    public static int cirrus_mmio_blt_read(int s, int address) {
        final int fp = enter(16);
        final int value_p = fp + 0;
        st32(value_p, 0xff);
        switch (address) {
        case 0:
            cirrus_hook_read_gr(s, 0x00, value_p);
            break;
        case 1:
            cirrus_hook_read_gr(s, 0x10, value_p);
            break;
        case 2:
            cirrus_hook_read_gr(s, 0x12, value_p);
            break;
        case 3:
            cirrus_hook_read_gr(s, 0x14, value_p);
            break;
        case 4:
            cirrus_hook_read_gr(s, 0x01, value_p);
            break;
        case 5:
            cirrus_hook_read_gr(s, 0x11, value_p);
            break;
        case 6:
            cirrus_hook_read_gr(s, 0x13, value_p);
            break;
        case 7:
            cirrus_hook_read_gr(s, 0x15, value_p);
            break;
        case 8:
            cirrus_hook_read_gr(s, 0x20, value_p);
            break;
        case 9:
            cirrus_hook_read_gr(s, 0x21, value_p);
            break;
        case 10:
            cirrus_hook_read_gr(s, 0x22, value_p);
            break;
        case 11:
            cirrus_hook_read_gr(s, 0x23, value_p);
            break;
        case 12:
            cirrus_hook_read_gr(s, 0x24, value_p);
            break;
        case 13:
            cirrus_hook_read_gr(s, 0x25, value_p);
            break;
        case 14:
            cirrus_hook_read_gr(s, 0x26, value_p);
            break;
        case 15:
            cirrus_hook_read_gr(s, 0x27, value_p);
            break;
        case 16:
            cirrus_hook_read_gr(s, 0x28, value_p);
            break;
        case 17:
            cirrus_hook_read_gr(s, 0x29, value_p);
            break;
        case 18:
            cirrus_hook_read_gr(s, 0x2a, value_p);
            break;
        case 20:
            cirrus_hook_read_gr(s, 0x2c, value_p);
            break;
        case 21:
            cirrus_hook_read_gr(s, 0x2d, value_p);
            break;
        case 22:
            cirrus_hook_read_gr(s, 0x2e, value_p);
            break;
        case 0x17:
            cirrus_hook_read_gr(s, 0x2f, value_p);
            break;
        case 0x18:
            cirrus_hook_read_gr(s, 0x30, value_p);
            break;
        case 0x1a:
            cirrus_hook_read_gr(s, 0x32, value_p);
            break;
        case 0x1b:
            cirrus_hook_read_gr(s, 0x33, value_p);
            break;
        case 28:
            cirrus_hook_read_gr(s, 0x34, value_p);
            break;
        case 29:
            cirrus_hook_read_gr(s, 0x35, value_p);
            break;
        case 32:
            cirrus_hook_read_gr(s, 0x38, value_p);
            break;
        case 33:
            cirrus_hook_read_gr(s, 0x39, value_p);
            break;
        case 0x40:
            cirrus_hook_read_gr(s, 0x31, value_p);
            break;
        default:
            break;
        }
        return leave(fp + 16, ld32(value_p) & 0xff);
    }

    public static void cirrus_mmio_blt_write(int s, int address, int value) {
        switch (address) {
        case 0:
            cirrus_hook_write_gr(s, 0x00, value);
            break;
        case 1:
            cirrus_hook_write_gr(s, 0x10, value);
            break;
        case 2:
            cirrus_hook_write_gr(s, 0x12, value);
            break;
        case 3:
            cirrus_hook_write_gr(s, 0x14, value);
            break;
        case 4:
            cirrus_hook_write_gr(s, 0x01, value);
            break;
        case 5:
            cirrus_hook_write_gr(s, 0x11, value);
            break;
        case 6:
            cirrus_hook_write_gr(s, 0x13, value);
            break;
        case 7:
            cirrus_hook_write_gr(s, 0x15, value);
            break;
        case 8:
            cirrus_hook_write_gr(s, 0x20, value);
            break;
        case 9:
            cirrus_hook_write_gr(s, 0x21, value);
            break;
        case 10:
            cirrus_hook_write_gr(s, 0x22, value);
            break;
        case 11:
            cirrus_hook_write_gr(s, 0x23, value);
            break;
        case 12:
            cirrus_hook_write_gr(s, 0x24, value);
            break;
        case 13:
            cirrus_hook_write_gr(s, 0x25, value);
            break;
        case 14:
            cirrus_hook_write_gr(s, 0x26, value);
            break;
        case 15:
            cirrus_hook_write_gr(s, 0x27, value);
            break;
        case 16:
            cirrus_hook_write_gr(s, 0x28, value);
            break;
        case 17:
            cirrus_hook_write_gr(s, 0x29, value);
            break;
        case 18:
            cirrus_hook_write_gr(s, 0x2a, value);
            break;
        case 19:
            break;
        case 20:
            cirrus_hook_write_gr(s, 0x2c, value);
            break;
        case 21:
            cirrus_hook_write_gr(s, 0x2d, value);
            break;
        case 22:
            cirrus_hook_write_gr(s, 0x2e, value);
            break;
        case 0x17:
            cirrus_hook_write_gr(s, 0x2f, value);
            break;
        case 0x18:
            cirrus_hook_write_gr(s, 0x30, value);
            break;
        case 0x1a:
            cirrus_hook_write_gr(s, 0x32, value);
            break;
        case 0x1b:
            cirrus_hook_write_gr(s, 0x33, value);
            break;
        case 28:
            cirrus_hook_write_gr(s, 0x34, value);
            break;
        case 29:
            cirrus_hook_write_gr(s, 0x35, value);
            break;
        case 32:
            cirrus_hook_write_gr(s, 0x38, value);
            break;
        case 33:
            cirrus_hook_write_gr(s, 0x39, value);
            break;
        case 0x40:
            cirrus_hook_write_gr(s, 0x31, value);
            break;
        default:
            break;
        }
    }

    /**
     *  write mode 4/5
     * assume TARGET_PAGE_SIZE >= 16
     */
    public static void cirrus_mem_writeb_mode4and5_8bpp(int s, int mode, int offset, int mem_value) {
        int x = 0;
        int val = mem_value;
        int mask = ldu8(s + CirrusVGAState.sr + 0x2);
        int dst = 0;
        if ((ldu8(s + CirrusVGAState.gr + 0xb) & 0x04) != 0) {
        } else {
            mask = 0xff;
        }
        dst = ld32(s + CirrusVGAState.vram_ptr) + (offset &= ld32(s + CirrusVGAState.cirrus_addr_mask));
        for (x = 0; x < 8; x++) {
            if ((mask & 0x80) != 0) {
                if ((val & 0x80) != 0) {
                    st8(dst, ldu8(s + CirrusVGAState.cirrus_shadow_gr1));
                } else if (mode == 5) {
                    st8(dst, ldu8(s + CirrusVGAState.cirrus_shadow_gr0));
                }
            }
            val <<= 1;
            mask <<= 1;
            dst++;
        }
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + offset);
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + offset + 7);
        cirrusvga_updated = 1;
    }

    public static void cirrus_mem_writeb_mode4and5_16bpp(int s, int mode, int offset, int mem_value) {
        int x = 0;
        int val = mem_value;
        int mask = ldu8(s + CirrusVGAState.sr + 0x2);
        int dst = 0;
        if ((ldu8(s + CirrusVGAState.gr + 0xb) & 0x04) != 0) {
        } else {
            mask = 0xffff;
        }
        if ((ldu8(s + CirrusVGAState.gr + 0xb) & 0x10) != 0) {
            // SR2 Doubling Enabled
            mask |= mask << 8;
        }
        dst = ld32(s + CirrusVGAState.vram_ptr) + (offset &= ld32(s + CirrusVGAState.cirrus_addr_mask));
        for (x = 0; x < 8; x++) {
            if ((mask & 0x80) != 0) {
                if ((val & 0x80) != 0) {
                    st8(dst, ldu8(s + CirrusVGAState.cirrus_shadow_gr1));
                    st8(dst + 1, ldu8(s + CirrusVGAState.gr + 0x11));
                } else if (mode == 5) {
                    st8(dst, ldu8(s + CirrusVGAState.cirrus_shadow_gr0));
                    st8(dst + 1, ldu8(s + CirrusVGAState.gr + 0x10));
                }
            }
            val <<= 1;
            mask <<= 1;
            dst += 2;
        }
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + offset);
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + offset + 15);
        cirrusvga_updated = 1;
    }

    public static int cirrus_vga_mem_readb(int opaque, int addr) {
        int s = opaque;
        int bank_index = 0;
        int bank_offset = 0;
        int val = 0;
        addr += 0x000;
        if ((ldu8(s + CirrusVGAState.sr + 0x07) & 0x01) == 0) {
            return Vga_int_h.vga_mem_readb(s, addr);
        }
        addr &= 0x1ffff;
        if (Integer.compareUnsigned(addr, 0x10000) < 0) {
            // XXX handle bitblt
            // video memory
            bank_index = addr >>> 15;
            bank_offset = addr & 0x7fff;
            if (Integer.compareUnsigned(bank_offset, ld32(s + CirrusVGAState.cirrus_bank_limit + bank_index * 4)) < 0) {
                bank_offset += ld32(s + CirrusVGAState.cirrus_bank_base + bank_index * 4);
                if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) == 0x14) {
                    bank_offset <<= 4;
                } else if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x02) != 0) {
                    bank_offset <<= 3;
                }
                bank_offset &= ld32(s + CirrusVGAState.cirrus_addr_mask);
                if ((ldu8(s + CirrusVGAState.sr + 0x04) & 0x08) == 0) {
                    int plane = 0;
                    st32(s + CirrusVGAState.latch, ld32(ld32(s + CirrusVGAState.vram_ptr) + bank_offset * 4));
                    if ((ldu8(s + CirrusVGAState.gr + 5) & 0x08) == 0) {
                        plane = ldu8(s + CirrusVGAState.gr + 4);
                        val = ld32(s + CirrusVGAState.latch) >>> plane * 8 & 0xff;
                    } else {
                        val = (ld32(s + CirrusVGAState.latch) ^ ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr + 2) * 4)) & ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr + 7) * 4);
                        val |= val >>> 16;
                        val |= val >>> 8;
                        val = ~val & 0xff;
                    }
                } else {
                    val = ldu8(ld32(s + CirrusVGAState.vram_ptr) + bank_offset);
                }
            } else {
                val = 0xff;
            }
        } else if (Integer.compareUnsigned(addr, 0x18000) >= 0 && Integer.compareUnsigned(addr, 0x18100) < 0) {
            // memory-mapped I/O
            val = 0xff;
            if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x44) == 0x04) {
                val = cirrus_mmio_blt_read(s, addr & 0xff);
            }
        } else {
            val = 0xff;
        }
        return val;
    }

    public static int cirrus_vga_mem_readw(int opaque, int addr) {
        int v = 0;
        v = cirrus_vga_mem_readb(opaque, addr);
        v |= cirrus_vga_mem_readb(opaque, addr + 1) << 8;
        return v;
    }

    public static int cirrus_vga_mem_readl(int opaque, int addr) {
        int v = 0;
        v = cirrus_vga_mem_readb(opaque, addr);
        v |= cirrus_vga_mem_readb(opaque, addr + 1) << 8;
        v |= cirrus_vga_mem_readb(opaque, addr + 2) << 16;
        v |= cirrus_vga_mem_readb(opaque, addr + 3) << 24;
        return v;
    }

    public static void cirrus_vga_mem_writeb(int opaque, int addr, int mem_value) {
        int s = opaque;
        int bank_index = 0;
        int bank_offset = 0;
        int mode = 0;
        addr += 0x000;
        if ((ldu8(s + CirrusVGAState.sr + 0x07) & 0x01) == 0) {
            Vga_int_h.vga_mem_writeb(s, addr, mem_value);
            return;
        }
        addr &= 0x1ffff;
        if (Integer.compareUnsigned(addr, 0x10000) < 0) {
            if (ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
                // bitblt
                st8(first(ld32(s + CirrusVGAState.cirrus_srcptr), st32(s + CirrusVGAState.cirrus_srcptr, ld32(s + CirrusVGAState.cirrus_srcptr) + 1)), mem_value & 0xff);
                var _ = ldu8(first(ld32(s + CirrusVGAState.cirrus_srcptr), st32(s + CirrusVGAState.cirrus_srcptr, ld32(s + CirrusVGAState.cirrus_srcptr) + 1)));
                if (ld32(s + CirrusVGAState.cirrus_srcptr) >= ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
                    cirrus_bitblt_cputovideo_next(s);
                }
            } else {
                // video memory
                bank_index = addr >>> 15;
                bank_offset = addr & 0x7fff;
                if (Integer.compareUnsigned(bank_offset, ld32(s + CirrusVGAState.cirrus_bank_limit + bank_index * 4)) < 0) {
                    bank_offset += ld32(s + CirrusVGAState.cirrus_bank_base + bank_index * 4);
                    if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) == 0x14) {
                        bank_offset <<= 4;
                    } else if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x02) != 0) {
                        bank_offset <<= 3;
                    }
                    bank_offset &= ld32(s + CirrusVGAState.cirrus_addr_mask);
                    mode = ldu8(s + CirrusVGAState.gr + 0x05) & 0x7;
                    if ((ldu8(s + CirrusVGAState.sr + 0x04) & 0x08) == 0) {
                        int write_mode = 0;
                        int b = 0;
                        int func_select = 0;
                        int mask = 0;
                        int write_mask = 0;
                        int bit_mask = 0;
                        int set_mask = 0;
                        int val = 0;
                        L1: {
                            write_mode = ldu8(s + CirrusVGAState.gr + 5) & 3;
                            val = mem_value;
                            switch (write_mode) {
                            default:
                            case 0:
                                b = ldu8(s + CirrusVGAState.gr + 3) & 7;
                                val = (val >>> b | val << 8 - b) & 0xff;
                                val |= val << 8;
                                val |= val << 16;
                                set_mask = ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr + 1) * 4);
                                val = val & ~set_mask | ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr) * 4) & set_mask;
                                bit_mask = ldu8(s + CirrusVGAState.gr + 8);
                                break;
                            case 1:
                                val = ld32(s + CirrusVGAState.latch);
                                break L1;
                            case 2:
                                val = ld32(Vga_int_h.mask16 + (val & 0x0f) * 4);
                                bit_mask = ldu8(s + CirrusVGAState.gr + 8);
                                break;
                            case 3:
                                b = ldu8(s + CirrusVGAState.gr + 3) & 7;
                                val = val >>> b | val << 8 - b;
                                bit_mask = ldu8(s + CirrusVGAState.gr + 8) & val;
                                val = ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr) * 4);
                                break;
                            }
                            func_select = ldu8(s + CirrusVGAState.gr + 3) >> 3;
                            switch (func_select) {
                            case 0:
                            default:
                                break;
                            case 1:
                                val &= ld32(s + CirrusVGAState.latch);
                                break;
                            case 2:
                                val |= ld32(s + CirrusVGAState.latch);
                                break;
                            case 3:
                                val ^= ld32(s + CirrusVGAState.latch);
                                break;
                            }
                            bit_mask |= bit_mask << 8;
                            bit_mask |= bit_mask << 16;
                            val = val & bit_mask | ld32(s + CirrusVGAState.latch) & ~bit_mask;
                        }
                        mask = ldu8(s + CirrusVGAState.sr + 2);
                        st32(s + CirrusVGAState.plane_updated, ld32(s + CirrusVGAState.plane_updated) | mask);
                        write_mask = ld32(Vga_int_h.mask16 + mask * 4);
                        write_mask = (write_mask & 0xff) << 24 | (write_mask & 0xff00) << 8 | (write_mask & 0xff0000) >> 8 | (write_mask & 0xff000000) >>> 24;
                        val = (val & 0xff) << 24 | (val & 0xff00) << 8 | (val & 0xff0000) >> 8 | (val & 0xff000000) >>> 24;
                        st32(ld32(s + CirrusVGAState.vram_ptr) + bank_offset * 4, ld32(ld32(s + CirrusVGAState.vram_ptr) + bank_offset * 4) & ~write_mask | val & write_mask);
                        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + (bank_offset << 2));
                        cirrusvga_updated = 1;
                        return;
                    }
                    if (Integer.compareUnsigned(mode, 4) < 0 || Integer.compareUnsigned(mode, 5) > 0 || (ldu8(s + CirrusVGAState.gr + 0x0B) & 0x4) == 0) {
                        st8(ld32(s + CirrusVGAState.vram_ptr) + bank_offset, mem_value & 0xff);
                        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + bank_offset);
                        cirrusvga_updated = 1;
                    } else {
                        if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) != 0x14) {
                            cirrus_mem_writeb_mode4and5_8bpp(s, mode, bank_offset, mem_value);
                        } else {
                            cirrus_mem_writeb_mode4and5_16bpp(s, mode, bank_offset, mem_value);
                        }
                    }
                }
            }
        } else if (Integer.compareUnsigned(addr, 0x18000) >= 0 && Integer.compareUnsigned(addr, 0x18100) < 0) {
            // memory-mapped I/O
            if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x44) == 0x04) {
                cirrus_mmio_blt_write(s, addr & 0xff, mem_value & 0xff);
            }
        }
    }

    public static void cirrus_vga_mem_writew(int opaque, int addr, int val) {
        cirrus_vga_mem_writeb(opaque, addr, val & 0xff);
        cirrus_vga_mem_writeb(opaque, addr + 1, val >>> 8 & 0xff);
    }

    public static void cirrus_vga_mem_writel(int opaque, int addr, int val) {
        cirrus_vga_mem_writeb(opaque, addr, val & 0xff);
        cirrus_vga_mem_writeb(opaque, addr + 1, val >>> 8 & 0xff);
        cirrus_vga_mem_writeb(opaque, addr + 2, val >>> 16 & 0xff);
        cirrus_vga_mem_writeb(opaque, addr + 3, val >>> 24 & 0xff);
    }

    /**
     *  hardware cursor
     */
    public static void invalidate_cursor1(int s) {
        if (ld32(s + CirrusVGAState.last_hw_cursor_size) != 0) {
            Vga_int_h.vga_invalidate_scanlines(s, ld32(s + CirrusVGAState.last_hw_cursor_y) + ld32(s + CirrusVGAState.last_hw_cursor_y_start), ld32(s + CirrusVGAState.last_hw_cursor_y) + ld32(s + CirrusVGAState.last_hw_cursor_y_end));
        }
    }

    public static void cirrus_cursor_compute_yrange(int s) {
        int src = 0;
        int content = 0;
        int y = 0;
        int y_min = 0;
        int y_max = 0;
        src = ld32(s + CirrusVGAState.vram_ptr) + ld32(s + CirrusVGAState.real_vram_size) - 16384;
        if ((ldu8(s + CirrusVGAState.sr + 0x12) & 0x04) != 0) {
            src += (ldu8(s + CirrusVGAState.sr + 0x13) & 0x3c) * 256;
            y_min = 64;
            y_max = -1;
            for (y = 0; y < 64; y++) {
                content = ld32(src) | ld32(src + 4) | ld32(src + 8) | ld32(src + 12);
                if (content != 0) {
                    if (y < y_min) {
                        y_min = y;
                    }
                    if (y > y_max) {
                        y_max = y;
                    }
                }
                src += 16;
            }
        } else {
            src += (ldu8(s + CirrusVGAState.sr + 0x13) & 0x3f) * 256;
            y_min = 32;
            y_max = -1;
            for (y = 0; y < 32; y++) {
                content = ld32(src) | ld32(src + 128);
                if (content != 0) {
                    if (y < y_min) {
                        y_min = y;
                    }
                    if (y > y_max) {
                        y_max = y;
                    }
                }
                src += 4;
            }
        }
        if (y_min > y_max) {
            st32(s + CirrusVGAState.last_hw_cursor_y_start, 0);
            st32(s + CirrusVGAState.last_hw_cursor_y_end, 0);
        } else {
            st32(s + CirrusVGAState.last_hw_cursor_y_start, y_min);
            st32(s + CirrusVGAState.last_hw_cursor_y_end, y_max + 1);
        }
    }

    /**
     * NOTE: we do not currently handle the cursor bitmap change, so we
     * update the cursor only if it moves.
     */
    public static void cirrus_cursor_invalidate(int s1) {
        int s = s1;
        int size = 0;
        if (((ldu8(s + CirrusVGAState.sr + 0x12) == 0 ? 1 : 0) & 0x01) != 0) {
            size = 0;
        } else {
            if ((ldu8(s + CirrusVGAState.sr + 0x12) & 0x04) != 0) {
                size = 64;
            } else {
                size = 32;
            }
        }
        // invalidate last cursor and new cursor if any change
        if (ld32(s + CirrusVGAState.last_hw_cursor_size) != size || ld32(s + CirrusVGAState.last_hw_cursor_x) != ld32(s + CirrusVGAState.hw_cursor_x) || ld32(s + CirrusVGAState.last_hw_cursor_y) != ld32(s + CirrusVGAState.hw_cursor_y)) {
            invalidate_cursor1(s);
            st32(s + CirrusVGAState.last_hw_cursor_size, size);
            st32(s + CirrusVGAState.last_hw_cursor_x, ld32(s + CirrusVGAState.hw_cursor_x));
            st32(s + CirrusVGAState.last_hw_cursor_y, ld32(s + CirrusVGAState.hw_cursor_y));
            // compute the real cursor min and max y
            cirrus_cursor_compute_yrange(s);
            invalidate_cursor1(s);
            cirrusvga_updated = 1;
        }
    }

    public static int get_depth_index(int s) {
        switch (ds_get_bits_per_pixel(s)) {
        default:
        case 8:
            return 0;
        case 15:
            return 1;
        case 16:
            return 2;
        case 32:
            return 3;
        }
    }

    public static void cirrus_cursor_draw_line(int s1, int d1, int scr_y) {
    }

    /**
     *  LFB memory access
     */
    public static void cirrus_linear_mmio_update(int opaque) {
        // if((s->sr[0x17] & 0x44) == 0x44 && (s->gr[0x6] & 0x0c) == 0x04){
        // if(mmio_mode != MMIO_MODE_VRAM1 || np2clvga.VRAMWindowAddr!=mmio_mode_region1  || np2clvga.pciLFB_Addr!=mmio_mode_region2 || lastlinmmio!=linmmio){
        // if(np2clvga.VRAMWindowAddr){
        // if(mmio_mode_region1) i386hax_vm_removememoryarea(vramptr, mmio_mode_region1, cirrusvga->real_vram_size);
        // i386hax_vm_setmemoryarea(vramptr, np2clvga.VRAMWindowAddr, cirrusvga->real_vram_size - 0x1000);
        // }
        // mmio_mode_region1 = np2clvga.VRAMWindowAddr;
        // if(np2clvga.pciLFB_Addr){
        // if(mmio_mode_region2) i386hax_vm_removememoryarea(vramptr, mmio_mode_region2, linmmio ? s->linear_mmio_mask : cirrusvga->real_vram_size);
        // i386hax_vm_setmemoryarea(vramptr, np2clvga.pciLFB_Addr, linmmio ? s->linear_mmio_mask : cirrusvga->real_vram_size);
        // }
        // mmio_mode_region2 = np2clvga.pciLFB_Addr;
        // lastlinmmio = linmmio;
        // mmio_mode = MMIO_MODE_VRAM1;
        // }
        // }else{
        // }
        cirrusvga_updated = 1;
    }

    public static int cirrus_linear_readb(int opaque, int addr) {
        int s = opaque;
        int ret = 0;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x44) == 0x44 && (addr & ld32(s + CirrusVGAState.linear_mmio_mask)) == ld32(s + CirrusVGAState.linear_mmio_mask)) {
            // memory-mapped I/O
            ret = cirrus_mmio_blt_read(s, addr & 0xff);
        } else if (ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
            // XXX handle bitblt
            // ret = 0xff;
            ret = ldu8(ld32(s + CirrusVGAState.cirrus_srcptr));
            st32(s + CirrusVGAState.cirrus_srcptr, ld32(s + CirrusVGAState.cirrus_srcptr) + 1);
            if (ld32(s + CirrusVGAState.cirrus_srcptr) >= ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
                cirrus_bitblt_videotocpu_next(s);
            }
        } else {
            // video memory
            if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) == 0x14) {
                addr <<= 4;
            } else if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x02) != 0) {
                addr <<= 3;
            }
            addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
            if ((ldu8(s + CirrusVGAState.sr + 0x04) & 0x08) == 0) {
                int plane = 0;
                st32(s + CirrusVGAState.latch, ld32(ld32(s + CirrusVGAState.vram_ptr) + addr * 4));
                if ((ldu8(s + CirrusVGAState.gr + 5) & 0x08) == 0) {
                    plane = ldu8(s + CirrusVGAState.gr + 4);
                    ret = ld32(s + CirrusVGAState.latch) >>> plane * 8 & 0xff;
                } else {
                    ret = (ld32(s + CirrusVGAState.latch) ^ ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr + 2) * 4)) & ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr + 7) * 4);
                    ret |= ret >>> 16;
                    ret |= ret >>> 8;
                    ret = ~ret & 0xff;
                }
                return ret;
            }
            ret = ldu8(ld32(s + CirrusVGAState.vram_ptr) + addr);
        }
        return ret;
    }

    public static int cirrus_linear_readw(int opaque, int addr) {
        int v = 0;
        v = cirrus_linear_readb(opaque, addr);
        v |= cirrus_linear_readb(opaque, addr + 1) << 8;
        return v;
    }

    public static int cirrus_linear_readl(int opaque, int addr) {
        int v = 0;
        v = cirrus_linear_readb(opaque, addr);
        v |= cirrus_linear_readb(opaque, addr + 1) << 8;
        v |= cirrus_linear_readb(opaque, addr + 2) << 16;
        v |= cirrus_linear_readb(opaque, addr + 3) << 24;
        return v;
    }

    public static void cirrus_linear_writeb(int opaque, int addr, int val) {
        int s = opaque;
        int mode = 0;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x44) == 0x44 && (addr & ld32(s + CirrusVGAState.linear_mmio_mask)) == ld32(s + CirrusVGAState.linear_mmio_mask)) {
            // memory-mapped I/O
            cirrus_mmio_blt_write(s, addr & 0xff, val & 0xff);
        } else if (ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
            // bitblt
            st8(first(ld32(s + CirrusVGAState.cirrus_srcptr), st32(s + CirrusVGAState.cirrus_srcptr, ld32(s + CirrusVGAState.cirrus_srcptr) + 1)), val & 0xff);
            if (ld32(s + CirrusVGAState.cirrus_srcptr) >= ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
                cirrus_bitblt_cputovideo_next(s);
            }
        } else {
            // video memory
            if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) == 0x14) {
                addr <<= 4;
            } else if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x02) != 0) {
                addr <<= 3;
            }
            addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
            mode = ldu8(s + CirrusVGAState.gr + 0x05) & 0x7;
            if ((ldu8(s + CirrusVGAState.sr + 0x04) & 0x08) == 0) {
                int write_mode = 0;
                int b = 0;
                int func_select = 0;
                int mask = 0;
                int write_mask = 0;
                int bit_mask = 0;
                int set_mask = 0;
                L1: {
                    write_mode = ldu8(s + CirrusVGAState.gr + 5) & 3;
                    switch (write_mode) {
                    default:
                    case 0:
                        b = ldu8(s + CirrusVGAState.gr + 3) & 7;
                        val = (val >>> b | val << 8 - b) & 0xff;
                        val |= val << 8;
                        val |= val << 16;
                        set_mask = ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr + 1) * 4);
                        val = val & ~set_mask | ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr) * 4) & set_mask;
                        bit_mask = ldu8(s + CirrusVGAState.gr + 8);
                        break;
                    case 1:
                        val = ld32(s + CirrusVGAState.latch);
                        break L1;
                    case 2:
                        val = ld32(Vga_int_h.mask16 + (val & 0x0f) * 4);
                        bit_mask = ldu8(s + CirrusVGAState.gr + 8);
                        break;
                    case 3:
                        b = ldu8(s + CirrusVGAState.gr + 3) & 7;
                        val = val >>> b | val << 8 - b;
                        bit_mask = ldu8(s + CirrusVGAState.gr + 8) & val;
                        val = ld32(Vga_int_h.mask16 + ldu8(s + CirrusVGAState.gr) * 4);
                        break;
                    }
                    func_select = ldu8(s + CirrusVGAState.gr + 3) >> 3;
                    switch (func_select) {
                    case 0:
                    default:
                        break;
                    case 1:
                        val &= ld32(s + CirrusVGAState.latch);
                        break;
                    case 2:
                        val |= ld32(s + CirrusVGAState.latch);
                        break;
                    case 3:
                        val ^= ld32(s + CirrusVGAState.latch);
                        break;
                    }
                    bit_mask |= bit_mask << 8;
                    bit_mask |= bit_mask << 16;
                    val = val & bit_mask | ld32(s + CirrusVGAState.latch) & ~bit_mask;
                }
                mask = ldu8(s + CirrusVGAState.sr + 2);
                st32(s + CirrusVGAState.plane_updated, ld32(s + CirrusVGAState.plane_updated) | mask);
                write_mask = ld32(Vga_int_h.mask16 + mask * 4);
                write_mask = (write_mask & 0xff) << 24 | (write_mask & 0xff00) << 8 | (write_mask & 0xff0000) >> 8 | (write_mask & 0xff000000) >>> 24;
                val = (val & 0xff) << 24 | (val & 0xff00) << 8 | (val & 0xff0000) >> 8 | (val & 0xff000000) >>> 24;
                st32(ld32(s + CirrusVGAState.vram_ptr) + addr * 4, ld32(ld32(s + CirrusVGAState.vram_ptr) + addr * 4) & ~write_mask | val & write_mask);
                Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + (addr << 2));
                cirrusvga_updated = 1;
                return;
            }
            if (Integer.compareUnsigned(mode, 4) < 0 || Integer.compareUnsigned(mode, 5) > 0 || (ldu8(s + CirrusVGAState.gr + 0x0B) & 0x4) == 0) {
                st8(ld32(s + CirrusVGAState.vram_ptr) + addr, val & 0xff);
                Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + addr);
                cirrusvga_updated = 1;
            } else {
                if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) != 0x14) {
                    cirrus_mem_writeb_mode4and5_8bpp(s, mode, addr, val);
                } else {
                    cirrus_mem_writeb_mode4and5_16bpp(s, mode, addr, val);
                }
            }
        }
    }

    public static void cirrus_linear_writew(int opaque, int addr, int val) {
        cirrus_linear_writeb(opaque, addr, val & 0xff);
        cirrus_linear_writeb(opaque, addr + 1, val >>> 8 & 0xff);
    }

    public static void cirrus_linear_writel(int opaque, int addr, int val) {
        // XXX: Workaround for Win9x Driver
        int s = opaque;
        if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
            if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x44) == 0x44 && (addr & ld32(s + CirrusVGAState.cirrus_addr_mask) & ld32(s + CirrusVGAState.linear_mmio_mask)) == ld32(s + CirrusVGAState.linear_mmio_mask)) {
                if ((addr & 0xff) == 0x0c && val == 0) {
                    return;
                }
            }
        }
        cirrus_linear_writeb(opaque, addr, val & 0xff);
        cirrus_linear_writeb(opaque, addr + 1, val >>> 8 & 0xff);
        cirrus_linear_writeb(opaque, addr + 2, val >>> 16 & 0xff);
        cirrus_linear_writeb(opaque, addr + 3, val >>> 24 & 0xff);
    }

    public static void cirrus_linear_mem_writeb(int opaque, int addr, int val) {
        int s = opaque;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr, val & 0xff);
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + addr);
        cirrusvga_updated = 1;
    }

    public static void cirrus_linear_mem_writew(int opaque, int addr, int val) {
        int s = opaque;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr, val & 0xff);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr + 1, val >>> 8 & 0xff);
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + addr);
        cirrusvga_updated = 1;
    }

    public static void cirrus_linear_mem_writel(int opaque, int addr, int val) {
        int s = opaque;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr, val & 0xff);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr + 1, val >>> 8 & 0xff);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr + 2, val >>> 16 & 0xff);
        st8(ld32(s + CirrusVGAState.vram_ptr) + addr + 3, val >>> 24);
        Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + CirrusVGAState.vram_offset) + addr);
        cirrusvga_updated = 1;
    }

    /**
     *  E-BANK memory access
     * convert E-BANK VRAM window address to linear address
     */
    public static void cirrus_linear_memwnd_addr_convert(int opaque, int addrval) {
        int s = opaque;
        int offset = 0;
        int addr = ld32(addrval);
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            // addr &= s->cirrus_addr_mask;
            addr -= ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2);
            // addr &= 0x7fff;
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
                // dual bank
                if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x50 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
                    if (Integer.compareUnsigned(addr, 0x8000) < 0) {
                        offset = ldu8(s + CirrusVGAState.gr + 0x09);
                    } else {
                        addr -= 0x8000;
                        offset = ldu8(s + CirrusVGAState.gr + 0x0a);
                    }
                } else {
                    if (Integer.compareUnsigned(addr, 0x4000) < 0) {
                        offset = ldu8(s + CirrusVGAState.gr + 0x09);
                    } else {
                        addr -= 0x4000;
                        offset = ldu8(s + CirrusVGAState.gr + 0x0a);
                    }
                }
            } else {
                // single bank
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            }
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
                offset <<= 14;
            } else {
                offset <<= 12;
            }
            addr += offset;
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            addr &= 0x7fff;
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
                // dual bank
                if (Integer.compareUnsigned(addr, 0x4000) < 0) {
                    offset = ldu8(s + CirrusVGAState.gr + 0x09);
                } else {
                    addr -= 0x4000;
                    offset = ldu8(s + CirrusVGAState.gr + 0x0a);
                }
            } else {
                // single bank
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            }
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
                offset <<= 14;
            } else {
                offset <<= 12;
            }
            addr += offset;
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
            addr &= 0x7fff;
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
                // dual bank
                if (Integer.compareUnsigned(addr, 0x4000) < 0) {
                    offset = ldu8(s + CirrusVGAState.gr + 0x09);
                } else {
                    addr -= 0x4000;
                    offset = ldu8(s + CirrusVGAState.gr + 0x0a);
                }
            } else {
                // single bank
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            }
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
                offset <<= 14;
            } else {
                offset <<= 12;
            }
            addr += offset;
        } else {
            addr &= 0x7fff;
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
                // dual bank
                if (Integer.compareUnsigned(addr, 0x4000) < 0) {
                    offset = ldu8(s + CirrusVGAState.gr + 0x09);
                } else {
                    addr -= 0x4000;
                    offset = ldu8(s + CirrusVGAState.gr + 0x0a);
                }
            } else {
                // single bank
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            }
            // if ((s->gr[0x0b] & 0x01) != 0)	/* dual bank * /
            // offset = s->gr[0x09/* + bank_index* /];
            // else			/* single bank * /
            // offset = s->gr[0x09];
            if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
                addr += offset << 14;
            } else {
                addr += offset << 12;
            }
        }
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st32(addrval, addr);
    }

    /**
     * I-O DATA用
     */
    public static int cirrus_linear_memwnd_addr_convert_iodata(int opaque, int addrval) {
        int s = opaque;
        int offset = 0;
        int addr = ld32(addrval);
        int ret = 0;
        // MMIO判定
        // 本当は...
        // SR17[2]=1でMMIOイネーブル If this bit is set to '1', the BlT source will be system memory rather than display memory.
        // 本当はそれに加えGR6[3-2]=01じゃないとMMIOモードにならない
        // MMIOアドレスはSR17[6]=0:0xb8000に割り当て、1:リニアメモリの最後256byteに割り当て(CL-GD5430/'36/'40 only)
        if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x04) != 0 && (addr & 0xff000) == 0xb8000) {
            ret = 1;
        }
        addr &= 0x7fff;
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
            // dual bank
            if (Integer.compareUnsigned(addr, 0x4000) < 0) {
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            } else {
                addr -= 0x4000;
                offset = ldu8(s + CirrusVGAState.gr + 0x0a);
            }
        } else {
            // single bank
            offset = ldu8(s + CirrusVGAState.gr + 0x09);
            if (Integer.compareUnsigned(addr, 0x4000) >= 0) {
                ret = 1;
            }
        }
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
            offset <<= 14;
        } else {
            offset <<= 12;
        }
        addr += offset;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st32(addrval, addr);
        return ret;
    }

    public static void cirrus_linear_memwnd_writeb(int opaque, int addr, int val) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd_addr_convert(opaque, addr_p);
            Fn.V_III(ld32(g_cirrus_linear_write)).call(opaque, ld32(addr_p), val);
        } else {
            int r = cirrus_linear_memwnd_addr_convert_iodata(opaque, addr_p);
            if (r == 0) {
                Fn.V_III(ld32(g_cirrus_linear_write)).call(opaque, ld32(addr_p), val);
            } else {
                cirrus_mmio_writeb_iodata(opaque, ld32(addr_p), val);
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_linear_memwnd_writew(int opaque, int addr, int val) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd_addr_convert(opaque, addr_p);
            Fn.V_III(ld32(g_cirrus_linear_write + 4)).call(opaque, ld32(addr_p), val);
        } else {
            int r = cirrus_linear_memwnd_addr_convert_iodata(opaque, addr_p);
            if (r == 0) {
                Fn.V_III(ld32(g_cirrus_linear_write + 4)).call(opaque, ld32(addr_p), val);
            } else {
                cirrus_mmio_writew_iodata(opaque, ld32(addr_p), val);
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_linear_memwnd_writel(int opaque, int addr, int val) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd_addr_convert(opaque, addr_p);
            Fn.V_III(ld32(g_cirrus_linear_write + 8)).call(opaque, ld32(addr_p), val);
        } else {
            int r = cirrus_linear_memwnd_addr_convert_iodata(opaque, addr_p);
            if (r == 0) {
                Fn.V_III(ld32(g_cirrus_linear_write + 8)).call(opaque, ld32(addr_p), val);
            } else {
                cirrus_mmio_writel_iodata(opaque, ld32(addr_p), val);
            }
        }
        leave(fp + 16);
    }

    public static int cirrus_linear_memwnd_readb(int opaque, int addr) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd_addr_convert(opaque, addr_p);
            return leave(fp + 16, cirrus_linear_readb(opaque, ld32(addr_p)));
        } else {
            int r = cirrus_linear_memwnd_addr_convert_iodata(opaque, addr_p);
            // if (r == 0 && (s->gr[0x31] & CIRRUS_BLT_RESET)!=0 || (s->cirrus_blt_mode & CIRRUS_BLTMODE_MEMSYSDEST)!=0) { // XXX: 明らかに正しくないけどとりあえず動くように調整
            if ((ld32(cirrusvga_wab_40e1) & 0x02) == 0) {
                leave(fp + 16);
                return 0xff;
            } else if (r == 0) {
                return leave(fp + 16, cirrus_linear_readb(opaque, ld32(addr_p)));
            } else {
                return leave(fp + 16, cirrus_mmio_readb_iodata(opaque, ld32(addr_p)));
            }
        }
    }

    public static int cirrus_linear_memwnd_readw(int opaque, int addr) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd_addr_convert(opaque, addr_p);
            return leave(fp + 16, cirrus_linear_readw(opaque, ld32(addr_p)));
        } else {
            int r = cirrus_linear_memwnd_addr_convert_iodata(opaque, addr_p);
            // if (r == 0 && (s->gr[0x31] & CIRRUS_BLT_RESET)!=0 || (s->cirrus_blt_mode & CIRRUS_BLTMODE_MEMSYSDEST)!=0) { // XXX: 明らかに正しくないけどとりあえず動くように調整
            if ((ld32(cirrusvga_wab_40e1) & 0x02) == 0) {
                leave(fp + 16);
                return 0xff;
            } else if (r == 0) {
                return leave(fp + 16, cirrus_linear_readw(opaque, ld32(addr_p)));
            } else {
                return leave(fp + 16, cirrus_mmio_readw_iodata(opaque, ld32(addr_p)));
            }
        }
    }

    public static int cirrus_linear_memwnd_readl(int opaque, int addr) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd_addr_convert(opaque, addr_p);
            return leave(fp + 16, cirrus_linear_readl(opaque, ld32(addr_p)));
        } else {
            int r = cirrus_linear_memwnd_addr_convert_iodata(opaque, addr_p);
            // if (r == 0 && (s->gr[0x31] & CIRRUS_BLT_RESET)!=0 || (s->cirrus_blt_mode & CIRRUS_BLTMODE_MEMSYSDEST)!=0) { // XXX: 明らかに正しくないけどとりあえず動くように調整
            if ((ld32(cirrusvga_wab_40e1) & 0x02) == 0) {
                leave(fp + 16);
                return 0xff;
            } else if (r == 0) {
                return leave(fp + 16, cirrus_linear_readl(opaque, ld32(addr_p)));
            } else {
                return leave(fp + 16, cirrus_mmio_readl_iodata(opaque, ld32(addr_p)));
            }
        }
    }

    /**
     *  XXX: F00000 memory access ?
     * XXX: convert F00000 VRAM window address to linear address（どうしたら良いか分からん）
     */
    public static void cirrus_linear_memwnd3_addr_convert(int opaque, int addrval) {
        int s = opaque;
        int offset = 0;
        int addr = ld32(addrval);
        addr -= ld32(np2clvga + NP2CLVGA.VRAMWindowAddr3);
        addr &= 0xffff;
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
            // dual bank
            if (Integer.compareUnsigned(addr, 0x8000) < 0) {
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            } else {
                addr -= 0x8000;
                offset = ldu8(s + CirrusVGAState.gr + 0x0a);
            }
        } else {
            // single bank
            offset = ldu8(s + CirrusVGAState.gr + 0x09);
        }
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
            offset <<= 14;
        } else {
            offset <<= 12;
        }
        addr += offset;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st32(addrval, addr);
    }

    /**
     * I-O DATA用
     */
    public static int cirrus_linear_memwnd3_addr_convert_iodata(int opaque, int addrval) {
        int s = opaque;
        int offset = 0;
        int addr = ld32(addrval);
        int ret = 0;
        // MMIO判定
        // 本当は...
        // SR17[2]=1でMMIOイネーブル If this bit is set to '1', the BlT source will be system memory rather than display memory.
        // 本当はそれに加えGR6[3-2]=01じゃないとMMIOモードにならない
        // MMIOアドレスはSR17[6]=0:0xb8000に割り当て、1:リニアメモリの最後256byteに割り当て(CL-GD5430/'36/'40 only)
        if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x04) != 0 && (addr & 0xff000) == 0xb8000) {
            ret = 1;
        }
        addr -= ld32(np2clvga + NP2CLVGA.VRAMWindowAddr3);
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x01) != 0) {
            // dual bank
            if (Integer.compareUnsigned(addr, 0x8000) < 0) {
                offset = ldu8(s + CirrusVGAState.gr + 0x09);
            } else {
                addr -= 0x8000;
                offset = ldu8(s + CirrusVGAState.gr + 0x0a);
            }
        } else {
            // single bank
            offset = ldu8(s + CirrusVGAState.gr + 0x09);
        }
        if ((ldu8(s + CirrusVGAState.gr + 0x0b) & 0x20) != 0) {
            offset <<= 14;
        } else {
            offset <<= 12;
        }
        addr += offset;
        addr &= ld32(s + CirrusVGAState.cirrus_addr_mask);
        st32(addrval, addr);
        return ret;
    }

    public static void cirrus_linear_memwnd3_writeb(int opaque, int addr, int val) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd3_addr_convert(opaque, addr_p);
            // cirrus_linear_bitblt_writeb(opaque, addr, val);
            Fn.V_III(ld32(g_cirrus_linear_write)).call(opaque, ld32(addr_p), val);
        } else {
            int r = cirrus_linear_memwnd3_addr_convert_iodata(opaque, addr_p);
            if (r == 0) {
                Fn.V_III(ld32(g_cirrus_linear_write)).call(opaque, ld32(addr_p), val);
            } else {
                cirrus_mmio_writeb_iodata(opaque, ld32(addr_p), val);
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_linear_memwnd3_writew(int opaque, int addr, int val) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd3_addr_convert(opaque, addr_p);
            // cirrus_linear_bitblt_writew(opaque, addr, val);
            Fn.V_III(ld32(g_cirrus_linear_write + 4)).call(opaque, ld32(addr_p), val);
        } else {
            int r = cirrus_linear_memwnd3_addr_convert_iodata(opaque, addr_p);
            if (r == 0) {
                Fn.V_III(ld32(g_cirrus_linear_write + 4)).call(opaque, ld32(addr_p), val);
            } else {
                cirrus_mmio_writew_iodata(opaque, ld32(addr_p), val);
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_linear_memwnd3_writel(int opaque, int addr, int val) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd3_addr_convert(opaque, addr_p);
            // cirrus_linear_bitblt_writel(opaque, addr, val);
            Fn.V_III(ld32(g_cirrus_linear_write + 8)).call(opaque, ld32(addr_p), val);
        } else {
            int r = cirrus_linear_memwnd3_addr_convert_iodata(opaque, addr_p);
            if (r == 0) {
                Fn.V_III(ld32(g_cirrus_linear_write + 8)).call(opaque, ld32(addr_p), val);
            } else {
                cirrus_mmio_writel_iodata(opaque, ld32(addr_p), val);
            }
        }
        leave(fp + 16);
    }

    public static int cirrus_linear_memwnd3_readb(int opaque, int addr) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd3_addr_convert(opaque, addr_p);
            return leave(fp + 16, cirrus_linear_readb(opaque, ld32(addr_p)));
        } else {
            int r = cirrus_linear_memwnd3_addr_convert_iodata(opaque, addr_p);
            // if (r == 0 && (s->gr[0x31] & CIRRUS_BLT_RESET)!=0 || (s->cirrus_blt_mode & CIRRUS_BLTMODE_MEMSYSDEST)!=0) { // XXX: 明らかに正しくないけどとりあえず動くように調整
            if ((ld32(cirrusvga_wab_40e1) & 0x02) == 0) {
                leave(fp + 16);
                return 0xff;
            } else if (r == 0) {
                return leave(fp + 16, cirrus_linear_readb(opaque, ld32(addr_p)));
            } else {
                return leave(fp + 16, cirrus_mmio_readb_iodata(opaque, ld32(addr_p)));
            }
        }
    }

    public static int cirrus_linear_memwnd3_readw(int opaque, int addr) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd3_addr_convert(opaque, addr_p);
            return leave(fp + 16, cirrus_linear_readw(opaque, ld32(addr_p)));
        } else {
            int r = cirrus_linear_memwnd3_addr_convert_iodata(opaque, addr_p);
            // if (r == 0 && (s->gr[0x31] & CIRRUS_BLT_RESET)!=0 || (s->cirrus_blt_mode & CIRRUS_BLTMODE_MEMSYSDEST)!=0) { // XXX: 明らかに正しくないけどとりあえず動くように調整
            if ((ld32(cirrusvga_wab_40e1) & 0x02) == 0) {
                leave(fp + 16);
                return 0xffff;
            } else if (r == 0) {
                return leave(fp + 16, cirrus_linear_readw(opaque, ld32(addr_p)));
            } else {
                return leave(fp + 16, cirrus_mmio_readw_iodata(opaque, ld32(addr_p)));
            }
        }
    }

    public static int cirrus_linear_memwnd3_readl(int opaque, int addr) {
        final int fp = enter(16);
        final int addr_p = fp + 0;
        st32(addr_p, addr);
        int s = opaque;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) != 0x200) {
            cirrus_linear_memwnd3_addr_convert(opaque, addr_p);
            return leave(fp + 16, cirrus_linear_readl(opaque, ld32(addr_p)));
        } else {
            int r = cirrus_linear_memwnd3_addr_convert_iodata(opaque, addr_p);
            // if (r == 0 && (s->gr[0x31] & CIRRUS_BLT_RESET)!=0 || (s->cirrus_blt_mode & CIRRUS_BLTMODE_MEMSYSDEST)!=0) { // XXX: 明らかに正しくないけどとりあえず動くように調整
            if ((ld32(cirrusvga_wab_40e1) & 0x02) == 0) {
                leave(fp + 16);
                return 0xffffffff;
            } else if (r == 0) {
                return leave(fp + 16, cirrus_linear_readl(opaque, ld32(addr_p)));
            } else {
                return leave(fp + 16, cirrus_mmio_readl_iodata(opaque, ld32(addr_p)));
            }
        }
    }

    /**
     *  system to screen memory access
     */
    public static int cirrus_linear_bitblt_readb(int opaque, int addr) {
        int s = opaque;
        int ret = 0;
        // handle bitblt
        if (ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
            ret = ldu8(ld32(s + CirrusVGAState.cirrus_srcptr));
            st32(s + CirrusVGAState.cirrus_srcptr, ld32(s + CirrusVGAState.cirrus_srcptr) + 1);
            if (ld32(s + CirrusVGAState.cirrus_srcptr) >= ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
                cirrus_bitblt_videotocpu_next(s);
            }
        }
        return ret;
    }

    public static int cirrus_linear_bitblt_readw(int opaque, int addr) {
        int v = 0;
        v = cirrus_linear_bitblt_readb(opaque, addr);
        v |= cirrus_linear_bitblt_readb(opaque, addr + 1) << 8;
        return v;
    }

    public static int cirrus_linear_bitblt_readl(int opaque, int addr) {
        int v = 0;
        v = cirrus_linear_bitblt_readb(opaque, addr);
        v |= cirrus_linear_bitblt_readb(opaque, addr + 1) << 8;
        v |= cirrus_linear_bitblt_readb(opaque, addr + 2) << 16;
        v |= cirrus_linear_bitblt_readb(opaque, addr + 3) << 24;
        return v;
    }

    public static void cirrus_linear_bitblt_writeb(int opaque, int addr, int val) {
        int s = opaque;
        if (ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
            // bitblt
            st8(first(ld32(s + CirrusVGAState.cirrus_srcptr), st32(s + CirrusVGAState.cirrus_srcptr, ld32(s + CirrusVGAState.cirrus_srcptr) + 1)), val & 0xff);
            if (ld32(s + CirrusVGAState.cirrus_srcptr) >= ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
                cirrus_bitblt_cputovideo_next(s);
            }
        }
    }

    public static void cirrus_linear_bitblt_writew(int opaque, int addr, int val) {
        cirrus_linear_bitblt_writeb(opaque, addr, val & 0xff);
        cirrus_linear_bitblt_writeb(opaque, addr + 1, val >>> 8 & 0xff);
    }

    public static void cirrus_linear_bitblt_writel(int opaque, int addr, int val) {
        cirrus_linear_bitblt_writeb(opaque, addr, val & 0xff);
        cirrus_linear_bitblt_writeb(opaque, addr + 1, val >>> 8 & 0xff);
        cirrus_linear_bitblt_writeb(opaque, addr + 2, val >>> 16 & 0xff);
        cirrus_linear_bitblt_writeb(opaque, addr + 3, val >>> 24 & 0xff);
    }

    public static void map_linear_vram(int s) {
        g_cirrus_linear_map_enabled = 1;
        Vga_int_h.vga_dirty_log_stop(s);
        if (ld32(s + CirrusVGAState.map_addr) == 0 && ld32(s + CirrusVGAState.lfb_addr) != 0 && ld32(s + CirrusVGAState.lfb_end) != 0) {
            st32(s + CirrusVGAState.map_addr, ld32(s + CirrusVGAState.lfb_addr));
            st32(s + CirrusVGAState.map_end, ld32(s + CirrusVGAState.lfb_end));
            cpu_register_physical_memory(ld32(s + CirrusVGAState.map_addr), ld32(s + CirrusVGAState.map_end) - ld32(s + CirrusVGAState.map_addr), ld32(s + CirrusVGAState.vram_offset));
        }
        if (ld32(s + CirrusVGAState.map_addr) == 0) {
            return;
        }
        st32(s + CirrusVGAState.lfb_vram_mapped, 0);
        // このcpu_register_physical_memoryの詳細がさっぱり分からない
        cpu_register_physical_memory(Cirrus_vga_h.isa_mem_base + 0xF80000, 0x8000, ld32(s + CirrusVGAState.vram_offset) + ld32(s + CirrusVGAState.cirrus_bank_base) | 2 << 3);
        cpu_register_physical_memory(Cirrus_vga_h.isa_mem_base + 0xF88000, 0x8000, ld32(s + CirrusVGAState.vram_offset) + ld32(s + CirrusVGAState.cirrus_bank_base + 4) | 2 << 3);
        if (!(ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) && (ldu8(s + CirrusVGAState.sr + 0x07) & 0x01) != 0 && !((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) == 0x14) && (ldu8(s + CirrusVGAState.gr + 0x0B) & 0x02) == 0) {
            Vga_int_h.vga_dirty_log_stop(s);
            // ここも
            cpu_register_physical_memory(Cirrus_vga_h.isa_mem_base + 0xF80000, 0x8000, ld32(s + CirrusVGAState.vram_offset) + ld32(s + CirrusVGAState.cirrus_bank_base) | 0 << 3);
            cpu_register_physical_memory(Cirrus_vga_h.isa_mem_base + 0xF88000, 0x8000, ld32(s + CirrusVGAState.vram_offset) + ld32(s + CirrusVGAState.cirrus_bank_base + 4) | 0 << 3);
            st32(s + CirrusVGAState.lfb_vram_mapped, 1);
        } else {
            cpu_register_physical_memory(Cirrus_vga_h.isa_mem_base + 0xF80000, 0x20000, ld32(s + CirrusVGAState.vga_io_memory));
        }
        Vga_int_h.vga_dirty_log_start(s);
    }

    public static void unmap_linear_vram(int s) {
        g_cirrus_linear_map_enabled = 0;
        Vga_int_h.vga_dirty_log_stop(s);
        if (ld32(s + CirrusVGAState.map_addr) != 0 && ld32(s + CirrusVGAState.lfb_addr) != 0 && ld32(s + CirrusVGAState.lfb_end) != 0) {
            st32(s + CirrusVGAState.map_addr, st32(s + CirrusVGAState.map_end, 0));
        }
        // ここも
        cpu_register_physical_memory(Cirrus_vga_h.isa_mem_base + 0xF80000, 0x20000, ld32(s + CirrusVGAState.vga_io_memory));
        Vga_int_h.vga_dirty_log_start(s);
    }

    /**
     * Compute the memory access functions
     */
    public static void cirrus_update_memory_access(int s) {
        int mode = 0;
        // メモリ割り付けアドレス更新
        // inear address
        // sr7[7-4]<>0:sr7[7-4]をaddress23-20に割り当て、ただしgrb[5]=1の時sr7[4]はd.c.
        // sr7[7-4] =0:gr6[3-2]=00,01:A0000に割り当て 10,11:B0000に割り当て
        // WSNは42e1hがかかわっているかも?????
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) > 0 && (ld32(cirrusvga_wab_42e1) & 0x18) == 0x18) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0xf00000);
        } else if (ldu8(np2clvga + NP2CLVGA.modex) == 0 && (ldu8(s + CirrusVGAState.sr + 0x07) & 0xf0) != 0) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, (ldu8(s + CirrusVGAState.sr + 0x07) & 0xf0 & ~(ldu8(s + CirrusVGAState.gr + 0x0b) >> 1 & 0x10)) << 16);
        } else {
            if (ldu8(np2clvga + NP2CLVGA.modex) != 0) {
                if ((ldu8(s + CirrusVGAState.gr + 0x06) & 0x08) != 0) {
                    st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0xb0000);
                } else {
                    st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0xa0000);
                }
            } else {
                // アクセス不可にしておく
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
            }
        }
        int generic_io = 0;
        if ((ldu8(s + CirrusVGAState.sr + 0x17) & 0x44) == 0x44) {
            generic_io = 1;
        } else if (ld32(s + CirrusVGAState.cirrus_srcptr) != ld32(s + CirrusVGAState.cirrus_srcptr_end)) {
            generic_io = 1;
        } else {
            if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x14) == 0x14) {
                generic_io = 1;
            } else if ((ldu8(s + CirrusVGAState.gr + 0x0B) & 0x02) != 0) {
                generic_io = 1;
            }
        }
        {
            mode = ldu8(s + CirrusVGAState.gr + 0x05) & 0x7;
            if (generic_io == 0 && (Integer.compareUnsigned(mode, 4) < 0 || Integer.compareUnsigned(mode, 5) > 0 || (ldu8(s + CirrusVGAState.gr + 0x0B) & 0x4) == 0) && (ldu8(s + CirrusVGAState.sr + 0x04) & 0x08) != 0) {
                map_linear_vram(s);
                st32(g_cirrus_linear_write, fp_cirrus_linear_mem_writeb);
                st32(g_cirrus_linear_write + 4, fp_cirrus_linear_mem_writew);
                st32(g_cirrus_linear_write + 8, fp_cirrus_linear_mem_writel);
            } else {
                unmap_linear_vram(s);
                st32(g_cirrus_linear_write, fp_cirrus_linear_writeb);
                st32(g_cirrus_linear_write + 4, fp_cirrus_linear_writew);
                st32(g_cirrus_linear_write + 8, fp_cirrus_linear_writel);
            }
        }
        cirrus_linear_mmio_update(s);
        pc98_cirrus_vga_update_memp_map();
    }

    /**
     * I/O ports
     * PC-98用I/Oポート -> CL-GD54xxネイティブポート変換
     */
    public static int vga_convert_ioport(int addr) {
        // PCI版はポート番号そのまま
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 && (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFA || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9)) {
            if ((addr & 0xFF0) == 0x3C0 || (addr & 0xFF0) == 0x3B0 || (addr & 0xFF0) == 0x3D0) {
                st32(np2clvga + NP2CLVGA.gd54xxtype, 0xA0);
                st8(cirrusvga + CirrusVGAState.sr + 0x1F, 0x2d);
                // MemClock
                st8(cirrusvga + CirrusVGAState.gr + 0x18, 0x0f);
                // fastest memory configuration
                st8(cirrusvga + CirrusVGAState.sr + 0x0f, 0x18);
                st8(cirrusvga + CirrusVGAState.sr + 0x17, 0x20);
                st8(cirrusvga + CirrusVGAState.sr + 0x15, 0x03);
                // memory size, 3=2MB, 4=4MB
                st32(cirrusvga + CirrusVGAState.device_id, 0x2E << 2);
                st8(cirrusvga + CirrusVGAState.cr + 0x27, ld32(cirrusvga + CirrusVGAState.device_id) & 0xff);
                st32(cirrusvga + CirrusVGAState.bustype, 0x20);
                cirrus_update_memory_access(cirrusvga);
                pc98_cirrus_vga_setvramsize();
                pc98_cirrus_vga_initVRAMWindowAddr();
            }
        }
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            // 内蔵・純正ボード用
            if ((addr & 0xFF0) == 0xCA0 || (addr & 0xFF0) == 0xC50) {
                addr = 0x3C0 | addr & 0xf;
            } else {
                if (addr == 0xBA4 || addr == 0xB54) {
                    addr = 0x3B4;
                }
                if (addr == 0xBA5 || addr == 0xB55) {
                    addr = 0x3B5;
                }
                if (addr == 0xDA4 || addr == 0xD54) {
                    addr = 0x3D4;
                }
                if (addr == 0xDA5 || addr == 0xD55) {
                    addr = 0x3D5;
                }
                if (addr == 0xBAA || addr == 0xB5A) {
                    addr = 0x3BA;
                }
                if (addr == 0xDAA || addr == 0xD5A) {
                    addr = 0x3DA;
                }
            }
        } else {
            // WAB用
            if ((addr & 0xF0FF) == (0x40E0 | ld32(cirrusvga_melcowab_ofs))) {
                addr = 0x3C0 | addr >>> 8 & 0xf;
            } else {
                // if(addr==0x51E1+cirrusvga_melcowab_ofs) addr = 0x3B4; // ???
                // if(addr==0x57E1+cirrusvga_melcowab_ofs) addr = 0x3B5; // ???
                // if(addr==0x54E0+cirrusvga_melcowab_ofs) addr = 0x3D4;
                // if(addr==0x55E0+cirrusvga_melcowab_ofs) addr = 0x3D5;
                // if(addr==0x5BE1+cirrusvga_melcowab_ofs) addr = 0x3BA; // ???
                // if(addr==0x5AE0+cirrusvga_melcowab_ofs) addr = 0x3DA;
                if (addr == 0x58E0 + ld32(cirrusvga_melcowab_ofs)) {
                    addr = 0x3B4;
                }
                if (addr == 0x59E0 + ld32(cirrusvga_melcowab_ofs)) {
                    addr = 0x3B5;
                }
                // if (addr == 0x3AE0 + cirrusvga_melcowab_ofs) addr = 0x3BA;
                if (addr == 0x54E0 + ld32(cirrusvga_melcowab_ofs)) {
                    addr = 0x3D4;
                }
                if (addr == 0x55E0 + ld32(cirrusvga_melcowab_ofs)) {
                    addr = 0x3D5;
                }
                if (addr == 0x5AE0 + ld32(cirrusvga_melcowab_ofs)) {
                    addr = 0x3DA;
                }
            }
        }
        return addr;
    }

    public static int vga_ioport_read(int opaque, int addr) {
        final int fp = enter(16);
        int s = opaque;
        final int val_p = fp + 0;
        int index = 0;
        // ポート決め打ちなので無理矢理変換
        addr = vga_convert_ioport(addr);
        // TRACEOUT(("CIRRUS VGA: read %04X", addr));
        // check port range access depending on color/monochrome mode
        if (Integer.compareUnsigned(addr, 0x3b0) >= 0 && Integer.compareUnsigned(addr, 0x3bf) <= 0 && (ldu8(s + CirrusVGAState.msr) & 0x01) != 0 || Integer.compareUnsigned(addr, 0x3d0) >= 0 && Integer.compareUnsigned(addr, 0x3df) <= 0 && (ldu8(s + CirrusVGAState.msr) & 0x01) == 0) {
            st32(val_p, 0xff);
        } else {
            switch (addr) {
            case 0x3c0:
                if (ld32(s + CirrusVGAState.ar_flip_flop) == 0) {
                    st32(val_p, ldu8(s + CirrusVGAState.ar_index));
                } else {
                    st32(val_p, 0);
                }
                break;
            case 0x3c1:
                index = ldu8(s + CirrusVGAState.ar_index) & 0x1f;
                if (index < 21) {
                    st32(val_p, ldu8(s + CirrusVGAState.ar + index));
                } else {
                    st32(val_p, 0);
                }
                break;
            case 0x3c2:
                st32(val_p, ldu8(s + CirrusVGAState.st00));
                break;
            case 0x3c4:
                st32(val_p, ldu8(s + CirrusVGAState.sr_index));
                break;
            case 0x3c5:
                if (cirrus_hook_read_sr(s, ldu8(s + CirrusVGAState.sr_index), val_p) != 0) {
                    break;
                }
                st32(val_p, ldu8(s + CirrusVGAState.sr + ldu8(s + CirrusVGAState.sr_index)));
                break;
            case 0x3c6:
                cirrus_read_hidden_dac(s, val_p);
                break;
            case 0x3c7:
                st32(val_p, ldu8(s + CirrusVGAState.dac_state));
                break;
            case 0x3c8:
                st32(val_p, ldu8(s + CirrusVGAState.dac_write_index));
                st8(s + CirrusVGAState.cirrus_hidden_dac_lockindex, 0);
                break;
            case 0x3c9:
                if (cirrus_hook_read_palette(s, val_p) != 0) {
                    break;
                }
                st32(val_p, ldu8(s + CirrusVGAState.palette + (ldu8(s + CirrusVGAState.dac_read_index) * 3 + ldu8(s + CirrusVGAState.dac_sub_index))));
                if (st8(s + CirrusVGAState.dac_sub_index, ldu8(s + CirrusVGAState.dac_sub_index) + 1 & 0xff) == 3) {
                    st8(s + CirrusVGAState.dac_sub_index, 0);
                    st8(s + CirrusVGAState.dac_read_index, ldu8(s + CirrusVGAState.dac_read_index) + 1 & 0xff);
                }
                break;
            case 0x3ca:
                st32(val_p, ldu8(s + CirrusVGAState.fcr));
                break;
            case 0x3cc:
                st32(val_p, ldu8(s + CirrusVGAState.msr));
                break;
            case 0x3ce:
                st32(val_p, ldu8(s + CirrusVGAState.gr_index));
                break;
            case 0x3cf:
                if (cirrus_hook_read_gr(s, ldu8(s + CirrusVGAState.gr_index), val_p) != 0) {
                    break;
                }
                st32(val_p, ldu8(s + CirrusVGAState.gr + ldu8(s + CirrusVGAState.gr_index)));
                break;
            case 0x3b4:
            case 0x3d4:
                st32(val_p, ldu8(s + CirrusVGAState.cr_index));
                break;
            case 0x3b5:
            case 0x3d5:
                if (cirrus_hook_read_cr(s, ldu8(s + CirrusVGAState.cr_index), val_p) != 0) {
                    break;
                }
                st32(val_p, ldu8(s + CirrusVGAState.cr + ldu8(s + CirrusVGAState.cr_index)));
                break;
            case 0x3ba:
            case 0x3da:
                st32(val_p, st8(s + CirrusVGAState.st01, Fn.I_I(ld32(s + CirrusVGAState.retrace)).call(s)));
                // if(np2clvga.gd54xxtype == CIRRUS_98ID_WSN){
                // val = 0xC2;
                // }
                // if(np2clvga.gd54xxtype == CIRRUS_98ID_WSN){
                // val = 0xc7;
                // }
                st32(s + CirrusVGAState.ar_flip_flop, 0);
                break;
            default:
                st32(val_p, 0x00);
                break;
            }
        }
        // TRACEOUT(("VGA: read addr=0x%04x data=0x%02x\n", addr, val));
        return leave(fp + 16, ld32(val_p));
    }

    public static int vga_ioport_read_wrap(int addr) {
        return vga_ioport_read(cirrusvga, addr) & 0xff;
    }

    public static int cirrusvga_ioport_read_wrap16(int addr) {
        int ret = 0;
        addr = vga_convert_ioport(addr);
        ret = vga_ioport_read(cirrusvga, addr) & 0xffff;
        ret = (ret | (vga_ioport_read(cirrusvga, addr + 1) & 0xffff) << 8) & 0xffff;
        return ret;
    }

    public static int cirrusvga_ioport_read_wrap32(int addr) {
        int ret = 0;
        addr = vga_convert_ioport(addr);
        ret = vga_ioport_read(cirrusvga, addr);
        ret |= vga_ioport_read(cirrusvga, addr + 1) << 8;
        ret |= vga_ioport_read(cirrusvga, addr + 2) << 16;
        ret |= vga_ioport_read(cirrusvga, addr + 3) << 24;
        return ret;
    }

    public static void vga_ioport_write(int opaque, int addr, int val) {
        int s = opaque;
        int index = 0;
        // ポート決め打ちなので無理矢理変換
        addr = vga_convert_ioport(addr);
        // TRACEOUT(("CIRRUS VGA: write %04X %02X", addr, val));
        // check port range access depending on color/monochrome mode
        if (Integer.compareUnsigned(addr, 0x3b0) >= 0 && Integer.compareUnsigned(addr, 0x3bf) <= 0 && (ldu8(s + CirrusVGAState.msr) & 0x01) != 0 || Integer.compareUnsigned(addr, 0x3d0) >= 0 && Integer.compareUnsigned(addr, 0x3df) <= 0 && (ldu8(s + CirrusVGAState.msr) & 0x01) == 0) {
            return;
        }
        // TRACEOUT(("VGA: write addr=0x%04x data=0x%02x\n", addr, val));
        switch (addr) {
        case 0x3c0:
            if (ld32(s + CirrusVGAState.ar_flip_flop) == 0) {
                val &= 0x3f;
                st8(s + CirrusVGAState.ar_index, val & 0xff);
            } else {
                index = ldu8(s + CirrusVGAState.ar_index) & 0x1f;
                switch (index) {
                case 0x00:
                case 0x01:
                case 0x02:
                case 0x03:
                case 0x04:
                case 0x05:
                case 0x06:
                case 0x07:
                case 0x08:
                case 0x09:
                case 0x0a:
                case 0x0b:
                case 0x0c:
                case 0x0d:
                case 0x0e:
                case 0x0f:
                    st8(s + CirrusVGAState.ar + index, val & 0x3f);
                    break;
                case 0x10:
                    st8(s + CirrusVGAState.ar + index, val & ~0x10 & 0xff);
                    break;
                case 0x11:
                    st8(s + CirrusVGAState.ar + index, val & 0xff);
                    break;
                case 0x12:
                    st8(s + CirrusVGAState.ar + index, val & ~0xc0 & 0xff);
                    break;
                case 0x13:
                    st8(s + CirrusVGAState.ar + index, val & ~0xf0 & 0xff);
                    break;
                case 0x14:
                    st8(s + CirrusVGAState.ar + index, val & ~0xf0 & 0xff);
                    break;
                default:
                    break;
                }
            }
            st32(s + CirrusVGAState.ar_flip_flop, ld32(s + CirrusVGAState.ar_flip_flop) ^ 1);
            break;
        case 0x3c2:
            st8(s + CirrusVGAState.msr, val & ~0x10 & 0xff);
            Fn.V_I(ld32(s + CirrusVGAState.update_retrace_info)).call(s);
            break;
        case 0x3c4:
            st8(s + CirrusVGAState.sr_index, val & 0xff);
            break;
        case 0x3c5:
            if (cirrus_hook_write_sr(s, ldu8(s + CirrusVGAState.sr_index), val) != 0) {
                break;
            }
            st8(s + CirrusVGAState.sr + ldu8(s + CirrusVGAState.sr_index), val & ldu8(sr_mask + ldu8(s + CirrusVGAState.sr_index)));
            if (ldu8(s + CirrusVGAState.sr_index) == 1) {
                Fn.V_I(ld32(s + CirrusVGAState.update_retrace_info)).call(s);
            }
            break;
        case 0x3c6:
            cirrus_write_hidden_dac(s, val);
            break;
        case 0x3c7:
            st8(s + CirrusVGAState.dac_read_index, val & 0xff);
            st8(s + CirrusVGAState.dac_sub_index, 0);
            st8(s + CirrusVGAState.dac_state, 3);
            break;
        case 0x3c8:
            st8(s + CirrusVGAState.dac_write_index, val & 0xff);
            st8(s + CirrusVGAState.dac_sub_index, 0);
            st8(s + CirrusVGAState.dac_state, 0);
            break;
        case 0x3c9:
            if (cirrus_hook_write_palette(s, val) != 0) {
                break;
            }
            st8(s + CirrusVGAState.dac_cache + ldu8(s + CirrusVGAState.dac_sub_index), val & 0xff);
            if (st8(s + CirrusVGAState.dac_sub_index, ldu8(s + CirrusVGAState.dac_sub_index) + 1 & 0xff) == 3) {
                Libc.memcpy(s + CirrusVGAState.palette + ldu8(s + CirrusVGAState.dac_write_index) * 3, s + CirrusVGAState.dac_cache, 3);
                st8(s + CirrusVGAState.dac_sub_index, 0);
                st8(s + CirrusVGAState.dac_write_index, ldu8(s + CirrusVGAState.dac_write_index) + 1 & 0xff);
                st8(Wab.np2wab + NP2WAB.paletteChanged, 1);
                // パレット変えました
                cirrusvga_updated = 1;
            }
            break;
            // case 0x3cc:
            // s->msr = val;
            // break;
        case 0x3ce:
            st8(s + CirrusVGAState.gr_index, val & 0xff);
            break;
        case 0x3cf:
            if (cirrus_hook_write_gr(s, ldu8(s + CirrusVGAState.gr_index), val) != 0) {
                break;
            }
            st8(s + CirrusVGAState.gr + ldu8(s + CirrusVGAState.gr_index), val & ldu8(gr_mask + ldu8(s + CirrusVGAState.gr_index)));
            break;
        case 0x3b4:
        case 0x3d4:
            st8(s + CirrusVGAState.cr_index, val & 0xff);
            break;
        case 0x3b5:
        case 0x3d5:
            if (cirrus_hook_write_cr(s, ldu8(s + CirrusVGAState.cr_index), val) != 0) {
                cirrusvga_updated = 1;
                break;
            }
            // handle CR0-7 protection
            if ((ldu8(s + CirrusVGAState.cr + 0x11) & 0x80) != 0 && ldu8(s + CirrusVGAState.cr_index) <= 7) {
                // can always write bit 4 of CR7
                if (ldu8(s + CirrusVGAState.cr_index) == 7) {
                    st8(s + CirrusVGAState.cr + 7, ldu8(s + CirrusVGAState.cr + 7) & ~0x10 | val & 0x10);
                }
                cirrusvga_updated = 1;
                return;
            }
            switch (ldu8(s + CirrusVGAState.cr_index)) {
            case 0x01:
            case 0x07:
            case 0x09:
            case 0x0c:
            case 0x0d:
            case 0x12:
                st8(s + CirrusVGAState.cr + ldu8(s + CirrusVGAState.cr_index), val & 0xff);
                break;
            default:
                st8(s + CirrusVGAState.cr + ldu8(s + CirrusVGAState.cr_index), val & 0xff);
                break;
            }
            switch (ldu8(s + CirrusVGAState.cr_index)) {
            case 0x00:
            case 0x04:
            case 0x05:
            case 0x06:
            case 0x07:
            case 0x11:
            case 0x17:
                Fn.V_I(ld32(s + CirrusVGAState.update_retrace_info)).call(s);
                break;
            }
            // if(np2clvga.gd54xxtype == CIRRUS_98ID_WAB){
            // int width, height;
            // cirrus_get_resolution((VGAState *) s, &width, &height);
            // switch(s->cr_index) {
            // case 0x04:
            // if(width==640)
            // np2wab.shiftX = val - 0x54;
            // else if(width==800)
            // np2wab.shiftX = val - 0x69;
            // else if(width==1024)
            // np2wab.shiftX = val - 0x85;
            // else
            // np2wab.shiftX = 0;
            // break;
            // case 0x10:
            // if(width==640)
            // np2wab.shiftX = val - 0xEA;
            // else if(width==800)
            // np2wab.shiftX = val - 0x5D;
            // else if(width==1024)
            // np2wab.shiftX = val - 0x68;
            // else
            // np2wab.shiftX = 0;
            // break;
            // }
            // }
            cirrusvga_updated = 1;
            break;
        case 0x3ba:
        case 0x3da:
            st8(s + CirrusVGAState.fcr, val & 0x10);
            break;
        }
    }

    public static void vga_ioport_write_wrap(int addr, int dat) {
        vga_ioport_write(cirrusvga, addr, dat);
    }

    public static void cirrusvga_ioport_write_wrap16(int addr, int dat) {
        addr = vga_convert_ioport(addr);
        vga_ioport_write(cirrusvga, addr, dat & 0xff);
        vga_ioport_write(cirrusvga, addr + 1, dat >>> 8 & 0xff);
    }

    public static void cirrusvga_ioport_write_wrap32(int addr, int dat) {
        addr = vga_convert_ioport(addr);
        vga_ioport_write(cirrusvga, addr, dat & 0xff);
        vga_ioport_write(cirrusvga, addr + 1, dat >>> 8 & 0xff);
        vga_ioport_write(cirrusvga, addr + 2, dat >>> 16 & 0xff);
        vga_ioport_write(cirrusvga, addr + 3, dat >>> 24 & 0xff);
    }

    /**
     *  memory-mapped I/O access
     */
    public static int cirrus_mmio_readb(int opaque, int addr) {
        int s = opaque;
        addr &= 0x1000 - 1;
        if (Integer.compareUnsigned(addr, 0x100) >= 0) {
            return cirrus_mmio_blt_read(s, addr - 0x100);
        } else {
            return vga_ioport_read(s, addr + 0x3c0);
        }
    }

    public static int cirrus_mmio_readw(int opaque, int addr) {
        int v = 0;
        v = cirrus_mmio_readb(opaque, addr);
        v |= cirrus_mmio_readb(opaque, addr + 1) << 8;
        return v;
    }

    public static int cirrus_mmio_readl(int opaque, int addr) {
        int v = 0;
        v = cirrus_mmio_readb(opaque, addr);
        v |= cirrus_mmio_readb(opaque, addr + 1) << 8;
        v |= cirrus_mmio_readb(opaque, addr + 2) << 16;
        v |= cirrus_mmio_readb(opaque, addr + 3) << 24;
        return v;
    }

    public static void cirrus_mmio_writeb(int opaque, int addr, int val) {
        int s = opaque;
        addr &= 0x1000 - 1;
        if (Integer.compareUnsigned(addr, 0x100) >= 0) {
            cirrus_mmio_blt_write(s, addr - 0x100, val & 0xff);
        } else {
            vga_ioport_write(s, addr + 0x3c0, val);
        }
    }

    public static void cirrus_mmio_writew(int opaque, int addr, int val) {
        cirrus_mmio_writeb(opaque, addr, val & 0xff);
        cirrus_mmio_writeb(opaque, addr + 1, val >>> 8 & 0xff);
    }

    public static void cirrus_mmio_writel(int opaque, int addr, int val) {
        cirrus_mmio_writeb(opaque, addr, val & 0xff);
        cirrus_mmio_writeb(opaque, addr + 1, val >>> 8 & 0xff);
        cirrus_mmio_writeb(opaque, addr + 2, val >>> 16 & 0xff);
        cirrus_mmio_writeb(opaque, addr + 3, val >>> 24 & 0xff);
    }

    public static int cirrus_mmio_readb_wab(int opaque, int addr) {
        int s = opaque;
        addr &= ~ld32(np2clvga + NP2CLVGA.pciMMIO_Mask);
        if (Integer.compareUnsigned(addr, 0x8000) >= 0) {
            return cirrus_mmio_blt_read(s, addr - 0x8000 & 0x7fff);
        } else {
            return vga_ioport_read(s, addr & 0x7fff);
        }
    }

    public static int cirrus_mmio_readw_wab(int opaque, int addr) {
        int v = 0;
        v = cirrus_mmio_readb_wab(opaque, addr);
        v |= cirrus_mmio_readb_wab(opaque, addr + 1) << 8;
        return v;
    }

    public static int cirrus_mmio_readl_wab(int opaque, int addr) {
        int v = 0;
        v = cirrus_mmio_readb_wab(opaque, addr);
        v |= cirrus_mmio_readb_wab(opaque, addr + 1) << 8;
        v |= cirrus_mmio_readb_wab(opaque, addr + 2) << 16;
        v |= cirrus_mmio_readb_wab(opaque, addr + 3) << 24;
        return v;
    }

    public static void cirrus_mmio_writeb_wab(int opaque, int addr, int val) {
        int s = opaque;
        addr &= ~ld32(np2clvga + NP2CLVGA.pciMMIO_Mask);
        if (Integer.compareUnsigned(addr, 0x8000) >= 0) {
            // addr = (addr - 0x8000) & 0x7fff;
            cirrus_mmio_blt_write(s, addr - 0x8000 & 0x7fff, val & 0xff);
        } else {
            // addr = addr & 0x7fff;
            // if(addr > CIRRUS_PNPMMIO_SIZE) return;
            vga_ioport_write(s, addr & 0x7fff, val);
        }
    }

    public static void cirrus_mmio_writew_wab(int opaque, int addr, int val) {
        cirrus_mmio_writeb_wab(opaque, addr, val & 0xff);
        cirrus_mmio_writeb_wab(opaque, addr + 1, val >>> 8 & 0xff);
    }

    public static void cirrus_mmio_writel_wab(int opaque, int addr, int val) {
        cirrus_mmio_writeb_wab(opaque, addr, val & 0xff);
        cirrus_mmio_writeb_wab(opaque, addr + 1, val >>> 8 & 0xff);
        cirrus_mmio_writeb_wab(opaque, addr + 2, val >>> 16 & 0xff);
        cirrus_mmio_writeb_wab(opaque, addr + 3, val >>> 24 & 0xff);
    }

    public static int cirrus_mmio_readb_iodata(int opaque, int addr) {
        int s = opaque;
        addr &= ~ld32(np2clvga + NP2CLVGA.pciMMIO_Mask);
        addr = addr - 0x8000 & 0x7fff;
        return cirrus_mmio_blt_read(s, addr & 0x1000 - 1);
    }

    public static int cirrus_mmio_readw_iodata(int opaque, int addr) {
        int v = 0;
        v = cirrus_mmio_readb_iodata(opaque, addr);
        v |= cirrus_mmio_readb_iodata(opaque, addr + 1) << 8;
        return v;
    }

    public static int cirrus_mmio_readl_iodata(int opaque, int addr) {
        int v = 0;
        v = cirrus_mmio_readb_iodata(opaque, addr);
        v |= cirrus_mmio_readb_iodata(opaque, addr + 1) << 8;
        v |= cirrus_mmio_readb_iodata(opaque, addr + 2) << 16;
        v |= cirrus_mmio_readb_iodata(opaque, addr + 3) << 24;
        return v;
    }

    public static void cirrus_mmio_writeb_iodata(int opaque, int addr, int val) {
        int s = opaque;
        addr &= ~ld32(np2clvga + NP2CLVGA.pciMMIO_Mask);
        if ((ldu8(s + CirrusVGAState.gr + 0x31) & 0x01) == 0) {
            addr = addr - 0x8000 & 0x7fff;
            cirrus_mmio_blt_write(s, addr & 0x1000 - 1, val & 0xff);
        }
    }

    public static void cirrus_mmio_writew_iodata(int opaque, int addr, int val) {
        cirrus_mmio_writeb_iodata(opaque, addr, val & 0xff);
        cirrus_mmio_writeb_iodata(opaque, addr + 1, val >>> 8 & 0xff);
    }

    public static void cirrus_mmio_writel_iodata(int opaque, int addr, int val) {
        cirrus_mmio_writeb_iodata(opaque, addr, val & 0xff);
        cirrus_mmio_writeb_iodata(opaque, addr + 1, val >>> 8 & 0xff);
        cirrus_mmio_writeb_iodata(opaque, addr + 2, val >>> 16 & 0xff);
        cirrus_mmio_writeb_iodata(opaque, addr + 3, val >>> 24 & 0xff);
    }

    /**
     * load/save state
     */
    public static void pc98_cirrus_vga_save() {
        final int fp = enter(16);
        int s = cirrusvga;
        int pos = 0;
        int f = cirrusvga_statsavebuf;
        // char test[500] = {0};
        final int state_ver_p = fp + 0;
        st32(state_ver_p, 5);
        final int intbuf_p = fp + 4;
        Libc.memcpy(f + pos, state_ver_p, 4);
        pos = pos + 4;
        // ステートセーブ バージョン番号
        // この際全部保存
        Libc.memcpy(f + pos, vramptr, 4096 * 1024);
        pos += 4096 * 1024;
        Libc.memcpy(f + pos, s + CirrusVGAState.vram_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.vram_size, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.lfb_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.lfb_end, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.map_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.map_end, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.lfb_vram_mapped, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.bios_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.bios_size, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.it_shift, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.latch, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.sr_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.sr, 256);
        pos = pos + 256;
        Libc.memcpy(f + pos, s + CirrusVGAState.gr_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.gr, 256);
        pos = pos + 256;
        Libc.memcpy(f + pos, s + CirrusVGAState.ar_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.ar, 21);
        pos = pos + 21;
        Libc.memcpy(f + pos, s + CirrusVGAState.ar_flip_flop, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cr_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cr, 256);
        pos = pos + 256;
        Libc.memcpy(f + pos, s + CirrusVGAState.msr, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.fcr, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.st00, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.st01, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.dac_state, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.dac_sub_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.dac_read_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.dac_write_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.dac_cache, 3);
        pos = pos + 3;
        Libc.memcpy(f + pos, s + CirrusVGAState.dac_8bit, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.palette, 768);
        pos = pos + 768;
        Libc.memcpy(f + pos, s + CirrusVGAState.bank_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.vga_io_memory, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.vbe_index, 2);
        pos = pos + 2;
        Libc.memcpy(f + pos, s + CirrusVGAState.vbe_regs, 20);
        pos = pos + 20;
        Libc.memcpy(f + pos, s + CirrusVGAState.vbe_start_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.vbe_line_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.vbe_bank_mask, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.font_offsets, 8);
        pos = pos + 8;
        Libc.memcpy(f + pos, s + CirrusVGAState.graphic_mode, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.shift_control, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.double_scan, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.line_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.line_compare, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.start_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.plane_updated, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_line_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_cw, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_ch, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_width, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_height, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_scr_width, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_scr_height, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_depth, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cursor_start, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cursor_end, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cursor_offset, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.invalidated_y_table, 256);
        pos = pos + 256;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_palette, 1024);
        pos = pos + 1024;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_ch_attr, 64000);
        pos = pos + 64000;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_linear_io_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_linear_bitblt_io_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_mmio_io_addr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_addr_mask, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.linear_mmio_mask, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_shadow_gr0, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_shadow_gr1, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_hidden_dac_lockindex, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_hidden_dac_data, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_bank_base, 8);
        pos = pos + 8;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_bank_limit, 8);
        pos = pos + 8;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_hidden_palette, 48);
        pos = pos + 48;
        Libc.memcpy(f + pos, s + CirrusVGAState.hw_cursor_x, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.hw_cursor_y, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_pixelwidth, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_width, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_height, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_dstpitch, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_srcpitch, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_fgcol, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_bgcol, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_dstaddr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_srcaddr, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_mode, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_blt_modeext, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_bltbuf, 8192);
        pos = pos + 8192;
        st32(intbuf_p, ld32(s + CirrusVGAState.cirrus_srcptr) - (s + CirrusVGAState.cirrus_bltbuf));
        Libc.memcpy(f + pos, intbuf_p, 4);
        pos = pos + 4;
        st32(intbuf_p, ld32(s + CirrusVGAState.cirrus_srcptr_end) - (s + CirrusVGAState.cirrus_bltbuf));
        Libc.memcpy(f + pos, intbuf_p, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.cirrus_srccounter, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_hw_cursor_size, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_hw_cursor_x, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_hw_cursor_y, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_hw_cursor_y_start, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.last_hw_cursor_y_end, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.real_vram_size, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.device_id, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.bustype, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, np2clvga + NP2CLVGA.VRAMWindowAddr3, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, s + CirrusVGAState.videowindow_dblbuf_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, s + CirrusVGAState.graphics_dblbuf_index, 1);
        pos = pos + 1;
        Libc.memcpy(f + pos, cirrusvga_wab_59e1, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, cirrusvga_wab_51e1, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, cirrusvga_wab_5be1, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, cirrusvga_wab_40e1, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, cirrusvga_wab_46e8, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, cirrusvga_melcowab_ofs, 4);
        pos = pos + 4;
        Libc.memcpy(f + pos, cirrusvga_wab_42e1, 4);
        pos = pos + 4;
        leave(fp + 16);
    }

    public static void pc98_cirrus_vga_load() {
        final int fp = enter(16);
        int s = cirrusvga;
        int f = cirrusvga_statsavebuf;
        int pos = 0;
        final int state_ver_p = fp + 0;
        st32(state_ver_p, 0);
        final int intbuf_p = fp + 4;
        // int width, height;
        // HAXMはレジューム前にPCIメモリ割り当て解除
        Libc.memcpy(state_ver_p, f + pos, 4);
        pos = pos + 4;
        // バージョン番号
        switch (ld32(state_ver_p)) {
        case 0:
            st32(s + CirrusVGAState.latch, ld32(state_ver_p));
            // ver0.86 rev22以前はlatchは常にゼロ（のはず）
            Libc.memcpy(s + CirrusVGAState.sr_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.sr, f + pos, 256);
            pos += 256;
            Libc.memcpy(s + CirrusVGAState.gr_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_shadow_gr0, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_shadow_gr1, f + pos, 1);
            pos = pos + 1;
            st8(s + CirrusVGAState.gr, ldu8(s + CirrusVGAState.cirrus_shadow_gr0) & 0x0f);
            st8(s + CirrusVGAState.gr + 0x01, ldu8(s + CirrusVGAState.cirrus_shadow_gr1) & 0x0f);
            Libc.memcpy(s + CirrusVGAState.gr + 2, f + pos, 254);
            pos += 254;
            Libc.memcpy(s + CirrusVGAState.ar_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.ar, f + pos, 21);
            pos += 21;
            Libc.memcpy(s + CirrusVGAState.ar_flip_flop, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cr_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cr, f + pos, 256);
            pos += 256;
            Libc.memcpy(s + CirrusVGAState.msr, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.fcr, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.st00, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.st01, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_state, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_sub_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_read_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_write_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_cache, f + pos, 3);
            pos += 3;
            Libc.memcpy(s + CirrusVGAState.palette, f + pos, 768);
            pos += 768;
            Libc.memcpy(s + CirrusVGAState.bank_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_hidden_dac_lockindex, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_hidden_dac_data, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.hw_cursor_x, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.hw_cursor_y, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(vramptr, f + pos, 4096 * 1024);
            pos += 4096 * 1024;
            break;
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
            Libc.memcpy(vramptr, f + pos, 4096 * 1024);
            pos += 4096 * 1024;
            Libc.memcpy(s + CirrusVGAState.vram_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.vram_size, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.lfb_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.lfb_end, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.map_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.map_end, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.lfb_vram_mapped, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.bios_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.bios_size, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.it_shift, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.latch, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.sr_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.sr, f + pos, 256);
            pos = pos + 256;
            Libc.memcpy(s + CirrusVGAState.gr_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.gr, f + pos, 256);
            pos = pos + 256;
            Libc.memcpy(s + CirrusVGAState.ar_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.ar, f + pos, 21);
            pos = pos + 21;
            Libc.memcpy(s + CirrusVGAState.ar_flip_flop, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cr_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cr, f + pos, 256);
            pos = pos + 256;
            Libc.memcpy(s + CirrusVGAState.msr, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.fcr, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.st00, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.st01, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_state, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_sub_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_read_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_write_index, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.dac_cache, f + pos, 3);
            pos = pos + 3;
            Libc.memcpy(s + CirrusVGAState.dac_8bit, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.palette, f + pos, 768);
            pos = pos + 768;
            Libc.memcpy(s + CirrusVGAState.bank_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.vga_io_memory, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.vbe_index, f + pos, 2);
            pos = pos + 2;
            Libc.memcpy(s + CirrusVGAState.vbe_regs, f + pos, 20);
            pos = pos + 20;
            Libc.memcpy(s + CirrusVGAState.vbe_start_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.vbe_line_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.vbe_bank_mask, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.font_offsets, f + pos, 8);
            pos = pos + 8;
            Libc.memcpy(s + CirrusVGAState.graphic_mode, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.shift_control, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.double_scan, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.line_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.line_compare, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.start_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.plane_updated, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_line_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_cw, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.last_ch, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.last_width, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_height, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_scr_width, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_scr_height, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_depth, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cursor_start, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cursor_end, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cursor_offset, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.invalidated_y_table, f + pos, 256);
            pos = pos + 256;
            Libc.memcpy(s + CirrusVGAState.last_palette, f + pos, 1024);
            pos = pos + 1024;
            Libc.memcpy(s + CirrusVGAState.last_ch_attr, f + pos, 64000);
            pos = pos + 64000;
            Libc.memcpy(s + CirrusVGAState.cirrus_linear_io_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_linear_bitblt_io_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_mmio_io_addr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_addr_mask, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.linear_mmio_mask, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_shadow_gr0, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_shadow_gr1, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_hidden_dac_lockindex, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_hidden_dac_data, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_bank_base, f + pos, 8);
            pos = pos + 8;
            Libc.memcpy(s + CirrusVGAState.cirrus_bank_limit, f + pos, 8);
            pos = pos + 8;
            Libc.memcpy(s + CirrusVGAState.cirrus_hidden_palette, f + pos, 48);
            pos = pos + 48;
            Libc.memcpy(s + CirrusVGAState.hw_cursor_x, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.hw_cursor_y, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_pixelwidth, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_width, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_height, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_dstpitch, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_srcpitch, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_fgcol, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_bgcol, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_dstaddr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_srcaddr, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_mode, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_blt_modeext, f + pos, 1);
            pos = pos + 1;
            Libc.memcpy(s + CirrusVGAState.cirrus_bltbuf, f + pos, 8192);
            pos = pos + 8192;
            Libc.memcpy(intbuf_p, f + pos, 4);
            pos = pos + 4;
            st32(s + CirrusVGAState.cirrus_srcptr, s + CirrusVGAState.cirrus_bltbuf + ld32(intbuf_p));
            Libc.memcpy(intbuf_p, f + pos, 4);
            pos = pos + 4;
            st32(s + CirrusVGAState.cirrus_srcptr_end, s + CirrusVGAState.cirrus_bltbuf + ld32(intbuf_p));
            Libc.memcpy(s + CirrusVGAState.cirrus_srccounter, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_hw_cursor_size, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_hw_cursor_x, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_hw_cursor_y, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_hw_cursor_y_start, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.last_hw_cursor_y_end, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.real_vram_size, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.device_id, f + pos, 4);
            pos = pos + 4;
            Libc.memcpy(s + CirrusVGAState.bustype, f + pos, 4);
            pos = pos + 4;
            if (Integer.compareUnsigned(ld32(state_ver_p), 2) >= 0) {
                Libc.memcpy(np2clvga + NP2CLVGA.VRAMWindowAddr3, f + pos, 4);
                pos = pos + 4;
            }
            if (Integer.compareUnsigned(ld32(state_ver_p), 3) >= 0) {
                Libc.memcpy(s + CirrusVGAState.videowindow_dblbuf_index, f + pos, 1);
                pos = pos + 1;
                Libc.memcpy(s + CirrusVGAState.graphics_dblbuf_index, f + pos, 1);
                pos = pos + 1;
            }
            if (Integer.compareUnsigned(ld32(state_ver_p), 4) >= 0) {
                Libc.memcpy(cirrusvga_wab_59e1, f + pos, 4);
                pos = pos + 4;
                Libc.memcpy(cirrusvga_wab_51e1, f + pos, 4);
                pos = pos + 4;
                Libc.memcpy(cirrusvga_wab_5be1, f + pos, 4);
                pos = pos + 4;
                Libc.memcpy(cirrusvga_wab_40e1, f + pos, 4);
                pos = pos + 4;
                Libc.memcpy(cirrusvga_wab_46e8, f + pos, 4);
                pos = pos + 4;
                Libc.memcpy(cirrusvga_melcowab_ofs, f + pos, 4);
                pos = pos + 4;
            }
            if (Integer.compareUnsigned(ld32(state_ver_p), 5) >= 0) {
                Libc.memcpy(cirrusvga_wab_42e1, f + pos, 4);
                pos = pos + 4;
            }
            break;
        default:
            break;
        }
        st32(s + CirrusVGAState.cirrus_rop, fp_cirrus_bitblt_rop_nop);
        // XXX: 本当はステートセーブで保存しないと駄目
        // 関数アドレス入れ直し
        st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, fp_pcidev_cirrus_cfgreg_w);
        pc98_cirrus_vga_updatePCIaddr();
        // 0==MMIO, 1==VRAM
        // 0==MMIO, 1==VRAM
        // 0==MMIO, 1==VRAM
        // i386hax_vm_removememoryarea(vramptr, np2clvga.pciLFB_Addr, lastlinmmio ? cirrusvga->linear_mmio_mask : cirrusvga->real_vram_size);
        cirrus_update_memory_access(s);
        st32(s + CirrusVGAState.graphic_mode, -1);
        cirrus_update_bank_ptr(s, 0);
        cirrus_update_bank_ptr(s, 1);
        // WAB画面サイズ強制更新
        st32(Wab.np2wab + NP2WAB.realWidth, 0);
        st32(Wab.np2wab + NP2WAB.realHeight, 0);
        st8(Wab.np2wab + NP2WAB.paletteChanged, 1);
        // パレット変えました
        cirrusvga_updated = 1;
        leave(fp + 16);
    }

    /**
     *  initialize
     */
    public static void cirrus_reset(int opaque) {
        int s = opaque;
        Libc.memset(s + CirrusVGAState.sr, 0, 256);
        Libc.memset(s + CirrusVGAState.cr, 0, 256);
        Libc.memset(s + CirrusVGAState.gr, 0, 256);
        Vga_int_h.vga_reset(s);
        unmap_linear_vram(s);
        st8(s + CirrusVGAState.sr + 0x06, 0x0f);
        if (ld32(s + CirrusVGAState.device_id) == 0x2E << 2) {
            // 4MB 64 bit memory config, always PCI
            st8(s + CirrusVGAState.sr + 0x1F, 0x2d);
            // MemClock
            st8(s + CirrusVGAState.gr + 0x18, 0x0f);
            // fastest memory configuration
            st8(s + CirrusVGAState.sr + 0x0f, 0x18);
            // 0x98;
            st8(s + CirrusVGAState.sr + 0x17, 0x20);
            st8(s + CirrusVGAState.sr + 0x15, 0x03);
        } else {
            st8(s + CirrusVGAState.sr + 0x1F, 0x22);
            // MemClock
            st8(s + CirrusVGAState.sr + 0x0F, 0x18);
            st8(s + CirrusVGAState.sr + 0x17, ld32(s + CirrusVGAState.bustype) & 0xff);
            st8(s + CirrusVGAState.sr + 0x15, 0x03);
        }
        st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
            st8(s + CirrusVGAState.sr + 0x0F, 0x10);
            st8(s + CirrusVGAState.sr + 0x15, 0x02);
        }
        pc98_cirrus_setWABreg();
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            Libc.memset(ld32(s + CirrusVGAState.vram_ptr), 0x00, ld32(s + CirrusVGAState.real_vram_size));
        } else {
            // Win2K seems to assume that the pattern buffer is at 0xff
            // initially !
            Libc.memset(ld32(s + CirrusVGAState.vram_ptr), 0xff, ld32(s + CirrusVGAState.real_vram_size));
        }
        Libc.memset(s + CirrusVGAState.palette, 0, 768);
        Libc.memset(s + CirrusVGAState.cirrus_hidden_palette, 0, 48);
        st8(s + CirrusVGAState.cirrus_hidden_dac_lockindex, 5);
        // s->cirrus_hidden_dac_data = 0;
        // XXX: for WinNT4.0
        st8(s + CirrusVGAState.cirrus_hidden_dac_data, 1);
        // XXX: Win2000のハードウェアアクセラレーションを動かすのに必要。理由は謎
        st8(s + CirrusVGAState.gr + 0x25, 0x06);
        st8(s + CirrusVGAState.gr + 0x26, 0x20);
        // XXX: Win2000で動かすのに必要。理由は謎
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 && (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFA || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9)) {
            st8(s + CirrusVGAState.msr, 0x03);
            st8(s + CirrusVGAState.sr + 0x08, 0xFE);
            st8(s + CirrusVGAState.gr + 0x0e, ldu8(s + CirrusVGAState.gr + 0x0e) & ~0x20);
            // XXX: for WinNT4.0
            st8(s + CirrusVGAState.gr + 0x33, 0x04);
            // XXX: for WinNT4.0
            st8(s + CirrusVGAState.cr + 0x5e, ldu8(s + CirrusVGAState.cr + 0x5e) & ~0x20);
        }
        // fh = fopen("vgadump.bin", "w+");
        // if (fh != FILEH_INVALID) {
        // fwrite(s, sizeof(CirrusVGAState), 1, fh);
        // fclose(fh);
        // }
        cirrusvga_updated = 1;
    }

    public static void ConvertYUV2RGB(int width, int srcYUV16, int dstRGB32Line) {
        int j = 0;
        int offset = 128;
        if ((ldu8(cirrusvga + CirrusVGAState.cr + 0x3f) & 0x10) != 0) {
            // if(cirrusvga->cr[0x3f] & 0x08){
            //  RGB555
            // memcpy(dstRGB32Line, srcYUV16, width);
            // }else{
            // YCC422
            for (j = 0; j < width / 2; j++) {
                int u0 = ldu8(srcYUV16 + (j * 4 + 0));
                int v0 = ldu8(srcYUV16 + (j * 4 + 1));
                int y1 = ldu8(srcYUV16 + (j * 4 + 2));
                int y0 = ldu8(srcYUV16 + (j * 4 + 3));
                int r0 = 298 * (y0 - 16) + 409 * (v0 - offset) + 128 >> 8;
                int g0 = 298 * (y0 - 16) - 100 * (u0 - offset) - 208 * (v0 - offset) + 128 >> 8;
                int b0 = 298 * (y0 - 16) + 516 * (u0 - offset) + 128 >> 8;
                int r1 = 298 * (y1 - 16) + 409 * (v0 - offset) + 128 >> 8;
                int g1 = 298 * (y1 - 16) - 100 * (u0 - offset) - 208 * (v0 - offset) + 128 >> 8;
                int b1 = 298 * (y1 - 16) + 516 * (u0 - offset) + 128 >> 8;
                st8(dstRGB32Line + (j * 8 + 0), (b0 < 0 ? 0 : b0 > 255 ? 255 : b0) & 0xff);
                st8(dstRGB32Line + (j * 8 + 1), (g0 < 0 ? 0 : g0 > 255 ? 255 : g0) & 0xff);
                st8(dstRGB32Line + (j * 8 + 2), (r0 < 0 ? 0 : r0 > 255 ? 255 : r0) & 0xff);
                st8(dstRGB32Line + (j * 8 + 4), (b1 < 0 ? 0 : b1 > 255 ? 255 : b1) & 0xff);
                st8(dstRGB32Line + (j * 8 + 5), (g1 < 0 ? 0 : g1 > 255 ? 255 : g1) & 0xff);
                st8(dstRGB32Line + (j * 8 + 6), (r1 < 0 ? 0 : r1 > 255 ? 255 : r1) & 0xff);
            }
        } else {
            for (j = 0; j < width / 2; j++) {
                int u0 = ldu8(srcYUV16 + (j * 4 + 0));
                int y0 = ldu8(srcYUV16 + (j * 4 + 1));
                int v0 = ldu8(srcYUV16 + (j * 4 + 2));
                int y1 = ldu8(srcYUV16 + (j * 4 + 3));
                int r0 = 298 * (y0 - 16) + 409 * (v0 - offset) + 128 >> 8;
                int g0 = 298 * (y0 - 16) - 100 * (u0 - offset) - 208 * (v0 - offset) + 128 >> 8;
                int b0 = 298 * (y0 - 16) + 516 * (u0 - offset) + 128 >> 8;
                int r1 = 298 * (y1 - 16) + 409 * (v0 - offset) + 128 >> 8;
                int g1 = 298 * (y1 - 16) - 100 * (u0 - offset) - 208 * (v0 - offset) + 128 >> 8;
                int b1 = 298 * (y1 - 16) + 516 * (u0 - offset) + 128 >> 8;
                st8(dstRGB32Line + (j * 8 + 0), (b0 < 0 ? 0 : b0 > 255 ? 255 : b0) & 0xff);
                st8(dstRGB32Line + (j * 8 + 1), (g0 < 0 ? 0 : g0 > 255 ? 255 : g0) & 0xff);
                st8(dstRGB32Line + (j * 8 + 2), (r0 < 0 ? 0 : r0 > 255 ? 255 : r0) & 0xff);
                st8(dstRGB32Line + (j * 8 + 4), (b1 < 0 ? 0 : b1 > 255 ? 255 : b1) & 0xff);
                st8(dstRGB32Line + (j * 8 + 5), (g1 < 0 ? 0 : g1 > 255 ? 255 : g1) & 0xff);
                st8(dstRGB32Line + (j * 8 + 6), (r1 < 0 ? 0 : r1 > 255 ? 255 : r1) & 0xff);
            }
        }
    }

    /**
     * port: portable replacement of the GDI drawing below, the picture is put into np2wabwnd.pBuffer as 0x00RRGGBB
     */
    public static int cirrusvga_pixel(int p, int x, int bpp, int rgb555) {
        int v = 0;
        switch (bpp) {
        case 8:
            p = cirrusvga + CirrusVGAState.palette + ldu8(p + x) * 3;
            return Vga_int_h.c6_to_8(ldu8(p)) << 16 | Vga_int_h.c6_to_8(ldu8(p + 1)) << 8 | Vga_int_h.c6_to_8(ldu8(p + 2));
        case 16:
            v = ldu8(p + x * 2) | ldu8(p + (x * 2 + 1)) << 8;
            if (rgb555 != 0) {
                return (v >>> 10 & 31) * 255 / 31 << 16 | (v >>> 5 & 31) * 255 / 31 << 8 | (v & 31) * 255 / 31;
            }
            return (v >>> 11 & 31) * 255 / 31 << 16 | (v >>> 5 & 63) * 255 / 63 << 8 | (v & 31) * 255 / 31;
        case 24:
            return ldu8(p + (x * 3 + 2)) << 16 | ldu8(p + (x * 3 + 1)) << 8 | ldu8(p + x * 3);
        case 32:
            return ldu8(p + (x * 4 + 2)) << 16 | ldu8(p + (x * 4 + 1)) << 8 | ldu8(p + x * 4);
        default:
            v = ldu8(p + x * bpp / 8) >> 8 - bpp - x * bpp % 8 & (1 << bpp) - 1;
            p = cirrusvga + CirrusVGAState.palette + v * 3;
            return Vga_int_h.c6_to_8(ldu8(p)) << 16 | Vga_int_h.c6_to_8(ldu8(p + 1)) << 8 | Vga_int_h.c6_to_8(ldu8(p + 2));
        }
    }

    public static void cirrusvga_render(int vram_ptr, int width, int height, int bpp, int rgb555, int pitch) {
        int top = ld32(cirrusvga + CirrusVGAState.vram_ptr) + 4194304;
        int x = 0;
        int y = 0;
        if (width > 4096) {
            width = 4096;
        }
        if (height > 4096) {
            height = 4096;
        }
        for (y = 0; y < height; y++) {
            int dst = ld32(Wab.np2wabwnd + NP2WABWND.pBuffer) + y * width * 4;
            int src = vram_ptr + y * pitch;
            if (src + (width * bpp + 7) / 8 > top) {
                Libc.memset(dst, 0, width * 4);
                continue;
            }
            for (x = 0; x < width; x++) {
                st32(dst + x * 4, cirrusvga_pixel(src, x, bpp, rgb555));
            }
        }
    }

    public static void cirrusvga_render_window(int src, int srcw, int srch, int srcpitch, int format, int dstx, int dsty, int dstw, int dsth, int width, int height) {
        int top = ld32(cirrusvga + CirrusVGAState.vram_ptr) + 4194304;
        int bpp = format == 0 ? 32 : format == 4 || format == 5 ? 16 : 8;
        int linebuf = Libc.malloc(srcw * 4 + 16);
        int x = 0;
        int y = 0;
        for (y = 0; y < dsth; y++) {
            int line = src + y * srch / dsth * srcpitch;
            if (dsty + y < 0 || dsty + y >= height) {
                continue;
            }
            if (line + srcw * (format == 0 ? 2 : bpp / 8) > top) {
                break;
            }
            if (format == 0) {
                ConvertYUV2RGB(srcw, line, linebuf);
                line = linebuf;
            }
            for (x = 0; x < dstw; x++) {
                if (dstx + x < 0 || dstx + x >= width) {
                    continue;
                }
                st32(ld32(Wab.np2wabwnd + NP2WABWND.pBuffer) + ((dsty + y) * width + dstx + x) * 4, cirrusvga_pixel(line, x * srcw / dstw, bpp, 0));
            }
        }
        Libc.free(linebuf);
    }

    public static void cirrusvga_render_cursor(int curx, int cury, int cursize, int width, int height) {
        int palette = cirrusvga + CirrusVGAState.cirrus_hidden_palette;
        int base = 0;
        int src = 0;
        int color0 = 0;
        int color1 = 0;
        int x = 0;
        int y = 0;
        int b = 0;
        int poffset = 0;
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0xA0 && Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            base = ld32(cirrusvga + CirrusVGAState.vram_ptr) + 1048576 - 16384;
        } else {
            base = ld32(cirrusvga + CirrusVGAState.vram_ptr) + ld32(cirrusvga + CirrusVGAState.real_vram_size) - 16384;
        }
        color0 = Vga_int_h.c6_to_8(ldu8(palette)) << 16 | Vga_int_h.c6_to_8(ldu8(palette + 1)) << 8 | Vga_int_h.c6_to_8(ldu8(palette + 2));
        color1 = Vga_int_h.c6_to_8(ldu8(palette + 45)) << 16 | Vga_int_h.c6_to_8(ldu8(palette + 46)) << 8 | Vga_int_h.c6_to_8(ldu8(palette + 47));
        for (y = 0; y < cursize; y++) {
            if (cury + y < 0 || cury + y >= height) {
                continue;
            }
            if (cursize == 64) {
                src = base + (ldu8(cirrusvga + CirrusVGAState.sr + 0x13) & 0x3c) * 256 + y * 16;
                poffset = 8;
            } else {
                src = base + (ldu8(cirrusvga + CirrusVGAState.sr + 0x13) & 0x3f) * 256 + y * 4;
                poffset = 128;
            }
            for (x = 0; x < cursize; x++) {
                int dst = 0;
                if (curx + x < 0 || curx + x >= width) {
                    continue;
                }
                dst = ld32(Wab.np2wabwnd + NP2WABWND.pBuffer) + (cury + y) * width * 4 + curx * 4 + x * 4;
                b = ldu8(src + (x >> 3)) >> 7 - (x & 7) & 1 | (ldu8(src + (poffset + (x >> 3))) >> 7 - (x & 7) & 1) << 1;
                if (b == 1) {
                    st32(dst, ld32(dst) ^ 0xffffff);
                } else if (b == 2) {
                    st32(dst, color0);
                } else if (b == 3) {
                    st32(dst, color1);
                }
            }
        }
    }

    public static int cirrusvga_drawGraphic() {
        final int fp = enter(16);
        // #define DEBUG_CIRRUS_VRAM
        // static UINT32 kdown = 0;
        // static UINT32 kdownc = 0;
        // DEBUG
        // DEBUG
        // DEBUG
        int i = 0;
        int j = 0;
        final int width_p = fp + 0;
        final int height_p = fp + 4;
        int bpp = 0;
        int line_offset = 0;
        int r = 0;
        int scanW = 0;
        // VRAM上の1ラインのデータ幅(byte)
        int scanpixW = 0;
        // 実際に転送すべき1ラインのピクセル数(pixel)
        int scanshift = 0;
        int scanptr = 0;
        int vram_ptr = 0;
        int cursot_ofs_x = 0;
        int cursot_ofs_y = 0;
        int realWidth = 0;
        int realHeight = 0;
        // XXX: HAXMの仮想CPUがvramptrを書き換えることがあり、これの捕捉はできない。なのでメモリ比較で強引に検出 4MBくらいなら今時のPCならいいでしょう
        // 20260127 Win2k起動不良のためコメントアウト
        // if (!cirrusvga_updated && !np2wab.paletteChanged && lastvramoffs == np2wab.vramoffs) return 0;
        // VRAM上での1ラインのサイズ（表示幅と等しくない場合有り）
        line_offset = ldu8(cirrusvga + CirrusVGAState.cr + 0x13) | (ldu8(cirrusvga + CirrusVGAState.cr + 0x1b) & 0x10) << 4;
        line_offset <<= 3;
        vram_ptr = ld32(cirrusvga + CirrusVGAState.vram_ptr) + ld32(Wab.np2wab + NP2WAB.vramoffs);
        cirrusvga_drawGraphic_lastvramoffs = ld32(Wab.np2wab + NP2WAB.vramoffs);
        // if(cirrusvga->device_id == CIRRUS_ID_CLGD5446 || (np2clvga.gd54xxtype & CIRRUS_98ID_GA98NBMASK) == CIRRUS_98ID_GA98NBIC || (np2clvga.gd54xxtype & CIRRUS_98ID_WABMASK) == CIRRUS_98ID_WAB){
        // if((cirrusvga->cr[0x5e] & 0x7) == 0x1){
        // cirrusvga->graphics_dblbuf_index = (cirrusvga->graphics_dblbuf_index + 1) & 0x1;
        // }
        // if(cirrusvga->graphics_dblbuf_index != 0 || (cirrusvga->cr[0x1a] & 0x2) || (np2clvga.gd54xxtype & CIRRUS_98ID_GA98NBMASK) == CIRRUS_98ID_GA98NBIC || (np2clvga.gd54xxtype & CIRRUS_98ID_WABMASK) == CIRRUS_98ID_WAB)
        {
            // Screen Start A
            int addroffset = (ldu8(cirrusvga + CirrusVGAState.cr + 0x1d) >> 7 & 0x01) << 19 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x1b) >> 2 & 0x03) << 17 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x1b) >> 0 & 0x01) << 16 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x0c) >> 0 & 0xff) << 8 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x0d) >> 0 & 0xff) << 0;
            vram_ptr += addroffset * 4;
        }
        // }
        // DEBUG
        // 	vram_ptr = mem + 640*16*memshift;
        // vram_ptr += 640*16*memshift;
        // kdown = 1;
        // }else if(kdown){
        // vram_ptr = vram_ptr + 1024*768*1;
        // kdown = 0;
        // vram_ptr = mem + 1024*768*memshift;
        // kdownc = 1;
        // }else if(kdownc){
        // vram_ptr = vram_ptr + 1024*768*1;
        // kdownc = 0;
        // if(GetKeyState(VK_CONTROL)<0){
        // }
        // DEBUG (END)
        // Cirrusの色数と解像度を取得
        bpp = Fn.I_I(ld32(cirrusvga + CirrusVGAState.get_bpp)).call(cirrusvga);
        Fn.V_III(ld32(cirrusvga + CirrusVGAState.get_resolution)).call(cirrusvga, width_p, height_p);
        // bpp = 16;
        // width = 1024;
        // height = 768;
        // PC/AT MODE X compatible
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            if (ldu8(np2clvga + NP2CLVGA.modex) != 0) {
                if (cirrusvga_drawGraphic_lastmodex == 0) {
                    st8(cirrusvga + CirrusVGAState.sr + 0x07, ldu8(cirrusvga + CirrusVGAState.sr + 0x07) & ~0x01);
                }
                bpp = 8;
                st32(width_p, 320);
                st32(height_p, 240);
                line_offset = 320;
            } else {
                if (cirrusvga_drawGraphic_lastmodex == 0) {
                    st8(cirrusvga + CirrusVGAState.sr + 0x07, ldu8(cirrusvga + CirrusVGAState.sr + 0x07) | 0x01);
                }
            }
            cirrusvga_drawGraphic_lastmodex = ldu8(np2clvga + NP2CLVGA.modex);
        }
        if (bpp == 0) {
            leave(fp + 16);
            return 0;
        }
        // Palette mode > 85MHz (1280x1024)
        if ((ldu8(cirrusvga + CirrusVGAState.cirrus_hidden_dac_data) & 0xCF) == 0x4A) {
            bpp = 8;
            st32(width_p, ld32(width_p) * 2);
            st32(height_p, ld32(height_p) * 2);
        }
        // GA-98NB用 1280x1024
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            // XXX: Win3.1用 やっつけ修正
            if (ld32(width_p) == 640 && ld32(height_p) == 512 && bpp == 15) {
                bpp = 8;
                st32(width_p, ld32(width_p) * 2);
                st32(height_p, ld32(height_p) * 2);
            }
        }
        // WAB解像度設定
        realWidth = ld32(width_p);
        realHeight = ld32(height_p);
        // CRTC offset 設定
        scanW = ld32(width_p) * bpp / 8;
        scanpixW = ld32(width_p);
        if (bpp != 0 && line_offset != 0) {
            // 32bit color用やっつけ修正 for GA-98NB & WSN-A2F/A4F
            if (bpp == 32) {
                if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200 || (ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x100) {
                    line_offset <<= 1;
                }
            }
            scanW = line_offset;
        }
        // 色数判定
        // ビットフィールドでRGB565を指定
        // Windowsの16bitカラーは標準でRGB555なのでそのままbpp=16に変更
        r = bpp == 15 ? 1 : 0;
        if (bpp == 15) {
            bpp = 16;
        }
        // GA-98NB用
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            if (ldu8(Pccore.np2cfg + NP2CFG.ga98nb_bigscrn_ex) != 0 && (bpp == 8 || bpp == 16) && (ld32(width_p) == 1024 || ld32(width_p) == 1280) && scanW * 8 / bpp == 1600) {
                // 1600x1024 Big Screen Extension
                int addroffset = (ldu8(cirrusvga + CirrusVGAState.cr + 0x1d) >> 7 & 0x01) << 19 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x1b) >> 2 & 0x03) << 17 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x1b) >> 0 & 0x01) << 16 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x0c) >> 0 & 0xff) << 8 | (ldu8(cirrusvga + CirrusVGAState.cr + 0x0d) >> 0 & 0xff) << 0;
                addroffset *= 4;
                realWidth = 1600;
                realHeight = 1024;
                st32(width_p, 1600);
                st32(height_p, 1024);
                scanpixW = 1600;
                vram_ptr = ld32(cirrusvga + CirrusVGAState.vram_ptr) + ld32(Wab.np2wab + NP2WAB.vramoffs);
                cursot_ofs_x = addroffset * 8 / bpp % 1600;
                cursot_ofs_y = addroffset * 8 / bpp / 1600;
            }
        }
        // WAB解像度更新
        st32(Wab.np2wab + NP2WAB.realWidth, realWidth);
        st32(Wab.np2wab + NP2WAB.realHeight, realHeight);
        // 仮セット
        // 仮セット
        if (bpp <= 8) {
            if (ldu8(Wab.np2wab + NP2WAB.paletteChanged) != 0) {
                st8(Wab.np2wab + NP2WAB.paletteChanged, 0);
            }
            // 256モードなら素直に転送して良し
            if (scanpixW * bpp / 8 == scanW) {
                if (scanshift != 0) {
                }
            }
        } else {
            st8(Wab.np2wab + NP2WAB.paletteChanged, 0);
            // パレットではないので更新不要
            if (scanpixW * bpp / 8 == scanW) {
                if (scanshift != 0) {
                }
            }
        }
        cirrusvga_render(vram_ptr, ld32(width_p), ld32(height_p), bpp, r, scanW);
        // CL-GD544x Video Window
        if ((ldu8(cirrusvga + CirrusVGAState.cr + 0x3e) & 0x01) != 0) {
            // Check Video Window Master Enable bit
            int bitfleld = 0;
            int vidwnd_format = ldu8(cirrusvga + CirrusVGAState.cr + 0x3e) >> 1 & 0x7;
            int vidwnd_bpp = vidwnd_format == 0 || vidwnd_format == 4 || vidwnd_format == 5 ? 16 : 8;
            int vidwnd_horizontalZoom = ldu8(cirrusvga + CirrusVGAState.cr + 0x31);
            int vidwnd_verticalZoom = ldu8(cirrusvga + CirrusVGAState.cr + 0x32);
            int vidwnd_region1Adj = ldu8(cirrusvga + CirrusVGAState.cr + 0x5d) >> 0 & 0x3;
            int vidwnd_region2Adj = ldu8(cirrusvga + CirrusVGAState.cr + 0x5d) >> 4 & 0x3;
            int vidwnd_region1Size = (ldu8(cirrusvga + CirrusVGAState.cr + 0x36) >> 0 & 0x03) << 8 | ldu8(cirrusvga + CirrusVGAState.cr + 0x33);
            int vidwnd_region2Size = (ldu8(cirrusvga + CirrusVGAState.cr + 0x36) >> 2 & 0x03) << 8 | ldu8(cirrusvga + CirrusVGAState.cr + 0x34);
            int vidwnd_region2SDSize = (ldu8(cirrusvga + CirrusVGAState.cr + 0x36) >> 4 & 0x03) << 8 | ldu8(cirrusvga + CirrusVGAState.cr + 0x35);
            int vidwnd_verticalStart = (ldu8(cirrusvga + CirrusVGAState.cr + 0x39) >> 0 & 0x03) << 8 | ldu8(cirrusvga + CirrusVGAState.cr + 0x37);
            int vidwnd_verticalEnd = (ldu8(cirrusvga + CirrusVGAState.cr + 0x39) >> 2 & 0x03) << 8 | ldu8(cirrusvga + CirrusVGAState.cr + 0x38);
            int vidwnd_startAddress = (ldu8(cirrusvga + CirrusVGAState.cr + 0x3c) & 0x0f) << 18 | ldu8(cirrusvga + CirrusVGAState.cr + 0x3b) << 10 | ldu8(cirrusvga + CirrusVGAState.cr + 0x3a) << 2;
            int vidwnd_bufAddressOffset = (ldu8(cirrusvga + CirrusVGAState.cr + 0x3c) >> 5 & 0x01) << 11 | ldu8(cirrusvga + CirrusVGAState.cr + 0x3d) << 3;
            int vidwnd_srcwidth = vidwnd_region2SDSize * vidwnd_bpp / 8;
            int vidwnd_srcheight = vidwnd_verticalEnd - vidwnd_verticalStart;
            int vidwnd_srcpitch = vidwnd_bufAddressOffset;
            int vidwnd_dstwidth = vidwnd_srcwidth;
            // vidwnd_region2Size * bpp/8;
            int vidwnd_dstheight = vidwnd_verticalEnd - vidwnd_verticalStart;
            int vidwnd_dstX = vidwnd_region1Size * 32 / bpp + vidwnd_region1Adj * 8 / bpp;
            int vidwnd_dstY = vidwnd_verticalStart;
            int vidwnd_yuv = 0;
            if (vidwnd_horizontalZoom > 0) {
                vidwnd_dstwidth = vidwnd_srcwidth * 256 / vidwnd_horizontalZoom;
            }
            if (vidwnd_verticalZoom > 0) {
                vidwnd_srcheight = vidwnd_dstheight * vidwnd_verticalZoom / 256;
            }
            // YUV 4:2:2 UYVY
            // RGB555
            //  XXX: RGB555になってない？？？
            // ga_bmpInfo->bmiHeader.biCompression = BI_RGB;
            // break;
            // RGB565
            // ビットフィールドでRGB565を指定
            // DEBUG
            if (vidwnd_srcwidth > 0 && vidwnd_srcheight > 0 && vidwnd_dstheight > 0) {
                cirrusvga_render_window(vram_ptr + vidwnd_startAddress, vidwnd_srcwidth, vidwnd_srcheight, vidwnd_srcpitch, vidwnd_format, vidwnd_dstX, vidwnd_dstY, vidwnd_dstwidth, vidwnd_dstheight, ld32(width_p), ld32(height_p));
            }
        }
        if ((ldu8(cirrusvga + CirrusVGAState.sr + 0x12) & 0x01) != 0) {
            int hwcur_x = ld32(cirrusvga + CirrusVGAState.hw_cursor_x) + cursot_ofs_x;
            int hwcur_y = ld32(cirrusvga + CirrusVGAState.hw_cursor_y) + cursot_ofs_y;
            // GA-98NB用 カーソル位置調整
            if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
                if (ld32(width_p) == 320 && ld32(height_p) == 240) {
                    hwcur_y /= 2;
                }
            }
            if (ldu8(Pccore.np2cfg + NP2CFG.gd5430fakecur) != 0) {
                // ハードウェアカーソルが上手く表示できない場合用
                int fcx = 0;
                int fcy = 0;
                for (fcy = 0; fcy < 32; fcy++) {
                    for (fcx = 0; fcx < 16; fcx++) {
                        int col = ldu8(FakeMouseCursorData + (fcy * 16 + fcx));
                        if (col != 0 && hwcur_x + fcx >= 0 && hwcur_x + fcx < ld32(width_p) && hwcur_y + fcy >= 0 && hwcur_y + fcy < ld32(height_p)) {
                            st32(ld32(Wab.np2wabwnd + NP2WABWND.pBuffer) + ((hwcur_y + fcy) * ld32(width_p) + hwcur_x + fcx) * 4, col == 1 ? 0 : 0xffffff);
                        }
                    }
                }
            } else {
                // HPALETTE oldCurPalette;
                int cursize = 32;
                int x = 0;
                int y = 0;
                int x1 = 0;
                int x2 = 0;
                int h = 0;
                int w = 0;
                // unsigned int basecolor;
                int color0 = 0;
                int color1 = 0;
                int d1 = ld32(cirrusvga + CirrusVGAState.vram_ptr);
                int palette = 0;
                int src = 0;
                int base = 0;
                int dst = 0;
                int content = 0;
                int colortmp = 0;
                int plane0 = 0;
                int plane1 = 0;
                int b0 = 0;
                int b1 = 0;
                int poffset = 0;
                if ((ldu8(cirrusvga + CirrusVGAState.sr + 0x12) & 0x04) != 0) {
                    cursize = 64;
                }
                cirrusvga_render_cursor(hwcur_x, hwcur_y, cursize, ld32(width_p), ld32(height_p));
            }
        }
        // 前回の解像度を保存
        // 前回の解像度を保存
        leave(fp + 16);
        return 1;
    }

    /**
     *  PC-9821 support
     */
    public static void cirrusvga_ofa2(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        cirrusvga_regindexA2 = dat;
    }

    public static int cirrusvga_ifa2(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        return cirrusvga_regindexA2;
    }

    public static void cirrusvga_ofa3(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        switch (cirrusvga_regindexA2) {
        case 0x00:
            break;
        case 0x01:
            switch (dat) {
            case 0x10:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0x0b0000);
                break;
            case 0x80:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf20000);
                break;
            case 0xA0:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf00000);
                break;
            case 0xC0:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf40000);
                break;
            case 0xE0:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf60000);
                break;
            }
            break;
        case 0x02:
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                    if (dat != 0x00 && dat != 0xff) {
                        st32(np2clvga + NP2CLVGA.VRAMWindowAddr, dat << 24);
                    }
                }
            }
            break;
        case 0x03:
            if ((ld32(Wab.np2wab + NP2WAB.relaystateint) != 0 ? 1 : 0) != ((dat & 0x2) != 0 ? 1 : 0)) {
                st32(Wab.np2wab + NP2WAB.relaystateint, dat & 0x2);
                Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
            }
            st8(np2clvga + NP2CLVGA.mmioenable, dat & 0x1);
            break;
        }
        pc98_cirrus_vga_update_memp_map();
    }

    public static int cirrusvga_ifa3(int port) {
        int ret = 0xff;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        switch (cirrusvga_regindexA2) {
        case 0x00:
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                ret = 0xff;
            } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
                ret = ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xff;
            } else {
                ret = 0xff;
            }
            break;
        case 0x01:
            switch (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2)) {
            case 0x0b0000:
                ret = 0x10;
                break;
            case 0xf00000:
                ret = 0xA0;
                break;
            case 0xf20000:
                ret = 0x80;
                break;
            case 0xf40000:
                ret = 0xC0;
                break;
            case 0xf60000:
                ret = 0xE0;
                break;
            }
            // }else{
            // ret = 0xff;
            // }
            break;
        case 0x02:
            if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                ret = ld32(np2clvga + NP2CLVGA.VRAMWindowAddr) >>> 24 & 0xff;
            } else {
                ret = 0xff;
            }
            break;
        case 0x03:
            ret = ((ld32(Wab.np2wab + NP2WAB.relaystateint) & 0x2) != 0 ? 0x2 : 0x0) | ldu8(np2clvga + NP2CLVGA.mmioenable);
            break;
        case 0x04:
            if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf00000) {
                ret = 0x00;
            } else if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf20000) {
                ret = 0x01;
            } else if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf40000) {
                ret = 0x02;
            } else if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf60000) {
                ret = 0x03;
            } else {
                ret = 0x00;
            }
            break;
        }
        return ret;
    }

    public static void cirrusvga_ofaa(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        cirrusvga_regindex = dat;
    }

    public static int cirrusvga_ifaa(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        return cirrusvga_regindex;
    }

    public static void cirrusvga_ofab(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        switch (cirrusvga_regindex) {
        case 0x00:
            break;
        case 0x01:
            switch (dat) {
            case 0x10:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0x0b0000);
                break;
            case 0x80:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf20000);
                break;
            case 0xA0:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf00000);
                break;
            case 0xC0:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf40000);
                break;
            case 0xE0:
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf60000);
                break;
            }
            break;
        case 0x02:
            if (dat != 0x00 && dat != 0xff) {
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr, dat << 24);
            }
            // cirrusvga->vram_offset = np2clvga.VRAMWindowAddr;
            break;
        case 0x03:
            if ((ld32(Wab.np2wab + NP2WAB.relaystateint) != 0 ? 1 : 0) != ((dat & 0x2) != 0 ? 1 : 0)) {
                st32(Wab.np2wab + NP2WAB.relaystateint, dat & 0x2);
                st32(Wab.np2wab + NP2WAB.relaystateext, dat & 0x2);
                // （￣∀￣;）
                Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
            }
            st8(np2clvga + NP2CLVGA.mmioenable, dat & 0x1);
            break;
        }
        pc98_cirrus_vga_update_memp_map();
    }

    public static int cirrusvga_ifab(int port) {
        int ret = 0xff;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        switch (cirrusvga_regindex) {
        case 0x00:
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                ret = 0xff;
            } else if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                ret = ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xff;
            } else {
                ret = 0xff;
            }
            break;
        case 0x01:
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                ret = 0x80;
            } else {
                if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                    switch (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2)) {
                    case 0x0b0000:
                        ret = 0x10;
                        break;
                    case 0xf20000:
                        ret = 0x80;
                        break;
                    case 0xf00000:
                        ret = 0xA0;
                        break;
                    case 0xf40000:
                        ret = 0xC0;
                        break;
                    case 0xf60000:
                        ret = 0xE0;
                        break;
                    }
                } else {
                    ret = 0xff;
                }
            }
            break;
        case 0x02:
            if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
                ret = ld32(np2clvga + NP2CLVGA.VRAMWindowAddr) >>> 24 & 0xff;
            } else {
                ret = 0xff;
            }
            break;
        case 0x03:
            ret = (ldu8(Wab.np2wab + NP2WAB.relay) != 0 ? 0x2 : 0x0) | ldu8(np2clvga + NP2CLVGA.mmioenable);
            break;
        case 0x04:
            if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf00000) {
                ret = 0x00;
            } else if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf20000) {
                ret = 0x01;
            } else if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf40000) {
                ret = 0x02;
            } else if (ld32(np2clvga + NP2CLVGA.VRAMWindowAddr2) == 0xf60000) {
                ret = 0x03;
            } else {
                ret = 0x00;
            }
            break;
        }
        return ret;
    }

    public static void cirrusvga_off82(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        cirrusvga_videoenable = dat & 0x1;
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            st32(Wab.np2wab + NP2WAB.relaystateint, cirrusvga_videoenable != 0 ? 0x2 : 0x0);
            Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
        }
    }

    public static int cirrusvga_iff82(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x5B);
            pc98_cirrus_vga_setvramsize();
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
        return cirrusvga_videoenable & 0xff;
    }

    public static void cirrusvga_o0904(int port, int dat) {
        cirrusvga_reg0904 = dat;
    }

    public static int cirrusvga_i0904(int port) {
        return cirrusvga_reg0904 & 0xff;
    }

    /**
     * WAB, WSN用
     */
    public static void cirrusvga_setAutoWABID() {
        switch (ld32(np2clvga + NP2CLVGA.defgd54xxtype)) {
        case 0xFFF7:
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x200);
            if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
            st32(cirrusvga_wab_59e1, 0x06);
            // d.c.
            st32(cirrusvga_wab_51e1, 0xC2);
            // d.c.
            st32(cirrusvga_wab_5be1, 0xf7);
            // d.c.
            st32(cirrusvga_wab_40e1, 0xC2);
            // bit1=0:DRAM REFRESH MODE?? とりあえず初期値はC2hじゃないとWin95ドライバはボードを認識しない
            st32(cirrusvga_wab_42e1, 0x18);
            // 存在しない
            st32(cirrusvga_wab_46e8, 0x18);
            break;
        case 0xFFF8:
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x201);
            if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
            st32(cirrusvga_wab_59e1, 0x06);
            // d.c.
            st32(cirrusvga_wab_51e1, 0xC2);
            // d.c.
            st32(cirrusvga_wab_5be1, 0xf7);
            // d.c.
            st32(cirrusvga_wab_40e1, 0xC2);
            // bit1=0:DRAM REFRESH MODE?? とりあえず初期値はC2hじゃないとWin95ドライバはボードを認識しない
            st32(cirrusvga_wab_42e1, 0x18);
            // 存在しない
            st32(cirrusvga_wab_46e8, 0x18);
            break;
        case 0xFFF9:
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x202);
            if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
            st32(cirrusvga_wab_59e1, 0x06);
            // d.c.
            st32(cirrusvga_wab_51e1, 0xC2);
            // d.c.
            st32(cirrusvga_wab_5be1, 0xf7);
            // d.c.
            st32(cirrusvga_wab_40e1, 0xC2);
            // bit1=0:DRAM REFRESH MODE?? とりあえず初期値はC2hじゃないとWin95ドライバはボードを認識しない
            st32(cirrusvga_wab_42e1, 0x18);
            // 存在しない
            st32(cirrusvga_wab_46e8, 0x18);
            break;
        case 0xFFFD:
        case 0xFFFA:
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x100);
            break;
        case 0xFFFF:
        case 0xFFFB:
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x102);
            break;
        default:
            st32(np2clvga + NP2CLVGA.gd54xxtype, 0x101);
            break;
        }
        pc98_cirrus_setWABreg();
        pc98_cirrus_vga_setvramsize();
        pc98_cirrus_vga_initVRAMWindowAddr();
        cirrusvga_updated = 1;
    }

    public static int cirrusvga_i59e1(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        return ld32(cirrusvga_wab_59e1) & 0xff;
    }

    public static int cirrusvga_i51e1(int port) {
        int ret = ld32(cirrusvga_wab_51e1) & 0xff;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        // if(np2clvga.gd54xxtype == CIRRUS_98ID_WSN){
        // ret = 0xC2;
        // }
        if (port == 0x51e1) {
            return 0xff;
        } else {
            return ret;
        }
    }

    public static void cirrusvga_o51e1(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        st32(cirrusvga_wab_51e1, dat);
    }

    public static int cirrusvga_i5be1(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        // return 0xf7; // XXX: 0x08 is VRAM 4M flag?
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            st32(cirrusvga_wab_5be1, ld32(cirrusvga_wab_5be1) | 0x08);
        }
        return ld32(cirrusvga_wab_5be1) & 0xff;
    }

    /**
     * static void IOOUTCALL cirrusvga_o5be3(UINT port, REG8 dat) {
     * if((np2clvga.gd54xxtype & CIRRUS_98ID_AUTOMSK) == CIRRUS_98ID_AUTOMSK){
     * cirrusvga_setAutoWABID();
     * }
     * (void)port;
     * (void)dat;
     * }
     */
    public static int cirrusvga_i40e1(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        // cirrusvga_wab_40e1--;
        // TRACEOUT(("CIRRUS VGA: out %04X d=%02X", port, cirrusvga_wab_40e1));
        return ld32(cirrusvga_wab_40e1) & 0xff;
    }

    public static void cirrusvga_o40e1(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || (ld32(np2clvga + NP2CLVGA.defgd54xxtype) & 0xFFF0) == 0xFFF0 && (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x5B || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0)) {
            // 強制変更を許す
            cirrusvga_setAutoWABID();
        }
        st32(cirrusvga_wab_40e1, dat);
        st32(Wab.np2wab + NP2WAB.relaystateint, ld32(Wab.np2wab + NP2WAB.relaystateint) & ~0x1 | ld32(cirrusvga_wab_40e1) & 0x1);
        Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
        // リレーはORで･･･（暫定やっつけ修正）
    }

    public static int cirrusvga_i42e1(int port) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        return ld32(cirrusvga_wab_42e1) & 0xff;
    }

    public static void cirrusvga_o42e1(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        st32(cirrusvga_wab_42e1, dat);
        cirrus_update_memory_access(cirrusvga);
    }

    public static int cirrusvga_i46e8(int port) {
        int ret = ld32(cirrusvga_wab_46e8) & 0xff;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        // np2wab.relaystateint = (np2wab.relaystateint & ~0x1) | (cirrusvga_wab_40e1 & 0x1);
        // np2wab_setRelayState(np2wab.relaystateint|np2wab.relaystateext); // リレーはORで･･･（暫定やっつけ修正）
        return ret;
    }

    public static void cirrusvga_o46e8(int port, int dat) {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            cirrusvga_setAutoWABID();
        }
        st32(cirrusvga_wab_46e8, dat);
        pc98_cirrus_vga_update_memp_map();
    }

    /**
     * int cirrusvga_wab_52E2 = 0x18;
     * static REG8 IOINPCALL cirrusvga_i52E2(UINT port) {
     * REG8 ret = cirrusvga_wab_52E2;
     * return ret;
     * }
     * static void IOOUTCALL cirrusvga_o52E2(UINT port, REG8 dat) {
     * cirrusvga_wab_52E2 = dat;
     * (void)port;
     * (void)dat;
     * }
     * int cirrusvga_wab_56E2 = 0x80;
     * static REG8 IOINPCALL cirrusvga_i56E2(UINT port) {
     * REG8 ret = cirrusvga_wab_56E2;
     * return ret;
     * }
     * static void IOOUTCALL cirrusvga_o56E2(UINT port, REG8 dat) {
     * cirrusvga_wab_56E2 = dat;
     * (void)port;
     * (void)dat;
     * }
     * int cirrusvga_wab_59E2 = 0x18;
     * static REG8 IOINPCALL cirrusvga_i59E2(UINT port) {
     * REG8 ret = cirrusvga_wab_59E2;
     * return ret;
     * }
     * static void IOOUTCALL cirrusvga_o59E2(UINT port, REG8 dat) {
     * cirrusvga_wab_59E2 = dat;
     * (void)port;
     * (void)dat;
     * }
     * int cirrusvga_wab_5BE2 = 0x18;
     * static REG8 IOINPCALL cirrusvga_i5BE2(UINT port) {
     * REG8 ret = cirrusvga_wab_5BE2;
     * return ret;
     * }
     * static void IOOUTCALL cirrusvga_o5BE2(UINT port, REG8 dat) {
     * cirrusvga_wab_5BE2 = dat;
     * (void)port;
     * (void)dat;
     * }
     */
    public static void vga_dumb_update_retrace_info(int s) {
    }

    /**
     * MMIOウィンドウを設定する
     */
    public static void pc98_cirrus_setMMIOWindowAddr() {
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            st32(cirrus_mmio_read, fp_cirrus_mmio_readb_wab);
            st32(cirrus_mmio_read + 4, fp_cirrus_mmio_readw_wab);
            st32(cirrus_mmio_read + 8, fp_cirrus_mmio_readl_wab);
            st32(cirrus_mmio_write, fp_cirrus_mmio_writeb_wab);
            st32(cirrus_mmio_write + 4, fp_cirrus_mmio_writew_wab);
            st32(cirrus_mmio_write + 8, fp_cirrus_mmio_writel_wab);
        } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            st32(cirrus_mmio_read, fp_cirrus_mmio_readb_wab);
            st32(cirrus_mmio_read + 4, fp_cirrus_mmio_readw_wab);
            st32(cirrus_mmio_read + 8, fp_cirrus_mmio_readl_wab);
            st32(cirrus_mmio_write, fp_cirrus_mmio_writeb_wab);
            st32(cirrus_mmio_write + 4, fp_cirrus_mmio_writew_wab);
            st32(cirrus_mmio_write + 8, fp_cirrus_mmio_writel_wab);
        } else {
            st32(cirrus_mmio_read, fp_cirrus_mmio_readb);
            st32(cirrus_mmio_read + 4, fp_cirrus_mmio_readw);
            st32(cirrus_mmio_read + 8, fp_cirrus_mmio_readl);
            st32(cirrus_mmio_write, fp_cirrus_mmio_writeb);
            st32(cirrus_mmio_write + 4, fp_cirrus_mmio_writew);
            st32(cirrus_mmio_write + 8, fp_cirrus_mmio_writel);
        }
    }

    public static void pc98_cirrus_vga_updatePCIaddr() {
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x100 || (ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            pc98_cirrus_setMMIOWindowAddr();
            pc98_cirrus_vga_update_memp_map();
            return;
        }
        if ((ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.baseaddrregs) & 0xfffffff0) != ~ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs)) {
            st32(np2clvga + NP2CLVGA.pciLFB_Addr, ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.baseaddrregs) & 0xfffffff0);
            st32(np2clvga + NP2CLVGA.pciLFB_Mask, ~ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs));
            st32(cirrusvga + CirrusVGAState.map_addr, st32(cirrusvga + CirrusVGAState.map_end, 0));
            st32(cirrusvga + CirrusVGAState.lfb_addr, ld32(np2clvga + NP2CLVGA.pciLFB_Addr) & ~((1 << 12) - 1));
            st32(cirrusvga + CirrusVGAState.lfb_end, ld32(np2clvga + NP2CLVGA.pciLFB_Addr) + ld32(cirrusvga + CirrusVGAState.real_vram_size) + (1 << 12) - 1 & ~((1 << 12) - 1));
            // account for overflow
            if (Integer.compareUnsigned(ld32(cirrusvga + CirrusVGAState.lfb_end), ld32(np2clvga + NP2CLVGA.pciLFB_Addr) + ld32(cirrusvga + CirrusVGAState.real_vram_size)) < 0) {
                st32(cirrusvga + CirrusVGAState.lfb_end, ld32(np2clvga + NP2CLVGA.pciLFB_Addr) + ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
        } else {
            st32(np2clvga + NP2CLVGA.pciLFB_Addr, 0);
        }
        if ((ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.baseaddrregs + 4) & 0xfffffff0) != ~ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 4)) {
            st32(np2clvga + NP2CLVGA.pciMMIO_Addr, ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.baseaddrregs + 4) & 0xfffffff0);
            st32(np2clvga + NP2CLVGA.pciMMIO_Mask, ~ld32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 4));
        } else {
            st32(np2clvga + NP2CLVGA.pciMMIO_Addr, 0);
        }
        pc98_cirrus_setMMIOWindowAddr();
        cirrus_update_memory_access(cirrusvga);
        pc98_cirrus_vga_update_memp_map();
    }

    /**
     * VRAMウィンドウアドレスをデフォルト値に設定する
     */
    public static void pc98_cirrus_vga_initVRAMWindowAddr() {
        st32(np2clvga + NP2CLVGA.pciLFB_Addr, 0);
        st32(np2clvga + NP2CLVGA.pciLFB_Mask, 0);
        st32(np2clvga + NP2CLVGA.pciMMIO_Addr, 0);
        st32(np2clvga + NP2CLVGA.pciMMIO_Mask, 0);
        st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 0);
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x50) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf00000);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf00000);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
            st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 1);
            pc98_cirrus_vga_updatePCIaddr();
        } else if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xf60000);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xE0000);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0xF00000);
            st32(np2clvga + NP2CLVGA.pciMMIO_Addr, 0xf10000);
            st32(np2clvga + NP2CLVGA.pciMMIO_Mask, ~(0x10000 - 1));
        } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xE0000);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0xF00000);
            st32(np2clvga + NP2CLVGA.pciMMIO_Addr, 0xf10000);
            st32(np2clvga + NP2CLVGA.pciMMIO_Mask, ~(0x10000 - 1));
        } else {
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0);
            st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFA || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9) {
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 1);
                pc98_cirrus_vga_updatePCIaddr();
            }
        }
        pc98_cirrus_setMMIOWindowAddr();
        cirrus_update_memory_access(cirrusvga);
    }

    /**
     * ボード種類からVRAMサイズを決定する
     */
    public static void pc98_cirrus_vga_setvramsize() {
        // PCIメモリ割り当て解除
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 4096 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 1024 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x50) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 1024 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 2048 * 1024);
        } else if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 4096 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 1024 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 2048 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 4096 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x200) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 1024 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x201) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 2048 * 1024);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x202) {
            st32(cirrusvga + CirrusVGAState.real_vram_size, 4096 * 1024);
        } else {
            st32(cirrusvga + CirrusVGAState.real_vram_size, ld32(cirrusvga + CirrusVGAState.device_id) == 0x2E << 2 ? 4096 * 1024 : 4096 * 1024);
        }
        st32(cirrusvga + CirrusVGAState.vram_ptr, vramptr);
        st32(cirrusvga + CirrusVGAState.vram_offset, 0);
        st32(cirrusvga + CirrusVGAState.vram_size, ld32(cirrusvga + CirrusVGAState.real_vram_size));
        // XXX: s->vram_size must be a power of two
        st32(cirrusvga + CirrusVGAState.cirrus_addr_mask, ld32(cirrusvga + CirrusVGAState.real_vram_size) - 1);
        st32(cirrusvga + CirrusVGAState.linear_mmio_mask, ld32(cirrusvga + CirrusVGAState.real_vram_size) - 256);
    }

    public static void pc98_cirrus_vga_setVRAMWindowAddr3(int addr) {
        st8(cirrusvga + CirrusVGAState.sr + 0x07, ldu8(cirrusvga + CirrusVGAState.sr + 0x07) & 0x0f | addr >>> 16 & 0xf0);
        cirrus_update_memory_access(cirrusvga);
        pc98_cirrus_vga_update_memp_map();
    }

    public static void pc98_cirrus_reset(int s, int device_id, int is_pci) {
        // np2clvga.VRAMWindowAddr = (0x0F<<24);
        // np2clvga.VRAMWindowAddr2 = (0xf20000);
        st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0);
        st32(np2clvga + NP2CLVGA.VRAMWindowAddr3, 0);
        s_cirrus_memp_map_count = 0;
        pc98_cirrus_vga_initVRAMWindowAddr();
        st32(s + CirrusVGAState.cirrus_rop, fp_cirrus_bitblt_rop_nop);
        st32(Wab.np2wab + NP2WAB.relaystateext, 0);
        Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
        // 設定変更対策
        st8(np2clvga + NP2CLVGA.mmioenable, 0);
        st8(Wab.np2wab + NP2WAB.paletteChanged, 1);
    }

    public static void pcidev_cirrus_cfgreg_w(int devNumber, int funcNumber, int cfgregOffset, int sizeinbytes, int value) {
        if (0x10 <= cfgregOffset && cfgregOffset < 0x28) {
            pc98_cirrus_vga_initVRAMWindowAddr();
        }
    }

    public static void pc98_cirrus_init_common(int s, int device_id, int is_pci) {
        int i = 0;
        for (i = 0; i < 256; i++) {
            st8(rop_to_index + i, 2);
        }
        // nop rop
        st8(rop_to_index, 0);
        st8(rop_to_index + 0x05, 1);
        st8(rop_to_index + 0x06, 2);
        st8(rop_to_index + 0x09, 3);
        st8(rop_to_index + 0x0b, 4);
        st8(rop_to_index + 0x0d, 5);
        st8(rop_to_index + 0x0e, 6);
        st8(rop_to_index + 0x50, 7);
        st8(rop_to_index + 0x59, 8);
        st8(rop_to_index + 0x6d, 9);
        st8(rop_to_index + 0x90, 10);
        st8(rop_to_index + 0x95, 11);
        st8(rop_to_index + 0xad, 12);
        st8(rop_to_index + 0xd0, 13);
        st8(rop_to_index + 0xd6, 14);
        st8(rop_to_index + 0xda, 15);
        st32(s + CirrusVGAState.device_id, device_id);
        st32(s + CirrusVGAState.bustype, 0x38);
        st32(cirrusvga_wab_46e8, 0x18);
        // デフォルトで有効
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            // ONBOARD
            if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 && (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFA || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9)) {
                // Cirrus CL-GD5446 PCI
                Libc.memset(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF, 0, _PCIDEVICE.SIZEOF);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 1);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.skipirqtbl, 1);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, fp_pcidev_cirrus_cfgreg_w);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.vendorID, 0x1013);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.deviceID, 0x2E << 2);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.command, 0x0003);
                // 0x0006;//;0x0003;
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.status, 0x0000);
                // 0x0000;//0x0280;
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.revisionID, 0x00);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode, 0x00);
                // レジスタレベルプログラミングインタフェース
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 1, 0x00);
                // サブクラスコード
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 2, 0x03);
                // ベースクラスコード
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.cachelinesize, 0);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.latencytimer, 0x00);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.headertype, 0);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.BIST, 0x00);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.subsysID, 0x0000);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.subsysventorID, 0x0000);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin, 0xff);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline, 0x00);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.baseaddrregs, 0xF0000000);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.baseaddrregs + 4, 0xF2000000);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs, 0x02000000 - 1);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 4, 0x1000 - 1);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 8, 0xffffffff);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 12, 0xffffffff);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 16, 0xffffffff);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 20, 0xffffffff);
                st32(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.expROMbaseaddr, 0xffffffff);
                pc98_cirrus_vga_initVRAMWindowAddr();
                st32(s + CirrusVGAState.bustype, 0x20);
                // ROM領域設定
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.vendorID, 0xffff);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.deviceID, 0xffff);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.status, 0xffff);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.command, 0xffdd);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.revisionID, 0xff);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.classcode, 0xff);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.classcode + 1, 0xff);
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.classcode + 2, 0xff);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.subsysID, 0xffff);
                st16(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.subsysventorID, 0xffff);
                for (i = 0; i < 16; i++) {
                    Iocore.iocore_attachout(0x3c0 + i, fp_vga_ioport_write_wrap);
                    Iocore.iocore_attachinp(0x3c0 + i, fp_vga_ioport_read_wrap);
                }
                Iocore.iocore_attachout(0x3b4, fp_vga_ioport_write_wrap);
                Iocore.iocore_attachinp(0x3b4, fp_vga_ioport_read_wrap);
                Iocore.iocore_attachout(0x3b5, fp_vga_ioport_write_wrap);
                Iocore.iocore_attachinp(0x3b5, fp_vga_ioport_read_wrap);
                Iocore.iocore_attachout(0x3ba, fp_vga_ioport_write_wrap);
                Iocore.iocore_attachinp(0x3ba, fp_vga_ioport_read_wrap);
                Iocore.iocore_attachout(0x3d4, fp_vga_ioport_write_wrap);
                Iocore.iocore_attachinp(0x3d4, fp_vga_ioport_read_wrap);
                Iocore.iocore_attachout(0x3d5, fp_vga_ioport_write_wrap);
                Iocore.iocore_attachinp(0x3d5, fp_vga_ioport_read_wrap);
                Iocore.iocore_attachout(0x3da, fp_vga_ioport_write_wrap);
                Iocore.iocore_attachinp(0x3da, fp_vga_ioport_read_wrap);
                Pcidev.pcidev_updateRoutingTable();
            }
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                Iocore.iocore_attachout(0xfa2, fp_cirrusvga_ofa2);
                Iocore.iocore_attachinp(0xfa2, fp_cirrusvga_ifa2);
                Iocore.iocore_attachout(0xfa3, fp_cirrusvga_ofa3);
                Iocore.iocore_attachinp(0xfa3, fp_cirrusvga_ifa3);
                Iocore.iocore_attachout(0xfaa, fp_cirrusvga_ofaa);
                Iocore.iocore_attachinp(0xfaa, fp_cirrusvga_ifaa);
                Iocore.iocore_attachout(0xfab, fp_cirrusvga_ofab);
                Iocore.iocore_attachinp(0xfab, fp_cirrusvga_ifab);
                if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
                    Iocore.iocore_attachout(0x0902, fp_cirrusvga_off82);
                    Iocore.iocore_attachinp(0x0902, fp_cirrusvga_iff82);
                    // XXX: 102Access Control Register 0904h は無視
                    for (i = 0; i < 16; i++) {
                        Iocore.iocore_attachout(0xc50 + i, fp_vga_ioport_write_wrap);
                        // 0x3C0 to 0x3CF
                        Iocore.iocore_attachinp(0xc50 + i, fp_vga_ioport_read_wrap);
                    }
                    // この辺のマッピング本当にあってる？
                    Iocore.iocore_attachout(0xb54, fp_vga_ioport_write_wrap);
                    // 0x3B4
                    Iocore.iocore_attachinp(0xb54, fp_vga_ioport_read_wrap);
                    // 0x3B4
                    Iocore.iocore_attachout(0xb55, fp_vga_ioport_write_wrap);
                    // 0x3B5
                    Iocore.iocore_attachinp(0xb55, fp_vga_ioport_read_wrap);
                    // 0x3B5
                    Iocore.iocore_attachout(0xd54, fp_vga_ioport_write_wrap);
                    // 0x3D4
                    Iocore.iocore_attachinp(0xd54, fp_vga_ioport_read_wrap);
                    // 0x3D4
                    Iocore.iocore_attachout(0xd55, fp_vga_ioport_write_wrap);
                    // 0x3D5
                    Iocore.iocore_attachinp(0xd55, fp_vga_ioport_read_wrap);
                    // 0x3D5
                    Iocore.iocore_attachout(0xb5a, fp_vga_ioport_write_wrap);
                    // 0x3BA
                    Iocore.iocore_attachinp(0xb5a, fp_vga_ioport_read_wrap);
                    // 0x3BA
                    Iocore.iocore_attachout(0xd5a, fp_vga_ioport_write_wrap);
                    // 0x3DA
                    Iocore.iocore_attachinp(0xd5a, fp_vga_ioport_read_wrap);
                }
                if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0x60) {
                    Iocore.iocore_attachout(0xff82, fp_cirrusvga_off82);
                    Iocore.iocore_attachinp(0xff82, fp_cirrusvga_iff82);
                    // iocore_attachout(0x904, cirrusvga_o0904);
                    // iocore_attachinp(0x904, cirrusvga_i0904);
                    for (i = 0; i < 16; i++) {
                        Iocore.iocore_attachout(0xca0 + i, fp_vga_ioport_write_wrap);
                        // 0x3C0 to 0x3CF
                        Iocore.iocore_attachinp(0xca0 + i, fp_vga_ioport_read_wrap);
                    }
                    // この辺のマッピング本当にあってる？
                    Iocore.iocore_attachout(0xba4, fp_vga_ioport_write_wrap);
                    // 0x3B4
                    Iocore.iocore_attachinp(0xba4, fp_vga_ioport_read_wrap);
                    // 0x3B4
                    Iocore.iocore_attachout(0xba5, fp_vga_ioport_write_wrap);
                    // 0x3B5
                    Iocore.iocore_attachinp(0xba5, fp_vga_ioport_read_wrap);
                    // 0x3B5
                    Iocore.iocore_attachout(0xda4, fp_vga_ioport_write_wrap);
                    // 0x3D4
                    Iocore.iocore_attachinp(0xda4, fp_vga_ioport_read_wrap);
                    // 0x3D4
                    Iocore.iocore_attachout(0xda5, fp_vga_ioport_write_wrap);
                    // 0x3D5
                    Iocore.iocore_attachinp(0xda5, fp_vga_ioport_read_wrap);
                    // 0x3D5
                    Iocore.iocore_attachout(0xbaa, fp_vga_ioport_write_wrap);
                    // 0x3BA
                    Iocore.iocore_attachinp(0xbaa, fp_vga_ioport_read_wrap);
                    // 0x3BA
                    Iocore.iocore_attachout(0xdaa, fp_vga_ioport_write_wrap);
                    // 0x3DA
                    Iocore.iocore_attachinp(0xdaa, fp_vga_ioport_read_wrap);
                    // 0x3DA
                    if (ldu8(Pccore.np2cfg + NP2CFG.usemodex) != 0) {
                        for (i = 0; i < 16; i++) {
                            Iocore.iocore_attachout(0x3c0 + i, fp_vga_ioport_write_wrap);
                            Iocore.iocore_attachinp(0x3c0 + i, fp_vga_ioport_read_wrap);
                        }
                        Iocore.iocore_attachout(0x3b4, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3b4, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3b5, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3b5, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3ba, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3ba, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3d4, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3d4, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3d5, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3d5, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3da, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3da, fp_vga_ioport_read_wrap);
                    }
                }
            }
        }
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) > 0) {
            // WAB, WSN, GA-98NB
            for (i = 0; i < 0x1000; i += 0x100) {
                Iocore.iocore_attachout(0x40E0 + ld32(cirrusvga_melcowab_ofs) + i, fp_vga_ioport_write_wrap);
                // 0x3C0 to 0x3CF
                Iocore.iocore_attachinp(0x40E0 + ld32(cirrusvga_melcowab_ofs) + i, fp_vga_ioport_read_wrap);
            }
            // この辺のマッピング本当にあってる？
            // |
            // V
            // Odd Address:ボード制御，FM音源，PCM音源(Melco)
            // Even Address:CIRRUS (Melco,IO-Data)
            // モノクロは自信無し,WSN Win95ドライバは58e2h,59e2hをアクセスしてレジスタが
            // ffhになっている(カラーモードなので)ことを確認している
            // port <<= 8;
            // port &= 0x7f00; /* Mask 0111 1111 0000 0000 * /
            // port |= 0xE0;
            Iocore.iocore_attachout(0x58E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_write_wrap);
            // 0x3B4	これは使っている
            Iocore.iocore_attachinp(0x58E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_read_wrap);
            // 0x3B4	これは使っている
            Iocore.iocore_attachout(0x59E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_write_wrap);
            // 0x3B5	これは使っている
            Iocore.iocore_attachinp(0x59E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_read_wrap);
            // 0x3B5	これは使っている
            // iocore_attachout(0x3AE0 + cirrusvga_melcowab_ofs, vga_ioport_write_wrap);	// 0x3BA	使ってないからいいや
            // iocore_attachinp(0x3AE0 + cirrusvga_melcowab_ofs, vga_ioport_read_wrap);	// 0x3BA	使ってないからいいや
            Iocore.iocore_attachout(0x54E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_write_wrap);
            // 0x3D4
            Iocore.iocore_attachinp(0x54E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_read_wrap);
            // 0x3D4
            Iocore.iocore_attachout(0x55E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_write_wrap);
            // 0x3D5
            Iocore.iocore_attachinp(0x55E0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_read_wrap);
            // 0x3D5
            Iocore.iocore_attachout(0x5AE0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_write_wrap);
            // 0x3DA
            Iocore.iocore_attachinp(0x5AE0 + ld32(cirrusvga_melcowab_ofs), fp_vga_ioport_read_wrap);
            // 0x3DA
            // if(np2clvga.gd54xxtype == CIRRUS_98ID_WSN){
            // iocore_attachout(0x5BE3, cirrusvga_o5be3);
            // iocore_attachinp(0x5BE3, cirrusvga_i5be3);
            // }
            // iocore_attachout(0x51E1 + cirrusvga_melcowab_ofs, vga_ioport_write_wrap);	// 0x3BA
            // iocore_attachinp(0x51E1 + cirrusvga_melcowab_ofs, vga_ioport_read_wrap);		// 0x3BA
            // iocore_attachout(0x57E1 + cirrusvga_melcowab_ofs, vga_ioport_write_wrap);	// 0x3DA
            // iocore_attachinp(0x57E1 + cirrusvga_melcowab_ofs, vga_ioport_read_wrap);		// 0x3DA
            Iocore.iocore_attachout(0x40E1 + ld32(cirrusvga_melcowab_ofs), fp_cirrusvga_o40e1);
            Iocore.iocore_attachinp(0x40E1 + ld32(cirrusvga_melcowab_ofs), fp_cirrusvga_i40e1);
            Iocore.iocore_attachout(0x46E8, fp_cirrusvga_o46e8);
            Iocore.iocore_attachinp(0x46E8, fp_cirrusvga_i46e8);
            // WSN
            if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
                Iocore.iocore_attachout(0x51E1, fp_cirrusvga_o51e1);
                // CHECK IO 空振り用
                Iocore.iocore_attachinp(0x51E1, fp_cirrusvga_i51e1);
                Iocore.iocore_attachout(0x51E3, fp_cirrusvga_o51e1);
                // CHECK IO
                Iocore.iocore_attachinp(0x51E3, fp_cirrusvga_i51e1);
                // iocore_attachinp(0x59E0 + cirrusvga_melcowab_ofs, cirrusvga_i59e0);
                Iocore.iocore_attachinp(0x59E1 + ld32(cirrusvga_melcowab_ofs), fp_cirrusvga_i59e1);
                // これがないとドライバがNGを返す
                Iocore.iocore_attachinp(0x5BE1 + ld32(cirrusvga_melcowab_ofs), fp_cirrusvga_i5be1);
                Iocore.iocore_attachout(0x42E1 + ld32(cirrusvga_melcowab_ofs), fp_cirrusvga_o42e1);
                Iocore.iocore_attachinp(0x42E1 + ld32(cirrusvga_melcowab_ofs), fp_cirrusvga_i42e1);
            }
            if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) != 0xFFF0) {
                st32(np2clvga + NP2CLVGA.VRAMWindowAddr2, 0xE0000);
            }
            //  GA-98NB
            // if (np2clvga.gd54xxtype == CIRRUS_98ID_GA98NB) {
            // np2clvga.VRAMWindowAddr2 = 0xf00000;
            // }
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFE || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFF || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB) {
                st32(cirrusvga_wab_59e1, 0x06);
                // この値じゃないとWSN Win95ドライバがNGを返す
                st32(cirrusvga_wab_51e1, 0xC2);
                // WSN CHECK IO RETURN VALUE
                st32(cirrusvga_wab_5be1, 0xf7);
                // bit3:0=4M,1=2M ??????
                st32(cirrusvga_wab_40e1, 0x7b);
                st32(cirrusvga_wab_42e1, 0x00);
                st32(cirrusvga_wab_46e8, 0x18);
            } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9) {
                if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                    Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
                }
                st32(cirrusvga_wab_59e1, 0x06);
                // d.c.
                st32(cirrusvga_wab_51e1, 0xC2);
                // d.c.
                st32(cirrusvga_wab_5be1, 0xf7);
                // d.c.
                st32(cirrusvga_wab_40e1, 0xC2);
                // bit1=0:DRAM REFRESH MODE?? とりあえず初期値はC2hじゃないとWin95ドライバはボードを認識しない
                st32(cirrusvga_wab_42e1, 0x18);
                // 存在しない
                st32(cirrusvga_wab_46e8, 0x10);
                cirrusvga_updated = 1;
            }
        }
        pc98_cirrus_vga_setvramsize();
        st32(s + CirrusVGAState.get_bpp, fp_cirrus_get_bpp);
        st32(s + CirrusVGAState.get_offsets, fp_cirrus_get_offsets);
        st32(s + CirrusVGAState.get_resolution, fp_cirrus_get_resolution);
        st32(s + CirrusVGAState.cursor_invalidate, fp_cirrus_cursor_invalidate);
        st32(s + CirrusVGAState.cursor_draw_line, fp_cirrus_cursor_draw_line);
        st32(s + CirrusVGAState.update_retrace_info, fp_vga_dumb_update_retrace_info);
        st32(s + CirrusVGAState.retrace, fp_vga_dumb_retrace);
        Cirrus_vga_h.qemu_register_reset(fp_cirrus_reset, s);
        cirrus_reset(s);
        cirrus_update_memory_access(s);
        // register_savevm("cirrus_vga", 0, 2, cirrus_vga_save, cirrus_vga_load, s);// XXX:
        // if(np2clvga.gd54xxtype == CIRRUS_98ID_WAB || np2clvga.gd54xxtype == CIRRUS_98ID_WSN){
        // s->sr[0x06] = 0x12; // Unlock Cirrus extensions by default
        // }
        cirrusvga_updated = 1;
    }

    public static void pc98_cirrus_deinit_common(int s, int device_id, int is_pci) {
        int i = 0;
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            // ONBOARD
            if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 && (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFA || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9)) {
                // Cirrus CL-GD5446 PCI
                st8(Iocore.pcidev + _PCIDEV.devices + pcidev_cirrus_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 0);
                for (i = 0; i < 16; i++) {
                    Iocore.iocore_detachout(0x3c0 + i);
                    Iocore.iocore_detachinp(0x3c0 + i);
                }
                Iocore.iocore_detachout(0x3b4);
                Iocore.iocore_detachinp(0x3b4);
                Iocore.iocore_detachout(0x3ba);
                Iocore.iocore_detachinp(0x3ba);
                Iocore.iocore_detachout(0x3d4);
                Iocore.iocore_detachinp(0x3d4);
                Iocore.iocore_detachout(0x3da);
                Iocore.iocore_detachinp(0x3da);
            }
            if (ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                Iocore.iocore_detachout(0xfa2);
                Iocore.iocore_detachinp(0xfa2);
                Iocore.iocore_detachout(0xfa3);
                Iocore.iocore_detachinp(0xfa3);
                Iocore.iocore_detachout(0xfaa);
                Iocore.iocore_detachinp(0xfaa);
                Iocore.iocore_detachout(0xfab);
                Iocore.iocore_detachinp(0xfab);
                if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
                    Iocore.iocore_detachout(0x0902);
                    Iocore.iocore_detachinp(0x0902);
                    // XXX: 102Access Control Register 0904h は無視
                    for (i = 0; i < 16; i++) {
                        Iocore.iocore_detachout(0xc50 + i);
                        // 0x3C0 to 0x3CF
                        Iocore.iocore_detachinp(0xc50 + i);
                    }
                    // この辺のマッピング本当にあってる？
                    Iocore.iocore_detachout(0xb54);
                    // 0x3B4
                    Iocore.iocore_detachinp(0xb54);
                    // 0x3B4
                    Iocore.iocore_detachout(0xb55);
                    // 0x3B5
                    Iocore.iocore_detachinp(0xb55);
                    // 0x3B5
                    Iocore.iocore_detachout(0xd54);
                    // 0x3D4
                    Iocore.iocore_detachinp(0xd54);
                    // 0x3D4
                    Iocore.iocore_detachout(0xd55);
                    // 0x3D5
                    Iocore.iocore_detachinp(0xd55);
                    // 0x3D5
                    Iocore.iocore_detachout(0xb5a);
                    // 0x3BA
                    Iocore.iocore_detachinp(0xb5a);
                    // 0x3BA
                    Iocore.iocore_detachout(0xd5a);
                    // 0x3DA
                    Iocore.iocore_detachinp(0xd5a);
                }
                if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) != 0x60) {
                    Iocore.iocore_detachout(0xff82);
                    Iocore.iocore_detachinp(0xff82);
                    for (i = 0; i < 16; i++) {
                        Iocore.iocore_detachout(0xca0 + i);
                        // 0x3C0 to 0x3CF
                        Iocore.iocore_detachinp(0xca0 + i);
                    }
                    // この辺のマッピング本当にあってる？
                    Iocore.iocore_detachout(0xba4);
                    // 0x3B4
                    Iocore.iocore_detachinp(0xba4);
                    // 0x3B4
                    Iocore.iocore_detachout(0xba5);
                    // 0x3B5
                    Iocore.iocore_detachinp(0xba5);
                    // 0x3B5
                    Iocore.iocore_detachout(0xda4);
                    // 0x3D4
                    Iocore.iocore_detachinp(0xda4);
                    // 0x3D4
                    Iocore.iocore_detachout(0xda5);
                    // 0x3D5
                    Iocore.iocore_detachinp(0xda5);
                    // 0x3D5
                    Iocore.iocore_detachout(0xbaa);
                    // 0x3BA
                    Iocore.iocore_detachinp(0xbaa);
                    // 0x3BA
                    Iocore.iocore_detachout(0xdaa);
                    // 0x3DA
                    Iocore.iocore_detachinp(0xdaa);
                    // 0x3DA
                    if (ldu8(Pccore.np2cfg + NP2CFG.usemodex) != 0) {
                        for (i = 0; i < 16; i++) {
                            Iocore.iocore_attachout(0x3c0 + i, fp_vga_ioport_write_wrap);
                            Iocore.iocore_attachinp(0x3c0 + i, fp_vga_ioport_read_wrap);
                        }
                        Iocore.iocore_attachout(0x3b4, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3b4, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3b5, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3b5, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3ba, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3ba, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3d4, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3d4, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3d5, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3d5, fp_vga_ioport_read_wrap);
                        Iocore.iocore_attachout(0x3da, fp_vga_ioport_write_wrap);
                        Iocore.iocore_attachinp(0x3da, fp_vga_ioport_read_wrap);
                    }
                }
            }
        }
        if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xFFF0) == 0xFFF0 || Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) > 0) {
            // WAB, WSN, GA-98NB
            for (i = 0; i < 0x1000; i += 0x100) {
                Iocore.iocore_detachout(0x40E0 + ld32(cirrusvga_melcowab_ofs) + i);
                // 0x3C0 to 0x3CF
                Iocore.iocore_detachinp(0x40E0 + ld32(cirrusvga_melcowab_ofs) + i);
            }
            // この辺のマッピング本当にあってる？
            Iocore.iocore_detachout(0x58E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3B4
            Iocore.iocore_detachinp(0x58E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3B4
            Iocore.iocore_detachout(0x59E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3B5
            Iocore.iocore_detachinp(0x59E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3B5
            // iocore_detachout(0x3AE0 + cirrusvga_melcowab_ofs);	// 0x3BA
            // iocore_detachinp(0x3AE0 + cirrusvga_melcowab_ofs);		// 0x3BA
            Iocore.iocore_detachout(0x54E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3D4
            Iocore.iocore_detachinp(0x54E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3D4
            Iocore.iocore_detachout(0x55E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3D5
            Iocore.iocore_detachinp(0x55E0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3D5
            Iocore.iocore_detachout(0x5AE0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3DA
            Iocore.iocore_detachinp(0x5AE0 + ld32(cirrusvga_melcowab_ofs));
            // 0x3DA
            // iocore_detachout(0x51E1 + cirrusvga_melcowab_ofs);	// 0x3BA
            // iocore_detachinp(0x51E1 + cirrusvga_melcowab_ofs);		// 0x3BA
            // iocore_detachout(0x57E1 + cirrusvga_melcowab_ofs);	// 0x3DA
            // iocore_detachinp(0x57E1 + cirrusvga_melcowab_ofs);		// 0x3DA
            Iocore.iocore_detachout(0x40E1 + ld32(cirrusvga_melcowab_ofs));
            Iocore.iocore_detachinp(0x40E1 + ld32(cirrusvga_melcowab_ofs));
            Iocore.iocore_detachout(0x46E8);
            Iocore.iocore_detachinp(0x46E8);
            Iocore.iocore_detachout(0x51E1);
            Iocore.iocore_detachinp(0x51E1);
            Iocore.iocore_detachout(0x51E3);
            Iocore.iocore_detachinp(0x51E3);
            // iocore_detachinp(0x59E0 + cirrusvga_melcowab_ofs);
            Iocore.iocore_detachinp(0x59E1 + ld32(cirrusvga_melcowab_ofs));
            Iocore.iocore_detachinp(0x5BE1 + ld32(cirrusvga_melcowab_ofs));
            Iocore.iocore_detachinp(0x42E1 + ld32(cirrusvga_melcowab_ofs));
            Iocore.iocore_detachout(0x42E1 + ld32(cirrusvga_melcowab_ofs));
        }
    }

    public static void pc98_cirrus_vga_init() {
        // CirrusVGAState *s;
        // HBITMAP hbmp;
        // BOOL b;
        // 2倍取っておく
        // 2倍取っておく
        // 2倍取っておく
        vramptr = Libc.malloc(4096 * 1024 * 2);
        // 2倍取っておく
        st32(ds + DisplayState.surface, np2vga_ds_surface);
        st32(ds + DisplayState.listeners, np2vga_ds_listeners);
        st32(ds + DisplayState.mouse_set, fp_np2vga_ds_mouse_set);
        st32(ds + DisplayState.cursor_define, fp_np2vga_ds_cursor_define);
        st32(ds + DisplayState.next, 0);
        if (cirrusvga_opaque != 0) {
            Libc.free(cirrusvga_opaque);
            cirrusvga_opaque = cirrusvga = 0;
        }
        cirrusvga_opaque = cirrusvga = Libc.calloc(1, CirrusVGAState.SIZEOF);
    }

    public static void pc98_cirrus_vga_reset(int pConfig) {
        int s = 0;
        st8(np2clvga + NP2CLVGA.enabled, ldu8(Pccore.np2cfg + NP2CFG.usegd5430));
        if (ldu8(np2clvga + NP2CLVGA.enabled) == 0) {
            pc98_cirrus_vga_unregister_memp_map();
            return;
        }
        // 0==MMIO, 1==VRAM
        // 0==MMIO, 1==VRAM
        // 0==MMIO, 1==VRAM
        st8(np2clvga + NP2CLVGA.modex, 0);
        st32(np2clvga + NP2CLVGA.defgd54xxtype, ldu16(Pccore.np2cfg + NP2CFG.gd5430type));
        st32(np2clvga + NP2CLVGA.gd54xxtype, ldu16(Pccore.np2cfg + NP2CFG.gd5430type));
        // np2clvga.defgd54xxtype = CIRRUS_98ID_PCI;
        // np2clvga.gd54xxtype = CIRRUS_98ID_PCI;
        s = cirrusvga;
        // memset(s, 0, sizeof(CirrusVGAState));
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0x57) <= 0) {
            pc98_cirrus_reset(s, 0x26 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
            pc98_cirrus_reset(s, 0x26 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
            pc98_cirrus_reset(s, 0x2E << 2, 0);
        } else if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            pc98_cirrus_reset(s, 0x2A << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
            pc98_cirrus_reset(s, 0x24 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            pc98_cirrus_reset(s, 0x2A << 2, 0);
        } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            pc98_cirrus_reset(s, 0x2A << 2, 0);
        } else {
            pc98_cirrus_reset(s, 0x28 << 2, 0);
        }
        pc98_cirrus_vga_update_memp_map();
        cirrusvga_updated = 1;
    }

    public static void pc98_cirrus_vga_bind() {
        int s = 0;
        if (ldu8(np2clvga + NP2CLVGA.enabled) == 0) {
            return;
        }
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFE || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFF || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB) {
            st32(cirrusvga_melcowab_ofs, 0x2);
        } else {
            st32(cirrusvga_melcowab_ofs, ldu8(Pccore.np2cfg + NP2CFG.gd5430melofs));
        }
        s = cirrusvga;
        // memset(s, 0, sizeof(CirrusVGAState));
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0x57) <= 0) {
            pc98_cirrus_init_common(s, 0x26 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
            pc98_cirrus_init_common(s, 0x26 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
            pc98_cirrus_init_common(s, 0x2E << 2, 0);
        } else if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            pc98_cirrus_init_common(s, 0x28 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
            pc98_cirrus_init_common(s, 0x24 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            pc98_cirrus_init_common(s, 0x2A << 2, 0);
        } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            pc98_cirrus_init_common(s, 0x2A << 2, 0);
        } else {
            pc98_cirrus_init_common(s, 0x28 << 2, 0);
        }
        st32(s + CirrusVGAState.ds, graphic_console_init(ld32(s + CirrusVGAState.update), ld32(s + CirrusVGAState.invalidate), ld32(s + CirrusVGAState.screen_dump), ld32(s + CirrusVGAState.text_update), s));
        st32(Wab.np2wabwnd + NP2WABWND.drawframe, fp_cirrusvga_drawGraphic);
        pc98_cirrus_vga_update_memp_map();
    }

    public static void pc98_cirrus_vga_unbind() {
        int s = 0;
        pc98_cirrus_vga_unregister_memp_map();
        s = cirrusvga;
        if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0x57) <= 0) {
            pc98_cirrus_deinit_common(s, 0x26 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x60) {
            pc98_cirrus_deinit_common(s, 0x26 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
            pc98_cirrus_deinit_common(s, 0x2E << 2, 0);
        } else if (Integer.compareUnsigned(ld32(np2clvga + NP2CLVGA.gd54xxtype), 0xff) <= 0) {
            pc98_cirrus_deinit_common(s, 0x28 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x100) {
            pc98_cirrus_deinit_common(s, 0x24 << 2, 0);
        } else if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            pc98_cirrus_deinit_common(s, 0x2A << 2, 0);
        } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            pc98_cirrus_deinit_common(s, 0x2A << 2, 0);
        } else {
            pc98_cirrus_deinit_common(s, 0x28 << 2, 0);
        }
    }

    public static void pc98_cirrus_vga_shutdown() {
        pc98_cirrus_vga_unregister_memp_map();
        st32(Wab.np2wabwnd + NP2WABWND.drawframe, 0);
        Libc.free(vramptr);
        if (cirrusvga_opaque != 0) {
            Libc.free(cirrusvga_opaque);
            cirrusvga_opaque = cirrusvga = 0;
        }
    }

    public static void pc98_cirrus_vga_resetresolution() {
        if (ldu8(np2clvga + NP2CLVGA.enabled) == 0) {
            return;
        }
        st8(cirrusvga + CirrusVGAState.cr + 0x01, 0);
        st8(cirrusvga + CirrusVGAState.cr + 0x12, 0);
        st8(cirrusvga + CirrusVGAState.cr + 0x07, ldu8(cirrusvga + CirrusVGAState.cr + 0x07) & ~0x42);
        // ついでにVRAMもクリア
        // if ((np2clvga.gd54xxtype & CIRRUS_98ID_GA98NBMASK) == CIRRUS_98ID_GA98NBIC || np2clvga.gd54xxtype == CIRRUS_98ID_WSN || np2clvga.gd54xxtype == CIRRUS_98ID_WSN_A2F) {
        if (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x102 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0x101) {
            if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
            st32(cirrusvga_wab_59e1, 0x06);
            // この値じゃないとWSN Win95ドライバがNGを返す
            st32(cirrusvga_wab_51e1, 0xC2);
            // WSN CHECK IO RETURN VALUE
            st32(cirrusvga_wab_5be1, 0xf7);
            // bit3:0=4M,1=2M ??????
            st32(cirrusvga_wab_40e1, 0x7b);
            st32(cirrusvga_wab_42e1, 0x00);
            st32(cirrusvga_wab_46e8, 0x18);
        } else if ((ld32(np2clvga + NP2CLVGA.gd54xxtype) & 0xfffc) == 0x200) {
            if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
            st32(cirrusvga_wab_59e1, 0x06);
            // d.c.
            st32(cirrusvga_wab_51e1, 0xC2);
            // d.c.
            st32(cirrusvga_wab_5be1, 0xf7);
            // d.c.
            st32(cirrusvga_wab_40e1, 0xC2);
            // bit1=0:DRAM REFRESH MODE?? とりあえず初期値はC2hじゃないとWin95ドライバはボードを認識しない
            st32(cirrusvga_wab_42e1, 0x18);
            // 存在しない
            st32(cirrusvga_wab_46e8, 0x10);
        } else {
            if (ld32(cirrusvga + CirrusVGAState.vram_ptr) != 0) {
                Libc.memset(ld32(cirrusvga + CirrusVGAState.vram_ptr), 0x00, ld32(cirrusvga + CirrusVGAState.real_vram_size));
            }
            st32(cirrusvga_wab_46e8, 0x18);
        }
        // XXX: Win2000で動かすのに必要。理由は謎
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0 && (ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFC || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFB || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFFA || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF7 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF8 || ld32(np2clvga + NP2CLVGA.gd54xxtype) == 0xFFF9)) {
            st8(cirrusvga + CirrusVGAState.msr, 0x03);
            st8(cirrusvga + CirrusVGAState.sr + 0x08, 0xFE);
        }
        pc98_cirrus_vga_update_memp_map();
        cirrusvga_updated = 1;
    }

    /**
     * MELCO WAB系ポートならTRUE
     */
    public static int pc98_cirrus_isWABport(int port) {
        if ((port & 0xF0FF) == 0x40E0 + ld32(cirrusvga_melcowab_ofs)) {
            return 1;
        }
        if (port == 0x58E0 + ld32(cirrusvga_melcowab_ofs)) {
            return 1;
        }
        if (port == 0x59E0 + ld32(cirrusvga_melcowab_ofs)) {
            return 1;
        }
        // if (port == 0x3AE0 + cirrusvga_melcowab_ofs) return 1;
        if (port == 0x54E0 + ld32(cirrusvga_melcowab_ofs)) {
            return 1;
        }
        if (port == 0x55E0 + ld32(cirrusvga_melcowab_ofs)) {
            return 1;
        }
        if (port == 0x5AE0 + ld32(cirrusvga_melcowab_ofs)) {
            return 1;
        }
        return 0;
    }

    /**
     * MELCO WAB / I-O DATA GA-98NB　自動選択　レジスタ設定
     */
    public static void pc98_cirrus_setWABreg() {
        int s = 0;
        s = cirrusvga;
        switch (ld32(np2clvga + NP2CLVGA.gd54xxtype)) {
        case 0x100:
            st32(s + CirrusVGAState.device_id, 0x24 << 2);
            st32(s + CirrusVGAState.bustype, 0x38);
            st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
            st8(s + CirrusVGAState.sr + 0x0F, 0x10);
            st8(s + CirrusVGAState.sr + 0x15, 0x02);
            break;
        case 0x101:
            st32(s + CirrusVGAState.device_id, 0x2A << 2);
            st32(s + CirrusVGAState.bustype, 0x38);
            st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
            // s->sr[0x1F] = 0x2d;		// MemClock
            // s->gr[0x18] = 0x0f;             // fastest memory configuration
            st8(s + CirrusVGAState.sr + 0x0f, 0x18);
            // s->sr[0x17] = 0x20;
            st8(s + CirrusVGAState.sr + 0x15, 0x03);
            // memory size, 3=2MB, 4=4MB
            // s->sr[0x0F] = 0x20;
            break;
        case 0x102:
            st32(s + CirrusVGAState.device_id, 0x2A << 2);
            st32(s + CirrusVGAState.bustype, 0x38);
            st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
            // s->sr[0x1F] = 0x2d;		// MemClock
            // s->gr[0x18] = 0x0f;             // fastest memory configuration
            st8(s + CirrusVGAState.sr + 0x0f, 0x18 | 0x80);
            // s->sr[0x17] = 0x20;
            st8(s + CirrusVGAState.sr + 0x15, 0x04);
            // memory size, 3=2MB, 4=4MB
            // s->sr[0x0F] = 0x20;
            break;
        case 0x200:
            st32(s + CirrusVGAState.device_id, 0x2A << 2);
            st32(s + CirrusVGAState.bustype, 0x38);
            st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
            st8(s + CirrusVGAState.sr + 0x0f, 0x10);
            st8(s + CirrusVGAState.sr + 0x15, 0x02);
            break;
        case 0x201:
            st32(s + CirrusVGAState.device_id, 0x2A << 2);
            st32(s + CirrusVGAState.bustype, 0x38);
            st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
            st8(s + CirrusVGAState.sr + 0x0f, 0x18);
            st8(s + CirrusVGAState.sr + 0x15, 0x03);
            // memory size, 3=2MB, 4=4MB
            break;
        case 0x202:
            st32(s + CirrusVGAState.device_id, 0x2A << 2);
            st32(s + CirrusVGAState.bustype, 0x38);
            st8(s + CirrusVGAState.cr + 0x27, ld32(s + CirrusVGAState.device_id) & 0xff);
            st8(s + CirrusVGAState.sr + 0x0f, 0x18 | 0x80);
            st8(s + CirrusVGAState.sr + 0x15, 0x04);
            // memory size, 3=2MB, 4=4MB
            break;
        }
    }
}
