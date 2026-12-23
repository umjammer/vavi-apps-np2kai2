// ported from np2kai: wab/vga_int.h

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.struct.VGAState;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * vga_int.h
 */
@SuppressWarnings("unused")
public final class Vga_int_h {

    private Vga_int_h() {}

    public static final int mask16 = alloc(64, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(mask16, (0x00000000 & 0x000000ff) << 24 | (0x00000000 & 0x0000ff00) << 8 | (0x00000000 & 0x00ff0000) >> 8 | (0x00000000 & 0xff000000) >> 24, (0x000000ff & 0x000000ff) << 24 | (0x000000ff & 0x0000ff00) << 8 | (0x000000ff & 0x00ff0000) >> 8 | (0x000000ff & 0xff000000) >> 24, (0x0000ff00 & 0x000000ff) << 24 | (0x0000ff00 & 0x0000ff00) << 8 | (0x0000ff00 & 0x00ff0000) >> 8 | (0x0000ff00 & 0xff000000) >> 24, (0x0000ffff & 0x000000ff) << 24 | (0x0000ffff & 0x0000ff00) << 8 | (0x0000ffff & 0x00ff0000) >> 8 | (0x0000ffff & 0xff000000) >> 24, (0x00ff0000 & 0x000000ff) << 24 | (0x00ff0000 & 0x0000ff00) << 8 | (0x00ff0000 & 0x00ff0000) >> 8 | (0x00ff0000 & 0xff000000) >> 24, (0x00ff00ff & 0x000000ff) << 24 | (0x00ff00ff & 0x0000ff00) << 8 | (0x00ff00ff & 0x00ff0000) >> 8 | (0x00ff00ff & 0xff000000) >> 24, (0x00ffff00 & 0x000000ff) << 24 | (0x00ffff00 & 0x0000ff00) << 8 | (0x00ffff00 & 0x00ff0000) >> 8 | (0x00ffff00 & 0xff000000) >> 24, (0x00ffffff & 0x000000ff) << 24 | (0x00ffffff & 0x0000ff00) << 8 | (0x00ffffff & 0x00ff0000) >> 8 | (0x00ffffff & 0xff000000) >> 24, (0xff000000 & 0x000000ff) << 24 | (0xff000000 & 0x0000ff00) << 8 | (0xff000000 & 0x00ff0000) >> 8 | (0xff000000 & 0xff000000) >>> 24, (0xff0000ff & 0x000000ff) << 24 | (0xff0000ff & 0x0000ff00) << 8 | (0xff0000ff & 0x00ff0000) >> 8 | (0xff0000ff & 0xff000000) >>> 24, (0xff00ff00 & 0x000000ff) << 24 | (0xff00ff00 & 0x0000ff00) << 8 | (0xff00ff00 & 0x00ff0000) >> 8 | (0xff00ff00 & 0xff000000) >>> 24, (0xff00ffff & 0x000000ff) << 24 | (0xff00ffff & 0x0000ff00) << 8 | (0xff00ffff & 0x00ff0000) >> 8 | (0xff00ffff & 0xff000000) >>> 24, (0xffff0000 & 0x000000ff) << 24 | (0xffff0000 & 0x0000ff00) << 8 | (0xffff0000 & 0x00ff0000) >> 8 | (0xffff0000 & 0xff000000) >>> 24, (0xffff00ff & 0x000000ff) << 24 | (0xffff00ff & 0x0000ff00) << 8 | (0xffff00ff & 0x00ff0000) >> 8 | (0xffff00ff & 0xff000000) >>> 24, (0xffffff00 & 0x000000ff) << 24 | (0xffffff00 & 0x0000ff00) << 8 | (0xffffff00 & 0x00ff0000) >> 8 | (0xffffff00 & 0xff000000) >>> 24, (0xffffffff & 0x000000ff) << 24 | (0xffffffff & 0x0000ff00) << 8 | (0xffffffff & 0x00ff0000) >> 8 | (0xffffffff & 0xff000000) >>> 24);
    }

    public static int c6_to_8(int v) {
        int b = 0;
        v &= 0x3f;
        b = v & 1;
        return v << 2 | b << 1 | b;
    }

    public static void vga_common_init(int s, int vga_ram_base, int vga_ram_offset, int vga_ram_size) {
    }

    public static void vga_init(int s) {
    }

    public static void vga_reset(int s) {
    }

    public static void vga_dirty_log_start(int s) {
    }

    public static void vga_dirty_log_stop(int s) {
    }

    public static int vga_mem_readb(int opaque, int addr) {
        int s = opaque;
        int memory_map_mode = 0;
        int plane = 0;
        int ret = 0;
        // convert to VGA memory offset
        memory_map_mode = ldu8(s + VGAState.gr + 6) >> 2 & 3;
        addr &= 0x1ffff;
        switch (memory_map_mode) {
        case 0:
            break;
        case 1:
            if (Integer.compareUnsigned(addr, 0x10000) >= 0) {
                return 0xff;
            }
            addr += ld32(s + VGAState.bank_offset);
            break;
        case 2:
            addr -= 0x10000;
            if (Integer.compareUnsigned(addr, 0x8000) >= 0) {
                return 0xff;
            }
            break;
        default:
        case 3:
            addr -= 0x18000;
            if (Integer.compareUnsigned(addr, 0x8000) >= 0) {
                return 0xff;
            }
            break;
        }
        if ((ldu8(s + VGAState.sr + 4) & 0x08) != 0) {
            // chain 4 mode : simplest access
            ret = ldu8(ld32(s + VGAState.vram_ptr) + addr);
        } else if ((ldu8(s + VGAState.gr + 5) & 0x10) != 0) {
            // odd/even mode (aka text mode mapping)
            plane = ldu8(s + VGAState.gr + 4) & 2 | addr & 1;
            ret = ldu8(ld32(s + VGAState.vram_ptr) + ((addr & ~1) << 1 | plane));
        } else {
            // standard VGA latched access
            st32(s + VGAState.latch, ld32(ld32(s + VGAState.vram_ptr) + addr * 4));
            if ((ldu8(s + VGAState.gr + 5) & 0x08) == 0) {
                // read mode 0
                plane = ldu8(s + VGAState.gr + 4);
                ret = ld32(s + VGAState.latch) >>> plane * 8 & 0xff;
            } else {
                // read mode 1
                ret = (ld32(s + VGAState.latch) ^ ld32(mask16 + ldu8(s + VGAState.gr + 2) * 4)) & ld32(mask16 + ldu8(s + VGAState.gr + 7) * 4);
                ret |= ret >>> 16;
                ret |= ret >>> 8;
                ret = ~ret & 0xff;
            }
        }
        return ret;
    }

    public static void vga_mem_writeb(int opaque, int addr, int val) {
        int s = opaque;
        int memory_map_mode = 0;
        int plane = 0;
        int write_mode = 0;
        int b = 0;
        int func_select = 0;
        int mask = 0;
        int write_mask = 0;
        int bit_mask = 0;
        int set_mask = 0;
        // val = ((val & 0x3) << 6) | ((val & 0xc) << 2) | ((val & 0x30) >> 2) | ((val & 0xc0) >> 4);
        // convert to VGA memory offset
        memory_map_mode = ldu8(s + VGAState.gr + 6) >> 2 & 3;
        addr &= 0x1ffff;
        switch (memory_map_mode) {
        case 0:
            break;
        case 1:
            if (Integer.compareUnsigned(addr, 0x10000) >= 0) {
                return;
            }
            addr += ld32(s + VGAState.bank_offset);
            break;
        case 2:
            addr -= 0x10000;
            if (Integer.compareUnsigned(addr, 0x8000) >= 0) {
                return;
            }
            break;
        default:
        case 3:
            addr -= 0x18000;
            if (Integer.compareUnsigned(addr, 0x8000) >= 0) {
                return;
            }
            break;
        }
        if ((ldu8(s + VGAState.sr + 4) & 0x08) != 0) {
            // chain 4 mode : simplest access
            plane = addr & 3;
            mask = 1 << plane;
            if ((ldu8(s + VGAState.sr + 2) & mask) != 0) {
                st8(ld32(s + VGAState.vram_ptr) + addr, val & 0xff);
                st32(s + VGAState.plane_updated, ld32(s + VGAState.plane_updated) | mask);
                // only used to detect font change
                Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + VGAState.vram_offset) + addr);
            }
        } else if ((ldu8(s + VGAState.gr + 5) & 0x10) != 0) {
            // odd/even mode (aka text mode mapping)
            plane = ldu8(s + VGAState.gr + 4) & 2 | addr & 1;
            mask = 1 << plane;
            if ((ldu8(s + VGAState.sr + 2) & mask) != 0) {
                addr = (addr & ~1) << 1 | plane;
                st8(ld32(s + VGAState.vram_ptr) + addr, val & 0xff);
                st32(s + VGAState.plane_updated, ld32(s + VGAState.plane_updated) | mask);
                // only used to detect font change
                Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + VGAState.vram_offset) + addr);
            }
        } else {
            L1: {
                // standard VGA latched access
                write_mode = ldu8(s + VGAState.gr + 5) & 3;
                switch (write_mode) {
                default:
                case 0:
                    b = ldu8(s + VGAState.gr + 3) & 7;
                    val = (val >>> b | val << 8 - b) & 0xff;
                    val |= val << 8;
                    val |= val << 16;
                    // apply set/reset mask
                    set_mask = ld32(mask16 + ldu8(s + VGAState.gr + 1) * 4);
                    val = val & ~set_mask | ld32(mask16 + ldu8(s + VGAState.gr) * 4) & set_mask;
                    bit_mask = ldu8(s + VGAState.gr + 8);
                    break;
                case 1:
                    val = ld32(s + VGAState.latch);
                    break L1;
                case 2:
                    val = ld32(mask16 + (val & 0x0f) * 4);
                    bit_mask = ldu8(s + VGAState.gr + 8);
                    break;
                case 3:
                    b = ldu8(s + VGAState.gr + 3) & 7;
                    val = val >>> b | val << 8 - b;
                    bit_mask = ldu8(s + VGAState.gr + 8) & val;
                    val = ld32(mask16 + ldu8(s + VGAState.gr) * 4);
                    break;
                }
                // apply logical operation
                func_select = ldu8(s + VGAState.gr + 3) >> 3;
                switch (func_select) {
                case 0:
                default:
                    break;
                case 1:
                    val &= ld32(s + VGAState.latch);
                    break;
                case 2:
                    val |= ld32(s + VGAState.latch);
                    break;
                case 3:
                    val ^= ld32(s + VGAState.latch);
                    break;
                }
                // apply bit mask
                bit_mask |= bit_mask << 8;
                bit_mask |= bit_mask << 16;
                val = val & bit_mask | ld32(s + VGAState.latch) & ~bit_mask;
            }
            mask = ldu8(s + VGAState.sr + 2);
            st32(s + VGAState.plane_updated, ld32(s + VGAState.plane_updated) | mask);
            // only used to detect font change
            write_mask = ld32(mask16 + mask * 4);
            write_mask = (write_mask & 0xff) << 24 | (write_mask & 0xff00) << 8 | (write_mask & 0xff0000) >> 8 | (write_mask & 0xff000000) >>> 24;
            // XXX: なんかひっくり返さないと駄目
            st32(ld32(s + VGAState.vram_ptr) + addr * 4, ld32(ld32(s + VGAState.vram_ptr) + addr * 4) & ~write_mask | val & write_mask);
            Cirrus_vga_h.cpu_physical_memory_set_dirty(ld32(s + VGAState.vram_offset) + (addr << 2));
        }
    }

    public static void vga_invalidate_scanlines(int s, int y1, int y2) {
        int y = 0;
        if (y1 >= 2048) {
            return;
        }
        if (y2 >= 2048) {
            y2 = 2048;
        }
        for (y = y1; y < y2; y++) {
            st32(s + VGAState.invalidated_y_table + (y >> 5) * 4, ld32(s + VGAState.invalidated_y_table + (y >> 5) * 4) | 1 << (y & 0x1f));
        }
    }

    public static int ppm_save(int filename, int ds) {
        return 0;
    }

    public static void vga_draw_cursor_line(int d1, int src1, int poffset, int w, int color0, int color1, int color_xor) {
        int plane0 = 0;
        int plane1 = 0;
        int x = 0;
        int b0 = 0;
        int b1 = 0;
        int d = 0;
        d = d1;
        plane0 = src1;
        plane1 = src1 + poffset;
        for (x = 0; x < w; x++) {
            b0 = ldu8(plane0 + (x >> 3)) >> 7 - (x & 7) & 1;
            b1 = ldu8(plane1 + (x >> 3)) >> 7 - (x & 7) & 1;
            switch (b0 | b1 << 1) {
            case 0:
                break;
            case 1:
                st32(d, ld32(d) ^ color_xor);
                st32(d, ld32(d) | 0xff000000);
                break;
            case 2:
                st32(d, color0);
                st32(d, ld32(d) | 0xff000000);
                break;
            case 3:
                st32(d, color1);
                st32(d, ld32(d) | 0xff000000);
                break;
            }
            d += 4;
        }
    }
}
