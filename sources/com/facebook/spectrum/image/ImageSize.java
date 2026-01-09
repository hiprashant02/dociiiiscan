package com.facebook.spectrum.image;

import com.facebook.jni.annotations.DoNotStrip;
import i9.a;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class ImageSize {
    @DoNotStrip
    public static final int MAX_IMAGE_SIDE_DIMENSION = 65536;
    @DoNotStrip
    public final int height;
    @DoNotStrip
    public final int width;

    @DoNotStrip
    public ImageSize(int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (i10 >= 0 && i10 <= 65536) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.a(z10);
        a.a((i11 < 0 || i11 > 65536) ? false : z11);
        this.width = i10;
        this.height = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageSize imageSize = (ImageSize) obj;
        if (this.width == imageSize.width && this.height == imageSize.height) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.width * 31) + this.height;
    }

    public String toString() {
        return "ImageSize{width=" + this.width + ", height=" + this.height + '}';
    }
}
