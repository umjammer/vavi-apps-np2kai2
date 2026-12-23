// ported from np2kai: generic/np2info.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.cbus.Gpibio;
import vavi.apps.np2kai2.cbus.Ideio;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Scrnmng;
import vavi.apps.np2kai2.sdl.Scrnmng_h;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Pcm86c;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.IDEIO;
import vavi.apps.np2kai2.struct.INFOPROC;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2INFOEX;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SCRNMNG;
import vavi.apps.np2kai2.struct.SOUNDROM;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GPIB;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._PCIDEV;
import vavi.apps.np2kai2.struct._PCM86;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2info.c
 */
@SuppressWarnings("unused")
public final class Np2info {

    private Np2info() {}

    public static final int str_comma = alloc(3, 4);
    public static final int str_2halfMHz = alloc(7, 4);
    public static final int str_8MHz = alloc(5, 4);
    public static final int str_notexist = alloc(10, 4);
    public static final int str_disable = alloc(8, 4);
    public static final int str_cpu = alloc(50, 4);
    public static final int str_winclr = alloc(46, 4);
    public static final int str_winmode = alloc(24, 4);
    public static final int str_grcgchip = alloc(38, 4);
    public static final int str_vrammode = alloc(25, 4);
    public static final int str_vrampage = alloc(26, 4);
    public static final int str_chpan = alloc(26, 4);
    public static final int str_fpu = alloc(130, 4);
    public static final int str_simd_mmx = alloc(5, 4);
    public static final int str_simd_sse = alloc(5, 4);
    public static final int str_simd_sse2 = alloc(6, 4);
    public static final int str_simd_sse3 = alloc(6, 4);
    public static final int str_simd_ssse3 = alloc(7, 4);
    public static final int str_simd_sse4_1 = alloc(8, 4);
    public static final int str_simd_sse4_2 = alloc(8, 4);
    public static final int str_simd_3dnow = alloc(8, 4);
    public static final int str_simd_e3dnow = alloc(17, 4);
    public static final int str_clockfmt = alloc(10, 4);
    public static final int str_memfmt = alloc(6, 4);
    public static final int str_memfmt2 = alloc(13, 4);
    public static final int str_memfmt3 = alloc(9, 4);
    public static final int str_twidth = alloc(9, 4);
    public static final int str_dispclock = alloc(21, 4);
    public static final int str_pcm86a = alloc(22, 4);
    public static final int str_pcm86b = alloc(24, 4);
    public static final int str_rhythm = alloc(7, 4);
    public static final int infoproc = alloc(18 * INFOPROC.SIZEOF, 4);

    public static final int fp_defext = fn((Fn.I_IIII) Np2info::defext);
    public static final int fp_info_base = fn((Fn.V_III) Np2info::info_base);
    public static final int fp_info_bios = fn((Fn.V_III) Np2info::info_bios);
    public static final int fp_info_clock = fn((Fn.V_III) Np2info::info_clock);
    public static final int fp_info_cpu = fn((Fn.V_III) Np2info::info_cpu);
    public static final int fp_info_display = fn((Fn.V_III) Np2info::info_display);
    public static final int fp_info_extsnd = fn((Fn.V_III) Np2info::info_extsnd);
    public static final int fp_info_fpu = fn((Fn.V_III) Np2info::info_fpu);
    public static final int fp_info_gdc = fn((Fn.V_III) Np2info::info_gdc);
    public static final int fp_info_gdc2 = fn((Fn.V_III) Np2info::info_gdc2);
    public static final int fp_info_grph = fn((Fn.V_III) Np2info::info_grph);
    public static final int fp_info_mem1 = fn((Fn.V_III) Np2info::info_mem1);
    public static final int fp_info_mem2 = fn((Fn.V_III) Np2info::info_mem2);
    public static final int fp_info_mem3 = fn((Fn.V_III) Np2info::info_mem3);
    public static final int fp_info_rhythm = fn((Fn.V_III) Np2info::info_rhythm);
    public static final int fp_info_simd = fn((Fn.V_III) Np2info::info_simd);
    public static final int fp_info_sound = fn((Fn.V_III) Np2info::info_sound);
    public static final int fp_info_text = fn((Fn.V_III) Np2info::info_text);
    public static final int fp_info_ver = fn((Fn.V_III) Np2info::info_ver);

    static final int s_0 = cstr("none");
    static final int s_1 = cstr("PC-9801-14");
    static final int s_2 = cstr("PC-9801-26");
    static final int s_3 = cstr("PC-9801-86");
    static final int s_4 = cstr("PC-9801-26 + 86");
    static final int s_5 = cstr("PC-9801-118");
    static final int s_6 = cstr("PC-9801-86 + Mate-X PCM");
    static final int s_7 = cstr("PC-9801-86 + PC-9801-118");
    static final int s_8 = cstr("Mate-X PCM");
    static final int s_9 = cstr("PC-9801-86 + Chibi-oto");
    static final int s_10 = cstr("Wave Star");
    static final int s_11 = cstr("Speak board");
    static final int s_12 = cstr("PC-9801-86 + Speak board");
    static final int s_13 = cstr("Spark board");
    static final int s_14 = cstr("AMD-98");
    static final int s_15 = cstr("SOUND ORCHESTRA");
    static final int s_16 = cstr("SOUND ORCHESTRA-V");
    static final int s_17 = cstr("LITTLE ORCHESTRA L");
    static final int s_18 = cstr("MULTIMEDIA ORCHESTRA");
    static final int s_19 = cstr("Sound Blaster 16");
    static final int s_20 = cstr("PC-9801-86 + Sound Blaster 16");
    static final int s_21 = cstr("Mate-X PCM + Sound Blaster 16");
    static final int s_22 = cstr("PC-9801-86 + Mate-X PCM + Sound Blaster 16");
    static final int s_23 = cstr("PC-9801-118 + Sound Blaster 16");
    static final int s_24 = cstr("PC-9801-86 + PC-9801-118 + Sound Blaster 16");
    static final int s_25 = cstr("Otomi-chanx2");
    static final int s_26 = cstr("Otomi-chanx2 + 86");
    static final int s_27 = cstr("unknown");
    static final int s_28 = cstr("gpib.rom");
    static final int s_29 = cstr(" unknown");
    static final int s_30 = cstr(" ");

    /** initial values of the static data */
    public static void init_() {
        stz(str_comma, ", ");
        stz(str_2halfMHz, "2.5MHz");
        stz(str_8MHz, "8MHz");
        stz(str_notexist, "not exist");
        stz(str_disable, "disable");
        stz(str_cpu, "8086-2\00070116\00080286\00080386\00080486\000Pentium\000PentiumPro");
        stz(str_winclr, "256-colors\00065536-colors\000full color\000true color");
        stz(str_winmode, " (window)\000 (fullscreen)");
        stz(str_grcgchip, "\000GRCG \000GRCG CG-Window \000EGC CG-Window ");
        stz(str_vrammode, "Digital\000Analog\000256colors");
        stz(str_vrampage, " page-0\000 page-1\000 page-all");
        stz(str_chpan, "none\000Mono-R\000Mono-L\000Stereo");
        stz(str_fpu, " none\000 Berkeley SoftFloat 80bit Extended Precision FPU\000 64bit Double Precision FPU\000 64bit Double Precision FPU + INT64 Load/Store");
        stz(str_simd_mmx, "MMX ");
        stz(str_simd_sse, "SSE ");
        stz(str_simd_sse2, "SSE2 ");
        stz(str_simd_sse3, "SSE3 ");
        stz(str_simd_ssse3, "SSSE3 ");
        stz(str_simd_sse4_1, "SSE4.1 ");
        stz(str_simd_sse4_2, "SSE4.2 ");
        stz(str_simd_3dnow, "3DNow! ");
        stz(str_simd_e3dnow, "Enhanced 3DNow! ");
        stz(str_clockfmt, "%d.%1dMHz");
        stz(str_memfmt, "%3uKB");
        stz(str_memfmt2, "%3uKB + %uKB");
        stz(str_memfmt3, "%d.%1dMB");
        stz(str_twidth, "width-%u");
        stz(str_dispclock, "%u.%.2ukHz / %u.%uHz");
        stz(str_pcm86a, "   PCM: %dHz %dbit %s");
        stz(str_pcm86b, "        %d / %d / 32768");
        stz(str_rhythm, "BSCHTR");
        stz(infoproc + INFOPROC.key, "VER");
        st32(infoproc + INFOPROC.proc, fp_info_ver);
        stz(infoproc + 1 * INFOPROC.SIZEOF + INFOPROC.key, "CPU");
        st32(infoproc + 1 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_cpu);
        stz(infoproc + 2 * INFOPROC.SIZEOF + INFOPROC.key, "CLOCK");
        st32(infoproc + 2 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_clock);
        stz(infoproc + 3 * INFOPROC.SIZEOF + INFOPROC.key, "BASE");
        st32(infoproc + 3 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_base);
        stz(infoproc + 4 * INFOPROC.SIZEOF + INFOPROC.key, "MEM1");
        st32(infoproc + 4 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_mem1);
        stz(infoproc + 5 * INFOPROC.SIZEOF + INFOPROC.key, "MEM2");
        st32(infoproc + 5 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_mem2);
        stz(infoproc + 6 * INFOPROC.SIZEOF + INFOPROC.key, "MEM3");
        st32(infoproc + 6 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_mem3);
        stz(infoproc + 7 * INFOPROC.SIZEOF + INFOPROC.key, "FPU");
        st32(infoproc + 7 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_fpu);
        stz(infoproc + 8 * INFOPROC.SIZEOF + INFOPROC.key, "SIMD");
        st32(infoproc + 8 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_simd);
        stz(infoproc + 9 * INFOPROC.SIZEOF + INFOPROC.key, "GDC");
        st32(infoproc + 9 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_gdc);
        stz(infoproc + 10 * INFOPROC.SIZEOF + INFOPROC.key, "GDC2");
        st32(infoproc + 10 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_gdc2);
        stz(infoproc + 11 * INFOPROC.SIZEOF + INFOPROC.key, "TEXT");
        st32(infoproc + 11 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_text);
        stz(infoproc + 12 * INFOPROC.SIZEOF + INFOPROC.key, "GRPH");
        st32(infoproc + 12 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_grph);
        stz(infoproc + 13 * INFOPROC.SIZEOF + INFOPROC.key, "SND");
        st32(infoproc + 13 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_sound);
        stz(infoproc + 14 * INFOPROC.SIZEOF + INFOPROC.key, "EXSND");
        st32(infoproc + 14 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_extsnd);
        stz(infoproc + 15 * INFOPROC.SIZEOF + INFOPROC.key, "BIOS");
        st32(infoproc + 15 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_bios);
        stz(infoproc + 16 * INFOPROC.SIZEOF + INFOPROC.key, "RHYTHM");
        st32(infoproc + 16 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_rhythm);
        stz(infoproc + 17 * INFOPROC.SIZEOF + INFOPROC.key, "DISP");
        st32(infoproc + 17 * INFOPROC.SIZEOF + INFOPROC.proc, fp_info_display);
    }

    /**
     * ---- common
     */
    public static void info_ver(int str, int maxlen, int ex) {
        Milstr.milutf8_ncpy(str, Pccore.np2version, maxlen);
    }

    public static void info_cpu(int str, int maxlen, int ex) {
    }

    public static void info_clock(int str, int maxlen, int ex) {
        final int fp = enter(64);
        int clk = 0;
        final int clockstr = fp + 0;
        clk = Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) + 50000, 100000);
        Libc.snprintf(clockstr, 64, str_clockfmt, va(Integer.divideUnsigned(clk, 10), Integer.remainderUnsigned(clk, 10)));
        Milstr.milutf8_ncpy(str, clockstr, maxlen);
        leave(fp + 64);
    }

    public static void info_base(int str, int maxlen, int ex) {
        Milstr.milutf8_ncpy(str, (ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0 ? str_8MHz : str_2halfMHz + 2, maxlen);
    }

    public static void info_mem1(int str, int maxlen, int ex) {
        final int fp = enter(64);
        int memsize = 0;
        final int memstr = fp + 0;
        memsize = ldu8(Pccore.np2cfg + NP2CFG.memsw + 2) & 7;
        if (Integer.compareUnsigned(memsize, 6) < 0) {
            memsize = (memsize + 1) * 128;
        } else {
            memsize = 640;
        }
        if (ldu16(Pccore.pccore + PCCORE.extmem) != 0) {
            Libc.snprintf(memstr, 64, str_memfmt2, va(memsize, ldu16(Pccore.pccore + PCCORE.extmem) * 1024));
        } else {
            Libc.snprintf(memstr, 64, str_memfmt, va(memsize));
        }
        Milstr.milutf8_ncpy(str, memstr, maxlen);
        leave(fp + 64);
    }

    public static void info_mem2(int str, int maxlen, int ex) {
        final int fp = enter(64);
        int memsize = 0;
        final int memstr = fp + 0;
        memsize = ldu8(Pccore.np2cfg + NP2CFG.memsw + 2) & 7;
        if (Integer.compareUnsigned(memsize, 6) < 0) {
            memsize = (memsize + 1) * 128;
        } else {
            memsize = 640;
        }
        memsize += ldu16(Pccore.pccore + PCCORE.extmem) * 1024;
        Libc.snprintf(memstr, 64, str_memfmt, va(memsize));
        Milstr.milutf8_ncpy(str, memstr, maxlen);
        leave(fp + 64);
    }

    public static void info_mem3(int str, int maxlen, int ex) {
        final int fp = enter(64);
        int memsize = 0;
        final int memstr = fp + 0;
        memsize = ldu8(Pccore.np2cfg + NP2CFG.memsw + 2) & 7;
        if (Integer.compareUnsigned(memsize, 6) < 0) {
            memsize = (memsize + 1) * 128;
        } else {
            memsize = 640;
        }
        if (ldu16(Pccore.pccore + PCCORE.extmem) > 1) {
            Libc.snprintf(memstr, 64, str_memfmt3, va(ldu16(Pccore.pccore + PCCORE.extmem), Integer.divideUnsigned(memsize, 100)));
        } else {
            Libc.snprintf(memstr, 64, str_memfmt, va(memsize));
        }
        Milstr.milutf8_ncpy(str, memstr, maxlen);
        leave(fp + 64);
    }

    public static void info_gdc(int str, int maxlen, int ex) {
        Milstr.milutf8_ncpy(str, Milstr.milstr_list(str_grcgchip, ldu8(Iocore.grcg + _GRCG.chip) & 3), maxlen);
        Milstr.milutf8_ncat(str, str_2halfMHz + ((ldu8(Iocore.gdc + _GDC.clock) & 0x80) != 0 ? 2 : 0), maxlen);
    }

    public static void info_gdc2(int str, int maxlen, int ex) {
        final int fp = enter(64);
        final int textstr = fp + 0;
        Libc.snprintf(textstr, 64, str_dispclock, va(Integer.divideUnsigned(ld32(Iocore.gdc + _GDC.hclock), 1000), Integer.divideUnsigned(ld32(Iocore.gdc + _GDC.hclock), 10) % 100, Integer.divideUnsigned(ld32(Iocore.gdc + _GDC.vclock), 10), Integer.remainderUnsigned(ld32(Iocore.gdc + _GDC.vclock), 10)));
        Milstr.milutf8_ncpy(str, textstr, maxlen);
        leave(fp + 64);
    }

    public static void info_text(int str, int maxlen, int ex) {
        final int fp = enter(128);
        int p = 0;
        final int textstr = fp + 0;
        if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) == 0) {
            p = str_disable;
        } else {
            Libc.snprintf(textstr, 128, str_twidth, va((ldu8(Iocore.gdc + _GDC.mode1) & 0x4) != 0 ? 40 : 80));
            p = textstr;
        }
        Milstr.milutf8_ncpy(str, p, maxlen);
        leave(fp + 128);
    }

    public static void info_grph(int str, int maxlen, int ex) {
        final int fp = enter(32);
        int p = 0;
        int md = 0;
        int pg = 0;
        final int work = fp + 0;
        if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) == 0) {
            p = str_disable;
        } else {
            md = (ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0 ? 1 : 0;
            pg = ldu8(Iocore.gdcs + _GDCS.access);
            if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
                md = 2;
                if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256E) != 0) {
                    pg = 2;
                }
            }
            Milstr.milutf8_ncpy(work, Milstr.milstr_list(str_vrammode, md), 32 / 1);
            Milstr.milutf8_ncat(work, Milstr.milstr_list(str_vrampage, pg), 32 / 1);
            p = work;
        }
        Milstr.milutf8_ncpy(str, p, maxlen);
        leave(fp + 32);
    }

    public static void info_sound(int str, int maxlen, int ex) {
        int lpBoard = 0;
        lpBoard = s_0;
        switch (ld32(Fmboard.g_nSoundID)) {
        case Pccore_h.SOUNDID_NONE:
            break;
        case Pccore_h.SOUNDID_PC_9801_14:
            lpBoard = s_1;
            break;
        case Pccore_h.SOUNDID_PC_9801_26K:
            lpBoard = s_2;
            break;
        case Pccore_h.SOUNDID_PC_9801_86:
            lpBoard = s_3;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_26K:
            lpBoard = s_4;
            break;
        case Pccore_h.SOUNDID_PC_9801_118:
            lpBoard = s_5;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS:
            lpBoard = s_6;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118:
            lpBoard = s_7;
            break;
        case Pccore_h.SOUNDID_MATE_X_PCM:
            lpBoard = s_8;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_ADPCM:
            lpBoard = s_9;
            break;
        case Pccore_h.SOUNDID_WAVESTAR:
            lpBoard = s_10;
            break;
        case Pccore_h.SOUNDID_SPEAKBOARD:
            lpBoard = s_11;
            break;
        case Pccore_h.SOUNDID_86_SPEAKBOARD:
            lpBoard = s_12;
            break;
        case Pccore_h.SOUNDID_SPARKBOARD:
            lpBoard = s_13;
            break;
        case Pccore_h.SOUNDID_AMD98:
            lpBoard = s_14;
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRA:
            lpBoard = s_15;
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRAV:
            lpBoard = s_16;
            break;
        case Pccore_h.SOUNDID_LITTLEORCHESTRAL:
            lpBoard = s_17;
            break;
        case Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA:
            lpBoard = s_18;
            break;
        case Pccore_h.SOUNDID_SB16:
            lpBoard = s_19;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
            lpBoard = s_20;
            break;
        case Pccore_h.SOUNDID_WSS_SB16:
            lpBoard = s_21;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            lpBoard = s_22;
            break;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            lpBoard = s_23;
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            lpBoard = s_24;
            break;
            // defined(SUPPORT_SOUND_SB16)
        case Pccore_h.SOUNDID_PX1:
            lpBoard = s_25;
            break;
        case Pccore_h.SOUNDID_PX2:
            lpBoard = s_26;
            break;
            // defined(SUPPORT_PX)
        default:
            lpBoard = s_27;
            break;
        }
        Milstr.milutf8_ncpy(str, lpBoard, maxlen);
    }

    public static void info_extsnd(int str, int maxlen, int ex) {
        final int fp = enter(128);
        final int buf = fp + 0;
        info_sound(str, maxlen, ex);
        if ((ld32(Fmboard.g_nSoundID) & 4) != 0) {
            Milstr.milutf8_ncat(str, ex + NP2INFOEX.cr, maxlen);
            Libc.snprintf(buf, 128, str_pcm86a, va(ld32(Pcm86c.pcm86rate8 + (ldu8(Fmboard.g_pcm86 + _PCM86.fifo) & 7) * 4) >>> 3, 16 - (ldu8(Fmboard.g_pcm86 + _PCM86.dactrl) >> 3 & 8), Milstr.milstr_list(str_chpan, ldu8(Fmboard.g_pcm86 + _PCM86.dactrl) >> 4 & 3)));
            Milstr.milutf8_ncat(str, buf, maxlen);
            Milstr.milutf8_ncat(str, ex + NP2INFOEX.cr, maxlen);
            Libc.snprintf(buf, 128, str_pcm86b, va(ld32(Fmboard.g_pcm86 + _PCM86.virbuf), ld32(Fmboard.g_pcm86 + _PCM86.fifosize)));
            Milstr.milutf8_ncat(str, buf, maxlen);
        }
        leave(fp + 128);
    }

    public static void info_bios(int str, int maxlen, int ex) {
        st8(str, 0);
        if ((ldu8(Pccore.pccore + PCCORE.rom) & Pccore_h.PCROM_BIOS) != 0) {
            Milstr.milutf8_ncat(str, Strres.str_biosrom, maxlen);
        }
        if (lds8(Soundrom.soundrom + SOUNDROM.name) != 0) {
            if (lds8(str) != 0) {
                Milstr.milutf8_ncat(str, str_comma, maxlen);
            }
            Milstr.milutf8_ncat(str, Soundrom.soundrom + SOUNDROM.name, maxlen);
        }
        if (ldu8(Ideio.ideio + IDEIO.bios) != 0) {
            if (lds8(str) != 0) {
                Milstr.milutf8_ncat(str, str_comma, maxlen);
            }
            Milstr.milutf8_ncat(str, Ideio.ideio + IDEIO.biosname, maxlen);
        }
        if (lds8(Iocore.pcidev + _PCIDEV.biosname) != 0) {
            if (lds8(str) != 0) {
                Milstr.milutf8_ncat(str, str_comma, maxlen);
            }
            Milstr.milutf8_ncat(str, Iocore.pcidev + _PCIDEV.biosname, maxlen);
        }
        if (ldu8(Gpibio.gpib + _GPIB.enable) != 0) {
            if (lds8(str) != 0) {
                Milstr.milutf8_ncat(str, str_comma, maxlen);
            }
            Milstr.milutf8_ncat(str, s_28, maxlen);
        }
        if (lds8(str) == 0) {
            Milstr.milutf8_ncat(str, str_notexist, maxlen);
        }
    }

    public static void info_rhythm(int str, int maxlen, int ex) {
        final int fp = enter(16);
        final int rhythmstr = fp + 0;
        int exist = 0;
        int i = 0;
        exist = Rhythmc.rhythm_getcaps();
        Milstr.milutf8_ncpy(rhythmstr, str_rhythm, 8 / 1);
        for (i = 0; Integer.compareUnsigned(i, 6) < 0; i++) {
            if ((exist & 1 << i) == 0) {
                st8(rhythmstr + i, '_');
            }
        }
        Milstr.milutf8_ncpy(str, rhythmstr, maxlen);
        leave(fp + 16);
    }

    public static void info_display(int str, int maxlen, int ex) {
        final int fp = enter(128);
        int bpp = 0;
        final int buf = fp + 0;
        fill(buf, 0, 128);
        st8(buf, 0);
        bpp = 16;
        Milstr.milutf8_ncpy(str, Milstr.milstr_list(str_winclr, (bpp >>> 3) - 1 & 3), maxlen);
        // OEMSNPRINTF(buf, sizeof(buf), OEMTEXT(" %dx%d"), scrnmngp->width, scrnmngp->height);
        // milstr_ncat(str, buf, maxlen);
        Milstr.milutf8_ncat(str, Milstr.milstr_list(str_winmode, (ld32(Scrnmng.scrnmng + SCRNMNG.flag) & Scrnmng_h.SCRNFLAG_FULLSCREEN) != 0 ? 1 : 0), maxlen);
        leave(fp + 128);
    }

    public static void info_fpu(int str, int maxlen, int ex) {
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 0) != 0) {
            if (ldu8(Ia32.i386cpuid + I386CPUID.fpu_type) < 3) {
                Milstr.milutf8_ncpy(str, Milstr.milstr_list(str_fpu, 1 + ldu8(Ia32.i386cpuid + I386CPUID.fpu_type)), maxlen);
            } else {
                Milstr.milutf8_ncpy(str, s_29, maxlen);
            }
        } else {
            Milstr.milutf8_ncpy(str, Milstr.milstr_list(str_fpu, 0), maxlen);
        }
    }

    public static void info_simd(int str, int maxlen, int ex) {
        int simdcount = 0;
        Milstr.milutf8_ncpy(str, s_30, maxlen);
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 23) != 0) {
            Milstr.milutf8_ncat(str, str_simd_mmx, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 25) != 0) {
            Milstr.milutf8_ncat(str, str_simd_sse, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 26) != 0) {
            Milstr.milutf8_ncat(str, str_simd_sse2, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 0) != 0) {
            Milstr.milutf8_ncat(str, str_simd_sse3, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 9) != 0) {
            Milstr.milutf8_ncat(str, str_simd_ssse3, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 19) != 0) {
            Milstr.milutf8_ncat(str, str_simd_sse4_1, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 20) != 0) {
            Milstr.milutf8_ncat(str, str_simd_sse4_2, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex) & 1 << 31) != 0) {
            Milstr.milutf8_ncat(str, str_simd_3dnow, maxlen);
            simdcount++;
        }
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex) & 1 << 30) != 0) {
            Milstr.milutf8_ncat(str, str_simd_e3dnow, maxlen);
            simdcount++;
        }
        if (simdcount == 0) {
            Milstr.milutf8_ncat(str, s_0, maxlen);
        }
    }

    public static int defext(int dst, int key, int maxlen, int ex) {
        Milstr.milutf8_ncpy(dst, key, maxlen);
        return 1 == 1 ? 1 : 0;
    }

    public static void np2info(int dst, int src, int maxlen, int ex) {
        final int fp = enter(32);
        final int statex = fp + 0;
        int c = 0;
        int leng = 0;
        final int infwork = fp + 8;
        int inf = 0;
        int infterm = 0;
        if (dst == 0 || maxlen <= 0 || src == 0) {
            leave(fp + 32);
            return;
        }
        if (ex == 0) {
            Milstr.milutf8_ncpy(statex + NP2INFOEX.cr, Strres.str_crlf + 1, 4 / 1);
            st32(statex + NP2INFOEX.ext, 0);
        } else {
            copy(statex, ex, NP2INFOEX.SIZEOF);
        }
        if (ld32(statex + NP2INFOEX.ext) == 0) {
            st32(statex + NP2INFOEX.ext, fp_defext);
        }
        while (maxlen > 0) {
            c = lds8(src++);
            if (c == 0) {
                break;
            } else if (c == 10) {
                Milstr.milutf8_ncpy(dst, statex + NP2INFOEX.cr, maxlen);
            } else if (c != '%') {
                st8(dst++, c);
                maxlen--;
                continue;
            } else if (lds8(src) == '%') {
                src++;
                st8(dst++, c);
                maxlen--;
                continue;
            } else {
                leng = 0;
                while (true) {
                    c = lds8(src);
                    if (c == 0) {
                        break;
                    }
                    src++;
                    if (c == '%') {
                        break;
                    }
                    if (Integer.compareUnsigned(leng, 12 / 1 - 1) < 0) {
                        st8(infwork + leng++, c);
                    }
                }
                st8(infwork + leng, 0);
                inf = infoproc;
                infterm = infoproc + 18 * INFOPROC.SIZEOF;
                while (inf < infterm) {
                    if (Milstr.milutf8_cmp(infwork, inf + INFOPROC.key) == 0) {
                        Fn.V_III(ld32(inf + INFOPROC.proc)).call(dst, maxlen, statex);
                        break;
                    }
                    inf += INFOPROC.SIZEOF;
                }
                if (inf >= infterm) {
                    if (Fn.I_IIII(ld32(statex + NP2INFOEX.ext)).call(dst, infwork, maxlen, statex) == 0) {
                        continue;
                    }
                }
            }
            leng = Libc.strlen(dst);
            dst += leng;
            maxlen = maxlen - leng;
        }
        st8(dst, 0);
        leave(fp + 32);
    }
}
