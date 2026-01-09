package com.inmobi.media;

import com.ironsource.ou;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
/* loaded from: classes4.dex */
public final class Sa implements InterfaceC1121w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f21969a;

    public Sa(Ya ya2) {
        this.f21969a = ya2;
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21969a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "onAdScreenDisplayFailed");
        }
        this.f21969a.getListener().c();
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void b(Object obj) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21969a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, ou.f26560m);
        }
        if (kotlin.jvm.internal.r.b(AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME, this.f21969a.getViewState())) {
            this.f21969a.setAndUpdateViewState("Hidden");
        }
        this.f21969a.w();
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void a(Object obj) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21969a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "onAdScreenDisplayed");
        }
        Ya ya2 = this.f21969a;
        if (ya2.f22123b == 0) {
            ya2.G = false;
        }
        ya2.getListener().e(this.f21969a);
    }
}
