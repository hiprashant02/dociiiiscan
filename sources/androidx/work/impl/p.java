package androidx.work.impl;
/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class p extends r1.b {

    /* renamed from: c  reason: collision with root package name */
    public static final p f7176c = new p();

    private p() {
        super(8, 9);
    }

    @Override // r1.b
    public void a(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        db2.G("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
