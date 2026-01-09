package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.browser.customtabs.b;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.i;
import androidx.browser.customtabs.j;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private static ActServiceConnection KN = null;
    private static volatile boolean LbE = false;
    private static Boolean QlQ = null;
    private static String Ry = null;
    private static int tU = -1;
    private static int zJ = -1;

    private Ry() {
    }

    public static int tU(Context context) {
        return !TextUtils.isEmpty(Ry(context)) ? 1 : 0;
    }

    public static int zJ() {
        return zJ;
    }

    public static String Ry(final Context context) {
        String str = Ry;
        if (str != null) {
            return str;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
            String str2 = resolveActivity != null ? resolveActivity.activityInfo.packageName : null;
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
            ArrayList arrayList = new ArrayList();
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                Intent intent2 = new Intent();
                intent2.setAction("android.support.customtabs.action.CustomTabsService");
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                if (packageManager.resolveService(intent2, 0) != null) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
            if (arrayList.isEmpty()) {
                Ry = null;
            } else if (!TextUtils.isEmpty(str2) && !Ry(context, intent) && arrayList.contains(str2)) {
                Ry = str2;
            } else {
                Ry = (String) arrayList.get(0);
            }
            if (!TextUtils.isEmpty(Ry)) {
                synchronized (Ry.class) {
                    if (!LbE) {
                        tU tUVar = new tU() { // from class: com.bytedance.sdk.openadsdk.core.act.Ry.1
                            @Override // com.bytedance.sdk.openadsdk.core.act.tU
                            public void Ry(final c cVar) {
                                fzd.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.Ry.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        boolean z10;
                                        try {
                                            b bVar = new b();
                                            j jVar = new j() { // from class: com.bytedance.sdk.openadsdk.core.act.Ry.1.1.1
                                                @Override // androidx.browser.customtabs.j
                                                public void onGreatestScrollPercentageIncreased(int i10, Bundle bundle) {
                                                }

                                                @Override // androidx.browser.customtabs.j
                                                public void onSessionEnded(boolean z11, Bundle bundle) {
                                                }

                                                @Override // androidx.browser.customtabs.j
                                                public void onVerticalScrollEvent(boolean z11, Bundle bundle) {
                                                }
                                            };
                                            i e10 = cVar.e(bVar);
                                            boolean z11 = false;
                                            if (e10 != null) {
                                                z10 = e10.h(Bundle.EMPTY);
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                int unused = Ry.tU = 1;
                                                boolean l10 = e10.l(jVar, Bundle.EMPTY);
                                                if (l10) {
                                                    int unused2 = Ry.zJ = 1;
                                                }
                                                z11 = l10;
                                            } else {
                                                int unused3 = Ry.tU = 0;
                                            }
                                            if (!z10 || !z11) {
                                                Boolean unused4 = Ry.QlQ = Boolean.FALSE;
                                            } else {
                                                Boolean unused5 = Ry.QlQ = Boolean.TRUE;
                                            }
                                        } catch (Throwable th2) {
                                            AC.Ry("CustomTabsHelper", th2.getMessage());
                                        }
                                        ActServiceConnection actServiceConnection = Ry.KN;
                                        if (Ry.LbE && actServiceConnection != null) {
                                            try {
                                                context.unbindService(actServiceConnection);
                                            } catch (Throwable unused6) {
                                            }
                                        }
                                    }
                                });
                            }

                            @Override // com.bytedance.sdk.openadsdk.core.act.tU
                            public void Ry() {
                                ActServiceConnection unused = Ry.KN = null;
                            }
                        };
                        if (KN == null) {
                            KN = new ActServiceConnection(tUVar);
                        }
                        c.a(context, Ry, KN);
                        LbE = true;
                    }
                }
            }
        } catch (Throwable th2) {
            AC.Ry("CustomTabsHelper", th2.getMessage());
        }
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("act_package_name", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.act.Ry.2
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(b9.h.V, Ry.Ry);
                return LbE.tU().Ry("act_package_name").tU(jSONObject.toString());
            }
        });
        return Ry;
    }

    public static int tU() {
        return tU;
    }

    public static void tU(int i10) {
        zJ = i10;
    }

    private static boolean Ry(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities;
        try {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
        } catch (RuntimeException unused) {
            Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
        }
        if (queryIntentActivities.size() == 0) {
            return false;
        }
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            IntentFilter intentFilter = resolveInfo.filter;
            if (intentFilter != null && intentFilter.countDataAuthorities() != 0 && intentFilter.countDataPaths() != 0 && resolveInfo.activityInfo != null) {
                return true;
            }
        }
        return false;
    }

    public static int Ry() {
        Boolean bool = QlQ;
        return (bool != null && bool.booleanValue()) ? 1 : 0;
    }

    public static void Ry(int i10) {
        tU = i10;
    }
}
