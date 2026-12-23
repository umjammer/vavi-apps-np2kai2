package vavi.apps.np2kai2.rt;

import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;


/**
 * The C memory: one flat little endian byte array, a pointer is an <code>int</code> index into it.
 * <p>
 * layout: [0 .. 64) NULL page | C stack | static data | heap
 * <p>
 * Conventions of the ported code
 * <ul>
 *  <li>C integers up to 32 bit are held in <code>int</code>: unsigned 8/16 bit are zero extended, signed ones sign
 *      extended, unsigned 32 bit use the same bits</li>
 *  <li>a store helper returns the stored value, its <code>~a</code> variant returns the address</li>
 * </ul>
 * system property
 * <li>np2.heap ... size of the memory in MB (default 384, max 2047)</li>
 */
public final class Mem {

    private Mem() {}

    /** the memory */
    public static final byte[] mem;

    private static final int STACK_TOP = 4 * 1024 * 1024;
    /** end of the static data == start of the heap, valid after the first malloc */
    private static int brk = STACK_TOP + 64;
    private static boolean sealed;
    private static int sp = STACK_TOP;

    static {
        long mb = Math.clamp(Long.getLong("np2.heap", 384), 64, 2047);
        mem = new byte[(int) (mb << 20)];
    }

    private static final VarHandle H16 = MethodHandles.byteArrayViewVarHandle(short[].class, ByteOrder.LITTLE_ENDIAN);
    private static final VarHandle H32 = MethodHandles.byteArrayViewVarHandle(int[].class, ByteOrder.LITTLE_ENDIAN);
    private static final VarHandle H64 = MethodHandles.byteArrayViewVarHandle(long[].class, ByteOrder.LITTLE_ENDIAN);
    private static final VarHandle HF = MethodHandles.byteArrayViewVarHandle(float[].class, ByteOrder.LITTLE_ENDIAN);
    private static final VarHandle HD = MethodHandles.byteArrayViewVarHandle(double[].class, ByteOrder.LITTLE_ENDIAN);

    // ---- load

    public static int ldu8(int p) { return mem[p] & 0xff; }
    public static int lds8(int p) { return mem[p]; }
    public static int ldu16(int p) { return (short) H16.get(mem, p) & 0xffff; }
    public static int lds16(int p) { return (short) H16.get(mem, p); }
    public static int ld32(int p) { return (int) H32.get(mem, p); }
    public static long ld64(int p) { return (long) H64.get(mem, p); }
    public static float ldf32(int p) { return (float) HF.get(mem, p); }
    public static double ldf64(int p) { return (double) HD.get(mem, p); }

    // ---- store

    public static int st8(int p, int v) { mem[p] = (byte) v; return v; }
    public static int st16(int p, int v) { H16.set(mem, p, (short) v); return v; }
    public static int st32(int p, int v) { H32.set(mem, p, v); return v; }
    public static long st64(int p, long v) { H64.set(mem, p, v); return v; }
    public static float stf32(int p, float v) { HF.set(mem, p, v); return v; }
    public static double stf64(int p, double v) { HD.set(mem, p, v); return v; }

    public static int st8a(int p, int v) { mem[p] = (byte) v; return p; }
    public static int st16a(int p, int v) { H16.set(mem, p, (short) v); return p; }
    public static int st32a(int p, int v) { H32.set(mem, p, v); return p; }
    public static int st64a(int p, long v) { H64.set(mem, p, v); return p; }
    public static int stf32a(int p, float v) { HF.set(mem, p, v); return p; }
    public static int stf64a(int p, double v) { HD.set(mem, p, v); return p; }

    // ---- bit fields

    public static long getbits64(int p, int bit, int width, boolean signed) {
        long v = ld64(p) << (64 - bit - width);
        return signed ? v >> (64 - width) : v >>> (64 - width);
    }

    public static int setbits8(int p, int bit, int width, int v) {
        int m = (1 << width) - 1;
        st8(p, (ldu8(p) & ~(m << bit)) | (v & m) << bit);
        return v & m;
    }

    public static int setbits16(int p, int bit, int width, int v) {
        int m = (1 << width) - 1;
        st16(p, (ldu16(p) & ~(m << bit)) | (v & m) << bit);
        return v & m;
    }

    public static int setbits32(int p, int bit, int width, int v) {
        int m = width == 32 ? -1 : (1 << width) - 1;
        st32(p, (ld32(p) & ~(m << bit)) | (v & m) << bit);
        return v & m;
    }

    public static long setbits64(int p, int bit, int width, long v) {
        long m = width == 64 ? -1L : (1L << width) - 1;
        st64(p, (ld64(p) & ~(m << bit)) | (v & m) << bit);
        return v & m;
    }

    // ---- block

    /** memcpy/memmove, returns dst */
    public static int copy(int dst, int src, int n) {
        System.arraycopy(mem, src, mem, dst, n);
        return dst;
    }

    /** memset, returns p */
    public static int fill(int p, int v, int n) {
        Arrays.fill(mem, p, p + n, (byte) v);
        return p;
    }

    // ---- allocation

    /** allocates static data */
    public static synchronized int alloc(int size, int align) {
        if (sealed) { // a class which was loaded after the startup
            return Libc.calloc(1, Math.max(size, 1));
        }
        align = Math.max(align, size >= 64 ? 16 : 4);
        int p = (brk + align - 1) & -align;
        brk = p + size;
        return p;
    }

    /** ends the static allocation, returns the start of the heap */
    static synchronized int seal() {
        sealed = true;
        return (brk + 4095) & -4096;
    }

    // ---- C stack

    /** @param n frame size, multiple of 16 */
    public static int enter(int n) { return sp -= n; }
    public static void leave(int p) { sp = p; }
    public static int leave(int p, int v) { sp = p; return v; }
    public static long leave(int p, long v) { sp = p; return v; }
    public static float leave(int p, float v) { sp = p; return v; }
    public static double leave(int p, double v) { sp = p; return v; }
    public static int sp() { return sp; }

    // ---- expression helpers

    /** a, then b is evaluated, the value is a (post increment) */
    public static int first(int a, int b) { return a; }
    public static long first(long a, long b) { return a; }
    public static float first(float a, float b) { return a; }
    public static double first(double a, double b) { return a; }

    /** C comma operator */
    public static int last(int a, int b) { return b; }
    public static long last(long a, long b) { return b; }
    public static double last(double a, double b) { return b; }

    public static RuntimeException unreachable() { return new IllegalStateException("unreachable"); }

    // ---- conversion

    public static double ul2d(long v) {
        if (v >= 0) return v;
        return (double) ((v >>> 1) | (v & 1)) * 2.0;
    }

    public static float ul2f(long v) {
        if (v >= 0) return v;
        return (float) ((v >>> 1) | (v & 1)) * 2.0f;
    }

    public static long d2ul(double v) {
        if (v >= 0x1p63) return (long) (v - 0x1p63) ^ Long.MIN_VALUE;
        return (long) v;
    }

    // ---- variable arguments

    private static final int VA_SIZE = 65536;
    private static final int vabuf = alloc(VA_SIZE, 16);
    private static int vapos;

    /** builds a va_list. the area is reused cyclically, a list lives as long as the call it is made for */
    public static int va(Object... args) {
        int n = args.length * 8;
        if (vapos + n > VA_SIZE) vapos = 0;
        int p = vabuf + vapos;
        vapos += n;
        int q = p;
        for (Object o : args) {
            switch (o) {
            case Long l -> { q = (q + 7) & -8; st64(q, l); q += 8; }
            case Double d -> { q = (q + 7) & -8; stf64(q, d); q += 8; }
            case Float f -> { q = (q + 7) & -8; stf64(q, f); q += 8; }
            case Number i -> { st32(q, i.intValue()); q += 4; }
            default -> throw new IllegalArgumentException(o.getClass().getName());
            }
        }
        return p;
    }

    // ---- function pointer

    public static int fn(Object f) { return Fn.add(f); }

    // ---- static data

    /** C string literal */
    public static int cstr(String s) { return cbytes(s.getBytes(StandardCharsets.UTF_8)); }
    /** C string literal including non utf-8 bytes */
    public static int cstr8(String s) { return cbytes(s.getBytes(StandardCharsets.ISO_8859_1)); }

    private static int cbytes(byte[] b) {
        int p = alloc(b.length + 1, 1);
        System.arraycopy(b, 0, mem, p, b.length);
        return p;
    }

    /** char array contents, w/o terminator */
    public static void stz(int p, String s) { byte[] b = s.getBytes(StandardCharsets.UTF_8); System.arraycopy(b, 0, mem, p, b.length); }
    public static void stz8(int p, String s) { byte[] b = s.getBytes(StandardCharsets.ISO_8859_1); System.arraycopy(b, 0, mem, p, b.length); }

    public static void init8(int p, int... v) { for (int x : v) mem[p++] = (byte) x; }
    public static void init16(int p, int... v) { for (int x : v) { st16(p, x); p += 2; } }
    public static void init32(int p, int... v) { for (int x : v) { st32(p, x); p += 4; } }
    public static void init64(int p, long... v) { for (long x : v) { st64(p, x); p += 8; } }
    public static void initf32(int p, float... v) { for (float x : v) { stf32(p, x); p += 4; } }
    public static void initf64(int p, double... v) { for (double x : v) { stf64(p, x); p += 8; } }

    /** loads a large table from the resource */
    public static void load(int p, String name, int len) {
        try (InputStream is = Mem.class.getResourceAsStream("/vavi/apps/np2kai2/data/" + name)) {
            if (is == null || is.readNBytes(mem, p, len) != len) throw new IllegalStateException("broken resource: " + name);
        } catch (IOException e) {
            throw new IllegalStateException(name, e);
        }
    }

    // ---- java string

    public static String str(int p) {
        if (p == 0) return null;
        return new String(mem, p, Libc.strlen(p), StandardCharsets.UTF_8);
    }
}
