// ported from np2kai: io/dipsw.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpucore;
import vavi.apps.np2kai2.sdl.Sysmng;
import vavi.apps.np2kai2.sdl.Sysmng_h;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dipsw.c
 */
@SuppressWarnings("unused")
public final class Dipsw {

    private Dipsw() {}

    public static void dipsw_w8(int port, int value) {
        int set = 0;
        switch (port & 0x0f00) {
        case 0x0400:
            if ((ldu8(Cpucore.iflags + value) & 0x04) == 0) {
                set = value & 0xfc;
                if (((ldu8(Pccore.pccore + PCCORE.dipsw) ^ set) & 0xfc) != 0) {
                    st8(Pccore.pccore + PCCORE.dipsw, ldu8(Pccore.pccore + PCCORE.dipsw) & ~0xfc);
                    st8(Pccore.pccore + PCCORE.dipsw, ldu8(Pccore.pccore + PCCORE.dipsw) | set);
                }
            }
            break;
        case 0x0500:
            if ((ldu8(Cpucore.iflags + value) & 0x04) == 0) {
                set = value & 0xef;
                if (((ldu8(Pccore.pccore + PCCORE.dipsw + 1) ^ set) & 0xef) != 0) {
                    st8(Pccore.pccore + PCCORE.dipsw + 1, ldu8(Pccore.pccore + PCCORE.dipsw + 1) & ~0xef);
                    st8(Pccore.pccore + PCCORE.dipsw + 1, ldu8(Pccore.pccore + PCCORE.dipsw + 1) | set);
                }
            }
            break;
        case 0x0600:
            if ((ldu8(Cpucore.iflags + value) & 0x04) == 0) {
                set = value & 0x7f;
                if (((ldu8(Pccore.pccore + PCCORE.dipsw + 2) ^ set) & 0x7f) != 0) {
                    st8(Pccore.pccore + PCCORE.dipsw + 2, ldu8(Pccore.pccore + PCCORE.dipsw + 2) & ~0x7f);
                    st8(Pccore.pccore + PCCORE.dipsw + 2, ldu8(Pccore.pccore + PCCORE.dipsw + 2) | set);
                }
            }
            break;
        case 0x0700:
            if ((ldu8(Cpucore.iflags + value) & 0x04) == 0) {
                set = (value & 0x20) >> 1;
                if (((ldu8(Pccore.pccore + PCCORE.dipsw + 1) ^ set) & 0x10) != 0) {
                    st8(Pccore.pccore + PCCORE.dipsw + 1, ldu8(Pccore.pccore + PCCORE.dipsw + 1) ^ 0x10);
                }
                set = value >> 2 & 0x03;
                if (ldu8(Pccore.np2cfg + NP2CFG.BEEP_VOL) != set) {
                    st8(Pccore.np2cfg + NP2CFG.BEEP_VOL, set);
                    Beepc.beep_setvol(set);
                    Sysmng.sysmng_update(Sysmng_h.SYS_UPDATECFG);
                }
            }
            break;
        case 0x0e00:
            if ((ldu8(Cpucore.iflags + value) & 0x04) == 0) {
                set = (value & 0x10) << 3;
                if (((ldu8(Pccore.pccore + PCCORE.dipsw + 2) ^ set) & 0x80) != 0) {
                    st8(Pccore.pccore + PCCORE.dipsw + 2, ldu8(Pccore.pccore + PCCORE.dipsw + 2) ^ 0x80);
                }
            }
            break;
        }
    }

    public static int dipsw_r8(int port) {
        int ret = 0;
        ret = 0xff;
        switch (port & 0x0f00) {
        case 0x0400:
            ret = ldu8(Pccore.pccore + PCCORE.dipsw) & 0xfc;
            if ((ldu8(Cpucore.iflags + ret) & 0x04) != 0) {
                ret = ret | 0x01;
            }
            break;
        case 0x0500:
            ret = ldu8(Pccore.pccore + PCCORE.dipsw + 1) & 0xef;
            if ((ldu8(Cpucore.iflags + ret) & 0x04) != 0) {
                ret = ret | 0x10;
            }
            break;
        case 0x0600:
            ret = ldu8(Pccore.pccore + PCCORE.dipsw + 2) & 0x7f;
            if ((ldu8(Cpucore.iflags + ret) & 0x04) != 0) {
                ret = ret | 0x80;
            }
            break;
        case 0x0700:
            ret = (ldu8(Pccore.pccore + PCCORE.dipsw + 1) & 0x10) << 1 | (ldu8(Pccore.np2cfg + NP2CFG.BEEP_VOL) & 0x03) << 2;
            if ((ldu8(Cpucore.iflags + ret) & 0x04) != 0) {
                ret = ret | 0x80;
            }
            break;
        case 0x0e00:
            ret = (ldu8(Pccore.pccore + PCCORE.dipsw + 2) & 0x80) >> 3;
            if ((ldu8(Cpucore.iflags + ret) & 0x04) != 0) {
                ret = ret | 0x80;
            }
            break;
        }
        return ret;
    }
}
