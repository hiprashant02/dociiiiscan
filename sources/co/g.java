package co;

import co.o;
/* loaded from: classes5.dex */
final class g extends o {

    /* renamed from: e  reason: collision with root package name */
    private final int f8211e;

    /* renamed from: f  reason: collision with root package name */
    private final int f8212f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8213g;

    private g(b bVar) {
        super(bVar);
        this.f8211e = 0;
        this.f8212f = bVar.f8214e;
        this.f8213g = bVar.f8215f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // co.o
    public byte[] d() {
        byte[] d10 = super.d();
        oo.g.d(this.f8211e, d10, 16);
        oo.g.d(this.f8212f, d10, 20);
        oo.g.d(this.f8213g, d10, 24);
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e() {
        return this.f8212f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int f() {
        return this.f8213g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes5.dex */
    public static class b extends o.a<b> {

        /* renamed from: e  reason: collision with root package name */
        private int f8214e;

        /* renamed from: f  reason: collision with root package name */
        private int f8215f;

        /* JADX INFO: Access modifiers changed from: protected */
        public b() {
            super(2);
            this.f8214e = 0;
            this.f8215f = 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public o k() {
            return new g(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b m(int i10) {
            this.f8214e = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public b n(int i10) {
            this.f8215f = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // co.o.a
        /* renamed from: l */
        public b e() {
            return this;
        }
    }
}
