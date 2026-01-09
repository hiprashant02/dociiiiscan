package pb;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class r extends qb.q {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f50218b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f50219c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ u f50220d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.f50220d = uVar;
        this.f50218b = str;
        this.f50219c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, qb.k] */
    @Override // qb.q
    protected final void a() {
        qb.p pVar;
        String str;
        try {
            ?? e10 = this.f50220d.f50228a.e();
            u uVar = this.f50220d;
            str = uVar.f50229b;
            e10.Q(str, u.b(uVar, this.f50218b), new t(this.f50220d, this.f50219c, this.f50218b));
        } catch (RemoteException e11) {
            pVar = u.f50226e;
            pVar.b(e11, "requestUpdateInfo(%s)", this.f50218b);
            this.f50219c.trySetException(new RuntimeException(e11));
        }
    }
}
