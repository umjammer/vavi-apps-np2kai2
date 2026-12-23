// ported from np2kai: sound/getsnd/getsndmn.mcr

package vavi.apps.np2kai2.sound.getsnd;

import vavi.apps.np2kai2.struct._GETSND;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * getsndmn.mcr
 */
@SuppressWarnings("unused")
public final class Getsndmn_mcr {

    private Getsndmn_mcr() {}

    public static final int fp_m16m16dn = fn((Fn.I_III) Getsndmn_mcr::m16m16dn);
    public static final int fp_m16m16nr = fn((Fn.I_III) Getsndmn_mcr::m16m16nr);
    public static final int fp_m16m16up = fn((Fn.I_III) Getsndmn_mcr::m16m16up);
    public static final int fp_m8m16dn = fn((Fn.I_III) Getsndmn_mcr::m8m16dn);
    public static final int fp_m8m16nr = fn((Fn.I_III) Getsndmn_mcr::m8m16nr);
    public static final int fp_m8m16up = fn((Fn.I_III) Getsndmn_mcr::m8m16up);
    public static final int fp_s16m16dn = fn((Fn.I_III) Getsndmn_mcr::s16m16dn);
    public static final int fp_s16m16nr = fn((Fn.I_III) Getsndmn_mcr::s16m16nr);
    public static final int fp_s16m16up = fn((Fn.I_III) Getsndmn_mcr::s16m16up);
    public static final int fp_s8m16dn = fn((Fn.I_III) Getsndmn_mcr::s8m16dn);
    public static final int fp_s8m16nr = fn((Fn.I_III) Getsndmn_mcr::s8m16nr);
    public static final int fp_s8m16up = fn((Fn.I_III) Getsndmn_mcr::s8m16up);

    public static int m8m16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2;
        st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - size);
        samp = ld32(trk + _GETSND.buf);
        do {
            int out = 0;
            out = ldu8(samp++) - 0x80 << 8;
            if (out > 32767) {
                out = 32767;
            } else if (out < -32768) {
                out = -32768;
            }
            st16(pcm, (short) out);
            pcm += 2;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m8m16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        int smp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                smp = ldu8(samp++) - 0x80 << 8;
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + smp * mrate);
            } else {
                int out = 0;
                int tmp = 0;
                out = ld32(trk + _GETSND.pcml);
                out += (ldu8(samp) - 0x80 << 8) * ld32(trk + _GETSND.rem);
                out >>= 12;
                if (out > 32767) {
                    out = 32767;
                } else if (out < -32768) {
                    out = -32768;
                }
                st16(pcm, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                smp = ldu8(samp++) - 0x80 << 8;
                st32(trk + _GETSND.pcml, smp * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 2;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m8m16up(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int mrate = 0;
        L1: {
            samp = ld32(trk + _GETSND.buf);
            mrate = ld32(trk + _GETSND.mrate);
            do {
                int tmp = 0;
                tmp = (1 << 12) - ld32(trk + _GETSND.rem);
                if (tmp >= 0) {
                    int dat = 0;
                    int next = 0;
                    dat = ld32(trk + _GETSND.pcml) * ld32(trk + _GETSND.rem);
                    next = ldu8(samp++) - 0x80 << 8;
                    dat += next * tmp;
                    dat >>= 12;
                    if (dat > 32767) {
                        dat = 32767;
                    } else if (dat < -32768) {
                        dat = -32768;
                    }
                    st32(trk + _GETSND.pcml, next);
                    st16(pcm, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
                while (ld32(trk + _GETSND.rem) >= 1 << 12) {
                    int out = 0;
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - (1 << 12));
                    out = ld32(trk + _GETSND.pcml);
                    if (out > 32767) {
                        out = 32767;
                    } else if (out < -32768) {
                        out = -32768;
                    }
                    st16(pcm, (short) out);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s8m16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2;
        st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - size);
        samp = ld32(trk + _GETSND.buf);
        do {
            int out = 0;
            out = ldu8(samp++) - 0x80 << 8;
            out += ldu8(samp++) - 0x80 << 8;
            out >>= 1;
            if (out > 32767) {
                out = 32767;
            } else if (out < -32768) {
                out = -32768;
            }
            st16(pcm, (short) out);
            pcm += 2;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s8m16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        int smp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                smp = ldu8(samp++) - 0x80 << 8;
                smp += ldu8(samp++) - 0x80 << 8;
                smp >>= 1;
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + smp * mrate);
            } else {
                int out = 0;
                int tmp = 0;
                out = ld32(trk + _GETSND.pcml);
                out += (ldu8(samp) - 0x80 << 8) * ld32(trk + _GETSND.rem);
                out >>= 12;
                if (out > 32767) {
                    out = 32767;
                } else if (out < -32768) {
                    out = -32768;
                }
                st16(pcm, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                smp = ldu8(samp++) - 0x80 << 8;
                smp += ldu8(samp++) - 0x80 << 8;
                smp >>= 1;
                st32(trk + _GETSND.pcml, smp * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 2;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s8m16up(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int mrate = 0;
        L1: {
            samp = ld32(trk + _GETSND.buf);
            mrate = ld32(trk + _GETSND.mrate);
            do {
                int tmp = 0;
                tmp = (1 << 12) - ld32(trk + _GETSND.rem);
                if (tmp >= 0) {
                    int dat = 0;
                    int next = 0;
                    dat = ld32(trk + _GETSND.pcml) * ld32(trk + _GETSND.rem);
                    next = ldu8(samp++) - 0x80 << 8;
                    next += ldu8(samp++) - 0x80 << 8;
                    next >>= 1;
                    dat += next * tmp;
                    dat >>= 12;
                    if (dat > 32767) {
                        dat = 32767;
                    } else if (dat < -32768) {
                        dat = -32768;
                    }
                    st32(trk + _GETSND.pcml, next);
                    st16(pcm, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
                while (ld32(trk + _GETSND.rem) >= 1 << 12) {
                    int out = 0;
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - (1 << 12));
                    out = ld32(trk + _GETSND.pcml);
                    if (out > 32767) {
                        out = 32767;
                    } else if (out < -32768) {
                        out = -32768;
                    }
                    st16(pcm, (short) out);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m16m16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2;
        st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - size);
        samp = ld32(trk + _GETSND.buf);
        do {
            int out = 0;
            out = lds16((samp += 2) - 2);
            if (out > 32767) {
                out = 32767;
            } else if (out < -32768) {
                out = -32768;
            }
            st16(pcm, (short) out);
            pcm += 2;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m16m16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        int smp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                smp = lds16((samp += 2) - 2);
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + smp * mrate);
            } else {
                int out = 0;
                int tmp = 0;
                out = ld32(trk + _GETSND.pcml);
                out += lds16(samp) * ld32(trk + _GETSND.rem);
                out >>= 12;
                if (out > 32767) {
                    out = 32767;
                } else if (out < -32768) {
                    out = -32768;
                }
                st16(pcm, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                smp = lds16((samp += 2) - 2);
                st32(trk + _GETSND.pcml, smp * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 2;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m16m16up(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int mrate = 0;
        L1: {
            samp = ld32(trk + _GETSND.buf);
            mrate = ld32(trk + _GETSND.mrate);
            do {
                int tmp = 0;
                tmp = (1 << 12) - ld32(trk + _GETSND.rem);
                if (tmp >= 0) {
                    int dat = 0;
                    int next = 0;
                    dat = ld32(trk + _GETSND.pcml) * ld32(trk + _GETSND.rem);
                    next = lds16((samp += 2) - 2);
                    dat += next * tmp;
                    dat >>= 12;
                    if (dat > 32767) {
                        dat = 32767;
                    } else if (dat < -32768) {
                        dat = -32768;
                    }
                    st32(trk + _GETSND.pcml, next);
                    st16(pcm, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
                while (ld32(trk + _GETSND.rem) >= 1 << 12) {
                    int out = 0;
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - (1 << 12));
                    out = ld32(trk + _GETSND.pcml);
                    if (out > 32767) {
                        out = 32767;
                    } else if (out < -32768) {
                        out = -32768;
                    }
                    st16(pcm, (short) out);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s16m16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2;
        st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - size);
        samp = ld32(trk + _GETSND.buf);
        do {
            int out = 0;
            out = lds16((samp += 2) - 2);
            out += lds16((samp += 2) - 2);
            out >>= 1;
            if (out > 32767) {
                out = 32767;
            } else if (out < -32768) {
                out = -32768;
            }
            st16(pcm, (short) out);
            pcm += 2;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s16m16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        int smp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                smp = lds16((samp += 2) - 2);
                smp += lds16((samp += 2) - 2);
                smp >>= 1;
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + smp * mrate);
            } else {
                int out = 0;
                int tmp = 0;
                out = ld32(trk + _GETSND.pcml);
                out += lds16(samp) * ld32(trk + _GETSND.rem);
                out >>= 12;
                if (out > 32767) {
                    out = 32767;
                } else if (out < -32768) {
                    out = -32768;
                }
                st16(pcm, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                smp = lds16((samp += 2) - 2);
                smp += lds16((samp += 2) - 2);
                smp >>= 1;
                st32(trk + _GETSND.pcml, smp * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 2;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s16m16up(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int mrate = 0;
        L1: {
            samp = ld32(trk + _GETSND.buf);
            mrate = ld32(trk + _GETSND.mrate);
            do {
                int tmp = 0;
                tmp = (1 << 12) - ld32(trk + _GETSND.rem);
                if (tmp >= 0) {
                    int dat = 0;
                    int next = 0;
                    dat = ld32(trk + _GETSND.pcml) * ld32(trk + _GETSND.rem);
                    next = lds16((samp += 2) - 2);
                    next += lds16((samp += 2) - 2);
                    next >>= 1;
                    dat += next * tmp;
                    dat >>= 12;
                    if (dat > 32767) {
                        dat = 32767;
                    } else if (dat < -32768) {
                        dat = -32768;
                    }
                    st32(trk + _GETSND.pcml, next);
                    st16(pcm, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
                while (ld32(trk + _GETSND.rem) >= 1 << 12) {
                    int out = 0;
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - (1 << 12));
                    out = ld32(trk + _GETSND.pcml);
                    if (out > 32767) {
                        out = 32767;
                    } else if (out < -32768) {
                        out = -32768;
                    }
                    st16(pcm, (short) out);
                    pcm += 2;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }
}
