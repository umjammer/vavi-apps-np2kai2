// ported from np2kai: i386c/ia32/cpu.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cpu.c
 */
@SuppressWarnings("unused")
public final class Cpu {

    private Cpu() {}

    public static final int exec_1step_jmpbuf = alloc(16, 4);

    public static void exec_1step() {
        int prefix = 0;
        int op = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
        copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst, Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default, CPU_INST.SIZEOF);
        for (prefix = 0; prefix < Cpu_h.MAX_PREFIX; prefix++) {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            // prefix
            if ((ldu8(Inst_table.insttable_info + op) & 1 << 0) != 0) {
                Fn.V_(ld32(Inst_table.insttable_1byte + op * 4)).call();
                continue;
            }
            break;
        }
        if (prefix == Cpu_h.MAX_PREFIX) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // normal / rep, but not use
        if ((ldu8(Inst_table.insttable_info + op) & 1 << 1) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0) {
            Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
            return;
        }
        // rep
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) != 0) {
                if ((ldu8(Inst_table.insttable_info + op) & 1 << 7) == 0) {
                    // rep
                    for (; ; ) {
                        Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                        if (st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) == 0) {
                            break;
                        }
                        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                            break;
                        }
                    }
                } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) != 0xf2) {
                    // repe
                    for (; ; ) {
                        Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                        if (st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
                            break;
                        }
                        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                            break;
                        }
                    }
                } else {
                    // repne
                    for (; ; ) {
                        Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                        if (st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
                            break;
                        }
                        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                            break;
                        }
                    }
                }
            }
        } else {
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) != 0) {
                if ((ldu8(Inst_table.insttable_info + op) & 1 << 7) == 0) {
                    // rep
                    for (; ; ) {
                        Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                        if (st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1) == 0) {
                            break;
                        }
                        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                            break;
                        }
                    }
                } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) != 0xf2) {
                    // repe
                    for (; ; ) {
                        Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                        if (st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
                            break;
                        }
                        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                            break;
                        }
                    }
                } else {
                    // repne
                    for (; ; ) {
                        Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                        if (st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
                            break;
                        }
                        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void exec_allstep() {
        int prefix = 0;
        int op = 0;
        int func = 0;
        do {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst, Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default, CPU_INST.SIZEOF);
            for (prefix = 0; prefix < Cpu_h.MAX_PREFIX; prefix++) {
                {
                    {
                        op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                }
                // prefix
                if ((ldu8(Inst_table.insttable_info + op) & 1 << 0) != 0) {
                    // インライン命令群　関数テーブルよりも呼び出しが高速だが、多く置きすぎるとifが増えて逆に遅くなる。なので呼び出し頻度が高い物を優先して配置
                    // else if (op == 0xF3)
                    // {
                    // CPU_INST_REPUSE = 0xf3;
                    // continue;
                    // }
                    Fn.V_(ld32(Inst_table.insttable_1byte + op * 4)).call();
                    continue;
                }
                break;
            }
            if (prefix == Cpu_h.MAX_PREFIX) {
                Exception.exception(Exception_h.UD_EXCEPTION, 0);
            }
            // normal / rep, but not use
            // インライン命令群　関数テーブルよりも呼び出しが高速だが、多く置きすぎるとifが増えて逆に遅くなる。なので呼び出し頻度が高い物を優先して配置
            if ((ldu8(Inst_table.insttable_info + op) & 1 << 1) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0) {
                Fn.V_(ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call();
                continue;
            }
            // rep
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            func = ld32(Inst_table.insttable_1byte + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
                if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) != 0) {
                    if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) == 1) {
                        Fn.V_(func).call();
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
                    } else {
                        if ((ldu8(Inst_table.insttable_info + op) & 1 << 7) == 0) {
                            if (ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4) != 0) {
                                Fn.V_I(ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call(0);
                            } else {
                                // rep
                                for (; ; ) {
                                    Fn.V_(func).call();
                                    if (st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) == 0) {
                                        break;
                                    }
                                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                                        break;
                                    }
                                }
                            }
                        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) != 0xf2) {
                            if (ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4) != 0) {
                                Fn.V_I(ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call(1);
                            } else {
                                // repe
                                for (; ; ) {
                                    Fn.V_(func).call();
                                    if (st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
                                        break;
                                    }
                                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                                        break;
                                    }
                                }
                            }
                        } else {
                            if (ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4) != 0) {
                                Fn.V_I(ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call(2);
                            } else {
                                // repne
                                for (; ; ) {
                                    Fn.V_(func).call();
                                    if (st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
                                        break;
                                    }
                                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) != 0) {
                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) == 1) {
                        Fn.V_(func).call();
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1);
                    } else {
                        if ((ldu8(Inst_table.insttable_info + op) & 1 << 7) == 0) {
                            if (ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4) != 0) {
                                Fn.V_I(ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call(0);
                            } else {
                                // rep
                                for (; ; ) {
                                    Fn.V_(func).call();
                                    if (st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1) == 0) {
                                        break;
                                    }
                                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                                        break;
                                    }
                                }
                            }
                        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) != 0xf2) {
                            if (ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4) != 0) {
                                Fn.V_I(ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call(1);
                            } else {
                                // repe
                                for (; ; ) {
                                    Fn.V_(func).call();
                                    if (st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
                                        break;
                                    }
                                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                                        break;
                                    }
                                }
                            }
                        } else {
                            if (ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4) != 0) {
                                Fn.V_I(ld32(Inst_table.insttable_1byte_repfunc + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) * 1024 + op * 4)).call(2);
                            } else {
                                // repne
                                for (; ; ) {
                                    Fn.V_(func).call();
                                    if (st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1) == 0 || (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
                                        break;
                                    }
                                    if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) <= 0) {
                                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } while (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0);
    }
}
