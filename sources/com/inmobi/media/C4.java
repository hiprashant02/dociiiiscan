package com.inmobi.media;

import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class C4 {

    /* renamed from: k  reason: collision with root package name */
    public static final C1168z4 f21346k = new C1168z4();

    /* renamed from: a  reason: collision with root package name */
    public final byte f21347a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21348b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21349c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21350d;

    /* renamed from: e  reason: collision with root package name */
    public final int f21351e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC0879f5 f21352f;

    /* renamed from: g  reason: collision with root package name */
    public M4 f21353g;

    /* renamed from: h  reason: collision with root package name */
    public F4 f21354h;

    /* renamed from: i  reason: collision with root package name */
    public final LinkedHashMap f21355i = new LinkedHashMap();

    /* renamed from: j  reason: collision with root package name */
    public final A4 f21356j = new A4(this);

    public C4(byte b10, String str, int i10, int i11, int i12, InterfaceC0879f5 interfaceC0879f5) {
        this.f21347a = b10;
        this.f21348b = str;
        this.f21349c = i10;
        this.f21350d = i11;
        this.f21351e = i12;
        this.f21352f = interfaceC0879f5;
    }

    public final void a(View view) {
        M4 m42;
        kotlin.jvm.internal.r.g(view, "view");
        InterfaceC0879f5 interfaceC0879f5 = this.f21352f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("HtmlAdTracker", "stopTrackingForImpression");
        }
        if (kotlin.jvm.internal.r.b(this.f21348b, "video") || kotlin.jvm.internal.r.b(this.f21348b, "audio") || (m42 = this.f21353g) == null) {
            return;
        }
        kotlin.jvm.internal.r.g(view, "view");
        m42.f21699a.remove(view);
        m42.f21700b.remove(view);
        m42.f21701c.a(view);
        if (m42.f21699a.isEmpty()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21352f;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("HtmlAdTracker", "Impression tracker is free, removing it");
            }
            M4 m43 = this.f21353g;
            if (m43 != null) {
                m43.f21699a.clear();
                m43.f21700b.clear();
                m43.f21701c.a();
                m43.f21703e.removeMessages(0);
                m43.f21701c.b();
            }
            this.f21353g = null;
        }
    }

    public final void b(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        InterfaceC0879f5 interfaceC0879f5 = this.f21352f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("HtmlAdTracker", "stopTrackingForVisibility");
        }
        F4 f42 = this.f21354h;
        if (f42 != null) {
            f42.a(view);
            if (f42.f23138a.isEmpty()) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21352f;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("HtmlAdTracker", "Visibility tracker is free, removing it");
                }
                F4 f43 = this.f21354h;
                if (f43 != null) {
                    f43.b();
                }
                this.f21354h = null;
            }
        }
        this.f21355i.remove(view);
    }

    public final void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21352f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("HtmlAdTracker", "onActivityStopped");
        }
        M4 m42 = this.f21353g;
        if (m42 != null) {
            String TAG = m42.f21702d;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            m42.f21701c.a();
            m42.f21703e.removeCallbacksAndMessages(null);
            m42.f21700b.clear();
        }
        F4 f42 = this.f21354h;
        if (f42 != null) {
            f42.e();
        }
    }

    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21352f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("HtmlAdTracker", "onActivityStarted");
        }
        M4 m42 = this.f21353g;
        if (m42 != null) {
            String TAG = m42.f21702d;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            for (Map.Entry entry : m42.f21699a.entrySet()) {
                K4 k42 = (K4) entry.getValue();
                m42.f21701c.a((View) entry.getKey(), k42.f21611a, k42.f21612b);
            }
            if (!m42.f21703e.hasMessages(0)) {
                m42.f21703e.postDelayed(m42.f21704f, m42.f21705g);
            }
            m42.f21701c.f();
        }
        F4 f42 = this.f21354h;
        if (f42 != null) {
            f42.f();
        }
    }
}
