package pb;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
class s extends qb.l {

    /* renamed from: a  reason: collision with root package name */
    final qb.p f50221a;

    /* renamed from: b  reason: collision with root package name */
    final TaskCompletionSource f50222b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ u f50223c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(u uVar, qb.p pVar, TaskCompletionSource taskCompletionSource) {
        this.f50223c = uVar;
        this.f50221a = pVar;
        this.f50222b = taskCompletionSource;
    }

    @Override // qb.m
    public void G(Bundle bundle) {
        this.f50223c.f50228a.u(this.f50222b);
        this.f50221a.c("onRequestInfo", new Object[0]);
    }

    @Override // qb.m
    public void zzb(Bundle bundle) {
        this.f50223c.f50228a.u(this.f50222b);
        this.f50221a.c("onCompleteUpdate", new Object[0]);
    }
}
