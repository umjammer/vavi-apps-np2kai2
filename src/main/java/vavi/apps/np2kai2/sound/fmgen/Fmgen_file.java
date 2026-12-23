// ported from np2kai: sound/fmgen/fmgen_file.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.FileIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_file.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_file {

    private Fmgen_file() {}

    public static final int vt_FileIO = alloc(4, 4);

    public static final int fp_FileIO_dFileIO = fn((Fn.V_I) Fmgen_file::FileIO_dFileIO);

    static final int s_0 = cstr("rb");
    static final int s_1 = cstr("rwb+");
    static final int s_2 = cstr("rwb");

    /** initial values of the static data */
    public static void init_() {
        init32(vt_FileIO, fp_FileIO_dFileIO);
    }

    /**
     * 構築/消滅
     */
    public static void FileIO_FileIO_2(int this_) {
        st32(this_, vt_FileIO);
        st32(this_ + FileIO.pfile, 0);
        st32(this_ + FileIO.flags, 0);
    }

    public static int FileIO_FileIO_2_new(int this_) {
        FileIO_FileIO_2(this_);
        return this_;
    }

    public static void FileIO_FileIO(int this_, int filename, int flg) {
        st32(this_, vt_FileIO);
        st32(this_ + FileIO.pfile, 0);
        st32(this_ + FileIO.flags, 0);
        FileIO_Open(this_, filename, flg);
    }

    public static int FileIO_FileIO_new(int this_, int filename, int flg) {
        FileIO_FileIO(this_, filename, flg);
        return this_;
    }

    public static void FileIO_dFileIO(int this_) {
        FileIO_Close(this_);
    }

    /**
     * ファイルを開く
     */
    public static int FileIO_Open(int this_, int filename, int flg) {
        final int fp = enter(16);
        final int mode = fp + 0;
        fill(mode, 0, 5);
        stz(mode, "rwb");
        FileIO_Close(this_);
        Libc.strncpy(this_ + FileIO.path, filename, 4096);
        if ((flg & Fmgen_file_h.readonly) != 0) {
            Libc.strcpy(mode, s_0);
        } else {
            if ((flg & Fmgen_file_h.create) != 0) {
                Libc.strcpy(mode, s_1);
            } else {
                Libc.strcpy(mode, s_2);
            }
        }
        st32(this_ + FileIO.pfile, Libc.fopen(filename, mode));
        st32(this_ + FileIO.flags, flg & Fmgen_file_h.readonly | (ld32(this_ + FileIO.pfile) == 0 ? 0 : Fmgen_file_h.open));
        if (ld32(this_ + FileIO.pfile) == 0) {
            st32(this_ + FileIO.error, Fmgen_file_h.file_not_found);
        }
        Fmgen_file_h.FileIO_SetLogicalOrigin(this_, 0);
        return leave(fp + 16, ld32(this_ + FileIO.pfile) != 0 ? 1 : 0);
    }

    /**
     * ファイルがない場合は作成
     */
    public static int FileIO_CreateNew(int this_, int filename) {
        int flg = Fmgen_file_h.create;
        return FileIO_Open(this_, filename, flg);
    }

    /**
     * ファイルを作り直す
     */
    public static int FileIO_Reopen(int this_, int flg) {
        if ((ld32(this_ + FileIO.flags) & Fmgen_file_h.open) == 0) {
            return 0;
        }
        if ((ld32(this_ + FileIO.flags) & Fmgen_file_h.readonly) != 0 && (flg & Fmgen_file_h.create) != 0) {
            return 0;
        }
        if ((ld32(this_ + FileIO.flags) & Fmgen_file_h.readonly) != 0) {
            flg |= Fmgen_file_h.readonly;
        }
        return FileIO_Open(this_, this_ + FileIO.path, flg);
    }

    /**
     * ファイルを閉じる
     */
    public static void FileIO_Close(int this_) {
        if ((Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.open) != 0) {
            if (ld32(this_ + FileIO.pfile) != 0) {
                Libc.fclose(ld32(this_ + FileIO.pfile));
                st32(this_ + FileIO.pfile, 0);
            }
            st32(this_ + FileIO.flags, 0);
        }
    }

    /**
     * ファイル殻の読み出し
     */
    public static int FileIO_Read(int this_, int dest, int size) {
        if ((Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.open) == 0) {
            return -1;
        }
        int readsize = 0;
        readsize = Libc.fread(dest, 1, size, ld32(this_ + FileIO.pfile));
        if (readsize == 0) {
            return -1;
        }
        return size;
    }

    /**
     * ファイルへの書き出し
     */
    public static int FileIO_Write(int this_, int dest, int size) {
        if ((Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.open) == 0 || (Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.readonly) != 0) {
            return -1;
        }
        int writtensize = 0;
        writtensize = Libc.fwrite(dest, 1, size, ld32(this_ + FileIO.pfile));
        if (writtensize == 0) {
            return -1;
        }
        return writtensize;
    }

    /**
     * ファイルをシーク
     */
    public static int FileIO_Seek(int this_, int pos, int method) {
        if ((Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.open) == 0) {
            return 0;
        }
        int origin = 0;
        switch (method) {
        case Fmgen_file_h.begin:
            origin = 0;
            break;
        case Fmgen_file_h.current:
            origin = 1;
            break;
        case Fmgen_file_h.end:
            origin = 2;
            break;
        default:
            return 0;
        }
        return Libc.fseek(ld32(this_ + FileIO.pfile), pos, origin) != 0 ? 1 : 0;
    }

    /**
     * ファイルの位置を得る
     */
    public static int FileIO_Tellp(int this_) {
        if ((Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.open) == 0) {
            return 0;
        }
        return Libc.ftell(ld32(this_ + FileIO.pfile));
    }

    /**
     * 現在の位置をファイルの終端とする
     */
    public static int FileIO_SetEndOfFile(int this_) {
        if ((Fmgen_file_h.FileIO_GetFlags(this_) & Fmgen_file_h.open) == 0) {
            return 0;
        }
        return FileIO_Seek(this_, 0, Fmgen_file_h.end);
    }
}
