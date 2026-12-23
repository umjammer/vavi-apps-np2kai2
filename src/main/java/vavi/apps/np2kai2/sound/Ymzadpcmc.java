// ported from np2kai: sound/ymzadpcmc.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.ADPCMCFG;
import vavi.apps.np2kai2.struct.ADPCMREG;
import vavi.apps.np2kai2.struct._ADPCM;
import vavi.apps.np2kai2.struct._ADPCM_anon;
import vavi.apps.np2kai2.struct._ADPCM_anon_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymzadpcmc.c
 */
@SuppressWarnings("unused")
public final class Ymzadpcmc {

    private Ymzadpcmc() {}

    public static final int ymzadpcmcfg = alloc(ADPCMCFG.SIZEOF, 4);

    public static void ymzadpcm_initialize(int rate) {
        st32(ymzadpcmcfg + ADPCMCFG.rate, rate);
    }

    public static void ymzadpcm_setvol(int vol) {
        st32(ymzadpcmcfg + ADPCMCFG.vol, vol);
    }

    public static void ymzadpcm_cpufifo_reset(int ad) {
        st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufiford, 0);
        st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifowr, 0);
        st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount, 0);
        st8(ad + _ADPCM.cpufifolow, 0);
        st8(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocur, 0);
    }

    public static void ymzadpcm_cpuwrite(int ad, int data) {
        if (Integer.compareUnsigned(ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount), Adpcm_h.ADPCM_CPUFIFO_SIZE) < 0) {
            st8(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifo + (ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifowr) & Adpcm_h.ADPCM_CPUFIFO_MASK), data);
            st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifowr, ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifowr) + 1);
            st32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount, ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount) + 1);
        }
    }

    public static void ymzadpcm_reset(int ad) {
        Libc.memset(ad, 0, _ADPCM.SIZEOF);
        st8(ad + _ADPCM.mask, 0);
        // (UINT8)~0x1c;
        st32(ad + _ADPCM.delta, 127);
        st8(ad + _ADPCM.reg + ADPCMREG.stop, 0x0002);
        st8(ad + _ADPCM.reg + ADPCMREG.stop + 1, 0x0002 >> 8);
        st8(ad + _ADPCM.reg + ADPCMREG.limit, 255);
        st8(ad + _ADPCM.reg + ADPCMREG.limit + 1, 0xffff >> 8);
        st32(ad + _ADPCM.stop, 0x000060);
        st32(ad + _ADPCM.limit, 0x200000);
        ymzadpcm_update(ad);
    }

    public static void ymzadpcm_update(int ad) {
        int addr = 0;
        if (ld32(ymzadpcmcfg + ADPCMCFG.rate) != 0) {
            st32(ad + _ADPCM.base, Integer.divideUnsigned(Adpcm_h.ADTIMING * (Opngen_h.OPNA_CLOCK / 72), ld32(ymzadpcmcfg + ADPCMCFG.rate)));
        }
        addr = ldu8(ad + _ADPCM.reg + ADPCMREG.delta) | ldu8(ad + _ADPCM.reg + ADPCMREG.delta + 1) << 8;
        addr = addr * ld32(ad + _ADPCM.base) >>> 16;
        if (Integer.compareUnsigned(addr, 0x100) < 0) {
            addr = 0x100;
        }
        st32(ad + _ADPCM.step, addr);
        st32(ad + _ADPCM.pertim, Integer.divideUnsigned(1 << Adpcm_h.ADTIMING_BIT * 2, addr));
        st32(ad + _ADPCM.level, ldu8(ad + _ADPCM.reg + ADPCMREG.level) * ld32(ymzadpcmcfg + ADPCMCFG.vol) >>> 4);
    }

    public static void ymzadpcm_setreg(int ad, int reg, int value) {
        int addr = 0;
        Sound.sound_sync();
        st8(ad + _ADPCM.reg + reg, value);
        switch (reg) {
        case 0x00:
            if ((value & 0x80) != 0 && ldu8(ad + _ADPCM.play) == 0) {
                st8(ad + _ADPCM.play, 0x20);
                st32(ad + _ADPCM.pos, ld32(ad + _ADPCM.start));
                st8(ad + _ADPCM.cpustream, (value & 0xe0) == 0x80 ? 1 : 0);
                if (ldu8(ad + _ADPCM.cpustream) == 0) {
                    st32(ad + _ADPCM.pos, ld32(ad + _ADPCM.start));
                } else {
                    ymzadpcm_cpufifo_reset(ad);
                }
                st32(ad + _ADPCM.samp, 0);
                st32(ad + _ADPCM.delta, 127);
                st32(ad + _ADPCM.remain, 0);
                st32(ad + _ADPCM.out0, 0);
                st32(ad + _ADPCM.out1, 0);
                st32(ad + _ADPCM.fb, 0);
            }
            if ((value & 1) != 0) {
                st8(ad + _ADPCM.play, 0);
                st8(ad + _ADPCM.cpustream, 0);
                ymzadpcm_cpufifo_reset(ad);
            }
            break;
        case 0x01:
            break;
        case 0x02:
        case 0x03:
            addr = (ldu8(ad + _ADPCM.reg + ADPCMREG.start) | ldu8(ad + _ADPCM.reg + ADPCMREG.start + 1) << 8) << 5;
            st32(ad + _ADPCM.pos, addr);
            st32(ad + _ADPCM.start, addr);
            break;
        case 0x04:
        case 0x05:
            addr = (ldu8(ad + _ADPCM.reg + ADPCMREG.stop) | ldu8(ad + _ADPCM.reg + ADPCMREG.stop + 1) << 8) + 1 << 5;
            st32(ad + _ADPCM.stop, addr);
            break;
        case 0x08:
            if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl1) & 0x60) == 0x60) {
                Ymzadpcmg.ymzadpcm_datawrite(ad, value);
            } else if ((ldu8(ad + _ADPCM.reg + ADPCMREG.ctrl1) & 0xe0) == 0x80) {
                ymzadpcm_cpuwrite(ad, value);
            }
            break;
        case 0x09:
        case 0x0a:
            addr = ldu8(ad + _ADPCM.reg + ADPCMREG.delta) | ldu8(ad + _ADPCM.reg + ADPCMREG.delta + 1) << 8;
            addr = addr * ld32(ad + _ADPCM.base) >>> 16;
            if (Integer.compareUnsigned(addr, 0x100) < 0) {
                addr = 0x100;
            }
            st32(ad + _ADPCM.step, addr);
            st32(ad + _ADPCM.pertim, Integer.divideUnsigned(1 << Adpcm_h.ADTIMING_BIT * 2, addr));
            break;
        case 0x0b:
            st32(ad + _ADPCM.level, value * ld32(ymzadpcmcfg + ADPCMCFG.vol) >>> 4);
            break;
        case 0x0c:
        case 0x0d:
            addr = (ldu8(ad + _ADPCM.reg + ADPCMREG.limit) | ldu8(ad + _ADPCM.reg + ADPCMREG.limit + 1) << 8) + 1 << 5;
            st32(ad + _ADPCM.limit, addr);
            break;
        case 0x0e:
            st8(ad + _ADPCM.status, ldu8(ad + _ADPCM.status) | 0x04);
            // EOS
            break;
        case 0x10:
            if ((value & 0x80) != 0) {
                st8(ad + _ADPCM.status, 0);
            } else {
                st8(ad + _ADPCM.mask, ~(value & 0x1f) & 0xff);
            }
            break;
        }
    }

    public static int ymzadpcm_status(int ad) {
        int brdy = 0;
        brdy = 8;
        if (ldu8(ad + _ADPCM.cpustream) != 0) {
            brdy = Integer.compareUnsigned(ld32(ad + 84 + _ADPCM_anon.cfifo + _ADPCM_anon_anon.cpufifocount), Adpcm_h.ADPCM_CPUFIFO_SIZE - 16) < 0 ? 8 : 0;
        }
        return (ldu8(ad + _ADPCM.status) | brdy) & ldu8(ad + _ADPCM.mask) | ldu8(ad + _ADPCM.play);
    }
}
