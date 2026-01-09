package q1;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xj.e0;
/* compiled from: AutoClosingRoomOpenHelper.kt */
/* loaded from: classes.dex */
public final class d implements u1.j, g {

    /* renamed from: a  reason: collision with root package name */
    private final u1.j f50742a;

    /* renamed from: b  reason: collision with root package name */
    public final q1.c f50743b;

    /* renamed from: c  reason: collision with root package name */
    private final a f50744c;

    /* compiled from: AutoClosingRoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class a implements u1.i {

        /* renamed from: a  reason: collision with root package name */
        private final q1.c f50745a;

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* renamed from: q1.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0668a extends kotlin.jvm.internal.s implements jk.l<u1.i, List<? extends Pair<String, String>>> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0668a f50746e = new C0668a();

            C0668a() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final List<Pair<String, String>> invoke(u1.i obj) {
                kotlin.jvm.internal.r.g(obj, "obj");
                return obj.E();
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class b extends kotlin.jvm.internal.s implements jk.l<u1.i, Object> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f50747e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.f50747e = str;
            }

            @Override // jk.l
            /* renamed from: a */
            public final Object invoke(u1.i db2) {
                kotlin.jvm.internal.r.g(db2, "db");
                db2.G(this.f50747e);
                return null;
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class c extends kotlin.jvm.internal.s implements jk.l<u1.i, Object> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f50748e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ Object[] f50749f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.f50748e = str;
                this.f50749f = objArr;
            }

            @Override // jk.l
            /* renamed from: a */
            public final Object invoke(u1.i db2) {
                kotlin.jvm.internal.r.g(db2, "db");
                db2.O(this.f50748e, this.f50749f);
                return null;
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* renamed from: q1.d$a$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        /* synthetic */ class C0669d extends kotlin.jvm.internal.o implements jk.l<u1.i, Boolean> {

            /* renamed from: b  reason: collision with root package name */
            public static final C0669d f50750b = new C0669d();

            C0669d() {
                super(1, u1.i.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // jk.l
            /* renamed from: a */
            public final Boolean invoke(u1.i p02) {
                kotlin.jvm.internal.r.g(p02, "p0");
                return Boolean.valueOf(p02.U0());
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class e extends kotlin.jvm.internal.s implements jk.l<u1.i, Boolean> {

            /* renamed from: e  reason: collision with root package name */
            public static final e f50751e = new e();

            e() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final Boolean invoke(u1.i db2) {
                kotlin.jvm.internal.r.g(db2, "db");
                return Boolean.valueOf(db2.h1());
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class f extends kotlin.jvm.internal.s implements jk.l<u1.i, String> {

            /* renamed from: e  reason: collision with root package name */
            public static final f f50752e = new f();

            f() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final String invoke(u1.i obj) {
                kotlin.jvm.internal.r.g(obj, "obj");
                return obj.getPath();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        public static final class g extends kotlin.jvm.internal.s implements jk.l<u1.i, Object> {

            /* renamed from: e  reason: collision with root package name */
            public static final g f50753e = new g();

            g() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final Object invoke(u1.i it2) {
                kotlin.jvm.internal.r.g(it2, "it");
                return null;
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class h extends kotlin.jvm.internal.s implements jk.l<u1.i, Integer> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ String f50754e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ int f50755f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ ContentValues f50756g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ String f50757h;

            /* renamed from: i  reason: collision with root package name */
            final /* synthetic */ Object[] f50758i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(String str, int i10, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.f50754e = str;
                this.f50755f = i10;
                this.f50756g = contentValues;
                this.f50757h = str2;
                this.f50758i = objArr;
            }

            @Override // jk.l
            /* renamed from: a */
            public final Integer invoke(u1.i db2) {
                kotlin.jvm.internal.r.g(db2, "db");
                return Integer.valueOf(db2.A0(this.f50754e, this.f50755f, this.f50756g, this.f50757h, this.f50758i));
            }
        }

        public a(q1.c autoCloser) {
            kotlin.jvm.internal.r.g(autoCloser, "autoCloser");
            this.f50745a = autoCloser;
        }

        @Override // u1.i
        public int A0(String table, int i10, ContentValues values, String str, Object[] objArr) {
            kotlin.jvm.internal.r.g(table, "table");
            kotlin.jvm.internal.r.g(values, "values");
            return ((Number) this.f50745a.g(new h(table, i10, values, str, objArr))).intValue();
        }

        @Override // u1.i
        public void B() {
            try {
                this.f50745a.j().B();
            } catch (Throwable th2) {
                this.f50745a.e();
                throw th2;
            }
        }

        @Override // u1.i
        public List<Pair<String, String>> E() {
            return (List) this.f50745a.g(C0668a.f50746e);
        }

        @Override // u1.i
        public void G(String sql) {
            kotlin.jvm.internal.r.g(sql, "sql");
            this.f50745a.g(new b(sql));
        }

        @Override // u1.i
        public Cursor J0(String query) {
            kotlin.jvm.internal.r.g(query, "query");
            try {
                return new c(this.f50745a.j().J0(query), this.f50745a);
            } catch (Throwable th2) {
                this.f50745a.e();
                throw th2;
            }
        }

        @Override // u1.i
        public void N() {
            e0 e0Var;
            u1.i h10 = this.f50745a.h();
            if (h10 != null) {
                h10.N();
                e0Var = e0.f54843a;
            } else {
                e0Var = null;
            }
            if (e0Var != null) {
                return;
            }
            throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null".toString());
        }

        @Override // u1.i
        public void O(String sql, Object[] bindArgs) {
            kotlin.jvm.internal.r.g(sql, "sql");
            kotlin.jvm.internal.r.g(bindArgs, "bindArgs");
            this.f50745a.g(new c(sql, bindArgs));
        }

        @Override // u1.i
        public void P() {
            try {
                this.f50745a.j().P();
            } catch (Throwable th2) {
                this.f50745a.e();
                throw th2;
            }
        }

        @Override // u1.i
        public void R() {
            if (this.f50745a.h() != null) {
                try {
                    u1.i h10 = this.f50745a.h();
                    kotlin.jvm.internal.r.d(h10);
                    h10.R();
                    return;
                } finally {
                    this.f50745a.e();
                }
            }
            throw new IllegalStateException("End transaction called but delegateDb is null".toString());
        }

        @Override // u1.i
        public boolean U0() {
            if (this.f50745a.h() == null) {
                return false;
            }
            return ((Boolean) this.f50745a.g(C0669d.f50750b)).booleanValue();
        }

        public final void b() {
            this.f50745a.g(g.f50753e);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f50745a.d();
        }

        @Override // u1.i
        public Cursor d1(u1.l query, CancellationSignal cancellationSignal) {
            kotlin.jvm.internal.r.g(query, "query");
            try {
                return new c(this.f50745a.j().d1(query, cancellationSignal), this.f50745a);
            } catch (Throwable th2) {
                this.f50745a.e();
                throw th2;
            }
        }

        @Override // u1.i
        public String getPath() {
            return (String) this.f50745a.g(f.f50752e);
        }

        @Override // u1.i
        public boolean h1() {
            return ((Boolean) this.f50745a.g(e.f50751e)).booleanValue();
        }

        @Override // u1.i
        public boolean isOpen() {
            u1.i h10 = this.f50745a.h();
            if (h10 == null) {
                return false;
            }
            return h10.isOpen();
        }

        @Override // u1.i
        public u1.m r0(String sql) {
            kotlin.jvm.internal.r.g(sql, "sql");
            return new b(sql, this.f50745a);
        }

        @Override // u1.i
        public Cursor y0(u1.l query) {
            kotlin.jvm.internal.r.g(query, "query");
            try {
                return new c(this.f50745a.j().y0(query), this.f50745a);
            } catch (Throwable th2) {
                this.f50745a.e();
                throw th2;
            }
        }
    }

    /* compiled from: AutoClosingRoomOpenHelper.kt */
    /* loaded from: classes.dex */
    private static final class c implements Cursor {

        /* renamed from: a  reason: collision with root package name */
        private final Cursor f50766a;

        /* renamed from: b  reason: collision with root package name */
        private final q1.c f50767b;

        public c(Cursor delegate, q1.c autoCloser) {
            kotlin.jvm.internal.r.g(delegate, "delegate");
            kotlin.jvm.internal.r.g(autoCloser, "autoCloser");
            this.f50766a = delegate;
            this.f50767b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f50766a.close();
            this.f50767b.e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f50766a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f50766a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.f50766a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f50766a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f50766a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f50766a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.f50766a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f50766a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f50766a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.f50766a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f50766a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.f50766a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.f50766a.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.f50766a.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return u1.c.a(this.f50766a);
        }

        @Override // android.database.Cursor
        public List<Uri> getNotificationUris() {
            return u1.h.a(this.f50766a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f50766a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.f50766a.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.f50766a.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.f50766a.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f50766a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f50766a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f50766a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f50766a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f50766a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f50766a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.f50766a.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.f50766a.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f50766a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f50766a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f50766a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.f50766a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f50766a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f50766a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f50766a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f50766a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f50766a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle extras) {
            kotlin.jvm.internal.r.g(extras, "extras");
            u1.e.a(this.f50766a, extras);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f50766a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver cr, List<? extends Uri> uris) {
            kotlin.jvm.internal.r.g(cr, "cr");
            kotlin.jvm.internal.r.g(uris, "uris");
            u1.h.b(this.f50766a, cr, uris);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f50766a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f50766a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public d(u1.j delegate, q1.c autoCloser) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        kotlin.jvm.internal.r.g(autoCloser, "autoCloser");
        this.f50742a = delegate;
        this.f50743b = autoCloser;
        autoCloser.k(b());
        this.f50744c = new a(autoCloser);
    }

    @Override // u1.j
    public u1.i H0() {
        this.f50744c.b();
        return this.f50744c;
    }

    @Override // q1.g
    public u1.j b() {
        return this.f50742a;
    }

    @Override // u1.j, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f50744c.close();
    }

    @Override // u1.j
    public String getDatabaseName() {
        return this.f50742a.getDatabaseName();
    }

    @Override // u1.j
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f50742a.setWriteAheadLoggingEnabled(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoClosingRoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class b implements u1.m {

        /* renamed from: a  reason: collision with root package name */
        private final String f50759a;

        /* renamed from: b  reason: collision with root package name */
        private final q1.c f50760b;

        /* renamed from: c  reason: collision with root package name */
        private final ArrayList<Object> f50761c;

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class a extends kotlin.jvm.internal.s implements jk.l<u1.m, Long> {

            /* renamed from: e  reason: collision with root package name */
            public static final a f50762e = new a();

            a() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final Long invoke(u1.m obj) {
                kotlin.jvm.internal.r.g(obj, "obj");
                return Long.valueOf(obj.h0());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* renamed from: q1.d$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0670b<T> extends kotlin.jvm.internal.s implements jk.l<u1.i, T> {

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ jk.l<u1.m, T> f50764f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0670b(jk.l<? super u1.m, ? extends T> lVar) {
                super(1);
                this.f50764f = lVar;
            }

            @Override // jk.l
            /* renamed from: a */
            public final T invoke(u1.i db2) {
                kotlin.jvm.internal.r.g(db2, "db");
                u1.m r02 = db2.r0(b.this.f50759a);
                b.this.d(r02);
                return this.f50764f.invoke(r02);
            }
        }

        /* compiled from: AutoClosingRoomOpenHelper.kt */
        /* loaded from: classes.dex */
        static final class c extends kotlin.jvm.internal.s implements jk.l<u1.m, Integer> {

            /* renamed from: e  reason: collision with root package name */
            public static final c f50765e = new c();

            c() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final Integer invoke(u1.m obj) {
                kotlin.jvm.internal.r.g(obj, "obj");
                return Integer.valueOf(obj.I());
            }
        }

        public b(String sql, q1.c autoCloser) {
            kotlin.jvm.internal.r.g(sql, "sql");
            kotlin.jvm.internal.r.g(autoCloser, "autoCloser");
            this.f50759a = sql;
            this.f50760b = autoCloser;
            this.f50761c = new ArrayList<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(u1.m mVar) {
            Iterator<T> it2 = this.f50761c.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                it2.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    yj.r.s();
                }
                Object obj = this.f50761c.get(i10);
                if (obj == null) {
                    mVar.S0(i11);
                } else if (obj instanceof Long) {
                    mVar.z0(i11, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    mVar.i(i11, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    mVar.m0(i11, (String) obj);
                } else if (obj instanceof byte[]) {
                    mVar.F0(i11, (byte[]) obj);
                }
                i10 = i11;
            }
        }

        private final <T> T f(jk.l<? super u1.m, ? extends T> lVar) {
            return (T) this.f50760b.g(new C0670b(lVar));
        }

        private final void k(int i10, Object obj) {
            int size;
            int i11 = i10 - 1;
            if (i11 >= this.f50761c.size() && (size = this.f50761c.size()) <= i11) {
                while (true) {
                    this.f50761c.add(null);
                    if (size == i11) {
                        break;
                    }
                    size++;
                }
            }
            this.f50761c.set(i11, obj);
        }

        @Override // u1.k
        public void F0(int i10, byte[] value) {
            kotlin.jvm.internal.r.g(value, "value");
            k(i10, value);
        }

        @Override // u1.m
        public int I() {
            return ((Number) f(c.f50765e)).intValue();
        }

        @Override // u1.k
        public void S0(int i10) {
            k(i10, null);
        }

        @Override // u1.m
        public long h0() {
            return ((Number) f(a.f50762e)).longValue();
        }

        @Override // u1.k
        public void i(int i10, double d10) {
            k(i10, Double.valueOf(d10));
        }

        @Override // u1.k
        public void m0(int i10, String value) {
            kotlin.jvm.internal.r.g(value, "value");
            k(i10, value);
        }

        @Override // u1.k
        public void z0(int i10, long j10) {
            k(i10, Long.valueOf(j10));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
