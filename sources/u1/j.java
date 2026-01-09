package u1;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.r;
import kotlin.text.u;
/* compiled from: SupportSQLiteOpenHelper.kt */
/* loaded from: classes.dex */
public interface j extends Closeable {

    /* compiled from: SupportSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: b  reason: collision with root package name */
        public static final C0713a f53267b = new C0713a(null);

        /* renamed from: a  reason: collision with root package name */
        public final int f53268a;

        /* compiled from: SupportSQLiteOpenHelper.kt */
        /* renamed from: u1.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0713a {
            private C0713a() {
            }

            public /* synthetic */ C0713a(kotlin.jvm.internal.j jVar) {
                this();
            }
        }

        public a(int i10) {
            this.f53268a = i10;
        }

        private final void a(String str) {
            boolean x10;
            int i10;
            boolean z10;
            boolean z11 = true;
            x10 = u.x(str, ":memory:", true);
            if (!x10) {
                int length = str.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length) {
                    if (!z12) {
                        i10 = i11;
                    } else {
                        i10 = length;
                    }
                    if (r.i(str.charAt(i10), 32) <= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z12) {
                        if (!z10) {
                            z12 = true;
                        } else {
                            i11++;
                        }
                    } else if (!z10) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str.subSequence(i11, length + 1).toString().length() != 0) {
                    z11 = false;
                }
                if (!z11) {
                    Log.w("SupportSQLite", "deleting the database file: " + str);
                    try {
                        u1.b.a(new File(str));
                    } catch (Exception e10) {
                        Log.w("SupportSQLite", "delete failed: ", e10);
                    }
                }
            }
        }

        public void b(i db2) {
            r.g(db2, "db");
        }

        public void c(i db2) {
            r.g(db2, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
            if (!db2.isOpen()) {
                String path = db2.getPath();
                if (path != null) {
                    a(path);
                    return;
                }
                return;
            }
            List<Pair<String, String>> list = null;
            try {
                try {
                    list = db2.E();
                } catch (SQLiteException unused) {
                }
                try {
                    db2.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        Object obj = ((Pair) it2.next()).second;
                        r.f(obj, "p.second");
                        a((String) obj);
                    }
                } else {
                    String path2 = db2.getPath();
                    if (path2 != null) {
                        a(path2);
                    }
                }
            }
        }

        public abstract void d(i iVar);

        public abstract void e(i iVar, int i10, int i11);

        public void f(i db2) {
            r.g(db2, "db");
        }

        public abstract void g(i iVar, int i10, int i11);
    }

    /* compiled from: SupportSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: f  reason: collision with root package name */
        public static final C0714b f53269f = new C0714b(null);

        /* renamed from: a  reason: collision with root package name */
        public final Context f53270a;

        /* renamed from: b  reason: collision with root package name */
        public final String f53271b;

        /* renamed from: c  reason: collision with root package name */
        public final a f53272c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f53273d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f53274e;

        /* compiled from: SupportSQLiteOpenHelper.kt */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private final Context f53275a;

            /* renamed from: b  reason: collision with root package name */
            private String f53276b;

            /* renamed from: c  reason: collision with root package name */
            private a f53277c;

            /* renamed from: d  reason: collision with root package name */
            private boolean f53278d;

            /* renamed from: e  reason: collision with root package name */
            private boolean f53279e;

            public a(Context context) {
                r.g(context, "context");
                this.f53275a = context;
            }

            public a a(boolean z10) {
                this.f53279e = z10;
                return this;
            }

            public b b() {
                boolean z10;
                a aVar = this.f53277c;
                if (aVar != null) {
                    boolean z11 = true;
                    if (this.f53278d) {
                        String str = this.f53276b;
                        if (str != null && str.length() != 0) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        return new b(this.f53275a, this.f53276b, aVar, this.f53278d, this.f53279e);
                    }
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
                }
                throw new IllegalArgumentException("Must set a callback to create the configuration.".toString());
            }

            public a c(a callback) {
                r.g(callback, "callback");
                this.f53277c = callback;
                return this;
            }

            public a d(String str) {
                this.f53276b = str;
                return this;
            }

            public a e(boolean z10) {
                this.f53278d = z10;
                return this;
            }
        }

        /* compiled from: SupportSQLiteOpenHelper.kt */
        /* renamed from: u1.j$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0714b {
            private C0714b() {
            }

            public /* synthetic */ C0714b(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final a a(Context context) {
                r.g(context, "context");
                return new a(context);
            }
        }

        public b(Context context, String str, a callback, boolean z10, boolean z11) {
            r.g(context, "context");
            r.g(callback, "callback");
            this.f53270a = context;
            this.f53271b = str;
            this.f53272c = callback;
            this.f53273d = z10;
            this.f53274e = z11;
        }

        public static final a a(Context context) {
            return f53269f.a(context);
        }
    }

    /* compiled from: SupportSQLiteOpenHelper.kt */
    /* loaded from: classes.dex */
    public interface c {
        j a(b bVar);
    }

    i H0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
