// ported from np2kai: sdl/unix/main.c

package vavi.apps.np2kai2.sdl.unix;

import vavi.apps.np2kai2.sdl.Np2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * main.c
 */
@SuppressWarnings("unused")
public final class UnixMain {

    private UnixMain() {}

    public static int main(int argc, int argv) {
        return Np2.np2_main(argc, argv);
    }
}
