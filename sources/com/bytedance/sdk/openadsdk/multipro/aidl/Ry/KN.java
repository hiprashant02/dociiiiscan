package com.bytedance.sdk.openadsdk.multipro.aidl.Ry;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.KN.Ry.KN;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.AC;
import java.util.Map;
/* loaded from: classes.dex */
public class KN extends KN.Ry {
    private static volatile KN Ry;

    public static KN tU() {
        if (Ry == null) {
            synchronized (KN.class) {
                if (Ry == null) {
                    Ry = new KN();
                }
            }
        }
        return Ry;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN
    public Map Ry(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (AC.Ry()) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.multipro.QlQ.Ry(FtF.Ry()).Ry(uri, strArr, str, strArr2, str2));
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN
    public String Ry(Uri uri) {
        if (AC.Ry()) {
            return com.bytedance.sdk.openadsdk.multipro.QlQ.Ry(FtF.Ry()).Ry(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN
    public String Ry(Uri uri, ContentValues contentValues) {
        Uri Ry2;
        if (AC.Ry() && (Ry2 = com.bytedance.sdk.openadsdk.multipro.QlQ.Ry(FtF.Ry()).Ry(uri, contentValues)) != null) {
            return Ry2.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN
    public int Ry(Uri uri, String str, String[] strArr) {
        if (AC.Ry()) {
            return com.bytedance.sdk.openadsdk.multipro.QlQ.Ry(FtF.Ry()).Ry(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.KN
    public int Ry(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (AC.Ry()) {
            return com.bytedance.sdk.openadsdk.multipro.QlQ.Ry(FtF.Ry()).Ry(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
