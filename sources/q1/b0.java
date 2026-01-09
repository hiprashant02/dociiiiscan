package q1;

import androidx.room.RoomDatabase;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: SharedSQLiteStatement.kt */
/* loaded from: classes.dex */
public abstract class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f50723a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f50724b;

    /* renamed from: c  reason: collision with root package name */
    private final xj.j f50725c;

    /* compiled from: SharedSQLiteStatement.kt */
    /* loaded from: classes.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<u1.m> {
        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final u1.m invoke() {
            return b0.this.d();
        }
    }

    public b0(RoomDatabase database) {
        xj.j a10;
        kotlin.jvm.internal.r.g(database, "database");
        this.f50723a = database;
        this.f50724b = new AtomicBoolean(false);
        a10 = xj.l.a(new a());
        this.f50725c = a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u1.m d() {
        return this.f50723a.f(e());
    }

    private final u1.m f() {
        return (u1.m) this.f50725c.getValue();
    }

    private final u1.m g(boolean z10) {
        if (z10) {
            return f();
        }
        return d();
    }

    public u1.m b() {
        c();
        return g(this.f50724b.compareAndSet(false, true));
    }

    protected void c() {
        this.f50723a.c();
    }

    protected abstract String e();

    public void h(u1.m statement) {
        kotlin.jvm.internal.r.g(statement, "statement");
        if (statement == f()) {
            this.f50724b.set(false);
        }
    }
}
