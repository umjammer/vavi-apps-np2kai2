// ported from np2kai: sound/pcm86g.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pcm86g.c
 */
@SuppressWarnings("unused")
public final class Pcm86g {

    private Pcm86g() {}

    public static final int fp_pcm86gen_getpcm = fn((Fn.V_III) Pcm86g::pcm86gen_getpcm);

    public static void pcm86mono16(int pcm86, int lpBuffer, int nCount) {
        L1: {
            if (ld32(pcm86 + _PCM86.div) < Pcm86_h.PCM86_DIVENV) {
                do {
                    int smp = 0;
                    if (ld32(pcm86 + _PCM86.divremain) < 0) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 2);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            dat |= ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) + 1 & Pcm86_h.PCM86_BUFMSK));
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 2);
                        }
                        st32(pcm86 + _PCM86.lastsmp, ld32(pcm86 + _PCM86.smp));
                        st32(pcm86 + _PCM86.smp, dat);
                    }
                    smp = ld32(pcm86 + _PCM86.lastsmp) * ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.smp) * (ld32(pcm86 + _PCM86.divremain) - Pcm86_h.PCM86_DIVENV);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div));
                } while (--nCount != 0);
            } else {
                do {
                    int smp = 0;
                    smp = ld32(pcm86 + _PCM86.smp) * (ld32(pcm86 + _PCM86.divremain) * -1);
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                    while (true) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 2);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            dat |= ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) + 1 & Pcm86_h.PCM86_BUFMSK));
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 2);
                        }
                        st32(pcm86 + _PCM86.lastsmp, ld32(pcm86 + _PCM86.smp));
                        st32(pcm86 + _PCM86.smp, dat);
                        if (ld32(pcm86 + _PCM86.divremain) > ld32(pcm86 + _PCM86.div2)) {
                            st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                            smp += ld32(pcm86 + _PCM86.smp) * ld32(pcm86 + _PCM86.div2);
                        } else {
                            break;
                        }
                    }
                    smp += ld32(pcm86 + _PCM86.smp) * ld32(pcm86 + _PCM86.divremain);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                } while (--nCount != 0);
            }
            return;
        }
        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) + 2);
        st32(pcm86 + _PCM86.divremain, 0);
        st32(pcm86 + _PCM86.smp, 0);
        st32(pcm86 + _PCM86.lastsmp, 0);
    }

    public static void pcm86stereo16(int pcm86, int lpBuffer, int nCount) {
        L1: {
            if (ld32(pcm86 + _PCM86.div) < Pcm86_h.PCM86_DIVENV) {
                do {
                    int smp = 0;
                    if (ld32(pcm86 + _PCM86.divremain) < 0) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 4);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            dat |= ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) + 1 & Pcm86_h.PCM86_BUFMSK));
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 2);
                        }
                        st32(pcm86 + _PCM86.lastsmp_l, ld32(pcm86 + _PCM86.smp_l));
                        st32(pcm86 + _PCM86.smp_l, dat);
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            dat |= ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) + 1 & Pcm86_h.PCM86_BUFMSK));
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 2);
                        }
                        st32(pcm86 + _PCM86.lastsmp_r, ld32(pcm86 + _PCM86.smp_r));
                        st32(pcm86 + _PCM86.smp_r, dat);
                    }
                    smp = ld32(pcm86 + _PCM86.lastsmp_l) * ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.smp_l) * (ld32(pcm86 + _PCM86.divremain) - Pcm86_h.PCM86_DIVENV);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    smp = ld32(pcm86 + _PCM86.lastsmp_r) * ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.smp_r) * (ld32(pcm86 + _PCM86.divremain) - Pcm86_h.PCM86_DIVENV);
                    st32(lpBuffer + 4, ld32(lpBuffer + 4) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div));
                } while (--nCount != 0);
            } else {
                do {
                    int smp_l = 0;
                    int smp_r = 0;
                    smp_l = ld32(pcm86 + _PCM86.smp_l) * (ld32(pcm86 + _PCM86.divremain) * -1);
                    smp_r = ld32(pcm86 + _PCM86.smp_r) * (ld32(pcm86 + _PCM86.divremain) * -1);
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                    while (true) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 4);
                        // if (pcm86->realbuf < 4) // ???
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            dat |= ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) + 1 & Pcm86_h.PCM86_BUFMSK));
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 2);
                        }
                        st32(pcm86 + _PCM86.lastsmp_l, ld32(pcm86 + _PCM86.smp_l));
                        st32(pcm86 + _PCM86.smp_l, dat);
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            dat |= ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) + 1 & Pcm86_h.PCM86_BUFMSK));
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 2);
                        }
                        st32(pcm86 + _PCM86.lastsmp_r, ld32(pcm86 + _PCM86.smp_r));
                        st32(pcm86 + _PCM86.smp_r, dat);
                        if (ld32(pcm86 + _PCM86.divremain) > ld32(pcm86 + _PCM86.div2)) {
                            st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                            smp_l += ld32(pcm86 + _PCM86.smp_l) * ld32(pcm86 + _PCM86.div2);
                            smp_r += ld32(pcm86 + _PCM86.smp_r) * ld32(pcm86 + _PCM86.div2);
                        } else {
                            break;
                        }
                    }
                    smp_l += ld32(pcm86 + _PCM86.smp_l) * ld32(pcm86 + _PCM86.divremain);
                    smp_r += ld32(pcm86 + _PCM86.smp_r) * ld32(pcm86 + _PCM86.divremain);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp_l >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    st32(lpBuffer + 4, ld32(lpBuffer + 4) + ((smp_r >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                } while (--nCount != 0);
            }
            return;
        }
        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) + 4);
        st32(pcm86 + _PCM86.divremain, 0);
        st32(pcm86 + _PCM86.smp_l, 0);
        st32(pcm86 + _PCM86.smp_r, 0);
        st32(pcm86 + _PCM86.lastsmp_l, 0);
        st32(pcm86 + _PCM86.lastsmp_r, 0);
    }

    public static void pcm86mono8(int pcm86, int lpBuffer, int nCount) {
        L1: {
            if (ld32(pcm86 + _PCM86.div) < Pcm86_h.PCM86_DIVENV) {
                do {
                    int smp = 0;
                    if (ld32(pcm86 + _PCM86.divremain) < 0) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 1);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 1);
                        }
                        st32(pcm86 + _PCM86.lastsmp, ld32(pcm86 + _PCM86.smp));
                        st32(pcm86 + _PCM86.smp, dat);
                    }
                    smp = ld32(pcm86 + _PCM86.lastsmp) * ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.smp) * (ld32(pcm86 + _PCM86.divremain) - Pcm86_h.PCM86_DIVENV);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div));
                } while (--nCount != 0);
            } else {
                do {
                    int smp = 0;
                    smp = ld32(pcm86 + _PCM86.smp) * (ld32(pcm86 + _PCM86.divremain) * -1);
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                    while (true) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 1);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 1);
                        }
                        st32(pcm86 + _PCM86.lastsmp, ld32(pcm86 + _PCM86.smp));
                        st32(pcm86 + _PCM86.smp, dat);
                        if (ld32(pcm86 + _PCM86.divremain) > ld32(pcm86 + _PCM86.div2)) {
                            st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                            smp += ld32(pcm86 + _PCM86.smp) * ld32(pcm86 + _PCM86.div2);
                        } else {
                            break;
                        }
                    }
                    smp += ld32(pcm86 + _PCM86.smp) * ld32(pcm86 + _PCM86.divremain);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                } while (--nCount != 0);
            }
            return;
        }
        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) + 1);
        st32(pcm86 + _PCM86.divremain, 0);
        st32(pcm86 + _PCM86.smp, 0);
        st32(pcm86 + _PCM86.lastsmp, 0);
    }

    public static void pcm86stereo8(int pcm86, int lpBuffer, int nCount) {
        L1: {
            if (ld32(pcm86 + _PCM86.div) < Pcm86_h.PCM86_DIVENV) {
                do {
                    int smp = 0;
                    if (ld32(pcm86 + _PCM86.divremain) < 0) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 2);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 1);
                        }
                        st32(pcm86 + _PCM86.lastsmp_l, ld32(pcm86 + _PCM86.smp_l));
                        st32(pcm86 + _PCM86.smp_l, dat);
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 1);
                        }
                        st32(pcm86 + _PCM86.lastsmp_r, ld32(pcm86 + _PCM86.smp_r));
                        st32(pcm86 + _PCM86.smp_r, dat);
                    }
                    smp = ld32(pcm86 + _PCM86.lastsmp_l) * ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.smp_l) * (ld32(pcm86 + _PCM86.divremain) - Pcm86_h.PCM86_DIVENV);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    smp = ld32(pcm86 + _PCM86.lastsmp_r) * ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.smp_r) * (ld32(pcm86 + _PCM86.divremain) - Pcm86_h.PCM86_DIVENV);
                    st32(lpBuffer + 4, ld32(lpBuffer + 4) + ((smp >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div));
                } while (--nCount != 0);
            } else {
                do {
                    int smp_l = 0;
                    int smp_r = 0;
                    smp_l = ld32(pcm86 + _PCM86.smp_l) * (ld32(pcm86 + _PCM86.divremain) * -1);
                    smp_r = ld32(pcm86 + _PCM86.smp_r) * (ld32(pcm86 + _PCM86.divremain) * -1);
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) + Pcm86_h.PCM86_DIVENV);
                    while (true) {
                        int dat = 0;
                        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) - 2);
                        if (ld32(pcm86 + _PCM86.realbuf) < 0) {
                            break L1;
                        }
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 1);
                        }
                        st32(pcm86 + _PCM86.lastsmp_l, ld32(pcm86 + _PCM86.smp_l));
                        st32(pcm86 + _PCM86.smp_l, dat);
                        {
                            dat = (byte) ldu8(pcm86 + _PCM86.buffer + (ld32(pcm86 + _PCM86.readpos) & Pcm86_h.PCM86_BUFMSK)) << 8;
                            st32(pcm86 + _PCM86.readpos, ld32(pcm86 + _PCM86.readpos) + 1);
                        }
                        st32(pcm86 + _PCM86.lastsmp_r, ld32(pcm86 + _PCM86.smp_r));
                        st32(pcm86 + _PCM86.smp_r, dat);
                        if (ld32(pcm86 + _PCM86.divremain) > ld32(pcm86 + _PCM86.div2)) {
                            st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                            smp_l += ld32(pcm86 + _PCM86.smp_l) * ld32(pcm86 + _PCM86.div2);
                            smp_r += ld32(pcm86 + _PCM86.smp_r) * ld32(pcm86 + _PCM86.div2);
                        } else {
                            break;
                        }
                    }
                    smp_l += ld32(pcm86 + _PCM86.smp_l) * ld32(pcm86 + _PCM86.divremain);
                    smp_r += ld32(pcm86 + _PCM86.smp_r) * ld32(pcm86 + _PCM86.divremain);
                    st32(lpBuffer, ld32(lpBuffer) + ((smp_l >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    st32(lpBuffer + 4, ld32(lpBuffer + 4) + ((smp_r >> 6) * ld32(pcm86 + _PCM86.volume) >> Pcm86_h.PCM86_DIVBIT + 4));
                    lpBuffer += 8;
                    st32(pcm86 + _PCM86.divremain, ld32(pcm86 + _PCM86.divremain) - ld32(pcm86 + _PCM86.div2));
                } while (--nCount != 0);
            }
            return;
        }
        st32(pcm86 + _PCM86.realbuf, ld32(pcm86 + _PCM86.realbuf) + 2);
        st32(pcm86 + _PCM86.divremain, 0);
        st32(pcm86 + _PCM86.smp_l, 0);
        st32(pcm86 + _PCM86.smp_r, 0);
        st32(pcm86 + _PCM86.lastsmp_l, 0);
        st32(pcm86 + _PCM86.lastsmp_r, 0);
    }

    public static void pcm86gen_getpcm(int pcm86, int lpBuffer, int nCount) {
        if (nCount != 0 && (ldu8(pcm86 + _PCM86.fifo) & 0x80) != 0 && ld32(pcm86 + _PCM86.div) != 0) {
            switch (ldu8(pcm86 + _PCM86.dactrl) & 0x70) {
            case 0x00:
                break;
            case 0x10:
                pcm86mono16(pcm86, lpBuffer + 4, nCount);
                break;
            case 0x20:
                pcm86mono16(pcm86, lpBuffer, nCount);
                break;
            case 0x30:
                pcm86stereo16(pcm86, lpBuffer, nCount);
                break;
            case 0x40:
                break;
            case 0x50:
                pcm86mono8(pcm86, lpBuffer + 4, nCount);
                break;
            case 0x60:
                pcm86mono8(pcm86, lpBuffer, nCount);
                break;
            case 0x70:
                pcm86stereo8(pcm86, lpBuffer, nCount);
                break;
            }
            Pcm86c.pcm86gen_checkbuf(pcm86, nCount);
        }
    }
}
