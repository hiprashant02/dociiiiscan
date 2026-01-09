package q1;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import com.google.api.client.http.HttpMethods;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import xj.e0;
import yj.m0;
import yj.q0;
import yj.r0;
/* compiled from: InvalidationTracker.kt */
/* loaded from: classes.dex */
public class n {

    /* renamed from: q  reason: collision with root package name */
    public static final a f50798q = new a(null);

    /* renamed from: r  reason: collision with root package name */
    private static final String[] f50799r = {"UPDATE", HttpMethods.DELETE, "INSERT"};

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f50800a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f50801b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<String>> f50802c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Integer> f50803d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f50804e;

    /* renamed from: f  reason: collision with root package name */
    private q1.c f50805f;

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f50806g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f50807h;

    /* renamed from: i  reason: collision with root package name */
    private volatile u1.m f50808i;

    /* renamed from: j  reason: collision with root package name */
    private final b f50809j;

    /* renamed from: k  reason: collision with root package name */
    private final l f50810k;

    /* renamed from: l  reason: collision with root package name */
    private final l.b<c, d> f50811l;

    /* renamed from: m  reason: collision with root package name */
    private q f50812m;

    /* renamed from: n  reason: collision with root package name */
    private final Object f50813n;

    /* renamed from: o  reason: collision with root package name */
    private final Object f50814o;

    /* renamed from: p  reason: collision with root package name */
    public final Runnable f50815p;

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final void a(u1.i database) {
            kotlin.jvm.internal.r.g(database, "database");
            if (database.h1()) {
                database.P();
            } else {
                database.B();
            }
        }

        public final String b(String tableName, String triggerType) {
            kotlin.jvm.internal.r.g(tableName, "tableName");
            kotlin.jvm.internal.r.g(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: e  reason: collision with root package name */
        public static final a f50816e = new a(null);

        /* renamed from: a  reason: collision with root package name */
        private final long[] f50817a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f50818b;

        /* renamed from: c  reason: collision with root package name */
        private final int[] f50819c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f50820d;

        /* compiled from: InvalidationTracker.kt */
        /* loaded from: classes.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
                this();
            }
        }

        public b(int i10) {
            this.f50817a = new long[i10];
            this.f50818b = new boolean[i10];
            this.f50819c = new int[i10];
        }

        public final int[] a() {
            boolean z10;
            synchronized (this) {
                if (!this.f50820d) {
                    return null;
                }
                long[] jArr = this.f50817a;
                int length = jArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    int i13 = 1;
                    if (jArr[i10] > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean[] zArr = this.f50818b;
                    if (z10 != zArr[i11]) {
                        int[] iArr = this.f50819c;
                        if (!z10) {
                            i13 = 2;
                        }
                        iArr[i11] = i13;
                    } else {
                        this.f50819c[i11] = 0;
                    }
                    zArr[i11] = z10;
                    i10++;
                    i11 = i12;
                }
                this.f50820d = false;
                return (int[]) this.f50819c.clone();
            }
        }

        public final boolean b(int... tableIds) {
            boolean z10;
            kotlin.jvm.internal.r.g(tableIds, "tableIds");
            synchronized (this) {
                z10 = false;
                for (int i10 : tableIds) {
                    long[] jArr = this.f50817a;
                    long j10 = jArr[i10];
                    jArr[i10] = 1 + j10;
                    if (j10 == 0) {
                        z10 = true;
                        this.f50820d = true;
                    }
                }
                e0 e0Var = e0.f54843a;
            }
            return z10;
        }

        public final boolean c(int... tableIds) {
            boolean z10;
            kotlin.jvm.internal.r.g(tableIds, "tableIds");
            synchronized (this) {
                z10 = false;
                for (int i10 : tableIds) {
                    long[] jArr = this.f50817a;
                    long j10 = jArr[i10];
                    jArr[i10] = j10 - 1;
                    if (j10 == 1) {
                        z10 = true;
                        this.f50820d = true;
                    }
                }
                e0 e0Var = e0.f54843a;
            }
            return z10;
        }

        public final void d() {
            synchronized (this) {
                Arrays.fill(this.f50818b, false);
                this.f50820d = true;
                e0 e0Var = e0.f54843a;
            }
        }
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        private final String[] f50821a;

        public c(String[] tables) {
            kotlin.jvm.internal.r.g(tables, "tables");
            this.f50821a = tables;
        }

        public final String[] a() {
            return this.f50821a;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(Set<String> set);
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final c f50822a;

        /* renamed from: b  reason: collision with root package name */
        private final int[] f50823b;

        /* renamed from: c  reason: collision with root package name */
        private final String[] f50824c;

        /* renamed from: d  reason: collision with root package name */
        private final Set<String> f50825d;

        public d(c observer, int[] tableIds, String[] tableNames) {
            boolean z10;
            kotlin.jvm.internal.r.g(observer, "observer");
            kotlin.jvm.internal.r.g(tableIds, "tableIds");
            kotlin.jvm.internal.r.g(tableNames, "tableNames");
            this.f50822a = observer;
            this.f50823b = tableIds;
            this.f50824c = tableNames;
            if (tableNames.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f50825d = z10 ^ true ? q0.c(tableNames[0]) : r0.d();
            if (tableIds.length == tableNames.length) {
                return;
            }
            throw new IllegalStateException("Check failed.".toString());
        }

        public final int[] a() {
            return this.f50823b;
        }

        public final void b(Set<Integer> invalidatedTablesIds) {
            Set<String> d10;
            Set b10;
            kotlin.jvm.internal.r.g(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.f50823b;
            int length = iArr.length;
            if (length == 0) {
                d10 = r0.d();
            } else {
                int i10 = 0;
                if (length != 1) {
                    b10 = q0.b();
                    int[] iArr2 = this.f50823b;
                    int length2 = iArr2.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                            b10.add(this.f50824c[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    d10 = q0.a(b10);
                } else {
                    d10 = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f50825d : r0.d();
                }
            }
            if (!d10.isEmpty()) {
                this.f50822a.c(d10);
            }
        }

        public final void c(String[] tables) {
            Set<String> d10;
            boolean x10;
            Set b10;
            String[] strArr;
            boolean x11;
            kotlin.jvm.internal.r.g(tables, "tables");
            int length = this.f50824c.length;
            if (length == 0) {
                d10 = r0.d();
            } else {
                boolean z10 = false;
                if (length != 1) {
                    b10 = q0.b();
                    for (String str : tables) {
                        for (String str2 : this.f50824c) {
                            x11 = kotlin.text.u.x(str2, str, true);
                            if (x11) {
                                b10.add(str2);
                            }
                        }
                    }
                    d10 = q0.a(b10);
                } else {
                    int length2 = tables.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            break;
                        }
                        x10 = kotlin.text.u.x(tables[i10], this.f50824c[0], true);
                        if (x10) {
                            z10 = true;
                            break;
                        }
                        i10++;
                    }
                    d10 = z10 ? this.f50825d : r0.d();
                }
            }
            if (!d10.isEmpty()) {
                this.f50822a.c(d10);
            }
        }
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class e extends c {

        /* renamed from: b  reason: collision with root package name */
        private final n f50826b;

        /* renamed from: c  reason: collision with root package name */
        private final WeakReference<c> f50827c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(n tracker, c delegate) {
            super(delegate.a());
            kotlin.jvm.internal.r.g(tracker, "tracker");
            kotlin.jvm.internal.r.g(delegate, "delegate");
            this.f50826b = tracker;
            this.f50827c = new WeakReference<>(delegate);
        }

        @Override // q1.n.c
        public void c(Set<String> tables) {
            kotlin.jvm.internal.r.g(tables, "tables");
            c cVar = this.f50827c.get();
            if (cVar == null) {
                this.f50826b.o(this);
            } else {
                cVar.c(tables);
            }
        }
    }

    /* compiled from: InvalidationTracker.kt */
    /* loaded from: classes.dex */
    public static final class f implements Runnable {
        f() {
        }

        private final Set<Integer> a() {
            Set b10;
            Set<Integer> a10;
            n nVar = n.this;
            b10 = q0.b();
            Cursor z10 = RoomDatabase.z(nVar.g(), new u1.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            try {
                Cursor cursor = z10;
                while (cursor.moveToNext()) {
                    b10.add(Integer.valueOf(cursor.getInt(0)));
                }
                e0 e0Var = e0.f54843a;
                hk.b.a(z10, null);
                a10 = q0.a(b10);
                if (!a10.isEmpty()) {
                    if (n.this.f() != null) {
                        u1.m f10 = n.this.f();
                        if (f10 != null) {
                            f10.I();
                        } else {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                }
                return a10;
            } finally {
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
            if (r0 != null) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
            r0.e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a2, code lost:
            if (r0 == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00ba, code lost:
            if (r0 == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00c2, code lost:
            if ((!r3.isEmpty()) == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00c4, code lost:
            r0 = r5.f50828a.h();
            r1 = r5.f50828a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00cc, code lost:
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00cd, code lost:
            r1 = r1.h().iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00d9, code lost:
            if (r1.hasNext() == false) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
            ((q1.n.d) ((java.util.Map.Entry) r1.next()).getValue()).b(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00eb, code lost:
            r1 = xj.e0.f54843a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00ed, code lost:
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00f2, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: q1.n.f.run():void");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(RoomDatabase database, Map<String, String> shadowTablesMap, Map<String, Set<String>> viewTables, String... tableNames) {
        Object h10;
        String str;
        kotlin.jvm.internal.r.g(database, "database");
        kotlin.jvm.internal.r.g(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.r.g(viewTables, "viewTables");
        kotlin.jvm.internal.r.g(tableNames, "tableNames");
        this.f50800a = database;
        this.f50801b = shadowTablesMap;
        this.f50802c = viewTables;
        this.f50806g = new AtomicBoolean(false);
        this.f50809j = new b(tableNames.length);
        this.f50810k = new l(database);
        this.f50811l = new l.b<>();
        this.f50813n = new Object();
        this.f50814o = new Object();
        this.f50803d = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = tableNames[i10];
            Locale US = Locale.US;
            kotlin.jvm.internal.r.f(US, "US");
            String lowerCase = str2.toLowerCase(US);
            kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.f50803d.put(lowerCase, Integer.valueOf(i10));
            String str3 = this.f50801b.get(tableNames[i10]);
            if (str3 != null) {
                kotlin.jvm.internal.r.f(US, "US");
                str = str3.toLowerCase(US);
                kotlin.jvm.internal.r.f(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr[i10] = lowerCase;
        }
        this.f50804e = strArr;
        for (Map.Entry<String, String> entry : this.f50801b.entrySet()) {
            Locale US2 = Locale.US;
            kotlin.jvm.internal.r.f(US2, "US");
            String lowerCase2 = entry.getValue().toLowerCase(US2);
            kotlin.jvm.internal.r.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f50803d.containsKey(lowerCase2)) {
                kotlin.jvm.internal.r.f(US2, "US");
                String lowerCase3 = entry.getKey().toLowerCase(US2);
                kotlin.jvm.internal.r.f(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                Map<String, Integer> map = this.f50803d;
                h10 = m0.h(map, lowerCase2);
                map.put(lowerCase3, h10);
            }
        }
        this.f50815p = new f();
    }

    private final String[] p(String[] strArr) {
        Set b10;
        Set a10;
        b10 = q0.b();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.f50802c;
            Locale US = Locale.US;
            kotlin.jvm.internal.r.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map<String, Set<String>> map2 = this.f50802c;
                kotlin.jvm.internal.r.f(US, "US");
                String lowerCase2 = str.toLowerCase(US);
                kotlin.jvm.internal.r.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Set<String> set = map2.get(lowerCase2);
                kotlin.jvm.internal.r.d(set);
                b10.addAll(set);
            } else {
                b10.add(str);
            }
        }
        a10 = q0.a(b10);
        Object[] array = a10.toArray(new String[0]);
        kotlin.jvm.internal.r.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    private final void s(u1.i iVar, int i10) {
        iVar.G("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f50804e[i10];
        for (String str2 : f50799r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + f50798q.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i10 + " AND invalidated = 0; END";
            kotlin.jvm.internal.r.f(str3, "StringBuilder().apply(builderAction).toString()");
            iVar.G(str3);
        }
    }

    private final void t(u1.i iVar, int i10) {
        String[] strArr;
        String str = this.f50804e[i10];
        for (String str2 : f50799r) {
            String str3 = "DROP TRIGGER IF EXISTS " + f50798q.b(str, str2);
            kotlin.jvm.internal.r.f(str3, "StringBuilder().apply(builderAction).toString()");
            iVar.G(str3);
        }
    }

    private final String[] w(String[] strArr) {
        String[] p10 = p(strArr);
        for (String str : p10) {
            Map<String, Integer> map = this.f50803d;
            Locale US = Locale.US;
            kotlin.jvm.internal.r.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!map.containsKey(lowerCase)) {
                throw new IllegalArgumentException(("There is no table with name " + str).toString());
            }
        }
        return p10;
    }

    public void b(c observer) {
        int[] h02;
        d f10;
        kotlin.jvm.internal.r.g(observer, "observer");
        String[] p10 = p(observer.a());
        ArrayList arrayList = new ArrayList(p10.length);
        for (String str : p10) {
            Map<String, Integer> map = this.f50803d;
            Locale US = Locale.US;
            kotlin.jvm.internal.r.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = map.get(lowerCase);
            if (num != null) {
                arrayList.add(Integer.valueOf(num.intValue()));
            } else {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        h02 = yj.z.h0(arrayList);
        d dVar = new d(observer, h02, p10);
        synchronized (this.f50811l) {
            f10 = this.f50811l.f(observer, dVar);
        }
        if (f10 == null && this.f50809j.b(Arrays.copyOf(h02, h02.length))) {
            u();
        }
    }

    public void c(c observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        b(new e(this, observer));
    }

    public <T> LiveData<T> d(String[] tableNames, boolean z10, Callable<T> computeFunction) {
        kotlin.jvm.internal.r.g(tableNames, "tableNames");
        kotlin.jvm.internal.r.g(computeFunction, "computeFunction");
        return this.f50810k.a(w(tableNames), z10, computeFunction);
    }

    public final boolean e() {
        if (!this.f50800a.x()) {
            return false;
        }
        if (!this.f50807h) {
            this.f50800a.m().H0();
        }
        if (!this.f50807h) {
            Log.e("ROOM", "database is not initialized even though it is open");
            return false;
        }
        return true;
    }

    public final u1.m f() {
        return this.f50808i;
    }

    public final RoomDatabase g() {
        return this.f50800a;
    }

    public final l.b<c, d> h() {
        return this.f50811l;
    }

    public final AtomicBoolean i() {
        return this.f50806g;
    }

    public final Map<String, Integer> j() {
        return this.f50803d;
    }

    public final void k(u1.i database) {
        kotlin.jvm.internal.r.g(database, "database");
        synchronized (this.f50814o) {
            if (this.f50807h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.G("PRAGMA temp_store = MEMORY;");
            database.G("PRAGMA recursive_triggers='ON';");
            database.G("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            v(database);
            this.f50808i = database.r0("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.f50807h = true;
            e0 e0Var = e0.f54843a;
        }
    }

    public final void l(String... tables) {
        kotlin.jvm.internal.r.g(tables, "tables");
        synchronized (this.f50811l) {
            Iterator<Map.Entry<K, V>> it2 = this.f50811l.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                kotlin.jvm.internal.r.f(entry, "(observer, wrapper)");
                d dVar = (d) entry.getValue();
                if (!((c) entry.getKey()).b()) {
                    dVar.c(tables);
                }
            }
            e0 e0Var = e0.f54843a;
        }
    }

    public final void m() {
        synchronized (this.f50814o) {
            this.f50807h = false;
            this.f50809j.d();
            e0 e0Var = e0.f54843a;
        }
    }

    public void n() {
        if (this.f50806g.compareAndSet(false, true)) {
            q1.c cVar = this.f50805f;
            if (cVar != null) {
                cVar.j();
            }
            this.f50800a.n().execute(this.f50815p);
        }
    }

    public void o(c observer) {
        d g10;
        kotlin.jvm.internal.r.g(observer, "observer");
        synchronized (this.f50811l) {
            g10 = this.f50811l.g(observer);
        }
        if (g10 != null) {
            b bVar = this.f50809j;
            int[] a10 = g10.a();
            if (bVar.c(Arrays.copyOf(a10, a10.length))) {
                u();
            }
        }
    }

    public final void q(q1.c autoCloser) {
        kotlin.jvm.internal.r.g(autoCloser, "autoCloser");
        this.f50805f = autoCloser;
        autoCloser.m(new m(this));
    }

    public final void r(Context context, String name, Intent serviceIntent) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(serviceIntent, "serviceIntent");
        this.f50812m = new q(context, name, serviceIntent, this, this.f50800a.n());
    }

    public final void u() {
        if (!this.f50800a.x()) {
            return;
        }
        v(this.f50800a.m().H0());
    }

    public final void v(u1.i database) {
        kotlin.jvm.internal.r.g(database, "database");
        if (database.U0()) {
            return;
        }
        try {
            Lock k10 = this.f50800a.k();
            k10.lock();
            synchronized (this.f50813n) {
                int[] a10 = this.f50809j.a();
                if (a10 == null) {
                    k10.unlock();
                    return;
                }
                f50798q.a(database);
                int length = a10.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = a10[i10];
                    int i13 = i11 + 1;
                    if (i12 != 1) {
                        if (i12 == 2) {
                            t(database, i11);
                        }
                    } else {
                        s(database, i11);
                    }
                    i10++;
                    i11 = i13;
                }
                database.N();
                database.R();
                e0 e0Var = e0.f54843a;
                k10.unlock();
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        }
    }
}
