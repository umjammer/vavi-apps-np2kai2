// ported from np2kai: fdd/hdd_vhd.h

package vavi.apps.np2kai2.fdd;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.VPCVHDDDH;
import vavi.apps.np2kai2.struct.VPCVHDDYNAMIC;
import vavi.apps.np2kai2.struct.VPCVHDFOOTER;
import vavi.apps.np2kai2.struct._SXSIDEV;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hdd_vhd.h
 */
@SuppressWarnings("unused")
public final class Hdd_vhd_h {

    private Hdd_vhd_h() {}

    public static final int CookieVPCVHDFooter = alloc(8, 4);
    public static final int CookieVPCVHDDDH = alloc(8, 4);
    public static final int CookieVPCQEMUCreator = alloc(4, 4);

    public static final int fp_vpcvhd_compare_bat_entry = fn((Fn.I_II) Hdd_vhd_h::vpcvhd_compare_bat_entry);
    public static final int fp_vpcvhd_dynamic_close = fn((Fn.V_I) Hdd_vhd_h::vpcvhd_dynamic_close);
    public static final int fp_vpcvhd_dynamic_format = fn((Fn.I_IJ) Hdd_vhd_h::vpcvhd_dynamic_format);
    public static final int fp_vpcvhd_dynamic_read = fn((Fn.I_IJII) Hdd_vhd_h::vpcvhd_dynamic_read);
    public static final int fp_vpcvhd_dynamic_reopen = fn((Fn.I_I) Hdd_vhd_h::vpcvhd_dynamic_reopen);
    public static final int fp_vpcvhd_dynamic_write = fn((Fn.I_IJII) Hdd_vhd_h::vpcvhd_dynamic_write);

    /** initial values of the static data */
    public static void init_() {
        init8(CookieVPCVHDFooter, 'c', 'o', 'n', 'e', 'c', 't', 'i', 'x');
        init8(CookieVPCVHDDDH, 'c', 'x', 's', 'p', 'a', 'r', 's', 'e');
        init8(CookieVPCQEMUCreator, 'q', 'e', 'm', 'u');
    }

    public static int vpc_calc_checksum(int buf, int size) {
        int res = 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, size) < 0; i++) {
            res += ldu8(buf + i);
        }
        return ~res;
    }

    public static int vpcvhd_seek(int fh, long pos) {
        long fpos = 0;
        fpos = pos;
        if (fpos != pos) {
            return Common_h.FAILURE;
        }
        return Dosio.file_seek(fh, fpos, 0) == fpos ? Common_h.SUCCESS : Common_h.FAILURE;
    }

    public static int vpcvhd_read_at(int fh, long pos, int buf, int size) {
        if (vpcvhd_seek(fh, pos) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        return Dosio.file_read(fh, buf, size) == size ? Common_h.SUCCESS : Common_h.FAILURE;
    }

    public static int vpcvhd_write_at(int fh, long pos, int buf, int size) {
        if (vpcvhd_seek(fh, pos) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        return Dosio.file_write(fh, buf, size) == size ? Common_h.SUCCESS : Common_h.FAILURE;
    }

    public static int vpcvhd_write_zero(int fh, long pos, long size) {
        final int fp = enter(4096);
        final int zero = fp + 0;
        Libc.memset(zero, 0, 4096);
        if (vpcvhd_seek(fh, pos) != Common_h.SUCCESS) {
            leave(fp + 4096);
            return Common_h.FAILURE;
        }
        while (size != 0L) {
            int wsize = 0;
            wsize = Long.compareUnsigned(size, 4096L) > 0 ? 4096 : (int) size;
            if (Dosio.file_write(fh, zero, wsize) != wsize) {
                leave(fp + 4096);
                return Common_h.FAILURE;
            }
            size -= wsize & 0xffffffffL;
        }
        leave(fp + 4096);
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_sync(int fh) {
        return Dosio.file_sync(fh) == 0 ? Common_h.SUCCESS : Common_h.FAILURE;
    }

    /**
     * File I/Oエラーが起こったら安全のため書き込みを停止する
     */
    public static int vpcvhd_dynamic_write_error(int vhd) {
        st8(vhd + VPCVHDDYNAMIC.write_failed, 1);
        return Common_h.FAILURE;
    }

    public static int vpcvhd_ranges_overlap(long apos, long asize, long bpos, long bsize) {
        long aend = 0;
        long bend = 0;
        aend = apos + asize;
        bend = bpos + bsize;
        if (Long.compareUnsigned(aend, apos) < 0 || Long.compareUnsigned(bend, bpos) < 0) {
            return 1;
        }
        return Long.compareUnsigned(apos, bend) < 0 && Long.compareUnsigned(bpos, aend) < 0 ? 1 : 0;
    }

    public static int vpcvhd_compare_bat_entry(int a, int b) {
        int av = 0;
        int bv = 0;
        av = ld32(a);
        bv = ld32(b);
        if (Integer.compareUnsigned(av, bv) < 0) {
            return -1;
        }
        if (Integer.compareUnsigned(av, bv) > 0) {
            return 1;
        }
        return 0;
    }

    /**
     * Footerが正しいか確認
     */
    public static int vpcvhd_validate_footer(int footer, int flen) {
        int checksum = 0;
        int mychecksum = 0;
        if (flen != VPCVHDFOOTER.SIZEOF && flen != VPCVHDFOOTER.SIZEOF - 1) {
            return Common_h.FAILURE;
        }
        if (Libc.memcmp(footer + VPCVHDFOOTER.Cookie, CookieVPCVHDFooter, 8) != 0) {
            return Common_h.FAILURE;
        }
        checksum = ldu8(footer + VPCVHDFOOTER.CheckSum + 3) | ldu8(footer + VPCVHDFOOTER.CheckSum + 2) << 8 | ldu8(footer + VPCVHDFOOTER.CheckSum + 1) << 16 | ldu8(footer + VPCVHDFOOTER.CheckSum) << 24;
        st8(footer + VPCVHDFOOTER.CheckSum + 3, 0);
        st8(footer + VPCVHDFOOTER.CheckSum + 2, 0 >> 8);
        st8(footer + VPCVHDFOOTER.CheckSum + 1, 0 >> 16);
        st8(footer + VPCVHDFOOTER.CheckSum, 0 >> 24);
        mychecksum = vpc_calc_checksum(footer, flen);
        st8(footer + VPCVHDFOOTER.CheckSum + 3, checksum & 0xff);
        st8(footer + VPCVHDFOOTER.CheckSum + 2, checksum >>> 8 & 0xff);
        st8(footer + VPCVHDFOOTER.CheckSum + 1, checksum >>> 16 & 0xff);
        st8(footer + VPCVHDFOOTER.CheckSum, checksum >>> 24);
        if (mychecksum != checksum) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_read_footer_at(int fh, long pos, int footer) {
        Libc.memset(footer, 0, VPCVHDFOOTER.SIZEOF);
        if (vpcvhd_read_at(fh, pos, footer, VPCVHDFOOTER.SIZEOF) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        return vpcvhd_validate_footer(footer, VPCVHDFOOTER.SIZEOF);
    }

    public static int vpcvhd_read_footer(int fh, int footer, int footer_pos, int footer_len, int file_len) {
        long vhdlen = 0;
        long readlen = 0;
        int flen = 0;
        int i = 0;
        flen = VPCVHDFOOTER.SIZEOF;
        Libc.memset(footer, 0, VPCVHDFOOTER.SIZEOF);
        vhdlen = Dosio.file_seek(fh, 0L, 2);
        if (vhdlen == (long) (-1) || vhdlen < (flen & 0xffffffffL)) {
            return Common_h.FAILURE;
        }
        if (Dosio.file_seek(fh, vhdlen - (flen & 0xffffffffL), 0) != vhdlen - (flen & 0xffffffffL)) {
            return Common_h.FAILURE;
        }
        readlen = Dosio.file_read(fh, footer, 8) & 0xffffffffL;
        if (readlen != 8L) {
            return Common_h.FAILURE;
        }
        if (Libc.memcmp(footer + VPCVHDFOOTER.Cookie, CookieVPCVHDFooter, 8) != 0) {
            for (i = 0; Integer.compareUnsigned(i, 8 - 1) < 0; i++) {
                st8(footer + VPCVHDFOOTER.Cookie + i, ldu8(footer + VPCVHDFOOTER.Cookie + (i + 1)));
            }
            if (Dosio.file_read(fh, footer + VPCVHDFOOTER.Cookie + 7, 1) != 1) {
                return Common_h.FAILURE;
            }
            flen--;
        }
        if (Libc.memcmp(footer + VPCVHDFOOTER.Cookie, CookieVPCVHDFooter, 8) != 0) {
            return Common_h.FAILURE;
        }
        readlen = Dosio.file_read(fh, footer + 8, flen - 8) & 0xffffffffL;
        if (readlen != (flen - 8 & 0xffffffffL)) {
            return Common_h.FAILURE;
        }
        if (vpcvhd_validate_footer(footer, flen) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        st64(footer_pos, vhdlen - (flen & 0xffffffffL));
        st32(footer_len, flen);
        st64(file_len, vhdlen);
        return Common_h.SUCCESS;
    }

    /**
     * Footerが壊れていた場合に先頭にあるバックアップから復元
     */
    public static int vpcvhd_recover_dynamic_footer(int fh, int footer, int footer_pos, int footer_len, int file_len) {
        final int fp = enter(1024);
        final int leading = fp + 0;
        final int candidate_footer = fp + 512;
        long vhdlen = 0;
        long candidate = 0;
        int i = 0;
        vhdlen = Dosio.file_seek(fh, 0L, 2);
        if (vhdlen == (long) (-1) || vhdlen < (long) (512 * 2)) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        if (vpcvhd_read_footer_at(fh, 0L, leading) != Common_h.SUCCESS) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        if ((ldu8(leading + VPCVHDFOOTER.FileFormatVersion + 3) | ldu8(leading + VPCVHDFOOTER.FileFormatVersion + 2) << 8 | ldu8(leading + VPCVHDFOOTER.FileFormatVersion + 1) << 16 | ldu8(leading + VPCVHDFOOTER.FileFormatVersion) << 24) != 0x00010000 || (ldu8(leading + VPCVHDFOOTER.DiskType + 3) | ldu8(leading + VPCVHDFOOTER.DiskType + 2) << 8 | ldu8(leading + VPCVHDFOOTER.DiskType + 1) << 16 | ldu8(leading + VPCVHDFOOTER.DiskType) << 24) != Hdd_vpc_h.VPCVHD_DISK_DYNAMIC || ((long) ldu8(leading + VPCVHDFOOTER.DataOffset + 7) | (long) ldu8(leading + VPCVHDFOOTER.DataOffset + 6) << 8 | (long) ldu8(leading + VPCVHDFOOTER.DataOffset + 5) << 16 | (long) ldu8(leading + VPCVHDFOOTER.DataOffset + 4) << 24 | (long) ldu8(leading + VPCVHDFOOTER.DataOffset + 3) << 32 | (long) ldu8(leading + VPCVHDFOOTER.DataOffset + 2) << 40 | (long) ldu8(leading + VPCVHDFOOTER.DataOffset + 1) << 48 | (long) ldu8(leading + VPCVHDFOOTER.DataOffset) << 56) == -1L) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        candidate = vhdlen - (long) VPCVHDFOOTER.SIZEOF & ~(512L - 1L);
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            if (Long.compareUnsigned(candidate, 512L) < 0) {
                break;
            }
            if (vpcvhd_read_footer_at(fh, candidate, candidate_footer) == Common_h.SUCCESS && Libc.memcmp(candidate_footer, leading, VPCVHDFOOTER.SIZEOF) == 0) {
                Libc.memcpy(footer, leading, VPCVHDFOOTER.SIZEOF);
                st64(footer_pos, candidate);
                st32(footer_len, VPCVHDFOOTER.SIZEOF);
                st64(file_len, vhdlen);
                leave(fp + 1024);
                return Common_h.SUCCESS;
            }
            candidate -= 512L;
        }
        leave(fp + 1024);
        return Common_h.FAILURE;
    }

    /**
     * Footerの読み取り　もし末尾のものが壊れていたら先頭のバックアップから復元を試みる
     */
    public static int vpcvhd_read_footer_recover(int fh, int footer, int footer_pos, int footer_len, int file_len, int recovered) {
        st8(recovered, 0);
        if (vpcvhd_read_footer(fh, footer, footer_pos, footer_len, file_len) == Common_h.SUCCESS) {
            return Common_h.SUCCESS;
        }
        if (vpcvhd_recover_dynamic_footer(fh, footer, footer_pos, footer_len, file_len) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        st8(recovered, 1);
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_dynamic_flush_bitmap(int vhd) {
        long block_pos = 0;
        int entry = 0;
        if (ldu8(vhd + VPCVHDDYNAMIC.bitmap_dirty) == 0) {
            return Common_h.SUCCESS;
        }
        if (ldu8(vhd + VPCVHDDYNAMIC.write_failed) != 0) {
            return Common_h.FAILURE;
        }
        if (ld32(vhd + VPCVHDDYNAMIC.bitmap_block) == 0xffffffff || Integer.compareUnsigned(ld32(vhd + VPCVHDDYNAMIC.bitmap_block), ld32(vhd + VPCVHDDYNAMIC.bat_entries)) >= 0) {
            return vpcvhd_dynamic_write_error(vhd);
        }
        entry = ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + ld32(vhd + VPCVHDDYNAMIC.bitmap_block) * 4);
        if (entry == 0xffffffff) {
            return vpcvhd_dynamic_write_error(vhd);
        }
        block_pos = (entry & 0xffffffffL) * 512L;
        if (Long.compareUnsigned(block_pos, ld64(vhd + VPCVHDDYNAMIC.footer_pos)) >= 0 || Long.compareUnsigned((ld32(vhd + VPCVHDDYNAMIC.bitmap_size) & 0xffffffffL) + (ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL), ld64(vhd + VPCVHDDYNAMIC.footer_pos) - block_pos) > 0) {
            return vpcvhd_dynamic_write_error(vhd);
        }
        if (vpcvhd_sync(ld32(vhd + VPCVHDDYNAMIC.fh)) != Common_h.SUCCESS) {
            return vpcvhd_dynamic_write_error(vhd);
        }
        if (vpcvhd_write_at(ld32(vhd + VPCVHDDYNAMIC.fh), block_pos, ld32(vhd + VPCVHDDYNAMIC.bitmap), ld32(vhd + VPCVHDDYNAMIC.bitmap_size)) != Common_h.SUCCESS) {
            return vpcvhd_dynamic_write_error(vhd);
        }
        st8(vhd + VPCVHDDYNAMIC.bitmap_dirty, 0);
        return Common_h.SUCCESS;
    }

    public static void vpcvhd_dynamic_free(int vhd) {
        if (vhd == 0) {
            return;
        }
        if (ld32(vhd + VPCVHDDYNAMIC.fh) != 0) {
            if (ldu8(vhd + VPCVHDDYNAMIC.write_failed) == 0) {
                if (vpcvhd_dynamic_flush_bitmap(vhd) != Common_h.SUCCESS || vpcvhd_sync(ld32(vhd + VPCVHDDYNAMIC.fh)) != Common_h.SUCCESS) {
                }
            }
            Dosio.file_close(ld32(vhd + VPCVHDDYNAMIC.fh));
        }
        if (ld32(vhd + VPCVHDDYNAMIC.bat) != 0) {
            Libc.free(ld32(vhd + VPCVHDDYNAMIC.bat));
        }
        if (ld32(vhd + VPCVHDDYNAMIC.bitmap) != 0) {
            Libc.free(ld32(vhd + VPCVHDDYNAMIC.bitmap));
        }
        Libc.free(vhd);
    }

    public static int vpcvhd_dynamic_load_bitmap(int vhd, int block) {
        long block_pos = 0;
        int entry = 0;
        if (ld32(vhd + VPCVHDDYNAMIC.bitmap_block) == block) {
            return Common_h.SUCCESS;
        }
        if (ldu8(vhd + VPCVHDDYNAMIC.bitmap_dirty) != 0 && vpcvhd_dynamic_flush_bitmap(vhd) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        if (Integer.compareUnsigned(block, ld32(vhd + VPCVHDDYNAMIC.bat_entries)) >= 0) {
            return Common_h.FAILURE;
        }
        entry = ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + block * 4);
        if (entry == 0xffffffff) {
            return Common_h.FAILURE;
        }
        block_pos = (entry & 0xffffffffL) * 512L;
        if (Long.compareUnsigned(block_pos, ld64(vhd + VPCVHDDYNAMIC.footer_pos)) >= 0 || Long.compareUnsigned((ld32(vhd + VPCVHDDYNAMIC.bitmap_size) & 0xffffffffL) + (ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL), ld64(vhd + VPCVHDDYNAMIC.footer_pos) - block_pos) > 0) {
            return Common_h.FAILURE;
        }
        if (vpcvhd_read_at(ld32(vhd + VPCVHDDYNAMIC.fh), block_pos, ld32(vhd + VPCVHDDYNAMIC.bitmap), ld32(vhd + VPCVHDDYNAMIC.bitmap_size)) != Common_h.SUCCESS) {
            return Common_h.FAILURE;
        }
        st32(vhd + VPCVHDDYNAMIC.bitmap_block, block);
        st8(vhd + VPCVHDDYNAMIC.bitmap_dirty, 0);
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_dynamic_allocate_block(int vhd, int block) {
        final int fp = enter(16);
        long block_pos = 0;
        long new_footer_pos = 0;
        long new_file_len = 0;
        long old_file_len = 0;
        long alloc_size = 0;
        int bat_entry = 0;
        final int be_entry = fp + 0;
        long actual_len = 0;
        if (ldu8(vhd + VPCVHDDYNAMIC.write_failed) != 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        if (Integer.compareUnsigned(block, ld32(vhd + VPCVHDDYNAMIC.bat_entries)) >= 0 || ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + block * 4) != 0xffffffff) {
            return leave(fp + 16, Integer.compareUnsigned(block, ld32(vhd + VPCVHDDYNAMIC.bat_entries)) < 0 ? Common_h.SUCCESS : Common_h.FAILURE);
        }
        if (ldu8(vhd + VPCVHDDYNAMIC.bitmap_dirty) != 0 && vpcvhd_dynamic_flush_bitmap(vhd) != Common_h.SUCCESS) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        block_pos = ld64(vhd + VPCVHDDYNAMIC.footer_pos);
        if ((block_pos & (long) (512 - 1)) != 0L) {
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        if (Long.divideUnsigned(block_pos, 512L) >= (0xffffffff & 0xffffffffL)) {
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        alloc_size = (ld32(vhd + VPCVHDDYNAMIC.bitmap_size) & 0xffffffffL) + (ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL);
        new_footer_pos = block_pos + alloc_size;
        new_file_len = new_footer_pos + (ld32(vhd + VPCVHDDYNAMIC.footer_len) & 0xffffffffL);
        old_file_len = block_pos + (ld32(vhd + VPCVHDDYNAMIC.footer_len) & 0xffffffffL);
        if (Long.compareUnsigned(new_footer_pos, block_pos) < 0 || Long.compareUnsigned(new_file_len, new_footer_pos) < 0 || new_footer_pos != new_footer_pos || new_file_len != new_file_len || old_file_len != old_file_len) {
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        actual_len = Dosio.file_seek(ld32(vhd + VPCVHDDYNAMIC.fh), 0L, 2);
        if (actual_len < 0L || actual_len != old_file_len) {
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        // 破損時に回復不能になるのを避けるために、容量拡張書き込みは以下の順にすること
        //   1. 末尾に新しいFooterを追加書き込み
        //   2. 新しく増えた領域をゼロクリア（旧Footerの消去）
        //   3. ファイルシステム同期（書き込みを確実に完了させる）
        //   4. BATエントリを更新
        if (vpcvhd_write_at(ld32(vhd + VPCVHDDYNAMIC.fh), new_footer_pos, vhd + VPCVHDDYNAMIC.footer, ld32(vhd + VPCVHDDYNAMIC.footer_len)) != Common_h.SUCCESS || vpcvhd_sync(ld32(vhd + VPCVHDDYNAMIC.fh)) != Common_h.SUCCESS) {
            // Old trailing footer is still intact; best-effort rollback of extension.
            if (Dosio.file_setsize(ld32(vhd + VPCVHDDYNAMIC.fh), old_file_len) == 0) {
                vpcvhd_sync(ld32(vhd + VPCVHDDYNAMIC.fh));
            }
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        st64(vhd + VPCVHDDYNAMIC.footer_pos, new_footer_pos);
        if (vpcvhd_write_zero(ld32(vhd + VPCVHDDYNAMIC.fh), block_pos, alloc_size) != Common_h.SUCCESS || vpcvhd_sync(ld32(vhd + VPCVHDDYNAMIC.fh)) != Common_h.SUCCESS) {
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        bat_entry = (int) Long.divideUnsigned(block_pos, 512L);
        st8(be_entry + 3, bat_entry & 0xff);
        st8(be_entry + 2, bat_entry >>> 8 & 0xff);
        st8(be_entry + 1, bat_entry >>> 16 & 0xff);
        st8(be_entry, bat_entry >>> 24);
        if (vpcvhd_write_at(ld32(vhd + VPCVHDDYNAMIC.fh), ld64(vhd + VPCVHDDYNAMIC.table_offset) + (block & 0xffffffffL) * 4L, be_entry, 4) != Common_h.SUCCESS) {
            return leave(fp + 16, vpcvhd_dynamic_write_error(vhd));
        }
        st32(ld32(vhd + VPCVHDDYNAMIC.bat) + block * 4, bat_entry);
        Libc.memset(ld32(vhd + VPCVHDDYNAMIC.bitmap), 0, ld32(vhd + VPCVHDDYNAMIC.bitmap_size));
        st32(vhd + VPCVHDDYNAMIC.bitmap_block, block);
        st8(vhd + VPCVHDDYNAMIC.bitmap_dirty, 0);
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_dynamic_read_bytes(int vhd, long pos, int buf, int size) {
        while (size != 0) {
            int block = 0;
            int block_ofs = 0;
            int sector = 0;
            int sector_ofs = 0;
            int chunk = 0;
            int entry = 0;
            long data_pos = 0;
            int mask = 0;
            if (Long.compareUnsigned(pos, ld64(vhd + VPCVHDDYNAMIC.current_size)) >= 0 || Long.compareUnsigned(size & 0xffffffffL, ld64(vhd + VPCVHDDYNAMIC.current_size) - pos) > 0) {
                return Common_h.FAILURE;
            }
            block = (int) Long.divideUnsigned(pos, ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL);
            block_ofs = (int) Long.remainderUnsigned(pos, ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL);
            sector = Integer.divideUnsigned(block_ofs, 512);
            sector_ofs = block_ofs & 512 - 1;
            chunk = Integer.compareUnsigned(size, 512 - sector_ofs) < 0 ? size : 512 - sector_ofs;
            entry = ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + block * 4);
            if (entry == 0xffffffff) {
                Libc.memset(buf, 0, chunk);
            } else {
                if (vpcvhd_dynamic_load_bitmap(vhd, block) != Common_h.SUCCESS) {
                    return Common_h.FAILURE;
                }
                mask = 0x80 >> (sector & 7);
                if ((ldu8(ld32(vhd + VPCVHDDYNAMIC.bitmap) + (sector >>> 3)) & mask) == 0) {
                    Libc.memset(buf, 0, chunk);
                } else {
                    data_pos = (entry & 0xffffffffL) * 512L + (ld32(vhd + VPCVHDDYNAMIC.bitmap_size) & 0xffffffffL) + (sector & 0xffffffffL) * 512L + (sector_ofs & 0xffffffffL);
                    if (vpcvhd_read_at(ld32(vhd + VPCVHDDYNAMIC.fh), data_pos, buf, chunk) != Common_h.SUCCESS) {
                        return Common_h.FAILURE;
                    }
                }
            }
            buf += chunk;
            size -= chunk;
            pos += chunk & 0xffffffffL;
        }
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_dynamic_write_bytes(int vhd, long pos, int buf, int size) {
        final int fp = enter(512);
        final int zero_sector = fp + 0;
        if (ldu8(vhd + VPCVHDDYNAMIC.write_failed) != 0) {
            leave(fp + 512);
            return Common_h.FAILURE;
        }
        Libc.memset(zero_sector, 0, 512);
        while (size != 0) {
            int block = 0;
            int block_ofs = 0;
            int sector = 0;
            int sector_ofs = 0;
            int chunk = 0;
            int entry = 0;
            long block_pos = 0;
            long sector_pos = 0;
            long data_pos = 0;
            int bitmap_byte = 0;
            int mask = 0;
            int sector_present = 0;
            if (Long.compareUnsigned(pos, ld64(vhd + VPCVHDDYNAMIC.current_size)) >= 0 || Long.compareUnsigned(size & 0xffffffffL, ld64(vhd + VPCVHDDYNAMIC.current_size) - pos) > 0) {
                leave(fp + 512);
                return Common_h.FAILURE;
            }
            block = (int) Long.divideUnsigned(pos, ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL);
            block_ofs = (int) Long.remainderUnsigned(pos, ld32(vhd + VPCVHDDYNAMIC.block_size) & 0xffffffffL);
            sector = Integer.divideUnsigned(block_ofs, 512);
            sector_ofs = block_ofs & 512 - 1;
            chunk = Integer.compareUnsigned(size, 512 - sector_ofs) < 0 ? size : 512 - sector_ofs;
            if (ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + block * 4) == 0xffffffff) {
                if (vpcvhd_dynamic_allocate_block(vhd, block) != Common_h.SUCCESS) {
                    leave(fp + 512);
                    return Common_h.FAILURE;
                }
            }
            entry = ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + block * 4);
            if (vpcvhd_dynamic_load_bitmap(vhd, block) != Common_h.SUCCESS) {
                return leave(fp + 512, vpcvhd_dynamic_write_error(vhd));
            }
            bitmap_byte = sector >>> 3;
            // Sector 0 -> byte 0 bit 7, Sector 1 -> byte 0 bit 6, ...
            mask = 0x80 >> (sector & 7);
            sector_present = (ldu8(ld32(vhd + VPCVHDDYNAMIC.bitmap) + bitmap_byte) & mask) != 0 ? 1 : 0;
            block_pos = (entry & 0xffffffffL) * 512L;
            sector_pos = block_pos + (ld32(vhd + VPCVHDDYNAMIC.bitmap_size) & 0xffffffffL) + (sector & 0xffffffffL) * 512L;
            data_pos = sector_pos + (sector_ofs & 0xffffffffL);
            if (sector_present == 0 && (sector_ofs != 0 || chunk != 512)) {
                if (vpcvhd_write_at(ld32(vhd + VPCVHDDYNAMIC.fh), sector_pos, zero_sector, 512) != Common_h.SUCCESS) {
                    return leave(fp + 512, vpcvhd_dynamic_write_error(vhd));
                }
            }
            if (vpcvhd_write_at(ld32(vhd + VPCVHDDYNAMIC.fh), data_pos, buf, chunk) != Common_h.SUCCESS) {
                return leave(fp + 512, vpcvhd_dynamic_write_error(vhd));
            }
            if (sector_present == 0) {
                st8(ld32(vhd + VPCVHDDYNAMIC.bitmap) + bitmap_byte, ldu8(ld32(vhd + VPCVHDDYNAMIC.bitmap) + bitmap_byte) | mask);
                st8(vhd + VPCVHDDYNAMIC.bitmap_dirty, 1);
            }
            buf += chunk;
            size -= chunk;
            pos += chunk & 0xffffffffL;
        }
        leave(fp + 512);
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_dynamic_open_file(int fh, int footer, long footer_pos, int footer_len, long file_len, int footer_recovered) {
        final int fp = enter(1024);
        int vhd = 0;
        final int ddh = fp + 0;
        long data_offset = 0;
        long header_end = 0;
        long table_offset = 0;
        long table_bytes64 = 0;
        long table_region_size = 0;
        long table_end = 0;
        long current_size = 0;
        long required_blocks = 0;
        long bat_bytes64 = 0;
        long alloc_size = 0;
        long block_span_sectors = 0;
        int header_version = 0;
        int max_entries = 0;
        int block_size = 0;
        int sectors_per_block = 0;
        int bitmap_bytes = 0;
        int bitmap_size = 0;
        int checksum = 0;
        int mychecksum = 0;
        int raw_bat = 0;
        int allocated_count = 0;
        int i = 0;
        if (footer_pos < 0L) {
            leave(fp + 1024);
            return 0;
        }
        data_offset = (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 7) | (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 6) << 8 | (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 5) << 16 | (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 4) << 24 | (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 3) << 32 | (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 2) << 40 | (long) ldu8(footer + VPCVHDFOOTER.DataOffset + 1) << 48 | (long) ldu8(footer + VPCVHDFOOTER.DataOffset) << 56;
        current_size = (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 7) | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 6) << 8 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 5) << 16 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 4) << 24 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 3) << 32 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 2) << 40 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize + 1) << 48 | (long) ldu8(footer + VPCVHDFOOTER.CurrentSize) << 56;
        if (data_offset == -1L || current_size == 0L || (current_size & (long) (512 - 1)) != 0L) {
            leave(fp + 1024);
            return 0;
        }
        if ((data_offset & (long) (512 - 1)) != 0L) {
            leave(fp + 1024);
            return 0;
        }
        header_end = data_offset + (long) VPCVHDDDH.SIZEOF;
        if (Long.compareUnsigned(header_end, data_offset) < 0 || Long.compareUnsigned(header_end, footer_pos) > 0) {
            leave(fp + 1024);
            return 0;
        }
        if (vpcvhd_read_at(fh, data_offset, ddh, VPCVHDDDH.SIZEOF) != Common_h.SUCCESS) {
            leave(fp + 1024);
            return 0;
        }
        if (Libc.memcmp(ddh + VPCVHDDDH.Cookie, CookieVPCVHDDDH, 8) != 0) {
            leave(fp + 1024);
            return 0;
        }
        checksum = ldu8(ddh + VPCVHDDDH.CheckSum + 3) | ldu8(ddh + VPCVHDDDH.CheckSum + 2) << 8 | ldu8(ddh + VPCVHDDDH.CheckSum + 1) << 16 | ldu8(ddh + VPCVHDDDH.CheckSum) << 24;
        st8(ddh + VPCVHDDDH.CheckSum + 3, 0);
        st8(ddh + VPCVHDDDH.CheckSum + 2, 0 >> 8);
        st8(ddh + VPCVHDDDH.CheckSum + 1, 0 >> 16);
        st8(ddh + VPCVHDDDH.CheckSum, 0 >> 24);
        mychecksum = vpc_calc_checksum(ddh, VPCVHDDDH.SIZEOF);
        st8(ddh + VPCVHDDDH.CheckSum + 3, checksum & 0xff);
        st8(ddh + VPCVHDDDH.CheckSum + 2, checksum >>> 8 & 0xff);
        st8(ddh + VPCVHDDDH.CheckSum + 1, checksum >>> 16 & 0xff);
        st8(ddh + VPCVHDDDH.CheckSum, checksum >>> 24);
        if (mychecksum != checksum) {
            leave(fp + 1024);
            return 0;
        }
        header_version = ldu8(ddh + VPCVHDDDH.HeaderVersion + 3) | ldu8(ddh + VPCVHDDDH.HeaderVersion + 2) << 8 | ldu8(ddh + VPCVHDDDH.HeaderVersion + 1) << 16 | ldu8(ddh + VPCVHDDDH.HeaderVersion) << 24;
        table_offset = (long) ldu8(ddh + VPCVHDDDH.TableOffset + 7) | (long) ldu8(ddh + VPCVHDDDH.TableOffset + 6) << 8 | (long) ldu8(ddh + VPCVHDDDH.TableOffset + 5) << 16 | (long) ldu8(ddh + VPCVHDDDH.TableOffset + 4) << 24 | (long) ldu8(ddh + VPCVHDDDH.TableOffset + 3) << 32 | (long) ldu8(ddh + VPCVHDDDH.TableOffset + 2) << 40 | (long) ldu8(ddh + VPCVHDDDH.TableOffset + 1) << 48 | (long) ldu8(ddh + VPCVHDDDH.TableOffset) << 56;
        max_entries = ldu8(ddh + VPCVHDDDH.MaxTableEntries + 3) | ldu8(ddh + VPCVHDDDH.MaxTableEntries + 2) << 8 | ldu8(ddh + VPCVHDDDH.MaxTableEntries + 1) << 16 | ldu8(ddh + VPCVHDDDH.MaxTableEntries) << 24;
        block_size = ldu8(ddh + VPCVHDDDH.BlockSize + 3) | ldu8(ddh + VPCVHDDDH.BlockSize + 2) << 8 | ldu8(ddh + VPCVHDDDH.BlockSize + 1) << 16 | ldu8(ddh + VPCVHDDDH.BlockSize) << 24;
        if (header_version != 0x00010000 || max_entries == 0 || Integer.compareUnsigned(block_size, 512) < 0 || (block_size & 512 - 1) != 0 || (block_size & block_size - 1) != 0 || (table_offset & (long) (512 - 1)) != 0L) {
            leave(fp + 1024);
            return 0;
        }
        sectors_per_block = Integer.divideUnsigned(block_size, 512);
        if (sectors_per_block == 0 || (sectors_per_block & sectors_per_block - 1) != 0) {
            leave(fp + 1024);
            return 0;
        }
        bitmap_bytes = sectors_per_block + 7 >>> 3;
        bitmap_size = bitmap_bytes + 512 - 1 & ~(512 - 1);
        if (Integer.compareUnsigned(bitmap_size, bitmap_bytes) < 0) {
            leave(fp + 1024);
            return 0;
        }
        required_blocks = Long.divideUnsigned(current_size, block_size & 0xffffffffL);
        if (Long.remainderUnsigned(current_size, block_size & 0xffffffffL) != 0L) {
            required_blocks++;
        }
        if (required_blocks == 0L || Long.compareUnsigned(required_blocks, max_entries & 0xffffffffL) > 0 || Long.compareUnsigned(required_blocks, 0xffffffff & 0xffffffffL) > 0) {
            leave(fp + 1024);
            return 0;
        }
        table_bytes64 = (max_entries & 0xffffffffL) * 4L;
        if (Long.compareUnsigned(table_bytes64 + 512L - 1L, table_bytes64) < 0) {
            leave(fp + 1024);
            return 0;
        }
        table_region_size = table_bytes64 + 512L - 1L & ~(512L - 1L);
        table_end = table_offset + table_region_size;
        if (Long.compareUnsigned(table_end, table_offset) < 0 || Long.compareUnsigned(table_offset, footer_pos) >= 0 || Long.compareUnsigned(table_end, footer_pos) > 0) {
            leave(fp + 1024);
            return 0;
        }
        if (vpcvhd_ranges_overlap(data_offset, (long) VPCVHDDDH.SIZEOF, 0L, 512L) != 0 || vpcvhd_ranges_overlap(table_offset, table_region_size, 0L, 512L) != 0 || vpcvhd_ranges_overlap(data_offset, (long) VPCVHDDDH.SIZEOF, table_offset, table_region_size) != 0) {
            leave(fp + 1024);
            return 0;
        }
        bat_bytes64 = required_blocks * 4L;
        if (Long.compareUnsigned(bat_bytes64, 0xffffffff & 0xffffffffL) > 0 || Long.compareUnsigned(bat_bytes64, table_region_size) > 0 || Long.compareUnsigned(bat_bytes64, 0xffffffff & 0xffffffffL) > 0) {
            leave(fp + 1024);
            return 0;
        }
        alloc_size = (bitmap_size & 0xffffffffL) + (block_size & 0xffffffffL);
        if (Long.compareUnsigned(alloc_size, bitmap_size & 0xffffffffL) < 0 || (alloc_size & (long) (512 - 1)) != 0L) {
            leave(fp + 1024);
            return 0;
        }
        block_span_sectors = Long.divideUnsigned(alloc_size, 512L);
        if (block_span_sectors == 0L || Long.compareUnsigned(block_span_sectors, 0xffffffff & 0xffffffffL) >= 0) {
            leave(fp + 1024);
            return 0;
        }
        vhd = Libc.malloc(VPCVHDDYNAMIC.SIZEOF);
        if (vhd == 0) {
            leave(fp + 1024);
            return 0;
        }
        Libc.memset(vhd, 0, VPCVHDDYNAMIC.SIZEOF);
        st32(vhd + VPCVHDDYNAMIC.fh, 0);
        st32(vhd + VPCVHDDYNAMIC.bat_entries, (int) required_blocks);
        st32(vhd + VPCVHDDYNAMIC.bat, Libc.malloc((int) bat_bytes64));
        st32(vhd + VPCVHDDYNAMIC.bitmap, Libc.malloc(bitmap_size));
        raw_bat = Libc.malloc((int) bat_bytes64);
        if (ld32(vhd + VPCVHDDYNAMIC.bat) == 0 || ld32(vhd + VPCVHDDYNAMIC.bitmap) == 0 || raw_bat == 0) {
            if (raw_bat != 0) {
                Libc.free(raw_bat);
            }
            vpcvhd_dynamic_free(vhd);
            leave(fp + 1024);
            return 0;
        }
        if (vpcvhd_read_at(fh, table_offset, raw_bat, (int) bat_bytes64) != Common_h.SUCCESS) {
            Libc.free(raw_bat);
            vpcvhd_dynamic_free(vhd);
            leave(fp + 1024);
            return 0;
        }
        for (i = 0; Integer.compareUnsigned(i, ld32(vhd + VPCVHDDYNAMIC.bat_entries)) < 0; i++) {
            st32(ld32(vhd + VPCVHDDYNAMIC.bat) + i * 4, ldu8(raw_bat + i * 4 + 3) | ldu8(raw_bat + i * 4 + 2) << 8 | ldu8(raw_bat + i * 4 + 1) << 16 | ldu8(raw_bat + i * 4) << 24);
        }
        allocated_count = 0;
        for (i = 0; Integer.compareUnsigned(i, ld32(vhd + VPCVHDDYNAMIC.bat_entries)) < 0; i++) {
            long block_pos = 0;
            long block_end = 0;
            if (ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + i * 4) == 0xffffffff) {
                continue;
            }
            block_pos = (ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + i * 4) & 0xffffffffL) * 512L;
            block_end = block_pos + alloc_size;
            if (Long.compareUnsigned(block_end, block_pos) < 0 || Long.compareUnsigned(block_end, footer_pos) > 0 || vpcvhd_ranges_overlap(block_pos, alloc_size, 0L, 512L) != 0 || vpcvhd_ranges_overlap(block_pos, alloc_size, data_offset, (long) VPCVHDDDH.SIZEOF) != 0 || vpcvhd_ranges_overlap(block_pos, alloc_size, table_offset, table_region_size) != 0) {
                Libc.free(raw_bat);
                vpcvhd_dynamic_free(vhd);
                leave(fp + 1024);
                return 0;
            }
            st32(raw_bat + allocated_count++ * 4, ld32(ld32(vhd + VPCVHDDYNAMIC.bat) + i * 4));
        }
        if (Integer.compareUnsigned(allocated_count, 1) > 0) {
            int sorted = 0;
            sorted = raw_bat;
            Libc.qsort(sorted, allocated_count, 4, fp_vpcvhd_compare_bat_entry);
            for (i = 1; Integer.compareUnsigned(i, allocated_count) < 0; i++) {
                if (Long.compareUnsigned(ld32(sorted + i * 4) & 0xffffffffL, (ld32(sorted + (i - 1) * 4) & 0xffffffffL) + block_span_sectors) < 0) {
                    Libc.free(raw_bat);
                    vpcvhd_dynamic_free(vhd);
                    leave(fp + 1024);
                    return 0;
                }
            }
        }
        Libc.free(raw_bat);
        Libc.memcpy(vhd + VPCVHDDYNAMIC.footer, footer, VPCVHDFOOTER.SIZEOF);
        st64(vhd + VPCVHDDYNAMIC.footer_pos, footer_pos);
        st32(vhd + VPCVHDDYNAMIC.footer_len, footer_len);
        st64(vhd + VPCVHDDYNAMIC.current_size, current_size);
        st64(vhd + VPCVHDDYNAMIC.table_offset, table_offset);
        st32(vhd + VPCVHDDYNAMIC.block_size, block_size);
        st32(vhd + VPCVHDDYNAMIC.sectors_per_block, sectors_per_block);
        st32(vhd + VPCVHDDYNAMIC.bitmap_size, bitmap_size);
        st32(vhd + VPCVHDDYNAMIC.bitmap_block, 0xffffffff);
        st8(vhd + VPCVHDDYNAMIC.bitmap_dirty, 0);
        st8(vhd + VPCVHDDYNAMIC.write_failed, 0);
        st32(vhd + VPCVHDDYNAMIC.fh, fh);
        if (footer_recovered != 0 && Long.compareUnsigned(file_len, footer_pos + (footer_len & 0xffffffffL)) > 0) {
            long recovered_len = 0;
            recovered_len = footer_pos + (footer_len & 0xffffffffL);
            if (recovered_len != recovered_len || Dosio.file_setsize(fh, recovered_len) != 0 || vpcvhd_sync(fh) != Common_h.SUCCESS) {
                st8(vhd + VPCVHDDYNAMIC.write_failed, 1);
            } else {
            }
        }
        leave(fp + 1024);
        return vhd;
    }

    public static int vpcvhd_dynamic_reopen(int sxsi) {
        final int fp = enter(544);
        int fh = 0;
        final int footer = fp + 0;
        final int footer_pos_p = fp + 512;
        final int file_len_p = fp + 520;
        final int footer_len_p = fp + 528;
        final int footer_recovered_p = fp + 532;
        int vhd = 0;
        fh = Dosio.file_open(sxsi + _SXSIDEV.fname);
        if (fh == 0) {
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        if (vpcvhd_read_footer_recover(fh, footer, footer_pos_p, footer_len_p, file_len_p, footer_recovered_p) != Common_h.SUCCESS) {
            Dosio.file_close(fh);
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        if ((ldu8(footer + VPCVHDFOOTER.FileFormatVersion + 3) | ldu8(footer + VPCVHDFOOTER.FileFormatVersion + 2) << 8 | ldu8(footer + VPCVHDFOOTER.FileFormatVersion + 1) << 16 | ldu8(footer + VPCVHDFOOTER.FileFormatVersion) << 24) != 0x00010000 || (ldu8(footer + VPCVHDFOOTER.DiskType + 3) | ldu8(footer + VPCVHDFOOTER.DiskType + 2) << 8 | ldu8(footer + VPCVHDFOOTER.DiskType + 1) << 16 | ldu8(footer + VPCVHDFOOTER.DiskType) << 24) != Hdd_vpc_h.VPCVHD_DISK_DYNAMIC) {
            Dosio.file_close(fh);
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        vhd = vpcvhd_dynamic_open_file(fh, footer, ld64(footer_pos_p), ld32(footer_len_p), ld64(file_len_p), ldu8(footer_recovered_p));
        if (vhd == 0) {
            Dosio.file_close(fh);
            leave(fp + 544);
            return Common_h.FAILURE;
        }
        st32(sxsi + _SXSIDEV.hdl, vhd);
        leave(fp + 544);
        return Common_h.SUCCESS;
    }

    public static int vpcvhd_dynamic_read(int sxsi, long pos, int buf, int size) {
        int vhd = 0;
        long byte_pos = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || Long.compareUnsigned(pos, ld64(sxsi + _SXSIDEV.totals)) >= 0) {
            return 0x40;
        }
        vhd = ld32(sxsi + _SXSIDEV.hdl);
        if (vhd == 0) {
            return 0x60;
        }
        byte_pos = pos * (long) ldu16(sxsi + _SXSIDEV.size);
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - size);
        return vpcvhd_dynamic_read_bytes(vhd, byte_pos, buf, size) == Common_h.SUCCESS ? 0x00 : 0xd0;
    }

    public static int vpcvhd_dynamic_write(int sxsi, long pos, int buf, int size) {
        int vhd = 0;
        long byte_pos = 0;
        if (Sxsi.sxsi_prepare(sxsi) != Common_h.SUCCESS) {
            return 0x60;
        }
        if (pos < 0L || Long.compareUnsigned(pos, ld64(sxsi + _SXSIDEV.totals)) >= 0) {
            return 0x40;
        }
        vhd = ld32(sxsi + _SXSIDEV.hdl);
        if (vhd == 0) {
            return 0x60;
        }
        byte_pos = pos * (long) ldu16(sxsi + _SXSIDEV.size);
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - size);
        return vpcvhd_dynamic_write_bytes(vhd, byte_pos, buf, size) == Common_h.SUCCESS ? 0x00 : 0x70;
    }

    public static int vpcvhd_dynamic_format(int sxsi, long pos) {
        final int fp = enter(512);
        int i = 0;
        final int work = fp + 0;
        int result = 0;
        Libc.memset(work, 0xe5, 512);
        for (i = 0; i < ldu8(sxsi + _SXSIDEV.sectors); i = i + 1 & 0xffff) {
            result = vpcvhd_dynamic_write(sxsi, pos + (long) i, work, ldu16(sxsi + _SXSIDEV.size));
            if (result != 0x00) {
                leave(fp + 512);
                return result;
            }
        }
        leave(fp + 512);
        return 0x00;
    }

    public static void vpcvhd_dynamic_close(int sxsi) {
        int vhd = 0;
        vhd = ld32(sxsi + _SXSIDEV.hdl);
        st32(sxsi + _SXSIDEV.hdl, 0);
        vpcvhd_dynamic_free(vhd);
    }
}
