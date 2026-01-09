package z1;

import android.graphics.Matrix;
import android.view.View;
/* compiled from: ViewUtilsApi29.java */
/* loaded from: classes.dex */
class n0 extends m0 {
    @Override // z1.f0, z1.o0
    public float b(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // z1.k0, z1.o0
    public void d(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // z1.f0, z1.o0
    public void e(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // z1.m0, z1.o0
    public void f(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // z1.i0, z1.o0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // z1.i0, z1.o0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
