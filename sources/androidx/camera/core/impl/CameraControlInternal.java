package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.CameraControl;
import androidx.camera.core.d1;
import androidx.camera.core.impl.SessionConfig;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public interface CameraControlInternal extends CameraControl {

    /* renamed from: a  reason: collision with root package name */
    public static final CameraControlInternal f2821a = new b();

    /* loaded from: classes.dex */
    public static final class CameraControlException extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private CameraCaptureFailure f2822a;

        public CameraControlException(CameraCaptureFailure cameraCaptureFailure) {
            this.f2822a = cameraCaptureFailure;
        }
    }

    /* loaded from: classes.dex */
    class a implements x.k {
        a() {
        }

        @Override // x.k
        public com.google.common.util.concurrent.f<Void> a() {
            return z.n.p(null);
        }

        @Override // x.k
        public com.google.common.util.concurrent.f<Void> b() {
            return z.n.p(null);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a();

        void b(List<g0> list);
    }

    void a(SessionConfig.b bVar);

    com.google.common.util.concurrent.f<List<Void>> b(List<g0> list, int i10, int i11);

    Rect d();

    void e(int i10);

    Config g();

    void i(Config config);

    default com.google.common.util.concurrent.f<x.k> j(int i10, int i11) {
        return z.n.p(new a());
    }

    void l();

    /* loaded from: classes.dex */
    class b implements CameraControlInternal {
        b() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public com.google.common.util.concurrent.f<List<Void>> b(List<g0> list, int i10, int i11) {
            return z.n.p(Collections.emptyList());
        }

        @Override // androidx.camera.core.CameraControl
        public com.google.common.util.concurrent.f<Void> c() {
            return z.n.p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Rect d() {
            return new Rect();
        }

        @Override // androidx.camera.core.CameraControl
        public com.google.common.util.concurrent.f<Void> f(boolean z10) {
            return z.n.p(null);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public Config g() {
            return null;
        }

        @Override // androidx.camera.core.CameraControl
        public com.google.common.util.concurrent.f<androidx.camera.core.e0> h(androidx.camera.core.d0 d0Var) {
            return z.n.p(androidx.camera.core.e0.b());
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void l() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void a(SessionConfig.b bVar) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void e(int i10) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void i(Config config) {
        }
    }

    default void k(d1.i iVar) {
    }
}
