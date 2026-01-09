package com.facebook.spectrum.image;

import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class ImageFormat {

    /* renamed from: a  reason: collision with root package name */
    public static final ImageFormat f16066a = new ImageFormat("bitmap");
    @DoNotStrip
    public final String identifier;

    @DoNotStrip
    public ImageFormat(String str) {
        this.identifier = str;
    }

    @DoNotStrip
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageFormat)) {
            return false;
        }
        return this.identifier.equals(((ImageFormat) obj).identifier);
    }

    @DoNotStrip
    public int hashCode() {
        return this.identifier.hashCode();
    }

    @DoNotStrip
    public boolean isEncoded() {
        return false;
    }

    @DoNotStrip
    public String toString() {
        return this.identifier;
    }
}
