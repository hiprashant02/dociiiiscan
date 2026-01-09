package androidx.work;

import java.util.concurrent.Executor;
/* compiled from: Configuration.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: p  reason: collision with root package name */
    public static final C0100b f6971p = new C0100b(null);

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6972a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6973b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.work.a f6974c;

    /* renamed from: d  reason: collision with root package name */
    private final x f6975d;

    /* renamed from: e  reason: collision with root package name */
    private final j f6976e;

    /* renamed from: f  reason: collision with root package name */
    private final t f6977f;

    /* renamed from: g  reason: collision with root package name */
    private final androidx.core.util.a<Throwable> f6978g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.core.util.a<Throwable> f6979h;

    /* renamed from: i  reason: collision with root package name */
    private final String f6980i;

    /* renamed from: j  reason: collision with root package name */
    private final int f6981j;

    /* renamed from: k  reason: collision with root package name */
    private final int f6982k;

    /* renamed from: l  reason: collision with root package name */
    private final int f6983l;

    /* renamed from: m  reason: collision with root package name */
    private final int f6984m;

    /* renamed from: n  reason: collision with root package name */
    private final int f6985n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f6986o;

    /* compiled from: Configuration.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Executor f6987a;

        /* renamed from: b  reason: collision with root package name */
        private x f6988b;

        /* renamed from: c  reason: collision with root package name */
        private j f6989c;

        /* renamed from: d  reason: collision with root package name */
        private Executor f6990d;

        /* renamed from: e  reason: collision with root package name */
        private androidx.work.a f6991e;

        /* renamed from: f  reason: collision with root package name */
        private t f6992f;

        /* renamed from: g  reason: collision with root package name */
        private androidx.core.util.a<Throwable> f6993g;

        /* renamed from: h  reason: collision with root package name */
        private androidx.core.util.a<Throwable> f6994h;

        /* renamed from: i  reason: collision with root package name */
        private String f6995i;

        /* renamed from: k  reason: collision with root package name */
        private int f6997k;

        /* renamed from: j  reason: collision with root package name */
        private int f6996j = 4;

        /* renamed from: l  reason: collision with root package name */
        private int f6998l = Integer.MAX_VALUE;

        /* renamed from: m  reason: collision with root package name */
        private int f6999m = 20;

        /* renamed from: n  reason: collision with root package name */
        private int f7000n = androidx.work.c.c();

        public final b a() {
            return new b(this);
        }

        public final androidx.work.a b() {
            return this.f6991e;
        }

        public final int c() {
            return this.f7000n;
        }

        public final String d() {
            return this.f6995i;
        }

        public final Executor e() {
            return this.f6987a;
        }

        public final androidx.core.util.a<Throwable> f() {
            return this.f6993g;
        }

        public final j g() {
            return this.f6989c;
        }

        public final int h() {
            return this.f6996j;
        }

        public final int i() {
            return this.f6998l;
        }

        public final int j() {
            return this.f6999m;
        }

        public final int k() {
            return this.f6997k;
        }

        public final t l() {
            return this.f6992f;
        }

        public final androidx.core.util.a<Throwable> m() {
            return this.f6994h;
        }

        public final Executor n() {
            return this.f6990d;
        }

        public final x o() {
            return this.f6988b;
        }
    }

    /* compiled from: Configuration.kt */
    /* renamed from: androidx.work.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0100b {
        private C0100b() {
        }

        public /* synthetic */ C0100b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: Configuration.kt */
    /* loaded from: classes.dex */
    public interface c {
        b a();
    }

    public b(a builder) {
        kotlin.jvm.internal.r.g(builder, "builder");
        Executor e10 = builder.e();
        this.f6972a = e10 == null ? androidx.work.c.b(false) : e10;
        this.f6986o = builder.n() == null;
        Executor n10 = builder.n();
        this.f6973b = n10 == null ? androidx.work.c.b(true) : n10;
        androidx.work.a b10 = builder.b();
        this.f6974c = b10 == null ? new u() : b10;
        x o10 = builder.o();
        if (o10 == null) {
            o10 = x.c();
            kotlin.jvm.internal.r.f(o10, "getDefaultWorkerFactory()");
        }
        this.f6975d = o10;
        j g10 = builder.g();
        this.f6976e = g10 == null ? o.f7326a : g10;
        t l10 = builder.l();
        this.f6977f = l10 == null ? new androidx.work.impl.e() : l10;
        this.f6981j = builder.h();
        this.f6982k = builder.k();
        this.f6983l = builder.i();
        this.f6985n = builder.j();
        this.f6978g = builder.f();
        this.f6979h = builder.m();
        this.f6980i = builder.d();
        this.f6984m = builder.c();
    }

    public final androidx.work.a a() {
        return this.f6974c;
    }

    public final int b() {
        return this.f6984m;
    }

    public final String c() {
        return this.f6980i;
    }

    public final Executor d() {
        return this.f6972a;
    }

    public final androidx.core.util.a<Throwable> e() {
        return this.f6978g;
    }

    public final j f() {
        return this.f6976e;
    }

    public final int g() {
        return this.f6983l;
    }

    public final int h() {
        return this.f6985n;
    }

    public final int i() {
        return this.f6982k;
    }

    public final int j() {
        return this.f6981j;
    }

    public final t k() {
        return this.f6977f;
    }

    public final androidx.core.util.a<Throwable> l() {
        return this.f6979h;
    }

    public final Executor m() {
        return this.f6973b;
    }

    public final x n() {
        return this.f6975d;
    }
}
