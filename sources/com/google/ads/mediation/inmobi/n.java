package com.google.ads.mediation.inmobi;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;
/* compiled from: InMobiNativeMappedImage.java */
/* loaded from: classes2.dex */
class n extends NativeAd.Image {

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f16371a;

    /* renamed from: b  reason: collision with root package name */
    private final Uri f16372b;

    /* renamed from: c  reason: collision with root package name */
    private final double f16373c;

    public n(Drawable drawable, Uri uri, double d10) {
        this.f16371a = drawable;
        this.f16372b = uri;
        this.f16373c = d10;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Drawable getDrawable() {
        return this.f16371a;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public double getScale() {
        return this.f16373c;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Uri getUri() {
        return this.f16372b;
    }
}
