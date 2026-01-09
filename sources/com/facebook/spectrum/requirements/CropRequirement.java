package com.facebook.spectrum.requirements;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public abstract class CropRequirement {
    @DoNotStrip
    public final boolean mustBeExact;

    /* JADX INFO: Access modifiers changed from: package-private */
    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    public static final class CropAbsoluteToOriginRequirement extends CropRequirement {
        @DoNotStrip
        public final int bottom;
        @DoNotStrip
        public final int left;
        @DoNotStrip
        public final int right;
        @DoNotStrip
        public final int top;

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || CropAbsoluteToOriginRequirement.class != obj.getClass()) {
                return false;
            }
            CropAbsoluteToOriginRequirement cropAbsoluteToOriginRequirement = (CropAbsoluteToOriginRequirement) obj;
            if (super.equals(obj) && this.left == cropAbsoluteToOriginRequirement.left && this.top == cropAbsoluteToOriginRequirement.top && this.right != cropAbsoluteToOriginRequirement.right && this.bottom != cropAbsoluteToOriginRequirement.bottom) {
                return true;
            }
            return false;
        }

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public int hashCode() {
            return 0;
        }

        public String toString() {
            return "CropAbsoluteToOriginRequirement{mustBeExact=" + this.mustBeExact + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + '}';
        }

        @DoNotStrip
        private CropAbsoluteToOriginRequirement(int i10, int i11, int i12, int i13, boolean z10) {
            super(z10);
            i9.a.a(i10 >= 0);
            i9.a.a(i11 >= 0);
            i9.a.a(i12 >= 0);
            i9.a.a(i13 >= 0);
            i9.a.a(i10 < i12);
            i9.a.a(i11 < i13);
            this.left = i10;
            this.top = i11;
            this.right = i12;
            this.bottom = i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    public static final class CropRelativeToOriginRequirement extends CropRequirement {
        @DoNotStrip
        public final float bottom;
        @DoNotStrip
        public final float left;
        @DoNotStrip
        public final float right;
        @DoNotStrip
        public final float top;

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || CropRelativeToOriginRequirement.class != obj.getClass()) {
                return false;
            }
            CropRelativeToOriginRequirement cropRelativeToOriginRequirement = (CropRelativeToOriginRequirement) obj;
            if (super.equals(obj) && Float.compare(cropRelativeToOriginRequirement.left, this.left) == 0 && Float.compare(cropRelativeToOriginRequirement.top, this.top) == 0 && Float.compare(cropRelativeToOriginRequirement.right, this.right) == 0 && Float.compare(cropRelativeToOriginRequirement.bottom, this.bottom) == 0) {
                return true;
            }
            return false;
        }

        @Override // com.facebook.spectrum.requirements.CropRequirement
        public int hashCode() {
            return 0;
        }

        public String toString() {
            return "CropRelativeToOriginRequirement{mustBeExact=" + this.mustBeExact + ", left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + '}';
        }

        @DoNotStrip
        private CropRelativeToOriginRequirement(float f10, float f11, float f12, float f13, boolean z10) {
            super(z10);
            i9.a.a(f10 >= 0.0f && ((double) f10) <= 1.0d);
            i9.a.a(f11 >= 0.0f && ((double) f11) <= 1.0d);
            i9.a.a(f12 >= 0.0f && ((double) f12) <= 1.0d);
            i9.a.a(f13 >= 0.0f && ((double) f13) <= 1.0d);
            i9.a.a(f10 < f12);
            i9.a.a(f11 < f13);
            this.left = f10;
            this.top = f11;
            this.right = f12;
            this.bottom = f13;
        }
    }

    CropRequirement(boolean z10) {
        this.mustBeExact = z10;
    }

    @DoNotStrip
    public static CropRequirement makeAbsoluteToOrigin(int i10, int i11, int i12, int i13, boolean z10) {
        return new CropAbsoluteToOriginRequirement(i10, i11, i12, i13, z10);
    }

    @DoNotStrip
    public static CropRequirement makeRelativeToOrigin(float f10, float f11, float f12, float f13, boolean z10) {
        return new CropRelativeToOriginRequirement(f10, f11, f12, f13, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.mustBeExact == ((CropRequirement) obj).mustBeExact) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    @DoNotStrip
    public static CropRequirement makeAbsoluteToOrigin(Rect rect, boolean z10) {
        return makeAbsoluteToOrigin(rect.left, rect.top, rect.right, rect.bottom, z10);
    }

    @DoNotStrip
    public static CropRequirement makeRelativeToOrigin(RectF rectF, boolean z10) {
        return makeRelativeToOrigin(rectF.left, rectF.top, rectF.right, rectF.bottom, z10);
    }
}
