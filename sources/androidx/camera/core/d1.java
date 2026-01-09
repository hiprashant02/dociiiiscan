package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.x0;
import androidx.camera.core.impl.y0;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.internal.utils.ImageUtil;
import com.ironsource.b9;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import i0.c;
import java.io.File;
import java.io.OutputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: ImageCapture.java */
/* loaded from: classes.dex */
public final class d1 extends UseCase {
    public static final c C = new c();
    static final d0.b D = new d0.b();
    private SessionConfig.c A;
    private final x.y B;

    /* renamed from: q  reason: collision with root package name */
    private final y0.a f2750q;

    /* renamed from: r  reason: collision with root package name */
    private final int f2751r;

    /* renamed from: s  reason: collision with root package name */
    private final AtomicReference<Integer> f2752s;

    /* renamed from: t  reason: collision with root package name */
    private final int f2753t;

    /* renamed from: u  reason: collision with root package name */
    private int f2754u;

    /* renamed from: v  reason: collision with root package name */
    private Rational f2755v;

    /* renamed from: w  reason: collision with root package name */
    private a0.h f2756w;

    /* renamed from: x  reason: collision with root package name */
    SessionConfig.b f2757x;

    /* renamed from: y  reason: collision with root package name */
    private x.z f2758y;

    /* renamed from: z  reason: collision with root package name */
    private x.z0 f2759z;

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    class a implements x.y {
        a() {
        }

        @Override // x.y
        public com.google.common.util.concurrent.f<Void> a(List<androidx.camera.core.impl.g0> list) {
            return d1.this.G0(list);
        }

        @Override // x.y
        public void b() {
            d1.this.z0();
        }

        @Override // x.y
        public void c() {
            d1.this.K0();
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public static final class b implements p2.a<d1, androidx.camera.core.impl.v0, b>, x0.a<b> {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.camera.core.impl.h1 f2761a;

        public b() {
            this(androidx.camera.core.impl.h1.c0());
        }

        public static b f(Config config) {
            return new b(androidx.camera.core.impl.h1.d0(config));
        }

        @Override // androidx.camera.core.c0
        public androidx.camera.core.impl.g1 a() {
            return this.f2761a;
        }

        public d1 e() {
            Integer num = (Integer) a().g(androidx.camera.core.impl.v0.M, null);
            if (num != null) {
                a().r(androidx.camera.core.impl.w0.f3122l, num);
            } else if (d1.t0(a())) {
                a().r(androidx.camera.core.impl.w0.f3122l, 4101);
                a().r(androidx.camera.core.impl.w0.f3123m, b0.f2714c);
            } else {
                a().r(androidx.camera.core.impl.w0.f3122l, 256);
            }
            androidx.camera.core.impl.v0 d10 = d();
            androidx.camera.core.impl.x0.w(d10);
            d1 d1Var = new d1(d10);
            Size size = (Size) a().g(androidx.camera.core.impl.x0.f3128r, null);
            if (size != null) {
                d1Var.B0(new Rational(size.getWidth(), size.getHeight()));
            }
            androidx.core.util.i.h((Executor) a().g(a0.f.f18a, androidx.camera.core.impl.utils.executor.a.c()), "The IO executor can't be null");
            androidx.camera.core.impl.g1 a10 = a();
            Config.a<Integer> aVar = androidx.camera.core.impl.v0.K;
            if (a10.b(aVar)) {
                Integer num2 = (Integer) a().a(aVar);
                if (num2 != null && (num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    if (num2.intValue() == 3 && a().g(androidx.camera.core.impl.v0.T, null) == null) {
                        throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                    }
                } else {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
            }
            return d1Var;
        }

        @Override // androidx.camera.core.impl.p2.a
        /* renamed from: g */
        public androidx.camera.core.impl.v0 d() {
            return new androidx.camera.core.impl.v0(androidx.camera.core.impl.m1.a0(this.f2761a));
        }

        public b h(int i10) {
            a().r(androidx.camera.core.impl.v0.J, Integer.valueOf(i10));
            return this;
        }

        public b i(UseCaseConfigFactory.CaptureType captureType) {
            a().r(androidx.camera.core.impl.p2.F, captureType);
            return this;
        }

        public b j(b0 b0Var) {
            a().r(androidx.camera.core.impl.w0.f3123m, b0Var);
            return this;
        }

        public b k(int i10) {
            androidx.core.util.i.c(i10, 1, 100, "jpegQuality");
            a().r(androidx.camera.core.impl.v0.S, Integer.valueOf(i10));
            return this;
        }

        public b l(int i10) {
            a().r(androidx.camera.core.impl.v0.N, Integer.valueOf(i10));
            return this;
        }

        public b m(i0.c cVar) {
            a().r(androidx.camera.core.impl.x0.f3132v, cVar);
            return this;
        }

        public b n(int i10) {
            a().r(androidx.camera.core.impl.p2.B, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public b o(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().r(androidx.camera.core.impl.x0.f3124n, Integer.valueOf(i10));
            return this;
        }

        public b p(Class<d1> cls) {
            a().r(a0.k.f35c, cls);
            if (a().g(a0.k.f34b, null) == null) {
                q(cls.getCanonicalName() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID());
            }
            return this;
        }

        public b q(String str) {
            a().r(a0.k.f34b, str);
            return this;
        }

        @Override // androidx.camera.core.impl.x0.a
        @Deprecated
        /* renamed from: r */
        public b c(Size size) {
            a().r(androidx.camera.core.impl.x0.f3128r, size);
            return this;
        }

        @Override // androidx.camera.core.impl.x0.a
        /* renamed from: s */
        public b b(int i10) {
            a().r(androidx.camera.core.impl.x0.f3125o, Integer.valueOf(i10));
            return this;
        }

        private b(androidx.camera.core.impl.h1 h1Var) {
            this.f2761a = h1Var;
            Class cls = (Class) h1Var.g(a0.k.f35c, null);
            if (cls != null && !cls.equals(d1.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            i(UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE);
            p(d1.class);
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private static final i0.c f2762a;

        /* renamed from: b  reason: collision with root package name */
        private static final androidx.camera.core.impl.v0 f2763b;

        /* renamed from: c  reason: collision with root package name */
        private static final b0 f2764c;

        static {
            i0.c a10 = new c.a().d(i0.a.f44721c).f(i0.d.f44733c).a();
            f2762a = a10;
            b0 b0Var = b0.f2715d;
            f2764c = b0Var;
            f2763b = new b().n(4).o(0).m(a10).l(0).j(b0Var).d();
        }

        public androidx.camera.core.impl.v0 a() {
            return f2763b;
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private boolean f2765a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2766b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2767c;

        /* renamed from: d  reason: collision with root package name */
        private Location f2768d;

        public Location a() {
            return this.f2768d;
        }

        public boolean b() {
            return this.f2765a;
        }

        public boolean c() {
            return this.f2767c;
        }

        public void d(boolean z10) {
            this.f2765a = z10;
            this.f2766b = true;
        }

        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.f2765a + ", mIsReversedVertical=" + this.f2767c + ", mLocation=" + this.f2768d + "}";
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public static abstract class e {
        public abstract void a(int i10);

        public abstract void b();

        public abstract void c(i1 i1Var);

        public abstract void d(ImageCaptureException imageCaptureException);

        public abstract void e(Bitmap bitmap);
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        private final File f2769a;

        /* renamed from: b  reason: collision with root package name */
        private final ContentResolver f2770b;

        /* renamed from: c  reason: collision with root package name */
        private final Uri f2771c;

        /* renamed from: d  reason: collision with root package name */
        private final ContentValues f2772d;

        /* renamed from: e  reason: collision with root package name */
        private final OutputStream f2773e;

        /* renamed from: f  reason: collision with root package name */
        private final d f2774f;

        /* compiled from: ImageCapture.java */
        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private File f2775a;

            /* renamed from: b  reason: collision with root package name */
            private ContentResolver f2776b;

            /* renamed from: c  reason: collision with root package name */
            private Uri f2777c;

            /* renamed from: d  reason: collision with root package name */
            private ContentValues f2778d;

            /* renamed from: e  reason: collision with root package name */
            private OutputStream f2779e;

            /* renamed from: f  reason: collision with root package name */
            private d f2780f;

            public a(File file) {
                this.f2775a = file;
            }

            public g a() {
                return new g(this.f2775a, this.f2776b, this.f2777c, this.f2778d, this.f2779e, this.f2780f);
            }

            public a b(d dVar) {
                this.f2780f = dVar;
                return this;
            }
        }

        g(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, d dVar) {
            this.f2769a = file;
            this.f2770b = contentResolver;
            this.f2771c = uri;
            this.f2772d = contentValues;
            this.f2773e = outputStream;
            this.f2774f = dVar == null ? new d() : dVar;
        }

        public ContentResolver a() {
            return this.f2770b;
        }

        public ContentValues b() {
            return this.f2772d;
        }

        public File c() {
            return this.f2769a;
        }

        public d d() {
            return this.f2774f;
        }

        public OutputStream e() {
            return this.f2773e;
        }

        public Uri f() {
            return this.f2771c;
        }

        public String toString() {
            return "OutputFileOptions{mFile=" + this.f2769a + ", mContentResolver=" + this.f2770b + ", mSaveCollection=" + this.f2771c + ", mContentValues=" + this.f2772d + ", mOutputStream=" + this.f2773e + ", mMetadata=" + this.f2774f + "}";
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f2781a;

        public h(Uri uri) {
            this.f2781a = uri;
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public interface i {
        void a(long j10, j jVar);

        void clear();
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public interface j {
        void a();
    }

    d1(androidx.camera.core.impl.v0 v0Var) {
        super(v0Var);
        this.f2750q = new y0.a() { // from class: androidx.camera.core.z0
            @Override // androidx.camera.core.impl.y0.a
            public final void a(androidx.camera.core.impl.y0 y0Var) {
                d1.w0(y0Var);
            }
        };
        this.f2752s = new AtomicReference<>(null);
        this.f2754u = -1;
        this.f2755v = null;
        this.B = new a();
        androidx.camera.core.impl.v0 v0Var2 = (androidx.camera.core.impl.v0) j();
        if (v0Var2.b(androidx.camera.core.impl.v0.J)) {
            this.f2751r = v0Var2.Z();
        } else {
            this.f2751r = 1;
        }
        this.f2753t = v0Var2.b0(0);
        this.f2756w = a0.h.g(v0Var2.f0());
    }

    private void A0(Executor executor, e eVar, f fVar) {
        ImageCaptureException imageCaptureException = new ImageCaptureException(4, "Not bound to a valid Camera [" + this + b9.i.f23668e, null);
        if (eVar != null) {
            eVar.d(imageCaptureException);
        } else if (fVar != null) {
            fVar.c(imageCaptureException);
        } else {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
    }

    private void D0() {
        E0(this.f2756w);
    }

    private void E0(i iVar) {
        h().k(iVar);
    }

    private void I0(Executor executor, e eVar, f fVar, g gVar) {
        y.l.a();
        if (m0() == 3 && this.f2756w.h() == null) {
            throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
        }
        Log.d("ImageCapture", "takePictureInternal");
        CameraInternal g10 = g();
        if (g10 == null) {
            A0(executor, eVar, fVar);
            return;
        }
        x.z0 z0Var = this.f2759z;
        Objects.requireNonNull(z0Var);
        z0Var.j(x.f1.v(executor, eVar, fVar, gVar, q0(), w(), q(g10), n0(), l0(), this.f2757x.q()));
    }

    private void J0() {
        synchronized (this.f2752s) {
            if (this.f2752s.get() != null) {
                return;
            }
            h().e(m0());
        }
    }

    private void e0() {
        this.f2756w.f();
        x.z0 z0Var = this.f2759z;
        if (z0Var != null) {
            z0Var.e();
        }
    }

    private void g0() {
        h0(false);
    }

    private void h0(boolean z10) {
        x.z0 z0Var;
        Log.d("ImageCapture", "clearPipeline");
        y.l.a();
        SessionConfig.c cVar = this.A;
        if (cVar != null) {
            cVar.b();
            this.A = null;
        }
        x.z zVar = this.f2758y;
        if (zVar != null) {
            zVar.a();
            this.f2758y = null;
        }
        if (!z10 && (z0Var = this.f2759z) != null) {
            z0Var.e();
            this.f2759z = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private androidx.camera.core.impl.SessionConfig.b i0(java.lang.String r19, androidx.camera.core.impl.v0 r20, androidx.camera.core.impl.f2 r21) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.d1.i0(java.lang.String, androidx.camera.core.impl.v0, androidx.camera.core.impl.f2):androidx.camera.core.impl.SessionConfig$b");
    }

    private int k0() {
        CameraInternal g10 = g();
        if (g10 != null) {
            return g10.c().d();
        }
        return -1;
    }

    private int n0() {
        androidx.camera.core.impl.v0 v0Var = (androidx.camera.core.impl.v0) j();
        if (v0Var.b(androidx.camera.core.impl.v0.S)) {
            return v0Var.e0();
        }
        int i10 = this.f2751r;
        if (i10 != 0) {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("CaptureMode " + this.f2751r + " is invalid");
            }
            return 95;
        }
        return 100;
    }

    private androidx.camera.core.impl.c2 p0() {
        return g().f().X(null);
    }

    private Rect q0() {
        Rect B = B();
        Size f10 = f();
        Objects.requireNonNull(f10);
        if (B != null) {
            return B;
        }
        if (ImageUtil.i(this.f2755v)) {
            CameraInternal g10 = g();
            Objects.requireNonNull(g10);
            int q10 = q(g10);
            Rational rational = new Rational(this.f2755v.getDenominator(), this.f2755v.getNumerator());
            if (!y.m.i(q10)) {
                rational = this.f2755v;
            }
            Rect a10 = ImageUtil.a(f10, rational);
            Objects.requireNonNull(a10);
            return a10;
        }
        return new Rect(0, 0, f10.getWidth(), f10.getHeight());
    }

    private static boolean s0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t0(androidx.camera.core.impl.g1 g1Var) {
        return Objects.equals(g1Var.g(androidx.camera.core.impl.v0.N, null), 1);
    }

    private boolean u0() {
        if (g() == null || g().f().X(null) == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        List<SessionConfig> a10;
        if (g() == null) {
            return;
        }
        this.f2759z.k();
        h0(true);
        SessionConfig.b i02 = i0(i(), (androidx.camera.core.impl.v0) j(), (androidx.camera.core.impl.f2) androidx.core.util.i.g(e()));
        this.f2757x = i02;
        a10 = i0.a(new Object[]{i02.o()});
        X(a10);
        H();
        this.f2759z.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w0(androidx.camera.core.impl.y0 y0Var) {
        try {
            i1 c10 = y0Var.c();
            Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + c10);
            if (c10 != null) {
                c10.close();
            }
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void x0(List list) {
        return null;
    }

    @Override // androidx.camera.core.UseCase
    public p2.a<?, ?, ?> A(Config config) {
        return b.f(config);
    }

    public void B0(Rational rational) {
        this.f2755v = rational;
    }

    public void C0(int i10) {
        n1.a("ImageCapture", "setFlashMode: flashMode = " + i10);
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                if (this.f2756w.h() != null) {
                    if (g() != null && k0() != 0) {
                        throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
                    }
                } else {
                    throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
                }
            } else {
                throw new IllegalArgumentException("Invalid flash mode: " + i10);
            }
        }
        synchronized (this.f2752s) {
            this.f2754u = i10;
            J0();
        }
    }

    public void F0(int i10) {
        int r02 = r0();
        if (U(i10) && this.f2755v != null) {
            this.f2755v = ImageUtil.g(Math.abs(y.b.b(i10) - y.b.b(r02)), this.f2755v);
        }
    }

    com.google.common.util.concurrent.f<Void> G0(List<androidx.camera.core.impl.g0> list) {
        y.l.a();
        return z.n.G(h().b(list, this.f2751r, this.f2753t), new m.a() { // from class: androidx.camera.core.b1
            @Override // m.a
            public final Object apply(Object obj) {
                Void x02;
                x02 = d1.x0((List) obj);
                return x02;
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
    }

    /* renamed from: H0 */
    public void y0(final g gVar, final Executor executor, final f fVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.a.d().execute(new Runnable() { // from class: androidx.camera.core.a1
                @Override // java.lang.Runnable
                public final void run() {
                    d1.this.y0(gVar, executor, fVar);
                }
            });
        } else {
            I0(executor, null, fVar, gVar);
        }
    }

    @Override // androidx.camera.core.UseCase
    public void J() {
        androidx.core.util.i.h(g(), "Attached camera cannot be null");
        if (m0() == 3 && k0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @Override // androidx.camera.core.UseCase
    public void K() {
        n1.a("ImageCapture", "onCameraControlReady");
        J0();
        D0();
    }

    void K0() {
        synchronized (this.f2752s) {
            Integer andSet = this.f2752s.getAndSet(null);
            if (andSet == null) {
                return;
            }
            if (andSet.intValue() != m0()) {
                J0();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v15, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.p2<?> L(androidx.camera.core.impl.w wVar, p2.a<?, ?, ?> aVar) {
        boolean z10;
        if (wVar.f().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            androidx.camera.core.impl.g1 a10 = aVar.a();
            Config.a<Boolean> aVar2 = androidx.camera.core.impl.v0.Q;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(a10.g(aVar2, bool2))) {
                n1.l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                n1.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                aVar.a().r(aVar2, bool2);
            }
        }
        boolean j02 = j0(aVar.a());
        Integer num = (Integer) aVar.a().g(androidx.camera.core.impl.v0.M, null);
        int i10 = 35;
        if (num != null) {
            if (u0() && num.intValue() != 256) {
                z10 = false;
            } else {
                z10 = true;
            }
            androidx.core.util.i.b(z10, "Cannot set non-JPEG buffer format with Extensions enabled.");
            androidx.camera.core.impl.g1 a11 = aVar.a();
            Config.a<Integer> aVar3 = androidx.camera.core.impl.w0.f3122l;
            if (!j02) {
                i10 = num.intValue();
            }
            a11.r(aVar3, Integer.valueOf(i10));
        } else if (t0(aVar.a())) {
            aVar.a().r(androidx.camera.core.impl.w0.f3122l, 4101);
            aVar.a().r(androidx.camera.core.impl.w0.f3123m, b0.f2714c);
        } else if (j02) {
            aVar.a().r(androidx.camera.core.impl.w0.f3122l, 35);
        } else {
            List list = (List) aVar.a().g(androidx.camera.core.impl.x0.f3131u, null);
            if (list == null) {
                aVar.a().r(androidx.camera.core.impl.w0.f3122l, 256);
            } else if (s0(list, 256)) {
                aVar.a().r(androidx.camera.core.impl.w0.f3122l, 256);
            } else if (s0(list, 35)) {
                aVar.a().r(androidx.camera.core.impl.w0.f3122l, 35);
            }
        }
        return aVar.d();
    }

    @Override // androidx.camera.core.UseCase
    public void N() {
        e0();
    }

    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.f2 O(Config config) {
        List<SessionConfig> a10;
        this.f2757x.g(config);
        a10 = i0.a(new Object[]{this.f2757x.o()});
        X(a10);
        return e().g().d(config).a();
    }

    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.f2 P(androidx.camera.core.impl.f2 f2Var, androidx.camera.core.impl.f2 f2Var2) {
        List<SessionConfig> a10;
        SessionConfig.b i02 = i0(i(), (androidx.camera.core.impl.v0) j(), f2Var);
        this.f2757x = i02;
        a10 = i0.a(new Object[]{i02.o()});
        X(a10);
        F();
        return f2Var;
    }

    @Override // androidx.camera.core.UseCase
    public void Q() {
        e0();
        g0();
        E0(null);
    }

    boolean j0(androidx.camera.core.impl.g1 g1Var) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        Config.a<Boolean> aVar = androidx.camera.core.impl.v0.Q;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(g1Var.g(aVar, bool2))) {
            if (u0()) {
                n1.l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) g1Var.g(androidx.camera.core.impl.v0.M, null);
            if (num != null && num.intValue() != 256) {
                n1.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            } else {
                z11 = z10;
            }
            if (!z11) {
                n1.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                g1Var.r(aVar, bool2);
            }
        }
        return z11;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    public androidx.camera.core.impl.p2<?> k(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        c cVar = C;
        Config a10 = useCaseConfigFactory.a(cVar.a().N(), l0());
        if (z10) {
            a10 = Config.O(a10, cVar.a());
        }
        if (a10 == null) {
            return null;
        }
        return A(a10).d();
    }

    public int l0() {
        return this.f2751r;
    }

    public int m0() {
        int i10;
        synchronized (this.f2752s) {
            i10 = this.f2754u;
            if (i10 == -1) {
                i10 = ((androidx.camera.core.impl.v0) j()).a0(2);
            }
        }
        return i10;
    }

    public a2 o0() {
        return s();
    }

    public int r0() {
        return z();
    }

    @Override // androidx.camera.core.UseCase
    protected a2 s() {
        CameraInternal g10 = g();
        Size f10 = f();
        if (g10 != null && f10 != null) {
            Rect B = B();
            Rational rational = this.f2755v;
            if (B == null) {
                if (rational != null) {
                    B = ImageUtil.a(f10, rational);
                } else {
                    B = new Rect(0, 0, f10.getWidth(), f10.getHeight());
                }
            }
            int q10 = q(g10);
            Objects.requireNonNull(B);
            return new a2(f10, B, q10);
        }
        return null;
    }

    public String toString() {
        return "ImageCapture:" + o();
    }

    @Override // androidx.camera.core.UseCase
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    void z0() {
        synchronized (this.f2752s) {
            if (this.f2752s.get() != null) {
                return;
            }
            this.f2752s.set(Integer.valueOf(m0()));
        }
    }

    /* compiled from: ImageCapture.java */
    /* loaded from: classes.dex */
    public interface f {
        void c(ImageCaptureException imageCaptureException);

        void d(h hVar);

        default void a() {
        }

        default void b(Bitmap bitmap) {
        }

        default void onCaptureProcessProgressed(int i10) {
        }
    }
}
