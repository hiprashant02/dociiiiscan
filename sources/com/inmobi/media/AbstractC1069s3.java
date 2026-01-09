package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.microsoft.identity.client.internal.MsalUtils;
import java.util.ArrayList;
import java.util.List;
/* renamed from: com.inmobi.media.s3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1069s3 {

    /* renamed from: a  reason: collision with root package name */
    public static String f22912a;

    public static final String a(Context context) {
        boolean E;
        if (E3.f21428a.F()) {
            if (context != null && f22912a == null) {
                try {
                    PackageManager packageManager = context.getPackageManager();
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com"));
                    ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
                    String str = resolveActivity != null ? resolveActivity.activityInfo.packageName : null;
                    List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                    kotlin.jvm.internal.r.f(queryIntentActivities, "queryIntentActivities(...)");
                    ArrayList arrayList = new ArrayList();
                    for (ResolveInfo resolveInfo : queryIntentActivities) {
                        Intent intent2 = new Intent();
                        intent2.setAction("android.support.customtabs.action.CustomTabsService");
                        intent2.setPackage(resolveInfo.activityInfo.packageName);
                        if (packageManager.resolveService(intent2, 0) != null) {
                            String packageName = resolveInfo.activityInfo.packageName;
                            kotlin.jvm.internal.r.f(packageName, "packageName");
                            arrayList.add(packageName);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        f22912a = null;
                    } else if (arrayList.size() == 1) {
                        f22912a = (String) arrayList.get(0);
                    } else {
                        if (!TextUtils.isEmpty(str) && !a(context, intent)) {
                            E = yj.z.E(arrayList, str);
                            if (E) {
                                f22912a = str;
                            }
                        }
                        if (arrayList.contains(MsalUtils.CHROME_PACKAGE)) {
                            f22912a = MsalUtils.CHROME_PACKAGE;
                        } else if (arrayList.contains("com.chrome.beta")) {
                            f22912a = "com.chrome.beta";
                        } else if (arrayList.contains("com.chrome.dev")) {
                            f22912a = "com.chrome.dev";
                        } else if (arrayList.contains("com.google.android.apps.chrome")) {
                            f22912a = "com.google.android.apps.chrome";
                        }
                    }
                } catch (Exception unused) {
                }
                return f22912a;
            }
            return f22912a;
        }
        return null;
    }

    public static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
            kotlin.jvm.internal.r.f(queryIntentActivities, "queryIntentActivities(...)");
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                IntentFilter intentFilter = resolveInfo.filter;
                if (intentFilter != null) {
                    kotlin.jvm.internal.r.d(intentFilter);
                    if (intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && resolveInfo.activityInfo != null) {
                        return true;
                    }
                }
            }
            return false;
        } catch (RuntimeException unused) {
            Log.e("s3", "Runtime exception while getting specialized handlers");
            return false;
        }
    }
}
