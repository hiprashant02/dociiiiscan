package com.bytedance.sdk.component.KN.Ry.tU.tU;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.Ry.Ry.ISU;
import com.bytedance.sdk.component.KN.Ry.Ry.Ry.KN;
import com.bytedance.sdk.component.KN.Ry.jC;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
/* loaded from: classes.dex */
public class Ry {
    private static String LbE() {
        return ISU.tU + "/ad_log_event/";
    }

    public static void Ry() {
        if (jC.ISU().KN() == null) {
            return;
        }
        try {
            ContentResolver zJ = zJ();
            if (zJ != null) {
                zJ.getType(Uri.parse(LbE() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void tU() {
        if (jC.ISU().KN() == null) {
            return;
        }
        try {
            ContentResolver zJ = zJ();
            if (zJ != null) {
                zJ.getType(Uri.parse(LbE() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    private static ContentResolver zJ() {
        try {
            if (jC.ISU().KN() != null) {
                return jC.ISU().KN().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        if (ry == null) {
            return;
        }
        try {
            ContentResolver zJ = zJ();
            if (zJ != null) {
                String Ry = KN.Ry(ry.KN());
                zJ.getType(Uri.parse(LbE() + "adLogDispatch?event=" + Ry));
            }
        } catch (Throwable th2) {
            th2.toString();
        }
    }

    public static void Ry(String str, List<String> list, boolean z10) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            try {
                StringBuilder sb2 = new StringBuilder();
                for (String str2 : list) {
                    sb2.append(KN.Ry(str2));
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                }
                String Ry = KN.Ry(sb2.toString());
                String str3 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(Ry) + "&replace=" + String.valueOf(z10);
                ContentResolver zJ = zJ();
                if (zJ == null) {
                    return;
                }
                zJ.getType(Uri.parse(LbE() + "trackAdUrl" + str3));
            } catch (Throwable unused) {
            }
        }
    }

    public static void Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver zJ = zJ();
            if (zJ != null) {
                zJ.getType(Uri.parse(LbE() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
