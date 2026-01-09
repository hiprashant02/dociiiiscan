package i2;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import i2.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
/* compiled from: WorkSpecDao_Impl.java */
/* loaded from: classes.dex */
public final class w implements v {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44833a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<u> f44834b;

    /* renamed from: c  reason: collision with root package name */
    private final q1.h<u> f44835c;

    /* renamed from: d  reason: collision with root package name */
    private final q1.b0 f44836d;

    /* renamed from: e  reason: collision with root package name */
    private final q1.b0 f44837e;

    /* renamed from: f  reason: collision with root package name */
    private final q1.b0 f44838f;

    /* renamed from: g  reason: collision with root package name */
    private final q1.b0 f44839g;

    /* renamed from: h  reason: collision with root package name */
    private final q1.b0 f44840h;

    /* renamed from: i  reason: collision with root package name */
    private final q1.b0 f44841i;

    /* renamed from: j  reason: collision with root package name */
    private final q1.b0 f44842j;

    /* renamed from: k  reason: collision with root package name */
    private final q1.b0 f44843k;

    /* renamed from: l  reason: collision with root package name */
    private final q1.b0 f44844l;

    /* renamed from: m  reason: collision with root package name */
    private final q1.b0 f44845m;

    /* renamed from: n  reason: collision with root package name */
    private final q1.b0 f44846n;

    /* renamed from: o  reason: collision with root package name */
    private final q1.b0 f44847o;

    /* renamed from: p  reason: collision with root package name */
    private final q1.b0 f44848p;

    /* renamed from: q  reason: collision with root package name */
    private final q1.b0 f44849q;

    /* renamed from: r  reason: collision with root package name */
    private final q1.b0 f44850r;

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.b0 {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class b extends q1.b0 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class c extends q1.b0 {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class d extends q1.b0 {
        d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class e extends q1.b0 {
        e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class f extends q1.b0 {
        f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class g extends q1.b0 {
        g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET generation=generation+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class h extends q1.b0 {
        h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET stop_reason=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class i extends q1.i<u> {
        i(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, u uVar) {
            String str = uVar.f44791a;
            if (str == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, str);
            }
            b0 b0Var = b0.f44749a;
            mVar.z0(2, b0.j(uVar.f44792b));
            String str2 = uVar.f44793c;
            if (str2 == null) {
                mVar.S0(3);
            } else {
                mVar.m0(3, str2);
            }
            String str3 = uVar.f44794d;
            if (str3 == null) {
                mVar.S0(4);
            } else {
                mVar.m0(4, str3);
            }
            byte[] m10 = androidx.work.f.m(uVar.f44795e);
            if (m10 == null) {
                mVar.S0(5);
            } else {
                mVar.F0(5, m10);
            }
            byte[] m11 = androidx.work.f.m(uVar.f44796f);
            if (m11 == null) {
                mVar.S0(6);
            } else {
                mVar.F0(6, m11);
            }
            mVar.z0(7, uVar.f44797g);
            mVar.z0(8, uVar.f44798h);
            mVar.z0(9, uVar.f44799i);
            mVar.z0(10, uVar.f44801k);
            mVar.z0(11, b0.a(uVar.f44802l));
            mVar.z0(12, uVar.f44803m);
            mVar.z0(13, uVar.f44804n);
            mVar.z0(14, uVar.f44805o);
            mVar.z0(15, uVar.f44806p);
            mVar.z0(16, uVar.f44807q ? 1L : 0L);
            mVar.z0(17, b0.h(uVar.f44808r));
            mVar.z0(18, uVar.i());
            mVar.z0(19, uVar.f());
            mVar.z0(20, uVar.g());
            mVar.z0(21, uVar.h());
            mVar.z0(22, uVar.j());
            androidx.work.d dVar = uVar.f44800j;
            if (dVar != null) {
                mVar.z0(23, b0.g(dVar.d()));
                mVar.z0(24, dVar.g() ? 1L : 0L);
                mVar.z0(25, dVar.h() ? 1L : 0L);
                mVar.z0(26, dVar.f() ? 1L : 0L);
                mVar.z0(27, dVar.i() ? 1L : 0L);
                mVar.z0(28, dVar.b());
                mVar.z0(29, dVar.a());
                byte[] i10 = b0.i(dVar.c());
                if (i10 == null) {
                    mVar.S0(30);
                    return;
                } else {
                    mVar.F0(30, i10);
                    return;
                }
            }
            mVar.S0(23);
            mVar.S0(24);
            mVar.S0(25);
            mVar.S0(26);
            mVar.S0(27);
            mVar.S0(28);
            mVar.S0(29);
            mVar.S0(30);
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class j implements Callable<List<u.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q1.v f44860a;

        j(q1.v vVar) {
            this.f44860a = vVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List<u.c> call() {
            String string;
            byte[] blob;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            byte[] blob2;
            w.this.f44833a.e();
            try {
                Cursor b10 = s1.b.b(w.this.f44833a, this.f44860a, true, null);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                while (b10.moveToNext()) {
                    String string2 = b10.getString(0);
                    if (((ArrayList) hashMap.get(string2)) == null) {
                        hashMap.put(string2, new ArrayList());
                    }
                    String string3 = b10.getString(0);
                    if (((ArrayList) hashMap2.get(string3)) == null) {
                        hashMap2.put(string3, new ArrayList());
                    }
                }
                b10.moveToPosition(-1);
                w.this.D(hashMap);
                w.this.C(hashMap2);
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(0)) {
                        string = null;
                    } else {
                        string = b10.getString(0);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(1));
                    if (b10.isNull(2)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(2);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    int i10 = b10.getInt(3);
                    int i11 = b10.getInt(4);
                    long j10 = b10.getLong(13);
                    long j11 = b10.getLong(14);
                    long j12 = b10.getLong(15);
                    BackoffPolicy c10 = b0.c(b10.getInt(16));
                    long j13 = b10.getLong(17);
                    long j14 = b10.getLong(18);
                    int i12 = b10.getInt(19);
                    long j15 = b10.getLong(20);
                    int i13 = b10.getInt(21);
                    NetworkType d10 = b0.d(b10.getInt(5));
                    if (b10.getInt(6) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (b10.getInt(7) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (b10.getInt(8) != 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (b10.getInt(9) != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    long j16 = b10.getLong(10);
                    long j17 = b10.getLong(11);
                    if (b10.isNull(12)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(12);
                    }
                    androidx.work.d dVar = new androidx.work.d(d10, z10, z11, z12, z13, j16, j17, b0.b(blob2));
                    ArrayList arrayList2 = (ArrayList) hashMap.get(b10.getString(0));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = (ArrayList) hashMap2.get(b10.getString(0));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList.add(new u.c(string, f10, g10, j10, j11, j12, dVar, i10, c10, j13, j14, i12, i11, j15, i13, arrayList3, arrayList4));
                }
                w.this.f44833a.C();
                b10.close();
                return arrayList;
            } finally {
                w.this.f44833a.i();
            }
        }

        protected void finalize() {
            this.f44860a.release();
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class k extends q1.h<u> {
        k(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        }

        @Override // q1.h
        /* renamed from: k */
        public void i(u1.m mVar, u uVar) {
            String str = uVar.f44791a;
            if (str == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, str);
            }
            b0 b0Var = b0.f44749a;
            mVar.z0(2, b0.j(uVar.f44792b));
            String str2 = uVar.f44793c;
            if (str2 == null) {
                mVar.S0(3);
            } else {
                mVar.m0(3, str2);
            }
            String str3 = uVar.f44794d;
            if (str3 == null) {
                mVar.S0(4);
            } else {
                mVar.m0(4, str3);
            }
            byte[] m10 = androidx.work.f.m(uVar.f44795e);
            if (m10 == null) {
                mVar.S0(5);
            } else {
                mVar.F0(5, m10);
            }
            byte[] m11 = androidx.work.f.m(uVar.f44796f);
            if (m11 == null) {
                mVar.S0(6);
            } else {
                mVar.F0(6, m11);
            }
            mVar.z0(7, uVar.f44797g);
            mVar.z0(8, uVar.f44798h);
            mVar.z0(9, uVar.f44799i);
            mVar.z0(10, uVar.f44801k);
            mVar.z0(11, b0.a(uVar.f44802l));
            mVar.z0(12, uVar.f44803m);
            mVar.z0(13, uVar.f44804n);
            mVar.z0(14, uVar.f44805o);
            mVar.z0(15, uVar.f44806p);
            mVar.z0(16, uVar.f44807q ? 1L : 0L);
            mVar.z0(17, b0.h(uVar.f44808r));
            mVar.z0(18, uVar.i());
            mVar.z0(19, uVar.f());
            mVar.z0(20, uVar.g());
            mVar.z0(21, uVar.h());
            mVar.z0(22, uVar.j());
            androidx.work.d dVar = uVar.f44800j;
            if (dVar != null) {
                mVar.z0(23, b0.g(dVar.d()));
                mVar.z0(24, dVar.g() ? 1L : 0L);
                mVar.z0(25, dVar.h() ? 1L : 0L);
                mVar.z0(26, dVar.f() ? 1L : 0L);
                mVar.z0(27, dVar.i() ? 1L : 0L);
                mVar.z0(28, dVar.b());
                mVar.z0(29, dVar.a());
                byte[] i10 = b0.i(dVar.c());
                if (i10 == null) {
                    mVar.S0(30);
                } else {
                    mVar.F0(30, i10);
                }
            } else {
                mVar.S0(23);
                mVar.S0(24);
                mVar.S0(25);
                mVar.S0(26);
                mVar.S0(27);
                mVar.S0(28);
                mVar.S0(29);
                mVar.S0(30);
            }
            String str4 = uVar.f44791a;
            if (str4 == null) {
                mVar.S0(31);
            } else {
                mVar.m0(31, str4);
            }
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class l extends q1.b0 {
        l(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class m extends q1.b0 {
        m(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET state=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class n extends q1.b0 {
        n(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class o extends q1.b0 {
        o(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class p extends q1.b0 {
        p(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class q extends q1.b0 {
        q(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
        }
    }

    /* compiled from: WorkSpecDao_Impl.java */
    /* loaded from: classes.dex */
    class r extends q1.b0 {
        r(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public w(RoomDatabase roomDatabase) {
        this.f44833a = roomDatabase;
        this.f44834b = new i(roomDatabase);
        this.f44835c = new k(roomDatabase);
        this.f44836d = new l(roomDatabase);
        this.f44837e = new m(roomDatabase);
        this.f44838f = new n(roomDatabase);
        this.f44839g = new o(roomDatabase);
        this.f44840h = new p(roomDatabase);
        this.f44841i = new q(roomDatabase);
        this.f44842j = new r(roomDatabase);
        this.f44843k = new a(roomDatabase);
        this.f44844l = new b(roomDatabase);
        this.f44845m = new c(roomDatabase);
        this.f44846n = new d(roomDatabase);
        this.f44847o = new e(roomDatabase);
        this.f44848p = new f(roomDatabase);
        this.f44849q = new g(roomDatabase);
        this.f44850r = new h(roomDatabase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(HashMap<String, ArrayList<androidx.work.f>> hashMap) {
        byte[] blob;
        int i10;
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            HashMap<String, ArrayList<androidx.work.f>> hashMap2 = new HashMap<>(999);
            loop0: while (true) {
                i10 = 0;
                for (String str : keySet) {
                    hashMap2.put(str, hashMap.get(str));
                    i10++;
                    if (i10 == 999) {
                        break;
                    }
                }
                C(hashMap2);
                hashMap2 = new HashMap<>(999);
            }
            if (i10 > 0) {
                C(hashMap2);
                return;
            }
            return;
        }
        StringBuilder b10 = s1.d.b();
        b10.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        s1.d.a(b10, size);
        b10.append(")");
        q1.v d10 = q1.v.d(b10.toString(), size + 0);
        int i11 = 1;
        for (String str2 : keySet) {
            if (str2 == null) {
                d10.S0(i11);
            } else {
                d10.m0(i11, str2);
            }
            i11++;
        }
        Cursor b11 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int d11 = s1.a.d(b11, "work_spec_id");
            if (d11 == -1) {
                return;
            }
            while (b11.moveToNext()) {
                ArrayList<androidx.work.f> arrayList = hashMap.get(b11.getString(d11));
                if (arrayList != null) {
                    if (b11.isNull(0)) {
                        blob = null;
                    } else {
                        blob = b11.getBlob(0);
                    }
                    arrayList.add(androidx.work.f.g(blob));
                }
            }
        } finally {
            b11.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(HashMap<String, ArrayList<String>> hashMap) {
        String string;
        int i10;
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            HashMap<String, ArrayList<String>> hashMap2 = new HashMap<>(999);
            loop0: while (true) {
                i10 = 0;
                for (String str : keySet) {
                    hashMap2.put(str, hashMap.get(str));
                    i10++;
                    if (i10 == 999) {
                        break;
                    }
                }
                D(hashMap2);
                hashMap2 = new HashMap<>(999);
            }
            if (i10 > 0) {
                D(hashMap2);
                return;
            }
            return;
        }
        StringBuilder b10 = s1.d.b();
        b10.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        s1.d.a(b10, size);
        b10.append(")");
        q1.v d10 = q1.v.d(b10.toString(), size + 0);
        int i11 = 1;
        for (String str2 : keySet) {
            if (str2 == null) {
                d10.S0(i11);
            } else {
                d10.m0(i11, str2);
            }
            i11++;
        }
        Cursor b11 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int d11 = s1.a.d(b11, "work_spec_id");
            if (d11 == -1) {
                return;
            }
            while (b11.moveToNext()) {
                ArrayList<String> arrayList = hashMap.get(b11.getString(d11));
                if (arrayList != null) {
                    if (b11.isNull(0)) {
                        string = null;
                    } else {
                        string = b11.getString(0);
                    }
                    arrayList.add(string);
                }
            }
        } finally {
            b11.close();
        }
    }

    public static List<Class<?>> H() {
        return Collections.emptyList();
    }

    @Override // i2.v
    public int A() {
        int i10 = 0;
        q1.v d10 = q1.v.d("Select COUNT(*) FROM workspec WHERE LENGTH(content_uri_triggers)<>0 AND state NOT IN (2, 3, 5)", 0);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            if (b10.moveToFirst()) {
                i10 = b10.getInt(0);
            }
            return i10;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public void B(String str, int i10) {
        this.f44833a.d();
        u1.m b10 = this.f44845m.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        b10.z0(2, i10);
        this.f44833a.e();
        try {
            b10.I();
            this.f44833a.C();
        } finally {
            this.f44833a.i();
            this.f44845m.h(b10);
        }
    }

    @Override // i2.v
    public void a(String str) {
        this.f44833a.d();
        u1.m b10 = this.f44839g.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44833a.e();
        try {
            b10.I();
            this.f44833a.C();
        } finally {
            this.f44833a.i();
            this.f44839g.h(b10);
        }
    }

    @Override // i2.v
    public List<u> b(long j10) {
        q1.v vVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC", 1);
        d10.z0(1, j10);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j11 = b10.getLong(e16);
                    long j12 = b10.getLong(e17);
                    long j13 = b10.getLong(e18);
                    int i16 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j14 = b10.getLong(e21);
                    long j15 = b10.getLong(e22);
                    int i17 = i15;
                    long j16 = b10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j17 = b10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (b10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = b10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = b10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    long j18 = b10.getLong(i25);
                    e29 = i25;
                    int i26 = e30;
                    int i27 = b10.getInt(i26);
                    e30 = i26;
                    int i28 = e31;
                    int i29 = b10.getInt(i28);
                    e31 = i28;
                    int i30 = e32;
                    NetworkType d11 = b0.d(b10.getInt(i30));
                    e32 = i30;
                    int i31 = e33;
                    if (b10.getInt(i31) != 0) {
                        e33 = i31;
                        i11 = e34;
                        z11 = true;
                    } else {
                        e33 = i31;
                        i11 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i11) != 0) {
                        e34 = i11;
                        i12 = e35;
                        z12 = true;
                    } else {
                        e34 = i11;
                        i12 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        e35 = i12;
                        i13 = e36;
                        z13 = true;
                    } else {
                        e35 = i12;
                        i13 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        e36 = i13;
                        i14 = e37;
                        z14 = true;
                    } else {
                        e36 = i13;
                        i14 = e37;
                        z14 = false;
                    }
                    long j19 = b10.getLong(i14);
                    e37 = i14;
                    int i32 = e38;
                    long j20 = b10.getLong(i32);
                    e38 = i32;
                    int i33 = e39;
                    if (b10.isNull(i33)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(i33);
                    }
                    e39 = i33;
                    arrayList.add(new u(string, f10, string2, string3, g10, g11, j11, j12, j13, new androidx.work.d(d11, z11, z12, z13, z14, j19, j20, b0.b(blob3)), i16, c10, j14, j15, j16, j17, z10, e40, i22, i24, j18, i27, i29));
                    e10 = i18;
                    i15 = i17;
                }
                b10.close();
                vVar.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public void c(String str, int i10) {
        this.f44833a.d();
        u1.m b10 = this.f44850r.b();
        b10.z0(1, i10);
        if (str == null) {
            b10.S0(2);
        } else {
            b10.m0(2, str);
        }
        this.f44833a.e();
        try {
            b10.I();
            this.f44833a.C();
        } finally {
            this.f44833a.i();
            this.f44850r.h(b10);
        }
    }

    @Override // i2.v
    public List<u> d() {
        q1.v vVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j10 = b10.getLong(e16);
                    long j11 = b10.getLong(e17);
                    long j12 = b10.getLong(e18);
                    int i16 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j13 = b10.getLong(e21);
                    long j14 = b10.getLong(e22);
                    int i17 = i15;
                    long j15 = b10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j16 = b10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (b10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = b10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = b10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    long j17 = b10.getLong(i25);
                    e29 = i25;
                    int i26 = e30;
                    int i27 = b10.getInt(i26);
                    e30 = i26;
                    int i28 = e31;
                    int i29 = b10.getInt(i28);
                    e31 = i28;
                    int i30 = e32;
                    NetworkType d11 = b0.d(b10.getInt(i30));
                    e32 = i30;
                    int i31 = e33;
                    if (b10.getInt(i31) != 0) {
                        e33 = i31;
                        i11 = e34;
                        z11 = true;
                    } else {
                        e33 = i31;
                        i11 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i11) != 0) {
                        e34 = i11;
                        i12 = e35;
                        z12 = true;
                    } else {
                        e34 = i11;
                        i12 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        e35 = i12;
                        i13 = e36;
                        z13 = true;
                    } else {
                        e35 = i12;
                        i13 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        e36 = i13;
                        i14 = e37;
                        z14 = true;
                    } else {
                        e36 = i13;
                        i14 = e37;
                        z14 = false;
                    }
                    long j18 = b10.getLong(i14);
                    e37 = i14;
                    int i32 = e38;
                    long j19 = b10.getLong(i32);
                    e38 = i32;
                    int i33 = e39;
                    if (b10.isNull(i33)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(i33);
                    }
                    e39 = i33;
                    arrayList.add(new u(string, f10, string2, string3, g10, g11, j10, j11, j12, new androidx.work.d(d11, z11, z12, z13, z14, j18, j19, b0.b(blob3)), i16, c10, j13, j14, j15, j16, z10, e40, i22, i24, j17, i27, i29));
                    e10 = i18;
                    i15 = i17;
                }
                b10.close();
                vVar.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public void delete(String str) {
        this.f44833a.d();
        u1.m b10 = this.f44836d.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44833a.e();
        try {
            b10.I();
            this.f44833a.C();
        } finally {
            this.f44833a.i();
            this.f44836d.h(b10);
        }
    }

    @Override // i2.v
    public List<String> e(String str) {
        String string;
        q1.v d10 = q1.v.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                if (b10.isNull(0)) {
                    string = null;
                } else {
                    string = b10.getString(0);
                }
                arrayList.add(string);
            }
            return arrayList;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public WorkInfo.State f(String str) {
        Integer valueOf;
        q1.v d10 = q1.v.d("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44833a.d();
        WorkInfo.State state = null;
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            if (b10.moveToFirst()) {
                if (b10.isNull(0)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(b10.getInt(0));
                }
                if (valueOf != null) {
                    b0 b0Var = b0.f44749a;
                    state = b0.f(valueOf.intValue());
                }
            }
            return state;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public u g(String str) {
        q1.v vVar;
        u uVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                if (b10.moveToFirst()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j10 = b10.getLong(e16);
                    long j11 = b10.getLong(e17);
                    long j12 = b10.getLong(e18);
                    int i15 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j13 = b10.getLong(e21);
                    long j14 = b10.getLong(e22);
                    long j15 = b10.getLong(e23);
                    long j16 = b10.getLong(e24);
                    if (b10.getInt(e25) != 0) {
                        i10 = e26;
                        z10 = true;
                    } else {
                        i10 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i10));
                    int i16 = b10.getInt(e27);
                    int i17 = b10.getInt(e28);
                    long j17 = b10.getLong(e29);
                    int i18 = b10.getInt(e30);
                    int i19 = b10.getInt(e31);
                    NetworkType d11 = b0.d(b10.getInt(e32));
                    if (b10.getInt(e33) != 0) {
                        i11 = e34;
                        z11 = true;
                    } else {
                        i11 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i11) != 0) {
                        i12 = e35;
                        z12 = true;
                    } else {
                        i12 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        i13 = e36;
                        z13 = true;
                    } else {
                        i13 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        i14 = e37;
                        z14 = true;
                    } else {
                        i14 = e37;
                        z14 = false;
                    }
                    long j18 = b10.getLong(i14);
                    long j19 = b10.getLong(e38);
                    if (b10.isNull(e39)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(e39);
                    }
                    uVar = new u(string, f10, string2, string3, g10, g11, j10, j11, j12, new androidx.work.d(d11, z11, z12, z13, z14, j18, j19, b0.b(blob3)), i15, c10, j13, j14, j15, j16, z10, e40, i16, i17, j17, i18, i19);
                } else {
                    uVar = null;
                }
                b10.close();
                vVar.release();
                return uVar;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public void h(u uVar) {
        this.f44833a.d();
        this.f44833a.e();
        try {
            this.f44835c.j(uVar);
            this.f44833a.C();
        } finally {
            this.f44833a.i();
        }
    }

    @Override // i2.v
    public int i(String str) {
        this.f44833a.d();
        u1.m b10 = this.f44838f.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44833a.e();
        try {
            int I = b10.I();
            this.f44833a.C();
            return I;
        } finally {
            this.f44833a.i();
            this.f44838f.h(b10);
        }
    }

    @Override // i2.v
    public List<String> j(String str) {
        String string;
        q1.v d10 = q1.v.d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                if (b10.isNull(0)) {
                    string = null;
                } else {
                    string = b10.getString(0);
                }
                arrayList.add(string);
            }
            return arrayList;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public List<androidx.work.f> k(String str) {
        byte[] blob;
        q1.v d10 = q1.v.d("SELECT output FROM workspec WHERE id IN\n             (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                if (b10.isNull(0)) {
                    blob = null;
                } else {
                    blob = b10.getBlob(0);
                }
                arrayList.add(androidx.work.f.g(blob));
            }
            return arrayList;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public List<u> l(int i10) {
        q1.v vVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?", 1);
        d10.z0(1, i10);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                int i16 = e23;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j10 = b10.getLong(e16);
                    long j11 = b10.getLong(e17);
                    long j12 = b10.getLong(e18);
                    int i17 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j13 = b10.getLong(e21);
                    long j14 = b10.getLong(e22);
                    int i18 = i16;
                    long j15 = b10.getLong(i18);
                    int i19 = e10;
                    int i20 = e24;
                    long j16 = b10.getLong(i20);
                    e24 = i20;
                    int i21 = e25;
                    if (b10.getInt(i21) != 0) {
                        e25 = i21;
                        i11 = e26;
                        z10 = true;
                    } else {
                        e25 = i21;
                        i11 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i11));
                    e26 = i11;
                    int i22 = e27;
                    int i23 = b10.getInt(i22);
                    e27 = i22;
                    int i24 = e28;
                    int i25 = b10.getInt(i24);
                    e28 = i24;
                    int i26 = e29;
                    long j17 = b10.getLong(i26);
                    e29 = i26;
                    int i27 = e30;
                    int i28 = b10.getInt(i27);
                    e30 = i27;
                    int i29 = e31;
                    int i30 = b10.getInt(i29);
                    e31 = i29;
                    int i31 = e32;
                    NetworkType d11 = b0.d(b10.getInt(i31));
                    e32 = i31;
                    int i32 = e33;
                    if (b10.getInt(i32) != 0) {
                        e33 = i32;
                        i12 = e34;
                        z11 = true;
                    } else {
                        e33 = i32;
                        i12 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        e34 = i12;
                        i13 = e35;
                        z12 = true;
                    } else {
                        e34 = i12;
                        i13 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        e35 = i13;
                        i14 = e36;
                        z13 = true;
                    } else {
                        e35 = i13;
                        i14 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i14) != 0) {
                        e36 = i14;
                        i15 = e37;
                        z14 = true;
                    } else {
                        e36 = i14;
                        i15 = e37;
                        z14 = false;
                    }
                    long j18 = b10.getLong(i15);
                    e37 = i15;
                    int i33 = e38;
                    long j19 = b10.getLong(i33);
                    e38 = i33;
                    int i34 = e39;
                    if (b10.isNull(i34)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(i34);
                    }
                    e39 = i34;
                    arrayList.add(new u(string, f10, string2, string3, g10, g11, j10, j11, j12, new androidx.work.d(d11, z11, z12, z13, z14, j18, j19, b0.b(blob3)), i17, c10, j13, j14, j15, j16, z10, e40, i23, i25, j17, i28, i30));
                    e10 = i19;
                    i16 = i18;
                }
                b10.close();
                vVar.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public int m() {
        this.f44833a.d();
        u1.m b10 = this.f44847o.b();
        this.f44833a.e();
        try {
            int I = b10.I();
            this.f44833a.C();
            return I;
        } finally {
            this.f44833a.i();
            this.f44847o.h(b10);
        }
    }

    @Override // i2.v
    public int n(String str, long j10) {
        this.f44833a.d();
        u1.m b10 = this.f44846n.b();
        b10.z0(1, j10);
        if (str == null) {
            b10.S0(2);
        } else {
            b10.m0(2, str);
        }
        this.f44833a.e();
        try {
            int I = b10.I();
            this.f44833a.C();
            return I;
        } finally {
            this.f44833a.i();
            this.f44846n.h(b10);
        }
    }

    @Override // i2.v
    public List<u.b> o(String str) {
        String string;
        q1.v d10 = q1.v.d("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                if (b10.isNull(0)) {
                    string = null;
                } else {
                    string = b10.getString(0);
                }
                arrayList.add(new u.b(string, b0.f(b10.getInt(1))));
            }
            return arrayList;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public List<u> p(int i10) {
        q1.v vVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))", 1);
        d10.z0(1, i10);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                int i16 = e23;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j10 = b10.getLong(e16);
                    long j11 = b10.getLong(e17);
                    long j12 = b10.getLong(e18);
                    int i17 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j13 = b10.getLong(e21);
                    long j14 = b10.getLong(e22);
                    int i18 = i16;
                    long j15 = b10.getLong(i18);
                    int i19 = e10;
                    int i20 = e24;
                    long j16 = b10.getLong(i20);
                    e24 = i20;
                    int i21 = e25;
                    if (b10.getInt(i21) != 0) {
                        e25 = i21;
                        i11 = e26;
                        z10 = true;
                    } else {
                        e25 = i21;
                        i11 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i11));
                    e26 = i11;
                    int i22 = e27;
                    int i23 = b10.getInt(i22);
                    e27 = i22;
                    int i24 = e28;
                    int i25 = b10.getInt(i24);
                    e28 = i24;
                    int i26 = e29;
                    long j17 = b10.getLong(i26);
                    e29 = i26;
                    int i27 = e30;
                    int i28 = b10.getInt(i27);
                    e30 = i27;
                    int i29 = e31;
                    int i30 = b10.getInt(i29);
                    e31 = i29;
                    int i31 = e32;
                    NetworkType d11 = b0.d(b10.getInt(i31));
                    e32 = i31;
                    int i32 = e33;
                    if (b10.getInt(i32) != 0) {
                        e33 = i32;
                        i12 = e34;
                        z11 = true;
                    } else {
                        e33 = i32;
                        i12 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        e34 = i12;
                        i13 = e35;
                        z12 = true;
                    } else {
                        e34 = i12;
                        i13 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        e35 = i13;
                        i14 = e36;
                        z13 = true;
                    } else {
                        e35 = i13;
                        i14 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i14) != 0) {
                        e36 = i14;
                        i15 = e37;
                        z14 = true;
                    } else {
                        e36 = i14;
                        i15 = e37;
                        z14 = false;
                    }
                    long j18 = b10.getLong(i15);
                    e37 = i15;
                    int i33 = e38;
                    long j19 = b10.getLong(i33);
                    e38 = i33;
                    int i34 = e39;
                    if (b10.isNull(i34)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(i34);
                    }
                    e39 = i34;
                    arrayList.add(new u(string, f10, string2, string3, g10, g11, j10, j11, j12, new androidx.work.d(d11, z11, z12, z13, z14, j18, j19, b0.b(blob3)), i17, c10, j13, j14, j15, j16, z10, e40, i23, i25, j17, i28, i30));
                    e10 = i19;
                    i16 = i18;
                }
                b10.close();
                vVar.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public int q(WorkInfo.State state, String str) {
        this.f44833a.d();
        u1.m b10 = this.f44837e.b();
        b10.z0(1, b0.j(state));
        if (str == null) {
            b10.S0(2);
        } else {
            b10.m0(2, str);
        }
        this.f44833a.e();
        try {
            int I = b10.I();
            this.f44833a.C();
            return I;
        } finally {
            this.f44833a.i();
            this.f44837e.h(b10);
        }
    }

    @Override // i2.v
    public void r(u uVar) {
        this.f44833a.d();
        this.f44833a.e();
        try {
            this.f44834b.j(uVar);
            this.f44833a.C();
        } finally {
            this.f44833a.i();
        }
    }

    @Override // i2.v
    public void s(String str, androidx.work.f fVar) {
        this.f44833a.d();
        u1.m b10 = this.f44840h.b();
        byte[] m10 = androidx.work.f.m(fVar);
        if (m10 == null) {
            b10.S0(1);
        } else {
            b10.F0(1, m10);
        }
        if (str == null) {
            b10.S0(2);
        } else {
            b10.m0(2, str);
        }
        this.f44833a.e();
        try {
            b10.I();
            this.f44833a.C();
        } finally {
            this.f44833a.i();
            this.f44840h.h(b10);
        }
    }

    @Override // i2.v
    public LiveData<List<u.c>> t(String str) {
        q1.v d10 = q1.v.d("SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        return this.f44833a.l().d(new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, true, new j(d10));
    }

    @Override // i2.v
    public void u(String str, long j10) {
        this.f44833a.d();
        u1.m b10 = this.f44841i.b();
        b10.z0(1, j10);
        if (str == null) {
            b10.S0(2);
        } else {
            b10.m0(2, str);
        }
        this.f44833a.e();
        try {
            b10.I();
            this.f44833a.C();
        } finally {
            this.f44833a.i();
            this.f44841i.h(b10);
        }
    }

    @Override // i2.v
    public List<u> v() {
        q1.v vVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE state=1", 0);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j10 = b10.getLong(e16);
                    long j11 = b10.getLong(e17);
                    long j12 = b10.getLong(e18);
                    int i16 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j13 = b10.getLong(e21);
                    long j14 = b10.getLong(e22);
                    int i17 = i15;
                    long j15 = b10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j16 = b10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (b10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = b10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = b10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    long j17 = b10.getLong(i25);
                    e29 = i25;
                    int i26 = e30;
                    int i27 = b10.getInt(i26);
                    e30 = i26;
                    int i28 = e31;
                    int i29 = b10.getInt(i28);
                    e31 = i28;
                    int i30 = e32;
                    NetworkType d11 = b0.d(b10.getInt(i30));
                    e32 = i30;
                    int i31 = e33;
                    if (b10.getInt(i31) != 0) {
                        e33 = i31;
                        i11 = e34;
                        z11 = true;
                    } else {
                        e33 = i31;
                        i11 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i11) != 0) {
                        e34 = i11;
                        i12 = e35;
                        z12 = true;
                    } else {
                        e34 = i11;
                        i12 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        e35 = i12;
                        i13 = e36;
                        z13 = true;
                    } else {
                        e35 = i12;
                        i13 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        e36 = i13;
                        i14 = e37;
                        z14 = true;
                    } else {
                        e36 = i13;
                        i14 = e37;
                        z14 = false;
                    }
                    long j18 = b10.getLong(i14);
                    e37 = i14;
                    int i32 = e38;
                    long j19 = b10.getLong(i32);
                    e38 = i32;
                    int i33 = e39;
                    if (b10.isNull(i33)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(i33);
                    }
                    e39 = i33;
                    arrayList.add(new u(string, f10, string2, string3, g10, g11, j10, j11, j12, new androidx.work.d(d11, z11, z12, z13, z14, j18, j19, b0.b(blob3)), i16, c10, j13, j14, j15, j16, z10, e40, i22, i24, j17, i27, i29));
                    e10 = i18;
                    i15 = i17;
                }
                b10.close();
                vVar.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public boolean w() {
        boolean z10 = false;
        q1.v d10 = q1.v.d("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            if (b10.moveToFirst()) {
                if (b10.getInt(0) != 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.v
    public List<u> x() {
        q1.v vVar;
        String string;
        String string2;
        String string3;
        byte[] blob;
        byte[] blob2;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        byte[] blob3;
        q1.v d10 = q1.v.d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time", 0);
        this.f44833a.d();
        Cursor b10 = s1.b.b(this.f44833a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "id");
            int e11 = s1.a.e(b10, "state");
            int e12 = s1.a.e(b10, "worker_class_name");
            int e13 = s1.a.e(b10, "input_merger_class_name");
            int e14 = s1.a.e(b10, "input");
            int e15 = s1.a.e(b10, "output");
            int e16 = s1.a.e(b10, "initial_delay");
            int e17 = s1.a.e(b10, "interval_duration");
            int e18 = s1.a.e(b10, "flex_duration");
            int e19 = s1.a.e(b10, "run_attempt_count");
            int e20 = s1.a.e(b10, "backoff_policy");
            int e21 = s1.a.e(b10, "backoff_delay_duration");
            int e22 = s1.a.e(b10, "last_enqueue_time");
            int e23 = s1.a.e(b10, "minimum_retention_duration");
            vVar = d10;
            try {
                int e24 = s1.a.e(b10, "schedule_requested_at");
                int e25 = s1.a.e(b10, "run_in_foreground");
                int e26 = s1.a.e(b10, "out_of_quota_policy");
                int e27 = s1.a.e(b10, "period_count");
                int e28 = s1.a.e(b10, "generation");
                int e29 = s1.a.e(b10, "next_schedule_time_override");
                int e30 = s1.a.e(b10, "next_schedule_time_override_generation");
                int e31 = s1.a.e(b10, "stop_reason");
                int e32 = s1.a.e(b10, "required_network_type");
                int e33 = s1.a.e(b10, "requires_charging");
                int e34 = s1.a.e(b10, "requires_device_idle");
                int e35 = s1.a.e(b10, "requires_battery_not_low");
                int e36 = s1.a.e(b10, "requires_storage_not_low");
                int e37 = s1.a.e(b10, "trigger_content_update_delay");
                int e38 = s1.a.e(b10, "trigger_max_content_delay");
                int e39 = s1.a.e(b10, "content_uri_triggers");
                int i15 = e23;
                ArrayList arrayList = new ArrayList(b10.getCount());
                while (b10.moveToNext()) {
                    if (b10.isNull(e10)) {
                        string = null;
                    } else {
                        string = b10.getString(e10);
                    }
                    WorkInfo.State f10 = b0.f(b10.getInt(e11));
                    if (b10.isNull(e12)) {
                        string2 = null;
                    } else {
                        string2 = b10.getString(e12);
                    }
                    if (b10.isNull(e13)) {
                        string3 = null;
                    } else {
                        string3 = b10.getString(e13);
                    }
                    if (b10.isNull(e14)) {
                        blob = null;
                    } else {
                        blob = b10.getBlob(e14);
                    }
                    androidx.work.f g10 = androidx.work.f.g(blob);
                    if (b10.isNull(e15)) {
                        blob2 = null;
                    } else {
                        blob2 = b10.getBlob(e15);
                    }
                    androidx.work.f g11 = androidx.work.f.g(blob2);
                    long j10 = b10.getLong(e16);
                    long j11 = b10.getLong(e17);
                    long j12 = b10.getLong(e18);
                    int i16 = b10.getInt(e19);
                    BackoffPolicy c10 = b0.c(b10.getInt(e20));
                    long j13 = b10.getLong(e21);
                    long j14 = b10.getLong(e22);
                    int i17 = i15;
                    long j15 = b10.getLong(i17);
                    int i18 = e10;
                    int i19 = e24;
                    long j16 = b10.getLong(i19);
                    e24 = i19;
                    int i20 = e25;
                    if (b10.getInt(i20) != 0) {
                        e25 = i20;
                        i10 = e26;
                        z10 = true;
                    } else {
                        e25 = i20;
                        i10 = e26;
                        z10 = false;
                    }
                    OutOfQuotaPolicy e40 = b0.e(b10.getInt(i10));
                    e26 = i10;
                    int i21 = e27;
                    int i22 = b10.getInt(i21);
                    e27 = i21;
                    int i23 = e28;
                    int i24 = b10.getInt(i23);
                    e28 = i23;
                    int i25 = e29;
                    long j17 = b10.getLong(i25);
                    e29 = i25;
                    int i26 = e30;
                    int i27 = b10.getInt(i26);
                    e30 = i26;
                    int i28 = e31;
                    int i29 = b10.getInt(i28);
                    e31 = i28;
                    int i30 = e32;
                    NetworkType d11 = b0.d(b10.getInt(i30));
                    e32 = i30;
                    int i31 = e33;
                    if (b10.getInt(i31) != 0) {
                        e33 = i31;
                        i11 = e34;
                        z11 = true;
                    } else {
                        e33 = i31;
                        i11 = e34;
                        z11 = false;
                    }
                    if (b10.getInt(i11) != 0) {
                        e34 = i11;
                        i12 = e35;
                        z12 = true;
                    } else {
                        e34 = i11;
                        i12 = e35;
                        z12 = false;
                    }
                    if (b10.getInt(i12) != 0) {
                        e35 = i12;
                        i13 = e36;
                        z13 = true;
                    } else {
                        e35 = i12;
                        i13 = e36;
                        z13 = false;
                    }
                    if (b10.getInt(i13) != 0) {
                        e36 = i13;
                        i14 = e37;
                        z14 = true;
                    } else {
                        e36 = i13;
                        i14 = e37;
                        z14 = false;
                    }
                    long j18 = b10.getLong(i14);
                    e37 = i14;
                    int i32 = e38;
                    long j19 = b10.getLong(i32);
                    e38 = i32;
                    int i33 = e39;
                    if (b10.isNull(i33)) {
                        blob3 = null;
                    } else {
                        blob3 = b10.getBlob(i33);
                    }
                    e39 = i33;
                    arrayList.add(new u(string, f10, string2, string3, g10, g11, j10, j11, j12, new androidx.work.d(d11, z11, z12, z13, z14, j18, j19, b0.b(blob3)), i16, c10, j13, j14, j15, j16, z10, e40, i22, i24, j17, i27, i29));
                    e10 = i18;
                    i15 = i17;
                }
                b10.close();
                vVar.release();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                b10.close();
                vVar.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            vVar = d10;
        }
    }

    @Override // i2.v
    public int y(String str) {
        this.f44833a.d();
        u1.m b10 = this.f44843k.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44833a.e();
        try {
            int I = b10.I();
            this.f44833a.C();
            return I;
        } finally {
            this.f44833a.i();
            this.f44843k.h(b10);
        }
    }

    @Override // i2.v
    public int z(String str) {
        this.f44833a.d();
        u1.m b10 = this.f44842j.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44833a.e();
        try {
            int I = b10.I();
            this.f44833a.C();
            return I;
        } finally {
            this.f44833a.i();
            this.f44842j.h(b10);
        }
    }
}
