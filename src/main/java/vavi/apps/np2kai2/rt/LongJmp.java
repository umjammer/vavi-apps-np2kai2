package vavi.apps.np2kai2.rt;


/**
 * longjmp
 */
@SuppressWarnings("serial")
public final class LongJmp extends RuntimeException {

    public final int buf;
    public final int val;

    LongJmp(int buf, int val) {
        super(null, null, false, false);
        this.buf = buf;
        this.val = val == 0 ? 1 : val;
    }
}
