// ported from np2kai: io/pci/cbusbridge.c

package vavi.apps.np2kai2.io.pci;

import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._PCICSH;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._PCIDEVICE;
import vavi.apps.np2kai2.struct._PCIDEVICE_anon;
import vavi.apps.np2kai2.struct._PCIDEVICE_anon_2;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cbusbridge.c
 */
@SuppressWarnings("unused")
public final class Cbusbridge {

    private Cbusbridge() {}

    public static int pcidev_cbusbridge_deviceid = 6;

    public static final int fp_pcidev_cbusbridge_cfgreg_w = fn((Fn.V_IIIII) Cbusbridge::pcidev_cbusbridge_cfgreg_w);

    public static void pcidev_cbusbridge_cfgreg_w(int devNumber, int funcNumber, int cfgregOffset, int sizeinbytes, int value) {
    }

    public static void pcidev_cbusbridge_reset(int pConfig) {
    }

    public static void pcidev_cbusbridge_bind() {
        int devid = pcidev_cbusbridge_deviceid;
        // PCI-Cバスブリッジ
        Libc.memset(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF, 0, _PCIDEVICE.SIZEOF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 1);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.skipirqtbl, 1);
        st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, fp_pcidev_cbusbridge_cfgreg_w);
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.vendorID, 0x1033);
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.deviceID, 0x0001);
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.command, 0x010f);
        // 0x010f;//0x0107;
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.status, 0x0200);
        // 0x0200;//0x0400;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.revisionID, 0x01);
        // 0x03;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode, 0x00);
        // レジスタレベルプログラミングインタフェース
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 1, 0x80);
        // サブクラスコード
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 2, 0x06);
        // ベースクラスコード
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.cachelinesize, 0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.latencytimer, 0x0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.headertype, 0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.BIST, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin, 0x01);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x40, 0x10);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x41, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x42, 0xEF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x43, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x44, 0xFA);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x45, 0xff);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x46, 0xfb);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x47, 0xff);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x48, 0xFE);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x49, 0xFF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x4A, 0xFE);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x4B, 0xFF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x4C, 0xFF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x4D, 0xFF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x4E, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x4F, 0x00);
        // pcidev.devices[devid].cfgreg8[0x40] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x41] = 0x10;
        // pcidev.devices[devid].cfgreg8[0x42] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x43] = 0xff;
        // pcidev.devices[devid].cfgreg8[0x44] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x45] = 0xff;
        // pcidev.devices[devid].cfgreg8[0x46] = 0xff;
        // pcidev.devices[devid].cfgreg8[0x47] = 0xff;
        // pcidev.devices[devid].cfgreg8[0x48] = 0x3f;
        // pcidev.devices[devid].cfgreg8[0x4C] = 0x3e;
        // pcidev.devices[devid].cfgreg8[0x4E] = 0x03;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x50, 0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x51, 1);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x52, 2);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x59, 9);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5a, 10);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5b, 11);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x5d, 13);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x50, 0x00EF0010);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x54, 0xFFFBFFFA);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x58, 0xFFFEFFFE);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x5C, 0x0000FFFF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x60, 0x03);
        // 0x80;//0x03;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x61, 0x05);
        // 0x80;//0x05;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x62, 0x06);
        // 0x80;//0x06;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.cfgreg8 + 0x63, 0x0c);
        // 0x80;//0x0c;
        //  PCI-Cバスブリッジ（違うバージョン）
        // ZeroMemory(pcidev.devices+devid, sizeof(_PCIDEVICE));
        // pcidev.devices[devid].enable = 1;
        // pcidev.devices[devid].regwfn = &pcidev_cbusbridge_cfgreg_w;
        // pcidev.devices[devid].header.vendorID = 0x1033;
        // pcidev.devices[devid].header.deviceID = 0x0001;
        // pcidev.devices[devid].header.command = 0x010f;//0x0107;
        // pcidev.devices[devid].header.status = 0x0200;//0x0400;
        // pcidev.devices[devid].header.revisionID = 0x00;//0x03;
        // pcidev.devices[devid].header.classcode[0] = 0x00; // レジスタレベルプログラミングインタフェース
        // pcidev.devices[devid].header.classcode[1] = 0x80; // サブクラスコード
        // pcidev.devices[devid].header.classcode[2] = 0x06; // ベースクラスコード
        // pcidev.devices[devid].header.cachelinesize = 0;
        // pcidev.devices[devid].header.latencytimer = 0x0;
        // pcidev.devices[devid].header.headertype = 0;
        // pcidev.devices[devid].header.BIST = 0x00;
        // pcidev.devices[devid].header.interruptline = 0x00;
        // pcidev.devices[devid].header.interruptpin = 0x00;
        // pcidev.devices[devid].cfgreg8[0x40] = 0x10;
        // pcidev.devices[devid].cfgreg8[0x41] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x42] = 0xEF;
        // pcidev.devices[devid].cfgreg8[0x43] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x44] = 0xFA;
        // pcidev.devices[devid].cfgreg8[0x45] = 0xff;
        // pcidev.devices[devid].cfgreg8[0x46] = 0xfb;
        // pcidev.devices[devid].cfgreg8[0x47] = 0xff;
        // pcidev.devices[devid].cfgreg8[0x48] = 0xFE;
        // pcidev.devices[devid].cfgreg8[0x49] = 0xFF;
        // pcidev.devices[devid].cfgreg8[0x4A] = 0xFE;
        // pcidev.devices[devid].cfgreg8[0x4B] = 0xFF;
        // pcidev.devices[devid].cfgreg8[0x4C] = 0xFF;
        // pcidev.devices[devid].cfgreg8[0x4D] = 0xFF;
        // pcidev.devices[devid].cfgreg8[0x4E] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x4F] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x50] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x51] = 0x01;
        // pcidev.devices[devid].cfgreg8[0x52] = 0x02;
        // pcidev.devices[devid].cfgreg8[0x53] = 0x0F;
        // pcidev.devices[devid].cfgreg8[0x54] = 0x04;
        // pcidev.devices[devid].cfgreg8[0x55] = 0x05;
        // pcidev.devices[devid].cfgreg8[0x56] = 0x86;
        // pcidev.devices[devid].cfgreg8[0x57] = 0x07;
        // pcidev.devices[devid].cfgreg8[0x58] = 0x08;
        // pcidev.devices[devid].cfgreg8[0x59] = 0x09;
        // pcidev.devices[devid].cfgreg8[0x5A] = 0x0A;
        // pcidev.devices[devid].cfgreg8[0x5B] = 0x0B;
        // pcidev.devices[devid].cfgreg8[0x5C] = 0x8C;
        // pcidev.devices[devid].cfgreg8[0x5D] = 0x0D;
        // pcidev.devices[devid].cfgreg8[0x5E] = 0x0E;
        // pcidev.devices[devid].cfgreg8[0x5F] = 0x8F;
        // pcidev.devices[devid].cfgreg8[0x59] = 9;
        // pcidev.devices[devid].cfgreg8[0x5a] = 10;
        // pcidev.devices[devid].cfgreg8[0x5b] = 11;
        // pcidev.devices[devid].cfgreg8[0x5d] = 13;
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x50, 0x00EF0010);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x54, 0xFFFBFFFA);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x58, 0xFFFEFFFE);
        // SETCFGREG_D(pcidev.devices[devid].cfgreg8, 0x5C, 0x0000FFFF);
        // pcidev.devices[devid].cfgreg8[0x60] = 0x03;//0x80;//0x03;
        // pcidev.devices[devid].cfgreg8[0x61] = 0x05;//0x80;//0x05;
        // pcidev.devices[devid].cfgreg8[0x62] = 0x06;//0x80;//0x06;
        // pcidev.devices[devid].cfgreg8[0x63] = 0x80;//0x0c;//0x80;//0x0c;
        // pcidev.devices[devid].cfgreg8[0x60] = 0x0A;//0x80;//0x03;
        // pcidev.devices[devid].cfgreg8[0x61] = 0x0A;//0x80;//0x05;
        // pcidev.devices[devid].cfgreg8[0x62] = 0x0A;//0x80;//0x06;
        // pcidev.devices[devid].cfgreg8[0x63] = 0x0A;//0x0c;//0x80;//0x0c;
        // pcidev.devices[devid].cfgreg8[0x64] = 0x10;
        // pcidev.devices[devid].cfgreg8[0x65] = 0x3F;
        // pcidev.devices[devid].cfgreg8[0x66] = 0x07;
        // pcidev.devices[devid].cfgreg8[0x67] = 0x18;
        // pcidev.devices[devid].cfgreg8[0x68] = 0x32;
        // pcidev.devices[devid].cfgreg8[0x69] = 0x01;
        // pcidev.devices[devid].cfgreg8[0x6A] = 0x00;
        // pcidev.devices[devid].cfgreg8[0x6B] = 0x0D;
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
        Libc.memset(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 268 + _PCIDEVICE_anon_2.headerrom, 0xff, _PCICSH.SIZEOF);
    }
}
