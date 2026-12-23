// ported from np2kai: io/pcidev.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.pci.C98graphbridge;
import vavi.apps.np2kai2.io.pci.Cbusbridge;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._PCICSH;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._PCIDEVICE;
import vavi.apps.np2kai2.struct._PCIDEVICE_anon;
import vavi.apps.np2kai2.struct._PCIDEVICE_anon_2;
import vavi.apps.np2kai2.struct._PCIPNP_IRQTBL;
import vavi.apps.np2kai2.struct._PCIPNP_IRQTBL_ENTRY;
import vavi.apps.np2kai2.struct._PCIPNP_IRQTBL_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pcidev.c
 */
@SuppressWarnings("unused")
public final class Pcidev {

    private Pcidev() {}

    public static int pcidev_pcmc_deviceid = 0;

    public static final int fp_pci_i0cf8 = fn((Fn.I_I) Pcidev::pci_i0cf8);
    public static final int fp_pci_i0cf9 = fn((Fn.I_I) Pcidev::pci_i0cf9);
    public static final int fp_pci_i0cfa = fn((Fn.I_I) Pcidev::pci_i0cfa);
    public static final int fp_pci_i0cfb = fn((Fn.I_I) Pcidev::pci_i0cfb);
    public static final int fp_pci_o0cf8 = fn((Fn.V_II) Pcidev::pci_o0cf8);
    public static final int fp_pci_o0cf9 = fn((Fn.V_II) Pcidev::pci_o0cf9);
    public static final int fp_pci_o0cfa = fn((Fn.V_II) Pcidev::pci_o0cfa);
    public static final int fp_pci_o0cfb = fn((Fn.V_II) Pcidev::pci_o0cfb);
    public static final int fp_pcidev_bind = fn((Fn.V_) Pcidev::pcidev_bind);
    public static final int fp_pcidev_pcmc_cfgreg_w = fn((Fn.V_IIIII) Pcidev::pcidev_pcmc_cfgreg_w);
    public static final int fp_pcidev_r8_0xcfc = fn((Fn.I_I) Pcidev::pcidev_r8_0xcfc);
    public static final int fp_pcidev_reset = fn((Fn.V_I) Pcidev::pcidev_reset);
    public static final int fp_pcidev_w8_0xcfc = fn((Fn.V_II) Pcidev::pcidev_w8_0xcfc);

    static final int s_0 = cstr("%s");
    static final int s_1 = cstr("");
    static final int s_2 = cstr("pci.rom");
    static final int s_3 = cstr("bank0.bin");

    /**
     * UINT8 PCI_INTLINE2IRQTBL[] = {
     *   INTA INTB INTC INTD
     * 0,   1,   2,   3, // slot #0
     * 1,   2,   3,   0, // slot #1
     * 2,   3,   0,   1, // slot #2
     * 3,   2,   1,   0, // slot #3
     * };
     * これはなんだろう？
     */
    public static void setRAM_D000(int dat) {
        // UINT8 dat = *((UINT8*)(pcidev.devices[0].cfgreg8 + 0x64));
        int work = 0;
        work = ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & 0x03ff;
        if ((dat & 0x10) != 0) {
            work |= 0x0400;
        }
        if ((dat & 0x20) != 0) {
            work |= 0x0800;
        }
        if ((dat & 0x80) != 0) {
            work |= 0xf000;
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, work & 0xffff);
    }

    public static void pcidev_pcmc_cfgreg_w(int devNumber, int funcNumber, int cfgregOffset, int sizeinbytes, int value) {
    }

    public static void pci_o0cf8(int port, int dat) {
        st8(Iocore.pcidev + _PCIDEV.reg_cse, dat & 0xfe);
    }

    public static void pci_o0cf9(int port, int dat) {
        st8(Iocore.pcidev + _PCIDEV.reg_trc, dat);
    }

    public static void pci_o0cfa(int port, int dat) {
        st8(Iocore.pcidev + _PCIDEV.reg_fwd, dat);
    }

    public static void pci_o0cfb(int port, int dat) {
        st8(Iocore.pcidev + _PCIDEV.reg_cms, dat);
    }

    public static int pci_i0cf8(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.reg_cse);
    }

    public static int pci_i0cf9(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.reg_trc);
    }

    public static int pci_i0cfa(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.reg_fwd);
    }

    public static int pci_i0cfb(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.reg_cms);
    }

    public static void pcidev_w8_0xcfc(int port, int value) {
        if ((ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) & 0x80000000) != 0) {
            // if((pcidev.reg32_caddr & 0x00ff0000) == 0){
            // Configuration Mechanism #1 Type0,1
            int busNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 16 & 0xff;
            int idselSelect = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 11 & 0x1f;
            int funcNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 8 & 0x7;
            int cfgregOffset = (ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 0 & 0xff) + (port - 0xcfc) & 0xff;
            if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0 && idselSelect != 0) {
                return;
            }
            if (busNumber == 0) {
                if (ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0) {
                    int mask = ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.cfgreg8rom + cfgregOffset);
                    st8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset, ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset) & mask | value & ~mask);
                    if (ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn) != 0) {
                        Fn.V_IIIII(ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn)).call(idselSelect, funcNumber, cfgregOffset, 1, value);
                    }
                }
            }
            if (idselSelect == 0 && cfgregOffset == 0x64) {
                setRAM_D000(value);
            }
        }
    }

    public static void pcidev_w16_0xcfc(int port, int value) {
        if ((ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) & 0x80000000) != 0) {
            // if((pcidev.reg32_caddr & 0x00ff0000) == 0){
            // Configuration Mechanism #1 Type0,1
            int busNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 16 & 0xff;
            int idselSelect = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 11 & 0x1f;
            int funcNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 8 & 0x7;
            int cfgregOffset = (ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 0 & 0xff) + (port - 0xcfc) & 0xff;
            if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0 && idselSelect != 0) {
                return;
            }
            if (busNumber == 0) {
                if (ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0) {
                    int mask = ldu16(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.cfgreg8rom + cfgregOffset);
                    st16(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset, ldu16(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset) & mask | value & ~mask);
                    if (ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn) != 0) {
                        Fn.V_IIIII(ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn)).call(idselSelect, funcNumber, cfgregOffset, 2, value);
                    }
                }
            }
            if (idselSelect == 0 && cfgregOffset == 0x64) {
                // setRAM_D000((value >> 0) & 0xff);
                setRAM_D000(value >> 8 & 0xff);
            }
        }
    }

    public static void pcidev_w32(int port, int value) {
        if (port == 0xcf8) {
            st32(Iocore.pcidev + _PCIDEV.reg32_caddr, value);
        } else {
            if ((ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) & 0x80000000) != 0) {
                // if((pcidev.reg32_caddr & 0x00ff0000) == 0){
                // Configuration Mechanism #1 Type0,1
                int busNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 16 & 0xff;
                int idselSelect = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 11 & 0x1f;
                int funcNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 8 & 0x7;
                int cfgregOffset = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 0 & 0xff;
                if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0 && idselSelect != 0) {
                    return;
                }
                if (busNumber == 0) {
                    if (ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0) {
                        int mask = ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.cfgreg8rom + cfgregOffset);
                        st32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset, ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset) & mask | value & ~mask);
                        if (ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn) != 0) {
                            Fn.V_IIIII(ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn)).call(idselSelect, funcNumber, cfgregOffset, 4, value);
                        }
                    }
                }
                if (idselSelect == 0 && cfgregOffset == 0x64) {
                    // setRAM_D000((value >> 0) & 0xff);
                    // setRAM_D000((value >> 8) & 0xff);
                    // setRAM_D000((value >> 16) & 0xff);
                    setRAM_D000(value >>> 24 & 0xff);
                }
            }
        }
    }

    public static int pcidev_r8_0xcfc(int port) {
        // if((pcidev.reg32_caddr & 0x00ff0000) == 0){
        // Configuration Mechanism #1 Type0,1
        int busNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 16 & 0xff;
        int idselSelect = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 11 & 0x1f;
        int funcNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 8 & 0x7;
        int cfgregOffset = (ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 0 & 0xff) + (port - 0xcfc) & 0xff;
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0 && idselSelect != 0) {
            return 0xff;
        }
        if (busNumber == 0) {
            if (ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0) {
                return ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset);
            }
        }
        // }else{
        //  Configuration Mechanism #1 Type1
        // UINT8 busNumber = (pcidev.reg32_caddr >> 16) & 0xff;
        // UINT8 devNumber = (pcidev.reg32_caddr >> 11) & 0x1f;
        // UINT8 funcNumber = (pcidev.reg32_caddr >> 8) & 0x7;
        // UINT8 cfgregOffset = (pcidev.reg32_caddr >> 0) & 0xff;
        // }
        return 0xff;
    }

    public static int pcidev_r16_0xcfc(int port) {
        // if((pcidev.reg32_caddr & 0x00ff0000) == 0){
        // Configuration Mechanism #1 Type0,1
        int busNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 16 & 0xff;
        int idselSelect = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 11 & 0x1f;
        int funcNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 8 & 0x7;
        int cfgregOffset = (ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 0 & 0xff) + (port - 0xcfc) & 0xff;
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0 && idselSelect != 0) {
            return 0xffff;
        }
        if (busNumber == 0) {
            if (ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0) {
                return ldu16(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset);
            }
        }
        // }else{
        //  Configuration Mechanism #1 Type1
        // UINT8 busNumber = (pcidev.reg32_caddr >> 16) & 0xff;
        // UINT8 devNumber = (pcidev.reg32_caddr >> 11) & 0x1f;
        // UINT8 funcNumber = (pcidev.reg32_caddr >> 8) & 0x7;
        // UINT8 cfgregOffset = (pcidev.reg32_caddr >> 0) & 0xff;
        // }
        return 0xffff;
    }

    public static int pcidev_r32(int port) {
        if (port == 0xcf8) {
            return ld32(Iocore.pcidev + _PCIDEV.reg32_caddr);
        } else {
            // if((pcidev.reg32_caddr & 0x00ff0000) == 0){
            // Configuration Mechanism #1 Type0,1
            int busNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 16 & 0xff;
            int idselSelect = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 11 & 0x1f;
            int funcNumber = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 8 & 0x7;
            int cfgregOffset = ld32(Iocore.pcidev + _PCIDEV.reg32_caddr) >>> 0 & 0xff;
            if (ldu8(Iocore.pcidev + _PCIDEV.enable) == 0 && idselSelect != 0) {
                return 0xffffffff;
            }
            if (busNumber == 0) {
                if (ldu8(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0) {
                    return ld32(Iocore.pcidev + _PCIDEV.devices + idselSelect * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + cfgregOffset);
                }
            }
        }
        return 0xffffffff;
    }

    public static void pci_o063c(int port, int dat) {
        //  とりあえずバンク切り替えらしきが出来るように･･･（手抜きなので頻繁に切り替えられると困る）
        switch (dat & 0x3) {
        case 0x1:
            if ((ldu8(Iocore.pcidev + _PCIDEV.membankd8) & 0x3) != 0x01) {
                Libc.memcpy(Iocore.pcidev + _PCIDEV.biosromtmp, Cpumem.mem + 0x0d8000, 0x8000);
                Libc.memcpy(Cpumem.mem + 0x0d8000, Iocore.pcidev + _PCIDEV.biosrom, 0x8000);
            }
            break;
        case 0x2:
        case 0x3:
        case 0x0:
        default:
            if ((ldu8(Iocore.pcidev + _PCIDEV.membankd8) & 0x3) == 0x01) {
                Libc.memcpy(Iocore.pcidev + _PCIDEV.biosrom, Cpumem.mem + 0x0d8000, 0x8000);
                Libc.memcpy(Cpumem.mem + 0x0d8000, Iocore.pcidev + _PCIDEV.biosromtmp, 0x8000);
            }
            break;
        }
        st8(Iocore.pcidev + _PCIDEV.membankd8, dat);
    }

    public static int pci_i063c(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.membankd8);
    }

    /**
     * 謎のI/Oポート
     */
    public static void pci_o18f0(int port, int dat) {
        st8(Iocore.pcidev + _PCIDEV.unkreg_bank1, dat);
        st8(Iocore.pcidev + _PCIDEV.unkreg_bank2, 0);
    }

    public static int pci_i18f0(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank1);
    }

    public static void pci_o18f2(int port, int dat) {
        st8(Iocore.pcidev + _PCIDEV.unkreg + (first(ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank2), st8(Iocore.pcidev + _PCIDEV.unkreg_bank2, ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank2) + 1 & 0xff)) & 3) * 256 + ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank1), dat);
    }

    public static int pci_i18f2(int port) {
        return ldu8(Iocore.pcidev + _PCIDEV.unkreg + (first(ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank2), st8(Iocore.pcidev + _PCIDEV.unkreg_bank2, ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank2) + 1 & 0xff)) & 3) * 256 + ldu8(Iocore.pcidev + _PCIDEV.unkreg_bank1));
    }

    public static void pcidev_basereset() {
        final int fp = enter(4112);
        final int path = fp + 0;
        int fh = 0;
        final int tmpbiosname = fp + 4096;
        // 実機PCI BIOSがあれば配置
        Libc.sprintf(Iocore.pcidev + _PCIDEV.biosname, s_0, va(s_1));
        Libc.sprintf(tmpbiosname, s_0, va(s_2));
        Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
        fh = Dosio.file_open_rb(path);
        if (fh == 0) {
            Libc.sprintf(tmpbiosname, s_0, va(s_3));
            Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
            fh = Dosio.file_open_rb(path);
        }
        if (fh != 0) {
            // PCI BIOS
            if (Dosio.file_read(fh, Iocore.pcidev + _PCIDEV.biosrom, 0x8000) == 0x8000) {
                Libc.sprintf(Iocore.pcidev + _PCIDEV.biosname, s_0, va(tmpbiosname));
            } else {
            }
            Dosio.file_close(fh);
        } else {
        }
        // レジスタ初期化
        st8(Iocore.pcidev + _PCIDEV.reg_cse, 0);
        st8(Iocore.pcidev + _PCIDEV.reg_trc, 0);
        st8(Iocore.pcidev + _PCIDEV.reg_fwd, 0);
        st8(Iocore.pcidev + _PCIDEV.reg_cms, 0x80);
        leave(fp + 4112);
    }

    public static void pcidev_reset(int pConfig) {
        int i = 0;
        int devid = pcidev_pcmc_deviceid;
        Libc.memset(Iocore.pcidev, 0, _PCIDEV.SIZEOF);
        st8(Iocore.pcidev + _PCIDEV.enable, ldu8(Pccore.np2cfg + NP2CFG.usepci));
        st8(Iocore.pcidev + _PCIDEV.usebios32, ldu8(Pccore.np2cfg + NP2CFG.pci_bios32));
        st8(Iocore.pcidev + _PCIDEV.membankd8, 0xFE);
        // IDE bank にしておく
        pcidev_basereset();
        Libc.memset(Iocore.pcidev + _PCIDEV.devices, 0xff, _PCIDEVICE.SIZEOF * 32);
        for (i = 0; i < 32; i++) {
            st8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 0);
            // デバイス有効フラグ
            st32(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, 0);
            // Configuration register書き込み時に呼ばれる
            st8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + _PCIDEVICE.slot, 0);
        }
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0) {
            Libc.memset(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF, 0, _PCIDEVICE.SIZEOF);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 1);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.skipirqtbl, 1);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, fp_pcidev_pcmc_cfgreg_w);
            if (ldu8(Pccore.np2cfg + NP2CFG.pci_pcmc) == 1) {
                // i82441FX
                st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.vendorID, 0x8086);
                st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.deviceID, 0x1237);
            } else if (ldu8(Pccore.np2cfg + NP2CFG.pci_pcmc) == 2) {
                // VLSI Wildcat
                st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.vendorID, 0x1004);
                st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.deviceID, 0x0007);
            } else {
                // i82434LX
                st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.vendorID, 0x8086);
                st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.deviceID, 0x04A3);
            }
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.command, 0x0006);
            // 0x0006;//0x0106;//0x0006;
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.status, 0x0200);
            // 0x0200;//0x2280;//0x0400;
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.revisionID, 0x02);
            // 0x03;
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode, 0x00);
            // レジスタレベルプログラミングインタフェース
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 1, 0x00);
            // サブクラスコード
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 2, 0x06);
            // ベースクラスコード
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.cachelinesize, 0);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.latencytimer, 0x00);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.headertype, 0);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.BIST, 0x00);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline, 0x00);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin, 0x01);
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.subsysID, 0x00);
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.subsysventorID, 0x00);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x50, 0x00);
            // ホストCPU選択(HCS)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x51, 0x01);
            // デターボ周波数制御(DFC)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x52, 0x01);
            // 2次キャッシュ制御(SCC)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x53, 0x00);
            // ホスト読取り／書込みバッファ制御(HBC)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x54, 0x00);
            // PCI読取り／書込みバッファ制御(PBC)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x55, 0x00);
            // 2次キャッシュ制御拡張レジスタ(SCCE)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x57, 0x01);
            // DRAM制御
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x58, 0x00);
            // DRAMタイミング(DT)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x59, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5a, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5b, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5c, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5d, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5e, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5f, 0x00);
            // プログラム可能属性マップ(PAM)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x60, 0x10);
            // DRAMロー境界レジスタ(DRB) ROW#0
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x61, 0x20);
            // ROW#0,#1
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x62, 0x20);
            // ROW#0〜2
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x63, 0x20);
            // ROW#0〜3
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x64, 0x20);
            // ????? pcidev.devices[0].cfgreg8[0x63]; // ROW#0〜4
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x65, 0x20);
            // ????? pcidev.devices[0].cfgreg8[0x65]; // ROW#0〜5
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x70, 0x00);
            // エラーコマンド(ERRCMD)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x71, 0x00);
            // エラーステータス(ERRSTS)
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x72, 0x00);
            // SMRAM空間制御(SMRS)
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x78, 0x0000);
            // メモリ空間ギャップ(MSG)
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x7C, 0x00000000);
            // フレームバッファ領域(FBR)
            // ROM領域設定
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.vendorID, 0xffff);
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.deviceID, 0xffff);
            st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.status, 0xffff);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.revisionID, 0xff);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.classcode, 0xff);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.classcode + 1, 0xff);
            st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.classcode + 2, 0xff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs, 0xffffffff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 4, 0xffffffff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 8, 0xffffffff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 12, 0xffffffff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 16, 0xffffffff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.baseaddrregs + 20, 0xffffffff);
            st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom + _PCICSH.expROMbaseaddr, 0xffffffff);
            // PCI PC-9821標準デバイスreset
            Cbusbridge.pcidev_cbusbridge_reset(pConfig);
            C98graphbridge.pcidev_98graphbridge_reset(pConfig);
            // BIOS32 Entry Pointの位置未確定
            st32(Iocore.pcidev + _PCIDEV.bios32entrypoint, 0);
        }
    }

    public static void pcidev_bind() {
        int i = 0;
        int j = 0;
        int emptyflag = 0;
        // for (i=0x0cfc; i<0x0d00; i++) {
        // iocore_attachout(i, pci_o04);
        // iocore_attachinp(i, pci_i04);
        // }
        // PCI I/Oポート割り当て
        Iocore.iocore_attachout(0xcf8, fp_pci_o0cf8);
        Iocore.iocore_attachout(0xcf9, fp_pci_o0cf9);
        Iocore.iocore_attachout(0xcfa, fp_pci_o0cfa);
        Iocore.iocore_attachout(0xcfb, fp_pci_o0cfb);
        Iocore.iocore_attachinp(0xcf8, fp_pci_i0cf8);
        Iocore.iocore_attachinp(0xcf9, fp_pci_i0cf9);
        Iocore.iocore_attachinp(0xcfa, fp_pci_i0cfa);
        Iocore.iocore_attachinp(0xcfb, fp_pci_i0cfb);
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            Iocore.iocore_attachout(0xcfc + i, fp_pcidev_w8_0xcfc);
            Iocore.iocore_attachinp(0xcfc + i, fp_pcidev_r8_0xcfc);
        }
        // バンク切り替え
        // iocore_attachout(0x63c, pci_o063c);
        // iocore_attachinp(0x63c, pci_i063c);
        // iocore_attachout(0x18f0, pci_o18f0);
        // iocore_attachout(0x18f2, pci_o18f2);
        // iocore_attachinp(0x18f0, pci_i18f0);
        // iocore_attachinp(0x18f2, pci_i18f2);
        Libc.memset(Iocore.pcidev + _PCIDEV.unkreg, 0, 1024);
        st8(Iocore.pcidev + _PCIDEV.unkreg_bank1, st8(Iocore.pcidev + _PCIDEV.unkreg_bank2, 0));
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0) {
            // 関数アドレス入れ直し（ステートセーブ用）
            st32(Iocore.pcidev + _PCIDEV.devices + pcidev_pcmc_deviceid * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, fp_pcidev_pcmc_cfgreg_w);
            // PCI PC-9821標準デバイスbind
            Cbusbridge.pcidev_cbusbridge_bind();
            C98graphbridge.pcidev_98graphbridge_bind();
            if (ldu8(Iocore.pcidev + _PCIDEV.usebios32) != 0) {
                if (ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint) == 0) {
                    // BIOS32 Entry Pointが位置未確定ならBIOS32 Entry Pointを置く
                    // XXX: 多分この辺なら空いてるだろーということで･･･
                    st32(Iocore.pcidev + _PCIDEV.bios32entrypoint, 0x000fffe0);
                    emptyflag = 1;
                    // 2byte分空いてるかチェック（0だからといって空いてるとは限らないけど･･･）
                    for (j = 0; Integer.compareUnsigned(j, 2) < 0; j++) {
                        if (ldu8(Cpumem.mem + (ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint) + j)) != 0x00) {
                            emptyflag = 0;
                        }
                    }
                    if (emptyflag != 0) {
                        // 猫BIOSで乗っ取るためにNOPを置いてすぐにRET
                        st8(Cpumem.mem + ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint), 0x90);
                        st8(Cpumem.mem + (ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint) + 1), 0xCB);
                    } else {
                        st32(Iocore.pcidev + _PCIDEV.bios32entrypoint, 0);
                    }
                }
            }
            // BIOS32 Service Directoryとルーティングテーブルを生成
            pcidev_updateBIOS32data();
            pcidev_updateRoutingTable();
        }
    }

    public static void pcidev_updateRoutingTable() {
        int i = 0;
        int allpciirq = 1 << 12 | 1 << 6 | 1 << 5 | 1 << 3;
        Libc.memset(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data, 0, 32 * _PCIPNP_IRQTBL_ENTRY.SIZEOF);
        // PCI IRQ ルーティングテーブルを生成する
        st16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount, 0);
        st16(Iocore.pcidev + _PCIDEV.allirqbitmap, 0);
        for (i = 1; i < 32; i = i + 1 & 0xffff) {
            // 0は除く
            if (ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable) != 0 && ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + _PCIDEVICE.skipirqtbl) == 0) {
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.busnumber, 0);
                // バス番号
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.devicenumber, i << 3 & 0xff);
                // デバイス番号
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intA, ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin) == 1 ? ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline) : 0);
                // このデバイスのINT#A(PCI仕様上はデバイス毎に独立)の接続先。0=接続無し, 1=PIRQ#0, 2=PIRQ#1, 3=PIRQ#2, 4=PIRQ#3, 5以上:その他接続（同じ番号同士が接続）
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intA, allpciirq);
                // このデバイスのINT#Aで使用できるIRQ(PIRQではない)のマップ。bit0=IRQ0, bit1=IRQ1, ... , bit15=IRQ15に対応
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intB, ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin) == 2 ? ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline) : 0);
                // このデバイスのINT#B(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intB, allpciirq);
                // このデバイスのINT#Bで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intC, ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin) == 3 ? ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline) : 0);
                // このデバイスのINT#C(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intC, allpciirq);
                // このデバイスのINT#Cで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intD, ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin) == 4 ? ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline) : 0);
                // このデバイスのINT#D(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intD, allpciirq);
                // このデバイスのINT#Dで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.slot, ldu8(Iocore.pcidev + _PCIDEV.devices + i * _PCIDEVICE.SIZEOF + _PCIDEVICE.slot));
                // PCIスロット番号（0はオンボード）
                st16(Iocore.pcidev + _PCIDEV.allirqbitmap, ldu16(Iocore.pcidev + _PCIDEV.allirqbitmap) | (ldu16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intA) | ldu16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intB) | ldu16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intC) | ldu16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intD)));
                // PCIで使用できる全IRQのマップ？ bit0=IRQ0, bit1=IRQ1, ... , bit15=IRQ15に対応
                st16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount, ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) + 1 & 0xffff);
            } else if (i == 12 || i == 13 || i == 14 || i == 15) {
                // 12, 13, 14, 15はPCIスロットとする
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.busnumber, 0);
                // バス番号
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.devicenumber, i << 3 & 0xff);
                // デバイス番号
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intA, (i - 12 & 0x3) + 1);
                // このデバイスのINT#A(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intA, allpciirq);
                // このデバイスのINT#Aで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intB, (i - 12 + 1 & 0x3) + 1);
                // このデバイスのINT#B(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intB, allpciirq);
                // このデバイスのINT#Bで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intC, (i - 12 + 2 & 0x3) + 1);
                // このデバイスのINT#C(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intC, allpciirq);
                // このデバイスのINT#Cで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.link4intD, (i - 12 + 3 & 0x3) + 1);
                // このデバイスのINT#D(PCI仕様上はデバイス毎に独立)の接続先。
                st16(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.irqmap4intD, allpciirq);
                // このデバイスのINT#Dで使用できるIRQ(PIRQではない)のマップ。
                st8(Iocore.pcidev + _PCIDEV.biosdata + 2 + _PCIPNP_IRQTBL_anon.data + ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) * _PCIPNP_IRQTBL_ENTRY.SIZEOF + _PCIPNP_IRQTBL_ENTRY.slot, i - 12 + 1 & 0xff);
                // PCIスロット番号（0はオンボード）
                st16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount, ldu16(Iocore.pcidev + _PCIDEV.biosdata + _PCIPNP_IRQTBL.datacount) + 1 & 0xffff);
            }
        }
    }

    public static void pcidev_updateBIOS32data() {
        final int fp = enter(16);
        int j = 0;
        int checksum = 0;
        final int pcibios_BIOS32SD = fp + 0;
        init8(pcibios_BIOS32SD, 0x5F, 0x33, 0x32, 0x5F, 0x00, 0x00, 0xFF, 0xFF, 0x00, 0x01, 0x0, 0x00, 0x00, 0x00, 0x00, 0x00);
        // BIOS32 Service Directory (16byte)
        // ofs=0 4byte シグネチャ("_32_")
        // ofs=4 4byte BIOS32 Entry Pointの32bitアドレス
        // ofs=8 1byte リビジョン番号（0をセットする）
        // ofs=9 1byte BIOS32 Service Directoryのサイズ（16byte単位）。1を指定する
        // ofs=A 1byte BIOS32 Service Directory全体のチェックサム（全バイトの和が0になるようにする）
        // ofs=B 5byte 予約（0にする）
        // BIOS32 Service Directoryをメモリに書き込む
        if (ld32(Iocore.pcidev + _PCIDEV.bios32svcdir) != 0) {
            if (ld32(Iocore.pcidev + _PCIDEV.bios32entrypoint) != 0 && ldu8(Iocore.pcidev + _PCIDEV.usebios32) != 0) {
                // アドレスをセット
                Libc.memcpy(pcibios_BIOS32SD + 4, Iocore.pcidev + _PCIDEV.bios32entrypoint, 4);
                // サイズをセット
                st8(pcibios_BIOS32SD + 9, 1);
                // チェックサムを計算
                checksum = 0;
                st8(pcibios_BIOS32SD + 10, 0);
                for (j = 0; j < 16; j = j + 1 & 0xffff) {
                    checksum = checksum + ldu8(pcibios_BIOS32SD + j) & 0xff;
                }
                st8(pcibios_BIOS32SD + 10, 0x100 - checksum & 0xff);
                // メモリに書き込む
                Libc.memcpy(Cpumem.mem + ld32(Iocore.pcidev + _PCIDEV.bios32svcdir), pcibios_BIOS32SD, 16);
            } else {
                // BIOS32を潰す
                Libc.memset(Cpumem.mem + ld32(Iocore.pcidev + _PCIDEV.bios32svcdir), 0, 16);
            }
        }
        leave(fp + 16);
    }
}
