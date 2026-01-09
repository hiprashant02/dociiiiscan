package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.u4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1098u4 extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final long f23007d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0879f5 f23008e;

    /* renamed from: f  reason: collision with root package name */
    public final WeakReference f23009f;

    /* renamed from: g  reason: collision with root package name */
    public K f23010g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098u4(Q0 adUnit, long j10, InterfaceC0879f5 interfaceC0879f5) {
        super(adUnit, (byte) 2);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f23007d = j10;
        this.f23008e = interfaceC0879f5;
        this.f23009f = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.Ic
    public final void a(Object obj) {
        byte[] bArr = (byte[]) obj;
        Q0 q02 = (Q0) this.f23009f.get();
        if (q02 == null) {
            return;
        }
        if (this.f23010g != null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f23008e;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).d("GetSignalsWorker", "AdUnit " + q02 + " state - FAILED");
            }
            q02.d((byte) 3);
        }
        E0 r10 = q02.r();
        if (r10 == null) {
            return;
        }
        K k10 = this.f23010g;
        if (k10 != null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f23008e;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("GetSignalsWorker", "get signals failed", k10);
            }
            q02.a(k10.f21602b, this.f23007d);
            r10.b(new InMobiAdRequestStatus(k10.f21601a.getStatusCode()));
        } else if (bArr == null) {
            q02.d((byte) 3);
            InterfaceC0879f5 interfaceC0879f53 = this.f23008e;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).d("GetSignalsWorker", "AdUnit " + this + " state - FAILED");
            }
            InterfaceC0879f5 interfaceC0879f54 = this.f23008e;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).b("GetSignalsWorker", "no request created - fail");
            }
            q02.a(13, this.f23007d);
            r10.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        } else {
            q02.b(this.f23007d);
            r10.a(bArr);
            InterfaceC0879f5 interfaceC0879f55 = this.f23008e;
            if (interfaceC0879f55 != null) {
                ((C0894g5) interfaceC0879f55).a("GetSignalsWorker", "callback - onRequestCreated");
            }
        }
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        Q0 q02 = (Q0) this.f23009f.get();
        if (q02 == null) {
            return;
        }
        E0 r10 = q02.r();
        InterfaceC0879f5 interfaceC0879f5 = this.f23008e;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("GetSignalsWorker", "onOOM");
        }
        if (r10 != null) {
            r10.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        Q0 q02 = (Q0) this.f23009f.get();
        if ((q02 != null ? q02.H() : null) == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f23008e;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("GetSignalsWorker", "OAManager is null");
            }
            b(null);
        } else if (q02.r() == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f23008e;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("GetSignalsWorker", "listener is null");
            }
            b(null);
        } else {
            try {
                C1131w9 H = q02.H();
                b(H != null ? new C1145x9(H.f23090a).a() : null);
            } catch (K e10) {
                this.f23010g = e10;
                b(null);
            }
        }
    }
}
