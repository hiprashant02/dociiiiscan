package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
/* compiled from: ByteBufferBitmapDecoder.java */
/* loaded from: classes.dex */
public class j implements b3.e<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final u f9856a;

    public j(u uVar) {
        this.f9856a = uVar;
    }

    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, b3.d dVar) {
        return this.f9856a.g(byteBuffer, i10, i11, dVar);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(ByteBuffer byteBuffer, b3.d dVar) {
        return this.f9856a.q(byteBuffer);
    }
}
