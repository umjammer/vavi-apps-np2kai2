// ported from np2kai: io/pegc.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._PEGC;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pegc.c
 */
@SuppressWarnings("unused")
public final class Pegc {

    private Pegc() {}

    public static final int fp_pegc_bind = fn((Fn.V_) Pegc::pegc_bind);
    public static final int fp_pegc_reset = fn((Fn.V_I) Pegc::pegc_reset);

    public static int pegc_shift_count() {
        return ldu16(Iocore.pegc + _PEGC.lastdatalen);
    }

    public static void pegc_set_shift_count(int count) {
        if (Integer.compareUnsigned(count, 64) > 0) {
            count = 64;
        }
        st16(Iocore.pegc + _PEGC.lastdatalen, count & 0xffff);
    }

    public static int pegc_pattern_mask() {
        return ldu16(Iocore.pegc + _PEGC.databit32) != 0 ? 31 : 15;
    }

    public static void pegc_set_pattern_width(int width) {
        st16(Iocore.pegc + _PEGC.databit32, Integer.compareUnsigned(width, 16) > 0 ? 1 : 0);
    }

    public static int pegc_transfer_count() {
        return ldu16(Iocore.pegc + _PEGC.remain) & 0x1fff;
    }

    public static void pegc_set_transfer_count(int count) {
        st16(Iocore.pegc + _PEGC.remain, count & 0x1fff);
    }

    public static int pegc_first_read() {
        return (ldu8(Iocore.pegc + _PEGC.flags) & 0x40) != 0 ? 1 : 0;
    }

    public static int pegc_first_write() {
        return (ldu8(Iocore.pegc + _PEGC.flags) & 0x80) != 0 ? 1 : 0;
    }

    public static void pegc_clear_first_read() {
        st8(Iocore.pegc + _PEGC.flags, ldu8(Iocore.pegc + _PEGC.flags) & ~0x40);
    }

    public static void pegc_clear_first_write() {
        st8(Iocore.pegc + _PEGC.flags, ldu8(Iocore.pegc + _PEGC.flags) & ~0x80);
    }

    public static void pegc_transfer_reset() {
        st16(Iocore.pegc + _PEGC.remain, 0);
        pegc_clear_first_read();
        pegc_clear_first_write();
        pegc_set_shift_count(0);
    }

    public static void pegc_transfer_begin() {
        int length = 0;
        if (pegc_transfer_count() != 0) {
            return;
        }
        length = ((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x010) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x010 + 1) << 8) & 0x0fff) + 1;
        st16(Iocore.pegc + _PEGC.remain, length & 0xffff);
        st8(Iocore.pegc + _PEGC.flags, ldu8(Iocore.pegc + _PEGC.flags) | (0x40 | 0x80));
        pegc_set_shift_count(0);
    }

    public static void pegc_transfer_finish() {
        st16(Iocore.pegc + _PEGC.remain, 0);
        pegc_clear_first_read();
        pegc_clear_first_write();
        pegc_set_shift_count(0);
    }

    public static void pegc_shift_push(int value) {
        int count = 0;
        int i = 0;
        count = pegc_shift_count();
        if (Integer.compareUnsigned(count, 64) >= 0) {
            // PEGC_SHIFTBUF_SIZE�𒴂������ԌÂ����̂�j��
            for (i = 1; Integer.compareUnsigned(i, 64) < 0; i++) {
                st8(Iocore.pegc + _PEGC.lastdata + (i - 1), ldu8(Iocore.pegc + _PEGC.lastdata + i));
            }
            count = 64 - 1;
        }
        st8(Iocore.pegc + _PEGC.lastdata + count++, value);
        pegc_set_shift_count(count);
    }

    public static void pegc_shift_consume(int count) {
        int length = 0;
        int i = 0;
        length = pegc_shift_count();
        if (Integer.compareUnsigned(count, length) >= 0) {
            pegc_set_shift_count(0);
            return;
        }
        for (i = count; Integer.compareUnsigned(i, length) < 0; i++) {
            st8(Iocore.pegc + _PEGC.lastdata + (i - count), ldu8(Iocore.pegc + _PEGC.lastdata + i));
        }
        pegc_set_shift_count(length - count);
    }

    public static int pegc_pattern_plane(int plane) {
        return ldu8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4 + 1) << 8 | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4 + 2) << 16 | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4 + 3) << 24;
    }

    public static void pegc_set_pattern_plane(int plane, int value) {
        st8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4, value & 0xff);
        st8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4 + 1, value >>> 8 & 0xff);
        st8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4 + 2, value >>> 16 & 0xff);
        st8(Vram.vramop + _VRAMOP.mio2 + 0x020 + plane * 4 + 3, value >>> 24);
    }

    public static int pegc_pattern_pixel_raw(int pixel) {
        int plane = 0;
        int color = 0;
        int bit = 0;
        if (Integer.compareUnsigned(pixel, 32) >= 0) {
            return 0;
        }
        bit = 1 << pixel;
        color = 0;
        for (plane = 0; Integer.compareUnsigned(plane, 8) < 0; plane++) {
            if ((pegc_pattern_plane(plane) & bit) != 0) {
                color = color | 1 << plane & 0xff;
            }
        }
        return color;
    }

    public static int pegc_pattern_pixel(int pixel) {
        return pegc_pattern_pixel_raw(pixel & pegc_pattern_mask());
    }

    public static void pegc_set_pattern_pixel_raw(int pixel, int color) {
        int plane = 0;
        int data = 0;
        int bit = 0;
        if (Integer.compareUnsigned(pixel, 32) >= 0) {
            return;
        }
        bit = 1 << pixel;
        for (plane = 0; Integer.compareUnsigned(plane, 8) < 0; plane++) {
            data = pegc_pattern_plane(plane);
            if ((color & 1 << plane) != 0) {
                data |= bit;
            } else {
                data &= ~bit;
            }
            pegc_set_pattern_plane(plane, data);
        }
    }

    public static void pegc_set_pattern_pixel(int pixel, int color) {
        pegc_set_pattern_pixel_raw(pixel & pegc_pattern_mask(), color);
    }

    public static int pegc_pattern_rd8(int pos) {
        int rel = 0;
        int index = 0;
        int bytepos = 0;
        int data = 0;
        if (Integer.compareUnsigned(pos, 0x020) < 0) {
            return 0;
        }
        rel = pos - 0x020;
        if (((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008 + 1) << 8) & 0x8000) != 0) {
            // �s�N�Z����
            if ((rel & 3) != 0) {
                return 0;
            }
            index = rel >>> 2;
            if (Integer.compareUnsigned(index, 31) > 0) {
                return 0;
            }
            return pegc_pattern_pixel_raw(index);
        } else {
            // �v���[����
            index = rel >>> 2;
            bytepos = rel & 3;
            if (Integer.compareUnsigned(index, 8) >= 0) {
                return 0;
            }
            if (pegc_pattern_mask() == 15 && Integer.compareUnsigned(bytepos, 2) >= 0) {
                return 0;
            }
            data = pegc_pattern_plane(index);
            return data >>> bytepos * 8 & 0xff;
        }
    }

    public static void pegc_pattern_wr8(int pos, int value) {
        int rel = 0;
        int index = 0;
        int bytepos = 0;
        int data = 0;
        int mask = 0;
        if (Integer.compareUnsigned(pos, 0x020) < 0) {
            return;
        }
        rel = pos - 0x020;
        if (((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008 + 1) << 8) & 0x8000) != 0) {
            if ((rel & 3) != 0) {
                return;
            }
            index = rel >>> 2;
            if (Integer.compareUnsigned(index, 31) > 0) {
                return;
            }
            pegc_set_pattern_pixel_raw(index, value);
            return;
        }
        index = rel >>> 2;
        bytepos = rel & 3;
        if (Integer.compareUnsigned(index, 8) >= 0) {
            return;
        }
        if (Integer.compareUnsigned(bytepos, 2) >= 0) {
            pegc_set_pattern_width(32);
        }
        data = pegc_pattern_plane(index);
        mask = 0xff << bytepos * 8;
        data = data & ~mask | value << bytepos * 8;
        pegc_set_pattern_plane(index, data);
    }

    public static void pegc_pattern_wr16(int pos, int value) {
        int rel = 0;
        int index = 0;
        int data = 0;
        if (Integer.compareUnsigned(pos, 0x020) < 0) {
            return;
        }
        rel = pos - 0x020;
        if (((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008 + 1) << 8) & 0x8000) != 0) {
            if ((rel & 3) != 0) {
                return;
            }
            index = rel >>> 2;
            if (Integer.compareUnsigned(index, 31) > 0) {
                return;
            }
            pegc_set_pattern_pixel_raw(index, value & 0xff);
            return;
        }
        if ((rel & 3) != 0) {
            return;
        }
        index = rel >>> 2;
        if (Integer.compareUnsigned(index, 8) >= 0) {
            return;
        }
        pegc_set_pattern_width(16);
        data = pegc_pattern_plane(index);
        data = data & 0xffff0000 | value;
        pegc_set_pattern_plane(index, data);
    }

    public static void pegc_pattern_wr32(int pos, int value) {
        int rel = 0;
        int index = 0;
        if (Integer.compareUnsigned(pos, 0x020) < 0) {
            return;
        }
        rel = pos - 0x020;
        if ((rel & 3) != 0) {
            return;
        }
        index = rel >>> 2;
        if (((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008 + 1) << 8) & 0x8000) != 0) {
            if (Integer.compareUnsigned(index, 31) > 0) {
                return;
            }
            pegc_set_pattern_pixel_raw(index, value & 0xff);
            return;
        }
        if (Integer.compareUnsigned(index, 8) >= 0) {
            return;
        }
        pegc_set_pattern_width(32);
        pegc_set_pattern_plane(index, value);
    }

    public static int pegc_plane_base_address(int address, int addr) {
        int result = 0;
        if (Integer.compareUnsigned(address, 0xa8000) < 0 || Integer.compareUnsigned(address, 0xb8000) >= 0) {
            return 0;
        }
        // 1��ʃ��[�h�Ȃ�A8000h�`B0000h�`
        // 2��ʃ��[�h�Ȃ�A8000h�̂ݗL���AGDC I/O A6h�ŕ`��y�[�W��I��
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256E) == 0) {
            if (Integer.compareUnsigned(address, 0xb0000) >= 0) {
                return 0;
            }
            result = (address - 0xa8000) * 8;
            if (ldu8(Iocore.gdcs + _GDCS.access) != 0) {
                result += 0x40000;
            }
        } else {
            result = (address - 0xa8000) * 8;
        }
        st32(addr, result & 0x7ffff);
        return 1;
    }

    public static int pegc_pixel_address(int base, int width, int shift, int index, int decrement) {
        int addr = 0;
        if (decrement != 0) {
            addr = base + width - 1 - shift - index;
        } else {
            addr = base + shift + index;
        }
        return addr & 0x7ffff;
    }

    public static int pegc_data_bit(int pixel) {
        return 1 << (pixel >>> 3 << 3) + (7 - (pixel & 7));
    }

    public static int pegc_rop(int ropcode, int src, int dst, int pat1, int pat2) {
        int result = 0;
        result = 0;
        if ((ropcode & 0x80) != 0) {
            result = result | src & dst & pat1;
        }
        if ((ropcode & 0x40) != 0) {
            result = result | src & dst & (~pat1 & 0xff);
        }
        if ((ropcode & 0x20) != 0) {
            result = result | src & (~dst & 0xff) & pat1;
        }
        if ((ropcode & 0x10) != 0) {
            result = result | src & (~dst & 0xff) & (~pat1 & 0xff);
        }
        if ((ropcode & 0x08) != 0) {
            result = result | ~src & 0xff & dst & pat2;
        }
        if ((ropcode & 0x04) != 0) {
            result = result | ~src & 0xff & dst & (~pat2 & 0xff);
        }
        if ((ropcode & 0x02) != 0) {
            result = result | ~src & 0xff & (~dst & 0xff) & pat2;
        }
        if ((ropcode & 0x01) != 0) {
            result = result | ~src & 0xff & (~dst & 0xff) & (~pat2 & 0xff);
        }
        return result;
    }

    public static int pegc_memvgaplane_read(int address, int width) {
        final int fp = enter(16);
        int i = 0;
        int read_count = 0;
        int src_shift = 0;
        final int base_p = fp + 0;
        int addr = 0;
        int ret = 0;
        int rop = 0;
        int data = 0;
        int plane_mask = 0;
        int palette1 = 0;
        int cpu_data = 0;
        int decrement = 0;
        int pattern_update = 0;
        int compare_enable = 0;
        ret = 0;
        if (pegc_plane_base_address(address, base_p) == 0) {
            leave(fp + 16);
            return 0;
        }
        rop = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008 + 1) << 8;
        cpu_data = (rop & 0x0100) != 0 ? 1 : 0;
        decrement = (rop & 0x0200) != 0 ? 1 : 0;
        pattern_update = (rop & 0x2000) != 0 && cpu_data == 0 ? 1 : 0;
        compare_enable = ((ldu8(Vram.vramop + _VRAMOP.mio2 + 0x00A) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x00A + 1) << 8) & 1) != 0 && cpu_data == 0 ? 1 : 0;
        plane_mask = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x004);
        palette1 = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x014);
        for (i = 0; Integer.compareUnsigned(i, width) < 0; i++) {
            addr = pegc_pixel_address(ld32(base_p), width, 0, i, decrement);
            data = ldu8(Vram.vramex + addr);
            if (compare_enable != 0 && ((data ^ palette1) & (~plane_mask & 0xff)) == 0) {
                ret |= 1 << i;
            }
            if (pattern_update != 0) {
                if (i == 0) {
                    pegc_set_pattern_width(width);
                }
                pegc_set_pattern_pixel(addr & pegc_pattern_mask(), data);
            }
        }
        if (cpu_data == 0) {
            pegc_transfer_begin();
            src_shift = pegc_first_read() != 0 ? (ldu8(Vram.vramop + _VRAMOP.mio2 + 0x012) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x012 + 1) << 8) & width - 1 : 0;
            read_count = width - src_shift;
            for (i = 0; Integer.compareUnsigned(i, read_count) < 0; i++) {
                addr = pegc_pixel_address(ld32(base_p), width, src_shift, i, decrement);
                pegc_shift_push(ldu8(Vram.vramex + addr));
            }
            pegc_clear_first_read();
        }
        leave(fp + 16);
        return ret;
    }

    public static void pegc_mark_vram(int addr, int pages) {
        int bit = 0;
        bit = (addr & 0x40000) != 0 ? 2 : 1;
        st8(Vram.vramupdate + (addr >>> 3 & 0x7fff), ldu8(Vram.vramupdate + (addr >>> 3 & 0x7fff)) | bit);
        st8(pages, ldu8(pages) | bit);
    }

    public static void pegc_memvgaplane_write(int address, int value, int width) {
        final int fp = enter(16);
        int i = 0;
        int push_count = 0;
        int process_count = 0;
        int src_shift = 0;
        int dst_shift = 0;
        int shift_count = 0;
        final int base_p = fp + 0;
        int addr = 0;
        int bitmask = 0;
        int remain = 0;
        int pixel_mask = 0;
        int rop = 0;
        int ropcode = 0;
        int ropmethod = 0;
        int plane_mask = 0;
        int palette1 = 0;
        int palette2 = 0;
        int src = 0;
        int dst = 0;
        int pat1 = 0;
        int pat2 = 0;
        int result = 0;
        final int pages_p = fp + 4;
        int cpu_data = 0;
        int decrement = 0;
        int rop_enable = 0;
        if (pegc_plane_base_address(address, base_p) == 0) {
            leave(fp + 16);
            return;
        }
        rop = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x008 + 1) << 8;
        ropcode = rop & 0xff;
        ropmethod = rop >> 10 & 3;
        rop_enable = (rop & 0x1000) != 0 ? 1 : 0;
        cpu_data = (rop & 0x0100) != 0 ? 1 : 0;
        decrement = (rop & 0x0200) != 0 ? 1 : 0;
        plane_mask = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x004);
        palette1 = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x014);
        palette2 = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x018);
        pixel_mask = ldu8(Vram.vramop + _VRAMOP.mio2 + 0x00C) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x00C + 1) << 8 | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x00C + 2) << 16 | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x00C + 3) << 24;
        st8(pages_p, 0);
        pegc_transfer_begin();
        dst_shift = pegc_first_write() != 0 ? (ldu8(Vram.vramop + _VRAMOP.mio2 + 0x012) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x012 + 1) << 8) >> 8 & width - 1 : 0;
        if (cpu_data != 0) {
            src_shift = pegc_first_read() != 0 ? (ldu8(Vram.vramop + _VRAMOP.mio2 + 0x012) | ldu8(Vram.vramop + _VRAMOP.mio2 + 0x012 + 1) << 8) & width - 1 : 0;
            push_count = width - src_shift;
            for (i = 0; Integer.compareUnsigned(i, push_count) < 0; i++) {
                bitmask = pegc_data_bit(i + src_shift);
                pegc_shift_push((value & bitmask) != 0 ? 0xff : 0x00);
            }
            pegc_clear_first_read();
        }
        process_count = width - dst_shift;
        remain = pegc_transfer_count();
        shift_count = pegc_shift_count();
        if (Integer.compareUnsigned(process_count, remain) > 0) {
            process_count = remain;
        }
        // �f�[�^������Ȃ��ꍇ��nop
        if (Integer.compareUnsigned(shift_count, process_count) < 0) {
            leave(fp + 16);
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, process_count) < 0; i++) {
            addr = pegc_pixel_address(ld32(base_p), width, dst_shift, i, decrement);
            bitmask = pegc_data_bit(i + dst_shift);
            if ((pixel_mask & bitmask) != 0) {
                src = ldu8(Iocore.pegc + _PEGC.lastdata + i);
                dst = ldu8(Vram.vramex + addr);
                if (rop_enable != 0) {
                    switch (ropmethod) {
                    case 0:
                        pat1 = pegc_pattern_pixel(addr);
                        pat2 = pat1;
                        break;
                    case 1:
                        pat1 = palette2;
                        pat2 = palette2;
                        break;
                    case 2:
                        pat1 = palette1;
                        pat2 = palette1;
                        break;
                    default:
                        pat1 = palette1;
                        pat2 = palette2;
                        break;
                    }
                    result = pegc_rop(ropcode, src, dst, pat1, pat2);
                    st8(Vram.vramex + addr, dst & plane_mask | result & (~plane_mask & 0xff));
                } else {
                    st8(Vram.vramex + addr, dst & plane_mask | src & (~plane_mask & 0xff));
                }
                pegc_mark_vram(addr, pages_p);
            }
            remain--;
        }
        pegc_shift_consume(process_count);
        pegc_clear_first_write();
        if (remain == 0) {
            pegc_transfer_finish();
        } else {
            pegc_set_transfer_count(remain);
        }
        if (ldu8(pages_p) != 0) {
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | ldu8(pages_p));
        }
        leave(fp + 16);
    }

    public static int pegc_memvgaplane_rd16(int address) {
        return pegc_memvgaplane_read(address, 16) & 0xffff;
    }

    public static void pegc_memvgaplane_wr16(int address, int value) {
        pegc_memvgaplane_write(address, value, 16);
    }

    public static int pegc_memvgaplane_rd32(int address) {
        return pegc_memvgaplane_read(address, 32);
    }

    public static void pegc_memvgaplane_wr32(int address, int value) {
        pegc_memvgaplane_write(address, value, 32);
    }

    public static void pegc_reset(int pConfig) {
        Libc.memset(Iocore.pegc, 0, _PEGC.SIZEOF);
        st8(Iocore.pegc + _PEGC.enable, ldu8(Pccore.np2cfg + NP2CFG.usepegcplane));
        pegc_set_pattern_width(16);
    }

    public static void pegc_bind() {
    }
}
