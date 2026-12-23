// ported from np2kai: sound/soundrom.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.SBEMU_BUFFER_INFO;
import vavi.apps.np2kai2.struct.SBEMU_SYS_STATE;
import vavi.apps.np2kai2.struct.SOUNDBIOSEMU;
import vavi.apps.np2kai2.struct.SOUNDBIOS_CHANNEL;
import vavi.apps.np2kai2.struct.SOUNDROM;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct.tagOpnaState;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * soundrom.c
 */
@SuppressWarnings("unused")
public final class Soundrom {

    private Soundrom() {}

    public static final int soundrom = alloc(SOUNDROM.SIZEOF, 4);
    public static final int file_sound = alloc(6, 4);
    public static final int file_extrom = alloc(5, 4);
    /**
     * 作業領域 原本はゲストRAMから読み書きする
     */
    public static final int soundbiosemu = alloc(SOUNDBIOSEMU.SIZEOF, 4);
    /**
     * YM2203のオペレータレジスタ順: OP1, OP2, OP3, OP4
     */
    public static final int sb_opoff = alloc(4, 4);
    /**
     * C〜BのF-number。オクターブ/ブロックは別に与える
     */
    public static final int sb_fnum = alloc(24, 4);
    /**
     * Sound BIOSで使用するSSGのO1、C〜Bのトーン周期
     */
    public static final int sb_psgperiod = alloc(24, 4);
    public static final int sb_ssg_param_index = alloc(5, 4);
    public static final int sb_clear_local_area_zero = alloc(512, 4);
    public static final int sb_carriermask_mask = alloc(8, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(file_sound, "sound");
        stz(file_extrom, ".rom");
        init8(sb_opoff, 0x00, 0x08, 0x04, 0x0c);
        init16(sb_fnum, 0x269, 0x28e, 0x2b4, 0x2de, 0x309, 0x338, 0x369, 0x39c, 0x3d4, 0x40e, 0x44b, 0x48d);
        init16(sb_psgperiod, 3820, 3604, 3404, 3212, 3032, 2860, 2700, 2548, 2404, 2272, 2144, 2024);
        init8(sb_ssg_param_index, 10, 15, 20, 25, 35);
        init8(sb_carriermask_mask, 0x08, 0x08, 0x08, 0x08, 0x0a, 0x0e, 0x0e, 0x0f);
    }

    /**
     * Sound BIOS HLE入口に置くフック命令を取得
     */
    public static int sb_hookinst() {
        return 0x90;
    }

    /**
     * 指定名の16KB SOUND.ROMをBIOSパスから読み込み、指定アドレスへ配置
     */
    public static int loadsoundrom(int address, int name) {
        final int fp = enter(4128);
        final int romname = fp + 0;
        final int path = fp + 24;
        int fh = 0;
        int rsize = 0;
        L1: {
            Milstr.milutf8_ncpy(romname, file_sound, 24 / 1);
            if (name != 0) {
                Dosio.file_catname(romname, name, 24 / 1);
            }
            Dosio.file_catname(romname, file_extrom, 24 / 1);
            Pccore.getbiospath(path, romname, 4096 / 1);
            fh = Dosio.file_open_rb(path);
            if (fh == 0) {
                break L1;
            }
            rsize = Dosio.file_read(fh, Cpumem.mem + address, 0x4000);
            Dosio.file_close(fh);
            if (rsize != 0x4000) {
                break L1;
            }
            Milstr.milutf8_ncpy(soundrom + SOUNDROM.name, romname, 24 / 1);
            st32(soundrom + SOUNDROM.address, address);
            if (address == 0xd0000) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & ~(0x0f << 0));
            } else if (address == 0xd4000) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.ram_d0) & ~(0x0f << 4));
            }
            leave(fp + 4128);
            return Common_h.SUCCESS;
        }
        leave(fp + 4128);
        return Common_h.FAILURE;
    }

    /**
     * Sound BIOS HLEが使用する512バイトのローカル作業領域を初期化
     */
    public static void sb_clear_local_area(int workseg) {
        Cpumem.memr_writes(workseg, 0x0100, sb_clear_local_area_zero, 512);
    }

    /**
     * ゲストRAM上のHLE識別子を消去し、保存状態を無効化
     */
    public static void sb_state_invalidate() {
        final int fp = enter(16);
        final int state = fp + 0;
        Cpumem.memr_reads(0, 0x05e0, state, SBEMU_SYS_STATE.SIZEOF);
        st16(state + SBEMU_SYS_STATE.magic, 0);
        Cpumem.memr_writes(0, 0x05e0, state, SBEMU_SYS_STATE.SIZEOF);
        leave(fp + 16);
    }

    /**
     * CPUフック処理に必要なSound BIOS状態をゲストRAMから読む
     */
    public static int sb_state_load() {
        final int fp = enter(16);
        int ch = 0;
        int slot = 0;
        final int sys = fp + 0;
        int c = 0;
        Libc.memset(soundbiosemu, 0, SOUNDBIOSEMU.SIZEOF);
        Cpumem.memr_reads(0, 0x05e0, sys, SBEMU_SYS_STATE.SIZEOF);
        if (ldu16(sys + SBEMU_SYS_STATE.magic) != 0x3253) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        st16(soundbiosemu + SOUNDBIOSEMU.workseg, ldu16(sys + SBEMU_SYS_STATE.workseg));
        Cpumem.memr_reads(ldu16(sys + SBEMU_SYS_STATE.workseg), 0x0100, soundbiosemu + SOUNDBIOSEMU.initialized, 0x18);
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) == 0) {
            return leave(fp + 16, 1 == 0 ? 1 : 0);
        }
        Cpumem.memr_reads(ldu16(sys + SBEMU_SYS_STATE.workseg), 0x00c0, soundbiosemu + SOUNDBIOSEMU.tempo, 2);
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            Cpumem.memr_reads(ldu16(sys + SBEMU_SYS_STATE.workseg), ch * 0x20 & 0xffff, c + SOUNDBIOS_CHANNEL.seg, 0x20);
            Cpumem.memr_reads(ldu16(sys + SBEMU_SYS_STATE.workseg), 0x0100 + 0x18 + ch * 0x18 & 0xffff, c + SOUNDBIOS_CHANNEL.wait_, 0x18);
            Libc.memset(c + SOUNDBIOS_CHANNEL.params, 0, 100);
            if (Integer.compareUnsigned(ch, 3) < 0) {
                Cpumem.memr_reads(ldu16(sys + SBEMU_SYS_STATE.workseg), 0x0100 + (0x18 + 6 * 0x18) + ch * (50 * 2) & 0xffff, c + SOUNDBIOS_CHANNEL.params, 50 * 2);
            } else {
                for (slot = 0; Integer.compareUnsigned(slot, 5) < 0; slot++) {
                    st16(c + SOUNDBIOS_CHANNEL.params + ldu8(sb_ssg_param_index + slot) * 2, Cpumem.memr_read16(ldu16(sys + SBEMU_SYS_STATE.workseg), 0x0100 + (0x18 + 6 * 0x18 + 3 * (50 * 2)) + (ch - 3) * 5 * 2 + slot * 2 & 0xffff));
                }
            }
        }
        return leave(fp + 16, 1 == 1 ? 1 : 0);
    }

    /**
     * CPUフック処理で更新したSound BIOS状態をゲストRAMへ書く
     */
    public static void sb_state_store() {
        final int fp = enter(16);
        int ch = 0;
        int slot = 0;
        final int sys = fp + 0;
        int c = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) == 0) {
            leave(fp + 16);
            return;
        }
        st16(sys + SBEMU_SYS_STATE.workseg, ldu16(soundbiosemu + SOUNDBIOSEMU.workseg));
        st16(sys + SBEMU_SYS_STATE.magic, 0x3253);
        Cpumem.memr_writes(0, 0x05e0, sys, SBEMU_SYS_STATE.SIZEOF);
        Cpumem.memr_writes(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg), 0x0100, soundbiosemu + SOUNDBIOSEMU.initialized, 0x18);
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            Cpumem.memr_writes(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg), ch * 0x20 & 0xffff, c + SOUNDBIOS_CHANNEL.seg, 0x20);
            Cpumem.memr_writes(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg), 0x0100 + 0x18 + ch * 0x18 & 0xffff, c + SOUNDBIOS_CHANNEL.wait_, 0x18);
            if (Integer.compareUnsigned(ch, 3) < 0) {
                Cpumem.memr_writes(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg), 0x0100 + (0x18 + 6 * 0x18) + ch * (50 * 2) & 0xffff, c + SOUNDBIOS_CHANNEL.params, 50 * 2);
            } else {
                for (slot = 0; Integer.compareUnsigned(slot, 5) < 0; slot++) {
                    Cpumem.memr_write16(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg), 0x0100 + (0x18 + 6 * 0x18 + 3 * (50 * 2)) + (ch - 3) * 5 * 2 + slot * 2 & 0xffff, ldu16(c + SOUNDBIOS_CHANNEL.params + ldu8(sb_ssg_param_index + slot) * 2));
                }
            }
        }
        Cpumem.memr_writes(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg), 0x00c0, soundbiosemu + SOUNDBIOSEMU.tempo, 2);
        leave(fp + 16);
    }

    /**
     * ROM上のSound BIOS公開エントリを指すセグメント値を求める
     */
    public static int sb_gethookseg() {
        // 通常のCC000hマッピングでは公開エントリテーブルはCEE00hにある。
        // テーブル中のエントリオフセットはこの16バイト段落を基準とする。
        return ld32(soundrom + SOUNDROM.address) + 0x2e00 >>> 4 & 0xffff;
    }

    /**
     * Sound BIOS APIの既定入口をINT D2hへ登録
     */
    public static void sb_int_init() {
        // Sound BIOSではデフォルトでINT D2hを使用する
        Cpumem.memr_write16(0, 0x00d2 * 4, 0x2e08 - 0x2e00);
        Cpumem.memr_write16(0, 0x00d2 * 4 + 2, sb_gethookseg());
    }

    /**
     * 現在のPIC設定から、指定IRQに対応する割り込みベクタ番号を求める
     */
    public static int sb_irqvector(int irq) {
        if (irq < 8) {
            return ldu8(Iocore.pic + _PIC.pi + _PICITEM.icw + 1) & 0xf8 | irq & 7;
        }
        return ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.icw + 1) & 0xf8 | irq & 7;
    }

    /**
     * Sound BIOSが処理したIRQについてPICへEOIを通知
     */
    public static void sb_eoi() {
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq_hooked) == 0) {
            return;
        }
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq) >= 8) {
            Iocore.iocore_out8(0x08, 0x20);
        }
        Iocore.iocore_out8(0x00, 0x20);
    }

    /**
     * OPNのIRQベクタとPICマスクを退避し、Sound BIOSのIRQ入口へ差し替える
     * これによってOPNタイマー割り込みなどを捕捉して代行処理できる
     */
    public static void sb_hookirq() {
        int vecoff = 0;
        int hookseg = 0;
        int master = 0;
        int slave = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq_hooked) != 0) {
            return;
        }
        if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq) > 15) {
            return;
        }
        st8(soundbiosemu + SOUNDBIOSEMU.irq, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq));
        st8(soundbiosemu + SOUNDBIOSEMU.irq_vector, sb_irqvector(ldu8(soundbiosemu + SOUNDBIOSEMU.irq)));
        vecoff = ldu8(soundbiosemu + SOUNDBIOSEMU.irq_vector) * 4;
        st16(soundbiosemu + SOUNDBIOSEMU.old_irq_off, Cpumem.memr_read16(0, vecoff));
        st16(soundbiosemu + SOUNDBIOSEMU.old_irq_seg, Cpumem.memr_read16(0, vecoff + 2));
        // IRQ解除時に元へ戻せるよう、フック前のベクタをSound BIOS状態として保持する。
        hookseg = sb_gethookseg();
        Cpumem.memr_write16(0, vecoff, 0x000a);
        Cpumem.memr_write16(0, vecoff + 2, hookseg);
        st8(soundbiosemu + SOUNDBIOSEMU.old_imr_master, ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr));
        st8(soundbiosemu + SOUNDBIOSEMU.old_imr_slave, ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.imr));
        master = ldu8(soundbiosemu + SOUNDBIOSEMU.old_imr_master);
        slave = ldu8(soundbiosemu + SOUNDBIOSEMU.old_imr_slave);
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq) < 8) {
            master = master & (~(1 << ldu8(soundbiosemu + SOUNDBIOSEMU.irq)) & 0xff);
        } else {
            slave = slave & (~(1 << ldu8(soundbiosemu + SOUNDBIOSEMU.irq) - 8) & 0xff);
            master = master & (~Pic_h.PIC_SLAVE & 0xff);
        }
        Iocore.iocore_out8(0x02, master);
        Iocore.iocore_out8(0x0a, slave);
        st8(soundbiosemu + SOUNDBIOSEMU.irq_hooked, 1);
    }

    /**
     * Sound BIOSが変更したIRQベクタとPICマスクを元の状態へ戻す
     */
    public static void sb_unhookirq() {
        int vecoff = 0;
        int master = 0;
        int slave = 0;
        int bit = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq_hooked) == 0) {
            return;
        }
        vecoff = ldu8(soundbiosemu + SOUNDBIOSEMU.irq_vector) * 4;
        Cpumem.memr_write16(0, vecoff, ldu16(soundbiosemu + SOUNDBIOSEMU.old_irq_off));
        Cpumem.memr_write16(0, vecoff + 2, ldu16(soundbiosemu + SOUNDBIOSEMU.old_irq_seg));
        // Sound BIOSが使用するIRQのマスクビットだけを復元する。Sound BIOS動作中に
        // 他デバイスが変更したマスク状態を上書きしない。
        master = ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr);
        slave = ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.imr);
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq) < 8) {
            bit = 1 << ldu8(soundbiosemu + SOUNDBIOSEMU.irq) & 0xff;
            if ((ldu8(soundbiosemu + SOUNDBIOSEMU.old_imr_master) & bit) != 0) {
                master = master | bit;
            } else {
                master = master & (~bit & 0xff);
            }
        } else {
            bit = 1 << ldu8(soundbiosemu + SOUNDBIOSEMU.irq) - 8 & 0xff;
            if ((ldu8(soundbiosemu + SOUNDBIOSEMU.old_imr_slave) & bit) != 0) {
                slave = slave | bit;
            } else {
                slave = slave & (~bit & 0xff);
            }
        }
        Iocore.iocore_out8(0x02, master);
        Iocore.iocore_out8(0x0a, slave);
        st8(soundbiosemu + SOUNDBIOSEMU.irq_hooked, 0);
    }

    /**
     * OPNレジスタへ値を書き込む
     */
    public static void sb_regwrite(int reg, int value) {
        if (Integer.compareUnsigned(reg, 0x100) >= 0) {
            return;
        }
        Opna.opna_writeRegister(Fmboard.g_opna, reg, value);
    }

    /**
     * OPNレジスタから現在のレジスタ値を取得
     */
    public static int sb_regread(int reg) {
        if (Integer.compareUnsigned(reg, 0x100) >= 0) {
            return 0;
        }
        return Opna.opna_readRegister(Fmboard.g_opna, reg);
    }

    /**
     * WRITE REGで直接変更されたキー状態やSSG音量をHLE論理状態へ反映
     */
    public static void sb_track_userregwrite(int reg, int value) {
        int c = 0;
        int ch = 0;
        if (reg == 0x28) {
            ch = value & 3;
            if (Integer.compareUnsigned(ch, 3) < 0) {
                c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
                st8(c + SOUNDBIOS_CHANNEL.keymask, value & 0xf0);
                st8(c + SOUNDBIOS_CHANNEL.keyon, ldu8(c + SOUNDBIOS_CHANNEL.keymask) != 0 ? 1 : 0);
                if (ldu8(c + SOUNDBIOS_CHANNEL.keyon) == 0) {
                    st8(c + SOUNDBIOS_CHANNEL.key, 0x80);
                }
            }
        } else if (reg == 0x07) {
            for (ch = 3; Integer.compareUnsigned(ch, 6) < 0; ch++) {
                c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
                st8(c + SOUNDBIOS_CHANNEL.keyon, (value & 1 << ch - 3) != 0 ? 0 : 1);
                if (ldu8(c + SOUNDBIOS_CHANNEL.keyon) == 0) {
                    st8(c + SOUNDBIOS_CHANNEL.key, 0x80);
                }
            }
        } else if (Integer.compareUnsigned(reg, 0x08) >= 0 && Integer.compareUnsigned(reg, 0x0a) <= 0) {
            ch = 3 + reg - 0x08;
            st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.ssg_level, value & 0x1f);
            // Key-OFFで実レジスタを変更しても要求された論理音量を保持する
            st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.volume, ldu8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.ssg_level));
        }
    }

    /**
     * WRITE REG相当のOPN書き込みを行い、必要なHLE論理状態も反映
     */
    public static void sb_userregwrite(int reg, int value) {
        if (Integer.compareUnsigned(reg, 0x100) >= 0) {
            return;
        }
        Opna.opna_writeRegister(Fmboard.g_opna, reg, value);
        sb_track_userregwrite(reg, value);
    }

    /**
     * WRITE REG相当のOPN書き込みを行うのみ　HLE論理状態は触らない
     */
    public static void sb_hwregwrite(int reg, int value) {
        if (Integer.compareUnsigned(reg, 0x100) >= 0) {
            return;
        }
        Opna.opna_writeRegister(Fmboard.g_opna, reg, value);
    }

    /**
     * OPNを既知の無音状態へ初期化
     */
    public static void sb_soundinitregs() {
        int reg = 0;
        int ch = 0;
        // INITIALIZEでは音源側の状態を初期化する。タイマ制御はsb_timerupdate()に
        // 任せるが、呼び出し側が音色パラメータを設定する前にFM/SSGの可聴状態を
        // 一定の初期値へそろえる。
        for (reg = 0x00; Integer.compareUnsigned(reg, 0x23) <= 0; reg++) {
            sb_hwregwrite(reg, 0x00);
        }
        for (reg = 0x29; Integer.compareUnsigned(reg, 0x2c) <= 0; reg++) {
            sb_hwregwrite(reg, 0x00);
        }
        for (reg = 0x30; Integer.compareUnsigned(reg, 0xb1) <= 0; reg++) {
            sb_hwregwrite(reg, 0x00);
        }
        // SSGレジスタをSound BIOS互換の無音初期値へ設定する。
        // ミキサでは全トーン/ノイズ経路を無効のままとする。
        sb_hwregwrite(0x07, 0xbf);
        sb_hwregwrite(0x08, 0x08);
        sb_hwregwrite(0x09, 0x08);
        sb_hwregwrite(0x0a, 0x08);
        sb_hwregwrite(0x0b, 0xff);
        sb_hwregwrite(0x0c, 0x00);
        sb_hwregwrite(0x0d, 0x01);
        for (ch = 3; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.ssg_level, 0x08);
            st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.volume, 0x08);
        }
    }

    /**
     * 周期処理が必要なLFOが1チャネルでも存在するかを調査
     */
    public static int sb_anylfo() {
        int ch = 0;
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            // 非同期LFOはKey-ON状態とは独立して動作させる
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.lfo) != 0 && (ldu16(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.params + 40) & 0x3fff) != 0) {
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    /**
     * PLAY/NOTEの時間進行が必要なチャネルが存在するかを調査
     */
    public static int sb_anytrack() {
        int ch = 0;
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.active) != 0 || ldu16(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.wait_) != 0 || ldu16(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.gate) != 0) {
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    /**
     * PLAYのStep Time処理に使用するOPN Timer-Aの周期を設定
     */
    public static void sb_timerprograma() {
        int v = 0;
        v = 0x01c0;
        sb_hwregwrite(0x24, v >> 2 & 0xff);
        sb_hwregwrite(0x25, v & 3);
    }

    /**
     * LFOや停止・再開処理に使用するOPN Timer-Bの周期を設定
     */
    public static void sb_timerprogramb() {
        sb_hwregwrite(0x26, 0x00e3);
    }

    /**
     * 現在の演奏状態に応じてTimer-A/Timer-Bの起動・停止状態を更新
     */
    public static void sb_timerupdate(int force) {
        int needa = 0;
        int needb = 0;
        int mode = 0;
        int run = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) == 0) {
            return;
        }
        // 公開仕様上のStep Time/PLAY処理と固定4msのハードウェア制御処理を
        // 分離するため、HLEではOPNの2本のタイマを使い分ける。
        needa = ldu8(soundbiosemu + SOUNDBIOSEMU.paused) == 0 && ldu8(soundbiosemu + SOUNDBIOSEMU.playing) != 0 && sb_anytrack() != 0 ? 1 : 0;
        needb = ldu8(soundbiosemu + SOUNDBIOSEMU.stop_request) != 0 || ldu8(soundbiosemu + SOUNDBIOSEMU.resume_request) != 0 || ldu8(soundbiosemu + SOUNDBIOSEMU.paused) == 0 && sb_anylfo() != 0 ? 1 : 0;
        if (force == 0 && needa == (ldu8(soundbiosemu + SOUNDBIOSEMU.timer_a_running) != 0 ? 1 : 0) && needb == (ldu8(soundbiosemu + SOUNDBIOSEMU.timer_b_running) != 0 ? 1 : 0)) {
            return;
        }
        if (needa != 0 && (ldu8(soundbiosemu + SOUNDBIOSEMU.timer_a_running) == 0 || force != 0)) {
            sb_timerprograma();
        }
        if (needb != 0 && (ldu8(soundbiosemu + SOUNDBIOSEMU.timer_b_running) == 0 || force != 0)) {
            sb_timerprogramb();
        }
        mode = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + 0x27) & 0xc0;
        run = 0;
        if (needa != 0) {
            run = run | 0x05;
        }
        if (needb != 0) {
            run = run | 0x0a;
        }
        // 残っているステータスを先に消去し、必要なタイマだけを開始/許可する
        sb_hwregwrite(0x27, mode | 0x30);
        sb_hwregwrite(0x27, mode | run);
        st8(soundbiosemu + SOUNDBIOSEMU.timer_a_running, needa != 0 ? 1 : 0);
        st8(soundbiosemu + SOUNDBIOSEMU.timer_b_running, needb != 0 ? 1 : 0);
    }

    /**
     * FMアルゴリズム番号からキャリアとなるオペレータのビットマスクを返す
     */
    public static int sb_carriermask(int alg) {
        return ldu8(sb_carriermask_mask + (alg & 7));
    }

    /**
     * Sound BIOSのFM音色パラメータを対応するOPNレジスタへ反映
     */
    public static void sb_apply_voice(int ch) {
        int c = 0;
        int op = 0;
        int dt = 0;
        int mul = 0;
        int ar = 0;
        int ks = 0;
        int dr = 0;
        int sr = 0;
        int rr = 0;
        int sl = 0;
        if (Integer.compareUnsigned(ch, 3) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        for (op = 0; Integer.compareUnsigned(op, 4) < 0; op++) {
            dt = ldu16(c + SOUNDBIOS_CHANNEL.params + (41 + op) * 2) & 0xff;
            mul = ldu16(c + SOUNDBIOS_CHANNEL.params + (36 + op) * 2) & 0xff & 0x0f;
            // Sound BIOSのエンベロープ時間は値が小さいほど短いが、OPNのrate値は逆方向
            ar = 0x1f - (ldu16(c + SOUNDBIOS_CHANNEL.params + (1 + op) * 2) & 0xff & 0x1f);
            ks = ldu16(c + SOUNDBIOS_CHANNEL.params + (31 + op) * 2) & 0xff & 3;
            dr = 0x1f - (ldu16(c + SOUNDBIOS_CHANNEL.params + (6 + op) * 2) & 0xff & 0x1f);
            sr = 0x1f - (ldu16(c + SOUNDBIOS_CHANNEL.params + (11 + op) * 2) & 0xff & 0x1f);
            rr = 0x0f - (ldu16(c + SOUNDBIOS_CHANNEL.params + (16 + op) * 2) & 0xff & 0x0f);
            sl = 0x0f - (ldu16(c + SOUNDBIOS_CHANNEL.params + (21 + op) * 2) & 0xff & 0x0f);
            // Sound BIOSの符号付きDETUN(-4〜+3)をOPNのDTフィールドへ変換する
            sb_regwrite(0x30 + ldu8(sb_opoff + op) + ch, dt << 4 & 0xff | mul);
            sb_regwrite(0x50 + ldu8(sb_opoff + op) + ch, (ks << 6 | ar) & 0xff);
            sb_regwrite(0x60 + ldu8(sb_opoff + op) + ch, dr);
            sb_regwrite(0x70 + ldu8(sb_opoff + op) + ch, sr);
            sb_regwrite(0x80 + ldu8(sb_opoff + op) + ch, (sl << 4 | rr) & 0xff);
        }
        sb_regwrite(0xb0 + ch, ldu16(c + SOUNDBIOS_CHANNEL.params) & 0xff & 0x3f);
    }

    /**
     * チャネル音量と音色OPLEVELから各FMオペレータのTLを設定
     */
    public static void sb_apply_volume(int ch) {
        int c = 0;
        int carriers = 0;
        int op = 0;
        int level = 0;
        int tl = 0;
        if (Integer.compareUnsigned(ch, 3) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        carriers = sb_carriermask(ldu16(c + SOUNDBIOS_CHANNEL.params) & 0xff);
        for (op = 0; Integer.compareUnsigned(op, 4) < 0; op++) {
            // SET VOLUMEはキャリア音量を直接制御し、モジュレータは音色パラメータの
            // OPLVL値を維持する。
            if ((carriers & 1 << op) != 0 && ldu8(c + SOUNDBIOS_CHANNEL.volume_valid) != 0) {
                level = ldu8(c + SOUNDBIOS_CHANNEL.volume) & 0x7f;
            } else {
                // INITIALIZEだけではSET VOLUMEを実行した扱いにしない
                level = ldu16(c + SOUNDBIOS_CHANNEL.params + (26 + op) * 2) & 0x7f;
            }
            tl = 0x7f - level;
            sb_regwrite(0x40 + ldu8(sb_opoff + op) + ch, tl & 0xff);
        }
    }

    /**
     * 変更された1個のFMパラメータを対応するOPNレジスタへ即時反映
     */
    public static void sb_apply_param(int ch, int index) {
        int c = 0;
        int op = 0;
        int reg = 0;
        int v = 0;
        if (Integer.compareUnsigned(ch, 3) >= 0 || Integer.compareUnsigned(index, 50) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if (index == 0) {
            sb_regwrite(0xb0 + ch, ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0xff & 0x3f);
            // アルゴリズム変更に応じてSET VOLUMEでキャリアとみなすオペレータも変わる
            sb_apply_volume(ch);
        } else if (Integer.compareUnsigned(index, 1) >= 0 && Integer.compareUnsigned(index, 1 + 4) < 0) {
            op = index - 1;
            reg = 0x50 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0xc0 | 0x1f - (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0x1f);
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 6) >= 0 && Integer.compareUnsigned(index, 6 + 4) < 0) {
            op = index - 6;
            reg = 0x60 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0xe0 | 0x1f - (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0x1f);
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 11) >= 0 && Integer.compareUnsigned(index, 11 + 4) < 0) {
            op = index - 11;
            reg = 0x70 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0xe0 | 0x1f - (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0x1f);
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 16) >= 0 && Integer.compareUnsigned(index, 16 + 4) < 0) {
            op = index - 16;
            reg = 0x80 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0xf0 | 0x0f - (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0x0f);
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 21) >= 0 && Integer.compareUnsigned(index, 21 + 4) < 0) {
            op = index - 21;
            reg = 0x80 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0x0f | 0x0f - (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0x0f) << 4;
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 26) >= 0 && Integer.compareUnsigned(index, 26 + 4) < 0) {
            sb_apply_volume(ch);
        } else if (Integer.compareUnsigned(index, 31) >= 0 && Integer.compareUnsigned(index, 31 + 4) < 0) {
            op = index - 31;
            reg = 0x50 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0x1f | (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 3) << 6;
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 36) >= 0 && Integer.compareUnsigned(index, 36 + 4) < 0) {
            op = index - 36;
            reg = 0x30 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = v & 0x70 | ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0x0f;
            sb_regwrite(reg, v);
        } else if (Integer.compareUnsigned(index, 41) >= 0 && Integer.compareUnsigned(index, 41 + 4) < 0) {
            op = index - 41;
            reg = 0x30 + ldu8(sb_opoff + op) + ch;
            v = sb_regread(reg);
            v = (v & 0x0f | (ldu16(c + SOUNDBIOS_CHANNEL.params + index * 2) & 0xff) << 4) & 0xff;
            sb_regwrite(reg, v);
        }
    }

    /**
     * Sound BIOSパラメータ1個を論理状態へ保存し、必要なら音源へ反映
     */
    public static void sb_setparam(int ch, int index, int value) {
        int c = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0 || Integer.compareUnsigned(index, 50) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        // 公開パラメータのうちSPEED_LFOだけがWORDサイズ
        if (index != 20) {
            value = value & 0x00ff;
        }
        st16(c + SOUNDBIOS_CHANNEL.params + index * 2, value);
        // SSGで意味を持たないFM専用パラメータもREAD PARAで返せるよう値は保持する。
        // 音源動作には、公開仕様でFM/SSG共通とされる項目だけを使用する。
        if (Integer.compareUnsigned(ch, 3) < 0) {
            sb_apply_param(ch, index);
        }
    }

    /**
     * ゲストメモリ上のSET PARA BLOCKを読み込み、FMチャネルの音色を更新
     */
    public static void sb_loadparams(int ch, int seg, int off, int type) {
        int c = 0;
        int i = 0;
        int pos = 0;
        // SET PARA BLOCKはFM 3チャネルだけに定義されている
        if (Integer.compareUnsigned(ch, 3) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        // 100バイトのWORD形式または51バイトのBYTE形式パラメータブロックを
        // 置き換える前に、対象チャネルを停止する。
        sb_keyoff(ch);
        pos = off;
        for (i = 0; Integer.compareUnsigned(i, 50) < 0; i++) {
            if (type == 1) {
                if (i == 20) {
                    st16(c + SOUNDBIOS_CHANNEL.params + i * 2, Cpumem.memr_read16(seg, pos));
                    pos = pos + 2 & 0xffff;
                } else {
                    st16(c + SOUNDBIOS_CHANNEL.params + i * 2, Cpumem.memr_read8(seg, pos));
                    pos = pos + 1 & 0xffff;
                }
            } else {
                st16(c + SOUNDBIOS_CHANNEL.params + i * 2, Cpumem.memr_read16(seg, off + i * 2 & 0xffff));
                if (i != 20) {
                    st16(c + SOUNDBIOS_CHANNEL.params + i * 2, ldu16(c + SOUNDBIOS_CHANNEL.params + i * 2) & 0x00ff);
                }
            }
        }
        sb_apply_voice(ch);
        sb_apply_volume(ch);
        st8(c + SOUNDBIOS_CHANNEL.lfo, 1);
        st16(c + SOUNDBIOS_CHANNEL.lfo_phase, 0);
        st8(c + SOUNDBIOS_CHANNEL.lfo_sample_valid, 0);
        st16(c + SOUNDBIOS_CHANNEL.lfo_delay, 0);
    }

    /**
     * 指定チャネルを論理的にKey-OFFし、音源と公開状態を停止状態へ更新
     */
    public static void sb_keyoff(int ch) {
        int c = 0;
        int mixer = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if (Integer.compareUnsigned(ch, 3) < 0) {
            sb_regwrite(0x28, ch & 0xff);
            st8(c + SOUNDBIOS_CHANNEL.keymask, 0);
        } else {
            int psgch = ch - 3;
            // SSGの発音制御には音量とミキサの両方を使用する
            sb_regwrite(0x08 + psgch, 0x00);
            mixer = sb_regread(0x07);
            mixer = mixer | 1 << psgch & 0xff;
            sb_regwrite(0x07, mixer);
        }
        st8(c + SOUNDBIOS_CHANNEL.keyon, 0);
        st8(c + SOUNDBIOS_CHANNEL.key, 0x80);
    }

    /**
     * ALL STOP用 論理的なキー状態を保ったまま音源だけを消音
     */
    public static void sb_hwkeyoff(int ch) {
        int mixer = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        // ALL STOPは物理的な消音として扱う。CONT PLAYで後続の4msハードウェア制御時に
        // 復帰できるよう、論理的なKey ON/OFF状態は保持する。
        if (Integer.compareUnsigned(ch, 3) < 0) {
            sb_hwregwrite(0x28, ch & 0xff);
        } else {
            int psgch = ch - 3;
            sb_hwregwrite(0x08 + psgch, 0x00);
            mixer = sb_regread(0x07);
            mixer = mixer | 1 << psgch & 0xff;
            sb_hwregwrite(0x07, mixer);
        }
    }

    /**
     * ALL STOP解除時に、保存してある論理キー状態を音源へ復元
     */
    public static void sb_hwkeyrestore(int ch) {
        int c = 0;
        int mixer = 0;
        int mask = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if ((ldu8(soundbiosemu + SOUNDBIOSEMU.saved_keys) & 1 << ch) == 0) {
            return;
        }
        if (Integer.compareUnsigned(ch, 3) < 0) {
            mask = ldu8(c + SOUNDBIOS_CHANNEL.saved_keymask);
            if (mask == 0) {
                mask = (ldu16(c + SOUNDBIOS_CHANNEL.params + 10) & 0x0f) << 4;
            }
            sb_hwregwrite(0x28, (mask | ch) & 0xff);
        } else {
            int psgch = ch - 3;
            mixer = sb_regread(0x07);
            mixer = mixer & (~(1 << psgch) & 0xff);
            sb_hwregwrite(0x07, mixer);
            sb_hwregwrite(0x08 + psgch, ldu8(c + SOUNDBIOS_CHANNEL.ssg_level) & 0x1f);
            if ((ldu8(c + SOUNDBIOS_CHANNEL.ssg_level) & 0x10) != 0) {
                // 現在のエンベロープ形状を書き直してエンベロープを再開始する
                sb_hwregwrite(0x0d, sb_regread(0x0d));
            }
        }
    }

    /**
     * Key No.から周波数を求め、指定チャネルの発音を開始
     */
    public static void sb_noteon(int ch, int key) {
        int c = 0;
        int note = 0;
        int octave = 0;
        int fnum = 0;
        int period = 0;
        int mixer = 0;
        int mask = 0;
        int psgch = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        // 互換性のため61h〜7FhもSSGの拡張音程として受け付ける
        if (Integer.compareUnsigned(ch, 3) < 0 ? key > 0x60 : key >= 0x80) {
            return;
        }
        note = key % 12;
        octave = key / 12;
        st8(c + SOUNDBIOS_CHANNEL.key, key);
        if (Integer.compareUnsigned(ch, 3) < 0) {
            fnum = ldu16(sb_fnum + note * 2);
            if (Integer.compareUnsigned(octave, 7) > 0) {
                // Key No.96はblock 7より1オクターブ上の半音テーブル位置
                fnum = fnum << octave - 7 & 0xffff;
                octave = 7;
                if (fnum > 0x07ff) {
                    fnum = 0x07ff;
                }
            }
            st16(c + SOUNDBIOS_CHANNEL.base_fnum, fnum);
            st8(c + SOUNDBIOS_CHANNEL.block, octave & 0xff);
            // 過渡的な混在値を避けるためblock/F-numberは上位側を先に書き込む
            sb_regwrite(0xa4 + ch, (octave << 3 | fnum >> 8 & 7) & 0xff);
            sb_regwrite(0xa0 + ch, fnum & 0xff);
            mask = (ldu16(c + SOUNDBIOS_CHANNEL.params + 10) & 0x0f) << 4;
            st8(c + SOUNDBIOS_CHANNEL.keymask, mask);
            sb_regwrite(0x28, (mask | ch) & 0xff);
            st8(c + SOUNDBIOS_CHANNEL.keyon, mask != 0 ? 1 : 0);
            if (ldu8(c + SOUNDBIOS_CHANNEL.keyon) == 0) {
                st8(c + SOUNDBIOS_CHANNEL.key, 0x80);
            }
            // LFO再開前のKey-ON時に音色TLの基準値を復元する
            sb_apply_volume(ch);
        } else {
            psgch = ch - 3;
            period = ldu16(sb_psgperiod + note * 2);
            if (Integer.compareUnsigned(octave, 16) < 0) {
                period = period >> octave & 0xffff;
            }
            if (period == 0) {
                period = 1;
            }
            if (period > 0x0fff) {
                period = 0x0fff;
            }
            st16(c + SOUNDBIOS_CHANNEL.base_fnum, period);
            sb_regwrite(psgch * 2, period & 0xff);
            sb_regwrite(psgch * 2 + 1, period >> 8 & 0x0f);
            mixer = sb_regread(0x07);
            mixer = mixer & (~(1 << psgch) & 0xff);
            sb_regwrite(0x07, mixer);
            // AH=11h/PLAY 81hで08h〜0Ahが事前設定される場合がある。ハードウェア
            // エンベロープ有効ビットを含め、その音量をNOTEのKey-OFF/ON間で保持する。
            sb_regwrite(0x08 + psgch, ldu8(c + SOUNDBIOS_CHANNEL.ssg_level) & 0x1f);
            if ((ldu8(c + SOUNDBIOS_CHANNEL.ssg_level) & 0x10) != 0) {
                // 呼び出し側が選択したエンベロープ形状を維持して再トリガする
                sb_regwrite(0x0d, sb_regread(0x0d));
            }
            st8(c + SOUNDBIOS_CHANNEL.keyon, 1);
        }
    }

    /**
     * NOTE/RESTを開始し、音長とTOUCHからwaitおよびgate時間を設定
     */
    public static void sb_note(int ch, int key, int duration) {
        int c = 0;
        int gate = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if (duration == 0) {
            duration = ldu8(c + SOUNDBIOS_CHANNEL.length);
        }
        if (duration == 0) {
            duration = 1;
        }
        // NOTE開始時は先に直前の発音を終了する
        sb_keyoff(ch);
        // SYNC_LFOの待ち時間はRESTを含む各NOTE境界で再開始する
        if (ldu8(c + SOUNDBIOS_CHANNEL.lfo) != 0) {
            int syncdelay = ldu16(c + SOUNDBIOS_CHANNEL.params + 30) & 0xff;
            if (syncdelay != 0) {
                st16(c + SOUNDBIOS_CHANNEL.lfo_phase, 0);
                st8(c + SOUNDBIOS_CHANNEL.lfo_sample_valid, 0);
                st16(c + SOUNDBIOS_CHANNEL.lfo_delay, syncdelay << 2 & 0xffff);
            }
        }
        st16(c + SOUNDBIOS_CHANNEL.wait_, duration);
        if (key == 0x80) {
            st16(c + SOUNDBIOS_CHANNEL.gate, 0);
        } else {
            gate = (duration * ((ldu8(c + SOUNDBIOS_CHANNEL.touch) & 7) + 1) + 7) / 8;
            if (gate == 0) {
                gate = 1;
            }
            if (gate > duration) {
                gate = duration;
            }
            st16(c + SOUNDBIOS_CHANNEL.gate, gate);
            sb_noteon(ch, key);
        }
    }

    /**
     * 現在のキー状態を維持したまま、指定時間だけ次の処理を待機させる
     */
    public static void sb_hold(int ch, int duration) {
        int c = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if (duration == 0) {
            duration = ldu8(c + SOUNDBIOS_CHANNEL.length);
        }
        if (duration == 0) {
            duration = 1;
        }
        // HOLD中は現在のKey ON/OFF状態を明示的に保持するため、HOLD区間中は
        // 保留中のNOTEゲートOFFを取り消す。
        st16(c + SOUNDBIOS_CHANNEL.gate, 0);
        st16(c + SOUNDBIOS_CHANNEL.wait_, duration);
    }

    /**
     * 現在のLFO位相と波形設定から正規化した変調波形値を生成
     */
    public static int sb_lfowave(int c, int ch, int wrapped) {
        int phase = 0;
        int wave = 0;
        int v = 0;
        int seed = 0;
        phase = ldu16(c + SOUNDBIOS_CHANNEL.lfo_phase) & 0x3fff;
        wave = ldu16(c + SOUNDBIOS_CHANNEL.params + 20) & 0xff & 3;
        switch (wave) {
        case 0:
            v = (phase >> 6) - 128;
            break;
        case 1:
            v = phase < 0x2000 ? 127 : -128;
            break;
        case 2:
            if (phase < 0x2000) {
                v = (phase >> 5) - 128;
            } else {
                v = 383 - (phase >> 5);
            }
            break;
        default:
            if (wrapped != 0 || ldu8(c + SOUNDBIOS_CHANNEL.lfo_sample_valid) == 0) {
                seed = (lds16(c + SOUNDBIOS_CHANNEL.lfo_sample) & 0xffff) + (0x41 + ch * 37 & 0xffff) & 0xffff;
                seed = seed * 109 + 89 & 0xffff;
                st16(c + SOUNDBIOS_CHANNEL.lfo_sample, (seed & 0xff) - 128);
                st8(c + SOUNDBIOS_CHANNEL.lfo_sample_valid, 1);
            }
            v = lds16(c + SOUNDBIOS_CHANNEL.lfo_sample);
            break;
        }
        return (short) v;
    }

    /**
     * LFO停止時に周波数と音量を変調前の基準値へ戻す
     */
    public static void sb_restore_lfo_base(int ch) {
        int c = 0;
        int psgch = 0;
        int period = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if (ldu8(c + SOUNDBIOS_CHANNEL.keyon) == 0) {
            return;
        }
        if (Integer.compareUnsigned(ch, 3) < 0) {
            sb_regwrite(0xa4 + ch, (ldu8(c + SOUNDBIOS_CHANNEL.block) << 3 | ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) >> 8 & 7) & 0xff);
            sb_regwrite(0xa0 + ch, ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) & 0xff);
            sb_apply_volume(ch);
        } else {
            psgch = ch - 3;
            period = ldu16(c + SOUNDBIOS_CHANNEL.base_fnum);
            sb_regwrite(psgch * 2, period & 0xff);
            sb_regwrite(psgch * 2 + 1, period >> 8 & 0x0f);
            sb_regwrite(0x08 + psgch, ldu8(c + SOUNDBIOS_CHANNEL.ssg_level));
        }
    }

    /**
     * 1回分のLFO位相を進め、ピッチ/振幅変調を音源へ反映
     */
    public static void sb_lfotick(int ch) {
        int c = 0;
        int oldphase = 0;
        int speed = 0;
        int wrapped = 0;
        int wave = 0;
        int fine = 0;
        int coarse = 0;
        int depth = 0;
        int fnum = 0;
        int amp = 0;
        int level = 0;
        int op = 0;
        int carriers = 0;
        int tl = 0;
        int psgch = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if (ldu8(c + SOUNDBIOS_CHANNEL.lfo) == 0) {
            return;
        }
        speed = ldu16(c + SOUNDBIOS_CHANNEL.params + 40) & 0x3fff;
        if (speed == 0) {
            return;
        }
        // SYNC_LFOは16ms単位の待ち時間。SYNC=0では非同期の
        // フリーランニングLFOとする。
        if (ldu16(c + SOUNDBIOS_CHANNEL.lfo_delay) != 0) {
            st16(c + SOUNDBIOS_CHANNEL.lfo_delay, ldu16(c + SOUNDBIOS_CHANNEL.lfo_delay) - 1 & 0xffff);
            return;
        }
        oldphase = ldu16(c + SOUNDBIOS_CHANNEL.lfo_phase);
        st16(c + SOUNDBIOS_CHANNEL.lfo_phase, ldu16(c + SOUNDBIOS_CHANNEL.lfo_phase) + speed & 0x3fff);
        wrapped = ldu16(c + SOUNDBIOS_CHANNEL.lfo_phase) < oldphase ? 1 : 0;
        // Key-OFFだけでは非同期LFOを停止しない
        wave = sb_lfowave(c, ch, wrapped);
        fine = (byte) (ldu16(c + SOUNDBIOS_CHANNEL.params + 50) & 0xff);
        coarse = ldu16(c + SOUNDBIOS_CHANNEL.params + 70) & 0x0f;
        // PMODは変調深度、PMOSはチャネル単位の感度
        depth = fine * coarse;
        if (Integer.compareUnsigned(ch, 3) < 0) {
            fnum = ldu16(c + SOUNDBIOS_CHANNEL.base_fnum);
            if (depth != 0) {
                if (ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) != 0) {
                    fnum = ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) + ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) * depth * wave / (128 * 4096);
                    if (fnum < 1) {
                        fnum = 1;
                    }
                    if (fnum > 0x7ff) {
                        fnum = 0x7ff;
                    }
                }
                // 未初期化のbase_fnumは0のままとする
                sb_regwrite(0xa4 + ch, (ldu8(c + SOUNDBIOS_CHANNEL.block) << 3 | fnum >> 8 & 7) & 0xff);
                sb_regwrite(0xa0 + ch, fnum & 0xff);
            }
            carriers = sb_carriermask(ldu16(c + SOUNDBIOS_CHANNEL.params) & 0xff);
            fine = (byte) (ldu16(c + SOUNDBIOS_CHANNEL.params + 60) & 0xff);
            // 深度0のオペレータも基準値へ戻るよう全オペレータのTLを更新する
            for (op = 0; Integer.compareUnsigned(op, 4) < 0; op++) {
                coarse = ldu16(c + SOUNDBIOS_CHANNEL.params + (46 + op) * 2) & 0x0f;
                if ((carriers & 1 << op) != 0 && ldu8(c + SOUNDBIOS_CHANNEL.volume_valid) != 0) {
                    level = ldu8(c + SOUNDBIOS_CHANNEL.volume) & 0x7f;
                } else {
                    level = ldu16(c + SOUNDBIOS_CHANNEL.params + (26 + op) * 2) & 0x7f;
                }
                // AMODは細かい変調深度、AMOSはオペレータ単位の粗い感度
                amp = fine * coarse;
                level += amp * wave / (128 * 128);
                if (level < 0) {
                    level = 0;
                }
                if (level > 0x7f) {
                    level = 0x7f;
                }
                tl = 0x7f - level;
                sb_regwrite(0x40 + ldu8(sb_opoff + op) + ch, tl & 0xff);
            }
        } else if (depth != 0) {
            psgch = ch - 3;
            fnum = ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) - ldu16(c + SOUNDBIOS_CHANNEL.base_fnum) * depth * wave / (128 * 4096);
            if (fnum < 1) {
                fnum = 1;
            }
            if (fnum > 0x0fff) {
                fnum = 0x0fff;
            }
            sb_regwrite(psgch * 2, fnum & 0xff);
            sb_regwrite(psgch * 2 + 1, fnum >> 8 & 0x0f);
        }
    }

    /**
     * 全Sound BIOSチャネルについて1回分のLFO処理を実行
     */
    public static void sb_lfoall() {
        int ch = 0;
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            sb_lfotick(ch);
        }
    }

    /**
     * チャネルのリングPLAYバッファから1バイト取得し、読出位置と残量を進める
     */
    public static int sb_getbyte(int c) {
        int v = 0;
        if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
            return 0;
        }
        v = Cpumem.memr_read8(ldu16(c + SOUNDBIOS_CHANNEL.seg), ldu16(c + SOUNDBIOS_CHANNEL.start) + ldu16(c + SOUNDBIOS_CHANNEL.ptr) & 0xffff);
        st16(c + SOUNDBIOS_CHANNEL.ptr, ldu16(c + SOUNDBIOS_CHANNEL.ptr) + 1 & 0xffff);
        if (ldu16(c + SOUNDBIOS_CHANNEL.capacity) != 0 && ldu16(c + SOUNDBIOS_CHANNEL.ptr) >= ldu16(c + SOUNDBIOS_CHANNEL.capacity)) {
            st16(c + SOUNDBIOS_CHANNEL.ptr, 0);
        }
        st16(c + SOUNDBIOS_CHANNEL.remain, ldu16(c + SOUNDBIOS_CHANNEL.remain) - 1 & 0xffff);
        return v;
    }

    /**
     * PLAYバッファからリトルエンディアンの16ビット値を取得
     */
    public static int sb_getword(int c) {
        int lo = 0;
        int hi = 0;
        lo = sb_getbyte(c);
        hi = sb_getbyte(c);
        return (lo | hi << 8) & 0xffff;
    }

    /**
     * PLAYバッファ残量をしきい値と比較し、必要ならコールバック要求を保留
     */
    public static void sb_checkcallback(int ch) {
        int c = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        if ((ldu16(c + SOUNDBIOS_CHANNEL.callback_cond) & 0x8000) == 0) {
            return;
        }
        // SET INT CONDはディレイドコマンドのバッファ消費を反映した後に判定する。
        // 有効バイト数が設定しきい値以下で、未処理のコールバックがなければ
        // コールバック要求を発生させる。
        if (ldu16(c + SOUNDBIOS_CHANNEL.remain) <= (ldu16(c + SOUNDBIOS_CHANNEL.callback_cond) & 0x7fff) && ldu8(c + SOUNDBIOS_CHANNEL.callback_pending) == 0) {
            st8(c + SOUNDBIOS_CHANNEL.callback_pending, 1);
        }
    }

    /**
     * PLAYバッファを使い切ったチャネルの演奏処理を終了状態にする
     */
    public static void sb_finish(int ch) {
        int c = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        st8(c + SOUNDBIOS_CHANNEL.active, 0);
        st16(c + SOUNDBIOS_CHANNEL.wait_, 0);
        st16(c + SOUNDBIOS_CHANNEL.gate, 0);
    }

    /**
     * PLAYバッファのディレイドコマンドを、待ち時間が発生するまで順に解釈
     */
    public static void sb_parse(int ch) {
        int c = 0;
        int cmd = 0;
        int a = 0;
        int b = 0;
        int off = 0;
        int seg = 0;
        int value = 0;
        if (Integer.compareUnsigned(ch, 6) >= 0) {
            return;
        }
        c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
        while (ldu8(c + SOUNDBIOS_CHANNEL.active) != 0 && ldu16(c + SOUNDBIOS_CHANNEL.wait_) == 0) {
            if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
                sb_finish(ch);
                break;
            }
            cmd = sb_getbyte(c);
            // SSGではREST(80h)未満の拡張音程範囲も受け付ける
            if (cmd == 0x80 || cmd <= 0x60 || Integer.compareUnsigned(ch, 3) >= 0 && cmd < 0x80) {
                a = ldu16(c + SOUNDBIOS_CHANNEL.remain) != 0 ? sb_getbyte(c) : 0;
                sb_note(ch, cmd, a);
                sb_checkcallback(ch);
                break;
            }
            switch (cmd) {
            case 0x81:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) < 2) {
                    sb_finish(ch);
                    break;
                }
                a = sb_getbyte(c);
                b = sb_getbyte(c);
                sb_userregwrite(a, b);
                break;
            case 0x82:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
                    sb_finish(ch);
                    break;
                }
                st8(c + SOUNDBIOS_CHANNEL.touch, sb_getbyte(c) & 7);
                break;
            case 0x83:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
                    sb_finish(ch);
                    break;
                }
                st8(c + SOUNDBIOS_CHANNEL.length, sb_getbyte(c));
                break;
            case 0x84:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
                    sb_finish(ch);
                    break;
                }
                a = sb_getbyte(c);
                if (a != 0) {
                    st8(soundbiosemu + SOUNDBIOSEMU.tempo, a);
                }
                st16(soundbiosemu + SOUNDBIOSEMU.tempo_accum, 0);
                break;
            case 0x85:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) < 5) {
                    sb_finish(ch);
                    break;
                }
                a = sb_getbyte(c);
                off = sb_getword(c);
                seg = sb_getword(c);
                sb_loadparams(ch, seg, off, a);
                break;
            case 0x86:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) < 3) {
                    sb_finish(ch);
                    break;
                }
                a = sb_getbyte(c);
                value = sb_getword(c);
                sb_setparam(ch, a, value);
                break;
            case 0x87:
                st8(c + SOUNDBIOS_CHANNEL.lfo, 1);
                st16(c + SOUNDBIOS_CHANNEL.lfo_phase, 0);
                st8(c + SOUNDBIOS_CHANNEL.lfo_sample_valid, 0);
                st16(c + SOUNDBIOS_CHANNEL.lfo_delay, 0);
                break;
            case 0x88:
                st8(c + SOUNDBIOS_CHANNEL.lfo, 0);
                sb_restore_lfo_base(ch);
                break;
            case 0x89:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
                    sb_finish(ch);
                    break;
                }
                a = sb_getbyte(c);
                sb_hold(ch, a);
                break;
            case 0x8a:
                if (ldu16(c + SOUNDBIOS_CHANNEL.remain) == 0) {
                    sb_finish(ch);
                    break;
                }
                a = sb_getbyte(c) & 0x7f;
                if (Integer.compareUnsigned(ch, 3) < 0) {
                    st8(c + SOUNDBIOS_CHANNEL.volume, a);
                    st8(c + SOUNDBIOS_CHANNEL.volume_valid, 1);
                    sb_apply_volume(ch);
                }
                break;
            default:
                sb_finish(ch);
                break;
            }
            sb_checkcallback(ch);
        }
    }

    /**
     * テンポに従って1Step分のgate/waitとPLAYコマンド処理を進める。
     */
    public static void sb_metrotick() {
        int ch = 0;
        int c = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) != 0) {
            return;
        }
        // テンポ120ではTimer-A 1回の処理で音楽上のStep Timeを1つ進める
        st16(soundbiosemu + SOUNDBIOSEMU.tempo_accum, ldu16(soundbiosemu + SOUNDBIOSEMU.tempo_accum) + ldu8(soundbiosemu + SOUNDBIOSEMU.tempo) & 0xffff);
        if (ldu16(soundbiosemu + SOUNDBIOSEMU.tempo_accum) < 120) {
            return;
        }
        st16(soundbiosemu + SOUNDBIOSEMU.tempo_accum, ldu16(soundbiosemu + SOUNDBIOSEMU.tempo_accum) % 120);
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            if (ldu16(c + SOUNDBIOS_CHANNEL.gate) != 0) {
                st16(c + SOUNDBIOS_CHANNEL.gate, ldu16(c + SOUNDBIOS_CHANNEL.gate) - 1 & 0xffff);
                if (ldu16(c + SOUNDBIOS_CHANNEL.gate) == 0 && ldu8(c + SOUNDBIOS_CHANNEL.keyon) != 0) {
                    sb_keyoff(ch);
                }
            }
            if (ldu16(c + SOUNDBIOS_CHANNEL.wait_) != 0) {
                st16(c + SOUNDBIOS_CHANNEL.wait_, ldu16(c + SOUNDBIOS_CHANNEL.wait_) - 1 & 0xffff);
            }
            if (ldu8(c + SOUNDBIOS_CHANNEL.active) != 0 && ldu16(c + SOUNDBIOS_CHANNEL.wait_) == 0) {
                sb_parse(ch);
            }
        }
        if (sb_anytrack() == 0) {
            st8(soundbiosemu + SOUNDBIOSEMU.playing, 0);
            sb_timerupdate(1 == 0 ? 1 : 0);
        }
    }

    /**
     * 保留中のバッファ空きコールバックをゲストコードへディスパッチ
     */
    public static void sb_callback(int save_context) {
        int ch = 0;
        int c = 0;
        int nextip = 0;
        int nextcs = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) != 0) {
            return;
        }
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            if (ldu8(c + SOUNDBIOS_CHANNEL.callback_pending) == 0) {
                continue;
            }
            st8(c + SOUNDBIOS_CHANNEL.callback_pending, 0);
            if ((ldu16(c + SOUNDBIOS_CHANNEL.callback_cond) & 0x8000) == 0 || ldu16(c + SOUNDBIOS_CHANNEL.callback_seg) == 0 && ldu16(c + SOUNDBIOS_CHANNEL.callback_off) == 0) {
                continue;
            }
            // バッファ空き処理はタイマIRQ中からAX=チャネル、BX=有効バイト数で呼び出す。
            // コールバック側ではその他のレジスタを保存する必要がないため、割り込まれた
            // プログラムのレジスタはSound BIOS側で保護する。
            // 同じIRQ中の最初のコールバックだけで保存し、継続フックから呼ぶ2個目以降は
            // 同じ保存フレームを共有する。
            if (save_context != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
            }
            // コールバックのRETFは固定の継続フックへ戻す。CPUコアごとのフック命令
            // 実行時IPの差に依存せず、最後に保存レジスタを復元してIRETできる。
            nextcs = sb_gethookseg();
            nextip = 0x2e0c - 0x2e00;
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
            Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), nextcs);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
            Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), nextip);
            // 公開されているコールバック入口状態
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, ch & 0xffff);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(c + SOUNDBIOS_CHANNEL.callback_cond) & 0x7fff);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, ldu16(c + SOUNDBIOS_CHANNEL.callback_seg));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, ldu16(c + SOUNDBIOS_CHANNEL.callback_off));
            break;
        }
    }

    /**
     * Sound BIOS以前に登録されていたIRQハンドラへ処理をチェーン
     */
    public static void sb_chainirq() {
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, ldu16(soundbiosemu + SOUNDBIOSEMU.old_irq_seg));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w, ldu16(soundbiosemu + SOUNDBIOSEMU.old_irq_off));
    }

    /**
     * 固定周期側でALL STOP/CONT PLAYとLFOのハードウェア制御を進める
     */
    public static void sb_hardtick() {
        int ch = 0;
        int c = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.stop_request) != 0 && ldu8(soundbiosemu + SOUNDBIOSEMU.paused) == 0) {
            for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
                c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
                if (ldu8(c + SOUNDBIOS_CHANNEL.keyon) != 0) {
                    st8(soundbiosemu + SOUNDBIOSEMU.saved_keys, ldu8(soundbiosemu + SOUNDBIOSEMU.saved_keys) | 1 << ch & 0xff);
                } else {
                    st8(soundbiosemu + SOUNDBIOSEMU.saved_keys, ldu8(soundbiosemu + SOUNDBIOSEMU.saved_keys) & (~(1 << ch) & 0xff));
                }
                st8(c + SOUNDBIOS_CHANNEL.saved_keymask, ldu8(c + SOUNDBIOS_CHANNEL.keymask));
                if (ldu8(c + SOUNDBIOS_CHANNEL.keyon) != 0) {
                    sb_hwkeyoff(ch);
                }
            }
            st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 0);
            st8(soundbiosemu + SOUNDBIOSEMU.resume_request, 0);
            st8(soundbiosemu + SOUNDBIOSEMU.paused, 1);
            sb_timerupdate(1 == 0 ? 1 : 0);
            return;
        }
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.resume_request) != 0) {
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) != 0) {
                for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
                    sb_hwkeyrestore(ch);
                }
                st8(soundbiosemu + SOUNDBIOSEMU.paused, 0);
            }
            st8(soundbiosemu + SOUNDBIOSEMU.resume_request, 0);
            st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 0);
            sb_timerupdate(1 == 0 ? 1 : 0);
        }
    }

    /**
     * OPNタイマIRQを判定し、Step処理・LFO・コールバック・EOIを実行
     */
    public static void sb_timerirq() {
        int status = 0;
        int mode = 0;
        int loads = 0;
        int enables = 0;
        int reset = 0;
        int doa = 0;
        int dob = 0;
        int handled = 0;
        int sharedpcm = 0;
        status = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.status);
        doa = ldu8(soundbiosemu + SOUNDBIOSEMU.timer_a_running) != 0 && (status & 0x01) != 0 ? 1 : 0;
        dob = ldu8(soundbiosemu + SOUNDBIOSEMU.timer_b_running) != 0 && (status & 0x02) != 0 ? 1 : 0;
        handled = doa != 0 || dob != 0 ? 1 : 0;
        sharedpcm = ldu8(Fmboard.g_pcm86 + _PCM86.irq) == ldu8(soundbiosemu + SOUNDBIOSEMU.irq) && ldu8(Fmboard.g_pcm86 + _PCM86.irqflag) != 0 ? 1 : 0;
        if (handled != 0) {
            // 発生したタイマフラグを確認応答し、タイマ許可状態を復元する
            mode = ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.reg + 0x27) & 0xc0;
            loads = 0;
            enables = 0;
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.timer_a_running) != 0) {
                loads = loads | 0x01;
                enables = enables | 0x04;
            }
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.timer_b_running) != 0) {
                loads = loads | 0x02;
                enables = enables | 0x08;
            }
            reset = 0;
            if (doa != 0) {
                reset = reset | 0x10;
            }
            if (dob != 0) {
                reset = reset | 0x20;
            }
            sb_hwregwrite(0x27, mode | loads);
            sb_hwregwrite(0x27, mode | loads | reset);
            sb_hwregwrite(0x27, mode | loads | enables);
            if (doa != 0) {
                sb_metrotick();
            }
            if (dob != 0) {
                // 4ms LFO更新より先にSTOP/CONTを処理する
                sb_hardtick();
                if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) == 0) {
                    sb_lfoall();
                }
            }
        }
        if (handled == 0 || sharedpcm != 0) {
            sb_chainirq();
            return;
        }
        sb_eoi();
        // PLAYバッファ空きコールバックはテンポクロック側で処理する。Timer-Bは独立した
        // 4msハードウェア/LFOクロックなので、このコールバックは発生させない。
        if (doa != 0) {
            sb_callback(1 == 1 ? 1 : 0);
        }
    }

    /**
     * 呼び出し側が用意した256バイトの公開共通制御情報領域を初期化
     */
    public static void sb_clear_common_area(int workseg) {
        int off = 0;
        for (off = 0; Integer.compareUnsigned(off, 0x100) < 0; off++) {
            Cpumem.memr_write8(workseg, off & 0xffff, 0);
        }
    }

    /**
     * Sound BIOSの作業領域・音源・既定値・IRQ環境を初期化
     */
    public static void sb_init() {
        final int fp = enter(48);
        int ch = 0;
        int workseg = 0;
        final int buffer = fp + 0;
        int c = 0;
        workseg = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg);
        // INITIALIZEでは呼び出し側が用意したPLAYバッファ位置/長さだけを退避し、
        // その後256バイトの公開共通領域を初期化する。
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            Cpumem.memr_reads(workseg, ch * 0x20 & 0xffff, buffer + ch * SBEMU_BUFFER_INFO.SIZEOF, SBEMU_BUFFER_INFO.SIZEOF);
        }
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.irq_hooked) != 0) {
            sb_unhookirq();
        }
        Libc.memset(soundbiosemu, 0, SOUNDBIOSEMU.SIZEOF);
        st16(soundbiosemu + SOUNDBIOSEMU.workseg, workseg);
        st8(soundbiosemu + SOUNDBIOSEMU.tempo, 120);
        st8(soundbiosemu + SOUNDBIOSEMU.initialized, 1);
        sb_clear_common_area(workseg);
        sb_clear_local_area(workseg);
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            st16(c + SOUNDBIOS_CHANNEL.seg, ldu16(buffer + ch * SBEMU_BUFFER_INFO.SIZEOF + SBEMU_BUFFER_INFO.seg));
            st16(c + SOUNDBIOS_CHANNEL.start, ldu16(buffer + ch * SBEMU_BUFFER_INFO.SIZEOF + SBEMU_BUFFER_INFO.start));
            st16(c + SOUNDBIOS_CHANNEL.capacity, ldu16(buffer + ch * SBEMU_BUFFER_INFO.SIZEOF + SBEMU_BUFFER_INFO.capacity));
            st16(c + SOUNDBIOS_CHANNEL.ptr, 0);
            st16(c + SOUNDBIOS_CHANNEL.remain, 0);
            st8(c + SOUNDBIOS_CHANNEL.length, 48);
            st8(c + SOUNDBIOS_CHANNEL.touch, 7);
            st8(c + SOUNDBIOS_CHANNEL.volume, 0x7f);
            st8(c + SOUNDBIOS_CHANNEL.key, 0x80);
            // INITIALIZE後の音色パラメータは未定義なので、エミュレータ私有領域は
            // 決定的な値に初期化するがOPNへは適用しない。
            Libc.memset(c + SOUNDBIOS_CHANNEL.params, 0, 100);
        }
        // 残存しているSound BIOSタイマを停止し、BIOS管理下の発音を消音する
        // INITIALIZE後はOPNチャネル3の特殊/CSMモードも無効にする
        sb_hwregwrite(0x27, 0x30);
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            sb_keyoff(ch);
        }
        sb_soundinitregs();
        sb_hookirq();
        sb_timerupdate(1 == 1 ? 1 : 0);
        leave(fp + 48);
    }

    /**
     * チャネルのPLAYリングバッファ内の指定位置へ1バイト書き込む
     */
    public static void sb_putplaybyte(int c, int pos, int value) {
        Cpumem.memr_write8(ldu16(c + SOUNDBIOS_CHANNEL.seg), ldu16(c + SOUNDBIOS_CHANNEL.start) + pos & 0xffff, value);
    }

    /**
     * PLAYパラメータリストから各チャネルのデータをPLAYバッファへ追加
     */
    public static void sb_play() {
        int ch = 0;
        int i = 0;
        int songseg = 0;
        int srcoff = 0;
        int length = 0;
        int freebytes = 0;
        int writepos = 0;
        int c = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) == 0) {
            return;
        }
        songseg = Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            srcoff = Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 + ch * 4 & 0xffff);
            length = Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 6 + ch * 4 & 0xffff);
            if (length == 0 || ldu16(c + SOUNDBIOS_CHANNEL.capacity) == 0) {
                continue;
            }
            if (ldu16(c + SOUNDBIOS_CHANNEL.remain) > ldu16(c + SOUNDBIOS_CHANNEL.capacity)) {
                st16(c + SOUNDBIOS_CHANNEL.remain, ldu16(c + SOUNDBIOS_CHANNEL.capacity));
            }
            freebytes = ldu16(c + SOUNDBIOS_CHANNEL.capacity) - ldu16(c + SOUNDBIOS_CHANNEL.remain) & 0xffff;
            // 規定を超えるブロックは仕様外なので、壊れたゲストデータでメモリ範囲外へ
            // 進まないよう利用可能サイズへ制限する。
            if (length > freebytes) {
                length = freebytes;
            }
            writepos = ldu16(c + SOUNDBIOS_CHANNEL.ptr) + ldu16(c + SOUNDBIOS_CHANNEL.remain) & 0xffff;
            if (ldu16(c + SOUNDBIOS_CHANNEL.capacity) != 0) {
                writepos = writepos % ldu16(c + SOUNDBIOS_CHANNEL.capacity) & 0xffff;
            }
            for (i = 0; Integer.compareUnsigned(i, length) < 0; i++) {
                sb_putplaybyte(c, writepos, Cpumem.memr_read8(songseg, srcoff + i & 0xffff));
                writepos = writepos + 1 & 0xffff;
                if (writepos >= ldu16(c + SOUNDBIOS_CHANNEL.capacity)) {
                    writepos = 0;
                }
            }
            st16(c + SOUNDBIOS_CHANNEL.remain, ldu16(c + SOUNDBIOS_CHANNEL.remain) + length & 0xffff);
            if (ldu16(c + SOUNDBIOS_CHANNEL.remain) != 0) {
                st8(c + SOUNDBIOS_CHANNEL.active, 0xff);
            }
            st8(c + SOUNDBIOS_CHANNEL.callback_pending, 0);
        }
        // PLAYはALL STOP後のインターバル割り込みも再開する
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) != 0) {
            st8(soundbiosemu + SOUNDBIOSEMU.resume_request, 1);
        } else {
            st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 0);
        }
        if (sb_anytrack() != 0) {
            st8(soundbiosemu + SOUNDBIOSEMU.playing, 1);
        }
        sb_hookirq();
        sb_timerupdate(1 == 1 ? 1 : 0);
    }

    /**
     * 演奏を停止し、指定モードに応じてバッファ状態や既定値をクリア
     */
    public static void sb_clear(int mode) {
        int ch = 0;
        int c = 0;
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) == 0) {
            return;
        }
        if (mode == 1) {
            sb_clear_common_area(ldu16(soundbiosemu + SOUNDBIOSEMU.workseg));
        }
        for (ch = 0; Integer.compareUnsigned(ch, 6) < 0; ch++) {
            sb_keyoff(ch);
            c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
            st16(c + SOUNDBIOS_CHANNEL.ptr, 0);
            st16(c + SOUNDBIOS_CHANNEL.remain, 0);
            st16(c + SOUNDBIOS_CHANNEL.wait_, 0);
            st16(c + SOUNDBIOS_CHANNEL.gate, 0);
            st8(c + SOUNDBIOS_CHANNEL.active, 0);
            st8(c + SOUNDBIOS_CHANNEL.callback_pending, 0);
            st8(c + SOUNDBIOS_CHANNEL.saved_keymask, 0);
            if (mode == 1) {
                Libc.memset(c + SOUNDBIOS_CHANNEL.public_reserved, 0, 12);
                st16(c + SOUNDBIOS_CHANNEL.callback_cond, 0);
                st16(c + SOUNDBIOS_CHANNEL.callback_off, 0);
                st16(c + SOUNDBIOS_CHANNEL.callback_seg, 0);
                st8(c + SOUNDBIOS_CHANNEL.length, 48);
                st8(c + SOUNDBIOS_CHANNEL.touch, 7);
            }
        }
        if (mode == 1) {
            st8(soundbiosemu + SOUNDBIOSEMU.tempo, 120);
        }
        st8(soundbiosemu + SOUNDBIOSEMU.playing, 0);
        st8(soundbiosemu + SOUNDBIOSEMU.paused, 0);
        st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 0);
        st8(soundbiosemu + SOUNDBIOSEMU.resume_request, 0);
        st16(soundbiosemu + SOUNDBIOSEMU.tempo_accum, 0);
        st8(soundbiosemu + SOUNDBIOSEMU.saved_keys, 0);
        sb_timerupdate(1 == 1 ? 1 : 0);
        sb_unhookirq();
    }

    /**
     * CPUレジスタで渡されたSound BIOS機能番号を対応するHLE処理へ転送
     */
    public static void sb_command() {
        int ch = 0;
        int index = 0;
        int c = 0;
        switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h)) {
        case 0x00:
            sb_init();
            break;
        case 0x01:
            sb_play();
            break;
        case 0x02:
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) != 0) {
                sb_clear(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l));
            }
            break;
        case 0x10:
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l, sb_regread(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l)));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 0);
            break;
        case 0x11:
            sb_userregwrite(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            break;
        case 0x12:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0) {
                st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.touch, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l) & 7);
            }
            break;
        case 0x13:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0) {
                sb_note(ch, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l));
                st8(soundbiosemu + SOUNDBIOSEMU.playing, 1);
                sb_hookirq();
                sb_timerupdate(1 == 1 ? 1 : 0);
            }
            break;
        case 0x14:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l) != 0) {
                st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.length, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            }
            break;
        case 0x15:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l) != 0) {
                st8(soundbiosemu + SOUNDBIOSEMU.tempo, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            }
            st16(soundbiosemu + SOUNDBIOSEMU.tempo_accum, 0);
            break;
        case 0x16:
            sb_loadparams(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.b + REG32_anon.l));
            sb_timerupdate(1 == 1 ? 1 : 0);
            break;
        case 0x17:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            index = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Integer.compareUnsigned(ch, 6) < 0 && Integer.compareUnsigned(index, 50) < 0 ? ldu16(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.params + index * 2) : 0);
            if (index != 20) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.h, 0);
            }
            break;
        case 0x18:
            sb_setparam(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            break;
        case 0x19:
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) == 0 && ldu8(soundbiosemu + SOUNDBIOSEMU.stop_request) == 0) {
                st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 1);
                st8(soundbiosemu + SOUNDBIOSEMU.resume_request, 0);
                sb_hookirq();
                sb_timerupdate(1 == 1 ? 1 : 0);
            }
            break;
        case 0x1a:
            if (ldu8(soundbiosemu + SOUNDBIOSEMU.paused) != 0) {
                st8(soundbiosemu + SOUNDBIOSEMU.resume_request, 1);
                st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 0);
                sb_hookirq();
                sb_timerupdate(1 == 1 ? 1 : 0);
            } else if (ldu8(soundbiosemu + SOUNDBIOSEMU.stop_request) != 0) {
                // STOP要求がまだタイマ処理境界へ到達していない
                st8(soundbiosemu + SOUNDBIOSEMU.stop_request, 0);
                sb_timerupdate(1 == 1 ? 1 : 0);
            }
            break;
        case 0x1b:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0) {
                c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
                st8(c + SOUNDBIOS_CHANNEL.lfo, 1);
                st16(c + SOUNDBIOS_CHANNEL.lfo_phase, 0);
                st8(c + SOUNDBIOS_CHANNEL.lfo_sample_valid, 0);
                st16(c + SOUNDBIOS_CHANNEL.lfo_delay, 0);
                sb_hookirq();
                sb_timerupdate(1 == 1 ? 1 : 0);
            }
            break;
        case 0x1c:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0) {
                c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
                st8(c + SOUNDBIOS_CHANNEL.lfo, 0);
                sb_restore_lfo_base(ch);
                sb_timerupdate(1 == 1 ? 1 : 0);
            }
            break;
        case 0x1d:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0) {
                c = soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF;
                // 文献ではCXとなっているが、テストソフトによる実機確認の結果としてDXを採用
                st16(c + SOUNDBIOS_CHANNEL.callback_cond, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(c + SOUNDBIOS_CHANNEL.callback_off, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                st16(c + SOUNDBIOS_CHANNEL.callback_seg, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                st8(c + SOUNDBIOS_CHANNEL.callback_pending, 0);
            }
            break;
        case 0x1e:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 6) < 0) {
                sb_hold(ch, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l));
                st8(soundbiosemu + SOUNDBIOSEMU.playing, 1);
                sb_hookirq();
                sb_timerupdate(1 == 1 ? 1 : 0);
            }
            break;
        case 0x1f:
            ch = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
            if (Integer.compareUnsigned(ch, 3) < 0) {
                st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.volume, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.b + REG32_anon.l) & 0x7f);
                st8(soundbiosemu + SOUNDBIOSEMU.ch + ch * SOUNDBIOS_CHANNEL.SIZEOF + SOUNDBIOS_CHANNEL.volume_valid, 1);
                sb_apply_volume(ch);
            }
            break;
        default:
            break;
        }
    }

    /**
     * Sound ROM/HLEのIRQ占有を解除し、Sound ROM管理状態をリセット
     */
    public static void soundrom_reset() {
        // HLEが取得したIRQベクタとPICマスクを、ROMを無効化する前に元へ戻す。
        if (ld32(soundrom + SOUNDROM.address) != 0 && lds8(soundrom + SOUNDROM.name) == 0 && sb_state_load() != 0) {
            sb_clear(0);
            sb_state_invalidate();
        }
        Libc.memset(soundbiosemu, 0, SOUNDBIOSEMU.SIZEOF);
        Libc.memset(soundrom, 0, SOUNDROM.SIZEOF);
    }

    /**
     * エミュレーションSound BIOS ROMの各HLE入口を現在のCPU用フック命令へ置き換え
     */
    public static void soundrom_patchhookinst() {
        int inst = 0;
        if (ld32(soundrom + SOUNDROM.address) == 0 || lds8(soundrom + SOUNDROM.name) != 0) {
            return;
        }
        inst = sb_hookinst();
        st8(Cpumem.mem + (ld32(soundrom + SOUNDROM.address) + 0x0000), inst);
        st8(Cpumem.mem + (ld32(soundrom + SOUNDROM.address) + 0x2e08), inst);
        st8(Cpumem.mem + (ld32(soundrom + SOUNDROM.address) + 0x2e0a), inst);
        st8(Cpumem.mem + (ld32(soundrom + SOUNDROM.address) + 0x2e0c), inst);
    }

    /**
     * 外部SOUND.ROMを読み込み、存在しなければエミュレーションSound BIOS用を配置
     */
    public static void soundrom_load(int address, int primary) {
        final int fp = enter(32);
        // SOUND.ROM未配置時にCPUフックへ制御を渡す最小ROMイメージ。
        final int defsoundbios = fp + 0;
        init8(defsoundbios,
                0x01, 0x00, 0x00, 0x00, 0xd2, 0x00, 0x08, 0x00, 0x90, 0xcf, 0x90, 0xcf, 0x90, 0x07, 0x1f, 0x5d,
                0x5f, 0x5e, 0x5a, 0x59, 0x5b, 0x58, 0xcf);
        Libc.memset(soundbiosemu, 0, SOUNDBIOSEMU.SIZEOF);
        // HLE無効時にSound BIOSエントリ情報だけを提供する最小ROMイメージ。
        if (primary != 0) {
            if (loadsoundrom(address, primary) == Common_h.SUCCESS) {
                leave(fp + 32);
                return;
            }
        }
        if (loadsoundrom(address, 0) == Common_h.SUCCESS) {
            leave(fp + 32);
            return;
        }
        // メモリ上には公開エントリ情報と、CPUコアがHLE入口として識別するスタブを置く。
        // API/IRQはフック処理後にIRETし、CB継続はゲストコールバックがRETFした後に
        // 割り込み元レジスタを復元してIRETする。
        st8(Cpumem.mem + (address + 0x0000), 0x90);
        st8(Cpumem.mem + (address + 0x0000 + 1), 0xcb);
        Libc.memcpy(Cpumem.mem + address + 0x2e00, defsoundbios, 23);
        st8(soundrom + SOUNDROM.name, 0);
        st32(soundrom + SOUNDROM.address, address);
        soundrom_patchhookinst();
        leave(fp + 32);
    }

    /**
     * 設定されたスイッチ位置からSound ROM配置先を選択しロードまたは無効化
     */
    public static void soundrom_loadex(int sw, int primary) {
        if (Integer.compareUnsigned(sw, 4) < 0) {
            soundrom_load(0xc8000 + (sw << 14), primary);
        } else {
            soundrom_reset();
        }
    }

    /**
     * 指定物理アドレスがエミュレーションSound BIOSのHLE入口かどうかを判定
     */
    public static int soundrom_isbiosaddr(int adrs) {
        if (ld32(soundrom + SOUNDROM.address) == 0 || lds8(soundrom + SOUNDROM.name) != 0) {
            return 0;
        }
        return adrs == ld32(soundrom + SOUNDROM.address) + 0x0000 || adrs == ld32(soundrom + SOUNDROM.address) + 0x2e08 || adrs == ld32(soundrom + SOUNDROM.address) + 0x2e0a || adrs == ld32(soundrom + SOUNDROM.address) + 0x2e0c ? 1 : 0;
    }

    /**
     * CPUがSound BIOSフックへ到達した際のAPI/IRQ/コールバック処理を実行
     */
    public static int soundrom_biosfunc(int adrs) {
        int statevalid = 0;
        if (soundrom_isbiosaddr(adrs) == 0) {
            return 0;
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
        // オプションROM初期化エントリでは、公開Sound BIOS入口をINT D2hへ登録する。
        if (adrs == ld32(soundrom + SOUNDROM.address) + 0x0000) {
            sb_int_init();
            return 1;
        }
        // ゲストRAMを状態の正本とし、各HLE入口では処理前に復元、処理後に確定する。
        statevalid = sb_state_load();
        if (adrs == ld32(soundrom + SOUNDROM.address) + 0x2e08) {
            sb_command();
        } else if (adrs == ld32(soundrom + SOUNDROM.address) + 0x2e0c) {
            // ゲストコールバックから戻った後、同じIRQで保留中のコールバックを続けて処理する。
            // 全処理完了後はROM上の継続スタブが割り込み元レジスタを復元する。
            if (statevalid != 0) {
                sb_callback(1 == 0 ? 1 : 0);
            }
        } else {
            if (statevalid == 0) {
                // 状態を復元できないIRQでもEOIを返し、PICを割り込み待ち状態に残さない。
                if (ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq) >= 8 && ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq) <= 15) {
                    Iocore.iocore_out8(0x08, 0x20);
                }
                Iocore.iocore_out8(0x00, 0x20);
                return 1;
            }
            sb_timerirq();
        }
        if (ldu8(soundbiosemu + SOUNDBIOSEMU.initialized) != 0) {
            sb_state_store();
        }
        return 1;
    }
}
