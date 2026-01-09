package com.cv.lufick.cloudsystem.sync;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.work.f;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.FSFileModel;
import com.cv.lufick.common.db.AbstractSyncDatabase;
import com.cv.lufick.common.db.BackUpDatabase;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.d1;
import com.ironsource.b9;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/* compiled from: SyncHandler.java */
/* loaded from: classes2.dex */
public class n0 {

    /* renamed from: a  reason: collision with root package name */
    public CloudFileSystem f13147a;

    /* renamed from: b  reason: collision with root package name */
    private BackUpDatabase f13148b;

    /* renamed from: e  reason: collision with root package name */
    private FSFileModel f13151e;

    /* renamed from: f  reason: collision with root package name */
    private LocalDatabase f13152f;

    /* renamed from: h  reason: collision with root package name */
    CloudSyncWorker f13154h;

    /* renamed from: c  reason: collision with root package name */
    private n6.f f13149c = null;

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<String> f13150d = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<String> f13153g = new ArrayList<>();

    /* renamed from: i  reason: collision with root package name */
    private long f13155i = 0;

    /* renamed from: j  reason: collision with root package name */
    HashSet<Long> f13156j = new HashSet<>();

    /* renamed from: k  reason: collision with root package name */
    private long f13157k = 0;

    /* renamed from: l  reason: collision with root package name */
    ArrayList<d> f13158l = new ArrayList<>();

    /* renamed from: m  reason: collision with root package name */
    ArrayList<d> f13159m = new ArrayList<>();

    /* renamed from: n  reason: collision with root package name */
    ArrayList<d> f13160n = new ArrayList<>();

    /* renamed from: o  reason: collision with root package name */
    ArrayList<d> f13161o = new ArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    ArrayList<d> f13162p = new ArrayList<>();

    public n0(CloudSyncWorker cloudSyncWorker) {
        this.f13154h = cloudSyncWorker;
        this.f13150d.add("new_modification_date");
        this.f13150d.add("update_date");
        this.f13150d.add("verson_count");
        this.f13150d.add("last_used");
        this.f13150d.add("folder_favorite_date");
        this.f13150d.add("folder_trashed_date");
        this.f13150d.add("verson_count");
        this.f13150d.add("cloud_sync");
        this.f13150d.add("image_cloud_sync_date");
        this.f13150d.add("image_trashed_date");
        this.f13150d.add("image_favorite_date");
        this.f13150d.add("new_entry_flag");
        this.f13150d.add("cloud_sync_date");
        this.f13152f = LocalDatabase.I0();
        this.f13153g.add("CvDocScanner");
        this.f13153g.add("sync_lock");
    }

    private void A() {
        if (this.f13147a == null) {
            r2.j("[DELETE_SYNC_LOG] cloudFileSystem == null || remoteBackUpDatabase == null    is null", 2);
            return;
        }
        r2.j("[DELETE_SYNC_LOG] Starting sync delete to remote backup DB. ================================", 2);
        ArrayList<com.cv.lufick.common.model.l> e12 = CVDatabaseHandler.c2().e1(this.f13152f.B0());
        r2.j("[DELETE_SYNC_LOG] Found files to delete in remote:" + e12.size(), 2);
        ArrayList<String> arrayList = new ArrayList<>();
        BackUpDatabase backUpDatabase = this.f13148b;
        if (backUpDatabase != null) {
            arrayList = backUpDatabase.d();
        }
        int size = e12.size();
        int i10 = 1;
        for (com.cv.lufick.common.model.l lVar : e12) {
            if (!TextUtils.isEmpty(lVar.f())) {
                g();
                if (TextUtils.equals(lVar.f(), "image_items")) {
                    r0.e(this.f13147a, lVar, SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
                    r0.e(this.f13147a, lVar, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
                } else if (TextUtils.equals(lVar.f(), BoxFolder.TYPE)) {
                    r0.e(this.f13147a, lVar, SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
                }
                if (this.f13148b != null && arrayList.contains(lVar.f())) {
                    r0.g(this.f13148b, lVar);
                }
                this.f13156j.add(Long.valueOf(lVar.b()));
                w(i10, size, false, q3.e(R.string.delete_in_progress));
                i10++;
            }
        }
    }

    private void B() {
        if (this.f13147a != null && this.f13148b != null) {
            r2.j("[DELETE_SYNC_LOG] Starting sync delete to current local DB. ==============================", 2);
            if (!this.f13148b.k("delete_table_new")) {
                r2.j("Delete table not found in remote DB, Skip delete.", 2);
                return;
            }
            boolean l10 = r0.l();
            ArrayList<String> B1 = CVDatabaseHandler.c2().B1();
            ArrayList<com.cv.lufick.common.model.l> c10 = this.f13148b.c(this.f13152f.B0());
            r2.j("[DELETE_SYNC_LOG] Found files to delete in local:" + c10.size(), 2);
            for (com.cv.lufick.common.model.l lVar : c10) {
                if (!TextUtils.isEmpty(lVar.f())) {
                    if (l10) {
                        if (TextUtils.equals(lVar.f(), "image_items")) {
                            r0.d(lVar, SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
                            r0.d(lVar, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
                        } else if (TextUtils.equals(lVar.f(), BoxFolder.TYPE)) {
                            r0.d(lVar, SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
                        }
                        if (B1.contains(lVar.f())) {
                            r0.f(CVDatabaseHandler.c2(), lVar);
                        }
                    }
                    r0.z(lVar);
                    this.f13152f.b1(lVar.b());
                }
            }
            int k22 = CVDatabaseHandler.c2().k2("delete_table_new");
            if (k22 > 5050) {
                CVDatabaseHandler.c2().A2(k22 - 5000);
            }
            this.f13152f.s1();
            return;
        }
        r2.j("[DELETE_SYNC_LOG] cloudFileSystem == null || remoteBackUpDatabase == null is null", 2);
    }

    private void C(CONFLICT_MODE conflict_mode) {
        if (this.f13147a == null) {
            return;
        }
        this.f13158l.clear();
        this.f13159m.clear();
        this.f13160n.clear();
        this.f13161o.clear();
        this.f13162p.clear();
        r2.j("Starting download new remote files.", 3);
        o(x3.g(com.cv.lufick.common.helper.c.d()), SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
        o(x3.v(com.cv.lufick.common.helper.c.d()), SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
        o(x3.o(com.cv.lufick.common.helper.c.d()), SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
        for (com.cv.lufick.common.model.p pVar : CVDatabaseHandler.c2().x1()) {
            File M = pVar.M();
            File O = pVar.O();
            m(pVar, M, conflict_mode, SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
            m(pVar, O, conflict_mode, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
        }
        for (com.cv.lufick.common.model.q qVar : CVDatabaseHandler.c2().k1()) {
            File h10 = qVar.h(com.cv.lufick.common.helper.c.d());
            if (h10 != null && h10.exists()) {
                if (h10.length() > 524288000) {
                    CVDatabaseHandler.c2().S2(qVar.A());
                } else {
                    n(qVar, h10, conflict_mode, SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
                }
            }
        }
        int size = this.f13159m.size() + this.f13160n.size();
        r2.j("Sync: Total files to download:" + size, 2);
        Iterator<d> it2 = this.f13159m.iterator();
        int i10 = 1;
        while (it2.hasNext()) {
            w(i10, size, false, q3.e(R.string.download_in_progress));
            e(it2.next());
            i10++;
        }
        Iterator<d> it3 = this.f13160n.iterator();
        while (it3.hasNext()) {
            w(i10, size, false, q3.e(R.string.download_in_progress));
            e(it3.next());
            i10++;
        }
        int size2 = this.f13161o.size() + this.f13162p.size();
        r2.j("Sync: Total files to upload:" + size2, 2);
        Iterator<d> it4 = this.f13161o.iterator();
        int i11 = 1;
        while (it4.hasNext()) {
            w(i11, size2, false, q3.e(R.string.upload_in_progress));
            f(it4.next());
            i11++;
        }
        Iterator<d> it5 = this.f13162p.iterator();
        while (it5.hasNext()) {
            w(i11, size2, false, q3.e(R.string.upload_in_progress));
            f(it5.next());
            i11++;
        }
        if (this.f13158l.size() <= 0) {
            r2.j("File sync completed", 3);
            return;
        }
        r2.j("conflict file total size:" + this.f13158l.size(), 1);
        d(this.f13158l);
        throw new DSException.SyncConflictResolutionNeeded();
    }

    private void E(String str, String str2, String str3, CONFLICT_MODE conflict_mode, boolean z10) {
        boolean z11;
        String str4 = str2;
        r0.G();
        int i10 = 2;
        r2.j("Sync started with table: " + str + " | CONFLICT_MODE:" + conflict_mode, 2);
        CVDatabaseHandler c22 = CVDatabaseHandler.c2();
        ArrayList<ContentValues> p10 = p(str);
        int i11 = 0;
        while (i11 < p10.size()) {
            ContentValues contentValues = p10.get(i11);
            if (contentValues.size() != 0) {
                r0.H("ROW START");
                String asString = contentValues.getAsString(str4);
                if (!TextUtils.isEmpty(asString)) {
                    ContentValues e22 = c22.e2(str, str4, asString);
                    if (e22 != null && e22.size() != 0) {
                        r2.j("Sync: Remote record already present to local", 3);
                        if (!z10) {
                            r2.j("Sync: update data not supported, Only add,delete. Ignore conflict resolve, Table:" + str, 3);
                        } else if (e22.equals(contentValues)) {
                            r2.j("Sync: [Equal-TRUE] There is not conflict. both remote and local rows are same.", i10);
                        } else {
                            r2.j("Sync: conflict resolve by - " + conflict_mode, 3);
                            n6.f fVar = this.f13149c;
                            ContentValues d10 = fVar != null ? fVar.d(str, str4, asString, str3) : null;
                            if (d10 != null && d10.size() != 0) {
                                r2.j("Sync: Snapshot found, Resolve conflict by cell values.", i10);
                                Set<String> keySet = e22.keySet();
                                ContentValues contentValues2 = new ContentValues();
                                Iterator<String> it2 = keySet.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z11 = false;
                                        break;
                                    }
                                    String next = it2.next();
                                    String asString2 = e22.getAsString(next);
                                    String asString3 = d10.getAsString(next);
                                    String asString4 = contentValues.getAsString(next);
                                    if (!contentValues.containsKey(next)) {
                                        contentValues2.put(next, asString2);
                                    } else if (r0.j(asString2, asString4)) {
                                        contentValues2.put(next, asString2);
                                    } else if (r0.j(asString3, asString4)) {
                                        contentValues2.put(next, asString2);
                                    } else if (r0.j(asString3, asString2)) {
                                        contentValues2.put(next, asString4);
                                    } else if (conflict_mode == CONFLICT_MODE.KEEP_REMOTE) {
                                        contentValues2.put(next, asString4);
                                    } else if (conflict_mode == CONFLICT_MODE.KEEP_LOCAL) {
                                        contentValues2.put(next, asString2);
                                    } else if (!this.f13150d.contains(next)) {
                                        i10 = 2;
                                        r2.j("Sync: conflict found, column:" + next + "|localValue:" + asString2 + "|remoteValue:" + asString4, 2);
                                        z11 = true;
                                        break;
                                    } else {
                                        i10 = 2;
                                        contentValues2.put(next, asString2);
                                    }
                                    i10 = 2;
                                }
                                if (z11) {
                                    c(e22, contentValues, str3);
                                } else {
                                    r2.j("Sync: conflict resolved, Inserting merged data into local", i10);
                                    c22.D2(str, contentValues2, 5);
                                    this.f13149c.n(str, contentValues, 5);
                                }
                                i10 = 2;
                            } else {
                                r2.j("\n\n[Sync: LocalContentValues - " + e22.toString() + b9.i.f23668e, 2);
                                r2.j("\n\n[Sync: RemoteContentValues - " + contentValues.toString() + b9.i.f23668e, 2);
                                r2.j("Sync: Resolve conflict with priority, Snapshot data not found, Keeping local changes for this conflict", 2);
                                i10 = 2;
                            }
                        }
                    } else {
                        c22.D2(str, contentValues, 5);
                        n6.f fVar2 = this.f13149c;
                        if (fVar2 != null) {
                            fVar2.n(str, contentValues, 5);
                        }
                        if (TextUtils.equals(str, "image_items") || r0.C(str, contentValues)) {
                            this.f13152f.c(str, asString, H(str, contentValues));
                        }
                        this.f13152f.k1(str, contentValues);
                        i10 = 2;
                        r2.j("Sync: New remote row found, Inserted into local DB and snapshot db", 2);
                    }
                }
            }
            i11++;
            str4 = str2;
        }
    }

    private void F(File file, boolean z10) {
        ContentValues c10 = w2.c(file, z10);
        if (c10 != null) {
            if (z10) {
                CVDatabaseHandler.c2().T2(c10.getAsLong("folder_id").longValue());
                return;
            }
            CVDatabaseHandler.c2().e3(c10.getAsLong("image_id").longValue());
        }
    }

    private boolean H(String str, ContentValues contentValues) {
        try {
            if (TextUtils.equals(str, "image_items")) {
                return r0.R(this.f13147a, contentValues);
            }
            if (TextUtils.equals(str, BoxFolder.TYPE)) {
                return r0.S(this.f13147a, contentValues);
            }
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return true;
        }
    }

    private void b(String str) {
        if (r0.B()) {
            return;
        }
        com.cv.lufick.common.helper.c.d().f().k("ASK_CONFLICT_RESOLUTION", true);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        com.cv.lufick.common.helper.c.d().f().o("CONFLICT_RESOLUTION_MSG", str);
    }

    private void c(ContentValues contentValues, ContentValues contentValues2, String str) {
        if (r0.B()) {
            return;
        }
        r2.j("Sync: Conflict data,local:\n" + contentValues.toString() + "\n|remote:" + contentValues2.toString(), 2);
        String str2 = null;
        try {
            String asString = contentValues.getAsString(str);
            String asString2 = contentValues2.getAsString(str);
            if (!TextUtils.isEmpty(asString) && !TextUtils.isEmpty(asString2)) {
                str2 = "Local modification time : " + DateFormat.getLongDateFormat(com.cv.lufick.common.helper.c.d()).format(new Date(Long.parseLong(asString))) + "\n\nRemote modification time : " + DateFormat.getLongDateFormat(com.cv.lufick.common.helper.c.d()).format(new Date(Long.parseLong(asString2)));
                r2.j("Sync: CONFLICT_RESOLUTION_MSG:" + str2, 2);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        b(str2);
    }

    private void d(ArrayList<d> arrayList) {
        String str;
        File file = arrayList.get(0).f13107a;
        FSFileModel fSFileModel = arrayList.get(0).f13108b;
        String str2 = null;
        try {
            String valueOf = String.valueOf(file.lastModified());
            String valueOf2 = String.valueOf(fSFileModel.getModifiedDate());
            if (!TextUtils.isEmpty(valueOf) && !TextUtils.isEmpty(valueOf2)) {
                str2 = "Local modification time : " + DateFormat.getLongDateFormat(com.cv.lufick.common.helper.c.d()).format(new Date(Long.parseLong(valueOf))) + "\n\nRemote modification time : " + DateFormat.getLongDateFormat(com.cv.lufick.common.helper.c.d()).format(new Date(Long.parseLong(valueOf2)));
            }
            str = str2 + "\n\n\n\nLocal file size:" + file.length() + "\n\n Remote file size:" + fSFileModel.getFileSize();
        } catch (Exception e10) {
            o6.a.h(e10);
            str = str2;
        }
        r2.j("Sync: Conflict file found,msg:\n" + str, 1);
        b(str);
    }

    private void e(d dVar) {
        g();
        if (dVar.f13108b == null) {
            return;
        }
        File file = dVar.f13107a;
        if (file.exists() && dVar.f13108b.getFileSize() == file.length()) {
            r2.j("File already exist, skip download", 3);
            F(file, dVar.a());
            v(dVar, file);
            return;
        }
        r2.j("downloading remote file:" + file.getName() + "|size:" + dVar.f13108b.getFileSize() + "|location:" + dVar.f13109c.name(), 2);
        this.f13147a.k(dVar.f13108b, file);
        a(dVar.f13108b, dVar.f13109c);
        this.f13152f.f1(file.getName(), dVar.f13109c.getLocalSyncTableType(), dVar.f13107a.length());
        F(file, dVar.a());
        v(dVar, file);
    }

    private void f(d dVar) {
        g();
        ArrayList<FSFileModel> m10 = this.f13147a.m(dVar.f13109c);
        File file = dVar.f13107a;
        String name = file.getName();
        Iterator<FSFileModel> it2 = m10.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            FSFileModel next = it2.next();
            if (w4.K(name, next.getDocName()) && file.length() == next.getFileSize()) {
                z10 = false;
            }
        }
        if (z10 && file.exists() && file.length() > 0) {
            if (file.length() > 524288000) {
                return;
            }
            r2.j("Sync: Uploading, Location:" + dVar.f13109c.name() + "|fileName:" + name, 2);
            FSFileModel v10 = this.f13147a.v(dVar.f13109c, file.getPath());
            a(v10, dVar.f13109c);
            r0.i(v10);
            this.f13152f.f1(file.getName(), dVar.f13109c.getLocalSyncTableType(), v10.getFileSize());
            this.f13155i = this.f13155i + v10.getFileSize();
        } else {
            r2.j("Sync: Skip uploading, Found remote file, Location:" + dVar.f13109c.name() + "|fileName:" + name, 2);
        }
        F(file, dVar.f13110d);
    }

    private void h() {
        Iterator<Long> it2 = this.f13156j.iterator();
        while (it2.hasNext()) {
            Long next = it2.next();
            if (next != null) {
                this.f13152f.b1(next.longValue());
            }
        }
    }

    private void i(File file) {
        n6.f fVar = this.f13149c;
        if (fVar != null) {
            fVar.flushChanges();
        }
        if (file.exists()) {
            r2.j("Sync: creating local current DB snapshot.", 2);
            File databasePath = com.cv.lufick.common.helper.c.d().getDatabasePath("SnapshotDB");
            w4.u(file, databasePath);
            r0.h(file);
            r2.j("Sync: copied local current DB to snapshot DB: exist-" + databasePath.exists(), 2);
        }
    }

    private boolean j() {
        try {
            FSFileModel q10 = q();
            if (q10 == null || !TextUtils.equals(b.b(q10).a(), r0.p("LAST_SYNC_REMOTE_DATE_SIZE"))) {
                return true;
            }
            CVDatabaseHandler.c2().flushChanges();
            if (!TextUtils.equals(b.c(com.cv.lufick.common.helper.c.d().getDatabasePath("CvDocScanner")).a(), r0.p("LAST_SYNC_LOCAL_DATE_SIZE"))) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return true;
        }
    }

    private File k() {
        x(q3.e(R.string.getting_remote_info));
        FSFileModel q10 = q();
        if (q10 != null) {
            r2.j("Sync: start downloadDBFile", 2);
            File databasePath = com.cv.lufick.common.helper.c.d().getDatabasePath("BackupDb");
            this.f13147a.k(q10, databasePath);
            a(q10, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
            r2.j("Sync: downloadDBFile completed", 2);
            return databasePath;
        }
        r2.j("Sync: downloadDBFile not found at remote", 2);
        return null;
    }

    private void l() {
        int f10 = com.cv.lufick.common.helper.c.d().f().f("SYNC_COUNT", 0);
        if (f10 <= 0) {
            this.f13147a.f13029d.clear();
            this.f13147a.m(SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
            this.f13147a.m(SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
            this.f13147a.m(SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
            f10 = 25;
        }
        com.cv.lufick.common.helper.c.d().f().l("SYNC_COUNT", f10 - 1);
    }

    private void m(com.cv.lufick.common.model.p pVar, File file, CONFLICT_MODE conflict_mode, SYNC_REMOTE_LOC sync_remote_loc) {
        boolean z10;
        if (file.exists() && file.length() > 0) {
            ArrayList<FSFileModel> m10 = this.f13147a.m(sync_remote_loc);
            String name = file.getName();
            Iterator<FSFileModel> it2 = m10.iterator();
            while (true) {
                if (it2.hasNext()) {
                    FSFileModel next = it2.next();
                    if (w4.K(name, next.getDocName())) {
                        z10 = true;
                        if (file.length() == next.getFileSize()) {
                            if (!pVar.X()) {
                                CVDatabaseHandler.c2().e3(pVar.B());
                            }
                        } else {
                            String C0 = this.f13152f.C0(name, sync_remote_loc.getLocalSyncTableType());
                            if (!TextUtils.isEmpty(C0)) {
                                r2.j("File sync snapshot value found, starting conflict resolve.", 1);
                                if (TextUtils.equals(C0, String.valueOf(next.getFileSize()))) {
                                    this.f13162p.add(new d(file, sync_remote_loc));
                                    r2.j("File sync local changes found, adding to conflictFilesUploadList", 3);
                                } else if (TextUtils.equals(C0, String.valueOf(file.length()))) {
                                    this.f13160n.add(new d(file, next, sync_remote_loc));
                                    r2.j("File sync remote changes found, adding to conflictFilesDownloadList", 3);
                                } else {
                                    r2.j("File sync: resolving conflict by mode:" + conflict_mode.name(), 3);
                                    if (conflict_mode == CONFLICT_MODE.KEEP_REMOTE) {
                                        this.f13160n.add(new d(file, next, sync_remote_loc));
                                    } else if (conflict_mode == CONFLICT_MODE.KEEP_LOCAL) {
                                        this.f13162p.add(new d(file, sync_remote_loc));
                                    } else {
                                        this.f13158l.add(new d(file, next, sync_remote_loc));
                                        r2.j("File sync: conflict found, need user input:\nlocalFile:" + file.getPath() + "\n|local_size:" + file.length() + "\n|remoteFile:" + next.toString() + "\n|conflictMode" + conflict_mode.name(), 1);
                                    }
                                }
                            } else {
                                r2.j("File sync snapshot value not found, try to upload all file with check", 1);
                                this.f13162p.add(new d(file, sync_remote_loc));
                            }
                        }
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                this.f13161o.add(new d(file, sync_remote_loc));
            }
        }
    }

    private void n(com.cv.lufick.common.model.q qVar, File file, CONFLICT_MODE conflict_mode, SYNC_REMOTE_LOC sync_remote_loc) {
        boolean z10;
        if (file.exists() && file.length() > 0) {
            ArrayList<FSFileModel> m10 = this.f13147a.m(sync_remote_loc);
            String name = file.getName();
            Iterator<FSFileModel> it2 = m10.iterator();
            while (true) {
                if (it2.hasNext()) {
                    FSFileModel next = it2.next();
                    if (w4.K(name, next.getDocName())) {
                        if (file.length() == next.getFileSize()) {
                            if (!qVar.J()) {
                                CVDatabaseHandler.c2().T2(qVar.A());
                            }
                        } else {
                            String C0 = this.f13152f.C0(name, sync_remote_loc.getLocalSyncTableType());
                            if (!TextUtils.isEmpty(C0)) {
                                r2.j("File sync snapshot value found, starting conflict resolve.", 1);
                                if (TextUtils.equals(C0, String.valueOf(next.getFileSize()))) {
                                    this.f13162p.add(new d(file, sync_remote_loc).b(true));
                                    r2.j("File sync local changes found, adding to conflictFilesUploadList", 3);
                                } else if (TextUtils.equals(C0, String.valueOf(file.length()))) {
                                    this.f13160n.add(new d(file, next, sync_remote_loc).b(true));
                                    r2.j("File sync remote changes found, adding to conflictFilesDownloadList", 3);
                                } else {
                                    r2.j("File sync: resolving conflict by mode:" + conflict_mode.name(), 3);
                                    if (conflict_mode == CONFLICT_MODE.KEEP_REMOTE) {
                                        this.f13160n.add(new d(file, next, sync_remote_loc).b(true));
                                    } else if (conflict_mode == CONFLICT_MODE.KEEP_LOCAL) {
                                        this.f13162p.add(new d(file, sync_remote_loc).b(true));
                                    } else {
                                        this.f13158l.add(new d(file, next, sync_remote_loc).b(true));
                                        r2.j("File sync: conflict found, need user input:\nlocalFile:" + file.getPath() + "\n|local_size:" + file.length() + "\n|remoteFile:" + next.toString() + "\n|conflictMode" + conflict_mode.name(), 1);
                                    }
                                }
                            } else {
                                r2.j("File sync snapshot value not found, try to upload all file with check", 1);
                                this.f13162p.add(new d(file, sync_remote_loc).b(true));
                            }
                        }
                        z10 = true;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                this.f13161o.add(new d(file, sync_remote_loc).b(true));
            }
        }
    }

    private void o(File file, SYNC_REMOTE_LOC sync_remote_loc) {
        Iterator<FSFileModel> it2 = this.f13147a.m(sync_remote_loc).iterator();
        while (it2.hasNext()) {
            FSFileModel next = it2.next();
            if (!TextUtils.isEmpty(next.getDocName())) {
                this.f13155i += next.getFileSize();
                if (!this.f13153g.contains(next.getDocName())) {
                    File file2 = new File(file, next.getDocName());
                    if (!file2.exists()) {
                        this.f13159m.add(new d(file2, next, sync_remote_loc));
                    }
                }
            }
        }
    }

    private ArrayList<ContentValues> p(String str) {
        ArrayList<ContentValues> arrayList = new ArrayList<>();
        try {
            ArrayList<String> K1 = CVDatabaseHandler.c2().K1(str);
            if (K1.size() == 0) {
                return arrayList;
            }
            if (this.f13148b.f(str).size() == 0) {
                r2.j("No table exist in remote DB, skip sync,table:" + str, 2);
                return arrayList;
            }
            Cursor query = this.f13148b.getWritableDatabase().query(str, null, null, null, null, null, null);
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

    private FSFileModel q() {
        Iterator<FSFileModel> it2 = this.f13147a.m(SYNC_REMOTE_LOC.RESULT_IMG_LOCATION).iterator();
        while (it2.hasNext()) {
            FSFileModel next = it2.next();
            if (w4.K(next.getDocName(), "CvDocScanner")) {
                return next;
            }
        }
        return null;
    }

    private boolean r() {
        if (this.f13151e == null) {
            this.f13151e = this.f13147a.o("sync_lock", SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
        }
        if (this.f13151e == null) {
            return false;
        }
        if (System.currentTimeMillis() - this.f13157k > 1000) {
            this.f13151e = this.f13147a.n(this.f13151e.getDocID());
            this.f13157k = System.currentTimeMillis();
        }
        long h10 = com.cv.lufick.common.helper.c.d().f().h("LOCK_FILE_MODIFIED_DATE", 0L);
        FSFileModel fSFileModel = this.f13151e;
        if (fSFileModel == null || h10 <= 0 || fSFileModel.getModifiedDate() <= 0 || h10 != this.f13151e.getModifiedDate()) {
            return false;
        }
        return true;
    }

    private boolean s() {
        try {
            FSFileModel q10 = q();
            if (q10 == null) {
                return true;
            }
            if (!TextUtils.equals(b.b(q10).a(), r0.p("LAST_SYNC_REMOTE_DATE_SIZE"))) {
                return true;
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return true;
        }
    }

    private static void v(d dVar, File file) {
        String str;
        String str2;
        try {
            ContentValues c10 = w2.c(file, dVar.a());
            if (c10 == null) {
                return;
            }
            if (dVar.a()) {
                str = "folder_id";
            } else {
                str = "image_id";
            }
            String asString = c10.getAsString(str);
            if (dVar.a()) {
                str2 = BoxFolder.TYPE;
            } else {
                str2 = "image_items";
            }
            LocalDatabase.I0().m1(str2, asString);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void z() {
        if (this.f13149c != null && this.f13148b != null && r0.r() > 1 && !this.f13148b.k("delete_table_new")) {
            r0.L(true);
            r0.M();
            to.c.d().p(new d1());
        }
    }

    public void D() {
        r0.K();
        r0.I(false);
        x(q3.e(R.string.message_preparing));
        l();
        if (com.cv.lufick.common.helper.e0.m() >= 200.0d) {
            r2.j("Sync: Start", 3);
            com.cv.lufick.common.helper.c.d().f().k("ASK_CONFLICT_RESOLUTION", false);
            this.f13147a.f13029d = LocalDatabase.I0().c0();
            if (!r()) {
                this.f13147a.f13029d.clear();
                r2.j("Creating lock file", 3);
                CloudFileSystem cloudFileSystem = this.f13147a;
                SYNC_REMOTE_LOC sync_remote_loc = SYNC_REMOTE_LOC.RESULT_IMG_LOCATION;
                FSFileModel f10 = cloudFileSystem.f(sync_remote_loc);
                this.f13151e = f10;
                a(f10, sync_remote_loc);
                com.cv.lufick.common.helper.c.d().f().n("LOCK_FILE_MODIFIED_DATE", this.f13151e.getModifiedDate());
            }
            if (j()) {
                if (s()) {
                    r2.j("Sync: Remote DB changes found, starting db sync", 2);
                    File k10 = k();
                    if (k10 != null && k10.exists()) {
                        r2.j("Sync: Remote DB found:", 2);
                        this.f13148b = new BackUpDatabase(com.cv.lufick.common.helper.c.d());
                        if (n6.f.q()) {
                            this.f13149c = new n6.f(com.cv.lufick.common.helper.c.d());
                            r2.j("Sync: Remote Snapshot DB found", 2);
                        } else {
                            r2.j("Sync: Remote Snapshot DB not found", 2);
                        }
                        A();
                        B();
                        t();
                    } else {
                        r2.j("Sync: Remote DB not found", 2);
                    }
                } else {
                    A();
                    r2.j("Sync: Remote DB download skipped, starting upload", 2);
                }
                G();
            }
            this.f13155i = 0L;
            C(r0.m());
            r0.Q(this.f13155i);
            com.cv.lufick.common.helper.c.d().f().o("CURRENT_SYNC_CONFLICT_MODE", CONFLICT_MODE.UNDEFINED.name());
            this.f13152f.r();
            r0.P();
            r0.I(true);
            r0.J("COMPLETE");
            z();
            y(1);
            r2.j("Sync: completed", 2);
            return;
        }
        throw new DSException("Insufficient space, Please clear your storage and try again.", false);
    }

    public void G() {
        if (this.f13147a == null) {
            return;
        }
        if (r0.B()) {
            r2.j("Sync: CONFLICT RESOLUTION NEEDED, skip upload DB File", 2);
            return;
        }
        g();
        x(q3.e(R.string.uploading_local_info));
        CVDatabaseHandler.c2().flushChanges();
        File databasePath = com.cv.lufick.common.helper.c.d().getDatabasePath("CvDocScanner");
        r2.j("Sync: uploading DB file:" + databasePath.getPath(), 2);
        if (databasePath.exists()) {
            if (r()) {
                g();
                b c10 = b.c(databasePath);
                CloudFileSystem cloudFileSystem = this.f13147a;
                SYNC_REMOTE_LOC sync_remote_loc = SYNC_REMOTE_LOC.RESULT_IMG_LOCATION;
                FSFileModel v10 = cloudFileSystem.v(sync_remote_loc, databasePath.getPath());
                a(v10, sync_remote_loc);
                String fromBundle = v10.getFromBundle(FSFileModel.UPLOAD_TEMP_FILE_KEY);
                if (!TextUtils.isEmpty(fromBundle) && new File(fromBundle).exists()) {
                    i(new File(fromBundle));
                    r0.N("LAST_SYNC_LOCAL_DATE_SIZE", c10);
                    r0.N("LAST_SYNC_REMOTE_DATE_SIZE", b.b(v10));
                    h();
                    return;
                }
                throw new DSException("Failed to create file", new RuntimeException("Failed to create snapshot db file."), true);
            }
            throw new DSException.RemoteDBModifiedBYOtherClient();
        }
    }

    void a(FSFileModel fSFileModel, SYNC_REMOTE_LOC sync_remote_loc) {
        ArrayList<FSFileModel> m10 = this.f13147a.m(sync_remote_loc);
        Iterator<FSFileModel> it2 = m10.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FSFileModel next = it2.next();
            if (TextUtils.equals(next.getDocName(), fSFileModel.getDocName())) {
                it2.remove();
                LocalDatabase.I0().u(sync_remote_loc, next);
                break;
            }
        }
        m10.add(fSFileModel);
        LocalDatabase.I0().k(sync_remote_loc, fSFileModel);
    }

    public void g() {
        if (!this.f13154h.isStopped()) {
            return;
        }
        throw new DSException.WorkerStoppedException();
    }

    public synchronized void t() {
        r2.j("Sync: starting table sync", 2);
        E("search_history", "search_text", "new_modification_date", r0.m(), false);
        E("passport_photo_dimension", "photo_id", "new_modification_date", r0.m(), false);
        E("category_table", "category_id", "new_modification_date", r0.m(), true);
        E("category_items_table", "category_item_id", "new_modification_date", r0.m(), false);
        E("bucket", "bucket_id", "new_modification_date", r0.m(), true);
        E(BoxFolder.TYPE, "folder_id", "new_modification_date", r0.m(), true);
        E("image_items", "image_id", "new_modification_date", r0.m(), true);
        if (r0.B()) {
            throw new DSException.SyncConflictResolutionNeeded();
        }
    }

    public void u() {
        BackUpDatabase backUpDatabase = this.f13148b;
        if (backUpDatabase != null) {
            backUpDatabase.close();
        }
        n6.f fVar = this.f13149c;
        if (fVar != null) {
            fVar.close();
        }
        LocalDatabase localDatabase = this.f13152f;
        if (localDatabase != null) {
            localDatabase.close();
        }
    }

    public void w(int i10, int i11, boolean z10, String str) {
        f6.b bVar;
        CloudSyncWorker cloudSyncWorker = this.f13154h;
        if (cloudSyncWorker != null && (bVar = cloudSyncWorker.f13078a) != null) {
            bVar.g(i10, i11, z10, str);
        }
        if (this.f13154h != null) {
            this.f13154h.setProgressAsync(new f.a().f("SYNC_PROGRES", i10).f("SYNC_PROGRESS_MAX", i11).e("SYNC_PROGRESS_INDETERMINANT", z10).h("SYNC_PROGRESS_MSG", str).a());
        }
    }

    public void x(String str) {
        f6.b bVar;
        CloudSyncWorker cloudSyncWorker = this.f13154h;
        if (cloudSyncWorker != null && (bVar = cloudSyncWorker.f13078a) != null) {
            bVar.g(0, 0, true, str);
        }
        if (this.f13154h != null) {
            this.f13154h.setProgressAsync(new f.a().f("SYNC_PROGRES", 0).f("SYNC_PROGRESS_MAX", 0).e("SYNC_PROGRESS_INDETERMINANT", true).h("SYNC_PROGRESS_MSG", str).a());
        }
    }

    public void y(int i10) {
        if (this.f13154h != null) {
            this.f13154h.setProgressAsync(new f.a().f("CLOUD_SYNC_STATUS", i10).a());
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }
}
