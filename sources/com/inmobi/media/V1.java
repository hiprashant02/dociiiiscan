package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
/* loaded from: classes4.dex */
public abstract class V1 extends WebView {

    /* renamed from: a  reason: collision with root package name */
    public final xj.j f22005a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V1(Context context) {
        super(context);
        xj.j a10;
        kotlin.jvm.internal.r.g(context, "context");
        a10 = xj.l.a(new U1(this));
        this.f22005a = a10;
    }

    public abstract C1015o6 f();

    public final C1015o6 getLandingPageHandler() {
        return (C1015o6) this.f22005a.getValue();
    }
}
