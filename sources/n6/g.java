package n6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.s4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.f0;
import com.cv.lufick.common.model.g0;
import com.cv.lufick.common.model.l;
import com.ironsource.b9;
import h6.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* compiled from: TagsDBHandler.java */
/* loaded from: classes2.dex */
public class g {
    public static void a(String str, long j10, String str2, long j11) {
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("category_id", Long.valueOf(j10));
            contentValues.put("category_name", str);
            contentValues.put("category_created_date", str2);
            contentValues.put("new_modification_date", Long.valueOf(j11));
            m10.insertWithOnConflict("category_table", null, contentValues, 5);
        }
    }

    public static long b(com.cv.lufick.common.model.f fVar) {
        long j10;
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("category_id", Long.valueOf(fVar.f13850a));
            contentValues.put("category_name", fVar.a());
            contentValues.put("category_created_date", fVar.f13852c);
            b.a(contentValues);
            m10.insertWithOnConflict("category_table", null, contentValues, 5);
            j10 = fVar.f13850a;
        }
        return j10;
    }

    public static void c(long j10, long j11, String str) {
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("category_item_id", Long.valueOf(w4.L0()));
            contentValues.put("category_id", Long.valueOf(j10));
            contentValues.put("from_table_name", str);
            contentValues.put("document_id", Long.valueOf(j11));
            m10.insertWithOnConflict("category_items_table", null, contentValues, 5);
        }
    }

    private static com.cv.lufick.common.model.f d(Cursor cursor) {
        com.cv.lufick.common.model.f fVar = new com.cv.lufick.common.model.f();
        fVar.f13850a = cursor.getLong(cursor.getColumnIndex("category_id"));
        fVar.c(cursor.getString(cursor.getColumnIndex("category_name")));
        fVar.f13852c = cursor.getString(cursor.getColumnIndex("category_created_date"));
        return fVar;
    }

    private static f0 e(Cursor cursor) {
        f0 f0Var = new f0();
        f0Var.f13853a = cursor.getLong(cursor.getColumnIndex("category_item_id"));
        f0Var.f13854b = cursor.getLong(cursor.getColumnIndex("category_id"));
        f0Var.f13855c = cursor.getString(cursor.getColumnIndex("from_table_name"));
        f0Var.f13856d = cursor.getLong(cursor.getColumnIndex("document_id"));
        return f0Var;
    }

    public static String f() {
        return "CREATE TABLE IF NOT EXISTS category_items_table(category_item_id INTEGER PRIMARY KEY , category_id INTEGER , from_table_name TEXT , new_modification_date TEXT , document_id INTEGER   )";
    }

    public static String g() {
        return "CREATE TABLE IF NOT EXISTS category_table(category_id INTEGER PRIMARY KEY , category_name TEXT , category_created_date TEXT , new_modification_date TEXT , category_item_sequence INTEGER DEFAULT 0  )";
    }

    public static void h(long j10) {
        synchronized (CVDatabaseHandler.c2()) {
            try {
                Iterator<f0> it2 = p("SELECT * FROM category_items_table WHERE document_id=" + j10).iterator();
                while (it2.hasNext()) {
                    i(it2.next());
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static void i(f0 f0Var) {
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            m10.delete("category_items_table", "category_item_id=" + f0Var.f13853a, null);
            b.e(m(), new l("category_items_table", "category_item_id", String.valueOf(f0Var.f13853a)));
        }
    }

    public static void j(long j10) {
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            m10.delete("category_table", "category_id=" + j10, null);
            b.e(m(), new l("category_table", "category_id", String.valueOf(j10)));
            k(j10);
        }
    }

    public static void k(long j10) {
        synchronized (CVDatabaseHandler.c2()) {
            try {
                Iterator<f0> it2 = p("SELECT * FROM category_items_table WHERE category_id=" + j10).iterator();
                while (it2.hasNext()) {
                    i(it2.next());
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static ArrayList<com.cv.lufick.common.model.f> l() {
        ArrayList<com.cv.lufick.common.model.f> arrayList;
        synchronized (CVDatabaseHandler.c2()) {
            arrayList = new ArrayList<>();
            Cursor rawQuery = m().rawQuery("SELECT * FROM category_table  " + s4.e() + "", null);
            while (rawQuery.moveToNext()) {
                arrayList.add(d(rawQuery));
            }
            LocalDatabase.s(rawQuery);
        }
        return arrayList;
    }

    private static SQLiteDatabase m() {
        return CVDatabaseHandler.c2().M1();
    }

    public static HashSet<Long> n(long j10) {
        HashSet<Long> hashSet;
        synchronized (CVDatabaseHandler.c2()) {
            hashSet = new HashSet<>();
            Cursor rawQuery = m().rawQuery("SELECT * FROM category_items_table WHERE category_id=" + j10, null);
            if (rawQuery.moveToFirst()) {
                do {
                    Long valueOf = Long.valueOf(rawQuery.getLong(rawQuery.getColumnIndex("document_id")));
                    if (valueOf != null && valueOf.longValue() != 0) {
                        hashSet.add(valueOf);
                    }
                } while (rawQuery.moveToNext());
                rawQuery.close();
            } else {
                rawQuery.close();
            }
        }
        return hashSet;
    }

    public static f0 o(long j10, long j11, String str) {
        ArrayList<f0> p10 = p("SELECT * FROM category_items_table WHERE document_id=" + j11 + " AND category_id" + b9.i.f23662b + j10 + " AND from_table_name='" + str + "'");
        if (p10.size() > 0) {
            return p10.get(0);
        }
        return null;
    }

    private static ArrayList<f0> p(String str) {
        ArrayList<f0> arrayList;
        synchronized (CVDatabaseHandler.c2()) {
            arrayList = new ArrayList<>();
            Cursor rawQuery = m().rawQuery(str, null);
            while (rawQuery.moveToNext()) {
                arrayList.add(e(rawQuery));
            }
            LocalDatabase.s(rawQuery);
        }
        return arrayList;
    }

    public static ArrayList<com.mikepenz.fastadapter.items.a> q() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList;
        synchronized (CVDatabaseHandler.c2()) {
            arrayList = new ArrayList<>();
            Iterator<com.cv.lufick.common.model.f> it2 = l().iterator();
            while (it2.hasNext()) {
                arrayList.add(new v(it2.next()));
            }
        }
        return arrayList;
    }

    public static void r(com.cv.lufick.common.model.f fVar) {
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            ContentValues contentValues = new ContentValues();
            contentValues.put("category_name", fVar.a());
            contentValues.put("new_modification_date", w4.T());
            m10.update("category_table", contentValues, "category_id=" + fVar.f13850a, null);
        }
    }

    public static void s(List<g0> list) {
        synchronized (CVDatabaseHandler.c2()) {
            SQLiteDatabase m10 = m();
            m10.beginTransaction();
            SQLiteStatement compileStatement = m10.compileStatement("UPDATE category_table SET category_item_sequence=? WHERE category_id = ?");
            for (int i10 = 0; i10 < list.size(); i10++) {
                compileStatement.bindLong(1, i10);
                compileStatement.bindLong(2, list.get(i10).f13861a.f13850a);
                compileStatement.execute();
            }
            m10.setTransactionSuccessful();
            m10.endTransaction();
        }
    }
}
