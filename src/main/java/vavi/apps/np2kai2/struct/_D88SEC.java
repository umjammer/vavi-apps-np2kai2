// ported from np2kai: diskimage/fd/fdd_head_d88.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _D88SEC
 */
public final class _D88SEC {

    private _D88SEC() {}

    public static final int SIZEOF = 16;

    /** u8 */
    public static final int c = 0;
    /** u8 */
    public static final int h = 1;
    /** u8 */
    public static final int r = 2;
    /** u8 */
    public static final int n = 3;
    /** u8[2] */
    public static final int sectors = 4;
    /** u8 */
    public static final int mfm_flg = 6;
    /** u8 */
    public static final int del_flg = 7;
    /** u8 */
    public static final int stat = 8;
    /** u8 */
    public static final int seektime = 9;
    /** u8[3] */
    public static final int reserved = 10;
    /** u8 */
    public static final int rpm_flg = 13;
    /** u8[2] */
    public static final int size = 14;
}
