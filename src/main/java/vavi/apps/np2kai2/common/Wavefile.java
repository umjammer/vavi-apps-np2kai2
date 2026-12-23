// ported from np2kai: common/wavefile.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.TagRiffChunk;
import vavi.apps.np2kai2.struct.TagWaveFile;
import vavi.apps.np2kai2.struct.TagWaveFormat;
import vavi.apps.np2kai2.struct.tagChunk;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * wavefile.c
 */
@SuppressWarnings("unused")
public final class Wavefile {

    private Wavefile() {}

    /**
     * Write the header
     * @param[in] hWave The handle of wave
     * @retval SUCCESS If succeeded
     * @retval FAILURE If failed
     */
    public static int WriteHeader(int hWave) {
        final int fp = enter(48);
        final int riff = fp + 0;
        final int chunk = fp + 12;
        final int format = fp + 20;
        int nFileSize = 0;
        int nBlockAlign = 0;
        int nAvgBytesPerSec = 0;
        nFileSize = ld32(hWave + TagWaveFile.nDataSize);
        nFileSize += 4 + tagChunk.SIZEOF + TagWaveFormat.SIZEOF + tagChunk.SIZEOF;
        st32(riff + TagRiffChunk.riff, 'R' | 'I' << 8 | 'F' << 16 | 'F' << 24);
        st8(riff + TagRiffChunk.fileSize, nFileSize & 0xff);
        st8(riff + TagRiffChunk.fileSize + 1, nFileSize >>> 8 & 0xff);
        st8(riff + TagRiffChunk.fileSize + 2, nFileSize >>> 16 & 0xff);
        st8(riff + TagRiffChunk.fileSize + 3, nFileSize >>> 24);
        st32(riff + TagRiffChunk.fileType, 'W' | 'A' << 8 | 'V' << 16 | 'E' << 24);
        if (Dosio.file_write(ld32(hWave + TagWaveFile.fh), riff, TagRiffChunk.SIZEOF) != TagRiffChunk.SIZEOF) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        st32(chunk + tagChunk.id, 'f' | 'm' << 8 | 't' << 16 | ' ' << 24);
        st8(chunk + tagChunk.size, TagWaveFormat.SIZEOF);
        st8(chunk + tagChunk.size + 1, TagWaveFormat.SIZEOF >> 8);
        st8(chunk + tagChunk.size + 2, TagWaveFormat.SIZEOF >> 16);
        st8(chunk + tagChunk.size + 3, TagWaveFormat.SIZEOF >> 24);
        if (Dosio.file_write(ld32(hWave + TagWaveFile.fh), chunk, tagChunk.SIZEOF) != tagChunk.SIZEOF) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        nBlockAlign = ld32(hWave + TagWaveFile.nChannels) * Integer.divideUnsigned(ld32(hWave + TagWaveFile.nBits), 8);
        nAvgBytesPerSec = nBlockAlign * ld32(hWave + TagWaveFile.nRate);
        st8(format + TagWaveFormat.formatTag, 1);
        st8(format + TagWaveFormat.formatTag + 1, 1 >> 8);
        st8(format + TagWaveFormat.channels, ld32(hWave + TagWaveFile.nChannels) & 0xff);
        st8(format + TagWaveFormat.channels + 1, ld32(hWave + TagWaveFile.nChannels) >>> 8 & 0xff);
        st8(format + TagWaveFormat.samplePerSec, ld32(hWave + TagWaveFile.nRate) & 0xff);
        st8(format + TagWaveFormat.samplePerSec + 1, ld32(hWave + TagWaveFile.nRate) >>> 8 & 0xff);
        st8(format + TagWaveFormat.samplePerSec + 2, ld32(hWave + TagWaveFile.nRate) >>> 16 & 0xff);
        st8(format + TagWaveFormat.samplePerSec + 3, ld32(hWave + TagWaveFile.nRate) >>> 24);
        st8(format + TagWaveFormat.avgBytesPerSec, nAvgBytesPerSec & 0xff);
        st8(format + TagWaveFormat.avgBytesPerSec + 1, nAvgBytesPerSec >>> 8 & 0xff);
        st8(format + TagWaveFormat.avgBytesPerSec + 2, nAvgBytesPerSec >>> 16 & 0xff);
        st8(format + TagWaveFormat.avgBytesPerSec + 3, nAvgBytesPerSec >>> 24);
        st8(format + TagWaveFormat.blockAlign, nBlockAlign & 0xff);
        st8(format + TagWaveFormat.blockAlign + 1, nBlockAlign >>> 8 & 0xff);
        st8(format + TagWaveFormat.bitsPerSample, ld32(hWave + TagWaveFile.nBits) & 0xff);
        st8(format + TagWaveFormat.bitsPerSample + 1, ld32(hWave + TagWaveFile.nBits) >>> 8 & 0xff);
        if (Dosio.file_write(ld32(hWave + TagWaveFile.fh), format, TagWaveFormat.SIZEOF) != TagWaveFormat.SIZEOF) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        st32(chunk + tagChunk.id, 'd' | 'a' << 8 | 't' << 16 | 'a' << 24);
        st8(chunk + tagChunk.size, ld32(hWave + TagWaveFile.nDataSize) & 0xff);
        st8(chunk + tagChunk.size + 1, ld32(hWave + TagWaveFile.nDataSize) >>> 8 & 0xff);
        st8(chunk + tagChunk.size + 2, ld32(hWave + TagWaveFile.nDataSize) >>> 16 & 0xff);
        st8(chunk + tagChunk.size + 3, ld32(hWave + TagWaveFile.nDataSize) >>> 24);
        if (Dosio.file_write(ld32(hWave + TagWaveFile.fh), chunk, tagChunk.SIZEOF) != tagChunk.SIZEOF) {
            leave(fp + 48);
            return Common_h.FAILURE;
        }
        leave(fp + 48);
        return Common_h.SUCCESS;
    }

    /**
     * Flash
     * @param[in] hWave The handle of wave
     */
    public static void FlashBuffer(int hWave) {
        int nSize = 0;
        nSize = ld32(hWave + TagWaveFile.lpCurrent) - (hWave + TagWaveFile.buffer);
        if (nSize != 0) {
            st32(hWave + TagWaveFile.nDataSize, ld32(hWave + TagWaveFile.nDataSize) + Dosio.file_write(ld32(hWave + TagWaveFile.fh), hWave + TagWaveFile.buffer, nSize));
        }
        st32(hWave + TagWaveFile.lpCurrent, hWave + TagWaveFile.buffer);
        st32(hWave + TagWaveFile.nRemain, 4096);
    }

    /**
     * Creates
     * @param[in] lpFilename The filename
     * @param[in] nRate The sampling rate
     * @param[in] nBits The bits of the sample
     * @param[in] nChannels The number of the channels
     * @return The handle of wave
     */
    public static int wavefile_create(int lpFilename, int nRate, int nBits, int nChannels) {
        int fh = 0;
        int hWave = 0;
        do {
            if (lpFilename == 0) {
                break;
            }
            if (nRate == 0) {
                break;
            }
            if (nBits != 8 && nBits != 16) {
                break;
            }
            if (nChannels != 1 && nChannels != 2) {
                break;
            }
            fh = Dosio.file_create(lpFilename);
            if (fh == 0) {
                break;
            }
            hWave = Libc.malloc(TagWaveFile.SIZEOF);
            if (hWave == 0) {
                break;
            }
            Libc.memset(hWave, 0, TagWaveFile.SIZEOF);
            st32(hWave + TagWaveFile.fh, fh);
            st32(hWave + TagWaveFile.nRate, nRate);
            st32(hWave + TagWaveFile.nBits, nBits);
            st32(hWave + TagWaveFile.nChannels, nChannels);
            if (WriteHeader(hWave) != Common_h.SUCCESS) {
                break;
            }
            st32(hWave + TagWaveFile.lpCurrent, hWave + TagWaveFile.buffer);
            st32(hWave + TagWaveFile.nRemain, 4096);
            return hWave;
        } while (false);
        if (hWave != 0) {
            Libc.free(hWave);
        }
        if (fh != 0) {
            Dosio.file_close(fh);
        }
        return 0;
    }

    /**
     * Write
     * @param[in] hWave The handle of wave
     * @param[in] lpBuffer The buffer
     * @param[in] cbBuffer The size of the buffer
     * @return The written size
     */
    public static int wavefile_write(int hWave, int lpBuffer, int cbBuffer) {
        if (hWave == 0) {
            return 0;
        }
        while (cbBuffer != 0) {
            int nSize = Integer.compareUnsigned(ld32(hWave + TagWaveFile.nRemain), cbBuffer) < 0 ? ld32(hWave + TagWaveFile.nRemain) : cbBuffer;
            Libc.memcpy(ld32(hWave + TagWaveFile.lpCurrent), lpBuffer, nSize);
            lpBuffer = lpBuffer + nSize;
            cbBuffer -= nSize;
            st32(hWave + TagWaveFile.lpCurrent, ld32(hWave + TagWaveFile.lpCurrent) + nSize);
            st32(hWave + TagWaveFile.nRemain, ld32(hWave + TagWaveFile.nRemain) - nSize);
            if (ld32(hWave + TagWaveFile.nRemain) == 0) {
                FlashBuffer(hWave);
            }
        }
        return 0;
    }

    /**
     * Close
     * @param[in] hWave The handle of wave
     */
    public static void wavefile_close(int hWave) {
        if (hWave != 0) {
            FlashBuffer(hWave);
            Dosio.file_seek(ld32(hWave + TagWaveFile.fh), 0L, 0);
            WriteHeader(hWave);
            Dosio.file_close(ld32(hWave + TagWaveFile.fh));
            Libc.free(hWave);
        }
    }
}
