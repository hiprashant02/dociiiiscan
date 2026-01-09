package androidx.camera.core.impl;

import androidx.camera.core.d1;
import androidx.camera.core.impl.Config;
import java.util.concurrent.Executor;
/* compiled from: ImageCaptureConfig.java */
/* loaded from: classes.dex */
public final class v0 implements p2<androidx.camera.core.d1>, x0, a0.f {
    public static final Config.a<Integer> J;
    public static final Config.a<Integer> K;
    public static final Config.a<f0> L;
    public static final Config.a<Integer> M;
    public static final Config.a<Integer> N;
    public static final Config.a<Integer> O;
    public static final Config.a<androidx.camera.core.j1> P;
    public static final Config.a<Boolean> Q;
    public static final Config.a<Integer> R;
    public static final Config.a<Integer> S;
    public static final Config.a<d1.i> T;
    public static final Config.a<i0.c> U;
    public static final Config.a<Boolean> V;
    private final m1 I;

    static {
        Class cls = Integer.TYPE;
        J = Config.a.a("camerax.core.imageCapture.captureMode", cls);
        K = Config.a.a("camerax.core.imageCapture.flashMode", cls);
        L = Config.a.a("camerax.core.imageCapture.captureBundle", f0.class);
        M = Config.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        N = Config.a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        O = Config.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        P = Config.a.a("camerax.core.imageCapture.imageReaderProxyProvider", androidx.camera.core.j1.class);
        Q = Config.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        R = Config.a.a("camerax.core.imageCapture.flashType", cls);
        S = Config.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        T = Config.a.a("camerax.core.imageCapture.screenFlash", d1.i.class);
        U = Config.a.a("camerax.core.useCase.postviewResolutionSelector", i0.c.class);
        V = Config.a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public v0(m1 m1Var) {
        this.I = m1Var;
    }

    public f0 Y(f0 f0Var) {
        return (f0) g(L, f0Var);
    }

    public int Z() {
        return ((Integer) a(J)).intValue();
    }

    public int a0(int i10) {
        return ((Integer) g(K, Integer.valueOf(i10))).intValue();
    }

    public int b0(int i10) {
        return ((Integer) g(R, Integer.valueOf(i10))).intValue();
    }

    public androidx.camera.core.j1 c0() {
        return (androidx.camera.core.j1) g(P, null);
    }

    public Executor d0(Executor executor) {
        return (Executor) g(a0.f.f18a, executor);
    }

    public int e0() {
        return ((Integer) a(S)).intValue();
    }

    public d1.i f0() {
        return (d1.i) g(T, null);
    }

    public boolean g0() {
        return b(J);
    }

    @Override // androidx.camera.core.impl.w1
    public Config m() {
        return this.I;
    }

    @Override // androidx.camera.core.impl.w0
    public int n() {
        return ((Integer) a(w0.f3122l)).intValue();
    }
}
