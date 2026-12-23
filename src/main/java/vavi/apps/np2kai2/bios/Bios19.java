// ported from np2kai: bios/bios19.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.RSBIOS;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct._SYSPORT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios19.c
 */
@SuppressWarnings("unused")
public final class Bios19 {

    private Bios19() {}

    public static final int rs_speed = alloc(80, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(rs_speed,
                0x0800, 0x0400, 0x0200, 0x0100, 0x0080, 0x0040, 0x0020, 0x0010, 0x0008, 0x0004, 0x0002, 0x0001, 0x0680, 0x0340, 0x01a0, 0x00d0,
                0x0068, 0x0034, 0x001a, 0x000d);
    }

    public static void bios0x19() {
        final int fp = enter(32);
        int speed = 0;
        int mode = 0;
        final int rsb = fp + 0;
        int doff = 0;
        int cnt = 0;
        int dseg = 0;
        int flag = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) < 2) {
            // 通信速度…
            mode = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h) | 0x02;
            speed = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (speed >= 8) {
                speed = 4;
            }
            if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_BIOS_FLAG1) & 0x80) != 0) {
                // 4MHz?
                speed = speed + 12 & 0xff;
            }
            // NP2では未サポートの為　強行(汗
            mode = mode & ~1;
            // シリアルリセット
            // dummy instruction
            // dummy instruction
            // dummy instruction
            // reset
            // mode
            // cmd
            Iocore.iocore_out8(0x77, 0xb6);
            Iocore.iocore_out8(0x75, ld32(rs_speed + speed * 4) & 0xff);
            Iocore.iocore_out8(0x75, ld32(rs_speed + speed * 4) >>> 8 & 0xff);
            Libc.memset(rsb, 0, RSBIOS.SIZEOF);
            st8(rsb + RSBIOS.FLAG, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) << 4 & 0xff);
            st8(rsb + RSBIOS.CMD, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) & ~7);
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l) & Rsbios_h.RCMD_IR) == 0) {
                st8(rsb + RSBIOS.FLAG, ldu8(rsb + RSBIOS.FLAG) | Rsbios_h.RFLAG_INIT);
                if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l) & Rsbios_h.RCMD_RXE) != 0) {
                    st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) | 1);
                    st8(Iocore.pic + _PIC.pi + _PICITEM.imr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr) & ~Pic_h.PIC_RS232C);
                }
            }
            st8(rsb + RSBIOS.STIME, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h));
            if (ldu8(rsb + RSBIOS.STIME) == 0) {
                st8(rsb + RSBIOS.STIME, 0x04);
            }
            st8(rsb + RSBIOS.RTIME, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            if (ldu8(rsb + RSBIOS.RTIME) == 0) {
                st8(rsb + RSBIOS.RTIME, 0x40);
            }
            doff = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + RSBIOS.SIZEOF & 0xffff;
            st8(rsb + RSBIOS.HEADP, doff & 0xff);
            st8(rsb + RSBIOS.HEADP + 1, doff >> 8);
            st8(rsb + RSBIOS.PUTP, doff & 0xff);
            st8(rsb + RSBIOS.PUTP + 1, doff >> 8);
            st8(rsb + RSBIOS.GETP, doff & 0xff);
            st8(rsb + RSBIOS.GETP + 1, doff >> 8);
            doff = doff + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xffff;
            st8(rsb + RSBIOS.TAILP, doff & 0xff);
            st8(rsb + RSBIOS.TAILP + 1, doff >> 8);
            cnt = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 3;
            st8(rsb + RSBIOS.XOFF, cnt & 0xff);
            st8(rsb + RSBIOS.XOFF + 1, cnt >> 8);
            cnt = cnt + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 2) & 0xffff;
            st8(rsb + RSBIOS.XON, cnt & 0xff);
            st8(rsb + RSBIOS.XON + 1, cnt >> 8);
            // ポインタ〜
            st16(Cpumem.mem + Biosmem_h.MEMW_RS_CH0_OFST, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            st16(Cpumem.mem + Biosmem_h.MEMW_RS_CH0_SEG, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
            Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), rsb, RSBIOS.SIZEOF);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 0);
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) < 7) {
            doff = ldu16(Cpumem.mem + Biosmem_h.MEMW_RS_CH0_OFST);
            dseg = ldu16(Cpumem.mem + Biosmem_h.MEMW_RS_CH0_SEG);
            if (doff == 0 && dseg == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 1);
                leave(fp + 32);
                return;
            }
            flag = Cpumem.memr_read8(dseg, doff + Rsbios_h.R_FLAG);
            if ((flag & Rsbios_h.RFLAG_INIT) == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 1);
                leave(fp + 32);
                return;
            }
            switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h)) {
            case 0x02:
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpumem.memr_read16(dseg, doff + Rsbios_h.R_CNT));
                break;
            case 0x03:
                Iocore.iocore_out8(0x30, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
                break;
            case 0x04:
                cnt = Cpumem.memr_read16(dseg, doff + Rsbios_h.R_CNT);
                if (cnt != 0) {
                    int pos = 0;
                    // データ引き取り
                    pos = Cpumem.memr_read16(dseg, doff + Rsbios_h.R_GETP);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpumem.memr_read16(dseg, pos));
                    // 次のポインタをストア
                    pos = pos + 2 & 0xffff;
                    if (pos >= Cpumem.memr_read16(dseg, doff + Rsbios_h.R_TAILP)) {
                        pos = Cpumem.memr_read16(dseg, doff + Rsbios_h.R_HEADP);
                    }
                    Cpumem.memr_write16(dseg, doff + Rsbios_h.R_GETP, pos);
                    // カウンタをデクリメント
                    cnt = cnt - 1 & 0xffff;
                    Cpumem.memr_write16(dseg, doff + Rsbios_h.R_CNT, cnt);
                    // XONを送信？
                    if ((flag & Rsbios_h.RFLAG_XOFF) != 0 && cnt < Cpumem.memr_read16(dseg, doff + Rsbios_h.R_XOFF)) {
                        Iocore.iocore_out8(0x30, Rsbios_h.RSCODE_XON);
                        flag = flag & ~Rsbios_h.RFLAG_XOFF;
                    }
                    flag = flag & ~Rsbios_h.RFLAG_BOVF;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 0);
                    Cpumem.memr_write8(dseg, doff + Rsbios_h.R_FLAG, flag);
                    leave(fp + 32);
                    return;
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 3);
                }
                break;
            case 0x05:
                Iocore.iocore_out8(0x32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
                if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & Rsbios_h.RCMD_IR) != 0) {
                    flag = flag & ~Rsbios_h.RFLAG_INIT;
                    Cpumem.memr_write8(dseg, doff + Rsbios_h.R_FLAG, flag);
                    st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) & ~1);
                    st8(Iocore.pic + _PIC.pi + _PICITEM.imr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr) | Pic_h.PIC_RS232C);
                } else if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & Rsbios_h.RCMD_RXE) == 0) {
                    st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) & ~1);
                    st8(Iocore.pic + _PIC.pi + _PICITEM.imr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr) | Pic_h.PIC_RS232C);
                } else {
                    st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) | 1);
                    st8(Iocore.pic + _PIC.pi + _PICITEM.imr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr) & ~Pic_h.PIC_RS232C);
                }
                Cpumem.memr_write8(dseg, doff + Rsbios_h.R_CMD, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
                break;
            case 0x06:
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h, Iocore.iocore_inp8(0x32));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l, Iocore.iocore_inp8(0x33));
                break;
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 0);
            if ((flag & Rsbios_h.RFLAG_BOVF) != 0) {
                Cpumem.memr_write8(dseg, doff + Rsbios_h.R_FLAG, flag & ~Rsbios_h.RFLAG_BOVF);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 2);
            }
        } else {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, 0);
        }
        leave(fp + 32);
    }
}
