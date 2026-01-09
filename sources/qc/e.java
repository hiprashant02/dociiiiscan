package qc;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApiNotAvailableException;
import xc.l;
/* compiled from: FirebaseAppCheckTokenProvider.java */
/* loaded from: classes2.dex */
public final class e extends a<String> {

    /* renamed from: a */
    private l<String> f51054a;

    /* renamed from: b */
    private ec.b f51055b;

    /* renamed from: c */
    private boolean f51056c;

    /* renamed from: d */
    private final ec.a f51057d = new b(this);

    public e(ad.a<ec.b> aVar) {
        aVar.a(new c(this));
    }

    public static /* synthetic */ Task f(Task task) {
        if (task.isSuccessful()) {
            return Tasks.forResult(((dc.a) task.getResult()).a());
        }
        return Tasks.forException(task.getException());
    }

    public /* synthetic */ void g(ad.b bVar) {
        synchronized (this) {
            ec.b bVar2 = (ec.b) bVar.get();
            this.f51055b = bVar2;
            if (bVar2 != null) {
                bVar2.b(this.f51057d);
            }
        }
    }

    @Override // qc.a
    public synchronized Task<String> a() {
        ec.b bVar = this.f51055b;
        if (bVar == null) {
            return Tasks.forException(new FirebaseApiNotAvailableException("AppCheck is not available"));
        }
        Task<dc.a> a10 = bVar.a(this.f51056c);
        this.f51056c = false;
        return a10.continueWithTask(xc.i.f54717b, new d());
    }

    @Override // qc.a
    public synchronized void b() {
        this.f51056c = true;
    }

    @Override // qc.a
    public synchronized void c(l<String> lVar) {
        this.f51054a = lVar;
    }
}
