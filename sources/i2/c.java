package i2;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: DependencyDao_Impl.java */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44754a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<i2.a> f44755b;

    /* compiled from: DependencyDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.i<i2.a> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, i2.a aVar) {
            if (aVar.b() == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, aVar.b());
            }
            if (aVar.a() == null) {
                mVar.S0(2);
            } else {
                mVar.m0(2, aVar.a());
            }
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.f44754a = roomDatabase;
        this.f44755b = new a(roomDatabase);
    }

    public static List<Class<?>> e() {
        return Collections.emptyList();
    }

    @Override // i2.b
    public List<String> a(String str) {
        String string;
        q1.v d10 = q1.v.d("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44754a.d();
        Cursor b10 = s1.b.b(this.f44754a, d10, false, null);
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

    @Override // i2.b
    public boolean b(String str) {
        boolean z10 = true;
        q1.v d10 = q1.v.d("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44754a.d();
        boolean z11 = false;
        Cursor b10 = s1.b.b(this.f44754a, d10, false, null);
        try {
            if (b10.moveToFirst()) {
                if (b10.getInt(0) == 0) {
                    z10 = false;
                }
                z11 = z10;
            }
            return z11;
        } finally {
            b10.close();
            d10.release();
        }
    }

    @Override // i2.b
    public void c(i2.a aVar) {
        this.f44754a.d();
        this.f44754a.e();
        try {
            this.f44755b.j(aVar);
            this.f44754a.C();
        } finally {
            this.f44754a.i();
        }
    }

    @Override // i2.b
    public boolean d(String str) {
        boolean z10 = true;
        q1.v d10 = q1.v.d("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44754a.d();
        boolean z11 = false;
        Cursor b10 = s1.b.b(this.f44754a, d10, false, null);
        try {
            if (b10.moveToFirst()) {
                if (b10.getInt(0) == 0) {
                    z10 = false;
                }
                z11 = z10;
            }
            return z11;
        } finally {
            b10.close();
            d10.release();
        }
    }
}
