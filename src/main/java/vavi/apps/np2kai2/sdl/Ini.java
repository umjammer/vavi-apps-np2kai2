// ported from np2kai: sdl/ini.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Profile;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.io.Bmsio;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.COMCFG;
import vavi.apps.np2kai2.struct.INITBL;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct._BMSIOCFG;
import vavi.apps.np2kai2.struct._INIARG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ini.c
 */
@SuppressWarnings("unused")
public final class Ini {

    private Ini() {}

    public static final int INIRO_STR = 256;
    public static final int INIRO_BOOL = 257;
    public static final int INIRO_BITMAP = 258;
    public static final int INIRO_UINT8 = 266;
    public static final int INIRO_HEX8 = 270;
    public static final int INIMAX_UINT8 = 522;
    public static final int INIAND_UINT8 = 1034;
    public static final int INIROMAX_SINT32 = 776;
    public static final int INIROAND_HEX32 = 1296;
    public static final int INIRO_BYTE3 = 274;
    public static final int INIRO_KB = 275;

    public static final int ini_title = alloc(17, 4);
    public static final int inifile = alloc(12, 4);
    public static final int iniitem = alloc(233 * INITBL.SIZEOF, 4);
    public static final int iniread_flag = alloc(233, 4);
    public static final int s_szExt = alloc(5, 4);

    public static final int fp_inireadcb = fn((Fn.I_IIII) Ini::inireadcb);

    static final int s_0 = cstr("%d");
    static final int s_1 = cstr("%d,");
    static final int s_2 = cstr("%.2x ");
    static final int s_3 = cstr("DOS");
    static final int s_4 = cstr("JIS");
    static final int s_5 = cstr("106");
    static final int s_6 = cstr("JP");
    static final int s_7 = cstr("PCAT");
    static final int s_8 = cstr("AT");
    static final int s_9 = cstr("KEY101");
    static final int s_10 = cstr("ASCII");
    static final int s_11 = cstr("EN");
    static final int s_12 = cstr("US");
    static final int s_13 = cstr("101");
    static final int s_14 = cstr("NEAREST");
    static final int s_15 = cstr("TILES");
    static final int s_16 = cstr("HYPER");
    static final int s_17 = cstr("%.2x");
    static final int s_18 = cstr("BILINEAR");
    static final int s_19 = cstr("[");
    static final int s_20 = cstr("]\n");
    static final int s_21 = cstr("%s");
    static final int s_22 = cstr(" = ");
    static final int s_23 = cstr("\n");
    static final int s_24 = cstr("Loading %s from %s\n");
    static final int s_25 = cstr("Saving %s to %s\n");

    /** initial values of the static data */
    public static void init_() {
        init_0();
        init_1();
    }

    private static void init_0() {
        stz(ini_title, "NekoProject21kai");
        stz(inifile, "np21kai.cfg");
        stz(iniitem + INITBL.item, "FDfolder");
        st16(iniitem + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + INITBL.value, Np2.fddfolder);
        st32(iniitem + INITBL.arg, 4096);
        stz(iniitem + 1 * INITBL.SIZEOF + INITBL.item, "HDfolder");
        st16(iniitem + 1 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 1 * INITBL.SIZEOF + INITBL.value, Np2.hddfolder);
        st32(iniitem + 1 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 2 * INITBL.SIZEOF + INITBL.item, "bmap_Dir");
        st16(iniitem + 2 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 2 * INITBL.SIZEOF + INITBL.value, Np2.bmpfilefolder);
        st32(iniitem + 2 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 3 * INITBL.SIZEOF + INITBL.item, "bmap_Num");
        st16(iniitem + 3 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 3 * INITBL.SIZEOF + INITBL.value, Np2.bmpfilenumber);
        stz(iniitem + 4 * INITBL.SIZEOF + INITBL.item, "fontfile");
        st16(iniitem + 4 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 4 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fontfile);
        st32(iniitem + 4 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 5 * INITBL.SIZEOF + INITBL.item, "biospath");
        st16(iniitem + 5 * INITBL.SIZEOF + INITBL.itemtype, INIRO_STR);
        st32(iniitem + 5 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.biospath);
        st32(iniitem + 5 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 6 * INITBL.SIZEOF + INITBL.item, "use_hdrv");
        st16(iniitem + 6 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 6 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.hdrvenable);
        stz(iniitem + 7 * INITBL.SIZEOF + INITBL.item, "hdrvroot");
        st16(iniitem + 7 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 7 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.hdrvroot);
        st32(iniitem + 7 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 8 * INITBL.SIZEOF + INITBL.item, "hdrv_acc");
        st16(iniitem + 8 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 8 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.hdrvacc);
        stz(iniitem + 9 * INITBL.SIZEOF + INITBL.item, "usehdrvn");
        st16(iniitem + 9 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 9 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.hdrvntenable);
        stz(iniitem + 10 * INITBL.SIZEOF + INITBL.item, "pc_model");
        st16(iniitem + 10 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 10 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.model);
        st32(iniitem + 10 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 11 * INITBL.SIZEOF + INITBL.item, "clk_base");
        st16(iniitem + 11 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 11 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.baseclock);
        stz(iniitem + 12 * INITBL.SIZEOF + INITBL.item, "clk_mult");
        st16(iniitem + 12 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 12 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.multiple);
        stz(iniitem + 13 * INITBL.SIZEOF + INITBL.item, "DIPswtch");
        st16(iniitem + 13 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 13 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.dipsw);
        st32(iniitem + 13 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 14 * INITBL.SIZEOF + INITBL.item, "MEMswtch");
        st16(iniitem + 14 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 14 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.memsw);
        st32(iniitem + 14 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 15 * INITBL.SIZEOF + INITBL.item, "ExMemory");
        st16(iniitem + 15 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 15 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.EXTMEM);
        st32(iniitem + 15 * INITBL.SIZEOF + INITBL.arg, 13);
        stz(iniitem + 16 * INITBL.SIZEOF + INITBL.item, "ITF_WORK");
        st16(iniitem + 16 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 16 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.ITF_WORK);
        stz(iniitem + 17 * INITBL.SIZEOF + INITBL.item, "HDD1FILE");
        st16(iniitem + 17 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 17 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sasihdd);
        st32(iniitem + 17 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 18 * INITBL.SIZEOF + INITBL.item, "HDD2FILE");
        st16(iniitem + 18 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 18 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sasihdd + 4096);
        st32(iniitem + 18 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 19 * INITBL.SIZEOF + INITBL.item, "SCSIHDD0");
        st16(iniitem + 19 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 19 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.scsihdd);
        st32(iniitem + 19 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 20 * INITBL.SIZEOF + INITBL.item, "SCSIHDD1");
        st16(iniitem + 20 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 20 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.scsihdd + 4096);
        st32(iniitem + 20 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 21 * INITBL.SIZEOF + INITBL.item, "SCSIHDD2");
        st16(iniitem + 21 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 21 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.scsihdd + 8192);
        st32(iniitem + 21 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 22 * INITBL.SIZEOF + INITBL.item, "SCSIHDD3");
        st16(iniitem + 22 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 22 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.scsihdd + 12288);
        st32(iniitem + 22 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 23 * INITBL.SIZEOF + INITBL.item, "HDD3FILE");
        st16(iniitem + 23 * INITBL.SIZEOF + INITBL.itemtype, INIRO_STR);
        st32(iniitem + 23 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sasihdd + 8192);
        st32(iniitem + 23 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 24 * INITBL.SIZEOF + INITBL.item, "HDD4FILE");
        st16(iniitem + 24 * INITBL.SIZEOF + INITBL.itemtype, INIRO_STR);
        st32(iniitem + 24 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sasihdd + 12288);
        st32(iniitem + 24 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 25 * INITBL.SIZEOF + INITBL.item, "IDE1TYPE");
        st16(iniitem + 25 * INITBL.SIZEOF + INITBL.itemtype, INIRO_UINT8);
        st32(iniitem + 25 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idetype);
        stz(iniitem + 26 * INITBL.SIZEOF + INITBL.item, "IDE2TYPE");
        st16(iniitem + 26 * INITBL.SIZEOF + INITBL.itemtype, INIRO_UINT8);
        st32(iniitem + 26 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idetype + 1);
        stz(iniitem + 27 * INITBL.SIZEOF + INITBL.item, "IDE3TYPE");
        st16(iniitem + 27 * INITBL.SIZEOF + INITBL.itemtype, INIRO_UINT8);
        st32(iniitem + 27 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idetype + 2);
        stz(iniitem + 28 * INITBL.SIZEOF + INITBL.item, "IDE4TYPE");
        st16(iniitem + 28 * INITBL.SIZEOF + INITBL.itemtype, INIRO_UINT8);
        st32(iniitem + 28 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idetype + 3);
        stz(iniitem + 29 * INITBL.SIZEOF + INITBL.item, "IDE_BIOS");
        st16(iniitem + 29 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 29 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idebios);
        stz(iniitem + 30 * INITBL.SIZEOF + INITBL.item, "AIDEBIOS");
        st16(iniitem + 30 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 30 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.autoidebios);
        stz(iniitem + 31 * INITBL.SIZEOF + INITBL.item, "IDERWAIT");
        st16(iniitem + 31 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 31 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.iderwait);
        stz(iniitem + 32 * INITBL.SIZEOF + INITBL.item, "IDEWWAIT");
        st16(iniitem + 32 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 32 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idewwait);
        stz(iniitem + 33 * INITBL.SIZEOF + INITBL.item, "IDEMWAIT");
        st16(iniitem + 33 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 33 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idemwait);
        stz(iniitem + 34 * INITBL.SIZEOF + INITBL.item, "SampleHz");
        st16(iniitem + 34 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 34 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.samplingrate);
        stz(iniitem + 35 * INITBL.SIZEOF + INITBL.item, "Latencys");
        st16(iniitem + 35 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 35 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.delayms);
        stz(iniitem + 36 * INITBL.SIZEOF + INITBL.item, "SNDboard");
        st16(iniitem + 36 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 36 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.SOUND_SW);
        stz(iniitem + 37 * INITBL.SIZEOF + INITBL.item, "BEEP_vol");
        st16(iniitem + 37 * INITBL.SIZEOF + INITBL.itemtype, INIAND_UINT8);
        st32(iniitem + 37 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.BEEP_VOL);
        st32(iniitem + 37 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 38 * INITBL.SIZEOF + INITBL.item, "xspeaker");
        st16(iniitem + 38 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 38 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd_x);
        stz(iniitem + 39 * INITBL.SIZEOF + INITBL.item, "SND14vol");
        st16(iniitem + 39 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 39 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vol14);
        st32(iniitem + 39 * INITBL.SIZEOF + INITBL.arg, 6);
        stz(iniitem + 40 * INITBL.SIZEOF + INITBL.item, "opt26BRD");
        st16(iniitem + 40 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 40 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd26opt);
        stz(iniitem + 41 * INITBL.SIZEOF + INITBL.item, "opt86BRD");
        st16(iniitem + 41 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 41 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd86opt);
        stz(iniitem + 42 * INITBL.SIZEOF + INITBL.item, "optSPBRD");
        st16(iniitem + 42 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 42 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.spbopt);
        stz(iniitem + 43 * INITBL.SIZEOF + INITBL.item, "optSPBVR");
        st16(iniitem + 43 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 43 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.spb_vrc);
        stz(iniitem + 44 * INITBL.SIZEOF + INITBL.item, "optSPBVL");
        st16(iniitem + 44 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 44 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.spb_vrl);
        st32(iniitem + 44 * INITBL.SIZEOF + INITBL.arg, 24);
        stz(iniitem + 45 * INITBL.SIZEOF + INITBL.item, "optSPB_X");
        st16(iniitem + 45 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 45 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.spb_x);
        stz(iniitem + 46 * INITBL.SIZEOF + INITBL.item, "USEMPU98");
        st16(iniitem + 46 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 46 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.mpuenable);
        stz(iniitem + 47 * INITBL.SIZEOF + INITBL.item, "optMPU98");
        st16(iniitem + 47 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 47 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.mpuopt);
        stz(iniitem + 48 * INITBL.SIZEOF + INITBL.item, "optMPUAT");
        st16(iniitem + 48 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 48 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.mpu_at);
        stz(iniitem + 49 * INITBL.SIZEOF + INITBL.item, "USE_SMPU");
        st16(iniitem + 49 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 49 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.smpuenable);
        stz(iniitem + 50 * INITBL.SIZEOF + INITBL.item, "opt_SMPU");
        st16(iniitem + 50 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 50 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.smpuopt);
        stz(iniitem + 51 * INITBL.SIZEOF + INITBL.item, "SMPUMUTB");
        st16(iniitem + 51 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 51 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.smpumuteB);
        stz(iniitem + 52 * INITBL.SIZEOF + INITBL.item, "opt118io");
        st16(iniitem + 52 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX16);
        st32(iniitem + 52 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118io);
        stz(iniitem + 53 * INITBL.SIZEOF + INITBL.item, "opt118id");
        st16(iniitem + 53 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 53 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118id);
        stz(iniitem + 54 * INITBL.SIZEOF + INITBL.item, "opt118dm");
        st16(iniitem + 54 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 54 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118dma);
        stz(iniitem + 55 * INITBL.SIZEOF + INITBL.item, "opt118if");
        st16(iniitem + 55 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 55 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118irqf);
        stz(iniitem + 56 * INITBL.SIZEOF + INITBL.item, "opt118ip");
        st16(iniitem + 56 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 56 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118irqp);
        stz(iniitem + 57 * INITBL.SIZEOF + INITBL.item, "opt118im");
        st16(iniitem + 57 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 57 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118irqm);
        stz(iniitem + 58 * INITBL.SIZEOF + INITBL.item, "opt118ro");
        st16(iniitem + 58 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 58 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.snd118rom);
        stz(iniitem + 59 * INITBL.SIZEOF + INITBL.item, "optwssid");
        st16(iniitem + 59 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 59 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwssid);
        stz(iniitem + 60 * INITBL.SIZEOF + INITBL.item, "optwssdm");
        st16(iniitem + 60 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 60 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwssdma);
        stz(iniitem + 61 * INITBL.SIZEOF + INITBL.item, "optwssip");
        st16(iniitem + 61 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 61 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwssirq);
        stz(iniitem + 62 * INITBL.SIZEOF + INITBL.item, "optwsio");
        st16(iniitem + 62 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX16);
        st32(iniitem + 62 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwsio);
        stz(iniitem + 63 * INITBL.SIZEOF + INITBL.item, "optwsdm");
        st16(iniitem + 63 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 63 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwsdma);
        stz(iniitem + 64 * INITBL.SIZEOF + INITBL.item, "optwsirq");
        st16(iniitem + 64 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 64 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwsirq);
        stz(iniitem + 65 * INITBL.SIZEOF + INITBL.item, "optwspnp");
        st16(iniitem + 65 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 65 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwspnp);
        stz(iniitem + 66 * INITBL.SIZEOF + INITBL.item, "optwspcm");
        st16(iniitem + 66 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 66 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndwspcm);
        stz(iniitem + 67 * INITBL.SIZEOF + INITBL.item, "optsb16p");
        st16(iniitem + 67 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX8);
        st32(iniitem + 67 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndsb16io);
        stz(iniitem + 68 * INITBL.SIZEOF + INITBL.item, "optsb16d");
        st16(iniitem + 68 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 68 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndsb16dma);
        stz(iniitem + 69 * INITBL.SIZEOF + INITBL.item, "optsb16i");
        st16(iniitem + 69 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 69 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndsb16irq);
        stz(iniitem + 70 * INITBL.SIZEOF + INITBL.item, "optsb16A");
        st16(iniitem + 70 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 70 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sndsb16at);
        stz(iniitem + 71 * INITBL.SIZEOF + INITBL.item, "volume_F");
        st16(iniitem + 71 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 71 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vol_fm);
        st32(iniitem + 71 * INITBL.SIZEOF + INITBL.arg, 128);
        stz(iniitem + 72 * INITBL.SIZEOF + INITBL.item, "volume_S");
        st16(iniitem + 72 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 72 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vol_ssg);
        st32(iniitem + 72 * INITBL.SIZEOF + INITBL.arg, 128);
        stz(iniitem + 73 * INITBL.SIZEOF + INITBL.item, "volume_A");
        st16(iniitem + 73 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 73 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vol_adpcm);
        st32(iniitem + 73 * INITBL.SIZEOF + INITBL.arg, 128);
        stz(iniitem + 74 * INITBL.SIZEOF + INITBL.item, "volume_P");
        st16(iniitem + 74 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 74 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vol_pcm);
        st32(iniitem + 74 * INITBL.SIZEOF + INITBL.arg, 128);
        stz(iniitem + 75 * INITBL.SIZEOF + INITBL.item, "volume_R");
        st16(iniitem + 75 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 75 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vol_rhythm);
        st32(iniitem + 75 * INITBL.SIZEOF + INITBL.arg, 128);
        stz(iniitem + 76 * INITBL.SIZEOF + INITBL.item, "DAVOLUME");
        st16(iniitem + 76 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 76 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.davolume);
        st32(iniitem + 76 * INITBL.SIZEOF + INITBL.arg, 128);
        stz(iniitem + 77 * INITBL.SIZEOF + INITBL.item, "USEFMGEN");
        st16(iniitem + 77 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 77 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usefmgen);
        stz(iniitem + 78 * INITBL.SIZEOF + INITBL.item, "Seek_Snd");
        st16(iniitem + 78 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 78 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.MOTOR);
        stz(iniitem + 79 * INITBL.SIZEOF + INITBL.item, "Seek_Vol");
        st16(iniitem + 79 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 79 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.MOTORVOL);
        st32(iniitem + 79 * INITBL.SIZEOF + INITBL.arg, 100);
        stz(iniitem + 80 * INITBL.SIZEOF + INITBL.item, "FDDSndDev");
        st16(iniitem + 80 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 80 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fddSndDevice);
        stz(iniitem + 81 * INITBL.SIZEOF + INITBL.item, "FDDSndVol");
        st16(iniitem + 81 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 81 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fddSndVol);
        st32(iniitem + 81 * INITBL.SIZEOF + INITBL.arg, 200);
        stz(iniitem + 82 * INITBL.SIZEOF + INITBL.item, "BrdSndDev");
        st16(iniitem + 82 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 82 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.boardSndDevice);
        stz(iniitem + 83 * INITBL.SIZEOF + INITBL.item, "BrdSndVol");
        st16(iniitem + 83 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 83 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.boardSndVol);
        st32(iniitem + 83 * INITBL.SIZEOF + INITBL.arg, 200);
        stz(iniitem + 84 * INITBL.SIZEOF + INITBL.item, "btnRAPID");
        st16(iniitem + 84 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 84 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.BTN_RAPID);
        stz(iniitem + 85 * INITBL.SIZEOF + INITBL.item, "btn_MODE");
        st16(iniitem + 85 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 85 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.BTN_MODE);
        stz(iniitem + 86 * INITBL.SIZEOF + INITBL.item, "MS_RAPID");
        st16(iniitem + 86 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 86 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.MOUSERAPID);
        stz(iniitem + 87 * INITBL.SIZEOF + INITBL.item, "VRAMwait");
        st16(iniitem + 87 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 87 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.wait_);
        st32(iniitem + 87 * INITBL.SIZEOF + INITBL.arg, 6);
        stz(iniitem + 88 * INITBL.SIZEOF + INITBL.item, "DispSync");
        st16(iniitem + 88 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 88 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.DISPSYNC);
        stz(iniitem + 89 * INITBL.SIZEOF + INITBL.item, "Real_Pal");
        st16(iniitem + 89 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 89 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.RASTER);
        stz(iniitem + 90 * INITBL.SIZEOF + INITBL.item, "RPal_tim");
        st16(iniitem + 90 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 90 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.realpal);
        st32(iniitem + 90 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 91 * INITBL.SIZEOF + INITBL.item, "uPD72020");
        st16(iniitem + 91 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 91 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.uPD72020);
        stz(iniitem + 92 * INITBL.SIZEOF + INITBL.item, "GRCG_EGC");
        st16(iniitem + 92 * INITBL.SIZEOF + INITBL.itemtype, INIAND_UINT8);
        st32(iniitem + 92 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.grcg);
        st32(iniitem + 92 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 93 * INITBL.SIZEOF + INITBL.item, "color16b");
        st16(iniitem + 93 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 93 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.color16);
        stz(iniitem + 94 * INITBL.SIZEOF + INITBL.item, "skipline");
        st16(iniitem + 94 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 94 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.skipline);
        stz(iniitem + 95 * INITBL.SIZEOF + INITBL.item, "skplight");
        st16(iniitem + 95 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_SINT16);
        st32(iniitem + 95 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.skiplight);
        stz(iniitem + 96 * INITBL.SIZEOF + INITBL.item, "LCD_MODE");
        st16(iniitem + 96 * INITBL.SIZEOF + INITBL.itemtype, INIAND_UINT8);
        st32(iniitem + 96 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.LCD_MODE);
        st32(iniitem + 96 * INITBL.SIZEOF + INITBL.arg, 0x03);
        stz(iniitem + 97 * INITBL.SIZEOF + INITBL.item, "BG_COLOR");
        st16(iniitem + 97 * INITBL.SIZEOF + INITBL.itemtype, INIROAND_HEX32);
        st32(iniitem + 97 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.BG_COLOR);
        st32(iniitem + 97 * INITBL.SIZEOF + INITBL.arg, 0xffffff);
        stz(iniitem + 98 * INITBL.SIZEOF + INITBL.item, "FG_COLOR");
        st16(iniitem + 98 * INITBL.SIZEOF + INITBL.itemtype, INIROAND_HEX32);
        st32(iniitem + 98 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.FG_COLOR);
        st32(iniitem + 98 * INITBL.SIZEOF + INITBL.arg, 0xffffff);
        stz(iniitem + 99 * INITBL.SIZEOF + INITBL.item, "pc9861_e");
        st16(iniitem + 99 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 99 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.pc9861enable);
        stz(iniitem + 100 * INITBL.SIZEOF + INITBL.item, "pc9861_s");
        st16(iniitem + 100 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 100 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.pc9861sw);
        st32(iniitem + 100 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 101 * INITBL.SIZEOF + INITBL.item, "pc9861_j");
        st16(iniitem + 101 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 101 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.pc9861jmp);
        st32(iniitem + 101 * INITBL.SIZEOF + INITBL.arg, 6);
        stz(iniitem + 102 * INITBL.SIZEOF + INITBL.item, "calendar");
        st16(iniitem + 102 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 102 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.calendar);
        stz(iniitem + 103 * INITBL.SIZEOF + INITBL.item, "USE144FD");
        st16(iniitem + 103 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 103 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usefd144);
        stz(iniitem + 104 * INITBL.SIZEOF + INITBL.item, "FDDRIVE1");
        st16(iniitem + 104 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BITMAP);
        st32(iniitem + 104 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fddequip);
        stz(iniitem + 105 * INITBL.SIZEOF + INITBL.item, "FDDRIVE2");
        st16(iniitem + 105 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BITMAP);
        st32(iniitem + 105 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fddequip);
        st32(iniitem + 105 * INITBL.SIZEOF + INITBL.arg, 1);
        stz(iniitem + 106 * INITBL.SIZEOF + INITBL.item, "FDDRIVE3");
        st16(iniitem + 106 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BITMAP);
        st32(iniitem + 106 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fddequip);
        st32(iniitem + 106 * INITBL.SIZEOF + INITBL.arg, 2);
        stz(iniitem + 107 * INITBL.SIZEOF + INITBL.item, "FDDRIVE4");
        st16(iniitem + 107 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BITMAP);
        st32(iniitem + 107 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fddequip);
        st32(iniitem + 107 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 108 * INITBL.SIZEOF + INITBL.item, "Use_BMS_");
        st16(iniitem + 108 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 108 * INITBL.SIZEOF + INITBL.value, Bmsio.bmsiocfg + _BMSIOCFG.enabled);
        stz(iniitem + 109 * INITBL.SIZEOF + INITBL.item, "BMS_Port");
        st16(iniitem + 109 * INITBL.SIZEOF + INITBL.itemtype, INIROAND_HEX32);
        st32(iniitem + 109 * INITBL.SIZEOF + INITBL.value, Bmsio.bmsiocfg + _BMSIOCFG.port);
        stz(iniitem + 110 * INITBL.SIZEOF + INITBL.item, "BMS_Size");
        st16(iniitem + 110 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 110 * INITBL.SIZEOF + INITBL.value, Bmsio.bmsiocfg + _BMSIOCFG.numbanks);
        st32(iniitem + 110 * INITBL.SIZEOF + INITBL.arg, 256);
        stz(iniitem + 111 * INITBL.SIZEOF + INITBL.item, "NP2NETTAP");
        st16(iniitem + 111 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 111 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.np2nettap);
        stz(iniitem + 112 * INITBL.SIZEOF + INITBL.item, "NP2NETPMM");
        st16(iniitem + 112 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 112 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.np2netpmm);
        stz(iniitem + 113 * INITBL.SIZEOF + INITBL.item, "USELGY98");
        st16(iniitem + 113 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 113 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.uselgy98);
        stz(iniitem + 114 * INITBL.SIZEOF + INITBL.item, "LGY98_IO");
        st16(iniitem + 114 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 114 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.lgy98io);
        stz(iniitem + 115 * INITBL.SIZEOF + INITBL.item, "LGY98IRQ");
        st16(iniitem + 115 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 115 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.lgy98irq);
        stz(iniitem + 116 * INITBL.SIZEOF + INITBL.item, "LGY98MAC");
        st16(iniitem + 116 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 116 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.lgy98mac);
        st32(iniitem + 116 * INITBL.SIZEOF + INITBL.arg, 6);
        stz(iniitem + 117 * INITBL.SIZEOF + INITBL.item, "WAB_ANSW");
        st16(iniitem + 117 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 117 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.wabasw);
        stz(iniitem + 118 * INITBL.SIZEOF + INITBL.item, "USE_CLGD");
        st16(iniitem + 118 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 118 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usegd5430);
        stz(iniitem + 119 * INITBL.SIZEOF + INITBL.item, "CLGDTYPE");
        st16(iniitem + 119 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 119 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gd5430type);
        st32(iniitem + 119 * INITBL.SIZEOF + INITBL.arg, 0x5B);
        stz(iniitem + 120 * INITBL.SIZEOF + INITBL.item, "CLGDFCUR");
        st16(iniitem + 120 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 120 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gd5430fakecur);
        stz(iniitem + 121 * INITBL.SIZEOF + INITBL.item, "GDMELOFS");
        st16(iniitem + 121 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 121 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gd5430melofs);
        st32(iniitem + 121 * INITBL.SIZEOF + INITBL.arg, 0x0);
        stz(iniitem + 122 * INITBL.SIZEOF + INITBL.item, "GANBBSEX");
        st16(iniitem + 122 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 122 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.ga98nb_bigscrn_ex);
        stz(iniitem + 123 * INITBL.SIZEOF + INITBL.item, "USEGADSP");
        st16(iniitem + 123 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 123 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usega1280a);
        stz(iniitem + 124 * INITBL.SIZEOF + INITBL.item, "USEMODEX");
        st16(iniitem + 124 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 124 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usemodex);
        stz(iniitem + 125 * INITBL.SIZEOF + INITBL.item, "USE_GPIB");
        st16(iniitem + 125 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 125 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usegpib);
        stz(iniitem + 126 * INITBL.SIZEOF + INITBL.item, "GPIB_IRQ");
        st16(iniitem + 126 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 126 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gpibirq);
        st32(iniitem + 126 * INITBL.SIZEOF + INITBL.arg, 12);
        stz(iniitem + 127 * INITBL.SIZEOF + INITBL.item, "GPIBMODE");
        st16(iniitem + 127 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 127 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gpibmode);
        st32(iniitem + 127 * INITBL.SIZEOF + INITBL.arg, 1);
        stz(iniitem + 128 * INITBL.SIZEOF + INITBL.item, "GPIBADDR");
        st16(iniitem + 128 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 128 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gpibaddr);
        stz(iniitem + 129 * INITBL.SIZEOF + INITBL.item, "GPIBEXIO");
        st16(iniitem + 129 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 129 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gpibexio);
        stz(iniitem + 130 * INITBL.SIZEOF + INITBL.item, "USE98PCI");
        st16(iniitem + 130 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 130 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usepci);
        stz(iniitem + 131 * INITBL.SIZEOF + INITBL.item, "PCI_PCMC");
        st16(iniitem + 131 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 131 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.pci_pcmc);
        stz(iniitem + 132 * INITBL.SIZEOF + INITBL.item, "P_BIOS32");
        st16(iniitem + 132 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 132 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.pci_bios32);
        stz(iniitem + 133 * INITBL.SIZEOF + INITBL.item, "TIMERFIX");
        st16(iniitem + 133 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 133 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.timerfix);
        stz(iniitem + 134 * INITBL.SIZEOF + INITBL.item, "WINNTFIX");
        st16(iniitem + 134 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 134 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.winntfix);
        stz(iniitem + 135 * INITBL.SIZEOF + INITBL.item, "SYSIOMSK");
        st16(iniitem + 135 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX16);
        st32(iniitem + 135 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sysiomsk);
        stz(iniitem + 136 * INITBL.SIZEOF + INITBL.item, "MEMCHKMX");
        st16(iniitem + 136 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 136 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.memchkmx);
        stz(iniitem + 137 * INITBL.SIZEOF + INITBL.item, "SBEEPLEN");
        st16(iniitem + 137 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 137 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sbeeplen);
        stz(iniitem + 138 * INITBL.SIZEOF + INITBL.item, "SBEEPADJ");
        st16(iniitem + 138 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 138 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.sbeepadj);
        stz(iniitem + 139 * INITBL.SIZEOF + INITBL.item, "cpu_vend");
        st16(iniitem + 139 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 139 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_vendor_o);
        st32(iniitem + 139 * INITBL.SIZEOF + INITBL.arg, 15);
        stz(iniitem + 140 * INITBL.SIZEOF + INITBL.item, "cpu_fami");
        st16(iniitem + 140 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 140 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_family);
        stz(iniitem + 141 * INITBL.SIZEOF + INITBL.item, "cpu_mode");
        st16(iniitem + 141 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 141 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_model);
        stz(iniitem + 142 * INITBL.SIZEOF + INITBL.item, "cpu_step");
        st16(iniitem + 142 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 142 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_stepping);
        stz(iniitem + 143 * INITBL.SIZEOF + INITBL.item, "cpu_feat");
        st16(iniitem + 143 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX32);
        st32(iniitem + 143 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_feature);
        stz(iniitem + 144 * INITBL.SIZEOF + INITBL.item, "cpu_f_ex");
        st16(iniitem + 144 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX32);
        st32(iniitem + 144 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_feature_ex);
        stz(iniitem + 145 * INITBL.SIZEOF + INITBL.item, "cpu_bran");
        st16(iniitem + 145 * INITBL.SIZEOF + INITBL.itemtype, INIRO_STR);
        st32(iniitem + 145 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_brandstring_o);
        st32(iniitem + 145 * INITBL.SIZEOF + INITBL.arg, 63);
        stz(iniitem + 146 * INITBL.SIZEOF + INITBL.item, "cpu_brid");
        st16(iniitem + 146 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX32);
        st32(iniitem + 146 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_brandid);
        stz(iniitem + 147 * INITBL.SIZEOF + INITBL.item, "cpu_fecx");
        st16(iniitem + 147 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX32);
        st32(iniitem + 147 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_feature_ecx);
        stz(iniitem + 148 * INITBL.SIZEOF + INITBL.item, "cpu_eflg");
        st16(iniitem + 148 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_HEX32);
        st32(iniitem + 148 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cpu_eflags_mask);
        stz(iniitem + 149 * INITBL.SIZEOF + INITBL.item, "FPU_TYPE");
        st16(iniitem + 149 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 149 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fpu_type);
        stz(iniitem + 150 * INITBL.SIZEOF + INITBL.item, "memckspd");
        st16(iniitem + 150 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 150 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.memcheckspeed);
        stz(iniitem + 151 * INITBL.SIZEOF + INITBL.item, "USERAM_D");
        st16(iniitem + 151 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 151 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.useram_d);
        stz(iniitem + 152 * INITBL.SIZEOF + INITBL.item, "CONSTTSC");
        st16(iniitem + 152 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 152 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.consttsc);
        stz(iniitem + 153 * INITBL.SIZEOF + INITBL.item, "IDEBADDR");
        st16(iniitem + 153 * INITBL.SIZEOF + INITBL.itemtype, INIRO_HEX8);
        st32(iniitem + 153 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.idebaddr);
        stz(iniitem + 154 * INITBL.SIZEOF + INITBL.item, "GAMEPORT");
        st16(iniitem + 154 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 154 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.gameport);
        stz(iniitem + 155 * INITBL.SIZEOF + INITBL.item, "ANLG_JOY");
        st16(iniitem + 155 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 155 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.analogjoy);
        stz(iniitem + 156 * INITBL.SIZEOF + INITBL.item, "USEMOVCS");
        st16(iniitem + 156 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 156 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.allowMOVCS);
        stz(iniitem + 157 * INITBL.SIZEOF + INITBL.item, "USETHOOK");
        st16(iniitem + 157 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 157 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.usetexthook);
        stz(iniitem + 158 * INITBL.SIZEOF + INITBL.item, "RASCSI92");
        st16(iniitem + 158 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 158 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.rascsi92);
        stz(iniitem + 159 * INITBL.SIZEOF + INITBL.item, "NBEEPOFS");
        st16(iniitem + 159 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 159 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.nbeepofs);
        stz(iniitem + 160 * INITBL.SIZEOF + INITBL.item, "CAL_VOFS");
        st16(iniitem + 160 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_SINT64);
        st32(iniitem + 160 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.cal_vofs);
        stz(iniitem + 161 * INITBL.SIZEOF + INITBL.item, "CPUSPEED");
        st16(iniitem + 161 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 161 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.emuspeed);
        stz(iniitem + 162 * INITBL.SIZEOF + INITBL.item, "fontface");
        st16(iniitem + 162 * INITBL.SIZEOF + INITBL.itemtype, INIRO_STR);
        st32(iniitem + 162 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.fontface);
        st32(iniitem + 162 * INITBL.SIZEOF + INITBL.arg, 255);
        stz(iniitem + 163 * INITBL.SIZEOF + INITBL.item, "SLOWMOUS");
        st16(iniitem + 163 * INITBL.SIZEOF + INITBL.itemtype, INIRO_BOOL);
        st32(iniitem + 163 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.slowmous);
        stz(iniitem + 164 * INITBL.SIZEOF + INITBL.item, "keyboard");
        st16(iniitem + 164 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_KB);
        st32(iniitem + 164 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.KEYBOARD);
        stz(iniitem + 165 * INITBL.SIZEOF + INITBL.item, "Joystick");
        st16(iniitem + 165 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 165 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.JOYPAD1);
        stz(iniitem + 166 * INITBL.SIZEOF + INITBL.item, "Joy1_btn");
        st16(iniitem + 166 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 166 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.JOY1BTN);
        st32(iniitem + 166 * INITBL.SIZEOF + INITBL.arg, 4);
        stz(iniitem + 167 * INITBL.SIZEOF + INITBL.item, "Joy1_dev");
        st16(iniitem + 167 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 167 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.JOYDEV);
        st32(iniitem + 167 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 168 * INITBL.SIZEOF + INITBL.item, "Joy1amap");
        st16(iniitem + 168 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 168 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.JOYAXISMAP);
        st32(iniitem + 168 * INITBL.SIZEOF + INITBL.arg, 2);
        stz(iniitem + 169 * INITBL.SIZEOF + INITBL.item, "Joy1bmap");
        st16(iniitem + 169 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGH8);
        st32(iniitem + 169 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.JOYBTNMAP);
        st32(iniitem + 169 * INITBL.SIZEOF + INITBL.arg, 4);
        stz(iniitem + 170 * INITBL.SIZEOF + INITBL.item, "mpu98port");
        st16(iniitem + 170 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 170 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.mpu + COMCFG.port);
        st32(iniitem + 170 * INITBL.SIZEOF + INITBL.arg, Commng_h.COMPORT_MIDI);
        stz(iniitem + 171 * INITBL.SIZEOF + INITBL.item, "mpu98dir");
        st16(iniitem + 171 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 171 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.mpu + COMCFG.direct);
        stz(iniitem + 172 * INITBL.SIZEOF + INITBL.item, "mpu98map");
        st16(iniitem + 172 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 172 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.mpu + COMCFG.mout);
        st32(iniitem + 172 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 173 * INITBL.SIZEOF + INITBL.item, "mpu98min");
        st16(iniitem + 173 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 173 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.mpu + COMCFG.min);
        st32(iniitem + 173 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 174 * INITBL.SIZEOF + INITBL.item, "mpu98mdl");
        st16(iniitem + 174 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 174 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.mpu + COMCFG.mdl);
        st32(iniitem + 174 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 175 * INITBL.SIZEOF + INITBL.item, "mpu98def");
        st16(iniitem + 175 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 175 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.mpu + COMCFG.def);
        st32(iniitem + 175 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 176 * INITBL.SIZEOF + INITBL.item, "smpuAmap");
        st16(iniitem + 176 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 176 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuA + COMCFG.mout);
        st32(iniitem + 176 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 177 * INITBL.SIZEOF + INITBL.item, "smpuAmin");
        st16(iniitem + 177 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 177 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuA + COMCFG.min);
        st32(iniitem + 177 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 178 * INITBL.SIZEOF + INITBL.item, "smpuAmdl");
        st16(iniitem + 178 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 178 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuA + COMCFG.mdl);
        st32(iniitem + 178 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 179 * INITBL.SIZEOF + INITBL.item, "smpuAdef");
        st16(iniitem + 179 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 179 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuA + COMCFG.def);
        st32(iniitem + 179 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 180 * INITBL.SIZEOF + INITBL.item, "smpuBmap");
        st16(iniitem + 180 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 180 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuB + COMCFG.mout);
        st32(iniitem + 180 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 181 * INITBL.SIZEOF + INITBL.item, "smpuBmin");
        st16(iniitem + 181 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 181 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuB + COMCFG.min);
        st32(iniitem + 181 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 182 * INITBL.SIZEOF + INITBL.item, "smpuBmdl");
        st16(iniitem + 182 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 182 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuB + COMCFG.mdl);
        st32(iniitem + 182 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 183 * INITBL.SIZEOF + INITBL.item, "smpuBdef");
        st16(iniitem + 183 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 183 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.smpuB + COMCFG.def);
        st32(iniitem + 183 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 184 * INITBL.SIZEOF + INITBL.item, "com1port");
        st16(iniitem + 184 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 184 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.port);
        st32(iniitem + 184 * INITBL.SIZEOF + INITBL.arg, Commng_h.COMPORT_NONE);
        stz(iniitem + 185 * INITBL.SIZEOF + INITBL.item, "com1dir");
        st16(iniitem + 185 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 185 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.direct);
        st32(iniitem + 185 * INITBL.SIZEOF + INITBL.arg, 1);
        stz(iniitem + 186 * INITBL.SIZEOF + INITBL.item, "com1para");
        st16(iniitem + 186 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 186 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.param);
        stz(iniitem + 187 * INITBL.SIZEOF + INITBL.item, "com1_bps");
        st16(iniitem + 187 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 187 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.speed);
        stz(iniitem + 188 * INITBL.SIZEOF + INITBL.item, "com1mmap");
        st16(iniitem + 188 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 188 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.mout);
        st32(iniitem + 188 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 189 * INITBL.SIZEOF + INITBL.item, "com1mmdl");
        st16(iniitem + 189 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 189 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.mdl);
        st32(iniitem + 189 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 190 * INITBL.SIZEOF + INITBL.item, "com1mdef");
        st16(iniitem + 190 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 190 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + COMCFG.def);
        st32(iniitem + 190 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 191 * INITBL.SIZEOF + INITBL.item, "com2port");
        st16(iniitem + 191 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 191 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.port);
        st32(iniitem + 191 * INITBL.SIZEOF + INITBL.arg, Commng_h.COMPORT_NONE);
        stz(iniitem + 192 * INITBL.SIZEOF + INITBL.item, "com2dir");
        st16(iniitem + 192 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 192 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.direct);
        st32(iniitem + 192 * INITBL.SIZEOF + INITBL.arg, 1);
        stz(iniitem + 193 * INITBL.SIZEOF + INITBL.item, "com2para");
        st16(iniitem + 193 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 193 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.param);
        stz(iniitem + 194 * INITBL.SIZEOF + INITBL.item, "com2_bps");
        st16(iniitem + 194 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 194 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.speed);
        stz(iniitem + 195 * INITBL.SIZEOF + INITBL.item, "com2mmap");
        st16(iniitem + 195 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 195 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.mout);
        st32(iniitem + 195 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 196 * INITBL.SIZEOF + INITBL.item, "com2mmdl");
        st16(iniitem + 196 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 196 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.mdl);
        st32(iniitem + 196 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 197 * INITBL.SIZEOF + INITBL.item, "com2mdef");
        st16(iniitem + 197 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 197 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF + COMCFG.def);
        st32(iniitem + 197 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 198 * INITBL.SIZEOF + INITBL.item, "com3port");
        st16(iniitem + 198 * INITBL.SIZEOF + INITBL.itemtype, INIMAX_UINT8);
        st32(iniitem + 198 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.port);
        st32(iniitem + 198 * INITBL.SIZEOF + INITBL.arg, Commng_h.COMPORT_NONE);
        stz(iniitem + 199 * INITBL.SIZEOF + INITBL.item, "com3dir");
        st16(iniitem + 199 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 199 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.direct);
        st32(iniitem + 199 * INITBL.SIZEOF + INITBL.arg, 1);
        stz(iniitem + 200 * INITBL.SIZEOF + INITBL.item, "com3para");
        st16(iniitem + 200 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 200 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.param);
        stz(iniitem + 201 * INITBL.SIZEOF + INITBL.item, "com3_bps");
        st16(iniitem + 201 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT32);
        st32(iniitem + 201 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.speed);
        stz(iniitem + 202 * INITBL.SIZEOF + INITBL.item, "com3mmap");
        st16(iniitem + 202 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 202 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.mout);
        st32(iniitem + 202 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 203 * INITBL.SIZEOF + INITBL.item, "com3mmdl");
        st16(iniitem + 203 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 203 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.mdl);
        st32(iniitem + 203 * INITBL.SIZEOF + INITBL.arg, 64);
        stz(iniitem + 204 * INITBL.SIZEOF + INITBL.item, "com3mdef");
        st16(iniitem + 204 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_STR);
        st32(iniitem + 204 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF + COMCFG.def);
        st32(iniitem + 204 * INITBL.SIZEOF + INITBL.arg, 4096);
        stz(iniitem + 205 * INITBL.SIZEOF + INITBL.item, "e_resume");
        st16(iniitem + 205 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 205 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.resume);
        stz(iniitem + 206 * INITBL.SIZEOF + INITBL.item, "STATSAVE");
        st16(iniitem + 206 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 206 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.statsave);
        stz(iniitem + 207 * INITBL.SIZEOF + INITBL.item, "xrollkey");
        st16(iniitem + 207 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 207 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.xrollkey);
        stz(iniitem + 208 * INITBL.SIZEOF + INITBL.item, "sounddrv");
        st16(iniitem + 208 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_SNDDRV);
        st32(iniitem + 208 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.snddrv);
        stz(iniitem + 209 * INITBL.SIZEOF + INITBL.item, "s_NOWAIT");
        st16(iniitem + 209 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 209 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.NOWAIT);
        stz(iniitem + 210 * INITBL.SIZEOF + INITBL.item, "SkpFrame");
        st16(iniitem + 210 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 210 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.DRAW_SKIP);
        stz(iniitem + 211 * INITBL.SIZEOF + INITBL.item, "jast_snd");
        st16(iniitem + 211 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 211 * INITBL.SIZEOF + INITBL.value, Np2.np2oscfg + NP2OSCFG.jastsnd);
        stz(iniitem + 212 * INITBL.SIZEOF + INITBL.item, "vf1_enable");
        st16(iniitem + 212 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 212 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_enable);
        stz(iniitem + 213 * INITBL.SIZEOF + INITBL.item, "vf1_pcount");
        st16(iniitem + 213 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 213 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_pcount);
        st32(iniitem + 213 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 214 * INITBL.SIZEOF + INITBL.item, "vf1_pno");
        st16(iniitem + 214 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 214 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_pno);
        stz(iniitem + 215 * INITBL.SIZEOF + INITBL.item, "vf1_p0_fc");
        st16(iniitem + 215 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 215 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_profile);
        st32(iniitem + 215 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 216 * INITBL.SIZEOF + INITBL.item, "vf1_p0_fno");
        st16(iniitem + 216 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 216 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_profile + 1);
        st32(iniitem + 216 * INITBL.SIZEOF + INITBL.arg, 2);
        stz(iniitem + 217 * INITBL.SIZEOF + INITBL.item, "vf1_p0_p0");
        st16(iniitem + 217 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 217 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param);
        st32(iniitem + 217 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 218 * INITBL.SIZEOF + INITBL.item, "vf1_p0_p1");
        st16(iniitem + 218 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 218 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 32);
        st32(iniitem + 218 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 219 * INITBL.SIZEOF + INITBL.item, "vf1_p0_p2");
        st16(iniitem + 219 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 219 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 64);
        st32(iniitem + 219 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 220 * INITBL.SIZEOF + INITBL.item, "vf1_p1_fc");
        st16(iniitem + 220 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 220 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_profile + 2);
        st32(iniitem + 220 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 221 * INITBL.SIZEOF + INITBL.item, "vf1_p1_fno");
        st16(iniitem + 221 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 221 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_profile + 2 + 1);
        st32(iniitem + 221 * INITBL.SIZEOF + INITBL.arg, 2);
        stz(iniitem + 222 * INITBL.SIZEOF + INITBL.item, "vf1_p1_p0");
        st16(iniitem + 222 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 222 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 96);
        st32(iniitem + 222 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 223 * INITBL.SIZEOF + INITBL.item, "vf1_p1_p1");
        st16(iniitem + 223 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 223 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 96 + 32);
        st32(iniitem + 223 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 224 * INITBL.SIZEOF + INITBL.item, "vf1_p1_p2");
        st16(iniitem + 224 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 224 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 96 + 64);
        st32(iniitem + 224 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 225 * INITBL.SIZEOF + INITBL.item, "vf1_p2_fc");
        st16(iniitem + 225 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 225 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_profile + 4);
        st32(iniitem + 225 * INITBL.SIZEOF + INITBL.arg, 3);
        stz(iniitem + 226 * INITBL.SIZEOF + INITBL.item, "vf1_p2_fno");
        st16(iniitem + 226 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT8);
        st32(iniitem + 226 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_profile + 4 + 1);
        st32(iniitem + 226 * INITBL.SIZEOF + INITBL.arg, 2);
        stz(iniitem + 227 * INITBL.SIZEOF + INITBL.item, "vf1_p2_p0");
        st16(iniitem + 227 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 227 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 192);
        st32(iniitem + 227 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 228 * INITBL.SIZEOF + INITBL.item, "vf1_p2_p1");
        st16(iniitem + 228 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 228 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 192 + 32);
        st32(iniitem + 228 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 229 * INITBL.SIZEOF + INITBL.item, "vf1_p2_p2");
        st16(iniitem + 229 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_ARGU32);
        st32(iniitem + 229 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.vf1_param + 192 + 64);
        st32(iniitem + 229 * INITBL.SIZEOF + INITBL.arg, 8);
        stz(iniitem + 230 * INITBL.SIZEOF + INITBL.item, "keyrepeat_enable");
        st16(iniitem + 230 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(iniitem + 230 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.keyrepeat_enable);
        stz(iniitem + 231 * INITBL.SIZEOF + INITBL.item, "keyrepeat_delay");
        st16(iniitem + 231 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 231 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.keyrepeat_delay);
        st32(iniitem + 231 * INITBL.SIZEOF + INITBL.arg, 500);
        stz(iniitem + 232 * INITBL.SIZEOF + INITBL.item, "keyrepeat_interval");
        st16(iniitem + 232 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_UINT16);
        st32(iniitem + 232 * INITBL.SIZEOF + INITBL.value, Pccore.np2cfg + NP2CFG.keyrepeat_interval);
    }

    private static void init_1() {
        st32(iniitem + 232 * INITBL.SIZEOF + INITBL.arg, 50);
        stz(s_szExt, ".ini");
    }

    public static int inigetbmp(int ptr, int pos) {
        return ldu8(ptr + (pos >>> 3)) >> (pos & 7) & 1;
    }

    public static void inisetbmp(int ptr, int pos, int set) {
        int bit = 0;
        ptr += (pos >>> 3);
        bit = 1 << (pos & 7);
        if (set != 0) {
            st8(ptr, ldu8(ptr) | bit);
        } else {
            st8(ptr, ldu8(ptr) & ~bit);
        }
    }

    public static void inirdargu32(int src, int ini) {
        int dst = 0;
        int dsize = 0;
        int i = 0;
        int c = 0;
        dst = ld32(ini + INITBL.value);
        dsize = ld32(ini + INITBL.arg);
        for (i = 0; i < dsize; i++) {
            while (lds8(src) == ' ') {
                src++;
            }
            if (lds8(src) == 0) {
                break;
            }
            st32(dst + i * 4, Milstr.milstr_solveINT(src));
            while (lds8(src) != 0) {
                c = lds8(src++);
                if (c == ',') {
                    break;
                }
            }
        }
    }

    public static void iniwrsetargu32(int work, int size, int ini) {
        final int fp = enter(256);
        final int tmp = fp + 0;
        int ptr = 0;
        int arg = 0;
        int i = 0;
        ptr = ld32(ini + INITBL.value);
        arg = ld32(ini + INITBL.arg);
        for (i = 0; Integer.compareUnsigned(i, arg) < 0; i++) {
            if (Integer.compareUnsigned(i + 1, arg) >= 0) {
                Libc.snprintf(tmp, 256, s_0, va(ld32(ptr + i * 4)));
            } else {
                Libc.snprintf(tmp, 256, s_1, va(ld32(ptr + i * 4)));
            }
            Milstr.milutf8_ncat(work, tmp, size);
        }
        leave(fp + 256);
    }

    public static void inirdargs16(int src, int ini) {
        int dst = 0;
        int dsize = 0;
        int i = 0;
        int c = 0;
        dst = ld32(ini + INITBL.value);
        dsize = ld32(ini + INITBL.arg);
        for (i = 0; i < dsize; i++) {
            while (lds8(src) == ' ') {
                src++;
            }
            if (lds8(src) == 0) {
                break;
            }
            st16(dst + i * 2, (short) Milstr.milstr_solveINT(src));
            while (lds8(src) != 0) {
                c = lds8(src++);
                if (c == ',') {
                    break;
                }
            }
        }
    }

    public static void inirdargh8(int src, int ini) {
        int dst = 0;
        int dsize = 0;
        int i = 0;
        int val = 0;
        int set = 0;
        int c = 0;
        dst = ld32(ini + INITBL.value);
        dsize = ld32(ini + INITBL.arg);
        for (i = 0; i < dsize; i++) {
            val = 0;
            set = 1 == 0 ? 1 : 0;
            while (lds8(src) == ' ') {
                src++;
            }
            while (true) {
                c = lds8(src);
                if (c == 0 || c == ' ') {
                    break;
                } else if (c >= '0' && c <= '9') {
                    val = val << 4 & 0xff;
                    val = val + (c - '0') & 0xff;
                    set = 1 == 1 ? 1 : 0;
                } else {
                    c = (byte) (c | 0x20);
                    if (c >= 'a' && c <= 'f') {
                        val = val << 4 & 0xff;
                        val = val + (c - 'a' + 10) & 0xff;
                        set = 1 == 1 ? 1 : 0;
                    }
                }
                src++;
            }
            if (set == (1 == 0 ? 1 : 0)) {
                break;
            }
            st8(dst + i, val);
        }
    }

    public static void iniwrsetargh8(int work, int size, int ini) {
        final int fp = enter(16);
        final int tmp = fp + 0;
        int ptr = 0;
        int arg = 0;
        int i = 0;
        ptr = ld32(ini + INITBL.value);
        arg = ld32(ini + INITBL.arg);
        if (arg != 0) {
            Libc.snprintf(tmp, 16, s_2, va(ldu8(ptr)));
            Milstr.milutf8_ncpy(work, tmp, size);
        }
        for (i = 1; Integer.compareUnsigned(i, arg) < 0; i++) {
            Libc.snprintf(tmp, 16, s_2, va(ldu8(ptr + i)));
            Milstr.milutf8_ncat(work, tmp, size);
        }
        leave(fp + 16);
    }

    /**
     * ----- user
     */
    public static void inirdbyte3(int src, int ini) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 3) < 0; i++) {
            if (lds8(src + i) == 0) {
                break;
            }
            if ((lds8(src + i) - '0' & 0xff) < 9 || (lds8(src + i) - 'A' & 0xdf) < 26) {
                st8(ld32(ini + INITBL.value) + i, lds8(src + i) & 0xff);
            }
        }
    }

    public static void inirdkb(int src, int ini) {
        if (Milstr.milstr_extendcmp(src, s_3) == 0 || Milstr.milutf8_cmp(src, s_4) == 0 || Milstr.milutf8_cmp(src, s_5) == 0 || Milstr.milutf8_cmp(src, s_6) == 0 || Milstr.milutf8_cmp(src, s_7) == 0 || Milstr.milutf8_cmp(src, s_8) == 0) {
            st8(ld32(ini + INITBL.value), Kbdmng_h.KEY_KEY106);
        } else if (Milstr.milstr_extendcmp(src, s_9) == 0 || Milstr.milutf8_cmp(src, s_10) == 0 || Milstr.milutf8_cmp(src, s_11) == 0 || Milstr.milutf8_cmp(src, s_12) == 0 || Milstr.milutf8_cmp(src, s_13) == 0) {
            st8(ld32(ini + INITBL.value), Kbdmng_h.KEY_KEY101);
        }
    }

    public static void inirdsnddrv(int src, int ini) {
        st8(ld32(ini + INITBL.value), Soundmng.snddrv_drv2num(src));
    }

    public static void inirdinterp(int src, int ini) {
        if (Milstr.milutf8_cmp(src, s_14) == 0) {
            st8(ld32(ini + INITBL.value), Np2_h.INTERP_NEAREST);
        } else if (Milstr.milutf8_cmp(src, s_15) == 0) {
            st8(ld32(ini + INITBL.value), Np2_h.INTERP_TILES);
        } else if (Milstr.milutf8_cmp(src, s_16) == 0) {
            st8(ld32(ini + INITBL.value), Np2_h.INTERP_HYPER);
        } else {
            st8(ld32(ini + INITBL.value), Np2_h.INTERP_BILINEAR);
        }
    }

    public static int inireadcb(int arg, int para, int key, int data) {
        final int fp = enter(512);
        final int work = fp + 0;
        int p = 0;
        int rv = 0;
        if (arg == 0) {
            leave(fp + 512);
            return Common_h.FAILURE;
        }
        if (Milstr.milutf8_cmp(para, ld32(arg + _INIARG.title)) != 0) {
            leave(fp + 512);
            return Common_h.SUCCESS;
        }
        p = ld32(arg + _INIARG.tbl);
        while (p < ld32(arg + _INIARG.tblterm)) {
            if (Milstr.milutf8_cmp(key, p + INITBL.item) == 0) {
                rv = 1 == 1 ? 1 : 0;
                switch (ldu16(p + INITBL.itemtype) & Ini_h.INITYPE_MASK) {
                case Ini_h.INITYPE_STR:
                    Milstr.milutf8_ncpy(ld32(p + INITBL.value), data, ld32(p + INITBL.arg));
                    break;
                case Ini_h.INITYPE_BOOL:
                    st8(ld32(p + INITBL.value), Milstr.milutf8_cmp(data, Strres.str_true) == 0 ? 1 : 0);
                    break;
                case Ini_h.INITYPE_BITMAP:
                    inisetbmp(ld32(p + INITBL.value), ld32(p + INITBL.arg), Milstr.milutf8_cmp(data, Strres.str_true) == 0 ? 1 : 0);
                    break;
                case Ini_h.INITYPE_ARGU32:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdargu32(work, p);
                    break;
                case Ini_h.INITYPE_ARGS16:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdargs16(work, p);
                    break;
                case Ini_h.INITYPE_ARGH8:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdargh8(work, p);
                    break;
                case Ini_h.INITYPE_SINT8:
                case Ini_h.INITYPE_UINT8:
                    st8(ld32(p + INITBL.value), Milstr.milstr_solveINT(data) & 0xff);
                    break;
                case Ini_h.INITYPE_SINT16:
                case Ini_h.INITYPE_UINT16:
                    st16(ld32(p + INITBL.value), Milstr.milstr_solveINT(data) & 0xffff);
                    break;
                case Ini_h.INITYPE_SINT32:
                case Ini_h.INITYPE_UINT32:
                    st32(ld32(p + INITBL.value), Milstr.milstr_solveINT(data));
                    break;
                case Ini_h.INITYPE_HEX8:
                    st8(ld32(p + INITBL.value), Milstr.milstr_solveHEX(data) & 0xff);
                    break;
                case Ini_h.INITYPE_HEX16:
                    st16(ld32(p + INITBL.value), Milstr.milstr_solveHEX(data) & 0xffff);
                    break;
                case Ini_h.INITYPE_HEX32:
                    st32(ld32(p + INITBL.value), Milstr.milstr_solveHEX(data));
                    break;
                case Ini_h.INITYPE_BYTE3:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdbyte3(work, p);
                    break;
                case Ini_h.INITYPE_KB:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdkb(work, p);
                    break;
                case Ini_h.INITYPE_SNDDRV:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdsnddrv(work, p);
                    break;
                case Ini_h.INITYPE_INTERP:
                    Milstr.milutf8_ncpy(work, data, 512);
                    inirdinterp(work, p);
                    break;
                default:
                    rv = 1 == 0 ? 1 : 0;
                    break;
                }
                if (rv != 0) {
                    update_iniread_flag(p);
                }
            }
            p += INITBL.SIZEOF;
        }
        leave(fp + 512);
        return Common_h.SUCCESS;
    }

    public static void ini_read(int path, int title, int tbl, int count) {
        final int fp = enter(16);
        final int iniarg = fp + 0;
        if (path == 0) {
            leave(fp + 16);
            return;
        }
        st32(iniarg + _INIARG.title, title);
        st32(iniarg + _INIARG.tbl, tbl);
        st32(iniarg + _INIARG.tblterm, tbl + count * INITBL.SIZEOF);
        Profile.profile_enum(path, iniarg, fp_inireadcb);
        leave(fp + 16);
    }

    public static void iniwrsetstr(int work, int size, int ptr) {
        int i = 0;
        int c = 0;
        L1: {
            if (lds8(ptr) == ' ') {
                break L1;
            }
            i = Libc.strlen(ptr);
            if (i != 0 && lds8(ptr + (i - 1)) == ' ') {
                break L1;
            }
            while (i != 0) {
                i--;
                if (lds8(ptr + i) == '"') {
                    break L1;
                }
            }
            Milstr.milutf8_ncpy(work, ptr, size);
            return;
        }
        if (size > 3) {
            size -= 3;
            st8(work++, '"');
            while (size > 0) {
                size--;
                c = lds8(ptr++);
                if (c == '"') {
                    if (size > 0) {
                        size--;
                        st8(work, c);
                        st8(work + 1, c);
                        work += 2;
                    }
                } else {
                    st8(work++, c);
                }
            }
            st8(work, '"');
            st8(work + 1, 0);
        }
    }

    public static void iniwrsetarg8(int work, int size, int ptr, int arg) {
        final int fp = enter(16);
        int i = 0;
        final int tmp = fp + 0;
        if (arg > 0) {
            Libc.snprintf(tmp, 8, s_17, va(ldu8(ptr)));
            Milstr.milutf8_ncpy(work, tmp, size);
        }
        for (i = 1; i < arg; i++) {
            Libc.snprintf(tmp, 8, s_17, va(ldu8(ptr + i)));
            Milstr.milutf8_ncat(work, tmp, size);
        }
        leave(fp + 16);
    }

    public static int iniwrinterp(int interp) {
        if (interp == Np2_h.INTERP_NEAREST) {
            return s_14;
        } else if (interp == Np2_h.INTERP_TILES) {
            return s_15;
        } else if (interp == Np2_h.INTERP_HYPER) {
            return s_16;
        } else {
            return s_18;
        }
    }

    public static void ini_write(int path, int title, int tbl, int count) {
        final int fp = enter(512);
        final int work = fp + 0;
        int p = 0;
        int pterm = 0;
        int fh = 0;
        int set = 0;
        fh = Dosio.file_create(path);
        if (fh == 0) {
            leave(fp + 512);
            return;
        }
        Milstr.milutf8_ncpy(work, s_19, 512);
        Milstr.milutf8_ncat(work, title, 512);
        Milstr.milutf8_ncat(work, s_20, 512);
        Dosio.file_write(fh, work, Libc.strlen(work));
        p = tbl;
        pterm = tbl + count * INITBL.SIZEOF;
        while (p < pterm) {
            if ((ldu16(p + INITBL.itemtype) & Ini_h.INIFLAG_RO) == 0 || read_iniread_flag(p) != 0) {
                st8(work, 0);
                set = Common_h.SUCCESS;
                switch (ldu16(p + INITBL.itemtype) & Ini_h.INITYPE_MASK) {
                case Ini_h.INITYPE_STR:
                    iniwrsetstr(work, 512, ld32(p + INITBL.value));
                    break;
                case Ini_h.INITYPE_BOOL:
                    Milstr.milutf8_ncpy(work, ldu8(ld32(p + INITBL.value)) != 0 ? Strres.str_true : Strres.str_false, 512);
                    break;
                case Ini_h.INITYPE_BITMAP:
                    Milstr.milutf8_ncpy(work, inigetbmp(ld32(p + INITBL.value), ld32(p + INITBL.arg)) != 0 ? Strres.str_true : Strres.str_false, 512);
                    break;
                case Ini_h.INITYPE_ARGU32:
                    iniwrsetargu32(work, 512, p);
                    break;
                case Ini_h.INITYPE_ARGH8:
                    iniwrsetargh8(work, 512, p);
                    break;
                case Ini_h.INITYPE_SINT8:
                    Libc.snprintf(work, 512, Strres.str_d, va(lds8(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_SINT16:
                    Libc.snprintf(work, 512, Strres.str_d, va(lds16(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_SINT32:
                    Libc.snprintf(work, 512, Strres.str_d, va(ld32(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_SINT64:
                    Libc.snprintf(work, 512, Strres.str_d, va(ld64(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_UINT8:
                    Libc.snprintf(work, 512, Strres.str_u, va(ldu8(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_UINT16:
                    Libc.snprintf(work, 512, Strres.str_u, va(ldu16(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_UINT32:
                    Libc.snprintf(work, 512, Strres.str_u, va(ld32(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_UINT64:
                    Libc.snprintf(work, 512, Strres.str_u, va(ld64(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_HEX8:
                    Libc.snprintf(work, 512, Strres.str_x, va(ldu8(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_HEX16:
                    Libc.snprintf(work, 512, Strres.str_x, va(ldu16(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_HEX32:
                    Libc.snprintf(work, 512, Strres.str_x, va(ld32(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_HEX64:
                    Libc.snprintf(work, 512, Strres.str_x, va(ld64(ld32(p + INITBL.value))));
                    break;
                case Ini_h.INITYPE_KB:
                    if (ldu8(ld32(p + INITBL.value)) == Kbdmng_h.KEY_KEY101) {
                        Milstr.milutf8_ncpy(work, s_13, 512);
                    } else {
                        Milstr.milutf8_ncpy(work, s_5, 512);
                    }
                    break;
                case Ini_h.INITYPE_SNDDRV:
                    Libc.snprintf(work, 512, s_21, va(Soundmng.snddrv_num2drv(ldu8(ld32(p + INITBL.value)))));
                    break;
                case Ini_h.INITYPE_INTERP:
                    Libc.snprintf(work, 512, s_21, va(iniwrinterp(ldu8(ld32(p + INITBL.value)))));
                    break;
                default:
                    set = Common_h.FAILURE;
                    break;
                }
                if (set == Common_h.SUCCESS) {
                    Dosio.file_write(fh, p + INITBL.item, Libc.strlen(p + INITBL.item));
                    Dosio.file_write(fh, s_22, 3);
                    Dosio.file_write(fh, work, Libc.strlen(work));
                    Dosio.file_write(fh, s_23, 1);
                }
            }
            p += INITBL.SIZEOF;
        }
        Dosio.file_close(fh);
        leave(fp + 512);
    }

    public static int calc_index(int p) {
        int offset = 0;
        int idx = 0;
        if (p != 0) {
            offset = p - iniitem;
            if (Integer.remainderUnsigned(offset, INITBL.SIZEOF) == 0) {
                idx = Integer.divideUnsigned(offset, INITBL.SIZEOF);
                if (Integer.compareUnsigned(idx, 233 * INITBL.SIZEOF / INITBL.SIZEOF) < 0) {
                    return idx;
                }
            }
        }
        return -1;
    }

    public static void update_iniread_flag(int p) {
        int idx = 0;
        idx = calc_index(p);
        if (idx >= 0) {
            st8(iniread_flag + idx, 1 == 1 ? 1 : 0);
        }
    }

    public static int read_iniread_flag(int p) {
        int idx = 0;
        idx = calc_index(p);
        if (idx >= 0) {
            return ldu8(iniread_flag + idx);
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void initload() {
        final int fp = enter(4096);
        final int path = fp + 0;
        Milstr.milutf8_ncpy(path, Dosio.file_getcd(inifile), 4096);
        Libc.fprintf(Libc.stderr, s_24, va(inifile, path));
        // TRACEOUT(OEMTEXT("Loading %s from %s", inifile, path));
        ini_read(path, ini_title, iniitem, 233 * INITBL.SIZEOF / INITBL.SIZEOF);
        leave(fp + 4096);
    }

    public static void initsave() {
        final int fp = enter(4096);
        final int path = fp + 0;
        Milstr.milutf8_ncpy(path, Dosio.file_getcd(inifile), 4096);
        Libc.fprintf(Libc.stderr, s_25, va(inifile, path));
        ini_write(path, ini_title, iniitem, 233 * INITBL.SIZEOF / INITBL.SIZEOF);
        leave(fp + 4096);
    }

    public static void initgetfile(int lpPath, int cchPath) {
        int lpIni = inifile;
        if (lpIni != 0) {
            Milstr.milutf8_ncpy(lpPath, lpIni, cchPath);
        } else {
            Milstr.milutf8_ncpy(lpPath, Np2.modulefile, cchPath);
            Dosio.file_cutext(lpPath);
            Dosio.file_catname(lpPath, s_szExt, cchPath);
        }
    }
}
