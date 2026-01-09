package okio;

import java.io.Closeable;
/* compiled from: Source.kt */
/* loaded from: classes5.dex */
public interface d0 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long read(e eVar, long j10);

    e0 timeout();
}
