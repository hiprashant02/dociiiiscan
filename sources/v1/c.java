package v1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
import jk.r;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.s;
import u1.i;
import u1.l;
import u1.m;
/* compiled from: FrameworkSQLiteDatabase.kt */
/* loaded from: classes.dex */
public final class c implements i {

    /* renamed from: c */
    public static final a f53853c = new a(null);

    /* renamed from: d */
    private static final String[] f53854d = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: e */
    private static final String[] f53855e = new String[0];

    /* renamed from: a */
    private final SQLiteDatabase f53856a;

    /* renamed from: b */
    private final List<Pair<String, String>> f53857b;

    /* compiled from: FrameworkSQLiteDatabase.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }
    }

    /* compiled from: FrameworkSQLiteDatabase.kt */
    /* loaded from: classes.dex */
    public static final class b extends s implements r<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor> {

        /* renamed from: e */
        final /* synthetic */ l f53858e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l lVar) {
            super(4);
            this.f53858e = lVar;
        }

        @Override // jk.r
        /* renamed from: a */
        public final SQLiteCursor f(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            l lVar = this.f53858e;
            kotlin.jvm.internal.r.d(sQLiteQuery);
            lVar.c(new e(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public c(SQLiteDatabase delegate) {
        kotlin.jvm.internal.r.g(delegate, "delegate");
        this.f53856a = delegate;
        this.f53857b = delegate.getAttachedDbs();
    }

    public static final Cursor f(r tmp0, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        kotlin.jvm.internal.r.g(tmp0, "$tmp0");
        return (Cursor) tmp0.f(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    public static final Cursor k(l query, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        kotlin.jvm.internal.r.g(query, "$query");
        kotlin.jvm.internal.r.d(sQLiteQuery);
        query.c(new e(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // u1.i
    public int A0(String table, int i10, ContentValues values, String str, Object[] objArr) {
        boolean z10;
        int length;
        String str2;
        kotlin.jvm.internal.r.g(table, "table");
        kotlin.jvm.internal.r.g(values, "values");
        int i11 = 0;
        if (values.size() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int size = values.size();
            if (objArr == null) {
                length = size;
            } else {
                length = objArr.length + size;
            }
            Object[] objArr2 = new Object[length];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("UPDATE ");
            sb2.append(f53854d[i10]);
            sb2.append(table);
            sb2.append(" SET ");
            for (String str3 : values.keySet()) {
                if (i11 > 0) {
                    str2 = SchemaConstants.SEPARATOR_COMMA;
                } else {
                    str2 = "";
                }
                sb2.append(str2);
                sb2.append(str3);
                objArr2[i11] = values.get(str3);
                sb2.append("=?");
                i11++;
            }
            if (objArr != null) {
                for (int i12 = size; i12 < length; i12++) {
                    objArr2[i12] = objArr[i12 - size];
                }
            }
            if (!TextUtils.isEmpty(str)) {
                sb2.append(" WHERE ");
                sb2.append(str);
            }
            String sb3 = sb2.toString();
            kotlin.jvm.internal.r.f(sb3, "StringBuilder().apply(builderAction).toString()");
            m r02 = r0(sb3);
            u1.a.f53259c.b(r02, objArr2);
            return r02.I();
        }
        throw new IllegalArgumentException("Empty values".toString());
    }

    @Override // u1.i
    public void B() {
        this.f53856a.beginTransaction();
    }

    @Override // u1.i
    public List<Pair<String, String>> E() {
        return this.f53857b;
    }

    @Override // u1.i
    public void G(String sql) {
        kotlin.jvm.internal.r.g(sql, "sql");
        this.f53856a.execSQL(sql);
    }

    @Override // u1.i
    public Cursor J0(String query) {
        kotlin.jvm.internal.r.g(query, "query");
        return y0(new u1.a(query));
    }

    @Override // u1.i
    public void N() {
        this.f53856a.setTransactionSuccessful();
    }

    @Override // u1.i
    public void O(String sql, Object[] bindArgs) {
        kotlin.jvm.internal.r.g(sql, "sql");
        kotlin.jvm.internal.r.g(bindArgs, "bindArgs");
        this.f53856a.execSQL(sql, bindArgs);
    }

    @Override // u1.i
    public void P() {
        this.f53856a.beginTransactionNonExclusive();
    }

    @Override // u1.i
    public void R() {
        this.f53856a.endTransaction();
    }

    @Override // u1.i
    public boolean U0() {
        return this.f53856a.inTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f53856a.close();
    }

    public final boolean d(SQLiteDatabase sqLiteDatabase) {
        kotlin.jvm.internal.r.g(sqLiteDatabase, "sqLiteDatabase");
        return kotlin.jvm.internal.r.b(this.f53856a, sqLiteDatabase);
    }

    @Override // u1.i
    public Cursor d1(l query, CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.r.g(query, "query");
        SQLiteDatabase sQLiteDatabase = this.f53856a;
        String b10 = query.b();
        String[] strArr = f53855e;
        kotlin.jvm.internal.r.d(cancellationSignal);
        return u1.b.c(sQLiteDatabase, b10, strArr, null, cancellationSignal, new v1.a(query));
    }

    @Override // u1.i
    public String getPath() {
        return this.f53856a.getPath();
    }

    @Override // u1.i
    public boolean h1() {
        return u1.b.b(this.f53856a);
    }

    @Override // u1.i
    public boolean isOpen() {
        return this.f53856a.isOpen();
    }

    @Override // u1.i
    public m r0(String sql) {
        kotlin.jvm.internal.r.g(sql, "sql");
        SQLiteStatement compileStatement = this.f53856a.compileStatement(sql);
        kotlin.jvm.internal.r.f(compileStatement, "delegate.compileStatement(sql)");
        return new f(compileStatement);
    }

    @Override // u1.i
    public Cursor y0(l query) {
        kotlin.jvm.internal.r.g(query, "query");
        Cursor rawQueryWithFactory = this.f53856a.rawQueryWithFactory(new v1.b(new b(query)), query.b(), f53855e, null);
        kotlin.jvm.internal.r.f(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }
}
