package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.r2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1054r2 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public static final C1054r2 f22879a = new C1054r2();

    public C1054r2() {
        super(1);
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        AtomicBoolean atomicBoolean;
        C0816b2 event = (C0816b2) obj;
        kotlin.jvm.internal.r.g(event, "event");
        int i10 = event.f22260a;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 10) {
                if (i10 != 11) {
                    kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
                } else if (!Boolean.parseBoolean(event.f22261b)) {
                    C1096u2.f22993a.h();
                }
            } else if (kotlin.jvm.internal.r.b("available", event.f22261b)) {
                C1096u2.f22993a.h();
            }
        } else {
            kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
            atomicBoolean = C1096u2.f23000h;
            atomicBoolean.set(false);
        }
        return xj.e0.f54843a;
    }
}
