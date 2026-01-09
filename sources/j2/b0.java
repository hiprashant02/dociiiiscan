package j2;

import android.content.Context;
import android.os.Build;
/* compiled from: WorkForegroundRunnable.java */
/* loaded from: classes.dex */
public class b0 implements Runnable {

    /* renamed from: g */
    static final String f46851g = androidx.work.n.i("WorkForegroundRunnable");

    /* renamed from: a */
    final androidx.work.impl.utils.futures.b<Void> f46852a = androidx.work.impl.utils.futures.b.s();

    /* renamed from: b */
    final Context f46853b;

    /* renamed from: c */
    final i2.u f46854c;

    /* renamed from: d */
    final androidx.work.m f46855d;

    /* renamed from: e */
    final androidx.work.h f46856e;

    /* renamed from: f */
    final k2.b f46857f;

    /* compiled from: WorkForegroundRunnable.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ androidx.work.impl.utils.futures.b f46858a;

        a(androidx.work.impl.utils.futures.b bVar) {
            b0.this = r1;
            this.f46858a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f46852a.isCancelled()) {
                return;
            }
            try {
                androidx.work.g gVar = (androidx.work.g) this.f46858a.get();
                if (gVar != null) {
                    androidx.work.n e10 = androidx.work.n.e();
                    String str = b0.f46851g;
                    e10.a(str, "Updating notification for " + b0.this.f46854c.f44793c);
                    b0 b0Var = b0.this;
                    b0Var.f46852a.q(b0Var.f46856e.a(b0Var.f46853b, b0Var.f46855d.getId(), gVar));
                    return;
                }
                throw new IllegalStateException("Worker was marked important (" + b0.this.f46854c.f44793c + ") but did not provide ForegroundInfo");
            } catch (Throwable th2) {
                b0.this.f46852a.p(th2);
            }
        }
    }

    public b0(Context context, i2.u uVar, androidx.work.m mVar, androidx.work.h hVar, k2.b bVar) {
        this.f46853b = context;
        this.f46854c = uVar;
        this.f46855d = mVar;
        this.f46856e = hVar;
        this.f46857f = bVar;
    }

    public /* synthetic */ void c(androidx.work.impl.utils.futures.b bVar) {
        if (!this.f46852a.isCancelled()) {
            bVar.q(this.f46855d.getForegroundInfoAsync());
        } else {
            bVar.cancel(true);
        }
    }

    public com.google.common.util.concurrent.f<Void> b() {
        return this.f46852a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f46854c.f44807q && Build.VERSION.SDK_INT < 31) {
            androidx.work.impl.utils.futures.b s10 = androidx.work.impl.utils.futures.b.s();
            this.f46857f.a().execute(new a0(this, s10));
            s10.addListener(new a(s10), this.f46857f.a());
            return;
        }
        this.f46852a.o(null);
    }
}
