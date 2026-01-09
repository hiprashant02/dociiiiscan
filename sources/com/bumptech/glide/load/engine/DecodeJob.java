package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.engine.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import u3.a;
/* loaded from: classes.dex */
class DecodeJob<R> implements f.a, Runnable, Comparable<DecodeJob<?>>, a.f {
    private DataSource A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile com.bumptech.glide.load.engine.f C;
    private volatile boolean D;
    private volatile boolean E;
    private boolean F;

    /* renamed from: d  reason: collision with root package name */
    private final e f9588d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.core.util.f<DecodeJob<?>> f9589e;

    /* renamed from: h  reason: collision with root package name */
    private com.bumptech.glide.d f9592h;

    /* renamed from: i  reason: collision with root package name */
    private b3.b f9593i;

    /* renamed from: j  reason: collision with root package name */
    private Priority f9594j;

    /* renamed from: k  reason: collision with root package name */
    private m f9595k;

    /* renamed from: l  reason: collision with root package name */
    private int f9596l;

    /* renamed from: m  reason: collision with root package name */
    private int f9597m;

    /* renamed from: n  reason: collision with root package name */
    private i f9598n;

    /* renamed from: o  reason: collision with root package name */
    private b3.d f9599o;

    /* renamed from: p  reason: collision with root package name */
    private b<R> f9600p;

    /* renamed from: q  reason: collision with root package name */
    private int f9601q;

    /* renamed from: r  reason: collision with root package name */
    private Stage f9602r;

    /* renamed from: s  reason: collision with root package name */
    private RunReason f9603s;

    /* renamed from: t  reason: collision with root package name */
    private long f9604t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f9605u;

    /* renamed from: v  reason: collision with root package name */
    private Object f9606v;

    /* renamed from: w  reason: collision with root package name */
    private Thread f9607w;

    /* renamed from: x  reason: collision with root package name */
    private b3.b f9608x;

    /* renamed from: y  reason: collision with root package name */
    private b3.b f9609y;

    /* renamed from: z  reason: collision with root package name */
    private Object f9610z;

    /* renamed from: a  reason: collision with root package name */
    private final g<R> f9585a = new g<>();

    /* renamed from: b  reason: collision with root package name */
    private final List<Throwable> f9586b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final u3.c f9587c = u3.c.a();

    /* renamed from: f  reason: collision with root package name */
    private final d<?> f9590f = new d<>();

    /* renamed from: g  reason: collision with root package name */
    private final f f9591g = new f();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9611a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f9612b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f9613c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f9613c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9613c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f9612b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9612b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9612b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9612b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9612b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f9611a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9611a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9611a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b<R> {
        void c(t<R> tVar, DataSource dataSource, boolean z10);

        void d(GlideException glideException);

        void e(DecodeJob<?> decodeJob);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c<Z> implements h.a<Z> {

        /* renamed from: a  reason: collision with root package name */
        private final DataSource f9614a;

        c(DataSource dataSource) {
            this.f9614a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.h.a
        public t<Z> a(t<Z> tVar) {
            return DecodeJob.this.v(this.f9614a, tVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d<Z> {

        /* renamed from: a  reason: collision with root package name */
        private b3.b f9616a;

        /* renamed from: b  reason: collision with root package name */
        private b3.f<Z> f9617b;

        /* renamed from: c  reason: collision with root package name */
        private s<Z> f9618c;

        d() {
        }

        void a() {
            this.f9616a = null;
            this.f9617b = null;
            this.f9618c = null;
        }

        void b(e eVar, b3.d dVar) {
            u3.b.a("DecodeJob.encode");
            try {
                eVar.a().b(this.f9616a, new com.bumptech.glide.load.engine.e(this.f9617b, this.f9618c, dVar));
            } finally {
                this.f9618c.f();
                u3.b.e();
            }
        }

        boolean c() {
            if (this.f9618c != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(b3.b bVar, b3.f<X> fVar, s<X> sVar) {
            this.f9616a = bVar;
            this.f9617b = fVar;
            this.f9618c = sVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface e {
        e3.a a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        private boolean f9619a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9620b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f9621c;

        f() {
        }

        private boolean a(boolean z10) {
            if ((this.f9621c || z10 || this.f9620b) && this.f9619a) {
                return true;
            }
            return false;
        }

        synchronized boolean b() {
            this.f9620b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f9621c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f9619a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f9620b = false;
            this.f9619a = false;
            this.f9621c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob(e eVar, androidx.core.util.f<DecodeJob<?>> fVar) {
        this.f9588d = eVar;
        this.f9589e = fVar;
    }

    private <Data, ResourceType> t<R> A(Data data, DataSource dataSource, r<Data, ResourceType, R> rVar) {
        b3.d l10 = l(dataSource);
        com.bumptech.glide.load.data.e<Data> l11 = this.f9592h.i().l(data);
        try {
            return rVar.a(l11, l10, this.f9596l, this.f9597m, new c(dataSource));
        } finally {
            l11.b();
        }
    }

    private void B() {
        int i10 = a.f9611a[this.f9603s.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    i();
                    return;
                }
                throw new IllegalStateException("Unrecognized run reason: " + this.f9603s);
            }
            z();
            return;
        }
        this.f9602r = k(Stage.INITIALIZE);
        this.C = j();
        z();
    }

    private void C() {
        Throwable th2;
        this.f9587c.c();
        if (this.D) {
            if (this.f9586b.isEmpty()) {
                th2 = null;
            } else {
                List<Throwable> list = this.f9586b;
                th2 = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th2);
        }
        this.D = true;
    }

    private <Data> t<R> g(com.bumptech.glide.load.data.d<?> dVar, Data data, DataSource dataSource) {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long b10 = t3.g.b();
            t<R> h10 = h(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                o("Decoded result " + h10, b10);
            }
            return h10;
        } finally {
            dVar.b();
        }
    }

    private <Data> t<R> h(Data data, DataSource dataSource) {
        return A(data, dataSource, (r<Data, ?, R>) this.f9585a.h(data.getClass()));
    }

    private void i() {
        t<R> tVar;
        if (Log.isLoggable("DecodeJob", 2)) {
            long j10 = this.f9604t;
            p("Retrieved data", j10, "data: " + this.f9610z + ", cache key: " + this.f9608x + ", fetcher: " + this.B);
        }
        try {
            tVar = g(this.B, this.f9610z, this.A);
        } catch (GlideException e10) {
            e10.i(this.f9609y, this.A);
            this.f9586b.add(e10);
            tVar = null;
        }
        if (tVar != null) {
            r(tVar, this.A, this.F);
        } else {
            z();
        }
    }

    private com.bumptech.glide.load.engine.f j() {
        int i10 = a.f9612b[this.f9602r.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return null;
                    }
                    throw new IllegalStateException("Unrecognized stage: " + this.f9602r);
                }
                return new x(this.f9585a, this);
            }
            return new com.bumptech.glide.load.engine.c(this.f9585a, this);
        }
        return new u(this.f9585a, this);
    }

    private Stage k(Stage stage) {
        int i10 = a.f9612b[stage.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3 && i10 != 4) {
                    if (i10 == 5) {
                        if (this.f9598n.b()) {
                            return Stage.RESOURCE_CACHE;
                        }
                        return k(Stage.RESOURCE_CACHE);
                    }
                    throw new IllegalArgumentException("Unrecognized stage: " + stage);
                }
                return Stage.FINISHED;
            } else if (this.f9605u) {
                return Stage.FINISHED;
            } else {
                return Stage.SOURCE;
            }
        } else if (this.f9598n.a()) {
            return Stage.DATA_CACHE;
        } else {
            return k(Stage.DATA_CACHE);
        }
    }

    private b3.d l(DataSource dataSource) {
        boolean z10;
        b3.d dVar = this.f9599o;
        if (Build.VERSION.SDK_INT < 26) {
            return dVar;
        }
        if (dataSource != DataSource.RESOURCE_DISK_CACHE && !this.f9585a.x()) {
            z10 = false;
        } else {
            z10 = true;
        }
        b3.c<Boolean> cVar = com.bumptech.glide.load.resource.bitmap.u.f9876j;
        Boolean bool = (Boolean) dVar.c(cVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return dVar;
        }
        b3.d dVar2 = new b3.d();
        dVar2.d(this.f9599o);
        dVar2.f(cVar, Boolean.valueOf(z10));
        return dVar2;
    }

    private int m() {
        return this.f9594j.ordinal();
    }

    private void o(String str, long j10) {
        p(str, j10, null);
    }

    private void p(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(t3.g.a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f9595k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void q(t<R> tVar, DataSource dataSource, boolean z10) {
        C();
        this.f9600p.c(tVar, dataSource, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(t<R> tVar, DataSource dataSource, boolean z10) {
        s sVar;
        u3.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (tVar instanceof p) {
                ((p) tVar).a();
            }
            if (this.f9590f.c()) {
                tVar = s.d(tVar);
                sVar = tVar;
            } else {
                sVar = 0;
            }
            q(tVar, dataSource, z10);
            this.f9602r = Stage.ENCODE;
            if (this.f9590f.c()) {
                this.f9590f.b(this.f9588d, this.f9599o);
            }
            if (sVar != 0) {
                sVar.f();
            }
            t();
        } finally {
            u3.b.e();
        }
    }

    private void s() {
        C();
        this.f9600p.d(new GlideException("Failed to load resource", new ArrayList(this.f9586b)));
        u();
    }

    private void t() {
        if (this.f9591g.b()) {
            x();
        }
    }

    private void u() {
        if (this.f9591g.c()) {
            x();
        }
    }

    private void x() {
        this.f9591g.e();
        this.f9590f.a();
        this.f9585a.a();
        this.D = false;
        this.f9592h = null;
        this.f9593i = null;
        this.f9599o = null;
        this.f9594j = null;
        this.f9595k = null;
        this.f9600p = null;
        this.f9602r = null;
        this.C = null;
        this.f9607w = null;
        this.f9608x = null;
        this.f9610z = null;
        this.A = null;
        this.B = null;
        this.f9604t = 0L;
        this.E = false;
        this.f9606v = null;
        this.f9586b.clear();
        this.f9589e.a(this);
    }

    private void y(RunReason runReason) {
        this.f9603s = runReason;
        this.f9600p.e(this);
    }

    private void z() {
        this.f9607w = Thread.currentThread();
        this.f9604t = t3.g.b();
        boolean z10 = false;
        while (!this.E && this.C != null && !(z10 = this.C.a())) {
            this.f9602r = k(this.f9602r);
            this.C = j();
            if (this.f9602r == Stage.SOURCE) {
                y(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f9602r == Stage.FINISHED || this.E) && !z10) {
            s();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        Stage k10 = k(Stage.INITIALIZE);
        if (k10 != Stage.RESOURCE_CACHE && k10 != Stage.DATA_CACHE) {
            return false;
        }
        return true;
    }

    @Override // u3.a.f
    public u3.c a() {
        return this.f9587c;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b(b3.b bVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, b3.b bVar2) {
        this.f9608x = bVar;
        this.f9610z = obj;
        this.B = dVar;
        this.A = dataSource;
        this.f9609y = bVar2;
        boolean z10 = false;
        if (bVar != this.f9585a.c().get(0)) {
            z10 = true;
        }
        this.F = z10;
        if (Thread.currentThread() != this.f9607w) {
            y(RunReason.DECODE_DATA);
            return;
        }
        u3.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            i();
        } finally {
            u3.b.e();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void c(b3.b bVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.j(bVar, dataSource, dVar.a());
        this.f9586b.add(glideException);
        if (Thread.currentThread() != this.f9607w) {
            y(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            z();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d() {
        y(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    public void e() {
        this.E = true;
        com.bumptech.glide.load.engine.f fVar = this.C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: f */
    public int compareTo(DecodeJob<?> decodeJob) {
        int m10 = m() - decodeJob.m();
        if (m10 == 0) {
            return this.f9601q - decodeJob.f9601q;
        }
        return m10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob<R> n(com.bumptech.glide.d dVar, Object obj, m mVar, b3.b bVar, int i10, int i11, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, b3.g<?>> map, boolean z10, boolean z11, boolean z12, b3.d dVar2, b<R> bVar2, int i12) {
        this.f9585a.v(dVar, obj, bVar, i10, i11, iVar, cls, cls2, priority, dVar2, map, z10, z11, this.f9588d);
        this.f9592h = dVar;
        this.f9593i = bVar;
        this.f9594j = priority;
        this.f9595k = mVar;
        this.f9596l = i10;
        this.f9597m = i11;
        this.f9598n = iVar;
        this.f9605u = z12;
        this.f9599o = dVar2;
        this.f9600p = bVar2;
        this.f9601q = i12;
        this.f9603s = RunReason.INITIALIZE;
        this.f9606v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        u3.b.c("DecodeJob#run(reason=%s, model=%s)", this.f9603s, this.f9606v);
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                if (this.E) {
                    s();
                    if (dVar != null) {
                        dVar.b();
                    }
                    u3.b.e();
                    return;
                }
                B();
                if (dVar != null) {
                    dVar.b();
                }
                u3.b.e();
            } catch (com.bumptech.glide.load.engine.b e10) {
                throw e10;
            }
        }
    }

    <Z> t<Z> v(DataSource dataSource, t<Z> tVar) {
        t<Z> tVar2;
        b3.g<Z> gVar;
        EncodeStrategy encodeStrategy;
        b3.b dVar;
        Class<?> cls = tVar.get().getClass();
        b3.f<Z> fVar = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            b3.g<Z> s10 = this.f9585a.s(cls);
            gVar = s10;
            tVar2 = s10.a(this.f9592h, tVar, this.f9596l, this.f9597m);
        } else {
            tVar2 = tVar;
            gVar = null;
        }
        if (!tVar.equals(tVar2)) {
            tVar.recycle();
        }
        if (this.f9585a.w(tVar2)) {
            fVar = this.f9585a.n(tVar2);
            encodeStrategy = fVar.b(this.f9599o);
        } else {
            encodeStrategy = EncodeStrategy.NONE;
        }
        b3.f fVar2 = fVar;
        if (this.f9598n.d(!this.f9585a.y(this.f9608x), dataSource, encodeStrategy)) {
            if (fVar2 != null) {
                int i10 = a.f9613c[encodeStrategy.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        dVar = new v(this.f9585a.b(), this.f9608x, this.f9593i, this.f9596l, this.f9597m, gVar, cls, this.f9599o);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
                    }
                } else {
                    dVar = new com.bumptech.glide.load.engine.d(this.f9608x, this.f9593i);
                }
                s d10 = s.d(tVar2);
                this.f9590f.d(dVar, fVar2, d10);
                return d10;
            }
            throw new Registry.NoResultEncoderAvailableException(tVar2.get().getClass());
        }
        return tVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(boolean z10) {
        if (this.f9591g.d(z10)) {
            x();
        }
    }
}
