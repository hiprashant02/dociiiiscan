package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$pushHeadersLater$$inlined$execute$default$1 extends Task {
    final /* synthetic */ boolean $inFinished$inlined;
    final /* synthetic */ List $requestHeaders$inlined;
    final /* synthetic */ int $streamId$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$pushHeadersLater$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection, int i10, List list, boolean z11) {
        super(str, z10);
        this.this$0 = http2Connection;
        this.$streamId$inlined = i10;
        this.$requestHeaders$inlined = list;
        this.$inFinished$inlined = z11;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        PushObserver pushObserver;
        Set set;
        pushObserver = this.this$0.pushObserver;
        boolean onHeaders = pushObserver.onHeaders(this.$streamId$inlined, this.$requestHeaders$inlined, this.$inFinished$inlined);
        if (onHeaders) {
            try {
                this.this$0.getWriter().rstStream(this.$streamId$inlined, ErrorCode.CANCEL);
            } catch (IOException unused) {
                return -1L;
            }
        }
        if (onHeaders || this.$inFinished$inlined) {
            synchronized (this.this$0) {
                set = this.this$0.currentPushRequests;
                set.remove(Integer.valueOf(this.$streamId$inlined));
            }
            return -1L;
        }
        return -1L;
    }
}
