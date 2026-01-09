package com.inmobi.media;

import android.view.View;
/* loaded from: classes4.dex */
public final class A4 implements J4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C4 f21303a;

    public A4(C4 c42) {
        this.f21303a = c42;
    }

    @Override // com.inmobi.media.J4
    public final void a(View view, Object obj) {
        if (view instanceof Ya) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21303a.f21352f;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("HtmlAdTracker", "fireImpression");
            }
            ((Ya) view).j();
        }
    }
}
