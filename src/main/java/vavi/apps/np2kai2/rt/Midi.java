package vavi.apps.np2kai2.rt;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.ShortMessage;
import javax.sound.midi.SysexMessage;
import javax.sound.midi.Transmitter;


/**
 * MIDI in/out as a character device by javax.sound.midi.
 * the device "default" is the default one of javax.sound.midi.
 */
final class Midi {

    private Midi() {}

    static Libc.Device open(String name, boolean in) throws MidiUnavailableException {
        if (name.equals("default")) {
            return in ? new In(null, MidiSystem.getTransmitter()) : new Out(null, MidiSystem.getReceiver());
        }
        for (MidiDevice.Info i : MidiSystem.getMidiDeviceInfo()) {
            if (!i.getName().equals(name)) continue;
            MidiDevice d = MidiSystem.getMidiDevice(i);
            if ((in ? d.getMaxTransmitters() : d.getMaxReceivers()) == 0) continue;
            d.open();
            return in ? new In(d, d.getTransmitter()) : new Out(d, d.getReceiver());
        }
        return null;
    }

    /** byte stream to messages */
    private static final class Out implements Libc.Device {
        final MidiDevice device;
        final Receiver receiver;
        final ByteArrayOutputStream sysex = new ByteArrayOutputStream();
        boolean ex;
        int status, d1, count;

        Out(MidiDevice device, Receiver receiver) {
            this.device = device;
            this.receiver = receiver;
            // the software synthesizer etc. plays at the master volume of this application
            int v = Math.round(Sdl.volume() * 16383);
            send(new byte[] {(byte) 0xf0, 0x7f, 0x7f, 4, 1, (byte) (v & 0x7f), (byte) (v >> 7), (byte) 0xf7});
        }

        private void send(byte[] b) {
            try {
                receiver.send(new SysexMessage(b, b.length), -1);
            } catch (InvalidMidiDataException ignored) {
            }
        }

        private void send(int st, int a, int b) {
            try {
                receiver.send(new ShortMessage(st, a, b), -1);
            } catch (InvalidMidiDataException ignored) {
            }
        }

        private static int length(int st) {
            return switch (st & 0xf0) {
                case 0xc0, 0xd0 -> 1;
                case 0xf0 -> st == 0xf2 ? 2 : st == 0xf1 || st == 0xf3 ? 1 : 0;
                default -> 2;
            };
        }

        private void put(int b) {
            if (b >= 0xf8) { send(b, 0, 0); return; }
            if (b == 0xf0) { ex = true; sysex.reset(); sysex.write(b); return; }
            if (ex) {
                if (b < 0x80 || b == 0xf7) {
                    sysex.write(b);
                    if (b == 0xf7) { ex = false; send(sysex.toByteArray()); }
                    return;
                }
                ex = false;
            }
            if (b >= 0x80) {
                status = b;
                count = 0;
                if (length(b) == 0) { if (b == 0xf6) send(b, 0, 0); status = 0; }
                return;
            }
            if (status == 0) return;
            if (length(status) == 1) send(status, b, 0);
            else if (count == 0) { d1 = b; count = 1; }
            else { send(status, d1, b); count = 0; }
        }

        @Override public int available() { return 0; }
        @Override public int read(byte[] b, int off, int len) { return 0; }
        @Override public int write(byte[] b, int off, int len) { for (int i = 0; i < len; i++) put(b[off + i] & 0xff); return len; }
        @Override public void close() {
            for (int c = 0; c < 16; c++) send(0xb0 | c, 123, 0);
            receiver.close();
            if (device != null) device.close();
        }
    }

    private static final class In implements Libc.Device, Receiver {
        final MidiDevice device;
        final Transmitter transmitter;
        final ConcurrentLinkedQueue<Byte> queue = new ConcurrentLinkedQueue<>();

        In(MidiDevice device, Transmitter transmitter) {
            this.device = device;
            this.transmitter = transmitter;
            transmitter.setReceiver(this);
        }

        @Override public void send(MidiMessage m, long t) {
            for (byte b : Arrays.copyOf(m.getMessage(), m.getLength())) queue.add(b);
        }

        @Override public int available() { return queue.size(); }
        @Override public int read(byte[] b, int off, int len) {
            int n = 0;
            for (Byte x; n < len && (x = queue.poll()) != null; n++) b[off + n] = x;
            return n == 0 ? -1 : n; // EAGAIN
        }
        @Override public int write(byte[] b, int off, int len) { return -1; }
        @Override public void close() { transmitter.close(); if (device != null) device.close(); }
    }
}
