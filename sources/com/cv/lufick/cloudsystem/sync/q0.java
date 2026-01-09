package com.cv.lufick.cloudsystem.sync;

import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import java.util.List;
/* compiled from: SyncProgressUIHelper.java */
/* loaded from: classes2.dex */
public class q0 {

    /* renamed from: a  reason: collision with root package name */
    public androidx.appcompat.app.d f13169a;

    /* renamed from: b  reason: collision with root package name */
    z5.m f13170b;

    /* renamed from: c  reason: collision with root package name */
    androidx.lifecycle.u<List<WorkInfo>> f13171c = new androidx.lifecycle.u() { // from class: com.cv.lufick.cloudsystem.sync.p0
        @Override // androidx.lifecycle.u
        public final void a(Object obj) {
            q0.this.b((List) obj);
        }
    };

    public q0(androidx.appcompat.app.d dVar) {
        this.f13169a = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Log.e("SYNC_HANDLER", "{WORK_MANAGER_STATE_NEW}" + list.size() + "|" + ((WorkInfo) list.get(0)).b());
                    androidx.work.f a10 = ((WorkInfo) list.get(0)).a();
                    if (((WorkInfo) list.get(0)).b() == WorkInfo.State.RUNNING) {
                        r0.J("RUNNING");
                        this.f13170b.a(a10, true);
                    } else {
                        if (((WorkInfo) list.get(0)).b() == WorkInfo.State.CANCELLED && !TextUtils.isEmpty(com.cv.lufick.common.helper.c.d().f().i("DEFAULT_ACCOUNT"))) {
                            if (r0.E()) {
                                r0.J("INCOMPLETE");
                            } else {
                                r0.J("PAUSED");
                            }
                        }
                        this.f13170b.a(null, false);
                    }
                    try {
                        if (a10.h("CLOUD_SYNC_STATUS", 0) == 1) {
                            Toast.makeText(this.f13169a, q3.e(R.string.sync_completed), 1).show();
                            r0.J("COMPLETE");
                            this.f13170b.b();
                            return;
                        }
                        return;
                    } catch (Exception e10) {
                        o6.a.h(e10);
                        return;
                    }
                }
            } catch (Exception e11) {
                o6.a.h(e11);
                return;
            }
        }
        this.f13170b.a(null, false);
    }

    public void c(z5.m mVar) {
        this.f13170b = mVar;
        WorkManager.h(com.cv.lufick.common.helper.c.d()).i("SYNC_NOW_UNIQUE_ID").i(this.f13169a, this.f13171c);
        WorkManager.h(com.cv.lufick.common.helper.c.d()).i("SYNC_PERIODIC_UNIQUE_ID").i(this.f13169a, this.f13171c);
    }
}
