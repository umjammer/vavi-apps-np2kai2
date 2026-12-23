// ported from np2kai: io/cgrom.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.font.Font;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._CGROM;
import vavi.apps.np2kai2.struct._CGWINDOW;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cgrom.c
 */
@SuppressWarnings("unused")
public final class Cgrom {

    private Cgrom() {}

    /**
     * ---- I/F
     */
    public static final int cgromoa1 = alloc(32, 4);
    public static final int cgromia1 = alloc(32, 4);

    public static final int fp_cgrom_bind = fn((Fn.V_) Cgrom::cgrom_bind);
    public static final int fp_cgrom_ia9 = fn((Fn.I_I) Cgrom::cgrom_ia9);
    public static final int fp_cgrom_oa1 = fn((Fn.V_II) Cgrom::cgrom_oa1);
    public static final int fp_cgrom_oa3 = fn((Fn.V_II) Cgrom::cgrom_oa3);
    public static final int fp_cgrom_oa5 = fn((Fn.V_II) Cgrom::cgrom_oa5);
    public static final int fp_cgrom_oa9 = fn((Fn.V_II) Cgrom::cgrom_oa9);
    public static final int fp_cgrom_reset = fn((Fn.V_I) Cgrom::cgrom_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(cgromoa1, fp_cgrom_oa1, fp_cgrom_oa3, fp_cgrom_oa5, 0, fp_cgrom_oa9);
        init32(cgromia1, 0, 0, 0, 0, fp_cgrom_ia9);
    }

    public static void cgwindowset(int cr) {
        int low = 0;
        int high = 0;
        int code = 0;
        st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) & ~1);
        low = 0x7fff0;
        if (ldu8(Iocore.grcg + _GRCG.chip) >= 2) {
            if ((ld32(cr + _CGROM.code) & 0xff00) == 0) {
                high = 0x80000 + (ld32(cr + _CGROM.code) << 4);
                if ((ldu8(Iocore.gdc + _GDC.mode1) & 8) == 0) {
                    high += 0x2000;
                }
            } else {
                code = ld32(cr + _CGROM.code) & 0x007f;
                high = (ld32(cr + _CGROM.code) & 0x7f7f) << 4;
                if (code >= 0x56 && code < 0x58) {
                    st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) | 1);
                    high += ld32(cr + _CGROM.lr);
                } else if (code >= 0x09 && code < 0x0c) {
                    // ver0.78
                    if (ld32(cr + _CGROM.lr) != 0) {
                        high = low;
                    }
                } else if (code >= 0x0c && code < 0x10 || code >= 0x58 && code < 0x60) {
                    high += ld32(cr + _CGROM.lr);
                } else {
                    low = high;
                    high += 0x800;
                }
            }
        } else {
            high = low;
        }
        st32(Iocore.cgwindow + _CGWINDOW.low, low);
        st32(Iocore.cgwindow + _CGWINDOW.high, high);
    }

    /**
     * write charactor code low
     */
    public static void cgrom_oa1(int port, int dat) {
        int cr = 0;
        // TRACEOUT(("%.4x:%.2x [%.4x:%.4x]", port, dat, CPU_CS, CPU_IP));
        Font.hf_codeul |= 0x1;
        Font.hf_count = 0;
        cr = Iocore.cgrom;
        st32(cr + _CGROM.code, dat << 8 | ld32(cr + _CGROM.code) & 0xff);
        // High -> Lowまでのクロック数計算
        // Low連続書き込みはLowを採用する
        // 最短時間扱い
        // よりクロック数が少ないHigh -> Lowの順に書き込んでいると思われる
        // Low -> Highまでのクロック数計算
        // High連続書き込みはHighを採用する
        // 最短時間扱い
        // よりクロック数が少ないLow -> Highの順に書き込んでいると思われる
        cgwindowset(cr);
    }

    /**
     * write charactor code high
     */
    public static void cgrom_oa3(int port, int dat) {
        int cr = 0;
        // TRACEOUT(("%.4x:%.2x [%.4x:%.4x]", port, dat, CPU_CS, CPU_IP));
        Font.hf_codeul |= 0x2;
        Font.hf_count = 0;
        cr = Iocore.cgrom;
        st32(cr + _CGROM.code, ld32(cr + _CGROM.code) & 0xff00 | dat);
        cgwindowset(cr);
    }

    /**
     * write charactor line
     */
    public static void cgrom_oa5(int port, int dat) {
        int cr = 0;
        cr = Iocore.cgrom;
        st32(cr + _CGROM.line, dat & 0x1f);
        st32(cr + _CGROM.lr, (~dat & 0x20) << 6);
        cgwindowset(cr);
    }

    /**
     * CG write pattern
     */
    public static void cgrom_oa9(int port, int dat) {
        int cr = 0;
        cr = Iocore.cgrom;
        if ((ld32(cr + _CGROM.code) & 0x007e) == 0x0056) {
            st8(Cpumem.mem + 0x110000 + (((ld32(cr + _CGROM.code) & 0x7f7f) << 4) + ld32(cr + _CGROM.lr) + (ld32(cr + _CGROM.line) & 0x0f)), dat);
            st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) | 0x80);
        }
    }

    public static int cgrom_ia9(int port) {
        int cr = 0;
        int ptr = 0;
        int type = 0;
        cr = Iocore.cgrom;
        ptr = Cpumem.mem + 0x110000;
        type = ld32(cr + _CGROM.code) & 0x00ff;
        if (type >= 0x09 && type < 0x0c) {
            // ver0.78
            if (ld32(cr + _CGROM.lr) == 0) {
                if (Font.hf_codeul != 0 && Font.hf_count == 0) {
                    Font.hook_fontrom((ld32(cr + _CGROM.code) & 0x7f7f) << 4);
                    Font.hf_codeul = 0;
                    Font.hf_count++;
                }
                ptr += ((ld32(cr + _CGROM.code) & 0x7f7f) << 4);
                return ldu8(ptr + (ld32(cr + _CGROM.line) & 0x0f));
            }
        } else if ((ld32(cr + _CGROM.code) & 0xff00) != 0) {
            if (Font.hf_codeul != 0 && Font.hf_count == 0) {
                Font.hook_fontrom((ld32(cr + _CGROM.code) & 0x7f7f) << 4);
                Font.hf_codeul = 0;
                Font.hf_count++;
            }
            ptr += ((ld32(cr + _CGROM.code) & 0x7f7f) << 4);
            ptr += ld32(cr + _CGROM.lr);
            return ldu8(ptr + (ld32(cr + _CGROM.line) & 0x0f));
        } else if ((ld32(cr + _CGROM.line) & 0x10) == 0) {
            // 半角
            if (Font.hf_codeul != 0 && Font.hf_count == 0) {
                Font.hook_fontrom(0x80000 + (ld32(cr + _CGROM.code) << 4));
                Font.hf_codeul = 0;
                Font.hf_count++;
            }
            ptr += 0x80000;
            ptr += (ld32(cr + _CGROM.code) << 4);
            return ldu8(ptr + ld32(cr + _CGROM.line));
        }
        return 0;
    }

    public static void cgrom_reset(int pConfig) {
        int cgw = 0;
        cgw = Iocore.cgwindow;
        Libc.memset(cgw, 0, _CGROM.SIZEOF);
        st32(cgw + _CGWINDOW.low, 0x7fff0);
        st32(cgw + _CGWINDOW.high, 0x7fff0);
        st8(cgw + _CGWINDOW.writable, 0);
        // for hook
    }

    public static void cgrom_bind() {
        Iocore.iocore_attachsysoutex(0x00a1, 0x0cf1, cgromoa1, 8);
        Iocore.iocore_attachsysinpex(0x00a1, 0x0cf1, cgromia1, 8);
    }
}
