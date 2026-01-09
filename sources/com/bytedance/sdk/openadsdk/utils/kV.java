package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.ironsource.zk;
/* loaded from: classes.dex */
public class kV {
    private static String Ry;

    public static boolean Ry() {
        return com.bytedance.sdk.component.utils.AC.LbE() && com.bytedance.sdk.openadsdk.core.QM.tU().FtF() && com.bytedance.sdk.openadsdk.core.QM.tU().ACI();
    }

    public static String tU() {
        if (TextUtils.isEmpty(Ry)) {
            Ry = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return Ry;
    }

    public static boolean zJ() {
        return false;
    }

    public static String Ry(String str) {
        try {
            if (Ry()) {
                String vv = com.bytedance.sdk.openadsdk.core.QM.tU().vv();
                if (TextUtils.isEmpty(vv)) {
                    return str;
                }
                Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(vv)));
                return Uri.parse(str).buildUpon().appendQueryParameter(tU(), vv).appendQueryParameter(zk.f28659b, "5001121").toString();
            }
            return str;
        } catch (Throwable unused) {
            return str;
        }
    }
}
