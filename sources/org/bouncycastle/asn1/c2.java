package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class c2 extends w {

    /* renamed from: c  reason: collision with root package name */
    private int f49726c;

    public c2() {
        this.f49726c = -1;
    }

    private int C() {
        if (this.f49726c < 0) {
            int length = this.f49826a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f49826a[i11].d().q().m(true);
            }
            this.f49726c = i10;
        }
        return this.f49726c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public x A() {
        return new e2(false, B());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.s(z10, 48);
        b2 e10 = sVar.e();
        int length = this.f49826a.length;
        int i10 = 0;
        if (this.f49726c < 0 && length <= 16) {
            t[] tVarArr = new t[length];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                t q10 = this.f49826a[i12].d().q();
                tVarArr[i12] = q10;
                i11 += q10.m(true);
            }
            this.f49726c = i11;
            sVar.k(i11);
            while (i10 < length) {
                e10.v(tVarArr[i10], true);
                i10++;
            }
            return;
        }
        sVar.k(C());
        while (i10 < length) {
            e10.v(this.f49826a[i10].d(), true);
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, C());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public c x() {
        return new x1(m0.w(r()), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public g y() {
        return new z1(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public r z() {
        return new k1(p0.v(s()));
    }

    public c2(ol.c cVar) {
        super(cVar);
        this.f49726c = -1;
    }

    public c2(e eVar) {
        super(eVar);
        this.f49726c = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c2(ol.c[] cVarArr, boolean z10) {
        super(cVarArr, z10);
        this.f49726c = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
