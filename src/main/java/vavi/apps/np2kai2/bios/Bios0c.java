// ported from np2kai: bios/bios0c.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Iocore;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios0c.c
 */
@SuppressWarnings("unused")
public final class Bios0c {

    private Bios0c() {}

    public static void bios0x0c() {
        int doff = 0;
        int dseg = 0;
        int flag = 0;
        int data = 0;
        int status = 0;
        int pos = 0;
        int cnt = 0;
        doff = ldu16(Cpumem.mem + Biosmem_h.MEMW_RS_CH0_OFST);
        dseg = ldu16(Cpumem.mem + Biosmem_h.MEMW_RS_CH0_SEG);
        flag = Cpumem.memr_read8(dseg, doff + Rsbios_h.R_FLAG);
        data = Iocore.iocore_inp8(0x30);
        // データ引き取り
        status = Iocore.iocore_inp8(0x32) & 0xfc;
        // ステータス
        status = status | Iocore.iocore_inp8(0x33) & 3;
        if ((flag & Rsbios_h.RFLAG_BFULL) == 0) {
            // SI/SO変換
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_RS_S_FLAG) & 0x80) != 0) {
                if (data >= 0x20) {
                    if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_RS_S_FLAG) & 0x10) != 0) {
                        data = data | 0x80;
                    } else {
                        data = data & 0x7f;
                    }
                } else if (data == Rsbios_h.RSCODE_SO) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_RS_S_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_RS_S_FLAG) | 0x10);
                    Iocore.iocore_out8(0x00, 0x20);
                    return;
                } else if (data == Rsbios_h.RSCODE_SI) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_RS_S_FLAG, ldu8(Cpumem.mem + Biosmem_h.MEMB_RS_S_FLAG) & ~0x10);
                    Iocore.iocore_out8(0x00, 0x20);
                    return;
                }
            }
            // DELコードの扱い
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_RS_D_FLAG) & 0x01) != 0) {
                // CH0 -> bit0
                if ((data & 0x7f) == 0x7f && (ldu8(Cpumem.mem + Biosmem_h.MEMB_MSW3) & 0x80) != 0) {
                    data = 0;
                }
            }
            // データ投棄
            pos = Cpumem.memr_read16(dseg, doff + Rsbios_h.R_PUTP);
            Cpumem.memr_write16(dseg, pos, data << 8 | status);
            // 次のポインタをストア
            pos = pos + 2 & 0xffff;
            if (pos >= Cpumem.memr_read16(dseg, doff + Rsbios_h.R_TAILP)) {
                pos = Cpumem.memr_read16(dseg, doff + Rsbios_h.R_HEADP);
            }
            Cpumem.memr_write16(dseg, doff + Rsbios_h.R_PUTP, pos);
            // カウンタのインクリメント
            cnt = Cpumem.memr_read16(dseg, doff + Rsbios_h.R_CNT) + 1 & 0xffff;
            Cpumem.memr_write16(dseg, doff + Rsbios_h.R_CNT, cnt);
            // オーバーフローを見張る
            if (pos == Cpumem.memr_read16(dseg, doff + Rsbios_h.R_GETP)) {
                flag = flag | Rsbios_h.RFLAG_BFULL;
            }
            // XOFFを送信？
            if ((flag & (Rsbios_h.RFLAG_XON | Rsbios_h.RFLAG_XOFF)) == Rsbios_h.RFLAG_XON && cnt >= Cpumem.memr_read16(dseg, doff + Rsbios_h.R_XON)) {
                Iocore.iocore_out8(0x30, Rsbios_h.RSCODE_XOFF);
                flag = flag | Rsbios_h.RFLAG_XOFF;
            }
        } else {
            Cpumem.memr_write8(dseg, doff + Rsbios_h.R_CMD, Cpumem.memr_read8(dseg, doff + Rsbios_h.R_CMD) | Rsbios_h.RFLAG_BOVF);
        }
        Cpumem.memr_write8(dseg, doff + Rsbios_h.R_INT, Cpumem.memr_read8(dseg, doff + Rsbios_h.R_INT) | Rsbios_h.RINT_INT);
        Cpumem.memr_write8(dseg, doff + Rsbios_h.R_FLAG, flag);
        Iocore.iocore_out8(0x00, 0x20);
    }
}
