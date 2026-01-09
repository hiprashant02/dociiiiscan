package j2;

import java.util.HashMap;
import java.util.Map;
/* compiled from: WorkTimer.java */
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: e  reason: collision with root package name */
    private static final String f46887e = androidx.work.n.i("WorkTimer");

    /* renamed from: a  reason: collision with root package name */
    final androidx.work.t f46888a;

    /* renamed from: b  reason: collision with root package name */
    final Map<i2.m, b> f46889b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final Map<i2.m, a> f46890c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    final Object f46891d = new Object();

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(i2.m mVar);
    }

    /* compiled from: WorkTimer.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final e0 f46892a;

        /* renamed from: b  reason: collision with root package name */
        private final i2.m f46893b;

        b(e0 e0Var, i2.m mVar) {
            this.f46892a = e0Var;
            this.f46893b = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f46892a.f46891d) {
                if (this.f46892a.f46889b.remove(this.f46893b) != null) {
                    a remove = this.f46892a.f46890c.remove(this.f46893b);
                    if (remove != null) {
                        remove.a(this.f46893b);
                    }
                } else {
                    androidx.work.n.e().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f46893b));
                }
            }
        }
    }

    public e0(androidx.work.t tVar) {
        this.f46888a = tVar;
    }

    public void a(i2.m mVar, long j10, a aVar) {
        synchronized (this.f46891d) {
            androidx.work.n e10 = androidx.work.n.e();
            String str = f46887e;
            e10.a(str, "Starting timer for " + mVar);
            b(mVar);
            b bVar = new b(this, mVar);
            this.f46889b.put(mVar, bVar);
            this.f46890c.put(mVar, aVar);
            this.f46888a.b(j10, bVar);
        }
    }

    public void b(i2.m mVar) {
        synchronized (this.f46891d) {
            if (this.f46889b.remove(mVar) != null) {
                androidx.work.n e10 = androidx.work.n.e();
                String str = f46887e;
                e10.a(str, "Stopping timer for " + mVar);
                this.f46890c.remove(mVar);
            }
        }
    }
}
