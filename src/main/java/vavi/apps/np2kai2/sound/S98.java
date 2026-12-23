// ported from np2kai: sound/s98.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.Anon_S98;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.S98HDR;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * s98.c
 */
@SuppressWarnings("unused")
public final class S98 {

    private S98() {}

    public static final int s98log = alloc(Anon_S98.SIZEOF, 4);

    public static final int fp_s98timer = fn((Fn.V_I) S98::s98timer);

    public static void sets98event(int absolute) {
        st32(s98log + Anon_S98.intcount, ld32(s98log + Anon_S98.intcount) + 1);
        Nevent.nevent_set(Nevent_h.NEVENT_S98TIMER, ld32(s98log + Anon_S98.clock), fp_s98timer, Nevent_h.NEVENT_RELATIVE);
    }

    public static void s98timer(int item) {
        if (ld32(s98log + Anon_S98.fh) != 0) {
            sets98event(Nevent_h.NEVENT_RELATIVE);
        }
    }

    public static void S98_flush() {
        if (ld32(s98log + Anon_S98.p) != 0) {
            Dosio.file_write(ld32(s98log + Anon_S98.fh), s98log + Anon_S98.buf, ld32(s98log + Anon_S98.p));
            st32(s98log + Anon_S98.p, 0);
        }
    }

    public static void S98_putc(int data) {
        st8(s98log + Anon_S98.buf + first(ld32(s98log + Anon_S98.p), st32(s98log + Anon_S98.p, ld32(s98log + Anon_S98.p) + 1)), data);
        if (ld32(s98log + Anon_S98.p) == 32 * 1024) {
            S98_flush();
        }
    }

    public static void S98_putint() {
        if (ld32(s98log + Anon_S98.intcount) != 0) {
            if (ld32(s98log + Anon_S98.intcount) == 1) {
                S98_putc(0xFF);
            } else if (ld32(s98log + Anon_S98.intcount) == 2) {
                S98_putc(0xFF);
                // SYNC(1)
                S98_putc(0xFF);
            } else {
                S98_putc(0xFE);
                // SYNC(n)
                st32(s98log + Anon_S98.intcount, ld32(s98log + Anon_S98.intcount) - 2);
                while (Integer.compareUnsigned(ld32(s98log + Anon_S98.intcount), 0x7f) > 0) {
                    S98_putc(0x80 | ld32(s98log + Anon_S98.intcount) & 0x7f);
                    st32(s98log + Anon_S98.intcount, ld32(s98log + Anon_S98.intcount) >>> 7);
                }
                S98_putc(ld32(s98log + Anon_S98.intcount) & 0x7f);
            }
            st32(s98log + Anon_S98.intcount, 0);
        }
    }

    public static void S98_init() {
        st32(s98log + Anon_S98.fh, 0);
    }

    public static void S98_trash() {
        S98_close();
    }

    public static int S98_open(int filename) {
        final int fp = enter(128);
        int i = 0;
        int v3 = 0;
        final int hdr = fp + 0;
        // ファイルのオープン
        st32(s98log + Anon_S98.fh, Dosio.file_create(filename));
        if (ld32(s98log + Anon_S98.fh) == 0) {
            leave(fp + 128);
            return Common_h.FAILURE;
        }
        // 初期化
        st32(s98log + Anon_S98.clock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1000));
        st32(s98log + Anon_S98.p, 0);
        // ヘッダの保存
        Libc.memset(hdr, 0, S98HDR.SIZEOF);
        st8(hdr + S98HDR.magic, 'S');
        st8(hdr + S98HDR.magic + 1, '9');
        st8(hdr + S98HDR.magic + 2, '8');
        st8(hdr + S98HDR.timerinfo, 1);
        st8(hdr + S98HDR.timerinfo + 1, 1 >> 8);
        st8(hdr + S98HDR.timerinfo + 2, 1 >> 16);
        st8(hdr + S98HDR.timerinfo + 3, 1 >> 24);
        st8(hdr + S98HDR.dumpdata, S98HDR.SIZEOF);
        st8(hdr + S98HDR.dumpdata + 1, S98HDR.SIZEOF >> 8);
        st8(hdr + S98HDR.dumpdata + 2, S98HDR.SIZEOF >> 16);
        st8(hdr + S98HDR.dumpdata + 3, S98HDR.SIZEOF >> 24);
        v3 = 1 == 1 ? 1 : 0;
        switch (ld32(Fmboard.g_nSoundID)) {
        case Pccore_h.SOUNDID_PC_9801_26K:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 1);
            st8(hdr + S98HDR.devicecount + 1, 1 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 1 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 1 >> 24);
            st8(hdr + S98HDR.device1type, 2);
            st8(hdr + S98HDR.device1type + 1, 2 >> 8);
            st8(hdr + S98HDR.device1type + 2, 2 >> 16);
            st8(hdr + S98HDR.device1type + 3, 2 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_26K:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 2);
            st8(hdr + S98HDR.device2type + 1, 2 >> 8);
            st8(hdr + S98HDR.device2type + 2, 2 >> 16);
            st8(hdr + S98HDR.device2type + 3, 2 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device2clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device2clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            break;
        case Pccore_h.SOUNDID_SPARKBOARD:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 3);
            st8(hdr + S98HDR.device2type + 1, 3 >> 8);
            st8(hdr + S98HDR.device2type + 2, 3 >> 16);
            st8(hdr + S98HDR.device2type + 3, 3 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device2clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device2clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            break;
        case Pccore_h.SOUNDID_AMD98:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 3);
            st8(hdr + S98HDR.devicecount + 1, 3 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 3 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 3 >> 24);
            st8(hdr + S98HDR.device1type, 0x0f);
            st8(hdr + S98HDR.device1type + 1, 0x0f >> 8);
            st8(hdr + S98HDR.device1type + 2, 0x0f >> 16);
            st8(hdr + S98HDR.device1type + 3, 0x0f >> 24);
            st8(hdr + S98HDR.device2type, 0x0f);
            st8(hdr + S98HDR.device2type + 1, 0x0f >> 8);
            st8(hdr + S98HDR.device2type + 2, 0x0f >> 16);
            st8(hdr + S98HDR.device2type + 3, 0x0f >> 24);
            st8(hdr + S98HDR.device3type, 0x0f);
            st8(hdr + S98HDR.device3type + 1, 0x0f >> 8);
            st8(hdr + S98HDR.device3type + 2, 0x0f >> 16);
            st8(hdr + S98HDR.device3type + 3, 0x0f >> 24);
            st8(hdr + S98HDR.device1clock, 128);
            st8(hdr + S98HDR.device1clock + 1, 2000000 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, 2000000 >> 16);
            st8(hdr + S98HDR.device1clock + 3, 2000000 >> 24);
            st8(hdr + S98HDR.device2clock, 128);
            st8(hdr + S98HDR.device2clock + 1, 2000000 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, 2000000 >> 16);
            st8(hdr + S98HDR.device2clock + 3, 2000000 >> 24);
            st8(hdr + S98HDR.device3clock, 128);
            st8(hdr + S98HDR.device3clock + 1, 2000000 >> 8 & 0xff);
            st8(hdr + S98HDR.device3clock + 2, 2000000 >> 16);
            st8(hdr + S98HDR.device3clock + 3, 2000000 >> 24);
            st8(hdr + S98HDR.device1pan, 0x21);
            st8(hdr + S98HDR.device1pan + 1, 0x21 >> 8);
            st8(hdr + S98HDR.device1pan + 2, 0x21 >> 16);
            st8(hdr + S98HDR.device1pan + 3, 0x21 >> 24);
            st8(hdr + S98HDR.device2pan, 0x21);
            st8(hdr + S98HDR.device2pan + 1, 0x21 >> 8);
            st8(hdr + S98HDR.device2pan + 2, 0x21 >> 16);
            st8(hdr + S98HDR.device2pan + 3, 0x21 >> 24);
            st8(hdr + S98HDR.device3pan, 0x21);
            st8(hdr + S98HDR.device3pan + 1, 0x21 >> 8);
            st8(hdr + S98HDR.device3pan + 2, 0x21 >> 16);
            st8(hdr + S98HDR.device3pan + 3, 0x21 >> 24);
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRA:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 2);
            st8(hdr + S98HDR.device1type + 1, 2 >> 8);
            st8(hdr + S98HDR.device1type + 2, 2 >> 16);
            st8(hdr + S98HDR.device1type + 3, 2 >> 24);
            st8(hdr + S98HDR.device2type, 8);
            st8(hdr + S98HDR.device2type + 1, 8 >> 8);
            st8(hdr + S98HDR.device2type + 2, 8 >> 16);
            st8(hdr + S98HDR.device2type + 3, 8 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            st8(hdr + S98HDR.device2clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device2clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device2clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            st8(hdr + S98HDR.device1pan, 0x40);
            st8(hdr + S98HDR.device1pan + 1, 0x40 >> 8);
            st8(hdr + S98HDR.device1pan + 2, 0x40 >> 16);
            st8(hdr + S98HDR.device1pan + 3, 0x40 >> 24);
            st8(hdr + S98HDR.device2pan, 0x02);
            st8(hdr + S98HDR.device2pan + 1, 0x02 >> 8);
            st8(hdr + S98HDR.device2pan + 2, 0x02 >> 16);
            st8(hdr + S98HDR.device2pan + 3, 0x02 >> 24);
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRAV:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 2);
            st8(hdr + S98HDR.device1type + 1, 2 >> 8);
            st8(hdr + S98HDR.device1type + 2, 2 >> 16);
            st8(hdr + S98HDR.device1type + 3, 2 >> 24);
            st8(hdr + S98HDR.device2type, 10);
            st8(hdr + S98HDR.device2type + 1, 10 >> 8);
            st8(hdr + S98HDR.device2type + 2, 10 >> 16);
            st8(hdr + S98HDR.device2type + 3, 10 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            st8(hdr + S98HDR.device2clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device2clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device2clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            st8(hdr + S98HDR.device1pan, 0x40);
            st8(hdr + S98HDR.device1pan + 1, 0x40 >> 8);
            st8(hdr + S98HDR.device1pan + 2, 0x40 >> 16);
            st8(hdr + S98HDR.device1pan + 3, 0x40 >> 24);
            st8(hdr + S98HDR.device2pan, 0x02);
            st8(hdr + S98HDR.device2pan + 1, 0x02 >> 8);
            st8(hdr + S98HDR.device2pan + 2, 0x02 >> 16);
            st8(hdr + S98HDR.device2pan + 3, 0x02 >> 24);
            break;
        case Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 2);
            st8(hdr + S98HDR.device1type + 1, 2 >> 8);
            st8(hdr + S98HDR.device1type + 2, 2 >> 16);
            st8(hdr + S98HDR.device1type + 3, 2 >> 24);
            st8(hdr + S98HDR.device2type, 9);
            st8(hdr + S98HDR.device2type + 1, 9 >> 8);
            st8(hdr + S98HDR.device2type + 2, 9 >> 16);
            st8(hdr + S98HDR.device2type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK >> 24);
            st8(hdr + S98HDR.device2clock, 0);
            st8(hdr + S98HDR.device2clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device2clock + 3, 14400000 >> 24);
            st8(hdr + S98HDR.device1pan, 0x40);
            st8(hdr + S98HDR.device1pan + 1, 0x40 >> 8);
            st8(hdr + S98HDR.device1pan + 2, 0x40 >> 16);
            st8(hdr + S98HDR.device1pan + 3, 0x40 >> 24);
            st8(hdr + S98HDR.device2pan, 0x02);
            st8(hdr + S98HDR.device2pan + 1, 0x02 >> 8);
            st8(hdr + S98HDR.device2pan + 2, 0x02 >> 16);
            st8(hdr + S98HDR.device2pan + 3, 0x02 >> 24);
            break;
        case Pccore_h.SOUNDID_PC_9801_118:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 9);
            st8(hdr + S98HDR.device2type + 1, 9 >> 8);
            st8(hdr + S98HDR.device2type + 2, 9 >> 16);
            st8(hdr + S98HDR.device2type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, 0);
            st8(hdr + S98HDR.device2clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device2clock + 3, 14400000 >> 24);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 3);
            st8(hdr + S98HDR.devicecount + 1, 3 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 3 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 3 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 4);
            st8(hdr + S98HDR.device2type + 1, 4 >> 8);
            st8(hdr + S98HDR.device2type + 2, 4 >> 16);
            st8(hdr + S98HDR.device2type + 3, 4 >> 24);
            st8(hdr + S98HDR.device3type, 9);
            st8(hdr + S98HDR.device3type + 1, 9 >> 8);
            st8(hdr + S98HDR.device3type + 2, 9 >> 16);
            st8(hdr + S98HDR.device3type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device2clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device2clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device3clock, 0);
            st8(hdr + S98HDR.device3clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device3clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device3clock + 3, 14400000 >> 24);
            break;
        case Pccore_h.SOUNDID_SB16:
        case Pccore_h.SOUNDID_WSS_SB16:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 1);
            st8(hdr + S98HDR.devicecount + 1, 1 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 1 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 1 >> 24);
            st8(hdr + S98HDR.device1type, 9);
            st8(hdr + S98HDR.device1type + 1, 9 >> 8);
            st8(hdr + S98HDR.device1type + 2, 9 >> 16);
            st8(hdr + S98HDR.device1type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, 0);
            st8(hdr + S98HDR.device1clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device1clock + 3, 14400000 >> 24);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 2);
            st8(hdr + S98HDR.devicecount + 1, 2 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 2 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 2 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 9);
            st8(hdr + S98HDR.device2type + 1, 9 >> 8);
            st8(hdr + S98HDR.device2type + 2, 9 >> 16);
            st8(hdr + S98HDR.device2type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, 0);
            st8(hdr + S98HDR.device2clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device2clock + 3, 14400000 >> 24);
            break;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 3);
            st8(hdr + S98HDR.devicecount + 1, 3 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 3 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 3 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 9);
            st8(hdr + S98HDR.device2type + 1, 9 >> 8);
            st8(hdr + S98HDR.device2type + 2, 9 >> 16);
            st8(hdr + S98HDR.device2type + 3, 9 >> 24);
            st8(hdr + S98HDR.device3type, 9);
            st8(hdr + S98HDR.device3type + 1, 9 >> 8);
            st8(hdr + S98HDR.device3type + 2, 9 >> 16);
            st8(hdr + S98HDR.device3type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, 0);
            st8(hdr + S98HDR.device2clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device2clock + 3, 14400000 >> 24);
            st8(hdr + S98HDR.device3clock, 0);
            st8(hdr + S98HDR.device3clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device3clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device3clock + 3, 14400000 >> 24);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            st8(hdr + S98HDR.formatversion, '3');
            st8(hdr + S98HDR.devicecount, 4);
            st8(hdr + S98HDR.devicecount + 1, 4 >> 8);
            st8(hdr + S98HDR.devicecount + 2, 4 >> 16);
            st8(hdr + S98HDR.devicecount + 3, 4 >> 24);
            st8(hdr + S98HDR.device1type, 4);
            st8(hdr + S98HDR.device1type + 1, 4 >> 8);
            st8(hdr + S98HDR.device1type + 2, 4 >> 16);
            st8(hdr + S98HDR.device1type + 3, 4 >> 24);
            st8(hdr + S98HDR.device2type, 4);
            st8(hdr + S98HDR.device2type + 1, 4 >> 8);
            st8(hdr + S98HDR.device2type + 2, 4 >> 16);
            st8(hdr + S98HDR.device2type + 3, 4 >> 24);
            st8(hdr + S98HDR.device3type, 9);
            st8(hdr + S98HDR.device3type + 1, 9 >> 8);
            st8(hdr + S98HDR.device3type + 2, 9 >> 16);
            st8(hdr + S98HDR.device3type + 3, 9 >> 24);
            st8(hdr + S98HDR.device4type, 9);
            st8(hdr + S98HDR.device4type + 1, 9 >> 8);
            st8(hdr + S98HDR.device4type + 2, 9 >> 16);
            st8(hdr + S98HDR.device4type + 3, 9 >> 24);
            st8(hdr + S98HDR.device1clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device1clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device1clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device1clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device2clock, Opngen_h.OPNA_CLOCK * 2 & 0xff);
            st8(hdr + S98HDR.device2clock + 1, Opngen_h.OPNA_CLOCK * 2 >> 8 & 0xff);
            st8(hdr + S98HDR.device2clock + 2, Opngen_h.OPNA_CLOCK * 2 >> 16);
            st8(hdr + S98HDR.device2clock + 3, Opngen_h.OPNA_CLOCK * 2 >> 24);
            st8(hdr + S98HDR.device3clock, 0);
            st8(hdr + S98HDR.device3clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device3clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device3clock + 3, 14400000 >> 24);
            st8(hdr + S98HDR.device4clock, 0);
            st8(hdr + S98HDR.device4clock + 1, 14400000 >> 8 & 0xff);
            st8(hdr + S98HDR.device4clock + 2, 14400000 >> 16);
            st8(hdr + S98HDR.device4clock + 3, 14400000 >> 24);
            break;
        default:
            v3 = 1 == 0 ? 1 : 0;
            st8(hdr + S98HDR.formatversion, '1');
            st8(hdr + S98HDR.offset, 0x40);
            st8(hdr + S98HDR.offset + 1, 0x40 >> 8);
            st8(hdr + S98HDR.offset + 2, 0x40 >> 16);
            st8(hdr + S98HDR.offset + 3, 0x40 >> 24);
            break;
        }
        for (i = 0; Integer.compareUnsigned(i, S98HDR.SIZEOF) < 0; i++) {
            S98_putc(ldu8(hdr + i));
        }
        if (v3 == 0) {
            // FM
            for (i = 0x30; Integer.compareUnsigned(i, 0xb8) < 0; i++) {
                if ((i & 3) != 3) {
                    S98_putc(S98_h.NORMAL2608);
                    S98_putc(i & 0xff);
                    S98_putc(ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + i));
                    S98_putc(S98_h.EXTEND2608);
                    S98_putc(i & 0xff);
                    S98_putc(ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + (i + 0x100)));
                }
            }
            // PSG
            for (i = 0x00; Integer.compareUnsigned(i, 0x0e) < 0; i++) {
                S98_putc(S98_h.NORMAL2608);
                S98_putc(i & 0xff);
                S98_putc(ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + i));
            }
        }
        // 一応パディング
        st32(s98log + Anon_S98.intcount, 10);
        sets98event(Nevent_h.NEVENT_ABSOLUTE);
        leave(fp + 128);
        return Common_h.SUCCESS;
    }

    public static void S98_close() {
        if (ld32(s98log + Anon_S98.fh) != 0) {
            S98_putint();
            S98_putc(0xFD);
            // END MARK
            S98_flush();
            Nevent.nevent_reset(Nevent_h.NEVENT_S98TIMER);
            Dosio.file_close(ld32(s98log + Anon_S98.fh));
            st32(s98log + Anon_S98.fh, 0);
        }
    }

    public static void S98_put(int module, int addr, int data) {
        if (ld32(s98log + Anon_S98.fh) != 0) {
            S98_putint();
            S98_putc(module);
            S98_putc(addr & 0xff);
            S98_putc(data);
        }
    }

    public static void S98_changeclock() {
        st32(s98log + Anon_S98.clock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1000));
    }

    public static void S98_sync() {
    }

    public static int S98_isopened() {
        return ld32(s98log + Anon_S98.fh) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }
}
