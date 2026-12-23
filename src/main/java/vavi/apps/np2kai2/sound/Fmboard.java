// ported from np2kai: sound/fmboard.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.cbus.Amd98;
import vavi.apps.np2kai2.cbus.Board118;
import vavi.apps.np2kai2.cbus.Board14;
import vavi.apps.np2kai2.cbus.Board26k;
import vavi.apps.np2kai2.cbus.Board86;
import vavi.apps.np2kai2.cbus.Boardlol;
import vavi.apps.np2kai2.cbus.Boardmo;
import vavi.apps.np2kai2.cbus.Boardpx;
import vavi.apps.np2kai2.cbus.Boardsb16;
import vavi.apps.np2kai2.cbus.Boardso;
import vavi.apps.np2kai2.cbus.Boardspb;
import vavi.apps.np2kai2.cbus.Boardws;
import vavi.apps.np2kai2.cbus.Boardx2;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.sdl.Soundmng;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.OPL3;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct.tagOpnaState;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmboard.c
 */
@SuppressWarnings("unused")
public final class Fmboard {

    private Fmboard() {}

    public static final int g_nSoundID = alloc(4, 4);
    public static final int g_opl3 = alloc(8 * OPL3.SIZEOF, 4);
    public static final int g_opna = alloc(5 * OPNA.SIZEOF, 4);
    public static final int g_mame_opl3 = alloc(32, 4);
    public static final int g_sb16 = alloc(SB16.SIZEOF, 4);
    public static final int g_pcm86 = alloc(_PCM86.SIZEOF, 8);
    public static final int cs4231 = alloc(_CS4231.SIZEOF, 4);
    public static int extfn;
    public static int s_rapids = 0;

    public static int fmboard_getjoy(int opna) {
        int ret = 0;
        s_rapids = s_rapids ^ 0xf0;
        // ver0.28
        ret = 0xff;
        if ((ldu8(opna + OPNA.s + tagOpnaState.reg + 15) & 0x40) == 0) {
            // ret &= (joymng_getstat() | (s_rapids & 0x30));
            ret = ret & 0xff;
            if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) == 1) {
                ret = ret & Keystat.keystat_getjoy();
            }
        } else {
            if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) == 2) {
                ret = ret & Keystat.keystat_getjoy();
            }
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.BTN_RAPID) != 0) {
            ret = ret | s_rapids;
        }
        // rapidと非rapidを合成								// ver0.28
        ret = ret & (ret >> 2 | ~0x30);
        if (ldu8(Pccore.np2cfg + NP2CFG.BTN_MODE) != 0) {
            int bit1 = (ret & 0x20) >> 1;
            // ver0.28
            int bit2 = (ret & 0x10) << 1;
            ret = ret & ~0x30 | bit1 | bit2;
        }
        // intr 反映して終わり								// ver0.28
        ret = ret & 0x3f;
        ret = ret | ldu8(opna + OPNA.s + tagOpnaState.intr);
        return ret;
    }

    public static void fmboard_updatevolume() {
        int volex = 15;
        int i = 0;
        if (ld32(g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
            volex = Boardws.boardws_getfmvolume();
        }
        Opngenc.opngen_setvol(Integer.divideUnsigned(Integer.divideUnsigned(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * volex, 15) * ldu8(Pccore.np2cfg + NP2CFG.vol_master), 100));
        Opna.opna_fmgen_setallvolumeFM_linear(Integer.divideUnsigned(Integer.divideUnsigned(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * volex, 15) * ldu8(Pccore.np2cfg + NP2CFG.vol_master), 100));
        // SUPPORT_FMGEN
        Psggenc.psggen_setvol(Integer.divideUnsigned(Integer.divideUnsigned(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * volex, 15) * ldu8(Pccore.np2cfg + NP2CFG.vol_master), 100));
        Opna.opna_fmgen_setallvolumePSG_linear(Integer.divideUnsigned(Integer.divideUnsigned(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * volex, 15) * ldu8(Pccore.np2cfg + NP2CFG.vol_master), 100));
        // SUPPORT_FMGEN
        Adpcmc.adpcm_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_adpcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        Ymzadpcmc.ymzadpcm_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_adpcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        Opna.opna_fmgen_setallvolumeADPCM_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_adpcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        // SUPPORT_FMGEN
        for (i = 0; Integer.compareUnsigned(i, 5) < 0; i++) {
            Adpcmc.adpcm_update(g_opna + i * OPNA.SIZEOF + OPNA.adpcm);
            Ymzadpcmc.ymzadpcm_update(g_opna + i * OPNA.SIZEOF + OPNA.adpcm);
        }
        Pcm86c.pcm86gen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        Pcm86c.pcm86gen_update();
        Rhythmc.rhythm_setvol(Integer.divideUnsigned(Integer.divideUnsigned(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * volex, 15) * ldu8(Pccore.np2cfg + NP2CFG.vol_master), 100));
        Opna.opna_fmgen_setallvolumeRhythmTotal_linear(Integer.divideUnsigned(Integer.divideUnsigned(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * volex, 15) * ldu8(Pccore.np2cfg + NP2CFG.vol_master), 100));
        // SUPPORT_FMGEN
        for (i = 0; Integer.compareUnsigned(i, 5) < 0; i++) {
            Rhythmc.rhythm_update(g_opna + i * OPNA.SIZEOF + OPNA.rhythm);
        }
        Oplgenc.oplgen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
    }

    public static void fmboard_extreg(int ext) {
        extfn = ext;
    }

    public static void fmboard_extenable(int enable) {
        if (extfn != 0) {
            Fn.V_I(extfn).call(enable);
        }
    }

    /**
     * Constructor
     */
    public static void fmboard_construct() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
            Opna.opna_construct(g_opna + i * OPNA.SIZEOF);
        }
        for (i = 0; Integer.compareUnsigned(i, 8 * OPL3.SIZEOF / OPL3.SIZEOF) < 0; i++) {
            Opl3.opl3_construct(g_opl3 + i * OPL3.SIZEOF);
        }
    }

    /**
     * Destructor
     */
    public static void fmboard_destruct() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
            Opna.opna_destruct(g_opna + i * OPNA.SIZEOF);
        }
        for (i = 0; Integer.compareUnsigned(i, 8 * OPL3.SIZEOF / OPL3.SIZEOF) < 0; i++) {
            Opl3.opl3_destruct(g_opl3 + i * OPL3.SIZEOF);
        }
        Board118.board118_finalize();
        Boardsb16.boardsb16_finalize();
    }

    /**
     * Reset
     * @param[in] pConfig The pointer of config
     * @param[in] nSoundId The sound ID
     */
    public static void fmboard_reset(int pConfig, int nSoundID) {
        int i = 0;
        int cross = 0;
        Soundrom.soundrom_reset();
        Beepc.beep_reset();
        // ver0.27a
        if (ld32(g_nSoundID) != nSoundID) {
            for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
                Opna.opna_reset(g_opna + i * OPNA.SIZEOF, 0);
            }
            for (i = 0; Integer.compareUnsigned(i, 8 * OPL3.SIZEOF / OPL3.SIZEOF) < 0; i++) {
                Opl3.opl3_reset(g_opl3 + i * OPL3.SIZEOF, 0);
            }
        }
        extfn = 0;
        Pcm86c.pcm86_reset();
        Cs4231c.cs4231_reset();
        Board14.board14_reset(pConfig, nSoundID == Pccore_h.SOUNDID_PC_9801_14 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
        Amd98.amd98_reset(pConfig);
        st32(g_nSoundID, nSoundID);
        // XXX: 先に設定
        switch (nSoundID) {
        case Pccore_h.SOUNDID_PC_9801_14:
            break;
        case Pccore_h.SOUNDID_PC_9801_26K:
            Board26k.board26k_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_86:
            Board86.board86_reset(pConfig, 1 == 0 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_26K:
            Boardx2.boardx2_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_118:
            Board118.board118_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS:
            Board118.board118_reset(pConfig);
            Board86.board86_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118:
            Board118.board118_reset(pConfig);
            Board86.board86_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_MATE_X_PCM:
            Board118.board118_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_ADPCM:
            Board86.board86_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_WAVESTAR:
            Boardws.boardws_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_SPEAKBOARD:
            Boardspb.boardspb_reset(pConfig, 0);
            cross = cross ^ ldu8(pConfig + NP2CFG.spb_x);
            break;
        case Pccore_h.SOUNDID_86_SPEAKBOARD:
            Boardspb.boardspb_reset(pConfig, 1);
            Board86.board86_reset(pConfig, 1 == 0 ? 1 : 0);
            cross = cross ^ ldu8(pConfig + NP2CFG.spb_x);
            break;
        case Pccore_h.SOUNDID_SPARKBOARD:
            Boardspb.boardspr_reset(pConfig);
            cross = cross ^ ldu8(pConfig + NP2CFG.spb_x);
            break;
        case Pccore_h.SOUNDID_AMD98:
            Amd98.amd98_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRA:
            Boardso.boardso_reset(pConfig, 1 == 0 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRAV:
            Boardso.boardso_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_LITTLEORCHESTRAL:
            Boardlol.boardlol_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA:
            Boardmo.boardmo_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_SB16:
            Boardsb16.boardsb16_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
            Boardsb16.boardsb16_reset(pConfig);
            Board86.board86_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_WSS_SB16:
            Boardsb16.boardsb16_reset(pConfig);
            Board118.board118_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            Boardsb16.boardsb16_reset(pConfig);
            Board118.board118_reset(pConfig);
            Board86.board86_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            Boardsb16.boardsb16_reset(pConfig);
            Board118.board118_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            Boardsb16.boardsb16_reset(pConfig);
            Board118.board118_reset(pConfig);
            Board86.board86_reset(pConfig, 1 == 1 ? 1 : 0);
            break;
        case Pccore_h.SOUNDID_PX1:
            Boardpx.boardpx1_reset(pConfig);
            break;
        case Pccore_h.SOUNDID_PX2:
            Boardpx.boardpx2_reset(pConfig);
            break;
            // defined(SUPPORT_PX)
        default:
            st32(g_nSoundID, Pccore_h.SOUNDID_NONE);
            break;
        }
        Soundmng.soundmng_setreverse((ldu8(pConfig + NP2CFG.snd_x) ^ cross) & 0x1);
        Opngenc.opngen_setVR(ldu8(pConfig + NP2CFG.spb_vrc), ldu8(pConfig + NP2CFG.spb_vrl));
    }

    public static void fmboard_bind() {
        switch (ld32(g_nSoundID)) {
        case Pccore_h.SOUNDID_PC_9801_14:
            Board14.board14_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_26K:
            Board26k.board26k_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86:
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_26K:
            Boardx2.boardx2_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_118:
            Board118.board118_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS:
            Board118.board118_bind();
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118:
            Board118.board118_bind();
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_MATE_X_PCM:
            Board118.board118_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_ADPCM:
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_WAVESTAR:
            Boardws.boardws_bind();
            break;
        case Pccore_h.SOUNDID_SPEAKBOARD:
            Boardspb.boardspb_bind();
            break;
        case Pccore_h.SOUNDID_86_SPEAKBOARD:
            Boardspb.boardspb_bind();
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_SPARKBOARD:
            Boardspb.boardspr_bind();
            break;
        case Pccore_h.SOUNDID_AMD98:
            Amd98.amd98_bind();
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRA:
        case Pccore_h.SOUNDID_SOUNDORCHESTRAV:
            Boardso.boardso_bind();
            break;
        case Pccore_h.SOUNDID_LITTLEORCHESTRAL:
            Boardlol.boardlol_bind();
            break;
        case Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA:
            Boardmo.boardmo_bind();
            break;
        case Pccore_h.SOUNDID_SB16:
            Boardsb16.boardsb16_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
            Boardsb16.boardsb16_bind();
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_WSS_SB16:
            Boardsb16.boardsb16_bind();
            Board118.board118_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            Boardsb16.boardsb16_bind();
            Board118.board118_bind();
            Board86.board86_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            Boardsb16.boardsb16_bind();
            Board118.board118_bind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            Boardsb16.boardsb16_bind();
            Board118.board118_bind();
            Board86.board86_bind();
            break;
            // defined(SUPPORT_SOUND_SB16)
        case Pccore_h.SOUNDID_PX1:
            Boardpx.boardpx1_bind();
            break;
        case Pccore_h.SOUNDID_PX2:
            Boardpx.boardpx2_bind();
            break;
            // defined(SUPPORT_PX)
        default:
            break;
        }
        Sound.sound_streamregist(Beepc.g_beep, Beepg.fp_beep_getpcm);
    }

    public static void fmboard_unbind() {
        switch (ld32(g_nSoundID)) {
        case Pccore_h.SOUNDID_PC_9801_14:
            Board14.board14_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_26K:
            Board26k.board26k_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86:
            Board86.board86_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_26K:
            Boardx2.boardx2_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_118:
            Board118.board118_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS:
            Board118.board118_unbind();
            Board86.board86_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118:
            Board118.board118_unbind();
            Board86.board86_unbind();
            break;
        case Pccore_h.SOUNDID_MATE_X_PCM:
            Board118.board118_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_ADPCM:
            Board86.board86_unbind();
            break;
        case Pccore_h.SOUNDID_WAVESTAR:
            Boardws.boardws_unbind();
            break;
        case Pccore_h.SOUNDID_SPEAKBOARD:
            Boardspb.boardspb_unbind();
            break;
        case Pccore_h.SOUNDID_86_SPEAKBOARD:
            Board86.board86_unbind();
            Boardspb.boardspb_unbind();
            break;
        case Pccore_h.SOUNDID_SPARKBOARD:
            Boardspb.boardspr_unbind();
            break;
        case Pccore_h.SOUNDID_AMD98:
            Amd98.amd98_unbind();
            break;
        case Pccore_h.SOUNDID_SOUNDORCHESTRA:
        case Pccore_h.SOUNDID_SOUNDORCHESTRAV:
            Boardso.boardso_unbind();
            break;
        case Pccore_h.SOUNDID_LITTLEORCHESTRAL:
            Boardlol.boardlol_unbind();
            break;
        case Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA:
            Boardmo.boardmo_unbind();
            break;
        case Pccore_h.SOUNDID_SB16:
            Boardsb16.boardsb16_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
            Boardsb16.boardsb16_unbind();
            Board86.board86_unbind();
            break;
        case Pccore_h.SOUNDID_WSS_SB16:
            Boardsb16.boardsb16_unbind();
            Board118.board118_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            Boardsb16.boardsb16_unbind();
            Board118.board118_unbind();
            Board86.board86_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            Boardsb16.boardsb16_unbind();
            Board118.board118_unbind();
            break;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            Boardsb16.boardsb16_unbind();
            Board118.board118_unbind();
            Board86.board86_unbind();
            break;
            // defined(SUPPORT_SOUND_SB16)
        case Pccore_h.SOUNDID_PX1:
            Boardpx.boardpx1_unbind();
            break;
        case Pccore_h.SOUNDID_PX2:
            Boardpx.boardpx2_unbind();
            break;
            // defined(SUPPORT_PX)
        default:
            break;
        }
    }
}
