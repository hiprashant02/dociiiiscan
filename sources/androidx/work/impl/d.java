package androidx.work.impl;

import androidx.room.RoomDatabase;
/* compiled from: WorkDatabase.kt */
/* loaded from: classes.dex */
public final class d extends RoomDatabase.b {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.work.a f7127a;

    public d(androidx.work.a clock) {
        kotlin.jvm.internal.r.g(clock, "clock");
        this.f7127a = clock;
    }

    private final long d() {
        return this.f7127a.currentTimeMillis() - e0.f7131a;
    }

    private final String e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // androidx.room.RoomDatabase.b
    public void c(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        super.c(db2);
        db2.B();
        try {
            db2.G(e());
            db2.N();
        } finally {
            db2.R();
        }
    }
}
