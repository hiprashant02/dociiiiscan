package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class Gb extends T1 {

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21523b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gb(View adView, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        kotlin.jvm.internal.r.g(adView, "adView");
        kotlin.jvm.internal.r.g(adQualityConfig, "adQualityConfig");
        this.f21523b = new WeakReference(adView);
    }

    @Override // com.inmobi.media.InterfaceC1009o0
    public final Object a() {
        long currentTimeMillis = System.currentTimeMillis();
        View adView = (View) this.f21523b.get();
        if (adView != null) {
            kotlin.jvm.internal.r.g(adView, "adView");
            Bitmap createBitmap = Bitmap.createBitmap(adView.getMeasuredWidth(), adView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            kotlin.jvm.internal.r.f(createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(createBitmap);
            Drawable background = adView.getBackground();
            if (background != null) {
                background.draw(canvas);
            } else {
                canvas.drawColor(-1);
            }
            adView.draw(canvas);
            if (createBitmap != null) {
                String message = "success - time taken - " + (System.currentTimeMillis() - currentTimeMillis);
                kotlin.jvm.internal.r.g("ScreenShotProcess", "tag");
                kotlin.jvm.internal.r.g(message, "message");
                Log.i("ScreenShotProcess", message);
                return a(createBitmap);
            }
        } else {
            kotlin.jvm.internal.r.g("ScreenShotProcess", "tag");
            kotlin.jvm.internal.r.g("view reference lost. aborting...", "message");
            Log.i("ScreenShotProcess", "view reference lost. aborting...");
            String message2 = "fail - time taken - " + (System.currentTimeMillis() - currentTimeMillis);
            kotlin.jvm.internal.r.g("ScreenShotProcess", "tag");
            kotlin.jvm.internal.r.g(message2, "message");
            Log.i("ScreenShotProcess", message2);
        }
        return null;
    }
}
