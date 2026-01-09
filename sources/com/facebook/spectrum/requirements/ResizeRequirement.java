package com.facebook.spectrum.requirements;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.spectrum.image.ImageSize;
import i9.a;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class ResizeRequirement {
    @DoNotStrip
    public final Mode mode;
    @DoNotStrip
    public final ImageSize targetSize;

    @DoNotStrip
    /* loaded from: classes2.dex */
    public enum Mode {
        EXACT(0),
        EXACT_OR_SMALLER(1),
        EXACT_OR_LARGER(2);
        
        @DoNotStrip
        private final int value;

        Mode(int i10) {
            this.value = i10;
        }

        @DoNotStrip
        static Mode from(int i10) {
            Mode[] values;
            for (Mode mode : values()) {
                if (mode.value == i10) {
                    return mode;
                }
            }
            throw new IllegalArgumentException("Unsupported Mode");
        }
    }

    public ResizeRequirement(Mode mode, ImageSize imageSize) {
        boolean z10;
        this.mode = (Mode) a.b(mode);
        this.targetSize = (ImageSize) a.b(imageSize);
        if (imageSize.width > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.a(z10);
        a.a(imageSize.height > 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ResizeRequirement resizeRequirement = (ResizeRequirement) obj;
        if (this.mode != resizeRequirement.mode) {
            return false;
        }
        ImageSize imageSize = this.targetSize;
        ImageSize imageSize2 = resizeRequirement.targetSize;
        if (imageSize != null) {
            return imageSize.equals(imageSize2);
        }
        if (imageSize2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "ResizeRequirement{mode=" + this.mode + ", targetSize=" + this.targetSize + '}';
    }
}
