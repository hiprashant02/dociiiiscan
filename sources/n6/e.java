package n6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.model.d0;
/* compiled from: SecurityDBHandler.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static Boolean f49112a;

    public static void a() {
        f49112a = null;
    }

    public static String b() {
        return "CREATE TABLE IF NOT EXISTS security_profile_table(security_id INTEGER PRIMARY KEY , global_password TEXT , email TEXT , security_question1 TEXT , security_question2 TEXT , security_answer1 TEXT , security_answer2 TEXT , security_created_date TEXT , new_modification_date TEXT   )";
    }

    public static void c() {
        synchronized (LocalDatabase.I0()) {
            d().delete("security_profile_table", "security_id=123456789", null);
            CVDatabaseHandler.c2().z2();
        }
    }

    private static SQLiteDatabase d() {
        return LocalDatabase.I0().getWritableDatabase();
    }

    public static d0 e() {
        d0 d0Var;
        synchronized (LocalDatabase.I0()) {
            d0Var = null;
            Cursor rawQuery = d().rawQuery("SELECT * FROM security_profile_table WHERE security_id = 123456789", null);
            if (rawQuery.moveToNext()) {
                d0Var = new d0();
                d0Var.m(rawQuery.getLong(rawQuery.getColumnIndex("security_id")));
                d0Var.i(rawQuery.getString(rawQuery.getColumnIndex("global_password")));
                d0Var.h(rawQuery.getString(rawQuery.getColumnIndex("email")));
                d0Var.j(rawQuery.getString(rawQuery.getColumnIndex("security_question1")));
                d0Var.k(rawQuery.getString(rawQuery.getColumnIndex("security_question2")));
                d0Var.l(rawQuery.getString(rawQuery.getColumnIndex("security_created_date")));
                d0Var.f(rawQuery.getString(rawQuery.getColumnIndex("security_answer1")));
                d0Var.g(rawQuery.getString(rawQuery.getColumnIndex("security_answer2")));
            }
            LocalDatabase.s(rawQuery);
        }
        return d0Var;
    }

    public static boolean f() {
        boolean z10;
        if (f49112a == null) {
            if (e() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            f49112a = Boolean.valueOf(z10);
        }
        return f49112a.booleanValue();
    }

    public static long g(d0 d0Var) {
        long j10;
        synchronized (LocalDatabase.I0()) {
            SQLiteDatabase d10 = d();
            ContentValues contentValues = new ContentValues();
            contentValues.put("security_id", (Long) 123456789L);
            contentValues.put("global_password", d0Var.f13816b);
            contentValues.put("email", d0Var.f13817c);
            contentValues.put("security_question1", d0Var.f13818d);
            contentValues.put("security_question2", d0Var.f13819e);
            contentValues.put("security_answer1", d0Var.f13820f);
            contentValues.put("security_answer2", d0Var.f13821g);
            contentValues.put("security_created_date", d0Var.f13822h);
            d10.insertWithOnConflict("security_profile_table", null, contentValues, 5);
            j10 = d0Var.f13815a;
        }
        return j10;
    }
}
