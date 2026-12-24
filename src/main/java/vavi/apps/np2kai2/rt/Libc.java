package vavi.apps.np2kai2.rt;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.AccessDeniedException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileStore;
import java.nio.file.FileSystemException;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.NotDirectoryException;
import java.nio.file.OpenOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermission;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.locks.LockSupport;

import vavi.apps.np2kai2.struct.dirent;
import vavi.apps.np2kai2.struct.stat;
import vavi.apps.np2kai2.struct.statvfs;
import vavi.apps.np2kai2.struct.termios;
import vavi.apps.np2kai2.struct.timespec;
import vavi.apps.np2kai2.struct.timeval;
import vavi.apps.np2kai2.struct.tm;

import static java.lang.System.getLogger;
import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * The part of the C library the ported code needs.
 */
public final class Libc {

    private static final Logger logger = getLogger(Libc.class.getName());

    private Libc() {}

    // ---- malloc

    /** block header size, the header holds the block size */
    private static final int HDR = 16;
    private static int heapEnd;
    /** free blocks: address -> size */
    private static final TreeMap<Integer, Integer> free = new TreeMap<>();
    /** free blocks: size << 32 | address */
    private static final TreeSet<Long> bySize = new TreeSet<>();

    private static void addFree(int p, int n) { free.put(p, n); bySize.add((long) n << 32 | p); }
    private static void delFree(int p, int n) { free.remove(p); bySize.remove((long) n << 32 | p); }

    public static synchronized int malloc(int size) {
        if (heapEnd == 0) heapEnd = Mem.seal();
        if (size < 0 || size > mem.length - 64) return 0;
        int n = (Math.max(size, 1) + HDR + 15) & -16;
        Long f = bySize.ceiling((long) n << 32);
        int p;
        if (f != null) {
            p = f.intValue();
            int z = (int) (f >> 32);
            delFree(p, z);
            if (z - n >= 64) addFree(p + n, z - n); else n = z;
        } else {
            if (n > mem.length - heapEnd) {
                logger.log(Level.WARNING, "out of memory: " + size + ", increase the system property np2.heap");
                return 0;
            }
            p = heapEnd;
            heapEnd += n;
        }
        st32(p, n);
        return p + HDR;
    }

    public static synchronized void free(int a) {
        if (a == 0) return;
        int p = a - HDR, n = ld32(p);
        Map.Entry<Integer, Integer> e = free.higherEntry(p);
        if (e != null && e.getKey() == p + n) { delFree(e.getKey(), e.getValue()); n += e.getValue(); }
        e = free.lowerEntry(p);
        if (e != null && e.getKey() + e.getValue() == p) { delFree(e.getKey(), e.getValue()); p = e.getKey(); n += e.getValue(); }
        if (p + n == heapEnd) heapEnd = p; else addFree(p, n);
    }

    public static int calloc(int n, int size) {
        long z = (n & 0xffff_ffffL) * (size & 0xffff_ffffL);
        if (z > Integer.MAX_VALUE) return 0;
        int p = malloc((int) z);
        if (p != 0) fill(p, 0, (int) z);
        return p;
    }

    public static int realloc(int a, int size) {
        if (a == 0) return malloc(size);
        int n = ld32(a - HDR) - HDR;
        if (size <= n) return a;
        int p = malloc(size);
        if (p != 0) {
            copy(p, a, n);
            free(a);
        }
        return p;
    }

    // ---- string

    public static int memcpy(int d, int s, int n) { return copy(d, s, n); }
    public static int memmove(int d, int s, int n) { return copy(d, s, n); }
    public static int memset(int p, int v, int n) { return fill(p, v, n); }

    public static int memcmp(int a, int b, int n) {
        int i = java.util.Arrays.mismatch(mem, a, a + n, mem, b, b + n);
        return i < 0 ? 0 : ldu8(a + i) - ldu8(b + i);
    }

    public static int strlen(int p) {
        int q = p;
        while (mem[q] != 0) q++;
        return q - p;
    }

    public static int strnlen(int p, int n) {
        int i = 0;
        while (i != n && mem[p + i] != 0) i++;
        return i;
    }

    public static int strcpy(int d, int s) { return copy(d, s, strlen(s) + 1); }

    public static int strncpy(int d, int s, int n) {
        int l = strnlen(s, n);
        copy(d, s, l);
        if (n - l != 0) fill(d + l, 0, n - l);
        return d;
    }

    public static int strcat(int d, int s) { strcpy(d + strlen(d), s); return d; }

    public static int strncat(int d, int s, int n) {
        int p = d + strlen(d), l = strnlen(s, n);
        copy(p, s, l);
        st8(p + l, 0);
        return d;
    }

    public static int strcmp(int a, int b) { return strncmp(a, b, -1); }

    public static int strncmp(int a, int b, int n) {
        for (int i = 0; i != n; i++) {
            int x = ldu8(a + i), y = ldu8(b + i);
            if (x != y) return x - y;
            if (x == 0) break;
        }
        return 0;
    }

    private static int lower(int c) { return c >= 'A' && c <= 'Z' ? c + 32 : c; }

    public static int strcasecmp(int a, int b) { return strncasecmp(a, b, -1); }

    public static int strncasecmp(int a, int b, int n) {
        for (int i = 0; i != n; i++) {
            int x = lower(ldu8(a + i)), y = lower(ldu8(b + i));
            if (x != y) return x - y;
            if (x == 0) break;
        }
        return 0;
    }

    public static int strchr(int p, int c) {
        for (; ; p++) {
            if (mem[p] == (byte) c) return p;
            if (mem[p] == 0) return 0;
        }
    }

    public static int strrchr(int p, int c) {
        int r = 0;
        for (;; p++) {
            if (mem[p] == (byte) c) r = p;
            if (mem[p] == 0) return r;
        }
    }

    /** as the "C" locale */
    public static int towupper(int c) { return c >= 'a' && c <= 'z' ? c - 0x20 : c; }

    public static int strdup(int s) {
        int p = malloc(strlen(s) + 1);
        return p == 0 ? 0 : strcpy(p, s);
    }

    /** makes a C string on the heap */
    public static int newString(String s) {
        byte[] b = s.getBytes(StandardCharsets.UTF_8);
        int p = malloc(b.length + 1);
        System.arraycopy(b, 0, mem, p, b.length);
        st8(p + b.length, 0);
        return p;
    }

    // ---- math

    public static double sin(double v) { return Math.sin(v); }
    public static double cos(double v) { return Math.cos(v); }
    public static double tan(double v) { return Math.tan(v); }
    public static double atan2(double y, double x) { return Math.atan2(y, x); }
    public static double pow(double a, double b) { return a == 1 ? 1 : Math.pow(a, b); }
    public static double log(double v) { return Math.log(v); }
    public static double sqrt(double v) { return Math.sqrt(v); }
    public static double floor(double v) { return Math.floor(v); }
    public static double ceil(double v) { return Math.ceil(v); }
    public static float floorf(float v) { return (float) Math.floor(v); }
    public static float ceilf(float v) { return (float) Math.ceil(v); }
    public static int __j_isnan(double v) { return Double.isNaN(v) ? 1 : 0; }
    public static int abs(int v) { return Math.abs(v); }

    // ---- stdlib

    private static int seed = 1;

    /** 0 ~ 0x7fffffff */
    public static int rand() {
        seed = (int) ((seed & 0xffff_ffffL) * 16807 % 0x7fff_ffff);
        return seed;
    }

    public static void qsort(int base, int n, int size, int cmp) {
        if (n < 2) return;
        Fn.I_II f = Fn.I_II(cmp);
        int w = malloc(n * size);
        copy(w, base, n * size);
        List<Integer> l = new ArrayList<>(n);
        for (int i = 0; i < n; i++) l.add(w + i * size);
        l.sort(f::call);
        for (int i = 0; i < n; i++) copy(base + i * size, l.get(i), size);
        free(w);
    }

    private static final Map<String, Integer> env = new HashMap<>();

    /** a system property "np2.env.NAME" precedes the environment variable */
    public static int getenv(int name) {
        String n = str(name);
        String v = System.getProperty("np2.env." + n, System.getenv(n));
        if (v == null && n.equals("HOME")) v = System.getProperty("user.home");
        return v == null ? 0 : env.computeIfAbsent(v, Libc::newString);
    }

    private static final Deque<Integer> exits = new ArrayDeque<>();

    public static int atexit(int f) { exits.push(f); return 0; }

    /** runs functions registered by atexit */
    public static void runExits() { while (!exits.isEmpty()) Fn.V_(exits.pop()).call(); }

    public static RuntimeException exit(int code) {
        runExits();
        Sdl.SDL_Quit();
        System.exit(code);
        return new IllegalStateException();
    }

    public static RuntimeException longjmp(int buf, int val) { throw new LongJmp(buf, val); }

    /** no native plug-in modules */
    public static int dlopen(int name, int mode) { return 0; }
    public static int dlsym(int h, int name) { return 0; }
    public static int dlclose(int h) { return 0; }

    public static int sleep(int s) { LockSupport.parkNanos(s * 1_000_000_000L); return 0; }
    public static int sched_yield() { Thread.yield(); return 0; }

    /** used by the TAP network threads only, which need a device java has no access to */
    public static int pthread_create(int t, int attr, int func, int arg) { return 35; }
    public static int pthread_join(int t, int ret) { return 0; }

    public static final int fp_TTF_Quit = fn((Fn.V_) Sdl::TTF_Quit);

    // ---- printf

    public static int __j_va_next(int ap, int size) {
        int p = ld32(ap);
        if (size >= 8) p = (p + 7) & -8;
        st32(ap, p + ((size + 3) & -4));
        return p;
    }

    /** formats bytes, <code>%s</code> passes bytes through */
    static byte[] format(int fmt, int ap) {
        StringBuilder o = new StringBuilder(); // latin 1
        for (int c; (c = ldu8(fmt++)) != 0; ) {
            if (c != '%') { o.append((char) c); continue; }
            boolean left = false, zero = false, plus = false, space = false, alt = false;
            flags:
            for (; ; fmt++) {
                switch (ldu8(fmt)) {
                case '-' -> left = true;
                case '0' -> zero = true;
                case '+' -> plus = true;
                case ' ' -> space = true;
                case '#' -> alt = true;
                default -> { break flags; }
                }
            }
            int width = 0, prec = -1, lng = 0;
            if (ldu8(fmt) == '*') { width = ld32(ap); ap += 4; fmt++; if (width < 0) { left = true; width = -width; } }
            while (ldu8(fmt) >= '0' && ldu8(fmt) <= '9') width = width * 10 + ldu8(fmt++) - '0';
            if (ldu8(fmt) == '.') {
                fmt++;
                prec = 0;
                if (ldu8(fmt) == '*') { prec = ld32(ap); ap += 4; fmt++; }
                while (ldu8(fmt) >= '0' && ldu8(fmt) <= '9') prec = prec * 10 + ldu8(fmt++) - '0';
            }
            for (; ; fmt++) {
                c = ldu8(fmt);
                if (c == 'l') lng++; else if (c == 'h') lng--; else if (c == 'q' || c == 'j') lng = 2; else if (c != 'z' && c != 't') break;
            }
            fmt++;
            String s, sign = "";
            switch (c) {
            case '%' -> { o.append('%'); continue; }
            case 'c' -> { s = String.valueOf((char) (ld32(ap) & 0xff)); ap += 4; zero = false; }
            case 's' -> {
                int p = ld32(ap); ap += 4;
                s = p == 0 ? "(null)" : new String(mem, p, strnlen(p, prec), StandardCharsets.ISO_8859_1);
                zero = false;
            }
            case 'd', 'i', 'u', 'x', 'X', 'o', 'p' -> {
                long v;
                if (lng >= 2) { ap = (ap + 7) & -8; v = ld64(ap); ap += 8; }
                else {
                    v = ld32(ap); ap += 4;
                    if (lng == -1) v = c == 'd' || c == 'i' ? (short) v : v & 0xffff;
                    if (lng <= -2) v = c == 'd' || c == 'i' ? (byte) v : v & 0xff;
                    if (c != 'd' && c != 'i') v &= 0xffff_ffffL;
                }
                s = switch (c) {
                case 'd', 'i' -> {
                    sign = v < 0 ? "-" : plus ? "+" : space ? " " : "";
                    yield v < 0 ? Long.toUnsignedString(-v) : Long.toString(v);
                }
                case 'u' -> Long.toUnsignedString(v);
                case 'o' -> (alt ? "0" : "") + Long.toOctalString(v);
                default -> {
                    if (c == 'p' || alt && v != 0) sign = c == 'X' ? "0X" : "0x";
                    yield c == 'X' ? Long.toHexString(v).toUpperCase() : Long.toHexString(v);
                }
                };
                if (prec >= 0) {
                    zero = false;
                    if (prec == 0 && v == 0) s = "";
                    s = "0".repeat(Math.max(0, prec - s.length())) + s;
                }
            }
            case 'f', 'F', 'e', 'E', 'g', 'G' -> {
                ap = (ap + 7) & -8;
                double v = ldf64(ap); ap += 8;
                sign = v < 0 || 1 / v < 0 ? "-" : plus ? "+" : space ? " " : "";
                v = Math.abs(v);
                if (Double.isNaN(v) || Double.isInfinite(v)) { s = Double.isNaN(v) ? "nan" : "inf"; zero = false; }
                else if (c == 'g' || c == 'G') s = formatG(v, prec < 0 ? 6 : Math.max(prec, 1), alt);
                else s = String.format(java.util.Locale.ROOT, "%." + (prec < 0 ? 6 : prec) + (c == 'e' || c == 'E' ? "e" : "f"), new java.math.BigDecimal(v));
                if (c == 'E' || c == 'G') s = s.toUpperCase();
            }
            default -> { logger.log(Level.DEBUG, "unknown printf conversion: " + (char) c); continue; }
            }
            int pad = Math.max(0, width - s.length() - sign.length());
            if (left) o.append(sign).append(s).repeat(' ', pad);
            else if (zero) o.append(sign).repeat('0', pad).append(s);
            else o.repeat(' ', pad).append(sign).append(s);
        }
        return o.toString().getBytes(StandardCharsets.ISO_8859_1);
    }

    private static String formatG(double v, int prec, boolean alt) {
        String e = String.format(java.util.Locale.ROOT, "%." + (prec - 1) + "e", new java.math.BigDecimal(v));
        int x = Integer.parseInt(e.substring(e.indexOf('e') + 1));
        if (v == 0) x = 0;
        String s = x < -4 || x >= prec ? e.substring(0, e.indexOf('e')) : String.format(java.util.Locale.ROOT, "%." + (prec - 1 - x) + "f", new java.math.BigDecimal(v));
        if (!alt && s.indexOf('.') >= 0) s = s.replaceAll("\\.?0+$", "");
        return x < -4 || x >= prec ? s + e.substring(e.indexOf('e')) : s;
    }

    public static int vsnprintf(int buf, int size, int fmt, int ap) {
        byte[] b = format(fmt, ap);
        if (size != 0) {
            int n = size < 0 ? b.length : Math.min(b.length, size - 1);
            System.arraycopy(b, 0, mem, buf, n);
            st8(buf + n, 0);
        }
        return b.length;
    }

    public static int snprintf(int buf, int size, int fmt, int ap) { return vsnprintf(buf, size, fmt, ap); }
    public static int sprintf(int buf, int fmt, int ap) { return vsnprintf(buf, -1, fmt, ap); }

    public static int printf(int fmt, int ap) {
        byte[] b = format(fmt, ap);
        System.out.write(b, 0, b.length);
        System.out.flush();
        return b.length;
    }

    public static int fprintf(int f, int fmt, int ap) {
        byte[] b = format(fmt, ap);
        if (f == stderr) {
            System.err.write(b, 0, b.length);
            System.err.flush();
            return b.length;
        }
        try {
            files.get(f).write(b, 0, b.length);
            return b.length;
        } catch (IOException e) {
            return -1;
        }
    }

    public static void perror(int s) { System.err.println(str(s) + ": error"); }

    // ---- stdio

    public static final int stderr = alloc(4, 4);

    /** buffered random access file */
    private static final class CFile {
        final RandomAccessFile f;
        Path path;
        final boolean append;
        final byte[] buf = new byte[8192];
        /** file position of the buffer */
        long base;
        /** valid bytes, position in the buffer */
        int len, pos;
        boolean dirty;

        CFile(RandomAccessFile f, Path path, boolean append) { this.f = f; this.path = path; this.append = append; }

        long tell() { return base + pos; }

        synchronized void flush() throws IOException {
            if (dirty) {
                f.seek(base);
                f.write(buf, 0, len);
                dirty = false;
            }
        }

        synchronized void seek(long p) throws IOException {
            flush(); // as fseek(3), others (the host drive) look at the file size
            if (p >= base && p <= base + len) { pos = (int) (p - base); return; }
            base = p;
            len = pos = 0;
        }

        synchronized int read(byte[] b, int off, int n) throws IOException {
            int done = 0;
            while (done < n) {
                if (pos == len) {
                    seekNext();
                    f.seek(base);
                    if (n - done >= buf.length) {
                        int r = f.read(b, off + done, n - done);
                        if (r <= 0) break;
                        base += r;
                        done += r;
                        continue;
                    }
                    int r = f.read(buf, 0, buf.length);
                    if (r <= 0) break;
                    len = r;
                }
                int m = Math.min(n - done, len - pos);
                System.arraycopy(buf, pos, b, off + done, m);
                pos += m;
                done += m;
            }
            return done;
        }

        private void seekNext() throws IOException {
            flush();
            base += pos;
            len = pos = 0;
        }

        synchronized void write(byte[] b, int off, int n) throws IOException {
            if (append) { flush(); base = f.length(); len = pos = 0; }
            if (n >= buf.length) {
                seekNext();
                f.seek(base);
                f.write(b, off, n);
                base += n;
                return;
            }
            if (pos + n > buf.length) seekNext();
            System.arraycopy(b, off, buf, pos, n);
            pos += n;
            len = Math.max(len, pos);
            dirty = true;
        }
    }

    private static final Map<Integer, CFile> files = new java.util.concurrent.ConcurrentHashMap<>();
    /** fileno of a FILE is its pointer */
    private static CFile file(int f) { return files.get(f); }

    private static Path path(int name) { return Path.of(str(name)); }

    public static int fopen(int name, int mode) {
        String m = str(mode).replace("b", "").replace("t", "");
        try {
            Path p = path(name);
            if (Files.isDirectory(p)) return 0;
            boolean exists = Files.exists(p);
            if (m.startsWith("r") && !exists) return 0;
            RandomAccessFile r = new RandomAccessFile(p.toFile(), m.equals("r") ? "r" : "rw");
            if (m.startsWith("w")) r.setLength(0);
            int h = malloc(4);
            files.put(h, new CFile(r, p, m.startsWith("a")));
            return h;
        } catch (IOException | RuntimeException e) {
            logger.log(Level.DEBUG, "fopen: " + e);
            return 0;
        }
    }

    public static int fclose(int h) {
        CFile f = files.remove(h);
        if (f == null) return -1;
        free(h);
        try (RandomAccessFile r = f.f) {
            f.flush();
            return 0;
        } catch (IOException e) {
            logger.log(Level.WARNING, f.path + ": " + e);
            return -1;
        }
    }

    /** closes all, for the abnormal end */
    private static long lastSync = System.nanoTime();

    /** writes the buffered data of all files, so disk images are kept even if the process is killed */
    static void syncAll() {
        for (CFile f : files.values()) {
            try {
                f.flush();
            } catch (IOException e) {
                logger.log(Level.WARNING, f.path + ": " + e);
            }
        }
    }

    /** {@link #syncAll()} once a second */
    static void sync() {
        long t = System.nanoTime();
        if (t - lastSync < 1_000_000_000L) return;
        lastSync = t;
        syncAll();
    }

    static { Runtime.getRuntime().addShutdownHook(new Thread(Libc::syncAll, "sync")); }

    static void closeAll() { for (int h : List.copyOf(files.keySet())) fclose(h); }

    public static int fread(int p, int size, int n, int h) {
        long z = (size & 0xffff_ffffL) * (n & 0xffff_ffffL);
        if (z == 0) return 0;
        try {
            return Integer.divideUnsigned(file(h).read(mem, p, (int) Math.min(z, mem.length - p)), size);
        } catch (IOException e) {
            return 0;
        }
    }

    public static int fwrite(int p, int size, int n, int h) {
        if (size == 0 || n == 0) return 0;
        if (h == stderr) { System.err.write(mem, p, size * n); return n; }
        try {
            file(h).write(mem, p, size * n);
            return n;
        } catch (IOException e) {
            return 0;
        }
    }

    public static int fgets(int buf, int size, int h) {
        try {
            CFile f = file(h);
            int n = 0;
            while (n < size - 1) {
                if (f.read(mem, buf + n, 1) != 1) break;
                if (mem[buf + n++] == '\n') break;
            }
            if (n == 0) return 0;
            st8(buf + n, 0);
            return buf;
        } catch (IOException e) {
            return 0;
        }
    }

    public static int fseeko(int h, long pos, int whence) {
        try {
            CFile f = file(h);
            if (whence == 2) f.flush();
            long p = pos + (whence == 1 ? f.tell() : whence == 2 ? f.f.length() : 0);
            if (p < 0) return -1;
            f.seek(p);
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int fseek(int h, int pos, int whence) { return fseeko(h, pos, whence); }
    public static long ftello(int h) { return file(h).tell(); }
    public static int ftell(int h) { return (int) file(h).tell(); }

    public static int fflush(int h) {
        if (h == 0 || h == stderr) return 0;
        try {
            file(h).flush();
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int fileno(int h) { return h; }

    public static int fsync(int fd) {
        try {
            if (devices.get(fd) instanceof FdFile f) { if (f.ch != null) f.ch.force(true); return 0; }
            file(fd).flush();
            file(fd).f.getFD().sync();
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int ftruncate(int fd, long length) {
        try {
            if (devices.get(fd) instanceof FdFile f) { f.truncate(length); return 0; }
            CFile f = file(fd);
            long pos = f.tell();
            f.flush();
            f.len = f.pos = 0;
            f.base = pos;
            f.f.setLength(length);
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int futimes(int fd, int tv) {
        try {
            CFile f = file(fd);
            f.flush();
            Files.getFileAttributeView(f.path, java.nio.file.attribute.BasicFileAttributeView.class).setTimes(time(tv + timeval.SIZEOF), time(tv), null);
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    /** access, modification */
    public static int futimens(int fd, int ts) {
        try {
            Path p = devices.get(fd) instanceof FdFile f ? f.path : file(fd).path;
            if (!(devices.get(fd) instanceof FdFile)) fflush(fd);
            Files.getFileAttributeView(p, java.nio.file.attribute.BasicFileAttributeView.class).setTimes(timeNs(ts + timespec.SIZEOF), timeNs(ts), null);
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    private static FileTime timeNs(int ts) { return FileTime.from(Instant.ofEpochSecond(ld64(ts + timespec.tv_sec), ld32(ts + timespec.tv_nsec))); }

    private static FileTime time(int tv) {
        return FileTime.from(Instant.ofEpochSecond(ld64(tv + timeval.tv_sec), ld32(tv + timeval.tv_usec) * 1000L));
    }

    public static int errno;

    /** sets errno @return -1 */
    private static int error(java.lang.Exception e) {
        String m = e instanceof FileSystemException f && f.getReason() != null ? f.getReason() : String.valueOf(e.getMessage());
        errno = switch (e) {
            case NoSuchFileException _ -> 2;
            case java.io.FileNotFoundException _ -> 2;
            case FileAlreadyExistsException _ -> 17;
            case DirectoryNotEmptyException _ -> 66;
            case NotDirectoryException _ -> 20;
            case AccessDeniedException _ -> 13;
            case AtomicMoveNotSupportedException _ -> 18;
            case InvalidPathException _ -> 22;
            default -> {
                for (int i = 0; i < REASON.length; i++) if (m.contains(REASON[i])) yield REASON_NO[i];
                yield 5;
            }
        };
        return -1;
    }

    private static final String[] REASON = {"Permission denied", "not permitted", "Not a directory", "Is a directory", "not empty", "No space", "Read-only", "name too long", "Too many open", "Invalid argument", "busy", "Too many levels"};
    private static final int[] REASON_NO = {13, 1, 20, 21, 66, 28, 30, 63, 24, 22, 16, 62};

    public static int remove(int name) {
        try {
            Files.delete(path(name));
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int unlink(int name) {
        if (!Files.isDirectory(path(name), LinkOption.NOFOLLOW_LINKS)) return remove(name);
        errno = 1;
        return -1;
    }

    public static int rmdir(int name) {
        Path p = path(name);
        if (Files.isDirectory(p, LinkOption.NOFOLLOW_LINKS)) return remove(name);
        errno = Files.exists(p, LinkOption.NOFOLLOW_LINKS) ? 20 : 2;
        return -1;
    }

    public static int chmod(int name, int mode) {
        Path p = path(name);
        try {
            if (p.getFileSystem().supportedFileAttributeViews().contains("posix")) {
                Set<PosixFilePermission> s = EnumSet.noneOf(PosixFilePermission.class);
                for (PosixFilePermission v : PosixFilePermission.values()) if ((mode & 0400 >> v.ordinal()) != 0) s.add(v);
                Files.setPosixFilePermissions(p, s);
            } else if (!p.toFile().setWritable((mode & 0200) != 0)) {
                errno = 13;
                return -1;
            }
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int getcwd(int buf, int size) {
        byte[] b = Path.of("").toAbsolutePath().toString().getBytes(StandardCharsets.UTF_8);
        if (b.length >= size) { errno = 34; return 0; }
        System.arraycopy(b, 0, mem, buf, b.length);
        st8(buf + b.length, 0);
        return buf;
    }

    public static int statvfs(int name, int v) {
        try {
            FileStore s = Files.getFileStore(path(name));
            long bs = 4096;
            try { bs = s.getBlockSize(); } catch (UnsupportedOperationException _) {}
            fill(v, 0, statvfs.SIZEOF);
            st32(v + statvfs.f_bsize, (int) bs);
            st32(v + statvfs.f_frsize, (int) bs);
            st64(v + statvfs.f_blocks, s.getTotalSpace() / bs);
            st64(v + statvfs.f_bfree, s.getUnallocatedSpace() / bs);
            st64(v + statvfs.f_bavail, s.getUsableSpace() / bs);
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int mkdir(int name, int mode) {
        try {
            Files.createDirectory(path(name));
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int rename(int from, int to) {
        try {
            Path f = path(from), t = path(to);
            Files.move(f, t, StandardCopyOption.ATOMIC_MOVE);
            // opened files follow
            for (CFile c : files.values()) if (c.path.startsWith(f)) c.path = moved(c.path, f, t);
            for (Device d : devices.values()) if (d instanceof FdFile c && c.path.startsWith(f)) c.path = moved(c.path, f, t);
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    private static Path moved(Path p, Path from, Path to) { return p.equals(from) ? to : to.resolve(from.relativize(p)); }

    // ---- stat

    private static int stat(Path p, int sb, LinkOption... opts) {
        try {
            BasicFileAttributes a = Files.readAttributes(p, BasicFileAttributes.class, opts);
            fill(sb, 0, stat.SIZEOF);
            int mode, dev = 0, nlink = 1;
            long ino;
            if (p.getFileSystem().supportedFileAttributeViews().contains("unix")) {
                Map<String, Object> u = Files.readAttributes(p, "unix:mode,dev,ino,nlink", opts);
                mode = (Integer) u.get("mode");
                dev = (int) (long) (Long) u.get("dev");
                ino = (Long) u.get("ino");
                nlink = (Integer) u.get("nlink");
            } else {
                mode = a.isDirectory() ? 0040000 : a.isSymbolicLink() ? 0120000 : a.isRegularFile() ? 0100000 : 0020000;
                if (Files.isReadable(p)) mode |= 0444;
                if (Files.isWritable(p)) mode |= 0200;
                if (a.isDirectory() || Files.isExecutable(p)) mode |= 0111;
                // the file systems of windows are case insensitive
                String n = p.toAbsolutePath().normalize().toString().toLowerCase(java.util.Locale.ROOT);
                ino = n.hashCode() & 0xffff_ffffL | (long) new StringBuilder(n).reverse().toString().hashCode() << 32;
            }
            st32(sb + stat.st_mode, mode);
            st32(sb + stat.st_dev, dev);
            st32(sb + stat.st_nlink, nlink);
            st64(sb + stat.st_ino, ino);
            st64(sb + stat.st_size, a.size());
            st64(sb + stat.st_atime, a.lastAccessTime().toInstant().getEpochSecond());
            st64(sb + stat.st_mtime, a.lastModifiedTime().toInstant().getEpochSecond());
            st64(sb + stat.st_ctime, a.lastModifiedTime().toInstant().getEpochSecond());
            Instant birth = a.creationTime().toInstant();
            st64(sb + stat.st_birthtime, birth.getEpochSecond());
            st64(sb + stat.st_birthtimespec + timespec.tv_sec, birth.getEpochSecond());
            st32(sb + stat.st_birthtimespec + timespec.tv_nsec, birth.getNano());
            return 0;
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int stat(int name, int sb) { return stat(path(name), sb); }
    public static int lstat(int name, int sb) { return stat(path(name), sb, LinkOption.NOFOLLOW_LINKS); }

    public static int fstat(int fd, int sb) {
        if (devices.get(fd) instanceof FdFile f) return f.stat(sb);
        CFile f = file(fd);
        if (f == null) return -1;
        fflush(fd);
        return stat(f.path, sb);
    }

    // ---- dirent

    private static final class Dir { final Deque<String> names = new ArrayDeque<>(); Path path; int ent; }

    private static final Map<Integer, Dir> dirs = new HashMap<>();

    public static int opendir(int name) {
        Dir d = new Dir();
        d.path = path(name);
        d.names.add(".");
        d.names.add("..");
        try (DirectoryStream<Path> s = Files.newDirectoryStream(d.path)) {
            for (Path p : s) d.names.add(p.getFileName().toString());
        } catch (IOException | RuntimeException e) {
            error(e);
            return 0;
        }
        d.ent = malloc(dirent.SIZEOF);
        int h = malloc(4);
        dirs.put(h, d);
        return h;
    }

    public static int readdir(int h) {
        Dir d = dirs.get(h);
        String n = d.names.poll();
        if (n == null) return 0;
        byte[] b = n.getBytes(StandardCharsets.UTF_8);
        int len = Math.min(b.length, 1023);
        fill(d.ent, 0, dirent.SIZEOF);
        System.arraycopy(b, 0, mem, d.ent + dirent.d_name, len);
        Path p = d.path.resolve(n);
        st8(d.ent + dirent.d_type, Files.isSymbolicLink(p) ? 10 : Files.isDirectory(p) ? 4 : 8);
        return d.ent;
    }

    public static int closedir(int h) {
        Dir d = dirs.remove(h);
        if (d == null) return -1;
        free(d.ent);
        free(h);
        return 0;
    }

    // ---- time

    public static int gettimeofday(int tv, int tz) {
        Instant i = Instant.now();
        st64(tv + timeval.tv_sec, i.getEpochSecond());
        st32(tv + timeval.tv_usec, i.getNano() / 1000);
        return 0;
    }

    private static final int tmbuf = alloc(tm.SIZEOF, 4);

    public static int localtime(int t) { return localtime_r(t, tmbuf); }
    public static int localtime_r(int t, int r) { return tm(t, r, ZoneId.systemDefault()); }
    public static int gmtime_r(int t, int r) { return tm(t, r, java.time.ZoneOffset.UTC); }

    private static int tm(int t, int tmbuf, ZoneId zone) {
        ZonedDateTime d;
        try {
            d = Instant.ofEpochSecond(ld64(t)).atZone(zone);
        } catch (DateTimeException e) {
            errno = 84;
            return 0;
        }
        st32(tmbuf + tm.tm_sec, d.getSecond());
        st32(tmbuf + tm.tm_min, d.getMinute());
        st32(tmbuf + tm.tm_hour, d.getHour());
        st32(tmbuf + tm.tm_mday, d.getDayOfMonth());
        st32(tmbuf + tm.tm_mon, d.getMonthValue() - 1);
        st32(tmbuf + tm.tm_year, d.getYear() - 1900);
        st32(tmbuf + tm.tm_wday, d.getDayOfWeek().getValue() % 7);
        st32(tmbuf + tm.tm_yday, d.getDayOfYear() - 1);
        st32(tmbuf + tm.tm_isdst, d.getZone().getRules().isDaylightSavings(d.toInstant()) ? 1 : 0);
        return tmbuf;
    }

    public static long mktime(int t) {
        try {
            return LocalDateTime.of(ld32(t + tm.tm_year) + 1900, 1, 1, 0, 0)
                    .plusMonths(ld32(t + tm.tm_mon)).plusDays(ld32(t + tm.tm_mday) - 1)
                    .plusHours(ld32(t + tm.tm_hour)).plusMinutes(ld32(t + tm.tm_min)).plusSeconds(ld32(t + tm.tm_sec))
                    .atZone(ZoneId.systemDefault()).toEpochSecond();
        } catch (DateTimeException e) {
            return -1;
        }
    }

    // ---- devices (serial port, midi)

    /** a character device */
    interface Device {
        int available() throws IOException;
        int read(byte[] b, int off, int len) throws IOException;
        int write(byte[] b, int off, int len) throws IOException;
        void close() throws IOException;
        default boolean isTty() { return false; }
        default void set(int termios) throws IOException {}
    }

    /** serial port, set up by the command <code>stty</code> */
    private static final class Tty implements Device {
        final String name;
        final RandomAccessFile out;
        final InputStream in;

        Tty(String name) throws IOException {
            this.name = name;
            out = new RandomAccessFile(name, "rw");
            in = new java.io.FileInputStream(name);
        }

        @Override public int available() throws IOException { return in.available(); }
        @Override public int read(byte[] b, int off, int len) throws IOException { return in.read(b, off, Math.min(len, in.available())); }
        @Override public int write(byte[] b, int off, int len) throws IOException { out.write(b, off, len); return len; }
        @Override public void close() throws IOException { in.close(); out.close(); }
        @Override public boolean isTty() { return true; }

        @Override public void set(int t) throws IOException {
            int cf = ld32(t + termios.c_cflag);
            if (ld32(t + termios.c_ospeed) == 0) return;
            List<String> cmd = List.of("stty", System.getProperty("os.name").startsWith("Linux") ? "-F" : "-f", name, "raw", "-echo", "clocal",
                    String.valueOf(ld32(t + termios.c_ospeed)), "cs" + (5 + (cf >> 8 & 3)), (cf & 0x400) != 0 ? "cstopb" : "-cstopb",
                    (cf & 0x1000) != 0 ? "parenb" : "-parenb", (cf & 0x2000) != 0 ? "parodd" : "-parodd", (cf & 0x30000) != 0 ? "crtscts" : "-crtscts");
            try {
                if (new ProcessBuilder(cmd).inheritIO().start().waitFor() != 0) throw new IOException("stty: " + cmd);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static final Map<Integer, Device> devices = new HashMap<>();
    private static int nextFd = 3;

    /**
     * @param name "/dev/..." or a name of a midi device of javax.sound.midi
     */
    private static final int O_CREAT = 0x200, O_TRUNC = 0x400, O_EXCL = 0x800;

    /** a file descriptor of a regular file or a directory */
    private static final class FdFile implements Device {
        /** null: a directory */
        final FileChannel ch;
        Path path;
        /** the last known status, the file may be deleted while it is opened */
        final byte[] last = new byte[stat.SIZEOF];

        FdFile(Path path, int flags) throws IOException {
            this.path = path;
            if (Files.isDirectory(path)) {
                if ((flags & 3) != 0) throw new FileSystemException(path.toString(), null, "Is a directory");
                ch = null;
            } else {
                Set<OpenOption> o = new HashSet<>();
                if ((flags & 3) != 1) o.add(StandardOpenOption.READ);
                if ((flags & 3) != 0) o.add(StandardOpenOption.WRITE);
                if ((flags & (O_CREAT | O_EXCL)) == (O_CREAT | O_EXCL)) Files.createFile(path);
                else if ((flags & O_CREAT) != 0 && !Files.exists(path)) Files.createFile(path);
                ch = FileChannel.open(path, o);
                if ((flags & O_TRUNC) != 0 && (flags & 3) != 0) ch.truncate(0);
            }
        }

        @Override public int available() throws IOException { return (int) Math.min(ch.size() - ch.position(), Integer.MAX_VALUE); }
        @Override public int read(byte[] b, int off, int len) throws IOException { return Math.max(0, ch.read(ByteBuffer.wrap(b, off, len))); }
        @Override public int write(byte[] b, int off, int len) throws IOException { return ch.write(ByteBuffer.wrap(b, off, len)); }
        @Override public void close() throws IOException { if (ch != null) ch.close(); }

        void truncate(long length) throws IOException {
            long pos = ch.position();
            if (length > ch.size()) ch.write(ByteBuffer.allocate(1), length - 1);
            else ch.truncate(length);
            ch.position(pos);
        }

        int stat(int sb) {
            long ino = ByteBuffer.wrap(last).order(java.nio.ByteOrder.LITTLE_ENDIAN).getLong(stat.st_ino);
            if (Libc.stat(path, sb) == 0 && (ino == 0 || ino == ld64(sb + stat.st_ino))) {
                System.arraycopy(mem, sb, last, 0, last.length);
                return 0;
            }
            System.arraycopy(last, 0, mem, sb, last.length);
            try {
                if (ch != null) st64(sb + stat.st_size, ch.size());
            } catch (IOException e) {
                return error(e);
            }
            return 0;
        }
    }

    public static long lseek(int fd, long off, int whence) {
        try {
            if (!(devices.get(fd) instanceof FdFile f) || f.ch == null) { errno = 29; return -1; }
            long p = off + (whence == 1 ? f.ch.position() : whence == 2 ? f.ch.size() : 0);
            if (p < 0) { errno = 22; return -1; }
            f.ch.position(p);
            return p;
        } catch (IOException e) {
            return error(e);
        }
    }

    public static int open(int name, int flags, int va) {
        String n = str(name);
        try {
            if (n.indexOf('/') >= 0 && !n.startsWith("/dev/")) {
                devices.put(nextFd, new FdFile(Path.of(n), flags));
                return nextFd++;
            }
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
        try {
            Device d;
            if (n.startsWith("/dev/tty") || n.startsWith("/dev/cu")) d = new Tty(n);
            else d = Midi.open(n, (flags & 3) == 0);
            if (d == null) return -1;
            devices.put(nextFd, d);
            return nextFd++;
        } catch (Exception e) {
            logger.log(Level.WARNING, n + ": " + e);
            return -1;
        }
    }

    public static int close(int fd) {
        Device d = devices.remove(fd);
        if (d == null) return -1;
        try {
            d.close();
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int read(int fd, int p, int n) {
        Device d = devices.get(fd);
        try {
            return d == null ? -1 : d.read(mem, p, n);
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int write(int fd, int p, int n) {
        Device d = devices.get(fd);
        try {
            return d == null ? -1 : d.write(mem, p, n);
        } catch (IOException | RuntimeException e) {
            return error(e);
        }
    }

    public static int isatty(int fd) { return devices.get(fd) instanceof Device d && d.isTty() ? 1 : 0; }

    public static int ioctl(int fd, int req, int ap) {
        Device d = devices.get(fd);
        if (d == null) return -1;
        try {
            switch (req) {
            case 0x4004667f -> st32(ld32(ap), d.available()); // FIONREAD
            case 0x4004746a -> st32(ld32(ap), 0x100 | 0x20 | 0x40); // TIOCMGET: DSR, CTS, CAR. no way to know the real state
            default -> { return -1; }
            }
            return 0;
        } catch (IOException e) {
            return -1;
        }
    }

    public static int tcgetattr(int fd, int t) { fill(t, 0, termios.SIZEOF); return 0; }

    public static int tcsetattr(int fd, int act, int t) {
        Device d = devices.get(fd);
        try {
            if (d == null) return -1;
            d.set(t);
            return 0;
        } catch (IOException e) {
            logger.log(Level.WARNING, e.toString());
            return -1;
        }
    }

    public static int cfsetispeed(int t, int s) { st32(t + termios.c_ispeed, s); return 0; }
    public static int cfsetospeed(int t, int s) { st32(t + termios.c_ospeed, s); return 0; }
    public static void cfmakeraw(int t) { st32(t + termios.c_cflag, ld32(t + termios.c_cflag) & ~0x1300 | 0x300); }
}
