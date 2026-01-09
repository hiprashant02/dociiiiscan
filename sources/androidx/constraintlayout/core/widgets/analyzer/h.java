package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
/* compiled from: Grouping.java */
/* loaded from: classes.dex */
public class h {
    public static n a(ConstraintWidget constraintWidget, int i10, ArrayList<n> arrayList, n nVar) {
        int i11;
        int s12;
        if (i10 == 0) {
            i11 = constraintWidget.I0;
        } else {
            i11 = constraintWidget.J0;
        }
        int i12 = 0;
        if (i11 != -1 && (nVar == null || i11 != nVar.f3926b)) {
            int i13 = 0;
            while (true) {
                if (i13 >= arrayList.size()) {
                    break;
                }
                n nVar2 = arrayList.get(i13);
                if (nVar2.c() == i11) {
                    if (nVar != null) {
                        nVar.g(i10, nVar2);
                        arrayList.remove(nVar);
                    }
                    nVar = nVar2;
                } else {
                    i13++;
                }
            }
        } else if (i11 != -1) {
            return nVar;
        }
        if (nVar == null) {
            if ((constraintWidget instanceof t0.b) && (s12 = ((t0.b) constraintWidget).s1(i10)) != -1) {
                int i14 = 0;
                while (true) {
                    if (i14 >= arrayList.size()) {
                        break;
                    }
                    n nVar3 = arrayList.get(i14);
                    if (nVar3.c() == s12) {
                        nVar = nVar3;
                        break;
                    }
                    i14++;
                }
            }
            if (nVar == null) {
                nVar = new n(i10);
            }
            arrayList.add(nVar);
        }
        if (nVar.a(constraintWidget)) {
            if (constraintWidget instanceof androidx.constraintlayout.core.widgets.f) {
                androidx.constraintlayout.core.widgets.f fVar = (androidx.constraintlayout.core.widgets.f) constraintWidget;
                ConstraintAnchor r12 = fVar.r1();
                if (fVar.s1() == 0) {
                    i12 = 1;
                }
                r12.c(i12, arrayList, nVar);
            }
            if (i10 == 0) {
                constraintWidget.I0 = nVar.c();
                constraintWidget.O.c(i10, arrayList, nVar);
                constraintWidget.Q.c(i10, arrayList, nVar);
            } else {
                constraintWidget.J0 = nVar.c();
                constraintWidget.P.c(i10, arrayList, nVar);
                constraintWidget.S.c(i10, arrayList, nVar);
                constraintWidget.R.c(i10, arrayList, nVar);
            }
            constraintWidget.V.c(i10, arrayList, nVar);
        }
        return nVar;
    }

    private static n b(ArrayList<n> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            n nVar = arrayList.get(i11);
            if (i10 == nVar.f3926b) {
                return nVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0395 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(androidx.constraintlayout.core.widgets.d r16, androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0041b r17) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.h.c(androidx.constraintlayout.core.widgets.d, androidx.constraintlayout.core.widgets.analyzer.b$b):boolean");
    }

    public static boolean d(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        boolean z10;
        boolean z11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviour3 != dimensionBehaviour7 && dimensionBehaviour3 != (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour == dimensionBehaviour6)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (dimensionBehaviour4 != dimensionBehaviour7 && dimensionBehaviour4 != (dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour4 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT || dimensionBehaviour2 == dimensionBehaviour5)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 && !z11) {
            return false;
        }
        return true;
    }
}
