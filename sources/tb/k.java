package tb;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
final class k extends j {

    /* renamed from: d  reason: collision with root package name */
    final String f52985d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(l lVar, TaskCompletionSource taskCompletionSource, String str) {
        super(lVar, new ub.i("OnRequestInstallCallback"), taskCompletionSource);
        this.f52985d = str;
    }

    @Override // tb.j, ub.h
    public final void zzb(Bundle bundle) {
        super.zzb(bundle);
        this.f52983b.trySetResult(new d((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
