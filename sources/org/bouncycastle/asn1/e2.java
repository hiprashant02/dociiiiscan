package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class e2 extends x {

    /* renamed from: d  reason: collision with root package name */
    private int f49741d;

    public e2() {
        this.f49741d = -1;
    }

    private int z() {
        if (this.f49741d < 0) {
            int length = this.f49833a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                i10 += this.f49833a[i11].d().q().m(true);
            }
            this.f49741d = i10;
        }
        return this.f49741d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.s(z10, 49);
        b2 e10 = sVar.e();
        int length = this.f49833a.length;
        int i10 = 0;
        if (this.f49741d < 0 && length <= 16) {
            t[] tVarArr = new t[length];
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                t q10 = this.f49833a[i12].d().q();
                tVarArr[i12] = q10;
                i11 += q10.m(true);
            }
            this.f49741d = i11;
            sVar.k(i11);
            while (i10 < length) {
                e10.v(tVarArr[i10], true);
                i10++;
            }
            return;
        }
        sVar.k(z());
        while (i10 < length) {
            e10.v(this.f49833a[i10].d(), true);
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, z());
    }

    public e2(e eVar) {
        super(eVar, false);
        this.f49741d = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e2(boolean z10, ol.c[] cVarArr) {
        super(z10, cVarArr);
        this.f49741d = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.x, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
