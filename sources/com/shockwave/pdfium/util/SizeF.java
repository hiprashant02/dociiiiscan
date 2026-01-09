package com.shockwave.pdfium.util;
/* loaded from: classes3.dex */
public class SizeF {
    private final float height;
    private final float width;

    public SizeF(float f10, float f11) {
        this.width = f10;
        this.height = f11;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeF)) {
            return false;
        }
        SizeF sizeF = (SizeF) obj;
        if (this.width != sizeF.width || this.height != sizeF.height) {
            return false;
        }
        return true;
    }

    public float getHeight() {
        return this.height;
    }

    public float getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.width) ^ Float.floatToIntBits(this.height);
    }

    public Size toSize() {
        return new Size((int) this.width, (int) this.height);
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
