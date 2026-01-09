package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Pa implements InterfaceC0831c2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f21847a;

    public Pa(Ya ya2) {
        this.f21847a = ya2;
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a(String url, String api, C1086t6 c1086t6) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(api, "api");
        this.f21847a.getLandingPageHandler().a(url, api, c1086t6);
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21847a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "onCCTScreenDisplayed");
        }
        this.f21847a.getListener().e(this.f21847a);
        Ya.a(this.f21847a, null, null, null);
        Ya ya2 = this.f21847a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BoxEvent.TYPE, "customTabOpen");
        ya2.a(jSONObject);
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void c() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21847a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "onCCTPageLoadedSuccessfully");
        }
        this.f21847a.m();
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a(EnumC0910h6 funnelState, C1086t6 c1086t6, Integer num) {
        kotlin.jvm.internal.r.g(funnelState, "landingPageFunnelState");
        C1015o6 landingPageHandler = this.f21847a.getLandingPageHandler();
        landingPageHandler.getClass();
        kotlin.jvm.internal.r.g(funnelState, "funnelState");
        C0970l6.a(funnelState, c1086t6, num, new C1000n6(landingPageHandler));
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21847a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "onCCTScreenDismissed");
        }
        this.f21847a.w();
        Ya ya2 = this.f21847a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BoxEvent.TYPE, "customTabClose");
        ya2.a(jSONObject);
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a(int i10, int i11, int i12, int i13, int i14) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21847a.f22137i;
        if (interfaceC0879f5 != null) {
            String str = Ya.P0;
            kotlin.jvm.internal.r.f(str, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).a(str, "onCCTLayout");
        }
        Ya ya2 = this.f21847a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(BoxEvent.TYPE, "customTabLayout");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("left", AbstractC1152y2.a(i10));
        jSONObject2.put("top", AbstractC1152y2.a(i11));
        jSONObject2.put("right", AbstractC1152y2.a(i12));
        jSONObject2.put("bottom", AbstractC1152y2.a(i13));
        jSONObject2.put("state", i14);
        xj.e0 e0Var = xj.e0.f54843a;
        jSONObject.put("layout", jSONObject2);
        ya2.a(jSONObject);
    }
}
