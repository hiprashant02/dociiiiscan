package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import java.util.Arrays;
/* compiled from: ArrayLinkedVariables.java */
/* loaded from: classes.dex */
public class a implements b.a {

    /* renamed from: l  reason: collision with root package name */
    private static float f3716l = 0.001f;

    /* renamed from: b  reason: collision with root package name */
    private final b f3718b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f3719c;

    /* renamed from: a  reason: collision with root package name */
    int f3717a = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f3720d = 8;

    /* renamed from: e  reason: collision with root package name */
    private SolverVariable f3721e = null;

    /* renamed from: f  reason: collision with root package name */
    private int[] f3722f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    private int[] f3723g = new int[8];

    /* renamed from: h  reason: collision with root package name */
    private float[] f3724h = new float[8];

    /* renamed from: i  reason: collision with root package name */
    private int f3725i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f3726j = -1;

    /* renamed from: k  reason: collision with root package name */
    private boolean f3727k = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar, c cVar) {
        this.f3718b = bVar;
        this.f3719c = cVar;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean a(SolverVariable solverVariable) {
        int i10 = this.f3725i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f3717a; i11++) {
            if (this.f3722f[i10] == solverVariable.f3701c) {
                return true;
            }
            i10 = this.f3723g[i10];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b.a
    public SolverVariable b(int i10) {
        int i11 = this.f3725i;
        for (int i12 = 0; i11 != -1 && i12 < this.f3717a; i12++) {
            if (i12 == i10) {
                return this.f3719c.f3737d[this.f3722f[i11]];
            }
            i11 = this.f3723g[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void c(SolverVariable solverVariable, float f10, boolean z10) {
        float f11 = f3716l;
        if (f10 > (-f11) && f10 < f11) {
            return;
        }
        int i10 = this.f3725i;
        if (i10 == -1) {
            this.f3725i = 0;
            this.f3724h[0] = f10;
            this.f3722f[0] = solverVariable.f3701c;
            this.f3723g[0] = -1;
            solverVariable.f3711m++;
            solverVariable.a(this.f3718b);
            this.f3717a++;
            if (!this.f3727k) {
                int i11 = this.f3726j + 1;
                this.f3726j = i11;
                int[] iArr = this.f3722f;
                if (i11 >= iArr.length) {
                    this.f3727k = true;
                    this.f3726j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f3717a; i13++) {
            int i14 = this.f3722f[i10];
            int i15 = solverVariable.f3701c;
            if (i14 == i15) {
                float[] fArr = this.f3724h;
                float f12 = fArr[i10] + f10;
                float f13 = f3716l;
                if (f12 > (-f13) && f12 < f13) {
                    f12 = 0.0f;
                }
                fArr[i10] = f12;
                if (f12 == 0.0f) {
                    if (i10 == this.f3725i) {
                        this.f3725i = this.f3723g[i10];
                    } else {
                        int[] iArr2 = this.f3723g;
                        iArr2[i12] = iArr2[i10];
                    }
                    if (z10) {
                        solverVariable.d(this.f3718b);
                    }
                    if (this.f3727k) {
                        this.f3726j = i10;
                    }
                    solverVariable.f3711m--;
                    this.f3717a--;
                    return;
                }
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f3723g[i10];
        }
        int i16 = this.f3726j;
        int i17 = i16 + 1;
        if (this.f3727k) {
            int[] iArr3 = this.f3722f;
            if (iArr3[i16] != -1) {
                i16 = iArr3.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr4 = this.f3722f;
        if (i16 >= iArr4.length && this.f3717a < iArr4.length) {
            int i18 = 0;
            while (true) {
                int[] iArr5 = this.f3722f;
                if (i18 >= iArr5.length) {
                    break;
                } else if (iArr5[i18] == -1) {
                    i16 = i18;
                    break;
                } else {
                    i18++;
                }
            }
        }
        int[] iArr6 = this.f3722f;
        if (i16 >= iArr6.length) {
            i16 = iArr6.length;
            int i19 = this.f3720d * 2;
            this.f3720d = i19;
            this.f3727k = false;
            this.f3726j = i16 - 1;
            this.f3724h = Arrays.copyOf(this.f3724h, i19);
            this.f3722f = Arrays.copyOf(this.f3722f, this.f3720d);
            this.f3723g = Arrays.copyOf(this.f3723g, this.f3720d);
        }
        this.f3722f[i16] = solverVariable.f3701c;
        this.f3724h[i16] = f10;
        if (i12 != -1) {
            int[] iArr7 = this.f3723g;
            iArr7[i16] = iArr7[i12];
            iArr7[i12] = i16;
        } else {
            this.f3723g[i16] = this.f3725i;
            this.f3725i = i16;
        }
        solverVariable.f3711m++;
        solverVariable.a(this.f3718b);
        this.f3717a++;
        if (!this.f3727k) {
            this.f3726j++;
        }
        int i20 = this.f3726j;
        int[] iArr8 = this.f3722f;
        if (i20 >= iArr8.length) {
            this.f3727k = true;
            this.f3726j = iArr8.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void clear() {
        int i10 = this.f3725i;
        for (int i11 = 0; i10 != -1 && i11 < this.f3717a; i11++) {
            SolverVariable solverVariable = this.f3719c.f3737d[this.f3722f[i10]];
            if (solverVariable != null) {
                solverVariable.d(this.f3718b);
            }
            i10 = this.f3723g[i10];
        }
        this.f3725i = -1;
        this.f3726j = -1;
        this.f3727k = false;
        this.f3717a = 0;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void d() {
        int i10 = this.f3725i;
        for (int i11 = 0; i10 != -1 && i11 < this.f3717a; i11++) {
            float[] fArr = this.f3724h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f3723g[i10];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float e(SolverVariable solverVariable, boolean z10) {
        if (this.f3721e == solverVariable) {
            this.f3721e = null;
        }
        int i10 = this.f3725i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f3717a) {
            if (this.f3722f[i10] == solverVariable.f3701c) {
                if (i10 == this.f3725i) {
                    this.f3725i = this.f3723g[i10];
                } else {
                    int[] iArr = this.f3723g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    solverVariable.d(this.f3718b);
                }
                solverVariable.f3711m--;
                this.f3717a--;
                this.f3722f[i10] = -1;
                if (this.f3727k) {
                    this.f3726j = i10;
                }
                return this.f3724h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f3723g[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int f() {
        return this.f3717a;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float g(b bVar, boolean z10) {
        float j10 = j(bVar.f3728a);
        e(bVar.f3728a, z10);
        b.a aVar = bVar.f3732e;
        int f10 = aVar.f();
        for (int i10 = 0; i10 < f10; i10++) {
            SolverVariable b10 = aVar.b(i10);
            c(b10, aVar.j(b10) * j10, z10);
        }
        return j10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void h(SolverVariable solverVariable, float f10) {
        if (f10 == 0.0f) {
            e(solverVariable, true);
            return;
        }
        int i10 = this.f3725i;
        if (i10 == -1) {
            this.f3725i = 0;
            this.f3724h[0] = f10;
            this.f3722f[0] = solverVariable.f3701c;
            this.f3723g[0] = -1;
            solverVariable.f3711m++;
            solverVariable.a(this.f3718b);
            this.f3717a++;
            if (!this.f3727k) {
                int i11 = this.f3726j + 1;
                this.f3726j = i11;
                int[] iArr = this.f3722f;
                if (i11 >= iArr.length) {
                    this.f3727k = true;
                    this.f3726j = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f3717a; i13++) {
            int i14 = this.f3722f[i10];
            int i15 = solverVariable.f3701c;
            if (i14 == i15) {
                this.f3724h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f3723g[i10];
        }
        int i16 = this.f3726j;
        int i17 = i16 + 1;
        if (this.f3727k) {
            int[] iArr2 = this.f3722f;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f3722f;
        if (i16 >= iArr3.length && this.f3717a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f3722f;
                if (i18 >= iArr4.length) {
                    break;
                } else if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                } else {
                    i18++;
                }
            }
        }
        int[] iArr5 = this.f3722f;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f3720d * 2;
            this.f3720d = i19;
            this.f3727k = false;
            this.f3726j = i16 - 1;
            this.f3724h = Arrays.copyOf(this.f3724h, i19);
            this.f3722f = Arrays.copyOf(this.f3722f, this.f3720d);
            this.f3723g = Arrays.copyOf(this.f3723g, this.f3720d);
        }
        this.f3722f[i16] = solverVariable.f3701c;
        this.f3724h[i16] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f3723g;
            iArr6[i16] = iArr6[i12];
            iArr6[i12] = i16;
        } else {
            this.f3723g[i16] = this.f3725i;
            this.f3725i = i16;
        }
        solverVariable.f3711m++;
        solverVariable.a(this.f3718b);
        int i20 = this.f3717a + 1;
        this.f3717a = i20;
        if (!this.f3727k) {
            this.f3726j++;
        }
        int[] iArr7 = this.f3722f;
        if (i20 >= iArr7.length) {
            this.f3727k = true;
        }
        if (this.f3726j >= iArr7.length) {
            this.f3727k = true;
            this.f3726j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float i(int i10) {
        int i11 = this.f3725i;
        for (int i12 = 0; i11 != -1 && i12 < this.f3717a; i12++) {
            if (i12 == i10) {
                return this.f3724h[i11];
            }
            i11 = this.f3723g[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float j(SolverVariable solverVariable) {
        int i10 = this.f3725i;
        for (int i11 = 0; i10 != -1 && i11 < this.f3717a; i11++) {
            if (this.f3722f[i10] == solverVariable.f3701c) {
                return this.f3724h[i10];
            }
            i10 = this.f3723g[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f3725i;
        for (int i11 = 0; i10 != -1 && i11 < this.f3717a; i11++) {
            float[] fArr = this.f3724h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f3723g[i10];
        }
    }

    public String toString() {
        int i10 = this.f3725i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f3717a; i11++) {
            str = ((str + " -> ") + this.f3724h[i10] + " : ") + this.f3719c.f3737d[this.f3722f[i10]];
            i10 = this.f3723g[i10];
        }
        return str;
    }
}
