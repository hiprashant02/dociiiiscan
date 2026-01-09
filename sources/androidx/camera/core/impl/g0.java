package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
/* compiled from: CaptureConfig.java */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: i  reason: collision with root package name */
    public static final Config.a<Integer> f2936i = Config.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* renamed from: j  reason: collision with root package name */
    public static final Config.a<Integer> f2937j = Config.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* renamed from: k  reason: collision with root package name */
    private static final Config.a<Range<Integer>> f2938k = Config.a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* renamed from: a  reason: collision with root package name */
    final List<DeferrableSurface> f2939a;

    /* renamed from: b  reason: collision with root package name */
    final Config f2940b;

    /* renamed from: c  reason: collision with root package name */
    final int f2941c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f2942d;

    /* renamed from: e  reason: collision with root package name */
    final List<m> f2943e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f2944f;

    /* renamed from: g  reason: collision with root package name */
    private final i2 f2945g;

    /* renamed from: h  reason: collision with root package name */
    private final o f2946h;

    /* compiled from: CaptureConfig.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(p2<?> p2Var, a aVar);
    }

    g0(List<DeferrableSurface> list, Config config, int i10, boolean z10, List<m> list2, boolean z11, i2 i2Var, o oVar) {
        this.f2939a = list;
        this.f2940b = config;
        this.f2941c = i10;
        this.f2943e = Collections.unmodifiableList(list2);
        this.f2944f = z11;
        this.f2945g = i2Var;
        this.f2946h = oVar;
        this.f2942d = z10;
    }

    public static g0 b() {
        return new a().h();
    }

    public List<m> c() {
        return this.f2943e;
    }

    public o d() {
        return this.f2946h;
    }

    public Range<Integer> e() {
        Range<Integer> range = (Range) this.f2940b.g(f2938k, f2.f2931a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object d10 = this.f2945g.d("CAPTURE_CONFIG_ID_KEY");
        if (d10 == null) {
            return -1;
        }
        return ((Integer) d10).intValue();
    }

    public Config g() {
        return this.f2940b;
    }

    public int h() {
        Integer num = (Integer) this.f2940b.g(p2.G, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public List<DeferrableSurface> i() {
        return Collections.unmodifiableList(this.f2939a);
    }

    public i2 j() {
        return this.f2945g;
    }

    public int k() {
        return this.f2941c;
    }

    public int l() {
        Integer num = (Integer) this.f2940b.g(p2.H, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f2942d;
    }

    public boolean n() {
        return this.f2944f;
    }

    /* compiled from: CaptureConfig.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Set<DeferrableSurface> f2947a;

        /* renamed from: b  reason: collision with root package name */
        private g1 f2948b;

        /* renamed from: c  reason: collision with root package name */
        private int f2949c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2950d;

        /* renamed from: e  reason: collision with root package name */
        private List<m> f2951e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f2952f;

        /* renamed from: g  reason: collision with root package name */
        private j1 f2953g;

        /* renamed from: h  reason: collision with root package name */
        private o f2954h;

        public a() {
            this.f2947a = new HashSet();
            this.f2948b = h1.c0();
            this.f2949c = -1;
            this.f2950d = false;
            this.f2951e = new ArrayList();
            this.f2952f = false;
            this.f2953g = j1.g();
        }

        public static a j(p2<?> p2Var) {
            b q10 = p2Var.q(null);
            if (q10 != null) {
                a aVar = new a();
                q10.a(p2Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + p2Var.u(p2Var.toString()));
        }

        public static a k(g0 g0Var) {
            return new a(g0Var);
        }

        public void a(Collection<m> collection) {
            for (m mVar : collection) {
                c(mVar);
            }
        }

        public void b(i2 i2Var) {
            this.f2953g.f(i2Var);
        }

        public void c(m mVar) {
            if (this.f2951e.contains(mVar)) {
                return;
            }
            this.f2951e.add(mVar);
        }

        public <T> void d(Config.a<T> aVar, T t10) {
            this.f2948b.r(aVar, t10);
        }

        public void e(Config config) {
            for (Config.a<?> aVar : config.e()) {
                Object g10 = this.f2948b.g(aVar, null);
                Object a10 = config.a(aVar);
                if (g10 instanceof f1) {
                    ((f1) g10).a(((f1) a10).c());
                } else {
                    if (a10 instanceof f1) {
                        a10 = ((f1) a10).clone();
                    }
                    this.f2948b.p(aVar, config.h(aVar), a10);
                }
            }
        }

        public void f(DeferrableSurface deferrableSurface) {
            this.f2947a.add(deferrableSurface);
        }

        public void g(String str, Object obj) {
            this.f2953g.i(str, obj);
        }

        public g0 h() {
            return new g0(new ArrayList(this.f2947a), m1.a0(this.f2948b), this.f2949c, this.f2950d, new ArrayList(this.f2951e), this.f2952f, i2.c(this.f2953g), this.f2954h);
        }

        public void i() {
            this.f2947a.clear();
        }

        public Range<Integer> l() {
            return (Range) this.f2948b.g(g0.f2938k, f2.f2931a);
        }

        public Set<DeferrableSurface> m() {
            return this.f2947a;
        }

        public int n() {
            return this.f2949c;
        }

        public void o(o oVar) {
            this.f2954h = oVar;
        }

        public void p(Range<Integer> range) {
            d(g0.f2938k, range);
        }

        public void q(int i10) {
            this.f2953g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        public void r(Config config) {
            this.f2948b = h1.d0(config);
        }

        public void s(boolean z10) {
            this.f2950d = z10;
        }

        public void t(int i10) {
            if (i10 != 0) {
                d(p2.G, Integer.valueOf(i10));
            }
        }

        public void u(int i10) {
            this.f2949c = i10;
        }

        public void v(boolean z10) {
            this.f2952f = z10;
        }

        public void w(int i10) {
            if (i10 != 0) {
                d(p2.H, Integer.valueOf(i10));
            }
        }

        private a(g0 g0Var) {
            HashSet hashSet = new HashSet();
            this.f2947a = hashSet;
            this.f2948b = h1.c0();
            this.f2949c = -1;
            this.f2950d = false;
            this.f2951e = new ArrayList();
            this.f2952f = false;
            this.f2953g = j1.g();
            hashSet.addAll(g0Var.f2939a);
            this.f2948b = h1.d0(g0Var.f2940b);
            this.f2949c = g0Var.f2941c;
            this.f2951e.addAll(g0Var.c());
            this.f2952f = g0Var.n();
            this.f2953g = j1.h(g0Var.j());
            this.f2950d = g0Var.f2942d;
        }
    }
}
