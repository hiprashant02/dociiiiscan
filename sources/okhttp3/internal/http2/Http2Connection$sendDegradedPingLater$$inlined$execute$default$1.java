package okhttp3.internal.http2;

import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$sendDegradedPingLater$$inlined$execute$default$1 extends Task {
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$sendDegradedPingLater$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection) {
        super(str, z10);
        this.this$0 = http2Connection;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.this$0.writePing(false, 2, 0);
        return -1L;
    }
}
