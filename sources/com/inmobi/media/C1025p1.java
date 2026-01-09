package com.inmobi.media;
/* renamed from: com.inmobi.media.p1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1025p1 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public static final C1025p1 f22813a = new C1025p1();

    public C1025p1() {
        super(1);
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        C0816b2 event = (C0816b2) obj;
        kotlin.jvm.internal.r.g(event, "event");
        int i10 = event.f22260a;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 10) {
                C1053r1 c1053r1 = C1053r1.f22864a;
                kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            } else if (kotlin.jvm.internal.r.b("available", event.f22261b)) {
                C1053r1 c1053r12 = C1053r1.f22864a;
                if (!C1053r1.f22873j.get()) {
                    c1053r12.c();
                }
            } else {
                C1053r1.d();
            }
        } else {
            C1053r1 c1053r13 = C1053r1.f22864a;
            kotlin.jvm.internal.r.f("r1", "access$getTAG$p(...)");
            C1053r1.f22876m.set(false);
        }
        return xj.e0.f54843a;
    }
}
