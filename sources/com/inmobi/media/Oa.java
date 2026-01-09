package com.inmobi.media;
/* loaded from: classes4.dex */
public final class Oa extends kotlin.jvm.internal.s implements jk.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f21792a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Oa(Ya ya2) {
        super(1);
        this.f21792a = ya2;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Ya ya2 = this.f21792a;
        InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
        if (interfaceC0879f5 != null) {
            String TAG = Ya.P0;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "onRenderProcessGone");
        }
        ya2.getListener().a(ya2, booleanValue);
        return xj.e0.f54843a;
    }
}
