package x;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.f2;
import androidx.camera.core.i1;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.k1;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.nio.ByteBuffer;
/* compiled from: Image2Bitmap.java */
/* loaded from: classes.dex */
public class w implements f0.a0<f0.b0<i1>, Bitmap> {
    @Override // f0.a0
    /* renamed from: a */
    public Bitmap apply(f0.b0<i1> b0Var) {
        String str;
        f2 f2Var;
        Bitmap l10;
        boolean z10;
        int width;
        int height;
        f2 f2Var2 = null;
        try {
            try {
                if (b0Var.e() == 35) {
                    i1 c10 = b0Var.c();
                    if (b0Var.f() % SubsamplingScaleImageView.ORIENTATION_180 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        width = c10.getHeight();
                    } else {
                        width = c10.getWidth();
                    }
                    if (z10) {
                        height = c10.getWidth();
                    } else {
                        height = c10.getHeight();
                    }
                    f2Var = new f2(k1.a(width, height, 1, 2));
                    try {
                        i1 g10 = ImageProcessingUtil.g(c10, f2Var, ByteBuffer.allocateDirect(c10.getWidth() * c10.getHeight() * 4), b0Var.f(), false);
                        c10.close();
                        if (g10 != null) {
                            l10 = ImageUtil.b(g10);
                            g10.close();
                        } else {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        if (b0Var.e() == 35) {
                            str = "YUV";
                        } else {
                            str = "JPEG";
                        }
                        throw new ImageCaptureException(0, "Can't convert " + str + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        f2Var2 = f2Var;
                        if (f2Var2 != null) {
                            f2Var2.close();
                        }
                        throw th;
                    }
                } else if (b0Var.e() == 256) {
                    i1 c11 = b0Var.c();
                    Bitmap b10 = ImageUtil.b(c11);
                    c11.close();
                    f2Var = null;
                    l10 = ImageUtil.l(b10, b0Var.f());
                } else {
                    throw new IllegalArgumentException("Invalid postview image format : " + b0Var.e());
                }
                if (f2Var != null) {
                    f2Var.close();
                }
                return l10;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
