// ported from np2kai: sound/opna.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.Statsave_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sound.fmgen.Fmgen_fmgwrap;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.OPNCH;
import vavi.apps.np2kai2.struct._ADPCM;
import vavi.apps.np2kai2.struct._OPNGEN;
import vavi.apps.np2kai2.struct.tagOpnaState;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opna.c
 */
@SuppressWarnings("unused")
public final class Opna {

    private Opna() {}

    /**
     * XXX: 音量調整を出来るようにするためにとりあえず･･･
     */
    public static final int opnalist = alloc(20, 4);
    public static int opnalistconunt = 0;

    static final int s_0 = cstr("");

    public static void opnalist_push(int opna) {
        int i = 0;
        for (i = 0; i < opnalistconunt; i++) {
            if (ld32(opnalist + i * 4) == opna) {
                return;
            }
        }
        st32(opnalist + opnalistconunt * 4, opna);
        opnalistconunt++;
    }

    public static void opnalist_remove(int opna) {
        int i = 0;
        for (i = 0; i < opnalistconunt; i++) {
            if (ld32(opnalist + i * 4) == opna) {
                break;
            }
        }
        if (i == opnalistconunt) {
            return;
        }
        opnalistconunt--;
        for (; i < opnalistconunt; i++) {
            st32(opnalist + i * 4, ld32(opnalist + (i + 1) * 4));
        }
    }

    public static void opnalist_clear() {
        opnalistconunt = 0;
    }

    public static void opna_fmgen_setallvolumeFM_linear(int lvol) {
        for (int i = 0; i < opnalistconunt; i++) {
            Fmgen_fmgwrap.OPNA_SetVolumeFM(ld32(ld32(opnalist + i * 4) + OPNA.fmgen), (int) (Libc.pow((double) lvol / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
        }
    }

    public static void opna_fmgen_setallvolumePSG_linear(int lvol) {
        for (int i = 0; i < opnalistconunt; i++) {
            Fmgen_fmgwrap.OPNA_SetVolumePSG(ld32(ld32(opnalist + i * 4) + OPNA.fmgen), (int) (Libc.pow((double) lvol / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
        }
    }

    public static void opna_fmgen_setallvolumeADPCM_linear(int lvol) {
        for (int i = 0; i < opnalistconunt; i++) {
            Fmgen_fmgwrap.OPNA_SetVolumeADPCM(ld32(ld32(opnalist + i * 4) + OPNA.fmgen), (int) (Libc.pow((double) lvol / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
        }
    }

    public static void opna_fmgen_setallvolumeRhythmTotal_linear(int lvol) {
        for (int i = 0; i < opnalistconunt; i++) {
            Fmgen_fmgwrap.OPNA_SetVolumeRhythmTotal(ld32(ld32(opnalist + i * 4) + OPNA.fmgen), (int) (Libc.pow((double) lvol / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
        }
    }

    /**
     * Initialize instance
     * @param[in] opna The instance
     */
    public static void opna_construct(int opna) {
        Libc.memset(opna, 0, OPNA.SIZEOF);
    }

    /**
     * Deinitialize instance
     * @param[in] opna The instance
     */
    public static void opna_destruct(int opna) {
        if (ldu8(Pccore.enable_fmgen) != 0) {
            if (ld32(opna + OPNA.fmgen) != 0) {
                Fmgen_fmgwrap.OPNA_Destruct(ld32(opna + OPNA.fmgen));
            }
        }
    }

    /**
     * Reset
     * @param[in] opna The instance
     * @param[in] cCaps
     */
    public static void opna_reset(int opna, int cCaps) {
        final int fp = enter(4096);
        int i = 0;
        int j = 0;
        final int path = fp + 0;
        if (ldu8(Pccore.enable_fmgen) != 0) {
            if (ld32(opna + OPNA.fmgen) == 0) {
                Fmgen_fmgwrap.OPNA_Destruct(ld32(opna + OPNA.fmgen));
            }
            st32(opna + OPNA.fmgen, Fmgen_fmgwrap.OPNA_Construct());
            Fmgen_fmgwrap.OPNA_Init(ld32(opna + OPNA.fmgen), Opngen_h.OPNA_CLOCK * 2, ld32(Pccore.np2cfg + NP2CFG.samplingrate), 0, s_0);
            Pccore.getbiospath(path, s_0, 4096 / 1);
            Fmgen_fmgwrap.OPNA_LoadRhythmSample(ld32(opna + OPNA.fmgen), path);
            Fmgen_fmgwrap.OPNA_SetVolumeFM(ld32(opna + OPNA.fmgen), (int) (Libc.pow((double) ldu8(Pccore.np2cfg + NP2CFG.vol_fm) / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
            Fmgen_fmgwrap.OPNA_SetVolumePSG(ld32(opna + OPNA.fmgen), (int) (Libc.pow((double) ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
            Fmgen_fmgwrap.OPNA_SetVolumeADPCM(ld32(opna + OPNA.fmgen), (int) (Libc.pow((double) ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
            Fmgen_fmgwrap.OPNA_SetVolumeRhythmTotal(ld32(opna + OPNA.fmgen), (int) (Libc.pow((double) ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) / (double) 128, 0.12) * (double) (20 + 192) - (double) 192));
        }
        // SUPPORT_FMGEN
        Libc.memset(opna + OPNA.s, 0, tagOpnaState.SIZEOF);
        st8(opna + OPNA.s + tagOpnaState.adpcmmask, ~0x1c & 0xff);
        st8(opna + OPNA.s + tagOpnaState.cCaps, cCaps);
        st8(opna + OPNA.s + tagOpnaState.irq, 0xff);
        st8(opna + OPNA.s + tagOpnaState.reg + 0x07, 0xbf);
        st8(opna + OPNA.s + tagOpnaState.reg + 0x0e, 0xff);
        st8(opna + OPNA.s + tagOpnaState.reg + 0x0f, 0xff);
        st8(opna + OPNA.s + tagOpnaState.reg + 0xff, 0x01);
        for (i = 0; Integer.compareUnsigned(i, 2) < 0; i++) {
            Libc.memset(opna + OPNA.s + tagOpnaState.reg + i * 0x100 + 0x30, 0xff, 0x60);
            Libc.memset(opna + OPNA.s + tagOpnaState.reg + i * 0x100 + 0xb4, 0xc0, 0x04);
        }
        for (i = 0; Integer.compareUnsigned(i, 7) < 0; i++) {
            st8(opna + OPNA.s + tagOpnaState.keyreg + i, i & 7);
        }
        if (ldu8(Pccore.enable_fmgen) != 0) {
            Fmgen_fmgwrap.OPNA_Reset(ld32(opna + OPNA.fmgen));
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0x07, 0xbf);
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0x0e, 0xff);
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0x0f, 0xff);
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0xff, 0x01);
            for (i = 0; Integer.compareUnsigned(i, 2) < 0; i++) {
                for (j = 0; Integer.compareUnsigned(j, 0x60) < 0; j++) {
                    Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i * 0x100 + 0x30 + j, 0xff);
                }
                for (j = 0; Integer.compareUnsigned(j, 0x04) < 0; j++) {
                    Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i * 0x100 + 0xb4 + j, 0xc0);
                }
            }
        }
        // SUPPORT_FMGEN
        Opngenc.opngen_reset(opna + OPNA.opngen);
        Psggenc.psggen_reset(opna + OPNA.psg);
        Rhythmc.rhythm_reset(opna + OPNA.rhythm);
        Adpcmc.adpcm_reset(opna + OPNA.adpcm);
        // 音量初期化
        Opngenc.opngen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm));
        Psggenc.psggen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg));
        Rhythmc.rhythm_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm));
        if (ldu8(Pccore.np2cfg + NP2CFG.usefmgen) != 0) {
            opna_fmgen_setallvolumeFM_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_fm));
            opna_fmgen_setallvolumePSG_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg));
            opna_fmgen_setallvolumeRhythmTotal_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm));
        }
        // SUPPORT_FMGEN
        for (int i_2 = 0; Integer.compareUnsigned(i_2, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i_2++) {
            Rhythmc.rhythm_update(Fmboard.g_opna + i_2 * OPNA.SIZEOF + OPNA.rhythm);
        }
        leave(fp + 4096);
    }

    /**
     * Restore
     * @param[in] opna The instance
     */
    public static void restore(int opna) {
        int i = 0;
        // FM
        writeRegister(opna, 0x22, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x22));
        for (i = 0x30; Integer.compareUnsigned(i, 0xa0) < 0; i++) {
            if ((i & 3) == 3) {
                continue;
            }
            writeRegister(opna, i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
            writeExtendedRegister(opna, i, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x100)));
        }
        for (i = 0xb0; Integer.compareUnsigned(i, 0xb8) < 0; i++) {
            if ((i & 3) == 3) {
                continue;
            }
            writeRegister(opna, i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
            writeExtendedRegister(opna, i, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x100)));
        }
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if ((i & 3) == 3) {
                continue;
            }
            writeRegister(opna, i + 0xa4, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0xa4)));
            writeRegister(opna, i + 0xa0, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0xa0)));
            writeExtendedRegister(opna, i + 0xa4, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x1a4)));
            writeExtendedRegister(opna, i + 0xa0, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x1a0)));
        }
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if ((i & 3) == 3) {
                continue;
            }
            writeRegister(opna, 0x28, ldu8(opna + OPNA.s + tagOpnaState.keyreg + i));
        }
        if (ldu8(Pccore.enable_fmgen) != 0) {
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0x22, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x22));
            for (i = 0x30; Integer.compareUnsigned(i, 0xa0) < 0; i++) {
                if ((i & 3) == 3) {
                    continue;
                }
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i + 0x100, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x100)));
            }
            for (i = 0xb0; Integer.compareUnsigned(i, 0xb8) < 0; i++) {
                if ((i & 3) == 3) {
                    continue;
                }
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i + 0x100, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x100)));
            }
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                if ((i & 3) == 3) {
                    continue;
                }
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i + 0xa4, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0xa4)));
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i + 0xa0, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0xa0)));
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i + 0x1a4, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x1a4)));
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i + 0x1a0, ldu8(opna + OPNA.s + tagOpnaState.reg + (i + 0x1a0)));
            }
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                if ((i & 3) == 3) {
                    continue;
                }
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0x28, ldu8(opna + OPNA.s + tagOpnaState.keyreg + i));
            }
        }
        // SUPPORT_FMGEN
        // PSG
        for (i = 0; Integer.compareUnsigned(i, 0x10) < 0; i++) {
            writeRegister(opna, i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
        }
        if (ldu8(Pccore.enable_fmgen) != 0) {
            for (i = 0; Integer.compareUnsigned(i, 0x10) < 0; i++) {
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
            }
        }
        // SUPPORT_FMGEN
        // Rhythm
        writeRegister(opna, 0x11, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x11));
        for (i = 0x18; Integer.compareUnsigned(i, 0x1e) < 0; i++) {
            writeRegister(opna, i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
        }
        if (ldu8(Pccore.enable_fmgen) != 0) {
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), 0x11, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x11));
            for (i = 0x18; Integer.compareUnsigned(i, 0x1e) < 0; i++) {
                Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), i, ldu8(opna + OPNA.s + tagOpnaState.reg + i));
            }
        }
    }

    /**
     * Bind
     * @param[in] opna The instance
     */
    public static void opna_bind(int opna) {
        int cCaps = ldu8(opna + OPNA.s + tagOpnaState.cCaps);
        if ((cCaps & Opna_h.OPNA_HAS_PSG) != 0) {
        }
        st8(opna + OPNA.opngen + _OPNGEN.opnch + 2 * OPNCH.SIZEOF + OPNCH.extop, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x27) & 0xc0);
        restore(opna);
        if (ldu8(Pccore.enable_fmgen) != 0) {
            Sound.sound_streamregist(ld32(opna + OPNA.fmgen), Fmgen_fmgwrap.fp_OPNA_Mix);
        } else {
            // SUPPORT_FMGEN
            if ((cCaps & Opna_h.OPNA_HAS_PSG) != 0) {
                Sound.sound_streamregist(opna + OPNA.psg, Psggeng.fp_psggen_getpcm);
            }
            if ((cCaps & Opna_h.OPNA_HAS_VR) != 0) {
                Sound.sound_streamregist(opna + OPNA.opngen, Opngeng.fp_opngen_getpcmvr);
            } else {
                Sound.sound_streamregist(opna + OPNA.opngen, Opngeng.fp_opngen_getpcm);
            }
            if ((cCaps & Opna_h.OPNA_HAS_RHYTHM) != 0) {
                Rhythmc.rhythm_bind(opna + OPNA.rhythm);
            }
            if ((cCaps & Opna_h.OPNA_HAS_ADPCM) != 0) {
                Sound.sound_streamregist(opna + OPNA.adpcm, Adpcmg.fp_adpcm_getpcm);
            }
        }
    }

    /**
     * Status
     * @param[in] opna The instance
     * @return Status
     */
    public static int opna_readStatus(int opna) {
        if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_TIMER) != 0) {
            return ldu8(opna + OPNA.s + tagOpnaState.status);
        }
        return 0;
    }

    /**
     * Status
     * @param[in] opna The instance
     * @return Status
     */
    public static int opna_readExtendedStatus(int opna) {
        int cCaps = ldu8(opna + OPNA.s + tagOpnaState.cCaps);
        int ret = 0;
        if ((cCaps & Opna_h.OPNA_HAS_ADPCM) != 0) {
            ret = Adpcmc.adpcm_status(opna + OPNA.adpcm);
        } else {
            ret = ldu8(opna + OPNA.s + tagOpnaState.adpcmmask) & 8;
        }
        if ((cCaps & Opna_h.OPNA_HAS_TIMER) != 0) {
            ret = ret | ldu8(opna + OPNA.s + tagOpnaState.status);
        }
        return ret;
    }

    /**
     * Writes register
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void opna_writeRegister(int opna, int nAddress, int cData) {
        st8(opna + OPNA.s + tagOpnaState.reg + nAddress, cData);
        if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_S98) != 0) {
            S98.S98_put(S98_h.NORMAL2608, nAddress, cData);
        }
        writeRegister(opna, nAddress, cData);
        if (ldu8(Pccore.enable_fmgen) != 0) {
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), nAddress, cData);
        }
    }

    /**
     * Writes register (Inner)
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void writeRegister(int opna, int nAddress, int cData) {
        int cCaps = ldu8(opna + OPNA.s + tagOpnaState.cCaps);
        int cChannel = 0;
        if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
            if ((cCaps & Opna_h.OPNA_HAS_PSG) != 0) {
                Psggenc.psggen_setreg(opna + OPNA.psg, nAddress, cData);
            }
        } else if (Integer.compareUnsigned(nAddress, 0x20) < 0) {
            if ((cCaps & Opna_h.OPNA_HAS_RHYTHM) != 0) {
                if ((cCaps & Opna_h.OPNA_HAS_VR) != 0 && Integer.compareUnsigned(nAddress, 0x18) >= 0 && Integer.compareUnsigned(nAddress, 0x1d) <= 0) {
                    switch (cData & 0xc0) {
                    case 0x40:
                    case 0x80:
                        cData = cData ^ 0xc0;
                        break;
                    }
                }
                Rhythmc.rhythm_setreg(opna + OPNA.rhythm, nAddress, cData);
            }
        } else if (Integer.compareUnsigned(nAddress, 0x30) < 0) {
            if (nAddress == 0x28) {
                cChannel = cData & 0x0f;
                if (cChannel < 8) {
                    st8(opna + OPNA.s + tagOpnaState.keyreg + cChannel, cData);
                }
                if (cChannel < 3) {
                } else if ((cCaps & Opna_h.OPNA_HAS_EXTENDEDFM) != 0 && cChannel >= 4 && cChannel < 7) {
                    cChannel = cChannel - 1 & 0xff;
                } else {
                    return;
                }
                Opngenc.opngen_keyon(opna + OPNA.opngen, cChannel, cData);
            } else if (nAddress == 0x27) {
                if ((cCaps & Opna_h.OPNA_HAS_TIMER) != 0) {
                    Opntimer.opna_settimer(opna, cData);
                }
                st8(opna + OPNA.opngen + _OPNGEN.opnch + 2 * OPNCH.SIZEOF + OPNCH.extop, cData & 0xc0);
            }
        } else if (Integer.compareUnsigned(nAddress, 0xc0) < 0) {
            if ((cCaps & Opna_h.OPNA_HAS_VR) != 0 && (nAddress & 0xfc) == 0xb4) {
                switch (cData & 0xc0) {
                case 0x40:
                case 0x80:
                    cData = cData ^ 0xc0;
                    break;
                }
            }
            Opngenc.opngen_setreg(opna + OPNA.opngen, 0, nAddress, cData);
        }
    }

    /**
     * Writes extended register
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void opna_writeExtendedRegister(int opna, int nAddress, int cData) {
        st8(opna + OPNA.s + tagOpnaState.reg + (nAddress + 0x100), cData);
        if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_S98) != 0) {
            S98.S98_put(S98_h.EXTEND2608, nAddress, cData);
        }
        writeExtendedRegister(opna, nAddress, cData);
        if (ldu8(Pccore.enable_fmgen) != 0) {
            Fmgen_fmgwrap.OPNA_SetReg(ld32(opna + OPNA.fmgen), nAddress + 0x100, cData);
        }
    }

    /**
     * Writes extended register (Inner)
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void writeExtendedRegister(int opna, int nAddress, int cData) {
        int cCaps = ldu8(opna + OPNA.s + tagOpnaState.cCaps);
        if (Integer.compareUnsigned(nAddress, 0x12) < 0) {
            if ((cCaps & Opna_h.OPNA_HAS_ADPCM) != 0) {
                if ((cCaps & Opna_h.OPNA_HAS_VR) != 0 && nAddress == 0x01) {
                    switch (cData & 0xc0) {
                    case 0x40:
                    case 0x80:
                        cData = cData ^ 0xc0;
                        break;
                    }
                }
                Adpcmc.adpcm_setreg(opna + OPNA.adpcm, nAddress, cData);
            } else {
                if (nAddress == 0x10) {
                    if ((cData & 0x80) == 0) {
                        st8(opna + OPNA.s + tagOpnaState.adpcmmask, ~(cData & 0x1c) & 0xff);
                    }
                }
            }
        } else if (Integer.compareUnsigned(nAddress, 0x30) >= 0) {
            if ((cCaps & Opna_h.OPNA_HAS_EXTENDEDFM) != 0) {
                if ((cCaps & Opna_h.OPNA_HAS_VR) != 0 && (nAddress & 0xfc) == 0xb4) {
                    switch (cData & 0xc0) {
                    case 0x40:
                    case 0x80:
                        cData = cData ^ 0xc0;
                        break;
                    }
                }
                Opngenc.opngen_setreg(opna + OPNA.opngen, 3, nAddress, cData);
            }
        }
    }

    /**
     * Reads register
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @return data
     */
    public static int opna_readRegister(int opna, int nAddress) {
        if (Integer.compareUnsigned(nAddress, 0x10) < 0) {
            if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_PSG) == 0) {
                return 0xff;
            }
        } else if (Integer.compareUnsigned(nAddress, 0x20) < 0) {
            if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_RHYTHM) == 0) {
                return 0xff;
            }
        } else if (nAddress == 0xff) {
            return (ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_RHYTHM) != 0 ? 1 : 0;
        }
        return ldu8(opna + OPNA.s + tagOpnaState.reg + nAddress);
    }

    /**
     * Reads extended register
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @return data
     */
    public static int opna_readExtendedRegister(int opna, int nAddress) {
        if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_ADPCM) != 0 && nAddress == 0x08) {
            return Adpcmg.adpcm_readsample(opna + OPNA.adpcm);
        }
        return ldu8(opna + OPNA.s + tagOpnaState.reg + (nAddress + 0x100));
    }

    /**
     * Reads 3438 extended register
     * @param[in] opna The instance
     * @param[in] nAddress The address
     * @return data
     */
    public static int opna_read3438ExtRegister(int opna, int nAddress) {
        return ldu8(opna + OPNA.s + tagOpnaState.reg + nAddress);
    }

    /**
     * ---- statsave
     * Save
     * @param[in] opna The instance
     * @param[in] sfh The handle of statsave
     * @param[in] tbl The item of statsave
     * @return Error
     */
    public static int opna_sfsave(int opna, int sfh, int tbl) {
        int ret = Statsave.statflag_write(sfh, opna + OPNA.s, tagOpnaState.SIZEOF);
        ret |= Statsave.statflag_write(sfh, Pccore.enable_fmgen, 1);
        if (ldu8(Pccore.enable_fmgen) != 0) {
            int buf = 0;
            buf = Libc.malloc(Fmgen_fmgwrap.fmgen_opnadata_size);
            Fmgen_fmgwrap.OPNA_DataSave(ld32(opna + OPNA.fmgen), buf);
            ret |= Statsave.statflag_write(sfh, buf, Fmgen_fmgwrap.fmgen_opnadata_size);
            Libc.free(buf);
        }
        // SUPPORT_FMGEN
        if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_ADPCM) != 0) {
            ret |= Statsave.statflag_write(sfh, opna + OPNA.adpcm, _ADPCM.SIZEOF);
        }
        return ret;
    }

    /**
     * Load
     * @param[in] opna The instance
     * @param[in] sfh The handle of statsave
     * @param[in] tbl The item of statsave
     * @return Error
     */
    public static int opna_sfload(int opna, int sfh, int tbl) {
        final int fp = enter(4096);
        int ret = Statsave.statflag_read(sfh, opna + OPNA.s, tagOpnaState.SIZEOF);
        if (Statsave.statflag_read(sfh, Pccore.enable_fmgen, 1) == Statsave_h.STATFLAG_SUCCESS) {
            if (ldu8(Pccore.enable_fmgen) != 0) {
                final int path = fp + 0;
                int buf = 0;
                buf = Libc.malloc(Fmgen_fmgwrap.fmgen_opnadata_size);
                ret |= Statsave.statflag_read(sfh, buf, Fmgen_fmgwrap.fmgen_opnadata_size);
                Fmgen_fmgwrap.OPNA_DataLoad(ld32(opna + OPNA.fmgen), buf);
                Libc.free(buf);
                Pccore.getbiospath(path, s_0, 4096 / 1);
                Fmgen_fmgwrap.OPNA_LoadRhythmSample(ld32(opna + OPNA.fmgen), path);
            }
        }
        // SUPPORT_FMGEN
        if ((ldu8(opna + OPNA.s + tagOpnaState.cCaps) & Opna_h.OPNA_HAS_ADPCM) != 0) {
            ret |= Statsave.statflag_read(sfh, opna + OPNA.adpcm, _ADPCM.SIZEOF);
            Adpcmc.adpcm_update(opna + OPNA.adpcm);
        }
        leave(fp + 4096);
        return ret;
    }
}
