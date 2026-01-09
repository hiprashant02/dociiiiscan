package io.grpc.internal;
/* compiled from: TransportTracer.java */
/* loaded from: classes5.dex */
public final class h2 {

    /* renamed from: l  reason: collision with root package name */
    private static final b f45769l = new b(e2.f45706a);

    /* renamed from: a  reason: collision with root package name */
    private final e2 f45770a;

    /* renamed from: b  reason: collision with root package name */
    private long f45771b;

    /* renamed from: c  reason: collision with root package name */
    private long f45772c;

    /* renamed from: d  reason: collision with root package name */
    private long f45773d;

    /* renamed from: e  reason: collision with root package name */
    private long f45774e;

    /* renamed from: f  reason: collision with root package name */
    private long f45775f;

    /* renamed from: g  reason: collision with root package name */
    private c f45776g;

    /* renamed from: h  reason: collision with root package name */
    private long f45777h;

    /* renamed from: i  reason: collision with root package name */
    private long f45778i;

    /* renamed from: j  reason: collision with root package name */
    private final z0 f45779j;

    /* renamed from: k  reason: collision with root package name */
    private volatile long f45780k;

    /* compiled from: TransportTracer.java */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final e2 f45781a;

        public b(e2 e2Var) {
            this.f45781a = e2Var;
        }

        public h2 a() {
            return new h2(this.f45781a);
        }
    }

    /* compiled from: TransportTracer.java */
    /* loaded from: classes5.dex */
    public interface c {
    }

    public static b a() {
        return f45769l;
    }

    public void b() {
        this.f45775f++;
    }

    public void c() {
        this.f45771b++;
        this.f45772c = this.f45770a.a();
    }

    public void d() {
        this.f45779j.add(1L);
        this.f45780k = this.f45770a.a();
    }

    public void e(int i10) {
        if (i10 == 0) {
            return;
        }
        this.f45777h += i10;
        this.f45778i = this.f45770a.a();
    }

    public void f(boolean z10) {
        if (z10) {
            this.f45773d++;
        } else {
            this.f45774e++;
        }
    }

    public void g(c cVar) {
        this.f45776g = (c) com.google.common.base.o.n(cVar);
    }

    public h2() {
        this.f45779j = a1.a();
        this.f45770a = e2.f45706a;
    }

    private h2(e2 e2Var) {
        this.f45779j = a1.a();
        this.f45770a = e2Var;
    }
}
