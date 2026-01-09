package j2;

import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.p0;
import androidx.work.q;
import java.util.LinkedList;
import java.util.UUID;
/* compiled from: CancelWorkRunnable.java */
/* loaded from: classes.dex */
public abstract class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.work.impl.q f46860a = new androidx.work.impl.q();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p0 f46861b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ UUID f46862c;

        a(p0 p0Var, UUID uuid) {
            this.f46861b = p0Var;
            this.f46862c = uuid;
        }

        @Override // j2.c
        void h() {
            WorkDatabase u10 = this.f46861b.u();
            u10.e();
            try {
                a(this.f46861b, this.f46862c.toString());
                u10.C();
                u10.i();
                g(this.f46861b);
            } catch (Throwable th2) {
                u10.i();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* loaded from: classes.dex */
    public class b extends c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p0 f46863b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f46864c;

        b(p0 p0Var, String str) {
            this.f46863b = p0Var;
            this.f46864c = str;
        }

        @Override // j2.c
        void h() {
            WorkDatabase u10 = this.f46863b.u();
            u10.e();
            try {
                for (String str : u10.J().j(this.f46864c)) {
                    a(this.f46863b, str);
                }
                u10.C();
                u10.i();
                g(this.f46863b);
            } catch (Throwable th2) {
                u10.i();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CancelWorkRunnable.java */
    /* renamed from: j2.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0593c extends c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ p0 f46865b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f46866c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f46867d;

        C0593c(p0 p0Var, String str, boolean z10) {
            this.f46865b = p0Var;
            this.f46866c = str;
            this.f46867d = z10;
        }

        @Override // j2.c
        void h() {
            WorkDatabase u10 = this.f46865b.u();
            u10.e();
            try {
                for (String str : u10.J().e(this.f46866c)) {
                    a(this.f46865b, str);
                }
                u10.C();
                u10.i();
                if (this.f46867d) {
                    g(this.f46865b);
                }
            } catch (Throwable th2) {
                u10.i();
                throw th2;
            }
        }
    }

    public static c b(UUID uuid, p0 p0Var) {
        return new a(p0Var, uuid);
    }

    public static c c(String str, p0 p0Var, boolean z10) {
        return new C0593c(p0Var, str, z10);
    }

    public static c d(String str, p0 p0Var) {
        return new b(p0Var, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        i2.v J = workDatabase.J();
        i2.b E = workDatabase.E();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State f10 = J.f(str2);
            if (f10 != WorkInfo.State.SUCCEEDED && f10 != WorkInfo.State.FAILED) {
                J.i(str2);
            }
            linkedList.addAll(E.a(str2));
        }
    }

    void a(p0 p0Var, String str) {
        f(p0Var.u(), str);
        p0Var.r().t(str, 1);
        for (androidx.work.impl.w wVar : p0Var.s()) {
            wVar.a(str);
        }
    }

    public androidx.work.q e() {
        return this.f46860a;
    }

    void g(p0 p0Var) {
        androidx.work.impl.z.h(p0Var.n(), p0Var.u(), p0Var.s());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.f46860a.a(androidx.work.q.f7328a);
        } catch (Throwable th2) {
            this.f46860a.a(new q.b.a(th2));
        }
    }
}
