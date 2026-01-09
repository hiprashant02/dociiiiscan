package com.inmobi.media;
/* loaded from: classes4.dex */
public final class I1 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ K1 f21561a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1(K1 k12) {
        super(0);
        this.f21561a = k12;
    }

    @Override // jk.a
    public final Object invoke() {
        String str;
        K1 k12 = this.f21561a;
        InterfaceC0879f5 interfaceC0879f5 = k12.f21876j;
        if (interfaceC0879f5 != null) {
            str = k12.M;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).a(str, "loadWithRetry success");
        }
        this.f21561a.I0();
        return xj.e0.f54843a;
    }
}
