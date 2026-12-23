// ported from np2kai: io/dmac.h

package vavi.apps.np2kai2.io;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dmac.h
 */
@SuppressWarnings("unused")
public final class Dmac_h {

    private Dmac_h() {}

    public static final int DMAEXT_START = 0;
    public static final int DMAEXT_END = 1;
    public static final int DMAEXT_BREAK = 2;
    public static final int DMA_INITSIGNALONLY = 1;
    public static final int DMADEV_NONE = 0;
    public static final int DMADEV_2HD = 1;
    public static final int DMADEV_2DD = 2;
    public static final int DMADEV_SASI = 3;
    public static final int DMADEV_SCSI = 4;
    public static final int DMADEV_CS4231 = 5;
    public static final int DMADEV_CT1741 = 6;
    public static final int DMA16_LOW = 0;
    public static final int DMA16_HIGH = 1;
    public static final int DMA32_LOW = 0;
    public static final int DMA32_HIGH = 2;
}
