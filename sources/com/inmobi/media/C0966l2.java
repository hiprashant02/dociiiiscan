package com.inmobi.media;

import android.os.Message;
/* renamed from: com.inmobi.media.l2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0966l2 implements InterfaceC1041q2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HandlerC0981m2 f22653a;

    public C0966l2(HandlerC0981m2 handlerC0981m2) {
        this.f22653a = handlerC0981m2;
    }

    @Override // com.inmobi.media.InterfaceC1041q2
    public final void a(C0921i2 click) {
        kotlin.jvm.internal.r.g(click, "click");
        HandlerC0981m2 handlerC0981m2 = this.f22653a;
        handlerC0981m2.getClass();
        Message obtain = Message.obtain();
        obtain.what = 4;
        obtain.obj = click;
        handlerC0981m2.sendMessage(obtain);
    }

    @Override // com.inmobi.media.InterfaceC1041q2
    public final void a(C0921i2 click, EnumC0833c4 errorCode) {
        kotlin.jvm.internal.r.g(click, "click");
        kotlin.jvm.internal.r.g(errorCode, "errorCode");
        InterfaceC0879f5 interfaceC0879f5 = this.f22653a.f22698a;
        if (interfaceC0879f5 != null) {
            String f10 = C1096u2.f();
            StringBuilder a10 = AbstractC0940j6.a(f10, "access$getTAG$p(...)", "Pinging click (");
            a10.append(click.f22556b);
            a10.append(") via WebView failed ...");
            ((C0894g5) interfaceC0879f5).b(f10, a10.toString());
        }
        C1096u2.c(C1096u2.f22993a, click);
        this.f22653a.b(click);
    }
}
