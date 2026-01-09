package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class z1 extends g {
    public z1(e eVar) {
        this(a2.a(eVar));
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
            eVar.a(tVar.q());
        }
        int i10 = this.f49754d;
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        eVar.a(new g2(z10, i10, this.f49755e));
        return new c2(eVar);
    }

    public z1(q qVar, m mVar, t tVar, int i10, t tVar2) {
        super(qVar, mVar, tVar, i10, tVar2);
    }

    public z1(c2 c2Var) {
        super(c2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.g, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
