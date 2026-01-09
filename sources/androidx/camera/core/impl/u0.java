package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import androidx.camera.core.o0;
/* compiled from: ImageAnalysisConfig.java */
/* loaded from: classes.dex */
public final class u0 implements p2<androidx.camera.core.o0>, x0, a0.l {
    public static final Config.a<Integer> J = Config.a.a("camerax.core.imageAnalysis.backpressureStrategy", o0.b.class);
    public static final Config.a<Integer> K = Config.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);
    public static final Config.a<androidx.camera.core.j1> L = Config.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", androidx.camera.core.j1.class);
    public static final Config.a<Integer> M = Config.a.a("camerax.core.imageAnalysis.outputImageFormat", o0.e.class);
    public static final Config.a<Boolean> N = Config.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);
    public static final Config.a<Boolean> O = Config.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);
    private final m1 I;

    public u0(m1 m1Var) {
        this.I = m1Var;
    }

    public int Y(int i10) {
        return ((Integer) g(J, Integer.valueOf(i10))).intValue();
    }

    public int Z(int i10) {
        return ((Integer) g(K, Integer.valueOf(i10))).intValue();
    }

    public androidx.camera.core.j1 a0() {
        return (androidx.camera.core.j1) g(L, null);
    }

    public Boolean b0(Boolean bool) {
        return (Boolean) g(N, bool);
    }

    public int c0(int i10) {
        return ((Integer) g(M, Integer.valueOf(i10))).intValue();
    }

    public Boolean d0(Boolean bool) {
        return (Boolean) g(O, bool);
    }

    @Override // androidx.camera.core.impl.w1
    public Config m() {
        return this.I;
    }

    @Override // androidx.camera.core.impl.w0
    public int n() {
        return 35;
    }
}
