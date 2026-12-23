// ported from np2kai: i386c/ia32/disasm.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.struct.disasm_context_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * disasm.c
 */
@SuppressWarnings("unused")
public final class Disasm {

    private Disasm() {}

    /**
     * opcode strings
     */
    public static final int opcode_1byte = alloc(2048, 4);
    public static final int opcode_2byte = alloc(2048, 4);
    public static final int opcode_0x8x = alloc(128, 4);
    public static final int opcode_shift = alloc(128, 4);
    public static final int opcode_0xf6 = alloc(128, 4);
    public static final int opcode_0xfe = alloc(128, 4);
    public static final int opcode2_g6 = alloc(32, 4);
    public static final int opcode2_g7 = alloc(32, 4);
    public static final int opcode2_g8 = alloc(32, 4);
    public static final int opcode2_g9 = alloc(32, 4);
    public static final int cpu_disasm2str_output = alloc(2048, 4);

    static final int s_0 = cstr("addb");
    static final int s_1 = cstr("addw");
    static final int s_2 = cstr("push");
    static final int s_3 = cstr("pop");
    static final int s_4 = cstr("orb");
    static final int s_5 = cstr("orw");
    static final int s_6 = cstr("adcb");
    static final int s_7 = cstr("adcw");
    static final int s_8 = cstr("sbbb");
    static final int s_9 = cstr("sbbw");
    static final int s_10 = cstr("andb");
    static final int s_11 = cstr("andw");
    static final int s_12 = cstr("daa");
    static final int s_13 = cstr("subb");
    static final int s_14 = cstr("subw");
    static final int s_15 = cstr("das");
    static final int s_16 = cstr("xorb");
    static final int s_17 = cstr("xorw");
    static final int s_18 = cstr("aaa");
    static final int s_19 = cstr("cmpb");
    static final int s_20 = cstr("cmpw");
    static final int s_21 = cstr("aas");
    static final int s_22 = cstr("incw");
    static final int s_23 = cstr("decw");
    static final int s_24 = cstr("pusha");
    static final int s_25 = cstr("popa");
    static final int s_26 = cstr("bound");
    static final int s_27 = cstr("arpl");
    static final int s_28 = cstr("imul");
    static final int s_29 = cstr("insb");
    static final int s_30 = cstr("insw");
    static final int s_31 = cstr("outsb");
    static final int s_32 = cstr("outsw");
    static final int s_33 = cstr("jo");
    static final int s_34 = cstr("jno");
    static final int s_35 = cstr("jc");
    static final int s_36 = cstr("jnc");
    static final int s_37 = cstr("jz");
    static final int s_38 = cstr("jnz");
    static final int s_39 = cstr("jna");
    static final int s_40 = cstr("ja");
    static final int s_41 = cstr("js");
    static final int s_42 = cstr("jns");
    static final int s_43 = cstr("jp");
    static final int s_44 = cstr("jnp");
    static final int s_45 = cstr("jl");
    static final int s_46 = cstr("jnl");
    static final int s_47 = cstr("jle");
    static final int s_48 = cstr("jnle");
    static final int s_49 = cstr("testb");
    static final int s_50 = cstr("testw");
    static final int s_51 = cstr("xchgb");
    static final int s_52 = cstr("xchgw");
    static final int s_53 = cstr("movb");
    static final int s_54 = cstr("movw");
    static final int s_55 = cstr("lea");
    static final int s_56 = cstr("nop");
    static final int s_57 = cstr("cbw");
    static final int s_58 = cstr("cwd");
    static final int s_59 = cstr("callf");
    static final int s_60 = cstr("fwait");
    static final int s_61 = cstr("pushf");
    static final int s_62 = cstr("popf");
    static final int s_63 = cstr("sahf");
    static final int s_64 = cstr("lahf");
    static final int s_65 = cstr("movsb");
    static final int s_66 = cstr("movsw");
    static final int s_67 = cstr("cmpsb");
    static final int s_68 = cstr("cmpsw");
    static final int s_69 = cstr("stosb");
    static final int s_70 = cstr("stosw");
    static final int s_71 = cstr("lodsb");
    static final int s_72 = cstr("lodsw");
    static final int s_73 = cstr("scasb");
    static final int s_74 = cstr("scasw");
    static final int s_75 = cstr("ret");
    static final int s_76 = cstr("les");
    static final int s_77 = cstr("lds");
    static final int s_78 = cstr("enter");
    static final int s_79 = cstr("leave");
    static final int s_80 = cstr("retf");
    static final int s_81 = cstr("int3");
    static final int s_82 = cstr("int");
    static final int s_83 = cstr("into");
    static final int s_84 = cstr("iret");
    static final int s_85 = cstr("aam");
    static final int s_86 = cstr("aad");
    static final int s_87 = cstr("salc");
    static final int s_88 = cstr("xlat");
    static final int s_89 = cstr("esc0");
    static final int s_90 = cstr("esc1");
    static final int s_91 = cstr("esc2");
    static final int s_92 = cstr("esc3");
    static final int s_93 = cstr("esc4");
    static final int s_94 = cstr("esc5");
    static final int s_95 = cstr("esc6");
    static final int s_96 = cstr("esc7");
    static final int s_97 = cstr("loopne");
    static final int s_98 = cstr("loope");
    static final int s_99 = cstr("loop");
    static final int s_100 = cstr("jcxz");
    static final int s_101 = cstr("inb");
    static final int s_102 = cstr("inw");
    static final int s_103 = cstr("outb");
    static final int s_104 = cstr("outw");
    static final int s_105 = cstr("call");
    static final int s_106 = cstr("jmp");
    static final int s_107 = cstr("jmpf");
    static final int s_108 = cstr("lock:");
    static final int s_109 = cstr("int1");
    static final int s_110 = cstr("repne");
    static final int s_111 = cstr("repe");
    static final int s_112 = cstr("hlt");
    static final int s_113 = cstr("cmc");
    static final int s_114 = cstr("clc");
    static final int s_115 = cstr("stc");
    static final int s_116 = cstr("cli");
    static final int s_117 = cstr("sti");
    static final int s_118 = cstr("cld");
    static final int s_119 = cstr("std");
    static final int s_120 = cstr("addl");
    static final int s_121 = cstr("pushl");
    static final int s_122 = cstr("popl");
    static final int s_123 = cstr("orl");
    static final int s_124 = cstr("adcl");
    static final int s_125 = cstr("sbbl");
    static final int s_126 = cstr("andl");
    static final int s_127 = cstr("subl");
    static final int s_128 = cstr("xorl");
    static final int s_129 = cstr("cmpl");
    static final int s_130 = cstr("incl");
    static final int s_131 = cstr("decl");
    static final int s_132 = cstr("pushad");
    static final int s_133 = cstr("popad");
    static final int s_134 = cstr("insl");
    static final int s_135 = cstr("outsl");
    static final int s_136 = cstr("testl");
    static final int s_137 = cstr("xchgl");
    static final int s_138 = cstr("movl");
    static final int s_139 = cstr("cwde");
    static final int s_140 = cstr("cdq");
    static final int s_141 = cstr("callfl");
    static final int s_142 = cstr("pushfd");
    static final int s_143 = cstr("popfd");
    static final int s_144 = cstr("movsd");
    static final int s_145 = cstr("cmpsd");
    static final int s_146 = cstr("stosd");
    static final int s_147 = cstr("lodsd");
    static final int s_148 = cstr("scasd");
    static final int s_149 = cstr("iretd");
    static final int s_150 = cstr("jecxz");
    static final int s_151 = cstr("inl");
    static final int s_152 = cstr("outl");
    static final int s_153 = cstr("lar");
    static final int s_154 = cstr("lsl");
    static final int s_155 = cstr("loadall");
    static final int s_156 = cstr("clts");
    static final int s_157 = cstr("invd");
    static final int s_158 = cstr("wbinvd");
    static final int s_159 = cstr("UD2");
    static final int s_160 = cstr("prefetch");
    static final int s_161 = cstr("femms");
    static final int s_162 = cstr("wrmsr");
    static final int s_163 = cstr("rdtsc");
    static final int s_164 = cstr("rdmsr");
    static final int s_165 = cstr("rdpmc");
    static final int s_166 = cstr("cmovo");
    static final int s_167 = cstr("cmovno");
    static final int s_168 = cstr("cmovc");
    static final int s_169 = cstr("cmovnc");
    static final int s_170 = cstr("cmovz");
    static final int s_171 = cstr("cmovnz");
    static final int s_172 = cstr("cmovna");
    static final int s_173 = cstr("cmova");
    static final int s_174 = cstr("cmovs");
    static final int s_175 = cstr("cmovns");
    static final int s_176 = cstr("cmovp");
    static final int s_177 = cstr("cmovnp");
    static final int s_178 = cstr("cmovl");
    static final int s_179 = cstr("cmovnl");
    static final int s_180 = cstr("cmovle");
    static final int s_181 = cstr("cmovnle");
    static final int s_182 = cstr("PUNPCKLBW");
    static final int s_183 = cstr("PUNPCKLWD");
    static final int s_184 = cstr("PUNPCKLDQ");
    static final int s_185 = cstr("PACKSSWB");
    static final int s_186 = cstr("PCMPGTB");
    static final int s_187 = cstr("PCMPGTW");
    static final int s_188 = cstr("PCMPGTD");
    static final int s_189 = cstr("PACKUSWB");
    static final int s_190 = cstr("PUNPCKHBW");
    static final int s_191 = cstr("PUNPCKHWD");
    static final int s_192 = cstr("PUNPCKHDQ");
    static final int s_193 = cstr("PACKSSDW");
    static final int s_194 = cstr("MOVD");
    static final int s_195 = cstr("MOVQ");
    static final int s_196 = cstr("PSxxW");
    static final int s_197 = cstr("PSxxD");
    static final int s_198 = cstr("PSxxQ");
    static final int s_199 = cstr("PCMPEQB");
    static final int s_200 = cstr("PCMPEQW");
    static final int s_201 = cstr("PCMPEQD");
    static final int s_202 = cstr("EMMS");
    static final int s_203 = cstr("seto");
    static final int s_204 = cstr("setno");
    static final int s_205 = cstr("setc");
    static final int s_206 = cstr("setnc");
    static final int s_207 = cstr("setz");
    static final int s_208 = cstr("setnz");
    static final int s_209 = cstr("setna");
    static final int s_210 = cstr("seta");
    static final int s_211 = cstr("sets");
    static final int s_212 = cstr("setns");
    static final int s_213 = cstr("setp");
    static final int s_214 = cstr("setnp");
    static final int s_215 = cstr("setl");
    static final int s_216 = cstr("setnl");
    static final int s_217 = cstr("setle");
    static final int s_218 = cstr("setnle");
    static final int s_219 = cstr("cpuid");
    static final int s_220 = cstr("bt");
    static final int s_221 = cstr("shldb");
    static final int s_222 = cstr("shldw");
    static final int s_223 = cstr("cmpxchgb");
    static final int s_224 = cstr("cmpxchgw");
    static final int s_225 = cstr("rsm");
    static final int s_226 = cstr("bts");
    static final int s_227 = cstr("shrdb");
    static final int s_228 = cstr("shrdw");
    static final int s_229 = cstr("lss");
    static final int s_230 = cstr("btr");
    static final int s_231 = cstr("lfs");
    static final int s_232 = cstr("lgs");
    static final int s_233 = cstr("movzb");
    static final int s_234 = cstr("movzw");
    static final int s_235 = cstr("btc");
    static final int s_236 = cstr("bsf");
    static final int s_237 = cstr("bsr");
    static final int s_238 = cstr("xaddb");
    static final int s_239 = cstr("xaddw");
    static final int s_240 = cstr("bswap");
    static final int s_241 = cstr("PSRLW");
    static final int s_242 = cstr("PSRLD");
    static final int s_243 = cstr("PSRLQ");
    static final int s_244 = cstr("PMULLW");
    static final int s_245 = cstr("PSUBUSB");
    static final int s_246 = cstr("PSUBUSW");
    static final int s_247 = cstr("PAND");
    static final int s_248 = cstr("PADDUSB");
    static final int s_249 = cstr("PADDUSW");
    static final int s_250 = cstr("PANDN");
    static final int s_251 = cstr("PSRAW");
    static final int s_252 = cstr("PSRAD");
    static final int s_253 = cstr("PMULHUW");
    static final int s_254 = cstr("PMULHW");
    static final int s_255 = cstr("PSUBSB");
    static final int s_256 = cstr("PSUBSW");
    static final int s_257 = cstr("POR");
    static final int s_258 = cstr("PADDSB");
    static final int s_259 = cstr("PADDSW");
    static final int s_260 = cstr("PXOR");
    static final int s_261 = cstr("PSLLW");
    static final int s_262 = cstr("PSLLD");
    static final int s_263 = cstr("PSLLQ");
    static final int s_264 = cstr("PMADDWD");
    static final int s_265 = cstr("PSUBB");
    static final int s_266 = cstr("PSUBW");
    static final int s_267 = cstr("PSUBD");
    static final int s_268 = cstr("PADDB");
    static final int s_269 = cstr("PADDW");
    static final int s_270 = cstr("PADDD");
    static final int s_271 = cstr("shldl");
    static final int s_272 = cstr("cmpxchgl");
    static final int s_273 = cstr("shrdl");
    static final int s_274 = cstr("cmpxchgd");
    static final int s_275 = cstr("movzbl");
    static final int s_276 = cstr("movzwl");
    static final int s_277 = cstr("movsbl");
    static final int s_278 = cstr("movswl");
    static final int s_279 = cstr("xaddl");
    static final int s_280 = cstr("bswapl");
    static final int s_281 = cstr("rolb");
    static final int s_282 = cstr("rorb");
    static final int s_283 = cstr("rclb");
    static final int s_284 = cstr("rcrb");
    static final int s_285 = cstr("shlb");
    static final int s_286 = cstr("shrb");
    static final int s_287 = cstr("sarb");
    static final int s_288 = cstr("rolw");
    static final int s_289 = cstr("rorw");
    static final int s_290 = cstr("rclw");
    static final int s_291 = cstr("rcrw");
    static final int s_292 = cstr("shlw");
    static final int s_293 = cstr("shrw");
    static final int s_294 = cstr("sarw");
    static final int s_295 = cstr("roll");
    static final int s_296 = cstr("rorl");
    static final int s_297 = cstr("rcll");
    static final int s_298 = cstr("rcrl");
    static final int s_299 = cstr("shll");
    static final int s_300 = cstr("shrl");
    static final int s_301 = cstr("sarl");
    static final int s_302 = cstr("notb");
    static final int s_303 = cstr("negb");
    static final int s_304 = cstr("mul");
    static final int s_305 = cstr("div");
    static final int s_306 = cstr("idiv");
    static final int s_307 = cstr("notw");
    static final int s_308 = cstr("negw");
    static final int s_309 = cstr("mulw");
    static final int s_310 = cstr("imulw");
    static final int s_311 = cstr("divw");
    static final int s_312 = cstr("idivw");
    static final int s_313 = cstr("notl");
    static final int s_314 = cstr("negl");
    static final int s_315 = cstr("mull");
    static final int s_316 = cstr("imull");
    static final int s_317 = cstr("divl");
    static final int s_318 = cstr("idivl");
    static final int s_319 = cstr("incb");
    static final int s_320 = cstr("decb");
    static final int s_321 = cstr("sldt");
    static final int s_322 = cstr("str");
    static final int s_323 = cstr("lldt");
    static final int s_324 = cstr("ltr");
    static final int s_325 = cstr("verr");
    static final int s_326 = cstr("verw");
    static final int s_327 = cstr("sgdt");
    static final int s_328 = cstr("sidt");
    static final int s_329 = cstr("lgdt");
    static final int s_330 = cstr("lidt");
    static final int s_331 = cstr("smsw");
    static final int s_332 = cstr("lmsw");
    static final int s_333 = cstr("invlpg");
    static final int s_334 = cstr("cmpxchg8b");
    static final int s_335 = cstr(" ");
    static final int s_336 = cstr("%02x ");
    static final int s_337 = cstr("   ");
    static final int s_338 = cstr("%04x:%08x: %s%s");
    static final int s_339 = cstr("\n             : %s");

    /** initial values of the static data */
    public static void init_() {
        init32(opcode_1byte,
                s_0, s_1, s_0, s_1, s_0, s_1, s_2, s_3, s_4, s_5, s_4, s_5, s_4, s_5, s_2, 0,
                s_6, s_7, s_6, s_7, s_6, s_7, s_2, s_3, s_8, s_9, s_8, s_9, s_8, s_9, s_2, s_3,
                s_10, s_11, s_10, s_11, s_10, s_11, 0, s_12, s_13, s_14, s_13, s_14, s_13, s_14, 0, s_15,
                s_16, s_17, s_16, s_17, s_16, s_17, 0, s_18, s_19, s_20, s_19, s_20, s_19, s_20, 0, s_21,
                s_22, s_22, s_22, s_22, s_22, s_22, s_22, s_22, s_23, s_23, s_23, s_23, s_23, s_23, s_23, s_23,
                s_2, s_2, s_2, s_2, s_2, s_2, s_2, s_2, s_3, s_3, s_3, s_3, s_3, s_3, s_3, s_3,
                s_24, s_25, s_26, s_27, 0, 0, 0, 0, s_2, s_28, s_2, s_28, s_29, s_30, s_31, s_32,
                s_33, s_34, s_35, s_36, s_37, s_38, s_39, s_40, s_41, s_42, s_43, s_44, s_45, s_46, s_47, s_48,
                0, 0, 0, 0, s_49, s_50, s_51, s_52, s_53, s_54, s_53, s_54, s_54, s_55, s_54, s_3,
                s_56, s_52, s_52, s_52, s_52, s_52, s_52, s_52, s_57, s_58, s_59, s_60, s_61, s_62, s_63, s_64,
                s_53, s_54, s_53, s_54, s_65, s_66, s_67, s_68, s_49, s_50, s_69, s_70, s_71, s_72, s_73, s_74,
                s_53, s_53, s_53, s_53, s_53, s_53, s_53, s_53, s_54, s_54, s_54, s_54, s_54, s_54, s_54, s_54,
                0, 0, s_75, s_75, s_76, s_77, s_53, s_54, s_78, s_79, s_80, s_80, s_81, s_82, s_83, s_84,
                0, 0, 0, 0, s_85, s_86, s_87, s_88, s_89, s_90, s_91, s_92, s_93, s_94, s_95, s_96,
                s_97, s_98, s_99, s_100, s_101, s_102, s_103, s_104, s_105, s_106, s_107, s_106, s_101, s_102, s_103, s_104,
                s_108, s_109, s_110, s_111, s_112, s_113, 0, 0, s_114, s_115, s_116, s_117, s_118, s_119);
        init32(opcode_1byte + 1024,
                s_0, s_120, s_0, s_120, s_0, s_120, s_121, s_122, s_4, s_123, s_4, s_123, s_4, s_123, s_121, 0,
                s_6, s_124, s_6, s_124, s_6, s_124, s_121, s_122, s_8, s_125, s_8, s_125, s_8, s_125, s_121, s_122,
                s_10, s_126, s_10, s_126, s_10, s_126, 0, s_12, s_13, s_127, s_13, s_127, s_13, s_127, 0, s_15,
                s_16, s_128, s_16, s_128, s_16, s_128, 0, s_18, s_19, s_129, s_19, s_129, s_19, s_129, 0, s_21,
                s_130, s_130, s_130, s_130, s_130, s_130, s_130, s_130, s_131, s_131, s_131, s_131, s_131, s_131, s_131, s_131,
                s_121, s_121, s_121, s_121, s_121, s_121, s_121, s_121, s_122, s_122, s_122, s_122, s_122, s_122, s_122, s_3,
                s_132, s_133, s_26, s_27, 0, 0, 0, 0, s_121, s_28, s_121, s_28, s_29, s_134, s_31, s_135,
                s_33, s_34, s_35, s_36, s_37, s_38, s_39, s_40, s_41, s_42, s_43, s_44, s_45, s_46, s_47, s_48,
                0, 0, 0, 0, s_49, s_136, s_51, s_137, s_53, s_138, s_53, s_138, s_138, s_55, s_138, s_122,
                s_56, s_137, s_137, s_137, s_137, s_137, s_137, s_137, s_139, s_140, s_141, s_60, s_142, s_143, s_63, s_64,
                s_53, s_138, s_53, s_138, s_65, s_144, s_67, s_145, s_49, s_136, s_69, s_146, s_71, s_147, s_73, s_148,
                s_53, s_53, s_53, s_53, s_53, s_53, s_53, s_53, s_138, s_138, s_138, s_138, s_138, s_138, s_138, s_138,
                0, 0, s_75, s_75, s_76, s_77, s_53, s_138, s_78, s_79, s_80, s_80, s_81, s_82, s_83, s_149,
                0, 0, 0, 0, s_85, s_86, s_87, s_88, s_89, s_90, s_91, s_92, s_93, s_94, s_95, s_96,
                s_97, s_98, s_99, s_150, s_101, s_151, s_103, s_152, s_105, s_106, s_107, s_106, s_101, s_151, s_103, s_152,
                s_108, s_109, s_110, s_111, s_112, s_113, 0, 0, s_114, s_115, s_116, s_117, s_118, s_119);
        init32(opcode_2byte,
                0, 0, s_153, s_154, 0, s_155, s_156, 0, s_157, s_158, 0, s_159, 0, s_160, s_161, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_138, s_138, s_138, s_138, s_138, 0, s_138, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_162, s_163, s_164, s_165, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_166, s_167, s_168, s_169, s_170, s_171, s_172, s_173, s_174, s_175, s_176, s_177, s_178, s_179, s_180, s_181,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_182, s_183, s_184, s_185, s_186, s_187, s_188, s_189, s_190, s_191, s_192, s_193, 0, 0, s_194, s_195,
                0, s_196, s_197, s_198, s_199, s_200, s_201, s_202, 0, 0, 0, 0, 0, 0, s_194, s_195,
                s_33, s_34, s_35, s_36, s_37, s_38, s_39, s_40, s_41, s_42, s_43, s_44, s_45, s_46, s_47, s_48,
                s_203, s_204, s_205, s_206, s_207, s_208, s_209, s_210, s_211, s_212, s_213, s_214, s_215, s_216, s_217, s_218,
                s_2, s_3, s_219, s_220, s_221, s_222, s_223, s_224, s_2, s_3, s_225, s_226, s_227, s_228, 0, s_28,
                s_223, s_224, s_229, s_230, s_231, s_232, s_233, s_234, 0, s_159, 0, s_235, s_236, s_237, s_65, s_66,
                s_238, s_239, 0, 0, 0, 0, 0, 0, s_240, s_240, s_240, s_240, s_240, s_240, s_240, s_240,
                0, s_241, s_242, s_243, 0, s_244, 0, 0, s_245, s_246, 0, s_247, s_248, s_249, 0, s_250,
                0, s_251, s_252, 0, s_253, s_254, 0, 0, s_255, s_256, 0, s_257, s_258, s_259, 0, s_260,
                0, s_261, s_262, s_263, 0, s_264, 0, 0, s_265, s_266, s_267, 0, s_268, s_269, s_270);
        init32(opcode_2byte + 1024,
                0, 0, s_153, s_154, 0, s_155, s_156, 0, s_157, s_158, 0, s_159, 0, s_160, s_161, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_138, s_138, s_138, s_138, s_138, 0, s_138, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_162, s_163, s_164, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_166, s_167, s_168, s_169, s_170, s_171, s_172, s_173, s_174, s_175, s_176, s_177, s_178, s_179, s_180, s_181,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                s_182, s_183, s_184, s_185, s_186, s_187, s_188, s_189, s_190, s_191, s_192, s_193, 0, 0, s_194, s_195,
                0, s_196, s_197, s_198, s_199, s_200, s_201, s_202, 0, 0, 0, 0, 0, 0, s_194, s_195,
                s_33, s_34, s_35, s_36, s_37, s_38, s_39, s_40, s_41, s_42, s_43, s_44, s_45, s_46, s_47, s_48,
                s_203, s_204, s_205, s_206, s_207, s_208, s_209, s_210, s_211, s_212, s_213, s_214, s_215, s_216, s_217, s_218,
                s_2, s_3, s_219, s_220, s_221, s_271, s_223, s_272, s_2, s_3, s_225, s_226, s_227, s_273, 0, s_28,
                s_223, s_274, s_229, s_230, s_231, s_232, s_275, s_276, 0, s_159, 0, s_235, s_236, s_237, s_277, s_278,
                s_238, s_279, 0, 0, 0, 0, 0, 0, s_280, s_280, s_280, s_280, s_280, s_280, s_280, s_280,
                0, s_241, s_242, s_243, 0, s_244, 0, 0, s_245, s_246, 0, s_247, s_248, s_249, 0, s_250,
                0, s_251, s_252, 0, s_253, s_254, 0, 0, s_255, s_256, 0, s_257, s_258, s_259, 0, s_260,
                0, s_261, s_262, s_263, 0, s_264, 0, 0, s_265, s_266, s_267, 0, s_268, s_269, s_270);
        init32(opcode_0x8x, s_0, s_4, s_6, s_8, s_10, s_13, s_16, s_19);
        init32(opcode_0x8x + 32, s_1, s_5, s_7, s_9, s_11, s_14, s_17, s_20);
        init32(opcode_0x8x + 64, s_0, s_4, s_6, s_8, s_10, s_13, s_16, s_19);
        init32(opcode_0x8x + 64 + 32, s_120, s_123, s_124, s_125, s_126, s_127, s_128, s_129);
        init32(opcode_shift, s_281, s_282, s_283, s_284, s_285, s_286, s_285, s_287);
        init32(opcode_shift + 32, s_288, s_289, s_290, s_291, s_292, s_293, s_292, s_294);
        init32(opcode_shift + 64, s_281, s_282, s_283, s_284, s_285, s_286, s_285, s_287);
        init32(opcode_shift + 64 + 32, s_295, s_296, s_297, s_298, s_299, s_300, s_299, s_301);
        init32(opcode_0xf6, s_49, s_49, s_302, s_303, s_304, s_28, s_305, s_306);
        init32(opcode_0xf6 + 32, s_50, s_50, s_307, s_308, s_309, s_310, s_311, s_312);
        init32(opcode_0xf6 + 64, s_49, s_49, s_302, s_303, s_304, s_28, s_305, s_306);
        init32(opcode_0xf6 + 64 + 32, s_136, s_136, s_313, s_314, s_315, s_316, s_317, s_318);
        init32(opcode_0xfe, s_319, s_320);
        init32(opcode_0xfe + 32, s_22, s_23, s_105, s_59, s_106, s_107, s_2);
        init32(opcode_0xfe + 64, s_319, s_320);
        init32(opcode_0xfe + 64 + 32, s_130, s_131, s_105, s_59, s_106, s_107, s_121);
        init32(opcode2_g6, s_321, s_322, s_323, s_324, s_325, s_326);
        init32(opcode2_g7, s_327, s_328, s_329, s_330, s_331, 0, s_332, s_333);
        init32(opcode2_g8, 0, 0, 0, 0, s_220, s_226, s_230, s_235);
        init32(opcode2_g9, 0, s_334);
    }

    /**
     * string copy
     */
    public static int ncpy(int dest, int src, int n) {
        Libc.strncpy(dest, src, n);
        st8(dest + (n - 1), 0);
        return dest;
    }

    /**
     * string copy at
     */
    public static int ncat(int dest, int src, int n) {
        int offset = Libc.strlen(dest);
        ncpy(dest + offset, src, n - offset);
        return dest;
    }

    /**
     * fetch memory
     */
    public static int convert_address(int ctx) {
        int pde_addr = 0;
        // page directory entry address
        int pde = 0;
        // page directory entry
        int pte_addr = 0;
        // page table entry address
        int pte = 0;
        // page table entry
        int addr = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.valid) != 0) {
            addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + ld32(ctx + disasm_context_t.eip);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) != 0) {
                pde_addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.pde_base) + (addr >>> 20 & 0xffc);
                pde = Cpumem.memp_read32_fast(pde_addr);
                // XXX: check
                pte_addr = (pde & 0xfffff000) + (addr >>> 10 & 0xffc);
                pte = Cpumem.memp_read32_fast(pte_addr);
                // XXX: check
                addr = (pte & 0xfffff000) + (addr & 0x00000fff);
            }
            st32(ctx + disasm_context_t.val, addr);
            return 0;
        }
        return 1;
    }

    public static int disasm_codefetch_1(int ctx) {
        int val = 0;
        int rv = 0;
        rv = convert_address(ctx);
        if (rv != 0) {
            return rv;
        }
        val = Cpumem.memp_read8_fast(ld32(ctx + disasm_context_t.val));
        st32(ctx + disasm_context_t.val, val);
        st8(ctx + disasm_context_t.opbyte + first(ld32(ctx + disasm_context_t.nopbytes), st32(ctx + disasm_context_t.nopbytes, ld32(ctx + disasm_context_t.nopbytes) + 1)), ld32(ctx + disasm_context_t.val) & 0xff);
        st32(ctx + disasm_context_t.eip, ld32(ctx + disasm_context_t.eip) + 1);
        return 0;
    }

    /**
     * get opcode
     */
    public static int get_opcode(int ctx) {
        final int fp = enter(16);
        int opcode = 0;
        final int op = fp + 0;
        int prefix = 0;
        int len = 0;
        int rv = 0;
        int i = 0;
        for (prefix = 0; prefix < Cpu_h.MAX_PREFIX; prefix++) {
            rv = disasm_codefetch_1(ctx);
            if (rv != 0) {
                leave(fp + 16);
                return rv;
            }
            st8(op, ld32(ctx + disasm_context_t.val) & 0xff);
            if ((ldu8(Inst_table.insttable_info + ldu8(op)) & 1 << 0) == 0) {
                break;
            }
            if (ld32(ctx + disasm_context_t.prefix) == 0) {
                st32(ctx + disasm_context_t.prefix, ld32(ctx + disasm_context_t.next));
            }
            switch (ldu8(op)) {
            case 0x26:
            case 0x2e:
            case 0x36:
            case 0x3e:
                st8(ctx + disasm_context_t.useseg, 1 == 1 ? 1 : 0);
                st32(ctx + disasm_context_t.seg, ldu8(op) >> 3 & 3);
                break;
            case 0x64:
            case 0x65:
                st8(ctx + disasm_context_t.useseg, 1 == 1 ? 1 : 0);
                st32(ctx + disasm_context_t.seg, ldu8(op) - 0x64 + 4);
                break;
            case 0x66:
                st8(ctx + disasm_context_t.op32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0);
                break;
            case 0x67:
                st8(ctx + disasm_context_t.as32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.as_32) == 0 ? 1 : 0);
                break;
            }
        }
        if (prefix == Cpu_h.MAX_PREFIX) {
            leave(fp + 16);
            return 1;
        }
        if (ld32(ctx + disasm_context_t.prefix) != 0) {
            for (i = 0; i < prefix - 1; i++) {
                opcode = ld32(opcode_1byte + ldu8(ctx + disasm_context_t.op32) * 1024 + ldu8(ctx + disasm_context_t.opbyte + i) * 4);
                if (opcode != 0) {
                    ncat(ld32(ctx + disasm_context_t.next), opcode, ld32(ctx + disasm_context_t.remain));
                    ncat(ld32(ctx + disasm_context_t.next), s_335, ld32(ctx + disasm_context_t.remain));
                }
            }
            len = Libc.strlen(ld32(ctx + disasm_context_t.next));
            len = Integer.compareUnsigned(len, ld32(ctx + disasm_context_t.remain)) < 0 ? len : ld32(ctx + disasm_context_t.remain);
            st32(ctx + disasm_context_t.next, ld32(ctx + disasm_context_t.next) + len);
            st32(ctx + disasm_context_t.remain, ld32(ctx + disasm_context_t.remain) - len);
        }
        st8(ctx + disasm_context_t.opcode, ldu8(op));
        opcode = ld32(opcode_1byte + ldu8(ctx + disasm_context_t.op32) * 1024 + ldu8(op) * 4);
        if (opcode == 0) {
            rv = disasm_codefetch_1(ctx);
            if (rv != 0) {
                leave(fp + 16);
                return rv;
            }
            st8(op + 1, ld32(ctx + disasm_context_t.val) & 0xff);
            st8(ctx + disasm_context_t.opcode + 1, ldu8(op + 1));
            switch (ldu8(op)) {
            case 0x0f:
                opcode = ld32(opcode_2byte + ldu8(ctx + disasm_context_t.op32) * 1024 + ldu8(op + 1) * 4);
                if (opcode == 0) {
                    rv = disasm_codefetch_1(ctx);
                    if (rv != 0) {
                        leave(fp + 16);
                        return rv;
                    }
                    st8(op + 2, ld32(ctx + disasm_context_t.val) & 0xff);
                    st8(ctx + disasm_context_t.opcode + 2, ldu8(op + 2));
                    switch (ldu8(op + 1)) {
                    case 0x00:
                        opcode = ld32(opcode2_g6 + (ldu8(op + 2) >> 3 & 7) * 4);
                        st8(ctx + disasm_context_t.modrm, ldu8(op + 2));
                        break;
                    case 0x01:
                        opcode = ld32(opcode2_g7 + (ldu8(op + 2) >> 3 & 7) * 4);
                        st8(ctx + disasm_context_t.modrm, ldu8(op + 2));
                        break;
                    case 0xba:
                        opcode = ld32(opcode2_g8 + (ldu8(op + 2) >> 3 & 7) * 4);
                        st8(ctx + disasm_context_t.modrm, ldu8(op + 2));
                        break;
                    case 0xc7:
                        opcode = ld32(opcode2_g9 + (ldu8(op + 2) >> 3 & 7) * 4);
                        st8(ctx + disasm_context_t.modrm, ldu8(op + 2));
                        break;
                    }
                }
                break;
            case 0x80:
            case 0x81:
            case 0x82:
            case 0x83:
                opcode = ld32(opcode_0x8x + ldu8(ctx + disasm_context_t.op32) * 64 + (ldu8(op) & 1) * 32 + (ldu8(op + 1) >> 3 & 7) * 4);
                st8(ctx + disasm_context_t.modrm, ldu8(op + 1));
                break;
            case 0xc0:
            case 0xc1:
            case 0xd0:
            case 0xd1:
            case 0xd2:
            case 0xd3:
                opcode = ld32(opcode_shift + ldu8(ctx + disasm_context_t.op32) * 64 + (ldu8(op) & 1) * 32 + (ldu8(op + 1) >> 3 & 7) * 4);
                st8(ctx + disasm_context_t.modrm, ldu8(op + 1));
                break;
            case 0xf6:
            case 0xf7:
                opcode = ld32(opcode_0xf6 + ldu8(ctx + disasm_context_t.op32) * 64 + (ldu8(op) & 1) * 32 + (ldu8(op + 1) >> 3 & 7) * 4);
                st8(ctx + disasm_context_t.modrm, ldu8(op + 1));
                break;
            case 0xfe:
            case 0xff:
                opcode = ld32(opcode_0xfe + ldu8(ctx + disasm_context_t.op32) * 64 + (ldu8(op) & 1) * 32 + (ldu8(op + 1) >> 3 & 7) * 4);
                st8(ctx + disasm_context_t.modrm, ldu8(op + 1));
                break;
            }
        }
        if (opcode == 0) {
            leave(fp + 16);
            return 1;
        }
        ncat(ld32(ctx + disasm_context_t.next), opcode, ld32(ctx + disasm_context_t.remain));
        leave(fp + 16);
        return 0;
    }

    /**
     * interface
     */
    public static int disasm(int eip, int ctx) {
        int rv = 0;
        Libc.memset(ctx, 0, disasm_context_t.SIZEOF);
        st32(ctx + disasm_context_t.remain, 256 - 1);
        st32(ctx + disasm_context_t.next, ctx + disasm_context_t.str);
        st32(ctx + disasm_context_t.prefix, 0);
        st32(ctx + disasm_context_t.op, 0);
        st32(ctx + disasm_context_t.arg, 0);
        st32(ctx + disasm_context_t.arg + 4, 0);
        st32(ctx + disasm_context_t.arg + 8, 0);
        st32(ctx + disasm_context_t.eip, ld32(eip));
        st8(ctx + disasm_context_t.op32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) != 0 ? 1 : 0);
        st8(ctx + disasm_context_t.as32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.as_32) != 0 ? 1 : 0);
        st32(ctx + disasm_context_t.seg, -1);
        st32(ctx + disasm_context_t.baseaddr, ld32(ctx + disasm_context_t.eip));
        st8(ctx + disasm_context_t.pad, ' ');
        rv = get_opcode(ctx);
        if (rv != 0) {
            Libc.memset(ctx, 0, disasm_context_t.SIZEOF);
            return rv;
        }
        st32(eip, ld32(ctx + disasm_context_t.eip));
        return 0;
    }

    public static int cpu_disasm2str(int eip) {
        final int fp = enter(912);
        final int d = fp + 0;
        final int eip2_p = fp + 356;
        st32(eip2_p, eip);
        int rv = 0;
        st8(cpu_disasm2str_output, 0);
        rv = disasm(eip2_p, d);
        if (rv == 0) {
            final int buf = fp + 360;
            final int tmp = fp + 616;
            int len = ld32(d + disasm_context_t.nopbytes) > 8 ? 8 : ld32(d + disasm_context_t.nopbytes);
            int i = 0;
            st8(buf, 0);
            for (i = 0; i < len; i++) {
                Libc.snprintf(tmp, 32, s_336, va(ldu8(d + disasm_context_t.opbyte + i)));
                ncat(buf, tmp, 256);
            }
            for (; i < 8; i++) {
                ncat(buf, s_337, 256);
            }
            Libc.snprintf(cpu_disasm2str_output, 2048, s_338, va(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), eip, buf, d + disasm_context_t.str));
            if (i < ld32(d + disasm_context_t.nopbytes)) {
                final int t = fp + 648;
                st8(buf, 0);
                for (; i < ld32(d + disasm_context_t.nopbytes); i++) {
                    Libc.snprintf(tmp, 32, s_336, va(ldu8(d + disasm_context_t.opbyte + i)));
                    ncat(buf, tmp, 256);
                    if (i % 8 == 7) {
                        Libc.snprintf(t, 256, s_339, va(buf));
                        ncat(cpu_disasm2str_output, t, 2048);
                        st8(buf, 0);
                    }
                }
                if (i % 8 != 0) {
                    Libc.snprintf(t, 256, s_339, va(buf));
                    ncat(cpu_disasm2str_output, t, 2048);
                }
            }
        }
        leave(fp + 912);
        return cpu_disasm2str_output;
    }
}
