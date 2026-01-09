package com.inmobi.media;
/* renamed from: com.inmobi.media.k7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0956k7 implements InterfaceC0831c2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22642a;

    public C0956k7(C1087t7 c1087t7) {
        this.f22642a = c1087t7;
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a(int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void b() {
        O0 o02 = this.f22642a.f22963w;
        if (o02 != null) {
            o02.d();
        }
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a(String url, String api, C1086t6 c1086t6) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(api, "api");
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a(EnumC0910h6 landingPageFunnelState, C1086t6 c1086t6, Integer num) {
        kotlin.jvm.internal.r.g(landingPageFunnelState, "landingPageFunnelState");
        C0970l6.a(landingPageFunnelState, c1086t6, num, 8);
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void a() {
        O0 o02 = this.f22642a.f22963w;
        if (o02 != null) {
            o02.b();
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22642a.f22950j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a();
        }
    }

    @Override // com.inmobi.media.InterfaceC0831c2
    public final void c() {
    }
}
