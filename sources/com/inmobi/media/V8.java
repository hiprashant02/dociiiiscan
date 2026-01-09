package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes4.dex */
public final class V8 extends R8 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0853d9 f22023e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V8(C0853d9 c0853d9) {
        super(c0853d9);
        this.f22023e = c0853d9;
    }

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return new ImageView(context.getApplicationContext());
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof ImageView) {
            C0853d9.a(this.f22023e, (ImageView) view, asset);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable(null);
            super.a(view);
        }
    }
}
