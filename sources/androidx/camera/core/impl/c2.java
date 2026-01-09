package androidx.camera.core.impl;

import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: SessionProcessor.java */
/* loaded from: classes.dex */
public interface c2 {
    void a(x1 x1Var);

    void b();

    int c(i2 i2Var, a aVar);

    default int d(Config config, i2 i2Var, a aVar) {
        return -1;
    }

    void e();

    void f();

    default Set<Integer> g() {
        return Collections.emptySet();
    }

    int h(boolean z10, i2 i2Var, a aVar);

    default Map<Integer, List<Size>> i(Size size) {
        return Collections.emptyMap();
    }

    void j(Config config);

    SessionConfig k(androidx.camera.core.s sVar, o1 o1Var);

    /* compiled from: SessionProcessor.java */
    /* loaded from: classes.dex */
    public interface a {
        default void a(int i10) {
        }

        default void b(int i10) {
        }

        default void d(int i10) {
        }

        default void onCaptureProcessProgressed(int i10) {
        }

        default void onCaptureSequenceAborted(int i10) {
        }

        default void c(int i10, long j10) {
        }

        default void e(long j10, int i10, o oVar) {
        }
    }
}
