package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import androidx.work.impl.p0;
import androidx.work.impl.utils.futures.b;
import androidx.work.m;
import androidx.work.n;
import f2.b;
import f2.d;
import f2.e;
import f2.f;
import i2.u;
import i2.v;
import j2.x;
import kotlin.jvm.internal.r;
import l2.a;
import l2.c;
import sk.d0;
import sk.o1;
import xj.e0;
/* compiled from: ConstraintTrackingWorker.kt */
/* loaded from: classes.dex */
public final class ConstraintTrackingWorker extends m implements d {

    /* renamed from: a */
    private final WorkerParameters f7302a;

    /* renamed from: b */
    private final Object f7303b;

    /* renamed from: c */
    private volatile boolean f7304c;

    /* renamed from: d */
    private final b<m.a> f7305d;

    /* renamed from: e */
    private m f7306e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        r.g(appContext, "appContext");
        r.g(workerParameters, "workerParameters");
        this.f7302a = workerParameters;
        this.f7303b = new Object();
        this.f7305d = b.s();
    }

    private final void d() {
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (this.f7305d.isCancelled()) {
            return;
        }
        String k10 = getInputData().k("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        n e10 = n.e();
        r.f(e10, "get()");
        if (k10 != null && k10.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            str6 = l2.d.f48228a;
            e10.c(str6, "No worker to delegate to.");
            b<m.a> future = this.f7305d;
            r.f(future, "future");
            l2.d.d(future);
            return;
        }
        m b10 = getWorkerFactory().b(getApplicationContext(), k10, this.f7302a);
        this.f7306e = b10;
        if (b10 == null) {
            str5 = l2.d.f48228a;
            e10.a(str5, "No worker to delegate to.");
            b<m.a> future2 = this.f7305d;
            r.f(future2, "future");
            l2.d.d(future2);
            return;
        }
        p0 p10 = p0.p(getApplicationContext());
        r.f(p10, "getInstance(applicationContext)");
        v J = p10.u().J();
        String uuid = getId().toString();
        r.f(uuid, "id.toString()");
        u g10 = J.g(uuid);
        if (g10 == null) {
            b<m.a> future3 = this.f7305d;
            r.f(future3, "future");
            l2.d.d(future3);
            return;
        }
        h2.n t10 = p10.t();
        r.f(t10, "workManagerImpl.trackers");
        e eVar = new e(t10);
        d0 b11 = p10.v().b();
        r.f(b11, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
        this.f7305d.addListener(new l2.b(f.b(eVar, g10, b11, this)), new x());
        if (eVar.a(g10)) {
            str2 = l2.d.f48228a;
            e10.a(str2, "Constraints met for delegate " + k10);
            try {
                m mVar = this.f7306e;
                r.d(mVar);
                com.google.common.util.concurrent.f<m.a> startWork = mVar.startWork();
                r.f(startWork, "delegate!!.startWork()");
                startWork.addListener(new c(this, startWork), getBackgroundExecutor());
                return;
            } catch (Throwable th2) {
                str3 = l2.d.f48228a;
                e10.b(str3, "Delegated worker " + k10 + " threw exception in startWork.", th2);
                synchronized (this.f7303b) {
                    if (this.f7304c) {
                        str4 = l2.d.f48228a;
                        e10.a(str4, "Constraints were unmet, Retrying.");
                        b<m.a> future4 = this.f7305d;
                        r.f(future4, "future");
                        l2.d.e(future4);
                        return;
                    }
                    b<m.a> future5 = this.f7305d;
                    r.f(future5, "future");
                    l2.d.d(future5);
                    return;
                }
            }
        }
        str = l2.d.f48228a;
        e10.a(str, "Constraints not met for delegate " + k10 + ". Requesting retry.");
        b<m.a> future6 = this.f7305d;
        r.f(future6, "future");
        l2.d.e(future6);
    }

    public static final void f(o1 job) {
        r.g(job, "$job");
        job.b(null);
    }

    public static final void g(ConstraintTrackingWorker this$0, com.google.common.util.concurrent.f innerFuture) {
        r.g(this$0, "this$0");
        r.g(innerFuture, "$innerFuture");
        synchronized (this$0.f7303b) {
            if (this$0.f7304c) {
                b<m.a> future = this$0.f7305d;
                r.f(future, "future");
                l2.d.e(future);
            } else {
                this$0.f7305d.q(innerFuture);
            }
            e0 e0Var = e0.f54843a;
        }
    }

    public static final void h(ConstraintTrackingWorker this$0) {
        r.g(this$0, "this$0");
        this$0.d();
    }

    @Override // f2.d
    public void e(u workSpec, f2.b state) {
        String str;
        r.g(workSpec, "workSpec");
        r.g(state, "state");
        n e10 = n.e();
        str = l2.d.f48228a;
        e10.a(str, "Constraints changed for " + workSpec);
        if (state instanceof b.C0526b) {
            synchronized (this.f7303b) {
                this.f7304c = true;
                e0 e0Var = e0.f54843a;
            }
        }
    }

    @Override // androidx.work.m
    public void onStopped() {
        int i10;
        super.onStopped();
        m mVar = this.f7306e;
        if (mVar != null && !mVar.isStopped()) {
            if (Build.VERSION.SDK_INT >= 31) {
                i10 = getStopReason();
            } else {
                i10 = 0;
            }
            mVar.stop(i10);
        }
    }

    @Override // androidx.work.m
    public com.google.common.util.concurrent.f<m.a> startWork() {
        getBackgroundExecutor().execute(new a(this));
        androidx.work.impl.utils.futures.b<m.a> future = this.f7305d;
        r.f(future, "future");
        return future;
    }
}
