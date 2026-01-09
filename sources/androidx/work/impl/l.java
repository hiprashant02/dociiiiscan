package androidx.work.impl;
/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class l extends r1.b {

    /* renamed from: c  reason: collision with root package name */
    public static final l f7169c = new l();

    private l() {
        super(3, 4);
    }

    @Override // r1.b
    public void a(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        db2.G("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
    }
}
