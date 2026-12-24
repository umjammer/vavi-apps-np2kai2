// ported from np2kai: sound/mamebsd/ymfm_fm.ipp

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Algorithm_std;
import vavi.apps.np2kai2.cxx.Array_std;
import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.cxx.String_std;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.array_fm_operator_opl_registers_base_1_4;
import vavi.apps.np2kai2.struct.array_fm_operator_opl_registers_base_2_4;
import vavi.apps.np2kai2.struct.array_fm_operator_opl_registers_base_3_4;
import vavi.apps.np2kai2.struct.array_fm_operator_opl_registers_base_4_4;
import vavi.apps.np2kai2.struct.array_fm_operator_opll_registers_4;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_channel_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_channel_opll_registers;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_engine_base_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_engine_base_opll_registers;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_1;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_2;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_3;
import vavi.apps.np2kai2.struct.fm_operator_opl_registers_base_4;
import vavi.apps.np2kai2.struct.fm_operator_opll_registers;
import vavi.apps.np2kai2.struct.opdata_cache;
import vavi.apps.np2kai2.struct.opl_registers_base_1_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_2_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_3_operator_mapping;
import vavi.apps.np2kai2.struct.opl_registers_base_4_operator_mapping;
import vavi.apps.np2kai2.struct.opll_registers_operator_mapping;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_1;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_2;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_3;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opl_registers_base_4;
import vavi.apps.np2kai2.struct.unique_ptr_fm_channel_opll_registers;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_1;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_2;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_3;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opl_registers_base_4;
import vavi.apps.np2kai2.struct.unique_ptr_fm_operator_opll_registers;
import vavi.apps.np2kai2.struct.ymfm_interface;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_fm.ipp
 */
@SuppressWarnings("unused")
public final class Ymfm_fm_ipp {

    private Ymfm_fm_ipp() {}

    public static final int output_4op_s_algorithm_ops = alloc(24, 4);
    public static final int output_4op_s_algorithm_ops_2 = alloc(24, 4);
    public static final int output_4op_s_algorithm_ops_2_3 = alloc(24, 4);
    public static final int output_4op_s_algorithm_ops_2_3_4 = alloc(24, 4);
    public static final int output_4op_s_algorithm_ops_2_3_4_5 = alloc(24, 4);
    public static final int abs_sin_attenuation_s_sin_table = alloc(512, 4);
    public static final int attenuation_to_volume_s_power_table = alloc(512, 4);
    public static final int attenuation_increment_s_increment_table = alloc(256, 4);
    public static final int detune_adjustment_s_detune_adjustment = alloc(128, 4);
    public static final int opm_key_code_to_phase_step_s_phase_step = alloc(3072, 4);
    public static final int opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts = alloc(64, 4);

    public static final int fp_fm_engine_base_opl_registers_base_1_engine_check_interrupts = fn((Fn.V_I) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_1_engine_check_interrupts);
    public static final int fp_fm_engine_base_opl_registers_base_1_engine_mode_write = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_1_engine_mode_write);
    public static final int fp_fm_engine_base_opl_registers_base_1_engine_timer_expired = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_1_engine_timer_expired);
    public static final int fp_fm_engine_base_opl_registers_base_2_engine_check_interrupts = fn((Fn.V_I) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_2_engine_check_interrupts);
    public static final int fp_fm_engine_base_opl_registers_base_2_engine_mode_write = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_2_engine_mode_write);
    public static final int fp_fm_engine_base_opl_registers_base_2_engine_timer_expired = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_2_engine_timer_expired);
    public static final int fp_fm_engine_base_opl_registers_base_3_engine_check_interrupts = fn((Fn.V_I) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_3_engine_check_interrupts);
    public static final int fp_fm_engine_base_opl_registers_base_3_engine_mode_write = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_3_engine_mode_write);
    public static final int fp_fm_engine_base_opl_registers_base_3_engine_timer_expired = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_3_engine_timer_expired);
    public static final int fp_fm_engine_base_opl_registers_base_4_engine_check_interrupts = fn((Fn.V_I) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_4_engine_check_interrupts);
    public static final int fp_fm_engine_base_opl_registers_base_4_engine_mode_write = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_4_engine_mode_write);
    public static final int fp_fm_engine_base_opl_registers_base_4_engine_timer_expired = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opl_registers_base_4_engine_timer_expired);
    public static final int fp_fm_engine_base_opll_registers_engine_check_interrupts = fn((Fn.V_I) Ymfm_fm_ipp::fm_engine_base_opll_registers_engine_check_interrupts);
    public static final int fp_fm_engine_base_opll_registers_engine_mode_write = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opll_registers_engine_mode_write);
    public static final int fp_fm_engine_base_opll_registers_engine_timer_expired = fn((Fn.V_II) Ymfm_fm_ipp::fm_engine_base_opll_registers_engine_timer_expired);

    static final int s_52e9a34d = cstr("%c%s\n");
    static final int s_174dd752 = cstr("%03X = %02X\n");

    /** initial values of the static data */
    public static void init_() {
        init16(output_4op_s_algorithm_ops, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 5 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 6 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 7 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 1 | 1 << 1 | 1 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 1 | 0 << 1 | 0 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 0 | 0 << 1 | 0 << 4 | 1 << 7 | 1 << 8 | 1 << 9, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 3 << 4 | 1 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 0 | 2 << 1 | 0 << 4 | 1 << 7 | 0 << 8 | 1 << 9);
        init16(output_4op_s_algorithm_ops_2, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 5 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 6 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 7 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 1 | 1 << 1 | 1 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 1 | 0 << 1 | 0 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 0 | 0 << 1 | 0 << 4 | 1 << 7 | 1 << 8 | 1 << 9, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 3 << 4 | 1 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 0 | 2 << 1 | 0 << 4 | 1 << 7 | 0 << 8 | 1 << 9);
        init16(output_4op_s_algorithm_ops_2_3, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 5 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 6 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 7 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 1 | 1 << 1 | 1 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 1 | 0 << 1 | 0 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 0 | 0 << 1 | 0 << 4 | 1 << 7 | 1 << 8 | 1 << 9, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 3 << 4 | 1 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 0 | 2 << 1 | 0 << 4 | 1 << 7 | 0 << 8 | 1 << 9);
        init16(output_4op_s_algorithm_ops_2_3_4, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 5 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 6 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 7 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 1 | 1 << 1 | 1 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 1 | 0 << 1 | 0 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 0 | 0 << 1 | 0 << 4 | 1 << 7 | 1 << 8 | 1 << 9, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 3 << 4 | 1 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 0 | 2 << 1 | 0 << 4 | 1 << 7 | 0 << 8 | 1 << 9);
        init16(output_4op_s_algorithm_ops_2_3_4_5, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 5 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 6 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 7 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 1 | 1 << 1 | 1 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 1 | 0 << 1 | 0 << 4 | 0 << 7 | 1 << 8 | 1 << 9, 0 | 0 << 1 | 0 << 4 | 1 << 7 | 1 << 8 | 1 << 9, 1 | 2 << 1 | 3 << 4 | 0 << 7 | 0 << 8 | 0 << 9, 0 | 2 << 1 | 3 << 4 | 1 << 7 | 0 << 8 | 0 << 9, 1 | 0 << 1 | 3 << 4 | 0 << 7 | 1 << 8 | 0 << 9, 0 | 2 << 1 | 0 << 4 | 1 << 7 | 0 << 8 | 1 << 9);
        init16(abs_sin_attenuation_s_sin_table,
                0x859, 0x6c3, 0x607, 0x58b, 0x52e, 0x4e4, 0x4a6, 0x471, 0x443, 0x41a, 0x3f5, 0x3d3, 0x3b5, 0x398, 0x37e, 0x365,
                0x34e, 0x339, 0x324, 0x311, 0x2ff, 0x2ed, 0x2dc, 0x2cd, 0x2bd, 0x2af, 0x2a0, 0x293, 0x286, 0x279, 0x26d, 0x261,
                0x256, 0x24b, 0x240, 0x236, 0x22c, 0x222, 0x218, 0x20f, 0x206, 0x1fd, 0x1f5, 0x1ec, 0x1e4, 0x1dc, 0x1d4, 0x1cd,
                0x1c5, 0x1be, 0x1b7, 0x1b0, 0x1a9, 0x1a2, 0x19b, 0x195, 0x18f, 0x188, 0x182, 0x17c, 0x177, 0x171, 0x16b, 0x166,
                0x160, 0x15b, 0x155, 0x150, 0x14b, 0x146, 0x141, 0x13c, 0x137, 0x133, 0x12e, 0x129, 0x125, 0x121, 0x11c, 0x118,
                0x114, 0x10f, 0x10b, 0x107, 0x103, 0x0ff, 0x0fb, 0x0f8, 0x0f4, 0x0f0, 0x0ec, 0x0e9, 0x0e5, 0x0e2, 0x0de, 0x0db,
                0x0d7, 0x0d4, 0x0d1, 0x0cd, 0x0ca, 0x0c7, 0x0c4, 0x0c1, 0x0be, 0x0bb, 0x0b8, 0x0b5, 0x0b2, 0x0af, 0x0ac, 0x0a9,
                0x0a7, 0x0a4, 0x0a1, 0x09f, 0x09c, 0x099, 0x097, 0x094, 0x092, 0x08f, 0x08d, 0x08a, 0x088, 0x086, 0x083, 0x081,
                0x07f, 0x07d, 0x07a, 0x078, 0x076, 0x074, 0x072, 0x070, 0x06e, 0x06c, 0x06a, 0x068, 0x066, 0x064, 0x062, 0x060,
                0x05e, 0x05c, 0x05b, 0x059, 0x057, 0x055, 0x053, 0x052, 0x050, 0x04e, 0x04d, 0x04b, 0x04a, 0x048, 0x046, 0x045,
                0x043, 0x042, 0x040, 0x03f, 0x03e, 0x03c, 0x03b, 0x039, 0x038, 0x037, 0x035, 0x034, 0x033, 0x031, 0x030, 0x02f,
                0x02e, 0x02d, 0x02b, 0x02a, 0x029, 0x028, 0x027, 0x026, 0x025, 0x024, 0x023, 0x022, 0x021, 0x020, 0x01f, 0x01e,
                0x01d, 0x01c, 0x01b, 0x01a, 0x019, 0x018, 0x017, 0x017, 0x016, 0x015, 0x014, 0x014, 0x013, 0x012, 0x011, 0x011,
                0x010, 0x00f, 0x00f, 0x00e, 0x00d, 0x00d, 0x00c, 0x00c, 0x00b, 0x00a, 0x00a, 0x009, 0x009, 0x008, 0x008, 0x007,
                0x007, 0x007, 0x006, 0x006, 0x005, 0x005, 0x005, 0x004, 0x004, 0x004, 0x003, 0x003, 0x003, 0x002, 0x002, 0x002,
                0x002, 0x001, 0x001, 0x001, 0x001, 0x001, 0x001, 0x001, 0x000, 0x000, 0x000, 0x000, 0x000, 0x000, 0x000, 0x000);
        init16(attenuation_to_volume_s_power_table,
                (0x3fa | 0x400) << 2, (0x3f5 | 0x400) << 2, (0x3ef | 0x400) << 2, (0x3ea | 0x400) << 2, (0x3e4 | 0x400) << 2, (0x3df | 0x400) << 2, (0x3da | 0x400) << 2, (0x3d4 | 0x400) << 2, (0x3cf | 0x400) << 2, (0x3c9 | 0x400) << 2, (0x3c4 | 0x400) << 2, (0x3bf | 0x400) << 2, (0x3b9 | 0x400) << 2, (0x3b4 | 0x400) << 2, (0x3ae | 0x400) << 2, (0x3a9 | 0x400) << 2,
                (0x3a4 | 0x400) << 2, (0x39f | 0x400) << 2, (0x399 | 0x400) << 2, (0x394 | 0x400) << 2, (0x38f | 0x400) << 2, (0x38a | 0x400) << 2, (0x384 | 0x400) << 2, (0x37f | 0x400) << 2, (0x37a | 0x400) << 2, (0x375 | 0x400) << 2, (0x370 | 0x400) << 2, (0x36a | 0x400) << 2, (0x365 | 0x400) << 2, (0x360 | 0x400) << 2, (0x35b | 0x400) << 2, (0x356 | 0x400) << 2,
                (0x351 | 0x400) << 2, (0x34c | 0x400) << 2, (0x347 | 0x400) << 2, (0x342 | 0x400) << 2, (0x33d | 0x400) << 2, (0x338 | 0x400) << 2, (0x333 | 0x400) << 2, (0x32e | 0x400) << 2, (0x329 | 0x400) << 2, (0x324 | 0x400) << 2, (0x31f | 0x400) << 2, (0x31a | 0x400) << 2, (0x315 | 0x400) << 2, (0x310 | 0x400) << 2, (0x30b | 0x400) << 2, (0x306 | 0x400) << 2,
                (0x302 | 0x400) << 2, (0x2fd | 0x400) << 2, (0x2f8 | 0x400) << 2, (0x2f3 | 0x400) << 2, (0x2ee | 0x400) << 2, (0x2e9 | 0x400) << 2, (0x2e5 | 0x400) << 2, (0x2e0 | 0x400) << 2, (0x2db | 0x400) << 2, (0x2d6 | 0x400) << 2, (0x2d2 | 0x400) << 2, (0x2cd | 0x400) << 2, (0x2c8 | 0x400) << 2, (0x2c4 | 0x400) << 2, (0x2bf | 0x400) << 2, (0x2ba | 0x400) << 2,
                (0x2b5 | 0x400) << 2, (0x2b1 | 0x400) << 2, (0x2ac | 0x400) << 2, (0x2a8 | 0x400) << 2, (0x2a3 | 0x400) << 2, (0x29e | 0x400) << 2, (0x29a | 0x400) << 2, (0x295 | 0x400) << 2, (0x291 | 0x400) << 2, (0x28c | 0x400) << 2, (0x288 | 0x400) << 2, (0x283 | 0x400) << 2, (0x27f | 0x400) << 2, (0x27a | 0x400) << 2, (0x276 | 0x400) << 2, (0x271 | 0x400) << 2,
                (0x26d | 0x400) << 2, (0x268 | 0x400) << 2, (0x264 | 0x400) << 2, (0x25f | 0x400) << 2, (0x25b | 0x400) << 2, (0x257 | 0x400) << 2, (0x252 | 0x400) << 2, (0x24e | 0x400) << 2, (0x249 | 0x400) << 2, (0x245 | 0x400) << 2, (0x241 | 0x400) << 2, (0x23c | 0x400) << 2, (0x238 | 0x400) << 2, (0x234 | 0x400) << 2, (0x230 | 0x400) << 2, (0x22b | 0x400) << 2,
                (0x227 | 0x400) << 2, (0x223 | 0x400) << 2, (0x21e | 0x400) << 2, (0x21a | 0x400) << 2, (0x216 | 0x400) << 2, (0x212 | 0x400) << 2, (0x20e | 0x400) << 2, (0x209 | 0x400) << 2, (0x205 | 0x400) << 2, (0x201 | 0x400) << 2, (0x1fd | 0x400) << 2, (0x1f9 | 0x400) << 2, (0x1f5 | 0x400) << 2, (0x1f0 | 0x400) << 2, (0x1ec | 0x400) << 2, (0x1e8 | 0x400) << 2,
                (0x1e4 | 0x400) << 2, (0x1e0 | 0x400) << 2, (0x1dc | 0x400) << 2, (0x1d8 | 0x400) << 2, (0x1d4 | 0x400) << 2, (0x1d0 | 0x400) << 2, (0x1cc | 0x400) << 2, (0x1c8 | 0x400) << 2, (0x1c4 | 0x400) << 2, (0x1c0 | 0x400) << 2, (0x1bc | 0x400) << 2, (0x1b8 | 0x400) << 2, (0x1b4 | 0x400) << 2, (0x1b0 | 0x400) << 2, (0x1ac | 0x400) << 2, (0x1a8 | 0x400) << 2,
                (0x1a4 | 0x400) << 2, (0x1a0 | 0x400) << 2, (0x19c | 0x400) << 2, (0x199 | 0x400) << 2, (0x195 | 0x400) << 2, (0x191 | 0x400) << 2, (0x18d | 0x400) << 2, (0x189 | 0x400) << 2, (0x185 | 0x400) << 2, (0x181 | 0x400) << 2, (0x17e | 0x400) << 2, (0x17a | 0x400) << 2, (0x176 | 0x400) << 2, (0x172 | 0x400) << 2, (0x16f | 0x400) << 2, (0x16b | 0x400) << 2,
                (0x167 | 0x400) << 2, (0x163 | 0x400) << 2, (0x160 | 0x400) << 2, (0x15c | 0x400) << 2, (0x158 | 0x400) << 2, (0x154 | 0x400) << 2, (0x151 | 0x400) << 2, (0x14d | 0x400) << 2, (0x149 | 0x400) << 2, (0x146 | 0x400) << 2, (0x142 | 0x400) << 2, (0x13e | 0x400) << 2, (0x13b | 0x400) << 2, (0x137 | 0x400) << 2, (0x134 | 0x400) << 2, (0x130 | 0x400) << 2,
                (0x12c | 0x400) << 2, (0x129 | 0x400) << 2, (0x125 | 0x400) << 2, (0x122 | 0x400) << 2, (0x11e | 0x400) << 2, (0x11b | 0x400) << 2, (0x117 | 0x400) << 2, (0x114 | 0x400) << 2, (0x110 | 0x400) << 2, (0x10c | 0x400) << 2, (0x109 | 0x400) << 2, (0x106 | 0x400) << 2, (0x102 | 0x400) << 2, (0x0ff | 0x400) << 2, (0x0fb | 0x400) << 2, (0x0f8 | 0x400) << 2,
                (0x0f4 | 0x400) << 2, (0x0f1 | 0x400) << 2, (0x0ed | 0x400) << 2, (0x0ea | 0x400) << 2, (0x0e7 | 0x400) << 2, (0x0e3 | 0x400) << 2, (0x0e0 | 0x400) << 2, (0x0dc | 0x400) << 2, (0x0d9 | 0x400) << 2, (0x0d6 | 0x400) << 2, (0x0d2 | 0x400) << 2, (0x0cf | 0x400) << 2, (0x0cc | 0x400) << 2, (0x0c8 | 0x400) << 2, (0x0c5 | 0x400) << 2, (0x0c2 | 0x400) << 2,
                (0x0be | 0x400) << 2, (0x0bb | 0x400) << 2, (0x0b8 | 0x400) << 2, (0x0b5 | 0x400) << 2, (0x0b1 | 0x400) << 2, (0x0ae | 0x400) << 2, (0x0ab | 0x400) << 2, (0x0a8 | 0x400) << 2, (0x0a4 | 0x400) << 2, (0x0a1 | 0x400) << 2, (0x09e | 0x400) << 2, (0x09b | 0x400) << 2, (0x098 | 0x400) << 2, (0x094 | 0x400) << 2, (0x091 | 0x400) << 2, (0x08e | 0x400) << 2,
                (0x08b | 0x400) << 2, (0x088 | 0x400) << 2, (0x085 | 0x400) << 2, (0x082 | 0x400) << 2, (0x07e | 0x400) << 2, (0x07b | 0x400) << 2, (0x078 | 0x400) << 2, (0x075 | 0x400) << 2, (0x072 | 0x400) << 2, (0x06f | 0x400) << 2, (0x06c | 0x400) << 2, (0x069 | 0x400) << 2, (0x066 | 0x400) << 2, (0x063 | 0x400) << 2, (0x060 | 0x400) << 2, (0x05d | 0x400) << 2,
                (0x05a | 0x400) << 2, (0x057 | 0x400) << 2, (0x054 | 0x400) << 2, (0x051 | 0x400) << 2, (0x04e | 0x400) << 2, (0x04b | 0x400) << 2, (0x048 | 0x400) << 2, (0x045 | 0x400) << 2, (0x042 | 0x400) << 2, (0x03f | 0x400) << 2, (0x03c | 0x400) << 2, (0x039 | 0x400) << 2, (0x036 | 0x400) << 2, (0x033 | 0x400) << 2, (0x030 | 0x400) << 2, (0x02d | 0x400) << 2,
                (0x02a | 0x400) << 2, (0x028 | 0x400) << 2, (0x025 | 0x400) << 2, (0x022 | 0x400) << 2, (0x01f | 0x400) << 2, (0x01c | 0x400) << 2, (0x019 | 0x400) << 2, (0x016 | 0x400) << 2, (0x014 | 0x400) << 2, (0x011 | 0x400) << 2, (0x00e | 0x400) << 2, (0x00b | 0x400) << 2, (0x008 | 0x400) << 2, (0x006 | 0x400) << 2, (0x003 | 0x400) << 2, (0x000 | 0x400) << 2);
        init32(attenuation_increment_s_increment_table,
                0x00000000, 0x00000000, 0x10101010, 0x10101010, 0x10101010, 0x10101010, 0x11101110, 0x11101110, 0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110,
                0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110,
                0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110, 0x10101010, 0x10111010, 0x11101110, 0x11111110,
                0x11111111, 0x21112111, 0x21212121, 0x22212221, 0x22222222, 0x42224222, 0x42424242, 0x44424442, 0x44444444, 0x84448444, 0x84848484, 0x88848884, 0x88888888, 0x88888888, 0x88888888, 0x88888888);
        init8(detune_adjustment_s_detune_adjustment, 0, 0, 1, 2);
        init8(detune_adjustment_s_detune_adjustment + 4, 0, 0, 1, 2);
        init8(detune_adjustment_s_detune_adjustment + 8, 0, 0, 1, 2);
        init8(detune_adjustment_s_detune_adjustment + 12, 0, 0, 1, 2);
        init8(detune_adjustment_s_detune_adjustment + 16, 0, 1, 2, 2);
        init8(detune_adjustment_s_detune_adjustment + 20, 0, 1, 2, 3);
        init8(detune_adjustment_s_detune_adjustment + 24, 0, 1, 2, 3);
        init8(detune_adjustment_s_detune_adjustment + 28, 0, 1, 2, 3);
        init8(detune_adjustment_s_detune_adjustment + 32, 0, 1, 2, 4);
        init8(detune_adjustment_s_detune_adjustment + 36, 0, 1, 3, 4);
        init8(detune_adjustment_s_detune_adjustment + 40, 0, 1, 3, 4);
        init8(detune_adjustment_s_detune_adjustment + 44, 0, 1, 3, 5);
        init8(detune_adjustment_s_detune_adjustment + 48, 0, 2, 4, 5);
        init8(detune_adjustment_s_detune_adjustment + 52, 0, 2, 4, 6);
        init8(detune_adjustment_s_detune_adjustment + 56, 0, 2, 4, 6);
        init8(detune_adjustment_s_detune_adjustment + 60, 0, 2, 5, 7);
        init8(detune_adjustment_s_detune_adjustment + 64, 0, 2, 5, 8);
        init8(detune_adjustment_s_detune_adjustment + 68, 0, 3, 6, 8);
        init8(detune_adjustment_s_detune_adjustment + 72, 0, 3, 6, 9);
        init8(detune_adjustment_s_detune_adjustment + 76, 0, 3, 7, 10);
        init8(detune_adjustment_s_detune_adjustment + 80, 0, 4, 8, 11);
        init8(detune_adjustment_s_detune_adjustment + 84, 0, 4, 8, 12);
        init8(detune_adjustment_s_detune_adjustment + 88, 0, 4, 9, 13);
        init8(detune_adjustment_s_detune_adjustment + 92, 0, 5, 10, 14);
        init8(detune_adjustment_s_detune_adjustment + 96, 0, 5, 11, 16);
        init8(detune_adjustment_s_detune_adjustment + 100, 0, 6, 12, 17);
        init8(detune_adjustment_s_detune_adjustment + 104, 0, 6, 13, 19);
        init8(detune_adjustment_s_detune_adjustment + 108, 0, 7, 14, 20);
        init8(detune_adjustment_s_detune_adjustment + 112, 0, 8, 16, 22);
        init8(detune_adjustment_s_detune_adjustment + 116, 0, 8, 16, 22);
        init8(detune_adjustment_s_detune_adjustment + 120, 0, 8, 16, 22);
        init8(detune_adjustment_s_detune_adjustment + 124, 0, 8, 16, 22);
        init32(opm_key_code_to_phase_step_s_phase_step,
                41568, 41600, 41632, 41664, 41696, 41728, 41760, 41792, 41856, 41888, 41920, 41952, 42016, 42048, 42080, 42112,
                42176, 42208, 42240, 42272, 42304, 42336, 42368, 42400, 42464, 42496, 42528, 42560, 42624, 42656, 42688, 42720,
                42784, 42816, 42848, 42880, 42912, 42944, 42976, 43008, 43072, 43104, 43136, 43168, 43232, 43264, 43296, 43328,
                43392, 43424, 43456, 43488, 43552, 43584, 43616, 43648, 43712, 43744, 43776, 43808, 43872, 43904, 43936, 43968,
                44032, 44064, 44096, 44128, 44192, 44224, 44256, 44288, 44352, 44384, 44416, 44448, 44512, 44544, 44576, 44608,
                44672, 44704, 44736, 44768, 44832, 44864, 44896, 44928, 44992, 45024, 45056, 45088, 45152, 45184, 45216, 45248,
                45312, 45344, 45376, 45408, 45472, 45504, 45536, 45568, 45632, 45664, 45728, 45760, 45792, 45824, 45888, 45920,
                45984, 46016, 46048, 46080, 46144, 46176, 46208, 46240, 46304, 46336, 46368, 46400, 46464, 46496, 46528, 46560,
                46656, 46688, 46720, 46752, 46816, 46848, 46880, 46912, 46976, 47008, 47072, 47104, 47136, 47168, 47232, 47264,
                47328, 47360, 47392, 47424, 47488, 47520, 47552, 47584, 47648, 47680, 47744, 47776, 47808, 47840, 47904, 47936,
                48032, 48064, 48096, 48128, 48192, 48224, 48288, 48320, 48384, 48416, 48448, 48480, 48544, 48576, 48640, 48672,
                48736, 48768, 48800, 48832, 48896, 48928, 48992, 49024, 49088, 49120, 49152, 49184, 49248, 49280, 49344, 49376,
                49440, 49472, 49504, 49536, 49600, 49632, 49696, 49728, 49792, 49824, 49856, 49888, 49952, 49984, 50048, 50080,
                50144, 50176, 50208, 50240, 50304, 50336, 50400, 50432, 50496, 50528, 50560, 50592, 50656, 50688, 50752, 50784,
                50880, 50912, 50944, 50976, 51040, 51072, 51136, 51168, 51232, 51264, 51328, 51360, 51424, 51456, 51488, 51520,
                51616, 51648, 51680, 51712, 51776, 51808, 51872, 51904, 51968, 52000, 52064, 52096, 52160, 52192, 52224, 52256);
        init32(opm_key_code_to_phase_step_s_phase_step + 1024,
                52384, 52416, 52448, 52480, 52544, 52576, 52640, 52672, 52736, 52768, 52832, 52864, 52928, 52960, 52992, 53024,
                53120, 53152, 53216, 53248, 53312, 53344, 53408, 53440, 53504, 53536, 53600, 53632, 53696, 53728, 53792, 53824,
                53920, 53952, 54016, 54048, 54112, 54144, 54208, 54240, 54304, 54336, 54400, 54432, 54496, 54528, 54592, 54624,
                54688, 54720, 54784, 54816, 54880, 54912, 54976, 55008, 55072, 55104, 55168, 55200, 55264, 55296, 55360, 55392,
                55488, 55520, 55584, 55616, 55680, 55712, 55776, 55808, 55872, 55936, 55968, 56032, 56064, 56128, 56160, 56224,
                56288, 56320, 56384, 56416, 56480, 56512, 56576, 56608, 56672, 56736, 56768, 56832, 56864, 56928, 56960, 57024,
                57120, 57152, 57216, 57248, 57312, 57376, 57408, 57472, 57536, 57568, 57632, 57664, 57728, 57792, 57824, 57888,
                57952, 57984, 58048, 58080, 58144, 58208, 58240, 58304, 58368, 58400, 58464, 58496, 58560, 58624, 58656, 58720,
                58784, 58816, 58880, 58912, 58976, 59040, 59072, 59136, 59200, 59232, 59296, 59328, 59392, 59456, 59488, 59552,
                59648, 59680, 59744, 59776, 59840, 59904, 59936, 60000, 60064, 60128, 60160, 60224, 60288, 60320, 60384, 60416,
                60512, 60544, 60608, 60640, 60704, 60768, 60800, 60864, 60928, 60992, 61024, 61088, 61152, 61184, 61248, 61280,
                61376, 61408, 61472, 61536, 61600, 61632, 61696, 61760, 61824, 61856, 61920, 61984, 62048, 62080, 62144, 62208,
                62272, 62304, 62368, 62432, 62496, 62528, 62592, 62656, 62720, 62752, 62816, 62880, 62944, 62976, 63040, 63104,
                63200, 63232, 63296, 63360, 63424, 63456, 63520, 63584, 63648, 63680, 63744, 63808, 63872, 63904, 63968, 64032,
                64096, 64128, 64192, 64256, 64320, 64352, 64416, 64480, 64544, 64608, 64672, 64704, 64768, 64832, 64896, 64928,
                65024, 65056, 65120, 65184, 65248, 65312, 65376, 65408, 65504, 65536, 65600, 65664, 65728, 65792, 65856, 65888);
        init32(opm_key_code_to_phase_step_s_phase_step + 2048,
                65984, 66016, 66080, 66144, 66208, 66272, 66336, 66368, 66464, 66496, 66560, 66624, 66688, 66752, 66816, 66848,
                66944, 66976, 67040, 67104, 67168, 67232, 67296, 67328, 67424, 67456, 67520, 67584, 67648, 67712, 67776, 67808,
                67904, 67936, 68000, 68064, 68128, 68192, 68256, 68288, 68384, 68448, 68512, 68544, 68640, 68672, 68736, 68800,
                68896, 68928, 68992, 69056, 69120, 69184, 69248, 69280, 69376, 69440, 69504, 69536, 69632, 69664, 69728, 69792,
                69920, 69952, 70016, 70080, 70144, 70208, 70272, 70304, 70400, 70464, 70528, 70560, 70656, 70688, 70752, 70816,
                70912, 70976, 71040, 71104, 71136, 71232, 71264, 71360, 71424, 71488, 71552, 71616, 71648, 71744, 71776, 71872,
                71968, 72032, 72096, 72160, 72192, 72288, 72320, 72416, 72480, 72544, 72608, 72672, 72704, 72800, 72832, 72928,
                72992, 73056, 73120, 73184, 73216, 73312, 73344, 73440, 73504, 73568, 73632, 73696, 73728, 73824, 73856, 73952,
                74080, 74144, 74208, 74272, 74304, 74400, 74432, 74528, 74592, 74656, 74720, 74784, 74816, 74912, 74944, 75040,
                75136, 75200, 75264, 75328, 75360, 75456, 75488, 75584, 75648, 75712, 75776, 75840, 75872, 75968, 76000, 76096,
                76224, 76288, 76352, 76416, 76448, 76544, 76576, 76672, 76736, 76800, 76864, 76928, 77024, 77120, 77152, 77248,
                77344, 77408, 77472, 77536, 77568, 77664, 77696, 77792, 77856, 77920, 77984, 78048, 78144, 78240, 78272, 78368,
                78464, 78528, 78592, 78656, 78688, 78784, 78816, 78912, 78976, 79040, 79104, 79168, 79264, 79360, 79392, 79488,
                79616, 79680, 79744, 79808, 79840, 79936, 79968, 80064, 80128, 80192, 80256, 80320, 80416, 80512, 80544, 80640,
                80768, 80832, 80896, 80960, 80992, 81088, 81120, 81216, 81280, 81344, 81408, 81472, 81568, 81664, 81696, 81792,
                81952, 82016, 82080, 82144, 82176, 82272, 82304, 82400, 82464, 82528, 82592, 82656, 82752, 82848, 82880, 82976);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts, 0x77, 0x77, 0x77, 0x77, 0x77, 0x77, 0x77, 0x77);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 8, 0x77, 0x77, 0x77, 0x77, 0x72, 0x72, 0x72, 0x72);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 16, 0x77, 0x77, 0x77, 0x72, 0x72, 0x72, 0x17, 0x17);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 24, 0x77, 0x77, 0x72, 0x72, 0x17, 0x17, 0x12, 0x12);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 32, 0x77, 0x77, 0x72, 0x17, 0x17, 0x17, 0x12, 0x07);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 40, 0x77, 0x77, 0x17, 0x12, 0x07, 0x07, 0x02, 0x01);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 48, 0x77, 0x77, 0x17, 0x12, 0x07, 0x07, 0x02, 0x01);
        init8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + 56, 0x77, 0x77, 0x17, 0x12, 0x07, 0x07, 0x02, 0x01);
    }

    public static void fm_operator_opl_registers_base_1_fm_operator_fm_engine_base_opl_registers_base_1_unsigned_int(int this_, int owner, int opoffs) {
        st32(this_ + fm_operator_opl_registers_base_1.m_choffs, 0);
        st32(this_ + fm_operator_opl_registers_base_1.m_opoffs, opoffs);
        st32(this_ + fm_operator_opl_registers_base_1.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_1.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_1.m_keyon_live, 0);
        Ymfm_fm_h.opdata_cache_opdata_cache(this_ + fm_operator_opl_registers_base_1.m_cache);
        st32(this_ + fm_operator_opl_registers_base_1.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_regs(owner));
        st32(this_ + fm_operator_opl_registers_base_1.m_owner, owner);
    }

    public static int fm_operator_opl_registers_base_1_fm_operator_fm_engine_base_opl_registers_base_1_unsigned_int_new(int this_, int owner, int opoffs) {
        fm_operator_opl_registers_base_1_fm_operator_fm_engine_base_opl_registers_base_1_unsigned_int(this_, owner, opoffs);
        return this_;
    }

    public static void fm_operator_opl_registers_base_1_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_operator_opl_registers_base_1.m_phase);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + fm_operator_opl_registers_base_1.m_env_attenuation);
        Ymfm_h.ymfm_saved_state_save_restore_envelope_state(state, this_ + fm_operator_opl_registers_base_1.m_env_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_1.m_ssg_inverted);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_1.m_key_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_1.m_keyon_live);
    }

    public static void fm_operator_opl_registers_base_1_reset(int this_) {
        // reset our data
        st32(this_ + fm_operator_opl_registers_base_1.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_1.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_1.m_keyon_live, 0);
    }

    public static int fm_operator_opl_registers_base_1_prepare(int this_) {
        // cache the data
        Ymfm_opl.opl_registers_base_1_cache_operator_data(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_choffs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs), this_ + fm_operator_opl_registers_base_1.m_cache);
        // clock the key state
        fm_operator_opl_registers_base_1_clock_keystate(this_, ldu8(this_ + fm_operator_opl_registers_base_1.m_keyon_live) != 0 ? 1 : 0);
        st8(this_ + fm_operator_opl_registers_base_1.m_keyon_live, ldu8(this_ + fm_operator_opl_registers_base_1.m_keyon_live) & ~(1 << Ymfm_fm_h.KEYON_CSM));
        // we're active until we're quiet after the release
        return ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) != (false ? Ymfm_h.EG_REVERB : Ymfm_h.EG_RELEASE) || Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_1_EG_QUIET) < 0 ? 1 : 0;
    }

    public static void fm_operator_opl_registers_base_1_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the SSG-EG state (OPN/OPNA)
        if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs)) != 0) {
            fm_operator_opl_registers_base_1_clock_ssg_eg_state(this_);
        } else {
            st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, 0);
        }
        // clock the envelope if on an envelope cycle; env_counter is a x.2 value
        if (Ymfm_h.bitfield(env_counter, 0, 2) == 0) {
            fm_operator_opl_registers_base_1_clock_envelope(this_, env_counter >>> 2);
        }
        // clock the phase
        fm_operator_opl_registers_base_1_clock_phase(this_, lfo_raw_pm);
    }

    public static int fm_operator_opl_registers_base_1_compute_volume(int this_, int phase, int am_offset) {
        // the low 10 bits of phase represents a full 2*PI period over
        // the full sin wave
        // early out if the envelope is effectively off
        if (Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_1_EG_QUIET) > 0) {
            return 0;
        }
        // get the absolute value of the sin, as attenuation, as a 4.8 fixed point value
        int sin_attenuation = ldu16(ld32(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.waveform) + (phase & Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH - 1) * 2);
        // get the attenuation from the evelope generator as a 4.6 value, shifted up to 4.8
        int env_attenuation = fm_operator_opl_registers_base_1_envelope_attenuation(this_, am_offset) << 2;
        // combine into a 5.8 value, then convert from attenuation to 13-bit linear volume
        int result = attenuation_to_volume((sin_attenuation & 0x7fff) + env_attenuation);
        // negate if in the negative part of the sin wave (sign bit gives 14 bits)
        return Ymfm_h.bitfield(sin_attenuation, 15, 1) != 0 ? -result : result;
    }

    public static int fm_operator_opl_registers_base_1_compute_noise_volume(int this_, int am_offset) {
        // application manual says the logarithmic transform is not applied here, so we
        // just use the raw envelope attenuation, inverted (since 0 attenuation should be
        // maximum), and shift it up from a 10-bit value to an 11-bit value
        int result = (fm_operator_opl_registers_base_1_envelope_attenuation(this_, am_offset) ^ 0x3ff) << 1;
        // QUESTION: is AM applied still?
        // negate based on the noise state
        return Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_1_noise_state(ld32(this_ + fm_operator_opl_registers_base_1.m_regs)), 0, 1) != 0 ? -result : result;
    }

    public static void fm_operator_opl_registers_base_1_keyonoff(int this_, int on, int type) {
        int last_keyon_live = ldu8(this_ + fm_operator_opl_registers_base_1.m_keyon_live);
        st8(this_ + fm_operator_opl_registers_base_1.m_keyon_live, (ldu8(this_ + fm_operator_opl_registers_base_1.m_keyon_live) & ~(1 << type) | Ymfm_h.bitfield(on, 0, 1) << type) & 0xff);
        if (last_keyon_live == 0 && ldu8(this_ + fm_operator_opl_registers_base_1.m_keyon_live) != 0) {
            st8(this_ + fm_operator_opl_registers_base_1.m_keyon_request, 1);
        }
    }

    public static void fm_operator_opl_registers_base_1_start_attack(int this_, int is_restart) {
        // don't change anything if already in attack state
        if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_ATTACK) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_ATTACK);
        // generally not inverted at start, except if SSG-EG is enabled and
        // one of the inverted modes is specified; leave this alone on a
        // restart, as it is managed by the clock_ssg_eg_state() code
        if (false && is_restart == 0) {
            st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs)) & Ymfm_h.bitfield(Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs)), 2, 1) & 0xff);
        }
        // reset the phase when we start an attack due to a key on
        // (but not when due to an SSG-EG restart except in certain cases
        // managed directly by the SSG-EG code)
        if (is_restart == 0) {
            st32(this_ + fm_operator_opl_registers_base_1.m_phase, 0);
        }
        // if the attack rate >= 62 then immediately go to max attenuation
        if (ldu8(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK) >= 62) {
            st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, 0);
        }
    }

    public static void fm_operator_opl_registers_base_1_start_release(int this_) {
        // don't change anything if already in release state
        if (Integer.compareUnsigned(ld32(this_ + fm_operator_opl_registers_base_1.m_env_state), Ymfm_h.EG_RELEASE) >= 0) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_RELEASE);
        // if attenuation if inverted due to SSG-EG, snap the inverted attenuation
        // as the starting point
        if (false && ldu8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted) != 0) {
            st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, 0x200 - ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) & 0x3ff);
            st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, 0);
        }
    }

    public static void fm_operator_opl_registers_base_1_clock_keystate(int this_, int keystate) {
        // has the key changed?
        if ((keystate ^ ldu8(this_ + fm_operator_opl_registers_base_1.m_key_state)) != 0) {
            st8(this_ + fm_operator_opl_registers_base_1.m_key_state, keystate & 0xff);
            // if the key has turned on, start the attack
            if (keystate != 0) {
                // OPLL has a DP ("depress"?) state to bring the volume
                // down before starting the attack
                if (false && ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) < 0x200) {
                    st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_DEPRESS);
                } else {
                    fm_operator_opl_registers_base_1_start_attack(this_, 0);
                }
            } else {
                fm_operator_opl_registers_base_1_start_release(this_);
            }
        } else if (ldu8(this_ + fm_operator_opl_registers_base_1.m_keyon_request) != 0) {
            if (keystate != 0) {
                // send a key on again
                st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_RELEASE);
                fm_operator_opl_registers_base_1_start_attack(this_, 1);
            }
        }
        st8(this_ + fm_operator_opl_registers_base_1.m_keyon_request, 0);
    }

    public static void fm_operator_opl_registers_base_1_clock_ssg_eg_state(int this_) {
        // work only happens once the attenuation crosses above 0x200
        if (Ymfm_h.bitfield(ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation), 9, 1) == 0) {
            return;
        }
        // 8 SSG-EG modes:
        // 000: repeat normally
        // 001: run once, hold low
        // 010: repeat, alternating between inverted/non-inverted
        // 011: run once, hold high
        // 100: inverted repeat normally
        // 101: inverted run once, hold low
        // 110: inverted repeat, alternating between inverted/non-inverted
        // 111: inverted run once, hold high
        int mode = Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs));
        // hold modes (1/3/5/7)
        if (Ymfm_h.bitfield(mode, 0, 1) != 0) {
            // set the inverted flag to the end state (0 for modes 1/7, 1 for modes 3/5)
            st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, (Ymfm_h.bitfield(mode, 2, 1) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // if holding, force the attenuation to the expected value once we're
            // past the attack phase
            if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) != Ymfm_h.EG_ATTACK) {
                st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, ldu8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted) != 0 ? 0x200 : 0x3ff);
            }
        } else {
            // toggle invert in alternating mode (even in attack state)
            st8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted, (ldu8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // restart attack if in decay/sustain states
            if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_DECAY || ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_SUSTAIN) {
                fm_operator_opl_registers_base_1_start_attack(this_, 1);
            }
            // phase is reset to 0 in modes 0/4
            if (Ymfm_h.bitfield(mode, 1, 1) == 0) {
                st32(this_ + fm_operator_opl_registers_base_1.m_phase, 0);
            }
        }
        // in all modes, once we hit release state, attenuation is forced to maximum
        if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_RELEASE) {
            st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, 0x3ff);
        }
    }

    public static void fm_operator_opl_registers_base_1_clock_envelope(int this_, int env_counter) {
        // handle attack->decay transitions
        if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_ATTACK && ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) == 0) {
            st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_DECAY);
        }
        // handle decay->sustain transitions; it is important to do this immediately
        // after the attack->decay transition above in the event that the sustain level
        // is set to 0 (in which case we will skip right to sustain without doing any
        // decay); as an example where this can be heard, check the cymbals sound
        // in channel 0 of shinobi's test mode sound #5
        if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_DECAY && Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation), ld32(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.eg_sustain)) >= 0) {
            st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_SUSTAIN);
        }
        // fetch the appropriate 6-bit rate value from the cache
        int rate = ldu8(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.eg_rate + ld32(this_ + fm_operator_opl_registers_base_1.m_env_state));
        // compute the rate shift value; this is the shift needed to
        // apply to the env_counter such that it becomes a 5.11 fixed
        // point number
        int rate_shift = rate >>> 2;
        env_counter <<= rate_shift;
        // see if the fractional part is 0; if not, it's not time to clock
        if (Ymfm_h.bitfield(env_counter, 0, 11) != 0) {
            return;
        }
        // determine the increment based on the non-fractional part of env_counter
        int relevant_bits = Ymfm_h.bitfield(env_counter, Integer.compareUnsigned(rate_shift, 11) <= 0 ? 11 : rate_shift, 3);
        int increment = attenuation_increment(rate, relevant_bits);
        // attack is the only one that increases
        if (ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_ATTACK) {
            // glitch means that attack rates of 62/63 don't increment if
            // changed after the initial key on (where they are handled
            // specially); nukeykt confirms this happens on OPM, OPN, OPL/OPLL
            // at least so assuming it is true for everyone
            if (Integer.compareUnsigned(rate, 62) < 0) {
                st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) + (~ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) * increment >>> 4) & 0xffff);
            }
        } else {
            // non-SSG-EG cases just apply the increment
            if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs)) == 0) {
                st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) + increment & 0xffff);
            } else if (ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) < 0x200) {
                st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) + 4 * increment & 0xffff);
            }
            // clamp the final attenuation
            if (ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) >= 0x400) {
                st16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation, 0x3ff);
            }
            // transition from depress to attack
            if (false && ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_DEPRESS && ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) >= 0x200) {
                fm_operator_opl_registers_base_1_start_attack(this_, 0);
            }
            // transition from release to reverb, should switch at -18dB
            if (false && ld32(this_ + fm_operator_opl_registers_base_1.m_env_state) == Ymfm_h.EG_RELEASE && ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) >= 0xc0) {
                st32(this_ + fm_operator_opl_registers_base_1.m_env_state, Ymfm_h.EG_REVERB);
            }
        }
    }

    public static void fm_operator_opl_registers_base_1_clock_phase(int this_, int lfo_raw_pm) {
        // read from the cache, or recalculate if PM active
        int phase_step = ld32(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.phase_step);
        if (phase_step == Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC) {
            phase_step = Ymfm_opl.opl_registers_base_1_compute_phase_step(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_choffs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs), this_ + fm_operator_opl_registers_base_1.m_cache, lfo_raw_pm);
        }
        // finally apply the step to the current phase value
        st32(this_ + fm_operator_opl_registers_base_1.m_phase, ld32(this_ + fm_operator_opl_registers_base_1.m_phase) + phase_step);
    }

    public static int fm_operator_opl_registers_base_1_envelope_attenuation(int this_, int am_offset) {
        final int fp = enter(16);
        final int result_p = fp + 0;
        st32(result_p, ldu16(this_ + fm_operator_opl_registers_base_1.m_env_attenuation) >> ldu8(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.eg_shift));
        // invert if necessary due to SSG-EG
        if (false && ldu8(this_ + fm_operator_opl_registers_base_1.m_ssg_inverted) != 0) {
            st32(result_p, 0x200 - ld32(result_p) & 0x3ff);
        }
        // add in LFO AM modulation
        if (Ymfm_opl_h.opl_registers_base_1_op_lfo_am_enable(ld32(this_ + fm_operator_opl_registers_base_1.m_regs), ld32(this_ + fm_operator_opl_registers_base_1.m_opoffs)) != 0) {
            st32(result_p, ld32(result_p) + am_offset);
        }
        // add in total level and KSL from the cache
        st32(result_p, ld32(result_p) + ld32(this_ + fm_operator_opl_registers_base_1.m_cache + opdata_cache.total_level));
        // clamp to max, apply shift, and return
        return leave(fp + 16, ld32(Algorithm_std.min_unsigned_int(result_p, st32a(fp + 4, 0x3ff))));
    }

    public static void fm_operator_opl_registers_base_2_fm_operator_fm_engine_base_opl_registers_base_2_unsigned_int(int this_, int owner, int opoffs) {
        st32(this_ + fm_operator_opl_registers_base_2.m_choffs, 0);
        st32(this_ + fm_operator_opl_registers_base_2.m_opoffs, opoffs);
        st32(this_ + fm_operator_opl_registers_base_2.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_2.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_2.m_keyon_live, 0);
        Ymfm_fm_h.opdata_cache_opdata_cache(this_ + fm_operator_opl_registers_base_2.m_cache);
        st32(this_ + fm_operator_opl_registers_base_2.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_regs(owner));
        st32(this_ + fm_operator_opl_registers_base_2.m_owner, owner);
    }

    public static int fm_operator_opl_registers_base_2_fm_operator_fm_engine_base_opl_registers_base_2_unsigned_int_new(int this_, int owner, int opoffs) {
        fm_operator_opl_registers_base_2_fm_operator_fm_engine_base_opl_registers_base_2_unsigned_int(this_, owner, opoffs);
        return this_;
    }

    public static void fm_operator_opl_registers_base_2_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_operator_opl_registers_base_2.m_phase);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + fm_operator_opl_registers_base_2.m_env_attenuation);
        Ymfm_h.ymfm_saved_state_save_restore_envelope_state(state, this_ + fm_operator_opl_registers_base_2.m_env_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_2.m_ssg_inverted);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_2.m_key_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_2.m_keyon_live);
    }

    public static void fm_operator_opl_registers_base_2_reset(int this_) {
        // reset our data
        st32(this_ + fm_operator_opl_registers_base_2.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_2.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_2.m_keyon_live, 0);
    }

    public static int fm_operator_opl_registers_base_2_prepare(int this_) {
        // cache the data
        Ymfm_opl.opl_registers_base_2_cache_operator_data(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_choffs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs), this_ + fm_operator_opl_registers_base_2.m_cache);
        // clock the key state
        fm_operator_opl_registers_base_2_clock_keystate(this_, ldu8(this_ + fm_operator_opl_registers_base_2.m_keyon_live) != 0 ? 1 : 0);
        st8(this_ + fm_operator_opl_registers_base_2.m_keyon_live, ldu8(this_ + fm_operator_opl_registers_base_2.m_keyon_live) & ~(1 << Ymfm_fm_h.KEYON_CSM));
        // we're active until we're quiet after the release
        return ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) != (false ? Ymfm_h.EG_REVERB : Ymfm_h.EG_RELEASE) || Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_2_EG_QUIET) < 0 ? 1 : 0;
    }

    public static void fm_operator_opl_registers_base_2_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the SSG-EG state (OPN/OPNA)
        if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs)) != 0) {
            fm_operator_opl_registers_base_2_clock_ssg_eg_state(this_);
        } else {
            st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, 0);
        }
        // clock the envelope if on an envelope cycle; env_counter is a x.2 value
        if (Ymfm_h.bitfield(env_counter, 0, 2) == 0) {
            fm_operator_opl_registers_base_2_clock_envelope(this_, env_counter >>> 2);
        }
        // clock the phase
        fm_operator_opl_registers_base_2_clock_phase(this_, lfo_raw_pm);
    }

    public static int fm_operator_opl_registers_base_2_compute_volume(int this_, int phase, int am_offset) {
        // the low 10 bits of phase represents a full 2*PI period over
        // the full sin wave
        // early out if the envelope is effectively off
        if (Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_2_EG_QUIET) > 0) {
            return 0;
        }
        // get the absolute value of the sin, as attenuation, as a 4.8 fixed point value
        int sin_attenuation = ldu16(ld32(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.waveform) + (phase & Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH - 1) * 2);
        // get the attenuation from the evelope generator as a 4.6 value, shifted up to 4.8
        int env_attenuation = fm_operator_opl_registers_base_2_envelope_attenuation(this_, am_offset) << 2;
        // combine into a 5.8 value, then convert from attenuation to 13-bit linear volume
        int result = attenuation_to_volume((sin_attenuation & 0x7fff) + env_attenuation);
        // negate if in the negative part of the sin wave (sign bit gives 14 bits)
        return Ymfm_h.bitfield(sin_attenuation, 15, 1) != 0 ? -result : result;
    }

    public static int fm_operator_opl_registers_base_2_compute_noise_volume(int this_, int am_offset) {
        // application manual says the logarithmic transform is not applied here, so we
        // just use the raw envelope attenuation, inverted (since 0 attenuation should be
        // maximum), and shift it up from a 10-bit value to an 11-bit value
        int result = (fm_operator_opl_registers_base_2_envelope_attenuation(this_, am_offset) ^ 0x3ff) << 1;
        // QUESTION: is AM applied still?
        // negate based on the noise state
        return Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_2_noise_state(ld32(this_ + fm_operator_opl_registers_base_2.m_regs)), 0, 1) != 0 ? -result : result;
    }

    public static void fm_operator_opl_registers_base_2_keyonoff(int this_, int on, int type) {
        int last_keyon_live = ldu8(this_ + fm_operator_opl_registers_base_2.m_keyon_live);
        st8(this_ + fm_operator_opl_registers_base_2.m_keyon_live, (ldu8(this_ + fm_operator_opl_registers_base_2.m_keyon_live) & ~(1 << type) | Ymfm_h.bitfield(on, 0, 1) << type) & 0xff);
        if (last_keyon_live == 0 && ldu8(this_ + fm_operator_opl_registers_base_2.m_keyon_live) != 0) {
            st8(this_ + fm_operator_opl_registers_base_2.m_keyon_request, 1);
        }
    }

    public static void fm_operator_opl_registers_base_2_start_attack(int this_, int is_restart) {
        // don't change anything if already in attack state
        if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_ATTACK) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_ATTACK);
        // generally not inverted at start, except if SSG-EG is enabled and
        // one of the inverted modes is specified; leave this alone on a
        // restart, as it is managed by the clock_ssg_eg_state() code
        if (false && is_restart == 0) {
            st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs)) & Ymfm_h.bitfield(Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs)), 2, 1) & 0xff);
        }
        // reset the phase when we start an attack due to a key on
        // (but not when due to an SSG-EG restart except in certain cases
        // managed directly by the SSG-EG code)
        if (is_restart == 0) {
            st32(this_ + fm_operator_opl_registers_base_2.m_phase, 0);
        }
        // if the attack rate >= 62 then immediately go to max attenuation
        if (ldu8(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK) >= 62) {
            st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, 0);
        }
    }

    public static void fm_operator_opl_registers_base_2_start_release(int this_) {
        // don't change anything if already in release state
        if (Integer.compareUnsigned(ld32(this_ + fm_operator_opl_registers_base_2.m_env_state), Ymfm_h.EG_RELEASE) >= 0) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_RELEASE);
        // if attenuation if inverted due to SSG-EG, snap the inverted attenuation
        // as the starting point
        if (false && ldu8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted) != 0) {
            st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, 0x200 - ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) & 0x3ff);
            st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, 0);
        }
    }

    public static void fm_operator_opl_registers_base_2_clock_keystate(int this_, int keystate) {
        // has the key changed?
        if ((keystate ^ ldu8(this_ + fm_operator_opl_registers_base_2.m_key_state)) != 0) {
            st8(this_ + fm_operator_opl_registers_base_2.m_key_state, keystate & 0xff);
            // if the key has turned on, start the attack
            if (keystate != 0) {
                // OPLL has a DP ("depress"?) state to bring the volume
                // down before starting the attack
                if (false && ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) < 0x200) {
                    st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_DEPRESS);
                } else {
                    fm_operator_opl_registers_base_2_start_attack(this_, 0);
                }
            } else {
                fm_operator_opl_registers_base_2_start_release(this_);
            }
        } else if (ldu8(this_ + fm_operator_opl_registers_base_2.m_keyon_request) != 0) {
            if (keystate != 0) {
                // send a key on again
                st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_RELEASE);
                fm_operator_opl_registers_base_2_start_attack(this_, 1);
            }
        }
        st8(this_ + fm_operator_opl_registers_base_2.m_keyon_request, 0);
    }

    public static void fm_operator_opl_registers_base_2_clock_ssg_eg_state(int this_) {
        // work only happens once the attenuation crosses above 0x200
        if (Ymfm_h.bitfield(ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation), 9, 1) == 0) {
            return;
        }
        // 8 SSG-EG modes:
        // 000: repeat normally
        // 001: run once, hold low
        // 010: repeat, alternating between inverted/non-inverted
        // 011: run once, hold high
        // 100: inverted repeat normally
        // 101: inverted run once, hold low
        // 110: inverted repeat, alternating between inverted/non-inverted
        // 111: inverted run once, hold high
        int mode = Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs));
        // hold modes (1/3/5/7)
        if (Ymfm_h.bitfield(mode, 0, 1) != 0) {
            // set the inverted flag to the end state (0 for modes 1/7, 1 for modes 3/5)
            st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, (Ymfm_h.bitfield(mode, 2, 1) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // if holding, force the attenuation to the expected value once we're
            // past the attack phase
            if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) != Ymfm_h.EG_ATTACK) {
                st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, ldu8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted) != 0 ? 0x200 : 0x3ff);
            }
        } else {
            // toggle invert in alternating mode (even in attack state)
            st8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted, (ldu8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // restart attack if in decay/sustain states
            if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_DECAY || ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_SUSTAIN) {
                fm_operator_opl_registers_base_2_start_attack(this_, 1);
            }
            // phase is reset to 0 in modes 0/4
            if (Ymfm_h.bitfield(mode, 1, 1) == 0) {
                st32(this_ + fm_operator_opl_registers_base_2.m_phase, 0);
            }
        }
        // in all modes, once we hit release state, attenuation is forced to maximum
        if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_RELEASE) {
            st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, 0x3ff);
        }
    }

    public static void fm_operator_opl_registers_base_2_clock_envelope(int this_, int env_counter) {
        // handle attack->decay transitions
        if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_ATTACK && ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) == 0) {
            st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_DECAY);
        }
        // handle decay->sustain transitions; it is important to do this immediately
        // after the attack->decay transition above in the event that the sustain level
        // is set to 0 (in which case we will skip right to sustain without doing any
        // decay); as an example where this can be heard, check the cymbals sound
        // in channel 0 of shinobi's test mode sound #5
        if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_DECAY && Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation), ld32(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.eg_sustain)) >= 0) {
            st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_SUSTAIN);
        }
        // fetch the appropriate 6-bit rate value from the cache
        int rate = ldu8(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.eg_rate + ld32(this_ + fm_operator_opl_registers_base_2.m_env_state));
        // compute the rate shift value; this is the shift needed to
        // apply to the env_counter such that it becomes a 5.11 fixed
        // point number
        int rate_shift = rate >>> 2;
        env_counter <<= rate_shift;
        // see if the fractional part is 0; if not, it's not time to clock
        if (Ymfm_h.bitfield(env_counter, 0, 11) != 0) {
            return;
        }
        // determine the increment based on the non-fractional part of env_counter
        int relevant_bits = Ymfm_h.bitfield(env_counter, Integer.compareUnsigned(rate_shift, 11) <= 0 ? 11 : rate_shift, 3);
        int increment = attenuation_increment(rate, relevant_bits);
        // attack is the only one that increases
        if (ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_ATTACK) {
            // glitch means that attack rates of 62/63 don't increment if
            // changed after the initial key on (where they are handled
            // specially); nukeykt confirms this happens on OPM, OPN, OPL/OPLL
            // at least so assuming it is true for everyone
            if (Integer.compareUnsigned(rate, 62) < 0) {
                st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) + (~ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) * increment >>> 4) & 0xffff);
            }
        } else {
            // non-SSG-EG cases just apply the increment
            if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs)) == 0) {
                st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) + increment & 0xffff);
            } else if (ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) < 0x200) {
                st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) + 4 * increment & 0xffff);
            }
            // clamp the final attenuation
            if (ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) >= 0x400) {
                st16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation, 0x3ff);
            }
            // transition from depress to attack
            if (false && ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_DEPRESS && ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) >= 0x200) {
                fm_operator_opl_registers_base_2_start_attack(this_, 0);
            }
            // transition from release to reverb, should switch at -18dB
            if (false && ld32(this_ + fm_operator_opl_registers_base_2.m_env_state) == Ymfm_h.EG_RELEASE && ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) >= 0xc0) {
                st32(this_ + fm_operator_opl_registers_base_2.m_env_state, Ymfm_h.EG_REVERB);
            }
        }
    }

    public static void fm_operator_opl_registers_base_2_clock_phase(int this_, int lfo_raw_pm) {
        // read from the cache, or recalculate if PM active
        int phase_step = ld32(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.phase_step);
        if (phase_step == Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC) {
            phase_step = Ymfm_opl.opl_registers_base_2_compute_phase_step(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_choffs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs), this_ + fm_operator_opl_registers_base_2.m_cache, lfo_raw_pm);
        }
        // finally apply the step to the current phase value
        st32(this_ + fm_operator_opl_registers_base_2.m_phase, ld32(this_ + fm_operator_opl_registers_base_2.m_phase) + phase_step);
    }

    public static int fm_operator_opl_registers_base_2_envelope_attenuation(int this_, int am_offset) {
        final int fp = enter(16);
        final int result_p = fp + 0;
        st32(result_p, ldu16(this_ + fm_operator_opl_registers_base_2.m_env_attenuation) >> ldu8(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.eg_shift));
        // invert if necessary due to SSG-EG
        if (false && ldu8(this_ + fm_operator_opl_registers_base_2.m_ssg_inverted) != 0) {
            st32(result_p, 0x200 - ld32(result_p) & 0x3ff);
        }
        // add in LFO AM modulation
        if (Ymfm_opl_h.opl_registers_base_2_op_lfo_am_enable(ld32(this_ + fm_operator_opl_registers_base_2.m_regs), ld32(this_ + fm_operator_opl_registers_base_2.m_opoffs)) != 0) {
            st32(result_p, ld32(result_p) + am_offset);
        }
        // add in total level and KSL from the cache
        st32(result_p, ld32(result_p) + ld32(this_ + fm_operator_opl_registers_base_2.m_cache + opdata_cache.total_level));
        // clamp to max, apply shift, and return
        return leave(fp + 16, ld32(Algorithm_std.min_unsigned_int(result_p, st32a(fp + 4, 0x3ff))));
    }

    public static void fm_operator_opl_registers_base_3_fm_operator_fm_engine_base_opl_registers_base_3_unsigned_int(int this_, int owner, int opoffs) {
        st32(this_ + fm_operator_opl_registers_base_3.m_choffs, 0);
        st32(this_ + fm_operator_opl_registers_base_3.m_opoffs, opoffs);
        st32(this_ + fm_operator_opl_registers_base_3.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_3.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_3.m_keyon_live, 0);
        Ymfm_fm_h.opdata_cache_opdata_cache(this_ + fm_operator_opl_registers_base_3.m_cache);
        st32(this_ + fm_operator_opl_registers_base_3.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(owner));
        st32(this_ + fm_operator_opl_registers_base_3.m_owner, owner);
    }

    public static int fm_operator_opl_registers_base_3_fm_operator_fm_engine_base_opl_registers_base_3_unsigned_int_new(int this_, int owner, int opoffs) {
        fm_operator_opl_registers_base_3_fm_operator_fm_engine_base_opl_registers_base_3_unsigned_int(this_, owner, opoffs);
        return this_;
    }

    public static void fm_operator_opl_registers_base_3_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_operator_opl_registers_base_3.m_phase);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + fm_operator_opl_registers_base_3.m_env_attenuation);
        Ymfm_h.ymfm_saved_state_save_restore_envelope_state(state, this_ + fm_operator_opl_registers_base_3.m_env_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_3.m_ssg_inverted);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_3.m_key_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_3.m_keyon_live);
    }

    public static void fm_operator_opl_registers_base_3_reset(int this_) {
        // reset our data
        st32(this_ + fm_operator_opl_registers_base_3.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_3.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_3.m_keyon_live, 0);
    }

    public static int fm_operator_opl_registers_base_3_prepare(int this_) {
        // cache the data
        Ymfm_opl.opl_registers_base_3_cache_operator_data(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_choffs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs), this_ + fm_operator_opl_registers_base_3.m_cache);
        // clock the key state
        fm_operator_opl_registers_base_3_clock_keystate(this_, ldu8(this_ + fm_operator_opl_registers_base_3.m_keyon_live) != 0 ? 1 : 0);
        st8(this_ + fm_operator_opl_registers_base_3.m_keyon_live, ldu8(this_ + fm_operator_opl_registers_base_3.m_keyon_live) & ~(1 << Ymfm_fm_h.KEYON_CSM));
        // we're active until we're quiet after the release
        return ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) != (false ? Ymfm_h.EG_REVERB : Ymfm_h.EG_RELEASE) || Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_3_EG_QUIET) < 0 ? 1 : 0;
    }

    public static void fm_operator_opl_registers_base_3_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the SSG-EG state (OPN/OPNA)
        if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs)) != 0) {
            fm_operator_opl_registers_base_3_clock_ssg_eg_state(this_);
        } else {
            st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, 0);
        }
        // clock the envelope if on an envelope cycle; env_counter is a x.2 value
        if (Ymfm_h.bitfield(env_counter, 0, 2) == 0) {
            fm_operator_opl_registers_base_3_clock_envelope(this_, env_counter >>> 2);
        }
        // clock the phase
        fm_operator_opl_registers_base_3_clock_phase(this_, lfo_raw_pm);
    }

    public static int fm_operator_opl_registers_base_3_compute_volume(int this_, int phase, int am_offset) {
        // the low 10 bits of phase represents a full 2*PI period over
        // the full sin wave
        // early out if the envelope is effectively off
        if (Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_3_EG_QUIET) > 0) {
            return 0;
        }
        // get the absolute value of the sin, as attenuation, as a 4.8 fixed point value
        int sin_attenuation = ldu16(ld32(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.waveform) + (phase & Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH - 1) * 2);
        // get the attenuation from the evelope generator as a 4.6 value, shifted up to 4.8
        int env_attenuation = fm_operator_opl_registers_base_3_envelope_attenuation(this_, am_offset) << 2;
        // combine into a 5.8 value, then convert from attenuation to 13-bit linear volume
        int result = attenuation_to_volume((sin_attenuation & 0x7fff) + env_attenuation);
        // negate if in the negative part of the sin wave (sign bit gives 14 bits)
        return Ymfm_h.bitfield(sin_attenuation, 15, 1) != 0 ? -result : result;
    }

    public static int fm_operator_opl_registers_base_3_compute_noise_volume(int this_, int am_offset) {
        // application manual says the logarithmic transform is not applied here, so we
        // just use the raw envelope attenuation, inverted (since 0 attenuation should be
        // maximum), and shift it up from a 10-bit value to an 11-bit value
        int result = (fm_operator_opl_registers_base_3_envelope_attenuation(this_, am_offset) ^ 0x3ff) << 1;
        // QUESTION: is AM applied still?
        // negate based on the noise state
        return Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_3_noise_state(ld32(this_ + fm_operator_opl_registers_base_3.m_regs)), 0, 1) != 0 ? -result : result;
    }

    public static void fm_operator_opl_registers_base_3_keyonoff(int this_, int on, int type) {
        int last_keyon_live = ldu8(this_ + fm_operator_opl_registers_base_3.m_keyon_live);
        st8(this_ + fm_operator_opl_registers_base_3.m_keyon_live, (ldu8(this_ + fm_operator_opl_registers_base_3.m_keyon_live) & ~(1 << type) | Ymfm_h.bitfield(on, 0, 1) << type) & 0xff);
        if (last_keyon_live == 0 && ldu8(this_ + fm_operator_opl_registers_base_3.m_keyon_live) != 0) {
            st8(this_ + fm_operator_opl_registers_base_3.m_keyon_request, 1);
        }
    }

    public static void fm_operator_opl_registers_base_3_start_attack(int this_, int is_restart) {
        // don't change anything if already in attack state
        if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_ATTACK) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_ATTACK);
        // generally not inverted at start, except if SSG-EG is enabled and
        // one of the inverted modes is specified; leave this alone on a
        // restart, as it is managed by the clock_ssg_eg_state() code
        if (false && is_restart == 0) {
            st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs)) & Ymfm_h.bitfield(Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs)), 2, 1) & 0xff);
        }
        // reset the phase when we start an attack due to a key on
        // (but not when due to an SSG-EG restart except in certain cases
        // managed directly by the SSG-EG code)
        if (is_restart == 0) {
            st32(this_ + fm_operator_opl_registers_base_3.m_phase, 0);
        }
        // if the attack rate >= 62 then immediately go to max attenuation
        if (ldu8(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK) >= 62) {
            st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, 0);
        }
    }

    public static void fm_operator_opl_registers_base_3_start_release(int this_) {
        // don't change anything if already in release state
        if (Integer.compareUnsigned(ld32(this_ + fm_operator_opl_registers_base_3.m_env_state), Ymfm_h.EG_RELEASE) >= 0) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_RELEASE);
        // if attenuation if inverted due to SSG-EG, snap the inverted attenuation
        // as the starting point
        if (false && ldu8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted) != 0) {
            st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, 0x200 - ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) & 0x3ff);
            st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, 0);
        }
    }

    public static void fm_operator_opl_registers_base_3_clock_keystate(int this_, int keystate) {
        // has the key changed?
        if ((keystate ^ ldu8(this_ + fm_operator_opl_registers_base_3.m_key_state)) != 0) {
            st8(this_ + fm_operator_opl_registers_base_3.m_key_state, keystate & 0xff);
            // if the key has turned on, start the attack
            if (keystate != 0) {
                // OPLL has a DP ("depress"?) state to bring the volume
                // down before starting the attack
                if (false && ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) < 0x200) {
                    st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_DEPRESS);
                } else {
                    fm_operator_opl_registers_base_3_start_attack(this_, 0);
                }
            } else {
                fm_operator_opl_registers_base_3_start_release(this_);
            }
        } else if (ldu8(this_ + fm_operator_opl_registers_base_3.m_keyon_request) != 0) {
            if (keystate != 0) {
                // send a key on again
                st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_RELEASE);
                fm_operator_opl_registers_base_3_start_attack(this_, 1);
            }
        }
        st8(this_ + fm_operator_opl_registers_base_3.m_keyon_request, 0);
    }

    public static void fm_operator_opl_registers_base_3_clock_ssg_eg_state(int this_) {
        // work only happens once the attenuation crosses above 0x200
        if (Ymfm_h.bitfield(ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation), 9, 1) == 0) {
            return;
        }
        // 8 SSG-EG modes:
        // 000: repeat normally
        // 001: run once, hold low
        // 010: repeat, alternating between inverted/non-inverted
        // 011: run once, hold high
        // 100: inverted repeat normally
        // 101: inverted run once, hold low
        // 110: inverted repeat, alternating between inverted/non-inverted
        // 111: inverted run once, hold high
        int mode = Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs));
        // hold modes (1/3/5/7)
        if (Ymfm_h.bitfield(mode, 0, 1) != 0) {
            // set the inverted flag to the end state (0 for modes 1/7, 1 for modes 3/5)
            st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, (Ymfm_h.bitfield(mode, 2, 1) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // if holding, force the attenuation to the expected value once we're
            // past the attack phase
            if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) != Ymfm_h.EG_ATTACK) {
                st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, ldu8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted) != 0 ? 0x200 : 0x3ff);
            }
        } else {
            // toggle invert in alternating mode (even in attack state)
            st8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted, (ldu8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // restart attack if in decay/sustain states
            if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_DECAY || ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_SUSTAIN) {
                fm_operator_opl_registers_base_3_start_attack(this_, 1);
            }
            // phase is reset to 0 in modes 0/4
            if (Ymfm_h.bitfield(mode, 1, 1) == 0) {
                st32(this_ + fm_operator_opl_registers_base_3.m_phase, 0);
            }
        }
        // in all modes, once we hit release state, attenuation is forced to maximum
        if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_RELEASE) {
            st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, 0x3ff);
        }
    }

    public static void fm_operator_opl_registers_base_3_clock_envelope(int this_, int env_counter) {
        // handle attack->decay transitions
        if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_ATTACK && ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) == 0) {
            st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_DECAY);
        }
        // handle decay->sustain transitions; it is important to do this immediately
        // after the attack->decay transition above in the event that the sustain level
        // is set to 0 (in which case we will skip right to sustain without doing any
        // decay); as an example where this can be heard, check the cymbals sound
        // in channel 0 of shinobi's test mode sound #5
        if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_DECAY && Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation), ld32(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.eg_sustain)) >= 0) {
            st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_SUSTAIN);
        }
        // fetch the appropriate 6-bit rate value from the cache
        int rate = ldu8(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.eg_rate + ld32(this_ + fm_operator_opl_registers_base_3.m_env_state));
        // compute the rate shift value; this is the shift needed to
        // apply to the env_counter such that it becomes a 5.11 fixed
        // point number
        int rate_shift = rate >>> 2;
        env_counter <<= rate_shift;
        // see if the fractional part is 0; if not, it's not time to clock
        if (Ymfm_h.bitfield(env_counter, 0, 11) != 0) {
            return;
        }
        // determine the increment based on the non-fractional part of env_counter
        int relevant_bits = Ymfm_h.bitfield(env_counter, Integer.compareUnsigned(rate_shift, 11) <= 0 ? 11 : rate_shift, 3);
        int increment = attenuation_increment(rate, relevant_bits);
        // attack is the only one that increases
        if (ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_ATTACK) {
            // glitch means that attack rates of 62/63 don't increment if
            // changed after the initial key on (where they are handled
            // specially); nukeykt confirms this happens on OPM, OPN, OPL/OPLL
            // at least so assuming it is true for everyone
            if (Integer.compareUnsigned(rate, 62) < 0) {
                st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) + (~ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) * increment >>> 4) & 0xffff);
            }
        } else {
            // non-SSG-EG cases just apply the increment
            if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs)) == 0) {
                st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) + increment & 0xffff);
            } else if (ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) < 0x200) {
                st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) + 4 * increment & 0xffff);
            }
            // clamp the final attenuation
            if (ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) >= 0x400) {
                st16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation, 0x3ff);
            }
            // transition from depress to attack
            if (false && ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_DEPRESS && ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) >= 0x200) {
                fm_operator_opl_registers_base_3_start_attack(this_, 0);
            }
            // transition from release to reverb, should switch at -18dB
            if (false && ld32(this_ + fm_operator_opl_registers_base_3.m_env_state) == Ymfm_h.EG_RELEASE && ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) >= 0xc0) {
                st32(this_ + fm_operator_opl_registers_base_3.m_env_state, Ymfm_h.EG_REVERB);
            }
        }
    }

    public static void fm_operator_opl_registers_base_3_clock_phase(int this_, int lfo_raw_pm) {
        // read from the cache, or recalculate if PM active
        int phase_step = ld32(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.phase_step);
        if (phase_step == Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC) {
            phase_step = Ymfm_opl.opl_registers_base_3_compute_phase_step(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_choffs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs), this_ + fm_operator_opl_registers_base_3.m_cache, lfo_raw_pm);
        }
        // finally apply the step to the current phase value
        st32(this_ + fm_operator_opl_registers_base_3.m_phase, ld32(this_ + fm_operator_opl_registers_base_3.m_phase) + phase_step);
    }

    public static int fm_operator_opl_registers_base_3_envelope_attenuation(int this_, int am_offset) {
        final int fp = enter(16);
        final int result_p = fp + 0;
        st32(result_p, ldu16(this_ + fm_operator_opl_registers_base_3.m_env_attenuation) >> ldu8(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.eg_shift));
        // invert if necessary due to SSG-EG
        if (false && ldu8(this_ + fm_operator_opl_registers_base_3.m_ssg_inverted) != 0) {
            st32(result_p, 0x200 - ld32(result_p) & 0x3ff);
        }
        // add in LFO AM modulation
        if (Ymfm_opl_h.opl_registers_base_3_op_lfo_am_enable(ld32(this_ + fm_operator_opl_registers_base_3.m_regs), ld32(this_ + fm_operator_opl_registers_base_3.m_opoffs)) != 0) {
            st32(result_p, ld32(result_p) + am_offset);
        }
        // add in total level and KSL from the cache
        st32(result_p, ld32(result_p) + ld32(this_ + fm_operator_opl_registers_base_3.m_cache + opdata_cache.total_level));
        // clamp to max, apply shift, and return
        return leave(fp + 16, ld32(Algorithm_std.min_unsigned_int(result_p, st32a(fp + 4, 0x3ff))));
    }

    public static void fm_operator_opl_registers_base_4_fm_operator_fm_engine_base_opl_registers_base_4_unsigned_int(int this_, int owner, int opoffs) {
        st32(this_ + fm_operator_opl_registers_base_4.m_choffs, 0);
        st32(this_ + fm_operator_opl_registers_base_4.m_opoffs, opoffs);
        st32(this_ + fm_operator_opl_registers_base_4.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_4.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_4.m_keyon_live, 0);
        Ymfm_fm_h.opdata_cache_opdata_cache(this_ + fm_operator_opl_registers_base_4.m_cache);
        st32(this_ + fm_operator_opl_registers_base_4.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(owner));
        st32(this_ + fm_operator_opl_registers_base_4.m_owner, owner);
    }

    public static int fm_operator_opl_registers_base_4_fm_operator_fm_engine_base_opl_registers_base_4_unsigned_int_new(int this_, int owner, int opoffs) {
        fm_operator_opl_registers_base_4_fm_operator_fm_engine_base_opl_registers_base_4_unsigned_int(this_, owner, opoffs);
        return this_;
    }

    public static void fm_operator_opl_registers_base_4_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_operator_opl_registers_base_4.m_phase);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + fm_operator_opl_registers_base_4.m_env_attenuation);
        Ymfm_h.ymfm_saved_state_save_restore_envelope_state(state, this_ + fm_operator_opl_registers_base_4.m_env_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_4.m_ssg_inverted);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_4.m_key_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opl_registers_base_4.m_keyon_live);
    }

    public static void fm_operator_opl_registers_base_4_reset(int this_) {
        // reset our data
        st32(this_ + fm_operator_opl_registers_base_4.m_phase, 0);
        st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opl_registers_base_4.m_key_state, 0);
        st8(this_ + fm_operator_opl_registers_base_4.m_keyon_live, 0);
    }

    public static int fm_operator_opl_registers_base_4_prepare(int this_) {
        // cache the data
        Ymfm_opl.opl_registers_base_4_cache_operator_data(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_choffs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs), this_ + fm_operator_opl_registers_base_4.m_cache);
        // clock the key state
        fm_operator_opl_registers_base_4_clock_keystate(this_, ldu8(this_ + fm_operator_opl_registers_base_4.m_keyon_live) != 0 ? 1 : 0);
        st8(this_ + fm_operator_opl_registers_base_4.m_keyon_live, ldu8(this_ + fm_operator_opl_registers_base_4.m_keyon_live) & ~(1 << Ymfm_fm_h.KEYON_CSM));
        // we're active until we're quiet after the release
        return ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) != (false ? Ymfm_h.EG_REVERB : Ymfm_h.EG_RELEASE) || Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_4_EG_QUIET) < 0 ? 1 : 0;
    }

    public static void fm_operator_opl_registers_base_4_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the SSG-EG state (OPN/OPNA)
        if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs)) != 0) {
            fm_operator_opl_registers_base_4_clock_ssg_eg_state(this_);
        } else {
            st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, 0);
        }
        // clock the envelope if on an envelope cycle; env_counter is a x.2 value
        if (Ymfm_h.bitfield(env_counter, 0, 2) == 0) {
            fm_operator_opl_registers_base_4_clock_envelope(this_, env_counter >>> 2);
        }
        // clock the phase
        fm_operator_opl_registers_base_4_clock_phase(this_, lfo_raw_pm);
    }

    public static int fm_operator_opl_registers_base_4_compute_volume(int this_, int phase, int am_offset) {
        // the low 10 bits of phase represents a full 2*PI period over
        // the full sin wave
        // early out if the envelope is effectively off
        if (Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation), Ymfm_fm_h.fm_operator_opl_registers_base_4_EG_QUIET) > 0) {
            return 0;
        }
        // get the absolute value of the sin, as attenuation, as a 4.8 fixed point value
        int sin_attenuation = ldu16(ld32(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.waveform) + (phase & Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH - 1) * 2);
        // get the attenuation from the evelope generator as a 4.6 value, shifted up to 4.8
        int env_attenuation = fm_operator_opl_registers_base_4_envelope_attenuation(this_, am_offset) << 2;
        // combine into a 5.8 value, then convert from attenuation to 13-bit linear volume
        int result = attenuation_to_volume((sin_attenuation & 0x7fff) + env_attenuation);
        // negate if in the negative part of the sin wave (sign bit gives 14 bits)
        return Ymfm_h.bitfield(sin_attenuation, 15, 1) != 0 ? -result : result;
    }

    public static int fm_operator_opl_registers_base_4_compute_noise_volume(int this_, int am_offset) {
        // application manual says the logarithmic transform is not applied here, so we
        // just use the raw envelope attenuation, inverted (since 0 attenuation should be
        // maximum), and shift it up from a 10-bit value to an 11-bit value
        int result = (fm_operator_opl_registers_base_4_envelope_attenuation(this_, am_offset) ^ 0x3ff) << 1;
        // QUESTION: is AM applied still?
        // negate based on the noise state
        return Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_4_noise_state(ld32(this_ + fm_operator_opl_registers_base_4.m_regs)), 0, 1) != 0 ? -result : result;
    }

    public static void fm_operator_opl_registers_base_4_keyonoff(int this_, int on, int type) {
        int last_keyon_live = ldu8(this_ + fm_operator_opl_registers_base_4.m_keyon_live);
        st8(this_ + fm_operator_opl_registers_base_4.m_keyon_live, (ldu8(this_ + fm_operator_opl_registers_base_4.m_keyon_live) & ~(1 << type) | Ymfm_h.bitfield(on, 0, 1) << type) & 0xff);
        if (last_keyon_live == 0 && ldu8(this_ + fm_operator_opl_registers_base_4.m_keyon_live) != 0) {
            st8(this_ + fm_operator_opl_registers_base_4.m_keyon_request, 1);
        }
    }

    public static void fm_operator_opl_registers_base_4_start_attack(int this_, int is_restart) {
        // don't change anything if already in attack state
        if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_ATTACK) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_ATTACK);
        // generally not inverted at start, except if SSG-EG is enabled and
        // one of the inverted modes is specified; leave this alone on a
        // restart, as it is managed by the clock_ssg_eg_state() code
        if (false && is_restart == 0) {
            st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs)) & Ymfm_h.bitfield(Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs)), 2, 1) & 0xff);
        }
        // reset the phase when we start an attack due to a key on
        // (but not when due to an SSG-EG restart except in certain cases
        // managed directly by the SSG-EG code)
        if (is_restart == 0) {
            st32(this_ + fm_operator_opl_registers_base_4.m_phase, 0);
        }
        // if the attack rate >= 62 then immediately go to max attenuation
        if (ldu8(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK) >= 62) {
            st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, 0);
        }
    }

    public static void fm_operator_opl_registers_base_4_start_release(int this_) {
        // don't change anything if already in release state
        if (Integer.compareUnsigned(ld32(this_ + fm_operator_opl_registers_base_4.m_env_state), Ymfm_h.EG_RELEASE) >= 0) {
            return;
        }
        st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_RELEASE);
        // if attenuation if inverted due to SSG-EG, snap the inverted attenuation
        // as the starting point
        if (false && ldu8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted) != 0) {
            st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, 0x200 - ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) & 0x3ff);
            st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, 0);
        }
    }

    public static void fm_operator_opl_registers_base_4_clock_keystate(int this_, int keystate) {
        // has the key changed?
        if ((keystate ^ ldu8(this_ + fm_operator_opl_registers_base_4.m_key_state)) != 0) {
            st8(this_ + fm_operator_opl_registers_base_4.m_key_state, keystate & 0xff);
            // if the key has turned on, start the attack
            if (keystate != 0) {
                // OPLL has a DP ("depress"?) state to bring the volume
                // down before starting the attack
                if (false && ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) < 0x200) {
                    st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_DEPRESS);
                } else {
                    fm_operator_opl_registers_base_4_start_attack(this_, 0);
                }
            } else {
                fm_operator_opl_registers_base_4_start_release(this_);
            }
        } else if (ldu8(this_ + fm_operator_opl_registers_base_4.m_keyon_request) != 0) {
            if (keystate != 0) {
                // send a key on again
                st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_RELEASE);
                fm_operator_opl_registers_base_4_start_attack(this_, 1);
            }
        }
        st8(this_ + fm_operator_opl_registers_base_4.m_keyon_request, 0);
    }

    public static void fm_operator_opl_registers_base_4_clock_ssg_eg_state(int this_) {
        // work only happens once the attenuation crosses above 0x200
        if (Ymfm_h.bitfield(ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation), 9, 1) == 0) {
            return;
        }
        // 8 SSG-EG modes:
        // 000: repeat normally
        // 001: run once, hold low
        // 010: repeat, alternating between inverted/non-inverted
        // 011: run once, hold high
        // 100: inverted repeat normally
        // 101: inverted run once, hold low
        // 110: inverted repeat, alternating between inverted/non-inverted
        // 111: inverted run once, hold high
        int mode = Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs));
        // hold modes (1/3/5/7)
        if (Ymfm_h.bitfield(mode, 0, 1) != 0) {
            // set the inverted flag to the end state (0 for modes 1/7, 1 for modes 3/5)
            st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, (Ymfm_h.bitfield(mode, 2, 1) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // if holding, force the attenuation to the expected value once we're
            // past the attack phase
            if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) != Ymfm_h.EG_ATTACK) {
                st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, ldu8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted) != 0 ? 0x200 : 0x3ff);
            }
        } else {
            // toggle invert in alternating mode (even in attack state)
            st8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted, (ldu8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // restart attack if in decay/sustain states
            if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_DECAY || ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_SUSTAIN) {
                fm_operator_opl_registers_base_4_start_attack(this_, 1);
            }
            // phase is reset to 0 in modes 0/4
            if (Ymfm_h.bitfield(mode, 1, 1) == 0) {
                st32(this_ + fm_operator_opl_registers_base_4.m_phase, 0);
            }
        }
        // in all modes, once we hit release state, attenuation is forced to maximum
        if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_RELEASE) {
            st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, 0x3ff);
        }
    }

    public static void fm_operator_opl_registers_base_4_clock_envelope(int this_, int env_counter) {
        // handle attack->decay transitions
        if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_ATTACK && ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) == 0) {
            st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_DECAY);
        }
        // handle decay->sustain transitions; it is important to do this immediately
        // after the attack->decay transition above in the event that the sustain level
        // is set to 0 (in which case we will skip right to sustain without doing any
        // decay); as an example where this can be heard, check the cymbals sound
        // in channel 0 of shinobi's test mode sound #5
        if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_DECAY && Integer.compareUnsigned(ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation), ld32(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.eg_sustain)) >= 0) {
            st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_SUSTAIN);
        }
        // fetch the appropriate 6-bit rate value from the cache
        int rate = ldu8(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.eg_rate + ld32(this_ + fm_operator_opl_registers_base_4.m_env_state));
        // compute the rate shift value; this is the shift needed to
        // apply to the env_counter such that it becomes a 5.11 fixed
        // point number
        int rate_shift = rate >>> 2;
        env_counter <<= rate_shift;
        // see if the fractional part is 0; if not, it's not time to clock
        if (Ymfm_h.bitfield(env_counter, 0, 11) != 0) {
            return;
        }
        // determine the increment based on the non-fractional part of env_counter
        int relevant_bits = Ymfm_h.bitfield(env_counter, Integer.compareUnsigned(rate_shift, 11) <= 0 ? 11 : rate_shift, 3);
        int increment = attenuation_increment(rate, relevant_bits);
        // attack is the only one that increases
        if (ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_ATTACK) {
            // glitch means that attack rates of 62/63 don't increment if
            // changed after the initial key on (where they are handled
            // specially); nukeykt confirms this happens on OPM, OPN, OPL/OPLL
            // at least so assuming it is true for everyone
            if (Integer.compareUnsigned(rate, 62) < 0) {
                st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) + (~ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) * increment >>> 4) & 0xffff);
            }
        } else {
            // non-SSG-EG cases just apply the increment
            if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs)) == 0) {
                st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) + increment & 0xffff);
            } else if (ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) < 0x200) {
                st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) + 4 * increment & 0xffff);
            }
            // clamp the final attenuation
            if (ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) >= 0x400) {
                st16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation, 0x3ff);
            }
            // transition from depress to attack
            if (false && ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_DEPRESS && ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) >= 0x200) {
                fm_operator_opl_registers_base_4_start_attack(this_, 0);
            }
            // transition from release to reverb, should switch at -18dB
            if (false && ld32(this_ + fm_operator_opl_registers_base_4.m_env_state) == Ymfm_h.EG_RELEASE && ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) >= 0xc0) {
                st32(this_ + fm_operator_opl_registers_base_4.m_env_state, Ymfm_h.EG_REVERB);
            }
        }
    }

    public static void fm_operator_opl_registers_base_4_clock_phase(int this_, int lfo_raw_pm) {
        // read from the cache, or recalculate if PM active
        int phase_step = ld32(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.phase_step);
        if (phase_step == Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC) {
            phase_step = Ymfm_opl.opl_registers_base_4_compute_phase_step(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_choffs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs), this_ + fm_operator_opl_registers_base_4.m_cache, lfo_raw_pm);
        }
        // finally apply the step to the current phase value
        st32(this_ + fm_operator_opl_registers_base_4.m_phase, ld32(this_ + fm_operator_opl_registers_base_4.m_phase) + phase_step);
    }

    public static int fm_operator_opl_registers_base_4_envelope_attenuation(int this_, int am_offset) {
        final int fp = enter(16);
        final int result_p = fp + 0;
        st32(result_p, ldu16(this_ + fm_operator_opl_registers_base_4.m_env_attenuation) >> ldu8(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.eg_shift));
        // invert if necessary due to SSG-EG
        if (false && ldu8(this_ + fm_operator_opl_registers_base_4.m_ssg_inverted) != 0) {
            st32(result_p, 0x200 - ld32(result_p) & 0x3ff);
        }
        // add in LFO AM modulation
        if (Ymfm_opl_h.opl_registers_base_4_op_lfo_am_enable(ld32(this_ + fm_operator_opl_registers_base_4.m_regs), ld32(this_ + fm_operator_opl_registers_base_4.m_opoffs)) != 0) {
            st32(result_p, ld32(result_p) + am_offset);
        }
        // add in total level and KSL from the cache
        st32(result_p, ld32(result_p) + ld32(this_ + fm_operator_opl_registers_base_4.m_cache + opdata_cache.total_level));
        // clamp to max, apply shift, and return
        return leave(fp + 16, ld32(Algorithm_std.min_unsigned_int(result_p, st32a(fp + 4, 0x3ff))));
    }

    public static void fm_operator_opll_registers_fm_operator_fm_engine_base_opll_registers_unsigned_int(int this_, int owner, int opoffs) {
        st32(this_ + fm_operator_opll_registers.m_choffs, 0);
        st32(this_ + fm_operator_opll_registers.m_opoffs, opoffs);
        st32(this_ + fm_operator_opll_registers.m_phase, 0);
        st16(this_ + fm_operator_opll_registers.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opll_registers.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opll_registers.m_key_state, 0);
        st8(this_ + fm_operator_opll_registers.m_keyon_live, 0);
        Ymfm_fm_h.opdata_cache_opdata_cache(this_ + fm_operator_opll_registers.m_cache);
        st32(this_ + fm_operator_opll_registers.m_regs, Ymfm_fm_h.fm_engine_base_opll_registers_regs(owner));
        st32(this_ + fm_operator_opll_registers.m_owner, owner);
    }

    public static int fm_operator_opll_registers_fm_operator_fm_engine_base_opll_registers_unsigned_int_new(int this_, int owner, int opoffs) {
        fm_operator_opll_registers_fm_operator_fm_engine_base_opll_registers_unsigned_int(this_, owner, opoffs);
        return this_;
    }

    public static void fm_operator_opll_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_operator_opll_registers.m_phase);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_short(state, this_ + fm_operator_opll_registers.m_env_attenuation);
        Ymfm_h.ymfm_saved_state_save_restore_envelope_state(state, this_ + fm_operator_opll_registers.m_env_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opll_registers.m_ssg_inverted);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opll_registers.m_key_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_operator_opll_registers.m_keyon_live);
    }

    public static void fm_operator_opll_registers_reset(int this_) {
        // reset our data
        st32(this_ + fm_operator_opll_registers.m_phase, 0);
        st16(this_ + fm_operator_opll_registers.m_env_attenuation, 0x3ff);
        st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_RELEASE);
        st8(this_ + fm_operator_opll_registers.m_ssg_inverted, 0);
        st8(this_ + fm_operator_opll_registers.m_key_state, 0);
        st8(this_ + fm_operator_opll_registers.m_keyon_live, 0);
    }

    public static int fm_operator_opll_registers_prepare(int this_) {
        // cache the data
        Ymfm_opl.opll_registers_cache_operator_data(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_choffs), ld32(this_ + fm_operator_opll_registers.m_opoffs), this_ + fm_operator_opll_registers.m_cache);
        // clock the key state
        fm_operator_opll_registers_clock_keystate(this_, ldu8(this_ + fm_operator_opll_registers.m_keyon_live) != 0 ? 1 : 0);
        st8(this_ + fm_operator_opll_registers.m_keyon_live, ldu8(this_ + fm_operator_opll_registers.m_keyon_live) & ~(1 << Ymfm_fm_h.KEYON_CSM));
        // we're active until we're quiet after the release
        return ld32(this_ + fm_operator_opll_registers.m_env_state) != (false ? Ymfm_h.EG_REVERB : Ymfm_h.EG_RELEASE) || Integer.compareUnsigned(ldu16(this_ + fm_operator_opll_registers.m_env_attenuation), Ymfm_fm_h.fm_operator_opll_registers_EG_QUIET) < 0 ? 1 : 0;
    }

    public static void fm_operator_opll_registers_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the SSG-EG state (OPN/OPNA)
        if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_opoffs)) != 0) {
            fm_operator_opll_registers_clock_ssg_eg_state(this_);
        } else {
            st8(this_ + fm_operator_opll_registers.m_ssg_inverted, 0);
        }
        // clock the envelope if on an envelope cycle; env_counter is a x.2 value
        if (Ymfm_h.bitfield(env_counter, 0, 2) == 0) {
            fm_operator_opll_registers_clock_envelope(this_, env_counter >>> 2);
        }
        // clock the phase
        fm_operator_opll_registers_clock_phase(this_, lfo_raw_pm);
    }

    public static int fm_operator_opll_registers_compute_volume(int this_, int phase, int am_offset) {
        // the low 10 bits of phase represents a full 2*PI period over
        // the full sin wave
        // early out if the envelope is effectively off
        if (Integer.compareUnsigned(ldu16(this_ + fm_operator_opll_registers.m_env_attenuation), Ymfm_fm_h.fm_operator_opll_registers_EG_QUIET) > 0) {
            return 0;
        }
        // get the absolute value of the sin, as attenuation, as a 4.8 fixed point value
        int sin_attenuation = ldu16(ld32(this_ + fm_operator_opll_registers.m_cache + opdata_cache.waveform) + (phase & Ymfm_fm_h.fm_registers_base_WAVEFORM_LENGTH - 1) * 2);
        // get the attenuation from the evelope generator as a 4.6 value, shifted up to 4.8
        int env_attenuation = fm_operator_opll_registers_envelope_attenuation(this_, am_offset) << 2;
        // combine into a 5.8 value, then convert from attenuation to 13-bit linear volume
        int result = attenuation_to_volume((sin_attenuation & 0x7fff) + env_attenuation);
        // negate if in the negative part of the sin wave (sign bit gives 14 bits)
        return Ymfm_h.bitfield(sin_attenuation, 15, 1) != 0 ? -result : result;
    }

    public static int fm_operator_opll_registers_compute_noise_volume(int this_, int am_offset) {
        // application manual says the logarithmic transform is not applied here, so we
        // just use the raw envelope attenuation, inverted (since 0 attenuation should be
        // maximum), and shift it up from a 10-bit value to an 11-bit value
        int result = (fm_operator_opll_registers_envelope_attenuation(this_, am_offset) ^ 0x3ff) << 1;
        // QUESTION: is AM applied still?
        // negate based on the noise state
        return Ymfm_h.bitfield(Ymfm_opl_h.opll_registers_noise_state(ld32(this_ + fm_operator_opll_registers.m_regs)), 0, 1) != 0 ? -result : result;
    }

    public static void fm_operator_opll_registers_keyonoff(int this_, int on, int type) {
        int last_keyon_live = ldu8(this_ + fm_operator_opll_registers.m_keyon_live);
        st8(this_ + fm_operator_opll_registers.m_keyon_live, (ldu8(this_ + fm_operator_opll_registers.m_keyon_live) & ~(1 << type) | Ymfm_h.bitfield(on, 0, 1) << type) & 0xff);
        if (last_keyon_live == 0 && ldu8(this_ + fm_operator_opll_registers.m_keyon_live) != 0) {
            st8(this_ + fm_operator_opll_registers.m_keyon_request, 1);
        }
    }

    public static void fm_operator_opll_registers_start_attack(int this_, int is_restart) {
        // don't change anything if already in attack state
        if (ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_ATTACK) {
            return;
        }
        st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_ATTACK);
        // generally not inverted at start, except if SSG-EG is enabled and
        // one of the inverted modes is specified; leave this alone on a
        // restart, as it is managed by the clock_ssg_eg_state() code
        if (false && is_restart == 0) {
            st8(this_ + fm_operator_opll_registers.m_ssg_inverted, Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_opoffs)) & Ymfm_h.bitfield(Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_opoffs)), 2, 1) & 0xff);
        }
        // reset the phase when we start an attack due to a key on
        // (but not when due to an SSG-EG restart except in certain cases
        // managed directly by the SSG-EG code)
        if (is_restart == 0) {
            st32(this_ + fm_operator_opll_registers.m_phase, 0);
        }
        // if the attack rate >= 62 then immediately go to max attenuation
        if (ldu8(this_ + fm_operator_opll_registers.m_cache + opdata_cache.eg_rate + Ymfm_h.EG_ATTACK) >= 62) {
            st16(this_ + fm_operator_opll_registers.m_env_attenuation, 0);
        }
    }

    public static void fm_operator_opll_registers_start_release(int this_) {
        // don't change anything if already in release state
        if (Integer.compareUnsigned(ld32(this_ + fm_operator_opll_registers.m_env_state), Ymfm_h.EG_RELEASE) >= 0) {
            return;
        }
        st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_RELEASE);
        // if attenuation if inverted due to SSG-EG, snap the inverted attenuation
        // as the starting point
        if (false && ldu8(this_ + fm_operator_opll_registers.m_ssg_inverted) != 0) {
            st16(this_ + fm_operator_opll_registers.m_env_attenuation, 0x200 - ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) & 0x3ff);
            st8(this_ + fm_operator_opll_registers.m_ssg_inverted, 0);
        }
    }

    public static void fm_operator_opll_registers_clock_keystate(int this_, int keystate) {
        // has the key changed?
        if ((keystate ^ ldu8(this_ + fm_operator_opll_registers.m_key_state)) != 0) {
            st8(this_ + fm_operator_opll_registers.m_key_state, keystate & 0xff);
            // if the key has turned on, start the attack
            if (keystate != 0) {
                // OPLL has a DP ("depress"?) state to bring the volume
                // down before starting the attack
                if (true && ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) < 0x200) {
                    st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_DEPRESS);
                } else {
                    fm_operator_opll_registers_start_attack(this_, 0);
                }
            } else {
                fm_operator_opll_registers_start_release(this_);
            }
        } else if (ldu8(this_ + fm_operator_opll_registers.m_keyon_request) != 0) {
            if (keystate != 0) {
                // send a key on again
                st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_RELEASE);
                fm_operator_opll_registers_start_attack(this_, 1);
            }
        }
        st8(this_ + fm_operator_opll_registers.m_keyon_request, 0);
    }

    public static void fm_operator_opll_registers_clock_ssg_eg_state(int this_) {
        // work only happens once the attenuation crosses above 0x200
        if (Ymfm_h.bitfield(ldu16(this_ + fm_operator_opll_registers.m_env_attenuation), 9, 1) == 0) {
            return;
        }
        // 8 SSG-EG modes:
        // 000: repeat normally
        // 001: run once, hold low
        // 010: repeat, alternating between inverted/non-inverted
        // 011: run once, hold high
        // 100: inverted repeat normally
        // 101: inverted run once, hold low
        // 110: inverted repeat, alternating between inverted/non-inverted
        // 111: inverted run once, hold high
        int mode = Ymfm_fm_h.fm_registers_base_op_ssg_eg_mode(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_opoffs));
        // hold modes (1/3/5/7)
        if (Ymfm_h.bitfield(mode, 0, 1) != 0) {
            // set the inverted flag to the end state (0 for modes 1/7, 1 for modes 3/5)
            st8(this_ + fm_operator_opll_registers.m_ssg_inverted, (Ymfm_h.bitfield(mode, 2, 1) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // if holding, force the attenuation to the expected value once we're
            // past the attack phase
            if (ld32(this_ + fm_operator_opll_registers.m_env_state) != Ymfm_h.EG_ATTACK) {
                st16(this_ + fm_operator_opll_registers.m_env_attenuation, ldu8(this_ + fm_operator_opll_registers.m_ssg_inverted) != 0 ? 0x200 : 0x3ff);
            }
        } else {
            // toggle invert in alternating mode (even in attack state)
            st8(this_ + fm_operator_opll_registers.m_ssg_inverted, (ldu8(this_ + fm_operator_opll_registers.m_ssg_inverted) ^ Ymfm_h.bitfield(mode, 1, 1)) & 0xff);
            // restart attack if in decay/sustain states
            if (ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_DECAY || ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_SUSTAIN) {
                fm_operator_opll_registers_start_attack(this_, 1);
            }
            // phase is reset to 0 in modes 0/4
            if (Ymfm_h.bitfield(mode, 1, 1) == 0) {
                st32(this_ + fm_operator_opll_registers.m_phase, 0);
            }
        }
        // in all modes, once we hit release state, attenuation is forced to maximum
        if (ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_RELEASE) {
            st16(this_ + fm_operator_opll_registers.m_env_attenuation, 0x3ff);
        }
    }

    public static void fm_operator_opll_registers_clock_envelope(int this_, int env_counter) {
        // handle attack->decay transitions
        if (ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_ATTACK && ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) == 0) {
            st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_DECAY);
        }
        // handle decay->sustain transitions; it is important to do this immediately
        // after the attack->decay transition above in the event that the sustain level
        // is set to 0 (in which case we will skip right to sustain without doing any
        // decay); as an example where this can be heard, check the cymbals sound
        // in channel 0 of shinobi's test mode sound #5
        if (ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_DECAY && Integer.compareUnsigned(ldu16(this_ + fm_operator_opll_registers.m_env_attenuation), ld32(this_ + fm_operator_opll_registers.m_cache + opdata_cache.eg_sustain)) >= 0) {
            st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_SUSTAIN);
        }
        // fetch the appropriate 6-bit rate value from the cache
        int rate = ldu8(this_ + fm_operator_opll_registers.m_cache + opdata_cache.eg_rate + ld32(this_ + fm_operator_opll_registers.m_env_state));
        // compute the rate shift value; this is the shift needed to
        // apply to the env_counter such that it becomes a 5.11 fixed
        // point number
        int rate_shift = rate >>> 2;
        env_counter <<= rate_shift;
        // see if the fractional part is 0; if not, it's not time to clock
        if (Ymfm_h.bitfield(env_counter, 0, 11) != 0) {
            return;
        }
        // determine the increment based on the non-fractional part of env_counter
        int relevant_bits = Ymfm_h.bitfield(env_counter, Integer.compareUnsigned(rate_shift, 11) <= 0 ? 11 : rate_shift, 3);
        int increment = attenuation_increment(rate, relevant_bits);
        // attack is the only one that increases
        if (ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_ATTACK) {
            // glitch means that attack rates of 62/63 don't increment if
            // changed after the initial key on (where they are handled
            // specially); nukeykt confirms this happens on OPM, OPN, OPL/OPLL
            // at least so assuming it is true for everyone
            if (Integer.compareUnsigned(rate, 62) < 0) {
                st16(this_ + fm_operator_opll_registers.m_env_attenuation, ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) + (~ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) * increment >>> 4) & 0xffff);
            }
        } else {
            // non-SSG-EG cases just apply the increment
            if (Ymfm_fm_h.fm_registers_base_op_ssg_eg_enable(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_opoffs)) == 0) {
                st16(this_ + fm_operator_opll_registers.m_env_attenuation, ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) + increment & 0xffff);
            } else if (ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) < 0x200) {
                st16(this_ + fm_operator_opll_registers.m_env_attenuation, ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) + 4 * increment & 0xffff);
            }
            // clamp the final attenuation
            if (ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) >= 0x400) {
                st16(this_ + fm_operator_opll_registers.m_env_attenuation, 0x3ff);
            }
            // transition from depress to attack
            if (true && ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_DEPRESS && ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) >= 0x200) {
                fm_operator_opll_registers_start_attack(this_, 0);
            }
            // transition from release to reverb, should switch at -18dB
            if (false && ld32(this_ + fm_operator_opll_registers.m_env_state) == Ymfm_h.EG_RELEASE && ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) >= 0xc0) {
                st32(this_ + fm_operator_opll_registers.m_env_state, Ymfm_h.EG_REVERB);
            }
        }
    }

    public static void fm_operator_opll_registers_clock_phase(int this_, int lfo_raw_pm) {
        // read from the cache, or recalculate if PM active
        int phase_step = ld32(this_ + fm_operator_opll_registers.m_cache + opdata_cache.phase_step);
        if (phase_step == Ymfm_fm_h.opdata_cache_PHASE_STEP_DYNAMIC) {
            phase_step = Ymfm_opl.opll_registers_compute_phase_step(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_choffs), ld32(this_ + fm_operator_opll_registers.m_opoffs), this_ + fm_operator_opll_registers.m_cache, lfo_raw_pm);
        }
        // finally apply the step to the current phase value
        st32(this_ + fm_operator_opll_registers.m_phase, ld32(this_ + fm_operator_opll_registers.m_phase) + phase_step);
    }

    public static int fm_operator_opll_registers_envelope_attenuation(int this_, int am_offset) {
        final int fp = enter(16);
        final int result_p = fp + 0;
        st32(result_p, ldu16(this_ + fm_operator_opll_registers.m_env_attenuation) >> ldu8(this_ + fm_operator_opll_registers.m_cache + opdata_cache.eg_shift));
        // invert if necessary due to SSG-EG
        if (false && ldu8(this_ + fm_operator_opll_registers.m_ssg_inverted) != 0) {
            st32(result_p, 0x200 - ld32(result_p) & 0x3ff);
        }
        // add in LFO AM modulation
        if (Ymfm_opl_h.opll_registers_op_lfo_am_enable(ld32(this_ + fm_operator_opll_registers.m_regs), ld32(this_ + fm_operator_opll_registers.m_opoffs)) != 0) {
            st32(result_p, ld32(result_p) + am_offset);
        }
        // add in total level and KSL from the cache
        st32(result_p, ld32(result_p) + ld32(this_ + fm_operator_opll_registers.m_cache + opdata_cache.total_level));
        // clamp to max, apply shift, and return
        return leave(fp + 16, ld32(Algorithm_std.min_unsigned_int(result_p, st32a(fp + 4, 0x3ff))));
    }

    public static void fm_channel_opl_registers_base_1_fm_channel(int this_, int owner, int choffs) {
        st32(this_ + fm_channel_opl_registers_base_1.m_choffs, choffs);
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback, 0);
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2, 0);
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback_in, 0);
        fill(this_ + fm_channel_opl_registers_base_1.m_op, 0, array_fm_operator_opl_registers_base_1_4.SIZEOF);
        st32(this_ + fm_channel_opl_registers_base_1.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_regs(owner));
        st32(this_ + fm_channel_opl_registers_base_1.m_owner, owner);
    }

    public static int fm_channel_opl_registers_base_1_fm_channel_new(int this_, int owner, int choffs) {
        fm_channel_opl_registers_base_1_fm_channel(this_, owner, choffs);
        return this_;
    }

    public static void fm_channel_opl_registers_base_1_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_1.m_feedback);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_1.m_feedback + 2);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_1.m_feedback_in);
    }

    public static void fm_channel_opl_registers_base_1_reset(int this_) {
        // reset our data
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback, lds16(st16a(this_ + fm_channel_opl_registers_base_1.m_feedback + 2, 0)));
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback_in, 0);
    }

    public static void fm_channel_opl_registers_base_1_keyonoff(int this_, int states, int type, int chnum) {
        final int fp = enter(272);
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_1_4u_size(this_ + fm_channel_opl_registers_base_1.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_1_keyonoff(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum)), Ymfm_h.bitfield(states, opnum, 1), type);
            }
        }
        if (false && (Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK >>> chnum & 1) != 0) {
            for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_1_4u_size(this_ + fm_channel_opl_registers_base_1.m_op)) < 0; opnum++) {
                if (ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_6_char_char_const(s_52e9a34d, Ymfm_h.bitfield(states, opnum, 1) != 0 ? st8a(fp + 0, '+') : st8a(fp + 4, '-'), st32a(fp + 8, String_std.string_c_str(Ymfm_opl.opl_registers_base_1_log_keyon(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs), Ymfm_fm_h.fm_operator_opl_registers_base_1_opoffs(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum))), fp + 12))));
                }
            }
        }
        leave(fp + 272);
    }

    public static int fm_channel_opl_registers_base_1_prepare(int this_) {
        int active_mask = 0;
        // prepare all operators and determine if they are active
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_1_4u_size(this_ + fm_channel_opl_registers_base_1.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum)) != 0) {
                if (fm_operator_opl_registers_base_1_prepare(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum))) != 0) {
                    active_mask |= 1 << opnum;
                }
            }
        }
        return active_mask != 0 ? 1 : 0;
    }

    public static void fm_channel_opl_registers_base_1_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the feedback through
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback, lds16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2));
        st16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2, lds16(this_ + fm_channel_opl_registers_base_1.m_feedback_in));
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_1_4u_size(this_ + fm_channel_opl_registers_base_1.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_1_clock(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index_2(this_ + fm_channel_opl_registers_base_1.m_op, opnum)), env_counter, lfo_raw_pm);
            }
        }
    }

    public static void fm_channel_opl_registers_base_1_output_2op(int this_, int output, int rshift, int clipmax) {
        // The first 2 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_1_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_1_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_1.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_1.m_feedback_in, (short) fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_1_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs)) == 0) {
            return;
        }
        // Algorithms for two-operator case:
        // 0: O1 -> O2 -> out
        // 1: (O1 + O2) -> out
        int result = 0;
        if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_1_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs)), 0, 1) == 0) {
            // some OPL chips use the previous sample for modulation instead of
            // the current sample
            opmod = (true ? lds16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2) : op1value) >> 1;
            result = fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1))) + opmod, am_offset) >> rshift;
        } else {
            result = (true ? lds16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2) : op1value) >> rshift;
            result += fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1))), am_offset) >> rshift;
            int clipmin = -clipmax - 1;
            result = Ymfm_h.clamp(result, clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_1_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_1.m_choffs), output, result);
    }

    public static void fm_channel_opl_registers_base_1_output_4op(int this_, int output, int rshift, int clipmax) {
        final int fp = enter(16);
        // all 4 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_1_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_1_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_1.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_1.m_feedback_in, (short) fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_1_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs)) == 0) {
            leave(fp + 16);
            return;
        }
        // OPM/OPN offer 8 different connection algorithms for 4 operators,
        // and OPL3 offers 4 more, which we designate here as 8-11.
        // The operators are computed in order, with the inputs pulled from
        // an array of values (opout) that is populated as we go:
        // 0 = 0
        // 1 = O1
        // 2 = O2
        // 3 = O3
        // 4 = (O4)
        // 5 = O1+O2
        // 6 = O1+O3
        // 7 = O2+O3
        // The s_algorithm_ops table describes the inputs and outputs of each
        // algorithm as follows:
        // ---------x use opout[x] as operator 2 input
        // ------xxx- use opout[x] as operator 3 input
        // ---xxx---- use opout[x] as operator 4 input
        // --x------- include opout[1] in final sum
        // -x-------- include opout[2] in final sum
        // x--------- include opout[3] in final sum
        int algorithm_ops = ldu16(output_4op_s_algorithm_ops + Ymfm_opl_h.opl_registers_base_1_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs)) * 2);
        // populate the opout table
        final int opout = fp + 0;
        st16(opout, 0);
        st16(opout + 2, (short) op1value);
        // compute the 14-bit volume/value of operator 2
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 0, 1) * 2) >> 1;
        st16(opout + 4, (short) fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1))) + opmod, am_offset));
        st16(opout + 10, (short) (lds16(opout + 2) + lds16(opout + 4)));
        // compute the 14-bit volume/value of operator 3
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 1, 3) * 2) >> 1;
        st16(opout + 6, (short) fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 2)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 2))) + opmod, am_offset));
        st16(opout + 12, (short) (lds16(opout + 2) + lds16(opout + 6)));
        st16(opout + 14, (short) (lds16(opout + 4) + lds16(opout + 6)));
        // compute the 14-bit volume/value of operator 4; this could be a noise
        // value on the OPM; all algorithms consume OP4 output at a minimum
        int result = 0;
        if (Ymfm_fm_h.fm_registers_base_noise_enable(ld32(this_ + fm_channel_opl_registers_base_1.m_regs)) != 0 && ld32(this_ + fm_channel_opl_registers_base_1.m_choffs) == 7) {
            result = fm_operator_opl_registers_base_1_compute_noise_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 3)), am_offset);
        } else {
            opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 4, 3) * 2) >> 1;
            result = fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 3)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 3))) + opmod, am_offset);
        }
        result >>= rshift;
        // optionally add OP1, OP2, OP3
        int clipmin = -clipmax - 1;
        if (Ymfm_h.bitfield(algorithm_ops, 7, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 2) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 8, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 4) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 9, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 6) >> rshift), clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_1_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_1.m_choffs), output, result);
        leave(fp + 16);
    }

    public static void fm_channel_opl_registers_base_1_output_rhythm_ch6(int this_, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_1_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        // Bass Drum: this uses operators 12 and 15 (i.e., channel 6)
        // in an almost-normal way, except that if the algorithm is 1,
        // the first operator is ignored instead of added in
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_1_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_1.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_1.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int opout1 = lds16(st16a(this_ + fm_channel_opl_registers_base_1.m_feedback_in, (short) fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0))) + opmod, am_offset)));
        // compute the 14-bit volume/value of operator 2, which is the result
        opmod = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_1_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs)), 0, 1) != 0 ? 0 : opout1 >> 1;
        int result = fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1))) + opmod, am_offset) >> rshift;
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_1_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_1.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_1_output_rhythm_ch7(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_1_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        int noise_state = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_1_noise_state(ld32(this_ + fm_channel_opl_registers_base_1.m_regs)), 0, 1);
        // High Hat: this uses the envelope from operator 13 (channel 7),
        // and a combination of noise and the operator 13/17 phase select
        // to compute the phase
        int phase = phase_select << 9 | 0xd0 >> 2 * (noise_state ^ phase_select);
        int result = fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0)), phase, am_offset) >> rshift;
        // Snare Drum: this uses the envelope from operator 16 (channel 7),
        // and a combination of noise and operator 13 phase to pick a phase
        int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0)));
        phase = 0x100 << Ymfm_h.bitfield(op13phase, 8, 1) ^ noise_state << 8;
        result += fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_1_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_1.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_1_output_rhythm_ch8(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_1_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_1.m_regs), ld32(this_ + fm_channel_opl_registers_base_1.m_choffs));
        // Tom Tom: this is just a single operator processed normally
        int result = fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 0))), am_offset) >> rshift;
        // Top Cymbal: this uses the envelope from operator 17 (channel 8),
        // and the operator 13/17 phase select to compute the phase
        int phase = 0x100 | phase_select << 9;
        result += fm_operator_opl_registers_base_1_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_1_4u_op_index(this_ + fm_channel_opl_registers_base_1.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_1_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_1.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_2_fm_channel(int this_, int owner, int choffs) {
        st32(this_ + fm_channel_opl_registers_base_2.m_choffs, choffs);
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback, 0);
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2, 0);
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback_in, 0);
        fill(this_ + fm_channel_opl_registers_base_2.m_op, 0, array_fm_operator_opl_registers_base_2_4.SIZEOF);
        st32(this_ + fm_channel_opl_registers_base_2.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_regs(owner));
        st32(this_ + fm_channel_opl_registers_base_2.m_owner, owner);
    }

    public static int fm_channel_opl_registers_base_2_fm_channel_new(int this_, int owner, int choffs) {
        fm_channel_opl_registers_base_2_fm_channel(this_, owner, choffs);
        return this_;
    }

    public static void fm_channel_opl_registers_base_2_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_2.m_feedback);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_2.m_feedback + 2);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_2.m_feedback_in);
    }

    public static void fm_channel_opl_registers_base_2_reset(int this_) {
        // reset our data
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback, lds16(st16a(this_ + fm_channel_opl_registers_base_2.m_feedback + 2, 0)));
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback_in, 0);
    }

    public static void fm_channel_opl_registers_base_2_keyonoff(int this_, int states, int type, int chnum) {
        final int fp = enter(272);
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_2_4u_size(this_ + fm_channel_opl_registers_base_2.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_2_keyonoff(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum)), Ymfm_h.bitfield(states, opnum, 1), type);
            }
        }
        if (false && (Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK >>> chnum & 1) != 0) {
            for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_2_4u_size(this_ + fm_channel_opl_registers_base_2.m_op)) < 0; opnum++) {
                if (ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_6_char_char_const(s_52e9a34d, Ymfm_h.bitfield(states, opnum, 1) != 0 ? st8a(fp + 0, '+') : st8a(fp + 4, '-'), st32a(fp + 8, String_std.string_c_str(Ymfm_opl.opl_registers_base_2_log_keyon(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs), Ymfm_fm_h.fm_operator_opl_registers_base_2_opoffs(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum))), fp + 12))));
                }
            }
        }
        leave(fp + 272);
    }

    public static int fm_channel_opl_registers_base_2_prepare(int this_) {
        int active_mask = 0;
        // prepare all operators and determine if they are active
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_2_4u_size(this_ + fm_channel_opl_registers_base_2.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum)) != 0) {
                if (fm_operator_opl_registers_base_2_prepare(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum))) != 0) {
                    active_mask |= 1 << opnum;
                }
            }
        }
        return active_mask != 0 ? 1 : 0;
    }

    public static void fm_channel_opl_registers_base_2_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the feedback through
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback, lds16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2));
        st16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2, lds16(this_ + fm_channel_opl_registers_base_2.m_feedback_in));
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_2_4u_size(this_ + fm_channel_opl_registers_base_2.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_2_clock(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index_2(this_ + fm_channel_opl_registers_base_2.m_op, opnum)), env_counter, lfo_raw_pm);
            }
        }
    }

    public static void fm_channel_opl_registers_base_2_output_2op(int this_, int output, int rshift, int clipmax) {
        // The first 2 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_2_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_2_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_2.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_2.m_feedback_in, (short) fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_2_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs)) == 0) {
            return;
        }
        // Algorithms for two-operator case:
        // 0: O1 -> O2 -> out
        // 1: (O1 + O2) -> out
        int result = 0;
        if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_2_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs)), 0, 1) == 0) {
            // some OPL chips use the previous sample for modulation instead of
            // the current sample
            opmod = (true ? lds16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2) : op1value) >> 1;
            result = fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1))) + opmod, am_offset) >> rshift;
        } else {
            result = (true ? lds16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2) : op1value) >> rshift;
            result += fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1))), am_offset) >> rshift;
            int clipmin = -clipmax - 1;
            result = Ymfm_h.clamp(result, clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_2_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_2.m_choffs), output, result);
    }

    public static void fm_channel_opl_registers_base_2_output_4op(int this_, int output, int rshift, int clipmax) {
        final int fp = enter(16);
        // all 4 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_2_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_2_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_2.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_2.m_feedback_in, (short) fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_2_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs)) == 0) {
            leave(fp + 16);
            return;
        }
        // OPM/OPN offer 8 different connection algorithms for 4 operators,
        // and OPL3 offers 4 more, which we designate here as 8-11.
        // The operators are computed in order, with the inputs pulled from
        // an array of values (opout) that is populated as we go:
        // 0 = 0
        // 1 = O1
        // 2 = O2
        // 3 = O3
        // 4 = (O4)
        // 5 = O1+O2
        // 6 = O1+O3
        // 7 = O2+O3
        // The s_algorithm_ops table describes the inputs and outputs of each
        // algorithm as follows:
        // ---------x use opout[x] as operator 2 input
        // ------xxx- use opout[x] as operator 3 input
        // ---xxx---- use opout[x] as operator 4 input
        // --x------- include opout[1] in final sum
        // -x-------- include opout[2] in final sum
        // x--------- include opout[3] in final sum
        int algorithm_ops = ldu16(output_4op_s_algorithm_ops_2 + Ymfm_opl_h.opl_registers_base_2_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs)) * 2);
        // populate the opout table
        final int opout = fp + 0;
        st16(opout, 0);
        st16(opout + 2, (short) op1value);
        // compute the 14-bit volume/value of operator 2
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 0, 1) * 2) >> 1;
        st16(opout + 4, (short) fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1))) + opmod, am_offset));
        st16(opout + 10, (short) (lds16(opout + 2) + lds16(opout + 4)));
        // compute the 14-bit volume/value of operator 3
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 1, 3) * 2) >> 1;
        st16(opout + 6, (short) fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 2)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 2))) + opmod, am_offset));
        st16(opout + 12, (short) (lds16(opout + 2) + lds16(opout + 6)));
        st16(opout + 14, (short) (lds16(opout + 4) + lds16(opout + 6)));
        // compute the 14-bit volume/value of operator 4; this could be a noise
        // value on the OPM; all algorithms consume OP4 output at a minimum
        int result = 0;
        if (Ymfm_fm_h.fm_registers_base_noise_enable(ld32(this_ + fm_channel_opl_registers_base_2.m_regs)) != 0 && ld32(this_ + fm_channel_opl_registers_base_2.m_choffs) == 7) {
            result = fm_operator_opl_registers_base_2_compute_noise_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 3)), am_offset);
        } else {
            opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 4, 3) * 2) >> 1;
            result = fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 3)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 3))) + opmod, am_offset);
        }
        result >>= rshift;
        // optionally add OP1, OP2, OP3
        int clipmin = -clipmax - 1;
        if (Ymfm_h.bitfield(algorithm_ops, 7, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 2) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 8, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 4) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 9, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 6) >> rshift), clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_2_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_2.m_choffs), output, result);
        leave(fp + 16);
    }

    public static void fm_channel_opl_registers_base_2_output_rhythm_ch6(int this_, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_2_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        // Bass Drum: this uses operators 12 and 15 (i.e., channel 6)
        // in an almost-normal way, except that if the algorithm is 1,
        // the first operator is ignored instead of added in
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_2_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_2.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_2.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int opout1 = lds16(st16a(this_ + fm_channel_opl_registers_base_2.m_feedback_in, (short) fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0))) + opmod, am_offset)));
        // compute the 14-bit volume/value of operator 2, which is the result
        opmod = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_2_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs)), 0, 1) != 0 ? 0 : opout1 >> 1;
        int result = fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1))) + opmod, am_offset) >> rshift;
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_2_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_2.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_2_output_rhythm_ch7(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_2_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        int noise_state = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_2_noise_state(ld32(this_ + fm_channel_opl_registers_base_2.m_regs)), 0, 1);
        // High Hat: this uses the envelope from operator 13 (channel 7),
        // and a combination of noise and the operator 13/17 phase select
        // to compute the phase
        int phase = phase_select << 9 | 0xd0 >> 2 * (noise_state ^ phase_select);
        int result = fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0)), phase, am_offset) >> rshift;
        // Snare Drum: this uses the envelope from operator 16 (channel 7),
        // and a combination of noise and operator 13 phase to pick a phase
        int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0)));
        phase = 0x100 << Ymfm_h.bitfield(op13phase, 8, 1) ^ noise_state << 8;
        result += fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_2_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_2.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_2_output_rhythm_ch8(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_2_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_2.m_regs), ld32(this_ + fm_channel_opl_registers_base_2.m_choffs));
        // Tom Tom: this is just a single operator processed normally
        int result = fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 0))), am_offset) >> rshift;
        // Top Cymbal: this uses the envelope from operator 17 (channel 8),
        // and the operator 13/17 phase select to compute the phase
        int phase = 0x100 | phase_select << 9;
        result += fm_operator_opl_registers_base_2_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_2_4u_op_index(this_ + fm_channel_opl_registers_base_2.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_2_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_2.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_3_fm_channel(int this_, int owner, int choffs) {
        st32(this_ + fm_channel_opl_registers_base_3.m_choffs, choffs);
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback, 0);
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2, 0);
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback_in, 0);
        fill(this_ + fm_channel_opl_registers_base_3.m_op, 0, array_fm_operator_opl_registers_base_3_4.SIZEOF);
        st32(this_ + fm_channel_opl_registers_base_3.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_regs(owner));
        st32(this_ + fm_channel_opl_registers_base_3.m_owner, owner);
    }

    public static int fm_channel_opl_registers_base_3_fm_channel_new(int this_, int owner, int choffs) {
        fm_channel_opl_registers_base_3_fm_channel(this_, owner, choffs);
        return this_;
    }

    public static void fm_channel_opl_registers_base_3_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_3.m_feedback);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_3.m_feedback + 2);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_3.m_feedback_in);
    }

    public static void fm_channel_opl_registers_base_3_reset(int this_) {
        // reset our data
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback, lds16(st16a(this_ + fm_channel_opl_registers_base_3.m_feedback + 2, 0)));
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback_in, 0);
    }

    public static void fm_channel_opl_registers_base_3_keyonoff(int this_, int states, int type, int chnum) {
        final int fp = enter(272);
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_3_4u_size(this_ + fm_channel_opl_registers_base_3.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_3_keyonoff(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum)), Ymfm_h.bitfield(states, opnum, 1), type);
            }
        }
        if (false && (Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK >>> chnum & 1) != 0) {
            for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_3_4u_size(this_ + fm_channel_opl_registers_base_3.m_op)) < 0; opnum++) {
                if (ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_6_char_char_const(s_52e9a34d, Ymfm_h.bitfield(states, opnum, 1) != 0 ? st8a(fp + 0, '+') : st8a(fp + 4, '-'), st32a(fp + 8, String_std.string_c_str(Ymfm_opl.opl_registers_base_3_log_keyon(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs), Ymfm_fm_h.fm_operator_opl_registers_base_3_opoffs(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum))), fp + 12))));
                }
            }
        }
        leave(fp + 272);
    }

    public static int fm_channel_opl_registers_base_3_prepare(int this_) {
        int active_mask = 0;
        // prepare all operators and determine if they are active
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_3_4u_size(this_ + fm_channel_opl_registers_base_3.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum)) != 0) {
                if (fm_operator_opl_registers_base_3_prepare(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum))) != 0) {
                    active_mask |= 1 << opnum;
                }
            }
        }
        return active_mask != 0 ? 1 : 0;
    }

    public static void fm_channel_opl_registers_base_3_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the feedback through
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback, lds16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2));
        st16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2, lds16(this_ + fm_channel_opl_registers_base_3.m_feedback_in));
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_3_4u_size(this_ + fm_channel_opl_registers_base_3.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_3_clock(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index_2(this_ + fm_channel_opl_registers_base_3.m_op, opnum)), env_counter, lfo_raw_pm);
            }
        }
    }

    public static void fm_channel_opl_registers_base_3_output_2op(int this_, int output, int rshift, int clipmax) {
        // The first 2 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_3_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_3_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_3.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_3.m_feedback_in, (short) fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_3_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs)) == 0) {
            return;
        }
        // Algorithms for two-operator case:
        // 0: O1 -> O2 -> out
        // 1: (O1 + O2) -> out
        int result = 0;
        if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_3_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs)), 0, 1) == 0) {
            // some OPL chips use the previous sample for modulation instead of
            // the current sample
            opmod = (false ? lds16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2) : op1value) >> 1;
            result = fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1))) + opmod, am_offset) >> rshift;
        } else {
            result = (false ? lds16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2) : op1value) >> rshift;
            result += fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1))), am_offset) >> rshift;
            int clipmin = -clipmax - 1;
            result = Ymfm_h.clamp(result, clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_3_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_3.m_choffs), output, result);
    }

    public static void fm_channel_opl_registers_base_3_output_4op(int this_, int output, int rshift, int clipmax) {
        final int fp = enter(16);
        // all 4 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_3_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_3_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_3.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_3.m_feedback_in, (short) fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_3_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs)) == 0) {
            leave(fp + 16);
            return;
        }
        // OPM/OPN offer 8 different connection algorithms for 4 operators,
        // and OPL3 offers 4 more, which we designate here as 8-11.
        // The operators are computed in order, with the inputs pulled from
        // an array of values (opout) that is populated as we go:
        // 0 = 0
        // 1 = O1
        // 2 = O2
        // 3 = O3
        // 4 = (O4)
        // 5 = O1+O2
        // 6 = O1+O3
        // 7 = O2+O3
        // The s_algorithm_ops table describes the inputs and outputs of each
        // algorithm as follows:
        // ---------x use opout[x] as operator 2 input
        // ------xxx- use opout[x] as operator 3 input
        // ---xxx---- use opout[x] as operator 4 input
        // --x------- include opout[1] in final sum
        // -x-------- include opout[2] in final sum
        // x--------- include opout[3] in final sum
        int algorithm_ops = ldu16(output_4op_s_algorithm_ops_2_3 + Ymfm_opl_h.opl_registers_base_3_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs)) * 2);
        // populate the opout table
        final int opout = fp + 0;
        st16(opout, 0);
        st16(opout + 2, (short) op1value);
        // compute the 14-bit volume/value of operator 2
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 0, 1) * 2) >> 1;
        st16(opout + 4, (short) fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1))) + opmod, am_offset));
        st16(opout + 10, (short) (lds16(opout + 2) + lds16(opout + 4)));
        // compute the 14-bit volume/value of operator 3
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 1, 3) * 2) >> 1;
        st16(opout + 6, (short) fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 2)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 2))) + opmod, am_offset));
        st16(opout + 12, (short) (lds16(opout + 2) + lds16(opout + 6)));
        st16(opout + 14, (short) (lds16(opout + 4) + lds16(opout + 6)));
        // compute the 14-bit volume/value of operator 4; this could be a noise
        // value on the OPM; all algorithms consume OP4 output at a minimum
        int result = 0;
        if (Ymfm_fm_h.fm_registers_base_noise_enable(ld32(this_ + fm_channel_opl_registers_base_3.m_regs)) != 0 && ld32(this_ + fm_channel_opl_registers_base_3.m_choffs) == 7) {
            result = fm_operator_opl_registers_base_3_compute_noise_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 3)), am_offset);
        } else {
            opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 4, 3) * 2) >> 1;
            result = fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 3)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 3))) + opmod, am_offset);
        }
        result >>= rshift;
        // optionally add OP1, OP2, OP3
        int clipmin = -clipmax - 1;
        if (Ymfm_h.bitfield(algorithm_ops, 7, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 2) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 8, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 4) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 9, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 6) >> rshift), clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_3_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_3.m_choffs), output, result);
        leave(fp + 16);
    }

    public static void fm_channel_opl_registers_base_3_output_rhythm_ch6(int this_, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_3_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        // Bass Drum: this uses operators 12 and 15 (i.e., channel 6)
        // in an almost-normal way, except that if the algorithm is 1,
        // the first operator is ignored instead of added in
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_3_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_3.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_3.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int opout1 = lds16(st16a(this_ + fm_channel_opl_registers_base_3.m_feedback_in, (short) fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0))) + opmod, am_offset)));
        // compute the 14-bit volume/value of operator 2, which is the result
        opmod = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_3_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs)), 0, 1) != 0 ? 0 : opout1 >> 1;
        int result = fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1))) + opmod, am_offset) >> rshift;
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_3_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_3.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_3_output_rhythm_ch7(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_3_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        int noise_state = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_3_noise_state(ld32(this_ + fm_channel_opl_registers_base_3.m_regs)), 0, 1);
        // High Hat: this uses the envelope from operator 13 (channel 7),
        // and a combination of noise and the operator 13/17 phase select
        // to compute the phase
        int phase = phase_select << 9 | 0xd0 >> 2 * (noise_state ^ phase_select);
        int result = fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0)), phase, am_offset) >> rshift;
        // Snare Drum: this uses the envelope from operator 16 (channel 7),
        // and a combination of noise and operator 13 phase to pick a phase
        int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0)));
        phase = 0x100 << Ymfm_h.bitfield(op13phase, 8, 1) ^ noise_state << 8;
        result += fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_3_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_3.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_3_output_rhythm_ch8(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_3_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_3.m_regs), ld32(this_ + fm_channel_opl_registers_base_3.m_choffs));
        // Tom Tom: this is just a single operator processed normally
        int result = fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 0))), am_offset) >> rshift;
        // Top Cymbal: this uses the envelope from operator 17 (channel 8),
        // and the operator 13/17 phase select to compute the phase
        int phase = 0x100 | phase_select << 9;
        result += fm_operator_opl_registers_base_3_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_3_4u_op_index(this_ + fm_channel_opl_registers_base_3.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_3_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_3.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_4_fm_channel(int this_, int owner, int choffs) {
        st32(this_ + fm_channel_opl_registers_base_4.m_choffs, choffs);
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback, 0);
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2, 0);
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback_in, 0);
        fill(this_ + fm_channel_opl_registers_base_4.m_op, 0, array_fm_operator_opl_registers_base_4_4.SIZEOF);
        st32(this_ + fm_channel_opl_registers_base_4.m_regs, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_regs(owner));
        st32(this_ + fm_channel_opl_registers_base_4.m_owner, owner);
    }

    public static int fm_channel_opl_registers_base_4_fm_channel_new(int this_, int owner, int choffs) {
        fm_channel_opl_registers_base_4_fm_channel(this_, owner, choffs);
        return this_;
    }

    public static void fm_channel_opl_registers_base_4_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_4.m_feedback);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_4.m_feedback + 2);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opl_registers_base_4.m_feedback_in);
    }

    public static void fm_channel_opl_registers_base_4_reset(int this_) {
        // reset our data
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback, lds16(st16a(this_ + fm_channel_opl_registers_base_4.m_feedback + 2, 0)));
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback_in, 0);
    }

    public static void fm_channel_opl_registers_base_4_keyonoff(int this_, int states, int type, int chnum) {
        final int fp = enter(272);
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_4_4u_size(this_ + fm_channel_opl_registers_base_4.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_4_keyonoff(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum)), Ymfm_h.bitfield(states, opnum, 1), type);
            }
        }
        if (false && (Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK >>> chnum & 1) != 0) {
            for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_4_4u_size(this_ + fm_channel_opl_registers_base_4.m_op)) < 0; opnum++) {
                if (ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_6_char_char_const(s_52e9a34d, Ymfm_h.bitfield(states, opnum, 1) != 0 ? st8a(fp + 0, '+') : st8a(fp + 4, '-'), st32a(fp + 8, String_std.string_c_str(Ymfm_opl.opl_registers_base_4_log_keyon(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs), Ymfm_fm_h.fm_operator_opl_registers_base_4_opoffs(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum))), fp + 12))));
                }
            }
        }
        leave(fp + 272);
    }

    public static int fm_channel_opl_registers_base_4_prepare(int this_) {
        int active_mask = 0;
        // prepare all operators and determine if they are active
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_4_4u_size(this_ + fm_channel_opl_registers_base_4.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum)) != 0) {
                if (fm_operator_opl_registers_base_4_prepare(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum))) != 0) {
                    active_mask |= 1 << opnum;
                }
            }
        }
        return active_mask != 0 ? 1 : 0;
    }

    public static void fm_channel_opl_registers_base_4_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the feedback through
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback, lds16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2));
        st16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2, lds16(this_ + fm_channel_opl_registers_base_4.m_feedback_in));
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opl_registers_base_4_4u_size(this_ + fm_channel_opl_registers_base_4.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum)) != 0) {
                fm_operator_opl_registers_base_4_clock(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index_2(this_ + fm_channel_opl_registers_base_4.m_op, opnum)), env_counter, lfo_raw_pm);
            }
        }
    }

    public static void fm_channel_opl_registers_base_4_output_2op(int this_, int output, int rshift, int clipmax) {
        // The first 2 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_4_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_4_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_4.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_4.m_feedback_in, (short) fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_4_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs)) == 0) {
            return;
        }
        // Algorithms for two-operator case:
        // 0: O1 -> O2 -> out
        // 1: (O1 + O2) -> out
        int result = 0;
        if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_4_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs)), 0, 1) == 0) {
            // some OPL chips use the previous sample for modulation instead of
            // the current sample
            opmod = (false ? lds16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2) : op1value) >> 1;
            result = fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1))) + opmod, am_offset) >> rshift;
        } else {
            result = (false ? lds16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2) : op1value) >> rshift;
            result += fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1))), am_offset) >> rshift;
            int clipmin = -clipmax - 1;
            result = Ymfm_h.clamp(result, clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_4_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_4.m_choffs), output, result);
    }

    public static void fm_channel_opl_registers_base_4_output_4op(int this_, int output, int rshift, int clipmax) {
        final int fp = enter(16);
        // all 4 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_4_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_4_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_4.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opl_registers_base_4.m_feedback_in, (short) fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opl_registers_base_4_ch_output_any(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs)) == 0) {
            leave(fp + 16);
            return;
        }
        // OPM/OPN offer 8 different connection algorithms for 4 operators,
        // and OPL3 offers 4 more, which we designate here as 8-11.
        // The operators are computed in order, with the inputs pulled from
        // an array of values (opout) that is populated as we go:
        // 0 = 0
        // 1 = O1
        // 2 = O2
        // 3 = O3
        // 4 = (O4)
        // 5 = O1+O2
        // 6 = O1+O3
        // 7 = O2+O3
        // The s_algorithm_ops table describes the inputs and outputs of each
        // algorithm as follows:
        // ---------x use opout[x] as operator 2 input
        // ------xxx- use opout[x] as operator 3 input
        // ---xxx---- use opout[x] as operator 4 input
        // --x------- include opout[1] in final sum
        // -x-------- include opout[2] in final sum
        // x--------- include opout[3] in final sum
        int algorithm_ops = ldu16(output_4op_s_algorithm_ops_2_3_4 + Ymfm_opl_h.opl_registers_base_4_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs)) * 2);
        // populate the opout table
        final int opout = fp + 0;
        st16(opout, 0);
        st16(opout + 2, (short) op1value);
        // compute the 14-bit volume/value of operator 2
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 0, 1) * 2) >> 1;
        st16(opout + 4, (short) fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1))) + opmod, am_offset));
        st16(opout + 10, (short) (lds16(opout + 2) + lds16(opout + 4)));
        // compute the 14-bit volume/value of operator 3
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 1, 3) * 2) >> 1;
        st16(opout + 6, (short) fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 2)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 2))) + opmod, am_offset));
        st16(opout + 12, (short) (lds16(opout + 2) + lds16(opout + 6)));
        st16(opout + 14, (short) (lds16(opout + 4) + lds16(opout + 6)));
        // compute the 14-bit volume/value of operator 4; this could be a noise
        // value on the OPM; all algorithms consume OP4 output at a minimum
        int result = 0;
        if (Ymfm_fm_h.fm_registers_base_noise_enable(ld32(this_ + fm_channel_opl_registers_base_4.m_regs)) != 0 && ld32(this_ + fm_channel_opl_registers_base_4.m_choffs) == 7) {
            result = fm_operator_opl_registers_base_4_compute_noise_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 3)), am_offset);
        } else {
            opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 4, 3) * 2) >> 1;
            result = fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 3)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 3))) + opmod, am_offset);
        }
        result >>= rshift;
        // optionally add OP1, OP2, OP3
        int clipmin = -clipmax - 1;
        if (Ymfm_h.bitfield(algorithm_ops, 7, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 2) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 8, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 4) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 9, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 6) >> rshift), clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_4_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_4.m_choffs), output, result);
        leave(fp + 16);
    }

    public static void fm_channel_opl_registers_base_4_output_rhythm_ch6(int this_, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_4_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        // Bass Drum: this uses operators 12 and 15 (i.e., channel 6)
        // in an almost-normal way, except that if the algorithm is 1,
        // the first operator is ignored instead of added in
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opl_registers_base_4_ch_feedback(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opl_registers_base_4.m_feedback) + lds16(this_ + fm_channel_opl_registers_base_4.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int opout1 = lds16(st16a(this_ + fm_channel_opl_registers_base_4.m_feedback_in, (short) fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0))) + opmod, am_offset)));
        // compute the 14-bit volume/value of operator 2, which is the result
        opmod = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_4_ch_algorithm(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs)), 0, 1) != 0 ? 0 : opout1 >> 1;
        int result = fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1))) + opmod, am_offset) >> rshift;
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_4_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_4.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_4_output_rhythm_ch7(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_4_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        int noise_state = Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_4_noise_state(ld32(this_ + fm_channel_opl_registers_base_4.m_regs)), 0, 1);
        // High Hat: this uses the envelope from operator 13 (channel 7),
        // and a combination of noise and the operator 13/17 phase select
        // to compute the phase
        int phase = phase_select << 9 | 0xd0 >> 2 * (noise_state ^ phase_select);
        int result = fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0)), phase, am_offset) >> rshift;
        // Snare Drum: this uses the envelope from operator 16 (channel 7),
        // and a combination of noise and operator 13 phase to pick a phase
        int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0)));
        phase = 0x100 << Ymfm_h.bitfield(op13phase, 8, 1) ^ noise_state << 8;
        result += fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_4_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_4.m_choffs), output, result * 2);
    }

    public static void fm_channel_opl_registers_base_4_output_rhythm_ch8(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opl_registers_base_4_lfo_am_offset(ld32(this_ + fm_channel_opl_registers_base_4.m_regs), ld32(this_ + fm_channel_opl_registers_base_4.m_choffs));
        // Tom Tom: this is just a single operator processed normally
        int result = fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0)), Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 0))), am_offset) >> rshift;
        // Top Cymbal: this uses the envelope from operator 17 (channel 8),
        // and the operator 13/17 phase select to compute the phase
        int phase = 0x100 | phase_select << 9;
        result += fm_operator_opl_registers_base_4_compute_volume(ld32(Array_std.array_fm_operator_opl_registers_base_4_4u_op_index(this_ + fm_channel_opl_registers_base_4.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opl_registers_base_4_add_to_output(this_, ld32(this_ + fm_channel_opl_registers_base_4.m_choffs), output, result * 2);
    }

    public static void fm_channel_opll_registers_fm_channel(int this_, int owner, int choffs) {
        st32(this_ + fm_channel_opll_registers.m_choffs, choffs);
        st16(this_ + fm_channel_opll_registers.m_feedback, 0);
        st16(this_ + fm_channel_opll_registers.m_feedback + 2, 0);
        st16(this_ + fm_channel_opll_registers.m_feedback_in, 0);
        fill(this_ + fm_channel_opll_registers.m_op, 0, array_fm_operator_opll_registers_4.SIZEOF);
        st32(this_ + fm_channel_opll_registers.m_regs, Ymfm_fm_h.fm_engine_base_opll_registers_regs(owner));
        st32(this_ + fm_channel_opll_registers.m_owner, owner);
    }

    public static int fm_channel_opll_registers_fm_channel_new(int this_, int owner, int choffs) {
        fm_channel_opll_registers_fm_channel(this_, owner, choffs);
        return this_;
    }

    public static void fm_channel_opll_registers_save_restore(int this_, int state) {
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opll_registers.m_feedback);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opll_registers.m_feedback + 2);
        Ymfm_h.ymfm_saved_state_save_restore_short(state, this_ + fm_channel_opll_registers.m_feedback_in);
    }

    public static void fm_channel_opll_registers_reset(int this_) {
        // reset our data
        st16(this_ + fm_channel_opll_registers.m_feedback, lds16(st16a(this_ + fm_channel_opll_registers.m_feedback + 2, 0)));
        st16(this_ + fm_channel_opll_registers.m_feedback_in, 0);
    }

    public static void fm_channel_opll_registers_keyonoff(int this_, int states, int type, int chnum) {
        final int fp = enter(272);
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opll_registers_4u_size(this_ + fm_channel_opll_registers.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum)) != 0) {
                fm_operator_opll_registers_keyonoff(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum)), Ymfm_h.bitfield(states, opnum, 1), type);
            }
        }
        if (false && (Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK >>> chnum & 1) != 0) {
            for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opll_registers_4u_size(this_ + fm_channel_opll_registers.m_op)) < 0; opnum++) {
                if (ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum)) != 0) {
                    Ymfm_h.debug_log_keyon_char_const_6_char_char_const(s_52e9a34d, Ymfm_h.bitfield(states, opnum, 1) != 0 ? st8a(fp + 0, '+') : st8a(fp + 4, '-'), st32a(fp + 8, String_std.string_c_str(Ymfm_opl.opll_registers_log_keyon(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs), Ymfm_fm_h.fm_operator_opll_registers_opoffs(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum))), fp + 12))));
                }
            }
        }
        leave(fp + 272);
    }

    public static int fm_channel_opll_registers_prepare(int this_) {
        int active_mask = 0;
        // prepare all operators and determine if they are active
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opll_registers_4u_size(this_ + fm_channel_opll_registers.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum)) != 0) {
                if (fm_operator_opll_registers_prepare(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum))) != 0) {
                    active_mask |= 1 << opnum;
                }
            }
        }
        return active_mask != 0 ? 1 : 0;
    }

    public static void fm_channel_opll_registers_clock(int this_, int env_counter, int lfo_raw_pm) {
        // clock the feedback through
        st16(this_ + fm_channel_opll_registers.m_feedback, lds16(this_ + fm_channel_opll_registers.m_feedback + 2));
        st16(this_ + fm_channel_opll_registers.m_feedback + 2, lds16(this_ + fm_channel_opll_registers.m_feedback_in));
        for (int opnum = 0; Integer.compareUnsigned(opnum, Array_std.array_fm_operator_opll_registers_4u_size(this_ + fm_channel_opll_registers.m_op)) < 0; opnum++) {
            if (ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum)) != 0) {
                fm_operator_opll_registers_clock(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index_2(this_ + fm_channel_opll_registers.m_op, opnum)), env_counter, lfo_raw_pm);
            }
        }
    }

    public static void fm_channel_opll_registers_output_2op(int this_, int output, int rshift, int clipmax) {
        // The first 2 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opll_registers_lfo_am_offset(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opll_registers_ch_feedback(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opll_registers.m_feedback) + lds16(this_ + fm_channel_opll_registers.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opll_registers.m_feedback_in, (short) fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opll_registers_ch_output_any(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs)) == 0) {
            return;
        }
        // Algorithms for two-operator case:
        // 0: O1 -> O2 -> out
        // 1: (O1 + O2) -> out
        int result = 0;
        if (Ymfm_h.bitfield(Ymfm_opl_h.opll_registers_ch_algorithm(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs)), 0, 1) == 0) {
            // some OPL chips use the previous sample for modulation instead of
            // the current sample
            opmod = (true ? lds16(this_ + fm_channel_opll_registers.m_feedback + 2) : op1value) >> 1;
            result = fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1))) + opmod, am_offset) >> rshift;
        } else {
            result = (true ? lds16(this_ + fm_channel_opll_registers.m_feedback + 2) : op1value) >> rshift;
            result += fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1))), am_offset) >> rshift;
            int clipmin = -clipmax - 1;
            result = Ymfm_h.clamp(result, clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opll_registers_add_to_output(this_, ld32(this_ + fm_channel_opll_registers.m_choffs), output, result);
    }

    public static void fm_channel_opll_registers_output_4op(int this_, int output, int rshift, int clipmax) {
        final int fp = enter(16);
        // all 4 operators should be populated
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opll_registers_lfo_am_offset(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opll_registers_ch_feedback(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opll_registers.m_feedback) + lds16(this_ + fm_channel_opll_registers.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int op1value = lds16(st16a(this_ + fm_channel_opll_registers.m_feedback_in, (short) fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0))) + opmod, am_offset)));
        // now that the feedback has been computed, skip the rest if all volumes
        // are clear; no need to do all this work for nothing
        if (Ymfm_opl_h.opll_registers_ch_output_any(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs)) == 0) {
            leave(fp + 16);
            return;
        }
        // OPM/OPN offer 8 different connection algorithms for 4 operators,
        // and OPL3 offers 4 more, which we designate here as 8-11.
        // The operators are computed in order, with the inputs pulled from
        // an array of values (opout) that is populated as we go:
        // 0 = 0
        // 1 = O1
        // 2 = O2
        // 3 = O3
        // 4 = (O4)
        // 5 = O1+O2
        // 6 = O1+O3
        // 7 = O2+O3
        // The s_algorithm_ops table describes the inputs and outputs of each
        // algorithm as follows:
        // ---------x use opout[x] as operator 2 input
        // ------xxx- use opout[x] as operator 3 input
        // ---xxx---- use opout[x] as operator 4 input
        // --x------- include opout[1] in final sum
        // -x-------- include opout[2] in final sum
        // x--------- include opout[3] in final sum
        int algorithm_ops = ldu16(output_4op_s_algorithm_ops_2_3_4_5 + Ymfm_opl_h.opll_registers_ch_algorithm(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs)) * 2);
        // populate the opout table
        final int opout = fp + 0;
        st16(opout, 0);
        st16(opout + 2, (short) op1value);
        // compute the 14-bit volume/value of operator 2
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 0, 1) * 2) >> 1;
        st16(opout + 4, (short) fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1))) + opmod, am_offset));
        st16(opout + 10, (short) (lds16(opout + 2) + lds16(opout + 4)));
        // compute the 14-bit volume/value of operator 3
        opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 1, 3) * 2) >> 1;
        st16(opout + 6, (short) fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 2)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 2))) + opmod, am_offset));
        st16(opout + 12, (short) (lds16(opout + 2) + lds16(opout + 6)));
        st16(opout + 14, (short) (lds16(opout + 4) + lds16(opout + 6)));
        // compute the 14-bit volume/value of operator 4; this could be a noise
        // value on the OPM; all algorithms consume OP4 output at a minimum
        int result = 0;
        if (Ymfm_fm_h.fm_registers_base_noise_enable(ld32(this_ + fm_channel_opll_registers.m_regs)) != 0 && ld32(this_ + fm_channel_opll_registers.m_choffs) == 7) {
            result = fm_operator_opll_registers_compute_noise_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 3)), am_offset);
        } else {
            opmod = lds16(opout + Ymfm_h.bitfield(algorithm_ops, 4, 3) * 2) >> 1;
            result = fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 3)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 3))) + opmod, am_offset);
        }
        result >>= rshift;
        // optionally add OP1, OP2, OP3
        int clipmin = -clipmax - 1;
        if (Ymfm_h.bitfield(algorithm_ops, 7, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 2) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 8, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 4) >> rshift), clipmin, clipmax);
        }
        if (Ymfm_h.bitfield(algorithm_ops, 9, 1) != 0) {
            result = Ymfm_h.clamp(result + (lds16(opout + 6) >> rshift), clipmin, clipmax);
        }
        // add to the output
        Ymfm_fm_h.fm_channel_opll_registers_add_to_output(this_, ld32(this_ + fm_channel_opll_registers.m_choffs), output, result);
        leave(fp + 16);
    }

    public static void fm_channel_opll_registers_output_rhythm_ch6(int this_, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opll_registers_lfo_am_offset(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        // Bass Drum: this uses operators 12 and 15 (i.e., channel 6)
        // in an almost-normal way, except that if the algorithm is 1,
        // the first operator is ignored instead of added in
        // operator 1 has optional self-feedback
        int opmod = 0;
        int feedback = Ymfm_opl_h.opll_registers_ch_feedback(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        if (feedback != 0) {
            opmod = lds16(this_ + fm_channel_opll_registers.m_feedback) + lds16(this_ + fm_channel_opll_registers.m_feedback + 2) >> 10 - feedback;
        }
        // compute the 14-bit volume/value of operator 1 and update the feedback
        int opout1 = lds16(st16a(this_ + fm_channel_opll_registers.m_feedback_in, (short) fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0))) + opmod, am_offset)));
        // compute the 14-bit volume/value of operator 2, which is the result
        opmod = Ymfm_h.bitfield(Ymfm_opl_h.opll_registers_ch_algorithm(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs)), 0, 1) != 0 ? 0 : opout1 >> 1;
        int result = fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1))) + opmod, am_offset) >> rshift;
        // add to the output
        Ymfm_fm_h.fm_channel_opll_registers_add_to_output(this_, ld32(this_ + fm_channel_opll_registers.m_choffs), output, result * 2);
    }

    public static void fm_channel_opll_registers_output_rhythm_ch7(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opll_registers_lfo_am_offset(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        int noise_state = Ymfm_h.bitfield(Ymfm_opl_h.opll_registers_noise_state(ld32(this_ + fm_channel_opll_registers.m_regs)), 0, 1);
        // High Hat: this uses the envelope from operator 13 (channel 7),
        // and a combination of noise and the operator 13/17 phase select
        // to compute the phase
        int phase = phase_select << 9 | 0xd0 >> 2 * (noise_state ^ phase_select);
        int result = fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0)), phase, am_offset) >> rshift;
        // Snare Drum: this uses the envelope from operator 16 (channel 7),
        // and a combination of noise and operator 13 phase to pick a phase
        int op13phase = Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0)));
        phase = 0x100 << Ymfm_h.bitfield(op13phase, 8, 1) ^ noise_state << 8;
        result += fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opll_registers_add_to_output(this_, ld32(this_ + fm_channel_opll_registers.m_choffs), output, result * 2);
    }

    public static void fm_channel_opll_registers_output_rhythm_ch8(int this_, int phase_select, int output, int rshift, int clipmax) {
        // AM amount is the same across all operators; compute it once
        int am_offset = Ymfm_opl_h.opll_registers_lfo_am_offset(ld32(this_ + fm_channel_opll_registers.m_regs), ld32(this_ + fm_channel_opll_registers.m_choffs));
        // Tom Tom: this is just a single operator processed normally
        int result = fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0)), Ymfm_fm_h.fm_operator_opll_registers_phase(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 0))), am_offset) >> rshift;
        // Top Cymbal: this uses the envelope from operator 17 (channel 8),
        // and the operator 13/17 phase select to compute the phase
        int phase = 0x100 | phase_select << 9;
        result += fm_operator_opll_registers_compute_volume(ld32(Array_std.array_fm_operator_opll_registers_4u_op_index(this_ + fm_channel_opll_registers.m_op, 1)), phase, am_offset) >> rshift;
        result = Ymfm_h.clamp(result, -clipmax - 1, clipmax);
        // add to the output
        Ymfm_fm_h.fm_channel_opll_registers_add_to_output(this_, ld32(this_ + fm_channel_opll_registers.m_choffs), output, result * 2);
    }

    public static void fm_engine_base_opl_registers_base_1_fm_engine_base(int this_, int intf) {
        final int fp = enter(16);
        Ymfm_h.ymfm_engine_callbacks_ymfm_engine_callbacks(this_);
        st32(this_, Ymfm_opl.vt_fm_engine_base_opl_registers_base_1);
        st32(this_ + fm_engine_base_opl_registers_base_1.m_intf, intf);
        st32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter, 0);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_status, 0);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_clock_prescale, Ymfm_opl_h.opl_registers_base_1_DEFAULT_PRESCALE & 0xff);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_irq_mask, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_TIMERA) | ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_TIMERB));
        st8(this_ + fm_engine_base_opl_registers_base_1.m_irq_state, 0);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_timer_running, 0);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_timer_running + 1, 0);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_total_clocks, 0);
        st32(this_ + fm_engine_base_opl_registers_base_1.m_active_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_1.m_prepare_count, 0);
        Ymfm_opl.opl_registers_base_1_opl_registers_base(this_ + fm_engine_base_opl_registers_base_1.m_regs);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_1_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_1.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF);
        // inform the interface of their engine
        st32(ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf) + ymfm_interface.m_engine, this_);
        // create the channels
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
            Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_assign(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF, Memory_std.make_unique_fm_channel_opl_registers_base_1_fm_engine_base_opl_registers_base_1_unsigned_int(this_, st32a(fp + 0, Ymfm_opl_h.opl_registers_base_1_channel_offset(chnum)), fp + 4));
        }
        // create the operators
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_OPERATORS) < 0; opnum++) {
            Memory_std.unique_ptr_fm_operator_opl_registers_base_1_op_assign(this_ + fm_engine_base_opl_registers_base_1.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF, Memory_std.unique_ptr_fm_operator_opl_registers_base_1_make_unique_fm_operator_opl_registers_base_1_fm_engine_base_opl_registers_base_1_unsigned_int(this_, st32a(fp + 8, Ymfm_opl_h.opl_registers_base_1_operator_offset(opnum)), fp + 12));
        }
        // do the initial operator assignment
        fm_engine_base_opl_registers_base_1_assign_operators(this_);
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_1_fm_engine_base_new(int this_, int intf) {
        fm_engine_base_opl_registers_base_1_fm_engine_base(this_, intf);
        return this_;
    }

    public static void fm_engine_base_opl_registers_base_1_save_restore(int this_, int state) {
        // save our data
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_engine_base_opl_registers_base_1.m_env_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_status);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_clock_prescale);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_irq_mask);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_irq_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_timer_running);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_timer_running + 1);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_1.m_total_clocks);
        // save the register/family data
        Ymfm_opl.opl_registers_base_1_save_restore(this_ + fm_engine_base_opl_registers_base_1.m_regs, state);
        // save channel data
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
            fm_channel_opl_registers_base_1_save_restore(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), state);
        }
        // save operator data
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_OPERATORS) < 0; opnum++) {
            fm_operator_opl_registers_base_1_save_restore(Memory_std.unique_ptr_fm_operator_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF), state);
        }
        // invalidate any caches
        Ymfm_fm_h.fm_engine_base_opl_registers_base_1_invalidate_caches(this_);
    }

    public static void fm_engine_base_opl_registers_base_1_reset(int this_) {
        // reset all status bits
        Ymfm_fm_h.fm_engine_base_opl_registers_base_1_set_reset_status(this_, 0, 0xff);
        // register type-specific initialization
        Ymfm_opl.opl_registers_base_1_reset(this_ + fm_engine_base_opl_registers_base_1.m_regs);
        // explicitly write to the mode register since it has side-effects
        // QUESTION: old cores initialize this to 0x30 -- who is right?
        fm_engine_base_opl_registers_base_1_write(this_, Ymfm_opl_h.opl_registers_base_1_REG_MODE & 0xffff, 0);
        // reset the channels
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_1.m_channel;
            int __begin0 = __range2;
            int __end0 = __range2 + 9 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_channel_opl_registers_base_1.SIZEOF) {
                int chan = __begin0;
                fm_channel_opl_registers_base_1_reset(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(chan));
            }
        }
        // reset the operators
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_1.m_operator;
            int __begin0 = __range2;
            int __end0 = __range2 + 18 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_operator_opl_registers_base_1.SIZEOF) {
                int op = __begin0;
                fm_operator_opl_registers_base_1_reset(Memory_std.unique_ptr_fm_operator_opl_registers_base_1_op_arrow(op));
            }
        }
    }

    public static int fm_engine_base_opl_registers_base_1_clock(int this_, int chanmask) {
        // update the clock counter
        st8(this_ + fm_engine_base_opl_registers_base_1.m_total_clocks, ldu8(this_ + fm_engine_base_opl_registers_base_1.m_total_clocks) + 1 & 0xff);
        // if something was modified, prepare
        // also prepare every 4k samples to catch ending notes
        if (ld32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels) != 0 || Integer.compareUnsigned(first(ld32(this_ + fm_engine_base_opl_registers_base_1.m_prepare_count), st32(this_ + fm_engine_base_opl_registers_base_1.m_prepare_count, ld32(this_ + fm_engine_base_opl_registers_base_1.m_prepare_count) + 1)), 4096) >= 0) {
            // reassign operators to channels if dynamic
            if (false) {
                fm_engine_base_opl_registers_base_1_assign_operators(this_);
            }
            // call each channel to prepare
            st32(this_ + fm_engine_base_opl_registers_base_1.m_active_channels, 0);
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (fm_channel_opl_registers_base_1_prepare(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF)) != 0) {
                        st32(this_ + fm_engine_base_opl_registers_base_1.m_active_channels, ld32(this_ + fm_engine_base_opl_registers_base_1.m_active_channels) | 1 << chnum);
                    }
                }
            }
            // reset the modified channels and prepare count
            st32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels, ld32(st32a(this_ + fm_engine_base_opl_registers_base_1.m_prepare_count, 0)));
        }
        // if the envelope clock divider is 1, just increment by 4;
        // otherwise, increment by 1 and manually wrap when we reach the divide count
        if (Ymfm_opl_h.opl_registers_base_1_EG_CLOCK_DIVIDER == 1) {
            st32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter) + 4);
        } else st32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter) + 1);
        if (Ymfm_h.bitfield(ld32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter), 0, 2) == Ymfm_opl_h.opl_registers_base_1_EG_CLOCK_DIVIDER) {
            st32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter) + (4 - Ymfm_opl_h.opl_registers_base_1_EG_CLOCK_DIVIDER));
        }
        // clock the noise generator
        int lfo_raw_pm = Ymfm_opl.opl_registers_base_1_clock_noise_and_lfo(this_ + fm_engine_base_opl_registers_base_1.m_regs);
        // now update the state of all the channels and operators
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                fm_channel_opl_registers_base_1_clock(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), ld32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter), lfo_raw_pm);
            }
        }
        // return the envelope counter as it is used to clock ADPCM-A
        return ld32(this_ + fm_engine_base_opl_registers_base_1.m_env_counter);
    }

    public static void fm_engine_base_opl_registers_base_1_output(int this_, int output, int rshift, int clipmax, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK;
        // mask out inactive channels
        if (!false) {
            chanmask &= ld32(this_ + fm_engine_base_opl_registers_base_1.m_active_channels);
        }
        // handle the rhythm case, where some of the operators are dedicated
        // to percussion (this is an OPL-specific feature)
        if (Ymfm_opl_h.opl_registers_base_1_rhythm_enable(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
            // we don't support the OPM noise channel here; ensure it is off
            // precompute the operator 13+17 phase selection value
            int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF));
            int op17phase = Ymfm_fm_h.fm_operator_opl_registers_base_1_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF));
            int phase_select = Ymfm_h.bitfield(op13phase, 2, 1) ^ Ymfm_h.bitfield(op13phase, 7, 1) | Ymfm_h.bitfield(op13phase, 3, 1) | Ymfm_h.bitfield(op17phase, 5, 1) ^ Ymfm_h.bitfield(op17phase, 3, 1);
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (chnum == 6) {
                        fm_channel_opl_registers_base_1_output_rhythm_ch6(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), output, rshift, clipmax);
                    } else if (chnum == 7) {
                        fm_channel_opl_registers_base_1_output_rhythm_ch7(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (chnum == 8) {
                        fm_channel_opl_registers_base_1_output_rhythm_ch8(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (Ymfm_fm_h.fm_channel_opl_registers_base_1_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_1_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_1_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        } else {
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (Ymfm_fm_h.fm_channel_opl_registers_base_1_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_1_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_1_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        }
    }

    public static void fm_engine_base_opl_registers_base_1_write(int this_, int regnum, int data) {
        final int fp = enter(16);
        final int regnum_p = fp + 0;
        st16(regnum_p, regnum);
        final int data_p = fp + 4;
        st8(data_p, data);
        int t1_ = 0;
        Ymfm_h.debug_log_fm_write_char_const_13_unsigned_short_unsigned_char(s_174dd752, regnum_p, data_p);
        // special case: writes to the mode register can impact IRQs;
        // schedule these writes to ensure ordering with timers
        if (ldu16(regnum_p) == Ymfm_opl_h.opl_registers_base_1_REG_MODE) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf)) + 4)).call(t1_, ldu8(data_p));
            leave(fp + 16);
            return;
        }
        // for now just mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
        // most writes are passive, consumed only when needed
        final int keyon_channel_p = fp + 8;
        final int keyon_opmask_p = fp + 12;
        if (Ymfm_opl.opl_registers_base_1_write(this_ + fm_engine_base_opl_registers_base_1.m_regs, ldu16(regnum_p), ldu8(data_p), keyon_channel_p, keyon_opmask_p) != 0) {
            // handle writes to the keyon register(s)
            if (Integer.compareUnsigned(ld32(keyon_channel_p), Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0) {
                // normal channel on/off
                fm_channel_opl_registers_base_1_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + ld32(keyon_channel_p) * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), ld32(keyon_opmask_p), Ymfm_fm_h.KEYON_NORMAL, ld32(keyon_channel_p));
            } else if (Integer.compareUnsigned(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS, 9) >= 0 && ld32(keyon_channel_p) == Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL) {
                // special case for the OPL rhythm channels
                fm_channel_opl_registers_base_1_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 4, 1) != 0 ? 3 : 0, Ymfm_fm_h.KEYON_RHYTHM, 6);
                fm_channel_opl_registers_base_1_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 0, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 3, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 7);
                fm_channel_opl_registers_base_1_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 2, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 1, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 8);
            }
        }
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_1_status(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_1.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_BUSY & ~Ymfm_opl_h.opl_registers_base_1_status_mask(this_ + fm_engine_base_opl_registers_base_1.m_regs);
    }

    public static void fm_engine_base_opl_registers_base_1_engine_timer_expired(int this_, int tnum) {
        // update status
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_1_enable_timer_a(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_1_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_TIMERA), 0);
        } else if (tnum == 1 && Ymfm_opl_h.opl_registers_base_1_enable_timer_b(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_1_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_TIMERB), 0);
        }
        // if timer A fired in CSM mode, trigger CSM on all relevant channels
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_1_csm(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_1_CSM_TRIGGER_MASK, chnum, 1) != 0) {
                    fm_channel_opl_registers_base_1_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), 0xf, Ymfm_fm_h.KEYON_CSM, chnum);
                    st32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels, ld32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels) | 1 << chnum);
                }
            }
        }
        // reset
        st8(this_ + fm_engine_base_opl_registers_base_1.m_timer_running + tnum, 0);
        fm_engine_base_opl_registers_base_1_update_timer(this_, tnum, 1, 0);
    }

    public static void fm_engine_base_opl_registers_base_1_engine_check_interrupts(int this_) {
        int t1_ = 0;
        // update the state
        int old_state = ldu8(this_ + fm_engine_base_opl_registers_base_1.m_irq_state);
        st8(this_ + fm_engine_base_opl_registers_base_1.m_irq_state, (ldu8(this_ + fm_engine_base_opl_registers_base_1.m_status) & ldu8(this_ + fm_engine_base_opl_registers_base_1.m_irq_mask) & ~Ymfm_opl_h.opl_registers_base_1_status_mask(this_ + fm_engine_base_opl_registers_base_1.m_regs)) != 0 ? 1 : 0);
        // set the IRQ status bit
        if (ldu8(this_ + fm_engine_base_opl_registers_base_1.m_irq_state) != 0) {
            st8(this_ + fm_engine_base_opl_registers_base_1.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_1.m_status) | Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_IRQ);
        } else {
            st8(this_ + fm_engine_base_opl_registers_base_1.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_1.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_1_STATUS_IRQ);
        }
        // if changed, signal the new state
        if (old_state != ldu8(this_ + fm_engine_base_opl_registers_base_1.m_irq_state)) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf)) + 24)).call(t1_, ldu8(this_ + fm_engine_base_opl_registers_base_1.m_irq_state) != 0 ? 1 : 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_1_engine_mode_write(int this_, int data) {
        final int fp = enter(16);
        // mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_1.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_ALL_CHANNELS);
        // actually write the mode register now
        final int dummy1_p = fp + 0;
        final int dummy2_p = fp + 4;
        Ymfm_opl.opl_registers_base_1_write(this_ + fm_engine_base_opl_registers_base_1.m_regs, Ymfm_opl_h.opl_registers_base_1_REG_MODE & 0xffff, data, dummy1_p, dummy2_p);
        // reset IRQ status -- when written, all other bits are ignored
        // QUESTION: should this maybe just reset the IRQ bit and not all the bits?
        // That is, check_interrupts would only set, this would only clear?
        if (Ymfm_opl_h.opl_registers_base_1_irq_reset(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_1_set_reset_status(this_, 0, 0x78);
        } else {
            // reset timer status
            int reset_mask = 0;
            if (Ymfm_opl_h.opl_registers_base_1_reset_timer_b(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_1_STATUS_TIMERB);
            }
            if (Ymfm_opl_h.opl_registers_base_1_reset_timer_a(this_ + fm_engine_base_opl_registers_base_1.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_1_STATUS_TIMERA);
            }
            Ymfm_fm_h.fm_engine_base_opl_registers_base_1_set_reset_status(this_, 0, reset_mask);
            // load timers; note that timer B gets a small negative adjustment because
            // the *16 multiplier is free-running, so the first tick of the clock
            // is a bit shorter
            fm_engine_base_opl_registers_base_1_update_timer(this_, 1, Ymfm_opl_h.opl_registers_base_1_load_timer_b(this_ + fm_engine_base_opl_registers_base_1.m_regs), -(ldu8(this_ + fm_engine_base_opl_registers_base_1.m_total_clocks) & 15));
            fm_engine_base_opl_registers_base_1_update_timer(this_, 0, Ymfm_opl_h.opl_registers_base_1_load_timer_a(this_ + fm_engine_base_opl_registers_base_1.m_regs), 0);
        }
        leave(fp + 16);
    }

    public static void fm_engine_base_opl_registers_base_1_assign_operators(int this_) {
        final int fp = enter(48);
        final int map = fp + 0;
        Ymfm_opl_h.opl_registers_base_1_operator_mapping_operator_mapping(map);
        Ymfm_opl.opl_registers_base_1_operator_map(this_ + fm_engine_base_opl_registers_base_1.m_regs, map);
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_1_CHANNELS) < 0; chnum++) {
            for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
                int opnum = Ymfm_h.bitfield(ld32(map + opl_registers_base_1_operator_mapping.chan + chnum * 4), 8 * index, 8);
                Ymfm_fm_h.fm_channel_opl_registers_base_1_assign(Memory_std.unique_ptr_fm_channel_opl_registers_base_1_op_arrow(this_ + fm_engine_base_opl_registers_base_1.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_1.SIZEOF), index, opnum == 0xff ? 0 : Memory_std.unique_ptr_fm_operator_opl_registers_base_1_get(this_ + fm_engine_base_opl_registers_base_1.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_1.SIZEOF));
            }
        }
        leave(fp + 48);
    }

    public static void fm_engine_base_opl_registers_base_1_update_timer(int this_, int tnum, int enable, int delta_clocks) {
        int t1_ = 0;
        int t2_ = 0;
        // if the timer is live, but not currently enabled, set the timer
        if (enable != 0 && ldu8(this_ + fm_engine_base_opl_registers_base_1.m_timer_running + tnum) == 0) {
            // period comes from the registers, and is different for each
            int period = tnum == 0 ? 1024 - Ymfm_opl_h.opl_registers_base_1_timer_a_value(this_ + fm_engine_base_opl_registers_base_1.m_regs) : 16 * (256 - Ymfm_opl_h.opl_registers_base_1_timer_b_value(this_ + fm_engine_base_opl_registers_base_1.m_regs));
            // caller can also specify a delta to account for other effects
            period += delta_clocks;
            // reset it
            Fn.V_III(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf)) + 12)).call(t1_, tnum, period * Ymfm_fm_h.fm_engine_base_opl_registers_base_1_OPERATORS * ldu8(this_ + fm_engine_base_opl_registers_base_1.m_clock_prescale));
            st8(this_ + fm_engine_base_opl_registers_base_1.m_timer_running + tnum, 1);
        } else if (enable == 0) {
            Fn.V_III(ld32(ld32(t2_ = ld32(this_ + fm_engine_base_opl_registers_base_1.m_intf)) + 12)).call(t2_, tnum, -1);
            st8(this_ + fm_engine_base_opl_registers_base_1.m_timer_running + tnum, 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_2_fm_engine_base(int this_, int intf) {
        final int fp = enter(16);
        Ymfm_h.ymfm_engine_callbacks_ymfm_engine_callbacks(this_);
        st32(this_, Ymfm_opl.vt_fm_engine_base_opl_registers_base_2);
        st32(this_ + fm_engine_base_opl_registers_base_2.m_intf, intf);
        st32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter, 0);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_status, 0);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_clock_prescale, Ymfm_opl_h.opl_registers_base_2_DEFAULT_PRESCALE & 0xff);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_irq_mask, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_TIMERA) | ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_TIMERB));
        st8(this_ + fm_engine_base_opl_registers_base_2.m_irq_state, 0);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_timer_running, 0);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_timer_running + 1, 0);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_total_clocks, 0);
        st32(this_ + fm_engine_base_opl_registers_base_2.m_active_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_2.m_prepare_count, 0);
        Ymfm_opl.opl_registers_base_2_opl_registers_base(this_ + fm_engine_base_opl_registers_base_2.m_regs);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_2_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_2.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF);
        // inform the interface of their engine
        st32(ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf) + ymfm_interface.m_engine, this_);
        // create the channels
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
            Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_assign(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF, Memory_std.make_unique_fm_channel_opl_registers_base_2_fm_engine_base_opl_registers_base_2_unsigned_int(this_, st32a(fp + 0, Ymfm_opl_h.opl_registers_base_2_channel_offset(chnum)), fp + 4));
        }
        // create the operators
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_OPERATORS) < 0; opnum++) {
            Memory_std.unique_ptr_fm_operator_opl_registers_base_2_op_assign(this_ + fm_engine_base_opl_registers_base_2.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF, Memory_std.unique_ptr_fm_operator_opl_registers_base_2_make_unique_fm_operator_opl_registers_base_2_fm_engine_base_opl_registers_base_2_unsigned_int(this_, st32a(fp + 8, Ymfm_opl_h.opl_registers_base_2_operator_offset(opnum)), fp + 12));
        }
        // do the initial operator assignment
        fm_engine_base_opl_registers_base_2_assign_operators(this_);
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_2_fm_engine_base_new(int this_, int intf) {
        fm_engine_base_opl_registers_base_2_fm_engine_base(this_, intf);
        return this_;
    }

    public static void fm_engine_base_opl_registers_base_2_save_restore(int this_, int state) {
        // save our data
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_engine_base_opl_registers_base_2.m_env_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_status);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_clock_prescale);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_irq_mask);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_irq_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_timer_running);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_timer_running + 1);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_2.m_total_clocks);
        // save the register/family data
        Ymfm_opl.opl_registers_base_2_save_restore(this_ + fm_engine_base_opl_registers_base_2.m_regs, state);
        // save channel data
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
            fm_channel_opl_registers_base_2_save_restore(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), state);
        }
        // save operator data
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_OPERATORS) < 0; opnum++) {
            fm_operator_opl_registers_base_2_save_restore(Memory_std.unique_ptr_fm_operator_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF), state);
        }
        // invalidate any caches
        Ymfm_fm_h.fm_engine_base_opl_registers_base_2_invalidate_caches(this_);
    }

    public static void fm_engine_base_opl_registers_base_2_reset(int this_) {
        // reset all status bits
        Ymfm_fm_h.fm_engine_base_opl_registers_base_2_set_reset_status(this_, 0, 0xff);
        // register type-specific initialization
        Ymfm_opl.opl_registers_base_2_reset(this_ + fm_engine_base_opl_registers_base_2.m_regs);
        // explicitly write to the mode register since it has side-effects
        // QUESTION: old cores initialize this to 0x30 -- who is right?
        fm_engine_base_opl_registers_base_2_write(this_, Ymfm_opl_h.opl_registers_base_2_REG_MODE & 0xffff, 0);
        // reset the channels
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_2.m_channel;
            int __begin0 = __range2;
            int __end0 = __range2 + 9 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_channel_opl_registers_base_2.SIZEOF) {
                int chan = __begin0;
                fm_channel_opl_registers_base_2_reset(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(chan));
            }
        }
        // reset the operators
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_2.m_operator;
            int __begin0 = __range2;
            int __end0 = __range2 + 18 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_operator_opl_registers_base_2.SIZEOF) {
                int op = __begin0;
                fm_operator_opl_registers_base_2_reset(Memory_std.unique_ptr_fm_operator_opl_registers_base_2_op_arrow(op));
            }
        }
    }

    public static int fm_engine_base_opl_registers_base_2_clock(int this_, int chanmask) {
        // update the clock counter
        st8(this_ + fm_engine_base_opl_registers_base_2.m_total_clocks, ldu8(this_ + fm_engine_base_opl_registers_base_2.m_total_clocks) + 1 & 0xff);
        // if something was modified, prepare
        // also prepare every 4k samples to catch ending notes
        if (ld32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels) != 0 || Integer.compareUnsigned(first(ld32(this_ + fm_engine_base_opl_registers_base_2.m_prepare_count), st32(this_ + fm_engine_base_opl_registers_base_2.m_prepare_count, ld32(this_ + fm_engine_base_opl_registers_base_2.m_prepare_count) + 1)), 4096) >= 0) {
            // reassign operators to channels if dynamic
            if (false) {
                fm_engine_base_opl_registers_base_2_assign_operators(this_);
            }
            // call each channel to prepare
            st32(this_ + fm_engine_base_opl_registers_base_2.m_active_channels, 0);
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (fm_channel_opl_registers_base_2_prepare(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF)) != 0) {
                        st32(this_ + fm_engine_base_opl_registers_base_2.m_active_channels, ld32(this_ + fm_engine_base_opl_registers_base_2.m_active_channels) | 1 << chnum);
                    }
                }
            }
            // reset the modified channels and prepare count
            st32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels, ld32(st32a(this_ + fm_engine_base_opl_registers_base_2.m_prepare_count, 0)));
        }
        // if the envelope clock divider is 1, just increment by 4;
        // otherwise, increment by 1 and manually wrap when we reach the divide count
        if (Ymfm_opl_h.opl_registers_base_2_EG_CLOCK_DIVIDER == 1) {
            st32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter) + 4);
        } else st32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter) + 1);
        if (Ymfm_h.bitfield(ld32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter), 0, 2) == Ymfm_opl_h.opl_registers_base_2_EG_CLOCK_DIVIDER) {
            st32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter) + (4 - Ymfm_opl_h.opl_registers_base_2_EG_CLOCK_DIVIDER));
        }
        // clock the noise generator
        int lfo_raw_pm = Ymfm_opl.opl_registers_base_2_clock_noise_and_lfo(this_ + fm_engine_base_opl_registers_base_2.m_regs);
        // now update the state of all the channels and operators
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                fm_channel_opl_registers_base_2_clock(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), ld32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter), lfo_raw_pm);
            }
        }
        // return the envelope counter as it is used to clock ADPCM-A
        return ld32(this_ + fm_engine_base_opl_registers_base_2.m_env_counter);
    }

    public static void fm_engine_base_opl_registers_base_2_output(int this_, int output, int rshift, int clipmax, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK;
        // mask out inactive channels
        if (!false) {
            chanmask &= ld32(this_ + fm_engine_base_opl_registers_base_2.m_active_channels);
        }
        // handle the rhythm case, where some of the operators are dedicated
        // to percussion (this is an OPL-specific feature)
        if (Ymfm_opl_h.opl_registers_base_2_rhythm_enable(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
            // we don't support the OPM noise channel here; ensure it is off
            // precompute the operator 13+17 phase selection value
            int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF));
            int op17phase = Ymfm_fm_h.fm_operator_opl_registers_base_2_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF));
            int phase_select = Ymfm_h.bitfield(op13phase, 2, 1) ^ Ymfm_h.bitfield(op13phase, 7, 1) | Ymfm_h.bitfield(op13phase, 3, 1) | Ymfm_h.bitfield(op17phase, 5, 1) ^ Ymfm_h.bitfield(op17phase, 3, 1);
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (chnum == 6) {
                        fm_channel_opl_registers_base_2_output_rhythm_ch6(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), output, rshift, clipmax);
                    } else if (chnum == 7) {
                        fm_channel_opl_registers_base_2_output_rhythm_ch7(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (chnum == 8) {
                        fm_channel_opl_registers_base_2_output_rhythm_ch8(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (Ymfm_fm_h.fm_channel_opl_registers_base_2_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_2_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_2_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        } else {
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (Ymfm_fm_h.fm_channel_opl_registers_base_2_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_2_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_2_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        }
    }

    public static void fm_engine_base_opl_registers_base_2_write(int this_, int regnum, int data) {
        final int fp = enter(16);
        final int regnum_p = fp + 0;
        st16(regnum_p, regnum);
        final int data_p = fp + 4;
        st8(data_p, data);
        int t1_ = 0;
        Ymfm_h.debug_log_fm_write_char_const_13_unsigned_short_unsigned_char(s_174dd752, regnum_p, data_p);
        // special case: writes to the mode register can impact IRQs;
        // schedule these writes to ensure ordering with timers
        if (ldu16(regnum_p) == Ymfm_opl_h.opl_registers_base_2_REG_MODE) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf)) + 4)).call(t1_, ldu8(data_p));
            leave(fp + 16);
            return;
        }
        // for now just mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_ALL_CHANNELS);
        // most writes are passive, consumed only when needed
        final int keyon_channel_p = fp + 8;
        final int keyon_opmask_p = fp + 12;
        if (Ymfm_opl.opl_registers_base_2_write(this_ + fm_engine_base_opl_registers_base_2.m_regs, ldu16(regnum_p), ldu8(data_p), keyon_channel_p, keyon_opmask_p) != 0) {
            // handle writes to the keyon register(s)
            if (Integer.compareUnsigned(ld32(keyon_channel_p), Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0) {
                // normal channel on/off
                fm_channel_opl_registers_base_2_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + ld32(keyon_channel_p) * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), ld32(keyon_opmask_p), Ymfm_fm_h.KEYON_NORMAL, ld32(keyon_channel_p));
            } else if (Integer.compareUnsigned(Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS, 9) >= 0 && ld32(keyon_channel_p) == Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL) {
                // special case for the OPL rhythm channels
                fm_channel_opl_registers_base_2_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 4, 1) != 0 ? 3 : 0, Ymfm_fm_h.KEYON_RHYTHM, 6);
                fm_channel_opl_registers_base_2_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 0, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 3, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 7);
                fm_channel_opl_registers_base_2_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 2, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 1, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 8);
            }
        }
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_2_status(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_2.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_BUSY & ~Ymfm_opl_h.opl_registers_base_2_status_mask(this_ + fm_engine_base_opl_registers_base_2.m_regs);
    }

    public static void fm_engine_base_opl_registers_base_2_engine_timer_expired(int this_, int tnum) {
        // update status
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_2_enable_timer_a(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_2_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_TIMERA), 0);
        } else if (tnum == 1 && Ymfm_opl_h.opl_registers_base_2_enable_timer_b(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_2_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_TIMERB), 0);
        }
        // if timer A fired in CSM mode, trigger CSM on all relevant channels
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_2_csm(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_2_CSM_TRIGGER_MASK, chnum, 1) != 0) {
                    fm_channel_opl_registers_base_2_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), 0xf, Ymfm_fm_h.KEYON_CSM, chnum);
                    st32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels, ld32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels) | 1 << chnum);
                }
            }
        }
        // reset
        st8(this_ + fm_engine_base_opl_registers_base_2.m_timer_running + tnum, 0);
        fm_engine_base_opl_registers_base_2_update_timer(this_, tnum, 1, 0);
    }

    public static void fm_engine_base_opl_registers_base_2_engine_check_interrupts(int this_) {
        int t1_ = 0;
        // update the state
        int old_state = ldu8(this_ + fm_engine_base_opl_registers_base_2.m_irq_state);
        st8(this_ + fm_engine_base_opl_registers_base_2.m_irq_state, (ldu8(this_ + fm_engine_base_opl_registers_base_2.m_status) & ldu8(this_ + fm_engine_base_opl_registers_base_2.m_irq_mask) & ~Ymfm_opl_h.opl_registers_base_2_status_mask(this_ + fm_engine_base_opl_registers_base_2.m_regs)) != 0 ? 1 : 0);
        // set the IRQ status bit
        if (ldu8(this_ + fm_engine_base_opl_registers_base_2.m_irq_state) != 0) {
            st8(this_ + fm_engine_base_opl_registers_base_2.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_2.m_status) | Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_IRQ);
        } else {
            st8(this_ + fm_engine_base_opl_registers_base_2.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_2.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_2_STATUS_IRQ);
        }
        // if changed, signal the new state
        if (old_state != ldu8(this_ + fm_engine_base_opl_registers_base_2.m_irq_state)) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf)) + 24)).call(t1_, ldu8(this_ + fm_engine_base_opl_registers_base_2.m_irq_state) != 0 ? 1 : 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_2_engine_mode_write(int this_, int data) {
        final int fp = enter(16);
        // mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_2.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_ALL_CHANNELS);
        // actually write the mode register now
        final int dummy1_p = fp + 0;
        final int dummy2_p = fp + 4;
        Ymfm_opl.opl_registers_base_2_write(this_ + fm_engine_base_opl_registers_base_2.m_regs, Ymfm_opl_h.opl_registers_base_2_REG_MODE & 0xffff, data, dummy1_p, dummy2_p);
        // reset IRQ status -- when written, all other bits are ignored
        // QUESTION: should this maybe just reset the IRQ bit and not all the bits?
        // That is, check_interrupts would only set, this would only clear?
        if (Ymfm_opl_h.opl_registers_base_2_irq_reset(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_2_set_reset_status(this_, 0, 0x78);
        } else {
            // reset timer status
            int reset_mask = 0;
            if (Ymfm_opl_h.opl_registers_base_2_reset_timer_b(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_2_STATUS_TIMERB);
            }
            if (Ymfm_opl_h.opl_registers_base_2_reset_timer_a(this_ + fm_engine_base_opl_registers_base_2.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_2_STATUS_TIMERA);
            }
            Ymfm_fm_h.fm_engine_base_opl_registers_base_2_set_reset_status(this_, 0, reset_mask);
            // load timers; note that timer B gets a small negative adjustment because
            // the *16 multiplier is free-running, so the first tick of the clock
            // is a bit shorter
            fm_engine_base_opl_registers_base_2_update_timer(this_, 1, Ymfm_opl_h.opl_registers_base_2_load_timer_b(this_ + fm_engine_base_opl_registers_base_2.m_regs), -(ldu8(this_ + fm_engine_base_opl_registers_base_2.m_total_clocks) & 15));
            fm_engine_base_opl_registers_base_2_update_timer(this_, 0, Ymfm_opl_h.opl_registers_base_2_load_timer_a(this_ + fm_engine_base_opl_registers_base_2.m_regs), 0);
        }
        leave(fp + 16);
    }

    public static void fm_engine_base_opl_registers_base_2_assign_operators(int this_) {
        final int fp = enter(48);
        final int map = fp + 0;
        Ymfm_opl_h.opl_registers_base_2_operator_mapping_operator_mapping(map);
        Ymfm_opl.opl_registers_base_2_operator_map(this_ + fm_engine_base_opl_registers_base_2.m_regs, map);
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_2_CHANNELS) < 0; chnum++) {
            for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
                int opnum = Ymfm_h.bitfield(ld32(map + opl_registers_base_2_operator_mapping.chan + chnum * 4), 8 * index, 8);
                Ymfm_fm_h.fm_channel_opl_registers_base_2_assign(Memory_std.unique_ptr_fm_channel_opl_registers_base_2_op_arrow(this_ + fm_engine_base_opl_registers_base_2.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_2.SIZEOF), index, opnum == 0xff ? 0 : Memory_std.unique_ptr_fm_operator_opl_registers_base_2_get(this_ + fm_engine_base_opl_registers_base_2.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_2.SIZEOF));
            }
        }
        leave(fp + 48);
    }

    public static void fm_engine_base_opl_registers_base_2_update_timer(int this_, int tnum, int enable, int delta_clocks) {
        int t1_ = 0;
        int t2_ = 0;
        // if the timer is live, but not currently enabled, set the timer
        if (enable != 0 && ldu8(this_ + fm_engine_base_opl_registers_base_2.m_timer_running + tnum) == 0) {
            // period comes from the registers, and is different for each
            int period = tnum == 0 ? 1024 - Ymfm_opl_h.opl_registers_base_2_timer_a_value(this_ + fm_engine_base_opl_registers_base_2.m_regs) : 16 * (256 - Ymfm_opl_h.opl_registers_base_2_timer_b_value(this_ + fm_engine_base_opl_registers_base_2.m_regs));
            // caller can also specify a delta to account for other effects
            period += delta_clocks;
            // reset it
            Fn.V_III(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf)) + 12)).call(t1_, tnum, period * Ymfm_fm_h.fm_engine_base_opl_registers_base_2_OPERATORS * ldu8(this_ + fm_engine_base_opl_registers_base_2.m_clock_prescale));
            st8(this_ + fm_engine_base_opl_registers_base_2.m_timer_running + tnum, 1);
        } else if (enable == 0) {
            Fn.V_III(ld32(ld32(t2_ = ld32(this_ + fm_engine_base_opl_registers_base_2.m_intf)) + 12)).call(t2_, tnum, -1);
            st8(this_ + fm_engine_base_opl_registers_base_2.m_timer_running + tnum, 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_3_fm_engine_base(int this_, int intf) {
        final int fp = enter(16);
        Ymfm_h.ymfm_engine_callbacks_ymfm_engine_callbacks(this_);
        st32(this_, Ymfm_opl.vt_fm_engine_base_opl_registers_base_3);
        st32(this_ + fm_engine_base_opl_registers_base_3.m_intf, intf);
        st32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter, 0);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_status, 0);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_clock_prescale, Ymfm_opl_h.opl_registers_base_3_DEFAULT_PRESCALE & 0xff);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_irq_mask, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_TIMERA) | ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_TIMERB));
        st8(this_ + fm_engine_base_opl_registers_base_3.m_irq_state, 0);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_timer_running, 0);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_timer_running + 1, 0);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_total_clocks, 0);
        st32(this_ + fm_engine_base_opl_registers_base_3.m_active_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_3.m_prepare_count, 0);
        Ymfm_opl.opl_registers_base_3_opl_registers_base(this_ + fm_engine_base_opl_registers_base_3.m_regs);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 9 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 10 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 11 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 12 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 13 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 14 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 15 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 16 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_channel + 17 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 18 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 19 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 20 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 21 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 22 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 23 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 24 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 25 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 26 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 27 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 28 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 29 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 30 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 31 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 32 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 33 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 34 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_3_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_3.m_operator + 35 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF);
        // inform the interface of their engine
        st32(ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf) + ymfm_interface.m_engine, this_);
        // create the channels
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
            Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_assign(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF, Memory_std.make_unique_fm_channel_opl_registers_base_3_fm_engine_base_opl_registers_base_3_unsigned_int(this_, st32a(fp + 0, Ymfm_opl_h.opl_registers_base_3_channel_offset(chnum)), fp + 4));
        }
        // create the operators
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_OPERATORS) < 0; opnum++) {
            Memory_std.unique_ptr_fm_operator_opl_registers_base_3_op_assign(this_ + fm_engine_base_opl_registers_base_3.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF, Memory_std.unique_ptr_fm_operator_opl_registers_base_3_make_unique_fm_operator_opl_registers_base_3_fm_engine_base_opl_registers_base_3_unsigned_int(this_, st32a(fp + 8, Ymfm_opl_h.opl_registers_base_3_operator_offset(opnum)), fp + 12));
        }
        // do the initial operator assignment
        fm_engine_base_opl_registers_base_3_assign_operators(this_);
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_3_fm_engine_base_new(int this_, int intf) {
        fm_engine_base_opl_registers_base_3_fm_engine_base(this_, intf);
        return this_;
    }

    public static void fm_engine_base_opl_registers_base_3_save_restore(int this_, int state) {
        // save our data
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_engine_base_opl_registers_base_3.m_env_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_status);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_clock_prescale);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_irq_mask);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_irq_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_timer_running);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_timer_running + 1);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_3.m_total_clocks);
        // save the register/family data
        Ymfm_opl.opl_registers_base_3_save_restore(this_ + fm_engine_base_opl_registers_base_3.m_regs, state);
        // save channel data
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
            fm_channel_opl_registers_base_3_save_restore(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), state);
        }
        // save operator data
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_OPERATORS) < 0; opnum++) {
            fm_operator_opl_registers_base_3_save_restore(Memory_std.unique_ptr_fm_operator_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF), state);
        }
        // invalidate any caches
        Ymfm_fm_h.fm_engine_base_opl_registers_base_3_invalidate_caches(this_);
    }

    public static void fm_engine_base_opl_registers_base_3_reset(int this_) {
        // reset all status bits
        Ymfm_fm_h.fm_engine_base_opl_registers_base_3_set_reset_status(this_, 0, 0xff);
        // register type-specific initialization
        Ymfm_opl.opl_registers_base_3_reset(this_ + fm_engine_base_opl_registers_base_3.m_regs);
        // explicitly write to the mode register since it has side-effects
        // QUESTION: old cores initialize this to 0x30 -- who is right?
        fm_engine_base_opl_registers_base_3_write(this_, Ymfm_opl_h.opl_registers_base_3_REG_MODE & 0xffff, 0);
        // reset the channels
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_3.m_channel;
            int __begin0 = __range2;
            int __end0 = __range2 + 18 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_channel_opl_registers_base_3.SIZEOF) {
                int chan = __begin0;
                fm_channel_opl_registers_base_3_reset(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(chan));
            }
        }
        // reset the operators
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_3.m_operator;
            int __begin0 = __range2;
            int __end0 = __range2 + 36 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_operator_opl_registers_base_3.SIZEOF) {
                int op = __begin0;
                fm_operator_opl_registers_base_3_reset(Memory_std.unique_ptr_fm_operator_opl_registers_base_3_op_arrow(op));
            }
        }
    }

    public static int fm_engine_base_opl_registers_base_3_clock(int this_, int chanmask) {
        // update the clock counter
        st8(this_ + fm_engine_base_opl_registers_base_3.m_total_clocks, ldu8(this_ + fm_engine_base_opl_registers_base_3.m_total_clocks) + 1 & 0xff);
        // if something was modified, prepare
        // also prepare every 4k samples to catch ending notes
        if (ld32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels) != 0 || Integer.compareUnsigned(first(ld32(this_ + fm_engine_base_opl_registers_base_3.m_prepare_count), st32(this_ + fm_engine_base_opl_registers_base_3.m_prepare_count, ld32(this_ + fm_engine_base_opl_registers_base_3.m_prepare_count) + 1)), 4096) >= 0) {
            // reassign operators to channels if dynamic
            if (true) {
                fm_engine_base_opl_registers_base_3_assign_operators(this_);
            }
            // call each channel to prepare
            st32(this_ + fm_engine_base_opl_registers_base_3.m_active_channels, 0);
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (fm_channel_opl_registers_base_3_prepare(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF)) != 0) {
                        st32(this_ + fm_engine_base_opl_registers_base_3.m_active_channels, ld32(this_ + fm_engine_base_opl_registers_base_3.m_active_channels) | 1 << chnum);
                    }
                }
            }
            // reset the modified channels and prepare count
            st32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels, ld32(st32a(this_ + fm_engine_base_opl_registers_base_3.m_prepare_count, 0)));
        }
        // if the envelope clock divider is 1, just increment by 4;
        // otherwise, increment by 1 and manually wrap when we reach the divide count
        if (Ymfm_opl_h.opl_registers_base_3_EG_CLOCK_DIVIDER == 1) {
            st32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter) + 4);
        } else st32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter) + 1);
        if (Ymfm_h.bitfield(ld32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter), 0, 2) == Ymfm_opl_h.opl_registers_base_3_EG_CLOCK_DIVIDER) {
            st32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter) + (4 - Ymfm_opl_h.opl_registers_base_3_EG_CLOCK_DIVIDER));
        }
        // clock the noise generator
        int lfo_raw_pm = Ymfm_opl.opl_registers_base_3_clock_noise_and_lfo(this_ + fm_engine_base_opl_registers_base_3.m_regs);
        // now update the state of all the channels and operators
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                fm_channel_opl_registers_base_3_clock(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), ld32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter), lfo_raw_pm);
            }
        }
        // return the envelope counter as it is used to clock ADPCM-A
        return ld32(this_ + fm_engine_base_opl_registers_base_3.m_env_counter);
    }

    public static void fm_engine_base_opl_registers_base_3_output(int this_, int output, int rshift, int clipmax, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK;
        // mask out inactive channels
        if (!false) {
            chanmask &= ld32(this_ + fm_engine_base_opl_registers_base_3.m_active_channels);
        }
        // handle the rhythm case, where some of the operators are dedicated
        // to percussion (this is an OPL-specific feature)
        if (Ymfm_opl_h.opl_registers_base_3_rhythm_enable(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
            // we don't support the OPM noise channel here; ensure it is off
            // precompute the operator 13+17 phase selection value
            int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF));
            int op17phase = Ymfm_fm_h.fm_operator_opl_registers_base_3_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF));
            int phase_select = Ymfm_h.bitfield(op13phase, 2, 1) ^ Ymfm_h.bitfield(op13phase, 7, 1) | Ymfm_h.bitfield(op13phase, 3, 1) | Ymfm_h.bitfield(op17phase, 5, 1) ^ Ymfm_h.bitfield(op17phase, 3, 1);
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (chnum == 6) {
                        fm_channel_opl_registers_base_3_output_rhythm_ch6(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), output, rshift, clipmax);
                    } else if (chnum == 7) {
                        fm_channel_opl_registers_base_3_output_rhythm_ch7(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (chnum == 8) {
                        fm_channel_opl_registers_base_3_output_rhythm_ch8(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (Ymfm_fm_h.fm_channel_opl_registers_base_3_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_3_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_3_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        } else {
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (Ymfm_fm_h.fm_channel_opl_registers_base_3_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_3_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_3_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        }
    }

    public static void fm_engine_base_opl_registers_base_3_write(int this_, int regnum, int data) {
        final int fp = enter(16);
        final int regnum_p = fp + 0;
        st16(regnum_p, regnum);
        final int data_p = fp + 4;
        st8(data_p, data);
        int t1_ = 0;
        Ymfm_h.debug_log_fm_write_char_const_13_unsigned_short_unsigned_char(s_174dd752, regnum_p, data_p);
        // special case: writes to the mode register can impact IRQs;
        // schedule these writes to ensure ordering with timers
        if (ldu16(regnum_p) == Ymfm_opl_h.opl_registers_base_3_REG_MODE) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf)) + 4)).call(t1_, ldu8(data_p));
            leave(fp + 16);
            return;
        }
        // for now just mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
        // most writes are passive, consumed only when needed
        final int keyon_channel_p = fp + 8;
        final int keyon_opmask_p = fp + 12;
        if (Ymfm_opl.opl_registers_base_3_write(this_ + fm_engine_base_opl_registers_base_3.m_regs, ldu16(regnum_p), ldu8(data_p), keyon_channel_p, keyon_opmask_p) != 0) {
            // handle writes to the keyon register(s)
            if (Integer.compareUnsigned(ld32(keyon_channel_p), Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0) {
                // normal channel on/off
                fm_channel_opl_registers_base_3_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + ld32(keyon_channel_p) * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), ld32(keyon_opmask_p), Ymfm_fm_h.KEYON_NORMAL, ld32(keyon_channel_p));
            } else if (Integer.compareUnsigned(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS, 9) >= 0 && ld32(keyon_channel_p) == Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL) {
                // special case for the OPL rhythm channels
                fm_channel_opl_registers_base_3_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 4, 1) != 0 ? 3 : 0, Ymfm_fm_h.KEYON_RHYTHM, 6);
                fm_channel_opl_registers_base_3_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 0, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 3, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 7);
                fm_channel_opl_registers_base_3_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 2, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 1, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 8);
            }
        }
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_3_status(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_3.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_BUSY & ~Ymfm_opl_h.opl_registers_base_3_status_mask(this_ + fm_engine_base_opl_registers_base_3.m_regs);
    }

    public static void fm_engine_base_opl_registers_base_3_engine_timer_expired(int this_, int tnum) {
        // update status
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_3_enable_timer_a(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_3_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_TIMERA), 0);
        } else if (tnum == 1 && Ymfm_opl_h.opl_registers_base_3_enable_timer_b(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_3_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_TIMERB), 0);
        }
        // if timer A fired in CSM mode, trigger CSM on all relevant channels
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_3_csm(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_3_CSM_TRIGGER_MASK, chnum, 1) != 0) {
                    fm_channel_opl_registers_base_3_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), 0xf, Ymfm_fm_h.KEYON_CSM, chnum);
                    st32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels, ld32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels) | 1 << chnum);
                }
            }
        }
        // reset
        st8(this_ + fm_engine_base_opl_registers_base_3.m_timer_running + tnum, 0);
        fm_engine_base_opl_registers_base_3_update_timer(this_, tnum, 1, 0);
    }

    public static void fm_engine_base_opl_registers_base_3_engine_check_interrupts(int this_) {
        int t1_ = 0;
        // update the state
        int old_state = ldu8(this_ + fm_engine_base_opl_registers_base_3.m_irq_state);
        st8(this_ + fm_engine_base_opl_registers_base_3.m_irq_state, (ldu8(this_ + fm_engine_base_opl_registers_base_3.m_status) & ldu8(this_ + fm_engine_base_opl_registers_base_3.m_irq_mask) & ~Ymfm_opl_h.opl_registers_base_3_status_mask(this_ + fm_engine_base_opl_registers_base_3.m_regs)) != 0 ? 1 : 0);
        // set the IRQ status bit
        if (ldu8(this_ + fm_engine_base_opl_registers_base_3.m_irq_state) != 0) {
            st8(this_ + fm_engine_base_opl_registers_base_3.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_3.m_status) | Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_IRQ);
        } else {
            st8(this_ + fm_engine_base_opl_registers_base_3.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_3.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_3_STATUS_IRQ);
        }
        // if changed, signal the new state
        if (old_state != ldu8(this_ + fm_engine_base_opl_registers_base_3.m_irq_state)) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf)) + 24)).call(t1_, ldu8(this_ + fm_engine_base_opl_registers_base_3.m_irq_state) != 0 ? 1 : 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_3_engine_mode_write(int this_, int data) {
        final int fp = enter(16);
        // mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_3.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_ALL_CHANNELS);
        // actually write the mode register now
        final int dummy1_p = fp + 0;
        final int dummy2_p = fp + 4;
        Ymfm_opl.opl_registers_base_3_write(this_ + fm_engine_base_opl_registers_base_3.m_regs, Ymfm_opl_h.opl_registers_base_3_REG_MODE & 0xffff, data, dummy1_p, dummy2_p);
        // reset IRQ status -- when written, all other bits are ignored
        // QUESTION: should this maybe just reset the IRQ bit and not all the bits?
        // That is, check_interrupts would only set, this would only clear?
        if (Ymfm_opl_h.opl_registers_base_3_irq_reset(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_3_set_reset_status(this_, 0, 0x78);
        } else {
            // reset timer status
            int reset_mask = 0;
            if (Ymfm_opl_h.opl_registers_base_3_reset_timer_b(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_3_STATUS_TIMERB);
            }
            if (Ymfm_opl_h.opl_registers_base_3_reset_timer_a(this_ + fm_engine_base_opl_registers_base_3.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_3_STATUS_TIMERA);
            }
            Ymfm_fm_h.fm_engine_base_opl_registers_base_3_set_reset_status(this_, 0, reset_mask);
            // load timers; note that timer B gets a small negative adjustment because
            // the *16 multiplier is free-running, so the first tick of the clock
            // is a bit shorter
            fm_engine_base_opl_registers_base_3_update_timer(this_, 1, Ymfm_opl_h.opl_registers_base_3_load_timer_b(this_ + fm_engine_base_opl_registers_base_3.m_regs), -(ldu8(this_ + fm_engine_base_opl_registers_base_3.m_total_clocks) & 15));
            fm_engine_base_opl_registers_base_3_update_timer(this_, 0, Ymfm_opl_h.opl_registers_base_3_load_timer_a(this_ + fm_engine_base_opl_registers_base_3.m_regs), 0);
        }
        leave(fp + 16);
    }

    public static void fm_engine_base_opl_registers_base_3_assign_operators(int this_) {
        final int fp = enter(80);
        final int map = fp + 0;
        Ymfm_opl_h.opl_registers_base_3_operator_mapping_operator_mapping(map);
        Ymfm_opl.opl_registers_base_3_operator_map(this_ + fm_engine_base_opl_registers_base_3.m_regs, map);
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_3_CHANNELS) < 0; chnum++) {
            for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
                int opnum = Ymfm_h.bitfield(ld32(map + opl_registers_base_3_operator_mapping.chan + chnum * 4), 8 * index, 8);
                Ymfm_fm_h.fm_channel_opl_registers_base_3_assign(Memory_std.unique_ptr_fm_channel_opl_registers_base_3_op_arrow(this_ + fm_engine_base_opl_registers_base_3.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_3.SIZEOF), index, opnum == 0xff ? 0 : Memory_std.unique_ptr_fm_operator_opl_registers_base_3_get(this_ + fm_engine_base_opl_registers_base_3.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_3.SIZEOF));
            }
        }
        leave(fp + 80);
    }

    public static void fm_engine_base_opl_registers_base_3_update_timer(int this_, int tnum, int enable, int delta_clocks) {
        int t1_ = 0;
        int t2_ = 0;
        // if the timer is live, but not currently enabled, set the timer
        if (enable != 0 && ldu8(this_ + fm_engine_base_opl_registers_base_3.m_timer_running + tnum) == 0) {
            // period comes from the registers, and is different for each
            int period = tnum == 0 ? 1024 - Ymfm_opl_h.opl_registers_base_3_timer_a_value(this_ + fm_engine_base_opl_registers_base_3.m_regs) : 16 * (256 - Ymfm_opl_h.opl_registers_base_3_timer_b_value(this_ + fm_engine_base_opl_registers_base_3.m_regs));
            // caller can also specify a delta to account for other effects
            period += delta_clocks;
            // reset it
            Fn.V_III(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf)) + 12)).call(t1_, tnum, period * Ymfm_fm_h.fm_engine_base_opl_registers_base_3_OPERATORS * ldu8(this_ + fm_engine_base_opl_registers_base_3.m_clock_prescale));
            st8(this_ + fm_engine_base_opl_registers_base_3.m_timer_running + tnum, 1);
        } else if (enable == 0) {
            Fn.V_III(ld32(ld32(t2_ = ld32(this_ + fm_engine_base_opl_registers_base_3.m_intf)) + 12)).call(t2_, tnum, -1);
            st8(this_ + fm_engine_base_opl_registers_base_3.m_timer_running + tnum, 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_4_fm_engine_base(int this_, int intf) {
        final int fp = enter(16);
        Ymfm_h.ymfm_engine_callbacks_ymfm_engine_callbacks(this_);
        st32(this_, Ymfm_opl.vt_fm_engine_base_opl_registers_base_4);
        st32(this_ + fm_engine_base_opl_registers_base_4.m_intf, intf);
        st32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter, 0);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_status, 0);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_clock_prescale, Ymfm_opl_h.opl_registers_base_4_DEFAULT_PRESCALE & 0xff);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_irq_mask, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_TIMERA) | ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_TIMERB));
        st8(this_ + fm_engine_base_opl_registers_base_4.m_irq_state, 0);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_timer_running, 0);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_timer_running + 1, 0);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_total_clocks, 0);
        st32(this_ + fm_engine_base_opl_registers_base_4.m_active_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opl_registers_base_4.m_prepare_count, 0);
        Ymfm_opl.opl_registers_base_4_opl_registers_base(this_ + fm_engine_base_opl_registers_base_4.m_regs);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 1 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 2 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 3 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 4 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 5 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 9 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 10 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 11 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 12 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 13 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 14 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 15 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 16 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_channel + 17 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 1 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 2 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 3 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 4 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 5 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 6 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 7 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 8 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 9 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 10 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 11 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 12 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 14 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 15 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 16 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 18 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 19 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 20 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 21 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 22 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 23 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 24 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 25 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 26 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 27 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 28 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 29 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 30 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 31 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 32 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 33 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 34 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opl_registers_base_4_unique_ptr_2(this_ + fm_engine_base_opl_registers_base_4.m_operator + 35 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF);
        // inform the interface of their engine
        st32(ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf) + ymfm_interface.m_engine, this_);
        // create the channels
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
            Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_assign(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF, Memory_std.make_unique_fm_channel_opl_registers_base_4_fm_engine_base_opl_registers_base_4_unsigned_int(this_, st32a(fp + 0, Ymfm_opl_h.opl_registers_base_4_channel_offset(chnum)), fp + 4));
        }
        // create the operators
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_OPERATORS) < 0; opnum++) {
            Memory_std.unique_ptr_fm_operator_opl_registers_base_4_op_assign(this_ + fm_engine_base_opl_registers_base_4.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF, Memory_std.unique_ptr_fm_operator_opl_registers_base_4_make_unique_fm_operator_opl_registers_base_4_fm_engine_base_opl_registers_base_4_unsigned_int(this_, st32a(fp + 8, Ymfm_opl_h.opl_registers_base_4_operator_offset(opnum)), fp + 12));
        }
        // do the initial operator assignment
        fm_engine_base_opl_registers_base_4_assign_operators(this_);
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_4_fm_engine_base_new(int this_, int intf) {
        fm_engine_base_opl_registers_base_4_fm_engine_base(this_, intf);
        return this_;
    }

    public static void fm_engine_base_opl_registers_base_4_save_restore(int this_, int state) {
        // save our data
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_engine_base_opl_registers_base_4.m_env_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_status);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_clock_prescale);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_irq_mask);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_irq_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_timer_running);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_timer_running + 1);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opl_registers_base_4.m_total_clocks);
        // save the register/family data
        Ymfm_opl.opl_registers_base_4_save_restore(this_ + fm_engine_base_opl_registers_base_4.m_regs, state);
        // save channel data
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
            fm_channel_opl_registers_base_4_save_restore(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), state);
        }
        // save operator data
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_OPERATORS) < 0; opnum++) {
            fm_operator_opl_registers_base_4_save_restore(Memory_std.unique_ptr_fm_operator_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF), state);
        }
        // invalidate any caches
        Ymfm_fm_h.fm_engine_base_opl_registers_base_4_invalidate_caches(this_);
    }

    public static void fm_engine_base_opl_registers_base_4_reset(int this_) {
        // reset all status bits
        Ymfm_fm_h.fm_engine_base_opl_registers_base_4_set_reset_status(this_, 0, 0xff);
        // register type-specific initialization
        Ymfm_opl.opl_registers_base_4_reset(this_ + fm_engine_base_opl_registers_base_4.m_regs);
        // explicitly write to the mode register since it has side-effects
        // QUESTION: old cores initialize this to 0x30 -- who is right?
        fm_engine_base_opl_registers_base_4_write(this_, Ymfm_opl_h.opl_registers_base_4_REG_MODE & 0xffff, 0);
        // reset the channels
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_4.m_channel;
            int __begin0 = __range2;
            int __end0 = __range2 + 18 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_channel_opl_registers_base_4.SIZEOF) {
                int chan = __begin0;
                fm_channel_opl_registers_base_4_reset(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(chan));
            }
        }
        // reset the operators
        {
            int __range2 = this_ + fm_engine_base_opl_registers_base_4.m_operator;
            int __begin0 = __range2;
            int __end0 = __range2 + 36 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_operator_opl_registers_base_4.SIZEOF) {
                int op = __begin0;
                fm_operator_opl_registers_base_4_reset(Memory_std.unique_ptr_fm_operator_opl_registers_base_4_op_arrow(op));
            }
        }
    }

    public static int fm_engine_base_opl_registers_base_4_clock(int this_, int chanmask) {
        // update the clock counter
        st8(this_ + fm_engine_base_opl_registers_base_4.m_total_clocks, ldu8(this_ + fm_engine_base_opl_registers_base_4.m_total_clocks) + 1 & 0xff);
        // if something was modified, prepare
        // also prepare every 4k samples to catch ending notes
        if (ld32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels) != 0 || Integer.compareUnsigned(first(ld32(this_ + fm_engine_base_opl_registers_base_4.m_prepare_count), st32(this_ + fm_engine_base_opl_registers_base_4.m_prepare_count, ld32(this_ + fm_engine_base_opl_registers_base_4.m_prepare_count) + 1)), 4096) >= 0) {
            // reassign operators to channels if dynamic
            if (true) {
                fm_engine_base_opl_registers_base_4_assign_operators(this_);
            }
            // call each channel to prepare
            st32(this_ + fm_engine_base_opl_registers_base_4.m_active_channels, 0);
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (fm_channel_opl_registers_base_4_prepare(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF)) != 0) {
                        st32(this_ + fm_engine_base_opl_registers_base_4.m_active_channels, ld32(this_ + fm_engine_base_opl_registers_base_4.m_active_channels) | 1 << chnum);
                    }
                }
            }
            // reset the modified channels and prepare count
            st32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels, ld32(st32a(this_ + fm_engine_base_opl_registers_base_4.m_prepare_count, 0)));
        }
        // if the envelope clock divider is 1, just increment by 4;
        // otherwise, increment by 1 and manually wrap when we reach the divide count
        if (Ymfm_opl_h.opl_registers_base_4_EG_CLOCK_DIVIDER == 1) {
            st32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter) + 4);
        } else st32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter) + 1);
        if (Ymfm_h.bitfield(ld32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter), 0, 2) == Ymfm_opl_h.opl_registers_base_4_EG_CLOCK_DIVIDER) {
            st32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter, ld32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter) + (4 - Ymfm_opl_h.opl_registers_base_4_EG_CLOCK_DIVIDER));
        }
        // clock the noise generator
        int lfo_raw_pm = Ymfm_opl.opl_registers_base_4_clock_noise_and_lfo(this_ + fm_engine_base_opl_registers_base_4.m_regs);
        // now update the state of all the channels and operators
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                fm_channel_opl_registers_base_4_clock(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), ld32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter), lfo_raw_pm);
            }
        }
        // return the envelope counter as it is used to clock ADPCM-A
        return ld32(this_ + fm_engine_base_opl_registers_base_4.m_env_counter);
    }

    public static void fm_engine_base_opl_registers_base_4_output(int this_, int output, int rshift, int clipmax, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK;
        // mask out inactive channels
        if (!false) {
            chanmask &= ld32(this_ + fm_engine_base_opl_registers_base_4.m_active_channels);
        }
        // handle the rhythm case, where some of the operators are dedicated
        // to percussion (this is an OPL-specific feature)
        if (Ymfm_opl_h.opl_registers_base_4_rhythm_enable(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
            // we don't support the OPM noise channel here; ensure it is off
            // precompute the operator 13+17 phase selection value
            int op13phase = Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_operator + 13 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF));
            int op17phase = Ymfm_fm_h.fm_operator_opl_registers_base_4_phase(Memory_std.unique_ptr_fm_operator_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_operator + 17 * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF));
            int phase_select = Ymfm_h.bitfield(op13phase, 2, 1) ^ Ymfm_h.bitfield(op13phase, 7, 1) | Ymfm_h.bitfield(op13phase, 3, 1) | Ymfm_h.bitfield(op17phase, 5, 1) ^ Ymfm_h.bitfield(op17phase, 3, 1);
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (chnum == 6) {
                        fm_channel_opl_registers_base_4_output_rhythm_ch6(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), output, rshift, clipmax);
                    } else if (chnum == 7) {
                        fm_channel_opl_registers_base_4_output_rhythm_ch7(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (chnum == 8) {
                        fm_channel_opl_registers_base_4_output_rhythm_ch8(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (Ymfm_fm_h.fm_channel_opl_registers_base_4_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_4_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_4_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        } else {
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (Ymfm_fm_h.fm_channel_opl_registers_base_4_is4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF)) != 0) {
                        fm_channel_opl_registers_base_4_output_4op(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opl_registers_base_4_output_2op(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        }
    }

    public static void fm_engine_base_opl_registers_base_4_write(int this_, int regnum, int data) {
        final int fp = enter(16);
        final int regnum_p = fp + 0;
        st16(regnum_p, regnum);
        final int data_p = fp + 4;
        st8(data_p, data);
        int t1_ = 0;
        Ymfm_h.debug_log_fm_write_char_const_13_unsigned_short_unsigned_char(s_174dd752, regnum_p, data_p);
        // special case: writes to the mode register can impact IRQs;
        // schedule these writes to ensure ordering with timers
        if (ldu16(regnum_p) == Ymfm_opl_h.opl_registers_base_4_REG_MODE) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf)) + 4)).call(t1_, ldu8(data_p));
            leave(fp + 16);
            return;
        }
        // for now just mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
        // most writes are passive, consumed only when needed
        final int keyon_channel_p = fp + 8;
        final int keyon_opmask_p = fp + 12;
        if (Ymfm_opl.opl_registers_base_4_write(this_ + fm_engine_base_opl_registers_base_4.m_regs, ldu16(regnum_p), ldu8(data_p), keyon_channel_p, keyon_opmask_p) != 0) {
            // handle writes to the keyon register(s)
            if (Integer.compareUnsigned(ld32(keyon_channel_p), Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0) {
                // normal channel on/off
                fm_channel_opl_registers_base_4_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + ld32(keyon_channel_p) * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), ld32(keyon_opmask_p), Ymfm_fm_h.KEYON_NORMAL, ld32(keyon_channel_p));
            } else if (Integer.compareUnsigned(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS, 9) >= 0 && ld32(keyon_channel_p) == Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL) {
                // special case for the OPL rhythm channels
                fm_channel_opl_registers_base_4_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + 6 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 4, 1) != 0 ? 3 : 0, Ymfm_fm_h.KEYON_RHYTHM, 6);
                fm_channel_opl_registers_base_4_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + 7 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 0, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 3, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 7);
                fm_channel_opl_registers_base_4_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + 8 * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 2, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 1, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 8);
            }
        }
        leave(fp + 16);
    }

    public static int fm_engine_base_opl_registers_base_4_status(int this_) {
        return ldu8(this_ + fm_engine_base_opl_registers_base_4.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_BUSY & ~Ymfm_opl_h.opl_registers_base_4_status_mask(this_ + fm_engine_base_opl_registers_base_4.m_regs);
    }

    public static void fm_engine_base_opl_registers_base_4_engine_timer_expired(int this_, int tnum) {
        // update status
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_4_enable_timer_a(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_4_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_TIMERA), 0);
        } else if (tnum == 1 && Ymfm_opl_h.opl_registers_base_4_enable_timer_b(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_4_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_TIMERB), 0);
        }
        // if timer A fired in CSM mode, trigger CSM on all relevant channels
        if (tnum == 0 && Ymfm_opl_h.opl_registers_base_4_csm(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(Ymfm_opl_h.opl_registers_base_4_CSM_TRIGGER_MASK, chnum, 1) != 0) {
                    fm_channel_opl_registers_base_4_keyonoff(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), 0xf, Ymfm_fm_h.KEYON_CSM, chnum);
                    st32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels, ld32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels) | 1 << chnum);
                }
            }
        }
        // reset
        st8(this_ + fm_engine_base_opl_registers_base_4.m_timer_running + tnum, 0);
        fm_engine_base_opl_registers_base_4_update_timer(this_, tnum, 1, 0);
    }

    public static void fm_engine_base_opl_registers_base_4_engine_check_interrupts(int this_) {
        int t1_ = 0;
        // update the state
        int old_state = ldu8(this_ + fm_engine_base_opl_registers_base_4.m_irq_state);
        st8(this_ + fm_engine_base_opl_registers_base_4.m_irq_state, (ldu8(this_ + fm_engine_base_opl_registers_base_4.m_status) & ldu8(this_ + fm_engine_base_opl_registers_base_4.m_irq_mask) & ~Ymfm_opl_h.opl_registers_base_4_status_mask(this_ + fm_engine_base_opl_registers_base_4.m_regs)) != 0 ? 1 : 0);
        // set the IRQ status bit
        if (ldu8(this_ + fm_engine_base_opl_registers_base_4.m_irq_state) != 0) {
            st8(this_ + fm_engine_base_opl_registers_base_4.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_4.m_status) | Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_IRQ);
        } else {
            st8(this_ + fm_engine_base_opl_registers_base_4.m_status, ldu8(this_ + fm_engine_base_opl_registers_base_4.m_status) & ~Ymfm_fm_h.fm_engine_base_opl_registers_base_4_STATUS_IRQ);
        }
        // if changed, signal the new state
        if (old_state != ldu8(this_ + fm_engine_base_opl_registers_base_4.m_irq_state)) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf)) + 24)).call(t1_, ldu8(this_ + fm_engine_base_opl_registers_base_4.m_irq_state) != 0 ? 1 : 0);
        }
    }

    public static void fm_engine_base_opl_registers_base_4_engine_mode_write(int this_, int data) {
        final int fp = enter(16);
        // mark all channels as modified
        st32(this_ + fm_engine_base_opl_registers_base_4.m_modified_channels, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_ALL_CHANNELS);
        // actually write the mode register now
        final int dummy1_p = fp + 0;
        final int dummy2_p = fp + 4;
        Ymfm_opl.opl_registers_base_4_write(this_ + fm_engine_base_opl_registers_base_4.m_regs, Ymfm_opl_h.opl_registers_base_4_REG_MODE & 0xffff, data, dummy1_p, dummy2_p);
        // reset IRQ status -- when written, all other bits are ignored
        // QUESTION: should this maybe just reset the IRQ bit and not all the bits?
        // That is, check_interrupts would only set, this would only clear?
        if (Ymfm_opl_h.opl_registers_base_4_irq_reset(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opl_registers_base_4_set_reset_status(this_, 0, 0x78);
        } else {
            // reset timer status
            int reset_mask = 0;
            if (Ymfm_opl_h.opl_registers_base_4_reset_timer_b(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_4_STATUS_TIMERB);
            }
            if (Ymfm_opl_h.opl_registers_base_4_reset_timer_a(this_ + fm_engine_base_opl_registers_base_4.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opl_registers_base_4_STATUS_TIMERA);
            }
            Ymfm_fm_h.fm_engine_base_opl_registers_base_4_set_reset_status(this_, 0, reset_mask);
            // load timers; note that timer B gets a small negative adjustment because
            // the *16 multiplier is free-running, so the first tick of the clock
            // is a bit shorter
            fm_engine_base_opl_registers_base_4_update_timer(this_, 1, Ymfm_opl_h.opl_registers_base_4_load_timer_b(this_ + fm_engine_base_opl_registers_base_4.m_regs), -(ldu8(this_ + fm_engine_base_opl_registers_base_4.m_total_clocks) & 15));
            fm_engine_base_opl_registers_base_4_update_timer(this_, 0, Ymfm_opl_h.opl_registers_base_4_load_timer_a(this_ + fm_engine_base_opl_registers_base_4.m_regs), 0);
        }
        leave(fp + 16);
    }

    public static void fm_engine_base_opl_registers_base_4_assign_operators(int this_) {
        final int fp = enter(80);
        final int map = fp + 0;
        Ymfm_opl_h.opl_registers_base_4_operator_mapping_operator_mapping(map);
        Ymfm_opl.opl_registers_base_4_operator_map(this_ + fm_engine_base_opl_registers_base_4.m_regs, map);
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opl_registers_base_4_CHANNELS) < 0; chnum++) {
            for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
                int opnum = Ymfm_h.bitfield(ld32(map + opl_registers_base_4_operator_mapping.chan + chnum * 4), 8 * index, 8);
                Ymfm_fm_h.fm_channel_opl_registers_base_4_assign(Memory_std.unique_ptr_fm_channel_opl_registers_base_4_op_arrow(this_ + fm_engine_base_opl_registers_base_4.m_channel + chnum * unique_ptr_fm_channel_opl_registers_base_4.SIZEOF), index, opnum == 0xff ? 0 : Memory_std.unique_ptr_fm_operator_opl_registers_base_4_get(this_ + fm_engine_base_opl_registers_base_4.m_operator + opnum * unique_ptr_fm_operator_opl_registers_base_4.SIZEOF));
            }
        }
        leave(fp + 80);
    }

    public static void fm_engine_base_opl_registers_base_4_update_timer(int this_, int tnum, int enable, int delta_clocks) {
        int t1_ = 0;
        int t2_ = 0;
        // if the timer is live, but not currently enabled, set the timer
        if (enable != 0 && ldu8(this_ + fm_engine_base_opl_registers_base_4.m_timer_running + tnum) == 0) {
            // period comes from the registers, and is different for each
            int period = tnum == 0 ? 1024 - Ymfm_opl_h.opl_registers_base_4_timer_a_value(this_ + fm_engine_base_opl_registers_base_4.m_regs) : 16 * (256 - Ymfm_opl_h.opl_registers_base_4_timer_b_value(this_ + fm_engine_base_opl_registers_base_4.m_regs));
            // caller can also specify a delta to account for other effects
            period += delta_clocks;
            // reset it
            Fn.V_III(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf)) + 12)).call(t1_, tnum, period * Ymfm_fm_h.fm_engine_base_opl_registers_base_4_OPERATORS * ldu8(this_ + fm_engine_base_opl_registers_base_4.m_clock_prescale));
            st8(this_ + fm_engine_base_opl_registers_base_4.m_timer_running + tnum, 1);
        } else if (enable == 0) {
            Fn.V_III(ld32(ld32(t2_ = ld32(this_ + fm_engine_base_opl_registers_base_4.m_intf)) + 12)).call(t2_, tnum, -1);
            st8(this_ + fm_engine_base_opl_registers_base_4.m_timer_running + tnum, 0);
        }
    }

    public static void fm_engine_base_opll_registers_fm_engine_base(int this_, int intf) {
        final int fp = enter(16);
        Ymfm_h.ymfm_engine_callbacks_ymfm_engine_callbacks(this_);
        st32(this_, Ymfm_opl.vt_fm_engine_base_opll_registers);
        st32(this_ + fm_engine_base_opll_registers.m_intf, intf);
        st32(this_ + fm_engine_base_opll_registers.m_env_counter, 0);
        st8(this_ + fm_engine_base_opll_registers.m_status, 0);
        st8(this_ + fm_engine_base_opll_registers.m_clock_prescale, Ymfm_opl_h.opll_registers_DEFAULT_PRESCALE & 0xff);
        st8(this_ + fm_engine_base_opll_registers.m_irq_mask, ldu8(Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_TIMERA) | ldu8(Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_TIMERB));
        st8(this_ + fm_engine_base_opll_registers.m_irq_state, 0);
        st8(this_ + fm_engine_base_opll_registers.m_timer_running, 0);
        st8(this_ + fm_engine_base_opll_registers.m_timer_running + 1, 0);
        st8(this_ + fm_engine_base_opll_registers.m_total_clocks, 0);
        st32(this_ + fm_engine_base_opll_registers.m_active_channels, Ymfm_fm_h.fm_engine_base_opll_registers_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opll_registers.m_modified_channels, Ymfm_fm_h.fm_engine_base_opll_registers_ALL_CHANNELS);
        st32(this_ + fm_engine_base_opll_registers.m_prepare_count, 0);
        Ymfm_opl.opll_registers_opll_registers(this_ + fm_engine_base_opll_registers.m_regs);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 1 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 2 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 3 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 4 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 5 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 6 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 7 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_channel_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_channel + 8 * unique_ptr_fm_channel_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 1 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 2 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 3 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 4 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 5 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 6 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 7 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 8 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 9 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 10 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 11 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 12 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 13 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 14 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 15 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 16 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        Memory_std.unique_ptr_fm_operator_opll_registers_unique_ptr_2(this_ + fm_engine_base_opll_registers.m_operator + 17 * unique_ptr_fm_operator_opll_registers.SIZEOF);
        // inform the interface of their engine
        st32(ld32(this_ + fm_engine_base_opll_registers.m_intf) + ymfm_interface.m_engine, this_);
        // create the channels
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
            Memory_std.unique_ptr_fm_channel_opll_registers_op_assign(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF, Memory_std.make_unique_fm_channel_opll_registers_fm_engine_base_opll_registers_unsigned_int(this_, st32a(fp + 0, Ymfm_opl_h.opll_registers_channel_offset(chnum)), fp + 4));
        }
        // create the operators
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opll_registers_OPERATORS) < 0; opnum++) {
            Memory_std.unique_ptr_fm_operator_opll_registers_op_assign(this_ + fm_engine_base_opll_registers.m_operator + opnum * unique_ptr_fm_operator_opll_registers.SIZEOF, Memory_std.unique_ptr_fm_operator_opll_registers_make_unique_fm_operator_opll_registers_fm_engine_base_opll_registers_unsigned_int(this_, st32a(fp + 8, Ymfm_opl_h.opll_registers_operator_offset(opnum)), fp + 12));
        }
        // do the initial operator assignment
        fm_engine_base_opll_registers_assign_operators(this_);
        leave(fp + 16);
    }

    public static int fm_engine_base_opll_registers_fm_engine_base_new(int this_, int intf) {
        fm_engine_base_opll_registers_fm_engine_base(this_, intf);
        return this_;
    }

    public static void fm_engine_base_opll_registers_save_restore(int this_, int state) {
        // save our data
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_int(state, this_ + fm_engine_base_opll_registers.m_env_counter);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_status);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_clock_prescale);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_irq_mask);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_irq_state);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_timer_running);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_timer_running + 1);
        Ymfm_h.ymfm_saved_state_save_restore_unsigned_char(state, this_ + fm_engine_base_opll_registers.m_total_clocks);
        // save the register/family data
        Ymfm_opl.opll_registers_save_restore(this_ + fm_engine_base_opll_registers.m_regs, state);
        // save channel data
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
            fm_channel_opll_registers_save_restore(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), state);
        }
        // save operator data
        for (int opnum = 0; Integer.compareUnsigned(opnum, Ymfm_fm_h.fm_engine_base_opll_registers_OPERATORS) < 0; opnum++) {
            fm_operator_opll_registers_save_restore(Memory_std.unique_ptr_fm_operator_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_operator + opnum * unique_ptr_fm_operator_opll_registers.SIZEOF), state);
        }
        // invalidate any caches
        Ymfm_fm_h.fm_engine_base_opll_registers_invalidate_caches(this_);
    }

    public static void fm_engine_base_opll_registers_reset(int this_) {
        // reset all status bits
        Ymfm_fm_h.fm_engine_base_opll_registers_set_reset_status(this_, 0, 0xff);
        // register type-specific initialization
        Ymfm_opl.opll_registers_reset(this_ + fm_engine_base_opll_registers.m_regs);
        // explicitly write to the mode register since it has side-effects
        // QUESTION: old cores initialize this to 0x30 -- who is right?
        fm_engine_base_opll_registers_write(this_, Ymfm_opl_h.opll_registers_REG_MODE & 0xffff, 0);
        // reset the channels
        {
            int __range2 = this_ + fm_engine_base_opll_registers.m_channel;
            int __begin0 = __range2;
            int __end0 = __range2 + 9 * unique_ptr_fm_channel_opll_registers.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_channel_opll_registers.SIZEOF) {
                int chan = __begin0;
                fm_channel_opll_registers_reset(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(chan));
            }
        }
        // reset the operators
        {
            int __range2 = this_ + fm_engine_base_opll_registers.m_operator;
            int __begin0 = __range2;
            int __end0 = __range2 + 18 * unique_ptr_fm_operator_opll_registers.SIZEOF;
            for (; __begin0 != __end0; __begin0 += unique_ptr_fm_operator_opll_registers.SIZEOF) {
                int op = __begin0;
                fm_operator_opll_registers_reset(Memory_std.unique_ptr_fm_operator_opll_registers_op_arrow(op));
            }
        }
    }

    public static int fm_engine_base_opll_registers_clock(int this_, int chanmask) {
        // update the clock counter
        st8(this_ + fm_engine_base_opll_registers.m_total_clocks, ldu8(this_ + fm_engine_base_opll_registers.m_total_clocks) + 1 & 0xff);
        // if something was modified, prepare
        // also prepare every 4k samples to catch ending notes
        if (ld32(this_ + fm_engine_base_opll_registers.m_modified_channels) != 0 || Integer.compareUnsigned(first(ld32(this_ + fm_engine_base_opll_registers.m_prepare_count), st32(this_ + fm_engine_base_opll_registers.m_prepare_count, ld32(this_ + fm_engine_base_opll_registers.m_prepare_count) + 1)), 4096) >= 0) {
            // reassign operators to channels if dynamic
            if (false) {
                fm_engine_base_opll_registers_assign_operators(this_);
            }
            // call each channel to prepare
            st32(this_ + fm_engine_base_opll_registers.m_active_channels, 0);
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (fm_channel_opll_registers_prepare(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF)) != 0) {
                        st32(this_ + fm_engine_base_opll_registers.m_active_channels, ld32(this_ + fm_engine_base_opll_registers.m_active_channels) | 1 << chnum);
                    }
                }
            }
            // reset the modified channels and prepare count
            st32(this_ + fm_engine_base_opll_registers.m_modified_channels, ld32(st32a(this_ + fm_engine_base_opll_registers.m_prepare_count, 0)));
        }
        // if the envelope clock divider is 1, just increment by 4;
        // otherwise, increment by 1 and manually wrap when we reach the divide count
        if (Ymfm_opl_h.opll_registers_EG_CLOCK_DIVIDER == 1) {
            st32(this_ + fm_engine_base_opll_registers.m_env_counter, ld32(this_ + fm_engine_base_opll_registers.m_env_counter) + 4);
        } else st32(this_ + fm_engine_base_opll_registers.m_env_counter, ld32(this_ + fm_engine_base_opll_registers.m_env_counter) + 1);
        if (Ymfm_h.bitfield(ld32(this_ + fm_engine_base_opll_registers.m_env_counter), 0, 2) == Ymfm_opl_h.opll_registers_EG_CLOCK_DIVIDER) {
            st32(this_ + fm_engine_base_opll_registers.m_env_counter, ld32(this_ + fm_engine_base_opll_registers.m_env_counter) + (4 - Ymfm_opl_h.opll_registers_EG_CLOCK_DIVIDER));
        }
        // clock the noise generator
        int lfo_raw_pm = Ymfm_opl.opll_registers_clock_noise_and_lfo(this_ + fm_engine_base_opll_registers.m_regs);
        // now update the state of all the channels and operators
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
            if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                fm_channel_opll_registers_clock(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), ld32(this_ + fm_engine_base_opll_registers.m_env_counter), lfo_raw_pm);
            }
        }
        // return the envelope counter as it is used to clock ADPCM-A
        return ld32(this_ + fm_engine_base_opll_registers.m_env_counter);
    }

    public static void fm_engine_base_opll_registers_output(int this_, int output, int rshift, int clipmax, int chanmask) {
        // mask out some channels for debug purposes
        chanmask &= Ymfm_h.debug_GLOBAL_FM_CHANNEL_MASK;
        // mask out inactive channels
        if (!false) {
            chanmask &= ld32(this_ + fm_engine_base_opll_registers.m_active_channels);
        }
        // handle the rhythm case, where some of the operators are dedicated
        // to percussion (this is an OPL-specific feature)
        if (Ymfm_opl_h.opll_registers_rhythm_enable(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
            // we don't support the OPM noise channel here; ensure it is off
            // precompute the operator 13+17 phase selection value
            int op13phase = Ymfm_fm_h.fm_operator_opll_registers_phase(Memory_std.unique_ptr_fm_operator_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_operator + 13 * unique_ptr_fm_operator_opll_registers.SIZEOF));
            int op17phase = Ymfm_fm_h.fm_operator_opll_registers_phase(Memory_std.unique_ptr_fm_operator_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_operator + 17 * unique_ptr_fm_operator_opll_registers.SIZEOF));
            int phase_select = Ymfm_h.bitfield(op13phase, 2, 1) ^ Ymfm_h.bitfield(op13phase, 7, 1) | Ymfm_h.bitfield(op13phase, 3, 1) | Ymfm_h.bitfield(op17phase, 5, 1) ^ Ymfm_h.bitfield(op17phase, 3, 1);
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (chnum == 6) {
                        fm_channel_opll_registers_output_rhythm_ch6(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), output, rshift, clipmax);
                    } else if (chnum == 7) {
                        fm_channel_opll_registers_output_rhythm_ch7(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (chnum == 8) {
                        fm_channel_opll_registers_output_rhythm_ch8(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), phase_select, output, rshift, clipmax);
                    } else if (Ymfm_fm_h.fm_channel_opll_registers_is4op(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF)) != 0) {
                        fm_channel_opll_registers_output_4op(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opll_registers_output_2op(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        } else {
            // sum over all the desired channels
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(chanmask, chnum, 1) != 0) {
                    if (Ymfm_fm_h.fm_channel_opll_registers_is4op(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF)) != 0) {
                        fm_channel_opll_registers_output_4op(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), output, rshift, clipmax);
                    } else {
                        fm_channel_opll_registers_output_2op(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), output, rshift, clipmax);
                    }
                }
            }
        }
    }

    public static void fm_engine_base_opll_registers_write(int this_, int regnum, int data) {
        final int fp = enter(16);
        final int regnum_p = fp + 0;
        st16(regnum_p, regnum);
        final int data_p = fp + 4;
        st8(data_p, data);
        int t1_ = 0;
        Ymfm_h.debug_log_fm_write_char_const_13_unsigned_short_unsigned_char(s_174dd752, regnum_p, data_p);
        // special case: writes to the mode register can impact IRQs;
        // schedule these writes to ensure ordering with timers
        if (ldu16(regnum_p) == Ymfm_opl_h.opll_registers_REG_MODE) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opll_registers.m_intf)) + 4)).call(t1_, ldu8(data_p));
            leave(fp + 16);
            return;
        }
        // for now just mark all channels as modified
        st32(this_ + fm_engine_base_opll_registers.m_modified_channels, Ymfm_fm_h.fm_engine_base_opll_registers_ALL_CHANNELS);
        // most writes are passive, consumed only when needed
        final int keyon_channel_p = fp + 8;
        final int keyon_opmask_p = fp + 12;
        if (Ymfm_opl.opll_registers_write(this_ + fm_engine_base_opll_registers.m_regs, ldu16(regnum_p), ldu8(data_p), keyon_channel_p, keyon_opmask_p) != 0) {
            // handle writes to the keyon register(s)
            if (Integer.compareUnsigned(ld32(keyon_channel_p), Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0) {
                // normal channel on/off
                fm_channel_opll_registers_keyonoff(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + ld32(keyon_channel_p) * unique_ptr_fm_channel_opll_registers.SIZEOF), ld32(keyon_opmask_p), Ymfm_fm_h.KEYON_NORMAL, ld32(keyon_channel_p));
            } else if (Integer.compareUnsigned(Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS, 9) >= 0 && ld32(keyon_channel_p) == Ymfm_fm_h.fm_registers_base_RHYTHM_CHANNEL) {
                // special case for the OPL rhythm channels
                fm_channel_opll_registers_keyonoff(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + 6 * unique_ptr_fm_channel_opll_registers.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 4, 1) != 0 ? 3 : 0, Ymfm_fm_h.KEYON_RHYTHM, 6);
                fm_channel_opll_registers_keyonoff(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + 7 * unique_ptr_fm_channel_opll_registers.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 0, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 3, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 7);
                fm_channel_opll_registers_keyonoff(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + 8 * unique_ptr_fm_channel_opll_registers.SIZEOF), Ymfm_h.bitfield(ld32(keyon_opmask_p), 2, 1) | Ymfm_h.bitfield(ld32(keyon_opmask_p), 1, 1) << 1, Ymfm_fm_h.KEYON_RHYTHM, 8);
            }
        }
        leave(fp + 16);
    }

    public static int fm_engine_base_opll_registers_status(int this_) {
        return ldu8(this_ + fm_engine_base_opll_registers.m_status) & ~Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_BUSY & ~Ymfm_opl_h.opll_registers_status_mask(this_ + fm_engine_base_opll_registers.m_regs);
    }

    public static void fm_engine_base_opll_registers_engine_timer_expired(int this_, int tnum) {
        // update status
        if (tnum == 0 && Ymfm_opl_h.opll_registers_enable_timer_a(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opll_registers_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_TIMERA), 0);
        } else if (tnum == 1 && Ymfm_opl_h.opll_registers_enable_timer_b(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opll_registers_set_reset_status(this_, ldu8(Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_TIMERB), 0);
        }
        // if timer A fired in CSM mode, trigger CSM on all relevant channels
        if (tnum == 0 && Ymfm_opl_h.opll_registers_csm(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
            for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
                if (Ymfm_h.bitfield(Ymfm_opl_h.opll_registers_CSM_TRIGGER_MASK, chnum, 1) != 0) {
                    fm_channel_opll_registers_keyonoff(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), 0xf, Ymfm_fm_h.KEYON_CSM, chnum);
                    st32(this_ + fm_engine_base_opll_registers.m_modified_channels, ld32(this_ + fm_engine_base_opll_registers.m_modified_channels) | 1 << chnum);
                }
            }
        }
        // reset
        st8(this_ + fm_engine_base_opll_registers.m_timer_running + tnum, 0);
        fm_engine_base_opll_registers_update_timer(this_, tnum, 1, 0);
    }

    public static void fm_engine_base_opll_registers_engine_check_interrupts(int this_) {
        int t1_ = 0;
        // update the state
        int old_state = ldu8(this_ + fm_engine_base_opll_registers.m_irq_state);
        st8(this_ + fm_engine_base_opll_registers.m_irq_state, (ldu8(this_ + fm_engine_base_opll_registers.m_status) & ldu8(this_ + fm_engine_base_opll_registers.m_irq_mask) & ~Ymfm_opl_h.opll_registers_status_mask(this_ + fm_engine_base_opll_registers.m_regs)) != 0 ? 1 : 0);
        // set the IRQ status bit
        if (ldu8(this_ + fm_engine_base_opll_registers.m_irq_state) != 0) {
            st8(this_ + fm_engine_base_opll_registers.m_status, ldu8(this_ + fm_engine_base_opll_registers.m_status) | Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_IRQ);
        } else {
            st8(this_ + fm_engine_base_opll_registers.m_status, ldu8(this_ + fm_engine_base_opll_registers.m_status) & ~Ymfm_fm_h.fm_engine_base_opll_registers_STATUS_IRQ);
        }
        // if changed, signal the new state
        if (old_state != ldu8(this_ + fm_engine_base_opll_registers.m_irq_state)) {
            Fn.V_II(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opll_registers.m_intf)) + 24)).call(t1_, ldu8(this_ + fm_engine_base_opll_registers.m_irq_state) != 0 ? 1 : 0);
        }
    }

    public static void fm_engine_base_opll_registers_engine_mode_write(int this_, int data) {
        final int fp = enter(16);
        // mark all channels as modified
        st32(this_ + fm_engine_base_opll_registers.m_modified_channels, Ymfm_fm_h.fm_engine_base_opll_registers_ALL_CHANNELS);
        // actually write the mode register now
        final int dummy1_p = fp + 0;
        final int dummy2_p = fp + 4;
        Ymfm_opl.opll_registers_write(this_ + fm_engine_base_opll_registers.m_regs, Ymfm_opl_h.opll_registers_REG_MODE & 0xffff, data, dummy1_p, dummy2_p);
        // reset IRQ status -- when written, all other bits are ignored
        // QUESTION: should this maybe just reset the IRQ bit and not all the bits?
        // That is, check_interrupts would only set, this would only clear?
        if (Ymfm_opl_h.opll_registers_irq_reset(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
            Ymfm_fm_h.fm_engine_base_opll_registers_set_reset_status(this_, 0, 0x78);
        } else {
            // reset timer status
            int reset_mask = 0;
            if (Ymfm_opl_h.opll_registers_reset_timer_b(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opll_registers_STATUS_TIMERB);
            }
            if (Ymfm_opl_h.opll_registers_reset_timer_a(this_ + fm_engine_base_opll_registers.m_regs) != 0) {
                reset_mask = reset_mask | ldu8(Ymfm_opl_h.opll_registers_STATUS_TIMERA);
            }
            Ymfm_fm_h.fm_engine_base_opll_registers_set_reset_status(this_, 0, reset_mask);
            // load timers; note that timer B gets a small negative adjustment because
            // the *16 multiplier is free-running, so the first tick of the clock
            // is a bit shorter
            fm_engine_base_opll_registers_update_timer(this_, 1, Ymfm_opl_h.opll_registers_load_timer_b(this_ + fm_engine_base_opll_registers.m_regs), -(ldu8(this_ + fm_engine_base_opll_registers.m_total_clocks) & 15));
            fm_engine_base_opll_registers_update_timer(this_, 0, Ymfm_opl_h.opll_registers_load_timer_a(this_ + fm_engine_base_opll_registers.m_regs), 0);
        }
        leave(fp + 16);
    }

    public static void fm_engine_base_opll_registers_assign_operators(int this_) {
        final int fp = enter(48);
        final int map = fp + 0;
        Ymfm_opl_h.opll_registers_operator_mapping_operator_mapping(map);
        Ymfm_opl.opll_registers_operator_map(this_ + fm_engine_base_opll_registers.m_regs, map);
        for (int chnum = 0; Integer.compareUnsigned(chnum, Ymfm_fm_h.fm_engine_base_opll_registers_CHANNELS) < 0; chnum++) {
            for (int index = 0; Integer.compareUnsigned(index, 4) < 0; index++) {
                int opnum = Ymfm_h.bitfield(ld32(map + opll_registers_operator_mapping.chan + chnum * 4), 8 * index, 8);
                Ymfm_fm_h.fm_channel_opll_registers_assign(Memory_std.unique_ptr_fm_channel_opll_registers_op_arrow(this_ + fm_engine_base_opll_registers.m_channel + chnum * unique_ptr_fm_channel_opll_registers.SIZEOF), index, opnum == 0xff ? 0 : Memory_std.unique_ptr_fm_operator_opll_registers_get(this_ + fm_engine_base_opll_registers.m_operator + opnum * unique_ptr_fm_operator_opll_registers.SIZEOF));
            }
        }
        leave(fp + 48);
    }

    public static void fm_engine_base_opll_registers_update_timer(int this_, int tnum, int enable, int delta_clocks) {
        int t1_ = 0;
        int t2_ = 0;
        // if the timer is live, but not currently enabled, set the timer
        if (enable != 0 && ldu8(this_ + fm_engine_base_opll_registers.m_timer_running + tnum) == 0) {
            // period comes from the registers, and is different for each
            int period = tnum == 0 ? 1024 - Ymfm_opl_h.opll_registers_timer_a_value(this_ + fm_engine_base_opll_registers.m_regs) : 16 * (256 - Ymfm_opl_h.opll_registers_timer_b_value(this_ + fm_engine_base_opll_registers.m_regs));
            // caller can also specify a delta to account for other effects
            period += delta_clocks;
            // reset it
            Fn.V_III(ld32(ld32(t1_ = ld32(this_ + fm_engine_base_opll_registers.m_intf)) + 12)).call(t1_, tnum, period * Ymfm_fm_h.fm_engine_base_opll_registers_OPERATORS * ldu8(this_ + fm_engine_base_opll_registers.m_clock_prescale));
            st8(this_ + fm_engine_base_opll_registers.m_timer_running + tnum, 1);
        } else if (enable == 0) {
            Fn.V_III(ld32(ld32(t2_ = ld32(this_ + fm_engine_base_opll_registers.m_intf)) + 12)).call(t2_, tnum, -1);
            st8(this_ + fm_engine_base_opll_registers.m_timer_running + tnum, 0);
        }
    }

    /**
     * GLOBAL TABLE LOOKUPS
     * abs_sin_attenuation - given a sin (phase) input
     * where the range 0-2*PI is mapped onto 10 bits,
     * return the absolute value of sin(input),
     * logarithmically-adjusted and treated as an
     * attenuation value, in 4.8 fixed point format
     */
    public static int abs_sin_attenuation(int input) {
        // the values here are stored as 4.8 logarithmic values for 1/4 phase
        // this matches the internal format of the OPN chip, extracted from the die
        // if the top bit is set, we're in the second half of the curve
        // which is a mirror image, so invert the index
        if (Ymfm_h.bitfield(input, 8, 1) != 0) {
            input = ~input;
        }
        // return the value from the table
        return ldu16(abs_sin_attenuation_s_sin_table + (input & 0xff) * 2);
    }

    /**
     * attenuation_to_volume - given a 5.8 fixed point
     * logarithmic attenuation value, return a 13-bit
     * linear volume
     */
    public static int attenuation_to_volume(int input) {
        // the values here are 10-bit mantissas with an implied leading bit
        // this matches the internal format of the OPN chip, extracted from the die
        // as a nod to performance, the implicit 0x400 bit is pre-incorporated, and
        // the values are left-shifted by 2 so that a simple right shift is all that
        // is needed; also the order is reversed to save a NOT on the input
        // look up the fractional part, then shift by the whole
        return ldu16(attenuation_to_volume_s_power_table + (input & 0xff) * 2) >> (input >>> 8);
    }

    /**
     * attenuation_increment - given a 6-bit ADSR
     * rate value and a 3-bit stepping index,
     * return a 4-bit increment to the attenutaion
     * for this step (or for the attack case, the
     * fractional scale factor to decrease by)
     */
    public static int attenuation_increment(int rate, int index) {
        return Ymfm_h.bitfield(ld32(attenuation_increment_s_increment_table + rate * 4), 4 * index, 4);
    }

    /**
     * detune_adjustment - given a 5-bit key code
     * value and a 3-bit detune parameter, return a
     * 6-bit signed phase displacement; this table
     * has been verified against Nuked's equations,
     * but the equations are rather complicated, so
     * we'll keep the simplicity of the table
     */
    public static int detune_adjustment(int detune, int keycode) {
        int result = ldu8(detune_adjustment_s_detune_adjustment + keycode * 4 + (detune & 3));
        return Ymfm_h.bitfield(detune, 2, 1) != 0 ? -result : result;
    }

    /**
     * opm_key_code_to_phase_step - converts an
     * OPM concatenated block (3 bits), keycode
     * (4 bits) and key fraction (6 bits) to a 0.10
     * phase step, after applying the given delta;
     * this applies to OPM and OPZ, so it lives here
     * in a central location
     */
    public static int opm_key_code_to_phase_step(int block_freq, int delta) {
        // The phase step is essentially the fnum in OPN-speak. To compute this table,
        // we used the standard formula for computing the frequency of a note, and
        // then converted that frequency to fnum using the formula documented in the
        // YM2608 manual.
        // However, the YM2608 manual describes everything in terms of a nominal 8MHz
        // clock, which produces an FM clock of:
        // 8000000 / 24(operators) / 6(prescale) = 55555Hz FM clock
        // Whereas the descriptions for the YM2151 use a nominal 3.579545MHz clock:
        // 3579545 / 32(operators) / 2(prescale) = 55930Hz FM clock
        // To correct for this, the YM2608 formula was adjusted to use a clock of
        // 8053920Hz, giving this equation for the fnum:
        // fnum = (double(144) * freq * (1 << 20)) / double(8053920) / 4;
        // Unfortunately, the computed table differs in a few spots from the data
        // verified from an actual chip. The table below comes from David Viens'
        // analysis, used with his permission.
        // extract the block (octave) first
        int block = Ymfm_h.bitfield(block_freq, 10, 3);
        // the keycode (bits 6-9) is "gappy", mapping 12 values over 16 in each
        // octave; to correct for this, we multiply the 4-bit value by 3/4 (or
        // rather subtract 1/4); note that a (invalid) value of 15 will bleed into
        // the next octave -- this is confirmed
        int adjusted_code = Ymfm_h.bitfield(block_freq, 6, 4) - Ymfm_h.bitfield(block_freq, 8, 2);
        // now re-insert the 6-bit fraction
        int eff_freq = adjusted_code << 6 | Ymfm_h.bitfield(block_freq, 0, 6);
        // now that the gaps are removed, add the delta
        eff_freq += delta;
        // handle over/underflow by adjusting the block:
        if (Integer.compareUnsigned(eff_freq, 768) >= 0) {
            // minimum delta is -512 (PM), so we can only underflow by 1 octave
            if (eff_freq < 0) {
                eff_freq += 768;
                if (block-- == 0) {
                    return ld32(opm_key_code_to_phase_step_s_phase_step) >>> 7;
                }
            } else {
                eff_freq -= 768;
                if (eff_freq >= 768) {
                    block++;
                    eff_freq -= 768;
                }
                if (Integer.compareUnsigned(block++, 7) >= 0) {
                    return ld32(opm_key_code_to_phase_step_s_phase_step + 3068);
                }
            }
        }
        // look up the phase shift for the key code, then shift by octave
        return ld32(opm_key_code_to_phase_step_s_phase_step + eff_freq * 4) >>> (block ^ 7);
    }

    /**
     * opn_lfo_pm_phase_adjustment - given the 7 most
     * significant frequency number bits, plus a 3-bit
     * PM depth value and a signed 5-bit raw PM value,
     * return a signed PM adjustment to the frequency;
     * algorithm written to match Nuked behavior
     */
    public static int opn_lfo_pm_phase_adjustment(int fnum_bits, int pm_sensitivity, int lfo_raw_pm) {
        // this table encodes 2 shift values to apply to the top 7 bits
        // of fnum; it is effectively a cheap multiply by a constant
        // value containing 0-2 bits
        // look up the relevant shifts
        int abs_pm = lfo_raw_pm < 0 ? -lfo_raw_pm : lfo_raw_pm;
        int shifts = ldu8(opn_lfo_pm_phase_adjustment_s_lfo_pm_shifts + pm_sensitivity * 8 + Ymfm_h.bitfield(abs_pm, 0, 3));
        // compute the adjustment
        int adjust = (fnum_bits >>> Ymfm_h.bitfield(shifts, 0, 4)) + (fnum_bits >>> Ymfm_h.bitfield(shifts, 4, 4));
        if (Integer.compareUnsigned(pm_sensitivity, 5) > 0) {
            adjust <<= pm_sensitivity - 5;
        }
        adjust >>= 2;
        // every 16 cycles it inverts sign
        return lfo_raw_pm < 0 ? -adjust : adjust;
    }
}
