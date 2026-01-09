package androidx.camera.core.internal;

import a0.k;
import a0.m;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.CameraControl;
import androidx.camera.core.UseCase;
import androidx.camera.core.b0;
import androidx.camera.core.d1;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v0;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.y1;
import androidx.camera.core.impl.z1;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.m1;
import androidx.camera.core.n;
import androidx.camera.core.n1;
import androidx.camera.core.o;
import androidx.camera.core.s;
import androidx.camera.core.t2;
import androidx.camera.core.u2;
import androidx.camera.core.z1;
import androidx.core.util.i;
import f0.z0;
import j0.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public final class CameraUseCaseAdapter implements n {

    /* renamed from: a  reason: collision with root package name */
    private final CameraInternal f3150a;

    /* renamed from: b  reason: collision with root package name */
    private final CameraInternal f3151b;

    /* renamed from: c  reason: collision with root package name */
    private final u f3152c;

    /* renamed from: d  reason: collision with root package name */
    private final UseCaseConfigFactory f3153d;

    /* renamed from: e  reason: collision with root package name */
    private final a f3154e;

    /* renamed from: h  reason: collision with root package name */
    private final w.a f3157h;

    /* renamed from: i  reason: collision with root package name */
    private u2 f3158i;

    /* renamed from: k  reason: collision with root package name */
    private final q f3160k;

    /* renamed from: o  reason: collision with root package name */
    private UseCase f3164o;

    /* renamed from: p  reason: collision with root package name */
    private h f3165p;

    /* renamed from: q  reason: collision with root package name */
    private final y1 f3166q;

    /* renamed from: r  reason: collision with root package name */
    private final z1 f3167r;

    /* renamed from: s  reason: collision with root package name */
    private final z1 f3168s;

    /* renamed from: t  reason: collision with root package name */
    private final m1 f3169t;

    /* renamed from: u  reason: collision with root package name */
    private final m1 f3170u;

    /* renamed from: f  reason: collision with root package name */
    private final List<UseCase> f3155f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final List<UseCase> f3156g = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private List<o> f3159j = Collections.emptyList();

    /* renamed from: l  reason: collision with root package name */
    private final Object f3161l = new Object();

    /* renamed from: m  reason: collision with root package name */
    private boolean f3162m = true;

    /* renamed from: n  reason: collision with root package name */
    private Config f3163n = null;

    /* loaded from: classes.dex */
    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(Throwable th2) {
            super(th2);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a {
        public static a a(String str, t0 t0Var) {
            return new androidx.camera.core.internal.a(str, t0Var);
        }

        public abstract t0 b();

        public abstract String c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        p2<?> f3171a;

        /* renamed from: b  reason: collision with root package name */
        p2<?> f3172b;

        b(p2<?> p2Var, p2<?> p2Var2) {
            this.f3171a = p2Var;
            this.f3172b = p2Var2;
        }
    }

    public CameraUseCaseAdapter(CameraInternal cameraInternal, CameraInternal cameraInternal2, z1 z1Var, z1 z1Var2, m1 m1Var, m1 m1Var2, w.a aVar, u uVar, UseCaseConfigFactory useCaseConfigFactory) {
        this.f3150a = cameraInternal;
        this.f3151b = cameraInternal2;
        this.f3169t = m1Var;
        this.f3170u = m1Var2;
        this.f3157h = aVar;
        this.f3152c = uVar;
        this.f3153d = useCaseConfigFactory;
        q l10 = z1Var.l();
        this.f3160k = l10;
        this.f3166q = new y1(cameraInternal.e(), l10.X(null));
        this.f3167r = z1Var;
        this.f3168s = z1Var2;
        this.f3154e = B(z1Var, z1Var2);
    }

    public static a B(z1 z1Var, z1 z1Var2) {
        String b10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z1Var.b());
        if (z1Var2 == null) {
            b10 = "";
        } else {
            b10 = z1Var2.b();
        }
        sb2.append(b10);
        return a.a(sb2.toString(), z1Var.l().R());
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    private static p2<?> C(UseCaseConfigFactory useCaseConfigFactory, h hVar) {
        p2<?> k10 = new z1.a().e().k(false, useCaseConfigFactory);
        if (k10 == null) {
            return null;
        }
        h1 d02 = h1.d0(k10);
        d02.e0(k.f35c);
        return hVar.A(d02).d();
    }

    private int E() {
        synchronized (this.f3161l) {
            if (this.f3157h.c() == 2) {
                return 1;
            }
            return 0;
        }
    }

    private static Map<UseCase, b> F(Collection<UseCase> collection, UseCaseConfigFactory useCaseConfigFactory, UseCaseConfigFactory useCaseConfigFactory2) {
        p2<?> k10;
        HashMap hashMap = new HashMap();
        for (UseCase useCase : collection) {
            if (h.t0(useCase)) {
                k10 = C(useCaseConfigFactory, (h) useCase);
            } else {
                k10 = useCase.k(false, useCaseConfigFactory);
            }
            hashMap.put(useCase, new b(k10, useCase.k(true, useCaseConfigFactory2)));
        }
        return hashMap;
    }

    private int H(boolean z10) {
        int i10;
        synchronized (this.f3161l) {
            Iterator<o> it2 = this.f3159j.iterator();
            o oVar = null;
            while (true) {
                i10 = 0;
                boolean z11 = false;
                if (!it2.hasNext()) {
                    break;
                }
                o next = it2.next();
                if (z0.b(next.g()) > 1) {
                    if (oVar == null) {
                        z11 = true;
                    }
                    i.j(z11, "Can only have one sharing effect.");
                    oVar = next;
                }
            }
            if (oVar != null) {
                i10 = oVar.g();
            }
            if (z10) {
                i10 |= 3;
            }
        }
        return i10;
    }

    private Set<UseCase> I(Collection<UseCase> collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int H = H(z10);
        for (UseCase useCase : collection) {
            i.b(!h.t0(useCase), "Only support one level of sharing for now.");
            if (useCase.C(H)) {
                hashSet.add(useCase);
            }
        }
        return hashSet;
    }

    private boolean K() {
        boolean z10;
        synchronized (this.f3161l) {
            if (this.f3160k.X(null) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean L(androidx.camera.core.impl.f2 r4, androidx.camera.core.impl.SessionConfig r5) {
        /*
            androidx.camera.core.impl.Config r4 = r4.d()
            androidx.camera.core.impl.Config r0 = r5.f()
            java.util.Set r1 = r4.e()
            int r1 = r1.size()
            androidx.camera.core.impl.Config r5 = r5.f()
            java.util.Set r5 = r5.e()
            int r5 = r5.size()
            r2 = 1
            if (r1 == r5) goto L20
            return r2
        L20:
            java.util.Set r5 = r4.e()
            java.util.Iterator r5 = r5.iterator()
        L28:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r5.next()
            androidx.camera.core.impl.Config$a r1 = (androidx.camera.core.impl.Config.a) r1
            boolean r3 = r0.b(r1)
            if (r3 == 0) goto L48
            java.lang.Object r3 = r0.a(r1)
            java.lang.Object r1 = r4.a(r1)
            boolean r1 = java.util.Objects.equals(r3, r1)
            if (r1 != 0) goto L28
        L48:
            return r2
        L49:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.internal.CameraUseCaseAdapter.L(androidx.camera.core.impl.f2, androidx.camera.core.impl.SessionConfig):boolean");
    }

    private static boolean M(Collection<UseCase> collection) {
        for (UseCase useCase : collection) {
            if (T(useCase.j().G())) {
                return true;
            }
        }
        return false;
    }

    private static boolean N(Collection<UseCase> collection) {
        for (UseCase useCase : collection) {
            if (S(useCase)) {
                p2<?> j10 = useCase.j();
                Config.a<?> aVar = v0.N;
                if (j10.b(aVar) && ((Integer) i.g((Integer) j10.a(aVar))).intValue() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean O(Collection<UseCase> collection) {
        for (UseCase useCase : collection) {
            if (W(useCase)) {
                return true;
            }
        }
        return false;
    }

    private boolean P() {
        boolean z10;
        synchronized (this.f3161l) {
            z10 = true;
            if (this.f3160k.v() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private static boolean Q(Collection<UseCase> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (UseCase useCase : collection) {
            if (!U(useCase) && !h.t0(useCase)) {
                if (S(useCase)) {
                    z11 = true;
                }
            } else {
                z10 = true;
            }
        }
        if (!z10 || z11) {
            return false;
        }
        return true;
    }

    private static boolean R(Collection<UseCase> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (UseCase useCase : collection) {
            if (!U(useCase) && !h.t0(useCase)) {
                if (S(useCase)) {
                    z10 = true;
                }
            } else {
                z11 = true;
            }
        }
        if (!z10 || z11) {
            return false;
        }
        return true;
    }

    private static boolean S(UseCase useCase) {
        return useCase instanceof d1;
    }

    private static boolean T(b0 b0Var) {
        boolean z10;
        boolean z11;
        if (b0Var.a() == 10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (b0Var.b() != 1 && b0Var.b() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 && !z11) {
            return false;
        }
        return true;
    }

    private static boolean U(UseCase useCase) {
        return useCase instanceof androidx.camera.core.z1;
    }

    static boolean V(Collection<UseCase> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (UseCase useCase : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (useCase.C(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    private static boolean W(UseCase useCase) {
        if (useCase != null) {
            if (useCase.j().b(p2.F)) {
                if (useCase.j().N() != UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE) {
                    return false;
                }
                return true;
            }
            Log.e("CameraUseCaseAdapter", useCase + " UseCase does not have capture type.");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X(Surface surface, SurfaceTexture surfaceTexture, t2.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y(t2 t2Var) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(t2Var.o().getWidth(), t2Var.o().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        t2Var.B(surface, androidx.camera.core.impl.utils.executor.a.a(), new androidx.core.util.a() { // from class: a0.d
            @Override // androidx.core.util.a
            public final void accept(Object obj) {
                CameraUseCaseAdapter.X(surface, surfaceTexture, (t2.g) obj);
            }
        });
    }

    private void a0() {
        synchronized (this.f3161l) {
            if (this.f3163n != null) {
                this.f3150a.e().i(this.f3163n);
            }
        }
    }

    private static List<o> c0(List<o> list, Collection<UseCase> collection) {
        boolean z10;
        ArrayList arrayList = new ArrayList(list);
        for (UseCase useCase : collection) {
            useCase.S(null);
            for (o oVar : list) {
                if (useCase.C(oVar.g())) {
                    if (useCase.l() == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i.j(z10, useCase + " already has effect" + useCase.l());
                    useCase.S(oVar);
                    arrayList.remove(oVar);
                }
            }
        }
        return arrayList;
    }

    static void e0(List<o> list, Collection<UseCase> collection, Collection<UseCase> collection2) {
        List<o> c02 = c0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<o> c03 = c0(c02, arrayList);
        if (c03.size() > 0) {
            n1.l("CameraUseCaseAdapter", "Unused effects: " + c03);
        }
    }

    private void g0(Map<UseCase, f2> map, Collection<UseCase> collection) {
        synchronized (this.f3161l) {
            if (this.f3158i != null && !collection.isEmpty()) {
                Integer valueOf = Integer.valueOf(this.f3150a.j().d());
                boolean z10 = true;
                if (valueOf == null) {
                    n1.l("CameraUseCaseAdapter", "The lens facing is null, probably an external.");
                } else if (valueOf.intValue() != 0) {
                    z10 = false;
                }
                Map<UseCase, Rect> a10 = m.a(this.f3150a.e().d(), z10, this.f3158i.a(), this.f3150a.j().k(this.f3158i.c()), this.f3158i.d(), this.f3158i.b(), map);
                for (UseCase useCase : collection) {
                    useCase.V((Rect) i.g(a10.get(useCase)));
                }
            }
            for (UseCase useCase2 : collection) {
                useCase2.T(u(this.f3150a.e().d(), ((f2) i.g(map.get(useCase2))).e()));
            }
        }
    }

    private void r() {
        synchronized (this.f3161l) {
            CameraControlInternal e10 = this.f3150a.e();
            this.f3163n = e10.g();
            e10.l();
        }
    }

    static Collection<UseCase> s(Collection<UseCase> collection, UseCase useCase, h hVar) {
        ArrayList arrayList = new ArrayList(collection);
        if (useCase != null) {
            arrayList.add(useCase);
        }
        if (hVar != null) {
            arrayList.add(hVar);
            arrayList.removeAll(hVar.k0());
        }
        return arrayList;
    }

    private UseCase t(Collection<UseCase> collection, h hVar) {
        UseCase useCase;
        synchronized (this.f3161l) {
            ArrayList arrayList = new ArrayList(collection);
            if (hVar != null) {
                arrayList.add(hVar);
                arrayList.removeAll(hVar.k0());
            }
            if (P()) {
                if (R(arrayList)) {
                    if (U(this.f3164o)) {
                        useCase = this.f3164o;
                    } else {
                        useCase = y();
                    }
                } else if (Q(arrayList)) {
                    if (S(this.f3164o)) {
                        useCase = this.f3164o;
                    } else {
                        useCase = x();
                    }
                }
            }
            useCase = null;
        }
        return useCase;
    }

    private static Matrix u(Rect rect, Size size) {
        boolean z10;
        if (rect.width() > 0 && rect.height() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private Map<UseCase, f2> v(int i10, w wVar, Collection<UseCase> collection, Collection<UseCase> collection2, Map<UseCase, b> map) {
        Size size;
        Rect rect;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        String b10 = wVar.b();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        Iterator<UseCase> it2 = collection2.iterator();
        while (true) {
            size = null;
            if (!it2.hasNext()) {
                break;
            }
            UseCase next = it2.next();
            androidx.camera.core.impl.a a10 = androidx.camera.core.impl.a.a(this.f3152c.b(i10, b10, next.m(), next.f()), next.m(), next.f(), ((f2) i.g(next.e())).b(), h.i0(next), next.e().d(), next.j().y(null));
            arrayList.add(a10);
            hashMap2.put(a10, next);
            hashMap.put(next, next.e());
        }
        if (!collection.isEmpty()) {
            HashMap hashMap3 = new HashMap();
            HashMap hashMap4 = new HashMap();
            try {
                rect = this.f3150a.e().d();
            } catch (NullPointerException unused) {
                rect = null;
            }
            if (rect != null) {
                size = y.m.m(rect);
            }
            a0.i iVar = new a0.i(wVar, size);
            loop1: while (true) {
                z10 = false;
                for (UseCase useCase : collection) {
                    b bVar = map.get(useCase);
                    p2<?> E = useCase.E(wVar, bVar.f3171a, bVar.f3172b);
                    hashMap3.put(E, useCase);
                    hashMap4.put(E, iVar.m(E));
                    if (useCase.j() instanceof p1) {
                        if (((p1) useCase.j()).D() == 2) {
                            z10 = true;
                        }
                    }
                }
            }
            Pair<Map<p2<?>, f2>, Map<androidx.camera.core.impl.a, f2>> a11 = this.f3152c.a(i10, b10, arrayList, hashMap4, z10, O(collection));
            for (Map.Entry entry : hashMap3.entrySet()) {
                hashMap.put((UseCase) entry.getValue(), (f2) ((Map) a11.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) a11.second).entrySet()) {
                if (hashMap2.containsKey(entry2.getKey())) {
                    hashMap.put((UseCase) hashMap2.get(entry2.getKey()), (f2) entry2.getValue());
                }
            }
        }
        return hashMap;
    }

    private void w(Collection<UseCase> collection) {
        if (K()) {
            if (!M(collection)) {
                if (N(collection)) {
                    throw new IllegalArgumentException("Extensions are not supported for use with Ultra HDR image capture.");
                }
            } else {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
        }
        synchronized (this.f3161l) {
            if (!this.f3159j.isEmpty() && N(collection)) {
                throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
            }
        }
    }

    private d1 x() {
        return new d1.b().q("ImageCapture-Extra").e();
    }

    private androidx.camera.core.z1 y() {
        androidx.camera.core.z1 e10 = new z1.a().n("Preview-Extra").e();
        e10.o0(new z1.c() { // from class: a0.c
            @Override // androidx.camera.core.z1.c
            public final void a(t2 t2Var) {
                CameraUseCaseAdapter.Y(t2Var);
            }
        });
        return e10;
    }

    private h z(Collection<UseCase> collection, boolean z10) {
        synchronized (this.f3161l) {
            Set<UseCase> I = I(collection, z10);
            if (I.size() < 2 && (!K() || !O(I))) {
                return null;
            }
            h hVar = this.f3165p;
            if (hVar != null && hVar.k0().equals(I)) {
                h hVar2 = this.f3165p;
                Objects.requireNonNull(hVar2);
                return hVar2;
            } else if (!V(I)) {
                return null;
            } else {
                return new h(this.f3150a, this.f3151b, this.f3169t, this.f3170u, I, this.f3153d);
            }
        }
    }

    public void A() {
        synchronized (this.f3161l) {
            if (this.f3162m) {
                this.f3150a.i(new ArrayList(this.f3156g));
                CameraInternal cameraInternal = this.f3151b;
                if (cameraInternal != null) {
                    cameraInternal.i(new ArrayList(this.f3156g));
                }
                r();
                this.f3162m = false;
            }
        }
    }

    public a D() {
        return this.f3154e;
    }

    public s G() {
        return this.f3168s;
    }

    public List<UseCase> J() {
        ArrayList arrayList;
        synchronized (this.f3161l) {
            arrayList = new ArrayList(this.f3155f);
        }
        return arrayList;
    }

    public void Z(Collection<UseCase> collection) {
        boolean z10;
        synchronized (this.f3161l) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f3155f);
            linkedHashSet.removeAll(collection);
            CameraInternal cameraInternal = this.f3151b;
            boolean z11 = true;
            if (cameraInternal != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (cameraInternal == null) {
                z11 = false;
            }
            f0(linkedHashSet, z10, z11);
        }
    }

    @Override // androidx.camera.core.n
    public CameraControl b() {
        return this.f3166q;
    }

    public void b0(List<o> list) {
        synchronized (this.f3161l) {
            this.f3159j = list;
        }
    }

    @Override // androidx.camera.core.n
    public s c() {
        return this.f3167r;
    }

    public void d0(u2 u2Var) {
        synchronized (this.f3161l) {
            this.f3158i = u2Var;
        }
    }

    void f0(Collection<UseCase> collection, boolean z10, boolean z11) {
        Map<UseCase, f2> map;
        f2 f2Var;
        Config d10;
        synchronized (this.f3161l) {
            w(collection);
            if (!z10 && K() && O(collection)) {
                f0(collection, true, z11);
                return;
            }
            h z12 = z(collection, z10);
            UseCase t10 = t(collection, z12);
            Collection<UseCase> s10 = s(collection, t10, z12);
            ArrayList<UseCase> arrayList = new ArrayList(s10);
            arrayList.removeAll(this.f3156g);
            ArrayList<UseCase> arrayList2 = new ArrayList(s10);
            arrayList2.retainAll(this.f3156g);
            ArrayList<UseCase> arrayList3 = new ArrayList(this.f3156g);
            arrayList3.removeAll(s10);
            Map<UseCase, b> F = F(arrayList, this.f3160k.j(), this.f3153d);
            Map<UseCase, f2> emptyMap = Collections.emptyMap();
            try {
                Map<UseCase, b> map2 = F;
                Map<UseCase, f2> v10 = v(E(), this.f3150a.j(), arrayList, arrayList2, map2);
                if (this.f3151b != null) {
                    int E = E();
                    CameraInternal cameraInternal = this.f3151b;
                    Objects.requireNonNull(cameraInternal);
                    map = v10;
                    emptyMap = v(E, cameraInternal.j(), arrayList, arrayList2, map2);
                } else {
                    map = v10;
                }
                Map<UseCase, f2> map3 = emptyMap;
                g0(map, s10);
                e0(this.f3159j, s10, collection);
                for (UseCase useCase : arrayList3) {
                    useCase.W(this.f3150a);
                }
                this.f3150a.i(arrayList3);
                if (this.f3151b != null) {
                    for (UseCase useCase2 : arrayList3) {
                        CameraInternal cameraInternal2 = this.f3151b;
                        Objects.requireNonNull(cameraInternal2);
                        useCase2.W(cameraInternal2);
                    }
                    CameraInternal cameraInternal3 = this.f3151b;
                    Objects.requireNonNull(cameraInternal3);
                    cameraInternal3.i(arrayList3);
                }
                if (arrayList3.isEmpty()) {
                    for (UseCase useCase3 : arrayList2) {
                        if (map.containsKey(useCase3) && (d10 = (f2Var = map.get(useCase3)).d()) != null && L(f2Var, useCase3.x())) {
                            useCase3.Z(d10);
                            if (this.f3162m) {
                                this.f3150a.d(useCase3);
                                CameraInternal cameraInternal4 = this.f3151b;
                                if (cameraInternal4 != null) {
                                    Objects.requireNonNull(cameraInternal4);
                                    cameraInternal4.d(useCase3);
                                }
                            }
                        }
                    }
                }
                for (UseCase useCase4 : arrayList) {
                    Map<UseCase, b> map4 = map2;
                    b bVar = map4.get(useCase4);
                    Objects.requireNonNull(bVar);
                    CameraInternal cameraInternal5 = this.f3151b;
                    if (cameraInternal5 != null) {
                        CameraInternal cameraInternal6 = this.f3150a;
                        Objects.requireNonNull(cameraInternal5);
                        useCase4.b(cameraInternal6, cameraInternal5, bVar.f3171a, bVar.f3172b);
                        useCase4.Y((f2) i.g(map.get(useCase4)), map3.get(useCase4));
                    } else {
                        useCase4.b(this.f3150a, null, bVar.f3171a, bVar.f3172b);
                        useCase4.Y((f2) i.g(map.get(useCase4)), null);
                    }
                    map2 = map4;
                }
                if (this.f3162m) {
                    this.f3150a.h(arrayList);
                    CameraInternal cameraInternal7 = this.f3151b;
                    if (cameraInternal7 != null) {
                        Objects.requireNonNull(cameraInternal7);
                        cameraInternal7.h(arrayList);
                    }
                }
                for (UseCase useCase5 : arrayList) {
                    useCase5.I();
                }
                this.f3155f.clear();
                this.f3155f.addAll(collection);
                this.f3156g.clear();
                this.f3156g.addAll(s10);
                this.f3164o = t10;
                this.f3165p = z12;
            } catch (IllegalArgumentException e10) {
                if (!z10 && !K() && this.f3157h.c() != 2) {
                    f0(collection, true, z11);
                    return;
                }
                throw e10;
            }
        }
    }

    public void g(boolean z10) {
        this.f3150a.g(z10);
    }

    public void l(Collection<UseCase> collection) {
        boolean z10;
        synchronized (this.f3161l) {
            this.f3150a.m(this.f3160k);
            CameraInternal cameraInternal = this.f3151b;
            if (cameraInternal != null) {
                cameraInternal.m(this.f3160k);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f3155f);
            linkedHashSet.addAll(collection);
            try {
                CameraInternal cameraInternal2 = this.f3151b;
                boolean z11 = true;
                if (cameraInternal2 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (cameraInternal2 == null) {
                    z11 = false;
                }
                f0(linkedHashSet, z10, z11);
            } catch (IllegalArgumentException e10) {
                throw new CameraException(e10);
            }
        }
    }

    public void q() {
        synchronized (this.f3161l) {
            if (!this.f3162m) {
                if (!this.f3156g.isEmpty()) {
                    this.f3150a.m(this.f3160k);
                    CameraInternal cameraInternal = this.f3151b;
                    if (cameraInternal != null) {
                        cameraInternal.m(this.f3160k);
                    }
                }
                this.f3150a.h(this.f3156g);
                CameraInternal cameraInternal2 = this.f3151b;
                if (cameraInternal2 != null) {
                    cameraInternal2.h(this.f3156g);
                }
                a0();
                for (UseCase useCase : this.f3156g) {
                    useCase.I();
                }
                this.f3162m = true;
            }
        }
    }
}
