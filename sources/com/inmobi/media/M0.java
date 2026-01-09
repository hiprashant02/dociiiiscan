package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
/* loaded from: classes4.dex */
public final class M0 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q0 f21695a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(Q0 q02) {
        super(1);
        this.f21695a = q02;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        EnumC0833c4 it2 = (EnumC0833c4) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        InterfaceC0879f5 interfaceC0879f5 = this.f21695a.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).b(e10, "load with retry failed - max retry reached - No network");
        }
        this.f21695a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, AbstractC1092tc.a(it2));
        return xj.e0.f54843a;
    }
}
