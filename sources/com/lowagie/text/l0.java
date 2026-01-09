package com.lowagie.text;

import com.lowagie.text.alignment.HorizontalAlignment;
import com.lowagie.text.alignment.VerticalAlignment;
import com.lowagie.text.pdf.j2;
import com.lowagie.text.pdf.m2;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: Table.java */
/* loaded from: classes4.dex */
public class l0 extends m0 implements w {
    private float A;
    private float B;
    private boolean C;
    private float[] D;
    private boolean E;
    protected boolean F;
    boolean G;
    boolean H;
    float I;
    protected boolean J;
    protected boolean K;
    protected boolean L;

    /* renamed from: t  reason: collision with root package name */
    private int f28949t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<g0> f28950u;

    /* renamed from: v  reason: collision with root package name */
    private sj.c f28951v;

    /* renamed from: w  reason: collision with root package name */
    private c f28952w;

    /* renamed from: x  reason: collision with root package name */
    private int f28953x;

    /* renamed from: y  reason: collision with root package name */
    private int f28954y;

    /* renamed from: z  reason: collision with root package name */
    private float f28955z;

    private void Z(c cVar) {
        if (cVar.l() == -1) {
            cVar.P(this.f28952w.l());
        }
        if (cVar.r() == -1.0f) {
            cVar.R(this.f28952w.r());
        }
        if (cVar.m() == null) {
            cVar.Q(this.f28952w.m());
        }
        if (cVar.k() == null) {
            cVar.O(this.f28952w.k());
        }
        if (cVar.d0() == -1) {
            cVar.o0(HorizontalAlignment.of(this.f28952w.d0()).orElse(HorizontalAlignment.UNDEFINED));
        }
        if (cVar.i0() == -1) {
            cVar.q0(VerticalAlignment.of(this.f28952w.i0()).orElse(VerticalAlignment.UNDEFINED));
        }
    }

    private void c0() {
        for (int i10 = 0; i10 < this.f28950u.size(); i10++) {
            try {
                for (int i11 = 0; i11 < this.f28949t; i11++) {
                    if (!this.f28950u.get(i10).l(i11)) {
                        Y(this.f28952w, new sj.c(i10, i11));
                    }
                }
            } catch (BadElementException e10) {
                throw new ExceptionConverter(e10);
            }
        }
    }

    private boolean o0(c cVar, sj.c cVar2) {
        int size;
        int i10;
        if (cVar2.f52518a < this.f28950u.size()) {
            if (cVar2.f52519b + cVar.a0() > this.f28949t) {
                return false;
            }
            if (this.f28950u.size() - cVar2.f52518a > cVar.g0()) {
                size = cVar.g0();
            } else {
                size = this.f28950u.size() - cVar2.f52518a;
            }
            if (this.f28949t - cVar2.f52519b > cVar.a0()) {
                i10 = cVar.a0();
            } else {
                i10 = this.f28949t - cVar2.f52519b;
            }
            for (int i11 = cVar2.f52518a; i11 < cVar2.f52518a + size; i11++) {
                for (int i12 = cVar2.f52519b; i12 < cVar2.f52519b + i10; i12++) {
                    if (this.f28950u.get(i11).l(i12)) {
                        return false;
                    }
                }
            }
            return true;
        } else if (cVar2.f52519b + cVar.a0() > this.f28949t) {
            return false;
        } else {
            return true;
        }
    }

    private void q0() {
        float[][] fArr;
        float[][] fArr2;
        int[] iArr;
        int[] iArr2;
        int i10;
        int[] iArr3;
        int i11 = this.f28949t;
        int[] iArr4 = new int[i11];
        float[][] fArr3 = new float[i11];
        int[] iArr5 = new int[this.f28950u.size()];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        boolean z10 = false;
        while (true) {
            float f10 = 0.0f;
            if (i13 >= this.f28949t) {
                break;
            }
            float[] fArr4 = null;
            int i15 = i12;
            int i16 = 1;
            while (i15 < this.f28950u.size()) {
                if (this.f28950u.get(i15).f(i13) instanceof l0) {
                    l0 l0Var = (l0) this.f28950u.get(i15).f(i13);
                    if (fArr4 == null) {
                        float[] fArr5 = l0Var.D;
                        i16 = fArr5.length;
                        iArr = iArr4;
                        iArr2 = iArr5;
                        i10 = i12;
                        fArr4 = fArr5;
                    } else {
                        int i17 = l0Var.e0().f52516a;
                        float[] fArr6 = new float[fArr4.length * i17];
                        float f11 = l0Var.D[i12] + f10;
                        iArr2 = iArr5;
                        int i18 = i12;
                        float f12 = f10;
                        float f13 = fArr4[i12] + f10;
                        int i19 = i18;
                        while (i12 < fArr4.length && i18 < i17) {
                            if (f11 > f13) {
                                fArr6[i19] = f13 - f12;
                                i12++;
                                if (i12 < fArr4.length) {
                                    f13 += fArr4[i12];
                                }
                                iArr3 = iArr4;
                            } else {
                                fArr6[i19] = f11 - f12;
                                i18++;
                                iArr3 = iArr4;
                                if (Math.abs(f11 - f13) < 1.0E-4d && (i12 = i12 + 1) < fArr4.length) {
                                    f13 += fArr4[i12];
                                }
                                if (i18 < i17) {
                                    f11 += l0Var.D[i18];
                                }
                            }
                            f12 += fArr6[i19];
                            i19++;
                            iArr4 = iArr3;
                        }
                        iArr = iArr4;
                        float[] fArr7 = new float[i19];
                        i10 = 0;
                        System.arraycopy(fArr6, 0, fArr7, 0, i19);
                        fArr4 = fArr7;
                        i16 = i19;
                    }
                    z10 = true;
                } else {
                    iArr = iArr4;
                    iArr2 = iArr5;
                    i10 = i12;
                }
                i15++;
                i12 = i10;
                iArr5 = iArr2;
                iArr4 = iArr;
                f10 = 0.0f;
            }
            fArr3[i13] = fArr4;
            i14 += i16;
            iArr4[i13] = i16;
            i13++;
            iArr5 = iArr5;
        }
        int[] iArr6 = iArr4;
        int[] iArr7 = iArr5;
        int i20 = i12;
        int i21 = i20;
        int i22 = i21;
        while (i21 < this.f28950u.size()) {
            int i23 = 1;
            for (int i24 = i20; i24 < this.f28949t; i24++) {
                if (this.f28950u.get(i21).f(i24) instanceof l0) {
                    l0 l0Var2 = (l0) this.f28950u.get(i21).f(i24);
                    if (l0Var2.e0().f52517b > i23) {
                        i23 = l0Var2.e0().f52517b;
                    }
                    z10 = true;
                }
            }
            i22 += i23;
            iArr7[i21] = i23;
            i21++;
        }
        if (i14 != this.f28949t || i22 != this.f28950u.size() || z10) {
            float[] fArr8 = new float[i14];
            int i25 = i20;
            int i26 = i25;
            while (true) {
                float[] fArr9 = this.D;
                if (i25 >= fArr9.length) {
                    break;
                }
                if (iArr6[i25] != 1) {
                    for (int i27 = i20; i27 < iArr6[i25]; i27++) {
                        fArr8[i26] = (this.D[i25] * fArr3[i25][i27]) / 100.0f;
                        i26++;
                    }
                } else {
                    fArr8[i26] = fArr9[i25];
                    i26++;
                }
                i25++;
            }
            ArrayList<g0> arrayList = new ArrayList<>(i22);
            for (int i28 = i20; i28 < i22; i28++) {
                arrayList.add(new g0(i14));
            }
            int i29 = i20;
            int i30 = i29;
            while (i29 < this.f28950u.size()) {
                int i31 = i20;
                int i32 = i31;
                while (i31 < this.f28949t) {
                    if (this.f28950u.get(i29).f(i31) instanceof l0) {
                        l0 l0Var3 = (l0) this.f28950u.get(i29).f(i31);
                        int[] iArr8 = new int[l0Var3.D.length + 1];
                        int i33 = i20;
                        int i34 = i33;
                        while (true) {
                            float[] fArr10 = l0Var3.D;
                            if (i33 >= fArr10.length) {
                                break;
                            }
                            iArr8[i33] = i32 + i34;
                            float f14 = fArr10[i33];
                            float f15 = 0.0f;
                            while (i34 < iArr6[i31]) {
                                f15 += fArr3[i31][i34];
                                float f16 = f14;
                                i34++;
                                if (Math.abs(f14 - f15) < 1.0E-4d) {
                                    break;
                                }
                                f14 = f16;
                            }
                            i33++;
                        }
                        iArr8[i33] = i34 + i32;
                        for (int i35 = 0; i35 < l0Var3.e0().f52517b; i35++) {
                            int i36 = 0;
                            while (i36 < l0Var3.e0().f52516a) {
                                m0 f02 = l0Var3.f0(i35, i36);
                                if (f02 != null) {
                                    int i37 = i32 + i36;
                                    if (f02 instanceof c) {
                                        c cVar = (c) f02;
                                        int i38 = iArr8[i36];
                                        fArr2 = fArr3;
                                        cVar.n0(iArr8[i36 + cVar.a0()] - i38);
                                        i37 = i38;
                                    } else {
                                        fArr2 = fArr3;
                                    }
                                    arrayList.get(i35 + i30).a(f02, i37);
                                } else {
                                    fArr2 = fArr3;
                                }
                                i36++;
                                fArr3 = fArr2;
                            }
                        }
                        fArr = fArr3;
                    } else {
                        fArr = fArr3;
                        m0 f03 = f0(i29, i31);
                        if (f03 instanceof c) {
                            c cVar2 = (c) f03;
                            cVar2.p0((((c) this.f28950u.get(i29).f(i31)).g0() + iArr7[i29]) - 1);
                            cVar2.n0((((c) this.f28950u.get(i29).f(i31)).a0() + iArr6[i31]) - 1);
                            r0(arrayList, cVar2, new sj.c(i30, i32));
                            i32 += iArr6[i31];
                            i31++;
                            fArr3 = fArr;
                            i20 = 0;
                        }
                    }
                    i32 += iArr6[i31];
                    i31++;
                    fArr3 = fArr;
                    i20 = 0;
                }
                i30 += iArr7[i29];
                i29++;
                fArr3 = fArr3;
                i20 = 0;
            }
            this.f28949t = i14;
            this.f28950u = arrayList;
            this.D = fArr8;
        }
    }

    private void r0(ArrayList<g0> arrayList, c cVar, sj.c cVar2) {
        int g02 = (cVar2.f52518a + cVar.g0()) - arrayList.size();
        Z(cVar);
        if (cVar2.f52518a + cVar.g0() > arrayList.size()) {
            for (int i10 = 0; i10 < g02; i10++) {
                arrayList.add(new g0(this.f28949t));
            }
        }
        int i11 = cVar2.f52518a;
        do {
            i11++;
            if (i11 >= cVar2.f52518a + cVar.g0()) {
                arrayList.get(cVar2.f52518a).a(cVar, cVar2.f52519b);
                return;
            }
        } while (arrayList.get(i11).m(cVar2.f52519b, cVar.a0()));
        throw new RuntimeException(p003if.a.a("addcell.error.in.reserve"));
    }

    private void t0(sj.c cVar) {
        int i10 = cVar.f52518a;
        int i11 = cVar.f52519b;
        do {
            i11++;
            if (i11 == this.f28949t) {
                i10++;
                i11 = 0;
            }
            if (i10 >= this.f28950u.size() || i11 >= this.f28949t) {
                break;
            }
        } while (this.f28950u.get(i10).l(i11));
        this.f28951v = new sj.c(i10, i11);
    }

    @Override // com.lowagie.text.e0
    public float H() {
        return this.B;
    }

    public void Y(c cVar, sj.c cVar2) {
        if (cVar != null) {
            if (cVar2 != null) {
                if (cVar.j0()) {
                    l0((l0) cVar.b0().next(), cVar2);
                }
                if (cVar2.f52518a >= 0) {
                    int i10 = cVar2.f52519b;
                    if (i10 <= 0 && i10 > this.f28949t) {
                        throw new BadElementException(p003if.a.a("column.coordinate.of.location.must.be.gt.eq.0.and.lt.nr.of.columns"));
                    }
                    if (o0(cVar, cVar2)) {
                        if (cVar.l() == -1) {
                            cVar.P(this.f28952w.l());
                        }
                        cVar.Z();
                        r0(this.f28950u, cVar, cVar2);
                        t0(cVar2);
                        return;
                    }
                    throw new BadElementException(p003if.a.f("adding.a.cell.at.the.location.1.2.with.a.colspan.of.3.and.a.rowspan.of.4.is.illegal.beyond.boundaries.overlapping", String.valueOf(cVar2.f52518a), String.valueOf(cVar2.f52519b), String.valueOf(cVar.a0()), String.valueOf(cVar.g0())));
                }
                throw new BadElementException(p003if.a.a("row.coordinate.of.location.must.be.gt.eq.0"));
            }
            throw new NullPointerException(p003if.a.a("addcell.point.has.null.value"));
        }
        throw new NullPointerException(p003if.a.a("addcell.cell.has.null.value"));
    }

    public void a0() {
        if (this.E) {
            q0();
            this.E = false;
        }
        if (this.F) {
            c0();
        }
    }

    @Override // com.lowagie.text.w
    public boolean b() {
        return this.L;
    }

    public m2 b0() {
        j2 j2Var;
        if (this.J) {
            s0(true);
            a0();
            m2 m2Var = new m2(this.D);
            m2Var.P(this.L);
            if (n0()) {
                m2Var.W(true);
            }
            j0 j0Var = new j0();
            j0Var.i(this);
            j0Var.Z(this.A);
            m2Var.a0(j0Var);
            m2Var.R(this.f28953x + 1);
            m2Var.Z(this.H);
            m2Var.U(this.G);
            if (!Float.isNaN(this.I)) {
                m2Var.Y(this.I);
            }
            m2Var.T(this.f28954y);
            if (this.C) {
                m2Var.b0(this.B);
                m2Var.V(true);
            } else {
                m2Var.c0(this.B);
            }
            Iterator p02 = p0();
            while (p02.hasNext()) {
                g0 g0Var = (g0) p02.next();
                for (int i10 = 0; i10 < g0Var.i(); i10++) {
                    m0 f10 = g0Var.f(i10);
                    if (f10 != null) {
                        if (f10 instanceof l0) {
                            j2Var = new j2(((l0) f10).b0());
                        } else if (f10 instanceof c) {
                            c cVar = (c) f10;
                            j2Var = cVar.Y();
                            j2Var.B0(this.f28955z + (this.A / 2.0f));
                            i0 i0Var = new i0(false);
                            i0Var.i(cVar);
                            i0Var.l0(this.A * 2.0f);
                            j2Var.t0(i0Var);
                        } else {
                            j2Var = new j2();
                        }
                        m2Var.a(j2Var);
                    }
                }
            }
            return m2Var;
        }
        throw new BadElementException(p003if.a.a("no.error.just.an.old.style.table"));
    }

    @Override // com.lowagie.text.w
    public void c() {
        u0(false);
        ArrayList<g0> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < g0() + 1; i10++) {
            arrayList.add(this.f28950u.get(i10));
        }
        this.f28950u = arrayList;
    }

    public int d0() {
        return this.f28949t;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public boolean e(k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    public sj.b e0() {
        return new sj.b(this.f28949t, v0());
    }

    public m0 f0(int i10, int i11) {
        return this.f28950u.get(i10).f(i11);
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public boolean g() {
        return true;
    }

    public int g0() {
        return this.f28953x;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public ArrayList<j> h() {
        return new ArrayList<>();
    }

    public float h0() {
        return this.I;
    }

    public float i0() {
        return this.f28955z;
    }

    public float j0() {
        return this.A;
    }

    public float[] k0(float f10, float f11) {
        float f12;
        int i10 = 1;
        float[] fArr = new float[this.f28949t + 1];
        if (this.C) {
            f12 = (this.B * 100.0f) / f11;
        } else {
            f12 = this.B;
        }
        int i11 = this.f28954y;
        if (i11 != 0) {
            if (i11 != 2) {
                fArr[0] = f10 + (((100.0f - f12) * f11) / 200.0f);
            } else {
                fArr[0] = f10 + (((100.0f - f12) * f11) / 100.0f);
            }
        } else {
            fArr[0] = f10;
        }
        float f13 = (f11 * f12) / 100.0f;
        while (true) {
            int i12 = this.f28949t;
            if (i10 < i12) {
                int i13 = i10 - 1;
                fArr[i10] = fArr[i13] + ((this.D[i13] * f13) / 100.0f);
                i10++;
            } else {
                fArr[i12] = fArr[0] + f13;
                return fArr;
            }
        }
    }

    public void l0(l0 l0Var, sj.c cVar) {
        if (l0Var != null) {
            if (cVar != null) {
                this.E = true;
                l0Var.a0();
                if (cVar.f52519b <= this.f28949t) {
                    int size = (cVar.f52518a + 1) - this.f28950u.size();
                    if (size > 0) {
                        for (int i10 = 0; i10 < size; i10++) {
                            this.f28950u.add(new g0(this.f28949t));
                        }
                    }
                    this.f28950u.get(cVar.f52518a).n(l0Var, cVar.f52519b);
                    t0(cVar);
                    return;
                }
                throw new IllegalArgumentException(p003if.a.d("inserttable.wrong.columnposition.1.of.location.max.eq.2", String.valueOf(cVar.f52519b), String.valueOf(this.f28949t)));
            }
            throw new NullPointerException(p003if.a.a("inserttable.point.has.null.value"));
        }
        throw new NullPointerException(p003if.a.a("inserttable.table.has.null.value"));
    }

    public boolean m0() {
        return this.H;
    }

    public boolean n0() {
        return this.K;
    }

    public Iterator p0() {
        return this.f28950u.iterator();
    }

    public void s0(boolean z10) {
        this.F = z10;
    }

    @Override // com.lowagie.text.e0, com.lowagie.text.j
    public int type() {
        return 22;
    }

    public void u0(boolean z10) {
        this.K = z10;
    }

    public int v0() {
        return this.f28950u.size();
    }
}
