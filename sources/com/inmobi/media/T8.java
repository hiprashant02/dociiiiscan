package com.inmobi.media;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class T8 extends R8 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0853d9 f21977e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T8(C0853d9 c0853d9) {
        super(c0853d9);
        this.f21977e = c0853d9;
    }

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return new Button(context.getApplicationContext());
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof Button) {
            C0853d9.a(this.f21977e, (Button) view, asset);
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        if (view instanceof Button) {
            HashMap hashMap = C0853d9.f22403c;
            TextView textView = (TextView) view;
            textView.setTypeface(Typeface.DEFAULT, 0);
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
            textView.setPaintFlags(textView.getPaintFlags() & (-9));
            super.a(view);
        }
    }
}
