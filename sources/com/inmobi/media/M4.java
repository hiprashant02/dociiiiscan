package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.WeakHashMap;
/* loaded from: classes4.dex */
public final class M4 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakHashMap f21699a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakHashMap f21700b;

    /* renamed from: c  reason: collision with root package name */
    public final yd f21701c;

    /* renamed from: d  reason: collision with root package name */
    public final String f21702d;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f21703e;

    /* renamed from: f  reason: collision with root package name */
    public final L4 f21704f;

    /* renamed from: g  reason: collision with root package name */
    public final long f21705g;

    /* renamed from: h  reason: collision with root package name */
    public final J4 f21706h;

    public M4(AdConfig.ViewabilityConfig viewabilityConfig, yd visibilityTracker, J4 listener) {
        kotlin.jvm.internal.r.g(viewabilityConfig, "viewabilityConfig");
        kotlin.jvm.internal.r.g(visibilityTracker, "visibilityTracker");
        kotlin.jvm.internal.r.g(listener, "listener");
        WeakHashMap weakHashMap = new WeakHashMap();
        WeakHashMap weakHashMap2 = new WeakHashMap();
        Handler handler = new Handler(Looper.getMainLooper());
        this.f21699a = weakHashMap;
        this.f21700b = weakHashMap2;
        this.f21701c = visibilityTracker;
        this.f21702d = M4.class.getSimpleName();
        this.f21705g = viewabilityConfig.getImpressionPollIntervalMillis();
        I4 i42 = new I4(this);
        InterfaceC0879f5 interfaceC0879f5 = visibilityTracker.f23142e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "setVisibilityTrackerListener logger");
        }
        visibilityTracker.f23147j = i42;
        this.f21703e = handler;
        this.f21704f = new L4(this);
        this.f21706h = listener;
    }

    public final void a(View view, Object token, int i10, int i11) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(token, "token");
        K4 k42 = (K4) this.f21699a.get(view);
        if (kotlin.jvm.internal.r.b(k42 != null ? k42.f21611a : null, token)) {
            return;
        }
        a(view);
        this.f21699a.put(view, new K4(token, i10, i11));
        this.f21701c.a(view, token, i10);
    }

    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f21699a.remove(view);
        this.f21700b.remove(view);
        this.f21701c.a(view);
    }
}
