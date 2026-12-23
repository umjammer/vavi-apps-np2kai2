package vavi.apps.np2kai2.rt;

import java.awt.AWTException;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.font.FontRenderContext;
import java.awt.font.LineMetrics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.LockSupport;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import vavi.apps.np2kai2.struct.SDL_AudioSpec;
import vavi.apps.np2kai2.struct.SDL_Event;
import vavi.apps.np2kai2.struct.SDL_KeyboardEvent;
import vavi.apps.np2kai2.struct.SDL_Keysym;
import vavi.apps.np2kai2.struct.SDL_MouseButtonEvent;
import vavi.apps.np2kai2.struct.SDL_MouseMotionEvent;
import vavi.apps.np2kai2.struct.SDL_PixelFormat;
import vavi.apps.np2kai2.struct.SDL_Surface;

import static java.lang.System.getLogger;
import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * The OS dependent part: the subset of SDL2 and SDL_ttf the ported frontend uses
 * on top of javax.swing and javax.sound.
 * <p>
 * The emulator runs on one thread: the audio callback is called inside {@link #SDL_PollEvent} and
 * {@link #SDL_GetTicks}, not on an audio thread, swing events are queued.
 * </p>
 * system properties
 * <li>np2.volume ... master volume 0 ~ 100 (default 20)</li>
 * <li>np2.audio ... "none": makes no sound (the timing is kept)</li>
 * <li>np2.audio.dump ... file, writes the raw pcm (s16le stereo, before the master volume)</li>
 * <li>np2.video ... "none": opens no window</li>
 * <li>np2.scale ... window size magnification (default 1)</li>
 * <li>np2.mouse.grab ... "false": never confines the mouse pointer</li>
 * <li>np2.keyboard.jis ... true/false, layout of the host keyboard (default: detected)</li>
 */
public final class Sdl {

    private static final Logger logger = getLogger(Sdl.class.getName());

    private Sdl() {}

    private static final int SDL_QUIT = 0x100;
    private static final int SDL_KEYDOWN = 0x300;
    private static final int SDL_KEYUP = 0x301;
    private static final int SDL_MOUSEMOTION = 0x400;
    private static final int SDL_MOUSEBUTTONDOWN = 0x401;
    private static final int SDL_MOUSEBUTTONUP = 0x402;

    private static final int KMOD_LGUI = 0x400;
    private static final int KMOD_RGUI = 0x800;

    private static final int error = cstr("");

    public static int SDL_GetError() { return error; }
    public static int SDL_InitSubSystem(int flags) { return 0; }
    public static void SDL_QuitSubSystem(int flags) {}

    public static void SDL_Quit() {
        SDL_CloseAudio();
        SDL_DestroyWindow(0);
    }

    // ---- timer

    private static final long start = System.nanoTime();

    public static int SDL_GetTicks() {
        pump();
        return (int) ((System.nanoTime() - start) / 1_000_000);
    }

    // ---- event

    /** type, args ... */
    private static final Queue<int[]> events = new ConcurrentLinkedQueue<>();

    /** for automated operation, scancode is of SDL */
    public static void postKey(int scancode, boolean down) { events.add(new int[] {down ? SDL_KEYDOWN : SDL_KEYUP, scancode, 0}); }
    /** button 1: left, 2: middle, 3: right */
    public static void postButton(int button, boolean down, int x, int y) { events.add(new int[] {down ? SDL_MOUSEBUTTONDOWN : SDL_MOUSEBUTTONUP, button, x, y}); }
    public static void postMotion(int x, int y, int dx, int dy) { events.add(new int[] {SDL_MOUSEMOTION, x, y, dx, dy}); }
    public static void postQuit() { events.add(new int[] {SDL_QUIT}); }

    public static int SDL_PollEvent(int e) {
        Libc.sync();
        pump();
        int[] v = events.poll();
        if (v == null) {
            LockSupport.parkNanos(50_000);
            return 0;
        }
        fill(e, 0, SDL_Event.SIZEOF);
        st32(e, v[0]);
        st32(e + 4, (int) ((System.nanoTime() - start) / 1_000_000));
        st32(e + 8, 1);
        switch (v[0]) {
        case SDL_KEYDOWN, SDL_KEYUP -> {
            st8(e + SDL_KeyboardEvent.state, v[0] == SDL_KEYDOWN ? 1 : 0);
            st32(e + SDL_KeyboardEvent.keysym + SDL_Keysym.scancode, v[1]);
            st16(e + SDL_KeyboardEvent.keysym + SDL_Keysym.mod, v[2]);
        }
        case SDL_MOUSEBUTTONDOWN, SDL_MOUSEBUTTONUP -> {
            st8(e + SDL_MouseButtonEvent.button, v[1]);
            st8(e + SDL_MouseButtonEvent.state, v[0] == SDL_MOUSEBUTTONDOWN ? 1 : 0);
            st8(e + SDL_MouseButtonEvent.clicks, 1);
            st32(e + SDL_MouseButtonEvent.x, v[2]);
            st32(e + SDL_MouseButtonEvent.y, v[3]);
        }
        case SDL_MOUSEMOTION -> {
            st32(e + SDL_MouseMotionEvent.x, v[1]);
            st32(e + SDL_MouseMotionEvent.y, v[2]);
            st32(e + SDL_MouseMotionEvent.xrel, v[3]);
            st32(e + SDL_MouseMotionEvent.yrel, v[4]);
        }
        }
        return 1;
    }

    // ---- surface

    public static int SDL_CreateRGBSurface(int flags, int w, int h, int depth, int rm, int gm, int bm, int am) {
        int s = Libc.calloc(1, SDL_Surface.SIZEOF);
        int f = Libc.calloc(1, SDL_PixelFormat.SIZEOF);
        int bpp = (depth + 7) / 8;
        int pitch = (w * bpp + 3) & -4;
        st8(f + SDL_PixelFormat.BitsPerPixel, depth);
        st8(f + SDL_PixelFormat.BytesPerPixel, bpp);
        st32(f + SDL_PixelFormat.Rmask, rm);
        st32(f + SDL_PixelFormat.Gmask, gm);
        st32(f + SDL_PixelFormat.Bmask, bm);
        st32(f + SDL_PixelFormat.Amask, am);
        st32(s + SDL_Surface.format, f);
        st32(s + SDL_Surface.w, w);
        st32(s + SDL_Surface.h, h);
        st32(s + SDL_Surface.pitch, pitch);
        st32(s + SDL_Surface.pixels, Libc.calloc(1, pitch * h + 16));
        st32(s + SDL_Surface.refcount, 1);
        return s;
    }

    public static void SDL_FreeSurface(int s) {
        if (s == 0) return;
        Libc.free(ld32(s + SDL_Surface.pixels));
        Libc.free(ld32(s + SDL_Surface.format));
        Libc.free(s);
    }

    public static int SDL_LockSurface(int s) { return 0; }
    public static void SDL_UnlockSurface(int s) {}

    // ---- video

    private static final boolean headless = "none".equals(System.getProperty("np2.video")) || GraphicsEnvironment.isHeadless();
    private static final double scale = Double.parseDouble(System.getProperty("np2.scale", "1"));

    private static final class Texture {
        final boolean rgb565;
        final BufferedImage image;
        final int[] pixels;
        Texture(boolean rgb565, int w, int h) {
            this.rgb565 = rgb565;
            image = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
        }
    }

    private static final Map<Integer, Texture> textures = new HashMap<>();
    private static int nextTexture = 1;
    /** the image on the screen, guarded by {@link #screenLock} */
    private static BufferedImage screen;
    private static final Object screenLock = new Object();
    private static Texture current;
    private static Window window;

    public static int SDL_CreateWindow(int title, int x, int y, int w, int h, int flags) {
        if (!headless) {
            String t = str(title);
            onEdt(() -> window = new Window(t, w, h));
        }
        return 1;
    }

    private static void onEdt(Runnable r) {
        try {
            SwingUtilities.invokeAndWait(r);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (java.lang.reflect.InvocationTargetException e) {
            throw new IllegalStateException(e.getCause());
        }
    }

    public static void SDL_DestroyWindow(int w) {
        Window o = window;
        window = null;
        if (o != null) SwingUtilities.invokeLater(o::dispose);
    }

    public static void SDL_SetWindowSize(int w, int width, int height) {
        Window o = window;
        if (o != null) SwingUtilities.invokeLater(() -> o.size(width, height));
    }

    public static int SDL_SetWindowFullscreen(int w, int flags) {
        Window o = window;
        if (o != null) SwingUtilities.invokeLater(() -> o.fullscreen(flags != 0));
        return 0;
    }

    public static int SDL_CreateRenderer(int w, int index, int flags) { return 1; }
    public static void SDL_DestroyRenderer(int r) {}
    /** the logical size is always the size of the texture */
    public static int SDL_RenderSetLogicalSize(int r, int w, int h) { return 0; }
    public static int SDL_RenderClear(int r) { return 0; }

    public static int SDL_CreateTexture(int r, int format, int access, int w, int h) {
        textures.put(nextTexture, new Texture(format == 353701890, w, h));
        return nextTexture++;
    }

    public static void SDL_DestroyTexture(int t) { textures.remove(t); }

    public static int SDL_UpdateTexture(int t, int rect, int p, int pitch) {
        Texture x = textures.get(t);
        int w = x.image.getWidth(), h = x.image.getHeight();
        for (int j = 0, d = 0; j < h; j++, p += pitch) {
            if (x.rgb565) {
                for (int i = 0; i < w; i++) {
                    int c = ldu16(p + i * 2);
                    x.pixels[d++] = (c >> 8 & 0xf8 | c >> 13) << 16 | (c >> 3 & 0xfc | c >> 9 & 3) << 8 | c << 3 & 0xf8 | c >> 2 & 7;
                }
            } else {
                for (int i = 0; i < w; i++) x.pixels[d++] = ld32(p + i * 4);
            }
        }
        return 0;
    }

    public static int SDL_RenderCopy(int r, int t, int src, int dst) { current = textures.get(t); return 0; }

    public static void SDL_RenderPresent(int r) {
        Texture t = current;
        if (t == null) return;
        int w = t.image.getWidth(), h = t.image.getHeight();
        synchronized (screenLock) {
            if (screen == null || screen.getWidth() != w || screen.getHeight() != h) screen = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            System.arraycopy(t.pixels, 0, ((DataBufferInt) screen.getRaster().getDataBuffer()).getData(), 0, w * h);
        }
        Window o = window;
        if (o != null) o.view.repaint();
    }

    /** @return a copy of the image on the screen, null when nothing is drawn yet */
    public static BufferedImage screenshot() {
        synchronized (screenLock) {
            if (screen == null) return null;
            BufferedImage i = new BufferedImage(screen.getWidth(), screen.getHeight(), BufferedImage.TYPE_INT_RGB);
            screen.copyData(i.getRaster());
            return i;
        }
    }

    // ---- mouse

    private static volatile boolean relative;

    public static int SDL_ShowCursor(int on) {
        Window o = window;
        if (o != null) SwingUtilities.invokeLater(o::cursor);
        return on;
    }

    public static int SDL_SetRelativeMouseMode(int on) {
        relative = on != 0;
        Window o = window;
        if (o != null) SwingUtilities.invokeLater(o::cursor);
        return 0;
    }

    /** the main window, on the event dispatch thread */
    @SuppressWarnings("serial")
    private static final class Window extends JFrame {

        final JComponent view = new JComponent() {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(Color.black);
                g.fillRect(0, 0, getWidth(), getHeight());
                synchronized (screenLock) {
                    if (screen == null) return;
                    Rectangle r = area();
                    if (r.width % screen.getWidth() != 0) ((Graphics2D) g).setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    g.drawImage(screen, r.x, r.y, r.width, r.height, null);
                }
                Toolkit.getDefaultToolkit().sync();
            }
        };

        private final Cursor blank = Toolkit.getDefaultToolkit().createCustomCursor(new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB), new Point(), "blank");
        private Robot robot;
        /** the pointer is confined: starts by a click, ends by the menu (F11, middle button) or losing the focus */
        private boolean grabbed;
        /** last position on the screen */
        private Point last;
        private final Set<Integer> pressed = new HashSet<>();
        private Boolean jis = System.getProperty("np2.keyboard.jis") == null ? null : Boolean.getBoolean("np2.keyboard.jis");

        Window(String title, int w, int h) {
            super(title);
            setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
            addWindowListener(new WindowAdapter() {
                @Override public void windowClosing(WindowEvent e) { postQuit(); }
            });
            view.setFocusable(true);
            view.setFocusTraversalKeysEnabled(false);
            view.enableInputMethods(false);
            view.setOpaque(true);
            setContentPane(view);
            KeyAdapter ka = new KeyAdapter() {
                @Override public void keyPressed(KeyEvent e) { key(e, true); }
                @Override public void keyReleased(KeyEvent e) { key(e, false); }
            };
            view.addKeyListener(ka);
            view.addFocusListener(new FocusAdapter() {
                @Override public void focusLost(FocusEvent e) {
                    grabbed = false;
                    cursor();
                    for (int c : pressed) postKey(c, false);
                    pressed.clear();
                }
            });
            MouseAdapter ma = new MouseAdapter() {
                @Override public void mousePressed(MouseEvent e) { button(e, true); }
                @Override public void mouseReleased(MouseEvent e) { button(e, false); }
                @Override public void mouseMoved(MouseEvent e) { motion(e); }
                @Override public void mouseDragged(MouseEvent e) { motion(e); }
                @Override public void mouseEntered(MouseEvent e) { last = e.getLocationOnScreen(); }
            };
            view.addMouseListener(ma);
            view.addMouseMotionListener(ma);
            size(w, h);
            setLocationRelativeTo(null);
            // the application menu's "quit" must close the disk images, as closing the window
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.APP_QUIT_HANDLER)) {
                Desktop.getDesktop().setQuitHandler((e, r) -> { r.cancelQuit(); postQuit(); });
            }
            setVisible(true);
            view.requestFocusInWindow();
        }

        void size(int w, int h) {
            view.setPreferredSize(new Dimension((int) (w * scale), (int) (h * scale)));
            if ((getExtendedState() & MAXIMIZED_BOTH) == 0 && getGraphicsConfiguration().getDevice().getFullScreenWindow() != this) pack();
        }

        void fullscreen(boolean on) {
            var d = getGraphicsConfiguration().getDevice();
            d.setFullScreenWindow(on ? this : null);
            if (!on) pack();
            view.requestFocusInWindow();
        }

        /** letterbox */
        Rectangle area() {
            int w = screen.getWidth(), h = screen.getHeight();
            double z = Math.min((double) view.getWidth() / w, (double) view.getHeight() / h);
            int dw = (int) Math.round(w * z), dh = (int) Math.round(h * z);
            return new Rectangle((view.getWidth() - dw) / 2, (view.getHeight() - dh) / 2, dw, dh);
        }

        private Point logical(MouseEvent e) {
            synchronized (screenLock) {
                if (screen == null) return e.getPoint();
                Rectangle r = area();
                if (r.width == 0 || r.height == 0) return e.getPoint();
                return new Point(Math.clamp((e.getX() - r.x) * (long) screen.getWidth() / r.width, 0, screen.getWidth() - 1),
                                 Math.clamp((e.getY() - r.y) * (long) screen.getHeight() / r.height, 0, screen.getHeight() - 1));
            }
        }

        void cursor() {
            if (!relative) grabbed = false;
            view.setCursor(relative && grabbed ? blank : Cursor.getDefaultCursor());
        }

        private void button(MouseEvent e, boolean down) {
            view.requestFocusInWindow();
            int b = SwingUtilities.isLeftMouseButton(e) ? 1 : SwingUtilities.isRightMouseButton(e) ? 3 : 2;
            if (down && b == 1 && relative && !grabbed && !"false".equals(System.getProperty("np2.mouse.grab"))) {
                grabbed = true;
                last = e.getLocationOnScreen();
                cursor();
            }
            Point p = logical(e);
            if (!relative) postMotion(p.x, p.y, 0, 0); // the menu uses the last motion
            postButton(b, down, p.x, p.y);
        }

        private void motion(MouseEvent e) {
            Point s = e.getLocationOnScreen();
            int dx = last == null ? 0 : s.x - last.x, dy = last == null ? 0 : s.y - last.y;
            last = s;
            if (dx == 0 && dy == 0) return;
            Point p = logical(e);
            postMotion(p.x, p.y, dx, dy);
            if (relative && grabbed) {
                Point o = view.getLocationOnScreen();
                int cx = o.x + view.getWidth() / 2, cy = o.y + view.getHeight() / 2;
                if (Math.abs(s.x - cx) > view.getWidth() / 4 || Math.abs(s.y - cy) > view.getHeight() / 4) {
                    try {
                        if (robot == null) robot = new Robot();
                        robot.mouseMove(cx, cy);
                        last = new Point(cx, cy);
                    } catch (AWTException | SecurityException x) {
                        logger.log(Level.DEBUG, x.toString());
                    }
                }
            }
        }

        private void key(KeyEvent e, boolean down) {
            e.consume();
            int c = scancode(e);
            if (c == 0) return;
            if (down) pressed.add(c); else pressed.remove(c);
            int mod = e.isMetaDown() ? pressed.contains(231) ? KMOD_RGUI : KMOD_LGUI : 0;
            events.add(new int[] {down ? SDL_KEYDOWN : SDL_KEYUP, c, mod});
        }

        /** swing has no physical key code, the position is guessed by the layout */
        private int scancode(KeyEvent e) {
            int k = e.getKeyCode();
            boolean right = e.getKeyLocation() == KeyEvent.KEY_LOCATION_RIGHT, pad = e.getKeyLocation() == KeyEvent.KEY_LOCATION_NUMPAD;
            if (k >= KeyEvent.VK_A && k <= KeyEvent.VK_Z) return 4 + k - KeyEvent.VK_A;
            if (k >= KeyEvent.VK_1 && k <= KeyEvent.VK_9) return (pad ? 89 : 30) + k - KeyEvent.VK_1;
            if (k >= KeyEvent.VK_NUMPAD1 && k <= KeyEvent.VK_NUMPAD9) return 89 + k - KeyEvent.VK_NUMPAD1;
            if (k >= KeyEvent.VK_F1 && k <= KeyEvent.VK_F12) return 58 + k - KeyEvent.VK_F1;
            if (k >= KeyEvent.VK_F13 && k <= KeyEvent.VK_F24) return 104 + k - KeyEvent.VK_F13;
            if (jis == null && (k == KeyEvent.VK_AT || k == KeyEvent.VK_CIRCUMFLEX || k == KeyEvent.VK_COLON || k == KeyEvent.VK_UNDERSCORE)) jis = true;
            boolean j = jis != null && jis;
            return switch (k) {
                case KeyEvent.VK_0 -> pad ? 98 : 39;
                case KeyEvent.VK_NUMPAD0 -> 98;
                case KeyEvent.VK_ENTER -> pad ? 88 : 40;
                case KeyEvent.VK_ESCAPE -> 41;
                case KeyEvent.VK_BACK_SPACE -> 42;
                case KeyEvent.VK_TAB -> 43;
                case KeyEvent.VK_SPACE -> 44;
                case KeyEvent.VK_MINUS -> pad ? 86 : 45;
                case KeyEvent.VK_EQUALS -> pad ? 103 : 46;
                case KeyEvent.VK_CIRCUMFLEX -> 46;
                case KeyEvent.VK_AT -> 47;
                case KeyEvent.VK_OPEN_BRACKET -> j ? 48 : 47;
                case KeyEvent.VK_CLOSE_BRACKET -> j ? 49 : 48;
                case KeyEvent.VK_BACK_SLASH -> j ? 137 : 49;
                case KeyEvent.VK_UNDERSCORE -> 135;
                case KeyEvent.VK_SEMICOLON -> 51;
                case KeyEvent.VK_COLON, KeyEvent.VK_QUOTE -> 52;
                case KeyEvent.VK_BACK_QUOTE -> 53;
                case KeyEvent.VK_COMMA -> pad ? 133 : 54;
                case KeyEvent.VK_PERIOD -> pad ? 99 : 55;
                case KeyEvent.VK_SLASH -> pad ? 84 : 56;
                case KeyEvent.VK_CAPS_LOCK -> 57;
                case KeyEvent.VK_PRINTSCREEN -> 70;
                case KeyEvent.VK_SCROLL_LOCK -> 71;
                case KeyEvent.VK_PAUSE -> 72;
                case KeyEvent.VK_INSERT, KeyEvent.VK_HELP -> 73;
                case KeyEvent.VK_HOME -> 74;
                case KeyEvent.VK_PAGE_UP -> 75;
                case KeyEvent.VK_DELETE -> 76;
                case KeyEvent.VK_END -> 77;
                case KeyEvent.VK_PAGE_DOWN -> 78;
                case KeyEvent.VK_RIGHT, KeyEvent.VK_KP_RIGHT -> 79;
                case KeyEvent.VK_LEFT, KeyEvent.VK_KP_LEFT -> 80;
                case KeyEvent.VK_DOWN, KeyEvent.VK_KP_DOWN -> 81;
                case KeyEvent.VK_UP, KeyEvent.VK_KP_UP -> 82;
                case KeyEvent.VK_NUM_LOCK, KeyEvent.VK_CLEAR -> 83;
                case KeyEvent.VK_DIVIDE -> 84;
                case KeyEvent.VK_MULTIPLY, KeyEvent.VK_ASTERISK -> 85;
                case KeyEvent.VK_SUBTRACT -> 86;
                case KeyEvent.VK_ADD, KeyEvent.VK_PLUS -> 87;
                case KeyEvent.VK_DECIMAL -> 99;
                case KeyEvent.VK_SEPARATOR -> 133;
                case KeyEvent.VK_CONTEXT_MENU -> 101;
                case KeyEvent.VK_CONTROL -> right ? 228 : 224;
                case KeyEvent.VK_SHIFT -> right ? 229 : 225;
                case KeyEvent.VK_ALT -> right ? 230 : 226;
                case KeyEvent.VK_ALT_GRAPH -> 230;
                case KeyEvent.VK_META, KeyEvent.VK_WINDOWS -> right ? 231 : 227;
                default -> 0;
            };
        }
    }

    // ---- audio

    private static final boolean silent = "none".equals(System.getProperty("np2.audio"));
    private static final float volume = Math.clamp(Float.parseFloat(System.getProperty("np2.volume", "20")) / 100, 0f, 1f);

    /** master volume 0 ~ 1 */
    static float volume() { return silent ? 0 : volume; }

    private static SourceDataLine line;
    private static boolean opened, paused = true, pumping;
    private static int callback, userdata, block, stream, rate;
    private static byte[] pcm;
    /** w/o a line: time of the first sample, bytes consumed */
    private static long nullStart, nullBytes;
    private static OutputStream dump;

    public static int SDL_OpenAudio(int spec, int obtained) {
        SDL_CloseAudio();
        rate = ld32(spec + SDL_AudioSpec.freq);
        int ch = ldu8(spec + SDL_AudioSpec.channels);
        block = ldu16(spec + SDL_AudioSpec.samples) * ch * 2;
        st32(spec + SDL_AudioSpec.size, block);
        st8(spec + SDL_AudioSpec.silence, 0);
        callback = ld32(spec + SDL_AudioSpec.callback);
        userdata = ld32(spec + SDL_AudioSpec.userdata);
        if (!silent) {
            try {
                AudioFormat f = new AudioFormat(rate, 16, ch, true, false);
                line = AudioSystem.getSourceDataLine(f);
                line.open(f, block * 2);
            } catch (LineUnavailableException | IllegalArgumentException e) {
                logger.log(Level.WARNING, "no sound: " + e);
                line = null;
            }
        }
        String d = System.getProperty("np2.audio.dump");
        if (d != null && dump == null) {
            try {
                dump = new BufferedOutputStream(new FileOutputStream(d));
            } catch (IOException e) {
                logger.log(Level.WARNING, e.toString());
            }
        }
        stream = Libc.malloc(block);
        pcm = new byte[block];
        paused = true;
        opened = true;
        return 0;
    }

    public static void SDL_CloseAudio() {
        if (!opened) return;
        opened = false;
        if (line != null) {
            line.stop();
            line.flush();
            line.close();
            line = null;
        }
        if (dump != null) {
            try {
                dump.flush();
            } catch (IOException e) {
                logger.log(Level.WARNING, e.toString());
            }
        }
        Libc.free(stream);
    }

    public static void SDL_PauseAudio(int on) {
        if (!opened || paused == (on != 0)) return;
        paused = on != 0;
        nullStart = System.nanoTime();
        nullBytes = 0;
        if (line != null) {
            if (paused) line.stop(); else line.start();
        }
    }

    /** the callback runs on the same thread */
    public static void SDL_LockAudio() {}
    public static void SDL_UnlockAudio() {}

    /** calls the audio callback when the line needs data */
    private static void pump() {
        if (!opened || paused || pumping) return;
        pumping = true;
        try {
            if (line != null) {
                while (line.available() >= block) {
                    fillBlock();
                    if (volume != 1) {
                        for (int i = 0; i < block; i += 2) {
                            int v = Math.round((short) (pcm[i] & 0xff | pcm[i + 1] << 8) * volume);
                            pcm[i] = (byte) v;
                            pcm[i + 1] = (byte) (v >> 8);
                        }
                    }
                    line.write(pcm, 0, block);
                }
            } else {
                long t = (System.nanoTime() - nullStart) / 1000 * rate / 1_000_000 * 4;
                if (t - nullBytes > block * 8L) nullBytes = t - block * 8L; // under run
                while (nullBytes - t < block) {
                    fillBlock();
                    nullBytes += block;
                }
            }
        } finally {
            pumping = false;
        }
    }

    private static void fillBlock() {
        Fn.V_III(callback).call(userdata, stream, block);
        System.arraycopy(mem, stream, pcm, 0, block);
        if (dump != null) {
            try {
                dump.write(pcm);
            } catch (IOException e) {
                dump = null;
            }
        }
    }

    /** s16 only */
    public static void SDL_MixAudioFormat(int dst, int src, int format, int len, int vol) {
        for (int i = 0; i + 1 < (len & -2) + 1; i += 2) {
            st16(dst + i, Math.clamp(lds16(dst + i) + lds16(src + i) * vol / 128, -32768, 32767));
        }
    }

    // ---- ttf

    /** @param top the height of the tallest usual letters above the base line */
    private record Ttf(Font font, int ascent, int height, int top) {}

    private static final Map<Integer, Ttf> fonts = new HashMap<>();
    private static final Map<String, Font> bases = new HashMap<>();
    private static int nextFont = 1;
    private static final FontRenderContext frc = new FontRenderContext(null, false, false);

    public static int TTF_Init() { return 0; }
    public static void TTF_Quit() {}

    public static int TTF_OpenFont(int file, int size) {
        String n = str(file);
        try {
            Font b = bases.get(n);
            if (b == null) {
                if (n.isEmpty() || !new File(n).exists()) return 0;
                bases.put(n, b = Font.createFont(Font.TRUETYPE_FONT, new File(n)));
            }
            Font f = b.deriveFont((float) size);
            LineMetrics m = f.getLineMetrics("A", frc);
            fonts.put(nextFont, new Ttf(f, (int) Math.ceil(m.getAscent()), (int) Math.ceil(m.getAscent()) + (int) Math.ceil(m.getDescent()),
                Math.min((int) Math.ceil(m.getAscent()), -f.createGlyphVector(frc, "Ai|\u6f22").getPixelBounds(frc, 0, 0).y)));
            return nextFont++;
        } catch (Exception e) {
            logger.log(Level.WARNING, n + ": " + e);
            return 0;
        }
    }

    public static void TTF_CloseFont(int f) { fonts.remove(f); }
    public static int TTF_FontAscent(int f) { return fonts.get(f).ascent; }

    private static void st(int p, int v) { if (p != 0) st32(p, v); }

    /**
     * Returns a box common to all letters of the font, not the one of each outline (SDL_ttf does so only for embedded bitmaps).
     * The caller shifts a rendered glyph by (ascent - maxy), with the outline's box each letter leaves the base line.
     */
    public static int TTF_GlyphMetrics(int f, int c, int minx, int maxx, int miny, int maxy, int advance) {
        var g = fonts.get(f).font.createGlyphVector(frc, new char[] {(char) c});
        int a = Math.round(g.getGlyphMetrics(0).getAdvance());
        st(minx, 0);
        st(maxx, a);
        st(maxy, fonts.get(f).top);
        st(miny, fonts.get(f).ascent - fonts.get(f).height);
        st(advance, a);
        return 0;
    }

    public static int TTF_RenderUNICODE_Solid(int f, int text, int color) {
        Ttf t = fonts.get(f);
        StringBuilder b = new StringBuilder();
        for (int c; (c = ldu16(text)) != 0; text += 2) b.append((char) c);
        var g = t.font.createGlyphVector(frc, b.toString().toCharArray());
        int w = (int) Math.round(g.getLogicalBounds().getWidth());
        if (w <= 0) return 0;
        BufferedImage i = new BufferedImage(w, t.height, BufferedImage.TYPE_BYTE_GRAY);
        Graphics2D d = i.createGraphics();
        d.setColor(Color.white);
        d.drawGlyphVector(g, 0, t.ascent);
        d.dispose();
        byte[] src = ((DataBufferByte) i.getRaster().getDataBuffer()).getData();
        int s = SDL_CreateRGBSurface(0, w, t.height, 8, 0, 0, 0, 0);
        int p = ld32(s + SDL_Surface.pixels), pitch = ld32(s + SDL_Surface.pitch);
        for (int y = 0; y < t.height; y++) for (int x = 0; x < w; x++) mem[p + y * pitch + x] = (byte) (src[y * w + x] < 0 ? 1 : 0);
        return s;
    }
}
