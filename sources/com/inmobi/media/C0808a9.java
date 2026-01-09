package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
/* renamed from: com.inmobi.media.a9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0808a9 extends R8 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0853d9 f22237e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0808a9(C0853d9 c0853d9) {
        super(c0853d9);
        this.f22237e = c0853d9;
    }

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.r.f(applicationContext, "getApplicationContext(...)");
        return new M8(applicationContext);
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof M8) {
            M8 m82 = (M8) view;
            this.f22237e.getClass();
            HashMap hashMap = C0853d9.f22403c;
            N8.a(m82, asset.f21388d);
            Object obj = asset.f21405u;
            if (obj instanceof Bitmap) {
                m82.setPosterImage((Bitmap) obj);
            }
            m82.getProgressBar().setVisibility(0);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        if (view instanceof M8) {
            M8 m82 = (M8) view;
            m82.getProgressBar().setVisibility(8);
            m82.setPosterImage((Bitmap) null);
            m82.getVideoView().f();
            super.a(view);
        }
    }
}
