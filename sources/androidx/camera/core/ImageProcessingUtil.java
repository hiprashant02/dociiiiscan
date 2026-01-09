package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.f0;
import java.nio.ByteBuffer;
import java.util.Locale;
/* loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* renamed from: a  reason: collision with root package name */
    private static int f2681a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum Result {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static boolean c(i1 i1Var) {
        if (!l(i1Var)) {
            n1.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        } else if (d(i1Var) == Result.ERROR_CONVERSION) {
            n1.c("ImageProcessingUtil", "One pixel shift for YUV failure");
            return false;
        } else {
            return true;
        }
    }

    private static Result d(i1 i1Var) {
        int width = i1Var.getWidth();
        int height = i1Var.getHeight();
        int A = i1Var.j0()[0].A();
        int A2 = i1Var.j0()[1].A();
        int A3 = i1Var.j0()[2].A();
        int B = i1Var.j0()[0].B();
        int B2 = i1Var.j0()[1].B();
        if (nativeShiftPixel(i1Var.j0()[0].z(), A, i1Var.j0()[1].z(), A2, i1Var.j0()[2].z(), A3, B, B2, width, height, B, B2, B2) != 0) {
            return Result.ERROR_CONVERSION;
        }
        return Result.SUCCESS;
    }

    public static i1 e(androidx.camera.core.impl.y0 y0Var, byte[] bArr) {
        boolean z10;
        if (y0Var.d() == 256) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.a(z10);
        androidx.core.util.i.g(bArr);
        Surface a10 = y0Var.a();
        androidx.core.util.i.g(a10);
        if (nativeWriteJpegToSurface(bArr, a10) != 0) {
            n1.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        i1 c10 = y0Var.c();
        if (c10 == null) {
            n1.c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return c10;
    }

    public static Bitmap f(i1 i1Var) {
        if (i1Var.getFormat() == 35) {
            int width = i1Var.getWidth();
            int height = i1Var.getHeight();
            int A = i1Var.j0()[0].A();
            int A2 = i1Var.j0()[1].A();
            int A3 = i1Var.j0()[2].A();
            int B = i1Var.j0()[0].B();
            int B2 = i1Var.j0()[1].B();
            Bitmap createBitmap = Bitmap.createBitmap(i1Var.getWidth(), i1Var.getHeight(), Bitmap.Config.ARGB_8888);
            if (nativeConvertAndroid420ToBitmap(i1Var.j0()[0].z(), A, i1Var.j0()[1].z(), A2, i1Var.j0()[2].z(), A3, B, B2, createBitmap, createBitmap.getRowBytes(), width, height) == 0) {
                return createBitmap;
            }
            throw new UnsupportedOperationException("YUV to RGB conversion failed");
        }
        throw new IllegalArgumentException("Input image format must be YUV_420_888");
    }

    public static i1 g(final i1 i1Var, androidx.camera.core.impl.y0 y0Var, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!l(i1Var)) {
            n1.c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!k(i10)) {
            n1.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        } else if (h(i1Var, y0Var.a(), byteBuffer, i10, z10) == Result.ERROR_CONVERSION) {
            n1.c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        } else {
            if (Log.isLoggable("MH", 3)) {
                n1.a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Integer.valueOf(f2681a)));
                f2681a++;
            }
            final i1 c10 = y0Var.c();
            if (c10 == null) {
                n1.c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
                return null;
            }
            h2 h2Var = new h2(c10);
            h2Var.b(new f0.a() { // from class: androidx.camera.core.f1
                @Override // androidx.camera.core.f0.a
                public final void b(i1 i1Var2) {
                    ImageProcessingUtil.m(i1.this, i1Var, i1Var2);
                }
            });
            return h2Var;
        }
    }

    private static Result h(i1 i1Var, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int width = i1Var.getWidth();
        int height = i1Var.getHeight();
        int A = i1Var.j0()[0].A();
        int A2 = i1Var.j0()[1].A();
        int A3 = i1Var.j0()[2].A();
        int B = i1Var.j0()[0].B();
        int B2 = i1Var.j0()[1].B();
        if (z10) {
            i11 = B;
        } else {
            i11 = 0;
        }
        if (z10) {
            i12 = B2;
        } else {
            i12 = 0;
        }
        if (z10) {
            i13 = B2;
        } else {
            i13 = 0;
        }
        if (nativeConvertAndroid420ToABGR(i1Var.j0()[0].z(), A, i1Var.j0()[1].z(), A2, i1Var.j0()[2].z(), A3, B, B2, surface, byteBuffer, width, height, i11, i12, i13, i10) != 0) {
            return Result.ERROR_CONVERSION;
        }
        return Result.SUCCESS;
    }

    public static void i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void j(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    private static boolean k(int i10) {
        if (i10 != 0 && i10 != 90 && i10 != 180 && i10 != 270) {
            return false;
        }
        return true;
    }

    private static boolean l(i1 i1Var) {
        if (i1Var.getFormat() == 35 && i1Var.j0().length == 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(i1 i1Var, i1 i1Var2, i1 i1Var3) {
        if (i1Var != null && i1Var2 != null) {
            i1Var2.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(i1 i1Var, i1 i1Var2, i1 i1Var3) {
        if (i1Var != null && i1Var2 != null) {
            i1Var2.close();
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static i1 o(final i1 i1Var, androidx.camera.core.impl.y0 y0Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        Result result;
        if (!l(i1Var)) {
            n1.c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        } else if (!k(i10)) {
            n1.c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        } else {
            Result result2 = Result.ERROR_CONVERSION;
            if (i10 > 0) {
                result = p(i1Var, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
            } else {
                result = result2;
            }
            if (result == result2) {
                n1.c("ImageProcessingUtil", "rotate YUV failure");
                return null;
            }
            final i1 c10 = y0Var.c();
            if (c10 == null) {
                n1.c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                return null;
            }
            h2 h2Var = new h2(c10);
            h2Var.b(new f0.a() { // from class: androidx.camera.core.g1
                @Override // androidx.camera.core.f0.a
                public final void b(i1 i1Var2) {
                    ImageProcessingUtil.n(i1.this, i1Var, i1Var2);
                }
            });
            return h2Var;
        }
    }

    private static Result p(i1 i1Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = i1Var.getWidth();
        int height = i1Var.getHeight();
        int A = i1Var.j0()[0].A();
        int A2 = i1Var.j0()[1].A();
        int A3 = i1Var.j0()[2].A();
        int B = i1Var.j0()[1].B();
        Image b10 = b0.a.b(imageWriter);
        if (b10 == null) {
            return Result.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(i1Var.j0()[0].z(), A, i1Var.j0()[1].z(), A2, i1Var.j0()[2].z(), A3, B, b10.getPlanes()[0].getBuffer(), b10.getPlanes()[0].getRowStride(), b10.getPlanes()[0].getPixelStride(), b10.getPlanes()[1].getBuffer(), b10.getPlanes()[1].getRowStride(), b10.getPlanes()[1].getPixelStride(), b10.getPlanes()[2].getBuffer(), b10.getPlanes()[2].getRowStride(), b10.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return Result.ERROR_CONVERSION;
        }
        b0.a.d(imageWriter, b10);
        return Result.SUCCESS;
    }

    public static boolean q(Surface surface, byte[] bArr) {
        androidx.core.util.i.g(bArr);
        androidx.core.util.i.g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            n1.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return false;
        }
        return true;
    }
}
