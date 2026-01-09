package com.ironsource.mediationsdk.ads.nativead.interfaces;

import android.graphics.drawable.Drawable;
import android.net.Uri;
/* loaded from: classes4.dex */
public interface NativeAdDataInterface {

    /* loaded from: classes4.dex */
    public static class Image {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable f25397a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f25398b;

        public Image(Drawable drawable, Uri uri) {
            this.f25397a = drawable;
            this.f25398b = uri;
        }

        public final Drawable getDrawable() {
            return this.f25397a;
        }

        public final Uri getUri() {
            return this.f25398b;
        }
    }

    String getAdvertiser();

    String getBody();

    String getCallToAction();

    Image getIcon();

    String getTitle();
}
