package qc;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.firestore.util.Logger;
import xc.l;
/* compiled from: FirebaseAuthCredentialsProvider.java */
/* loaded from: classes2.dex */
public final class i extends a<j> {

    /* renamed from: a */
    private final gc.a f51062a = new f(this);

    /* renamed from: b */
    private gc.b f51063b;

    /* renamed from: c */
    private l<j> f51064c;

    /* renamed from: d */
    private int f51065d;

    /* renamed from: e */
    private boolean f51066e;

    public i(ad.a<gc.b> aVar) {
        aVar.a(new g(this));
    }

    private synchronized j f() {
        String a10;
        j jVar;
        gc.b bVar = this.f51063b;
        if (bVar == null) {
            a10 = null;
        } else {
            a10 = bVar.a();
        }
        if (a10 != null) {
            jVar = new j(a10);
        } else {
            jVar = j.f51067b;
        }
        return jVar;
    }

    public /* synthetic */ Task g(int i10, Task task) {
        synchronized (this) {
            if (i10 != this.f51065d) {
                Logger.a("FirebaseAuthCredentialsProvider", "getToken aborted due to token change", new Object[0]);
                return a();
            } else if (task.isSuccessful()) {
                return Tasks.forResult(((fc.a) task.getResult()).a());
            } else {
                return Tasks.forException(task.getException());
            }
        }
    }

    public /* synthetic */ void h(ad.b bVar) {
        synchronized (this) {
            this.f51063b = (gc.b) bVar.get();
            i();
            this.f51063b.b(this.f51062a);
        }
    }

    private synchronized void i() {
        this.f51065d++;
        l<j> lVar = this.f51064c;
        if (lVar != null) {
            lVar.a(f());
        }
    }

    @Override // qc.a
    public synchronized Task<String> a() {
        gc.b bVar = this.f51063b;
        if (bVar == null) {
            return Tasks.forException(new FirebaseApiNotAvailableException("auth is not available"));
        }
        Task<fc.a> c10 = bVar.c(this.f51066e);
        this.f51066e = false;
        return c10.continueWithTask(xc.i.f54717b, new h(this, this.f51065d));
    }

    @Override // qc.a
    public synchronized void b() {
        this.f51066e = true;
    }

    @Override // qc.a
    public synchronized void c(l<j> lVar) {
        this.f51064c = lVar;
        lVar.a(f());
    }
}
