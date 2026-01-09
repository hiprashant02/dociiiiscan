package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AC {
    private static boolean LbE;
    private static String Ry;
    private static String tU;
    private static String zJ;

    private static void KN(Context context) {
        Context LbE2 = LbE(context);
        if (LbE2 == null) {
            return;
        }
        String tU2 = zJ.Ry(LbE2).tU("abcd", (String) null);
        if (!TextUtils.isEmpty(tU2)) {
            try {
                JSONObject jSONObject = new JSONObject(tU2);
                int optInt = jSONObject.optInt("cypher", -1);
                String optString = jSONObject.optString("message");
                if (optInt == 3) {
                    String zJ2 = com.bytedance.sdk.component.utils.Ry.zJ(optString);
                    if (!TextUtils.isEmpty(zJ2)) {
                        Ry = new JSONObject(zJ2).optString("abcd");
                        Ry();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static Context LbE(Context context) {
        if (context == null) {
            return FtF.Ry();
        }
        return context;
    }

    private static void QlQ(Context context) {
        Context LbE2;
        if (LbE || (LbE2 = LbE(context)) == null) {
            return;
        }
        tU = String.valueOf(Build.TIME);
        zJ = zJ.Ry(LbE2).tU("uuid", (String) null);
        LbE = true;
    }

    public static String Ry(Context context) {
        if (!TextUtils.isEmpty(Ry)) {
            return Ry;
        }
        KN(context);
        return Ry;
    }

    public static String tU(Context context) {
        if (tU == null && !LbE) {
            synchronized (AC.class) {
                if (!LbE) {
                    QlQ(context);
                }
            }
        }
        return tU;
    }

    public static String zJ(Context context) {
        if (TextUtils.isEmpty(zJ) && !LbE) {
            synchronized (AC.class) {
                if (!LbE) {
                    QlQ(context);
                }
            }
        }
        return zJ;
    }

    public static void Ry(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(Ry)) {
                Ry = str;
            }
            Ry();
        }
        if (TextUtils.isEmpty(Ry)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.QM.zJ.tU(Ry);
        jOT.Ry(Ry);
    }

    public static String tU() {
        try {
            Locale locale = LocaleList.getDefault().get(0);
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String locale2 = locale.toString();
            if (locale.toString().length() >= 5) {
                locale2 = locale2.substring(0, 5);
            }
            return Locale.SIMPLIFIED_CHINESE.toString().equals(locale2) ? "zh" : "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void Ry() {
        if (TextUtils.isEmpty(Ry)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.qi.tU(new com.bytedance.sdk.component.jC.jC("update_did") { // from class: com.bytedance.sdk.openadsdk.core.AC.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("time", SystemClock.elapsedRealtime());
                    jSONObject.put("abcd", AC.Ry);
                    zJ.Ry(FtF.Ry()).Ry("abcd", com.bytedance.sdk.component.utils.Ry.Ry(jSONObject).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }
}
