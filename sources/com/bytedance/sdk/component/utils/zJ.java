package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.inmobi.commons.core.configs.AdConfig;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
/* loaded from: classes.dex */
public class zJ {
    private static HashMap<String, ArrayList<String>> Ry = new HashMap<>();

    public static ArrayList<String> Ry(Context context, String str) {
        Signature[] tU;
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (Ry.get(str) != null) {
                return Ry.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : tU(context, packageName)) {
                    String str2 = "error!";
                    if ("MD5".equals(str)) {
                        str2 = Ry(signature, "MD5");
                    } else if ("SHA1".equals(str)) {
                        str2 = Ry(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        str2 = Ry(signature, "SHA256");
                    }
                    arrayList.add(str2);
                }
            } catch (Exception e10) {
                AC.tU(e10.toString());
            }
            Ry.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] tU(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e10) {
            AC.tU(e10.toString());
            return null;
        }
    }

    public static String Ry(Context context) {
        StringBuilder sb2 = new StringBuilder();
        ArrayList<String> Ry2 = Ry(context, "SHA1");
        if (Ry2 != null && Ry2.size() != 0) {
            for (int i10 = 0; i10 < Ry2.size(); i10++) {
                sb2.append(Ry2.get(i10));
                if (i10 < Ry2.size() - 1) {
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                }
            }
        }
        return sb2.toString();
    }

    private static String Ry(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest != null) {
                byte[] digest = messageDigest.digest(byteArray);
                StringBuilder sb2 = new StringBuilder();
                for (byte b10 : digest) {
                    sb2.append(Integer.toHexString((b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());
                    sb2.append(":");
                }
                return sb2.substring(0, sb2.length() - 1).toString();
            }
            return "error!";
        } catch (Exception e10) {
            AC.tU(e10.toString());
            return "error!";
        }
    }
}
