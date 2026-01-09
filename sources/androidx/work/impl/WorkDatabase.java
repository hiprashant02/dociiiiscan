package androidx.work.impl;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import u1.j;
/* compiled from: WorkDatabase.kt */
/* loaded from: classes.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: p  reason: collision with root package name */
    public static final a f7032p = new a(null);

    /* compiled from: WorkDatabase.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1.j c(Context context, j.b configuration) {
            kotlin.jvm.internal.r.g(context, "$context");
            kotlin.jvm.internal.r.g(configuration, "configuration");
            j.b.a a10 = j.b.f53269f.a(context);
            a10.d(configuration.f53271b).c(configuration.f53272c).e(true).a(true);
            return new v1.d().a(a10.b());
        }

        public final WorkDatabase b(final Context context, Executor queryExecutor, androidx.work.a clock, boolean z10) {
            RoomDatabase.a f10;
            kotlin.jvm.internal.r.g(context, "context");
            kotlin.jvm.internal.r.g(queryExecutor, "queryExecutor");
            kotlin.jvm.internal.r.g(clock, "clock");
            if (z10) {
                f10 = q1.s.c(context, WorkDatabase.class).c();
            } else {
                f10 = q1.s.a(context, WorkDatabase.class, "androidx.work.workdb").f(new j.c() { // from class: androidx.work.impl.d0
                    @Override // u1.j.c
                    public final u1.j a(j.b bVar) {
                        u1.j c10;
                        c10 = WorkDatabase.a.c(context, bVar);
                        return c10;
                    }
                });
            }
            return (WorkDatabase) f10.g(queryExecutor).a(new d(clock)).b(k.f7168c).b(new v(context, 2, 3)).b(l.f7169c).b(m.f7170c).b(new v(context, 5, 6)).b(n.f7172c).b(o.f7173c).b(p.f7176c).b(new r0(context)).b(new v(context, 10, 11)).b(g.f7161c).b(h.f7164c).b(i.f7165c).b(j.f7167c).e().d();
        }
    }

    public abstract i2.b E();

    public abstract i2.e F();

    public abstract i2.j G();

    public abstract i2.o H();

    public abstract i2.r I();

    public abstract i2.v J();

    public abstract i2.z K();
}
