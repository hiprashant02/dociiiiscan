package com.cv.docscanner.fcm;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.l;
import c5.c;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.proApp.InAppActivity;
import com.cv.lufick.common.helper.q3;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.o0;
import java.util.Map;
import java.util.concurrent.Callable;
import m2.d;
import m2.e;
/* loaded from: classes2.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements d<Bitmap, Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o0 f12112a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f12113b;

        a(o0 o0Var, Context context) {
            this.f12112a = o0Var;
            this.f12113b = context;
        }

        @Override // m2.d
        public Object a(e<Bitmap> eVar) {
            MyFirebaseMessagingService.this.z(eVar.j(), this.f12112a, this.f12113b);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Callable<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f12115a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Uri f12116b;

        b(Context context, Uri uri) {
            this.f12115a = context;
            this.f12116b = uri;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Bitmap call() {
            return MyFirebaseMessagingService.this.w(this.f12115a, this.f12116b);
        }
    }

    public static PendingIntent A(Context context, Intent intent) {
        return PendingIntent.getActivity(context, 0, intent, 201326592);
    }

    private Intent x(o0 o0Var) {
        Intent intent;
        if (o0Var != null && o0Var.getData() != null) {
            if (o0Var.getData().containsKey("PURCHASE_SCREEN_SHOW") && TextUtils.equals(o0Var.getData().get("PURCHASE_SCREEN_SHOW"), "PURCHASE_SCREEN_SHOW")) {
                intent = new Intent(this, InAppActivity.class);
            } else {
                Intent intent2 = new Intent(this, AppMainActivity.class);
                for (Map.Entry<String, String> entry : o0Var.getData().entrySet()) {
                    intent2.putExtra(entry.getKey(), entry.getValue());
                }
                intent2.addFlags(67108864);
                intent = intent2;
            }
            if (o0Var.f() != null) {
                if (!TextUtils.isEmpty(o0Var.f().e())) {
                    intent.putExtra("NOTIFICATION_TITLE_INTENT_KEY", o0Var.f().e());
                }
                if (!TextUtils.isEmpty(o0Var.f().a())) {
                    intent.putExtra("NOTIFICATION_MESSAGE_INTENT_KEY", o0Var.f().a());
                }
            }
            return intent;
        }
        Intent intent3 = new Intent(this, AppMainActivity.class);
        intent3.addFlags(67108864);
        return intent3;
    }

    private void y(o0 o0Var) {
        if (o0Var.f() == null) {
            return;
        }
        e.d(new b(this, o0Var.f().c())).g(new a(o0Var, this), e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(Bitmap bitmap, o0 o0Var, Context context) {
        if (o0Var.f() == null) {
            return;
        }
        String e10 = o0Var.f().e();
        String b10 = o0Var.f().b();
        if (TextUtils.isEmpty(b10)) {
            b10 = "DocScanner Offer";
        }
        if (TextUtils.isEmpty(e10)) {
            e10 = q3.e(R.string.application_name);
        }
        l.e i10 = new l.e(context).w(R.mipmap.doc_launcher_icon_round).k(e10).j(o0Var.f().a()).f(true).x(RingtoneManager.getDefaultUri(2)).i(A(context, x(o0Var)));
        if (bitmap != null) {
            i10.y(new l.b().i(bitmap));
        }
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            c.a();
            notificationManager.createNotificationChannel(c5.b.a("DS_CHANNEL", b10, 3));
            i10.g("DS_CHANNEL");
        }
        notificationManager.notify(101, i10.b());
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, com.google.firebase.messaging.i
    public void f(Intent intent) {
        if (intent != null) {
            try {
                if (intent.getExtras() != null) {
                    o0.b bVar = new o0.b("MessagingService");
                    for (String str : intent.getExtras().keySet()) {
                        bVar.a(str, intent.getExtras().get(str).toString());
                    }
                    q(bVar.b());
                    return;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                super.f(intent);
                return;
            }
        }
        super.f(intent);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void q(o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        y(o0Var);
        if (o0Var.f() != null && o0Var.f().a() != null) {
            Log.d("MyFirebaseMsgService", "Message Notification Body: " + o0Var.f().a());
        }
    }

    public Bitmap w(Context context, Uri uri) {
        try {
            return com.bumptech.glide.b.u(context).c().M0(uri).E0(-1, -1).get();
        } catch (Exception unused) {
            return null;
        }
    }
}
