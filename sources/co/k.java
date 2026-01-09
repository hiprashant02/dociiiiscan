package co;

import co.j;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final m f8230a;

    /* renamed from: b  reason: collision with root package name */
    private final h f8231b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f8232c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f8233d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(m mVar) {
        if (mVar != null) {
            this.f8230a = mVar;
            int c10 = mVar.c();
            this.f8231b = new h(mVar.b(), c10);
            this.f8232c = new byte[c10];
            this.f8233d = new byte[c10];
            return;
        }
        throw new NullPointerException("params == null");
    }

    private byte[] a(byte[] bArr, int i10, int i11, j jVar) {
        int c10 = this.f8230a.c();
        if (bArr != null) {
            if (bArr.length == c10) {
                if (jVar != null) {
                    if (jVar.d() != null) {
                        int i12 = i10 + i11;
                        if (i12 <= this.f8230a.d() - 1) {
                            if (i11 == 0) {
                                return bArr;
                            }
                            byte[] a10 = a(bArr, i10, i11 - 1, jVar);
                            j jVar2 = (j) new j.b().g(jVar.b()).h(jVar.c()).p(jVar.g()).n(jVar.e()).o(i12 - 1).f(0).l();
                            byte[] c11 = this.f8231b.c(this.f8233d, jVar2.d());
                            byte[] c12 = this.f8231b.c(this.f8233d, ((j) new j.b().g(jVar2.b()).h(jVar2.c()).p(jVar2.g()).n(jVar2.e()).o(jVar2.f()).f(1).l()).d());
                            byte[] bArr2 = new byte[c10];
                            for (int i13 = 0; i13 < c10; i13++) {
                                bArr2[i13] = (byte) (a10[i13] ^ c12[i13]);
                            }
                            return this.f8231b.a(c11, bArr2);
                        }
                        throw new IllegalArgumentException("max chain length must not be greater than w");
                    }
                    throw new NullPointerException("otsHashAddress byte array == null");
                }
                throw new NullPointerException("otsHashAddress == null");
            }
            throw new IllegalArgumentException("startHash needs to be " + c10 + "bytes");
        }
        throw new NullPointerException("startHash == null");
    }

    private byte[] b(int i10) {
        if (i10 >= 0 && i10 < this.f8230a.a()) {
            return this.f8231b.c(this.f8232c, a0.q(i10, 32));
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public h c() {
        return this.f8231b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public m d() {
        return this.f8230a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n e(j jVar) {
        if (jVar != null) {
            byte[][] bArr = new byte[this.f8230a.a()];
            for (int i10 = 0; i10 < this.f8230a.a(); i10++) {
                jVar = (j) new j.b().g(jVar.b()).h(jVar.c()).p(jVar.g()).n(i10).o(jVar.f()).f(jVar.a()).l();
                bArr[i10] = a(b(i10), 0, this.f8230a.d() - 1, jVar);
            }
            return new n(this.f8230a, bArr);
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] f() {
        return oo.a.e(this.f8233d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] g(byte[] bArr, j jVar) {
        return this.f8231b.c(bArr, ((j) new j.b().g(jVar.b()).h(jVar.c()).p(jVar.g()).l()).d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length == this.f8230a.c()) {
                if (bArr2 != null) {
                    if (bArr2.length == this.f8230a.c()) {
                        this.f8232c = bArr;
                        this.f8233d = bArr2;
                        return;
                    }
                    throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
                }
                throw new NullPointerException("publicSeed == null");
            }
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        throw new NullPointerException("secretKeySeed == null");
    }
}
