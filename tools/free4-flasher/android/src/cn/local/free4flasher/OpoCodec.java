package cn.local.free4flasher;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Objects;

/** OPOv1 framing only. This class has no Bluetooth or OTA operations. */
public final class OpoCodec {
    public static final int MAX_FRAME_SIZE = 660;
    public static final int MAX_PACKET_SIZE = 65_540;
    private OpoCodec() {}

    public static final class Packet {
        public final int command;
        public final int sequence;
        public final byte[] payload;

        public Packet(int command, int sequence, byte[] payload) {
            if (command < 0 || command > 0xffff) {
                throw new IllegalArgumentException("command must be an unsigned 16-bit value");
            }
            if (sequence < 0 || sequence > 0xff) {
                throw new IllegalArgumentException("sequence must be an unsigned byte");
            }
            Objects.requireNonNull(payload, "payload");
            if (payload.length > 0xffff) {
                throw new IllegalArgumentException("payload exceeds the TLV length field");
            }
            this.command = command;
            this.sequence = sequence;
            this.payload = payload.clone();
        }

        @Override public String toString() {
            return String.format("Packet{command=0x%04X, sequence=%d, payloadLength=%d}",
                    command, sequence, payload.length);
        }
    }

    /** Encodes one physical frame. The caller must also obey its negotiated remote MTU. */
    public static byte[] encode(Packet packet) {
        return encode(packet, MAX_FRAME_SIZE);
    }

    /** Optional tighter physical limit; this deliberately does not fragment outbound packets. */
    public static byte[] encode(Packet packet, int frameLimit) {
        Objects.requireNonNull(packet, "packet");
        checkFrameLimit(frameLimit);
        int bodyLength = packet.payload.length + 7; // control + reserved + five-byte TLV
        int prefixLength = bodyLength < 128 ? 1 : 2;
        int frameLength = 1 + prefixLength + bodyLength;
        if (frameLength > frameLimit) {
            throw new IllegalArgumentException("single OPO frame exceeds physical/negotiated limit: "
                    + frameLength + " > " + frameLimit);
        }
        byte[] output = new byte[frameLength];
        int p = 0;
        output[p++] = (byte) 0xaa;
        if (prefixLength == 2) {
            output[p++] = (byte) ((bodyLength & 0x7f) | 0x80);
            output[p++] = (byte) (bodyLength >>> 7);
        } else {
            output[p++] = (byte) bodyLength;
        }
        output[p++] = 0; // complete packet
        output[p++] = 0; // reserved; no CRC trailer in this framing
        output[p++] = (byte) packet.command;
        output[p++] = (byte) (packet.command >>> 8);
        output[p++] = (byte) packet.sequence;
        output[p++] = (byte) packet.payload.length;
        output[p++] = (byte) (packet.payload.length >>> 8);
        System.arraycopy(packet.payload, 0, output, p, packet.payload.length);
        return output;
    }

    private static void checkFrameLimit(int limit) {
        if (limit < 9 || limit > MAX_FRAME_SIZE) {
            throw new IllegalArgumentException("frame limit must be in [9, 660]");
        }
    }

    public static final class Reader {
        private final InputStream input;
        private final int frameLimit;
        private final int packetLimit;
        private boolean failed;

        public Reader(InputStream input) {
            this(input, MAX_FRAME_SIZE, MAX_PACKET_SIZE);
        }

        public Reader(InputStream input, int frameLimit) {
            this(input, frameLimit, MAX_PACKET_SIZE);
        }

        public Reader(InputStream input, int frameLimit, int packetLimit) {
            this.input = Objects.requireNonNull(input, "input");
            checkFrameLimit(frameLimit);
            if (packetLimit < 5 || packetLimit > MAX_PACKET_SIZE) {
                throw new IllegalArgumentException("packet limit must be in [5, 65540]");
            }
            this.frameLimit = frameLimit;
            this.packetLimit = packetLimit;
        }

        /** Returns null only for EOF between packets. Partial frames/packets are fatal errors. */
        public Packet read() throws IOException {
            if (failed) throw new IOException("reader cannot resume after a framing failure");
            try {
                return readPacket();
            } catch (IOException ex) {
                failed = true;
                throw ex;
            }
        }

        private Packet readPacket() throws IOException {
            ByteArrayOutputStream assembled = null;
            int expectedFsn = 0;
            int expectedTlvLength = -1;
            while (true) {
                int marker = input.read();
                if (marker == -1) {
                    if (assembled == null) return null;
                    throw new EOFException("EOF before the final OPO fragment");
                }
                if (marker != 0xaa) throw malformed("missing AA frame marker");
                int first = requiredByte("OPO length");
                int prefixLength = 1;
                int length = first & 0x7f;
                if ((first & 0x80) != 0) {
                    int second = requiredByte("OPO length continuation");
                    prefixLength = 2;
                    if ((second & 0x80) != 0) throw malformed("OPO length uses more than two bytes");
                    if (second == 0) throw malformed("noncanonical OPO length");
                    length |= second << 7;
                }
                if (length < 2) throw malformed("OPO body is shorter than control/reserved fields");
                if (1 + prefixLength + length > frameLimit) {
                    throw malformed("OPO physical frame exceeds limit");
                }
                byte[] body = readExactly(length);
                int control = body[0] & 0xff;
                if (control > 3) throw malformed("unsupported OPO control bits");
                if (body[1] != 0) throw malformed("nonzero OPO reserved field");
                if (control == 0) {
                    if (assembled != null) throw malformed("complete packet interrupted a fragment chain");
                    return parseTlv(Arrays.copyOfRange(body, 2, body.length));
                }
                if (body.length < 4) throw malformed("empty or truncated OPO fragment");
                int fsn = body[2] & 0xff;
                if (control == 1) {
                    if (assembled != null) throw malformed("new first fragment interrupted a fragment chain");
                    if (fsn != 0) throw malformed("first fragment FSN is not zero");
                    assembled = new ByteArrayOutputStream();
                    expectedFsn = 0;
                } else if (assembled == null) {
                    throw malformed("continuation/final fragment without a first fragment");
                }
                if (fsn != expectedFsn) throw malformed("out-of-order or duplicate fragment FSN");
                expectedFsn = (expectedFsn + 1) & 0xff;
                int chunkLength = body.length - 3;
                if (assembled.size() > packetLimit - chunkLength) {
                    throw malformed("reassembled TLV exceeds limit");
                }
                assembled.write(body, 3, chunkLength);
                if (expectedTlvLength < 0 && assembled.size() >= 5) {
                    expectedTlvLength = 5 + unsigned16(assembled.toByteArray(), 3);
                    if (expectedTlvLength > packetLimit) throw malformed("declared TLV exceeds limit");
                }
                if (expectedTlvLength >= 0) {
                    if (assembled.size() > expectedTlvLength) throw malformed("fragment chain exceeds declared TLV length");
                    if (control != 3 && assembled.size() == expectedTlvLength) {
                        throw malformed("nonfinal fragment already completed the TLV");
                    }
                }
                if (control == 3) return parseTlv(assembled.toByteArray());
            }
        }

        private Packet parseTlv(byte[] tlv) throws IOException {
            if (tlv.length < 5) throw malformed("TLV header is truncated");
            if (tlv.length > packetLimit) throw malformed("TLV exceeds reassembly limit");
            int payloadLength = unsigned16(tlv, 3);
            if (tlv.length != 5 + payloadLength) throw malformed("TLV payload length mismatch");
            int command = unsigned16(tlv, 0);
            int sequence = tlv[2] & 0xff;
            return new Packet(command, sequence, Arrays.copyOfRange(tlv, 5, tlv.length));
        }

        private byte[] readExactly(int length) throws IOException {
            byte[] data = new byte[length];
            int done = 0;
            while (done < length) {
                int count = input.read(data, done, length - done);
                if (count == -1) throw new EOFException("EOF inside OPO frame body");
                if (count == 0) {
                    data[done++] = (byte) requiredByte("OPO frame body");
                } else {
                    done += count;
                }
            }
            return data;
        }

        private int requiredByte(String field) throws IOException {
            int value = input.read();
            if (value == -1) throw new EOFException("EOF inside " + field);
            return value;
        }
    }

    private static int unsigned16(byte[] data, int offset) {
        return (data[offset] & 0xff) | ((data[offset + 1] & 0xff) << 8);
    }

    private static IOException malformed(String detail) {
        return new IOException("Malformed OPO packet: " + detail);
    }
}
