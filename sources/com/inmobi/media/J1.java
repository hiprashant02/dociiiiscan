package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
/* loaded from: classes4.dex */
public final class J1 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ K1 f21587a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J1(K1 k12) {
        super(1);
        this.f21587a = k12;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        String str;
        EnumC0833c4 it2 = (EnumC0833c4) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        K1 k12 = this.f21587a;
        InterfaceC0879f5 interfaceC0879f5 = k12.f21876j;
        if (interfaceC0879f5 != null) {
            str = k12.M;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) interfaceC0879f5).b(str, "loadWithRetry error - " + it2);
        }
        this.f21587a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, AbstractC1092tc.a(it2));
        return xj.e0.f54843a;
    }
}
