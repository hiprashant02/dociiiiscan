package com.bytedance.sdk.component.KN.Ry.tU.tU;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.KN;
import com.bytedance.sdk.component.KN.Ry.Ry.Ry.ISU;
import com.bytedance.sdk.component.KN.Ry.jC;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
/* loaded from: classes.dex */
public class tU {
    public static KN Ry;

    private static String LbE() {
        return ISU.tU + "/ad_log_event/";
    }

    public static void tU() {
        if (jC.ISU().KN() == null) {
            return;
        }
        try {
            KN Ry2 = Ry(jC.ISU().KN());
            if (Ry2 != null) {
                Ry2.Ry(Uri.parse(LbE() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public String zJ() {
        return "ad_log_event";
    }

    public int Ry(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri Ry(Uri uri, ContentValues contentValues) {
        return null;
    }

    public static KN Ry(Context context) {
        try {
            if (Ry == null) {
                Ry = jC.ISU().pjf().jOT();
            }
        } catch (Exception unused) {
        }
        return Ry;
    }

    public static void Ry() {
        if (jC.ISU().KN() == null) {
            return;
        }
        try {
            KN Ry2 = Ry(jC.ISU().KN());
            if (Ry2 != null) {
                Ry2.Ry(Uri.parse(LbE() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        if (ry == null) {
            return;
        }
        try {
            KN Ry2 = Ry(jC.ISU().KN());
            if (Ry2 != null) {
                String Ry3 = com.bytedance.sdk.component.KN.Ry.Ry.Ry.KN.Ry(ry.KN());
                Ry2.Ry(Uri.parse(LbE() + "adLogDispatch?event=" + Ry3));
            }
        } catch (Throwable th2) {
            th2.toString();
        }
    }

    public static void Ry(String str, List<String> list, boolean z10, int i10, String str2) {
        if (list != null && !list.isEmpty()) {
            try {
                StringBuilder sb2 = new StringBuilder();
                for (String str3 : list) {
                    sb2.append(com.bytedance.sdk.component.KN.Ry.Ry.Ry.KN.Ry(str3));
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                }
                String Ry2 = com.bytedance.sdk.component.KN.Ry.Ry.Ry.KN.Ry(sb2.toString());
                String str4 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(Ry2) + "&replace=" + String.valueOf(z10) + "&urlType=" + String.valueOf(i10) + "&adId=" + str2;
                KN Ry3 = Ry(jC.ISU().KN());
                if (Ry3 == null) {
                    return;
                }
                Ry3.Ry(Uri.parse(LbE() + "trackAdUrl" + str4));
            } catch (Throwable unused) {
            }
        }
    }

    public static void Ry(String str, boolean z10) {
        if (jC.ISU().pjf().KN() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            KN Ry2 = Ry(jC.ISU().KN());
            if (Ry2 != null) {
                Ry2.Ry(Uri.parse(LbE() + "trackAdFailed?did=" + String.valueOf(str) + "&triggerOnInit=" + z10));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
        if (r0.equals("adLogStop") == false) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String Ry(android.net.Uri r12) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.KN.Ry.tU.tU.tU.Ry(android.net.Uri):java.lang.String");
    }
}
