package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class c1 extends g {
    public c1(q qVar, m mVar, t tVar, int i10, t tVar2) {
        super(qVar, mVar, tVar, i10, tVar2);
    }

    @Override // org.bouncycastle.asn1.g
    w r() {
        boolean z10;
        e eVar = new e(4);
        q qVar = this.f49751a;
        if (qVar != null) {
            eVar.a(qVar);
        }
        m mVar = this.f49752b;
        if (mVar != null) {
            eVar.a(mVar);
        }
        t tVar = this.f49753c;
        if (tVar != null) {
            eVar.a(tVar.p());
        }
        int i10 = this.f49754d;
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        eVar.a(new r1(z10, i10, this.f49755e));
        return new o1(eVar);
    }

    public c1(o1 o1Var) {
        super(o1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.g, org.bouncycastle.asn1.t
    public t p() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.g, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
