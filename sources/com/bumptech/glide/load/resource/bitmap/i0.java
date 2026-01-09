package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
/* compiled from: UnitBitmapDecoder.java */
/* loaded from: classes.dex */
public final class i0 implements b3.e<Bitmap, Bitmap> {
    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(Bitmap bitmap, int i10, int i11, b3.d dVar) {
        return new a(bitmap);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(Bitmap bitmap, b3.d dVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UnitBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static final class a implements com.bumptech.glide.load.engine.t<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f9855a;

        a(Bitmap bitmap) {
            this.f9855a = bitmap;
        }

        @Override // com.bumptech.glide.load.engine.t
        /* renamed from: a */
        public Bitmap get() {
            return this.f9855a;
        }

        @Override // com.bumptech.glide.load.engine.t
        public Class<Bitmap> b() {
            return Bitmap.class;
        }

        @Override // com.bumptech.glide.load.engine.t
        public int getSize() {
            return t3.l.i(this.f9855a);
        }

        @Override // com.bumptech.glide.load.engine.t
        public void recycle() {
        }
    }
}
