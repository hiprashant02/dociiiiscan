package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import r3.c;
/* compiled from: BitmapTransitionOptions.java */
/* loaded from: classes.dex */
public final class i extends com.bumptech.glide.i<i, Bitmap> {
    public i e() {
        return g(new c.a());
    }

    @Override // com.bumptech.glide.i
    public boolean equals(Object obj) {
        if ((obj instanceof i) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    public i g(c.a aVar) {
        return h(aVar.a());
    }

    public i h(r3.g<Drawable> gVar) {
        return d(new r3.b(gVar));
    }

    @Override // com.bumptech.glide.i
    public int hashCode() {
        return super.hashCode();
    }
}
