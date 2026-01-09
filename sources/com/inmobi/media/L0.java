package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
/* loaded from: classes4.dex */
public final class L0 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q0 f21638a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(Q0 q02) {
        super(1);
        this.f21638a = q02;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        short s10;
        EnumC0833c4 errorCode = (EnumC0833c4) obj;
        kotlin.jvm.internal.r.g(errorCode, "it");
        Q0 q02 = this.f21638a;
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        kotlin.jvm.internal.r.g(errorCode, "errorCode");
        int ordinal = errorCode.ordinal();
        if (ordinal != 0) {
            if (ordinal != 18) {
                switch (ordinal) {
                    case 12:
                        s10 = 2101;
                        break;
                    case 13:
                        s10 = 2102;
                        break;
                    case 14:
                        s10 = 2103;
                        break;
                    case 15:
                        s10 = 2104;
                        break;
                    case 16:
                        s10 = 2105;
                        break;
                }
            } else {
                s10 = 2228;
            }
            q02.a(inMobiAdRequestStatus, true, s10);
            return xj.e0.f54843a;
        }
        s10 = 2100;
        q02.a(inMobiAdRequestStatus, true, s10);
        return xj.e0.f54843a;
    }
}
