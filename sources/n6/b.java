package n6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;
import com.cv.lufick.common.db.AbstractSyncDatabase;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.l;
import com.cv.lufick.common.model.p;
import java.util.ArrayList;
import java.util.HashSet;
/* compiled from: CommonDBFunction.java */
/* loaded from: classes2.dex */
public abstract class b {
    public static void a(ContentValues contentValues) {
        contentValues.put("new_modification_date", Long.valueOf(System.currentTimeMillis()));
    }

    public static synchronized ArrayList<l> b(SQLiteDatabase sQLiteDatabase, HashSet<String> hashSet) {
        ArrayList<l> arrayList;
        synchronized (b.class) {
            arrayList = new ArrayList<>();
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM delete_table_new", null);
            while (rawQuery.moveToNext()) {
                long j10 = rawQuery.getLong(rawQuery.getColumnIndexOrThrow("primary_id"));
                if (hashSet == null || !hashSet.contains(String.valueOf(j10))) {
                    l lVar = new l(null, null, null);
                    lVar.h(j10);
                    lVar.l(rawQuery.getString(rawQuery.getColumnIndexOrThrow("table_name")));
                    lVar.i(rawQuery.getString(rawQuery.getColumnIndexOrThrow("table_id_column_name")));
                    lVar.j(rawQuery.getString(rawQuery.getColumnIndexOrThrow("table_id_column_value")));
                    lVar.k(rawQuery.getString(rawQuery.getColumnIndexOrThrow("table_e_id")));
                    lVar.g(rawQuery.getLong(rawQuery.getColumnIndexOrThrow("new_modification_date")));
                    arrayList.add(lVar);
                }
            }
            rawQuery.close();
        }
        return arrayList;
    }

    public static synchronized ArrayList<String> c(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList;
        synchronized (b.class) {
            arrayList = new ArrayList<>();
            Cursor cursor = null;
            try {
                cursor = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
                if (cursor.moveToFirst()) {
                    while (!cursor.isAfterLast()) {
                        arrayList.add(cursor.getString(cursor.getColumnIndex("name")));
                        cursor.moveToNext();
                    }
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            AbstractSyncDatabase.b(cursor);
        }
        return arrayList;
    }

    public static synchronized ArrayList<String> d(SQLiteDatabase sQLiteDatabase, String str) {
        ArrayList<String> arrayList;
        synchronized (b.class) {
            arrayList = new ArrayList<>();
            Cursor cursor = null;
            try {
                cursor = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
                for (int i10 = 0; i10 < cursor.getColumnCount(); i10++) {
                    arrayList.add(cursor.getColumnName(i10));
                }
            } catch (Exception e10) {
                Log.e("BackUpDatabase", "Error : getColumnList", e10);
            }
            AbstractSyncDatabase.b(cursor);
        }
        return arrayList;
    }

    public static synchronized void e(SQLiteDatabase sQLiteDatabase, l lVar) {
        synchronized (b.class) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("primary_id", Long.valueOf(w4.L0()));
            contentValues.put("table_name", lVar.f());
            contentValues.put("table_id_column_name", lVar.c());
            contentValues.put("table_id_column_value", lVar.d());
            if (!TextUtils.isEmpty(lVar.e())) {
                contentValues.put("table_e_id", lVar.e());
            }
            a(contentValues);
            sQLiteDatabase.insertWithOnConflict("delete_table_new", null, contentValues, 5);
        }
    }

    public static synchronized void f(SQLiteDatabase sQLiteDatabase, p pVar) {
        synchronized (b.class) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("primary_id", Long.valueOf(w4.L0()));
            contentValues.put("table_name", "image_items");
            contentValues.put("table_id_column_name", "image_id");
            contentValues.put("table_id_column_value", Long.valueOf(pVar.B()));
            contentValues.put("table_e_id", Long.valueOf(pVar.z()));
            a(contentValues);
            sQLiteDatabase.insertWithOnConflict("delete_table_new", null, contentValues, 5);
        }
    }

    public static synchronized boolean g(SQLiteDatabase sQLiteDatabase, String str, long j10) {
        synchronized (b.class) {
            Cursor cursor = null;
            try {
                cursor = sQLiteDatabase.query("delete_table_new", null, "table_name=? AND table_id_column_value =? ", new String[]{str, String.valueOf(j10)}, null, null, null);
                if (cursor.moveToNext()) {
                    AbstractSyncDatabase.b(cursor);
                    return true;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            AbstractSyncDatabase.b(cursor);
            return false;
        }
    }
}
