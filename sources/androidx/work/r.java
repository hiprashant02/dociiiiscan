package androidx.work;

import androidx.work.w;
import java.util.concurrent.TimeUnit;
/* compiled from: PeriodicWorkRequest.kt */
/* loaded from: classes.dex */
public final class r extends w {

    /* renamed from: e  reason: collision with root package name */
    public static final b f7331e = new b(null);

    /* compiled from: PeriodicWorkRequest.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(a builder) {
        super(builder.e(), builder.h(), builder.f());
        kotlin.jvm.internal.r.g(builder, "builder");
    }

    /* compiled from: PeriodicWorkRequest.kt */
    /* loaded from: classes.dex */
    public static final class a extends w.a<a, r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends m> workerClass, long j10, TimeUnit repeatIntervalTimeUnit, long j11, TimeUnit flexIntervalTimeUnit) {
            super(workerClass);
            kotlin.jvm.internal.r.g(workerClass, "workerClass");
            kotlin.jvm.internal.r.g(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            kotlin.jvm.internal.r.g(flexIntervalTimeUnit, "flexIntervalTimeUnit");
            h().p(repeatIntervalTimeUnit.toMillis(j10), flexIntervalTimeUnit.toMillis(j11));
        }

        @Override // androidx.work.w.a
        /* renamed from: l */
        public r c() {
            boolean z10;
            if (d() && h().f44800j.h()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (!h().f44807q) {
                    return new r(this);
                }
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited".toString());
            }
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job".toString());
        }

        @Override // androidx.work.w.a
        /* renamed from: m */
        public a g() {
            return this;
        }
    }
}
