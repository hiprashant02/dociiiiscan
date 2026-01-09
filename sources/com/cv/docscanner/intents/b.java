package com.cv.docscanner.intents;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import m2.d;
import m2.e;
/* compiled from: ExternalIntentHelper.java */
/* loaded from: classes2.dex */
public class b extends com.cv.lufick.common.activity.b {

    /* compiled from: ExternalIntentHelper.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a */
        public ArrayList<Uri> f12219a = new ArrayList<>();

        /* renamed from: b */
        public ArrayList<Exception> f12220b = new ArrayList<>();

        a() {
        }

        public String a() {
            ArrayList<Exception> arrayList = this.f12220b;
            if (arrayList != null && !arrayList.isEmpty()) {
                String message = this.f12220b.get(0).getMessage();
                return this.f12220b.size() + " Files has import error(" + message + ")";
            }
            return "";
        }
    }

    /* compiled from: ExternalIntentHelper.java */
    /* renamed from: com.cv.docscanner.intents.b$b */
    /* loaded from: classes2.dex */
    public interface InterfaceC0274b {
        void a(a aVar);

        void onError(Exception exc);
    }

    public static void P(Activity activity) {
        if (c.d().f().d("EXTERNAL_INTENT_BACK_ACTIVITY", false)) {
            c.d().f().k("EXTERNAL_INTENT_BACK_ACTIVITY", false);
            activity.startActivity(new Intent(activity, AppMainActivity.class));
        }
        activity.finish();
    }

    public static a Q(Intent intent, Activity activity) {
        ArrayList arrayList = new ArrayList();
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
        if (uri == null && parcelableArrayListExtra == null) {
            if (intent.getData() != null) {
                arrayList.add(intent.getData());
            }
        } else {
            if (uri != null) {
                arrayList.add(uri);
            }
            if (parcelableArrayListExtra != null) {
                Iterator it2 = parcelableArrayListExtra.iterator();
                while (it2.hasNext()) {
                    Uri uri2 = (Uri) it2.next();
                    if (uri2 != null) {
                        arrayList.add(uri2);
                    }
                }
            }
        }
        a aVar = new a();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Uri uri3 = (Uri) it3.next();
            if (e0.N(activity)) {
                return null;
            }
            if (w4.e(uri3, activity, aVar.f12220b)) {
                aVar.f12219a.add(uri3);
            }
        }
        return aVar;
    }

    public static void R(Activity activity, Intent intent, final InterfaceC0274b interfaceC0274b) {
        final k3 k3Var = new k3(activity);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        new Handler(Looper.getMainLooper()).postDelayed(new h5.a(activity, atomicBoolean, k3Var), 1000L);
        e.d(new h5.b(intent, activity)).g(new d() { // from class: com.cv.docscanner.intents.a
            @Override // m2.d
            public final Object a(e eVar) {
                Object W;
                W = b.W(k3.this, atomicBoolean, interfaceC0274b, eVar);
                return W;
            }
        }, e.f48664k);
    }

    public static /* synthetic */ void U(Activity activity, AtomicBoolean atomicBoolean, k3 k3Var) {
        if (!e0.N(activity) && !atomicBoolean.get()) {
            k3Var.j();
        }
    }

    public static /* synthetic */ Object W(k3 k3Var, AtomicBoolean atomicBoolean, InterfaceC0274b interfaceC0274b, e eVar) {
        k3Var.e();
        atomicBoolean.set(true);
        if (!eVar.m()) {
            a aVar = (a) eVar.j();
            if (aVar.f12219a == null) {
                aVar.f12219a = new ArrayList<>();
            }
            interfaceC0274b.a(aVar);
            return null;
        }
        interfaceC0274b.onError(eVar.i());
        return null;
    }

    public boolean S(String str) {
        if (str == null) {
            return false;
        }
        if (!"android.intent.action.SEND".equals(str) && !"android.intent.action.EDIT".equals(str) && !"android.intent.action.VIEW".equals(str) && !"android.intent.action.SEND_MULTIPLE".equals(str)) {
            return false;
        }
        return true;
    }

    public boolean T(Intent intent) {
        if (!intent.getBooleanExtra("DOC_SCANNER_INTENT_FLAG", false)) {
            return false;
        }
        Toast.makeText(c.d(), q3.e(R.string.import_not_allowed_with_same_app), 0).show();
        finish();
        return true;
    }

    public void X(Activity activity) {
        Y(activity, null);
    }

    public void Y(Activity activity, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = "(" + str + ")";
        }
        Toast.makeText(this, q3.e(R.string.unable_to_decode_image_file) + str2, 1).show();
        startActivity(new Intent(activity, AppMainActivity.class));
        finish();
    }
}
