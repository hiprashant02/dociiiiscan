package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: classes.dex */
public class a<DataType> implements b3.e<DataType, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final b3.e<DataType, Bitmap> f9815a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f9816b;

    public a(Resources resources, b3.e<DataType, Bitmap> eVar) {
        this.f9816b = (Resources) t3.k.d(resources);
        this.f9815a = (b3.e) t3.k.d(eVar);
    }

    @Override // b3.e
    public boolean a(DataType datatype, b3.d dVar) {
        return this.f9815a.a(datatype, dVar);
    }

    @Override // b3.e
    public com.bumptech.glide.load.engine.t<BitmapDrawable> b(DataType datatype, int i10, int i11, b3.d dVar) {
        return c0.d(this.f9816b, this.f9815a.b(datatype, i10, i11, dVar));
    }
}
