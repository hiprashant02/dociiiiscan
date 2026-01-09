package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
/* loaded from: classes4.dex */
public final class R7 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f21929a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ S7 f21930b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R7(S7 s72, String str) {
        super(0);
        this.f21929a = str;
        this.f21930b = s72;
    }

    @Override // jk.a
    public final Object invoke() {
        C0933j b10 = Db.a().b(this.f21929a);
        InterfaceC1112v4 interfaceC1112v4 = null;
        if (b10 == null) {
            return null;
        }
        S7 s72 = this.f21930b;
        try {
            String str = b10.f22592c;
            if (str == null) {
                return null;
            }
            interfaceC1112v4 = S7.a(s72, str);
            xj.e0 e0Var = xj.e0.f54843a;
            return interfaceC1112v4;
        } catch (Exception e10) {
            kotlin.jvm.internal.r.f(s72.f21965x, "access$getTAG$p(...)");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            xj.e0 e0Var2 = xj.e0.f54843a;
            return interfaceC1112v4;
        }
    }
}
