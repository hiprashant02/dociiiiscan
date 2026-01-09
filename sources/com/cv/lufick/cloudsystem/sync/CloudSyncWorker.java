package com.cv.lufick.cloudsystem.sync;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.SType;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class CloudSyncWorker extends Worker {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f13076b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static boolean f13077c = false;

    /* renamed from: a  reason: collision with root package name */
    f6.b f13078a;

    public CloudSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static com.cv.lufick.common.model.i a() {
        com.cv.lufick.common.model.i iVar;
        Iterator<com.cv.lufick.common.model.i> it2 = CVDatabaseHandler.c2().a1().iterator();
        while (true) {
            if (it2.hasNext()) {
                iVar = it2.next();
                if (w4.L(com.cv.lufick.common.helper.c.d().f().i("DEFAULT_ACCOUNT"), iVar.e())) {
                    break;
                }
            } else {
                iVar = null;
                break;
            }
        }
        if (iVar != null) {
            return iVar;
        }
        throw new DSException("No cloud storage found to sync.", true);
    }

    private static SType b(CloudFileSystem cloudFileSystem) {
        if (cloudFileSystem instanceof c6.a) {
            return SType.DROP_BOX;
        }
        if (cloudFileSystem instanceof g6.c) {
            return SType.ONE_DRIVE;
        }
        if (cloudFileSystem instanceof a6.a) {
            return SType.BOX_DRIVE;
        }
        return SType.GOOGLE_DRIVE;
    }

    private void c(Throwable th2, String str) {
        f6.b bVar = this.f13078a;
        if (bVar == null) {
            return;
        }
        if (th2 instanceof DSException.AuthException) {
            bVar.f("AUTH_ERROR", str);
        } else if (th2 instanceof DSException.SyncConflictResolutionNeeded) {
            bVar.f("SYNC_CONFLICT_ERROR", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2 A[Catch: all -> 0x0136, TryCatch #8 {all -> 0x0136, blocks: (B:31:0x006b, B:33:0x0073, B:36:0x0078, B:37:0x007c, B:38:0x0089, B:40:0x0093, B:43:0x009e, B:45:0x00b2, B:50:0x00d5, B:49:0x00bd, B:51:0x00ea, B:53:0x00f1, B:55:0x0100, B:56:0x0102), top: B:113:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1 A[Catch: all -> 0x0136, TryCatch #8 {all -> 0x0136, blocks: (B:31:0x006b, B:33:0x0073, B:36:0x0078, B:37:0x007c, B:38:0x0089, B:40:0x0093, B:43:0x009e, B:45:0x00b2, B:50:0x00d5, B:49:0x00bd, B:51:0x00ea, B:53:0x00f1, B:55:0x0100, B:56:0x0102), top: B:113:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130 A[Catch: all -> 0x01c9, TryCatch #5 {, blocks: (B:5:0x0004, B:11:0x002c, B:12:0x0048, B:13:0x004b, B:15:0x0052, B:16:0x0055, B:17:0x0057, B:57:0x0108, B:59:0x0126, B:60:0x0129, B:62:0x0130, B:63:0x0133, B:81:0x0197, B:85:0x019b, B:87:0x01b9, B:88:0x01bc, B:90:0x01c3, B:91:0x01c6, B:92:0x01c8, B:75:0x016b, B:77:0x0189, B:78:0x018c, B:80:0x0193), top: B:110:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c3 A[Catch: all -> 0x01c9, TryCatch #5 {, blocks: (B:5:0x0004, B:11:0x002c, B:12:0x0048, B:13:0x004b, B:15:0x0052, B:16:0x0055, B:17:0x0057, B:57:0x0108, B:59:0x0126, B:60:0x0129, B:62:0x0130, B:63:0x0133, B:81:0x0197, B:85:0x019b, B:87:0x01b9, B:88:0x01bc, B:90:0x01c3, B:91:0x01c6, B:92:0x01c8, B:75:0x016b, B:77:0x0189, B:78:0x018c, B:80:0x0193), top: B:110:0x0004 }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.cv.lufick.cloudsystem.CloudFileSystem] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.cv.lufick.cloudsystem.CloudFileSystem] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d() {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.cloudsystem.sync.CloudSyncWorker.d():boolean");
    }

    @Override // androidx.work.Worker
    public m.a doWork() {
        try {
            r2.j("Sync start by worker", 2);
            r2.j("worker name:" + getInputData().k("WORKER_NAME"), 2);
            d();
            return m.a.c();
        } catch (Throwable th2) {
            r2.j("Sync Error:" + th2.getMessage(), 1);
            return m.a.c();
        }
    }
}
