package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import jk.l;
import kotlin.jvm.internal.r;
import q1.a0;
import q1.d0;
import q1.n;
import q1.s;
import q1.z;
import u1.i;
import u1.j;
import u1.m;
import yj.m0;
import yj.r0;
/* compiled from: RoomDatabase.kt */
/* loaded from: classes.dex */
public abstract class RoomDatabase {

    /* renamed from: o  reason: collision with root package name */
    public static final c f6530o = new c(null);

    /* renamed from: a  reason: collision with root package name */
    protected volatile i f6531a;

    /* renamed from: b  reason: collision with root package name */
    private Executor f6532b;

    /* renamed from: c  reason: collision with root package name */
    private Executor f6533c;

    /* renamed from: d  reason: collision with root package name */
    private j f6534d;

    /* renamed from: f  reason: collision with root package name */
    private boolean f6536f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f6537g;

    /* renamed from: h  reason: collision with root package name */
    protected List<? extends b> f6538h;

    /* renamed from: k  reason: collision with root package name */
    private q1.c f6541k;

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, Object> f6543m;

    /* renamed from: n  reason: collision with root package name */
    private final Map<Class<?>, Object> f6544n;

    /* renamed from: e  reason: collision with root package name */
    private final n f6535e = g();

    /* renamed from: i  reason: collision with root package name */
    private Map<Class<? extends r1.a>, r1.a> f6539i = new LinkedHashMap();

    /* renamed from: j  reason: collision with root package name */
    private final ReentrantReadWriteLock f6540j = new ReentrantReadWriteLock();

    /* renamed from: l  reason: collision with root package name */
    private final ThreadLocal<Integer> f6542l = new ThreadLocal<>();

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean isLowRamDevice(ActivityManager activityManager) {
            return u1.c.b(activityManager);
        }

        public final JournalMode resolve$room_runtime_release(Context context) {
            r.g(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            r.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            if (!isLowRamDevice((ActivityManager) systemService)) {
                return WRITE_AHEAD_LOGGING;
            }
            return TRUNCATE;
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static class a<T extends RoomDatabase> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f6545a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f6546b;

        /* renamed from: c  reason: collision with root package name */
        private final String f6547c;

        /* renamed from: d  reason: collision with root package name */
        private final List<b> f6548d;

        /* renamed from: e  reason: collision with root package name */
        private final List<Object> f6549e;

        /* renamed from: f  reason: collision with root package name */
        private List<r1.a> f6550f;

        /* renamed from: g  reason: collision with root package name */
        private Executor f6551g;

        /* renamed from: h  reason: collision with root package name */
        private Executor f6552h;

        /* renamed from: i  reason: collision with root package name */
        private j.c f6553i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f6554j;

        /* renamed from: k  reason: collision with root package name */
        private JournalMode f6555k;

        /* renamed from: l  reason: collision with root package name */
        private Intent f6556l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f6557m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f6558n;

        /* renamed from: o  reason: collision with root package name */
        private long f6559o;

        /* renamed from: p  reason: collision with root package name */
        private TimeUnit f6560p;

        /* renamed from: q  reason: collision with root package name */
        private final d f6561q;

        /* renamed from: r  reason: collision with root package name */
        private Set<Integer> f6562r;

        /* renamed from: s  reason: collision with root package name */
        private Set<Integer> f6563s;

        /* renamed from: t  reason: collision with root package name */
        private String f6564t;

        /* renamed from: u  reason: collision with root package name */
        private File f6565u;

        /* renamed from: v  reason: collision with root package name */
        private Callable<InputStream> f6566v;

        public a(Context context, Class<T> klass, String str) {
            r.g(context, "context");
            r.g(klass, "klass");
            this.f6545a = context;
            this.f6546b = klass;
            this.f6547c = str;
            this.f6548d = new ArrayList();
            this.f6549e = new ArrayList();
            this.f6550f = new ArrayList();
            this.f6555k = JournalMode.AUTOMATIC;
            this.f6557m = true;
            this.f6559o = -1L;
            this.f6561q = new d();
            this.f6562r = new LinkedHashSet();
        }

        public a<T> a(b callback) {
            r.g(callback, "callback");
            this.f6548d.add(callback);
            return this;
        }

        public a<T> b(r1.b... migrations) {
            r.g(migrations, "migrations");
            if (this.f6563s == null) {
                this.f6563s = new HashSet();
            }
            for (r1.b bVar : migrations) {
                Set<Integer> set = this.f6563s;
                r.d(set);
                set.add(Integer.valueOf(bVar.f51309a));
                Set<Integer> set2 = this.f6563s;
                r.d(set2);
                set2.add(Integer.valueOf(bVar.f51310b));
            }
            this.f6561q.b((r1.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public a<T> c() {
            this.f6554j = true;
            return this;
        }

        public T d() {
            int i10;
            int i11;
            int i12;
            Executor executor = this.f6551g;
            if (executor == null && this.f6552h == null) {
                Executor g10 = k.c.g();
                this.f6552h = g10;
                this.f6551g = g10;
            } else if (executor != null && this.f6552h == null) {
                this.f6552h = executor;
            } else if (executor == null) {
                this.f6551g = this.f6552h;
            }
            Set<Integer> set = this.f6563s;
            boolean z10 = true;
            if (set != null) {
                r.d(set);
                for (Integer num : set) {
                    int intValue = num.intValue();
                    if (!(!this.f6562r.contains(Integer.valueOf(intValue)))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + intValue).toString());
                    }
                }
            }
            q1.e eVar = this.f6553i;
            if (eVar == null) {
                eVar = new v1.d();
            }
            if (eVar != null) {
                if (this.f6559o > 0) {
                    if (this.f6547c != null) {
                        long j10 = this.f6559o;
                        TimeUnit timeUnit = this.f6560p;
                        if (timeUnit != null) {
                            Executor executor2 = this.f6551g;
                            if (executor2 != null) {
                                eVar = new q1.e(eVar, new q1.c(j10, timeUnit, executor2));
                            } else {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                        } else {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.".toString());
                    }
                }
                String str = this.f6564t;
                if (str != null || this.f6565u != null || this.f6566v != null) {
                    if (this.f6547c != null) {
                        if (str == null) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                        File file = this.f6565u;
                        if (file == null) {
                            i11 = 0;
                        } else {
                            i11 = 1;
                        }
                        Callable<InputStream> callable = this.f6566v;
                        if (callable == null) {
                            i12 = 0;
                        } else {
                            i12 = 1;
                        }
                        if (i10 + i11 + i12 != 1) {
                            z10 = false;
                        }
                        if (z10) {
                            eVar = new a0(str, file, callable, eVar);
                        } else {
                            throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.".toString());
                    }
                }
            } else {
                eVar = null;
            }
            a0 a0Var = eVar;
            if (a0Var != null) {
                Context context = this.f6545a;
                String str2 = this.f6547c;
                d dVar = this.f6561q;
                List<b> list = this.f6548d;
                boolean z11 = this.f6554j;
                JournalMode resolve$room_runtime_release = this.f6555k.resolve$room_runtime_release(context);
                Executor executor3 = this.f6551g;
                if (executor3 != null) {
                    Executor executor4 = this.f6552h;
                    if (executor4 != null) {
                        q1.f fVar = new q1.f(context, str2, a0Var, dVar, list, z11, resolve$room_runtime_release, executor3, executor4, this.f6556l, this.f6557m, this.f6558n, this.f6562r, this.f6564t, this.f6565u, this.f6566v, null, this.f6549e, this.f6550f);
                        T t10 = (T) s.b(this.f6546b, "_Impl");
                        t10.s(fVar);
                        return t10;
                    }
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        public a<T> e() {
            this.f6557m = false;
            this.f6558n = true;
            return this;
        }

        public a<T> f(j.c cVar) {
            this.f6553i = cVar;
            return this;
        }

        public a<T> g(Executor executor) {
            r.g(executor, "executor");
            this.f6551g = executor;
            return this;
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static abstract class b {
        public void a(i db2) {
            r.g(db2, "db");
        }

        public void b(i db2) {
            r.g(db2, "db");
        }

        public void c(i db2) {
            r.g(db2, "db");
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Integer, TreeMap<Integer, r1.b>> f6567a = new LinkedHashMap();

        private final void a(r1.b bVar) {
            int i10 = bVar.f51309a;
            int i11 = bVar.f51310b;
            Map<Integer, TreeMap<Integer, r1.b>> map = this.f6567a;
            Integer valueOf = Integer.valueOf(i10);
            TreeMap<Integer, r1.b> treeMap = map.get(valueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(valueOf, treeMap);
            }
            TreeMap<Integer, r1.b> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + bVar);
            }
            treeMap2.put(Integer.valueOf(i11), bVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
            if (r6 <= r12) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
            if (r6 < r11) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0059, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.util.List<r1.b> e(java.util.List<r1.b> r9, boolean r10, int r11, int r12) {
            /*
                r8 = this;
            L0:
                r0 = 1
                r1 = 0
                if (r10 == 0) goto L7
                if (r11 >= r12) goto Lb
                goto L9
            L7:
                if (r11 <= r12) goto Lb
            L9:
                r2 = r0
                goto Lc
            Lb:
                r2 = r1
            Lc:
                if (r2 == 0) goto L6e
                java.util.Map<java.lang.Integer, java.util.TreeMap<java.lang.Integer, r1.b>> r2 = r8.f6567a
                java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
                java.lang.Object r2 = r2.get(r3)
                java.util.TreeMap r2 = (java.util.TreeMap) r2
                r3 = 0
                if (r2 != 0) goto L1e
                return r3
            L1e:
                if (r10 == 0) goto L25
                java.util.NavigableSet r4 = r2.descendingKeySet()
                goto L29
            L25:
                java.util.Set r4 = r2.keySet()
            L29:
                java.util.Iterator r4 = r4.iterator()
            L2d:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L6a
                java.lang.Object r5 = r4.next()
                java.lang.Integer r5 = (java.lang.Integer) r5
                java.lang.String r6 = "targetVersion"
                if (r10 == 0) goto L4b
                int r7 = r11 + 1
                kotlin.jvm.internal.r.f(r5, r6)
                int r6 = r5.intValue()
                if (r7 > r6) goto L58
                if (r6 > r12) goto L58
                goto L56
            L4b:
                kotlin.jvm.internal.r.f(r5, r6)
                int r6 = r5.intValue()
                if (r12 > r6) goto L58
                if (r6 >= r11) goto L58
            L56:
                r6 = r0
                goto L59
            L58:
                r6 = r1
            L59:
                if (r6 == 0) goto L2d
                java.lang.Object r11 = r2.get(r5)
                kotlin.jvm.internal.r.d(r11)
                r9.add(r11)
                int r11 = r5.intValue()
                goto L6b
            L6a:
                r0 = r1
            L6b:
                if (r0 != 0) goto L0
                return r3
            L6e:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.d.e(java.util.List, boolean, int, int):java.util.List");
        }

        public void b(r1.b... migrations) {
            r.g(migrations, "migrations");
            for (r1.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int i10, int i11) {
            Map<Integer, Map<Integer, r1.b>> f10 = f();
            if (f10.containsKey(Integer.valueOf(i10))) {
                Map<Integer, r1.b> map = f10.get(Integer.valueOf(i10));
                if (map == null) {
                    map = m0.g();
                }
                return map.containsKey(Integer.valueOf(i11));
            }
            return false;
        }

        public List<r1.b> d(int i10, int i11) {
            boolean z10;
            List<r1.b> j10;
            if (i10 == i11) {
                j10 = yj.r.j();
                return j10;
            }
            if (i11 > i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            return e(new ArrayList(), z10, i10, i11);
        }

        public Map<Integer, Map<Integer, r1.b>> f() {
            return this.f6567a;
        }
    }

    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static abstract class e {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static final class f extends kotlin.jvm.internal.s implements l<i, Object> {
        f() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final Object invoke(i it2) {
            r.g(it2, "it");
            RoomDatabase.this.t();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomDatabase.kt */
    /* loaded from: classes.dex */
    public static final class g extends kotlin.jvm.internal.s implements l<i, Object> {
        g() {
            super(1);
        }

        @Override // jk.l
        /* renamed from: a */
        public final Object invoke(i it2) {
            r.g(it2, "it");
            RoomDatabase.this.u();
            return null;
        }
    }

    public RoomDatabase() {
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        r.f(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f6543m = synchronizedMap;
        this.f6544n = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T D(Class<T> cls, j jVar) {
        if (cls.isInstance(jVar)) {
            return jVar;
        }
        if (jVar instanceof q1.g) {
            return (T) D(cls, ((q1.g) jVar).b());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        c();
        i H0 = m().H0();
        l().v(H0);
        if (H0.h1()) {
            H0.P();
        } else {
            H0.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        m().H0().R();
        if (!r()) {
            l().n();
        }
    }

    public static /* synthetic */ Cursor z(RoomDatabase roomDatabase, u1.l lVar, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                cancellationSignal = null;
            }
            return roomDatabase.y(lVar, cancellationSignal);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
    }

    public <V> V A(Callable<V> body) {
        r.g(body, "body");
        e();
        try {
            V call = body.call();
            C();
            return call;
        } finally {
            i();
        }
    }

    public void B(Runnable body) {
        r.g(body, "body");
        e();
        try {
            body.run();
            C();
        } finally {
            i();
        }
    }

    public void C() {
        m().H0().N();
    }

    public void c() {
        if (this.f6536f || (!w())) {
            return;
        }
        throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
    }

    public void d() {
        boolean z10;
        if (!r() && this.f6542l.get() != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
    }

    public void e() {
        c();
        q1.c cVar = this.f6541k;
        if (cVar == null) {
            t();
        } else {
            cVar.g(new f());
        }
    }

    public m f(String sql) {
        r.g(sql, "sql");
        c();
        d();
        return m().H0().r0(sql);
    }

    protected abstract n g();

    protected abstract j h(q1.f fVar);

    public void i() {
        q1.c cVar = this.f6541k;
        if (cVar == null) {
            u();
        } else {
            cVar.g(new g());
        }
    }

    public List<r1.b> j(Map<Class<? extends r1.a>, r1.a> autoMigrationSpecs) {
        List<r1.b> j10;
        r.g(autoMigrationSpecs, "autoMigrationSpecs");
        j10 = yj.r.j();
        return j10;
    }

    public final Lock k() {
        ReentrantReadWriteLock.ReadLock readLock = this.f6540j.readLock();
        r.f(readLock, "readWriteLock.readLock()");
        return readLock;
    }

    public n l() {
        return this.f6535e;
    }

    public j m() {
        j jVar = this.f6534d;
        if (jVar == null) {
            r.x("internalOpenHelper");
            return null;
        }
        return jVar;
    }

    public Executor n() {
        Executor executor = this.f6532b;
        if (executor == null) {
            r.x("internalQueryExecutor");
            return null;
        }
        return executor;
    }

    public Set<Class<? extends r1.a>> o() {
        Set<Class<? extends r1.a>> d10;
        d10 = r0.d();
        return d10;
    }

    protected Map<Class<?>, List<Class<?>>> p() {
        Map<Class<?>, List<Class<?>>> g10;
        g10 = m0.g();
        return g10;
    }

    public Executor q() {
        Executor executor = this.f6533c;
        if (executor == null) {
            r.x("internalTransactionExecutor");
            return null;
        }
        return executor;
    }

    public boolean r() {
        return m().H0().U0();
    }

    public void s(q1.f configuration) {
        boolean z10;
        boolean z11;
        r.g(configuration, "configuration");
        this.f6534d = h(configuration);
        Set<Class<? extends r1.a>> o10 = o();
        BitSet bitSet = new BitSet();
        Iterator<Class<? extends r1.a>> it2 = o10.iterator();
        while (true) {
            boolean z12 = true;
            int i10 = -1;
            if (it2.hasNext()) {
                Class<? extends r1.a> next = it2.next();
                int size = configuration.f50791r.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (next.isAssignableFrom(configuration.f50791r.get(size).getClass())) {
                            bitSet.set(size);
                            i10 = size;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    z12 = false;
                }
                if (z12) {
                    this.f6539i.put(next, configuration.f50791r.get(i10));
                } else {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
            } else {
                int size2 = configuration.f50791r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (bitSet.get(size2)) {
                            if (i12 < 0) {
                                break;
                            }
                            size2 = i12;
                        } else {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                        }
                    }
                }
                for (r1.b bVar : j(this.f6539i)) {
                    if (!configuration.f50777d.c(bVar.f51309a, bVar.f51310b)) {
                        configuration.f50777d.b(bVar);
                    }
                }
                z zVar = (z) D(z.class, m());
                if (zVar != null) {
                    zVar.f(configuration);
                }
                q1.d dVar = (q1.d) D(q1.d.class, m());
                if (dVar != null) {
                    this.f6541k = dVar.f50743b;
                    l().q(dVar.f50743b);
                }
                if (configuration.f50780g == JournalMode.WRITE_AHEAD_LOGGING) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                m().setWriteAheadLoggingEnabled(z10);
                this.f6538h = configuration.f50778e;
                this.f6532b = configuration.f50781h;
                this.f6533c = new d0(configuration.f50782i);
                this.f6536f = configuration.f50779f;
                this.f6537g = z10;
                if (configuration.f50783j != null) {
                    if (configuration.f50775b != null) {
                        l().r(configuration.f50774a, configuration.f50775b, configuration.f50783j);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                Map<Class<?>, List<Class<?>>> p10 = p();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry<Class<?>, List<Class<?>>> entry : p10.entrySet()) {
                    Class<?> key = entry.getKey();
                    for (Class<?> cls : entry.getValue()) {
                        int size3 = configuration.f50790q.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i13 = size3 - 1;
                                if (cls.isAssignableFrom(configuration.f50790q.get(size3).getClass())) {
                                    bitSet2.set(size3);
                                    break;
                                } else if (i13 < 0) {
                                    break;
                                } else {
                                    size3 = i13;
                                }
                            }
                        }
                        size3 = -1;
                        if (size3 >= 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            this.f6544n.put(cls, configuration.f50790q.get(size3));
                        } else {
                            throw new IllegalArgumentException(("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                    }
                }
                int size4 = configuration.f50790q.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i14 = size4 - 1;
                    if (bitSet2.get(size4)) {
                        if (i14 >= 0) {
                            size4 = i14;
                        } else {
                            return;
                        }
                    } else {
                        throw new IllegalArgumentException("Unexpected type converter " + configuration.f50790q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(i db2) {
        r.g(db2, "db");
        l().k(db2);
    }

    public final boolean w() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public boolean x() {
        Boolean bool;
        boolean isOpen;
        q1.c cVar = this.f6541k;
        if (cVar != null) {
            isOpen = cVar.l();
        } else {
            i iVar = this.f6531a;
            if (iVar != null) {
                isOpen = iVar.isOpen();
            } else {
                bool = null;
                return r.b(bool, Boolean.TRUE);
            }
        }
        bool = Boolean.valueOf(isOpen);
        return r.b(bool, Boolean.TRUE);
    }

    public Cursor y(u1.l query, CancellationSignal cancellationSignal) {
        r.g(query, "query");
        c();
        d();
        if (cancellationSignal != null) {
            return m().H0().d1(query, cancellationSignal);
        }
        return m().H0().y0(query);
    }
}
