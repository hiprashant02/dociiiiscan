package co;
/* loaded from: classes5.dex */
public final class t extends q implements oo.c {

    /* renamed from: c  reason: collision with root package name */
    private final r f8277c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8278d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f8279e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f8280f;

    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final r f8281a;

        /* renamed from: b  reason: collision with root package name */
        private byte[] f8282b = null;

        /* renamed from: c  reason: collision with root package name */
        private byte[] f8283c = null;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8284d = null;

        public b(r rVar) {
            this.f8281a = rVar;
        }

        public t e() {
            return new t(this);
        }

        public b f(byte[] bArr) {
            this.f8284d = a0.c(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f8283c = a0.c(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f8282b = a0.c(bArr);
            return this;
        }
    }

    private t(b bVar) {
        super(false, bVar.f8281a.e());
        r rVar = bVar.f8281a;
        this.f8277c = rVar;
        if (rVar == null) {
            throw new NullPointerException("params == null");
        }
        int f10 = rVar.f();
        byte[] bArr = bVar.f8284d;
        if (bArr != null) {
            if (bArr.length == f10 + f10) {
                this.f8278d = 0;
                this.f8279e = a0.g(bArr, 0, f10);
                this.f8280f = a0.g(bArr, f10 + 0, f10);
                return;
            } else if (bArr.length != f10 + 4 + f10) {
                throw new IllegalArgumentException("public key has wrong size");
            } else {
                this.f8278d = oo.g.a(bArr, 0);
                this.f8279e = a0.g(bArr, 4, f10);
                this.f8280f = a0.g(bArr, 4 + f10, f10);
                return;
            }
        }
        if (rVar.d() != null) {
            this.f8278d = rVar.d().a();
        } else {
            this.f8278d = 0;
        }
        byte[] bArr2 = bVar.f8282b;
        if (bArr2 == null) {
            this.f8279e = new byte[f10];
        } else if (bArr2.length != f10) {
            throw new IllegalArgumentException("length of root must be equal to length of digest");
        } else {
            this.f8279e = bArr2;
        }
        byte[] bArr3 = bVar.f8283c;
        if (bArr3 == null) {
            this.f8280f = new byte[f10];
        } else if (bArr3.length != f10) {
            throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
        } else {
            this.f8280f = bArr3;
        }
    }

    public r b() {
        return this.f8277c;
    }

    public byte[] c() {
        return a0.c(this.f8280f);
    }

    public byte[] d() {
        return a0.c(this.f8279e);
    }

    public byte[] e() {
        byte[] bArr;
        int f10 = this.f8277c.f();
        int i10 = this.f8278d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[f10 + 4 + f10];
            oo.g.d(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[f10 + f10];
        }
        a0.e(bArr, this.f8279e, i11);
        a0.e(bArr, this.f8280f, i11 + f10);
        return bArr;
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return e();
    }
}
