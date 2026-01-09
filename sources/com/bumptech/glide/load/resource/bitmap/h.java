package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
/* compiled from: BitmapTransformation.java */
/* loaded from: classes.dex */
public abstract class h implements b3.g<Bitmap> {
    @Override // b3.g
    public final com.bumptech.glide.load.engine.t<Bitmap> a(Context context, com.bumptech.glide.load.engine.t<Bitmap> tVar, int i10, int i11) {
        if (t3.l.u(i10, i11)) {
            d3.d f10 = com.bumptech.glide.b.c(context).f();
            Bitmap bitmap = tVar.get();
            if (i10 == Integer.MIN_VALUE) {
                i10 = bitmap.getWidth();
            }
            if (i11 == Integer.MIN_VALUE) {
                i11 = bitmap.getHeight();
            }
            Bitmap c10 = c(f10, bitmap, i10, i11);
            if (!bitmap.equals(c10)) {
                return g.d(c10, f10);
            }
            return tVar;
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    protected abstract Bitmap c(d3.d dVar, Bitmap bitmap, int i10, int i11);
}
