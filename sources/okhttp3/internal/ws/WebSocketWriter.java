package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.r;
import okio.e;
import okio.f;
import okio.h;
/* compiled from: WebSocketWriter.kt */
/* loaded from: classes5.dex */
public final class WebSocketWriter implements Closeable {
    private final boolean isClient;
    private final e.a maskCursor;
    private final byte[] maskKey;
    private final e messageBuffer;
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;
    private final Random random;
    private final f sink;
    private final e sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean z10, f sink, Random random, boolean z11, boolean z12, long j10) {
        byte[] bArr;
        r.g(sink, "sink");
        r.g(random, "random");
        this.isClient = z10;
        this.sink = sink;
        this.random = random;
        this.perMessageDeflate = z11;
        this.noContextTakeover = z12;
        this.minimumDeflateSize = j10;
        this.messageBuffer = new e();
        this.sinkBuffer = sink.z();
        if (z10) {
            bArr = new byte[4];
        } else {
            bArr = null;
        }
        this.maskKey = bArr;
        this.maskCursor = z10 ? new e.a() : null;
    }

    private final void writeControlFrame(int i10, h hVar) {
        boolean z10;
        if (!this.writerClosed) {
            int u10 = hVar.u();
            if (u10 <= 125) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.sinkBuffer.writeByte(i10 | 128);
                if (this.isClient) {
                    this.sinkBuffer.writeByte(u10 | 128);
                    Random random = this.random;
                    byte[] bArr = this.maskKey;
                    r.d(bArr);
                    random.nextBytes(bArr);
                    this.sinkBuffer.write(this.maskKey);
                    if (u10 > 0) {
                        long C0 = this.sinkBuffer.C0();
                        this.sinkBuffer.c1(hVar);
                        e eVar = this.sinkBuffer;
                        e.a aVar = this.maskCursor;
                        r.d(aVar);
                        eVar.a0(aVar);
                        this.maskCursor.f(C0);
                        WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                        this.maskCursor.close();
                    }
                } else {
                    this.sinkBuffer.writeByte(u10);
                    this.sinkBuffer.c1(hVar);
                }
                this.sink.flush();
                return;
            }
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        MessageDeflater messageDeflater = this.messageDeflater;
        if (messageDeflater != null) {
            messageDeflater.close();
        }
    }

    public final Random getRandom() {
        return this.random;
    }

    public final f getSink() {
        return this.sink;
    }

    public final void writeClose(int i10, h hVar) {
        h hVar2 = h.f49611e;
        if (i10 != 0 || hVar != null) {
            if (i10 != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i10);
            }
            e eVar = new e();
            eVar.writeShort(i10);
            if (hVar != null) {
                eVar.c1(hVar);
            }
            hVar2 = eVar.O0();
        }
        try {
            writeControlFrame(8, hVar2);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i10, h data) {
        r.g(data, "data");
        if (!this.writerClosed) {
            this.messageBuffer.c1(data);
            int i11 = 128;
            int i12 = i10 | 128;
            if (this.perMessageDeflate && data.u() >= this.minimumDeflateSize) {
                MessageDeflater messageDeflater = this.messageDeflater;
                if (messageDeflater == null) {
                    messageDeflater = new MessageDeflater(this.noContextTakeover);
                    this.messageDeflater = messageDeflater;
                }
                messageDeflater.deflate(this.messageBuffer);
                i12 |= 64;
            }
            long C0 = this.messageBuffer.C0();
            this.sinkBuffer.writeByte(i12);
            if (!this.isClient) {
                i11 = 0;
            }
            if (C0 <= 125) {
                this.sinkBuffer.writeByte(((int) C0) | i11);
            } else if (C0 <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                this.sinkBuffer.writeByte(i11 | 126);
                this.sinkBuffer.writeShort((int) C0);
            } else {
                this.sinkBuffer.writeByte(i11 | 127);
                this.sinkBuffer.s1(C0);
            }
            if (this.isClient) {
                Random random = this.random;
                byte[] bArr = this.maskKey;
                r.d(bArr);
                random.nextBytes(bArr);
                this.sinkBuffer.write(this.maskKey);
                if (C0 > 0) {
                    e eVar = this.messageBuffer;
                    e.a aVar = this.maskCursor;
                    r.d(aVar);
                    eVar.a0(aVar);
                    this.maskCursor.f(0L);
                    WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                    this.maskCursor.close();
                }
            }
            this.sinkBuffer.write(this.messageBuffer, C0);
            this.sink.H();
            return;
        }
        throw new IOException("closed");
    }

    public final void writePing(h payload) {
        r.g(payload, "payload");
        writeControlFrame(9, payload);
    }

    public final void writePong(h payload) {
        r.g(payload, "payload");
        writeControlFrame(10, payload);
    }
}
