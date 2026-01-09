package com.google.firebase.firestore.local;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteProgram;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import com.google.firebase.firestore.local.l;
import com.google.firebase.firestore.util.Logger;
import com.ironsource.cc;
import com.microsoft.identity.client.internal.MsalUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* compiled from: SQLitePersistence.java */
/* loaded from: classes2.dex */
public final class b1 extends w {

    /* renamed from: c */
    private final c f18845c;

    /* renamed from: d */
    private final g f18846d;

    /* renamed from: e */
    private final f2 f18847e;

    /* renamed from: f */
    private final b0 f18848f;

    /* renamed from: g */
    private final g1 f18849g;

    /* renamed from: h */
    private final p0 f18850h;

    /* renamed from: i */
    private final SQLiteTransactionListener f18851i;

    /* renamed from: j */
    private SQLiteDatabase f18852j;

    /* renamed from: k */
    private boolean f18853k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SQLitePersistence.java */
    /* loaded from: classes2.dex */
    public static class c extends SQLiteOpenHelper {

        /* renamed from: a */
        private final g f18861a;

        /* renamed from: b */
        private boolean f18862b;

        /* synthetic */ c(Context context, g gVar, String str, a aVar) {
            this(context, gVar, str);
        }

        private void b(SQLiteDatabase sQLiteDatabase) {
            if (!this.f18862b) {
                onConfigure(sQLiteDatabase);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f18862b = true;
            sQLiteDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            b(sQLiteDatabase);
            new z1(sQLiteDatabase, this.f18861a).j0(0);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            b(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            b(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            b(sQLiteDatabase);
            new z1(sQLiteDatabase, this.f18861a).j0(i10);
        }

        private c(Context context, g gVar, String str) {
            this(context, gVar, str, 16);
        }

        c(Context context, g gVar, String str, int i10) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
            this.f18861a = gVar;
        }
    }

    /* compiled from: SQLitePersistence.java */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a */
        private final SQLiteDatabase f18863a;

        /* renamed from: b */
        private final String f18864b;

        /* renamed from: c */
        private SQLiteDatabase.CursorFactory f18865c;

        public d(SQLiteDatabase sQLiteDatabase, String str) {
            this.f18863a = sQLiteDatabase;
            this.f18864b = str;
        }

        public static /* synthetic */ Cursor g(Object[] objArr, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            b1.q(sQLiteQuery, objArr);
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }

        private Cursor h() {
            SQLiteDatabase.CursorFactory cursorFactory = this.f18865c;
            if (cursorFactory != null) {
                return this.f18863a.rawQueryWithFactory(cursorFactory, this.f18864b, null, null);
            }
            return this.f18863a.rawQuery(this.f18864b, null);
        }

        public d b(Object... objArr) {
            this.f18865c = new c1(objArr);
            return this;
        }

        public int c(xc.h<Cursor> hVar) {
            Cursor h10 = h();
            try {
                if (h10.moveToFirst()) {
                    hVar.accept(h10);
                    h10.close();
                    return 1;
                }
                h10.close();
                return 0;
            } catch (Throwable th2) {
                if (h10 != null) {
                    try {
                        h10.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        public <T> T d(xc.k<Cursor, T> kVar) {
            Cursor h10 = h();
            try {
                if (h10.moveToFirst()) {
                    T apply = kVar.apply(h10);
                    h10.close();
                    return apply;
                }
                h10.close();
                return null;
            } catch (Throwable th2) {
                if (h10 != null) {
                    try {
                        h10.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        public int e(xc.h<Cursor> hVar) {
            Cursor h10 = h();
            int i10 = 0;
            while (h10.moveToNext()) {
                try {
                    i10++;
                    hVar.accept(h10);
                } catch (Throwable th2) {
                    if (h10 != null) {
                        try {
                            h10.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            h10.close();
            return i10;
        }

        public boolean f() {
            Cursor h10 = h();
            try {
                boolean z10 = !h10.moveToFirst();
                h10.close();
                return z10;
            } catch (Throwable th2) {
                if (h10 != null) {
                    try {
                        h10.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public b1(Context context, String str, com.google.firebase.firestore.model.f fVar, g gVar, l.b bVar) {
        this(gVar, bVar, new c(context, gVar, r(str, fVar), (a) null));
    }

    public static /* synthetic */ Long A(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    public static void q(SQLiteProgram sQLiteProgram, Object[] objArr) {
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj == null) {
                sQLiteProgram.bindNull(i10 + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i10 + 1, (String) obj);
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i10 + 1, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i10 + 1, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i10 + 1, ((Double) obj).doubleValue());
            } else if (obj instanceof byte[]) {
                sQLiteProgram.bindBlob(i10 + 1, (byte[]) obj);
            } else {
                throw xc.b.a("Unknown argument %s of type %s", obj, obj.getClass());
            }
        }
    }

    public static String r(String str, com.google.firebase.firestore.model.f fVar) {
        try {
            return "firestore." + URLEncoder.encode(str, cc.N) + "." + URLEncoder.encode(fVar.e(), cc.N) + "." + URLEncoder.encode(fVar.d(), cc.N);
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    private long v() {
        return ((Long) C("PRAGMA page_count").d(new tc.h0())).longValue();
    }

    private long w() {
        return ((Long) C("PRAGMA page_size").d(new tc.g0())).longValue();
    }

    public static /* synthetic */ Long z(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    public SQLiteStatement B(String str) {
        return this.f18852j.compileStatement(str);
    }

    public d C(String str) {
        return new d(this.f18852j, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public tc.a a() {
        return this.f18848f;
    }

    @Override // com.google.firebase.firestore.local.w
    public tc.b b(qc.j jVar) {
        return new c0(this, this.f18846d, jVar);
    }

    @Override // com.google.firebase.firestore.local.w
    public IndexManager c(qc.j jVar) {
        return new l0(this, this.f18846d, jVar);
    }

    @Override // com.google.firebase.firestore.local.w
    public u d(qc.j jVar, IndexManager indexManager) {
        return new z0(this, this.f18846d, jVar, indexManager);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public tc.v e() {
        return new a1(this);
    }

    @Override // com.google.firebase.firestore.local.w
    public a0 g() {
        return this.f18849g;
    }

    @Override // com.google.firebase.firestore.local.w
    public boolean i() {
        return this.f18853k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.firebase.firestore.local.w
    public <T> T j(String str, xc.o<T> oVar) {
        Logger.a(w.f19063a, "Starting transaction: %s", str);
        this.f18852j.beginTransactionWithListener(this.f18851i);
        try {
            T t10 = oVar.get();
            this.f18852j.setTransactionSuccessful();
            return t10;
        } finally {
            this.f18852j.endTransaction();
        }
    }

    @Override // com.google.firebase.firestore.local.w
    public void k(String str, Runnable runnable) {
        Logger.a(w.f19063a, "Starting transaction: %s", str);
        this.f18852j.beginTransactionWithListener(this.f18851i);
        try {
            runnable.run();
            this.f18852j.setTransactionSuccessful();
        } finally {
            this.f18852j.endTransaction();
        }
    }

    @Override // com.google.firebase.firestore.local.w
    public void l() {
        xc.b.d(!this.f18853k, "SQLitePersistence double-started!", new Object[0]);
        this.f18853k = true;
        try {
            this.f18852j = this.f18845c.getWritableDatabase();
            this.f18847e.B();
            this.f18850h.z(this.f18847e.q());
        } catch (SQLiteDatabaseLockedException e10) {
            throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e10);
        }
    }

    public int s(SQLiteStatement sQLiteStatement, Object... objArr) {
        sQLiteStatement.clearBindings();
        q(sQLiteStatement, objArr);
        return sQLiteStatement.executeUpdateDelete();
    }

    public void t(String str, Object... objArr) {
        this.f18852j.execSQL(str, objArr);
    }

    public long u() {
        return v() * w();
    }

    @Override // com.google.firebase.firestore.local.w
    /* renamed from: x */
    public p0 f() {
        return this.f18850h;
    }

    @Override // com.google.firebase.firestore.local.w
    /* renamed from: y */
    public f2 h() {
        return this.f18847e;
    }

    public b1(g gVar, l.b bVar, c cVar) {
        this.f18851i = new a();
        this.f18845c = cVar;
        this.f18846d = gVar;
        this.f18847e = new f2(this, gVar);
        this.f18848f = new b0(this, gVar);
        this.f18849g = new g1(this, gVar);
        this.f18850h = new p0(this, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SQLitePersistence.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a */
        private final b1 f18855a;

        /* renamed from: b */
        private final String f18856b;

        /* renamed from: c */
        private final String f18857c;

        /* renamed from: d */
        private final List<Object> f18858d;

        /* renamed from: e */
        private int f18859e;

        /* renamed from: f */
        private final Iterator<Object> f18860f;

        public b(b1 b1Var, String str, List<Object> list, String str2) {
            this.f18859e = 0;
            this.f18855a = b1Var;
            this.f18856b = str;
            this.f18858d = Collections.emptyList();
            this.f18857c = str2;
            this.f18860f = list.iterator();
        }

        private Object[] b() {
            ArrayList arrayList = new ArrayList(this.f18858d);
            for (int i10 = 0; this.f18860f.hasNext() && i10 < 900 - this.f18858d.size(); i10++) {
                arrayList.add(this.f18860f.next());
            }
            return arrayList.toArray();
        }

        public void a() {
            this.f18859e++;
            Object[] b10 = b();
            this.f18855a.t(this.f18856b + ((Object) xc.w.x(MsalUtils.QUERY_STRING_SYMBOL, b10.length, ", ")) + this.f18857c, b10);
        }

        public int c() {
            return this.f18859e;
        }

        public boolean d() {
            return this.f18860f.hasNext();
        }

        public d e() {
            Object[] b10;
            this.f18859e++;
            return this.f18855a.C(this.f18856b + ((Object) xc.w.x(MsalUtils.QUERY_STRING_SYMBOL, b10.length, ", ")) + this.f18857c).b(b());
        }

        public b(b1 b1Var, String str, List<Object> list, List<Object> list2, String str2) {
            this.f18859e = 0;
            this.f18855a = b1Var;
            this.f18856b = str;
            this.f18858d = list;
            this.f18857c = str2;
            this.f18860f = list2.iterator();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SQLitePersistence.java */
    /* loaded from: classes2.dex */
    public class a implements SQLiteTransactionListener {
        a() {
            b1.this = r1;
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onBegin() {
            b1.this.f18850h.j();
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onCommit() {
            b1.this.f18850h.h();
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onRollback() {
        }
    }
}
