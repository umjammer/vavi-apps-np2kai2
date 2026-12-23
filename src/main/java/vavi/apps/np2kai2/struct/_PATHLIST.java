// ported from np2kai: sound/vermouth/midimod.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PATHLIST
 */
public final class _PATHLIST {

    private _PATHLIST() {}

    public static final int SIZEOF = 4100;

    /** struct _PATHLIST* */
    public static final int next = 0;
    /** s8[4096] */
    public static final int path = 4;
}
