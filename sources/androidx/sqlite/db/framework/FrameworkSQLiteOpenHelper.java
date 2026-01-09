package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import u1.d;
import u1.i;
import u1.j;
import xj.l;
/* compiled from: FrameworkSQLiteOpenHelper.kt */
/* loaded from: classes.dex */
public final class FrameworkSQLiteOpenHelper implements j {

    /* renamed from: h  reason: collision with root package name */
    public static final a f6573h = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Context f6574a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6575b;

    /* renamed from: c  reason: collision with root package name */
    private final j.a f6576c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f6577d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f6578e;

    /* renamed from: f  reason: collision with root package name */
    private final xj.j<OpenHelper> f6579f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f6580g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class OpenHelper extends SQLiteOpenHelper {

        /* renamed from: h  reason: collision with root package name */
        public static final b f6581h = new b(null);

        /* renamed from: a  reason: collision with root package name */
        private final Context f6582a;

        /* renamed from: b  reason: collision with root package name */
        private final b f6583b;

        /* renamed from: c  reason: collision with root package name */
        private final j.a f6584c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f6585d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f6586e;

        /* renamed from: f  reason: collision with root package name */
        private final w1.a f6587f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f6588g;

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public enum CallbackName {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public static final class a extends RuntimeException {

            /* renamed from: a  reason: collision with root package name */
            private final CallbackName f6589a;

            /* renamed from: b  reason: collision with root package name */
            private final Throwable f6590b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CallbackName callbackName, Throwable cause) {
                super(cause);
                r.g(callbackName, "callbackName");
                r.g(cause, "cause");
                this.f6589a = callbackName;
                this.f6590b = cause;
            }

            public final CallbackName a() {
                return this.f6589a;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.f6590b;
            }
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final v1.c a(b refHolder, SQLiteDatabase sqLiteDatabase) {
                r.g(refHolder, "refHolder");
                r.g(sqLiteDatabase, "sqLiteDatabase");
                v1.c a10 = refHolder.a();
                if (a10 == null || !a10.d(sqLiteDatabase)) {
                    v1.c cVar = new v1.c(sqLiteDatabase);
                    refHolder.b(cVar);
                    return cVar;
                }
                return a10;
            }
        }

        /* compiled from: FrameworkSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public /* synthetic */ class c {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f6591a;

            static {
                int[] iArr = new int[CallbackName.values().length];
                try {
                    iArr[CallbackName.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CallbackName.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CallbackName.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CallbackName.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CallbackName.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f6591a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenHelper(Context context, String str, final b dbRef, final j.a callback, boolean z10) {
            super(context, str, null, callback.f53268a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.a
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    FrameworkSQLiteOpenHelper.OpenHelper.c(j.a.this, dbRef, sQLiteDatabase);
                }
            });
            r.g(context, "context");
            r.g(dbRef, "dbRef");
            r.g(callback, "callback");
            this.f6582a = context;
            this.f6583b = dbRef;
            this.f6584c = callback;
            this.f6585d = z10;
            if (str == null) {
                str = UUID.randomUUID().toString();
                r.f(str, "randomUUID().toString()");
            }
            File cacheDir = context.getCacheDir();
            r.f(cacheDir, "context.cacheDir");
            this.f6587f = new w1.a(str, cacheDir, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(j.a callback, b dbRef, SQLiteDatabase dbObj) {
            r.g(callback, "$callback");
            r.g(dbRef, "$dbRef");
            b bVar = f6581h;
            r.f(dbObj, "dbObj");
            callback.c(bVar.a(dbRef, dbObj));
        }

        private final SQLiteDatabase k(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                r.f(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            r.f(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        private final SQLiteDatabase n(boolean z10) {
            File parentFile;
            String databaseName = getDatabaseName();
            if (databaseName != null && (parentFile = this.f6582a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return k(z10);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return k(z10);
                } catch (Throwable th2) {
                    super.close();
                    if (th2 instanceof a) {
                        a aVar = th2;
                        Throwable cause = aVar.getCause();
                        int i10 = c.f6591a[aVar.a().ordinal()];
                        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                            if (!(cause instanceof SQLiteException)) {
                                throw cause;
                            }
                        } else {
                            throw cause;
                        }
                    } else if (th2 instanceof SQLiteException) {
                        if (databaseName == null || !this.f6585d) {
                            throw th2;
                        }
                    } else {
                        throw th2;
                    }
                    this.f6582a.deleteDatabase(databaseName);
                    try {
                        return k(z10);
                    } catch (a e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                w1.a.c(this.f6587f, false, 1, null);
                super.close();
                this.f6583b.b(null);
                this.f6588g = false;
            } finally {
                this.f6587f.d();
            }
        }

        public final i d(boolean z10) {
            boolean z11;
            try {
                w1.a aVar = this.f6587f;
                if (!this.f6588g && getDatabaseName() != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                aVar.b(z11);
                this.f6586e = false;
                SQLiteDatabase n10 = n(z10);
                if (this.f6586e) {
                    close();
                    return d(z10);
                }
                return f(n10);
            } finally {
                this.f6587f.d();
            }
        }

        public final v1.c f(SQLiteDatabase sqLiteDatabase) {
            r.g(sqLiteDatabase, "sqLiteDatabase");
            return f6581h.a(this.f6583b, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db2) {
            r.g(db2, "db");
            try {
                this.f6584c.b(f(db2));
            } catch (Throwable th2) {
                throw new a(CallbackName.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            r.g(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f6584c.d(f(sqLiteDatabase));
            } catch (Throwable th2) {
                throw new a(CallbackName.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
            r.g(db2, "db");
            this.f6586e = true;
            try {
                this.f6584c.e(f(db2), i10, i11);
            } catch (Throwable th2) {
                throw new a(CallbackName.ON_DOWNGRADE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db2) {
            r.g(db2, "db");
            if (!this.f6586e) {
                try {
                    this.f6584c.f(f(db2));
                } catch (Throwable th2) {
                    throw new a(CallbackName.ON_OPEN, th2);
                }
            }
            this.f6588g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            r.g(sqLiteDatabase, "sqLiteDatabase");
            this.f6586e = true;
            try {
                this.f6584c.g(f(sqLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(CallbackName.ON_UPGRADE, th2);
            }
        }
    }

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private v1.c f6592a;

        public b(v1.c cVar) {
            this.f6592a = cVar;
        }

        public final v1.c a() {
            return this.f6592a;
        }

        public final void b(v1.c cVar) {
            this.f6592a = cVar;
        }
    }

    /* compiled from: FrameworkSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    static final class c extends s implements jk.a<OpenHelper> {
        c() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final OpenHelper invoke() {
            OpenHelper openHelper;
            if (FrameworkSQLiteOpenHelper.this.f6575b != null && FrameworkSQLiteOpenHelper.this.f6577d) {
                openHelper = new OpenHelper(FrameworkSQLiteOpenHelper.this.f6574a, new File(d.a(FrameworkSQLiteOpenHelper.this.f6574a), FrameworkSQLiteOpenHelper.this.f6575b).getAbsolutePath(), new b(null), FrameworkSQLiteOpenHelper.this.f6576c, FrameworkSQLiteOpenHelper.this.f6578e);
            } else {
                openHelper = new OpenHelper(FrameworkSQLiteOpenHelper.this.f6574a, FrameworkSQLiteOpenHelper.this.f6575b, new b(null), FrameworkSQLiteOpenHelper.this.f6576c, FrameworkSQLiteOpenHelper.this.f6578e);
            }
            u1.b.d(openHelper, FrameworkSQLiteOpenHelper.this.f6580g);
            return openHelper;
        }
    }

    public FrameworkSQLiteOpenHelper(Context context, String str, j.a callback, boolean z10, boolean z11) {
        xj.j<OpenHelper> a10;
        r.g(context, "context");
        r.g(callback, "callback");
        this.f6574a = context;
        this.f6575b = str;
        this.f6576c = callback;
        this.f6577d = z10;
        this.f6578e = z11;
        a10 = l.a(new c());
        this.f6579f = a10;
    }

    private final OpenHelper q() {
        return this.f6579f.getValue();
    }

    @Override // u1.j
    public i H0() {
        return q().d(true);
    }

    @Override // u1.j, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f6579f.isInitialized()) {
            q().close();
        }
    }

    @Override // u1.j
    public String getDatabaseName() {
        return this.f6575b;
    }

    @Override // u1.j
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f6579f.isInitialized()) {
            u1.b.d(q(), z10);
        }
        this.f6580g = z10;
    }
}
