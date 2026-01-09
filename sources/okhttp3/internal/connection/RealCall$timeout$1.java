package okhttp3.internal.connection;

import okio.c;
/* compiled from: RealCall.kt */
/* loaded from: classes5.dex */
public final class RealCall$timeout$1 extends c {
    final /* synthetic */ RealCall this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealCall$timeout$1(RealCall realCall) {
        this.this$0 = realCall;
    }

    @Override // okio.c
    protected void timedOut() {
        this.this$0.cancel();
    }
}
