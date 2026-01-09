package androidx.camera.core;

import android.os.Handler;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
/* compiled from: CameraXConfig.java */
/* loaded from: classes.dex */
public final class y implements a0.k<CameraX> {
    static final Config.a<v.a> J = Config.a.a("camerax.core.appConfig.cameraFactoryProvider", v.a.class);
    static final Config.a<u.a> K = Config.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", u.a.class);
    static final Config.a<UseCaseConfigFactory.b> L = Config.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", UseCaseConfigFactory.b.class);
    static final Config.a<Executor> M = Config.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final Config.a<Handler> N = Config.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final Config.a<Integer> O = Config.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    static final Config.a<u> P = Config.a.a("camerax.core.appConfig.availableCamerasLimiter", u.class);
    static final Config.a<Long> Q = Config.a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);
    static final Config.a<c2> R = Config.a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", c2.class);
    static final Config.a<androidx.camera.core.impl.r1> S = Config.a.a("camerax.core.appConfig.quirksSettings", androidx.camera.core.impl.r1.class);
    private final androidx.camera.core.impl.m1 I;

    /* compiled from: CameraXConfig.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.camera.core.impl.h1 f3404a;

        public a() {
            this(androidx.camera.core.impl.h1.c0());
        }

        private androidx.camera.core.impl.g1 b() {
            return this.f3404a;
        }

        public y a() {
            return new y(androidx.camera.core.impl.m1.a0(this.f3404a));
        }

        public a c(v.a aVar) {
            b().r(y.J, aVar);
            return this;
        }

        public a d(u.a aVar) {
            b().r(y.K, aVar);
            return this;
        }

        public a e(Class<CameraX> cls) {
            b().r(a0.k.f35c, cls);
            if (b().g(a0.k.f34b, null) == null) {
                f(cls.getCanonicalName() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID());
            }
            return this;
        }

        public a f(String str) {
            b().r(a0.k.f34b, str);
            return this;
        }

        public a g(UseCaseConfigFactory.b bVar) {
            b().r(y.L, bVar);
            return this;
        }

        private a(androidx.camera.core.impl.h1 h1Var) {
            this.f3404a = h1Var;
            Class cls = (Class) h1Var.g(a0.k.f35c, null);
            if (cls != null && !cls.equals(CameraX.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            e(CameraX.class);
        }
    }

    /* compiled from: CameraXConfig.java */
    /* loaded from: classes.dex */
    public interface b {
        y getCameraXConfig();
    }

    y(androidx.camera.core.impl.m1 m1Var) {
        this.I = m1Var;
    }

    public u Y(u uVar) {
        return (u) this.I.g(P, uVar);
    }

    public Executor Z(Executor executor) {
        return (Executor) this.I.g(M, executor);
    }

    public v.a a0(v.a aVar) {
        return (v.a) this.I.g(J, aVar);
    }

    public long b0() {
        return ((Long) this.I.g(Q, -1L)).longValue();
    }

    public c2 c0() {
        c2 c2Var = (c2) this.I.g(R, c2.f2728b);
        Objects.requireNonNull(c2Var);
        return c2Var;
    }

    public u.a d0(u.a aVar) {
        return (u.a) this.I.g(K, aVar);
    }

    public androidx.camera.core.impl.r1 e0() {
        return (androidx.camera.core.impl.r1) this.I.g(S, null);
    }

    public Handler f0(Handler handler) {
        return (Handler) this.I.g(N, handler);
    }

    public UseCaseConfigFactory.b g0(UseCaseConfigFactory.b bVar) {
        return (UseCaseConfigFactory.b) this.I.g(L, bVar);
    }

    @Override // androidx.camera.core.impl.w1
    public Config m() {
        return this.I;
    }
}
