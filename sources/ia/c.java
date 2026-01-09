package ia;

import ia.n;
/* compiled from: AutoValue_SendRequest.java */
/* loaded from: classes2.dex */
final class c extends n {

    /* renamed from: a  reason: collision with root package name */
    private final o f45086a;

    /* renamed from: b  reason: collision with root package name */
    private final String f45087b;

    /* renamed from: c  reason: collision with root package name */
    private final ga.c<?> f45088c;

    /* renamed from: d  reason: collision with root package name */
    private final ga.d<?, byte[]> f45089d;

    /* renamed from: e  reason: collision with root package name */
    private final ga.b f45090e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AutoValue_SendRequest.java */
    /* loaded from: classes2.dex */
    public static final class b extends n.a {

        /* renamed from: a  reason: collision with root package name */
        private o f45091a;

        /* renamed from: b  reason: collision with root package name */
        private String f45092b;

        /* renamed from: c  reason: collision with root package name */
        private ga.c<?> f45093c;

        /* renamed from: d  reason: collision with root package name */
        private ga.d<?, byte[]> f45094d;

        /* renamed from: e  reason: collision with root package name */
        private ga.b f45095e;

        @Override // ia.n.a
        public n a() {
            String str = "";
            if (this.f45091a == null) {
                str = " transportContext";
            }
            if (this.f45092b == null) {
                str = str + " transportName";
            }
            if (this.f45093c == null) {
                str = str + " event";
            }
            if (this.f45094d == null) {
                str = str + " transformer";
            }
            if (this.f45095e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f45091a, this.f45092b, this.f45093c, this.f45094d, this.f45095e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ia.n.a
        n.a b(ga.b bVar) {
            if (bVar != null) {
                this.f45095e = bVar;
                return this;
            }
            throw new NullPointerException("Null encoding");
        }

        @Override // ia.n.a
        n.a c(ga.c<?> cVar) {
            if (cVar != null) {
                this.f45093c = cVar;
                return this;
            }
            throw new NullPointerException("Null event");
        }

        @Override // ia.n.a
        n.a d(ga.d<?, byte[]> dVar) {
            if (dVar != null) {
                this.f45094d = dVar;
                return this;
            }
            throw new NullPointerException("Null transformer");
        }

        @Override // ia.n.a
        public n.a e(o oVar) {
            if (oVar != null) {
                this.f45091a = oVar;
                return this;
            }
            throw new NullPointerException("Null transportContext");
        }

        @Override // ia.n.a
        public n.a f(String str) {
            if (str != null) {
                this.f45092b = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }
    }

    @Override // ia.n
    public ga.b b() {
        return this.f45090e;
    }

    @Override // ia.n
    ga.c<?> c() {
        return this.f45088c;
    }

    @Override // ia.n
    ga.d<?, byte[]> e() {
        return this.f45089d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f45086a.equals(nVar.f()) && this.f45087b.equals(nVar.g()) && this.f45088c.equals(nVar.c()) && this.f45089d.equals(nVar.e()) && this.f45090e.equals(nVar.b())) {
            return true;
        }
        return false;
    }

    @Override // ia.n
    public o f() {
        return this.f45086a;
    }

    @Override // ia.n
    public String g() {
        return this.f45087b;
    }

    public int hashCode() {
        return ((((((((this.f45086a.hashCode() ^ 1000003) * 1000003) ^ this.f45087b.hashCode()) * 1000003) ^ this.f45088c.hashCode()) * 1000003) ^ this.f45089d.hashCode()) * 1000003) ^ this.f45090e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f45086a + ", transportName=" + this.f45087b + ", event=" + this.f45088c + ", transformer=" + this.f45089d + ", encoding=" + this.f45090e + "}";
    }

    private c(o oVar, String str, ga.c<?> cVar, ga.d<?, byte[]> dVar, ga.b bVar) {
        this.f45086a = oVar;
        this.f45087b = str;
        this.f45088c = cVar;
        this.f45089d = dVar;
        this.f45090e = bVar;
    }
}
