package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
/* loaded from: classes4.dex */
public final class U {

    /* renamed from: a  reason: collision with root package name */
    public final C0988m9 f21984a;

    /* renamed from: b  reason: collision with root package name */
    public final InMobiAdRequestStatus f21985b;

    public U(C0988m9 mResponse) {
        String str;
        kotlin.jvm.internal.r.g(mResponse, "mResponse");
        this.f21984a = mResponse;
        C0928i9 c0928i9 = mResponse.f22720c;
        if (c0928i9 != null) {
            switch (T.f21970a[c0928i9.f22567a.ordinal()]) {
                case 1:
                    this.f21985b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    return;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    this.f21985b = inMobiAdRequestStatus;
                    C0928i9 c0928i92 = mResponse.f22720c;
                    if (c0928i92 != null) {
                        str = c0928i92.f22568b;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                        return;
                    }
                    return;
                case 3:
                    this.f21985b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    return;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    this.f21985b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    return;
                case 9:
                    this.f21985b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    return;
                default:
                    this.f21985b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    return;
            }
        }
    }
}
