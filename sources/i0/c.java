package i0;
/* compiled from: ResolutionSelector.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final i0.a f44725a;

    /* renamed from: b  reason: collision with root package name */
    private final d f44726b;

    /* renamed from: c  reason: collision with root package name */
    private final b f44727c;

    /* renamed from: d  reason: collision with root package name */
    private final int f44728d;

    c(i0.a aVar, d dVar, b bVar, int i10) {
        this.f44725a = aVar;
        this.f44726b = dVar;
        this.f44727c = bVar;
        this.f44728d = i10;
    }

    public int a() {
        return this.f44728d;
    }

    public i0.a b() {
        return this.f44725a;
    }

    public b c() {
        return this.f44727c;
    }

    public d d() {
        return this.f44726b;
    }

    /* compiled from: ResolutionSelector.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private i0.a f44729a;

        /* renamed from: b  reason: collision with root package name */
        private d f44730b;

        /* renamed from: c  reason: collision with root package name */
        private b f44731c;

        /* renamed from: d  reason: collision with root package name */
        private int f44732d;

        public a() {
            this.f44729a = i0.a.f44721c;
            this.f44730b = null;
            this.f44731c = null;
            this.f44732d = 0;
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public c a() {
            return new c(this.f44729a, this.f44730b, this.f44731c, this.f44732d);
        }

        public a c(int i10) {
            this.f44732d = i10;
            return this;
        }

        public a d(i0.a aVar) {
            this.f44729a = aVar;
            return this;
        }

        public a e(b bVar) {
            this.f44731c = bVar;
            return this;
        }

        public a f(d dVar) {
            this.f44730b = dVar;
            return this;
        }

        private a(c cVar) {
            this.f44729a = i0.a.f44721c;
            this.f44730b = null;
            this.f44731c = null;
            this.f44732d = 0;
            this.f44729a = cVar.b();
            this.f44730b = cVar.d();
            this.f44731c = cVar.c();
            this.f44732d = cVar.a();
        }
    }
}
