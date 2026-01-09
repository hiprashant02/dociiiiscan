package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;
/* compiled from: DrawableTransformation.java */
/* loaded from: classes.dex */
public class w implements b3.g<Drawable> {

    /* renamed from: b  reason: collision with root package name */
    private final b3.g<Bitmap> f9887b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f9888c;

    public w(b3.g<Bitmap> gVar, boolean z10) {
        this.f9887b = gVar;
        this.f9888c = z10;
    }

    private com.bumptech.glide.load.engine.t<Drawable> d(Context context, com.bumptech.glide.load.engine.t<Bitmap> tVar) {
        return c0.d(context.getResources(), tVar);
    }

    @Override // b3.g
    public com.bumptech.glide.load.engine.t<Drawable> a(Context context, com.bumptech.glide.load.engine.t<Drawable> tVar, int i10, int i11) {
        d3.d f10 = com.bumptech.glide.b.c(context).f();
        Drawable drawable = tVar.get();
        com.bumptech.glide.load.engine.t<Bitmap> a10 = v.a(f10, drawable, i10, i11);
        if (a10 == null) {
            if (!this.f9888c) {
                return tVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        com.bumptech.glide.load.engine.t<Bitmap> a11 = this.f9887b.a(context, a10, i10, i11);
        if (a11.equals(a10)) {
            a11.recycle();
            return tVar;
        }
        return d(context, a11);
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        this.f9887b.b(messageDigest);
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f9887b.equals(((w) obj).f9887b);
        }
        return false;
    }

    @Override // b3.b
    public int hashCode() {
        return this.f9887b.hashCode();
    }

    public b3.g<BitmapDrawable> c() {
        return this;
    }
}
