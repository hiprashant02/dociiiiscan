package okio;

import java.io.Closeable;
import java.io.Flushable;
/* compiled from: Sink.kt */
/* loaded from: classes5.dex */
public interface b0 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    e0 timeout();

    void write(e eVar, long j10);
}
