package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PixelCopy;
import android.view.Window;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.S9;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class S9 extends T1 {

    /* renamed from: b  reason: collision with root package name */
    public final Window f21967b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f21968c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S9(Window window, AdConfig.AdQualityConfig config) {
        super(config);
        kotlin.jvm.internal.r.g(window, "window");
        kotlin.jvm.internal.r.g(config, "config");
        this.f21967b = window;
        this.f21968c = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.InterfaceC1009o0
    /* renamed from: b */
    public final Bitmap a() {
        long currentTimeMillis = System.currentTimeMillis();
        int width = this.f21967b.getDecorView().getWidth();
        int height = this.f21967b.getDecorView().getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.r.f(createBitmap, "createBitmap(...)");
        Rect rect = new Rect(0, 0, width, height);
        final kotlin.jvm.internal.d0 d0Var = new kotlin.jvm.internal.d0();
        int layerType = this.f21967b.getDecorView().getLayerType();
        this.f21967b.getDecorView().setLayerType(0, null);
        PixelCopy.request(this.f21967b, rect, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: af.g3
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                S9.a(kotlin.jvm.internal.d0.this, this, i10);
            }
        }, new Handler(Looper.getMainLooper()));
        while (!this.f21968c.get()) {
            Thread.sleep(500L);
        }
        String message = "success - " + d0Var.f48044a + " - time - " + (System.currentTimeMillis() - currentTimeMillis);
        kotlin.jvm.internal.r.g("PixelCopyScreenShotProcess", "tag");
        kotlin.jvm.internal.r.g(message, "message");
        Log.i("PixelCopyScreenShotProcess", message);
        this.f21967b.getDecorView().setLayerType(layerType, null);
        if (!d0Var.f48044a) {
            return null;
        }
        kotlin.jvm.internal.r.g("PixelCopyScreenShotProcess", "tag");
        kotlin.jvm.internal.r.g("success", "message");
        Log.i("PixelCopyScreenShotProcess", "success");
        return a(createBitmap);
    }

    public static final void a(kotlin.jvm.internal.d0 isSuccess, S9 this$0, int i10) {
        kotlin.jvm.internal.r.g(isSuccess, "$isSuccess");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (i10 == 0) {
            isSuccess.f48044a = true;
        }
        String message = "capture result - success - " + isSuccess.f48044a;
        kotlin.jvm.internal.r.g("PixelCopyScreenShotProcess", "tag");
        kotlin.jvm.internal.r.g(message, "message");
        Log.i("PixelCopyScreenShotProcess", message);
        this$0.f21968c.set(true);
    }
}
