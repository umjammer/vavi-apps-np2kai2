// ported from np2kai: sdl/sysmng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.struct.SYSMNGMISCINFO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sysmng.c
 */
@SuppressWarnings("unused")
public final class Sysmng {

    private Sysmng() {}

    public static int sys_updates;
    public static final int sys_miscinfo = alloc(SYSMNGMISCINFO.SIZEOF, 4);

    /**
     * Initialize
     */
    public static void sysmng_initialize() {
    }

    /**
     * Deinitialize
     */
    public static void sysmng_deinitialize() {
    }

    public static void sysmng_update(int update) {
        if ((update & (Sysmng_h.SYS_UPDATECFG | Sysmng_h.SYS_UPDATEOSCFG)) != 0) {
            Ini.initsave();
        }
    }

    /**
     * Notifies CPU Reset
     */
    public static void sysmng_cpureset() {
    }

    public static void sysmng_updatecaption(int flag) {
    }
}
