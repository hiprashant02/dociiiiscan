package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class Q9 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Object obj;
        Picasso picasso;
        WeakReference a10;
        List list;
        List list2;
        Picasso picasso2;
        Picasso picasso3;
        kotlin.jvm.internal.r.g(activity, "activity");
        obj = R9.f21937c;
        synchronized (obj) {
            picasso = R9.f21936b;
            if (picasso != null && (a10 = R9.a(R9.f21935a, activity)) != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                list = R9.f21938d;
                list.remove(a10);
                list2 = R9.f21938d;
                if (list2.isEmpty()) {
                    kotlin.jvm.internal.r.f(R9.d(), "access$getTAG$p(...)");
                    picasso2 = R9.f21936b;
                    Objects.toString(picasso2);
                    picasso3 = R9.f21936b;
                    if (picasso3 != null) {
                        picasso3.shutdown();
                    }
                    R9.f21936b = null;
                }
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }
}
