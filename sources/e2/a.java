package e2;

import androidx.work.impl.w;
import androidx.work.n;
import androidx.work.t;
import i2.u;
import java.util.HashMap;
import java.util.Map;
/* compiled from: DelayedWorkTracker.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: e  reason: collision with root package name */
    static final String f41780e = n.i("DelayedWorkTracker");

    /* renamed from: a  reason: collision with root package name */
    final w f41781a;

    /* renamed from: b  reason: collision with root package name */
    private final t f41782b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.work.a f41783c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Runnable> f41784d = new HashMap();

    /* compiled from: DelayedWorkTracker.java */
    /* renamed from: e2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0511a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f41785a;

        RunnableC0511a(u uVar) {
            this.f41785a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            n e10 = n.e();
            String str = a.f41780e;
            e10.a(str, "Scheduling work " + this.f41785a.f44791a);
            a.this.f41781a.c(this.f41785a);
        }
    }

    public a(w wVar, t tVar, androidx.work.a aVar) {
        this.f41781a = wVar;
        this.f41782b = tVar;
        this.f41783c = aVar;
    }

    public void a(u uVar, long j10) {
        Runnable remove = this.f41784d.remove(uVar.f44791a);
        if (remove != null) {
            this.f41782b.a(remove);
        }
        RunnableC0511a runnableC0511a = new RunnableC0511a(uVar);
        this.f41784d.put(uVar.f44791a, runnableC0511a);
        this.f41782b.b(j10 - this.f41783c.currentTimeMillis(), runnableC0511a);
    }

    public void b(String str) {
        Runnable remove = this.f41784d.remove(str);
        if (remove != null) {
            this.f41782b.a(remove);
        }
    }
}
