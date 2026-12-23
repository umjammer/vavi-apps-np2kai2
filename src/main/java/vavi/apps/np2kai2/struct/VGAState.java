// ported from np2kai: wab/vga_int.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct VGAState
 */
public final class VGAState {

    private VGAState() {}

    public static final int SIZEOF = 67112;

    /** u8* */
    public static final int vram_ptr = 0;
    /** u32 */
    public static final int vram_offset = 4;
    /** u32 */
    public static final int vram_size = 8;
    /** u32 */
    public static final int lfb_addr = 12;
    /** u32 */
    public static final int lfb_end = 16;
    /** u32 */
    public static final int map_addr = 20;
    /** u32 */
    public static final int map_end = 24;
    /** u32 */
    public static final int lfb_vram_mapped = 28;
    /** u32 */
    public static final int bios_offset = 32;
    /** u32 */
    public static final int bios_size = 36;
    /** s32 */
    public static final int it_shift = 40;
    /** u32 */
    public static final int latch = 44;
    /** u8 */
    public static final int sr_index = 48;
    /** u8[256] */
    public static final int sr = 49;
    /** u8 */
    public static final int gr_index = 305;
    /** u8[256] */
    public static final int gr = 306;
    /** u8 */
    public static final int ar_index = 562;
    /** u8[21] */
    public static final int ar = 563;
    /** s32 */
    public static final int ar_flip_flop = 584;
    /** u8 */
    public static final int cr_index = 588;
    /** u8[256] */
    public static final int cr = 589;
    /** u8 */
    public static final int msr = 845;
    /** u8 */
    public static final int fcr = 846;
    /** u8 */
    public static final int st00 = 847;
    /** u8 */
    public static final int st01 = 848;
    /** u8 */
    public static final int dac_state = 849;
    /** u8 */
    public static final int dac_sub_index = 850;
    /** u8 */
    public static final int dac_read_index = 851;
    /** u8 */
    public static final int dac_write_index = 852;
    /** u8[3] */
    public static final int dac_cache = 853;
    /** s32 */
    public static final int dac_8bit = 856;
    /** u8[768] */
    public static final int palette = 860;
    /** s32 */
    public static final int bank_offset = 1628;
    /** s32 */
    public static final int vga_io_memory = 1632;
    /** fn* */
    public static final int get_bpp = 1636;
    /** fn* */
    public static final int get_offsets = 1640;
    /** fn* */
    public static final int get_resolution = 1644;
    /** u16 */
    public static final int vbe_index = 1648;
    /** u16[10] */
    public static final int vbe_regs = 1650;
    /** u32 */
    public static final int vbe_start_addr = 1672;
    /** u32 */
    public static final int vbe_line_offset = 1676;
    /** u32 */
    public static final int vbe_bank_mask = 1680;
    /** struct DisplayState* */
    public static final int ds = 1684;
    /** u32[2] */
    public static final int font_offsets = 1688;
    /** s32 */
    public static final int graphic_mode = 1696;
    /** u8 */
    public static final int shift_control = 1700;
    /** u8 */
    public static final int double_scan = 1701;
    /** u32 */
    public static final int line_offset = 1704;
    /** u32 */
    public static final int line_compare = 1708;
    /** u32 */
    public static final int start_addr = 1712;
    /** u32 */
    public static final int plane_updated = 1716;
    /** u32 */
    public static final int last_line_offset = 1720;
    /** u8 */
    public static final int last_cw = 1724;
    /** u8 */
    public static final int last_ch = 1725;
    /** u32 */
    public static final int last_width = 1728;
    /** u32 */
    public static final int last_height = 1732;
    /** u32 */
    public static final int last_scr_width = 1736;
    /** u32 */
    public static final int last_scr_height = 1740;
    /** u32 */
    public static final int last_depth = 1744;
    /** u8 */
    public static final int cursor_start = 1748;
    /** u8 */
    public static final int cursor_end = 1749;
    /** u32 */
    public static final int cursor_offset = 1752;
    /** fn* */
    public static final int rgb_to_pixel = 1756;
    /** fn* */
    public static final int update = 1760;
    /** fn* */
    public static final int invalidate = 1764;
    /** fn* */
    public static final int screen_dump = 1768;
    /** fn* */
    public static final int text_update = 1772;
    /** u32[64] */
    public static final int invalidated_y_table = 1776;
    /** fn* */
    public static final int cursor_invalidate = 2032;
    /** fn* */
    public static final int cursor_draw_line = 2036;
    /** u32[256] */
    public static final int last_palette = 2040;
    /** u32[16000] */
    public static final int last_ch_attr = 3064;
    /** fn* */
    public static final int retrace = 67064;
    /** fn* */
    public static final int update_retrace_info = 67068;
    /** struct vga_retrace */
    public static final int retrace_info = 67072;
}
