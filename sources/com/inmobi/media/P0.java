package com.inmobi.media;
/* loaded from: classes4.dex */
public final class P0 extends E1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Q0 f21801d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f21802e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ String f21803f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(Q0 q02, String str, String str2) {
        super(q02);
        this.f21801d = q02;
        this.f21802e = str;
        this.f21803f = str2;
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        Q0 q02 = (Q0) this.f21422b.get();
        if (q02 != null) {
            C0903h m10 = q02.m();
            if (m10 != null && kotlin.jvm.internal.r.b(m10.s(), this.f21802e)) {
                Q0.a(q02, m10, this.f21803f);
                InterfaceC0879f5 interfaceC0879f5 = this.f21801d.f21876j;
                if (interfaceC0879f5 != null) {
                    String e10 = Q0.e();
                    StringBuilder a10 = AbstractC0940j6.a(e10, "<get-TAG>(...)", "Updated blob ");
                    a10.append(this.f21803f);
                    ((C0894g5) interfaceC0879f5).c(e10, a10.toString());
                    return;
                }
                return;
            }
            InterfaceC0879f5 interfaceC0879f52 = this.f21801d.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "Impression ID is null for saveBlob");
            }
        }
    }
}
