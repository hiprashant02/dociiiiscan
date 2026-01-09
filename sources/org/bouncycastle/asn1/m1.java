package org.bouncycastle.asn1;

import java.io.OutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class m1 extends b2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public m1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.b2, org.bouncycastle.asn1.s
    void l(ol.c[] cVarArr) {
        for (ol.c cVar : cVarArr) {
            cVar.d().p().i(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b2, org.bouncycastle.asn1.s
    public void v(t tVar, boolean z10) {
        tVar.p().i(this, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b2, org.bouncycastle.asn1.s
    public void w(t[] tVarArr) {
        for (t tVar : tVarArr) {
            tVar.p().i(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.s
    public m1 d() {
        return this;
    }
}
