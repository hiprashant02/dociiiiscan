package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
/* renamed from: com.inmobi.media.z7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1171z7 {

    /* renamed from: a  reason: collision with root package name */
    public final byte f23162a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f23163b;

    /* renamed from: c  reason: collision with root package name */
    public final String f23164c = C1171z7.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    public final WeakHashMap f23165d = new WeakHashMap();

    /* renamed from: e  reason: collision with root package name */
    public final WeakHashMap f23166e = new WeakHashMap();

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f23167f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    public final C1129w7 f23168g = new C1129w7();

    /* renamed from: h  reason: collision with root package name */
    public final C1157y7 f23169h = new C1157y7(this);

    /* renamed from: i  reason: collision with root package name */
    public final C1143x7 f23170i = new C1143x7();

    public C1171z7(byte b10, InterfaceC0879f5 interfaceC0879f5) {
        this.f23162a = b10;
        this.f23163b = interfaceC0879f5;
    }

    public final void a(Context context, View view, C1087t7 token, AdConfig.ViewabilityConfig viewabilityConfig) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(token, "token");
        kotlin.jvm.internal.r.g(viewabilityConfig, "viewabilityConfig");
        M4 m42 = (M4) this.f23165d.get(context);
        if (m42 == null) {
            if (context instanceof Activity) {
                m42 = new M4(viewabilityConfig, new C1125w3(this.f23170i, (Activity) context, this.f23163b), this.f23168g);
            } else {
                m42 = new M4(viewabilityConfig, new T9(this.f23170i, viewabilityConfig, (byte) 1, this.f23163b), this.f23168g);
            }
            this.f23165d.put(context, m42);
        }
        byte b10 = this.f23162a;
        if (b10 == 0) {
            m42.a(view, token, viewabilityConfig.getVideoImpressionMinPercentageViewed(), viewabilityConfig.getVideoImpressionMinTimeViewed());
        } else if (b10 == 1) {
            m42.a(view, token, viewabilityConfig.getImpressionMinPercentageViewed(), viewabilityConfig.getImpressionMinTimeViewed());
        } else {
            m42.a(view, token, viewabilityConfig.getImpressionMinPercentageViewed(), viewabilityConfig.getImpressionMinTimeViewed());
        }
    }

    public final void a(Context context, C1087t7 token) {
        View view;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(token, "token");
        M4 m42 = (M4) this.f23165d.get(context);
        if (m42 != null) {
            kotlin.jvm.internal.r.g(token, "token");
            Iterator it2 = m42.f21699a.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    view = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                if (kotlin.jvm.internal.r.b(((K4) entry.getValue()).f21611a, token)) {
                    view = (View) entry.getKey();
                    break;
                }
            }
            if (view != null) {
                kotlin.jvm.internal.r.g(view, "view");
                m42.f21699a.remove(view);
                m42.f21700b.remove(view);
                m42.f21701c.a(view);
            }
            if (m42.f21699a.isEmpty()) {
                InterfaceC0879f5 interfaceC0879f5 = this.f23163b;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f23164c;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "Impression tracker is free, removing it");
                }
                M4 m43 = (M4) this.f23165d.remove(context);
                if (m43 != null) {
                    m43.f21699a.clear();
                    m43.f21700b.clear();
                    m43.f21701c.a();
                    m43.f21703e.removeMessages(0);
                    m43.f21701c.b();
                }
                if (context instanceof Activity) {
                    this.f23165d.isEmpty();
                }
            }
        }
    }

    public final void a(Context context, View view, C1087t7 token) {
        View view2;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(token, "token");
        yd ydVar = (yd) this.f23166e.get(context);
        if (ydVar != null) {
            if (token != null) {
                Iterator it2 = ydVar.f23138a.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        view2 = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (kotlin.jvm.internal.r.b(((vd) entry.getValue()).f23061d, token)) {
                        view2 = (View) entry.getKey();
                        break;
                    }
                }
                if (view2 != null) {
                    ydVar.a(view2);
                }
            }
            if (ydVar.f23138a.isEmpty()) {
                InterfaceC0879f5 interfaceC0879f5 = this.f23163b;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f23164c;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "Impression tracker is free, removing it");
                }
                yd ydVar2 = (yd) this.f23166e.remove(context);
                if (ydVar2 != null) {
                    ydVar2.b();
                }
                if (context instanceof Activity) {
                    this.f23166e.isEmpty();
                }
            }
        }
        this.f23167f.remove(view);
    }

    public final void a(Context context, View view, C1087t7 token, rd listener, AdConfig.ViewabilityConfig config) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(token, "token");
        kotlin.jvm.internal.r.g(listener, "listener");
        kotlin.jvm.internal.r.g(config, "config");
        yd ydVar = (yd) this.f23166e.get(context);
        if (ydVar == null) {
            if (context instanceof Activity) {
                ydVar = new C1125w3(this.f23170i, (Activity) context, this.f23163b);
            } else {
                ydVar = new T9(this.f23170i, config, (byte) 1, this.f23163b);
            }
            C1157y7 c1157y7 = this.f23169h;
            InterfaceC0879f5 interfaceC0879f5 = ydVar.f23142e;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("VisibilityTracker", "setVisibilityTrackerListener logger");
            }
            ydVar.f23147j = c1157y7;
            this.f23166e.put(context, ydVar);
        }
        this.f23167f.put(view, listener);
        byte b10 = this.f23162a;
        if (b10 == 0) {
            ydVar.a(view, token, config.getVideoMinPercentagePlay());
        } else if (b10 == 1) {
            ydVar.a(view, token, config.getDisplayMinPercentageAnimate());
        } else {
            ydVar.a(view, token, config.getDisplayMinPercentageAnimate());
        }
    }
}
