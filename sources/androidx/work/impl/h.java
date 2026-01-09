package androidx.work.impl;
/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class h extends r1.b {

    /* renamed from: c  reason: collision with root package name */
    public static final h f7164c = new h();

    private h() {
        super(12, 13);
    }

    @Override // r1.b
    public void a(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        db2.G("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.G("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
