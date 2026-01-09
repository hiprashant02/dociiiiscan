package co;

import co.o;
/* loaded from: classes5.dex */
final class j extends o {

    /* renamed from: e  reason: collision with root package name */
    private final int f8224e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8225f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8226g;

    private j(b bVar) {
        super(bVar);
        this.f8224e = bVar.f8227e;
        this.f8225f = bVar.f8228f;
        this.f8226g = bVar.f8229g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.o
    public byte[] d() {
        byte[] d10 = super.d();
        oo.g.d(this.f8224e, d10, 16);
        oo.g.d(this.f8225f, d10, 20);
        oo.g.d(this.f8226g, d10, 24);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e() {
        return this.f8225f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int f() {
        return this.f8226g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int g() {
        return this.f8224e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes5.dex */
    public static class b extends o.a<b> {

        /* renamed from: e  reason: collision with root package name */
        private int f8227e;

        /* renamed from: f  reason: collision with root package name */
        private int f8228f;

        /* renamed from: g  reason: collision with root package name */
        private int f8229g;

        /* JADX INFO: Access modifiers changed from: protected */
        public b() {
            super(0);
            this.f8227e = 0;
            this.f8228f = 0;
            this.f8229g = 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public o l() {
            return new j(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b n(int i10) {
            this.f8228f = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b o(int i10) {
            this.f8229g = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b p(int i10) {
            this.f8227e = i10;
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
