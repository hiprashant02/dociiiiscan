package com.inmobi.media;
/* renamed from: com.inmobi.media.ra  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1062ra extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1132wa f22895a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1062ra(C1132wa c1132wa) {
        super(1);
        this.f22895a = c1132wa;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        C0899ga data = (C0899ga) obj;
        kotlin.jvm.internal.r.g(data, "data");
        int incrementAndGet = this.f22895a.f23093c.incrementAndGet();
        C1132wa c1132wa = this.f22895a;
        if (incrementAndGet == c1132wa.f23095e) {
            if (data.f22498a == 0 && data.f22499b == 0) {
                c1132wa.a(new C0929ia((short) 2234), (C0899ga) null);
            } else {
                kotlin.text.n.l("No of In-App Purchases: " + data.f22498a + "\n                                    | and No of Subscriptions: " + data.f22499b, null, 1, null);
                this.f22895a.a(C0944ja.f22614a, data);
            }
        }
        return xj.e0.f54843a;
    }
}
