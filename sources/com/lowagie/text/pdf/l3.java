package com.lowagie.text.pdf;

import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PdfTable.java */
/* loaded from: classes4.dex */
public class l3 extends com.lowagie.text.e0 {

    /* renamed from: t  reason: collision with root package name */
    private int f29753t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<s0> f29754u;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<s0> f29755v;

    /* renamed from: w  reason: collision with root package name */
    protected com.lowagie.text.l0 f29756w;

    /* renamed from: x  reason: collision with root package name */
    protected float[] f29757x;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l3(com.lowagie.text.l0 l0Var, float f10, float f11, float f12) {
        super(f10, f12, f11, f12);
        this.f29756w = l0Var;
        l0Var.a0();
        i(l0Var);
        this.f29753t = l0Var.d0();
        float[] k02 = l0Var.k0(f10, f11 - f10);
        this.f29757x = k02;
        T(k02[0]);
        float[] fArr = this.f29757x;
        V(fArr[fArr.length - 1]);
        this.f29754u = new ArrayList<>();
        this.f29755v = new ArrayList<>();
        f0();
    }

    private void f0() {
        boolean z10;
        s0 s0Var;
        int e02 = e0();
        int g02 = this.f29756w.g0() + 1;
        ArrayList arrayList = new ArrayList();
        int v02 = this.f29756w.v0() + 1;
        float[] fArr = new float[v02];
        for (int i10 = 0; i10 < v02; i10++) {
            fArr[i10] = w();
        }
        Iterator p02 = this.f29756w.p0();
        int i11 = 0;
        int i12 = 0;
        while (p02.hasNext()) {
            com.lowagie.text.g0 g0Var = (com.lowagie.text.g0) p02.next();
            if (g0Var.k()) {
                if (i11 < v02 - 1) {
                    int i13 = i11 + 1;
                    float f10 = fArr[i13];
                    float f11 = fArr[i11];
                    if (f10 > f11) {
                        fArr[i13] = f11;
                    }
                }
                z10 = false;
            } else {
                z10 = false;
                for (int i14 = 0; i14 < g0Var.i(); i14++) {
                    com.lowagie.text.c cVar = (com.lowagie.text.c) g0Var.f(i14);
                    if (cVar != null) {
                        float[] fArr2 = this.f29757x;
                        s0 s0Var2 = new s0(cVar, i11 + e02, fArr2[i14], fArr2[i14 + cVar.a0()], fArr[i11], Z(), Y());
                        if (i11 < g02) {
                            s0Var2.r0();
                            s0Var = s0Var2;
                            this.f29754u.add(s0Var);
                            if (!this.f29756w.n0()) {
                            }
                        } else {
                            s0Var = s0Var2;
                        }
                        try {
                            if ((fArr[i11] - s0Var.y()) - Y() < fArr[i11 + s0Var.p0()]) {
                                fArr[s0Var.p0() + i11] = (fArr[i11] - s0Var.y()) - Y();
                            }
                        } catch (ArrayIndexOutOfBoundsException unused) {
                            int i15 = v02 - 1;
                            if (fArr[i11] - s0Var.y() < fArr[i15]) {
                                fArr[i15] = fArr[i11] - s0Var.y();
                            }
                        }
                        s0Var.q0(i12);
                        z10 |= cVar.c0();
                        arrayList.add(s0Var);
                    }
                }
            }
            i11++;
            if (z10) {
                i12++;
            }
        }
        arrayList.size();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            s0 s0Var3 = (s0) it2.next();
            try {
                s0Var3.S(fArr[(s0Var3.o0() - e02) + s0Var3.p0()]);
            } catch (ArrayIndexOutOfBoundsException unused2) {
                s0Var3.S(fArr[v02 - 1]);
            }
        }
        this.f29755v.addAll(arrayList);
        S(fArr[v02 - 1]);
    }

    final float Y() {
        return this.f29756w.i0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float Z() {
        return this.f29756w.j0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a0() {
        return this.f29753t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<s0> b0() {
        return this.f29755v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<s0> c0() {
        return this.f29754u;
    }

    public final boolean d0() {
        return this.f29756w.m0();
    }

    int e0() {
        if (this.f29755v.isEmpty()) {
            return 0;
        }
        ArrayList<s0> arrayList = this.f29755v;
        return arrayList.get(arrayList.size() - 1).o0() + 1;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public int type() {
        return 22;
    }
}
