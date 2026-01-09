package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.component.utils.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0212Ry {
        static final Random Ry = Ry.zJ();
    }

    public static JSONObject Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return Ry(jSONObject.toString());
    }

    public static String tU(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String Ry = Ry();
        String Ry2 = Ry(Ry, 32);
        String tU = tU();
        String Ry3 = (Ry2 == null || tU == null) ? null : com.bytedance.sdk.component.LbE.Ry.Ry(str, tU, Ry2);
        return 3 + Ry + tU + Ry3;
    }

    public static String zJ(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String Ry = Ry(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || Ry == null) ? str : com.bytedance.sdk.component.LbE.Ry.tU(str.substring(49), substring, Ry);
    }

    public static JSONObject Ry(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String tU = tU(str);
                if (!TextUtils.isEmpty(tU)) {
                    jSONObject.put("message", tU);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th2) {
                th2.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static Random zJ() {
        SecureRandom instanceStrong;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                instanceStrong = SecureRandom.getInstanceStrong();
                return instanceStrong;
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String tU() {
        String Ry = Ry(8);
        if (Ry == null || Ry.length() != 16) {
            return null;
        }
        return Ry;
    }

    public static String Ry() {
        String Ry = Ry(16);
        if (Ry == null || Ry.length() != 32) {
            return null;
        }
        return Ry;
    }

    public static String Ry(String str, int i10) {
        if (str == null || str.length() != i10) {
            return null;
        }
        int i11 = i10 / 2;
        return str.substring(i11, i10) + str.substring(0, i11);
    }

    public static String Ry(int i10) {
        try {
            byte[] bArr = new byte[i10];
            C0212Ry.Ry.nextBytes(bArr);
            return QlQ.Ry(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
