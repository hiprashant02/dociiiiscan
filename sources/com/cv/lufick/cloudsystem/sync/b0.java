package com.cv.lufick.cloudsystem.sync;

import android.app.Activity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.activity.ImportExportSettings;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.model.SAFImportModel;
import com.cv.lufick.common.db.AbstractSyncDatabase;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.x4;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
/* compiled from: OfflineDBSync.java */
/* loaded from: classes2.dex */
public class b0 {

    /* renamed from: a  reason: collision with root package name */
    n6.d f13102a;

    /* renamed from: b  reason: collision with root package name */
    int f13103b = 0;

    public b0(n6.d dVar) {
        this.f13102a = dVar;
    }

    public static void a(ContentValues contentValues, boolean z10, String str) {
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("folder_id", contentValues.getAsLong("folder_id"));
        contentValues2.put("bucket_id", (Integer) 0);
        contentValues2.put("folder_name", w4.m0(com.cv.lufick.common.helper.c.d()));
        contentValues2.put("create_date", w4.T());
        CVDatabaseHandler.c2().k(contentValues2);
        if (z10) {
            contentValues2.put("new_entry_flag", (Integer) 1);
            contentValues2.put("document_category", DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY.name());
            String a02 = w4.a0(str);
            if (!TextUtils.isEmpty(a02)) {
                DocumentSubTypeEnum fromExtensionString = DocumentSubTypeEnum.fromExtensionString(a02);
                if (fromExtensionString != null) {
                    contentValues2.put("document_subtype", fromExtensionString.name());
                } else {
                    return;
                }
            }
        }
        if (CVDatabaseHandler.c2().D2(BoxFolder.TYPE, contentValues2, 4) >= 0) {
            r2.j("Offline Sync: New folder inserted, Folder found but db entry not found.", 1);
        }
        if (!z10) {
            contentValues.put("image_name", "");
            contentValues.put("create_date", w4.T());
            contentValues.put("new_entry_flag", (Integer) 1);
            if (CVDatabaseHandler.c2().D2("image_items", contentValues, 4) >= 0) {
                r2.j("Offline Sync: New image file inserted, File found but db entry not found.", 1);
            }
        }
    }

    private void b(c1.a aVar, File file, Activity activity) {
        c1.a[] m10;
        FileOutputStream fileOutputStream;
        if (aVar != null) {
            if (!file.exists()) {
                file.mkdir();
            }
            for (c1.a aVar2 : aVar.m()) {
                if (aVar2.j()) {
                    InputStream inputStream = null;
                    try {
                        InputStream openInputStream = activity.getContentResolver().openInputStream(aVar2.h());
                        try {
                            fileOutputStream = new FileOutputStream(new File(file, aVar2.g()));
                            try {
                                ml.a.a(openInputStream, fileOutputStream);
                                w4.q(openInputStream);
                                w4.q(fileOutputStream);
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = openInputStream;
                                w4.q(inputStream);
                                w4.q(fileOutputStream);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = null;
                    }
                }
            }
        }
    }

    private HashSet<String> c(File file, File file2, CONFLICT_MODE conflict_mode, boolean z10) {
        HashSet<String> hashSet = new HashSet<>();
        if (file.exists()) {
            r2.j("Offline Sync:restore dir exist:" + file.getPath(), 2);
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return hashSet;
            }
            r2.j("Offline Sync:restore dir files count:" + listFiles.length, 2);
            for (File file3 : listFiles) {
                if (file3.isFile() && file3.length() > 0) {
                    ContentValues c10 = w2.c(file3, z10);
                    if (c10 != null) {
                        File file4 = new File(file2, file3.getName());
                        if (!file4.exists() || conflict_mode == CONFLICT_MODE.KEEP_REMOTE) {
                            w4.u(file3, file4);
                            a(c10, z10, file4.getName());
                            hashSet.add(file3.getName());
                        }
                        r2.j("Offline Sync:file import success", 2);
                    } else {
                        r2.j("Offline Sync: Invalid file name, skip import", 2);
                    }
                }
            }
            return hashSet;
        }
        r2.j("Offline Sync:restore dir not exist:" + file.getPath(), 2);
        return hashSet;
    }

    private HashSet<String> d(File file, CONFLICT_MODE conflict_mode) {
        HashSet<String> c10 = c(c0.a(file), x3.g(com.cv.lufick.common.helper.c.d()), conflict_mode, false);
        HashSet<String> c11 = c(c0.e(file), x3.v(com.cv.lufick.common.helper.c.d()), conflict_mode, false);
        HashSet<String> c12 = c(c0.b(file), x3.o(com.cv.lufick.common.helper.c.d()), conflict_mode, true);
        HashSet<String> hashSet = new HashSet<>();
        hashSet.addAll(c10);
        hashSet.addAll(c11);
        hashSet.addAll(c12);
        return hashSet;
    }

    public static d6.w e(com.cv.lufick.common.model.b0 b0Var, ImportExportSettings importExportSettings) {
        OutputStream outputStream;
        r2.j("Offline SYNC: Export started", 3);
        File q10 = x3.q(importExportSettings);
        x1.a(q10);
        File c10 = c0.c(q10);
        HashSet<String> f10 = c0.f(x3.g(com.cv.lufick.common.helper.c.d()), c0.a(c10));
        HashSet<String> f11 = c0.f(x3.v(com.cv.lufick.common.helper.c.d()), c0.e(c10));
        HashSet<String> f12 = c0.f(x3.o(com.cv.lufick.common.helper.c.d()), c0.b(c10));
        HashSet hashSet = new HashSet();
        hashSet.addAll(f10);
        hashSet.addAll(f11);
        hashSet.addAll(f12);
        CVDatabaseHandler.c2().flushChanges();
        w4.u(com.cv.lufick.common.helper.c.d().getDatabasePath("CvDocScanner"), c0.d(c10));
        d6.w wVar = new d6.w();
        wVar.f41352a = hashSet.size();
        wVar.f41354c = "";
        wVar.f41355d.setFilesCount(hashSet.size());
        r2.j("Offline SYNC: Export finished, total count:" + hashSet.size(), 3);
        Uri uri = b0Var.f13790a;
        if (uri != null) {
            wVar.f41355d.setFilesLocationUrl(uri.getPath());
            wVar.f41355d.setFileName(new File(b0Var.f13790a.getPath()).getName());
            outputStream = importExportSettings.getContentResolver().openOutputStream(b0Var.f13790a);
        } else if (b0Var.f13791b != null) {
            File file = new File(b0Var.f13791b, c0.h());
            wVar.f41355d.setFilesLocationUrl(file.getPath());
            wVar.f41355d.setFileName(file.getName());
            outputStream = new FileOutputStream(file);
        } else {
            outputStream = null;
        }
        wVar.f41355d.setTotalSize(new x4().d(c10, outputStream));
        x1.a(q10);
        return wVar;
    }

    private ArrayList<ContentValues> f(String str) {
        if (this.f13102a != null) {
            ArrayList<ContentValues> arrayList = new ArrayList<>();
            try {
                ArrayList<String> K1 = CVDatabaseHandler.c2().K1(str);
                if (K1.size() == 0) {
                    return arrayList;
                }
                if (this.f13102a.c(str).size() == 0) {
                    r2.j("No table exist in remote DB, skip sync,table:" + str, 1);
                    return arrayList;
                }
                Cursor query = this.f13102a.getWritableDatabase().query(str, null, null, null, null, null, null);
                if (query.moveToFirst()) {
                    do {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(query, contentValues);
                        for (int i10 = 0; i10 < query.getColumnCount(); i10++) {
                            String columnName = query.getColumnName(i10);
                            if (!K1.contains(columnName)) {
                                contentValues.remove(columnName);
                            }
                        }
                        arrayList.add(contentValues);
                    } while (query.moveToNext());
                    AbstractSyncDatabase.b(query);
                    return arrayList;
                }
                AbstractSyncDatabase.b(query);
                return arrayList;
            } finally {
                AbstractSyncDatabase.b(null);
            }
        }
        throw new DSException("Offline Sync DB not found", true);
    }

    public static d6.w g(Activity activity, File file, File file2, String str) {
        File[] listFiles;
        if (file.exists() && file.listFiles() != null && file.listFiles().length != 0) {
            r2.j("Importing from other apps, size:" + file.listFiles().length, 2);
            com.cv.lufick.common.model.q h10 = com.cv.lufick.common.helper.j.h(w4.L0(), 0L, 0, str);
            String i10 = x3.i(com.cv.lufick.common.helper.c.d());
            File P = com.cv.lufick.common.model.p.P(i10);
            File f10 = com.cv.lufick.common.model.p.f(i10);
            int i11 = 0;
            for (File file3 : file.listFiles()) {
                if (file3.exists() && file3.length() > 0 && w4.s(file3.getName(), ".jpg")) {
                    long L0 = w4.L0();
                    w4.u(file3, com.cv.lufick.common.helper.e0.p(f10, h10.A(), L0));
                    File file4 = new File(file2, file3.getName());
                    if (file4.exists()) {
                        w4.u(file4, com.cv.lufick.common.helper.e0.G(P, h10.A(), L0));
                    }
                    com.cv.lufick.common.helper.j.i(CaptureTypeMenuEnum.DOCUMENT.name(), h10.A(), L0, 1);
                    i11++;
                }
            }
            d6.w wVar = new d6.w();
            wVar.f41352a = i11;
            wVar.f41353b = str;
            wVar.f41355d.setFilesCount(i11);
            wVar.f41355d.setFileName(str);
            wVar.f41355d.setExtraMsg("Source : " + file.getPath());
            return wVar;
        }
        throw new DSException("No documents found.", false);
    }

    private boolean i(File file) {
        try {
            c0.k(file);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private File k(File file, SAFImportModel sAFImportModel, File file2, File file3) {
        c1.a f10 = c1.a.f(sAFImportModel.activity, sAFImportModel.pickerData.f13790a);
        q(f10);
        c1.a d10 = f10.d(".images");
        b(d10, file2, sAFImportModel.activity);
        b(d10.d(".originals"), file3, sAFImportModel.activity);
        return file;
    }

    private File l(File file, SAFImportModel sAFImportModel) {
        c1.a f10 = c1.a.f(sAFImportModel.activity, sAFImportModel.pickerData.f13790a);
        c0.j(f10);
        b(f10.d("OriginalImages"), c0.a(file), sAFImportModel.activity);
        b(f10.d("ScanImages"), c0.e(file), sAFImportModel.activity);
        b(f10.d("backup.info"), new File(file, "backup.info"), sAFImportModel.activity);
        return file;
    }

    private File m(File file, SAFImportModel sAFImportModel) {
        InputStream inputStream = null;
        try {
            inputStream = sAFImportModel.activity.getContentResolver().openInputStream(sAFImportModel.pickerData.f13790a);
            x4.c(inputStream, file.getPath());
            w4.q(inputStream);
            if (!i(file) && file.listFiles() != null && file.listFiles().length > 0) {
                return file.listFiles()[0];
            }
            return file;
        } catch (Throwable th2) {
            w4.q(inputStream);
            throw th2;
        }
    }

    private void p(String str, String str2, CONFLICT_MODE conflict_mode, boolean z10, Map<String, c> map) {
        r0.G();
        r2.j("Offline Sync started with table: " + str + " | CONFLICT_MODE:" + conflict_mode, 2);
        CVDatabaseHandler c22 = CVDatabaseHandler.c2();
        ArrayList<ContentValues> f10 = f(str);
        for (int i10 = 0; i10 < f10.size(); i10++) {
            ContentValues contentValues = f10.get(i10);
            if (contentValues.size() != 0) {
                r0.H("ROW START");
                String asString = contentValues.getAsString(str2);
                if (!TextUtils.isEmpty(asString) && (map == null || a0.c(asString, map))) {
                    long D2 = c22.D2(str, contentValues, 4);
                    if (TextUtils.equals(str, BoxFolder.TYPE)) {
                        this.f13103b++;
                    }
                    if (D2 >= 0) {
                        r2.j("Offline Sync: New remote row found, Inserted into local DB", 2);
                    } else {
                        r2.j("Offline Sync: Remote record already present to local", 3);
                        if (!z10) {
                            r2.j("Offline Sync: update data not supported, Only add,delete. Ignore conflict resolve, Table:" + str, 3);
                        } else if (c22.e2(str, str2, asString).equals(contentValues)) {
                            r2.j("Offline Sync: [Equal-TRUE] There is not conflict. both remote and local rows are same.", 2);
                        } else if (conflict_mode == CONFLICT_MODE.KEEP_REMOTE) {
                            c22.D2(str, contentValues, 5);
                        }
                    }
                }
            }
        }
    }

    public d6.w h(SAFImportModel sAFImportModel) {
        File q10 = x3.q(com.cv.lufick.common.helper.c.d());
        File file = new File(q10, ".images");
        File file2 = new File(q10, ".originals");
        x1.a(q10);
        k(q10, sAFImportModel, file, file2);
        if (q10.exists() && q10.listFiles() != null && q10.listFiles().length != 0) {
            return g(sAFImportModel.activity, file2, file, new d6.a().a());
        }
        throw new DSException("No documents found.", false);
    }

    public synchronized void j(CONFLICT_MODE conflict_mode, Map<String, c> map) {
        this.f13103b = 0;
        r2.j("Offline Sync: starting table sync", 3);
        p("search_history", "search_text", conflict_mode, false, null);
        p("passport_photo_dimension", "photo_id", conflict_mode, false, null);
        p("category_table", "category_id", conflict_mode, true, null);
        p("category_items_table", "category_item_id", conflict_mode, false, null);
        p("bucket", "bucket_id", conflict_mode, true, null);
        p(BoxFolder.TYPE, "folder_id", conflict_mode, true, map);
        p("image_items", "image_id", conflict_mode, true, map);
        r2.j("Offline Sync: table sync completed", 3);
    }

    public void n() {
        try {
            n6.d dVar = this.f13102a;
            if (dVar != null) {
                dVar.f();
            }
        } catch (Throwable unused) {
        }
    }

    public d6.w o(SAFImportModel sAFImportModel, CONFLICT_MODE conflict_mode) {
        File file;
        r2.j("Offline Sync: Start", 2);
        File q10 = x3.q(com.cv.lufick.common.helper.c.d());
        new HashSet();
        d6.w wVar = new d6.w();
        try {
            x1.a(q10);
            if (sAFImportModel.isZipFileImport && sAFImportModel.pickerData.f13790a != null) {
                file = m(q10, sAFImportModel);
                wVar.f41355d.setExtraMsg("Source : " + sAFImportModel.pickerData.f13790a.getPath());
                wVar.f41355d.setTotalSize(w4.e0(sAFImportModel.pickerData.f13790a, null));
                wVar.f41355d.setFileName(w4.b0(sAFImportModel.activity, sAFImportModel.pickerData.f13790a));
            } else {
                com.cv.lufick.common.model.b0 b0Var = sAFImportModel.pickerData;
                if (b0Var.f13790a != null) {
                    file = l(q10, sAFImportModel);
                    wVar.f41355d.setExtraMsg("Source : " + sAFImportModel.pickerData.f13790a.getPath());
                    wVar.f41355d.setFileName(w4.b0(sAFImportModel.activity, sAFImportModel.pickerData.f13790a));
                } else {
                    file = b0Var.f13791b;
                    if (file != null) {
                        wVar.f41355d.setExtraMsg("Source : " + sAFImportModel.pickerData.f13791b.getPath());
                        wVar.f41355d.setFileName(sAFImportModel.pickerData.f13791b.getName());
                    } else {
                        file = null;
                    }
                }
            }
            c0.k(file);
            File d10 = c0.d(file);
            if (d10.exists() && d10.length() > 0) {
                r2.j("Offline Sync: Restore DB found, start copy and merger data.\n" + d10.getPath(), 2);
                w4.u(d10, com.cv.lufick.common.helper.c.d().getDatabasePath("OFFLINE_SYNC_DB"));
                this.f13102a = new n6.d(com.cv.lufick.common.helper.c.d());
                j(conflict_mode, null);
            } else {
                r2.j("Offline Sync: Restore DB NOT found:\n" + d10.getPath(), 2);
            }
            HashSet<String> d11 = d(file, conflict_mode);
            x1.a(q10);
            n();
            r2.j("Offline Sync: Completed, total import count:" + d11.size(), 2);
            wVar.f41352a = d11.size();
            wVar.f41355d.setFilesCount(d11.size());
            return wVar;
        } catch (Throwable th2) {
            x1.a(q10);
            n();
            throw th2;
        }
    }

    public void q(c1.a aVar) {
        if (aVar != null) {
            if (aVar.i()) {
                if (aVar.m().length != 0) {
                    c1.a d10 = aVar.d(".images");
                    if (d10 != null) {
                        if (d10.d(".originals") != null) {
                            return;
                        }
                        throw new DSException("Invalid backup folder, Please select backup folder.", false);
                    }
                    throw new DSException("Invalid backup folder, Please select backup folder.", false);
                }
                throw new DSException("Invalid backup folder.", false);
            }
            throw new DSException("Selected backup folder is a file", false);
        }
        throw DSException.g(null);
    }
}
