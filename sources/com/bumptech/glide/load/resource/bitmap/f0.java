package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
/* compiled from: ResourceBitmapDecoder.java */
/* loaded from: classes.dex */
public class f0 implements b3.e<Uri, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final k3.l f9842a;

    /* renamed from: b  reason: collision with root package name */
    private final d3.d f9843b;

    public f0(k3.l lVar, d3.d dVar) {
        this.f9842a = lVar;
        this.f9843b = dVar;
    }

    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(Uri uri, int i10, int i11, b3.d dVar) {
        com.bumptech.glide.load.engine.t<Drawable> b10 = this.f9842a.b(uri, i10, i11, dVar);
        if (b10 == null) {
            return null;
        }
        return v.a(this.f9843b, b10.get(), i10, i11);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(Uri uri, b3.d dVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
