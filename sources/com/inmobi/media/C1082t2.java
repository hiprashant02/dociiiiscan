package com.inmobi.media;
/* renamed from: com.inmobi.media.t2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1082t2 implements InterfaceC1041q2 {
    @Override // com.inmobi.media.InterfaceC1041q2
    public final void a(C0921i2 click) {
        kotlin.jvm.internal.r.g(click, "click");
        kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
        String str = click.f22556b;
        C1096u2.b(C1096u2.f22993a, click);
        C0936j2 b10 = Db.b();
        b10.getClass();
        kotlin.jvm.internal.r.g(click, "click");
        b10.a("id = ?", new String[]{String.valueOf(click.f22555a)});
    }

    @Override // com.inmobi.media.InterfaceC1041q2
    public final void a(C0921i2 click, EnumC0833c4 errorCode) {
        kotlin.jvm.internal.r.g(click, "click");
        kotlin.jvm.internal.r.g(errorCode, "errorCode");
        kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
        String str = click.f22556b;
        if (click.f22560f == 0) {
            C1096u2.f22993a.a(click, errorCode.name());
        }
        C1096u2 c1096u2 = C1096u2.f22993a;
        C1096u2.c(c1096u2, click);
        c1096u2.h();
    }
}
