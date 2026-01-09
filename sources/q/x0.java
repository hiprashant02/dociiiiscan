package q;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraManagerCompatApi30Impl.java */
/* loaded from: classes.dex */
public class x0 extends v0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public x0(Context context) {
        super(context);
    }

    @Override // q.y0, q.r0.b
    public Set<Set<String>> c() {
        Set<Set<String>> concurrentCameraIds;
        try {
            concurrentCameraIds = this.f50705a.getConcurrentCameraIds();
            return concurrentCameraIds;
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.e(e10);
        }
    }
}
