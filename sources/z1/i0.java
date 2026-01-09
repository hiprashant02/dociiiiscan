package z1;

import android.graphics.Matrix;
import android.view.View;
/* compiled from: ViewUtilsApi21.java */
/* loaded from: classes.dex */
class i0 extends f0 {

    /* renamed from: d  reason: collision with root package name */
    private static boolean f55549d = true;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f55550e = true;

    @Override // z1.o0
    public void g(View view, Matrix matrix) {
        if (f55549d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f55549d = false;
            }
        }
    }

    @Override // z1.o0
    public void h(View view, Matrix matrix) {
        if (f55550e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f55550e = false;
            }
        }
    }
}
