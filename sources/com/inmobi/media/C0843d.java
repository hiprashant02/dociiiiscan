package com.inmobi.media;
/* renamed from: com.inmobi.media.d  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0843d extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.s f22357a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InterfaceC1009o0 f22358b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ X9 f22359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0843d(jk.a aVar, InterfaceC1009o0 interfaceC1009o0, X9 x92) {
        super(0);
        this.f22357a = (kotlin.jvm.internal.s) aVar;
        this.f22358b = interfaceC1009o0;
        this.f22359c = x92;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.s, jk.a] */
    @Override // jk.a
    public final Object invoke() {
        try {
            if (((Boolean) this.f22357a.invoke()).booleanValue()) {
                this.f22359c.a(this.f22358b.a());
            } else {
                this.f22359c.onError(new Exception("Capture Aborted: Should Capture not satisfied"));
            }
        } catch (Exception e10) {
            this.f22359c.onError(e10);
        }
        return xj.e0.f54843a;
    }
}
