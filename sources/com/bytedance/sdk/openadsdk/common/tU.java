package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.xD;
/* loaded from: classes.dex */
public class tU {
    private static String Ry;

    public static String ISU() {
        if (!TextUtils.isEmpty(Ry)) {
            return Ry;
        }
        String Ry2 = com.bytedance.sdk.openadsdk.core.QM.Ry("sdk_app_sha1", 259200000L);
        Ry = Ry2;
        if (Ry(Ry2)) {
            return Ry;
        }
        String Ry3 = com.bytedance.sdk.component.utils.zJ.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry());
        Ry = Ry3;
        if (Ry(Ry3)) {
            String upperCase = Ry.toUpperCase();
            Ry = upperCase;
            com.bytedance.sdk.openadsdk.core.QM.Ry("sdk_app_sha1", upperCase);
            return Ry;
        }
        return "";
    }

    public static String KN() {
        return com.bytedance.sdk.component.utils.kj.ISU(com.bytedance.sdk.openadsdk.core.FtF.Ry());
    }

    public static String LbE() {
        return xD.ISU();
    }

    public static String QlQ() {
        return com.bytedance.sdk.openadsdk.core.QM.tU().KN();
    }

    public static String Ry() {
        return "open_news";
    }

    public static String tU() {
        return "1371";
    }

    public static String zJ() {
        return BuildConfig.VERSION_NAME;
    }

    public static String Ry(Context context) {
        return com.bytedance.sdk.openadsdk.core.AC.Ry(context);
    }

    private static boolean Ry(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(":")) == null || split.length < 20) {
            return false;
        }
        for (String str2 : split) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
