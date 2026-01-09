package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.Arrays;
/* compiled from: SolverVariableValues.java */
/* loaded from: classes.dex */
public class h implements b.a {

    /* renamed from: n  reason: collision with root package name */
    private static float f3776n = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    private final int f3777a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f3778b = 16;

    /* renamed from: c  reason: collision with root package name */
    private int f3779c = 16;

    /* renamed from: d  reason: collision with root package name */
    int[] f3780d = new int[16];

    /* renamed from: e  reason: collision with root package name */
    int[] f3781e = new int[16];

    /* renamed from: f  reason: collision with root package name */
    int[] f3782f = new int[16];

    /* renamed from: g  reason: collision with root package name */
    float[] f3783g = new float[16];

    /* renamed from: h  reason: collision with root package name */
    int[] f3784h = new int[16];

    /* renamed from: i  reason: collision with root package name */
    int[] f3785i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    int f3786j = 0;

    /* renamed from: k  reason: collision with root package name */
    int f3787k = -1;

    /* renamed from: l  reason: collision with root package name */
    private final b f3788l;

    /* renamed from: m  reason: collision with root package name */
    protected final c f3789m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(b bVar, c cVar) {
        this.f3788l = bVar;
        this.f3789m = cVar;
        clear();
    }

    private void l(SolverVariable solverVariable, int i10) {
        int[] iArr;
        int i11 = solverVariable.f3701c % this.f3779c;
        int[] iArr2 = this.f3780d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f3781e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                }
                i12 = i13;
            }
            iArr[i12] = i10;
        }
        this.f3781e[i10] = -1;
    }

    private void m(int i10, SolverVariable solverVariable, float f10) {
        this.f3782f[i10] = solverVariable.f3701c;
        this.f3783g[i10] = f10;
        this.f3784h[i10] = -1;
        this.f3785i[i10] = -1;
        solverVariable.a(this.f3788l);
        solverVariable.f3711m++;
        this.f3786j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f3778b; i10++) {
            if (this.f3782f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f3778b * 2;
        this.f3782f = Arrays.copyOf(this.f3782f, i10);
        this.f3783g = Arrays.copyOf(this.f3783g, i10);
        this.f3784h = Arrays.copyOf(this.f3784h, i10);
        this.f3785i = Arrays.copyOf(this.f3785i, i10);
        this.f3781e = Arrays.copyOf(this.f3781e, i10);
        for (int i11 = this.f3778b; i11 < i10; i11++) {
            this.f3782f[i11] = -1;
            this.f3781e[i11] = -1;
        }
        this.f3778b = i10;
    }

    private void q(int i10, SolverVariable solverVariable, float f10) {
        int n10 = n();
        m(n10, solverVariable, f10);
        if (i10 != -1) {
            this.f3784h[n10] = i10;
            int[] iArr = this.f3785i;
            iArr[n10] = iArr[i10];
            iArr[i10] = n10;
        } else {
            this.f3784h[n10] = -1;
            if (this.f3786j > 0) {
                this.f3785i[n10] = this.f3787k;
                this.f3787k = n10;
            } else {
                this.f3785i[n10] = -1;
            }
        }
        int i11 = this.f3785i[n10];
        if (i11 != -1) {
            this.f3784h[i11] = n10;
        }
        l(solverVariable, n10);
    }

    private void r(SolverVariable solverVariable) {
        int[] iArr;
        int i10;
        int i11 = solverVariable.f3701c;
        int i12 = i11 % this.f3779c;
        int[] iArr2 = this.f3780d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f3782f[i13] == i11) {
            int[] iArr3 = this.f3781e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f3781e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f3782f[i10] == i11) {
                break;
            }
            i13 = i10;
        }
        if (i10 != -1 && this.f3782f[i10] == i11) {
            iArr[i13] = iArr[i10];
            iArr[i10] = -1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean a(SolverVariable solverVariable) {
        if (p(solverVariable) != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable b(int i10) {
        int i11 = this.f3786j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f3787k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f3789m.f3737d[this.f3782f[i12]];
            }
            i12 = this.f3785i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void c(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f3776n;
        if (f10 > (-f11) && f10 < f11) {
            return;
        }
        int p10 = p(solverVariable);
        if (p10 == -1) {
            h(solverVariable, f10);
            return;
        }
        float[] fArr = this.f3783g;
        float f12 = fArr[p10] + f10;
        fArr[p10] = f12;
        float f13 = f3776n;
        if (f12 > (-f13) && f12 < f13) {
            fArr[p10] = 0.0f;
            e(solverVariable, z10);
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void clear() {
        int i10 = this.f3786j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable b10 = b(i11);
            if (b10 != null) {
                b10.d(this.f3788l);
            }
        }
        for (int i12 = 0; i12 < this.f3778b; i12++) {
            this.f3782f[i12] = -1;
            this.f3781e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f3779c; i13++) {
            this.f3780d[i13] = -1;
        }
        this.f3786j = 0;
        this.f3787k = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void d() {
        int i10 = this.f3786j;
        int i11 = this.f3787k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f3783g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f3785i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float e(SolverVariable solverVariable, boolean z10) {
        int p10 = p(solverVariable);
        if (p10 == -1) {
            return 0.0f;
        }
        r(solverVariable);
        float f10 = this.f3783g[p10];
        if (this.f3787k == p10) {
            this.f3787k = this.f3785i[p10];
        }
        this.f3782f[p10] = -1;
        int[] iArr = this.f3784h;
        int i10 = iArr[p10];
        if (i10 != -1) {
            int[] iArr2 = this.f3785i;
            iArr2[i10] = iArr2[p10];
        }
        int i11 = this.f3785i[p10];
        if (i11 != -1) {
            iArr[i11] = iArr[p10];
        }
        this.f3786j--;
        solverVariable.f3711m--;
        if (z10) {
            solverVariable.d(this.f3788l);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int f() {
        return this.f3786j;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float g(b bVar, boolean z10) {
        float j10 = j(bVar.f3728a);
        e(bVar.f3728a, z10);
        h hVar = (h) bVar.f3732e;
        int f10 = hVar.f();
        int i10 = 0;
        int i11 = 0;
        while (i10 < f10) {
            int i12 = hVar.f3782f[i11];
            if (i12 != -1) {
                c(this.f3789m.f3737d[i12], hVar.f3783g[i11] * j10, z10);
                i10++;
            }
            i11++;
        }
        return j10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void h(SolverVariable solverVariable, float f10) {
        float f11 = f3776n;
        if (f10 > (-f11) && f10 < f11) {
            e(solverVariable, true);
            return;
        }
        if (this.f3786j == 0) {
            m(0, solverVariable, f10);
            l(solverVariable, 0);
            this.f3787k = 0;
            return;
        }
        int p10 = p(solverVariable);
        if (p10 != -1) {
            this.f3783g[p10] = f10;
            return;
        }
        if (this.f3786j + 1 >= this.f3778b) {
            o();
        }
        int i10 = this.f3786j;
        int i11 = this.f3787k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f3782f[i11];
            int i15 = solverVariable.f3701c;
            if (i14 == i15) {
                this.f3783g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f3785i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, solverVariable, f10);
    }

    @Override // androidx.constraintlayout.core.b.a
    public float i(int i10) {
        int i11 = this.f3786j;
        int i12 = this.f3787k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f3783g[i12];
            }
            i12 = this.f3785i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float j(SolverVariable solverVariable) {
        int p10 = p(solverVariable);
        if (p10 != -1) {
            return this.f3783g[p10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f3786j;
        int i11 = this.f3787k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f3783g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f3785i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(SolverVariable solverVariable) {
        if (this.f3786j != 0 && solverVariable != null) {
            int i10 = solverVariable.f3701c;
            int i11 = this.f3780d[i10 % this.f3779c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f3782f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f3781e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f3782f[i11] != i10);
            if (i11 != -1 && this.f3782f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String toString() {
        String str;
        String str2;
        String str3 = hashCode() + " { ";
        int i10 = this.f3786j;
        for (int i11 = 0; i11 < i10; i11++) {
            SolverVariable b10 = b(i11);
            if (b10 != null) {
                String str4 = str3 + b10 + " = " + i(i11) + TokenAuthenticationScheme.SCHEME_DELIMITER;
                int p10 = p(b10);
                String str5 = str4 + "[p: ";
                if (this.f3784h[p10] != -1) {
                    str = str5 + this.f3789m.f3737d[this.f3782f[this.f3784h[p10]]];
                } else {
                    str = str5 + "none";
                }
                String str6 = str + ", n: ";
                if (this.f3785i[p10] != -1) {
                    str2 = str6 + this.f3789m.f3737d[this.f3782f[this.f3785i[p10]]];
                } else {
                    str2 = str6 + "none";
                }
                str3 = str2 + b9.i.f23668e;
            }
        }
        return str3 + " }";
    }
}
