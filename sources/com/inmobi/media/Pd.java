package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class Pd implements Kd {

    /* renamed from: g  reason: collision with root package name */
    public static final WeakHashMap f21860g = new WeakHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Md f21861a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f21862b;

    /* renamed from: c  reason: collision with root package name */
    public View f21863c;

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentHashMap f21864d;

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference f21865e;

    /* renamed from: f  reason: collision with root package name */
    public I9 f21866f;

    public Pd(Activity activity, Md windowInsetListener, InterfaceC0879f5 interfaceC0879f5) {
        View view;
        Window window;
        kotlin.jvm.internal.r.g(windowInsetListener, "windowInsetListener");
        this.f21861a = windowInsetListener;
        this.f21862b = interfaceC0879f5;
        this.f21864d = new ConcurrentHashMap();
        WeakReference weakReference = new WeakReference(activity);
        this.f21865e = weakReference;
        if (E3.f21428a.F()) {
            Activity activity2 = (Activity) weakReference.get();
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                view = window.getDecorView();
            } else {
                view = null;
            }
            if (view != null) {
                this.f21863c = view;
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).a("WindowInsetsHandler", "startListeningToInsets");
                }
                WeakHashMap weakHashMap = f21860g;
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new Ld(view);
                    weakHashMap.put(view, obj);
                }
                kotlin.jvm.internal.r.g(this, "listener");
                ((Ld) obj).f21691a.add(this);
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).a("WindowInsetsHandler_INSTANCE", this + " created - " + weakHashMap.size());
                }
            }
        } else if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
        }
    }

    public final void a(Nd insets, int i10) {
        int d10;
        I9 orientation = J9.a(N3.g());
        Od od2 = (Od) this.f21864d.get(Integer.valueOf(i10));
        if (od2 == null) {
            od2 = new Od();
            this.f21864d.put(Integer.valueOf(i10), od2);
        }
        kotlin.jvm.internal.r.g(orientation, "orientation");
        Nd nd2 = (Nd) od2.f21796a.get(orientation);
        if (nd2 != null && kotlin.jvm.internal.r.b(insets, nd2)) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21862b;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("WindowInsetsHandler", "SafeArea - Same value, no need to update");
            }
        } else {
            InterfaceC0879f5 interfaceC0879f52 = this.f21862b;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("WindowInsetsHandler", "safeArea - New value, updating to KV store");
            }
            kotlin.jvm.internal.r.g(orientation, "orientation");
            kotlin.jvm.internal.r.g(insets, "insets");
            od2.f21796a.put(orientation, insets);
            ConcurrentHashMap concurrentHashMap = this.f21864d;
            d10 = yj.l0.d(concurrentHashMap.size());
            LinkedHashMap linkedHashMap = new LinkedHashMap(d10);
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((Od) entry.getValue()).a());
            }
            N3.a(linkedHashMap);
        }
        if (this.f21866f != orientation) {
            this.f21866f = orientation;
            Md md2 = this.f21861a;
            Object obj = this.f21864d.get(Integer.valueOf(i10));
            kotlin.jvm.internal.r.d(obj);
            md2.a(orientation, (Od) obj);
        }
    }

    public final void a() {
        View view = this.f21863c;
        if (view != null) {
            WeakHashMap weakHashMap = f21860g;
            Ld ld2 = (Ld) weakHashMap.get(view);
            if (ld2 != null) {
                kotlin.jvm.internal.r.g(this, "listener");
                ld2.f21691a.remove(this);
                if (ld2.f21691a.isEmpty()) {
                    ld2.a();
                    weakHashMap.remove(view);
                }
            }
            InterfaceC0879f5 interfaceC0879f5 = this.f21862b;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("WindowInsetsHandler_INSTANCE", this + " destroy - " + weakHashMap.size());
            }
        }
    }
}
