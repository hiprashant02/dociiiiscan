package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
/* renamed from: com.inmobi.media.b9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0823b9 extends R8 {
    public C0823b9(C0853d9 c0853d9) {
        super(c0853d9);
    }

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.r.f(applicationContext, "getApplicationContext(...)");
        return new Ib(applicationContext);
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        HashMap hashMap = C0853d9.f22403c;
        N8.a(view, asset.f21388d);
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        ((Ib) view).f21584g = null;
        super.a(view);
    }
}
