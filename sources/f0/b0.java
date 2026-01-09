package f0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.i1;
import androidx.camera.core.internal.utils.ImageUtil;
/* compiled from: Packet.java */
/* loaded from: classes.dex */
public abstract class b0<T> {
    public static b0<Bitmap> j(Bitmap bitmap, y.g gVar, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.o oVar) {
        return new b(bitmap, gVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, oVar);
    }

    public static b0<i1> k(i1 i1Var, y.g gVar, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.o oVar) {
        return l(i1Var, gVar, new Size(i1Var.getWidth(), i1Var.getHeight()), rect, i10, matrix, oVar);
    }

    public static b0<i1> l(i1 i1Var, y.g gVar, Size size, Rect rect, int i10, Matrix matrix, androidx.camera.core.impl.o oVar) {
        if (ImageUtil.j(i1Var.getFormat())) {
            androidx.core.util.i.h(gVar, "JPEG image must have Exif.");
        }
        return new b(i1Var, gVar, i1Var.getFormat(), size, rect, i10, matrix, oVar);
    }

    public static b0<byte[]> m(byte[] bArr, y.g gVar, int i10, Size size, Rect rect, int i11, Matrix matrix, androidx.camera.core.impl.o oVar) {
        return new b(bArr, gVar, i10, size, rect, i11, matrix, oVar);
    }

    public abstract androidx.camera.core.impl.o a();

    public abstract Rect b();

    public abstract T c();

    public abstract y.g d();

    public abstract int e();

    public abstract int f();

    public abstract Matrix g();

    public abstract Size h();

    public boolean i() {
        return y.m.h(b(), h());
    }
}
