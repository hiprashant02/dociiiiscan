package tb;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class i extends ub.j {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f52980b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ l f52981c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f52981c = lVar;
        this.f52980b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [ub.f, android.os.IInterface] */
    @Override // ub.j
    protected final void a() {
        ub.i iVar;
        String str;
        String str2;
        String str3;
        try {
            ?? e10 = this.f52981c.f52987a.e();
            str2 = this.f52981c.f52988b;
            Bundle a10 = m.a();
            l lVar = this.f52981c;
            TaskCompletionSource taskCompletionSource = this.f52980b;
            str3 = lVar.f52988b;
            e10.B(str2, a10, new k(lVar, taskCompletionSource, str3));
        } catch (RemoteException e11) {
            iVar = l.f52986c;
            str = this.f52981c.f52988b;
            iVar.c(e11, "error requesting in-app review for %s", str);
            this.f52980b.trySetException(new RuntimeException(e11));
        }
    }
}
