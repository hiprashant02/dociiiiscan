package q1;

import android.database.Cursor;
import java.util.List;
import u1.j;
/* compiled from: RoomOpenHelper.kt */
/* loaded from: classes.dex */
public class u extends j.a {

    /* renamed from: g  reason: collision with root package name */
    public static final a f50850g = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private f f50851c;

    /* renamed from: d  reason: collision with root package name */
    private final b f50852d;

    /* renamed from: e  reason: collision with root package name */
    private final String f50853e;

    /* renamed from: f  reason: collision with root package name */
    private final String f50854f;

    /* compiled from: RoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final boolean a(u1.i db2) {
            kotlin.jvm.internal.r.g(db2, "db");
            Cursor J0 = db2.J0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                Cursor cursor = J0;
                boolean z10 = false;
                if (cursor.moveToFirst()) {
                    if (cursor.getInt(0) == 0) {
                        z10 = true;
                    }
                }
                hk.b.a(J0, null);
                return z10;
            } finally {
            }
        }

        public final boolean b(u1.i db2) {
            kotlin.jvm.internal.r.g(db2, "db");
            Cursor J0 = db2.J0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                Cursor cursor = J0;
                boolean z10 = false;
                if (cursor.moveToFirst()) {
                    if (cursor.getInt(0) != 0) {
                        z10 = true;
                    }
                }
                hk.b.a(J0, null);
                return z10;
            } finally {
            }
        }
    }

    /* compiled from: RoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f50855a;

        public b(int i10) {
            this.f50855a = i10;
        }

        public abstract void a(u1.i iVar);

        public abstract void b(u1.i iVar);

        public abstract void c(u1.i iVar);

        public abstract void d(u1.i iVar);

        public abstract void e(u1.i iVar);

        public abstract void f(u1.i iVar);

        public abstract c g(u1.i iVar);
    }

    /* compiled from: RoomOpenHelper.kt */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f50856a;

        /* renamed from: b  reason: collision with root package name */
        public final String f50857b;

        public c(boolean z10, String str) {
            this.f50856a = z10;
            this.f50857b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(f configuration, b delegate, String identityHash, String legacyHash) {
        super(delegate.f50855a);
        kotlin.jvm.internal.r.g(configuration, "configuration");
        kotlin.jvm.internal.r.g(delegate, "delegate");
        kotlin.jvm.internal.r.g(identityHash, "identityHash");
        kotlin.jvm.internal.r.g(legacyHash, "legacyHash");
        this.f50851c = configuration;
        this.f50852d = delegate;
        this.f50853e = identityHash;
        this.f50854f = legacyHash;
    }

    private final void h(u1.i iVar) {
        c g10;
        String str;
        if (f50850g.b(iVar)) {
            Cursor y02 = iVar.y0(new u1.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                Cursor cursor = y02;
                if (cursor.moveToFirst()) {
                    str = cursor.getString(0);
                } else {
                    str = null;
                }
                hk.b.a(y02, null);
                if (!kotlin.jvm.internal.r.b(this.f50853e, str) && !kotlin.jvm.internal.r.b(this.f50854f, str)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f50853e + ", found: " + str);
                }
                return;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    hk.b.a(y02, th2);
                    throw th3;
                }
            }
        }
        if (this.f50852d.g(iVar).f50856a) {
            this.f50852d.e(iVar);
            j(iVar);
            return;
        }
        throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g10.f50857b);
    }

    private final void i(u1.i iVar) {
        iVar.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private final void j(u1.i iVar) {
        i(iVar);
        iVar.G(t.a(this.f50853e));
    }

    @Override // u1.j.a
    public void b(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        super.b(db2);
    }

    @Override // u1.j.a
    public void d(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        boolean a10 = f50850g.a(db2);
        this.f50852d.a(db2);
        if (!a10) {
            c g10 = this.f50852d.g(db2);
            if (!g10.f50856a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g10.f50857b);
            }
        }
        j(db2);
        this.f50852d.c(db2);
    }

    @Override // u1.j.a
    public void e(u1.i db2, int i10, int i11) {
        kotlin.jvm.internal.r.g(db2, "db");
        g(db2, i10, i11);
    }

    @Override // u1.j.a
    public void f(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        super.f(db2);
        h(db2);
        this.f50852d.d(db2);
        this.f50851c = null;
    }

    @Override // u1.j.a
    public void g(u1.i db2, int i10, int i11) {
        List<r1.b> d10;
        c g10;
        kotlin.jvm.internal.r.g(db2, "db");
        f fVar = this.f50851c;
        boolean z10 = false;
        if (fVar != null && (d10 = fVar.f50777d.d(i10, i11)) != null) {
            this.f50852d.f(db2);
            for (r1.b bVar : d10) {
                bVar.a(db2);
            }
            if (this.f50852d.g(db2).f50856a) {
                this.f50852d.e(db2);
                j(db2);
                z10 = true;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + g10.f50857b);
            }
        }
        if (!z10) {
            f fVar2 = this.f50851c;
            if (fVar2 != null && !fVar2.a(i10, i11)) {
                this.f50852d.b(db2);
                this.f50852d.a(db2);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
    }
}
