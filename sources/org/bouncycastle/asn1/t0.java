package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class t0 extends x {
    public t0() {
    }

    public t0(e eVar) {
        super(eVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.r(z10, 49, this.f49833a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 3;
        }
        int length = this.f49833a.length;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.f49833a[i11].d().m(true);
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0(boolean z10, ol.c[] cVarArr) {
        super(z10, cVarArr);
    }
}
