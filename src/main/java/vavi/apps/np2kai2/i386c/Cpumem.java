// ported from np2kai: i386c/cpumem.c

package vavi.apps.np2kai2.i386c;

import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Paging;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.mem.Memegc;
import vavi.apps.np2kai2.mem.Memems;
import vavi.apps.np2kai2.mem.Memepp;
import vavi.apps.np2kai2.mem.Memtram;
import vavi.apps.np2kai2.mem.Memvga;
import vavi.apps.np2kai2.mem.Memvram;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386EXT;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.MEMFN0;
import vavi.apps.np2kai2.struct.MEMFNF;
import vavi.apps.np2kai2.struct.MMAPTBL;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.struct.VACCTBL;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.vram.Vram_h;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Ga1280a;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cpumem.c
 */
@SuppressWarnings("unused")
public final class Cpumem {

    private Cpumem() {}

    public static final int mem = alloc(2097152, 4);
    /**
     * static MEMP_ALIGN_CACHE unsigned int memp_fastmmio_low[MEMP_FASTMMIO_LOW_COUNT];
     */
    public static final int memp_fastmmio_mid = alloc(960, 4);
    public static final int memp_fastmmio_high = alloc(16384, 4);
    public static final int memfn0 = alloc(MEMFN0.SIZEOF, 4);
    public static final int mmaptbl = alloc(2 * MMAPTBL.SIZEOF, 4);
    public static final int vacctbl = alloc(16 * VACCTBL.SIZEOF, 4);
    public static final int memfnf = alloc(MEMFNF.SIZEOF, 4);

    public static final int fp_memmain_rd16 = fn((Fn.I_I) Cpumem::memmain_rd16);
    public static final int fp_memmain_rd32 = fn((Fn.I_I) Cpumem::memmain_rd32);
    public static final int fp_memmain_rd8 = fn((Fn.I_I) Cpumem::memmain_rd8);
    public static final int fp_memmain_wr16 = fn((Fn.V_II) Cpumem::memmain_wr16);
    public static final int fp_memmain_wr32 = fn((Fn.V_II) Cpumem::memmain_wr32);
    public static final int fp_memmain_wr8 = fn((Fn.V_II) Cpumem::memmain_wr8);
    public static final int fp_memnc_rd16 = fn((Fn.I_I) Cpumem::memnc_rd16);
    public static final int fp_memnc_rd32 = fn((Fn.I_I) Cpumem::memnc_rd32);
    public static final int fp_memnc_rd8 = fn((Fn.I_I) Cpumem::memnc_rd8);
    public static final int fp_memnc_wr16 = fn((Fn.V_II) Cpumem::memnc_wr16);
    public static final int fp_memnc_wr32 = fn((Fn.V_II) Cpumem::memnc_wr32);
    public static final int fp_memnc_wr8 = fn((Fn.V_II) Cpumem::memnc_wr8);
    public static final int fp_memsys_rd16 = fn((Fn.I_I) Cpumem::memsys_rd16);
    public static final int fp_memsys_rd32 = fn((Fn.I_I) Cpumem::memsys_rd32);
    public static final int fp_memsys_rd8 = fn((Fn.I_I) Cpumem::memsys_rd8);
    public static final int fp_memsys_wr16 = fn((Fn.V_II) Cpumem::memsys_wr16);
    public static final int fp_memsys_wr32 = fn((Fn.V_II) Cpumem::memsys_wr32);
    public static final int fp_memsys_wr8 = fn((Fn.V_II) Cpumem::memsys_wr8);

    /** initial values of the static data */
    public static void init_() {
        init32(memfn0 + MEMFN0.rd8,
                fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8,
                fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, fp_memmain_rd8, Memtram.fp_memtram_rd8, Memvram.fp_memvram0_rd8, Memvram.fp_memvram0_rd8, Memvram.fp_memvram0_rd8, Memems.fp_memems_rd8, Memems.fp_memems_rd8, fp_memmain_rd8, fp_memmain_rd8, Memvram.fp_memvram0_rd8, fp_memmain_rd8, fp_memmain_rd8, Memepp.fp_memf800_rd8,
                fp_memmain_rd8, fp_memmain_rd8);
        init32(memfn0 + MEMFN0.wr8,
                fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8,
                fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, fp_memmain_wr8, Memtram.fp_memtram_wr8, Memvram.fp_memvram0_wr8, Memvram.fp_memvram0_wr8, Memvram.fp_memvram0_wr8, Memems.fp_memems_wr8, Memems.fp_memems_wr8, Memepp.fp_memd000_wr8, Memepp.fp_memd000_wr8, Memvram.fp_memvram0_wr8, fp_memnc_wr8, fp_memnc_wr8, fp_memnc_wr8,
                fp_memmain_wr8, fp_memmain_wr8);
        init32(memfn0 + MEMFN0.rd16,
                fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16,
                fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, fp_memmain_rd16, Memtram.fp_memtram_rd16, Memvram.fp_memvram0_rd16, Memvram.fp_memvram0_rd16, Memvram.fp_memvram0_rd16, Memems.fp_memems_rd16, Memems.fp_memems_rd16, fp_memmain_rd16, fp_memmain_rd16, Memvram.fp_memvram0_rd16, fp_memmain_rd16, fp_memmain_rd16, Memepp.fp_memf800_rd16,
                fp_memmain_rd16, fp_memmain_rd16);
        init32(memfn0 + MEMFN0.wr16,
                fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16,
                fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, fp_memmain_wr16, Memtram.fp_memtram_wr16, Memvram.fp_memvram0_wr16, Memvram.fp_memvram0_wr16, Memvram.fp_memvram0_wr16, Memems.fp_memems_wr16, Memems.fp_memems_wr16, Memepp.fp_memd000_wr16, Memepp.fp_memd000_wr16, Memvram.fp_memvram0_wr16, fp_memnc_wr16, fp_memnc_wr16, fp_memnc_wr16,
                fp_memmain_wr16, fp_memmain_wr16);
        init32(memfn0 + MEMFN0.rd32,
                fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32,
                fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, fp_memmain_rd32, Memtram.fp_memtram_rd32, Memvram.fp_memvram0_rd32, Memvram.fp_memvram0_rd32, Memvram.fp_memvram0_rd32, Memems.fp_memems_rd32, Memems.fp_memems_rd32, fp_memmain_rd32, fp_memmain_rd32, Memvram.fp_memvram0_rd32, fp_memmain_rd32, fp_memmain_rd32, Memepp.fp_memf800_rd32,
                fp_memmain_rd32, fp_memmain_rd32);
        init32(memfn0 + MEMFN0.wr32,
                fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32,
                fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, fp_memmain_wr32, Memtram.fp_memtram_wr32, Memvram.fp_memvram0_wr32, Memvram.fp_memvram0_wr32, Memvram.fp_memvram0_wr32, Memems.fp_memems_wr32, Memems.fp_memems_wr32, Memepp.fp_memd000_wr32, Memepp.fp_memd000_wr32, Memvram.fp_memvram0_wr32, fp_memnc_wr32, fp_memnc_wr32, fp_memnc_wr32,
                fp_memmain_wr32, fp_memmain_wr32);
        st32(mmaptbl + MMAPTBL.brd8, fp_memmain_rd8);
        st32(mmaptbl + MMAPTBL.ird8, Memepp.fp_memf800_rd8);
        st32(mmaptbl + MMAPTBL.bwr8, fp_memnc_wr8);
        st32(mmaptbl + MMAPTBL.brd16, fp_memmain_rd16);
        st32(mmaptbl + MMAPTBL.ird16, Memepp.fp_memf800_rd16);
        st32(mmaptbl + MMAPTBL.bwr16, fp_memnc_wr16);
        st32(mmaptbl + MMAPTBL.brd32, fp_memmain_rd32);
        st32(mmaptbl + MMAPTBL.ird32, Memepp.fp_memf800_rd32);
        st32(mmaptbl + MMAPTBL.bwr32, fp_memnc_wr32);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.brd8, Memepp.fp_memf800_rd8);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.ird8, Memepp.fp_memf800_rd8);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.bwr8, Memepp.fp_memepson_wr8);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.brd16, Memepp.fp_memf800_rd16);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.ird16, Memepp.fp_memf800_rd16);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.bwr16, Memepp.fp_memepson_wr16);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.brd32, Memepp.fp_memf800_rd32);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.ird32, Memepp.fp_memf800_rd32);
        st32(mmaptbl + 1 * MMAPTBL.SIZEOF + MMAPTBL.bwr32, Memepp.fp_memepson_wr32);
        st32(vacctbl + VACCTBL.rd8, Memvram.fp_memvram0_rd8);
        st32(vacctbl + VACCTBL.wr8, Memvram.fp_memvram0_wr8);
        st32(vacctbl + VACCTBL.rd16, Memvram.fp_memvram0_rd16);
        st32(vacctbl + VACCTBL.wr16, Memvram.fp_memvram0_wr16);
        st32(vacctbl + VACCTBL.rd32, Memvram.fp_memvram0_rd32);
        st32(vacctbl + VACCTBL.wr32, Memvram.fp_memvram0_wr32);
        st32(vacctbl + 1 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram1_rd8);
        st32(vacctbl + 1 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram1_wr8);
        st32(vacctbl + 1 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram1_rd16);
        st32(vacctbl + 1 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram1_wr16);
        st32(vacctbl + 1 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram1_rd32);
        st32(vacctbl + 1 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram1_wr32);
        st32(vacctbl + 2 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram0_rd8);
        st32(vacctbl + 2 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram0_wr8);
        st32(vacctbl + 2 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram0_rd16);
        st32(vacctbl + 2 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram0_wr16);
        st32(vacctbl + 2 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram0_rd32);
        st32(vacctbl + 2 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram0_wr32);
        st32(vacctbl + 3 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram1_rd8);
        st32(vacctbl + 3 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram1_wr8);
        st32(vacctbl + 3 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram1_rd16);
        st32(vacctbl + 3 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram1_wr16);
        st32(vacctbl + 3 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram1_rd32);
        st32(vacctbl + 3 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram1_wr32);
        st32(vacctbl + 4 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram0_rd8);
        st32(vacctbl + 4 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram0_wr8);
        st32(vacctbl + 4 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram0_rd16);
        st32(vacctbl + 4 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram0_wr16);
        st32(vacctbl + 4 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram0_rd32);
        st32(vacctbl + 4 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram0_wr32);
        st32(vacctbl + 5 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram1_rd8);
        st32(vacctbl + 5 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram1_wr8);
        st32(vacctbl + 5 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram1_rd16);
        st32(vacctbl + 5 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram1_wr16);
        st32(vacctbl + 5 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram1_rd32);
        st32(vacctbl + 5 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram1_wr32);
        st32(vacctbl + 6 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram0_rd8);
        st32(vacctbl + 6 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram0_wr8);
        st32(vacctbl + 6 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram0_rd16);
        st32(vacctbl + 6 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram0_wr16);
        st32(vacctbl + 6 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram0_rd32);
        st32(vacctbl + 6 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram0_wr32);
        st32(vacctbl + 7 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram1_rd8);
        st32(vacctbl + 7 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memvram1_wr8);
        st32(vacctbl + 7 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram1_rd16);
        st32(vacctbl + 7 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memvram1_wr16);
        st32(vacctbl + 7 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram1_rd32);
        st32(vacctbl + 7 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memvram1_wr32);
        st32(vacctbl + 8 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memtcr0_rd8);
        st32(vacctbl + 8 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memtdw0_wr8);
        st32(vacctbl + 8 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memtcr0_rd16);
        st32(vacctbl + 8 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memtdw0_wr16);
        st32(vacctbl + 8 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memtcr0_rd32);
        st32(vacctbl + 8 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memtdw0_wr32);
        st32(vacctbl + 9 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memtcr1_rd8);
        st32(vacctbl + 9 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memtdw1_wr8);
        st32(vacctbl + 9 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memtcr1_rd16);
        st32(vacctbl + 9 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memtdw1_wr16);
        st32(vacctbl + 9 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memtcr1_rd32);
        st32(vacctbl + 9 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memtdw1_wr32);
        st32(vacctbl + 10 * VACCTBL.SIZEOF + VACCTBL.rd8, Memegc.fp_memegc_rd8);
        st32(vacctbl + 10 * VACCTBL.SIZEOF + VACCTBL.wr8, Memegc.fp_memegc_wr8);
        st32(vacctbl + 10 * VACCTBL.SIZEOF + VACCTBL.rd16, Memegc.fp_memegc_rd16);
        st32(vacctbl + 10 * VACCTBL.SIZEOF + VACCTBL.wr16, Memegc.fp_memegc_wr16);
        st32(vacctbl + 10 * VACCTBL.SIZEOF + VACCTBL.rd32, Memegc.fp_memegc_rd32);
        st32(vacctbl + 10 * VACCTBL.SIZEOF + VACCTBL.wr32, Memegc.fp_memegc_wr32);
        st32(vacctbl + 11 * VACCTBL.SIZEOF + VACCTBL.rd8, Memegc.fp_memegc_rd8);
        st32(vacctbl + 11 * VACCTBL.SIZEOF + VACCTBL.wr8, Memegc.fp_memegc_wr8);
        st32(vacctbl + 11 * VACCTBL.SIZEOF + VACCTBL.rd16, Memegc.fp_memegc_rd16);
        st32(vacctbl + 11 * VACCTBL.SIZEOF + VACCTBL.wr16, Memegc.fp_memegc_wr16);
        st32(vacctbl + 11 * VACCTBL.SIZEOF + VACCTBL.rd32, Memegc.fp_memegc_rd32);
        st32(vacctbl + 11 * VACCTBL.SIZEOF + VACCTBL.wr32, Memegc.fp_memegc_wr32);
        st32(vacctbl + 12 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram0_rd8);
        st32(vacctbl + 12 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memrmw0_wr8);
        st32(vacctbl + 12 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram0_rd16);
        st32(vacctbl + 12 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memrmw0_wr16);
        st32(vacctbl + 12 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram0_rd32);
        st32(vacctbl + 12 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memrmw0_wr32);
        st32(vacctbl + 13 * VACCTBL.SIZEOF + VACCTBL.rd8, Memvram.fp_memvram1_rd8);
        st32(vacctbl + 13 * VACCTBL.SIZEOF + VACCTBL.wr8, Memvram.fp_memrmw1_wr8);
        st32(vacctbl + 13 * VACCTBL.SIZEOF + VACCTBL.rd16, Memvram.fp_memvram1_rd16);
        st32(vacctbl + 13 * VACCTBL.SIZEOF + VACCTBL.wr16, Memvram.fp_memrmw1_wr16);
        st32(vacctbl + 13 * VACCTBL.SIZEOF + VACCTBL.rd32, Memvram.fp_memvram1_rd32);
        st32(vacctbl + 13 * VACCTBL.SIZEOF + VACCTBL.wr32, Memvram.fp_memrmw1_wr32);
        st32(vacctbl + 14 * VACCTBL.SIZEOF + VACCTBL.rd8, Memegc.fp_memegc_rd8);
        st32(vacctbl + 14 * VACCTBL.SIZEOF + VACCTBL.wr8, Memegc.fp_memegc_wr8);
        st32(vacctbl + 14 * VACCTBL.SIZEOF + VACCTBL.rd16, Memegc.fp_memegc_rd16);
        st32(vacctbl + 14 * VACCTBL.SIZEOF + VACCTBL.wr16, Memegc.fp_memegc_wr16);
        st32(vacctbl + 14 * VACCTBL.SIZEOF + VACCTBL.rd32, Memegc.fp_memegc_rd32);
        st32(vacctbl + 14 * VACCTBL.SIZEOF + VACCTBL.wr32, Memegc.fp_memegc_wr32);
        st32(vacctbl + 15 * VACCTBL.SIZEOF + VACCTBL.rd8, Memegc.fp_memegc_rd8);
        st32(vacctbl + 15 * VACCTBL.SIZEOF + VACCTBL.wr8, Memegc.fp_memegc_wr8);
        st32(vacctbl + 15 * VACCTBL.SIZEOF + VACCTBL.rd16, Memegc.fp_memegc_rd16);
        st32(vacctbl + 15 * VACCTBL.SIZEOF + VACCTBL.wr16, Memegc.fp_memegc_wr16);
        st32(vacctbl + 15 * VACCTBL.SIZEOF + VACCTBL.rd32, Memegc.fp_memegc_rd32);
        st32(vacctbl + 15 * VACCTBL.SIZEOF + VACCTBL.wr32, Memegc.fp_memegc_wr32);
        init32(memfnf + MEMFNF.rd8, Memvga.fp_memvgaf_rd8, Memvga.fp_memvgaf_rd8, Memvga.fp_memvgaf_rd8, Memvga.fp_memvgaf_rd8, fp_memnc_rd8, fp_memsys_rd8, fp_memsys_rd8, fp_memsys_rd8);
        init32(memfnf + MEMFNF.wr8, Memvga.fp_memvgaf_wr8, Memvga.fp_memvgaf_wr8, Memvga.fp_memvgaf_wr8, Memvga.fp_memvgaf_wr8, fp_memnc_wr8, fp_memsys_wr8, fp_memsys_wr8, fp_memsys_wr8);
        init32(memfnf + MEMFNF.rd16, Memvga.fp_memvgaf_rd16, Memvga.fp_memvgaf_rd16, Memvga.fp_memvgaf_rd16, Memvga.fp_memvgaf_rd16, fp_memnc_rd16, fp_memsys_rd16, fp_memsys_rd16, fp_memsys_rd16);
        init32(memfnf + MEMFNF.wr16, Memvga.fp_memvgaf_wr16, Memvga.fp_memvgaf_wr16, Memvga.fp_memvgaf_wr16, Memvga.fp_memvgaf_wr16, fp_memnc_wr16, fp_memsys_wr16, fp_memsys_wr16, fp_memsys_wr16);
        init32(memfnf + MEMFNF.rd32, Memvga.fp_memvgaf_rd32, Memvga.fp_memvgaf_rd32, Memvga.fp_memvgaf_rd32, Memvga.fp_memvgaf_rd32, fp_memnc_rd32, fp_memsys_rd32, fp_memsys_rd32, fp_memsys_rd32);
        init32(memfnf + MEMFNF.wr32, Memvga.fp_memvgaf_wr32, Memvga.fp_memvgaf_wr32, Memvga.fp_memvgaf_wr32, Memvga.fp_memvgaf_wr32, fp_memnc_wr32, fp_memsys_wr32, fp_memsys_wr32, fp_memsys_wr32);
    }

    public static int memp_fastmmio_block_end(int address) {
        if (Integer.compareUnsigned(address, 0x00100000) < 0) {
            return address | (1 << 12) - 1;
        }
        if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            return address | (1 << 16) - 1;
        }
        return address | (1 << 20) - 1;
    }

    /**
     * 指定アドレスが直接アクセス可能かどうか調べる　OK=0、不可=0以外
     */
    public static int memp_fastmmio_addr_is_marked(int address) {
        if (Integer.compareUnsigned(address, 0x00100000) < 0) {
            return 1;
        }
        if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            return ld32(memp_fastmmio_mid + (address - 0x00100000 >>> 16) * 4) != 0 ? 1 : 0;
        }
        return ld32(memp_fastmmio_high + (address >>> 20) * 4) != 0 ? 1 : 0;
    }

    /**
     * 指定アドレス範囲が直接アクセス可能かどうか調べる　OK=0、不可=0以外
     */
    public static int memp_fastmmio_range_is_marked(int address, int size) {
        // XXX: 開始アドレスしか見ていないので途中からMMIOアドレスに入るとおかしくなるがそんな変なアクセスはしないと信じる → 残念ながらありました
        // return memp_fastmmio_addr_is_marked(address);
        // 厳密に判定したければこっち
        return memp_fastmmio_addr_is_marked(address) != 0 || memp_fastmmio_addr_is_marked(address + size - 1) != 0 ? 1 : 0;
    }

    /**
     * MMIOアクセステーブル　インクリメント
     */
    public static void memp_fastmmio_block_inc(int address) {
        int idx = 0;
        if (Integer.compareUnsigned(address, 0x00100000) < 0) {
            // 特殊判定されるので登録不要
            // idx = (UINT)(address >> MEMP_FASTMMIO_LOW_SHIFT);
            // if (memp_fastmmio_low[idx] != 0xff) memp_fastmmio_low[idx]++;
            return;
        }
        if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            idx = address - 0x00100000 >>> 16;
            if (ld32(memp_fastmmio_mid + idx * 4) != 0xffffffff) {
                st32(memp_fastmmio_mid + idx * 4, ld32(memp_fastmmio_mid + idx * 4) + 1);
            }
            return;
        }
        idx = address >>> 20;
        if (ld32(memp_fastmmio_high + idx * 4) != 0xffffffff) {
            st32(memp_fastmmio_high + idx * 4, ld32(memp_fastmmio_high + idx * 4) + 1);
        }
    }

    /**
     * MMIOアクセステーブル　デクリメント
     */
    public static void memp_fastmmio_block_dec(int address) {
        int idx = 0;
        if (Integer.compareUnsigned(address, 0x00100000) < 0) {
            // 特殊判定されるので登録不要
            // idx = (UINT)(address >> MEMP_FASTMMIO_LOW_SHIFT);
            // if (memp_fastmmio_low[idx] != 0) memp_fastmmio_low[idx]--;
            return;
        }
        if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            idx = address - 0x00100000 >>> 16;
            if (ld32(memp_fastmmio_mid + idx * 4) != 0) {
                st32(memp_fastmmio_mid + idx * 4, ld32(memp_fastmmio_mid + idx * 4) - 1);
            }
            return;
        }
        idx = address >>> 20;
        if (ld32(memp_fastmmio_high + idx * 4) != 0) {
            st32(memp_fastmmio_high + idx * 4, ld32(memp_fastmmio_high + idx * 4) - 1);
        }
    }

    /**
     * MMIOアクセスマップに直接アクセス不可領域を登録　カウンタ管理なので重複登録されてもよい
     */
    public static void memp_mmio_range_add(int address, int leng) {
        int end = 0;
        int bend = 0;
        if (leng == 0) {
            return;
        }
        end = address + leng - 1;
        if (Integer.compareUnsigned(end, address) < 0) {
            end = 0xffffffff;
        }
        for (; ; ) {
            memp_fastmmio_block_inc(address);
            bend = memp_fastmmio_block_end(address);
            if (Integer.compareUnsigned(bend, end) >= 0 || bend == 0xffffffff) {
                break;
            }
            address = bend + 1;
        }
        Paging.tlb_flush_all();
    }

    /**
     * MMIOアクセスマップから直接アクセス不可領域を削除
     */
    public static void memp_mmio_range_remove(int address, int leng) {
        int end = 0;
        int bend = 0;
        if (leng == 0) {
            return;
        }
        end = address + leng - 1;
        if (Integer.compareUnsigned(end, address) < 0) {
            end = 0xffffffff;
        }
        for (; ; ) {
            memp_fastmmio_block_dec(address);
            bend = memp_fastmmio_block_end(address);
            if (Integer.compareUnsigned(bend, end) >= 0 || bend == 0xffffffff) {
                break;
            }
            address = bend + 1;
        }
        Paging.tlb_flush_all();
    }

    /**
     * MMIOアクセスマップ初期化　ついでに怪しい領域は先に登録しておく
     */
    public static void memp_mmio_map_reset() {
        // ZeroMemory(memp_fastmmio_low, sizeof(memp_fastmmio_low));
        Libc.memset(memp_fastmmio_mid, 0, 960);
        Libc.memset(memp_fastmmio_high, 0, 16384);
        // 駄目な可能性がある範囲は事前登録
        memp_mmio_range_add(0x0a0000, 0x110000 - 0x0a0000);
        // I286_MEMWRITEMAX 〜 USE_HIMEM
        memp_mmio_range_add(0x0a4000, 0x110000 - 0x0a4000);
        // I286_MEMREADMAX 〜 USE_HIMEM
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb), 0x110000) > 0) {
            if (Integer.compareUnsigned(0x00f00000, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) > 0) {
                memp_mmio_range_add(ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb), 0x00f00000 - ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb));
            }
            memp_mmio_range_add(0x00f00000, 0x01000000 - 0x00f00000);
        }
        if (ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb) != 0) {
            memp_mmio_range_add(ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb), 0 - ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb));
        } else if (ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb) != 0) {
            memp_mmio_range_add(ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb), 0 - ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb));
        } else {
            memp_mmio_range_add(0x110000, 0 - 0x110000);
        }
        memp_mmio_range_add(0xfff00000, 0xfff80000 - 0xfff00000);
    }

    /**
     * ページング時にメモリ直接アクセス可能かどうか調べて可能ならポインタを返す。不可ならNULLを返す。
     * 複雑な判定は止めて少しでも怪しければNULLを返す
     */
    public static int memp_get_direct_host_page(int address) {
        if (Integer.compareUnsigned(address, 0x0a0000) < 0 && Integer.compareUnsigned(address + 0x1000, 0x0a0000) < 0) {
            return mem + address;
        }
        address &= ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        address &= 0xfffff000;
        // NG領域を事前判定
        if (ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) == 0) {
            return 0;
        }
        if (Integer.compareUnsigned(address, 0x110000) < 0) {
            return 0;
        }
        if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) >= 0) {
            // 16MB以内メモリ領域を超えていたら追加判定
            if (Integer.compareUnsigned(address, 0x00100000) < 0) {
                return 0;
            }
            if (Integer.compareUnsigned(address + 0x1000, address) < 0) {
                return 0;
            }
            if (Integer.compareUnsigned(address + 0x1000, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) > 0) {
                return 0;
            }
        }
        // 高速MMIOアクセステーブルで判定
        if (memp_fastmmio_addr_is_marked(address) != 0 || memp_fastmmio_addr_is_marked(address + (0x1000 - 1)) != 0) {
            return 0;
        }
        return ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address;
    }

    /**
     * ---- MAIN
     */
    public static int memmain_rd8(int address) {
        return ldu8(mem + address);
    }

    public static int memmain_rd16(int address) {
        int ptr = 0;
        ptr = mem + address;
        return ldu8(ptr) | ldu8(ptr + 1) << 8;
    }

    public static int memmain_rd32(int address) {
        int ptr = 0;
        ptr = mem + address;
        return ldu8(ptr) | ldu8(ptr + 1) << 8 | ldu8(ptr + 2) << 16 | ldu8(ptr + 3) << 24;
    }

    public static void memmain_wr8(int address, int value) {
        st8(mem + address, value);
    }

    public static void memmain_wr16(int address, int value) {
        int ptr = 0;
        ptr = mem + address;
        st8(ptr, value & 0xff);
        st8(ptr + 1, value >> 8);
    }

    public static void memmain_wr32(int address, int value) {
        int ptr = 0;
        ptr = mem + address;
        st8(ptr, value & 0xff);
        st8(ptr + 1, value >>> 8 & 0xff);
        st8(ptr + 2, value >>> 16 & 0xff);
        st8(ptr + 3, value >>> 24);
    }

    /**
     * ---- N/C
     */
    public static int memnc_rd8(int address) {
        return 0xff;
    }

    public static int memnc_rd16(int address) {
        return 0xffff;
    }

    public static int memnc_rd32(int address) {
        return 0xffffffff;
    }

    public static void memnc_wr8(int address, int value) {
    }

    public static void memnc_wr16(int address, int value) {
    }

    public static void memnc_wr32(int address, int value) {
    }

    public static void memm_arch(int type) {
        int mm = 0;
        mm = mmaptbl + (type & 1) * MMAPTBL.SIZEOF;
        st32(memfn0 + MEMFN0.rd8 + 116, ld32(mm + MMAPTBL.brd8));
        st32(memfn0 + MEMFN0.rd8 + 120, ld32(mm + MMAPTBL.brd8));
        st32(memfn0 + MEMFN0.rd8 + 124, ld32(mm + MMAPTBL.ird8));
        st32(memfn0 + MEMFN0.wr8 + 116, ld32(mm + MMAPTBL.bwr8));
        st32(memfn0 + MEMFN0.wr8 + 120, ld32(mm + MMAPTBL.bwr8));
        st32(memfn0 + MEMFN0.wr8 + 124, ld32(mm + MMAPTBL.bwr8));
        st32(memfn0 + MEMFN0.rd16 + 116, ld32(mm + MMAPTBL.brd16));
        st32(memfn0 + MEMFN0.rd16 + 120, ld32(mm + MMAPTBL.brd16));
        st32(memfn0 + MEMFN0.rd16 + 124, ld32(mm + MMAPTBL.ird16));
        st32(memfn0 + MEMFN0.wr16 + 116, ld32(mm + MMAPTBL.bwr16));
        st32(memfn0 + MEMFN0.wr16 + 120, ld32(mm + MMAPTBL.bwr16));
        st32(memfn0 + MEMFN0.wr16 + 124, ld32(mm + MMAPTBL.bwr16));
        st32(memfn0 + MEMFN0.rd32 + 116, ld32(mm + MMAPTBL.brd32));
        st32(memfn0 + MEMFN0.rd32 + 120, ld32(mm + MMAPTBL.brd32));
        st32(memfn0 + MEMFN0.rd32 + 124, ld32(mm + MMAPTBL.ird32));
        st32(memfn0 + MEMFN0.wr32 + 116, ld32(mm + MMAPTBL.bwr32));
        st32(memfn0 + MEMFN0.wr32 + 120, ld32(mm + MMAPTBL.bwr32));
        st32(memfn0 + MEMFN0.wr32 + 124, ld32(mm + MMAPTBL.bwr32));
    }

    public static void memm_vram(int func) {
        int vacc = 0;
        if ((func & 0x20) == 0) {
            // defined(SUPPORT_PC9821)
            vacc = vacctbl + (func & 0x0f) * VACCTBL.SIZEOF;
            st32(memfn0 + MEMFN0.rd8 + 84, ld32(vacc + VACCTBL.rd8));
            st32(memfn0 + MEMFN0.rd8 + 88, ld32(vacc + VACCTBL.rd8));
            st32(memfn0 + MEMFN0.rd8 + 92, ld32(vacc + VACCTBL.rd8));
            st32(memfn0 + MEMFN0.rd8 + 112, ld32(vacc + VACCTBL.rd8));
            st32(memfn0 + MEMFN0.wr8 + 84, ld32(vacc + VACCTBL.wr8));
            st32(memfn0 + MEMFN0.wr8 + 88, ld32(vacc + VACCTBL.wr8));
            st32(memfn0 + MEMFN0.wr8 + 92, ld32(vacc + VACCTBL.wr8));
            st32(memfn0 + MEMFN0.wr8 + 112, ld32(vacc + VACCTBL.wr8));
            st32(memfn0 + MEMFN0.rd16 + 84, ld32(vacc + VACCTBL.rd16));
            st32(memfn0 + MEMFN0.rd16 + 88, ld32(vacc + VACCTBL.rd16));
            st32(memfn0 + MEMFN0.rd16 + 92, ld32(vacc + VACCTBL.rd16));
            st32(memfn0 + MEMFN0.rd16 + 112, ld32(vacc + VACCTBL.rd16));
            st32(memfn0 + MEMFN0.wr16 + 84, ld32(vacc + VACCTBL.wr16));
            st32(memfn0 + MEMFN0.wr16 + 88, ld32(vacc + VACCTBL.wr16));
            st32(memfn0 + MEMFN0.wr16 + 92, ld32(vacc + VACCTBL.wr16));
            st32(memfn0 + MEMFN0.wr16 + 112, ld32(vacc + VACCTBL.wr16));
            st32(memfn0 + MEMFN0.rd32 + 84, ld32(vacc + VACCTBL.rd32));
            st32(memfn0 + MEMFN0.rd32 + 88, ld32(vacc + VACCTBL.rd32));
            st32(memfn0 + MEMFN0.rd32 + 92, ld32(vacc + VACCTBL.rd32));
            st32(memfn0 + MEMFN0.rd32 + 112, ld32(vacc + VACCTBL.rd32));
            st32(memfn0 + MEMFN0.wr32 + 84, ld32(vacc + VACCTBL.wr32));
            st32(memfn0 + MEMFN0.wr32 + 88, ld32(vacc + VACCTBL.wr32));
            st32(memfn0 + MEMFN0.wr32 + 92, ld32(vacc + VACCTBL.wr32));
            st32(memfn0 + MEMFN0.wr32 + 112, ld32(vacc + VACCTBL.wr32));
            if ((func & 1 << Vram_h.VOPBIT_ANALOG) == 0) {
                // digital
                st32(memfn0 + MEMFN0.rd8 + 112, fp_memnc_rd8);
                st32(memfn0 + MEMFN0.wr8 + 112, fp_memnc_wr8);
                st32(memfn0 + MEMFN0.rd16 + 112, fp_memnc_rd16);
                st32(memfn0 + MEMFN0.wr16 + 112, fp_memnc_wr16);
                st32(memfn0 + MEMFN0.rd32 + 112, fp_memnc_rd32);
                st32(memfn0 + MEMFN0.wr32 + 112, fp_memnc_wr32);
            }
        } else {
            st32(memfn0 + MEMFN0.rd8 + 84, Memvga.fp_memvga0_rd8);
            st32(memfn0 + MEMFN0.rd8 + 88, Memvga.fp_memvga1_rd8);
            st32(memfn0 + MEMFN0.rd8 + 92, fp_memnc_rd8);
            st32(memfn0 + MEMFN0.rd8 + 112, Memvga.fp_memvgaio_rd8);
            st32(memfn0 + MEMFN0.wr8 + 84, Memvga.fp_memvga0_wr8);
            st32(memfn0 + MEMFN0.wr8 + 88, Memvga.fp_memvga1_wr8);
            st32(memfn0 + MEMFN0.wr8 + 92, fp_memnc_wr8);
            st32(memfn0 + MEMFN0.wr8 + 112, Memvga.fp_memvgaio_wr8);
            st32(memfn0 + MEMFN0.rd16 + 84, Memvga.fp_memvga0_rd16);
            st32(memfn0 + MEMFN0.rd16 + 88, Memvga.fp_memvga1_rd16);
            st32(memfn0 + MEMFN0.rd16 + 92, fp_memnc_rd16);
            st32(memfn0 + MEMFN0.rd16 + 112, Memvga.fp_memvgaio_rd16);
            st32(memfn0 + MEMFN0.wr16 + 84, Memvga.fp_memvga0_wr16);
            st32(memfn0 + MEMFN0.wr16 + 88, Memvga.fp_memvga1_wr16);
            st32(memfn0 + MEMFN0.wr16 + 92, fp_memnc_wr16);
            st32(memfn0 + MEMFN0.wr16 + 112, Memvga.fp_memvgaio_wr16);
            st32(memfn0 + MEMFN0.rd32 + 84, Memvga.fp_memvga0_rd32);
            st32(memfn0 + MEMFN0.rd32 + 88, Memvga.fp_memvga1_rd32);
            st32(memfn0 + MEMFN0.rd32 + 92, fp_memnc_rd32);
            st32(memfn0 + MEMFN0.rd32 + 112, Memvga.fp_memvgaio_rd32);
            st32(memfn0 + MEMFN0.wr32 + 84, Memvga.fp_memvga0_wr32);
            st32(memfn0 + MEMFN0.wr32 + 88, Memvga.fp_memvga1_wr32);
            st32(memfn0 + MEMFN0.wr32 + 92, fp_memnc_wr32);
            st32(memfn0 + MEMFN0.wr32 + 112, Memvga.fp_memvgaio_wr32);
        }
    }

    public static int memsys_rd8(int address) {
        address -= 0xf00000;
        return Fn.I_I(ld32(memfn0 + MEMFN0.rd8 + (address >>> 15) * 4)).call(address);
    }

    public static int memsys_rd16(int address) {
        address -= 0xf00000;
        return Fn.I_I(ld32(memfn0 + MEMFN0.rd16 + (address >>> 15) * 4)).call(address);
    }

    public static int memsys_rd32(int address) {
        address -= 0xf00000;
        return Fn.I_I(ld32(memfn0 + MEMFN0.rd32 + (address >>> 15) * 4)).call(address);
    }

    public static void memsys_wr8(int address, int value) {
        address -= 0xf00000;
        Fn.V_II(ld32(memfn0 + MEMFN0.wr8 + (address >>> 15) * 4)).call(address, value);
    }

    public static void memsys_wr16(int address, int value) {
        address -= 0xf00000;
        Fn.V_II(ld32(memfn0 + MEMFN0.wr16 + (address >>> 15) * 4)).call(address, value);
    }

    public static void memsys_wr32(int address, int value) {
        address -= 0xf00000;
        Fn.V_II(ld32(memfn0 + MEMFN0.wr32 + (address >>> 15) * 4)).call(address, value);
    }

    /**
     * ----- slow版 fastで処理される部分は省略されているので、fast版からの呼び出しのみ可能
     */
    public static int memp_read8_slow(int address) {
        final int fp = enter(16);
        {
            final int retValue_p = fp + 0;
            if (Ga1280a.ga1280a_memp_try_read8(address, retValue_p) != 0) {
                return leave(fp + 16, ldu8(retValue_p));
            }
        }
        if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
            int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
            int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
            int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
            if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                    return leave(fp + 16, Cirrus_vga.cirrus_linear_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                    return leave(fp + 16, Cirrus_vga.cirrus_linear_bitblt_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                } else {
                    leave(fp + 16);
                    return 0xff;
                }
            } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) & 0xfff00000) != 0xf00000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                    return leave(fp + 16, Fn.I_II(ld32(Cirrus_vga.cirrus_mmio_read)).call(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                }
            }
            if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                if (vramWndAddr != 0) {
                    if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                        if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                        } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                            }
                        }
                    }
                }
                if (vramWndAddr3 != 0) {
                    int addr3 = address;
                    if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0 && (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd3_readb(Cirrus_vga.cirrusvga_opaque, addr3) & 0xff);
                    }
                }
                if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                    int addr2 = address;
                    if ((vramWndAddr2 & 0xfff00000) == 0) {
                        int addrtmp = addr2 & 0xfff80000;
                        if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                            // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                            addr2 = addr2 & 0xfffff;
                        }
                    }
                    if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd_readb(Cirrus_vga.cirrusvga_opaque, addr2) & 0xff);
                    }
                }
            }
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(address, 0x110000) < 0) {
            return leave(fp + 16, Fn.I_I(ld32(memfn0 + MEMFN0.rd8 + (address >>> 15) * 4)).call(address));
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
            return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address));
        } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            leave(fp + 16);
            return 0xff;
        } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            return leave(fp + 16, Fn.I_I(ld32(memfnf + MEMFNF.rd8 + (address >>> 17 & 7) * 4)).call(address));
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
            return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address));
        } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
            return leave(fp + 16, Memvga.memvgaf_rd8(address));
        } else {
            // TRACEOUT(("out of mem (read8): %x", address));
            leave(fp + 16);
            return 0xff;
        }
    }

    public static int memp_read16_slow(int address) {
        final int fp = enter(16);
        int ret = 0;
        if ((address + 1 & 0x7fff) != 0) {
            // non 32kb boundary
            {
                final int retValue_p = fp + 0;
                if (Ga1280a.ga1280a_memp_try_read16(address, retValue_p) != 0) {
                    return leave(fp + 16, ldu16(retValue_p));
                }
            }
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                    int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                    if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                    } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_bitblt_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                    } else {
                        leave(fp + 16);
                        return 0xffff;
                    }
                } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) & 0xfff00000) != 0xf00000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        return leave(fp + 16, Fn.I_II(ld32(Cirrus_vga.cirrus_mmio_read + 4)).call(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                    }
                }
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                    if (vramWndAddr != 0) {
                        if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                            } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                    return leave(fp + 16, Cirrus_vga.cirrus_linear_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                                }
                            }
                        }
                    }
                    if (vramWndAddr3 != 0) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0 && (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd3_readw(Cirrus_vga.cirrusvga_opaque, addr3) & 0xffff);
                        }
                    }
                    if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        int addr2 = address;
                        if ((vramWndAddr2 & 0xfff00000) == 0) {
                            int addrtmp = addr2 & 0xfff80000;
                            if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                addr2 = addr2 & 0xfffff;
                            }
                        }
                        if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd_readw(Cirrus_vga.cirrusvga_opaque, addr2) & 0xffff);
                        }
                    }
                }
            }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                return leave(fp + 16, Fn.I_I(ld32(memfn0 + MEMFN0.rd16 + (address >>> 15) * 4)).call(address));
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                leave(fp + 16);
                return 0xffff;
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                return leave(fp + 16, Fn.I_I(ld32(memfnf + MEMFNF.rd16 + (address >>> 17 & 7) * 4)).call(address));
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                return leave(fp + 16, Memvga.memvgaf_rd16(address));
            } else {
                // TRACEOUT(("out of mem (read16): %x", address));
                leave(fp + 16);
                return 0xffff;
            }
        } else {
            ret = memp_read8_fast(address + 0);
            ret = ret | memp_read8_fast(address + 1) << 8;
            leave(fp + 16);
            return ret;
        }
    }

    public static int memp_read32_slow(int address) {
        final int fp = enter(16);
        int ret = 0;
        if ((address & 0x7fff) <= 0x8000 - 4) {
            // non 32kb boundary
            {
                final int retValue_p = fp + 0;
                if (Ga1280a.ga1280a_memp_try_read32(address, retValue_p) != 0) {
                    return leave(fp + 16, ld32(retValue_p));
                }
            }
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                    int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                    if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_readl(Cirrus_vga.cirrusvga_opaque, address));
                    } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_bitblt_readl(Cirrus_vga.cirrusvga_opaque, address));
                    } else {
                        leave(fp + 16);
                        return 0xffffffff;
                    }
                } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) & 0xfff00000) != 0xf00000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        return leave(fp + 16, Fn.I_II(ld32(Cirrus_vga.cirrus_mmio_read + 8)).call(Cirrus_vga.cirrusvga_opaque, address));
                    }
                }
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                    if (vramWndAddr != 0) {
                        if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_readl(Cirrus_vga.cirrusvga_opaque, address));
                            } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                    return leave(fp + 16, Cirrus_vga.cirrus_linear_readl(Cirrus_vga.cirrusvga_opaque, address));
                                }
                            }
                        }
                    }
                    if (vramWndAddr3 != 0) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0 && (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd3_readl(Cirrus_vga.cirrusvga_opaque, addr3));
                        }
                    }
                    if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        int addr2 = address;
                        if ((vramWndAddr2 & 0xfff00000) == 0) {
                            int addrtmp = addr2 & 0xfff80000;
                            if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                addr2 = addr2 & 0xfffff;
                            }
                        }
                        if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd_readl(Cirrus_vga.cirrusvga_opaque, addr2));
                        }
                    }
                }
            }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                return leave(fp + 16, Fn.I_I(ld32(memfn0 + MEMFN0.rd32 + (address >>> 15) * 4)).call(address));
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                leave(fp + 16);
                return 0xffff;
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                return leave(fp + 16, Fn.I_I(ld32(memfnf + MEMFNF.rd32 + (address >>> 17 & 7) * 4)).call(address));
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                return leave(fp + 16, Memvga.memvgaf_rd32(address));
            } else {
                // TRACEOUT(("out of mem (read32): %x", address));
                leave(fp + 16);
                return 0xffffffff;
            }
        } else {
            if ((address & 1) == 0) {
                ret = memp_read16_fast(address + 0);
                ret |= memp_read16_fast(address + 2) << 16;
            } else {
                ret = memp_read8_fast(address + 0);
                ret |= memp_read16_fast(address + 1) << 8;
                ret |= memp_read8_fast(address + 3) << 24;
            }
            leave(fp + 16);
            return ret;
        }
    }

    public static int memp_read8_codefetch_slow(int address) {
        // if(pcidev.bios32entrypoint <= address && address < pcidev.bios32entrypoint + sizeof(pcidev.biosdata.data8)){
        // printf("BIOS32 (read8): %x");
        // }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(address, 0x110000) < 0) {
            return Fn.I_I(ld32(memfn0 + MEMFN0.rd8 + (address >>> 15) * 4)).call(address);
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
            return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address);
        } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            return 0xff;
        } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            return Fn.I_I(ld32(memfnf + MEMFNF.rd8 + (address >>> 17 & 7) * 4)).call(address);
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
            return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address);
        } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
            return Memvga.memvgaf_rd8(address);
        } else {
            // TRACEOUT(("out of mem (read8): %x", address));
            return 0xff;
        }
    }

    public static int memp_read16_codefetch_slow(int address) {
        int ret = 0;
        if ((address + 1 & 0x7fff) != 0) {
            // non 32kb boundary
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                return Fn.I_I(ld32(memfn0 + MEMFN0.rd16 + (address >>> 15) * 4)).call(address);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8;
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                return 0xffff;
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                return Fn.I_I(ld32(memfnf + MEMFNF.rd16 + (address >>> 17 & 7) * 4)).call(address);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8;
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                return Memvga.memvgaf_rd16(address);
            } else {
                // TRACEOUT(("out of mem (read16): %x", address));
                return 0xffff;
            }
        } else {
            ret = memp_read8_fast(address + 0);
            ret = ret | memp_read8_fast(address + 1) << 8;
            return ret;
        }
    }

    public static int memp_read32_codefetch_slow(int address) {
        int ret = 0;
        if ((address & 0x7fff) <= 0x8000 - 4) {
            // non 32kb boundary
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                return Fn.I_I(ld32(memfn0 + MEMFN0.rd32 + (address >>> 15) * 4)).call(address);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24;
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                return 0xffff;
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                return Fn.I_I(ld32(memfnf + MEMFNF.rd32 + (address >>> 17 & 7) * 4)).call(address);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24;
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                return Memvga.memvgaf_rd32(address);
            } else {
                // TRACEOUT(("out of mem (read32): %x", address));
                return 0xffffffff;
            }
        } else {
            if ((address & 1) == 0) {
                ret = memp_read16_fast(address + 0);
                ret |= memp_read16_fast(address + 2) << 16;
            } else {
                ret = memp_read8_fast(address + 0);
                ret |= memp_read16_fast(address + 1) << 8;
                ret |= memp_read8_fast(address + 3) << 24;
            }
            return ret;
        }
    }

    public static void memp_write8_slow(int address, int value) {
        if (Ga1280a.ga1280a_memp_try_write8(address, value) != 0) {
            return;
        }
        if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
            int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
            int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
            int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
            if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                    Cirrus_vga.cirrus_linear_writeb(Cirrus_vga.cirrusvga_opaque, address, value);
                } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                    Cirrus_vga.cirrus_linear_bitblt_writeb(Cirrus_vga.cirrusvga_opaque, address, value);
                }
                return;
            } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                Fn.V_III(ld32(Cirrus_vga.cirrus_mmio_write)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                    return;
                }
            }
            // if(TEST_START_ADDR < address && address <= TEST_END_ADDR){
            // printf("%d: %d¥n", address, value);
            // }
            // PC/AT互換機 標準VGA相当 書き込み限定で許可
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 && vramWndAddr3 == 0xa0000) {
                int addr3 = address;
                if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                    Cirrus_vga.cirrus_vga_mem_writeb(Cirrus_vga.cirrusvga_opaque, addr3, value);
                    vramWndAddr3 = 0;
                }
            }
            if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                if (vramWndAddr != 0) {
                    if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                        if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                            Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                            return;
                        } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                return;
                            }
                        }
                    }
                }
                if (vramWndAddr3 != 0) {
                    int addr3 = address;
                    if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                        Cirrus_vga.cirrus_linear_memwnd3_writeb(Cirrus_vga.cirrusvga_opaque, addr3, value);
                    }
                }
                if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                    int addr2 = address;
                    if ((vramWndAddr2 & 0xfff00000) == 0) {
                        int addrtmp = addr2 & 0xfff80000;
                        if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                            // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                            addr2 = addr2 & 0xfffff;
                        }
                    }
                    if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                        Cirrus_vga.cirrus_linear_memwnd_writeb(Cirrus_vga.cirrusvga_opaque, addr2, value);
                    }
                }
            }
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(address, 0x110000) < 0) {
            Fn.V_II(ld32(memfn0 + MEMFN0.wr8 + (address >>> 15) * 4)).call(address, value);
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
            st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
        } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
        } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            Fn.V_II(ld32(memfnf + MEMFNF.wr8 + (address >>> 17 & 7) * 4)).call(address, value);
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
            st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
        } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
            Memvga.memvgaf_wr8(address, value);
        } else {
        }
    }

    public static void memp_write16_slow(int address, int value) {
        if ((address + 1 & 0x7fff) != 0) {
            // non 32kb boundary
            if (Ga1280a.ga1280a_memp_try_write16(address, value) != 0) {
                return;
            }
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                    int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                    if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                        Cirrus_vga.cirrus_linear_writew(Cirrus_vga.cirrusvga_opaque, address, value);
                    } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                        Cirrus_vga.cirrus_linear_bitblt_writew(Cirrus_vga.cirrusvga_opaque, address, value);
                    }
                    return;
                } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                    Fn.V_III(ld32(Cirrus_vga.cirrus_mmio_write + 4)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                        return;
                    }
                }
                // if(TEST_START_ADDR < address && address <= TEST_END_ADDR){
                // printf("%d: %d¥n", address, value);
                // }
                // PC/AT互換機 標準VGA相当 書き込み限定で許可
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 && vramWndAddr3 == 0xa0000) {
                    int addr3 = address;
                    if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                        Cirrus_vga.cirrus_vga_mem_writew(Cirrus_vga.cirrusvga_opaque, addr3, value);
                        vramWndAddr3 = 0;
                    }
                }
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                    if (vramWndAddr != 0) {
                        if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 4)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                return;
                            } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                    Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 4)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                    return;
                                }
                            }
                        }
                    }
                    if (vramWndAddr3 != 0) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                            Cirrus_vga.cirrus_linear_memwnd3_writew(Cirrus_vga.cirrusvga_opaque, addr3, value);
                        }
                    }
                    if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        int addr2 = address;
                        if ((vramWndAddr2 & 0xfff00000) == 0) {
                            int addrtmp = addr2 & 0xfff80000;
                            if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                addr2 = addr2 & 0xfffff;
                            }
                        }
                        if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                            Cirrus_vga.cirrus_linear_memwnd_writew(Cirrus_vga.cirrusvga_opaque, addr2, value);
                        }
                    }
                }
            }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                Fn.V_II(ld32(memfn0 + MEMFN0.wr16 + (address >>> 15) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                Fn.V_II(ld32(memfnf + MEMFNF.wr16 + (address >>> 17 & 7) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                Memvga.memvgaf_wr16(address, value);
            } else {
            }
        } else {
            memp_write8_fast(address + 0, value & 0xff);
            memp_write8_fast(address + 1, value >> 8);
        }
    }

    public static void memp_write32_slow(int address, int value) {
        if ((address & 0x7fff) <= 0x8000 - 4) {
            // non 32kb boundary
            if (Ga1280a.ga1280a_memp_try_write32(address, value) != 0) {
                return;
            }
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                    int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                    if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                        Cirrus_vga.cirrus_linear_writel(Cirrus_vga.cirrusvga_opaque, address, value);
                    } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                        Cirrus_vga.cirrus_linear_bitblt_writel(Cirrus_vga.cirrusvga_opaque, address, value);
                    }
                    return;
                } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                    Fn.V_III(ld32(Cirrus_vga.cirrus_mmio_write + 8)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                        return;
                    }
                }
                // if(TEST_START_ADDR < address && address <= TEST_END_ADDR){
                // printf("%d: %d¥n", address, value);
                // }
                // PC/AT互換機 標準VGA相当 書き込み限定で許可
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 && vramWndAddr3 == 0xa0000) {
                    int addr3 = address;
                    if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                        Cirrus_vga.cirrus_vga_mem_writel(Cirrus_vga.cirrusvga_opaque, addr3, value);
                        vramWndAddr3 = 0;
                    }
                }
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                    if (vramWndAddr != 0) {
                        if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 8)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                return;
                            } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                    Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 8)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                    return;
                                }
                            }
                        }
                    }
                    if (vramWndAddr3 != 0) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                            Cirrus_vga.cirrus_linear_memwnd3_writel(Cirrus_vga.cirrusvga_opaque, addr3, value);
                        }
                    }
                    if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        int addr2 = address;
                        if ((vramWndAddr2 & 0xfff00000) == 0) {
                            int addrtmp = addr2 & 0xfff80000;
                            if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                addr2 = addr2 & 0xfffff;
                            }
                        }
                        if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                            Cirrus_vga.cirrus_linear_memwnd_writel(Cirrus_vga.cirrusvga_opaque, addr2, value);
                        }
                    }
                }
            }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                Fn.V_II(ld32(memfn0 + MEMFN0.wr32 + (address >>> 15) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                Fn.V_II(ld32(memfnf + MEMFNF.wr32 + (address >>> 17 & 7) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                Memvga.memvgaf_wr32(address, value);
            } else {
            }
        } else {
            if ((address & 1) == 0) {
                memp_write16_fast(address + 0, value & 0xffff);
                memp_write16_fast(address + 2, value >>> 16);
            } else {
                memp_write8_fast(address + 0, value & 0xff);
                memp_write16_fast(address + 1, value >>> 8 & 0xffff);
                memp_write8_fast(address + 3, value >>> 24);
            }
        }
    }

    public static void memp_write8_paging_slow(int address, int value) {
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(address, 0x110000) < 0) {
            Fn.V_II(ld32(memfn0 + MEMFN0.wr8 + (address >>> 15) * 4)).call(address, value);
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
            st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
        } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
        } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
            Fn.V_II(ld32(memfnf + MEMFNF.wr8 + (address >>> 17 & 7) * 4)).call(address, value);
        } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
            st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
        } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
            Memvga.memvgaf_wr8(address, value);
        } else {
        }
    }

    public static void memp_write16_paging_slow(int address, int value) {
        if ((address + 1 & 0x7fff) != 0) {
            // non 32kb boundary
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                Fn.V_II(ld32(memfn0 + MEMFN0.wr16 + (address >>> 15) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                Fn.V_II(ld32(memfnf + MEMFNF.wr16 + (address >>> 17 & 7) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                Memvga.memvgaf_wr16(address, value);
            } else {
            }
        } else {
            memp_write8_paging(address + 0, value & 0xff);
            memp_write8_paging(address + 1, value >> 8);
        }
    }

    public static void memp_write32_paging_slow(int address, int value) {
        if ((address & 0x7fff) <= 0x8000 - 4) {
            // non 32kb boundary
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                Fn.V_II(ld32(memfn0 + MEMFN0.wr32 + (address >>> 15) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                Fn.V_II(ld32(memfnf + MEMFNF.wr32 + (address >>> 17 & 7) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                Memvga.memvgaf_wr32(address, value);
            } else {
            }
        } else {
            if ((address & 1) == 0) {
                memp_write16_paging(address + 0, value & 0xffff);
                memp_write16_paging(address + 2, value >>> 16);
            } else {
                memp_write8_paging(address + 0, value & 0xff);
                memp_write16_paging(address + 1, value >>> 8 & 0xffff);
                memp_write8_paging(address + 3, value >>> 24);
            }
        }
    }

    /**
     * ---- 通常メモリ読み込み関数
     */
    public static int memp_read8(int address) {
        final int fp = enter(16);
        // if (0xD4000 <= address && address <= 0xD5FFF) {
        // printf("GP-IB BIOS memread");
        // }
        // if (0x400 <= address && address <= 0x5ff) {
        // printf("BDA (read8): %x ret %x", address, mem[address]);
        // }
        // if (address == 0xf0000) {
        // printf("SYS (read8): %x ret %x", address, *((UINT8*)(mem+address)));
        // }
        if (Integer.compareUnsigned(address, 0x0a4000) < 0) {
            return leave(fp + 16, ldu8(mem + address));
        } else {
            {
                final int retValue_p = fp + 0;
                if (Ga1280a.ga1280a_memp_try_read8(address, retValue_p) != 0) {
                    return leave(fp + 16, ldu8(retValue_p));
                }
            }
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                    int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                    if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                    } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                        return leave(fp + 16, Cirrus_vga.cirrus_linear_bitblt_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                    } else {
                        leave(fp + 16);
                        return 0xff;
                    }
                } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) & 0xfff00000) != 0xf00000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        return leave(fp + 16, Fn.I_II(ld32(Cirrus_vga.cirrus_mmio_read)).call(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                    }
                }
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                    if (vramWndAddr != 0) {
                        if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                            } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                    return leave(fp + 16, Cirrus_vga.cirrus_linear_readb(Cirrus_vga.cirrusvga_opaque, address) & 0xff);
                                }
                            }
                        }
                    }
                    if (vramWndAddr3 != 0) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0 && (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd3_readb(Cirrus_vga.cirrusvga_opaque, addr3) & 0xff);
                        }
                    }
                    if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        int addr2 = address;
                        if ((vramWndAddr2 & 0xfff00000) == 0) {
                            int addrtmp = addr2 & 0xfff80000;
                            if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                addr2 = addr2 & 0xfffff;
                            }
                        }
                        if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd_readb(Cirrus_vga.cirrusvga_opaque, addr2) & 0xff);
                        }
                    }
                }
            }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                return leave(fp + 16, Fn.I_I(ld32(memfn0 + MEMFN0.rd8 + (address >>> 15) * 4)).call(address));
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address));
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                leave(fp + 16);
                return 0xff;
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                return leave(fp + 16, Fn.I_I(ld32(memfnf + MEMFNF.rd8 + (address >>> 17 & 7) * 4)).call(address));
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address));
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                return leave(fp + 16, Memvga.memvgaf_rd8(address));
            } else {
                // TRACEOUT(("out of mem (read8): %x", address));
                leave(fp + 16);
                return 0xff;
            }
        }
    }

    public static int memp_read16(int address) {
        final int fp = enter(16);
        int ret = 0;
        // if (address == 0xf0000) {
        // printf("SYS (read16): %x ret %x", address, *((UINT16*)(mem+address)));
        // }
        // if (0x400 <= address && address <= 0x5ff && address != 0x58a && address != 0x58b) {
        // printf("BDA (read16): %x ret %x", address, *((UINT16*)(mem+address)));
        // }
        if (Integer.compareUnsigned(address, 0x0a4000 - 1) < 0) {
            return leave(fp + 16, ldu8(mem + address) | ldu8(mem + address + 1) << 8);
        } else {
            if ((address + 1 & 0x7fff) != 0) {
                // non 32kb boundary
                {
                    final int retValue_p = fp + 0;
                    if (Ga1280a.ga1280a_memp_try_read16(address, retValue_p) != 0) {
                        return leave(fp + 16, ldu16(retValue_p));
                    }
                }
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                    int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                    int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                    int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                        int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                        if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                        } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_bitblt_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                        } else {
                            leave(fp + 16);
                            return 0xffff;
                        }
                    } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) & 0xfff00000) != 0xf00000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                            return leave(fp + 16, Fn.I_II(ld32(Cirrus_vga.cirrus_mmio_read + 4)).call(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                        }
                    }
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                        if (vramWndAddr != 0) {
                            if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                    return leave(fp + 16, Cirrus_vga.cirrus_linear_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                                } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                    if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                        return leave(fp + 16, Cirrus_vga.cirrus_linear_readw(Cirrus_vga.cirrusvga_opaque, address) & 0xffff);
                                    }
                                }
                            }
                        }
                        if (vramWndAddr3 != 0) {
                            int addr3 = address;
                            if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0 && (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd3_readw(Cirrus_vga.cirrusvga_opaque, addr3) & 0xffff);
                            }
                        }
                        if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                            int addr2 = address;
                            if ((vramWndAddr2 & 0xfff00000) == 0) {
                                int addrtmp = addr2 & 0xfff80000;
                                if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                    // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                    addr2 = addr2 & 0xfffff;
                                }
                            }
                            if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd_readw(Cirrus_vga.cirrusvga_opaque, addr2) & 0xffff);
                            }
                        }
                    }
                }
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    return leave(fp + 16, Fn.I_I(ld32(memfn0 + MEMFN0.rd16 + (address >>> 15) * 4)).call(address));
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8);
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                    leave(fp + 16);
                    return 0xffff;
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    return leave(fp + 16, Fn.I_I(ld32(memfnf + MEMFNF.rd16 + (address >>> 17 & 7) * 4)).call(address));
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8);
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    return leave(fp + 16, Memvga.memvgaf_rd16(address));
                } else {
                    // TRACEOUT(("out of mem (read16): %x", address));
                    leave(fp + 16);
                    return 0xffff;
                }
            } else {
                ret = memp_read8(address + 0);
                ret = ret | memp_read8(address + 1) << 8;
                leave(fp + 16);
                return ret;
            }
        }
    }

    public static int memp_read32(int address) {
        final int fp = enter(16);
        // UINT32	pos;
        int ret = 0;
        // if (0x400 <= address && address <= 0x5ff) {
        // printf("BDA (read32): %x ret %x", address, *((UINT32*)(mem+address)));
        // }
        // if (address == 0xf0000) {
        // printf("SYS (read32): %x ret %x", address, *((UINT32*)(mem+address)));
        // }
        if (Integer.compareUnsigned(address, 0x0a4000 - 3) < 0) {
            return leave(fp + 16, ldu8(mem + address) | ldu8(mem + address + 1) << 8 | ldu8(mem + address + 2) << 16 | ldu8(mem + address + 3) << 24);
        } else {
            if ((address & 0x7fff) <= 0x8000 - 4) {
                // non 32kb boundary
                {
                    final int retValue_p = fp + 0;
                    if (Ga1280a.ga1280a_memp_try_read32(address, retValue_p) != 0) {
                        return leave(fp + 16, ld32(retValue_p));
                    }
                }
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                    int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                    int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                    int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                        int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                        if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_readl(Cirrus_vga.cirrusvga_opaque, address));
                        } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                            return leave(fp + 16, Cirrus_vga.cirrus_linear_bitblt_readl(Cirrus_vga.cirrusvga_opaque, address));
                        } else {
                            leave(fp + 16);
                            return 0xffffffff;
                        }
                    } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0 || ((ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) & 0xfff00000) != 0xf00000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                            return leave(fp + 16, Fn.I_II(ld32(Cirrus_vga.cirrus_mmio_read + 8)).call(Cirrus_vga.cirrusvga_opaque, address));
                        }
                    }
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                        if (vramWndAddr != 0) {
                            if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                    return leave(fp + 16, Cirrus_vga.cirrus_linear_readl(Cirrus_vga.cirrusvga_opaque, address));
                                } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                    if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                        return leave(fp + 16, Cirrus_vga.cirrus_linear_readl(Cirrus_vga.cirrusvga_opaque, address));
                                    }
                                }
                            }
                        }
                        if (vramWndAddr3 != 0) {
                            int addr3 = address;
                            if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0 && (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd3_readl(Cirrus_vga.cirrusvga_opaque, addr3));
                            }
                        }
                        if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                            int addr2 = address;
                            if ((vramWndAddr2 & 0xfff00000) == 0) {
                                int addrtmp = addr2 & 0xfff80000;
                                if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                    // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                    addr2 = addr2 & 0xfffff;
                                }
                            }
                            if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                                return leave(fp + 16, Cirrus_vga.cirrus_linear_memwnd_readl(Cirrus_vga.cirrusvga_opaque, addr2));
                            }
                        }
                    }
                }
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    return leave(fp + 16, Fn.I_I(ld32(memfn0 + MEMFN0.rd32 + (address >>> 15) * 4)).call(address));
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24);
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                    leave(fp + 16);
                    return 0xffff;
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    return leave(fp + 16, Fn.I_I(ld32(memfnf + MEMFNF.rd32 + (address >>> 17 & 7) * 4)).call(address));
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    return leave(fp + 16, ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24);
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    return leave(fp + 16, Memvga.memvgaf_rd32(address));
                } else {
                    // TRACEOUT(("out of mem (read32): %x", address));
                    leave(fp + 16);
                    return 0xffffffff;
                }
            } else {
                if ((address & 1) == 0) {
                    ret = memp_read16(address + 0);
                    ret |= memp_read16(address + 2) << 16;
                } else {
                    ret = memp_read8(address + 0);
                    ret |= memp_read16(address + 1) << 8;
                    ret |= memp_read8(address + 3) << 24;
                }
                leave(fp + 16);
                return ret;
            }
        }
    }

    /**
     * ----- 高速版読み込み　普通のメモリを優先的に処理する
     */
    public static int memp_read8_fast(int address) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a4000) < 0) {
            return ldu8(mem + address);
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (memp_fastmmio_addr_is_marked(address) != 0) {
            return memp_read8_slow(raw);
        }
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address);
    }

    public static int memp_read16_fast(int address) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a4000 - 1) < 0) {
            return ldu8(mem + address) | ldu8(mem + address + 1) << 8;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if ((address + 1 & 0x7fff) == 0 || memp_fastmmio_range_is_marked(address, 2) != 0) {
            return memp_read16_slow(raw);
        }
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8;
    }

    public static int memp_read32_fast(int address) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a4000 - 3) < 0) {
            return ldu8(mem + address) | ldu8(mem + address + 1) << 8 | ldu8(mem + address + 2) << 16 | ldu8(mem + address + 3) << 24;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (!((address & 0x7fff) <= 0x8000 - 4) || memp_fastmmio_range_is_marked(address, 4) != 0) {
            return memp_read32_slow(raw);
        }
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24;
    }

    /**
     * ---- 通常メモリ読み込み関数（codefetch用）
     */
    public static int memp_read8_codefetch(int address) {
        if (Integer.compareUnsigned(address, 0x0a4000) < 0) {
            return ldu8(mem + address);
        } else {
            // if(pcidev.bios32entrypoint <= address && address < pcidev.bios32entrypoint + sizeof(pcidev.biosdata.data8)){
            // printf("BIOS32 (read8): %x");
            // }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                return Fn.I_I(ld32(memfn0 + MEMFN0.rd8 + (address >>> 15) * 4)).call(address);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                return 0xff;
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                return Fn.I_I(ld32(memfnf + MEMFNF.rd8 + (address >>> 17 & 7) * 4)).call(address);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                return Memvga.memvgaf_rd8(address);
            } else {
                // TRACEOUT(("out of mem (read8): %x", address));
                return 0xff;
            }
        }
    }

    public static int memp_read16_codefetch(int address) {
        int ret = 0;
        if (Integer.compareUnsigned(address, 0x0a4000 - 1) < 0) {
            return ldu8(mem + address) | ldu8(mem + address + 1) << 8;
        } else {
            if ((address + 1 & 0x7fff) != 0) {
                // non 32kb boundary
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    return Fn.I_I(ld32(memfn0 + MEMFN0.rd16 + (address >>> 15) * 4)).call(address);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8;
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                    return 0xffff;
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    return Fn.I_I(ld32(memfnf + MEMFNF.rd16 + (address >>> 17 & 7) * 4)).call(address);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8;
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    return Memvga.memvgaf_rd16(address);
                } else {
                    // TRACEOUT(("out of mem (read16): %x", address));
                    return 0xffff;
                }
            } else {
                ret = memp_read8(address + 0);
                ret = ret | memp_read8(address + 1) << 8;
                return ret;
            }
        }
    }

    public static int memp_read32_codefetch(int address) {
        // UINT32	pos;
        int ret = 0;
        if (Integer.compareUnsigned(address, 0x0a4000 - 3) < 0) {
            return ldu8(mem + address) | ldu8(mem + address + 1) << 8 | ldu8(mem + address + 2) << 16 | ldu8(mem + address + 3) << 24;
        } else {
            if ((address & 0x7fff) <= 0x8000 - 4) {
                // non 32kb boundary
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    return Fn.I_I(ld32(memfn0 + MEMFN0.rd32 + (address >>> 15) * 4)).call(address);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24;
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                    return 0xffff;
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    return Fn.I_I(ld32(memfnf + MEMFNF.rd32 + (address >>> 17 & 7) * 4)).call(address);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24;
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    return Memvga.memvgaf_rd32(address);
                } else {
                    // TRACEOUT(("out of mem (read32): %x", address));
                    return 0xffffffff;
                }
            } else {
                if ((address & 1) == 0) {
                    ret = memp_read16(address + 0);
                    ret |= memp_read16(address + 2) << 16;
                } else {
                    ret = memp_read8(address + 0);
                    ret |= memp_read16(address + 1) << 8;
                    ret |= memp_read8(address + 3) << 24;
                }
                return ret;
            }
        }
    }

    /**
     * ---- 高速版読み込み（codefetch用）　普通のメモリを優先的に処理する
     */
    public static int memp_read8_codefetch_fast(int address) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a4000) < 0) {
            return ldu8(mem + address);
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (memp_fastmmio_addr_is_marked(address) != 0) {
            return memp_read8_codefetch_slow(raw);
        }
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address);
    }

    public static int memp_read16_codefetch_fast(int address) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a4000 - 1) < 0) {
            return ldu8(mem + address) | ldu8(mem + address + 1) << 8;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if ((address + 1 & 0x7fff) == 0 || memp_fastmmio_range_is_marked(address, 2) != 0) {
            return memp_read16_codefetch_slow(raw);
        }
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8;
    }

    public static int memp_read32_codefetch_fast(int address) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a4000 - 3) < 0) {
            return ldu8(mem + address) | ldu8(mem + address + 1) << 8 | ldu8(mem + address + 2) << 16 | ldu8(mem + address + 3) << 24;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (!((address & 0x7fff) <= 0x8000 - 4) || memp_fastmmio_range_is_marked(address, 4) != 0) {
            return memp_read32_codefetch_slow(raw);
        }
        return ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address) | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1) << 8 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2) << 16 | ldu8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3) << 24;
    }

    /**
     * ---- 通常メモリ読み込み関数（paging用）
     */
    public static int memp_read8_paging(int address) {
        return memp_read8_codefetch_fast(address);
    }

    public static int memp_read16_paging(int address) {
        return memp_read16_codefetch_fast(address);
    }

    public static int memp_read32_paging(int address) {
        return memp_read32_codefetch_fast(address);
    }

    public static int memp_read8_paging_fast(int address) {
        return memp_read8_codefetch_fast(address);
    }

    public static int memp_read16_paging_fast(int address) {
        return memp_read16_codefetch_fast(address);
    }

    public static int memp_read32_paging_fast(int address) {
        return memp_read32_codefetch_fast(address);
    }

    /**
     * ---- 通常メモリ書き込み関数
     */
    public static void memp_write8(int address, int value) {
        if (address == 0x0457) {
            return;
        }
        // XXX: IDEのデータ破壊回避のための暫定
        if (Integer.compareUnsigned(address, 0x0a0000) < 0) {
            st8(mem + address, value);
        } else {
            if (Ga1280a.ga1280a_memp_try_write8(address, value) != 0) {
                return;
            }
            if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                    int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                    if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                        Cirrus_vga.cirrus_linear_writeb(Cirrus_vga.cirrusvga_opaque, address, value);
                    } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                        Cirrus_vga.cirrus_linear_bitblt_writeb(Cirrus_vga.cirrusvga_opaque, address, value);
                    }
                    return;
                } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                    Fn.V_III(ld32(Cirrus_vga.cirrus_mmio_write)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                        return;
                    }
                }
                // if(TEST_START_ADDR < address && address <= TEST_END_ADDR){
                // printf("%d: %d\n", address, value);
                // }
                // PC/AT互換機 標準VGA相当 書き込み限定で許可
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 && vramWndAddr3 == 0xa0000) {
                    int addr3 = address;
                    if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                        Cirrus_vga.cirrus_vga_mem_writeb(Cirrus_vga.cirrusvga_opaque, addr3, value);
                        vramWndAddr3 = 0;
                    }
                }
                if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                    if (vramWndAddr != 0) {
                        if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                            if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                return;
                            } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                    Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                    return;
                                }
                            }
                        }
                    }
                    if (vramWndAddr3 != 0) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                            Cirrus_vga.cirrus_linear_memwnd3_writeb(Cirrus_vga.cirrusvga_opaque, addr3, value);
                        }
                    }
                    if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                        int addr2 = address;
                        if ((vramWndAddr2 & 0xfff00000) == 0) {
                            int addrtmp = addr2 & 0xfff80000;
                            if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                addr2 = addr2 & 0xfffff;
                            }
                        }
                        if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                            Cirrus_vga.cirrus_linear_memwnd_writeb(Cirrus_vga.cirrusvga_opaque, addr2, value);
                        }
                    }
                }
            }
            // 強制RAM化
            if (Integer.compareUnsigned(address, 0xa5000) >= 0 && Integer.compareUnsigned(address, 0xa7fff) < 0) {
                if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & 1 << (address >>> 12 & 15)) != 0) {
                    st8(mem + address, value);
                }
            }
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                Fn.V_II(ld32(memfn0 + MEMFN0.wr8 + (address >>> 15) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                Fn.V_II(ld32(memfnf + MEMFNF.wr8 + (address >>> 17 & 7) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                Memvga.memvgaf_wr8(address, value);
            } else {
            }
        }
    }

    public static void memp_write16(int address, int value) {
        if (Integer.compareUnsigned(address, 0x0a0000 - 1) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >> 8);
        } else {
            if ((address + 1 & 0x7fff) != 0) {
                // non 32kb boundary
                if (Ga1280a.ga1280a_memp_try_write16(address, value) != 0) {
                    return;
                }
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                    int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                    int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                    int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                        int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                        if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                            Cirrus_vga.cirrus_linear_writew(Cirrus_vga.cirrusvga_opaque, address, value);
                        } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                            Cirrus_vga.cirrus_linear_bitblt_writew(Cirrus_vga.cirrusvga_opaque, address, value);
                        }
                        return;
                    } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                        Fn.V_III(ld32(Cirrus_vga.cirrus_mmio_write + 4)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                            return;
                        }
                    }
                    // if(TEST_START_ADDR < address && address <= TEST_END_ADDR){
                    // printf("%d: %d\n", address, value);
                    // }
                    // PC/AT互換機 標準VGA相当 書き込み限定で許可
                    if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 && vramWndAddr3 == 0xa0000) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                            Cirrus_vga.cirrus_vga_mem_writew(Cirrus_vga.cirrusvga_opaque, addr3, value);
                            vramWndAddr3 = 0;
                        }
                    }
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                        if (vramWndAddr != 0) {
                            if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                    Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 4)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                    return;
                                } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                    if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                        Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 4)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                        return;
                                    }
                                }
                            }
                        }
                        if (vramWndAddr3 != 0) {
                            int addr3 = address;
                            if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                                Cirrus_vga.cirrus_linear_memwnd3_writew(Cirrus_vga.cirrusvga_opaque, addr3, value);
                            }
                        }
                        if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                            int addr2 = address;
                            if ((vramWndAddr2 & 0xfff00000) == 0) {
                                int addrtmp = addr2 & 0xfff80000;
                                if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                    // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                    addr2 = addr2 & 0xfffff;
                                }
                            }
                            if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                                Cirrus_vga.cirrus_linear_memwnd_writew(Cirrus_vga.cirrusvga_opaque, addr2, value);
                            }
                        }
                    }
                }
                // 強制RAM化
                if (Integer.compareUnsigned(address, 0xa5000) >= 0 && Integer.compareUnsigned(address, 0xa7fff) < 0) {
                    int ptr = 0;
                    int bit = 0;
                    ptr = mem + address;
                    bit = 1 << (address >>> 12 & 15);
                    if ((address + 1 & 0xfff) != 0) {
                        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & bit) != 0) {
                            st8(ptr, value & 0xff);
                            st8(ptr + 1, value >> 8);
                        }
                    } else {
                        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & bit) != 0) {
                            st8(ptr, value & 0xff);
                        }
                        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & bit << 1) != 0) {
                            st8(ptr + 1, value >> 8);
                        }
                    }
                }
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    Fn.V_II(ld32(memfn0 + MEMFN0.wr16 + (address >>> 15) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    Fn.V_II(ld32(memfnf + MEMFNF.wr16 + (address >>> 17 & 7) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    Memvga.memvgaf_wr16(address, value);
                } else {
                }
            } else {
                memp_write8(address + 0, value & 0xff);
                memp_write8(address + 1, value >> 8);
            }
        }
    }

    public static void memp_write32(int address, int value) {
        // UINT32	pos;
        if (Integer.compareUnsigned(address, 0x0a0000 - 3) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >>> 8 & 0xff);
            st8(mem + address + 2, value >>> 16 & 0xff);
            st8(mem + address + 3, value >>> 24);
            return;
        } else {
            if ((address & 0x7fff) <= 0x8000 - 4) {
                // non 32kb boundary
                if (Ga1280a.ga1280a_memp_try_write32(address, value) != 0) {
                    return;
                }
                if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.enabled) != 0 && Cirrus_vga.cirrusvga_opaque != 0 && (ld32(Cirrus_vga.cirrusvga_wab_46e8) & 0x08) != 0) {
                    int vramWndAddr = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr);
                    int vramWndAddr2 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr2);
                    int vramWndAddr3 = ld32(Cirrus_vga.np2clvga + NP2CLVGA.VRAMWindowAddr3);
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr)) {
                        int addrofs = address - ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciLFB_Addr);
                        if (Integer.compareUnsigned(addrofs, 0x1000000) < 0) {
                            Cirrus_vga.cirrus_linear_writel(Cirrus_vga.cirrusvga_opaque, address, value);
                        } else if (Integer.compareUnsigned(addrofs, 0x1000000 + 0x400000) < 0) {
                            Cirrus_vga.cirrus_linear_bitblt_writel(Cirrus_vga.cirrusvga_opaque, address, value);
                        }
                        return;
                    } else if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr) != 0 && (address & ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Mask)) == ld32(Cirrus_vga.np2clvga + NP2CLVGA.pciMMIO_Addr)) {
                        Fn.V_III(ld32(Cirrus_vga.cirrus_mmio_write + 8)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0xA0) {
                            return;
                        }
                    }
                    // if(TEST_START_ADDR < address && address <= TEST_END_ADDR){
                    // printf("%d: %d\n", address, value);
                    // }
                    // PC/AT互換機 標準VGA相当 書き込み限定で許可
                    if (ldu8(Cirrus_vga.np2clvga + NP2CLVGA.modex) != 0 && vramWndAddr3 == 0xa0000) {
                        int addr3 = address;
                        if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                            Cirrus_vga.cirrus_vga_mem_writel(Cirrus_vga.cirrusvga_opaque, addr3, value);
                            vramWndAddr3 = 0;
                        }
                    }
                    if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) != 0xA0) {
                        if (vramWndAddr != 0) {
                            if (Integer.compareUnsigned(vramWndAddr, address) <= 0) {
                                if (Integer.compareUnsigned(address, vramWndAddr + 0x200000) < 0) {
                                    Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 8)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                    return;
                                } else if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x200000) < 0) {
                                    if (Integer.compareUnsigned(address, vramWndAddr + 0x200000 + 0x000000) >= 0) {
                                        Fn.V_III(ld32(Cirrus_vga.g_cirrus_linear_write + 8)).call(Cirrus_vga.cirrusvga_opaque, address, value);
                                        return;
                                    }
                                }
                            }
                        }
                        if (vramWndAddr3 != 0) {
                            int addr3 = address;
                            if (Integer.compareUnsigned(vramWndAddr3, addr3) <= 0 && Integer.compareUnsigned(addr3, vramWndAddr3 + 0x10000) < 0) {
                                Cirrus_vga.cirrus_linear_memwnd3_writel(Cirrus_vga.cirrusvga_opaque, addr3, value);
                            }
                        }
                        if (vramWndAddr2 != 0 && (vramWndAddr2 != 0xE0000 || (ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_16 | 1 << Gdc_h.GDCANALOG_256 | 1 << Gdc_h.GDCANALOG_256E)) == 0)) {
                            int addr2 = address;
                            if ((vramWndAddr2 & 0xfff00000) == 0) {
                                int addrtmp = addr2 & 0xfff80000;
                                if (addrtmp == 0xfff80000 || addrtmp == 0x00f80000) {
                                    // XXX: 0xFFFA0000 - 0xFFFFFFFF or 0xFA0000 - 0xFFFFFF
                                    addr2 = addr2 & 0xfffff;
                                }
                            }
                            if ((addr2 & ~((ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x60 || ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x50 ? 0x8000 * 2 : 0x8000) - 1)) == vramWndAddr2) {
                                Cirrus_vga.cirrus_linear_memwnd_writel(Cirrus_vga.cirrusvga_opaque, addr2, value);
                            }
                        }
                    }
                }
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    Fn.V_II(ld32(memfn0 + MEMFN0.wr32 + (address >>> 15) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    Fn.V_II(ld32(memfnf + MEMFNF.wr32 + (address >>> 17 & 7) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    Memvga.memvgaf_wr32(address, value);
                } else {
                }
            } else {
                if ((address & 1) == 0) {
                    memp_write16(address + 0, value & 0xffff);
                    memp_write16(address + 2, value >>> 16);
                } else {
                    memp_write8(address + 0, value & 0xff);
                    memp_write16(address + 1, value >>> 8 & 0xffff);
                    memp_write8(address + 3, value >>> 24);
                }
            }
        }
    }

    /**
     * ---- 高速版書き込み　普通のメモリを優先的に処理する
     */
    public static void memp_write8_fast(int address, int value) {
        int raw = address;
        if (address == 0x0457) {
            return;
        }
        if (Integer.compareUnsigned(address, 0x0a0000) < 0) {
            st8(mem + address, value);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (memp_fastmmio_addr_is_marked(address) != 0) {
            memp_write8_slow(raw, value);
            return;
        }
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
    }

    public static void memp_write16_fast(int address, int value) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a0000 - 1) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >> 8);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if ((address + 1 & 0x7fff) == 0 || memp_fastmmio_range_is_marked(address, 2) != 0) {
            memp_write16_slow(raw, value);
            return;
        }
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
    }

    public static void memp_write32_fast(int address, int value) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a0000 - 3) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >>> 8 & 0xff);
            st8(mem + address + 2, value >>> 16 & 0xff);
            st8(mem + address + 3, value >>> 24);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (!((address & 0x7fff) <= 0x8000 - 4) || memp_fastmmio_range_is_marked(address, 4) != 0) {
            memp_write32_slow(raw, value);
            return;
        }
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
    }

    /**
     * ---- 通常メモリ書き込み関数（paging用）
     */
    public static void memp_write8_paging(int address, int value) {
        // if (address==0x0457) return; // XXX: IDEのデータ破壊回避のための暫定
        if (Integer.compareUnsigned(address, 0x0a0000) < 0) {
            st8(mem + address, value);
        } else {
            address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
            if (Integer.compareUnsigned(address, 0x110000) < 0) {
                Fn.V_II(ld32(memfn0 + MEMFN0.wr8 + (address >>> 15) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
            } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
            } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                Fn.V_II(ld32(memfnf + MEMFNF.wr8 + (address >>> 17 & 7) * 4)).call(address, value);
            } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
            } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                Memvga.memvgaf_wr8(address, value);
            } else {
            }
        }
    }

    public static void memp_write16_paging(int address, int value) {
        if (Integer.compareUnsigned(address, 0x0a0000 - 1) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >> 8);
        } else {
            if ((address + 1 & 0x7fff) != 0) {
                // non 32kb boundary
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    Fn.V_II(ld32(memfn0 + MEMFN0.wr16 + (address >>> 15) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    Fn.V_II(ld32(memfnf + MEMFNF.wr16 + (address >>> 17 & 7) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    Memvga.memvgaf_wr16(address, value);
                } else {
                }
            } else {
                memp_write8_paging(address + 0, value & 0xff);
                memp_write8_paging(address + 1, value >> 8);
            }
        }
    }

    public static void memp_write32_paging(int address, int value) {
        if (Integer.compareUnsigned(address, 0x0a0000 - 3) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >>> 8 & 0xff);
            st8(mem + address + 2, value >>> 16 & 0xff);
            st8(mem + address + 3, value >>> 24);
            return;
        } else {
            if ((address & 0x7fff) <= 0x8000 - 4) {
                // non 32kb boundary
                address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
                if (Integer.compareUnsigned(address, 0x110000) < 0) {
                    Fn.V_II(ld32(memfn0 + MEMFN0.wr32 + (address >>> 15) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
                } else if (Integer.compareUnsigned(address, 0x00f00000) < 0) {
                } else if (Integer.compareUnsigned(address, 0x01000000) < 0) {
                    Fn.V_II(ld32(memfnf + MEMFNF.wr32 + (address >>> 17 & 7) * 4)).call(address, value);
                } else if (Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
                    st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
                } else if (Integer.compareUnsigned(address, 0xfff00000) >= 0 && Integer.compareUnsigned(address, 0xfff80000) < 0) {
                    Memvga.memvgaf_wr32(address, value);
                } else {
                }
            } else {
                if ((address & 1) == 0) {
                    memp_write16_paging(address + 0, value & 0xffff);
                    memp_write16_paging(address + 2, value >>> 16);
                } else {
                    memp_write8_paging(address + 0, value & 0xff);
                    memp_write16_paging(address + 1, value >>> 8 & 0xffff);
                    memp_write8_paging(address + 3, value >>> 24);
                }
            }
        }
    }

    /**
     * ---- 高速版書き込み（paging用）　普通のメモリを優先的に処理する
     */
    public static void memp_write8_paging_fast(int address, int value) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a0000) < 0) {
            st8(mem + address, value);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (memp_fastmmio_addr_is_marked(address) != 0) {
            memp_write8_paging_slow(raw, value);
            return;
        }
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value);
    }

    public static void memp_write16_paging_fast(int address, int value) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a0000 - 1) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >> 8);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if ((address + 1 & 0x7fff) == 0 || memp_fastmmio_range_is_marked(address, 2) != 0) {
            memp_write16_paging_slow(raw, value);
            return;
        }
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >> 8);
    }

    public static void memp_write32_paging_fast(int address, int value) {
        int raw = address;
        if (Integer.compareUnsigned(address, 0x0a0000 - 3) < 0) {
            st8(mem + address, value & 0xff);
            st8(mem + address + 1, value >>> 8 & 0xff);
            st8(mem + address + 2, value >>> 16 & 0xff);
            st8(mem + address + 3, value >>> 24);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (!((address & 0x7fff) <= 0x8000 - 4) || memp_fastmmio_range_is_marked(address, 4) != 0) {
            memp_write32_paging_slow(raw, value);
            return;
        }
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, value & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 1, value >>> 8 & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 2, value >>> 16 & 0xff);
        st8(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address + 3, value >>> 24);
    }

    public static void memp_reads(int address, int dat, int leng) {
        int out = dat;
        int diff = 0;
        // fast memory access
        if (Integer.compareUnsigned(address + leng, 0x0a4000) < 0) {
            Libc.memcpy(dat, mem + address, leng);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(address, 0x110000) >= 0 && Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
            diff = ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb) - address;
            if (Integer.compareUnsigned(diff, leng) >= 0) {
                Libc.memcpy(dat, ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, leng);
                return;
            }
            Libc.memcpy(dat, ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, diff);
            out += diff;
            leng -= diff;
            address += diff;
        }
        // XXX: Cirrusを無視しているがCirrusはmemp_readsを呼ばないのでOK
        if (Integer.compareUnsigned(address, 0x01000000) >= 0 && Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
            diff = ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb) - address;
            if (Integer.compareUnsigned(diff, leng) >= 0) {
                Libc.memcpy(dat, ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, leng);
                return;
            }
            Libc.memcpy(dat, ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, diff);
            out += diff;
            leng -= diff;
            address += diff;
        }
        // slow memory access
        while (leng-- != 0) {
            st8(out++, memp_read8(address++));
        }
    }

    public static void memp_writes(int address, int dat, int leng) {
        int out = dat;
        int diff = 0;
        // fast memory access
        if (Integer.compareUnsigned(address + leng, 0x0a4000) < 0) {
            Libc.memcpy(mem + address, dat, leng);
            return;
        }
        address = address & ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask);
        if (Integer.compareUnsigned(address, 0x110000) >= 0 && Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb)) < 0) {
            diff = ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit16mb) - address;
            if (Integer.compareUnsigned(diff, leng) >= 0) {
                Libc.memcpy(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, dat, leng);
                return;
            }
            Libc.memcpy(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, dat, diff);
            out += diff;
            leng -= diff;
            address += diff;
        }
        // XXX: Cirrusを無視しているがCirrusはmemp_writesを呼ばないのでOK
        if (Integer.compareUnsigned(address, 0x01000000) >= 0 && Integer.compareUnsigned(address, ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb)) < 0) {
            diff = ld32(Ia32.i386core + I386CORE.e + I386EXT.extlimit4gb) - address;
            if (Integer.compareUnsigned(diff, leng) >= 0) {
                Libc.memcpy(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, dat, leng);
                return;
            }
            Libc.memcpy(ld32(Ia32.i386core + I386CORE.e + I386EXT.extbase) + address, dat, diff);
            out += diff;
            leng -= diff;
            address += diff;
        }
        // slow memory access
        while (leng-- != 0) {
            memp_write8(address++, ldu8(out++));
        }
    }

    /**
     * ---- Logical Space (BIOS)
     */
    public static int physicaladdr(int addr, int wr) {
        int a = 0;
        int pde = 0;
        int pte = 0;
        L1: {
            a = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.pde_base) + (addr >>> 20 & 0xffc);
            pde = memp_read32(a);
            if ((pde & 1 << 0) == 0) {
                break L1;
            }
            if ((pde & 1 << 5) == 0) {
                memp_write8(a, (pde | 1 << 5) & 0xff);
            }
            a = (pde & 0xfffff000) + (addr >>> 10 & 0xffc);
            pte = memp_read32_fast(a);
            if ((pte & 1 << 0) == 0) {
                break L1;
            }
            if ((pte & 1 << 5) == 0) {
                memp_write8(a, (pte | 1 << 5) & 0xff);
            }
            if (wr != 0 && (pte & 1 << 6) == 0) {
                memp_write8(a, (pte | 1 << 6) & 0xff);
            }
            addr = (pte & 0xfffff000) + (addr & 0x00000fff);
            return addr;
        }
        return 0x01000000;
    }

    public static void meml_reads(int address, int dat, int leng) {
        int size = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            memp_reads(address, dat, leng);
        } else {
            while (leng != 0) {
                size = 0x1000 - (address & 0xfff);
                size = Integer.compareUnsigned(size, leng) < 0 ? size : leng;
                memp_reads(physicaladdr(address, 1 == 0 ? 1 : 0), dat, size);
                address += size;
                dat = dat + size;
                leng -= size;
            }
        }
    }

    public static void meml_writes(int address, int dat, int leng) {
        int size = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            memp_writes(address, dat, leng);
        } else {
            while (leng != 0) {
                size = 0x1000 - (address & 0xfff);
                size = Integer.compareUnsigned(size, leng) < 0 ? size : leng;
                memp_writes(physicaladdr(address, 1 == 1 ? 1 : 0), dat, size);
                address += size;
                dat = dat + size;
                leng -= size;
            }
        }
    }

    public static int memr_read8(int seg, int off) {
        int addr = 0;
        addr = (seg << 4) + (off & 0xffff);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) != 0) {
            addr = physicaladdr(addr, 1 == 0 ? 1 : 0);
        }
        return memp_read8(addr);
    }

    public static int memr_read16(int seg, int off) {
        int addr = 0;
        addr = (seg << 4) + (off & 0xffff);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return memp_read16(addr);
        } else if ((addr + 1 & 0xfff) != 0) {
            return memp_read16(physicaladdr(addr, 1 == 0 ? 1 : 0));
        }
        return memr_read8(seg, off) + (memr_read8(seg, off + 1) << 8);
    }

    public static void memr_write8(int seg, int off, int dat) {
        int addr = 0;
        addr = (seg << 4) + (off & 0xffff);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) != 0) {
            addr = physicaladdr(addr, 1 == 1 ? 1 : 0);
        }
        memp_write8(addr, dat);
    }

    public static void memr_write16(int seg, int off, int dat) {
        int addr = 0;
        addr = (seg << 4) + (off & 0xffff);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            memp_write16(addr, dat);
        } else if ((addr + 1 & 0xfff) != 0) {
            memp_write16(physicaladdr(addr, 1 == 1 ? 1 : 0), dat);
        } else {
            memr_write8(seg, off, dat & 0xff);
            memr_write8(seg, off + 1, dat >> 8);
        }
    }

    public static void memr_reads(int seg, int off, int dat, int leng) {
        int addr = 0;
        int rem = 0;
        int size = 0;
        while (leng != 0) {
            off = off & 0xffff;
            addr = (seg << 4) + off;
            rem = 0x10000 - off;
            size = Integer.compareUnsigned(leng, rem) < 0 ? leng : rem;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) != 0) {
                rem = 0x1000 - (addr & 0xfff);
                size = Integer.compareUnsigned(size, rem) < 0 ? size : rem;
                addr = physicaladdr(addr, 1 == 0 ? 1 : 0);
            }
            memp_reads(addr, dat, size);
            off += size;
            dat = dat + size;
            leng -= size;
        }
    }

    public static void memr_writes(int seg, int off, int dat, int leng) {
        int addr = 0;
        int rem = 0;
        int size = 0;
        while (leng != 0) {
            off = off & 0xffff;
            addr = (seg << 4) + off;
            rem = 0x10000 - off;
            size = Integer.compareUnsigned(leng, rem) < 0 ? leng : rem;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) != 0) {
                rem = 0x1000 - (addr & 0xfff);
                size = Integer.compareUnsigned(size, rem) < 0 ? size : rem;
                addr = physicaladdr(addr, 1 == 1 ? 1 : 0);
            }
            memp_writes(addr, dat, size);
            off += size;
            dat = dat + size;
            leng -= size;
        }
    }
}
