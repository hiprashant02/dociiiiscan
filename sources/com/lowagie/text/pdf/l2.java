package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
/* compiled from: PdfPRow.java */
/* loaded from: classes4.dex */
public class l2 {

    /* renamed from: a  reason: collision with root package name */
    protected j2[] f29747a;

    /* renamed from: b  reason: collision with root package name */
    protected float[] f29748b;

    /* renamed from: c  reason: collision with root package name */
    protected float[] f29749c;

    /* renamed from: d  reason: collision with root package name */
    protected float f29750d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f29751e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f29752f;

    public l2(j2[] j2VarArr) {
        this.f29750d = 0.0f;
        this.f29751e = false;
        this.f29747a = j2VarArr;
        this.f29748b = new float[j2VarArr.length];
        e();
    }

    public static float h(l lVar, float f10, float f11, float f12, float f13) {
        if (f10 > f12) {
            f12 = f10;
        }
        if (f11 > f13) {
            f13 = f11;
        }
        lVar.G(f10, f11, f12, f13);
        return f13;
    }

    public float a() {
        j2[] j2VarArr;
        this.f29750d = 0.0f;
        for (j2 j2Var : this.f29747a) {
            if (j2Var != null) {
                float k02 = j2Var.k0();
                if (k02 > this.f29750d && j2Var.m0() == 1) {
                    this.f29750d = k02;
                }
            }
        }
        this.f29751e = true;
        return this.f29750d;
    }

    public j2[] b() {
        return this.f29747a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float[] c(float f10) {
        j2[] j2VarArr;
        int i10 = 0;
        for (j2 j2Var : this.f29747a) {
            if (j2Var != null) {
                i10++;
            }
        }
        int i11 = 1;
        float[] fArr = new float[i10 + 1];
        fArr[0] = f10;
        for (j2 j2Var2 : this.f29747a) {
            if (j2Var2 != null) {
                fArr[i11] = fArr[i11 - 1] + j2Var2.H();
                i11++;
            }
        }
        return fArr;
    }

    public float d() {
        if (this.f29751e) {
            return this.f29750d;
        }
        return a();
    }

    public void e() {
        this.f29749c = new float[this.f29747a.length];
        int i10 = 0;
        while (true) {
            float[] fArr = this.f29749c;
            if (i10 < fArr.length) {
                fArr[i10] = 0.0f;
                i10++;
            } else {
                return;
            }
        }
    }

    protected void f(w0[] w0VarArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            e N = w0VarArr[i10].N();
            int T = N.T();
            w0VarArr[i10].h0();
            int[] iArr = this.f29752f;
            int i11 = i10 * 2;
            if (T == iArr[i11 + 1]) {
                N.y(iArr[i11]);
            }
        }
    }

    protected void g(w0[] w0VarArr, float f10, float f11, float f12, float f13, float f14, float f15) {
        if (this.f29752f == null) {
            this.f29752f = new int[8];
        }
        for (int i10 = 0; i10 < 4; i10++) {
            e N = w0VarArr[i10].N();
            int i11 = i10 * 2;
            this.f29752f[i11] = N.T();
            w0VarArr[i10].m0();
            w0VarArr[i10].y(f10, f11, f12, f13, f14, f15);
            this.f29752f[i11 + 1] = N.T();
        }
    }

    public void i(int i10, float f10) {
        if (i10 >= 0 && i10 < this.f29747a.length) {
            this.f29749c[i10] = f10;
        }
    }

    public void j(float f10) {
        this.f29750d = f10;
    }

    public boolean k(float[] fArr) {
        int length = fArr.length;
        j2[] j2VarArr = this.f29747a;
        int i10 = 0;
        if (length != j2VarArr.length) {
            return false;
        }
        System.arraycopy(fArr, 0, this.f29748b, 0, j2VarArr.length);
        this.f29751e = false;
        float f10 = 0.0f;
        while (i10 < fArr.length) {
            j2 j2Var = this.f29747a[i10];
            if (j2Var == null) {
                f10 += fArr[i10];
            } else {
                j2Var.T(f10);
                int b02 = j2Var.b0() + i10;
                while (i10 < b02) {
                    f10 += fArr[i10];
                    i10++;
                }
                i10--;
                j2Var.V(f10);
                j2Var.W(0.0f);
            }
            i10++;
        }
        return true;
    }

    public l2 l(m2 m2Var, int i10, float f10) {
        float h10;
        boolean z10;
        boolean z11;
        boolean z12;
        m2 m2Var2 = m2Var;
        int i11 = i10;
        j2[] j2VarArr = this.f29747a;
        j2[] j2VarArr2 = new j2[j2VarArr.length];
        float[] fArr = new float[j2VarArr.length];
        float[] fArr2 = new float[j2VarArr.length];
        int i12 = 0;
        boolean z13 = true;
        while (true) {
            j2[] j2VarArr3 = this.f29747a;
            if (i12 >= j2VarArr3.length) {
                break;
            }
            j2 j2Var = j2VarArr3[i12];
            if (j2Var == null) {
                if (m2Var2.O(i11, i12)) {
                    float x10 = m2Var.x(i10) + f10;
                    int i13 = i11;
                    while (true) {
                        i13--;
                        if (!m2Var2.O(i13, i12)) {
                            break;
                        }
                        x10 += m2Var2.x(i13);
                    }
                    l2 w10 = m2Var2.w(i13);
                    if (w10 != null && w10.b()[i12] != null) {
                        j2 j2Var2 = new j2(w10.b()[i12]);
                        j2VarArr2[i12] = j2Var2;
                        j2Var2.Z(x10);
                        j2VarArr2[i12].H0((w10.b()[i12].m0() - i11) + i13);
                        z13 = false;
                    }
                }
            } else {
                fArr[i12] = j2Var.h0();
                fArr2[i12] = j2Var.l0();
                com.lowagie.text.o j02 = j2Var.j0();
                j2 j2Var3 = new j2(j2Var);
                if (j02 != null) {
                    if (f10 > j2Var.d0() + j2Var.g0() + 2.0f) {
                        j2Var3.G0(null);
                        z13 = false;
                    }
                } else {
                    l e10 = l.e(j2Var.c0());
                    float z14 = j2Var.z() + j2Var.e0();
                    float E = j2Var.E() - j2Var.g0();
                    float E2 = (j2Var.E() + j2Var.d0()) - f10;
                    float B = j2Var.B() - j2Var.f0();
                    int D = j2Var.D();
                    if (D != 90 && D != 270) {
                        if (j2Var.q0()) {
                            B = 20000.0f;
                        }
                        h10 = h(e10, z14, E2, B, E);
                    } else {
                        h10 = h(e10, E2, z14, E, B);
                    }
                    try {
                        int p10 = e10.p(true);
                        if (e10.n() == h10) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            j2Var3.v0(l.e(j2Var.c0()));
                            e10.z(0.0f);
                            z11 = true;
                        } else {
                            z11 = true;
                            if ((p10 & 1) == 0) {
                                j2Var3.v0(e10);
                                e10.z(0.0f);
                            } else {
                                j2Var3.G0(null);
                            }
                        }
                        if (z13 && z10) {
                            z12 = z11;
                        } else {
                            z12 = false;
                        }
                        z13 = z12;
                    } catch (DocumentException e11) {
                        throw new ExceptionConverter(e11);
                    }
                }
                j2VarArr2[i12] = j2Var3;
                j2Var.w0(f10);
            }
            i12++;
            m2Var2 = m2Var;
            i11 = i10;
        }
        if (z13) {
            int i14 = 0;
            while (true) {
                j2[] j2VarArr4 = this.f29747a;
                if (i14 < j2VarArr4.length) {
                    j2 j2Var4 = j2VarArr4[i14];
                    if (j2Var4 != null) {
                        float f11 = fArr[i14];
                        if (f11 > 0.0f) {
                            j2Var4.w0(f11);
                        } else {
                            j2Var4.z0(fArr2[i14]);
                        }
                    }
                    i14++;
                } else {
                    return null;
                }
            }
        } else {
            a();
            l2 l2Var = new l2(j2VarArr2);
            l2Var.f29748b = (float[]) this.f29748b.clone();
            l2Var.a();
            return l2Var;
        }
    }

    public void m(float f10, float f11, float f12, j2 j2Var, w0[] w0VarArr) {
        sj.a k10 = j2Var.k();
        if (k10 != null || j2Var.J()) {
            float B = j2Var.B() + f10;
            float E = j2Var.E() + f11;
            float z10 = j2Var.z() + f10;
            float f13 = E - f12;
            if (k10 != null) {
                w0 w0Var = w0VarArr[1];
                w0Var.r0(k10);
                w0Var.Z(z10, f13, B - z10, E - f13);
                w0Var.K();
            }
            if (j2Var.J()) {
                com.lowagie.text.e0 e0Var = new com.lowagie.text.e0(z10, f13, B, E);
                e0Var.i(j2Var);
                e0Var.O(null);
                w0VarArr[2].a0(e0Var);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    public void n(int i10, int i11, float f10, float f11, w0[] w0VarArr) {
        int min;
        int i12;
        float z10;
        float H;
        float f12;
        float z11;
        l lVar;
        boolean z12;
        float z13;
        float E;
        float g02;
        if (!this.f29751e) {
            a();
        }
        if (i11 < 0) {
            min = this.f29747a.length;
        } else {
            min = Math.min(i11, this.f29747a.length);
        }
        if (i10 < 0) {
            i12 = 0;
        } else {
            i12 = i10;
        }
        if (i12 >= min) {
            return;
        }
        int i13 = i12;
        float f13 = f10;
        while (i13 >= 0 && this.f29747a[i13] == null) {
            if (i13 > 0) {
                f13 -= this.f29748b[i13 - 1];
            }
            i13--;
        }
        if (i13 < 0) {
            i13 = 0;
        }
        j2 j2Var = this.f29747a[i13];
        if (j2Var != null) {
            f13 -= j2Var.z();
        }
        float f14 = f13;
        for (int i14 = i13; i14 < min; i14++) {
            j2 j2Var2 = this.f29747a[i14];
            if (j2Var2 != null) {
                float f15 = this.f29750d + this.f29749c[i14];
                m(f14, f11, f15, j2Var2, w0VarArr);
                com.lowagie.text.o j02 = j2Var2.j0();
                float E2 = (j2Var2.E() + f11) - j2Var2.g0();
                if (j2Var2.y() <= f15) {
                    int o02 = j2Var2.o0();
                    if (o02 != 5) {
                        if (o02 == 6) {
                            E = ((j2Var2.E() + f11) - f15) + j2Var2.y();
                            g02 = j2Var2.g0();
                        }
                    } else {
                        E = j2Var2.E() + f11 + ((j2Var2.y() - f15) / 2.0f);
                        g02 = j2Var2.g0();
                    }
                    E2 = E - g02;
                }
                if (j02 != null) {
                    if (j2Var2.D() != 0) {
                        j02 = com.lowagie.text.o.p0(j02);
                        j02.X0(j02.j0() + ((float) ((j2Var2.D() * 3.141592653589793d) / 180.0d)));
                    }
                    if (j2Var2.y() > f15) {
                        j02.S0(100.0f);
                        j02.S0((((f15 - j2Var2.g0()) - j2Var2.d0()) / j02.v0()) * 100.0f);
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    float z14 = j2Var2.z() + f14 + j2Var2.e0();
                    if (z12) {
                        int i02 = j2Var2.i0();
                        if (i02 != 1) {
                            if (i02 == 2) {
                                z13 = ((j2Var2.B() + f14) - j2Var2.f0()) - j02.w0();
                            }
                            E2 = (j2Var2.E() + f11) - j2Var2.g0();
                        } else {
                            z13 = (((((j2Var2.z() + j2Var2.e0()) + j2Var2.B()) - j2Var2.f0()) - j02.w0()) / 2.0f) + f14;
                        }
                        z14 = z13;
                        E2 = (j2Var2.E() + f11) - j2Var2.g0();
                    }
                    j02.V0(z14, E2 - j02.v0());
                    try {
                        w0VarArr[3].f(j02);
                    } catch (DocumentException e10) {
                        throw new ExceptionConverter(e10);
                    }
                } else if (j2Var2.D() != 90 && j2Var2.D() != 270) {
                    float h02 = j2Var2.h0();
                    float B = (j2Var2.B() + f14) - j2Var2.f0();
                    float z15 = j2Var2.z() + f14 + j2Var2.e0();
                    if (j2Var2.q0()) {
                        int i03 = j2Var2.i0();
                        if (i03 != 1) {
                            if (i03 == 2 ? j2Var2.D() == 180 : j2Var2.D() != 180) {
                                B += 20000.0f;
                            } else {
                                z15 -= 20000.0f;
                            }
                        } else {
                            B += 10000.0f;
                            z15 -= 10000.0f;
                        }
                    }
                    l e11 = l.e(j2Var2.c0());
                    e11.w(w0VarArr);
                    float g03 = E2 - ((f15 - j2Var2.g0()) - j2Var2.d0());
                    if (h02 > 0.0f && j2Var2.y() > f15) {
                        E2 = (j2Var2.E() + f11) - j2Var2.g0();
                        g03 = j2Var2.d0() + ((j2Var2.E() + f11) - f15);
                    }
                    if ((E2 > g03 || e11.R()) && z15 < B) {
                        e11.G(z15, g03 - 0.001f, B, E2);
                        if (j2Var2.D() == 180) {
                            lVar = e11;
                            g(w0VarArr, -1.0f, 0.0f, 0.0f, -1.0f, z15 + B, (((f11 + f11) - f15) + j2Var2.d0()) - j2Var2.g0());
                        } else {
                            lVar = e11;
                        }
                        try {
                            try {
                                lVar.o();
                                if (j2Var2.D() == 180) {
                                }
                            } catch (Throwable th2) {
                                if (j2Var2.D() == 180) {
                                }
                                throw th2;
                            }
                        } catch (DocumentException e12) {
                            throw new ExceptionConverter(e12);
                        }
                    }
                } else {
                    float g04 = (f15 - j2Var2.g0()) - j2Var2.d0();
                    float H2 = (j2Var2.H() - j2Var2.e0()) - j2Var2.f0();
                    l e13 = l.e(j2Var2.c0());
                    e13.w(w0VarArr);
                    e13.G(0.0f, 0.0f, 0.001f + g04, -H2);
                    try {
                        e13.p(true);
                        float f16 = -e13.n();
                        f16 = (g04 <= 0.0f || H2 <= 0.0f) ? 0.0f : 0.0f;
                        if (f16 > 0.0f) {
                            if (j2Var2.s0()) {
                                f16 -= e13.j();
                            }
                            l e14 = l.e(j2Var2.c0());
                            e14.w(w0VarArr);
                            e14.G(-0.003f, -0.001f, g04 + 0.003f, f16);
                            if (j2Var2.D() == 90) {
                                float E3 = ((j2Var2.E() + f11) - f15) + j2Var2.d0();
                                int o03 = j2Var2.o0();
                                if (o03 != 5) {
                                    if (o03 != 6) {
                                        z11 = j2Var2.z() + f14 + j2Var2.e0() + f16;
                                    } else {
                                        z11 = ((j2Var2.z() + f14) + j2Var2.H()) - j2Var2.f0();
                                    }
                                } else {
                                    z11 = j2Var2.z() + f14 + ((((j2Var2.H() + j2Var2.e0()) - j2Var2.f0()) + f16) / 2.0f);
                                }
                                g(w0VarArr, 0.0f, 1.0f, -1.0f, 0.0f, z11, E3);
                            } else {
                                float E4 = (j2Var2.E() + f11) - j2Var2.g0();
                                int o04 = j2Var2.o0();
                                if (o04 != 5) {
                                    if (o04 != 6) {
                                        f12 = (((j2Var2.z() + f14) + j2Var2.H()) - j2Var2.f0()) - f16;
                                        g(w0VarArr, 0.0f, -1.0f, 1.0f, 0.0f, f12, E4);
                                    } else {
                                        z10 = j2Var2.z() + f14;
                                        H = j2Var2.e0();
                                    }
                                } else {
                                    z10 = j2Var2.z() + f14;
                                    H = (((j2Var2.H() + j2Var2.e0()) - j2Var2.f0()) - f16) / 2.0f;
                                }
                                f12 = z10 + H;
                                g(w0VarArr, 0.0f, -1.0f, 1.0f, 0.0f, f12, E4);
                            }
                            try {
                                try {
                                    e14.o();
                                } finally {
                                    f(w0VarArr);
                                }
                            } catch (DocumentException e15) {
                                throw new ExceptionConverter(e15);
                            }
                        }
                    } catch (DocumentException e16) {
                        throw new ExceptionConverter(e16);
                    }
                }
                k2 a02 = j2Var2.a0();
                if (a02 != null) {
                    a02.a(j2Var2, new com.lowagie.text.e0(j2Var2.z() + f14, (j2Var2.E() + f11) - f15, j2Var2.B() + f14, j2Var2.E() + f11), w0VarArr);
                }
            }
        }
    }

    public l2(l2 l2Var) {
        this.f29750d = 0.0f;
        this.f29751e = false;
        this.f29750d = l2Var.f29750d;
        this.f29751e = l2Var.f29751e;
        this.f29747a = new j2[l2Var.f29747a.length];
        int i10 = 0;
        while (true) {
            j2[] j2VarArr = this.f29747a;
            if (i10 < j2VarArr.length) {
                j2 j2Var = l2Var.f29747a[i10];
                if (j2Var != null) {
                    j2VarArr[i10] = new j2(j2Var);
                }
                i10++;
            } else {
                float[] fArr = new float[j2VarArr.length];
                this.f29748b = fArr;
                System.arraycopy(l2Var.f29748b, 0, fArr, 0, j2VarArr.length);
                e();
                return;
            }
        }
    }
}
