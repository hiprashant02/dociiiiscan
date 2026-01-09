package z1;

import android.os.Build;
import android.view.View;
/* compiled from: ViewUtilsApi23.java */
/* loaded from: classes.dex */
class m0 extends k0 {

    /* renamed from: g  reason: collision with root package name */
    private static boolean f55594g = true;

    @Override // z1.o0
    public void f(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i10);
        } else if (f55594g) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f55594g = false;
            }
        }
    }
}
