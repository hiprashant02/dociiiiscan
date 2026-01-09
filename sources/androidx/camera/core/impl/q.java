package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
/* compiled from: CameraConfig.java */
/* loaded from: classes.dex */
public interface q extends w1 {

    /* renamed from: e  reason: collision with root package name */
    public static final Config.a<UseCaseConfigFactory> f3021e = Config.a.a("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);

    /* renamed from: f  reason: collision with root package name */
    public static final Config.a<t0> f3022f = Config.a.a("camerax.core.camera.compatibilityId", t0.class);

    /* renamed from: g  reason: collision with root package name */
    public static final Config.a<Integer> f3023g = Config.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* renamed from: h  reason: collision with root package name */
    public static final Config.a<c2> f3024h = Config.a.a("camerax.core.camera.SessionProcessor", c2.class);

    /* renamed from: i  reason: collision with root package name */
    public static final Config.a<Boolean> f3025i = Config.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* renamed from: j  reason: collision with root package name */
    public static final Config.a<Boolean> f3026j = Config.a.a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* renamed from: k  reason: collision with root package name */
    public static final Config.a<Boolean> f3027k = Config.a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    default boolean L() {
        return ((Boolean) g(f3026j, Boolean.FALSE)).booleanValue();
    }

    t0 R();

    default boolean S() {
        return ((Boolean) g(f3027k, Boolean.FALSE)).booleanValue();
    }

    default c2 X(c2 c2Var) {
        return (c2) g(f3024h, c2Var);
    }

    default UseCaseConfigFactory j() {
        return (UseCaseConfigFactory) g(f3021e, UseCaseConfigFactory.f2866a);
    }

    default int v() {
        return ((Integer) g(f3023g, 0)).intValue();
    }
}
