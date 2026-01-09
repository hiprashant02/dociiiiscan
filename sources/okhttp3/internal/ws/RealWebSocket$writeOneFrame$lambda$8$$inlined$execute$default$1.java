package okhttp3.internal.ws;

import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class RealWebSocket$writeOneFrame$lambda$8$$inlined$execute$default$1 extends Task {
    final /* synthetic */ RealWebSocket this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealWebSocket$writeOneFrame$lambda$8$$inlined$execute$default$1(String str, boolean z10, RealWebSocket realWebSocket) {
        super(str, z10);
        this.this$0 = realWebSocket;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.this$0.cancel();
        return -1L;
    }
}
