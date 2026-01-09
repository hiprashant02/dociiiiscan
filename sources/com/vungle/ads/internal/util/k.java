package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.Executor;
import xj.e0;
/* compiled from: ImageLoader.kt */
/* loaded from: classes5.dex */
public final class k {
    private static final String FILE_SCHEME = "file://";
    private Executor ioExecutor;
    public static final a Companion = new a(null);
    private static final String TAG = k.class.getSimpleName();
    private static final k instance = new k();

    /* compiled from: ImageLoader.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final k getInstance() {
            return k.instance;
        }
    }

    private k() {
    }

    /* renamed from: displayImage$lambda-0 */
    public static final void m100displayImage$lambda0(String str, jk.l onImageLoaded) {
        boolean K;
        kotlin.jvm.internal.r.g(onImageLoaded, "$onImageLoaded");
        K = kotlin.text.u.K(str, "file://", false, 2, null);
        if (!K) {
            return;
        }
        String substring = str.substring(7);
        kotlin.jvm.internal.r.f(substring, "this as java.lang.String).substring(startIndex)");
        Bitmap decodeFile = BitmapFactory.decodeFile(substring);
        if (decodeFile != null) {
            onImageLoaded.invoke(decodeFile);
            return;
        }
        o.a aVar = o.Companion;
        String TAG2 = TAG;
        kotlin.jvm.internal.r.f(TAG2, "TAG");
        aVar.w(TAG2, "decode bitmap failed.");
    }

    /* renamed from: getImageSize$lambda-1 */
    public static final void m101getImageSize$lambda1(String str, jk.p onImageSizeLoaded) {
        boolean K;
        kotlin.jvm.internal.r.g(onImageSizeLoaded, "$onImageSizeLoaded");
        K = kotlin.text.u.K(str, "file://", false, 2, null);
        if (!K) {
            return;
        }
        String substring = str.substring(7);
        kotlin.jvm.internal.r.f(substring, "this as java.lang.String).substring(startIndex)");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(substring, options);
        onImageSizeLoaded.invoke(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public final void displayImage(String str, jk.l<? super Bitmap, e0> onImageLoaded) {
        boolean z10;
        kotlin.jvm.internal.r.g(onImageLoaded, "onImageLoaded");
        if (this.ioExecutor == null) {
            o.a aVar = o.Companion;
            String TAG2 = TAG;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            aVar.w(TAG2, "ImageLoader not initialized.");
            return;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            o.a aVar2 = o.Companion;
            String TAG3 = TAG;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            aVar2.w(TAG3, "the uri is required.");
            return;
        }
        Executor executor = this.ioExecutor;
        if (executor != null) {
            executor.execute(new i(str, onImageLoaded));
        }
    }

    public final void getImageSize(String str, jk.p<? super Integer, ? super Integer, e0> onImageSizeLoaded) {
        boolean z10;
        kotlin.jvm.internal.r.g(onImageSizeLoaded, "onImageSizeLoaded");
        if (this.ioExecutor == null) {
            o.a aVar = o.Companion;
            String TAG2 = TAG;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            aVar.w(TAG2, "ImageLoader not initialized.");
            return;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            o.a aVar2 = o.Companion;
            String TAG3 = TAG;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            aVar2.w(TAG3, "the uri is required.");
            return;
        }
        Executor executor = this.ioExecutor;
        if (executor != null) {
            executor.execute(new j(str, onImageSizeLoaded));
        }
    }

    public final void init(Executor ioExecutor) {
        kotlin.jvm.internal.r.g(ioExecutor, "ioExecutor");
        this.ioExecutor = ioExecutor;
    }
}
