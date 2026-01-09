package okhttp3.internal.http2;

import java.util.Set;
import okhttp3.internal.concurrent.Task;
import xj.e0;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$pushResetLater$$inlined$execute$default$1 extends Task {
    final /* synthetic */ ErrorCode $errorCode$inlined;
    final /* synthetic */ int $streamId$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$pushResetLater$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection, int i10, ErrorCode errorCode) {
        super(str, z10);
        this.this$0 = http2Connection;
        this.$streamId$inlined = i10;
        this.$errorCode$inlined = errorCode;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        PushObserver pushObserver;
        Set set;
        pushObserver = this.this$0.pushObserver;
        pushObserver.onReset(this.$streamId$inlined, this.$errorCode$inlined);
        synchronized (this.this$0) {
            set = this.this$0.currentPushRequests;
            set.remove(Integer.valueOf(this.$streamId$inlined));
            e0 e0Var = e0.f54843a;
        }
        return -1L;
    }
}
