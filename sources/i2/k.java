package i2;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import i2.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: SystemIdInfoDao_Impl.java */
/* loaded from: classes.dex */
public final class k implements j {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44765a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<i> f44766b;

    /* renamed from: c  reason: collision with root package name */
    private final q1.b0 f44767c;

    /* renamed from: d  reason: collision with root package name */
    private final q1.b0 f44768d;

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.i<i> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, i iVar) {
            String str = iVar.f44762a;
            if (str == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, str);
            }
            mVar.z0(2, iVar.a());
            mVar.z0(3, iVar.f44764c);
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    class b extends q1.b0 {
        b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* loaded from: classes.dex */
    class c extends q1.b0 {
        c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public k(RoomDatabase roomDatabase) {
        this.f44765a = roomDatabase;
        this.f44766b = new a(roomDatabase);
        this.f44767c = new b(roomDatabase);
        this.f44768d = new c(roomDatabase);
    }

    public static List<Class<?>> j() {
        return Collections.emptyList();
    }

    @Override // i2.j
    public i a(m mVar) {
        return j.a.a(this, mVar);
    }

    @Override // i2.j
    public i b(String str, int i10) {
        q1.v d10 = q1.v.d("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        d10.z0(2, i10);
        this.f44765a.d();
        i iVar = null;
        String string = null;
        Cursor b10 = s1.b.b(this.f44765a, d10, false, null);
        try {
            int e10 = s1.a.e(b10, "work_spec_id");
            int e11 = s1.a.e(b10, "generation");
            int e12 = s1.a.e(b10, "system_id");
            if (b10.moveToFirst()) {
                if (!b10.isNull(e10)) {
                    string = b10.getString(e10);
                }
                iVar = new i(string, b10.getInt(e11), b10.getInt(e12));
            }
            return iVar;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.j
    public List<String> c() {
        String string;
        q1.v d10 = q1.v.d("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f44765a.d();
        Cursor b10 = s1.b.b(this.f44765a, d10, false, null);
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

    @Override // i2.j
    public void f(String str, int i10) {
        this.f44765a.d();
        u1.m b10 = this.f44767c.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        b10.z0(2, i10);
        this.f44765a.e();
        try {
            b10.I();
            this.f44765a.C();
        } finally {
            this.f44765a.i();
            this.f44767c.h(b10);
        }
    }

    @Override // i2.j
    public void g(i iVar) {
        this.f44765a.d();
        this.f44765a.e();
        try {
            this.f44766b.j(iVar);
            this.f44765a.C();
        } finally {
            this.f44765a.i();
        }
    }

    @Override // i2.j
    public void h(String str) {
        this.f44765a.d();
        u1.m b10 = this.f44768d.b();
        if (str == null) {
            b10.S0(1);
        } else {
            b10.m0(1, str);
        }
        this.f44765a.e();
        try {
            b10.I();
            this.f44765a.C();
        } finally {
            this.f44765a.i();
            this.f44768d.h(b10);
        }
    }

    @Override // i2.j
    public void i(m mVar) {
        j.a.b(this, mVar);
    }
}
