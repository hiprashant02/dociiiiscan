package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.e8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0867e8 extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f22434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0867e8(C7 adUnit) {
        super(adUnit, (byte) 6);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f22434d = new WeakReference(adUnit);
    }

    @Override // com.inmobi.media.Ic
    public final void a(Object obj) {
        short shortValue = ((Number) obj).shortValue();
        Q0 q02 = (C7) this.f22434d.get();
        if (q02 == null) {
            return;
        }
        if (shortValue == 0) {
            if (2 == q02.Q()) {
                q02.d((byte) 4);
                InterfaceC1135x k10 = q02.k();
                Ya x10 = q02.x();
                E0 r10 = q02.r();
                if (!(k10 instanceof C1087t7)) {
                    if (r10 != null) {
                        kotlin.jvm.internal.r.f("C7", "TAG");
                        r10.a(q02, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                        return;
                    }
                    return;
                }
                C1087t7 c1087t7 = (C1087t7) k10;
                c1087t7.H = x10;
                c1087t7.K = q02.T();
                S0 s10 = q02.s();
                s10.getClass();
                s10.f21951i = SystemClock.elapsedRealtime();
                q02.u0();
                q02.z0();
                if (r10 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    q02.f(r10);
                    return;
                }
                return;
            }
            return;
        }
        q02.a(new WeakReference<>(q02.r()), shortValue, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        E0 r10;
        super.c();
        Q0 q02 = (C7) this.f22434d.get();
        if (q02 != null && (r10 = q02.r()) != null) {
            r10.a(q02, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        C7 c72 = (C7) this.f22434d.get();
        if (c72 == null) {
            b((short) 13);
            return;
        }
        E0 r10 = c72.r();
        if (r10 != null) {
            b(Short.valueOf(c72.c(r10)));
        }
    }
}
