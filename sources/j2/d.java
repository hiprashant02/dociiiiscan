package j2;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.p0;
import androidx.work.q;
import java.util.List;
/* compiled from: EnqueueRunnable.java */
/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    private static final String f46877c = androidx.work.n.i("EnqueueRunnable");

    /* renamed from: a  reason: collision with root package name */
    private final androidx.work.impl.c0 f46878a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.impl.q f46879b;

    public d(androidx.work.impl.c0 c0Var) {
        this(c0Var, new androidx.work.impl.q());
    }

    private static boolean b(androidx.work.impl.c0 c0Var) {
        boolean c10 = c(c0Var.g(), c0Var.f(), (String[]) androidx.work.impl.c0.l(c0Var).toArray(new String[0]), c0Var.d(), c0Var.b());
        c0Var.k();
        return c10;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean c(androidx.work.impl.p0 r18, java.util.List<? extends androidx.work.w> r19, java.lang.String[] r20, java.lang.String r21, androidx.work.ExistingWorkPolicy r22) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j2.d.c(androidx.work.impl.p0, java.util.List, java.lang.String[], java.lang.String, androidx.work.ExistingWorkPolicy):boolean");
    }

    private static boolean e(androidx.work.impl.c0 c0Var) {
        List<androidx.work.impl.c0> e10 = c0Var.e();
        boolean z10 = false;
        if (e10 != null) {
            for (androidx.work.impl.c0 c0Var2 : e10) {
                if (!c0Var2.j()) {
                    z10 |= e(c0Var2);
                } else {
                    androidx.work.n e11 = androidx.work.n.e();
                    String str = f46877c;
                    e11.k(str, "Already enqueued work ids (" + TextUtils.join(", ", c0Var2.c()) + ")");
                }
            }
        }
        return b(c0Var) | z10;
    }

    public boolean a() {
        p0 g10 = this.f46878a.g();
        WorkDatabase u10 = g10.u();
        u10.e();
        try {
            e.a(u10, g10.n(), this.f46878a);
            boolean e10 = e(this.f46878a);
            u10.C();
            return e10;
        } finally {
            u10.i();
        }
    }

    public androidx.work.q d() {
        return this.f46879b;
    }

    public void f() {
        p0 g10 = this.f46878a.g();
        androidx.work.impl.z.h(g10.n(), g10.u(), g10.s());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.f46878a.h()) {
                if (a()) {
                    r.c(this.f46878a.g().m(), RescheduleReceiver.class, true);
                    f();
                }
                this.f46879b.a(androidx.work.q.f7328a);
                return;
            }
            throw new IllegalStateException("WorkContinuation has cycles (" + this.f46878a + ")");
        } catch (Throwable th2) {
            this.f46879b.a(new q.b.a(th2));
        }
    }

    public d(androidx.work.impl.c0 c0Var, androidx.work.impl.q qVar) {
        this.f46878a = c0Var;
        this.f46879b = qVar;
    }
}
