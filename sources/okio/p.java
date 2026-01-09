package okio;

import java.io.IOException;
import java.io.InputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JvmOkio.kt */
/* loaded from: classes5.dex */
public class p implements d0 {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f49633a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f49634b;

    public p(InputStream input, e0 timeout) {
        kotlin.jvm.internal.r.g(input, "input");
        kotlin.jvm.internal.r.g(timeout, "timeout");
        this.f49633a = input;
        this.f49634b = timeout;
    }

    @Override // okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f49633a.close();
    }

    @Override // okio.d0
    public long read(e sink, long j10) {
        boolean z10;
        kotlin.jvm.internal.r.g(sink, "sink");
        int i10 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
        if (i10 == 0) {
            return 0L;
        }
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                this.f49634b.throwIfReached();
                y R0 = sink.R0(1);
                int read = this.f49633a.read(R0.f49656a, R0.f49658c, (int) Math.min(j10, 8192 - R0.f49658c));
                if (read == -1) {
                    if (R0.f49657b == R0.f49658c) {
                        sink.f49599a = R0.b();
                        z.b(R0);
                        return -1L;
                    }
                    return -1L;
                }
                R0.f49658c += read;
                long j11 = read;
                sink.B0(sink.C0() + j11);
                return j11;
            } catch (AssertionError e10) {
                if (q.e(e10)) {
                    throw new IOException(e10);
                }
                throw e10;
            }
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
    }

    @Override // okio.d0
    public e0 timeout() {
        return this.f49634b;
    }

    public String toString() {
        return "source(" + this.f49633a + ')';
    }
}
