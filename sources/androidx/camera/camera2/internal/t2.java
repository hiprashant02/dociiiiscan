package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.core.impl.n;
import java.util.ArrayList;
import java.util.List;
/* compiled from: CaptureCallbackConverter.java */
/* loaded from: classes.dex */
final class t2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static CameraCaptureSession.CaptureCallback a(androidx.camera.core.impl.m mVar) {
        if (mVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(mVar, arrayList);
        if (arrayList.size() == 1) {
            return (CameraCaptureSession.CaptureCallback) arrayList.get(0);
        }
        return t0.a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(androidx.camera.core.impl.m mVar, List<CameraCaptureSession.CaptureCallback> list) {
        if (mVar instanceof n.a) {
            for (androidx.camera.core.impl.m mVar2 : ((n.a) mVar).f()) {
                b(mVar2, list);
            }
        } else if (mVar instanceof s2) {
            list.add(((s2) mVar).g());
        } else {
            list.add(new r2(mVar));
        }
    }
}
