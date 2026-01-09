package androidx.work.impl;
/* compiled from: WorkDatabase_AutoMigration_18_19_Impl.java */
/* loaded from: classes.dex */
class l0 extends r1.b {
    public l0() {
        super(18, 19);
    }

    @Override // r1.b
    public void a(u1.i iVar) {
        iVar.G("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
