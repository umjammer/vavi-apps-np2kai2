// ported from np2kai: sound/mamebsd/np2compatible.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.struct.opl3bsd;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2compatible.cpp
 */
@SuppressWarnings("unused")
public final class Np2compatible {

    private Np2compatible() {}

    public static final int vt_ymfm_interface = alloc(36, 4);
    public static final int vt_chip_wrapper_ymf262 = alloc(36, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(vt_ymfm_interface, Ymfm_h.fp_ymfm_interface_dymfm_interface, Ymfm_h.fp_ymfm_interface_ymfm_sync_mode_write, Ymfm_h.fp_ymfm_interface_ymfm_sync_check_interrupts, Ymfm_h.fp_ymfm_interface_ymfm_set_timer, Ymfm_h.fp_ymfm_interface_ymfm_set_busy_end, Ymfm_h.fp_ymfm_interface_ymfm_is_busy, Ymfm_h.fp_ymfm_interface_ymfm_update_irq, Ymfm_h.fp_ymfm_interface_ymfm_external_read, Ymfm_h.fp_ymfm_interface_ymfm_external_write);
        init32(vt_chip_wrapper_ymf262, Np2ymfm_h.fp_chip_wrapper_ymf262_dchip_wrapper, Ymfm_h.fp_ymfm_interface_ymfm_sync_mode_write, Ymfm_h.fp_ymfm_interface_ymfm_sync_check_interrupts, Ymfm_h.fp_ymfm_interface_ymfm_set_timer, Ymfm_h.fp_ymfm_interface_ymfm_set_busy_end, Ymfm_h.fp_ymfm_interface_ymfm_is_busy, Ymfm_h.fp_ymfm_interface_ymfm_update_irq, Ymfm_h.fp_ymfm_interface_ymfm_external_read, Ymfm_h.fp_ymfm_interface_ymfm_external_write);
    }

    public static int YMF262FlagLoad_NP2REV97(int chipbsd, int srcbuf, int size) {
        final int fp = enter(16);
        final int NP2REV97OPL_SAVESIZE_p = fp + 0;
        int NP2REV97OPL_CHSIZE = 0;
        int NP2REV97OPL_SLOTSIZE = 0;
        int NP2REV97OPL_OFS_ADDRESS = 0;
        int NP2REV97OPL_OFS_NTS = 0;
        int NP2REV97OPL_OFS_4OPMODE = 0;
        int NP2REV97OPL_OFS_EXREG = 0;
        int NP2REV97OPL_OFS_DAM = 0;
        int NP2REV97OPL_OFS_DVB = 0;
        int NP2REV97OPL_OFS_RHY = 0;
        int NP2REV97OPL_OFS_SR7 = 0;
        int NP2REV97OPL_OFS_MULT = 0;
        int NP2REV97OPL_OFS_KSR = 0;
        int NP2REV97OPL_OFS_EGT = 0;
        int NP2REV97OPL_OFS_VIB = 0;
        int NP2REV97OPL_OFS_AM = 0;
        int NP2REV97OPL_OFS_KSL = 0;
        int NP2REV97OPL_OFS_TL = 0;
        int NP2REV97OPL_OFS_AR = 0;
        int NP2REV97OPL_OFS_DR = 0;
        int NP2REV97OPL_OFS_SL = 0;
        int NP2REV97OPL_OFS_RR = 0;
        int NP2REV97OPL_OFS_WS = 0;
        if (size == 14344) {
            st32(NP2REV97OPL_SAVESIZE_p, 14344);
            NP2REV97OPL_CHSIZE = 528;
            NP2REV97OPL_SLOTSIZE = 136;
            NP2REV97OPL_OFS_ADDRESS = 14024;
            NP2REV97OPL_OFS_NTS = 14030;
            NP2REV97OPL_OFS_4OPMODE = 285;
            NP2REV97OPL_OFS_EXREG = 14008;
            NP2REV97OPL_OFS_DAM = 13976;
            NP2REV97OPL_OFS_DVB = 13977;
            NP2REV97OPL_OFS_RHY = 14009;
            NP2REV97OPL_OFS_SR7 = 9792;
            NP2REV97OPL_OFS_MULT = 15;
            NP2REV97OPL_OFS_KSR = 12;
            NP2REV97OPL_OFS_EGT = 49;
            NP2REV97OPL_OFS_VIB = 100;
            NP2REV97OPL_OFS_AM = 96;
            NP2REV97OPL_OFS_KSL = 13;
            NP2REV97OPL_OFS_TL = 52;
            NP2REV97OPL_OFS_AR = 0;
            NP2REV97OPL_OFS_DR = 4;
            NP2REV97OPL_OFS_SL = 64;
            NP2REV97OPL_OFS_RR = 8;
            NP2REV97OPL_OFS_WS = 101;
        } else if (size == 14032) {
            st32(NP2REV97OPL_SAVESIZE_p, 14032);
            NP2REV97OPL_CHSIZE = 512;
            NP2REV97OPL_SLOTSIZE = 128;
            NP2REV97OPL_OFS_ADDRESS = 13736;
            NP2REV97OPL_OFS_NTS = 13742;
            NP2REV97OPL_OFS_4OPMODE = 269;
            NP2REV97OPL_OFS_EXREG = 13720;
            NP2REV97OPL_OFS_DAM = 13688;
            NP2REV97OPL_OFS_DVB = 13689;
            NP2REV97OPL_OFS_RHY = 13721;
            NP2REV97OPL_OFS_SR7 = 9504;
            NP2REV97OPL_OFS_MULT = 15;
            NP2REV97OPL_OFS_KSR = 12;
            NP2REV97OPL_OFS_EGT = 41;
            NP2REV97OPL_OFS_VIB = 92;
            NP2REV97OPL_OFS_AM = 88;
            NP2REV97OPL_OFS_KSL = 13;
            NP2REV97OPL_OFS_TL = 44;
            NP2REV97OPL_OFS_AR = 0;
            NP2REV97OPL_OFS_DR = 4;
            NP2REV97OPL_OFS_SL = 56;
            NP2REV97OPL_OFS_RR = 8;
            NP2REV97OPL_OFS_WS = 93;
        } else {
            leave(fp + 16);
            return 0;
        }
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        // レジスタへセットしていく
        // Expansion Register Set　先にこれを設定しておかないとhiのセットが出来ないので先に設定
        Ymfm_opl.ymf262_write_address_hi(chipcore, 0x5);
        Ymfm_opl.ymf262_write_data(chipcore, ldu8(srcbuf + NP2REV97OPL_OFS_EXREG) != 0 ? 0x01 : 0);
        // 4-Operator Mode Set
        Ymfm_opl.ymf262_write_address_hi(chipcore, 0x4);
        Ymfm_opl.ymf262_write_data(chipcore, (ldu8(srcbuf + NP2REV97OPL_CHSIZE * 0 + NP2REV97OPL_OFS_4OPMODE) != 0 ? 0x01 : 0) | (ldu8(srcbuf + NP2REV97OPL_CHSIZE * 1 + NP2REV97OPL_OFS_4OPMODE) != 0 ? 0x02 : 0) | (ldu8(srcbuf + NP2REV97OPL_CHSIZE * 2 + NP2REV97OPL_OFS_4OPMODE) != 0 ? 0x04 : 0) | (ldu8(srcbuf + NP2REV97OPL_CHSIZE * 9 + NP2REV97OPL_OFS_4OPMODE) != 0 ? 0x08 : 0) | (ldu8(srcbuf + NP2REV97OPL_CHSIZE * 10 + NP2REV97OPL_OFS_4OPMODE) != 0 ? 0x10 : 0) | (ldu8(srcbuf + NP2REV97OPL_CHSIZE * 11 + NP2REV97OPL_OFS_4OPMODE) != 0 ? 0x20 : 0));
        // Keyboard Split Selection Set
        Ymfm_opl.ymf262_write_address(chipcore, 0x8);
        Ymfm_opl.ymf262_write_data(chipcore, ldu8(srcbuf + NP2REV97OPL_OFS_NTS));
        // Rhythm Instrument Sel Set
        Ymfm_opl.ymf262_write_address(chipcore, 0xbd);
        Ymfm_opl.ymf262_write_data(chipcore, (ldu8(srcbuf + NP2REV97OPL_OFS_DAM) | ldu8(srcbuf + NP2REV97OPL_OFS_DVB) << 3 | ldu8(srcbuf + NP2REV97OPL_OFS_RHY)) & 0xff);
        // Slot Register 7 Set
        for (int i = 0; i < 9; i++) {
            Ymfm_opl.ymf262_write_address(chipcore, 0xC0 + i & 0xff);
            Ymfm_opl.ymf262_write_data(chipcore, ld32(srcbuf + NP2REV97OPL_OFS_SR7 + 4 * i) & 0xff);
            Ymfm_opl.ymf262_write_address_hi(chipcore, 0xC0 + i & 0xff);
            Ymfm_opl.ymf262_write_data(chipcore, ld32(srcbuf + NP2REV97OPL_OFS_SR7 + 4 * (9 + i)) & 0xff);
        }
        // Slot Register 1 Set
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                int regidx = i * 8 + j;
                int ch = 3 * i + j % 3;
                int slot = j / 3;
                for (int h = 0; h < 2; h++) {
                    if (h == 0) {
                        Ymfm_opl.ymf262_write_address(chipcore, 0x20 + regidx & 0xff);
                    } else {
                        Ymfm_opl.ymf262_write_address_hi(chipcore, 0x20 + regidx & 0xff);
                    }
                    int mult = ldu8(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_MULT);
                    int ksr = ldu8(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_KSR);
                    int egt = ldu8(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_EGT);
                    int vib = ldu8(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_VIB);
                    int am = ld32(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_AM);
                    Ymfm_opl.ymf262_write_data(chipcore, mult / 2 | (ksr != 0 ? 0 : 0x10) | egt | vib | (am != 0 ? 0x80 : 0));
                }
            }
        }
        // Slot Register 2 Set
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                int regidx = i * 8 + j;
                int ch = 3 * i + j % 3;
                int slot = j / 3;
                for (int h = 0; h < 2; h++) {
                    if (h == 0) {
                        Ymfm_opl.ymf262_write_address(chipcore, 0x40 + regidx & 0xff);
                    } else {
                        Ymfm_opl.ymf262_write_address_hi(chipcore, 0x40 + regidx & 0xff);
                    }
                    int ksl = ldu8(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_KSL);
                    int tl = ld32(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_TL);
                    Ymfm_opl.ymf262_write_data(chipcore, ((ksl != 31 ? ksl << 6 : 0) | tl >>> 2) & 0xff);
                }
            }
        }
        // Slot Register 3 Set
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                int regidx = i * 8 + j;
                int ch = 3 * i + j % 3;
                int slot = j / 3;
                for (int h = 0; h < 2; h++) {
                    if (h == 0) {
                        Ymfm_opl.ymf262_write_address(chipcore, 0x60 + regidx & 0xff);
                    } else {
                        Ymfm_opl.ymf262_write_address_hi(chipcore, 0x60 + regidx & 0xff);
                    }
                    int ar = ld32(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_AR);
                    int dr = ld32(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_DR);
                    Ymfm_opl.ymf262_write_data(chipcore, (ar != 0 ? ar - 16 << 2 & 0xf0 : 0) | (dr != 0 ? dr - 16 >>> 2 & 0x0f : 0));
                }
            }
        }
        // Slot Register 4 Set
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                int regidx = i * 8 + j;
                int ch = 3 * i + j % 3;
                int slot = j / 3;
                for (int h = 0; h < 2; h++) {
                    if (h == 0) {
                        Ymfm_opl.ymf262_write_address(chipcore, 0x80 + regidx & 0xff);
                    } else {
                        Ymfm_opl.ymf262_write_address_hi(chipcore, 0x80 + regidx & 0xff);
                    }
                    int sl = ld32(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_SL);
                    int rr = ld32(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_RR);
                    Ymfm_opl.ymf262_write_data(chipcore, (sl != 0 ? Integer.divideUnsigned(sl, 16) << 4 & 0xf0 : 0) | (rr != 0 ? rr - 16 >>> 2 & 0x0f : 0));
                }
            }
        }
        // Slot Register 8 Set
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                int regidx = i * 8 + j;
                int ch = 3 * i + j % 3;
                int slot = j / 3;
                for (int h = 0; h < 2; h++) {
                    if (h == 0) {
                        Ymfm_opl.ymf262_write_address(chipcore, 0xE0 + regidx & 0xff);
                    } else {
                        Ymfm_opl.ymf262_write_address_hi(chipcore, 0xE0 + regidx & 0xff);
                    }
                    int ws = ldu8(srcbuf + NP2REV97OPL_CHSIZE * (9 * h + ch) + NP2REV97OPL_SLOTSIZE * slot + NP2REV97OPL_OFS_WS);
                    Ymfm_opl.ymf262_write_data(chipcore, ws);
                }
            }
        }
        // Address Register Set
        int addr = ld32(srcbuf + NP2REV97OPL_OFS_ADDRESS);
        if ((addr & 0x100) != 0) {
            Ymfm_opl.ymf262_write_address_hi(chipcore, addr & 0xff);
        } else {
            Ymfm_opl.ymf262_write_address(chipcore, addr & 0xff);
        }
        leave(fp + 16);
        return size;
    }
}
