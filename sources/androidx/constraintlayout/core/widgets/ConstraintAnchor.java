package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: b  reason: collision with root package name */
    private int f3794b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f3795c;

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintWidget f3796d;

    /* renamed from: e  reason: collision with root package name */
    public final Type f3797e;

    /* renamed from: f  reason: collision with root package name */
    public ConstraintAnchor f3798f;

    /* renamed from: i  reason: collision with root package name */
    SolverVariable f3801i;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<ConstraintAnchor> f3793a = null;

    /* renamed from: g  reason: collision with root package name */
    public int f3799g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f3800h = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3802a;

        static {
            int[] iArr = new int[Type.values().length];
            f3802a = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3802a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3802a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3802a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3802a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3802a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3802a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3802a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3802a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f3796d = constraintWidget;
        this.f3797e = type;
    }

    public boolean a(ConstraintAnchor constraintAnchor, int i10) {
        return b(constraintAnchor, i10, Integer.MIN_VALUE, false);
    }

    public boolean b(ConstraintAnchor constraintAnchor, int i10, int i11, boolean z10) {
        if (constraintAnchor == null) {
            q();
            return true;
        } else if (!z10 && !p(constraintAnchor)) {
            return false;
        } else {
            this.f3798f = constraintAnchor;
            if (constraintAnchor.f3793a == null) {
                constraintAnchor.f3793a = new HashSet<>();
            }
            HashSet<ConstraintAnchor> hashSet = this.f3798f.f3793a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.f3799g = i10;
            this.f3800h = i11;
            return true;
        }
    }

    public void c(int i10, ArrayList<n> arrayList, n nVar) {
        HashSet<ConstraintAnchor> hashSet = this.f3793a;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                androidx.constraintlayout.core.widgets.analyzer.h.a(it2.next().f3796d, i10, arrayList, nVar);
            }
        }
    }

    public HashSet<ConstraintAnchor> d() {
        return this.f3793a;
    }

    public int e() {
        if (!this.f3795c) {
            return 0;
        }
        return this.f3794b;
    }

    public int f() {
        ConstraintAnchor constraintAnchor;
        if (this.f3796d.V() == 8) {
            return 0;
        }
        if (this.f3800h != Integer.MIN_VALUE && (constraintAnchor = this.f3798f) != null && constraintAnchor.f3796d.V() == 8) {
            return this.f3800h;
        }
        return this.f3799g;
    }

    public final ConstraintAnchor g() {
        switch (a.f3802a[this.f3797e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f3796d.Q;
            case 3:
                return this.f3796d.O;
            case 4:
                return this.f3796d.R;
            case 5:
                return this.f3796d.P;
            default:
                throw new AssertionError(this.f3797e.name());
        }
    }

    public ConstraintWidget h() {
        return this.f3796d;
    }

    public SolverVariable i() {
        return this.f3801i;
    }

    public ConstraintAnchor j() {
        return this.f3798f;
    }

    public Type k() {
        return this.f3797e;
    }

    public boolean l() {
        HashSet<ConstraintAnchor> hashSet = this.f3793a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (it2.next().g().o()) {
                return true;
            }
        }
        return false;
    }

    public boolean m() {
        HashSet<ConstraintAnchor> hashSet = this.f3793a;
        if (hashSet == null || hashSet.size() <= 0) {
            return false;
        }
        return true;
    }

    public boolean n() {
        return this.f3795c;
    }

    public boolean o() {
        if (this.f3798f != null) {
            return true;
        }
        return false;
    }

    public boolean p(ConstraintAnchor constraintAnchor) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (constraintAnchor == null) {
            return false;
        }
        Type k10 = constraintAnchor.k();
        Type type = this.f3797e;
        if (k10 == type) {
            if (type == Type.BASELINE && (!constraintAnchor.h().Z() || !h().Z())) {
                return false;
            }
            return true;
        }
        switch (a.f3802a[type.ordinal()]) {
            case 1:
                if (k10 == Type.BASELINE || k10 == Type.CENTER_X || k10 == Type.CENTER_Y) {
                    return false;
                }
                return true;
            case 2:
            case 3:
                if (k10 != Type.LEFT && k10 != Type.RIGHT) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (constraintAnchor.h() instanceof f) {
                    if (z10 || k10 == Type.CENTER_X) {
                        z12 = true;
                    }
                    return z12;
                }
                return z10;
            case 4:
            case 5:
                if (k10 != Type.TOP && k10 != Type.BOTTOM) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (constraintAnchor.h() instanceof f) {
                    if (z11 || k10 == Type.CENTER_Y) {
                        z12 = true;
                    }
                    return z12;
                }
                return z11;
            case 6:
                if (k10 == Type.LEFT || k10 == Type.RIGHT) {
                    return false;
                }
                return true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f3797e.name());
        }
    }

    public void q() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f3798f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f3793a) != null) {
            hashSet.remove(this);
            if (this.f3798f.f3793a.size() == 0) {
                this.f3798f.f3793a = null;
            }
        }
        this.f3793a = null;
        this.f3798f = null;
        this.f3799g = 0;
        this.f3800h = Integer.MIN_VALUE;
        this.f3795c = false;
        this.f3794b = 0;
    }

    public void r() {
        this.f3795c = false;
        this.f3794b = 0;
    }

    public void s(androidx.constraintlayout.core.c cVar) {
        SolverVariable solverVariable = this.f3801i;
        if (solverVariable == null) {
            this.f3801i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.e();
        }
    }

    public void t(int i10) {
        this.f3794b = i10;
        this.f3795c = true;
    }

    public String toString() {
        return this.f3796d.t() + ":" + this.f3797e.toString();
    }

    public void u(int i10) {
        if (o()) {
            this.f3800h = i10;
        }
    }
}
