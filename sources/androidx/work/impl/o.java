package androidx.work.impl;
/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class o extends r1.b {

    /* renamed from: c  reason: collision with root package name */
    public static final o f7173c = new o();

    private o() {
        super(7, 8);
    }

    @Override // r1.b
    public void a(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        db2.G("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
