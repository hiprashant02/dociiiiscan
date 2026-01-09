package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements androidx.lifecycle.i {

    /* renamed from: b  reason: collision with root package name */
    private static int f660b;

    /* renamed from: c  reason: collision with root package name */
    private static Field f661c;

    /* renamed from: d  reason: collision with root package name */
    private static Field f662d;

    /* renamed from: e  reason: collision with root package name */
    private static Field f663e;

    /* renamed from: a  reason: collision with root package name */
    private Activity f664a;

    private static void b() {
        try {
            f660b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f662d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f663e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f661c = declaredField3;
            declaredField3.setAccessible(true);
            f660b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(androidx.lifecycle.l lVar, Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        if (f660b == 0) {
            b();
        }
        if (f660b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f664a.getSystemService("input_method");
            try {
                Object obj = f661c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f662d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f663e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused) {
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (ClassCastException unused2) {
                    } catch (IllegalAccessException unused3) {
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
