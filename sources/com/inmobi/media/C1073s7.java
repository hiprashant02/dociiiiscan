package com.inmobi.media;

import java.util.HashMap;
/* renamed from: com.inmobi.media.s7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1073s7 extends AbstractC0810ab {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22921a;

    public C1073s7(C1087t7 c1087t7) {
        this.f22921a = c1087t7;
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void a(HashMap params) {
        kotlin.jvm.internal.r.g(params, "params");
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            o02.a();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void c() {
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            o02.c();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void d(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            o02.b();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void e(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            o02.d();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab, com.inmobi.media.Vc
    public final void a() {
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            o02.g();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void d() {
        O0 o02;
        C1087t7 c1087t7 = this.f22921a;
        if (c1087t7.f22941a != 0 || (o02 = c1087t7.f22963w) == null) {
            return;
        }
        o02.e();
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void a(C1064rc telemetryOnAdImpression) {
        kotlin.jvm.internal.r.g(telemetryOnAdImpression, "telemetryOnAdImpression");
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            kotlin.jvm.internal.r.g(telemetryOnAdImpression, "telemetryOnAdImpression");
            telemetryOnAdImpression.getClass();
            kotlin.jvm.internal.r.g("nativeBeacon", "<set-?>");
            telemetryOnAdImpression.f22902e = "nativeBeacon";
            if (o02.f21777a.Z()) {
                telemetryOnAdImpression.b();
            } else {
                o02.f21777a.D.a(telemetryOnAdImpression);
            }
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void a(String log) {
        kotlin.jvm.internal.r.g(log, "log");
        O0 o02 = this.f22921a.f22963w;
        if (o02 != null) {
            kotlin.jvm.internal.r.g(log, "log");
            InterfaceC0879f5 interfaceC0879f5 = o02.f21777a.f21876j;
            if (interfaceC0879f5 != null) {
                String e10 = Q0.e();
                kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f5).a(e10, "onImraidLog");
            }
            if (o02.f21777a.Z()) {
                return;
            }
            E0 e02 = (E0) o02.f21778b.get();
            if (e02 != null) {
                e02.a(log);
                return;
            }
            InterfaceC0879f5 interfaceC0879f52 = o02.f21777a.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "listener is null");
            }
        }
    }
}
