package androidx.camera.core.impl;

import android.util.Size;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: CameraInfoInternal.java */
/* loaded from: classes.dex */
public interface w extends androidx.camera.core.s {
    String b();

    void c(Executor executor, m mVar);

    List<Size> e(int i10);

    v1 f();

    List<Size> g(int i10);

    void h(m mVar);

    default w i() {
        return this;
    }
}
