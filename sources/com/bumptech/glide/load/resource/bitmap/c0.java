package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
/* compiled from: LazyBitmapDrawableResource.java */
/* loaded from: classes.dex */
public final class c0 implements com.bumptech.glide.load.engine.t<BitmapDrawable>, com.bumptech.glide.load.engine.p {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f9832a;

    /* renamed from: b  reason: collision with root package name */
    private final com.bumptech.glide.load.engine.t<Bitmap> f9833b;

    private c0(Resources resources, com.bumptech.glide.load.engine.t<Bitmap> tVar) {
        this.f9832a = (Resources) t3.k.d(resources);
        this.f9833b = (com.bumptech.glide.load.engine.t) t3.k.d(tVar);
    }

    public static com.bumptech.glide.load.engine.t<BitmapDrawable> d(Resources resources, com.bumptech.glide.load.engine.t<Bitmap> tVar) {
        if (tVar == null) {
            return null;
        }
        return new c0(resources, tVar);
    }

    @Override // com.bumptech.glide.load.engine.p
    public void a() {
        com.bumptech.glide.load.engine.t<Bitmap> tVar = this.f9833b;
        if (tVar instanceof com.bumptech.glide.load.engine.p) {
            ((com.bumptech.glide.load.engine.p) tVar).a();
        }
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.t
    /* renamed from: c */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f9832a, this.f9833b.get());
    }

    @Override // com.bumptech.glide.load.engine.t
    public int getSize() {
        return this.f9833b.getSize();
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
        this.f9833b.recycle();
    }
}
