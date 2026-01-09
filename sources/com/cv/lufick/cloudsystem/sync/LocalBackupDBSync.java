package com.cv.lufick.cloudsystem.sync;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.text.format.Formatter;
import androidx.preference.Preference;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.LocalBackupSettings;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import g5.b8;
import g5.e2;
import g5.h3;
import g5.j8;
import g5.l6;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes2.dex */
public class LocalBackupDBSync {

    /* renamed from: e  reason: collision with root package name */
    public static String f13079e = ".CvDocScanner";

    /* renamed from: f  reason: collision with root package name */
    private static long f13080f;

    /* renamed from: g  reason: collision with root package name */
    private static long f13081g;

    /* renamed from: h  reason: collision with root package name */
    private static File f13082h;

    /* renamed from: b  reason: collision with root package name */
    androidx.appcompat.app.d f13084b;

    /* renamed from: c  reason: collision with root package name */
    d f13085c;

    /* renamed from: a  reason: collision with root package name */
    boolean f13083a = false;

    /* renamed from: d  reason: collision with root package name */
    private long f13086d = 0;

    /* loaded from: classes2.dex */
    public enum DLPCallbackType {
        BACKUP,
        RESTORE,
        DELETE,
        CALCULATE_SIZE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements l6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f13087a;

        a(int i10) {
            this.f13087a = i10;
        }

        @Override // g5.l6
        public void a() {
            com.cv.lufick.common.helper.c.d().f().l("DLP_AUTO_BACKUP_FULL_DIALOG_SHOW_COUNT", this.f13087a + 1);
            com.cv.lufick.common.helper.c.d().f().n("DLP_AUTO_BACKUP_FULL_DIALOG_SHOW_TIME", System.currentTimeMillis());
        }

        @Override // g5.l6
        public void b() {
            com.cv.lufick.common.helper.c.d().f().l("DLP_AUTO_BACKUP_FULL_DIALOG_SHOW_COUNT", this.f13087a + 1);
            com.cv.lufick.common.helper.c.d().f().n("DLP_AUTO_BACKUP_FULL_DIALOG_SHOW_TIME", System.currentTimeMillis());
            LocalBackupDBSync.this.f13084b.startActivity(new Intent(LocalBackupDBSync.this.f13084b, LocalBackupSettings.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Throwable th2) {
            k3 k3Var = this.f13093d;
            if (k3Var != null) {
                k3Var.e();
                this.f13093d = null;
            }
            if (th2 == null) {
                if (this.f13092c == DLPCallbackType.CALCULATE_SIZE) {
                    return;
                }
                w4.z1(LocalBackupDBSync.this.f13084b, h());
                return;
            }
            w4.z1(LocalBackupDBSync.this.f13084b, o6.a.h(th2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j() {
            if (this.f13093d == null) {
                k3 k3Var = new k3(LocalBackupDBSync.this.f13084b);
                this.f13093d = k3Var;
                k3Var.f13499h = true;
                k3Var.j();
            }
        }

        @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.c
        public void a(int i10) {
            k3 k3Var = this.f13093d;
            if (k3Var != null) {
                k3Var.b(i10, q3.e(R.string.please_wait), true);
            }
        }

        @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.c
        public void b(final Throwable th2) {
            LocalBackupDBSync.this.f13084b.runOnUiThread(new Runnable() { // from class: com.cv.lufick.cloudsystem.sync.x
                @Override // java.lang.Runnable
                public final void run() {
                    LocalBackupDBSync.b.this.i(th2);
                }
            });
        }

        @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.c
        public void c(int i10) {
            k3 k3Var = this.f13093d;
            if (k3Var != null) {
                k3Var.a(i10);
            }
        }

        @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.c
        public void d() {
            LocalBackupDBSync.this.f13084b.runOnUiThread(new Runnable() { // from class: com.cv.lufick.cloudsystem.sync.w
                @Override // java.lang.Runnable
                public final void run() {
                    LocalBackupDBSync.b.this.j();
                }
            });
        }

        @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.c
        public void e(long j10) {
            try {
                if (this.f13090a != null) {
                    String formatFileSize = Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), j10);
                    Preference preference = this.f13090a;
                    preference.C0(q3.e(R.string.total_backup_size) + " : " + formatFileSize);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        public String h() {
            DLPCallbackType dLPCallbackType = this.f13092c;
            if (dLPCallbackType == DLPCallbackType.RESTORE) {
                return String.format(q3.e(R.string.local_backup_restored_successfully), Integer.valueOf(this.f13091b));
            }
            if (dLPCallbackType == DLPCallbackType.BACKUP) {
                return q3.e(R.string.local_backup_created_successfully);
            }
            if (dLPCallbackType == DLPCallbackType.DELETE) {
                return q3.e(R.string.local_backup_deleted_successfully);
            }
            return q3.e(R.string.operation_completed_successfully);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface d {
        void a();
    }

    public LocalBackupDBSync(androidx.appcompat.app.d dVar) {
        this.f13084b = dVar;
    }

    private static Set<String> A(File file, File file2) {
        HashSet hashSet = new HashSet();
        File[] listFiles = file.listFiles();
        File[] listFiles2 = file2.listFiles();
        if (listFiles != null) {
            f13081g += listFiles.length;
            for (File file3 : listFiles) {
                if (file3.isFile()) {
                    hashSet.add(file3.getName());
                }
            }
        }
        if (listFiles2 != null) {
            f13081g += listFiles2.length;
            for (File file4 : listFiles2) {
                if (file4.isFile()) {
                    hashSet.add(file4.getName());
                }
            }
        }
        return hashSet;
    }

    private boolean C() {
        try {
            if (!a0.d(this.f13084b)) {
                return false;
            }
            return F();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void X(c cVar) {
        if (TextUtils.isEmpty(com.cv.lufick.common.helper.c.d().f().j("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", ""))) {
            g0(this.f13084b, cVar);
        } else {
            R(cVar);
        }
    }

    private boolean E(String str, File file) {
        if (a0.q()) {
            long j10 = this.f13086d;
            if (j10 > 400000000) {
                return false;
            }
            this.f13086d = j10 + file.length();
            return true;
        }
        return true;
    }

    public static boolean G() {
        int h22 = CVDatabaseHandler.c2().h2("image_items") + CVDatabaseHandler.c2().h2(BoxFolder.TYPE);
        int m10 = a0.m(x3.g(com.cv.lufick.common.helper.c.d())) + a0.m(x3.v(com.cv.lufick.common.helper.c.d())) + a0.m(x3.o(com.cv.lufick.common.helper.c.d()));
        f13080f = com.cv.lufick.common.helper.c.d().f().h("LAST_DB_ROW_COUNT_REPAIR_KEY", 0L);
        long h10 = com.cv.lufick.common.helper.c.d().f().h("LAST_FILES_COUNT_REPAIR_KEY", 0L);
        f13081g = h10;
        if (h22 == f13080f && m10 == h10) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long I(c cVar) {
        this.f13083a = true;
        cVar.d();
        int i10 = 0;
        long j10 = 0;
        if (a0.n()) {
            File[] listFiles = a0.j().listFiles();
            if (listFiles != null) {
                int length = listFiles.length;
                while (i10 < length) {
                    File file = listFiles[i10];
                    if (file.exists()) {
                        j10 += file.length();
                    }
                    i10++;
                }
            }
        } else {
            String j11 = com.cv.lufick.common.helper.c.d().f().j("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", "");
            if (!TextUtils.isEmpty(j11)) {
                c1.a f10 = c1.a.f(this.f13084b, Uri.parse(j11));
                a0.w(f10);
                c1.a[] m10 = f10.m();
                int length2 = m10.length;
                while (i10 < length2) {
                    c1.a aVar = m10[i10];
                    if (aVar.c()) {
                        j10 += aVar.l();
                    }
                    i10++;
                }
            } else {
                throw new DSException(q3.e(R.string.backup_folder_permission_missing), false);
            }
        }
        return Long.valueOf(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object J(c cVar, m2.e eVar) {
        this.f13083a = false;
        cVar.b(eVar.i());
        if (eVar.j() != null) {
            cVar.e(((Long) eVar.j()).longValue());
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object K(c cVar) {
        cVar.d();
        if (a0.n()) {
            File[] listFiles = a0.j().listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    if (file.exists()) {
                        file.delete();
                    }
                }
                return null;
            }
            return null;
        }
        String j10 = com.cv.lufick.common.helper.c.d().f().j("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", "");
        if (!TextUtils.isEmpty(j10)) {
            c1.a f10 = c1.a.f(this.f13084b, Uri.parse(j10));
            a0.w(f10);
            w(f10);
            return null;
        }
        throw new DSException(q3.e(R.string.backup_folder_permission_missing), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object L(c cVar, m2.e eVar) {
        cVar.b(eVar.i());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object N(AtomicLong atomicLong, boolean z10, String str, c cVar) {
        this.f13083a = true;
        long j10 = 0;
        this.f13086d = 0L;
        com.cv.lufick.common.helper.c.d().f().k("DLP_AFTER_REINSTALLED_RESTORED", true);
        long h10 = com.cv.lufick.common.helper.c.d().f().h(a0.f13094a, 0L);
        atomicLong.set(System.currentTimeMillis());
        if (!z10) {
            j10 = h10;
        }
        CVDatabaseHandler.c2().flushChanges();
        File databasePath = com.cv.lufick.common.helper.c.d().getDatabasePath("CvDocScanner");
        if (!z10 && H(databasePath)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.cv.lufick.common.model.q qVar : CVDatabaseHandler.c2().f1(j10)) {
            File h11 = qVar.h(this.f13084b);
            if (h11 != null && h11.exists() && E(str, h11)) {
                arrayList.add(h11);
            }
        }
        ArrayList<com.cv.lufick.common.model.p> v12 = CVDatabaseHandler.c2().v1(j10);
        String i10 = x3.i(com.cv.lufick.common.helper.c.d());
        File P = com.cv.lufick.common.model.p.P(i10);
        File f10 = com.cv.lufick.common.model.p.f(i10);
        for (com.cv.lufick.common.model.p pVar : v12) {
            File R = pVar.R(P, f10);
            if (R != null && R.exists() && E(str, R)) {
                arrayList.add(R);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        cVar.c(arrayList.size());
        a0.v(arrayList, cVar);
        if (a0.q()) {
            a0.g();
        }
        a0.u(databasePath);
        a0.f();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object O(AtomicLong atomicLong, c cVar, m2.e eVar) {
        this.f13083a = false;
        if (!eVar.m()) {
            com.cv.lufick.common.helper.c.d().f().n(a0.f13094a, atomicLong.get());
            cVar.b(null);
        } else {
            cVar.b(eVar.i());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(MaterialDialog materialDialog, DialogAction dialogAction) {
        f0(this.f13084b, this.f13085c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object Q() {
        long currentTimeMillis = System.currentTimeMillis();
        if (!G()) {
            e0();
        }
        to.c.d().p(new com.cv.lufick.common.misc.r0().a());
        r2.l("Repair DB Total Time:" + (System.currentTimeMillis() - currentTimeMillis));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(Activity activity, final c cVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        f0(activity, new d() { // from class: com.cv.lufick.cloudsystem.sync.v
            @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.d
            public final void a() {
                LocalBackupDBSync.this.R(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object T(String str, c cVar) {
        this.f13083a = true;
        c1.a f10 = c1.a.f(this.f13084b, Uri.parse(str));
        a0.w(f10);
        i0(f10, this.f13084b, cVar);
        e0();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object U(c cVar, m2.e eVar) {
        this.f13083a = false;
        if (eVar.i() == null) {
            com.cv.lufick.common.helper.c.d().f().k("DLP_AFTER_REINSTALLED_RESTORED", true);
            com.cv.lufick.common.helper.c.d().f().k("MINIMUM_DOC_COUNT_FOR_DLP_BACKUP_FIRST_TIME_KEY", false);
            w4.j1("DLP_RESTORE_DONE");
        }
        to.c.d().p(new com.cv.lufick.common.misc.r0().a());
        cVar.b(eVar.i());
        a0.h();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(final c cVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        f0(this.f13084b, new d() { // from class: com.cv.lufick.cloudsystem.sync.j
            @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.d
            public final void a() {
                LocalBackupDBSync.this.V(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(final c cVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        f0(this.f13084b, new d() { // from class: com.cv.lufick.cloudsystem.sync.m
            @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.d
            public final void a() {
                LocalBackupDBSync.this.Y(cVar);
            }
        });
    }

    private static void b0() {
        try {
            HashSet<Long> u22 = CVDatabaseHandler.c2().u2("bucket", "bucket_id");
            CVDatabaseHandler.c2().B2(BoxFolder.TYPE, "bucket_id", u22);
            CVDatabaseHandler.c2().B2("bucket", "parent_bucket_id", u22);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void c0(boolean z10) {
        if (!z10) {
            if (a0.e("REPAIR_DB_INTERVAL_CHECK", a0.f13099f)) {
                return;
            }
            com.cv.lufick.common.helper.c.d().f().n("REPAIR_DB_INTERVAL_CHECK", System.currentTimeMillis());
        }
        m2.e.d(new Callable() { // from class: com.cv.lufick.cloudsystem.sync.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object Q;
                Q = LocalBackupDBSync.Q();
                return Q;
            }
        });
    }

    private static void d0() {
        boolean z10;
        try {
            CVDatabaseHandler.c2().q0(0L);
            ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(0L);
            if (s12.isEmpty()) {
                return;
            }
            com.cv.lufick.common.model.q h10 = com.cv.lufick.common.helper.j.h(w4.L0(), 0L, 0, null);
            String i10 = x3.i(com.cv.lufick.common.helper.c.d());
            File P = com.cv.lufick.common.model.p.P(i10);
            File f10 = com.cv.lufick.common.model.p.f(i10);
            Iterator<com.cv.lufick.common.model.p> it2 = s12.iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.p next = it2.next();
                try {
                    File O = next.O();
                    boolean z11 = false;
                    if (O.exists()) {
                        z10 = O.renameTo(com.cv.lufick.common.helper.e0.G(P, h10.A(), next.B()));
                    } else {
                        z10 = false;
                    }
                    File M = next.M();
                    if (M.exists()) {
                        z11 = M.renameTo(com.cv.lufick.common.helper.e0.p(f10, h10.A(), next.B()));
                    }
                    next.g0(h10.A());
                    if (z11 || z10) {
                        CVDatabaseHandler.c2().f3(next);
                    }
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    private static void e0() {
        try {
            if (CloudSyncWorker.f13077c) {
                return;
            }
            d0();
            b0();
            f13080f = 0L;
            f13081g = 0L;
            Set<String> A = A(x3.g(com.cv.lufick.common.helper.c.d()), x3.v(com.cv.lufick.common.helper.c.d()));
            HashSet<Long> u22 = CVDatabaseHandler.c2().u2("image_items", "image_id");
            HashSet<Long> u23 = CVDatabaseHandler.c2().u2(BoxFolder.TYPE, "folder_id");
            f13080f = u22.size() + u23.size();
            for (String str : A) {
                com.cv.lufick.cloudsystem.sync.c l10 = a0.l(str);
                if (l10 != null) {
                    if (!u22.contains(Long.valueOf(l10.f13106c))) {
                        try {
                            com.cv.lufick.common.helper.j.i(CaptureTypeMenuEnum.DOCUMENT.name(), l10.f13105b, l10.f13106c, 0);
                        } catch (Exception e10) {
                            o6.a.h(e10);
                        }
                    }
                    if (!u23.contains(Long.valueOf(l10.f13105b))) {
                        try {
                            com.cv.lufick.common.helper.j.h(l10.f13105b, 0L, 0, null);
                        } catch (Exception e11) {
                            o6.a.h(e11);
                        }
                    }
                }
            }
            v(u23);
            com.cv.lufick.common.helper.c.d().f().n("LAST_DB_ROW_COUNT_REPAIR_KEY", f13080f);
            com.cv.lufick.common.helper.c.d().f().n("LAST_FILES_COUNT_REPAIR_KEY", f13081g);
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    private void i0(c1.a aVar, Activity activity, c cVar) {
        FileOutputStream fileOutputStream;
        com.cv.lufick.cloudsystem.sync.c k10;
        String str;
        File file;
        File file2;
        n6.d.r();
        if (aVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        c1.a[] m10 = aVar.m();
        boolean z10 = false;
        if (m10 != null && m10.length != 0) {
            ArrayList arrayList = new ArrayList(Arrays.asList(m10));
            cVar.c(arrayList.size());
            if (arrayList.size() > 20) {
                z10 = true;
            }
            File j10 = a0.j();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                c1.a aVar2 = (c1.a) it2.next();
                if (aVar2.j() && aVar2.l() != 0) {
                    if (z10) {
                        cVar.a(1);
                    }
                    InputStream inputStream = null;
                    try {
                        String g10 = aVar2.g();
                        if (!TextUtils.isEmpty(g10)) {
                            if (TextUtils.equals(g10, f13079e)) {
                                file2 = com.cv.lufick.common.helper.c.d().getDatabasePath("OFFLINE_SYNC_DB");
                            } else if (!TextUtils.equals(g10, ".nomedia")) {
                                if (g10.endsWith(".jpg")) {
                                    com.cv.lufick.cloudsystem.sync.c l10 = a0.l(g10);
                                    if (l10 != null) {
                                        str = l10.f13104a;
                                        file = new File(x3.g(com.cv.lufick.common.helper.c.d()), str);
                                        hashMap.put(str, l10);
                                        g10 = str;
                                        file2 = file;
                                    }
                                } else if (a0.r(g10) && (k10 = a0.k(g10)) != null) {
                                    str = k10.f13104a;
                                    file = new File(x3.o(com.cv.lufick.common.helper.c.d()), str);
                                    hashMap.put(str, k10);
                                    g10 = str;
                                    file2 = file;
                                }
                            }
                            if (!TextUtils.isEmpty(g10) && file2 != null) {
                                InputStream openInputStream = activity.getContentResolver().openInputStream(aVar2.h());
                                try {
                                    fileOutputStream = new FileOutputStream(file2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = null;
                                }
                                try {
                                    ml.a.a(openInputStream, fileOutputStream);
                                    w4.q(openInputStream);
                                    w4.q(fileOutputStream);
                                    file2.setLastModified(aVar2.k());
                                    if (file2.length() == 0) {
                                        file2.delete();
                                    } else {
                                        a0.i(aVar2, file2, j10);
                                    }
                                    w4.q(openInputStream);
                                    w4.q(fileOutputStream);
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = openInputStream;
                                    w4.q(inputStream);
                                    w4.q(fileOutputStream);
                                    throw th;
                                }
                            }
                        }
                        w4.q(null);
                        w4.q(null);
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = null;
                    }
                }
            }
            if (n6.d.q()) {
                b0 b0Var = new b0(new n6.d(com.cv.lufick.common.helper.c.d()));
                b0Var.j(CONFLICT_MODE.KEEP_REMOTE, hashMap);
                cVar.f13091b = b0Var.f13103b;
                return;
            }
            return;
        }
        throw new DSException(q3.e(R.string.no_data_found_in_backup_folder), false);
    }

    private static void v(Set<Long> set) {
        File o10 = x3.o(com.cv.lufick.common.helper.c.d());
        ArrayList arrayList = new ArrayList();
        File[] listFiles = o10.listFiles();
        if (listFiles != null) {
            f13081g += listFiles.length;
            for (File file : listFiles) {
                if (file.isFile()) {
                    arrayList.add(file);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File file2 = (File) it2.next();
            String name = file2.getName();
            com.cv.lufick.cloudsystem.sync.c k10 = a0.k(name);
            if (k10 != null) {
                long j10 = k10.f13105b;
                if (j10 > 0 && !set.contains(Long.valueOf(j10))) {
                    try {
                        com.cv.lufick.common.helper.p0.d(0L, new m4.a(file2, name, k10.f13105b));
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                }
            }
        }
    }

    private void w(c1.a aVar) {
        c1.a[] m10;
        n6.d.r();
        if (aVar == null) {
            return;
        }
        for (c1.a aVar2 : aVar.m()) {
            if (aVar2.j() && aVar2.c()) {
                aVar2.b();
            }
        }
    }

    public static void x(File file) {
        try {
            try {
                if (f13082h == null) {
                    f13082h = a0.j();
                }
                File file2 = new File(f13082h, file.getName());
                if (file2.exists() && file2.delete()) {
                    r2.l("backup file deleted:" + file2.getPath());
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public c B(DLPCallbackType dLPCallbackType) {
        b bVar = new b();
        bVar.f13092c = dLPCallbackType;
        return bVar;
    }

    public boolean F() {
        if (com.cv.lufick.common.helper.c.d().f().d("DLP_AFTER_REINSTALLED_RESTORED", false) || !new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "DocsScannerBackups"), f13079e).exists()) {
            return false;
        }
        return true;
    }

    boolean H(File file) {
        File file2 = new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "DocsScannerBackups"), f13079e);
        if (file2.exists() && file.exists() && file2.lastModified() == file.lastModified()) {
            return true;
        }
        return false;
    }

    public void a0(int i10, Intent intent) {
        if (i10 == 101010 && intent != null && intent.getData() != null) {
            try {
                com.cv.lufick.common.helper.c.d().getContentResolver().takePersistableUriPermission(intent.getData(), 3);
                Uri data = intent.getData();
                if (data.getPath() != null && a0.x(this.f13084b, data)) {
                    com.cv.lufick.common.helper.c.d().f().o("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", data.toString());
                    this.f13085c.a();
                } else {
                    j0(q3.e(R.string.select_correct_docs_scanner_backups_folder), new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.o
                        @Override // com.afollestad.materialdialogs.MaterialDialog.k
                        public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                            LocalBackupDBSync.this.P(materialDialog, dialogAction);
                        }
                    });
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public void f0(Activity activity, d dVar) {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
        intent.putExtra("android.content.extra.FANCY", true);
        intent.setFlags(67);
        activity.startActivityForResult(intent, 101010);
        this.f13085c = dVar;
    }

    public void g0(final Activity activity, final c cVar) {
        j0(q3.e(R.string.select_docs_scanner_backups_folder_to_restore), new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.r
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                LocalBackupDBSync.this.S(activity, cVar, materialDialog, dialogAction);
            }
        });
    }

    /* renamed from: h0 */
    public void R(final c cVar) {
        if (this.f13083a) {
            cVar.b(new DSException(q3.e(R.string.backup_is_already_running), false));
            return;
        }
        final String j10 = com.cv.lufick.common.helper.c.d().f().j("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", "");
        if (TextUtils.isEmpty(j10)) {
            cVar.b(new DSException(q3.e(R.string.backup_folder_permission_missing), false));
            return;
        }
        cVar.d();
        m2.e.d(new Callable() { // from class: com.cv.lufick.cloudsystem.sync.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object T;
                T = LocalBackupDBSync.this.T(j10, cVar);
                return T;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.cloudsystem.sync.u
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object U;
                U = LocalBackupDBSync.this.U(cVar, eVar);
                return U;
            }
        }, m2.e.f48664k);
    }

    public void j0(String str, MaterialDialog.k kVar) {
        k0(str, kVar, null);
    }

    public void k0(String str, MaterialDialog.k kVar, MaterialDialog.k kVar2) {
        MaterialDialog.e g10 = new MaterialDialog.e(this.f13084b).m(str).M(q3.e(R.string.f11025ok)).F(q3.e(R.string.cancel)).g(false);
        if (kVar != null) {
            g10.K(kVar);
        }
        if (kVar2 != null) {
            g10.I(kVar2);
        }
        g10.P();
    }

    public void l0() {
        int f10;
        try {
            if (!a0.q() || !com.cv.lufick.common.helper.c.d().f().d("DLP_AUTO_BACKUP_LIMIT_REACHED_KEY", false) || C() || (f10 = com.cv.lufick.common.helper.c.d().f().f("DLP_AUTO_BACKUP_FULL_DIALOG_SHOW_COUNT", 0)) >= 5 || a0.e("DLP_AUTO_BACKUP_FULL_DIALOG_SHOW_TIME", 5)) {
                return;
            }
            e2.I(this.f13084b, q3.e(R.string.local_backup_limit_reached), q3.e(R.string.local_backup_limited_delete_intro_dialog_description), R.drawable.local_backup_limit_img, com.lufick.globalappsmodule.theme.b.d(), new a(f10));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void m0(final c cVar) {
        if (a0.n()) {
            V(cVar);
        } else if (TextUtils.isEmpty(com.cv.lufick.common.helper.c.d().f().j("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", ""))) {
            j0(q3.e(R.string.select_docs_scanner_backups_folder_to_clear), new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.f
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    LocalBackupDBSync.this.W(cVar, materialDialog, dialogAction);
                }
            });
        } else {
            V(cVar);
        }
    }

    public void n0(final c cVar) {
        if (j8.n()) {
            h3.g(this.f13084b).f(new b8() { // from class: com.cv.lufick.cloudsystem.sync.q
                @Override // g5.b8
                public final void a() {
                    LocalBackupDBSync.this.X(cVar);
                }
            });
        } else {
            X(cVar);
        }
    }

    public void o0(final c cVar) {
        if (a0.n()) {
            Y(cVar);
        } else if (TextUtils.isEmpty(com.cv.lufick.common.helper.c.d().f().j("LOCAL_BACKUP_FOLDER_SELECTED_PATH_KEY", ""))) {
            j0(q3.e(R.string.select_docs_scanner_backups_folder_to_clear), new MaterialDialog.k() { // from class: com.cv.lufick.cloudsystem.sync.g
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    LocalBackupDBSync.this.Z(cVar, materialDialog, dialogAction);
                }
            });
        } else {
            Y(cVar);
        }
    }

    /* renamed from: s */
    public void Y(final c cVar) {
        if (this.f13083a) {
            return;
        }
        m2.e.d(new Callable() { // from class: com.cv.lufick.cloudsystem.sync.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Long I;
                I = LocalBackupDBSync.this.I(cVar);
                return I;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.cloudsystem.sync.l
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object J;
                J = LocalBackupDBSync.this.J(cVar, eVar);
                return J;
            }
        }, m2.e.f48664k);
    }

    public boolean t() {
        try {
            if (a0.e("DLP_LAST_CHECK_FOR_RESTORE", a0.f13098e)) {
                return false;
            }
            return C();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: u */
    public void V(final c cVar) {
        m2.e.d(new Callable() { // from class: com.cv.lufick.cloudsystem.sync.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object K;
                K = LocalBackupDBSync.this.K(cVar);
                return K;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.cloudsystem.sync.i
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object L;
                L = LocalBackupDBSync.L(LocalBackupDBSync.c.this, eVar);
                return L;
            }
        }, m2.e.f48664k);
    }

    public void y(final boolean z10, final c cVar) {
        w4.j1("DLP_DONE_BY_USER");
        a0.h();
        if (j8.n()) {
            h3.g(this.f13084b).f(new b8() { // from class: com.cv.lufick.cloudsystem.sync.s
                @Override // g5.b8
                public final void a() {
                    LocalBackupDBSync.this.M(z10, cVar);
                }
            });
        } else {
            M(z10, cVar);
        }
    }

    /* renamed from: z */
    public void M(final boolean z10, final c cVar) {
        if (!z10) {
            try {
                if (com.cv.lufick.common.helper.c.d().f().d("MINIMUM_DOC_COUNT_FOR_DLP_BACKUP_FIRST_TIME_KEY", true) && CVDatabaseHandler.c2().h2(BoxFolder.TYPE) < 5) {
                    cVar.b(new DSException("Documents count is below minimum limit of DLP Backup", false));
                    return;
                }
            } catch (Exception e10) {
                cVar.b(e10);
                return;
            }
        }
        com.cv.lufick.common.helper.c.d().f().k("MINIMUM_DOC_COUNT_FOR_DLP_BACKUP_FIRST_TIME_KEY", false);
        if (this.f13083a) {
            cVar.b(new DSException(q3.e(R.string.backup_is_already_running), false));
            return;
        }
        final String j10 = com.cv.lufick.common.helper.c.d().f().j(a0.f13095b, "");
        if (TextUtils.equals(j10, a0.f13096c)) {
            cVar.b(new DSException(q3.e(R.string.backup_is_disabled_in_settings), false));
        } else if (!a0.d(this.f13084b)) {
            cVar.b(new DSException(q3.e(R.string.backup_failed_missing_permissions), false));
        } else if (F()) {
            cVar.b(new DSException(q3.e(R.string.backup_failed_existing_backup_error), false));
        } else if (!r6.a.a("DLP_BACKUP_ENABLED", true)) {
            cVar.b(new DSException("This feature is disabled by Developer", true));
        } else {
            cVar.d();
            final AtomicLong atomicLong = new AtomicLong();
            m2.e.d(new Callable() { // from class: com.cv.lufick.cloudsystem.sync.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object N;
                    N = LocalBackupDBSync.this.N(atomicLong, z10, j10, cVar);
                    return N;
                }
            }).g(new m2.d() { // from class: com.cv.lufick.cloudsystem.sync.n
                @Override // m2.d
                public final Object a(m2.e eVar) {
                    Object O;
                    O = LocalBackupDBSync.this.O(atomicLong, cVar, eVar);
                    return O;
                }
            }, m2.e.f48664k);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public Preference f13090a;

        /* renamed from: b  reason: collision with root package name */
        int f13091b = 0;

        /* renamed from: c  reason: collision with root package name */
        DLPCallbackType f13092c;

        /* renamed from: d  reason: collision with root package name */
        k3 f13093d;

        public abstract void b(Throwable th2);

        void d() {
        }

        public void a(int i10) {
        }

        public void c(int i10) {
        }

        public void e(long j10) {
        }
    }
}
