package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
/* compiled from: ByteBufferBitmapImageDecoderResourceDecoder.java */
/* loaded from: classes.dex */
public final class l implements b3.e<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final f f9857a = new f();

    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, b3.d dVar) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(byteBuffer);
        return this.f9857a.c(createSource, i10, i11, dVar);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(ByteBuffer byteBuffer, b3.d dVar) {
        return true;
    }
}
