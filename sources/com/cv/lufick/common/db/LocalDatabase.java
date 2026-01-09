package com.cv.lufick.common.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.cv.lufick.cloudsystem.FSFileModel;
import com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC;
import com.cv.lufick.cloudsystem.sync.m0;
import com.cv.lufick.common.enums.UploadStatusEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.t2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.t;
import com.cv.lufick.common.model.x;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import n6.e;
/* loaded from: classes2.dex */
public class LocalDatabase extends SQLiteOpenHelper {

    /* renamed from: b  reason: collision with root package name */
    private static LocalDatabase f13244b;

    /* renamed from: a  reason: collision with root package name */
    public Context f13245a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends TypeToken<ArrayList<FSFileModel>> {
        a() {
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13247a;

        static {
            int[] iArr = new int[SYNC_REMOTE_LOC.values().length];
            f13247a = iArr;
            try {
                iArr[SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13247a[SYNC_REMOTE_LOC.RESULT_IMG_LOCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13247a[SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public LocalDatabase(Context context) {
        super(context, "DSLocalDatabase", (SQLiteDatabase.CursorFactory) null, 11);
        this.f13245a = context;
    }

    private static String G0(FSFileModel fSFileModel, String str) {
        return str + "___" + fSFileModel.getDocID();
    }

    public static synchronized LocalDatabase I0() {
        synchronized (LocalDatabase.class) {
            synchronized (LocalDatabase.class) {
                if (f13244b == null) {
                    f13244b = new LocalDatabase(c.d());
                }
            }
            return f13244b;
        }
        return f13244b;
    }

    private static String[] V(String[] strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr[i10] = Pattern.quote(strArr[i10]);
        }
        return strArr;
    }

    public static void s(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    private String t() {
        return "CREATE TABLE IF NOT EXISTS upload_cloud(upload_cloud_id INTEGER PRIMARY KEY,upload_document_id INTEGER ,upload_pdf_path TEXT ,upload_format TEXT ,upload_date TEXT ,upload_status TEXT, upload_status_msg TEXT, cloud_unique_id TEXT )";
    }

    private void u0(SQLiteDatabase sQLiteDatabase, HashMap<SYNC_REMOTE_LOC, ArrayList<FSFileModel>> hashMap) {
        Cursor query;
        if (T(sQLiteDatabase, "cloud_dir_file_map") && (query = sQLiteDatabase.query("cloud_dir_file_map", null, null, null, null, null, null)) != null) {
            while (query.moveToNext()) {
                try {
                    String string = query.getString(query.getColumnIndexOrThrow("remote_loc_key"));
                    String string2 = query.getString(query.getColumnIndexOrThrow("file_list_gson"));
                    if (string2 != null) {
                        hashMap.put(SYNC_REMOTE_LOC.valueOf(string), (ArrayList) new Gson().p(string2, new a().e()));
                    }
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
            }
            query.close();
        }
    }

    public synchronized HashSet<String> B0() {
        HashSet<String> hashSet;
        hashSet = new HashSet<>();
        Cursor cursor = null;
        try {
            cursor = getWritableDatabase().rawQuery("SELECT * FROM DELETE_SNAPSHOT", null);
            while (cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndexOrThrow("ID"));
                if (!TextUtils.isEmpty(string)) {
                    hashSet.add(string);
                }
            }
        } catch (Exception e10) {
            Log.e(getClass().getSimpleName(), "Error while getting delete snapshot records", e10);
        }
        s(cursor);
        return hashSet;
    }

    public synchronized String C0(String str, String str2) {
        String str3;
        Cursor cursor = null;
        str3 = null;
        try {
            Cursor query = getWritableDatabase().query("FILE_SYNC_TABLE", null, "FILE_ID=? AND FILE_LOCATION =? ", new String[]{str, str2}, null, null, null);
            try {
                if (query.moveToNext()) {
                    str3 = query.getString(query.getColumnIndex("LAST_SNAPSHOT_VALUE"));
                }
                s(query);
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                s(cursor);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return str3;
    }

    public synchronized t R0(long j10) {
        ArrayList<t> q02 = q0("Select * from upload_cloud WHERE upload_cloud_id = " + j10);
        if (q02 != null && q02.size() > 0) {
            return q02.get(0);
        }
        return null;
    }

    public boolean T(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursor = null;
        try {
            boolean z10 = true;
            cursor = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name=?", new String[]{str});
            if (cursor.getCount() <= 0) {
                z10 = false;
            }
            cursor.close();
            return z10;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public synchronized String T0(long j10, String str) {
        String str2;
        str2 = null;
        Cursor rawQuery = getReadableDatabase().rawQuery(" SELECT " + str + " FROM LOCAL_OCR_DATA_TABLE WHERE ocr_image_id = '" + j10 + "'", null);
        if (rawQuery.moveToFirst()) {
            do {
                str2 = rawQuery.getString(rawQuery.getColumnIndex(str));
            } while (rawQuery.moveToNext());
            rawQuery.close();
        } else {
            rawQuery.close();
        }
        return str2;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0058: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:32:0x0058 */
    public synchronized m0 X0(String str, String str2) {
        Cursor cursor;
        Cursor cursor2;
        Cursor cursor3 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        boolean z10 = false;
                        cursor2 = getReadableDatabase().query("sync_file_missing_table", null, "table_name=? AND document_id=?", new String[]{str, str2}, null, null, null);
                        if (cursor2 != null) {
                            try {
                                if (cursor2.moveToFirst()) {
                                    if (cursor2.getInt(cursor2.getColumnIndexOrThrow("exist_in_server")) == 1) {
                                        z10 = true;
                                    }
                                    m0 m0Var = new m0(str, str2, z10);
                                    s(cursor2);
                                    return m0Var;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                o6.a.h(e);
                                s(cursor2);
                                return null;
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        cursor2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        s(cursor3);
                        throw th;
                    }
                    s(cursor2);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor3 = cursor;
            }
        }
        return null;
    }

    public synchronized long Z0(String str) {
        return DatabaseUtils.queryNumEntries(getWritableDatabase(), str);
    }

    public void a0(HashMap<Long, ArrayList<Long>> hashMap, String str) {
        try {
            x t12 = t1(str, null);
            for (int i10 = 0; i10 < t12.f14017b.size(); i10++) {
                long longValue = t12.f14017b.get(i10).longValue();
                long longValue2 = t12.f14016a.get(i10).longValue();
                if (hashMap.get(Long.valueOf(longValue)) != null) {
                    hashMap.get(Long.valueOf(longValue)).add(Long.valueOf(longValue2));
                } else {
                    ArrayList<Long> arrayList = new ArrayList<>();
                    arrayList.add(Long.valueOf(longValue2));
                    hashMap.put(Long.valueOf(longValue), arrayList);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized boolean a1(long j10) {
        Cursor cursor = null;
        try {
            try {
                cursor = getWritableDatabase().query("DOCUMENT_SYNC_STATUS_TABLE", null, "DOCUMENT_ID=? AND STATUS =? ", new String[]{String.valueOf(j10), String.valueOf(0)}, null, null, null);
            } finally {
                s(cursor);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (cursor.moveToNext()) {
            cursor.getInt(cursor.getColumnIndex("STATUS"));
            return true;
        }
        s(cursor);
        return false;
    }

    public void b(SYNC_REMOTE_LOC sync_remote_loc, ArrayList<FSFileModel> arrayList) {
        try {
            q(sync_remote_loc);
            SQLiteDatabase writableDatabase = getWritableDatabase();
            Gson gson = new Gson();
            Iterator<FSFileModel> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                FSFileModel next = it2.next();
                if (next != null) {
                    ContentValues contentValues = new ContentValues();
                    Bundle bundle = next.extraDataBundle;
                    next.extraDataBundle = null;
                    String x10 = gson.x(next);
                    next.extraDataBundle = bundle;
                    String name = sync_remote_loc.name();
                    contentValues.put("cloud_files_map_primary_key_file_id", G0(next, name));
                    contentValues.put("cloud_files_dir_path", name);
                    contentValues.put("cloud_files_data", x10);
                    writableDatabase.insertWithOnConflict("cloud_files_map_v2", null, contentValues, 5);
                }
            }
            if (arrayList.isEmpty()) {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("cloud_files_map_primary_key_file_id", sync_remote_loc.name());
                contentValues2.put("cloud_files_dir_path", sync_remote_loc.name());
                writableDatabase.insertWithOnConflict("cloud_files_map_v2", null, contentValues2, 5);
            }
            y(writableDatabase, "cloud_dir_file_map");
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void b1(long j10) {
        e1(String.valueOf(j10));
    }

    public synchronized void c(String str, String str2, boolean z10) {
        int i10;
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("table_name", str);
            contentValues.put("document_id", str2);
            if (z10) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            contentValues.put("exist_in_server", Integer.valueOf(i10));
            writableDatabase.insertWithOnConflict("sync_file_missing_table", null, contentValues, 5);
        }
    }

    public HashMap<SYNC_REMOTE_LOC, ArrayList<FSFileModel>> c0() {
        HashMap<SYNC_REMOTE_LOC, ArrayList<FSFileModel>> hashMap = new HashMap<>();
        SQLiteDatabase readableDatabase = getReadableDatabase();
        u0(readableDatabase, hashMap);
        Cursor query = readableDatabase.query("cloud_files_map_v2", null, null, null, null, null, null);
        if (query != null) {
            try {
                ArrayList<FSFileModel> arrayList = new ArrayList<>();
                ArrayList<FSFileModel> arrayList2 = new ArrayList<>();
                ArrayList<FSFileModel> arrayList3 = new ArrayList<>();
                while (query.moveToNext()) {
                    String string = query.getString(query.getColumnIndexOrThrow("cloud_files_dir_path"));
                    String string2 = query.getString(query.getColumnIndexOrThrow("cloud_files_data"));
                    try {
                        SYNC_REMOTE_LOC valueOf = SYNC_REMOTE_LOC.valueOf(string);
                        if (string2 == null) {
                            hashMap.put(valueOf, new ArrayList<>());
                        } else {
                            FSFileModel fSFileModel = (FSFileModel) new Gson().o(string2, FSFileModel.class);
                            int i10 = b.f13247a[valueOf.ordinal()];
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 == 3) {
                                        arrayList3.add(fSFileModel);
                                    }
                                } else {
                                    arrayList2.add(fSFileModel);
                                }
                            } else {
                                arrayList.add(fSFileModel);
                            }
                        }
                    } catch (Exception e10) {
                        o6.a.h(new DSException("gson valueString:" + string2 + "|keyString:" + string, e10, true));
                    }
                }
                if (!arrayList.isEmpty()) {
                    hashMap.put(SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION, arrayList);
                }
                if (!arrayList2.isEmpty()) {
                    hashMap.put(SYNC_REMOTE_LOC.RESULT_IMG_LOCATION, arrayList2);
                }
                if (!arrayList3.isEmpty()) {
                    hashMap.put(SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION, arrayList3);
                }
            } catch (Exception e11) {
                o6.a.h(e11);
            }
            query.close();
        }
        return hashMap;
    }

    public synchronized void d(t tVar) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_cloud_id", Long.valueOf(tVar.f13983a));
            contentValues.put("upload_document_id", Long.valueOf(tVar.f13984b));
            contentValues.put("upload_pdf_path", tVar.f13986d);
            contentValues.put("upload_format", tVar.f13987e.name());
            contentValues.put("upload_date", tVar.f13988f);
            contentValues.put("upload_status", tVar.f13989g.name());
            contentValues.put("upload_status_msg", tVar.f13990h);
            contentValues.put("cloud_unique_id", tVar.f13985c);
            getWritableDatabase().insertWithOnConflict("upload_cloud", null, contentValues, 5);
            r2.j("ManualCloud: new request added for upload document:" + contentValues.toString(), 3);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void e1(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ID", str);
        contentValues.put("new_modification_date", Long.valueOf(System.currentTimeMillis()));
        getWritableDatabase().insertWithOnConflict("DELETE_SNAPSHOT", null, contentValues, 4);
    }

    public synchronized void f(long j10) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("ocr_image_id", Long.valueOf(j10));
            getWritableDatabase().insertWithOnConflict("AUTO_OCR_QUEUE_TABLE", null, contentValues, 5);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void f1(String str, String str2, long j10) {
        r2.j("insert into FileSyncTable:" + str + "|size:" + j10 + "|location:" + str2, 3);
        ContentValues contentValues = new ContentValues();
        contentValues.put("FILE_ID", str);
        contentValues.put("FILE_LOCATION", str2);
        contentValues.put("LAST_SNAPSHOT_VALUE", Long.valueOf(j10));
        getWritableDatabase().insertWithOnConflict("FILE_SYNC_TABLE", null, contentValues, 5);
    }

    @Keep
    public synchronized void flushChanges() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.close();
        }
        getWritableDatabase();
    }

    public synchronized ArrayList<t> i0() {
        return q0("Select * from upload_cloud ORDER By upload_date DESC ");
    }

    public void k(SYNC_REMOTE_LOC sync_remote_loc, FSFileModel fSFileModel) {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            Gson gson = new Gson();
            Bundle bundle = fSFileModel.extraDataBundle;
            fSFileModel.extraDataBundle = null;
            String x10 = gson.x(fSFileModel);
            fSFileModel.extraDataBundle = bundle;
            String name = sync_remote_loc.name();
            contentValues.put("cloud_files_map_primary_key_file_id", G0(fSFileModel, name));
            contentValues.put("cloud_files_dir_path", name);
            contentValues.put("cloud_files_data", x10);
            writableDatabase.insertWithOnConflict("cloud_files_map_v2", null, contentValues, 5);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void k1(String str, ContentValues contentValues) {
        try {
            if (TextUtils.equals(str, "image_items")) {
                String asString = contentValues.getAsString("folder_id");
                if (!TextUtils.isEmpty(asString)) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("DOCUMENT_ID", asString);
                    contentValues2.put("STATUS", (Integer) 0);
                    getWritableDatabase().insertWithOnConflict("DOCUMENT_SYNC_STATUS_TABLE", null, contentValues2, 4);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void m1(String str, String str2) {
        try {
        } finally {
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            getWritableDatabase().delete("sync_file_missing_table", "table_name=? AND document_id=?", new String[]{str, str2});
        }
    }

    public void n() {
        try {
            getWritableDatabase().delete("cloud_files_map_v2", null, null);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized ArrayList<t> o0() {
        return q0("Select * from upload_cloud WHERE upload_status = '" + UploadStatusEnum.WAITING.name() + "' ORDER By upload_date");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS FILE_SYNC_TABLE(FILE_ID TEXT,FILE_LOCATION TEXT,LAST_SNAPSHOT_VALUE TEXT,PRIMARY KEY (FILE_ID,FILE_LOCATION))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DELETE_SNAPSHOT(ID TEXT PRIMARY KEY,new_modification_date TEXT )");
        sQLiteDatabase.execSQL(e.b());
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DOCUMENT_SYNC_STATUS_TABLE(DOCUMENT_ID TEXT PRIMARY KEY,STATUS INTEGER DEFAULT 0,new_modification_date TEXT )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS LOCAL_OCR_DATA_TABLE(ocr_image_id INTEGER PRIMARY KEY,ocr_folder_id INTEGER ,image_ocr_text TEXT ,image_ocr_json_text TEXT )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AUTO_OCR_QUEUE_TABLE(ocr_image_id INTEGER PRIMARY KEY)");
        sQLiteDatabase.execSQL(t());
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_files_map_v2 (cloud_files_map_primary_key_file_id TEXT PRIMARY KEY, cloud_files_dir_path TEXT, cloud_files_data TEXT);");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sync_file_missing_table(table_name TEXT,document_id TEXT PRIMARY KEY,exist_in_server INTEGER DEFAULT 1)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS FILE_SYNC_TABLE(FILE_ID TEXT,FILE_LOCATION TEXT,LAST_SNAPSHOT_VALUE TEXT,PRIMARY KEY (FILE_ID,FILE_LOCATION))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DELETE_SNAPSHOT(ID TEXT PRIMARY KEY,new_modification_date TEXT )");
        sQLiteDatabase.execSQL(e.b());
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DOCUMENT_SYNC_STATUS_TABLE(DOCUMENT_ID TEXT PRIMARY KEY,STATUS INTEGER DEFAULT 0,new_modification_date TEXT )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS LOCAL_OCR_DATA_TABLE(ocr_image_id INTEGER PRIMARY KEY,ocr_folder_id INTEGER ,image_ocr_text TEXT ,image_ocr_json_text TEXT )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS AUTO_OCR_QUEUE_TABLE(ocr_image_id INTEGER PRIMARY KEY)");
        sQLiteDatabase.execSQL(t());
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cloud_files_map_v2 (cloud_files_map_primary_key_file_id TEXT PRIMARY KEY, cloud_files_dir_path TEXT, cloud_files_data TEXT);");
        y(sQLiteDatabase, "cloud_files_map");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS sync_file_missing_table(table_name TEXT,document_id TEXT PRIMARY KEY,exist_in_server INTEGER DEFAULT 1)");
    }

    public void q(SYNC_REMOTE_LOC sync_remote_loc) {
        try {
            getWritableDatabase().delete("cloud_files_map_v2", "cloud_files_dir_path=?", new String[]{sync_remote_loc.name()});
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized ArrayList<t> q0(String str) {
        ArrayList<t> arrayList;
        arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().rawQuery(str, null);
            while (cursor.moveToNext()) {
                t tVar = new t();
                tVar.f13983a = cursor.getLong(cursor.getColumnIndex("upload_cloud_id"));
                tVar.f13984b = cursor.getLong(cursor.getColumnIndex("upload_document_id"));
                tVar.f13986d = cursor.getString(cursor.getColumnIndex("upload_pdf_path"));
                tVar.f13988f = cursor.getString(cursor.getColumnIndex("upload_date"));
                tVar.f13987e = t2.b(cursor.getString(cursor.getColumnIndex("upload_format")));
                tVar.f13989g = t2.c(cursor.getString(cursor.getColumnIndex("upload_status")));
                tVar.f13990h = cursor.getString(cursor.getColumnIndex("upload_status_msg"));
                tVar.f13985c = cursor.getString(cursor.getColumnIndex("cloud_unique_id"));
                arrayList.add(tVar);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        s(cursor);
        return arrayList;
    }

    public synchronized void r() {
        try {
            getWritableDatabase().delete("DOCUMENT_SYNC_STATUS_TABLE", null, null);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized ArrayList<Long> s0() {
        ArrayList<Long> arrayList;
        arrayList = new ArrayList<>();
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().query("AUTO_OCR_QUEUE_TABLE", new String[]{"ocr_image_id"}, null, null, null, null, null);
            while (cursor.moveToNext()) {
                arrayList.add(Long.valueOf(cursor.getLong(cursor.getColumnIndex("ocr_image_id"))));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        s(cursor);
        return arrayList;
    }

    public synchronized void s1() {
        try {
        } finally {
        }
        if (Z0("DELETE_SNAPSHOT") < 11000) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.execSQL("DELETE FROM DELETE_SNAPSHOT WHERE ID IN (SELECT ID FROM DELETE_SNAPSHOT ORDER BY new_modification_date ASC LIMIT 1000)");
    }

    public x t1(String str, Long l10) {
        String[] E1 = w4.E1(str);
        boolean z10 = false;
        if (E1 == null) {
            E1 = new String[0];
        }
        if (E1.length > 0) {
            z10 = true;
        }
        Pattern compile = Pattern.compile(k4.a.a("|", V(E1)), 2);
        x xVar = new x();
        StringBuilder sb2 = new StringBuilder();
        if (l10 != null && l10.longValue() != -1) {
            sb2.append(" WHERE ");
            sb2.append("ocr_folder_id");
            sb2.append(" = ");
            sb2.append(l10);
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        }
        Cursor rawQuery = getReadableDatabase().rawQuery(" SELECT ocr_image_id,ocr_folder_id,image_ocr_text FROM LOCAL_OCR_DATA_TABLE" + sb2.toString(), null);
        if (rawQuery.moveToFirst()) {
            do {
                String string = rawQuery.getString(rawQuery.getColumnIndex("image_ocr_text"));
                long j10 = rawQuery.getLong(rawQuery.getColumnIndex("ocr_image_id"));
                long j11 = rawQuery.getLong(rawQuery.getColumnIndex("ocr_folder_id"));
                if (z10) {
                    if (!TextUtils.isEmpty(string) && compile.matcher(string).find()) {
                        xVar.a(j10, j11);
                    }
                } else {
                    xVar.a(j10, j11);
                }
            } while (rawQuery.moveToNext());
            rawQuery.close();
            return xVar;
        }
        rawQuery.close();
        return xVar;
    }

    public void u(SYNC_REMOTE_LOC sync_remote_loc, FSFileModel fSFileModel) {
        try {
            getWritableDatabase().delete("cloud_files_map_v2", "cloud_files_map_primary_key_file_id=? ", new String[]{G0(fSFileModel, sync_remote_loc.name())});
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void u1(long j10, UploadStatusEnum uploadStatusEnum, String str) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_status", uploadStatusEnum.name());
            if (!TextUtils.isEmpty(str)) {
                contentValues.put("upload_status_msg", str);
            }
            SQLiteDatabase writableDatabase = getWritableDatabase();
            writableDatabase.update("upload_cloud", contentValues, "upload_cloud_id=" + j10, null);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void v(long j10) {
        try {
            int delete = getWritableDatabase().delete("AUTO_OCR_QUEUE_TABLE", "ocr_image_id = ?", new String[]{String.valueOf(j10)});
            r2.j("Delete result from AUTO_OCR_QUEUE_TABLE: " + delete, 3);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void v1(long j10, String str) {
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("upload_pdf_path", str);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.update("upload_cloud", contentValues, "upload_cloud_id=" + j10, null);
    }

    public synchronized void w(p pVar) {
        try {
            int delete = getWritableDatabase().delete("LOCAL_OCR_DATA_TABLE", "ocr_image_id = ?", new String[]{String.valueOf(pVar.B())});
            r2.j("Delete result from local OCR table: " + delete, 3);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public synchronized void w1(String str, String str2, long j10, long j11) {
        if (j10 == 0) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("ocr_image_id", Long.valueOf(j10));
        contentValues.put("ocr_folder_id", Long.valueOf(j11));
        contentValues.put("image_ocr_text", str);
        contentValues.put("image_ocr_json_text", str2);
        getWritableDatabase().insertWithOnConflict("LOCAL_OCR_DATA_TABLE", null, contentValues, 5);
    }

    public synchronized void x(long j10) {
        try {
            int delete = getWritableDatabase().delete("upload_cloud", "upload_cloud_id = ?", new String[]{String.valueOf(j10)});
            r2.j("Delete result from MANUAL_CLOUD_TABLE_NAME: " + delete, 3);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void x1(String str, p pVar) {
        if (pVar == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("ocr_image_id", Long.valueOf(pVar.B()));
        contentValues.put("ocr_folder_id", Long.valueOf(pVar.z()));
        contentValues.put("image_ocr_text", str);
        getWritableDatabase().insertWithOnConflict("LOCAL_OCR_DATA_TABLE", null, contentValues, 5);
    }

    public void y(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
