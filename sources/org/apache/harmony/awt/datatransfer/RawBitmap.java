package org.apache.harmony.awt.datatransfer;
/* loaded from: classes5.dex */
public final class RawBitmap {
    public final int bMask;
    public final int bits;
    public final Object buffer;
    public final int gMask;
    public final int height;
    public final int rMask;
    public final int stride;
    public final int width;

    public RawBitmap(int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        this.width = i10;
        this.height = i11;
        this.stride = i12;
        this.bits = i13;
        this.rMask = i14;
        this.gMask = i15;
        this.bMask = i16;
        this.buffer = obj;
    }

    public int[] getHeader() {
        return new int[]{this.width, this.height, this.stride, this.bits, this.rMask, this.gMask, this.bMask};
    }

    public RawBitmap(int[] iArr, Object obj) {
        this.width = iArr[0];
        this.height = iArr[1];
        this.stride = iArr[2];
        this.bits = iArr[3];
        this.rMask = iArr[4];
        this.gMask = iArr[5];
        this.bMask = iArr[6];
        this.buffer = obj;
    }
}
