package z1;

import android.view.View;
/* compiled from: ViewUtilsApi19.java */
/* loaded from: classes.dex */
class f0 extends o0 {

    /* renamed from: c  reason: collision with root package name */
    private static boolean f55547c = true;

    @Override // z1.o0
    public float b(View view) {
        float transitionAlpha;
        if (f55547c) {
            try {
                transitionAlpha = view.getTransitionAlpha();
                return transitionAlpha;
            } catch (NoSuchMethodError unused) {
                f55547c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // z1.o0
    public void e(View view, float f10) {
        if (f55547c) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f55547c = false;
            }
        }
        view.setAlpha(f10);
    }

    @Override // z1.o0
    public void a(View view) {
    }

    @Override // z1.o0
    public void c(View view) {
    }
}
