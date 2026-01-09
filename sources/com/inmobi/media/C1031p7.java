package com.inmobi.media;
/* renamed from: com.inmobi.media.p7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1031p7 implements InterfaceC1121w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22823a;

    public C1031p7(C1087t7 c1087t7) {
        this.f22823a = c1087t7;
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void a() {
        kotlin.jvm.internal.r.f(this.f22823a.f22953m, "access$getTAG$p(...)");
        O0 o02 = this.f22823a.f22963w;
        if (o02 != null) {
            o02.c();
        }
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void b(Object obj) {
        O0 o02 = this.f22823a.f22963w;
        if (o02 != null) {
            o02.b();
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22823a.f22950j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a();
        }
    }

    @Override // com.inmobi.media.InterfaceC1121w
    public final void a(Object obj) {
        O0 o02;
        if (this.f22823a.f() == null || (o02 = this.f22823a.f22963w) == null) {
            return;
        }
        o02.d();
    }
}
