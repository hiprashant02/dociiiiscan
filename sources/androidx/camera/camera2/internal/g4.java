package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MeteringRepeatingSession.java */
/* loaded from: classes.dex */
public class g4 {

    /* renamed from: a  reason: collision with root package name */
    private DeferrableSurface f2282a;

    /* renamed from: b  reason: collision with root package name */
    private SessionConfig f2283b;

    /* renamed from: d  reason: collision with root package name */
    private final Size f2285d;

    /* renamed from: f  reason: collision with root package name */
    private final c f2287f;

    /* renamed from: e  reason: collision with root package name */
    private final t.x f2286e = new t.x();

    /* renamed from: g  reason: collision with root package name */
    private SessionConfig.c f2288g = null;

    /* renamed from: c  reason: collision with root package name */
    private final b f2284c = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MeteringRepeatingSession.java */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Surface f2289a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f2290b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f2289a = surface;
            this.f2290b = surfaceTexture;
        }

        @Override // z.c
        public void a(Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
            this.f2289a.release();
            this.f2290b.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MeteringRepeatingSession.java */
    /* loaded from: classes.dex */
    public static class b implements androidx.camera.core.impl.p2<UseCase> {
        private final Config I;

        b() {
            androidx.camera.core.impl.h1 c02 = androidx.camera.core.impl.h1.c0();
            c02.r(androidx.camera.core.impl.p2.f3020z, new i2());
            c02.r(androidx.camera.core.impl.w0.f3122l, 34);
            Y(c02);
            this.I = c02;
        }

        private void Y(androidx.camera.core.impl.h1 h1Var) {
            h1Var.r(a0.k.f35c, g4.class);
            h1Var.r(a0.k.f34b, g4.class.getCanonicalName() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID());
        }

        @Override // androidx.camera.core.impl.p2
        public UseCaseConfigFactory.CaptureType N() {
            return UseCaseConfigFactory.CaptureType.METERING_REPEATING;
        }

        @Override // androidx.camera.core.impl.w1
        public Config m() {
            return this.I;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MeteringRepeatingSession.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g4(q.c0 c0Var, g3 g3Var, c cVar) {
        this.f2287f = cVar;
        Size g10 = g(c0Var, g3Var);
        this.f2285d = g10;
        androidx.camera.core.n1.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + g10);
        this.f2283b = d();
    }

    private Size g(q.c0 c0Var, g3 g3Var) {
        Size[] c10 = c0Var.b().c(34);
        if (c10 == null) {
            androidx.camera.core.n1.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] a10 = this.f2286e.a(c10);
        List asList = Arrays.asList(a10);
        Collections.sort(asList, new Comparator() { // from class: androidx.camera.camera2.internal.f4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int k10;
                k10 = g4.k((Size) obj, (Size) obj2);
                return k10;
            }
        });
        Size f10 = g3Var.f();
        long min = Math.min(f10.getWidth() * f10.getHeight(), 307200L);
        int length = a10.length;
        Size size = null;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Size size2 = a10[i10];
            int i11 = ((size2.getWidth() * size2.getHeight()) > min ? 1 : ((size2.getWidth() * size2.getHeight()) == min ? 0 : -1));
            if (i11 == 0) {
                return size2;
            }
            if (i11 > 0) {
                if (size != null) {
                    return size;
                }
            } else {
                i10++;
                size = size2;
            }
        }
        return (Size) asList.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.f2283b = d();
        c cVar = this.f2287f;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int k(Size size, Size size2) {
        return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        androidx.camera.core.n1.a("MeteringRepeating", "MeteringRepeating clear!");
        DeferrableSurface deferrableSurface = this.f2282a;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        this.f2282a = null;
    }

    SessionConfig d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f2285d.getWidth(), this.f2285d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        SessionConfig.b p10 = SessionConfig.b.p(this.f2284c, this.f2285d);
        p10.x(1);
        androidx.camera.core.impl.z0 z0Var = new androidx.camera.core.impl.z0(surface);
        this.f2282a = z0Var;
        z.n.j(z0Var.k(), new a(surface, surfaceTexture), androidx.camera.core.impl.utils.executor.a.a());
        p10.l(this.f2282a);
        SessionConfig.c cVar = this.f2288g;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new SessionConfig.d() { // from class: androidx.camera.camera2.internal.e4
            @Override // androidx.camera.core.impl.SessionConfig.d
            public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                g4.this.j(sessionConfig, sessionError);
            }
        });
        this.f2288g = cVar2;
        p10.r(cVar2);
        return p10.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Size e() {
        return this.f2285d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String f() {
        return "MeteringRepeating";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SessionConfig h() {
        return this.f2283b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.camera.core.impl.p2<?> i() {
        return this.f2284c;
    }
}
