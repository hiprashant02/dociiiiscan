package androidx.work;

import androidx.work.w;
/* compiled from: OneTimeWorkRequest.kt */
/* loaded from: classes.dex */
public final class p extends w {

    /* renamed from: e  reason: collision with root package name */
    public static final b f7327e = new b(null);

    /* compiled from: OneTimeWorkRequest.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final p a(Class<? extends m> workerClass) {
            kotlin.jvm.internal.r.g(workerClass, "workerClass");
            return new a(workerClass).b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a builder) {
        super(builder.e(), builder.h(), builder.f());
        kotlin.jvm.internal.r.g(builder, "builder");
    }

    public static final p e(Class<? extends m> cls) {
        return f7327e.a(cls);
    }

    /* compiled from: OneTimeWorkRequest.kt */
    /* loaded from: classes.dex */
    public static final class a extends w.a<a, p> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends m> workerClass) {
            super(workerClass);
            kotlin.jvm.internal.r.g(workerClass, "workerClass");
        }

        @Override // androidx.work.w.a
        /* renamed from: l */
        public p c() {
            boolean z10;
            if (d() && h().f44800j.h()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return new p(this);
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
