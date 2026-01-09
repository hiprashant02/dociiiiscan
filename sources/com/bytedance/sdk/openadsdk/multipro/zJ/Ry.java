package com.bytedance.sdk.openadsdk.multipro.zJ;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.KN.Ry.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.multipro.LbE;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Objects;
/* loaded from: classes.dex */
public class Ry implements com.bytedance.sdk.openadsdk.multipro.Ry {
    private static KN LbE() {
        try {
            if (FtF.Ry() != null) {
                return com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String QlQ() {
        return LbE.tU + "/t_frequent/";
    }

    public static boolean tU() {
        if (FtF.Ry() == null) {
            return false;
        }
        try {
            KN LbE = LbE();
            if (LbE != null) {
                return "true".equals(LbE.Ry(Uri.parse(QlQ() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static String zJ() {
        if (FtF.Ry() == null) {
            return null;
        }
        try {
            KN LbE = LbE();
            if (LbE != null) {
                return LbE.Ry(Uri.parse(QlQ() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public int Ry(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Cursor Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public Uri Ry(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry() {
        return "t_frequent";
    }

    public static boolean Ry(String str) {
        if (FtF.Ry() == null) {
            return false;
        }
        try {
            KN LbE = LbE();
            if (LbE != null) {
                return "true".equals(LbE.Ry(Uri.parse(QlQ() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.Ry
    public String Ry(Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ISU.Ry.Ry().Ry(uri.getQueryParameter("rit")) ? "true" : TelemetryEventStrings.Value.FALSE;
        } else if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ISU.Ry.Ry().tU() ? "true" : TelemetryEventStrings.Value.FALSE;
        } else if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.ISU.Ry.Ry().zJ();
        } else {
            return null;
        }
    }
}
