package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.RootConfig;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
/* loaded from: classes4.dex */
public final class L extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final InterfaceC0879f5 f21635d;

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference f21636e;

    /* renamed from: f  reason: collision with root package name */
    public K f21637f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Q0 adUnit, InterfaceC0879f5 interfaceC0879f5) {
        super(adUnit, (byte) 0);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f21635d = interfaceC0879f5;
        this.f21636e = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.Ic
    public final void a(Object obj) {
        C1136x0 c1136x0 = (C1136x0) obj;
        Q0 q02 = (Q0) this.f21636e.get();
        if (q02 == null) {
            return;
        }
        q02.b((byte) 0);
        if (this.f21637f == null) {
            if (c1136x0 == null) {
                q02.a(q02.I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                return;
            } else if (c1136x0.m()) {
                q02.c(c1136x0);
                return;
            } else {
                q02.d(c1136x0);
                return;
            }
        }
        Y I = q02.I();
        K k10 = this.f21637f;
        kotlin.jvm.internal.r.d(k10);
        InMobiAdRequestStatus inMobiAdRequestStatus = k10.f21601a;
        K k11 = this.f21637f;
        kotlin.jvm.internal.r.d(k11);
        q02.a(I, inMobiAdRequestStatus, k11.f21602b);
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        Q0 q02 = (Q0) this.f21636e.get();
        if (q02 == null) {
            return;
        }
        q02.b((byte) 0);
        q02.a(q02.I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2117);
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21635d;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("AdFetcherTask", "executeTask " + this);
        }
        Q0 q02 = (Q0) this.f21636e.get();
        if (q02 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21635d;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("AdFetcherTask", "adUnit is null. fail");
            }
            this.f21637f = new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 2111);
            b(null);
            return;
        }
        LinkedHashMap linkedHashMap = K2.f21604a;
        if (!((RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null)).isMonetizationDisabled()) {
            S0 s10 = q02.s();
            s10.getClass();
            s10.f21948f = SystemClock.elapsedRealtime();
            try {
                InterfaceC0879f5 interfaceC0879f53 = this.f21635d;
                if (interfaceC0879f53 != null) {
                    ((C0894g5) interfaceC0879f53).a("AdFetcherTask", "getting ad from store");
                }
                b(q02.p().a(q02.h0(), q02.F()));
                return;
            } catch (K e10) {
                kotlin.jvm.internal.r.f(Q0.e(), "<get-TAG>(...)");
                this.f21637f = e10;
                b(null);
                return;
            }
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21635d;
        if (interfaceC0879f54 != null) {
            ((C0894g5) interfaceC0879f54).b("AdFetcherTask", "SDK will not perform this load operation as monetization has been disabled. Please contact InMobi for further info.");
        }
        this.f21637f = new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (short) 2012);
        b(null);
    }
}
