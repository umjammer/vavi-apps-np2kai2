// ported from np2kai: pccore.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct NP2CFG
 */
public final class NP2CFG {

    private NP2CFG() {}

    public static final int SIZEOF = 91120;

    /** u8 */
    public static final int uPD72020 = 0;
    /** u8 */
    public static final int DISPSYNC = 1;
    /** u8 */
    public static final int RASTER = 2;
    /** u8 */
    public static final int realpal = 3;
    /** u8 */
    public static final int LCD_MODE = 4;
    /** u8 */
    public static final int skipline = 5;
    /** u16 */
    public static final int skiplight = 6;
    /** u8 */
    public static final int KEY_MODE = 8;
    /** u8 */
    public static final int XSHIFT = 9;
    /** u8 */
    public static final int BTN_RAPID = 10;
    /** u8 */
    public static final int BTN_MODE = 11;
    /** u8[3] */
    public static final int dipsw = 12;
    /** u8 */
    public static final int MOUSERAPID = 15;
    /** u8 */
    public static final int calendar = 16;
    /** u8 */
    public static final int usefd144 = 17;
    /** u8[6] */
    public static final int wait_ = 18;
    /** u8 */
    public static final int davolume = 24;
    /** u8 */
    public static final int modelnum = 25;
    /** u8 */
    public static final int timerfix = 26;
    /** u8 */
    public static final int consttsc = 27;
    /** u8 */
    public static final int idebaddr = 28;
    /** s8[8] */
    public static final int model = 29;
    /** u32 */
    public static final int baseclock = 40;
    /** u32 */
    public static final int multiple = 44;
    /** u8 */
    public static final int usebios = 48;
    /** u8[8] */
    public static final int memsw = 49;
    /** u8 */
    public static final int ITF_WORK = 57;
    /** u16 */
    public static final int EXTMEM = 58;
    /** u8 */
    public static final int grcg = 60;
    /** u8 */
    public static final int color16 = 61;
    /** u32 */
    public static final int BG_COLOR = 64;
    /** u32 */
    public static final int FG_COLOR = 68;
    /** u32 */
    public static final int samplingrate = 72;
    /** u16 */
    public static final int delayms = 76;
    /** u8 */
    public static final int SOUND_SW = 78;
    /** u8 */
    public static final int snd_x = 79;
    /** u8[3] */
    public static final int snd14opt = 80;
    /** u8 */
    public static final int snd26opt = 83;
    /** u8 */
    public static final int snd86opt = 84;
    /** u8 */
    public static final int spbopt = 85;
    /** u8 */
    public static final int spb_vrc = 86;
    /** u8 */
    public static final int spb_vrl = 87;
    /** u8 */
    public static final int spb_x = 88;
    /** u16 */
    public static final int snd118io = 90;
    /** u8 */
    public static final int snd118id = 92;
    /** u8 */
    public static final int snd118dma = 93;
    /** u8 */
    public static final int snd118irqf = 94;
    /** u8 */
    public static final int snd118irqp = 95;
    /** u8 */
    public static final int snd118irqm = 96;
    /** u8 */
    public static final int snd118rom = 97;
    /** u8 */
    public static final int sndwssid = 98;
    /** u8 */
    public static final int sndwssdma = 99;
    /** u8 */
    public static final int sndwssirq = 100;
    /** u16 */
    public static final int sndwsio = 102;
    /** u8 */
    public static final int sndwsdma = 104;
    /** u8 */
    public static final int sndwsirq = 105;
    /** u8 */
    public static final int sndwspnp = 106;
    /** u8 */
    public static final int sndwspcm = 107;
    /** u8 */
    public static final int sndsb16io = 108;
    /** u8 */
    public static final int sndsb16dma = 109;
    /** u8 */
    public static final int sndsb16irq = 110;
    /** u8 */
    public static final int sndsb16at = 111;
    /** u8 */
    public static final int BEEP_VOL = 112;
    /** u8[6] */
    public static final int vol14 = 113;
    /** u8 */
    public static final int vol_master = 119;
    /** u8 */
    public static final int vol_fm = 120;
    /** u8 */
    public static final int vol_ssg = 121;
    /** u8 */
    public static final int vol_adpcm = 122;
    /** u8 */
    public static final int vol_pcm = 123;
    /** u8 */
    public static final int vol_rhythm = 124;
    /** u8 */
    public static final int vol_midi = 125;
    /** u8 */
    public static final int mpuenable = 126;
    /** u8 */
    public static final int mpuopt = 127;
    /** u8 */
    public static final int mpu_at = 128;
    /** u8 */
    public static final int smpuenable = 129;
    /** u8 */
    public static final int smpuopt = 130;
    /** u8 */
    public static final int smpumuteB = 131;
    /** u8 */
    public static final int pc9861enable = 132;
    /** u8[3] */
    public static final int pc9861sw = 133;
    /** u8[6] */
    public static final int pc9861jmp = 136;
    /** u8 */
    public static final int usefmgen = 142;
    /** u8 */
    public static final int fddequip = 143;
    /** u8 */
    public static final int MOTOR = 144;
    /** u8 */
    public static final int MOTORVOL = 145;
    /** s8[4096] */
    public static final int fddSndDevice = 146;
    /** s8[4096] */
    public static final int boardSndDevice = 4242;
    /** u16 */
    public static final int fddSndVol = 8338;
    /** u16 */
    public static final int boardSndVol = 8340;
    /** u8 */
    public static final int PROTECTMEM = 8342;
    /** u8 */
    public static final int hdrvacc = 8343;
    /** u8 */
    public static final int hdrvenable = 8344;
    /** u8 */
    public static final int hdrvntenable = 8345;
    /** u8 */
    public static final int savefddfile = 8346;
    /** s8[4096][4] */
    public static final int fddfile = 8347;
    /** s8[4096][4] */
    public static final int sasihdd = 24731;
    /** u8[4] */
    public static final int idetype = 41115;
    /** s8[4096][4] */
    public static final int idecd = 41119;
    /** u8 */
    public static final int idebios = 57503;
    /** u8 */
    public static final int autoidebios = 57504;
    /** u32 */
    public static final int iderwait = 57508;
    /** u32 */
    public static final int idewwait = 57512;
    /** u32 */
    public static final int idemwait = 57516;
    /** u8 */
    public static final int savecdfile = 57520;
    /** u8 */
    public static final int useasynccd = 57521;
    /** u8 */
    public static final int allowcdtraycmd = 57522;
    /** u8 */
    public static final int useasynchd = 57523;
    /** s8[4096][4] */
    public static final int scsihdd = 57524;
    /** s8[4096] */
    public static final int fontfile = 73908;
    /** s8[4096] */
    public static final int biospath = 78004;
    /** s8[4096] */
    public static final int hdrvroot = 82100;
    /** s8[4096] */
    public static final int np2nettap = 86196;
    /** u8 */
    public static final int np2netpmm = 90292;
    /** u8 */
    public static final int uselgy98 = 90293;
    /** u16 */
    public static final int lgy98io = 90294;
    /** u8 */
    public static final int lgy98irq = 90296;
    /** u8[6] */
    public static final int lgy98mac = 90297;
    /** u8 */
    public static final int wabasw = 90303;
    /** u8 */
    public static final int usegd5430 = 90304;
    /** u16 */
    public static final int gd5430type = 90306;
    /** u8 */
    public static final int gd5430fakecur = 90308;
    /** u8 */
    public static final int gd5430melofs = 90309;
    /** u8 */
    public static final int ga98nb_bigscrn_ex = 90310;
    /** u8 */
    public static final int usega1280a = 90311;
    /** u8 */
    public static final int usemodex = 90312;
    /** u8 */
    public static final int usegpib = 90313;
    /** u8 */
    public static final int gpibirq = 90314;
    /** u8 */
    public static final int gpibmode = 90315;
    /** u8 */
    public static final int gpibaddr = 90316;
    /** u8 */
    public static final int gpibexio = 90317;
    /** u8 */
    public static final int usepci = 90318;
    /** u8 */
    public static final int pci_bios32 = 90319;
    /** u8 */
    public static final int pci_pcmc = 90320;
    /** u8 */
    public static final int statsave = 90321;
    /** u8 */
    public static final int fddrive3 = 90322;
    /** u8 */
    public static final int fddrive4 = 90323;
    /** u8 */
    public static final int winntfix = 90324;
    /** u16 */
    public static final int sysiomsk = 90326;
    /** u8 */
    public static final int memchkmx = 90328;
    /** u8 */
    public static final int sbeeplen = 90329;
    /** u8 */
    public static final int sbeepadj = 90330;
    /** u8 */
    public static final int biosioemu = 90331;
    /** s8[16] */
    public static final int cpu_vendor = 90332;
    /** u32 */
    public static final int cpu_family = 90348;
    /** u32 */
    public static final int cpu_model = 90352;
    /** u32 */
    public static final int cpu_stepping = 90356;
    /** u32 */
    public static final int cpu_feature = 90360;
    /** u32 */
    public static final int cpu_feature_ex = 90364;
    /** s8[64] */
    public static final int cpu_brandstring = 90368;
    /** s8[16] */
    public static final int cpu_vendor_o = 90432;
    /** s8[64] */
    public static final int cpu_brandstring_o = 90448;
    /** u32 */
    public static final int cpu_brandid = 90512;
    /** u32 */
    public static final int cpu_feature_ecx = 90516;
    /** u32 */
    public static final int cpu_feature_ex_ecx = 90520;
    /** u32 */
    public static final int cpu_eflags_mask = 90524;
    /** u8 */
    public static final int fpu_type = 90528;
    /** u8 */
    public static final int memcheckspeed = 90529;
    /** u8 */
    public static final int useram_d = 90530;
    /** u8 */
    public static final int usepegcplane = 90531;
    /** u8 */
    public static final int usecdecc = 90532;
    /** u8 */
    public static final int cddtskip = 90533;
    /** u8 */
    public static final int gameport = 90534;
    /** u8 */
    public static final int analogjoy = 90535;
    /** u8 */
    public static final int allowMOVCS = 90536;
    /** u8 */
    public static final int usetexthook = 90537;
    /** u8 */
    public static final int rascsi92 = 90538;
    /** u8 */
    public static final int nbeepofs = 90539;
    /** s64 */
    public static final int cal_vofs = 90544;
    /** u32 */
    public static final int emuspeed = 90552;
    /** s8[256] */
    public static final int fontface = 90556;
    /** u8 */
    public static final int slowmous = 90812;
    /** u8 */
    public static final int gdcwovrg = 90813;
    /** bool */
    public static final int vf1_enable = 90814;
    /** bool */
    public static final int vf1_bmponly = 90815;
    /** u8 */
    public static final int vf1_pcount = 90816;
    /** u8 */
    public static final int vf1_pno = 90817;
    /** u8[2][3] */
    public static final int vf1_profile = 90818;
    /** u32[8][3][3] */
    public static final int vf1_param = 90824;
    /** u8 */
    public static final int keyrepeat_enable = 91112;
    /** u16 */
    public static final int keyrepeat_delay = 91114;
    /** u16 */
    public static final int keyrepeat_interval = 91116;
}
