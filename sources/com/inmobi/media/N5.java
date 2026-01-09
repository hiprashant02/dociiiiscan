package com.inmobi.media;
/* loaded from: classes4.dex */
public final class N5 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q5 f21754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ short f21755b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N5(Q5 q52, short s10) {
        super(0);
        this.f21754a = q52;
        this.f21755b = s10;
    }

    @Override // jk.a
    public final Object invoke() {
        I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        InterfaceC0879f5 interfaceC0879f5 = this.f21754a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q5.e();
            kotlin.jvm.internal.r.f(e10, "access$getTAG$cp(...)");
            ((C0894g5) interfaceC0879f5).b(e10, "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        this.f21754a.a(true, this.f21755b);
        this.f21754a.P = null;
        return xj.e0.f54843a;
    }
}
