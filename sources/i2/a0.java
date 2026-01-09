package i2;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import i2.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
/* compiled from: WorkTagDao_Impl.java */
/* loaded from: classes.dex */
public final class a0 implements z {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44744a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<y> f44745b;

    /* renamed from: c  reason: collision with root package name */
    private final q1.b0 f44746c;

    /* compiled from: WorkTagDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.i<y> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, y yVar) {
            if (yVar.a() == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, yVar.a());
            }
            if (yVar.b() == null) {
                mVar.S0(2);
            } else {
                mVar.m0(2, yVar.b());
            }
        }
    }

    /* compiled from: WorkTagDao_Impl.java */
    /* loaded from: classes.dex */
    class b extends q1.b0 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public a0(RoomDatabase roomDatabase) {
        this.f44744a = roomDatabase;
        this.f44745b = new a(roomDatabase);
        this.f44746c = new b(roomDatabase);
    }

    public static List<Class<?>> f() {
        return Collections.emptyList();
    }

    @Override // i2.z
    public List<String> b(String str) {
        String string;
        q1.v d10 = q1.v.d("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44744a.d();
        Cursor b10 = s1.b.b(this.f44744a, d10, false, null);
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

    @Override // i2.z
    public void c(String str) {
        this.f44744a.d();
        u1.m b10 = this.f44746c.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44744a.e();
        try {
            b10.I();
            this.f44744a.C();
        } finally {
            this.f44744a.i();
            this.f44746c.h(b10);
        }
    }

    @Override // i2.z
    public void d(y yVar) {
        this.f44744a.d();
        this.f44744a.e();
        try {
            this.f44745b.j(yVar);
            this.f44744a.C();
        } finally {
            this.f44744a.i();
        }
    }

    @Override // i2.z
    public void e(String str, Set<String> set) {
        z.a.a(this, str, set);
    }
}
