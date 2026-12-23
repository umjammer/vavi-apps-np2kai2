// ported from np2kai: io/pci/98graphbridge.c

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
 * 98graphbridge.c
 */
@SuppressWarnings("unused")
public final class C98graphbridge {

    private C98graphbridge() {}

    public static int pcidev_98graphbridge_deviceid = 7;

    public static final int fp_pcidev_98graphbridge_cfgreg_w = fn((Fn.V_IIIII) C98graphbridge::pcidev_98graphbridge_cfgreg_w);

    public static void pcidev_98graphbridge_cfgreg_w(int devNumber, int funcNumber, int cfgregOffset, int sizeinbytes, int value) {
    }

    public static void pcidev_98graphbridge_reset(int pConfig) {
    }

    public static void pcidev_98graphbridge_bind() {
        int devid = pcidev_98graphbridge_deviceid;
        // 98グラフィックバスブリッジ
        Libc.memset(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF, 0, _PCIDEVICE.SIZEOF);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.enable, 1);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.skipirqtbl, 1);
        st32(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + _PCIDEVICE.regwfn, fp_pcidev_98graphbridge_cfgreg_w);
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.vendorID, 0x1033);
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.deviceID, 0x0009);
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.command, 0x0003);
        // 0x0006;//0x0003;
        st16(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.status, 0x0280);
        // 0x0000;//0x0280;
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.revisionID, 0x01);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode, 0x00);
        // レジスタレベルプログラミングインタフェース
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 1, 0x80);
        // サブクラスコード
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.classcode + 2, 0x03);
        // ベースクラスコード
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.cachelinesize, 0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.latencytimer, 0x0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.headertype, 0);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.BIST, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptline, 0x00);
        st8(Iocore.pcidev + _PCIDEV.devices + devid * _PCIDEVICE.SIZEOF + 12 + _PCIDEVICE_anon.header + _PCICSH.interruptpin, 0x00);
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
