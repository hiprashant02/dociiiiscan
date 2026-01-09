package z1;

import android.view.View;
/* compiled from: ViewUtilsApi22.java */
/* loaded from: classes.dex */
class k0 extends i0 {

    /* renamed from: f  reason: collision with root package name */
    private static boolean f55559f = true;

    @Override // z1.o0
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f55559f) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f55559f = false;
            }
        }
    }
}
