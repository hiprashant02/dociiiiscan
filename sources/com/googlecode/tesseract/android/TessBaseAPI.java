package com.googlecode.tesseract.android;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.Keep;
import com.box.androidsdk.content.models.BoxRepresentation;
import com.googlecode.leptonica.android.Pix;
import com.googlecode.leptonica.android.ReadFile;
import java.io.File;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes2.dex */
public class TessBaseAPI {

    /* renamed from: c  reason: collision with root package name */
    private static final String f20532c;

    /* renamed from: a  reason: collision with root package name */
    private long f20533a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f20534b;

    static {
        System.loadLibrary("jpeg");
        System.loadLibrary(BoxRepresentation.TYPE_PNG);
        System.loadLibrary("leptonica");
        System.loadLibrary("tesseract");
        nativeClassInit();
        f20532c = TessBaseAPI.class.getSimpleName();
    }

    public TessBaseAPI() {
        long nativeConstruct = nativeConstruct();
        this.f20533a = nativeConstruct;
        if (nativeConstruct != 0) {
            this.f20534b = false;
            return;
        }
        throw new RuntimeException("Can't create TessBaseApi object");
    }

    private native boolean nativeAddPageToDocument(long j10, long j11, String str, long j12);

    private native boolean nativeBeginDocument(long j10, String str);

    private static native void nativeClassInit();

    private native void nativeClear(long j10);

    private native long nativeConstruct();

    private native boolean nativeEndDocument(long j10);

    private native String nativeGetBoxText(long j10, int i10);

    private native long nativeGetConnectedComponents(long j10);

    private native String nativeGetHOCRText(long j10, int i10);

    private native String nativeGetInitLanguagesAsString(long j10);

    private native int nativeGetPageSegMode(long j10);

    private native long nativeGetRegions(long j10);

    private native long nativeGetResultIterator(long j10);

    private native long nativeGetStrips(long j10);

    private native long nativeGetTextlines(long j10);

    private native long nativeGetThresholdedImage(long j10);

    private native String nativeGetUTF8Text(long j10);

    private native String nativeGetVariable(long j10, String str);

    private native String nativeGetVersion(long j10);

    private native long nativeGetWords(long j10);

    private native boolean nativeInit(long j10, String str, String str2);

    private native boolean nativeInitOem(long j10, String str, String str2, int i10);

    private native boolean nativeInitParams(long j10, String str, String str2, int i10, String[] strArr, String[] strArr2);

    private native int nativeMeanConfidence(long j10);

    private native void nativeReadConfigFile(long j10, String str);

    private native void nativeRecycle(long j10);

    private native void nativeSetDebug(long j10, boolean z10);

    private native void nativeSetImageBytes(long j10, byte[] bArr, int i10, int i11, int i12, int i13);

    private native void nativeSetImagePix(long j10, long j11);

    private native void nativeSetInputName(long j10, String str);

    private native void nativeSetOutputName(long j10, String str);

    private native void nativeSetPageSegMode(long j10, int i10);

    private native void nativeSetRectangle(long j10, int i10, int i11, int i12, int i13);

    private native boolean nativeSetVariable(long j10, String str, String str2);

    private native void nativeStop(long j10);

    private native int[] nativeWordConfidences(long j10);

    public String a(int i10) {
        if (!this.f20534b) {
            return nativeGetHOCRText(this.f20533a, i10);
        }
        throw new IllegalStateException();
    }

    public ResultIterator b() {
        if (!this.f20534b) {
            long nativeGetResultIterator = nativeGetResultIterator(this.f20533a);
            if (nativeGetResultIterator == 0) {
                return null;
            }
            return new ResultIterator(nativeGetResultIterator);
        }
        throw new IllegalStateException();
    }

    public String c() {
        if (!this.f20534b) {
            String nativeGetUTF8Text = nativeGetUTF8Text(this.f20533a);
            if (nativeGetUTF8Text != null) {
                return nativeGetUTF8Text.trim();
            }
            return null;
        }
        throw new IllegalStateException();
    }

    public boolean d(String str, String str2) {
        return e(str, str2, 3);
    }

    public boolean e(String str, String str2, int i10) {
        return f(str, str2, i10, Collections.emptyMap());
    }

    public boolean f(String str, String str2, int i10, Map<String, String> map) {
        if (!this.f20534b) {
            if (str != null) {
                String str3 = File.separator;
                if (!str.endsWith(str3)) {
                    str = str + str3;
                }
                if (new File(str).exists()) {
                    File file = new File(str + "tessdata");
                    if (file.exists() && file.isDirectory()) {
                        if (map.isEmpty()) {
                            return nativeInitOem(this.f20533a, str + "tessdata", str2, i10);
                        }
                        int size = map.size();
                        String[] strArr = new String[size];
                        String[] strArr2 = new String[size];
                        int i11 = 0;
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            strArr[i11] = entry.getKey();
                            strArr2[i11] = entry.getValue();
                            i11++;
                        }
                        return nativeInitParams(this.f20533a, str + "tessdata", str2, i10, strArr, strArr2);
                    }
                    throw new IllegalArgumentException("Data path must contain subfolder tessdata!");
                }
                throw new IllegalArgumentException("Data path does not exist!");
            }
            throw new IllegalArgumentException("Data path must not be null!");
        }
        throw new IllegalStateException();
    }

    protected void finalize() {
        try {
            if (!this.f20534b) {
                Log.w(f20532c, "TessBaseAPI was not terminated using recycle()");
                g();
            }
        } finally {
            super.finalize();
        }
    }

    public void g() {
        if (!this.f20534b) {
            nativeRecycle(this.f20533a);
            this.f20533a = 0L;
            this.f20534b = true;
        }
    }

    public void h(boolean z10) {
        if (!this.f20534b) {
            nativeSetDebug(this.f20533a, z10);
            return;
        }
        throw new IllegalStateException();
    }

    public void i(Bitmap bitmap) {
        if (!this.f20534b) {
            Pix a10 = ReadFile.a(bitmap);
            if (a10 != null) {
                nativeSetImagePix(this.f20533a, a10.b());
                a10.c();
                return;
            }
            throw new RuntimeException("Failed to read bitmap");
        }
        throw new IllegalStateException();
    }

    public void j(int i10) {
        if (!this.f20534b) {
            nativeSetPageSegMode(this.f20533a, i10);
            return;
        }
        throw new IllegalStateException();
    }

    public void k() {
        if (!this.f20534b) {
            nativeStop(this.f20533a);
            return;
        }
        throw new IllegalStateException();
    }

    @Keep
    protected void onProgressValues(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
    }
}
