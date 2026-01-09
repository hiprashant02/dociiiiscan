package x;

import android.graphics.Bitmap;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Bitmap2JpegBytes.java */
/* loaded from: classes.dex */
public class i implements f0.a0<b, f0.b0<byte[]>> {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Bitmap2JpegBytes.java */
    /* loaded from: classes.dex */
    public static class a {
        static boolean a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Bitmap2JpegBytes.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static b c(f0.b0<Bitmap> b0Var, int i10) {
            return new x.a(b0Var, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract int a();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract f0.b0<Bitmap> b();
    }

    private static int b(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 34 && a.a(bitmap)) {
            return 4101;
        }
        return 256;
    }

    @Override // f0.a0
    /* renamed from: a */
    public f0.b0<byte[]> apply(b bVar) {
        f0.b0<Bitmap> b10 = bVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b10.c().compress(Bitmap.CompressFormat.JPEG, bVar.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        y.g d10 = b10.d();
        Objects.requireNonNull(d10);
        return f0.b0.m(byteArray, d10, b(b10.c()), b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }
}
