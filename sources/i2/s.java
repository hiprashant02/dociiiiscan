package i2;

import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.List;
/* compiled from: WorkProgressDao_Impl.java */
/* loaded from: classes.dex */
public final class s implements r {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44781a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<q> f44782b;

    /* renamed from: c  reason: collision with root package name */
    private final q1.b0 f44783c;

    /* renamed from: d  reason: collision with root package name */
    private final q1.b0 f44784d;

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.i<q> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, q qVar) {
            if (qVar.b() == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, qVar.b());
            }
            byte[] m10 = androidx.work.f.m(qVar.a());
            if (m10 == null) {
                mVar.S0(2);
            } else {
                mVar.F0(2, m10);
            }
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    class b extends q1.b0 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* loaded from: classes.dex */
    class c extends q1.b0 {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE FROM WorkProgress";
        }
    }

    public s(RoomDatabase roomDatabase) {
        this.f44781a = roomDatabase;
        this.f44782b = new a(roomDatabase);
        this.f44783c = new b(roomDatabase);
        this.f44784d = new c(roomDatabase);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // i2.r
    public void a(q qVar) {
        this.f44781a.d();
        this.f44781a.e();
        try {
            this.f44782b.j(qVar);
            this.f44781a.C();
        } finally {
            this.f44781a.i();
        }
    }

    @Override // i2.r
    public void b() {
        this.f44781a.d();
        u1.m b10 = this.f44784d.b();
        this.f44781a.e();
        try {
            b10.I();
            this.f44781a.C();
        } finally {
            this.f44781a.i();
            this.f44784d.h(b10);
        }
    }

    @Override // i2.r
    public void delete(String str) {
        this.f44781a.d();
        u1.m b10 = this.f44783c.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44781a.e();
        try {
            b10.I();
            this.f44781a.C();
        } finally {
            this.f44781a.i();
            this.f44783c.h(b10);
        }
    }
}
