// ported from np2kai: sound/rhythmc.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.PMIXDAT;
import vavi.apps.np2kai2.struct.PMIXHDR;
import vavi.apps.np2kai2.struct.PMIXTRK;
import vavi.apps.np2kai2.struct.RHYTHMCFG;
import vavi.apps.np2kai2.struct._RHYTHM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * rhythmc.c
 */
@SuppressWarnings("unused")
public final class Rhythmc {

    private Rhythmc() {}

    public static final int file_2608bd = alloc(12, 4);
    public static final int file_2608sd = alloc(12, 4);
    public static final int file_2608top = alloc(13, 4);
    public static final int file_2608hh = alloc(12, 4);
    public static final int file_2608tom = alloc(13, 4);
    public static final int file_2608rim = alloc(13, 4);
    public static final int rhythmfile = alloc(24, 4);
    public static final int rhythmcfg = alloc(RHYTHMCFG.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(file_2608bd, "2608_bd.wav");
        stz(file_2608sd, "2608_sd.wav");
        stz(file_2608top, "2608_top.wav");
        stz(file_2608hh, "2608_hh.wav");
        stz(file_2608tom, "2608_tom.wav");
        stz(file_2608rim, "2608_rim.wav");
        init32(rhythmfile, file_2608bd, file_2608sd, file_2608top, file_2608hh, file_2608tom, file_2608rim);
    }

    public static void rhythm_initialize(int rate) {
        int i = 0;
        Libc.memset(rhythmcfg, 0, RHYTHMCFG.SIZEOF);
        st32(rhythmcfg + RHYTHMCFG.rate, rate);
        for (i = 0; Integer.compareUnsigned(i, 96) < 0; i++) {
            st32(rhythmcfg + RHYTHMCFG.voltbl + i * 4, (int) (long) (32768.0 * Libc.pow(2.0, (double) (i & 0xffffffffL) * -3.0 / 40.0)));
        }
    }

    public static void rhythm_deinitialize() {
        int i = 0;
        int ptr = 0;
        for (i = 0; Integer.compareUnsigned(i, 6) < 0; i++) {
            ptr = ld32(rhythmcfg + RHYTHMCFG.pcm + i * PMIXDAT.SIZEOF + PMIXDAT.sample);
            st32(rhythmcfg + RHYTHMCFG.pcm + i * PMIXDAT.SIZEOF + PMIXDAT.sample, 0);
            if (ptr != 0) {
                Libc.free(ptr);
            }
        }
    }

    public static void rhythm_load() {
        final int fp = enter(4096);
        int i = 0;
        final int path = fp + 0;
        for (i = 0; i < 6; i++) {
            if (ld32(rhythmcfg + RHYTHMCFG.pcm + i * PMIXDAT.SIZEOF + PMIXDAT.sample) == 0) {
                Pccore.getbiospath(path, ld32(rhythmfile + i * 4), 4096 / 1);
                Pcmmix.pcmmix_regfile(rhythmcfg + RHYTHMCFG.pcm + i * PMIXDAT.SIZEOF, path, ld32(rhythmcfg + RHYTHMCFG.rate));
            }
        }
        leave(fp + 4096);
    }

    public static int rhythm_getcaps() {
        int ret = 0;
        int i = 0;
        ret = 0;
        for (i = 0; Integer.compareUnsigned(i, 6) < 0; i++) {
            if (ld32(rhythmcfg + RHYTHMCFG.pcm + i * PMIXDAT.SIZEOF + PMIXDAT.sample) != 0) {
                ret |= 1 << i;
            }
        }
        return ret;
    }

    public static void rhythm_setvol(int vol) {
        st32(rhythmcfg + RHYTHMCFG.vol, vol);
    }

    public static void rhythm_reset(int rhy) {
        Libc.memset(rhy, 0, _RHYTHM.SIZEOF);
    }

    public static void rhythm_bind(int rhy) {
        int i = 0;
        rhythm_load();
        st32(rhy + _RHYTHM.hdr + PMIXHDR.enable, 0x3f);
        for (i = 0; Integer.compareUnsigned(i, 6) < 0; i++) {
            copy(rhy + _RHYTHM.trk + i * PMIXTRK.SIZEOF + PMIXTRK.data, rhythmcfg + RHYTHMCFG.pcm + i * PMIXDAT.SIZEOF, PMIXDAT.SIZEOF);
        }
        rhythm_update(rhy);
        Sound.sound_streamregist(rhy, Pcmmix.fp_pcmmix_getpcm);
    }

    public static void rhythm_update(int rhy) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 6) < 0; i++) {
            st32(rhy + _RHYTHM.trk + i * PMIXTRK.SIZEOF + PMIXTRK.volume, ld32(rhythmcfg + RHYTHMCFG.voltbl + (ld32(rhy + _RHYTHM.vol) + ldu8(rhy + _RHYTHM.trkvol + i)) * 4) * ld32(rhythmcfg + RHYTHMCFG.vol) >>> 10);
        }
    }

    public static void rhythm_setreg(int rhy, int reg, int value) {
        int trk = 0;
        int bit = 0;
        if (reg == 0x10) {
            Sound.sound_sync();
            trk = rhy + _RHYTHM.trk;
            bit = 0x01;
            do {
                if ((value & bit) != 0) {
                    if ((value & 0x80) != 0) {
                        st32(rhy + _RHYTHM.hdr + PMIXHDR.playing, ld32(rhy + _RHYTHM.hdr + PMIXHDR.playing) & ~bit);
                    } else if (ld32(trk + PMIXTRK.data + PMIXDAT.sample) != 0) {
                        st32(trk + PMIXTRK.pcm, ld32(trk + PMIXTRK.data + PMIXDAT.sample));
                        st32(trk + PMIXTRK.remain, ld32(trk + PMIXTRK.data + PMIXDAT.samples));
                        st32(rhy + _RHYTHM.hdr + PMIXHDR.playing, ld32(rhy + _RHYTHM.hdr + PMIXHDR.playing) | bit);
                    }
                }
                trk += PMIXTRK.SIZEOF;
                bit = bit << 1 & 0xff;
            } while (bit < 0x40);
        } else if (reg == 0x11) {
            Sound.sound_sync();
            st32(rhy + _RHYTHM.vol, ~value & 0x3f);
            rhythm_update(rhy);
        } else if (Integer.compareUnsigned(reg, 0x18) >= 0 && Integer.compareUnsigned(reg, 0x1e) < 0) {
            Sound.sound_sync();
            trk = rhy + _RHYTHM.trk + (reg - 0x18) * PMIXTRK.SIZEOF;
            st32(trk + PMIXTRK.flag, ((value & 0x80) >> 7) + ((value & 0x40) >> 5));
            value = ~value & 0x1f;
            st8(rhy + _RHYTHM.trkvol + (reg - 0x18), value);
            st32(trk + PMIXTRK.volume, ld32(rhythmcfg + RHYTHMCFG.voltbl + (ld32(rhy + _RHYTHM.vol) + value) * 4) * ld32(rhythmcfg + RHYTHMCFG.vol) >>> 10);
        }
    }
}
