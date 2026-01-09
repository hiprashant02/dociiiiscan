package androidx.work.impl;

import android.content.Context;
/* compiled from: WorkDatabaseMigrations.kt */
/* loaded from: classes.dex */
public final class r0 extends r1.b {

    /* renamed from: c  reason: collision with root package name */
    private final Context f7197c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Context context) {
        super(9, 10);
        kotlin.jvm.internal.r.g(context, "context");
        this.f7197c = context;
    }

    @Override // r1.b
    public void a(u1.i db2) {
        kotlin.jvm.internal.r.g(db2, "db");
        db2.G("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        j2.s.c(this.f7197c, db2);
        j2.m.c(this.f7197c, db2);
    }
}
