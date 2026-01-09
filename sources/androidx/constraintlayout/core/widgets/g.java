package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget;
/* compiled from: Optimizer.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    static boolean[] f4021a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(d dVar, androidx.constraintlayout.core.d dVar2, ConstraintWidget constraintWidget) {
        constraintWidget.f3841t = -1;
        constraintWidget.f3843u = -1;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = dVar.Z[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour != dimensionBehaviour2 && constraintWidget.Z[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i10 = constraintWidget.O.f3799g;
            int W = dVar.W() - constraintWidget.Q.f3799g;
            ConstraintAnchor constraintAnchor = constraintWidget.O;
            constraintAnchor.f3801i = dVar2.q(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.Q;
            constraintAnchor2.f3801i = dVar2.q(constraintAnchor2);
            dVar2.f(constraintWidget.O.f3801i, i10);
            dVar2.f(constraintWidget.Q.f3801i, W);
            constraintWidget.f3841t = 2;
            constraintWidget.O0(i10, W);
        }
        if (dVar.Z[1] != dimensionBehaviour2 && constraintWidget.Z[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i11 = constraintWidget.P.f3799g;
            int x10 = dVar.x() - constraintWidget.R.f3799g;
            ConstraintAnchor constraintAnchor3 = constraintWidget.P;
            constraintAnchor3.f3801i = dVar2.q(constraintAnchor3);
            ConstraintAnchor constraintAnchor4 = constraintWidget.R;
            constraintAnchor4.f3801i = dVar2.q(constraintAnchor4);
            dVar2.f(constraintWidget.P.f3801i, i11);
            dVar2.f(constraintWidget.R.f3801i, x10);
            if (constraintWidget.f3826l0 > 0 || constraintWidget.V() == 8) {
                ConstraintAnchor constraintAnchor5 = constraintWidget.S;
                constraintAnchor5.f3801i = dVar2.q(constraintAnchor5);
                dVar2.f(constraintWidget.S.f3801i, constraintWidget.f3826l0 + i11);
            }
            constraintWidget.f3843u = 2;
            constraintWidget.f1(i11, x10);
        }
    }

    public static final boolean b(int i10, int i11) {
        if ((i10 & i11) == i11) {
            return true;
        }
        return false;
    }
}
