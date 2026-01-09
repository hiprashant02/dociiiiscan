package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
/* compiled from: ListenableWorker.java */
/* loaded from: classes.dex */
public abstract class m {
    private Context mAppContext;
    private volatile int mStopReason = -256;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    /* compiled from: ListenableWorker.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* compiled from: ListenableWorker.java */
        /* renamed from: androidx.work.m$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0105a extends a {

            /* renamed from: a  reason: collision with root package name */
            private final f f7320a;

            public C0105a() {
                this(f.f7026c);
            }

            public f e() {
                return this.f7320a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && C0105a.class == obj.getClass()) {
                    return this.f7320a.equals(((C0105a) obj).f7320a);
                }
                return false;
            }

            public int hashCode() {
                return (C0105a.class.getName().hashCode() * 31) + this.f7320a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f7320a + '}';
            }

            public C0105a(f fVar) {
                this.f7320a = fVar;
            }
        }

        /* compiled from: ListenableWorker.java */
        /* loaded from: classes.dex */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && b.class == obj.getClass()) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* compiled from: ListenableWorker.java */
        /* loaded from: classes.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            private final f f7321a;

            public c() {
                this(f.f7026c);
            }

            public f e() {
                return this.f7321a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && c.class == obj.getClass()) {
                    return this.f7321a.equals(((c) obj).f7321a);
                }
                return false;
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f7321a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f7321a + '}';
            }

            public c(f fVar) {
                this.f7321a = fVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0105a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new c();
        }

        public static a d(f fVar) {
            return new c(fVar);
        }
    }

    public m(Context context, WorkerParameters workerParameters) {
        if (context != null) {
            if (workerParameters != null) {
                this.mAppContext = context;
                this.mWorkerParams = workerParameters;
                return;
            }
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        throw new IllegalArgumentException("Application Context is null");
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.a();
    }

    public com.google.common.util.concurrent.f<g> getForegroundInfoAsync() {
        androidx.work.impl.utils.futures.b s10 = androidx.work.impl.utils.futures.b.s();
        s10.p(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return s10;
    }

    public final UUID getId() {
        return this.mWorkerParams.c();
    }

    public final f getInputData() {
        return this.mWorkerParams.d();
    }

    public final Network getNetwork() {
        return this.mWorkerParams.e();
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.g();
    }

    public final int getStopReason() {
        return this.mStopReason;
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.h();
    }

    public k2.b getTaskExecutor() {
        return this.mWorkerParams.i();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.mWorkerParams.j();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.mWorkerParams.k();
    }

    public x getWorkerFactory() {
        return this.mWorkerParams.l();
    }

    public final boolean isStopped() {
        if (this.mStopReason != -256) {
            return true;
        }
        return false;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public final com.google.common.util.concurrent.f<Void> setForegroundAsync(g gVar) {
        return this.mWorkerParams.b().a(getApplicationContext(), getId(), gVar);
    }

    public com.google.common.util.concurrent.f<Void> setProgressAsync(f fVar) {
        return this.mWorkerParams.f().a(getApplicationContext(), getId(), fVar);
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract com.google.common.util.concurrent.f<a> startWork();

    public final void stop(int i10) {
        this.mStopReason = i10;
        onStopped();
    }

    public void onStopped() {
    }
}
