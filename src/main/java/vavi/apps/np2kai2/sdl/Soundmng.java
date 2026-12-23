// ported from np2kai: sdl/soundmng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Parts;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.vermouth.Midimod;
import vavi.apps.np2kai2.struct.Anon_Soundmng;
import vavi.apps.np2kai2.struct.Anon_Soundmng_2;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct.SDL_AudioSpec;
import vavi.apps.np2kai2.struct.pcm_channel_t;
import vavi.apps.np2kai2.struct.sndbuf_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * soundmng.c
 */
@SuppressWarnings("unused")
public final class Soundmng {

    private Soundmng() {}

    public static int vermouth_module = 0;
    /**
     * driver
     */
    public static final int snddrv = alloc(Anon_Soundmng.SIZEOF, 4);
    public static int audio_fd = -1;
    public static int opened;
    public static int opna_frame;
    public static int fnmix;
    public static final int pcm_channel = alloc(12, 4);
    public static int pcm_volume_default = 25;
    public static final int sound_buffer = alloc(4 * sndbuf_t.SIZEOF, 4);
    public static int sndbuf_freelist;
    public static final int sndbuf_filled = alloc(Anon_Soundmng_2.SIZEOF, 4);
    public static int sound_silence;
    public static final int sdlaudio_init_fmt = alloc(SDL_AudioSpec.SIZEOF, 4);

    public static final int fp_nosound_drvinit = fn((Fn.I_II) Soundmng::nosound_drvinit);
    public static final int fp_nosound_drvlock = fn((Fn.V_) Soundmng::nosound_drvlock);
    public static final int fp_nosound_drvterm = fn((Fn.I_) Soundmng::nosound_drvterm);
    public static final int fp_nosound_drvunlock = fn((Fn.V_) Soundmng::nosound_drvunlock);
    public static final int fp_nosound_pcmdestroy = fn((Fn.V_II) Soundmng::nosound_pcmdestroy);
    public static final int fp_nosound_pcmload = fn((Fn.I_II) Soundmng::nosound_pcmload);
    public static final int fp_nosound_pcmplay = fn((Fn.V_III) Soundmng::nosound_pcmplay);
    public static final int fp_nosound_pcmstop = fn((Fn.V_II) Soundmng::nosound_pcmstop);
    public static final int fp_nosound_pcmvolume = fn((Fn.V_III) Soundmng::nosound_pcmvolume);
    public static final int fp_nosound_sndplay = fn((Fn.V_) Soundmng::nosound_sndplay);
    public static final int fp_nosound_sndstop = fn((Fn.V_) Soundmng::nosound_sndstop);
    public static final int fp_sdlaudio_callback = fn((Fn.V_III) Soundmng::sdlaudio_callback);
    public static final int fp_sdlaudio_init = fn((Fn.I_II) Soundmng::sdlaudio_init);
    public static final int fp_sdlaudio_lock = fn((Fn.V_) Soundmng::sdlaudio_lock);
    public static final int fp_sdlaudio_play = fn((Fn.V_) Soundmng::sdlaudio_play);
    public static final int fp_sdlaudio_stop = fn((Fn.V_) Soundmng::sdlaudio_stop);
    public static final int fp_sdlaudio_term = fn((Fn.I_) Soundmng::sdlaudio_term);
    public static final int fp_sdlaudio_unlock = fn((Fn.V_) Soundmng::sdlaudio_unlock);

    static final int s_0 = cstr("SDL");
    static final int s_1 = cstr("nosound");

    /** initial values of the static data */
    public static void init_() {
        opened = 1 == 0 ? 1 : 0;
    }

    public static int snddrv_drv2num(int cfgstr) {
        if (Libc.strcasecmp(cfgstr, s_0) == 0) {
            return Soundmng_h.SNDDRV_SDL;
        }
        return Soundmng_h.SNDDRV_NODRV;
    }

    public static int snddrv_num2drv(int num) {
        switch (num) {
        case Soundmng_h.SNDDRV_SDL:
            return s_0;
        }
        return s_1;
    }

    public static int calc_blocksize(int size) {
        int s = size;
        if ((size & size - 1) != 0) {
            for (s = 32; Integer.compareUnsigned(s, size) < 0; s <<= 1) {
                continue;
            }
        }
        return s;
    }

    public static void snddrv_setup() {
        if (ldu8(Np2.np2oscfg + NP2OSCFG.snddrv) < Soundmng_h.SNDDRV_DRVMAX) {
            switch (ldu8(Np2.np2oscfg + NP2OSCFG.snddrv)) {
            case Soundmng_h.SNDDRV_SDL:
                sdlaudio_setup();
                return;
            }
        } else {
            if (sdlaudio_setup() == Common_h.SUCCESS) {
                st8(Np2.np2oscfg + NP2OSCFG.snddrv, Soundmng_h.SNDDRV_SDL);
                Sysmng.sysmng_update(Sysmng_h.SYS_UPDATEOSCFG);
                return;
            }
        }
        // no match
        nosound_setup();
        st8(Np2.np2oscfg + NP2OSCFG.snddrv, Soundmng_h.SNDDRV_NODRV);
        Sysmng.sysmng_update(Sysmng_h.SYS_UPDATEOSCFG);
    }

    public static void sounddrv_lock() {
        Fn.V_(ld32(snddrv + Anon_Soundmng.drvlock)).call();
    }

    public static void sounddrv_unlock() {
        Fn.V_(ld32(snddrv + Anon_Soundmng.drvunlock)).call();
    }

    public static int soundmng_create(int rate, int bufmsec) {
        // __LIBRETRO__
        int chan = 0;
        int samples = 0;
        int i = 0;
        if (opened != 0) {
            return 0;
        }
        switch (rate) {
        case 11025:
        case 22050:
        case 44100:
        case 48000:
        case 88200:
        case 96000:
        case 176400:
        case 192000:
            break;
        default:
            return 0;
        }
        if (Integer.compareUnsigned(bufmsec, 20) < 0) {
            bufmsec = 20;
        } else if (Integer.compareUnsigned(bufmsec, 1000) > 0) {
            bufmsec = 1000;
        }
        for (i = 0; i < Soundmng_h.SOUND_MAXPCM; i++) {
            chan = ld32(pcm_channel + i * 4);
            if (chan != 0 && ld32(chan + pcm_channel_t.cookie) != 0) {
                soundmng_pcmstop(i);
                Fn.V_II(ld32(snddrv + Anon_Soundmng.pcmdestroy)).call(ld32(chan + pcm_channel_t.cookie), i);
                st32(chan + pcm_channel_t.cookie, 0);
            }
        }
        snddrv_setup();
        samples = Integer.divideUnsigned(rate * bufmsec, 1000) / 2;
        samples = calc_blocksize(samples);
        opna_frame = samples * 2 * 2;
        if (Fn.I_II(ld32(snddrv + Anon_Soundmng.drvinit)).call(rate, samples) != Common_h.SUCCESS) {
            audio_fd = -1;
            nosound_setup();
            st8(Np2.np2oscfg + NP2OSCFG.snddrv, Soundmng_h.SNDDRV_NODRV);
            Sysmng.sysmng_update(Sysmng_h.SYS_UPDATEOSCFG);
            return 0;
        }
        vermouth_module = Midimod.midimod_create(rate);
        Midimod.midimod_loadall(vermouth_module);
        soundmng_setreverse(1 == 0 ? 1 : 0);
        buffer_init();
        for (i = 0; i < Soundmng_h.SOUND_MAXPCM; i++) {
            chan = ld32(pcm_channel + i * 4);
            if (chan != 0 && ld32(chan + pcm_channel_t.path) != 0) {
                st32(chan + pcm_channel_t.cookie, Fn.I_II(ld32(snddrv + Anon_Soundmng.pcmload)).call(i, ld32(chan + pcm_channel_t.path)));
                if (ld32(chan + pcm_channel_t.cookie) != 0) {
                    Fn.V_III(ld32(snddrv + Anon_Soundmng.pcmvolume)).call(ld32(chan + pcm_channel_t.cookie), i, ld32(chan + pcm_channel_t.volume));
                }
            }
        }
        opened = 1 == 1 ? 1 : 0;
        // __LIBRETRO__
        return samples;
    }

    public static void soundmng_reset() {
        sounddrv_lock();
        buffer_clear();
        sounddrv_unlock();
    }

    public static void soundmng_destroy() {
        // __LIBRETRO__
        int i = 0;
        if (opened != 0) {
            Midimod.midimod_destroy(vermouth_module);
            vermouth_module = 0;
            for (i = 0; Integer.compareUnsigned(i, Soundmng_h.SOUND_MAXPCM) < 0; i++) {
                soundmng_pcmstop(i);
            }
            Fn.V_(ld32(snddrv + Anon_Soundmng.sndstop)).call();
            Fn.I_(ld32(snddrv + Anon_Soundmng.drvterm)).call();
            nosound_setup();
            audio_fd = -1;
            opened = 1 == 0 ? 1 : 0;
        }
    }

    public static void soundmng_play() {
        Fn.V_(ld32(snddrv + Anon_Soundmng.sndplay)).call();
    }

    public static void soundmng_stop() {
        Fn.V_(ld32(snddrv + Anon_Soundmng.sndstop)).call();
    }

    public static int soundmng_initialize() {
        snddrv_setup();
        soundmng_pcminit();
        return Common_h.SUCCESS;
    }

    public static void soundmng_deinitialize() {
        soundmng_pcmdestroy();
        soundmng_destroy();
        buffer_destroy();
    }

    public static void soundmng_sync() {
        int sndbuf = 0;
        int pcm = 0;
        if (opened != 0) {
            sounddrv_lock();
            sndbuf = sndbuf_freelist;
            if (sndbuf != 0) {
                {
                    sndbuf_freelist = ld32(sndbuf_freelist + sndbuf_t.next);
                }
                sounddrv_unlock();
                pcm = Sound.sound_pcmlock();
                if (pcm != 0) {
                    Fn.V_III(fnmix).call(ld32(sndbuf + sndbuf_t.buf), pcm, opna_frame);
                }
                Sound.sound_pcmunlock(pcm);
                st32(sndbuf + sndbuf_t.remain, ld32(sndbuf + sndbuf_t.size));
                sounddrv_lock();
                {
                    st32(sndbuf + sndbuf_t.next, 0);
                    st32(ld32(sndbuf_filled + Anon_Soundmng_2.last), sndbuf);
                    st32(sndbuf_filled + Anon_Soundmng_2.last, sndbuf + sndbuf_t.next);
                }
            }
            sounddrv_unlock();
        }
    }

    public static void soundmng_setreverse(int reverse) {
        if (reverse == 0) {
            fnmix = Parts.fp_satuation_s16;
        } else {
            fnmix = Parts.fp_satuation_s16x;
        }
    }

    /**
     * PCM function
     */
    public static void soundmng_pcminit() {
        int i = 0;
        for (i = 0; i < Soundmng_h.SOUND_MAXPCM; i++) {
            st32(pcm_channel + i * 4, 0);
        }
    }

    public static void soundmng_pcmdestroy() {
        int chan = 0;
        int i = 0;
        for (i = 0; i < Soundmng_h.SOUND_MAXPCM; i++) {
            chan = ld32(pcm_channel + i * 4);
            if (chan != 0) {
                st32(pcm_channel + i * 4, 0);
                if (ld32(chan + pcm_channel_t.cookie) != 0) {
                    Fn.V_II(ld32(snddrv + Anon_Soundmng.pcmdestroy)).call(ld32(chan + pcm_channel_t.cookie), i);
                    st32(chan + pcm_channel_t.cookie, 0);
                }
                if (ld32(chan + pcm_channel_t.path) != 0) {
                    Libc.free(ld32(chan + pcm_channel_t.path));
                    st32(chan + pcm_channel_t.path, 0);
                }
            }
        }
    }

    public static void soundmng_pcmvolume(int num, int volume) {
        int chan = 0;
        if (Integer.compareUnsigned(num, Soundmng_h.SOUND_MAXPCM) < 0) {
            chan = ld32(pcm_channel + num * 4);
            if (chan != 0) {
                st32(chan + pcm_channel_t.volume, volume);
                if (ld32(chan + pcm_channel_t.cookie) != 0) {
                    Fn.V_III(ld32(snddrv + Anon_Soundmng.pcmvolume)).call(ld32(chan + pcm_channel_t.cookie), num, volume);
                }
            }
        }
    }

    public static int soundmng_pcmplay(int num, int loop) {
        return 0;
    }

    public static void soundmng_pcmstop(int num) {
    }

    /**
     * sound buffer
     */
    public static int buffer_init() {
        int result = 0;
        int i = 0;
        L1: {
            result = Common_h.SUCCESS;
            sounddrv_lock();
            for (i = 0; i < 4; i++) {
                if (ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf) != 0) {
                    Libc.free(ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf));
                    st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf, 0);
                }
                st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf, Libc.malloc(opna_frame));
                if (ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf) == 0) {
                    while (--i >= 0) {
                        Libc.free(ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf));
                        st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf, 0);
                    }
                    result = Common_h.FAILURE;
                    break L1;
                }
            }
            buffer_clear();
        }
        sounddrv_unlock();
        return result;
    }

    public static void buffer_clear() {
        int i = 0;
        {
            sndbuf_freelist = 0;
        }
        {
            st32(sndbuf_filled + Anon_Soundmng_2.first, 0);
            st32(sndbuf_filled + Anon_Soundmng_2.last, sndbuf_filled + Anon_Soundmng_2.first);
        }
        for (i = 0; i < 4; i++) {
            st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.next, sound_buffer + (i + 1) * sndbuf_t.SIZEOF);
            if (ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf) != 0) {
                Libc.memset(ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf), 0, opna_frame);
            }
            st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.size, st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.remain, opna_frame));
        }
        st32(sound_buffer + 3 * sndbuf_t.SIZEOF + sndbuf_t.next, 0);
        sndbuf_freelist = sound_buffer;
    }

    public static void buffer_destroy() {
        int i = 0;
        sounddrv_lock();
        {
            sndbuf_freelist = 0;
        }
        {
            st32(sndbuf_filled + Anon_Soundmng_2.first, 0);
            st32(sndbuf_filled + Anon_Soundmng_2.last, sndbuf_filled + Anon_Soundmng_2.first);
        }
        for (i = 0; i < 4; i++) {
            st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.next, 0);
            if (ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf) != 0) {
                Libc.free(ld32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf));
                st32(sound_buffer + i * sndbuf_t.SIZEOF + sndbuf_t.buf, 0);
            }
        }
        sounddrv_unlock();
    }

    /**
     * No sound support
     */
    public static int nosound_drvinit(int rate, int bufmsec) {
        return Common_h.SUCCESS;
    }

    public static int nosound_drvterm() {
        return Common_h.SUCCESS;
    }

    public static void nosound_drvlock() {
    }

    public static void nosound_drvunlock() {
    }

    public static void nosound_sndplay() {
    }

    public static void nosound_sndstop() {
    }

    public static int nosound_pcmload(int num, int path) {
        return 0;
    }

    public static void nosound_pcmdestroy(int cookie, int num) {
    }

    public static void nosound_pcmplay(int cookie, int num, int loop) {
    }

    public static void nosound_pcmstop(int cookie, int num) {
    }

    public static void nosound_pcmvolume(int cookie, int num, int volume) {
    }

    public static int nosound_setup() {
        st32(snddrv + Anon_Soundmng.drvinit, fp_nosound_drvinit);
        st32(snddrv + Anon_Soundmng.drvterm, fp_nosound_drvterm);
        st32(snddrv + Anon_Soundmng.drvlock, fp_nosound_drvlock);
        st32(snddrv + Anon_Soundmng.drvunlock, fp_nosound_drvunlock);
        st32(snddrv + Anon_Soundmng.sndplay, fp_nosound_sndplay);
        st32(snddrv + Anon_Soundmng.sndstop, fp_nosound_sndstop);
        st32(snddrv + Anon_Soundmng.pcmload, fp_nosound_pcmload);
        st32(snddrv + Anon_Soundmng.pcmdestroy, fp_nosound_pcmdestroy);
        st32(snddrv + Anon_Soundmng.pcmplay, fp_nosound_pcmplay);
        st32(snddrv + Anon_Soundmng.pcmstop, fp_nosound_pcmstop);
        st32(snddrv + Anon_Soundmng.pcmvolume, fp_nosound_pcmvolume);
        return Common_h.SUCCESS;
    }

    public static int sdlaudio_init(int rate, int samples) {
        int rv = 0;
        st32(sdlaudio_init_fmt + SDL_AudioSpec.freq, rate);
        st16(sdlaudio_init_fmt + SDL_AudioSpec.format, 0x8010);
        st8(sdlaudio_init_fmt + SDL_AudioSpec.channels, 2);
        st16(sdlaudio_init_fmt + SDL_AudioSpec.samples, samples & 0xffff);
        st32(sdlaudio_init_fmt + SDL_AudioSpec.callback, fp_sdlaudio_callback);
        st32(sdlaudio_init_fmt + SDL_AudioSpec.userdata, samples * 2 * 2);
        rv = Sdl.SDL_InitSubSystem(0x00000010);
        if (rv < 0) {
            Sdl.SDL_GetError();
            return Common_h.FAILURE;
        }
        audio_fd = Sdl.SDL_OpenAudio(sdlaudio_init_fmt, 0);
        if (audio_fd < 0) {
            Sdl.SDL_GetError();
            Sdl.SDL_QuitSubSystem(0x00000010);
            return Common_h.FAILURE;
        }
        sound_silence = ldu8(sdlaudio_init_fmt + SDL_AudioSpec.silence);
        return Common_h.SUCCESS;
    }

    public static int sdlaudio_term() {
        Sdl.SDL_PauseAudio(1);
        Sdl.SDL_CloseAudio();
        return Common_h.SUCCESS;
    }

    public static void sdlaudio_lock() {
        Sdl.SDL_LockAudio();
    }

    public static void sdlaudio_unlock() {
        Sdl.SDL_UnlockAudio();
    }

    public static void sdlaudio_play() {
        Sdl.SDL_PauseAudio(0);
    }

    public static void sdlaudio_stop() {
        Sdl.SDL_PauseAudio(1);
    }

    public static int sdlaudio_setup() {
        st32(snddrv + Anon_Soundmng.drvinit, fp_sdlaudio_init);
        st32(snddrv + Anon_Soundmng.drvterm, fp_sdlaudio_term);
        st32(snddrv + Anon_Soundmng.drvlock, fp_sdlaudio_lock);
        st32(snddrv + Anon_Soundmng.drvunlock, fp_sdlaudio_unlock);
        st32(snddrv + Anon_Soundmng.sndplay, fp_sdlaudio_play);
        st32(snddrv + Anon_Soundmng.sndstop, fp_sdlaudio_stop);
        st32(snddrv + Anon_Soundmng.pcmload, fp_nosound_pcmload);
        st32(snddrv + Anon_Soundmng.pcmdestroy, fp_nosound_pcmdestroy);
        st32(snddrv + Anon_Soundmng.pcmplay, fp_nosound_pcmplay);
        st32(snddrv + Anon_Soundmng.pcmstop, fp_nosound_pcmstop);
        st32(snddrv + Anon_Soundmng.pcmvolume, fp_nosound_pcmvolume);
        return Common_h.SUCCESS;
    }

    public static void sdlaudio_callback(int userdata, int stream, int len) {
        int frame_size = 0;
        int sndbuf = 0;
        L1: {
            frame_size = userdata;
            // __LIBRETRO__
            // 無音で初期化
            Libc.memset(stream, sound_silence, len);
            sndbuf = ld32(sndbuf_filled + Anon_Soundmng_2.first);
            if (sndbuf == 0) {
                // SDL3では明示的に無音データを送る
                break L1;
            }
            while (Integer.compareUnsigned(ld32(sndbuf + sndbuf_t.remain), len) < 0) {
                {
                    st32(sndbuf_filled + Anon_Soundmng_2.first, ld32(ld32(sndbuf_filled + Anon_Soundmng_2.first) + sndbuf_t.next));
                    if (ld32(sndbuf_filled + Anon_Soundmng_2.first) == 0) {
                        st32(sndbuf_filled + Anon_Soundmng_2.last, sndbuf_filled + Anon_Soundmng_2.first);
                    }
                }
                Sdl.SDL_MixAudioFormat(stream, ld32(sndbuf + sndbuf_t.buf) + (ld32(sndbuf + sndbuf_t.size) - ld32(sndbuf + sndbuf_t.remain)), 0x8010, ld32(sndbuf + sndbuf_t.remain), 128);
                stream += ld32(sndbuf + sndbuf_t.remain);
                len = len - ld32(sndbuf + sndbuf_t.remain);
                st32(sndbuf + sndbuf_t.remain, 0);
                {
                    st32(sndbuf + sndbuf_t.next, sndbuf_freelist);
                    sndbuf_freelist = sndbuf;
                }
                sndbuf = ld32(sndbuf_filled + Anon_Soundmng_2.first);
                if (sndbuf == 0) {
                    break L1;
                }
            }
            if (ld32(sndbuf + sndbuf_t.remain) == len) {
                {
                    st32(sndbuf_filled + Anon_Soundmng_2.first, ld32(ld32(sndbuf_filled + Anon_Soundmng_2.first) + sndbuf_t.next));
                    if (ld32(sndbuf_filled + Anon_Soundmng_2.first) == 0) {
                        st32(sndbuf_filled + Anon_Soundmng_2.last, sndbuf_filled + Anon_Soundmng_2.first);
                    }
                }
            }
            Sdl.SDL_MixAudioFormat(stream, ld32(sndbuf + sndbuf_t.buf) + (ld32(sndbuf + sndbuf_t.size) - ld32(sndbuf + sndbuf_t.remain)), 0x8010, len, (int) ((float) 128 / (float) 100 * (float) ldu8(Pccore.np2cfg + NP2CFG.vol_master)));
            st32(sndbuf + sndbuf_t.remain, ld32(sndbuf + sndbuf_t.remain) - len);
            if (ld32(sndbuf + sndbuf_t.remain) == 0) {
                {
                    st32(sndbuf + sndbuf_t.next, sndbuf_freelist);
                    sndbuf_freelist = sndbuf;
                }
            }
        }
    }
}
