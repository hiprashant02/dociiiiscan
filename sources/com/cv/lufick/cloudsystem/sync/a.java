package com.cv.lufick.cloudsystem.sync;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkManager;
import androidx.work.d;
import androidx.work.f;
import androidx.work.p;
import androidx.work.r;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.NetChecks;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.concurrent.TimeUnit;
/* compiled from: CloudSyncWorkManager.java */
/* loaded from: classes2.dex */
public class a {
    public static void a() {
        WorkManager.h(com.cv.lufick.common.helper.c.d()).b("SYNC_NOW_UNIQUE_ID");
        r2.j("CLOUD_SYNC_WORK_MANAGER SYNC NOW CANCELLED", 1);
    }

    public static void b(boolean z10) {
        ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy;
        WorkManager h10 = WorkManager.h(com.cv.lufick.common.helper.c.d());
        if (r0.E() && !r0.F()) {
            try {
                e();
                d.a aVar = new d.a();
                if (TextUtils.equals(r0.u(), "SYNC_WIFI_ONLY")) {
                    aVar.b(NetworkType.UNMETERED);
                } else {
                    aVar.b(NetworkType.CONNECTED);
                }
                androidx.work.f a10 = new f.a().h("WORKER_NAME", "SYNC_PERIODIC_UNIQUE_ID").a();
                o0 t10 = r0.t();
                androidx.work.r b10 = new r.a(CloudSyncWorker.class, t10.f13164a, t10.f13165b, 50L, TimeUnit.MINUTES).k(a10).i(aVar.a()).b();
                if (z10) {
                    existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.REPLACE;
                } else {
                    existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
                }
                h10.e("SYNC_PERIODIC_UNIQUE_ID", existingPeriodicWorkPolicy, b10);
                r2.j("CLOUD_SYNC_WORK_MANAGER PERIODIC SYNC SCHEDULED, policy:" + existingPeriodicWorkPolicy.name() + "|network:" + r0.u() + "|repeatInterval:" + t10.f13164a + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + t10.f13165b.name(), 1);
                return;
            } catch (DSException unused) {
                h10.b("SYNC_PERIODIC_UNIQUE_ID");
                r2.j("CLOUD_SYNC_WORK_MANAGER PERIODIC SYNC CANCELLED", 1);
                return;
            }
        }
        h10.b("SYNC_PERIODIC_UNIQUE_ID");
        r2.j("CLOUD_SYNC_WORK_MANAGER PERIODIC SYNC CANCELLED", 1);
    }

    public static androidx.work.q c() {
        f();
        WorkManager h10 = WorkManager.h(com.cv.lufick.common.helper.c.d());
        androidx.work.f a10 = new f.a().h("WORKER_NAME", "SYNC_NOW_UNIQUE_ID").a();
        return h10.f("SYNC_NOW_UNIQUE_ID", ExistingWorkPolicy.KEEP, new p.a(CloudSyncWorker.class).k(a10).b());
    }

    public static void d(Context context, boolean z10) {
        if (context == null) {
            return;
        }
        try {
            c();
        } catch (Throwable th2) {
            if (z10) {
                Toast.makeText(context, o6.a.h(th2), 1).show();
            }
        }
    }

    public static void e() {
        if (com.cv.lufick.common.helper.c.d().f().d("auto_sync", false)) {
            if (CVDatabaseHandler.c2().a1().size() != 0) {
                if (r0.w()) {
                    return;
                }
                throw new DSException(q3.e(R.string.no_account_selected_for_sync), false);
            }
            throw new DSException(q3.e(R.string.sync_account_does_not_exist), false);
        }
        throw new DSException(q3.e(R.string.cloud_sync_disable_error), false);
    }

    public static void f() {
        if (NetChecks.b(com.cv.lufick.common.helper.c.d())) {
            e();
            return;
        }
        throw new DSException(q3.e(R.string.no_network), false);
    }
}
