package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class U8 extends R8 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0853d9 f21996e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U8(C0853d9 c0853d9) {
        super(c0853d9);
        this.f21996e = c0853d9;
    }

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return new C1140x4(context.getApplicationContext());
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof C1140x4) {
            C1140x4 c1140x4 = (C1140x4) view;
            this.f21996e.getClass();
            HashMap hashMap = C0853d9.f22403c;
            c1140x4.setLayoutParams(new ViewGroup.LayoutParams(N8.a(asset.f21388d.f21440a.x), N8.a(asset.f21388d.f21440a.y)));
            c1140x4.setContentMode(asset.f21388d.f21446g);
            kotlin.jvm.internal.r.e(asset, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeGifAsset");
            c1140x4.setGifImpl((InterfaceC1112v4) ((S7) asset).f21966y.getValue());
            N8.a(c1140x4, asset.f21388d);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        if (view instanceof C1140x4) {
            ((C1140x4) view).setGifImpl(null);
            super.a(view);
        }
    }
}
