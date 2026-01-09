package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.w1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1123w1 extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final JSONObject f23062d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0879f5 f23063e;

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference f23064f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1123w1(Q0 adUnit, JSONObject response, InterfaceC0879f5 interfaceC0879f5) {
        super(adUnit, (byte) 4);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        kotlin.jvm.internal.r.g(response, "response");
        this.f23062d = response;
        this.f23063e = interfaceC0879f5;
        this.f23064f = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.Ic
    public final void a(Object obj) {
        E0 r10;
        InMobiAdRequestStatus inMobiAdRequestStatus = (InMobiAdRequestStatus) obj;
        Q0 q02 = (Q0) this.f23064f.get();
        if (q02 == null || (r10 = q02.r()) == null) {
            return;
        }
        if (inMobiAdRequestStatus == null) {
            q02.d((byte) 2);
            InterfaceC0879f5 interfaceC0879f5 = this.f23063e;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).d("AuctionCloseWorker", "AdUnit " + q02 + " state - AVAILABLE");
            }
            q02.e(r10);
            return;
        }
        q02.b(inMobiAdRequestStatus, true, (short) 2182);
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        Q0 q02 = (Q0) this.f23064f.get();
        if (q02 == null) {
            return;
        }
        q02.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, (short) 2181);
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        C1136x0 y10;
        Q0 q02 = (Q0) this.f23064f.get();
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        if ((q02 != null ? q02.y() : null) == null) {
            b(inMobiAdRequestStatus);
            return;
        }
        try {
            AdConfig j10 = q02.j();
            if (j10 != null && (y10 = q02.y()) != null) {
                y10.a(this.f23062d, j10, this.f23063e);
            }
            b(null);
        } catch (Exception unused) {
            Q0.e();
            b(inMobiAdRequestStatus);
        }
    }
}
