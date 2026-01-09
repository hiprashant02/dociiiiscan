package com.cv.lufick.cloudsystem;

import android.content.ContentValues;
import android.text.TextUtils;
import com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import z5.h;
/* loaded from: classes2.dex */
public abstract class CloudFileSystem {

    /* renamed from: a */
    i f13026a;

    /* renamed from: b */
    HashSet<String> f13027b;

    /* renamed from: c */
    HashSet<String> f13028c;

    /* renamed from: d */
    public HashMap<SYNC_REMOTE_LOC, ArrayList<FSFileModel>> f13029d = new HashMap<>();

    /* loaded from: classes2.dex */
    public enum PROCESS_TYPE {
        UPLOAD("Failed to upload file."),
        DOWNLOAD("Failed to download file."),
        CREATE_LOCK_FILE("Could not create lock file."),
        LIST("Could not list files."),
        GET_FILE_BY_NAME("File not found by name."),
        GET_FILE_BY_ID("File not found by ID."),
        GET_INPUT_STREAM("Could not open file stream."),
        DELETE("Failed to delete file."),
        AUTO_UPLOAD("Auto-upload failed."),
        CREATE_FOLDER("Failed to create folder.");
        
        public String msg;

        PROCESS_TYPE(String str) {
            this.msg = str;
        }
    }

    public CloudFileSystem(i iVar) {
        this.f13026a = iVar;
    }

    public static void b(SType sType, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            com.cv.lufick.common.helper.c.d().f().o(sType.getDisplayName() + "_" + str, str2);
        }
    }

    public static void e(SType sType) {
        SYNC_REMOTE_LOC[] values;
        for (SYNC_REMOTE_LOC sync_remote_loc : SYNC_REMOTE_LOC.values()) {
            com.cv.lufick.common.helper.c.d().f().q(sType.getDisplayName() + "_" + sync_remote_loc.getPath());
        }
    }

    public static boolean l(SType sType, CloudFileSystem cloudFileSystem) {
        boolean z10;
        String displayName = sType.getDisplayName();
        String str = displayName + "_LAST_ERROR_TIME";
        String str2 = displayName + "_TOTAL_ERROR_COUNT";
        u4 f10 = com.cv.lufick.common.helper.c.d().f();
        int f11 = f10.f(str2, 0);
        long h10 = f10.h(str, 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (TimeUnit.MILLISECONDS.toHours(currentTimeMillis - h10) < 24) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (f11 > 3) {
                f10.n(str, 0L);
                f10.l(str2, 0);
                LocalDatabase.I0().n();
                cloudFileSystem.d();
                e(sType);
                return true;
            }
            f10.l(str2, f11 + 1);
            return false;
        }
        f10.n(str, currentTimeMillis);
        f10.l(str2, 1);
        return false;
    }

    public static String r(SType sType, String str) {
        return com.cv.lufick.common.helper.c.d().f().i(sType.getDisplayName() + "_" + str);
    }

    public static /* synthetic */ int s(FSFileModel fSFileModel, FSFileModel fSFileModel2) {
        return Long.compare(fSFileModel2.getModifiedDate(), fSFileModel.getModifiedDate());
    }

    public abstract FSFileModel c(SYNC_REMOTE_LOC sync_remote_loc, String str);

    public void d() {
        this.f13029d.clear();
    }

    public abstract FSFileModel f(SYNC_REMOTE_LOC sync_remote_loc);

    public final void g(List<FSFileModel> list) {
        Collections.sort(list, new h());
        HashMap hashMap = new HashMap();
        Iterator<FSFileModel> it2 = list.iterator();
        while (it2.hasNext()) {
            FSFileModel next = it2.next();
            String docName = next.getDocName();
            if (hashMap.containsKey(docName)) {
                i(next);
                it2.remove();
            } else {
                hashMap.put(docName, next);
            }
        }
    }

    public final void h(FSFileModel fSFileModel, SYNC_REMOTE_LOC sync_remote_loc) {
        i(fSFileModel);
        j(fSFileModel, sync_remote_loc);
    }

    public abstract void i(FSFileModel fSFileModel);

    public final void j(FSFileModel fSFileModel, SYNC_REMOTE_LOC sync_remote_loc) {
        ArrayList<FSFileModel> arrayList = this.f13029d.get(sync_remote_loc);
        if (arrayList != null) {
            Iterator<FSFileModel> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals(it2.next().getDocName(), fSFileModel.getDocName())) {
                    it2.remove();
                    LocalDatabase.I0().u(sync_remote_loc, fSFileModel);
                    return;
                }
            }
        }
    }

    public abstract void k(FSFileModel fSFileModel, File file);

    public final ArrayList<FSFileModel> m(SYNC_REMOTE_LOC sync_remote_loc) {
        ArrayList<FSFileModel> arrayList = this.f13029d.get(sync_remote_loc);
        if (arrayList == null) {
            ArrayList<FSFileModel> t10 = t(sync_remote_loc);
            g(t10);
            this.f13029d.put(sync_remote_loc, t10);
            LocalDatabase.I0().b(sync_remote_loc, t10);
            return t10;
        }
        return arrayList;
    }

    public abstract FSFileModel n(String str);

    public final FSFileModel o(String str, SYNC_REMOTE_LOC sync_remote_loc) {
        Iterator<FSFileModel> it2 = m(sync_remote_loc).iterator();
        while (it2.hasNext()) {
            FSFileModel next = it2.next();
            if (w4.K(str, next.getDocName())) {
                return next;
            }
        }
        return null;
    }

    public HashSet<String> p() {
        u();
        return this.f13028c;
    }

    public HashSet<String> q() {
        u();
        return this.f13027b;
    }

    public abstract ArrayList<FSFileModel> t(SYNC_REMOTE_LOC sync_remote_loc);

    public void u() {
        if (this.f13027b == null || this.f13028c == null) {
            this.f13027b = new HashSet<>();
            this.f13028c = new HashSet<>();
            ArrayList<FSFileModel> m10 = m(SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
            ArrayList<FSFileModel> m11 = m(SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
            ArrayList<FSFileModel> m12 = m(SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(m10);
            arrayList.addAll(m11);
            arrayList.addAll(m12);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                FSFileModel fSFileModel = (FSFileModel) it2.next();
                ContentValues d10 = w2.d(fSFileModel.getDocName(), false);
                if (d10 != null) {
                    String asString = d10.getAsString("folder_id");
                    if (!TextUtils.isEmpty(asString)) {
                        this.f13027b.add(asString);
                    }
                    String asString2 = d10.getAsString("image_id");
                    if (!TextUtils.isEmpty(asString2)) {
                        this.f13028c.add(asString2);
                    }
                } else {
                    ContentValues d11 = w2.d(fSFileModel.getDocName(), true);
                    if (d11 != null) {
                        String asString3 = d11.getAsString("folder_id");
                        if (!TextUtils.isEmpty(asString3)) {
                            this.f13027b.add(asString3);
                        }
                    }
                }
            }
            r2.j("Prepared Folder and File IDs list:folderIDList-" + this.f13027b.size() + "|fileIDList-" + this.f13028c.size(), 3);
        }
    }

    public abstract FSFileModel v(SYNC_REMOTE_LOC sync_remote_loc, String str);
}
