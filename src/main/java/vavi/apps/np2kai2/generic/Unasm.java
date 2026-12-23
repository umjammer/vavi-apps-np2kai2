// ported from np2kai: generic/unasm.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.struct.REGSTR;
import vavi.apps.np2kai2.struct._UNASM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * unasm.c
 */
@SuppressWarnings("unused")
public final class Unasm {

    private Unasm() {}

    public static final int strhex = alloc(17, 4);

    static final int s_0 = cstr("far ");
    static final int s_1 = cstr("word ptr ");
    static final int s_2 = cstr("dword ptr ");
    static final int s_3 = cstr("qword ptr ");
    static final int s_4 = cstr("tword ptr ");

    /** initial values of the static data */
    public static void init_() {
        stz(strhex, "0123456789abcdef");
    }

    public static int set_str(int p, int string) {
        int c = 0;
        while (true) {
            c = lds8(string++);
            if (c == 0) {
                break;
            }
            st8(p++, c);
        }
        return p;
    }

    public static int set_reg(int p, int reg) {
        int r = 0;
        r = Unasmstr_tbl.rstr + REGSTR.reg + reg * 5;
        st8(p, lds8(r));
        st8(p + 1, lds8(r + 1));
        p += 2;
        if (lds8(r + 2) != 0) {
            st8(p++, lds8(r + 2));
            if (lds8(r + 3) != 0) {
                st8(p++, lds8(r + 3));
            }
        }
        return p;
    }

    public static int set_shex(int str, int value, int bit) {
        if ((value & 1 << bit - 1) == 0) {
            st8(str++, '+');
        } else {
            st8(str++, '-');
            value = 0 - value;
        }
        do {
            bit -= 4;
            st8(str++, lds8(strhex + (value >>> bit & 15)));
        } while (bit != 0);
        return str;
    }

    public static int set_hex(int str, int value, int bit) {
        do {
            bit -= 4;
            st8(str++, lds8(strhex + (value >>> bit & 15)));
        } while (bit != 0);
        return str;
    }

    public static int unasm(int r, int ptr, int leng, int d, int addr) {
        final int fp = enter(48);
        int org = 0;
        int term = 0;
        int flag = 0;
        int ope = 0;
        int ctl = 0;
        int p = 0;
        int type = 0;
        int mnemonic = 0;
        int regtype = 0;
        int f = 0;
        final int una = fp + 0;
        int goto1 = 0;
        G1: for (;;) {
            switch (goto1) {
            case 0:
                if (r == 0) {
                    r = una;
                }
                org = ptr;
                term = ptr + leng;
                flag = 0;
                if (ptr >= term) {
                    leave(fp + 48);
                    return 0;
                }
                ope = ldu8(ptr++);
                ctl = ld32(Unasmop_tbl.optbl + ope * 4);
                if ((ctl & 1) != 0) {
                    do {
                        if (ptr >= term) {
                            leave(fp + 48);
                            return 0;
                        }
                        ope = ldu8(ptr++);
                        // next
                        type = ctl >>> 1 & 7;
                        ctl >>>= 4;
                        switch (type) {
                        case Unasmdef_tbl.OPF_SOR:
                            flag &= ~(Unasmdef_tbl.UAFLAG_SOMASK << Unasmdef_tbl.UAFLAG_SOR);
                            flag += ctl << Unasmdef_tbl.UAFLAG_SOR;
                            ctl = ld32(Unasmop_tbl.optbl + ope * 4);
                            break;
                        case Unasmdef_tbl.OPF_REP:
                            flag &= ~(Unasmdef_tbl.UAFLAG_REPMASK << Unasmdef_tbl.UAFLAG_REP);
                            flag += ctl << Unasmdef_tbl.UAFLAG_REP;
                            ctl = ld32(Unasmop_tbl.optbl + ope * 4);
                            break;
                        case Unasmdef_tbl.OPF_OPE:
                            flag |= 1 << Unasmdef_tbl.UAFLAG_OPE;
                            ctl = ld32(Unasmop_tbl.optbl + ope * 4);
                            break;
                        case Unasmdef_tbl.OPF_ADDR:
                            flag |= 1 << Unasmdef_tbl.UAFLAG_ADDR;
                            ctl = ld32(Unasmop_tbl.optbl + ope * 4);
                            break;
                        case Unasmdef_tbl.OPF_286:
                            ctl = ld32(Unasmop8_tbl.op8tbl + ope * 4);
                            break;
                        case Unasmdef_tbl.OPF_OP3:
                            ctl = ld32(Unasmop3_tbl.op3tbl + ctl * 32 + (ope >> 3 & 7) * 4);
                            break;
                        case Unasmdef_tbl.OPF_FPU:
                            if (ope < 0xc0) {
                                ctl = ld32(Unasmfpu_tbl.opefpu1 + ctl * 32 + (ope >> 3 & 7) * 4);
                            } else {
                                ctl = ld32(Unasmfpu_tbl.opefpu2 + ctl * 256 + (ope - 0xc0) * 4);
                            }
                            break;
                        }
                    } while ((ctl & 1) != 0);
                }
                if (d != 0) {
                    flag ^= (1 << Unasmdef_tbl.UAFLAG_D) + (1 << Unasmdef_tbl.UAFLAG_OPE) + (1 << Unasmdef_tbl.UAFLAG_ADDR);
                }
                if ((ctl & 0x10) != 0) {
                    if (ptr >= term) {
                        leave(fp + 48);
                        return 0;
                    }
                    ope = ldu8(ptr++);
                }
                if ((ctl & 0x20) == 0) {
                    regtype = flag << 3 - Unasmdef_tbl.UAFLAG_OPE & 8;
                } else {
                    regtype = Unasmstr_tbl.RSTR_8 << 3;
                    flag |= 1 << Unasmdef_tbl.UAFLAG_8BIT;
                }
                mnemonic = ctl >>> 7 & 0x1ff;
                type = ctl >>> 16 & 0x3f;
                ctl >>>= 22;
                p = r + _UNASM.operand;
            case 1:
                switch (type) {
                case 0:
                    goto1 = 2;
                    continue G1;
                case Unasmdef_tbl.OP_CL:
                    st8(p, 'c');
                    st8(p + 1, 'l');
                    p += 2;
                    break;
                case Unasmdef_tbl.OP_1:
                    st8(p++, '1');
                    break;
                case Unasmdef_tbl.OP_I8:
                    if (ptr >= term) {
                        leave(fp + 48);
                        return 0;
                    }
                    p = set_hex(p, ldu8(ptr++), 8);
                    break;
                case Unasmdef_tbl.OP_IS8:
                    if (ptr >= term) {
                        leave(fp + 48);
                        return 0;
                    }
                    p = set_shex(p, ldu8(ptr++), 8);
                    break;
                case Unasmdef_tbl.OP_I16:
                    ptr += 2;
                    if (ptr > term) {
                        leave(fp + 48);
                        return 0;
                    }
                    p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                    break;
                case Unasmdef_tbl.OP_IMM:
                    if ((flag & 1 << Unasmdef_tbl.UAFLAG_8BIT) != 0) {
                        if (ptr >= term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr++), 8);
                    } else if ((flag & 1 << Unasmdef_tbl.UAFLAG_OPE) == 0) {
                        ptr += 2;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                    } else {
                        ptr += 4;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr - 4) | ldu8(ptr - 4 + 1) << 8 | ldu8(ptr - 4 + 2) << 16 | ldu8(ptr - 4 + 3) << 24, 32);
                    }
                    break;
                case Unasmdef_tbl.OP_EA:
                case Unasmdef_tbl.OP_PEA:
                case Unasmdef_tbl.OP1_FEA:
                case Unasmdef_tbl.OP1_E2:
                case Unasmdef_tbl.OP1_E4:
                case Unasmdef_tbl.OP1_E8:
                case Unasmdef_tbl.OP1_ET:
                    if (ope >= 0xc0 && (type == Unasmdef_tbl.OP_EA || type == Unasmdef_tbl.OP_PEA || type == Unasmdef_tbl.OP1_FEA)) {
                        p = set_reg(p, regtype + (ope & 7));
                        break;
                    }
                    if (type == Unasmdef_tbl.OP_PEA) {
                        p = set_str(p, Unasmstr_tbl.rstr + REGSTR.ptr + (regtype >>> 3) * 12);
                    } else if (type == Unasmdef_tbl.OP1_FEA) {
                        p = set_str(p, s_0);
                    } else if (type == Unasmdef_tbl.OP1_E2) {
                        p = set_str(p, s_1);
                    } else if (type == Unasmdef_tbl.OP1_E4) {
                        p = set_str(p, s_2);
                    } else if (type == Unasmdef_tbl.OP1_E8) {
                        p = set_str(p, s_3);
                    } else if (type == Unasmdef_tbl.OP1_ET) {
                        p = set_str(p, s_4);
                    }
                    f = flag >>> Unasmdef_tbl.UAFLAG_SOR & Unasmdef_tbl.UAFLAG_SOMASK;
                    if (f != 0) {
                        st8(p, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5));
                        st8(p + 1, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5 + 1));
                        st8(p + 2, ':');
                        p += 3;
                    }
                    st8(p++, '[');
                    if ((flag & 1 << Unasmdef_tbl.UAFLAG_ADDR) == 0) {
                        if ((ope & 0xc7) != 0x06) {
                            p = set_str(p, Unasmstr_tbl.rstr + REGSTR.lea + (ope & 7) * 8);
                            switch (ope & 0xc0) {
                            case 0x40:
                                if (ptr >= term) {
                                    leave(fp + 48);
                                    return 0;
                                }
                                p = set_shex(p, ldu8(ptr++), 8);
                                break;
                            case 0x80:
                                ptr += 2;
                                if (ptr > term) {
                                    leave(fp + 48);
                                    return 0;
                                }
                                st8(p++, '+');
                                p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                                break;
                            }
                        } else {
                            ptr += 2;
                            if (ptr > term) {
                                leave(fp + 48);
                                return 0;
                            }
                            p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                        }
                    } else {
                        if ((ope & 7) != 4) {
                            f = ope & 0xc7;
                        } else {
                            if (ptr >= term) {
                                leave(fp + 48);
                                return 0;
                            }
                            f = ldu8(ptr) >> 3 & 7;
                            if (f != 4) {
                                p = set_str(p, Unasmstr_tbl.rstr + REGSTR.reg + 40 + f * 5);
                                if ((ldu8(ptr) & 0xc0) != 0) {
                                    st8(p, '*');
                                    st8(p + 1, '0' + (1 << (ldu8(ptr) >> 6)));
                                    p += 2;
                                }
                                st8(p++, '+');
                            }
                            f = (ope & 0xc0) + (ldu8(ptr) & 7);
                            ptr++;
                        }
                        if (f != 0x05) {
                            p = set_str(p, Unasmstr_tbl.rstr + REGSTR.reg + 40 + (f & 7) * 5);
                            switch (f & 0xc0) {
                            case 0x40:
                                if (ptr >= term) {
                                    leave(fp + 48);
                                    return 0;
                                }
                                p = set_shex(p, ldu8(ptr++), 8);
                                break;
                            case 0x80:
                                ptr += 4;
                                if (ptr > term) {
                                    leave(fp + 48);
                                    return 0;
                                }
                                st8(p++, '+');
                                p = set_hex(p, ldu8(ptr - 4) | ldu8(ptr - 4 + 1) << 8 | ldu8(ptr - 4 + 2) << 16 | ldu8(ptr - 4 + 3) << 24, 32);
                                break;
                            }
                        } else {
                            ptr += 4;
                            if (ptr > term) {
                                leave(fp + 48);
                                return 0;
                            }
                            p = set_hex(p, ldu8(ptr - 4) | ldu8(ptr - 4 + 1) << 8 | ldu8(ptr - 4 + 2) << 16 | ldu8(ptr - 4 + 3) << 24, 32);
                        }
                    }
                    st8(p++, ']');
                    break;
                case Unasmdef_tbl.OP_REG:
                    p = set_reg(p, regtype + (ope >> 3 & 7));
                    break;
                case Unasmdef_tbl.OP_SEG:
                    p = set_str(p, Unasmstr_tbl.rstr + REGSTR.reg + 280 + (ope >> 3 & 7) * 5);
                    break;
                case Unasmdef_tbl.OP_MEM:
                    f = flag >>> Unasmdef_tbl.UAFLAG_SOR & Unasmdef_tbl.UAFLAG_SOMASK;
                    if (f != 0) {
                        st8(p, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5));
                        st8(p + 1, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5 + 1));
                        st8(p + 2, ':');
                        p += 3;
                    }
                    st8(p++, '[');
                    if ((flag & 1 << Unasmdef_tbl.UAFLAG_D) == 0) {
                        ptr += 2;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                    } else {
                        ptr += 4;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr - 4) | ldu8(ptr - 4 + 1) << 8 | ldu8(ptr - 4 + 2) << 16 | ldu8(ptr - 4 + 3) << 24, 32);
                    }
                    st8(p++, ']');
                    break;
                case Unasmdef_tbl.OP_AX:
                    p = set_reg(p, regtype);
                    break;
                case Unasmdef_tbl.OP_DX:
                    st8(p, 'd');
                    st8(p + 1, 'x');
                    p += 2;
                    break;
                case Unasmdef_tbl.OP_MR:
                    p = set_reg(p, regtype + (ope & 7));
                    break;
                case Unasmdef_tbl.OP1_32:
                    mnemonic += flag >>> Unasmdef_tbl.UAFLAG_OPE & 1;
                    break;
                case Unasmdef_tbl.OP1_3:
                    st8(p++, '3');
                    break;
                case Unasmdef_tbl.OP1_STR:
                    mnemonic += regtype >>> 3;
                    f = flag >>> Unasmdef_tbl.UAFLAG_REP & Unasmdef_tbl.UAFLAG_REPMASK;
                    if (f != 0) {
                        p = set_str(p, Unasmstr_tbl.rstr + REGSTR.ope + mnemonic * 9);
                        mnemonic = Unasmstr_tbl.RSTR_REP + (f - 1);
                    }
                    f = flag >>> Unasmdef_tbl.UAFLAG_SOR & Unasmdef_tbl.UAFLAG_SOMASK;
                    if (f != 0) {
                        st8(p, ' ');
                        st8(p + 1, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5));
                        st8(p + 1, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5 + 1));
                        st8(p + 3, ':');
                        p += 4;
                    }
                    break;
                case Unasmdef_tbl.OP1_JCXZ:
                    mnemonic += flag >>> Unasmdef_tbl.UAFLAG_OPE & 1;
                case Unasmdef_tbl.OP1_SHORT:
                    if (ptr >= term) {
                        leave(fp + 48);
                        return 0;
                    }
                    addr += (byte) ldu8(ptr++);
                    addr += ptr - org;
                    p = set_hex(p, addr, (flag & 1 << Unasmdef_tbl.UAFLAG_D) != 0 ? 32 : 16);
                    break;
                case Unasmdef_tbl.OP1_NEAR:
                    if ((flag & 1 << Unasmdef_tbl.UAFLAG_D) == 0) {
                        ptr += 2;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        addr += ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8;
                        addr += ptr - org;
                        p = set_hex(p, addr, 16);
                    } else {
                        ptr += 4;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        addr += ldu8(ptr - 4) | ldu8(ptr - 4 + 1) << 8 | ldu8(ptr - 4 + 2) << 16 | ldu8(ptr - 4 + 3) << 24;
                        addr += ptr - org;
                        p = set_hex(p, addr, 32);
                    }
                    break;
                case Unasmdef_tbl.OP1_FAR:
                    if ((flag & 1 << Unasmdef_tbl.UAFLAG_D) == 0) {
                        ptr += 4;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                        st8(p++, ':');
                        p = set_hex(p, ldu8(ptr - 4) | ldu8(ptr - 4 + 1) << 8, 16);
                    } else {
                        ptr += 6;
                        if (ptr > term) {
                            leave(fp + 48);
                            return 0;
                        }
                        p = set_hex(p, ldu8(ptr - 2) | ldu8(ptr - 2 + 1) << 8, 16);
                        st8(p++, ':');
                        p = set_hex(p, ldu8(ptr - 6) | ldu8(ptr - 6 + 1) << 8 | ldu8(ptr - 6 + 2) << 16 | ldu8(ptr - 6 + 3) << 24, 32);
                    }
                    break;
                case Unasmdef_tbl.OP1_I10:
                    if (ptr >= term) {
                        leave(fp + 48);
                        return 0;
                    }
                    if (ldu8(ptr) != 10) {
                        p = set_hex(p, ldu8(ptr), 8);
                    }
                    ptr++;
                    break;
                case Unasmdef_tbl.OP1_SOR:
                    f = flag >>> Unasmdef_tbl.UAFLAG_SOR & Unasmdef_tbl.UAFLAG_SOMASK;
                    if (f != 0) {
                        st8(p, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5));
                        st8(p + 1, lds8(Unasmstr_tbl.rstr + REGSTR.reg + 280 + (f - 1) * 5 + 1));
                        st8(p + 2, ':');
                        p += 3;
                    }
                    break;
                case Unasmdef_tbl.OP1_REx:
                    p = set_reg(p, (Unasmstr_tbl.RSTR_32 << 3) + (ope & 7));
                    st8(p, ',');
                    st8(p + 1, ' ');
                    st8(p + 2, (byte) mnemonic);
                    st8(p + 3, 'r');
                    st8(p + 4, '0' + (ope >> 3 & 7));
                    p += 5;
                    mnemonic = Unasmstr_tbl.RSTR_MOV;
                    break;
                case Unasmdef_tbl.OP1_ExR:
                    st8(p, (byte) mnemonic);
                    st8(p + 1, 'r');
                    st8(p + 2, '0' + (ope >> 3 & 7));
                    st8(p + 3, ',');
                    st8(p + 4, ' ');
                    p += 5;
                    p = set_reg(p, (Unasmstr_tbl.RSTR_32 << 3) + (ope & 7));
                    mnemonic = Unasmstr_tbl.RSTR_MOV;
                    break;
                case Unasmdef_tbl.OP1_ST:
                    st8(p, 's');
                    st8(p + 1, 't');
                    st8(p + 2, '(');
                    st8(p + 3, '0' + (ope & 7));
                    st8(p + 4, ')');
                    p += 5;
                    break;
                case Unasmdef_tbl.OP1_ST1:
                    st8(p, 's');
                    st8(p + 1, 't');
                    st8(p + 2, '(');
                    st8(p + 3, '0' + (ope & 7));
                    st8(p + 4, ')');
                    st8(p + 5, ',');
                    st8(p + 6, ' ');
                    st8(p + 7, 's');
                    st8(p + 8, 't');
                    p += 9;
                    break;
                case Unasmdef_tbl.OP1_ST2:
                    st8(p, 's');
                    st8(p + 1, 't');
                    st8(p + 2, ',');
                    st8(p + 3, ' ');
                    st8(p + 4, 's');
                    st8(p + 5, 't');
                    st8(p + 6, '(');
                    st8(p + 7, '0' + (ope & 7));
                    st8(p + 8, ')');
                    p += 9;
                    break;
                case Unasmdef_tbl.OE_MX0:
                    p = set_reg(p, regtype + (ope >> 3 & 7));
                    regtype = Unasmstr_tbl.RSTR_8 << 3;
                    break;
                case Unasmdef_tbl.OE_MX1:
                    p = set_reg(p, regtype + (ope >> 3 & 7));
                    regtype = Unasmstr_tbl.RSTR_16 << 3;
                    break;
                default:
                    leave(fp + 48);
                    return 0;
                }
                type = ctl & 0x1f;
                ctl >>>= 5;
                if (type != 0) {
                    st8(p, ',');
                    st8(p + 1, ' ');
                    p += 2;
                    goto1 = 1;
                    continue G1;
                }
            case 2:
                if (Integer.compareUnsigned(mnemonic, 2727 / 9) < 0) {
                    st32(r + _UNASM.mnemonic, Unasmstr_tbl.rstr + REGSTR.ope + mnemonic * 9);
                }
                st8(p, 0);
                return leave(fp + 48, ptr - org);
            }
        }
    }
}
