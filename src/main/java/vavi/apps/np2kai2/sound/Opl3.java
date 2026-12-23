// ported from np2kai: sound/opl3.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.OPL3;
import vavi.apps.np2kai2.struct.tagOpl3State;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opl3.c
 */
@SuppressWarnings("unused")
public final class Opl3 {

    private Opl3() {}

    /**
     * Initialize instance
     * @param[in] opl3 The instance
     */
    public static void opl3_construct(int opl3) {
        Libc.memset(opl3, 0, OPL3.SIZEOF);
    }

    /**
     * Deinitialize instance
     * @param[in] opl3 The instance
     */
    public static void opl3_destruct(int opl3) {
    }

    /**
     * Reset
     * @param[in] opl3 The instance
     * @param[in] cCaps
     */
    public static void opl3_reset(int opl3, int cCaps) {
        int i = 0;
        Libc.memset(opl3 + OPL3.s, 0, tagOpl3State.SIZEOF);
        st8(opl3 + OPL3.s + tagOpl3State.cCaps, cCaps);
        for (i = 0; Integer.compareUnsigned(i, 2) < 0; i++) {
            Libc.memset(opl3 + OPL3.s + tagOpl3State.reg + i * 0x100 + 0x20, 0xff, 0x80);
        }
    }

    /**
     * Restore
     * @param[in] opl3 The instance
     */
    public static void restore(int opl3) {
        int i = 0;
        writeExtendedRegister(opl3, 0x05, ldu8(opl3 + OPL3.s + tagOpl3State.reg + 0x105));
        writeExtendedRegister(opl3, 0x04, ldu8(opl3 + OPL3.s + tagOpl3State.reg + 0x104));
        writeExtendedRegister(opl3, 0x08, ldu8(opl3 + OPL3.s + tagOpl3State.reg + 0x108));
        for (i = 0x20; Integer.compareUnsigned(i, 0x100) < 0; i++) {
            if ((i & 0xe0) == 0xa0 || (i & 0xe0) == 0xc0) {
                continue;
            }
            if ((i & 0x1f) >= 0x18 || (i & 0x07) >= 0x06) {
                continue;
            }
            writeRegister(opl3, i, ldu8(opl3 + OPL3.s + tagOpl3State.reg + i));
            writeExtendedRegister(opl3, i, ldu8(opl3 + OPL3.s + tagOpl3State.reg + (i + 0x100)));
        }
        for (i = 0xa0; Integer.compareUnsigned(i, 0xa9) < 0; i++) {
            writeRegister(opl3, i, ldu8(opl3 + OPL3.s + tagOpl3State.reg + i));
            writeRegister(opl3, i + 0x10, ldu8(opl3 + OPL3.s + tagOpl3State.reg + (i + 0x10)) & 0xdf);
            writeRegister(opl3, i + 0x20, ldu8(opl3 + OPL3.s + tagOpl3State.reg + (i + 0x20)));
            writeExtendedRegister(opl3, i, ldu8(opl3 + OPL3.s + tagOpl3State.reg + (i + 0x100)));
            writeExtendedRegister(opl3, i + 0x10, ldu8(opl3 + OPL3.s + tagOpl3State.reg + (i + 0x110)) & 0xdf);
            writeExtendedRegister(opl3, i + 0x20, ldu8(opl3 + OPL3.s + tagOpl3State.reg + (i + 0x120)));
        }
        writeExtendedRegister(opl3, 0xbd, ldu8(opl3 + OPL3.s + tagOpl3State.reg + 0xbd));
    }

    /**
     * Bind
     * @param[in] opl3 The instance
     */
    public static void opl3_bind(int opl3) {
        int nBaseClock = 3579545;
        int cCaps = ldu8(opl3 + OPL3.s + tagOpl3State.cCaps);
        nBaseClock = (cCaps & Opl3_h.OPL3_HAS_OPL3) != 0 ? 3579545 : 3993600;
        Oplgenc.oplgen_reset(opl3 + OPL3.oplgen, nBaseClock);
        Sound.sound_streamregist(opl3 + OPL3.oplgen, Oplgeng.fp_oplgen_getpcm);
        restore(opl3);
    }

    /**
     * Status
     * @param[in] opl3 The instance
     * @return Status
     */
    public static int opl3_readStatus(int opl3) {
        return 0;
    }

    /**
     * Writes register
     * @param[in] opl3 The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void opl3_writeRegister(int opl3, int nAddress, int cData) {
        st8(opl3 + OPL3.s + tagOpl3State.reg + nAddress, cData);
        writeRegister(opl3, nAddress, cData);
    }

    /**
     * Writes register (Inner)
     * @param[in] opl3 The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void writeRegister(int opl3, int nAddress, int cData) {
        int cCaps = ldu8(opl3 + OPL3.s + tagOpl3State.cCaps);
        switch (nAddress & 0xe0) {
        case 0x20:
        case 0x40:
        case 0x60:
        case 0x80:
            if ((nAddress & 0x1f) >= 0x18 || (nAddress & 7) >= 6) {
                return;
            }
            break;
        case 0xa0:
            if (nAddress == 0xbd) {
                break;
            }
            if ((nAddress & 0x0f) >= 9) {
                return;
            }
            if ((nAddress & 0x10) != 0) {
            }
            break;
        case 0xc0:
            if ((nAddress & 0x1f) >= 9) {
                return;
            }
            if ((cCaps & Opl3_h.OPL3_HAS_OPL3) == 0) {
                cData = cData | 0x30;
            }
            break;
        case 0xe0:
            if ((cCaps & Opl3_h.OPL3_HAS_OPL2) == 0) {
                return;
            }
            if ((nAddress & 0x1f) >= 0x18 || (nAddress & 7) >= 6) {
                return;
            }
            break;
        default:
            return;
        }
        Sound.sound_sync();
        Oplgenc.oplgen_setreg(opl3 + OPL3.oplgen, nAddress, cData);
    }

    /**
     * Writes extended register
     * @param[in] opl3 The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void opl3_writeExtendedRegister(int opl3, int nAddress, int cData) {
        st8(opl3 + OPL3.s + tagOpl3State.reg + (nAddress + 0x100), cData);
        writeExtendedRegister(opl3, nAddress, cData);
    }

    /**
     * Writes extended register (Inner)
     * @param[in] opl3 The instance
     * @param[in] nAddress The address
     * @param[in] cData The data
     */
    public static void writeExtendedRegister(int opl3, int nAddress, int cData) {
        int cCaps = ldu8(opl3 + OPL3.s + tagOpl3State.cCaps);
        if ((cCaps & Opl3_h.OPL3_HAS_OPL3) == 0) {
            return;
        }
        switch (nAddress & 0xe0) {
        case 0x20:
        case 0x40:
        case 0x60:
        case 0x80:
        case 0xe0:
            if ((nAddress & 0x1f) >= 0x18 || (nAddress & 7) >= 6) {
                return;
            }
            break;
        case 0xa0:
            if ((nAddress & 0x0f) >= 9) {
                return;
            }
            if ((nAddress & 0x10) != 0) {
            }
            break;
        case 0xc0:
            if ((nAddress & 0x1f) >= 9) {
                return;
            }
            break;
        default:
            if (nAddress == 0x04 || nAddress == 0x05 || nAddress == 0x08) {
                break;
            }
            return;
        }
    }

    /**
     * Reads register
     * @param[in] opl3 The instance
     * @param[in] nAddress The address
     * @return data
     */
    public static int opl3_readRegister(int opl3, int nAddress) {
        return 0xff;
    }

    /**
     * Reads extended register
     * @param[in] opl3 The instance
     * @param[in] nAddress The address
     * @return data
     */
    public static int opl3_readExtendedRegister(int opl3, int nAddress) {
        return 0xff;
    }

    /**
     * ---- statsave
     * Save
     * @param[in] opl3 The instance
     * @param[in] sfh The handle of statsave
     * @param[in] tbl The item of statsave
     * @return Error
     */
    public static int opl3_sfsave(int opl3, int sfh, int tbl) {
        return Statsave.statflag_write(sfh, opl3 + OPL3.s, tagOpl3State.SIZEOF);
    }

    /**
     * Load
     * @param[in] opl3 The instance
     * @param[in] sfh The handle of statsave
     * @param[in] tbl The item of statsave
     * @return Error
     */
    public static int opl3_sfload(int opl3, int sfh, int tbl) {
        return Statsave.statflag_read(sfh, opl3 + OPL3.s, tagOpl3State.SIZEOF);
    }
}
