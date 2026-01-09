package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
/* loaded from: classes4.dex */
public final class Gd extends WebView {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21526a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gd(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        this.f21526a = true;
        super.destroy();
    }
}
