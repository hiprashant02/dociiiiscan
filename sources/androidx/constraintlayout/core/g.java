package androidx.constraintlayout.core;

import androidx.constraintlayout.core.b;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.Arrays;
import java.util.Comparator;
/* compiled from: PriorityGoalRow.java */
/* loaded from: classes.dex */
public class g extends androidx.constraintlayout.core.b {

    /* renamed from: g  reason: collision with root package name */
    private int f3766g;

    /* renamed from: h  reason: collision with root package name */
    private SolverVariable[] f3767h;

    /* renamed from: i  reason: collision with root package name */
    private SolverVariable[] f3768i;

    /* renamed from: j  reason: collision with root package name */
    private int f3769j;

    /* renamed from: k  reason: collision with root package name */
    b f3770k;

    /* renamed from: l  reason: collision with root package name */
    c f3771l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PriorityGoalRow.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<SolverVariable> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(SolverVariable solverVariable, SolverVariable solverVariable2) {
            return solverVariable.f3701c - solverVariable2.f3701c;
        }
    }

    /* compiled from: PriorityGoalRow.java */
    /* loaded from: classes.dex */
    class b {

        /* renamed from: a  reason: collision with root package name */
        SolverVariable f3773a;

        /* renamed from: b  reason: collision with root package name */
        g f3774b;

        public b(g gVar) {
            this.f3774b = gVar;
        }

        public boolean a(SolverVariable solverVariable, float f10) {
            boolean z10 = true;
            if (this.f3773a.f3699a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float[] fArr = this.f3773a.f3707i;
                    float f11 = fArr[i10] + (solverVariable.f3707i[i10] * f10);
                    fArr[i10] = f11;
                    if (Math.abs(f11) < 1.0E-4f) {
                        this.f3773a.f3707i[i10] = 0.0f;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    g.this.G(this.f3773a);
                }
                return false;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float f12 = solverVariable.f3707i[i11];
                if (f12 != 0.0f) {
                    float f13 = f12 * f10;
                    if (Math.abs(f13) < 1.0E-4f) {
                        f13 = 0.0f;
                    }
                    this.f3773a.f3707i[i11] = f13;
                } else {
                    this.f3773a.f3707i[i11] = 0.0f;
                }
            }
            return true;
        }

        public void b(SolverVariable solverVariable) {
            this.f3773a = solverVariable;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f3773a.f3707i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(SolverVariable solverVariable) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = solverVariable.f3707i[i10];
                float f11 = this.f3773a.f3707i[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f3773a.f3707i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f3773a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f3773a.f3707i[i10] + TokenAuthenticationScheme.SCHEME_DELIMITER;
                }
            }
            return str + "] " + this.f3773a;
        }
    }

    public g(c cVar) {
        super(cVar);
        this.f3766g = 128;
        this.f3767h = new SolverVariable[128];
        this.f3768i = new SolverVariable[128];
        this.f3769j = 0;
        this.f3770k = new b(this);
        this.f3771l = cVar;
    }

    private final void F(SolverVariable solverVariable) {
        int i10;
        int i11 = this.f3769j + 1;
        SolverVariable[] solverVariableArr = this.f3767h;
        if (i11 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f3767h = solverVariableArr2;
            this.f3768i = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f3767h;
        int i12 = this.f3769j;
        solverVariableArr3[i12] = solverVariable;
        int i13 = i12 + 1;
        this.f3769j = i13;
        if (i13 > 1 && solverVariableArr3[i13 - 1].f3701c > solverVariable.f3701c) {
            int i14 = 0;
            while (true) {
                i10 = this.f3769j;
                if (i14 >= i10) {
                    break;
                }
                this.f3768i[i14] = this.f3767h[i14];
                i14++;
            }
            Arrays.sort(this.f3768i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f3769j; i15++) {
                this.f3767h[i15] = this.f3768i[i15];
            }
        }
        solverVariable.f3699a = true;
        solverVariable.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(SolverVariable solverVariable) {
        int i10 = 0;
        while (i10 < this.f3769j) {
            if (this.f3767h[i10] == solverVariable) {
                while (true) {
                    int i11 = this.f3769j;
                    if (i10 < i11 - 1) {
                        SolverVariable[] solverVariableArr = this.f3767h;
                        int i12 = i10 + 1;
                        solverVariableArr[i10] = solverVariableArr[i12];
                        i10 = i12;
                    } else {
                        this.f3769j = i11 - 1;
                        solverVariable.f3699a = false;
                        return;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b
    public void B(d dVar, androidx.constraintlayout.core.b bVar, boolean z10) {
        SolverVariable solverVariable = bVar.f3728a;
        if (solverVariable == null) {
            return;
        }
        b.a aVar = bVar.f3732e;
        int f10 = aVar.f();
        for (int i10 = 0; i10 < f10; i10++) {
            SolverVariable b10 = aVar.b(i10);
            float i11 = aVar.i(i10);
            this.f3770k.b(b10);
            if (this.f3770k.a(solverVariable, i11)) {
                F(b10);
            }
            this.f3729b += bVar.f3729b * i11;
        }
        G(solverVariable);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public SolverVariable b(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f3769j; i11++) {
            SolverVariable solverVariable = this.f3767h[i11];
            if (!zArr[solverVariable.f3701c]) {
                this.f3770k.b(solverVariable);
                if (i10 == -1) {
                    if (!this.f3770k.c()) {
                    }
                    i10 = i11;
                } else {
                    if (!this.f3770k.d(this.f3767h[i10])) {
                    }
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f3767h[i10];
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void c(SolverVariable solverVariable) {
        this.f3770k.b(solverVariable);
        this.f3770k.e();
        solverVariable.f3707i[solverVariable.f3703e] = 1.0f;
        F(solverVariable);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public void clear() {
        this.f3769j = 0;
        this.f3729b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.d.a
    public boolean isEmpty() {
        if (this.f3769j == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b
    public String toString() {
        String str = " goal -> (" + this.f3729b + ") : ";
        for (int i10 = 0; i10 < this.f3769j; i10++) {
            this.f3770k.b(this.f3767h[i10]);
            str = str + this.f3770k + TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        return str;
    }
}
