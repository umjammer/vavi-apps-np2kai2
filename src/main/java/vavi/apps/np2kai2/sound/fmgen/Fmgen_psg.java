// ported from np2kai: sound/fmgen/fmgen_psg.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.PSG;
import vavi.apps.np2kai2.struct.PSGData;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_psg.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_psg {

    private Fmgen_psg() {}

    /**
     * テーブル
     */
    public static final int PSG_noisetable = alloc(8192, 4);
    public static final int PSG_EmitTable = alloc(128, 4);
    public static final int PSG_enveloptable = alloc(4096, 4);
    public static final int MakeEnvelopTable_table1 = alloc(32, 4);
    public static final int MakeEnvelopTable_table2 = alloc(4, 4);
    public static final int MakeEnvelopTable_table3 = alloc(4, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(PSG_EmitTable, -1);
        init8(MakeEnvelopTable_table1,
                2, 0, 2, 0, 2, 0, 2, 0, 1, 0, 1, 0, 1, 0, 1, 0,
                2, 2, 2, 0, 2, 1, 2, 3, 1, 1, 1, 3, 1, 2, 1);
        init8(MakeEnvelopTable_table2, 0, 0, 31, 31);
        init8(MakeEnvelopTable_table3, 0, 1, -1);
    }

    /**
     * コンストラクタ・デストラクタ
     */
    public static void PSG_PSG(int this_) {
        PSG_SetVolume(this_, 0);
        PSG_MakeNoiseTable(this_);
        PSG_Reset(this_);
        st32(this_ + PSG.mask, 0x3f);
    }

    public static int PSG_PSG_new(int this_) {
        PSG_PSG(this_);
        return this_;
    }

    public static void PSG_dPSG(int this_) {
    }

    /**
     * PSG を初期化する(RESET)
     */
    public static void PSG_Reset(int this_) {
        for (int i = 0; i < 14; i++) {
            PSG_SetReg(this_, i, 0);
        }
        PSG_SetReg(this_, 7, 0xff);
        PSG_SetReg(this_, 14, 0xff);
        PSG_SetReg(this_, 15, 0xff);
    }

    /**
     * クロック周波数の設定
     */
    public static void PSG_SetClock(int this_, int clock, int rate) {
        st32(this_ + PSG.tperiodbase, (int) ((double) (1 << Fmgen_psg_h.toneshift) / 4.0 * (double) clock / (double) rate));
        st32(this_ + PSG.eperiodbase, (int) ((double) (1 << Fmgen_psg_h.envshift) / 4.0 * (double) clock / (double) rate));
        st32(this_ + PSG.nperiodbase, (int) ((double) (1 << Fmgen_psg_h.noiseshift) / 4.0 * (double) clock / (double) rate));
        // 各データの更新
        int tmp = 0;
        tmp = ldu8(this_ + PSG.reg) + ldu8(this_ + PSG.reg + 1) * 256 & 0xfff;
        st32(this_ + PSG.speriod, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.tperiodbase), tmp) : ld32(this_ + PSG.tperiodbase));
        tmp = ldu8(this_ + PSG.reg + 2) + ldu8(this_ + PSG.reg + 3) * 256 & 0xfff;
        st32(this_ + PSG.speriod + 4, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.tperiodbase), tmp) : ld32(this_ + PSG.tperiodbase));
        tmp = ldu8(this_ + PSG.reg + 4) + ldu8(this_ + PSG.reg + 5) * 256 & 0xfff;
        st32(this_ + PSG.speriod + 8, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.tperiodbase), tmp) : ld32(this_ + PSG.tperiodbase));
        tmp = ldu8(this_ + PSG.reg + 6) & 0x1f;
        st32(this_ + PSG.nperiod, tmp != 0 ? Integer.divideUnsigned(Integer.divideUnsigned(ld32(this_ + PSG.nperiodbase), tmp), 2) : Integer.divideUnsigned(ld32(this_ + PSG.nperiodbase), 2));
        tmp = ldu8(this_ + PSG.reg + 11) + ldu8(this_ + PSG.reg + 12) * 256 & 0xffff;
        st32(this_ + PSG.eperiod, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.eperiodbase), tmp) : ld32(this_ + PSG.eperiodbase) * 2);
    }

    /**
     * ノイズテーブルを作成する
     */
    public static void PSG_MakeNoiseTable(int this_) {
        if (ld32(PSG_noisetable) == 0) {
            int noise = 14321;
            for (int i = 0; i < Fmgen_psg_h.noisetablesize; i++) {
                int n = 0;
                for (int j = 0; j < 32; j++) {
                    n = n * 2 + (noise & 1);
                    noise = noise >> 1 | (noise << 14 ^ noise << 16) & 0x10000;
                }
                st32(PSG_noisetable + i * 4, n);
            }
        }
    }

    /**
     * 出力テーブルを作成
     * 素直にテーブルで持ったほうが省スペース。
     */
    public static void PSG_SetVolume(int this_, int volume) {
        double base = (double) 0x4000 / 3.0 * Libc.pow(10.0, (double) volume / 40.0);
        for (int i = 31; i >= 2; i--) {
            st32(PSG_EmitTable + i * 4, (int) base);
            base /= 1.189207115;
        }
        st32(PSG_EmitTable + 4, 0);
        st32(PSG_EmitTable, 0);
        PSG_MakeEnvelopTable(this_);
        PSG_SetChannelMask(this_, ~ld32(this_ + PSG.mask));
    }

    public static void PSG_SetChannelMask(int this_, int c) {
        st32(this_ + PSG.mask, ~c);
        for (int i = 0; i < 3; i++) {
            st32(this_ + PSG.olevel + i * 4, (ld32(this_ + PSG.mask) & 1 << i) != 0 ? ld32(PSG_EmitTable + ((ldu8(this_ + PSG.reg + (8 + i)) & 15) * 2 + 1) * 4) : 0);
        }
    }

    /**
     * エンベロープ波形テーブル
     */
    public static void PSG_MakeEnvelopTable(int this_) {
        // 0 lo  1 up 2 down 3 hi
        int ptr = PSG_enveloptable;
        for (int i = 0; i < 16 * 2; i++) {
            int v = ldu8(MakeEnvelopTable_table2 + ldu8(MakeEnvelopTable_table1 + i));
            for (int j = 0; j < 32; j++) {
                st32((ptr += 4) - 4, ld32(PSG_EmitTable + v * 4));
                v = v + lds8(MakeEnvelopTable_table3 + ldu8(MakeEnvelopTable_table1 + i)) & 0xff;
            }
        }
    }

    /**
     * PSG のレジスタに値をセットする
     * regnum		レジスタの番号 (0 - 15)
     * data		セットする値
     */
    public static void PSG_SetReg(int this_, int regnum, int data) {
        if (Integer.compareUnsigned(regnum, 0x10) < 0) {
            st8(this_ + PSG.reg + regnum, data);
            int tmp = 0;
            switch (regnum) {
            case 0:
            case 1:
                tmp = ldu8(this_ + PSG.reg) + ldu8(this_ + PSG.reg + 1) * 256 & 0xfff;
                st32(this_ + PSG.speriod, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.tperiodbase), tmp) : ld32(this_ + PSG.tperiodbase));
                break;
            case 2:
            case 3:
                tmp = ldu8(this_ + PSG.reg + 2) + ldu8(this_ + PSG.reg + 3) * 256 & 0xfff;
                st32(this_ + PSG.speriod + 4, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.tperiodbase), tmp) : ld32(this_ + PSG.tperiodbase));
                break;
            case 4:
            case 5:
                tmp = ldu8(this_ + PSG.reg + 4) + ldu8(this_ + PSG.reg + 5) * 256 & 0xfff;
                st32(this_ + PSG.speriod + 8, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.tperiodbase), tmp) : ld32(this_ + PSG.tperiodbase));
                break;
            case 6:
                data = data & 0x1f;
                st32(this_ + PSG.nperiod, data != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.nperiodbase), data) : ld32(this_ + PSG.nperiodbase));
                break;
            case 8:
                st32(this_ + PSG.olevel, (ld32(this_ + PSG.mask) & 1) != 0 ? ld32(PSG_EmitTable + ((data & 15) * 2 + 1) * 4) : 0);
                break;
            case 9:
                st32(this_ + PSG.olevel + 4, (ld32(this_ + PSG.mask) & 2) != 0 ? ld32(PSG_EmitTable + ((data & 15) * 2 + 1) * 4) : 0);
                break;
            case 10:
                st32(this_ + PSG.olevel + 8, (ld32(this_ + PSG.mask) & 4) != 0 ? ld32(PSG_EmitTable + ((data & 15) * 2 + 1) * 4) : 0);
                break;
            case 11:
            case 12:
                tmp = ldu8(this_ + PSG.reg + 11) + ldu8(this_ + PSG.reg + 12) * 256 & 0xffff;
                st32(this_ + PSG.eperiod, tmp != 0 ? Integer.divideUnsigned(ld32(this_ + PSG.eperiodbase), tmp) : ld32(this_ + PSG.eperiodbase) * 2);
                break;
            case 13:
                st32(this_ + PSG.ecount, 0);
                st32(this_ + PSG.envelop, PSG_enveloptable + (data & 15) * 256);
                break;
            }
        }
    }

    public static void PSG_DataSave(int this_, int data) {
        Libc.memcpy(data + PSGData.reg, this_ + PSG.reg, 16);
        Libc.memcpy(data + PSGData.olevel, this_ + PSG.olevel, 4 * 6);
        Libc.memcpy(data + PSGData.scount, this_ + PSG.scount, 4 * 3);
        Libc.memcpy(data + PSGData.speriod, this_ + PSG.speriod, 4 * 3);
        st32(data + PSGData.ecount, ld32(this_ + PSG.ecount));
        st32(data + PSGData.eperiod, ld32(this_ + PSG.eperiod));
        st32(data + PSGData.ncount, ld32(this_ + PSG.ncount));
        st32(data + PSGData.nperiod, ld32(this_ + PSG.nperiod));
        st32(data + PSGData.tperiodbase, ld32(this_ + PSG.tperiodbase));
        st32(data + PSGData.eperiodbase, ld32(this_ + PSG.eperiodbase));
        st32(data + PSGData.nperiodbase, ld32(this_ + PSG.nperiodbase));
        st32(data + PSGData.volume, ld32(this_ + PSG.volume));
        st32(data + PSGData.mask, ld32(this_ + PSG.mask));
    }

    public static void PSG_DataLoad(int this_, int data) {
        Libc.memcpy(this_ + PSG.reg, data + PSGData.reg, 16);
        Libc.memcpy(this_ + PSG.olevel, data + PSGData.olevel, 4 * 6);
        Libc.memcpy(this_ + PSG.scount, data + PSGData.scount, 4 * 3);
        Libc.memcpy(this_ + PSG.speriod, data + PSGData.speriod, 4 * 3);
        st32(this_ + PSG.ecount, ld32(data + PSGData.ecount));
        st32(this_ + PSG.eperiod, ld32(data + PSGData.eperiod));
        st32(this_ + PSG.ncount, ld32(data + PSGData.ncount));
        st32(this_ + PSG.nperiod, ld32(data + PSGData.nperiod));
        st32(this_ + PSG.tperiodbase, ld32(data + PSGData.tperiodbase));
        st32(this_ + PSG.eperiodbase, ld32(data + PSGData.eperiodbase));
        st32(this_ + PSG.nperiodbase, ld32(data + PSGData.nperiodbase));
        st32(this_ + PSG.volume, ld32(data + PSGData.volume));
        st32(this_ + PSG.mask, ld32(data + PSGData.mask));
    }

    public static void PSG_StoreSample(int dest, int data) {
        if (4 == 2) {
            st32(dest, Fmgen_misc_h.Limit(ld32(dest) + data, 0x7fff, -0x8000));
        } else {
            st32(dest, ld32(dest) + data);
        }
    }

    /**
     * PCM データを吐き出す(2ch)
     * dest		PCM データを展開するポインタ
     * nsamples	展開する PCM のサンプル数
     */
    public static void PSG_Mix(int this_, int dest, int nsamples) {
        final int fp = enter(16);
        final int chenable = fp + 0;
        final int nenable = fp + 4;
        int r7 = ~ldu8(this_ + PSG.reg + 7) & 0xff;
        if ((r7 & 0x3f | (ldu8(this_ + PSG.reg + 8) | ldu8(this_ + PSG.reg + 9) | ldu8(this_ + PSG.reg + 10)) & 0x1f) != 0) {
            st8(chenable, (r7 & 0x01) != 0 && Integer.compareUnsigned(ld32(this_ + PSG.speriod), 1 << Fmgen_psg_h.toneshift) <= 0 ? 1 : 0);
            st8(chenable + 1, (r7 & 0x02) != 0 && Integer.compareUnsigned(ld32(this_ + PSG.speriod + 4), 1 << Fmgen_psg_h.toneshift) <= 0 ? 1 : 0);
            st8(chenable + 2, (r7 & 0x04) != 0 && Integer.compareUnsigned(ld32(this_ + PSG.speriod + 8), 1 << Fmgen_psg_h.toneshift) <= 0 ? 1 : 0);
            st8(nenable, r7 >> 3 & 1);
            st8(nenable + 1, r7 >> 4 & 1);
            st8(nenable + 2, r7 >> 5 & 1);
            int noise = 0;
            int sample = 0;
            final int env_p = fp + 8;
            int p1 = (ld32(this_ + PSG.mask) & 1) != 0 && (ldu8(this_ + PSG.reg + 8) & 0x10) != 0 ? env_p : this_ + PSG.olevel;
            int p2 = (ld32(this_ + PSG.mask) & 2) != 0 && (ldu8(this_ + PSG.reg + 9) & 0x10) != 0 ? env_p : this_ + PSG.olevel + 4;
            int p3 = (ld32(this_ + PSG.mask) & 4) != 0 && (ldu8(this_ + PSG.reg + 10) & 0x10) != 0 ? env_p : this_ + PSG.olevel + 8;
            if (p1 != env_p && p2 != env_p && p3 != env_p) {
                // エンベロープ無し
                if ((r7 & 0x38) == 0) {
                    // ノイズ無し
                    for (int i = 0; i < nsamples; i++) {
                        sample = 0;
                        for (int j = 0; j < 1 << Fmgen_psg_h.oversampling; j++) {
                            int x = 0;
                            int y = 0;
                            int z = 0;
                            x = (ld32(this_ + PSG.scount) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable)) - 1;
                            sample = sample + (ld32(this_ + PSG.olevel) + x ^ x);
                            st32(this_ + PSG.scount, ld32(this_ + PSG.scount) + ld32(this_ + PSG.speriod));
                            y = (ld32(this_ + PSG.scount + 4) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable + 1)) - 1;
                            sample = sample + (ld32(this_ + PSG.olevel + 4) + y ^ y);
                            st32(this_ + PSG.scount + 4, ld32(this_ + PSG.scount + 4) + ld32(this_ + PSG.speriod + 4));
                            z = (ld32(this_ + PSG.scount + 8) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable + 2)) - 1;
                            sample = sample + (ld32(this_ + PSG.olevel + 8) + z ^ z);
                            st32(this_ + PSG.scount + 8, ld32(this_ + PSG.scount + 8) + ld32(this_ + PSG.speriod + 8));
                        }
                        sample /= 1 << Fmgen_psg_h.oversampling;
                        PSG_StoreSample(dest, sample);
                        PSG_StoreSample(dest + 4, sample);
                        dest += 8;
                    }
                } else {
                    // ノイズ有り
                    for (int i = 0; i < nsamples; i++) {
                        sample = 0;
                        for (int j = 0; j < 1 << Fmgen_psg_h.oversampling; j++) {
                            noise = ld32(PSG_noisetable + (ld32(this_ + PSG.ncount) >>> Fmgen_psg_h.noiseshift + Fmgen_psg_h.oversampling + 6 & Fmgen_psg_h.noisetablesize - 1) * 4) >>> (ld32(this_ + PSG.ncount) >>> Fmgen_psg_h.noiseshift + Fmgen_psg_h.oversampling + 1 & 31);
                            st32(this_ + PSG.ncount, ld32(this_ + PSG.ncount) + ld32(this_ + PSG.nperiod));
                            int x = 0;
                            int y = 0;
                            int z = 0;
                            x = (ld32(this_ + PSG.scount) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable) | ldu8(nenable) & noise) - 1;
                            // 0 or -1
                            sample = sample + (ld32(this_ + PSG.olevel) + x ^ x);
                            st32(this_ + PSG.scount, ld32(this_ + PSG.scount) + ld32(this_ + PSG.speriod));
                            y = (ld32(this_ + PSG.scount + 4) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable + 1) | ldu8(nenable + 1) & noise) - 1;
                            sample = sample + (ld32(this_ + PSG.olevel + 4) + y ^ y);
                            st32(this_ + PSG.scount + 4, ld32(this_ + PSG.scount + 4) + ld32(this_ + PSG.speriod + 4));
                            z = (ld32(this_ + PSG.scount + 8) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable + 2) | ldu8(nenable + 2) & noise) - 1;
                            sample = sample + (ld32(this_ + PSG.olevel + 8) + z ^ z);
                            st32(this_ + PSG.scount + 8, ld32(this_ + PSG.scount + 8) + ld32(this_ + PSG.speriod + 8));
                        }
                        sample /= 1 << Fmgen_psg_h.oversampling;
                        PSG_StoreSample(dest, sample);
                        PSG_StoreSample(dest + 4, sample);
                        dest += 8;
                    }
                }
                // エンベロープの計算をさぼった帳尻あわせ
                st32(this_ + PSG.ecount, (ld32(this_ + PSG.ecount) >>> 8) + (ld32(this_ + PSG.eperiod) >>> 8 - Fmgen_psg_h.oversampling) * nsamples);
                if (Integer.compareUnsigned(ld32(this_ + PSG.ecount), 1 << Fmgen_psg_h.envshift + 6 + Fmgen_psg_h.oversampling - 8) >= 0) {
                    if ((ldu8(this_ + PSG.reg + 0x0d) & 0x0b) != 0x0a) {
                        st32(this_ + PSG.ecount, ld32(this_ + PSG.ecount) | 1 << Fmgen_psg_h.envshift + 5 + Fmgen_psg_h.oversampling - 8);
                    }
                    st32(this_ + PSG.ecount, ld32(this_ + PSG.ecount) & (1 << Fmgen_psg_h.envshift + 6 + Fmgen_psg_h.oversampling - 8) - 1);
                }
                st32(this_ + PSG.ecount, ld32(this_ + PSG.ecount) << 8);
            } else {
                // エンベロープあり
                for (int i = 0; i < nsamples; i++) {
                    sample = 0;
                    for (int j = 0; j < 1 << Fmgen_psg_h.oversampling; j++) {
                        st32(env_p, ld32(ld32(this_ + PSG.envelop) + (ld32(this_ + PSG.ecount) >>> Fmgen_psg_h.envshift + Fmgen_psg_h.oversampling) * 4));
                        st32(this_ + PSG.ecount, ld32(this_ + PSG.ecount) + ld32(this_ + PSG.eperiod));
                        if (Integer.compareUnsigned(ld32(this_ + PSG.ecount), 1 << Fmgen_psg_h.envshift + 6 + Fmgen_psg_h.oversampling) >= 0) {
                            if ((ldu8(this_ + PSG.reg + 0x0d) & 0x0b) != 0x0a) {
                                st32(this_ + PSG.ecount, ld32(this_ + PSG.ecount) | 1 << Fmgen_psg_h.envshift + 5 + Fmgen_psg_h.oversampling);
                            }
                            st32(this_ + PSG.ecount, ld32(this_ + PSG.ecount) & (1 << Fmgen_psg_h.envshift + 6 + Fmgen_psg_h.oversampling) - 1);
                        }
                        noise = ld32(PSG_noisetable + (ld32(this_ + PSG.ncount) >>> Fmgen_psg_h.noiseshift + Fmgen_psg_h.oversampling + 6 & Fmgen_psg_h.noisetablesize - 1) * 4) >>> (ld32(this_ + PSG.ncount) >>> Fmgen_psg_h.noiseshift + Fmgen_psg_h.oversampling + 1 & 31);
                        st32(this_ + PSG.ncount, ld32(this_ + PSG.ncount) + ld32(this_ + PSG.nperiod));
                        int x = 0;
                        int y = 0;
                        int z = 0;
                        x = (ld32(this_ + PSG.scount) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable) | ldu8(nenable) & noise) - 1;
                        // 0 or -1
                        sample = sample + (ld32(p1) + x ^ x);
                        st32(this_ + PSG.scount, ld32(this_ + PSG.scount) + ld32(this_ + PSG.speriod));
                        y = (ld32(this_ + PSG.scount + 4) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable + 1) | ldu8(nenable + 1) & noise) - 1;
                        sample = sample + (ld32(p2) + y ^ y);
                        st32(this_ + PSG.scount + 4, ld32(this_ + PSG.scount + 4) + ld32(this_ + PSG.speriod + 4));
                        z = (ld32(this_ + PSG.scount + 8) >>> Fmgen_psg_h.toneshift + Fmgen_psg_h.oversampling & ldu8(chenable + 2) | ldu8(nenable + 2) & noise) - 1;
                        sample = sample + (ld32(p3) + z ^ z);
                        st32(this_ + PSG.scount + 8, ld32(this_ + PSG.scount + 8) + ld32(this_ + PSG.speriod + 8));
                    }
                    sample /= 1 << Fmgen_psg_h.oversampling;
                    PSG_StoreSample(dest, sample);
                    PSG_StoreSample(dest + 4, sample);
                    dest += 8;
                }
            }
        }
        leave(fp + 16);
    }
}
