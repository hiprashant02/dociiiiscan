package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
/* loaded from: classes.dex */
public class LbE {
    private static volatile int LbE = 0;
    private static volatile String Ry = "";
    private static volatile String tU = "";
    private static String zJ;

    public static String LbE() {
        if (TextUtils.isEmpty(zJ)) {
            zJ = FtF.Ry().getPackageManager().getInstallerPackageName(xD.QlQ());
        }
        if (zJ == null) {
            zJ = "";
        }
        return zJ;
    }

    public static String zJ() {
        if (LbE != 0) {
            return tU;
        }
        Ry();
        return tU;
    }

    public static String tU() {
        if (LbE != 0) {
            return Ry;
        }
        Ry();
        return Ry;
    }

    public static void Ry() {
        try {
            AppSet.getClient(FtF.Ry()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = LbE.Ry = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = LbE.tU = appSetIdInfo.getId();
                    int unused3 = LbE.LbE = 1;
                }
            });
        } catch (Throwable unused) {
            LbE = 2;
        }
    }
}
