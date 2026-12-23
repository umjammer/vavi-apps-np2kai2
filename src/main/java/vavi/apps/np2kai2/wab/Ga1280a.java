// ported from np2kai: wab/ga1280a.cpp

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.Statsave_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.GA1280A;
import vavi.apps.np2kai2.struct.GA1280A_MMIOCache;
import vavi.apps.np2kai2.struct.GA1280A_STATE;
import vavi.apps.np2kai2.struct.GA1280A_STATE_anon;
import vavi.apps.np2kai2.struct.GA1280A_STATE_anon_anon;
import vavi.apps.np2kai2.struct.GA1280A_anon;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.ImageRestoreState;
import vavi.apps.np2kai2.struct.LinePoint;
import vavi.apps.np2kai2.struct.LinePoints;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.NP2WABWND;
import vavi.apps.np2kai2.struct.PatternExpandState;
import vavi.apps.np2kai2.struct.PixelReadState;
import vavi.apps.np2kai2.struct.StreamState;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ga1280a.cpp
 */
@SuppressWarnings("unused")
public final class Ga1280a {

    private Ga1280a() {}

    public static final int ga1280a = alloc(GA1280A.SIZEOF, 4);
    public static final int s_ga = alloc(GA1280A_STATE.SIZEOF, 8);
    public static final int s_mmio = alloc(GA1280A_MMIOCache.SIZEOF, 4);
    public static final int s_line_points = alloc(LinePoints.SIZEOF, 4);
    public static int s_ga1280a_memp_map_registered;

    public static final int fp_ga1280a_bind = fn((Fn.V_) Ga1280a::ga1280a_bind);
    public static final int fp_ga1280a_ib = fn((Fn.I_I) Ga1280a::ga1280a_ib);
    public static final int fp_ga1280a_ob = fn((Fn.V_II) Ga1280a::ga1280a_ob);
    public static final int fp_ga1280a_reset = fn((Fn.V_I) Ga1280a::ga1280a_reset);

    static final int s_0 = cstr("TILE sampled row %u:");
    static final int s_1 = cstr(" %02X");

    /** initial values of the static data */
    public static void init_() {
        Ga1280a_h.GA1280A_GA1280A(ga1280a);
        Ga1280adef_h.GA1280A_STATE_GA1280A_STATE(s_ga);
        Ga1280adef_h.GA1280A_MMIOCache_GA1280A_MMIOCache(s_mmio);
        LinePoints_LinePoints(s_line_points);
    }

    public static void LinePoints_clear(int this_) {
        st32(this_ + LinePoints.n, 0);
    }

    public static int LinePoints_size(int this_) {
        return ld32(this_ + LinePoints.n);
    }

    public static void LinePoints_push_back(int this_, int v) {
        if (ld32(this_ + LinePoints.n) == ld32(this_ + LinePoints.cap)) {
            st32(this_ + LinePoints.cap, ld32(this_ + LinePoints.cap) != 0 ? ld32(this_ + LinePoints.cap) * 2 : 1024);
            st32(this_ + LinePoints.p, Libc.realloc(ld32(this_ + LinePoints.p), ld32(this_ + LinePoints.cap) * LinePoint.SIZEOF));
        }
        st32(ld32(this_ + LinePoints.p) + ld32(this_ + LinePoints.n) * LinePoint.SIZEOF + LinePoint.x, ld32(v + LinePoint.x));
        st32(ld32(this_ + LinePoints.p) + ld32(this_ + LinePoints.n) * LinePoint.SIZEOF + LinePoint.y, ld32(v + LinePoint.y));
        st32(ld32(this_ + LinePoints.p) + ld32(this_ + LinePoints.n) * LinePoint.SIZEOF + LinePoint.step, ld32(v + LinePoint.step));
        st32(this_ + LinePoints.n, ld32(this_ + LinePoints.n) + 1);
    }

    public static void LinePoints_LinePoints(int this_) {
    }

    public static int LinePoints_LinePoints_new(int this_) {
        LinePoints_LinePoints(this_);
        return this_;
    }

    public static void ga1280a_unregister_memp_map() {
        if (s_ga1280a_memp_map_registered == 0) {
            return;
        }
        Cpumem.memp_mmio_range_remove(0x000c0000, 0x000f0000 - 0x000c0000);
        Cpumem.memp_mmio_range_remove(0x00f00000, 0x00f10000 - 0x00f00000);
        s_ga1280a_memp_map_registered = 0;
    }

    public static void ga1280a_update_memp_map() {
        ga1280a_unregister_memp_map();
        if (ldu8(ga1280a + GA1280A.enabled) != 0) {
            Cpumem.memp_mmio_range_add(0x000c0000, 0x000f0000 - 0x000c0000);
            Cpumem.memp_mmio_range_add(0x00f00000, 0x00f10000 - 0x00f00000);
            s_ga1280a_memp_map_registered = 1;
        }
    }

    public static int clampu32(int value, int minv, int maxv) {
        if (Integer.compareUnsigned(value, minv) < 0) {
            return minv;
        }
        if (Integer.compareUnsigned(value, maxv) > 0) {
            return maxv;
        }
        return value;
    }

    public static int divceil(int value, int divisor) {
        return divisor != 0 ? Integer.divideUnsigned(value + divisor - 1, divisor) : 0;
    }

    public static int align_up(int value, int alignment) {
        if (Integer.compareUnsigned(alignment, 1) <= 0) {
            return value;
        }
        return Integer.divideUnsigned(value + alignment - 1, alignment) * alignment;
    }

    /**
     * ***** MMIO用
     */
    public static int ga1280a_memp_translate_address(int address, int physical) {
        int addr = 0;
        if (ldu8(ga1280a + GA1280A.enabled) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        addr = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(0x000c0000, addr) <= 0 && Integer.compareUnsigned(addr, 0x000f0000) < 0) {
            st32(physical, addr);
            return 1 == 1 ? 1 : 0;
        }
        if (Integer.compareUnsigned(0x00f00000, addr) <= 0 && Integer.compareUnsigned(addr, 0x00f10000) < 0) {
            st32(physical, addr);
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int ga1280a_memp_range_may_hit(int address, int leng) {
        int start = 0;
        int end = 0;
        if (ldu8(ga1280a + GA1280A.enabled) == 0 || leng == 0) {
            return 1 == 0 ? 1 : 0;
        }
        start = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        end = start + leng - 1;
        if (Integer.compareUnsigned(end, start) < 0) {
            return 1 == 1 ? 1 : 0;
        }
        if (Integer.compareUnsigned(start, 0x000f0000) < 0 && Integer.compareUnsigned(end, 0x000c0000) >= 0) {
            return 1 == 1 ? 1 : 0;
        }
        if (Integer.compareUnsigned(start, 0x00f10000) < 0 && Integer.compareUnsigned(end, 0x00f00000) >= 0) {
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int ga1280a_memp_try_read8(int address, int value) {
        final int fp = enter(16);
        final int gaaddr_p = fp + 0;
        if (ga1280a_memp_translate_address(address, gaaddr_p) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, ga1280a_memp_read8(ld32(gaaddr_p), value) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int ga1280a_memp_try_read16(int address, int value) {
        final int fp = enter(16);
        final int gaaddr_p = fp + 0;
        if (ga1280a_memp_translate_address(address, gaaddr_p) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, ga1280a_memp_read16(ld32(gaaddr_p), value) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int ga1280a_memp_try_read32(int address, int value) {
        final int fp = enter(16);
        final int gaaddr_p = fp + 0;
        if (ga1280a_memp_translate_address(address, gaaddr_p) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, ga1280a_memp_read32(ld32(gaaddr_p), value) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int ga1280a_memp_try_write8(int address, int value) {
        final int fp = enter(16);
        final int gaaddr_p = fp + 0;
        if (ga1280a_memp_translate_address(address, gaaddr_p) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, ga1280a_memp_write8(ld32(gaaddr_p), value) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int ga1280a_memp_try_write16(int address, int value) {
        final int fp = enter(16);
        final int gaaddr_p = fp + 0;
        if (ga1280a_memp_translate_address(address, gaaddr_p) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, ga1280a_memp_write16(ld32(gaaddr_p), value) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static int ga1280a_memp_try_write32(int address, int value) {
        final int fp = enter(16);
        final int gaaddr_p = fp + 0;
        if (ga1280a_memp_translate_address(address, gaaddr_p) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        return leave(fp + 16, ga1280a_memp_write32(ld32(gaaddr_p), value) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
    }

    public static void mark_updated() {
        st32(ga1280a + GA1280A.updated, 1);
    }

    public static void mark_palette_updated() {
        st32(ga1280a + GA1280A.paletteUpdated, 1);
        mark_updated();
    }

    public static void update_public_state() {
        st32(ga1280a + GA1280A.width, ld32(s_ga + GA1280A_STATE.active_width));
        st32(ga1280a + GA1280A.height, ld32(s_ga + GA1280A_STATE.active_height));
        if (ldu8(ga1280a + GA1280A.enabled) != 0) {
            int newrelay = (ldu8(s_ga + GA1280A_STATE.mod2) & 0x80) != 0 ? 3 : 0;
            if (ld32(Wab.np2wab + NP2WAB.relaystateint) != newrelay) {
                st32(Wab.np2wab + NP2WAB.relaystateint, newrelay);
                Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
            }
            st8(ga1280a + GA1280A.active, newrelay != 0 ? 1 : 0);
        }
    }

    public static void init_state() {
        Libc.memset(s_ga, 0, GA1280A_STATE.SIZEOF);
        st16(s_ga + GA1280A_STATE.gaport, Ga1280adef_h.DEFAULT_GAPORT);
        st16(s_ga + GA1280A_STATE.clip_ex, Ga1280adef_h.DEFAULT_WIDTH - 1);
        st16(s_ga + GA1280A_STATE.clip_ey, Ga1280adef_h.DEFAULT_HEIGHT - 1);
        st32(s_ga + GA1280A_STATE.last_wba1_window_size, Ga1280adef_h.WINSIZE_DISABLED);
        st8(s_ga + GA1280A_STATE.vdac_mask, 0);
        st32(s_ga + GA1280A_STATE.active_width, Ga1280adef_h.DEFAULT_WIDTH);
        st32(s_ga + GA1280A_STATE.active_height, Ga1280adef_h.DEFAULT_HEIGHT);
        st32(s_ga + GA1280A_STATE.plane_mode, Ga1280adef_h.PLANE_INDEXED8);
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
        for (int i = 0; i < Ga1280adef_h.ROP_PATTERN_ROWS; i++) {
            st8(s_ga + GA1280A_STATE.rop_pattern + i, 0xff);
        }
        for (int i = 0; i < Ga1280adef_h.CURSOR_MASK_BYTES; i++) {
            st8(s_ga + GA1280A_STATE.cursor + GA1280A_STATE_anon.sepa + GA1280A_STATE_anon_anon.cursor_and_pattern + i, 0xff);
        }
        LinePoints_clear(s_line_points);
        rebuild_mmio_cache();
        update_public_state();
    }

    public static int window_size_bytes(int size) {
        switch (size) {
        case Ga1280adef_h.WINSIZE_16K:
            return 16 * 1024;
        case Ga1280adef_h.WINSIZE_32K:
            return 32 * 1024;
        case Ga1280adef_h.WINSIZE_64K:
            return 64 * 1024;
        case Ga1280adef_h.WINSIZE_128K:
            return 128 * 1024;
        default:
            return 0;
        }
    }

    public static int window_size_from(int value) {
        switch (value >> 8 & 0x00f0) {
        case 0x20:
            return Ga1280adef_h.WINSIZE_16K;
        case 0x30:
            return Ga1280adef_h.WINSIZE_32K;
        case 0x40:
            return Ga1280adef_h.WINSIZE_64K;
        case 0x50:
            return Ga1280adef_h.WINSIZE_128K;
        default:
            return Ga1280adef_h.WINSIZE_DISABLED;
        }
    }

    public static int window_segment_from(int value) {
        if ((value & Ga1280adef_h.WBA_LOW_BYTE_SEGMENT_MASK) == 0) {
            return (value >> 8 & 0x000f) << 12;
        }
        return (value & Ga1280adef_h.WBA_LOW_BYTE_SEGMENT_MASK) << 8;
    }

    public static void rebuild_mmio_cache() {
        int wba1_size = window_size_from(ldu16(s_ga + GA1280A_STATE.wba1));
        int wba2_size = window_size_from(ldu16(s_ga + GA1280A_STATE.wba2));
        int host_size = Ga1280adef_h.WINSIZE_DISABLED;
        int host_segment = 0;
        Libc.memset(s_mmio, 0, GA1280A_MMIOCache.SIZEOF);
        if (wba1_size != Ga1280adef_h.WINSIZE_DISABLED) {
            host_size = wba1_size;
            host_segment = window_segment_from(ldu16(s_ga + GA1280A_STATE.wba1));
        } else if (wba2_size != Ga1280adef_h.WINSIZE_DISABLED) {
            host_size = wba2_size;
            host_segment = window_segment_from(ldu16(s_ga + GA1280A_STATE.wba2));
        }
        if (host_size != Ga1280adef_h.WINSIZE_DISABLED) {
            int bytes = window_size_bytes(host_size);
            if (bytes != 0) {
                st8(s_mmio + GA1280A_MMIOCache.host_window_enabled, 1);
                st32(s_mmio + GA1280A_MMIOCache.host_window_base, host_segment << 4);
                st32(s_mmio + GA1280A_MMIOCache.host_window_bytes, bytes);
            }
        }
        if (ldu8(s_mmio + GA1280A_MMIOCache.host_window_enabled) == 0 && ldu16(s_ga + GA1280A_STATE.wba1) == 0) {
            int bytes = window_size_bytes(ld32(s_ga + GA1280A_STATE.last_wba1_window_size));
            if (bytes != 0) {
                st8(s_mmio + GA1280A_MMIOCache.closed_mapped_register_enabled, 1);
                st32(s_mmio + GA1280A_MMIOCache.closed_mapped_register_base, Ga1280adef_h.CONVENTIONAL_WINDOW_BASE);
                st32(s_mmio + GA1280A_MMIOCache.closed_mapped_register_mask, bytes - 1);
            }
        }
        if (wba1_size != Ga1280adef_h.WINSIZE_DISABLED) {
            st32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size, wba1_size);
        } else if (ldu16(s_ga + GA1280A_STATE.wba1) == 0) {
            st32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size, ld32(s_ga + GA1280A_STATE.last_wba1_window_size));
        } else {
            st32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size, Ga1280adef_h.WINSIZE_DISABLED);
        }
        st32(s_mmio + GA1280A_MMIOCache.mapped_register_window_bytes, window_size_bytes(ld32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size)));
        st8(s_mmio + GA1280A_MMIOCache.mapped_register_aperture_enabled, ldu8(s_ga + GA1280A_STATE.mod1) == 2 || ld32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size) != Ga1280adef_h.WINSIZE_DISABLED ? 1 : 0);
        if ((ldu16(s_ga + GA1280A_STATE.wba1) & Ga1280adef_h.WBA_LOW_BYTE_SEGMENT_MASK) == 0) {
            st32(s_mmio + GA1280A_MMIOCache.flat_window_bytes, window_size_bytes(wba1_size));
        }
        st8(s_mmio + GA1280A_MMIOCache.flat_aperture_enabled, 1);
        st32(s_mmio + GA1280A_MMIOCache.flat_aperture_base, Ga1280adef_h.FLAT_APERTURE_BASE);
        st32(s_mmio + GA1280A_MMIOCache.flat_aperture_bytes, Ga1280adef_h.FLAT_APERTURE_BYTES);
    }

    public static int window_segment() {
        if (ldu8(s_mmio + GA1280A_MMIOCache.host_window_enabled) == 0) {
            return window_segment_from(ldu16(s_ga + GA1280A_STATE.wba1));
        }
        return ld32(s_mmio + GA1280A_MMIOCache.host_window_base) >>> 4 & 0xffff;
    }

    public static int window_size() {
        if (ldu8(s_mmio + GA1280A_MMIOCache.host_window_enabled) == 0) {
            return Ga1280adef_h.WINSIZE_DISABLED;
        }
        switch (ld32(s_mmio + GA1280A_MMIOCache.host_window_bytes)) {
        case 16384:
            return Ga1280adef_h.WINSIZE_16K;
        case 32768:
            return Ga1280adef_h.WINSIZE_32K;
        case 65536:
            return Ga1280adef_h.WINSIZE_64K;
        case 131072:
            return Ga1280adef_h.WINSIZE_128K;
        default:
            return Ga1280adef_h.WINSIZE_DISABLED;
        }
    }

    public static int closed_wba1_mapped_window_size() {
        return ldu8(s_mmio + GA1280A_MMIOCache.closed_mapped_register_enabled) != 0 ? ld32(s_ga + GA1280A_STATE.last_wba1_window_size) : Ga1280adef_h.WINSIZE_DISABLED;
    }

    public static int mapped_register_window_size() {
        return ld32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size);
    }

    public static int window_offset(int address, int ret) {
        if (ldu8(s_mmio + GA1280A_MMIOCache.host_window_enabled) == 0) {
            return 0;
        }
        int offset = address - ld32(s_mmio + GA1280A_MMIOCache.host_window_base);
        if (Integer.compareUnsigned(offset, ld32(s_mmio + GA1280A_MMIOCache.host_window_bytes)) >= 0) {
            return 0;
        }
        st32(ret, offset);
        return 1;
    }

    public static int mapped_register_offset(int address, int ret) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        if (window_offset(address, offset_p) != 0) {
            st32(ret, ld32(offset_p));
            leave(fp + 16);
            return 1;
        }
        if (ldu8(s_mmio + GA1280A_MMIOCache.host_window_enabled) != 0) {
            leave(fp + 16);
            return 0;
        }
        if (ldu8(s_mmio + GA1280A_MMIOCache.closed_mapped_register_enabled) == 0) {
            leave(fp + 16);
            return 0;
        }
        st32(offset_p, address - ld32(s_mmio + GA1280A_MMIOCache.closed_mapped_register_base));
        if (Integer.compareUnsigned(ld32(offset_p), Ga1280adef_h.CONVENTIONAL_WINDOW_BYTES) >= 0) {
            leave(fp + 16);
            return 0;
        }
        st32(ret, ld32(offset_p) & ld32(s_mmio + GA1280A_MMIOCache.closed_mapped_register_mask));
        leave(fp + 16);
        return 1;
    }

    public static int flat_aperture_offset(int address, int bytes, int ret) {
        if (ldu8(s_mmio + GA1280A_MMIOCache.flat_aperture_enabled) == 0 || bytes == 0) {
            return 0;
        }
        int offset = address - ld32(s_mmio + GA1280A_MMIOCache.flat_aperture_base);
        if (Integer.compareUnsigned(offset, ld32(s_mmio + GA1280A_MMIOCache.flat_aperture_bytes)) >= 0) {
            return 0;
        }
        if (Integer.compareUnsigned(bytes, ld32(s_mmio + GA1280A_MMIOCache.flat_aperture_bytes) - offset) > 0) {
            return 0;
        }
        st32(ret, offset);
        return 1;
    }

    public static int mapped_register_address_at(int offset, int base_offset, int plus_two_offset, int selector, int register_offset, int byte_offset) {
        int aperture_base = 0;
        int regoff = 0;
        if (Integer.compareUnsigned(base_offset, offset) <= 0 && Integer.compareUnsigned(offset, base_offset + Ga1280adef_h.MAPPED_REGISTER_APERTURE_BYTES) < 0) {
            aperture_base = base_offset;
            regoff = Ga1280adef_h.OFFSET_BASE;
        } else if (Integer.compareUnsigned(plus_two_offset, offset) <= 0 && Integer.compareUnsigned(offset, plus_two_offset + Ga1280adef_h.MAPPED_REGISTER_APERTURE_BYTES) < 0) {
            aperture_base = plus_two_offset;
            regoff = Ga1280adef_h.OFFSET_PLUS_TWO;
        } else {
            return 0;
        }
        int relative = offset - aperture_base;
        st8(selector, Integer.divideUnsigned(relative, 2) & 0xff);
        st8(register_offset, regoff);
        st8(byte_offset, relative & 1);
        return 1;
    }

    public static int mapped_register_address(int offset, int selector, int register_offset, int byte_offset) {
        if (ld32(s_mmio + GA1280A_MMIOCache.mapped_register_window_size) != Ga1280adef_h.WINSIZE_DISABLED) {
            if (mapped_register_address_at(offset, Ga1280adef_h.COMPATIBILITY_MAPPED_REGISTER_BASE_OFFSET, Ga1280adef_h.COMPATIBILITY_MAPPED_REGISTER_PLUS_TWO_OFFSET, selector, register_offset, byte_offset) != 0) {
                return 1;
            }
        }
        int size = ld32(s_mmio + GA1280A_MMIOCache.mapped_register_window_bytes);
        if (Integer.compareUnsigned(size, 0x100) < 0) {
            return 0;
        }
        int base = size - 0x100;
        return mapped_register_address_at(offset, base, base + 0x40, selector, register_offset, byte_offset);
    }

    public static int mapped_register_aperture_enabled() {
        return ldu8(s_mmio + GA1280A_MMIOCache.mapped_register_aperture_enabled);
    }

    public static void write_wba1(int value) {
        st16(s_ga + GA1280A_STATE.wba1, value);
        int size = window_size_from(value);
        if (size != Ga1280adef_h.WINSIZE_DISABLED && window_segment_from(value) != 0) {
            st32(s_ga + GA1280A_STATE.last_wba1_window_size, size);
        }
        rebuild_mmio_cache();
        st64(s_ga + GA1280A_STATE.wba1_write_count, ld64(s_ga + GA1280A_STATE.wba1_write_count) + 1);
    }

    public static void write_wba2(int value) {
        st16(s_ga + GA1280A_STATE.wba2, value);
        rebuild_mmio_cache();
    }

    public static int decode_port(int port, int selector, int offset) {
        if (Integer.compareUnsigned(Ga1280adef_h.FIXED_WINDOW_PORT, port) <= 0 && Integer.compareUnsigned(port, Ga1280adef_h.FIXED_WINDOW_PORT + 1) <= 0) {
            st8(selector, Ga1280adef_h.SELECTOR_WBA1);
            st8(offset, port - Ga1280adef_h.FIXED_WINDOW_PORT & 0xff);
            return 1;
        }
        int sel = port >>> 8 & 0xff;
        if (sel < 0x01 || sel > 0x1f) {
            return 0;
        }
        switch (port & 0x00ff) {
        case Ga1280adef_h.DEFAULT_GAPORT:
            st8(offset, Ga1280adef_h.OFFSET_BASE);
            break;
        case 217:
            st8(offset, Ga1280adef_h.OFFSET_BASE_PLUS_ONE);
            break;
        case 218:
            st8(offset, Ga1280adef_h.OFFSET_PLUS_TWO);
            break;
        case 219:
            st8(offset, Ga1280adef_h.OFFSET_PLUS_THREE);
            break;
        default:
            return 0;
        }
        st8(selector, sel);
        return 1;
    }

    public static int word_base_offset(int offset, int base) {
        switch (offset) {
        case Ga1280adef_h.OFFSET_BASE:
        case Ga1280adef_h.OFFSET_BASE_PLUS_ONE:
            st8(base, Ga1280adef_h.OFFSET_BASE);
            return 1;
        case Ga1280adef_h.OFFSET_PLUS_TWO:
        case Ga1280adef_h.OFFSET_PLUS_THREE:
            st8(base, Ga1280adef_h.OFFSET_PLUS_TWO);
            return 1;
        default:
            return 0;
        }
    }

    public static int is_high_byte_offset(int offset) {
        return (offset & 1) != 0 ? 1 : 0;
    }

    public static int status_register() {
        return 0x10 | 0x40 | 0x03;
    }

    public static int crtc_matches_full_color_mode() {
        return ldu16(s_ga + GA1280A_STATE.crtc_registers) == 0x00a6 && ldu16(s_ga + GA1280A_STATE.crtc_registers + 4) == 0x007f && ldu16(s_ga + GA1280A_STATE.crtc_registers + 32) == 0x020b && ldu16(s_ga + GA1280A_STATE.crtc_registers + 36) == 0x01df && ldu16(s_ga + GA1280A_STATE.crtc_registers + 108) == 0x5084 ? 1 : 0;
    }

    public static void enter_full_color_mode() {
        st32(s_ga + GA1280A_STATE.plane_mode, Ga1280adef_h.PLANE_FULLCOLOR24);
        st8(s_ga + GA1280A_STATE.indexed8_high_color_mode, 0);
        st32(s_ga + GA1280A_STATE.active_width, Ga1280adef_h.FULL_COLOR_WIDTH);
        st32(s_ga + GA1280A_STATE.active_height, Ga1280adef_h.FULL_COLOR_HEIGHT);
        update_public_state();
    }

    public static void update_full_color_mode_from_crtc() {
        if (crtc_matches_full_color_mode() != 0) {
            enter_full_color_mode();
        }
    }

    public static void observe_full_color_helper_write(int selector, int offset, int value) {
        if (crtc_matches_full_color_mode() == 0) {
            st8(s_ga + GA1280A_STATE.full_color_helper_step, 0);
            return;
        }
        int esel = 0;
        int eoff = 0;
        int eval = 0;
        switch (ldu8(s_ga + GA1280A_STATE.full_color_helper_step)) {
        case 0:
            esel = Ga1280adef_h.SELECTOR_VDAC_ARW_RS;
            eoff = Ga1280adef_h.OFFSET_BASE_PLUS_ONE;
            eval = 0x02;
            break;
        case 1:
            esel = Ga1280adef_h.SELECTOR_VDAC_ARW_RS;
            eoff = Ga1280adef_h.OFFSET_BASE;
            eval = 0x18;
            break;
        case 2:
            esel = Ga1280adef_h.SELECTOR_VDAC_ARW_RS;
            eoff = Ga1280adef_h.OFFSET_BASE_PLUS_ONE;
            eval = 0x01;
            break;
        case 3:
            esel = Ga1280adef_h.SELECTOR_VDAC_MSK;
            eoff = Ga1280adef_h.OFFSET_BASE;
            eval = 0x22;
            break;
        case 4:
            esel = Ga1280adef_h.SELECTOR_VDAC_ARW_RS;
            eoff = Ga1280adef_h.OFFSET_BASE_PLUS_ONE;
            eval = 0x00;
            break;
        case 5:
            esel = Ga1280adef_h.SELECTOR_SYSTEM_PDT;
            eoff = Ga1280adef_h.OFFSET_BASE;
            eval = 0x03;
            break;
        default:
            st8(s_ga + GA1280A_STATE.full_color_helper_step, 0);
            return;
        }
        if (selector == esel && offset == eoff && value == eval) {
            st8(s_ga + GA1280A_STATE.full_color_helper_step, ldu8(s_ga + GA1280A_STATE.full_color_helper_step) + 1 & 0xff);
            if (ldu8(s_ga + GA1280A_STATE.full_color_helper_step) == 6) {
                enter_full_color_mode();
                st8(s_ga + GA1280A_STATE.full_color_helper_step, 0);
            }
        } else {
            st8(s_ga + GA1280A_STATE.full_color_helper_step, 0);
        }
    }

    public static int current_vsync_active() {
        // XXX: GDCのvsyncを借りる
        return (ldu8(Iocore.gdc + _GDC.vsync) & 0x20) != 0 ? 1 : 0;
    }

    public static int crtc_data_word(int index) {
        int stored = ldu16(s_ga + GA1280A_STATE.crtc_registers + (index & 0x7f) * 2);
        int vsync = current_vsync_active();
        st8(s_ga + GA1280A_STATE.vsync_active, vsync);
        if ((index & 0x7f) == Ga1280adef_h.CRTC_INDEX_VSYNC_STATUS) {
            int masked = stored & ~Ga1280adef_h.CRTC_BIT_VSYNC_ACTIVE;
            return vsync != 0 ? masked | Ga1280adef_h.CRTC_BIT_VSYNC_ACTIVE : masked;
        }
        if ((index & 0x7f) == Ga1280adef_h.CRTC_INDEX_GA1280_VSYNC_STATUS) {
            int masked = stored & ~Ga1280adef_h.CRTC_BIT_GA1280_VSYNC_ACTIVE;
            return vsync != 0 ? masked | Ga1280adef_h.CRTC_BIT_GA1280_VSYNC_ACTIVE : masked;
        }
        return stored;
    }

    public static void write_crtc_data_low_byte(int index, int value) {
        index &= 0x7f;
        st16(s_ga + GA1280A_STATE.crtc_registers + index * 2, ldu16(s_ga + GA1280A_STATE.crtc_registers + index * 2) & 0xff00 | value);
        update_full_color_mode_from_crtc();
        update_dimensions_from_crtc();
        st64(s_ga + GA1280A_STATE.crtc_write_count, ld64(s_ga + GA1280A_STATE.crtc_write_count) + 1);
    }

    public static void write_crtc_data_word(int index, int value) {
        index &= 0x7f;
        st16(s_ga + GA1280A_STATE.crtc_registers + index * 2, value);
        update_full_color_mode_from_crtc();
        update_dimensions_from_crtc();
        st64(s_ga + GA1280A_STATE.crtc_write_count, ld64(s_ga + GA1280A_STATE.crtc_write_count) + 1);
    }

    public static int read_id_stream() {
        int value = ldu8(Ga1280adef_h.ID_STREAM + (ldu8(s_ga + GA1280A_STATE.id_stream_cursor) & 0x0f));
        st8(s_ga + GA1280A_STATE.id_stream_cursor, ldu8(s_ga + GA1280A_STATE.id_stream_cursor) + 1 & 0x0f);
        return value;
    }

    public static int cursor_bank(int bank) {
        return ldu8(s_ga + GA1280A_STATE.vdac_rs) == bank ? 1 : 0;
    }

    public static int read_vdac_arw() {
        if (cursor_bank(1) != 0) {
            return ldu8(s_ga + GA1280A_STATE.cursor_color_index);
        }
        if (cursor_bank(3) != 0) {
            return ldu16(s_ga + GA1280A_STATE.cursor_x) & 0xff;
        }
        return ldu8(s_ga + GA1280A_STATE.palette_index_write);
    }

    public static int read_vdac_arr() {
        if (cursor_bank(3) != 0) {
            return ldu16(s_ga + GA1280A_STATE.cursor_y) >> 8;
        }
        return ldu8(s_ga + GA1280A_STATE.palette_index_read);
    }

    public static int read_palette_component() {
        int index = ldu8(s_ga + GA1280A_STATE.palette_index_read);
        int phase = ldu8(s_ga + GA1280A_STATE.palette_rgb_phase) % 3;
        int value = ldu8(s_ga + GA1280A_STATE.palette + index * 3 + phase);
        st8(s_ga + GA1280A_STATE.palette_rgb_phase, (ldu8(s_ga + GA1280A_STATE.palette_rgb_phase) + 1) % 3);
        if (ldu8(s_ga + GA1280A_STATE.palette_rgb_phase) == 0) {
            st8(s_ga + GA1280A_STATE.palette_index_read, ldu8(s_ga + GA1280A_STATE.palette_index_read) + 1 & 0xff);
        }
        return value;
    }

    public static int read_cursor_color_component() {
        int index = ldu8(s_ga + GA1280A_STATE.cursor_color_index) & 1;
        int phase = ldu8(s_ga + GA1280A_STATE.cursor_color_rgb_phase) % 3;
        int value = ldu8(s_ga + GA1280A_STATE.cursor_colors + index * 3 + phase);
        st8(s_ga + GA1280A_STATE.cursor_color_rgb_phase, (ldu8(s_ga + GA1280A_STATE.cursor_color_rgb_phase) + 1) % 3);
        if (ldu8(s_ga + GA1280A_STATE.cursor_color_rgb_phase) == 0) {
            st8(s_ga + GA1280A_STATE.cursor_color_index, ldu8(s_ga + GA1280A_STATE.cursor_color_index) + 1 & 1);
        }
        return value;
    }

    public static int read_vdac_cpr() {
        if (cursor_bank(1) != 0) {
            return read_cursor_color_component();
        }
        if (cursor_bank(3) != 0) {
            return ldu16(s_ga + GA1280A_STATE.cursor_x) >> 8;
        }
        return read_palette_component();
    }

    public static int read_vdac_msk() {
        if (cursor_bank(3) != 0) {
            return ldu16(s_ga + GA1280A_STATE.cursor_y) & 0xff;
        }
        return ldu8(s_ga + GA1280A_STATE.vdac_mask);
    }

    public static void write_cursor_pattern_byte(int value) {
        int index = ldu16(s_ga + GA1280A_STATE.cursor_pattern_index) % Ga1280adef_h.CURSOR_PATTERN_BYTES;
        if (index < Ga1280adef_h.CURSOR_MASK_BYTES) {
            st8(s_ga + GA1280A_STATE.cursor + GA1280A_STATE_anon.sepa + GA1280A_STATE_anon_anon.cursor_xor_pattern + index, value);
        } else {
            st8(s_ga + GA1280A_STATE.cursor + GA1280A_STATE_anon.sepa + GA1280A_STATE_anon_anon.cursor_and_pattern + (index - Ga1280adef_h.CURSOR_MASK_BYTES), value);
        }
        st16(s_ga + GA1280A_STATE.cursor_pattern_index, (ldu16(s_ga + GA1280A_STATE.cursor_pattern_index) + 1) % Ga1280adef_h.CURSOR_PATTERN_BYTES);
        mark_updated();
    }

    public static void write_cursor_color_component(int value) {
        int index = ldu8(s_ga + GA1280A_STATE.cursor_color_index) & 1;
        int phase = ldu8(s_ga + GA1280A_STATE.cursor_color_rgb_phase) % 3;
        st8(s_ga + GA1280A_STATE.cursor_colors + index * 3 + phase, value);
        st8(s_ga + GA1280A_STATE.cursor_color_rgb_phase, (ldu8(s_ga + GA1280A_STATE.cursor_color_rgb_phase) + 1) % 3);
        if (ldu8(s_ga + GA1280A_STATE.cursor_color_rgb_phase) == 0) {
            st8(s_ga + GA1280A_STATE.cursor_color_index, ldu8(s_ga + GA1280A_STATE.cursor_color_index) + 1 & 1);
        }
        mark_updated();
    }

    public static void write_palette_component(int value) {
        int index = ldu8(s_ga + GA1280A_STATE.palette_index_write);
        int phase = ldu8(s_ga + GA1280A_STATE.palette_rgb_phase) % 3;
        st8(s_ga + GA1280A_STATE.palette + index * 3 + phase, value);
        st8(s_ga + GA1280A_STATE.palette_rgb_phase, (ldu8(s_ga + GA1280A_STATE.palette_rgb_phase) + 1) % 3);
        if (ldu8(s_ga + GA1280A_STATE.palette_rgb_phase) == 0) {
            st8(s_ga + GA1280A_STATE.palette_index_write, ldu8(s_ga + GA1280A_STATE.palette_index_write) + 1 & 0xff);
        }
        mark_palette_updated();
    }

    public static void write_vdac_rs(int value) {
        st8(s_ga + GA1280A_STATE.vdac_rs, value);
        if (value == 1) {
            st8(s_ga + GA1280A_STATE.cursor_color_rgb_phase, 0);
        }
        if (value == 2) {
            st16(s_ga + GA1280A_STATE.cursor_pattern_index, 0);
        }
        observe_full_color_helper_write(Ga1280adef_h.SELECTOR_VDAC_ARW_RS, Ga1280adef_h.OFFSET_BASE_PLUS_ONE, value);
    }

    public static void write_vdac_arw(int value) {
        if (cursor_bank(1) != 0) {
            st8(s_ga + GA1280A_STATE.cursor_color_index, value & 1);
            st8(s_ga + GA1280A_STATE.cursor_color_rgb_phase, 0);
            return;
        }
        if (cursor_bank(3) != 0) {
            st16(s_ga + GA1280A_STATE.cursor_x, ldu16(s_ga + GA1280A_STATE.cursor_x) & 0xff00 | value);
            mark_updated();
            return;
        }
        st8(s_ga + GA1280A_STATE.palette_index_write, value);
        st8(s_ga + GA1280A_STATE.palette_rgb_phase, 0);
        update_plane_mode_after_vdac_index_write(value);
        observe_full_color_helper_write(Ga1280adef_h.SELECTOR_VDAC_ARW_RS, Ga1280adef_h.OFFSET_BASE, value);
    }

    public static void write_vdac_arr(int value) {
        if (cursor_bank(2) != 0) {
            write_cursor_pattern_byte(value);
            return;
        }
        if (cursor_bank(3) != 0) {
            st16(s_ga + GA1280A_STATE.cursor_y, ldu16(s_ga + GA1280A_STATE.cursor_y) & 0x00ff | value << 8);
            st8(s_ga + GA1280A_STATE.cursor_visible, 1);
            mark_updated();
            return;
        }
        st8(s_ga + GA1280A_STATE.palette_index_read, value);
        st8(s_ga + GA1280A_STATE.palette_rgb_phase, 0);
    }

    public static void write_vdac_cpr(int value) {
        if (cursor_bank(1) != 0) {
            write_cursor_color_component(value);
            return;
        }
        if (cursor_bank(3) != 0) {
            st16(s_ga + GA1280A_STATE.cursor_x, ldu16(s_ga + GA1280A_STATE.cursor_x) & 0x00ff | value << 8);
            mark_updated();
            return;
        }
        write_palette_component(value);
    }

    public static void write_vdac_msk(int value) {
        if (cursor_bank(3) != 0) {
            st16(s_ga + GA1280A_STATE.cursor_y, ldu16(s_ga + GA1280A_STATE.cursor_y) & 0xff00 | value);
            mark_updated();
            return;
        }
        st8(s_ga + GA1280A_STATE.vdac_mask, value);
        update_plane_mode_after_vdac_mask_write(value);
        observe_full_color_helper_write(Ga1280adef_h.SELECTOR_VDAC_MSK, Ga1280adef_h.OFFSET_BASE, value);
        mark_palette_updated();
    }

    public static int read_tile_word() {
        int count = ldu8(s_ga + GA1280A_STATE.tile_pattern_count);
        if (count <= 0) {
            return ldu16(s_ga + GA1280A_STATE.tile);
        }
        int index = ldu8(s_ga + GA1280A_STATE.tile_read_index) % Ga1280adef_h.TILE_PATTERN_WORDS;
        int value = ldu16(s_ga + GA1280A_STATE.tile_pattern + index * 2);
        if (count == Ga1280adef_h.TILE_PATTERN_WORDS) {
            st8(s_ga + GA1280A_STATE.tile_read_index, (index + 1) % Ga1280adef_h.TILE_PATTERN_WORDS & 0xff);
        } else {
            st8(s_ga + GA1280A_STATE.tile_read_index, (index + 1) % count & 0xff);
        }
        return value;
    }

    public static void write_tile_word(int value) {
        st16(s_ga + GA1280A_STATE.tile, value);
        int index = ldu8(s_ga + GA1280A_STATE.tile_write_index) % Ga1280adef_h.TILE_PATTERN_WORDS;
        st16(s_ga + GA1280A_STATE.tile_pattern + index * 2, value);
        if (ldu8(s_ga + GA1280A_STATE.tile_pattern_count) < Ga1280adef_h.TILE_PATTERN_WORDS) {
            st8(s_ga + GA1280A_STATE.tile_pattern_count, ldu8(s_ga + GA1280A_STATE.tile_pattern_count) + 1 & 0xff);
        }
        st8(s_ga + GA1280A_STATE.tile_write_index, (ldu8(s_ga + GA1280A_STATE.tile_write_index) + 1) % Ga1280adef_h.TILE_PATTERN_WORDS);
        st8(s_ga + GA1280A_STATE.tile_read_index, ldu8(s_ga + GA1280A_STATE.tile_pattern_count) == Ga1280adef_h.TILE_PATTERN_WORDS ? ldu8(s_ga + GA1280A_STATE.tile_write_index) : 0);
    }

    public static void reset_rop_pattern_stream(int value) {
        st8(s_ga + GA1280A_STATE.unknown_sel_15_off2, value);
        st8(s_ga + GA1280A_STATE.rop_pattern_index, value & 0x07);
        st64(s_ga + GA1280A_STATE.reset_unknown_write_count, ld64(s_ga + GA1280A_STATE.reset_unknown_write_count) + 1);
    }

    public static void write_rop_pattern_byte(int value) {
        int index = ldu8(s_ga + GA1280A_STATE.rop_pattern_index) % Ga1280adef_h.ROP_PATTERN_ROWS;
        st8(s_ga + GA1280A_STATE.rop_pattern + index, value);
        st8(s_ga + GA1280A_STATE.rop_pattern_index, (ldu8(s_ga + GA1280A_STATE.rop_pattern_index) + 1) % Ga1280adef_h.ROP_PATTERN_ROWS);
    }

    public static void write_rop_pattern_word(int value) {
        st16(s_ga + GA1280A_STATE.unknown_sel_14_off2, value);
        write_rop_pattern_byte(value & 0xff);
        write_rop_pattern_byte(value >> 8);
    }

    public static int read_word(int selector, int offset, int ret) {
        switch (selector << 8 | offset) {
        case 0:
            st16(ret, ldu16(s_ga + GA1280A_STATE.index));
            return 1;
        case 256:
            st16(ret, ldu16(s_ga + GA1280A_STATE.srw));
            return 1;
        case 512:
            st16(ret, ldu16(s_ga + GA1280A_STATE.srr));
            return 1;
        case 768:
            st16(ret, ldu16(s_ga + GA1280A_STATE.wpm));
            return 1;
        case 1280:
            st16(ret, ldu16(s_ga + GA1280A_STATE.wbm));
            return 1;
        case 1536:
            st16(ret, ldu8(s_ga + GA1280A_STATE.prs) | ldu8(s_ga + GA1280A_STATE.prs_high) << 8);
            return 1;
        case 1792:
            st16(ret, ldu8(s_ga + GA1280A_STATE.rpe) | ldu8(s_ga + GA1280A_STATE.rpe_high) << 8);
            return 1;
        case 2304:
            st16(ret, ldu16(s_ga + GA1280A_STATE.col));
            return 1;
        case 2816:
            st16(ret, read_tile_word());
            return 1;
        case 3840:
            st16(ret, ldu16(s_ga + GA1280A_STATE.unknown_sel_0f_off0));
            return 1;
        case 4096:
            st16(ret, ldu16(s_ga + GA1280A_STATE.fcol));
            return 1;
        case 4608:
            st16(ret, ldu16(s_ga + GA1280A_STATE.bcol));
            return 1;
        case 5120:
            st16(ret, ldu8(s_ga + GA1280A_STATE.fmix) | ldu8(s_ga + GA1280A_STATE.bmix) << 8);
            return 1;
        case 5376:
            st16(ret, ldu16(s_ga + GA1280A_STATE.cwb));
            return 1;
        case 5632:
            st16(ret, ldu16(s_ga + GA1280A_STATE.wba1));
            return 1;
        case 5888:
            st16(ret, ldu16(s_ga + GA1280A_STATE.wba2));
            return 1;
        case 7168:
            st16(ret, ldu16(s_ga + GA1280A_STATE.system_register));
            return 1;
        case 7936:
            st16(ret, crtc_data_word(ldu8(s_ga + GA1280A_STATE.crtc_index) & 0x7f));
            return 1;
        case 7426:
            st16(ret, ldu16(s_ga + GA1280A_STATE.ssv));
            return 1;
        case 7682:
            st16(ret, ldu16(s_ga + GA1280A_STATE.pop1));
            return 1;
        case 7938:
            st16(ret, ldu16(s_ga + GA1280A_STATE.pop2));
            return 1;
        case 7170:
            st16(ret, read_pdt_word());
            return 1;
        case 258:
            st16(ret, ldu16(s_ga + GA1280A_STATE.errs));
            return 1;
        case 514:
            st16(ret, ldu16(s_ga + GA1280A_STATE.k1));
            return 1;
        case 770:
            st16(ret, ldu16(s_ga + GA1280A_STATE.k2));
            return 1;
        case 1026:
            st16(ret, ldu16(s_ga + GA1280A_STATE.opd1));
            return 1;
        case 1282:
            st16(ret, ldu16(s_ga + GA1280A_STATE.opd2));
            return 1;
        case 1538:
            st16(ret, ldu16(s_ga + GA1280A_STATE.lins));
            return 1;
        case 2050:
            st16(ret, ldu16(s_ga + GA1280A_STATE.srcx));
            return 1;
        case 2306:
            st16(ret, ldu16(s_ga + GA1280A_STATE.srcy));
            return 1;
        case 2562:
            st16(ret, ldu16(s_ga + GA1280A_STATE.dstx));
            return 1;
        case 2818:
            st16(ret, ldu16(s_ga + GA1280A_STATE.dsty));
            return 1;
        case 4610:
            st16(ret, ldu16(s_ga + GA1280A_STATE.pmw));
            return 1;
        case 4866:
            st16(ret, ldu16(s_ga + GA1280A_STATE.pmh));
            return 1;
        case 5122:
            st16(ret, ldu16(s_ga + GA1280A_STATE.unknown_sel_14_off2));
            return 1;
        default:
            return 0;
        }
    }

    public static void write_cwb(int value) {
        st16(s_ga + GA1280A_STATE.cwb, value);
        switch (value & 0xf000) {
        case 0x0000:
            st16(s_ga + GA1280A_STATE.clip_sy, value & 0x0fff);
            break;
        case 0x1000:
            st16(s_ga + GA1280A_STATE.clip_sx, value & 0x0fff);
            break;
        case 0x2000:
            st16(s_ga + GA1280A_STATE.clip_ey, value & 0x0fff);
            break;
        case 0x3000:
            st16(s_ga + GA1280A_STATE.clip_ex, value & 0x0fff);
            break;
        case 0x4000:
            st8(s_ga + GA1280A_STATE.clip_enabled, (value & Ga1280adef_h.CLIP_CONTROL_ENABLE) != 0 ? 1 : 0);
            st8(s_ga + GA1280A_STATE.clip_outside, (value & Ga1280adef_h.CLIP_CONTROL_OUTSIDE) != 0 ? 1 : 0);
            break;
        default:
            break;
        }
    }

    public static int write_word(int selector, int offset, int value) {
        switch (selector << 8 | offset) {
        case 0:
            st16(s_ga + GA1280A_STATE.index, value);
            break;
        case 256:
            st16(s_ga + GA1280A_STATE.srw, value);
            break;
        case 512:
            st16(s_ga + GA1280A_STATE.srr, value);
            break;
        case 768:
            st16(s_ga + GA1280A_STATE.wpm, value);
            break;
        case 1280:
            st16(s_ga + GA1280A_STATE.wbm, value);
            break;
        case 1536:
            st8(s_ga + GA1280A_STATE.prs, value & 0xff);
            st8(s_ga + GA1280A_STATE.prs_high, value >> 8);
            break;
        case 1792:
            st8(s_ga + GA1280A_STATE.rpe, value & 0xff);
            st8(s_ga + GA1280A_STATE.rpe_high, value >> 8);
            break;
        case 2304:
            st16(s_ga + GA1280A_STATE.col, value);
            break;
        case 2816:
            write_tile_word(value);
            break;
        case 3328:
            st8(s_ga + GA1280A_STATE.rot, value & 0xff);
            st8(s_ga + GA1280A_STATE.rot_high, value >> 8);
            break;
        case 3584:
            st8(s_ga + GA1280A_STATE.mod1, value & 0xff);
            st8(s_ga + GA1280A_STATE.mod2, value >> 8);
            rebuild_mmio_cache();
            update_public_state();
            break;
        case 3840:
            st16(s_ga + GA1280A_STATE.unknown_sel_0f_off0, value);
            st64(s_ga + GA1280A_STATE.reset_unknown_write_count, ld64(s_ga + GA1280A_STATE.reset_unknown_write_count) + 1);
            break;
        case 4096:
            st16(s_ga + GA1280A_STATE.fcol, value);
            break;
        case 4608:
            st16(s_ga + GA1280A_STATE.bcol, value);
            break;
        case 5120:
            st8(s_ga + GA1280A_STATE.fmix, value & 0xff);
            st8(s_ga + GA1280A_STATE.bmix, value >> 8);
            break;
        case 5376:
            write_cwb(value);
            break;
        case 5632:
            write_wba1(value);
            break;
        case 5888:
            write_wba2(value);
            break;
        case 7168:
            st16(s_ga + GA1280A_STATE.system_register, value);
            break;
        case 7680:
            st8(s_ga + GA1280A_STATE.crtc_index, value & 0xff);
            write_crtc_data_low_byte(ldu8(s_ga + GA1280A_STATE.crtc_index) & 0x7f, value >> 8);
            break;
        case 7936:
            write_crtc_data_word(ldu8(s_ga + GA1280A_STATE.crtc_index) & 0x7f, value);
            break;
        case 258:
            st16(s_ga + GA1280A_STATE.errs, value);
            break;
        case 514:
            st16(s_ga + GA1280A_STATE.k1, value);
            break;
        case 770:
            st16(s_ga + GA1280A_STATE.k2, value);
            break;
        case 1026:
            st16(s_ga + GA1280A_STATE.opd1, value);
            break;
        case 1282:
            st16(s_ga + GA1280A_STATE.opd2, value);
            break;
        case 1538:
            st16(s_ga + GA1280A_STATE.lins, value);
            break;
        case 2050:
            st16(s_ga + GA1280A_STATE.srcx, value);
            break;
        case 2306:
            st16(s_ga + GA1280A_STATE.srcy, value);
            break;
        case 2562:
            st16(s_ga + GA1280A_STATE.dstx, value);
            break;
        case 2818:
            st16(s_ga + GA1280A_STATE.dsty, value);
            break;
        case 5122:
            write_rop_pattern_word(value);
            st64(s_ga + GA1280A_STATE.reset_unknown_write_count, ld64(s_ga + GA1280A_STATE.reset_unknown_write_count) + 1);
            break;
        case 4610:
            st16(s_ga + GA1280A_STATE.pmw, value);
            break;
        case 4866:
            st16(s_ga + GA1280A_STATE.pmh, value);
            break;
        case 7170:
            write_pdt_word(value);
            break;
        case 7426:
            st16(s_ga + GA1280A_STATE.ssv, value);
            break;
        case 7682:
            st16(s_ga + GA1280A_STATE.pop1, value);
            break;
        case 7938:
            st16(s_ga + GA1280A_STATE.pop2, value);
            execute_pop2(value);
            break;
        default:
            return 0;
        }
        st64(s_ga + GA1280A_STATE.register_write_count, ld64(s_ga + GA1280A_STATE.register_write_count) + 1);
        return 1;
    }

    public static int read_byte(int selector, int offset, int ret) {
        final int fp = enter(16);
        final int base_p = fp + 0;
        final int word_p = fp + 4;
        switch (selector << 8 | offset) {
        case 1536:
            st8(ret, ldu8(s_ga + GA1280A_STATE.prs));
            leave(fp + 16);
            return 1;
        case 1537:
            st8(ret, ldu8(s_ga + GA1280A_STATE.prs_high));
            leave(fp + 16);
            return 1;
        case 1792:
            st8(ret, ldu8(s_ga + GA1280A_STATE.rpe));
            leave(fp + 16);
            return 1;
        case 1793:
            st8(ret, ldu8(s_ga + GA1280A_STATE.rpe_high));
            leave(fp + 16);
            return 1;
        case 3328:
            st8(ret, ldu8(s_ga + GA1280A_STATE.rot));
            leave(fp + 16);
            return 1;
        case 3329:
            st8(ret, ldu8(s_ga + GA1280A_STATE.rot_high));
            leave(fp + 16);
            return 1;
        case 3584:
            st8(ret, ldu8(s_ga + GA1280A_STATE.mod1));
            leave(fp + 16);
            return 1;
        case 3585:
            st8(ret, ldu8(s_ga + GA1280A_STATE.mod2));
            leave(fp + 16);
            return 1;
        case 5120:
            st8(ret, ldu8(s_ga + GA1280A_STATE.fmix));
            leave(fp + 16);
            return 1;
        case 5121:
            st8(ret, ldu8(s_ga + GA1280A_STATE.bmix));
            leave(fp + 16);
            return 1;
        case 5632:
            st8(ret, ldu16(s_ga + GA1280A_STATE.wba1) & 0xff);
            leave(fp + 16);
            return 1;
        case 5633:
            st8(ret, ldu16(s_ga + GA1280A_STATE.wba1) >> 8);
            leave(fp + 16);
            return 1;
        case 6144:
            st8(ret, read_vdac_arw());
            leave(fp + 16);
            return 1;
        case 6145:
            st8(ret, ldu8(s_ga + GA1280A_STATE.vdac_rs));
            leave(fp + 16);
            return 1;
        case 6400:
            st8(ret, read_vdac_arr());
            leave(fp + 16);
            return 1;
        case 6656:
            st8(ret, read_vdac_cpr());
            leave(fp + 16);
            return 1;
        case 6912:
            st8(ret, read_vdac_msk());
            leave(fp + 16);
            return 1;
        case 7168:
            st8(ret, ldu16(s_ga + GA1280A_STATE.system_register) & 0xff);
            leave(fp + 16);
            return 1;
        case 7169:
            st8(ret, ldu8(s_ga + GA1280A_STATE.system_auxiliary_register));
            leave(fp + 16);
            return 1;
        case 7424:
            st8(ret, status_register());
            leave(fp + 16);
            return 1;
        case 7425:
            st8(ret, read_id_stream());
            leave(fp + 16);
            return 1;
        case 7680:
            st8(ret, ldu8(s_ga + GA1280A_STATE.crtc_index));
            leave(fp + 16);
            return 1;
        case 7936:
            st8(ret, crtc_data_word(ldu8(s_ga + GA1280A_STATE.crtc_index) & 0x7f) & 0xff);
            leave(fp + 16);
            return 1;
        default:
            if (word_base_offset(offset, base_p) == 0) {
                leave(fp + 16);
                return 0;
            }
            if (read_word(selector, ldu8(base_p), word_p) == 0) {
                leave(fp + 16);
                return 0;
            }
            st8(ret, is_high_byte_offset(offset) != 0 ? ldu16(word_p) >> 8 : ldu16(word_p) & 0xff);
            leave(fp + 16);
            return 1;
        }
    }

    public static int write_byte(int selector, int offset, int value) {
        final int fp = enter(16);
        final int base_p = fp + 0;
        final int previous_p = fp + 4;
        switch (selector << 8 | offset) {
        case 1536:
            st8(s_ga + GA1280A_STATE.prs, value);
            break;
        case 1537:
            st8(s_ga + GA1280A_STATE.prs_high, value);
            break;
        case 1792:
            st8(s_ga + GA1280A_STATE.rpe, value);
            break;
        case 1793:
            st8(s_ga + GA1280A_STATE.rpe_high, value);
            break;
        case 3328:
            st8(s_ga + GA1280A_STATE.rot, value);
            break;
        case 3329:
            st8(s_ga + GA1280A_STATE.rot_high, value);
            break;
        case 3584:
            st8(s_ga + GA1280A_STATE.mod1, value);
            rebuild_mmio_cache();
            update_public_state();
            break;
        case 3585:
            st8(s_ga + GA1280A_STATE.mod2, value);
            rebuild_mmio_cache();
            update_public_state();
            break;
        case 5120:
            st8(s_ga + GA1280A_STATE.fmix, value);
            break;
        case 5121:
            st8(s_ga + GA1280A_STATE.bmix, value);
            break;
        case 5632:
            write_wba1(ldu16(s_ga + GA1280A_STATE.wba1) & 0xff00 | value);
            break;
        case 5633:
            write_wba1(ldu16(s_ga + GA1280A_STATE.wba1) & 0x00ff | value << 8);
            break;
        case 6144:
            write_vdac_arw(value);
            st64(s_ga + GA1280A_STATE.ramdac_write_count, ld64(s_ga + GA1280A_STATE.ramdac_write_count) + 1);
            break;
        case 6145:
            write_vdac_rs(value);
            st64(s_ga + GA1280A_STATE.ramdac_write_count, ld64(s_ga + GA1280A_STATE.ramdac_write_count) + 1);
            break;
        case 6400:
            write_vdac_arr(value);
            st64(s_ga + GA1280A_STATE.ramdac_write_count, ld64(s_ga + GA1280A_STATE.ramdac_write_count) + 1);
            break;
        case 6656:
            write_vdac_cpr(value);
            st64(s_ga + GA1280A_STATE.ramdac_write_count, ld64(s_ga + GA1280A_STATE.ramdac_write_count) + 1);
            break;
        case 6912:
            write_vdac_msk(value);
            st64(s_ga + GA1280A_STATE.ramdac_write_count, ld64(s_ga + GA1280A_STATE.ramdac_write_count) + 1);
            break;
        case 7168:
            st16(s_ga + GA1280A_STATE.system_register, ldu16(s_ga + GA1280A_STATE.system_register) & 0xff00 | value);
            observe_full_color_helper_write(selector, offset, value);
            break;
        case 7169:
            st8(s_ga + GA1280A_STATE.system_auxiliary_register, value);
            break;
        case 7170:
            st8(s_ga + GA1280A_STATE.pdt_write_low, value);
            st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 1);
            st16(s_ga + GA1280A_STATE.pdt, ldu16(s_ga + GA1280A_STATE.pdt) & 0xff00 | value);
            st16(s_ga + GA1280A_STATE.pdt_latch, ldu16(s_ga + GA1280A_STATE.pdt));
            st8(s_ga + GA1280A_STATE.pdt_read_phase, 0);
            break;
        case 7171:
            {
                int word = 0;
                if (ldu8(s_ga + GA1280A_STATE.pdt_write_low_valid) != 0) {
                    word = ldu8(s_ga + GA1280A_STATE.pdt_write_low) | value << 8;
                } else {
                    word = ldu16(s_ga + GA1280A_STATE.pdt) & 0x00ff | value << 8;
                }
                write_pdt_word(word);
                break;
            }
        case 7424:
            leave(fp + 16);
            return 0;
        case 7680:
            st8(s_ga + GA1280A_STATE.crtc_index, value);
            break;
        case 7936:
            write_crtc_data_low_byte(ldu8(s_ga + GA1280A_STATE.crtc_index) & 0x7f, value);
            break;
        case 5122:
            write_rop_pattern_byte(value);
            break;
        case 5378:
            reset_rop_pattern_stream(0);
            break;
        default:
            if (word_base_offset(offset, base_p) == 0) {
                leave(fp + 16);
                return 0;
            }
            if (read_word(selector, ldu8(base_p), previous_p) == 0) {
                leave(fp + 16);
                return 0;
            }
            if (is_high_byte_offset(offset) != 0) {
                st16(previous_p, ldu16(previous_p) & 0x00ff | value << 8);
            } else {
                st16(previous_p, ldu16(previous_p) & 0xff00 | value);
            }
            return leave(fp + 16, write_word(selector, ldu8(base_p), ldu16(previous_p)));
        }
        st64(s_ga + GA1280A_STATE.register_write_count, ld64(s_ga + GA1280A_STATE.register_write_count) + 1);
        leave(fp + 16);
        return 1;
    }

    public static int pixel_map_width() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
            return ld32(s_ga + GA1280A_STATE.active_width);
        }
        return ldu16(s_ga + GA1280A_STATE.pmw) != 0 ? clampu32(ldu16(s_ga + GA1280A_STATE.pmw) + 1, 1, Ga1280adef_h.GA1280_MAX_PIXEL_MAP_WIDTH) : ld32(s_ga + GA1280A_STATE.active_width);
    }

    public static int pixel_map_height() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
            return ld32(s_ga + GA1280A_STATE.active_height);
        }
        return ldu16(s_ga + GA1280A_STATE.pmh) != 0 ? clampu32(ldu16(s_ga + GA1280A_STATE.pmh) + 1, 1, Ga1280adef_h.GA1280_MAX_PIXEL_MAP_HEIGHT) : ld32(s_ga + GA1280A_STATE.active_height);
    }

    public static int bytes_per_pixel() {
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            return 2;
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            return 3;
        case Ga1280adef_h.PLANE_INDEXED8:
        default:
            return 1;
        }
    }

    public static int packed_stride() {
        return pixel_map_width() * bytes_per_pixel();
    }

    public static int packed_pixel_offset(int x, int y, int offset) {
        if (Integer.compareUnsigned(x, pixel_map_width()) >= 0 || Integer.compareUnsigned(y, pixel_map_height()) >= 0) {
            return 0;
        }
        int bpp = bytes_per_pixel();
        long off = (y & 0xffffffffL) * (packed_stride() & 0xffffffffL) + (x & 0xffffffffL) * (bpp & 0xffffffffL);
        if (Long.compareUnsigned(off + (bpp & 0xffffffffL), (long) Ga1280adef_h.GA1280_VRAM_BYTES) > 0) {
            return 0;
        }
        st32(offset, (int) off);
        return 1;
    }

    public static int read_packed_pixel(int x, int y) {
        final int fp = enter(16);
        final int off_p = fp + 0;
        if (packed_pixel_offset(x, y, off_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            return leave(fp + 16, ldu8(s_ga + GA1280A_STATE.vram + ld32(off_p)) | ldu8(s_ga + GA1280A_STATE.vram + (ld32(off_p) + 1)) << 8);
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            return leave(fp + 16, ldu8(s_ga + GA1280A_STATE.vram + ld32(off_p)) | ldu8(s_ga + GA1280A_STATE.vram + (ld32(off_p) + 1)) << 8 | ldu8(s_ga + GA1280A_STATE.vram + (ld32(off_p) + 2)) << 16);
        case Ga1280adef_h.PLANE_INDEXED8:
        default:
            return leave(fp + 16, ldu8(s_ga + GA1280A_STATE.vram + ld32(off_p)));
        }
    }

    public static int read_packed_pixel_checked(int x, int y, int color) {
        final int fp = enter(16);
        final int off_p = fp + 0;
        if (packed_pixel_offset(x, y, off_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        st32(color, read_packed_pixel(x, y));
        leave(fp + 16);
        return 1;
    }

    public static void write_packed_pixel(int x, int y, int color) {
        final int fp = enter(16);
        final int off_p = fp + 0;
        if (packed_pixel_offset(x, y, off_p) == 0) {
            leave(fp + 16);
            return;
        }
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            st8(s_ga + GA1280A_STATE.vram + ld32(off_p), color & 0xff);
            st8(s_ga + GA1280A_STATE.vram + (ld32(off_p) + 1), color >>> 8 & 0xff);
            break;
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            st8(s_ga + GA1280A_STATE.vram + ld32(off_p), color & 0xff);
            st8(s_ga + GA1280A_STATE.vram + (ld32(off_p) + 1), color >>> 8 & 0xff);
            st8(s_ga + GA1280A_STATE.vram + (ld32(off_p) + 2), color >>> 16 & 0xff);
            break;
        case Ga1280adef_h.PLANE_INDEXED8:
        default:
            st8(s_ga + GA1280A_STATE.vram + ld32(off_p), color & 0xff);
            break;
        }
        mark_updated();
        leave(fp + 16);
    }

    public static int display_start() {
        return ldu16(s_ga + GA1280A_STATE.crtc_registers + 96) & 0xff | (ldu16(s_ga + GA1280A_STATE.crtc_registers + 98) & 0xff) << 8 | (ldu16(s_ga + GA1280A_STATE.crtc_registers + 100) & 0xff) << 16;
    }

    public static int display_pixels_per_crtc_unit() {
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_INDEXED8:
            return 4;
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            return 2;
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            return 1;
        default:
            return 1;
        }
    }

    public static int horizontal_pixels_per_crtc_unit() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
            return 4;
        }
        return ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8 ? 16 : 8;
    }

    public static void update_dimensions_from_crtc() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
            st32(s_ga + GA1280A_STATE.active_width, Ga1280adef_h.FULL_COLOR_WIDTH);
            st32(s_ga + GA1280A_STATE.active_height, Ga1280adef_h.FULL_COLOR_HEIGHT);
            update_public_state();
            return;
        }
        int width = (ldu16(s_ga + GA1280A_STATE.crtc_registers + 4) + 1) * horizontal_pixels_per_crtc_unit();
        int height = ldu16(s_ga + GA1280A_STATE.crtc_registers + 36) + 1;
        if (ldu16(s_ga + GA1280A_STATE.crtc_registers + 4) != 0) {
            st32(s_ga + GA1280A_STATE.active_width, clampu32(width, 1, Ga1280adef_h.GA1280_MAX_VISIBLE_WIDTH));
        }
        if (ldu16(s_ga + GA1280A_STATE.crtc_registers + 36) != 0) {
            st32(s_ga + GA1280A_STATE.active_height, clampu32(height, 1, Ga1280adef_h.GA1280_MAX_VISIBLE_HEIGHT));
        }
        update_public_state();
    }

    public static void update_plane_mode_after_vdac_index_write(int value) {
        if (crtc_matches_full_color_mode() != 0) {
            enter_full_color_mode();
            return;
        }
        if (ldu8(s_ga + GA1280A_STATE.vdac_rs) != 2) {
            return;
        }
        if (value == 0x38) {
            st32(s_ga + GA1280A_STATE.plane_mode, Ga1280adef_h.PLANE_DIRECTCOLOR16);
            st8(s_ga + GA1280A_STATE.indexed8_high_color_mode, 0);
            update_dimensions_from_crtc();
        } else if (value == 0x48) {
            st32(s_ga + GA1280A_STATE.plane_mode, Ga1280adef_h.PLANE_INDEXED8);
            st8(s_ga + GA1280A_STATE.indexed8_high_color_mode, 1);
            update_dimensions_from_crtc();
        }
    }

    public static void update_plane_mode_after_vdac_mask_write(int arg0) {
        if (crtc_matches_full_color_mode() != 0) {
            enter_full_color_mode();
        }
    }

    public static int raster_line_checked(int start, int line_offset, int line) {
        int height = pixel_map_height();
        if (height == 0) {
            return 0;
        }
        if (Integer.compareUnsigned(ld32(s_ga + GA1280A_STATE.active_width), 1024) > 0) {
            // 1280x1024は折り返す（根拠なし）
            st32(line, Integer.remainderUnsigned(start + line_offset, height));
        } else {
            int y = start + line_offset;
            if (Integer.compareUnsigned(y, height) >= 0) {
                return 0;
            }
            st32(line, y);
        }
        return 1;
    }

    public static int host_bytes_per_line() {
        return divceil(pixel_map_width(), 8);
    }

    public static int host_window_position(int offset, int start_line, int line, int byte_in_line) {
        int bpl = host_bytes_per_line();
        if (bpl == 0) {
            return 0;
        }
        if (raster_line_checked(start_line, Integer.divideUnsigned(offset, bpl), line) == 0) {
            return 0;
        }
        st32(byte_in_line, Integer.remainderUnsigned(offset, bpl));
        return 1;
    }

    public static int active_plane_count() {
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            return 16;
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            return 24;
        case Ga1280adef_h.PLANE_INDEXED8:
        default:
            return 8;
        }
    }

    public static int indexed8_high_color_context() {
        return ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8 && ldu8(s_ga + GA1280A_STATE.indexed8_high_color_mode) != 0 ? 1 : 0;
    }

    public static int indexed8_linear_window_selected() {
        return indexed8_high_color_context() != 0 && window_size_from(ldu16(s_ga + GA1280A_STATE.wba1)) == Ga1280adef_h.WINSIZE_DISABLED && window_size_from(ldu16(s_ga + GA1280A_STATE.wba2)) != Ga1280adef_h.WINSIZE_DISABLED ? 1 : 0;
    }

    public static int indexed8_plane_page_context() {
        return ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8 && ldu8(s_ga + GA1280A_STATE.indexed8_high_color_mode) == 0 ? 1 : 0;
    }

    public static int indexed8_16_color_context() {
        return indexed8_plane_page_context() != 0 && ldu8(s_ga + GA1280A_STATE.vdac_mask) == 0x0f ? 1 : 0;
    }

    public static int lowbit_shift(int mask) {
        int shift = 0;
        if (mask == 0) {
            return 0;
        }
        while ((mask >>> shift & 1) == 0 && Integer.compareUnsigned(shift, 31) < 0) {
            shift++;
        }
        return shift;
    }

    public static int logical_mask_from_plane_mask(int plane_mask) {
        if (plane_mask == 0) {
            return 0;
        }
        if (indexed8_plane_page_context() == 0) {
            return plane_mask;
        }
        if ((plane_mask & 0xff) == 0xff) {
            return 0xff;
        }
        return plane_mask >>> lowbit_shift(plane_mask) & 0xff;
    }

    public static int pack_color_to_plane_mask(int color, int plane_mask) {
        if (plane_mask == 0) {
            return 0;
        }
        if (indexed8_plane_page_context() != 0 && (plane_mask & 0xff) != 0xff) {
            int shift = lowbit_shift(plane_mask);
            int logical_mask = logical_mask_from_plane_mask(plane_mask);
            return (color & logical_mask) << shift;
        }
        return color & plane_mask;
    }

    public static int unpack_color_from_plane_mask(int pixel, int plane_mask) {
        if (plane_mask == 0) {
            return 0;
        }
        if (indexed8_plane_page_context() != 0 && (plane_mask & 0xff) != 0xff) {
            return (pixel & plane_mask) >>> lowbit_shift(plane_mask);
        }
        return pixel & plane_mask;
    }

    public static int active_read_plane_mask() {
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_INDEXED8:
            return ldu8(s_ga + GA1280A_STATE.rpe);
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
        case Ga1280adef_h.PLANE_FULLCOLOR24:
        default:
            return ldu8(s_ga + GA1280A_STATE.rpe) | ldu8(s_ga + GA1280A_STATE.rpe_high) << 8;
        }
    }

    public static int active_write_plane_mask() {
        if ((ldu8(s_ga + GA1280A_STATE.prs) & 0x80) != 0) {
            int plane = ldu8(s_ga + GA1280A_STATE.prs) & 0x0f;
            return Integer.compareUnsigned(plane, active_plane_count()) < 0 ? 1 << plane : 0;
        }
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_INDEXED8:
            if (indexed8_linear_window_selected() != 0) {
                return 0x00ff;
            }
            return ldu16(s_ga + GA1280A_STATE.wpm) & 0x00ff;
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            return ldu16(s_ga + GA1280A_STATE.wpm);
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            return ldu16(s_ga + GA1280A_STATE.wpm) | 0xff0000;
        default:
            return ldu16(s_ga + GA1280A_STATE.wpm);
        }
    }

    public static int vram_read_plane_byte(int plane, int line, int byte_in_line, int ret) {
        if (plane < 0 || plane >= active_plane_count() || Integer.compareUnsigned(line, pixel_map_height()) >= 0) {
            return 0;
        }
        int x_base = byte_in_line * 8;
        if (Integer.compareUnsigned(x_base, pixel_map_width()) >= 0) {
            return 0;
        }
        int plane_bit = 1 << plane;
        int result = 0;
        for (int bit_index = 0; Integer.compareUnsigned(bit_index, 8) < 0; bit_index++) {
            int x = x_base + bit_index;
            if (Integer.compareUnsigned(x, pixel_map_width()) >= 0) {
                break;
            }
            if ((read_packed_pixel(x, line) & plane_bit) != 0) {
                result = result | 0x80 >> bit_index & 0xff;
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8 * 16);
        st8(ret, result);
        return 1;
    }

    public static void vram_write_plane_byte_masked(int plane, int line, int byte_in_line, int value, int bit_mask) {
        if (plane < 0 || plane >= active_plane_count() || Integer.compareUnsigned(line, pixel_map_height()) >= 0) {
            return;
        }
        int x_base = byte_in_line * 8;
        if (Integer.compareUnsigned(x_base, pixel_map_width()) >= 0) {
            return;
        }
        int plane_bit = 1 << plane;
        for (int bit_index = 0; Integer.compareUnsigned(bit_index, 8) < 0; bit_index++) {
            int bit = 0x80 >> bit_index & 0xff;
            if ((bit_mask & bit) == 0) {
                continue;
            }
            int x = x_base + bit_index;
            if (Integer.compareUnsigned(x, pixel_map_width()) >= 0) {
                break;
            }
            int pixel = read_packed_pixel(x, line);
            if ((value & bit) != 0) {
                pixel |= plane_bit;
            } else {
                pixel &= ~plane_bit;
            }
            write_packed_pixel(x, line, pixel);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8 * 16);
    }

    public static int uses_packed_host_pixels() {
        if (ldu8(s_ga + GA1280A_STATE.mod1) != 0 || ldu16(s_ga + GA1280A_STATE.wbm) != 0xffff) {
            return 0;
        }
        return ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24 && ldu16(s_ga + GA1280A_STATE.wpm) == 0xffff ? 1 : 0;
    }

    public static int uses_packed_indexed_host_pixels() {
        if (indexed8_linear_window_selected() == 0) {
            return 0;
        }
        if (ldu16(s_ga + GA1280A_STATE.wbm) != 0xffff) {
            return 0;
        }
        if ((ldu16(s_ga + GA1280A_STATE.wpm) & 0x00ff) != 0x00ff) {
            return 0;
        }
        return 1;
    }

    public static int uses_packed_indexed_host_read_pixels() {
        return indexed8_linear_window_selected();
    }

    public static int uses_packed_direct16_host_pixels() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) != Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            return 0;
        }
        if (ldu16(s_ga + GA1280A_STATE.wbm) != 0xffff) {
            return 0;
        }
        if (ldu16(s_ga + GA1280A_STATE.wpm) != 0xffff) {
            return 0;
        }
        if (window_size_from(ldu16(s_ga + GA1280A_STATE.wba1)) != Ga1280adef_h.WINSIZE_DISABLED) {
            return 0;
        }
        if (window_size_from(ldu16(s_ga + GA1280A_STATE.wba2)) == Ga1280adef_h.WINSIZE_DISABLED) {
            return 0;
        }
        if (ldu8(s_ga + GA1280A_STATE.mod1) == 0) {
            return 1;
        }
        if (ldu8(s_ga + GA1280A_STATE.mod1) == Ga1280adef_h.HOST_WRITE_PIXEL_MASK_MODE) {
            return 1;
        }
        return 0;
    }

    public static int uses_packed_direct16_host_read_pixels() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) != Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            return 0;
        }
        if (window_size_from(ldu16(s_ga + GA1280A_STATE.wba1)) != Ga1280adef_h.WINSIZE_DISABLED) {
            return 0;
        }
        if (window_size_from(ldu16(s_ga + GA1280A_STATE.wba2)) == Ga1280adef_h.WINSIZE_DISABLED) {
            return 0;
        }
        return 1;
    }

    public static int packed_indexed_position(int offset, int start, int x, int y) {
        int width = pixel_map_width();
        if (width == 0) {
            return 0;
        }
        st32(x, Integer.remainderUnsigned(offset, width));
        return raster_line_checked(start, Integer.divideUnsigned(offset, width), y);
    }

    public static int packed_direct16_position(int offset, int start, int x, int y, int component) {
        int width = pixel_map_width();
        if (width == 0) {
            return 0;
        }
        int pixel_offset = Integer.divideUnsigned(offset, 2);
        st32(x, Integer.remainderUnsigned(pixel_offset, width));
        st32(component, offset & 1);
        return raster_line_checked(start, Integer.divideUnsigned(pixel_offset, width), y);
    }

    public static int packed_full_color_position(int offset, int start, int x, int y, int component) {
        int width = pixel_map_width();
        if (width == 0) {
            return 0;
        }
        int pixel_offset = Integer.divideUnsigned(offset, 3);
        st32(x, Integer.remainderUnsigned(pixel_offset, width));
        st32(component, Integer.remainderUnsigned(offset, 3));
        return raster_line_checked(start, Integer.divideUnsigned(pixel_offset, width), y);
    }

    public static int flat_aperture_position(int start, int offset, int bpp, int x, int y, int component) {
        int width = pixel_map_width();
        if (width == 0 || bpp == 0) {
            return 0;
        }
        int pixel_offset = Integer.divideUnsigned(offset, bpp);
        st32(x, Integer.remainderUnsigned(pixel_offset, width));
        st32(component, Integer.remainderUnsigned(offset, bpp));
        return raster_line_checked(start, Integer.divideUnsigned(pixel_offset, width), y);
    }

    public static int flat_window_size() {
        return ld32(s_mmio + GA1280A_MMIOCache.flat_window_bytes);
    }

    public static int host_window_read_packed_direct16(int offset) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        final int component_p = fp + 8;
        if (packed_direct16_position(offset, ldu16(s_ga + GA1280A_STATE.srr), x_p, y_p, component_p) == 0) {
            leave(fp + 16);
            return 0xff;
        }
        int color = read_packed_pixel(ld32(x_p), ld32(y_p));
        return leave(fp + 16, ld32(component_p) == 0 ? color & 0xff : color >>> 8 & 0xff);
    }

    public static void host_window_write_packed_direct16(int offset, int value) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        final int component_p = fp + 8;
        if (packed_direct16_position(offset, ldu16(s_ga + GA1280A_STATE.srw), x_p, y_p, component_p) == 0) {
            leave(fp + 16);
            return;
        }
        int color = read_packed_pixel(ld32(x_p), ld32(y_p));
        if (ld32(component_p) == 0) {
            color = color & 0xff00 | value;
        } else {
            color = color & 0x00ff | value << 8;
        }
        write_packed_pixel(ld32(x_p), ld32(y_p), color);
        leave(fp + 16);
    }

    public static int host_window_read_packed_full_color(int offset) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        final int component_p = fp + 8;
        if (packed_full_color_position(offset, ldu16(s_ga + GA1280A_STATE.srr), x_p, y_p, component_p) == 0) {
            leave(fp + 16);
            return 0xff;
        }
        int color = read_packed_pixel(ld32(x_p), ld32(y_p));
        if (ld32(component_p) == 0) {
            return leave(fp + 16, color >>> 16 & 0xff);
        }
        if (ld32(component_p) == 1) {
            return leave(fp + 16, color >>> 8 & 0xff);
        }
        return leave(fp + 16, color & 0xff);
    }

    public static void host_window_write_packed_full_color(int offset, int value) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        final int component_p = fp + 8;
        if (packed_full_color_position(offset, ldu16(s_ga + GA1280A_STATE.srw), x_p, y_p, component_p) == 0) {
            leave(fp + 16);
            return;
        }
        int color = read_packed_pixel(ld32(x_p), ld32(y_p));
        if (ld32(component_p) == 0) {
            color = color & 0x00ffff | value << 16;
        } else if (ld32(component_p) == 1) {
            color = color & 0xff00ff | value << 8;
        } else {
            color = color & 0xffff00 | value;
        }
        write_packed_pixel(ld32(x_p), ld32(y_p), color & 0x00ffffff);
        leave(fp + 16);
    }

    public static int host_window_read_packed_indexed(int offset) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        if (packed_indexed_position(offset, ldu16(s_ga + GA1280A_STATE.srr), x_p, y_p) == 0) {
            leave(fp + 16);
            return 0xff;
        }
        return leave(fp + 16, read_packed_pixel(ld32(x_p), ld32(y_p)) & 0xff);
    }

    public static void host_window_write_packed_indexed(int offset, int palette_index) {
        final int fp = enter(16);
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        if (packed_indexed_position(offset, ldu16(s_ga + GA1280A_STATE.srw), x_p, y_p) == 0) {
            leave(fp + 16);
            return;
        }
        write_packed_pixel(ld32(x_p), ld32(y_p), palette_index);
        leave(fp + 16);
    }

    public static void host_window_rotate_word(int offset) {
        final int fp = enter(16);
        if ((offset & 1) != 0) {
            leave(fp + 16);
            return;
        }
        final int line_p = fp + 0;
        final int byte_in_line_p = fp + 4;
        if (host_window_position(offset, ldu16(s_ga + GA1280A_STATE.srw), line_p, byte_in_line_p) == 0) {
            leave(fp + 16);
            return;
        }
        st32(byte_in_line_p, ld32(byte_in_line_p) & ~1);
        int low_mask = ldu16(s_ga + GA1280A_STATE.wbm) & 0xff;
        int high_mask = ldu16(s_ga + GA1280A_STATE.wbm) >> 8;
        if (low_mask == 0 && high_mask == 0) {
            leave(fp + 16);
            return;
        }
        int plane_mask = active_write_plane_mask();
        int rotate_count = ldu8(s_ga + GA1280A_STATE.rot) & 0x0f;
        for (int plane = 0; plane < active_plane_count(); plane++) {
            if ((plane_mask & 1 << plane) == 0) {
                continue;
            }
            final int low_p = fp + 8;
            st8(low_p, 0);
            final int high_p = fp + 12;
            st8(high_p, 0);
            vram_read_plane_byte(plane, ld32(line_p), ld32(byte_in_line_p), low_p);
            vram_read_plane_byte(plane, ld32(line_p), ld32(byte_in_line_p) + 1, high_p);
            int word = ldu8(low_p) | ldu8(high_p) << 8;
            int rotated = (word << rotate_count | word >> 16 - rotate_count) & 0xffff;
            vram_write_plane_byte_masked(plane, ld32(line_p), ld32(byte_in_line_p), rotated & 0xff, low_mask);
            vram_write_plane_byte_masked(plane, ld32(line_p), ld32(byte_in_line_p) + 1, rotated >> 8, high_mask);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - active_plane_count() * 16);
        leave(fp + 16);
    }

    public static void host_window_write_raw(int line, int byte_in_line, int value, int bit_mask) {
        int plane_mask = active_write_plane_mask();
        for (int plane = 0; plane < active_plane_count(); plane++) {
            if ((plane_mask & 1 << plane) == 0) {
                continue;
            }
            vram_write_plane_byte_masked(plane, line, byte_in_line, value, bit_mask);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - active_plane_count() * 16);
    }

    public static void host_window_write_color_expand(int line, int byte_in_line, int source_bits, int bit_mask) {
        int x_base = byte_in_line * 8;
        for (int bit_index = 0; Integer.compareUnsigned(bit_index, 8) < 0; bit_index++) {
            int bit = 0x80 >> bit_index & 0xff;
            if ((bit_mask & bit) == 0) {
                continue;
            }
            int color = ldu16((source_bits & bit) != 0 ? s_ga + GA1280A_STATE.fcol : s_ga + GA1280A_STATE.bcol);
            int mix = ldu8((source_bits & bit) != 0 ? s_ga + GA1280A_STATE.fmix : s_ga + GA1280A_STATE.bmix);
            write_pixel_rop(x_base + bit_index, line, color, mix);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8 * 16);
    }

    public static int host_window_read_pixel_mask(int line, int byte_in_line) {
        final int fp = enter(16);
        int plane_mask = active_read_plane_mask();
        if (plane_mask == 0) {
            final int ret_p = fp + 0;
            return leave(fp + 16, vram_read_plane_byte(ldu8(s_ga + GA1280A_STATE.prs) & 0x0f, line, byte_in_line, ret_p) != 0 ? ldu8(ret_p) : 0xff);
        }
        int value = 0;
        for (int plane = 0; plane < active_plane_count(); plane++) {
            if ((plane_mask & 1 << plane) == 0) {
                continue;
            }
            final int b_p = fp + 4;
            st8(b_p, 0);
            vram_read_plane_byte(plane, line, byte_in_line, b_p);
            value = value | ldu8(b_p);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - active_plane_count() * 16);
        leave(fp + 16);
        return value;
    }

    public static void host_window_write_pixel_mask(int line, int byte_in_line, int pixel_mask) {
        if (pixel_mask == 0) {
            return;
        }
        int plane_mask = active_write_plane_mask();
        int color = ldu16(s_ga + GA1280A_STATE.col);
        for (int plane = 0; plane < active_plane_count(); plane++) {
            if ((plane_mask & 1 << plane) == 0) {
                continue;
            }
            int value = (color & 1 << plane) != 0 ? 0xff : 0;
            vram_write_plane_byte_masked(plane, line, byte_in_line, value, pixel_mask);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - active_plane_count() * 16);
    }

    public static int host_window_read(int offset) {
        final int fp = enter(16);
        if (uses_packed_host_pixels() != 0) {
            if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
                return leave(fp + 16, host_window_read_packed_full_color(offset));
            }
        }
        if (uses_packed_indexed_host_read_pixels() != 0) {
            return leave(fp + 16, host_window_read_packed_indexed(offset));
        }
        if (uses_packed_direct16_host_read_pixels() != 0) {
            return leave(fp + 16, host_window_read_packed_direct16(offset));
        }
        final int line_p = fp + 0;
        final int byte_in_line_p = fp + 4;
        if (host_window_position(offset, ldu16(s_ga + GA1280A_STATE.srr), line_p, byte_in_line_p) == 0) {
            leave(fp + 16);
            return 0xff;
        }
        if (ldu8(s_ga + GA1280A_STATE.mod1) == Ga1280adef_h.HOST_WRITE_PIXEL_MASK_MODE) {
            return leave(fp + 16, host_window_read_pixel_mask(ld32(line_p), ld32(byte_in_line_p)));
        }
        final int ret_p = fp + 8;
        return leave(fp + 16, vram_read_plane_byte(ldu8(s_ga + GA1280A_STATE.prs) & 0x0f, ld32(line_p), ld32(byte_in_line_p), ret_p) != 0 ? ldu8(ret_p) : 0xff);
    }

    public static void host_window_write_data(int offset, int value) {
        final int fp = enter(16);
        st64(s_ga + GA1280A_STATE.host_window_write_count, ld64(s_ga + GA1280A_STATE.host_window_write_count) + 1);
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) == Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            consume_image_restore_byte(value);
            leave(fp + 16);
            return;
        }
        if (uses_packed_host_pixels() != 0) {
            if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
                host_window_write_packed_full_color(offset, value);
            }
            leave(fp + 16);
            return;
        }
        if (uses_packed_indexed_host_pixels() != 0) {
            host_window_write_packed_indexed(offset, value);
            leave(fp + 16);
            return;
        }
        if (uses_packed_direct16_host_pixels() != 0) {
            host_window_write_packed_direct16(offset, value);
            leave(fp + 16);
            return;
        }
        if (ldu8(s_ga + GA1280A_STATE.mod1) == Ga1280adef_h.HOST_WRITE_ROTATE_WORD_MODE) {
            host_window_rotate_word(offset);
            leave(fp + 16);
            return;
        }
        final int line_p = fp + 0;
        final int byte_in_line_p = fp + 4;
        if (host_window_position(offset, ldu16(s_ga + GA1280A_STATE.srw), line_p, byte_in_line_p) == 0) {
            leave(fp + 16);
            return;
        }
        int bit_mask = (ld32(byte_in_line_p) & 1) != 0 ? ldu16(s_ga + GA1280A_STATE.wbm) >> 8 : ldu16(s_ga + GA1280A_STATE.wbm) & 0xff;
        if (bit_mask == 0) {
            leave(fp + 16);
            return;
        }
        if (ldu8(s_ga + GA1280A_STATE.mod1) == Ga1280adef_h.HOST_WRITE_PIXEL_MASK_MODE) {
            host_window_write_pixel_mask(ld32(line_p), ld32(byte_in_line_p), value & bit_mask);
        } else if (ldu8(s_ga + GA1280A_STATE.mod1) == Ga1280adef_h.HOST_WRITE_COLOR_EXPAND_MODE) {
            host_window_write_color_expand(ld32(line_p), ld32(byte_in_line_p), value, bit_mask);
        } else {
            host_window_write_raw(ld32(line_p), ld32(byte_in_line_p), value, bit_mask);
        }
        leave(fp + 16);
    }

    public static void host_window_write(int offset, int value) {
        if (mapped_register_write_byte(offset, value) != 0) {
            return;
        }
        host_window_write_data(offset, value);
    }

    public static int flat_aperture_read_byte_at_offset(int offset) {
        final int fp = enter(32);
        int fsize = flat_window_size();
        if (fsize != 0) {
            if (Integer.compareUnsigned(offset, fsize) >= 0) {
                leave(fp + 32);
                return 0xff;
            }
            final int regv_p = fp + 0;
            if (mapped_register_read_byte(offset, regv_p) != 0) {
                return leave(fp + 32, ldu8(regv_p));
            }
            return leave(fp + 32, host_window_read(offset));
        }
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8) {
            final int x_p = fp + 4;
            final int y_p = fp + 8;
            final int comp_p = fp + 12;
            if (flat_aperture_position(ldu16(s_ga + GA1280A_STATE.srr), offset, 1, x_p, y_p, comp_p) == 0) {
                leave(fp + 32);
                return 0xff;
            }
            return leave(fp + 32, read_pixel_color(ld32(x_p), ld32(y_p)) & 0xff);
        }
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            final int x_p = fp + 16;
            final int y_p = fp + 20;
            final int comp_p = fp + 24;
            if (flat_aperture_position(ldu16(s_ga + GA1280A_STATE.srr), offset, 2, x_p, y_p, comp_p) == 0) {
                leave(fp + 32);
                return 0xff;
            }
            int color = read_pixel_color(ld32(x_p), ld32(y_p)) & 0xffff;
            return leave(fp + 32, ld32(comp_p) == 0 ? color & 0xff : color >> 8);
        }
        return leave(fp + 32, host_window_read_packed_full_color(offset));
    }

    public static void flat_aperture_write_byte_at_offset(int offset, int value) {
        final int fp = enter(32);
        st64(s_ga + GA1280A_STATE.flat_aperture_write_count, ld64(s_ga + GA1280A_STATE.flat_aperture_write_count) + 1);
        int fsize = flat_window_size();
        if (fsize != 0) {
            if (Integer.compareUnsigned(offset, fsize) < 0) {
                host_window_write(offset, value);
            }
            leave(fp + 32);
            return;
        }
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) == Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            consume_image_restore_byte(value);
            leave(fp + 32);
            return;
        }
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8) {
            final int x_p = fp + 0;
            final int y_p = fp + 4;
            final int comp_p = fp + 8;
            if (flat_aperture_position(ldu16(s_ga + GA1280A_STATE.srw), offset, 1, x_p, y_p, comp_p) == 0) {
                leave(fp + 32);
                return;
            }
            write_pixel_mixed(ld32(x_p), ld32(y_p), value, Ga1280adef_h.PIXEL_MIX_SOURCE);
        } else if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            final int x_p = fp + 12;
            final int y_p = fp + 16;
            final int comp_p = fp + 20;
            if (flat_aperture_position(ldu16(s_ga + GA1280A_STATE.srw), offset, 2, x_p, y_p, comp_p) == 0) {
                leave(fp + 32);
                return;
            }
            int color = read_pixel_color(ld32(x_p), ld32(y_p));
            if (ld32(comp_p) == 0) {
                color = color & 0xff00 | value;
            } else {
                color = color & 0x00ff | value << 8;
            }
            write_pixel_mixed(ld32(x_p), ld32(y_p), color, Ga1280adef_h.PIXEL_MIX_SOURCE);
        } else {
            host_window_write_packed_full_color(offset, value);
        }
        leave(fp + 32);
    }

    public static int flat_aperture_read_word_at_offset(int offset) {
        final int fp = enter(16);
        int fsize = flat_window_size();
        if (fsize != 0) {
            if (Integer.compareUnsigned(offset + 1, fsize) >= 0) {
                leave(fp + 16);
                return 0xffff;
            }
            final int value_p = fp + 0;
            if (mapped_register_read_word(offset, value_p) != 0) {
                return leave(fp + 16, ldu16(value_p));
            }
        }
        return leave(fp + 16, flat_aperture_read_byte_at_offset(offset) | flat_aperture_read_byte_at_offset(offset + 1) << 8);
    }

    public static void flat_aperture_write_word_at_offset(int offset, int value) {
        int fsize = flat_window_size();
        if (fsize != 0) {
            st64(s_ga + GA1280A_STATE.flat_aperture_write_count, ld64(s_ga + GA1280A_STATE.flat_aperture_write_count) + 2L);
            if (Integer.compareUnsigned(offset + 1, fsize) >= 0) {
                return;
            }
            if (mapped_register_write_word(offset, value) != 0) {
                return;
            }
            host_window_write(offset, value & 0xff);
            host_window_write(offset + 1, value >> 8);
            return;
        }
        flat_aperture_write_byte_at_offset(offset, value & 0xff);
        flat_aperture_write_byte_at_offset(offset + 1, value >> 8);
    }

    public static int flat_aperture_read_dword_at_offset(int offset) {
        return flat_aperture_read_word_at_offset(offset) | flat_aperture_read_word_at_offset(offset + 2) << 16;
    }

    public static void flat_aperture_write_dword_at_offset(int offset, int value) {
        flat_aperture_write_word_at_offset(offset, value & 0xffff);
        flat_aperture_write_word_at_offset(offset + 2, value >>> 16);
    }

    public static int mapped_register_read_byte(int offset, int ret) {
        final int fp = enter(16);
        if (mapped_register_aperture_enabled() == 0) {
            leave(fp + 16);
            return 0;
        }
        final int selector_p = fp + 0;
        final int regoff_p = fp + 4;
        final int byteoff_p = fp + 8;
        if (mapped_register_address(offset, selector_p, regoff_p, byteoff_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        if (ldu8(byteoff_p) == 0 || ldu8(regoff_p) == Ga1280adef_h.OFFSET_BASE) {
            return leave(fp + 16, read_byte(ldu8(selector_p), ldu8(regoff_p) + ldu8(byteoff_p) & 0xff, ret));
        }
        final int word_p = fp + 12;
        if (read_word(ldu8(selector_p), ldu8(regoff_p), word_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        st8(ret, ldu16(word_p) >> 8);
        leave(fp + 16);
        return 1;
    }

    public static int mapped_register_write_byte(int offset, int value) {
        final int fp = enter(16);
        if (mapped_register_aperture_enabled() == 0) {
            leave(fp + 16);
            return 0;
        }
        final int selector_p = fp + 0;
        final int regoff_p = fp + 4;
        final int byteoff_p = fp + 8;
        if (mapped_register_address(offset, selector_p, regoff_p, byteoff_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        if (ldu8(byteoff_p) == 0 || ldu8(regoff_p) == Ga1280adef_h.OFFSET_BASE || ldu8(selector_p) == Ga1280adef_h.SELECTOR_SYSTEM_PDT) {
            return leave(fp + 16, write_byte(ldu8(selector_p), ldu8(regoff_p) + ldu8(byteoff_p) & 0xff, value));
        }
        final int previous_p = fp + 12;
        if (read_word(ldu8(selector_p), ldu8(regoff_p), previous_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        return leave(fp + 16, write_word(ldu8(selector_p), ldu8(regoff_p), ldu16(previous_p) & 0x00ff | value << 8));
    }

    public static int mapped_register_read_word(int offset, int ret) {
        final int fp = enter(16);
        if (mapped_register_aperture_enabled() == 0) {
            leave(fp + 16);
            return 0;
        }
        final int selector_p = fp + 0;
        final int regoff_p = fp + 4;
        final int byteoff_p = fp + 8;
        if (mapped_register_address(offset, selector_p, regoff_p, byteoff_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        if (ldu8(byteoff_p) != 0) {
            leave(fp + 16);
            return 0;
        }
        return leave(fp + 16, read_word(ldu8(selector_p), ldu8(regoff_p), ret));
    }

    public static int mapped_register_write_word(int offset, int value) {
        final int fp = enter(16);
        if (mapped_register_aperture_enabled() == 0) {
            leave(fp + 16);
            return 0;
        }
        final int selector_p = fp + 0;
        final int regoff_p = fp + 4;
        final int byteoff_p = fp + 8;
        if (mapped_register_address(offset, selector_p, regoff_p, byteoff_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        return leave(fp + 16, ldu8(byteoff_p) == 0 && write_word(ldu8(selector_p), ldu8(regoff_p), value) != 0 ? 1 : 0);
    }

    public static int active_color_mask() {
        switch (ld32(s_ga + GA1280A_STATE.plane_mode)) {
        case Ga1280adef_h.PLANE_INDEXED8:
            if (indexed8_plane_page_context() != 0) {
                int plane_mask = active_write_plane_mask() & 0xff;
                if (plane_mask != 0 && plane_mask != 0xff) {
                    return logical_mask_from_plane_mask(plane_mask);
                }
            }
            return 0xff;
        case Ga1280adef_h.PLANE_DIRECTCOLOR16:
            return 0xffff;
        case Ga1280adef_h.PLANE_FULLCOLOR24:
            return 0x00ffffff;
        default:
            return 0xffffffff;
        }
    }

    public static int mask_for_active_color() {
        return active_color_mask();
    }

    public static int pixel_writable(int x, int y) {
        if (Integer.compareUnsigned(x, pixel_map_width()) >= 0 || Integer.compareUnsigned(y, pixel_map_height()) >= 0) {
            return 0;
        }
        if (write_bit_mask_allows(x) == 0) {
            return 0;
        }
        if (ldu8(s_ga + GA1280A_STATE.clip_enabled) == 0) {
            return 1;
        }
        int inside = Integer.compareUnsigned(x, ldu16(s_ga + GA1280A_STATE.clip_sx)) >= 0 && Integer.compareUnsigned(x, ldu16(s_ga + GA1280A_STATE.clip_ex)) <= 0 && Integer.compareUnsigned(y, ldu16(s_ga + GA1280A_STATE.clip_sy)) >= 0 && Integer.compareUnsigned(y, ldu16(s_ga + GA1280A_STATE.clip_ey)) <= 0 ? 1 : 0;
        return ldu8(s_ga + GA1280A_STATE.clip_outside) != 0 ? (inside == 0 ? 1 : 0) : inside;
    }

    public static int write_bit_mask_allows(int x) {
        int byte_in_line = Integer.divideUnsigned(x, 8);
        int bit = 0x80 >> (x & 7);
        int mask = (byte_in_line & 1) != 0 ? ldu16(s_ga + GA1280A_STATE.wbm) >> 8 : ldu16(s_ga + GA1280A_STATE.wbm) & 0xff;
        return (mask & bit) != 0 ? 1 : 0;
    }

    public static int read_pixel_color(int x, int y) {
        int pixel = read_packed_pixel(x, y);
        if (indexed8_plane_page_context() != 0) {
            int plane_mask = active_read_plane_mask() & 0xff;
            if (plane_mask != 0 && plane_mask != 0xff) {
                return unpack_color_from_plane_mask(pixel, plane_mask);
            }
        }
        return pixel & mask_for_active_color();
    }

    public static int read_pixel_color_for_write(int x, int y) {
        int pixel = read_packed_pixel(x, y);
        if (indexed8_plane_page_context() != 0) {
            int plane_mask = active_write_plane_mask() & 0xff;
            if (plane_mask != 0 && plane_mask != 0xff) {
                return unpack_color_from_plane_mask(pixel, plane_mask);
            }
        }
        return pixel & mask_for_active_color();
    }

    public static int read_pixel_color_signed(int x, int y) {
        if (x < 0 || y < 0) {
            return 0;
        }
        return read_pixel_color(x, y);
    }

    public static void write_pixel_color(int x, int y, int color) {
        final int fp = enter(16);
        int plane_mask = active_write_plane_mask();
        final int current_p = fp + 0;
        if (plane_mask == 0) {
            leave(fp + 16);
            return;
        }
        if (read_packed_pixel_checked(x, y, current_p) == 0) {
            leave(fp + 16);
            return;
        }
        write_packed_pixel(x, y, ld32(current_p) & ~plane_mask | pack_color_to_plane_mask(color, plane_mask));
        leave(fp + 16);
    }

    public static void write_pixel_mixed(int x, int y, int color, int mix) {
        if (pixel_writable(x, y) == 0) {
            return;
        }
        int masked = color & mask_for_active_color();
        if (mix == Ga1280adef_h.PIXEL_MIX_XOR) {
            masked = (read_pixel_color_for_write(x, y) ^ masked) & mask_for_active_color();
        }
        write_pixel_color(x, y, masked);
    }

    public static void write_pixel_mixed_signed(int x, int y, int color, int mix) {
        if (x < 0 || y < 0) {
            return;
        }
        write_pixel_mixed(x, y, color, mix);
    }

    public static int apply_rop(int rop, int source_bit, int dest_bit) {
        int index = (source_bit != 0 ? 2 : 0) | (dest_bit != 0 ? 1 : 0);
        return rop >> index & 1;
    }

    public static void warn_unknown_mix(int arg0) {
        st64(s_ga + GA1280A_STATE.unknown_mix_warning_count, ld64(s_ga + GA1280A_STATE.unknown_mix_warning_count) + 1);
    }

    public static void write_pixel_rop(int x, int y, int source, int rop) {
        if (pixel_writable(x, y) == 0) {
            return;
        }
        int dest = read_pixel_color_for_write(x, y);
        int mask = mask_for_active_color();
        int result = 0;
        switch (rop & 0x0f) {
        case 0x00:
            result = 0;
            break;
        case 0x01:
            result = ~(source | dest);
            break;
        case 0x02:
            result = ~source & dest;
            break;
        case 0x03:
            result = ~source;
            break;
        case 0x04:
            result = source & ~dest;
            break;
        case 0x05:
            result = ~dest;
            break;
        case 0x06:
            result = source ^ dest;
            break;
        case 0x07:
            result = ~(source & dest);
            break;
        case 0x08:
            result = source & dest;
            break;
        case 0x09:
            result = ~(source ^ dest);
            break;
        case 0x0a:
            result = dest;
            break;
        case 0x0b:
            result = ~source | dest;
            break;
        case 0x0c:
            result = source;
            break;
        case 0x0d:
            result = source | ~dest;
            break;
        case 0x0e:
            result = source | dest;
            break;
        case 0x0f:
            result = mask;
            break;
        default:
            result = source;
            warn_unknown_mix(rop);
            break;
        }
        write_pixel_color(x, y, result & mask);
    }

    public static void write_pixel_rop_signed(int x, int y, int source, int rop) {
        if (x < 0 || y < 0) {
            return;
        }
        write_pixel_rop(x, y, source, rop);
    }

    public static int foreground_mix() {
        if (ldu8(s_ga + GA1280A_STATE.fmix) == Ga1280adef_h.MIX_XOR) {
            return Ga1280adef_h.PIXEL_MIX_XOR;
        }
        if (ldu8(s_ga + GA1280A_STATE.fmix) == Ga1280adef_h.MIX_SOURCE) {
            return Ga1280adef_h.PIXEL_MIX_SOURCE;
        }
        warn_unknown_mix(ldu8(s_ga + GA1280A_STATE.fmix));
        return Ga1280adef_h.PIXEL_MIX_SOURCE;
    }

    public static int signed_word(int v) {
        return (short) v;
    }

    public static int directed_coordinate(int start, int delta, int direction, int x_axis) {
        int descending = x_axis != 0 ? ((direction & Ga1280adef_h.DIRECTION_DESCENDING_X) != 0 ? 1 : 0) : (direction & Ga1280adef_h.DIRECTION_DESCENDING_Y) != 0 ? 1 : 0;
        int s = signed_word(start);
        return descending != 0 ? s - delta : s + delta;
    }

    public static int directed_coordinate_u32(int start, int delta, int direction, int x_axis) {
        int descending = x_axis != 0 ? ((direction & Ga1280adef_h.DIRECTION_DESCENDING_X) != 0 ? 1 : 0) : (direction & Ga1280adef_h.DIRECTION_DESCENDING_Y) != 0 ? 1 : 0;
        return descending != 0 ? start - delta : start + delta;
    }

    public static int line_style_bit(int style, int step) {
        return (style & 0x8000 >> (step & 0x0f)) != 0 ? 1 : 0;
    }

    public static int pattern_word_bit(int word, int column) {
        if (Integer.compareUnsigned(column, 8) < 0) {
            return (word & 0x0080 >> column) != 0 ? 1 : 0;
        }
        if (Integer.compareUnsigned(column, 16) < 0) {
            return (word & 0x8000 >> column - 8) != 0 ? 1 : 0;
        }
        return 0;
    }

    public static int pattern_word_bit_mask(int column) {
        if (Integer.compareUnsigned(column, 8) < 0) {
            return 0x0080 >> column & 0xffff;
        }
        if (Integer.compareUnsigned(column, 16) < 0) {
            return 0x8000 >> column - 8 & 0xffff;
        }
        return 0;
    }

    public static int rop_pattern_bit(int x, int y) {
        int row = ldu8(s_ga + GA1280A_STATE.rop_pattern + (y & 7));
        return (row & 0x80 >> (x & 7)) != 0 ? 1 : 0;
    }

    public static void execute_solid_rectangle_color(int color, int mix) {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        int start_x = ldu16(s_ga + GA1280A_STATE.dstx);
        int start_y = ldu16(s_ga + GA1280A_STATE.dsty);
        for (int y = start_y; Integer.compareUnsigned(y, start_y + height) < 0; y++) {
            for (int x = start_x; Integer.compareUnsigned(x, start_x + width) < 0; x++) {
                write_pixel_mixed(x, y, color, mix);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void execute_solid_rectangle() {
        execute_solid_rectangle_color(ldu16(s_ga + GA1280A_STATE.col), foreground_mix());
    }

    public static void execute_rop_solid_rectangle_foreground() {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        for (int y = ldu16(s_ga + GA1280A_STATE.dsty); Integer.compareUnsigned(y, ldu16(s_ga + GA1280A_STATE.dsty) + height) < 0; y++) {
            for (int x = ldu16(s_ga + GA1280A_STATE.dstx); Integer.compareUnsigned(x, ldu16(s_ga + GA1280A_STATE.dstx) + width) < 0; x++) {
                write_pixel_rop(x, y, ldu16(s_ga + GA1280A_STATE.fcol), ldu8(s_ga + GA1280A_STATE.fmix));
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void execute_rop_rectangle_foreground() {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int sx = ldu16(s_ga + GA1280A_STATE.srcx) + col;
                int sy = ldu16(s_ga + GA1280A_STATE.srcy) + row;
                int bit = rop_pattern_bit(sx, sy);
                write_pixel_rop(ldu16(s_ga + GA1280A_STATE.dstx) + col, ldu16(s_ga + GA1280A_STATE.dsty) + row, ldu16(bit != 0 ? s_ga + GA1280A_STATE.fcol : s_ga + GA1280A_STATE.bcol), ldu8(bit != 0 ? s_ga + GA1280A_STATE.fmix : s_ga + GA1280A_STATE.bmix));
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void execute_dstphase_rop_rectangle_foreground() {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int dx = ldu16(s_ga + GA1280A_STATE.dstx) + col;
                int dy = ldu16(s_ga + GA1280A_STATE.dsty) + row;
                int bit = rop_pattern_bit(dx, dy);
                write_pixel_rop(dx, dy, ldu16(bit != 0 ? s_ga + GA1280A_STATE.fcol : s_ga + GA1280A_STATE.bcol), ldu8(bit != 0 ? s_ga + GA1280A_STATE.fmix : s_ga + GA1280A_STATE.bmix));
            }
        }
    }

    public static void execute_copy_rectangle(int direction) {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int sx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcx), col, direction, 1);
                int sy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcy), row, direction, 0);
                int dx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dstx), col, direction, 1);
                int dy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dsty), row, direction, 0);
                write_pixel_mixed_signed(dx, dy, read_pixel_color_signed(sx, sy), Ga1280adef_h.PIXEL_MIX_SOURCE);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void execute_copy_rectangle_with_mix(int direction) {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int sx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcx), col, direction, 1);
                int sy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcy), row, direction, 0);
                int dx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dstx), col, direction, 1);
                int dy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dsty), row, direction, 0);
                write_pixel_rop_signed(dx, dy, read_pixel_color_signed(sx, sy), ldu8(s_ga + GA1280A_STATE.fmix));
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static int is_shadow_glyph_mask_copy() {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) != Ga1280adef_h.PLANE_INDEXED8) {
            return 0;
        }
        if (Integer.compareUnsigned(ldu16(s_ga + GA1280A_STATE.srcy), ld32(s_ga + GA1280A_STATE.active_height)) < 0 && Integer.compareUnsigned(ldu16(s_ga + GA1280A_STATE.srcx), ld32(s_ga + GA1280A_STATE.active_width)) < 0) {
            return 0;
        }
        if (ldu8(s_ga + GA1280A_STATE.fmix) != 0x0e || ldu8(s_ga + GA1280A_STATE.bmix) != 0x02) {
            return 0;
        }
        if ((ldu16(s_ga + GA1280A_STATE.fcol) & 0x000f) != 0x000f) {
            return 0;
        }
        if ((ldu16(s_ga + GA1280A_STATE.bcol) & 0x000f) != 0x0000) {
            return 0;
        }
        if ((active_read_plane_mask() & 0x000f) == 0) {
            return 0;
        }
        return 1;
    }

    public static void execute_hga_copy_rectangle_alt_with_mix(int direction) {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int sx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcx), col, direction, 1);
                int sy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcy), row, direction, 0);
                int dx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dstx), col, direction, 1);
                int dy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dsty), row, direction, 0);
                int src = read_pixel_color_signed(sx, sy);
                write_pixel_rop_signed(dx, dy, src, ((src & mask_for_active_color()) != 0 ? 16 - ldu8(s_ga + GA1280A_STATE.fmix) : 16 - ldu8(s_ga + GA1280A_STATE.bmix)) & 0xff);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void execute_shadow_glyph_mask_copy_with_mix(int direction) {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        int read_mask = active_read_plane_mask();
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int sx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcx), col, direction, 1);
                int sy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.srcy), row, direction, 0);
                int dx = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dstx), col, direction, 1);
                int dy = directed_coordinate(ldu16(s_ga + GA1280A_STATE.dsty), row, direction, 0);
                int mask = read_pixel_color_signed(sx, sy);
                int on = (mask & read_mask) != 0 ? 1 : 0;
                if (on != 0) {
                    write_pixel_rop_signed(dx, dy, ldu16(s_ga + GA1280A_STATE.fcol), ldu8(s_ga + GA1280A_STATE.fmix));
                } else {
                    write_pixel_rop_signed(dx, dy, ldu16(s_ga + GA1280A_STATE.bcol), ldu8(s_ga + GA1280A_STATE.bmix));
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void execute_tiled_rectangle() {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        int source_x = ldu16(s_ga + GA1280A_STATE.srcx);
        int source_y = ldu16(s_ga + GA1280A_STATE.srcy);
        int dest_x = ldu16(s_ga + GA1280A_STATE.dstx);
        int dest_y = ldu16(s_ga + GA1280A_STATE.dsty);
        int pmw = pixel_map_width();
        int pmh = pixel_map_height();
        if (pmw == 0 || pmh == 0) {
            return;
        }
        source_x = Integer.remainderUnsigned(source_x, pmw);
        source_y = Integer.remainderUnsigned(source_y, pmh);
        int tile_base_x = source_x & ~(Ga1280adef_h.TILE_WIDTH - 1);
        for (int row = 0; Integer.compareUnsigned(row, height) < 0; row++) {
            for (int col = 0; Integer.compareUnsigned(col, width) < 0; col++) {
                int tile_col = Integer.remainderUnsigned(source_x + col, Ga1280adef_h.TILE_WIDTH);
                int tile_row = Integer.remainderUnsigned(source_y + row, Ga1280adef_h.TILE_HEIGHT);
                int x = Integer.remainderUnsigned(tile_base_x + tile_row * Ga1280adef_h.TILE_WIDTH + tile_col, pmw);
                write_pixel_mixed(dest_x + col, dest_y + row, read_pixel_color(x, source_y), Ga1280adef_h.PIXEL_MIX_SOURCE);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - width * height * 16);
    }

    public static void compute_line_points(int direction) {
        final int fp = enter(16);
        LinePoints_clear(s_line_points);
        int major_len = ldu16(s_ga + GA1280A_STATE.opd1);
        int x = ldu16(s_ga + GA1280A_STATE.dstx);
        int y = ldu16(s_ga + GA1280A_STATE.dsty);
        int x_step = (direction & Ga1280adef_h.DIRECTION_DESCENDING_X) != 0 ? -1 : 1;
        int y_step = (direction & Ga1280adef_h.DIRECTION_DESCENDING_Y) != 0 ? -1 : 1;
        int err = (short) ldu16(s_ga + GA1280A_STATE.errs);
        int k1 = (short) ldu16(s_ga + GA1280A_STATE.k1);
        int k2 = (short) ldu16(s_ga + GA1280A_STATE.k2);
        int y_major = (direction & Ga1280adef_h.DIRECTION_Y_MAJOR) != 0 ? 1 : 0;
        for (int step = 0; Integer.compareUnsigned(step, major_len) <= 0; step++) {
            final int p = fp + 0;
            st32(p + LinePoint.step, step);
            st32(p + LinePoint.x, x);
            st32(p + LinePoint.y, y);
            LinePoints_push_back(s_line_points, p);
            if (step == major_len) {
                break;
            }
            if (err >= 0) {
                if (y_major != 0) {
                    x += x_step;
                } else {
                    y += y_step;
                }
                err += k2;
            } else {
                err += k1;
            }
            if (y_major != 0) {
                y += y_step;
            } else {
                x += x_step;
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (major_len + 1) * 16);
        leave(fp + 16);
    }

    public static void execute_solid_line(int direction) {
        compute_line_points(direction);
        int mix = foreground_mix();
        for (int i = 0; Integer.compareUnsigned(i, LinePoints_size(s_line_points)) < 0; i++) {
            write_pixel_mixed_signed(ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.x), ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.y), ldu16(s_ga + GA1280A_STATE.col), mix);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - LinePoints_size(s_line_points) * 32);
    }

    public static void execute_styled_line(int direction) {
        compute_line_points(direction);
        int mix = foreground_mix();
        for (int i = 0; Integer.compareUnsigned(i, LinePoints_size(s_line_points)) < 0; i++) {
            if (line_style_bit(ldu16(s_ga + GA1280A_STATE.lins), ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.step)) != 0) {
                write_pixel_mixed_signed(ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.x), ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.y), ldu16(s_ga + GA1280A_STATE.col), mix);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - LinePoints_size(s_line_points) * 32);
    }

    public static void execute_rop_line(int direction) {
        compute_line_points(direction);
        for (int i = 0; Integer.compareUnsigned(i, LinePoints_size(s_line_points)) < 0; i++) {
            if (line_style_bit(ldu16(s_ga + GA1280A_STATE.lins), ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.step)) != 0) {
                write_pixel_rop_signed(ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.x), ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.y), ldu16(s_ga + GA1280A_STATE.fcol), ldu8(s_ga + GA1280A_STATE.fmix));
            } else {
                write_pixel_rop_signed(ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.x), ld32(ld32(s_line_points + LinePoints.p) + i * LinePoint.SIZEOF + LinePoint.y), ldu16(s_ga + GA1280A_STATE.bcol), ldu8(s_ga + GA1280A_STATE.bmix));
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - LinePoints_size(s_line_points) * 32);
    }

    public static void execute_host_color_expand() {
        execute_pattern_expand_rectangle(1);
    }

    public static void execute_image_restore(int direction) {
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        Libc.memset(st, 0, ImageRestoreState.SIZEOF);
        st32(st + ImageRestoreState.x, ldu16(s_ga + GA1280A_STATE.dstx));
        st32(st + ImageRestoreState.y, ldu16(s_ga + GA1280A_STATE.dsty));
        st32(st + ImageRestoreState.width, ldu16(s_ga + GA1280A_STATE.opd1) + 1);
        st32(st + ImageRestoreState.height, ldu16(s_ga + GA1280A_STATE.opd2) + 1);
        st8(st + ImageRestoreState.xor_pixels, ldu8(s_ga + GA1280A_STATE.fmix) == Ga1280adef_h.MIX_XOR ? 1 : 0);
        st8(st + ImageRestoreState.direction, direction);
        st8(st + ImageRestoreState.has_rop, 0);
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_IMAGE_RESTORE);
    }

    public static void execute_rop_image_restore(int direction) {
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        Libc.memset(st, 0, ImageRestoreState.SIZEOF);
        st32(st + ImageRestoreState.x, ldu16(s_ga + GA1280A_STATE.dstx));
        st32(st + ImageRestoreState.y, ldu16(s_ga + GA1280A_STATE.dsty));
        st32(st + ImageRestoreState.width, ldu16(s_ga + GA1280A_STATE.opd1) + 1);
        st32(st + ImageRestoreState.height, ldu16(s_ga + GA1280A_STATE.opd2) + 1);
        st8(st + ImageRestoreState.xor_pixels, 0);
        st8(st + ImageRestoreState.direction, direction);
        st8(st + ImageRestoreState.has_rop, 1);
        st8(st + ImageRestoreState.rop, ldu8(s_ga + GA1280A_STATE.fmix));
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_IMAGE_RESTORE);
    }

    public static int image_restore_destination(int st, int x, int y) {
        if (Integer.compareUnsigned(ld32(st + ImageRestoreState.pixel_index), ld32(st + ImageRestoreState.width) * ld32(st + ImageRestoreState.height)) >= 0) {
            return 0;
        }
        int row = Integer.divideUnsigned(ld32(st + ImageRestoreState.pixel_index), ld32(st + ImageRestoreState.width));
        int col = Integer.remainderUnsigned(ld32(st + ImageRestoreState.pixel_index), ld32(st + ImageRestoreState.width));
        st32(x, directed_coordinate_u32(ld32(st + ImageRestoreState.x), col, ldu8(st + ImageRestoreState.direction), 1));
        st32(y, directed_coordinate_u32(ld32(st + ImageRestoreState.y), row, ldu8(st + ImageRestoreState.direction), 0));
        return 1;
    }

    public static void finish_image_restore() {
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
        st8(s_ga + GA1280A_STATE.stream + StreamState.image + ImageRestoreState.byte_phase, 0);
        st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 0);
    }

    public static void advance_image_restore_pixel(int st) {
        st32(st + ImageRestoreState.pixel_index, ld32(st + ImageRestoreState.pixel_index) + 1);
        if (Integer.compareUnsigned(ld32(st + ImageRestoreState.pixel_index), ld32(st + ImageRestoreState.width) * ld32(st + ImageRestoreState.height)) >= 0) {
            // TRACEOUT(("IMGREST END by pixel_count pix=%u size=(%u,%u) in=(%u,%u)",
            // st.pixel_index, st.width, st.height, st.input_column, st.input_row));
            finish_image_restore();
        }
    }

    public static void consume_image_restore_pixel(int color) {
        final int fp = enter(16);
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            leave(fp + 16);
            return;
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        final int x_p = fp + 0;
        final int y_p = fp + 4;
        if (image_restore_destination(st, x_p, y_p) == 0) {
            st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
            leave(fp + 16);
            return;
        }
        if (ldu8(st + ImageRestoreState.has_rop) != 0) {
            write_pixel_rop(ld32(x_p), ld32(y_p), color, ldu8(st + ImageRestoreState.rop));
        } else {
            write_pixel_mixed(ld32(x_p), ld32(y_p), color, ldu8(st + ImageRestoreState.xor_pixels) != 0 ? Ga1280adef_h.PIXEL_MIX_XOR : Ga1280adef_h.PIXEL_MIX_SOURCE);
        }
        advance_image_restore_pixel(st);
        leave(fp + 16);
    }

    public static void consume_image_restore_indexed_pixel(int color) {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            return;
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        int padded_width = align_up(ld32(st + ImageRestoreState.width), Ga1280adef_h.INDEXED_IMAGE_RESTORE_ROW_ALIGNMENT);
        if (padded_width == 0) {
            return;
        }
        if (Integer.compareUnsigned(ld32(st + ImageRestoreState.input_column), ld32(st + ImageRestoreState.width)) < 0 && Integer.compareUnsigned(ld32(st + ImageRestoreState.input_row), ld32(st + ImageRestoreState.height)) < 0) {
            consume_image_restore_pixel(color);
        }
        st32(st + ImageRestoreState.input_column, ld32(st + ImageRestoreState.input_column) + 1);
        if (Integer.compareUnsigned(ld32(st + ImageRestoreState.input_column), padded_width) >= 0) {
            st32(st + ImageRestoreState.input_column, 0);
            st32(st + ImageRestoreState.input_row, ld32(st + ImageRestoreState.input_row) + 1);
            if (Integer.compareUnsigned(ld32(st + ImageRestoreState.input_row), ld32(st + ImageRestoreState.height)) >= 0) {
                st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
            }
        }
    }

    public static void consume_image_restore_direct16_word(int value) {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            return;
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        int padded_width = align_up(ld32(st + ImageRestoreState.width), Ga1280adef_h.DIRECT_COLOR16_IMAGE_RESTORE_ROW_ALIGNMENT);
        if (padded_width == 0) {
            return;
        }
        if (Integer.compareUnsigned(ld32(st + ImageRestoreState.input_column), ld32(st + ImageRestoreState.width)) < 0 && Integer.compareUnsigned(ld32(st + ImageRestoreState.input_row), ld32(st + ImageRestoreState.height)) < 0) {
            consume_image_restore_pixel(value);
            if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_IMAGE_RESTORE) {
                return;
            }
        }
        st32(st + ImageRestoreState.input_column, ld32(st + ImageRestoreState.input_column) + 1);
        if (Integer.compareUnsigned(ld32(st + ImageRestoreState.input_column), padded_width) >= 0) {
            st32(st + ImageRestoreState.input_column, 0);
            st32(st + ImageRestoreState.input_row, ld32(st + ImageRestoreState.input_row) + 1);
            if (Integer.compareUnsigned(ld32(st + ImageRestoreState.input_row), ld32(st + ImageRestoreState.height)) >= 0) {
                // TRACEOUT(("IMGREST END by padded_row size=(%u,%u)", st.width, st.height));
                finish_image_restore();
            }
        }
    }

    public static void consume_image_restore_rgb_byte(int value) {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            return;
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        st8(st + ImageRestoreState.byte_accumulator + ldu8(st + ImageRestoreState.byte_phase), value);
        st8(st + ImageRestoreState.byte_phase, (ldu8(st + ImageRestoreState.byte_phase) + 1) % 3);
        if (ldu8(st + ImageRestoreState.byte_phase) == 0) {
            int color = ldu8(st + ImageRestoreState.byte_accumulator) << 16 | ldu8(st + ImageRestoreState.byte_accumulator + 1) << 8 | ldu8(st + ImageRestoreState.byte_accumulator + 2);
            consume_image_restore_pixel(color);
        }
    }

    public static void consume_image_restore_direct16_byte(int value) {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            return;
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.image;
        if (ldu8(st + ImageRestoreState.byte_phase) == 0) {
            st8(st + ImageRestoreState.byte_accumulator, value);
            st8(st + ImageRestoreState.byte_phase, 1);
            return;
        }
        int word = ldu8(st + ImageRestoreState.byte_accumulator) | value << 8;
        st8(st + ImageRestoreState.byte_phase, 0);
        consume_image_restore_direct16_word(word);
    }

    public static void consume_image_restore_byte(int value) {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8) {
            consume_image_restore_indexed_pixel(value);
        } else if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            consume_image_restore_direct16_byte(value);
        } else {
            consume_image_restore_rgb_byte(value);
        }
    }

    public static void consume_image_restore_word(int value) {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8) {
            consume_image_restore_indexed_pixel(value & 0xff);
            consume_image_restore_indexed_pixel(value >> 8 & 0xff);
        } else if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            // TRACEOUT(("X=%d, Y=%d, INDEX=%d", s_ga.stream.image.input_column, s_ga.stream.image.input_row, s_ga.stream.image.pixel_index));
            consume_image_restore_direct16_word(value);
        } else {
            consume_image_restore_rgb_byte(value & 0xff);
            consume_image_restore_rgb_byte(value >> 8);
        }
    }

    public static void execute_scanline_pixel_read() {
        int st = s_ga + GA1280A_STATE.stream + StreamState.pixel;
        Libc.memset(st, 0, PixelReadState.SIZEOF);
        st32(st + PixelReadState.x, ldu16(s_ga + GA1280A_STATE.srcx));
        st32(st + PixelReadState.y, ldu16(s_ga + GA1280A_STATE.srcy));
        st32(st + PixelReadState.width, ldu16(s_ga + GA1280A_STATE.opd1) + 1);
        st32(st + PixelReadState.height, ldu16(s_ga + GA1280A_STATE.opd2) + 1);
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_PIXEL_READ);
        st8(s_ga + GA1280A_STATE.pdt_read_phase, 0);
        st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 0);
    }

    public static void execute_rect_pixel_read() {
        int st = s_ga + GA1280A_STATE.stream + StreamState.pixel;
        Libc.memset(st, 0, PixelReadState.SIZEOF);
        st32(st + PixelReadState.x, ldu16(s_ga + GA1280A_STATE.srcx));
        st32(st + PixelReadState.y, ldu16(s_ga + GA1280A_STATE.srcy));
        st32(st + PixelReadState.width, ldu16(s_ga + GA1280A_STATE.opd1) + 1);
        st32(st + PixelReadState.height, ldu16(s_ga + GA1280A_STATE.opd2) + 1);
        st32(st + PixelReadState.row, 0);
        st32(st + PixelReadState.column, 0);
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_PIXEL_READ);
        st8(s_ga + GA1280A_STATE.pdt_read_phase, 0);
        st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 0);
    }

    public static void execute_pixel_read() {
        int width = ldu16(s_ga + GA1280A_STATE.opd1) + 1;
        int height = ldu16(s_ga + GA1280A_STATE.opd2) + 1;
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16 && (Integer.compareUnsigned(width, 1) > 0 || Integer.compareUnsigned(height, 1) > 0)) {
            execute_rect_pixel_read();
            return;
        }
        if (ldu16(s_ga + GA1280A_STATE.pop1) == Ga1280adef_h.POP1_SCANLINE_PIXEL_READ) {
            execute_scanline_pixel_read();
            return;
        }
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
        st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 0);
        int color = read_pixel_color(ldu16(s_ga + GA1280A_STATE.srcx), ldu16(s_ga + GA1280A_STATE.srcy));
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_FULLCOLOR24) {
            st16(s_ga + GA1280A_STATE.pdt_latch, color & 0xffff);
            st16(s_ga + GA1280A_STATE.pdt_latch + 2, color >>> 16 & 0x00ff);
            st16(s_ga + GA1280A_STATE.pdt_latch + 4, 0);
            st16(s_ga + GA1280A_STATE.pdt_latch + 6, 0);
        } else {
            int value = color & 0xffff;
            st16(s_ga + GA1280A_STATE.pdt_latch, value);
            st16(s_ga + GA1280A_STATE.pdt_latch + 2, value);
            st16(s_ga + GA1280A_STATE.pdt_latch + 4, value);
            st16(s_ga + GA1280A_STATE.pdt_latch + 6, value);
        }
        st16(s_ga + GA1280A_STATE.pdt, color & 0xffff);
        st8(s_ga + GA1280A_STATE.pdt_read_phase, 0);
    }

    public static int pixel_read_selected_plane_bit(int x, int y) {
        if (Integer.compareUnsigned(x, pixel_map_width()) >= 0 || Integer.compareUnsigned(y, pixel_map_height()) >= 0) {
            return 0;
        }
        int plane_mask = active_read_plane_mask();
        if (plane_mask == 0) {
            return 0;
        }
        return (read_packed_pixel(x, y) & plane_mask) != 0 ? 1 : 0;
    }

    public static void advance_pixel_read_word(int st) {
        st32(st + PixelReadState.column, ld32(st + PixelReadState.column) + Ga1280adef_h.PIXEL_READ_WORD_WIDTH);
        if (Integer.compareUnsigned(ld32(st + PixelReadState.column), ld32(st + PixelReadState.width)) >= 0) {
            st32(st + PixelReadState.column, 0);
            st32(st + PixelReadState.row, ld32(st + PixelReadState.row) + 1);
            if (Integer.compareUnsigned(ld32(st + PixelReadState.row), ld32(st + PixelReadState.height)) >= 0) {
                st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
            }
        }
    }

    public static void advance_pixel_read_columns(int st, int columns, int input_width) {
        st32(st + PixelReadState.column, ld32(st + PixelReadState.column) + columns);
        if (Integer.compareUnsigned(ld32(st + PixelReadState.column), input_width) >= 0) {
            st32(st + PixelReadState.column, 0);
            st32(st + PixelReadState.row, ld32(st + PixelReadState.row) + 1);
            if (Integer.compareUnsigned(ld32(st + PixelReadState.row), ld32(st + PixelReadState.height)) >= 0) {
                st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
            }
        }
    }

    public static int read_pixel_read_direct16_word() {
        int st = s_ga + GA1280A_STATE.stream + StreamState.pixel;
        int input_width = align_up(ld32(st + PixelReadState.width), Ga1280adef_h.DIRECT_COLOR16_IMAGE_RESTORE_ROW_ALIGNMENT);
        if (input_width == 0 || Integer.compareUnsigned(ld32(st + PixelReadState.row), ld32(st + PixelReadState.height)) >= 0) {
            st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
            return ldu16(s_ga + GA1280A_STATE.pdt);
        }
        int value = 0;
        if (Integer.compareUnsigned(ld32(st + PixelReadState.column), ld32(st + PixelReadState.width)) < 0) {
            value = read_pixel_color(ld32(st + PixelReadState.x) + ld32(st + PixelReadState.column), ld32(st + PixelReadState.y) + ld32(st + PixelReadState.row)) & 0xffff;
        }
        st16(s_ga + GA1280A_STATE.pdt, value);
        // if (st.width > 512) {
        // st.width = st.width;
        // TRACEOUT(("V:%04x", value));
        // }
        advance_pixel_read_columns(st, 1, input_width);
        return value;
    }

    public static int read_pixel_read_word() {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_PIXEL_READ) {
            return ldu16(s_ga + GA1280A_STATE.pdt);
        }
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            return read_pixel_read_direct16_word();
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.pixel;
        int value = 0;
        for (int i = 0; Integer.compareUnsigned(i, Ga1280adef_h.PIXEL_READ_WORD_WIDTH) < 0; i++) {
            int col = ld32(st + PixelReadState.column) + i;
            if (Integer.compareUnsigned(col, ld32(st + PixelReadState.width)) >= 0 || Integer.compareUnsigned(ld32(st + PixelReadState.row), ld32(st + PixelReadState.height)) >= 0) {
                continue;
            }
            if (pixel_read_selected_plane_bit(ld32(st + PixelReadState.x) + col, ld32(st + PixelReadState.y) + ld32(st + PixelReadState.row)) != 0) {
                value = value | pattern_word_bit_mask(i);
            }
        }
        st16(s_ga + GA1280A_STATE.pdt, value);
        advance_pixel_read_word(st);
        return value;
    }

    public static void execute_pattern_expand_rectangle(int opaque) {
        int st = s_ga + GA1280A_STATE.stream + StreamState.pattern;
        Libc.memset(st, 0, PatternExpandState.SIZEOF);
        st32(st + PatternExpandState.x, ldu16(s_ga + GA1280A_STATE.dstx));
        st32(st + PatternExpandState.y, ldu16(s_ga + GA1280A_STATE.dsty));
        st32(st + PatternExpandState.width, ldu16(s_ga + GA1280A_STATE.opd1) + 1);
        st32(st + PatternExpandState.height, ldu16(s_ga + GA1280A_STATE.opd2) + 1);
        st32(st + PatternExpandState.foreground_color, ldu16(s_ga + GA1280A_STATE.fcol));
        st32(st + PatternExpandState.background_color, ldu16(s_ga + GA1280A_STATE.bcol));
        st8(st + PatternExpandState.foreground_mix, ldu8(s_ga + GA1280A_STATE.fmix));
        st8(st + PatternExpandState.background_mix, ldu8(s_ga + GA1280A_STATE.bmix));
        st8(st + PatternExpandState.opaque, opaque);
        st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_PATTERN_EXPAND);
        st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 0);
    }

    public static void advance_pattern_expand_chunk(int st, int input_width) {
        st32(st + PatternExpandState.column, ld32(st + PatternExpandState.column) + 16);
        if (Integer.compareUnsigned(ld32(st + PatternExpandState.column), input_width) >= 0) {
            st32(st + PatternExpandState.column, 0);
            st32(st + PatternExpandState.row, ld32(st + PatternExpandState.row) + 1);
            if (Integer.compareUnsigned(ld32(st + PatternExpandState.row), ld32(st + PatternExpandState.height)) >= 0) {
                st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
            }
        }
    }

    public static void draw_pattern_expand_row(int st, int source_word, int mask_word) {
        for (int i = 0; Integer.compareUnsigned(i, 16) < 0; i++) {
            int col = ld32(st + PatternExpandState.column) + i;
            if (Integer.compareUnsigned(col, ld32(st + PatternExpandState.width)) >= 0 || Integer.compareUnsigned(ld32(st + PatternExpandState.row), ld32(st + PatternExpandState.height)) >= 0) {
                continue;
            }
            if ((mask_word & pattern_word_bit_mask(i)) == 0) {
                continue;
            }
            int src = pattern_word_bit(source_word, i);
            if (src != 0) {
                write_pixel_rop(ld32(st + PatternExpandState.x) + col, ld32(st + PatternExpandState.y) + ld32(st + PatternExpandState.row), ld32(st + PatternExpandState.foreground_color), ldu8(st + PatternExpandState.foreground_mix));
            } else if (ldu8(st + PatternExpandState.background_mix) != Ga1280adef_h.MIX_DESTINATION) {
                write_pixel_rop(ld32(st + PatternExpandState.x) + col, ld32(st + PatternExpandState.y) + ld32(st + PatternExpandState.row), ld32(st + PatternExpandState.background_color), ldu8(st + PatternExpandState.background_mix));
            }
        }
    }

    public static int pattern_expand_input_width(int st) {
        return align_up(ld32(st + PatternExpandState.width), ldu8(st + PatternExpandState.opaque) != 0 ? 32 : 16);
    }

    public static void consume_pattern_expand_word(int value) {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) != Ga1280adef_h.STREAM_PATTERN_EXPAND) {
            return;
        }
        int st = s_ga + GA1280A_STATE.stream + StreamState.pattern;
        if (ldu8(st + PatternExpandState.opaque) != 0) {
            draw_pattern_expand_row(st, value, 0xffff);
            advance_pattern_expand_chunk(st, pattern_expand_input_width(st));
            return;
        }
        if (ldu8(st + PatternExpandState.word_phase) == 0) {
            st16(st + PatternExpandState.source_word, value);
            st8(st + PatternExpandState.word_phase, 1);
        } else {
            draw_pattern_expand_row(st, ldu16(st + PatternExpandState.source_word), value);
            st8(st + PatternExpandState.word_phase, 0);
            advance_pattern_expand_chunk(st, pattern_expand_input_width(st));
        }
    }

    public static void write_pdt_word(int value) {
        st8(s_ga + GA1280A_STATE.pdt_write_low_valid, 0);
        st16(s_ga + GA1280A_STATE.pdt, value);
        st16(s_ga + GA1280A_STATE.pdt_latch, value);
        st8(s_ga + GA1280A_STATE.pdt_read_phase, 0);
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) == Ga1280adef_h.STREAM_IMAGE_RESTORE) {
            // TRACEOUT(("PDT IMGREST value=%04X plane=%d", value, s_ga.plane_mode));
            consume_image_restore_word(value);
        } else if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) == Ga1280adef_h.STREAM_PIXEL_READ) {
            st32(s_ga + GA1280A_STATE.stream + StreamState.kind, Ga1280adef_h.STREAM_INACTIVE);
        } else if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) == Ga1280adef_h.STREAM_PATTERN_EXPAND) {
            consume_pattern_expand_word(value);
        }
    }

    public static int read_pdt_word() {
        if (ld32(s_ga + GA1280A_STATE.stream + StreamState.kind) == Ga1280adef_h.STREAM_PIXEL_READ) {
            return read_pixel_read_word();
        }
        int phase = ldu8(s_ga + GA1280A_STATE.pdt_read_phase) & 3;
        int value = ldu16(s_ga + GA1280A_STATE.pdt_latch + phase * 2);
        st16(s_ga + GA1280A_STATE.pdt, value);
        st8(s_ga + GA1280A_STATE.pdt_read_phase, ldu8(s_ga + GA1280A_STATE.pdt_read_phase) + 1 & 3);
        return value;
    }

    public static void warn_unknown_command(int arg0) {
        st64(s_ga + GA1280A_STATE.unknown_command_warning_count, ld64(s_ga + GA1280A_STATE.unknown_command_warning_count) + 1);
    }

    public static void execute_pop2(int opcode) {
        final int fp = enter(256);
        if (opcode == Ga1280adef_h.OPCODE_SOLID_RECTANGLE || opcode == Ga1280adef_h.OPCODE_SOLID_RECTANGLE_SOURCE || opcode == Ga1280adef_h.OPCODE_SOLID_RECTANGLE_ALTERNATE) {
            execute_solid_rectangle();
        } else if (opcode == Ga1280adef_h.OPCODE_ROP_SOLID_RECTANGLE_FOREGROUND || opcode == Ga1280adef_h.OPCODE_ROP_SOLID_RECTANGLE_ALTERNATE || opcode == Ga1280adef_h.OPCODE_HGA_ROP_SOLID_RECTANGLE_FOREGROUND) {
            execute_rop_solid_rectangle_foreground();
        } else if (opcode == Ga1280adef_h.OPCODE_ROP_RECTANGLE_FOREGROUND) {
            // for (UINT32 r = 0; r < 8; r++) {
            // char buf[256];
            // char* p = buf;
            // p += sprintf(p, "PATTERN sampled row %u:", r);
            // for (UINT32 c = 0; c < 8; c++) {
            // bool bit = rop_pattern_bit((UINT32)s_ga.dstx + c, (UINT32)s_ga.dsty + r);
            // p += sprintf(p, " %d", bit ? 1 : 0);
            // }
            // TRACEOUT(("%s", buf));
            // }
            execute_rop_rectangle_foreground();
        } else if (opcode == Ga1280adef_h.OPCODE_DSTPHASE_ROP_RECTANGLE_FOREGROUND) {
            execute_dstphase_rop_rectangle_foreground();
        } else if (opcode == Ga1280adef_h.OPCODE_HOST_COLOR_EXPAND) {
            execute_host_color_expand();
        } else if (opcode == Ga1280adef_h.OPCODE_TILED_RECTANGLE) {
            int source_x = ldu16(s_ga + GA1280A_STATE.srcx);
            int source_y = ldu16(s_ga + GA1280A_STATE.srcy);
            int tile_base_x = source_x & ~(Ga1280adef_h.TILE_WIDTH - 1);
            for (int r = 0; Integer.compareUnsigned(r, 8) < 0; r++) {
                final int buf = fp + 0;
                int p = buf;
                p += Libc.sprintf(p, s_0, va(r));
                for (int c = 0; Integer.compareUnsigned(c, 8) < 0; c++) {
                    int sx = tile_base_x + r * 8 + (source_x + c & 7);
                    int v = read_packed_pixel(sx, source_y) & 0xff;
                    p += Libc.sprintf(p, s_1, va(v));
                }
            }
            execute_tiled_rectangle();
        } else if (opcode == Ga1280adef_h.OPCODE_PATTERN_EXPAND_RECTANGLE) {
            execute_pattern_expand_rectangle(0);
        } else if (opcode == Ga1280adef_h.OPCODE_OPAQUE_PATTERN_EXPAND_RECTANGLE) {
            execute_pattern_expand_rectangle(1);
        } else if (opcode == Ga1280adef_h.OPCODE_PIXEL_READ) {
            execute_pixel_read();
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_IMAGE_RESTORE) {
            execute_image_restore(opcode & 7);
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_HGA_ROP_IMAGE_RESTORE) {
            execute_rop_image_restore(opcode & 7);
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_HGA_COPY_RECTANGLE_BASE) {
            execute_copy_rectangle_with_mix(opcode & 7);
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_HGA_COPY_RECTANGLE_ALT_BASE) {
            if (is_shadow_glyph_mask_copy() != 0) {
                execute_hga_copy_rectangle_alt_with_mix(opcode & 7);
            } else {
                execute_shadow_glyph_mask_copy_with_mix(opcode & 7);
            }
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_COPY_RECTANGLE_BASE) {
            if (is_shadow_glyph_mask_copy() != 0) {
                execute_shadow_glyph_mask_copy_with_mix(opcode & 7);
            } else {
                execute_copy_rectangle(opcode & 7);
            }
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_SOLID_LINE_BASE) {
            execute_solid_line(opcode & 7);
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_STYLED_LINE_BASE) {
            execute_styled_line(opcode & 7);
        } else if ((opcode & ~0x0007) == Ga1280adef_h.OPCODE_ROP_LINE_BASE || (opcode & ~0x0007) == Ga1280adef_h.OPCODE_HGA_ROP_LINE_BASE) {
            execute_rop_line(opcode & 7);
        } else {
            warn_unknown_command(opcode);
        }
        leave(fp + 256);
    }

    public static int ramdac_component_to_8(int value) {
        return value;
    }

    public static int rgb565_to_xrgb(int c) {
        int r = c >> 11 & 0x1f;
        int g = c >> 5 & 0x3f;
        int b = c & 0x1f;
        r = r << 3 | r >>> 2;
        g = g << 2 | g >>> 4;
        b = b << 3 | b >>> 2;
        return r << 16 | g << 8 | b;
    }

    public static int display_palette_index(int pixel) {
        if (indexed8_plane_page_context() != 0) {
            int mask = ldu8(s_ga + GA1280A_STATE.vdac_mask) & 0xff;
            if (mask != 0 && mask != 0xff) {
                return unpack_color_from_plane_mask(pixel, mask) & 0xff;
            }
        }
        return pixel & 0xff;
    }

    public static int pixel_to_xrgb(int pixel) {
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_INDEXED8) {
            int index = display_palette_index(pixel);
            return ramdac_component_to_8(ldu8(s_ga + GA1280A_STATE.palette + index * 3)) << 16 | ramdac_component_to_8(ldu8(s_ga + GA1280A_STATE.palette + index * 3 + 1)) << 8 | ramdac_component_to_8(ldu8(s_ga + GA1280A_STATE.palette + index * 3 + 2));
        }
        if (ld32(s_ga + GA1280A_STATE.plane_mode) == Ga1280adef_h.PLANE_DIRECTCOLOR16) {
            return rgb565_to_xrgb(pixel & 0xffff);
        }
        return pixel & 0x00ffffff;
    }

    public static int cursor_color_xrgb(int index) {
        index &= 1;
        return ramdac_component_to_8(ldu8(s_ga + GA1280A_STATE.cursor_colors + index * 3)) << 16 | ramdac_component_to_8(ldu8(s_ga + GA1280A_STATE.cursor_colors + index * 3 + 1)) << 8 | ramdac_component_to_8(ldu8(s_ga + GA1280A_STATE.cursor_colors + index * 3 + 2));
    }

    public static void render_cursor(int dst, int width, int height) {
        if (ldu8(s_ga + GA1280A_STATE.cursor_visible) == 0) {
            return;
        }
        int remOffset = Ga1280adef_h.CURSOR_PATTERN_BYTES - ldu16(s_ga + GA1280A_STATE.cursor_pattern_index) & Ga1280adef_h.CURSOR_PATTERN_BYTES - 1;
        int cx = ldu16(s_ga + GA1280A_STATE.cursor_x) - 32;
        int cy = ldu16(s_ga + GA1280A_STATE.cursor_y) - 32;
        int fg = cursor_color_xrgb(0);
        int bg = cursor_color_xrgb(1);
        for (int y = 0; Integer.compareUnsigned(y, 32) < 0; y++) {
            int dy = cy + y;
            if (dy < 0 || dy >= height) {
                continue;
            }
            for (int x = 0; Integer.compareUnsigned(x, 32) < 0; x++) {
                int dx = cx + x;
                if (dx < 0 || dx >= width) {
                    continue;
                }
                int byte_index = y * 4 + (x >>> 3);
                int bit = 0x80 >> (x & 7);
                // XXX: 根拠無しの推測　マウスカーソルデータを中途半端に書くと、足りない分は0扱いでその分だけオフセットが付いた状態のデータが描画される。Win3.1 64k色でこのHackを使用している
                int xor_bit = Integer.compareUnsigned(byte_index, remOffset) >= 0 ? ((ldu8(s_ga + GA1280A_STATE.cursor + GA1280A_STATE_anon.cursor_pattern + (byte_index - remOffset)) & bit) != 0 ? 1 : 0) : 0;
                int and_bit = Integer.compareUnsigned(byte_index + Ga1280adef_h.CURSOR_MASK_BYTES, remOffset) >= 0 ? ((ldu8(s_ga + GA1280A_STATE.cursor + GA1280A_STATE_anon.cursor_pattern + (byte_index + Ga1280adef_h.CURSOR_MASK_BYTES - remOffset)) & bit) != 0 ? 1 : 0) : 0;
                int p = dst + (dy * width + dx) * 4;
                if (and_bit == 0 && xor_bit == 0) {
                    st32(p, bg);
                } else if (and_bit == 0 && xor_bit != 0) {
                    st32(p, fg);
                } else if (and_bit != 0 && xor_bit != 0) {
                    st32(p, ld32(p) ^ 0x00ffffff);
                }
            }
        }
    }

    public static void ga1280a_ob(int port, int val) {
        final int fp = enter(16);
        int dat = val & 0xff;
        final int selector_p = fp + 0;
        final int offset_p = fp + 4;
        if (decode_port(port, selector_p, offset_p) == 0) {
            leave(fp + 16);
            return;
        }
        write_byte(ldu8(selector_p), ldu8(offset_p), dat);
        st8(ga1280a + GA1280A.reg + GA1280A_anon.b + (port >>> 8 & 0x1f) * 4 + (port & 3), dat);
        leave(fp + 16);
    }

    public static int ga1280a_ib(int port) {
        final int fp = enter(16);
        final int selector_p = fp + 0;
        final int offset_p = fp + 4;
        final int ret_p = fp + 8;
        if (decode_port(port, selector_p, offset_p) != 0 && read_byte(ldu8(selector_p), ldu8(offset_p), ret_p) != 0) {
            return leave(fp + 16, ldu8(ret_p));
        }
        return leave(fp + 16, ldu8(ga1280a + GA1280A.reg + GA1280A_anon.b + (port >>> 8 & 0x1f) * 4 + (port & 3)));
    }

    public static void ga1280a_ow(int port, int dat) {
        final int fp = enter(16);
        final int selector_p = fp + 0;
        final int offset_p = fp + 4;
        if (decode_port(port, selector_p, offset_p) == 0) {
            leave(fp + 16);
            return;
        }
        write_word(ldu8(selector_p), ldu8(offset_p) & ~1, dat);
        st16(ga1280a + GA1280A.reg + GA1280A_anon.w + (port >>> 8 & 0x1f) * 4 + (port >>> 1 & 1) * 2, dat);
        leave(fp + 16);
    }

    public static int ga1280a_iw(int port) {
        final int fp = enter(16);
        final int selector_p = fp + 0;
        final int offset_p = fp + 4;
        final int ret_p = fp + 8;
        if (decode_port(port, selector_p, offset_p) != 0 && read_word(ldu8(selector_p), ldu8(offset_p) & ~1, ret_p) != 0) {
            return leave(fp + 16, ldu16(ret_p));
        }
        return leave(fp + 16, ldu16(ga1280a + GA1280A.reg + GA1280A_anon.w + (port >>> 8 & 0x1f) * 4 + (port >>> 1 & 1) * 2));
    }

    public static int ga1280a_memp_read8(int address, int lpRetValue) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        final int value_p = fp + 4;
        if (mapped_register_offset(address, offset_p) != 0 && mapped_register_read_byte(ld32(offset_p), value_p) != 0) {
            st8(lpRetValue, ldu8(value_p));
            leave(fp + 16);
            return 1;
        }
        if (window_offset(address, offset_p) != 0) {
            st8(lpRetValue, host_window_read(ld32(offset_p)));
            leave(fp + 16);
            return 1;
        }
        if (flat_aperture_offset(address, 1, offset_p) != 0) {
            st8(lpRetValue, flat_aperture_read_byte_at_offset(ld32(offset_p)));
            leave(fp + 16);
            return 1;
        }
        leave(fp + 16);
        return 0;
    }

    public static int ga1280a_memp_read16(int address, int lpRetValue) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        final int value_p = fp + 4;
        if (mapped_register_offset(address, offset_p) != 0 && mapped_register_read_word(ld32(offset_p), value_p) != 0) {
            st16(lpRetValue, ldu16(value_p));
            leave(fp + 16);
            return 1;
        }
        if (flat_aperture_offset(address, 2, offset_p) != 0) {
            st16(lpRetValue, flat_aperture_read_word_at_offset(ld32(offset_p)));
            leave(fp + 16);
            return 1;
        }
        final int b0_p = fp + 8;
        final int b1_p = fp + 12;
        if (ga1280a_memp_read8(address, b0_p) != 0 && ga1280a_memp_read8(address + 1, b1_p) != 0) {
            st16(lpRetValue, ldu8(b0_p) | ldu8(b1_p) << 8);
            leave(fp + 16);
            return 1;
        }
        leave(fp + 16);
        return 0;
    }

    public static int ga1280a_memp_read32(int address, int lpRetValue) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        if (flat_aperture_offset(address, 4, offset_p) != 0) {
            st32(lpRetValue, flat_aperture_read_dword_at_offset(ld32(offset_p)));
            leave(fp + 16);
            return 1;
        }
        final int w0_p = fp + 4;
        final int w1_p = fp + 8;
        if (ga1280a_memp_read16(address, w0_p) != 0 && ga1280a_memp_read16(address + 2, w1_p) != 0) {
            st32(lpRetValue, ldu16(w0_p) | ldu16(w1_p) << 16);
            leave(fp + 16);
            return 1;
        }
        leave(fp + 16);
        return 0;
    }

    public static int ga1280a_memp_write8(int address, int value) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        if (window_offset(address, offset_p) != 0) {
            host_window_write(ld32(offset_p), value);
            leave(fp + 16);
            return 1;
        }
        if (mapped_register_offset(address, offset_p) != 0 && mapped_register_write_byte(ld32(offset_p), value) != 0) {
            leave(fp + 16);
            return 1;
        }
        if (flat_aperture_offset(address, 1, offset_p) != 0) {
            flat_aperture_write_byte_at_offset(ld32(offset_p), value);
            leave(fp + 16);
            return 1;
        }
        leave(fp + 16);
        return 0;
    }

    public static int ga1280a_memp_write16(int address, int value) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        if (mapped_register_offset(address, offset_p) != 0 && mapped_register_write_word(ld32(offset_p), value) != 0) {
            leave(fp + 16);
            return 1;
        }
        if (flat_aperture_offset(address, 2, offset_p) != 0) {
            flat_aperture_write_word_at_offset(ld32(offset_p), value);
            leave(fp + 16);
            return 1;
        }
        if (ga1280a_memp_write8(address, value & 0xff) != 0 && ga1280a_memp_write8(address + 1, value >> 8) != 0) {
            leave(fp + 16);
            return 1;
        }
        leave(fp + 16);
        return 0;
    }

    public static int ga1280a_memp_write32(int address, int value) {
        final int fp = enter(16);
        final int offset_p = fp + 0;
        if (flat_aperture_offset(address, 4, offset_p) != 0) {
            flat_aperture_write_dword_at_offset(ld32(offset_p), value);
            leave(fp + 16);
            return 1;
        }
        if (ga1280a_memp_write16(address, value & 0xffff) != 0 && ga1280a_memp_write16(address + 2, value >>> 16) != 0) {
            leave(fp + 16);
            return 1;
        }
        leave(fp + 16);
        return 0;
    }

    public static int ga1280a_drawGraphic() {
        int updated = ld32(ga1280a + GA1280A.updated);
        int paletteUpdated = ld32(ga1280a + GA1280A.paletteUpdated);
        st32(ga1280a + GA1280A.updated, 0);
        st32(ga1280a + GA1280A.paletteUpdated, 0);
        if (updated == 0 && paletteUpdated == 0) {
            return 0;
        }
        update_public_state();
        int width = ld32(s_ga + GA1280A_STATE.active_width);
        int height = ld32(s_ga + GA1280A_STATE.active_height);
        if (width == 0 || height == 0) {
            return 0;
        }
        st32(Wab.np2wab + NP2WAB.realWidth, width);
        st32(Wab.np2wab + NP2WAB.realHeight, height);
        if (Integer.compareUnsigned(width, 4096) > 0 || Integer.compareUnsigned(height, 4096) > 0) {
            return 0;
        }
        int framebuf = ld32(Wab.np2wabwnd + NP2WABWND.pBuffer);
        long start = (display_start() & 0xffffffffL) * (display_pixels_per_crtc_unit() & 0xffffffffL);
        // +1024 * 16; // DEBUG
        int pmw = pixel_map_width();
        int pmh = pixel_map_height();
        long map_pixels = (pmw & 0xffffffffL) * (pmh & 0xffffffffL);
        if (pmw == 0 || pmh == 0 || map_pixels == 0) {
            return 0;
        }
        start = Long.remainderUnsigned(start, map_pixels);
        for (int y = 0; Integer.compareUnsigned(y, height) < 0; y++) {
            long line = Long.remainderUnsigned(start + (y & 0xffffffffL) * (pmw & 0xffffffffL), map_pixels);
            for (int x = 0; Integer.compareUnsigned(x, width) < 0; x++) {
                long pos = Long.remainderUnsigned(line + (x & 0xffffffffL), map_pixels);
                int sx = (int) Long.remainderUnsigned(pos, pmw & 0xffffffffL);
                int sy = (int) Long.divideUnsigned(pos, pmw & 0xffffffffL);
                int pixel = read_packed_pixel(sx, sy);
                st32(framebuf + (y * width + x) * 4, pixel_to_xrgb(pixel));
            }
        }
        render_cursor(framebuf, width, height);
        return 1;
    }

    public static void ga1280a_reset(int pConfig) {
        Libc.memset(ga1280a, 0, GA1280A.SIZEOF);
        st8(ga1280a + GA1280A.enabled, ldu8(pConfig + NP2CFG.usega1280a));
        st32(ga1280a + GA1280A.width, Ga1280adef_h.DEFAULT_WIDTH);
        st32(ga1280a + GA1280A.height, Ga1280adef_h.DEFAULT_HEIGHT);
        init_state();
        ga1280a_update_memp_map();
        if (ldu8(ga1280a + GA1280A.enabled) != 0 && ldu8(pConfig + NP2CFG.uselgy98) != 0 && ldu16(pConfig + NP2CFG.lgy98io) >> 8 <= 0x20) {
        }
    }

    public static void ga1280a_bind() {
        ga1280a_update_memp_map();
        if (ldu8(ga1280a + GA1280A.enabled) != 0) {
            for (int i = 1; i < 0x20; i++) {
                for (int j = 0xd8; j <= 0xdb; j++) {
                    Iocore.iocore_attachout(j | i << 8, fp_ga1280a_ob);
                    Iocore.iocore_attachinp(j | i << 8, fp_ga1280a_ib);
                }
            }
            Iocore.iocore_attachout(Ga1280adef_h.FIXED_WINDOW_PORT, fp_ga1280a_ob);
            Iocore.iocore_attachinp(Ga1280adef_h.FIXED_WINDOW_PORT, fp_ga1280a_ib);
            Iocore.iocore_attachout(Ga1280adef_h.FIXED_WINDOW_PORT + 1, fp_ga1280a_ob);
            Iocore.iocore_attachinp(Ga1280adef_h.FIXED_WINDOW_PORT + 1, fp_ga1280a_ib);
        }
    }

    public static void ga1280a_unbind() {
        ga1280a_unregister_memp_map();
        for (int i = 1; i < 0x20; i++) {
            for (int j = 0xd8; j <= 0xdb; j++) {
                Iocore.iocore_detachout(j | i << 8);
                Iocore.iocore_detachinp(j | i << 8);
            }
        }
        Iocore.iocore_detachout(Ga1280adef_h.FIXED_WINDOW_PORT);
        Iocore.iocore_detachinp(Ga1280adef_h.FIXED_WINDOW_PORT);
        Iocore.iocore_detachout(Ga1280adef_h.FIXED_WINDOW_PORT + 1);
        Iocore.iocore_detachinp(Ga1280adef_h.FIXED_WINDOW_PORT + 1);
    }

    public static void ga1280a_shutdown() {
        ga1280a_unregister_memp_map();
        LinePoints_clear(s_line_points);
    }

    /**
     * GA-1280A state-save payload format.
     *   UINT32 version
     *   UINT32 payload_size
     * If ga1280a.enabled is zero, payload_size is zero and no structure blocks
     * follow.  Loading such a state resets GA-1280A to the disabled reset state.
     * If ga1280a.enabled is non-zero, the payload is:
     *     UINT32 ga1280a_size
     *     UINT8  ga1280a_data[ga1280a_size]
     *     UINT32 s_ga_size
     *     UINT8  s_ga_data[s_ga_size]
     * The top-level payload_size allows this module to skip future appended data.
     * Each structure also has its own size field so older states can zero-fill
     * missing tail fields and newer states can discard extra tail fields per
     * structure without shifting the following block.
     */
    public static int ga1280a_sfread_discard(int sfh, int size) {
        final int fp = enter(1024);
        final int discard = fp + 0;
        while (size != 0) {
            int step = Integer.compareUnsigned(size, 1024) < 0 ? size : 1024;
            int ret = Statsave.statflag_read(sfh, discard, step);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 1024);
                return ret;
            }
            size -= step;
        }
        leave(fp + 1024);
        return Statsave_h.STATFLAG_SUCCESS;
    }

    public static void ga1280a_sfload_disabled_state() {
        Libc.memset(ga1280a, 0, GA1280A.SIZEOF);
        st32(ga1280a + GA1280A.width, Ga1280adef_h.DEFAULT_WIDTH);
        st32(ga1280a + GA1280A.height, Ga1280adef_h.DEFAULT_HEIGHT);
        st8(ga1280a + GA1280A.enabled, 0);
        init_state();
        LinePoints_clear(s_line_points);
        ga1280a_update_memp_map();
    }

    public static int ga1280a_sfread_block(int sfh, int remaining, int data, int size) {
        final int fp = enter(16);
        final int size_p = fp + 0;
        st32(size_p, size);
        final int saved_size_p = fp + 4;
        st32(saved_size_p, 0);
        int copy_size = 0;
        int ret = 0;
        Libc.memset(data, 0, ld32(size_p));
        if (ld32(remaining) == 0) {
            leave(fp + 16);
            return Statsave_h.STATFLAG_SUCCESS;
        }
        if (Integer.compareUnsigned(ld32(remaining), 4) < 0) {
            leave(fp + 16);
            return Statsave_h.STATFLAG_FAILURE;
        }
        ret = Statsave.statflag_read(sfh, saved_size_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        st32(remaining, ld32(remaining) - 4);
        if (Integer.compareUnsigned(ld32(saved_size_p), ld32(remaining)) > 0) {
            leave(fp + 16);
            return Statsave_h.STATFLAG_FAILURE;
        }
        copy_size = ld32(Integer.compareUnsigned(ld32(saved_size_p), ld32(size_p)) < 0 ? saved_size_p : size_p);
        if (copy_size != 0) {
            ret = Statsave.statflag_read(sfh, data, copy_size);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 16);
                return ret;
            }
            st32(remaining, ld32(remaining) - copy_size);
        }
        if (Integer.compareUnsigned(ld32(saved_size_p), copy_size) > 0) {
            ret = ga1280a_sfread_discard(sfh, ld32(saved_size_p) - copy_size);
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 16);
                return ret;
            }
            st32(remaining, ld32(remaining) - (ld32(saved_size_p) - copy_size));
        }
        leave(fp + 16);
        return Statsave_h.STATFLAG_SUCCESS;
    }

    public static int ga1280a_sfsave(int sfh, int tbl) {
        final int fp = enter(16);
        final int tbl_p = fp + 0;
        st32(tbl_p, tbl);
        final int sfVersion_p = fp + 4;
        st32(sfVersion_p, 1);
        final int statLen_p = fp + 8;
        int ret = 0;
        final int size_p = fp + 12;
        st32(statLen_p, ldu8(ga1280a + GA1280A.enabled) != 0 ? 4 * 2 + GA1280A.SIZEOF + GA1280A_STATE.SIZEOF : 0);
        ret = Statsave.statflag_write(sfh, sfVersion_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        ret = Statsave.statflag_write(sfh, statLen_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        if (ld32(statLen_p) != 0) {
            st32(size_p, GA1280A.SIZEOF);
            ret = Statsave.statflag_write(sfh, size_p, 4);
            ret |= Statsave.statflag_write(sfh, ga1280a, ld32(size_p));
            st32(size_p, GA1280A_STATE.SIZEOF);
            ret |= Statsave.statflag_write(sfh, size_p, 4);
            ret |= Statsave.statflag_write(sfh, s_ga, ld32(size_p));
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 16);
                return ret;
            }
        }
        leave(fp + 16);
        return Statsave_h.STATFLAG_SUCCESS;
    }

    public static int ga1280a_sfload(int sfh, int tbl) {
        final int fp = enter(16);
        final int tbl_p = fp + 0;
        st32(tbl_p, tbl);
        final int sfVersion_p = fp + 4;
        st32(sfVersion_p, 0);
        final int statLen_p = fp + 8;
        st32(statLen_p, 0);
        final int remaining_p = fp + 12;
        int ret = 0;
        ret = Statsave.statflag_read(sfh, sfVersion_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        ret = Statsave.statflag_read(sfh, statLen_p, 4);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        if (ld32(statLen_p) == 0) {
            ga1280a_sfload_disabled_state();
            leave(fp + 16);
            return Statsave_h.STATFLAG_SUCCESS;
        }
        if (ld32(sfVersion_p) != 1) {
            leave(fp + 16);
            return Statsave_h.STATFLAG_VERSION;
        }
        st32(remaining_p, ld32(statLen_p));
        ret = ga1280a_sfread_block(sfh, remaining_p, ga1280a, GA1280A.SIZEOF);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        ret = ga1280a_sfread_block(sfh, remaining_p, s_ga, GA1280A_STATE.SIZEOF);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 16);
            return ret;
        }
        if (ld32(remaining_p) != 0) {
            ret = ga1280a_sfread_discard(sfh, ld32(remaining_p));
            if (ret != Statsave_h.STATFLAG_SUCCESS) {
                leave(fp + 16);
                return ret;
            }
        }
        if (ldu8(ga1280a + GA1280A.enabled) == 0) {
            ga1280a_sfload_disabled_state();
            leave(fp + 16);
            return Statsave_h.STATFLAG_SUCCESS;
        }
        LinePoints_clear(s_line_points);
        rebuild_mmio_cache();
        update_public_state();
        st32(ga1280a + GA1280A.updated, 1);
        st32(ga1280a + GA1280A.paletteUpdated, 1);
        ga1280a_update_memp_map();
        leave(fp + 16);
        return Statsave_h.STATFLAG_SUCCESS;
    }
}
