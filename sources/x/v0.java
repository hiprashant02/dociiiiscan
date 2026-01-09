package x;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d1;
import androidx.camera.core.i1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TakePictureCallback.java */
/* loaded from: classes.dex */
public interface v0 {
    void a();

    void b(Bitmap bitmap);

    void c(d1.h hVar);

    void d(ImageCaptureException imageCaptureException);

    void e(i1 i1Var);

    void f(ImageCaptureException imageCaptureException);

    void g();

    boolean isAborted();

    void onCaptureProcessProgressed(int i10);
}
