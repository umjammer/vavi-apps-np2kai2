// ported from np2kai: mem/memepp.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memepp.c
 */
@SuppressWarnings("unused")
public final class Memepp {

    private Memepp() {}

    public static final int fp_memd000_wr16 = fn((Fn.V_II) Memepp::memd000_wr16);
    public static final int fp_memd000_wr32 = fn((Fn.V_II) Memepp::memd000_wr32);
    public static final int fp_memd000_wr8 = fn((Fn.V_II) Memepp::memd000_wr8);
    public static final int fp_memepson_wr16 = fn((Fn.V_II) Memepp::memepson_wr16);
    public static final int fp_memepson_wr32 = fn((Fn.V_II) Memepp::memepson_wr32);
    public static final int fp_memepson_wr8 = fn((Fn.V_II) Memepp::memepson_wr8);
    public static final int fp_memf800_rd16 = fn((Fn.I_I) Memepp::memf800_rd16);
    public static final int fp_memf800_rd32 = fn((Fn.I_I) Memepp::memf800_rd32);
    public static final int fp_memf800_rd8 = fn((Fn.I_I) Memepp::memf800_rd8);

    /**
     * ---- EPP-ROM
     */
    public static void memd000_wr8(int address, int value) {
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & 1 << (address >>> 12 & 15)) != 0) {
            st8(Cpumem.mem + address, value);
        }
    }

    public static void memd000_wr16(int address, int value) {
        int ptr = 0;
        int bit = 0;
        ptr = Cpumem.mem + address;
        bit = 1 << (address >>> 12 & 15);
        if ((address + 1 & 0xfff) != 0) {
            if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & bit) != 0) {
                st8(ptr, value & 0xff);
                st8(ptr + 1, value >> 8);
            }
        } else {
            if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & bit) != 0) {
                st8(ptr, value & 0xff);
            }
            if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & bit << 1) != 0) {
                st8(ptr + 1, value >> 8);
            }
        }
    }

    public static void memd000_wr32(int address, int value) {
        memd000_wr16(address, value & 0xffff);
        memd000_wr16(address + 2, value >>> 16);
    }

    /**
     * ---- ITF
     */
    public static int memf800_rd8(int address) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.itfbank) != 0) {
            address += 0x100000;
        }
        return ldu8(Cpumem.mem + address);
    }

    public static int memf800_rd16(int address) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.itfbank) != 0) {
            address += 0x100000;
        }
        return ldu8(Cpumem.mem + address) | ldu8(Cpumem.mem + address + 1) << 8;
    }

    public static int memf800_rd32(int address) {
        int r = memf800_rd16(address);
        r |= memf800_rd16(address + 2) << 16;
        return r;
    }

    /**
     * ---- EPSON ROM
     */
    public static void memepson_wr8(int address, int value) {
        st8(Cpumem.mem + (address + 0x1c8000 - 0xe8000), value);
    }

    public static void memepson_wr16(int address, int value) {
        int ptr = 0;
        ptr = Cpumem.mem + (address + 0x1c8000 - 0xe8000);
        st8(ptr, value & 0xff);
        st8(ptr + 1, value >> 8);
    }

    public static void memepson_wr32(int address, int value) {
        memepson_wr16(address, value & 0xffff);
        memepson_wr16(address + 2, value >>> 16);
    }
}
