// ported from np2kai: sound/mamebsd/ymfm_adpcm.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.struct.adpcm_a_engine;
import vavi.apps.np2kai2.struct.adpcm_a_registers;
import vavi.apps.np2kai2.struct.adpcm_b_channel;
import vavi.apps.np2kai2.struct.adpcm_b_engine;
import vavi.apps.np2kai2.struct.adpcm_b_registers;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_adpcm.h
 */
@SuppressWarnings("unused")
public final class Ymfm_adpcm_h {

    private Ymfm_adpcm_h() {}

    /**
     * constants
     */
    public static final int adpcm_a_registers_OUTPUTS = 2;
    public static final int adpcm_a_registers_CHANNELS = 6;
    public static final int adpcm_a_registers_REGISTERS = st32a(alloc(4, 4), 0x30);
    public static final int adpcm_a_registers_ALL_CHANNELS = (1 << adpcm_a_registers_CHANNELS) - 1;
    public static final int adpcm_a_engine_CHANNELS = adpcm_a_registers_CHANNELS;
    /**
     * constants
     */
    public static final int adpcm_b_registers_REGISTERS = st32a(alloc(4, 4), 0x11);
    public static final int adpcm_b_channel_STEP_MIN = 127;
    public static final int adpcm_b_channel_STEP_MAX = 24576;
    public static final int adpcm_b_channel_STATUS_EOS = 0x01;
    public static final int adpcm_b_channel_STATUS_BRDY = 0x02;
    public static final int adpcm_b_channel_STATUS_PLAYING = 0x04;

    /**
     * constructor
     */
    public static void adpcm_a_registers_adpcm_a_registers(int this_) {
    }

    public static int adpcm_a_registers_adpcm_a_registers_new(int this_) {
        adpcm_a_registers_adpcm_a_registers(this_);
        return this_;
    }

    /**
     * map channel number to register offset
     */
    public static int adpcm_a_registers_channel_offset(int chnum) {
        return chnum;
    }

    /**
     * direct read/write access
     */
    public static void adpcm_a_registers_write(int this_, int index, int data) {
        st8(this_ + adpcm_a_registers.m_regdata + index, data);
    }

    /**
     * system-wide registers
     */
    public static int adpcm_a_registers_dump(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_a_registers.m_regdata), 7, 1);
    }

    public static int adpcm_a_registers_dump_mask(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_a_registers.m_regdata), 0, 6);
    }

    public static int adpcm_a_registers_total_level(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_a_registers.m_regdata + 0x01), 0, 6);
    }

    public static int adpcm_a_registers_test(int this_) {
        return ldu8(this_ + adpcm_a_registers.m_regdata + 0x02);
    }

    /**
     * per-channel registers
     */
    public static int adpcm_a_registers_ch_pan_left(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x08)), 7, 1);
    }

    public static int adpcm_a_registers_ch_pan_right(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x08)), 6, 1);
    }

    public static int adpcm_a_registers_ch_instrument_level(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x08)), 0, 5);
    }

    public static int adpcm_a_registers_ch_start(int this_, int choffs) {
        return ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x10)) | ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x18)) << 8;
    }

    public static int adpcm_a_registers_ch_end(int this_, int choffs) {
        return ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x20)) | ldu8(this_ + adpcm_a_registers.m_regdata + (choffs + 0x28)) << 8;
    }

    /**
     * per-channel writes
     */
    public static void adpcm_a_registers_write_start(int this_, int choffs, int address) {
        adpcm_a_registers_write(this_, choffs + 0x10, address & 0xff);
        adpcm_a_registers_write(this_, choffs + 0x18, address >>> 8 & 0xff);
    }

    public static void adpcm_a_registers_write_end(int this_, int choffs, int address) {
        adpcm_a_registers_write(this_, choffs + 0x20, address & 0xff);
        adpcm_a_registers_write(this_, choffs + 0x28, address >>> 8 & 0xff);
    }

    /**
     * set the start/end address for a channel (for hardcoded YM2608 percussion)
     */
    public static void adpcm_a_engine_set_start_end(int this_, int chnum, int start, int end) {
        int choffs = adpcm_a_registers_channel_offset(chnum);
        adpcm_a_registers_write_start(this_ + adpcm_a_engine.m_regs, choffs, start);
        adpcm_a_registers_write_end(this_ + adpcm_a_engine.m_regs, choffs, end);
    }

    /**
     * return a reference to our interface
     */
    public static int adpcm_a_engine_intf(int this_) {
        return ld32(this_ + adpcm_a_engine.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int adpcm_a_engine_regs(int this_) {
        return this_ + adpcm_a_engine.m_regs;
    }

    /**
     * constructor
     */
    public static void adpcm_b_registers_adpcm_b_registers(int this_) {
    }

    public static int adpcm_b_registers_adpcm_b_registers_new(int this_) {
        adpcm_b_registers_adpcm_b_registers(this_);
        return this_;
    }

    /**
     * direct read/write access
     */
    public static void adpcm_b_registers_write(int this_, int index, int data) {
        st8(this_ + adpcm_b_registers.m_regdata + index, data);
    }

    /**
     * system-wide registers
     */
    public static int adpcm_b_registers_execute(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata), 7, 1);
    }

    public static int adpcm_b_registers_record(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata), 6, 1);
    }

    public static int adpcm_b_registers_external(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata), 5, 1);
    }

    public static int adpcm_b_registers_repeat(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata), 4, 1);
    }

    public static int adpcm_b_registers_speaker(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata), 3, 1);
    }

    public static int adpcm_b_registers_resetflag(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata), 0, 1);
    }

    public static int adpcm_b_registers_pan_left(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x01), 7, 1);
    }

    public static int adpcm_b_registers_pan_right(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x01), 6, 1);
    }

    public static int adpcm_b_registers_start_conversion(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x01), 3, 1);
    }

    public static int adpcm_b_registers_dac_enable(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x01), 2, 1);
    }

    public static int adpcm_b_registers_dram_8bit(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x01), 1, 1);
    }

    public static int adpcm_b_registers_rom_ram(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x01), 0, 1);
    }

    public static int adpcm_b_registers_start(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x02) | ldu8(this_ + adpcm_b_registers.m_regdata + 0x03) << 8;
    }

    public static int adpcm_b_registers_end(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x04) | ldu8(this_ + adpcm_b_registers.m_regdata + 0x05) << 8;
    }

    public static int adpcm_b_registers_prescale(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x06) | Ymfm_h.bitfield(ldu8(this_ + adpcm_b_registers.m_regdata + 0x07), 0, 3) << 8;
    }

    public static int adpcm_b_registers_cpudata(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x08);
    }

    public static int adpcm_b_registers_delta_n(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x09) | ldu8(this_ + adpcm_b_registers.m_regdata + 0x0a) << 8;
    }

    public static int adpcm_b_registers_level(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x0b);
    }

    public static int adpcm_b_registers_limit(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x0c) | ldu8(this_ + adpcm_b_registers.m_regdata + 0x0d) << 8;
    }

    public static int adpcm_b_registers_dac(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x0e);
    }

    public static int adpcm_b_registers_pcm(int this_) {
        return ldu8(this_ + adpcm_b_registers.m_regdata + 0x0f);
    }

    /**
     * return the status register
     */
    public static int adpcm_b_channel_status(int this_) {
        return ld32(this_ + adpcm_b_channel.m_status) & 0xff;
    }

    /**
     * limit checker; stops at the last byte of the chunk described by address_shift()
     */
    public static int adpcm_b_channel_at_limit(int this_) {
        return ld32(this_ + adpcm_b_channel.m_curaddress) == (adpcm_b_registers_limit(ld32(this_ + adpcm_b_channel.m_regs)) + 1 << Ymfm_adpcm.adpcm_b_channel_address_shift(this_)) - 1 ? 1 : 0;
    }

    /**
     * end checker; stops at the last byte of the chunk described by address_shift()
     */
    public static int adpcm_b_channel_at_end(int this_) {
        return ld32(this_ + adpcm_b_channel.m_curaddress) == (adpcm_b_registers_end(ld32(this_ + adpcm_b_channel.m_regs)) + 1 << Ymfm_adpcm.adpcm_b_channel_address_shift(this_)) - 1 ? 1 : 0;
    }

    /**
     * read from the ADPCM-B registers
     */
    public static int adpcm_b_engine_read(int this_, int regnum) {
        return Ymfm_adpcm.adpcm_b_channel_read(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel), regnum);
    }

    /**
     * status
     */
    public static int adpcm_b_engine_status(int this_) {
        return adpcm_b_channel_status(Memory_std.unique_ptr_adpcm_b_channel_op_arrow(this_ + adpcm_b_engine.m_channel));
    }

    /**
     * return a reference to our interface
     */
    public static int adpcm_b_engine_intf(int this_) {
        return ld32(this_ + adpcm_b_engine.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int adpcm_b_engine_regs(int this_) {
        return this_ + adpcm_b_engine.m_regs;
    }

    public static void adpcm_b_engine_dadpcm_b_engine(int this_) {
        Memory_std.unique_ptr_adpcm_b_channel_dunique_ptr(this_ + adpcm_b_engine.m_channel);
    }
}
