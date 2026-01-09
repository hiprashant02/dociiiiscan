package com.facebook.spectrum.image;

import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class ImageColor {
    @DoNotStrip
    public final int blue;
    @DoNotStrip
    public final int green;
    @DoNotStrip
    public final int red;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageColor imageColor = (ImageColor) obj;
        if (this.red == imageColor.red && this.green == imageColor.green && this.blue == imageColor.blue) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.red * 256) + this.green) * 256) + this.blue;
    }

    public String toString() {
        return "ImageColor{red=" + this.red + ", green=" + this.green + ", blue=" + this.blue + '}';
    }
}
