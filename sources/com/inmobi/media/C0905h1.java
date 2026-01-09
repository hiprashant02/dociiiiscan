package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.inmobi.media.C0905h1;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.h1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0905h1 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final HandlerC0875f1 f22507a;

    /* renamed from: b  reason: collision with root package name */
    public WeakReference f22508b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f22509c;

    public C0905h1(Context context) {
        this.f22509c = context;
        Looper mainLooper = Looper.getMainLooper();
        kotlin.jvm.internal.r.f(mainLooper, "getMainLooper(...)");
        this.f22507a = new HandlerC0875f1(mainLooper);
    }

    public static final void a(Context context, C0905h1 this$0) {
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (!C0920i1.a(C0920i1.f22552a, context) && this$0.f22508b == null) {
            this$0.f22507a.sendEmptyMessageDelayed(1001, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Activity activity2;
        kotlin.jvm.internal.r.g(activity, "activity");
        WeakReference weakReference = this.f22508b;
        if (weakReference != null) {
            activity2 = (Activity) weakReference.get();
        } else {
            activity2 = null;
        }
        if (!kotlin.jvm.internal.r.b(activity2, activity)) {
            this.f22508b = new WeakReference(activity);
        }
        this.f22507a.removeMessages(1001);
        this.f22507a.sendEmptyMessage(1002);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Activity activity2;
        kotlin.jvm.internal.r.g(activity, "activity");
        WeakReference weakReference = this.f22508b;
        if (weakReference != null) {
            activity2 = (Activity) weakReference.get();
        } else {
            activity2 = null;
        }
        if (!kotlin.jvm.internal.r.b(activity2, activity)) {
            this.f22508b = new WeakReference(activity);
        }
        this.f22507a.removeMessages(1001);
        this.f22507a.sendEmptyMessage(1002);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Activity activity2;
        kotlin.jvm.internal.r.g(activity, "activity");
        WeakReference weakReference = this.f22508b;
        if (weakReference != null) {
            activity2 = (Activity) weakReference.get();
        } else {
            activity2 = null;
        }
        if (kotlin.jvm.internal.r.b(activity2, activity)) {
            this.f22507a.sendEmptyMessageDelayed(1001, 3000L);
        } else if (this.f22508b == null) {
            final Context context = this.f22509c;
            Kb.a(new Runnable() { // from class: af.u5
                @Override // java.lang.Runnable
                public final void run() {
                    C0905h1.a(context, this);
                }
            });
        }
    }
}
