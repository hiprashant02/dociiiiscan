package k2;

import android.os.Handler;
import android.os.Looper;
import j2.u;
import java.util.concurrent.Executor;
import sk.d0;
import sk.g1;
/* compiled from: WorkManagerTaskExecutor.java */
/* loaded from: classes.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final u f47353a;

    /* renamed from: b  reason: collision with root package name */
    private final d0 f47354b;

    /* renamed from: c  reason: collision with root package name */
    final Handler f47355c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    private final Executor f47356d = new a();

    /* compiled from: WorkManagerTaskExecutor.java */
    /* loaded from: classes.dex */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            c.this.f47355c.post(runnable);
        }
    }

    public c(Executor executor) {
        u uVar = new u(executor);
        this.f47353a = uVar;
        this.f47354b = g1.a(uVar);
    }

    @Override // k2.b
    public Executor a() {
        return this.f47356d;
    }

    @Override // k2.b
    public d0 b() {
        return this.f47354b;
    }

    @Override // k2.b
    /* renamed from: e */
    public u c() {
        return this.f47353a;
    }
}
