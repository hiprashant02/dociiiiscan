package com.cv.lufick.cloudsystem.sync;

import android.app.Activity;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import g5.b8;
import g5.h3;
import g5.j8;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
/* compiled from: LocalBackupDBSyncUtility.java */
/* loaded from: classes2.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static String f13094a = "DLP_LAST_BACKUP_TIME";

    /* renamed from: b  reason: collision with root package name */
    public static String f13095b = "DLP_BACKUP_TYPE";

    /* renamed from: c  reason: collision with root package name */
    public static String f13096c = "Disabled";

    /* renamed from: d  reason: collision with root package name */
    public static String f13097d = "Enabled";

    /* renamed from: e  reason: collision with root package name */
    public static int f13098e = 7;

    /* renamed from: f  reason: collision with root package name */
    public static int f13099f = 100;

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean c(java.lang.String r3, java.util.Map<java.lang.String, com.cv.lufick.cloudsystem.sync.c> r4) {
        /*
            java.util.Collection r4 = r4.values()
            java.util.Iterator r4 = r4.iterator()
        L8:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.next()
            com.cv.lufick.cloudsystem.sync.c r0 = (com.cv.lufick.cloudsystem.sync.c) r0
            long r1 = r0.f13105b
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 != 0) goto L2c
            long r0 = r0.f13106c
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = android.text.TextUtils.equals(r0, r3)
            if (r0 == 0) goto L8
        L2c:
            r3 = 1
            return r3
        L2e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.cloudsystem.sync.a0.c(java.lang.String, java.util.Map):boolean");
    }

    public static boolean d(Activity activity) {
        if (j8.n() && !h3.g(activity).d()) {
            return false;
        }
        return true;
    }

    public static boolean e(String str, int i10) {
        long h10 = com.cv.lufick.common.helper.c.d().f().h(str, 0L);
        if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - h10) < i10) {
            return true;
        }
        return false;
    }

    public static void f() {
        try {
            File file = new File(j(), ".nomedia");
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g() {
        try {
            File j10 = j();
            ArrayList arrayList = new ArrayList();
            File[] listFiles = j10.listFiles();
            if (listFiles == null) {
                return;
            }
            long j11 = 0;
            for (File file : listFiles) {
                j11 += file.length();
                arrayList.add(file);
            }
            Collections.sort(arrayList, new Comparator() { // from class: com.cv.lufick.cloudsystem.sync.y
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int s10;
                    s10 = a0.s((File) obj, (File) obj2);
                    return s10;
                }
            });
            if (j11 > 400000000) {
                com.cv.lufick.common.helper.c.d().f().k("DLP_AUTO_BACKUP_LIMIT_REACHED_KEY", true);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    File file2 = (File) it2.next();
                    if (j11 >= 400000000) {
                        long length = file2.length();
                        String name = file2.getName();
                        if (!TextUtils.equals(name, LocalBackupDBSync.f13079e) && !TextUtils.equals(name, ".nomedia") && file2.delete()) {
                            j11 -= length;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            com.cv.lufick.common.helper.c.d().f().k("DLP_AUTO_BACKUP_LIMIT_REACHED_KEY", false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void h() {
        if (TextUtils.isEmpty(com.cv.lufick.common.helper.c.d().f().j(f13095b, ""))) {
            com.cv.lufick.common.helper.c.d().f().o(f13095b, f13097d);
        }
    }

    public static void i(c1.a aVar, File file, File file2) {
        if (aVar != null && file != null) {
            try {
                if (aVar.l() != file.length() || !file2.canWrite()) {
                    return;
                }
                File file3 = new File(file2, aVar.g());
                if (file3.exists() && file3.canWrite()) {
                    return;
                }
                aVar.b();
                w4.u(file, file3);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static File j() {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
        c0.i(externalStoragePublicDirectory);
        File file = new File(externalStoragePublicDirectory, "DocsScannerBackups");
        c0.i(file);
        return file;
    }

    public static c k(String str) {
        if (TextUtils.isEmpty(str) || !w4.s(str, ".") || !r(str)) {
            return null;
        }
        c cVar = new c();
        cVar.f13104a = str.replaceAll("\\(\\d+\\)", "");
        String[] split = str.split("\\.");
        String str2 = split[0];
        if (str2 != null && str2.length() >= 6 && TextUtils.isDigitsOnly(split[0])) {
            cVar.f13105b = Long.parseLong(split[0]);
            cVar.f13106c = -1L;
            return cVar;
        }
        return null;
    }

    public static c l(String str) {
        String[] split;
        String str2;
        String[] split2;
        String str3;
        c cVar = new c();
        try {
            cVar.f13104a = str.replaceAll("\\(\\d+\\)", "");
            if (!TextUtils.isEmpty(str) && w4.s(str, "_") && w4.s(str, ".") && (split = str.split("_")) != null && split.length == 2 && (str2 = split[0]) != null && str2.length() >= 6 && TextUtils.isDigitsOnly(split[0])) {
                cVar.f13105b = Long.parseLong(split[0]);
                String str4 = split[1];
                if (str4 != null && (str3 = (split2 = str4.split("\\."))[0]) != null && str3.length() >= 6 && TextUtils.isDigitsOnly(split2[0])) {
                    cVar.f13106c = Long.parseLong(split2[0]);
                    return cVar;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static int m(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            return listFiles.length;
        }
        return 0;
    }

    public static boolean n() {
        return false;
    }

    public static boolean o() {
        if (TextUtils.equals(com.cv.lufick.common.helper.c.d().f().j(f13095b, ""), f13096c)) {
            return false;
        }
        return true;
    }

    public static void p(Activity activity, final e0.a aVar) {
        try {
            final File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "DocsScannerBackups");
            if (j8.n()) {
                h3.g(activity).f(new b8() { // from class: com.cv.lufick.cloudsystem.sync.z
                    @Override // g5.b8
                    public final void a() {
                        a0.t(e0.a.this, file);
                    }
                });
            } else {
                aVar.a(file.exists());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            aVar.a(true);
        }
    }

    public static boolean q() {
        String j10 = com.cv.lufick.common.helper.c.d().f().j(f13095b, "");
        if (!TextUtils.isEmpty(j10) && !TextUtils.equals(j10, "Limited")) {
            return false;
        }
        return true;
    }

    public static boolean r(String str) {
        for (DocumentSubTypeEnum documentSubTypeEnum : DocumentSubTypeEnum.values()) {
            if (str.endsWith(documentSubTypeEnum.extension)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int s(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(e0.a aVar, File file) {
        aVar.a(file.exists());
    }

    public static void u(File file) {
        try {
            File file2 = new File(j(), LocalBackupDBSync.f13079e);
            if (file2.exists() && file2.lastModified() == file.lastModified() && file2.length() == file.length()) {
                return;
            }
            if (file2.exists()) {
                file2.delete();
            }
            if (file2.createNewFile()) {
                try {
                    w4.u(file, file2);
                    file2.setLastModified(file.lastModified());
                } catch (Exception e10) {
                    file2.delete();
                    throw e10;
                }
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public static void v(ArrayList<File> arrayList, LocalBackupDBSync.c cVar) {
        boolean z10;
        try {
            if (arrayList.size() > 20) {
                z10 = true;
            } else {
                z10 = false;
            }
            File j10 = j();
            Iterator<File> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                File next = it2.next();
                if (z10) {
                    cVar.a(1);
                }
                File file = new File(j10, next.getName());
                if (!file.exists() || file.lastModified() != next.lastModified() || file.length() != next.length()) {
                    if (file.exists()) {
                        file.delete();
                    }
                    if (j10.exists() && file.createNewFile()) {
                        try {
                            w4.u(next, file);
                            file.setLastModified(next.lastModified());
                        } catch (Exception e10) {
                            file.delete();
                            throw e10;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            if (!w4.s(o6.a.d(th2), "Operation not permitted")) {
                o6.a.h(th2);
            }
        }
    }

    public static void w(c1.a aVar) {
        if (aVar != null) {
            if (aVar.i()) {
                if (TextUtils.equals(aVar.g(), "DocsScannerBackups")) {
                    return;
                }
                throw new DSException(q3.e(R.string.invalid_backup_folder) + "DocsScannerBackups", false);
            }
            throw new DSException("Selected backup folder is a file", false);
        }
        throw DSException.g(null);
    }

    public static boolean x(Activity activity, Uri uri) {
        try {
            w(c1.a.f(activity, uri));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
