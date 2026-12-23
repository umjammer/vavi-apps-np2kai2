// ported from np2kai: sound/mamebsd/np2interop.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.cxx.Vector_std;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.OPL3BSD_EX;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct.opl3bsd;
import vavi.apps.np2kai2.struct.ymfm_output_4;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2interop.cpp
 */
@SuppressWarnings("unused")
public final class Np2interop {

    private Np2interop() {}

    public static final int vt_ymfm_interface = alloc(36, 4);
    public static final int vt_chip_wrapper_ymf262 = alloc(36, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(vt_ymfm_interface, Ymfm_h.fp_ymfm_interface_dymfm_interface, Ymfm_h.fp_ymfm_interface_ymfm_sync_mode_write, Ymfm_h.fp_ymfm_interface_ymfm_sync_check_interrupts, Ymfm_h.fp_ymfm_interface_ymfm_set_timer, Ymfm_h.fp_ymfm_interface_ymfm_set_busy_end, Ymfm_h.fp_ymfm_interface_ymfm_is_busy, Ymfm_h.fp_ymfm_interface_ymfm_update_irq, Ymfm_h.fp_ymfm_interface_ymfm_external_read, Ymfm_h.fp_ymfm_interface_ymfm_external_write);
        init32(vt_chip_wrapper_ymf262, Np2ymfm_h.fp_chip_wrapper_ymf262_dchip_wrapper, Ymfm_h.fp_ymfm_interface_ymfm_sync_mode_write, Ymfm_h.fp_ymfm_interface_ymfm_sync_check_interrupts, Ymfm_h.fp_ymfm_interface_ymfm_set_timer, Ymfm_h.fp_ymfm_interface_ymfm_set_busy_end, Ymfm_h.fp_ymfm_interface_ymfm_is_busy, Ymfm_h.fp_ymfm_interface_ymfm_update_irq, Ymfm_h.fp_ymfm_interface_ymfm_external_read, Ymfm_h.fp_ymfm_interface_ymfm_external_write);
    }

    public static int YMF262Init(int clock, int rate) {
        int t1_ = 0;
        int chipbsd = last(t1_ = Libc.calloc(1, opl3bsd.SIZEOF), Np2ymfm_h.opl3bsd_opl3bsd_new(t1_));
        if (chipbsd == 0) {
            return 0;
        }
        // clear
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.clock, clock);
        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.fmrate, Ymfm_opl_h.ymf262_sample_rate(chipcore, clock));
        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.playrate, rate);
        // reset
        Ymfm_opl.ymf262_reset(chipcore);
        return chipbsd;
    }

    public static void YMF262Shutdown(int chipptr) {
        if (chipptr == 0) {
            return;
        }
        int chipbsd = chipptr;
        if (chipbsd != 0) Np2ymfm_h.opl3bsd_dopl3bsd(chipbsd);
        Libc.free(chipbsd);
    }

    public static void YMF262ResetChip(int chipptr, int samplerate) {
        if (chipptr == 0) {
            return;
        }
        int chipbsd = chipptr;
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        Ymfm_opl.ymf262_reset(chipcore);
        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.playrate, samplerate);
        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_addr, 0);
        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timer1, 0);
        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timer2, 0);
        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl, 0);
        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid, ldu8(st8a(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid + 1, 0)));
        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr, ldu8(st8a(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr + 1, 0)));
        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_startclock, ld32(st32a(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_startclock + 4, 0)));
    }

    public static int YMF262Write(int chipptr, int a, int v) {
        if (chipptr == 0) {
            return 0;
        }
        int chipbsd = chipptr;
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        Ymfm_opl.ymf262_write(chipcore, a, v & 0xff);
        // 仮実装タイマー
        if (a == 0) {
            st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_addr, v & 0xff);
        } else if (a == 1) {
            switch (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_addr)) {
            case 2:
                st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timer1, v & 0xff);
                break;
            case 3:
                st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timer2, v & 0xff);
                break;
            case 4:
                if ((v & 0x80) != 0) {
                    // Timer Reset
                    st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid, 0);
                    st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid + 1, 0);
                    st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr, 0);
                    st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr + 1, 0);
                } else {
                    if ((ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl) & 0x01) == 0 && (v & 0x01) != 0) {
                        // Timer1 start
                        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_startclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid, 1);
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr, 0);
                    } else if ((ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl) & 0x01) != 0 && (v & 0x01) == 0) {
                        // Timer1 stop
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid, 0);
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr, 0);
                    }
                    if ((ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl) & 0x02) == 0 && (v & 0x02) != 0) {
                        // Timer2 start
                        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_startclock + 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid + 1, 1);
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr + 1, 0);
                    } else if ((ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl) & 0x02) != 0 && (v & 0x02) == 0) {
                        // Timer2 stop
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid + 1, 0);
                        st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr + 1, 0);
                    }
                }
                st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl, v & ~0x80 & 0xff);
                break;
            default:
                break;
            }
        }
        return Ymfm_opl.ymf262_read_status(chipcore) >> 7;
    }

    public static int YMF262Read(int chipptr, int a) {
        int tmr = 0;
        if (chipptr == 0) {
            return 0;
        }
        int chipbsd = chipptr;
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        // 仮実装タイマー ポートを呼んだときに判定する（割り込み発生などはしない）
        if (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid) != 0 && (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl) & 0x40) == 0) {
            if (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr) != 0) {
                // 再判定不要 割り込みも立てておく
                tmr = tmr | 0xc0;
            } else if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_startclock), Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1000) * (256 - ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timer1)) * 808, 10000)) >= 0) {
                // 時間経過した　分解能は 80.8 usec
                st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr, 1);
                tmr = tmr | 0xc0;
            }
        }
        if (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_valid + 1) != 0 && (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timerctrl) & 0x20) == 0) {
            if (ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr + 1) != 0) {
                // 再判定不要 割り込みも立てておく
                tmr = tmr | 0xa0;
            } else if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_startclock + 4), Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1000) * (256 - ldu8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.reg_timer2)) * 3231, 10000)) >= 0) {
                // 時間経過した　分解能は 323.1 usec
                st8(chipbsd + opl3bsd.m_data + OPL3BSD_EX.timer_intr + 1, 1);
                tmr = tmr | 0xa0;
            }
        }
        return Ymfm_opl.ymf262_read(chipcore, a) & 0x1f | tmr;
    }

    public static int YMF262FlagSave(int chipptr, int dstbuf) {
        final int fp = enter(32);
        if (chipptr == 0) {
            leave(fp + 32);
            return 0;
        }
        int chipbsd = chipptr;
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        // 保存
        final int buffer = fp + 0;
        Vector_std.vector_unsigned_char_vector(buffer);
        final int saver = fp + 12;
        Ymfm_h.ymfm_saved_state_ymfm_saved_state(saver, buffer, 1);
        Ymfm_opl.ymf262_save_restore(chipcore, saver);
        Vector_std.vector_unsigned_char_insert(buffer, Vector_std.vector_unsigned_char_end(buffer), chipbsd + opl3bsd.m_data, chipbsd + opl3bsd.m_data + 1 * OPL3BSD_EX.SIZEOF);
        if (dstbuf != 0) {
            Libc.memcpy(dstbuf, Vector_std.vector_unsigned_char_op_index(buffer, 0), Vector_std.vector_unsigned_char_size(buffer));
        }
        return leave(fp + 32, Vector_std.vector_unsigned_char_size(buffer));
    }

    public static int YMF262FlagLoad(int chipptr, int srcbuf, int size) {
        final int fp = enter(48);
        if (chipptr == 0) {
            leave(fp + 48);
            return 0;
        }
        int chipbsd = chipptr;
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        if (srcbuf == 0) {
            leave(fp + 48);
            return 0;
        }
        // バッファサイズを取得
        final int dummybuffer = fp + 0;
        Vector_std.vector_unsigned_char_vector(dummybuffer);
        final int saver = fp + 12;
        Ymfm_h.ymfm_saved_state_ymfm_saved_state(saver, dummybuffer, 1);
        Ymfm_opl.ymf262_save_restore(chipcore, saver);
        int fmbufsize = Vector_std.vector_unsigned_char_size(dummybuffer);
        Vector_std.vector_unsigned_char_insert(dummybuffer, Vector_std.vector_unsigned_char_end(dummybuffer), chipbsd + opl3bsd.m_data, chipbsd + opl3bsd.m_data + 1 * OPL3BSD_EX.SIZEOF);
        // バッファサイズがあっていなくても通す
        if (size != Vector_std.vector_unsigned_char_size(dummybuffer)) {
            // reset
            Ymfm_opl.ymf262_reset(chipcore);
            // 旧版互換維持用　互換ロード不可なら0を返す
            int ret = Np2compatible.YMF262FlagLoad_NP2REV97(chipbsd, srcbuf, size);
            if (ret != 0) {
                leave(fp + 48);
                return ret;
            }
            return leave(fp + 48, Vector_std.vector_unsigned_char_size(dummybuffer));
        }
        // データ読み取りバッファへ送る
        final int buffer = fp + 20;
        Vector_std.vector_unsigned_char_vector(buffer);
        Vector_std.vector_unsigned_char_insert(buffer, Vector_std.vector_unsigned_char_end(buffer), srcbuf, srcbuf + fmbufsize);
        // 復元実行
        final int restorer = fp + 32;
        Ymfm_h.ymfm_saved_state_ymfm_saved_state(restorer, buffer, 0);
        Ymfm_opl.ymf262_save_restore(chipcore, restorer);
        Libc.memcpy(chipbsd + opl3bsd.m_data, srcbuf + fmbufsize, OPL3BSD_EX.SIZEOF);
        // 再生サンプリングレートはsoundcfgに合わせる
        st32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.playrate, ld32(Sound.soundcfg + SOUNDCFG.rate));
        return leave(fp + 48, Vector_std.vector_unsigned_char_size(dummybuffer));
    }

    public static void YMF262UpdateOne(int chipptr, int buffers, int length) {
        final int fp = enter(16);
        int t1_ = 0;
        if (chipptr == 0) {
            leave(fp + 16);
            return;
        }
        int chipbsd = chipptr;
        int chipcore = Np2ymfm_h.chip_wrapper_ymf262_GetChip(Memory_std.unique_ptr_chip_wrapper_ymf262_op_arrow(chipbsd + opl3bsd.m_chip));
        if (buffers == 0) {
            leave(fp + 16);
            return;
        }
        double fmlengthf = ldf64(chipbsd + opl3bsd.m_data + OPL3BSD_EX.fmcounter_rem) + (double) length * (double) ld32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.fmrate) / (double) ld32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.playrate);
        int fmlength = (int) fmlengthf;
        stf64(chipbsd + opl3bsd.m_data + OPL3BSD_EX.fmcounter_rem, fmlengthf - (double) fmlength);
        if (fmlength > 0) {
            if (fmlength > ld32(chipbsd + opl3bsd.m_outputlen)) {
                if (ld32(chipbsd + opl3bsd.m_output) != 0) {
                    t1_ = ld32(chipbsd + opl3bsd.m_output);
                    Libc.free(t1_);
                }
                st32(chipbsd + opl3bsd.m_outputlen, fmlength);
                st32(chipbsd + opl3bsd.m_output, Libc.calloc(ld32(chipbsd + opl3bsd.m_outputlen), ymfm_output_4.SIZEOF));
            }
            int output = ld32(chipbsd + opl3bsd.m_output);
            if (output == 0) {
                leave(fp + 16);
                return;
            }
            final int hasdata_p = fp + 0;
            st32(hasdata_p, 0);
            Ymfm_opl.ymf262_generate(chipcore, output, fmlength, hasdata_p);
            if (ld32(hasdata_p) != 0) {
                for (int i = 0; i < length; i++) {
                    int srcIndex = (int) ((double) i * (double) ld32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.fmrate) / (double) ld32(chipbsd + opl3bsd.m_data + OPL3BSD_EX.playrate));
                    st16(ld32(buffers) + i * 2, (short) (ld32(output + srcIndex * ymfm_output_4.SIZEOF + ymfm_output_4.data) / 2));
                    st16(ld32(buffers + 4) + i * 2, (short) (ld32(output + srcIndex * ymfm_output_4.SIZEOF + ymfm_output_4.data + 4) / 2));
                    st16(ld32(buffers + 8) + i * 2, (short) (ld32(output + srcIndex * ymfm_output_4.SIZEOF + ymfm_output_4.data + 8) / 2));
                    st16(ld32(buffers + 12) + i * 2, (short) (ld32(output + srcIndex * ymfm_output_4.SIZEOF + ymfm_output_4.data + 12) / 2));
                }
                st16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample, (short) ld32(output + (fmlength - 1) * ymfm_output_4.SIZEOF + ymfm_output_4.data));
                st16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample + 2, (short) ld32(output + (fmlength - 1) * ymfm_output_4.SIZEOF + ymfm_output_4.data + 4));
                st16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample + 4, (short) ld32(output + (fmlength - 1) * ymfm_output_4.SIZEOF + ymfm_output_4.data + 8));
                st16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample + 6, (short) ld32(output + (fmlength - 1) * ymfm_output_4.SIZEOF + ymfm_output_4.data + 12));
            } else {
                Libc.memset(ld32(buffers), 0, 2 * length);
                Libc.memset(ld32(buffers + 4), 0, 2 * length);
                Libc.memset(ld32(buffers + 8), 0, 2 * length);
                Libc.memset(ld32(buffers + 12), 0, 2 * length);
            }
        } else {
            for (int i = 0; i < length; i++) {
                st16(ld32(buffers) + i * 2, (short) (lds16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample) / 2));
                st16(ld32(buffers + 4) + i * 2, (short) (lds16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample + 2) / 2));
                st16(ld32(buffers + 8) + i * 2, (short) (lds16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample + 4) / 2));
                st16(ld32(buffers + 12) + i * 2, (short) (lds16(chipbsd + opl3bsd.m_data + OPL3BSD_EX.lastsample + 6) / 2));
            }
        }
        leave(fp + 16);
    }
}
