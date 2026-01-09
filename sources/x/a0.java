package x;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import java.io.IOException;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JpegBytes2CroppedBitmap.java */
/* loaded from: classes.dex */
public final class a0 implements f0.a0<f0.b0<byte[]>, f0.b0<Bitmap>> {
    private Bitmap b(byte[] bArr, Rect rect) {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e10);
        }
    }

    @Override // f0.a0
    /* renamed from: a */
    public f0.b0<Bitmap> apply(f0.b0<byte[]> b0Var) {
        Rect b10 = b0Var.b();
        Bitmap b11 = b(b0Var.c(), b10);
        y.g d10 = b0Var.d();
        Objects.requireNonNull(d10);
        return f0.b0.j(b11, d10, new Rect(0, 0, b11.getWidth(), b11.getHeight()), b0Var.f(), y.m.t(b0Var.g(), b10), b0Var.a());
    }
}
