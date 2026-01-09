package com.cv.lufick.common.helper;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.p;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import java.util.Iterator;
/* compiled from: CommonCloudHelper.java */
/* loaded from: classes2.dex */
public class d0 {
    public static com.cv.lufick.common.model.i a(boolean z10) {
        com.cv.lufick.common.model.i iVar;
        Iterator<com.cv.lufick.common.model.i> it2 = CVDatabaseHandler.c2().a1().iterator();
        while (true) {
            if (it2.hasNext()) {
                iVar = it2.next();
                if (w4.L(c.d().f().i("DEFAULT_ACCOUNT"), iVar.e())) {
                    break;
                }
            } else {
                iVar = null;
                break;
            }
        }
        if (iVar == null && z10) {
            throw new DSException("No cloud storage found to sync.", true);
        }
        return iVar;
    }

    public static boolean b() {
        return c.d().f().d("AUTO_ALL_TYPE_FOLDER_DATA_CLOUD_SYNC", false);
    }

    public static boolean c() {
        return c.d().f().d("AUTO_FOLDER_DATA_CLOUD_SYNC", false);
    }

    public static boolean d() {
        return c.d().f().d("AUTO_FOLDER_DATA_CLOUD_SYNC_ON_RENAME", true);
    }

    public static void e() {
        try {
            WorkManager.h(c.d()).f("MANUAL_CLOUD_UPLOAD_WORKER_ID", ExistingWorkPolicy.KEEP, new p.a(c.f13338o).b());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
