/*
 * Copyright (c) 2026 by Naohide Sano, All rights reserved.
 *
 * Programmed by Naohide Sano
 */

package vavi.apps.np2kai2;

import java.awt.image.BufferedImage;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import vavi.apps.np2kai2.rt.Sdl;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


/**
 * boots a tiny self-made floppy, needs no roms, no window, makes no sound.
 *
 * @author <a href="mailto:umjammer@gmail.com">Naohide Sano</a> (nsano)
 */
class BootTest {

    private static final int SECTOR = 1024;
    private static final int COLOR = 0xffffff;

    /**
     * the boot sector (loaded at 1fc0:0000)
     * <li>fills the first 4 lines of the text vram by reversed spaces (= white boxes)</li>
     * <li>writes the sector itself to cylinder 1, head 0, sector 1 by the disk bios</li>
     */
    private static final int[] BOOT = {
        0xb8, 0x00, 0xa0,               // mov ax,a000h
        0x8e, 0xc0,                     // mov es,ax
        0x31, 0xff,                     // xor di,di
        0xfc,                           // cld
        0xb9, 0x40, 0x01,               // mov cx,320
        0xb8, 0x20, 0x00,               // mov ax,' '
        0xf3, 0xab,                     // rep stosw
        0xbf, 0x00, 0x20,               // mov di,2000h (attribute)
        0xb9, 0x40, 0x01,               // mov cx,320
        0xb8, 0xe5, 0x00,               // mov ax,e5h (white, reverse, visible)
        0xf3, 0xab,                     // rep stosw
        0x0e,                           // push cs
        0x07,                           // pop es
        0xb8, 0x90, 0x55,               // mov ax,5590h (write, 1MB fdd #0)
        0xbb, 0x00, 0x04,               // mov bx,1024
        0xb9, 0x01, 0x03,               // mov cx,0301h (N=3, C=1)
        0xba, 0x01, 0x00,               // mov dx,0001h (H=0, R=1)
        0x31, 0xed,                     // xor bp,bp
        0xcd, 0x1b,                     // int 1bh
        0xeb, 0xfe,                     // jmp $
    };

    @Test
    @Timeout(value = 60, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    @DisplayName("a floppy boots, draws, and is written")
    void boot(@TempDir Path dir) throws Exception {
        Path config = Files.createDirectories(dir.resolve("sdlnp21kai"));
        Files.writeString(config.resolve("np21kai.cfg"), "[NekoProject21kai]\nExMemory = 13\n", StandardCharsets.US_ASCII);
        System.setProperty("java.awt.headless", "true");
        System.setProperty("np2.audio", "none");
        System.setProperty("np2.video", "none");
        System.setProperty("np2.env.XDG_CONFIG_HOME", dir.toString());
        System.setProperty("np2.env.HOME", dir.toString());

        byte[] image = new byte[77 * 2 * 8 * SECTOR];
        for (int i = 0; i < BOOT.length; i++) image[i] = (byte) BOOT[i];
        Path floppy = dir.resolve("boot.hdm");
        Files.write(floppy, image);

        CompletableFuture<Integer> result = CompletableFuture.supplyAsync(() -> Main.run(floppy.toString()));
        boolean drawn = false;
        for (int i = 0; i < 400 && !drawn && !result.isDone(); i++) {
            Thread.sleep(100);
            BufferedImage screen = Sdl.screenshot();
            drawn = screen != null && boxes(screen);
        }
        Thread.sleep(2000); // the disk
        BufferedImage screen = Sdl.screenshot();
        Sdl.postQuit();
        assertEquals(0, result.get(20, TimeUnit.SECONDS));
        assertNotNull(screen);
        assertTrue(drawn, "4 white lines");

        byte[] after = Files.readAllBytes(floppy);
        byte[] written = new byte[SECTOR], expected = new byte[SECTOR];
        System.arraycopy(after, 2 * 8 * SECTOR, written, 0, SECTOR);
        System.arraycopy(image, 0, expected, 0, SECTOR);
        assertArrayEquals(expected, written);
    }

    /** the first 4 text lines are white, below is not */
    private static boolean boxes(BufferedImage screen) {
        int h = screen.getHeight() / 25;
        return (screen.getRGB(320, h * 2) & COLOR) == COLOR && (screen.getRGB(5, h * 4 - h / 2) & COLOR) == COLOR && (screen.getRGB(320, h * 12) & COLOR) == 0;
    }
}
