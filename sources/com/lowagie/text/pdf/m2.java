package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.util.ArrayList;
/* compiled from: PdfPTable.java */
/* loaded from: classes4.dex */
public class m2 implements com.lowagie.text.w {

    /* renamed from: c  reason: collision with root package name */
    protected j2[] f29761c;

    /* renamed from: g  reason: collision with root package name */
    protected float[] f29765g;

    /* renamed from: h  reason: collision with root package name */
    protected float[] f29766h;

    /* renamed from: i  reason: collision with root package name */
    protected n2 f29767i;

    /* renamed from: j  reason: collision with root package name */
    protected int f29768j;

    /* renamed from: s  reason: collision with root package name */
    protected float f29777s;

    /* renamed from: t  reason: collision with root package name */
    protected float f29778t;

    /* renamed from: v  reason: collision with root package name */
    private boolean f29780v;

    /* renamed from: x  reason: collision with root package name */
    private boolean f29782x;

    /* renamed from: z  reason: collision with root package name */
    private int f29784z;

    /* renamed from: a  reason: collision with root package name */
    protected ArrayList<l2> f29759a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    protected float f29760b = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    protected int f29762d = 0;

    /* renamed from: e  reason: collision with root package name */
    protected j2 f29763e = new j2((com.lowagie.text.d0) null);

    /* renamed from: f  reason: collision with root package name */
    protected float f29764f = 0.0f;

    /* renamed from: k  reason: collision with root package name */
    protected float f29769k = 80.0f;

    /* renamed from: l  reason: collision with root package name */
    private int f29770l = 1;

    /* renamed from: m  reason: collision with root package name */
    private boolean f29771m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f29772n = false;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f29773o = false;

    /* renamed from: p  reason: collision with root package name */
    protected int f29774p = 0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f29775q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f29776r = true;

    /* renamed from: u  reason: collision with root package name */
    private boolean[] f29779u = {false, false};

    /* renamed from: w  reason: collision with root package name */
    private boolean f29781w = true;

    /* renamed from: y  reason: collision with root package name */
    protected boolean f29783y = true;
    protected boolean A = true;

    protected m2() {
    }

    public static m2 e0(m2 m2Var) {
        m2 m2Var2 = new m2();
        m2Var2.l(m2Var);
        return m2Var2;
    }

    private void g0() {
        int i10;
        if (this.f29774p == 3) {
            i10 = -1;
        } else {
            i10 = 1;
        }
        while (O(this.f29759a.size(), this.f29762d)) {
            this.f29762d += i10;
        }
    }

    public static w0[] i(w0 w0Var) {
        return new w0[]{w0Var, w0Var.M(), w0Var.M(), w0Var.M()};
    }

    public static void n(w0[] w0VarArr) {
        w0 w0Var = w0VarArr[0];
        w0Var.m0();
        w0Var.d(w0VarArr[1]);
        w0Var.h0();
        w0Var.m0();
        w0Var.z0(2);
        w0Var.g0();
        w0Var.d(w0VarArr[2]);
        w0Var.h0();
        w0Var.d(w0VarArr[3]);
    }

    public ArrayList<l2> A(int i10, int i11) {
        j2 j2Var;
        ArrayList<l2> arrayList = new ArrayList<>();
        if (i10 >= 0 && i11 <= f0()) {
            l2 f10 = f(i10, i11);
            int i12 = 0;
            while (i12 < v()) {
                int i13 = i10;
                while (true) {
                    int i14 = i13 - 1;
                    if (!O(i13, i12)) {
                        break;
                    }
                    l2 w10 = w(i14);
                    if (w10 != null && (j2Var = w10.b()[i12]) != null) {
                        f10.b()[i12] = new j2(j2Var);
                        int min = Math.min(j2Var.m0() + i14, i11);
                        float f11 = 0.0f;
                        for (int i15 = i10 + 1; i15 < min; i15++) {
                            f11 += x(i15);
                        }
                        f10.i(i12, f11);
                        f10.b()[i12].Z((B(i14, i12) - x(i10)) - f11);
                    }
                    i13 = i14;
                }
                j2 j2Var2 = f10.b()[i12];
                if (j2Var2 == null) {
                    i12++;
                } else {
                    i12 += j2Var2.b0();
                }
            }
            arrayList.add(f10);
            while (true) {
                i10++;
                if (i10 >= i11) {
                    break;
                }
                arrayList.add(f(i10, i11));
            }
        }
        return arrayList;
    }

    public float B(int i10, int i11) {
        l2 l2Var;
        float f10 = 0.0f;
        if (this.f29764f > 0.0f && i10 >= 0 && i10 < this.f29759a.size() && (l2Var = this.f29759a.get(i10)) != null && i11 < l2Var.b().length) {
            j2 j2Var = l2Var.b()[i11];
            if (j2Var == null) {
                return 0.0f;
            }
            for (int i12 = 0; i12 < j2Var.m0(); i12++) {
                f10 += x(i10 + i12);
            }
        }
        return f10;
    }

    public float C() {
        return this.f29760b;
    }

    public float D() {
        return this.f29764f;
    }

    public float E() {
        return this.f29769k;
    }

    public boolean F() {
        return this.f29779u[0];
    }

    public boolean G(boolean z10) {
        if (z10) {
            return this.f29779u[0];
        }
        return this.f29779u[1];
    }

    public boolean H() {
        return this.f29780v;
    }

    public boolean I() {
        return this.f29775q;
    }

    public boolean J() {
        return this.f29771m;
    }

    public boolean K() {
        return this.f29772n;
    }

    public boolean L() {
        return this.f29781w;
    }

    public boolean M() {
        return this.f29776r;
    }

    j2 N(int i10, int i11) {
        j2[] b10 = this.f29759a.get(i10).b();
        for (int i12 = 0; i12 < b10.length; i12++) {
            j2 j2Var = b10[i12];
            if (j2Var != null && i11 >= i12 && i11 < j2Var.b0() + i12) {
                return b10[i12];
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean O(int i10, int i11) {
        if (i11 >= v() || i11 < 0 || i10 < 1) {
            return false;
        }
        int i12 = i10 - 1;
        if (this.f29759a.get(i12) == null) {
            return false;
        }
        j2 N = N(i12, i11);
        while (N == null && i12 > 0) {
            i12--;
            if (this.f29759a.get(i12) == null) {
                return false;
            }
            N = N(i12, i11);
        }
        int i13 = i10 - i12;
        if (N == null) {
            int i14 = i11 - 1;
            j2 N2 = N(i12, i14);
            while (N2 == null && i12 > 0) {
                i14--;
                N2 = N(i12, i14);
            }
            if (N2 == null || N2.m0() <= i13) {
                return false;
            }
            return true;
        }
        if (N.m0() == 1 && i13 > 1) {
            int i15 = i11 - 1;
            l2 l2Var = this.f29759a.get(i12 + 1);
            i13--;
            N = l2Var.b()[i15];
            while (N == null && i15 > 0) {
                i15--;
                N = l2Var.b()[i15];
            }
        }
        if (N == null || N.m0() <= i13) {
            return false;
        }
        return true;
    }

    public void P(boolean z10) {
        this.f29783y = z10;
    }

    public void Q(boolean z10) {
        boolean[] zArr = this.f29779u;
        zArr[0] = z10;
        zArr[1] = z10;
    }

    public void R(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f29768j = i10;
    }

    public void S(boolean z10) {
        this.f29780v = z10;
    }

    public void T(int i10) {
        this.f29770l = i10;
    }

    public void U(boolean z10) {
        this.f29782x = z10;
    }

    public void V(boolean z10) {
        this.f29775q = z10;
    }

    public void W(boolean z10) {
        this.f29771m = z10;
    }

    public void X(float f10) {
        this.f29778t = f10;
    }

    public void Y(float f10) {
        this.f29777s = f10;
    }

    public void Z(boolean z10) {
        this.f29781w = z10;
    }

    public void a(j2 j2Var) {
        boolean z10;
        int i10;
        j2[] j2VarArr;
        this.A = false;
        j2 j2Var2 = new j2(j2Var);
        int min = Math.min(Math.max(j2Var2.b0(), 1), this.f29761c.length - this.f29762d);
        j2Var2.u0(min);
        if (min != 1) {
            this.f29773o = true;
        }
        if (j2Var2.n0() == 0) {
            j2Var2.I0(this.f29774p);
        }
        g0();
        int i11 = this.f29762d;
        j2[] j2VarArr2 = this.f29761c;
        if (i11 < j2VarArr2.length) {
            j2VarArr2[i11] = j2Var2;
            this.f29762d = i11 + min;
            z10 = true;
        } else {
            z10 = false;
        }
        g0();
        while (true) {
            i10 = this.f29762d;
            j2VarArr = this.f29761c;
            if (i10 < j2VarArr.length) {
                break;
            }
            int v10 = v();
            if (this.f29774p == 3) {
                j2[] j2VarArr3 = new j2[v10];
                int length = this.f29761c.length;
                int i12 = 0;
                while (true) {
                    j2[] j2VarArr4 = this.f29761c;
                    if (i12 >= j2VarArr4.length) {
                        break;
                    }
                    j2 j2Var3 = j2VarArr4[i12];
                    int b02 = j2Var3.b0();
                    length -= b02;
                    j2VarArr3[length] = j2Var3;
                    i12 = i12 + (b02 - 1) + 1;
                }
                this.f29761c = j2VarArr3;
            }
            l2 l2Var = new l2(this.f29761c);
            if (this.f29764f > 0.0f) {
                l2Var.k(this.f29766h);
                this.f29760b += l2Var.d();
            }
            this.f29759a.add(l2Var);
            this.f29761c = new j2[v10];
            this.f29762d = 0;
            g0();
            this.A = true;
        }
        if (!z10) {
            j2VarArr[i10] = j2Var2;
            this.f29762d = i10 + min;
        }
    }

    public void a0(n2 n2Var) {
        if (n2Var == null) {
            this.f29767i = null;
            return;
        }
        n2 n2Var2 = this.f29767i;
        if (n2Var2 == null) {
            this.f29767i = n2Var;
        } else if (n2Var2 instanceof of.b) {
            ((of.b) n2Var2).a(n2Var);
        } else {
            of.b bVar = new of.b();
            bVar.a(this.f29767i);
            bVar.a(n2Var);
            this.f29767i = bVar;
        }
    }

    @Override // com.lowagie.text.w
    public boolean b() {
        return this.f29783y;
    }

    public void b0(float f10) {
        if (this.f29764f == f10) {
            return;
        }
        this.f29764f = f10;
        this.f29760b = 0.0f;
        k();
        j(true);
    }

    @Override // com.lowagie.text.w
    public void c() {
        m();
        W(true);
    }

    public void c0(float f10) {
        this.f29769k = f10;
    }

    @Override // com.lowagie.text.j
    public boolean d() {
        return true;
    }

    public void d0(float[] fArr) {
        if (fArr.length == v()) {
            float[] fArr2 = new float[fArr.length];
            this.f29765g = fArr2;
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.f29766h = new float[fArr.length];
            this.f29760b = 0.0f;
            k();
            j(true);
            return;
        }
        throw new DocumentException(p003if.a.a("wrong.number.of.columns"));
    }

    @Override // com.lowagie.text.j
    public boolean e(com.lowagie.text.k kVar) {
        try {
            return kVar.f(this);
        } catch (DocumentException unused) {
            return false;
        }
    }

    protected l2 f(int i10, int i11) {
        l2 l2Var = new l2(w(i10));
        l2Var.e();
        j2[] b10 = l2Var.b();
        for (int i12 = 0; i12 < b10.length; i12++) {
            j2 j2Var = b10[i12];
            if (j2Var != null && j2Var.m0() != 1) {
                int min = Math.min(i11, j2Var.m0() + i10);
                float f10 = 0.0f;
                for (int i13 = 1 + i10; i13 < min; i13++) {
                    f10 += x(i13);
                }
                l2Var.i(i12, f10);
            }
        }
        return l2Var;
    }

    public int f0() {
        return this.f29759a.size();
    }

    @Override // com.lowagie.text.j
    public boolean g() {
        return true;
    }

    @Override // com.lowagie.text.j
    public ArrayList<com.lowagie.text.j> h() {
        return new ArrayList<>();
    }

    public float h0() {
        return this.f29778t;
    }

    public float i0() {
        return this.f29777s;
    }

    public float j(boolean z10) {
        if (this.f29764f <= 0.0f) {
            return 0.0f;
        }
        this.f29760b = 0.0f;
        for (int i10 = 0; i10 < this.f29759a.size(); i10++) {
            this.f29760b += y(i10, z10);
        }
        return this.f29760b;
    }

    public float j0(int i10, int i11, float f10, float f11, w0 w0Var) {
        return l0(0, -1, i10, i11, f10, f11, w0Var);
    }

    protected void k() {
        float f10 = 0.0f;
        if (this.f29764f <= 0.0f) {
            return;
        }
        int v10 = v();
        for (int i10 = 0; i10 < v10; i10++) {
            f10 += this.f29765g[i10];
        }
        for (int i11 = 0; i11 < v10; i11++) {
            this.f29766h[i11] = (this.f29764f * this.f29765g[i11]) / f10;
        }
    }

    public float k0(int i10, int i11, float f10, float f11, w0[] w0VarArr) {
        return m0(0, -1, i10, i11, f10, f11, w0VarArr);
    }

    protected void l(m2 m2Var) {
        this.f29765g = new float[m2Var.v()];
        this.f29766h = new float[m2Var.v()];
        System.arraycopy(m2Var.f29765g, 0, this.f29765g, 0, v());
        System.arraycopy(m2Var.f29766h, 0, this.f29766h, 0, v());
        this.f29764f = m2Var.f29764f;
        this.f29760b = m2Var.f29760b;
        this.f29762d = 0;
        this.f29767i = m2Var.f29767i;
        this.f29774p = m2Var.f29774p;
        this.f29763e = new j2(m2Var.f29763e);
        this.f29761c = new j2[m2Var.f29761c.length];
        this.f29773o = m2Var.f29773o;
        this.f29776r = m2Var.f29776r;
        this.f29778t = m2Var.f29778t;
        this.f29777s = m2Var.f29777s;
        this.f29768j = m2Var.f29768j;
        this.f29784z = m2Var.f29784z;
        this.f29775q = m2Var.f29775q;
        this.f29779u = m2Var.f29779u;
        this.f29780v = m2Var.f29780v;
        this.f29769k = m2Var.f29769k;
        this.f29781w = m2Var.f29781w;
        this.f29771m = m2Var.f29771m;
        this.f29772n = m2Var.f29772n;
        this.f29770l = m2Var.f29770l;
        this.f29782x = m2Var.f29782x;
        this.f29783y = m2Var.f29783y;
    }

    public float l0(int i10, int i11, int i12, int i13, float f10, float f11, w0 w0Var) {
        int min;
        int min2;
        float f12;
        int v10 = v();
        boolean z10 = false;
        if (i10 < 0) {
            min = 0;
        } else {
            min = Math.min(i10, v10);
        }
        if (i11 < 0) {
            min2 = v10;
        } else {
            min2 = Math.min(i11, v10);
        }
        z10 = (min == 0 && min2 == v10) ? true : true;
        if (z10) {
            float f13 = 0.0f;
            float f14 = 0.0f;
            for (int i14 = min; i14 < min2; i14++) {
                f14 += this.f29766h[i14];
            }
            w0Var.m0();
            if (min == 0) {
                f12 = 10000.0f;
            } else {
                f12 = 0.0f;
            }
            if (min2 == v10) {
                f13 = 10000.0f;
            }
            w0Var.Z(f10 - f12, -10000.0f, f14 + f12 + f13, 20000.0f);
            w0Var.s();
            w0Var.X();
        }
        w0[] i15 = i(w0Var);
        float m02 = m0(min, min2, i12, i13, f10, f11, i15);
        n(i15);
        if (z10) {
            w0Var.h0();
        }
        return m02;
    }

    public void m() {
        ArrayList<l2> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < this.f29768j; i10++) {
            arrayList.add(this.f29759a.get(i10));
        }
        this.f29759a = arrayList;
        this.f29760b = 0.0f;
        if (this.f29764f > 0.0f) {
            this.f29760b = r();
        }
    }

    public float m0(int i10, int i11, int i12, int i13, float f10, float f11, w0[] w0VarArr) {
        int i14;
        int min;
        int min2;
        int i15;
        float f12;
        if (this.f29764f > 0.0f) {
            int size = this.f29759a.size();
            if (i12 < 0) {
                i14 = 0;
            } else {
                i14 = i12;
            }
            if (i13 >= 0) {
                size = Math.min(i13, size);
            }
            if (i14 >= size) {
                return f11;
            }
            int v10 = v();
            if (i10 < 0) {
                min = 0;
            } else {
                min = Math.min(i10, v10);
            }
            if (i11 < 0) {
                min2 = v10;
            } else {
                min2 = Math.min(i11, v10);
            }
            float f13 = f11;
            for (int i16 = i14; i16 < size; i16++) {
                l2 l2Var = this.f29759a.get(i16);
                if (l2Var != null) {
                    l2Var.n(min, min2, f10, f13, w0VarArr);
                    f13 -= l2Var.d();
                }
            }
            if (this.f29767i != null && min == 0 && min2 == v10) {
                float[] fArr = new float[(size - i14) + 1];
                fArr[0] = f11;
                for (int i17 = i14; i17 < size; i17++) {
                    l2 l2Var2 = this.f29759a.get(i17);
                    if (l2Var2 != null) {
                        f12 = l2Var2.d();
                    } else {
                        f12 = 0.0f;
                    }
                    int i18 = i17 - i14;
                    fArr[i18 + 1] = fArr[i18] - f12;
                }
                n2 n2Var = this.f29767i;
                float[][] o10 = o(f10, i14, size, this.f29780v);
                if (this.f29780v) {
                    i15 = this.f29768j;
                } else {
                    i15 = 0;
                }
                n2Var.f(this, o10, fArr, i15, i14, w0VarArr);
            }
            return f13;
        }
        throw new RuntimeException(p003if.a.a("the.table.width.must.be.greater.than.zero"));
    }

    float[][] o(float f10, int i10, int i11, boolean z10) {
        int i12;
        if (z10) {
            i10 = Math.max(i10, this.f29768j);
            i11 = Math.max(i11, this.f29768j);
        }
        int i13 = 0;
        if (z10) {
            i12 = this.f29768j;
        } else {
            i12 = 0;
        }
        int i14 = (i12 + i11) - i10;
        float[][] fArr = new float[i14];
        if (this.f29773o) {
            if (z10) {
                int i15 = 0;
                while (i13 < this.f29768j) {
                    l2 l2Var = this.f29759a.get(i13);
                    if (l2Var == null) {
                        i15++;
                    } else {
                        fArr[i15] = l2Var.c(f10);
                        i15++;
                    }
                    i13++;
                }
                i13 = i15;
            }
            while (i10 < i11) {
                l2 l2Var2 = this.f29759a.get(i10);
                if (l2Var2 == null) {
                    i13++;
                } else {
                    fArr[i13] = l2Var2.c(f10);
                    i13++;
                }
                i10++;
            }
        } else {
            int v10 = v();
            float[] fArr2 = new float[v10 + 1];
            fArr2[0] = f10;
            int i16 = 0;
            while (i16 < v10) {
                int i17 = i16 + 1;
                fArr2[i17] = fArr2[i16] + this.f29766h[i16];
                i16 = i17;
            }
            while (i13 < i14) {
                fArr[i13] = fArr2;
                i13++;
            }
        }
        return fArr;
    }

    public float p() {
        int min = Math.min(this.f29759a.size(), this.f29768j);
        float f10 = 0.0f;
        for (int max = Math.max(0, this.f29768j - this.f29784z); max < min; max++) {
            l2 l2Var = this.f29759a.get(max);
            if (l2Var != null) {
                f10 += l2Var.d();
            }
        }
        return f10;
    }

    public int q() {
        return this.f29784z;
    }

    public float r() {
        int min = Math.min(this.f29759a.size(), this.f29768j);
        float f10 = 0.0f;
        for (int i10 = 0; i10 < min; i10++) {
            l2 l2Var = this.f29759a.get(i10);
            if (l2Var != null) {
                f10 += l2Var.d();
            }
        }
        return f10;
    }

    public int s() {
        return this.f29768j;
    }

    public int t() {
        return this.f29770l;
    }

    @Override // com.lowagie.text.j
    public int type() {
        return 23;
    }

    public boolean u() {
        return this.f29782x;
    }

    public int v() {
        return this.f29765g.length;
    }

    public l2 w(int i10) {
        return this.f29759a.get(i10);
    }

    public float x(int i10) {
        return y(i10, false);
    }

    public float y(int i10, boolean z10) {
        l2 l2Var;
        int i11;
        float f10;
        int i12;
        if (this.f29764f <= 0.0f || i10 < 0 || i10 >= this.f29759a.size() || (l2Var = this.f29759a.get(i10)) == null) {
            return 0.0f;
        }
        if (z10) {
            l2Var.k(this.f29766h);
        }
        float d10 = l2Var.d();
        for (int i13 = 0; i13 < this.f29765g.length; i13++) {
            if (O(i10, i13)) {
                int i14 = 1;
                while (true) {
                    i11 = i10 - i14;
                    if (!O(i11, i13)) {
                        break;
                    }
                    i14++;
                }
                j2 j2Var = this.f29759a.get(i11).b()[i13];
                if (j2Var != null && j2Var.m0() == (i12 = i14 + 1)) {
                    f10 = j2Var.k0();
                    float f11 = f10 / i12;
                    while (i11 < i10) {
                        l2 l2Var2 = this.f29759a.get(i11);
                        if (f11 > l2Var2.d()) {
                            l2Var2.j(d10);
                            f10 -= f11;
                        } else {
                            f10 -= l2Var2.d();
                        }
                        i11++;
                    }
                } else {
                    f10 = 0.0f;
                }
                if (f10 > d10) {
                    d10 = f10;
                }
            }
        }
        l2Var.j(d10);
        return d10;
    }

    public ArrayList<l2> z() {
        return this.f29759a;
    }

    public m2(float[] fArr) {
        if (fArr != null) {
            if (fArr.length != 0) {
                float[] fArr2 = new float[fArr.length];
                this.f29765g = fArr2;
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f29766h = new float[fArr.length];
                k();
                this.f29761c = new j2[this.f29766h.length];
                this.f29782x = false;
                return;
            }
            throw new IllegalArgumentException(p003if.a.a("the.widths.array.in.pdfptable.constructor.can.not.have.zero.length"));
        }
        throw new NullPointerException(p003if.a.a("the.widths.array.in.pdfptable.constructor.can.not.be.null"));
    }

    public m2(int i10) {
        if (i10 > 0) {
            this.f29765g = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f29765g[i11] = 1.0f;
            }
            this.f29766h = new float[this.f29765g.length];
            k();
            this.f29761c = new j2[this.f29766h.length];
            this.f29782x = false;
            return;
        }
        throw new IllegalArgumentException(p003if.a.a("the.number.of.columns.in.pdfptable.constructor.must.be.greater.than.zero"));
    }

    public m2(m2 m2Var) {
        j2 j2Var;
        l(m2Var);
        int i10 = 0;
        while (true) {
            j2[] j2VarArr = this.f29761c;
            if (i10 >= j2VarArr.length || (j2Var = m2Var.f29761c[i10]) == null) {
                break;
            }
            j2VarArr[i10] = new j2(j2Var);
            i10++;
        }
        for (int i11 = 0; i11 < m2Var.f29759a.size(); i11++) {
            l2 l2Var = m2Var.f29759a.get(i11);
            if (l2Var != null) {
                l2Var = new l2(l2Var);
            }
            this.f29759a.add(l2Var);
        }
    }
}
