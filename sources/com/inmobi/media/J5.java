package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class J5 extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f21593d;

    /* renamed from: e  reason: collision with root package name */
    public final WeakReference f21594e;

    /* renamed from: f  reason: collision with root package name */
    public short f21595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J5(Q5 adUnit, E0 eventListener) {
        super(adUnit, (byte) 5);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        kotlin.jvm.internal.r.g(eventListener, "eventListener");
        this.f21593d = new WeakReference(adUnit);
        this.f21594e = new WeakReference(eventListener);
    }

    @Override // com.inmobi.media.Ic
    public final void a(Object obj) {
        E0 e02;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Q5 q52 = (Q5) this.f21593d.get();
        if (q52 == null || (e02 = (E0) this.f21594e.get()) == null) {
            return;
        }
        if (booleanValue) {
            InterfaceC1135x k10 = q52.k();
            Ya x10 = q52.x();
            if (x10 != null) {
                if (k10 instanceof C1087t7) {
                    C1087t7 c1087t7 = (C1087t7) k10;
                    c1087t7.H = x10;
                    c1087t7.K = q52.T();
                } else {
                    q52.b(e02, (short) 84);
                }
            }
            q52.h(e02);
            return;
        }
        short s10 = this.f21595f;
        if (s10 != 0) {
            q52.a(this.f21594e, s10, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        } else {
            q52.b(e02, (short) 85);
        }
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        Q5 q52 = (Q5) this.f21593d.get();
        if (q52 != null && ((E0) this.f21594e.get()) != null) {
            q52.a(this.f21594e, (short) 40, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        Q5 q52 = (Q5) this.f21593d.get();
        E0 e02 = (E0) this.f21594e.get();
        if (q52 != null && e02 != null) {
            if (q52.E0()) {
                short c10 = q52.c(e02);
                this.f21595f = c10;
                b(Boolean.valueOf(c10 == 0));
                return;
            }
            b(Boolean.FALSE);
            return;
        }
        b(Boolean.FALSE);
    }
}
