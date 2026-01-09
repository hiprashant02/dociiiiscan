package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class p1 extends x {

    /* renamed from: d  reason: collision with root package name */
    private int f49806d;

    public p1() {
        this.f49806d = -1;
    }

    private int A() {
        if (this.f49806d < 0) {
            int length = this.f49833a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f49833a[i11].d().p().m(true);
            }
            this.f49806d = i10;
        }
        return this.f49806d;
    }

    private static boolean z(boolean z10) {
        if (z10) {
            return z10;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.s(z10, 49);
        m1 d10 = sVar.d();
        int length = this.f49833a.length;
        int i10 = 0;
        if (this.f49806d < 0 && length <= 16) {
            t[] tVarArr = new t[length];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                t p10 = this.f49833a[i12].d().p();
                tVarArr[i12] = p10;
                i11 += p10.m(true);
            }
            this.f49806d = i11;
            sVar.k(i11);
            while (i10 < length) {
                tVarArr[i10].i(d10, true);
                i10++;
            }
            return;
        }
        sVar.k(A());
        while (i10 < length) {
            this.f49833a[i10].d().p().i(d10, true);
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, A());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.x, org.bouncycastle.asn1.t
    public t p() {
        if (this.f49834b) {
            return this;
        }
        return super.p();
    }

    public p1(ol.c cVar) {
        super(cVar);
        this.f49806d = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p1(boolean z10, ol.c[] cVarArr) {
        super(z(z10), cVarArr);
        this.f49806d = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.x, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
