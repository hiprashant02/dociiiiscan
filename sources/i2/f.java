package i2;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.Collections;
import java.util.List;
/* compiled from: PreferenceDao_Impl.java */
/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f44759a;

    /* renamed from: b  reason: collision with root package name */
    private final q1.i<d> f44760b;

    /* compiled from: PreferenceDao_Impl.java */
    /* loaded from: classes.dex */
    class a extends q1.i<d> {
        a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // q1.b0
        public String e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // q1.i
        /* renamed from: k */
        public void i(u1.m mVar, d dVar) {
            if (dVar.a() == null) {
                mVar.S0(1);
            } else {
                mVar.m0(1, dVar.a());
            }
            if (dVar.b() == null) {
                mVar.S0(2);
            } else {
                mVar.z0(2, dVar.b().longValue());
            }
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f44759a = roomDatabase;
        this.f44760b = new a(roomDatabase);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // i2.e
    public void a(d dVar) {
        this.f44759a.d();
        this.f44759a.e();
        try {
            this.f44760b.j(dVar);
            this.f44759a.C();
        } finally {
            this.f44759a.i();
        }
    }

    @Override // i2.e
    public Long b(String str) {
        q1.v d10 = q1.v.d("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            d10.S0(1);
        } else {
            d10.m0(1, str);
        }
        this.f44759a.d();
        Long l10 = null;
        Cursor b10 = s1.b.b(this.f44759a, d10, false, null);
        try {
            if (b10.moveToFirst() && !b10.isNull(0)) {
                l10 = Long.valueOf(b10.getLong(0));
            }
            return l10;
        } finally {
            b10.close();
            d10.release();
        }
    }
}
