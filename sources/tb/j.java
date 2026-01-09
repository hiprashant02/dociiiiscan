package tb;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import ub.t;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
class j extends ub.g {

    /* renamed from: a  reason: collision with root package name */
    final ub.i f52982a;

    /* renamed from: b  reason: collision with root package name */
    final TaskCompletionSource f52983b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ l f52984c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(l lVar, ub.i iVar, TaskCompletionSource taskCompletionSource) {
        this.f52984c = lVar;
        this.f52982a = iVar;
        this.f52983b = taskCompletionSource;
    }

    @Override // ub.h
    public void zzb(Bundle bundle) {
        t tVar = this.f52984c.f52987a;
        if (tVar != null) {
            tVar.r(this.f52983b);
        }
        this.f52982a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
