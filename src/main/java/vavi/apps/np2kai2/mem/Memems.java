// ported from np2kai: mem/memems.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386EXT;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memems.c
 */
@SuppressWarnings("unused")
public final class Memems {

    private Memems() {}

    public static final int fp_memems_rd16 = fn((Fn.I_I) Memems::memems_rd16);
    public static final int fp_memems_rd32 = fn((Fn.I_I) Memems::memems_rd32);
    public static final int fp_memems_rd8 = fn((Fn.I_I) Memems::memems_rd8);
    public static final int fp_memems_wr16 = fn((Fn.V_II) Memems::memems_wr16);
    public static final int fp_memems_wr32 = fn((Fn.V_II) Memems::memems_wr32);
    public static final int fp_memems_wr8 = fn((Fn.V_II) Memems::memems_wr8);

    public static int memems_rd8(int address) {
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address >>> 14 & 3) * 4) + (address & 0x3fff));
    }

    public static int memems_rd16(int address) {
        int ptr = 0;
        int ret = 0;
        if ((address & 0x3fff) != 0x3fff) {
            ptr = ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address >>> 14 & 3) * 4) + (address & 0x3fff);
            return ldu8(ptr) | ldu8(ptr + 1) << 8;
        } else {
            ret = ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address >>> 14 & 3) * 4) + 0x3fff);
            ret = ret + (ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address + 1 >>> 14 & 3) * 4)) << 8) & 0xffff;
            return ret;
        }
    }

    public static int memems_rd32(int address) {
        int r = memems_rd16(address);
        r |= memems_rd16(address + 2) << 16;
        return r;
    }

    public static void memems_wr8(int address, int value) {
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address >>> 14 & 3) * 4) + (address & 0x3fff), value);
    }

    public static void memems_wr16(int address, int value) {
        int ptr = 0;
        if ((address & 0x3fff) != 0x3fff) {
            ptr = ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address >>> 14 & 3) * 4) + (address & 0x3fff);
            st8(ptr, value & 0xff);
            st8(ptr + 1, value >> 8);
        } else {
            st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address >>> 14 & 3) * 4) + 0x3fff, value & 0xff);
            st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.ems + (address + 1 >>> 14 & 3) * 4), value >> 8);
        }
    }

    public static void memems_wr32(int address, int value) {
        memems_wr16(address, value & 0xffff);
        memems_wr16(address + 2, value >>> 16);
    }
}
