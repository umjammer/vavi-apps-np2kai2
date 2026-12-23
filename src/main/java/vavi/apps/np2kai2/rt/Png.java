package vavi.apps.np2kai2.rt;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * the subset of libpng for writing an 8 bit rgb image.
 */
public final class Png {

    private Png() {}

    private static class Writer {
        int io, write, flush;
        int width, height, depth, color;
        final ByteArrayOutputStream raw = new ByteArrayOutputStream();
    }

    private static final Map<Integer, Writer> writers = new HashMap<>();

    public static int png_create_write_struct(int ver, int error_ptr, int error_fn, int warn_fn) {
        int p = Libc.malloc(16);
        writers.put(p, new Writer());
        return p;
    }

    public static int png_create_info_struct(int png) {
        return Libc.calloc(1, 16);
    }

    public static void png_destroy_write_struct(int png_p, int info_p) {
        if (png_p != 0) {
            writers.remove(ld32(png_p));
            Libc.free(ld32(png_p));
            st32(png_p, 0);
        }
        if (info_p != 0) {
            Libc.free(ld32(info_p));
            st32(info_p, 0);
        }
    }

    public static void png_set_write_fn(int png, int io, int write, int flush) {
        Writer w = writers.get(png);
        w.io = io;
        w.write = write;
        w.flush = flush;
    }

    public static int png_get_io_ptr(int png) {
        return writers.get(png).io;
    }

    public static void png_set_IHDR(int png, int info, int width, int height, int depth, int color, int interlace, int compression, int filter) {
        Writer w = writers.get(png);
        w.width = width;
        w.height = height;
        w.depth = depth;
        w.color = color;
    }

    private static void write(int png, Writer w, byte[] b) {
        int p = Libc.malloc(b.length);
        System.arraycopy(b, 0, mem, p, b.length);
        Fn.V_III(w.write).call(png, p, b.length);
        Libc.free(p);
    }

    private static void be32(ByteArrayOutputStream o, int v) {
        for (int i = 24; i >= 0; i -= 8) o.write(v >> i);
    }

    private static void chunk(int png, Writer w, String type, byte[] data) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        be32(o, data.length);
        byte[] t = type.getBytes(StandardCharsets.US_ASCII);
        o.writeBytes(t);
        o.writeBytes(data);
        CRC32 crc = new CRC32();
        crc.update(t);
        crc.update(data);
        be32(o, (int) crc.getValue());
        write(png, w, o.toByteArray());
    }

    public static void png_write_info(int png, int info) {
        Writer w = writers.get(png);
        write(png, w, new byte[] {(byte) 0x89, 'P', 'N', 'G', '\r', '\n', 0x1a, '\n'});
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        be32(o, w.width);
        be32(o, w.height);
        o.write(w.depth);
        o.write(w.color);
        o.write(0);
        o.write(0);
        o.write(0);
        chunk(png, w, "IHDR", o.toByteArray());
    }

    public static void png_write_row(int png, int row) {
        Writer w = writers.get(png);
        int channels = switch (w.color) { case 2 -> 3; case 4 -> 2; case 6 -> 4; default -> 1; };
        w.raw.write(0); // no filter
        w.raw.write(mem, row, (w.width * w.depth * channels + 7) / 8);
    }

    public static void png_write_end(int png, int info) {
        Writer w = writers.get(png);
        Deflater d = new Deflater();
        d.setInput(w.raw.toByteArray());
        d.finish();
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        byte[] buf = new byte[65536];
        while (!d.finished()) o.write(buf, 0, d.deflate(buf));
        d.end();
        chunk(png, w, "IDAT", o.toByteArray());
        chunk(png, w, "IEND", new byte[0]);
        if (w.flush != 0) Fn.V_I(w.flush).call(png);
    }
}
