// ported from np2kai: diskimage/cd/cdd_mds.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MDS_TrackExtraBlock
 */
public final class MDS_TrackExtraBlock {

    private MDS_TrackExtraBlock() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int pregap = 0;
    /** u32 */
    public static final int length = 4;
}
