package com.inmobi.media;

import java.util.concurrent.ScheduledFuture;
/* loaded from: classes4.dex */
public final class G extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ I f21509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(I i10) {
        super(0);
        this.f21509a = i10;
    }

    @Override // jk.a
    public final Object invoke() {
        ScheduledFuture scheduledFuture = this.f21509a.f21557j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        Pd pd2 = this.f21509a.f21558k;
        if (pd2 != null) {
            pd2.a();
        }
        I i10 = this.f21509a;
        i10.f21558k = null;
        i10.f21557j = null;
        i10.a(new C0998n4(0.0f, null, null));
        return xj.e0.f54843a;
    }
}
