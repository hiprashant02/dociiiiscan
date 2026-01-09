package com.cv.lufick.common.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.model.SearchResults;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.helper.s4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.a0;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.i;
import com.cv.lufick.common.model.k;
import com.cv.lufick.common.model.l;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.v;
import com.cv.lufick.common.model.x;
import com.cv.lufick.common.model.z;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import g5.g8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;
import n6.b;
import n6.g;
/* loaded from: classes2.dex */
public class CVDatabaseHandler extends SQLiteOpenHelper {

    /* renamed from: c  reason: collision with root package name */
    private static CVDatabaseHandler f13241c;

    /* renamed from: a  reason: collision with root package name */
    private final Context f13242a;

    /* renamed from: b  reason: collision with root package name */
    private SQLiteDatabase f13243b;

    public CVDatabaseHandler(Context context) {
        super(context, "CvDocScanner", (SQLiteDatabase.CursorFactory) null, 27);
        this.f13243b = null;
        this.f13242a = context;
    }

    public static boolean C0(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        boolean z10 = false;
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("SELECT * FROM " + str + " LIMIT 0", null);
            if (cursor.getColumnIndex(str2) != -1) {
                z10 = true;
            }
            try {
                cursor.close();
            } catch (Exception unused) {
            }
            return z10;
        } catch (Exception unused2) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused3) {
                }
            }
            return false;
        } catch (Throwable th2) {
            if (cursor != null) {
                try {
                    cursor.close();
                } catch (Exception unused4) {
                }
            }
            throw th2;
        }
    }

    private e E1(Cursor cursor) {
        e eVar = new e();
        long j10 = cursor.getLong(cursor.getColumnIndex("bucket_id"));
        long j11 = cursor.getLong(cursor.getColumnIndex("parent_bucket_id"));
        String string = cursor.getString(cursor.getColumnIndex("bucket_name"));
        String string2 = cursor.getString(cursor.getColumnIndex("create_date"));
        int i10 = cursor.getInt(cursor.getColumnIndex("verson_count"));
        int i11 = cursor.getInt(cursor.getColumnIndex("deleted"));
        if (cursor.getColumnIndex("new_modification_date") >= 0) {
            eVar.F(cursor.getString(cursor.getColumnIndex("new_modification_date")));
        }
        eVar.B(j10);
        eVar.H(j11);
        eVar.G(string);
        eVar.C(string2);
        eVar.I(i10);
        eVar.E(i11);
        eVar.D(cursor.getInt(cursor.getColumnIndex("is_locked")));
        eVar.A(cursor.getString(cursor.getColumnIndex("bucket_color")));
        return eVar;
    }

    private synchronized void G0(q qVar, Cursor cursor) {
        qVar.Y(cursor.getLong(cursor.getColumnIndex("folder_id")));
        qVar.M(cursor.getLong(cursor.getColumnIndex("bucket_id")));
        qVar.g0(cursor.getString(cursor.getColumnIndex("folder_name")));
        qVar.P(cursor.getString(cursor.getColumnIndex("create_date")));
        qVar.e0(cursor.getInt(cursor.getColumnIndex("deleted")));
        qVar.m0(cursor.getInt(cursor.getColumnIndex("verson_count")));
        qVar.W(cursor.getInt(cursor.getColumnIndex("folder_favorite")));
        qVar.f0(cursor.getString(cursor.getColumnIndex("last_used")));
        qVar.b0(cursor.getInt(cursor.getColumnIndex("is_locked")));
        qVar.X(cursor.getString(cursor.getColumnIndex("image_sorting_mode")));
        qVar.R(y0.a(cursor.getString(cursor.getColumnIndex("document_category"))));
        qVar.S(y0.b(cursor.getString(cursor.getColumnIndex("document_subtype"))));
        qVar.Q(cursor.getInt(cursor.getColumnIndex("document_page_count")));
        qVar.h0(cursor.getInt(cursor.getColumnIndex("new_entry_flag")));
        qVar.Z(cursor.getInt(cursor.getColumnIndex("is_cloud_sync")));
        qVar.N(cursor.getString(cursor.getColumnIndex("cloud_sync_date")));
        if (cursor.getColumnIndex("folder_trashed_date") >= 0) {
            qVar.l0(cursor.getString(cursor.getColumnIndex("folder_trashed_date")));
        }
    }

    private synchronized void I0(p pVar, Cursor cursor) {
        pVar.j0(cursor.getLong(cursor.getColumnIndex("image_id")));
        pVar.g0(cursor.getLong(cursor.getColumnIndex("folder_id")));
        pVar.v0(cursor.getString(cursor.getColumnIndex("image_name")));
        pVar.b0(cursor.getString(cursor.getColumnIndex("create_date")));
        pVar.n0(cursor.getInt(cursor.getColumnIndex("deleted")));
        pVar.r0(cursor.getInt(cursor.getColumnIndex("item_sequence")));
        pVar.Y(cursor.getInt(cursor.getColumnIndex("cloud_sync")));
        pVar.k0(cursor.getInt(cursor.getColumnIndex("image_favorite")));
        pVar.Z(cursor.getLong(cursor.getColumnIndex("image_cloud_sync_date")));
        pVar.l0(cursor.getInt(cursor.getColumnIndex("new_entry_flag")));
        pVar.t0(cursor.getString(cursor.getColumnIndex("notes_on_image")));
        pVar.d0(cursor.getString(cursor.getColumnIndex("image_edge_detectes_points")));
        pVar.f0(cursor.getString(cursor.getColumnIndex("image_filter_applied")));
        pVar.e0(cursor.getFloat(cursor.getColumnIndex("image_edit_rotation")));
        pVar.p0(e0.e(cursor.getString(cursor.getColumnIndex("image_trashed"))));
        pVar.w0(cursor.getString(cursor.getColumnIndex("image_trashed_date")));
        int columnIndex = cursor.getColumnIndex("image_type");
        if (columnIndex >= 0) {
            pVar.m0(cursor.getString(columnIndex));
        }
        pVar.f13943u = cursor.getPosition();
    }

    private synchronized int L1(String str) {
        int i10;
        Cursor rawQuery = M1().rawQuery(str, null);
        if (rawQuery.moveToFirst()) {
            do {
                i10 = rawQuery.getCount();
            } while (rawQuery.moveToNext());
        } else {
            i10 = 0;
        }
        rawQuery.close();
        return i10;
    }

    public static synchronized CVDatabaseHandler c2() {
        synchronized (CVDatabaseHandler.class) {
            synchronized (CVDatabaseHandler.class) {
                if (f13241c == null) {
                    f13241c = new CVDatabaseHandler(c.d());
                }
            }
            return f13241c;
        }
        return f13241c;
    }

    private String d2(a aVar) {
        if (aVar.f13254f != -1) {
            return " LIMIT " + aVar.f13254f;
        }
        return "";
    }

    private synchronized String l2(boolean z10) {
        if (z10) {
            return " image_trashed = 'true' ";
        }
        return " (image_trashed != 'true' OR image_trashed IS NULL ) ";
    }

    private synchronized String m2(TrashQueryEnum trashQueryEnum) {
        if (trashQueryEnum == TrashQueryEnum.ONLY_TRASHED) {
            return " AND image_trashed = 'true' ";
        }
        if (trashQueryEnum == TrashQueryEnum.ONLY_NON_TRASHED) {
            return " AND  (image_trashed != 'true' OR image_trashed IS NULL ) ";
        }
        return "";
    }

    private boolean v(q qVar, String[] strArr, SearchResults searchResults, ArrayList<Long> arrayList) {
        for (String str : strArr) {
            if (w4.s(qVar.D(), str)) {
                if (arrayList != null) {
                    qVar.j0(arrayList);
                }
                searchResults.docNameMatchedResults.add(qVar);
                return true;
            }
        }
        return false;
    }

    private synchronized void w(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    private void x(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        if (!C0(sQLiteDatabase, str, str2)) {
            sQLiteDatabase.execSQL("ALTER TABLE " + str + " ADD COLUMN " + str2 + TokenAuthenticationScheme.SCHEME_DELIMITER + str3);
        }
    }

    public SearchResults A1(String str, long j10, boolean z10) {
        ArrayList<q> R1;
        if (j10 == 0) {
            R1 = t1(new n6.c(-1L, 0));
        } else {
            R1 = R1(j10);
        }
        SearchResults searchResults = new SearchResults();
        HashMap<Long, ArrayList<Long>> hashMap = new HashMap<>();
        if (z10) {
            searchResults.pageNameMatchedResults = b2(str);
        }
        LocalDatabase.I0().a0(hashMap, str);
        String[] E1 = w4.E1(str);
        for (q qVar : R1) {
            ArrayList<Long> arrayList = hashMap.get(Long.valueOf(qVar.A()));
            if (arrayList != null) {
                if (E1 != null && E1.length > 0 && !v(qVar, E1, searchResults, arrayList)) {
                    qVar.j0(arrayList);
                    searchResults.ocrMatchedResults.add(qVar);
                }
            } else if (E1 != null && E1.length > 0) {
                v(qVar, E1, searchResults, arrayList);
            }
        }
        return searchResults;
    }

    public synchronized void A2(int i10) {
        if (i10 == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            writableDatabase.execSQL("DELETE FROM delete_table_new WHERE primary_id IN (SELECT primary_id FROM delete_table_new ORDER BY new_modification_date ASC LIMIT " + i10 + ")");
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void B0(String str) {
        SQLiteDatabase M1 = M1();
        M1.delete("search_history", "search_text = ?", new String[]{str});
        b.e(M1, new l("search_history", "search_text", str));
    }

    public synchronized ArrayList<String> B1() {
        return b.c(M1());
    }

    public synchronized void B2(String str, String str2, Set<Long> set) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor rawQuery = readableDatabase.rawQuery("SELECT " + str2 + " FROM " + str, null);
        int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow(str2);
        while (rawQuery.moveToNext()) {
            long j10 = rawQuery.getLong(columnIndexOrThrow);
            if (j10 != 0 && !set.contains(Long.valueOf(j10))) {
                if (TextUtils.equals(str, BoxFolder.TYPE)) {
                    Iterator<q> it2 = t1(new n6.c(j10, -1)).iterator();
                    while (it2.hasNext()) {
                        q next = it2.next();
                        next.M(0L);
                        V2(next);
                    }
                } else if (TextUtils.equals(str, "bucket")) {
                    Iterator<e> it3 = T0(new n6.a(j10, -1)).iterator();
                    while (it3.hasNext()) {
                        e next2 = it3.next();
                        next2.H(0L);
                        O2(next2);
                    }
                }
            }
        }
        rawQuery.close();
        readableDatabase.close();
    }

    public synchronized int C1(n6.a aVar) {
        int i10;
        StringBuilder s10 = s(aVar);
        Cursor rawQuery = M1().rawQuery("SELECT count(*) AS RECORD_COUNT FROM bucket" + ((Object) s10), null);
        if (rawQuery.moveToFirst()) {
            i10 = rawQuery.getInt(rawQuery.getColumnIndex("RECORD_COUNT"));
        } else {
            i10 = 0;
        }
        w(rawQuery);
        return i10;
    }

    public synchronized void C2(a aVar, ArrayList<p> arrayList) {
        x t12;
        p e10;
        bg.b bVar = new bg.b();
        Cursor cursor = null;
        try {
            t12 = LocalDatabase.I0().t1(aVar.f13251c, Long.valueOf(aVar.f13249a));
            Iterator<p> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                t12.f14016a.remove(Long.valueOf(it2.next().B()));
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
        if (t12.f14016a.size() == 0) {
            w(null);
            return;
        }
        e0.X(t12.f14016a, 1000);
        String format = String.format(Locale.US, "image_id IN (%s)", TextUtils.join(", ", t12.f14016a));
        cursor = M1().rawQuery("SELECT * FROM image_items WHERE " + format, null);
        if (cursor.moveToFirst()) {
            do {
                if (TextUtils.isEmpty(aVar.f13253e)) {
                    e10 = h6.a.d();
                } else {
                    e10 = h6.a.e(aVar.f13253e);
                }
                e10.f13935m = true;
                I0(e10, cursor);
                arrayList.add(e10);
            } while (cursor.moveToNext());
            cursor.close();
            w(cursor);
            bVar.a("Search in query time");
        }
        cursor.close();
        w(cursor);
        bVar.a("Search in query time");
    }

    public ArrayList<e> D1(long j10) {
        ArrayList<e> arrayList = new ArrayList<>();
        Stack stack = new Stack();
        Iterator<e> it2 = c2().T0(new n6.a(j10, 0)).iterator();
        while (it2.hasNext()) {
            stack.push(it2.next());
        }
        while (!stack.isEmpty()) {
            e eVar = (e) stack.pop();
            arrayList.add(eVar);
            Iterator<e> it3 = c2().T0(new n6.a(eVar.i(), 0)).iterator();
            while (it3.hasNext()) {
                stack.push(it3.next());
            }
        }
        return arrayList;
    }

    public synchronized long D2(String str, ContentValues contentValues, int i10) {
        return M1().insertWithOnConflict(str, null, contentValues, i10);
    }

    public synchronized void E2(q2 q2Var) {
        int i10;
        if (q2Var.e()) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        ContentValues contentValues = new ContentValues();
        if (q2Var instanceof e) {
            contentValues.put("is_locked", Integer.valueOf(i10));
            SQLiteDatabase M1 = M1();
            M1.update("bucket", contentValues, "bucket_id=" + q2Var.a(), null);
            ((e) q2Var).D(i10);
        } else if (q2Var instanceof q) {
            contentValues.put("is_locked", Integer.valueOf(i10));
            SQLiteDatabase M12 = M1();
            M12.update(BoxFolder.TYPE, contentValues, "folder_id=" + q2Var.a(), null);
            ((q) q2Var).b0(i10);
        }
    }

    public synchronized e F1(long j10) {
        e eVar = null;
        if (j10 <= 0) {
            return null;
        }
        Cursor rawQuery = M1().rawQuery("Select * from bucket WHERE bucket_id=" + j10, null);
        if (rawQuery.moveToNext()) {
            eVar = E1(rawQuery);
        }
        rawQuery.close();
        return eVar;
    }

    public synchronized void F2(long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("deleted", (Integer) 1);
        k(contentValues);
        SQLiteDatabase M1 = M1();
        M1.update("bucket", contentValues, "bucket_id = " + j10 + " AND deleted = 0 ", null);
    }

    public synchronized e G1(String str, long j10) {
        e eVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArr = {str.toUpperCase(Locale.ROOT)};
        Cursor rawQuery = M1().rawQuery("Select * from bucket WHERE UPPER(bucket_name)= ? AND parent_bucket_id = " + j10, strArr);
        if (rawQuery.moveToFirst()) {
            eVar = E1(rawQuery);
        }
        rawQuery.close();
        return eVar;
    }

    public synchronized void G2(long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("deleted", (Integer) 0);
        k(contentValues);
        SQLiteDatabase M1 = M1();
        M1.update("bucket", contentValues, "bucket_id = " + j10 + " AND deleted = 1 ", null);
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> H1(ArrayList<e> arrayList, String str) {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList2 = new ArrayList<>();
        String[] E1 = w4.E1(str);
        Iterator<e> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            e next = it2.next();
            if (E1 != null && E1.length > 0) {
                int length = E1.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (w4.s(next.n(), E1[i10])) {
                            arrayList2.add(next);
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public synchronized void H2() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("deleted", (Integer) 0);
        k(contentValues);
        M1().update("bucket", contentValues, null, null);
    }

    public synchronized int I1(Long l10) {
        int i10;
        SQLiteDatabase M1 = M1();
        Cursor rawQuery = M1.rawQuery("SELECT verson_count FROM bucket WHERE bucket_id=" + l10, null);
        if (rawQuery.moveToFirst()) {
            do {
                i10 = rawQuery.getInt(rawQuery.getColumnIndex("verson_count"));
            } while (rawQuery.moveToNext());
        } else {
            i10 = 0;
        }
        rawQuery.close();
        return i10;
    }

    public synchronized void I2(long j10) {
        g8.b(j10, true);
        ContentValues contentValues = new ContentValues();
        contentValues.put("deleted", (Integer) 0);
        k(contentValues);
        SQLiteDatabase M1 = M1();
        M1.update(BoxFolder.TYPE, contentValues, "folder_id = " + j10, null);
    }

    public synchronized int J1() {
        return L1("SELECT * FROM folder LIMIT 10 ");
    }

    public synchronized void J2() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("deleted", (Integer) 0);
        k(contentValues);
        M1().update(BoxFolder.TYPE, contentValues, null, null);
    }

    public synchronized ArrayList<String> K1(String str) {
        return b.d(M1(), str);
    }

    public synchronized void K2(long j10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_trashed", TelemetryEventStrings.Value.FALSE);
        contentValues.put("image_trashed_date", w4.T());
        k(contentValues);
        M1.update("image_items", contentValues, "image_id = " + j10, null);
        w4.j1("Restore Deleted Document");
    }

    public synchronized void L2() {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_trashed", TelemetryEventStrings.Value.FALSE);
        contentValues.put("image_trashed_date", w4.T());
        k(contentValues);
        M1.update("image_items", contentValues, "image_trashed= 'true'", null);
        w4.j1("Restore Deleted Document");
    }

    public synchronized SQLiteDatabase M1() {
        SQLiteDatabase sQLiteDatabase = this.f13243b;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            this.f13243b = getWritableDatabase();
        }
        return this.f13243b;
    }

    public synchronized void M2(e eVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_name", eVar.n());
        contentValues.put("verson_count", Integer.valueOf(eVar.p()));
        k(contentValues);
        M1.update("bucket", contentValues, "bucket_id=" + eVar.i(), null);
    }

    public synchronized int N1() {
        return L1("SELECT * FROM image_items WHERE image_favorite = 1  AND " + l2(false));
    }

    public synchronized void N2(ArrayList<e> arrayList) {
        SQLiteDatabase M1 = M1();
        M1.beginTransaction();
        SQLiteStatement compileStatement = M1.compileStatement("UPDATE bucket SET item_sequence=? WHERE bucket_id = ?");
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            compileStatement.bindLong(1, i10);
            compileStatement.bindLong(2, arrayList.get(i10).i());
            compileStatement.execute();
        }
        M1.setTransactionSuccessful();
        M1.endTransaction();
    }

    public synchronized p O1(long j10, boolean z10) {
        return P1(j10, z10, TrashQueryEnum.ONLY_NON_TRASHED);
    }

    public synchronized void O2(e eVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("parent_bucket_id", Long.valueOf(eVar.o()));
        k(contentValues);
        M1.update("bucket", contentValues, "bucket_id=" + eVar.i(), null);
    }

    public synchronized p P1(long j10, boolean z10, TrashQueryEnum trashQueryEnum) {
        p pVar;
        p d10;
        pVar = null;
        Cursor rawQuery = M1().rawQuery("SELECT * FROM image_items WHERE image_id = " + j10 + m2(trashQueryEnum), null);
        if (rawQuery.moveToFirst()) {
            do {
                if (z10) {
                    d10 = h6.a.e("HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                } else {
                    d10 = h6.a.d();
                }
                pVar = d10;
                I0(pVar, rawQuery);
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return pVar;
    }

    public synchronized void P2(Long l10, int i10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("folder_favorite", Integer.valueOf(i10));
        contentValues.put("folder_favorite_date", w4.T());
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + l10, null);
    }

    public synchronized p Q1(String str, long j10) {
        p pVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArr = {str.toUpperCase()};
        Cursor rawQuery = M1().rawQuery("SELECT * FROM image_items WHERE UPPER(image_name) = ? AND image_id != " + j10, strArr);
        if (rawQuery.moveToFirst()) {
            do {
                pVar = h6.a.d();
                I0(pVar, rawQuery);
            } while (rawQuery.moveToNext());
            rawQuery.close();
            return pVar;
        }
        rawQuery.close();
        return pVar;
    }

    public synchronized void Q2(Long l10, int i10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_favorite", Integer.valueOf(i10));
        contentValues.put("image_favorite_date", w4.T());
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + l10, null);
    }

    public synchronized void R0(long j10, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_sorting_mode", str);
        SQLiteDatabase M1 = M1();
        M1.update(BoxFolder.TYPE, contentValues, "folder_id = " + j10, null);
    }

    public ArrayList<q> R1(long j10) {
        ArrayList<q> arrayList = new ArrayList<>();
        Stack stack = new Stack();
        e eVar = new e();
        eVar.B(j10);
        stack.push(eVar);
        while (!stack.isEmpty()) {
            long i10 = ((e) stack.pop()).i();
            ArrayList<q> t12 = c2().t1(new n6.c(i10, 0).a(true));
            if (t12.size() > 0) {
                arrayList.addAll(t12);
            }
            Iterator<e> it2 = c2().T0(new n6.a(i10, 0)).iterator();
            while (it2.hasNext()) {
                stack.push(it2.next());
            }
        }
        return arrayList;
    }

    public synchronized void R2(long j10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_edit_time", w4.T());
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + j10, null);
    }

    public synchronized q S1(long j10) {
        q qVar = null;
        if (j10 <= 0) {
            return null;
        }
        Cursor rawQuery = M1().rawQuery("SELECT * FROM folder WHERE folder_id=" + j10, null);
        if (rawQuery.moveToFirst()) {
            do {
                qVar = h6.a.f();
                G0(qVar, rawQuery);
            } while (rawQuery.moveToNext());
            rawQuery.close();
            return qVar;
        }
        rawQuery.close();
        return qVar;
    }

    public synchronized void S2(long j10) {
        if (j10 <= 0) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_cloud_sync", (Integer) (-1));
            SQLiteDatabase M1 = M1();
            M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + j10, null);
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
        }
    }

    public String T() {
        return "CREATE TABLE IF NOT EXISTS passport_photo_unit(unit_id INTEGER PRIMARY KEY,unit_name TEXT)";
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        if (r2 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.cv.lufick.common.model.e> T0(n6.a r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L68
            r0.<init>()     // Catch: java.lang.Throwable -> L68
            android.database.sqlite.SQLiteDatabase r1 = r6.M1()     // Catch: java.lang.Throwable -> L68
            r2 = 0
            java.lang.StringBuilder r3 = r6.s(r7)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r4.<init>()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r5 = "Select * from bucket"
            r4.append(r5)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r4.append(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = " "
            r4.append(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = com.cv.lufick.common.helper.s4.a()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r4.append(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = ", "
            r4.append(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = "create_date"
            r4.append(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = " DESC"
            r4.append(r3)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            android.database.Cursor r2 = r1.rawQuery(r3, r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
        L3f:
            boolean r1 = r2.moveToNext()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            if (r1 == 0) goto L53
            com.cv.lufick.common.model.e r1 = r6.E1(r2)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            com.cv.lufick.common.ViewTypeModels.ViewLayout r3 = r7.f49104c     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            if (r3 == 0) goto L4f
            r1.f13823a = r3     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
        L4f:
            r0.add(r1)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            goto L3f
        L53:
            r2.close()     // Catch: java.lang.Throwable -> L68
            goto L60
        L57:
            r7 = move-exception
            goto L62
        L59:
            r7 = move-exception
            o6.a.h(r7)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L60
            goto L53
        L60:
            monitor-exit(r6)
            return r0
        L62:
            if (r2 == 0) goto L67
            r2.close()     // Catch: java.lang.Throwable -> L68
        L67:
            throw r7     // Catch: java.lang.Throwable -> L68
        L68:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.db.CVDatabaseHandler.T0(n6.a):java.util.ArrayList");
    }

    public synchronized q T1(String str, long j10) {
        q qVar;
        String[] strArr = {str.toUpperCase(Locale.ROOT)};
        Cursor rawQuery = M1().rawQuery(" SELECT * from folder WHERE UPPER(folder_name ) = ? AND bucket_id = " + j10, strArr);
        if (rawQuery.moveToFirst()) {
            do {
                qVar = h6.a.f();
                G0(qVar, rawQuery);
            } while (rawQuery.moveToNext());
        } else {
            qVar = null;
        }
        rawQuery.close();
        return qVar;
    }

    public synchronized void T2(long j10) {
        if (j10 <= 0) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_cloud_sync", (Integer) 1);
            contentValues.put("cloud_sync_date", Long.valueOf(System.currentTimeMillis()));
            SQLiteDatabase M1 = M1();
            M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + j10, null);
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
        }
    }

    public synchronized int U1(n6.c cVar) {
        int i10;
        StringBuilder t10 = t(cVar);
        Cursor rawQuery = M1().rawQuery("SELECT count(*) AS RECORD_COUNT FROM folder" + ((Object) t10), null);
        if (rawQuery.moveToFirst()) {
            i10 = rawQuery.getInt(rawQuery.getColumnIndex("RECORD_COUNT"));
        } else {
            i10 = 0;
        }
        w(rawQuery);
        return i10;
    }

    public synchronized void U2(int i10) {
        String str;
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_cloud_sync", Integer.valueOf(i10));
        contentValues.put("cloud_sync_date", Long.valueOf(System.currentTimeMillis()));
        SQLiteDatabase M1 = M1();
        String[] strArr = new String[1];
        if (i10 == 0) {
            str = "1";
        } else {
            str = "0";
        }
        strArr[0] = str;
        M1.update(BoxFolder.TYPE, contentValues, "is_cloud_sync = ?", strArr);
    }

    public String V() {
        return "CREATE TABLE IF NOT EXISTS search_history(search_text TEXT PRIMARY KEY,search_date DATETIME ,new_modification_date TEXT )";
    }

    public synchronized void V1(a aVar, h6.e eVar) {
        Cursor cursor = null;
        try {
            String str = "SELECT  (count(*) || '__' || sum(new_entry_flag) || '__' || sum(cloud_sync)) AS RECORD_COUNT FROM image_items WHERE folder_id=" + aVar.f13249a;
            if (aVar.f13250b != a.f13248h) {
                str = str + " AND " + l2(aVar.f13250b.booleanValue());
            }
            cursor = M1().rawQuery(str, null);
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(cursor.getColumnIndex("RECORD_COUNT"));
                    if (!TextUtils.isEmpty(string)) {
                        String[] split = string.split("__");
                        eVar.f44230b += Integer.parseInt(split[0]);
                        eVar.f44232d += Integer.parseInt(split[1]);
                        eVar.f44233e += Integer.parseInt(split[2]);
                    }
                } while (cursor.moveToNext());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        w(cursor);
    }

    public synchronized void V2(q qVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_id", Long.valueOf(qVar.g()));
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + qVar.A(), null);
    }

    public synchronized long W1(long j10) {
        long j11 = 0;
        if (j10 <= 0) {
            return 0L;
        }
        SQLiteDatabase M1 = M1();
        Cursor rawQuery = M1.rawQuery(" SELECT folder_id FROM image_items WHERE image_id = " + j10 + " AND " + l2(false), null);
        if (rawQuery.moveToFirst()) {
            do {
                j11 = rawQuery.getLong(rawQuery.getColumnIndex("folder_id"));
            } while (rawQuery.moveToNext());
            rawQuery.close();
            return j11;
        }
        rawQuery.close();
        return j11;
    }

    public synchronized void W2(p pVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("cloud_sync", Integer.valueOf(pVar.g()));
        contentValues.put("image_name", pVar.K());
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + pVar.B(), null);
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> X0(String str, long j10) {
        if (j10 == 0) {
            return H1(c2().T0(new n6.a(-1L, 0)), str);
        }
        return H1(D1(j10), str);
    }

    public synchronized String X1(long j10) {
        String str;
        str = null;
        Cursor rawQuery = M1().rawQuery("SELECT image_sorting_mode FROM folder WHERE folder_id = " + j10, null);
        while (rawQuery.moveToNext()) {
            try {
                str = rawQuery.getString(rawQuery.getColumnIndex("image_sorting_mode"));
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        rawQuery.close();
        return str;
    }

    public synchronized void X2(List<com.cv.lufick.common.model.e0> list) {
        SQLiteDatabase M1 = M1();
        M1.beginTransaction();
        SQLiteStatement compileStatement = M1.compileStatement("UPDATE image_items SET item_sequence=? WHERE image_id = ?");
        for (int i10 = 0; i10 < list.size(); i10++) {
            p pVar = list.get(i10).f13845a;
            if (pVar != null) {
                compileStatement.bindLong(1, i10);
                compileStatement.bindLong(2, pVar.B());
                compileStatement.execute();
            }
        }
        M1.setTransactionSuccessful();
        M1.endTransaction();
    }

    public synchronized ArrayList<q> Y1(String str) {
        ArrayList<q> arrayList;
        arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = M1().rawQuery("SELECT * FROM folder WHERE folder_name = ?", new String[]{str});
            while (rawQuery.moveToNext()) {
                q qVar = new q();
                G0(qVar, rawQuery);
                arrayList.add(qVar);
            }
            rawQuery.close();
        } catch (Exception e10) {
            o6.a.h(e10);
            return arrayList;
        }
        return arrayList;
    }

    public synchronized void Y2(List<q> list) {
        SQLiteDatabase M1 = M1();
        M1.beginTransaction();
        try {
            SQLiteStatement compileStatement = M1.compileStatement("UPDATE folder SET item_sequence=? WHERE folder_id = ?");
            for (int i10 = 0; i10 < list.size(); i10++) {
                compileStatement.bindLong(1, i10);
                compileStatement.bindLong(2, list.get(i10).A());
                compileStatement.execute();
            }
            M1.setTransactionSuccessful();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        M1.endTransaction();
    }

    public synchronized k Z0(n6.c cVar) {
        k kVar;
        kVar = new k();
        Cursor cursor = null;
        try {
            cursor = M1().rawQuery("select (select (count(*) || '__' || sum(new_entry_flag)) from image_items where folder_id=folder.folder_id and " + l2(false) + ") AS RECORD_COUNT,document_category, new_entry_flag  from " + BoxFolder.TYPE + ((Object) t(cVar)), null);
            if (cursor.moveToFirst()) {
                do {
                    String string = cursor.getString(cursor.getColumnIndex("RECORD_COUNT"));
                    String string2 = cursor.getString(cursor.getColumnIndex("document_category"));
                    int i10 = cursor.getInt(cursor.getColumnIndex("new_entry_flag"));
                    if (!TextUtils.isEmpty(string)) {
                        String[] split = string.split("__");
                        int parseInt = Integer.parseInt(split[0]);
                        kVar.f13896b += Integer.parseInt(split[1]);
                        if (parseInt > 0) {
                            kVar.f13895a++;
                        }
                    }
                    if (TextUtils.equals(string2, DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY.name())) {
                        kVar.f13895a++;
                        kVar.f13896b += i10;
                    }
                } while (cursor.moveToNext());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        w(cursor);
        return kVar;
    }

    public synchronized int Z1(Long l10) {
        int i10;
        SQLiteDatabase M1 = M1();
        Cursor rawQuery = M1.rawQuery("SELECT verson_count FROM folder WHERE folder_id=" + l10, null);
        if (rawQuery.moveToFirst()) {
            do {
                i10 = rawQuery.getInt(rawQuery.getColumnIndex("verson_count"));
            } while (rawQuery.moveToNext());
        } else {
            i10 = 0;
        }
        rawQuery.close();
        return i10;
    }

    public synchronized void Z2(q qVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("folder_name", qVar.D());
        contentValues.put("verson_count", Integer.valueOf(qVar.I()));
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + qVar.A(), null);
    }

    public synchronized int a0(i iVar) {
        return M1().delete("cloud_connections", "conn_type=? AND unique_id =?", new String[]{iVar.j().name(), iVar.l()});
    }

    public synchronized List<i> a1() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor rawQuery = M1().rawQuery("Select * FROM cloud_connections", null);
        if (rawQuery.moveToFirst()) {
            do {
                String string = rawQuery.getString(rawQuery.getColumnIndex("conn_type"));
                String string2 = rawQuery.getString(rawQuery.getColumnIndex("account_name"));
                String string3 = rawQuery.getString(rawQuery.getColumnIndex("unique_id"));
                String string4 = rawQuery.getString(rawQuery.getColumnIndex("path"));
                String string5 = rawQuery.getString(rawQuery.getColumnIndex("name"));
                String string6 = rawQuery.getString(rawQuery.getColumnIndex("nick_name"));
                String string7 = rawQuery.getString(rawQuery.getColumnIndex("username"));
                String string8 = rawQuery.getString(rawQuery.getColumnIndex("image_path"));
                i iVar = new i(SType.valueOf(string), string4, string3);
                iVar.n(string2);
                iVar.p(string5);
                iVar.z(string6);
                iVar.B(string7);
                iVar.o(string8);
                arrayList.add(iVar);
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public synchronized HashSet<Long> a2() {
        HashSet<Long> hashSet;
        hashSet = new HashSet<>();
        Cursor rawQuery = M1().rawQuery("SELECT folder_id FROM image_items WHERE " + l2(false), null);
        if (rawQuery.moveToFirst()) {
            do {
                hashSet.add(Long.valueOf(rawQuery.getLong(rawQuery.getColumnIndex("folder_id"))));
            } while (rawQuery.moveToNext());
            w(rawQuery);
        } else {
            w(rawQuery);
        }
        return hashSet;
    }

    public synchronized void a3(int i10, long j10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("new_entry_flag", Integer.valueOf(i10));
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + j10, null);
    }

    public synchronized void b(e eVar) {
        if (eVar.i() != 0) {
            SQLiteDatabase M1 = M1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("bucket_id", Long.valueOf(eVar.i()));
            contentValues.put("bucket_name", eVar.n());
            contentValues.put("create_date", eVar.j());
            contentValues.put("parent_bucket_id", Long.valueOf(eVar.o()));
            contentValues.put("bucket_color", eVar.h());
            k(contentValues);
            M1.insertWithOnConflict("bucket", null, contentValues, 4);
        } else {
            throw new RuntimeException("Error while adding folder. Folder id is zero.");
        }
    }

    public synchronized ArrayList<q> b1(String str) {
        ArrayList<q> arrayList;
        arrayList = new ArrayList<>();
        HashSet<Long> a22 = a2();
        Cursor rawQuery = M1().rawQuery(str, null);
        if (rawQuery.moveToFirst()) {
            do {
                q f10 = h6.a.f();
                G0(f10, rawQuery);
                if (y0.f(f10)) {
                    arrayList.add(f10);
                } else if (a22 != null && a22.contains(Long.valueOf(f10.A()))) {
                    arrayList.add(f10);
                }
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> b2(String str) {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        Cursor rawQuery = M1().rawQuery("SELECT * FROM image_items WHERE 1=1  AND " + l2(false) + s4.c(this.f13242a, 0L), null);
        String[] E1 = w4.E1(str);
        if (rawQuery.moveToFirst()) {
            do {
                String string = rawQuery.getString(rawQuery.getColumnIndex("image_name"));
                String string2 = rawQuery.getString(rawQuery.getColumnIndex("notes_on_image"));
                if (E1 != null && E1.length > 0) {
                    String str2 = string + string2;
                    int length = E1.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        } else if (w4.s(str2, E1[i10])) {
                            p e10 = h6.a.e("HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
                            I0(e10, rawQuery);
                            e10.f13935m = true;
                            e10.withSelectable(false);
                            arrayList.add(e10);
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            } while (rawQuery.moveToNext());
            rawQuery.close();
            return arrayList;
        }
        rawQuery.close();
        return arrayList;
    }

    public synchronized void b3(long j10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("last_used", w4.T());
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + j10, null);
    }

    public synchronized void c(e eVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_color", eVar.h());
        k(contentValues);
        M1.update("bucket", contentValues, "bucket_id=" + eVar.i(), null);
    }

    public synchronized void c0(p pVar) {
        M1().delete("image_items", "image_id = ?", new String[]{String.valueOf(pVar.B())});
        b.f(M1(), pVar);
        LocalDatabase.I0().w(pVar);
        LocalDatabase.I0().m1("image_items", String.valueOf(pVar.B()));
    }

    public synchronized long c3(q qVar, boolean z10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("folder_name", qVar.D());
        if (z10) {
            contentValues.put("create_date", qVar.j());
        }
        if (y0.f(qVar)) {
            contentValues.put("document_page_count", Integer.valueOf(qVar.l()));
        }
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + qVar.A(), null);
        return qVar.A();
    }

    public synchronized long d(p pVar, int i10) {
        if (pVar.B() > 0) {
            if (pVar.z() > 0) {
                SQLiteDatabase M1 = M1();
                ContentValues contentValues = new ContentValues();
                contentValues.put("image_id", Long.valueOf(pVar.B()));
                contentValues.put("image_name", pVar.K());
                contentValues.put("deleted", Integer.valueOf(pVar.F()));
                contentValues.put("create_date", pVar.j());
                contentValues.put("folder_id", Long.valueOf(pVar.z()));
                contentValues.put("item_sequence", (Integer) Integer.MAX_VALUE);
                contentValues.put("cloud_sync", Integer.valueOf(pVar.g()));
                contentValues.put("image_cloud_sync_date", Long.valueOf(pVar.h()));
                contentValues.put("new_entry_flag", Integer.valueOf(i10));
                contentValues.put("image_trashed", e0.d(pVar.G()));
                contentValues.put("image_trashed_date", pVar.W());
                contentValues.put("notes_on_image", pVar.J());
                contentValues.put("image_type", pVar.E());
                k(contentValues);
                M1.insertWithOnConflict("image_items", null, contentValues, 4);
            } else {
                throw new RuntimeException("Error while adding folder. Folder id is invalid.");
            }
        } else {
            throw new RuntimeException("Error while adding folder. Image id is invalid.");
        }
        return pVar.B();
    }

    public synchronized void d3(int i10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("cloud_sync", Integer.valueOf(i10));
        contentValues.put("image_cloud_sync_date", Long.valueOf(System.currentTimeMillis()));
        M1().update("image_items", contentValues, null, null);
    }

    public synchronized ArrayList<l> e1(HashSet<String> hashSet) {
        return b.b(M1(), hashSet);
    }

    public synchronized ContentValues e2(String str, String str2, String str3) {
        ContentValues contentValues;
        contentValues = new ContentValues();
        SQLiteDatabase M1 = M1();
        Cursor query = M1.query(str, null, str2 + "=?", new String[]{str3}, null, null, null);
        if (query.moveToNext()) {
            DatabaseUtils.cursorRowToContentValues(query, contentValues);
        }
        w(query);
        return contentValues;
    }

    public synchronized void e3(long j10) {
        if (j10 <= 0) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("cloud_sync", (Integer) 1);
            contentValues.put("image_cloud_sync_date", Long.valueOf(System.currentTimeMillis()));
            SQLiteDatabase M1 = M1();
            M1.update("image_items", contentValues, "image_id=" + j10, null);
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
        }
    }

    public synchronized long f(q qVar) {
        if (qVar.A() > 0) {
            SQLiteDatabase M1 = M1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("folder_id", Long.valueOf(qVar.A()));
            contentValues.put("bucket_id", Long.valueOf(qVar.g()));
            contentValues.put("folder_name", qVar.D());
            contentValues.put("create_date", qVar.j());
            contentValues.put("deleted", Integer.valueOf(qVar.B()));
            contentValues.put("verson_count", Integer.valueOf(qVar.I()));
            contentValues.put("last_used", qVar.C());
            contentValues.put("document_category", qVar.m().name());
            if (y0.f(qVar)) {
                if (qVar.n() != null) {
                    contentValues.put("document_subtype", qVar.n().name());
                    contentValues.put("new_entry_flag", Integer.valueOf(qVar.E()));
                    contentValues.put("document_page_count", Integer.valueOf(qVar.l()));
                } else {
                    throw new RuntimeException("Unable to add file type document with empty file type");
                }
            }
            if (qVar.L()) {
                contentValues.put("is_cloud_sync", (Integer) (-1));
            }
            k(contentValues);
            M1.insertWithOnConflict(BoxFolder.TYPE, null, contentValues, 4);
            g8.d();
        } else {
            throw new RuntimeException("Error while adding folder. Folder id is invalid.");
        }
        return qVar.A();
    }

    public synchronized ArrayList<q> f1(long j10) {
        ArrayList<q> arrayList;
        String str;
        arrayList = new ArrayList<>();
        if (j10 == 0) {
            str = "";
        } else {
            str = " AND new_modification_date >= " + j10 + "  ";
        }
        Cursor rawQuery = M1().rawQuery("SELECT * FROM  folder WHERE document_category == '" + DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY.name() + "'" + str + " ORDER BY new_modification_date DESC", null);
        try {
            if (rawQuery.moveToFirst()) {
                do {
                    q f10 = h6.a.f();
                    G0(f10, rawQuery);
                    if (y0.f(f10)) {
                        arrayList.add(f10);
                    }
                } while (rawQuery.moveToNext());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        w(rawQuery);
        return arrayList;
    }

    public synchronized ArrayList<a0> f2() {
        ArrayList<a0> arrayList;
        arrayList = new ArrayList<>();
        SQLiteDatabase M1 = M1();
        Cursor rawQuery = M1.rawQuery("Select * from passport_photo_dimension   ORDER BY item_sequence DESC", null);
        while (rawQuery.moveToNext()) {
            try {
                a0 a0Var = new a0();
                a0Var.n(rawQuery.getInt(rawQuery.getColumnIndex("photo_id")));
                a0Var.p(rawQuery.getString(rawQuery.getColumnIndex("photo_width")));
                a0Var.m(rawQuery.getString(rawQuery.getColumnIndex("photo_height")));
                a0Var.o(rawQuery.getString(rawQuery.getColumnIndex("photo_unit")));
                a0Var.l(rawQuery.getInt(rawQuery.getColumnIndex("photo_dpi")));
                arrayList.add(a0Var);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        rawQuery.close();
        M1.close();
        return arrayList;
    }

    public synchronized void f3(p pVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("folder_id", Long.valueOf(pVar.z()));
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + pVar.B(), null);
    }

    @Keep
    public synchronized void flushChanges() {
        SQLiteDatabase M1 = M1();
        if (M1 != null) {
            M1.close();
        }
        getWritableDatabase();
    }

    public synchronized ArrayList<z> g2() {
        ArrayList<z> arrayList;
        arrayList = new ArrayList<>();
        SQLiteDatabase M1 = M1();
        Cursor rawQuery = M1.rawQuery("Select * from passport_photo_unit", null);
        while (rawQuery.moveToNext()) {
            z zVar = new z();
            zVar.b(rawQuery.getInt(rawQuery.getColumnIndex("unit_id")));
            zVar.c(rawQuery.getString(rawQuery.getColumnIndex("unit_name")));
            arrayList.add(zVar);
        }
        rawQuery.close();
        M1.close();
        return arrayList;
    }

    public synchronized void g3(int i10, long j10) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("new_entry_flag", Integer.valueOf(i10));
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + j10, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (r0 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r0 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int h2(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            r0 = 0
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r5.getReadableDatabase()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r3.<init>()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            java.lang.String r4 = "SELECT COUNT(*) FROM "
            r3.append(r4)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r3.append(r6)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            android.database.Cursor r0 = r2.rawQuery(r6, r0)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            if (r0 == 0) goto L29
            boolean r6 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            if (r6 == 0) goto L29
            int r6 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31
            r1 = r6
        L29:
            if (r0 == 0) goto L38
        L2b:
            r0.close()     // Catch: java.lang.Throwable -> L40
            goto L38
        L2f:
            r6 = move-exception
            goto L3a
        L31:
            r6 = move-exception
            o6.a.h(r6)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L38
            goto L2b
        L38:
            monitor-exit(r5)
            return r1
        L3a:
            if (r0 == 0) goto L3f
            r0.close()     // Catch: java.lang.Throwable -> L40
        L3f:
            throw r6     // Catch: java.lang.Throwable -> L40
        L40:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.db.CVDatabaseHandler.h2(java.lang.String):int");
    }

    public synchronized void h3(p pVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_name", pVar.U());
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + pVar.B(), null);
    }

    public void i0(a0 a0Var) {
        M1().delete("passport_photo_dimension", "photo_id = ?", new String[]{String.valueOf(a0Var.h())});
    }

    public synchronized ArrayList<h6.l> i2() {
        ArrayList<h6.l> arrayList;
        arrayList = new ArrayList<>();
        Cursor rawQuery = M1().rawQuery(" SELECT * FROM search_history ORDER BY search_date DESC LIMIT 50", null);
        if (rawQuery.moveToFirst()) {
            do {
                arrayList.add(new h6.l(rawQuery.getString(rawQuery.getColumnIndex("search_text"))));
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public synchronized void i3(long j10, int i10) {
        try {
            SQLiteDatabase M1 = M1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("cloud_sync", Integer.valueOf(i10));
            M1.update("image_items", contentValues, "image_id=" + j10, null);
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error:", e10);
        }
    }

    public synchronized v j2(String str) {
        v vVar;
        vVar = null;
        Cursor rawQuery = M1().rawQuery("SELECT * FROM ocr_items WHERE ocr_id = '" + str + "'", null);
        if (rawQuery.moveToFirst()) {
            do {
                vVar = new v();
                vVar.f13996a = rawQuery.getString(rawQuery.getColumnIndex("ocr_id"));
                vVar.f13997b = rawQuery.getString(rawQuery.getColumnIndex("ocr_name"));
                vVar.f13998c = rawQuery.getString(rawQuery.getColumnIndex("ocr_path"));
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return vVar;
    }

    public synchronized void j3(List<p> list) {
        SQLiteDatabase M1 = M1();
        M1.beginTransaction();
        SQLiteStatement compileStatement = M1.compileStatement("UPDATE image_items SET item_sequence=? WHERE image_id = ?");
        for (int i10 = 0; i10 < list.size(); i10++) {
            p pVar = list.get(i10);
            compileStatement.bindLong(1, i10);
            compileStatement.bindLong(2, pVar.B());
            compileStatement.execute();
            pVar.f13943u = i10;
        }
        M1.setTransactionSuccessful();
        M1.endTransaction();
    }

    public void k(ContentValues contentValues) {
        contentValues.put("new_modification_date", Long.valueOf(System.currentTimeMillis()));
    }

    public synchronized List<q> k1() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor rawQuery = M1().rawQuery("SELECT * FROM folder WHERE document_category = ?", new String[]{DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY.name()});
        if (rawQuery.moveToFirst()) {
            do {
                q f10 = h6.a.f();
                G0(f10, rawQuery);
                arrayList.add(f10);
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public synchronized int k2(String str) {
        return L1("SELECT * FROM " + str);
    }

    public synchronized void k3(ArrayList<a0> arrayList) {
        SQLiteDatabase M1 = M1();
        M1.beginTransaction();
        SQLiteStatement compileStatement = M1.compileStatement("UPDATE passport_photo_dimension SET item_sequence=? WHERE photo_id = ?");
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            compileStatement.bindLong(1, i10);
            compileStatement.bindLong(2, arrayList.get(i10).h());
            compileStatement.execute();
        }
        M1.setTransactionSuccessful();
        M1.endTransaction();
    }

    public synchronized void l3(p pVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_edit_rotation", Float.valueOf(pVar.f13946x));
        if (!TextUtils.isEmpty(pVar.f13944v)) {
            contentValues.put("image_edge_detectes_points", pVar.f13944v);
        }
        if (!TextUtils.isEmpty(pVar.f13945w)) {
            contentValues.put("image_filter_applied", pVar.f13945w);
        }
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + pVar.B(), null);
    }

    public synchronized ArrayList<q> m1() {
        return b1("SELECT * FROM folder WHERE folder_favorite = 1  ORDER BY folder_favorite_date DESC");
    }

    public synchronized void m3(String str, String str2) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_path", str);
        M1.update("cloud_connections", contentValues, "unique_id = '" + str2 + "'", null);
    }

    public synchronized void n(p pVar, String str) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("notes_on_image", str);
        M1.update("image_items", contentValues, "image_id=" + pVar.B(), null);
    }

    public synchronized ArrayList<p> n2(long j10) {
        ArrayList<p> arrayList = new ArrayList<>();
        if (j10 <= 0) {
            return arrayList;
        }
        SQLiteDatabase M1 = M1();
        Cursor rawQuery = M1.rawQuery("SELECT * FROM image_items WHERE image_id = " + j10, null);
        if (rawQuery.moveToFirst()) {
            do {
                p d10 = h6.a.d();
                I0(d10, rawQuery);
                arrayList.add(d10);
            } while (rawQuery.moveToNext());
            rawQuery.close();
            return arrayList;
        }
        rawQuery.close();
        return arrayList;
    }

    public synchronized void o0(v vVar) {
        try {
            M1().delete("ocr_items", "ocr_id = ?", new String[]{String.valueOf(vVar.f13996a)});
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void o2(ArrayList<a0> arrayList) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            contentValues.put("photo_width", arrayList.get(i10).j());
            contentValues.put("photo_height", arrayList.get(i10).g());
            contentValues.put("photo_unit", arrayList.get(i10).i());
            contentValues.put("photo_dpi", Integer.valueOf(arrayList.get(i10).f()));
            contentValues.put("created_date", w4.T());
            k(contentValues);
            M1.insertWithOnConflict("passport_photo_dimension", null, contentValues, 5);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f13243b = sQLiteDatabase;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS folder(folder_id INTEGER PRIMARY KEY,bucket_id INTEGER DEFAULT 0,folder_name TEXT ,deleted INTEGER DEFAULT 0,create_date DATETIME DEFAULT CURRENT_TIMESTAMP ,folder_trashed_date DATETIME  ,verson_count INTEGER DEFAULT 0  ,folder_trashed TEXT ,last_used DATETIME ,folder_favorite_date DATETIME ,folder_favorite INTEGER DEFAULT 0 ,item_sequence INTEGER DEFAULT 0 ,new_modification_date TEXT ,is_locked INTEGER DEFAULT 0 ,image_sorting_mode TEXT ,document_category TEXT ,document_subtype TEXT ,document_page_count INTEGER DEFAULT 0 ,new_entry_flag INTEGER DEFAULT 0 ,is_cloud_sync INTEGER DEFAULT 0 ,cloud_sync_date TEXT )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS bucket(bucket_id INTEGER PRIMARY KEY,parent_bucket_id INTEGER DEFAULT 0,bucket_name TEXT,deleted INTEGER DEFAULT 0,update_date  TEXT,verson_count INTEGER DEFAULT 0  ,create_date DATETIME DEFAULT CURRENT_TIMESTAMP ,item_sequence INTEGER DEFAULT 0 ,new_modification_date TEXT ,is_locked INTEGER DEFAULT 0 ,bucket_color TEXT  )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS image_items(image_id INTEGER PRIMARY KEY,folder_id INTEGER,image_name TEXT,image_path TEXT,original_image_path TEXT,create_date string,item_sequence INTEGER DEFAULT 99999,cloud_sync INTEGER DEFAULT 0,image_cloud_sync_date INTEGER DEFAULT 0,deleted DATETIME DEFAULT CURRENT_TIMESTAMP ,image_trashed_date DATETIME  ,image_favorite INTEGER DEFAULT 0 ,image_favorite_date DATETIME ,image_trashed TEXT ,new_entry_flag INTEGER DEFAULT 0 ,image_ocr_json_text TEXT ,image_ocr_text TEXT ,new_modification_date TEXT ,image_edit_time TEXT ,notes_on_image TEXT ,image_edge_detectes_points TEXT ,image_filter_applied TEXT ,image_edit_rotation TEXT ,image_type TEXT ,image_edit_data TEXT  )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_connections(conn_type TEXT,account_name TEXT,unique_id TEXT,path TEXT,name TEXT,nick_name TEXT, username TEXT, image_path TEXT, PRIMARY KEY (conn_type,account_name,unique_id))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ocr_items(ocr_id TEXT PRIMARY KEY,ocr_name TEXT,ocr_path TEXT  )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS delete_table_new(primary_id INTEGER PRIMARY KEY,table_name TEXT ,table_id_column_name TEXT ,table_id_column_value TEXT ,table_e_id TEXT ,new_modification_date TEXT )");
        sQLiteDatabase.execSQL(V());
        sQLiteDatabase.execSQL(y());
        sQLiteDatabase.execSQL(T());
        sQLiteDatabase.execSQL(g.g());
        sQLiteDatabase.execSQL(g.f());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_connections(conn_type TEXT,account_name TEXT,unique_id TEXT,path TEXT,name TEXT,nick_name TEXT, username TEXT, image_path TEXT, PRIMARY KEY (conn_type,account_name,unique_id))");
        if (i10 < 3) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN item_sequence INTEGER DEFAULT 99999;");
        }
        if (i10 < 4) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN cloud_sync INTEGER DEFAULT 0;");
        }
        if (i10 < 7) {
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN folder_trashed TEXT ");
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN folder_trashed_date DATETIME  ");
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN bucket_id INTEGER");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS bucket(bucket_id INTEGER PRIMARY KEY,parent_bucket_id INTEGER DEFAULT 0,bucket_name TEXT,deleted INTEGER DEFAULT 0,update_date  TEXT,verson_count INTEGER DEFAULT 0  ,create_date DATETIME DEFAULT CURRENT_TIMESTAMP ,item_sequence INTEGER DEFAULT 0 ,new_modification_date TEXT ,is_locked INTEGER DEFAULT 0 ,bucket_color TEXT  )");
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN verson_count INTEGER DEFAULT 0 ");
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_cloud_sync_date DATETIME ");
        }
        if (!C0(sQLiteDatabase, "image_items", "image_trashed_date")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_trashed_date DATETIME  ");
        }
        if (!C0(sQLiteDatabase, "image_items", "image_trashed")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_trashed TEXT ");
        }
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS delete_table_new(primary_id INTEGER PRIMARY KEY,table_name TEXT ,table_id_column_name TEXT ,table_id_column_value TEXT ,table_e_id TEXT ,new_modification_date TEXT )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ocr_items(ocr_id TEXT PRIMARY KEY,ocr_name TEXT,ocr_path TEXT  )");
        if (!C0(sQLiteDatabase, "image_items", "image_favorite")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_favorite INTEGER ");
        }
        if (!C0(sQLiteDatabase, "image_items", "image_favorite_date")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_favorite_date DATETIME ");
        }
        if (!C0(sQLiteDatabase, BoxFolder.TYPE, "folder_favorite")) {
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN folder_favorite INTEGER ");
        }
        if (!C0(sQLiteDatabase, BoxFolder.TYPE, "folder_favorite_date")) {
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN folder_favorite_date DATETIME ");
        }
        if (!C0(sQLiteDatabase, BoxFolder.TYPE, "last_used")) {
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN last_used DATETIME ");
        }
        if (!C0(sQLiteDatabase, "image_items", "image_ocr_text")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_ocr_text TEXT ");
        }
        if (!C0(sQLiteDatabase, BoxFolder.TYPE, "item_sequence")) {
            sQLiteDatabase.execSQL("ALTER TABLE folder ADD COLUMN item_sequence INTEGER DEFAULT 0 ");
        }
        if (!C0(sQLiteDatabase, "bucket", "item_sequence")) {
            sQLiteDatabase.execSQL("ALTER TABLE bucket ADD COLUMN item_sequence INTEGER DEFAULT 0 ");
        }
        if (!C0(sQLiteDatabase, "image_items", "image_ocr_json_text")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN image_ocr_json_text TEXT ");
        }
        if (!C0(sQLiteDatabase, "image_items", "new_entry_flag")) {
            sQLiteDatabase.execSQL("ALTER TABLE image_items ADD COLUMN new_entry_flag INTEGER DEFAULT 0 ");
        }
        sQLiteDatabase.execSQL(V());
        sQLiteDatabase.execSQL(y());
        sQLiteDatabase.execSQL(T());
        sQLiteDatabase.execSQL(g.g());
        sQLiteDatabase.execSQL(g.f());
        x(sQLiteDatabase, "bucket", "new_modification_date", "TEXT");
        x(sQLiteDatabase, BoxFolder.TYPE, "new_modification_date", "TEXT");
        x(sQLiteDatabase, "image_items", "new_modification_date", "TEXT");
        x(sQLiteDatabase, "search_history", "new_modification_date", "TEXT");
        x(sQLiteDatabase, "passport_photo_dimension", "new_modification_date", "TEXT");
        x(sQLiteDatabase, "image_items", "image_edit_time", "TEXT");
        x(sQLiteDatabase, "bucket", "parent_bucket_id", "INTEGER DEFAULT 0 ");
        x(sQLiteDatabase, "bucket", "is_locked", "INTEGER DEFAULT 0 ");
        x(sQLiteDatabase, BoxFolder.TYPE, "is_locked", "INTEGER DEFAULT 0 ");
        x(sQLiteDatabase, "bucket", "bucket_color", "TEXT");
        x(sQLiteDatabase, "image_items", "notes_on_image", "TEXT");
        x(sQLiteDatabase, "cloud_connections", "username", "TEXT");
        x(sQLiteDatabase, "cloud_connections", "image_path", "TEXT");
        x(sQLiteDatabase, "passport_photo_dimension", "item_sequence", "INTEGER DEFAULT 0");
        x(sQLiteDatabase, BoxFolder.TYPE, "image_sorting_mode", "TEXT");
        x(sQLiteDatabase, "image_items", "image_edge_detectes_points", "TEXT");
        x(sQLiteDatabase, "image_items", "image_filter_applied", "TEXT");
        x(sQLiteDatabase, "image_items", "image_edit_rotation", "TEXT");
        x(sQLiteDatabase, "image_items", "image_type", "TEXT");
        x(sQLiteDatabase, BoxFolder.TYPE, "document_category", "TEXT");
        x(sQLiteDatabase, BoxFolder.TYPE, "document_subtype", "TEXT");
        x(sQLiteDatabase, BoxFolder.TYPE, "document_page_count", " INTEGER DEFAULT 0");
        x(sQLiteDatabase, BoxFolder.TYPE, "new_entry_flag", " INTEGER DEFAULT 0");
        x(sQLiteDatabase, BoxFolder.TYPE, "is_cloud_sync", " INTEGER DEFAULT 0");
        x(sQLiteDatabase, BoxFolder.TYPE, "cloud_sync_date", "TEXT");
        x(sQLiteDatabase, "image_items", "image_edit_data", "TEXT");
    }

    public synchronized void p2(ArrayList<z> arrayList) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            contentValues.put("unit_name", arrayList.get(i10).a());
            M1.insertWithOnConflict("passport_photo_unit", null, contentValues, 5);
        }
    }

    public synchronized String q(v vVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("ocr_id", vVar.f13996a);
        contentValues.put("ocr_name", vVar.f13997b);
        contentValues.put("ocr_path", vVar.f13998c);
        M1.insertWithOnConflict("ocr_items", null, contentValues, 4);
        return vVar.f13996a;
    }

    public synchronized void q0(long j10) {
        g8.b(j10, false);
        SQLiteDatabase M1 = M1();
        int delete = M1.delete(BoxFolder.TYPE, "folder_id = ?", new String[]{String.valueOf(j10)});
        if (String.valueOf(j10).equals("0")) {
            if (delete > 0) {
                b.e(M1, new l(BoxFolder.TYPE, "folder_id", String.valueOf(j10)));
            }
        } else {
            b.e(M1, new l(BoxFolder.TYPE, "folder_id", String.valueOf(j10)));
        }
        g.h(j10);
        LocalDatabase I0 = LocalDatabase.I0();
        I0.m1(BoxFolder.TYPE, j10 + "");
    }

    public synchronized void q2(ArrayList<String> arrayList) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            contentValues.put("search_text", arrayList.get(i10));
            k(contentValues);
            M1.insertWithOnConflict("search_history", null, contentValues, 5);
        }
    }

    public synchronized void r(i iVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("conn_type", iVar.j().name());
        contentValues.put("account_name", iVar.a());
        contentValues.put("unique_id", iVar.l());
        contentValues.put("path", iVar.h());
        contentValues.put("name", iVar.getName());
        contentValues.put("nick_name", iVar.g());
        contentValues.put("image_path", iVar.f());
        contentValues.put("username", iVar.m());
        M1().insertWithOnConflict("cloud_connections", null, contentValues, 5);
    }

    public void r2(String str) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("search_text", str);
        contentValues.put("search_date", w4.T());
        k(contentValues);
        M1.insertWithOnConflict("search_history", null, contentValues, 5);
    }

    public synchronized StringBuilder s(n6.a aVar) {
        StringBuilder sb2;
        sb2 = new StringBuilder();
        sb2.append(" WHERE 1=1 ");
        if (aVar.f49102a != -1) {
            sb2.append(" AND ");
            sb2.append("parent_bucket_id");
            sb2.append(" = ");
            sb2.append(aVar.f49102a);
        }
        if (aVar.f49103b != -1) {
            sb2.append(" AND ");
            sb2.append("deleted");
            sb2.append(" = ");
            sb2.append(aVar.f49103b);
        }
        return sb2;
    }

    public synchronized void s0(long j10) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_id", "0");
        k(contentValues);
        SQLiteDatabase M1 = M1();
        M1.update(BoxFolder.TYPE, contentValues, "bucket_id=" + j10, null);
        SQLiteDatabase M12 = M1();
        M12.delete("bucket", "bucket_id=" + j10, null);
        b.e(M1(), new l("bucket", "bucket_id", String.valueOf(j10)));
        g.h(j10);
    }

    public synchronized ArrayList<p> s1(long j10) {
        return u1(new a(j10, Boolean.FALSE));
    }

    public synchronized long s2(a0 a0Var) {
        SQLiteDatabase M1;
        ContentValues contentValues;
        M1 = M1();
        contentValues = new ContentValues();
        contentValues.put("photo_width", a0Var.j());
        contentValues.put("photo_height", a0Var.g());
        contentValues.put("photo_unit", a0Var.i());
        contentValues.put("photo_dpi", Integer.valueOf(a0Var.f()));
        contentValues.put("created_date", w4.T());
        k(contentValues);
        return M1.insert("passport_photo_dimension", null, contentValues);
    }

    public synchronized StringBuilder t(n6.c cVar) {
        StringBuilder sb2;
        sb2 = new StringBuilder();
        sb2.append(" WHERE 1=1 ");
        if (cVar.f49106a != -1) {
            sb2.append(" AND ");
            sb2.append("bucket_id");
            sb2.append(" = ");
            sb2.append(cVar.f49106a);
        }
        if (cVar.f49107b != -1) {
            sb2.append(" AND ");
            sb2.append("deleted");
            sb2.append(" = ");
            sb2.append(cVar.f49107b);
        }
        if (cVar.f49109d != -1) {
            sb2.append(" AND ");
            sb2.append("folder_favorite");
            sb2.append(" = ");
            sb2.append(cVar.f49109d);
        }
        return sb2;
    }

    public synchronized ArrayList<q> t1(n6.c cVar) {
        ArrayList<q> arrayList;
        q f10;
        HashSet<Long> hashSet = new HashSet<>();
        if (!cVar.f49108c) {
            hashSet = a2();
        }
        arrayList = new ArrayList<>();
        StringBuilder t10 = t(cVar);
        Cursor rawQuery = M1().rawQuery("SELECT * FROM  folder" + ((Object) t10) + "  " + s4.b() + "", null);
        if (rawQuery.moveToFirst()) {
            do {
                ViewLayout viewLayout = cVar.f49111f;
                if (viewLayout != null) {
                    f10 = h6.a.g(viewLayout);
                } else {
                    f10 = h6.a.f();
                }
                G0(f10, rawQuery);
                if (!cVar.f49108c && !y0.f(f10)) {
                    if (hashSet != null && hashSet.contains(Long.valueOf(f10.A()))) {
                        arrayList.add(f10);
                    }
                }
                arrayList.add(f10);
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public synchronized boolean t2(String str, long j10) {
        return b.g(M1(), str, j10);
    }

    public synchronized StringBuilder u(a aVar) {
        StringBuilder sb2;
        sb2 = new StringBuilder();
        sb2.append(" WHERE 1=1 ");
        if (aVar.f13249a != -1) {
            sb2.append(" AND ");
            sb2.append("folder_id");
            sb2.append(" = ");
            sb2.append(aVar.f13249a);
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        }
        if (aVar.f13252d != -1) {
            sb2.append(" AND ");
            sb2.append("image_favorite");
            sb2.append(" = ");
            sb2.append(aVar.f13252d);
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        }
        if (aVar.f13250b != null) {
            sb2.append(" AND ");
            sb2.append(l2(aVar.f13250b.booleanValue()));
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        }
        return sb2;
    }

    public synchronized int u0(l lVar) {
        SQLiteDatabase M1;
        String f10;
        M1 = M1();
        f10 = lVar.f();
        return M1.delete(f10, lVar.c() + "=?", new String[]{lVar.d()});
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0046, B:7:0x004e, B:9:0x0059, B:11:0x0063, B:13:0x0066, B:15:0x0091, B:17:0x0099, B:18:0x009d, B:20:0x00a3, B:19:0x00a0, B:8:0x0053, B:22:0x00a9, B:24:0x00b4), top: B:30:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.cv.lufick.common.model.p> u1(com.cv.lufick.common.db.a r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb9
            r0.<init>()     // Catch: java.lang.Throwable -> Lb9
            java.lang.StringBuilder r1 = r8.u(r9)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lb9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb9
            r2.<init>()     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r3 = "SELECT * FROM image_items"
            r2.append(r3)     // Catch: java.lang.Throwable -> Lb9
            r2.append(r1)     // Catch: java.lang.Throwable -> Lb9
            android.content.Context r1 = r8.f13242a     // Catch: java.lang.Throwable -> Lb9
            long r3 = r9.f13249a     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r1 = com.cv.lufick.common.helper.s4.c(r1, r3)     // Catch: java.lang.Throwable -> Lb9
            r2.append(r1)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r1 = r8.d2(r9)     // Catch: java.lang.Throwable -> Lb9
            r2.append(r1)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> Lb9
            android.database.sqlite.SQLiteDatabase r2 = r8.M1()     // Catch: java.lang.Throwable -> Lb9
            r3 = 0
            android.database.Cursor r1 = r2.rawQuery(r1, r3)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r2 = r9.f13251c     // Catch: java.lang.Throwable -> Lb9
            java.lang.String[] r2 = com.cv.lufick.common.helper.w4.E1(r2)     // Catch: java.lang.Throwable -> Lb9
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto La9
        L46:
            java.lang.String r3 = r9.f13253e     // Catch: java.lang.Throwable -> Lb9
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> Lb9
            if (r3 == 0) goto L53
            com.cv.lufick.common.model.p r3 = h6.a.d()     // Catch: java.lang.Throwable -> Lb9
            goto L59
        L53:
            java.lang.String r3 = r9.f13253e     // Catch: java.lang.Throwable -> Lb9
            com.cv.lufick.common.model.p r3 = h6.a.e(r3)     // Catch: java.lang.Throwable -> Lb9
        L59:
            r8.I0(r3, r1)     // Catch: java.lang.Throwable -> Lb9
            boolean r4 = r9.f13255g     // Catch: java.lang.Throwable -> Lb9
            r3.withSelectable(r4)     // Catch: java.lang.Throwable -> Lb9
            if (r2 == 0) goto La0
            int r4 = r2.length     // Catch: java.lang.Throwable -> Lb9
            if (r4 <= 0) goto La0
            r4 = 1
            r3.f13935m = r4     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r4 = "image_ocr_text"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r4 = r1.getString(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb9
            r5.<init>()     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r6 = r3.U()     // Catch: java.lang.Throwable -> Lb9
            r5.append(r6)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r6 = r3.J()     // Catch: java.lang.Throwable -> Lb9
            r5.append(r6)     // Catch: java.lang.Throwable -> Lb9
            r5.append(r4)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> Lb9
            int r5 = r2.length     // Catch: java.lang.Throwable -> Lb9
            r6 = 0
        L8f:
            if (r6 >= r5) goto La3
            r7 = r2[r6]     // Catch: java.lang.Throwable -> Lb9
            boolean r7 = com.cv.lufick.common.helper.w4.s(r4, r7)     // Catch: java.lang.Throwable -> Lb9
            if (r7 == 0) goto L9d
            r0.add(r3)     // Catch: java.lang.Throwable -> Lb9
            goto La3
        L9d:
            int r6 = r6 + 1
            goto L8f
        La0:
            r0.add(r3)     // Catch: java.lang.Throwable -> Lb9
        La3:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> Lb9
            if (r3 != 0) goto L46
        La9:
            r1.close()     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r1 = r9.f13251c     // Catch: java.lang.Throwable -> Lb9
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lb9
            if (r1 != 0) goto Lb7
            r8.C2(r9, r0)     // Catch: java.lang.Throwable -> Lb9
        Lb7:
            monitor-exit(r8)
            return r0
        Lb9:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.db.CVDatabaseHandler.u1(com.cv.lufick.common.db.a):java.util.ArrayList");
    }

    public synchronized HashSet<Long> u2(String str, String str2) {
        HashSet<Long> hashSet;
        SQLiteDatabase readableDatabase = getReadableDatabase();
        hashSet = new HashSet<>();
        Cursor rawQuery = readableDatabase.rawQuery("SELECT " + str2 + " FROM " + str, null);
        int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow(str2);
        while (rawQuery.moveToNext()) {
            hashSet.add(Long.valueOf(rawQuery.getLong(columnIndexOrThrow)));
        }
        rawQuery.close();
        readableDatabase.close();
        return hashSet;
    }

    public synchronized ArrayList<p> v1(long j10) {
        ArrayList<p> arrayList;
        String str;
        arrayList = new ArrayList<>();
        if (j10 == 0) {
            str = "";
        } else {
            str = " WHERE new_modification_date >= " + j10 + TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        Cursor rawQuery = M1().rawQuery("SELECT * FROM image_items" + str + " ORDER BY new_modification_date DESC", null);
        try {
            if (rawQuery.moveToFirst()) {
                do {
                    p d10 = h6.a.d();
                    I0(d10, rawQuery);
                    arrayList.add(d10);
                } while (rawQuery.moveToNext());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        w(rawQuery);
        return arrayList;
    }

    public synchronized void v2(long j10, long j11) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("parent_bucket_id", Long.valueOf(j10));
        k(contentValues);
        M1.update("bucket", contentValues, "bucket_id = " + j11, null);
    }

    public synchronized int w1(a aVar) {
        int i10;
        StringBuilder u10 = u(aVar);
        Cursor rawQuery = M1().rawQuery("SELECT count(*) AS RECORD_COUNT FROM image_items" + ((Object) u10), null);
        if (rawQuery.moveToFirst()) {
            i10 = rawQuery.getInt(rawQuery.getColumnIndex("RECORD_COUNT"));
        } else {
            i10 = 0;
        }
        w(rawQuery);
        return i10;
    }

    public synchronized void w2(long j10, long j11) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("bucket_id", Long.valueOf(j11));
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id = " + j10, null);
    }

    public synchronized List<p> x1() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor rawQuery = M1().rawQuery("SELECT * FROM image_items", null);
        if (rawQuery.moveToFirst()) {
            do {
                p d10 = h6.a.d();
                I0(d10, rawQuery);
                arrayList.add(d10);
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public synchronized void x2(q qVar) {
        g8.c(qVar);
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("deleted", (Integer) 1);
        contentValues.put("folder_trashed_date", w4.T());
        k(contentValues);
        M1.update(BoxFolder.TYPE, contentValues, "folder_id=" + qVar.A(), null);
    }

    public String y() {
        return "CREATE TABLE IF NOT EXISTS passport_photo_dimension(photo_id INTEGER PRIMARY KEY,photo_width TEXT,photo_height TEXT,photo_unit TEXT,photo_dpi INTEGER,created_date DATETIME DEFAULT CURRENT_TIMESTAMP,photo_trashed TEXT,trashed_date DATETIME ,item_sequence INTEGER DEFAULT 0,new_modification_date TEXT )";
    }

    public synchronized List<v> y1() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Cursor rawQuery = M1().rawQuery("SELECT * FROM ocr_items", null);
        if (rawQuery.moveToFirst()) {
            do {
                v vVar = new v();
                vVar.f13996a = rawQuery.getString(rawQuery.getColumnIndex("ocr_id"));
                vVar.f13997b = rawQuery.getString(rawQuery.getColumnIndex("ocr_name"));
                vVar.f13998c = rawQuery.getString(rawQuery.getColumnIndex("ocr_path"));
                arrayList.add(vVar);
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return arrayList;
    }

    public synchronized void y2(p pVar) {
        SQLiteDatabase M1 = M1();
        ContentValues contentValues = new ContentValues();
        contentValues.put("image_trashed", "true");
        contentValues.put("image_trashed_date", w4.T());
        k(contentValues);
        M1.update("image_items", contentValues, "image_id=" + pVar.B(), null);
    }

    public synchronized ArrayList<q> z1(n6.c cVar) {
        int f10;
        f10 = c.d().f().f("RECENT_NUMBER", 50);
        return b1("SELECT * FROM folder" + ((Object) t(cVar)) + " ORDER BY last_used desc LIMIT " + f10);
    }

    public synchronized void z2() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_locked", (Integer) 0);
        M1().update("bucket", contentValues, null, null);
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("is_locked", (Integer) 0);
        M1().update(BoxFolder.TYPE, contentValues2, null, null);
    }
}
