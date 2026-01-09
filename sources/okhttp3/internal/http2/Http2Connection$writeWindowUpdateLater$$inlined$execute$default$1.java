package okhttp3.internal.http2;

import java.io.IOException;
import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1 extends Task {
    final /* synthetic */ int $streamId$inlined;
    final /* synthetic */ long $unacknowledgedBytesRead$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection, int i10, long j10) {
        super(str, z10);
        this.this$0 = http2Connection;
        this.$streamId$inlined = i10;
        this.$unacknowledgedBytesRead$inlined = j10;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        try {
            this.this$0.getWriter().windowUpdate(this.$streamId$inlined, this.$unacknowledgedBytesRead$inlined);
            return -1L;
        } catch (IOException e10) {
            this.this$0.failConnection(e10);
            return -1L;
        }
    }
}
