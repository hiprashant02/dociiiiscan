package com.facebook.spectrum.requirements;

import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class RotateRequirement {
    @DoNotStrip
    public final int degrees;
    @DoNotStrip
    public final boolean flipHorizontally;
    @DoNotStrip
    public final boolean flipVertically;
    @DoNotStrip
    public final boolean forceUpOrientation;

    @DoNotStrip
    public RotateRequirement(int i10) {
        this(i10, false, false, false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RotateRequirement rotateRequirement = (RotateRequirement) obj;
        if (this.degrees == rotateRequirement.degrees && this.flipHorizontally == rotateRequirement.flipHorizontally && this.flipVertically == rotateRequirement.flipVertically && this.forceUpOrientation == rotateRequirement.forceUpOrientation) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "RotateRequirement{degrees=" + this.degrees + ", flipHorizontally=" + this.flipHorizontally + ", flipVertically=" + this.flipVertically + ", forceUpOrientation=" + this.forceUpOrientation + '}';
    }

    @DoNotStrip
    public RotateRequirement(boolean z10) {
        this(0, false, false, z10);
    }

    @DoNotStrip
    public RotateRequirement(int i10, boolean z10, boolean z11, boolean z12) {
        this.degrees = i10;
        this.flipHorizontally = z10;
        this.flipVertically = z11;
        this.forceUpOrientation = z12;
    }
}
