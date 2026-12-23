// ported from np2kai: sound/pcm86.h

package vavi.apps.np2kai2.sound;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pcm86.h
 */
@SuppressWarnings("unused")
public final class Pcm86_h {

    private Pcm86_h() {}

    public static final int PCM86_LOGICALBUF = 32768;
    public static final int PCM86_BUFSIZE = 65536;
    public static final int PCM86_BUFMSK = 65535;
    public static final int PCM86_DIVBIT = 10;
    public static final int PCM86_DIVENV = 1024;
    public static final int PCM86_RESCUE = 20;
}
