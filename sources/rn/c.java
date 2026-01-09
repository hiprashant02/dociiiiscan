package rn;
/* loaded from: classes5.dex */
abstract class c {

    /* renamed from: a  reason: collision with root package name */
    int f52108a;

    /* renamed from: b  reason: collision with root package name */
    int f52109b;

    /* loaded from: classes5.dex */
    static class a extends c {

        /* renamed from: c  reason: collision with root package name */
        org.bouncycastle.crypto.b f52110c;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f52110c = new org.bouncycastle.crypto.b(new sm.a());
        }
    }

    /* loaded from: classes5.dex */
    static class b extends c {
        public b(int i10, int i11) {
            super(i10, i11);
        }
    }

    public c(int i10, int i11) {
        this.f52108a = i10;
        this.f52109b = i11;
    }
}
