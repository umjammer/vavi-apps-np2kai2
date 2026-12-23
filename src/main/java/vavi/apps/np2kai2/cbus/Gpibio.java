// ported from np2kai: cbus/gpibio.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._GPIB;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gpibio.c
 */
@SuppressWarnings("unused")
public final class Gpibio {

    private Gpibio() {}

    public static final int gpib = alloc(_GPIB.SIZEOF, 4);
    public static final int gpib_o = alloc(64, 4);
    public static final int gpib_i = alloc(64, 4);
    public static int gpib_ob_cmd = 0;

    public static final int fp_gpib_i0 = fn((Fn.I_I) Gpibio::gpib_i0);
    public static final int fp_gpib_i1 = fn((Fn.I_I) Gpibio::gpib_i1);
    public static final int fp_gpib_i2 = fn((Fn.I_I) Gpibio::gpib_i2);
    public static final int fp_gpib_i3 = fn((Fn.I_I) Gpibio::gpib_i3);
    public static final int fp_gpib_i4 = fn((Fn.I_I) Gpibio::gpib_i4);
    public static final int fp_gpib_i5 = fn((Fn.I_I) Gpibio::gpib_i5);
    public static final int fp_gpib_i6 = fn((Fn.I_I) Gpibio::gpib_i6);
    public static final int fp_gpib_i7 = fn((Fn.I_I) Gpibio::gpib_i7);
    public static final int fp_gpib_i8 = fn((Fn.I_I) Gpibio::gpib_i8);
    public static final int fp_gpib_i9 = fn((Fn.I_I) Gpibio::gpib_i9);
    public static final int fp_gpib_i99 = fn((Fn.I_I) Gpibio::gpib_i99);
    public static final int fp_gpib_i9b = fn((Fn.I_I) Gpibio::gpib_i9b);
    public static final int fp_gpib_ia = fn((Fn.I_I) Gpibio::gpib_ia);
    public static final int fp_gpib_ib = fn((Fn.I_I) Gpibio::gpib_ib);
    public static final int fp_gpib_ic = fn((Fn.I_I) Gpibio::gpib_ic);
    public static final int fp_gpib_id = fn((Fn.I_I) Gpibio::gpib_id);
    public static final int fp_gpib_ie = fn((Fn.I_I) Gpibio::gpib_ie);
    public static final int fp_gpib_if = fn((Fn.I_I) Gpibio::gpib_if);
    public static final int fp_gpib_o0 = fn((Fn.V_II) Gpibio::gpib_o0);
    public static final int fp_gpib_o1 = fn((Fn.V_II) Gpibio::gpib_o1);
    public static final int fp_gpib_o2 = fn((Fn.V_II) Gpibio::gpib_o2);
    public static final int fp_gpib_o3 = fn((Fn.V_II) Gpibio::gpib_o3);
    public static final int fp_gpib_o4 = fn((Fn.V_II) Gpibio::gpib_o4);
    public static final int fp_gpib_o5 = fn((Fn.V_II) Gpibio::gpib_o5);
    public static final int fp_gpib_o6 = fn((Fn.V_II) Gpibio::gpib_o6);
    public static final int fp_gpib_o7 = fn((Fn.V_II) Gpibio::gpib_o7);
    public static final int fp_gpib_o8 = fn((Fn.V_II) Gpibio::gpib_o8);
    public static final int fp_gpib_o9 = fn((Fn.V_II) Gpibio::gpib_o9);
    public static final int fp_gpib_oa = fn((Fn.V_II) Gpibio::gpib_oa);
    public static final int fp_gpib_ob = fn((Fn.V_II) Gpibio::gpib_ob);
    public static final int fp_gpib_oc = fn((Fn.V_II) Gpibio::gpib_oc);
    public static final int fp_gpib_od = fn((Fn.V_II) Gpibio::gpib_od);
    public static final int fp_gpib_oe = fn((Fn.V_II) Gpibio::gpib_oe);
    public static final int fp_gpib_of = fn((Fn.V_II) Gpibio::gpib_of);
    public static final int fp_gpibio_bind = fn((Fn.V_) Gpibio::gpibio_bind);
    public static final int fp_gpibio_reset = fn((Fn.V_I) Gpibio::gpibio_reset);

    static final int s_0 = cstr("%s");
    static final int s_1 = cstr("gpib.rom");

    /** initial values of the static data */
    public static void init_() {
        init32(gpib_o, fp_gpib_o0, fp_gpib_o1, fp_gpib_o2, fp_gpib_o3, fp_gpib_o4, fp_gpib_o5, fp_gpib_o6, fp_gpib_o7, fp_gpib_o8, fp_gpib_o9, fp_gpib_oa, fp_gpib_ob, fp_gpib_oc, fp_gpib_od, fp_gpib_oe, fp_gpib_of);
        init32(gpib_i, fp_gpib_i0, fp_gpib_i1, fp_gpib_i2, fp_gpib_i3, fp_gpib_i4, fp_gpib_i5, fp_gpib_i6, fp_gpib_i7, fp_gpib_i8, fp_gpib_i9, fp_gpib_ia, fp_gpib_ib, fp_gpib_ic, fp_gpib_id, fp_gpib_ie, fp_gpib_if);
    }

    public static int irq2idx(int irq) {
        switch (irq) {
        case 3:
            return 0x0;
        case 10:
            return 0x1;
        case 12:
            return 0x2;
        case 13:
            return 0x3;
        }
        return 0x0;
    }

    public static int idx2irq(int idx) {
        switch (idx) {
        case 0x0:
            return 3;
        case 0x1:
            return 10;
        case 0x2:
            return 12;
        case 0x3:
            return 13;
        }
        return 3;
    }

    public static int getGPIBinfoAddr() {
        return ((ldu8(Cpumem.mem + 0x5c2) | ldu8(Cpumem.mem + 0x5c2 + 1) << 8) << 4) + (ldu8(Cpumem.mem + 0x5c4) | ldu8(Cpumem.mem + 0x5c4 + 1) << 8);
    }

    /**
     * Byte Out
     */
    public static void gpib_o1(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Data In
     */
    public static int gpib_i1(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Interrupt Mask 1
     */
    public static void gpib_o3(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Interrupt Status 1
     */
    public static int gpib_i3(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Interrupt Mask 2
     */
    public static void gpib_o5(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Interrupt Status 2
     */
    public static int gpib_i5(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Serial Poll Mode
     */
    public static void gpib_o7(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Serial Poll Status
     */
    public static int gpib_i7(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Address Mode
     */
    public static void gpib_o9(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Address Status
     */
    public static int gpib_i9(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Auxiliary Mode
     */
    public static void gpib_ob(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        if (dat == 0x11 && gpib_ob_cmd == 0) {
            gpib_ob_cmd = 1;
        } else if (dat == 0x10 && gpib_ob_cmd == 1) {
            int addr = getGPIBinfoAddr();
            st8(Cpumem.mem + (addr + 2), 0x3f);
            st8(Cpumem.mem + (addr + 3), 0x7f);
            gpib_ob_cmd = 0;
        } else {
            gpib_ob_cmd = 0;
        }
    }

    /**
     * Command Pass Through
     */
    public static int gpib_ib(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Address 0/1
     */
    public static void gpib_od(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Address 0
     */
    public static int gpib_id(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * End of String
     */
    public static void gpib_of(int port, int dat) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
    }

    /**
     * Address 1
     */
    public static int gpib_if(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードに丸投げ
        return 0xff;
    }

    /**
     * Read Switch
     */
    public static int gpib_i99(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードから設定を取る
        return (irq2idx(ldu8(gpib + _GPIB.irq)) << 6 | ldu8(gpib + _GPIB.mode) << 5 | ldu8(gpib + _GPIB.gpibaddr)) & 0xff;
    }

    /**
     * Read IFC
     */
    public static int gpib_i9b(int port) {
        // TODO: Windows対応の uPD7210互換 GP-IBボードからIFCフラグを取ってくる
        return (ldu8(gpib + _GPIB.ifcflag) != 0 ? 0x00 : 0x80) | gpib_i99(0x99) & ~0x80;
    }

    /**
     * 拡張
     */
    public static void gpib_o0(int port, int dat) {
    }

    public static int gpib_i0(int port) {
        return 0xff;
    }

    public static void gpib_o2(int port, int dat) {
    }

    public static int gpib_i2(int port) {
        return 0xff;
    }

    public static void gpib_o4(int port, int dat) {
    }

    public static int gpib_i4(int port) {
        return 0xff;
    }

    public static void gpib_o6(int port, int dat) {
    }

    public static int gpib_i6(int port) {
        return 0xff;
    }

    public static void gpib_o8(int port, int dat) {
    }

    public static int gpib_i8(int port) {
        return 0xff;
    }

    public static void gpib_oa(int port, int dat) {
    }

    public static int gpib_ia(int port) {
        return 0xff;
    }

    public static void gpib_oc(int port, int dat) {
    }

    public static int gpib_ic(int port) {
        return 0xff;
    }

    public static void gpib_oe(int port, int dat) {
    }

    public static int gpib_ie(int port) {
        return 0xff;
    }

    /**
     * NP2起動時の処理
     */
    public static void gpibio_initialize() {
    }

    /**
     * NP2終了時の処理
     */
    public static void gpibio_shutdown() {
    }

    public static void gpibio_reset(int pConfig) {
        final int fp = enter(4112);
        final int path = fp + 0;
        int fh = 0;
        final int tmpbiosname = fp + 4096;
        Libc.sprintf(tmpbiosname, s_0, va(s_1));
        Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
        fh = Dosio.file_open_rb(path);
        // GP-IB BIOS 拡張ROM(D4000h - D5FFFh) 有効?
        if ((ldu8(Pccore.np2cfg + NP2CFG.memsw + 3) & 0x20) == 0) {
            st8(gpib + _GPIB.enable, 0);
            leave(fp + 4112);
            return;
        }
        st8(gpib + _GPIB.enable, 1);
        st8(gpib + _GPIB.irq, ldu8(Pccore.np2cfg + NP2CFG.gpibirq));
        st8(gpib + _GPIB.mode, ldu8(Pccore.np2cfg + NP2CFG.gpibmode));
        st8(gpib + _GPIB.gpibaddr, ldu8(Pccore.np2cfg + NP2CFG.gpibaddr));
        st16(gpib + _GPIB.exiobase, ldu8(Pccore.np2cfg + NP2CFG.gpibexio));
        if (fh != 0) {
            // GP-IB BIOS
            if (Dosio.file_read(fh, Cpumem.mem + 0x0d4000, 0x2000) == 0x2000) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & ~(0x3 << 4));
            } else {
                // CopyMemory(mem + 0x0d4000, gpibbios, sizeof(gpibbios));
                // TRACEOUT(("use simulate gpib.rom"));
                st8(gpib + _GPIB.enable, 0);
                leave(fp + 4112);
                return;
            }
            Dosio.file_close(fh);
        } else {
            // CopyMemory(mem + 0x0d4000, gpibbios, sizeof(gpibbios));
            // TRACEOUT(("use simulate gpib.rom"));
            st8(gpib + _GPIB.enable, 0);
            leave(fp + 4112);
            return;
        }
        leave(fp + 4112);
    }

    public static void gpibio_bind() {
        int i = 0;
        // GP-IB 有効?
        if (ldu8(gpib + _GPIB.enable) == 0) {
            return;
        }
        // 標準I/Oポート設定
        for (i = 0; i < 16; i++) {
            if (ld32(gpib_o + i * 4) != 0) {
                Iocore.iocore_attachout(0xC0 + i, ld32(gpib_o + i * 4));
            }
            if (ld32(gpib_i + i * 4) != 0) {
                Iocore.iocore_attachinp(0xC0 + i, ld32(gpib_i + i * 4));
            }
        }
        Iocore.iocore_attachinp(0x99, fp_gpib_i99);
        Iocore.iocore_attachinp(0x9b, fp_gpib_i9b);
        // カスタムI/Oポートベースアドレス
        if (ldu16(gpib + _GPIB.exiobase) != 0) {
            for (i = 0; i < 16; i++) {
                if (ld32(gpib_o + i * 4) != 0) {
                    Iocore.iocore_attachout(ldu16(gpib + _GPIB.exiobase) + i, ld32(gpib_o + i * 4));
                }
                if (ld32(gpib_i + i * 4) != 0) {
                    Iocore.iocore_attachinp(ldu16(gpib + _GPIB.exiobase) + i, ld32(gpib_i + i * 4));
                }
            }
        }
    }
}
