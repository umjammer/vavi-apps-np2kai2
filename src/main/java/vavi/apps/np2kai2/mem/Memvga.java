// ported from np2kai: mem/memvga.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pegc;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._PEGC;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memvga.c
 */
@SuppressWarnings("unused")
public final class Memvga {

    private Memvga() {}

    public static final int fp_memvga0_rd16 = fn((Fn.I_I) Memvga::memvga0_rd16);
    public static final int fp_memvga0_rd32 = fn((Fn.I_I) Memvga::memvga0_rd32);
    public static final int fp_memvga0_rd8 = fn((Fn.I_I) Memvga::memvga0_rd8);
    public static final int fp_memvga0_wr16 = fn((Fn.V_II) Memvga::memvga0_wr16);
    public static final int fp_memvga0_wr32 = fn((Fn.V_II) Memvga::memvga0_wr32);
    public static final int fp_memvga0_wr8 = fn((Fn.V_II) Memvga::memvga0_wr8);
    public static final int fp_memvga1_rd16 = fn((Fn.I_I) Memvga::memvga1_rd16);
    public static final int fp_memvga1_rd32 = fn((Fn.I_I) Memvga::memvga1_rd32);
    public static final int fp_memvga1_rd8 = fn((Fn.I_I) Memvga::memvga1_rd8);
    public static final int fp_memvga1_wr16 = fn((Fn.V_II) Memvga::memvga1_wr16);
    public static final int fp_memvga1_wr32 = fn((Fn.V_II) Memvga::memvga1_wr32);
    public static final int fp_memvga1_wr8 = fn((Fn.V_II) Memvga::memvga1_wr8);
    public static final int fp_memvgaf_rd16 = fn((Fn.I_I) Memvga::memvgaf_rd16);
    public static final int fp_memvgaf_rd32 = fn((Fn.I_I) Memvga::memvgaf_rd32);
    public static final int fp_memvgaf_rd8 = fn((Fn.I_I) Memvga::memvgaf_rd8);
    public static final int fp_memvgaf_wr16 = fn((Fn.V_II) Memvga::memvgaf_wr16);
    public static final int fp_memvgaf_wr32 = fn((Fn.V_II) Memvga::memvgaf_wr32);
    public static final int fp_memvgaf_wr8 = fn((Fn.V_II) Memvga::memvgaf_wr8);
    public static final int fp_memvgaio_rd16 = fn((Fn.I_I) Memvga::memvgaio_rd16);
    public static final int fp_memvgaio_rd32 = fn((Fn.I_I) Memvga::memvgaio_rd32);
    public static final int fp_memvgaio_rd8 = fn((Fn.I_I) Memvga::memvgaio_rd8);
    public static final int fp_memvgaio_wr16 = fn((Fn.V_II) Memvga::memvgaio_wr16);
    public static final int fp_memvgaio_wr32 = fn((Fn.V_II) Memvga::memvgaio_wr32);
    public static final int fp_memvgaio_wr8 = fn((Fn.V_II) Memvga::memvgaio_wr8);

    /**
     * ---- flat (PEGC 0F00000h-00F80000h Memory Access ?)
     */
    public static int memvgaf_rd8(int address) {
        if ((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x002) & 0x1) == 0) {
            return 0xff;
        }
        return ldu8(Vram.vramex + (address & 0x7ffff));
    }

    public static void memvgaf_wr8(int address, int value) {
        int bit = 0;
        if ((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x002) & 0x1) == 0) {
            return;
        }
        address = address & 0x7ffff;
        st8(Vram.vramex + address, value);
        bit = (address & 0x40000) != 0 ? 2 : 1;
        st8(Vram.vramupdate + (address >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (address >>> 3 & 0x7fff)) | bit);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
    }

    public static int memvgaf_rd16(int address) {
        if ((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x002) & 0x1) == 0) {
            return 0xffff;
        }
        address = address & 0x7ffff;
        return ldu8(Vram.vramex + address) | ldu8(Vram.vramex + address + 1) << 8;
    }

    public static void memvgaf_wr16(int address, int value) {
        int bit = 0;
        if ((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x002) & 0x1) == 0) {
            return;
        }
        address = address & 0x7ffff;
        st8(Vram.vramex + address, value & 0xff);
        st8(Vram.vramex + address + 1, value >> 8);
        bit = (address & 0x40000) != 0 ? 2 : 1;
        st8(Vram.vramupdate + (address + 0 >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (address + 0 >>> 3 & 0x7fff)) | bit);
        st8(Vram.vramupdate + (address + 1 >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (address + 1 >>> 3 & 0x7fff)) | bit);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
    }

    public static int memvgaf_rd32(int address) {
        int r = memvgaf_rd16(address);
        r |= memvgaf_rd16(address + 2) << 16;
        return r;
    }

    public static void memvgaf_wr32(int address, int value) {
        memvgaf_wr16(address, value & 0xffff);
        memvgaf_wr16(address + 2, value >>> 16);
    }

    /**
     * ---- 8086 bank memory (PEGC memvga0:A8000h-AFFFFh, memvga1:B0000h-B7FFFh Bank(Packed-pixel Mode) or Plane Access(Plane Mode))
     */
    public static int memvga0_rd8(int address) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            return 0;
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 0 * 0x8000;
                return ldu8(Vram.vramex + addr);
            }
        }
    }

    public static int memvga1_rd8(int address) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            return 0;
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1 + 2) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 1 * 0x8000;
                return ldu8(Vram.vramex + addr);
            }
        }
    }

    public static void memvga0_wr8(int address, int value) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                int bit = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 0 * 0x8000;
                st8(Vram.vramex + addr, value);
                bit = (addr & 0x40000) != 0 ? 2 : 1;
                st8(Vram.vramupdate + (addr >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr >>> 3 & 0x7fff)) | bit);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
            }
        }
    }

    public static void memvga1_wr8(int address, int value) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                int bit = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1 + 2) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 1 * 0x8000;
                st8(Vram.vramex + addr, value);
                bit = (addr & 0x40000) != 0 ? 2 : 1;
                st8(Vram.vramupdate + (addr >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr >>> 3 & 0x7fff)) | bit);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
            }
        }
    }

    public static int memvga0_rd16(int address) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            return Pegc.pegc_memvgaplane_rd16(address);
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 0 * 0x8000;
                return ldu8(Vram.vramex + addr) | ldu8(Vram.vramex + addr + 1) << 8;
            }
        }
    }

    public static int memvga1_rd16(int address) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            return Pegc.pegc_memvgaplane_rd16(address);
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1 + 2) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 1 * 0x8000;
                return ldu8(Vram.vramex + addr) | ldu8(Vram.vramex + addr + 1) << 8;
            }
        }
    }

    public static void memvga0_wr16(int address, int value) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            Pegc.pegc_memvgaplane_wr16(address, value);
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                int bit = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 0 * 0x8000;
                st8(Vram.vramex + addr, value & 0xff);
                st8(Vram.vramex + addr + 1, value >> 8);
                bit = (addr & 0x40000) != 0 ? 2 : 1;
                st8(Vram.vramupdate + (addr + 0 >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr + 0 >>> 3 & 0x7fff)) | bit);
                st8(Vram.vramupdate + (addr + 1 >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr + 1 >>> 3 & 0x7fff)) | bit);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
            }
        }
    }

    public static void memvga1_wr16(int address, int value) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            Pegc.pegc_memvgaplane_wr16(address, value);
        } else {
            // Packed-pixel Mode
            {
                int addr = 0;
                int bit = 0;
                addr = (ldu8(Vram.vramop + _VRAMOP.mio1 + 2) & 15) << 15;
                addr += address;
                addr -= 0xa8000 + 1 * 0x8000;
                st8(Vram.vramex + addr, value & 0xff);
                st8(Vram.vramex + addr + 1, value >> 8);
                bit = (addr & 0x40000) != 0 ? 2 : 1;
                st8(Vram.vramupdate + (addr + 0 >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr + 0 >>> 3 & 0x7fff)) | bit);
                st8(Vram.vramupdate + (addr + 1 >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr + 1 >>> 3 & 0x7fff)) | bit);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
            }
        }
    }

    public static int memvga0_rd32(int address) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            return Pegc.pegc_memvgaplane_rd32(address);
        } else {
            // Packed-pixel Mode
            return memvga0_rd16(address) | memvga0_rd16(address + 2) << 16;
        }
    }

    public static int memvga1_rd32(int address) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            return Pegc.pegc_memvgaplane_rd32(address);
        } else {
            // Packed-pixel Mode
            return memvga1_rd16(address) | memvga1_rd16(address + 2) << 16;
        }
    }

    public static void memvga0_wr32(int address, int value) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            Pegc.pegc_memvgaplane_wr32(address, value);
        } else {
            // Packed-pixel Mode
            memvga0_wr16(address, value & 0xffff);
            memvga0_wr16(address + 2, value >>> 16);
        }
    }

    public static void memvga1_wr32(int address, int value) {
        if (ldu8(Iocore.pegc + _PEGC.enable) != 0 && (ldu8(Vram.vramop + _VRAMOP.mio2) & 0x1) != 0) {
            // Plane Mode
            Pegc.pegc_memvgaplane_wr32(address, value);
        } else {
            // Packed-pixel Mode
            memvga1_wr16(address, value & 0xffff);
            memvga1_wr16(address + 2, value >>> 16);
        }
    }

    /**
     * ---- 8086 bank I/O (PEGC E0000h-E7FFFh MMIO)
     */
    public static int memvgaio_rd8(int address) {
        int pos = 0;
        // PEGC pattern register has two logical views.  Do not expose the backing
        // mio2[] bytes directly; the pixel view is a transpose of the plane view.
        if (Integer.compareUnsigned(address, 0xe0120) >= 0 && Integer.compareUnsigned(address, 0xe0200) < 0) {
            pos = address - 0xe0100;
            return Pegc.pegc_pattern_rd8(pos);
        }
        pos = address - 0xe0004;
        if (Integer.compareUnsigned(pos, 4) < 0) {
            return ldu8(Vram.vramop + _VRAMOP.mio1 + pos);
        }
        pos = address - 0xe0100;
        if (Integer.compareUnsigned(pos, 0x20) < 0) {
            return ldu8(Vram.vramop + _VRAMOP.mio2 + pos);
        }
        return 0x00;
    }

    public static void memvgaio_wr8(int address, int value) {
        int pos = 0;
        if (Integer.compareUnsigned(address, 0xe0120) >= 0 && Integer.compareUnsigned(address, 0xe0200) < 0) {
            pos = address - 0xe0100;
            Pegc.pegc_pattern_wr8(pos, value);
            return;
        }
        pos = address - 0xe0004;
        if (Integer.compareUnsigned(pos, 4) < 0) {
            st8(Vram.vramop + _VRAMOP.mio1 + pos, value);
            return;
        }
        pos = address - 0xe0100;
        if (Integer.compareUnsigned(pos, 0x20) < 0) {
            if (pos == 0x000) {
                if (ldu8(Iocore.pegc + _PEGC.enable) != 0) {
                    value = value & 0x1;
                } else {
                    value = 0x0;
                }
            }
            st8(Vram.vramop + _VRAMOP.mio2 + pos, value);
            if (pos == 0x008 || pos == 0x008 + 1 || pos == 0x010 || pos == 0x010 + 1 || pos == 0x012 || pos == 0x012 + 1) {
                Pegc.pegc_transfer_reset();
            }
        }
    }

    public static int memvgaio_rd16(int address) {
        int ret = 0;
        ret = memvgaio_rd8(address);
        ret = ret | memvgaio_rd8(address + 1) << 8;
        return ret;
    }

    public static void memvgaio_wr16(int address, int value) {
        int pos = 0;
        if (Integer.compareUnsigned(address, 0xe0120) >= 0 && Integer.compareUnsigned(address, 0xe0200) < 0) {
            pos = address - 0xe0100;
            Pegc.pegc_pattern_wr16(pos, value);
            return;
        }
        memvgaio_wr8(address, value & 0xff);
        memvgaio_wr8(address + 1, value >> 8);
    }

    public static int memvgaio_rd32(int address) {
        int ret = 0;
        ret = memvgaio_rd8(address);
        ret |= memvgaio_rd8(address + 1) << 8;
        ret |= memvgaio_rd8(address + 2) << 16;
        ret |= memvgaio_rd8(address + 3) << 24;
        return ret;
    }

    public static void memvgaio_wr32(int address, int value) {
        int pos = 0;
        if (Integer.compareUnsigned(address, 0xe0120) >= 0 && Integer.compareUnsigned(address, 0xe0200) < 0) {
            pos = address - 0xe0100;
            Pegc.pegc_pattern_wr32(pos, value);
            return;
        }
        memvgaio_wr16(address, value & 0xffff);
        memvgaio_wr16(address + 2, value >>> 16);
    }
}
