// ported from np2kai: cbus/amd98.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.io.Pit;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.Pcmmix;
import vavi.apps.np2kai2.sound.Pcmmix_h;
import vavi.apps.np2kai2.sound.Psggenc;
import vavi.apps.np2kai2.sound.Psggeng;
import vavi.apps.np2kai2.sound.S98;
import vavi.apps.np2kai2.sound.S98_h;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.AMD98;
import vavi.apps.np2kai2.struct.AMD98_anon;
import vavi.apps.np2kai2.struct.Anon_Amd98;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PMIXDAT;
import vavi.apps.np2kai2.struct.PMIXHDR;
import vavi.apps.np2kai2.struct.PMIXTRK;
import vavi.apps.np2kai2.struct.PSGREG;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.struct._PSGGEN;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * amd98.c
 */
@SuppressWarnings("unused")
public final class Amd98 {

    private Amd98() {}

    public static final int g_amd98 = alloc(AMD98.SIZEOF, 4);
    /**
     * ないよりあったほーが良い程度のリズム…
     */
    public static final int amd98r = alloc(Anon_Amd98.SIZEOF, 4);
    public static int rapids = 0;

    public static final int fp_amd98int = fn((Fn.V_I) Amd98::amd98int);
    public static final int fp_amd_ida = fn((Fn.I_I) Amd98::amd_ida);
    public static final int fp_amd_idb = fn((Fn.I_I) Amd98::amd_idb);
    public static final int fp_amd_od8 = fn((Fn.V_II) Amd98::amd_od8);
    public static final int fp_amd_od9 = fn((Fn.V_II) Amd98::amd_od9);
    public static final int fp_amd_oda = fn((Fn.V_II) Amd98::amd_oda);
    public static final int fp_amd_odb = fn((Fn.V_II) Amd98::amd_odb);
    public static final int fp_amd_odc = fn((Fn.V_II) Amd98::amd_odc);
    public static final int fp_amd_ode = fn((Fn.V_II) Amd98::amd_ode);

    public static int amd98_getjoy(int no) {
        int ret = 0;
        rapids = rapids ^ 0xf0;
        ret = 0xff;
        if (no == 1) {
            ret = ret & (0xff | rapids & 0x30);
            if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) == 1) {
                ret = ret & Keystat.keystat_getjoy();
            }
        } else {
            if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) == 2) {
                ret = ret & Keystat.keystat_getjoy();
            }
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.BTN_RAPID) != 0) {
            ret = ret | rapids;
        }
        // rapidと非rapidを合成
        ret = ret & (ret >> 2 | ~0x30);
        if (ldu8(Pccore.np2cfg + NP2CFG.BTN_MODE) != 0) {
            int bit1 = (ret & 0x20) >> 1;
            int bit2 = (ret & 0x10) << 1;
            ret = ret & ~0x30 | bit1 | bit2;
        }
        return ret;
    }

    public static void pcmmake1(int dat, int rate, int vol, double hz, double env) {
        int i = 0;
        double x = 0;
        double y = 0;
        double slast = 0;
        double s = 0;
        double v = 0;
        int size = 0;
        int ptr = 0;
        x = 44100.0 * 2.0 * 3.14159265358979323846 / ((double) (rate & 0xffffffffL) * hz);
        y = 44100.0 / 256.0 / (double) (rate & 0xffffffffL);
        slast = 0.0;
        for (i = 0; Integer.compareUnsigned(i, rate) < 0; i++) {
            s = Libc.sin(x * (double) (i & 0xffffffffL));
            v = Libc.pow(env, (double) (i & 0xffffffffL) * y) * (double) vol;
            if (v < 128.0 && slast < 0.0 && s >= 0.0) {
                break;
            }
            slast = s;
        }
        size = i;
        if (size == 0) {
            return;
        }
        ptr = Libc.malloc(size * 2);
        if (ptr == 0) {
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, size) < 0; i++) {
            s = Libc.sin(x * (double) (i & 0xffffffffL));
            v = Libc.pow(env, (double) (i & 0xffffffffL) * y) * (double) vol;
            st16(ptr + i * 2, (short) ((int) (s * v)));
        }
        st32(dat + PMIXDAT.sample, ptr);
        st32(dat + PMIXDAT.samples, size);
    }

    public static void pcmmake2(int dat, int rate, int vol, double hz, double env, double k) {
        int i = 0;
        double x = 0;
        double y = 0;
        double p = 0;
        double s = 0;
        double slast = 0;
        double v = 0;
        int size = 0;
        int ptr = 0;
        x = 2.0 * 3.14159265358979323846 * hz / (double) (rate & 0xffffffffL);
        y = 44100.0 / 256.0 / (double) (rate & 0xffffffffL);
        p = 0.0;
        slast = 0.0;
        for (i = 0; Integer.compareUnsigned(i, rate) < 0; i++) {
            p += x * Libc.pow(k, (double) (i & 0xffffffffL) * y);
            s = Libc.sin(p);
            v = Libc.pow(env, (double) (i & 0xffffffffL) * y) * (double) vol;
            if (v < 128.0 && slast < 0.0 && s >= 0.0) {
                break;
            }
            slast = s;
        }
        size = i;
        if (size == 0) {
            return;
        }
        ptr = Libc.malloc(size * 2);
        if (ptr == 0) {
            return;
        }
        p = 0.0;
        for (i = 0; Integer.compareUnsigned(i, size) < 0; i++) {
            p += x * Libc.pow(k, (double) (i & 0xffffffffL) * y);
            s = Libc.sin(p);
            v = Libc.pow(env, (double) (i & 0xffffffffL) * y) * (double) vol;
            st16(ptr + i * 2, (short) ((int) (s * v)));
        }
        st32(dat + PMIXDAT.sample, ptr);
        st32(dat + PMIXDAT.samples, size);
    }

    /**
     * Initialize
     * @param[in] rate The sample rate, in samples per second (hertz)
     */
    public static void amd98_initialize(int rate) {
        Libc.memset(amd98r, 0, Anon_Amd98.SIZEOF);
        st32(amd98r + Anon_Amd98.rate, rate);
    }

    /**
     * Deinitialize
     */
    public static void amd98_deinitialize() {
        int i = 0;
        int ptr = 0;
        st32(amd98r + Anon_Amd98.hdr + PMIXHDR.enable, 0);
        for (i = 0; i < 4; i++) {
            ptr = ld32(amd98r + Anon_Amd98.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data + PMIXDAT.sample);
            st32(amd98r + Anon_Amd98.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data + PMIXDAT.sample, 0);
            if (ptr != 0) {
                Libc.free(ptr);
            }
        }
    }

    public static void amd98_rhythmload() {
        int i = 0;
        if (ld32(amd98r + Anon_Amd98.hdr + PMIXHDR.enable) == 0) {
            st32(amd98r + Anon_Amd98.hdr + PMIXHDR.enable, 0x0f);
            // bd
            pcmmake1(amd98r + Anon_Amd98.trk + PMIXTRK.data, ld32(amd98r + Anon_Amd98.rate), 24000, 889.0476190476, 0.9446717478);
            // lt
            pcmmake2(amd98r + Anon_Amd98.trk + 1 * PMIXTRK.SIZEOF + PMIXTRK.data, ld32(amd98r + Anon_Amd98.rate), 6400, 172.9411764706, 0.8665145391, 0.9960000000);
            // ht
            pcmmake2(amd98r + Anon_Amd98.trk + 2 * PMIXTRK.SIZEOF + PMIXTRK.data, ld32(amd98r + Anon_Amd98.rate), 9600, 213.0000000000, 0.8665145391, 0.9960000000);
            // sd
            pcmmake1(amd98r + Anon_Amd98.trk + 3 * PMIXTRK.SIZEOF + PMIXTRK.data, ld32(amd98r + Anon_Amd98.rate), 12000, 255.4400000000, 0.8538230481);
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                st32(amd98r + Anon_Amd98.trk + i * PMIXTRK.SIZEOF + PMIXTRK.flag, Pcmmix_h.PMIXFLAG_L | Pcmmix_h.PMIXFLAG_R);
                st32(amd98r + Anon_Amd98.trk + i * PMIXTRK.SIZEOF + PMIXTRK.volume, 1 << 12);
            }
        }
    }

    public static void amd98_rhythm(int map) {
        int trk = 0;
        int bit = 0;
        map &= 0x0f;
        if (map == 0) {
            return;
        }
        Sound.sound_sync();
        trk = amd98r + Anon_Amd98.trk;
        bit = 0x01;
        do {
            if ((map & bit) != 0 && ld32(trk + PMIXTRK.data + PMIXDAT.sample) != 0) {
                st32(trk + PMIXTRK.pcm, ld32(trk + PMIXTRK.data + PMIXDAT.sample));
                st32(trk + PMIXTRK.remain, ld32(trk + PMIXTRK.data + PMIXDAT.samples));
                st32(amd98r + Anon_Amd98.hdr + PMIXHDR.playing, ld32(amd98r + Anon_Amd98.hdr + PMIXHDR.playing) | bit);
            }
            trk += PMIXTRK.SIZEOF;
            bit <<= 1;
        } while (Integer.compareUnsigned(bit, 0x10) < 0);
    }

    public static void setamd98event(int cnt, int absolute) {
        if (Integer.compareUnsigned(cnt, 8) > 0) {
            cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        } else {
            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16;
        }
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) == 0) {
            cnt = Integer.divideUnsigned(cnt * 16, 13);
        }
        Nevent.nevent_set(Nevent_h.NEVENT_MUSICGEN, cnt, fp_amd98int, absolute);
    }

    /**
     * Interrupt
     * @param[in] item A pointer to an event-item structure
     */
    public static void amd98int(int item) {
        int pitch = 0;
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            pitch = Iocore.pit + _PIT.ch + 4 * _PITCH.SIZEOF;
            if ((ldu8(pitch + _PITCH.ctrl) & 0x0c) == 0x04) {
                // レートジェネレータ
                setamd98event(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_RELATIVE);
            }
        }
        Pic.pic_setirq(0x0d);
    }

    /**
     * ---- I/O
     */
    public static void amd_od8(int port, int dat) {
        st8(g_amd98 + AMD98.s + AMD98_anon.psg1reg, dat);
    }

    public static void amd_od9(int port, int dat) {
        st8(g_amd98 + AMD98.s + AMD98_anon.psg2reg, dat);
    }

    public static void amd_oda(int port, int dat) {
        int addr = 0;
        addr = ldu8(g_amd98 + AMD98.s + AMD98_anon.psg1reg);
        if (Integer.compareUnsigned(addr, 0x10) < 0) {
            if (Integer.compareUnsigned(addr, 0x0e) < 0) {
                S98.S98_put(S98_h.NORMAL2608, addr, dat);
            }
            S98.S98_put(S98_h.NORMAL2608, addr, dat);
            Psggenc.psggen_setreg(g_amd98 + AMD98.psg, addr, dat);
        }
    }

    public static void amd_odb(int port, int dat) {
        int addr = 0;
        addr = ldu8(g_amd98 + AMD98.s + AMD98_anon.psg2reg);
        if (Integer.compareUnsigned(addr, 0x0e) < 0) {
            S98.S98_put(S98_h.NORMAL2608_2, addr, dat);
            Psggenc.psggen_setreg(g_amd98 + AMD98.psg + 1 * _PSGGEN.SIZEOF, addr, dat);
        } else if (addr == 0x0f) {
            int b = 0;
            b = ldu8(g_amd98 + AMD98.psg + 1 * _PSGGEN.SIZEOF + _PSGGEN.reg + PSGREG.io2);
            if ((b & 1) > (dat & 1)) {
                b = b & 0xc2;
                if (b == 0x42) {
                    st8(g_amd98 + AMD98.s + AMD98_anon.psg3reg, ldu8(g_amd98 + AMD98.psg + _PSGGEN.reg + PSGREG.io2));
                } else if (b == 0x40) {
                    if (ldu8(g_amd98 + AMD98.s + AMD98_anon.psg3reg) < 0x0e) {
                        S98.S98_put(S98_h.NORMAL2608_3, ldu8(g_amd98 + AMD98.s + AMD98_anon.psg3reg), ldu8(g_amd98 + AMD98.psg + _PSGGEN.reg + PSGREG.io2));
                        Psggenc.psggen_setreg(g_amd98 + AMD98.psg + 2 * _PSGGEN.SIZEOF, ldu8(g_amd98 + AMD98.s + AMD98_anon.psg3reg), ldu8(g_amd98 + AMD98.psg + _PSGGEN.reg + PSGREG.io2));
                    } else if (ldu8(g_amd98 + AMD98.s + AMD98_anon.psg3reg) == 0x0f) {
                        amd98_rhythm(ldu8(g_amd98 + AMD98.psg + _PSGGEN.reg + PSGREG.io2));
                    }
                }
            }
            st8(g_amd98 + AMD98.psg + 1 * _PSGGEN.SIZEOF + _PSGGEN.reg + PSGREG.io2, dat);
        }
    }

    public static void amd_odc(int port, int dat) {
        int pitch = 0;
        pitch = Iocore.pit + _PIT.ch + 4 * _PITCH.SIZEOF;
        if (Pit.pit_setcount(pitch, dat) != 0) {
            return;
        }
        setamd98event(ldu16(pitch + _PITCH.value), Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void amd_ode(int port, int dat) {
        Pit.pit_setflag(Iocore.pit + _PIT.ch + 4 * _PITCH.SIZEOF, dat);
    }

    public static int amd_ida(int port) {
        int addr = 0;
        addr = ldu8(g_amd98 + AMD98.s + AMD98_anon.psg1reg);
        if (Integer.compareUnsigned(addr, 0x0e) < 0) {
            return Psggenc.psggen_getreg(g_amd98 + AMD98.psg, addr);
        } else if (addr == 0x0e) {
            return amd98_getjoy(1);
        } else if (addr == 0x0f) {
            return ldu8(g_amd98 + AMD98.psg + _PSGGEN.reg + PSGREG.io2);
        }
        return 0xff;
    }

    public static int amd_idb(int port) {
        int addr = 0;
        addr = ldu8(g_amd98 + AMD98.s + AMD98_anon.psg2reg);
        if (Integer.compareUnsigned(addr, 0x0e) < 0) {
            return Psggenc.psggen_getreg(g_amd98 + AMD98.psg + 1 * _PSGGEN.SIZEOF, addr);
        } else if (addr == 0x0e) {
            return amd98_getjoy(2);
        } else if (addr == 0x0f) {
            return ldu8(g_amd98 + AMD98.psg + 1 * _PSGGEN.SIZEOF + _PSGGEN.reg + PSGREG.io2);
        }
        return 0xff;
    }

    /**
     * ---- Interface
     */
    public static void psgpanset(int psg) {
        Psggenc.psggen_setpan(psg, 0, 1);
        Psggenc.psggen_setpan(psg, 1, 0);
        Psggenc.psggen_setpan(psg, 2, 2);
    }

    /**
     * Reset
     * @param[in] pConfig A pointer to a configure structure
     */
    public static void amd98_reset(int pConfig) {
        int i = 0;
        Libc.memset(g_amd98, 0, AMD98.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 3 * _PSGGEN.SIZEOF / _PSGGEN.SIZEOF) < 0; i++) {
            Psggenc.psggen_reset(g_amd98 + AMD98.psg + i * _PSGGEN.SIZEOF);
        }
    }

    /**
     * Bind
     */
    public static void amd98_bind() {
        int i = 0;
        amd98_rhythmload();
        for (i = 0; Integer.compareUnsigned(i, 3 * _PSGGEN.SIZEOF / _PSGGEN.SIZEOF) < 0; i++) {
            psgpanset(g_amd98 + AMD98.psg + i * _PSGGEN.SIZEOF);
            Psggenc.psggen_restore(g_amd98 + AMD98.psg + i * _PSGGEN.SIZEOF);
            Sound.sound_streamregist(g_amd98 + AMD98.psg + i * _PSGGEN.SIZEOF, Psggeng.fp_psggen_getpcm);
        }
        Sound.sound_streamregist(amd98r, Pcmmix.fp_pcmmix_getpcm);
        Iocore.iocore_attachout(0xd8, fp_amd_od8);
        Iocore.iocore_attachout(0xd9, fp_amd_od9);
        Iocore.iocore_attachout(0xda, fp_amd_oda);
        Iocore.iocore_attachout(0xdb, fp_amd_odb);
        Iocore.iocore_attachout(0xdc, fp_amd_odc);
        Iocore.iocore_attachout(0xde, fp_amd_ode);
        Iocore.iocore_attachinp(0xda, fp_amd_ida);
        Iocore.iocore_attachinp(0xdb, fp_amd_idb);
    }

    public static void amd98_unbind() {
        Iocore.iocore_detachout(0xd8);
        Iocore.iocore_detachout(0xd9);
        Iocore.iocore_detachout(0xda);
        Iocore.iocore_detachout(0xdb);
        Iocore.iocore_detachout(0xdc);
        Iocore.iocore_detachout(0xde);
        Iocore.iocore_detachinp(0xda);
        Iocore.iocore_detachinp(0xdb);
    }

    /**
     * state save
     */
    public static int amd98_sfsave(int sfh, int tbl) {
        int ret = 0;
        int i = 0;
        // register
        ret = Statsave.statflag_write(sfh, g_amd98 + AMD98.s, AMD98_anon.SIZEOF);
        // psg
        for (i = 0; Integer.compareUnsigned(i, 3 * _PSGGEN.SIZEOF / _PSGGEN.SIZEOF) < 0; i++) {
            ret |= Statsave.statflag_write(sfh, g_amd98 + AMD98.psg + i * _PSGGEN.SIZEOF + _PSGGEN.reg, PSGREG.SIZEOF);
        }
        return ret;
    }

    /**
     * state load
     */
    public static int amd98_sfload(int sfh, int tbl) {
        int ret = 0;
        int i = 0;
        // register
        ret = Statsave.statflag_read(sfh, g_amd98 + AMD98.s, AMD98_anon.SIZEOF);
        // psg
        for (i = 0; Integer.compareUnsigned(i, 3 * _PSGGEN.SIZEOF / _PSGGEN.SIZEOF) < 0; i++) {
            ret |= Statsave.statflag_read(sfh, g_amd98 + AMD98.psg + i * _PSGGEN.SIZEOF + _PSGGEN.reg, PSGREG.SIZEOF);
        }
        return ret;
    }
}
