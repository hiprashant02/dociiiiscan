package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
/* compiled from: BitmapDrawableEncoder.java */
/* loaded from: classes.dex */
public class b implements b3.f<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final d3.d f9826a;

    /* renamed from: b  reason: collision with root package name */
    private final b3.f<Bitmap> f9827b;

    public b(d3.d dVar, b3.f<Bitmap> fVar) {
        this.f9826a = dVar;
        this.f9827b = fVar;
    }

    @Override // b3.f
    public EncodeStrategy b(b3.d dVar) {
        return this.f9827b.b(dVar);
    }

    @Override // b3.a
    /* renamed from: c */
    public boolean a(com.bumptech.glide.load.engine.t<BitmapDrawable> tVar, File file, b3.d dVar) {
        return this.f9827b.a(new g(tVar.get().getBitmap(), this.f9826a), file, dVar);
    }
}
