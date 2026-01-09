package com.inmobi.media;

import java.util.concurrent.ScheduledFuture;
/* renamed from: com.inmobi.media.q  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1038q extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f22833a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1038q(long j10) {
        super(1);
        this.f22833a = j10;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        C0816b2 it2 = (C0816b2) obj;
        kotlin.jvm.internal.r.g(it2, "it");
        int i10 = it2.f22260a;
        if (i10 != 101) {
            if (i10 == 102) {
                ScheduledFuture scheduledFuture = C1065s.f22908f;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                C1065s.f22908f = null;
            }
        } else if (C1065s.f22908f == null && C1065s.f22906d.get()) {
            C1065s.a(this.f22833a);
        }
        return xj.e0.f54843a;
    }
}
