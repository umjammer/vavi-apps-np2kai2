// ported from np2kai: pccore.h

package vavi.apps.np2kai2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pccore.h
 */
@SuppressWarnings("unused")
public final class Pccore_h {

    private Pccore_h() {}

    public static final int PCBASECLOCK25 = 2457600;
    public static final int PCBASECLOCK20 = 1996800;
    public static final int CPUMODE_8MHZ = 32;
    public static final int PCMODEL_VF = 0;
    public static final int PCMODEL_VM = 1;
    public static final int PCMODEL_VX = 2;
    public static final int PCMODELMASK = 63;
    public static final int PCMODEL_PC9821 = 64;
    public static final int PCMODEL_EPSON = 128;
    public static final int PCHDD_SASI = 1;
    public static final int PCHDD_SCSI = 2;
    public static final int PCHDD_IDE = 4;
    public static final int PCROM_BIOS = 1;
    public static final int PCROM_SOUND = 2;
    public static final int PCROM_SASI = 4;
    public static final int PCROM_SCSI = 8;
    public static final int PCROM_BIOS9821 = 16;
    public static final int PCCBUS_PC9861K = 1;
    public static final int PCCBUS_MPU98 = 2;
    public static final int PCCBUS_SMPU98 = 4;
    public static final int SOUNDID_NONE = 0;
    public static final int SOUNDID_PC_9801_14 = 1;
    public static final int SOUNDID_PC_9801_26K = 2;
    public static final int SOUNDID_PC_9801_86 = 4;
    public static final int SOUNDID_PC_9801_86_26K = 6;
    public static final int SOUNDID_PC_9801_118 = 8;
    public static final int SOUNDID_PC_9801_86_ADPCM = 20;
    public static final int SOUNDID_SPEAKBOARD = 32;
    public static final int SOUNDID_86_SPEAKBOARD = 36;
    public static final int SOUNDID_SPARKBOARD = 64;
    public static final int SOUNDID_SB16 = 65;
    public static final int SOUNDID_PC_9801_86_WSS_SB16 = 66;
    public static final int SOUNDID_WSS_SB16 = 67;
    public static final int SOUNDID_PC_9801_86_SB16 = 68;
    public static final int SOUNDID_PC_9801_118_SB16 = 69;
    public static final int SOUNDID_PC_9801_86_118_SB16 = 70;
    public static final int SOUNDID_MATE_X_PCM = 96;
    public static final int SOUNDID_PC_9801_86_WSS = 100;
    public static final int SOUNDID_PC_9801_86_118 = 104;
    public static final int SOUNDID_WAVESTAR = 112;
    public static final int SOUNDID_AMD98 = 128;
    public static final int SOUNDID_SOUNDORCHESTRA = 50;
    public static final int SOUNDID_SOUNDORCHESTRAV = 130;
    public static final int SOUNDID_LITTLEORCHESTRAL = 34;
    public static final int SOUNDID_MULTIMEDIAORCHESTRA = 131;
    public static final int SOUNDID_PX1 = 48;
    public static final int SOUNDID_PX2 = 80;
    public static final int SOUNDID_INVALID = 255;
    public static final int FPU_TYPE_SOFTFLOAT = 0;
    public static final int FPU_TYPE_DOSBOX = 1;
    public static final int FPU_TYPE_DOSBOX2 = 2;
    public static final int COREEVENT_SHUT = 0;
    public static final int COREEVENT_RESET = 1;
    public static final int COREEVENT_EXIT = 2;
}
