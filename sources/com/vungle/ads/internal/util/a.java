package com.vungle.ads.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.vungle.ads.internal.util.o;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import xj.e0;
import xj.p;
/* compiled from: ActivityManager.kt */
/* loaded from: classes5.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "ActivityManager";
    private volatile int foregroundActivityCount;
    private volatile boolean isAppInForeground;
    private volatile c targetActivityInfo;
    public static final C0494a Companion = new C0494a(null);
    private static final a instance = new a();
    private final AtomicBoolean isInitialized = new AtomicBoolean(false);
    private final CopyOnWriteArraySet<b> callbacks = new CopyOnWriteArraySet<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActivityManager.kt */
    /* loaded from: classes5.dex */
    public static final class c {
        private final com.vungle.ads.internal.ui.c adOpenCallback;
        private final WeakReference<Context> context;
        private final Intent deepLinkOverrideIntent;
        private final Intent defaultIntent;

        public c(WeakReference<Context> context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.c cVar) {
            kotlin.jvm.internal.r.g(context, "context");
            this.context = context;
            this.deepLinkOverrideIntent = intent;
            this.defaultIntent = intent2;
            this.adOpenCallback = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ c copy$default(c cVar, WeakReference weakReference, Intent intent, Intent intent2, com.vungle.ads.internal.ui.c cVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                weakReference = cVar.context;
            }
            if ((i10 & 2) != 0) {
                intent = cVar.deepLinkOverrideIntent;
            }
            if ((i10 & 4) != 0) {
                intent2 = cVar.defaultIntent;
            }
            if ((i10 & 8) != 0) {
                cVar2 = cVar.adOpenCallback;
            }
            return cVar.copy(weakReference, intent, intent2, cVar2);
        }

        public final WeakReference<Context> component1() {
            return this.context;
        }

        public final Intent component2() {
            return this.deepLinkOverrideIntent;
        }

        public final Intent component3() {
            return this.defaultIntent;
        }

        public final com.vungle.ads.internal.ui.c component4() {
            return this.adOpenCallback;
        }

        public final c copy(WeakReference<Context> context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.c cVar) {
            kotlin.jvm.internal.r.g(context, "context");
            return new c(context, intent, intent2, cVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (kotlin.jvm.internal.r.b(this.context, cVar.context) && kotlin.jvm.internal.r.b(this.deepLinkOverrideIntent, cVar.deepLinkOverrideIntent) && kotlin.jvm.internal.r.b(this.defaultIntent, cVar.defaultIntent) && kotlin.jvm.internal.r.b(this.adOpenCallback, cVar.adOpenCallback)) {
                return true;
            }
            return false;
        }

        public final com.vungle.ads.internal.ui.c getAdOpenCallback() {
            return this.adOpenCallback;
        }

        public final WeakReference<Context> getContext() {
            return this.context;
        }

        public final Intent getDeepLinkOverrideIntent() {
            return this.deepLinkOverrideIntent;
        }

        public final Intent getDefaultIntent() {
            return this.defaultIntent;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3 = this.context.hashCode() * 31;
            Intent intent = this.deepLinkOverrideIntent;
            int i10 = 0;
            if (intent == null) {
                hashCode = 0;
            } else {
                hashCode = intent.hashCode();
            }
            int i11 = (hashCode3 + hashCode) * 31;
            Intent intent2 = this.defaultIntent;
            if (intent2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = intent2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            com.vungle.ads.internal.ui.c cVar = this.adOpenCallback;
            if (cVar != null) {
                i10 = cVar.hashCode();
            }
            return i12 + i10;
        }

        public String toString() {
            return "TargetActivityInfo(context=" + this.context + ", deepLinkOverrideIntent=" + this.deepLinkOverrideIntent + ", defaultIntent=" + this.defaultIntent + ", adOpenCallback=" + this.adOpenCallback + ')';
        }
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addListener(b bVar) {
        this.callbacks.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deInit(Context context) {
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.r.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        this.isInitialized.set(false);
        this.targetActivityInfo = null;
        this.foregroundActivityCount = 0;
        this.isAppInForeground = false;
        this.callbacks.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init(Context context) {
        Object b10;
        if (this.isInitialized.getAndSet(true)) {
            return;
        }
        try {
            p.a aVar = xj.p.f54856b;
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.r.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            b10 = xj.p.b(e0.f54843a);
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        Throwable e10 = xj.p.e(b10);
        if (e10 != null) {
            o.Companion.e(TAG, "Error initializing ActivityManager", e10);
            this.isInitialized.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAppInForeground() {
        if (this.isInitialized.get() && !this.isAppInForeground) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean startActivitySafely(Context context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.c cVar) {
        try {
        } catch (Exception e10) {
            o.a aVar = o.Companion;
            aVar.e(TAG, "Failed to start activity: " + e10);
            if (intent != null && cVar != null) {
                try {
                    cVar.onDeeplinkClick(false);
                } catch (Exception unused) {
                }
            }
            if (intent != null && intent2 != null) {
                context.startActivity(intent2);
                return true;
            }
        }
        if (intent != null) {
            context.startActivity(intent);
            if (cVar != null) {
                cVar.onDeeplinkClick(true);
            }
        } else {
            if (intent2 != null) {
                context.startActivity(intent2);
            }
            return false;
        }
        return true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.foregroundActivityCount++;
        if (!this.isAppInForeground && this.foregroundActivityCount == 1) {
            this.isAppInForeground = true;
            c cVar = this.targetActivityInfo;
            if (cVar != null) {
                Context it2 = cVar.getContext().get();
                if (it2 != null) {
                    C0494a c0494a = Companion;
                    kotlin.jvm.internal.r.f(it2, "it");
                    c0494a.startWhenForeground(it2, cVar.getDeepLinkOverrideIntent(), cVar.getDefaultIntent(), cVar.getAdOpenCallback());
                }
                this.targetActivityInfo = null;
            }
            for (b bVar : this.callbacks) {
                bVar.onForeground();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.foregroundActivityCount--;
        if (this.isAppInForeground && this.foregroundActivityCount == 0) {
            this.isAppInForeground = false;
            for (b bVar : this.callbacks) {
                bVar.onBackground();
            }
        }
    }

    public final void removeListener(b callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        this.callbacks.remove(callback);
    }

    /* compiled from: ActivityManager.kt */
    /* renamed from: com.vungle.ads.internal.util.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0494a {
        private C0494a() {
        }

        public /* synthetic */ C0494a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final void addLifecycleListener(b listener) {
            kotlin.jvm.internal.r.g(listener, "listener");
            getInstance$vungle_ads_release().addListener(listener);
        }

        public final void deInit$vungle_ads_release(Context context) {
            kotlin.jvm.internal.r.g(context, "context");
            getInstance$vungle_ads_release().deInit(context);
        }

        public final a getInstance$vungle_ads_release() {
            return a.instance;
        }

        public final void init(Context context) {
            kotlin.jvm.internal.r.g(context, "context");
            getInstance$vungle_ads_release().init(context);
        }

        public final boolean isForeground() {
            return getInstance$vungle_ads_release().isAppInForeground();
        }

        public final void removeLifecycleListener(b listener) {
            kotlin.jvm.internal.r.g(listener, "listener");
            getInstance$vungle_ads_release().removeListener(listener);
        }

        public final boolean startWhenForeground(Context context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.c cVar) {
            kotlin.jvm.internal.r.g(context, "context");
            if (isForeground()) {
                return getInstance$vungle_ads_release().startActivitySafely(context, intent, intent2, cVar);
            }
            getInstance$vungle_ads_release().targetActivityInfo = new c(new WeakReference(context), intent, intent2, cVar);
            return false;
        }

        public static /* synthetic */ void getInstance$vungle_ads_release$annotations() {
        }
    }

    /* compiled from: ActivityManager.kt */
    /* loaded from: classes5.dex */
    public static class b {
        public void onBackground() {
        }

        public void onForeground() {
        }
    }
}
