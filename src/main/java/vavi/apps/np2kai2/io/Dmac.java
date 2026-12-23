// ported from np2kai: io/dmac.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.cbus.Sasiio;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Cs4231c;
import vavi.apps.np2kai2.sound.Ct1741c;
import vavi.apps.np2kai2.struct.DMADEV;
import vavi.apps.np2kai2.struct.DMAPROC;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._DMACH_anon;
import vavi.apps.np2kai2.struct._DMACH_anon_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dmac.c
 */
@SuppressWarnings("unused")
public final class Dmac {

    private Dmac() {}

    public static final int dmaproc = alloc(7 * DMAPROC.SIZEOF, 4);
    public static int bank;
    public static int bank2;
    /**
     * ---- I/F
     */
    public static final int dmaco00 = alloc(64, 4);
    public static final int dmaci00 = alloc(64, 4);
    public static final int dmaco21 = alloc(32, 4);

    public static final int fp_dma_dummyin = fn((Fn.I_) Dmac::dma_dummyin);
    public static final int fp_dma_dummyout = fn((Fn.V_I) Dmac::dma_dummyout);
    public static final int fp_dma_dummyproc = fn((Fn.I_I) Dmac::dma_dummyproc);
    public static final int fp_dmac_bind = fn((Fn.V_) Dmac::dmac_bind);
    public static final int fp_dmac_i01 = fn((Fn.I_I) Dmac::dmac_i01);
    public static final int fp_dmac_i03 = fn((Fn.I_I) Dmac::dmac_i03);
    public static final int fp_dmac_i11 = fn((Fn.I_I) Dmac::dmac_i11);
    public static final int fp_dmac_o01 = fn((Fn.V_II) Dmac::dmac_o01);
    public static final int fp_dmac_o03 = fn((Fn.V_II) Dmac::dmac_o03);
    public static final int fp_dmac_o13 = fn((Fn.V_II) Dmac::dmac_o13);
    public static final int fp_dmac_o15 = fn((Fn.V_II) Dmac::dmac_o15);
    public static final int fp_dmac_o17 = fn((Fn.V_II) Dmac::dmac_o17);
    public static final int fp_dmac_o19 = fn((Fn.V_II) Dmac::dmac_o19);
    public static final int fp_dmac_o1b = fn((Fn.V_II) Dmac::dmac_o1b);
    public static final int fp_dmac_o1d = fn((Fn.V_II) Dmac::dmac_o1d);
    public static final int fp_dmac_o1f = fn((Fn.V_II) Dmac::dmac_o1f);
    public static final int fp_dmac_o21 = fn((Fn.V_II) Dmac::dmac_o21);
    public static final int fp_dmac_o29 = fn((Fn.V_II) Dmac::dmac_o29);
    public static final int fp_dmac_oe05 = fn((Fn.V_II) Dmac::dmac_oe05);
    public static final int fp_dmac_reset = fn((Fn.V_I) Dmac::dmac_reset);

    /** initial values of the static data */
    public static void init_() {
        st32(dmaproc + DMAPROC.outproc, fp_dma_dummyout);
        st32(dmaproc + DMAPROC.inproc, fp_dma_dummyin);
        st32(dmaproc + DMAPROC.extproc, fp_dma_dummyproc);
        st32(dmaproc + 1 * DMAPROC.SIZEOF + DMAPROC.outproc, Fdc.fp_fdc_datawrite);
        st32(dmaproc + 1 * DMAPROC.SIZEOF + DMAPROC.inproc, Fdc.fp_fdc_dataread);
        st32(dmaproc + 1 * DMAPROC.SIZEOF + DMAPROC.extproc, Fdc.fp_fdc_dmafunc);
        st32(dmaproc + 2 * DMAPROC.SIZEOF + DMAPROC.outproc, Fdc.fp_fdc_datawrite);
        st32(dmaproc + 2 * DMAPROC.SIZEOF + DMAPROC.inproc, Fdc.fp_fdc_dataread);
        st32(dmaproc + 2 * DMAPROC.SIZEOF + DMAPROC.extproc, Fdc.fp_fdc_dmafunc);
        st32(dmaproc + 3 * DMAPROC.SIZEOF + DMAPROC.outproc, Sasiio.fp_sasi_datawrite);
        st32(dmaproc + 3 * DMAPROC.SIZEOF + DMAPROC.inproc, Sasiio.fp_sasi_dataread);
        st32(dmaproc + 3 * DMAPROC.SIZEOF + DMAPROC.extproc, Sasiio.fp_sasi_dmafunc);
        st32(dmaproc + 4 * DMAPROC.SIZEOF + DMAPROC.outproc, fp_dma_dummyout);
        st32(dmaproc + 4 * DMAPROC.SIZEOF + DMAPROC.inproc, fp_dma_dummyin);
        st32(dmaproc + 4 * DMAPROC.SIZEOF + DMAPROC.extproc, fp_dma_dummyproc);
        st32(dmaproc + 5 * DMAPROC.SIZEOF + DMAPROC.outproc, fp_dma_dummyout);
        st32(dmaproc + 5 * DMAPROC.SIZEOF + DMAPROC.inproc, fp_dma_dummyin);
        st32(dmaproc + 5 * DMAPROC.SIZEOF + DMAPROC.extproc, Cs4231c.fp_cs4231dmafunc);
        st32(dmaproc + 6 * DMAPROC.SIZEOF + DMAPROC.outproc, fp_dma_dummyout);
        st32(dmaproc + 6 * DMAPROC.SIZEOF + DMAPROC.inproc, fp_dma_dummyin);
        st32(dmaproc + 6 * DMAPROC.SIZEOF + DMAPROC.extproc, Ct1741c.fp_ct1741dmafunc);
        init32(dmaco00, fp_dmac_o01, fp_dmac_o03, fp_dmac_o01, fp_dmac_o03, fp_dmac_o01, fp_dmac_o03, fp_dmac_o01, fp_dmac_o03, 0, fp_dmac_o13, fp_dmac_o15, fp_dmac_o17, fp_dmac_o19, fp_dmac_o1b, fp_dmac_o1d, fp_dmac_o1f);
        init32(dmaci00, fp_dmac_i01, fp_dmac_i03, fp_dmac_i01, fp_dmac_i03, fp_dmac_i01, fp_dmac_i03, fp_dmac_i01, fp_dmac_i03, fp_dmac_i11);
        init32(dmaco21, fp_dmac_o21, fp_dmac_o21, fp_dmac_o21, fp_dmac_o21, fp_dmac_o29);
    }

    public static void dma_dummyout(int data) {
    }

    public static int dma_dummyin() {
        return 0xff;
    }

    public static int dma_dummyproc(int func) {
        return 0;
    }

    public static void dmac_check() {
        int workchg = 0;
        int ch = 0;
        int bit = 0;
        workchg = 1 == 0 ? 1 : 0;
        ch = Iocore.dmac + _DMAC.dmach;
        bit = 1;
        do {
            if ((ldu8(Iocore.dmac + _DMAC.mask) & bit) == 0 && ldu8(ch + _DMACH.ready) != 0) {
                if ((ldu8(Iocore.dmac + _DMAC.work) & bit) == 0) {
                    st8(Iocore.dmac + _DMAC.work, ldu8(Iocore.dmac + _DMAC.work) | bit);
                    if (Fn.I_I(ld32(ch + _DMACH.proc + DMAPROC.extproc)).call(Dmac_h.DMAEXT_START) != 0) {
                        st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) & ~bit);
                        st8(Iocore.dmac + _DMAC.working, ldu8(Iocore.dmac + _DMAC.working) | bit);
                        workchg = 1 == 1 ? 1 : 0;
                    }
                }
            } else {
                if ((ldu8(Iocore.dmac + _DMAC.work) & bit) != 0) {
                    st8(Iocore.dmac + _DMAC.work, ldu8(Iocore.dmac + _DMAC.work) & ~bit);
                    st8(Iocore.dmac + _DMAC.working, ldu8(Iocore.dmac + _DMAC.working) & ~bit);
                    Fn.I_I(ld32(ch + _DMACH.proc + DMAPROC.extproc)).call(Dmac_h.DMAEXT_BREAK);
                    workchg = 1 == 1 ? 1 : 0;
                }
            }
            bit = bit << 1 & 0xff;
            ch += _DMACH.SIZEOF;
        } while ((bit & 0x0f) != 0);
        if (workchg != 0) {
            Nevent.nevent_forceexit();
        }
    }

    public static int dmac_getdatas(int dmach, int buf, int size) {
        int leng = 0;
        int addr = 0;
        int i = 0;
        leng = Integer.compareUnsigned(ldu16(dmach + _DMACH.leng + _DMACH_anon.w), size) < 0 ? ldu16(dmach + _DMACH.leng + _DMACH_anon.w) : size;
        if (leng != 0) {
            addr = ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d);
            // + mask
            if ((ldu8(dmach + _DMACH.mode) & 0x20) == 0) {
                // dir +
                for (i = 0; Integer.compareUnsigned(i, leng) < 0; i++) {
                    st8(buf + i, Cpumem.memp_read8(addr + i));
                }
                st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d) + leng);
            } else {
                // dir -
                for (i = 0; Integer.compareUnsigned(i, leng) < 0; i++) {
                    st8(buf + i, Cpumem.memp_read8(addr - i));
                }
                st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d) - leng);
            }
            st16(dmach + _DMACH.leng + _DMACH_anon.w, ldu16(dmach + _DMACH.leng + _DMACH_anon.w) - leng & 0xffff);
            if (ldu16(dmach + _DMACH.leng + _DMACH_anon.w) == 0) {
                Fn.I_I(ld32(dmach + _DMACH.proc + DMAPROC.extproc)).call(Dmac_h.DMAEXT_END);
            }
        }
        return leng;
    }

    /**
     * ---- I/O
     */
    public static void dmac_o01(int port, int dat) {
        int dmach = 0;
        int lh = 0;
        dmach = Iocore.dmac + _DMAC.dmach + (port >>> 2 & 3) * _DMACH.SIZEOF;
        lh = ld32(Iocore.dmac + _DMAC.lh);
        st32(Iocore.dmac + _DMAC.lh, (lh ^ 1) & 0xff);
        st8(dmach + _DMACH.adrs + _DMACH_anon_2.b + (lh + Dmac_h.DMA32_LOW), dat);
        st8(dmach + _DMACH.adrsorg + _DMACH_anon.b + lh, dat);
        st32(dmach + _DMACH.startaddr, ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d));
    }

    public static void dmac_o03(int port, int dat) {
        int ch = 0;
        int dmach = 0;
        int lh = 0;
        ch = port >>> 2 & 3;
        dmach = Iocore.dmac + _DMAC.dmach + ch * _DMACH.SIZEOF;
        lh = ld32(Iocore.dmac + _DMAC.lh);
        st32(Iocore.dmac + _DMAC.lh, lh ^ 1);
        st8(dmach + _DMACH.leng + _DMACH_anon.b + lh, dat);
        st8(dmach + _DMACH.lengorg + _DMACH_anon.b + lh, dat);
        st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) & ~(1 << ch));
        // dmach->startcount =dmach->leng.w;
        // dmach->lastaddr = dmach->startaddr + dmach->leng.w;
        st16(dmach + _DMACH.startcount, ldu16(dmach + _DMACH.leng + _DMACH_anon.w));
        st32(dmach + _DMACH.lastaddr, ld32(dmach + _DMACH.startaddr) + ldu16(dmach + _DMACH.leng + _DMACH_anon.w));
    }

    public static void dmac_o13_(int port, int dat) {
        if ((dat & 4) != 0) {
            st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) | 1 << (dat & 3) + 4);
        } else {
            st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) & ~(1 << (dat & 3) + 4));
        }
        st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) & ~(1 << (dat & 3)));
        dmac_check();
    }

    public static void dmac_o13(int port, int dat) {
        st8(Iocore.dmac + _DMAC.dmach + (dat & 3) * _DMACH.SIZEOF + _DMACH.sreq, dat);
        dmac_check();
    }

    public static void dmac_o15(int port, int dat) {
        if ((dat & 4) != 0) {
            st8(Iocore.dmac + _DMAC.mask, ldu8(Iocore.dmac + _DMAC.mask) | 1 << (dat & 3));
        } else {
            st8(Iocore.dmac + _DMAC.mask, ldu8(Iocore.dmac + _DMAC.mask) & ~(1 << (dat & 3)));
        }
        dmac_check();
    }

    public static void dmac_o17(int port, int dat) {
        st8(Iocore.dmac + _DMAC.dmach + (dat & 3) * _DMACH.SIZEOF + _DMACH.mode, dat);
    }

    public static void dmac_o19(int port, int dat) {
        st32(Iocore.dmac + _DMAC.lh, Dmac_h.DMA16_LOW);
    }

    public static void dmac_o1b(int port, int dat) {
        st8(Iocore.dmac + _DMAC.mask, 0x0f);
        st32(Iocore.dmac + _DMAC.dmach + _DMACH.adrs + _DMACH_anon_2.d, 0);
        st16(Iocore.dmac + _DMAC.dmach + _DMACH.leng + _DMACH_anon.w, 0);
        st32(Iocore.dmac + _DMAC.dmach + 1 * _DMACH.SIZEOF + _DMACH.adrs + _DMACH_anon_2.d, 0);
        st16(Iocore.dmac + _DMAC.dmach + 1 * _DMACH.SIZEOF + _DMACH.leng + _DMACH_anon.w, 0);
        st32(Iocore.dmac + _DMAC.dmach + 2 * _DMACH.SIZEOF + _DMACH.adrs + _DMACH_anon_2.d, 0);
        st16(Iocore.dmac + _DMAC.dmach + 2 * _DMACH.SIZEOF + _DMACH.leng + _DMACH_anon.w, 0);
        st32(Iocore.dmac + _DMAC.dmach + 3 * _DMACH.SIZEOF + _DMACH.adrs + _DMACH_anon_2.d, 0);
        st16(Iocore.dmac + _DMAC.dmach + 3 * _DMACH.SIZEOF + _DMACH.leng + _DMACH_anon.w, 0);
    }

    public static void dmac_o1d(int port, int dat) {
        st8(Iocore.dmac + _DMAC.mask, 0);
        dmac_check();
    }

    public static void dmac_o1f(int port, int dat) {
        st8(Iocore.dmac + _DMAC.mask, dat);
        dmac_check();
    }

    public static void dmac_o21(int port, int dat) {
        // バンク設定
        int dmach = 0;
        dmach = Iocore.dmac + _DMAC.dmach + ((port >>> 1) + 1 & 3) * _DMACH.SIZEOF;
        st8(dmach + _DMACH.adrs + _DMACH_anon_2.b + 2, dat);
        // IA16では ver0.75で無効、ver0.76で修正
        // V30は20bitまで
        st8(dmach + _DMACH.adrs + _DMACH_anon_2.b + 3, 0);
        // 25bitより上はここでは転送できない→0E05
        bank = dat;
        if (ldu8(dmach + _DMACH.bound) != 3) {
            st32(dmach + _DMACH.startaddr, ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d));
            st32(dmach + _DMACH.lastaddr, bank << 16 | ld32(dmach + _DMACH.lastaddr));
        } else {
            st32(dmach + _DMACH.startaddr, bank << 16 | ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d));
            st32(dmach + _DMACH.lastaddr, bank << 16 | ld32(dmach + _DMACH.lastaddr));
        }
    }

    public static void dmac_o29(int port, int dat) {
        int dmach = 0;
        dmach = Iocore.dmac + _DMAC.dmach + (dat & 3) * _DMACH.SIZEOF;
        // dmach = dmac.dmach + (dat & 0xf);
        // TRACEOUT (("dmach %x",dat));// PC-98は4chしか持ってない
        st8(dmach + _DMACH.bound, dat >> 2 & 3);
    }

    public static int dmac_i01(int port) {
        int dmach = 0;
        int lh = 0;
        dmach = Iocore.dmac + _DMAC.dmach + (port >>> 2 & 3) * _DMACH.SIZEOF;
        lh = ld32(Iocore.dmac + _DMAC.lh);
        st32(Iocore.dmac + _DMAC.lh, lh ^ 1);
        return ldu8(dmach + _DMACH.adrs + _DMACH_anon_2.b + (lh + Dmac_h.DMA32_LOW));
    }

    public static int dmac_i03(int port) {
        int dmach = 0;
        int lh = 0;
        dmach = Iocore.dmac + _DMAC.dmach + (port >>> 2 & 3) * _DMACH.SIZEOF;
        lh = ld32(Iocore.dmac + _DMAC.lh);
        st32(Iocore.dmac + _DMAC.lh, lh ^ 1);
        return ldu8(dmach + _DMACH.leng + _DMACH_anon.b + lh);
    }

    public static int dmac_i11(int port) {
        int ret = ldu8(Iocore.dmac + _DMAC.stat);
        st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) & 0xf0);
        return ret;
    }

    public static void dmac_oe05(int port, int dat) {
        int dmach = 0;
        // dmach = dmac.dmach + (((port >> 1) - 2) & 3);//qemu
        // dmach = dmac.dmach + ((port >> 1) & 0x07) - 2;//np21/w
        int channel = 0;
        // switch(port){//シフト計算は頭がおかしくなるのでswitchでごまかしました
        // case 0xe05:channel = 0;break;
        // case 0xe07:channel = 1;break;
        // case 0xe09:channel = 2;break;
        // case 0xe0b:channel = 3;
        // }
        channel = (port - 0x05 & 0x07) >> 1;
        dmach = Iocore.dmac + _DMAC.dmach + channel * _DMACH.SIZEOF;
        st8(dmach + _DMACH.adrs + _DMACH_anon_2.b + 3, dat);
        bank2 = dat;
        st32(dmach + _DMACH.startaddr, (bank2 & 0x7f) << 24 | ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d));
        st32(dmach + _DMACH.lastaddr, (bank2 & 0x7f) << 24 | ld32(dmach + _DMACH.lastaddr));
    }

    public static void dmac_o2b(int port, int dat) {
    }

    public static void dmac_reset(int pConfig) {
        Libc.memset(Iocore.dmac, 0, _DMAC.SIZEOF);
        st32(Iocore.dmac + _DMAC.lh, Dmac_h.DMA16_LOW);
        st8(Iocore.dmac + _DMAC.mask, 0xf);
        dmac_procset();
    }

    public static void dmac_bind() {
        Iocore.iocore_attachsysoutex(0x0001, 0x0ce1, dmaco00, 16);
        Iocore.iocore_attachsysinpex(0x0001, 0x0ce1, dmaci00, 16);
        Iocore.iocore_attachsysoutex(0x0021, 0x0cf1, dmaco21, 8);
        Iocore.iocore_attachout(0x0e05, fp_dmac_oe05);
        // DMA ch.0
        Iocore.iocore_attachout(0x0e07, fp_dmac_oe05);
        // DMA ch.1
        Iocore.iocore_attachout(0x0e09, fp_dmac_oe05);
        // DMA ch.2
        Iocore.iocore_attachout(0x0e0b, fp_dmac_oe05);
    }

    public static void dmacset(int channel) {
        int dev = 0;
        int devterm = 0;
        int dmadev = 0;
        dev = Iocore.dmac + _DMAC.device;
        devterm = dev + ld32(Iocore.dmac + _DMAC.devices) * DMADEV.SIZEOF;
        dmadev = Dmac_h.DMADEV_NONE;
        while (dev < devterm) {
            if (ldu8(dev + DMADEV.channel) == channel) {
                dmadev = ldu8(dev + DMADEV.device);
            }
            dev += DMADEV.SIZEOF;
        }
        if (Integer.compareUnsigned(dmadev, 7 * DMAPROC.SIZEOF / DMAPROC.SIZEOF) >= 0) {
            dmadev = 0;
        }
        switch (dmadev) {
        case 0:
            break;
        case 1:
            break;
        case 2:
            break;
        case 3:
            break;
        case 4:
            break;
        case 5:
            break;
        case 6:
            break;
        }
        copy(Iocore.dmac + _DMAC.dmach + channel * _DMACH.SIZEOF + _DMACH.proc, dmaproc + dmadev * DMAPROC.SIZEOF, DMAPROC.SIZEOF);
    }

    public static void dmac_procset() {
        int i = 0;
        for (i = 0; i < 4; i = i + 1 & 0xff) {
            dmacset(i);
        }
    }

    public static void dmac_attach(int device, int channel) {
        dmac_detach(device);
        if (Integer.compareUnsigned(ld32(Iocore.dmac + _DMAC.devices), 8 * DMADEV.SIZEOF / DMADEV.SIZEOF) < 0) {
            st8(Iocore.dmac + _DMAC.device + ld32(Iocore.dmac + _DMAC.devices) * DMADEV.SIZEOF + DMADEV.device, device);
            st8(Iocore.dmac + _DMAC.device + ld32(Iocore.dmac + _DMAC.devices) * DMADEV.SIZEOF + DMADEV.channel, channel);
            st32(Iocore.dmac + _DMAC.devices, ld32(Iocore.dmac + _DMAC.devices) + 1);
            dmacset(channel);
        }
    }

    public static void dmac_detach(int device) {
        int dev = 0;
        int devterm = 0;
        int ch = 0;
        dev = Iocore.dmac + _DMAC.device;
        devterm = dev + ld32(Iocore.dmac + _DMAC.devices) * DMADEV.SIZEOF;
        while (dev < devterm) {
            if (ldu8(dev + DMADEV.device) == device) {
                break;
            }
            dev += DMADEV.SIZEOF;
        }
        if (dev < devterm) {
            ch = ldu8(dev + DMADEV.channel);
            dev += DMADEV.SIZEOF;
            while (dev < devterm) {
                copy(dev - 1 * DMADEV.SIZEOF, dev, DMADEV.SIZEOF);
                dev += DMADEV.SIZEOF;
            }
            st32(Iocore.dmac + _DMAC.devices, ld32(Iocore.dmac + _DMAC.devices) - 1);
            // if (ch < 5)
            dmacset(ch);
        }
    }
}
