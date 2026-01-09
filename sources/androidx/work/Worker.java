package androidx.work;

import android.content.Context;
import androidx.work.m;
/* loaded from: classes.dex */
public abstract class Worker extends m {
    androidx.work.impl.utils.futures.b<m.a> mFuture;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.mFuture.o(Worker.this.doWork());
            } catch (Throwable th2) {
                Worker.this.mFuture.p(th2);
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.b f6955a;

        b(androidx.work.impl.utils.futures.b bVar) {
            this.f6955a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6955a.o(Worker.this.getForegroundInfo());
            } catch (Throwable th2) {
                this.f6955a.p(th2);
            }
        }
    }

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract m.a doWork();

    public g getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // androidx.work.m
    public com.google.common.util.concurrent.f<g> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.b s10 = androidx.work.impl.utils.futures.b.s();
        getBackgroundExecutor().execute(new b(s10));
        return s10;
    }

    @Override // androidx.work.m
    public final com.google.common.util.concurrent.f<m.a> startWork() {
        this.mFuture = androidx.work.impl.utils.futures.b.s();
        getBackgroundExecutor().execute(new a());
        return this.mFuture;
    }
}
