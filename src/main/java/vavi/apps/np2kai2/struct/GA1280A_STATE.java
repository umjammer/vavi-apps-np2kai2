// ported from np2kai: wab/ga1280adef.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct GA1280A_STATE
 */
public final class GA1280A_STATE {

    private GA1280A_STATE() {}

    public static final int SIZEOF = 2098792;

    /** u16 */
    public static final int gaport = 0;
    /** u8 */
    public static final int id_stream_cursor = 2;
    /** u16 */
    public static final int index = 4;
    /** u16 */
    public static final int srw = 6;
    /** u16 */
    public static final int srr = 8;
    /** u16 */
    public static final int wpm = 10;
    /** u16 */
    public static final int wbm = 12;
    /** u8 */
    public static final int prs = 14;
    /** u8 */
    public static final int prs_high = 15;
    /** u8 */
    public static final int rpe = 16;
    /** u8 */
    public static final int rpe_high = 17;
    /** u16 */
    public static final int col = 18;
    /** u16 */
    public static final int tile = 20;
    /** u16[8] */
    public static final int tile_pattern = 22;
    /** u8 */
    public static final int tile_pattern_count = 38;
    /** u8 */
    public static final int tile_write_index = 39;
    /** u8 */
    public static final int tile_read_index = 40;
    /** u8[8] */
    public static final int rop_pattern = 41;
    /** u8 */
    public static final int rop_pattern_index = 49;
    /** u8 */
    public static final int rot = 50;
    /** u8 */
    public static final int rot_high = 51;
    /** u8 */
    public static final int mod1 = 52;
    /** u8 */
    public static final int mod2 = 53;
    /** u16 */
    public static final int fcol = 54;
    /** u16 */
    public static final int bcol = 56;
    /** u8 */
    public static final int fmix = 58;
    /** u8 */
    public static final int bmix = 59;
    /** u16 */
    public static final int cwb = 60;
    /** u16 */
    public static final int clip_sx = 62;
    /** u16 */
    public static final int clip_sy = 64;
    /** u16 */
    public static final int clip_ex = 66;
    /** u16 */
    public static final int clip_ey = 68;
    /** bool */
    public static final int clip_enabled = 70;
    /** bool */
    public static final int clip_outside = 71;
    /** u16 */
    public static final int wba1 = 72;
    /** u32 */
    public static final int last_wba1_window_size = 76;
    /** u16 */
    public static final int wba2 = 80;
    /** u8 */
    public static final int palette_index_write = 82;
    /** u8 */
    public static final int palette_index_read = 83;
    /** u8 */
    public static final int palette_rgb_phase = 84;
    /** u8[3][256] */
    public static final int palette = 85;
    /** u8 */
    public static final int vdac_mask = 853;
    /** u8 */
    public static final int vdac_rs = 854;
    /** u8 */
    public static final int cursor_color_index = 855;
    /** u8 */
    public static final int cursor_color_rgb_phase = 856;
    /** u8[3][2] */
    public static final int cursor_colors = 857;
    /** u16 */
    public static final int cursor_pattern_index = 864;
    /** struct  */
    public static final int cursor = 866;
    /** u16 */
    public static final int cursor_x = 1122;
    /** u16 */
    public static final int cursor_y = 1124;
    /** bool */
    public static final int cursor_visible = 1126;
    /** u16 */
    public static final int system_register = 1128;
    /** u8 */
    public static final int system_auxiliary_register = 1130;
    /** u8 */
    public static final int crtc_index = 1131;
    /** u16[128] */
    public static final int crtc_registers = 1132;
    /** u32 */
    public static final int active_width = 1388;
    /** u32 */
    public static final int active_height = 1392;
    /** u32 */
    public static final int plane_mode = 1396;
    /** u8[2097152] */
    public static final int vram = 1400;
    /** u16 */
    public static final int errs = 2098552;
    /** u16 */
    public static final int k1 = 2098554;
    /** u16 */
    public static final int k2 = 2098556;
    /** u16 */
    public static final int opd1 = 2098558;
    /** u16 */
    public static final int opd2 = 2098560;
    /** u16 */
    public static final int lins = 2098562;
    /** u16 */
    public static final int srcx = 2098564;
    /** u16 */
    public static final int srcy = 2098566;
    /** u16 */
    public static final int dstx = 2098568;
    /** u16 */
    public static final int dsty = 2098570;
    /** u16 */
    public static final int pmw = 2098572;
    /** u16 */
    public static final int pmh = 2098574;
    /** u16 */
    public static final int pdt = 2098576;
    /** u16[4] */
    public static final int pdt_latch = 2098578;
    /** u8 */
    public static final int pdt_read_phase = 2098586;
    /** u8 */
    public static final int pdt_write_low = 2098587;
    /** bool */
    public static final int pdt_write_low_valid = 2098588;
    /** bool */
    public static final int indexed8_high_color_mode = 2098589;
    /** u16 */
    public static final int ssv = 2098590;
    /** u8 */
    public static final int status_control = 2098592;
    /** u16 */
    public static final int pop1 = 2098594;
    /** u16 */
    public static final int pop2 = 2098596;
    /** u16 */
    public static final int unknown_sel_0f_off0 = 2098598;
    /** u16 */
    public static final int unknown_sel_14_off2 = 2098600;
    /** u8 */
    public static final int unknown_sel_15_off2 = 2098602;
    /** u64 */
    public static final int register_write_count = 2098608;
    /** u64 */
    public static final int wba1_write_count = 2098616;
    /** u64 */
    public static final int crtc_write_count = 2098624;
    /** u64 */
    public static final int ramdac_write_count = 2098632;
    /** u64 */
    public static final int host_window_write_count = 2098640;
    /** u64 */
    public static final int flat_aperture_write_count = 2098648;
    /** u64 */
    public static final int reset_unknown_write_count = 2098656;
    /** u64 */
    public static final int unknown_command_warning_count = 2098664;
    /** u64 */
    public static final int unknown_mix_warning_count = 2098672;
    /** bool */
    public static final int vsync_active = 2098680;
    /** u8 */
    public static final int full_color_helper_step = 2098681;
    /** struct StreamState */
    public static final int stream = 2098684;
}
