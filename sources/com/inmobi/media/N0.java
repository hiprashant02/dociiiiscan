package com.inmobi.media;
/* loaded from: classes4.dex */
public final class N0 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q0 f21739a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f21740b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(Q0 q02, byte[] bArr) {
        super(0);
        this.f21739a = q02;
        this.f21740b = bArr;
    }

    @Override // jk.a
    public final Object invoke() {
        this.f21739a.d((byte) 1);
        InterfaceC0879f5 interfaceC0879f5 = this.f21739a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            StringBuilder a10 = AbstractC0940j6.a(e10, "<get-TAG>(...)", "AdUnit ");
            a10.append(this.f21739a);
            a10.append(" state - LOADING");
            ((C0894g5) interfaceC0879f5).d(e10, a10.toString());
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21739a.f21876j;
        if (interfaceC0879f52 != null) {
            String e11 = Q0.e();
            kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f52).c(e11, "starting load with response worker");
        }
        A v10 = this.f21739a.v();
        int hashCode = this.f21739a.hashCode();
        Q0 q02 = this.f21739a;
        C1131w9 H = q02.H();
        kotlin.jvm.internal.r.d(H);
        C1128w6 c1128w6 = new C1128w6(q02, H, this.f21740b, this.f21739a.I().l(), this.f21739a.f21876j);
        v10.getClass();
        A.a(hashCode, c1128w6);
        return xj.e0.f54843a;
    }
}
