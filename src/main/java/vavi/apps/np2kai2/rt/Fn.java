package vavi.apps.np2kai2.rt;


/**
 * function pointers: an <code>int</code> handle for every function whose address is taken.
 * interface names: return type "_" argument types (I: int, J: long, F: float, D: double, V: void)
 */
public final class Fn {

    private Fn() {}

    /** index 0 is NULL */
    private static final Object[] tab = new Object[8192];
    private static int count = 1;

    /** registers a function */
    static synchronized int add(Object f) {
        if (count == tab.length) throw new IllegalStateException("too many functions");
        tab[count] = f;
        return count++;
    }

    /** adapters for calls through a different type */
    private static final Object[] alt = new Object[8192];

    @FunctionalInterface
    public interface I_ { int call(); }

    public static I_ I_(int p) { return tab[p] instanceof I_ f ? f : alt[p] instanceof I_ f ? f : adapt_I_(p); }

    private static I_ adapt_I_(int p) {
        I_ f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_I g -> () -> g.call(0);
            case I_II g -> () -> g.call(0, 0);
            case I_III g -> () -> g.call(0, 0, 0);
            case I_IIII g -> () -> g.call(0, 0, 0, 0);
            case I_IJ g -> () -> g.call(0, 0);
            case I_IJII g -> () -> g.call(0, 0, 0, 0);
            case V_ g -> () -> { g.call(); return 0; };
            case V_I g -> () -> { g.call(0); return 0; };
            case V_II g -> () -> { g.call(0, 0); return 0; };
            case V_III g -> () -> { g.call(0, 0, 0); return 0; };
            case V_IIII g -> () -> { g.call(0, 0, 0, 0); return 0; };
            case V_IIIII g -> () -> { g.call(0, 0, 0, 0, 0); return 0; };
            case V_IIIIII g -> () -> { g.call(0, 0, 0, 0, 0, 0); return 0; };
            case V_IIIIIII g -> () -> { g.call(0, 0, 0, 0, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface I_I { int call(int a0); }

    public static I_I I_I(int p) { return tab[p] instanceof I_I f ? f : alt[p] instanceof I_I f ? f : adapt_I_I(p); }

    private static I_I adapt_I_I(int p) {
        I_I f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0) -> g.call();
            case I_II g -> (a0) -> g.call(a0, 0);
            case I_III g -> (a0) -> g.call(a0, 0, 0);
            case I_IIII g -> (a0) -> g.call(a0, 0, 0, 0);
            case I_IJ g -> (a0) -> g.call(a0, 0);
            case I_IJII g -> (a0) -> g.call(a0, 0, 0, 0);
            case V_ g -> (a0) -> { g.call(); return 0; };
            case V_I g -> (a0) -> { g.call(a0); return 0; };
            case V_II g -> (a0) -> { g.call(a0, 0); return 0; };
            case V_III g -> (a0) -> { g.call(a0, 0, 0); return 0; };
            case V_IIII g -> (a0) -> { g.call(a0, 0, 0, 0); return 0; };
            case V_IIIII g -> (a0) -> { g.call(a0, 0, 0, 0, 0); return 0; };
            case V_IIIIII g -> (a0) -> { g.call(a0, 0, 0, 0, 0, 0); return 0; };
            case V_IIIIIII g -> (a0) -> { g.call(a0, 0, 0, 0, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface I_II { int call(int a0, int a1); }

    public static I_II I_II(int p) { return tab[p] instanceof I_II f ? f : alt[p] instanceof I_II f ? f : adapt_I_II(p); }

    private static I_II adapt_I_II(int p) {
        I_II f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1) -> g.call();
            case I_I g -> (a0, a1) -> g.call(a0);
            case I_III g -> (a0, a1) -> g.call(a0, a1, 0);
            case I_IIII g -> (a0, a1) -> g.call(a0, a1, 0, 0);
            case I_IJ g -> (a0, a1) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1) -> g.call(a0, a1, 0, 0);
            case V_ g -> (a0, a1) -> { g.call(); return 0; };
            case V_I g -> (a0, a1) -> { g.call(a0); return 0; };
            case V_II g -> (a0, a1) -> { g.call(a0, a1); return 0; };
            case V_III g -> (a0, a1) -> { g.call(a0, a1, 0); return 0; };
            case V_IIII g -> (a0, a1) -> { g.call(a0, a1, 0, 0); return 0; };
            case V_IIIII g -> (a0, a1) -> { g.call(a0, a1, 0, 0, 0); return 0; };
            case V_IIIIII g -> (a0, a1) -> { g.call(a0, a1, 0, 0, 0, 0); return 0; };
            case V_IIIIIII g -> (a0, a1) -> { g.call(a0, a1, 0, 0, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface I_III { int call(int a0, int a1, int a2); }

    public static I_III I_III(int p) { return tab[p] instanceof I_III f ? f : alt[p] instanceof I_III f ? f : adapt_I_III(p); }

    private static I_III adapt_I_III(int p) {
        I_III f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2) -> g.call();
            case I_I g -> (a0, a1, a2) -> g.call(a0);
            case I_II g -> (a0, a1, a2) -> g.call(a0, a1);
            case I_IIII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0);
            case I_IJ g -> (a0, a1, a2) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0);
            case V_ g -> (a0, a1, a2) -> { g.call(); return 0; };
            case V_I g -> (a0, a1, a2) -> { g.call(a0); return 0; };
            case V_II g -> (a0, a1, a2) -> { g.call(a0, a1); return 0; };
            case V_III g -> (a0, a1, a2) -> { g.call(a0, a1, a2); return 0; };
            case V_IIII g -> (a0, a1, a2) -> { g.call(a0, a1, a2, 0); return 0; };
            case V_IIIII g -> (a0, a1, a2) -> { g.call(a0, a1, a2, 0, 0); return 0; };
            case V_IIIIII g -> (a0, a1, a2) -> { g.call(a0, a1, a2, 0, 0, 0); return 0; };
            case V_IIIIIII g -> (a0, a1, a2) -> { g.call(a0, a1, a2, 0, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface I_IIII { int call(int a0, int a1, int a2, int a3); }

    public static I_IIII I_IIII(int p) { return tab[p] instanceof I_IIII f ? f : alt[p] instanceof I_IIII f ? f : adapt_I_IIII(p); }

    private static I_IIII adapt_I_IIII(int p) {
        I_IIII f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2, a3) -> g.call();
            case I_I g -> (a0, a1, a2, a3) -> g.call(a0);
            case I_II g -> (a0, a1, a2, a3) -> g.call(a0, a1);
            case I_III g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2);
            case I_IJ g -> (a0, a1, a2, a3) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2, a3);
            case V_ g -> (a0, a1, a2, a3) -> { g.call(); return 0; };
            case V_I g -> (a0, a1, a2, a3) -> { g.call(a0); return 0; };
            case V_II g -> (a0, a1, a2, a3) -> { g.call(a0, a1); return 0; };
            case V_III g -> (a0, a1, a2, a3) -> { g.call(a0, a1, a2); return 0; };
            case V_IIII g -> (a0, a1, a2, a3) -> { g.call(a0, a1, a2, a3); return 0; };
            case V_IIIII g -> (a0, a1, a2, a3) -> { g.call(a0, a1, a2, a3, 0); return 0; };
            case V_IIIIII g -> (a0, a1, a2, a3) -> { g.call(a0, a1, a2, a3, 0, 0); return 0; };
            case V_IIIIIII g -> (a0, a1, a2, a3) -> { g.call(a0, a1, a2, a3, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface I_IJ { int call(int a0, long a1); }

    public static I_IJ I_IJ(int p) { return tab[p] instanceof I_IJ f ? f : alt[p] instanceof I_IJ f ? f : adapt_I_IJ(p); }

    private static I_IJ adapt_I_IJ(int p) {
        I_IJ f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1) -> g.call();
            case I_I g -> (a0, a1) -> g.call(a0);
            case I_II g -> (a0, a1) -> g.call(a0, (int) a1);
            case I_III g -> (a0, a1) -> g.call(a0, (int) a1, 0);
            case I_IIII g -> (a0, a1) -> g.call(a0, (int) a1, 0, 0);
            case I_IJII g -> (a0, a1) -> g.call(a0, a1, 0, 0);
            case V_ g -> (a0, a1) -> { g.call(); return 0; };
            case V_I g -> (a0, a1) -> { g.call(a0); return 0; };
            case V_II g -> (a0, a1) -> { g.call(a0, (int) a1); return 0; };
            case V_III g -> (a0, a1) -> { g.call(a0, (int) a1, 0); return 0; };
            case V_IIII g -> (a0, a1) -> { g.call(a0, (int) a1, 0, 0); return 0; };
            case V_IIIII g -> (a0, a1) -> { g.call(a0, (int) a1, 0, 0, 0); return 0; };
            case V_IIIIII g -> (a0, a1) -> { g.call(a0, (int) a1, 0, 0, 0, 0); return 0; };
            case V_IIIIIII g -> (a0, a1) -> { g.call(a0, (int) a1, 0, 0, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface I_IJII { int call(int a0, long a1, int a2, int a3); }

    public static I_IJII I_IJII(int p) { return tab[p] instanceof I_IJII f ? f : alt[p] instanceof I_IJII f ? f : adapt_I_IJII(p); }

    private static I_IJII adapt_I_IJII(int p) {
        I_IJII f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2, a3) -> g.call();
            case I_I g -> (a0, a1, a2, a3) -> g.call(a0);
            case I_II g -> (a0, a1, a2, a3) -> g.call(a0, (int) a1);
            case I_III g -> (a0, a1, a2, a3) -> g.call(a0, (int) a1, a2);
            case I_IIII g -> (a0, a1, a2, a3) -> g.call(a0, (int) a1, a2, a3);
            case I_IJ g -> (a0, a1, a2, a3) -> g.call(a0, a1);
            case V_ g -> (a0, a1, a2, a3) -> { g.call(); return 0; };
            case V_I g -> (a0, a1, a2, a3) -> { g.call(a0); return 0; };
            case V_II g -> (a0, a1, a2, a3) -> { g.call(a0, (int) a1); return 0; };
            case V_III g -> (a0, a1, a2, a3) -> { g.call(a0, (int) a1, a2); return 0; };
            case V_IIII g -> (a0, a1, a2, a3) -> { g.call(a0, (int) a1, a2, a3); return 0; };
            case V_IIIII g -> (a0, a1, a2, a3) -> { g.call(a0, (int) a1, a2, a3, 0); return 0; };
            case V_IIIIII g -> (a0, a1, a2, a3) -> { g.call(a0, (int) a1, a2, a3, 0, 0); return 0; };
            case V_IIIIIII g -> (a0, a1, a2, a3) -> { g.call(a0, (int) a1, a2, a3, 0, 0, 0); return 0; };
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_ { void call(); }

    public static V_ V_(int p) { return tab[p] instanceof V_ f ? f : alt[p] instanceof V_ f ? f : adapt_V_(p); }

    private static V_ adapt_V_(int p) {
        V_ f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> () -> g.call();
            case I_I g -> () -> g.call(0);
            case I_II g -> () -> g.call(0, 0);
            case I_III g -> () -> g.call(0, 0, 0);
            case I_IIII g -> () -> g.call(0, 0, 0, 0);
            case I_IJ g -> () -> g.call(0, 0);
            case I_IJII g -> () -> g.call(0, 0, 0, 0);
            case V_I g -> () -> g.call(0);
            case V_II g -> () -> g.call(0, 0);
            case V_III g -> () -> g.call(0, 0, 0);
            case V_IIII g -> () -> g.call(0, 0, 0, 0);
            case V_IIIII g -> () -> g.call(0, 0, 0, 0, 0);
            case V_IIIIII g -> () -> g.call(0, 0, 0, 0, 0, 0);
            case V_IIIIIII g -> () -> g.call(0, 0, 0, 0, 0, 0, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_I { void call(int a0); }

    public static V_I V_I(int p) { return tab[p] instanceof V_I f ? f : alt[p] instanceof V_I f ? f : adapt_V_I(p); }

    private static V_I adapt_V_I(int p) {
        V_I f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0) -> g.call();
            case I_I g -> (a0) -> g.call(a0);
            case I_II g -> (a0) -> g.call(a0, 0);
            case I_III g -> (a0) -> g.call(a0, 0, 0);
            case I_IIII g -> (a0) -> g.call(a0, 0, 0, 0);
            case I_IJ g -> (a0) -> g.call(a0, 0);
            case I_IJII g -> (a0) -> g.call(a0, 0, 0, 0);
            case V_ g -> (a0) -> g.call();
            case V_II g -> (a0) -> g.call(a0, 0);
            case V_III g -> (a0) -> g.call(a0, 0, 0);
            case V_IIII g -> (a0) -> g.call(a0, 0, 0, 0);
            case V_IIIII g -> (a0) -> g.call(a0, 0, 0, 0, 0);
            case V_IIIIII g -> (a0) -> g.call(a0, 0, 0, 0, 0, 0);
            case V_IIIIIII g -> (a0) -> g.call(a0, 0, 0, 0, 0, 0, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_II { void call(int a0, int a1); }

    public static V_II V_II(int p) { return tab[p] instanceof V_II f ? f : alt[p] instanceof V_II f ? f : adapt_V_II(p); }

    private static V_II adapt_V_II(int p) {
        V_II f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1) -> g.call();
            case I_I g -> (a0, a1) -> g.call(a0);
            case I_II g -> (a0, a1) -> g.call(a0, a1);
            case I_III g -> (a0, a1) -> g.call(a0, a1, 0);
            case I_IIII g -> (a0, a1) -> g.call(a0, a1, 0, 0);
            case I_IJ g -> (a0, a1) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1) -> g.call(a0, a1, 0, 0);
            case V_ g -> (a0, a1) -> g.call();
            case V_I g -> (a0, a1) -> g.call(a0);
            case V_III g -> (a0, a1) -> g.call(a0, a1, 0);
            case V_IIII g -> (a0, a1) -> g.call(a0, a1, 0, 0);
            case V_IIIII g -> (a0, a1) -> g.call(a0, a1, 0, 0, 0);
            case V_IIIIII g -> (a0, a1) -> g.call(a0, a1, 0, 0, 0, 0);
            case V_IIIIIII g -> (a0, a1) -> g.call(a0, a1, 0, 0, 0, 0, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_III { void call(int a0, int a1, int a2); }

    public static V_III V_III(int p) { return tab[p] instanceof V_III f ? f : alt[p] instanceof V_III f ? f : adapt_V_III(p); }

    private static V_III adapt_V_III(int p) {
        V_III f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2) -> g.call();
            case I_I g -> (a0, a1, a2) -> g.call(a0);
            case I_II g -> (a0, a1, a2) -> g.call(a0, a1);
            case I_III g -> (a0, a1, a2) -> g.call(a0, a1, a2);
            case I_IIII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0);
            case I_IJ g -> (a0, a1, a2) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0);
            case V_ g -> (a0, a1, a2) -> g.call();
            case V_I g -> (a0, a1, a2) -> g.call(a0);
            case V_II g -> (a0, a1, a2) -> g.call(a0, a1);
            case V_IIII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0);
            case V_IIIII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0, 0);
            case V_IIIIII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0, 0, 0);
            case V_IIIIIII g -> (a0, a1, a2) -> g.call(a0, a1, a2, 0, 0, 0, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_IIII { void call(int a0, int a1, int a2, int a3); }

    public static V_IIII V_IIII(int p) { return tab[p] instanceof V_IIII f ? f : alt[p] instanceof V_IIII f ? f : adapt_V_IIII(p); }

    private static V_IIII adapt_V_IIII(int p) {
        V_IIII f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2, a3) -> g.call();
            case I_I g -> (a0, a1, a2, a3) -> g.call(a0);
            case I_II g -> (a0, a1, a2, a3) -> g.call(a0, a1);
            case I_III g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2);
            case I_IIII g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2, a3);
            case I_IJ g -> (a0, a1, a2, a3) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2, a3);
            case V_ g -> (a0, a1, a2, a3) -> g.call();
            case V_I g -> (a0, a1, a2, a3) -> g.call(a0);
            case V_II g -> (a0, a1, a2, a3) -> g.call(a0, a1);
            case V_III g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2);
            case V_IIIII g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2, a3, 0);
            case V_IIIIII g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2, a3, 0, 0);
            case V_IIIIIII g -> (a0, a1, a2, a3) -> g.call(a0, a1, a2, a3, 0, 0, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_IIIII { void call(int a0, int a1, int a2, int a3, int a4); }

    public static V_IIIII V_IIIII(int p) { return tab[p] instanceof V_IIIII f ? f : alt[p] instanceof V_IIIII f ? f : adapt_V_IIIII(p); }

    private static V_IIIII adapt_V_IIIII(int p) {
        V_IIIII f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2, a3, a4) -> g.call();
            case I_I g -> (a0, a1, a2, a3, a4) -> g.call(a0);
            case I_II g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1);
            case I_III g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2);
            case I_IIII g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2, a3);
            case I_IJ g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2, a3);
            case V_ g -> (a0, a1, a2, a3, a4) -> g.call();
            case V_I g -> (a0, a1, a2, a3, a4) -> g.call(a0);
            case V_II g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1);
            case V_III g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2);
            case V_IIII g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2, a3);
            case V_IIIIII g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2, a3, a4, 0);
            case V_IIIIIII g -> (a0, a1, a2, a3, a4) -> g.call(a0, a1, a2, a3, a4, 0, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_IIIIII { void call(int a0, int a1, int a2, int a3, int a4, int a5); }

    public static V_IIIIII V_IIIIII(int p) { return tab[p] instanceof V_IIIIII f ? f : alt[p] instanceof V_IIIIII f ? f : adapt_V_IIIIII(p); }

    private static V_IIIIII adapt_V_IIIIII(int p) {
        V_IIIIII f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2, a3, a4, a5) -> g.call();
            case I_I g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0);
            case I_II g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1);
            case I_III g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2);
            case I_IIII g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2, a3);
            case I_IJ g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2, a3);
            case V_ g -> (a0, a1, a2, a3, a4, a5) -> g.call();
            case V_I g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0);
            case V_II g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1);
            case V_III g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2);
            case V_IIII g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2, a3);
            case V_IIIII g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2, a3, a4);
            case V_IIIIIII g -> (a0, a1, a2, a3, a4, a5) -> g.call(a0, a1, a2, a3, a4, a5, 0);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }

    @FunctionalInterface
    public interface V_IIIIIII { void call(int a0, int a1, int a2, int a3, int a4, int a5, int a6); }

    public static V_IIIIIII V_IIIIIII(int p) { return tab[p] instanceof V_IIIIIII f ? f : alt[p] instanceof V_IIIIIII f ? f : adapt_V_IIIIIII(p); }

    private static V_IIIIIII adapt_V_IIIIIII(int p) {
        V_IIIIIII f = switch (tab[p]) {
            case null -> throw new NullPointerException("function pointer " + p);
            case I_ g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call();
            case I_I g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0);
            case I_II g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1);
            case I_III g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2);
            case I_IIII g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2, a3);
            case I_IJ g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1);
            case I_IJII g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2, a3);
            case V_ g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call();
            case V_I g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0);
            case V_II g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1);
            case V_III g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2);
            case V_IIII g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2, a3);
            case V_IIIII g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2, a3, a4);
            case V_IIIIII g -> (a0, a1, a2, a3, a4, a5, a6) -> g.call(a0, a1, a2, a3, a4, a5);
            default -> throw new ClassCastException(tab[p].getClass().getName());
        };
        alt[p] = f;
        return f;
    }
}
