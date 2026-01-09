package com.lowagie.text.pdf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: PdfStructureTreeRoot.java */
/* loaded from: classes4.dex */
public class k3 extends d1 {

    /* renamed from: k  reason: collision with root package name */
    private final Map<Integer, p0> f29709k;

    /* renamed from: l  reason: collision with root package name */
    private final u1 f29710l;

    /* renamed from: m  reason: collision with root package name */
    private final q3 f29711m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k3(q3 q3Var) {
        super(a2.Sa);
        this.f29709k = new HashMap();
        this.f29711m = q3Var;
        this.f29710l = q3Var.f0();
    }

    private void K(d1 d1Var, u1 u1Var) {
        h2 s10 = d1Var.s(a2.G6);
        if (s10 != null && s10.f()) {
            p0 p0Var = (p0) s10;
            if (!p0Var.D().get(0).k()) {
                List<h2> D = p0Var.D();
                for (int i10 = 0; i10 < D.size(); i10++) {
                    j3 j3Var = (j3) D.get(i10);
                    D.set(i10, j3Var.I());
                    K(j3Var, j3Var.I());
                }
            }
        }
        if (u1Var != null) {
            this.f29711m.E(d1Var, u1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        HashMap hashMap = new HashMap();
        for (Integer num : this.f29709k.keySet()) {
            hashMap.put(num, this.f29711m.B(this.f29709k.get(num)).a());
        }
        d1 a10 = e2.a(hashMap, this.f29711m);
        if (a10 != null) {
            D(a2.I8, this.f29711m.B(a10).a());
        }
        K(this, this.f29710l);
    }

    public u1 J() {
        return this.f29710l;
    }
}
