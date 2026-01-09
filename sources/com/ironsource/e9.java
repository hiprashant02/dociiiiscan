package com.ironsource;

import android.app.Activity;
import android.content.MutableContextWrapper;
/* loaded from: classes4.dex */
public class e9 {

    /* renamed from: a  reason: collision with root package name */
    MutableContextWrapper f24099a;

    public Activity a() {
        return (Activity) this.f24099a.getBaseContext();
    }

    public synchronized void b() {
        this.f24099a = null;
    }

    public synchronized void a(Activity activity) {
        if (this.f24099a == null) {
            this.f24099a = new MutableContextWrapper(activity);
        }
        this.f24099a.setBaseContext(activity);
    }
}
