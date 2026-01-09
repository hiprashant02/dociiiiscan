package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.media.C0921i2;
import com.inmobi.media.C1011o2;
import java.util.HashMap;
/* renamed from: com.inmobi.media.o2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1011o2 {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC1041q2 f22783a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22784b;

    public C1011o2(InterfaceC1041q2 mEventHandler, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(mEventHandler, "mEventHandler");
        this.f22783a = mEventHandler;
        this.f22784b = interfaceC0879f5;
    }

    public final void a(final C0921i2 click) {
        kotlin.jvm.internal.r.g(click, "click");
        click.f22563i.set(false);
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: af.h6
            @Override // java.lang.Runnable
            public final void run() {
                C1011o2.a(C0921i2.this, this, handler);
            }
        });
    }

    public static final void a(C0921i2 click, C1011o2 this$0, Handler handler) {
        kotlin.jvm.internal.r.g(click, "$click");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(handler, "$handler");
        C0973l9 c0973l9 = new C0973l9(click.f22556b, this$0.f22784b);
        c0973l9.f22684x = false;
        c0973l9.f22680t = false;
        c0973l9.f22681u = false;
        HashMap a10 = C1096u2.a(C1096u2.f22993a, click);
        if (!a10.isEmpty()) {
            c0973l9.f22669i.putAll(a10);
        }
        new Hd(c0973l9, new C0996n2(click, this$0, handler)).a();
    }
}
