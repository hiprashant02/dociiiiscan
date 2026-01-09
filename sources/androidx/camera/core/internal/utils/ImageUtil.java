package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.i1;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.c;
import androidx.camera.core.n1;
import androidx.core.util.i;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public final class ImageUtil {

    /* loaded from: classes.dex */
    public static final class CodecFailedException extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private final FailureType f3181a;

        /* loaded from: classes.dex */
        public enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(String str, FailureType failureType) {
            super(str);
            this.f3181a = failureType;
        }
    }

    public static Rect a(Size size, Rational rational) {
        int i10;
        if (!i(rational)) {
            n1.l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = width;
        float f11 = height;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f10 / f11) {
            int round = Math.round((f10 / numerator) * denominator);
            i10 = (height - round) / 2;
            height = round;
        } else {
            int round2 = Math.round((f11 / denominator) * numerator);
            int i12 = (width - round2) / 2;
            width = round2;
            i10 = 0;
            i11 = i12;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    public static Bitmap b(i1 i1Var) {
        int format = i1Var.getFormat();
        if (format != 1) {
            if (format != 35) {
                if (format != 256 && format != 4101) {
                    throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + i1Var.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
                }
                return c(i1Var);
            }
            return ImageProcessingUtil.f(i1Var);
        }
        return e(i1Var);
    }

    private static Bitmap c(i1 i1Var) {
        byte[] k10 = k(i1Var);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(k10, 0, k10.length, null);
        if (decodeByteArray != null) {
            return decodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    public static Bitmap d(i1.a[] aVarArr, int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (aVarArr.length == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "Expect a single plane");
        if (aVarArr[0].B() == 4) {
            z11 = true;
        } else {
            z11 = false;
        }
        i.b(z11, "Expect pixelStride=4");
        if (aVarArr[0].A() != i10 * 4) {
            z12 = false;
        }
        i.b(z12, "Expect rowStride=width*4");
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].z().rewind();
        ImageProcessingUtil.j(createBitmap, aVarArr[0].z(), aVarArr[0].A());
        return createBitmap;
    }

    private static Bitmap e(i1 i1Var) {
        Bitmap createBitmap = Bitmap.createBitmap(i1Var.getWidth(), i1Var.getHeight(), Bitmap.Config.ARGB_8888);
        i1Var.j0()[0].z().rewind();
        ImageProcessingUtil.j(createBitmap, i1Var.j0()[0].z(), i1Var.j0()[0].A());
        return createBitmap;
    }

    public static ByteBuffer f(Bitmap bitmap) {
        boolean z10;
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.i(bitmap, allocateDirect, bitmap.getRowBytes());
        allocateDirect.rewind();
        return allocateDirect;
    }

    public static Rational g(int i10, Rational rational) {
        if (i10 != 90 && i10 != 270) {
            return new Rational(rational.getNumerator(), rational.getDenominator());
        }
        return h(rational);
    }

    private static Rational h(Rational rational) {
        if (rational == null) {
            return rational;
        }
        return new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean i(Rational rational) {
        if (rational != null && rational.floatValue() > 0.0f && !rational.isNaN()) {
            return true;
        }
        return false;
    }

    public static boolean j(int i10) {
        if (i10 != 256 && i10 != 4101) {
            return false;
        }
        return true;
    }

    public static byte[] k(i1 i1Var) {
        if (j(i1Var.getFormat())) {
            ByteBuffer z10 = i1Var.j0()[0].z();
            byte[] bArr = new byte[z10.capacity()];
            z10.rewind();
            z10.get(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + i1Var.getFormat());
    }

    public static Bitmap l(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static byte[] m(i1 i1Var, Rect rect, int i10, int i11) {
        if (i1Var.getFormat() == 35) {
            YuvImage yuvImage = new YuvImage(n(i1Var), 17, i1Var.getWidth(), i1Var.getHeight(), null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            c cVar = new c(byteArrayOutputStream, ExifData.b(i1Var, i11));
            if (rect == null) {
                rect = new Rect(0, 0, i1Var.getWidth(), i1Var.getHeight());
            }
            if (yuvImage.compressToJpeg(rect, i10, cVar)) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.FailureType.ENCODE_FAILED);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + i1Var.getFormat());
    }

    public static byte[] n(i1 i1Var) {
        i1.a aVar = i1Var.j0()[0];
        i1.a aVar2 = i1Var.j0()[1];
        i1.a aVar3 = i1Var.j0()[2];
        ByteBuffer z10 = aVar.z();
        ByteBuffer z11 = aVar2.z();
        ByteBuffer z12 = aVar3.z();
        z10.rewind();
        z11.rewind();
        z12.rewind();
        int remaining = z10.remaining();
        byte[] bArr = new byte[((i1Var.getWidth() * i1Var.getHeight()) / 2) + remaining];
        int i10 = 0;
        for (int i11 = 0; i11 < i1Var.getHeight(); i11++) {
            z10.get(bArr, i10, i1Var.getWidth());
            i10 += i1Var.getWidth();
            z10.position(Math.min(remaining, (z10.position() - i1Var.getWidth()) + aVar.A()));
        }
        int height = i1Var.getHeight() / 2;
        int width = i1Var.getWidth() / 2;
        int A = aVar3.A();
        int A2 = aVar2.A();
        int B = aVar3.B();
        int B2 = aVar2.B();
        byte[] bArr2 = new byte[A];
        byte[] bArr3 = new byte[A2];
        for (int i12 = 0; i12 < height; i12++) {
            z12.get(bArr2, 0, Math.min(A, z12.remaining()));
            z11.get(bArr3, 0, Math.min(A2, z11.remaining()));
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < width; i15++) {
                int i16 = i10 + 1;
                bArr[i10] = bArr2[i13];
                i10 = i16 + 1;
                bArr[i16] = bArr3[i14];
                i13 += B;
                i14 += B2;
            }
        }
        return bArr;
    }
}
