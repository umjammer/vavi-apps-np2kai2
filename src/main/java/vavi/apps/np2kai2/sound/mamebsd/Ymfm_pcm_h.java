// ported from np2kai: sound/mamebsd/ymfm_pcm.h

package vavi.apps.np2kai2.sound.mamebsd;

import vavi.apps.np2kai2.cxx.Memory_std;
import vavi.apps.np2kai2.struct.pcm_channel;
import vavi.apps.np2kai2.struct.pcm_engine;
import vavi.apps.np2kai2.struct.pcm_registers;
import vavi.apps.np2kai2.struct.unique_ptr_pcm_channel;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ymfm_pcm.h
 */
@SuppressWarnings("unused")
public final class Ymfm_pcm_h {

    private Ymfm_pcm_h() {}

    /**
     * constants
     */
    public static final int pcm_registers_OUTPUTS = 4;
    public static final int pcm_registers_CHANNELS = 24;
    public static final int pcm_registers_REGISTERS = st32a(alloc(4, 4), 0x100);
    public static final int pcm_registers_ALL_CHANNELS = (1 << pcm_registers_CHANNELS) - 1;
    public static final int pcm_channel_KEY_ON = 0x01;
    public static final int pcm_channel_KEY_PENDING_ON = 0x02;
    public static final int pcm_channel_KEY_PENDING = 0x04;
    /**
     * "quiet" value, used to optimize when we can skip doing working
     */
    public static final int pcm_channel_EG_QUIET = 0x200;
    public static final int pcm_engine_OUTPUTS = pcm_registers_OUTPUTS;
    public static final int pcm_engine_CHANNELS = pcm_registers_CHANNELS;
    public static final int pcm_engine_ALL_CHANNELS = pcm_registers_ALL_CHANNELS;

    /**
     * constructor
     */
    public static void pcm_registers_pcm_registers(int this_) {
    }

    public static int pcm_registers_pcm_registers_new(int this_) {
        pcm_registers_pcm_registers(this_);
        return this_;
    }

    /**
     * direct read/write access
     */
    public static int pcm_registers_read(int this_, int index) {
        return ldu8(this_ + pcm_registers.m_regdata + index);
    }

    public static void pcm_registers_write(int this_, int index, int data) {
        st8(this_ + pcm_registers.m_regdata + index, data);
    }

    /**
     * system-wide registers
     */
    public static int pcm_registers_memory_access_mode(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0x02), 0, 1);
    }

    public static int pcm_registers_memory_type(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0x02), 1, 1);
    }

    public static int pcm_registers_wave_table_header(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0x02), 2, 3);
    }

    public static int pcm_registers_device_id(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0x02), 5, 3);
    }

    public static int pcm_registers_memory_address(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0x03), 0, 6) << 16 | ldu8(this_ + pcm_registers.m_regdata + 0x04) << 8 | ldu8(this_ + pcm_registers.m_regdata + 0x05);
    }

    public static int pcm_registers_memory_data(int this_) {
        return ldu8(this_ + pcm_registers.m_regdata + 0x06);
    }

    public static int pcm_registers_mix_fm_r(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0xf8), 3, 3);
    }

    public static int pcm_registers_mix_fm_l(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0xf8), 0, 3);
    }

    public static int pcm_registers_mix_pcm_r(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0xf9), 3, 3);
    }

    public static int pcm_registers_mix_pcm_l(int this_) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + 0xf9), 0, 3);
    }

    /**
     * per-channel registers
     */
    public static int pcm_registers_ch_wave_table_num(int this_, int choffs) {
        return ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x08)) | Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x20)), 0, 1) << 8;
    }

    public static int pcm_registers_ch_fnumber(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x20)), 1, 7) | Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x38)), 0, 3) << 7;
    }

    public static int pcm_registers_ch_pseudo_reverb(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x38)), 3, 1);
    }

    public static int pcm_registers_ch_octave(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x38)), 4, 4);
    }

    public static int pcm_registers_ch_total_level(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x50)), 1, 7);
    }

    public static int pcm_registers_ch_level_direct(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x50)), 0, 1);
    }

    public static int pcm_registers_ch_keyon(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x68)), 7, 1);
    }

    public static int pcm_registers_ch_damp(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x68)), 6, 1);
    }

    public static int pcm_registers_ch_lfo_reset(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x68)), 5, 1);
    }

    public static int pcm_registers_ch_output_channel(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x68)), 4, 1);
    }

    public static int pcm_registers_ch_panpot(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x68)), 0, 4);
    }

    public static int pcm_registers_ch_lfo_speed(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x80)), 3, 3);
    }

    public static int pcm_registers_ch_vibrato(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x80)), 0, 3);
    }

    public static int pcm_registers_ch_attack_rate(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x98)), 4, 4);
    }

    public static int pcm_registers_ch_decay_rate(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0x98)), 0, 4);
    }

    public static int pcm_registers_ch_sustain_level(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0xb0)), 4, 4);
    }

    public static int pcm_registers_ch_sustain_rate(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0xb0)), 0, 4);
    }

    public static int pcm_registers_ch_rate_correction(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0xc8)), 4, 4);
    }

    public static int pcm_registers_ch_release_rate(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0xc8)), 0, 4);
    }

    public static int pcm_registers_ch_am_depth(int this_, int choffs) {
        return Ymfm_h.bitfield(ldu8(this_ + pcm_registers.m_regdata + (choffs + 0xe0)), 0, 3);
    }

    /**
     * return the memory address and increment it
     */
    public static int pcm_registers_memory_address_autoinc(int this_) {
        int result = pcm_registers_memory_address(this_);
        int newval = result + 1;
        st8(this_ + pcm_registers.m_regdata + 0x05, newval >>> 0 & 0xff);
        st8(this_ + pcm_registers.m_regdata + 0x04, newval >>> 8 & 0xff);
        st8(this_ + pcm_registers.m_regdata + 0x03, newval >>> 16 & 0x3f);
        return result;
    }

    /**
     * return the channel offset
     */
    public static int pcm_channel_choffs(int this_) {
        return ld32(this_ + pcm_channel.m_choffs);
    }

    /**
     * return a reference to our interface
     */
    public static int pcm_engine_intf(int this_) {
        return ld32(this_ + pcm_engine.m_intf);
    }

    /**
     * return a reference to our registers
     */
    public static int pcm_engine_regs(int this_) {
        return this_ + pcm_engine.m_regs;
    }

    public static void pcm_engine_dpcm_engine(int this_) {
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 1 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 2 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 3 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 4 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 5 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 6 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 7 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 8 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 9 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 10 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 11 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 12 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 13 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 14 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 15 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 16 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 17 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 18 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 19 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 20 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 21 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 22 * unique_ptr_pcm_channel.SIZEOF);
        Memory_std.unique_ptr_pcm_channel_dunique_ptr(this_ + pcm_engine.m_channel + 23 * unique_ptr_pcm_channel.SIZEOF);
    }

    public static void pcm_cache_pcm_cache(int this_) {
    }

    public static int pcm_cache_pcm_cache_new(int this_) {
        pcm_cache_pcm_cache(this_);
        return this_;
    }
}
