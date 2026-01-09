package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
/* compiled from: WindowCompat.java */
/* loaded from: classes.dex */
public final class d3 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WindowCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        static void a(Window window, boolean z10) {
            int i10;
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (z10) {
                i10 = systemUiVisibility & (-1793);
            } else {
                i10 = systemUiVisibility | 1792;
            }
            decorView.setSystemUiVisibility(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WindowCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        static void a(Window window, boolean z10) {
            window.setDecorFitsSystemWindows(z10);
        }
    }

    public static w4 a(Window window, View view) {
        return new w4(window, view);
    }

    public static void b(Window window, boolean z10) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(window, z10);
        } else {
            a.a(window, z10);
        }
    }
}
