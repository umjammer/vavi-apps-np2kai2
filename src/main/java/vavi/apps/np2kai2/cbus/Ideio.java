// ported from np2kai: cbus/ideio.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.bios.Biosmem_h;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.fdd.Sxsicd;
import vavi.apps.np2kai2.fdd.Sxsicd_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.IDEIO;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._IDEDEV;
import vavi.apps.np2kai2.struct._IDEDRV;
import vavi.apps.np2kai2.struct._NEVENT;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ideio.c
 */
@SuppressWarnings("unused")
public final class Ideio {

    private Ideio() {}

    public static final int ideio = alloc(IDEIO.SIZEOF, 4);
    public static final int serial = alloc(21, 4);
    public static final int firm = alloc(9, 4);
    public static final int model = alloc(41, 4);
    public static final int model48 = alloc(41, 4);
    public static final int cdrom_serial = alloc(21, 4);
    public static final int cdrom_firm = alloc(9, 4);
    public static final int cdrom_model = alloc(41, 4);
    public static int cdda_softvolume_L = 0;
    public static int cdda_softvolume_R = 0;
    public static int cdda_softvolumereg_L = 0xff;
    public static int cdda_softvolumereg_R = 0xff;
    public static int playdevaudio_sampcount2_n = 0;

    public static final int fp_ideio_bind = fn((Fn.V_) Ideio::ideio_bind);
    public static final int fp_ideio_i1e8e = fn((Fn.I_I) Ideio::ideio_i1e8e);
    public static final int fp_ideio_i430 = fn((Fn.I_I) Ideio::ideio_i430);
    public static final int fp_ideio_i433 = fn((Fn.I_I) Ideio::ideio_i433);
    public static final int fp_ideio_i435 = fn((Fn.I_I) Ideio::ideio_i435);
    public static final int fp_ideio_i642 = fn((Fn.I_I) Ideio::ideio_i642);
    public static final int fp_ideio_i644 = fn((Fn.I_I) Ideio::ideio_i644);
    public static final int fp_ideio_i646 = fn((Fn.I_I) Ideio::ideio_i646);
    public static final int fp_ideio_i648 = fn((Fn.I_I) Ideio::ideio_i648);
    public static final int fp_ideio_i64a = fn((Fn.I_I) Ideio::ideio_i64a);
    public static final int fp_ideio_i64c = fn((Fn.I_I) Ideio::ideio_i64c);
    public static final int fp_ideio_i64e = fn((Fn.I_I) Ideio::ideio_i64e);
    public static final int fp_ideio_i74c = fn((Fn.I_I) Ideio::ideio_i74c);
    public static final int fp_ideio_i74e = fn((Fn.I_I) Ideio::ideio_i74e);
    public static final int fp_ideio_o1e8e = fn((Fn.V_II) Ideio::ideio_o1e8e);
    public static final int fp_ideio_o430 = fn((Fn.V_II) Ideio::ideio_o430);
    public static final int fp_ideio_o433 = fn((Fn.V_II) Ideio::ideio_o433);
    public static final int fp_ideio_o435 = fn((Fn.V_II) Ideio::ideio_o435);
    public static final int fp_ideio_o642 = fn((Fn.V_II) Ideio::ideio_o642);
    public static final int fp_ideio_o644 = fn((Fn.V_II) Ideio::ideio_o644);
    public static final int fp_ideio_o646 = fn((Fn.V_II) Ideio::ideio_o646);
    public static final int fp_ideio_o648 = fn((Fn.V_II) Ideio::ideio_o648);
    public static final int fp_ideio_o64a = fn((Fn.V_II) Ideio::ideio_o64a);
    public static final int fp_ideio_o64c = fn((Fn.V_II) Ideio::ideio_o64c);
    public static final int fp_ideio_o64e = fn((Fn.V_II) Ideio::ideio_o64e);
    public static final int fp_ideio_o74c = fn((Fn.V_II) Ideio::ideio_o74c);
    public static final int fp_ideio_o74e = fn((Fn.V_II) Ideio::ideio_o74e);
    public static final int fp_ideio_reset = fn((Fn.V_I) Ideio::ideio_reset);
    public static final int fp_ideioint = fn((Fn.V_I) Ideio::ideioint);
    public static final int fp_ideioint2 = fn((Fn.V_I) Ideio::ideioint2);
    public static final int fp_playaudio = fn((Fn.V_III) Ideio::playaudio);

    static final int s_0 = cstr("ideio: unknown command %.2x");
    static final int s_1 = cstr("%s");
    static final int s_2 = cstr("ide.rom");
    static final int s_3 = cstr("d8000.rom");
    static final int s_4 = cstr("bank3.bin");
    static final int s_5 = cstr("bios9821.rom");

    /** initial values of the static data */
    public static void init_() {
        stz(serial, "824919341192        ");
        stz(firm, "A5U.1200");
        stz(model, "QUANTUM FIREBALL CR                     ");
        stz(model48, "NYANTUM YARNBALL CR                     ");
        stz(cdrom_serial, "1.0                 ");
        stz(cdrom_firm, "        ");
        stz(cdrom_model, "NEC CD-ROM DRIVE:98                     ");
    }

    public static int getidedev() {
        int bank = 0;
        bank = ldu8(ideio + IDEIO.bank + 1) & 0x7f;
        if (Integer.compareUnsigned(bank, 2) < 0) {
            return ideio + IDEIO.dev + bank * _IDEDEV.SIZEOF;
        } else {
            return 0;
        }
    }

    public static int getidedrv() {
        int dev = 0;
        int drv = 0;
        dev = getidedev();
        if (dev != 0) {
            drv = dev + _IDEDEV.drv + ld32(dev + _IDEDEV.drivesel) * _IDEDRV.SIZEOF;
            if (ldu8(drv + _IDEDRV.device) != Ideio_h.IDETYPE_NONE) {
                return drv;
            }
        }
        return 0;
    }

    public static int setidentify(int drv) {
        final int fp = enter(512);
        int sxsi = 0;
        final int tmp = fp + 0;
        int p = 0;
        int i = 0;
        long size = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        if (sxsi == 0 || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0 && ldu8(drv + _IDEDRV.device) != Ideio_h.IDETYPE_CDROM) {
            leave(fp + 512);
            return Common_h.FAILURE;
        }
        Libc.memset(tmp, 0, 512);
        // とりあえず使ってる部分だけ
        if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
            st16(tmp, 0x0040);
            // non removable device
            st16(tmp + 2, ldu16(sxsi + _SXSIDEV.cylinders));
            st16(tmp + 6, ldu8(sxsi + _SXSIDEV.surfaces));
            st16(tmp + 8, ldu8(sxsi + _SXSIDEV.sectors) * 512 & 0xffff);
            st16(tmp + 12, ldu8(sxsi + _SXSIDEV.sectors));
            for (i = 0; Integer.compareUnsigned(i, 10) < 0; i++) {
                st16(tmp + (10 + i) * 2, (lds8(serial + i * 2) << 8) + lds8(serial + (i * 2 + 1)) & 0xffff);
            }
            st16(tmp + 24, '0' + ldu8(drv + _IDEDRV.sxsidrv));
            // シリアル番号はユニークにしておかないと駄目っぽい
            st16(tmp + 44, 4);
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                st16(tmp + (23 + i) * 2, (lds8(firm + i * 2) << 8) + lds8(firm + (i * 2 + 1)) & 0xffff);
            }
            for (i = 0; Integer.compareUnsigned(i, 20) < 0; i++) {
                st16(tmp + (27 + i) * 2, (lds8(model + i * 2) << 8) + lds8(model + (i * 2 + 1)) & 0xffff);
            }
            st16(tmp + 94, 0x8000 | 128);
            // multiple
            st16(tmp + 98, 0x0200);
            // support LBA
            st16(tmp + 102, 0x0278);
            st16(tmp + 106, 0x0003);
            size = (long) ldu16(sxsi + _SXSIDEV.cylinders) * (long) ldu8(sxsi + _SXSIDEV.surfaces) * (long) ldu8(sxsi + _SXSIDEV.sectors);
            st16(tmp + 108, (int) (size / (long) ldu8(drv + _IDEDRV.surfaces) / (long) ldu8(drv + _IDEDRV.sectors)) & 0xffff);
            // sxsi->cylinders;
            st16(tmp + 110, ldu8(drv + _IDEDRV.surfaces));
            // sxsi->surfaces;
            st16(tmp + 112, ldu8(drv + _IDEDRV.sectors));
            // sxsi->sectors;
            size = (long) ldu16(tmp + 108) * (long) ldu16(tmp + 110) * (long) ldu16(tmp + 112);
            st16(tmp + 114, (int) size & 0xffff);
            st16(tmp + 116, (int) (size >> 16) & 0xffff);
            st16(tmp + 118, 0x0100 | ldu8(drv + _IDEDRV.mulmode));
            // current multiple mode
            st16(tmp + 120, (int) size & 0xffff);
            st16(tmp + 122, (int) (size >> 16) & 0xffff);
            st16(tmp + 126, 0x0000);
            // no support multiword DMA
            st16(tmp + 128, 0x0003);
            // device supports PIO mode 3, 4
            st16(tmp + 162, 0);
            st16(tmp + 164, 0x4200);
            // support NOP, DEVICE RESET and Write Cache
            if (ld64(sxsi + _SXSIDEV.totals) > (long) (65535 * 16 * 255)) {
                // 48-bit LBA
                long tmpCyl = (int) (ld64(sxsi + _SXSIDEV.totals) / 255L / 255L) & 0xffffffffL;
                st16(tmp + 160, 0x007e);
                // support ATA-1 to 6
                st16(tmp + 162, 0);
                st16(tmp + 164, 0x0200);
                // support DEVICE RESET
                st16(tmp + 166, 0x4400);
                // 48-bit Address feature set supported
                st16(tmp + 172, 0x4400);
                // 48-bit Address feature set supported
                st16(tmp + 200, (int) ld64(sxsi + _SXSIDEV.totals) & 0xffff);
                // Maximum user LBA for 48-bit Address
                // feature set 1
                st16(tmp + 202, (int) (ld64(sxsi + _SXSIDEV.totals) >> 16) & 0xffff);
                // Maximum user LBA for 48-bit Address feature set 2
                st16(tmp + 204, (int) (ld64(sxsi + _SXSIDEV.totals) >> 32) & 0xffff);
                // Maximum user LBA for 48-bit Address feature set 3
                st16(tmp + 206, (int) (ld64(sxsi + _SXSIDEV.totals) >> 48) & 0xffff);
                // Maximum user LBA for 48-bit Address feature set 4
                if (ldu16(tmp + 204) != 0 || ldu16(tmp + 206) != 0 || (ldu16(tmp + 202) & 0xf000) != 0) {
                    st16(tmp + 120, 0xffff);
                    st16(tmp + 122, 0xfff);
                } else {
                    st16(tmp + 120, ldu16(tmp + 200));
                    st16(tmp + 122, ldu16(tmp + 202));
                }
                st16(tmp + 108, (int) (tmpCyl < (long) 0xffff ? tmpCyl : (long) 0xffff) & 0xffff);
                st16(tmp + 110, 255);
                st16(tmp + 112, 255);
                size = (long) ldu16(tmp + 108) * (long) ldu16(tmp + 110) * (long) ldu16(tmp + 112);
                st16(tmp + 114, (int) size & 0xffff);
                st16(tmp + 116, (int) (size >> 16) & 0xffff);
                for (i = 0; Integer.compareUnsigned(i, 20) < 0; i++) {
                    st16(tmp + (27 + i) * 2, (lds8(model48 + i * 2) << 8) + lds8(model48 + (i * 2 + 1)) & 0xffff);
                }
            }
            {
                st16(tmp + 160, 0x003e);
            }
        } else if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
            st16(tmp, 0x8580);
            // ATAPI,CD-ROM,removable,12bytes PACKET
            for (i = 0; Integer.compareUnsigned(i, 10) < 0; i++) {
                st16(tmp + (10 + i) * 2, (lds8(cdrom_serial + i * 2) << 8) + lds8(cdrom_serial + (i * 2 + 1)) & 0xffff);
            }
            st16(tmp + 24, '0' + ldu8(drv + _IDEDRV.sxsidrv));
            // シリアル番号はユニークにしておかないと駄目っぽい
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                st16(tmp + (23 + i) * 2, (lds8(cdrom_firm + i * 2) << 8) + lds8(cdrom_firm + (i * 2 + 1)) & 0xffff);
            }
            for (i = 0; Integer.compareUnsigned(i, 20) < 0; i++) {
                st16(tmp + (27 + i) * 2, (lds8(cdrom_model + i * 2) << 8) + lds8(cdrom_model + (i * 2 + 1)) & 0xffff);
            }
            st16(tmp + 98, 0x0200);
            // support LBA
            st16(tmp + 102, 0x0278);
            st16(tmp + 106, 0x0003);
            st16(tmp + 126, 0x0000);
            // no support multiword DMA
            st16(tmp + 128, 0x0003);
            // device supports PIO mode 3, 4
            st16(tmp + 160, 0x003e);
            // support ATA-1 to 5
            st16(tmp + 164, 0x0214);
            // support PACKET/DEVICE RESET
            st16(tmp + 252, 0x0000);
        }
        if ((ldu8(drv + _IDEDRV.sxsidrv) & 0x1) != 0) {
            // slave
            st16(tmp + 186, 0x4b00);
        } else {
            // master
            st16(tmp + 186, 0x407b);
        }
        p = drv + _IDEDRV.buf;
        for (i = 0; Integer.compareUnsigned(i, 256) < 0; i++) {
            st8(p, ldu16(tmp + i * 2) & 0xff);
            st8(p + 1, ldu16(tmp + i * 2) >> 8);
            p += 2;
        }
        st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_IN);
        st8(drv + _IDEDRV.buftc, Ideio_h.IDETC_TRANSFEREND);
        st32(drv + _IDEDRV.bufpos, 0);
        st32(drv + _IDEDRV.bufsize, 512);
        leave(fp + 512);
        return Common_h.SUCCESS;
    }

    public static void setintr(int drv) {
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            st8(ideio + IDEIO.bank, ldu8(ideio + IDEIO.bank + 1) | 0x80);
            // ????
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
            if (ldu8(ideio + IDEIO.bios) != Ideio_h.IDETC_BIOS) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH) | 0x01);
            }
        }
    }

    /**
     * 割り込み後にBSYを解除し、DRQをセットする（コマンド継続中など）
     */
    public static void ideioint(int item) {
        int drv = 0;
        int dev = 0;
        // ドライブがあるか
        dev = getidedev();
        if (dev == 0) {
            return;
        }
        drv = getidedrv();
        if (drv == 0) {
            return;
        }
        // BUSY解除
        if (ldu8(dev + _IDEDEV.drv + _IDEDRV.status) != 0xFF) {
            st8(dev + _IDEDEV.drv + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + _IDEDRV.status) | Ideio_h.IDESTAT_DRQ);
            st8(dev + _IDEDEV.drv + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
        }
        if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status) != 0xFF) {
            st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status) | Ideio_h.IDESTAT_DRQ);
            st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
        }
        // 割り込み実行//(割り込みはドライブ毎には指定できない仕様)
        if ((ldu8(dev + _IDEDEV.drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0 || (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
            if (ldu8(ideio + IDEIO.bios) != Ideio_h.IDETC_BIOS) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH) | 0x01);
            }
        }
    }

    /**
     * 割り込み後にBSYを解除し、DRQも解除する（コマンド終了時など）
     */
    public static void ideioint2(int item) {
        int drv = 0;
        int dev = 0;
        // ドライブがあるか
        dev = getidedev();
        if (dev == 0) {
            return;
        }
        drv = getidedrv();
        if (drv == 0) {
            return;
        }
        // BUSY解除
        if (ldu8(dev + _IDEDEV.drv + _IDEDRV.status) != 0xFF) {
            st8(dev + _IDEDEV.drv + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
            st8(dev + _IDEDEV.drv + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
        }
        if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status) != 0xFF) {
            st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
            st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
        }
        // 割り込み実行//(割り込みはドライブ毎には指定できない仕様)
        if ((ldu8(dev + _IDEDEV.drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0 || (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
            if (ldu8(ideio + IDEIO.bios) != Ideio_h.IDETC_BIOS) {
                st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH) | 0x01);
            }
        }
    }

    /**
     * 遅延付き割り込み
     */
    public static void setdintr(int drv, int errno, int status, int delay) {
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // drv->status |= IDESTAT_BSY;
            st8(ideio + IDEIO.bank, ldu8(ideio + IDEIO.bank + 1) | 0x80);
            // ????
            //  指定した時間遅延（マイクロ秒）
            // nevent_set(NEVENT_SASIIO, (pccore.realclock / 1000 / 1000) * delay,
            // ideioint, NEVENT_ABSOLUTE);
            // 指定した時間遅延（クロック数）
            if (delay == 0) {
                ideioint(Nevent.g_nevent + _NEVENT.item + 26 * _NEVENTITEM.SIZEOF);
            } else {
                Nevent.nevent_set(Nevent_h.NEVENT_SASIIO, delay, fp_ideioint, Nevent_h.NEVENT_ABSOLUTE);
            }
        }
    }

    public static void setdintr2(int drv, int errno, int status, int delay) {
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // drv->status |= IDESTAT_BSY;
            st8(ideio + IDEIO.bank, ldu8(ideio + IDEIO.bank + 1) | 0x80);
            // ????
            //  指定した時間遅延（マイクロ秒）
            // nevent_set(NEVENT_SASIIO, (pccore.realclock / 1000 / 1000) * delay,
            // ideioint, NEVENT_ABSOLUTE);
            // 指定した時間遅延（クロック数）
            if (delay == 0) {
                ideioint2(Nevent.g_nevent + _NEVENT.item + 26 * _NEVENTITEM.SIZEOF);
            } else {
                Nevent.nevent_set(Nevent_h.NEVENT_SASIIO, delay, fp_ideioint2, Nevent_h.NEVENT_ABSOLUTE);
            }
        }
    }

    public static void cmdabort(int drv) {
        st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_ERR);
        st8(drv + _IDEDRV.error, Ideio_h.IDEERR_ABRT);
        st8(drv + _IDEDRV.lba48mode, 0);
        setintr(drv);
    }

    public static void drvreset(int drv) {
        if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
            st8(drv + _IDEDRV.hd, 0x10);
            st8(drv + _IDEDRV.sc, 0x01);
            st8(drv + _IDEDRV.sn, 0x01);
            st16(drv + _IDEDRV.cy, 0xeb14);
            st8(drv + _IDEDRV.status, 0);
        } else {
            st8(drv + _IDEDRV.hd, 0x00);
            st8(drv + _IDEDRV.sc, 0x01);
            st8(drv + _IDEDRV.sn, 0x01);
            st16(drv + _IDEDRV.cy, 0x0000);
            st8(drv + _IDEDRV.lba48 + 1, st8(drv + _IDEDRV.lba48 + 2, st8(drv + _IDEDRV.lba48 + 3, st8(drv + _IDEDRV.lba48 + 4, st8(drv + _IDEDRV.lba48 + 5, 0)))));
            st8(drv + _IDEDRV.lba48, 1);
            st16(drv + _IDEDRV.lba48sc, 0x0001);
            // drv->status = IDESTAT_DRDY;
            st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC);
        }
    }

    public static void panic(int str, int va) {
        final int fp = enter(2064);
        final int buf = fp + 0;
        final int ap_p = fp + 2048;
        st32(ap_p, va);
        Libc.vsnprintf(buf, 2048, str, ld32(ap_p));
        Libc.exit(1);
        leave(fp + 2064);
    }

    public static void incsec(int drv) {
        if ((ldu8(drv + _IDEDRV.dr) & Ideio_h.IDEDEV_LBA) == 0) {
            st8(drv + _IDEDRV.sn, ldu8(drv + _IDEDRV.sn) + 1 & 0xff);
            if (ldu8(drv + _IDEDRV.sn) <= ldu8(drv + _IDEDRV.sectors) && ldu8(drv + _IDEDRV.sn) != 0) {
                return;
            }
            st8(drv + _IDEDRV.sn, 1);
            st8(drv + _IDEDRV.hd, ldu8(drv + _IDEDRV.hd) + 1 & 0xff);
            if (ldu8(drv + _IDEDRV.hd) < ldu8(drv + _IDEDRV.surfaces)) {
                return;
            }
            st8(drv + _IDEDRV.hd, 0);
            st16(drv + _IDEDRV.cy, ldu16(drv + _IDEDRV.cy) + 1 & 0xffff);
        } else {
            // 48-bit Address feature set
            {
                int i = 0;
                for (i = 0; i < 6; i++) {
                    st8(drv + _IDEDRV.lba48 + i, ldu8(drv + _IDEDRV.lba48 + i) + 1 & 0xff);
                    if (ldu8(drv + _IDEDRV.lba48 + i) != 0) {
                        break;
                    }
                }
            }
            st8(drv + _IDEDRV.sn, ldu8(drv + _IDEDRV.sn) + 1 & 0xff);
            if (ldu8(drv + _IDEDRV.sn) != 0) {
                return;
            }
            st16(drv + _IDEDRV.cy, ldu16(drv + _IDEDRV.cy) + 1 & 0xffff);
            if (ldu16(drv + _IDEDRV.cy) != 0) {
                return;
            }
            st8(drv + _IDEDRV.hd, ldu8(drv + _IDEDRV.hd) + 1 & 0xff);
        }
    }

    public static void ideio_setcursec(long pos) {
        int drv = 0;
        int shift = 0;
        int i = 0;
        drv = getidedrv();
        if (drv != 0) {
            if ((ldu8(drv + _IDEDRV.dr) & Ideio_h.IDEDEV_LBA) == 0) {
                st8(drv + _IDEDRV.sn, (int) (pos % (long) ldu8(drv + _IDEDRV.sectors) + 1L) & 0xff);
                pos /= (long) ldu8(drv + _IDEDRV.sectors);
                st8(drv + _IDEDRV.hd, (int) (pos % (long) ldu8(drv + _IDEDRV.surfaces)) & 0xff);
                pos /= (long) ldu8(drv + _IDEDRV.surfaces);
                st16(drv + _IDEDRV.cy, (int) (pos & (long) 0xffff));
            } else {
                st8(drv + _IDEDRV.sn, (int) (pos & (long) 0xff));
                st16(drv + _IDEDRV.cy, (int) (pos >> 8 & (long) 0xffff));
                st8(drv + _IDEDRV.hd, (int) (pos >> 24 & (long) 0xff));
                // 48-bit Address feature set
                for (i = 0; i < 6; i++) {
                    st8(drv + _IDEDRV.lba48 + i, (int) (pos >> shift & (long) 0xff));
                    shift += 8;
                }
            }
        }
    }

    public static long getcursec(int drv) {
        long ret = 0;
        if (ldu8(drv + _IDEDRV.lba48mode) != 0) {
            int i = 0;
            ret = 0L;
            for (i = 0; i < 6; i++) {
                ret <<= 8;
                ret |= (long) ldu8(drv + _IDEDRV.lba48 + (5 - i));
            }
        } else {
            if ((ldu8(drv + _IDEDRV.dr) & Ideio_h.IDEDEV_LBA) == 0) {
                ret = (long) ldu16(drv + _IDEDRV.cy);
                ret *= (long) ldu8(drv + _IDEDRV.surfaces);
                ret += (long) ldu8(drv + _IDEDRV.hd);
                ret *= (long) ldu8(drv + _IDEDRV.sectors);
                ret += (long) (ldu8(drv + _IDEDRV.sn) - 1);
            } else {
                ret = (long) ldu8(drv + _IDEDRV.sn);
                ret |= (long) (ldu16(drv + _IDEDRV.cy) << 8);
                ret |= (long) (ldu8(drv + _IDEDRV.hd) << 24);
            }
        }
        return ret;
    }

    public static void readsec(int drv) {
        long sec = 0;
        L1: {
            if (ldu8(drv + _IDEDRV.device) != Ideio_h.IDETYPE_HDD) {
                break L1;
            }
            sec = getcursec(drv);
            // TRACEOUT(("readsec->drv %d sec %x cnt %d thr %d",
            // drv->sxsidrv, sec,
            // drv->mulcnt, drv->multhr));
            if (Sxsi.sxsi_read(ldu8(drv + _IDEDRV.sxsidrv), sec, drv + _IDEDRV.buf, 512) != 0) {
                break L1;
            }
            st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_IN);
            st8(drv + _IDEDRV.buftc, Ideio_h.IDETC_TRANSFEREND);
            st32(drv + _IDEDRV.bufpos, 0);
            st32(drv + _IDEDRV.bufsize, 512);
            // READはI/Oポートで読み取るデータが準備できたら割り込み
            if (true) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
                st8(drv + _IDEDRV.error, 0);
                if (ldu8(drv + _IDEDRV.mulcnt) == 0) {
                    // READ MULTIPLEではブロック単位で割り込み
                    if (ld32(ideio + IDEIO.rwait) != 0) {
                        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_BSY);
                        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
                        setdintr(drv, 0, 0, ld32(ideio + IDEIO.rwait));
                    } else {
                        setintr(drv);
                    }
                }
            }
            st8(drv + _IDEDRV.mulcnt, ldu8(drv + _IDEDRV.mulcnt) + 1 & 0xff);
            if (ldu8(drv + _IDEDRV.mulcnt) >= ldu8(drv + _IDEDRV.multhr)) {
                st8(drv + _IDEDRV.mulcnt, 0);
            }
            return;
        }
        cmdabort(drv);
    }

    public static void writeinit(int drv) {
        L1: {
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
                break L1;
            }
            st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_OUT);
            st8(drv + _IDEDRV.buftc, Ideio_h.IDETC_TRANSFEREND);
            st32(drv + _IDEDRV.bufpos, 0);
            st32(drv + _IDEDRV.bufsize, 512);
            if (true) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
                st8(drv + _IDEDRV.error, 0);
            }
            return;
        }
        cmdabort(drv);
    }

    public static void writesec(int drv) {
        L1: {
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
                break L1;
            }
            st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_OUT);
            st8(drv + _IDEDRV.buftc, Ideio_h.IDETC_TRANSFEREND);
            st32(drv + _IDEDRV.bufpos, 0);
            st32(drv + _IDEDRV.bufsize, 512);
            // WRITEはデータ書き込みが完了したら割り込み
            st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
            st8(drv + _IDEDRV.error, 0);
            st8(drv + _IDEDRV.mulcnt, ldu8(drv + _IDEDRV.mulcnt) + 1 & 0xff);
            if (ldu8(drv + _IDEDRV.mulcnt) >= ldu8(drv + _IDEDRV.multhr)) {
                st8(drv + _IDEDRV.mulcnt, 0);
            }
            if (ldu8(drv + _IDEDRV.mulcnt) == 0) {
                // WRITE MULTIPLEの時はブロック書き込み完了時に割り込み ->
                // 最後の割り込みはideio_w16()内に存在
                if (ld32(ideio + IDEIO.wwait) != 0) {
                    st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_BSY);
                    st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
                    setdintr(drv, 0, 0, ld32(ideio + IDEIO.wwait));
                } else {
                    setintr(drv);
                }
            }
            return;
        }
        cmdabort(drv);
    }

    public static void ideio_o430(int port, int dat) {
        if ((dat & 0x80) == 0) {
            // char buf[100] = {0};
            if ((port >>> 1 & 1) != 0) {
                // 432h
                st8(ideio + IDEIO.bank + (port >>> 1 & 1), dat & 0x71);
            } else {
                // 430h
                st8(ideio + IDEIO.bank + (port >>> 1 & 1), dat & 0x71);
            }
        }
        // XXX: WORKAROUND for WinNT4.0 正常な接続フラグに書き戻す
        if (ldu8(Cpumem.mem + 0x05bb) != 0) {
            st8(Cpumem.mem + 0x05ba, ldu8(Cpumem.mem + 0x05bb));
            st8(Cpumem.mem + 0x05bb, 0);
        }
    }

    public static int ideio_i430(int port) {
        int bank = 0;
        int ret = 0;
        bank = port >>> 1 & 1;
        ret = ldu8(ideio + IDEIO.bank + bank);
        if ((port >>> 1 & 1) != 0) {
        } else {
            // 430h
            int compmode = Sxsi.sxsi_getdevtype(0) != Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(1) != Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(2) == Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(3) != Sxsi_h.SXSIDEV_CDROM ? 1 : 0;
            // 旧機種互換モード？
            int dev = 0;
            dev = getidedev();
            if (dev != 0) {
                ret = compmode != 0 ? 0 : 1;
                // Win2000はbit6が1の時スレーブデバイスを見に行く
                if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.device) != Ideio_h.IDETYPE_NONE) {
                    ret = ret | 0x40;
                }
            }
        }
        st8(ideio + IDEIO.bank + bank, ret & ~0x80);
        return ret & 0x7f;
    }

    public static void ideio_o433(int port, int dat) {
    }

    public static int ideio_i433(int port) {
        int bank = 0;
        int ret = 0;
        bank = port >>> 1 & 1;
        ret = (ldu8(ideio + IDEIO.bank + bank) & 0x1) != 0 ? 0x2 : 0x0;
        if (ret == 0x2 && ldu8(ideio + IDEIO.dev + 1 * _IDEDEV.SIZEOF + _IDEDEV.drv + _IDEDRV.device) == Ideio_h.IDETYPE_NONE && ldu8(ideio + IDEIO.dev + 1 * _IDEDEV.SIZEOF + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
            ret = 0;
        }
        // OutputDebugStringA("IN 433h¥n");
        return ret;
    }

    public static void ideio_o435(int port, int dat) {
    }

    public static int ideio_i435(int port) {
        return 0x00;
    }

    public static void ideio_o642(int port, int dat) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            st8(drv + _IDEDRV.wp, dat);
        }
    }

    public static void ideio_o644(int port, int dat) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            st8(drv + _IDEDRV.sc, dat);
            st16(drv + _IDEDRV.lba48sc, ldu16(drv + _IDEDRV.lba48sc) << 8 & 0xffff);
            st16(drv + _IDEDRV.lba48sc, ldu16(drv + _IDEDRV.lba48sc) | dat);
        }
    }

    public static void ideio_o646(int port, int dat) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            st8(drv + _IDEDRV.sn, dat);
            st8(drv + _IDEDRV.lba48 + 3, ldu8(drv + _IDEDRV.lba48));
            st8(drv + _IDEDRV.lba48, dat);
        }
    }

    public static void ideio_o648(int port, int dat) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            st16(drv + _IDEDRV.cy, ldu16(drv + _IDEDRV.cy) & 0xff00);
            st16(drv + _IDEDRV.cy, ldu16(drv + _IDEDRV.cy) | dat);
            st8(drv + _IDEDRV.lba48 + 4, ldu8(drv + _IDEDRV.lba48 + 1));
            st8(drv + _IDEDRV.lba48 + 1, dat);
        }
    }

    public static void ideio_o64a(int port, int dat) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            st16(drv + _IDEDRV.cy, ldu16(drv + _IDEDRV.cy) & 0x00ff);
            st16(drv + _IDEDRV.cy, ldu16(drv + _IDEDRV.cy) | dat << 8);
            st8(drv + _IDEDRV.lba48 + 5, ldu8(drv + _IDEDRV.lba48 + 2));
            st8(drv + _IDEDRV.lba48 + 2, dat);
        }
    }

    public static void ideio_o64c(int port, int dat) {
        int dev = 0;
        int drvnum = 0;
        dev = getidedev();
        if (dev == 0) {
            return;
        }
        drvnum = dat >> 4 & 1;
        if (ld32(dev + _IDEDEV.drivesel) != drvnum) {
        }
        st8(dev + _IDEDEV.drv + drvnum * _IDEDRV.SIZEOF + _IDEDRV.dr, dat & 0xf0);
        // #if defined(SUPPORT_IDEIO_48BIT)
        // {
        // SXSIDEV sxsi = sxsi_getptr(dev->drv[drvnum].sxsidrv);
        // if(sxsi->totals > 65535*16*255){
        // dev->drv[drvnum].dr |= IDEDEV_LBA;
        // }
        // }
        // #endif
        st8(dev + _IDEDEV.drv + drvnum * _IDEDRV.SIZEOF + _IDEDRV.hd, dat & 0x0f);
        st32(dev + _IDEDEV.drivesel, drvnum);
    }

    public static void ideio_o64e(int port, int dat) {
        int drv = 0;
        int d = 0;
        int dev = 0;
        int i = 0;
        // execute device diagnostic
        if (dat == 0x90) {
            dev = getidedev();
            if (dev != 0) {
                for (i = 0; i < 2; i++) {
                    d = dev + _IDEDEV.drv + i * _IDEDRV.SIZEOF;
                    drvreset(d);
                    st8(d + _IDEDRV.error, 0x01);
                    if (ldu8(dev + _IDEDEV.drv + i * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
                        st8(d + _IDEDRV.error, 0x00);
                    }
                    if (i == 0) {
                        if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
                            st8(d + _IDEDRV.error, ldu8(d + _IDEDRV.error) | 0x80);
                        }
                    }
                }
            }
            return;
        }
        drv = getidedrv();
        if (drv == 0) {
            return;
        }
        st8(drv + _IDEDRV.cmd, dat);
        switch (dat) {
        case 0x00:
            break;
        case 0x08:
            drvreset(drv);
            st8(drv + _IDEDRV.error, 0x01);
            dev = getidedev();
            if (dev != 0) {
                if (ldu8(dev + _IDEDEV.drv + ld32(dev + _IDEDEV.drivesel) * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
                    st8(drv + _IDEDRV.error, 0x00);
                }
                if (ld32(dev + _IDEDEV.drivesel) == 0) {
                    if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_NONE) {
                        st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | 0x80);
                    }
                }
            }
            setintr(drv);
            break;
        case 0x10:
        case 0x11:
        case 0x12:
        case 0x13:
        case 0x14:
        case 0x15:
        case 0x16:
        case 0x17:
        case 0x18:
        case 0x19:
        case 0x1a:
        case 0x1b:
        case 0x1c:
        case 0x1d:
        case 0x1e:
        case 0x1f:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                // drv->hd = 0x00;
                // drv->sc = 0x00;
                st16(drv + _IDEDRV.cy, 0x0000);
                st8(drv + _IDEDRV.lba48, st8(drv + _IDEDRV.lba48 + 1, st8(drv + _IDEDRV.lba48 + 2, st8(drv + _IDEDRV.lba48 + 3, st8(drv + _IDEDRV.lba48 + 4, st8(drv + _IDEDRV.lba48 + 5, 0))))));
                // if (!(drv->dr & IDEDEV_LBA)) {
                // drv->sn = 0x01;
                // }
                // else {
                // drv->sn = 0x00;
                // }
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC);
                st8(drv + _IDEDRV.error, 0);
                setintr(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0x20:
        case 0x21:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, 1);
                readsec(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0x30:
        case 0x31:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, 1);
                writeinit(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0x40:
        case 0x41:
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
            setintr(drv);
            break;
        case 0x91:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.surfaces, ldu8(drv + _IDEDRV.hd) + 1 & 0xff);
                st8(drv + _IDEDRV.sectors, ldu8(drv + _IDEDRV.sc));
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DRQ | Ideio_h.IDESTAT_ERR | 0x20));
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_DRDY);
                setintr(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0xa0:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
                st8(drv + _IDEDRV.sc, ldu8(drv + _IDEDRV.sc) & ~(Ideio_h.IDEINTR_REL | Ideio_h.IDEINTR_IO));
                st8(drv + _IDEDRV.sc, ldu8(drv + _IDEDRV.sc) | Ideio_h.IDEINTR_CD);
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DMRD | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_CHK));
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | (Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DRQ | Ideio_h.IDESTAT_DSC));
                st8(drv + _IDEDRV.error, 0);
                st32(drv + _IDEDRV.bufpos, 0);
                st32(drv + _IDEDRV.bufsize, 12);
                st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_OUT);
                st8(drv + _IDEDRV.buftc, Ideio_h.IDETC_TRANSFEREND);
                break;
            }
            cmdabort(drv);
            break;
        case 0xa1:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM && setidentify(drv) == Common_h.SUCCESS) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
                st8(drv + _IDEDRV.error, 0);
                setintr(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0xb0:
            cmdabort(drv);
            break;
        case 0xc4:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, ldu8(drv + _IDEDRV.mulmode));
                readsec(drv);
                break;
            }
            cmdabort(drv);
            break;
        case 0xc5:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, ldu8(drv + _IDEDRV.mulmode));
                writeinit(drv);
                break;
            }
            cmdabort(drv);
            break;
        case 0xc6:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                switch (ldu8(drv + _IDEDRV.sc)) {
                case 2:
                case 4:
                case 8:
                case 16:
                case 32:
                case 64:
                case 128:
                    if (ldu8(drv + _IDEDRV.sc) <= 128) {
                        st8(drv + _IDEDRV.mulmode, ldu8(drv + _IDEDRV.sc));
                        setintr(drv);
                        break;
                    }
                    // FALLTHROUGH
                default:
                    cmdabort(drv);
                    break;
                }
            } else {
                cmdabort(drv);
            }
            break;
        case 0xe0:
            if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                setintr(drv);
            }
            // cmdabort(drv);
            break;
        case 0xe1:
            // 必ず成功するはず
            if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_DRDY) != 0) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC);
                st8(drv + _IDEDRV.error, 0);
                setintr(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0xe5:
            st8(drv + _IDEDRV.sc, 0xff);
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
            setintr(drv);
            break;
        case 0xe7:
            if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_BSY);
                setdintr2(drv, 0, 0, 20000);
            }
            st8(drv + _IDEDRV.error, 0);
            break;
        case 0xec:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD && setidentify(drv) == Common_h.SUCCESS) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
                st8(drv + _IDEDRV.error, 0);
                setintr(drv);
            } else if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
                drvreset(drv);
                cmdabort(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0xef:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
                switch (ldu8(drv + _IDEDRV.wp)) {
                    // case 0x95: // Enable Media Status Notification
                    // ideio_mediastatusnotification[drv->sxsidrv] = 1;
                    // drv->status = IDESTAT_DRDY | IDESTAT_DSC | IDESTAT_DRQ;
                    // drv->error = 0;
                    // break;
                    // case 0x31: // Disable Media Status Notification
                    // ideio_mediastatusnotification[drv->sxsidrv] = 0;
                    // drv->status = IDESTAT_DRDY | IDESTAT_DSC | IDESTAT_DRQ;
                    // drv->error = 0;
                    // break;
                default:
                    cmdabort(drv);
                }
            } else {
                switch (ldu8(drv + _IDEDRV.wp)) {
                case 0x02:
                case 0x82:
                    st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
                    st8(drv + _IDEDRV.error, 0);
                    if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                        setintr(drv);
                    }
                    break;
                case 0x03:
                    st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_DRQ);
                    st8(drv + _IDEDRV.error, 0);
                    if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                        setintr(drv);
                    }
                    break;
                default:
                    cmdabort(drv);
                }
            }
            break;
        case 0xda:
            // if (ideio_mediastatusnotification[drv->sxsidrv]) {
            // SXSIDEV sxsi;
            // drv->status = IDESTAT_DRDY | IDESTAT_ERR;
            // drv->error = 0;
            // sxsi = sxsi_getptr(drv->sxsidrv);
            // if ((sxsi == NULL) || !(sxsi->flag & SXSIFLAG_READY)) {
            // drv->error |= 0x02; // No media
            // }else if(ideio_mediachangeflag[drv->sxsidrv]){
            // drv->error |= IDEERR_MCNG;
            // ideio_mediachangeflag[drv->sxsidrv] = 0;
            // }
            // setintr(drv);
            // }
            // else {
            cmdabort(drv);
            // }
            break;
        case 0xde:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                cmdabort(drv);
            } else {
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_DRDY);
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DWF | Ideio_h.IDESTAT_DRQ | Ideio_h.IDESTAT_ERR));
                setintr(drv);
            }
            break;
        case 0xdf:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                cmdabort(drv);
            } else {
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_DRDY);
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DWF | Ideio_h.IDESTAT_DRQ | Ideio_h.IDESTAT_ERR));
                setintr(drv);
            }
            break;
        case 0xf8:
            {
                int sxsi = 0;
                sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
                st8(drv + _IDEDRV.sn, (int) (ld64(sxsi + _SXSIDEV.totals) & (long) 0xff));
                st16(drv + _IDEDRV.cy, (int) (ld64(sxsi + _SXSIDEV.totals) >> 8 & (long) 0xffff));
                st8(drv + _IDEDRV.hd, (int) ((long) (ldu8(drv + _IDEDRV.hd) & 0xf0) | ld64(sxsi + _SXSIDEV.totals) >> 24 & (long) 0xf));
                if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                    setintr(drv);
                }
            }
        case 0x24:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, 1);
                st8(drv + _IDEDRV.lba48mode, 1);
                readsec(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0x34:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, 1);
                st8(drv + _IDEDRV.lba48mode, 1);
                writeinit(drv);
            } else {
                cmdabort(drv);
            }
            break;
        case 0x42:
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
            setintr(drv);
            break;
        case 0x29:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, ldu8(drv + _IDEDRV.mulmode));
                st8(drv + _IDEDRV.lba48mode, 1);
                readsec(drv);
                break;
            }
            cmdabort(drv);
            break;
        case 0x39:
            if (ldu8(drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                st8(drv + _IDEDRV.mulcnt, 0);
                st8(drv + _IDEDRV.multhr, ldu8(drv + _IDEDRV.mulmode));
                st8(drv + _IDEDRV.lba48mode, 1);
                writesec(drv);
                break;
            }
            cmdabort(drv);
            break;
        case 0xea:
            if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_BSY);
                setdintr2(drv, 0, 0, 20000);
            }
            st8(drv + _IDEDRV.error, 0);
            break;
        case 0x27:
            {
                int sxsi = 0;
                sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
                if ((ldu8(drv + _IDEDRV.ctrl) & 0x80) != 0) {
                    // HOB bit
                    st8(drv + _IDEDRV.sn, (int) (ld64(sxsi + _SXSIDEV.totals) >> 24 & (long) 0xff));
                    st16(drv + _IDEDRV.cy, (int) (ld64(sxsi + _SXSIDEV.totals) >> 32 & (long) 0xffff));
                } else {
                    st8(drv + _IDEDRV.sn, (int) (ld64(sxsi + _SXSIDEV.totals) & (long) 0xff));
                    st16(drv + _IDEDRV.cy, (int) (ld64(sxsi + _SXSIDEV.totals) >> 8 & (long) 0xffff));
                }
                if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) == 0) {
                    setintr(drv);
                }
            }
            // cmdabort(drv);
            break;
        default:
            panic(s_0, va(dat));
            break;
        }
    }

    public static void ideio_o74c(int port, int dat) {
        int dev = 0;
        int modify = 0;
        dev = getidedev();
        if (dev == 0) {
            return;
        }
        modify = ldu8(dev + _IDEDEV.drv + _IDEDRV.ctrl) ^ dat;
        st8(dev + _IDEDEV.drv + _IDEDRV.ctrl, dat);
        st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.ctrl, dat);
        if ((modify & Ideio_h.IDECTRL_SRST) != 0) {
            if ((dat & Ideio_h.IDECTRL_SRST) != 0) {
                st8(dev + _IDEDEV.drv + _IDEDRV.status, 0);
                st8(dev + _IDEDEV.drv + _IDEDRV.error, 0);
                st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, 0);
                st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.error, 0);
            } else {
                drvreset(dev + _IDEDEV.drv);
                if (ldu8(dev + _IDEDEV.drv + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                    st8(dev + _IDEDEV.drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC);
                    st8(dev + _IDEDEV.drv + _IDEDRV.error, Ideio_h.IDEERR_AMNF);
                }
                if (ldu8(dev + _IDEDEV.drv + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
                    st8(dev + _IDEDEV.drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_ERR);
                    st8(dev + _IDEDEV.drv + _IDEDRV.error, Ideio_h.IDEERR_AMNF);
                }
                drvreset(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF);
                if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_HDD) {
                    st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC);
                    st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.error, Ideio_h.IDEERR_AMNF);
                }
                if (ldu8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.device) == Ideio_h.IDETYPE_CDROM) {
                    st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC | Ideio_h.IDESTAT_ERR);
                    st8(dev + _IDEDEV.drv + 1 * _IDEDRV.SIZEOF + _IDEDRV.error, Ideio_h.IDEERR_AMNF);
                }
            }
        }
    }

    public static void ideio_o74e(int port, int dat) {
    }

    public static int ideio_i642(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_ERR);
            return ldu8(drv + _IDEDRV.error);
        } else {
            return 0xff;
        }
    }

    public static int ideio_i644(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            int ret = ldu8(drv + _IDEDRV.sc);
            // if (drv->device == IDETYPE_CDROM && drv->cmd == 0xa0) {
            // drv->sc = 7; // ????
            // }
            return ret;
        } else {
            return 0xff;
        }
    }

    public static int ideio_i646(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            return ldu8(drv + _IDEDRV.sn);
        } else {
            return 0xff;
        }
    }

    public static int ideio_i648(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            return ldu16(drv + _IDEDRV.cy) & 0xff;
        } else {
            return 0xff;
        }
    }

    public static int ideio_i64a(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            return ldu16(drv + _IDEDRV.cy) >> 8;
        } else {
            return 0xff;
        }
    }

    public static int ideio_i64c(int port) {
        int drv = 0;
        int ret = 0;
        drv = getidedrv();
        if (drv != 0) {
            ret = ldu8(drv + _IDEDRV.dr) | ldu8(drv + _IDEDRV.hd);
            return ret;
        } else {
            return 0xff;
        }
    }

    public static int ideio_i64e(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
                Pic.pic_resetirq(Ideio_h.IDE_IRQ);
                if (ldu8(ideio + IDEIO.bios) != Ideio_h.IDETC_BIOS) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH) & ~0x01);
                }
            }
            return ldu8(drv + _IDEDRV.status);
        } else {
            return 0xff;
        }
    }

    public static int ideio_i74c(int port) {
        int drv = 0;
        drv = getidedrv();
        if (drv != 0) {
            return ldu8(drv + _IDEDRV.status);
        } else {
            return 0xff;
        }
    }

    public static int ideio_i74e(int port) {
        int dev = 0;
        int drv = 0;
        int ret = 0;
        dev = getidedev();
        drv = getidedrv();
        ret = 0xc0;
        ret = ret | (~ldu8(drv + _IDEDRV.hd) & 0x0f) << 2;
        if (ld32(dev + _IDEDEV.drivesel) == 0) {
            ret = ret | 2;
        } else {
            ret = ret | 1;
        }
        return ret;
    }

    public static int ideio_i1e8e(int port) {
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & 0x1c00) == 0x1c00) {
            return 0x81;
        }
        return 0x80;
    }

    public static void ideio_o1e8e(int port, int dat) {
        switch (dat) {
        case 0x00:
        case 0x80:
            // CPU_RAM_D000 |= 0x0000;
            break;
        case 0x81:
            st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) | 0x1c00);
            break;
        default:
            break;
        }
    }

    /**
     * ---- data
     */
    public static void ideio_w16(int port, int value) {
        int dev = 0;
        int drv = 0;
        int p = 0;
        long sec = 0;
        dev = getidedev();
        drv = getidedrv();
        if (drv != 0 && (ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_DRQ) != 0 && ldu8(drv + _IDEDRV.bufdir) == Ideio_h.IDEDIR_OUT) {
            p = drv + _IDEDRV.buf + ld32(drv + _IDEDRV.bufpos);
            st8(p, value & 0xff);
            st8(p + 1, value >> 8);
            // TRACEOUT(("ide-data send %.4x (%.4x) [%.4x:%.8x]",
            // value,
            // drv->bufpos, CPU_CS, CPU_EIP));
            st32(drv + _IDEDRV.bufpos, ld32(drv + _IDEDRV.bufpos) + 2);
            if (Integer.compareUnsigned(ld32(drv + _IDEDRV.bufpos), ld32(drv + _IDEDRV.bufsize)) >= 0) {
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
                switch (ldu8(drv + _IDEDRV.cmd)) {
                case 0x30:
                case 0x31:
                case 0x34:
                case 0xc5:
                case 0x39:
                    st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_BSY);
                    sec = getcursec(drv);
                    // TRACEOUT(("writesec->drv %d sec %x cnt %d thr %d",
                    // drv->sxsidrv, sec, drv->mulcnt, drv->multhr));
                    if (Sxsi.sxsi_write(ldu8(drv + _IDEDRV.sxsidrv), sec, drv + _IDEDRV.buf, ld32(drv + _IDEDRV.bufsize)) != 0) {
                        cmdabort(drv);
                        break;
                    }
                    incsec(drv);
                    if (ldu8(drv + _IDEDRV.lba48mode) != 0) {
                        st16(drv + _IDEDRV.lba48sc, ldu16(drv + _IDEDRV.lba48sc) - 1 & 0xffff);
                        st8(drv + _IDEDRV.sc, ldu16(drv + _IDEDRV.lba48sc) & 0xff);
                        if (ldu16(drv + _IDEDRV.lba48sc) != 0) {
                            writesec(drv);
                        } else {
                            // セクタ書き込み完了
                            if (ld32(ideio + IDEIO.wwait) != 0) {
                                setdintr2(drv, 0, 0, ld32(ideio + IDEIO.wwait));
                            } else {
                                setintr(drv);
                                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
                            }
                            st8(drv + _IDEDRV.sc, 0);
                            st8(drv + _IDEDRV.lba48mode, 0);
                        }
                    } else {
                        st8(drv + _IDEDRV.sc, ldu8(drv + _IDEDRV.sc) - 1 & 0xff);
                        if (ldu8(drv + _IDEDRV.sc) != 0) {
                            writesec(drv);
                        } else {
                            // セクタ書き込み完了
                            if (ld32(ideio + IDEIO.wwait) != 0) {
                                setdintr2(drv, 0, 0, ld32(ideio + IDEIO.wwait));
                            } else {
                                setintr(drv);
                                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
                            }
                        }
                    }
                    break;
                case 0xa0:
                    Atapicmd.atapicmd_a0(drv);
                    break;
                }
            }
        }
    }

    public static int ideio_r16(int port) {
        int drv = 0;
        int ret = 0;
        int p = 0;
        drv = getidedrv();
        if (drv == 0) {
            return 0xff;
        }
        ret = 0;
        if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_DRQ) != 0 && ldu8(drv + _IDEDRV.bufdir) == Ideio_h.IDEDIR_IN) {
            p = drv + _IDEDRV.buf + ld32(drv + _IDEDRV.bufpos);
            ret = ldu8(p) + (ldu8(p + 1) << 8);
            // TRACEOUT(("ide-data recv %.4x (%.4x) [%.4x:%.8x]",
            // ret,
            // drv->bufpos, CPU_CS, CPU_EIP));
            st32(drv + _IDEDRV.bufpos, ld32(drv + _IDEDRV.bufpos) + 2);
            if (Integer.compareUnsigned(ld32(drv + _IDEDRV.bufpos), ld32(drv + _IDEDRV.bufsize)) >= 0) {
                st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
                switch (ldu8(drv + _IDEDRV.cmd)) {
                case 0x20:
                case 0x21:
                case 0x24:
                case 0xc4:
                case 0x29:
                    incsec(drv);
                    if (ldu8(drv + _IDEDRV.lba48mode) != 0) {
                        st16(drv + _IDEDRV.lba48sc, ldu16(drv + _IDEDRV.lba48sc) - 1 & 0xffff);
                        st8(drv + _IDEDRV.sc, ldu16(drv + _IDEDRV.lba48sc) & 0xff);
                        if (ldu16(drv + _IDEDRV.lba48sc) != 0) {
                            readsec(drv);
                        } else {
                            // 読み取り終わり
                            st8(drv + _IDEDRV.lba48mode, 0);
                        }
                    } else {
                        st8(drv + _IDEDRV.sc, ldu8(drv + _IDEDRV.sc) - 1 & 0xff);
                        if (ldu8(drv + _IDEDRV.sc) != 0) {
                            readsec(drv);
                        }
                    }
                    break;
                case 0xa0:
                    if ((ldu8(drv + _IDEDRV.status) & Ideio_h.IDESTAT_BSY) != 0) {
                        break;
                    }
                    if (ldu8(drv + _IDEDRV.buftc) == Ideio_h.IDETC_ATAPIREAD) {
                        Atapicmd.atapi_dataread(drv);
                        break;
                    }
                    st8(drv + _IDEDRV.sc, Ideio_h.IDEINTR_IO | Ideio_h.IDEINTR_CD);
                    st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_CHK | Ideio_h.IDESTAT_DRQ));
                    // clear DRQ bit np21w ver0.86 rev38
                    st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | (Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC));
                    st8(drv + _IDEDRV.error, 0);
                    setintr(drv);
                    break;
                }
            }
        }
        return ret;
    }

    public static int playdevaudio(int drv, int pcm, int count) {
        final int fp = enter(16);
        int sxsi = 0;
        int r = 0;
        int ptr = 0;
        int sampl = 0;
        int sampr = 0;
        int buf_l = 0;
        int buf_r = 0;
        int buf_count = 0;
        int samplen_n = 0;
        int samplen_d = 0;
        int sampcount2_d = 0;
        int mute = 0;
        int trk = 0;
        final int tracks_p = fp + 0;
        samplen_n = ld32(Sound.soundcfg + SOUNDCFG.rate);
        samplen_d = 44100;
        // if(samplen_n > samplen_d){
        //  XXX: サンプリングレートが大きい場合のオーバーフロー対策･･･
        // samplen_n /= 100;
        // samplen_d /= 100;
        // }
        // if(g_nSoundID == SOUNDID_PC_9801_118 || g_nSoundID == SOUNDID_MATE_X_PCM ||
        // g_nSoundID == SOUNDID_PC_9801_86_WSS || g_nSoundID == SOUNDID_WAVESTAR ||
        // g_nSoundID == SOUNDID_PC_9801_118_SB16 || g_nSoundID ==
        // SOUNDID_PC_9801_86_118_SB16){ 	if(cdda_softvolumereg_L !=
        // cs4231.devvolume[0x32]){ 		cdda_softvolumereg_L = cs4231.devvolume[0x32];
        // if(cdda_softvolumereg_L & 0x80){ // CD L Mute
        // cdda_softvolume_L = 0;
        // }else{
        // cdda_softvolume_L = ((~cdda_softvolumereg_L) & 0x1f); //
        // CD L Volume
        // }
        // }
        // if(cdda_softvolumereg_R != cs4231.devvolume[0x33]){
        // cdda_softvolumereg_R = cs4231.devvolume[0x33];
        // if(cdda_softvolumereg_R & 0x80){ // CD R Mute
        // cdda_softvolume_R = 0;
        // }else{
        // cdda_softvolume_R = ((~cdda_softvolumereg_R) & 0x1f); //
        // CD R Volume
        // }
        // }
        // }else{
        cdda_softvolume_L = 0x1f;
        cdda_softvolume_R = 0x1f;
        cdda_softvolumereg_L = 0;
        cdda_softvolumereg_R = 0;
        // }
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        if (sxsi == 0 || ldu8(sxsi + _SXSIDEV.devtype) != Sxsi_h.SXSIDEV_CDROM || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
            st32(drv + _IDEDRV.daflag, 0x14);
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        while (count != 0) {
            r = Integer.compareUnsigned(count, Integer.divideUnsigned(ld32(drv + _IDEDRV.dabufrem) * samplen_n, samplen_d)) < 0 ? count : Integer.divideUnsigned(ld32(drv + _IDEDRV.dabufrem) * samplen_n, samplen_d);
            if (r != 0) {
                count -= r;
                ptr = drv + _IDEDRV.dabuf + 2352 - ld32(drv + _IDEDRV.dabufrem) * 4;
                st32(drv + _IDEDRV.dabufrem, ld32(drv + _IDEDRV.dabufrem) - Integer.divideUnsigned(r * samplen_d, samplen_n));
                if (samplen_n < samplen_d) {
                    // sampcount2_n = 0;
                    sampcount2_d = samplen_d;
                    buf_l = buf_r = buf_count = 0;
                    do {
                        sampl = ((byte) ldu8(ptr + 1) << 8) + ldu8(ptr);
                        sampr = ((byte) ldu8(ptr + 3) << 8) + ldu8(ptr + 2);
                        ptr += 4;
                        playdevaudio_sampcount2_n += samplen_n;
                        buf_l += sampl * (ldu8(Pccore.np2cfg + NP2CFG.davolume) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * cdda_softvolume_L / 255 / 31;
                        buf_r += sampr * (ldu8(Pccore.np2cfg + NP2CFG.davolume) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * cdda_softvolume_R / 255 / 31;
                        buf_count++;
                        if (playdevaudio_sampcount2_n > sampcount2_d) {
                            st32(pcm, ld32(pcm) + buf_l / buf_count);
                            st32(pcm + 4, ld32(pcm + 4) + buf_r / buf_count);
                            // pcm[0] += (SINT)((int)(sampl)*((int)np2cfg.davolume *
                            // np2cfg.vol_master / 100)/255); pcm[1] +=
                            // (SINT)((int)(sampr)*((int)np2cfg.davolume * np2cfg.vol_master /
                            // 100)/255);
                            pcm += 2 * (playdevaudio_sampcount2_n / sampcount2_d) * 4;
                            r--;
                            playdevaudio_sampcount2_n = playdevaudio_sampcount2_n % sampcount2_d;
                            buf_l = buf_r = buf_count = 0;
                        }
                    } while (r != 0);
                } else {
                    playdevaudio_sampcount2_n = samplen_n;
                    sampcount2_d = samplen_d;
                    do {
                        sampl = ((byte) ldu8(ptr + 1) << 8) + ldu8(ptr);
                        sampr = ((byte) ldu8(ptr + 3) << 8) + ldu8(ptr + 2);
                        st32(pcm, ld32(pcm) + sampl * (ldu8(Pccore.np2cfg + NP2CFG.davolume) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * cdda_softvolume_L / 255 / 31);
                        st32(pcm + 4, ld32(pcm + 4) + sampr * (ldu8(Pccore.np2cfg + NP2CFG.davolume) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * cdda_softvolume_L / 255 / 31);
                        playdevaudio_sampcount2_n -= sampcount2_d;
                        if (playdevaudio_sampcount2_n <= 0) {
                            playdevaudio_sampcount2_n += samplen_n;
                            ptr += 4;
                        }
                        pcm += 8;
                    } while (--r != 0);
                }
            }
            if (count == 0) {
                break;
            }
            if (ld32(drv + _IDEDRV.dalength) == 0) {
                st32(drv + _IDEDRV.daflag, 0x13);
                leave(fp + 16);
                return Common_h.FAILURE;
            }
            trk = Sxsicd.sxsicd_gettrk(sxsi, tracks_p);
            r = ld32(tracks_p);
            while (r != 0) {
                r--;
                if (Integer.compareUnsigned(ld32(trk + r * _CDTRK.SIZEOF + _CDTRK.pos), ld32(drv + _IDEDRV.dacurpos)) <= 0) {
                    break;
                }
            }
            if (ldu8(Pccore.np2cfg + NP2CFG.cddtskip) != 0) {
                if (ldu8(trk + r * _CDTRK.SIZEOF + _CDTRK.adr_ctl) != 0x10) {
                    if (ld32(drv + _IDEDRV.dacurpos) != 0) {
                        // オーディオトラックでない場合は強制的に次に飛ばす
                        if (r == ld32(tracks_p) - 1) {
                            st32(drv + _IDEDRV.dacurpos, ld32(trk + _CDTRK.pos));
                        } else {
                            st32(drv + _IDEDRV.dacurpos, ld32(trk + (r + 1) * _CDTRK.SIZEOF + _CDTRK.pos));
                        }
                    }
                    mute = 1;
                }
            }
            if (mute != 0) {
                Libc.memset(drv + _IDEDRV.dabuf, 0, 2352);
            } else {
                long rawpos = 0;
                rawpos = ld32(drv + _IDEDRV.dacurpos) & 0xffffffffL;
                if (rawpos >= (ld32(trk + r * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex) & 0xffffffffL)) {
                    rawpos -= ld32(trk + r * _CDTRK.SIZEOF + _CDTRK.pregap_offset_ex) & 0xffffffffL;
                } else {
                    mute = 1;
                }
                if (mute != 0) {
                    Libc.memset(drv + _IDEDRV.dabuf, 0, 2352);
                } else if (Sxsicd.sxsicd_readraw(sxsi, rawpos, drv + _IDEDRV.dabuf) != Common_h.SUCCESS) {
                    st32(drv + _IDEDRV.daflag, 0x14);
                    leave(fp + 16);
                    return Common_h.FAILURE;
                }
            }
            st32(drv + _IDEDRV.dalength, ld32(drv + _IDEDRV.dalength) - 1);
            st32(drv + _IDEDRV.dacurpos, ld32(drv + _IDEDRV.dacurpos) + 1);
            st32(drv + _IDEDRV.dabufrem, 2352 / 4);
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static void playaudio(int hdl, int pcm, int count) {
        int bit = 0;
        int drv = 0;
        bit = ldu8(ideio + IDEIO.daplaying);
        if (bit == 0) {
            return;
        }
        if ((bit & 4) != 0) {
            drv = ideio + IDEIO.dev + 1 * _IDEDEV.SIZEOF + _IDEDEV.drv;
            if (playdevaudio(drv, pcm, count) != Common_h.SUCCESS) {
                bit = bit & ~4;
            }
        }
        st8(ideio + IDEIO.daplaying, bit & 0xff);
    }

    public static void devinit(int drv, int sxsidrv) {
        int sxsi = 0;
        Libc.memset(drv, 0, _IDEDRV.SIZEOF);
        st8(drv + _IDEDRV.sxsidrv, sxsidrv);
        // drv->dr = 0xa0;
        sxsi = Sxsi.sxsi_getptr(sxsidrv);
        if (sxsi != 0 && ldu8(Pccore.np2cfg + NP2CFG.idetype + sxsidrv) == Sxsi_h.SXSIDEV_HDD && ldu8(sxsi + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD && (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
            st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC);
            st8(drv + _IDEDRV.error, Ideio_h.IDEERR_AMNF);
            st8(drv + _IDEDRV.device, Ideio_h.IDETYPE_HDD);
            st8(drv + _IDEDRV.surfaces, ldu8(sxsi + _SXSIDEV.surfaces));
            st8(drv + _IDEDRV.sectors, ldu8(sxsi + _SXSIDEV.sectors));
            st8(drv + _IDEDRV.mulmode, 128);
        } else if (sxsi != 0 && ldu8(Pccore.np2cfg + NP2CFG.idetype + sxsidrv) == Sxsi_h.SXSIDEV_CDROM && ldu8(sxsi + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_CDROM) {
            st8(drv + _IDEDRV.device, Ideio_h.IDETYPE_CDROM);
            drvreset(drv);
            st8(drv + _IDEDRV.error, 0);
            st8(drv + _IDEDRV.media, 1 << 7);
            if ((ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) | (1 << 1 | 1 << 0));
            }
            st32(drv + _IDEDRV.daflag, 0x15);
            st8(drv + _IDEDRV.damsfbcd, 0);
        } else {
            st8(drv + _IDEDRV.status, Ideio_h.IDESTAT_ERR);
            st8(drv + _IDEDRV.error, Ideio_h.IDEERR_TR0);
            st8(drv + _IDEDRV.device, Ideio_h.IDETYPE_NONE);
        }
    }

    public static void ideio_initialize() {
        Atapicmd.atapi_initialize();
    }

    public static void ideio_deinitialize() {
        Atapicmd.atapi_deinitialize();
    }

    public static void ideio_basereset() {
        int i = 0;
        int drv = 0;
        for (i = 0; i < 4; i = i + 1 & 0xff) {
            drv = ideio + IDEIO.dev + (i >> 1) * _IDEDEV.SIZEOF + _IDEDEV.drv + (i & 1) * _IDEDRV.SIZEOF;
            devinit(drv, i);
        }
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            int compmode = Sxsi.sxsi_getdevtype(0) != Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(1) != Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(2) == Sxsi_h.SXSIDEV_CDROM && Sxsi.sxsi_getdevtype(3) != Sxsi_h.SXSIDEV_CDROM ? 1 : 0;
            // 旧機種互換モード？
            // WORKAROUND for WinNT4.0
            if (compmode != 0) {
                st8(Cpumem.mem + 0x05ba, (Sxsi.sxsi_getdevtype(3) == Sxsi_h.SXSIDEV_HDD ? 0x8 : 0x0) | (Sxsi.sxsi_getdevtype(2) == Sxsi_h.SXSIDEV_HDD ? 0x4 : 0x0) | (Sxsi.sxsi_getdevtype(1) == Sxsi_h.SXSIDEV_HDD ? 0x2 : 0x0) | (Sxsi.sxsi_getdevtype(0) == Sxsi_h.SXSIDEV_HDD ? 0x1 : 0x0));
            } else {
                st8(Cpumem.mem + 0x05ba, (Sxsi.sxsi_getdevtype(3) != Sxsi_h.SXSIDEV_NC ? 0x8 : 0x0) | (Sxsi.sxsi_getdevtype(2) != Sxsi_h.SXSIDEV_NC ? 0x4 : 0x0) | (Sxsi.sxsi_getdevtype(1) != Sxsi_h.SXSIDEV_NC ? 0x2 : 0x0) | (Sxsi.sxsi_getdevtype(0) != Sxsi_h.SXSIDEV_NC ? 0x1 : 0x0));
            }
        }
    }

    public static void ideio_reset(int pConfig) {
        final int fp = enter(4112);
        int i = 0;
        final int path = fp + 0;
        int fh = 0;
        final int tmpbiosname = fp + 4096;
        int useidebios = 0;
        int biosaddr = 0;
        Libc.memset(ideio, 0, IDEIO.SIZEOF);
        ideio_basereset();
        st32(ideio + IDEIO.rwait, ld32(Pccore.np2cfg + NP2CFG.iderwait));
        st32(ideio + IDEIO.wwait, ld32(Pccore.np2cfg + NP2CFG.idewwait));
        st8(ideio + IDEIO.bios, Ideio_h.IDETC_NOBIOS);
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            if (ldu8(pConfig + NP2CFG.idebaddr) != 0) {
                biosaddr = ldu8(pConfig + NP2CFG.idebaddr) << 12;
                useidebios = ldu8(Pccore.np2cfg + NP2CFG.idebios) != 0 && ldu8(Pccore.np2cfg + NP2CFG.usebios) != 0 ? 1 : 0;
                if (useidebios != 0 && ldu8(Pccore.np2cfg + NP2CFG.autoidebios) != 0) {
                    int sxsi = 0;
                    for (i = 0; i < 4; i = i + 1 & 0xff) {
                        sxsi = Sxsi.sxsi_getptr(i);
                        if (sxsi != 0 && ldu8(Pccore.np2cfg + NP2CFG.idetype + i) == Sxsi_h.SXSIDEV_HDD && ldu8(sxsi + _SXSIDEV.devtype) == Sxsi_h.SXSIDEV_HDD && (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) != 0) {
                            if (ldu8(sxsi + _SXSIDEV.surfaces) != 8 || ldu8(sxsi + _SXSIDEV.sectors) != 17) {
                                useidebios = 0;
                            }
                        }
                    }
                }
                if (useidebios != 0) {
                    Libc.sprintf(tmpbiosname, s_1, va(s_2));
                    Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
                    fh = Dosio.file_open_rb(path);
                    if (fh == 0) {
                        Libc.sprintf(tmpbiosname, s_1, va(s_3));
                        Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
                        fh = Dosio.file_open_rb(path);
                    }
                    if (fh == 0) {
                        Libc.sprintf(tmpbiosname, s_1, va(s_4));
                        Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
                        fh = Dosio.file_open_rb(path);
                    }
                    if (fh == 0) {
                        Libc.sprintf(tmpbiosname, s_1, va(s_5));
                        Pccore.getbiospath(path, tmpbiosname, 4096 / 1);
                        fh = Dosio.file_open_rb(path);
                    }
                } else {
                    fh = 0;
                }
                if (fh != 0) {
                    // IDE BIOS
                    if (Dosio.file_read(fh, Cpumem.mem + biosaddr, 0x2000) == 0x2000) {
                        st8(ideio + IDEIO.bios, Ideio_h.IDETC_BIOS);
                        Libc.sprintf(ideio + IDEIO.biosname, s_1, va(tmpbiosname));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & ~(0x3 << 8));
                    } else {
                        Libc.memcpy(Cpumem.mem + biosaddr, Idebios_res.idebios, 162);
                    }
                    Dosio.file_close(fh);
                } else {
                    Libc.memcpy(Cpumem.mem + biosaddr, Idebios_res.idebios, 162);
                }
            }
        }
        leave(fp + 4112);
    }

    public static void ideio_bindCDDA() {
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            Sound.sound_streamregist(0, fp_playaudio);
        }
    }

    public static void ideio_bind() {
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            ideio_bindCDDA();
            Iocore.iocore_attachout(0x0430, fp_ideio_o430);
            Iocore.iocore_attachout(0x0432, fp_ideio_o430);
            Iocore.iocore_attachinp(0x0430, fp_ideio_i430);
            Iocore.iocore_attachinp(0x0432, fp_ideio_i430);
            Iocore.iocore_attachout(0x0642, fp_ideio_o642);
            Iocore.iocore_attachout(0x0644, fp_ideio_o644);
            Iocore.iocore_attachout(0x0646, fp_ideio_o646);
            Iocore.iocore_attachout(0x0648, fp_ideio_o648);
            Iocore.iocore_attachout(0x064a, fp_ideio_o64a);
            Iocore.iocore_attachout(0x064c, fp_ideio_o64c);
            Iocore.iocore_attachout(0x064e, fp_ideio_o64e);
            Iocore.iocore_attachinp(0x0642, fp_ideio_i642);
            Iocore.iocore_attachinp(0x0644, fp_ideio_i644);
            Iocore.iocore_attachinp(0x0646, fp_ideio_i646);
            Iocore.iocore_attachinp(0x0648, fp_ideio_i648);
            Iocore.iocore_attachinp(0x064a, fp_ideio_i64a);
            Iocore.iocore_attachinp(0x064c, fp_ideio_i64c);
            Iocore.iocore_attachinp(0x064e, fp_ideio_i64e);
            Iocore.iocore_attachout(0x074c, fp_ideio_o74c);
            Iocore.iocore_attachout(0x074e, fp_ideio_o74e);
            Iocore.iocore_attachinp(0x074c, fp_ideio_i74c);
            Iocore.iocore_attachinp(0x074e, fp_ideio_i74e);
            Iocore.iocore_attachout(0x1e8e, fp_ideio_o1e8e);
            // 一部IDE
            // BIOSはこれがないと起動時にフリーズしたりシリンダ数が0になる
            Iocore.iocore_attachinp(0x1e8e, fp_ideio_i1e8e);
            // 一部IDE
            // BIOSはこれがないと起動時にフリーズしたりシリンダ数が0になる
            Iocore.iocore_attachout(0x0433, fp_ideio_o433);
            Iocore.iocore_attachinp(0x0433, fp_ideio_i433);
            Iocore.iocore_attachout(0x0435, fp_ideio_o435);
            Iocore.iocore_attachinp(0x0435, fp_ideio_i435);
        }
    }

    public static void ideio_notify(int sxsidrv, int action) {
        int sxsi = 0;
        int drv = 0;
        int i = 0;
        L1: {
            sxsi = Sxsi.sxsi_getptr(sxsidrv);
            if (sxsi == 0 || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0 || ldu8(sxsi + _SXSIDEV.devtype) != Sxsi_h.SXSIDEV_CDROM) {
                return;
            }
            for (i = 0; i < 4; i = i + 1 & 0xff) {
                drv = ideio + IDEIO.dev + (i >> 1) * _IDEDEV.SIZEOF + _IDEDEV.drv + (i & 1) * _IDEDRV.SIZEOF;
                if (drv != 0 && ldu8(drv + _IDEDRV.sxsidrv) == sxsidrv) {
                    break L1;
                }
            }
            return;
        }
        switch (action) {
        case 1:
            st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) | (1 << 1 | 1 << 0));
            if ((ldu8(sxsi + _SXSIDEV.mediatype) & Sxsicd_h.SXSIMEDIA_DATA) != 0) {
                st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) | 1 << 2);
            }
            if ((ldu8(sxsi + _SXSIDEV.mediatype) & Sxsicd_h.SXSIMEDIA_AUDIO) != 0) {
                st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) | 1 << 3);
            }
            break;
        case 0:
            st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) & ~(1 << 0 | (1 << 2 | 1 << 3)));
            break;
        }
    }

    public static void ideio_mediachange(int sxsidrv) {
    }
}
