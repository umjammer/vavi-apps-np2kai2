package vavi.apps.np2kai2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * The entry point.
 * <pre>
 * usage: Main [options] [disk images...]
 * </pre>
 * floppy images (.d88, .nfd, .hdm ...) are set to the drive 1, 2, hard disk images (.hdi, .nhd, .thd ...) to the hard disks.
 * The configuration and roms are read from <code>$XDG_CONFIG_HOME/sdlnp21kai/</code> or <code>~/.config/sdlnp21kai/</code>.
 */
public final class Main {

    private Main() {}

    public static void main(String[] args) {
        System.exit(run(args));
    }

    /** @return exit code */
    public static int run(String... args) {
        if (System.getProperty("np2.heap") == null) System.setProperty("np2.heap", String.valueOf(heapSize()));
        StaticData.init();
        int argv = Libc.malloc((args.length + 2) * 4);
        st32(argv, Libc.newString("np2kai"));
        for (int i = 0; i < args.length; i++) st32(argv + (i + 1) * 4, Libc.newString(args[i]));
        st32(argv + (args.length + 1) * 4, 0);
        int r = vavi.apps.np2kai2.sdl.Np2.np2_main(args.length + 1, argv);
        Libc.runExits();
        return r;
    }

    /** the memory must include the guest memory, "ExMemory" [MB] in the configuration */
    private static long heapSize() {
        long ex = 0;
        try {
            String c = System.getProperty("np2.env.XDG_CONFIG_HOME", System.getenv("XDG_CONFIG_HOME"));
            Path p = (c != null ? Path.of(c) : Path.of(System.getProperty("np2.env.HOME", System.getProperty("user.home")), ".config")).resolve("sdlnp21kai/np21kai.cfg");
            for (String l : Files.readString(p, StandardCharsets.ISO_8859_1).lines().toList()) {
                if (l.startsWith("ExMemory")) ex = Long.parseLong(l.substring(l.indexOf('=') + 1).trim());
            }
        } catch (IOException | RuntimeException e) {
            ex = 0;
        }
        return Math.min(2047, 256 + Math.max(ex, 128));
    }
}
