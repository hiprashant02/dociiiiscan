package androidx.constraintlayout.core;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.d;
import java.util.ArrayList;
/* compiled from: ArrayRow.java */
/* loaded from: classes.dex */
public class b implements d.a {

    /* renamed from: e  reason: collision with root package name */
    public a f3732e;

    /* renamed from: a  reason: collision with root package name */
    SolverVariable f3728a = null;

    /* renamed from: b  reason: collision with root package name */
    float f3729b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    boolean f3730c = false;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<SolverVariable> f3731d = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    boolean f3733f = false;

    /* compiled from: ArrayRow.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(SolverVariable solverVariable);

        SolverVariable b(int i10);

        void c(SolverVariable solverVariable, float f10, boolean z10);

        void clear();

        void d();

        float e(SolverVariable solverVariable, boolean z10);

        int f();

        float g(b bVar, boolean z10);

        void h(SolverVariable solverVariable, float f10);

        float i(int i10);

        float j(SolverVariable solverVariable);

        void k(float f10);
    }

    public b() {
    }

    private boolean u(SolverVariable solverVariable, d dVar) {
        if (solverVariable.f3711m <= 1) {
            return true;
        }
        return false;
    }

    private SolverVariable w(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int f10 = this.f3732e.f();
        SolverVariable solverVariable2 = null;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < f10; i10++) {
            float i11 = this.f3732e.i(i10);
            if (i11 < 0.0f) {
                SolverVariable b10 = this.f3732e.b(i10);
                if ((zArr == null || !zArr[b10.f3701c]) && b10 != solverVariable && (((type = b10.f3708j) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && i11 < f11)) {
                    f11 = i11;
                    solverVariable2 = b10;
                }
            }
        }
        return solverVariable2;
    }

    public void A(d dVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable != null && solverVariable.f3705g) {
            this.f3729b += solverVariable.f3704f * this.f3732e.j(solverVariable);
            this.f3732e.e(solverVariable, z10);
            if (z10) {
                solverVariable.d(this);
            }
            if (d.f3740t && this.f3732e.f() == 0) {
                this.f3733f = true;
                dVar.f3746a = true;
            }
        }
    }

    public void B(d dVar, b bVar, boolean z10) {
        this.f3729b += bVar.f3729b * this.f3732e.g(bVar, z10);
        if (z10) {
            bVar.f3728a.d(this);
        }
        if (d.f3740t && this.f3728a != null && this.f3732e.f() == 0) {
            this.f3733f = true;
            dVar.f3746a = true;
        }
    }

    public void C(d dVar, SolverVariable solverVariable, boolean z10) {
        if (solverVariable != null && solverVariable.f3712n) {
            float j10 = this.f3732e.j(solverVariable);
            this.f3729b += solverVariable.f3714p * j10;
            this.f3732e.e(solverVariable, z10);
            if (z10) {
                solverVariable.d(this);
            }
            this.f3732e.c(dVar.f3759n.f3737d[solverVariable.f3713o], j10, z10);
            if (d.f3740t && this.f3732e.f() == 0) {
                this.f3733f = true;
                dVar.f3746a = true;
            }
        }
    }

    public void D(d dVar) {
        if (dVar.f3752g.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int f10 = this.f3732e.f();
            for (int i10 = 0; i10 < f10; i10++) {
                SolverVariable b10 = this.f3732e.b(i10);
                if (b10.f3702d != -1 || b10.f3705g || b10.f3712n) {
                    this.f3731d.add(b10);
                }
            }
            int size = this.f3731d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    SolverVariable solverVariable = this.f3731d.get(i11);
                    if (solverVariable.f3705g) {
                        A(dVar, solverVariable, true);
                    } else if (solverVariable.f3712n) {
                        C(dVar, solverVariable, true);
                    } else {
                        B(dVar, dVar.f3752g[solverVariable.f3702d], true);
                    }
                }
                this.f3731d.clear();
            } else {
                z10 = true;
            }
        }
        if (d.f3740t && this.f3728a != null && this.f3732e.f() == 0) {
            this.f3733f = true;
            dVar.f3746a = true;
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public void a(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f3728a = null;
            this.f3732e.clear();
            for (int i10 = 0; i10 < bVar.f3732e.f(); i10++) {
                this.f3732e.c(bVar.f3732e.b(i10), bVar.f3732e.i(i10), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable b(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void c(SolverVariable solverVariable) {
        int i10 = solverVariable.f3703e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f3732e.h(solverVariable, f10);
    }

    @Override // androidx.constraintlayout.core.d.a
    public void clear() {
        this.f3732e.clear();
        this.f3728a = null;
        this.f3729b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f3732e.h(dVar.o(i10, "ep"), 1.0f);
        this.f3732e.h(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b e(SolverVariable solverVariable, int i10) {
        this.f3732e.h(solverVariable, i10);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f(d dVar) {
        boolean z10;
        SolverVariable g10 = g(dVar);
        if (g10 == null) {
            z10 = true;
        } else {
            x(g10);
            z10 = false;
        }
        if (this.f3732e.f() == 0) {
            this.f3733f = true;
        }
        return z10;
    }

    SolverVariable g(d dVar) {
        boolean u10;
        boolean u11;
        int f10 = this.f3732e.f();
        SolverVariable solverVariable = null;
        float f11 = 0.0f;
        float f12 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        SolverVariable solverVariable2 = null;
        for (int i10 = 0; i10 < f10; i10++) {
            float i11 = this.f3732e.i(i10);
            SolverVariable b10 = this.f3732e.b(i10);
            if (b10.f3708j == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null) {
                    u11 = u(b10, dVar);
                } else if (f11 > i11) {
                    u11 = u(b10, dVar);
                } else if (!z10 && u(b10, dVar)) {
                    f11 = i11;
                    solverVariable = b10;
                    z10 = true;
                }
                z10 = u11;
                f11 = i11;
                solverVariable = b10;
            } else if (solverVariable == null && i11 < 0.0f) {
                if (solverVariable2 == null) {
                    u10 = u(b10, dVar);
                } else if (f12 > i11) {
                    u10 = u(b10, dVar);
                } else if (!z11 && u(b10, dVar)) {
                    f12 = i11;
                    solverVariable2 = b10;
                    z11 = true;
                }
                z11 = u10;
                f12 = i11;
                solverVariable2 = b10;
            }
        }
        if (solverVariable != null) {
            return solverVariable;
        }
        return solverVariable2;
    }

    @Override // androidx.constraintlayout.core.d.a
    public SolverVariable getKey() {
        return this.f3728a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b h(SolverVariable solverVariable, SolverVariable solverVariable2, int i10, float f10, SolverVariable solverVariable3, SolverVariable solverVariable4, int i11) {
        if (solverVariable2 == solverVariable3) {
            this.f3732e.h(solverVariable, 1.0f);
            this.f3732e.h(solverVariable4, 1.0f);
            this.f3732e.h(solverVariable2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f3732e.h(solverVariable, 1.0f);
            this.f3732e.h(solverVariable2, -1.0f);
            this.f3732e.h(solverVariable3, -1.0f);
            this.f3732e.h(solverVariable4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f3729b = (-i10) + i11;
            }
        } else if (f10 <= 0.0f) {
            this.f3732e.h(solverVariable, -1.0f);
            this.f3732e.h(solverVariable2, 1.0f);
            this.f3729b = i10;
        } else if (f10 >= 1.0f) {
            this.f3732e.h(solverVariable4, -1.0f);
            this.f3732e.h(solverVariable3, 1.0f);
            this.f3729b = -i11;
        } else {
            float f11 = 1.0f - f10;
            this.f3732e.h(solverVariable, f11 * 1.0f);
            this.f3732e.h(solverVariable2, f11 * (-1.0f));
            this.f3732e.h(solverVariable3, (-1.0f) * f10);
            this.f3732e.h(solverVariable4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f3729b = ((-i10) * f11) + (i11 * f10);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b i(SolverVariable solverVariable, int i10) {
        this.f3728a = solverVariable;
        float f10 = i10;
        solverVariable.f3704f = f10;
        this.f3729b = f10;
        this.f3733f = true;
        return this;
    }

    @Override // androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        if (this.f3728a == null && this.f3729b == 0.0f && this.f3732e.f() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b j(SolverVariable solverVariable, SolverVariable solverVariable2, float f10) {
        this.f3732e.h(solverVariable, -1.0f);
        this.f3732e.h(solverVariable2, f10);
        return this;
    }

    public b k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.f3732e.h(solverVariable, -1.0f);
        this.f3732e.h(solverVariable2, 1.0f);
        this.f3732e.h(solverVariable3, f10);
        this.f3732e.h(solverVariable4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f3729b = 0.0f;
        if (f11 != 0.0f && f10 != f12) {
            if (f10 == 0.0f) {
                this.f3732e.h(solverVariable, 1.0f);
                this.f3732e.h(solverVariable2, -1.0f);
            } else if (f12 == 0.0f) {
                this.f3732e.h(solverVariable3, 1.0f);
                this.f3732e.h(solverVariable4, -1.0f);
            } else {
                float f13 = (f10 / f11) / (f12 / f11);
                this.f3732e.h(solverVariable, 1.0f);
                this.f3732e.h(solverVariable2, -1.0f);
                this.f3732e.h(solverVariable4, f13);
                this.f3732e.h(solverVariable3, -f13);
            }
        } else {
            this.f3732e.h(solverVariable, 1.0f);
            this.f3732e.h(solverVariable2, -1.0f);
            this.f3732e.h(solverVariable4, 1.0f);
            this.f3732e.h(solverVariable3, -1.0f);
        }
        return this;
    }

    public b m(SolverVariable solverVariable, int i10) {
        if (i10 < 0) {
            this.f3729b = i10 * (-1);
            this.f3732e.h(solverVariable, 1.0f);
        } else {
            this.f3729b = i10;
            this.f3732e.h(solverVariable, -1.0f);
        }
        return this;
    }

    public b n(SolverVariable solverVariable, SolverVariable solverVariable2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f3729b = i10;
        }
        if (!z10) {
            this.f3732e.h(solverVariable, -1.0f);
            this.f3732e.h(solverVariable2, 1.0f);
        } else {
            this.f3732e.h(solverVariable, 1.0f);
            this.f3732e.h(solverVariable2, -1.0f);
        }
        return this;
    }

    public b o(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f3729b = i10;
        }
        if (!z10) {
            this.f3732e.h(solverVariable, -1.0f);
            this.f3732e.h(solverVariable2, 1.0f);
            this.f3732e.h(solverVariable3, 1.0f);
        } else {
            this.f3732e.h(solverVariable, 1.0f);
            this.f3732e.h(solverVariable2, -1.0f);
            this.f3732e.h(solverVariable3, -1.0f);
        }
        return this;
    }

    public b p(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f3729b = i10;
        }
        if (!z10) {
            this.f3732e.h(solverVariable, -1.0f);
            this.f3732e.h(solverVariable2, 1.0f);
            this.f3732e.h(solverVariable3, -1.0f);
        } else {
            this.f3732e.h(solverVariable, 1.0f);
            this.f3732e.h(solverVariable2, -1.0f);
            this.f3732e.h(solverVariable3, 1.0f);
        }
        return this;
    }

    public b q(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f10) {
        this.f3732e.h(solverVariable3, 0.5f);
        this.f3732e.h(solverVariable4, 0.5f);
        this.f3732e.h(solverVariable, -0.5f);
        this.f3732e.h(solverVariable2, -0.5f);
        this.f3729b = -f10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        float f10 = this.f3729b;
        if (f10 < 0.0f) {
            this.f3729b = f10 * (-1.0f);
            this.f3732e.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s() {
        SolverVariable solverVariable = this.f3728a;
        if (solverVariable != null && (solverVariable.f3708j == SolverVariable.Type.UNRESTRICTED || this.f3729b >= 0.0f)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(SolverVariable solverVariable) {
        return this.f3732e.a(solverVariable);
    }

    public String toString() {
        return z();
    }

    public SolverVariable v(SolverVariable solverVariable) {
        return w(null, solverVariable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f3728a;
        if (solverVariable2 != null) {
            this.f3732e.h(solverVariable2, -1.0f);
            this.f3728a.f3702d = -1;
            this.f3728a = null;
        }
        float e10 = this.f3732e.e(solverVariable, true) * (-1.0f);
        this.f3728a = solverVariable;
        if (e10 == 1.0f) {
            return;
        }
        this.f3729b /= e10;
        this.f3732e.k(e10);
    }

    public void y() {
        this.f3728a = null;
        this.f3732e.clear();
        this.f3729b = 0.0f;
        this.f3733f = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String z() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.z():java.lang.String");
    }

    public b(c cVar) {
        this.f3732e = new androidx.constraintlayout.core.a(this, cVar);
    }
}
