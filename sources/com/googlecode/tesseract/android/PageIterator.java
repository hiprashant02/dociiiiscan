package com.googlecode.tesseract.android;

import android.graphics.Rect;
import com.box.androidsdk.content.models.BoxRepresentation;
/* loaded from: classes2.dex */
public class PageIterator {

    /* renamed from: a  reason: collision with root package name */
    private final long f20530a;

    static {
        System.loadLibrary("jpeg");
        System.loadLibrary(BoxRepresentation.TYPE_PNG);
        System.loadLibrary("leptonica");
        System.loadLibrary("tesseract");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PageIterator(long j10) {
        this.f20530a = j10;
    }

    private static native void nativeBegin(long j10);

    private static native int[] nativeBoundingBox(long j10, int i10);

    private static native boolean nativeNext(long j10, int i10);

    public void a() {
        nativeBegin(this.f20530a);
    }

    public int[] b(int i10) {
        return nativeBoundingBox(this.f20530a, i10);
    }

    public Rect c(int i10) {
        int[] b10 = b(i10);
        return new Rect(b10[0], b10[1], b10[2], b10[3]);
    }

    public boolean d(int i10) {
        return nativeNext(this.f20530a, i10);
    }
}
