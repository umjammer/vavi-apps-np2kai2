// ported from np2kai: common/textfile.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct._TEXTFILE;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * textfile.c
 */
@SuppressWarnings("unused")
public final class Textfile {

    private Textfile() {}

    public static final int TFMODE_READ = 1;
    public static final int TFMODE_WRITE = 2;

    public static final int fp_readlineA = fn((Fn.I_III) Textfile::readlineA);
    public static final int fp_readlineW = fn((Fn.I_III) Textfile::readlineW);

    /**
     * ---- ReadA
     */
    public static int readbufferA(int tf) {
        int rsize = 0;
        if (ld32(tf + _TEXTFILE.bufrem) == 0) {
            rsize = Dosio.file_read(ld32(tf + _TEXTFILE.fh), ld32(tf + _TEXTFILE.buf), ld32(tf + _TEXTFILE.bufsize));
            rsize = Integer.divideUnsigned(rsize, 1);
            st64(tf + _TEXTFILE.fpos, ld64(tf + _TEXTFILE.fpos) + (rsize * 1 & 0xffffffffL));
            st32(tf + _TEXTFILE.bufpos, 0);
            st32(tf + _TEXTFILE.bufrem, rsize);
        }
        return ld32(tf + _TEXTFILE.bufrem);
    }

    public static int readlineA(int tf, int buffer, int size) {
        int dst = 0;
        int crlf = 0;
        int ret = 0;
        int c = 0;
        int src = 0;
        int pos = 0;
        if (size == 0) {
            dst = 0;
            size = 0;
        } else {
            dst = buffer;
            size--;
        }
        crlf = 1 == 0 ? 1 : 0;
        ret = Common_h.FAILURE;
        c = 0;
        do {
            if (readbufferA(tf) == 0) {
                break;
            }
            ret = Common_h.SUCCESS;
            src = ld32(tf + _TEXTFILE.buf);
            src += ld32(tf + _TEXTFILE.bufpos);
            pos = 0;
            while (Integer.compareUnsigned(pos, ld32(tf + _TEXTFILE.bufrem)) < 0) {
                c = lds8(src + pos);
                pos++;
                if (c == 0x0d || c == 0x0a) {
                    crlf = 1 == 1 ? 1 : 0;
                    break;
                }
                if (size != 0) {
                    size--;
                    st8(dst++, c);
                }
            }
            st32(tf + _TEXTFILE.bufpos, ld32(tf + _TEXTFILE.bufpos) + pos);
            st32(tf + _TEXTFILE.bufrem, ld32(tf + _TEXTFILE.bufrem) - pos);
        } while (crlf == 0);
        if (crlf != 0 && c == 0x0d) {
            if (readbufferA(tf) != 0) {
                src = ld32(tf + _TEXTFILE.buf);
                src += ld32(tf + _TEXTFILE.bufpos);
                if (lds8(src) == 0x0a) {
                    st32(tf + _TEXTFILE.bufpos, ld32(tf + _TEXTFILE.bufpos) + 1);
                    st32(tf + _TEXTFILE.bufrem, ld32(tf + _TEXTFILE.bufrem) - 1);
                }
            }
        }
        if (dst != 0) {
            st8(dst, 0);
        }
        return ret;
    }

    /**
     * ---- ReadW
     */
    public static int readbufferW(int tf) {
        int rsize = 0;
        int buf = 0;
        if (ld32(tf + _TEXTFILE.bufrem) == 0) {
            buf = ld32(tf + _TEXTFILE.buf);
            rsize = Dosio.file_read(ld32(tf + _TEXTFILE.fh), buf, ld32(tf + _TEXTFILE.bufsize));
            rsize = Integer.divideUnsigned(rsize, 2);
            st64(tf + _TEXTFILE.fpos, ld64(tf + _TEXTFILE.fpos) + (rsize * 2 & 0xffffffffL));
            st32(tf + _TEXTFILE.bufpos, 0);
            st32(tf + _TEXTFILE.bufrem, rsize);
        }
        return ld32(tf + _TEXTFILE.bufrem);
    }

    public static int readlineW(int tf, int buffer, int size) {
        int dst = 0;
        int crlf = 0;
        int ret = 0;
        int c = 0;
        int src = 0;
        int pos = 0;
        if (size == 0) {
            dst = 0;
            size = 0;
        } else {
            dst = buffer;
            size--;
        }
        crlf = 1 == 0 ? 1 : 0;
        ret = Common_h.FAILURE;
        c = 0;
        do {
            if (readbufferW(tf) == 0) {
                break;
            }
            ret = Common_h.SUCCESS;
            src = ld32(tf + _TEXTFILE.buf);
            src += ld32(tf + _TEXTFILE.bufpos) * 2;
            pos = 0;
            while (Integer.compareUnsigned(pos, ld32(tf + _TEXTFILE.bufrem)) < 0) {
                c = ldu16(src + pos * 2);
                pos++;
                if (c == 0x0d || c == 0x0a) {
                    crlf = 1 == 1 ? 1 : 0;
                    break;
                }
                if (size != 0) {
                    size--;
                    st16((dst += 2) - 2, c);
                }
            }
            st32(tf + _TEXTFILE.bufpos, ld32(tf + _TEXTFILE.bufpos) + pos);
            st32(tf + _TEXTFILE.bufrem, ld32(tf + _TEXTFILE.bufrem) - pos);
        } while (crlf == 0);
        if (crlf != 0 && c == 0x0d) {
            if (readbufferW(tf) != 0) {
                src = ld32(tf + _TEXTFILE.buf);
                src += ld32(tf + _TEXTFILE.bufpos) * 2;
                if (ldu16(src) == 0x0a) {
                    st32(tf + _TEXTFILE.bufpos, ld32(tf + _TEXTFILE.bufpos) + 1);
                    st32(tf + _TEXTFILE.bufrem, ld32(tf + _TEXTFILE.bufrem) - 1);
                }
            }
        }
        if (dst != 0) {
            st16(dst, 0);
        }
        return ret;
    }

    /**
     * ---- write
     */
    public static int flushwritebuffer(int tf) {
        int size = 0;
        int wsize = 0;
        if (ld32(tf + _TEXTFILE.bufpos) != 0) {
            size = ld32(tf + _TEXTFILE.bufpos) * ldu8(tf + _TEXTFILE.width);
            wsize = Dosio.file_write(ld32(tf + _TEXTFILE.fh), ld32(tf + _TEXTFILE.buf), size);
            st64(tf + _TEXTFILE.fpos, ld64(tf + _TEXTFILE.fpos) + (wsize & 0xffffffffL));
            if (wsize != size) {
                return Common_h.FAILURE;
            }
        }
        return Common_h.SUCCESS;
    }

    public static int writebufferA(int tf, int buffer, int size) {
        int ret = 0;
        int p = 0;
        int wsize = 0;
        ret = Common_h.SUCCESS;
        p = buffer;
        while (size != 0) {
            wsize = Integer.compareUnsigned(size, ld32(tf + _TEXTFILE.bufrem)) < 0 ? size : ld32(tf + _TEXTFILE.bufrem);
            if (wsize != 0) {
                Libc.memcpy(ld32(tf + _TEXTFILE.buf) + ld32(tf + _TEXTFILE.bufpos), p, wsize);
                p += wsize;
                size -= wsize;
                st32(tf + _TEXTFILE.bufpos, ld32(tf + _TEXTFILE.bufpos) + wsize);
                st32(tf + _TEXTFILE.bufrem, ld32(tf + _TEXTFILE.bufrem) - wsize);
            }
            if (ld32(tf + _TEXTFILE.bufrem) == 0) {
                ret = flushwritebuffer(tf);
                st32(tf + _TEXTFILE.bufpos, 0);
                st32(tf + _TEXTFILE.bufrem, Integer.divideUnsigned(ld32(tf + _TEXTFILE.bufsize), 1));
            }
        }
        return ret;
    }

    public static int writebufferW(int tf, int buffer, int size) {
        int ret = 0;
        int p = 0;
        int q = 0;
        int wsize = 0;
        ret = Common_h.SUCCESS;
        p = buffer;
        while (size != 0) {
            wsize = Integer.compareUnsigned(size, ld32(tf + _TEXTFILE.bufrem)) < 0 ? size : ld32(tf + _TEXTFILE.bufrem);
            if (wsize != 0) {
                q = ld32(tf + _TEXTFILE.buf) + ld32(tf + _TEXTFILE.bufpos) * 2;
                Libc.memcpy(q, p, wsize * 2);
                // defined(SUPPORT_TEXTCNV)
                p += wsize * 2;
                size -= wsize;
                st32(tf + _TEXTFILE.bufpos, ld32(tf + _TEXTFILE.bufpos) + wsize);
                st32(tf + _TEXTFILE.bufrem, ld32(tf + _TEXTFILE.bufrem) - wsize);
            }
            if (ld32(tf + _TEXTFILE.bufrem) == 0) {
                ret = flushwritebuffer(tf);
                st32(tf + _TEXTFILE.bufpos, 0);
                st32(tf + _TEXTFILE.bufrem, Integer.divideUnsigned(ld32(tf + _TEXTFILE.bufsize), 2));
            }
        }
        return ret;
    }

    public static int registfile(int fh, int buffersize, int hdr, int hdrsize) {
        int cnvbufsize = 0;
        int fpos = 0;
        int width = 0;
        int readfn = 0;
        int ret = 0;
        buffersize = buffersize & ~3;
        if (Integer.compareUnsigned(buffersize, 256) < 0) {
            buffersize = 256;
        }
        cnvbufsize = 0;
        // defined(SUPPORT_TEXTCNV)
        fpos = 0;
        width = 1;
        if (Integer.compareUnsigned(hdrsize, 3) >= 0 && ldu8(hdr) == 0xef && ldu8(hdr + 1) == 0xbb && ldu8(hdr + 2) == 0xbf) {
            // UTF-8
            fpos = 3;
        } else if (Integer.compareUnsigned(hdrsize, 2) >= 0 && ldu8(hdr) == 0xff && ldu8(hdr + 1) == 0xfe) {
            // UCSLE
            fpos = 2;
            width = 2;
        } else if (Integer.compareUnsigned(hdrsize, 2) >= 0 && ldu8(hdr) == 0xfe && ldu8(hdr + 1) == 0xff) {
            // UCS2BE
            fpos = 2;
            width = 2;
            return 0;
        }
        if (width != 1) {
            return 0;
        }
        buffersize = buffersize * 1;
        readfn = width == 2 ? fp_readlineW : fp_readlineA;
        // defined(SUPPORT_TEXTCNV)
        ret = Libc.malloc(_TEXTFILE.SIZEOF + buffersize + cnvbufsize);
        if (ret == 0) {
            return 0;
        }
        Libc.memset(ret, 0, _TEXTFILE.SIZEOF);
        // ret->mode = 0;
        st8(ret + _TEXTFILE.width, width);
        st32(ret + _TEXTFILE.fh, fh);
        st64(ret + _TEXTFILE.fpos, (long) fpos);
        st32(ret + _TEXTFILE.buf, ret + 1 * _TEXTFILE.SIZEOF);
        st32(ret + _TEXTFILE.bufsize, buffersize);
        st32(ret + _TEXTFILE.readfn, readfn);
        // defined(SUPPORT_TEXTCNV)
        return ret;
    }

    public static int flushfile(int tf) {
        int ret = 0;
        long fpos = 0;
        int size = 0;
        int wsize = 0;
        ret = Common_h.SUCCESS;
        if ((ldu8(tf + _TEXTFILE.mode) & TFMODE_READ) != 0) {
            fpos = ld64(tf + _TEXTFILE.fpos) - (ld32(tf + _TEXTFILE.bufrem) * ldu8(tf + _TEXTFILE.width) & 0xffffffffL);
            st64(tf + _TEXTFILE.fpos, Dosio.file_seek(ld32(tf + _TEXTFILE.fh), fpos, 0));
            if (ld64(tf + _TEXTFILE.fpos) != fpos) {
                ret = Common_h.FAILURE;
            }
        } else if ((ldu8(tf + _TEXTFILE.mode) & TFMODE_WRITE) != 0) {
            if (ld32(tf + _TEXTFILE.bufpos) != 0) {
                size = ld32(tf + _TEXTFILE.bufpos) * ldu8(tf + _TEXTFILE.width);
                wsize = Dosio.file_write(ld32(tf + _TEXTFILE.fh), ld32(tf + _TEXTFILE.buf), size);
                if (wsize != size) {
                    ret = Common_h.FAILURE;
                }
                st64(tf + _TEXTFILE.fpos, ld64(tf + _TEXTFILE.fpos) + (wsize & 0xffffffffL));
            }
        } else {
            fpos = Dosio.file_seek(ld32(tf + _TEXTFILE.fh), ld64(tf + _TEXTFILE.fpos), 0);
            if (ld64(tf + _TEXTFILE.fpos) != fpos) {
                ret = Common_h.FAILURE;
            }
            st64(tf + _TEXTFILE.fpos, fpos);
        }
        st8(tf + _TEXTFILE.mode, 0);
        st32(tf + _TEXTFILE.bufpos, 0);
        st32(tf + _TEXTFILE.bufrem, 0);
        return ret;
    }

    public static int textfile_open(int filename, int buffersize) {
        final int fp = enter(16);
        int fh = 0;
        final int hdr = fp + 0;
        int hdrsize = 0;
        int ret = 0;
        L1: {
            fh = Dosio.file_open_rb(filename);
            if (fh == 0) {
                break L1;
            }
            hdrsize = Dosio.file_read(fh, hdr, 4);
            ret = registfile(fh, buffersize, hdr, hdrsize);
            if (ret != 0) {
                leave(fp + 16);
                return ret;
            }
            Dosio.file_close(fh);
        }
        leave(fp + 16);
        return 0;
    }

    public static int textfile_create(int filename, int buffersize) {
        int fh = 0;
        int hdr = 0;
        int hdrsize = 0;
        int ret = 0;
        L2: {
            L1: {
                fh = Dosio.file_create(filename);
                if (fh == 0) {
                    break L2;
                }
                hdr = Strres.str_utf8;
                hdrsize = 3;
                if (hdrsize != 0 && Dosio.file_write(fh, hdr, hdrsize) != hdrsize) {
                    break L1;
                }
                ret = registfile(fh, buffersize, hdr, hdrsize);
                if (ret != 0) {
                    return ret;
                }
            }
            Dosio.file_close(fh);
        }
        return 0;
    }

    public static int textfile_read(int tfh, int buffer, int size) {
        int tf = 0;
        tf = tfh;
        if (tf == 0) {
            return Common_h.FAILURE;
        }
        // defined(SUPPORT_TEXTCNV)
        if ((ldu8(tf + _TEXTFILE.mode) & TFMODE_READ) == 0) {
            flushfile(tf);
            st8(tf + _TEXTFILE.mode, TFMODE_READ);
        }
        return Fn.I_III(ld32(tf + _TEXTFILE.readfn)).call(tf, buffer, size);
    }

    public static int textfile_write(int tfh, int buffer) {
        int tf = 0;
        int buf = 0;
        int leng = 0;
        tf = tfh;
        if (tf == 0) {
            return Common_h.FAILURE;
        }
        // defined(SUPPORT_TEXTCNV)
        if ((ldu8(tf + _TEXTFILE.mode) & TFMODE_WRITE) == 0) {
            flushfile(tf);
            st8(tf + _TEXTFILE.mode, TFMODE_WRITE);
        }
        leng = Libc.strlen(buffer);
        // defined(SUPPORT_TEXTCNV)
        buf = buffer;
        // defined(SUPPORT_TEXTCNV)
        if (ldu8(tf + _TEXTFILE.width) == 1) {
            return writebufferA(tf, buf, leng);
        } else if (ldu8(tf + _TEXTFILE.width) == 2) {
            return writebufferW(tf, buf, leng);
        } else {
            return Common_h.FAILURE;
        }
    }

    public static void textfile_close(int tfh) {
        int tf = 0;
        tf = tfh;
        if (tf != 0) {
            if ((ldu8(tf + _TEXTFILE.mode) & TFMODE_WRITE) != 0) {
                flushfile(tf);
            }
            Dosio.file_close(ld32(tf + _TEXTFILE.fh));
            Libc.free(tf);
        }
    }
}
