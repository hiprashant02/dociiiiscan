package org.bouncycastle.asn1;

import java.io.OutputStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class b2 extends s {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b2(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.bouncycastle.asn1.s
    void l(ol.c[] cVarArr) {
        for (ol.c cVar : cVarArr) {
            cVar.d().q().i(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.s
    public void v(t tVar, boolean z10) {
        tVar.q().i(this, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.s
    public void w(t[] tVarArr) {
        for (t tVar : tVarArr) {
            tVar.q().i(this, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.s
    public b2 e() {
        return this;
    }
}
