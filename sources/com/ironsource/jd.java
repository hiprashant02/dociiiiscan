package com.ironsource;

import android.app.Activity;
/* loaded from: classes4.dex */
public final class jd implements j0 {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f24937a;

    public jd(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f24937a = activity;
    }

    @Override // com.ironsource.j0
    public void a(hd fullscreenAdInstance) {
        kotlin.jvm.internal.r.g(fullscreenAdInstance, "fullscreenAdInstance");
        fullscreenAdInstance.a(this.f24937a);
    }
}
