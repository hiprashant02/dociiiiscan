package okhttp3.internal.http2;

import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1 extends Task {
    final /* synthetic */ int $payload1$inlined;
    final /* synthetic */ int $payload2$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection, int i10, int i11) {
        super(str, z10);
        this.this$0 = http2Connection;
        this.$payload1$inlined = i10;
        this.$payload2$inlined = i11;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.this$0.writePing(true, this.$payload1$inlined, this.$payload2$inlined);
        return -1L;
    }
}
