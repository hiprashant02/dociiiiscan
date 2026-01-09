package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
/* compiled from: BitmapResource.java */
/* loaded from: classes.dex */
public class g implements com.bumptech.glide.load.engine.t<Bitmap>, com.bumptech.glide.load.engine.p {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap f9844a;

    /* renamed from: b  reason: collision with root package name */
    private final d3.d f9845b;

    public g(Bitmap bitmap, d3.d dVar) {
        this.f9844a = (Bitmap) t3.k.e(bitmap, "Bitmap must not be null");
        this.f9845b = (d3.d) t3.k.e(dVar, "BitmapPool must not be null");
    }

    public static g d(Bitmap bitmap, d3.d dVar) {
        if (bitmap == null) {
            return null;
        }
        return new g(bitmap, dVar);
    }

    @Override // com.bumptech.glide.load.engine.p
    public void a() {
        this.f9844a.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.engine.t
    /* renamed from: c */
    public Bitmap get() {
        return this.f9844a;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return t3.l.i(this.f9844a);
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
        this.f9845b.c(this.f9844a);
    }
}
