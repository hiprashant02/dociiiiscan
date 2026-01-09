package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
/* compiled from: ShareCompat.java */
/* loaded from: classes.dex */
public class d1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4437a;

    /* renamed from: b  reason: collision with root package name */
    private final Intent f4438b;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<String> f4439c;

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<String> f4440d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<String> f4441e;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<Uri> f4442f;

    public d1(Context context) {
        Activity activity;
        this.f4437a = (Context) androidx.core.util.i.g(context);
        Intent action = new Intent().setAction("android.intent.action.SEND");
        this.f4438b = action;
        action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
        action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
        action.addFlags(524288);
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                activity = null;
                break;
            }
        }
        if (activity != null) {
            ComponentName componentName = activity.getComponentName();
            this.f4438b.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
            this.f4438b.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
        }
    }

    private void a(String str, ArrayList<String> arrayList) {
        int i10;
        String[] stringArrayExtra = this.f4438b.getStringArrayExtra(str);
        if (stringArrayExtra != null) {
            i10 = stringArrayExtra.length;
        } else {
            i10 = 0;
        }
        String[] strArr = new String[arrayList.size() + i10];
        arrayList.toArray(strArr);
        if (stringArrayExtra != null) {
            System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), i10);
        }
        this.f4438b.putExtra(str, strArr);
    }

    @Deprecated
    public static d1 b(Activity activity) {
        return new d1(activity);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        if (r0.size() > 1) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent c() {
        /*
            r4 = this;
            java.util.ArrayList<java.lang.String> r0 = r4.f4439c
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r2 = "android.intent.extra.EMAIL"
            r4.a(r2, r0)
            r4.f4439c = r1
        Lc:
            java.util.ArrayList<java.lang.String> r0 = r4.f4440d
            if (r0 == 0) goto L17
            java.lang.String r2 = "android.intent.extra.CC"
            r4.a(r2, r0)
            r4.f4440d = r1
        L17:
            java.util.ArrayList<java.lang.String> r0 = r4.f4441e
            if (r0 == 0) goto L22
            java.lang.String r2 = "android.intent.extra.BCC"
            r4.a(r2, r0)
            r4.f4441e = r1
        L22:
            java.util.ArrayList<android.net.Uri> r0 = r4.f4442f
            r1 = 0
            if (r0 == 0) goto L2f
            int r0 = r0.size()
            r2 = 1
            if (r0 <= r2) goto L2f
            goto L30
        L2f:
            r2 = r1
        L30:
            java.lang.String r0 = "android.intent.extra.STREAM"
            if (r2 != 0) goto L65
            android.content.Intent r2 = r4.f4438b
            java.lang.String r3 = "android.intent.action.SEND"
            r2.setAction(r3)
            java.util.ArrayList<android.net.Uri> r2 = r4.f4442f
            if (r2 == 0) goto L5a
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5a
            android.content.Intent r2 = r4.f4438b
            java.util.ArrayList<android.net.Uri> r3 = r4.f4442f
            java.lang.Object r1 = r3.get(r1)
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            r2.putExtra(r0, r1)
            android.content.Intent r0 = r4.f4438b
            java.util.ArrayList<android.net.Uri> r1 = r4.f4442f
            androidx.core.app.c1.b(r0, r1)
            goto L7a
        L5a:
            android.content.Intent r1 = r4.f4438b
            r1.removeExtra(r0)
            android.content.Intent r0 = r4.f4438b
            androidx.core.app.c1.c(r0)
            goto L7a
        L65:
            android.content.Intent r1 = r4.f4438b
            java.lang.String r2 = "android.intent.action.SEND_MULTIPLE"
            r1.setAction(r2)
            android.content.Intent r1 = r4.f4438b
            java.util.ArrayList<android.net.Uri> r2 = r4.f4442f
            r1.putParcelableArrayListExtra(r0, r2)
            android.content.Intent r0 = r4.f4438b
            java.util.ArrayList<android.net.Uri> r1 = r4.f4442f
            androidx.core.app.c1.b(r0, r1)
        L7a:
            android.content.Intent r0 = r4.f4438b
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.d1.c():android.content.Intent");
    }

    public d1 d(String str) {
        this.f4438b.setType(str);
        return this;
    }
}
