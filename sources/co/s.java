package co;

import java.io.IOException;
/* loaded from: classes5.dex */
public final class s extends q implements oo.c {

    /* renamed from: c  reason: collision with root package name */
    private final r f8260c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f8261d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f8262e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f8263f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f8264g;

    /* renamed from: h  reason: collision with root package name */
    private volatile long f8265h;

    /* renamed from: i  reason: collision with root package name */
    private volatile co.b f8266i;

    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final r f8267a;

        /* renamed from: b  reason: collision with root package name */
        private long f8268b = 0;

        /* renamed from: c  reason: collision with root package name */
        private long f8269c = -1;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8270d = null;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f8271e = null;

        /* renamed from: f  reason: collision with root package name */
        private byte[] f8272f = null;

        /* renamed from: g  reason: collision with root package name */
        private byte[] f8273g = null;

        /* renamed from: h  reason: collision with root package name */
        private co.b f8274h = null;

        /* renamed from: i  reason: collision with root package name */
        private byte[] f8275i = null;

        /* renamed from: j  reason: collision with root package name */
        private x f8276j = null;

        public b(r rVar) {
            this.f8267a = rVar;
        }

        public s k() {
            return new s(this);
        }

        public b l(co.b bVar) {
            if (bVar.b() == 0) {
                this.f8274h = new co.b(bVar, (1 << this.f8267a.a()) - 1);
            } else {
                this.f8274h = bVar;
            }
            return this;
        }

        public b m(long j10) {
            this.f8268b = j10;
            return this;
        }

        public b n(long j10) {
            this.f8269c = j10;
            return this;
        }

        public b o(byte[] bArr) {
            this.f8272f = a0.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f8273g = a0.c(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f8271e = a0.c(bArr);
            return this;
        }

        public b r(byte[] bArr) {
            this.f8270d = a0.c(bArr);
            return this;
        }
    }

    private s(b bVar) {
        super(true, bVar.f8267a.e());
        r rVar = bVar.f8267a;
        this.f8260c = rVar;
        if (rVar == null) {
            throw new NullPointerException("params == null");
        }
        int f10 = rVar.f();
        byte[] bArr = bVar.f8275i;
        if (bArr != null) {
            if (bVar.f8276j == null) {
                throw new NullPointerException("xmss == null");
            }
            int a10 = rVar.a();
            int i10 = (a10 + 7) / 8;
            this.f8265h = a0.a(bArr, 0, i10);
            if (!a0.l(a10, this.f8265h)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            int i11 = i10 + 0;
            this.f8261d = a0.g(bArr, i11, f10);
            int i12 = i11 + f10;
            this.f8262e = a0.g(bArr, i12, f10);
            int i13 = i12 + f10;
            this.f8263f = a0.g(bArr, i13, f10);
            int i14 = i13 + f10;
            this.f8264g = a0.g(bArr, i14, f10);
            int i15 = i14 + f10;
            try {
                this.f8266i = ((co.b) a0.f(a0.g(bArr, i15, bArr.length - i15), co.b.class)).f(bVar.f8276j.g());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        this.f8265h = bVar.f8268b;
        byte[] bArr2 = bVar.f8270d;
        if (bArr2 == null) {
            this.f8261d = new byte[f10];
        } else if (bArr2.length != f10) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
        } else {
            this.f8261d = bArr2;
        }
        byte[] bArr3 = bVar.f8271e;
        if (bArr3 == null) {
            this.f8262e = new byte[f10];
        } else if (bArr3.length != f10) {
            throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
        } else {
            this.f8262e = bArr3;
        }
        byte[] bArr4 = bVar.f8272f;
        if (bArr4 == null) {
            this.f8263f = new byte[f10];
        } else if (bArr4.length != f10) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
        } else {
            this.f8263f = bArr4;
        }
        byte[] bArr5 = bVar.f8273g;
        if (bArr5 == null) {
            this.f8264g = new byte[f10];
        } else if (bArr5.length != f10) {
            throw new IllegalArgumentException("size of root needs to be equal size of digest");
        } else {
            this.f8264g = bArr5;
        }
        co.b bVar2 = bVar.f8274h;
        if (bVar2 == null) {
            bVar2 = (!a0.l(rVar.a(), bVar.f8268b) || bArr4 == null || bArr2 == null) ? new co.b(bVar.f8269c + 1) : new co.b(rVar, bVar.f8268b, bArr4, bArr2);
        }
        this.f8266i = bVar2;
        if (bVar.f8269c >= 0 && bVar.f8269c != this.f8266i.b()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public r b() {
        return this.f8260c;
    }

    public byte[] c() {
        byte[] i10;
        synchronized (this) {
            int f10 = this.f8260c.f();
            int a10 = (this.f8260c.a() + 7) / 8;
            byte[] bArr = new byte[a10 + f10 + f10 + f10 + f10];
            a0.e(bArr, a0.q(this.f8265h, a10), 0);
            int i11 = a10 + 0;
            a0.e(bArr, this.f8261d, i11);
            int i12 = i11 + f10;
            a0.e(bArr, this.f8262e, i12);
            int i13 = i12 + f10;
            a0.e(bArr, this.f8263f, i13);
            a0.e(bArr, this.f8264g, i13 + f10);
            try {
                i10 = oo.a.i(bArr, a0.p(this.f8266i));
            } catch (IOException e10) {
                throw new IllegalStateException("error serializing bds state: " + e10.getMessage(), e10);
            }
        }
        return i10;
    }

    @Override // oo.c
    public byte[] getEncoded() {
        byte[] c10;
        synchronized (this) {
            c10 = c();
        }
        return c10;
    }
}
