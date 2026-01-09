package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class o1 extends w {

    /* renamed from: c  reason: collision with root package name */
    private int f49801c;

    public o1() {
        this.f49801c = -1;
    }

    public static o1 C(w wVar) {
        return (o1) wVar.p();
    }

    private int D() {
        if (this.f49801c < 0) {
            int length = this.f49826a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f49826a[i11].d().p().m(true);
            }
            this.f49801c = i10;
        }
        return this.f49801c;
    }

    @Override // org.bouncycastle.asn1.w
    x A() {
        return new e2(false, B());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.s(z10, 48);
        m1 d10 = sVar.d();
        int length = this.f49826a.length;
        int i10 = 0;
        if (this.f49801c < 0 && length <= 16) {
            t[] tVarArr = new t[length];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                t p10 = this.f49826a[i12].d().p();
                tVarArr[i12] = p10;
                i11 += p10.m(true);
            }
            this.f49801c = i11;
            sVar.k(i11);
            while (i10 < length) {
                tVarArr[i10].i(d10, true);
                i10++;
            }
            return;
        }
        sVar.k(D());
        while (i10 < length) {
            this.f49826a[i10].d().p().i(d10, true);
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, D());
    }

    @Override // org.bouncycastle.asn1.w
    c x() {
        return new b1(m0.w(r()), false);
    }

    @Override // org.bouncycastle.asn1.w
    g y() {
        return new c1(this);
    }

    @Override // org.bouncycastle.asn1.w
    r z() {
        return new k1(p0.v(s()));
    }

    public o1(ol.c cVar) {
        super(cVar);
        this.f49801c = -1;
    }

    public o1(e eVar) {
        super(eVar);
        this.f49801c = -1;
    }

    public o1(ol.c[] cVarArr) {
        super(cVarArr);
        this.f49801c = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o1(ol.c[] cVarArr, boolean z10) {
        super(cVarArr, z10);
        this.f49801c = -1;
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.t
    t p() {
        return this;
    }

    @Override // org.bouncycastle.asn1.w, org.bouncycastle.asn1.t
    t q() {
        return this;
    }
}
