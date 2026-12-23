// ported from np2kai: sound/beepg.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.struct.BEEPCFG;
import vavi.apps.np2kai2.struct.BPEVENT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._BEEP;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * beepg.c
 */
@SuppressWarnings("unused")
public final class Beepg {

    private Beepg() {}

    public static int beepOffsetCounter = 0;
    public static int beepOffsetSum = 0;
    public static int beepOffset = 0;

    public static final int fp_beep_getpcm = fn((Fn.V_III) Beepg::beep_getpcm);

    public static void pushBeepOffsetData(int data) {
        if (ldu8(Pccore.np2cfg + NP2CFG.nbeepofs) != 0) {
            beepOffsetSum += data;
            beepOffsetCounter++;
            beepOffset = beepOffsetSum / beepOffsetCounter;
        }
    }

    public static void resetBeepOffsetData() {
        beepOffsetCounter = 0;
        beepOffsetSum = 0;
        beepOffset = 0;
    }

    public static void oneshot(int bp, int pcm, int count) {
        int volM = 0;
        int samp = 0;
        int firsttime = ld32(Beepc.beep_time + ld32(bp + _BEEP.beep_data_curr_loc) * 4);
        int time = firsttime;
        int bound = 0;
        int curBeepOffset = beepOffset;
        if (ldu8(Pccore.np2cfg + NP2CFG.nbeepofs) == 0) {
            curBeepOffset = 0x2500 * ld32(Beepc.beepcfg + BEEPCFG.vol);
        }
        volM = ldu8(Pccore.np2cfg + NP2CFG.vol_master);
        if (ld32(bp + _BEEP.beep_data_load_loc) != 0) {
            bound = Integer.divideUnsigned(ld32(Beepc.beep_time + (ld32(bp + _BEEP.beep_data_load_loc) - 1) * 4) - firsttime, count);
        } else {
            bound = Integer.divideUnsigned(ld32(Beepc.beep_time + 4194300) - firsttime, count);
        }
        while (count-- != 0) {
            while (Integer.compareUnsigned(time, ld32(Beepc.beep_time + ld32(bp + _BEEP.beep_data_curr_loc) * 4)) >= 0 && ld32(bp + _BEEP.beep_data_curr_loc) != ld32(bp + _BEEP.beep_data_load_loc)) {
                st32(bp + _BEEP.beep_data_curr_loc, ld32(bp + _BEEP.beep_data_curr_loc) + 1);
                if (Integer.compareUnsigned(ld32(bp + _BEEP.beep_data_curr_loc), 0x100000) >= 0) {
                    st32(bp + _BEEP.beep_data_curr_loc, 0);
                }
            }
            if (ld32(bp + _BEEP.beep_data_curr_loc) != 0) {
                samp = ldu16(Beepc.beep_data + (ld32(bp + _BEEP.beep_data_curr_loc) - 1) * 2);
            } else {
                samp = ldu16(Beepc.beep_data + 2097150);
            }
            samp = (int) ((double) samp / (double) 0x100 * (double) (0x5000 * ld32(Beepc.beepcfg + BEEPCFG.vol) & 0xffffffffL));
            if (beepOffsetCounter < 500 && ldu8(Pccore.np2cfg + NP2CFG.nbeepofs) != 0) {
                // 平均オフセット 500サンプルまでを見る
                pushBeepOffsetData(samp);
                curBeepOffset = beepOffset;
            }
            samp -= curBeepOffset;
            st32(pcm, ld32(pcm) + samp * volM / 100);
            st32(pcm + 4, ld32(pcm + 4) + samp * volM / 100);
            pcm += 8;
            time += bound;
        }
    }

    public static void rategenerator(int bp, int pcm, int count) {
        int vol = 0;
        int volM = 0;
        int bev = 0;
        int samp = 0;
        int remain = 0;
        int clk = 0;
        int event = 0;
        int r = 0;
        volM = ldu8(Pccore.np2cfg + NP2CFG.vol_master);
        vol = ld32(Beepc.beepcfg + BEEPCFG.vol);
        bev = bp + _BEEP.event;
        if (ld32(bp + _BEEP.events) != 0) {
            st32(bp + _BEEP.events, ld32(bp + _BEEP.events) - 1);
            clk = ld32(bev + BPEVENT.clock);
            event = ld32(bev + BPEVENT.enable);
            bev += BPEVENT.SIZEOF;
        } else {
            clk = 0x40000000;
            event = ld32(bp + _BEEP.lastenable);
        }
        do {
            if (clk >= 1 << 16) {
                r = clk >> 16;
                r = Integer.compareUnsigned(r, count) < 0 ? r : count;
                clk = clk - (r << 16);
                count -= r;
                if (ld32(bp + _BEEP.lastenable) != 0) {
                    do {
                        samp = (ldu16(bp + _BEEP.cnt) & 0x8000) != 0 ? 1 : -1;
                        st16(bp + _BEEP.cnt, ldu16(bp + _BEEP.cnt) + ldu16(bp + _BEEP.hz) & 0xffff);
                        samp += (ldu16(bp + _BEEP.cnt) & 0x8000) != 0 ? 1 : -1;
                        st16(bp + _BEEP.cnt, ldu16(bp + _BEEP.cnt) + ldu16(bp + _BEEP.hz) & 0xffff);
                        samp += (ldu16(bp + _BEEP.cnt) & 0x8000) != 0 ? 1 : -1;
                        st16(bp + _BEEP.cnt, ldu16(bp + _BEEP.cnt) + ldu16(bp + _BEEP.hz) & 0xffff);
                        samp += (ldu16(bp + _BEEP.cnt) & 0x8000) != 0 ? 1 : -1;
                        st16(bp + _BEEP.cnt, ldu16(bp + _BEEP.cnt) + ldu16(bp + _BEEP.hz) & 0xffff);
                        samp *= vol;
                        samp <<= 10 - 2;
                        if (samp > 32767) {
                            samp = 0;
                        }
                        // XXX: 処理落ち時のノイズ回避 np21w ver0.86 rev42
                        if (samp < -32768) {
                            samp = 0;
                        }
                        // XXX: 処理落ち時のノイズ回避 np21w ver0.86 rev42
                        st32(pcm, ld32(pcm) + samp * volM / 100);
                        st32(pcm + 4, ld32(pcm + 4) + samp * volM / 100);
                        pcm += 8;
                    } while (--r != 0);
                } else {
                    pcm += 2 * r * 4;
                }
            } else {
                remain = 1 << 16;
                samp = 0;
                while (remain >= clk) {
                    remain -= clk;
                    if (ld32(bp + _BEEP.lastenable) != 0) {
                        samp += clk;
                    }
                    st32(bp + _BEEP.lastenable, event);
                    st16(bp + _BEEP.cnt, 0);
                    if (ld32(bp + _BEEP.events) != 0) {
                        st32(bp + _BEEP.events, ld32(bp + _BEEP.events) - 1);
                        clk = ld32(bev + BPEVENT.clock);
                        event = ld32(bev + BPEVENT.enable);
                        bev += BPEVENT.SIZEOF;
                    } else {
                        clk = 0x40000000;
                    }
                }
                clk -= remain;
                if (ld32(bp + _BEEP.lastenable) != 0) {
                    samp += remain;
                }
                samp *= vol;
                samp >>= 16 - 10;
                if (samp > 32767) {
                    samp = 0;
                }
                // XXX: 処理落ち時のノイズ回避 np21w ver0.86 rev42
                if (samp < -32768) {
                    samp = 0;
                }
                // XXX: 処理落ち時のノイズ回避 np21w ver0.86 rev42
                st32(pcm, ld32(pcm) + samp * volM / 100);
                st32(pcm + 4, ld32(pcm + 4) + samp * volM / 100);
                pcm += 8;
                count--;
            }
        } while (count != 0);
        st32(bp + _BEEP.lastenable, event);
        st32(bp + _BEEP.events, 0);
    }

    public static void beep_getpcm(int bp, int pcm, int count) {
        if (count != 0 && ld32(Beepc.beepcfg + BEEPCFG.vol) != 0) {
            if (ldu8(bp + _BEEP.mode) == 0) {
                if (ld32(bp + _BEEP.events) != 0) {
                    oneshot(bp, pcm, count);
                }
            } else if (ldu8(bp + _BEEP.mode) == 1) {
                rategenerator(bp, pcm, count);
            }
        }
    }
}
