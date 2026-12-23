// ported from np2kai: sound/getsnd/getsndst.mcr

package vavi.apps.np2kai2.sound.getsnd;

import vavi.apps.np2kai2.struct._GETSND;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * getsndst.mcr
 */
@SuppressWarnings("unused")
public final class Getsndst_mcr {

    private Getsndst_mcr() {}

    public static final int fp_m16s16dn = fn((Fn.I_III) Getsndst_mcr::m16s16dn);
    public static final int fp_m16s16nr = fn((Fn.I_III) Getsndst_mcr::m16s16nr);
    public static final int fp_m16s16up = fn((Fn.I_III) Getsndst_mcr::m16s16up);
    public static final int fp_m8s16dn = fn((Fn.I_III) Getsndst_mcr::m8s16dn);
    public static final int fp_m8s16nr = fn((Fn.I_III) Getsndst_mcr::m8s16nr);
    public static final int fp_m8s16up = fn((Fn.I_III) Getsndst_mcr::m8s16up);
    public static final int fp_s16s16dn = fn((Fn.I_III) Getsndst_mcr::s16s16dn);
    public static final int fp_s16s16nr = fn((Fn.I_III) Getsndst_mcr::s16s16nr);
    public static final int fp_s16s16up = fn((Fn.I_III) Getsndst_mcr::s16s16up);
    public static final int fp_s8s16dn = fn((Fn.I_III) Getsndst_mcr::s8s16dn);
    public static final int fp_s8s16nr = fn((Fn.I_III) Getsndst_mcr::s8s16nr);
    public static final int fp_s8s16up = fn((Fn.I_III) Getsndst_mcr::s8s16up);

    public static int m8s16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2 / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2 / 2;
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
            st16(pcm + 2, (short) out);
            pcm += 4;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m8s16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + (ldu8(samp++) - 0x80 << 8) * mrate);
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
                st16(pcm + 2, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                st32(trk + _GETSND.pcml, (ldu8(samp++) - 0x80 << 8) * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 4;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m8s16up(int trk, int pcm, int pcmterm) {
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
                    st16(pcm + 2, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 4;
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
                    st16(pcm + 2, (short) out);
                    pcm += 4;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s8s16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2 / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2 / 2;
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
            out = ldu8(samp++) - 0x80 << 8;
            if (out > 32767) {
                out = 32767;
            } else if (out < -32768) {
                out = -32768;
            }
            st16(pcm + 2, (short) out);
            pcm += 4;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s8s16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + (ldu8(samp++) - 0x80 << 8) * mrate);
                st32(trk + _GETSND.pcmr, ld32(trk + _GETSND.pcmr) + (ldu8(samp++) - 0x80 << 8) * mrate);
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
                out = ld32(trk + _GETSND.pcmr);
                out += (ldu8(samp + 1) - 0x80 << 8) * ld32(trk + _GETSND.rem);
                out >>= 12;
                if (out > 32767) {
                    out = 32767;
                } else if (out < -32768) {
                    out = -32768;
                }
                st16(pcm + 2, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                st32(trk + _GETSND.pcml, (ldu8(samp++) - 0x80 << 8) * tmp);
                st32(trk + _GETSND.pcmr, (ldu8(samp++) - 0x80 << 8) * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 4;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s8s16up(int trk, int pcm, int pcmterm) {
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
                    dat = ld32(trk + _GETSND.pcmr) * ld32(trk + _GETSND.rem);
                    next = ldu8(samp++) - 0x80 << 8;
                    dat += next * tmp;
                    dat >>= 12;
                    if (dat > 32767) {
                        dat = 32767;
                    } else if (dat < -32768) {
                        dat = -32768;
                    }
                    st32(trk + _GETSND.pcmr, next);
                    st16(pcm + 2, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 4;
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
                    out = ld32(trk + _GETSND.pcmr);
                    if (out > 32767) {
                        out = 32767;
                    } else if (out < -32768) {
                        out = -32768;
                    }
                    st16(pcm + 2, (short) out);
                    pcm += 4;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m16s16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2 / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2 / 2;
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
            st16(pcm + 2, (short) out);
            pcm += 4;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m16s16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + lds16((samp += 2) - 2) * mrate);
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
                st16(pcm + 2, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                st32(trk + _GETSND.pcml, lds16((samp += 2) - 2) * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 4;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int m16s16up(int trk, int pcm, int pcmterm) {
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
                    st16(pcm + 2, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 4;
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
                    st16(pcm + 2, (short) out);
                    pcm += 4;
                    if (pcm >= pcmterm) {
                        break L1;
                    }
                }
            } while (ld32(trk + _GETSND.remain) != 0);
        }
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s16s16nr(int trk, int pcm, int pcmterm) {
        int samp = 0;
        int size = 0;
        size = Integer.compareUnsigned(ld32(trk + _GETSND.remain), (pcmterm - pcm) / 2 / 2) < 0 ? ld32(trk + _GETSND.remain) : (pcmterm - pcm) / 2 / 2;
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
            out = lds16((samp += 2) - 2);
            if (out > 32767) {
                out = 32767;
            } else if (out < -32768) {
                out = -32768;
            }
            st16(pcm + 2, (short) out);
            pcm += 4;
        } while (--size != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s16s16dn(int trk, int pcm, int pcmterm) {
        int mrate = 0;
        int samp = 0;
        samp = ld32(trk + _GETSND.buf);
        mrate = ld32(trk + _GETSND.mrate);
        do {
            if (ld32(trk + _GETSND.rem) > mrate) {
                st32(trk + _GETSND.rem, ld32(trk + _GETSND.rem) - mrate);
                st32(trk + _GETSND.pcml, ld32(trk + _GETSND.pcml) + lds16((samp += 2) - 2) * mrate);
                st32(trk + _GETSND.pcmr, ld32(trk + _GETSND.pcmr) + lds16((samp += 2) - 2) * mrate);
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
                out = ld32(trk + _GETSND.pcmr);
                out += lds16(samp + 2) * ld32(trk + _GETSND.rem);
                out >>= 12;
                if (out > 32767) {
                    out = 32767;
                } else if (out < -32768) {
                    out = -32768;
                }
                st16(pcm + 2, (short) out);
                tmp = mrate - ld32(trk + _GETSND.rem);
                st32(trk + _GETSND.pcml, lds16((samp += 2) - 2) * tmp);
                st32(trk + _GETSND.pcmr, lds16((samp += 2) - 2) * tmp);
                st32(trk + _GETSND.rem, (1 << 12) - tmp);
                pcm += 4;
                if (pcm >= pcmterm) {
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    break;
                }
            }
        } while (st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1) != 0);
        st32(trk + _GETSND.buf, samp);
        return pcm;
    }

    public static int s16s16up(int trk, int pcm, int pcmterm) {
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
                    dat = ld32(trk + _GETSND.pcmr) * ld32(trk + _GETSND.rem);
                    next = lds16((samp += 2) - 2);
                    dat += next * tmp;
                    dat >>= 12;
                    if (dat > 32767) {
                        dat = 32767;
                    } else if (dat < -32768) {
                        dat = -32768;
                    }
                    st32(trk + _GETSND.pcmr, next);
                    st16(pcm + 2, (short) dat);
                    st32(trk + _GETSND.remain, ld32(trk + _GETSND.remain) - 1);
                    st32(trk + _GETSND.rem, ld32(trk + _GETSND.mrate) - tmp);
                    pcm += 4;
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
                    out = ld32(trk + _GETSND.pcmr);
                    if (out > 32767) {
                        out = 32767;
                    } else if (out < -32768) {
                        out = -32768;
                    }
                    st16(pcm + 2, (short) out);
                    pcm += 4;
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
