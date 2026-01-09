package com.facebook.spectrum.image;

import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public enum ImageOrientation {
    UP(1),
    UP_MIRRORED(2),
    BOTTOM(3),
    BOTTOM_MIRRORED(4),
    LEFT_MIRRORED(5),
    RIGHT(6),
    RIGHT_MIRRORED(7),
    LEFT(8);
    
    @DoNotStrip
    public final short value;

    @DoNotStrip
    ImageOrientation(short s10) {
        this.value = s10;
    }

    @DoNotStrip
    static ImageOrientation from(short s10) {
        ImageOrientation[] values;
        for (ImageOrientation imageOrientation : values()) {
            if (imageOrientation.value == s10) {
                return imageOrientation;
            }
        }
        throw new IllegalArgumentException("Unsupported ImageOrientation");
    }
}
