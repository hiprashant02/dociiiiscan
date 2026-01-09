package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import java.security.MessageDigest;
/* compiled from: CenterCrop.java */
/* loaded from: classes.dex */
public class m extends h {

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f9869b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(b3.b.f7545a);

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f9869b);
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap c(d3.d dVar, Bitmap bitmap, int i10, int i11) {
        return h0.b(dVar, bitmap, i10, i11);
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        return obj instanceof m;
    }

    @Override // b3.b
    public int hashCode() {
        return -599754482;
    }
}
