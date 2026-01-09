package com.ironsource;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public class l implements wv {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Activity> f25085a;

    public l(Activity activity) {
        this.f25085a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.wv
    public void a() {
        WindowInsetsController windowInsetsController;
        int statusBars;
        Activity activity = this.f25085a.get();
        if (activity == null) {
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        Window window = activity.getWindow();
        if (i10 >= 30) {
            windowInsetsController = window.getDecorView().getWindowInsetsController();
            if (windowInsetsController != null) {
                statusBars = WindowInsets.Type.statusBars();
                windowInsetsController.hide(statusBars);
                return;
            }
            return;
        }
        window.setFlags(1024, 1024);
    }
}
