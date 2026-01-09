package androidx.camera.core;

import androidx.camera.core.c2;
import androidx.camera.core.impl.z;
/* compiled from: RetryPolicy.java */
/* loaded from: classes.dex */
public interface c2 {

    /* renamed from: a  reason: collision with root package name */
    public static final c2 f2727a = new c2() { // from class: androidx.camera.core.b2
        @Override // androidx.camera.core.c2
        public final c2.c b(c2.b bVar) {
            c2.c e10;
            e10 = c2.e(bVar);
            return e10;
        }
    };

    /* renamed from: b  reason: collision with root package name */
    public static final c2 f2728b = new z.b(f());

    /* renamed from: c  reason: collision with root package name */
    public static final c2 f2729c = new androidx.camera.core.impl.z(f());

    /* compiled from: RetryPolicy.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final c2 f2730a;

        /* renamed from: b  reason: collision with root package name */
        private long f2731b;

        public a(c2 c2Var) {
            this.f2730a = c2Var;
            this.f2731b = c2Var.a();
        }

        public c2 a() {
            c2 c2Var = this.f2730a;
            if (c2Var instanceof androidx.camera.core.impl.a2) {
                return ((androidx.camera.core.impl.a2) c2Var).c(this.f2731b);
            }
            return new androidx.camera.core.impl.j2(this.f2731b, this.f2730a);
        }
    }

    /* compiled from: RetryPolicy.java */
    /* loaded from: classes.dex */
    public interface b {
        Throwable a();

        long b();

        int getStatus();
    }

    /* compiled from: RetryPolicy.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: d  reason: collision with root package name */
        public static final c f2732d = new c(false, 0);

        /* renamed from: e  reason: collision with root package name */
        public static final c f2733e = new c(true);

        /* renamed from: f  reason: collision with root package name */
        public static final c f2734f = new c(true, 100);

        /* renamed from: g  reason: collision with root package name */
        public static c f2735g = new c(false, 0, true);

        /* renamed from: a  reason: collision with root package name */
        private final long f2736a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f2737b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f2738c;

        private c(boolean z10) {
            this(z10, a());
        }

        public static long a() {
            return 500L;
        }

        public long b() {
            return this.f2736a;
        }

        public boolean c() {
            return this.f2738c;
        }

        public boolean d() {
            return this.f2737b;
        }

        private c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        private c(boolean z10, long j10, boolean z11) {
            this.f2737b = z10;
            this.f2736a = j10;
            if (z11) {
                androidx.core.util.i.b(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f2738c = z11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ c e(b bVar) {
        return c.f2732d;
    }

    static long f() {
        return 6000L;
    }

    default long a() {
        return 0L;
    }

    c b(b bVar);
}
