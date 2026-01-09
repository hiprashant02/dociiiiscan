package okhttp3.internal.http2;

import okhttp3.internal.concurrent.Task;
import okhttp3.internal.http2.Http2Connection;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1 extends Task {
    final /* synthetic */ boolean $clearPrevious$inlined;
    final /* synthetic */ Settings $settings$inlined;
    final /* synthetic */ Http2Connection.ReaderRunnable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(String str, boolean z10, Http2Connection.ReaderRunnable readerRunnable, boolean z11, Settings settings) {
        super(str, z10);
        this.this$0 = readerRunnable;
        this.$clearPrevious$inlined = z11;
        this.$settings$inlined = settings;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        this.this$0.applyAndAckSettings(this.$clearPrevious$inlined, this.$settings$inlined);
        return -1L;
    }
}
