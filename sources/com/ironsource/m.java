package com.ironsource;

import android.app.Activity;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public class m implements wv {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Activity> f25232a;

    public m(Activity activity) {
        this.f25232a = new WeakReference<>(activity);
    }

    @Override // com.ironsource.wv
    public void a() {
        Activity activity = this.f25232a.get();
        if (activity != null) {
            activity.requestWindowFeature(1);
        }
    }
}
