package q;

import android.hardware.camera2.CameraCharacteristics;
import q.c0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraCharacteristicsBaseImpl.java */
/* loaded from: classes.dex */
public class b0 implements c0.a {

    /* renamed from: a  reason: collision with root package name */
    protected final CameraCharacteristics f50624a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(CameraCharacteristics cameraCharacteristics) {
        this.f50624a = cameraCharacteristics;
    }

    @Override // q.c0.a
    public <T> T a(CameraCharacteristics.Key<T> key) {
        return (T) this.f50624a.get(key);
    }
}
