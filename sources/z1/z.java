package z1;

import android.os.Build;
import android.view.ViewGroup;
/* compiled from: ViewGroupUtils.java */
/* loaded from: classes.dex */
class z {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f55645a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x a(ViewGroup viewGroup) {
        return new w(viewGroup);
    }

    private static void b(ViewGroup viewGroup, boolean z10) {
        if (f55645a) {
            try {
                viewGroup.suppressLayout(z10);
            } catch (NoSuchMethodError unused) {
                f55645a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(ViewGroup viewGroup, boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z10);
        } else {
            b(viewGroup, z10);
        }
    }
}
