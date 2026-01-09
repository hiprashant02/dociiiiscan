package x;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.i1;
import androidx.camera.core.impl.v1;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Image2JpegBytes.java */
/* loaded from: classes.dex */
public final class x implements f0.a0<a, f0.b0<byte[]>> {

    /* renamed from: a  reason: collision with root package name */
    private final d0.d f54591a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Image2JpegBytes.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static a c(f0.b0<i1> b0Var, int i10) {
            return new c(b0Var, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract f0.b0<i1> b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(v1 v1Var) {
        this.f54591a = new d0.d(v1Var);
    }

    private static y.g b(byte[] bArr) {
        try {
            return y.g.k(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    private f0.b0<byte[]> c(a aVar, int i10) {
        f0.b0<i1> b10 = aVar.b();
        byte[] a10 = this.f54591a.a(b10.c());
        y.g d10 = b10.d();
        Objects.requireNonNull(d10);
        return f0.b0.m(a10, d10, i10, b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }

    private f0.b0<byte[]> d(a aVar) {
        f0.b0<i1> b10 = aVar.b();
        i1 c10 = b10.c();
        Rect b11 = b10.b();
        try {
            byte[] m10 = ImageUtil.m(c10, b11, aVar.a(), b10.f());
            return f0.b0.m(m10, b(m10), 256, new Size(b11.width(), b11.height()), new Rect(0, 0, b11.width(), b11.height()), b10.f(), y.m.t(b10.g(), b11), b10.a());
        } catch (ImageUtil.CodecFailedException e10) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e10);
        }
    }

    @Override // f0.a0
    /* renamed from: a */
    public f0.b0<byte[]> apply(a aVar) {
        f0.b0<byte[]> d10;
        try {
            int e10 = aVar.b().e();
            if (e10 != 35) {
                if (e10 != 256 && e10 != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + e10);
                }
                d10 = c(aVar, e10);
            } else {
                d10 = d(aVar);
            }
            return d10;
        } finally {
            aVar.b().c().close();
        }
    }
}
