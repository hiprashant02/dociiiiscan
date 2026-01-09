package vh;

import android.view.View;
/* compiled from: ViewHelper.java */
/* loaded from: classes2.dex */
public final class a {

    /* compiled from: ViewHelper.java */
    /* renamed from: vh.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0729a {
        static float a(View view) {
            return view.getX();
        }

        static float b(View view) {
            return view.getY();
        }

        static void c(View view, float f10) {
            view.setX(f10);
        }

        static void d(View view, float f10) {
            view.setY(f10);
        }
    }

    public static float a(View view) {
        if (wh.a.f54332q) {
            return wh.a.G(view).p();
        }
        return C0729a.a(view);
    }

    public static float b(View view) {
        if (wh.a.f54332q) {
            return wh.a.G(view).q();
        }
        return C0729a.b(view);
    }

    public static void c(View view, float f10) {
        if (wh.a.f54332q) {
            wh.a.G(view).D(f10);
        } else {
            C0729a.c(view, f10);
        }
    }

    public static void d(View view, float f10) {
        if (wh.a.f54332q) {
            wh.a.G(view).E(f10);
        } else {
            C0729a.d(view, f10);
        }
    }
}
