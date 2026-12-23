// ported from np2kai: i386c/ia32/instructions/data_trans.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.i386c.Cpucore;
import vavi.apps.np2kai2.i386c.ia32.Cpu;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_io;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.Segments;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * data_trans.c
 */
@SuppressWarnings("unused")
public final class Data_trans {

    private Data_trans() {}

    public static final int fp_BSWAP_EAX = fn((Fn.V_) Data_trans::BSWAP_EAX);
    public static final int fp_BSWAP_EBP = fn((Fn.V_) Data_trans::BSWAP_EBP);
    public static final int fp_BSWAP_EBX = fn((Fn.V_) Data_trans::BSWAP_EBX);
    public static final int fp_BSWAP_ECX = fn((Fn.V_) Data_trans::BSWAP_ECX);
    public static final int fp_BSWAP_EDI = fn((Fn.V_) Data_trans::BSWAP_EDI);
    public static final int fp_BSWAP_EDX = fn((Fn.V_) Data_trans::BSWAP_EDX);
    public static final int fp_BSWAP_ESI = fn((Fn.V_) Data_trans::BSWAP_ESI);
    public static final int fp_BSWAP_ESP = fn((Fn.V_) Data_trans::BSWAP_ESP);
    public static final int fp_CBW = fn((Fn.V_) Data_trans::CBW);
    public static final int fp_CDQ = fn((Fn.V_) Data_trans::CDQ);
    public static final int fp_CMOVA_GdEd = fn((Fn.V_) Data_trans::CMOVA_GdEd);
    public static final int fp_CMOVA_GwEw = fn((Fn.V_) Data_trans::CMOVA_GwEw);
    public static final int fp_CMOVC_GdEd = fn((Fn.V_) Data_trans::CMOVC_GdEd);
    public static final int fp_CMOVC_GwEw = fn((Fn.V_) Data_trans::CMOVC_GwEw);
    public static final int fp_CMOVLE_GdEd = fn((Fn.V_) Data_trans::CMOVLE_GdEd);
    public static final int fp_CMOVLE_GwEw = fn((Fn.V_) Data_trans::CMOVLE_GwEw);
    public static final int fp_CMOVL_GdEd = fn((Fn.V_) Data_trans::CMOVL_GdEd);
    public static final int fp_CMOVL_GwEw = fn((Fn.V_) Data_trans::CMOVL_GwEw);
    public static final int fp_CMOVNA_GdEd = fn((Fn.V_) Data_trans::CMOVNA_GdEd);
    public static final int fp_CMOVNA_GwEw = fn((Fn.V_) Data_trans::CMOVNA_GwEw);
    public static final int fp_CMOVNC_GdEd = fn((Fn.V_) Data_trans::CMOVNC_GdEd);
    public static final int fp_CMOVNC_GwEw = fn((Fn.V_) Data_trans::CMOVNC_GwEw);
    public static final int fp_CMOVNLE_GdEd = fn((Fn.V_) Data_trans::CMOVNLE_GdEd);
    public static final int fp_CMOVNLE_GwEw = fn((Fn.V_) Data_trans::CMOVNLE_GwEw);
    public static final int fp_CMOVNL_GdEd = fn((Fn.V_) Data_trans::CMOVNL_GdEd);
    public static final int fp_CMOVNL_GwEw = fn((Fn.V_) Data_trans::CMOVNL_GwEw);
    public static final int fp_CMOVNO_GdEd = fn((Fn.V_) Data_trans::CMOVNO_GdEd);
    public static final int fp_CMOVNO_GwEw = fn((Fn.V_) Data_trans::CMOVNO_GwEw);
    public static final int fp_CMOVNP_GdEd = fn((Fn.V_) Data_trans::CMOVNP_GdEd);
    public static final int fp_CMOVNP_GwEw = fn((Fn.V_) Data_trans::CMOVNP_GwEw);
    public static final int fp_CMOVNS_GdEd = fn((Fn.V_) Data_trans::CMOVNS_GdEd);
    public static final int fp_CMOVNS_GwEw = fn((Fn.V_) Data_trans::CMOVNS_GwEw);
    public static final int fp_CMOVNZ_GdEd = fn((Fn.V_) Data_trans::CMOVNZ_GdEd);
    public static final int fp_CMOVNZ_GwEw = fn((Fn.V_) Data_trans::CMOVNZ_GwEw);
    public static final int fp_CMOVO_GdEd = fn((Fn.V_) Data_trans::CMOVO_GdEd);
    public static final int fp_CMOVO_GwEw = fn((Fn.V_) Data_trans::CMOVO_GwEw);
    public static final int fp_CMOVP_GdEd = fn((Fn.V_) Data_trans::CMOVP_GdEd);
    public static final int fp_CMOVP_GwEw = fn((Fn.V_) Data_trans::CMOVP_GwEw);
    public static final int fp_CMOVS_GdEd = fn((Fn.V_) Data_trans::CMOVS_GdEd);
    public static final int fp_CMOVS_GwEw = fn((Fn.V_) Data_trans::CMOVS_GwEw);
    public static final int fp_CMOVZ_GdEd = fn((Fn.V_) Data_trans::CMOVZ_GdEd);
    public static final int fp_CMOVZ_GwEw = fn((Fn.V_) Data_trans::CMOVZ_GwEw);
    public static final int fp_CMPXCHG8B = fn((Fn.V_I) Data_trans::CMPXCHG8B);
    public static final int fp_CMPXCHG_EbGb = fn((Fn.V_) Data_trans::CMPXCHG_EbGb);
    public static final int fp_CMPXCHG_EdGd = fn((Fn.V_) Data_trans::CMPXCHG_EdGd);
    public static final int fp_CMPXCHG_EwGw = fn((Fn.V_) Data_trans::CMPXCHG_EwGw);
    public static final int fp_CWD = fn((Fn.V_) Data_trans::CWD);
    public static final int fp_CWDE = fn((Fn.V_) Data_trans::CWDE);
    public static final int fp_IN_ALDX = fn((Fn.V_) Data_trans::IN_ALDX);
    public static final int fp_IN_ALIb = fn((Fn.V_) Data_trans::IN_ALIb);
    public static final int fp_IN_AXDX = fn((Fn.V_) Data_trans::IN_AXDX);
    public static final int fp_IN_AXIb = fn((Fn.V_) Data_trans::IN_AXIb);
    public static final int fp_IN_EAXDX = fn((Fn.V_) Data_trans::IN_EAXDX);
    public static final int fp_IN_EAXIb = fn((Fn.V_) Data_trans::IN_EAXIb);
    public static final int fp_MOVSX_GdEb = fn((Fn.V_) Data_trans::MOVSX_GdEb);
    public static final int fp_MOVSX_GdEw = fn((Fn.V_) Data_trans::MOVSX_GdEw);
    public static final int fp_MOVSX_GwEb = fn((Fn.V_) Data_trans::MOVSX_GwEb);
    public static final int fp_MOVSX_GwEw = fn((Fn.V_) Data_trans::MOVSX_GwEw);
    public static final int fp_MOVZX_GdEb = fn((Fn.V_) Data_trans::MOVZX_GdEb);
    public static final int fp_MOVZX_GdEw = fn((Fn.V_) Data_trans::MOVZX_GdEw);
    public static final int fp_MOVZX_GwEb = fn((Fn.V_) Data_trans::MOVZX_GwEb);
    public static final int fp_MOVZX_GwEw = fn((Fn.V_) Data_trans::MOVZX_GwEw);
    public static final int fp_MOV_AHIb = fn((Fn.V_) Data_trans::MOV_AHIb);
    public static final int fp_MOV_ALIb = fn((Fn.V_) Data_trans::MOV_ALIb);
    public static final int fp_MOV_ALOb = fn((Fn.V_) Data_trans::MOV_ALOb);
    public static final int fp_MOV_AXIw = fn((Fn.V_) Data_trans::MOV_AXIw);
    public static final int fp_MOV_AXOw = fn((Fn.V_) Data_trans::MOV_AXOw);
    public static final int fp_MOV_BHIb = fn((Fn.V_) Data_trans::MOV_BHIb);
    public static final int fp_MOV_BLIb = fn((Fn.V_) Data_trans::MOV_BLIb);
    public static final int fp_MOV_BPIw = fn((Fn.V_) Data_trans::MOV_BPIw);
    public static final int fp_MOV_BXIw = fn((Fn.V_) Data_trans::MOV_BXIw);
    public static final int fp_MOV_CHIb = fn((Fn.V_) Data_trans::MOV_CHIb);
    public static final int fp_MOV_CLIb = fn((Fn.V_) Data_trans::MOV_CLIb);
    public static final int fp_MOV_CXIw = fn((Fn.V_) Data_trans::MOV_CXIw);
    public static final int fp_MOV_DHIb = fn((Fn.V_) Data_trans::MOV_DHIb);
    public static final int fp_MOV_DIIw = fn((Fn.V_) Data_trans::MOV_DIIw);
    public static final int fp_MOV_DLIb = fn((Fn.V_) Data_trans::MOV_DLIb);
    public static final int fp_MOV_DXIw = fn((Fn.V_) Data_trans::MOV_DXIw);
    public static final int fp_MOV_EAXId = fn((Fn.V_) Data_trans::MOV_EAXId);
    public static final int fp_MOV_EAXOd = fn((Fn.V_) Data_trans::MOV_EAXOd);
    public static final int fp_MOV_EBPId = fn((Fn.V_) Data_trans::MOV_EBPId);
    public static final int fp_MOV_EBXId = fn((Fn.V_) Data_trans::MOV_EBXId);
    public static final int fp_MOV_ECXId = fn((Fn.V_) Data_trans::MOV_ECXId);
    public static final int fp_MOV_EDIId = fn((Fn.V_) Data_trans::MOV_EDIId);
    public static final int fp_MOV_EDXId = fn((Fn.V_) Data_trans::MOV_EDXId);
    public static final int fp_MOV_ESIId = fn((Fn.V_) Data_trans::MOV_ESIId);
    public static final int fp_MOV_ESPId = fn((Fn.V_) Data_trans::MOV_ESPId);
    public static final int fp_MOV_EbGb = fn((Fn.V_) Data_trans::MOV_EbGb);
    public static final int fp_MOV_EbIb = fn((Fn.V_) Data_trans::MOV_EbIb);
    public static final int fp_MOV_EdGd = fn((Fn.V_) Data_trans::MOV_EdGd);
    public static final int fp_MOV_EdId = fn((Fn.V_) Data_trans::MOV_EdId);
    public static final int fp_MOV_EdSw = fn((Fn.V_) Data_trans::MOV_EdSw);
    public static final int fp_MOV_EwGw = fn((Fn.V_) Data_trans::MOV_EwGw);
    public static final int fp_MOV_EwIw = fn((Fn.V_) Data_trans::MOV_EwIw);
    public static final int fp_MOV_EwSw = fn((Fn.V_) Data_trans::MOV_EwSw);
    public static final int fp_MOV_GbEb = fn((Fn.V_) Data_trans::MOV_GbEb);
    public static final int fp_MOV_GdEd = fn((Fn.V_) Data_trans::MOV_GdEd);
    public static final int fp_MOV_GwEw = fn((Fn.V_) Data_trans::MOV_GwEw);
    public static final int fp_MOV_ObAL = fn((Fn.V_) Data_trans::MOV_ObAL);
    public static final int fp_MOV_OdEAX = fn((Fn.V_) Data_trans::MOV_OdEAX);
    public static final int fp_MOV_OwAX = fn((Fn.V_) Data_trans::MOV_OwAX);
    public static final int fp_MOV_SIIw = fn((Fn.V_) Data_trans::MOV_SIIw);
    public static final int fp_MOV_SPIw = fn((Fn.V_) Data_trans::MOV_SPIw);
    public static final int fp_MOV_SwEw = fn((Fn.V_) Data_trans::MOV_SwEw);
    public static final int fp_OUT_DXAL = fn((Fn.V_) Data_trans::OUT_DXAL);
    public static final int fp_OUT_DXAX = fn((Fn.V_) Data_trans::OUT_DXAX);
    public static final int fp_OUT_DXEAX = fn((Fn.V_) Data_trans::OUT_DXEAX);
    public static final int fp_OUT_IbAL = fn((Fn.V_) Data_trans::OUT_IbAL);
    public static final int fp_OUT_IbAX = fn((Fn.V_) Data_trans::OUT_IbAX);
    public static final int fp_OUT_IbEAX = fn((Fn.V_) Data_trans::OUT_IbEAX);
    public static final int fp_POP16_DS = fn((Fn.V_) Data_trans::POP16_DS);
    public static final int fp_POP16_ES = fn((Fn.V_) Data_trans::POP16_ES);
    public static final int fp_POP16_FS = fn((Fn.V_) Data_trans::POP16_FS);
    public static final int fp_POP16_GS = fn((Fn.V_) Data_trans::POP16_GS);
    public static final int fp_POP16_SS = fn((Fn.V_) Data_trans::POP16_SS);
    public static final int fp_POP32_DS = fn((Fn.V_) Data_trans::POP32_DS);
    public static final int fp_POP32_ES = fn((Fn.V_) Data_trans::POP32_ES);
    public static final int fp_POP32_FS = fn((Fn.V_) Data_trans::POP32_FS);
    public static final int fp_POP32_GS = fn((Fn.V_) Data_trans::POP32_GS);
    public static final int fp_POP32_SS = fn((Fn.V_) Data_trans::POP32_SS);
    public static final int fp_POPA = fn((Fn.V_) Data_trans::POPA);
    public static final int fp_POPAD = fn((Fn.V_) Data_trans::POPAD);
    public static final int fp_POP_AX = fn((Fn.V_) Data_trans::POP_AX);
    public static final int fp_POP_BP = fn((Fn.V_) Data_trans::POP_BP);
    public static final int fp_POP_BX = fn((Fn.V_) Data_trans::POP_BX);
    public static final int fp_POP_CX = fn((Fn.V_) Data_trans::POP_CX);
    public static final int fp_POP_DI = fn((Fn.V_) Data_trans::POP_DI);
    public static final int fp_POP_DX = fn((Fn.V_) Data_trans::POP_DX);
    public static final int fp_POP_EAX = fn((Fn.V_) Data_trans::POP_EAX);
    public static final int fp_POP_EBP = fn((Fn.V_) Data_trans::POP_EBP);
    public static final int fp_POP_EBX = fn((Fn.V_) Data_trans::POP_EBX);
    public static final int fp_POP_ECX = fn((Fn.V_) Data_trans::POP_ECX);
    public static final int fp_POP_EDI = fn((Fn.V_) Data_trans::POP_EDI);
    public static final int fp_POP_EDX = fn((Fn.V_) Data_trans::POP_EDX);
    public static final int fp_POP_ESI = fn((Fn.V_) Data_trans::POP_ESI);
    public static final int fp_POP_ESP = fn((Fn.V_) Data_trans::POP_ESP);
    public static final int fp_POP_Ed = fn((Fn.V_) Data_trans::POP_Ed);
    public static final int fp_POP_Ew = fn((Fn.V_) Data_trans::POP_Ew);
    public static final int fp_POP_SI = fn((Fn.V_) Data_trans::POP_SI);
    public static final int fp_POP_SP = fn((Fn.V_) Data_trans::POP_SP);
    public static final int fp_PUSH16_CS = fn((Fn.V_) Data_trans::PUSH16_CS);
    public static final int fp_PUSH16_DS = fn((Fn.V_) Data_trans::PUSH16_DS);
    public static final int fp_PUSH16_ES = fn((Fn.V_) Data_trans::PUSH16_ES);
    public static final int fp_PUSH16_FS = fn((Fn.V_) Data_trans::PUSH16_FS);
    public static final int fp_PUSH16_GS = fn((Fn.V_) Data_trans::PUSH16_GS);
    public static final int fp_PUSH16_SS = fn((Fn.V_) Data_trans::PUSH16_SS);
    public static final int fp_PUSH32_CS = fn((Fn.V_) Data_trans::PUSH32_CS);
    public static final int fp_PUSH32_DS = fn((Fn.V_) Data_trans::PUSH32_DS);
    public static final int fp_PUSH32_ES = fn((Fn.V_) Data_trans::PUSH32_ES);
    public static final int fp_PUSH32_FS = fn((Fn.V_) Data_trans::PUSH32_FS);
    public static final int fp_PUSH32_GS = fn((Fn.V_) Data_trans::PUSH32_GS);
    public static final int fp_PUSH32_SS = fn((Fn.V_) Data_trans::PUSH32_SS);
    public static final int fp_PUSHA = fn((Fn.V_) Data_trans::PUSHA);
    public static final int fp_PUSHAD = fn((Fn.V_) Data_trans::PUSHAD);
    public static final int fp_PUSH_AX = fn((Fn.V_) Data_trans::PUSH_AX);
    public static final int fp_PUSH_BP = fn((Fn.V_) Data_trans::PUSH_BP);
    public static final int fp_PUSH_BX = fn((Fn.V_) Data_trans::PUSH_BX);
    public static final int fp_PUSH_CX = fn((Fn.V_) Data_trans::PUSH_CX);
    public static final int fp_PUSH_DI = fn((Fn.V_) Data_trans::PUSH_DI);
    public static final int fp_PUSH_DX = fn((Fn.V_) Data_trans::PUSH_DX);
    public static final int fp_PUSH_EAX = fn((Fn.V_) Data_trans::PUSH_EAX);
    public static final int fp_PUSH_EBP = fn((Fn.V_) Data_trans::PUSH_EBP);
    public static final int fp_PUSH_EBX = fn((Fn.V_) Data_trans::PUSH_EBX);
    public static final int fp_PUSH_ECX = fn((Fn.V_) Data_trans::PUSH_ECX);
    public static final int fp_PUSH_EDI = fn((Fn.V_) Data_trans::PUSH_EDI);
    public static final int fp_PUSH_EDX = fn((Fn.V_) Data_trans::PUSH_EDX);
    public static final int fp_PUSH_ESI = fn((Fn.V_) Data_trans::PUSH_ESI);
    public static final int fp_PUSH_ESP = fn((Fn.V_) Data_trans::PUSH_ESP);
    public static final int fp_PUSH_Ed = fn((Fn.V_I) Data_trans::PUSH_Ed);
    public static final int fp_PUSH_Ew = fn((Fn.V_I) Data_trans::PUSH_Ew);
    public static final int fp_PUSH_Ib = fn((Fn.V_) Data_trans::PUSH_Ib);
    public static final int fp_PUSH_Id = fn((Fn.V_) Data_trans::PUSH_Id);
    public static final int fp_PUSH_Iw = fn((Fn.V_) Data_trans::PUSH_Iw);
    public static final int fp_PUSH_SI = fn((Fn.V_) Data_trans::PUSH_SI);
    public static final int fp_PUSH_SP = fn((Fn.V_) Data_trans::PUSH_SP);
    public static final int fp_XADD1 = fn((Fn.I_II) Data_trans::XADD1);
    public static final int fp_XADD2 = fn((Fn.I_II) Data_trans::XADD2);
    public static final int fp_XADD4 = fn((Fn.I_II) Data_trans::XADD4);
    public static final int fp_XADD_EbGb = fn((Fn.V_) Data_trans::XADD_EbGb);
    public static final int fp_XADD_EdGd = fn((Fn.V_) Data_trans::XADD_EdGd);
    public static final int fp_XADD_EwGw = fn((Fn.V_) Data_trans::XADD_EwGw);
    public static final int fp_XCHG = fn((Fn.I_II) Data_trans::XCHG);
    public static final int fp_XCHG_BPAX = fn((Fn.V_) Data_trans::XCHG_BPAX);
    public static final int fp_XCHG_BXAX = fn((Fn.V_) Data_trans::XCHG_BXAX);
    public static final int fp_XCHG_CXAX = fn((Fn.V_) Data_trans::XCHG_CXAX);
    public static final int fp_XCHG_DIAX = fn((Fn.V_) Data_trans::XCHG_DIAX);
    public static final int fp_XCHG_DXAX = fn((Fn.V_) Data_trans::XCHG_DXAX);
    public static final int fp_XCHG_EBPEAX = fn((Fn.V_) Data_trans::XCHG_EBPEAX);
    public static final int fp_XCHG_EBXEAX = fn((Fn.V_) Data_trans::XCHG_EBXEAX);
    public static final int fp_XCHG_ECXEAX = fn((Fn.V_) Data_trans::XCHG_ECXEAX);
    public static final int fp_XCHG_EDIEAX = fn((Fn.V_) Data_trans::XCHG_EDIEAX);
    public static final int fp_XCHG_EDXEAX = fn((Fn.V_) Data_trans::XCHG_EDXEAX);
    public static final int fp_XCHG_ESIEAX = fn((Fn.V_) Data_trans::XCHG_ESIEAX);
    public static final int fp_XCHG_ESPEAX = fn((Fn.V_) Data_trans::XCHG_ESPEAX);
    public static final int fp_XCHG_EbGb = fn((Fn.V_) Data_trans::XCHG_EbGb);
    public static final int fp_XCHG_EdGd = fn((Fn.V_) Data_trans::XCHG_EdGd);
    public static final int fp_XCHG_EwGw = fn((Fn.V_) Data_trans::XCHG_EwGw);
    public static final int fp_XCHG_SIAX = fn((Fn.V_) Data_trans::XCHG_SIAX);
    public static final int fp_XCHG_SPAX = fn((Fn.V_) Data_trans::XCHG_SPAX);

    /**
     * MOV
     */
    public static void MOV_EbGb() {
        int op = 0;
        int src = 0;
        int madr = 0;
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            st8(ld32(Ia32.reg8_b20 + op * 4), src & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src & 0xff);
        }
    }

    public static void MOV_EwGw() {
        int op = 0;
        int src = 0;
        int madr = 0;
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            st16(ld32(Ia32.reg16_b20 + op * 4), src & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src & 0xffff);
        }
    }

    public static void MOV_EdGd() {
        int op = 0;
        int src = 0;
        int madr = 0;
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            st32(ld32(Ia32.reg32_b20 + op * 4), src);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
    }

    public static void MOV_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        st8(out, src & 0xff);
    }

    public static void MOV_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        st16(out, src & 0xffff);
    }

    public static void MOV_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        st32(out, src);
    }

    public static void MOV_EwSw() {
        int op = 0;
        int src = 0;
        int madr = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (idx < Cpu_h.CPU_SEGREG_NUM) {
            src = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + idx * 2);
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                st16(ld32(Ia32.reg16_b20 + op * 4), src & 0xffff);
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
                }
                madr = Resolve_h.calc_ea_dst(op);
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src & 0xffff);
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void MOV_EdSw() {
        int op = 0;
        int src = 0;
        int madr = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (idx < Cpu_h.CPU_SEGREG_NUM) {
            src = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + idx * 2);
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                st32(ld32(Ia32.reg32_b20 + op * 4), src);
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
                }
                madr = Resolve_h.calc_ea_dst(op);
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src & 0xffff);
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void MOV_SwEw() {
        int op = 0;
        int src = 0;
        int madr = 0;
        int idx = 0;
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
        idx = op >>> 3 & 0xff & 7;
        if ((idx != Cpu_h.CPU_CS_INDEX || ldu8(Ia32.i386cpuid + I386CPUID.allow_movCS) != 0) && idx < Cpu_h.CPU_SEGREG_NUM) {
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                madr = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            }
            Segments.load_segreg(idx, src & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + idx * 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            if (idx == Cpu_h.CPU_SS_INDEX) {
                Cpu.exec_1step();
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void MOV_ALOb() {
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            {
                madr = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                madr = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
    }

    public static void MOV_AXOw() {
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            {
                madr = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                madr = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
    }

    public static void MOV_EAXOd() {
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            {
                madr = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                madr = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
    }

    public static void MOV_ObAL() {
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            {
                madr = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                madr = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        }
        Cpu_mem.cpu_vmemorywrite_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
    }

    public static void MOV_OwAX() {
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            {
                madr = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                madr = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        }
        Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
    }

    public static void MOV_OdEAX() {
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            {
                madr = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                madr = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        }
        Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
    }

    public static void MOV_EbIb() {
        int op = 0;
        int src = 0;
        int res = 0;
        int madr = 0;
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            {
                res = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            st8(ld32(Ia32.reg8_b20 + op * 4), res & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                res = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemorywrite_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, res & 0xff);
        }
    }

    public static void MOV_EwIw() {
        int op = 0;
        int src = 0;
        int res = 0;
        int madr = 0;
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            {
                res = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            st16(ld32(Ia32.reg16_b20 + op * 4), res & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                res = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, res & 0xffff);
        }
    }

    public static void MOV_EdId() {
        int op = 0;
        int src = 0;
        int res = 0;
        int madr = 0;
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            {
                res = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            st32(ld32(Ia32.reg32_b20 + op * 4), res);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                res = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, res);
        }
    }

    public static void MOV_ALIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_CLIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_DLIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_BLIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_AHIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_CHIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.h, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_DHIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.h, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_BHIb() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_AXIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_CXIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_DXIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_BXIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_SPIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_BPIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_SIIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_DIIw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_EAXId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_ECXId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_EDXId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_EBXId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_ESPId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_EBPId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_ESIId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    public static void MOV_EDIId() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
    }

    /**
     * CMOVcc
     */
    public static void CMOVO_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVO_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
            st32(out, src);
        }
    }

    public static void CMOVNO_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNO_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0) {
            st32(out, src);
        }
    }

    public static void CMOVC_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVC_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0) {
            st32(out, src);
        }
    }

    public static void CMOVNC_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) == 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNC_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) == 0) {
            st32(out, src);
        }
    }

    public static void CMOVZ_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVZ_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
            st32(out, src);
        }
    }

    public static void CMOVNZ_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNZ_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
            st32(out, src);
        }
    }

    public static void CMOVA_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) == 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVA_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) == 0) {
            st32(out, src);
        }
    }

    public static void CMOVNA_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) != 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNA_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) != 0) {
            st32(out, src);
        }
    }

    public static void CMOVS_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) != 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVS_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) != 0) {
            st32(out, src);
        }
    }

    public static void CMOVNS_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNS_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0) {
            st32(out, src);
        }
    }

    public static void CMOVP_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) != 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVP_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) != 0) {
            st32(out, src);
        }
    }

    public static void CMOVNP_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) == 0) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNP_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) == 0) {
            st32(out, src);
        }
    }

    public static void CMOVL_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVL_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st32(out, src);
        }
    }

    public static void CMOVNL_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNL_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st32(out, src);
        }
    }

    public static void CMOVLE_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0 || ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVLE_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0 || ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st32(out, src);
        }
    }

    public static void CMOVNLE_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0 && ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st16(out, src & 0xffff);
        }
    }

    public static void CMOVNLE_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0 && ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            st32(out, src);
        }
    }

    /**
     * XCHG
     */
    public static int XCHG(int dst, int arg) {
        int src = arg;
        return src;
    }

    public static void XCHG_EbGb() {
        int out = 0;
        int src = 0;
        int op = 0;
        int madr = 0;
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
            src = ld32(Ia32.reg8_b53 + op * 4);
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            {
                int __tmp = ldu8(out);
                st8(out, ldu8(src));
                st8(src, __tmp);
            }
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            st8(src, Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XCHG, ldu8(src)) & 0xff);
        }
    }

    public static void XCHG_EwGw() {
        int out = 0;
        int src = 0;
        int op = 0;
        int madr = 0;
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
            src = ld32(Ia32.reg16_b53 + op * 4);
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            {
                int __tmp = ldu16(out);
                st16(out, ldu16(src));
                st16(src, __tmp);
            }
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            st16(src, Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XCHG, ldu16(src)) & 0xffff);
        }
    }

    public static void XCHG_EdGd() {
        int out = 0;
        int src = 0;
        int op = 0;
        int madr = 0;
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
            src = ld32(Ia32.reg32_b53 + op * 4);
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            {
                int __tmp = ld32(out);
                st32(out, ld32(src));
                st32(src, __tmp);
            }
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            st32(src, Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XCHG, ld32(src)));
        }
    }

    /**
     * void XCHG_AXAX(void) { }
     */
    public static void XCHG_CXAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    public static void XCHG_DXAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    public static void XCHG_BXAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    public static void XCHG_SPAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    public static void XCHG_BPAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    public static void XCHG_SIAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    public static void XCHG_DIAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __tmp);
        }
    }

    /**
     * void XCHG_EAXEAX(void) { }
     */
    public static void XCHG_ECXEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    public static void XCHG_EDXEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    public static void XCHG_EBXEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    public static void XCHG_ESPEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    public static void XCHG_EBPEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    public static void XCHG_ESIEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    public static void XCHG_EDIEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __tmp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __tmp);
        }
    }

    /**
     * BSWAP
     */
    public static int BSWAP_DWORD(int val) {
        int v = 0;
        v = (val & 0x000000ff) << 24;
        v |= (val & 0x0000ff00) << 8;
        v |= (val & 0x00ff0000) >> 8;
        v |= (val & 0xff000000) >>> 24;
        return v;
    }

    public static void BSWAP_EAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d)));
    }

    public static void BSWAP_ECX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d)));
    }

    public static void BSWAP_EDX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d)));
    }

    public static void BSWAP_EBX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d)));
    }

    public static void BSWAP_ESP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
    }

    public static void BSWAP_EBP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d)));
    }

    public static void BSWAP_ESI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d)));
    }

    public static void BSWAP_EDI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, BSWAP_DWORD(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d)));
    }

    /**
     * XADD
     */
    public static int XADD1(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        return res;
    }

    public static int XADD2(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        return res;
    }

    public static int XADD4(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(res, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        return res;
    }

    public static void XADD_EbGb() {
        int out = 0;
        int src = 0;
        int op = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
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
            src = ld32(Ia32.reg8_b53 + op * 4);
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                res = ldu8(src) + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ ldu8(src)) & (res ^ dst) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ ldu8(src)) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
            }
            st8(src, dst & 0xff);
            st8(out, res & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            st8(src, Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XADD1, ldu8(src)) & 0xff);
        }
    }

    public static void XADD_EwGw() {
        int out = 0;
        int src = 0;
        int op = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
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
            src = ld32(Ia32.reg16_b53 + op * 4);
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                res = ldu16(src) + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ ldu16(src)) & (res ^ dst) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ ldu16(src)) & 1 << 4);
                if ((res & 0xffff0000) != 0) {
                    res &= 0x0000ffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
            }
            st16(src, dst & 0xffff);
            st16(out, res & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            st16(src, Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XADD2, ldu16(src)) & 0xffff);
        }
    }

    public static void XADD_EdGd() {
        int out = 0;
        int src = 0;
        int op = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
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
            src = ld32(Ia32.reg32_b53 + op * 4);
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                res = ld32(src) + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ ld32(src)) & (res ^ dst) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ ld32(src)) & 1 << 4);
                if (Integer.compareUnsigned(res, ld32(src)) < 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                if (res == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((res & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
            }
            st32(src, dst);
            st32(out, res);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            st32(src, Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XADD4, ld32(src)));
        }
    }

    /**
     * CMPXCHG
     */
    public static void CMPXCHG_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int al = 0;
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        al = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            if (al == dst) {
                st8(out, src & 0xff);
            } else {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, dst & 0xff);
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            if (al == dst) {
                Cpu_mem.cpu_vmemorywrite_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src & 0xff);
            } else {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, dst & 0xff);
            }
        }
        {
            tmp = al - dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (al ^ tmp) & (al ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (tmp ^ al ^ dst) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (tmp & 0x1ff)));
        }
    }

    public static void CMPXCHG_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int ax = 0;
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        ax = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            if (ax == dst) {
                st16(out, src & 0xffff);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, dst & 0xffff);
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            if (ax == dst) {
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src & 0xffff);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, dst & 0xffff);
            }
        }
        {
            tmp = ax - dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (ax ^ tmp) & (ax ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (tmp ^ ax ^ dst) & 1 << 4);
            if ((tmp & 0xffff0000) != 0) {
                tmp &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (tmp & 0xffff)));
        }
    }

    public static void CMPXCHG_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int eax = 0;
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        eax = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            if (eax == dst) {
                st32(out, src);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, dst);
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            if (eax == dst) {
                Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, dst);
            }
        }
        {
            tmp = eax - dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (eax ^ tmp) & (eax ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (tmp ^ eax ^ dst) & 1 << 4);
            if (Integer.compareUnsigned(eax, dst) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (tmp == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((tmp & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (tmp & 0xff)) & 1 << 2);
        }
    }

    public static void CMPXCHG8B(int op) {
        int madr = 0;
        int dst_l = 0;
        int dst_h = 0;
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            madr = Resolve_h.calc_ea_dst(op);
            dst_l = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            dst_h = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) == dst_h && ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) == dst_l) {
                Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d));
                Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, dst_h);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, dst_l);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    /**
     * PUSH
     */
    public static void PUSH_AX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_CX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_DX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_BX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_SP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, __sp);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, __sp);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_BP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_SI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_DI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_EAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_ECX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_EDX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_EBX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_ESP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            int __esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, __esp);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, __esp);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_EBP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_ESI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_EDI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_Ew(int op) {
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            dst = ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, dst & 0xffff);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, dst & 0xffff);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_Ed(int op) {
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            dst = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, dst);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, dst);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH_Ib() {
        int val = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            val = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, val & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, val & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
            } else {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, val);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, val);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
            }
        }
    }

    public static void PUSH_Iw() {
        int val = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            val = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, val);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, val);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH_Id() {
        int val = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            val = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, val);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, val);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH16_ES() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH16_CS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH16_SS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH16_DS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH16_FS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH16_GS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
    }

    public static void PUSH32_ES() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH32_CS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH32_SS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH32_DS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH32_FS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    public static void PUSH32_GS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
    }

    /**
     * POP
     */
    public static void POP_AX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_CX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_DX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_BX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_SP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            int __sp = 0;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                __sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            } else {
                __sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, __sp));
        }
    }

    public static void POP_BP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_SI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_DI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
    }

    public static void POP_EAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_ECX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_EDX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_EBX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_ESP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            int __esp = 0;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                __esp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            } else {
                __esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, __esp));
        }
    }

    public static void POP_EBP() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_ESI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_EDI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
    }

    public static void POP_Ew() {
        int op = 0;
        int madr = 0;
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st16(ld32(Ia32.reg16_b20 + op * 4), src);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP_Ew_G5(int op) {
        int madr = 0;
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st16(ld32(Ia32.reg16_b20 + op * 4), src);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP_Ed() {
        int op = 0;
        int madr = 0;
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(ld32(Ia32.reg32_b20 + op * 4), src);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP_Ed_G5(int op) {
        int src = 0;
        int madr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(ld32(Ia32.reg32_b20 + op * 4), src);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP16_ES() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_ES_INDEX, src, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP32_ES() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_ES_INDEX, src & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP16_SS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_SS_INDEX, src, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        Cpu.exec_1step();
    }

    public static void POP32_SS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_SS_INDEX, src & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        Cpu.exec_1step();
    }

    public static void POP16_DS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_DS_INDEX, src, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP32_DS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_DS_INDEX, src & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP16_FS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_FS_INDEX, src, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP32_FS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_FS_INDEX, src & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP16_GS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_GS_INDEX, src, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POP32_GS() {
        int src = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    src = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        Segments.load_segreg(Cpu_h.CPU_GS_INDEX, src & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    /**
     * PUSHA/POPA
     */
    public static void PUSHA() {
        int sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, sp);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
        } else {
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, sp);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void PUSHAD() {
        int esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, esp);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
        } else {
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, esp);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
            {
                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void POPA() {
        int ax = 0;
        int cx = 0;
        int dx = 0;
        int bx = 0;
        int bp = 0;
        int si = 0;
        int di = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 19);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            {
                di = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
            {
                si = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
            {
                bp = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            {
                bx = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
            {
                dx = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
            {
                cx = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
            {
                ax = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
            }
        } else {
            {
                di = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
            {
                si = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
            {
                bp = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            {
                bx = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
            {
                dx = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
            {
                cx = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
            {
                ax = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, ax);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, cx);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, dx);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, bx);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, bp);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, si);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, di);
    }

    public static void POPAD() {
        int eax = 0;
        int ecx = 0;
        int edx = 0;
        int ebx = 0;
        int ebp = 0;
        int esi = 0;
        int edi = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 19);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            {
                edi = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
            {
                esi = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
            {
                ebp = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            {
                ebx = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
            {
                edx = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
            {
                ecx = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
            {
                eax = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
            }
        } else {
            {
                edi = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
            {
                esi = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
            {
                ebp = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            {
                ebx = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
            {
                edx = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
            {
                ecx = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
            {
                eax = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, eax);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ecx);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, edx);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ebx);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, ebp);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, esi);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, edi);
    }

    /**
     * in port
     */
    public static void IN_ALDX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 12);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, Cpu_io.cpu_in(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
    }

    public static void IN_AXDX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 12);
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Cpu_io.cpu_in_w(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
    }

    public static void IN_EAXDX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 12);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, Cpu_io.cpu_in_d(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
    }

    public static void IN_ALIb() {
        int port = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 12);
        }
        {
            port = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, Cpu_io.cpu_in(port));
    }

    public static void IN_AXIb() {
        int port = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 12);
        }
        {
            port = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Cpu_io.cpu_in_w(port));
    }

    public static void IN_EAXIb() {
        int port = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 12);
        }
        {
            port = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, Cpu_io.cpu_in_d(port));
    }

    /**
     * out port
     */
    public static void OUT_DXAL() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 10);
        }
        Cpu_io.cpu_out(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
    }

    public static void OUT_DXAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 10);
        }
        Cpu_io.cpu_out_w(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
    }

    public static void OUT_DXEAX() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 10);
        }
        Cpu_io.cpu_out_d(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
    }

    public static void OUT_IbAL() {
        int port = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 10);
        }
        {
            port = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        Cpu_io.cpu_out(port, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
    }

    public static void OUT_IbAX() {
        int port = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 10);
        }
        {
            port = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        Cpu_io.cpu_out_w(port, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
    }

    public static void OUT_IbEAX() {
        int port = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 10);
        }
        {
            port = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        Cpu_io.cpu_out_d(port, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
    }

    /**
     * convert
     */
    public static void CWD() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) & 0x8000) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, 0xffff);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, 0);
        }
    }

    public static void CDQ() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & 0x80000000) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 0xffffffff);
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 0);
        }
    }

    public static void CBW() {
        int tmp = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        tmp = (byte) ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0xffff;
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, tmp);
    }

    public static void CWDE() {
        int tmp = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        tmp = (short) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, tmp);
    }

    /**
     * MOVSx
     */
    public static void MOVSX_GwEb() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        st16(out, (byte) src & 0xffff);
    }

    public static void MOVSX_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        st16(out, src & 0xffff);
    }

    public static void MOVSX_GdEb() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        st32(out, (byte) src);
    }

    public static void MOVSX_GdEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        st32(out, (short) src);
    }

    /**
     * MOVZx
     */
    public static void MOVZX_GwEb() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        st16(out, src & 0xff);
    }

    public static void MOVZX_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        st16(out, src & 0xffff);
    }

    public static void MOVZX_GdEb() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        st32(out, src & 0xff);
    }

    public static void MOVZX_GdEw() {
        int out = 0;
        int op = 0;
        int src = 0;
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
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        st32(out, src & 0xffff);
    }
}
