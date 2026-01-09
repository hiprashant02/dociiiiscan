package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
/* compiled from: Guideline.java */
/* loaded from: classes.dex */
public class f extends ConstraintWidget {
    protected float L0 = -1.0f;
    protected int M0 = -1;
    protected int N0 = -1;
    protected boolean O0 = true;
    private ConstraintAnchor P0 = this.P;
    private int Q0 = 0;
    private int R0 = 0;
    private boolean S0;

    /* compiled from: Guideline.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4020a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f4020a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4020a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4020a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4020a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4020a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4020a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4020a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4020a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4020a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public f() {
        this.X.clear();
        this.X.add(this.P0);
        int length = this.W.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.W[i10] = this.P0;
        }
    }

    public void A1(int i10) {
        if (this.Q0 == i10) {
            return;
        }
        this.Q0 = i10;
        this.X.clear();
        if (this.Q0 == 1) {
            this.P0 = this.O;
        } else {
            this.P0 = this.P;
        }
        this.X.add(this.P0);
        int length = this.W.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.W[i11] = this.P0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void g(androidx.constraintlayout.core.d dVar, boolean z10) {
        boolean z11;
        d dVar2 = (d) K();
        if (dVar2 == null) {
            return;
        }
        ConstraintAnchor o10 = dVar2.o(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor o11 = dVar2.o(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f3804a0;
        boolean z12 = true;
        if (constraintWidget != null && constraintWidget.Z[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.Q0 == 0) {
            o10 = dVar2.o(ConstraintAnchor.Type.TOP);
            o11 = dVar2.o(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f3804a0;
            if (constraintWidget2 == null || constraintWidget2.Z[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z12 = false;
            }
            z11 = z12;
        }
        if (this.S0 && this.P0.n()) {
            SolverVariable q10 = dVar.q(this.P0);
            dVar.f(q10, this.P0.e());
            if (this.M0 != -1) {
                if (z11) {
                    dVar.h(dVar.q(o11), q10, 0, 5);
                }
            } else if (this.N0 != -1 && z11) {
                SolverVariable q11 = dVar.q(o11);
                dVar.h(q10, dVar.q(o10), 0, 5);
                dVar.h(q11, q10, 0, 5);
            }
            this.S0 = false;
        } else if (this.M0 != -1) {
            SolverVariable q12 = dVar.q(this.P0);
            dVar.e(q12, dVar.q(o10), this.M0, 8);
            if (z11) {
                dVar.h(dVar.q(o11), q12, 0, 5);
            }
        } else if (this.N0 != -1) {
            SolverVariable q13 = dVar.q(this.P0);
            SolverVariable q14 = dVar.q(o11);
            dVar.e(q13, q14, -this.N0, 8);
            if (z11) {
                dVar.h(q13, dVar.q(o10), 0, 5);
                dVar.h(q14, q13, 0, 5);
            }
        } else if (this.L0 != -1.0f) {
            dVar.d(androidx.constraintlayout.core.d.s(dVar, dVar.q(this.P0), dVar.q(o11), this.L0));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean h() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean n0() {
        return this.S0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public ConstraintAnchor o(ConstraintAnchor.Type type) {
        int i10 = a.f4020a[type.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if ((i10 == 3 || i10 == 4) && this.Q0 == 0) {
                return this.P0;
            }
            return null;
        } else if (this.Q0 == 1) {
            return this.P0;
        } else {
            return null;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public boolean o0() {
        return this.S0;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    public void q1(androidx.constraintlayout.core.d dVar, boolean z10) {
        if (K() == null) {
            return;
        }
        int x10 = dVar.x(this.P0);
        if (this.Q0 == 1) {
            m1(x10);
            n1(0);
            L0(K().x());
            k1(0);
            return;
        }
        m1(0);
        n1(x10);
        k1(K().W());
        L0(0);
    }

    public ConstraintAnchor r1() {
        return this.P0;
    }

    public int s1() {
        return this.Q0;
    }

    public int t1() {
        return this.M0;
    }

    public int u1() {
        return this.N0;
    }

    public float v1() {
        return this.L0;
    }

    public void w1(int i10) {
        this.P0.t(i10);
        this.S0 = true;
    }

    public void x1(int i10) {
        if (i10 > -1) {
            this.L0 = -1.0f;
            this.M0 = i10;
            this.N0 = -1;
        }
    }

    public void y1(int i10) {
        if (i10 > -1) {
            this.L0 = -1.0f;
            this.M0 = -1;
            this.N0 = i10;
        }
    }

    public void z1(float f10) {
        if (f10 > -1.0f) {
            this.L0 = f10;
            this.M0 = -1;
            this.N0 = -1;
        }
    }
}
