package okhttp3.internal.connection;

import okhttp3.internal.ws.RealWebSocket;
import okio.f;
import okio.g;
/* compiled from: RealConnection.kt */
/* loaded from: classes5.dex */
public final class RealConnection$newWebSocketStreams$1 extends RealWebSocket.Streams {
    final /* synthetic */ Exchange $exchange;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$newWebSocketStreams$1(g gVar, f fVar, Exchange exchange) {
        super(true, gVar, fVar);
        this.$exchange = exchange;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.$exchange.bodyComplete(-1L, true, true, null);
    }
}
