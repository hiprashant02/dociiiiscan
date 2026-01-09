package com.inmobi.media;
/* renamed from: com.inmobi.media.t1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1081t1 extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1095u1 f22925a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1081t1(C1095u1 c1095u1) {
        super(1);
        this.f22925a = c1095u1;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        C0988m9 response = (C0988m9) obj;
        kotlin.jvm.internal.r.g(response, "response");
        if (response.b()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22925a.f22992a.f22055a.f22072d;
            if (interfaceC0879f5 != null) {
                String str = Y5.f22106a;
                kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f5).b(str, "asyncPing Failed");
            }
        } else {
            InterfaceC0879f5 interfaceC0879f52 = this.f22925a.f22992a.f22055a.f22072d;
            if (interfaceC0879f52 != null) {
                String str2 = Y5.f22106a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) interfaceC0879f52).a(str2, "asyncPing Successful");
            }
        }
        return xj.e0.f54843a;
    }
}
