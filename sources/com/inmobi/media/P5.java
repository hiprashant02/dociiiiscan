package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
/* loaded from: classes4.dex */
public final class P5 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q5 f21824a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P5(Q5 q52) {
        super(1);
        this.f21824a = q52;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        EnumC0833c4 it2 = (EnumC0833c4) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        this.f21824a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, AbstractC1092tc.a(it2));
        return xj.e0.f54843a;
    }
}
