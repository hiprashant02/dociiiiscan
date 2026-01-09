package okhttp3.internal.ws;

import hk.b;
import java.io.Closeable;
import java.util.zip.Deflater;
import kotlin.jvm.internal.r;
import okio.b0;
import okio.e;
import okio.h;
import okio.i;
/* compiled from: MessageDeflater.kt */
/* loaded from: classes5.dex */
public final class MessageDeflater implements Closeable {
    private final e deflatedBytes;
    private final Deflater deflater;
    private final i deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z10) {
        this.noContextTakeover = z10;
        e eVar = new e();
        this.deflatedBytes = eVar;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new i((b0) eVar, deflater);
    }

    private final boolean endsWith(e eVar, h hVar) {
        return eVar.o(eVar.C0() - hVar.u(), hVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.deflaterSink.close();
    }

    public final void deflate(e buffer) {
        boolean z10;
        h hVar;
        r.g(buffer, "buffer");
        if (this.deflatedBytes.C0() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.noContextTakeover) {
                this.deflater.reset();
            }
            this.deflaterSink.write(buffer, buffer.C0());
            this.deflaterSink.flush();
            e eVar = this.deflatedBytes;
            hVar = MessageDeflaterKt.EMPTY_DEFLATE_BLOCK;
            if (endsWith(eVar, hVar)) {
                long C0 = this.deflatedBytes.C0() - 4;
                e.a c02 = e.c0(this.deflatedBytes, null, 1, null);
                try {
                    c02.d(C0);
                    b.a(c02, null);
                } finally {
                }
            } else {
                this.deflatedBytes.writeByte(0);
            }
            e eVar2 = this.deflatedBytes;
            buffer.write(eVar2, eVar2.C0());
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
