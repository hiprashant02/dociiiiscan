package tb;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
final class f extends ResultReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f52976a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.f52976a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f52976a.trySetResult(null);
    }
}
