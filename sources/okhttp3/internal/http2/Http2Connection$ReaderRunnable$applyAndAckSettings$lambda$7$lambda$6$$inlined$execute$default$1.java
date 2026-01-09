package okhttp3.internal.http2;

import kotlin.jvm.internal.f0;
import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1 extends Task {
    final /* synthetic */ f0 $newPeerSettings$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection, f0 f0Var) {
        super(str, z10);
        this.this$0 = http2Connection;
        this.$newPeerSettings$inlined = f0Var;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.this$0.getListener$okhttp().onSettings(this.this$0, (Settings) this.$newPeerSettings$inlined.f48048a);
        return -1L;
    }
}
