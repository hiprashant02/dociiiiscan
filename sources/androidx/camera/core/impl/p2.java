package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g0;
/* compiled from: UseCaseConfig.java */
/* loaded from: classes.dex */
public interface p2<T extends UseCase> extends a0.k<T>, w0 {
    public static final Config.a<Integer> B;
    public static final Config.a<Range<Integer>> C;
    public static final Config.a<Boolean> D;
    public static final Config.a<Boolean> E;
    public static final Config.a<UseCaseConfigFactory.CaptureType> F;
    public static final Config.a<Integer> G;
    public static final Config.a<Integer> H;

    /* renamed from: x  reason: collision with root package name */
    public static final Config.a<SessionConfig> f3018x = Config.a.a("camerax.core.useCase.defaultSessionConfig", SessionConfig.class);

    /* renamed from: y  reason: collision with root package name */
    public static final Config.a<g0> f3019y = Config.a.a("camerax.core.useCase.defaultCaptureConfig", g0.class);

    /* renamed from: z  reason: collision with root package name */
    public static final Config.a<SessionConfig.e> f3020z = Config.a.a("camerax.core.useCase.sessionConfigUnpacker", SessionConfig.e.class);
    public static final Config.a<g0.b> A = Config.a.a("camerax.core.useCase.captureConfigUnpacker", g0.b.class);

    /* compiled from: UseCaseConfig.java */
    /* loaded from: classes.dex */
    public interface a<T extends UseCase, C extends p2<T>, B> extends androidx.camera.core.c0<T> {
        C d();
    }

    static {
        Class cls = Integer.TYPE;
        B = Config.a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        C = Config.a.a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        D = Config.a.a("camerax.core.useCase.zslDisabled", cls2);
        E = Config.a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        F = Config.a.a("camerax.core.useCase.captureType", UseCaseConfigFactory.CaptureType.class);
        G = Config.a.a("camerax.core.useCase.previewStabilizationMode", cls);
        H = Config.a.a("camerax.core.useCase.videoStabilizationMode", cls);
    }

    default int B(int i10) {
        return ((Integer) g(B, Integer.valueOf(i10))).intValue();
    }

    default int D() {
        return ((Integer) g(G, 0)).intValue();
    }

    default SessionConfig J() {
        return (SessionConfig) a(f3018x);
    }

    default boolean K(boolean z10) {
        return ((Boolean) g(D, Boolean.valueOf(z10))).booleanValue();
    }

    default UseCaseConfigFactory.CaptureType N() {
        return (UseCaseConfigFactory.CaptureType) a(F);
    }

    default boolean T(boolean z10) {
        return ((Boolean) g(E, Boolean.valueOf(z10))).booleanValue();
    }

    default SessionConfig.e V(SessionConfig.e eVar) {
        return (SessionConfig.e) g(f3020z, eVar);
    }

    default SessionConfig o(SessionConfig sessionConfig) {
        return (SessionConfig) g(f3018x, sessionConfig);
    }

    default g0.b q(g0.b bVar) {
        return (g0.b) g(A, bVar);
    }

    default g0 s(g0 g0Var) {
        return (g0) g(f3019y, g0Var);
    }

    default int x() {
        return ((Integer) g(H, 0)).intValue();
    }

    default Range<Integer> y(Range<Integer> range) {
        return (Range) g(C, range);
    }
}
