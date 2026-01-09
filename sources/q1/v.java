package q1;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import xj.e0;
/* compiled from: RoomSQLiteQuery.kt */
/* loaded from: classes.dex */
public final class v implements u1.l, u1.k {

    /* renamed from: i  reason: collision with root package name */
    public static final a f50858i = new a(null);

    /* renamed from: j  reason: collision with root package name */
    public static final TreeMap<Integer, v> f50859j = new TreeMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f50860a;

    /* renamed from: b  reason: collision with root package name */
    private volatile String f50861b;

    /* renamed from: c  reason: collision with root package name */
    public final long[] f50862c;

    /* renamed from: d  reason: collision with root package name */
    public final double[] f50863d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f50864e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[][] f50865f;

    /* renamed from: g  reason: collision with root package name */
    private final int[] f50866g;

    /* renamed from: h  reason: collision with root package name */
    private int f50867h;

    /* compiled from: RoomSQLiteQuery.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final v a(String query, int i10) {
            kotlin.jvm.internal.r.g(query, "query");
            TreeMap<Integer, v> treeMap = v.f50859j;
            synchronized (treeMap) {
                Map.Entry<Integer, v> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (ceilingEntry != null) {
                    treeMap.remove(ceilingEntry.getKey());
                    v sqliteQuery = ceilingEntry.getValue();
                    sqliteQuery.k(query, i10);
                    kotlin.jvm.internal.r.f(sqliteQuery, "sqliteQuery");
                    return sqliteQuery;
                }
                e0 e0Var = e0.f54843a;
                v vVar = new v(i10, null);
                vVar.k(query, i10);
                return vVar;
            }
        }

        public final void b() {
            TreeMap<Integer, v> treeMap = v.f50859j;
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it2 = treeMap.descendingKeySet().iterator();
                kotlin.jvm.internal.r.f(it2, "queryPool.descendingKeySet().iterator()");
                while (true) {
                    int i10 = size - 1;
                    if (size > 0) {
                        it2.next();
                        it2.remove();
                        size = i10;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public /* synthetic */ v(int i10, kotlin.jvm.internal.j jVar) {
        this(i10);
    }

    public static final v d(String str, int i10) {
        return f50858i.a(str, i10);
    }

    @Override // u1.k
    public void F0(int i10, byte[] value) {
        kotlin.jvm.internal.r.g(value, "value");
        this.f50866g[i10] = 5;
        this.f50865f[i10] = value;
    }

    @Override // u1.k
    public void S0(int i10) {
        this.f50866g[i10] = 1;
    }

    @Override // u1.l
    public String b() {
        String str = this.f50861b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // u1.l
    public void c(u1.k statement) {
        kotlin.jvm.internal.r.g(statement, "statement");
        int f10 = f();
        if (1 <= f10) {
            int i10 = 1;
            while (true) {
                int i11 = this.f50866g[i10];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                if (i11 == 5) {
                                    byte[] bArr = this.f50865f[i10];
                                    if (bArr != null) {
                                        statement.F0(i10, bArr);
                                    } else {
                                        throw new IllegalArgumentException("Required value was null.".toString());
                                    }
                                }
                            } else {
                                String str = this.f50864e[i10];
                                if (str != null) {
                                    statement.m0(i10, str);
                                } else {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                            }
                        } else {
                            statement.i(i10, this.f50863d[i10]);
                        }
                    } else {
                        statement.z0(i10, this.f50862c[i10]);
                    }
                } else {
                    statement.S0(i10);
                }
                if (i10 != f10) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public int f() {
        return this.f50867h;
    }

    @Override // u1.k
    public void i(int i10, double d10) {
        this.f50866g[i10] = 3;
        this.f50863d[i10] = d10;
    }

    public final void k(String query, int i10) {
        kotlin.jvm.internal.r.g(query, "query");
        this.f50861b = query;
        this.f50867h = i10;
    }

    @Override // u1.k
    public void m0(int i10, String value) {
        kotlin.jvm.internal.r.g(value, "value");
        this.f50866g[i10] = 4;
        this.f50864e[i10] = value;
    }

    public final void release() {
        TreeMap<Integer, v> treeMap = f50859j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f50860a), this);
            f50858i.b();
            e0 e0Var = e0.f54843a;
        }
    }

    @Override // u1.k
    public void z0(int i10, long j10) {
        this.f50866g[i10] = 2;
        this.f50862c[i10] = j10;
    }

    private v(int i10) {
        this.f50860a = i10;
        int i11 = i10 + 1;
        this.f50866g = new int[i11];
        this.f50862c = new long[i11];
        this.f50863d = new double[i11];
        this.f50864e = new String[i11];
        this.f50865f = new byte[i11];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
