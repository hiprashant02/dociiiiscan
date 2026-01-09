package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.InputStream;
/* compiled from: InputStreamBitmapImageDecoderResourceDecoder.java */
/* loaded from: classes.dex */
public final class b0 implements b3.e<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final f f9828a = new f();

    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(InputStream inputStream, int i10, int i11, b3.d dVar) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(t3.a.b(inputStream));
        return this.f9828a.c(createSource, i10, i11, dVar);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(InputStream inputStream, b3.d dVar) {
        return true;
    }
}
