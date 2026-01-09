package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class SessionConfig {

    /* renamed from: j  reason: collision with root package name */
    private static final List<Integer> f2841j = Arrays.asList(1, 5, 3);

    /* renamed from: a  reason: collision with root package name */
    private final List<f> f2842a;

    /* renamed from: b  reason: collision with root package name */
    private final f f2843b;

    /* renamed from: c  reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f2844c;

    /* renamed from: d  reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f2845d;

    /* renamed from: e  reason: collision with root package name */
    private final List<m> f2846e;

    /* renamed from: f  reason: collision with root package name */
    private final d f2847f;

    /* renamed from: g  reason: collision with root package name */
    private final g0 f2848g;

    /* renamed from: h  reason: collision with root package name */
    private final int f2849h;

    /* renamed from: i  reason: collision with root package name */
    private InputConfiguration f2850i;

    /* loaded from: classes.dex */
    public enum SessionError {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: f  reason: collision with root package name */
        d f2856f;

        /* renamed from: g  reason: collision with root package name */
        InputConfiguration f2857g;

        /* renamed from: i  reason: collision with root package name */
        f f2859i;

        /* renamed from: a  reason: collision with root package name */
        final Set<f> f2851a = new LinkedHashSet();

        /* renamed from: b  reason: collision with root package name */
        final g0.a f2852b = new g0.a();

        /* renamed from: c  reason: collision with root package name */
        final List<CameraDevice.StateCallback> f2853c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f2854d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        final List<m> f2855e = new ArrayList();

        /* renamed from: h  reason: collision with root package name */
        int f2858h = 0;

        a() {
        }
    }

    /* loaded from: classes.dex */
    public static class b extends a {
        public static b p(p2<?> p2Var, Size size) {
            e V = p2Var.V(null);
            if (V != null) {
                b bVar = new b();
                V.a(size, p2Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + p2Var.u(p2Var.toString()));
        }

        public b a(Collection<m> collection) {
            for (m mVar : collection) {
                this.f2852b.c(mVar);
                if (!this.f2855e.contains(mVar)) {
                    this.f2855e.add(mVar);
                }
            }
            return this;
        }

        public b b(Collection<CameraDevice.StateCallback> collection) {
            for (CameraDevice.StateCallback stateCallback : collection) {
                f(stateCallback);
            }
            return this;
        }

        public b c(Collection<m> collection) {
            this.f2852b.a(collection);
            return this;
        }

        public b d(List<CameraCaptureSession.StateCallback> list) {
            for (CameraCaptureSession.StateCallback stateCallback : list) {
                k(stateCallback);
            }
            return this;
        }

        public b e(m mVar) {
            this.f2852b.c(mVar);
            if (!this.f2855e.contains(mVar)) {
                this.f2855e.add(mVar);
            }
            return this;
        }

        public b f(CameraDevice.StateCallback stateCallback) {
            if (this.f2853c.contains(stateCallback)) {
                return this;
            }
            this.f2853c.add(stateCallback);
            return this;
        }

        public b g(Config config) {
            this.f2852b.e(config);
            return this;
        }

        public b h(DeferrableSurface deferrableSurface) {
            return i(deferrableSurface, androidx.camera.core.b0.f2715d);
        }

        public b i(DeferrableSurface deferrableSurface, androidx.camera.core.b0 b0Var) {
            this.f2851a.add(f.a(deferrableSurface).b(b0Var).a());
            return this;
        }

        public b j(m mVar) {
            this.f2852b.c(mVar);
            return this;
        }

        public b k(CameraCaptureSession.StateCallback stateCallback) {
            if (this.f2854d.contains(stateCallback)) {
                return this;
            }
            this.f2854d.add(stateCallback);
            return this;
        }

        public b l(DeferrableSurface deferrableSurface) {
            return m(deferrableSurface, androidx.camera.core.b0.f2715d, null, -1);
        }

        public b m(DeferrableSurface deferrableSurface, androidx.camera.core.b0 b0Var, String str, int i10) {
            this.f2851a.add(f.a(deferrableSurface).d(str).b(b0Var).c(i10).a());
            this.f2852b.f(deferrableSurface);
            return this;
        }

        public b n(String str, Object obj) {
            this.f2852b.g(str, obj);
            return this;
        }

        public SessionConfig o() {
            return new SessionConfig(new ArrayList(this.f2851a), new ArrayList(this.f2853c), new ArrayList(this.f2854d), new ArrayList(this.f2855e), this.f2852b.h(), this.f2856f, this.f2857g, this.f2858h, this.f2859i);
        }

        public List<m> q() {
            return Collections.unmodifiableList(this.f2855e);
        }

        public b r(d dVar) {
            this.f2856f = dVar;
            return this;
        }

        public b s(Range<Integer> range) {
            this.f2852b.p(range);
            return this;
        }

        public b t(Config config) {
            this.f2852b.r(config);
            return this;
        }

        public b u(InputConfiguration inputConfiguration) {
            this.f2857g = inputConfiguration;
            return this;
        }

        public b v(DeferrableSurface deferrableSurface) {
            this.f2859i = f.a(deferrableSurface).a();
            return this;
        }

        public b w(int i10) {
            if (i10 != 0) {
                this.f2852b.t(i10);
            }
            return this;
        }

        public b x(int i10) {
            this.f2852b.u(i10);
            return this;
        }

        public b y(int i10) {
            if (i10 != 0) {
                this.f2852b.w(i10);
            }
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements d {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicBoolean f2860a = new AtomicBoolean(false);

        /* renamed from: b  reason: collision with root package name */
        private final d f2861b;

        public c(d dVar) {
            this.f2861b = dVar;
        }

        @Override // androidx.camera.core.impl.SessionConfig.d
        public void a(SessionConfig sessionConfig, SessionError sessionError) {
            if (!this.f2860a.get()) {
                this.f2861b.a(sessionConfig, sessionError);
            }
        }

        public void b() {
            this.f2860a.set(true);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(SessionConfig sessionConfig, SessionError sessionError);
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(Size size, p2<?> p2Var, b bVar);
    }

    /* loaded from: classes.dex */
    public static abstract class f {

        /* loaded from: classes.dex */
        public static abstract class a {
            public abstract f a();

            public abstract a b(androidx.camera.core.b0 b0Var);

            public abstract a c(int i10);

            public abstract a d(String str);

            public abstract a e(List<DeferrableSurface> list);

            public abstract a f(int i10);
        }

        public static a a(DeferrableSurface deferrableSurface) {
            return new h.b().g(deferrableSurface).e(Collections.emptyList()).d(null).c(-1).f(-1).b(androidx.camera.core.b0.f2715d);
        }

        public abstract androidx.camera.core.b0 b();

        public abstract int c();

        public abstract String d();

        public abstract List<DeferrableSurface> e();

        public abstract DeferrableSurface f();

        public abstract int g();
    }

    /* loaded from: classes.dex */
    public static final class g extends a {

        /* renamed from: j  reason: collision with root package name */
        private final d0.f f2862j = new d0.f();

        /* renamed from: k  reason: collision with root package name */
        private boolean f2863k = true;

        /* renamed from: l  reason: collision with root package name */
        private boolean f2864l = false;

        /* renamed from: m  reason: collision with root package name */
        private List<d> f2865m = new ArrayList();

        private List<DeferrableSurface> e() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f2851a) {
                arrayList.add(fVar.f());
                for (DeferrableSurface deferrableSurface : fVar.e()) {
                    arrayList.add(deferrableSurface);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(SessionConfig sessionConfig, SessionError sessionError) {
            for (d dVar : this.f2865m) {
                dVar.a(sessionConfig, sessionError);
            }
        }

        private void h(Range<Integer> range) {
            Range<Integer> range2 = f2.f2931a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f2852b.l().equals(range2)) {
                this.f2852b.p(range);
            } else if (!this.f2852b.l().equals(range)) {
                this.f2863k = false;
                androidx.camera.core.n1.a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        private void i(int i10) {
            if (i10 != 0) {
                this.f2852b.t(i10);
            }
        }

        private void j(int i10) {
            if (i10 != 0) {
                this.f2852b.w(i10);
            }
        }

        public void b(SessionConfig sessionConfig) {
            g0 k10 = sessionConfig.k();
            if (k10.k() != -1) {
                this.f2864l = true;
                this.f2852b.u(SessionConfig.e(k10.k(), this.f2852b.n()));
            }
            h(k10.e());
            i(k10.h());
            j(k10.l());
            this.f2852b.b(sessionConfig.k().j());
            this.f2853c.addAll(sessionConfig.c());
            this.f2854d.addAll(sessionConfig.l());
            this.f2852b.a(sessionConfig.j());
            this.f2855e.addAll(sessionConfig.n());
            if (sessionConfig.d() != null) {
                this.f2865m.add(sessionConfig.d());
            }
            if (sessionConfig.g() != null) {
                this.f2857g = sessionConfig.g();
            }
            this.f2851a.addAll(sessionConfig.h());
            this.f2852b.m().addAll(k10.i());
            if (!e().containsAll(this.f2852b.m())) {
                androidx.camera.core.n1.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f2863k = false;
            }
            if (sessionConfig.m() != this.f2858h && sessionConfig.m() != 0 && this.f2858h != 0) {
                androidx.camera.core.n1.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f2863k = false;
            } else if (sessionConfig.m() != 0) {
                this.f2858h = sessionConfig.m();
            }
            if (sessionConfig.f2843b != null) {
                if (this.f2859i != sessionConfig.f2843b && this.f2859i != null) {
                    androidx.camera.core.n1.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f2863k = false;
                } else {
                    this.f2859i = sessionConfig.f2843b;
                }
            }
            this.f2852b.e(k10.g());
        }

        public SessionConfig c() {
            d dVar;
            if (this.f2863k) {
                ArrayList arrayList = new ArrayList(this.f2851a);
                this.f2862j.d(arrayList);
                if (!this.f2865m.isEmpty()) {
                    dVar = new d() { // from class: androidx.camera.core.impl.b2
                        @Override // androidx.camera.core.impl.SessionConfig.d
                        public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                            SessionConfig.g.this.g(sessionConfig, sessionError);
                        }
                    };
                } else {
                    dVar = null;
                }
                return new SessionConfig(arrayList, new ArrayList(this.f2853c), new ArrayList(this.f2854d), new ArrayList(this.f2855e), this.f2852b.h(), dVar, this.f2857g, this.f2858h, this.f2859i);
            }
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }

        public void d() {
            this.f2851a.clear();
            this.f2852b.i();
        }

        public boolean f() {
            if (this.f2864l && this.f2863k) {
                return true;
            }
            return false;
        }
    }

    SessionConfig(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<m> list4, g0 g0Var, d dVar, InputConfiguration inputConfiguration, int i10, f fVar) {
        this.f2842a = list;
        this.f2844c = Collections.unmodifiableList(list2);
        this.f2845d = Collections.unmodifiableList(list3);
        this.f2846e = Collections.unmodifiableList(list4);
        this.f2847f = dVar;
        this.f2848g = g0Var;
        this.f2850i = inputConfiguration;
        this.f2849h = i10;
        this.f2843b = fVar;
    }

    public static SessionConfig b() {
        return new SessionConfig(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new g0.a().h(), null, null, 0, null);
    }

    public static int e(int i10, int i11) {
        List<Integer> list = f2841j;
        if (list.indexOf(Integer.valueOf(i10)) < list.indexOf(Integer.valueOf(i11))) {
            return i11;
        }
        return i10;
    }

    public List<CameraDevice.StateCallback> c() {
        return this.f2844c;
    }

    public d d() {
        return this.f2847f;
    }

    public Config f() {
        return this.f2848g.g();
    }

    public InputConfiguration g() {
        return this.f2850i;
    }

    public List<f> h() {
        return this.f2842a;
    }

    public f i() {
        return this.f2843b;
    }

    public List<m> j() {
        return this.f2848g.c();
    }

    public g0 k() {
        return this.f2848g;
    }

    public List<CameraCaptureSession.StateCallback> l() {
        return this.f2845d;
    }

    public int m() {
        return this.f2849h;
    }

    public List<m> n() {
        return this.f2846e;
    }

    public List<DeferrableSurface> o() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f2842a) {
            arrayList.add(fVar.f());
            for (DeferrableSurface deferrableSurface : fVar.e()) {
                arrayList.add(deferrableSurface);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int p() {
        return this.f2848g.k();
    }
}
