package androidx.work.impl;

import androidx.room.RoomDatabase;
import com.ironsource.b9;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import q1.u;
import s1.e;
import u1.j;
/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: q  reason: collision with root package name */
    private volatile i2.v f7033q;

    /* renamed from: r  reason: collision with root package name */
    private volatile i2.b f7034r;

    /* renamed from: s  reason: collision with root package name */
    private volatile i2.z f7035s;

    /* renamed from: t  reason: collision with root package name */
    private volatile i2.j f7036t;

    /* renamed from: u  reason: collision with root package name */
    private volatile i2.o f7037u;

    /* renamed from: v  reason: collision with root package name */
    private volatile i2.r f7038v;

    /* renamed from: w  reason: collision with root package name */
    private volatile i2.e f7039w;

    @Override // androidx.work.impl.WorkDatabase
    public i2.b E() {
        i2.b bVar;
        if (this.f7034r != null) {
            return this.f7034r;
        }
        synchronized (this) {
            if (this.f7034r == null) {
                this.f7034r = new i2.c(this);
            }
            bVar = this.f7034r;
        }
        return bVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i2.e F() {
        i2.e eVar;
        if (this.f7039w != null) {
            return this.f7039w;
        }
        synchronized (this) {
            if (this.f7039w == null) {
                this.f7039w = new i2.f(this);
            }
            eVar = this.f7039w;
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i2.j G() {
        i2.j jVar;
        if (this.f7036t != null) {
            return this.f7036t;
        }
        synchronized (this) {
            if (this.f7036t == null) {
                this.f7036t = new i2.k(this);
            }
            jVar = this.f7036t;
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i2.o H() {
        i2.o oVar;
        if (this.f7037u != null) {
            return this.f7037u;
        }
        synchronized (this) {
            if (this.f7037u == null) {
                this.f7037u = new i2.p(this);
            }
            oVar = this.f7037u;
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i2.r I() {
        i2.r rVar;
        if (this.f7038v != null) {
            return this.f7038v;
        }
        synchronized (this) {
            if (this.f7038v == null) {
                this.f7038v = new i2.s(this);
            }
            rVar = this.f7038v;
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i2.v J() {
        i2.v vVar;
        if (this.f7033q != null) {
            return this.f7033q;
        }
        synchronized (this) {
            if (this.f7033q == null) {
                this.f7033q = new i2.w(this);
            }
            vVar = this.f7033q;
        }
        return vVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public i2.z K() {
        i2.z zVar;
        if (this.f7035s != null) {
            return this.f7035s;
        }
        synchronized (this) {
            if (this.f7035s == null) {
                this.f7035s = new i2.a0(this);
            }
            zVar = this.f7035s;
        }
        return zVar;
    }

    @Override // androidx.room.RoomDatabase
    protected q1.n g() {
        return new q1.n(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    protected u1.j h(q1.f fVar) {
        return fVar.f50776c.a(j.b.a(fVar.f50774a).d(fVar.f50775b).c(new q1.u(fVar, new a(20), "7d73d21f1bd82c9e5268b6dcf9fde2cb", "3071c8717539de5d5353f4c8cd59a032")).b());
    }

    @Override // androidx.room.RoomDatabase
    public List<r1.b> j(Map<Class<? extends r1.a>, r1.a> map) {
        return Arrays.asList(new h0(), new i0(), new j0(), new k0(), new l0(), new m0());
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends r1.a>> o() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> p() {
        HashMap hashMap = new HashMap();
        hashMap.put(i2.v.class, i2.w.H());
        hashMap.put(i2.b.class, i2.c.e());
        hashMap.put(i2.z.class, i2.a0.f());
        hashMap.put(i2.j.class, i2.k.j());
        hashMap.put(i2.o.class, i2.p.c());
        hashMap.put(i2.r.class, i2.s.c());
        hashMap.put(i2.e.class, i2.f.c());
        hashMap.put(i2.g.class, i2.h.a());
        return hashMap;
    }

    /* loaded from: classes.dex */
    class a extends u.b {
        a(int i10) {
            super(i10);
        }

        @Override // q1.u.b
        public void a(u1.i iVar) {
            iVar.G("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            iVar.G("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            iVar.G("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            iVar.G("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            iVar.G("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            iVar.G("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            iVar.G("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            iVar.G("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            iVar.G("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            iVar.G("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            iVar.G("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            iVar.G("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            iVar.G("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            iVar.G("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            iVar.G("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
        }

        @Override // q1.u.b
        public void b(u1.i iVar) {
            iVar.G("DROP TABLE IF EXISTS `Dependency`");
            iVar.G("DROP TABLE IF EXISTS `WorkSpec`");
            iVar.G("DROP TABLE IF EXISTS `WorkTag`");
            iVar.G("DROP TABLE IF EXISTS `SystemIdInfo`");
            iVar.G("DROP TABLE IF EXISTS `WorkName`");
            iVar.G("DROP TABLE IF EXISTS `WorkProgress`");
            iVar.G("DROP TABLE IF EXISTS `Preference`");
            if (((RoomDatabase) WorkDatabase_Impl.this).f6538h != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).f6538h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).f6538h.get(i10)).b(iVar);
                }
            }
        }

        @Override // q1.u.b
        public void c(u1.i iVar) {
            if (((RoomDatabase) WorkDatabase_Impl.this).f6538h != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).f6538h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).f6538h.get(i10)).a(iVar);
                }
            }
        }

        @Override // q1.u.b
        public void d(u1.i iVar) {
            ((RoomDatabase) WorkDatabase_Impl.this).f6531a = iVar;
            iVar.G("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.v(iVar);
            if (((RoomDatabase) WorkDatabase_Impl.this).f6538h != null) {
                int size = ((RoomDatabase) WorkDatabase_Impl.this).f6538h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((RoomDatabase.b) ((RoomDatabase) WorkDatabase_Impl.this).f6538h.get(i10)).c(iVar);
                }
            }
        }

        @Override // q1.u.b
        public void f(u1.i iVar) {
            s1.b.a(iVar);
        }

        @Override // q1.u.b
        public u.c g(u1.i iVar) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap.put("prerequisite_id", new e.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new e.C0694e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new e.C0694e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            s1.e eVar = new s1.e("Dependency", hashMap, hashSet, hashSet2);
            s1.e a10 = s1.e.a(iVar, "Dependency");
            if (!eVar.equals(a10)) {
                return new u.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + eVar + "\n Found:\n" + a10);
            }
            HashMap hashMap2 = new HashMap(30);
            hashMap2.put("id", new e.a("id", "TEXT", true, 1, null, 1));
            hashMap2.put("state", new e.a("state", "INTEGER", true, 0, null, 1));
            hashMap2.put("worker_class_name", new e.a("worker_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input_merger_class_name", new e.a("input_merger_class_name", "TEXT", true, 0, null, 1));
            hashMap2.put("input", new e.a("input", "BLOB", true, 0, null, 1));
            hashMap2.put("output", new e.a("output", "BLOB", true, 0, null, 1));
            hashMap2.put("initial_delay", new e.a("initial_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("interval_duration", new e.a("interval_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("flex_duration", new e.a("flex_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_attempt_count", new e.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_policy", new e.a("backoff_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("backoff_delay_duration", new e.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("last_enqueue_time", new e.a("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
            hashMap2.put("minimum_retention_duration", new e.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            hashMap2.put("schedule_requested_at", new e.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            hashMap2.put("run_in_foreground", new e.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            hashMap2.put("out_of_quota_policy", new e.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            hashMap2.put("period_count", new e.a("period_count", "INTEGER", true, 0, "0", 1));
            hashMap2.put("generation", new e.a("generation", "INTEGER", true, 0, "0", 1));
            hashMap2.put("next_schedule_time_override", new e.a("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
            hashMap2.put("next_schedule_time_override_generation", new e.a("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
            hashMap2.put("stop_reason", new e.a("stop_reason", "INTEGER", true, 0, "-256", 1));
            hashMap2.put("required_network_type", new e.a("required_network_type", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_charging", new e.a("requires_charging", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_device_idle", new e.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_battery_not_low", new e.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("requires_storage_not_low", new e.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_content_update_delay", new e.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("trigger_max_content_delay", new e.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            hashMap2.put("content_uri_triggers", new e.a("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new e.C0694e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new e.C0694e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            s1.e eVar2 = new s1.e("WorkSpec", hashMap2, hashSet3, hashSet4);
            s1.e a11 = s1.e.a(iVar, "WorkSpec");
            if (!eVar2.equals(a11)) {
                return new u.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + eVar2 + "\n Found:\n" + a11);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("tag", new e.a("tag", "TEXT", true, 1, null, 1));
            hashMap3.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new e.C0694e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            s1.e eVar3 = new s1.e("WorkTag", hashMap3, hashSet5, hashSet6);
            s1.e a12 = s1.e.a(iVar, "WorkTag");
            if (!eVar3.equals(a12)) {
                return new u.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + eVar3 + "\n Found:\n" + a12);
            }
            HashMap hashMap4 = new HashMap(3);
            hashMap4.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap4.put("generation", new e.a("generation", "INTEGER", true, 2, "0", 1));
            hashMap4.put("system_id", new e.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            s1.e eVar4 = new s1.e("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
            s1.e a13 = s1.e.a(iVar, "SystemIdInfo");
            if (!eVar4.equals(a13)) {
                return new u.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + eVar4 + "\n Found:\n" + a13);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put("name", new e.a("name", "TEXT", true, 1, null, 1));
            hashMap5.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new e.C0694e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            s1.e eVar5 = new s1.e("WorkName", hashMap5, hashSet8, hashSet9);
            s1.e a14 = s1.e.a(iVar, "WorkName");
            if (!eVar5.equals(a14)) {
                return new u.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + eVar5 + "\n Found:\n" + a14);
            }
            HashMap hashMap6 = new HashMap(2);
            hashMap6.put("work_spec_id", new e.a("work_spec_id", "TEXT", true, 1, null, 1));
            hashMap6.put("progress", new e.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            s1.e eVar6 = new s1.e("WorkProgress", hashMap6, hashSet10, new HashSet(0));
            s1.e a15 = s1.e.a(iVar, "WorkProgress");
            if (!eVar6.equals(a15)) {
                return new u.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + eVar6 + "\n Found:\n" + a15);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put(b9.h.W, new e.a(b9.h.W, "TEXT", true, 1, null, 1));
            hashMap7.put("long_value", new e.a("long_value", "INTEGER", false, 0, null, 1));
            s1.e eVar7 = new s1.e("Preference", hashMap7, new HashSet(0), new HashSet(0));
            s1.e a16 = s1.e.a(iVar, "Preference");
            if (!eVar7.equals(a16)) {
                return new u.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + eVar7 + "\n Found:\n" + a16);
            }
            return new u.c(true, null);
        }

        @Override // q1.u.b
        public void e(u1.i iVar) {
        }
    }
}
