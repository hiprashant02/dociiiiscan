package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
/* compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* loaded from: classes.dex */
public final class d0 implements b3.e<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final u f9834a;

    public d0(u uVar) {
        this.f9834a = uVar;
    }

    private boolean e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        if ((!"HUAWEI".equalsIgnoreCase(str) && !"HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) {
            return true;
        }
        return false;
    }

    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, b3.d dVar) {
        return this.f9834a.d(parcelFileDescriptor, i10, i11, dVar);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, b3.d dVar) {
        if (e(parcelFileDescriptor) && this.f9834a.o(parcelFileDescriptor)) {
            return true;
        }
        return false;
    }
}
