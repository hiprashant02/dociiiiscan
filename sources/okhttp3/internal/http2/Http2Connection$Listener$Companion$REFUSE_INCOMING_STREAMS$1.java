package okhttp3.internal.http2;

import kotlin.jvm.internal.r;
import okhttp3.internal.http2.Http2Connection;
/* compiled from: Http2Connection.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 extends Http2Connection.Listener {
    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public void onStream(Http2Stream stream) {
        r.g(stream, "stream");
        stream.close(ErrorCode.REFUSED_STREAM, null);
    }
}
