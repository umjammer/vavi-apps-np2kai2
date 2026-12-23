// ported from np2kai: cbus/cbuspnp.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CBUSPNP;
import vavi.apps.np2kai2.struct.CBUSPNPCARD;
import vavi.apps.np2kai2.struct.CBUSPNPCARDSTATE;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cbuspnp.c
 */
@SuppressWarnings("unused")
public final class Cbuspnp {

    private Cbuspnp() {}

    public static final int cbuspnp = alloc(CBUSPNP.SIZEOF, 4);
    public static final int s_cards = alloc(32, 4);
    public static int s_bound;
    public static int s_io_attached;

    public static final int fp_cbuspnp_bind = fn((Fn.V_) Cbuspnp::cbuspnp_bind);
    public static final int fp_cbuspnp_i259 = fn((Fn.I_I) Cbuspnp::cbuspnp_i259);
    public static final int fp_cbuspnp_ia59 = fn((Fn.I_I) Cbuspnp::cbuspnp_ia59);
    public static final int fp_cbuspnp_o259 = fn((Fn.V_II) Cbuspnp::cbuspnp_o259);
    public static final int fp_cbuspnp_oa59 = fn((Fn.V_II) Cbuspnp::cbuspnp_oa59);
    public static final int fp_cbuspnp_read_data_port = fn((Fn.I_I) Cbuspnp::cbuspnp_read_data_port);
    public static final int fp_cbuspnp_reset = fn((Fn.V_I) Cbuspnp::cbuspnp_reset);

    static final int s_0 = cstr("C-Bus PnP");

    public static int cbuspnp_card_count() {
        int i = 0;
        int count = 0;
        count = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ld32(s_cards + i * 4) != 0) {
                count++;
            }
        }
        return count;
    }

    public static int cbuspnp_card_name(int slot) {
        if (Integer.compareUnsigned(slot, 8) < 0 && ld32(s_cards + slot * 4) != 0 && ld32(ld32(s_cards + slot * 4) + CBUSPNPCARD.name) != 0) {
            return ld32(ld32(s_cards + slot * 4) + CBUSPNPCARD.name);
        }
        return s_0;
    }

    public static int cbuspnp_find_isolation_card() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ld32(s_cards + i * 4) != 0 && ldu8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.awake) != 0 && ldu8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.csn) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static int cbuspnp_find_config_card() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ld32(s_cards + i * 4) != 0 && ldu8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.awake) != 0 && ldu8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.csn) != 0) {
                return i;
            }
        }
        return cbuspnp_find_isolation_card();
    }

    public static void cbuspnp_reset_card_config(int slot, int deactivate) {
        int card = 0;
        int ldn = 0;
        card = ld32(s_cards + slot * 4);
        if (card == 0) {
            return;
        }
        if (ld32(card + CBUSPNPCARD.reset_config) != 0) {
            Fn.V_I(ld32(card + CBUSPNPCARD.reset_config)).call(ld32(card + CBUSPNPCARD.userdata));
        }
        if (deactivate != 0 && ld32(card + CBUSPNPCARD.write_config) != 0) {
            for (ldn = 0; Integer.compareUnsigned(ldn, ldu8(card + CBUSPNPCARD.logical_devices)) < 0; ldn++) {
                Fn.V_IIII(ld32(card + CBUSPNPCARD.write_config)).call(ld32(card + CBUSPNPCARD.userdata), ldn & 0xff, 0x30, 0);
            }
        }
    }

    public static int cbuspnp_read_config(int slot, int reg) {
        int card = 0;
        int state = 0;
        card = ld32(s_cards + slot * 4);
        state = cbuspnp + CBUSPNP.card + slot * CBUSPNPCARDSTATE.SIZEOF;
        if (card == 0) {
            return 0xff;
        }
        switch (reg) {
        case 0x00:
            return ldu16(cbuspnp + CBUSPNP.read_port) >> 2 & 0xff;
        case 0x05:
            return ldu8(state + CBUSPNPCARDSTATE.awake) != 0 && ldu8(state + CBUSPNPCARDSTATE.csn) != 0 ? 0x01 : 0x00;
        case 0x06:
            return ldu8(state + CBUSPNPCARDSTATE.csn);
        case 0x07:
            return ldu8(state + CBUSPNPCARDSTATE.ldn);
        default:
            if (ldu8(state + CBUSPNPCARDSTATE.ldn) < ldu8(card + CBUSPNPCARD.logical_devices) && ld32(card + CBUSPNPCARD.read_config) != 0) {
                return Fn.I_III(ld32(card + CBUSPNPCARD.read_config)).call(ld32(card + CBUSPNPCARD.userdata), ldu8(state + CBUSPNPCARDSTATE.ldn), reg);
            }
            break;
        }
        return 0xff;
    }

    public static void cbuspnp_set_read_port(int newport) {
        int oldport = 0;
        oldport = ldu16(cbuspnp + CBUSPNP.read_port);
        if (newport == 0) {
            newport = 0x0277;
        }
        if (oldport == newport) {
            st8(Cpumem.mem + 0x5b7, newport >>> 2 & 0xff);
            return;
        }
        if (s_io_attached != 0) {
            Iocore.iocore_detachinp(oldport);
        }
        st16(cbuspnp + CBUSPNP.read_port, newport & 0xffff);
        st8(Cpumem.mem + 0x5b7, newport >>> 2 & 0xff);
        if (s_io_attached != 0) {
            Iocore.iocore_attachinp(newport, fp_cbuspnp_read_data_port);
        }
    }

    public static int cbuspnp_read_data_port(int port) {
        int slot = 0;
        int card = 0;
        int state = 0;
        int bitno = 0;
        int bytepos = 0;
        int phase = 0;
        int bit = 0;
        int pos = 0;
        int ret = 0;
        if (ldu8(cbuspnp + CBUSPNP.address) == 0x01) {
            slot = cbuspnp_find_isolation_card();
            if (slot < 0) {
                return 0x00;
            }
            card = ld32(s_cards + slot * 4);
            state = cbuspnp + CBUSPNP.card + slot * CBUSPNPCARDSTATE.SIZEOF;
            if (ld32(card + CBUSPNPCARD.serial) == 0 || Integer.compareUnsigned(ld32(state + CBUSPNPCARDSTATE.isolation_pos), 9 * 8 * 2) >= 0) {
                return 0x00;
            }
            bitno = ld32(state + CBUSPNPCARDSTATE.isolation_pos) >>> 1;
            phase = ld32(state + CBUSPNPCARDSTATE.isolation_pos) & 1;
            bytepos = bitno >>> 3;
            bit = ldu8(ld32(card + CBUSPNPCARD.serial) + bytepos) >> (bitno & 7) & 1;
            st32(state + CBUSPNPCARDSTATE.isolation_pos, ld32(state + CBUSPNPCARDSTATE.isolation_pos) + 1);
            if (bit == 0) {
                return 0x00;
            }
            return phase != 0 ? 0xaa : 0x55;
        }
        slot = cbuspnp_find_config_card();
        if (slot < 0) {
            return ldu8(cbuspnp + CBUSPNP.address) == 0x05 ? 0x00 : 0xff;
        }
        card = ld32(s_cards + slot * 4);
        state = cbuspnp + CBUSPNP.card + slot * CBUSPNPCARDSTATE.SIZEOF;
        switch (ldu8(cbuspnp + CBUSPNP.address)) {
        case 0x04:
            if (ldu8(state + CBUSPNPCARDSTATE.awake) == 0 || ldu8(state + CBUSPNPCARDSTATE.csn) == 0) {
                return 0xff;
            }
            if (Integer.compareUnsigned(ld32(state + CBUSPNPCARDSTATE.resource_pos), 9) < 0) {
                pos = first(ld32(state + CBUSPNPCARDSTATE.resource_pos), st32(state + CBUSPNPCARDSTATE.resource_pos, ld32(state + CBUSPNPCARDSTATE.resource_pos) + 1));
                ret = ldu8(ld32(card + CBUSPNPCARD.serial) + pos);
                return ret;
            }
            pos = ld32(state + CBUSPNPCARDSTATE.resource_pos) - 9;
            if (ld32(card + CBUSPNPCARD.resources) != 0 && Integer.compareUnsigned(pos, ld32(card + CBUSPNPCARD.resources_size)) < 0) {
                ret = ldu8(ld32(card + CBUSPNPCARD.resources) + pos);
                st32(state + CBUSPNPCARDSTATE.resource_pos, ld32(state + CBUSPNPCARDSTATE.resource_pos) + 1);
                return ret;
            }
            st32(state + CBUSPNPCARDSTATE.resource_pos, 9 + ld32(card + CBUSPNPCARD.resources_size));
            if (ldu8(state + CBUSPNPCARDSTATE.resource_eof_logged) == 0) {
                st8(state + CBUSPNPCARDSTATE.resource_eof_logged, 1);
            }
            return 0xff;
        default:
            return cbuspnp_read_config(slot, ldu8(cbuspnp + CBUSPNP.address));
        }
    }

    public static void cbuspnp_o259(int port, int dat) {
        st8(cbuspnp + CBUSPNP.address, dat);
    }

    public static int cbuspnp_i259(int port) {
        return ldu8(cbuspnp + CBUSPNP.address);
    }

    public static void cbuspnp_oa59(int port, int dat) {
        int i = 0;
        int newport = 0;
        int slot = 0;
        int card = 0;
        int state = 0;
        switch (ldu8(cbuspnp + CBUSPNP.address)) {
        case 0x00:
            newport = dat << 2 | 0x3;
            cbuspnp_set_read_port(newport);
            break;
        case 0x02:
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                if (ld32(s_cards + i * 4) == 0) {
                    continue;
                }
                state = cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF;
                if ((dat & 0x01) != 0) {
                    cbuspnp_reset_card_config(i, 1 == 1 ? 1 : 0);
                }
                if ((dat & 0x04) != 0) {
                    st8(state + CBUSPNPCARDSTATE.csn, 0);
                }
                if ((dat & 0x02) != 0) {
                    st8(state + CBUSPNPCARDSTATE.awake, 0);
                }
                st32(state + CBUSPNPCARDSTATE.isolation_pos, 0);
                st32(state + CBUSPNPCARDSTATE.resource_pos, 0);
                st8(state + CBUSPNPCARDSTATE.resource_eof_logged, 0);
            }
            break;
        case 0x03:
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                if (ld32(s_cards + i * 4) == 0) {
                    continue;
                }
                state = cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF;
                st8(state + CBUSPNPCARDSTATE.awake, dat == ldu8(state + CBUSPNPCARDSTATE.csn) ? 1 : 0);
                st32(state + CBUSPNPCARDSTATE.isolation_pos, 0);
                st32(state + CBUSPNPCARDSTATE.resource_pos, 0);
                st8(state + CBUSPNPCARDSTATE.resource_eof_logged, 0);
            }
            break;
        case 0x06:
            slot = cbuspnp_find_isolation_card();
            if (slot >= 0) {
                state = cbuspnp + CBUSPNP.card + slot * CBUSPNPCARDSTATE.SIZEOF;
                st8(state + CBUSPNPCARDSTATE.csn, dat);
                st8(state + CBUSPNPCARDSTATE.awake, 1);
                st32(state + CBUSPNPCARDSTATE.resource_pos, 9);
                st8(state + CBUSPNPCARDSTATE.resource_eof_logged, 0);
            }
            break;
        case 0x07:
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                if (ld32(s_cards + i * 4) != 0 && ldu8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.awake) != 0) {
                    st8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.ldn, dat);
                }
            }
            break;
        default:
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                if (ld32(s_cards + i * 4) == 0 || ldu8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.awake) == 0) {
                    continue;
                }
                card = ld32(s_cards + i * 4);
                state = cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF;
                if (ldu8(state + CBUSPNPCARDSTATE.ldn) < ldu8(card + CBUSPNPCARD.logical_devices) && ld32(card + CBUSPNPCARD.write_config) != 0) {
                    Fn.V_IIII(ld32(card + CBUSPNPCARD.write_config)).call(ld32(card + CBUSPNPCARD.userdata), ldu8(state + CBUSPNPCARDSTATE.ldn), ldu8(cbuspnp + CBUSPNP.address), dat);
                }
            }
            break;
        }
    }

    public static int cbuspnp_ia59(int port) {
        int slot = 0;
        if (ldu8(cbuspnp + CBUSPNP.address) == 0) {
            return ldu8(Cpumem.mem + 0x5b7);
        }
        slot = cbuspnp_find_config_card();
        if (slot < 0) {
            return 0xff;
        }
        return cbuspnp_read_config(slot, ldu8(cbuspnp + CBUSPNP.address));
    }

    public static void cbuspnp_bios_update() {
        int count = 0;
        count = cbuspnp_card_count();
        if (count != 0) {
            if (ldu16(cbuspnp + CBUSPNP.read_port) == 0) {
                st16(cbuspnp + CBUSPNP.read_port, 0x0277);
            }
            st8(Cpumem.mem + 0x5b7, ldu16(cbuspnp + CBUSPNP.read_port) >> 2 & 0xff);
            st8(Cpumem.mem + 0x5b8, count & 0xff);
        } else {
            st8(Cpumem.mem + 0x5b8, 0x00);
        }
    }

    public static void cbuspnp_attach_io() {
        if (s_bound == 0 || s_io_attached != 0 || cbuspnp_card_count() == 0) {
            return;
        }
        if (ldu16(cbuspnp + CBUSPNP.read_port) == 0) {
            st16(cbuspnp + CBUSPNP.read_port, 0x0277);
        }
        cbuspnp_bios_update();
        Iocore.iocore_attachinp(ldu16(cbuspnp + CBUSPNP.read_port), fp_cbuspnp_read_data_port);
        Iocore.iocore_attachout(0x259, fp_cbuspnp_o259);
        Iocore.iocore_attachout(0xa59, fp_cbuspnp_oa59);
        Iocore.iocore_attachinp(0x259, fp_cbuspnp_i259);
        Iocore.iocore_attachinp(0xa59, fp_cbuspnp_ia59);
        s_io_attached = 1;
    }

    public static void cbuspnp_detach_io() {
        if (s_io_attached == 0) {
            return;
        }
        Iocore.iocore_detachinp(ldu16(cbuspnp + CBUSPNP.read_port));
        Iocore.iocore_detachout(0x259);
        Iocore.iocore_detachout(0xa59);
        Iocore.iocore_detachinp(0x259);
        Iocore.iocore_detachinp(0xa59);
        s_io_attached = 0;
        cbuspnp_bios_update();
    }

    public static void cbuspnp_reset(int pConfig) {
        Libc.memset(cbuspnp, 0, CBUSPNP.SIZEOF);
        Libc.memset(s_cards, 0, 32);
        st16(cbuspnp + CBUSPNP.read_port, 0x0277);
        st8(Cpumem.mem + 0x5b7, 0x0277 >> 2);
        st8(Cpumem.mem + 0x5b8, 0x00);
        s_bound = 0;
        s_io_attached = 0;
    }

    public static void cbuspnp_bind() {
        s_bound = 1;
        cbuspnp_attach_io();
    }

    public static int cbuspnp_register_card(int card) {
        int i = 0;
        if (card == 0 || ld32(card + CBUSPNPCARD.serial) == 0 || ldu8(card + CBUSPNPCARD.logical_devices) == 0) {
            return -1;
        }
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ld32(s_cards + i * 4) == card) {
                return i;
            }
        }
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            if (ld32(s_cards + i * 4) == 0) {
                st32(s_cards + i * 4, card);
                Libc.memset(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF, 0, CBUSPNPCARDSTATE.SIZEOF);
                st8(cbuspnp + CBUSPNP.card + i * CBUSPNPCARDSTATE.SIZEOF + CBUSPNPCARDSTATE.csn, i + 1 & 0xff);
                cbuspnp_reset_card_config(i, 1 == 0 ? 1 : 0);
                cbuspnp_bios_update();
                cbuspnp_attach_io();
                return i;
            }
        }
        return -1;
    }

    public static void cbuspnp_unregister_card(int slot) {
        if (slot < 0 || slot >= 8 || ld32(s_cards + slot * 4) == 0) {
            return;
        }
        st32(s_cards + slot * 4, 0);
        Libc.memset(cbuspnp + CBUSPNP.card + slot * CBUSPNPCARDSTATE.SIZEOF, 0, CBUSPNPCARDSTATE.SIZEOF);
        if (cbuspnp_card_count() == 0) {
            cbuspnp_detach_io();
        } else {
            cbuspnp_bios_update();
        }
    }
}
