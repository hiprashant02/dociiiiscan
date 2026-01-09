package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.ironsource.b9;
/* compiled from: BitmapImageDecoderResourceDecoder.java */
/* loaded from: classes.dex */
public final class f implements b3.e<ImageDecoder.Source, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final d3.d f9841a = new d3.e();

    @Override // b3.e
    public /* bridge */ /* synthetic */ boolean a(ImageDecoder.Source source, b3.d dVar) {
        return d(d.a(source), dVar);
    }

    @Override // b3.e
    public /* bridge */ /* synthetic */ com.bumptech.glide.load.engine.t<Bitmap> b(ImageDecoder.Source source, int i10, int i11, b3.d dVar) {
        return c(d.a(source), i10, i11, dVar);
    }

    public com.bumptech.glide.load.engine.t<Bitmap> c(ImageDecoder.Source source, int i10, int i11, b3.d dVar) {
        Bitmap decodeBitmap;
        decodeBitmap = ImageDecoder.decodeBitmap(source, new i3.l(i10, i11, dVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + b9.i.f23668e);
        }
        return new g(decodeBitmap, this.f9841a);
    }

    public boolean d(ImageDecoder.Source source, b3.d dVar) {
        return true;
    }
}
