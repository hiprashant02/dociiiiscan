package androidx.work.impl;
/* compiled from: WorkDatabase_AutoMigration_17_18_Impl.java */
/* loaded from: classes.dex */
class k0 extends r1.b {
    public k0() {
        super(17, 18);
    }

    @Override // r1.b
    public void a(u1.i iVar) {
        iVar.G("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        iVar.G("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
