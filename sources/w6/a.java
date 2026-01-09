package w6;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.nio.IntBuffer;
/* compiled from: GDLBitmap.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public int[] f54142a;

    /* renamed from: b  reason: collision with root package name */
    public final int f54143b;

    /* renamed from: c  reason: collision with root package name */
    public final int f54144c;

    /* renamed from: d  reason: collision with root package name */
    private IntBuffer f54145d;

    public a(int i10, int i11) {
        int[] iArr = new int[i10 * i11];
        this.f54142a = iArr;
        this.f54145d = IntBuffer.wrap(iArr);
        this.f54143b = i10;
        this.f54144c = i11;
    }

    private Bitmap d() {
        Bitmap createBitmap = Bitmap.createBitmap(this.f54143b, this.f54144c, Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(this.f54145d);
        return createBitmap;
    }

    public Bitmap a() {
        Bitmap d10 = d();
        this.f54142a = null;
        this.f54145d = null;
        return d10;
    }

    public IntBuffer b() {
        if (this.f54145d == null) {
            this.f54145d = IntBuffer.wrap(this.f54142a);
        }
        return this.f54145d;
    }

    public int[] c() {
        Bitmap bitmap;
        try {
            bitmap = a();
            try {
                int pixel = bitmap.getPixel(0, 0);
                int[] iArr = {Color.red(pixel), Color.green(pixel), Color.blue(pixel)};
                try {
                    bitmap.recycle();
                } catch (Exception unused) {
                }
                return iArr;
            } catch (Throwable th2) {
                th = th2;
                try {
                    o6.a.h(th);
                    int[] iArr2 = {0, 0, 0};
                    if (bitmap != null) {
                        try {
                            bitmap.recycle();
                        } catch (Exception unused2) {
                        }
                    }
                    return iArr2;
                } catch (Throwable th3) {
                    if (bitmap != null) {
                        try {
                            bitmap.recycle();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bitmap = null;
        }
    }
}
