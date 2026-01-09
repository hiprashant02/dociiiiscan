package f6;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.h0;
import androidx.core.app.l;
import androidx.work.g;
import com.cv.docscanner.R;
import com.cv.docscanner.fcm.MyFirebaseMessagingService;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.q3;
/* compiled from: DSNotificationManager.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: b  reason: collision with root package name */
    h0 f42531b;

    /* renamed from: c  reason: collision with root package name */
    l.e f42532c;

    /* renamed from: d  reason: collision with root package name */
    CloudSyncWorker f42533d;

    /* renamed from: e  reason: collision with root package name */
    boolean f42534e = false;

    /* renamed from: a  reason: collision with root package name */
    Context f42530a = c.d();

    public b(CloudSyncWorker cloudSyncWorker) {
        this.f42533d = cloudSyncWorker;
        b();
    }

    private void b() {
        if (Build.VERSION.SDK_INT >= 26) {
            String e10 = q3.e(R.string.sync_notification_channel);
            String e11 = q3.e(R.string.sync_notification_description_channel);
            c5.c.a();
            NotificationChannel a10 = c5.b.a("SYNC_CHANNEL_ID", e10, 2);
            a10.setDescription(e11);
            ((NotificationManager) c.d().getSystemService(NotificationManager.class)).createNotificationChannel(a10);
        }
    }

    private h0 c() {
        if (this.f42531b == null) {
            this.f42531b = h0.d(c.d());
        }
        return this.f42531b;
    }

    private void d(Notification notification) {
        if (this.f42534e) {
            return;
        }
        try {
            this.f42533d.setForegroundAsync(new g(12322, notification));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        this.f42534e = true;
    }

    private void e() {
        PendingIntent A = MyFirebaseMessagingService.A(this.f42530a, new Intent(c.d(), CloudSyncSetting.class));
        l.e eVar = new l.e(c.d(), "SYNC_CHANNEL_ID");
        this.f42532c = eVar;
        eVar.k(q3.e(R.string.syncing_documents)).w(R.drawable.ic_notification_upload_download).s(true).i(A).t(-1);
    }

    public void a() {
        c().b(12322);
        this.f42534e = false;
    }

    public void f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(c.d(), CloudSyncSetting.class);
        intent.putExtra(str, str2);
        c().f(12321, new l.e(c.d(), "SYNC_CHANNEL_ID").w(R.drawable.ic_notification_sync_problem).k(q3.e(R.string.sync_error_msg)).j(str2).t(0).f(true).i(MyFirebaseMessagingService.A(this.f42530a, intent)).b());
    }

    public void g(int i10, int i11, boolean z10, String str) {
        if (this.f42532c == null) {
            e();
        }
        this.f42532c.u(i11, i10, z10);
        this.f42532c.j(str);
        Notification b10 = this.f42532c.b();
        d(b10);
        c().f(12322, b10);
    }
}
