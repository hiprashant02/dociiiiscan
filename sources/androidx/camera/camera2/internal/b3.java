package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.q4;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CaptureSessionInterface.java */
/* loaded from: classes.dex */
public interface b3 {
    com.google.common.util.concurrent.f<Void> a(SessionConfig sessionConfig, CameraDevice cameraDevice, q4.a aVar);

    void b(List<androidx.camera.core.impl.g0> list);

    boolean c();

    void close();

    void d();

    com.google.common.util.concurrent.f<Void> e(boolean z10);

    List<androidx.camera.core.impl.g0> f();

    SessionConfig g();

    void h(SessionConfig sessionConfig);

    void i(Map<DeferrableSurface, Long> map);
}
