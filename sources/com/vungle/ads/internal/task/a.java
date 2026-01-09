package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.io.IOException;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
/* compiled from: CleanupJob.kt */
/* loaded from: classes5.dex */
public final class a implements com.vungle.ads.internal.task.b {
    private static final String AD_ID_KEY = "AD_ID_KEY";
    public static final C0491a Companion = new C0491a(null);
    public static final String TAG = "CleanupJob";
    private final Context context;
    private final p pathProvider;

    /* compiled from: CleanupJob.kt */
    /* renamed from: com.vungle.ads.internal.task.a$a */
    /* loaded from: classes5.dex */
    public static final class C0491a {
        private C0491a() {
        }

        public /* synthetic */ C0491a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public static /* synthetic */ d makeJobInfo$default(C0491a c0491a, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return c0491a.makeJobInfo(str);
        }

        public final d makeJobInfo(String str) {
            boolean z10 = false;
            d priority = new d(a.TAG).setPriority(0);
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString(a.AD_ID_KEY, str);
            }
            d extras = priority.setExtras(bundle);
            if (str == null) {
                z10 = true;
            }
            return extras.setUpdateCurrent(z10);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class b extends s implements jk.a<com.vungle.ads.internal.persistence.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.persistence.b, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.persistence.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.persistence.b.class);
        }
    }

    public a(Context context, p pathProvider) {
        r.g(context, "context");
        r.g(pathProvider, "pathProvider");
        this.context = context;
        this.pathProvider = pathProvider;
    }

    private final void checkIfSdkUpgraded() {
        xj.j b10;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new b(this.context));
        int i10 = m86checkIfSdkUpgraded$lambda3(b10).getInt("VERSION_CODE", -1);
        if (i10 < 70500) {
            if (i10 < 70000) {
                dropV6Data();
            }
            if (i10 < 70100) {
                dropV700Data();
            }
            if (i10 < 70301) {
                dropV730TempData();
            }
            if (i10 < 70500) {
                dropV742TpatData();
            }
            m86checkIfSdkUpgraded$lambda3(b10).put("VERSION_CODE", 70500).apply();
        }
    }

    /* renamed from: checkIfSdkUpgraded$lambda-3 */
    private static final com.vungle.ads.internal.persistence.b m86checkIfSdkUpgraded$lambda3(xj.j<com.vungle.ads.internal.persistence.b> jVar) {
        return jVar.getValue();
    }

    private final void dropV6Data() {
        o.Companion.d(TAG, "CleanupJob: drop old files data");
        File file = new File(this.context.getNoBackupFilesDir(), "vungle_db");
        if (file.exists()) {
            com.vungle.ads.internal.util.g.delete(file);
            com.vungle.ads.internal.util.g.delete(new File(file.getPath() + "-journal"));
        } else {
            this.context.deleteDatabase("vungle_db");
        }
        String string = this.context.getSharedPreferences("com.vungle.sdk", 0).getString("cache_path", null);
        this.context.deleteSharedPreferences("com.vungle.sdk");
        File noBackupFilesDir = this.context.getNoBackupFilesDir();
        r.f(noBackupFilesDir, "{\n            context.noBackupFilesDir\n        }");
        com.vungle.ads.internal.util.g.delete(new File(noBackupFilesDir, "vungle_settings"));
        if (string != null) {
            com.vungle.ads.internal.util.g.delete(new File(string));
        }
    }

    private final void dropV700Data() {
        com.vungle.ads.internal.util.g.delete(new File(this.context.getApplicationInfo().dataDir, "vungle"));
    }

    private final void dropV730TempData() {
        try {
            com.vungle.ads.internal.util.g.delete(new File(this.pathProvider.getSharedPrefsDir(), "vungleSettings"));
            com.vungle.ads.internal.util.g.delete(new File(this.pathProvider.getSharedPrefsDir(), "failedTpatSet"));
        } catch (Exception e10) {
            o.Companion.e(TAG, "Failed to delete temp data", e10);
        }
    }

    private final void dropV742TpatData() {
        File noBackupFilesDir = this.context.getNoBackupFilesDir();
        try {
            com.vungle.ads.internal.util.g.delete(new File(noBackupFilesDir, "failedTpats"));
            com.vungle.ads.internal.util.g.delete(new File(noBackupFilesDir, "failedGenericTpats"));
        } catch (Exception e10) {
            o.Companion.e(TAG, "Failed to delete 742 tpat data", e10);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final p getPathProvider() {
        return this.pathProvider;
    }

    @Override // com.vungle.ads.internal.task.b
    public int onRunJob(Bundle bundle, f jobRunner) {
        File file;
        r.g(bundle, "bundle");
        r.g(jobRunner, "jobRunner");
        File downloadDir = this.pathProvider.getDownloadDir();
        String string = bundle.getString(AD_ID_KEY);
        if (string == null || (file = this.pathProvider.getDownloadsDirForAd(string)) == null) {
            file = downloadDir;
        }
        o.Companion.d(TAG, "CleanupJob: Current directory snapshot");
        try {
            if (r.b(file, downloadDir)) {
                checkIfSdkUpgraded();
                com.vungle.ads.internal.util.g.deleteContents(file);
                return 0;
            }
            com.vungle.ads.internal.util.g.delete(file);
            return 0;
        } catch (IOException unused) {
            return 1;
        }
    }
}
