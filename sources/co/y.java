package co;

import co.j;
import java.io.IOException;
/* loaded from: classes5.dex */
public final class y extends p implements oo.c {

    /* renamed from: c  reason: collision with root package name */
    private final x f8296c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f8297d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f8298e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f8299f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f8300g;

    /* renamed from: h  reason: collision with root package name */
    private volatile co.a f8301h;

    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final x f8302a;

        /* renamed from: b  reason: collision with root package name */
        private int f8303b = 0;

        /* renamed from: c  reason: collision with root package name */
        private int f8304c = -1;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f8305d = null;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f8306e = null;

        /* renamed from: f  reason: collision with root package name */
        private byte[] f8307f = null;

        /* renamed from: g  reason: collision with root package name */
        private byte[] f8308g = null;

        /* renamed from: h  reason: collision with root package name */
        private co.a f8309h = null;

        /* renamed from: i  reason: collision with root package name */
        private byte[] f8310i = null;

        public b(x xVar) {
            this.f8302a = xVar;
        }

        public y j() {
            return new y(this);
        }

        public b k(co.a aVar) {
            this.f8309h = aVar;
            return this;
        }

        public b l(int i10) {
            this.f8303b = i10;
            return this;
        }

        public b m(int i10) {
            this.f8304c = i10;
            return this;
        }

        public b n(byte[] bArr) {
            this.f8307f = a0.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f8308g = a0.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f8306e = a0.c(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f8305d = a0.c(bArr);
            return this;
        }
    }

    private y(b bVar) {
        super(true, bVar.f8302a.f());
        x xVar = bVar.f8302a;
        this.f8296c = xVar;
        if (xVar == null) {
            throw new NullPointerException("params == null");
        }
        int h10 = xVar.h();
        byte[] bArr = bVar.f8310i;
        if (bArr != null) {
            int b10 = xVar.b();
            int a10 = oo.g.a(bArr, 0);
            if (!a0.l(b10, a10)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f8297d = a0.g(bArr, 4, h10);
            int i10 = 4 + h10;
            this.f8298e = a0.g(bArr, i10, h10);
            int i11 = i10 + h10;
            this.f8299f = a0.g(bArr, i11, h10);
            int i12 = i11 + h10;
            this.f8300g = a0.g(bArr, i12, h10);
            int i13 = i12 + h10;
            try {
                co.a aVar = (co.a) a0.f(a0.g(bArr, i13, bArr.length - i13), co.a.class);
                if (aVar.b() != a10) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.f8301h = aVar.h(bVar.f8302a.g());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        byte[] bArr2 = bVar.f8305d;
        if (bArr2 == null) {
            this.f8297d = new byte[h10];
        } else if (bArr2.length != h10) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
        } else {
            this.f8297d = bArr2;
        }
        byte[] bArr3 = bVar.f8306e;
        if (bArr3 == null) {
            this.f8298e = new byte[h10];
        } else if (bArr3.length != h10) {
            throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
        } else {
            this.f8298e = bArr3;
        }
        byte[] bArr4 = bVar.f8307f;
        if (bArr4 == null) {
            this.f8299f = new byte[h10];
        } else if (bArr4.length != h10) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
        } else {
            this.f8299f = bArr4;
        }
        byte[] bArr5 = bVar.f8308g;
        if (bArr5 == null) {
            this.f8300g = new byte[h10];
        } else if (bArr5.length != h10) {
            throw new IllegalArgumentException("size of root needs to be equal size of digest");
        } else {
            this.f8300g = bArr5;
        }
        co.a aVar2 = bVar.f8309h;
        this.f8301h = aVar2 == null ? (bVar.f8303b >= (1 << xVar.b()) + (-2) || bArr4 == null || bArr2 == null) ? new co.a(xVar, (1 << xVar.b()) - 1, bVar.f8303b) : new co.a(xVar, bArr4, bArr2, (j) new j.b().l(), bVar.f8303b) : aVar2;
        if (bVar.f8304c >= 0 && bVar.f8304c != this.f8301h.c()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public x b() {
        return this.f8296c;
    }

    public byte[] c() {
        byte[] i10;
        synchronized (this) {
            int h10 = this.f8296c.h();
            byte[] bArr = new byte[h10 + 4 + h10 + h10 + h10];
            oo.g.d(this.f8301h.b(), bArr, 0);
            a0.e(bArr, this.f8297d, 4);
            int i11 = 4 + h10;
            a0.e(bArr, this.f8298e, i11);
            int i12 = i11 + h10;
            a0.e(bArr, this.f8299f, i12);
            a0.e(bArr, this.f8300g, i12 + h10);
            try {
                i10 = oo.a.i(bArr, a0.p(this.f8301h));
            } catch (IOException e10) {
                throw new RuntimeException("error serializing bds state: " + e10.getMessage());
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
