package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ScheduledFuture;
/* renamed from: com.inmobi.media.p  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1023p extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f22812a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1023p(Context context) {
        super(0);
        this.f22812a = context;
    }

    @Override // jk.a
    public final Object invoke() {
        C0993n c0993n = C1065s.f22905c;
        if (c0993n != null) {
            AbstractC1166z2.a(new C1008o(this.f22812a, c0993n));
            C1065s.f22905c = null;
        }
        ScheduledFuture scheduledFuture = C1065s.f22908f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        C1038q c1038q = C1065s.f22910h;
        if (c1038q != null) {
            Kb.f().a(c1038q);
        }
        C1065s.f22910h = null;
        C1065s.f22908f = null;
        return xj.e0.f54843a;
    }
}
