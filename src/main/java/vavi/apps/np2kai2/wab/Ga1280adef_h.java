// ported from np2kai: wab/ga1280adef.h

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.struct.GA1280A_STATE;
import vavi.apps.np2kai2.struct.ModeRefreshEntry;
import vavi.apps.np2kai2.struct.StreamState;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ga1280adef.h
 */
@SuppressWarnings("unused")
public final class Ga1280adef_h {

    private Ga1280adef_h() {}

    public static final int DEFAULT_GAPORT = 216;
    public static final int GA1280_MAX_VISIBLE_WIDTH = 1600;
    public static final int GA1280_MAX_VISIBLE_HEIGHT = 1024;
    public static final int GA1280_MAX_PIXEL_MAP_WIDTH = 2048;
    public static final int GA1280_MAX_PIXEL_MAP_HEIGHT = 2048;
    public static final int DEFAULT_WIDTH = 640;
    public static final int DEFAULT_HEIGHT = 480;
    public static final int FULL_COLOR_WIDTH = 512;
    public static final int FULL_COLOR_HEIGHT = 480;
    public static final int CURSOR_MASK_BYTES = 128;
    public static final int CURSOR_PATTERN_BYTES = 256;
    public static final int TILE_PATTERN_WORDS = 8;
    public static final int ROP_PATTERN_ROWS = 8;
    public static final int GA1280_VRAM_BYTES = 2097152;
    public static final int SELECTOR_INDEX = 0;
    public static final int SELECTOR_SRW = 1;
    public static final int SELECTOR_SRR = 2;
    public static final int SELECTOR_WPM = 3;
    public static final int SELECTOR_WBM = 5;
    public static final int SELECTOR_PRS = 6;
    public static final int SELECTOR_RPE = 7;
    public static final int SELECTOR_COL = 9;
    public static final int SELECTOR_TILE = 11;
    public static final int SELECTOR_ROT = 13;
    public static final int SELECTOR_MOD = 14;
    public static final int SELECTOR_UNKNOWN_0F = 15;
    public static final int SELECTOR_FCOL = 16;
    public static final int SELECTOR_BCOL_PMW = 18;
    public static final int SELECTOR_PMH = 19;
    public static final int SELECTOR_MIX = 20;
    public static final int SELECTOR_CWB_UNKNOWN = 21;
    public static final int SELECTOR_WBA1 = 22;
    public static final int SELECTOR_WBA2 = 23;
    public static final int SELECTOR_VDAC_ARW_RS = 24;
    public static final int SELECTOR_VDAC_ARR = 25;
    public static final int SELECTOR_VDAC_CPR = 26;
    public static final int SELECTOR_VDAC_MSK = 27;
    public static final int SELECTOR_SYSTEM_PDT = 28;
    public static final int SELECTOR_STATUS_SSV = 29;
    public static final int SELECTOR_CRTC_POP1 = 30;
    public static final int SELECTOR_CRTC_POP2 = 31;
    public static final int OFFSET_BASE = 0;
    public static final int OFFSET_BASE_PLUS_ONE = 1;
    public static final int OFFSET_PLUS_TWO = 2;
    public static final int OFFSET_PLUS_THREE = 3;
    public static final int FIXED_WINDOW_PORT = 5632;
    public static final int COMPATIBILITY_MAPPED_REGISTER_BASE_OFFSET = 7936;
    public static final int COMPATIBILITY_MAPPED_REGISTER_PLUS_TWO_OFFSET = 8000;
    public static final int MAPPED_REGISTER_APERTURE_BYTES = 64;
    public static final int WBA_LOW_BYTE_SEGMENT_MASK = 254;
    public static final int CONVENTIONAL_WINDOW_BASE = 786432;
    public static final int CONVENTIONAL_WINDOW_BYTES = 196608;
    public static final int FLAT_APERTURE_BASE = 15728640;
    public static final int FLAT_APERTURE_BYTES = 65536;
    public static final int CRTC_INDEX_HORIZONTAL_TOTAL = 0;
    public static final int CRTC_INDEX_VERTICAL_TOTAL = 16;
    public static final int CRTC_INDEX_VERTICAL_DISPLAY_END = 18;
    public static final int CRTC_INDEX_VSYNC_STATUS = 31;
    public static final int CRTC_INDEX_GA1280_VSYNC_STATUS = 63;
    public static final int CRTC_INDEX_DISPLAY_START_LOW = 48;
    public static final int CRTC_INDEX_DISPLAY_START_MID = 49;
    public static final int CRTC_INDEX_DISPLAY_START_HIGH = 50;
    public static final int CRTC_BIT_VSYNC_ACTIVE = 2;
    public static final int CRTC_BIT_GA1280_VSYNC_ACTIVE = 1024;
    public static final int HOST_WRITE_PIXEL_MASK_MODE = 1;
    public static final int HOST_WRITE_ROTATE_WORD_MODE = 2;
    public static final int HOST_WRITE_COLOR_EXPAND_MODE = 4;
    public static final int OPCODE_SOLID_RECTANGLE = 28648;
    public static final int OPCODE_ROP_SOLID_RECTANGLE_FOREGROUND = 19176;
    public static final int OPCODE_ROP_SOLID_RECTANGLE_ALTERNATE = 17144;
    public static final int OPCODE_HGA_ROP_SOLID_RECTANGLE_FOREGROUND = 27368;
    public static final int OPCODE_ROP_RECTANGLE_FOREGROUND = 27176;
    public static final int OPCODE_DSTPHASE_ROP_RECTANGLE_FOREGROUND = 18984;
    public static final int OPCODE_SOLID_RECTANGLE_SOURCE = 20456;
    public static final int OPCODE_SOLID_RECTANGLE_ALTERNATE = 20472;
    public static final int OPCODE_HOST_COLOR_EXPAND = 2760;
    public static final int OPCODE_TILED_RECTANGLE = 20712;
    public static final int OPCODE_IMAGE_RESTORE = 17896;
    public static final int OPCODE_HGA_ROP_IMAGE_RESTORE = 17704;
    public static final int OPCODE_PATTERN_EXPAND_RECTANGLE = 18056;
    public static final int OPCODE_OPAQUE_PATTERN_EXPAND_RECTANGLE = 19080;
    public static final int OPCODE_PIXEL_READ = 8424;
    public static final int OPCODE_HGA_COPY_RECTANGLE_BASE = 24616;
    public static final int OPCODE_HGA_COPY_RECTANGLE_ALT_BASE = 24584;
    public static final int OPCODE_COPY_RECTANGLE_BASE = 24808;
    public static final int OPCODE_SOLID_LINE_BASE = 8168;
    public static final int OPCODE_STYLED_LINE_BASE = 4936;
    public static final int OPCODE_ROP_LINE_BASE = 6728;
    public static final int OPCODE_HGA_ROP_LINE_BASE = 6744;
    public static final int DIRECTION_Y_MAJOR = 1;
    public static final int DIRECTION_DESCENDING_Y = 2;
    public static final int DIRECTION_DESCENDING_X = 4;
    public static final int NORMAL_WRITE_BIT = 4096;
    public static final int MIX_XOR = 6;
    public static final int MIX_DESTINATION = 10;
    public static final int MIX_SOURCE = 12;
    public static final int CLIP_CONTROL_ENABLE = 1;
    public static final int CLIP_CONTROL_OUTSIDE = 2;
    public static final int POP1_SCANLINE_PIXEL_READ = 12288;
    public static final int INDEXED_IMAGE_RESTORE_ROW_ALIGNMENT = 4;
    public static final int DIRECT_COLOR16_IMAGE_RESTORE_ROW_ALIGNMENT = 2;
    public static final int PIXEL_READ_WORD_WIDTH = 16;
    public static final int TILE_WIDTH = 8;
    public static final int TILE_HEIGHT = 8;
    public static final int PLANE_INDEXED8 = 0;
    public static final int PLANE_DIRECTCOLOR16 = 1;
    public static final int PLANE_FULLCOLOR24 = 2;
    public static final int WINSIZE_DISABLED = 0;
    public static final int WINSIZE_16K = 1;
    public static final int WINSIZE_32K = 2;
    public static final int WINSIZE_64K = 3;
    public static final int WINSIZE_128K = 4;
    public static final int STREAM_INACTIVE = 0;
    public static final int STREAM_IMAGE_RESTORE = 1;
    public static final int STREAM_PIXEL_READ = 2;
    public static final int STREAM_PATTERN_EXPAND = 3;
    public static final int PIXEL_MIX_SOURCE = 0;
    public static final int PIXEL_MIX_XOR = 1;

    public static final int ID_STREAM = alloc(16, 4);
    public static final int MODE_REFRESH_TABLE = alloc(19 * ModeRefreshEntry.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(ID_STREAM, '.', 'O', ' ', 'D', 'A', 'T', 'A', ' ', 'D', 'E', 'V', 'I', 'C', 'E', ' ', 'I');
        st16(MODE_REFRESH_TABLE + ModeRefreshEntry.h, 0x009D);
        st16(MODE_REFRESH_TABLE + ModeRefreshEntry.v, 0x032E);
        st32(MODE_REFRESH_TABLE + ModeRefreshEntry.hz, 86);
        st16(MODE_REFRESH_TABLE + 1 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0063);
        st16(MODE_REFRESH_TABLE + 1 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x020B);
        st32(MODE_REFRESH_TABLE + 1 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 60);
        st16(MODE_REFRESH_TABLE + 2 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0069);
        st16(MODE_REFRESH_TABLE + 2 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x01B6);
        st32(MODE_REFRESH_TABLE + 2 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 56);
        st16(MODE_REFRESH_TABLE + 3 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x007F);
        st16(MODE_REFRESH_TABLE + 3 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x026F);
        st32(MODE_REFRESH_TABLE + 3 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 56);
        st16(MODE_REFRESH_TABLE + 4 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00A7);
        st16(MODE_REFRESH_TABLE + 4 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x0324);
        st32(MODE_REFRESH_TABLE + 4 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 60);
        st16(MODE_REFRESH_TABLE + 5 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00A5);
        st16(MODE_REFRESH_TABLE + 5 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x0324);
        st32(MODE_REFRESH_TABLE + 5 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 70);
        st16(MODE_REFRESH_TABLE + 6 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00A6);
        st16(MODE_REFRESH_TABLE + 6 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x0332);
        st32(MODE_REFRESH_TABLE + 6 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 80);
        st16(MODE_REFRESH_TABLE + 7 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0082);
        st16(MODE_REFRESH_TABLE + 7 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x0298);
        st32(MODE_REFRESH_TABLE + 7 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 72);
        st16(MODE_REFRESH_TABLE + 8 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0067);
        st16(MODE_REFRESH_TABLE + 8 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x0206);
        st32(MODE_REFRESH_TABLE + 8 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 72);
        st16(MODE_REFRESH_TABLE + 9 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00CA);
        st16(MODE_REFRESH_TABLE + 9 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x03F6);
        st32(MODE_REFRESH_TABLE + 9 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 60);
        st16(MODE_REFRESH_TABLE + 10 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00CC);
        st16(MODE_REFRESH_TABLE + 10 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x03DC);
        st32(MODE_REFRESH_TABLE + 10 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 66);
        st16(MODE_REFRESH_TABLE + 11 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0067);
        st16(MODE_REFRESH_TABLE + 11 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x01EE);
        st32(MODE_REFRESH_TABLE + 11 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 51);
        st16(MODE_REFRESH_TABLE + 12 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0087);
        st16(MODE_REFRESH_TABLE + 12 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x01EE);
        st32(MODE_REFRESH_TABLE + 12 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 52);
        st16(MODE_REFRESH_TABLE + 13 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0079);
        st16(MODE_REFRESH_TABLE + 13 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x01EE);
        st32(MODE_REFRESH_TABLE + 13 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 52);
        st16(MODE_REFRESH_TABLE + 14 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00D1);
        st16(MODE_REFRESH_TABLE + 14 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x042B);
        st32(MODE_REFRESH_TABLE + 14 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 60);
        st16(MODE_REFRESH_TABLE + 15 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x008C);
        st16(MODE_REFRESH_TABLE + 15 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x0236);
        st32(MODE_REFRESH_TABLE + 15 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 56);
        st16(MODE_REFRESH_TABLE + 16 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0106);
        st16(MODE_REFRESH_TABLE + 16 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x046C);
        st32(MODE_REFRESH_TABLE + 16 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 90);
        st16(MODE_REFRESH_TABLE + 17 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x00A6);
        st16(MODE_REFRESH_TABLE + 17 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x020B);
        st32(MODE_REFRESH_TABLE + 17 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 60);
        st16(MODE_REFRESH_TABLE + 18 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.h, 0x0100);
        st16(MODE_REFRESH_TABLE + 18 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.v, 0x041D);
        st32(MODE_REFRESH_TABLE + 18 * ModeRefreshEntry.SIZEOF + ModeRefreshEntry.hz, 60);
    }

    public static void ImageRestoreState_ImageRestoreState(int this_) {
    }

    public static int ImageRestoreState_ImageRestoreState_new(int this_) {
        ImageRestoreState_ImageRestoreState(this_);
        return this_;
    }

    public static void PixelReadState_PixelReadState(int this_) {
    }

    public static int PixelReadState_PixelReadState_new(int this_) {
        PixelReadState_PixelReadState(this_);
        return this_;
    }

    public static void PatternExpandState_PatternExpandState(int this_) {
    }

    public static int PatternExpandState_PatternExpandState_new(int this_) {
        PatternExpandState_PatternExpandState(this_);
        return this_;
    }

    public static void StreamState_StreamState(int this_) {
        ImageRestoreState_ImageRestoreState(this_ + StreamState.image);
        PixelReadState_PixelReadState(this_ + StreamState.pixel);
        PatternExpandState_PatternExpandState(this_ + StreamState.pattern);
    }

    public static int StreamState_StreamState_new(int this_) {
        StreamState_StreamState(this_);
        return this_;
    }

    public static void GA1280A_STATE_unnamed(int this_) {
    }

    public static int GA1280A_STATE_unnamed_new(int this_) {
        GA1280A_STATE_unnamed(this_);
        return this_;
    }

    public static void GA1280A_STATE_GA1280A_STATE(int this_) {
        GA1280A_STATE_unnamed(this_ + GA1280A_STATE.cursor);
        StreamState_StreamState(this_ + GA1280A_STATE.stream);
    }

    public static int GA1280A_STATE_GA1280A_STATE_new(int this_) {
        GA1280A_STATE_GA1280A_STATE(this_);
        return this_;
    }

    public static void GA1280A_MMIOCache_GA1280A_MMIOCache(int this_) {
    }

    public static int GA1280A_MMIOCache_GA1280A_MMIOCache_new(int this_) {
        GA1280A_MMIOCache_GA1280A_MMIOCache(this_);
        return this_;
    }
}
