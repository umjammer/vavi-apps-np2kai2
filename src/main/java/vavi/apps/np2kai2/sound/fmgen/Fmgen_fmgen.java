// ported from np2kai: sound/fmgen/fmgen_fmgen.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.Channel4Data;
import vavi.apps.np2kai2.struct.Chip;
import vavi.apps.np2kai2.struct.ChipData;
import vavi.apps.np2kai2.struct.Operator;
import vavi.apps.np2kai2.struct.OperatorData;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_fmgen.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_fmgen {

    private Fmgen_fmgen() {}

    public static final int FM_Operator_notetable = alloc(128, 4);
    public static final int FM_Operator_dttable = alloc(256, 4);
    public static final int FM_Operator_decaytable1 = alloc(512, 4);
    public static final int FM_Operator_decaytable2 = alloc(64, 4);
    public static final int FM_Operator_attacktable = alloc(512, 4);
    public static final int FM_Operator_ssgenvtable = alloc(384, 4);
    /**
     * fixed equasion-based tables
     */
    public static final int pmtable = alloc(16384, 4);
    public static final int amtable = alloc(8192, 4);
    public static int tablemade = 0;
    /**
     * Operator
     */
    public static int FM_Operator_tablehasmade = 0;
    public static final int FM_Operator_sinetable = alloc(4096, 4);
    public static final int FM_Operator_cltable = alloc(32768, 4);
    /**
     * 4-op Channel
     */
    public static final int FM_Channel4_fbtable = alloc(8, 4);
    public static final int FM_Channel4_kftable = alloc(256, 4);
    public static int FM_Channel4_tablehasmade = 0;
    public static final int MakeLFOTable_pms = alloc(128, 8);
    public static final int MakeLFOTable_amt = alloc(8, 4);
    public static final int MakeTable_dt2lv = alloc(16, 4);
    public static final int SetKCKF_kctable = alloc(64, 4);
    public static final int SetAlgorithm_table1 = alloc(48, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(FM_Operator_notetable,
                0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 3, 3, 3, 3, 3, 3,
                4, 4, 4, 4, 4, 4, 4, 5, 6, 7, 7, 7, 7, 7, 7, 7,
                8, 8, 8, 8, 8, 8, 8, 9, 10, 11, 11, 11, 11, 11, 11, 11,
                12, 12, 12, 12, 12, 12, 12, 13, 14, 15, 15, 15, 15, 15, 15, 15,
                16, 16, 16, 16, 16, 16, 16, 17, 18, 19, 19, 19, 19, 19, 19, 19,
                20, 20, 20, 20, 20, 20, 20, 21, 22, 23, 23, 23, 23, 23, 23, 23,
                24, 24, 24, 24, 24, 24, 24, 25, 26, 27, 27, 27, 27, 27, 27, 27,
                28, 28, 28, 28, 28, 28, 28, 29, 30, 31, 31, 31, 31, 31, 31, 31);
        init8(FM_Operator_dttable,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 2, 2, 2, 2, 2, 2, 2, 2, 4, 4, 4, 4,
                4, 6, 6, 6, 8, 8, 8, 10, 10, 12, 12, 14, 16, 16, 16, 16,
                2, 2, 2, 2, 4, 4, 4, 4, 4, 6, 6, 6, 8, 8, 8, 10,
                10, 12, 12, 14, 16, 16, 18, 20, 22, 24, 26, 28, 32, 32, 32, 32,
                4, 4, 4, 4, 4, 6, 6, 6, 8, 8, 8, 10, 10, 12, 12, 14,
                16, 16, 18, 20, 22, 24, 26, 28, 32, 34, 38, 40, 44, 44, 44, 44,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, -2, -2, -2, -2, -2, -2, -2, -2, -4, -4, -4, -4,
                -4, -6, -6, -6, -8, -8, -8, -10, -10, -12, -12, -14, -16, -16, -16, -16,
                -2, -2, -2, -2, -4, -4, -4, -4, -4, -6, -6, -6, -8, -8, -8, -10,
                -10, -12, -12, -14, -16, -16, -18, -20, -22, -24, -26, -28, -32, -32, -32, -32,
                -4, -4, -4, -4, -4, -6, -6, -6, -8, -8, -8, -10, -10, -12, -12, -14,
                -16, -16, -18, -20, -22, -24, -26, -28, -32, -34, -38, -40, -44, -44, -44, -44);
        init8(FM_Operator_decaytable1 + 16, 1, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 24, 1, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 32, 1, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 40, 1, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 48, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 56, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 64, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 72, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 80, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 88, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 96, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 104, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 112, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 120, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 128, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 136, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 144, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 152, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 160, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 168, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 176, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 184, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 192, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 200, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 208, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 216, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 224, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 232, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 240, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 248, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 256, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 264, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 272, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 280, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 288, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 296, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 304, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 312, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 320, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 328, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 336, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 344, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 352, 1, 0, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 360, 1, 1, 1, 0, 1, 0, 1);
        init8(FM_Operator_decaytable1 + 368, 1, 1, 1, 0, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 376, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 384, 1, 1, 1, 1, 1, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 392, 2, 1, 1, 1, 2, 1, 1, 1);
        init8(FM_Operator_decaytable1 + 400, 2, 1, 2, 1, 2, 1, 2, 1);
        init8(FM_Operator_decaytable1 + 408, 2, 2, 2, 1, 2, 2, 2, 1);
        init8(FM_Operator_decaytable1 + 416, 2, 2, 2, 2, 2, 2, 2, 2);
        init8(FM_Operator_decaytable1 + 424, 4, 2, 2, 2, 4, 2, 2, 2);
        init8(FM_Operator_decaytable1 + 432, 4, 2, 4, 2, 4, 2, 4, 2);
        init8(FM_Operator_decaytable1 + 440, 4, 4, 4, 2, 4, 4, 4, 2);
        init8(FM_Operator_decaytable1 + 448, 4, 4, 4, 4, 4, 4, 4, 4);
        init8(FM_Operator_decaytable1 + 456, 8, 4, 4, 4, 8, 4, 4, 4);
        init8(FM_Operator_decaytable1 + 464, 8, 4, 8, 4, 8, 4, 8, 4);
        init8(FM_Operator_decaytable1 + 472, 8, 8, 8, 4, 8, 8, 8, 4);
        init8(FM_Operator_decaytable1 + 480, 16, 16, 16, 16, 16, 16, 16, 16);
        init8(FM_Operator_decaytable1 + 488, 16, 16, 16, 16, 16, 16, 16, 16);
        init8(FM_Operator_decaytable1 + 496, 16, 16, 16, 16, 16, 16, 16, 16);
        init8(FM_Operator_decaytable1 + 504, 16, 16, 16, 16, 16, 16, 16, 16);
        init32(FM_Operator_decaytable2, 1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2047, 2047, 2047, 2047, 2047);
        init8(FM_Operator_attacktable, -1, -1, -1, -1, -1, -1, -1, -1);
        init8(FM_Operator_attacktable + 8, -1, -1, -1, -1, -1, -1, -1, -1);
        init8(FM_Operator_attacktable + 16, 4, 4, 4, 4, 4, 4, 4, 4);
        init8(FM_Operator_attacktable + 24, 4, 4, 4, 4, 4, 4, 4, 4);
        init8(FM_Operator_attacktable + 32, 4, 4, 4, 4, 4, 4, 4, 4);
        init8(FM_Operator_attacktable + 40, 4, 4, 4, 4, 4, 4, 4, 4);
        init8(FM_Operator_attacktable + 48, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 56, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 64, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 72, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 80, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 88, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 96, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 104, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 112, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 120, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 128, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 136, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 144, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 152, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 160, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 168, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 176, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 184, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 192, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 200, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 208, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 216, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 224, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 232, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 240, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 248, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 256, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 264, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 272, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 280, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 288, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 296, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 304, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 312, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 320, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 328, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 336, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 344, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 352, 4, -1, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 360, 4, 4, 4, -1, 4, -1, 4, -1);
        init8(FM_Operator_attacktable + 368, 4, 4, 4, -1, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 376, 4, 4, 4, 4, 4, 4, 4, -1);
        init8(FM_Operator_attacktable + 384, 4, 4, 4, 4, 4, 4, 4, 4);
        init8(FM_Operator_attacktable + 392, 3, 4, 4, 4, 3, 4, 4, 4);
        init8(FM_Operator_attacktable + 400, 3, 4, 3, 4, 3, 4, 3, 4);
        init8(FM_Operator_attacktable + 408, 3, 3, 3, 4, 3, 3, 3, 4);
        init8(FM_Operator_attacktable + 416, 3, 3, 3, 3, 3, 3, 3, 3);
        init8(FM_Operator_attacktable + 424, 2, 3, 3, 3, 2, 3, 3, 3);
        init8(FM_Operator_attacktable + 432, 2, 3, 2, 3, 2, 3, 2, 3);
        init8(FM_Operator_attacktable + 440, 2, 2, 2, 3, 2, 2, 2, 3);
        init8(FM_Operator_attacktable + 448, 2, 2, 2, 2, 2, 2, 2, 2);
        init8(FM_Operator_attacktable + 456, 1, 2, 2, 2, 1, 2, 2, 2);
        init8(FM_Operator_attacktable + 464, 1, 2, 1, 2, 1, 2, 1, 2);
        init8(FM_Operator_attacktable + 472, 1, 1, 1, 2, 1, 1, 1, 2);
        init32(FM_Operator_ssgenvtable, 1, 1);
        init32(FM_Operator_ssgenvtable + 8, 1, 1);
        init32(FM_Operator_ssgenvtable + 16, 1, 1);
        init32(FM_Operator_ssgenvtable + 24, 0, 1);
        init32(FM_Operator_ssgenvtable + 24 + 8, 1, 1);
        init32(FM_Operator_ssgenvtable + 24 + 16, 1, 1);
        init32(FM_Operator_ssgenvtable + 48, 0, 1);
        init32(FM_Operator_ssgenvtable + 48 + 8, 2);
        init32(FM_Operator_ssgenvtable + 48 + 16, 2);
        init32(FM_Operator_ssgenvtable + 48 + 24, 0, 1);
        init32(FM_Operator_ssgenvtable + 48 + 24 + 8, 2);
        init32(FM_Operator_ssgenvtable + 48 + 24 + 16, 2);
        init32(FM_Operator_ssgenvtable + 96, 1, -1);
        init32(FM_Operator_ssgenvtable + 96 + 8, 0, 1);
        init32(FM_Operator_ssgenvtable + 96 + 16, 1, -1);
        init32(FM_Operator_ssgenvtable + 96 + 24, 0, 1);
        init32(FM_Operator_ssgenvtable + 96 + 24 + 8, 1, -1);
        init32(FM_Operator_ssgenvtable + 96 + 24 + 16, 0, 1);
        init32(FM_Operator_ssgenvtable + 144, 1, -1);
        init32(FM_Operator_ssgenvtable + 144 + 24, 0, 1);
        init32(FM_Operator_ssgenvtable + 192, 2, -1);
        init32(FM_Operator_ssgenvtable + 192 + 8, 2, -1);
        init32(FM_Operator_ssgenvtable + 192 + 16, 2, -1);
        init32(FM_Operator_ssgenvtable + 192 + 24, 1, -1);
        init32(FM_Operator_ssgenvtable + 192 + 24 + 8, 2, -1);
        init32(FM_Operator_ssgenvtable + 192 + 24 + 16, 2, -1);
        init32(FM_Operator_ssgenvtable + 240, 1, -1);
        init32(FM_Operator_ssgenvtable + 240 + 24, 1, -1);
        init32(FM_Operator_ssgenvtable + 288, 0, 1);
        init32(FM_Operator_ssgenvtable + 288 + 8, 1, -1);
        init32(FM_Operator_ssgenvtable + 288 + 16, 0, 1);
        init32(FM_Operator_ssgenvtable + 288 + 24, 1, -1);
        init32(FM_Operator_ssgenvtable + 288 + 24 + 8, 0, 1);
        init32(FM_Operator_ssgenvtable + 288 + 24 + 16, 1, -1);
        init32(FM_Operator_ssgenvtable + 336, 0, 1);
        init32(FM_Operator_ssgenvtable + 336 + 8, 2);
        init32(FM_Operator_ssgenvtable + 336 + 16, 2);
        init32(FM_Operator_ssgenvtable + 336 + 24, 1, -1);
        init32(FM_Operator_ssgenvtable + 336 + 24 + 8, 2);
        init32(FM_Operator_ssgenvtable + 336 + 24 + 16, 2);
        init8(FM_Channel4_fbtable, 31, 7, 6, 5, 4, 3, 2, 1);
        initf64(MakeLFOTable_pms, (double) 0, (double) 1 / 360.0, (double) 2 / 360.0, (double) 3 / 360.0, (double) 4 / 360.0, (double) 6 / 360.0, (double) 12 / 360.0, (double) 24 / 360.0);
        initf64(MakeLFOTable_pms + 64, (double) 0, (double) 1 / 480.0, (double) 2 / 480.0, (double) 4 / 480.0, (double) 10 / 480.0, (double) 20 / 480.0, (double) 80 / 480.0, (double) 140 / 480.0);
        init8(MakeLFOTable_amt, 31, 6, 4, 3);
        init8(MakeLFOTable_amt + 4, 31, 2, 1);
        initf32(MakeTable_dt2lv, 1.0f, 1.414f, 1.581f, 1.732f);
        init32(SetKCKF_kctable, 5197, 5506, 5833, 6180, 6180, 6547, 6937, 7349, 7349, 7786, 8249, 8740, 8740, 9259, 9810, 10394);
        init8(SetAlgorithm_table1, 0, 1, 1, 2, 2, 3);
        init8(SetAlgorithm_table1 + 6, 1, 0, 0, 1, 1, 2);
        init8(SetAlgorithm_table1 + 12, 1, 1, 1, 0, 0, 2);
        init8(SetAlgorithm_table1 + 18, 0, 1, 2, 1, 1, 2);
        init8(SetAlgorithm_table1 + 24, 0, 1, 2, 2, 2, 1);
        init8(SetAlgorithm_table1 + 30, 0, 1, 0, 1, 0, 1);
        init8(SetAlgorithm_table1 + 36, 0, 1, 2, 1, 2, 1);
        init8(SetAlgorithm_table1 + 42, 1, 0, 1, 0, 1);
    }

    /**
     * テーブル作成
     */
    public static void FM_MakeLFOTable() {
        if (tablemade != 0) {
            return;
        }
        tablemade = 1;
        int i = 0;
        // 3		 6,      12      30       60       240      420		/ 720
        // 1.000963
        // lfofref[level * max * wave];
        // pre = lfofref[level][pms * wave >> 8];
        for (int type = 0; type < 2; type++) {
            for (i = 0; i < 8; i++) {
                double pmb = ldf64(MakeLFOTable_pms + type * 64 + i * 8);
                for (int j = 0; j < 1 << 8; j++) {
                    double v = Libc.pow(2.0, pmb * (double) (2 * j - (1 << 8) + 1) / (double) ((1 << 8) - 1));
                    double w = 0.6 * pmb * Libc.sin((double) (2 * j) * 3.14159265358979323846 / (double) (1 << 8)) + (double) 1;
                    // pmtable[type][i][j] = int(0x10000 * (v - 1));
                    // if (type == 0)
                    st32(pmtable + type * 8192 + i * 1024 + j * 4, (int) ((double) 0x10000 * (w - (double) 1)));
                }
            }
            for (i = 0; i < 4; i++) {
                for (int j = 0; j < 1 << 8; j++) {
                    st32(amtable + type * 4096 + i * 1024 + j * 4, (j * 4 >> ldu8(MakeLFOTable_amt + type * 4 + i)) * 2 << 2);
                }
            }
        }
    }

    /**
     * チップ内で共通な部分
     */
    public static void FM_Chip_Chip(int this_) {
        st32(this_ + Chip.ratio_, 0);
        st32(this_ + Chip.aml_, 0);
        st32(this_ + Chip.pml_, 0);
        st32(this_ + Chip.pmv_, 0);
        st32(this_ + Chip.optype_, Fmgen_fmgen_h.typeN);
    }

    public static int FM_Chip_Chip_new(int this_) {
        FM_Chip_Chip(this_);
        return this_;
    }

    /**
     * クロック・サンプリングレート比に依存するテーブルを作成
     */
    public static void FM_Chip_SetRatio(int this_, int ratio) {
        if (ld32(this_ + Chip.ratio_) != ratio) {
            st32(this_ + Chip.ratio_, ratio);
            FM_Chip_MakeTable(this_);
        }
    }

    public static void FM_Chip_MakeTable(int this_) {
        int h = 0;
        int l = 0;
        // PG Part
        for (h = 0; h < 4; h++) {
            double rr = (double) ldf32(MakeTable_dt2lv + h * 4) * (double) (ld32(this_ + Chip.ratio_) & 0xffffffffL) / (double) (1 << 2 + 7 - 9);
            for (l = 0; l < 16; l++) {
                int mul = l != 0 ? l * 2 : 1;
                st32(this_ + Chip.multable_ + h * 64 + l * 4, (int) (long) ((double) mul * rr));
            }
        }
    }

    public static void FM_Chip_DataSave(int this_, int data) {
        st32(data + ChipData.ratio_, ld32(this_ + Chip.ratio_));
        st32(data + ChipData.aml_, ld32(this_ + Chip.aml_));
        st32(data + ChipData.pml_, ld32(this_ + Chip.pml_));
        st32(data + ChipData.pmv_, ld32(this_ + Chip.pmv_));
        Libc.memcpy(data + ChipData.multable_, this_ + Chip.multable_, 4 * 4 * 16);
    }

    public static void FM_Chip_DataLoad(int this_, int data) {
        st32(this_ + Chip.ratio_, ld32(data + ChipData.ratio_));
        st32(this_ + Chip.aml_, ld32(data + ChipData.aml_));
        st32(this_ + Chip.pml_, ld32(data + ChipData.pml_));
        st32(this_ + Chip.pmv_, ld32(data + ChipData.pmv_));
        Libc.memcpy(this_ + Chip.multable_, data + ChipData.multable_, 4 * 4 * 16);
    }

    /**
     * 構築
     */
    public static void FM_Operator_Operator(int this_) {
        st32(this_ + Operator.chip_, 0);
        if (FM_Operator_tablehasmade == 0) {
            FM_Operator_MakeTable();
        }
        // EG Part
        st32(this_ + Operator.ar_, ld32(st32a(this_ + Operator.dr_, ld32(st32a(this_ + Operator.sr_, ld32(st32a(this_ + Operator.rr_, ld32(st32a(this_ + Operator.key_scale_rate_, 0)))))))));
        st32(this_ + Operator.ams_, amtable);
        st8(this_ + Operator.mute_, 0);
        st8(this_ + Operator.keyon_, 0);
        st32(this_ + Operator.tl_out_, 0);
        st32(this_ + Operator.ssg_type_, 0);
        // PG Part
        st32(this_ + Operator.multiple_, 0);
        st32(this_ + Operator.detune_, 0);
        st32(this_ + Operator.detune2_, 0);
        // LFO
        st32(this_ + Operator.ms_, 0);
    }

    public static int FM_Operator_Operator_new(int this_) {
        FM_Operator_Operator(this_);
        return this_;
    }

    /**
     * 初期化
     */
    public static void FM_Operator_Reset(int this_) {
        // EG part
        st32(this_ + Operator.tl_, ld32(st32a(this_ + Operator.tl_latch_, 127)));
        FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.off);
        st32(this_ + Operator.eg_count_, 0);
        st32(this_ + Operator.eg_curve_count_, 0);
        st32(this_ + Operator.ssg_phase_, 0);
        // PG part
        st32(this_ + Operator.pg_count_, 0);
        // OP part
        st32(this_ + Operator.out_, ld32(st32a(this_ + Operator.out2_, 0)));
        st8(this_ + Operator.param_changed_, 1);
    }

    public static void FM_Operator_MakeTable() {
        // 対数テーブルの作成
        int p = FM_Operator_cltable;
        int i = 0;
        for (i = 0; i < 256; i++) {
            int v = (int) Libc.floor(Libc.pow(2.0, 13.0 - (double) i / 256.0));
            v = v + 2 & ~3;
            st32((p += 4) - 4, v);
            st32((p += 4) - 4, -v);
        }
        while (p < FM_Operator_cltable + 32768) {
            // *p++ = p[-512] / 2;
            st32(p, ld32(p - 2048) / 2);
            p += 4;
        }
        // for (i=0; i<13*256; i++)
        // printf("%4d, %d, %d\n", i, cltable[i*2], cltable[i*2+1]);
        // サインテーブルの作成
        double log2 = Libc.log(2.0);
        for (i = 0; i < (1 << 10) / 2; i++) {
            double r = (double) (i * 2 + 1) * 3.14159265358979323846 / (double) (1 << 10);
            double q = (double) (-256) * Libc.log(Libc.sin(r)) / log2;
            int s = (int) Libc.floor(q + 0.5) + 1;
            // printf("%d, %d\n", s, cltable[s * 2] / 8);
            st32(FM_Operator_sinetable + i * 4, s * 2);
            st32(FM_Operator_sinetable + ((1 << 10) / 2 + i) * 4, s * 2 + 1);
        }
        FM_MakeLFOTable();
        FM_Operator_tablehasmade = 1;
    }

    public static void FM_Operator_SetDPBN(int this_, int dp, int bn) {
        st32(this_ + Operator.dp_, dp);
        st32(this_ + Operator.bn_, bn);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * 準備
     */
    public static void FM_Operator_Prepare(int this_) {
        if (ldu8(this_ + Operator.param_changed_) != 0) {
            st8(this_ + Operator.param_changed_, 0);
            // PG Part
            st32(this_ + Operator.pg_diff_, (ld32(this_ + Operator.dp_) + lds8(FM_Operator_dttable + (ld32(this_ + Operator.detune_) + ld32(this_ + Operator.bn_)))) * Fmgen_fmgen_h.FM_Chip_GetMulValue(ld32(this_ + Operator.chip_), ld32(this_ + Operator.detune2_), ld32(this_ + Operator.multiple_)));
            st32(this_ + Operator.pg_diff_lfo_, ld32(this_ + Operator.pg_diff_) >>> 11);
            // EG Part
            st32(this_ + Operator.key_scale_rate_, ld32(this_ + Operator.bn_) >>> 3 - ld32(this_ + Operator.ks_));
            st32(this_ + Operator.tl_out_, ldu8(this_ + Operator.mute_) != 0 ? 0x3ff : ld32(this_ + Operator.tl_) * 8);
            switch (ld32(this_ + Operator.eg_phase_)) {
            case Fmgen_fmgen_h.attack:
                FM_Operator_SetEGRate(this_, ld32(this_ + Operator.ar_) != 0 ? Fmgen_misc_h.Min(63, ld32(this_ + Operator.ar_) + ld32(this_ + Operator.key_scale_rate_)) : 0);
                break;
            case Fmgen_fmgen_h.decay:
                FM_Operator_SetEGRate(this_, ld32(this_ + Operator.dr_) != 0 ? Fmgen_misc_h.Min(63, ld32(this_ + Operator.dr_) + ld32(this_ + Operator.key_scale_rate_)) : 0);
                st32(this_ + Operator.eg_level_on_next_phase_, ld32(this_ + Operator.sl_) * 8);
                break;
            case Fmgen_fmgen_h.sustain:
                FM_Operator_SetEGRate(this_, ld32(this_ + Operator.sr_) != 0 ? Fmgen_misc_h.Min(63, ld32(this_ + Operator.sr_) + ld32(this_ + Operator.key_scale_rate_)) : 0);
                break;
            case Fmgen_fmgen_h.release:
                FM_Operator_SetEGRate(this_, Fmgen_misc_h.Min(63, ld32(this_ + Operator.rr_) + ld32(this_ + Operator.key_scale_rate_)));
                break;
            }
            // SSG-EG
            if (ld32(this_ + Operator.ssg_type_) != 0 && ld32(this_ + Operator.eg_phase_) != Fmgen_fmgen_h.release) {
                int m = Integer.compareUnsigned(ld32(this_ + Operator.ar_), ld32(this_ + Operator.ssg_type_) == 8 || ld32(this_ + Operator.ssg_type_) == 12 ? 56 : 60) >= 0 ? 1 : 0;
                int table = FM_Operator_ssgenvtable + (ld32(this_ + Operator.ssg_type_) & 7) * 48 + m * 24 + ld32(this_ + Operator.ssg_phase_) * 8;
                st32(this_ + Operator.ssg_offset_, ld32(table) * 0x200);
                st32(this_ + Operator.ssg_vector_, ld32(table + 4));
            }
            // LFO
            st32(this_ + Operator.ams_, amtable + ld32(this_ + Operator.type_) * 4096 + (ldu8(this_ + Operator.amon_) != 0 ? ld32(this_ + Operator.ms_) >>> 4 & 3 : 0) * 1024);
            FM_Operator_EGUpdate(this_);
            st32(this_ + Operator.dbgopout_, 0);
        }
    }

    public static void FM_Operator_DataSave(int this_, int data) {
        st32(data + OperatorData.out_, ld32(this_ + Operator.out_));
        st32(data + OperatorData.out2_, ld32(this_ + Operator.out2_));
        st32(data + OperatorData.in2_, ld32(this_ + Operator.in2_));
        st32(data + OperatorData.dp_, ld32(this_ + Operator.dp_));
        st32(data + OperatorData.detune_, ld32(this_ + Operator.detune_));
        st32(data + OperatorData.detune2_, ld32(this_ + Operator.detune2_));
        st32(data + OperatorData.multiple_, ld32(this_ + Operator.multiple_));
        st32(data + OperatorData.pg_count_, ld32(this_ + Operator.pg_count_));
        st32(data + OperatorData.pg_diff_, ld32(this_ + Operator.pg_diff_));
        st32(data + OperatorData.pg_diff_lfo_, ld32(this_ + Operator.pg_diff_lfo_));
        st32(data + OperatorData.type_, ld32(this_ + Operator.type_));
        st32(data + OperatorData.bn_, ld32(this_ + Operator.bn_));
        st32(data + OperatorData.eg_level_, ld32(this_ + Operator.eg_level_));
        st32(data + OperatorData.eg_level_on_next_phase_, ld32(this_ + Operator.eg_level_on_next_phase_));
        st32(data + OperatorData.eg_count_, ld32(this_ + Operator.eg_count_));
        st32(data + OperatorData.eg_count_diff_, ld32(this_ + Operator.eg_count_diff_));
        st32(data + OperatorData.eg_out_, ld32(this_ + Operator.eg_out_));
        st32(data + OperatorData.tl_out_, ld32(this_ + Operator.tl_out_));
        st32(data + OperatorData.eg_rate_, ld32(this_ + Operator.eg_rate_));
        st32(data + OperatorData.eg_curve_count_, ld32(this_ + Operator.eg_curve_count_));
        st32(data + OperatorData.ssg_offset_, ld32(this_ + Operator.ssg_offset_));
        st32(data + OperatorData.ssg_vector_, ld32(this_ + Operator.ssg_vector_));
        st32(data + OperatorData.ssg_phase_, ld32(this_ + Operator.ssg_phase_));
        st32(data + OperatorData.key_scale_rate_, ld32(this_ + Operator.key_scale_rate_));
        st32(data + OperatorData.eg_phase_, ld32(this_ + Operator.eg_phase_));
        st32(data + OperatorData.ms_, ld32(this_ + Operator.ms_));
        st32(data + OperatorData.tl_, ld32(this_ + Operator.tl_));
        st32(data + OperatorData.tl_latch_, ld32(this_ + Operator.tl_latch_));
        st32(data + OperatorData.ar_, ld32(this_ + Operator.ar_));
        st32(data + OperatorData.dr_, ld32(this_ + Operator.dr_));
        st32(data + OperatorData.sr_, ld32(this_ + Operator.sr_));
        st32(data + OperatorData.sl_, ld32(this_ + Operator.sl_));
        st32(data + OperatorData.rr_, ld32(this_ + Operator.rr_));
        st32(data + OperatorData.ks_, ld32(this_ + Operator.ks_));
        st32(data + OperatorData.ssg_type_, ld32(this_ + Operator.ssg_type_));
        st8(data + OperatorData.keyon_, ldu8(this_ + Operator.keyon_));
        st8(data + OperatorData.amon_, ldu8(this_ + Operator.amon_));
        st8(data + OperatorData.param_changed_, ldu8(this_ + Operator.param_changed_));
        st8(data + OperatorData.mute_, ldu8(this_ + Operator.mute_));
    }

    public static void FM_Operator_DataLoad(int this_, int data) {
        st32(this_ + Operator.out_, ld32(data + OperatorData.out_));
        st32(this_ + Operator.out2_, ld32(data + OperatorData.out2_));
        st32(this_ + Operator.in2_, ld32(data + OperatorData.in2_));
        st32(this_ + Operator.dp_, ld32(data + OperatorData.dp_));
        st32(this_ + Operator.detune_, ld32(data + OperatorData.detune_));
        st32(this_ + Operator.detune2_, ld32(data + OperatorData.detune2_));
        st32(this_ + Operator.multiple_, ld32(data + OperatorData.multiple_));
        st32(this_ + Operator.pg_count_, ld32(data + OperatorData.pg_count_));
        st32(this_ + Operator.pg_diff_, ld32(data + OperatorData.pg_diff_));
        st32(this_ + Operator.pg_diff_lfo_, ld32(data + OperatorData.pg_diff_lfo_));
        st32(this_ + Operator.type_, ld32(data + OperatorData.type_));
        st32(this_ + Operator.bn_, ld32(data + OperatorData.bn_));
        st32(this_ + Operator.eg_level_, ld32(data + OperatorData.eg_level_));
        st32(this_ + Operator.eg_level_on_next_phase_, ld32(data + OperatorData.eg_level_on_next_phase_));
        st32(this_ + Operator.eg_count_, ld32(data + OperatorData.eg_count_));
        st32(this_ + Operator.eg_count_diff_, ld32(data + OperatorData.eg_count_diff_));
        st32(this_ + Operator.eg_out_, ld32(data + OperatorData.eg_out_));
        st32(this_ + Operator.tl_out_, ld32(data + OperatorData.tl_out_));
        st32(this_ + Operator.eg_rate_, ld32(data + OperatorData.eg_rate_));
        st32(this_ + Operator.eg_curve_count_, ld32(data + OperatorData.eg_curve_count_));
        st32(this_ + Operator.ssg_offset_, ld32(data + OperatorData.ssg_offset_));
        st32(this_ + Operator.ssg_vector_, ld32(data + OperatorData.ssg_vector_));
        st32(this_ + Operator.ssg_phase_, ld32(data + OperatorData.ssg_phase_));
        st32(this_ + Operator.key_scale_rate_, ld32(data + OperatorData.key_scale_rate_));
        st32(this_ + Operator.eg_phase_, ld32(data + OperatorData.eg_phase_));
        st32(this_ + Operator.ms_, ld32(data + OperatorData.ms_));
        st32(this_ + Operator.tl_, ld32(data + OperatorData.tl_));
        st32(this_ + Operator.tl_latch_, ld32(data + OperatorData.tl_latch_));
        st32(this_ + Operator.ar_, ld32(data + OperatorData.ar_));
        st32(this_ + Operator.dr_, ld32(data + OperatorData.dr_));
        st32(this_ + Operator.sr_, ld32(data + OperatorData.sr_));
        st32(this_ + Operator.sl_, ld32(data + OperatorData.sl_));
        st32(this_ + Operator.rr_, ld32(data + OperatorData.rr_));
        st32(this_ + Operator.ks_, ld32(data + OperatorData.ks_));
        st32(this_ + Operator.ssg_type_, ld32(data + OperatorData.ssg_type_));
        st8(this_ + Operator.keyon_, ldu8(data + OperatorData.keyon_));
        st8(this_ + Operator.amon_, ldu8(data + OperatorData.amon_));
        st8(this_ + Operator.param_changed_, ldu8(data + OperatorData.param_changed_));
        st8(this_ + Operator.mute_, ldu8(data + OperatorData.mute_));
        st32(this_ + Operator.ams_, amtable + ld32(this_ + Operator.type_) * 4096 + (ldu8(this_ + Operator.amon_) != 0 ? ld32(this_ + Operator.ms_) >>> 4 & 3 : 0) * 1024);
    }

    /**
     * envelop の eg_phase_ 変更
     */
    public static void FM_Operator_ShiftPhase(int this_, int nextphase) {
        switch (nextphase) {
        case Fmgen_fmgen_h.attack:
            st32(this_ + Operator.tl_, ld32(this_ + Operator.tl_latch_));
            if (ld32(this_ + Operator.ssg_type_) != 0) {
                st32(this_ + Operator.ssg_phase_, ld32(this_ + Operator.ssg_phase_) + 1);
                if (ld32(this_ + Operator.ssg_phase_) > 2) {
                    st32(this_ + Operator.ssg_phase_, 1);
                }
                int m = Integer.compareUnsigned(ld32(this_ + Operator.ar_), ld32(this_ + Operator.ssg_type_) == 8 || ld32(this_ + Operator.ssg_type_) == 12 ? 56 : 60) >= 0 ? 1 : 0;
                int table = FM_Operator_ssgenvtable + (ld32(this_ + Operator.ssg_type_) & 7) * 48 + m * 24 + ld32(this_ + Operator.ssg_phase_) * 8;
                st32(this_ + Operator.ssg_offset_, ld32(table) * 0x200);
                st32(this_ + Operator.ssg_vector_, ld32(table + 4));
            }
            if (Integer.compareUnsigned(ld32(this_ + Operator.ar_) + ld32(this_ + Operator.key_scale_rate_), 62) < 0) {
                FM_Operator_SetEGRate(this_, ld32(this_ + Operator.ar_) != 0 ? Fmgen_misc_h.Min(63, ld32(this_ + Operator.ar_) + ld32(this_ + Operator.key_scale_rate_)) : 0);
                st32(this_ + Operator.eg_phase_, Fmgen_fmgen_h.attack);
                break;
            }
        case Fmgen_fmgen_h.decay:
            if (ld32(this_ + Operator.sl_) != 0) {
                st32(this_ + Operator.eg_level_, 0);
                st32(this_ + Operator.eg_level_on_next_phase_, ld32(this_ + Operator.ssg_type_) != 0 ? Fmgen_misc_h.Min(ld32(this_ + Operator.sl_) * 8, 0x200) : ld32(this_ + Operator.sl_) * 8);
                FM_Operator_SetEGRate(this_, ld32(this_ + Operator.dr_) != 0 ? Fmgen_misc_h.Min(63, ld32(this_ + Operator.dr_) + ld32(this_ + Operator.key_scale_rate_)) : 0);
                st32(this_ + Operator.eg_phase_, Fmgen_fmgen_h.decay);
                break;
            }
        case Fmgen_fmgen_h.sustain:
            st32(this_ + Operator.eg_level_, ld32(this_ + Operator.sl_) * 8);
            st32(this_ + Operator.eg_level_on_next_phase_, ld32(this_ + Operator.ssg_type_) != 0 ? 0x200 : 0x400);
            FM_Operator_SetEGRate(this_, ld32(this_ + Operator.sr_) != 0 ? Fmgen_misc_h.Min(63, ld32(this_ + Operator.sr_) + ld32(this_ + Operator.key_scale_rate_)) : 0);
            st32(this_ + Operator.eg_phase_, Fmgen_fmgen_h.sustain);
            break;
        case Fmgen_fmgen_h.release:
            if (ld32(this_ + Operator.ssg_type_) != 0) {
                st32(this_ + Operator.eg_level_, ld32(this_ + Operator.eg_level_) * ld32(this_ + Operator.ssg_vector_) + ld32(this_ + Operator.ssg_offset_));
                st32(this_ + Operator.ssg_vector_, 1);
                st32(this_ + Operator.ssg_offset_, 0);
            }
            if (ld32(this_ + Operator.eg_phase_) == Fmgen_fmgen_h.attack || ld32(this_ + Operator.eg_level_) < 955) {
                st32(this_ + Operator.eg_level_on_next_phase_, 0x400);
                FM_Operator_SetEGRate(this_, Fmgen_misc_h.Min(63, ld32(this_ + Operator.rr_) + ld32(this_ + Operator.key_scale_rate_)));
                st32(this_ + Operator.eg_phase_, Fmgen_fmgen_h.release);
                break;
            }
        case Fmgen_fmgen_h.off:
        default:
            st32(this_ + Operator.eg_level_, 955);
            st32(this_ + Operator.eg_level_on_next_phase_, 955);
            FM_Operator_EGUpdate(this_);
            FM_Operator_SetEGRate(this_, 0);
            st32(this_ + Operator.eg_phase_, Fmgen_fmgen_h.off);
            break;
        }
    }

    /**
     * Block/F-Num
     */
    public static void FM_Operator_SetFNum(int this_, int f) {
        st32(this_ + Operator.dp_, (f & 2047) << (f >>> 11 & 7));
        st32(this_ + Operator.bn_, ldu8(FM_Operator_notetable + (f >>> 7 & 127)));
        st8(this_ + Operator.param_changed_, 1);
    }

    public static int FM_Operator_LogToLin(int this_, int a) {
        // FM_CLENTS < 0xc00		// 400 for TL, 400 for ENV, 400 for LFO.
        return Integer.compareUnsigned(a, 0x1000 * 2) < 0 ? ld32(FM_Operator_cltable + a * 4) : 0;
    }

    public static void FM_Operator_EGUpdate(int this_) {
        if (ld32(this_ + Operator.ssg_type_) == 0) {
            st32(this_ + Operator.eg_out_, Fmgen_misc_h.Min(ld32(this_ + Operator.tl_out_) + ld32(this_ + Operator.eg_level_), 0x3ff) << 1 + 2);
        } else {
            st32(this_ + Operator.eg_out_, Fmgen_misc_h.Min(ld32(this_ + Operator.tl_out_) + ld32(this_ + Operator.eg_level_) * ld32(this_ + Operator.ssg_vector_) + ld32(this_ + Operator.ssg_offset_), 0x3ff) << 1 + 2);
        }
    }

    public static void FM_Operator_SetEGRate(int this_, int rate) {
        st32(this_ + Operator.eg_rate_, rate);
        st32(this_ + Operator.eg_count_diff_, ld32(FM_Operator_decaytable2 + Integer.divideUnsigned(rate, 4) * 4) * Fmgen_fmgen_h.FM_Chip_GetRatio(ld32(this_ + Operator.chip_)));
    }

    /**
     * EG 計算
     */
    public static void FM_Operator_EGCalc(int this_) {
        st32(this_ + Operator.eg_count_, 2047 * 3 << 7);
        // ##この手抜きは再現性を低下させる
        if (ld32(this_ + Operator.eg_phase_) == Fmgen_fmgen_h.attack) {
            int c = lds8(FM_Operator_attacktable + ld32(this_ + Operator.eg_rate_) * 8 + (ld32(this_ + Operator.eg_curve_count_) & 7));
            if (c >= 0) {
                st32(this_ + Operator.eg_level_, ld32(this_ + Operator.eg_level_) - (1 + (ld32(this_ + Operator.eg_level_) >> c)));
                if (ld32(this_ + Operator.eg_level_) <= 0) {
                    FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.decay);
                }
            }
            FM_Operator_EGUpdate(this_);
        } else {
            if (ld32(this_ + Operator.ssg_type_) == 0) {
                st32(this_ + Operator.eg_level_, ld32(this_ + Operator.eg_level_) + lds8(FM_Operator_decaytable1 + ld32(this_ + Operator.eg_rate_) * 8 + (ld32(this_ + Operator.eg_curve_count_) & 7)));
                if (ld32(this_ + Operator.eg_level_) >= ld32(this_ + Operator.eg_level_on_next_phase_)) {
                    FM_Operator_ShiftPhase(this_, ld32(this_ + Operator.eg_phase_) + 1);
                }
                FM_Operator_EGUpdate(this_);
            } else {
                st32(this_ + Operator.eg_level_, ld32(this_ + Operator.eg_level_) + 4 * lds8(FM_Operator_decaytable1 + ld32(this_ + Operator.eg_rate_) * 8 + (ld32(this_ + Operator.eg_curve_count_) & 7)));
                if (ld32(this_ + Operator.eg_level_) >= ld32(this_ + Operator.eg_level_on_next_phase_)) {
                    FM_Operator_EGUpdate(this_);
                    switch (ld32(this_ + Operator.eg_phase_)) {
                    case Fmgen_fmgen_h.decay:
                        FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.sustain);
                        break;
                    case Fmgen_fmgen_h.sustain:
                        FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.attack);
                        break;
                    case Fmgen_fmgen_h.release:
                        FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.off);
                        break;
                    }
                }
            }
        }
        st32(this_ + Operator.eg_curve_count_, ld32(this_ + Operator.eg_curve_count_) + 1);
    }

    public static void FM_Operator_EGStep(int this_) {
        st32(this_ + Operator.eg_count_, ld32(this_ + Operator.eg_count_) - ld32(this_ + Operator.eg_count_diff_));
        // EG の変化は全スロットで同期しているという噂もある
        if (ld32(this_ + Operator.eg_count_) <= 0) {
            FM_Operator_EGCalc(this_);
        }
    }

    /**
     * PG 計算
     * ret:2^(20+PGBITS) / cycle
     */
    public static int FM_Operator_PGCalc(int this_) {
        int ret = ld32(this_ + Operator.pg_count_);
        st32(this_ + Operator.pg_count_, ld32(this_ + Operator.pg_count_) + ld32(this_ + Operator.pg_diff_));
        st32(this_ + Operator.dbgpgout_, ret);
        return ret;
    }

    public static int FM_Operator_PGCalcL(int this_) {
        int ret = ld32(this_ + Operator.pg_count_);
        st32(this_ + Operator.pg_count_, ld32(this_ + Operator.pg_count_) + (ld32(this_ + Operator.pg_diff_) + (ld32(this_ + Operator.pg_diff_lfo_) * Fmgen_fmgen_h.FM_Chip_GetPMV(ld32(this_ + Operator.chip_)) >> 5)));
        // & -(1 << (2+IS2EC_SHIFT)));
        st32(this_ + Operator.dbgpgout_, ret);
        return ret;
    }

    /**
     * OP 計算
     * in: ISample (最大 8π)
     */
    public static int FM_Operator_Calc(int this_, int in) {
        FM_Operator_EGStep(this_);
        st32(this_ + Operator.out2_, ld32(this_ + Operator.out_));
        int pgin = FM_Operator_PGCalc(this_) >>> 20 + 9 - 10;
        pgin += in >> 20 + 9 - 10 - (2 + (20 + 9 - 13));
        st32(this_ + Operator.out_, FM_Operator_LogToLin(this_, ld32(this_ + Operator.eg_out_) + ld32(FM_Operator_sinetable + (pgin & (1 << 10) - 1) * 4)));
        st32(this_ + Operator.dbgopout_, ld32(this_ + Operator.out_));
        return ld32(this_ + Operator.out_);
    }

    public static int FM_Operator_CalcL(int this_, int in) {
        FM_Operator_EGStep(this_);
        int pgin = FM_Operator_PGCalcL(this_) >>> 20 + 9 - 10;
        pgin += in >> 20 + 9 - 10 - (2 + (20 + 9 - 13));
        st32(this_ + Operator.out_, FM_Operator_LogToLin(this_, ld32(this_ + Operator.eg_out_) + ld32(FM_Operator_sinetable + (pgin & (1 << 10) - 1) * 4) + ld32(ld32(this_ + Operator.ams_) + Fmgen_fmgen_h.FM_Chip_GetAML(ld32(this_ + Operator.chip_)) * 4)));
        st32(this_ + Operator.dbgopout_, ld32(this_ + Operator.out_));
        return ld32(this_ + Operator.out_);
    }

    public static int FM_Operator_CalcN(int this_, int noise) {
        FM_Operator_EGStep(this_);
        int lv = Fmgen_misc_h.Max(0, 0x3ff - (ld32(this_ + Operator.tl_out_) + ld32(this_ + Operator.eg_level_))) << 1;
        // noise & 1 ? lv : -lv と等価
        noise = (noise & 1) - 1;
        st32(this_ + Operator.out_, lv + noise ^ noise);
        st32(this_ + Operator.dbgopout_, ld32(this_ + Operator.out_));
        return ld32(this_ + Operator.out_);
    }

    /**
     * OP (FB) 計算
     * Self Feedback の変調最大 = 4π
     */
    public static int FM_Operator_CalcFB(int this_, int fb) {
        FM_Operator_EGStep(this_);
        int in = ld32(this_ + Operator.out_) + ld32(this_ + Operator.out2_);
        st32(this_ + Operator.out2_, ld32(this_ + Operator.out_));
        int pgin = FM_Operator_PGCalc(this_) >>> 20 + 9 - 10;
        if (Integer.compareUnsigned(fb, 31) < 0) {
            pgin += in << 1 + (20 + 9 - 13) >> fb >> 20 + 9 - 10;
        }
        st32(this_ + Operator.out_, FM_Operator_LogToLin(this_, ld32(this_ + Operator.eg_out_) + ld32(FM_Operator_sinetable + (pgin & (1 << 10) - 1) * 4)));
        st32(this_ + Operator.dbgopout_, ld32(this_ + Operator.out2_));
        return ld32(this_ + Operator.out2_);
    }

    public static int FM_Operator_CalcFBL(int this_, int fb) {
        FM_Operator_EGStep(this_);
        int in = ld32(this_ + Operator.out_) + ld32(this_ + Operator.out2_);
        st32(this_ + Operator.out2_, ld32(this_ + Operator.out_));
        int pgin = FM_Operator_PGCalcL(this_) >>> 20 + 9 - 10;
        if (Integer.compareUnsigned(fb, 31) < 0) {
            pgin += in << 1 + (20 + 9 - 13) >> fb >> 20 + 9 - 10;
        }
        st32(this_ + Operator.out_, FM_Operator_LogToLin(this_, ld32(this_ + Operator.eg_out_) + ld32(FM_Operator_sinetable + (pgin & (1 << 10) - 1) * 4) + ld32(ld32(this_ + Operator.ams_) + Fmgen_fmgen_h.FM_Chip_GetAML(ld32(this_ + Operator.chip_)) * 4)));
        st32(this_ + Operator.dbgopout_, ld32(this_ + Operator.out_));
        return ld32(this_ + Operator.out_);
    }

    public static void FM_Channel4_Channel4(int this_) {
        FM_Operator_Operator(this_ + Channel4.op);
        FM_Operator_Operator(this_ + Channel4.op + 1 * Operator.SIZEOF);
        FM_Operator_Operator(this_ + Channel4.op + 2 * Operator.SIZEOF);
        FM_Operator_Operator(this_ + Channel4.op + 3 * Operator.SIZEOF);
        if (FM_Channel4_tablehasmade == 0) {
            FM_Channel4_MakeTable();
        }
        FM_Channel4_SetAlgorithm(this_, 0);
        st32(this_ + Channel4.pms, pmtable);
    }

    public static int FM_Channel4_Channel4_new(int this_) {
        FM_Channel4_Channel4(this_);
        return this_;
    }

    public static void FM_Channel4_MakeTable() {
        // 100/64 cent =  2^(i*100/64*1200)
        for (int i = 0; i < 64; i++) {
            st32(FM_Channel4_kftable + i * 4, (int) ((double) 0x10000 * Libc.pow(2.0, (double) i / 768.0)));
        }
    }

    /**
     * リセット
     */
    public static void FM_Channel4_Reset(int this_) {
        FM_Operator_Reset(this_ + Channel4.op);
        FM_Operator_Reset(this_ + Channel4.op + 1 * Operator.SIZEOF);
        FM_Operator_Reset(this_ + Channel4.op + 2 * Operator.SIZEOF);
        FM_Operator_Reset(this_ + Channel4.op + 3 * Operator.SIZEOF);
    }

    /**
     * Calc の用意
     */
    public static int FM_Channel4_Prepare(int this_) {
        FM_Operator_Prepare(this_ + Channel4.op);
        FM_Operator_Prepare(this_ + Channel4.op + 1 * Operator.SIZEOF);
        FM_Operator_Prepare(this_ + Channel4.op + 2 * Operator.SIZEOF);
        FM_Operator_Prepare(this_ + Channel4.op + 3 * Operator.SIZEOF);
        st32(this_ + Channel4.pms, pmtable + ld32(this_ + Channel4.op + Operator.type_) * 8192 + (ld32(this_ + Channel4.op + Operator.ms_) & 7) * 1024);
        int key = (Fmgen_fmgeninl_h.FM_Operator_IsOn(this_ + Channel4.op) | Fmgen_fmgeninl_h.FM_Operator_IsOn(this_ + Channel4.op + 1 * Operator.SIZEOF) | Fmgen_fmgeninl_h.FM_Operator_IsOn(this_ + Channel4.op + 2 * Operator.SIZEOF) | Fmgen_fmgeninl_h.FM_Operator_IsOn(this_ + Channel4.op + 3 * Operator.SIZEOF)) != 0 ? 1 : 0;
        int lfo = (ld32(this_ + Channel4.op + Operator.ms_) & ((ldu8(this_ + Channel4.op + Operator.amon_) | ldu8(this_ + Channel4.op + 1 * Operator.SIZEOF + Operator.amon_) | ldu8(this_ + Channel4.op + 2 * Operator.SIZEOF + Operator.amon_) | ldu8(this_ + Channel4.op + 3 * Operator.SIZEOF + Operator.amon_)) != 0 ? 0x37 : 7)) != 0 ? 2 : 0;
        return key | lfo;
    }

    /**
     * F-Number/BLOCK を設定
     */
    public static void FM_Channel4_SetFNum(int this_, int f) {
        for (int i = 0; i < 4; i++) {
            FM_Operator_SetFNum(this_ + Channel4.op + i * Operator.SIZEOF, f);
        }
    }

    /**
     * KC/KF を設定
     */
    public static void FM_Channel4_SetKCKF(int this_, int kc, int kf) {
        int oct = 19 - (kc >>> 4 & 7);
        // printf("%p", this);
        int kcv = ld32(SetKCKF_kctable + (kc & 0x0f) * 4);
        kcv = Integer.divideUnsigned(kcv + 2, 4) * 4;
        // printf(" %.4x", kcv);
        int dp = kcv * ld32(FM_Channel4_kftable + (kf & 0x3f) * 4);
        // printf(" %.4x %.4x %.8x", kcv, kftable[kf & 0x3f], dp >> oct);
        dp >>>= 16 + 3;
        dp <<= 16 + 3;
        dp >>>= oct;
        int bn = kc >>> 2 & 31;
        FM_Operator_SetDPBN(this_ + Channel4.op, dp, bn);
        FM_Operator_SetDPBN(this_ + Channel4.op + 1 * Operator.SIZEOF, dp, bn);
        FM_Operator_SetDPBN(this_ + Channel4.op + 2 * Operator.SIZEOF, dp, bn);
        FM_Operator_SetDPBN(this_ + Channel4.op + 3 * Operator.SIZEOF, dp, bn);
    }

    /**
     * キー制御
     */
    public static void FM_Channel4_KeyControl(int this_, int key) {
        if ((key & 0x1) != 0) {
            Fmgen_fmgeninl_h.FM_Operator_KeyOn(this_ + Channel4.op);
        } else {
            Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + Channel4.op);
        }
        if ((key & 0x2) != 0) {
            Fmgen_fmgeninl_h.FM_Operator_KeyOn(this_ + Channel4.op + 1 * Operator.SIZEOF);
        } else {
            Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + Channel4.op + 1 * Operator.SIZEOF);
        }
        if ((key & 0x4) != 0) {
            Fmgen_fmgeninl_h.FM_Operator_KeyOn(this_ + Channel4.op + 2 * Operator.SIZEOF);
        } else {
            Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + Channel4.op + 2 * Operator.SIZEOF);
        }
        if ((key & 0x8) != 0) {
            Fmgen_fmgeninl_h.FM_Operator_KeyOn(this_ + Channel4.op + 3 * Operator.SIZEOF);
        } else {
            Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + Channel4.op + 3 * Operator.SIZEOF);
        }
    }

    /**
     * アルゴリズムを設定
     */
    public static void FM_Channel4_SetAlgorithm(int this_, int algo) {
        st32(this_ + Channel4.in, this_ + Channel4.buf + ldu8(SetAlgorithm_table1 + algo * 6) * 4);
        st32(this_ + Channel4.out, this_ + Channel4.buf + ldu8(SetAlgorithm_table1 + algo * 6 + 1) * 4);
        st32(this_ + Channel4.in + 4, this_ + Channel4.buf + ldu8(SetAlgorithm_table1 + algo * 6 + 2) * 4);
        st32(this_ + Channel4.out + 4, this_ + Channel4.buf + ldu8(SetAlgorithm_table1 + algo * 6 + 3) * 4);
        st32(this_ + Channel4.in + 8, this_ + Channel4.buf + ldu8(SetAlgorithm_table1 + algo * 6 + 4) * 4);
        st32(this_ + Channel4.out + 8, this_ + Channel4.buf + ldu8(SetAlgorithm_table1 + algo * 6 + 5) * 4);
        Fmgen_fmgeninl_h.FM_Operator_ResetFB(this_ + Channel4.op);
        st32(this_ + Channel4.algo_, algo);
    }

    /**
     * 合成
     */
    public static int FM_Channel4_Calc(int this_) {
        int r = 0;
        switch (ld32(this_ + Channel4.algo_)) {
        case 0:
            FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF));
            FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r = FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 1:
            FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op) + Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF));
            FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, 0);
            r = FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 2:
            FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF));
            FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, 0);
            r = FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op) + Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 3:
            FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r = FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF) + Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 4:
            FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            r = FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 5:
            r = FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 6:
            r = FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            r += FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, 0);
            FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 7:
            r = FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            r += FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, 0);
            r += FM_Operator_Calc(this_ + Channel4.op + 3 * Operator.SIZEOF, 0);
            r += FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        }
        return r;
    }

    /**
     * 合成
     */
    public static int FM_Channel4_CalcL(int this_) {
        Fmgen_fmgen_h.FM_Chip_SetPMV(ld32(this_ + Channel4.chip_), ld32(ld32(this_ + Channel4.pms) + Fmgen_fmgen_h.FM_Chip_GetPML(ld32(this_ + Channel4.chip_)) * 4));
        int r = 0;
        switch (ld32(this_ + Channel4.algo_)) {
        case 0:
            FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF));
            FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r = FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 1:
            FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op) + Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF));
            FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, 0);
            r = FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 2:
            FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF));
            FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, 0);
            r = FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op) + Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 3:
            FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r = FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 1 * Operator.SIZEOF) + Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 4:
            FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            r = FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op + 2 * Operator.SIZEOF));
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 5:
            r = FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 6:
            r = FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            r += FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, Fmgen_fmgen_h.FM_Operator_Out(this_ + Channel4.op));
            r += FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, 0);
            FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        case 7:
            r = FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, 0);
            r += FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, 0);
            r += FM_Operator_CalcL(this_ + Channel4.op + 3 * Operator.SIZEOF, 0);
            r += FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
            break;
        }
        return r;
    }

    /**
     * 合成
     */
    public static int FM_Channel4_CalcN(int this_, int noise) {
        st32(this_ + Channel4.buf + 4, ld32(st32a(this_ + Channel4.buf + 8, ld32(st32a(this_ + Channel4.buf + 12, 0)))));
        st32(this_ + Channel4.buf, ld32(this_ + Channel4.op + Operator.out_));
        FM_Operator_CalcFB(this_ + Channel4.op, ld32(this_ + Channel4.fb));
        st32(ld32(this_ + Channel4.out), ld32(ld32(this_ + Channel4.out)) + FM_Operator_Calc(this_ + Channel4.op + 1 * Operator.SIZEOF, ld32(ld32(this_ + Channel4.in))));
        st32(ld32(this_ + Channel4.out + 4), ld32(ld32(this_ + Channel4.out + 4)) + FM_Operator_Calc(this_ + Channel4.op + 2 * Operator.SIZEOF, ld32(ld32(this_ + Channel4.in + 4))));
        int o = ld32(this_ + Channel4.op + 3 * Operator.SIZEOF + Operator.out_);
        FM_Operator_CalcN(this_ + Channel4.op + 3 * Operator.SIZEOF, noise);
        return ld32(ld32(this_ + Channel4.out + 8)) + o;
    }

    /**
     * 合成
     */
    public static int FM_Channel4_CalcLN(int this_, int noise) {
        Fmgen_fmgen_h.FM_Chip_SetPMV(ld32(this_ + Channel4.chip_), ld32(ld32(this_ + Channel4.pms) + Fmgen_fmgen_h.FM_Chip_GetPML(ld32(this_ + Channel4.chip_)) * 4));
        st32(this_ + Channel4.buf + 4, ld32(st32a(this_ + Channel4.buf + 8, ld32(st32a(this_ + Channel4.buf + 12, 0)))));
        st32(this_ + Channel4.buf, ld32(this_ + Channel4.op + Operator.out_));
        FM_Operator_CalcFBL(this_ + Channel4.op, ld32(this_ + Channel4.fb));
        st32(ld32(this_ + Channel4.out), ld32(ld32(this_ + Channel4.out)) + FM_Operator_CalcL(this_ + Channel4.op + 1 * Operator.SIZEOF, ld32(ld32(this_ + Channel4.in))));
        st32(ld32(this_ + Channel4.out + 4), ld32(ld32(this_ + Channel4.out + 4)) + FM_Operator_CalcL(this_ + Channel4.op + 2 * Operator.SIZEOF, ld32(ld32(this_ + Channel4.in + 4))));
        int o = ld32(this_ + Channel4.op + 3 * Operator.SIZEOF + Operator.out_);
        FM_Operator_CalcN(this_ + Channel4.op + 3 * Operator.SIZEOF, noise);
        return ld32(ld32(this_ + Channel4.out + 8)) + o;
    }

    public static void FM_Channel4_DataSave(int this_, int data) {
        st32(data + Channel4Data.fb, ld32(this_ + Channel4.fb));
        Libc.memcpy(data + Channel4Data.buf, this_ + Channel4.buf, 4 * 4);
        st32(data + Channel4Data.algo_, ld32(this_ + Channel4.algo_));
        for (int i = 0; i < 4; i++) {
            FM_Operator_DataSave(this_ + Channel4.op + i * Operator.SIZEOF, data + Channel4Data.op + i * OperatorData.SIZEOF);
        }
    }

    public static void FM_Channel4_DataLoad(int this_, int data) {
        st32(this_ + Channel4.fb, ld32(data + Channel4Data.fb));
        Libc.memcpy(this_ + Channel4.buf, data + Channel4Data.buf, 4 * 4);
        st32(this_ + Channel4.algo_, ld32(data + Channel4Data.algo_));
        FM_Channel4_SetAlgorithm(this_, ld32(this_ + Channel4.algo_));
        for (int i = 0; i < 4; i++) {
            FM_Operator_DataLoad(this_ + Channel4.op + i * Operator.SIZEOF, data + Channel4Data.op + i * OperatorData.SIZEOF);
        }
        st32(this_ + Channel4.pms, pmtable + ld32(this_ + Channel4.op + Operator.type_) * 8192 + (ld32(this_ + Channel4.op + Operator.ms_) & 7) * 1024);
    }
}
