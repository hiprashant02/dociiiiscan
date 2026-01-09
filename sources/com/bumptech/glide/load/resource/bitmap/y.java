package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;
/* compiled from: FitCenter.java */
/* loaded from: classes.dex */
public class y extends h {

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f9889b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(b3.b.f7545a);

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f9889b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap c(d3.d dVar, Bitmap bitmap, int i10, int i11) {
        return h0.f(dVar, bitmap, i10, i11);
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        return obj instanceof y;
    }

    @Override // b3.b
    public int hashCode() {
        return 1572326941;
    }
}
