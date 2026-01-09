package com.cv.lufick.cloudsystem.sync;

import android.content.ContentValues;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.format.Formatter;
import android.util.Log;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.FSFileModel;
import com.cv.lufick.common.db.BackUpDatabase;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.Date;
import java.util.concurrent.TimeUnit;
/* compiled from: SyncUtility.java */
/* loaded from: classes2.dex */
public class r0 {
    public static boolean A() {
        return com.cv.lufick.common.helper.c.d().f().d("AUTO_ADD_CLOUD_SYNC", true);
    }

    public static boolean B() {
        return com.cv.lufick.common.helper.c.d().f().d("ASK_CONFLICT_RESOLUTION", false);
    }

    public static boolean C(String str, ContentValues contentValues) {
        if (TextUtils.equals(str, BoxFolder.TYPE) && TextUtils.equals(contentValues.getAsString("document_category"), DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY.name())) {
            return true;
        }
        return false;
    }

    public static boolean D() {
        return com.cv.lufick.common.helper.c.d().f().d("IS_LAST_SYNC_SUCCESS", false);
    }

    public static boolean E() {
        return com.cv.lufick.common.helper.c.d().f().c("auto_sync");
    }

    public static boolean F() {
        return TextUtils.equals(s(), "SYNC_ONLY_BY_TAP");
    }

    public static void G() {
        Log.e("SYNC_HANDLER", "-------------------------------------------------------------------");
    }

    public static void H(String str) {
        Log.e("SYNC_HANDLER", "*******************" + str + "********************");
    }

    public static void I(boolean z10) {
        com.cv.lufick.common.helper.c.d().f().k("IS_LAST_SYNC_SUCCESS", z10);
    }

    public static void J(String str) {
        com.cv.lufick.common.helper.c.d().f().o("SYNC_STATUS_MSG", str);
    }

    public static void K() {
        com.cv.lufick.common.helper.c.d().f().o("LAST_SYNC_TIME_KEY", String.valueOf(System.currentTimeMillis()));
    }

    public static void L(boolean z10) {
        com.cv.lufick.common.helper.c.d().f().k("OLD_APP_INCOMPATIBLE_SYNC_WARNING", z10);
    }

    public static void M() {
        com.cv.lufick.common.helper.c.d().f().o("OLD_APP_INCOMPATIBLE_SYNC_WARNING_FOR_LOG", w4.T());
    }

    public static void N(String str, b bVar) {
        com.cv.lufick.common.helper.c.d().f().o(str, bVar.a());
    }

    private static String O(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf > 0) {
            return str.substring(0, lastIndexOf);
        }
        return str;
    }

    public static void P() {
        com.cv.lufick.common.helper.c.d().f().n("SUCCESS_SYNC_COUNT", r() + 1);
    }

    public static void Q(long j10) {
        com.cv.lufick.common.helper.c.d().f().n("TOTAL_CLOUD_SPACE_KEY", j10);
    }

    public static boolean R(CloudFileSystem cloudFileSystem, ContentValues contentValues) {
        String asString = contentValues.getAsString("image_id");
        if (TextUtils.isEmpty(asString)) {
            return true;
        }
        return cloudFileSystem.p().contains(asString);
    }

    public static boolean S(CloudFileSystem cloudFileSystem, ContentValues contentValues) {
        String asString = contentValues.getAsString("folder_id");
        if (TextUtils.isEmpty(asString)) {
            return true;
        }
        return cloudFileSystem.q().contains(asString);
    }

    public static void a() {
        try {
            x1.b(x3.F(com.cv.lufick.common.helper.c.d()));
        } catch (Throwable th2) {
            Log.e("SYNC_HANDLER", "Error:", th2);
        }
    }

    public static File b(File file) {
        File file2 = new File(x3.F(com.cv.lufick.common.helper.c.d()), file.getName());
        w4.u(file, file2);
        return file2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(java.lang.String r4, java.util.ArrayList<com.cv.lufick.cloudsystem.FSFileModel> r5, com.cv.lufick.cloudsystem.CloudFileSystem r6, com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC r7) {
        /*
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
        L5:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r5.next()
            com.cv.lufick.cloudsystem.FSFileModel r1 = (com.cv.lufick.cloudsystem.FSFileModel) r1
            com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC r2 = com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION
            r3 = 1
            if (r7 != r2) goto L21
            java.lang.String r2 = r1.getDocName()
            boolean r2 = k(r2, r4)
            if (r2 == 0) goto L2c
            goto L2b
        L21:
            java.lang.String r2 = r1.getDocName()
            boolean r2 = com.cv.lufick.common.helper.w4.K(r4, r2)
            if (r2 == 0) goto L2c
        L2b:
            r0 = r3
        L2c:
            if (r0 == 0) goto L5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "[DELETE_SYNC_LOG] found entry for delete in remote table. Start deleting,path:"
            r4.append(r5)
            java.lang.String r5 = r7.getPath()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.cv.lufick.common.helper.w4.v(r4)
            r6.h(r1, r7)
        L49:
            if (r0 != 0) goto L50
            java.lang.String r4 = "[DELETE_SYNC_LOG] File not found in remote for delete"
            com.cv.lufick.common.helper.w4.v(r4)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.cloudsystem.sync.r0.c(java.lang.String, java.util.ArrayList, com.cv.lufick.cloudsystem.CloudFileSystem, com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC):void");
    }

    public static void d(com.cv.lufick.common.model.l lVar, SYNC_REMOTE_LOC sync_remote_loc) {
        File F;
        String d10 = lVar.d();
        String e10 = lVar.e();
        SYNC_REMOTE_LOC sync_remote_loc2 = SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION;
        if ((sync_remote_loc == sync_remote_loc2 || !TextUtils.isEmpty(e10)) && !TextUtils.isEmpty(d10)) {
            if (sync_remote_loc == SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION) {
                F = com.cv.lufick.common.helper.e0.o(com.cv.lufick.common.helper.e0.R(e10), com.cv.lufick.common.helper.e0.R(d10));
            } else if (sync_remote_loc == sync_remote_loc2) {
                com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(com.cv.lufick.common.helper.e0.R(d10));
                if (S1 != null) {
                    F = S1.h(com.cv.lufick.common.helper.c.d());
                } else {
                    F = null;
                }
            } else {
                F = com.cv.lufick.common.helper.e0.F(com.cv.lufick.common.helper.e0.R(e10), com.cv.lufick.common.helper.e0.R(d10));
            }
            if (F != null && F.exists()) {
                boolean delete = F.delete();
                w4.v("[DELETE_SYNC_LOG] local file found to delete, result:" + delete);
                LocalBackupDBSync.x(F);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
        if (android.text.TextUtils.isEmpty(r1) == false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(com.cv.lufick.cloudsystem.CloudFileSystem r3, com.cv.lufick.common.model.l r4, com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC r5) {
        /*
            java.util.ArrayList r0 = r3.m(r5)
            java.lang.String r1 = r4.d()
            java.lang.String r4 = r4.e()
            com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC r2 = com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION
            if (r5 != r2) goto L17
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 != 0) goto L28
            goto L29
        L17:
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto L28
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L28
            java.lang.String r1 = com.cv.lufick.common.helper.e0.v(r4, r1)
            goto L29
        L28:
            r1 = 0
        L29:
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 != 0) goto L33
            c(r1, r0, r3, r5)
            goto L3d
        L33:
            java.lang.Exception r3 = new java.lang.Exception
            java.lang.String r4 = "Cloud Sync DM: unable to delete file at server"
            r3.<init>(r4)
            o6.a.h(r3)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.cloudsystem.sync.r0.e(com.cv.lufick.cloudsystem.CloudFileSystem, com.cv.lufick.common.model.l, com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC):void");
    }

    public static void f(CVDatabaseHandler cVDatabaseHandler, com.cv.lufick.common.model.l lVar) {
        try {
            if (cVDatabaseHandler.u0(lVar) > 0) {
                w4.v("[DELETE_SYNC_LOG] removing a row from local DB:table:" + lVar.f() + "|id:" + lVar.d());
            }
        } catch (Exception e10) {
            Log.e("SYNC_HANDLER", "Error:", e10);
        }
    }

    public static void g(BackUpDatabase backUpDatabase, com.cv.lufick.common.model.l lVar) {
        try {
            if (backUpDatabase.b(lVar) > 0) {
                w4.v("[DELETE_SYNC_LOG] removing a row from remote DB:table:" + lVar.f() + "|id:" + lVar.d());
            }
        } catch (Exception e10) {
            Log.e("SYNC_HANDLER", "Error:", e10);
        }
    }

    public static void h(File file) {
        try {
            if (file.getPath().startsWith(x3.F(com.cv.lufick.common.helper.c.d()).getPath()) && x1.e(file)) {
                file.delete();
            }
        } catch (Exception e10) {
            Log.e("SYNC_HANDLER", "Error:", e10);
        }
    }

    public static void i(FSFileModel fSFileModel) {
        try {
            String fromBundle = fSFileModel.getFromBundle(FSFileModel.UPLOAD_TEMP_FILE_KEY);
            if (!TextUtils.isEmpty(fromBundle) && new File(fromBundle).exists() && x1.f(fromBundle)) {
                new File(fromBundle).delete();
            }
        } catch (Exception e10) {
            Log.e("SYNC_HANDLER", "Error:", e10);
        }
    }

    public static boolean j(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            return str.equals(str2);
        }
        return false;
    }

    public static boolean k(String str, String str2) {
        if ((str == null && str2 == null) || str == null || str2 == null) {
            return false;
        }
        return O(str).equalsIgnoreCase(O(str2));
    }

    public static boolean l() {
        boolean d10 = com.cv.lufick.common.helper.c.d().f().d("IS_FIRST_TIME_DELETE_SYNC", true);
        com.cv.lufick.common.helper.c.d().f().k("IS_FIRST_TIME_DELETE_SYNC", false);
        return !d10;
    }

    public static CONFLICT_MODE m() {
        try {
            return CONFLICT_MODE.valueOf(com.cv.lufick.common.helper.c.d().f().j("CURRENT_SYNC_CONFLICT_MODE", CONFLICT_MODE.UNDEFINED.name()));
        } catch (Exception e10) {
            o6.a.h(e10);
            return CONFLICT_MODE.UNDEFINED;
        }
    }

    public static String n() {
        String e10 = q3.e(R.string.sync_status);
        String q10 = q();
        if (TextUtils.isEmpty(q10)) {
            return e10 + " : Not Available";
        }
        return e10 + " : " + q10;
    }

    public static String o() {
        long parseLong;
        String e10 = q3.e(R.string.last_sync_time);
        String str = null;
        try {
            String i10 = com.cv.lufick.common.helper.c.d().f().i("LAST_SYNC_TIME_KEY");
            if (!TextUtils.isEmpty(i10)) {
                str = DateFormat.getLongDateFormat(com.cv.lufick.common.helper.c.d()).format(new Date(parseLong)) + TokenAuthenticationScheme.SCHEME_DELIMITER + DateFormat.getTimeFormat(com.cv.lufick.common.helper.c.d()).format(new Date(Long.parseLong(i10)));
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
        if (TextUtils.isEmpty(str)) {
            return e10 + " : Not Available";
        }
        return e10 + " : " + str;
    }

    public static String p(String str) {
        return com.cv.lufick.common.helper.c.d().f().j(str, "");
    }

    public static String q() {
        return com.cv.lufick.common.helper.c.d().f().i("SYNC_STATUS_MSG");
    }

    public static long r() {
        return com.cv.lufick.common.helper.c.d().f().h("SUCCESS_SYNC_COUNT", 0L);
    }

    public static String s() {
        String j10 = com.cv.lufick.common.helper.c.d().f().j("SYNC_FREQUENCY", "SYNC_DAILY");
        if (TextUtils.isEmpty(j10)) {
            return "SYNC_DAILY";
        }
        return j10;
    }

    public static o0 t() {
        if (com.cv.lufick.common.helper.c.d().f().d("DEBUG_SYNC_INTERVAL_TIME", false)) {
            return new o0(15, TimeUnit.MINUTES);
        }
        if (TextUtils.equals(s(), "SYNC_1_HOUR")) {
            return new o0(60, TimeUnit.MINUTES);
        }
        if (TextUtils.equals(s(), "SYNC_12_HOURS")) {
            return new o0(12, TimeUnit.HOURS);
        }
        if (TextUtils.equals(s(), "SYNC_DAILY")) {
            return new o0(1, TimeUnit.DAYS);
        }
        if (TextUtils.equals(s(), "SYNC_WEEKLY")) {
            return new o0(7, TimeUnit.DAYS);
        }
        if (TextUtils.equals(s(), "SYNC_MONTHLY")) {
            return new o0(30, TimeUnit.DAYS);
        }
        return new o0(1, TimeUnit.DAYS);
    }

    public static String u() {
        String j10 = com.cv.lufick.common.helper.c.d().f().j("SYNC_OVER_NETWORK", "SYNC_WIFI_CELLULAR");
        if (TextUtils.isEmpty(j10)) {
            return "SYNC_WIFI_CELLULAR";
        }
        return j10;
    }

    public static String v() {
        try {
            long h10 = com.cv.lufick.common.helper.c.d().f().h("TOTAL_CLOUD_SPACE_KEY", 0L);
            if (h10 == 0) {
                return q3.e(R.string.sync_to_update_cloud_usage);
            }
            return Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), h10);
        } catch (Exception unused) {
            return q3.e(R.string.sync_to_update_cloud_usage);
        }
    }

    public static boolean w() {
        return !TextUtils.isEmpty(com.cv.lufick.common.helper.c.d().f().j("DEFAULT_ACCOUNT", ""));
    }

    public static String x() {
        return com.cv.lufick.common.helper.c.d().f().j("OLD_APP_INCOMPATIBLE_SYNC_WARNING_FOR_LOG", "NaN");
    }

    public static boolean y() {
        return com.cv.lufick.common.helper.c.d().f().d("OLD_APP_INCOMPATIBLE_SYNC_WARNING", false);
    }

    public static void z(com.cv.lufick.common.model.l lVar) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("primary_id", Long.valueOf(lVar.b()));
            contentValues.put("table_name", lVar.f());
            contentValues.put("table_id_column_name", lVar.c());
            contentValues.put("table_id_column_value", lVar.d());
            if (!TextUtils.isEmpty(lVar.e())) {
                contentValues.put("table_e_id", lVar.e());
            }
            contentValues.put("new_modification_date", Long.valueOf(lVar.a()));
            if (CVDatabaseHandler.c2().D2("delete_table_new", contentValues, 4) >= 0) {
                w4.v("[DELETE_SYNC_LOG] inserted delete to local DB:table:" + lVar.f() + "|id:" + lVar.d());
            }
        } catch (Exception e10) {
            Log.e("SYNC_HANDLER", "Error:", e10);
        }
    }
}
