package com.facebook.spectrum.requirements;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.spectrum.image.EncodedImageFormat;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class EncodeRequirement {
    @DoNotStrip
    public final EncodedImageFormat format;
    @DoNotStrip
    public final Mode mode;
    @DoNotStrip
    public final int quality;

    @DoNotStrip
    /* loaded from: classes2.dex */
    public enum Mode {
        LOSSLESS(0),
        LOSSY(1),
        ANY(2);
        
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
            throw new IllegalArgumentException("Unsupported EncodeRequirement.Mode");
        }
    }

    @DoNotStrip
    public EncodeRequirement(EncodedImageFormat encodedImageFormat) {
        this(encodedImageFormat, Mode.ANY);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncodeRequirement)) {
            return false;
        }
        EncodeRequirement encodeRequirement = (EncodeRequirement) obj;
        if (!this.format.equals(encodeRequirement.format) || this.quality != encodeRequirement.quality || this.mode != encodeRequirement.mode) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "EncodeRequirement{format=" + this.format.identifier + ", quality=" + this.quality + ", mode=" + this.mode + '}';
    }

    @DoNotStrip
    public EncodeRequirement(EncodedImageFormat encodedImageFormat, Mode mode) {
        this(encodedImageFormat, 0, mode);
    }

    @DoNotStrip
    public EncodeRequirement(EncodedImageFormat encodedImageFormat, int i10) {
        this(encodedImageFormat, i10, Mode.ANY);
    }

    @DoNotStrip
    public EncodeRequirement(EncodedImageFormat encodedImageFormat, int i10, Mode mode) {
        this.format = encodedImageFormat;
        this.quality = i10;
        this.mode = mode;
    }
}
