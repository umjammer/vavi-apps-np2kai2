// ported from np2kai: network/lgy98.c

package vavi.apps.np2kai2.network;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.LGY98;
import vavi.apps.np2kai2.struct.LGY98CFG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2NET;
import vavi.apps.np2kai2.struct.VLANClientState;
import vavi.apps.np2kai2.struct.VLANState;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * lgy98.c
 */
@SuppressWarnings("unused")
public final class Lgy98 {

    private Lgy98() {}

    public static final int lgy98 = alloc(LGY98.SIZEOF, 4);
    public static final int lgy98cfg = alloc(LGY98CFG.SIZEOF, 4);
    public static int lgy98vc = 0;
    /**
     * XXX: 実機から拾った謎のシーケンス
     */
    public static final int lgy98seq_base = alloc(8, 4);
    public static int lgy98seq_mbase = 0;
    public static final int lgy98seq_mbuf = alloc(64, 4);
    public static final int lgy98seq_list = alloc(448, 4);
    /**
     * IRQ -> 7出現INDEX
     * 7出現位置メモ
     * 17 -> INT0(IRQ3)
     * 16 -> INT1(IRQ5)
     * 15 -> INT2(IRQ6) 指定不可
     * 14 -> INT3(IRQ9) 指定不可
     * 13 -> INT4(IRQ10,11) 指定不可
     * 12 -> INT5(IRQ12)
     * 11 -> INT6(IRQ13) 指定不可
     * IRQ   0   1   2   3   4   5   6   7   8   9  10  11  12  13  14  15
     */
    public static final int lgy98_IRQ2IDX = alloc(16, 4);
    public static final int lgy98seq_retseq = alloc(17, 4);
    public static final int lgy98seq_retlist = alloc(1088, 4);
    public static int lgy98seq_retidx = -1;
    public static int lgy98seq_retpos = 0;
    public static final int np2net_vlan = alloc(VLANState.SIZEOF, 4);
    public static int ne2000_update_irq_irqflag = 0;
    public static int ne2000_update_irq_irqtime = 0;
    public static final int ne2000_receive_broadcast_macaddr = alloc(6, 4);
    public static final int lgy98_ob300_16_codebuf = alloc(128, 4);
    public static int lgy98_ob300_16_codebufpos = 0;

    public static final int fp_lgy98_bind = fn((Fn.V_) Lgy98::lgy98_bind);
    public static final int fp_lgy98_ib000 = fn((Fn.I_I) Lgy98::lgy98_ib000);
    public static final int fp_lgy98_ib018 = fn((Fn.I_I) Lgy98::lgy98_ib018);
    public static final int fp_lgy98_ib200_8 = fn((Fn.I_I) Lgy98::lgy98_ib200_8);
    public static final int fp_lgy98_ib300_16 = fn((Fn.I_I) Lgy98::lgy98_ib300_16);
    public static final int fp_lgy98_ob000 = fn((Fn.V_II) Lgy98::lgy98_ob000);
    public static final int fp_lgy98_ob018 = fn((Fn.V_II) Lgy98::lgy98_ob018);
    public static final int fp_lgy98_ob200_8 = fn((Fn.V_II) Lgy98::lgy98_ob200_8);
    public static final int fp_lgy98_ob300_16 = fn((Fn.V_II) Lgy98::lgy98_ob300_16);
    public static final int fp_lgy98_recieve_packet = fn((Fn.V_II) Lgy98::lgy98_recieve_packet);
    public static final int fp_lgy98_reset = fn((Fn.V_I) Lgy98::lgy98_reset);
    public static final int fp_ne2000_can_receive = fn((Fn.I_I) Lgy98::ne2000_can_receive);
    public static final int fp_ne2000_receive = fn((Fn.V_III) Lgy98::ne2000_receive);
    public static final int fp_np2net_lgy98_default_recieve_packet = fn((Fn.V_II) Lgy98::np2net_lgy98_default_recieve_packet);
    public static final int fp_pc98_ne2000_cleanup = fn((Fn.V_I) Lgy98::pc98_ne2000_cleanup);

    static final int s_0 = cstr("ne2k_isa");
    static final int s_1 = cstr("ne2k_isa.1");

    /** initial values of the static data */
    public static void init_() {
        init8(lgy98seq_base, 0xA, 0x4, 0xC, 0x6, 0xE, 0x6, 0xE, 0x4);
        init8(lgy98seq_list, 0, 0, 0, 0, 0, 0, 1);
        init8(lgy98seq_list + 7, 0, 0, 0, 0, 0, 1, 3);
        init8(lgy98seq_list + 14, 0, 0, 0, 0, 1, 2, 1);
        init8(lgy98seq_list + 21, 0, 0, 0, 0, 1, 3, 3);
        init8(lgy98seq_list + 28, 0, 0, 0, 1, 2, 0, 1);
        init8(lgy98seq_list + 35, 0, 0, 0, 1, 2, 1, 3);
        init8(lgy98seq_list + 42, 0, 0, 0, 1, 3, 2, 1);
        init8(lgy98seq_list + 49, 0, 0, 0, 1, 3, 3, 3);
        init8(lgy98seq_list + 56, 0, 0, 1, 2, 0, 0, 1);
        init8(lgy98seq_list + 63, 0, 0, 1, 2, 0, 1, 3);
        init8(lgy98seq_list + 70, 0, 0, 1, 2, 1, 2, 1);
        init8(lgy98seq_list + 77, 0, 0, 1, 2, 1, 3, 3);
        init8(lgy98seq_list + 84, 0, 0, 1, 3, 2, 0, 1);
        init8(lgy98seq_list + 91, 0, 0, 1, 3, 2, 1, 3);
        init8(lgy98seq_list + 98, 0, 0, 1, 3, 3, 2, 1);
        init8(lgy98seq_list + 105, 0, 0, 1, 3, 3, 3, 3);
        init8(lgy98seq_list + 112, 0, 1, 2, 0, 0, 0, 1);
        init8(lgy98seq_list + 119, 0, 1, 2, 0, 0, 1, 3);
        init8(lgy98seq_list + 126, 0, 1, 2, 0, 1, 2, 1);
        init8(lgy98seq_list + 133, 0, 1, 2, 0, 1, 3, 3);
        init8(lgy98seq_list + 140, 0, 1, 2, 1, 2, 0, 1);
        init8(lgy98seq_list + 147, 0, 1, 2, 1, 2, 1, 3);
        init8(lgy98seq_list + 154, 0, 1, 2, 1, 3, 2, 1);
        init8(lgy98seq_list + 161, 0, 1, 2, 1, 3, 3, 3);
        init8(lgy98seq_list + 168, 0, 1, 3, 2, 0, 0, 1);
        init8(lgy98seq_list + 175, 0, 1, 3, 2, 0, 1, 3);
        init8(lgy98seq_list + 182, 0, 1, 3, 2, 1, 2, 1);
        init8(lgy98seq_list + 189, 0, 1, 3, 2, 1, 3, 3);
        init8(lgy98seq_list + 196, 0, 1, 3, 3, 2, 0, 1);
        init8(lgy98seq_list + 203, 0, 1, 3, 3, 2, 1, 3);
        init8(lgy98seq_list + 210, 0, 1, 3, 3, 3, 2, 1);
        init8(lgy98seq_list + 217, 0, 1, 3, 3, 3, 3, 3);
        init8(lgy98seq_list + 224, 1, 2, 0, 0, 0, 0, 1);
        init8(lgy98seq_list + 231, 1, 2, 0, 0, 0, 1, 3);
        init8(lgy98seq_list + 238, 1, 2, 0, 0, 1, 2, 1);
        init8(lgy98seq_list + 245, 1, 2, 0, 0, 1, 3, 3);
        init8(lgy98seq_list + 252, 1, 2, 0, 1, 2, 0, 1);
        init8(lgy98seq_list + 259, 1, 2, 0, 1, 2, 1, 3);
        init8(lgy98seq_list + 266, 1, 2, 0, 1, 3, 2, 1);
        init8(lgy98seq_list + 273, 1, 2, 0, 1, 3, 3, 3);
        init8(lgy98seq_list + 280, 1, 2, 1, 2, 0, 0, 1);
        init8(lgy98seq_list + 287, 1, 2, 1, 2, 0, 1, 3);
        init8(lgy98seq_list + 294, 1, 2, 1, 2, 1, 2, 1);
        init8(lgy98seq_list + 301, 1, 2, 1, 2, 1, 3, 3);
        init8(lgy98seq_list + 308, 1, 2, 1, 3, 2, 0, 1);
        init8(lgy98seq_list + 315, 1, 2, 1, 3, 2, 1, 3);
        init8(lgy98seq_list + 322, 1, 2, 1, 3, 3, 2, 1);
        init8(lgy98seq_list + 329, 1, 2, 1, 3, 3, 3, 3);
        init8(lgy98seq_list + 336, 1, 3, 2, 0, 0, 0, 1);
        init8(lgy98seq_list + 343, 1, 3, 2, 0, 0, 1, 3);
        init8(lgy98seq_list + 350, 1, 3, 2, 0, 1, 2, 1);
        init8(lgy98seq_list + 357, 1, 3, 2, 0, 1, 3, 3);
        init8(lgy98seq_list + 364, 1, 3, 2, 1, 2, 0, 1);
        init8(lgy98seq_list + 371, 1, 3, 2, 1, 2, 1, 3);
        init8(lgy98seq_list + 378, 1, 3, 2, 1, 3, 2, 1);
        init8(lgy98seq_list + 385, 1, 3, 2, 1, 3, 3, 3);
        init8(lgy98seq_list + 392, 1, 3, 3, 2, 0, 0, 1);
        init8(lgy98seq_list + 399, 1, 3, 3, 2, 0, 1, 3);
        init8(lgy98seq_list + 406, 1, 3, 3, 2, 1, 2, 1);
        init8(lgy98seq_list + 413, 1, 3, 3, 2, 1, 3, 3);
        init8(lgy98seq_list + 420, 1, 3, 3, 3, 2, 0, 1);
        init8(lgy98seq_list + 427, 1, 3, 3, 3, 2, 1, 3);
        init8(lgy98seq_list + 434, 1, 3, 3, 3, 3, 2, 1);
        init8(lgy98seq_list + 441, 1, 3, 3, 3, 3, 3, 3);
        init8(lgy98_IRQ2IDX, 0, 0, 0, 16, 0, 15, 14, 0, 0, 0, 0, 0, 11);
        init8(lgy98seq_retlist + 153,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 170,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 187,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 204,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 221,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 238,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 255,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 272,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 289,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 306,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 323,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 340,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 357,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 374,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 391,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 408,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 425,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 442,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 459,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 476,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 493,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 510,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 527,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 544,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 561,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 578,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 595,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 612,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 629,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 646,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 663,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 680,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 697,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 714,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 731,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 748,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 765,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 782,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 799,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 816,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 833,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 850,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 867,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 884,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 901,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 918,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(lgy98seq_retlist + 935,
                0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1,
                1);
        init8(ne2000_receive_broadcast_macaddr, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff);
    }

    /**
     * UINT lgy98_baseaddr = 0x10D0;
     * UINT ne2000_baseaddr = 0x0200;
     */
    public static void ne2000_reset(int s) {
        int i = 0;
        st8(s + LGY98.isr, 0x80);
        Libc.memcpy(s + LGY98.mem, s + LGY98.macaddr, 6);
        st8(s + LGY98.mem + 14, 0x57);
        st8(s + LGY98.mem + 15, 0x57);
        // duplicate prom data
        for (i = 15; i >= 0; i--) {
            st8(s + LGY98.mem + 2 * i, ldu8(s + LGY98.mem + i));
            st8(s + LGY98.mem + (2 * i + 1), ldu8(s + LGY98.mem + i));
        }
    }

    public static void ne2000_update_irq(int s) {
        // WORKAROUND 短期間で割り込みし続けると暴走する問題を回避
        int isr = 0;
        isr = ldu8(s + LGY98.isr) & ldu8(s + LGY98.imr) & 0x7f;
        // qemu_set_irq(s->irq, (isr != 0));
        if (isr != 0) {
            if (ne2000_update_irq_irqflag != 0 && Integer.compareUnsigned(Sdl.SDL_GetTicks() - ne2000_update_irq_irqtime, 2) > 0) {
                ne2000_update_irq_irqflag = 0;
            }
            if (ne2000_update_irq_irqflag == 0) {
                Pic.pic_setirq(ldu8(s + LGY98.irq));
                ne2000_update_irq_irqtime = Sdl.SDL_GetTicks();
            }
            ne2000_update_irq_irqflag = 1;
        } else {
            Pic.pic_resetirq(ldu8(s + LGY98.irq));
            ne2000_update_irq_irqflag = 0;
        }
    }

    public static void ne2000_mem_writeb(int s, int addr, int val) {
        if (Integer.compareUnsigned(addr, 32) < 0 || Integer.compareUnsigned(addr, 16 * 1024) >= 0 && Integer.compareUnsigned(addr, 32 * 1024 + 16 * 1024) < 0) {
            st8(s + LGY98.mem + addr, val & 0xff);
        }
    }

    public static void ne2000_mem_writew(int s, int addr, int val) {
        addr &= ~1;
        // XXX: check exact behaviour if not even
        if (Integer.compareUnsigned(addr, 32) < 0 || Integer.compareUnsigned(addr, 16 * 1024) >= 0 && Integer.compareUnsigned(addr, 32 * 1024 + 16 * 1024) < 0) {
            // *(UINT16 *)(s->mem + addr) = cpu_to_le16(val);
            st8(s + LGY98.mem + addr, val & 0xff);
            st8(s + LGY98.mem + addr + 1, val >>> 8 & 0xff);
        }
    }

    public static void ne2000_mem_writel(int s, int addr, int val) {
        addr &= ~1;
        // XXX: check exact behaviour if not even
        if (Integer.compareUnsigned(addr, 32) < 0 || Integer.compareUnsigned(addr, 16 * 1024) >= 0 && Integer.compareUnsigned(addr, 32 * 1024 + 16 * 1024) < 0) {
            // cpu_to_le32wu((UINT32 *)(s->mem + addr), val);
            st8(s + LGY98.mem + addr, val & 0xff);
            st8(s + LGY98.mem + addr + 1, val >>> 8 & 0xff);
            st8(s + LGY98.mem + addr + 2, val >>> 16 & 0xff);
            st8(s + LGY98.mem + addr + 3, val >>> 24);
        }
    }

    public static int ne2000_mem_readb(int s, int addr) {
        if (Integer.compareUnsigned(addr, 32) < 0 || Integer.compareUnsigned(addr, 16 * 1024) >= 0 && Integer.compareUnsigned(addr, 32 * 1024 + 16 * 1024) < 0) {
            return ldu8(s + LGY98.mem + addr);
        } else {
            return 0xff;
        }
    }

    public static int ne2000_mem_readw(int s, int addr) {
        int ret = 0xffff;
        addr &= ~1;
        // XXX: check exact behaviour if not even
        if (Integer.compareUnsigned(addr, 32) < 0 || Integer.compareUnsigned(addr, 16 * 1024) >= 0 && Integer.compareUnsigned(addr, 32 * 1024 + 16 * 1024) < 0) {
            // return le16_to_cpu(*(UINT16 *)(s->mem + addr));
            ret = ldu8(s + LGY98.mem + addr) | ldu8(s + LGY98.mem + addr + 1) << 8;
        }
        return ret;
    }

    public static int ne2000_mem_readl(int s, int addr) {
        int ret = 0xffffffff;
        addr &= ~1;
        // XXX: check exact behaviour if not even
        if (Integer.compareUnsigned(addr, 32) < 0 || Integer.compareUnsigned(addr, 16 * 1024) >= 0 && Integer.compareUnsigned(addr, 32 * 1024 + 16 * 1024) < 0) {
            // return le32_to_cpupu((UINT32 *)(s->mem + addr));
            ret = ldu8(s + LGY98.mem + addr) | ldu8(s + LGY98.mem + addr + 1) << 8 | ldu8(s + LGY98.mem + addr + 2) << 16 | ldu8(s + LGY98.mem + addr + 3) << 24;
        }
        return ret;
    }

    public static void ne2000_dma_update(int s, int len) {
        st32(s + LGY98.rsar, ld32(s + LGY98.rsar) + len);
        // wrap
        // XXX: check what to do if rsar > stop
        if (ld32(s + LGY98.rsar) == ld32(s + LGY98.stop)) {
            st32(s + LGY98.rsar, ld32(s + LGY98.start));
        }
        if (ldu16(s + LGY98.rcnt) <= len) {
            st16(s + LGY98.rcnt, 0);
            // signal end of transfer
            st8(s + LGY98.isr, ldu8(s + LGY98.isr) | 0x40);
            st8(s + LGY98.cmd, ldu8(s + LGY98.cmd) | 0x20);
            // コマンドレジスタにDMA完了ビットを立てる
            ne2000_update_irq(s);
        } else {
            st16(s + LGY98.rcnt, ldu16(s + LGY98.rcnt) - len & 0xffff);
        }
    }

    public static void ne2000_send_packet(int vc1, int buf, int size) {
        int vlan = ld32(vc1 + VLANClientState.vlan);
        int s = ld32(vc1 + VLANClientState.opaque);
        // VLANClientState *vc;
        if (ld32(vc1 + VLANClientState.link_down) != 0) {
            return;
        }
        Fn.V_II(ld32(Net.np2net + NP2NET.send_packet)).call(buf, size);
    }

    public static void pc98_ne2000_cleanup(int vc) {
        int s = ld32(vc + VLANClientState.opaque);
    }

    public static int ne2000_buffer_full(int s) {
        int avail = 0;
        int index = 0;
        int boundary = 0;
        index = ldu8(s + LGY98.curpag) << 8;
        boundary = ldu8(s + LGY98.boundary) << 8;
        if (index < boundary) {
            avail = boundary - index;
        } else {
            avail = ld32(s + LGY98.stop) - ld32(s + LGY98.start) - (index - boundary);
        }
        if (avail < 1514 + 4) {
            return 1;
        }
        return 0;
    }

    public static int ne2000_can_receive(int opaque) {
        int s = opaque;
        if ((ldu8(s + LGY98.cmd) & 0x01) != 0) {
            return 1;
        }
        return ne2000_buffer_full(s) == 0 ? 1 : 0;
    }

    /**
     * From FreeBSD
     */
    public static int compute_mcast_idx(int ep) {
        int crc = 0;
        int carry = 0;
        int i = 0;
        int j = 0;
        int b = 0;
        crc = 0xffffffff;
        for (i = 0; i < 6; i++) {
            b = ldu8(ep++);
            for (j = 0; j < 8; j++) {
                carry = ((crc & 0x80000000) != 0 ? 1 : 0) ^ b & 0x01;
                crc <<= 1;
                b = b >> 1;
                if (carry != 0) {
                    crc = crc ^ 0x04c11db6 | carry;
                }
            }
        }
        return crc >>> 26;
    }

    public static void ne2000_receive(int opaque, int buf, int size) {
        final int fp = enter(64);
        int s = lgy98;
        int p = 0;
        int total_len = 0;
        int next = 0;
        int avail = 0;
        int len = 0;
        int index = 0;
        int mcast_idx = 0;
        final int buf1 = fp + 0;
        if ((ldu8(s + LGY98.cmd) & 0x01) != 0 || ne2000_buffer_full(s) != 0) {
            leave(fp + 64);
            return;
        }
        if (Integer.compareUnsigned(size, ld32(s + LGY98.stop) - ld32(s + LGY98.start) - 0x100) >= 0) {
            leave(fp + 64);
            return;
        }
        // 巨大パケットは捨てる
        // XXX: check this
        if ((ldu8(s + LGY98.rxcr) & 0x10) != 0) {
        } else {
            if (Libc.memcmp(buf, ne2000_receive_broadcast_macaddr, 6) == 0) {
                // broadcast address
                if ((ldu8(s + LGY98.rxcr) & 0x04) == 0) {
                    leave(fp + 64);
                    return;
                }
            } else if ((ldu8(buf) & 0x01) != 0) {
                // multicast
                if ((ldu8(s + LGY98.rxcr) & 0x08) == 0) {
                    leave(fp + 64);
                    return;
                }
                mcast_idx = compute_mcast_idx(buf);
                if ((ldu8(s + LGY98.mult + (mcast_idx >>> 3)) & 1 << (mcast_idx & 7)) == 0) {
                    leave(fp + 64);
                    return;
                }
            } else if (ldu8(s + LGY98.mem) == ldu8(buf) && ldu8(s + LGY98.mem + 2) == ldu8(buf + 1) && ldu8(s + LGY98.mem + 4) == ldu8(buf + 2) && ldu8(s + LGY98.mem + 6) == ldu8(buf + 3) && ldu8(s + LGY98.mem + 8) == ldu8(buf + 4) && ldu8(s + LGY98.mem + 10) == ldu8(buf + 5)) {
            } else {
                leave(fp + 64);
                return;
            }
        }
        // if too small buffer, then expand it
        if (size < 60) {
            Libc.memcpy(buf1, buf, size);
            Libc.memset(buf1 + size, 0, 60 - size);
            buf = buf1;
            size = 60;
        }
        index = ldu8(s + LGY98.curpag) << 8;
        // 4 bytes for header
        total_len = size + 4;
        // address for next packet (4 bytes for CRC)
        next = index + (total_len + 4 + 255 & ~0xff);
        if (Integer.compareUnsigned(next, ld32(s + LGY98.stop)) >= 0) {
            next -= ld32(s + LGY98.stop) - ld32(s + LGY98.start);
        }
        // prepare packet header
        p = s + LGY98.mem + index;
        st8(s + LGY98.rsr, 0x01);
        // receive status
        // XXX: check this
        if ((ldu8(buf) & 0x01) != 0) {
            st8(s + LGY98.rsr, ldu8(s + LGY98.rsr) | 0x20);
        }
        st8(p, ldu8(s + LGY98.rsr));
        st8(p + 1, next >>> 8 & 0xff);
        st8(p + 2, total_len & 0xff);
        st8(p + 3, total_len >>> 8 & 0xff);
        index += 4;
        // write packet data
        while (size > 0) {
            if (Integer.compareUnsigned(index, ld32(s + LGY98.stop)) <= 0) {
                avail = ld32(s + LGY98.stop) - index;
            } else {
                avail = 0;
            }
            len = size;
            if (Integer.compareUnsigned(len, avail) > 0) {
                len = avail;
            }
            Libc.memcpy(s + LGY98.mem + index, buf, len);
            buf += len;
            index += len;
            if (index == ld32(s + LGY98.stop)) {
                index = ld32(s + LGY98.start);
            }
            size = size - len;
        }
        st8(s + LGY98.curpag, next >>> 8 & 0xff);
        // now we can signal we have received something
        st8(s + LGY98.isr, ldu8(s + LGY98.isr) | 0x01);
        ne2000_update_irq(s);
        leave(fp + 64);
    }

    /**
     * **************************  I/O PORT  **************
     */
    public static void lgy98_ob000(int addr, int dat) {
        int offset = 0;
        int page = 0;
        int index = 0;
        int val = dat;
        int s = lgy98;
        // TRACEOUT(("LGY-98: out %04X d=%02X", addr, dat));
        addr &= 0xf;
        if (addr == 0x00) {
            // control register
            st8(s + LGY98.cmd, dat);
            if ((dat & 0x01) == 0) {
                // START bit makes no sense on RTL8029...
                st8(s + LGY98.isr, ldu8(s + LGY98.isr) & ~0x80);
                // test specific case: zero length transfer
                if ((dat & (0x08 | 0x10)) != 0 && ldu16(s + LGY98.rcnt) == 0) {
                    st8(s + LGY98.isr, ldu8(s + LGY98.isr) | 0x40);
                    ne2000_update_irq(s);
                }
                if ((dat & 0x04) != 0) {
                    index = ldu8(lgy98 + LGY98.tpsr) << 8;
                    // XXX: next 2 lines are a hack to make netware 3.11 work
                    if (index >= 32 * 1024 + 16 * 1024) {
                        index -= 32 * 1024;
                    }
                    // fail safe: check range on the transmitted length
                    if (index + ldu16(s + LGY98.tcnt) <= 32 * 1024 + 16 * 1024) {
                        ne2000_send_packet(lgy98vc, s + LGY98.mem + index, ldu16(s + LGY98.tcnt));
                    }
                    // signal end of transfer
                    st8(s + LGY98.tsr, 0x01);
                    st8(s + LGY98.isr, ldu8(s + LGY98.isr) | 0x02);
                    st8(s + LGY98.cmd, ldu8(s + LGY98.cmd) & ~0x04);
                    // TRACEOUT(("LGY-98: SEND_IRQ"));
                    ne2000_update_irq(s);
                }
            }
        } else {
            page = ldu8(s + LGY98.cmd) >> 6;
            offset = addr | page << 4;
            switch (offset) {
            case 0x01:
                st32(s + LGY98.start, val << 8);
                break;
            case 0x02:
                st32(s + LGY98.stop, val << 8);
                break;
            case 0x03:
                st8(s + LGY98.boundary, val & 0xff);
                break;
            case 0x0f:
                st8(s + LGY98.imr, val & 0xff);
                // TRACEOUT(("LGY-98: IMR_IRQ"));
                // pic_resetirq(s->irq);
                ne2000_update_irq(s);
                break;
            case 0x04:
                st8(s + LGY98.tpsr, val & 0xff);
                break;
            case 0x05:
                st16(s + LGY98.tcnt, (ldu16(s + LGY98.tcnt) & 0xff00 | val) & 0xffff);
                break;
            case 0x06:
                st16(s + LGY98.tcnt, (ldu16(s + LGY98.tcnt) & 0x00ff | val << 8) & 0xffff);
                break;
            case 0x08:
                st32(s + LGY98.rsar, ld32(s + LGY98.rsar) & 0xff00 | val);
                break;
            case 0x09:
                st32(s + LGY98.rsar, ld32(s + LGY98.rsar) & 0x00ff | val << 8);
                break;
            case 0x0a:
                st16(s + LGY98.rcnt, (ldu16(s + LGY98.rcnt) & 0xff00 | val) & 0xffff);
                break;
            case 0x0b:
                st16(s + LGY98.rcnt, (ldu16(s + LGY98.rcnt) & 0x00ff | val << 8) & 0xffff);
                break;
            case 0x0c:
                st8(s + LGY98.rxcr, val & 0xff);
                break;
            case 0x0e:
                st8(s + LGY98.dcfg, val & 0xff);
                break;
            case 0x07:
                st8(s + LGY98.isr, ldu8(s + LGY98.isr) & ~(val & 0x7f));
                // TRACEOUT(("LGY-98: ISR_IRQ"));
                // pic_resetirq(s->irq);
                ne2000_update_irq(s);
                break;
            case 0x11:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                st8(s + LGY98.phys + (offset - 0x11), val & 0xff);
                break;
            case 0x17:
                st8(s + LGY98.curpag, val & 0xff);
                break;
            case 0x18:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                st8(s + LGY98.mult + (offset - 0x18), val & 0xff);
                break;
            }
        }
    }

    public static int lgy98_ib000(int addr) {
        int ret = 0;
        int offset = 0;
        int page = 0;
        int s = lgy98;
        // pic_resetirq(s->irq);
        // TRACEOUT(("LGY-98: inp %04X", addr));
        addr = addr & 0xf;
        if (addr == 0x00) {
            ret = ldu8(s + LGY98.cmd);
        } else {
            page = ldu8(s + LGY98.cmd) >> 6;
            offset = addr | page << 4;
            switch (offset) {
            case 0x04:
                ret = ldu8(s + LGY98.tsr);
                break;
            case 0x03:
                ret = ldu8(s + LGY98.boundary);
                break;
            case 0x07:
                ret = ldu8(s + LGY98.isr);
                break;
            case 0x08:
                ret = ld32(s + LGY98.rsar) & 0x00ff;
                break;
            case 0x09:
                ret = ld32(s + LGY98.rsar) >>> 8;
                break;
            case 0x11:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                ret = ldu8(s + LGY98.phys + (offset - 0x11));
                break;
            case 0x17:
                ret = ldu8(s + LGY98.curpag);
                break;
            case 0x18:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                ret = ldu8(s + LGY98.mult + (offset - 0x18));
                break;
            case 0x0c:
                ret = ldu8(s + LGY98.rsr);
                break;
            case 0x21:
                ret = ld32(s + LGY98.start) >>> 8;
                break;
            case 0x22:
                ret = ld32(s + LGY98.stop) >>> 8;
                break;
            case 0x0a:
                ret = 0x29;
                break;
            case 0x0b:
                ret = 0x43;
                break;
            case 0x33:
                ret = 0;
                // 10baseT media
                break;
            case 0x35:
                ret = 0x40;
                // 10baseT active
                break;
            case 0x36:
                ret = 0x40;
                // Full duplex
                break;
            default:
                ret = 0x00;
                break;
            }
        }
        return ret & 0xff;
    }

    public static void lgy98_ob200_8(int addr, int dat) {
        int val = dat;
        int s = lgy98;
        // pic_resetirq(s->irq);
        if (ldu16(s + LGY98.rcnt) == 0) {
            return;
        }
        if ((ldu8(s + LGY98.dcfg) & 0x01) != 0) {
            ne2000_mem_writew(s, ld32(s + LGY98.rsar), val);
            ne2000_dma_update(s, 2);
            return;
        } else {
            // if (s->dcfg & 0x01) {
            // * 16 bit access * /
            // ne2000_mem_writew(s, s->rsar, val);
            // ne2000_dma_update(s, 2);
            // } else {
            // 8 bit access
            // TRACEOUT(("LGY-98: 8 bit write"));
            ne2000_mem_writeb(s, ld32(s + LGY98.rsar), val);
            ne2000_dma_update(s, 1);
        }
    }

    public static int lgy98_ib200_8(int addr) {
        int ret = 0;
        int s = lgy98;
        // pic_resetirq(s->irq);
        if ((ldu8(s + LGY98.dcfg) & 0x01) != 0) {
            ret = ne2000_mem_readw(s, ld32(s + LGY98.rsar));
            ne2000_dma_update(s, 2);
            return ret & 0xff;
        } else {
            // TRACEOUT(("LGY-98: 8 bit read"));
            // 8 bit access
            ret = ne2000_mem_readb(s, ld32(s + LGY98.rsar));
            ne2000_dma_update(s, 1);
            return ret & 0xff;
        }
    }

    public static void lgy98_ob200_16(int addr, int dat) {
        int val = dat;
        int s = lgy98;
        // pic_resetirq(s->irq);
        if (ldu16(s + LGY98.rcnt) == 0) {
            return;
        }
        if ((ldu8(s + LGY98.dcfg) & 0x01) != 0) {
            // 16 bit access
            // TRACEOUT(("LGY-98: 16 bit write"));
            ne2000_mem_writew(s, ld32(s + LGY98.rsar), val);
            ne2000_dma_update(s, 2);
        } else {
            ne2000_mem_writeb(s, ld32(s + LGY98.rsar), val);
            ne2000_dma_update(s, 1);
        }
    }

    public static int lgy98_ib200_16(int addr) {
        int ret = 0;
        int s = lgy98;
        // pic_resetirq(s->irq);
        if ((ldu8(s + LGY98.dcfg) & 0x01) != 0) {
            // 16 bit access
            // TRACEOUT(("LGY-98: 16 bit read"));
            ret = ne2000_mem_readw(s, ld32(s + LGY98.rsar));
            ne2000_dma_update(s, 2);
        } else {
            ret = ne2000_mem_readb(s, ld32(s + LGY98.rsar));
            ne2000_dma_update(s, 1);
        }
        return ret & 0xffff;
    }

    public static int lgy98_code2num(int code1, int code2) {
        switch (code1 << 8 | code2) {
        case 0x0C04:
            return 0;
        case 0x0C06:
            return 1;
        case 0x0E04:
            return 2;
        case 0x0E06:
            return 3;
        }
        return 0xff;
    }

    public static void lgy98_setromdata() {
        // INT設定
        Libc.memset(lgy98seq_retlist + 102, 0, 17 / 1);
        st8(lgy98seq_retlist + 102 + ldu8(lgy98_IRQ2IDX + ldu8(lgy98 + LGY98.irq)), 1);
    }

    public static void lgy98_setretseq(int index) {
        // 戻り値設定
        lgy98seq_retidx = index;
        lgy98seq_retpos = 0;
        Libc.memcpy(lgy98seq_retseq, lgy98seq_retlist + lgy98seq_retidx * 17, 17 / 1);
    }

    public static void lgy98_ob300_16(int port, int dat) {
        int s = lgy98;
        switch (port & 0x0f) {
        case 0x0d:
            if (lgy98seq_mbase < 8 / 1) {
                if (dat == ldu8(lgy98seq_base + lgy98seq_mbase)) {
                    lgy98seq_mbase = lgy98seq_mbase + 1 & 0xff;
                    if (lgy98seq_mbase == 8 / 1) {
                        int i = 0;
                        for (i = 0; Integer.compareUnsigned(i, 64 / 1) < 0; i++) {
                            st8(lgy98seq_mbuf + i, 0);
                        }
                        lgy98_ob300_16_codebufpos = 0;
                    }
                } else if (dat == ldu8(lgy98seq_base)) {
                    lgy98seq_mbase = 1;
                } else {
                    lgy98seq_mbase = 0;
                }
            } else {
                int mflag = 0;
                int i = 0;
                if (lgy98_ob300_16_codebufpos == 0) {
                    st8(lgy98_ob300_16_codebuf + lgy98_ob300_16_codebufpos, dat);
                    lgy98_ob300_16_codebufpos = lgy98_ob300_16_codebufpos + 1 & 0xff;
                } else {
                    int code = 0;
                    st8(lgy98_ob300_16_codebuf + lgy98_ob300_16_codebufpos, dat);
                    code = lgy98_code2num(ldu8(lgy98_ob300_16_codebuf), ldu8(lgy98_ob300_16_codebuf + 1));
                    for (i = 0; Integer.compareUnsigned(i, 64 / 1) < 0; i++) {
                        if (code == ldu8(lgy98seq_list + i * 7 + ldu8(lgy98seq_mbuf + i))) {
                            st8(lgy98seq_mbuf + i, ldu8(lgy98seq_mbuf + i) + 1 & 0xff);
                            if (ldu8(lgy98seq_mbuf + i) == 7 / 1) {
                                mflag = 0;
                                lgy98_setretseq(i);
                                break;
                            } else {
                                mflag = 1;
                            }
                        } else {
                            st8(lgy98seq_mbuf + i, 0);
                        }
                    }
                    if (mflag == 0) {
                        // 完全一致または一致無し
                        if (dat == ldu8(lgy98seq_base)) {
                            lgy98seq_mbase = 1;
                        } else {
                            lgy98seq_mbase = 0;
                        }
                    }
                    lgy98_ob300_16_codebufpos = 0;
                }
            }
            break;
        }
    }

    public static int lgy98_ib300_16(int port) {
        int ret = 0xff;
        // TRACEOUT(("%d A=INP(&H%04X)", lognum, port));
        // lognum++;
        // TRACEOUT(("%d PRINT #1 A", lognum));
        // lognum++;
        // TRACEOUT(("%d PRINT #1", lognum));
        // lognum++;
        // pic_resetirq(lgy98.irq);
        switch (port & 0x0f) {
        case 0x0a:
            lgy98seq_mbase = 0;
            lgy98seq_retidx = -1;
            ret = 0x00;
            break;
        case 0x0b:
            lgy98seq_mbase = 0;
            lgy98seq_retidx = -1;
            ret = 0x40;
            break;
        case 0x0c:
            lgy98seq_mbase = 0;
            lgy98seq_retidx = -1;
            ret = 0x26;
            break;
        case 0x0d:
            if (lgy98seq_retidx >= 0) {
                ret = ldu8(lgy98seq_retseq + lgy98seq_retpos) != 0 ? 0x07 : 0x06;
                lgy98seq_retpos++;
                if (lgy98seq_retpos == 17 / 1) {
                    lgy98seq_retidx = -1;
                }
            } else {
                ret = 0x0b;
            }
            break;
        }
        return ret;
    }

    public static void lgy98_ob018(int port, int dat) {
        // pic_resetirq(lgy98.irq);
        // Nothing to do
    }

    public static int lgy98_ib018(int port) {
        int ret = 0x00;
        int s = lgy98;
        // pic_resetirq(s->irq);
        ne2000_reset(s);
        return ret;
    }

    /**
     * find or alloc a new VLAN
     */
    public static int np2net_find_vlan(int id) {
        st32(np2net_vlan + VLANState.id, id);
        st32(np2net_vlan + VLANState.next, 0);
        st32(np2net_vlan + VLANState.first_client, 0);
        return np2net_vlan;
    }

    public static int np2net_new_vlan_client(int vlan, int model, int name, int fd_read, int fd_can_read, int cleanup, int opaque) {
        int vc = 0;
        int pvc = 0;
        vc = Libc.calloc(1, VLANClientState.SIZEOF);
        st32(vc + VLANClientState.model, Libc.strdup(model));
        // if (name)
        st32(vc + VLANClientState.name, Libc.strdup(name));
        // else
        // vc->name = assign_name(vc, model);
        st32(vc + VLANClientState.fd_read, fd_read);
        st32(vc + VLANClientState.fd_can_read, fd_can_read);
        st32(vc + VLANClientState.cleanup, cleanup);
        st32(vc + VLANClientState.opaque, opaque);
        st32(vc + VLANClientState.vlan, vlan);
        st32(vc + VLANClientState.next, 0);
        pvc = vlan + VLANState.first_client;
        while (ld32(pvc) != 0) {
            pvc = ld32(pvc) + VLANClientState.next;
        }
        st32(pvc, vc);
        return vc;
    }

    /**
     * パケット受信時に呼ばれる（デフォルト処理）
     */
    public static void np2net_lgy98_default_recieve_packet(int buf, int size) {
    }

    /**
     * パケット受信時に呼ばれる
     */
    public static void lgy98_recieve_packet(int buf, int size) {
        if (lgy98vc != 0) {
            Fn.V_III(ld32(lgy98vc + VLANClientState.fd_read)).call(lgy98, buf, size);
        }
    }

    public static void lgy98_reset(int pConfig) {
        int base = 0x10D0;
        int irq = 5;
        st8(lgy98cfg + LGY98CFG.enabled, ldu8(Pccore.np2cfg + NP2CFG.uselgy98));
        // 初期化
        Libc.memset(lgy98, 0, LGY98.SIZEOF);
        // MACアドレス
        Libc.memcpy(lgy98 + LGY98.macaddr, Pccore.np2cfg + NP2CFG.lgy98mac, 6);
        st32(Net.np2net + NP2NET.recieve_packet, fp_np2net_lgy98_default_recieve_packet);
        if (ldu16(Pccore.np2cfg + NP2CFG.lgy98io) != 0) {
            base = ldu16(Pccore.np2cfg + NP2CFG.lgy98io);
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.lgy98irq) != 0) {
            irq = ldu8(Pccore.np2cfg + NP2CFG.lgy98irq);
        }
        st32(lgy98cfg + LGY98CFG.baseaddr, base);
        st8(lgy98cfg + LGY98CFG.irq, irq);
        st16(lgy98 + LGY98.base, base & 0xffff);
        st8(lgy98 + LGY98.irq, irq);
    }

    public static void lgy98_bind() {
        int i = 0;
        int vlan = 0;
        int base = 0x10D0;
        int irq = 5;
        // NICInfo *nd;
        if (ldu8(lgy98cfg + LGY98CFG.enabled) == 0) {
            return;
        }
        vlan = np2net_find_vlan(0);
        base = ldu16(lgy98 + LGY98.base);
        irq = ldu8(lgy98 + LGY98.irq);
        // if(np2net_reset(np2cfg.lgy98tap)){
        // TRACEOUT(("LGY-98: reset falied"));
        // return;
        // }
        // np2net_check_nic_model(nd, "ne2k_isa");
        // lgy98.base = base;
        // lgy98.irq = irq;
        // memcpy(lgy98.macaddr, macaddr, 6);
        for (i = 0; i < 16; i++) {
            Iocore.iocore_attachout(base + i, fp_lgy98_ob000);
            Iocore.iocore_attachinp(base + i, fp_lgy98_ib000);
        }
        Iocore.iocore_attachout(base + 0x200, fp_lgy98_ob200_8);
        Iocore.iocore_attachinp(base + 0x200, fp_lgy98_ib200_8);
        // iocore_attachout(base + 0x200, lgy98_ob200_16); // in iocore.c iocore_out16()
        // iocore_attachinp(base + 0x200, lgy98_ib200_16); // in iocore.c iocore_inp16()
        for (i = 0; i < 16; i++) {
            Iocore.iocore_attachout(base + 0x300 + i, fp_lgy98_ob300_16);
            Iocore.iocore_attachinp(base + 0x300 + i, fp_lgy98_ib300_16);
        }
        Iocore.iocore_attachout(base + 0x018, fp_lgy98_ob018);
        Iocore.iocore_attachinp(base + 0x018, fp_lgy98_ib018);
        ne2000_reset(lgy98);
        if (lgy98vc == 0) {
            lgy98vc = np2net_new_vlan_client(vlan, s_0, s_1, fp_ne2000_receive, fp_ne2000_can_receive, fp_pc98_ne2000_cleanup, lgy98);
        }
        st32(Net.np2net + NP2NET.recieve_packet, fp_lgy98_recieve_packet);
        lgy98seq_mbase = 0;
        lgy98seq_retidx = -1;
        lgy98_setromdata();
    }

    public static void lgy98_shutdown() {
        // メモリ解放
        if (lgy98vc != 0) {
            Libc.free(ld32(lgy98vc + VLANClientState.model));
            Libc.free(ld32(lgy98vc + VLANClientState.name));
            Libc.free(lgy98vc);
            lgy98vc = 0;
        }
    }
}
