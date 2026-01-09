package i2;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: WorkNameDao_Impl.java */
/* loaded from: classes.dex */
public final class p implements o {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44776a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<n> f44777b;

    /* compiled from: WorkNameDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.i<n> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, n nVar) {
            if (nVar.a() == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, nVar.a());
            }
            if (nVar.b() == null) {
                mVar.S0(2);
            } else {
                mVar.m0(2, nVar.b());
            }
        }
    }

    public p(RoomDatabase roomDatabase) {
        this.f44776a = roomDatabase;
        this.f44777b = new a(roomDatabase);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // i2.o
    public List<String> a(String str) {
        String string;
        q1.v d10 = q1.v.d("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44776a.d();
        Cursor b10 = s1.b.b(this.f44776a, d10, false, null);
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

    @Override // i2.o
    public void b(n nVar) {
        this.f44776a.d();
        this.f44776a.e();
        try {
            this.f44777b.j(nVar);
            this.f44776a.C();
        } finally {
            this.f44776a.i();
        }
    }
}
