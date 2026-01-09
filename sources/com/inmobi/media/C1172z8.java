package com.inmobi.media;

import java.util.HashMap;
/* renamed from: com.inmobi.media.z8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1172z8 implements InterfaceC1121w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ A8 f23171a;

    public C1172z8(A8 a82) {
        this.f23171a = a82;
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void a() {
        kotlin.jvm.internal.r.f(this.f23171a.X, "access$getTAG$p(...)");
        O0 o02 = this.f23171a.f22963w;
        if (o02 != null) {
            o02.c();
        }
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void b(Object obj) {
        C8 c82;
        AbstractC0992md viewableAd;
        kotlin.jvm.internal.r.f(this.f23171a.X, "access$getTAG$p(...)");
        if (obj instanceof C8) {
            c82 = (C8) obj;
        } else {
            c82 = null;
        }
        if (c82 != null) {
            HashMap hashMap = c82.f21404t;
            Boolean bool = Boolean.FALSE;
            hashMap.put("didRequestFullScreen", bool);
            hashMap.put("isFullScreen", bool);
            c82.f21407w = null;
            HashMap hashMap2 = c82.f21404t;
            hashMap2.put("didRequestFullScreen", bool);
            hashMap2.put("isFullScreen", bool);
            c82.f21407w = null;
        }
        A8 a82 = this.f23171a;
        if (a82.f22941a == 0) {
            AbstractC0992md viewableAd2 = a82.getViewableAd();
            if (viewableAd2 != null) {
                viewableAd2.a((byte) 2);
            }
            C1087t7 c1087t7 = this.f23171a.f22962v;
            if (c1087t7 != null && (viewableAd = c1087t7.getViewableAd()) != null) {
                viewableAd.a((byte) 16);
            }
            if (c82 != null) {
                c82.a("exitFullscreen", this.f23171a.j(c82), (C0971l7) null, this.f23171a.W);
            }
        } else {
            AbstractC0992md viewableAd3 = a82.getViewableAd();
            if (viewableAd3 != null) {
                viewableAd3.a((byte) 3);
            }
        }
        O0 o02 = this.f23171a.f22963w;
        if (o02 != null) {
            o02.b();
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f23171a.W;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a();
        }
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void a(Object obj) {
        if (this.f23171a.f() == null) {
            return;
        }
        C8 c82 = obj instanceof C8 ? (C8) obj : null;
        kotlin.jvm.internal.r.f(this.f23171a.X, "access$getTAG$p(...)");
        if (c82 != null) {
            HashMap hashMap = c82.f21404t;
            Boolean bool = Boolean.TRUE;
            hashMap.put("didRequestFullScreen", bool);
            hashMap.put("isFullScreen", bool);
            hashMap.put("shouldAutoPlay", bool);
            D7 d72 = c82.f21407w;
            if (d72 != null) {
                HashMap hashMap2 = d72.f21404t;
                hashMap2.put("didRequestFullScreen", bool);
                hashMap2.put("isFullScreen", bool);
                hashMap2.put("shouldAutoPlay", bool);
            }
        }
        A8 a82 = this.f23171a;
        if (a82.f22941a == 0) {
            AbstractC0992md viewableAd = a82.getViewableAd();
            if (viewableAd != null) {
                viewableAd.a((byte) 1);
            }
            if (c82 != null) {
                c82.a(com.vungle.ads.internal.e.TEMPLATE_TYPE_FULLSCREEN, this.f23171a.j(c82), (C0971l7) null, this.f23171a.W);
            }
        }
        O0 o02 = this.f23171a.f22963w;
        if (o02 != null) {
            o02.d();
        }
    }
}
