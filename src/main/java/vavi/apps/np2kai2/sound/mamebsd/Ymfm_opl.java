// ported from np2kai: sound/mamebsd/ymfm_opl.cpp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.cxx.String_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.opdata_cache;
import vavi.apps.np2kai2.struct.opl_registers_base_1;
import vavi.apps.np2kai2.struct.opl_registers_base_1_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_2;
import vavi.apps.np2kai2.struct.opl_registers_base_2_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_3;
import vavi.apps.np2kai2.struct.opl_registers_base_3_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_4;
import vavi.apps.np2kai2.struct.opl_registers_base_4_operator_mapping;
import vavi.apps.np2kai2.struct.opll_base;
import vavi.apps.np2kai2.struct.opll_registers;
import vavi.apps.np2kai2.struct.opll_registers_operator_mapping;
import vavi.apps.np2kai2.struct.string;
import vavi.apps.np2kai2.struct.y8950;
import vavi.apps.np2kai2.struct.ym3526;
import vavi.apps.np2kai2.struct.ym3812;
import vavi.apps.np2kai2.struct.ymf262;
import vavi.apps.np2kai2.struct.ymf278b;
import vavi.apps.np2kai2.struct.ymf289b;
import vavi.apps.np2kai2.struct.ymfm_output_1;
import vavi.apps.np2kai2.struct.ymfm_output_2;
import vavi.apps.np2kai2.struct.ymfm_output_4;
import vavi.apps.np2kai2.struct.ymfm_output_6;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_opl.cpp
 */
@SuppressWarnings("unused")
public final class Ymfm_opl {

    private Ymfm_opl() {}

    public static final int ym2413_s_default_instruments = alloc(144, 4);
    public static final int ym2423_s_default_instruments = alloc(144, 4);
    public static final int ymf281_s_default_instruments = alloc(144, 4);
    public static final int ds1001_s_default_instruments = alloc(144, 4);
    public static final int vt_ymfm_engine_callbacks = alloc(16, 4);
    public static final int op_map_s_fixed_map = alloc(opl_registers_base_1_operator_mapping.SIZEOF, 4);
    public static final int op_map_s_fixed_map_2 = alloc(opl_registers_base_2_operator_mapping.SIZEOF, 4);
    public static final int op_map_s_fixed_map_2_3 = alloc(opl_registers_base_3_operator_mapping.SIZEOF, 4);
    public static final int vt_fm_engine_base_opl_registers_base_1 = alloc(16, 4);
    public static final int vt_fm_engine_base_opl_registers_base_2 = alloc(16, 4);
    public static final int vt_fm_engine_base_opl_registers_base_3 = alloc(16, 4);
    public static final int vt_fm_engine_base_opl_registers_base_4 = alloc(16, 4);
    public static final int vt_fm_engine_base_opll_registers = alloc(16, 4);
    public static final int opl_key_scale_atten_fnum_to_atten = alloc(16, 4);
    public static final int opl_clock_noise_and_lfo_pm_scale = alloc(8, 4);
    public static final int op_map_s_fixed_map_2_3_4 = alloc(opll_registers_operator_mapping.SIZEOF, 4);
    public static final int generate_s_mix_scale = alloc(16, 4);
    public static final int op_map_s_fixed_map_2_3_4_5 = alloc(opl_registers_base_4_operator_mapping.SIZEOF, 4);

    static final int s_0 = cstr("%2u.%02u freq=%04X fb=%u alg=%X mul=%X tl=%02X ksr=%u ns=%u ksl=%u adr=%X/%X/%X sl=%X sus=%u");
    static final int s_1 = cstr(" out=%c%c%c%c");
    static final int s_2 = cstr(" am=%u");
    static final int s_3 = cstr(" pm=%u");
    static final int s_4 = cstr(" wf=%u");
    static final int s_5 = cstr(" rhy=1");
    static final int s_6 = cstr(" 4op");
    static final int s_7 = cstr("%u.%02u freq=%04X inst=%X fb=%u mul=%X");
    static final int s_8 = cstr(" vol=%X");
    static final int s_9 = cstr(" tl=%02X");
    static final int s_10 = cstr(" ksr=%u ksl=%u adr=%X/%X/%X sl=%X sus=%u/%u");
    static final int s_11 = cstr(" am=1");
    static final int s_12 = cstr(" pm=1");
    static final int s_13 = cstr(" wf=1");
    static final int s_14 = cstr("Unexpected read from Y8950 data port %02X\n");
    static final int s_15 = cstr("Unexpected read from YMF262 offset %d\n");
    static final int s_16 = cstr("Unexpected read from YMF289B offset %d\n");
    static final int s_17 = cstr("Unexpected read from ymf278b offset %d\n");
    static final int s_18 = cstr("Unexpected write to ymf278b offset %d\n");

    /** initial values of the static data */
    public static void init_() {
        init8(ym2413_s_default_instruments,
                0x71, 0x61, 0x1E, 0x17, 0xEF, 0x7F, 0x00, 0x17, 0x13, 0x41, 0x1A, 0x0D, 0xF8, 0xF7, 0x23, 0x13,
                0x13, 0x01, 0x99, 0x00, 0xF2, 0xC4, 0x11, 0x23, 0x31, 0x61, 0x0E, 0x07, 0x98, 0x64, 0x70, 0x27,
                0x22, 0x21, 0x1E, 0x06, 0xBF, 0x76, 0x00, 0x28, 0x31, 0x22, 0x16, 0x05, 0xE0, 0x71, 0x0F, 0x18,
                0x21, 0x61, 0x1D, 0x07, 0x82, 0x8F, 0x10, 0x07, 0x23, 0x21, 0x2D, 0x14, 0xFF, 0x7F, 0x00, 0x07,
                0x41, 0x61, 0x1B, 0x06, 0x64, 0x65, 0x10, 0x17, 0x61, 0x61, 0x0B, 0x18, 0x85, 0xFF, 0x81, 0x07,
                0x13, 0x01, 0x83, 0x11, 0xFA, 0xE4, 0x10, 0x04, 0x17, 0x81, 0x23, 0x07, 0xF8, 0xF8, 0x22, 0x12,
                0x61, 0x50, 0x0C, 0x05, 0xF2, 0xF5, 0x29, 0x42, 0x01, 0x01, 0x54, 0x03, 0xC3, 0x92, 0x03, 0x02,
                0x41, 0x41, 0x89, 0x03, 0xF1, 0xE5, 0x11, 0x13, 0x01, 0x01, 0x18, 0x0F, 0xDF, 0xF8, 0x6A, 0x6D,
                0x01, 0x01, 0x00, 0x00, 0xC8, 0xD8, 0xA7, 0x48, 0x05, 0x01, 0x00, 0x00, 0xF8, 0xAA, 0x59, 0x55);
        init8(ym2423_s_default_instruments,
                0x61, 0x61, 0x1B, 0x07, 0x94, 0x5F, 0x10, 0x06, 0x93, 0xB1, 0x51, 0x04, 0xF3, 0xF2, 0x70, 0xFB,
                0x41, 0x21, 0x11, 0x85, 0xF2, 0xF2, 0x70, 0x75, 0x93, 0xB2, 0x28, 0x07, 0xF3, 0xF2, 0x70, 0xB4,
                0x72, 0x31, 0x97, 0x05, 0x51, 0x6F, 0x60, 0x09, 0x13, 0x30, 0x18, 0x06, 0xF7, 0xF4, 0x50, 0x85,
                0x51, 0x31, 0x1C, 0x07, 0x51, 0x71, 0x20, 0x26, 0x41, 0xF4, 0x1B, 0x07, 0x74, 0x34, 0x00, 0x06,
                0x50, 0x30, 0x4D, 0x03, 0x42, 0x65, 0x20, 0x06, 0x40, 0x20, 0x10, 0x85, 0xF3, 0xF5, 0x20, 0x04,
                0x61, 0x61, 0x1B, 0x07, 0xC5, 0x96, 0xF3, 0xF6, 0xF9, 0xF1, 0xDC, 0x00, 0xF5, 0xF3, 0x77, 0xF2,
                0x60, 0xA2, 0x91, 0x03, 0x94, 0xC1, 0xF7, 0xF7, 0x30, 0x30, 0x17, 0x06, 0xF3, 0xF1, 0xB7, 0xFC,
                0x31, 0x36, 0x0D, 0x05, 0xF2, 0xF4, 0x27, 0x9C, 0x01, 0x01, 0x18, 0x0F, 0xDF, 0xF8, 0x6A, 0x6D,
                0x01, 0x01, 0x00, 0x00, 0xC8, 0xD8, 0xA7, 0x48, 0x05, 0x01, 0x00, 0x00, 0xF8, 0xAA, 0x59, 0x55);
        init8(ymf281_s_default_instruments,
                0x72, 0x21, 0x1A, 0x07, 0xF6, 0x64, 0x01, 0x16, 0x00, 0x10, 0x45, 0x00, 0xF6, 0x83, 0x73, 0x63,
                0x13, 0x01, 0x96, 0x00, 0xF1, 0xF4, 0x31, 0x23, 0x71, 0x21, 0x0B, 0x0F, 0xF9, 0x64, 0x70, 0x17,
                0x02, 0x21, 0x1E, 0x06, 0xF9, 0x76, 0x00, 0x28, 0x00, 0x61, 0x82, 0x0E, 0xF9, 0x61, 0x20, 0x27,
                0x21, 0x61, 0x1B, 0x07, 0x84, 0x8F, 0x10, 0x07, 0x37, 0x32, 0xCA, 0x02, 0x66, 0x64, 0x47, 0x29,
                0x41, 0x41, 0x07, 0x03, 0xF5, 0x70, 0x51, 0xF5, 0x36, 0x01, 0x5E, 0x07, 0xF2, 0xF3, 0xF7, 0xF7,
                0x00, 0x00, 0x18, 0x06, 0xC5, 0xF3, 0x20, 0xF2, 0x17, 0x81, 0x25, 0x07, 0xF7, 0xF3, 0x21, 0xF7,
                0x35, 0x64, 0x00, 0x00, 0xFF, 0xF3, 0x77, 0xF5, 0x11, 0x31, 0x00, 0x07, 0xDD, 0xF3, 0xFF, 0xFB,
                0x3A, 0x21, 0x00, 0x07, 0x95, 0x84, 0x0F, 0xF5, 0x01, 0x01, 0x18, 0x0F, 0xDF, 0xF8, 0x6A, 0x6D,
                0x01, 0x01, 0x00, 0x00, 0xC8, 0xD8, 0xA7, 0x48, 0x05, 0x01, 0x00, 0x00, 0xF8, 0xAA, 0x59, 0x55);
        init8(ds1001_s_default_instruments,
                0x03, 0x21, 0x05, 0x06, 0xC8, 0x81, 0x42, 0x27, 0x13, 0x41, 0x14, 0x0D, 0xF8, 0xF7, 0x23, 0x12,
                0x31, 0x11, 0x08, 0x08, 0xFA, 0xC2, 0x28, 0x22, 0x31, 0x61, 0x0C, 0x07, 0xF8, 0x64, 0x60, 0x27,
                0x22, 0x21, 0x1E, 0x06, 0xFF, 0x76, 0x00, 0x28, 0x02, 0x01, 0x05, 0x00, 0xAC, 0xF2, 0x03, 0x02,
                0x21, 0x61, 0x1D, 0x07, 0x82, 0x8F, 0x10, 0x07, 0x23, 0x21, 0x22, 0x17, 0xFF, 0x73, 0x00, 0x17,
                0x15, 0x11, 0x25, 0x00, 0x41, 0x71, 0x00, 0xF1, 0x95, 0x01, 0x10, 0x0F, 0xB8, 0xAA, 0x50, 0x02,
                0x17, 0xC1, 0x5E, 0x07, 0xFA, 0xF8, 0x22, 0x12, 0x71, 0x23, 0x11, 0x06, 0x65, 0x74, 0x10, 0x16,
                0x01, 0x02, 0xD3, 0x05, 0xF3, 0x92, 0x83, 0xF2, 0x61, 0x63, 0x0C, 0x00, 0xA4, 0xFF, 0x30, 0x06,
                0x21, 0x62, 0x0D, 0x00, 0xA1, 0xFF, 0x50, 0x08, 0x01, 0x01, 0x18, 0x0F, 0xDF, 0xF8, 0x6A, 0x6D,
                0x01, 0x01, 0x00, 0x00, 0xC8, 0xD8, 0xA7, 0x48, 0x05, 0x01, 0x00, 0x00, 0xF8, 0xAA, 0x59, 0x55);
        init32(vt_ymfm_engine_callbacks, Ymfm_h.fp_ymfm_engine_callbacks_dymfm_engine_callbacks, 0, 0, 0);
        init32(op_map_s_fixed_map + opl_registers_base_1_operator_mapping.chan, Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
        init32(op_map_s_fixed_map_2 + opl_registers_base_2_operator_mapping.chan, Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
        init32(op_map_s_fixed_map_2_3 + opl_registers_base_3_operator_mapping.chan, Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
        init32(vt_fm_engine_base_opl_registers_base_1, Ymfm_fm_h.fp_fm_engine_base_opl_registers_base_1_dfm_engine_base, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_1_engine_timer_expired, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_1_engine_check_interrupts, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_1_engine_mode_write);
        init32(vt_fm_engine_base_opl_registers_base_2, Ymfm_fm_h.fp_fm_engine_base_opl_registers_base_2_dfm_engine_base, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_2_engine_timer_expired, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_2_engine_check_interrupts, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_2_engine_mode_write);
        init32(vt_fm_engine_base_opl_registers_base_3, Ymfm_fm_h.fp_fm_engine_base_opl_registers_base_3_dfm_engine_base, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_3_engine_timer_expired, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_3_engine_check_interrupts, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_3_engine_mode_write);
        init32(vt_fm_engine_base_opl_registers_base_4, Ymfm_fm_h.fp_fm_engine_base_opl_registers_base_4_dfm_engine_base, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_4_engine_timer_expired, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_4_engine_check_interrupts, Ymfm_fm_ipp.fp_fm_engine_base_opl_registers_base_4_engine_mode_write);
        init32(vt_fm_engine_base_opll_registers, Ymfm_fm_h.fp_fm_engine_base_opll_registers_dfm_engine_base, Ymfm_fm_ipp.fp_fm_engine_base_opll_registers_engine_timer_expired, Ymfm_fm_ipp.fp_fm_engine_base_opll_registers_engine_check_interrupts, Ymfm_fm_ipp.fp_fm_engine_base_opll_registers_engine_mode_write);
        init8(opl_key_scale_atten_fnum_to_atten, 0, 24, 32, 37, 40, 43, 45, 47, 48, 50, 51, 52, 53, 54, 55, 56);
        init8(opl_clock_noise_and_lfo_pm_scale, 8, 4, 0, -4, -8, -4, 0, 4);
        init32(op_map_s_fixed_map_2_3_4 + opll_registers_operator_mapping.chan, Ymfm_fm_h.fm_registers_base_operator_list(0, 1, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(2, 3, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(4, 5, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(6, 7, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(8, 9, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(10, 11, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(12, 13, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(14, 15, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(16, 17, 0xff, 0xff));
        init16(generate_s_mix_scale, 0x7fa, 0x5a4, 0x3fd, 0x2d2, 0x1fe, 0x169, 0xff);
        init32(op_map_s_fixed_map_2_3_4_5 + opl_registers_base_4_operator_mapping.chan, Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff), Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
    }

    public static void opl_registers_base_1_opl_registers_base(int this_) {
        final int fp = enter(16);
        Ymfm_fm_h.fm_registers_base_fm_registers_base(this_);
        st16(this_ + opl_registers_base_1.m_lfo_am_counter, 0);
        st16(this_ + opl_registers_base_1.m_lfo_pm_counter, 0);
        st32(this_ + opl_registers_base_1.m_noise_lfsr, 1);
        st8(this_ + opl_registers_base_1.m_lfo_am, 0);
        // create these pointers to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int wf0 = this_ + opl_registers_base_1.m_waveform;
        int wf1 = this_ + opl_registers_base_1.m_waveform;
        int wf2 = this_ + opl_registers_base_1.m_waveform;
        int wf3 = this_ + opl_registers_base_1.m_waveform;
        int wf4 = this_ + opl_registers_base_1.m_waveform;
        int wf5 = this_ + opl_registers_base_1.m_waveform;
        int wf6 = this_ + opl_registers_base_1.m_waveform;
        int wf7 = this_ + opl_registers_base_1.m_waveform;
        // create the waveforms
        for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
            st16(wf0 + index * 2, (Ymfm_fm_ipp.abs_sin_attenuation(index) | Ymfm_h.bitfield(index, 9, 1) << 15) & 0xffff);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_1_WAVEFORMS, 4) >= 0) {
            final int zeroval_p = fp + 0;
            st16(zeroval_p, ldu16(wf0));
            for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
                st16(wf1 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2));
                st16(wf2 + index * 2, ldu16(wf0 + index * 2) & 0x7fff);
                st16(wf3 + index * 2, Ymfm_h.bitfield(index, 8, 1) != 0 ? ldu16(zeroval_p) : ldu16(wf0 + index * 2) & 0x7fff);
                if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_1_WAVEFORMS, 8) >= 0) {
                    st16(wf4 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2 * 2));
                    st16(wf5 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + (index * 2 & 0x1ff) * 2));
                    st16(wf6 + index * 2, Ymfm_h.bitfield(index, 9, 1) << 15 & 0xffff);
                    st16(wf7 + index * 2, (Ymfm_h.bitfield(index, 9, 1) != 0 ? index ^ 0x13ff : index) << 3 & 0xffff);
                }
            }
        }
        // OPL3/OPL4 have dynamic operators, so initialize the fourop_enable value here
        // since operator_map() is called right away, prior to reset()
        if (1 > 2) {
            st8(this_ + opl_registers_base_1.m_regdata + 4, 0);
        }
        leave(fp + 16);
    }

    public static int opl_registers_base_1_opl_registers_base_new(int this_) {
        opl_registers_base_1_opl_registers_base(this_);
        return this_;
    }

    public static void opl_registers_base_1_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + opl_registers_base_1.m_regdata, ld32(Ymfm_opl_h.opl_registers_base_1_REGISTERS), st32a(fp + 0, 0));
        leave(fp + 16);
    }

    public static void opl_registers_base_1_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_1.m_lfo_am_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_1.m_lfo_pm_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + opl_registers_base_1.m_lfo_am);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + opl_registers_base_1.m_noise_lfsr);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_256(state, this_ + opl_registers_base_1.m_regdata);
    }

    public static void opl_registers_base_1_operator_map(int this_, int dest) {
        if (1 <= 2) {
            // OPL/OPL2 has a fixed map, all 2 operators
            copy(dest, op_map_s_fixed_map, opl_registers_base_1_operator_mapping.SIZEOF);
        } else {
            // OPL3/OPL4 can be configured for 2 or 4 operators
            int fourop = Ymfm_opl_h.opl_registers_base_1_fourop_enable(this_);
            st32(dest + opl_registers_base_1_operator_mapping.chan, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 6, 9) : Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 4, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 7, 10) : Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 8, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 8, 11) : Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 12, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 16, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 20, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 24, Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 28, Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 32, Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 36, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 24, 27) : Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 40, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 25, 28) : Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 44, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 26, 29) : Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 48, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(24, 27, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 52, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(25, 28, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 56, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(26, 29, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 60, Ymfm_fm_h.fm_registers_base_operator_list(30, 33, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 64, Ymfm_fm_h.fm_registers_base_operator_list(31, 34, 0xff, 0xff));
            st32(dest + opl_registers_base_1_operator_mapping.chan + 68, Ymfm_fm_h.fm_registers_base_operator_list(32, 35, 0xff, 0xff));
        }
    }

    public static int opl_registers_base_1_write(int this_, int index, int data, int channel, int opmask) {
        // writes to the mode register with high bit set ignore the low bits
        if (index == Ymfm_opl_h.opl_registers_base_1_REG_MODE && Ymfm_h.bitfield(data, 7, 1) != 0) {
            st8(this_ + opl_registers_base_1.m_regdata + index, ldu8(this_ + opl_registers_base_1.m_regdata + index) | 0x80);
        } else {
            st8(this_ + opl_registers_base_1.m_regdata + index, data);
        }
        // handle writes to the rhythm keyons
        if (index == 0xbd) {
            st32(channel, Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL);
            st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? Ymfm_h.bitfield(data, 0, 5) : 0);
            return 1;
        }
        // handle writes to the channel keyons
        if ((index & 0xf0) == 0xb0) {
            st32(channel, index & 0x0f);
            if (Integer.compareUnsigned(ld32(channel), 9) < 0) {
                if (false) {
                    st32(channel, ld32(channel) + 9 * Ymfm_h.bitfield(index, 8, 1));
                }
                st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? 15 : 0);
                return 1;
            }
        }
        return 0;
    }

    public static int opl_registers_base_1_clock_noise_and_lfo(int this_) {
        return opl_clock_noise_and_lfo(this_ + opl_registers_base_1.m_noise_lfsr, this_ + opl_registers_base_1.m_lfo_am_counter, this_ + opl_registers_base_1.m_lfo_pm_counter, this_ + opl_registers_base_1.m_lfo_am, Ymfm_opl_h.opl_registers_base_1_lfo_am_depth(this_), Ymfm_opl_h.opl_registers_base_1_lfo_pm_depth(this_));
    }

    public static void opl_registers_base_1_cache_operator_data(int this_, int choffs, int opoffs, int cache) {
        // set up the easy stuff
        st32(cache + opdata_cache.waveform, this_ + opl_registers_base_1.m_waveform + Integer.remainderUnsigned(Ymfm_opl_h.opl_registers_base_1_op_waveform(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_WAVEFORMS) * 2048);
        // get frequency from the channel
        int block_freq = ld32(st32a(cache + opdata_cache.block_freq, Ymfm_opl_h.opl_registers_base_1_ch_block_freq(this_, choffs)));
        // compute the keycode: block_freq is:
        // 111  |
        // 21098|76543210
        // BBBFF|FFFFFFFF
        // ^^^??
        // the 4-bit keycode uses the top 3 bits plus one of the next two bits
        int keycode = Ymfm_h.bitfield(block_freq, 10, 3) << 1;
        // lowest bit is determined by note_select(); note that it is
        // actually reversed from what the manual says, however
        keycode |= Ymfm_h.bitfield(block_freq, 9 - Ymfm_opl_h.opl_registers_base_1_note_select(this_), 1);
        // no detune adjustment on OPL
        st32(cache + opdata_cache.detune, 0);
        // multiple value, as an x.1 value (0 means 0.5)
        // replace the low bit with a table lookup to give 0,1,2,3,4,5,6,7,8,9,10,10,12,12,15,15
        int multiple = Ymfm_opl_h.opl_registers_base_1_op_multiple(this_, opoffs);
        st32(cache + opdata_cache.multiple, (multiple & 0xe | Ymfm_h.bitfield(0xc2aa, multiple, 1)) * 2);
        if (ld32(cache + opdata_cache.multiple) == 0) {
            st32(cache + opdata_cache.multiple, 1);
        }
        // phase step, or PHASE_STEP_DYNAMIC if PM is active; this depends on block_freq, detune,
        // and multiple, so compute it after we've done those
        if (Ymfm_opl_h.opl_registers_base_1_op_lfo_pm_enable(this_, opoffs) == 0) {
            st32(cache + opdata_cache.phase_step, opl_registers_base_1_compute_phase_step(this_, choffs, opoffs, cache, 0));
        } else {
            st32(cache + opdata_cache.phase_step, Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC);
        }
        // total level, scaled by 8
        st32(cache + opdata_cache.total_level, Ymfm_opl_h.opl_registers_base_1_op_total_level(this_, opoffs) << 3);
        // pre-add key scale level
        int ksl = Ymfm_opl_h.opl_registers_base_1_op_ksl(this_, opoffs);
        if (ksl != 0) {
            st32(cache + opdata_cache.total_level, ld32(cache + opdata_cache.total_level) + (opl_key_scale_atten(Ymfm_h.bitfield(block_freq, 10, 3), Ymfm_h.bitfield(block_freq, 6, 4)) << ksl));
        }
        // 4-bit sustain level, but 15 means 31 so effectively 5 bits
        st32(cache + opdata_cache.eg_sustain, Ymfm_opl_h.opl_registers_base_1_op_sustain_level(this_, opoffs));
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) | ld32(cache + opdata_cache.eg_sustain) + 1 & 0x10);
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) << 5);
        // determine KSR adjustment for enevlope rates
        int ksrval = keycode >>> 2 * (Ymfm_opl_h.opl_registers_base_1_op_ksr(this_, opoffs) ^ 1);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_1_op_attack_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_DECAY, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_1_op_decay_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_SUSTAIN, (Ymfm_opl_h.opl_registers_base_1_op_eg_sustain(this_, opoffs) != 0 ? 0 : Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_1_op_release_rate(this_, opoffs) * 4, ksrval)) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_RELEASE, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_1_op_release_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate, 0x3f);
    }

    public static int opl_registers_base_1_compute_phase_step(int this_, int choffs, int opoffs, int cache, int lfo_raw_pm) {
        return opl_compute_phase_step(ld32(cache + opdata_cache.block_freq), ld32(cache + opdata_cache.multiple), Ymfm_opl_h.opl_registers_base_1_op_lfo_pm_enable(this_, opoffs) != 0 ? lfo_raw_pm : 0);
    }

    public static int opl_registers_base_1_log_keyon(int this_, int choffs, int opoffs, int ret_) {
        final int fp = enter(560);
        int chnum = (choffs & 15) + 9 * Ymfm_h.bitfield(choffs, 8, 1);
        int opnum = (opoffs & 31) - 2 * ((opoffs & 31) / 8) + 18 * Ymfm_h.bitfield(opoffs, 8, 1);
        final int buffer = fp + 0;
        int end = 0;
        end += Libc.snprintf(buffer + end, 256 - end, s_0, va(chnum, opnum, Ymfm_opl_h.opl_registers_base_1_ch_block_freq(this_, choffs), Ymfm_opl_h.opl_registers_base_1_ch_feedback(this_, choffs), Ymfm_opl_h.opl_registers_base_1_ch_algorithm(this_, choffs), Ymfm_opl_h.opl_registers_base_1_op_multiple(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_total_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_ksr(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_note_select(this_), Ymfm_opl_h.opl_registers_base_1_op_ksl(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_attack_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_decay_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_release_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_sustain_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_1_op_eg_sustain(this_, opoffs)));
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_1_OUTPUTS, 1) > 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_1, va(Ymfm_opl_h.opl_registers_base_1_ch_output_0(this_, choffs) != 0 ? 'L' : '-', Ymfm_opl_h.opl_registers_base_1_ch_output_1(this_, choffs) != 0 ? 'R' : '-', Ymfm_opl_h.opl_registers_base_1_ch_output_2(this_, choffs) != 0 ? '0' : '-', Ymfm_opl_h.opl_registers_base_1_ch_output_3(this_, choffs) != 0 ? '1' : '-'));
        }
        if (Ymfm_opl_h.opl_registers_base_1_op_lfo_am_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_2, va(Ymfm_opl_h.opl_registers_base_1_lfo_am_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_1_op_lfo_pm_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_3, va(Ymfm_opl_h.opl_registers_base_1_lfo_pm_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_1_waveform_enable(this_) != 0 && Ymfm_opl_h.opl_registers_base_1_op_waveform(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_4, va(Ymfm_opl_h.opl_registers_base_1_op_waveform(this_, opoffs)));
        }
        if (Ymfm_opl_h.opl_registers_base_1_is_rhythm(this_, choffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_5, 0);
        }
        if (false) {
            final int map = fp + 256;
            Ymfm_opl_h.opl_registers_base_1_operator_mapping_operator_mapping(map);
            opl_registers_base_1_operator_map(this_, map);
            if (Ymfm_h.bitfield(ld32(map + opl_registers_base_1_operator_mapping.chan + chnum * 4), 16, 8) != 0xff) {
                end += Libc.snprintf(buffer + end, 256 - end, s_6, 0);
            }
        }
        String_std.string_string(fp + 292, buffer);
        copy(ret_, fp + 292, string.SIZEOF);
        leave(fp + 560);
        return ret_;
    }

    public static void opl_registers_base_2_opl_registers_base(int this_) {
        final int fp = enter(16);
        Ymfm_fm_h.fm_registers_base_fm_registers_base(this_);
        st16(this_ + opl_registers_base_2.m_lfo_am_counter, 0);
        st16(this_ + opl_registers_base_2.m_lfo_pm_counter, 0);
        st32(this_ + opl_registers_base_2.m_noise_lfsr, 1);
        st8(this_ + opl_registers_base_2.m_lfo_am, 0);
        // create these pointers to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int wf0 = this_ + opl_registers_base_2.m_waveform;
        int wf1 = this_ + opl_registers_base_2.m_waveform + 2048;
        int wf2 = this_ + opl_registers_base_2.m_waveform + 4096;
        int wf3 = this_ + opl_registers_base_2.m_waveform + 6144;
        int wf4 = this_ + opl_registers_base_2.m_waveform;
        int wf5 = this_ + opl_registers_base_2.m_waveform + 2048;
        int wf6 = this_ + opl_registers_base_2.m_waveform + 4096;
        int wf7 = this_ + opl_registers_base_2.m_waveform + 6144;
        // create the waveforms
        for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
            st16(wf0 + index * 2, (Ymfm_fm_ipp.abs_sin_attenuation(index) | Ymfm_h.bitfield(index, 9, 1) << 15) & 0xffff);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_2_WAVEFORMS, 4) >= 0) {
            final int zeroval_p = fp + 0;
            st16(zeroval_p, ldu16(wf0));
            for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
                st16(wf1 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2));
                st16(wf2 + index * 2, ldu16(wf0 + index * 2) & 0x7fff);
                st16(wf3 + index * 2, Ymfm_h.bitfield(index, 8, 1) != 0 ? ldu16(zeroval_p) : ldu16(wf0 + index * 2) & 0x7fff);
                if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_2_WAVEFORMS, 8) >= 0) {
                    st16(wf4 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2 * 2));
                    st16(wf5 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + (index * 2 & 0x1ff) * 2));
                    st16(wf6 + index * 2, Ymfm_h.bitfield(index, 9, 1) << 15 & 0xffff);
                    st16(wf7 + index * 2, (Ymfm_h.bitfield(index, 9, 1) != 0 ? index ^ 0x13ff : index) << 3 & 0xffff);
                }
            }
        }
        // OPL3/OPL4 have dynamic operators, so initialize the fourop_enable value here
        // since operator_map() is called right away, prior to reset()
        if (2 > 2) {
            st8(this_ + opl_registers_base_2.m_regdata + 4, 0);
        }
        leave(fp + 16);
    }

    public static int opl_registers_base_2_opl_registers_base_new(int this_) {
        opl_registers_base_2_opl_registers_base(this_);
        return this_;
    }

    public static void opl_registers_base_2_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + opl_registers_base_2.m_regdata, ld32(Ymfm_opl_h.opl_registers_base_2_REGISTERS), st32a(fp + 0, 0));
        leave(fp + 16);
    }

    public static void opl_registers_base_2_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_2.m_lfo_am_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_2.m_lfo_pm_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + opl_registers_base_2.m_lfo_am);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + opl_registers_base_2.m_noise_lfsr);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_256(state, this_ + opl_registers_base_2.m_regdata);
    }

    public static void opl_registers_base_2_operator_map(int this_, int dest) {
        if (2 <= 2) {
            // OPL/OPL2 has a fixed map, all 2 operators
            copy(dest, op_map_s_fixed_map_2, opl_registers_base_2_operator_mapping.SIZEOF);
        } else {
            // OPL3/OPL4 can be configured for 2 or 4 operators
            int fourop = Ymfm_opl_h.opl_registers_base_2_fourop_enable(this_);
            st32(dest + opl_registers_base_2_operator_mapping.chan, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 6, 9) : Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 4, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 7, 10) : Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 8, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 8, 11) : Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 12, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 16, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 20, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 24, Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 28, Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 32, Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 36, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 24, 27) : Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 40, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 25, 28) : Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 44, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 26, 29) : Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 48, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(24, 27, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 52, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(25, 28, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 56, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(26, 29, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 60, Ymfm_fm_h.fm_registers_base_operator_list(30, 33, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 64, Ymfm_fm_h.fm_registers_base_operator_list(31, 34, 0xff, 0xff));
            st32(dest + opl_registers_base_2_operator_mapping.chan + 68, Ymfm_fm_h.fm_registers_base_operator_list(32, 35, 0xff, 0xff));
        }
    }

    public static int opl_registers_base_2_write(int this_, int index, int data, int channel, int opmask) {
        // writes to the mode register with high bit set ignore the low bits
        if (index == Ymfm_opl_h.opl_registers_base_2_REG_MODE && Ymfm_h.bitfield(data, 7, 1) != 0) {
            st8(this_ + opl_registers_base_2.m_regdata + index, ldu8(this_ + opl_registers_base_2.m_regdata + index) | 0x80);
        } else {
            st8(this_ + opl_registers_base_2.m_regdata + index, data);
        }
        // handle writes to the rhythm keyons
        if (index == 0xbd) {
            st32(channel, Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL);
            st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? Ymfm_h.bitfield(data, 0, 5) : 0);
            return 1;
        }
        // handle writes to the channel keyons
        if ((index & 0xf0) == 0xb0) {
            st32(channel, index & 0x0f);
            if (Integer.compareUnsigned(ld32(channel), 9) < 0) {
                if (false) {
                    st32(channel, ld32(channel) + 9 * Ymfm_h.bitfield(index, 8, 1));
                }
                st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? 15 : 0);
                return 1;
            }
        }
        return 0;
    }

    public static int opl_registers_base_2_clock_noise_and_lfo(int this_) {
        return opl_clock_noise_and_lfo(this_ + opl_registers_base_2.m_noise_lfsr, this_ + opl_registers_base_2.m_lfo_am_counter, this_ + opl_registers_base_2.m_lfo_pm_counter, this_ + opl_registers_base_2.m_lfo_am, Ymfm_opl_h.opl_registers_base_2_lfo_am_depth(this_), Ymfm_opl_h.opl_registers_base_2_lfo_pm_depth(this_));
    }

    public static void opl_registers_base_2_cache_operator_data(int this_, int choffs, int opoffs, int cache) {
        // set up the easy stuff
        st32(cache + opdata_cache.waveform, this_ + opl_registers_base_2.m_waveform + Integer.remainderUnsigned(Ymfm_opl_h.opl_registers_base_2_op_waveform(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_WAVEFORMS) * 2048);
        // get frequency from the channel
        int block_freq = ld32(st32a(cache + opdata_cache.block_freq, Ymfm_opl_h.opl_registers_base_2_ch_block_freq(this_, choffs)));
        // compute the keycode: block_freq is:
        // 111  |
        // 21098|76543210
        // BBBFF|FFFFFFFF
        // ^^^??
        // the 4-bit keycode uses the top 3 bits plus one of the next two bits
        int keycode = Ymfm_h.bitfield(block_freq, 10, 3) << 1;
        // lowest bit is determined by note_select(); note that it is
        // actually reversed from what the manual says, however
        keycode |= Ymfm_h.bitfield(block_freq, 9 - Ymfm_opl_h.opl_registers_base_2_note_select(this_), 1);
        // no detune adjustment on OPL
        st32(cache + opdata_cache.detune, 0);
        // multiple value, as an x.1 value (0 means 0.5)
        // replace the low bit with a table lookup to give 0,1,2,3,4,5,6,7,8,9,10,10,12,12,15,15
        int multiple = Ymfm_opl_h.opl_registers_base_2_op_multiple(this_, opoffs);
        st32(cache + opdata_cache.multiple, (multiple & 0xe | Ymfm_h.bitfield(0xc2aa, multiple, 1)) * 2);
        if (ld32(cache + opdata_cache.multiple) == 0) {
            st32(cache + opdata_cache.multiple, 1);
        }
        // phase step, or PHASE_STEP_DYNAMIC if PM is active; this depends on block_freq, detune,
        // and multiple, so compute it after we've done those
        if (Ymfm_opl_h.opl_registers_base_2_op_lfo_pm_enable(this_, opoffs) == 0) {
            st32(cache + opdata_cache.phase_step, opl_registers_base_2_compute_phase_step(this_, choffs, opoffs, cache, 0));
        } else {
            st32(cache + opdata_cache.phase_step, Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC);
        }
        // total level, scaled by 8
        st32(cache + opdata_cache.total_level, Ymfm_opl_h.opl_registers_base_2_op_total_level(this_, opoffs) << 3);
        // pre-add key scale level
        int ksl = Ymfm_opl_h.opl_registers_base_2_op_ksl(this_, opoffs);
        if (ksl != 0) {
            st32(cache + opdata_cache.total_level, ld32(cache + opdata_cache.total_level) + (opl_key_scale_atten(Ymfm_h.bitfield(block_freq, 10, 3), Ymfm_h.bitfield(block_freq, 6, 4)) << ksl));
        }
        // 4-bit sustain level, but 15 means 31 so effectively 5 bits
        st32(cache + opdata_cache.eg_sustain, Ymfm_opl_h.opl_registers_base_2_op_sustain_level(this_, opoffs));
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) | ld32(cache + opdata_cache.eg_sustain) + 1 & 0x10);
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) << 5);
        // determine KSR adjustment for enevlope rates
        int ksrval = keycode >>> 2 * (Ymfm_opl_h.opl_registers_base_2_op_ksr(this_, opoffs) ^ 1);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_2_op_attack_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_DECAY, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_2_op_decay_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_SUSTAIN, (Ymfm_opl_h.opl_registers_base_2_op_eg_sustain(this_, opoffs) != 0 ? 0 : Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_2_op_release_rate(this_, opoffs) * 4, ksrval)) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_RELEASE, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_2_op_release_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate, 0x3f);
    }

    public static int opl_registers_base_2_compute_phase_step(int this_, int choffs, int opoffs, int cache, int lfo_raw_pm) {
        return opl_compute_phase_step(ld32(cache + opdata_cache.block_freq), ld32(cache + opdata_cache.multiple), Ymfm_opl_h.opl_registers_base_2_op_lfo_pm_enable(this_, opoffs) != 0 ? lfo_raw_pm : 0);
    }

    public static int opl_registers_base_2_log_keyon(int this_, int choffs, int opoffs, int ret_) {
        final int fp = enter(560);
        int chnum = (choffs & 15) + 9 * Ymfm_h.bitfield(choffs, 8, 1);
        int opnum = (opoffs & 31) - 2 * ((opoffs & 31) / 8) + 18 * Ymfm_h.bitfield(opoffs, 8, 1);
        final int buffer = fp + 0;
        int end = 0;
        end += Libc.snprintf(buffer + end, 256 - end, s_0, va(chnum, opnum, Ymfm_opl_h.opl_registers_base_2_ch_block_freq(this_, choffs), Ymfm_opl_h.opl_registers_base_2_ch_feedback(this_, choffs), Ymfm_opl_h.opl_registers_base_2_ch_algorithm(this_, choffs), Ymfm_opl_h.opl_registers_base_2_op_multiple(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_total_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_ksr(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_note_select(this_), Ymfm_opl_h.opl_registers_base_2_op_ksl(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_attack_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_decay_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_release_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_sustain_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_2_op_eg_sustain(this_, opoffs)));
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_2_OUTPUTS, 1) > 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_1, va(Ymfm_opl_h.opl_registers_base_2_ch_output_0(this_, choffs) != 0 ? 'L' : '-', Ymfm_opl_h.opl_registers_base_2_ch_output_1(this_, choffs) != 0 ? 'R' : '-', Ymfm_opl_h.opl_registers_base_2_ch_output_2(this_, choffs) != 0 ? '0' : '-', Ymfm_opl_h.opl_registers_base_2_ch_output_3(this_, choffs) != 0 ? '1' : '-'));
        }
        if (Ymfm_opl_h.opl_registers_base_2_op_lfo_am_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_2, va(Ymfm_opl_h.opl_registers_base_2_lfo_am_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_2_op_lfo_pm_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_3, va(Ymfm_opl_h.opl_registers_base_2_lfo_pm_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_2_waveform_enable(this_) != 0 && Ymfm_opl_h.opl_registers_base_2_op_waveform(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_4, va(Ymfm_opl_h.opl_registers_base_2_op_waveform(this_, opoffs)));
        }
        if (Ymfm_opl_h.opl_registers_base_2_is_rhythm(this_, choffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_5, 0);
        }
        if (false) {
            final int map = fp + 256;
            Ymfm_opl_h.opl_registers_base_2_operator_mapping_operator_mapping(map);
            opl_registers_base_2_operator_map(this_, map);
            if (Ymfm_h.bitfield(ld32(map + opl_registers_base_2_operator_mapping.chan + chnum * 4), 16, 8) != 0xff) {
                end += Libc.snprintf(buffer + end, 256 - end, s_6, 0);
            }
        }
        String_std.string_string(fp + 292, buffer);
        copy(ret_, fp + 292, string.SIZEOF);
        leave(fp + 560);
        return ret_;
    }

    public static void opl_registers_base_3_opl_registers_base(int this_) {
        final int fp = enter(16);
        Ymfm_fm_h.fm_registers_base_fm_registers_base(this_);
        st16(this_ + opl_registers_base_3.m_lfo_am_counter, 0);
        st16(this_ + opl_registers_base_3.m_lfo_pm_counter, 0);
        st32(this_ + opl_registers_base_3.m_noise_lfsr, 1);
        st8(this_ + opl_registers_base_3.m_lfo_am, 0);
        // create these pointers to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int wf0 = this_ + opl_registers_base_3.m_waveform;
        int wf1 = this_ + opl_registers_base_3.m_waveform + 2048;
        int wf2 = this_ + opl_registers_base_3.m_waveform + 4096;
        int wf3 = this_ + opl_registers_base_3.m_waveform + 6144;
        int wf4 = this_ + opl_registers_base_3.m_waveform + 8192;
        int wf5 = this_ + opl_registers_base_3.m_waveform + 10240;
        int wf6 = this_ + opl_registers_base_3.m_waveform + 12288;
        int wf7 = this_ + opl_registers_base_3.m_waveform + 14336;
        // create the waveforms
        for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
            st16(wf0 + index * 2, (Ymfm_fm_ipp.abs_sin_attenuation(index) | Ymfm_h.bitfield(index, 9, 1) << 15) & 0xffff);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_3_WAVEFORMS, 4) >= 0) {
            final int zeroval_p = fp + 0;
            st16(zeroval_p, ldu16(wf0));
            for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
                st16(wf1 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2));
                st16(wf2 + index * 2, ldu16(wf0 + index * 2) & 0x7fff);
                st16(wf3 + index * 2, Ymfm_h.bitfield(index, 8, 1) != 0 ? ldu16(zeroval_p) : ldu16(wf0 + index * 2) & 0x7fff);
                if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_3_WAVEFORMS, 8) >= 0) {
                    st16(wf4 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2 * 2));
                    st16(wf5 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + (index * 2 & 0x1ff) * 2));
                    st16(wf6 + index * 2, Ymfm_h.bitfield(index, 9, 1) << 15 & 0xffff);
                    st16(wf7 + index * 2, (Ymfm_h.bitfield(index, 9, 1) != 0 ? index ^ 0x13ff : index) << 3 & 0xffff);
                }
            }
        }
        // OPL3/OPL4 have dynamic operators, so initialize the fourop_enable value here
        // since operator_map() is called right away, prior to reset()
        if (3 > 2) {
            st8(this_ + opl_registers_base_3.m_regdata + 260, 0);
        }
        leave(fp + 16);
    }

    public static int opl_registers_base_3_opl_registers_base_new(int this_) {
        opl_registers_base_3_opl_registers_base(this_);
        return this_;
    }

    public static void opl_registers_base_3_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + opl_registers_base_3.m_regdata, ld32(Ymfm_opl_h.opl_registers_base_3_REGISTERS), st32a(fp + 0, 0));
        leave(fp + 16);
    }

    public static void opl_registers_base_3_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_3.m_lfo_am_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_3.m_lfo_pm_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + opl_registers_base_3.m_lfo_am);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + opl_registers_base_3.m_noise_lfsr);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_512(state, this_ + opl_registers_base_3.m_regdata);
    }

    public static void opl_registers_base_3_operator_map(int this_, int dest) {
        if (3 <= 2) {
            // OPL/OPL2 has a fixed map, all 2 operators
            copy(dest, op_map_s_fixed_map_2_3, opl_registers_base_3_operator_mapping.SIZEOF);
        } else {
            // OPL3/OPL4 can be configured for 2 or 4 operators
            int fourop = Ymfm_opl_h.opl_registers_base_3_fourop_enable(this_);
            st32(dest + opl_registers_base_3_operator_mapping.chan, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 6, 9) : Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 4, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 7, 10) : Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 8, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 8, 11) : Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 12, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 16, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 20, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 24, Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 28, Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 32, Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 36, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 24, 27) : Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 40, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 25, 28) : Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 44, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 26, 29) : Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 48, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(24, 27, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 52, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(25, 28, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 56, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(26, 29, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 60, Ymfm_fm_h.fm_registers_base_operator_list(30, 33, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 64, Ymfm_fm_h.fm_registers_base_operator_list(31, 34, 0xff, 0xff));
            st32(dest + opl_registers_base_3_operator_mapping.chan + 68, Ymfm_fm_h.fm_registers_base_operator_list(32, 35, 0xff, 0xff));
        }
    }

    public static int opl_registers_base_3_write(int this_, int index, int data, int channel, int opmask) {
        // writes to the mode register with high bit set ignore the low bits
        if (index == Ymfm_opl_h.opl_registers_base_3_REG_MODE && Ymfm_h.bitfield(data, 7, 1) != 0) {
            st8(this_ + opl_registers_base_3.m_regdata + index, ldu8(this_ + opl_registers_base_3.m_regdata + index) | 0x80);
        } else {
            st8(this_ + opl_registers_base_3.m_regdata + index, data);
        }
        // handle writes to the rhythm keyons
        if (index == 0xbd) {
            st32(channel, Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL);
            st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? Ymfm_h.bitfield(data, 0, 5) : 0);
            return 1;
        }
        // handle writes to the channel keyons
        if ((index & 0xf0) == 0xb0) {
            st32(channel, index & 0x0f);
            if (Integer.compareUnsigned(ld32(channel), 9) < 0) {
                if (true) {
                    st32(channel, ld32(channel) + 9 * Ymfm_h.bitfield(index, 8, 1));
                }
                st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? 15 : 0);
                return 1;
            }
        }
        return 0;
    }

    public static int opl_registers_base_3_clock_noise_and_lfo(int this_) {
        return opl_clock_noise_and_lfo(this_ + opl_registers_base_3.m_noise_lfsr, this_ + opl_registers_base_3.m_lfo_am_counter, this_ + opl_registers_base_3.m_lfo_pm_counter, this_ + opl_registers_base_3.m_lfo_am, Ymfm_opl_h.opl_registers_base_3_lfo_am_depth(this_), Ymfm_opl_h.opl_registers_base_3_lfo_pm_depth(this_));
    }

    public static void opl_registers_base_3_cache_operator_data(int this_, int choffs, int opoffs, int cache) {
        // set up the easy stuff
        st32(cache + opdata_cache.waveform, this_ + opl_registers_base_3.m_waveform + Integer.remainderUnsigned(Ymfm_opl_h.opl_registers_base_3_op_waveform(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_WAVEFORMS) * 2048);
        // get frequency from the channel
        int block_freq = ld32(st32a(cache + opdata_cache.block_freq, Ymfm_opl_h.opl_registers_base_3_ch_block_freq(this_, choffs)));
        // compute the keycode: block_freq is:
        // 111  |
        // 21098|76543210
        // BBBFF|FFFFFFFF
        // ^^^??
        // the 4-bit keycode uses the top 3 bits plus one of the next two bits
        int keycode = Ymfm_h.bitfield(block_freq, 10, 3) << 1;
        // lowest bit is determined by note_select(); note that it is
        // actually reversed from what the manual says, however
        keycode |= Ymfm_h.bitfield(block_freq, 9 - Ymfm_opl_h.opl_registers_base_3_note_select(this_), 1);
        // no detune adjustment on OPL
        st32(cache + opdata_cache.detune, 0);
        // multiple value, as an x.1 value (0 means 0.5)
        // replace the low bit with a table lookup to give 0,1,2,3,4,5,6,7,8,9,10,10,12,12,15,15
        int multiple = Ymfm_opl_h.opl_registers_base_3_op_multiple(this_, opoffs);
        st32(cache + opdata_cache.multiple, (multiple & 0xe | Ymfm_h.bitfield(0xc2aa, multiple, 1)) * 2);
        if (ld32(cache + opdata_cache.multiple) == 0) {
            st32(cache + opdata_cache.multiple, 1);
        }
        // phase step, or PHASE_STEP_DYNAMIC if PM is active; this depends on block_freq, detune,
        // and multiple, so compute it after we've done those
        if (Ymfm_opl_h.opl_registers_base_3_op_lfo_pm_enable(this_, opoffs) == 0) {
            st32(cache + opdata_cache.phase_step, opl_registers_base_3_compute_phase_step(this_, choffs, opoffs, cache, 0));
        } else {
            st32(cache + opdata_cache.phase_step, Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC);
        }
        // total level, scaled by 8
        st32(cache + opdata_cache.total_level, Ymfm_opl_h.opl_registers_base_3_op_total_level(this_, opoffs) << 3);
        // pre-add key scale level
        int ksl = Ymfm_opl_h.opl_registers_base_3_op_ksl(this_, opoffs);
        if (ksl != 0) {
            st32(cache + opdata_cache.total_level, ld32(cache + opdata_cache.total_level) + (opl_key_scale_atten(Ymfm_h.bitfield(block_freq, 10, 3), Ymfm_h.bitfield(block_freq, 6, 4)) << ksl));
        }
        // 4-bit sustain level, but 15 means 31 so effectively 5 bits
        st32(cache + opdata_cache.eg_sustain, Ymfm_opl_h.opl_registers_base_3_op_sustain_level(this_, opoffs));
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) | ld32(cache + opdata_cache.eg_sustain) + 1 & 0x10);
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) << 5);
        // determine KSR adjustment for enevlope rates
        int ksrval = keycode >>> 2 * (Ymfm_opl_h.opl_registers_base_3_op_ksr(this_, opoffs) ^ 1);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_3_op_attack_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_DECAY, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_3_op_decay_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_SUSTAIN, (Ymfm_opl_h.opl_registers_base_3_op_eg_sustain(this_, opoffs) != 0 ? 0 : Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_3_op_release_rate(this_, opoffs) * 4, ksrval)) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_RELEASE, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_3_op_release_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate, 0x3f);
    }

    public static int opl_registers_base_3_compute_phase_step(int this_, int choffs, int opoffs, int cache, int lfo_raw_pm) {
        return opl_compute_phase_step(ld32(cache + opdata_cache.block_freq), ld32(cache + opdata_cache.multiple), Ymfm_opl_h.opl_registers_base_3_op_lfo_pm_enable(this_, opoffs) != 0 ? lfo_raw_pm : 0);
    }

    public static int opl_registers_base_3_log_keyon(int this_, int choffs, int opoffs, int ret_) {
        final int fp = enter(592);
        int chnum = (choffs & 15) + 9 * Ymfm_h.bitfield(choffs, 8, 1);
        int opnum = (opoffs & 31) - 2 * ((opoffs & 31) / 8) + 18 * Ymfm_h.bitfield(opoffs, 8, 1);
        final int buffer = fp + 0;
        int end = 0;
        end += Libc.snprintf(buffer + end, 256 - end, s_0, va(chnum, opnum, Ymfm_opl_h.opl_registers_base_3_ch_block_freq(this_, choffs), Ymfm_opl_h.opl_registers_base_3_ch_feedback(this_, choffs), Ymfm_opl_h.opl_registers_base_3_ch_algorithm(this_, choffs), Ymfm_opl_h.opl_registers_base_3_op_multiple(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_total_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_ksr(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_note_select(this_), Ymfm_opl_h.opl_registers_base_3_op_ksl(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_attack_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_decay_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_release_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_sustain_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_3_op_eg_sustain(this_, opoffs)));
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_3_OUTPUTS, 1) > 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_1, va(Ymfm_opl_h.opl_registers_base_3_ch_output_0(this_, choffs) != 0 ? 'L' : '-', Ymfm_opl_h.opl_registers_base_3_ch_output_1(this_, choffs) != 0 ? 'R' : '-', Ymfm_opl_h.opl_registers_base_3_ch_output_2(this_, choffs) != 0 ? '0' : '-', Ymfm_opl_h.opl_registers_base_3_ch_output_3(this_, choffs) != 0 ? '1' : '-'));
        }
        if (Ymfm_opl_h.opl_registers_base_3_op_lfo_am_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_2, va(Ymfm_opl_h.opl_registers_base_3_lfo_am_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_3_op_lfo_pm_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_3, va(Ymfm_opl_h.opl_registers_base_3_lfo_pm_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_3_waveform_enable(this_) != 0 && Ymfm_opl_h.opl_registers_base_3_op_waveform(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_4, va(Ymfm_opl_h.opl_registers_base_3_op_waveform(this_, opoffs)));
        }
        if (Ymfm_opl_h.opl_registers_base_3_is_rhythm(this_, choffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_5, 0);
        }
        if (true) {
            final int map = fp + 256;
            Ymfm_opl_h.opl_registers_base_3_operator_mapping_operator_mapping(map);
            opl_registers_base_3_operator_map(this_, map);
            if (Ymfm_h.bitfield(ld32(map + opl_registers_base_3_operator_mapping.chan + chnum * 4), 16, 8) != 0xff) {
                end += Libc.snprintf(buffer + end, 256 - end, s_6, 0);
            }
        }
        String_std.string_string(fp + 328, buffer);
        copy(ret_, fp + 328, string.SIZEOF);
        leave(fp + 592);
        return ret_;
    }

    /**
     * opl_key_scale_atten - converts an
     * OPL concatenated block (3 bits) and fnum
     * (10 bits) into an attenuation offset; values
     * here are for 6dB/octave, in 0.75dB units
     * (matching total level LSB)
     */
    public static int opl_key_scale_atten(int block, int fnum_4msb) {
        final int fp = enter(16);
        // this table uses the top 4 bits of FNUM and are the maximal values
        // (for when block == 7). Values for other blocks can be computed by
        // subtracting 8 for each block below 7.
        final int result_p = fp + 0;
        st32(result_p, ldu8(opl_key_scale_atten_fnum_to_atten + fnum_4msb) - 8 * (block ^ 7));
        return leave(fp + 16, ld32(Algorithm_std.max_int(st32a(fp + 4, 0), result_p)));
    }

    /**
     * clock_noise_and_lfo - clock the noise and LFO,
     * handling clock division, depth, and waveform
     * computations
     */
    public static int opl_clock_noise_and_lfo(int noise_lfsr, int lfo_am_counter, int lfo_pm_counter, int lfo_am, int am_depth, int pm_depth) {
        // OPL has a 23-bit noise generator for the rhythm section, running at
        // a constant rate, used only for percussion input
        st32(noise_lfsr, ld32(noise_lfsr) << 1);
        st32(noise_lfsr, ld32(noise_lfsr) | Ymfm_h.bitfield(ld32(noise_lfsr), 23, 1) ^ Ymfm_h.bitfield(ld32(noise_lfsr), 9, 1) ^ Ymfm_h.bitfield(ld32(noise_lfsr), 8, 1) ^ Ymfm_h.bitfield(ld32(noise_lfsr), 1, 1));
        // OPL has two fixed-frequency LFOs, one for AM, one for PM
        // the AM LFO has 210*64 steps; at a nominal 50kHz output,
        // this equates to a period of 50000/(210*64) = 3.72Hz
        int am_counter = first(ldu16(lfo_am_counter), st16(lfo_am_counter, ldu16(lfo_am_counter) + 1 & 0xffff));
        if (Integer.compareUnsigned(am_counter, 210 * 64 - 1) >= 0) {
            st16(lfo_am_counter, 0);
        }
        // low 8 bits are fractional; depth 0 is divided by 2, while depth 1 is times 2
        int shift = 9 - 2 * am_depth;
        // AM value is the upper bits of the value, inverted across the midpoint
        // to produce a triangle
        st8(lfo_am, (Integer.compareUnsigned(am_counter, 105 * 64) < 0 ? am_counter : 210 * 64 + 63 - am_counter) >>> shift & 0xff);
        // the PM LFO has 8192 steps, or a nominal period of 6.1Hz
        int pm_counter = first(ldu16(lfo_pm_counter), st16(lfo_pm_counter, ldu16(lfo_pm_counter) + 1 & 0xffff));
        // PM LFO is broken into 8 chunks, each lasting 1024 steps; the PM value
        // depends on the upper bits of FNUM, so this value is a fraction and
        // sign to apply to that value, as a 1.3 value
        return lds8(opl_clock_noise_and_lfo_pm_scale + Ymfm_h.bitfield(pm_counter, 10, 3)) >> (pm_depth ^ 1);
    }

    /**
     * compute_phase_step - compute the phase step
     */
    public static int opl_compute_phase_step(int block_freq, int multiple, int lfo_raw_pm) {
        // OPL phase calculation has no detuning, but uses FNUMs like
        // the OPN version, and computes PM a bit differently
        // extract frequency number as a 12-bit fraction
        int fnum = Ymfm_h.bitfield(block_freq, 0, 10) << 2;
        // apply the phase adjustment based on the upper 3 bits
        // of FNUM and the PM depth parameters
        fnum += lfo_raw_pm * Ymfm_h.bitfield(block_freq, 7, 3) >>> 1;
        // keep fnum to 12 bits
        fnum &= 0xfff;
        // apply block shift to compute phase step
        int block = Ymfm_h.bitfield(block_freq, 10, 3);
        int phase_step = fnum << block >>> 2;
        // apply frequency multiplier (which is cached as an x.1 value)
        return phase_step * multiple >>> 1;
    }

    /**
     * OPLL SPECIFICS
     * opll_registers - constructor
     */
    public static void opll_registers_opll_registers(int this_) {
        final int fp = enter(16);
        Ymfm_fm_h.fm_registers_base_fm_registers_base(this_);
        st16(this_ + opll_registers.m_lfo_am_counter, 0);
        st16(this_ + opll_registers.m_lfo_pm_counter, 0);
        st32(this_ + opll_registers.m_noise_lfsr, 1);
        st8(this_ + opll_registers.m_lfo_am, 0);
        // create the waveforms
        for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
            st16(this_ + opll_registers.m_waveform + index * 2, (Ymfm_fm_ipp.abs_sin_attenuation(index) | Ymfm_h.bitfield(index, 9, 1) << 15) & 0xffff);
        }
        final int zeroval_p = fp + 0;
        st16(zeroval_p, ldu16(this_ + opll_registers.m_waveform));
        for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
            st16(this_ + opll_registers.m_waveform + 2048 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : this_ + opll_registers.m_waveform + index * 2));
        }
        // initialize the instruments to something sane
        for (int choffs = 0; Integer.compareUnsigned(choffs, Ymfm_opl_h.opll_registers_CHANNELS) < 0; choffs++) {
            st32(this_ + opll_registers.m_chinst + choffs * 4, this_ + opll_registers.m_regdata);
        }
        for (int opoffs = 0; Integer.compareUnsigned(opoffs, Ymfm_opl_h.opll_registers_OPERATORS) < 0; opoffs++) {
            st32(this_ + opll_registers.m_opinst + opoffs * 4, this_ + opll_registers.m_regdata + Ymfm_h.bitfield(opoffs, 0, 1));
        }
        leave(fp + 16);
    }

    public static int opll_registers_opll_registers_new(int this_) {
        opll_registers_opll_registers(this_);
        return this_;
    }

    /**
     * reset - reset to initial state
     */
    public static void opll_registers_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + opll_registers.m_regdata, ld32(Ymfm_opl_h.opll_registers_REGISTERS), st32a(fp + 0, 0));
        leave(fp + 16);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void opll_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opll_registers.m_lfo_am_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opll_registers.m_lfo_pm_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + opll_registers.m_lfo_am);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + opll_registers.m_noise_lfsr);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_64(state, this_ + opll_registers.m_regdata);
    }

    /**
     * operator_map - return an array of operator
     * indices for each channel; for OPLL this is fixed
     */
    public static void opll_registers_operator_map(int this_, int dest) {
        copy(dest, op_map_s_fixed_map_2_3_4, opll_registers_operator_mapping.SIZEOF);
    }

    /**
     * write - handle writes to the register array;
     * note that this code is also used by
     * ymopl3_registers, so it must handle upper
     * channels cleanly
     */
    public static int opll_registers_write(int this_, int index, int data, int channel, int opmask) {
        // unclear the address is masked down to 6 bits or if writes above
        // the register top are ignored; assuming the latter for now
        if (Integer.compareUnsigned(index, ld32(Ymfm_opl_h.opll_registers_REGISTERS)) >= 0) {
            return 0;
        }
        // write the new data
        st8(this_ + opll_registers.m_regdata + index, data);
        // handle writes to the rhythm keyons
        if (index == 0x0e) {
            st32(channel, Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL);
            st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? Ymfm_h.bitfield(data, 0, 5) : 0);
            return 1;
        }
        // handle writes to the channel keyons
        if ((index & 0xf0) == 0x20) {
            st32(channel, index & 0x0f);
            if (Integer.compareUnsigned(ld32(channel), Ymfm_opl_h.opll_registers_CHANNELS) < 0) {
                st32(opmask, Ymfm_h.bitfield(data, 4, 1) != 0 ? 3 : 0);
                return 1;
            }
        }
        return 0;
    }

    /**
     * clock_noise_and_lfo - clock the noise and LFO,
     * handling clock division, depth, and waveform
     * computations
     */
    public static int opll_registers_clock_noise_and_lfo(int this_) {
        // implementation is the same as OPL with fixed depths
        return opl_clock_noise_and_lfo(this_ + opll_registers.m_noise_lfsr, this_ + opll_registers.m_lfo_am_counter, this_ + opll_registers.m_lfo_pm_counter, this_ + opll_registers.m_lfo_am, 1, 1);
    }

    /**
     * cache_operator_data - fill the operator cache
     * with prefetched data; note that this code is
     * also used by ymopna_registers, so it must
     * handle upper channels cleanly
     */
    public static void opll_registers_cache_operator_data(int this_, int choffs, int opoffs, int cache) {
        final int fp = enter(16);
        // first set up the instrument data
        int instrument = Ymfm_opl_h.opll_registers_ch_instrument(this_, choffs);
        if (Ymfm_opl_h.opll_registers_rhythm_enable(this_) != 0 && Integer.compareUnsigned(choffs, 6) >= 0) {
            st32(this_ + opll_registers.m_chinst + choffs * 4, this_ + opll_registers.m_instdata + 8 * (15 + (choffs - 6)));
        } else {
            st32(this_ + opll_registers.m_chinst + choffs * 4, instrument == 0 ? this_ + opll_registers.m_regdata : this_ + opll_registers.m_instdata + 8 * (instrument - 1));
        }
        st32(this_ + opll_registers.m_opinst + opoffs * 4, ld32(this_ + opll_registers.m_chinst + choffs * 4) + Ymfm_h.bitfield(opoffs, 0, 1));
        // set up the easy stuff
        st32(cache + opdata_cache.waveform, this_ + opll_registers.m_waveform + Integer.remainderUnsigned(Ymfm_opl_h.opll_registers_op_waveform(this_, opoffs), Ymfm_opl_h.opll_registers_WAVEFORMS) * 2048);
        // get frequency from the channel
        int block_freq = ld32(st32a(cache + opdata_cache.block_freq, Ymfm_opl_h.opll_registers_ch_block_freq(this_, choffs)));
        // compute the keycode: block_freq is:
        // 11  |
        // 1098|76543210
        // BBBF|FFFFFFFF
        // ^^^^
        // the 4-bit keycode uses the top 4 bits
        int keycode = Ymfm_h.bitfield(block_freq, 8, 4);
        // no detune adjustment on OPLL
        st32(cache + opdata_cache.detune, 0);
        // multiple value, as an x.1 value (0 means 0.5)
        // replace the low bit with a table lookup to give 0,1,2,3,4,5,6,7,8,9,10,10,12,12,15,15
        int multiple = Ymfm_opl_h.opll_registers_op_multiple(this_, opoffs);
        st32(cache + opdata_cache.multiple, (multiple & 0xe | Ymfm_h.bitfield(0xc2aa, multiple, 1)) * 2);
        if (ld32(cache + opdata_cache.multiple) == 0) {
            st32(cache + opdata_cache.multiple, 1);
        }
        // phase step, or PHASE_STEP_DYNAMIC if PM is active; this depends on
        // block_freq, detune, and multiple, so compute it after we've done those
        if (Ymfm_opl_h.opll_registers_op_lfo_pm_enable(this_, opoffs) == 0) {
            st32(cache + opdata_cache.phase_step, opll_registers_compute_phase_step(this_, choffs, opoffs, cache, 0));
        } else {
            st32(cache + opdata_cache.phase_step, Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC);
        }
        // total level, scaled by 8; for non-rhythm operator 0, this is the total
        // level from the instrument data; for other operators it is 4*volume
        if (Ymfm_h.bitfield(opoffs, 0, 1) == 1 || Ymfm_opl_h.opll_registers_rhythm_enable(this_) != 0 && Integer.compareUnsigned(choffs, 7) >= 0) {
            st32(cache + opdata_cache.total_level, Ymfm_opl_h.opll_registers_op_volume(this_, opoffs) * 4);
        } else {
            st32(cache + opdata_cache.total_level, Ymfm_opl_h.opll_registers_ch_total_level(this_, choffs));
        }
        st32(cache + opdata_cache.total_level, ld32(cache + opdata_cache.total_level) << 3);
        // pre-add key scale level
        int ksl = Ymfm_opl_h.opll_registers_op_ksl(this_, opoffs);
        if (ksl != 0) {
            st32(cache + opdata_cache.total_level, ld32(cache + opdata_cache.total_level) + (opl_key_scale_atten(Ymfm_h.bitfield(block_freq, 9, 3), Ymfm_h.bitfield(block_freq, 5, 4)) << ksl));
        }
        // 4-bit sustain level, but 15 means 31 so effectively 5 bits
        st32(cache + opdata_cache.eg_sustain, Ymfm_opl_h.opll_registers_op_sustain_level(this_, opoffs));
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) | ld32(cache + opdata_cache.eg_sustain) + 1 & 0x10);
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) << 5);
        // The envelope diagram in the YM2413 datasheet gives values for these
        // in ms from 0->48dB. The attack/decay tables give values in ms from
        // 0->96dB, so to pick an equivalent decay rate, we want to find the
        // closest match that is 2x the 0->48dB value:
        // DP =   10ms (0->48db) ->   20ms (0->96db); decay of 12 gives   19.20ms
        // RR =  310ms (0->48db) ->  620ms (0->96db); decay of  7 gives  613.76ms
        // RS = 1200ms (0->48db) -> 2400ms (0->96db); decay of  5 gives 2455.04ms
        // The envelope diagram for percussive sounds (eg_sustain() == 0) also uses
        // "RR" to mean both the constant RR above and the Release Rate specified in
        // the instrument data. In this case, Relief Pitcher's credit sound bears out
        // that the Release Rate is used during sustain, and that the constant RR
        // (or RS) is used during the release phase.
        int DP = 12 * 4;
        final int RR_p = fp + 0;
        st8(RR_p, 7 * 4);
        final int RS_p = fp + 4;
        st8(RS_p, 5 * 4);
        // determine KSR adjustment for envelope rates
        int ksrval = keycode >>> 2 * (Ymfm_opl_h.opll_registers_op_ksr(this_, opoffs) ^ 1);
        st8(cache + opdata_cache.eg_rate, DP);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opll_registers_op_attack_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_DECAY, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opll_registers_op_decay_rate(this_, opoffs) * 4, ksrval) & 0xff);
        if (Ymfm_opl_h.opll_registers_op_eg_sustain(this_, opoffs) != 0) {
            st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_SUSTAIN, 0);
            st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_RELEASE, (Ymfm_opl_h.opll_registers_ch_sustain(this_, choffs) != 0 ? ldu8(RS_p) : Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opll_registers_op_release_rate(this_, opoffs) * 4, ksrval)) & 0xff);
        } else {
            st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_SUSTAIN, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opll_registers_op_release_rate(this_, opoffs) * 4, ksrval) & 0xff);
            st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_RELEASE, ldu8(Ymfm_opl_h.opll_registers_ch_sustain(this_, choffs) != 0 ? RS_p : RR_p));
        }
        leave(fp + 16);
    }

    /**
     * compute_phase_step - compute the phase step
     */
    public static int opll_registers_compute_phase_step(int this_, int choffs, int opoffs, int cache, int lfo_raw_pm) {
        // phase step computation is the same as OPL but the block_freq has one
        // more bit, which we shift in
        return opl_compute_phase_step(ld32(cache + opdata_cache.block_freq) << 1, ld32(cache + opdata_cache.multiple), Ymfm_opl_h.opll_registers_op_lfo_pm_enable(this_, opoffs) != 0 ? lfo_raw_pm : 0);
    }

    /**
     * log_keyon - log a key-on event
     */
    public static int opll_registers_log_keyon(int this_, int choffs, int opoffs, int ret_) {
        final int fp = enter(512);
        int chnum = choffs;
        int opnum = opoffs;
        final int buffer = fp + 0;
        int end = 0;
        end += Libc.snprintf(buffer + end, 256 - end, s_7, va(chnum, opnum, Ymfm_opl_h.opll_registers_ch_block_freq(this_, choffs), Ymfm_opl_h.opll_registers_ch_instrument(this_, choffs), Ymfm_opl_h.opll_registers_ch_feedback(this_, choffs), Ymfm_opl_h.opll_registers_op_multiple(this_, opoffs)));
        if (Ymfm_h.bitfield(opoffs, 0, 1) == 1 || Ymfm_opl_h.opll_registers_is_rhythm(this_, choffs) != 0 && Integer.compareUnsigned(choffs, 6) >= 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_8, va(Ymfm_opl_h.opll_registers_op_volume(this_, opoffs)));
        } else {
            end += Libc.snprintf(buffer + end, 256 - end, s_9, va(Ymfm_opl_h.opll_registers_ch_total_level(this_, choffs)));
        }
        end += Libc.snprintf(buffer + end, 256 - end, s_10, va(Ymfm_opl_h.opll_registers_op_ksr(this_, opoffs), Ymfm_opl_h.opll_registers_op_ksl(this_, opoffs), Ymfm_opl_h.opll_registers_op_attack_rate(this_, opoffs), Ymfm_opl_h.opll_registers_op_decay_rate(this_, opoffs), Ymfm_opl_h.opll_registers_op_release_rate(this_, opoffs), Ymfm_opl_h.opll_registers_op_sustain_level(this_, opoffs), Ymfm_opl_h.opll_registers_op_eg_sustain(this_, opoffs), Ymfm_opl_h.opll_registers_ch_sustain(this_, choffs)));
        if (Ymfm_opl_h.opll_registers_op_lfo_am_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_11, 0);
        }
        if (Ymfm_opl_h.opll_registers_op_lfo_pm_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_12, 0);
        }
        if (Ymfm_opl_h.opll_registers_op_waveform(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_13, 0);
        }
        if (Ymfm_opl_h.opll_registers_is_rhythm(this_, choffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_5, 0);
        }
        String_std.string_string(fp + 256, buffer);
        copy(ret_, fp + 256, string.SIZEOF);
        leave(fp + 512);
        return ret_;
    }

    /**
     * YM3526
     * ym3526 - constructor
     */
    public static void ym3526_ym3526(int this_, int intf) {
        st8(this_ + ym3526.m_address, 0);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_fm_engine_base(this_ + ym3526.m_fm, intf);
    }

    public static int ym3526_ym3526_new(int this_, int intf) {
        ym3526_ym3526(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void ym3526_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_reset(this_ + ym3526.m_fm);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ym3526_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + ym3526.m_address);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_save_restore(this_ + ym3526.m_fm, state);
    }

    /**
     * read_status - read the status register
     */
    public static int ym3526_read_status(int this_) {
        return Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_status(this_ + ym3526.m_fm) | 0x06;
    }

    /**
     * read - handle a read from the device
     */
    public static int ym3526_read(int this_, int offset) {
        int result = 0xff;
        switch (offset & 1) {
        case 0:
            result = ym3526_read_status(this_);
            break;
        case 1:
            break;
        }
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void ym3526_write_address(int this_, int data) {
        int t1_ = 0;
        // YM3526 doesn't expose a busy signal, and the datasheets don't indicate
        // delays, but all other OPL chips need 12 cycles for address writes
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + ym3526.m_fm)) + 16)).call(t1_, 12 * Ymfm_fm_h.fm_engine_base_opl_registers_base_1_clock_prescale(this_ + ym3526.m_fm));
        // just set the address
        st8(this_ + ym3526.m_address, data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ym3526_write_data(int this_, int data) {
        int t1_ = 0;
        // YM3526 doesn't expose a busy signal, and the datasheets don't indicate
        // delays, but all other OPL chips need 84 cycles for data writes
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + ym3526.m_fm)) + 16)).call(t1_, 84 * Ymfm_fm_h.fm_engine_base_opl_registers_base_1_clock_prescale(this_ + ym3526.m_fm));
        // write to FM
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_write(this_ + ym3526.m_fm, ldu8(this_ + ym3526.m_address), data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ym3526_write(int this_, int offset, int data) {
        switch (offset & 1) {
        case 0:
            ym3526_write_address(this_, data);
            break;
        case 1:
            ym3526_write_data(this_, data);
            break;
        }
    }

    /**
     * generate - generate samples of sound
     */
    public static void ym3526_generate(int this_, int output, int numsamples) {
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_1.SIZEOF) {
            // clock the system
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_clock(this_ + ym3526.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
            // update the FM content; mixing details for YM3526 need verification
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_output(this_ + ym3526.m_fm, Ymfm_h.ymfm_output_1_clear(output), 1, 32767, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
            // YM3526 uses an external DAC (YM3014) with mantissa/exponent format
            // convert to 10.3 floating point value and back to simulate truncation
            Ymfm_h.ymfm_output_1_roundtrip_fp(output);
        }
    }

    /**
     * Y8950
     * y8950 - constructor
     */
    public static void y8950_y8950(int this_, int intf) {
        st8(this_ + y8950.m_address, 0);
        st8(this_ + y8950.m_io_ddr, 0);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_fm_engine_base(this_ + y8950.m_fm, intf);
        Ymfm_adpcm.adpcm_b_engine_adpcm_b_engine(this_ + y8950.m_adpcm_b, intf, 0);
    }

    public static int y8950_y8950_new(int this_, int intf) {
        y8950_y8950(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void y8950_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_reset(this_ + y8950.m_fm);
        Ymfm_adpcm.adpcm_b_engine_reset(this_ + y8950.m_adpcm_b);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void y8950_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + y8950.m_address);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + y8950.m_io_ddr);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_save_restore(this_ + y8950.m_fm, state);
    }

    /**
     * read_status - read the status register
     */
    public static int y8950_read_status(int this_) {
        // start with current FM status, masking out bits we might set
        int status = Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_status(this_ + y8950.m_fm) & ~(Ymfm_opl_h.y8950_STATUS_ADPCM_B_EOS | Ymfm_opl_h.y8950_STATUS_ADPCM_B_BRDY | Ymfm_opl_h.y8950_STATUS_ADPCM_B_PLAYING);
        // insert the live ADPCM status bits
        int adpcm_status = Ymfm_adpcm_h.adpcm_b_engine_status(this_ + y8950.m_adpcm_b);
        if ((adpcm_status & Ymfm_adpcm_h.adpcm_b_channel_STATUS_EOS) != 0) {
            status = status | Ymfm_opl_h.y8950_STATUS_ADPCM_B_EOS;
        }
        if ((adpcm_status & Ymfm_adpcm_h.adpcm_b_channel_STATUS_BRDY) != 0) {
            status = status | Ymfm_opl_h.y8950_STATUS_ADPCM_B_BRDY;
        }
        if ((adpcm_status & Ymfm_adpcm_h.adpcm_b_channel_STATUS_PLAYING) != 0) {
            status = status | Ymfm_opl_h.y8950_STATUS_ADPCM_B_PLAYING;
        }
        // run it through the FM engine to handle interrupts for us
        return Ymfm_fm_h.fm_engine_base_opl_registers_base_1_set_reset_status(this_ + y8950.m_fm, status, ~status & 0xff);
    }

    /**
     * read_data - read the data port
     */
    public static int y8950_read_data(int this_) {
        int t1_ = 0;
        int t2_ = 0;
        int result = 0xff;
        switch (ldu8(this_ + y8950.m_address)) {
        case 0x05:
            result = Fn.I_III(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + y8950.m_fm)) + 28)).call(t1_, Ymfm_h.ACCESS_IO, 1);
            break;
        case 0x09:
        case 0x1a:
            result = Ymfm_adpcm_h.adpcm_b_engine_read(this_ + y8950.m_adpcm_b, ldu8(this_ + y8950.m_address) - 0x07) & 0xff;
            break;
        case 0x19:
            result = Fn.I_III(ld32(ld32(t2_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + y8950.m_fm)) + 28)).call(t2_, Ymfm_h.ACCESS_IO, 0);
            break;
        default:
            Ymfm_h.debug_log_unexpected_read_write_char_const_43_unsigned_char(s_14, this_ + y8950.m_address);
            break;
        }
        return result;
    }

    /**
     * read - handle a read from the device
     */
    public static int y8950_read(int this_, int offset) {
        int result = 0xff;
        switch (offset & 1) {
        case 0:
            result = y8950_read_status(this_);
            break;
        case 1:
            result = y8950_read_data(this_);
            break;
        }
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void y8950_write_address(int this_, int data) {
        int t1_ = 0;
        // Y8950 doesn't expose a busy signal, but it does indicate that
        // address writes should be no faster than every 12 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + y8950.m_fm)) + 16)).call(t1_, 12 * Ymfm_fm_h.fm_engine_base_opl_registers_base_1_clock_prescale(this_ + y8950.m_fm));
        // just set the address
        st8(this_ + y8950.m_address, data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void y8950_write_data(int this_, int data) {
        int t1_ = 0;
        int t2_ = 0;
        int t3_ = 0;
        // Y8950 doesn't expose a busy signal, but it does indicate that
        // data writes should be no faster than every 12 clocks for
        // registers 00-1A, or every 84 clocks for other registers
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + y8950.m_fm)) + 16)).call(t1_, (ldu8(this_ + y8950.m_address) <= 0x1a ? 12 : 84) * Ymfm_fm_h.fm_engine_base_opl_registers_base_1_clock_prescale(this_ + y8950.m_fm));
        // handle special addresses
        switch (ldu8(this_ + y8950.m_address)) {
        case 0x04:
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_write(this_ + y8950.m_fm, ldu8(this_ + y8950.m_address), data);
            y8950_read_status(this_);
            break;
        case 0x06:
            Fn.V_IIII(ld32(ld32(t2_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + y8950.m_fm)) + 32)).call(t2_, Ymfm_h.ACCESS_IO, 1, data);
            break;
        case 0x08:
            Ymfm_adpcm.adpcm_b_engine_write(this_ + y8950.m_adpcm_b, ldu8(this_ + y8950.m_address) - 0x07, data & 0x0f | 0x80);
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_write(this_ + y8950.m_fm, ldu8(this_ + y8950.m_address), data & 0xc0);
            break;
        case 0x07:
        case 0x09:
        case 0x0a:
        case 0x0b:
        case 0x0c:
        case 0x0d:
        case 0x0e:
        case 0x0f:
        case 0x10:
        case 0x11:
        case 0x12:
        case 0x15:
        case 0x16:
        case 0x17:
            Ymfm_adpcm.adpcm_b_engine_write(this_ + y8950.m_adpcm_b, ldu8(this_ + y8950.m_address) - 0x07, data);
            break;
        case 0x18:
            st8(this_ + y8950.m_io_ddr, data & 0x0f);
            break;
        case 0x19:
            Fn.V_IIII(ld32(ld32(t3_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_1_intf(this_ + y8950.m_fm)) + 32)).call(t3_, Ymfm_h.ACCESS_IO, 0, data & ldu8(this_ + y8950.m_io_ddr));
            break;
        default:
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_write(this_ + y8950.m_fm, ldu8(this_ + y8950.m_address), data);
            break;
        }
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void y8950_write(int this_, int offset, int data) {
        switch (offset & 1) {
        case 0:
            y8950_write_address(this_, data);
            break;
        case 1:
            y8950_write_data(this_, data);
            break;
        }
    }

    /**
     * generate - generate samples of sound
     */
    public static void y8950_generate(int this_, int output, int numsamples) {
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_1.SIZEOF) {
            // clock the system
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_clock(this_ + y8950.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
            Ymfm_adpcm.adpcm_b_engine_clock(this_ + y8950.m_adpcm_b);
            // update the FM content; clipping need verification
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_1_output(this_ + y8950.m_fm, Ymfm_h.ymfm_output_1_clear(output), 1, 32767, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
            // mix in the ADPCM; ADPCM-B is stereo, but only one channel
            // not sure how it's wired up internally
            Ymfm_adpcm.adpcm_b_engine_output_1(this_ + y8950.m_adpcm_b, output, 3);
            // Y8950 uses an external DAC (YM3014) with mantissa/exponent format
            // convert to 10.3 floating point value and back to simulate truncation
            Ymfm_h.ymfm_output_1_roundtrip_fp(output);
        }
    }

    /**
     * YM3812
     * ym3812 - constructor
     */
    public static void ym3812_ym3812(int this_, int intf) {
        st8(this_ + ym3812.m_address, 0);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_fm_engine_base(this_ + ym3812.m_fm, intf);
    }

    public static int ym3812_ym3812_new(int this_, int intf) {
        ym3812_ym3812(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void ym3812_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_reset(this_ + ym3812.m_fm);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ym3812_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + ym3812.m_address);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_save_restore(this_ + ym3812.m_fm, state);
    }

    /**
     * read_status - read the status register
     */
    public static int ym3812_read_status(int this_) {
        return Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_status(this_ + ym3812.m_fm) | 0x06;
    }

    /**
     * read - handle a read from the device
     */
    public static int ym3812_read(int this_, int offset) {
        int result = 0xff;
        switch (offset & 1) {
        case 0:
            result = ym3812_read_status(this_);
            break;
        case 1:
            break;
        }
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void ym3812_write_address(int this_, int data) {
        int t1_ = 0;
        // YM3812 doesn't expose a busy signal, but it does indicate that
        // address writes should be no faster than every 12 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_2_intf(this_ + ym3812.m_fm)) + 16)).call(t1_, 12 * Ymfm_fm_h.fm_engine_base_opl_registers_base_2_clock_prescale(this_ + ym3812.m_fm));
        // just set the address
        st8(this_ + ym3812.m_address, data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ym3812_write_data(int this_, int data) {
        int t1_ = 0;
        // YM3812 doesn't expose a busy signal, but it does indicate that
        // data writes should be no faster than every 84 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_2_intf(this_ + ym3812.m_fm)) + 16)).call(t1_, 84 * Ymfm_fm_h.fm_engine_base_opl_registers_base_2_clock_prescale(this_ + ym3812.m_fm));
        // write to FM
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_write(this_ + ym3812.m_fm, ldu8(this_ + ym3812.m_address), data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ym3812_write(int this_, int offset, int data) {
        switch (offset & 1) {
        case 0:
            ym3812_write_address(this_, data);
            break;
        case 1:
            ym3812_write_data(this_, data);
            break;
        }
    }

    /**
     * generate - generate samples of sound
     */
    public static void ym3812_generate(int this_, int output, int numsamples) {
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_1.SIZEOF) {
            // clock the system
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_clock(this_ + ym3812.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_ALL_CHANNELS);
            // update the FM content; mixing details for YM3812 need verification
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_2_output(this_ + ym3812.m_fm, Ymfm_h.ymfm_output_1_clear(output), 1, 32767, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_ALL_CHANNELS);
            // YM3812 uses an external DAC (YM3014) with mantissa/exponent format
            // convert to 10.3 floating point value and back to simulate truncation
            Ymfm_h.ymfm_output_1_roundtrip_fp(output);
        }
    }

    /**
     * YMF262
     * ymf262 - constructor
     */
    public static void ymf262_ymf262(int this_, int intf) {
        st16(this_ + ymf262.m_address, 0);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_fm_engine_base(this_ + ymf262.m_fm, intf);
    }

    public static int ymf262_ymf262_new(int this_, int intf) {
        ymf262_ymf262(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void ymf262_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_reset(this_ + ymf262.m_fm);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ymf262_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + ymf262.m_address);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_save_restore(this_ + ymf262.m_fm, state);
    }

    /**
     * read_status - read the status register
     */
    public static int ymf262_read_status(int this_) {
        return Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_status(this_ + ymf262.m_fm);
    }

    /**
     * read - handle a read from the device
     */
    public static int ymf262_read(int this_, int offset) {
        final int fp = enter(16);
        int result = 0xff;
        switch (offset & 3) {
        case 0:
            result = ymf262_read_status(this_);
            break;
        case 1:
        case 2:
        case 3:
            Ymfm_h.debug_log_unexpected_read_write_char_const_39_unsigned_int(s_15, st32a(fp + 0, offset & 3));
            break;
        }
        leave(fp + 16);
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void ymf262_write_address(int this_, int data) {
        int t1_ = 0;
        // YMF262 doesn't expose a busy signal, but it does indicate that
        // address writes should be no faster than every 32 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf262.m_fm)) + 16)).call(t1_, 32 * Ymfm_fm_h.fm_engine_base_opl_registers_base_3_clock_prescale(this_ + ymf262.m_fm));
        // just set the address
        st16(this_ + ymf262.m_address, data);
    }

    /**
     * write_data - handle a write to the data
     * register
     */
    public static void ymf262_write_data(int this_, int data) {
        int t1_ = 0;
        // YMF262 doesn't expose a busy signal, but it does indicate that
        // data writes should be no faster than every 32 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf262.m_fm)) + 16)).call(t1_, 32 * Ymfm_fm_h.fm_engine_base_opl_registers_base_3_clock_prescale(this_ + ymf262.m_fm));
        // write to FM
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_write(this_ + ymf262.m_fm, ldu16(this_ + ymf262.m_address), data);
    }

    /**
     * write_address_hi - handle a write to the upper
     * address register
     */
    public static void ymf262_write_address_hi(int this_, int data) {
        int t1_ = 0;
        // YMF262 doesn't expose a busy signal, but it does indicate that
        // address writes should be no faster than every 32 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf262.m_fm)) + 16)).call(t1_, 32 * Ymfm_fm_h.fm_engine_base_opl_registers_base_3_clock_prescale(this_ + ymf262.m_fm));
        // just set the address
        st16(this_ + ymf262.m_address, data | 0x100);
        // tests reveal that in compatibility mode, upper bit is masked
        // except for register 0x105
        if (Ymfm_opl_h.opl_registers_base_3_newflag(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(this_ + ymf262.m_fm)) == 0 && ldu16(this_ + ymf262.m_address) != 0x105) {
            st16(this_ + ymf262.m_address, ldu16(this_ + ymf262.m_address) & 0xff);
        }
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ymf262_write(int this_, int offset, int data) {
        switch (offset & 3) {
        case 0:
            ymf262_write_address(this_, data);
            break;
        case 1:
            ymf262_write_data(this_, data);
            break;
        case 2:
            ymf262_write_address_hi(this_, data);
            break;
        case 3:
            ymf262_write_data(this_, data);
            break;
        }
    }

    /**
     * generate - generate samples of sound
     */
    public static void ymf262_generate(int this_, int output, int numsamples, int lpHasdata) {
        int hasdata = 0;
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_4.SIZEOF) {
            // clock the system
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_clock(this_ + ymf262.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
            // update the FM content; mixing details for YMF262 need verification
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_output(this_ + ymf262.m_fm, Ymfm_h.ymfm_output_4_clear(output), 0, 32767, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
            // YMF262 output is 16-bit offset serial via YAC512 DAC
            Ymfm_h.ymfm_output_4_clamp16(output);
            hasdata |= ld32(output + ymfm_output_4.data) | ld32(output + ymfm_output_4.data + 4) | ld32(output + ymfm_output_4.data + 8) | ld32(output + ymfm_output_4.data + 12);
        }
        if (lpHasdata != 0) {
            st32(lpHasdata, hasdata);
        }
    }

    /**
     * YMF289B
     * YMF289B is a YMF262 with the following changes:
     * * "Power down" mode added
     * * Bulk register clear added
     * * Busy flag added to the status register
     * * Shorter busy times
     * * All registers can be read
     * * Only 2 outputs exposed
     * ymf289b - constructor
     */
    public static void ymf289b_ymf289b(int this_, int intf) {
        st16(this_ + ymf289b.m_address, 0);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_fm_engine_base(this_ + ymf289b.m_fm, intf);
    }

    public static int ymf289b_ymf289b_new(int this_, int intf) {
        ymf289b_ymf289b(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void ymf289b_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_reset(this_ + ymf289b.m_fm);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ymf289b_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + ymf289b.m_address);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_save_restore(this_ + ymf289b.m_fm, state);
    }

    /**
     * read_status - read the status register
     */
    public static int ymf289b_read_status(int this_) {
        int t1_ = 0;
        int result = Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_status(this_ + ymf289b.m_fm);
        // YMF289B adds a busy flag
        if (Ymfm_opl_h.ymf289b_ymf289b_mode(this_) != 0 && Fn.I_I(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf289b.m_fm)) + 20)).call(t1_) != 0) {
            result = result | Ymfm_opl_h.ymf289b_STATUS_BUSY_FLAGS;
        }
        return result;
    }

    /**
     * read_data - read the data register
     */
    public static int ymf289b_read_data(int this_) {
        int result = 0xff;
        // YMF289B can read register data back
        if (Ymfm_opl_h.ymf289b_ymf289b_mode(this_) != 0) {
            result = Ymfm_opl_h.opl_registers_base_3_read(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(this_ + ymf289b.m_fm), ldu16(this_ + ymf289b.m_address));
        }
        return result;
    }

    /**
     * read - handle a read from the device
     */
    public static int ymf289b_read(int this_, int offset) {
        final int fp = enter(16);
        int result = 0xff;
        switch (offset & 3) {
        case 0:
            result = ymf289b_read_status(this_);
            break;
        case 1:
            result = ymf289b_read_data(this_);
            break;
        case 2:
        case 3:
            Ymfm_h.debug_log_unexpected_read_write_char_const_40_unsigned_int(s_16, st32a(fp + 0, offset & 3));
            break;
        }
        leave(fp + 16);
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void ymf289b_write_address(int this_, int data) {
        int t1_ = 0;
        st16(this_ + ymf289b.m_address, data);
        // count busy time
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf289b.m_fm)) + 16)).call(t1_, 56);
    }

    /**
     * write_data - handle a write to the data
     * register
     */
    public static void ymf289b_write_data(int this_, int data) {
        int t1_ = 0;
        // write to FM
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_write(this_ + ymf289b.m_fm, ldu16(this_ + ymf289b.m_address), data);
        // writes to 0x108 with the CLR flag set clear the registers
        if (ldu16(this_ + ymf289b.m_address) == 0x108 && Ymfm_h.bitfield(data, 2, 1) != 0) {
            opl_registers_base_3_reset(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(this_ + ymf289b.m_fm));
        }
        // count busy time
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf289b.m_fm)) + 16)).call(t1_, 56);
    }

    /**
     * write_address_hi - handle a write to the upper
     * address register
     */
    public static void ymf289b_write_address_hi(int this_, int data) {
        int t1_ = 0;
        // just set the address
        st16(this_ + ymf289b.m_address, data | 0x100);
        // tests reveal that in compatibility mode, upper bit is masked
        // except for register 0x105
        if (Ymfm_opl_h.opl_registers_base_3_newflag(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(this_ + ymf289b.m_fm)) == 0 && ldu16(this_ + ymf289b.m_address) != 0x105) {
            st16(this_ + ymf289b.m_address, ldu16(this_ + ymf289b.m_address) & 0xff);
        }
        // count busy time
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_3_intf(this_ + ymf289b.m_fm)) + 16)).call(t1_, 56);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ymf289b_write(int this_, int offset, int data) {
        switch (offset & 3) {
        case 0:
            ymf289b_write_address(this_, data);
            break;
        case 1:
            ymf289b_write_data(this_, data);
            break;
        case 2:
            ymf289b_write_address_hi(this_, data);
            break;
        case 3:
            ymf289b_write_data(this_, data);
            break;
        }
    }

    /**
     * generate - generate samples of sound
     */
    public static void ymf289b_generate(int this_, int output, int numsamples) {
        final int fp = enter(16);
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_4.SIZEOF) {
            // clock the system
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_clock(this_ + ymf289b.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
            // update the FM content; mixing details for YMF262 need verification
            final int full = fp + 0;
            Ymfm_h.ymfm_output_4_ymfm_output(full);
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_3_output(this_ + ymf289b.m_fm, Ymfm_h.ymfm_output_4_clear(full), 0, 32767, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
            // YMF278B output is 16-bit offset serial via YAC512 DAC, but
            // only 2 of the 4 outputs are exposed
            st32(output + ymfm_output_4.data, ld32(full + ymfm_output_4.data));
            st32(output + ymfm_output_4.data + 4, ld32(full + ymfm_output_4.data + 4));
            Ymfm_h.ymfm_output_4_clamp16(output);
        }
        leave(fp + 16);
    }

    /**
     * YMF278B
     * ymf278b - constructor
     */
    public static void ymf278b_ymf278b(int this_, int intf) {
        st16(this_ + ymf278b.m_address, 0);
        st32(this_ + ymf278b.m_fm_pos, 0);
        st32(this_ + ymf278b.m_load_remaining, 0);
        st8(this_ + ymf278b.m_next_status_id, 0);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_fm_engine_base(this_ + ymf278b.m_fm, intf);
        Ymfm_pcm.pcm_engine_pcm_engine(this_ + ymf278b.m_pcm, intf);
    }

    public static int ymf278b_ymf278b_new(int this_, int intf) {
        ymf278b_ymf278b(this_, intf);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void ymf278b_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_reset(this_ + ymf278b.m_fm);
        Ymfm_pcm.pcm_engine_reset(this_ + ymf278b.m_pcm);
        // next status read will return ID
        st8(this_ + ymf278b.m_next_status_id, 1);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void ymf278b_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + ymf278b.m_address);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + ymf278b.m_fm_pos);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + ymf278b.m_load_remaining);
        Ymfm_h.ymfm_saved_state_save_restore_bool(state, this_ + ymf278b.m_next_status_id);
        Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_save_restore(this_ + ymf278b.m_fm, state);
        Ymfm_pcm.pcm_engine_save_restore(this_ + ymf278b.m_pcm, state);
    }

    /**
     * read_status - read the status register
     */
    public static int ymf278b_read_status(int this_) {
        int t1_ = 0;
        int result = 0;
        // first status read after initialization returns a chip ID, which
        // varies based on the "new" flags, indicating the mode
        if (ldu8(this_ + ymf278b.m_next_status_id) != 0) {
            if (Ymfm_opl_h.opl_registers_base_4_new2flag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) != 0) {
                result = 0x02;
            } else if (Ymfm_opl_h.opl_registers_base_4_newflag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) != 0) {
                result = 0x00;
            } else {
                result = 0x06;
            }
            st8(this_ + ymf278b.m_next_status_id, 0);
        } else {
            result = Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_status(this_ + ymf278b.m_fm);
            if (Fn.I_I(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_4_intf(this_ + ymf278b.m_fm)) + 20)).call(t1_) != 0) {
                result = result | Ymfm_opl_h.ymf278b_STATUS_BUSY;
            }
            if (ld32(this_ + ymf278b.m_load_remaining) != 0) {
                result = result | Ymfm_opl_h.ymf278b_STATUS_LD;
            }
            // if new2 flag is not set, we're in OPL2 or OPL3 mode
            if (Ymfm_opl_h.opl_registers_base_4_new2flag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) == 0) {
                result = result & ~(Ymfm_opl_h.ymf278b_STATUS_BUSY | Ymfm_opl_h.ymf278b_STATUS_LD);
            }
        }
        return result;
    }

    /**
     * write_data_pcm - handle a write to the PCM data
     * register
     */
    public static int ymf278b_read_data_pcm(int this_) {
        // read from PCM
        if (Ymfm_h.bitfield(ldu16(this_ + ymf278b.m_address), 9, 1) != 0) {
            int result = Ymfm_pcm.pcm_engine_read(this_ + ymf278b.m_pcm, ldu16(this_ + ymf278b.m_address) & 0xff);
            if ((ldu16(this_ + ymf278b.m_address) & 0xff) == 0x02) {
                result = result | 0x20;
            }
            return result;
        }
        return 0;
    }

    /**
     * read - handle a read from the device
     */
    public static int ymf278b_read(int this_, int offset) {
        final int fp = enter(16);
        int result = 0xff;
        switch (offset & 7) {
        case 0:
            result = ymf278b_read_status(this_);
            break;
        case 5:
            result = ymf278b_read_data_pcm(this_);
            break;
        default:
            Ymfm_h.debug_log_unexpected_read_write_char_const_40_unsigned_int(s_17, st32a(fp + 0, offset & 3));
            break;
        }
        leave(fp + 16);
        return result;
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void ymf278b_write_address(int this_, int data) {
        // just set the address
        st16(this_ + ymf278b.m_address, data);
    }

    /**
     * write_data - handle a write to the data
     * register
     */
    public static void ymf278b_write_data(int this_, int data) {
        int t1_ = 0;
        // write to FM
        if (Ymfm_h.bitfield(ldu16(this_ + ymf278b.m_address), 9, 1) == 0) {
            int old = Ymfm_opl_h.opl_registers_base_4_new2flag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) & 0xff;
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_write(this_ + ymf278b.m_fm, ldu16(this_ + ymf278b.m_address), data);
            // changing NEW2 from 0->1 causes the next status read to
            // return the chip ID
            if (old == 0 && Ymfm_opl_h.opl_registers_base_4_new2flag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) != 0) {
                st8(this_ + ymf278b.m_next_status_id, 1);
            }
        }
        // BUSY goes for 56 clocks on FM writes
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_4_intf(this_ + ymf278b.m_fm)) + 16)).call(t1_, 56);
    }

    /**
     * write_address_hi - handle a write to the upper
     * address register
     */
    public static void ymf278b_write_address_hi(int this_, int data) {
        // just set the address
        st16(this_ + ymf278b.m_address, data | 0x100);
        // YMF262, in compatibility mode, treats the upper bit as masked
        // except for register 0x105; assuming YMF278B works the same way?
        if (Ymfm_opl_h.opl_registers_base_4_newflag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) == 0 && ldu16(this_ + ymf278b.m_address) != 0x105) {
            st16(this_ + ymf278b.m_address, ldu16(this_ + ymf278b.m_address) & 0xff);
        }
    }

    /**
     * write_address_pcm - handle a write to the upper
     * address register
     */
    public static void ymf278b_write_address_pcm(int this_, int data) {
        // just set the address
        st16(this_ + ymf278b.m_address, data | 0x200);
    }

    /**
     * write_data_pcm - handle a write to the PCM data
     * register
     */
    public static void ymf278b_write_data_pcm(int this_, int data) {
        int t1_ = 0;
        // ignore data writes if new2 is not yet set
        if (Ymfm_opl_h.opl_registers_base_4_new2flag(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(this_ + ymf278b.m_fm)) == 0) {
            return;
        }
        // write to FM
        if (Ymfm_h.bitfield(ldu16(this_ + ymf278b.m_address), 9, 1) != 0) {
            int addr = ldu16(this_ + ymf278b.m_address) & 0xff;
            Ymfm_pcm.pcm_engine_write(this_ + ymf278b.m_pcm, addr, data);
            // writes to the waveform number cause loads to happen for "about 300usec"
            // which is ~13 samples at the nominal output frequency of 44.1kHz
            if (addr >= 0x08 && addr <= 0x1f) {
                st32(this_ + ymf278b.m_load_remaining, 13);
            }
        }
        // BUSY goes for 88 clocks on PCM writes
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opl_registers_base_4_intf(this_ + ymf278b.m_fm)) + 16)).call(t1_, 88);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void ymf278b_write(int this_, int offset, int data) {
        final int fp = enter(16);
        switch (offset & 7) {
        case 0:
            ymf278b_write_address(this_, data);
            break;
        case 1:
            ymf278b_write_data(this_, data);
            break;
        case 2:
            ymf278b_write_address_hi(this_, data);
            break;
        case 3:
            ymf278b_write_data(this_, data);
            break;
        case 4:
            ymf278b_write_address_pcm(this_, data);
            break;
        case 5:
            ymf278b_write_data_pcm(this_, data);
            break;
        default:
            Ymfm_h.debug_log_unexpected_read_write_char_const_39_unsigned_int(s_18, st32a(fp + 0, offset & 7));
            break;
        }
        leave(fp + 16);
    }

    /**
     * generate - generate one sample of sound
     */
    public static void ymf278b_generate(int this_, int output, int numsamples) {
        final int fp = enter(48);
        final int numsamples_p = fp + 0;
        st32(numsamples_p, numsamples);
        int pcm_l = lds16(generate_s_mix_scale + Ymfm_pcm_h.pcm_registers_mix_pcm_l(Ymfm_pcm_h.pcm_engine_regs(this_ + ymf278b.m_pcm)) * 2);
        int pcm_r = lds16(generate_s_mix_scale + Ymfm_pcm_h.pcm_registers_mix_pcm_r(Ymfm_pcm_h.pcm_engine_regs(this_ + ymf278b.m_pcm)) * 2);
        int fm_l = lds16(generate_s_mix_scale + Ymfm_pcm_h.pcm_registers_mix_fm_l(Ymfm_pcm_h.pcm_engine_regs(this_ + ymf278b.m_pcm)) * 2);
        int fm_r = lds16(generate_s_mix_scale + Ymfm_pcm_h.pcm_registers_mix_fm_r(Ymfm_pcm_h.pcm_engine_regs(this_ + ymf278b.m_pcm)) * 2);
        for (int samp = 0; Integer.compareUnsigned(samp, ld32(numsamples_p)) < 0; samp++, output += ymfm_output_6.SIZEOF) {
            // clock the system
            st32(this_ + ymf278b.m_fm_pos, ld32(this_ + ymf278b.m_fm_pos) + Ymfm_opl_h.ymf278b_FM_EXTRA_SAMPLE_STEP);
            if (Integer.compareUnsigned(ld32(this_ + ymf278b.m_fm_pos), Ymfm_opl_h.ymf278b_FM_EXTRA_SAMPLE_THRESH) >= 0) {
                Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_clock(this_ + ymf278b.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
                st32(this_ + ymf278b.m_fm_pos, ld32(this_ + ymf278b.m_fm_pos) - Ymfm_opl_h.ymf278b_FM_EXTRA_SAMPLE_THRESH);
            }
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_clock(this_ + ymf278b.m_fm, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
            Ymfm_pcm.pcm_engine_clock(this_ + ymf278b.m_pcm, Ymfm_pcm_h.pcm_engine_ALL_CHANNELS);
            // update the FM content; mixing details for YMF278B need verification
            final int fmout = fp + 4;
            Ymfm_h.ymfm_output_4_ymfm_output(fmout);
            Ymfm_fm_ipp.fm_engine_base_opl_registers_base_4_output(this_ + ymf278b.m_fm, Ymfm_h.ymfm_output_4_clear(fmout), 0, 32767, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
            // update the PCM content
            final int pcmout = fp + 20;
            Ymfm_h.ymfm_output_4_ymfm_output(pcmout);
            Ymfm_pcm.pcm_engine_output(this_ + ymf278b.m_pcm, Ymfm_h.ymfm_output_4_clear(pcmout), Ymfm_pcm_h.pcm_engine_ALL_CHANNELS);
            // DO0 output: FM channels 2+3 only
            st32(output + ymfm_output_6.data, ld32(fmout + ymfm_output_4.data + 8));
            st32(output + ymfm_output_6.data + 4, ld32(fmout + ymfm_output_4.data + 12));
            // DO1 output: wavetable channels 2+3 only
            st32(output + ymfm_output_6.data + 8, ld32(pcmout + ymfm_output_4.data + 8));
            st32(output + ymfm_output_6.data + 12, ld32(pcmout + ymfm_output_4.data + 12));
            // DO2 output: mixed FM channels 0+1 and wavetable channels 0+1
            st32(output + ymfm_output_6.data + 16, ld32(fmout + ymfm_output_4.data) * fm_l + ld32(pcmout + ymfm_output_4.data) * pcm_l >> 11);
            st32(output + ymfm_output_6.data + 20, ld32(fmout + ymfm_output_4.data + 4) * fm_r + ld32(pcmout + ymfm_output_4.data + 4) * pcm_r >> 11);
            // YMF278B output is 16-bit 2s complement serial
            Ymfm_h.ymfm_output_6_clamp16(output);
        }
        // decrement the load waiting count
        if (ld32(this_ + ymf278b.m_load_remaining) != 0) {
            st32(this_ + ymf278b.m_load_remaining, ld32(this_ + ymf278b.m_load_remaining) - ld32(Algorithm_std.min_unsigned_int(this_ + ymf278b.m_load_remaining, numsamples_p)));
        }
        leave(fp + 48);
    }

    /**
     * OPLL BASE
     * opll_base - constructor
     */
    public static void opll_base_opll_base(int this_, int intf, int instrument_data) {
        st8(this_ + opll_base.m_address, 0);
        Ymfm_fm_ipp.fm_engine_base_opll_registers_fm_engine_base(this_ + opll_base.m_fm, intf);
        Ymfm_opl_h.opll_registers_set_instrument_data(Ymfm_fm_h.fm_engine_base_opll_registers_regs(this_ + opll_base.m_fm), instrument_data);
    }

    public static int opll_base_opll_base_new(int this_, int intf, int instrument_data) {
        opll_base_opll_base(this_, intf, instrument_data);
        return this_;
    }

    /**
     * reset - reset the system
     */
    public static void opll_base_reset(int this_) {
        // reset the engines
        Ymfm_fm_ipp.fm_engine_base_opll_registers_reset(this_ + opll_base.m_fm);
    }

    /**
     * save_restore - save or restore the data
     */
    public static void opll_base_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + opll_base.m_address);
        Ymfm_fm_ipp.fm_engine_base_opll_registers_save_restore(this_ + opll_base.m_fm, state);
    }

    /**
     * write_address - handle a write to the address
     * register
     */
    public static void opll_base_write_address(int this_, int data) {
        int t1_ = 0;
        // OPLL doesn't expose a busy signal, but datasheets are pretty consistent
        // in indicating that address writes should be no faster than every 12 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opll_registers_intf(this_ + opll_base.m_fm)) + 16)).call(t1_, 12);
        // just set the address
        st8(this_ + opll_base.m_address, data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void opll_base_write_data(int this_, int data) {
        int t1_ = 0;
        // OPLL doesn't expose a busy signal, but datasheets are pretty consistent
        // in indicating that address writes should be no faster than every 84 clocks
        Fn.V_II(ld32(ld32(t1_ = Ymfm_fm_h.fm_engine_base_opll_registers_intf(this_ + opll_base.m_fm)) + 16)).call(t1_, 84);
        // write to FM
        Ymfm_fm_ipp.fm_engine_base_opll_registers_write(this_ + opll_base.m_fm, ldu8(this_ + opll_base.m_address), data);
    }

    /**
     * write - handle a write to the register
     * interface
     */
    public static void opll_base_write(int this_, int offset, int data) {
        switch (offset & 1) {
        case 0:
            opll_base_write_address(this_, data);
            break;
        case 1:
            opll_base_write_data(this_, data);
            break;
        }
    }

    /**
     * generate - generate one sample of sound
     */
    public static void opll_base_generate(int this_, int output, int numsamples) {
        for (int samp = 0; Integer.compareUnsigned(samp, numsamples) < 0; samp++, output += ymfm_output_2.SIZEOF) {
            // clock the system
            Ymfm_fm_ipp.fm_engine_base_opll_registers_clock(this_ + opll_base.m_fm, Ymfm_fm_h.fm_engine_base_opll_registers_ALL_CHANNELS);
            // update the FM content; OPLL has a built-in 9-bit DAC
            Ymfm_fm_ipp.fm_engine_base_opll_registers_output(this_ + opll_base.m_fm, Ymfm_h.ymfm_output_2_clear(output), 5, 256, Ymfm_fm_h.fm_engine_base_opll_registers_ALL_CHANNELS);
            // final output is multiplexed; we don't simulate that here except
            // to average over everything
            st32(output + ymfm_output_2.data, ld32(output + ymfm_output_2.data) * 128 / 9);
            st32(output + ymfm_output_2.data + 4, ld32(output + ymfm_output_2.data + 4) * 128 / 9);
        }
    }

    /**
     * YM2413
     * ym2413 - constructor
     */
    public static void ym2413_ym2413(int this_, int intf, int instrument_data) {
        opll_base_opll_base(this_, intf, instrument_data != 0 ? instrument_data : ym2413_s_default_instruments);
    }

    public static int ym2413_ym2413_new(int this_, int intf, int instrument_data) {
        ym2413_ym2413(this_, intf, instrument_data);
        return this_;
    }

    /**
     * YM2423
     * ym2423 - constructor
     */
    public static void ym2423_ym2423(int this_, int intf, int instrument_data) {
        opll_base_opll_base(this_, intf, instrument_data != 0 ? instrument_data : ym2423_s_default_instruments);
    }

    public static int ym2423_ym2423_new(int this_, int intf, int instrument_data) {
        ym2423_ym2423(this_, intf, instrument_data);
        return this_;
    }

    /**
     * YMF281
     * ymf281 - constructor
     */
    public static void ymf281_ymf281(int this_, int intf, int instrument_data) {
        opll_base_opll_base(this_, intf, instrument_data != 0 ? instrument_data : ymf281_s_default_instruments);
    }

    public static int ymf281_ymf281_new(int this_, int intf, int instrument_data) {
        ymf281_ymf281(this_, intf, instrument_data);
        return this_;
    }

    /**
     * DS1001
     * ds1001 - constructor
     */
    public static void ds1001_ds1001(int this_, int intf, int instrument_data) {
        opll_base_opll_base(this_, intf, instrument_data != 0 ? instrument_data : ds1001_s_default_instruments);
    }

    public static int ds1001_ds1001_new(int this_, int intf, int instrument_data) {
        ds1001_ds1001(this_, intf, instrument_data);
        return this_;
    }

    public static void opl_registers_base_4_opl_registers_base(int this_) {
        final int fp = enter(16);
        Ymfm_fm_h.fm_registers_base_fm_registers_base(this_);
        st16(this_ + opl_registers_base_4.m_lfo_am_counter, 0);
        st16(this_ + opl_registers_base_4.m_lfo_pm_counter, 0);
        st32(this_ + opl_registers_base_4.m_noise_lfsr, 1);
        st8(this_ + opl_registers_base_4.m_lfo_am, 0);
        // create these pointers to appease overzealous compilers checking array
        // bounds in unreachable code (looking at you, clang)
        int wf0 = this_ + opl_registers_base_4.m_waveform;
        int wf1 = this_ + opl_registers_base_4.m_waveform + 2048;
        int wf2 = this_ + opl_registers_base_4.m_waveform + 4096;
        int wf3 = this_ + opl_registers_base_4.m_waveform + 6144;
        int wf4 = this_ + opl_registers_base_4.m_waveform + 8192;
        int wf5 = this_ + opl_registers_base_4.m_waveform + 10240;
        int wf6 = this_ + opl_registers_base_4.m_waveform + 12288;
        int wf7 = this_ + opl_registers_base_4.m_waveform + 14336;
        // create the waveforms
        for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
            st16(wf0 + index * 2, (Ymfm_fm_ipp.abs_sin_attenuation(index) | Ymfm_h.bitfield(index, 9, 1) << 15) & 0xffff);
        }
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_4_WAVEFORMS, 4) >= 0) {
            final int zeroval_p = fp + 0;
            st16(zeroval_p, ldu16(wf0));
            for (int index = 0; Integer.compareUnsigned(index, Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH) < 0; index++) {
                st16(wf1 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2));
                st16(wf2 + index * 2, ldu16(wf0 + index * 2) & 0x7fff);
                st16(wf3 + index * 2, Ymfm_h.bitfield(index, 8, 1) != 0 ? ldu16(zeroval_p) : ldu16(wf0 + index * 2) & 0x7fff);
                if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_4_WAVEFORMS, 8) >= 0) {
                    st16(wf4 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + index * 2 * 2));
                    st16(wf5 + index * 2, ldu16(Ymfm_h.bitfield(index, 9, 1) != 0 ? zeroval_p : wf0 + (index * 2 & 0x1ff) * 2));
                    st16(wf6 + index * 2, Ymfm_h.bitfield(index, 9, 1) << 15 & 0xffff);
                    st16(wf7 + index * 2, (Ymfm_h.bitfield(index, 9, 1) != 0 ? index ^ 0x13ff : index) << 3 & 0xffff);
                }
            }
        }
        // OPL3/OPL4 have dynamic operators, so initialize the fourop_enable value here
        // since operator_map() is called right away, prior to reset()
        if (4 > 2) {
            st8(this_ + opl_registers_base_4.m_regdata + 260, 0);
        }
        leave(fp + 16);
    }

    public static int opl_registers_base_4_opl_registers_base_new(int this_) {
        opl_registers_base_4_opl_registers_base(this_);
        return this_;
    }

    public static void opl_registers_base_4_reset(int this_) {
        final int fp = enter(16);
        Algorithm_std.fill_n_unsigned_char_unsigned_int_int(this_ + opl_registers_base_4.m_regdata, ld32(Ymfm_opl_h.opl_registers_base_4_REGISTERS), st32a(fp + 0, 0));
        leave(fp + 16);
    }

    public static void opl_registers_base_4_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_4.m_lfo_am_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + opl_registers_base_4.m_lfo_pm_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + opl_registers_base_4.m_lfo_am);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + opl_registers_base_4.m_noise_lfsr);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char_512(state, this_ + opl_registers_base_4.m_regdata);
    }

    public static void opl_registers_base_4_operator_map(int this_, int dest) {
        if (4 <= 2) {
            // OPL/OPL2 has a fixed map, all 2 operators
            copy(dest, op_map_s_fixed_map_2_3_4_5, opl_registers_base_4_operator_mapping.SIZEOF);
        } else {
            // OPL3/OPL4 can be configured for 2 or 4 operators
            int fourop = Ymfm_opl_h.opl_registers_base_4_fourop_enable(this_);
            st32(dest + opl_registers_base_4_operator_mapping.chan, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 6, 9) : Ymfm_fm_h.fm_registers_base_operator_list(0, 3, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 4, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 7, 10) : Ymfm_fm_h.fm_registers_base_operator_list(1, 4, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 8, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 8, 11) : Ymfm_fm_h.fm_registers_base_operator_list(2, 5, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 12, Ymfm_h.bitfield(fourop, 0, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(6, 9, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 16, Ymfm_h.bitfield(fourop, 1, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(7, 10, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 20, Ymfm_h.bitfield(fourop, 2, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(8, 11, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 24, Ymfm_fm_h.fm_registers_base_operator_list(12, 15, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 28, Ymfm_fm_h.fm_registers_base_operator_list(13, 16, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 32, Ymfm_fm_h.fm_registers_base_operator_list(14, 17, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 36, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 24, 27) : Ymfm_fm_h.fm_registers_base_operator_list(18, 21, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 40, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 25, 28) : Ymfm_fm_h.fm_registers_base_operator_list(19, 22, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 44, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 26, 29) : Ymfm_fm_h.fm_registers_base_operator_list(20, 23, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 48, Ymfm_h.bitfield(fourop, 3, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(24, 27, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 52, Ymfm_h.bitfield(fourop, 4, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(25, 28, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 56, Ymfm_h.bitfield(fourop, 5, 1) != 0 ? Ymfm_fm_h.fm_registers_base_operator_list(0xff, 0xff, 0xff, 0xff) : Ymfm_fm_h.fm_registers_base_operator_list(26, 29, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 60, Ymfm_fm_h.fm_registers_base_operator_list(30, 33, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 64, Ymfm_fm_h.fm_registers_base_operator_list(31, 34, 0xff, 0xff));
            st32(dest + opl_registers_base_4_operator_mapping.chan + 68, Ymfm_fm_h.fm_registers_base_operator_list(32, 35, 0xff, 0xff));
        }
    }

    public static int opl_registers_base_4_write(int this_, int index, int data, int channel, int opmask) {
        // writes to the mode register with high bit set ignore the low bits
        if (index == Ymfm_opl_h.opl_registers_base_4_REG_MODE && Ymfm_h.bitfield(data, 7, 1) != 0) {
            st8(this_ + opl_registers_base_4.m_regdata + index, ldu8(this_ + opl_registers_base_4.m_regdata + index) | 0x80);
        } else {
            st8(this_ + opl_registers_base_4.m_regdata + index, data);
        }
        // handle writes to the rhythm keyons
        if (index == 0xbd) {
            st32(channel, Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL);
            st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? Ymfm_h.bitfield(data, 0, 5) : 0);
            return 1;
        }
        // handle writes to the channel keyons
        if ((index & 0xf0) == 0xb0) {
            st32(channel, index & 0x0f);
            if (Integer.compareUnsigned(ld32(channel), 9) < 0) {
                if (true) {
                    st32(channel, ld32(channel) + 9 * Ymfm_h.bitfield(index, 8, 1));
                }
                st32(opmask, Ymfm_h.bitfield(data, 5, 1) != 0 ? 15 : 0);
                return 1;
            }
        }
        return 0;
    }

    public static int opl_registers_base_4_clock_noise_and_lfo(int this_) {
        return opl_clock_noise_and_lfo(this_ + opl_registers_base_4.m_noise_lfsr, this_ + opl_registers_base_4.m_lfo_am_counter, this_ + opl_registers_base_4.m_lfo_pm_counter, this_ + opl_registers_base_4.m_lfo_am, Ymfm_opl_h.opl_registers_base_4_lfo_am_depth(this_), Ymfm_opl_h.opl_registers_base_4_lfo_pm_depth(this_));
    }

    public static void opl_registers_base_4_cache_operator_data(int this_, int choffs, int opoffs, int cache) {
        // set up the easy stuff
        st32(cache + opdata_cache.waveform, this_ + opl_registers_base_4.m_waveform + Integer.remainderUnsigned(Ymfm_opl_h.opl_registers_base_4_op_waveform(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_WAVEFORMS) * 2048);
        // get frequency from the channel
        int block_freq = ld32(st32a(cache + opdata_cache.block_freq, Ymfm_opl_h.opl_registers_base_4_ch_block_freq(this_, choffs)));
        // compute the keycode: block_freq is:
        // 111  |
        // 21098|76543210
        // BBBFF|FFFFFFFF
        // ^^^??
        // the 4-bit keycode uses the top 3 bits plus one of the next two bits
        int keycode = Ymfm_h.bitfield(block_freq, 10, 3) << 1;
        // lowest bit is determined by note_select(); note that it is
        // actually reversed from what the manual says, however
        keycode |= Ymfm_h.bitfield(block_freq, 9 - Ymfm_opl_h.opl_registers_base_4_note_select(this_), 1);
        // no detune adjustment on OPL
        st32(cache + opdata_cache.detune, 0);
        // multiple value, as an x.1 value (0 means 0.5)
        // replace the low bit with a table lookup to give 0,1,2,3,4,5,6,7,8,9,10,10,12,12,15,15
        int multiple = Ymfm_opl_h.opl_registers_base_4_op_multiple(this_, opoffs);
        st32(cache + opdata_cache.multiple, (multiple & 0xe | Ymfm_h.bitfield(0xc2aa, multiple, 1)) * 2);
        if (ld32(cache + opdata_cache.multiple) == 0) {
            st32(cache + opdata_cache.multiple, 1);
        }
        // phase step, or PHASE_STEP_DYNAMIC if PM is active; this depends on block_freq, detune,
        // and multiple, so compute it after we've done those
        if (Ymfm_opl_h.opl_registers_base_4_op_lfo_pm_enable(this_, opoffs) == 0) {
            st32(cache + opdata_cache.phase_step, opl_registers_base_4_compute_phase_step(this_, choffs, opoffs, cache, 0));
        } else {
            st32(cache + opdata_cache.phase_step, Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC);
        }
        // total level, scaled by 8
        st32(cache + opdata_cache.total_level, Ymfm_opl_h.opl_registers_base_4_op_total_level(this_, opoffs) << 3);
        // pre-add key scale level
        int ksl = Ymfm_opl_h.opl_registers_base_4_op_ksl(this_, opoffs);
        if (ksl != 0) {
            st32(cache + opdata_cache.total_level, ld32(cache + opdata_cache.total_level) + (opl_key_scale_atten(Ymfm_h.bitfield(block_freq, 10, 3), Ymfm_h.bitfield(block_freq, 6, 4)) << ksl));
        }
        // 4-bit sustain level, but 15 means 31 so effectively 5 bits
        st32(cache + opdata_cache.eg_sustain, Ymfm_opl_h.opl_registers_base_4_op_sustain_level(this_, opoffs));
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) | ld32(cache + opdata_cache.eg_sustain) + 1 & 0x10);
        st32(cache + opdata_cache.eg_sustain, ld32(cache + opdata_cache.eg_sustain) << 5);
        // determine KSR adjustment for enevlope rates
        int ksrval = keycode >>> 2 * (Ymfm_opl_h.opl_registers_base_4_op_ksr(this_, opoffs) ^ 1);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_4_op_attack_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_DECAY, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_4_op_decay_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_SUSTAIN, (Ymfm_opl_h.opl_registers_base_4_op_eg_sustain(this_, opoffs) != 0 ? 0 : Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_4_op_release_rate(this_, opoffs) * 4, ksrval)) & 0xff);
        st8(cache + opdata_cache.eg_rate + Ymfm_h.EG_RELEASE, Ymfm_fm_h.fm_registers_base_effective_rate(Ymfm_opl_h.opl_registers_base_4_op_release_rate(this_, opoffs) * 4, ksrval) & 0xff);
        st8(cache + opdata_cache.eg_rate, 0x3f);
    }

    public static int opl_registers_base_4_compute_phase_step(int this_, int choffs, int opoffs, int cache, int lfo_raw_pm) {
        return opl_compute_phase_step(ld32(cache + opdata_cache.block_freq), ld32(cache + opdata_cache.multiple), Ymfm_opl_h.opl_registers_base_4_op_lfo_pm_enable(this_, opoffs) != 0 ? lfo_raw_pm : 0);
    }

    public static int opl_registers_base_4_log_keyon(int this_, int choffs, int opoffs, int ret_) {
        final int fp = enter(592);
        int chnum = (choffs & 15) + 9 * Ymfm_h.bitfield(choffs, 8, 1);
        int opnum = (opoffs & 31) - 2 * ((opoffs & 31) / 8) + 18 * Ymfm_h.bitfield(opoffs, 8, 1);
        final int buffer = fp + 0;
        int end = 0;
        end += Libc.snprintf(buffer + end, 256 - end, s_0, va(chnum, opnum, Ymfm_opl_h.opl_registers_base_4_ch_block_freq(this_, choffs), Ymfm_opl_h.opl_registers_base_4_ch_feedback(this_, choffs), Ymfm_opl_h.opl_registers_base_4_ch_algorithm(this_, choffs), Ymfm_opl_h.opl_registers_base_4_op_multiple(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_total_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_ksr(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_note_select(this_), Ymfm_opl_h.opl_registers_base_4_op_ksl(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_attack_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_decay_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_release_rate(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_sustain_level(this_, opoffs), Ymfm_opl_h.opl_registers_base_4_op_eg_sustain(this_, opoffs)));
        if (Integer.compareUnsigned(Ymfm_opl_h.opl_registers_base_4_OUTPUTS, 1) > 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_1, va(Ymfm_opl_h.opl_registers_base_4_ch_output_0(this_, choffs) != 0 ? 'L' : '-', Ymfm_opl_h.opl_registers_base_4_ch_output_1(this_, choffs) != 0 ? 'R' : '-', Ymfm_opl_h.opl_registers_base_4_ch_output_2(this_, choffs) != 0 ? '0' : '-', Ymfm_opl_h.opl_registers_base_4_ch_output_3(this_, choffs) != 0 ? '1' : '-'));
        }
        if (Ymfm_opl_h.opl_registers_base_4_op_lfo_am_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_2, va(Ymfm_opl_h.opl_registers_base_4_lfo_am_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_4_op_lfo_pm_enable(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_3, va(Ymfm_opl_h.opl_registers_base_4_lfo_pm_depth(this_)));
        }
        if (Ymfm_opl_h.opl_registers_base_4_waveform_enable(this_) != 0 && Ymfm_opl_h.opl_registers_base_4_op_waveform(this_, opoffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_4, va(Ymfm_opl_h.opl_registers_base_4_op_waveform(this_, opoffs)));
        }
        if (Ymfm_opl_h.opl_registers_base_4_is_rhythm(this_, choffs) != 0) {
            end += Libc.snprintf(buffer + end, 256 - end, s_5, 0);
        }
        if (true) {
            final int map = fp + 256;
            Ymfm_opl_h.opl_registers_base_4_operator_mapping_operator_mapping(map);
            opl_registers_base_4_operator_map(this_, map);
            if (Ymfm_h.bitfield(ld32(map + opl_registers_base_4_operator_mapping.chan + chnum * 4), 16, 8) != 0xff) {
                end += Libc.snprintf(buffer + end, 256 - end, s_6, 0);
            }
        }
        String_std.string_string(fp + 328, buffer);
        copy(ret_, fp + 328, string.SIZEOF);
        leave(fp + 592);
        return ret_;
    }
}
