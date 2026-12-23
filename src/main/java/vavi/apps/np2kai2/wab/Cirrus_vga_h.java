// ported from np2kai: wab/cirrus_vga.h

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cirrus_vga.h
 */
@SuppressWarnings("unused")
public final class Cirrus_vga_h {

    private Cirrus_vga_h() {}

    /**
     *  つくらんといかんね
     */
    public static int isa_mem_base = 0;

    public static void cpu_physical_memory_set_dirty(int addr) {
    }

    public static void vga_hw_update() {
    }

    public static void qemu_console_copy(int ds, int src_x, int src_y, int dst_x, int dst_y, int w, int h) {
    }

    /**
     * {
     * if (is_graphic_console()) {
     * dpy_copy(ds, src_x, src_y, dst_x, dst_y, w, h);
     * }
     * }
     */
    public static void cpu_physical_sync_dirty_bitmap(int start_addr, int end_addr) {
    }

    public static int register_ioport_write(int start, int length, int size, int func, int opaque) {
        return 0;
    }

    public static int register_ioport_read(int start, int length, int size, int func, int opaque) {
        return 0;
    }

    /**
     * int cpu_register_io_memory(int io_index, CPUReadMemoryFunc **mem_read, CPUWriteMemoryFunc **mem_write, void *opaque){return 0;}
     */
    public static int cpu_register_io_memory(int io_index, int mem_read, int mem_write, int opaque) {
        // int i, subwidth = 0;
        // if (io_index <= 0) {
        // io_index = 0;
        // } else {
        // if (io_index >= IO_MEM_NB_ENTRIES)
        // return -1;
        // }
        // for(i = 0;i < 3; i++) {
        // if (!mem_read[i] || !mem_write[i])
        // subwidth = IO_MEM_SUBWIDTH;
        // io_mem_read[io_index][i] = mem_read[i];
        // io_mem_write[io_index][i] = mem_write[i];
        // }
        // io_mem_opaque[io_index] = opaque;
        // return (io_index << IO_MEM_SHIFT) | subwidth;
        return 0;
    }

    public static void qemu_register_coalesced_mmio(int addr, int size) {
    }

    public static int cpu_get_io_memory_write(int io_index) {
        return 0;
    }

    public static int cpu_get_io_memory_read(int io_index) {
        return 0;
    }

    public static void qemu_register_reset(int func, int opaque) {
    }

    public static void qemu_free(int ptr) {
        Libc.free(ptr);
    }

    public static int qemu_malloc(int size) {
        return Libc.malloc(size);
    }

    public static int qemu_mallocz(int size) {
        int ptr = 0;
        ptr = qemu_malloc(size);
        if (ptr == 0) {
            return 0;
        }
        Libc.memset(ptr, 0, size);
        return ptr;
    }
}
