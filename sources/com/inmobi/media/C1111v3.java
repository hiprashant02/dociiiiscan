package com.inmobi.media;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
/* renamed from: com.inmobi.media.v3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1111v3 {

    /* renamed from: b  reason: collision with root package name */
    public static final SQLiteDatabase f23047b;

    /* renamed from: a  reason: collision with root package name */
    public static final C1111v3 f23046a = new C1111v3();

    /* renamed from: c  reason: collision with root package name */
    public static final Object f23048c = new Object();

    static {
        try {
            f23047b = new C1097u3(Kb.d()).getWritableDatabase();
        } catch (Exception unused) {
        }
    }

    public static final int a(String tableName, ContentValues contentValues, String str, String[] strArr) {
        kotlin.jvm.internal.r.g(tableName, "tableName");
        synchronized (f23048c) {
            long a10 = a(tableName, contentValues);
            if (a10 == -1) {
                return b(tableName, contentValues, str, strArr);
            }
            return (int) a10;
        }
    }

    public static final int b(String tableName, ContentValues contentValues, String str, String[] strArr) {
        int i10;
        kotlin.jvm.internal.r.g(tableName, "tableName");
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            if (sQLiteDatabase != null) {
                i10 = sQLiteDatabase.updateWithOnConflict(tableName, contentValues, str, strArr, 4);
            } else {
                kotlin.jvm.internal.r.f("v3", "TAG");
                i10 = -1;
            }
        }
        return i10;
    }

    public static final long a(String tableName, ContentValues contentValues) {
        long j10;
        kotlin.jvm.internal.r.g(tableName, "tableName");
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            if (sQLiteDatabase != null) {
                j10 = sQLiteDatabase.insertWithOnConflict(tableName, null, contentValues, 4);
            } else {
                kotlin.jvm.internal.r.f("v3", "TAG");
                j10 = -1;
            }
        }
        return j10;
    }

    public static final List<ContentValues> b(String tableName, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Cursor query;
        List<ContentValues> j10;
        kotlin.jvm.internal.r.g(tableName, "tableName");
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            query = sQLiteDatabase != null ? sQLiteDatabase.query(tableName, strArr, str, strArr2, str2, str3, str4, str5) : null;
            xj.e0 e0Var = xj.e0.f54843a;
        }
        if (query == null) {
            j10 = yj.r.j();
            return j10;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (query.moveToFirst()) {
                do {
                    ContentValues contentValues = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(query, contentValues);
                    arrayList.add(contentValues);
                } while (query.moveToNext());
                hk.b.a(query, null);
                return arrayList;
            }
            hk.b.a(query, null);
            return arrayList;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                hk.b.a(query, th2);
                throw th3;
            }
        }
    }

    public static final int a(String tableName, String str, String[] strArr) {
        int i10;
        kotlin.jvm.internal.r.g(tableName, "tableName");
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            if (sQLiteDatabase != null) {
                i10 = sQLiteDatabase.delete(tableName, str, strArr);
            } else {
                kotlin.jvm.internal.r.f("v3", "TAG");
                i10 = 0;
            }
        }
        return i10;
    }

    public static final void a(String tableName) {
        kotlin.jvm.internal.r.g(tableName, "tableName");
        String str = "DROP TABLE IF EXISTS \"" + tableName + '\"';
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str);
                xj.e0 e0Var = xj.e0.f54843a;
            }
        }
    }

    public final void a(String tableName, String tableSchema) {
        kotlin.jvm.internal.r.g(tableName, "tableName");
        kotlin.jvm.internal.r.g(tableSchema, "tableSchema");
        String str = "CREATE TABLE IF NOT EXISTS " + tableName + tableSchema + ';';
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str);
                xj.e0 e0Var = xj.e0.f54843a;
            }
        }
    }

    public static final int a(String tableName, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        Cursor query;
        int columnIndex;
        kotlin.jvm.internal.r.g(tableName, "tableName");
        synchronized (f23048c) {
            SQLiteDatabase sQLiteDatabase = f23047b;
            query = sQLiteDatabase != null ? sQLiteDatabase.query(tableName, new String[]{"COUNT(*) AS count"}, str, strArr2, str2, str3, str4, str5) : null;
            xj.e0 e0Var = xj.e0.f54843a;
        }
        int i10 = 0;
        if (query != null) {
            try {
                if (query.moveToFirst() && (columnIndex = query.getColumnIndex("count")) >= 0) {
                    i10 = query.getInt(columnIndex);
                }
                hk.b.a(query, null);
            } catch (Exception unused) {
            }
        }
        return i10;
    }
}
