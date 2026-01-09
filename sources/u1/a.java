package u1;

import kotlin.jvm.internal.r;
/* compiled from: SimpleSQLiteQuery.kt */
/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: c  reason: collision with root package name */
    public static final C0712a f53259c = new C0712a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f53260a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f53261b;

    /* compiled from: SimpleSQLiteQuery.kt */
    /* renamed from: u1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0712a {
        private C0712a() {
        }

        public /* synthetic */ C0712a(kotlin.jvm.internal.j jVar) {
            this();
        }

        private final void a(k kVar, int i10, Object obj) {
            long j10;
            if (obj == null) {
                kVar.S0(i10);
            } else if (obj instanceof byte[]) {
                kVar.F0(i10, (byte[]) obj);
            } else if (obj instanceof Float) {
                kVar.i(i10, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                kVar.i(i10, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                kVar.z0(i10, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                kVar.z0(i10, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                kVar.z0(i10, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                kVar.z0(i10, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                kVar.m0(i10, (String) obj);
            } else if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    j10 = 1;
                } else {
                    j10 = 0;
                }
                kVar.z0(i10, j10);
            } else {
                throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
            }
        }

        public final void b(k statement, Object[] objArr) {
            r.g(statement, "statement");
            if (objArr == null) {
                return;
            }
            int length = objArr.length;
            int i10 = 0;
            while (i10 < length) {
                Object obj = objArr[i10];
                i10++;
                a(statement, i10, obj);
            }
        }
    }

    public a(String query, Object[] objArr) {
        r.g(query, "query");
        this.f53260a = query;
        this.f53261b = objArr;
    }

    @Override // u1.l
    public String b() {
        return this.f53260a;
    }

    @Override // u1.l
    public void c(k statement) {
        r.g(statement, "statement");
        f53259c.b(statement, this.f53261b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String query) {
        this(query, null);
        r.g(query, "query");
    }
}
