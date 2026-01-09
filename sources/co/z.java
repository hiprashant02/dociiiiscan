package co;
/* loaded from: classes5.dex */
public final class z extends p implements oo.c {

    /* renamed from: c  reason: collision with root package name */
    private final x f8311c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8312d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f8313e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f8314f;

    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final x f8315a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f8316b = null;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f8317c = null;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8318d = null;

        public b(x xVar) {
            this.f8315a = xVar;
        }

        public z e() {
            return new z(this);
        }

        public b f(byte[] bArr) {
            this.f8318d = a0.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f8317c = a0.c(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f8316b = a0.c(bArr);
            return this;
        }
    }

    private z(b bVar) {
        super(false, bVar.f8315a.f());
        x xVar = bVar.f8315a;
        this.f8311c = xVar;
        if (xVar == null) {
            throw new NullPointerException("params == null");
        }
        int h10 = xVar.h();
        byte[] bArr = bVar.f8318d;
        if (bArr != null) {
            if (bArr.length == h10 + h10) {
                this.f8312d = 0;
                this.f8313e = a0.g(bArr, 0, h10);
                this.f8314f = a0.g(bArr, h10 + 0, h10);
                return;
            } else if (bArr.length != h10 + 4 + h10) {
                throw new IllegalArgumentException("public key has wrong size");
            } else {
                this.f8312d = oo.g.a(bArr, 0);
                this.f8313e = a0.g(bArr, 4, h10);
                this.f8314f = a0.g(bArr, 4 + h10, h10);
                return;
            }
        }
        if (xVar.e() != null) {
            this.f8312d = xVar.e().a();
        } else {
            this.f8312d = 0;
        }
        byte[] bArr2 = bVar.f8316b;
        if (bArr2 == null) {
            this.f8313e = new byte[h10];
        } else if (bArr2.length != h10) {
            throw new IllegalArgumentException("length of root must be equal to length of digest");
        } else {
            this.f8313e = bArr2;
        }
        byte[] bArr3 = bVar.f8317c;
        if (bArr3 == null) {
            this.f8314f = new byte[h10];
        } else if (bArr3.length != h10) {
            throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
        } else {
            this.f8314f = bArr3;
        }
    }

    public x b() {
        return this.f8311c;
    }

    public byte[] c() {
        return a0.c(this.f8314f);
    }

    public byte[] d() {
        return a0.c(this.f8313e);
    }

    public byte[] e() {
        byte[] bArr;
        int h10 = this.f8311c.h();
        int i10 = this.f8312d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[h10 + 4 + h10];
            oo.g.d(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[h10 + h10];
        }
        a0.e(bArr, this.f8313e, i11);
        a0.e(bArr, this.f8314f, i11 + h10);
        return bArr;
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return e();
    }
}
