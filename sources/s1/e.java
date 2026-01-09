package s1;

import androidx.room.Index$Order;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import kotlin.text.x;
import u1.i;
/* compiled from: TableInfo.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e  reason: collision with root package name */
    public static final b f52158e = new b(null);

    /* renamed from: a  reason: collision with root package name */
    public final String f52159a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, a> f52160b;

    /* renamed from: c  reason: collision with root package name */
    public final Set<c> f52161c;

    /* renamed from: d  reason: collision with root package name */
    public final Set<C0694e> f52162d;

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: h  reason: collision with root package name */
        public static final C0693a f52163h = new C0693a(null);

        /* renamed from: a  reason: collision with root package name */
        public final String f52164a;

        /* renamed from: b  reason: collision with root package name */
        public final String f52165b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f52166c;

        /* renamed from: d  reason: collision with root package name */
        public final int f52167d;

        /* renamed from: e  reason: collision with root package name */
        public final String f52168e;

        /* renamed from: f  reason: collision with root package name */
        public final int f52169f;

        /* renamed from: g  reason: collision with root package name */
        public final int f52170g;

        /* compiled from: TableInfo.kt */
        /* renamed from: s1.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0693a {
            private C0693a() {
            }

            public /* synthetic */ C0693a(j jVar) {
                this();
            }

            private final boolean a(String str) {
                boolean z10;
                if (str.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return false;
                }
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < str.length()) {
                    char charAt = str.charAt(i10);
                    int i13 = i12 + 1;
                    if (i12 == 0 && charAt != '(') {
                        return false;
                    }
                    if (charAt == '(') {
                        i11++;
                    } else if (charAt == ')' && i11 - 1 == 0 && i12 != str.length() - 1) {
                        return false;
                    }
                    i10++;
                    i12 = i13;
                }
                if (i11 == 0) {
                    return true;
                }
                return false;
            }

            public final boolean b(String current, String str) {
                CharSequence U0;
                r.g(current, "current");
                if (r.b(current, str)) {
                    return true;
                }
                if (a(current)) {
                    String substring = current.substring(1, current.length() - 1);
                    r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    U0 = x.U0(substring);
                    return r.b(U0.toString(), str);
                }
                return false;
            }
        }

        public a(String name, String type, boolean z10, int i10, String str, int i11) {
            r.g(name, "name");
            r.g(type, "type");
            this.f52164a = name;
            this.f52165b = type;
            this.f52166c = z10;
            this.f52167d = i10;
            this.f52168e = str;
            this.f52169f = i11;
            this.f52170g = a(type);
        }

        private final int a(String str) {
            boolean Q;
            boolean Q2;
            boolean Q3;
            boolean Q4;
            boolean Q5;
            boolean Q6;
            boolean Q7;
            boolean Q8;
            if (str == null) {
                return 5;
            }
            Locale US = Locale.US;
            r.f(US, "US");
            String upperCase = str.toUpperCase(US);
            r.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
            Q = x.Q(upperCase, "INT", false, 2, null);
            if (!Q) {
                Q2 = x.Q(upperCase, "CHAR", false, 2, null);
                if (!Q2) {
                    Q3 = x.Q(upperCase, "CLOB", false, 2, null);
                    if (!Q3) {
                        Q4 = x.Q(upperCase, "TEXT", false, 2, null);
                        if (!Q4) {
                            Q5 = x.Q(upperCase, "BLOB", false, 2, null);
                            if (Q5) {
                                return 5;
                            }
                            Q6 = x.Q(upperCase, "REAL", false, 2, null);
                            if (!Q6) {
                                Q7 = x.Q(upperCase, "FLOA", false, 2, null);
                                if (!Q7) {
                                    Q8 = x.Q(upperCase, "DOUB", false, 2, null);
                                    if (!Q8) {
                                        return 1;
                                    }
                                    return 4;
                                }
                                return 4;
                            }
                            return 4;
                        }
                    }
                }
                return 2;
            }
            return 3;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x0072, code lost:
            r1 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean equals(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                boolean r1 = r7 instanceof s1.e.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                int r1 = r6.f52167d
                r3 = r7
                s1.e$a r3 = (s1.e.a) r3
                int r3 = r3.f52167d
                if (r1 == r3) goto L14
                return r2
            L14:
                java.lang.String r1 = r6.f52164a
                s1.e$a r7 = (s1.e.a) r7
                java.lang.String r3 = r7.f52164a
                boolean r1 = kotlin.jvm.internal.r.b(r1, r3)
                if (r1 != 0) goto L21
                return r2
            L21:
                boolean r1 = r6.f52166c
                boolean r3 = r7.f52166c
                if (r1 == r3) goto L28
                return r2
            L28:
                int r1 = r6.f52169f
                r3 = 2
                if (r1 != r0) goto L40
                int r1 = r7.f52169f
                if (r1 != r3) goto L40
                java.lang.String r1 = r6.f52168e
                if (r1 == 0) goto L40
                s1.e$a$a r4 = s1.e.a.f52163h
                java.lang.String r5 = r7.f52168e
                boolean r1 = r4.b(r1, r5)
                if (r1 != 0) goto L40
                return r2
            L40:
                int r1 = r6.f52169f
                if (r1 != r3) goto L57
                int r1 = r7.f52169f
                if (r1 != r0) goto L57
                java.lang.String r1 = r7.f52168e
                if (r1 == 0) goto L57
                s1.e$a$a r3 = s1.e.a.f52163h
                java.lang.String r4 = r6.f52168e
                boolean r1 = r3.b(r1, r4)
                if (r1 != 0) goto L57
                return r2
            L57:
                int r1 = r6.f52169f
                if (r1 == 0) goto L78
                int r3 = r7.f52169f
                if (r1 != r3) goto L78
                java.lang.String r1 = r6.f52168e
                if (r1 == 0) goto L6e
                s1.e$a$a r3 = s1.e.a.f52163h
                java.lang.String r4 = r7.f52168e
                boolean r1 = r3.b(r1, r4)
                if (r1 != 0) goto L74
                goto L72
            L6e:
                java.lang.String r1 = r7.f52168e
                if (r1 == 0) goto L74
            L72:
                r1 = r0
                goto L75
            L74:
                r1 = r2
            L75:
                if (r1 == 0) goto L78
                return r2
            L78:
                int r1 = r6.f52170g
                int r7 = r7.f52170g
                if (r1 != r7) goto L7f
                goto L80
            L7f:
                r0 = r2
            L80:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: s1.e.a.equals(java.lang.Object):boolean");
        }

        public int hashCode() {
            int i10;
            int hashCode = ((this.f52164a.hashCode() * 31) + this.f52170g) * 31;
            if (this.f52166c) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            return ((hashCode + i10) * 31) + this.f52167d;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Column{name='");
            sb2.append(this.f52164a);
            sb2.append("', type='");
            sb2.append(this.f52165b);
            sb2.append("', affinity='");
            sb2.append(this.f52170g);
            sb2.append("', notNull=");
            sb2.append(this.f52166c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f52167d);
            sb2.append(", defaultValue='");
            String str = this.f52168e;
            if (str == null) {
                str = AdError.UNDEFINED_DOMAIN;
            }
            sb2.append(str);
            sb2.append("'}");
            return sb2.toString();
        }
    }

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final e a(i database, String tableName) {
            r.g(database, "database");
            r.g(tableName, "tableName");
            return f.f(database, tableName);
        }
    }

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f52171a;

        /* renamed from: b  reason: collision with root package name */
        public final String f52172b;

        /* renamed from: c  reason: collision with root package name */
        public final String f52173c;

        /* renamed from: d  reason: collision with root package name */
        public final List<String> f52174d;

        /* renamed from: e  reason: collision with root package name */
        public final List<String> f52175e;

        public c(String referenceTable, String onDelete, String onUpdate, List<String> columnNames, List<String> referenceColumnNames) {
            r.g(referenceTable, "referenceTable");
            r.g(onDelete, "onDelete");
            r.g(onUpdate, "onUpdate");
            r.g(columnNames, "columnNames");
            r.g(referenceColumnNames, "referenceColumnNames");
            this.f52171a = referenceTable;
            this.f52172b = onDelete;
            this.f52173c = onUpdate;
            this.f52174d = columnNames;
            this.f52175e = referenceColumnNames;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!r.b(this.f52171a, cVar.f52171a) || !r.b(this.f52172b, cVar.f52172b) || !r.b(this.f52173c, cVar.f52173c) || !r.b(this.f52174d, cVar.f52174d)) {
                return false;
            }
            return r.b(this.f52175e, cVar.f52175e);
        }

        public int hashCode() {
            return (((((((this.f52171a.hashCode() * 31) + this.f52172b.hashCode()) * 31) + this.f52173c.hashCode()) * 31) + this.f52174d.hashCode()) * 31) + this.f52175e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f52171a + "', onDelete='" + this.f52172b + " +', onUpdate='" + this.f52173c + "', columnNames=" + this.f52174d + ", referenceColumnNames=" + this.f52175e + '}';
        }
    }

    /* compiled from: TableInfo.kt */
    /* loaded from: classes.dex */
    public static final class d implements Comparable<d> {

        /* renamed from: a  reason: collision with root package name */
        private final int f52176a;

        /* renamed from: b  reason: collision with root package name */
        private final int f52177b;

        /* renamed from: c  reason: collision with root package name */
        private final String f52178c;

        /* renamed from: d  reason: collision with root package name */
        private final String f52179d;

        public d(int i10, int i11, String from, String to2) {
            r.g(from, "from");
            r.g(to2, "to");
            this.f52176a = i10;
            this.f52177b = i11;
            this.f52178c = from;
            this.f52179d = to2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(d other) {
            r.g(other, "other");
            int i10 = this.f52176a - other.f52176a;
            if (i10 == 0) {
                return this.f52177b - other.f52177b;
            }
            return i10;
        }

        public final String b() {
            return this.f52178c;
        }

        public final int c() {
            return this.f52176a;
        }

        public final String d() {
            return this.f52179d;
        }
    }

    /* compiled from: TableInfo.kt */
    /* renamed from: s1.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0694e {

        /* renamed from: e  reason: collision with root package name */
        public static final a f52180e = new a(null);

        /* renamed from: a  reason: collision with root package name */
        public final String f52181a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f52182b;

        /* renamed from: c  reason: collision with root package name */
        public final List<String> f52183c;

        /* renamed from: d  reason: collision with root package name */
        public List<String> f52184d;

        /* compiled from: TableInfo.kt */
        /* renamed from: s1.e$e$a */
        /* loaded from: classes.dex */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(j jVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public C0694e(String name, boolean z10, List<String> columns, List<String> orders) {
            r.g(name, "name");
            r.g(columns, "columns");
            r.g(orders, "orders");
            this.f52181a = name;
            this.f52182b = z10;
            this.f52183c = columns;
            this.f52184d = orders;
            List<String> list = orders;
            if (list.isEmpty()) {
                int size = columns.size();
                list = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    list.add(Index$Order.ASC.name());
                }
            }
            this.f52184d = (List) list;
        }

        public boolean equals(Object obj) {
            boolean K;
            boolean K2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0694e)) {
                return false;
            }
            C0694e c0694e = (C0694e) obj;
            if (this.f52182b == c0694e.f52182b && r.b(this.f52183c, c0694e.f52183c) && r.b(this.f52184d, c0694e.f52184d)) {
                K = u.K(this.f52181a, "index_", false, 2, null);
                if (K) {
                    K2 = u.K(c0694e.f52181a, "index_", false, 2, null);
                    return K2;
                }
                return r.b(this.f52181a, c0694e.f52181a);
            }
            return false;
        }

        public int hashCode() {
            boolean K;
            int hashCode;
            K = u.K(this.f52181a, "index_", false, 2, null);
            if (K) {
                hashCode = -1184239155;
            } else {
                hashCode = this.f52181a.hashCode();
            }
            return (((((hashCode * 31) + (this.f52182b ? 1 : 0)) * 31) + this.f52183c.hashCode()) * 31) + this.f52184d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f52181a + "', unique=" + this.f52182b + ", columns=" + this.f52183c + ", orders=" + this.f52184d + "'}";
        }
    }

    public e(String name, Map<String, a> columns, Set<c> foreignKeys, Set<C0694e> set) {
        r.g(name, "name");
        r.g(columns, "columns");
        r.g(foreignKeys, "foreignKeys");
        this.f52159a = name;
        this.f52160b = columns;
        this.f52161c = foreignKeys;
        this.f52162d = set;
    }

    public static final e a(i iVar, String str) {
        return f52158e.a(iVar, str);
    }

    public boolean equals(Object obj) {
        Set<C0694e> set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!r.b(this.f52159a, eVar.f52159a) || !r.b(this.f52160b, eVar.f52160b) || !r.b(this.f52161c, eVar.f52161c)) {
            return false;
        }
        Set<C0694e> set2 = this.f52162d;
        if (set2 == null || (set = eVar.f52162d) == null) {
            return true;
        }
        return r.b(set2, set);
    }

    public int hashCode() {
        return (((this.f52159a.hashCode() * 31) + this.f52160b.hashCode()) * 31) + this.f52161c.hashCode();
    }

    public String toString() {
        return "TableInfo{name='" + this.f52159a + "', columns=" + this.f52160b + ", foreignKeys=" + this.f52161c + ", indices=" + this.f52162d + '}';
    }
}
