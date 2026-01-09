package okhttp3.internal.http2;

import okhttp3.internal.concurrent.Task;
/* compiled from: TaskQueue.kt */
/* loaded from: classes5.dex */
public final class Http2Connection$special$$inlined$schedule$1 extends Task {
    final /* synthetic */ long $pingIntervalNanos$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http2Connection$special$$inlined$schedule$1(String str, Http2Connection http2Connection, long j10) {
        super(str, false, 2, null);
        this.this$0 = http2Connection;
        this.$pingIntervalNanos$inlined = j10;
    }

    @Override // okhttp3.internal.concurrent.Task
    public long runOnce() {
        long j10;
        long j11;
        boolean z10;
        synchronized (this.this$0) {
            long j12 = this.this$0.intervalPongsReceived;
            j10 = this.this$0.intervalPingsSent;
            if (j12 >= j10) {
                j11 = this.this$0.intervalPingsSent;
                this.this$0.intervalPingsSent = j11 + 1;
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (z10) {
            this.this$0.failConnection(null);
            return -1L;
        }
        this.this$0.writePing(false, 1, 0);
        return this.$pingIntervalNanos$inlined;
    }
}
