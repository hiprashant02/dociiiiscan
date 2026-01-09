package co;

import co.o;
/* loaded from: classes5.dex */
final class i extends o {

    /* renamed from: e  reason: collision with root package name */
    private final int f8218e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8219f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8220g;

    private i(b bVar) {
        super(bVar);
        this.f8218e = bVar.f8221e;
        this.f8219f = bVar.f8222f;
        this.f8220g = bVar.f8223g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.o
    public byte[] d() {
        byte[] d10 = super.d();
        oo.g.d(this.f8218e, d10, 16);
        oo.g.d(this.f8219f, d10, 20);
        oo.g.d(this.f8220g, d10, 24);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e() {
        return this.f8218e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int f() {
        return this.f8219f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int g() {
        return this.f8220g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes5.dex */
    public static class b extends o.a<b> {

        /* renamed from: e  reason: collision with root package name */
        private int f8221e;

        /* renamed from: f  reason: collision with root package name */
        private int f8222f;

        /* renamed from: g  reason: collision with root package name */
        private int f8223g;

        /* JADX INFO: Access modifiers changed from: protected */
        public b() {
            super(1);
            this.f8221e = 0;
            this.f8222f = 0;
            this.f8223g = 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public o l() {
            return new i(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b n(int i10) {
            this.f8221e = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b o(int i10) {
            this.f8222f = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b p(int i10) {
            this.f8223g = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // co.o.a
        /* renamed from: m */
        public b e() {
            return this;
        }
    }
}
