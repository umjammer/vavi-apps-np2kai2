// ported from np2kai: debugsub386.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386EXT;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._MOUSEIF;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct._SYSPORT;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.struct.uPD8255;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * debugsub386.c
 */
@SuppressWarnings("unused")
public final class Debugsub386 {

    private Debugsub386() {}

    public static final int s_nv = alloc(3, 4);
    public static final int s_ov = alloc(3, 4);
    public static final int s_dn = alloc(3, 4);
    public static final int s_up = alloc(3, 4);
    public static final int s_di = alloc(3, 4);
    public static final int s_ei = alloc(3, 4);
    public static final int s_pl = alloc(3, 4);
    public static final int s_ng = alloc(3, 4);
    public static final int s_nz = alloc(3, 4);
    public static final int s_zr = alloc(3, 4);
    public static final int s_na = alloc(3, 4);
    public static final int s_ac = alloc(3, 4);
    public static final int s_po = alloc(3, 4);
    public static final int s_pe = alloc(3, 4);
    public static final int s_nc = alloc(3, 4);
    public static final int s_cy = alloc(3, 4);
    public static final int flagstr = alloc(128, 4);
    public static final int file_i386reg = alloc(13, 4);
    public static final int file_i386cs = alloc(13, 4);
    public static final int file_i386ds = alloc(13, 4);
    public static final int file_i386es = alloc(13, 4);
    public static final int file_i386ss = alloc(13, 4);
    public static final int file_memorybin = alloc(11, 4);
    public static final int file_registerlog = alloc(13, 4);
    public static final int str_register = alloc(129, 4);
    public static final int str_picstat = alloc(82, 4);
    public static final int debugsub_flags_work = alloc(256, 4);
    public static final int debugsub_regs_work = alloc(256, 4);
    public static int debugsub_status_filenum = 0;

    static final int s_0 = cstr("FS=%.4x  GS=%.4x  EFLAGS=%.8x  PREV_EIP=%.8x\r\nCR0=%.8x  CR2=%.8x  CR3=%.8x\r\nGDTR=%.8x:%.4x  IDTR=%.8x:%.4x\r\n");
    static final int s_1 = cstr("CS = %.8x:%.8x\r\n");

    /** initial values of the static data */
    public static void init_() {
        stz(s_nv, "NV");
        stz(s_ov, "OV");
        stz(s_dn, "DN");
        stz(s_up, "UP");
        stz(s_di, "DI");
        stz(s_ei, "EI");
        stz(s_pl, "PL");
        stz(s_ng, "NG");
        stz(s_nz, "NZ");
        stz(s_zr, "ZR");
        stz(s_na, "NA");
        stz(s_ac, "AC");
        stz(s_po, "PO");
        stz(s_pe, "PE");
        stz(s_nc, "NC");
        stz(s_cy, "CY");
        init32(flagstr + 32, s_nv, s_ov);
        init32(flagstr + 40, s_dn, s_up);
        init32(flagstr + 48, s_di, s_ei);
        init32(flagstr + 64, s_pl, s_ng);
        init32(flagstr + 72, s_nz, s_zr);
        init32(flagstr + 88, s_na, s_ac);
        init32(flagstr + 104, s_po, s_pe);
        init32(flagstr + 120, s_nc, s_cy);
        stz(file_i386reg, "i386reg.%.3u");
        stz(file_i386cs, "i386_cs.%.3u");
        stz(file_i386ds, "i386_ds.%.3u");
        stz(file_i386es, "i386_es.%.3u");
        stz(file_i386ss, "i386_ss.%.3u");
        stz(file_memorybin, "memory.bin");
        stz(file_registerlog, "register.log");
        stz(str_register, "EAX=%.8x  EBX=%.8x  ECX=%.8x  EDX=%.8x\r\nESP=%.8x  EBP=%.8x  ESI=%.8x  EDI=%.8x\r\nDS=%.4x  ES=%.4x  SS=%.4x  CS=%.4x  EIP=%.8x  \r\n");
        stz(str_picstat, "PIC0=%.2x:%.2x:%.2x\r\nPIC1=%.2x:%.2x:%.2x\r\n8255PORTC = %.2x / system-port = %.2x\r\n");
    }

    public static int debugsub_flags(int flag) {
        Libc.sprintf(debugsub_flags_work, str_register, va(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
        Milstr.milutf8_ncat(debugsub_flags_work, debugsub_flags(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w)), 256 / 1);
        Milstr.milutf8_ncat(debugsub_flags_work, Strres.str_crlf, 256 / 1);
        return debugsub_flags_work;
    }

    public static int debugsub_regs() {
        Libc.sprintf(debugsub_regs_work, str_register, va(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
        Milstr.milutf8_ncat(debugsub_regs_work, debugsub_flags(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w)), 256 / 1);
        Milstr.milutf8_ncat(debugsub_regs_work, Strres.str_crlf, 256 / 1);
        return debugsub_regs_work;
    }

    public static void debugsub_registerdump() {
        final int fp = enter(512);
        int fh = 0;
        final int work = fp + 0;
        int p = 0;
        fh = Dosio.file_create_c(file_registerlog);
        if (fh == 0) {
            leave(fp + 512);
            return;
        }
        p = debugsub_regs();
        Dosio.file_write(fh, p, Libc.strlen(p) * 1);
        Libc.sprintf(work, s_0, va(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr2), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_limit), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit)));
        Dosio.file_write(fh, work, Libc.strlen(work) * 1);
        Dosio.file_close(fh);
        leave(fp + 512);
    }

    public static void debugwriteseg(int fname, int sd, int addr, int size) {
        final int fp = enter(4096);
        int fh = 0;
        final int buf = fp + 0;
        int limit = 0;
        limit = ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit);
        if (Integer.compareUnsigned(limit, addr) <= 0) {
            leave(fp + 4096);
            return;
        }
        size = (Integer.compareUnsigned(limit - addr, size - 1) < 0 ? limit - addr : size - 1) + 1;
        fh = Dosio.file_create_c(fname);
        if (fh == 0) {
            leave(fp + 4096);
            return;
        }
        addr += ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
        while (size != 0) {
            limit = Integer.compareUnsigned(size, 4096) < 0 ? size : 4096;
            Cpumem.meml_reads(addr, buf, limit);
            Dosio.file_write(fh, buf, limit);
            addr += limit;
            size -= limit;
        }
        Dosio.file_close(fh);
        leave(fp + 4096);
    }

    public static void debugsub_status() {
        final int fp = enter(512);
        int fh = 0;
        final int work = fp + 0;
        int p = 0;
        Libc.sprintf(work, file_i386reg, va(debugsub_status_filenum));
        fh = Dosio.file_create_c(work);
        if (fh != 0) {
            p = debugsub_regs();
            Dosio.file_write(fh, p, Libc.strlen(p) * 1);
            Libc.sprintf(work, str_picstat, va(ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr), ldu8(Iocore.pic + _PIC.pi + _PICITEM.irr), ldu8(Iocore.pic + _PIC.pi + _PICITEM.isr), ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.imr), ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.irr), ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr), ldu8(Iocore.mouseif + _MOUSEIF.upd8255 + uPD8255.portc), ldu8(Iocore.sysport + _SYSPORT.c)));
            Dosio.file_write(fh, work, Libc.strlen(work) * 1);
            Libc.sprintf(work, s_1, va(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)));
            Dosio.file_write(fh, work, Libc.strlen(work) * 1);
            Dosio.file_close(fh);
        }
        Libc.sprintf(work, file_i386cs, va(debugsub_status_filenum));
        debugwriteseg(work, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) & 0xffff0000, 0x10000);
        Libc.sprintf(work, file_i386ds, va(debugsub_status_filenum));
        debugwriteseg(work, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, 0, 0x10000);
        Libc.sprintf(work, file_i386es, va(debugsub_status_filenum));
        debugwriteseg(work, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, 0, 0x10000);
        Libc.sprintf(work, file_i386ss, va(debugsub_status_filenum));
        debugwriteseg(work, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) & 0xffff0000, 0x10000);
        debugsub_status_filenum++;
        leave(fp + 512);
    }

    public static void debugsub_memorydump() {
        int fh = 0;
        int i = 0;
        debugsub_registerdump();
        fh = Dosio.file_create_c(file_memorybin);
        if (fh != 0) {
            for (i = 0; i < 34; i++) {
                Dosio.file_write(fh, Cpumem.mem + i * 0x8000, 0x8000);
            }
            Dosio.file_close(fh);
        }
    }

    public static void debugsub_memorydumpall() {
        int fh = 0;
        debugsub_registerdump();
        fh = Dosio.file_create_c(file_memorybin);
        if (fh != 0) {
            Dosio.file_write(fh, Cpumem.mem, 0x110000);
            if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.e + I386EXT.extsize), 0x10000) > 0) {
                Dosio.file_write(fh, ld32(Ia32.i386core + I386CORE.e + I386EXT.ext) + 0x10000, ld32(Ia32.i386core + I386CORE.e + I386EXT.extsize) - 0x10000);
            }
            Dosio.file_close(fh);
        }
    }
}
